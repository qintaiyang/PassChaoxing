package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.BlockingObserver;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.C34808d;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.LinkedBlockingQueue;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34679j {
    /* renamed from: a */
    public static <T> void m138350a(InterfaceC34344e0<? extends T> interfaceC34344e0) {
        C34808d c34808d = new C34808d();
        LambdaObserver lambdaObserver = new LambdaObserver(Functions.m138127h(), c34808d, c34808d, Functions.m138127h());
        interfaceC34344e0.subscribe(lambdaObserver);
        C34807c.m138460a(c34808d, lambdaObserver);
        Throwable th2 = c34808d.f132035a;
        if (th2 != null) {
            throw ExceptionHelper.m138447f(th2);
        }
    }

    /* renamed from: b */
    public static <T> void m138351b(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34352g0<? super T> interfaceC34352g0) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        BlockingObserver blockingObserver = new BlockingObserver(linkedBlockingQueue);
        interfaceC34352g0.onSubscribe(blockingObserver);
        interfaceC34344e0.subscribe(blockingObserver);
        while (!blockingObserver.isDisposed()) {
            Object objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                try {
                    objPoll = linkedBlockingQueue.take();
                } catch (InterruptedException e11) {
                    blockingObserver.dispose();
                    interfaceC34352g0.onError(e11);
                    return;
                }
            }
            if (blockingObserver.isDisposed() || objPoll == BlockingObserver.TERMINATED || NotificationLite.acceptFull(objPoll, interfaceC34352g0)) {
                return;
            }
        }
    }

    /* renamed from: c */
    public static <T> void m138352c(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39432g, "onNext is null");
        C34394a.m138170g(interfaceC39432g2, "onError is null");
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        m138351b(interfaceC34344e0, new LambdaObserver(interfaceC39432g, interfaceC39432g2, interfaceC39426a, Functions.m138127h()));
    }

    public C34679j() {
        throw new IllegalStateException("No instances!");
    }
}
