package com.vivo.push.util;

import android.content.Context;
import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31774a {

    /* renamed from: c */
    private static volatile C31774a f121621c;

    /* renamed from: a */
    private byte[] f121622a;

    /* renamed from: b */
    private byte[] f121623b;

    /* renamed from: a */
    public static C31774a m128015a(Context context) {
        if (f121621c == null) {
            synchronized (C31774a.class) {
                try {
                    if (f121621c == null) {
                        f121621c = new C31774a(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f121621c;
    }

    /* renamed from: b */
    public final String m128019b(String str) throws Exception {
        return new String(C31791j.m128102a(C31791j.m128101a(m128016a()), C31791j.m128101a(m128017b()), Base64.decode(str, 2)), "utf-8");
    }

    /* renamed from: b */
    private byte[] m128017b() {
        byte[] bArr = this.f121623b;
        return (bArr == null || bArr.length <= 0) ? C31779ad.m128040b().m128044d() : bArr;
    }

    private C31774a(Context context) {
        C31779ad.m128040b().m128042a(ContextDelegate.getContext(context));
        C31779ad c31779adM128040b = C31779ad.m128040b();
        this.f121622a = c31779adM128040b.m128043c();
        this.f121623b = c31779adM128040b.m128044d();
    }

    /* renamed from: a */
    public final String m128018a(String str) throws Exception {
        String strM128101a = C31791j.m128101a(m128016a());
        String strM128101a2 = C31791j.m128101a(m128017b());
        byte[] bytes = str.getBytes("utf-8");
        SecretKeySpec secretKeySpec = new SecretKeySpec(strM128101a2.getBytes("utf-8"), C37811a.f139583c);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(strM128101a.getBytes("utf-8")));
        return Base64.encodeToString(cipher.doFinal(bytes), 2);
    }

    /* renamed from: a */
    private byte[] m128016a() {
        byte[] bArr = this.f121622a;
        return (bArr == null || bArr.length <= 0) ? C31779ad.m128040b().m128043c() : bArr;
    }
}
