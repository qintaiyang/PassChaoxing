package com.alibaba.sdk.android.httpdns.p095d;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p094c.C4314b;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.d.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4322f {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public static C4314b m11394a(String str) {
        str.getClass();
        char c11 = 65535;
        switch (str.hashCode()) {
            case 3201:
                if (str.equals(SocializeProtocolConstants.PROTOCOL_KEY_DE)) {
                    c11 = 0;
                    break;
                }
                break;
            case 3331:
                if (str.equals("hk")) {
                    c11 = 1;
                    break;
                }
                break;
            case 3668:
                if (str.equals("sg")) {
                    c11 = 2;
                    break;
                }
                break;
            case 3742:
                if (str.equals("us")) {
                    c11 = 3;
                    break;
                }
                break;
            case 111267:
                if (str.equals(C40111a.f146203m)) {
                    c11 = 4;
                    break;
                }
                break;
        }
        boolean zM11666a = HttpDnsLog.m11666a();
        switch (c11) {
            case 0:
                if (zM11666a) {
                    HttpDnsLog.m11663a("use de region");
                }
                return C4319c.m11388a();
            case 1:
                if (zM11666a) {
                    HttpDnsLog.m11663a("use hk region");
                }
                return C4320d.m11390a();
            case 2:
                if (zM11666a) {
                    HttpDnsLog.m11663a("use sg region");
                }
                return C4323g.m11396a();
            case 3:
                if (zM11666a) {
                    HttpDnsLog.m11663a("use us region");
                }
                return C4317a.m11384a();
            case 4:
                if (zM11666a) {
                    HttpDnsLog.m11663a("use pre region");
                }
                return C4321e.m11392a();
            default:
                if (zM11666a) {
                    HttpDnsLog.m11663a("use default region");
                }
                return C4318b.m11386a();
        }
    }

    /* renamed from: b */
    public static C4314b m11395b(String str) {
        str.getClass();
        switch (str) {
            case "de":
                return C4319c.m11389b();
            case "hk":
                return C4320d.m11391b();
            case "sg":
                return C4323g.m11397b();
            case "us":
                return C4317a.m11385b();
            case "pre":
                return C4321e.m11393b();
            default:
                return C4318b.m11387b();
        }
    }
}
