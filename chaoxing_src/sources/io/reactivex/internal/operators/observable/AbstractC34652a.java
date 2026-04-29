package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import t40.InterfaceC40183g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34652a<T, U> extends AbstractC34882z<U> implements InterfaceC40183g<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131219a;

    @Override // t40.InterfaceC40183g
    public final InterfaceC34344e0<T> source() {
        return this.f131219a;
    }

    public AbstractC34652a(InterfaceC34344e0<T> interfaceC34344e0) {
        this.f131219a = interfaceC34344e0;
    }
}
