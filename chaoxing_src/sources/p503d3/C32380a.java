package p503d3;

import java.util.List;
import p1169zu.InterfaceC41991a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32380a<T> implements InterfaceC41991a {

    /* renamed from: a */
    public List<T> f125372a;

    @Override // p1169zu.InterfaceC41991a
    /* renamed from: a */
    public int mo131939a() {
        return this.f125372a.size();
    }

    @Override // p1169zu.InterfaceC41991a
    public Object getItem(int i11) {
        return (i11 < 0 || i11 >= this.f125372a.size()) ? "" : this.f125372a.get(i11);
    }

    @Override // p1169zu.InterfaceC41991a
    public int indexOf(Object obj) {
        return this.f125372a.indexOf(obj);
    }

    public C32380a(List<T> list) {
        this.f125372a = list;
    }
}
