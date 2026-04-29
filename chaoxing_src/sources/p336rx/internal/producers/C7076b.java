package p336rx.internal.producers;

import java.util.ArrayList;
import java.util.List;
import p336rx.AbstractC7140l;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.internal.operators.C6946a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.producers.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7076b<T> implements InterfaceC6888g, InterfaceC6848f<T> {

    /* renamed from: j */
    public static final InterfaceC6888g f22135j = new a();

    /* renamed from: a */
    public final AbstractC7140l<? super T> f22136a;

    /* renamed from: b */
    public boolean f22137b;

    /* renamed from: c */
    public List<T> f22138c;

    /* renamed from: d */
    public InterfaceC6888g f22139d;

    /* renamed from: e */
    public long f22140e;

    /* renamed from: f */
    public long f22141f;

    /* renamed from: g */
    public InterfaceC6888g f22142g;

    /* renamed from: h */
    public Object f22143h;

    /* renamed from: i */
    public volatile boolean f22144i;

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        synchronized (this) {
            try {
                if (this.f22137b) {
                    this.f22143h = Boolean.TRUE;
                } else {
                    this.f22137b = true;
                    this.f22136a.onCompleted();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        boolean z9;
        synchronized (this) {
            try {
                if (this.f22137b) {
                    this.f22143h = th;
                    z9 = false;
                } else {
                    this.f22137b = true;
                    z9 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z9) {
            this.f22136a.onError(th);
        } else {
            this.f22144i = true;
        }
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        synchronized (this) {
            try {
                if (this.f22137b) {
                    List arrayList = this.f22138c;
                    if (arrayList == null) {
                        arrayList = new ArrayList(4);
                        this.f22138c = arrayList;
                    }
                    arrayList.add(t9);
                    return;
                }
                this.f22137b = true;
                try {
                    this.f22136a.onNext(t9);
                    long j9 = this.f22140e;
                    if (j9 != Long.MAX_VALUE) {
                        this.f22140e = j9 - 1;
                    }
                    m23622a();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f22137b = false;
                        throw th;
                    }
                }
            } finally {
            }
        }
    }

    public void setProducer(InterfaceC6888g interfaceC6888g) {
        synchronized (this) {
            try {
                if (this.f22137b) {
                    if (interfaceC6888g == null) {
                        interfaceC6888g = f22135j;
                    }
                    this.f22142g = interfaceC6888g;
                    return;
                }
                this.f22137b = true;
                this.f22139d = interfaceC6888g;
                long j9 = this.f22140e;
                try {
                    m23622a();
                    if (interfaceC6888g == null || j9 == 0) {
                        return;
                    }
                    interfaceC6888g.request(j9);
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f22137b = false;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x0009, code lost:
    
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m23622a() {
        long j9;
        InterfaceC6888g interfaceC6888g;
        Object obj;
        List<T> list;
        boolean z9;
        boolean z10;
        long size;
        AbstractC7140l<? super T> abstractC7140l = this.f22136a;
        InterfaceC6888g interfaceC6888g2 = null;
        long jM23292a = 0;
        while (true) {
            synchronized (this) {
                try {
                    j9 = this.f22141f;
                    interfaceC6888g = this.f22142g;
                    obj = this.f22143h;
                    list = this.f22138c;
                    z9 = true;
                    if (j9 == 0 && interfaceC6888g == null && list == null && obj == null) {
                        this.f22137b = false;
                        z10 = true;
                    } else {
                        this.f22141f = 0L;
                        this.f22142g = null;
                        this.f22138c = null;
                        this.f22143h = null;
                        z10 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z10) {
                if (jM23292a == 0 || interfaceC6888g2 == null) {
                    return;
                }
                interfaceC6888g2.request(jM23292a);
                return;
            }
            if (list != null && !list.isEmpty()) {
                z9 = false;
            }
            if (obj != null) {
                if (obj != Boolean.TRUE) {
                    abstractC7140l.onError((Throwable) obj);
                    return;
                } else if (z9) {
                    abstractC7140l.onCompleted();
                    return;
                }
            }
            if (list != null) {
                for (T t9 : list) {
                    if (abstractC7140l.isUnsubscribed()) {
                        return;
                    }
                    if (this.f22144i) {
                        break;
                    }
                    try {
                        abstractC7140l.onNext(t9);
                    } catch (Throwable th2) {
                        C6847a.m22958g(th2, abstractC7140l, t9);
                        return;
                    }
                }
                size = list.size();
            } else {
                size = 0;
            }
            long j10 = this.f22140e;
            if (j10 != Long.MAX_VALUE) {
                if (j9 != 0) {
                    j10 += j9;
                    if (j10 < 0) {
                        j10 = Long.MAX_VALUE;
                    }
                }
                if (size != 0 && j10 != Long.MAX_VALUE) {
                    j10 -= size;
                    if (j10 < 0) {
                        throw new IllegalStateException("More produced than requested");
                    }
                }
                this.f22140e = j10;
            }
            if (interfaceC6888g == null) {
                interfaceC6888g = this.f22139d;
                if (interfaceC6888g != null && j9 != 0) {
                    jM23292a = C6946a.m23292a(jM23292a, j9);
                    interfaceC6888g2 = interfaceC6888g;
                }
            } else if (interfaceC6888g == f22135j) {
                this.f22139d = null;
            } else {
                this.f22139d = interfaceC6888g;
                if (j10 != 0) {
                    jM23292a = C6946a.m23292a(jM23292a, j10);
                    interfaceC6888g2 = interfaceC6888g;
                }
            }
        }
    }

    @Override // p336rx.InterfaceC6888g
    public void request(long j9) {
        if (j9 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j9 == 0) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f22137b) {
                    this.f22141f += j9;
                    return;
                }
                this.f22137b = true;
                InterfaceC6888g interfaceC6888g = this.f22139d;
                try {
                    long j10 = this.f22140e + j9;
                    if (j10 < 0) {
                        j10 = Long.MAX_VALUE;
                    }
                    this.f22140e = j10;
                    m23622a();
                    if (interfaceC6888g != null) {
                        interfaceC6888g.request(j9);
                    }
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f22137b = false;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C7076b(AbstractC7140l<? super T> abstractC7140l) {
        this.f22136a = abstractC7140l;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.producers.b$a */
    public static class a implements InterfaceC6888g {
        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
        }
    }
}
