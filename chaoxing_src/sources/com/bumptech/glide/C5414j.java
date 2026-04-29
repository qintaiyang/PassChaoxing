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
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.AbstractC5569a;
import com.bumptech.glide.request.C5570b;
import com.bumptech.glide.request.C5574f;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.C5578j;
import com.bumptech.glide.request.InterfaceC5573e;
import com.bumptech.glide.request.InterfaceC5575g;
import com.bumptech.glide.request.InterfaceFutureC5572d;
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
import p040b4.C2863a;
import p058c4.C3107e;
import p058c4.C3114l;
import p058c4.C3116n;
import p1144z3.AbstractC41865r;
import p1144z3.C41860m;
import p1144z3.InterfaceC41863p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5414j<TranscodeType> extends AbstractC5569a<C5414j<TranscodeType>> implements Cloneable, InterfaceC5412h<C5414j<TranscodeType>> {

    /* renamed from: Z0 */
    public static final C5576h f15755Z0 = new C5576h().mo18325s(AbstractC5467h.f16003c).mo18340z0(Priority.LOW).mo18272H0(true);

    /* renamed from: C0 */
    @Nullable
    public C5414j<TranscodeType> f15756C0;

    /* renamed from: P0 */
    @Nullable
    public C5414j<TranscodeType> f15757P0;

    /* renamed from: V */
    public final Context f15758V;

    /* renamed from: V0 */
    @Nullable
    public Float f15759V0;

    /* renamed from: W */
    public final ComponentCallbacks2C5415k f15760W;

    /* renamed from: W0 */
    public boolean f15761W0;

    /* renamed from: X */
    public final Class<TranscodeType> f15762X;

    /* renamed from: X0 */
    public boolean f15763X0;

    /* renamed from: Y */
    public final ComponentCallbacks2C5403c f15764Y;

    /* renamed from: Y0 */
    public boolean f15765Y0;

    /* renamed from: Z */
    public final C5409e f15766Z;

    /* renamed from: a0 */
    @NonNull
    public AbstractC5416l<?, ? super TranscodeType> f15767a0;

    /* renamed from: b0 */
    @Nullable
    public Object f15768b0;

    /* renamed from: c0 */
    @Nullable
    public List<InterfaceC5575g<TranscodeType>> f15769c0;

    @SuppressLint({"CheckResult"})
    public C5414j(@NonNull ComponentCallbacks2C5403c componentCallbacks2C5403c, ComponentCallbacks2C5415k componentCallbacks2C5415k, Class<TranscodeType> cls, Context context) {
        this.f15761W0 = true;
        this.f15764Y = componentCallbacks2C5403c;
        this.f15760W = componentCallbacks2C5415k;
        this.f15762X = cls;
        this.f15758V = context;
        this.f15767a0 = componentCallbacks2C5415k.m17565D(cls);
        this.f15766Z = componentCallbacks2C5403c.m17379k();
        m17542h1(componentCallbacks2C5415k.m17563B());
        mo17535b(componentCallbacks2C5415k.m17564C());
    }

    @NonNull
    @CheckResult
    /* renamed from: G1 */
    public C5414j<TranscodeType> mo17524G1(@Nullable List<C5414j<TranscodeType>> list) {
        C5414j<TranscodeType> c5414jMo17523F1 = null;
        if (list == null || list.isEmpty()) {
            return mo17523F1(null);
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            C5414j<TranscodeType> c5414j = list.get(size);
            if (c5414j != null) {
                c5414jMo17523F1 = c5414jMo17523F1 == null ? c5414j : c5414j.mo17523F1(c5414jMo17523F1);
            }
        }
        return mo17523F1(c5414jMo17523F1);
    }

    @NonNull
    /* renamed from: j1 */
    public <Y extends InterfaceC41863p<TranscodeType>> Y m17544j1(@NonNull Y y11) {
        return (Y) m17546l1(y11, null, C3107e.m5057b());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15770a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f15771b;

        static {
            int[] iArr = new int[Priority.values().length];
            f15771b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15771b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15771b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15771b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f15770a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15770a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15770a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15770a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15770a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15770a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f15770a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f15770a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @NonNull
    /* renamed from: A1 */
    public InterfaceC41863p<TranscodeType> m17518A1() {
        return m17519B1(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    /* renamed from: B1 */
    public InterfaceC41863p<TranscodeType> m17519B1(int i11, int i12) {
        return m17544j1(C41860m.m169275c(this.f15760W, i11, i12));
    }

    @NonNull
    /* renamed from: C1 */
    public InterfaceFutureC5572d<TranscodeType> m17520C1() {
        return m17521D1(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    /* renamed from: D1 */
    public InterfaceFutureC5572d<TranscodeType> m17521D1(int i11, int i12) {
        C5574f c5574f = new C5574f(i11, i12);
        return (InterfaceFutureC5572d) m17546l1(c5574f, c5574f, C3107e.m5056a());
    }

    @NonNull
    @CheckResult
    /* renamed from: H1 */
    public C5414j<TranscodeType> mo17525H1(@Nullable C5414j<TranscodeType>... c5414jArr) {
        return (c5414jArr == null || c5414jArr.length == 0) ? mo17523F1(null) : mo17524G1(Arrays.asList(c5414jArr));
    }

    /* renamed from: V0 */
    public final InterfaceC5573e m17529V0(InterfaceC41863p<TranscodeType> interfaceC41863p, @Nullable InterfaceC5575g<TranscodeType> interfaceC5575g, AbstractC5569a<?> abstractC5569a, Executor executor) {
        return m17530W0(new Object(), interfaceC41863p, interfaceC5575g, null, this.f15767a0, abstractC5569a.m18289Q(), abstractC5569a.m18283N(), abstractC5569a.m18281M(), abstractC5569a, executor);
    }

    /* renamed from: W0 */
    public final InterfaceC5573e m17530W0(Object obj, InterfaceC41863p<TranscodeType> interfaceC41863p, @Nullable InterfaceC5575g<TranscodeType> interfaceC5575g, @Nullable RequestCoordinator requestCoordinator, AbstractC5416l<?, ? super TranscodeType> abstractC5416l, Priority priority, int i11, int i12, AbstractC5569a<?> abstractC5569a, Executor executor) {
        C5570b c5570b;
        RequestCoordinator requestCoordinator2;
        Object obj2;
        InterfaceC41863p<TranscodeType> interfaceC41863p2;
        InterfaceC5575g<TranscodeType> interfaceC5575g2;
        AbstractC5416l<?, ? super TranscodeType> abstractC5416l2;
        Priority priority2;
        int i13;
        int i14;
        AbstractC5569a<?> abstractC5569a2;
        Executor executor2;
        C5414j<TranscodeType> c5414j;
        if (this.f15757P0 != null) {
            c5570b = new C5570b(obj, requestCoordinator);
            requestCoordinator2 = c5570b;
            c5414j = this;
            obj2 = obj;
            interfaceC41863p2 = interfaceC41863p;
            interfaceC5575g2 = interfaceC5575g;
            abstractC5416l2 = abstractC5416l;
            priority2 = priority;
            i13 = i11;
            i14 = i12;
            abstractC5569a2 = abstractC5569a;
            executor2 = executor;
        } else {
            c5570b = null;
            requestCoordinator2 = requestCoordinator;
            obj2 = obj;
            interfaceC41863p2 = interfaceC41863p;
            interfaceC5575g2 = interfaceC5575g;
            abstractC5416l2 = abstractC5416l;
            priority2 = priority;
            i13 = i11;
            i14 = i12;
            abstractC5569a2 = abstractC5569a;
            executor2 = executor;
            c5414j = this;
        }
        InterfaceC5573e interfaceC5573eM17531X0 = c5414j.m17531X0(obj2, interfaceC41863p2, interfaceC5575g2, requestCoordinator2, abstractC5416l2, priority2, i13, i14, abstractC5569a2, executor2);
        if (c5570b == null) {
            return interfaceC5573eM17531X0;
        }
        int iM18283N = this.f15757P0.m18283N();
        int iM18281M = this.f15757P0.m18281M();
        if (C3116n.m5106w(i11, i12) && !this.f15757P0.m18314k0()) {
            iM18283N = abstractC5569a.m18283N();
            iM18281M = abstractC5569a.m18281M();
        }
        C5414j<TranscodeType> c5414j2 = this.f15757P0;
        C5570b c5570b2 = c5570b;
        c5570b2.m18345n(interfaceC5573eM17531X0, c5414j2.m17530W0(obj, interfaceC41863p, interfaceC5575g, c5570b2, c5414j2.f15767a0, c5414j2.m18289Q(), iM18283N, iM18281M, this.f15757P0, executor));
        return c5570b2;
    }

    /* renamed from: X0 */
    public final InterfaceC5573e m17531X0(Object obj, InterfaceC41863p<TranscodeType> interfaceC41863p, InterfaceC5575g<TranscodeType> interfaceC5575g, @Nullable RequestCoordinator requestCoordinator, AbstractC5416l<?, ? super TranscodeType> abstractC5416l, Priority priority, int i11, int i12, AbstractC5569a<?> abstractC5569a, Executor executor) {
        C5414j<TranscodeType> c5414j = this.f15756C0;
        if (c5414j == null) {
            if (this.f15759V0 == null) {
                return m17561z1(obj, interfaceC41863p, interfaceC5575g, abstractC5569a, requestCoordinator, abstractC5416l, priority, i11, i12, executor);
            }
            C5578j c5578j = new C5578j(obj, requestCoordinator);
            c5578j.m18382m(m17561z1(obj, interfaceC41863p, interfaceC5575g, abstractC5569a, c5578j, abstractC5416l, priority, i11, i12, executor), m17561z1(obj, interfaceC41863p, interfaceC5575g, abstractC5569a.mo17549o().mo18270G0(this.f15759V0.floatValue()), c5578j, abstractC5416l, m17541g1(priority), i11, i12, executor));
            return c5578j;
        }
        if (this.f15765Y0) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        AbstractC5416l<?, ? super TranscodeType> abstractC5416l2 = c5414j.f15761W0 ? abstractC5416l : c5414j.f15767a0;
        Priority priorityM18289Q = c5414j.m18304c0() ? this.f15756C0.m18289Q() : m17541g1(priority);
        int iM18283N = this.f15756C0.m18283N();
        int iM18281M = this.f15756C0.m18281M();
        if (C3116n.m5106w(i11, i12) && !this.f15756C0.m18314k0()) {
            iM18283N = abstractC5569a.m18283N();
            iM18281M = abstractC5569a.m18281M();
        }
        C5578j c5578j2 = new C5578j(obj, requestCoordinator);
        InterfaceC5573e interfaceC5573eM17561z1 = m17561z1(obj, interfaceC41863p, interfaceC5575g, abstractC5569a, c5578j2, abstractC5416l, priority, i11, i12, executor);
        this.f15765Y0 = true;
        C5414j<TranscodeType> c5414j2 = this.f15756C0;
        InterfaceC5573e interfaceC5573eM17530W0 = c5414j2.m17530W0(obj, interfaceC41863p, interfaceC5575g, c5578j2, abstractC5416l2, priorityM18289Q, iM18283N, iM18281M, c5414j2, executor);
        this.f15765Y0 = false;
        c5578j2.m18382m(interfaceC5573eM17561z1, interfaceC5573eM17530W0);
        return c5578j2;
    }

    @NonNull
    @CheckResult
    /* renamed from: d1 */
    public C5414j<TranscodeType> mo17538d1(Object obj) {
        return obj == null ? mo17537c1(null) : mo17537c1(m17533Z0().mo17508j(obj));
    }

    @NonNull
    @CheckResult
    /* renamed from: e1 */
    public C5414j<File> mo17539e1() {
        return new C5414j(File.class, this).mo17535b(f15755Z0);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    public boolean equals(Object obj) {
        if (obj instanceof C5414j) {
            C5414j c5414j = (C5414j) obj;
            if (super.equals(c5414j) && Objects.equals(this.f15762X, c5414j.f15762X) && this.f15767a0.equals(c5414j.f15767a0) && Objects.equals(this.f15768b0, c5414j.f15768b0) && Objects.equals(this.f15769c0, c5414j.f15769c0) && Objects.equals(this.f15756C0, c5414j.f15756C0) && Objects.equals(this.f15757P0, c5414j.f15757P0) && Objects.equals(this.f15759V0, c5414j.f15759V0) && this.f15761W0 == c5414j.f15761W0 && this.f15763X0 == c5414j.f15763X0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f1 */
    public ComponentCallbacks2C5415k m17540f1() {
        return this.f15760W;
    }

    @NonNull
    /* renamed from: g1 */
    public final Priority m17541g1(@NonNull Priority priority) {
        int i11 = a.f15771b[priority.ordinal()];
        if (i11 == 1) {
            return Priority.NORMAL;
        }
        if (i11 == 2) {
            return Priority.HIGH;
        }
        if (i11 == 3 || i11 == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + m18289Q());
    }

    /* renamed from: z1 */
    public final InterfaceC5573e m17561z1(Object obj, InterfaceC41863p<TranscodeType> interfaceC41863p, InterfaceC5575g<TranscodeType> interfaceC5575g, AbstractC5569a<?> abstractC5569a, RequestCoordinator requestCoordinator, AbstractC5416l<?, ? super TranscodeType> abstractC5416l, Priority priority, int i11, int i12, Executor executor) {
        Context context = this.f15758V;
        C5409e c5409e = this.f15766Z;
        return SingleRequest.m18232x(context, c5409e, obj, this.f15768b0, this.f15762X, abstractC5569a, i11, i12, priority, interfaceC41863p, interfaceC5575g, this.f15769c0, requestCoordinator, c5409e.m17481f(), abstractC5416l.m17602c(), executor);
    }

    @NonNull
    @CheckResult
    @Deprecated
    /* renamed from: E1 */
    public C5414j<TranscodeType> mo17522E1(float f11) {
        if (m18300Y()) {
            return clone().mo17522E1(f11);
        }
        if (f11 >= 0.0f && f11 <= 1.0f) {
            this.f15759V0 = Float.valueOf(f11);
            return m18264D0();
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    @NonNull
    @CheckResult
    /* renamed from: F1 */
    public C5414j<TranscodeType> mo17523F1(@Nullable C5414j<TranscodeType> c5414j) {
        if (m18300Y()) {
            return clone().mo17523F1(c5414j);
        }
        this.f15756C0 = c5414j;
        return m18264D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: I1 */
    public C5414j<TranscodeType> mo17526I1(@NonNull AbstractC5416l<?, ? super TranscodeType> abstractC5416l) {
        if (m18300Y()) {
            return clone().mo17526I1(abstractC5416l);
        }
        this.f15767a0 = (AbstractC5416l) C3114l.m5082d(abstractC5416l);
        this.f15761W0 = false;
        return m18264D0();
    }

    @NonNull
    @CheckResult
    /* renamed from: T0 */
    public C5414j<TranscodeType> mo17527T0(@Nullable InterfaceC5575g<TranscodeType> interfaceC5575g) {
        if (m18300Y()) {
            return clone().mo17527T0(interfaceC5575g);
        }
        if (interfaceC5575g != null) {
            if (this.f15769c0 == null) {
                this.f15769c0 = new ArrayList();
            }
            this.f15769c0.add(interfaceC5575g);
        }
        return m18264D0();
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @NonNull
    @CheckResult
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public C5414j<TranscodeType> mo17535b(@NonNull AbstractC5569a<?> abstractC5569a) {
        C3114l.m5082d(abstractC5569a);
        return (C5414j) super.mo17535b(abstractC5569a);
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    @CheckResult
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C5414j<TranscodeType> mo17549o() {
        C5414j<TranscodeType> c5414j = (C5414j) super.mo17549o();
        c5414j.f15767a0 = c5414j.f15767a0.clone();
        if (c5414j.f15769c0 != null) {
            c5414j.f15769c0 = new ArrayList(c5414j.f15769c0);
        }
        C5414j<TranscodeType> c5414j2 = c5414j.f15756C0;
        if (c5414j2 != null) {
            c5414j.f15756C0 = c5414j2.clone();
        }
        C5414j<TranscodeType> c5414j3 = c5414j.f15757P0;
        if (c5414j3 != null) {
            c5414j.f15757P0 = c5414j3.clone();
        }
        return c5414j;
    }

    /* renamed from: Z0 */
    public final C5414j<TranscodeType> m17533Z0() {
        return clone().mo17537c1(null).mo17523F1(null);
    }

    @CheckResult
    @Deprecated
    /* renamed from: a1 */
    public InterfaceFutureC5572d<File> m17534a1(int i11, int i12) {
        return mo17539e1().m17521D1(i11, i12);
    }

    @CheckResult
    @Deprecated
    /* renamed from: b1 */
    public <Y extends InterfaceC41863p<File>> Y m17536b1(@NonNull Y y11) {
        return (Y) mo17539e1().m17544j1(y11);
    }

    @NonNull
    /* renamed from: c1 */
    public C5414j<TranscodeType> mo17537c1(@Nullable C5414j<TranscodeType> c5414j) {
        if (m18300Y()) {
            return clone().mo17537c1(c5414j);
        }
        this.f15757P0 = c5414j;
        return m18264D0();
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: h1 */
    public final void m17542h1(List<InterfaceC5575g<Object>> list) {
        Iterator<InterfaceC5575g<Object>> it = list.iterator();
        while (it.hasNext()) {
            mo17527T0((InterfaceC5575g) it.next());
        }
    }

    @Override // com.bumptech.glide.request.AbstractC5569a
    public int hashCode() {
        return C3116n.m5102s(this.f15763X0, C3116n.m5102s(this.f15761W0, C3116n.m5100q(this.f15759V0, C3116n.m5100q(this.f15757P0, C3116n.m5100q(this.f15756C0, C3116n.m5100q(this.f15769c0, C3116n.m5100q(this.f15768b0, C3116n.m5100q(this.f15767a0, C3116n.m5100q(this.f15762X, super.hashCode())))))))));
    }

    @Deprecated
    /* renamed from: i1 */
    public InterfaceFutureC5572d<TranscodeType> m17543i1(int i11, int i12) {
        return m17521D1(i11, i12);
    }

    /* renamed from: k1 */
    public final <Y extends InterfaceC41863p<TranscodeType>> Y m17545k1(@NonNull Y y11, @Nullable InterfaceC5575g<TranscodeType> interfaceC5575g, AbstractC5569a<?> abstractC5569a, Executor executor) {
        C3114l.m5082d(y11);
        if (this.f15763X0) {
            InterfaceC5573e interfaceC5573eM17529V0 = m17529V0(y11, interfaceC5575g, abstractC5569a, executor);
            InterfaceC5573e interfaceC5573eMo17498e = y11.mo17498e();
            if (interfaceC5573eM17529V0.mo18237f(interfaceC5573eMo17498e) && !m17548n1(abstractC5569a, interfaceC5573eMo17498e)) {
                if (!((InterfaceC5573e) C3114l.m5082d(interfaceC5573eMo17498e)).isRunning()) {
                    interfaceC5573eMo17498e.mo18239h();
                }
                return y11;
            }
            this.f15760W.m17597y(y11);
            y11.mo17503n(interfaceC5573eM17529V0);
            this.f15760W.m17585X(y11, interfaceC5573eM17529V0);
            return y11;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    @NonNull
    /* renamed from: l1 */
    public <Y extends InterfaceC41863p<TranscodeType>> Y m17546l1(@NonNull Y y11, @Nullable InterfaceC5575g<TranscodeType> interfaceC5575g, Executor executor) {
        return (Y) m17545k1(y11, interfaceC5575g, this, executor);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    @NonNull
    /* renamed from: m1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC41865r<ImageView, TranscodeType> m17547m1(@NonNull ImageView imageView) {
        C5414j<TranscodeType> c5414jMo18318n0;
        C3116n.m5085b();
        C3114l.m5082d(imageView);
        if (!m18313j0() && m18311h0() && imageView.getScaleType() != null) {
            switch (a.f15770a[imageView.getScaleType().ordinal()]) {
                case 1:
                    c5414jMo18318n0 = mo17549o().mo18318n0();
                    break;
                case 2:
                    c5414jMo18318n0 = mo17549o().mo18319o0();
                    break;
                case 3:
                case 4:
                case 5:
                    c5414jMo18318n0 = mo17549o().mo18322q0();
                    break;
                case 6:
                    c5414jMo18318n0 = mo17549o().mo18319o0();
                    break;
            }
        } else {
            c5414jMo18318n0 = this;
        }
        return (AbstractC41865r) m17545k1(this.f15766Z.m17476a(imageView, this.f15762X), null, c5414jMo18318n0, C3107e.m5057b());
    }

    /* renamed from: n1 */
    public final boolean m17548n1(AbstractC5569a<?> abstractC5569a, InterfaceC5573e interfaceC5573e) {
        if (!abstractC5569a.m18303b0() && interfaceC5573e.isComplete()) {
            return true;
        }
        return false;
    }

    @NonNull
    @CheckResult
    /* renamed from: o1 */
    public C5414j<TranscodeType> mo17550o1(@Nullable InterfaceC5575g<TranscodeType> interfaceC5575g) {
        if (m18300Y()) {
            return clone().mo17550o1(interfaceC5575g);
        }
        this.f15769c0 = null;
        return mo17527T0(interfaceC5575g);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: p1, reason: merged with bridge method [inline-methods] */
    public C5414j<TranscodeType> mo17511m(@Nullable Bitmap bitmap) {
        return m17560y1(bitmap).mo17535b(C5576h.m18358Y0(AbstractC5467h.f16002b));
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: q1, reason: merged with bridge method [inline-methods] */
    public C5414j<TranscodeType> mo17507d(@Nullable Drawable drawable) {
        return m17560y1(drawable).mo17535b(C5576h.m18358Y0(AbstractC5467h.f16002b));
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: r1, reason: merged with bridge method [inline-methods] */
    public C5414j<TranscodeType> mo17509k(@Nullable Uri uri) {
        return m17560y1(uri);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: s1, reason: merged with bridge method [inline-methods] */
    public C5414j<TranscodeType> mo17506c(@Nullable File file) {
        return m17560y1(file);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: t1, reason: merged with bridge method [inline-methods] */
    public C5414j<TranscodeType> mo17512p(@Nullable @DrawableRes @RawRes Integer num) {
        return m17560y1(num).mo17535b(C5576h.m18375p1(C2863a.m3183c(this.f15758V)));
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: u1, reason: merged with bridge method [inline-methods] */
    public C5414j<TranscodeType> mo17508j(@Nullable Object obj) {
        return m17560y1(obj);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: v1, reason: merged with bridge method [inline-methods] */
    public C5414j<TranscodeType> load(@Nullable String str) {
        return m17560y1(str);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @CheckResult
    @Deprecated
    /* renamed from: w1, reason: merged with bridge method [inline-methods] */
    public C5414j<TranscodeType> mo17505a(@Nullable URL url) {
        return m17560y1(url);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: x1, reason: merged with bridge method [inline-methods] */
    public C5414j<TranscodeType> mo17510l(@Nullable byte[] bArr) {
        C5414j<TranscodeType> c5414jM17560y1 = m17560y1(bArr);
        if (!c5414jM17560y1.m18301Z()) {
            c5414jM17560y1 = c5414jM17560y1.mo17535b(C5576h.m18358Y0(AbstractC5467h.f16002b));
        }
        if (!c5414jM17560y1.m18310g0()) {
            return c5414jM17560y1.mo17535b(C5576h.m18377r1(true));
        }
        return c5414jM17560y1;
    }

    @NonNull
    /* renamed from: y1 */
    public final C5414j<TranscodeType> m17560y1(@Nullable Object obj) {
        if (m18300Y()) {
            return clone().m17560y1(obj);
        }
        this.f15768b0 = obj;
        this.f15763X0 = true;
        return m18264D0();
    }

    @SuppressLint({"CheckResult"})
    public C5414j(Class<TranscodeType> cls, C5414j<?> c5414j) {
        this(c5414j.f15764Y, c5414j.f15760W, cls, c5414j.f15758V);
        this.f15768b0 = c5414j.f15768b0;
        this.f15763X0 = c5414j.f15763X0;
        mo17535b(c5414j);
    }
}
