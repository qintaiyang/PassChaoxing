package kotlin.collections;

import java.util.AbstractList;
import java.util.List;
import kotlin.InterfaceC35332b1;
import r50.InterfaceC39456e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.1")
/* renamed from: kotlin.collections.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35380h<E> extends AbstractList<E> implements List<E>, InterfaceC39456e {
    @Override // java.util.AbstractList, java.util.List
    public abstract void add(int i11, E e11);

    public abstract int getSize();

    public abstract E removeAt(int i11);

    @Override // java.util.AbstractList, java.util.List
    public abstract E set(int i11, E e11);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i11) {
        return removeAt(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }
}
