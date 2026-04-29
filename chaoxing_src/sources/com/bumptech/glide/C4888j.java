package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.load.engine.AbstractC4941h;
import com.bumptech.glide.request.AbstractC5043a;
import com.bumptech.glide.request.C5044b;
import com.bumptech.glide.request.C5048f;
import com.bumptech.glide.request.C5050h;
import com.bumptech.glide.request.C5052j;
import com.bumptech.glide.request.InterfaceC5047e;
import com.bumptech.glide.request.InterfaceC5049g;
import com.bumptech.glide.request.InterfaceFutureC5046d;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p017b4.C2595a;
import p028c4.C2662e;
import p028c4.C2669l;
import p028c4.C2671n;
import p411z3.AbstractC7904r;
import p411z3.C7899m;
import p411z3.InterfaceC7902p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4888j<TranscodeType> extends AbstractC5043a<C4888j<TranscodeType>> implements Cloneable, InterfaceC4886h<C4888j<TranscodeType>> {

    /* renamed from: Z0 */
    public static final C5050h f14028Z0 = new C5050h().m15055s(AbstractC4941h.f14276c).m15070z0(Priority.LOW).m15002H0(true);

    /* renamed from: C0 */
    @Nullable
    public C4888j<TranscodeType> f14029C0;

    /* renamed from: P0 */
    @Nullable
    public C4888j<TranscodeType> f14030P0;

    /* renamed from: V */
    public final Context f14031V;

    /* renamed from: V0 */
    @Nullable
    public Float f14032V0;

    /* renamed from: W */
    public final ComponentCallbacks2C4889k f14033W;

    /* renamed from: W0 */
    public boolean f14034W0;

    /* renamed from: X */
    public final Class<TranscodeType> f14035X;

    /* renamed from: X0 */
    public boolean f14036X0;

    /* renamed from: Y */
    public final ComponentCallbacks2C4877c f14037Y;

    /* renamed from: Y0 */
    public boolean f14038Y0;

    /* renamed from: Z */
    public final C4883e f14039Z;

    /* renamed from: a0 */
    @NonNull
    public AbstractC4890l<?, ? super TranscodeType> f14040a0;

    /* renamed from: b0 */
    @Nullable
    public Object f14041b0;

    /* renamed from: c0 */
    @Nullable
    public List<InterfaceC5049g<TranscodeType>> f14042c0;

    @SuppressLint({"CheckResult"})
    public C4888j(@NonNull ComponentCallbacks2C4877c componentCallbacks2C4877c, ComponentCallbacks2C4889k componentCallbacks2C4889k, Class<TranscodeType> cls, Context context) {
        this.f14034W0 = true;
        this.f14037Y = componentCallbacks2C4877c;
        this.f14033W = componentCallbacks2C4889k;
        this.f14035X = cls;
        this.f14031V = context;
        this.f14040a0 = componentCallbacks2C4889k.m14295D(cls);
        this.f14039Z = componentCallbacks2C4877c.m14109k();
        m14272h1(componentCallbacks2C4889k.m14293B());
        mo14265b(componentCallbacks2C4889k.m14294C());
    }

    @NonNull
    @CheckResult
    /* renamed from: G1 */
    public C4888j<TranscodeType> m14254G1(@Nullable List<C4888j<TranscodeType>> list) {
        C4888j<TranscodeType> c4888jM14253F1 = null;
        if (list == null || list.isEmpty()) {
            return m14253F1(null);
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            C4888j<TranscodeType> c4888j = list.get(size);
            if (c4888j != null) {
                c4888jM14253F1 = c4888jM14253F1 == null ? c4888j : c4888j.m14253F1(c4888jM14253F1);
            }
        }
        return m14253F1(c4888jM14253F1);
    }

    @NonNull
    /* renamed from: j1 */
    public <Y extends InterfaceC7902p<TranscodeType>> Y m14274j1(@NonNull Y y9) {
        return (Y) m14276l1(y9, null, C2662e.m2126b());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f14043a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f14044b;

        static {
            int[] iArr = new int[Priority.values().length];
            f14044b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14044b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14044b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14044b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f14043a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14043a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14043a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14043a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14043a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14043a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14043a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14043a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @NonNull
    /* renamed from: A1 */
    public InterfaceC7902p<TranscodeType> m14248A1() {
        return m14249B1(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    /* renamed from: B1 */
    public InterfaceC7902p<TranscodeType> m14249B1(int i9, int i10) {
        return m14274j1(C7899m.m26091c(this.f14033W, i9, i10));
    }

    @NonNull
    /* renamed from: C1 */
    public InterfaceFutureC5046d<TranscodeType> m14250C1() {
        return m14251D1(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    /* renamed from: D1 */
    public InterfaceFutureC5046d<TranscodeType> m14251D1(int i9, int i10) {
        C5048f c5048f = new C5048f(i9, i10);
        return (InterfaceFutureC5046d) m14276l1(c5048f, c5048f, C2662e.m2125a());
    }

    @NonNull
    @CheckResult
    /* renamed from: H1 */
    public C4888j<TranscodeType> m14255H1(@Nullable C4888j<TranscodeType>... c4888jArr) {
        return (c4888jArr == null || c4888jArr.length == 0) ? m14253F1(null) : m14254G1(Arrays.asList(c4888jArr));
    }

    /* renamed from: V0 */
    public final InterfaceC5047e m14259V0(InterfaceC7902p<TranscodeType> interfaceC7902p, @Nullable InterfaceC5049g<TranscodeType> interfaceC5049g, AbstractC5043a<?> abstractC5043a, Executor executor) {
        return m14260W0(new Object(), interfaceC7902p, interfaceC5049g, null, this.f14040a0, abstractC5043a.m15019Q(), abstractC5043a.m15013N(), abstractC5043a.m15011M(), abstractC5043a, executor);
    }

    /* renamed from: W0 */
    public final InterfaceC5047e m14260W0(Object obj, InterfaceC7902p<TranscodeType> interfaceC7902p, @Nullable InterfaceC5049g<TranscodeType> interfaceC5049g, @Nullable RequestCoordinator requestCoordinator, AbstractC4890l<?, ? super TranscodeType> abstractC4890l, Priority priority, int i9, int i10, AbstractC5043a<?> abstractC5043a, Executor executor) {
        C5044b c5044b;
        RequestCoordinator requestCoordinator2;
        Object obj2;
        InterfaceC7902p<TranscodeType> interfaceC7902p2;
        InterfaceC5049g<TranscodeType> interfaceC5049g2;
        AbstractC4890l<?, ? super TranscodeType> abstractC4890l2;
        Priority priority2;
        int i11;
        int i12;
        AbstractC5043a<?> abstractC5043a2;
        Executor executor2;
        C4888j<TranscodeType> c4888j;
        if (this.f14030P0 != null) {
            c5044b = new C5044b(obj, requestCoordinator);
            requestCoordinator2 = c5044b;
            c4888j = this;
            obj2 = obj;
            interfaceC7902p2 = interfaceC7902p;
            interfaceC5049g2 = interfaceC5049g;
            abstractC4890l2 = abstractC4890l;
            priority2 = priority;
            i11 = i9;
            i12 = i10;
            abstractC5043a2 = abstractC5043a;
            executor2 = executor;
        } else {
            c5044b = null;
            requestCoordinator2 = requestCoordinator;
            obj2 = obj;
            interfaceC7902p2 = interfaceC7902p;
            interfaceC5049g2 = interfaceC5049g;
            abstractC4890l2 = abstractC4890l;
            priority2 = priority;
            i11 = i9;
            i12 = i10;
            abstractC5043a2 = abstractC5043a;
            executor2 = executor;
            c4888j = this;
        }
        InterfaceC5047e interfaceC5047eM14261X0 = c4888j.m14261X0(obj2, interfaceC7902p2, interfaceC5049g2, requestCoordinator2, abstractC4890l2, priority2, i11, i12, abstractC5043a2, executor2);
        if (c5044b == null) {
            return interfaceC5047eM14261X0;
        }
        int iM15013N = this.f14030P0.m15013N();
        int iM15011M = this.f14030P0.m15011M();
        if (C2671n.m2175w(i9, i10) && !this.f14030P0.m15044k0()) {
            iM15013N = abstractC5043a.m15013N();
            iM15011M = abstractC5043a.m15011M();
        }
        C4888j<TranscodeType> c4888j2 = this.f14030P0;
        C5044b c5044b2 = c5044b;
        c5044b2.m15075n(interfaceC5047eM14261X0, c4888j2.m14260W0(obj, interfaceC7902p, interfaceC5049g, c5044b2, c4888j2.f14040a0, c4888j2.m15019Q(), iM15013N, iM15011M, this.f14030P0, executor));
        return c5044b2;
    }

    /* renamed from: X0 */
    public final InterfaceC5047e m14261X0(Object obj, InterfaceC7902p<TranscodeType> interfaceC7902p, InterfaceC5049g<TranscodeType> interfaceC5049g, @Nullable RequestCoordinator requestCoordinator, AbstractC4890l<?, ? super TranscodeType> abstractC4890l, Priority priority, int i9, int i10, AbstractC5043a<?> abstractC5043a, Executor executor) {
        C4888j<TranscodeType> c4888j = this.f14029C0;
        if (c4888j == null) {
            if (this.f14032V0 == null) {
                return m14291z1(obj, interfaceC7902p, interfaceC5049g, abstractC5043a, requestCoordinator, abstractC4890l, priority, i9, i10, executor);
            }
            C5052j c5052j = new C5052j(obj, requestCoordinator);
            c5052j.m15112m(m14291z1(obj, interfaceC7902p, interfaceC5049g, abstractC5043a, c5052j, abstractC4890l, priority, i9, i10, executor), m14291z1(obj, interfaceC7902p, interfaceC5049g, abstractC5043a.mo14279o().m15000G0(this.f14032V0.floatValue()), c5052j, abstractC4890l, m14271g1(priority), i9, i10, executor));
            return c5052j;
        }
        if (this.f14038Y0) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        AbstractC4890l<?, ? super TranscodeType> abstractC4890l2 = c4888j.f14034W0 ? abstractC4890l : c4888j.f14040a0;
        Priority priorityM15019Q = c4888j.m15034c0() ? this.f14029C0.m15019Q() : m14271g1(priority);
        int iM15013N = this.f14029C0.m15013N();
        int iM15011M = this.f14029C0.m15011M();
        if (C2671n.m2175w(i9, i10) && !this.f14029C0.m15044k0()) {
            iM15013N = abstractC5043a.m15013N();
            iM15011M = abstractC5043a.m15011M();
        }
        C5052j c5052j2 = new C5052j(obj, requestCoordinator);
        InterfaceC5047e interfaceC5047eM14291z1 = m14291z1(obj, interfaceC7902p, interfaceC5049g, abstractC5043a, c5052j2, abstractC4890l, priority, i9, i10, executor);
        this.f14038Y0 = true;
        C4888j c4888j2 = (C4888j<TranscodeType>) this.f14029C0;
        InterfaceC5047e interfaceC5047eM14260W0 = c4888j2.m14260W0(obj, interfaceC7902p, interfaceC5049g, c5052j2, abstractC4890l2, priorityM15019Q, iM15013N, iM15011M, c4888j2, executor);
        this.f14038Y0 = false;
        c5052j2.m15112m(interfaceC5047eM14291z1, interfaceC5047eM14260W0);
        return c5052j2;
    }

    @NonNull
    @CheckResult
    /* renamed from: d1 */
    public C4888j<TranscodeType> m14268d1(Object obj) {
        return obj == null ? m14267c1(null) : m14267c1(m14263Z0().mo14238j(obj));
    }

    @NonNull
    @CheckResult
    /* renamed from: e1 */
    public C4888j<File> m14269e1() {
        return new C4888j(File.class, this).mo14265b(f14028Z0);
    }

    @Override // com.bumptech.glide.request.AbstractC5043a
    public boolean equals(Object obj) {
        if (obj instanceof C4888j) {
            C4888j c4888j = (C4888j) obj;
            if (super.equals(c4888j) && Objects.equals(this.f14035X, c4888j.f14035X) && this.f14040a0.equals(c4888j.f14040a0) && Objects.equals(this.f14041b0, c4888j.f14041b0) && Objects.equals(this.f14042c0, c4888j.f14042c0) && Objects.equals(this.f14029C0, c4888j.f14029C0) && Objects.equals(this.f14030P0, c4888j.f14030P0) && Objects.equals(this.f14032V0, c4888j.f14032V0) && this.f14034W0 == c4888j.f14034W0 && this.f14036X0 == c4888j.f14036X0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f1 */
    public ComponentCallbacks2C4889k m14270f1() {
        return this.f14033W;
    }

    @NonNull
    /* renamed from: g1 */
    public final Priority m14271g1(@NonNull Priority priority) {
        int i9 = a.f14044b[priority.ordinal()];
        if (i9 == 1) {
            return Priority.NORMAL;
        }
        if (i9 == 2) {
            return Priority.HIGH;
        }
        if (i9 == 3 || i9 == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + m15019Q());
    }

    /* renamed from: z1 */
    public final InterfaceC5047e m14291z1(Object obj, InterfaceC7902p<TranscodeType> interfaceC7902p, InterfaceC5049g<TranscodeType> interfaceC5049g, AbstractC5043a<?> abstractC5043a, RequestCoordinator requestCoordinator, AbstractC4890l<?, ? super TranscodeType> abstractC4890l, Priority priority, int i9, int i10, Executor executor) {
        Context context = this.f14031V;
        C4883e c4883e = this.f14039Z;
        return SingleRequest.m14962x(context, c4883e, obj, this.f14041b0, this.f14035X, abstractC5043a, i9, i10, priority, interfaceC7902p, interfaceC5049g, this.f14042c0, requestCoordinator, c4883e.m14211f(), abstractC4890l.m14332c(), executor);
    }

    @NonNull
    @CheckResult
    @Deprecated
    /* renamed from: E1 */
    public C4888j<TranscodeType> m14252E1(float f10) {
        if (m15030Y()) {
            return clone().m14252E1(f10);
        }
        if (f10 >= 0.0f && f10 <= 1.0f) {
            this.f14032V0 = Float.valueOf(f10);
            return m14994D0();
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    @NonNull
    @CheckResult
    /* renamed from: F1 */
    public C4888j<TranscodeType> m14253F1(@Nullable C4888j<TranscodeType> c4888j) {
        if (m15030Y()) {
            return clone().m14253F1(c4888j);
        }
        this.f14029C0 = c4888j;
        return m14994D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: I1 */
    public C4888j<TranscodeType> m14256I1(@NonNull AbstractC4890l<?, ? super TranscodeType> abstractC4890l) {
        if (m15030Y()) {
            return clone().m14256I1(abstractC4890l);
        }
        this.f14040a0 = (AbstractC4890l) C2669l.m2151d(abstractC4890l);
        this.f14034W0 = false;
        return m14994D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: T0 */
    public C4888j<TranscodeType> m14257T0(@Nullable InterfaceC5049g<TranscodeType> interfaceC5049g) {
        if (m15030Y()) {
            return clone().m14257T0(interfaceC5049g);
        }
        if (interfaceC5049g != null) {
            if (this.f14042c0 == null) {
                this.f14042c0 = new ArrayList();
            }
            this.f14042c0.add(interfaceC5049g);
        }
        return m14994D0();
    }

    @Override // com.bumptech.glide.request.AbstractC5043a
    @NonNull
    @CheckResult
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public C4888j<TranscodeType> mo14265b(@NonNull AbstractC5043a<?> abstractC5043a) {
        C2669l.m2151d(abstractC5043a);
        return (C4888j) super.mo14265b(abstractC5043a);
    }

    @Override // com.bumptech.glide.request.AbstractC5043a
    @CheckResult
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C4888j<TranscodeType> mo14279o() {
        C4888j<TranscodeType> c4888j = (C4888j) super.mo14279o();
        c4888j.f14040a0 = c4888j.f14040a0.clone();
        if (c4888j.f14042c0 != null) {
            c4888j.f14042c0 = new ArrayList(c4888j.f14042c0);
        }
        C4888j<TranscodeType> c4888j2 = c4888j.f14029C0;
        if (c4888j2 != null) {
            c4888j.f14029C0 = c4888j2.clone();
        }
        C4888j<TranscodeType> c4888j3 = c4888j.f14030P0;
        if (c4888j3 != null) {
            c4888j.f14030P0 = c4888j3.clone();
        }
        return c4888j;
    }

    /* renamed from: Z0 */
    public final C4888j<TranscodeType> m14263Z0() {
        return clone().m14267c1(null).m14253F1(null);
    }

    @CheckResult
    @Deprecated
    /* renamed from: a1 */
    public InterfaceFutureC5046d<File> m14264a1(int i9, int i10) {
        return m14269e1().m14251D1(i9, i10);
    }

    @CheckResult
    @Deprecated
    /* renamed from: b1 */
    public <Y extends InterfaceC7902p<File>> Y m14266b1(@NonNull Y y9) {
        return (Y) m14269e1().m14274j1(y9);
    }

    @NonNull
    /* renamed from: c1 */
    public C4888j<TranscodeType> m14267c1(@Nullable C4888j<TranscodeType> c4888j) {
        if (m15030Y()) {
            return clone().m14267c1(c4888j);
        }
        this.f14030P0 = c4888j;
        return m14994D0();
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: h1 */
    public final void m14272h1(List<InterfaceC5049g<Object>> list) {
        Iterator<InterfaceC5049g<Object>> it = list.iterator();
        while (it.hasNext()) {
            m14257T0((InterfaceC5049g) it.next());
        }
    }

    @Override // com.bumptech.glide.request.AbstractC5043a
    public int hashCode() {
        return C2671n.m2171s(this.f14036X0, C2671n.m2171s(this.f14034W0, C2671n.m2169q(this.f14032V0, C2671n.m2169q(this.f14030P0, C2671n.m2169q(this.f14029C0, C2671n.m2169q(this.f14042c0, C2671n.m2169q(this.f14041b0, C2671n.m2169q(this.f14040a0, C2671n.m2169q(this.f14035X, super.hashCode())))))))));
    }

    @Deprecated
    /* renamed from: i1 */
    public InterfaceFutureC5046d<TranscodeType> m14273i1(int i9, int i10) {
        return m14251D1(i9, i10);
    }

    /* renamed from: k1 */
    public final <Y extends InterfaceC7902p<TranscodeType>> Y m14275k1(@NonNull Y y9, @Nullable InterfaceC5049g<TranscodeType> interfaceC5049g, AbstractC5043a<?> abstractC5043a, Executor executor) {
        C2669l.m2151d(y9);
        if (this.f14036X0) {
            InterfaceC5047e interfaceC5047eM14259V0 = m14259V0(y9, interfaceC5049g, abstractC5043a, executor);
            InterfaceC5047e interfaceC5047eMo14228e = y9.mo14228e();
            if (interfaceC5047eM14259V0.mo14967f(interfaceC5047eMo14228e) && !m14278n1(abstractC5043a, interfaceC5047eMo14228e)) {
                if (!((InterfaceC5047e) C2669l.m2151d(interfaceC5047eMo14228e)).isRunning()) {
                    interfaceC5047eMo14228e.mo14969h();
                }
                return y9;
            }
            this.f14033W.m14327y(y9);
            y9.mo14233n(interfaceC5047eM14259V0);
            this.f14033W.m14315X(y9, interfaceC5047eM14259V0);
            return y9;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    @NonNull
    /* renamed from: l1 */
    public <Y extends InterfaceC7902p<TranscodeType>> Y m14276l1(@NonNull Y y9, @Nullable InterfaceC5049g<TranscodeType> interfaceC5049g, Executor executor) {
        return (Y) m14275k1(y9, interfaceC5049g, this, executor);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    @NonNull
    /* renamed from: m1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC7904r<ImageView, TranscodeType> m14277m1(@NonNull ImageView imageView) {
        C4888j<TranscodeType> c4888jM15048n0;
        C2671n.m2154b();
        C2669l.m2151d(imageView);
        if (!m15043j0() && m15041h0() && imageView.getScaleType() != null) {
            switch (a.f14043a[imageView.getScaleType().ordinal()]) {
                case 1:
                    c4888jM15048n0 = mo14279o().m15048n0();
                    break;
                case 2:
                    c4888jM15048n0 = mo14279o().m15049o0();
                    break;
                case 3:
                case 4:
                case 5:
                    c4888jM15048n0 = mo14279o().m15052q0();
                    break;
                case 6:
                    c4888jM15048n0 = mo14279o().m15049o0();
                    break;
            }
        } else {
            c4888jM15048n0 = this;
        }
        return (AbstractC7904r) m14275k1(this.f14039Z.m14206a(imageView, this.f14035X), null, c4888jM15048n0, C2662e.m2126b());
    }

    /* renamed from: n1 */
    public final boolean m14278n1(AbstractC5043a<?> abstractC5043a, InterfaceC5047e interfaceC5047e) {
        if (!abstractC5043a.m15033b0() && interfaceC5047e.isComplete()) {
            return true;
        }
        return false;
    }

    @NonNull
    @CheckResult
    /* renamed from: o1 */
    public C4888j<TranscodeType> m14280o1(@Nullable InterfaceC5049g<TranscodeType> interfaceC5049g) {
        if (m15030Y()) {
            return clone().m14280o1(interfaceC5049g);
        }
        this.f14042c0 = null;
        return m14257T0(interfaceC5049g);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: p1, reason: merged with bridge method [inline-methods] */
    public C4888j<TranscodeType> mo14241m(@Nullable Bitmap bitmap) {
        return m14290y1(bitmap).mo14265b(C5050h.m15088Y0(AbstractC4941h.f14275b));
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: q1, reason: merged with bridge method [inline-methods] */
    public C4888j<TranscodeType> mo14237d(@Nullable Drawable drawable) {
        return m14290y1(drawable).mo14265b(C5050h.m15088Y0(AbstractC4941h.f14275b));
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: r1, reason: merged with bridge method [inline-methods] */
    public C4888j<TranscodeType> mo14239k(@Nullable Uri uri) {
        return m14290y1(uri);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: s1, reason: merged with bridge method [inline-methods] */
    public C4888j<TranscodeType> mo14236c(@Nullable File file) {
        return m14290y1(file);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: t1, reason: merged with bridge method [inline-methods] */
    public C4888j<TranscodeType> mo14242p(@Nullable @DrawableRes @RawRes Integer num) {
        return m14290y1(num).mo14265b(C5050h.m15105p1(C2595a.m1931c(this.f14031V)));
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: u1, reason: merged with bridge method [inline-methods] */
    public C4888j<TranscodeType> mo14238j(@Nullable Object obj) {
        return m14290y1(obj);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: v1, reason: merged with bridge method [inline-methods] */
    public C4888j<TranscodeType> load(@Nullable String str) {
        return m14290y1(str);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @CheckResult
    @Deprecated
    /* renamed from: w1, reason: merged with bridge method [inline-methods] */
    public C4888j<TranscodeType> mo14235a(@Nullable URL url) {
        return m14290y1(url);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: x1, reason: merged with bridge method [inline-methods] */
    public C4888j<TranscodeType> mo14240l(@Nullable byte[] bArr) {
        C4888j<TranscodeType> c4888jM14290y1 = m14290y1(bArr);
        if (!c4888jM14290y1.m15031Z()) {
            c4888jM14290y1 = c4888jM14290y1.mo14265b(C5050h.m15088Y0(AbstractC4941h.f14275b));
        }
        if (!c4888jM14290y1.m15040g0()) {
            return c4888jM14290y1.mo14265b(C5050h.m15107r1(true));
        }
        return c4888jM14290y1;
    }

    @NonNull
    /* renamed from: y1 */
    public final C4888j<TranscodeType> m14290y1(@Nullable Object obj) {
        if (m15030Y()) {
            return clone().m14290y1(obj);
        }
        this.f14041b0 = obj;
        this.f14036X0 = true;
        return m14994D0();
    }

    @SuppressLint({"CheckResult"})
    public C4888j(Class<TranscodeType> cls, C4888j<?> c4888j) {
        this(c4888j.f14037Y, c4888j.f14033W, cls, c4888j.f14031V);
        this.f14041b0 = c4888j.f14041b0;
        this.f14036X0 = c4888j.f14036X0;
        mo14265b(c4888j);
    }
}
