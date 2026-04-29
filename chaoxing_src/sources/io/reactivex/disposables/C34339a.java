package io.reactivex.disposables;

import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.util.C34815k;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import p40.InterfaceC38909e;
import s40.InterfaceC39988a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.disposables.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34339a implements InterfaceC34340b, InterfaceC39988a {

    /* renamed from: a */
    public C34815k<InterfaceC34340b> f129846a;

    /* renamed from: b */
    public volatile boolean f129847b;

    public C34339a() {
    }

    public C34339a(@InterfaceC38909e InterfaceC34340b... interfaceC34340bArr) {
        C34394a.m138170g(interfaceC34340bArr, "disposables is null");
        this.f129846a = new C34815k<>(interfaceC34340bArr.length + 1);
        for (InterfaceC34340b interfaceC34340b : interfaceC34340bArr) {
            C34394a.m138170g(interfaceC34340b, "A Disposable in the disposables array is null");
            this.f129846a.m138481a(interfaceC34340b);
        }
    }

    @Override // s40.InterfaceC39988a
    /* renamed from: b */
    public boolean mo137939b(@InterfaceC38909e InterfaceC34340b interfaceC34340b) {
        C34394a.m138170g(interfaceC34340b, "disposables is null");
        if (this.f129847b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f129847b) {
                    return false;
                }
                C34815k<InterfaceC34340b> c34815k = this.f129846a;
                if (c34815k != null && c34815k.m138484e(interfaceC34340b)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // s40.InterfaceC39988a
    /* renamed from: c */
    public boolean mo137940c(@InterfaceC38909e InterfaceC34340b interfaceC34340b) {
        C34394a.m138170g(interfaceC34340b, "disposable is null");
        if (!this.f129847b) {
            synchronized (this) {
                try {
                    if (!this.f129847b) {
                        C34815k<InterfaceC34340b> c34815k = this.f129846a;
                        if (c34815k == null) {
                            c34815k = new C34815k<>();
                            this.f129846a = c34815k;
                        }
                        c34815k.m138481a(interfaceC34340b);
                        return true;
                    }
                } finally {
                }
            }
        }
        interfaceC34340b.dispose();
        return false;
    }

    /* renamed from: d */
    public boolean m137941d(@InterfaceC38909e InterfaceC34340b... interfaceC34340bArr) {
        C34394a.m138170g(interfaceC34340bArr, "disposables is null");
        if (!this.f129847b) {
            synchronized (this) {
                try {
                    if (!this.f129847b) {
                        C34815k<InterfaceC34340b> c34815k = this.f129846a;
                        if (c34815k == null) {
                            c34815k = new C34815k<>(interfaceC34340bArr.length + 1);
                            this.f129846a = c34815k;
                        }
                        for (InterfaceC34340b interfaceC34340b : interfaceC34340bArr) {
                            C34394a.m138170g(interfaceC34340b, "A Disposable in the disposables array is null");
                            c34815k.m138481a(interfaceC34340b);
                        }
                        return true;
                    }
                } finally {
                }
            }
        }
        for (InterfaceC34340b interfaceC34340b2 : interfaceC34340bArr) {
            interfaceC34340b2.dispose();
        }
        return false;
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        if (this.f129847b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f129847b) {
                    return;
                }
                this.f129847b = true;
                C34815k<InterfaceC34340b> c34815k = this.f129846a;
                this.f129846a = null;
                m137943f(c34815k);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m137942e() {
        if (this.f129847b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f129847b) {
                    return;
                }
                C34815k<InterfaceC34340b> c34815k = this.f129846a;
                this.f129846a = null;
                m137943f(c34815k);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public void m137943f(C34815k<InterfaceC34340b> c34815k) {
        if (c34815k == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : c34815k.m138482b()) {
            if (obj instanceof InterfaceC34340b) {
                try {
                    ((InterfaceC34340b) obj).dispose();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ExceptionHelper.m138447f((Throwable) arrayList.get(0));
        }
    }

    /* renamed from: g */
    public int m137944g() {
        if (this.f129847b) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.f129847b) {
                    return 0;
                }
                C34815k<InterfaceC34340b> c34815k = this.f129846a;
                return c34815k != null ? c34815k.m138486g() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return this.f129847b;
    }

    @Override // s40.InterfaceC39988a
    /* renamed from: a */
    public boolean mo137938a(@InterfaceC38909e InterfaceC34340b interfaceC34340b) {
        if (mo137939b(interfaceC34340b)) {
            interfaceC34340b.dispose();
            return true;
        }
        return false;
    }

    public C34339a(@InterfaceC38909e Iterable<? extends InterfaceC34340b> iterable) {
        C34394a.m138170g(iterable, "disposables is null");
        this.f129846a = new C34815k<>();
        for (InterfaceC34340b interfaceC34340b : iterable) {
            C34394a.m138170g(interfaceC34340b, "A Disposable item in the disposables sequence is null");
            this.f129846a.m138481a(interfaceC34340b);
        }
    }
}
