/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package login;

import login.view.LoginForm;

/**
 *
 * @author dell
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        LoginForm loginForm = new LoginForm();
//        loginForm.setTitle("FORM LOGIN");
        loginForm.setLocationRelativeTo(null);
        loginForm.setVisible(true);
    }
    
}
