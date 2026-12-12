/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemsalonbarbershop;

import com.mycompany.sistemsalonbarbershop.model.*;
import com.mycompany.sistemsalonbarbershop.view.MainView;
import com.mycompany.sistemsalonbarbershop.controller.MainController;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author Lenovo
 */
public class SistemSalonBarbershop extends Application {

    private MainController controller;

    @Override
    public void start(Stage primaryStage) {


        Pelanggan pelanggan = new Pelanggan(
            "Arvel", "084521367841"
        );

        Karyawan kapster = new Karyawan(
            "Jean", "Potong Rambut Pria"
        );

        Manajer manajer = new Manajer(
            "Bu Rina", "Bandar Lampung"
        );

        Layanan potongRambut = new Layanan(
            "Potong Rambut", 35000, 30
        );

        Layanan creambath = new Layanan(
            "Creambath", 45000, 50
        );


        kapster.tambahLayanan(potongRambut);

        kapster.tambahLayanan(creambath);

        MainView view = new MainView();

        controller = new MainController(
            pelanggan,
            kapster,
            manajer,
            potongRambut,
            creambath,
            view
        );
        
        Scene scene = new Scene(
            view.getRoot(), 1000, 820
        );

        primaryStage.setTitle(
            "Sistem Salon Barbershop - MVC"
        );

        primaryStage.setMinWidth(850);
        primaryStage.setMinHeight(700);

        primaryStage.setScene(scene);

        primaryStage.show();
    }

    public static void main(String[] args) {

        launch(args);
    }
}