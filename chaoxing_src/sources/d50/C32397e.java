package d50;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d50.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C32397e {
    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: a */
    public static final int m131992a(@NotNull AtomicInteger atomicInteger) {
        C35645f0.m144276p(atomicInteger, "<this>");
        return atomicInteger.addAndGet(-1);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: b */
    public static final long m131993b(@NotNull AtomicLong atomicLong) {
        C35645f0.m144276p(atomicLong, "<this>");
        return atomicLong.addAndGet(-1L);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: c */
    public static final int m131994c(@NotNull AtomicInteger atomicInteger) {
        C35645f0.m144276p(atomicInteger, "<this>");
        return atomicInteger.getAndAdd(-1);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: d */
    public static final long m131995d(@NotNull AtomicLong atomicLong) {
        C35645f0.m144276p(atomicLong, "<this>");
        return atomicLong.getAndAdd(-1L);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: e */
    public static final int m131996e(@NotNull AtomicInteger atomicInteger) {
        C35645f0.m144276p(atomicInteger, "<this>");
        return atomicInteger.getAndAdd(1);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: f */
    public static final long m131997f(@NotNull AtomicLong atomicLong) {
        C35645f0.m144276p(atomicLong, "<this>");
        return atomicLong.getAndAdd(1L);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: g */
    public static final int m131998g(@NotNull AtomicInteger atomicInteger) {
        C35645f0.m144276p(atomicInteger, "<this>");
        return atomicInteger.addAndGet(1);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: h */
    public static final long m131999h(@NotNull AtomicLong atomicLong) {
        C35645f0.m144276p(atomicLong, "<this>");
        return atomicLong.addAndGet(1L);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: i */
    public static final void m132000i(@NotNull AtomicInteger atomicInteger, int i11) {
        C35645f0.m144276p(atomicInteger, "<this>");
        atomicInteger.addAndGet(-i11);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: j */
    public static final void m132001j(@NotNull AtomicLong atomicLong, long j11) {
        C35645f0.m144276p(atomicLong, "<this>");
        atomicLong.addAndGet(-j11);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: k */
    public static final void m132002k(@NotNull AtomicInteger atomicInteger, int i11) {
        C35645f0.m144276p(atomicInteger, "<this>");
        atomicInteger.addAndGet(i11);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC32399g
    /* renamed from: l */
    public static final void m132003l(@NotNull AtomicLong atomicLong, long j11) {
        C35645f0.m144276p(atomicLong, "<this>");
        atomicLong.addAndGet(j11);
    }
}
