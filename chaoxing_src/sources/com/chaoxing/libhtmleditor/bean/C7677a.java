package com.chaoxing.libhtmleditor.bean;

import com.chaoxing.mobile.group.Group;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.bean.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7677a<T> {

    /* renamed from: d */
    public static C7677a<Group> f24866d = new C7677a<>();

    /* renamed from: a */
    public int f24867a;

    /* renamed from: b */
    public int f24868b;

    /* renamed from: c */
    public C7677a<T>.a f24869c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.bean.a$a */
    public class a {

        /* renamed from: a */
        public T f24870a;

        /* renamed from: b */
        public C7677a<T>.a f24871b;

        public a(T t11) {
            this.f24870a = t11;
        }

        /* renamed from: e */
        public final void m29029e(T t11) {
            C7677a<T>.a aVar = this.f24871b;
            if (aVar == null) {
                this.f24871b = new a(t11);
            } else {
                aVar.m29029e(t11);
            }
        }

        /* renamed from: f */
        public boolean m29030f(T t11) {
            if (this.f24870a.equals(t11)) {
                return true;
            }
            C7677a<T>.a aVar = this.f24871b;
            if (aVar == null) {
                return false;
            }
            return aVar.m29030f(t11);
        }

        /* renamed from: g */
        public T m29031g(int i11) {
            return C7677a.m29011a(C7677a.this) == i11 ? this.f24870a : this.f24871b.m29031g(i11);
        }

        /* renamed from: h */
        public void m29032h(C7677a<T>.a aVar, int i11) {
            if (C7677a.m29011a(C7677a.this) != i11) {
                this.f24871b.m29032h(this, i11);
                return;
            }
            aVar.f24871b = this.f24871b;
            this.f24871b = null;
            C7677a.m29012b(C7677a.this);
        }

        /* renamed from: i */
        public void m29033i(C7677a<T>.a aVar, T t11) {
            if (this.f24870a.equals(t11)) {
                aVar.f24871b = this.f24871b;
                this.f24871b = null;
                C7677a.m29012b(C7677a.this);
            } else {
                C7677a<T>.a aVar2 = this.f24871b;
                if (aVar2 != null) {
                    aVar2.m29033i(this, t11);
                }
            }
        }

        /* renamed from: j */
        public void m29034j(int i11, T t11) {
            if (C7677a.m29011a(C7677a.this) == i11) {
                this.f24870a = t11;
            } else {
                this.f24871b.m29034j(i11, t11);
            }
        }

        /* renamed from: k */
        public void m29035k(T t11, T t12) {
            if (this.f24870a.equals(t12)) {
                this.f24870a = t12;
            } else {
                this.f24871b.m29035k(t11, t12);
            }
        }
    }

    /* renamed from: d */
    public void m29015d() {
        this.f24869c = null;
        this.f24868b = 0;
    }

    /* renamed from: a */
    public static /* synthetic */ int m29011a(C7677a c7677a) {
        int i11 = c7677a.f24867a;
        c7677a.f24867a = i11 + 1;
        return i11;
    }

    /* renamed from: b */
    public static /* synthetic */ int m29012b(C7677a c7677a) {
        int i11 = c7677a.f24868b;
        c7677a.f24868b = i11 - 1;
        return i11;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (wrap:java.lang.Class:0x0000: CONST_CLASS  A[WRAPPED] (LINE:2) com.chaoxing.libhtmleditor.bean.a.class) */
    /* renamed from: g */
    public static synchronized C7677a m29013g() {
        C7677a<Group> c7677a;
        synchronized (C7677a.class) {
            try {
                if (f24866d == null) {
                    synchronized (C7677a.class) {
                        try {
                            if (f24866d == null) {
                                f24866d = new C7677a<>();
                            }
                        } finally {
                        }
                    }
                }
                c7677a = f24866d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c7677a;
    }

    /* renamed from: h */
    public boolean m29018h() {
        return this.f24868b == 0 || this.f24869c == null;
    }

    /* renamed from: m */
    public int m29023m() {
        return this.f24868b;
    }

    /* renamed from: c */
    public void m29014c(T t11) {
        if (!m29018h()) {
            this.f24869c.m29029e(t11);
        } else {
            this.f24869c = new a(t11);
        }
        this.f24868b++;
    }

    /* renamed from: e */
    public boolean m29016e(T t11) {
        if (m29018h()) {
            return false;
        }
        return this.f24869c.m29030f(t11);
    }

    /* renamed from: f */
    public T m29017f(int i11) {
        if (m29018h()) {
            return null;
        }
        this.f24867a = 0;
        return this.f24869c.m29031g(i11);
    }

    /* renamed from: i */
    public void m29019i(int i11) {
        if (!m29018h() && i11 >= 0 && this.f24868b > i11) {
            if (i11 == 0) {
                C7677a<T>.a aVar = this.f24869c;
                this.f24869c = aVar.f24871b;
                aVar.f24871b = null;
                this.f24868b--;
                return;
            }
            this.f24867a = 0;
            C7677a<T>.a aVar2 = this.f24869c;
            aVar2.m29032h(aVar2, i11);
        }
    }

    /* renamed from: j */
    public void m29020j(T t11) {
        if (m29018h()) {
            return;
        }
        if (this.f24869c.f24870a.equals(t11)) {
            C7677a<T>.a aVar = this.f24869c;
            this.f24869c = aVar.f24871b;
            aVar.f24871b = null;
            this.f24868b--;
            return;
        }
        C7677a<T>.a aVar2 = this.f24869c;
        aVar2.m29033i(aVar2, t11);
    }

    /* renamed from: k */
    public void m29021k(int i11, T t11) {
        if (!m29018h() && i11 >= 0 && this.f24868b > i11) {
            this.f24867a = 0;
            this.f24869c.m29034j(i11, t11);
        }
    }

    /* renamed from: l */
    public void m29022l(T t11, T t12) {
        if (m29018h()) {
            return;
        }
        this.f24869c.m29035k(t11, t12);
    }

    /* renamed from: n */
    public Object[] m29024n() {
        if (m29018h()) {
            return null;
        }
        int i11 = this.f24868b;
        Object[] objArr = new Object[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = m29017f(i12);
        }
        return objArr;
    }
}
