/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dbconnection;

import admin.AdminPanel;
import gettersetter.Register_model;
import java.awt.Image;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *
 * @author Nitesh Sharma
 */
public class Db_Operation  
{
        
   public static ResultSet login(String email1, String pass1)
    {
        
        ResultSet rs=null;
        
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/billing_software","root","kingN");
            PreparedStatement ps = con.prepareStatement("SELECT * FROM register WHERE email=? AND password=?");

            ps.setString(1, email1);
            ps.setString(2, pass1);

            rs = ps.executeQuery();
    
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
            return rs;
        }
   
   
  public static boolean register(Register_model reg)
   {
       boolean status=false;
       try{
            
             Connection con=DbConnection.getConnection();
             
             PreparedStatement ps= con.prepareStatement("insert into register values (?,?,?,?,?,?)");
             ps.setString(1, reg.getName());
             ps.setString(2, reg.getEmail());
             ps.setString(3, reg.getPassword());
             ps.setString(4, reg.getGender());
             ps.setString(5, reg.getPhoneno());
             ps.setString(6, reg.getModule());
             
             int i = ps.executeUpdate();
             if(i>0)
             {
                status=true;
             }
             else
             {
                  status=false;
             }
         }
         catch(Exception e)
         {
             System.out.println(e);
         }
       return status;
   }
  
  public static ResultSet showAllEmpsData()
  {
      ResultSet rs = null;
      try
      {
          Connection con=DbConnection.getConnection();
          PreparedStatement ps=con.prepareStatement("select * from register where module='Employee'");
          rs=ps.executeQuery();
          
          
      }
      catch(Exception e)
      {
          System.out.println(e);
      }
      return rs;
  }
  
  public static ResultSet getSelectedEmployee(String email)
  {
      ResultSet rs=null;
      try
          
      {
          Connection con=DbConnection.getConnection();
          
          PreparedStatement ps =con.prepareStatement("select * from register where email=?");
          ps.setString(1, email);
          
          rs = ps.executeQuery();
      }
      catch(Exception e)
      {
          System.out.println(e);  
      }
      return rs;
  }
  
