package com.prathamesh.configuration;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.cloud.FirestoreClient;

public class FirebaseInitialization {
    private static final Logger LOGGER = Logger.getLogger(FirebaseInitialization.class.getName());

    private static FirebaseApp firebaseApp;
    // static {
    //     init();
    // }

    // public static void init(){
    // if (firebaseApp == null){
    // try {
    // FileInputStream serviceAccount =
    // new FileInputStream("src/main/resources/ai-chat-app.json");

    // FirebaseOptions options = new FirebaseOptions.Builder()
    // .setCredentials(GoogleCredentials.fromStream(serviceAccount))
    // .setProjectId("notegpt-6129e")
    // .build();

    // FirebaseApp.initializeApp(options);
    // } catch (IOException e) {
    // LOGGER.log(Level.SEVERE, "Error initializing Firebase: " + e.getMessage(),
    // e);
    // }
    // } else{
    // LOGGER.warning("FirebaseApp already initailized. Skipping initialization.");
    // }
    // }

    public static void init() {
        if (firebaseApp == null) {
            try {
                FileInputStream serviceAccount = new FileInputStream("src/main/resources/ai-chat-app.json");

                FirebaseOptions options = new FirebaseOptions.Builder()
                        .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                        .setProjectId("notegpt-6129e")
                        .build();

                firebaseApp = FirebaseApp.initializeApp(options); // <-- assign it
                LOGGER.info("Firebase initialized successfully.");

            } catch (IOException e) {
                LOGGER.log(Level.SEVERE, "Error initializing Firebase: " + e.getMessage(), e);
            }
        } else {
            LOGGER.warning("FirebaseApp already initialized. Skipping initialization.");
        }
    }

    private static FirebaseAuth gFirebaseAuth() {
        if (firebaseApp == null) {
            throw new IllegalStateException("Firebase has not been initalized. Call init() first.");
        }
        return FirebaseAuth.getInstance(firebaseApp);
    }

    public static Firestore getFirestore() {
        if (firebaseApp == null) {
            throw new IllegalStateException("Firebase has not been initalized. Call init() first.");
        }
        return FirestoreClient.getFirestore(firebaseApp);
    }
}
