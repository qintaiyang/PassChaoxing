package kotlin.reflect;

import kotlin.InterfaceC35332b1;
import kotlin.reflect.InterfaceC36574n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36575o<V> extends InterfaceC36574n<V>, InterfaceC39199a<V> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.o$a */
    public interface a<V> extends InterfaceC36574n.c<V>, InterfaceC39199a<V> {
    }

    V get();

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    Object getDelegate();

    @Override // kotlin.reflect.InterfaceC36574n
    @NotNull
    a<V> getGetter();
}