      public static int updateEmpDetails(Register_model regm)
{
    int i = 0;
    try
    {
        Connection con = DbConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE register SET name=?, password=?, gender=?, phone_no=? WHERE email=?"
        );

        ps.setString(1, regm.getName());
        ps.setString(2, regm.getPassword());
        ps.setString(3, regm.getGender());
        ps.setString(4, regm.getPhoneno());
        ps.setString(5, regm.getEmail());  // ✅ correct index

        i = ps.executeUpdate();
    }
    catch(Exception e)
    {
        System.out.println("Error in updateEmpDetails: " + e);
    }
    return i;
}

       public static int DeleteEmpDetails(String email)
        {
        int i = 0;
        try
            {
                Connection con = DbConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(
                    "delete from register  WHERE email=?"
                );

               
                ps.setString(1, email);

                i = ps.executeUpdate();
            }
            catch(Exception e)
            {
                System.out.println("Error in updateEmpDetails: " + e);
            }
            return i;
        }
        
       public static boolean insertImageDetail(FileInputStream fis, String... str) {
    boolean status = false;
    try {
        Connection con = DbConnection.getConnection();

        // ✅ specify your correct table name + columns
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO items(item_id, item_name, item_price, item_category, item_desc, item_image) VALUES (?,?,?,?,?,?)"
        );

        ps.setString(1, str[0]); // item_id
        ps.setString(2, str[1]); // item_name
        ps.setString(3, str[2]); // item_price
        ps.setString(4, str[3]); // item_category
        ps.setString(5, str[4]); // item_desc
        ps.setBinaryStream(6, fis);

        int i = ps.executeUpdate();
        status = i > 0;
    } catch(Exception e) {
        System.out.println("DB Error: " + e);
    }
    return status;
}
       
       //View/Edit Items Part
       
       public static ResultSet showAllItemData()
        {
       ResultSet rs = null;
        try {
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from items");
            rs = ps.executeQuery();
        } catch (Exception e) {
            System.out.println("Error in showAllItemData: " + e);
        }
        return rs;
        }
       
       public static ResultSet getSelectedItems(String itemId)

       {
        ResultSet rs = null;
        try {
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from items where item_id=?");
            ps.setString(1, itemId);
            rs = ps.executeQuery();
        } catch (Exception e) {
            System.out.println("Error in getSelectedItems: " + e);
        }
        return rs;   
       }
       
       public static int getUpdateItems(String... str)
       {
           int updated = 0;
           String sql = "UPDATE items SET item_name=?, item_price=?, item_category=?, item_desc=? WHERE item_id=?";
           
        try (Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql))
        {

            ps.setString(1, str[0]); // name
            ps.setString(2, str[1]); // price
            ps.setString(3, str[2]); // category
            ps.setString(4, str[3]); // desc
            ps.setString(5, str[4]); // item_id

            updated = ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error in getUpdateItems: " + e);
        }
        return updated;
       }
       
       public static int getDeleteItem(String itemId) {
        int deleted = 0;
        String sql = "delete from items where item_id=?";
        try (Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, itemId);
            deleted= ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error in getDeleteItem: " + e);
        }
        return deleted;
    }

    public static boolean UpdateImageDetail(ByteArrayInputStream bias, String itemId) {
       boolean status = false;
       String sql = "UPDATE items SET item_image=? WHERE item_id=?";
       try(Connection con = DbConnection.getConnection();
           PreparedStatement ps = con.prepareStatement(sql))
       {
           
       } catch(Exception e)
       {
           System.out.println("Error in UpdateImage");
       }
       return status;
    }
    
    public static boolean checkOldPassword(String old_pwd, String email)
    {
        boolean status = false;
        try
        {
            Connection con = DbConnection.getConnection();
            PreparedStatement ps=con.prepareStatement("select * from register where email=? and password=?");
            ps.setString(1, email);
            ps.setString(2, old_pwd);
            
            ResultSet rs=ps.executeQuery();
            if(rs.next())
            {
                status=true;
            }
            else
            {
                status=false;
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return status;
    }
    
    public static boolean updatePassword(String new_pwd, String email)
    {
        boolean status=false;
        try
        {
            Connection con = DbConnection.getConnection();
            PreparedStatement ps=con.prepareStatement("update register SET password=? where email=?");
            ps.setString(1, new_pwd);
            ps.setString(2, email);
            
            int i = ps.executeUpdate();
            if(i>0)
            {
                status=true;
            }
            else
            {
                status=false;
            }
            
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return status;
    }
    
    //MyProfile Part
    public static boolean updateMyProfile(String name,String phon, String gender, String email)
    {
        boolean status=false;
        try
        {
            Connection con=DbConnection.getConnection();
            
            PreparedStatement ps = con.prepareStatement("update register set name=?, gender=?, phone_no=?, where email=?");
            
            ps.setString(1,name);
            ps.setString(2, phon);
            ps.setString(3, gender);
            ps.setString(4, email);
            
            int i=ps.executeUpdate();
            if(i>0)
            {
                status=true;
            }
            else
            {
                status=false;
            }
            
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return status;
    }
    
    public static boolean insertCustomerDetails(String... str)
    
    {
        boolean status=false;
        
        String name1=str[0];
        String email1=str[1];
        String pass1=str[2];
        String gender1=str[3];
        String phno1=str[4];
        String module1=str[5];
        
        try
        {
            Connection con=DbConnection.getConnection();
            
            PreparedStatement ps=con.prepareStatement("insert into register values(?,?,?,?,?,?)");
            ps.setString(1, name1);
            ps.setString(2, email1);
            ps.setString(3, pass1);
            ps.setString(4, gender1);
            ps.setString(5, phno1);
            ps.setString(6, module1);
            
            int i=ps.executeUpdate();
            if(i>0)
            {
                status=true;
            }
            else
            {
                status=false;
            }
            
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return status;
    }
    
    public static ResultSet checkCustomerExists(String phno)
    {
        ResultSet rs = null;
        try
        {
            Connection con=DbConnection.getConnection();
        
        PreparedStatement ps=con.prepareStatement("select * from register where phone_no=?");
        ps.setString(1, phno);
        
        
            rs = ps.executeQuery();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return rs;
    }
    
     public static boolean customerBillingDetails(String customer_phno, String items, String date1, String time1, String emp_email)
    {
        boolean status=false;
        try
        {
            Connection con=DbConnection.getConnection();
            
            PreparedStatement ps=con.prepareStatement("insert into customer_shopping_details values(?,?,?,?,?)");
            ps.setString(1, customer_phno);
            ps.setString(2, items);
            ps.setString(3, date1);
            ps.setString(4, time1);
            ps.setString(5, emp_email);
            int i=ps.executeUpdate();
            if(i>0)
            {
                status=true;
            }
            else
            {
                status=false;
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return status;
    }
     
     public static ResultSet getCustomerShoppingDtails(String phno)
     {
         ResultSet rs=null;
         try
         {
             Connection con=DbConnection.getConnection();
             
             PreparedStatement ps=con.prepareStatement("select * from customer_shopping_details where customer_phno=?");
             ps.setString(1, phno);
             
             rs=ps.executeQuery();
         }
         catch(Exception e)
         {
             e.printStackTrace();
         }
         return rs;
     }
    
}
