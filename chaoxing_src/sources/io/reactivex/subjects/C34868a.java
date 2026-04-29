package io.reactivex.subjects;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.util.C34805a;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.subjects.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34868a<T> extends AbstractC34870c<T> {

    /* renamed from: h */
    public static final Object[] f132224h = new Object[0];

    /* renamed from: i */
    public static final a[] f132225i = new a[0];

    /* renamed from: j */
    public static final a[] f132226j = new a[0];

    /* renamed from: a */
    public final AtomicReference<Object> f132227a;

    /* renamed from: b */
    public final AtomicReference<a<T>[]> f132228b;

    /* renamed from: c */
    public final ReadWriteLock f132229c;

    /* renamed from: d */
    public final Lock f132230d;

    /* renamed from: e */
    public final Lock f132231e;

    /* renamed from: f */
    public final AtomicReference<Throwable> f132232f;

    /* renamed from: g */
    public long f132233g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.subjects.a$a */
    public static final class a<T> implements InterfaceC34340b, C34805a.a<Object> {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f132234a;

        /* renamed from: b */
        public final C34868a<T> f132235b;

        /* renamed from: c */
        public boolean f132236c;

        /* renamed from: d */
        public boolean f132237d;

        /* renamed from: e */
        public C34805a<Object> f132238e;

        /* renamed from: f */
        public boolean f132239f;

        /* renamed from: g */
        public volatile boolean f132240g;

        /* renamed from: h */
        public long f132241h;

        /* renamed from: a */
        public void m138763a() {
            if (this.f132240g) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f132240g) {
                        return;
                    }
                    if (this.f132236c) {
                        return;
                    }
                    C34868a<T> c34868a = this.f132235b;
                    Lock lock = c34868a.f132230d;
                    lock.lock();
                    this.f132241h = c34868a.f132233g;
                    Object obj = c34868a.f132227a.get();
                    lock.unlock();
                    this.f132237d = obj != null;
                    this.f132236c = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    m138764b();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: b */
        public void m138764b() {
            C34805a<Object> c34805a;
            while (!this.f132240g) {
                synchronized (this) {
                    try {
                        c34805a = this.f132238e;
                        if (c34805a == null) {
                            this.f132237d = false;
                            return;
                        }
                        this.f132238e = null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                c34805a.m138451d(this);
            }
        }

        /* renamed from: c */
        public void m138765c(Object obj, long j11) {
            if (this.f132240g) {
                return;
            }
            if (!this.f132239f) {
                synchronized (this) {
                    try {
                        if (this.f132240g) {
                            return;
                        }
                        if (this.f132241h == j11) {
                            return;
                        }
                        if (this.f132237d) {
                            C34805a<Object> c34805a = this.f132238e;
                            if (c34805a == null) {
                                c34805a = new C34805a<>(4);
                                this.f132238e = c34805a;
                            }
                            c34805a.m138450c(obj);
                            return;
                        }
                        this.f132236c = true;
                        this.f132239f = true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            test(obj);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.f132240g) {
                return;
            }
            this.f132240g = true;
            this.f132235b.m138759r(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f132240g;
        }

        @Override // io.reactivex.internal.util.C34805a.a, r40.InterfaceC39443r
        public boolean test(Object obj) {
            return this.f132240g || NotificationLite.accept(obj, this.f132234a);
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, C34868a<T> c34868a) {
            this.f132234a = interfaceC34352g0;
            this.f132235b = c34868a;
        }
    }

    public C34868a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f132229c = reentrantReadWriteLock;
        this.f132230d = reentrantReadWriteLock.readLock();
        this.f132231e = reentrantReadWriteLock.writeLock();
        this.f132228b = new AtomicReference<>(f132225i);
        this.f132227a = new AtomicReference<>();
        this.f132232f = new AtomicReference<>();
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: l */
    public static <T> C34868a<T> m138752l() {
        return new C34868a<>();
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: m */
    public static <T> C34868a<T> m138753m(T t11) {
        return new C34868a<>(t11);
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    @InterfaceC38910f
    /* renamed from: f */
    public Throwable mo138685f() {
        Object obj = this.f132227a.get();
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: g */
    public boolean mo138686g() {
        return NotificationLite.isComplete(this.f132227a.get());
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: h */
    public boolean mo138687h() {
        return this.f132228b.get().length != 0;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: i */
    public boolean mo138688i() {
        return NotificationLite.isError(this.f132227a.get());
    }

    /* renamed from: k */
    public boolean m138754k(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f132228b.get();
            if (aVarArr == f132226j) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!C0959k.m1530a(this.f132228b, aVarArr, aVarArr2));
        return true;
    }

    @InterfaceC38910f
    /* renamed from: n */
    public T m138755n() {
        Object obj = this.f132227a.get();
        if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            return null;
        }
        return (T) NotificationLite.getValue(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /* renamed from: o */
    public Object[] m138756o() {
        Object[] objArr = f132224h;
        Object[] objArrM138757p = m138757p(objArr);
        return objArrM138757p == objArr ? new Object[0] : objArrM138757p;
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        if (C0959k.m1530a(this.f132232f, null, ExceptionHelper.f132029a)) {
            Object objComplete = NotificationLite.complete();
            for (a<T> aVar : m138762u(objComplete)) {
                aVar.m138765c(objComplete, this.f132233g);
            }
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!C0959k.m1530a(this.f132232f, null, th2)) {
            C41128a.m166350Y(th2);
            return;
        }
        Object objError = NotificationLite.error(th2);
        for (a<T> aVar : m138762u(objError)) {
            aVar.m138765c(objError, this.f132233g);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        C34394a.m138170g(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132232f.get() != null) {
            return;
        }
        Object next = NotificationLite.next(t11);
        m138760s(next);
        for (a<T> aVar : this.f132228b.get()) {
            aVar.m138765c(next, this.f132233g);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (this.f132232f.get() != null) {
            interfaceC34340b.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /* renamed from: p */
    public T[] m138757p(T[] tArr) {
        Object obj = this.f132227a.get();
        if (obj == null || NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            if (tArr.length != 0) {
                tArr[0] = 0;
            }
            return tArr;
        }
        Object value = NotificationLite.getValue(obj);
        if (tArr.length == 0) {
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
            tArr2[0] = value;
            return tArr2;
        }
        tArr[0] = value;
        if (tArr.length != 1) {
            tArr[1] = 0;
        }
        return tArr;
    }

    /* renamed from: q */
    public boolean m138758q() {
        Object obj = this.f132227a.get();
        return (obj == null || NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) ? false : true;
    }

    /* renamed from: r */
    public void m138759r(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f132228b.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (aVarArr[i11] == aVar) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = f132225i;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i11);
                System.arraycopy(aVarArr, i11 + 1, aVarArr3, i11, (length - i11) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!C0959k.m1530a(this.f132228b, aVarArr, aVarArr2));
    }

    /* renamed from: s */
    public void m138760s(Object obj) {
        this.f132231e.lock();
        this.f132233g++;
        this.f132227a.lazySet(obj);
        this.f132231e.unlock();
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        a<T> aVar = new a<>(interfaceC34352g0, this);
        interfaceC34352g0.onSubscribe(aVar);
        if (m138754k(aVar)) {
            if (aVar.f132240g) {
                m138759r(aVar);
                return;
            } else {
                aVar.m138763a();
                return;
            }
        }
        Throwable th2 = this.f132232f.get();
        if (th2 == ExceptionHelper.f132029a) {
            interfaceC34352g0.onComplete();
        } else {
            interfaceC34352g0.onError(th2);
        }
    }

    /* renamed from: t */
    public int m138761t() {
        return this.f132228b.get().length;
    }

    /* renamed from: u */
    public a<T>[] m138762u(Object obj) {
        AtomicReference<a<T>[]> atomicReference = this.f132228b;
        a<T>[] aVarArr = f132226j;
        a<T>[] andSet = atomicReference.getAndSet(aVarArr);
        if (andSet != aVarArr) {
            m138760s(obj);
        }
        return andSet;
    }

    public C34868a(T t11) {
        this();
        this.f132227a.lazySet(C34394a.m138170g(t11, "defaultValue is null"));
    }
}
