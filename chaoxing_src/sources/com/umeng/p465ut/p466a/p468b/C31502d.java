package com.umeng.p465ut.p466a.p468b;

import android.text.TextUtils;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.a.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31502d implements HostnameVerifier {

    /* renamed from: a */
    public String f120931a;

    public boolean equals(Object obj) {
        if (TextUtils.isEmpty(this.f120931a) || !(obj instanceof C31502d)) {
            return false;
        }
        String str = ((C31502d) obj).f120931a;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f120931a.equals(str);
    }

    public C31502d(String str) {
        this.f120931a = str;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return HttpsURLConnection.getDefaultHostnameVerifier().verify(this.f120931a, sSLSession);
    }
}
