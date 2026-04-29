package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34414b extends AbstractC34329a {

    /* renamed from: a */
    public final Callable<? extends InterfaceC34351g> f129986a;

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        try {
            ((InterfaceC34351g) C34394a.m138170g(this.f129986a.call(), "The completableSupplier returned a null CompletableSource")).mo137903d(interfaceC34337d);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34337d);
        }
    }

    public C34414b(Callable<? extends InterfaceC34351g> callable) {
        this.f129986a = callable;
    }
}
