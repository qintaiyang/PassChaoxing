package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.load.engine.prefill.C4953d;
import java.util.HashMap;
import p028c4.C2671n;
import p295o3.InterfaceC6324j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.prefill.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4951b {

    /* renamed from: a */
    public final InterfaceC6324j f14356a;

    /* renamed from: b */
    public final InterfaceC4921e f14357b;

    /* renamed from: c */
    public final DecodeFormat f14358c;

    /* renamed from: d */
    public RunnableC4950a f14359d;

    @VisibleForTesting
    /* renamed from: a */
    public C4952c m14622a(C4953d... c4953dArr) {
        long jMo21092e = (this.f14356a.mo21092e() - this.f14356a.getCurrentSize()) + this.f14357b.mo14446e();
        int iM14629c = 0;
        for (C4953d c4953d : c4953dArr) {
            iM14629c += c4953d.m14629c();
        }
        float f10 = jMo21092e / iM14629c;
        HashMap map = new HashMap();
        for (C4953d c4953d2 : c4953dArr) {
            map.put(c4953d2, Integer.valueOf(Math.round(c4953d2.m14629c() * f10) / m14621b(c4953d2)));
        }
        return new C4952c(map);
    }

    /* renamed from: c */
    public void m14623c(C4953d.a... aVarArr) {
        RunnableC4950a runnableC4950a = this.f14359d;
        if (runnableC4950a != null) {
            runnableC4950a.cancel();
        }
        C4953d[] c4953dArr = new C4953d[aVarArr.length];
        for (int i9 = 0; i9 < aVarArr.length; i9++) {
            C4953d.a aVar = aVarArr[i9];
            if (aVar.m14632b() == null) {
                aVar.m14633c(this.f14358c == DecodeFormat.PREFER_ARGB_8888 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            }
            c4953dArr[i9] = aVar.m14631a();
        }
        RunnableC4950a runnableC4950a2 = new RunnableC4950a(this.f14357b, this.f14356a, m14622a(c4953dArr));
        this.f14359d = runnableC4950a2;
        C2671n.m2176x(runnableC4950a2);
    }

    public C4951b(InterfaceC6324j interfaceC6324j, InterfaceC4921e interfaceC4921e, DecodeFormat decodeFormat) {
        this.f14356a = interfaceC6324j;
        this.f14357b = interfaceC4921e;
        this.f14358c = decodeFormat;
    }

    /* renamed from: b */
    public static int m14621b(C4953d c4953d) {
        return C2671n.m2159g(c4953d.m14630d(), c4953d.m14628b(), c4953d.m14627a());
    }
}
