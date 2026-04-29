package com.bun.miitmdid;

import android.content.Context;
import com.bun.miitmdid.interfaces.IIdentifierListener;
import com.bun.miitmdid.interfaces.IPermissionCallbackListener;
import com.bun.miitmdid.interfaces.IdSupplier;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.bun.miitmdid.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5062e {

    /* renamed from: a */
    public static boolean f14865a;

    /* renamed from: b */
    public static boolean f14866b;

    /* renamed from: c */
    public static AtomicLong f14867c = new AtomicLong(5000);

    /* renamed from: d */
    public static boolean f14868d = true;

    /* renamed from: e */
    public static boolean f14869e = true;

    /* renamed from: f */
    public static boolean f14870f = true;

    public C5062e(boolean z9, long j9) {
        AtomicLong atomicLong;
        C5079m0.m15175a(z9);
        if (j9 <= 0) {
            atomicLong = f14867c;
            j9 = 5000;
        } else {
            atomicLong = f14867c;
        }
        atomicLong.set(j9);
    }

    /* renamed from: a */
    public static native String m15134a();

    /* renamed from: a */
    public static native void m15135a(Context context, IPermissionCallbackListener iPermissionCallbackListener);

    /* renamed from: a */
    public static native boolean m15136a(Context context, String str);

    /* renamed from: b */
    public static native int m15137b();

    /* renamed from: a */
    public final native int m15138a(int i9, IdSupplier idSupplier);

    /* renamed from: a */
    public native int m15139a(Context context, IIdentifierListener iIdentifierListener);

    /* renamed from: a */
    public native void m15140a(boolean z9, boolean z10, boolean z11);

    public C5062e(boolean z9, long j9, boolean z10, boolean z11, boolean z12) {
        AtomicLong atomicLong;
        C5079m0.m15175a(z9);
        if (j9 <= 0) {
            atomicLong = f14867c;
            j9 = 5000;
        } else {
            atomicLong = f14867c;
        }
        atomicLong.set(j9);
        m15140a(z10, z11, z12);
    }
}
