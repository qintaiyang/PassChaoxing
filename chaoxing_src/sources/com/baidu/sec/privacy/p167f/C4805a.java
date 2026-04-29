package com.baidu.sec.privacy.p167f;

import android.util.Base64;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.baidu.xclient.gdid.C4845a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4805a {

    /* renamed from: a */
    public static byte[] f13668a;

    /* renamed from: a */
    public static String m13572a(byte[] bArr) {
        byte[] bArrM13575b;
        if (bArr != null) {
            try {
                if (bArr.length != 0 && (bArrM13575b = m13575b(m13573a(), bArr)) != null && bArrM13575b.length > 0) {
                    return Base64.encodeToString(bArrM13575b, 0);
                }
                return null;
            } catch (Throwable th) {
                C4807c.m13589a(th);
            }
        }
        return null;
    }

    /* renamed from: b */
    public static byte[] m13575b(byte[] bArr, byte[] bArr2) {
        try {
            return C4845a.m13686a(bArr2, bArr);
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return null;
        }
    }

    /* renamed from: a */
    public static String m13571a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new String(m13574a(m13573a(), Base64.decode(str, 0)));
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m13574a(byte[] bArr, byte[] bArr2) {
        try {
            return C4845a.m13690b(bArr2, bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized byte[] m13573a() {
        byte[] bArr;
        try {
            byte[] bArr2 = f13668a;
            if (bArr2 == null || bArr2.length != 16) {
                f13668a = Base64.decode(new byte[]{InterfaceC3351j.a.f6125q0, InterfaceC3351j.a.f6141y0, 65, InterfaceC3351j.a.f6139x0, InterfaceC3351j.a.f6125q0, 84, 73, InterfaceC3351j.a.f6137w0, InterfaceC3351j.a.f6125q0, InterfaceC3351j.a.f6107h0, InterfaceC3351j.a.f6123p0, 107, 97, 87, InterfaceC3351j.a.f6127r0, 49, 90, InterfaceC3351j.a.f6109i0, 108, 104, 89, 103, 61, 61}, 0);
            }
            bArr = f13668a;
        } finally {
            return bArr;
        }
        return bArr;
    }
}
