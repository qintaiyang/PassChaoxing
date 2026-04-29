package com.baidu.mshield.p155b.p161f;

import android.util.Base64;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.sec.privacy.p200f.C5333c;
import com.baidu.xclient.gdid.C5371a;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5044a {

    /* renamed from: a */
    public static byte[] f14291a;

    /* renamed from: b */
    public static byte[] f14292b;

    /* renamed from: c */
    public static byte[] f14293c;

    /* renamed from: a */
    public static byte[] m15326a(byte[] bArr, byte[] bArr2) {
        return m15328c(bArr2, bArr);
    }

    /* renamed from: a */
    public static synchronized byte[] m15325a(int i11) {
        byte[] bArr;
        try {
            if (i11 == 16) {
                byte[] bArr2 = f14291a;
                if (bArr2 == null || bArr2.length != 16) {
                    f14291a = Base64.decode(new byte[]{77, InterfaceC3877j.a.f7868y0, 65, InterfaceC3877j.a.f7866x0, 77, 84, 73, InterfaceC3877j.a.f7864w0, 77, 68, InterfaceC3877j.a.f7850p0, 107, ASN1.TAG_ApplTemplate, 87, 78, 49, 90, InterfaceC3877j.a.f7836i0, 108, 104, 89, 103, kotlin.p721io.encoding.Base64.f133528k, kotlin.p721io.encoding.Base64.f133528k}, 0);
                }
                bArr = f14291a;
            } else if (i11 != 24) {
                bArr = new byte[0];
            } else {
                byte[] bArr3 = f14292b;
                if (bArr3 == null || bArr3.length != 24) {
                    f14292b = Base64.decode(new byte[]{84, 88, ISO7816.INS_MANAGE_CHANNEL, 66, 101, 85, 49, 85, 83, 88, 104, 78, 82, 69, ISO7816.INS_MANAGE_CHANNEL, 114, 89, 86, 100, ASN1.TAG_ApplIdentifier, 77, 86, ISO7816.INS_MANAGE_CHANNEL, InterfaceC3877j.a.f7838j0, 98, InterfaceC3877j.a.f7836i0, 104, 90, 90, InterfaceC3877j.a.f7868y0, 48, 57, 10}, 0);
                }
                bArr = f14292b;
            }
        } catch (Throwable th2) {
            byte[] bArr4 = new byte[0];
            C5333c.m16870a(th2);
            bArr = bArr4;
        }
        return bArr;
    }

    /* renamed from: b */
    public static byte[] m15327b(byte[] bArr, byte[] bArr2) {
        return m15329d(bArr2, bArr);
    }

    /* renamed from: c */
    public static byte[] m15328c(byte[] bArr, byte[] bArr2) {
        try {
            return C5371a.m16971b(bArr2, bArr);
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return null;
        }
    }

    /* renamed from: d */
    public static byte[] m15329d(byte[] bArr, byte[] bArr2) {
        try {
            return C5371a.m16967a(bArr2, bArr);
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized byte[] m15324a() {
        byte[] bArr;
        try {
            byte[] bArr2 = f14293c;
            if (bArr2 == null || bArr2.length != 16) {
                f14293c = Base64.decode(new byte[]{78, 68, 65, InterfaceC3877j.a.f7866x0, 77, InterfaceC3877j.a.f7868y0, 85, InterfaceC3877j.a.f7864w0, 78, InterfaceC3877j.a.f7868y0, InterfaceC3877j.a.f7850p0, 108, ASN1.TAG_ApplTemplate, InterfaceC3877j.a.f7836i0, 78, 110, 90, InterfaceC3877j.a.f7858t0, 108, 106, 89, ASN1.TAG_ApplPath, kotlin.p721io.encoding.Base64.f133528k, kotlin.p721io.encoding.Base64.f133528k, 10}, 0);
            }
            bArr = f14293c;
        } finally {
            return bArr;
        }
        return bArr;
    }
}
