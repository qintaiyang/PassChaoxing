package com.coralline.sea01;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25331l0 implements HostnameVerifier {

    /* renamed from: a */
    public final /* synthetic */ String f96423a;

    public C25331l0(C25328k0 c25328k0, String str) {
        this.f96423a = str;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        if (this.f96423a.contains(str)) {
            return true;
        }
        C25291a.m103474a("hostname verify fail,hostname is：", str);
        return false;
    }
}
