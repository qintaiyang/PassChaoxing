package com.umeng.umzid;

import android.text.TextUtils;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.umzid.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31493b implements HostnameVerifier {

    /* renamed from: a */
    public final /* synthetic */ String f120918a;

    public C31493b(String str) {
        this.f120918a = str;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f120918a.equalsIgnoreCase(str) || "pre-aaid.umeng.com".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
