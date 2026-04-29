package kotlin.collections;

import java.util.AbstractCollection;
import java.util.Collection;
import kotlin.InterfaceC35332b1;
import r50.InterfaceC39453b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.1")
/* renamed from: kotlin.collections.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35377g<E> extends AbstractCollection<E> implements Collection<E>, InterfaceC39453b {
    /* renamed from: a */
    public abstract int mo142461a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean add(E e11);

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return mo142461a();
    }
}
