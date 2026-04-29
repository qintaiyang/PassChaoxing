package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34879w;
import t40.InterfaceC40182f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34565a<T, R> extends AbstractC34860q<R> implements InterfaceC40182f<T> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130777a;

    @Override // t40.InterfaceC40182f
    public final InterfaceC34879w<T> source() {
        return this.f130777a;
    }

    public AbstractC34565a(InterfaceC34879w<T> interfaceC34879w) {
        this.f130777a = interfaceC34879w;
    }
}
