package kotlinx.coroutines.internal;

import androidx.concurrent.futures.C0995a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.C37125r0;
import kotlinx.coroutines.InterfaceC37239y1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38939x;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,367:1\n73#1,3:369\n1#2:368\n*S KotlinDebug\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode\n*L\n134#1:369,3\n*E\n"})
@InterfaceC37239y1
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class LockFreeLinkedListNode {

    /* renamed from: a */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137166a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");

    /* renamed from: b */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137167b = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");

    /* renamed from: c */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137168c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");

    @InterfaceC38939x
    @Nullable
    private volatile Object _next = this;

    @InterfaceC38939x
    @Nullable
    private volatile Object _prev = this;

    @InterfaceC38939x
    @Nullable
    private volatile Object _removedRef;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC36762y0
    /* renamed from: kotlinx.coroutines.internal.LockFreeLinkedListNode$a */
    public static abstract class AbstractC37027a extends AbstractC37033b<LockFreeLinkedListNode> {

        /* renamed from: b */
        @InterfaceC38922g
        @NotNull
        public final LockFreeLinkedListNode f137169b;

        /* renamed from: c */
        @InterfaceC38922g
        @Nullable
        public LockFreeLinkedListNode f137170c;

        @Override // kotlinx.coroutines.internal.AbstractC37033b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo152424c(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode, @Nullable Object obj) {
            boolean z11 = obj == null;
            LockFreeLinkedListNode lockFreeLinkedListNode2 = z11 ? this.f137169b : this.f137170c;
            if (lockFreeLinkedListNode2 != null && C0995a.m1537a(LockFreeLinkedListNode.f137166a, lockFreeLinkedListNode, this, lockFreeLinkedListNode2) && z11) {
                LockFreeLinkedListNode lockFreeLinkedListNode3 = this.f137169b;
                LockFreeLinkedListNode lockFreeLinkedListNode4 = this.f137170c;
                C35645f0.m144273m(lockFreeLinkedListNode4);
                lockFreeLinkedListNode3.m152412n(lockFreeLinkedListNode4);
            }
        }

        public AbstractC37027a(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode) {
            this.f137169b = lockFreeLinkedListNode;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1\n*L\n1#1,367:1\n*E\n"})
    /* renamed from: kotlinx.coroutines.internal.LockFreeLinkedListNode$b */
    public static final class C37028b extends AbstractC37027a {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC39199a<Boolean> f137171d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C37028b(LockFreeLinkedListNode lockFreeLinkedListNode, InterfaceC39199a<Boolean> interfaceC39199a) {
            super(lockFreeLinkedListNode);
            this.f137171d = interfaceC39199a;
        }

        @Override // kotlinx.coroutines.internal.AbstractC37033b
        @Nullable
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Object mo151076e(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.f137171d.invoke().booleanValue()) {
                return null;
            }
            return C37076w.m152588a();
        }
    }

    @NotNull
    /* renamed from: q */
    public final LockFreeLinkedListNode m152415q() {
        LockFreeLinkedListNode lockFreeLinkedListNodeM152410l = m152410l(null);
        return lockFreeLinkedListNodeM152410l == null ? m152411m((LockFreeLinkedListNode) f137167b.get(this)) : lockFreeLinkedListNodeM152410l;
    }

    /* renamed from: h */
    public final boolean m152407h(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode, @NotNull InterfaceC39199a<Boolean> interfaceC39199a) {
        int iM152422y;
        C37028b c37028b = new C37028b(lockFreeLinkedListNode, interfaceC39199a);
        do {
            iM152422y = m152415q().m152422y(lockFreeLinkedListNode, this, c37028b);
            if (iM152422y == 1) {
                return true;
            }
        } while (iM152422y != 2);
        return false;
    }

    @InterfaceC36762y0
    /* renamed from: i */
    public final boolean m152408i(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode, @NotNull LockFreeLinkedListNode lockFreeLinkedListNode2) {
        f137167b.lazySet(lockFreeLinkedListNode, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137166a;
        atomicReferenceFieldUpdater.lazySet(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        if (!C0995a.m1537a(atomicReferenceFieldUpdater, this, lockFreeLinkedListNode2, lockFreeLinkedListNode)) {
            return false;
        }
        lockFreeLinkedListNode.m152412n(lockFreeLinkedListNode2);
        return true;
    }

    /* renamed from: k */
    public final boolean m152409k(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode) {
        f137167b.lazySet(lockFreeLinkedListNode, this);
        f137166a.lazySet(lockFreeLinkedListNode, this);
        while (m152413o() == this) {
            if (C0995a.m1537a(f137166a, this, this, lockFreeLinkedListNode)) {
                lockFreeLinkedListNode.m152412n(this);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        if (androidx.concurrent.futures.C0995a.m1537a(r4, r3, r2, ((kotlinx.coroutines.internal.C37051j0) r5).f137207a) != false) goto L25;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LockFreeLinkedListNode m152410l(AbstractC37047h0 abstractC37047h0) {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        loop0: while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNode2 = (LockFreeLinkedListNode) f137167b.get(this);
            lockFreeLinkedListNode = lockFreeLinkedListNode2;
            while (true) {
                LockFreeLinkedListNode lockFreeLinkedListNode3 = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137166a;
                    Object obj = atomicReferenceFieldUpdater.get(lockFreeLinkedListNode);
                    if (obj == this) {
                        if (lockFreeLinkedListNode2 == lockFreeLinkedListNode || C0995a.m1537a(f137167b, this, lockFreeLinkedListNode2, lockFreeLinkedListNode)) {
                            break;
                        }
                    } else {
                        if (mo152416r()) {
                            return null;
                        }
                        if (obj == abstractC37047h0) {
                            break loop0;
                        }
                        if (obj instanceof AbstractC37047h0) {
                            ((AbstractC37047h0) obj).mo152438b(lockFreeLinkedListNode);
                            break;
                        }
                        if (!(obj instanceof C37051j0)) {
                            C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                            lockFreeLinkedListNode3 = lockFreeLinkedListNode;
                            lockFreeLinkedListNode = (LockFreeLinkedListNode) obj;
                        } else {
                            if (lockFreeLinkedListNode3 != null) {
                                break;
                            }
                            lockFreeLinkedListNode = (LockFreeLinkedListNode) f137167b.get(lockFreeLinkedListNode);
                        }
                    }
                }
                lockFreeLinkedListNode = lockFreeLinkedListNode3;
            }
        }
        return lockFreeLinkedListNode;
    }

    /* renamed from: n */
    public final void m152412n(LockFreeLinkedListNode lockFreeLinkedListNode) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137167b;
        do {
            lockFreeLinkedListNode2 = (LockFreeLinkedListNode) atomicReferenceFieldUpdater.get(lockFreeLinkedListNode);
            if (m152413o() != lockFreeLinkedListNode) {
                return;
            }
        } while (!C0995a.m1537a(f137167b, lockFreeLinkedListNode, lockFreeLinkedListNode2, this));
        if (mo152416r()) {
            lockFreeLinkedListNode.m152410l(null);
        }
    }

    @NotNull
    /* renamed from: o */
    public final Object m152413o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137166a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof AbstractC37047h0)) {
                return obj;
            }
            ((AbstractC37047h0) obj).mo152438b(this);
        }
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: t */
    public final AbstractC37027a m152417t(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode, @NotNull InterfaceC39199a<Boolean> interfaceC39199a) {
        return new C37028b(lockFreeLinkedListNode, interfaceC39199a);
    }

    @NotNull
    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.LockFreeLinkedListNode.toString.1
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.InterfaceC36575o
            @Nullable
            public Object get() {
                return C37125r0.m152748a(this.receiver);
            }
        } + '@' + C37125r0.m152749b(this);
    }

    /* renamed from: x */
    public final C37051j0 m152421x() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137168c;
        C37051j0 c37051j0 = (C37051j0) atomicReferenceFieldUpdater.get(this);
        if (c37051j0 != null) {
            return c37051j0;
        }
        C37051j0 c37051j02 = new C37051j0(this);
        atomicReferenceFieldUpdater.lazySet(this, c37051j02);
        return c37051j02;
    }

    @InterfaceC36762y0
    /* renamed from: y */
    public final int m152422y(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode, @NotNull LockFreeLinkedListNode lockFreeLinkedListNode2, @NotNull AbstractC37027a abstractC37027a) {
        f137167b.lazySet(lockFreeLinkedListNode, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137166a;
        atomicReferenceFieldUpdater.lazySet(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        abstractC37027a.f137170c = lockFreeLinkedListNode2;
        if (C0995a.m1537a(atomicReferenceFieldUpdater, this, lockFreeLinkedListNode2, abstractC37027a)) {
            return abstractC37027a.mo152438b(this) == null ? 1 : 2;
        }
        return 0;
    }

    /* renamed from: s */
    private final void m152405s(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    /* renamed from: g */
    public final void m152406g(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (!m152415q().m152408i(lockFreeLinkedListNode, this)) {
        }
    }

    /* renamed from: m */
    public final LockFreeLinkedListNode m152411m(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.mo152416r()) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) f137167b.get(lockFreeLinkedListNode);
        }
        return lockFreeLinkedListNode;
    }

    @NotNull
    /* renamed from: p */
    public final LockFreeLinkedListNode m152414p() {
        return C37076w.m152593f(m152413o());
    }

    /* renamed from: r */
    public boolean mo152416r() {
        return m152413o() instanceof C37051j0;
    }

    @Nullable
    /* renamed from: u */
    public LockFreeLinkedListNode mo152418u() {
        C37051j0 c37051j0;
        Object objM152413o = m152413o();
        if (objM152413o instanceof C37051j0) {
            c37051j0 = (C37051j0) objM152413o;
        } else {
            c37051j0 = null;
        }
        if (c37051j0 == null) {
            return null;
        }
        return c37051j0.f137207a;
    }

    /* renamed from: v */
    public boolean mo152419v() {
        if (m152420w() == null) {
            return true;
        }
        return false;
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: w */
    public final LockFreeLinkedListNode m152420w() {
        Object objM152413o;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        do {
            objM152413o = m152413o();
            if (objM152413o instanceof C37051j0) {
                return ((C37051j0) objM152413o).f137207a;
            }
            if (objM152413o == this) {
                return (LockFreeLinkedListNode) objM152413o;
            }
            C35645f0.m144274n(objM152413o, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            lockFreeLinkedListNode = (LockFreeLinkedListNode) objM152413o;
        } while (!C0995a.m1537a(f137166a, this, objM152413o, lockFreeLinkedListNode.m152421x()));
        lockFreeLinkedListNode.m152410l(null);
        return null;
    }

    /* renamed from: z */
    public final void m152423z(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode, @NotNull LockFreeLinkedListNode lockFreeLinkedListNode2) {
    }
}
