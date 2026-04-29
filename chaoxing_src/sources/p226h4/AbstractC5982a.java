package p226h4;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5982a<T> implements InterfaceC5983b<T> {

    /* renamed from: a */
    public boolean f18674a = false;

    /* renamed from: b */
    public List<T> f18675b;

    @Override // p226h4.InterfaceC5983b
    /* renamed from: a */
    public List<T> mo20131a() {
        return this.f18675b;
    }

    /* renamed from: b */
    public void m20132b(int i9, T t9) {
        List<T> list = this.f18675b;
        if (list == null || i9 < 0 || i9 >= list.size()) {
            m20133c(t9);
        } else {
            this.f18675b.add(i9, t9);
        }
    }

    /* renamed from: c */
    public void m20133c(T t9) {
        if (this.f18675b == null) {
            this.f18675b = new ArrayList();
        }
        this.f18675b.add(t9);
    }

    /* renamed from: d */
    public boolean m20134d(T t9) {
        List<T> list = this.f18675b;
        return list != null && list.contains(t9);
    }

    /* renamed from: f */
    public int m20136f(T t9) {
        List<T> list = this.f18675b;
        if (list != null) {
            return list.indexOf(t9);
        }
        return -1;
    }

    /* renamed from: g */
    public boolean m20137g() {
        List<T> list = this.f18675b;
        return list != null && list.size() > 0;
    }

    /* renamed from: h */
    public boolean m20138h(int i9) {
        List<T> list = this.f18675b;
        if (list == null || i9 < 0 || i9 >= list.size()) {
            return false;
        }
        this.f18675b.remove(i9);
        return true;
    }

    /* renamed from: i */
    public boolean m20139i(T t9) {
        List<T> list = this.f18675b;
        return list != null && list.remove(t9);
    }

    @Override // p226h4.InterfaceC5983b
    public boolean isExpanded() {
        return this.f18674a;
    }

    /* renamed from: j */
    public void m20140j(List<T> list) {
        this.f18675b = list;
    }

    @Override // p226h4.InterfaceC5983b
    public void setExpanded(boolean z9) {
        this.f18674a = z9;
    }

    /* renamed from: e */
    public T m20135e(int i9) {
        if (m20137g() && i9 < this.f18675b.size()) {
            return this.f18675b.get(i9);
        }
        return null;
    }
}
