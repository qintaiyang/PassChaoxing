package kotlinx.coroutines.internal;

import androidx.concurrent.futures.C0995a;
import e50.C32727a;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nConcurrentLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 2 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n*L\n1#1,269:1\n46#1,8:284\n107#2,7:270\n107#2,7:277\n*S KotlinDebug\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n*L\n74#1:284,8\n27#1:270,7\n85#1:277,7\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37042f {

    /* renamed from: a */
    public static final int f137196a = 16;

    /* renamed from: b */
    @NotNull
    public static final C37063p0 f137197b = new C37063p0("CLOSED");

    @NotNull
    /* renamed from: g */
    public static final <S extends AbstractC37057m0<S>> Object m152463g(@NotNull S s11, long j11, @NotNull InterfaceC39214p<? super Long, ? super S, ? extends S> interfaceC39214p) {
        while (true) {
            if (s11.f137211c >= j11 && !s11.mo152482h()) {
                return C37059n0.m152515b(s11);
            }
            Object objM152480f = s11.m152480f();
            if (objM152480f == f137197b) {
                return C37059n0.m152515b(f137197b);
            }
            S sInvoke = (S) ((AbstractC37044g) objM152480f);
            if (sInvoke == null) {
                sInvoke = interfaceC39214p.invoke(Long.valueOf(s11.f137211c + 1), s11);
                if (s11.m152487m(sInvoke)) {
                    if (s11.mo152482h()) {
                        s11.m152486l();
                    }
                }
            }
            s11 = sInvoke;
        }
    }

    /* renamed from: b */
    public static final boolean m152458b(Object obj, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, int i11, InterfaceC39210l<? super Integer, Boolean> interfaceC39210l) {
        int i12;
        do {
            i12 = atomicIntegerFieldUpdater.get(obj);
            if (!interfaceC39210l.invoke(Integer.valueOf(i12)).booleanValue()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(obj, i12, i12 + i11));
        return true;
    }

    /* renamed from: c */
    public static final boolean m152459c(Object obj, AtomicIntegerArray atomicIntegerArray, int i11, int i12, InterfaceC39210l<? super Integer, Boolean> interfaceC39210l) {
        int i13;
        do {
            i13 = atomicIntegerArray.get(i11);
            if (!interfaceC39210l.invoke(Integer.valueOf(i13)).booleanValue()) {
                return false;
            }
        } while (!atomicIntegerArray.compareAndSet(i11, i13, i13 + i12));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlinx.coroutines.internal.g] */
    @NotNull
    /* renamed from: d */
    public static final <N extends AbstractC37044g<N>> N m152460d(@NotNull N n11) {
        while (true) {
            Object objM152480f = n11.m152480f();
            if (objM152480f == f137197b) {
                return n11;
            }
            ?? r02 = (AbstractC37044g) objM152480f;
            if (r02 == 0) {
                if (n11.m152484j()) {
                    return n11;
                }
            } else {
                n11 = r02;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: e */
    public static final Object m152461e(@Nullable Object obj, @NotNull AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, long j11, @NotNull Object obj2, @NotNull InterfaceC39214p<? super Long, Object, Object> interfaceC39214p) {
        while (true) {
            Object objM152463g = m152463g(obj2, j11, interfaceC39214p);
            if (!C37059n0.m152521h(objM152463g)) {
                AbstractC37057m0 abstractC37057m0M152519f = C37059n0.m152519f(objM152463g);
                while (true) {
                    AbstractC37057m0 abstractC37057m0 = (AbstractC37057m0) atomicReferenceFieldUpdater.get(obj);
                    if (abstractC37057m0.f137211c >= abstractC37057m0M152519f.f137211c) {
                        return objM152463g;
                    }
                    if (!abstractC37057m0M152519f.m152505s()) {
                        break;
                    }
                    if (C0995a.m1537a(atomicReferenceFieldUpdater, obj, abstractC37057m0, abstractC37057m0M152519f)) {
                        if (abstractC37057m0.m152503o()) {
                            abstractC37057m0.m152486l();
                        }
                        return objM152463g;
                    }
                    if (abstractC37057m0M152519f.m152503o()) {
                        abstractC37057m0M152519f.m152486l();
                    }
                }
            } else {
                return objM152463g;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: f */
    public static final Object m152462f(@Nullable Object obj, @NotNull AtomicReferenceArray atomicReferenceArray, int i11, long j11, @NotNull Object obj2, @NotNull InterfaceC39214p<? super Long, Object, Object> interfaceC39214p) {
        while (true) {
            Object objM152463g = m152463g(obj2, j11, interfaceC39214p);
            if (!C37059n0.m152521h(objM152463g)) {
                AbstractC37057m0 abstractC37057m0M152519f = C37059n0.m152519f(objM152463g);
                while (true) {
                    AbstractC37057m0 abstractC37057m0 = (AbstractC37057m0) atomicReferenceArray.get(i11);
                    if (abstractC37057m0.f137211c >= abstractC37057m0M152519f.f137211c) {
                        return objM152463g;
                    }
                    if (!abstractC37057m0M152519f.m152505s()) {
                        break;
                    }
                    if (C32727a.m133099a(atomicReferenceArray, i11, abstractC37057m0, abstractC37057m0M152519f)) {
                        if (abstractC37057m0.m152503o()) {
                            abstractC37057m0.m152486l();
                        }
                        return objM152463g;
                    }
                    if (abstractC37057m0M152519f.m152503o()) {
                        abstractC37057m0M152519f.m152486l();
                    }
                }
            } else {
                return objM152463g;
            }
        }
    }

    /* renamed from: h */
    public static final void m152464h(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    /* renamed from: i */
    public static final void m152465i(AtomicReferenceArray atomicReferenceArray, int i11, InterfaceC39210l<Object, C35487h2> interfaceC39210l) {
        while (true) {
            interfaceC39210l.invoke(atomicReferenceArray.get(i11));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static final boolean m152466j(@Nullable Object obj, @NotNull AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, @NotNull Object obj2) {
        while (true) {
            AbstractC37057m0 abstractC37057m0 = (AbstractC37057m0) atomicReferenceFieldUpdater.get(obj);
            if (abstractC37057m0.f137211c >= obj2.f137211c) {
                return true;
            }
            if (!obj2.m152505s()) {
                return false;
            }
            if (C0995a.m1537a(atomicReferenceFieldUpdater, obj, abstractC37057m0, obj2)) {
                if (abstractC37057m0.m152503o()) {
                    abstractC37057m0.m152486l();
                }
                return true;
            }
            if (obj2.m152503o()) {
                obj2.m152486l();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public static final boolean m152467k(@Nullable Object obj, @NotNull AtomicReferenceArray atomicReferenceArray, int i11, @NotNull Object obj2) {
        while (true) {
            AbstractC37057m0 abstractC37057m0 = (AbstractC37057m0) atomicReferenceArray.get(i11);
            if (abstractC37057m0.f137211c >= obj2.f137211c) {
                return true;
            }
            if (!obj2.m152505s()) {
                return false;
            }
            if (C32727a.m133099a(atomicReferenceArray, i11, abstractC37057m0, obj2)) {
                if (abstractC37057m0.m152503o()) {
                    abstractC37057m0.m152486l();
                }
                return true;
            }
            if (obj2.m152503o()) {
                obj2.m152486l();
            }
        }
    }
}
