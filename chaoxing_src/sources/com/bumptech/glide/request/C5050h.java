package com.bumptech.glide.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.mapapi.map.WeightedLatLng;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.AbstractC4941h;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.chaoxing.aicore.request.DeepSeekRequester;
import p275m3.C6225d;
import p275m3.InterfaceC6223b;
import p275m3.InterfaceC6229h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.request.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5050h extends AbstractC5043a<C5050h> {

    /* renamed from: V */
    @Nullable
    public static C5050h f14802V;

    /* renamed from: W */
    @Nullable
    public static C5050h f14803W;

    /* renamed from: X */
    @Nullable
    public static C5050h f14804X;

    /* renamed from: Y */
    @Nullable
    public static C5050h f14805Y;

    /* renamed from: Z */
    @Nullable
    public static C5050h f14806Z;

    /* renamed from: a0 */
    @Nullable
    public static C5050h f14807a0;

    /* renamed from: b0 */
    @Nullable
    public static C5050h f14808b0;

    /* renamed from: c0 */
    @Nullable
    public static C5050h f14809c0;

    @NonNull
    @CheckResult
    /* renamed from: T0 */
    public static C5050h m15083T0(@NonNull InterfaceC6229h<Bitmap> interfaceC6229h) {
        return new C5050h().m15014N0(interfaceC6229h);
    }

    @NonNull
    @CheckResult
    /* renamed from: U0 */
    public static C5050h m15084U0() {
        if (f14806Z == null) {
            f14806Z = new C5050h().m15038f().m15036e();
        }
        return f14806Z;
    }

    @NonNull
    @CheckResult
    /* renamed from: V0 */
    public static C5050h m15085V0() {
        if (f14805Y == null) {
            f14805Y = new C5050h().m15039g().m15036e();
        }
        return f14805Y;
    }

    @NonNull
    @CheckResult
    /* renamed from: W0 */
    public static C5050h m15086W0() {
        if (f14807a0 == null) {
            f14807a0 = new C5050h().m15047n().m15036e();
        }
        return f14807a0;
    }

    @NonNull
    @CheckResult
    /* renamed from: X0 */
    public static C5050h m15087X0(@NonNull Class<?> cls) {
        return new C5050h().m15051q(cls);
    }

    @NonNull
    @CheckResult
    /* renamed from: Y0 */
    public static C5050h m15088Y0(@NonNull AbstractC4941h abstractC4941h) {
        return new C5050h().m15055s(abstractC4941h);
    }

    @NonNull
    @CheckResult
    /* renamed from: Z0 */
    public static C5050h m15089Z0(@NonNull DownsampleStrategy downsampleStrategy) {
        return new C5050h().m15061v(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: a1 */
    public static C5050h m15090a1(@NonNull Bitmap.CompressFormat compressFormat) {
        return new C5050h().m15063w(compressFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: b1 */
    public static C5050h m15091b1(@IntRange(from = 0, m34to = DeepSeekRequester.f15488e) int i9) {
        return new C5050h().m15065x(i9);
    }

    @NonNull
    @CheckResult
    /* renamed from: c1 */
    public static C5050h m15092c1(@DrawableRes int i9) {
        return new C5050h().m15067y(i9);
    }

    @NonNull
    @CheckResult
    /* renamed from: d1 */
    public static C5050h m15093d1(@Nullable Drawable drawable) {
        return new C5050h().m15069z(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: e1 */
    public static C5050h m15094e1() {
        if (f14804X == null) {
            f14804X = new C5050h().m14991C().m15036e();
        }
        return f14804X;
    }

    @NonNull
    @CheckResult
    /* renamed from: f1 */
    public static C5050h m15095f1(@NonNull DecodeFormat decodeFormat) {
        return new C5050h().m14993D(decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: g1 */
    public static C5050h m15096g1(@IntRange(from = 0) long j9) {
        return new C5050h().m14995E(j9);
    }

    @NonNull
    @CheckResult
    /* renamed from: h1 */
    public static C5050h m15097h1() {
        if (f14809c0 == null) {
            f14809c0 = new C5050h().m15057t().m15036e();
        }
        return f14809c0;
    }

    @NonNull
    @CheckResult
    /* renamed from: i1 */
    public static C5050h m15098i1() {
        if (f14808b0 == null) {
            f14808b0 = new C5050h().m15059u().m15036e();
        }
        return f14808b0;
    }

    @NonNull
    @CheckResult
    /* renamed from: j1 */
    public static <T> C5050h m15099j1(@NonNull C6225d<T> c6225d, @NonNull T t9) {
        return new C5050h().m14996E0(c6225d, t9);
    }

    @NonNull
    @CheckResult
    /* renamed from: l1 */
    public static C5050h m15101l1(int i9, int i10) {
        return new C5050h().m15064w0(i9, i10);
    }

    @NonNull
    @CheckResult
    /* renamed from: m1 */
    public static C5050h m15102m1(@DrawableRes int i9) {
        return new C5050h().m15066x0(i9);
    }

    @NonNull
    @CheckResult
    /* renamed from: n1 */
    public static C5050h m15103n1(@Nullable Drawable drawable) {
        return new C5050h().m15068y0(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: o1 */
    public static C5050h m15104o1(@NonNull Priority priority) {
        return new C5050h().m15070z0(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: p1 */
    public static C5050h m15105p1(@NonNull InterfaceC6223b interfaceC6223b) {
        return new C5050h().m14998F0(interfaceC6223b);
    }

    @NonNull
    @CheckResult
    /* renamed from: q1 */
    public static C5050h m15106q1(@FloatRange(from = 0.0d, m33to = WeightedLatLng.DEFAULT_INTENSITY) float f10) {
        return new C5050h().m15000G0(f10);
    }

    @NonNull
    @CheckResult
    /* renamed from: r1 */
    public static C5050h m15107r1(boolean z9) {
        if (z9) {
            if (f14802V == null) {
                f14802V = new C5050h().m15002H0(true).m15036e();
            }
            return f14802V;
        }
        if (f14803W == null) {
            f14803W = new C5050h().m15002H0(false).m15036e();
        }
        return f14803W;
    }

    @NonNull
    @CheckResult
    /* renamed from: s1 */
    public static C5050h m15108s1(@IntRange(from = 0) int i9) {
        return new C5050h().m15006J0(i9);
    }

    @Override // com.bumptech.glide.request.AbstractC5043a
    public boolean equals(Object obj) {
        return (obj instanceof C5050h) && super.equals(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: k1 */
    public static C5050h m15100k1(int i9) {
        return m15101l1(i9, i9);
    }

    @Override // com.bumptech.glide.request.AbstractC5043a
    public int hashCode() {
        return super.hashCode();
    }
}
