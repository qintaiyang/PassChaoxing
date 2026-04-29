package com.chaoxing.android.cxcamera;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxcamera.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6211i<T> {

    /* renamed from: a */
    public final CaptureType f19112a;

    /* renamed from: b */
    public final T f19113b;

    /* renamed from: c */
    @Nullable
    public final Throwable f19114c;

    /* renamed from: a */
    public static <T> C6211i<T> m22408a(@NonNull CaptureType captureType, Throwable th2) {
        return new C6211i<>(captureType, null, th2);
    }

    /* renamed from: c */
    public static <T> C6211i<T> m22409c(@NonNull CaptureType captureType, T t11) {
        return new C6211i<>(captureType, t11, null);
    }

    /* renamed from: b */
    public boolean m22410b() {
        return this.f19113b != null;
    }

    public C6211i(@NonNull CaptureType captureType, T t11, @Nullable Throwable th2) {
        this.f19112a = captureType;
        this.f19113b = t11;
        this.f19114c = th2;
    }
}
