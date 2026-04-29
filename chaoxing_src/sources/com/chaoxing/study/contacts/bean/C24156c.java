package com.chaoxing.study.contacts.bean;

import com.chaoxing.study.contacts.ContactsDepartmentInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.bean.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24156c<T> {

    /* renamed from: d */
    public static C24156c<ContactsDepartmentInfo> f90822d = new C24156c<>();

    /* renamed from: a */
    public int f90823a;

    /* renamed from: b */
    public int f90824b;

    /* renamed from: c */
    public C24156c<T>.a f90825c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.bean.c$a */
    public class a {

        /* renamed from: a */
        public T f90826a;

        /* renamed from: b */
        public C24156c<T>.a f90827b;

        public a(T data) {
            this.f90826a = data;
        }

        /* renamed from: e */
        public final void m98277e(T data) {
            C24156c<T>.a aVar = this.f90827b;
            if (aVar == null) {
                this.f90827b = new a(data);
            } else {
                aVar.m98277e(data);
            }
        }

        /* renamed from: f */
        public boolean m98278f(T data) {
            if (this.f90826a.equals(data)) {
                return true;
            }
            C24156c<T>.a aVar = this.f90827b;
            if (aVar == null) {
                return false;
            }
            return aVar.m98278f(data);
        }

        /* renamed from: g */
        public T m98279g(int index) {
            return C24156c.m98259a(C24156c.this) == index ? this.f90826a : this.f90827b.m98279g(index);
        }

        /* renamed from: h */
        public void m98280h(C24156c<T>.a previous, int index) {
            if (C24156c.m98259a(C24156c.this) != index) {
                this.f90827b.m98280h(this, index);
                return;
            }
            previous.f90827b = this.f90827b;
            this.f90827b = null;
            C24156c.m98260b(C24156c.this);
        }

        /* renamed from: i */
        public void m98281i(C24156c<T>.a previous, T data) {
            if (this.f90826a.equals(data)) {
                previous.f90827b = this.f90827b;
                this.f90827b = null;
                C24156c.m98260b(C24156c.this);
            } else {
                C24156c<T>.a aVar = this.f90827b;
                if (aVar != null) {
                    aVar.m98281i(this, data);
                }
            }
        }

        /* renamed from: j */
        public void m98282j(int index, T newData) {
            if (C24156c.m98259a(C24156c.this) == index) {
                this.f90826a = newData;
            } else {
                this.f90827b.m98282j(index, newData);
            }
        }

        /* renamed from: k */
        public void m98283k(T oldData, T newData) {
            if (this.f90826a.equals(newData)) {
                this.f90826a = newData;
            } else {
                this.f90827b.m98283k(oldData, newData);
            }
        }
    }

    /* renamed from: d */
    public void m98263d() {
        this.f90825c = null;
        this.f90824b = 0;
    }

    /* renamed from: a */
    public static /* synthetic */ int m98259a(C24156c c24156c) {
        int i11 = c24156c.f90823a;
        c24156c.f90823a = i11 + 1;
        return i11;
    }

    /* renamed from: b */
    public static /* synthetic */ int m98260b(C24156c c24156c) {
        int i11 = c24156c.f90824b;
        c24156c.f90824b = i11 - 1;
        return i11;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (wrap:java.lang.Class:0x0000: CONST_CLASS  A[WRAPPED] (LINE:2) com.chaoxing.study.contacts.bean.c.class) */
    /* renamed from: g */
    public static synchronized C24156c m98261g() {
        C24156c<ContactsDepartmentInfo> c24156c;
        synchronized (C24156c.class) {
            try {
                if (f90822d == null) {
                    synchronized (C24156c.class) {
                        try {
                            if (f90822d == null) {
                                f90822d = new C24156c<>();
                            }
                        } finally {
                        }
                    }
                }
                c24156c = f90822d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c24156c;
    }

    /* renamed from: h */
    public boolean m98266h() {
        return this.f90824b == 0 || this.f90825c == null;
    }

    /* renamed from: m */
    public int m98271m() {
        return this.f90824b;
    }

    /* renamed from: c */
    public void m98262c(T data) {
        if (!m98266h()) {
            this.f90825c.m98277e(data);
        } else {
            this.f90825c = new a(data);
        }
        this.f90824b++;
    }

    /* renamed from: e */
    public boolean m98264e(T data) {
        if (m98266h()) {
            return false;
        }
        return this.f90825c.m98278f(data);
    }

    /* renamed from: f */
    public T m98265f(int index) {
        if (m98266h()) {
            return null;
        }
        this.f90823a = 0;
        return this.f90825c.m98279g(index);
    }

    /* renamed from: i */
    public void m98267i(int index) {
        if (!m98266h() && index >= 0 && this.f90824b > index) {
            if (index == 0) {
                C24156c<T>.a aVar = this.f90825c;
                this.f90825c = aVar.f90827b;
                aVar.f90827b = null;
                this.f90824b--;
                return;
            }
            this.f90823a = 0;
            C24156c<T>.a aVar2 = this.f90825c;
            aVar2.m98280h(aVar2, index);
        }
    }

    /* renamed from: j */
    public void m98268j(T data) {
        if (m98266h()) {
            return;
        }
        if (this.f90825c.f90826a.equals(data)) {
            C24156c<T>.a aVar = this.f90825c;
            this.f90825c = aVar.f90827b;
            aVar.f90827b = null;
            this.f90824b--;
            return;
        }
        C24156c<T>.a aVar2 = this.f90825c;
        aVar2.m98281i(aVar2, data);
    }

    /* renamed from: k */
    public void m98269k(int index, T newData) {
        if (!m98266h() && index >= 0 && this.f90824b > index) {
            this.f90823a = 0;
            this.f90825c.m98282j(index, newData);
        }
    }

    /* renamed from: l */
    public void m98270l(T oldData, T newData) {
        if (m98266h()) {
            return;
        }
        this.f90825c.m98283k(oldData, newData);
    }

    /* renamed from: n */
    public Object[] m98272n() {
        if (m98266h()) {
            return null;
        }
        int i11 = this.f90824b;
        Object[] objArr = new Object[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = m98265f(i12);
        }
        return objArr;
    }
}
