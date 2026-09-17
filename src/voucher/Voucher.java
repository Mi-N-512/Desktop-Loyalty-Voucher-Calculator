/*14th jan 2021 Question 1
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package voucher;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Voucher {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        double spent = 0.0;
        int pointtot = 0;
        String spentStr = "";
        String pointTotStr = "";
        long newPoint = 0;
        long finaltot = 0;
        int newpoint = 0;
        long newPointtot = 0;
        String message = "";
        String response ="";
        
        
        do {
            
        
        
        spentStr = JOptionPane.showInputDialog("Please enter the amount spent.");
        pointTotStr = JOptionPane.showInputDialog("Please enter the starting point total.");
        spent = Double.parseDouble(spentStr);
        pointtot= Integer.parseInt (pointTotStr);
        //fo every RAnd spent you get 4 points
        newPoint = Math.round(spent)*4;
        newPointtot = pointtot + newPoint;
        if (newPointtot >= 2000) {
            message = "voucher Issued";
            finaltot = newPointtot - 2000;
        }else {
        finaltot = newPointtot;
        }
        JOptionPane.showMessageDialog(null,"Points earned: " +newpoint + "" 
        + "New Points Balance" + newPointtot + "\nRemarks " + message 
        + "" + "\nFinal points balance" + finaltot );
        response = JOptionPane.showInputDialog ("is there another customer (y/n)");
        } while (response.equalsIgnoreCase("y"));
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
