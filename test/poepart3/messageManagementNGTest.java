/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package poepart3;

import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_Lab
 */
public class messageManagementNGTest {
    
    public messageManagementNGTest() {
    }

    @Test
    public void testMessageManagement() {
        System.out.println("messageManagement");
        messageManagement instance = new messageManagement();
        instance.messageManagement();
        
    }

    @Test
    public void testSearchById() {
        System.out.println("searchById");
        messageManagement instance = new messageManagement();
        instance.searchById();
        
    }

    @Test
    public void testDeleteByHash() {
        System.out.println("deleteByHash");
        messageManagement instance = new messageManagement();
        instance.deleteByHash();
       
    }

    @Test
    public void testDisplayLongestMessage() {
        System.out.println("displayLongestMessage");
        messageManagement instance = new messageManagement();
        instance.displayLongestMessage();
        
    }

    @Test
    public void testPrintMessages() {
        System.out.println("printMessages");
        messageManagement instance = new messageManagement();
        instance.printMessages();
       
    }
    
}
