package io.reactivex.internal.util;

import androidx.camera.view.C0959k;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34810f {
    /* renamed from: a */
    public static String m138464a(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    /* renamed from: b */
    public static void m138465b(Class<?> cls) {
        C41128a.m166350Y(new ProtocolViolationException(m138464a(cls.getName())));
    }

    /* renamed from: c */
    public static boolean m138466c(AtomicReference<InterfaceC34340b> atomicReference, InterfaceC34340b interfaceC34340b, Class<?> cls) {
        C34394a.m138170g(interfaceC34340b, "next is null");
        if (C0959k.m1530a(atomicReference, null, interfaceC34340b)) {
            return true;
        }
        interfaceC34340b.dispose();
        if (atomicReference.get() == DisposableHelper.DISPOSED) {
            return false;
        }
        m138465b(cls);
        return false;
    }

    /* renamed from: d */
    public static boolean m138467d(AtomicReference<Subscription> atomicReference, Subscription subscription, Class<?> cls) {
        C34394a.m138170g(subscription, "next is null");
        if (C0959k.m1530a(atomicReference, null, subscription)) {
            return true;
        }
        subscription.cancel();
        if (atomicReference.get() == SubscriptionHelper.CANCELLED) {
            return false;
        }
        m138465b(cls);
        return false;
    }

    /* renamed from: e */
    public static boolean m138468e(InterfaceC34340b interfaceC34340b, InterfaceC34340b interfaceC34340b2, Class<?> cls) {
        C34394a.m138170g(interfaceC34340b2, "next is null");
        if (interfaceC34340b == null) {
            return true;
        }
        interfaceC34340b2.dispose();
        if (interfaceC34340b == DisposableHelper.DISPOSED) {
            return false;
        }
        m138465b(cls);
        return false;
    }

    /* renamed from: f */
    public static boolean m138469f(Subscription subscription, Subscription subscription2, Class<?> cls) {
        C34394a.m138170g(subscription2, "next is null");
        if (subscription == null) {
            return true;
        }
        subscription2.cancel();
        if (subscription == SubscriptionHelper.CANCELLED) {
            return false;
        }
        m138465b(cls);
        return false;
    }

    public C34810f() {
        throw new IllegalStateException("No instances!");
    }
}
