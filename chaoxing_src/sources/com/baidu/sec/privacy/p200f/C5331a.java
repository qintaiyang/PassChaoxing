package com.baidu.sec.privacy.p200f;

import android.util.Base64;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.baidu.xclient.gdid.C5371a;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5331a {

    /* renamed from: a */
    public static byte[] f15395a;

    /* renamed from: a */
    public static String m16853a(byte[] bArr) {
        byte[] bArrM16856b;
        if (bArr != null) {
            try {
                if (bArr.length != 0 && (bArrM16856b = m16856b(m16854a(), bArr)) != null && bArrM16856b.length > 0) {
                    return Base64.encodeToString(bArrM16856b, 0);
                }
                return null;
            } catch (Throwable th2) {
                C5333c.m16870a(th2);
            }
        }
        return null;
    }

    /* renamed from: b */
    public static byte[] m16856b(byte[] bArr, byte[] bArr2) {
        try {
            return C5371a.m16967a(bArr2, bArr);
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public static String m16852a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new String(m16855a(m16854a(), Base64.decode(str, 0)));
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m16855a(byte[] bArr, byte[] bArr2) {
        try {
            return C5371a.m16971b(bArr2, bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized byte[] m16854a() {
        byte[] bArr;
        try {
            byte[] bArr2 = f15395a;
            if (bArr2 == null || bArr2.length != 16) {
                f15395a = Base64.decode(new byte[]{77, InterfaceC3877j.a.f7868y0, 65, InterfaceC3877j.a.f7866x0, 77, 84, 73, InterfaceC3877j.a.f7864w0, 77, 68, InterfaceC3877j.a.f7850p0, 107, ASN1.TAG_ApplTemplate, 87, 78, 49, 90, InterfaceC3877j.a.f7836i0, 108, 104, 89, 103, kotlin.p721io.encoding.Base64.f133528k, kotlin.p721io.encoding.Base64.f133528k}, 0);
            }
            bArr = f15395a;
        } finally {
            return bArr;
        }
        return bArr;
    }
}
