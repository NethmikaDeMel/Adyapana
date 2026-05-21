/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author Tuf Gaming
 */
public class InvoiceSubject {
    
    private String Subno;
    private String name;
    private String month;
    private String price;

    public String getSubno() {
        return Subno;
    }

    public void setSubno(String Subno) {
        this.Subno = Subno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }
    
}
