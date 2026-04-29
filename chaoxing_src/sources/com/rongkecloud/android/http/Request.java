package com.rongkecloud.android.http;

import com.rongkecloud.android.http.listener.HttpCallback;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.HttpHost;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Request {
    public Map<String, Object> extraData;
    public String filePath;
    public HashMap<String, File> files;
    public HttpHost host;
    private volatile boolean isCancel;
    public HttpCallback mHttpCallback;
    public Method method;
    public HashMap<String, String> params;
    public RequestType requestType;
    public String requesterId;
    public int type;
    public String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Method {
        POST,
        GET
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RequestType {
        TEXT,
        FILE
    }

    public Request(int i11, HttpHost httpHost, String str) {
        this.requestType = RequestType.TEXT;
        this.method = Method.POST;
        this.params = new HashMap<>();
        this.files = new HashMap<>();
        this.extraData = new HashMap();
        this.isCancel = false;
        this.type = i11;
        this.host = httpHost;
        this.url = str;
    }

    public synchronized boolean isCancel() {
        return this.isCancel;
    }

    public synchronized void setCalcel(boolean z11) {
        this.isCancel = z11;
    }

    public Request(int i11, String str) {
        this.requestType = RequestType.TEXT;
        this.method = Method.POST;
        this.params = new HashMap<>();
        this.files = new HashMap<>();
        this.extraData = new HashMap();
        this.isCancel = false;
        this.type = i11;
        this.url = str;
        this.method = Method.GET;
    }
}
