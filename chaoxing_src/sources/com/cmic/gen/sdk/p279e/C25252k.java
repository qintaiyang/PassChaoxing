package com.cmic.gen.sdk.p279e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.cmic.gen.sdk.p272b.C25212a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.e.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25252k {

    /* renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    private static C25252k f95941b;

    /* renamed from: a */
    private final Context f95942a;

    /* renamed from: c */
    private long f95943c = 0;

    /* renamed from: d */
    private String f95944d = "";

    /* renamed from: a */
    public static void m103224a(Context context) {
        f95941b = new C25252k(context);
    }

    /* renamed from: a */
    public static C25252k m103222a() {
        return f95941b;
    }

    private C25252k(Context context) {
        this.f95942a = context;
    }

    /* renamed from: a */
    private String m103223a(String str) {
        str.getClass();
        switch (str) {
            case "45412":
                C25244c.m103188b("SIMUtils", "香港移动");
                return "4";
            case "46000":
            case "46002":
            case "46004":
            case "46007":
                C25244c.m103186a("SIMUtils", "中国移动");
                return "1";
            case "46001":
            case "46006":
            case "46009":
                C25244c.m103186a("SIMUtils", "中国联通");
                return "2";
            case "46003":
            case "46005":
            case "46011":
                C25244c.m103186a("SIMUtils", "中国电信");
                return "3";
            default:
                return "0";
        }
    }

    /* renamed from: b */
    public String m103227b() {
        try {
            int iM103022a = C25212a.m103013a().m103017b().m103022a();
            if (iM103022a >= 0) {
                return Integer.toString(iM103022a);
            }
            return "";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public String m103225a(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            str = m103226a(z11);
        }
        return m103223a(str);
    }

    /* renamed from: a */
    public String m103226a(boolean z11) {
        if (!z11) {
            return "";
        }
        if (System.currentTimeMillis() - this.f95943c > 3000) {
            this.f95943c = System.currentTimeMillis();
            TelephonyManager telephonyManager = (TelephonyManager) this.f95942a.getSystemService("phone");
            if (telephonyManager != null) {
                this.f95944d = telephonyManager.getSimOperator();
                C25244c.m103188b("SIMUtils", "getSimOperator SysOperator= " + this.f95944d);
                return this.f95944d;
            }
            return "";
        }
        C25244c.m103188b("SIMUtils", "使用缓存operator Operator= " + this.f95944d);
        return this.f95944d;
    }
}
