package com.fanzhou.glide;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.AbstractC5416l;
import com.bumptech.glide.C5414j;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.request.AbstractC5569a;
import com.bumptech.glide.request.InterfaceC5575g;
import java.io.File;
import java.net.URL;
import java.util.List;
import p758m3.C37614d;
import p758m3.InterfaceC37612b;
import p758m3.InterfaceC37618h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.glide.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25828d<TranscodeType> extends C5414j<TranscodeType> implements Cloneable {
    public C25828d(@NonNull Class<TranscodeType> transcodeClass, @NonNull C5414j<?> other) {
        super(transcodeClass, other);
    }

    public C25828d(@NonNull ComponentCallbacks2C5403c glide, @NonNull ComponentCallbacks2C5415k requestManager, @NonNull Class<TranscodeType> transcodeClass, @NonNull Context context) {
        super(glide, requestManager, transcodeClass, context);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: h2, reason: merged with bridge method [inline-methods] */
    public C25828d<File> mo17539e1() {
        return new C25828d(File.class, this).mo17535b(C5414j.f15755Z0);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: A2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18332v0(int size) {
        return (C25828d) super.mo18332v0(size);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: B2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18334w0(int width, int height) {
        return (C25828d) super.mo18334w0(width, height);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: C2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18336x0(@DrawableRes int id2) {
        return (C25828d) super.mo18336x0(id2);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: D2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18338y0(@Nullable Drawable drawable) {
        return (C25828d) super.mo18338y0(drawable);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: E2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18340z0(@NonNull Priority priority) {
        return (C25828d) super.mo18340z0(priority);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: F2, reason: merged with bridge method [inline-methods] */
    public <Y> C25828d<TranscodeType> mo18266E0(@NonNull C37614d<Y> option, @NonNull Y y11) {
        return (C25828d) super.mo18266E0(option, y11);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: G2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18268F0(@NonNull InterfaceC37612b key) {
        return (C25828d) super.mo18268F0(key);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: H2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18270G0(@FloatRange(from = 0.0d, m969to = 1.0d) float value) {
        return (C25828d) super.mo18270G0(value);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: I2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18272H0(boolean skip) {
        return (C25828d) super.mo18272H0(skip);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: J1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17527T0(@Nullable InterfaceC5575g<TranscodeType> listener) {
        return (C25828d) super.mo17527T0(listener);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: J2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18274I0(@Nullable Resources.Theme theme) {
        return (C25828d) super.mo18274I0(theme);
    }

    @Override // com.bumptech.glide.C5414j, com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: K1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17535b(@NonNull AbstractC5569a<?> options) {
        return (C25828d) super.mo17535b(options);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @Deprecated
    @CheckResult
    /* renamed from: K2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17522E1(float sizeMultiplier) {
        return (C25828d) super.mo17522E1(sizeMultiplier);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    /* renamed from: L1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18306e() {
        return (C25828d) super.mo18306e();
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: L2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17523F1(@Nullable C5414j<TranscodeType> builder) {
        return (C25828d) super.mo17523F1(builder);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: M1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18308f() {
        return (C25828d) super.mo18308f();
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: M2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17524G1(@Nullable List<C5414j<TranscodeType>> list) {
        return (C25828d) super.mo17524G1(list);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: N1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18309g() {
        return (C25828d) super.mo18309g();
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @SafeVarargs
    @CheckResult
    /* renamed from: N2, reason: merged with bridge method [inline-methods] */
    public final C25828d<TranscodeType> mo17525H1(@Nullable C5414j<TranscodeType>... builders) {
        return (C25828d) super.mo17525H1(builders);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: O1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18317n() {
        return (C25828d) super.mo18317n();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: O2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18276J0(@IntRange(from = 0) int value) {
        return (C25828d) super.mo18276J0(value);
    }

    @Override // com.bumptech.glide.C5414j, com.bumptech.glide.request.AbstractC5569a
    @CheckResult
    /* renamed from: P1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17549o() {
        return (C25828d) super.mo17549o();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: P2, reason: merged with bridge method [inline-methods] */
    public <Y> C25828d<TranscodeType> mo18280L0(@NonNull Class<Y> clazz, @NonNull InterfaceC37618h<Y> transformation) {
        return (C25828d) super.mo18280L0(clazz, transformation);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: Q1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18321q(@NonNull Class<?> clazz) {
        return (C25828d) super.mo18321q(clazz);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: Q2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18284N0(@NonNull InterfaceC37618h<Bitmap> transformation) {
        return (C25828d) super.mo18284N0(transformation);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: R1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18323r() {
        return (C25828d) super.mo18323r();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: R2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18288P0(@NonNull InterfaceC37618h<Bitmap>... transformations) {
        return (C25828d) super.mo18288P0(transformations);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: S1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18325s(@NonNull AbstractC5467h strategy) {
        return (C25828d) super.mo18325s(strategy);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @Deprecated
    @CheckResult
    /* renamed from: S2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18290Q0(@NonNull InterfaceC37618h<Bitmap>... transformations) {
        return (C25828d) super.mo18290Q0(transformations);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: T1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18327t() {
        return (C25828d) super.mo18327t();
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: T2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17526I1(@NonNull AbstractC5416l<?, ? super TranscodeType> options) {
        return (C25828d) super.mo17526I1(options);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: U1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18329u() {
        return (C25828d) super.mo18329u();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: U2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18292R0(boolean flag) {
        return (C25828d) super.mo18292R0(flag);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: V1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18331v(@NonNull DownsampleStrategy strategy) {
        return (C25828d) super.mo18331v(strategy);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: V2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18294S0(boolean flag) {
        return (C25828d) super.mo18294S0(flag);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: W1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18333w(@NonNull Bitmap.CompressFormat format) {
        return (C25828d) super.mo18333w(format);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: X1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18335x(@IntRange(from = 0, m970to = 100) int value) {
        return (C25828d) super.mo18335x(value);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: Y1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18337y(@DrawableRes int id2) {
        return (C25828d) super.mo18337y(id2);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: Z1, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18339z(@Nullable Drawable drawable) {
        return (C25828d) super.mo18339z(drawable);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    /* renamed from: a2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17537c1(@Nullable C5414j<TranscodeType> builder) {
        return (C25828d) super.mo17537c1(builder);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: b2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17538d1(Object o11) {
        return (C25828d) super.mo17538d1(o11);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: c2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18257A(@DrawableRes int id2) {
        return (C25828d) super.mo18257A(id2);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: d2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18259B(@Nullable Drawable drawable) {
        return (C25828d) super.mo18259B(drawable);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: e2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18261C() {
        return (C25828d) super.mo18261C();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: f2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18263D(@NonNull DecodeFormat format) {
        return (C25828d) super.mo18263D(format);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: g2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18265E(@IntRange(from = 0) long value) {
        return (C25828d) super.mo18265E(value);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: i2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17550o1(@Nullable InterfaceC5575g<TranscodeType> listener) {
        return (C25828d) super.mo17550o1(listener);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: j2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17511m(@Nullable Bitmap bitmap) {
        return (C25828d) super.mo17511m(bitmap);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: k2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17507d(@Nullable Drawable drawable) {
        return (C25828d) super.mo17507d(drawable);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: l2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17509k(@Nullable Uri uri) {
        return (C25828d) super.mo17509k(uri);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: m2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17506c(@Nullable File file) {
        return (C25828d) super.mo17506c(file);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: n2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17512p(@Nullable @DrawableRes @RawRes Integer id2) {
        return (C25828d) super.mo17512p(id2);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: o2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17508j(@Nullable Object o11) {
        return (C25828d) super.mo17508j(o11);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: p2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> load(@Nullable String string) {
        return (C25828d) super.load(string);
    }

    @Override // com.bumptech.glide.C5414j
    @CheckResult
    @Deprecated
    /* renamed from: q2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17505a(@Nullable URL url) {
        return (C25828d) super.mo17505a(url);
    }

    @Override // com.bumptech.glide.C5414j
    @NonNull
    @CheckResult
    /* renamed from: r2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo17510l(@Nullable byte[] bytes) {
        return (C25828d) super.mo17510l(bytes);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    /* renamed from: s2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18315l0() {
        return (C25828d) super.mo18315l0();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: t2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18316m0(boolean flag) {
        return (C25828d) super.mo18316m0(flag);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: u2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18318n0() {
        return (C25828d) super.mo18318n0();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: v2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18319o0() {
        return (C25828d) super.mo18319o0();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: w2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18320p0() {
        return (C25828d) super.mo18320p0();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: x2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18322q0() {
        return (C25828d) super.mo18322q0();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: y2, reason: merged with bridge method [inline-methods] */
    public <Y> C25828d<TranscodeType> mo18328t0(@NonNull Class<Y> clazz, @NonNull InterfaceC37618h<Y> transformation) {
        return (C25828d) super.mo18328t0(clazz, transformation);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: z2, reason: merged with bridge method [inline-methods] */
    public C25828d<TranscodeType> mo18330u0(@NonNull InterfaceC37618h<Bitmap> transformation) {
        return (C25828d) super.mo18330u0(transformation);
    }
}
