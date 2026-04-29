package com.rongkecloud.sdkbase;

import java.io.File;
import java.util.HashMap;
import org.apache.http.HttpHost;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Request {
    public String arg0;
    public String arg1;
    public String filePath;
    public HashMap<String, File> files;
    public HttpHost host;
    private boolean isCanceled;
    public HttpCallback mHttpCallback;
    public Method method;
    public Object obj;
    public HashMap<String, String> params;
    public int processValue;
    public RequestType requestType;
    public String requesterId;
    public long totalUploadFilesSize;
    public int type;
    public String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Method {
        POST,
        GET
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RequestType {
        VALUE,
        TEXT,
        FILE,
        MESSAGE
    }

    public Request(int i11, HttpHost httpHost, String str, RequestType requestType) {
        this(i11, httpHost, str);
        this.requestType = requestType;
    }

    public synchronized void cancelRequest() {
        this.isCanceled = true;
    }

    public synchronized boolean isCanceled() {
        return this.isCanceled;
    }

    public Request(int i11, HttpHost httpHost, String str) {
        this.requestType = RequestType.VALUE;
        this.method = Method.POST;
        this.totalUploadFilesSize = 0L;
        this.processValue = -1;
        this.isCanceled = false;
        this.type = i11;
        this.host = httpHost;
        this.url = str;
    }
}
