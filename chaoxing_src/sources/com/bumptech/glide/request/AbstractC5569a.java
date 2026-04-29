package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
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
import com.bumptech.glide.load.resource.bitmap.C5511e;
import com.bumptech.glide.load.resource.bitmap.C5529n;
import com.bumptech.glide.load.resource.bitmap.C5531o;
import com.bumptech.glide.load.resource.bitmap.C5533p;
import com.bumptech.glide.load.resource.bitmap.C5539v;
import com.bumptech.glide.load.resource.bitmap.C5541x;
import com.bumptech.glide.load.resource.bitmap.C5543z;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.AbstractC5569a;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.util.Map;
import p040b4.C2865c;
import p058c4.C3114l;
import p058c4.C3116n;
import p1007v3.C40630e;
import p1007v3.C40632g;
import p758m3.C37613c;
import p758m3.C37614d;
import p758m3.C37615e;
import p758m3.InterfaceC37612b;
import p758m3.InterfaceC37618h;
import p872q3.C39176b;
import p955t3.C40154l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.request.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5569a<T extends AbstractC5569a<T>> implements Cloneable {

    /* renamed from: A */
    public static final int f16465A = -1;

    /* renamed from: B */
    public static final int f16466B = 2;

    /* renamed from: C */
    public static final int f16467C = 4;

    /* renamed from: D */
    public static final int f16468D = 8;

    /* renamed from: E */
    public static final int f16469E = 16;

    /* renamed from: F */
    public static final int f16470F = 32;

    /* renamed from: G */
    public static final int f16471G = 64;

    /* renamed from: H */
    public static final int f16472H = 128;

    /* renamed from: I */
    public static final int f16473I = 256;

    /* renamed from: J */
    public static final int f16474J = 512;

    /* renamed from: K */
    public static final int f16475K = 1024;

    /* renamed from: L */
    public static final int f16476L = 2048;

    /* renamed from: M */
    public static final int f16477M = 4096;

    /* renamed from: N */
    public static final int f16478N = 8192;

    /* renamed from: O */
    public static final int f16479O = 16384;

    /* renamed from: P */
    public static final int f16480P = 32768;

    /* renamed from: Q */
    public static final int f16481Q = 65536;

    /* renamed from: R */
    public static final int f16482R = 131072;

    /* renamed from: S */
    public static final int f16483S = 262144;

    /* renamed from: T */
    public static final int f16484T = 524288;

    /* renamed from: U */
    public static final int f16485U = 1048576;

    /* renamed from: a */
    public int f16486a;

    /* renamed from: e */
    @Nullable
    public Drawable f16490e;

    /* renamed from: f */
    public int f16491f;

    /* renamed from: g */
    @Nullable
    public Drawable f16492g;

    /* renamed from: h */
    public int f16493h;

    /* renamed from: m */
    public boolean f16498m;

    /* renamed from: o */
    @Nullable
    public Drawable f16500o;

    /* renamed from: p */
    public int f16501p;

    /* renamed from: t */
    public boolean f16505t;

    /* renamed from: u */
    @Nullable
    public Resources.Theme f16506u;

    /* renamed from: v */
    public boolean f16507v;

    /* renamed from: w */
    public boolean f16508w;

    /* renamed from: x */
    public boolean f16509x;

    /* renamed from: z */
    public boolean f16511z;

    /* renamed from: b */
    public float f16487b = 1.0f;

    /* renamed from: c */
    @NonNull
    public AbstractC5467h f16488c = AbstractC5467h.f16005e;

    /* renamed from: d */
    @NonNull
    public Priority f16489d = Priority.NORMAL;

    /* renamed from: i */
    public boolean f16494i = true;

    /* renamed from: j */
    public int f16495j = -1;

    /* renamed from: k */
    public int f16496k = -1;

    /* renamed from: l */
    @NonNull
    public InterfaceC37612b f16497l = C2865c.m3190c();

    /* renamed from: n */
    public boolean f16499n = true;

    /* renamed from: q */
    @NonNull
    public C37615e f16502q = new C37615e();

    /* renamed from: r */
    @NonNull
    public Map<Class<?>, InterfaceC37618h<?>> f16503r = new CachedHashCodeArrayMap();

    /* renamed from: s */
    @NonNull
    public Class<?> f16504s = Object.class;

    /* renamed from: y */
    public boolean f16510y = true;

    /* renamed from: f0 */
    public static boolean m18256f0(int i11, int i12) {
        return (i11 & i12) != 0;
    }

    @NonNull
    /* renamed from: A0 */
    public final T m18258A0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull InterfaceC37618h<Bitmap> interfaceC37618h) {
        return (T) m18260B0(downsampleStrategy, interfaceC37618h, true);
    }

    @NonNull
    @CheckResult
    /* renamed from: L0 */
    public <Y> T mo18280L0(@NonNull Class<Y> cls, @NonNull InterfaceC37618h<Y> interfaceC37618h) {
        return (T) m18282M0(cls, interfaceC37618h, true);
    }

    @NonNull
    @CheckResult
    /* renamed from: N0 */
    public T mo18284N0(@NonNull InterfaceC37618h<Bitmap> interfaceC37618h) {
        return (T) m18286O0(interfaceC37618h, true);
    }

    @NonNull
    @CheckResult
    /* renamed from: P0 */
    public T mo18288P0(@NonNull InterfaceC37618h<Bitmap>... interfaceC37618hArr) {
        return interfaceC37618hArr.length > 1 ? (T) m18286O0(new C37613c(interfaceC37618hArr), true) : interfaceC37618hArr.length == 1 ? (T) mo18284N0(interfaceC37618hArr[0]) : (T) m18264D0();
    }

    /* renamed from: Z */
    public final boolean m18301Z() {
        return m18307e0(4);
    }

    @NonNull
    /* renamed from: l0 */
    public T mo18315l0() {
        this.f16505t = true;
        return (T) m18262C0();
    }

    @NonNull
    /* renamed from: r0 */
    public final T m18324r0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull InterfaceC37618h<Bitmap> interfaceC37618h) {
        return (T) m18260B0(downsampleStrategy, interfaceC37618h, false);
    }

    @NonNull
    @CheckResult
    /* renamed from: t0 */
    public <Y> T mo18328t0(@NonNull Class<Y> cls, @NonNull InterfaceC37618h<Y> interfaceC37618h) {
        return (T) m18282M0(cls, interfaceC37618h, false);
    }

    @NonNull
    @CheckResult
    /* renamed from: u0 */
    public T mo18330u0(@NonNull InterfaceC37618h<Bitmap> interfaceC37618h) {
        return (T) m18286O0(interfaceC37618h, false);
    }

    @NonNull
    @CheckResult
    /* renamed from: A */
    public T mo18257A(@DrawableRes int i11) {
        if (this.f16507v) {
            return (T) mo17549o().mo18257A(i11);
        }
        this.f16501p = i11;
        int i12 = this.f16486a | 16384;
        this.f16500o = null;
        this.f16486a = i12 & (-8193);
        return (T) m18264D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: B */
    public T mo18259B(@Nullable Drawable drawable) {
        if (this.f16507v) {
            return (T) mo17549o().mo18259B(drawable);
        }
        this.f16500o = drawable;
        int i11 = this.f16486a | 8192;
        this.f16501p = 0;
        this.f16486a = i11 & (-16385);
        return (T) m18264D0();
    }

    @NonNull
    /* renamed from: B0 */
    public final T m18260B0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull InterfaceC37618h<Bitmap> interfaceC37618h, boolean z11) {
        T t11 = z11 ? (T) m18278K0(downsampleStrategy, interfaceC37618h) : (T) m18326s0(downsampleStrategy, interfaceC37618h);
        t11.f16510y = true;
        return t11;
    }

    @NonNull
    @CheckResult
    /* renamed from: C */
    public T mo18261C() {
        return (T) m18258A0(DownsampleStrategy.f16173c, new C5543z());
    }

    @NonNull
    /* renamed from: D0 */
    public final T m18264D0() {
        if (this.f16505t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) m18262C0();
    }

    @NonNull
    @CheckResult
    /* renamed from: E */
    public T mo18265E(@IntRange(from = 0) long j11) {
        return (T) mo18266E0(VideoDecoder.f16189g, Long.valueOf(j11));
    }

    @NonNull
    @CheckResult
    /* renamed from: E0 */
    public <Y> T mo18266E0(@NonNull C37614d<Y> c37614d, @NonNull Y y11) {
        if (this.f16507v) {
            return (T) mo17549o().mo18266E0(c37614d, y11);
        }
        C3114l.m5082d(c37614d);
        C3114l.m5082d(y11);
        this.f16502q.m154619e(c37614d, y11);
        return (T) m18264D0();
    }

    @NonNull
    /* renamed from: F */
    public final AbstractC5467h m18267F() {
        return this.f16488c;
    }

    @NonNull
    @CheckResult
    /* renamed from: F0 */
    public T mo18268F0(@NonNull InterfaceC37612b interfaceC37612b) {
        if (this.f16507v) {
            return (T) mo17549o().mo18268F0(interfaceC37612b);
        }
        this.f16497l = (InterfaceC37612b) C3114l.m5082d(interfaceC37612b);
        this.f16486a |= 1024;
        return (T) m18264D0();
    }

    /* renamed from: G */
    public final int m18269G() {
        return this.f16491f;
    }

    @NonNull
    @CheckResult
    /* renamed from: G0 */
    public T mo18270G0(@FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        if (this.f16507v) {
            return (T) mo17549o().mo18270G0(f11);
        }
        if (f11 < 0.0f || f11 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f16487b = f11;
        this.f16486a |= 2;
        return (T) m18264D0();
    }

    @Nullable
    /* renamed from: H */
    public final Drawable m18271H() {
        return this.f16490e;
    }

    @NonNull
    @CheckResult
    /* renamed from: H0 */
    public T mo18272H0(boolean z11) {
        if (this.f16507v) {
            return (T) mo17549o().mo18272H0(true);
        }
        this.f16494i = !z11;
        this.f16486a |= 256;
        return (T) m18264D0();
    }

    @Nullable
    /* renamed from: I */
    public final Drawable m18273I() {
        return this.f16500o;
    }

    @NonNull
    @CheckResult
    /* renamed from: I0 */
    public T mo18274I0(@Nullable Resources.Theme theme) {
        if (this.f16507v) {
            return (T) mo17549o().mo18274I0(theme);
        }
        C3114l.m5082d(theme);
        this.f16506u = theme;
        this.f16486a |= 32768;
        return (T) mo18266E0(C40154l.f146356b, theme);
    }

    /* renamed from: J */
    public final int m18275J() {
        return this.f16501p;
    }

    @NonNull
    @CheckResult
    /* renamed from: J0 */
    public T mo18276J0(@IntRange(from = 0) int i11) {
        return (T) mo18266E0(C39176b.f142451b, Integer.valueOf(i11));
    }

    /* renamed from: K */
    public final boolean m18277K() {
        return this.f16509x;
    }

    @NonNull
    @CheckResult
    /* renamed from: K0 */
    public final T m18278K0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull InterfaceC37618h<Bitmap> interfaceC37618h) {
        if (this.f16507v) {
            return (T) mo17549o().m18278K0(downsampleStrategy, interfaceC37618h);
        }
        mo18331v(downsampleStrategy);
        return (T) mo18284N0(interfaceC37618h);
    }

    @NonNull
    /* renamed from: L */
    public final C37615e m18279L() {
        return this.f16502q;
    }

    /* renamed from: M */
    public final int m18281M() {
        return this.f16495j;
    }

    @NonNull
    /* renamed from: M0 */
    public <Y> T m18282M0(@NonNull Class<Y> cls, @NonNull InterfaceC37618h<Y> interfaceC37618h, boolean z11) {
        if (this.f16507v) {
            return (T) mo17549o().m18282M0(cls, interfaceC37618h, z11);
        }
        C3114l.m5082d(cls);
        C3114l.m5082d(interfaceC37618h);
        this.f16503r.put(cls, interfaceC37618h);
        int i11 = this.f16486a;
        this.f16499n = true;
        this.f16486a = 67584 | i11;
        this.f16510y = false;
        if (z11) {
            this.f16486a = i11 | 198656;
            this.f16498m = true;
        }
        return (T) m18264D0();
    }

    /* renamed from: N */
    public final int m18283N() {
        return this.f16496k;
    }

    @Nullable
    /* renamed from: O */
    public final Drawable m18285O() {
        return this.f16492g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: O0 */
    public T m18286O0(@NonNull InterfaceC37618h<Bitmap> interfaceC37618h, boolean z11) {
        if (this.f16507v) {
            return (T) mo17549o().m18286O0(interfaceC37618h, z11);
        }
        C5541x c5541x = new C5541x(interfaceC37618h, z11);
        m18282M0(Bitmap.class, interfaceC37618h, z11);
        m18282M0(Drawable.class, c5541x, z11);
        m18282M0(BitmapDrawable.class, c5541x.m18088c(), z11);
        m18282M0(GifDrawable.class, new C40630e(interfaceC37618h), z11);
        return (T) m18264D0();
    }

    /* renamed from: P */
    public final int m18287P() {
        return this.f16493h;
    }

    @NonNull
    /* renamed from: Q */
    public final Priority m18289Q() {
        return this.f16489d;
    }

    @NonNull
    @CheckResult
    @Deprecated
    /* renamed from: Q0 */
    public T mo18290Q0(@NonNull InterfaceC37618h<Bitmap>... interfaceC37618hArr) {
        return (T) m18286O0(new C37613c(interfaceC37618hArr), true);
    }

    @NonNull
    /* renamed from: R */
    public final Class<?> m18291R() {
        return this.f16504s;
    }

    @NonNull
    @CheckResult
    /* renamed from: R0 */
    public T mo18292R0(boolean z11) {
        if (this.f16507v) {
            return (T) mo17549o().mo18292R0(z11);
        }
        this.f16511z = z11;
        this.f16486a |= 1048576;
        return (T) m18264D0();
    }

    @NonNull
    /* renamed from: S */
    public final InterfaceC37612b m18293S() {
        return this.f16497l;
    }

    @NonNull
    @CheckResult
    /* renamed from: S0 */
    public T mo18294S0(boolean z11) {
        if (this.f16507v) {
            return (T) mo17549o().mo18294S0(z11);
        }
        this.f16508w = z11;
        this.f16486a |= 262144;
        return (T) m18264D0();
    }

    /* renamed from: T */
    public final float m18295T() {
        return this.f16487b;
    }

    @Nullable
    /* renamed from: U */
    public final Resources.Theme m18296U() {
        return this.f16506u;
    }

    @NonNull
    /* renamed from: V */
    public final Map<Class<?>, InterfaceC37618h<?>> m18297V() {
        return this.f16503r;
    }

    /* renamed from: W */
    public final boolean m18298W() {
        return this.f16511z;
    }

    /* renamed from: X */
    public final boolean m18299X() {
        return this.f16508w;
    }

    /* renamed from: Y */
    public final boolean m18300Y() {
        return this.f16507v;
    }

    /* renamed from: a0 */
    public final boolean m18302a0() {
        return this.f16505t;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo17535b(@NonNull AbstractC5569a<?> abstractC5569a) {
        if (this.f16507v) {
            return (T) mo17549o().mo17535b(abstractC5569a);
        }
        if (m18256f0(abstractC5569a.f16486a, 2)) {
            this.f16487b = abstractC5569a.f16487b;
        }
        if (m18256f0(abstractC5569a.f16486a, 262144)) {
            this.f16508w = abstractC5569a.f16508w;
        }
        if (m18256f0(abstractC5569a.f16486a, 1048576)) {
            this.f16511z = abstractC5569a.f16511z;
        }
        if (m18256f0(abstractC5569a.f16486a, 4)) {
            this.f16488c = abstractC5569a.f16488c;
        }
        if (m18256f0(abstractC5569a.f16486a, 8)) {
            this.f16489d = abstractC5569a.f16489d;
        }
        if (m18256f0(abstractC5569a.f16486a, 16)) {
            this.f16490e = abstractC5569a.f16490e;
            this.f16491f = 0;
            this.f16486a &= -33;
        }
        if (m18256f0(abstractC5569a.f16486a, 32)) {
            this.f16491f = abstractC5569a.f16491f;
            this.f16490e = null;
            this.f16486a &= -17;
        }
        if (m18256f0(abstractC5569a.f16486a, 64)) {
            this.f16492g = abstractC5569a.f16492g;
            this.f16493h = 0;
            this.f16486a &= -129;
        }
        if (m18256f0(abstractC5569a.f16486a, 128)) {
            this.f16493h = abstractC5569a.f16493h;
            this.f16492g = null;
            this.f16486a &= -65;
        }
        if (m18256f0(abstractC5569a.f16486a, 256)) {
            this.f16494i = abstractC5569a.f16494i;
        }
        if (m18256f0(abstractC5569a.f16486a, 512)) {
            this.f16496k = abstractC5569a.f16496k;
            this.f16495j = abstractC5569a.f16495j;
        }
        if (m18256f0(abstractC5569a.f16486a, 1024)) {
            this.f16497l = abstractC5569a.f16497l;
        }
        if (m18256f0(abstractC5569a.f16486a, 4096)) {
            this.f16504s = abstractC5569a.f16504s;
        }
        if (m18256f0(abstractC5569a.f16486a, 8192)) {
            this.f16500o = abstractC5569a.f16500o;
            this.f16501p = 0;
            this.f16486a &= -16385;
        }
        if (m18256f0(abstractC5569a.f16486a, 16384)) {
            this.f16501p = abstractC5569a.f16501p;
            this.f16500o = null;
            this.f16486a &= -8193;
        }
        if (m18256f0(abstractC5569a.f16486a, 32768)) {
            this.f16506u = abstractC5569a.f16506u;
        }
        if (m18256f0(abstractC5569a.f16486a, 65536)) {
            this.f16499n = abstractC5569a.f16499n;
        }
        if (m18256f0(abstractC5569a.f16486a, 131072)) {
            this.f16498m = abstractC5569a.f16498m;
        }
        if (m18256f0(abstractC5569a.f16486a, 2048)) {
            this.f16503r.putAll(abstractC5569a.f16503r);
            this.f16510y = abstractC5569a.f16510y;
        }
        if (m18256f0(abstractC5569a.f16486a, 524288)) {
            this.f16509x = abstractC5569a.f16509x;
        }
        if (!this.f16499n) {
            this.f16503r.clear();
            int i11 = this.f16486a;
            this.f16498m = false;
            this.f16486a = i11 & (-133121);
            this.f16510y = true;
        }
        this.f16486a |= abstractC5569a.f16486a;
        this.f16502q.m154618d(abstractC5569a.f16502q);
        return (T) m18264D0();
    }

    /* renamed from: b0 */
    public final boolean m18303b0() {
        return this.f16494i;
    }

    /* renamed from: c0 */
    public final boolean m18304c0() {
        return m18307e0(8);
    }

    /* renamed from: d0 */
    public boolean m18305d0() {
        return this.f16510y;
    }

    @NonNull
    /* renamed from: e */
    public T mo18306e() {
        if (this.f16505t && !this.f16507v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f16507v = true;
        return (T) mo18315l0();
    }

    /* renamed from: e0 */
    public final boolean m18307e0(int i11) {
        return m18256f0(this.f16486a, i11);
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC5569a) {
            AbstractC5569a abstractC5569a = (AbstractC5569a) obj;
            if (Float.compare(abstractC5569a.f16487b, this.f16487b) == 0 && this.f16491f == abstractC5569a.f16491f && C3116n.m5087d(this.f16490e, abstractC5569a.f16490e) && this.f16493h == abstractC5569a.f16493h && C3116n.m5087d(this.f16492g, abstractC5569a.f16492g) && this.f16501p == abstractC5569a.f16501p && C3116n.m5087d(this.f16500o, abstractC5569a.f16500o) && this.f16494i == abstractC5569a.f16494i && this.f16495j == abstractC5569a.f16495j && this.f16496k == abstractC5569a.f16496k && this.f16498m == abstractC5569a.f16498m && this.f16499n == abstractC5569a.f16499n && this.f16508w == abstractC5569a.f16508w && this.f16509x == abstractC5569a.f16509x && this.f16488c.equals(abstractC5569a.f16488c) && this.f16489d == abstractC5569a.f16489d && this.f16502q.equals(abstractC5569a.f16502q) && this.f16503r.equals(abstractC5569a.f16503r) && this.f16504s.equals(abstractC5569a.f16504s) && C3116n.m5087d(this.f16497l, abstractC5569a.f16497l) && C3116n.m5087d(this.f16506u, abstractC5569a.f16506u)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public T mo18308f() {
        return (T) m18278K0(DownsampleStrategy.f16175e, new C5529n());
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public T mo18309g() {
        return (T) m18258A0(DownsampleStrategy.f16174d, new C5531o());
    }

    /* renamed from: g0 */
    public final boolean m18310g0() {
        return m18307e0(256);
    }

    /* renamed from: h0 */
    public final boolean m18311h0() {
        return this.f16499n;
    }

    public int hashCode() {
        return C3116n.m5100q(this.f16506u, C3116n.m5100q(this.f16497l, C3116n.m5100q(this.f16504s, C3116n.m5100q(this.f16503r, C3116n.m5100q(this.f16502q, C3116n.m5100q(this.f16489d, C3116n.m5100q(this.f16488c, C3116n.m5102s(this.f16509x, C3116n.m5102s(this.f16508w, C3116n.m5102s(this.f16499n, C3116n.m5102s(this.f16498m, C3116n.m5099p(this.f16496k, C3116n.m5099p(this.f16495j, C3116n.m5102s(this.f16494i, C3116n.m5100q(this.f16500o, C3116n.m5099p(this.f16501p, C3116n.m5100q(this.f16492g, C3116n.m5099p(this.f16493h, C3116n.m5100q(this.f16490e, C3116n.m5099p(this.f16491f, C3116n.m5096m(this.f16487b)))))))))))))))))))));
    }

    /* renamed from: i0 */
    public final boolean m18312i0() {
        return this.f16498m;
    }

    /* renamed from: j0 */
    public final boolean m18313j0() {
        return m18307e0(2048);
    }

    /* renamed from: k0 */
    public final boolean m18314k0() {
        return C3116n.m5106w(this.f16496k, this.f16495j);
    }

    @NonNull
    @CheckResult
    /* renamed from: m0 */
    public T mo18316m0(boolean z11) {
        if (this.f16507v) {
            return (T) mo17549o().mo18316m0(z11);
        }
        this.f16509x = z11;
        this.f16486a |= 524288;
        return (T) m18264D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: n */
    public T mo18317n() {
        return (T) m18278K0(DownsampleStrategy.f16174d, new C5533p());
    }

    @NonNull
    @CheckResult
    /* renamed from: n0 */
    public T mo18318n0() {
        return (T) m18326s0(DownsampleStrategy.f16175e, new C5529n());
    }

    @NonNull
    @CheckResult
    /* renamed from: o0 */
    public T mo18319o0() {
        return (T) m18324r0(DownsampleStrategy.f16174d, new C5531o());
    }

    @NonNull
    @CheckResult
    /* renamed from: p0 */
    public T mo18320p0() {
        return (T) m18326s0(DownsampleStrategy.f16175e, new C5533p());
    }

    @NonNull
    @CheckResult
    /* renamed from: q */
    public T mo18321q(@NonNull Class<?> cls) {
        if (this.f16507v) {
            return (T) mo17549o().mo18321q(cls);
        }
        this.f16504s = (Class) C3114l.m5082d(cls);
        this.f16486a |= 4096;
        return (T) m18264D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: q0 */
    public T mo18322q0() {
        return (T) m18324r0(DownsampleStrategy.f16173c, new C5543z());
    }

    @NonNull
    @CheckResult
    /* renamed from: r */
    public T mo18323r() {
        return (T) mo18266E0(C5539v.f16298k, Boolean.FALSE);
    }

    @NonNull
    @CheckResult
    /* renamed from: s */
    public T mo18325s(@NonNull AbstractC5467h abstractC5467h) {
        if (this.f16507v) {
            return (T) mo17549o().mo18325s(abstractC5467h);
        }
        this.f16488c = (AbstractC5467h) C3114l.m5082d(abstractC5467h);
        this.f16486a |= 4;
        return (T) m18264D0();
    }

    @NonNull
    /* renamed from: s0 */
    public final T m18326s0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull InterfaceC37618h<Bitmap> interfaceC37618h) {
        if (this.f16507v) {
            return (T) mo17549o().m18326s0(downsampleStrategy, interfaceC37618h);
        }
        mo18331v(downsampleStrategy);
        return (T) m18286O0(interfaceC37618h, false);
    }

    @NonNull
    @CheckResult
    /* renamed from: t */
    public T mo18327t() {
        return (T) mo18266E0(C40632g.f148216b, Boolean.TRUE);
    }

    @NonNull
    @CheckResult
    /* renamed from: u */
    public T mo18329u() {
        if (this.f16507v) {
            return (T) mo17549o().mo18329u();
        }
        this.f16503r.clear();
        int i11 = this.f16486a;
        this.f16498m = false;
        this.f16499n = false;
        this.f16486a = (i11 & (-133121)) | 65536;
        this.f16510y = true;
        return (T) m18264D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: v */
    public T mo18331v(@NonNull DownsampleStrategy downsampleStrategy) {
        return (T) mo18266E0(DownsampleStrategy.f16178h, C3114l.m5082d(downsampleStrategy));
    }

    @NonNull
    @CheckResult
    /* renamed from: w */
    public T mo18333w(@NonNull Bitmap.CompressFormat compressFormat) {
        return (T) mo18266E0(C5511e.f16247c, C3114l.m5082d(compressFormat));
    }

    @NonNull
    @CheckResult
    /* renamed from: w0 */
    public T mo18334w0(int i11, int i12) {
        if (this.f16507v) {
            return (T) mo17549o().mo18334w0(i11, i12);
        }
        this.f16496k = i11;
        this.f16495j = i12;
        this.f16486a |= 512;
        return (T) m18264D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: x */
    public T mo18335x(@IntRange(from = 0, m970to = 100) int i11) {
        return (T) mo18266E0(C5511e.f16246b, Integer.valueOf(i11));
    }

    @NonNull
    @CheckResult
    /* renamed from: x0 */
    public T mo18336x0(@DrawableRes int i11) {
        if (this.f16507v) {
            return (T) mo17549o().mo18336x0(i11);
        }
        this.f16493h = i11;
        int i12 = this.f16486a | 128;
        this.f16492g = null;
        this.f16486a = i12 & (-65);
        return (T) m18264D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: y */
    public T mo18337y(@DrawableRes int i11) {
        if (this.f16507v) {
            return (T) mo17549o().mo18337y(i11);
        }
        this.f16491f = i11;
        int i12 = this.f16486a | 32;
        this.f16490e = null;
        this.f16486a = i12 & (-17);
        return (T) m18264D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: y0 */
    public T mo18338y0(@Nullable Drawable drawable) {
        if (this.f16507v) {
            return (T) mo17549o().mo18338y0(drawable);
        }
        this.f16492g = drawable;
        int i11 = this.f16486a | 64;
        this.f16493h = 0;
        this.f16486a = i11 & (-129);
        return (T) m18264D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: z */
    public T mo18339z(@Nullable Drawable drawable) {
        if (this.f16507v) {
            return (T) mo17549o().mo18339z(drawable);
        }
        this.f16490e = drawable;
        int i11 = this.f16486a | 16;
        this.f16491f = 0;
        this.f16486a = i11 & (-33);
        return (T) m18264D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: z0 */
    public T mo18340z0(@NonNull Priority priority) {
        if (this.f16507v) {
            return (T) mo17549o().mo18340z0(priority);
        }
        this.f16489d = (Priority) C3114l.m5082d(priority);
        this.f16486a |= 8;
        return (T) m18264D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: D */
    public T mo18263D(@NonNull DecodeFormat decodeFormat) {
        C3114l.m5082d(decodeFormat);
        return (T) mo18266E0(C5539v.f16294g, decodeFormat).mo18266E0(C40632g.f148215a, decodeFormat);
    }

    @Override // 
    @CheckResult
    /* renamed from: o */
    public T mo17549o() {
        try {
            T t11 = (T) super.clone();
            C37615e c37615e = new C37615e();
            t11.f16502q = c37615e;
            c37615e.m154618d(this.f16502q);
            CachedHashCodeArrayMap cachedHashCodeArrayMap = new CachedHashCodeArrayMap();
            t11.f16503r = cachedHashCodeArrayMap;
            cachedHashCodeArrayMap.putAll(this.f16503r);
            t11.f16505t = false;
            t11.f16507v = false;
            return t11;
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: v0 */
    public T mo18332v0(int i11) {
        return (T) mo18334w0(i11, i11);
    }

    /* renamed from: C0 */
    public final T m18262C0() {
        return this;
    }
}
