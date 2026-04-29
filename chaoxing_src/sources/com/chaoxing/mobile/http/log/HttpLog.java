package com.chaoxing.mobile.http.log;

import androidx.annotation.Nullable;
import com.chaoxing.android.log.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HttpLog extends Log {
    private final HttpRequest httpRequest;
    private final HttpResponse httpResponse;
    private final HttpTime httpTime;
    private final String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.http.log.HttpLog$b */
    public static class C16065b {

        /* renamed from: a */
        public String f57495a;

        /* renamed from: b */
        public HttpRequest f57496b;

        /* renamed from: c */
        public HttpResponse f57497c;

        /* renamed from: d */
        public HttpTime f57498d;

        /* renamed from: a */
        public HttpLog m62203a() {
            return new HttpLog(this);
        }

        /* renamed from: b */
        public C16065b m62204b(HttpTime httpTime) {
            this.f57498d = httpTime;
            return this;
        }

        /* renamed from: c */
        public C16065b m62205c(HttpRequest httpRequest) {
            this.f57496b = httpRequest;
            return this;
        }

        /* renamed from: d */
        public C16065b m62206d(HttpResponse httpResponse) {
            this.f57497c = httpResponse;
            return this;
        }

        /* renamed from: e */
        public C16065b m62207e(String url) {
            this.f57495a = url;
            return this;
        }
    }

    private HttpLog(C16065b builder) {
        this.url = builder.f57495a;
        this.httpRequest = builder.f57496b;
        this.httpResponse = builder.f57497c;
        this.httpTime = builder.f57498d;
    }

    @Override // com.chaoxing.android.log.Log
    @Nullable
    public String string() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("url: ");
        sb2.append(this.url);
        sb2.append('\n');
        sb2.append("httpRequest: ");
        if (this.httpRequest != null) {
            str = '\n' + this.httpRequest.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append('\n');
        sb2.append("httpResponse: ");
        if (this.httpResponse != null) {
            str2 = '\n' + this.httpResponse.toString();
        } else {
            str2 = "";
        }
        sb2.append(str2);
        sb2.append('\n');
        sb2.append("httpTime: ");
        HttpTime httpTime = this.httpTime;
        sb2.append(httpTime != null ? httpTime.toString() : "");
        return sb2.toString();
    }
}
