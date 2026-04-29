package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import r40.InterfaceC39443r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34434v extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f130023a;

    /* renamed from: b */
    public final InterfaceC39443r<? super Throwable> f130024b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.v$a */
    public final class a implements InterfaceC34337d {

        /* renamed from: a */
        public final InterfaceC34337d f130025a;

        public a(InterfaceC34337d interfaceC34337d) {
            this.f130025a = interfaceC34337d;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.f130025a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            try {
                if (C34434v.this.f130024b.test(th2)) {
                    this.f130025a.onComplete();
                } else {
                    this.f130025a.onError(th2);
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.f130025a.onError(new CompositeException(th2, th3));
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f130025a.onSubscribe(interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f130023a.mo137903d(new a(interfaceC34337d));
    }

    public C34434v(InterfaceC34351g interfaceC34351g, InterfaceC39443r<? super Throwable> interfaceC39443r) {
        this.f130023a = interfaceC34351g;
        this.f130024b = interfaceC39443r;
    }
}
