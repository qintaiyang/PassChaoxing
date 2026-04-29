package com.bun.miitmdid;

import android.content.Context;
import com.bun.miitmdid.interfaces.IIdentifierListener;
import com.bun.miitmdid.interfaces.IPermissionCallbackListener;
import com.bun.miitmdid.interfaces.IdSupplier;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.bun.miitmdid.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5588e {

    /* renamed from: a */
    public static boolean f16592a;

    /* renamed from: b */
    public static boolean f16593b;

    /* renamed from: c */
    public static AtomicLong f16594c = new AtomicLong(5000);

    /* renamed from: d */
    public static boolean f16595d = true;

    /* renamed from: e */
    public static boolean f16596e = true;

    /* renamed from: f */
    public static boolean f16597f = true;

    public C5588e(boolean z11, long j11) {
        AtomicLong atomicLong;
        C5605m0.m18445a(z11);
        if (j11 <= 0) {
            atomicLong = f16594c;
            j11 = 5000;
        } else {
            atomicLong = f16594c;
        }
        atomicLong.set(j11);
    }

    /* renamed from: a */
    public static native String m18404a();

    /* renamed from: a */
    public static native void m18405a(Context context, IPermissionCallbackListener iPermissionCallbackListener);

    /* renamed from: a */
    public static native boolean m18406a(Context context, String str);

    /* renamed from: b */
    public static native int m18407b();

    /* renamed from: a */
    public final native int m18408a(int i11, IdSupplier idSupplier);

    /* renamed from: a */
    public native int m18409a(Context context, IIdentifierListener iIdentifierListener);

    /* renamed from: a */
    public native void m18410a(boolean z11, boolean z12, boolean z13);

    public C5588e(boolean z11, long j11, boolean z12, boolean z13, boolean z14) {
        AtomicLong atomicLong;
        C5605m0.m18445a(z11);
        if (j11 <= 0) {
            atomicLong = f16594c;
            j11 = 5000;
        } else {
            atomicLong = f16594c;
        }
        atomicLong.set(j11);
        m18410a(z12, z13, z14);
    }
}
