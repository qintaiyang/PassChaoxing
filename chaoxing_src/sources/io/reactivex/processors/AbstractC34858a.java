package io.reactivex.processors;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import org.reactivestreams.Processor;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.processors.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34858a<T> extends AbstractC34821j<T> implements Processor<T, T>, InterfaceC34831o<T> {
    @InterfaceC38910f
    /* renamed from: g */
    public abstract Throwable mo138594g();

    /* renamed from: h */
    public abstract boolean mo138595h();

    /* renamed from: i */
    public abstract boolean mo138596i();

    /* renamed from: j */
    public abstract boolean mo138597j();

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: k */
    public final AbstractC34858a<T> m138661k() {
        return this instanceof C34859b ? this : new C34859b(this);
    }
}
