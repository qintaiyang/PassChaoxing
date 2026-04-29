package com.baidu.speech.utils.auth;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HttpResponseEntity {
    private String contentEncoding;
    private long contentLength;
    private String contentType;
    private Map<String, List<String>> header;
    private InputStream inputStream;
    private int responseCode;

    public InputStream getContent() throws IllegalStateException, IOException {
        InputStream inputStream = this.inputStream;
        if (inputStream != null) {
            return inputStream;
        }
        throw new IllegalStateException("response getInputstream is null");
    }

    public String getContentEncoding() {
        return this.contentEncoding;
    }

    public long getContentLength() {
        return this.contentLength;
    }

    public String getContentType() {
        return this.contentType;
    }

    public Map<String, List<String>> getHeader() {
        return this.header;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public void setContentEncoding(String str) {
        this.contentEncoding = str;
    }

    public void setContentLength(long j11) {
        this.contentLength = j11;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public void setHeader(Map<String, List<String>> map) {
        this.header = map;
    }

    public void setInputStream(InputStream inputStream) {
        this.inputStream = inputStream;
    }

    public void setResponseCode(int i11) {
        this.responseCode = i11;
    }
}
