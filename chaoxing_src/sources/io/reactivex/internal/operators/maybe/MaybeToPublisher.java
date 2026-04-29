package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34879w;
import org.reactivestreams.Publisher;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum MaybeToPublisher implements InterfaceC39440o<InterfaceC34879w<Object>, Publisher<Object>> {
    INSTANCE;

    public static <T> InterfaceC39440o<InterfaceC34879w<T>, Publisher<T>> instance() {
        return INSTANCE;
    }

    @Override // r40.InterfaceC39440o
    public Publisher<Object> apply(InterfaceC34879w<Object> interfaceC34879w) throws Exception {
        return new MaybeToFlowable(interfaceC34879w);
    }
}
