/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */



import com.mycompany.messengerapp.Login;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


    class LoginTest {
    
    private final Login login = new Login();
    
   @Test
   void testUsernameCorrectlyFormatted(){
       assertTrue(login.checkUserName("kyl_1"));
   }
   
   @Test
   void testUsernameIncorrectlyFormatted(){
       assertFalse(login.checkUserName("kyle!!!!!!!!!!"));
   }
   
   @Test
   void testPasswordMeetsComplexity(){
       assertTrue(login.checkPasswordComplexity("Ch&&sec@ke99!"));
   }

   @Test
   void testPasswordDoesNotMeetsComplexity(){
       assertFalse(login.checkPasswordComplexity("password"));
   }
   
   @Test
   void testCellPhoneCorrectlyFormatted(){
       assertTrue(login.checkCellPhoneNumber("+27838968976"));
   }
   
   @Test
   void testCellPhoneIncorrectlyFormatted(){
       assertFalse(login.checkCellPhoneNumber("083896897"));
   }
   
   @Test
   void testLoginSuccessful(){
       login.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976");
       assertTrue(login.loginUser("kyl_1", "Ch&&sec@ke99!"));
   }
   
   @Test
   void testLoginFailed(){
       login.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976");
       assertFalse(login.loginUser("wrong", "pass"));
   }   
   
}

