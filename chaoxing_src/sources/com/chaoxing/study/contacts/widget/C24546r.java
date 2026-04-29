package com.chaoxing.study.contacts.widget;

import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.widget.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24546r<T> {

    /* renamed from: d */
    public static C24546r<Parcelable> f93456d = new C24546r<>();

    /* renamed from: a */
    public int f93457a;

    /* renamed from: b */
    public int f93458b;

    /* renamed from: c */
    public C24546r<T>.a f93459c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.r$a */
    public class a {

        /* renamed from: a */
        public T f93460a;

        /* renamed from: b */
        public C24546r<T>.a f93461b;

        public a(T data) {
            this.f93460a = data;
        }

        /* renamed from: e */
        public final void m100398e(T data) {
            C24546r<T>.a aVar = this.f93461b;
            if (aVar == null) {
                this.f93461b = new a(data);
            } else {
                aVar.m100398e(data);
            }
        }

        /* renamed from: f */
        public boolean m100399f(T data) {
            if (this.f93460a.equals(data)) {
                return true;
            }
            C24546r<T>.a aVar = this.f93461b;
            if (aVar == null) {
                return false;
            }
            return aVar.m100399f(data);
        }

        /* renamed from: g */
        public T m100400g(int index) {
            return C24546r.m100380a(C24546r.this) == index ? this.f93460a : this.f93461b.m100400g(index);
        }

        /* renamed from: h */
        public void m100401h(C24546r<T>.a previous, int index) {
            if (C24546r.m100380a(C24546r.this) != index) {
                this.f93461b.m100401h(this, index);
                return;
            }
            previous.f93461b = this.f93461b;
            this.f93461b = null;
            C24546r.m100381b(C24546r.this);
        }

        /* renamed from: i */
        public void m100402i(C24546r<T>.a previous, T data) {
            if (this.f93460a.equals(data)) {
                previous.f93461b = this.f93461b;
                this.f93461b = null;
                C24546r.m100381b(C24546r.this);
            } else {
                C24546r<T>.a aVar = this.f93461b;
                if (aVar != null) {
                    aVar.m100402i(this, data);
                }
            }
        }

        /* renamed from: j */
        public void m100403j(int index, T newData) {
            if (C24546r.m100380a(C24546r.this) == index) {
                this.f93460a = newData;
            } else {
                this.f93461b.m100403j(index, newData);
            }
        }

        /* renamed from: k */
        public void m100404k(T oldData, T newData) {
            if (this.f93460a.equals(newData)) {
                this.f93460a = newData;
            } else {
                this.f93461b.m100404k(oldData, newData);
            }
        }
    }

    /* renamed from: d */
    public void m100384d() {
        this.f93459c = null;
        this.f93458b = 0;
    }

    /* renamed from: a */
    public static /* synthetic */ int m100380a(C24546r c24546r) {
        int i11 = c24546r.f93457a;
        c24546r.f93457a = i11 + 1;
        return i11;
    }

    /* renamed from: b */
    public static /* synthetic */ int m100381b(C24546r c24546r) {
        int i11 = c24546r.f93458b;
        c24546r.f93458b = i11 - 1;
        return i11;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (wrap:java.lang.Class:0x0000: CONST_CLASS  A[WRAPPED] (LINE:2) com.chaoxing.study.contacts.widget.r.class) */
    /* renamed from: g */
    public static synchronized C24546r m100382g() {
        C24546r<Parcelable> c24546r;
        synchronized (C24546r.class) {
            try {
                if (f93456d == null) {
                    synchronized (C24546r.class) {
                        try {
                            if (f93456d == null) {
                                f93456d = new C24546r<>();
                            }
                        } finally {
                        }
                    }
                }
                c24546r = f93456d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c24546r;
    }

    /* renamed from: h */
    public boolean m100387h() {
        return this.f93458b == 0 || this.f93459c == null;
    }

    /* renamed from: m */
    public int m100392m() {
        return this.f93458b;
    }

    /* renamed from: c */
    public void m100383c(T data) {
        if (!m100387h()) {
            this.f93459c.m100398e(data);
        } else {
            this.f93459c = new a(data);
        }
        this.f93458b++;
    }

    /* renamed from: e */
    public boolean m100385e(T data) {
        if (m100387h()) {
            return false;
        }
        return this.f93459c.m100399f(data);
    }

    /* renamed from: f */
    public T m100386f(int index) {
        if (m100387h()) {
            return null;
        }
        this.f93457a = 0;
        return this.f93459c.m100400g(index);
    }

    /* renamed from: i */
    public void m100388i(int index) {
        if (!m100387h() && index >= 0 && this.f93458b > index) {
            if (index == 0) {
                C24546r<T>.a aVar = this.f93459c;
                this.f93459c = aVar.f93461b;
                aVar.f93461b = null;
                this.f93458b--;
                return;
            }
            this.f93457a = 0;
            C24546r<T>.a aVar2 = this.f93459c;
            aVar2.m100401h(aVar2, index);
        }
    }

    /* renamed from: j */
    public void m100389j(T data) {
        if (m100387h()) {
            return;
        }
        if (this.f93459c.f93460a.equals(data)) {
            C24546r<T>.a aVar = this.f93459c;
            this.f93459c = aVar.f93461b;
            aVar.f93461b = null;
            this.f93458b--;
            return;
        }
        C24546r<T>.a aVar2 = this.f93459c;
        aVar2.m100402i(aVar2, data);
    }

    /* renamed from: k */
    public void m100390k(int index, T newData) {
        if (!m100387h() && index >= 0 && this.f93458b > index) {
            this.f93457a = 0;
            this.f93459c.m100403j(index, newData);
        }
    }

    /* renamed from: l */
    public void m100391l(T oldData, T newData) {
        if (m100387h()) {
            return;
        }
        this.f93459c.m100404k(oldData, newData);
    }

    /* renamed from: n */
    public Object[] m100393n() {
        if (m100387h()) {
            return null;
        }
        int i11 = this.f93458b;
        Object[] objArr = new Object[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = m100386f(i12);
        }
        return objArr;
    }
}
