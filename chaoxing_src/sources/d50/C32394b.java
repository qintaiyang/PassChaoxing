package d50;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d50.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C32394b {
    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: a */
    public static final /* synthetic */ <T> AtomicReferenceArray<T> m131975a(int i11, InterfaceC39210l<? super Integer, ? extends T> init) {
        C35645f0.m144276p(init, "init");
        C35645f0.m144285y(0, ExifInterface.GPS_DIRECTION_TRUE);
        Object[] objArr = new Object[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = init.invoke(Integer.valueOf(i12));
        }
        return new AtomicReferenceArray<>(objArr);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    @NotNull
    /* renamed from: b */
    public static final AtomicIntegerArray m131976b(int i11, @NotNull InterfaceC39210l<? super Integer, Integer> init) {
        C35645f0.m144276p(init, "init");
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = init.invoke(Integer.valueOf(i12)).intValue();
        }
        return new AtomicIntegerArray(iArr);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    @NotNull
    /* renamed from: c */
    public static final AtomicLongArray m131977c(int i11, @NotNull InterfaceC39210l<? super Integer, Long> init) {
        C35645f0.m144276p(init, "init");
        long[] jArr = new long[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            jArr[i12] = init.invoke(Integer.valueOf(i12)).longValue();
        }
        return new AtomicLongArray(jArr);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: d */
    public static final int m131978d(@NotNull AtomicIntegerArray atomicIntegerArray, int i11) {
        C35645f0.m144276p(atomicIntegerArray, "<this>");
        return atomicIntegerArray.addAndGet(i11, -1);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: e */
    public static final long m131979e(@NotNull AtomicLongArray atomicLongArray, int i11) {
        C35645f0.m144276p(atomicLongArray, "<this>");
        return atomicLongArray.addAndGet(i11, -1L);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: f */
    public static final int m131980f(@NotNull AtomicIntegerArray atomicIntegerArray, int i11) {
        C35645f0.m144276p(atomicIntegerArray, "<this>");
        return atomicIntegerArray.getAndAdd(i11, -1);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: g */
    public static final long m131981g(@NotNull AtomicLongArray atomicLongArray, int i11) {
        C35645f0.m144276p(atomicLongArray, "<this>");
        return atomicLongArray.getAndAdd(i11, -1L);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: h */
    public static final int m131982h(@NotNull AtomicIntegerArray atomicIntegerArray, int i11) {
        C35645f0.m144276p(atomicIntegerArray, "<this>");
        return atomicIntegerArray.getAndAdd(i11, 1);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: i */
    public static final long m131983i(@NotNull AtomicLongArray atomicLongArray, int i11) {
        C35645f0.m144276p(atomicLongArray, "<this>");
        return atomicLongArray.getAndAdd(i11, 1L);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: j */
    public static final int m131984j(@NotNull AtomicIntegerArray atomicIntegerArray, int i11) {
        C35645f0.m144276p(atomicIntegerArray, "<this>");
        return atomicIntegerArray.addAndGet(i11, 1);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: k */
    public static final long m131985k(@NotNull AtomicLongArray atomicLongArray, int i11) {
        C35645f0.m144276p(atomicLongArray, "<this>");
        return atomicLongArray.addAndGet(i11, 1L);
    }
}
