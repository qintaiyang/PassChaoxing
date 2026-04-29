package com.tencent.connect.auth;

import com.tencent.tauth.IUiListener;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.connect.auth.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30326b {

    /* renamed from: a */
    public static C30326b f115450a = null;

    /* renamed from: d */
    static final /* synthetic */ boolean f115451d = true;

    /* renamed from: e */
    private static int f115452e;

    /* renamed from: b */
    public HashMap<String, a> f115453b = new HashMap<>();

    /* renamed from: c */
    public final String f115454c = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.connect.auth.b$a */
    public static class a {

        /* renamed from: a */
        public IUiListener f115455a;

        /* renamed from: b */
        public DialogC30325a f115456b;

        /* renamed from: c */
        public String f115457c;
    }

    /* renamed from: a */
    public static C30326b m122841a() {
        if (f115450a == null) {
            f115450a = new C30326b();
        }
        return f115450a;
    }

    /* renamed from: b */
    public static int m122842b() {
        int i11 = f115452e + 1;
        f115452e = i11;
        return i11;
    }

    /* renamed from: c */
    public String m122844c() {
        int iCeil = (int) Math.ceil((Math.random() * 20.0d) + 3.0d);
        char[] charArray = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
        int length = charArray.length;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < iCeil; i11++) {
            stringBuffer.append(charArray[(int) (Math.random() * length)]);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public String m122843a(a aVar) {
        int iM122842b = m122842b();
        try {
            this.f115453b.put("" + iM122842b, aVar);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return "" + iM122842b;
    }
}
