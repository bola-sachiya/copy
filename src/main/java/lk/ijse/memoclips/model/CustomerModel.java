package lk.ijse.memoclips.model;

import lk.ijse.memoclips.dto.CustomerDto;
import lk.ijse.memoclips.utill.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerModel {
    public boolean saveCustomer(CustomerDto customerDto) throws SQLException , ClassNotFoundException{
        return CrudUtil.execute(
                "INSERT INTO Customer VALUES(?,?,?,?,?,?)",
                customerDto.getCustomerId(),
                customerDto.getCustomerName(),
                customerDto.getContactNo(),
                customerDto.getAddress(),
                customerDto.getEmail(),
                customerDto.getAdminId()
        );
    }
    public boolean updateCustomer(CustomerDto customerDto) throws ClassNotFoundException , SQLException{
        return CrudUtil.execute(
                "UPDATE customer SET name = ? , contact = ? , address = ? , email = ? , adminId = ? WHERE customerId = ?",
                customerDto.getCustomerName(),
                customerDto.getContactNo(),
                customerDto.getAddress(),
                customerDto.getEmail(),
                customerDto.getAdminId(),
                customerDto.getCustomerId()

        );
    }

    public boolean deleteCustomer(String custId) throws ClassNotFoundException , SQLException{
        return CrudUtil.execute("DELETE FROM customer WHERE customerId = ?",
                custId
        );
    }

  /*  public CustomerDto searchCustomer(String custId) throws SQLException , ClassNotFoundException{
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM customer WHERE customerId = ?",
                custId
        );
        if(resultSet.next()){
            CustomerDto dto = new CustomerDto(
                    resultSet.getString("customerId"),
                    resultSet.getString("name"),
                    resultSet.getString("contact"),
                    resultSet.getString("address"),
                    resultSet.getString("email"),
                    resultSet.getString("adminId")
            );
            return dto;
        }
        return null;
    }*/

    public ArrayList<CustomerDto> getAllCustomer() throws ClassNotFoundException , SQLException{
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM customer");
        ArrayList<CustomerDto> customerDtoArrayList = new ArrayList<>();

        while (resultSet.next()){
            CustomerDto customerDto = new CustomerDto(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getString(6)
            );
            customerDtoArrayList.add(customerDto);
        }
        return customerDtoArrayList;
    }

    public String getNextCustomerId() throws SQLException , ClassNotFoundException{
        ResultSet resultSet = CrudUtil.execute("SELECT customerId FROM customer ORDER BY customerId DESC LIMIT 1");
        String  tableChartacter = "CUS";

        if(resultSet.next()){
            String lastId = resultSet.getString(1);
            String lastIdNumberString = lastId.substring(tableChartacter.length());
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            String nextIdString = String.format(tableChartacter + "%03d" , nextIdNumber);

            return nextIdString;
        }
        return tableChartacter + "001";
    }

    public ArrayList<String> getAllCustomerIds() throws SQLException, ClassNotFoundException {
        ResultSet rst =  CrudUtil.execute("SELECT customerId FROM customer");
        ArrayList<String> list = new ArrayList<>();
        while (rst.next()){
            String id = rst.getString(1);
            list.add(id);
        }
        return list;
    }



}
