package p500d0;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p669j0.C34998a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d0.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC32342n<V, O> implements InterfaceC32341m<V, O> {

    /* renamed from: a */
    public final List<C34998a<V>> f124971a;

    public AbstractC32342n(V v11) {
        this(Collections.singletonList(new C34998a(v11)));
    }

    public AbstractC32342n(List<C34998a<V>> list) {
        this.f124971a = list;
    }

    @Override // p500d0.InterfaceC32341m
    /* renamed from: b */
    public List<C34998a<V>> mo131786b() {
        return this.f124971a;
    }

    @Override // p500d0.InterfaceC32341m
    public boolean isStatic() {
        return this.f124971a.isEmpty() || (this.f124971a.size() == 1 && this.f124971a.get(0).m138997h());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f124971a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f124971a.toArray()));
        }
        return sb2.toString();
    }
}
