package com.chaoxing.android.http1.log;

import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class HttpRequest implements Serializable {
    private final long contentLength;
    private final String contentType;
    private final String cookies;
    private final Map<String, String> form;
    private final Map<String, List<String>> headers;
    private final String method;
    private final Map<String, String> queries;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.http1.log.HttpRequest$b */
    public static class C6316b {

        /* renamed from: a */
        public String f19438a;

        /* renamed from: b */
        public String f19439b;

        /* renamed from: c */
        public long f19440c;

        /* renamed from: e */
        public String f19442e;

        /* renamed from: d */
        public Map<String, List<String>> f19441d = new LinkedHashMap();

        /* renamed from: f */
        public Map<String, String> f19443f = new LinkedHashMap();

        /* renamed from: g */
        public Map<String, String> f19444g = new LinkedHashMap();

        /* renamed from: a */
        public HttpRequest m22873a() {
            return new HttpRequest(this);
        }

        /* renamed from: b */
        public C6316b m22874b(long contentLength) {
            this.f19440c = contentLength;
            return this;
        }

        /* renamed from: c */
        public C6316b m22875c(String contentType) {
            this.f19439b = contentType;
            return this;
        }

        /* renamed from: d */
        public C6316b m22876d(String cookies) {
            this.f19442e = cookies;
            return this;
        }

        /* renamed from: e */
        public C6316b m22877e(Map<String, String> form) {
            this.f19444g.clear();
            if (form != null) {
                this.f19444g.putAll(form);
            }
            return this;
        }

        /* renamed from: f */
        public C6316b m22878f(Map<String, List<String>> headers) {
            this.f19441d.clear();
            if (headers != null) {
                this.f19441d.putAll(headers);
            }
            return this;
        }

        /* renamed from: g */
        public C6316b m22879g(String method) {
            this.f19438a = method;
            return this;
        }

        /* renamed from: h */
        public C6316b m22880h(Map<String, String> queries) {
            this.f19443f.clear();
            if (queries != null) {
                this.f19443f.putAll(queries);
            }
            return this;
        }
    }

    private HttpRequest(C6316b builder) {
        this.method = builder.f19438a;
        this.contentType = builder.f19439b;
        this.contentLength = builder.f19440c;
        this.headers = builder.f19441d;
        this.cookies = builder.f19442e;
        this.queries = builder.f19443f;
        this.form = builder.f19444g;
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
        if (!this.queries.isEmpty()) {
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
        if (!this.form.isEmpty()) {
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
