/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Validations;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Nitesh Sharma
 */
public class RegValidations 
{
    private Pattern name,email,phoneno,password;
    private Matcher matcher;
    
    String name_pattern = "^[a-zA-Z\\s]{3,30}$";
    String email_pattern = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
    String phone_pattern = "^(\\+91)?[6-9][0-9]{9}$";
    String pass_pattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,20}$";

    
   public RegValidations()
   {
       name=Pattern.compile(name_pattern);
       email=Pattern.compile(email_pattern);
       phoneno=Pattern.compile(phone_pattern);
       password=Pattern.compile(pass_pattern);
   }
   
   public boolean nameValidations(String user_name)
   {
      matcher=name.matcher(user_name);
       return matcher.matches();
   }
   
   public boolean emailValidations(String user_email)
   {
      matcher=email.matcher(user_email);
       return matcher.matches();
   }
   
   public boolean passValidations(String user_pass)
   {
      matcher=password.matcher(user_pass);
       return matcher.matches();
   }
   
   public boolean phonenoValidations(String user_phoneno)
   {
      matcher=phoneno.matcher(user_phoneno);
       return matcher.matches();
   }
}
