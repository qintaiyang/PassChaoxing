package p614h4;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC33538a<T> implements InterfaceC33539b<T> {

    /* renamed from: a */
    public boolean f128362a = false;

    /* renamed from: b */
    public List<T> f128363b;

    @Override // p614h4.InterfaceC33539b
    /* renamed from: a */
    public List<T> mo135756a() {
        return this.f128363b;
    }

    /* renamed from: b */
    public void m135757b(int i11, T t11) {
        List<T> list = this.f128363b;
        if (list == null || i11 < 0 || i11 >= list.size()) {
            m135758c(t11);
        } else {
            this.f128363b.add(i11, t11);
        }
    }

    /* renamed from: c */
    public void m135758c(T t11) {
        if (this.f128363b == null) {
            this.f128363b = new ArrayList();
        }
        this.f128363b.add(t11);
    }

    /* renamed from: d */
    public boolean m135759d(T t11) {
        List<T> list = this.f128363b;
        return list != null && list.contains(t11);
    }

    /* renamed from: f */
    public int m135761f(T t11) {
        List<T> list = this.f128363b;
        if (list != null) {
            return list.indexOf(t11);
        }
        return -1;
    }

    /* renamed from: g */
    public boolean m135762g() {
        List<T> list = this.f128363b;
        return list != null && list.size() > 0;
    }

    /* renamed from: h */
    public boolean m135763h(int i11) {
        List<T> list = this.f128363b;
        if (list == null || i11 < 0 || i11 >= list.size()) {
            return false;
        }
        this.f128363b.remove(i11);
        return true;
    }

    /* renamed from: i */
    public boolean m135764i(T t11) {
        List<T> list = this.f128363b;
        return list != null && list.remove(t11);
    }

    @Override // p614h4.InterfaceC33539b
    public boolean isExpanded() {
        return this.f128362a;
    }

    /* renamed from: j */
    public void m135765j(List<T> list) {
        this.f128363b = list;
    }

    @Override // p614h4.InterfaceC33539b
    public void setExpanded(boolean z11) {
        this.f128362a = z11;
    }

    /* renamed from: e */
    public T m135760e(int i11) {
        if (m135762g() && i11 < this.f128363b.size()) {
            return this.f128363b.get(i11);
        }
        return null;
    }
}
