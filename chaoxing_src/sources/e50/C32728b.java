package e50;

import androidx.camera.view.C0959k;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e50.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32728b {
    @InterfaceC35332b1(version = "2.1")
    @InterfaceC36762y0
    /* renamed from: a */
    public static final int m133100a(@NotNull AtomicInteger atomicInteger, int i11, int i12) {
        C35645f0.m144276p(atomicInteger, "<this>");
        do {
            int i13 = atomicInteger.get();
            if (i11 != i13) {
                return i13;
            }
        } while (!atomicInteger.compareAndSet(i11, i12));
        return i11;
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC36762y0
    /* renamed from: b */
    public static final int m133101b(@NotNull AtomicIntegerArray atomicIntegerArray, int i11, int i12, int i13) {
        C35645f0.m144276p(atomicIntegerArray, "<this>");
        do {
            int i14 = atomicIntegerArray.get(i11);
            if (i12 != i14) {
                return i14;
            }
        } while (!atomicIntegerArray.compareAndSet(i11, i12, i13));
        return i12;
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC36762y0
    /* renamed from: c */
    public static final long m133102c(@NotNull AtomicLong atomicLong, long j11, long j12) {
        C35645f0.m144276p(atomicLong, "<this>");
        do {
            long j13 = atomicLong.get();
            if (j11 != j13) {
                return j13;
            }
        } while (!atomicLong.compareAndSet(j11, j12));
        return j11;
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC36762y0
    /* renamed from: d */
    public static final long m133103d(@NotNull AtomicLongArray atomicLongArray, int i11, long j11, long j12) {
        C35645f0.m144276p(atomicLongArray, "<this>");
        do {
            long j13 = atomicLongArray.get(i11);
            if (j11 != j13) {
                return j13;
            }
        } while (!atomicLongArray.compareAndSet(i11, j11, j12));
        return j11;
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC36762y0
    /* renamed from: e */
    public static final <T> T m133104e(@NotNull AtomicReference<T> atomicReference, T t11, T t12) {
        C35645f0.m144276p(atomicReference, "<this>");
        do {
            T t13 = atomicReference.get();
            if (t11 != t13) {
                return t13;
            }
        } while (!C0959k.m1530a(atomicReference, t11, t12));
        return t11;
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC36762y0
    /* renamed from: f */
    public static final <T> T m133105f(@NotNull AtomicReferenceArray<T> atomicReferenceArray, int i11, T t11, T t12) {
        C35645f0.m144276p(atomicReferenceArray, "<this>");
        do {
            T t13 = atomicReferenceArray.get(i11);
            if (t11 != t13) {
                return t13;
            }
        } while (!C32727a.m133099a(atomicReferenceArray, i11, t11, t12));
        return t11;
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC36762y0
    /* renamed from: g */
    public static final boolean m133106g(@NotNull AtomicBoolean atomicBoolean, boolean z11, boolean z12) {
        C35645f0.m144276p(atomicBoolean, "<this>");
        do {
            boolean z13 = atomicBoolean.get();
            if (z11 != z13) {
                return z13;
            }
        } while (!atomicBoolean.compareAndSet(z11, z12));
        return z11;
    }
}
