package com.example.model;

import java.io.File;
import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String username;
    private String password;
    private String email;

    public static final String HOME_ROOT_DIR =
            System.getProperty("user.home") + File.separator + "filemanager";

    public User(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail()    {return email;}

    public String getHomeDirPath() {
        String safeUsername = username.replaceAll("[^a-zA-Z0-9.-]", "_");
        return HOME_ROOT_DIR + File.separator + safeUsername;
    }

    public boolean ensureHomeDirectoryExists() {
        File baseDir = new File(HOME_ROOT_DIR);
        if (!baseDir.exists()) { baseDir.mkdirs(); }

        File userHome = new File(getHomeDirPath());
        if (!userHome.exists()) {
            return userHome.mkdirs();
        }
        return true;
    }

    public boolean checkPassword(String plainPassword) {
        return this.password != null && this.password.equals(plainPassword);
    }
}