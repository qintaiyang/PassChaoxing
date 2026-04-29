package io.reactivex;

import io.reactivex.disposables.InterfaceC34340b;
import p40.InterfaceC38909e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC34876t<T> {
    void onComplete();

    void onError(@InterfaceC38909e Throwable th2);

    void onSubscribe(@InterfaceC38909e InterfaceC34340b interfaceC34340b);

    void onSuccess(@InterfaceC38909e T t11);
}
