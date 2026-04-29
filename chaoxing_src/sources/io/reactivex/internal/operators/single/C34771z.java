package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.single.C34767v;
import io.reactivex.internal.operators.single.SingleZipArray;
import java.util.Arrays;
import java.util.NoSuchElementException;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34771z<T, R> extends AbstractC34356i0<R> {

    /* renamed from: a */
    public final Iterable<? extends InterfaceC34832o0<? extends T>> f131897a;

    /* renamed from: b */
    public final InterfaceC39440o<? super Object[], ? extends R> f131898b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.z$a */
    public final class a implements InterfaceC39440o<T, R> {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Object[]] */
        @Override // r40.InterfaceC39440o
        public R apply(T t11) throws Exception {
            return (R) C34394a.m138170g(C34771z.this.f131898b.apply(new Object[]{t11}), "The zipper returned a null value");
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super R> interfaceC34826l0) {
        InterfaceC34832o0[] interfaceC34832o0Arr = new InterfaceC34832o0[8];
        try {
            int i11 = 0;
            for (InterfaceC34832o0<? extends T> interfaceC34832o0 : this.f131897a) {
                if (interfaceC34832o0 == null) {
                    EmptyDisposable.error(new NullPointerException("One of the sources is null"), interfaceC34826l0);
                    return;
                }
                if (i11 == interfaceC34832o0Arr.length) {
                    interfaceC34832o0Arr = (InterfaceC34832o0[]) Arrays.copyOf(interfaceC34832o0Arr, (i11 >> 2) + i11);
                }
                int i12 = i11 + 1;
                interfaceC34832o0Arr[i11] = interfaceC34832o0;
                i11 = i12;
            }
            if (i11 == 0) {
                EmptyDisposable.error(new NoSuchElementException(), interfaceC34826l0);
                return;
            }
            if (i11 == 1) {
                interfaceC34832o0Arr[0].mo138075d(new C34767v.a(interfaceC34826l0, new a()));
                return;
            }
            SingleZipArray.ZipCoordinator zipCoordinator = new SingleZipArray.ZipCoordinator(interfaceC34826l0, i11, this.f131898b);
            interfaceC34826l0.onSubscribe(zipCoordinator);
            for (int i13 = 0; i13 < i11 && !zipCoordinator.isDisposed(); i13++) {
                interfaceC34832o0Arr[i13].mo138075d(zipCoordinator.observers[i13]);
            }
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34826l0);
        }
    }

    public C34771z(Iterable<? extends InterfaceC34832o0<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        this.f131897a = iterable;
        this.f131898b = interfaceC39440o;
    }
}
