package io.reactivex.internal.util;

import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.schedulers.InterfaceC34787h;
import java.util.concurrent.CountDownLatch;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34807c {
    public C34807c() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static void m138460a(CountDownLatch countDownLatch, InterfaceC34340b interfaceC34340b) throws InterruptedException {
        if (countDownLatch.getCount() == 0) {
            return;
        }
        try {
            m138461b();
            countDownLatch.await();
        } catch (InterruptedException e11) {
            interfaceC34340b.dispose();
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for subscription to complete.", e11);
        }
    }

    /* renamed from: b */
    public static void m138461b() {
        if (C41128a.m166337L()) {
            if ((Thread.currentThread() instanceof InterfaceC34787h) || C41128a.m166348W()) {
                throw new IllegalStateException("Attempt to block on a Scheduler " + Thread.currentThread().getName() + " that doesn't support blocking operators as they may lead to deadlock");
            }
        }
    }
}
