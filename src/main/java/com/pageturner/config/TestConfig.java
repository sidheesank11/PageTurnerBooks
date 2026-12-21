package com.pageturner.config;

import com.sun.net.httpserver.HttpServer;

import java.io.InputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Test settings. The tests run on the demo site stored in src/test/resources/site.
 * A tiny built-in web server starts once and serves every file from that folder
 * (index.html and checkbox-demo.html), so no internet is needed.
 */
public class TestConfig {

    public static final int EXPLICIT_WAIT_SECONDS = 10;
    public static final int IMPLICIT_WAIT_SECONDS = 5;
    public static final int PAGE_LOAD_TIMEOUT_SECONDS = 30;

    private static String baseUrl;

    public static synchronized String getBaseUrl() {
        if (baseUrl == null) {
            baseUrl = startDemoSite();
        }
        return baseUrl;
    }

    private static String startDemoSite() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
            server.createContext("/", exchange -> {
                try {
                    String path = exchange.getRequestURI().getPath();
                    String fileName = (path.equals("/") || path.isEmpty()) ? "index.html" : path.substring(1);
                    byte[] body = fileName.contains("..") ? null : readSiteFile(fileName);
                    if (body == null) {
                        exchange.sendResponseHeaders(404, -1);
                    } else {
                        exchange.getResponseHeaders().add("Content-Type", "text/html; charset=utf-8");
                        exchange.sendResponseHeaders(200, body.length);
                        exchange.getResponseBody().write(body);
                    }
                } catch (Exception e) {
                    // ignore: the browser will simply show an error for this request
                } finally {
                    exchange.close();
                }
            });
            server.start();
            return "http://localhost:" + server.getAddress().getPort();
        } catch (Exception e) {
            throw new RuntimeException("Could not start demo site", e);
        }
    }

    // First look on the classpath; if not found there, read straight from src/test/resources/site
    private static byte[] readSiteFile(String fileName) throws Exception {
        try (InputStream in = TestConfig.class.getClassLoader().getResourceAsStream("site/" + fileName)) {
            if (in != null) {
                return in.readAllBytes();
            }
        }
        Path file = Paths.get("src", "test", "resources", "site", fileName);
        return Files.exists(file) ? Files.readAllBytes(file) : null;
    }
}
