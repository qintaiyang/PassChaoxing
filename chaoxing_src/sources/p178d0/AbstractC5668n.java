package p178d0;

import j0.a;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d0.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5668n<V, O> implements InterfaceC5667m<V, O> {

    /* renamed from: a */
    public final List<a<V>> f17331a;

    public AbstractC5668n(V v9) {
        this(Collections.singletonList(new a(v9)));
    }

    public AbstractC5668n(List<a<V>> list) {
        this.f17331a = list;
    }

    @Override // p178d0.InterfaceC5667m
    /* renamed from: b */
    public List<a<V>> mo19065b() {
        return this.f17331a;
    }

    @Override // p178d0.InterfaceC5667m
    public boolean isStatic() {
        return this.f17331a.isEmpty() || (this.f17331a.size() == 1 && this.f17331a.get(0).h());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.f17331a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.f17331a.toArray()));
        }
        return sb.toString();
    }
}
