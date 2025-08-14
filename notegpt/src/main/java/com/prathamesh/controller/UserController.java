package com.prathamesh.controller;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import org.json.JSONObject;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.UserRecord;

import javafx.scene.control.Alert;

public class UserController {
    public boolean authenticateuser(String ai_userName, String ai_password) {
        try {
            String ai_apiKey = "AIzaSyA7KLQFYpjPFxJrFMKjjXlHoLu_lwkMlx8";

            URL ai_url = new URL(
                    "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + ai_apiKey);
            HttpURLConnection ai_connection = (HttpURLConnection) ai_url.openConnection();
            ai_connection.setRequestMethod("POST");
            ai_connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            ai_connection.setDoOutput(true);

            // build JSON request body
            JSONObject ai_jsonRequest = new JSONObject();
            ai_jsonRequest.put("email", ai_userName);
            ai_jsonRequest.put("password", ai_password);
            ai_jsonRequest.put("returnSecuretoken", true);
            System.out.println(ai_jsonRequest.toString());

            // Send Json request to the server
            try (OutputStream ai_os = ai_connection.getOutputStream()) {
                byte[] input = ai_jsonRequest.toString().getBytes(StandardCharsets.UTF_8);
                ai_os.write(input, 0, input.length);
            }
            // Check the response code to determine if login was successful
            if (ai_connection.getResponseCode() == 200) {
                // Login successful
                return true;
            } else {
                // Login failed, show error alert
                showAlert("Error", "Failed to log in user.");
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            // Show alert if an exception occurs
            showAlert("Error", "Failed to log in user: " + e.getMessage());
            return false;
        }
    }

    public boolean handleSignup(String userName, String password) {
        if (userName.isEmpty() || password.isEmpty()) {
            showAlert("Error", "UserName and password cannot be empty.");
            return false; // Return false if email or password is empty
        }
        try {
            // Create a new user request with the provided email and password
            UserRecord.CreateRequest request = new UserRecord.CreateRequest()
                    .setEmail(userName)
                    .setPassword(password)
                    .setDisabled(false); // Enable the user after creation
            // Create the user in Firebase Authentication
            UserRecord userRecord = FirebaseAuth.getInstance().createUser(request);
            System.out.println("Successfully created user: " +
                    userRecord.getUid());
            showAlert("Success", "User created successfully.");
            return true; // Return true if signup was successful
        } catch (FirebaseAuthException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to create user: " + e.getMessage());
            return false; // Return false if signup failed
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
