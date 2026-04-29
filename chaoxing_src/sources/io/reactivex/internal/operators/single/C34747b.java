package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import r40.InterfaceC39429d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34747b<T> extends AbstractC34356i0<Boolean> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131810a;

    /* renamed from: b */
    public final Object f131811b;

    /* renamed from: c */
    public final InterfaceC39429d<Object, Object> f131812c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.b$a */
    public final class a implements InterfaceC34826l0<T> {

        /* renamed from: a */
        public final InterfaceC34826l0<? super Boolean> f131813a;

        public a(InterfaceC34826l0<? super Boolean> interfaceC34826l0) {
            this.f131813a = interfaceC34826l0;
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.f131813a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131813a.onSubscribe(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            try {
                C34747b c34747b = C34747b.this;
                this.f131813a.onSuccess(Boolean.valueOf(c34747b.f131812c.test(t11, c34747b.f131811b)));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131813a.onError(th2);
            }
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Boolean> interfaceC34826l0) {
        this.f131810a.mo138075d(new a(interfaceC34826l0));
    }

    public C34747b(InterfaceC34832o0<T> interfaceC34832o0, Object obj, InterfaceC39429d<Object, Object> interfaceC39429d) {
        this.f131810a = interfaceC34832o0;
        this.f131811b = obj;
        this.f131812c = interfaceC39429d;
    }
}
