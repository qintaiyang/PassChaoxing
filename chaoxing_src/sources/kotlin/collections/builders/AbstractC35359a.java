package kotlin.collections.builders;

import java.util.Map;
import java.util.Map.Entry;
import kotlin.collections.AbstractC35386j;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.builders.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35359a<E extends Map.Entry<? extends K, ? extends V>, K, V> extends AbstractC35386j<E> {
    /* renamed from: c */
    public abstract boolean mo142447c(@NotNull Map.Entry<? extends K, ? extends V> entry);

    /* renamed from: a */
    public final boolean m142446a(@NotNull E element) {
        C35645f0.m144276p(element, "element");
        return mo142447c(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return m142446a((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return mo142448d((Map.Entry) obj);
        }
        return false;
    }

    /* renamed from: d */
    public /* bridge */ boolean mo142448d(Map.Entry<?, ?> entry) {
        return super.remove(entry);
    }
}
