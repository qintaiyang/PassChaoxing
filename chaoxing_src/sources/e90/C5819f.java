package e90;

import p336rx.InterfaceC6848f;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.OnErrorThrowable;
import p336rx.internal.operators.NotificationLite;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C5819f<T> implements InterfaceC6848f<T> {

    /* renamed from: a */
    public final InterfaceC6848f<? super T> f18253a;

    /* renamed from: b */
    public boolean f18254b;

    /* renamed from: c */
    public volatile boolean f18255c;

    /* renamed from: d */
    public a f18256d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.f$a */
    public static final class a {

        /* renamed from: a */
        public Object[] f18257a;

        /* renamed from: b */
        public int f18258b;

        /* renamed from: a */
        public void m19598a(Object obj) {
            int i9 = this.f18258b;
            Object[] objArr = this.f18257a;
            if (objArr == null) {
                objArr = new Object[16];
                this.f18257a = objArr;
            } else if (i9 == objArr.length) {
                Object[] objArr2 = new Object[(i9 >> 2) + i9];
                System.arraycopy(objArr, 0, objArr2, 0, i9);
                this.f18257a = objArr2;
                objArr = objArr2;
            }
            objArr[i9] = obj;
            this.f18258b = i9 + 1;
        }
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        if (this.f18255c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f18255c) {
                    return;
                }
                this.f18255c = true;
                if (!this.f18254b) {
                    this.f18254b = true;
                    this.f18253a.onCompleted();
                    return;
                }
                a aVar = this.f18256d;
                if (aVar == null) {
                    aVar = new a();
                    this.f18256d = aVar;
                }
                aVar.m19598a(NotificationLite.m23142b());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x002f, code lost:
    
        continue;
     */
    @Override // p336rx.InterfaceC6848f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onNext(T t9) {
        if (this.f18255c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f18255c) {
                    return;
                }
                if (this.f18254b) {
                    a aVar = this.f18256d;
                    if (aVar == null) {
                        aVar = new a();
                        this.f18256d = aVar;
                    }
                    aVar.m19598a(NotificationLite.m23150j(t9));
                    return;
                }
                this.f18254b = true;
                try {
                    this.f18253a.onNext(t9);
                    while (true) {
                        synchronized (this) {
                            try {
                                a aVar2 = this.f18256d;
                                if (aVar2 == null) {
                                    this.f18254b = false;
                                    return;
                                }
                                this.f18256d = null;
                                for (Object obj : aVar2.f18257a) {
                                    if (obj == null) {
                                        break;
                                    }
                                    try {
                                        if (NotificationLite.m23141a(this.f18253a, obj)) {
                                            this.f18255c = true;
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        this.f18255c = true;
                                        C6847a.m22956e(th);
                                        this.f18253a.onError(OnErrorThrowable.addValueAsLastCause(th, t9));
                                        return;
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                } catch (Throwable th2) {
                    this.f18255c = true;
                    C6847a.m22958g(th2, this.f18253a, t9);
                }
            } finally {
            }
        }
    }

    public C5819f(InterfaceC6848f<? super T> interfaceC6848f) {
        this.f18253a = interfaceC6848f;
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        C6847a.m22956e(th);
        if (this.f18255c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f18255c) {
                    return;
                }
                this.f18255c = true;
                if (this.f18254b) {
                    a aVar = this.f18256d;
                    if (aVar == null) {
                        aVar = new a();
                        this.f18256d = aVar;
                    }
                    aVar.m19598a(NotificationLite.m23143c(th));
                    return;
                }
                this.f18254b = true;
                this.f18253a.onError(th);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
