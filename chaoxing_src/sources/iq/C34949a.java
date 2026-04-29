package iq;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34949a<T> implements InterfaceC34951c {

    /* renamed from: c */
    public static final int f132276c = 4;

    /* renamed from: a */
    public List<T> f132277a;

    /* renamed from: b */
    public int f132278b;

    public C34949a(List<T> items, int length) {
        this.f132277a = items;
        this.f132278b = length;
    }

    @Override // iq.InterfaceC34951c
    /* renamed from: a */
    public int mo138817a() {
        return this.f132277a.size();
    }

    @Override // iq.InterfaceC34951c
    public Object getItem(int index) {
        return (index < 0 || index >= this.f132277a.size()) ? "" : this.f132277a.get(index);
    }

    @Override // iq.InterfaceC34951c
    public int indexOf(Object o11) {
        return this.f132277a.indexOf(o11);
    }

    public C34949a(List<T> items) {
        this(items, 4);
    }
}
