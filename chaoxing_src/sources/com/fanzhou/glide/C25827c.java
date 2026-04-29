package com.fanzhou.glide;

import android.content.res.Resources;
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
import com.bumptech.glide.request.AbstractC5569a;
import com.bumptech.glide.request.C5576h;
import p758m3.C37614d;
import p758m3.InterfaceC37612b;
import p758m3.InterfaceC37618h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.glide.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25827c extends C5576h implements Cloneable {

    /* renamed from: C0 */
    public static C25827c f98852C0;

    /* renamed from: P0 */
    public static C25827c f98853P0;

    /* renamed from: V0 */
    public static C25827c f98854V0;

    /* renamed from: W0 */
    public static C25827c f98855W0;

    /* renamed from: X0 */
    public static C25827c f98856X0;

    /* renamed from: Y0 */
    public static C25827c f98857Y0;

    @NonNull
    @CheckResult
    /* renamed from: B1 */
    public static C25827c m105423B1() {
        if (f98855W0 == null) {
            f98855W0 = new C25827c().mo18317n().mo18306e();
        }
        return f98855W0;
    }

    @NonNull
    @CheckResult
    /* renamed from: B2 */
    public static C25827c m105424B2(@FloatRange(from = 0.0d, m969to = 1.0d) float value) {
        return new C25827c().mo18270G0(value);
    }

    @NonNull
    @CheckResult
    /* renamed from: D2 */
    public static C25827c m105425D2(boolean skipMemoryCache) {
        return new C25827c().mo18272H0(skipMemoryCache);
    }

    @NonNull
    @CheckResult
    /* renamed from: E1 */
    public static C25827c m105426E1(@NonNull Class<?> clazz) {
        return new C25827c().mo18321q(clazz);
    }

    @NonNull
    @CheckResult
    /* renamed from: G2 */
    public static C25827c m105427G2(@IntRange(from = 0) int value) {
        return new C25827c().mo18276J0(value);
    }

    @NonNull
    @CheckResult
    /* renamed from: H1 */
    public static C25827c m105428H1(@NonNull AbstractC5467h strategy) {
        return new C25827c().mo18325s(strategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: L1 */
    public static C25827c m105429L1(@NonNull DownsampleStrategy strategy) {
        return new C25827c().mo18331v(strategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: N1 */
    public static C25827c m105430N1(@NonNull Bitmap.CompressFormat format) {
        return new C25827c().mo18333w(format);
    }

    @NonNull
    @CheckResult
    /* renamed from: P1 */
    public static C25827c m105431P1(@IntRange(from = 0, m970to = 100) int value) {
        return new C25827c().mo18335x(value);
    }

    @NonNull
    @CheckResult
    /* renamed from: S1 */
    public static C25827c m105432S1(@DrawableRes int id2) {
        return new C25827c().mo18337y(id2);
    }

    @NonNull
    @CheckResult
    /* renamed from: T1 */
    public static C25827c m105433T1(@Nullable Drawable drawable) {
        return new C25827c().mo18339z(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: X1 */
    public static C25827c m105434X1() {
        if (f98852C0 == null) {
            f98852C0 = new C25827c().mo18261C().mo18306e();
        }
        return f98852C0;
    }

    @NonNull
    @CheckResult
    /* renamed from: Z1 */
    public static C25827c m105435Z1(@NonNull DecodeFormat format) {
        return new C25827c().mo18263D(format);
    }

    @NonNull
    @CheckResult
    /* renamed from: b2 */
    public static C25827c m105436b2(@IntRange(from = 0) long value) {
        return new C25827c().mo18265E(value);
    }

    @NonNull
    @CheckResult
    /* renamed from: d2 */
    public static C25827c m105437d2() {
        if (f98857Y0 == null) {
            f98857Y0 = new C25827c().mo18327t().mo18306e();
        }
        return f98857Y0;
    }

    @NonNull
    @CheckResult
    /* renamed from: e2 */
    public static C25827c m105438e2() {
        if (f98856X0 == null) {
            f98856X0 = new C25827c().mo18329u().mo18306e();
        }
        return f98856X0;
    }

    @NonNull
    @CheckResult
    /* renamed from: g2 */
    public static <T> C25827c m105439g2(@NonNull C37614d<T> option, @NonNull T t11) {
        return new C25827c().mo18266E0(option, t11);
    }

    @NonNull
    @CheckResult
    /* renamed from: p2 */
    public static C25827c m105440p2(int size) {
        return new C25827c().mo18332v0(size);
    }

    @NonNull
    @CheckResult
    /* renamed from: q2 */
    public static C25827c m105441q2(int width, int height) {
        return new C25827c().mo18334w0(width, height);
    }

    @NonNull
    @CheckResult
    /* renamed from: t2 */
    public static C25827c m105442t2(@DrawableRes int id2) {
        return new C25827c().mo18336x0(id2);
    }

    @NonNull
    @CheckResult
    /* renamed from: u2 */
    public static C25827c m105443u2(@Nullable Drawable drawable) {
        return new C25827c().mo18338y0(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: v1 */
    public static C25827c m105444v1(@NonNull InterfaceC37618h<Bitmap> transformation) {
        return new C25827c().mo18284N0(transformation);
    }

    @NonNull
    @CheckResult
    /* renamed from: w2 */
    public static C25827c m105445w2(@NonNull Priority priority) {
        return new C25827c().mo18340z0(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: x1 */
    public static C25827c m105446x1() {
        if (f98854V0 == null) {
            f98854V0 = new C25827c().mo18308f().mo18306e();
        }
        return f98854V0;
    }

    @NonNull
    @CheckResult
    /* renamed from: z1 */
    public static C25827c m105447z1() {
        if (f98853P0 == null) {
            f98853P0 = new C25827c().mo18309g().mo18306e();
        }
        return f98853P0;
    }

    @NonNull
    @CheckResult
    /* renamed from: z2 */
    public static C25827c m105448z2(@NonNull InterfaceC37612b key) {
        return new C25827c().mo18268F0(key);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: A1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18317n() {
        return (C25827c) super.mo18317n();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: A2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18270G0(@FloatRange(from = 0.0d, m969to = 1.0d) float value) {
        return (C25827c) super.mo18270G0(value);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @CheckResult
    /* renamed from: C1, reason: merged with bridge method [inline-methods] */
    public C25827c mo17549o() {
        return (C25827c) super.mo17549o();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: C2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18272H0(boolean skip) {
        return (C25827c) super.mo18272H0(skip);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: D1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18321q(@NonNull Class<?> clazz) {
        return (C25827c) super.mo18321q(clazz);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: E2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18274I0(@Nullable Resources.Theme theme) {
        return (C25827c) super.mo18274I0(theme);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: F1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18323r() {
        return (C25827c) super.mo18323r();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: F2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18276J0(@IntRange(from = 0) int value) {
        return (C25827c) super.mo18276J0(value);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: G1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18325s(@NonNull AbstractC5467h strategy) {
        return (C25827c) super.mo18325s(strategy);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: H2, reason: merged with bridge method [inline-methods] */
    public <Y> C25827c mo18280L0(@NonNull Class<Y> clazz, @NonNull InterfaceC37618h<Y> transformation) {
        return (C25827c) super.mo18280L0(clazz, transformation);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: I1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18327t() {
        return (C25827c) super.mo18327t();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: I2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18284N0(@NonNull InterfaceC37618h<Bitmap> transformation) {
        return (C25827c) super.mo18284N0(transformation);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: J1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18329u() {
        return (C25827c) super.mo18329u();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @SafeVarargs
    @CheckResult
    /* renamed from: J2, reason: merged with bridge method [inline-methods] */
    public final C25827c mo18288P0(@NonNull InterfaceC37618h<Bitmap>... transformations) {
        return (C25827c) super.mo18288P0(transformations);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: K1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18331v(@NonNull DownsampleStrategy strategy) {
        return (C25827c) super.mo18331v(strategy);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @Deprecated
    @SafeVarargs
    @CheckResult
    /* renamed from: K2, reason: merged with bridge method [inline-methods] */
    public final C25827c mo18290Q0(@NonNull InterfaceC37618h<Bitmap>... transformations) {
        return (C25827c) super.mo18290Q0(transformations);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: L2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18292R0(boolean flag) {
        return (C25827c) super.mo18292R0(flag);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: M1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18333w(@NonNull Bitmap.CompressFormat format) {
        return (C25827c) super.mo18333w(format);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: M2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18294S0(boolean flag) {
        return (C25827c) super.mo18294S0(flag);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: O1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18335x(@IntRange(from = 0, m970to = 100) int value) {
        return (C25827c) super.mo18335x(value);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: Q1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18337y(@DrawableRes int id2) {
        return (C25827c) super.mo18337y(id2);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: R1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18339z(@Nullable Drawable drawable) {
        return (C25827c) super.mo18339z(drawable);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: U1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18257A(@DrawableRes int id2) {
        return (C25827c) super.mo18257A(id2);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: V1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18259B(@Nullable Drawable drawable) {
        return (C25827c) super.mo18259B(drawable);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: W1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18261C() {
        return (C25827c) super.mo18261C();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: Y1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18263D(@NonNull DecodeFormat format) {
        return (C25827c) super.mo18263D(format);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: a2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18265E(@IntRange(from = 0) long value) {
        return (C25827c) super.mo18265E(value);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    /* renamed from: c2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18315l0() {
        return (C25827c) super.mo18315l0();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: f2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18316m0(boolean flag) {
        return (C25827c) super.mo18316m0(flag);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: h2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18318n0() {
        return (C25827c) super.mo18318n0();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: i2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18319o0() {
        return (C25827c) super.mo18319o0();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: j2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18320p0() {
        return (C25827c) super.mo18320p0();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: k2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18322q0() {
        return (C25827c) super.mo18322q0();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: l2, reason: merged with bridge method [inline-methods] */
    public <Y> C25827c mo18328t0(@NonNull Class<Y> clazz, @NonNull InterfaceC37618h<Y> transformation) {
        return (C25827c) super.mo18328t0(clazz, transformation);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: m2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18330u0(@NonNull InterfaceC37618h<Bitmap> transformation) {
        return (C25827c) super.mo18330u0(transformation);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: n2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18332v0(int size) {
        return (C25827c) super.mo18332v0(size);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: o2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18334w0(int width, int height) {
        return (C25827c) super.mo18334w0(width, height);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: r2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18336x0(@DrawableRes int id2) {
        return (C25827c) super.mo18336x0(id2);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: s2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18338y0(@Nullable Drawable drawable) {
        return (C25827c) super.mo18338y0(drawable);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: t1, reason: merged with bridge method [inline-methods] */
    public C25827c mo17535b(@NonNull AbstractC5569a<?> options) {
        return (C25827c) super.mo17535b(options);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    /* renamed from: u1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18306e() {
        return (C25827c) super.mo18306e();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: v2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18340z0(@NonNull Priority priority) {
        return (C25827c) super.mo18340z0(priority);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: w1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18308f() {
        return (C25827c) super.mo18308f();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: x2, reason: merged with bridge method [inline-methods] */
    public <Y> C25827c mo18266E0(@NonNull C37614d<Y> option, @NonNull Y y11) {
        return (C25827c) super.mo18266E0(option, y11);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: y1, reason: merged with bridge method [inline-methods] */
    public C25827c mo18309g() {
        return (C25827c) super.mo18309g();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: y2, reason: merged with bridge method [inline-methods] */
    public C25827c mo18268F0(@NonNull InterfaceC37612b key) {
        return (C25827c) super.mo18268F0(key);
    }
}
