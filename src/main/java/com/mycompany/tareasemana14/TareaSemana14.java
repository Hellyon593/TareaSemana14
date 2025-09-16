/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareasemana14;
/**
 *
 * @author SERVER
 */
public class TareaSemana14 {

    public static void main(String[] args) {
        
        System.out.println(calcular_descuento(120, 10));
        System.out.println(calcular_descuento(700, 15));
        System.out.println(calcular_descuento(550, 20));
        
       
       }
    public static double calcular_descuento(double valorCompra, double porcentajeDescuento){
        double valorDescuento;
        valorDescuento=(valorCompra*porcentajeDescuento/100);
                return valorDescuento;
    }
}
