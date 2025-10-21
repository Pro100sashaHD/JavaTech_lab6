package com.example.servlet;

import com.example.model.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession; // <-- ДОБАВИТЬ
import java.io.*;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/download")
public class FileDownloadServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        if (user == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Access denied. Please log in.");
            return;
        }

        String userHomePath = new File(user.getHomeDirPath()).getCanonicalPath();

        String encodedFilePath = request.getParameter("file");
        String filePath = (encodedFilePath != null)
                ? URLDecoder.decode(encodedFilePath, StandardCharsets.UTF_8.toString())
                : null;

        File file = new File(filePath);
        String fileCanonicalPath;

        try {
            fileCanonicalPath = file.getCanonicalPath();
        } catch (IOException e) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Invalid file path.");
            return;
        }

        if (!fileCanonicalPath.startsWith(userHomePath)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access to this file is restricted (outside user home).");
            return;
        }

        if (!file.exists() || file.isDirectory()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "File not found: " + filePath);
            return;
        }

        response.setContentType("application/octet-stream");
        int contentLength = (int) Math.min(file.length(), Integer.MAX_VALUE);
        response.setContentLength(contentLength);

        response.setHeader("Content-Disposition",
                "attachment; filename=\"" + file.getName() + "\"");

        try (InputStream in = new FileInputStream(file);
             OutputStream out = response.getOutputStream()) {

            byte[] buffer = new byte[4096];
            int bytesRead;
            long totalBytesRead = 0;

            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
                totalBytesRead += bytesRead;

                if (totalBytesRead >= Integer.MAX_VALUE) {
                    break;
                }
            }
        } catch (FileNotFoundException e) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "File not found: " + filePath);
        } catch (IOException e) {
            System.err.println("Download interrupted: " + e.getMessage());
        }
    }
}