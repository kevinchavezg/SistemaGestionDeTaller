/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.carmotors.sgt;

import com.carmotors.sgt.vista.Menu;
import java.sql.SQLException;
/**
 *
 * @author Chavez
 */
public class Main {

    public static void main(String[] args) throws SQLException {
        Menu menuPrincipal = new Menu();
        menuPrincipal.mostrar();
    }
}
