package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34417e extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f129992a;

    /* renamed from: b */
    public final InterfaceC39432g<? super Throwable> f129993b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.e$a */
    public final class a implements InterfaceC34337d {

        /* renamed from: a */
        public final InterfaceC34337d f129994a;

        public a(InterfaceC34337d interfaceC34337d) {
            this.f129994a = interfaceC34337d;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            try {
                C34417e.this.f129993b.accept(null);
                this.f129994a.onComplete();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f129994a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            try {
                C34417e.this.f129993b.accept(th2);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f129994a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f129994a.onSubscribe(interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f129992a.mo137903d(new a(interfaceC34337d));
    }

    public C34417e(InterfaceC34351g interfaceC34351g, InterfaceC39432g<? super Throwable> interfaceC39432g) {
        this.f129992a = interfaceC34351g;
        this.f129993b = interfaceC39432g;
    }
}
