package com.bumptech.glide.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import p758m3.C37614d;
import p758m3.InterfaceC37612b;
import p758m3.InterfaceC37618h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.request.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5576h extends AbstractC5569a<C5576h> {

    /* renamed from: V */
    @Nullable
    public static C5576h f16529V;

    /* renamed from: W */
    @Nullable
    public static C5576h f16530W;

    /* renamed from: X */
    @Nullable
    public static C5576h f16531X;

    /* renamed from: Y */
    @Nullable
    public static C5576h f16532Y;

    /* renamed from: Z */
    @Nullable
    public static C5576h f16533Z;

    /* renamed from: a0 */
    @Nullable
    public static C5576h f16534a0;

    /* renamed from: b0 */
    @Nullable
    public static C5576h f16535b0;

    /* renamed from: c0 */
    @Nullable
    public static C5576h f16536c0;

    @NonNull
    @CheckResult
    /* renamed from: T0 */
    public static C5576h m18353T0(@NonNull InterfaceC37618h<Bitmap> interfaceC37618h) {
        return new C5576h().mo18284N0(interfaceC37618h);
    }

    @NonNull
    @CheckResult
    /* renamed from: U0 */
    public static C5576h m18354U0() {
        if (f16533Z == null) {
            f16533Z = new C5576h().mo18308f().mo18306e();
        }
        return f16533Z;
    }

    @NonNull
    @CheckResult
    /* renamed from: V0 */
    public static C5576h m18355V0() {
        if (f16532Y == null) {
            f16532Y = new C5576h().mo18309g().mo18306e();
        }
        return f16532Y;
    }

    @NonNull
    @CheckResult
    /* renamed from: W0 */
    public static C5576h m18356W0() {
        if (f16534a0 == null) {
            f16534a0 = new C5576h().mo18317n().mo18306e();
        }
        return f16534a0;
    }

    @NonNull
    @CheckResult
    /* renamed from: X0 */
    public static C5576h m18357X0(@NonNull Class<?> cls) {
        return new C5576h().mo18321q(cls);
    }

    @NonNull
    @CheckResult
    /* renamed from: Y0 */
    public static C5576h m18358Y0(@NonNull AbstractC5467h abstractC5467h) {
        return new C5576h().mo18325s(abstractC5467h);
    }

    @NonNull
    @CheckResult
    /* renamed from: Z0 */
    public static C5576h m18359Z0(@NonNull DownsampleStrategy downsampleStrategy) {
        return new C5576h().mo18331v(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: a1 */
    public static C5576h m18360a1(@NonNull Bitmap.CompressFormat compressFormat) {
        return new C5576h().mo18333w(compressFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: b1 */
    public static C5576h m18361b1(@IntRange(from = 0, m970to = 100) int i11) {
        return new C5576h().mo18335x(i11);
    }

    @NonNull
    @CheckResult
    /* renamed from: c1 */
    public static C5576h m18362c1(@DrawableRes int i11) {
        return new C5576h().mo18337y(i11);
    }

    @NonNull
    @CheckResult
    /* renamed from: d1 */
    public static C5576h m18363d1(@Nullable Drawable drawable) {
        return new C5576h().mo18339z(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: e1 */
    public static C5576h m18364e1() {
        if (f16531X == null) {
            f16531X = new C5576h().mo18261C().mo18306e();
        }
        return f16531X;
    }

    @NonNull
    @CheckResult
    /* renamed from: f1 */
    public static C5576h m18365f1(@NonNull DecodeFormat decodeFormat) {
        return new C5576h().mo18263D(decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: g1 */
    public static C5576h m18366g1(@IntRange(from = 0) long j11) {
        return new C5576h().mo18265E(j11);
    }

    @NonNull
    @CheckResult
    /* renamed from: h1 */
    public static C5576h m18367h1() {
        if (f16536c0 == null) {
            f16536c0 = new C5576h().mo18327t().mo18306e();
        }
        return f16536c0;
    }

    @NonNull
    @CheckResult
    /* renamed from: i1 */
    public static C5576h m18368i1() {
        if (f16535b0 == null) {
            f16535b0 = new C5576h().mo18329u().mo18306e();
        }
        return f16535b0;
    }

    @NonNull
    @CheckResult
    /* renamed from: j1 */
    public static <T> C5576h m18369j1(@NonNull C37614d<T> c37614d, @NonNull T t11) {
        return new C5576h().mo18266E0(c37614d, t11);
    }

    @NonNull
    @CheckResult
    /* renamed from: l1 */
    public static C5576h m18371l1(int i11, int i12) {
        return new C5576h().mo18334w0(i11, i12);
    }

    @NonNull
    @CheckResult
    /* renamed from: m1 */
    public static C5576h m18372m1(@DrawableRes int i11) {
        return new C5576h().mo18336x0(i11);
    }

    @NonNull
    @CheckResult
    /* renamed from: n1 */
    public static C5576h m18373n1(@Nullable Drawable drawable) {
        return new C5576h().mo18338y0(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: o1 */
    public static C5576h m18374o1(@NonNull Priority priority) {
        return new C5576h().mo18340z0(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: p1 */
    public static C5576h m18375p1(@NonNull InterfaceC37612b interfaceC37612b) {
        return new C5576h().mo18268F0(interfaceC37612b);
    }

    @NonNull
    @CheckResult
    /* renamed from: q1 */
    public static C5576h m18376q1(@FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        return new C5576h().mo18270G0(f11);
    }

    @NonNull
    @CheckResult
    /* renamed from: r1 */
    public static C5576h m18377r1(boolean z11) {
        if (z11) {
            if (f16529V == null) {
                f16529V = new C5576h().mo18272H0(true).mo18306e();
            }
            return f16529V;
        }
        if (f16530W == null) {
            f16530W = new C5576h().mo18272H0(false).mo18306e();
        }
        return f16530W;
    }

    @NonNull
    @CheckResult
    /* renamed from: s1 */
    public static C5576h m18378s1(@IntRange(from = 0) int i11) {
        return new C5576h().mo18276J0(i11);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    public boolean equals(Object obj) {
        return (obj instanceof C5576h) && super.equals(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: k1 */
    public static C5576h m18370k1(int i11) {
        return m18371l1(i11, i11);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    public int hashCode() {
        return super.hashCode();
    }
}
