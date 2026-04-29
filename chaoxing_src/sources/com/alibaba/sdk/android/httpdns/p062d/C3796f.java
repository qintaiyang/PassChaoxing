package com.alibaba.sdk.android.httpdns.p062d;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p061c.C3788b;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.d.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3796f {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public static C3788b m8112a(String str) {
        str.getClass();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 3201:
                if (str.equals("de")) {
                    c10 = 0;
                    break;
                }
                break;
            case 3331:
                if (str.equals("hk")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3668:
                if (str.equals("sg")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3742:
                if (str.equals("us")) {
                    c10 = 3;
                    break;
                }
                break;
            case 111267:
                if (str.equals(C7227a.f22673m)) {
                    c10 = 4;
                    break;
                }
                break;
        }
        boolean zM8384a = HttpDnsLog.m8384a();
        switch (c10) {
            case 0:
                if (zM8384a) {
                    HttpDnsLog.m8381a("use de region");
                }
                return C3793c.m8106a();
            case 1:
                if (zM8384a) {
                    HttpDnsLog.m8381a("use hk region");
                }
                return C3794d.m8108a();
            case 2:
                if (zM8384a) {
                    HttpDnsLog.m8381a("use sg region");
                }
                return C3797g.m8114a();
            case 3:
                if (zM8384a) {
                    HttpDnsLog.m8381a("use us region");
                }
                return C3791a.m8102a();
            case 4:
                if (zM8384a) {
                    HttpDnsLog.m8381a("use pre region");
                }
                return C3795e.m8110a();
            default:
                if (zM8384a) {
                    HttpDnsLog.m8381a("use default region");
                }
                return C3792b.m8104a();
        }
    }

    /* renamed from: b */
    public static C3788b m8113b(String str) {
        str.getClass();
        switch (str) {
            case "de":
                return C3793c.m8107b();
            case "hk":
                return C3794d.m8109b();
            case "sg":
                return C3797g.m8115b();
            case "us":
                return C3791a.m8103b();
            case "pre":
                return C3795e.m8111b();
            default:
                return C3792b.m8105b();
        }
    }
}
