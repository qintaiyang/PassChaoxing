package com.chaoxing.android.http1.log;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class HttpResponse implements Serializable {
    private final String body;
    private final int code;
    private final long contentLength;
    private final String contentType;
    private final Map<String, List<String>> headers;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.http1.log.HttpResponse$b */
    public static class C6318b {

        /* renamed from: a */
        public int f19445a;

        /* renamed from: b */
        public Map<String, List<String>> f19446b;

        /* renamed from: c */
        public String f19447c;

        /* renamed from: d */
        public long f19448d;

        /* renamed from: e */
        public String f19449e;

        /* renamed from: a */
        public HttpResponse m22881a() {
            return new HttpResponse(this);
        }

        /* renamed from: b */
        public C6318b m22882b(String body) {
            this.f19449e = body;
            return this;
        }

        /* renamed from: c */
        public C6318b m22883c(int code) {
            this.f19445a = code;
            return this;
        }

        /* renamed from: d */
        public C6318b m22884d(long contentLength) {
            this.f19448d = contentLength;
            return this;
        }

        /* renamed from: e */
        public C6318b m22885e(String contentType) {
            this.f19447c = contentType;
            return this;
        }

        /* renamed from: f */
        public C6318b m22886f(Map<String, List<String>> headers) {
            this.f19446b = headers;
            return this;
        }
    }

    private HttpResponse(C6318b builder) {
        this.code = builder.f19445a;
        this.headers = builder.f19446b;
        this.contentType = builder.f19447c;
        this.contentLength = builder.f19448d;
        this.body = builder.f19449e;
    }

    public int getCode() {
        return this.code;
    }

    public long getContentLength() {
        return this.contentLength;
    }

    public String getContentType() {
        return this.contentType;
    }

    public Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("code: ");
        sb2.append(this.code);
        sb2.append('\n');
        sb2.append("headers: ");
        sb2.append('[');
        sb2.append('\n');
        int i11 = 0;
        for (Map.Entry<String, List<String>> entry : this.headers.entrySet()) {
            sb2.append("    ");
            sb2.append(entry.getKey());
            sb2.append(':');
            List<String> value = entry.getValue();
            Object obj = "";
            if (value != null && !value.isEmpty()) {
                if (value.size() == 1) {
                    sb2.append(value.get(0));
                } else {
                    sb2.append('[');
                    int i12 = 0;
                    while (i12 < value.size()) {
                        sb2.append(value.get(i12));
                        sb2.append(i12 < value.size() - 1 ? ',' : "");
                        i12++;
                    }
                    sb2.append(']');
                }
            }
            if (i11 < this.headers.entrySet().size() - 1) {
                obj = ',';
            }
            sb2.append(obj);
            sb2.append('\n');
            i11++;
        }
        sb2.append(']');
        sb2.append('\n');
        sb2.append("contentType: ");
        sb2.append(this.contentType);
        sb2.append('\n');
        sb2.append("contentLength: ");
        sb2.append(this.contentLength);
        sb2.append('\n');
        sb2.append("body: ");
        sb2.append(this.body);
        return sb2.toString();
    }
}
