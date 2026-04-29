package com.umeng.p465ut.p470b.p471a.p472a;

import android.text.TextUtils;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.b.a.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31513c {
    /* renamed from: g */
    private static String m127277g() throws ClassNotFoundException {
        String str = C31515e.get("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(str)) {
            str = C31515e.get("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(str) ? m127278h() : str;
    }

    /* renamed from: h */
    private static String m127278h() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", null).invoke(null, null);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: e */
    private static String m127275e() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        int iNextInt = new Random().nextInt();
        int iNextInt2 = new Random().nextInt();
        byte[] bytes = C31512b.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = C31512b.getBytes(iNanoTime);
        byte[] bytes3 = C31512b.getBytes(iNextInt);
        byte[] bytes4 = C31512b.getBytes(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, 4);
        System.arraycopy(bytes2, 0, bArr, 4, 4);
        System.arraycopy(bytes3, 0, bArr, 8, 4);
        System.arraycopy(bytes4, 0, bArr, 12, 4);
        return C31511a.m127271a(bArr, 2);
    }

    /* renamed from: f */
    public static String m127276f() {
        String strM127277g = m127277g();
        if (C31514d.isEmpty(strM127277g)) {
            return m127275e();
        }
        return strM127277g;
    }
}
