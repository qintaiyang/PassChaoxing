package kotlin.reflect;

import kotlin.InterfaceC35332b1;
import kotlin.reflect.InterfaceC36574n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36576p<T, V> extends InterfaceC36574n<V>, InterfaceC39210l<T, V> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.p$a */
    public interface a<T, V> extends InterfaceC36574n.c<V>, InterfaceC39210l<T, V> {
    }

    V get(T t11);

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    Object getDelegate(T t11);

    @Override // kotlin.reflect.InterfaceC36574n
    @NotNull
    a<T, V> getGetter();
}
