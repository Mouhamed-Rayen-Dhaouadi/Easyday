package services;

import models.Perssone;
import utils.Mydb;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class PersService implements Iservice<Perssone> {
    Connection conn;
    public PersService(){
        this.conn= Mydb.getInastance().getConn();
    }

    @Override
    public void add(Perssone perssone) {
        String req = "INSERT INTO `perssone`( `Username`, `Password`) VALUES ('" + perssone.getName() +  "','" + perssone.getPass() + "')";
        Statement stm;
        try {
            stm=conn.createStatement();
            stm.executeUpdate(req);
            System.out.println("perons add");

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }
    @Override
    public void modify(Perssone perssone) {
        String sql = "UPDATE perssone SET Username='" + perssone.getName() +
                "', Password='" + perssone.getPass() +
                "' WHERE ID=" + perssone.getID();
        Statement stm;
        try {
            stm=conn.createStatement();
            stm.executeUpdate(sql);

            System.out.println("modified");
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }


    }

    @Override
    public void delete(Perssone perssone) {

    }

    @Override
    public void getall(Perssone perssone) {

    }
}
