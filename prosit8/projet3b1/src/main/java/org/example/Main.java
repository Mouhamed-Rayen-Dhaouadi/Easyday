package org.example;

import models.Perssone;
import services.PersService;
import utils.Mydb;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PersService ser=new PersService();
        Perssone p2=new Perssone("raye55","r1");
        Perssone p3=new Perssone(3,"ahmed","r551");
        //ser.add(p2);
        ser.modify(p3);

    }
}