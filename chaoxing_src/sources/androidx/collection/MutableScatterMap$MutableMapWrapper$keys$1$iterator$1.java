package androidx.collection;

import java.util.Iterator;
import kotlin.sequences.C36633q;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39455d;

/* JADX INFO: Add missing generic type declarations: [K] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MutableScatterMap$MutableMapWrapper$keys$1$iterator$1<K> implements Iterator<K>, InterfaceC39455d {
    private int current = -1;

    @NotNull
    private final Iterator<Integer> iterator;
    final /* synthetic */ MutableScatterMap<K, V> this$0;

    public MutableScatterMap$MutableMapWrapper$keys$1$iterator$1(MutableScatterMap<K, V> mutableScatterMap) {
        this.this$0 = mutableScatterMap;
        this.iterator = C36633q.m149598a(new MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1(mutableScatterMap, null));
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iterator.hasNext();
    }

    @Override // java.util.Iterator
    public K next() {
        int iIntValue = this.iterator.next().intValue();
        this.current = iIntValue;
        return (K) this.this$0.keys[iIntValue];
    }

    @Override // java.util.Iterator
    public void remove() {
        int i11 = this.current;
        if (i11 >= 0) {
            this.this$0.removeValueAt(i11);
            this.current = -1;
        }
    }
}
