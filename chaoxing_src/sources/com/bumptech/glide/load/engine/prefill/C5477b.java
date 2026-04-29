package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.engine.prefill.C5479d;
import java.util.HashMap;
import p058c4.C3116n;
import p800o3.InterfaceC38081j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.prefill.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5477b {

    /* renamed from: a */
    public final InterfaceC38081j f16083a;

    /* renamed from: b */
    public final InterfaceC5447e f16084b;

    /* renamed from: c */
    public final DecodeFormat f16085c;

    /* renamed from: d */
    public RunnableC5476a f16086d;

    @VisibleForTesting
    /* renamed from: a */
    public C5478c m17892a(C5479d... c5479dArr) {
        long jMo156795e = (this.f16083a.mo156795e() - this.f16083a.getCurrentSize()) + this.f16084b.mo17716e();
        int iM17899c = 0;
        for (C5479d c5479d : c5479dArr) {
            iM17899c += c5479d.m17899c();
        }
        float f11 = jMo156795e / iM17899c;
        HashMap map = new HashMap();
        for (C5479d c5479d2 : c5479dArr) {
            map.put(c5479d2, Integer.valueOf(Math.round(c5479d2.m17899c() * f11) / m17891b(c5479d2)));
        }
        return new C5478c(map);
    }

    /* renamed from: c */
    public void m17893c(C5479d.a... aVarArr) {
        RunnableC5476a runnableC5476a = this.f16086d;
        if (runnableC5476a != null) {
            runnableC5476a.cancel();
        }
        C5479d[] c5479dArr = new C5479d[aVarArr.length];
        for (int i11 = 0; i11 < aVarArr.length; i11++) {
            C5479d.a aVar = aVarArr[i11];
            if (aVar.m17902b() == null) {
                aVar.m17903c(this.f16085c == DecodeFormat.PREFER_ARGB_8888 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            }
            c5479dArr[i11] = aVar.m17901a();
        }
        RunnableC5476a runnableC5476a2 = new RunnableC5476a(this.f16084b, this.f16083a, m17892a(c5479dArr));
        this.f16086d = runnableC5476a2;
        C3116n.m5107x(runnableC5476a2);
    }

    public C5477b(InterfaceC38081j interfaceC38081j, InterfaceC5447e interfaceC5447e, DecodeFormat decodeFormat) {
        this.f16083a = interfaceC38081j;
        this.f16084b = interfaceC5447e;
        this.f16085c = decodeFormat;
    }

    /* renamed from: b */
    public static int m17891b(C5479d c5479d) {
        return C3116n.m5090g(c5479d.m17900d(), c5479d.m17898b(), c5479d.m17897a());
    }
}
