package s40;

import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s40.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C39989b implements InterfaceC34340b, InterfaceC39988a {

    /* renamed from: a */
    public List<InterfaceC34340b> f145875a;

    /* renamed from: b */
    public volatile boolean f145876b;

    public C39989b() {
    }

    public C39989b(InterfaceC34340b... interfaceC34340bArr) {
        C34394a.m138170g(interfaceC34340bArr, "resources is null");
        this.f145875a = new LinkedList();
        for (InterfaceC34340b interfaceC34340b : interfaceC34340bArr) {
            C34394a.m138170g(interfaceC34340b, "Disposable item is null");
            this.f145875a.add(interfaceC34340b);
        }
    }

    @Override // s40.InterfaceC39988a
    /* renamed from: b */
    public boolean mo137939b(InterfaceC34340b interfaceC34340b) {
        C34394a.m138170g(interfaceC34340b, "Disposable item is null");
        if (this.f145876b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f145876b) {
                    return false;
                }
                List<InterfaceC34340b> list = this.f145875a;
                if (list != null && list.remove(interfaceC34340b)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // s40.InterfaceC39988a
    /* renamed from: c */
    public boolean mo137940c(InterfaceC34340b interfaceC34340b) {
        C34394a.m138170g(interfaceC34340b, "d is null");
        if (!this.f145876b) {
            synchronized (this) {
                try {
                    if (!this.f145876b) {
                        List linkedList = this.f145875a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f145875a = linkedList;
                        }
                        linkedList.add(interfaceC34340b);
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
    public boolean m162614d(InterfaceC34340b... interfaceC34340bArr) {
        C34394a.m138170g(interfaceC34340bArr, "ds is null");
        if (!this.f145876b) {
            synchronized (this) {
                try {
                    if (!this.f145876b) {
                        List linkedList = this.f145875a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f145875a = linkedList;
                        }
                        for (InterfaceC34340b interfaceC34340b : interfaceC34340bArr) {
                            C34394a.m138170g(interfaceC34340b, "d is null");
                            linkedList.add(interfaceC34340b);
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
        if (this.f145876b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f145876b) {
                    return;
                }
                this.f145876b = true;
                List<InterfaceC34340b> list = this.f145875a;
                this.f145875a = null;
                m162616f(list);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m162615e() {
        if (this.f145876b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f145876b) {
                    return;
                }
                List<InterfaceC34340b> list = this.f145875a;
                this.f145875a = null;
                m162616f(list);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public void m162616f(List<InterfaceC34340b> list) {
        if (list == null) {
            return;
        }
        Iterator<InterfaceC34340b> it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().dispose();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th2);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ExceptionHelper.m138447f((Throwable) arrayList.get(0));
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return this.f145876b;
    }

    @Override // s40.InterfaceC39988a
    /* renamed from: a */
    public boolean mo137938a(InterfaceC34340b interfaceC34340b) {
        if (mo137939b(interfaceC34340b)) {
            interfaceC34340b.dispose();
            return true;
        }
        return false;
    }

    public C39989b(Iterable<? extends InterfaceC34340b> iterable) {
        C34394a.m138170g(iterable, "resources is null");
        this.f145875a = new LinkedList();
        for (InterfaceC34340b interfaceC34340b : iterable) {
            C34394a.m138170g(interfaceC34340b, "Disposable item is null");
            this.f145875a.add(interfaceC34340b);
        }
    }
}
