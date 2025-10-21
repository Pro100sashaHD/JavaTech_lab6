package com.example.model;

import java.util.Date;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class FileItem {
    private String name;
    private String path;
    private boolean isDirectory;
    private long size;
    private Date lastModified;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public boolean isDirectory() { return isDirectory; }
    public void setDirectory(boolean directory) { isDirectory = directory; }

    public long getSize() { return size; }
    public void setSize(long size) { this.size = size; }

    public Date getLastModified() { return lastModified; }
    public void setLastModified(Date lastModified) { this.lastModified = lastModified; }

    public String getEncodedPath() {
        String pathForUrl = path.replace('\\', '/');
        try {
            return URLEncoder.encode(pathForUrl, StandardCharsets.UTF_8.toString());
        } catch (Exception e) {
            return pathForUrl;
        }
    }

    public String getFormattedSize() {
        if (isDirectory) {
            return "";
        }

        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.1f KB", size / 1024.0);
        } else if (size < 1024 * 1024 * 1024) {
            return String.format("%.1f MB", size / (1024.0 * 1024.0));
        } else {
            return String.format("%.1f GB", size / (1024.0 * 1024.0 * 1024.0));
        }
    }
}