package p933rx.internal.producers;

import java.util.ArrayList;
import java.util.List;
import p933rx.AbstractC39923l;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.internal.operators.C39729a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.producers.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39859b<T> implements InterfaceC39671g, InterfaceC39631f<T> {

    /* renamed from: j */
    public static final InterfaceC39671g f145359j = new a();

    /* renamed from: a */
    public final AbstractC39923l<? super T> f145360a;

    /* renamed from: b */
    public boolean f145361b;

    /* renamed from: c */
    public List<T> f145362c;

    /* renamed from: d */
    public InterfaceC39671g f145363d;

    /* renamed from: e */
    public long f145364e;

    /* renamed from: f */
    public long f145365f;

    /* renamed from: g */
    public InterfaceC39671g f145366g;

    /* renamed from: h */
    public Object f145367h;

    /* renamed from: i */
    public volatile boolean f145368i;

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        synchronized (this) {
            try {
                if (this.f145361b) {
                    this.f145367h = Boolean.TRUE;
                } else {
                    this.f145361b = true;
                    this.f145360a.onCompleted();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        boolean z11;
        synchronized (this) {
            try {
                if (this.f145361b) {
                    this.f145367h = th2;
                    z11 = false;
                } else {
                    this.f145361b = true;
                    z11 = true;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (z11) {
            this.f145360a.onError(th2);
        } else {
            this.f145368i = true;
        }
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        synchronized (this) {
            try {
                if (this.f145361b) {
                    List arrayList = this.f145362c;
                    if (arrayList == null) {
                        arrayList = new ArrayList(4);
                        this.f145362c = arrayList;
                    }
                    arrayList.add(t11);
                    return;
                }
                this.f145361b = true;
                try {
                    this.f145360a.onNext(t11);
                    long j11 = this.f145364e;
                    if (j11 != Long.MAX_VALUE) {
                        this.f145364e = j11 - 1;
                    }
                    m162068a();
                } catch (Throwable th2) {
                    synchronized (this) {
                        this.f145361b = false;
                        throw th2;
                    }
                }
            } finally {
            }
        }
    }

    public void setProducer(InterfaceC39671g interfaceC39671g) {
        synchronized (this) {
            try {
                if (this.f145361b) {
                    if (interfaceC39671g == null) {
                        interfaceC39671g = f145359j;
                    }
                    this.f145366g = interfaceC39671g;
                    return;
                }
                this.f145361b = true;
                this.f145363d = interfaceC39671g;
                long j11 = this.f145364e;
                try {
                    m162068a();
                    if (interfaceC39671g == null || j11 == 0) {
                        return;
                    }
                    interfaceC39671g.request(j11);
                } catch (Throwable th2) {
                    synchronized (this) {
                        this.f145361b = false;
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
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
    public void m162068a() {
        long j11;
        InterfaceC39671g interfaceC39671g;
        Object obj;
        List<T> list;
        boolean z11;
        boolean z12;
        long size;
        AbstractC39923l<? super T> abstractC39923l = this.f145360a;
        InterfaceC39671g interfaceC39671g2 = null;
        long jM161738a = 0;
        while (true) {
            synchronized (this) {
                try {
                    j11 = this.f145365f;
                    interfaceC39671g = this.f145366g;
                    obj = this.f145367h;
                    list = this.f145362c;
                    z11 = true;
                    if (j11 == 0 && interfaceC39671g == null && list == null && obj == null) {
                        this.f145361b = false;
                        z12 = true;
                    } else {
                        this.f145365f = 0L;
                        this.f145366g = null;
                        this.f145362c = null;
                        this.f145367h = null;
                        z12 = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z12) {
                if (jM161738a == 0 || interfaceC39671g2 == null) {
                    return;
                }
                interfaceC39671g2.request(jM161738a);
                return;
            }
            if (list != null && !list.isEmpty()) {
                z11 = false;
            }
            if (obj != null) {
                if (obj != Boolean.TRUE) {
                    abstractC39923l.onError((Throwable) obj);
                    return;
                } else if (z11) {
                    abstractC39923l.onCompleted();
                    return;
                }
            }
            if (list != null) {
                for (T t11 : list) {
                    if (abstractC39923l.isUnsubscribed()) {
                        return;
                    }
                    if (this.f145368i) {
                        break;
                    }
                    try {
                        abstractC39923l.onNext(t11);
                    } catch (Throwable th3) {
                        C39630a.m161404g(th3, abstractC39923l, t11);
                        return;
                    }
                }
                size = list.size();
            } else {
                size = 0;
            }
            long j12 = this.f145364e;
            if (j12 != Long.MAX_VALUE) {
                if (j11 != 0) {
                    j12 += j11;
                    if (j12 < 0) {
                        j12 = Long.MAX_VALUE;
                    }
                }
                if (size != 0 && j12 != Long.MAX_VALUE) {
                    j12 -= size;
                    if (j12 < 0) {
                        throw new IllegalStateException("More produced than requested");
                    }
                }
                this.f145364e = j12;
            }
            if (interfaceC39671g == null) {
                interfaceC39671g = this.f145363d;
                if (interfaceC39671g != null && j11 != 0) {
                    jM161738a = C39729a.m161738a(jM161738a, j11);
                    interfaceC39671g2 = interfaceC39671g;
                }
            } else if (interfaceC39671g == f145359j) {
                this.f145363d = null;
            } else {
                this.f145363d = interfaceC39671g;
                if (j12 != 0) {
                    jM161738a = C39729a.m161738a(jM161738a, j12);
                    interfaceC39671g2 = interfaceC39671g;
                }
            }
        }
    }

    @Override // p933rx.InterfaceC39671g
    public void request(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j11 == 0) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f145361b) {
                    this.f145365f += j11;
                    return;
                }
                this.f145361b = true;
                InterfaceC39671g interfaceC39671g = this.f145363d;
                try {
                    long j12 = this.f145364e + j11;
                    if (j12 < 0) {
                        j12 = Long.MAX_VALUE;
                    }
                    this.f145364e = j12;
                    m162068a();
                    if (interfaceC39671g != null) {
                        interfaceC39671g.request(j11);
                    }
                } catch (Throwable th2) {
                    synchronized (this) {
                        this.f145361b = false;
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public C39859b(AbstractC39923l<? super T> abstractC39923l) {
        this.f145360a = abstractC39923l;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.producers.b$a */
    public static class a implements InterfaceC39671g {
        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
        }
    }
}
