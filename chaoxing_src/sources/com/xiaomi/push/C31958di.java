package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.xiaomi.push.service.C32154ah;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.di */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31958di {
    /* renamed from: a */
    public static byte[] m129168a(String str, byte[] bArr) {
        byte[] bArrM128721a = C31893ay.m128721a(str);
        try {
            m129166a(bArrM128721a);
            return C32057h.m130122a(bArrM128721a, bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m129169b(String str, byte[] bArr) {
        byte[] bArrM128721a = C31893ay.m128721a(str);
        try {
            m129166a(bArrM128721a);
            return C32057h.m130123b(bArrM128721a, bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static void m129166a(byte[] bArr) {
        if (bArr.length >= 2) {
            bArr[0] = ISO7816.SW1_63;
            bArr[1] = 100;
        }
    }

    /* renamed from: a */
    public static boolean m129167a(Context context, String str, long j11) {
        return C32154ah.m130805a(context).m130817a(EnumC32041gk.DCJobMutualSwitch.m129895a(), false) && (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) && !C31871ac.m128574a(context, str, j11);
    }
}
