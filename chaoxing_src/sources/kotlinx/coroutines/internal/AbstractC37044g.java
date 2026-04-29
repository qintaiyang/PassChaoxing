package kotlinx.coroutines.internal;

import androidx.concurrent.futures.C0995a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.internal.AbstractC37044g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nConcurrentLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,269:1\n107#1,7:270\n1#2:277\n*S KotlinDebug\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n*L\n115#1:270,7\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37044g<N extends AbstractC37044g<N>> {

    /* renamed from: a */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137202a = AtomicReferenceFieldUpdater.newUpdater(AbstractC37044g.class, Object.class, "_next");

    /* renamed from: b */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137203b = AtomicReferenceFieldUpdater.newUpdater(AbstractC37044g.class, Object.class, "_prev");

    @InterfaceC38939x
    @Nullable
    private volatile Object _next;

    @InterfaceC38939x
    @Nullable
    private volatile Object _prev;

    /* renamed from: h */
    public abstract boolean mo152482h();

    /* renamed from: b */
    public final void m152476b() {
        f137203b.lazySet(this, null);
    }

    /* renamed from: f */
    public final Object m152480f() {
        return f137202a.get(this);
    }

    @Nullable
    /* renamed from: g */
    public final N m152481g() {
        return (N) f137203b.get(this);
    }

    /* renamed from: j */
    public final boolean m152484j() {
        return C0995a.m1537a(f137202a, this, null, C37042f.f137197b);
    }

    /* renamed from: m */
    public final boolean m152487m(@NotNull N n11) {
        return C0995a.m1537a(f137202a, this, null, n11);
    }

    public AbstractC37044g(@Nullable N n11) {
        this._prev = n11;
    }

    /* renamed from: n */
    private final void m152475n(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, ? extends Object> interfaceC39210l, Object obj) {
        Object obj2;
        do {
            obj2 = atomicReferenceFieldUpdater.get(obj);
        } while (!C0995a.m1537a(atomicReferenceFieldUpdater, obj, obj2, interfaceC39210l.invoke(obj2)));
    }

    /* renamed from: c */
    public final N m152477c() {
        N n11 = (N) m152481g();
        while (n11 != null && n11.mo152482h()) {
            n11 = (N) f137203b.get(n11);
        }
        return n11;
    }

    /* renamed from: d */
    public final N m152478d() {
        AbstractC37044g abstractC37044gM152479e;
        N n11 = (N) m152479e();
        C35645f0.m144273m(n11);
        while (n11.mo152482h() && (abstractC37044gM152479e = n11.m152479e()) != null) {
            n11 = (N) abstractC37044gM152479e;
        }
        return n11;
    }

    @Nullable
    /* renamed from: e */
    public final N m152479e() {
        Object objM152480f = m152480f();
        if (objM152480f == C37042f.f137197b) {
            return null;
        }
        return (N) objM152480f;
    }

    /* renamed from: i */
    public final boolean m152483i() {
        if (m152479e() == null) {
            return true;
        }
        return false;
    }

    @Nullable
    /* renamed from: k */
    public final N m152485k(@NotNull InterfaceC39199a interfaceC39199a) {
        Object objM152480f = m152480f();
        if (objM152480f != C37042f.f137197b) {
            return (N) objM152480f;
        }
        interfaceC39199a.invoke();
        throw new KotlinNothingValueException();
    }

    /* renamed from: l */
    public final void m152486l() {
        Object obj;
        AbstractC37044g abstractC37044g;
        if (m152483i()) {
            return;
        }
        while (true) {
            AbstractC37044g abstractC37044gM152477c = m152477c();
            AbstractC37044g abstractC37044gM152478d = m152478d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137203b;
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC37044gM152478d);
                if (((AbstractC37044g) obj) == null) {
                    abstractC37044g = null;
                } else {
                    abstractC37044g = abstractC37044gM152477c;
                }
            } while (!C0995a.m1537a(atomicReferenceFieldUpdater, abstractC37044gM152478d, obj, abstractC37044g));
            if (abstractC37044gM152477c != null) {
                f137202a.set(abstractC37044gM152477c, abstractC37044gM152478d);
            }
            if (!abstractC37044gM152478d.mo152482h() || abstractC37044gM152478d.m152483i()) {
                if (abstractC37044gM152477c == null || !abstractC37044gM152477c.mo152482h()) {
                    return;
                }
            }
        }
    }
}
