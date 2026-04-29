package p181d3;

import java.util.List;
import zu.a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5695a<T> implements a {

    /* renamed from: a */
    public List<T> f17714a;

    /* renamed from: a */
    public int m19183a() {
        return this.f17714a.size();
    }

    public Object getItem(int i9) {
        return (i9 < 0 || i9 >= this.f17714a.size()) ? "" : this.f17714a.get(i9);
    }

    public int indexOf(Object obj) {
        return this.f17714a.indexOf(obj);
    }

    public C5695a(List<T> list) {
        this.f17714a = list;
    }
}
