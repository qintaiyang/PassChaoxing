package e90;

import p933rx.InterfaceC39631f;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.OnErrorThrowable;
import p933rx.internal.operators.NotificationLite;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C32790f<T> implements InterfaceC39631f<T> {

    /* renamed from: a */
    public final InterfaceC39631f<? super T> f126394a;

    /* renamed from: b */
    public boolean f126395b;

    /* renamed from: c */
    public volatile boolean f126396c;

    /* renamed from: d */
    public a f126397d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.f$a */
    public static final class a {

        /* renamed from: a */
        public Object[] f126398a;

        /* renamed from: b */
        public int f126399b;

        /* renamed from: a */
        public void m133285a(Object obj) {
            int i11 = this.f126399b;
            Object[] objArr = this.f126398a;
            if (objArr == null) {
                objArr = new Object[16];
                this.f126398a = objArr;
            } else if (i11 == objArr.length) {
                Object[] objArr2 = new Object[(i11 >> 2) + i11];
                System.arraycopy(objArr, 0, objArr2, 0, i11);
                this.f126398a = objArr2;
                objArr = objArr2;
            }
            objArr[i11] = obj;
            this.f126399b = i11 + 1;
        }
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        if (this.f126396c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f126396c) {
                    return;
                }
                this.f126396c = true;
                if (!this.f126395b) {
                    this.f126395b = true;
                    this.f126394a.onCompleted();
                    return;
                }
                a aVar = this.f126397d;
                if (aVar == null) {
                    aVar = new a();
                    this.f126397d = aVar;
                }
                aVar.m133285a(NotificationLite.m161588b());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x002f, code lost:
    
        continue;
     */
    @Override // p933rx.InterfaceC39631f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onNext(T t11) {
        if (this.f126396c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f126396c) {
                    return;
                }
                if (this.f126395b) {
                    a aVar = this.f126397d;
                    if (aVar == null) {
                        aVar = new a();
                        this.f126397d = aVar;
                    }
                    aVar.m133285a(NotificationLite.m161596j(t11));
                    return;
                }
                this.f126395b = true;
                try {
                    this.f126394a.onNext(t11);
                    while (true) {
                        synchronized (this) {
                            try {
                                a aVar2 = this.f126397d;
                                if (aVar2 == null) {
                                    this.f126395b = false;
                                    return;
                                }
                                this.f126397d = null;
                                for (Object obj : aVar2.f126398a) {
                                    if (obj == null) {
                                        break;
                                    }
                                    try {
                                        if (NotificationLite.m161587a(this.f126394a, obj)) {
                                            this.f126396c = true;
                                            return;
                                        }
                                    } catch (Throwable th2) {
                                        this.f126396c = true;
                                        C39630a.m161402e(th2);
                                        this.f126394a.onError(OnErrorThrowable.addValueAsLastCause(th2, t11));
                                        return;
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                } catch (Throwable th3) {
                    this.f126396c = true;
                    C39630a.m161404g(th3, this.f126394a, t11);
                }
            } finally {
            }
        }
    }

    public C32790f(InterfaceC39631f<? super T> interfaceC39631f) {
        this.f126394a = interfaceC39631f;
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        C39630a.m161402e(th2);
        if (this.f126396c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f126396c) {
                    return;
                }
                this.f126396c = true;
                if (this.f126395b) {
                    a aVar = this.f126397d;
                    if (aVar == null) {
                        aVar = new a();
                        this.f126397d = aVar;
                    }
                    aVar.m133285a(NotificationLite.m161589c(th2));
                    return;
                }
                this.f126395b = true;
                this.f126394a.onError(th2);
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
