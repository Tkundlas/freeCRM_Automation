package com.wipro.poc.utils;

import java.net.HttpURLConnection;
import java.net.URL;

/** Lightweight HTTP status check. One request per link, with a timeout. No crawling, no load. */
public final class LinkChecker {
    private LinkChecker() {}

    public static int statusOf(String url) throws Exception {
        int code = request(url, "HEAD");
        if (code == 405 || code == 403 || code == 501) { // some servers reject HEAD
            code = request(url, "GET");
        }
        return code;
    }

    private static int request(String url, String method) throws Exception {
        HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
        c.setRequestMethod(method);
        c.setInstanceFollowRedirects(true);
        c.setConnectTimeout(10_000);
        c.setReadTimeout(10_000);
        c.setRequestProperty("User-Agent", "Mozilla/5.0 (QA-PoC link check)");
        try {
            return c.getResponseCode();
        } finally {
            c.disconnect();
        }
    }
}
