package com.cmic.gen.sdk.p279e;

import android.text.TextUtils;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.p271a.C25199a;
import com.xiaomi.mipush.sdk.Constants;
import java.security.SecureRandom;
import java.util.UUID;
import org.joda.time.DateTimeConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.e.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25259r {

    /* renamed from: a */
    private static final char[] f95958a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public static String m103260a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        char[] cArr = new char[bArr.length * 2];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            char[] cArr2 = f95958a;
            cArr[i11] = cArr2[(b11 >>> 4) & 15];
            i11 += 2;
            cArr[i12] = cArr2[b11 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static String m103264b() {
        return UUID.randomUUID().toString().replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    }

    /* renamed from: c */
    public static String m103266c() {
        return m103268d().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    }

    /* renamed from: c */
    public static void m103267c(C25198a c25198a, String str) {
        if (TextUtils.isEmpty(c25198a.m102908b("interfaceElasped", ""))) {
            c25198a.m102900a("interfaceElasped", str);
            return;
        }
        c25198a.m102900a("interfaceElasped", c25198a.m102907b("interfaceElasped") + ";" + str);
    }

    /* renamed from: b */
    public static void m103265b(C25198a c25198a, String str) {
        if (TextUtils.isEmpty(c25198a.m102908b("interfaceCode", ""))) {
            c25198a.m102900a("interfaceCode", str);
            return;
        }
        c25198a.m102900a("interfaceCode", c25198a.m102907b("interfaceCode") + ";" + str);
    }

    /* renamed from: d */
    private static String m103268d() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: a */
    public static byte[] m103263a() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    /* renamed from: a */
    public static void m103261a(C25198a c25198a, String str) {
        if (TextUtils.isEmpty(c25198a.m102908b("interfaceType", ""))) {
            c25198a.m102900a("interfaceType", str);
            return;
        }
        c25198a.m102900a("interfaceType", c25198a.m102907b("interfaceType") + ";" + str);
    }

    /* renamed from: a */
    public static boolean m103262a(C25199a c25199a) {
        return C25253l.m103230a("logCloseTime", 0L) + ((long) (c25199a.m102934l() * DateTimeConstants.MILLIS_PER_HOUR)) >= System.currentTimeMillis();
    }
}
