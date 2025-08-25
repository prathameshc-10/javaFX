package com.prathamesh;

import com.prathamesh.configuration.FirebaseInitialization;
import com.prathamesh.view.LoginPage;
import javafx.application.Application;

public class Main { 
    public static void main(String[] args) {
        FirebaseInitialization.init();
        System.out.println("Hello world!");
        Application.launch(LoginPage.class);
    }
}