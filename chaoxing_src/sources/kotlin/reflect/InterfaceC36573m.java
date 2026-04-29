package kotlin.reflect;

import kotlin.C35487h2;
import kotlin.reflect.InterfaceC35739j;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36573m<D, E, V> extends InterfaceC36577q<D, E, V>, InterfaceC35739j<V> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.m$a */
    public interface a<D, E, V> extends InterfaceC35739j.a<V>, InterfaceC39215q<D, E, V, C35487h2> {
    }

    @Override // kotlin.reflect.InterfaceC35739j
    @NotNull
    a<D, E, V> getSetter();

    void set(D d11, E e11, V v11);
}
