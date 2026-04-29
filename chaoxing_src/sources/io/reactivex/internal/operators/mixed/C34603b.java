package io.reactivex.internal.operators.mixed;

import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.InterfaceC34879w;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.single.SingleToObservable;
import java.util.concurrent.Callable;
import p001a0.AbstractC0000a;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.mixed.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34603b {
    /* renamed from: a */
    public static <T> boolean m138286a(Object obj, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, InterfaceC34337d interfaceC34337d) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            AbstractC0000a.a aVar = (Object) ((Callable) obj).call();
            InterfaceC34351g interfaceC34351g = aVar != null ? (InterfaceC34351g) C34394a.m138170g(interfaceC39440o.apply(aVar), "The mapper returned a null CompletableSource") : null;
            if (interfaceC34351g == null) {
                EmptyDisposable.complete(interfaceC34337d);
            } else {
                interfaceC34351g.mo137903d(interfaceC34337d);
            }
            return true;
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34337d);
            return true;
        }
    }

    /* renamed from: b */
    public static <T, R> boolean m138287b(Object obj, InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, InterfaceC34352g0<? super R> interfaceC34352g0) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            AbstractC0000a.a aVar = (Object) ((Callable) obj).call();
            InterfaceC34879w interfaceC34879w = aVar != null ? (InterfaceC34879w) C34394a.m138170g(interfaceC39440o.apply(aVar), "The mapper returned a null MaybeSource") : null;
            if (interfaceC34879w == null) {
                EmptyDisposable.complete(interfaceC34352g0);
            } else {
                interfaceC34879w.subscribe(MaybeToObservable.m138276f(interfaceC34352g0));
            }
            return true;
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34352g0);
            return true;
        }
    }

    /* renamed from: c */
    public static <T, R> boolean m138288c(Object obj, InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, InterfaceC34352g0<? super R> interfaceC34352g0) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            AbstractC0000a.a aVar = (Object) ((Callable) obj).call();
            InterfaceC34832o0 interfaceC34832o0 = aVar != null ? (InterfaceC34832o0) C34394a.m138170g(interfaceC39440o.apply(aVar), "The mapper returned a null SingleSource") : null;
            if (interfaceC34832o0 == null) {
                EmptyDisposable.complete(interfaceC34352g0);
            } else {
                interfaceC34832o0.mo138075d(SingleToObservable.m138384f(interfaceC34352g0));
            }
            return true;
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34352g0);
            return true;
        }
    }

    public C34603b() {
        throw new IllegalStateException("No instances!");
    }
}
