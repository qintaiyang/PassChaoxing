package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.maybe.C34570c0;
import io.reactivex.internal.operators.maybe.MaybeZipArray;
import java.util.Arrays;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34586k0<T, R> extends AbstractC34860q<R> {

    /* renamed from: a */
    public final Iterable<? extends InterfaceC34879w<? extends T>> f130837a;

    /* renamed from: b */
    public final InterfaceC39440o<? super Object[], ? extends R> f130838b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.k0$a */
    public final class a implements InterfaceC39440o<T, R> {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Object[]] */
        @Override // r40.InterfaceC39440o
        public R apply(T t11) throws Exception {
            return (R) C34394a.m138170g(C34586k0.this.f130838b.apply(new Object[]{t11}), "The zipper returned a null value");
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super R> interfaceC34876t) {
        InterfaceC34879w[] interfaceC34879wArr = new InterfaceC34879w[8];
        try {
            int i11 = 0;
            for (InterfaceC34879w<? extends T> interfaceC34879w : this.f130837a) {
                if (interfaceC34879w == null) {
                    EmptyDisposable.error(new NullPointerException("One of the sources is null"), interfaceC34876t);
                    return;
                }
                if (i11 == interfaceC34879wArr.length) {
                    interfaceC34879wArr = (InterfaceC34879w[]) Arrays.copyOf(interfaceC34879wArr, (i11 >> 2) + i11);
                }
                int i12 = i11 + 1;
                interfaceC34879wArr[i11] = interfaceC34879w;
                i11 = i12;
            }
            if (i11 == 0) {
                EmptyDisposable.complete(interfaceC34876t);
                return;
            }
            if (i11 == 1) {
                interfaceC34879wArr[0].subscribe(new C34570c0.a(interfaceC34876t, new a()));
                return;
            }
            MaybeZipArray.ZipCoordinator zipCoordinator = new MaybeZipArray.ZipCoordinator(interfaceC34876t, i11, this.f130838b);
            interfaceC34876t.onSubscribe(zipCoordinator);
            for (int i13 = 0; i13 < i11 && !zipCoordinator.isDisposed(); i13++) {
                interfaceC34879wArr[i13].subscribe(zipCoordinator.observers[i13]);
            }
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34876t);
        }
    }

    public C34586k0(Iterable<? extends InterfaceC34879w<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        this.f130837a = iterable;
        this.f130838b = interfaceC39440o;
    }
}
