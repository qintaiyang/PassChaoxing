package io.reactivex;

import io.reactivex.disposables.InterfaceC34340b;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import r40.InterfaceC39431f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC34862s<T> {
    boolean isDisposed();

    void onComplete();

    void onError(@InterfaceC38909e Throwable th2);

    void onSuccess(@InterfaceC38909e T t11);

    void setCancellable(@InterfaceC38910f InterfaceC39431f interfaceC39431f);

    void setDisposable(@InterfaceC38910f InterfaceC34340b interfaceC34340b);

    boolean tryOnError(@InterfaceC38909e Throwable th2);
}
