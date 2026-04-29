package com.baidu.mshield.p122b.p128f;

import android.util.Base64;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.sec.privacy.p167f.C4807c;
import com.baidu.xclient.gdid.C4845a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4518a {

    /* renamed from: a */
    public static byte[] f12564a;

    /* renamed from: b */
    public static byte[] f12565b;

    /* renamed from: c */
    public static byte[] f12566c;

    /* renamed from: a */
    public static byte[] m12045a(byte[] bArr, byte[] bArr2) {
        return m12047c(bArr2, bArr);
    }

    /* renamed from: a */
    public static synchronized byte[] m12044a(int i9) {
        byte[] bArr;
        try {
            if (i9 == 16) {
                byte[] bArr2 = f12564a;
                if (bArr2 == null || bArr2.length != 16) {
                    f12564a = Base64.decode(new byte[]{InterfaceC3351j.a.f6125q0, InterfaceC3351j.a.f6141y0, 65, InterfaceC3351j.a.f6139x0, InterfaceC3351j.a.f6125q0, 84, 73, InterfaceC3351j.a.f6137w0, InterfaceC3351j.a.f6125q0, InterfaceC3351j.a.f6107h0, InterfaceC3351j.a.f6123p0, 107, 97, 87, InterfaceC3351j.a.f6127r0, 49, 90, InterfaceC3351j.a.f6109i0, 108, 104, 89, 103, 61, 61}, 0);
                }
                bArr = f12564a;
            } else if (i9 != 24) {
                bArr = new byte[0];
            } else {
                byte[] bArr3 = f12565b;
                if (bArr3 == null || bArr3.length != 24) {
                    f12565b = Base64.decode(new byte[]{84, 88, 112, 66, 101, 85, 49, 85, 83, 88, 104, InterfaceC3351j.a.f6127r0, 82, 69, 112, 114, 89, 86, 100, 79, InterfaceC3351j.a.f6125q0, 86, 112, InterfaceC3351j.a.f6111j0, 98, InterfaceC3351j.a.f6109i0, 104, 90, 90, InterfaceC3351j.a.f6141y0, InterfaceC3351j.a.f6099d0, 57, 10}, 0);
                }
                bArr = f12565b;
            }
        } catch (Throwable th) {
            byte[] bArr4 = new byte[0];
            C4807c.m13589a(th);
            bArr = bArr4;
        }
        return bArr;
    }

    /* renamed from: b */
    public static byte[] m12046b(byte[] bArr, byte[] bArr2) {
        return m12048d(bArr2, bArr);
    }

    /* renamed from: c */
    public static byte[] m12047c(byte[] bArr, byte[] bArr2) {
        try {
            return C4845a.m13690b(bArr2, bArr);
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return null;
        }
    }

    /* renamed from: d */
    public static byte[] m12048d(byte[] bArr, byte[] bArr2) {
        try {
            return C4845a.m13686a(bArr2, bArr);
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized byte[] m12043a() {
        byte[] bArr;
        try {
            byte[] bArr2 = f12566c;
            if (bArr2 == null || bArr2.length != 16) {
                f12566c = Base64.decode(new byte[]{InterfaceC3351j.a.f6127r0, InterfaceC3351j.a.f6107h0, 65, InterfaceC3351j.a.f6139x0, InterfaceC3351j.a.f6125q0, InterfaceC3351j.a.f6141y0, 85, InterfaceC3351j.a.f6137w0, InterfaceC3351j.a.f6127r0, InterfaceC3351j.a.f6141y0, InterfaceC3351j.a.f6123p0, 108, 97, InterfaceC3351j.a.f6109i0, InterfaceC3351j.a.f6127r0, 110, 90, InterfaceC3351j.a.f6131t0, 108, 106, 89, 81, 61, 61, 10}, 0);
            }
            bArr = f12566c;
        } finally {
            return bArr;
        }
        return bArr;
    }
}
