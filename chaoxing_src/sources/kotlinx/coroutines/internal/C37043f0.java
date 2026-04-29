package kotlinx.coroutines.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.C35487h2;
import kotlin.collections.AbstractC35366c1;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nOnDemandAllocatingPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnDemandAllocatingPool.kt\nkotlinx/coroutines/internal/OnDemandAllocatingPool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 OnDemandAllocatingPool.kt\nkotlinx/coroutines/internal/OnDemandAllocatingPoolKt\n*L\n1#1,107:1\n41#1:108\n41#1:109\n35#1,7:110\n41#1:127\n1549#2:117\n1620#2,2:118\n1622#2:122\n1549#2:123\n1620#2,3:124\n101#3,2:120\n*S KotlinDebug\n*F\n+ 1 OnDemandAllocatingPool.kt\nkotlinx/coroutines/internal/OnDemandAllocatingPool\n*L\n35#1:108\n54#1:109\n76#1:110,7\n92#1:127\n77#1:117\n77#1:118,2\n77#1:122\n91#1:123\n91#1:124,3\n79#1:120,2\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37043f0<T> {

    /* renamed from: d */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137198d = AtomicIntegerFieldUpdater.newUpdater(C37043f0.class, "controlState");

    /* renamed from: a */
    public final int f137199a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<Integer, T> f137200b;

    /* renamed from: c */
    @NotNull
    public final AtomicReferenceArray f137201c;

    @InterfaceC38939x
    private volatile int controlState;

    /* renamed from: a */
    public final boolean m152468a() {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137198d;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((Integer.MIN_VALUE & i11) != 0) {
                return false;
            }
            if (i11 >= this.f137199a) {
                return true;
            }
        } while (!f137198d.compareAndSet(this, i11, i11 + 1));
        this.f137201c.set(i11, this.f137200b.invoke(Integer.valueOf(i11)));
        return true;
    }

    @NotNull
    /* renamed from: b */
    public final List<T> m152469b() {
        int i11;
        Object andSet;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137198d;
        while (true) {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & Integer.MIN_VALUE) != 0) {
                i11 = 0;
                break;
            }
            if (f137198d.compareAndSet(this, i11, Integer.MIN_VALUE | i11)) {
                break;
            }
        }
        C41568l c41568lM168316W1 = C41577u.m168316W1(0, i11);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(c41568lM168316W1, 10));
        Iterator<Integer> it = c41568lM168316W1.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC35366c1) it).nextInt();
            do {
                andSet = this.f137201c.getAndSet(iNextInt, null);
            } while (andSet == null);
            arrayList.add(andSet);
        }
        return arrayList;
    }

    /* renamed from: c */
    public final boolean m152470c(int i11) {
        return (i11 & Integer.MIN_VALUE) != 0;
    }

    @NotNull
    /* renamed from: e */
    public final String m152472e() {
        int i11 = f137198d.get(this);
        C41568l c41568lM168316W1 = C41577u.m168316W1(0, Integer.MAX_VALUE & i11);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(c41568lM168316W1, 10));
        Iterator<Integer> it = c41568lM168316W1.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f137201c.get(((AbstractC35366c1) it).nextInt()));
        }
        return arrayList.toString() + ((i11 & Integer.MIN_VALUE) != 0 ? "[closed]" : "");
    }

    /* renamed from: f */
    public final int m152473f() {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137198d;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & Integer.MIN_VALUE) != 0) {
                return 0;
            }
        } while (!f137198d.compareAndSet(this, i11, Integer.MIN_VALUE | i11));
        return i11;
    }

    @NotNull
    public String toString() {
        return "OnDemandAllocatingPool(" + m152472e() + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C37043f0(int i11, @NotNull InterfaceC39210l<? super Integer, ? extends T> interfaceC39210l) {
        this.f137199a = i11;
        this.f137200b = interfaceC39210l;
        this.f137201c = new AtomicReferenceArray(i11);
    }

    /* renamed from: d */
    public final void m152471d(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, InterfaceC39210l<? super Integer, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(Integer.valueOf(atomicIntegerFieldUpdater.get(obj)));
        }
    }
}
