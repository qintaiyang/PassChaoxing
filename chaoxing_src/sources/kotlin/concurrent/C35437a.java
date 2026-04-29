package kotlin.concurrent;

import j50.InterfaceC35063f;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLocks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Locks.kt\nkotlin/concurrent/LocksKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
@InterfaceC38925j(name = "LocksKt")
/* renamed from: kotlin.concurrent.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35437a {
    @InterfaceC35063f
    /* renamed from: a */
    public static final <T> T m143484a(ReentrantReadWriteLock reentrantReadWriteLock, InterfaceC39199a<? extends T> action) {
        C35645f0.m144276p(reentrantReadWriteLock, "<this>");
        C35645f0.m144276p(action, "action");
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            return action.invoke();
        } finally {
            C35639c0.m144233d(1);
            lock.unlock();
            C35639c0.m144232c(1);
        }
    }

    @InterfaceC35063f
    /* renamed from: b */
    public static final <T> T m143485b(Lock lock, InterfaceC39199a<? extends T> action) {
        C35645f0.m144276p(lock, "<this>");
        C35645f0.m144276p(action, "action");
        lock.lock();
        try {
            return action.invoke();
        } finally {
            C35639c0.m144233d(1);
            lock.unlock();
            C35639c0.m144232c(1);
        }
    }

    @InterfaceC35063f
    /* renamed from: c */
    public static final <T> T m143486c(ReentrantReadWriteLock reentrantReadWriteLock, InterfaceC39199a<? extends T> action) {
        C35645f0.m144276p(reentrantReadWriteLock, "<this>");
        C35645f0.m144276p(action, "action");
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i11 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i12 = 0; i12 < readHoldCount; i12++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            return action.invoke();
        } finally {
            C35639c0.m144233d(1);
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
            writeLock.unlock();
            C35639c0.m144232c(1);
        }
    }
}
