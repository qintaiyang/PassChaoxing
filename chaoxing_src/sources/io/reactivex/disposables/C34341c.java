package io.reactivex.disposables;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import java.util.concurrent.Future;
import org.reactivestreams.Subscription;
import p40.InterfaceC38909e;
import r40.InterfaceC39426a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.disposables.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34341c {
    @InterfaceC38909e
    /* renamed from: a */
    public static InterfaceC34340b m137945a() {
        return EmptyDisposable.INSTANCE;
    }

    @InterfaceC38909e
    /* renamed from: b */
    public static InterfaceC34340b m137946b() {
        return m137950f(Functions.f129856b);
    }

    @InterfaceC38909e
    /* renamed from: c */
    public static InterfaceC34340b m137947c(@InterfaceC38909e InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "run is null");
        return new ActionDisposable(interfaceC39426a);
    }

    @InterfaceC38909e
    /* renamed from: d */
    public static InterfaceC34340b m137948d(@InterfaceC38909e Future<?> future) {
        C34394a.m138170g(future, "future is null");
        return m137949e(future, true);
    }

    @InterfaceC38909e
    /* renamed from: e */
    public static InterfaceC34340b m137949e(@InterfaceC38909e Future<?> future, boolean z11) {
        C34394a.m138170g(future, "future is null");
        return new FutureDisposable(future, z11);
    }

    @InterfaceC38909e
    /* renamed from: f */
    public static InterfaceC34340b m137950f(@InterfaceC38909e Runnable runnable) {
        C34394a.m138170g(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }

    @InterfaceC38909e
    /* renamed from: g */
    public static InterfaceC34340b m137951g(@InterfaceC38909e Subscription subscription) {
        C34394a.m138170g(subscription, "subscription is null");
        return new SubscriptionDisposable(subscription);
    }

    public C34341c() {
        throw new IllegalStateException("No instances!");
    }
}
