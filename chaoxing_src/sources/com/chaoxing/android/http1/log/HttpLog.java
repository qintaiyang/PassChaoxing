package com.chaoxing.android.http1.log;

import androidx.annotation.Nullable;
import com.chaoxing.android.log.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class HttpLog extends Log {
    private final HttpRequest httpRequest;
    private final HttpResponse httpResponse;
    private final HttpTime httpTime;
    private final String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.http1.log.HttpLog$b */
    public static class C6314b {

        /* renamed from: a */
        public String f19434a;

        /* renamed from: b */
        public HttpRequest f19435b;

        /* renamed from: c */
        public HttpResponse f19436c;

        /* renamed from: d */
        public HttpTime f19437d;

        /* renamed from: a */
        public HttpLog m22868a() {
            return new HttpLog(this);
        }

        /* renamed from: b */
        public C6314b m22869b(HttpTime httpTime) {
            this.f19437d = httpTime;
            return this;
        }

        /* renamed from: c */
        public C6314b m22870c(HttpRequest httpRequest) {
            this.f19435b = httpRequest;
            return this;
        }

        /* renamed from: d */
        public C6314b m22871d(HttpResponse httpResponse) {
            this.f19436c = httpResponse;
            return this;
        }

        /* renamed from: e */
        public C6314b m22872e(String url) {
            this.f19434a = url;
            return this;
        }
    }

    private HttpLog(C6314b builder) {
        this.url = builder.f19434a;
        this.httpRequest = builder.f19435b;
        this.httpResponse = builder.f19436c;
        this.httpTime = builder.f19437d;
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
