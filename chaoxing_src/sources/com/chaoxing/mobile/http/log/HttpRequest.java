package com.chaoxing.mobile.http.log;

import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HttpRequest implements Serializable {
    private final long contentLength;
    private final String contentType;
    private final String cookies;
    private final Map<String, String> form;
    private final Map<String, List<String>> headers;
    private final String method;
    private final Map<String, String> queries;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.http.log.HttpRequest$b */
    public static class C16067b {

        /* renamed from: a */
        public String f57499a;

        /* renamed from: b */
        public String f57500b;

        /* renamed from: c */
        public long f57501c;

        /* renamed from: e */
        public String f57503e;

        /* renamed from: d */
        public Map<String, List<String>> f57502d = new LinkedHashMap();

        /* renamed from: f */
        public Map<String, String> f57504f = new LinkedHashMap();

        /* renamed from: g */
        public Map<String, String> f57505g = new LinkedHashMap();

        /* renamed from: a */
        public HttpRequest m62208a() {
            return new HttpRequest(this);
        }

        /* renamed from: b */
        public C16067b m62209b(long contentLength) {
            this.f57501c = contentLength;
            return this;
        }

        /* renamed from: c */
        public C16067b m62210c(String contentType) {
            this.f57500b = contentType;
            return this;
        }

        /* renamed from: d */
        public C16067b m62211d(String cookies) {
            this.f57503e = cookies;
            return this;
        }

        /* renamed from: e */
        public C16067b m62212e(Map<String, String> form) {
            this.f57505g.clear();
            if (form != null) {
                this.f57505g.putAll(form);
            }
            return this;
        }

        /* renamed from: f */
        public C16067b m62213f(Map<String, List<String>> headers) {
            this.f57502d.clear();
            if (headers != null) {
                this.f57502d.putAll(headers);
            }
            return this;
        }

        /* renamed from: g */
        public C16067b m62214g(String method) {
            this.f57499a = method;
            return this;
        }

        /* renamed from: h */
        public C16067b m62215h(Map<String, String> queries) {
            this.f57504f.clear();
            if (queries != null) {
                this.f57504f.putAll(queries);
            }
            return this;
        }
    }

    private HttpRequest(C16067b builder) {
        this.method = builder.f57499a;
        this.contentType = builder.f57500b;
        this.contentLength = builder.f57501c;
        this.headers = builder.f57502d;
        this.cookies = builder.f57503e;
        this.queries = builder.f57504f;
        this.form = builder.f57505g;
    }

    public long getContentLength() {
        return this.contentLength;
    }

    public String getContentType() {
        return this.contentType;
    }

    public String getCookies() {
        return this.cookies;
    }

    public Map<String, String> getForm() {
        return this.form;
    }

    public Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public String getMethod() {
        return this.method;
    }

    public Map<String, String> getQueries() {
        return this.queries;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("method: ");
        sb2.append(this.method);
        sb2.append('\n');
        sb2.append("contentType: ");
        sb2.append(this.contentType);
        sb2.append('\n');
        sb2.append("contentLength: ");
        sb2.append(this.contentLength);
        sb2.append('\n');
        sb2.append("headers: ");
        sb2.append('[');
        sb2.append('\n');
        Iterator<Map.Entry<String, List<String>>> it = this.headers.entrySet().iterator();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            Object obj = "";
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, List<String>> next = it.next();
            sb2.append("    ");
            sb2.append(next.getKey());
            sb2.append(':');
            List<String> value = next.getValue();
            if (value != null && !value.isEmpty()) {
                if (value.size() == 1) {
                    sb2.append(value.get(0));
                } else {
                    sb2.append('[');
                    int i13 = 0;
                    while (i13 < value.size()) {
                        sb2.append(value.get(i13));
                        sb2.append(i13 < value.size() - 1 ? ',' : "");
                        i13++;
                    }
                    sb2.append(']');
                }
            }
            if (i12 < this.headers.entrySet().size() - 1) {
                obj = ',';
            }
            sb2.append(obj);
            sb2.append('\n');
            i12++;
        }
        sb2.append(']');
        sb2.append('\n');
        sb2.append("cookies: ");
        sb2.append(this.cookies);
        if (this.queries.isEmpty()) {
            sb2.append('\n');
            sb2.append("queries: ");
            sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        } else {
            sb2.append('\n');
            sb2.append("queries: ");
            sb2.append('[');
            sb2.append('\n');
            int i14 = 0;
            for (Map.Entry<String, String> entry : this.queries.entrySet()) {
                sb2.append("    ");
                sb2.append(entry.getKey());
                sb2.append(':');
                sb2.append(entry.getValue());
                sb2.append(i14 < this.queries.entrySet().size() - 1 ? ',' : "");
                sb2.append('\n');
                i14++;
            }
            sb2.append(']');
        }
        if (this.form.isEmpty()) {
            sb2.append('\n');
            sb2.append("form: ");
            sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        } else {
            sb2.append('\n');
            sb2.append("form: ");
            sb2.append('[');
            sb2.append('\n');
            for (Map.Entry<String, String> entry2 : this.form.entrySet()) {
                sb2.append("    ");
                sb2.append(entry2.getKey());
                sb2.append(':');
                sb2.append(entry2.getValue());
                sb2.append(i11 < this.form.entrySet().size() - 1 ? ',' : "");
                sb2.append('\n');
                i11++;
            }
            sb2.append(']');
        }
        return sb2.toString();
    }
}
