package kotlin.reflect;

import kotlin.C35487h2;
import kotlin.reflect.InterfaceC35739j;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36572l<T, V> extends InterfaceC36576p<T, V>, InterfaceC35739j<V> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.l$a */
    public interface a<T, V> extends InterfaceC35739j.a<V>, InterfaceC39214p<T, V, C35487h2> {
    }

    @Override // kotlin.reflect.InterfaceC35739j
    @NotNull
    a<T, V> getSetter();

    void set(T t11, V v11);
}
