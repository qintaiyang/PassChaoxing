package com.chaoxing.libhtmleditor.bean;

import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.bean.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7678b<T> {

    /* renamed from: d */
    public static C7678b<Parcelable> f24873d = new C7678b<>();

    /* renamed from: a */
    public int f24874a;

    /* renamed from: b */
    public int f24875b;

    /* renamed from: c */
    public C7678b<T>.a f24876c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.bean.b$a */
    public class a {

        /* renamed from: a */
        public T f24877a;

        /* renamed from: b */
        public C7678b<T>.a f24878b;

        public a(T t11) {
            this.f24877a = t11;
        }

        /* renamed from: e */
        public final void m29054e(T t11) {
            C7678b<T>.a aVar = this.f24878b;
            if (aVar == null) {
                this.f24878b = new a(t11);
            } else {
                aVar.m29054e(t11);
            }
        }

        /* renamed from: f */
        public boolean m29055f(T t11) {
            if (this.f24877a.equals(t11)) {
                return true;
            }
            C7678b<T>.a aVar = this.f24878b;
            if (aVar == null) {
                return false;
            }
            return aVar.m29055f(t11);
        }

        /* renamed from: g */
        public T m29056g(int i11) {
            return C7678b.m29036a(C7678b.this) == i11 ? this.f24877a : this.f24878b.m29056g(i11);
        }

        /* renamed from: h */
        public void m29057h(C7678b<T>.a aVar, int i11) {
            if (C7678b.m29036a(C7678b.this) != i11) {
                this.f24878b.m29057h(this, i11);
                return;
            }
            aVar.f24878b = this.f24878b;
            this.f24878b = null;
            C7678b.m29037b(C7678b.this);
        }

        /* renamed from: i */
        public void m29058i(C7678b<T>.a aVar, T t11) {
            if (this.f24877a.equals(t11)) {
                aVar.f24878b = this.f24878b;
                this.f24878b = null;
                C7678b.m29037b(C7678b.this);
            } else {
                C7678b<T>.a aVar2 = this.f24878b;
                if (aVar2 != null) {
                    aVar2.m29058i(this, t11);
                }
            }
        }

        /* renamed from: j */
        public void m29059j(int i11, T t11) {
            if (C7678b.m29036a(C7678b.this) == i11) {
                this.f24877a = t11;
            } else {
                this.f24878b.m29059j(i11, t11);
            }
        }

        /* renamed from: k */
        public void m29060k(T t11, T t12) {
            if (this.f24877a.equals(t12)) {
                this.f24877a = t12;
            } else {
                this.f24878b.m29060k(t11, t12);
            }
        }
    }

    /* renamed from: d */
    public void m29040d() {
        this.f24876c = null;
        this.f24875b = 0;
    }

    /* renamed from: a */
    public static /* synthetic */ int m29036a(C7678b c7678b) {
        int i11 = c7678b.f24874a;
        c7678b.f24874a = i11 + 1;
        return i11;
    }

    /* renamed from: b */
    public static /* synthetic */ int m29037b(C7678b c7678b) {
        int i11 = c7678b.f24875b;
        c7678b.f24875b = i11 - 1;
        return i11;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (wrap:java.lang.Class:0x0000: CONST_CLASS  A[WRAPPED] (LINE:2) com.chaoxing.libhtmleditor.bean.b.class) */
    /* renamed from: g */
    public static synchronized C7678b m29038g() {
        C7678b<Parcelable> c7678b;
        synchronized (C7678b.class) {
            try {
                if (f24873d == null) {
                    synchronized (C7678b.class) {
                        try {
                            if (f24873d == null) {
                                f24873d = new C7678b<>();
                            }
                        } finally {
                        }
                    }
                }
                c7678b = f24873d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c7678b;
    }

    /* renamed from: h */
    public boolean m29043h() {
        return this.f24875b == 0 || this.f24876c == null;
    }

    /* renamed from: m */
    public int m29048m() {
        return this.f24875b;
    }

    /* renamed from: c */
    public void m29039c(T t11) {
        if (!m29043h()) {
            this.f24876c.m29054e(t11);
        } else {
            this.f24876c = new a(t11);
        }
        this.f24875b++;
    }

    /* renamed from: e */
    public boolean m29041e(T t11) {
        if (m29043h()) {
            return false;
        }
        return this.f24876c.m29055f(t11);
    }

    /* renamed from: f */
    public T m29042f(int i11) {
        if (m29043h()) {
            return null;
        }
        this.f24874a = 0;
        return this.f24876c.m29056g(i11);
    }

    /* renamed from: i */
    public void m29044i(int i11) {
        if (!m29043h() && i11 >= 0 && this.f24875b > i11) {
            if (i11 == 0) {
                C7678b<T>.a aVar = this.f24876c;
                this.f24876c = aVar.f24878b;
                aVar.f24878b = null;
                this.f24875b--;
                return;
            }
            this.f24874a = 0;
            C7678b<T>.a aVar2 = this.f24876c;
            aVar2.m29057h(aVar2, i11);
        }
    }

    /* renamed from: j */
    public void m29045j(T t11) {
        if (m29043h()) {
            return;
        }
        if (this.f24876c.f24877a.equals(t11)) {
            C7678b<T>.a aVar = this.f24876c;
            this.f24876c = aVar.f24878b;
            aVar.f24878b = null;
            this.f24875b--;
            return;
        }
        C7678b<T>.a aVar2 = this.f24876c;
        aVar2.m29058i(aVar2, t11);
    }

    /* renamed from: k */
    public void m29046k(int i11, T t11) {
        if (!m29043h() && i11 >= 0 && this.f24875b > i11) {
            this.f24874a = 0;
            this.f24876c.m29059j(i11, t11);
        }
    }

    /* renamed from: l */
    public void m29047l(T t11, T t12) {
        if (m29043h()) {
            return;
        }
        this.f24876c.m29060k(t11, t12);
    }

    /* renamed from: n */
    public Object[] m29049n() {
        if (m29043h()) {
            return null;
        }
        int i11 = this.f24875b;
        Object[] objArr = new Object[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = m29042f(i12);
        }
        return objArr;
    }
}
