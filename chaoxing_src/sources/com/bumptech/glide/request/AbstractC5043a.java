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
import com.baidu.mapapi.map.WeightedLatLng;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.AbstractC4941h;
import com.bumptech.glide.load.resource.bitmap.C4985e;
import com.bumptech.glide.load.resource.bitmap.C5003n;
import com.bumptech.glide.load.resource.bitmap.C5005o;
import com.bumptech.glide.load.resource.bitmap.C5007p;
import com.bumptech.glide.load.resource.bitmap.C5013v;
import com.bumptech.glide.load.resource.bitmap.C5015x;
import com.bumptech.glide.load.resource.bitmap.C5017z;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.AbstractC5043a;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import com.chaoxing.aicore.request.DeepSeekRequester;
import java.util.Map;
import p017b4.C2597c;
import p028c4.C2669l;
import p028c4.C2671n;
import p275m3.C6224c;
import p275m3.C6225d;
import p275m3.C6226e;
import p275m3.InterfaceC6223b;
import p275m3.InterfaceC6229h;
import p320q3.C6674b;
import p351t3.C7252l;
import p371v3.C7426e;
import p371v3.C7428g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.request.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5043a<T extends AbstractC5043a<T>> implements Cloneable {

    /* renamed from: A */
    public static final int f14738A = -1;

    /* renamed from: B */
    public static final int f14739B = 2;

    /* renamed from: C */
    public static final int f14740C = 4;

    /* renamed from: D */
    public static final int f14741D = 8;

    /* renamed from: E */
    public static final int f14742E = 16;

    /* renamed from: F */
    public static final int f14743F = 32;

    /* renamed from: G */
    public static final int f14744G = 64;

    /* renamed from: H */
    public static final int f14745H = 128;

    /* renamed from: I */
    public static final int f14746I = 256;

    /* renamed from: J */
    public static final int f14747J = 512;

    /* renamed from: K */
    public static final int f14748K = 1024;

    /* renamed from: L */
    public static final int f14749L = 2048;

    /* renamed from: M */
    public static final int f14750M = 4096;

    /* renamed from: N */
    public static final int f14751N = 8192;

    /* renamed from: O */
    public static final int f14752O = 16384;

    /* renamed from: P */
    public static final int f14753P = 32768;

    /* renamed from: Q */
    public static final int f14754Q = 65536;

    /* renamed from: R */
    public static final int f14755R = 131072;

    /* renamed from: S */
    public static final int f14756S = 262144;

    /* renamed from: T */
    public static final int f14757T = 524288;

    /* renamed from: U */
    public static final int f14758U = 1048576;

    /* renamed from: a */
    public int f14759a;

    /* renamed from: e */
    @Nullable
    public Drawable f14763e;

    /* renamed from: f */
    public int f14764f;

    /* renamed from: g */
    @Nullable
    public Drawable f14765g;

    /* renamed from: h */
    public int f14766h;

    /* renamed from: m */
    public boolean f14771m;

    /* renamed from: o */
    @Nullable
    public Drawable f14773o;

    /* renamed from: p */
    public int f14774p;

    /* renamed from: t */
    public boolean f14778t;

    /* renamed from: u */
    @Nullable
    public Resources.Theme f14779u;

    /* renamed from: v */
    public boolean f14780v;

    /* renamed from: w */
    public boolean f14781w;

    /* renamed from: x */
    public boolean f14782x;

    /* renamed from: z */
    public boolean f14784z;

    /* renamed from: b */
    public float f14760b = 1.0f;

    /* renamed from: c */
    @NonNull
    public AbstractC4941h f14761c = AbstractC4941h.f14278e;

    /* renamed from: d */
    @NonNull
    public Priority f14762d = Priority.NORMAL;

    /* renamed from: i */
    public boolean f14767i = true;

    /* renamed from: j */
    public int f14768j = -1;

    /* renamed from: k */
    public int f14769k = -1;

    /* renamed from: l */
    @NonNull
    public InterfaceC6223b f14770l = C2597c.m1938c();

    /* renamed from: n */
    public boolean f14772n = true;

    /* renamed from: q */
    @NonNull
    public C6226e f14775q = new C6226e();

    /* renamed from: r */
    @NonNull
    public Map<Class<?>, InterfaceC6229h<?>> f14776r = new CachedHashCodeArrayMap();

    /* renamed from: s */
    @NonNull
    public Class<?> f14777s = Object.class;

    /* renamed from: y */
    public boolean f14783y = true;

    /* renamed from: f0 */
    public static boolean m14986f0(int i9, int i10) {
        return (i9 & i10) != 0;
    }

    @NonNull
    /* renamed from: A0 */
    public final T m14988A0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull InterfaceC6229h<Bitmap> interfaceC6229h) {
        return (T) m14990B0(downsampleStrategy, interfaceC6229h, true);
    }

    @NonNull
    @CheckResult
    /* renamed from: L0 */
    public <Y> T m15010L0(@NonNull Class<Y> cls, @NonNull InterfaceC6229h<Y> interfaceC6229h) {
        return (T) m15012M0(cls, interfaceC6229h, true);
    }

    @NonNull
    @CheckResult
    /* renamed from: N0 */
    public T m15014N0(@NonNull InterfaceC6229h<Bitmap> interfaceC6229h) {
        return (T) m15016O0(interfaceC6229h, true);
    }

    @NonNull
    @CheckResult
    /* renamed from: P0 */
    public T m15018P0(@NonNull InterfaceC6229h<Bitmap>... interfaceC6229hArr) {
        return interfaceC6229hArr.length > 1 ? (T) m15016O0(new C6224c(interfaceC6229hArr), true) : interfaceC6229hArr.length == 1 ? (T) m15014N0(interfaceC6229hArr[0]) : (T) m14994D0();
    }

    /* renamed from: Z */
    public final boolean m15031Z() {
        return m15037e0(4);
    }

    @NonNull
    /* renamed from: l0 */
    public T m15045l0() {
        this.f14778t = true;
        return (T) m14992C0();
    }

    @NonNull
    /* renamed from: r0 */
    public final T m15054r0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull InterfaceC6229h<Bitmap> interfaceC6229h) {
        return (T) m14990B0(downsampleStrategy, interfaceC6229h, false);
    }

    @NonNull
    @CheckResult
    /* renamed from: t0 */
    public <Y> T m15058t0(@NonNull Class<Y> cls, @NonNull InterfaceC6229h<Y> interfaceC6229h) {
        return (T) m15012M0(cls, interfaceC6229h, false);
    }

    @NonNull
    @CheckResult
    /* renamed from: u0 */
    public T m15060u0(@NonNull InterfaceC6229h<Bitmap> interfaceC6229h) {
        return (T) m15016O0(interfaceC6229h, false);
    }

    @NonNull
    @CheckResult
    /* renamed from: A */
    public T m14987A(@DrawableRes int i9) {
        if (this.f14780v) {
            return (T) mo14279o().m14987A(i9);
        }
        this.f14774p = i9;
        int i10 = this.f14759a | 16384;
        this.f14773o = null;
        this.f14759a = i10 & (-8193);
        return (T) m14994D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: B */
    public T m14989B(@Nullable Drawable drawable) {
        if (this.f14780v) {
            return (T) mo14279o().m14989B(drawable);
        }
        this.f14773o = drawable;
        int i9 = this.f14759a | 8192;
        this.f14774p = 0;
        this.f14759a = i9 & (-16385);
        return (T) m14994D0();
    }

    @NonNull
    /* renamed from: B0 */
    public final T m14990B0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull InterfaceC6229h<Bitmap> interfaceC6229h, boolean z9) {
        T t9 = z9 ? (T) m15008K0(downsampleStrategy, interfaceC6229h) : (T) m15056s0(downsampleStrategy, interfaceC6229h);
        t9.f14783y = true;
        return t9;
    }

    @NonNull
    @CheckResult
    /* renamed from: C */
    public T m14991C() {
        return (T) m14988A0(DownsampleStrategy.f14446c, new C5017z());
    }

    @NonNull
    /* renamed from: D0 */
    public final T m14994D0() {
        if (this.f14778t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) m14992C0();
    }

    @NonNull
    @CheckResult
    /* renamed from: E */
    public T m14995E(@IntRange(from = 0) long j9) {
        return (T) m14996E0(VideoDecoder.f14462g, Long.valueOf(j9));
    }

    @NonNull
    @CheckResult
    /* renamed from: E0 */
    public <Y> T m14996E0(@NonNull C6225d<Y> c6225d, @NonNull Y y9) {
        if (this.f14780v) {
            return (T) mo14279o().m14996E0(c6225d, y9);
        }
        C2669l.m2151d(c6225d);
        C2669l.m2151d(y9);
        this.f14775q.m20710e(c6225d, y9);
        return (T) m14994D0();
    }

    @NonNull
    /* renamed from: F */
    public final AbstractC4941h m14997F() {
        return this.f14761c;
    }

    @NonNull
    @CheckResult
    /* renamed from: F0 */
    public T m14998F0(@NonNull InterfaceC6223b interfaceC6223b) {
        if (this.f14780v) {
            return (T) mo14279o().m14998F0(interfaceC6223b);
        }
        this.f14770l = (InterfaceC6223b) C2669l.m2151d(interfaceC6223b);
        this.f14759a |= 1024;
        return (T) m14994D0();
    }

    /* renamed from: G */
    public final int m14999G() {
        return this.f14764f;
    }

    @NonNull
    @CheckResult
    /* renamed from: G0 */
    public T m15000G0(@FloatRange(from = 0.0d, m33to = WeightedLatLng.DEFAULT_INTENSITY) float f10) {
        if (this.f14780v) {
            return (T) mo14279o().m15000G0(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f14760b = f10;
        this.f14759a |= 2;
        return (T) m14994D0();
    }

    @Nullable
    /* renamed from: H */
    public final Drawable m15001H() {
        return this.f14763e;
    }

    @NonNull
    @CheckResult
    /* renamed from: H0 */
    public T m15002H0(boolean z9) {
        if (this.f14780v) {
            return (T) mo14279o().m15002H0(true);
        }
        this.f14767i = !z9;
        this.f14759a |= 256;
        return (T) m14994D0();
    }

    @Nullable
    /* renamed from: I */
    public final Drawable m15003I() {
        return this.f14773o;
    }

    @NonNull
    @CheckResult
    /* renamed from: I0 */
    public T m15004I0(@Nullable Resources.Theme theme) {
        if (this.f14780v) {
            return (T) mo14279o().m15004I0(theme);
        }
        C2669l.m2151d(theme);
        this.f14779u = theme;
        this.f14759a |= 32768;
        return (T) m14996E0(C7252l.f22703b, theme);
    }

    /* renamed from: J */
    public final int m15005J() {
        return this.f14774p;
    }

    @NonNull
    @CheckResult
    /* renamed from: J0 */
    public T m15006J0(@IntRange(from = 0) int i9) {
        return (T) m14996E0(C6674b.f20136b, Integer.valueOf(i9));
    }

    /* renamed from: K */
    public final boolean m15007K() {
        return this.f14782x;
    }

    @NonNull
    @CheckResult
    /* renamed from: K0 */
    public final T m15008K0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull InterfaceC6229h<Bitmap> interfaceC6229h) {
        if (this.f14780v) {
            return (T) mo14279o().m15008K0(downsampleStrategy, interfaceC6229h);
        }
        m15061v(downsampleStrategy);
        return (T) m15014N0(interfaceC6229h);
    }

    @NonNull
    /* renamed from: L */
    public final C6226e m15009L() {
        return this.f14775q;
    }

    /* renamed from: M */
    public final int m15011M() {
        return this.f14768j;
    }

    @NonNull
    /* renamed from: M0 */
    public <Y> T m15012M0(@NonNull Class<Y> cls, @NonNull InterfaceC6229h<Y> interfaceC6229h, boolean z9) {
        if (this.f14780v) {
            return (T) mo14279o().m15012M0(cls, interfaceC6229h, z9);
        }
        C2669l.m2151d(cls);
        C2669l.m2151d(interfaceC6229h);
        this.f14776r.put(cls, interfaceC6229h);
        int i9 = this.f14759a;
        this.f14772n = true;
        this.f14759a = 67584 | i9;
        this.f14783y = false;
        if (z9) {
            this.f14759a = i9 | 198656;
            this.f14771m = true;
        }
        return (T) m14994D0();
    }

    /* renamed from: N */
    public final int m15013N() {
        return this.f14769k;
    }

    @Nullable
    /* renamed from: O */
    public final Drawable m15015O() {
        return this.f14765g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: O0 */
    public T m15016O0(@NonNull InterfaceC6229h<Bitmap> interfaceC6229h, boolean z9) {
        if (this.f14780v) {
            return (T) mo14279o().m15016O0(interfaceC6229h, z9);
        }
        C5015x c5015x = new C5015x(interfaceC6229h, z9);
        m15012M0(Bitmap.class, interfaceC6229h, z9);
        m15012M0(Drawable.class, c5015x, z9);
        m15012M0(BitmapDrawable.class, c5015x.m14818c(), z9);
        m15012M0(GifDrawable.class, new C7426e(interfaceC6229h), z9);
        return (T) m14994D0();
    }

    /* renamed from: P */
    public final int m15017P() {
        return this.f14766h;
    }

    @NonNull
    /* renamed from: Q */
    public final Priority m15019Q() {
        return this.f14762d;
    }

    @NonNull
    @CheckResult
    @Deprecated
    /* renamed from: Q0 */
    public T m15020Q0(@NonNull InterfaceC6229h<Bitmap>... interfaceC6229hArr) {
        return (T) m15016O0(new C6224c(interfaceC6229hArr), true);
    }

    @NonNull
    /* renamed from: R */
    public final Class<?> m15021R() {
        return this.f14777s;
    }

    @NonNull
    @CheckResult
    /* renamed from: R0 */
    public T m15022R0(boolean z9) {
        if (this.f14780v) {
            return (T) mo14279o().m15022R0(z9);
        }
        this.f14784z = z9;
        this.f14759a |= 1048576;
        return (T) m14994D0();
    }

    @NonNull
    /* renamed from: S */
    public final InterfaceC6223b m15023S() {
        return this.f14770l;
    }

    @NonNull
    @CheckResult
    /* renamed from: S0 */
    public T m15024S0(boolean z9) {
        if (this.f14780v) {
            return (T) mo14279o().m15024S0(z9);
        }
        this.f14781w = z9;
        this.f14759a |= 262144;
        return (T) m14994D0();
    }

    /* renamed from: T */
    public final float m15025T() {
        return this.f14760b;
    }

    @Nullable
    /* renamed from: U */
    public final Resources.Theme m15026U() {
        return this.f14779u;
    }

    @NonNull
    /* renamed from: V */
    public final Map<Class<?>, InterfaceC6229h<?>> m15027V() {
        return this.f14776r;
    }

    /* renamed from: W */
    public final boolean m15028W() {
        return this.f14784z;
    }

    /* renamed from: X */
    public final boolean m15029X() {
        return this.f14781w;
    }

    /* renamed from: Y */
    public final boolean m15030Y() {
        return this.f14780v;
    }

    /* renamed from: a0 */
    public final boolean m15032a0() {
        return this.f14778t;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public T mo14265b(@NonNull AbstractC5043a<?> abstractC5043a) {
        if (this.f14780v) {
            return (T) mo14279o().mo14265b(abstractC5043a);
        }
        if (m14986f0(abstractC5043a.f14759a, 2)) {
            this.f14760b = abstractC5043a.f14760b;
        }
        if (m14986f0(abstractC5043a.f14759a, 262144)) {
            this.f14781w = abstractC5043a.f14781w;
        }
        if (m14986f0(abstractC5043a.f14759a, 1048576)) {
            this.f14784z = abstractC5043a.f14784z;
        }
        if (m14986f0(abstractC5043a.f14759a, 4)) {
            this.f14761c = abstractC5043a.f14761c;
        }
        if (m14986f0(abstractC5043a.f14759a, 8)) {
            this.f14762d = abstractC5043a.f14762d;
        }
        if (m14986f0(abstractC5043a.f14759a, 16)) {
            this.f14763e = abstractC5043a.f14763e;
            this.f14764f = 0;
            this.f14759a &= -33;
        }
        if (m14986f0(abstractC5043a.f14759a, 32)) {
            this.f14764f = abstractC5043a.f14764f;
            this.f14763e = null;
            this.f14759a &= -17;
        }
        if (m14986f0(abstractC5043a.f14759a, 64)) {
            this.f14765g = abstractC5043a.f14765g;
            this.f14766h = 0;
            this.f14759a &= -129;
        }
        if (m14986f0(abstractC5043a.f14759a, 128)) {
            this.f14766h = abstractC5043a.f14766h;
            this.f14765g = null;
            this.f14759a &= -65;
        }
        if (m14986f0(abstractC5043a.f14759a, 256)) {
            this.f14767i = abstractC5043a.f14767i;
        }
        if (m14986f0(abstractC5043a.f14759a, 512)) {
            this.f14769k = abstractC5043a.f14769k;
            this.f14768j = abstractC5043a.f14768j;
        }
        if (m14986f0(abstractC5043a.f14759a, 1024)) {
            this.f14770l = abstractC5043a.f14770l;
        }
        if (m14986f0(abstractC5043a.f14759a, 4096)) {
            this.f14777s = abstractC5043a.f14777s;
        }
        if (m14986f0(abstractC5043a.f14759a, 8192)) {
            this.f14773o = abstractC5043a.f14773o;
            this.f14774p = 0;
            this.f14759a &= -16385;
        }
        if (m14986f0(abstractC5043a.f14759a, 16384)) {
            this.f14774p = abstractC5043a.f14774p;
            this.f14773o = null;
            this.f14759a &= -8193;
        }
        if (m14986f0(abstractC5043a.f14759a, 32768)) {
            this.f14779u = abstractC5043a.f14779u;
        }
        if (m14986f0(abstractC5043a.f14759a, 65536)) {
            this.f14772n = abstractC5043a.f14772n;
        }
        if (m14986f0(abstractC5043a.f14759a, 131072)) {
            this.f14771m = abstractC5043a.f14771m;
        }
        if (m14986f0(abstractC5043a.f14759a, 2048)) {
            this.f14776r.putAll(abstractC5043a.f14776r);
            this.f14783y = abstractC5043a.f14783y;
        }
        if (m14986f0(abstractC5043a.f14759a, 524288)) {
            this.f14782x = abstractC5043a.f14782x;
        }
        if (!this.f14772n) {
            this.f14776r.clear();
            int i9 = this.f14759a;
            this.f14771m = false;
            this.f14759a = i9 & (-133121);
            this.f14783y = true;
        }
        this.f14759a |= abstractC5043a.f14759a;
        this.f14775q.m20709d(abstractC5043a.f14775q);
        return (T) m14994D0();
    }

    /* renamed from: b0 */
    public final boolean m15033b0() {
        return this.f14767i;
    }

    /* renamed from: c0 */
    public final boolean m15034c0() {
        return m15037e0(8);
    }

    /* renamed from: d0 */
    public boolean m15035d0() {
        return this.f14783y;
    }

    @NonNull
    /* renamed from: e */
    public T m15036e() {
        if (this.f14778t && !this.f14780v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f14780v = true;
        return (T) m15045l0();
    }

    /* renamed from: e0 */
    public final boolean m15037e0(int i9) {
        return m14986f0(this.f14759a, i9);
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC5043a) {
            AbstractC5043a abstractC5043a = (AbstractC5043a) obj;
            if (Float.compare(abstractC5043a.f14760b, this.f14760b) == 0 && this.f14764f == abstractC5043a.f14764f && C2671n.m2156d(this.f14763e, abstractC5043a.f14763e) && this.f14766h == abstractC5043a.f14766h && C2671n.m2156d(this.f14765g, abstractC5043a.f14765g) && this.f14774p == abstractC5043a.f14774p && C2671n.m2156d(this.f14773o, abstractC5043a.f14773o) && this.f14767i == abstractC5043a.f14767i && this.f14768j == abstractC5043a.f14768j && this.f14769k == abstractC5043a.f14769k && this.f14771m == abstractC5043a.f14771m && this.f14772n == abstractC5043a.f14772n && this.f14781w == abstractC5043a.f14781w && this.f14782x == abstractC5043a.f14782x && this.f14761c.equals(abstractC5043a.f14761c) && this.f14762d == abstractC5043a.f14762d && this.f14775q.equals(abstractC5043a.f14775q) && this.f14776r.equals(abstractC5043a.f14776r) && this.f14777s.equals(abstractC5043a.f14777s) && C2671n.m2156d(this.f14770l, abstractC5043a.f14770l) && C2671n.m2156d(this.f14779u, abstractC5043a.f14779u)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public T m15038f() {
        return (T) m15008K0(DownsampleStrategy.f14448e, new C5003n());
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public T m15039g() {
        return (T) m14988A0(DownsampleStrategy.f14447d, new C5005o());
    }

    /* renamed from: g0 */
    public final boolean m15040g0() {
        return m15037e0(256);
    }

    /* renamed from: h0 */
    public final boolean m15041h0() {
        return this.f14772n;
    }

    public int hashCode() {
        return C2671n.m2169q(this.f14779u, C2671n.m2169q(this.f14770l, C2671n.m2169q(this.f14777s, C2671n.m2169q(this.f14776r, C2671n.m2169q(this.f14775q, C2671n.m2169q(this.f14762d, C2671n.m2169q(this.f14761c, C2671n.m2171s(this.f14782x, C2671n.m2171s(this.f14781w, C2671n.m2171s(this.f14772n, C2671n.m2171s(this.f14771m, C2671n.m2168p(this.f14769k, C2671n.m2168p(this.f14768j, C2671n.m2171s(this.f14767i, C2671n.m2169q(this.f14773o, C2671n.m2168p(this.f14774p, C2671n.m2169q(this.f14765g, C2671n.m2168p(this.f14766h, C2671n.m2169q(this.f14763e, C2671n.m2168p(this.f14764f, C2671n.m2165m(this.f14760b)))))))))))))))))))));
    }

    /* renamed from: i0 */
    public final boolean m15042i0() {
        return this.f14771m;
    }

    /* renamed from: j0 */
    public final boolean m15043j0() {
        return m15037e0(2048);
    }

    /* renamed from: k0 */
    public final boolean m15044k0() {
        return C2671n.m2175w(this.f14769k, this.f14768j);
    }

    @NonNull
    @CheckResult
    /* renamed from: m0 */
    public T m15046m0(boolean z9) {
        if (this.f14780v) {
            return (T) mo14279o().m15046m0(z9);
        }
        this.f14782x = z9;
        this.f14759a |= 524288;
        return (T) m14994D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: n */
    public T m15047n() {
        return (T) m15008K0(DownsampleStrategy.f14447d, new C5007p());
    }

    @NonNull
    @CheckResult
    /* renamed from: n0 */
    public T m15048n0() {
        return (T) m15056s0(DownsampleStrategy.f14448e, new C5003n());
    }

    @NonNull
    @CheckResult
    /* renamed from: o0 */
    public T m15049o0() {
        return (T) m15054r0(DownsampleStrategy.f14447d, new C5005o());
    }

    @NonNull
    @CheckResult
    /* renamed from: p0 */
    public T m15050p0() {
        return (T) m15056s0(DownsampleStrategy.f14448e, new C5007p());
    }

    @NonNull
    @CheckResult
    /* renamed from: q */
    public T m15051q(@NonNull Class<?> cls) {
        if (this.f14780v) {
            return (T) mo14279o().m15051q(cls);
        }
        this.f14777s = (Class) C2669l.m2151d(cls);
        this.f14759a |= 4096;
        return (T) m14994D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: q0 */
    public T m15052q0() {
        return (T) m15054r0(DownsampleStrategy.f14446c, new C5017z());
    }

    @NonNull
    @CheckResult
    /* renamed from: r */
    public T m15053r() {
        return (T) m14996E0(C5013v.f14571k, Boolean.FALSE);
    }

    @NonNull
    @CheckResult
    /* renamed from: s */
    public T m15055s(@NonNull AbstractC4941h abstractC4941h) {
        if (this.f14780v) {
            return (T) mo14279o().m15055s(abstractC4941h);
        }
        this.f14761c = (AbstractC4941h) C2669l.m2151d(abstractC4941h);
        this.f14759a |= 4;
        return (T) m14994D0();
    }

    @NonNull
    /* renamed from: s0 */
    public final T m15056s0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull InterfaceC6229h<Bitmap> interfaceC6229h) {
        if (this.f14780v) {
            return (T) mo14279o().m15056s0(downsampleStrategy, interfaceC6229h);
        }
        m15061v(downsampleStrategy);
        return (T) m15016O0(interfaceC6229h, false);
    }

    @NonNull
    @CheckResult
    /* renamed from: t */
    public T m15057t() {
        return (T) m14996E0(C7428g.f23107b, Boolean.TRUE);
    }

    @NonNull
    @CheckResult
    /* renamed from: u */
    public T m15059u() {
        if (this.f14780v) {
            return (T) mo14279o().m15059u();
        }
        this.f14776r.clear();
        int i9 = this.f14759a;
        this.f14771m = false;
        this.f14772n = false;
        this.f14759a = (i9 & (-133121)) | 65536;
        this.f14783y = true;
        return (T) m14994D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: v */
    public T m15061v(@NonNull DownsampleStrategy downsampleStrategy) {
        return (T) m14996E0(DownsampleStrategy.f14451h, C2669l.m2151d(downsampleStrategy));
    }

    @NonNull
    @CheckResult
    /* renamed from: w */
    public T m15063w(@NonNull Bitmap.CompressFormat compressFormat) {
        return (T) m14996E0(C4985e.f14520c, C2669l.m2151d(compressFormat));
    }

    @NonNull
    @CheckResult
    /* renamed from: w0 */
    public T m15064w0(int i9, int i10) {
        if (this.f14780v) {
            return (T) mo14279o().m15064w0(i9, i10);
        }
        this.f14769k = i9;
        this.f14768j = i10;
        this.f14759a |= 512;
        return (T) m14994D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: x */
    public T m15065x(@IntRange(from = 0, m34to = DeepSeekRequester.f15488e) int i9) {
        return (T) m14996E0(C4985e.f14519b, Integer.valueOf(i9));
    }

    @NonNull
    @CheckResult
    /* renamed from: x0 */
    public T m15066x0(@DrawableRes int i9) {
        if (this.f14780v) {
            return (T) mo14279o().m15066x0(i9);
        }
        this.f14766h = i9;
        int i10 = this.f14759a | 128;
        this.f14765g = null;
        this.f14759a = i10 & (-65);
        return (T) m14994D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: y */
    public T m15067y(@DrawableRes int i9) {
        if (this.f14780v) {
            return (T) mo14279o().m15067y(i9);
        }
        this.f14764f = i9;
        int i10 = this.f14759a | 32;
        this.f14763e = null;
        this.f14759a = i10 & (-17);
        return (T) m14994D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: y0 */
    public T m15068y0(@Nullable Drawable drawable) {
        if (this.f14780v) {
            return (T) mo14279o().m15068y0(drawable);
        }
        this.f14765g = drawable;
        int i9 = this.f14759a | 64;
        this.f14766h = 0;
        this.f14759a = i9 & (-129);
        return (T) m14994D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: z */
    public T m15069z(@Nullable Drawable drawable) {
        if (this.f14780v) {
            return (T) mo14279o().m15069z(drawable);
        }
        this.f14763e = drawable;
        int i9 = this.f14759a | 16;
        this.f14764f = 0;
        this.f14759a = i9 & (-33);
        return (T) m14994D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: z0 */
    public T m15070z0(@NonNull Priority priority) {
        if (this.f14780v) {
            return (T) mo14279o().m15070z0(priority);
        }
        this.f14762d = (Priority) C2669l.m2151d(priority);
        this.f14759a |= 8;
        return (T) m14994D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: D */
    public T m14993D(@NonNull DecodeFormat decodeFormat) {
        C2669l.m2151d(decodeFormat);
        return (T) m14996E0(C5013v.f14567g, decodeFormat).m14996E0(C7428g.f23106a, decodeFormat);
    }

    @Override // 
    @CheckResult
    /* renamed from: o */
    public T mo14279o() {
        try {
            T t9 = (T) super.clone();
            C6226e c6226e = new C6226e();
            t9.f14775q = c6226e;
            c6226e.m20709d(this.f14775q);
            CachedHashCodeArrayMap cachedHashCodeArrayMap = new CachedHashCodeArrayMap();
            t9.f14776r = cachedHashCodeArrayMap;
            cachedHashCodeArrayMap.putAll(this.f14776r);
            t9.f14778t = false;
            t9.f14780v = false;
            return t9;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: v0 */
    public T m15062v0(int i9) {
        return (T) m15064w0(i9, i9);
    }

    /* renamed from: C0 */
    public final T m14992C0() {
        return this;
    }
}
