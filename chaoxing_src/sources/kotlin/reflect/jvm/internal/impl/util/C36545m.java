package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.util.AbstractC36533a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w50.InterfaceC41135e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.util.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36545m<K, V, T extends V> extends AbstractC36533a.a<K, V, T> implements InterfaceC41135e<AbstractC36533a<K, V>, V> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36545m(@NotNull InterfaceC35725d<? extends K> key, int i11) {
        super(key, i11);
        C35645f0.m144276p(key, "key");
    }

    @Override // w50.InterfaceC41135e
    @Nullable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public T mo149098a(@NotNull AbstractC36533a<K, V> thisRef, @NotNull InterfaceC36574n<?> property) {
        C35645f0.m144276p(thisRef, "thisRef");
        C35645f0.m144276p(property, "property");
        return m149086c(thisRef);
    }
}
