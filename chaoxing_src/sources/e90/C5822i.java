package e90;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p336rx.InterfaceC6848f;
import p336rx.Notification;
import p336rx.exceptions.CompositeException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: e90.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C5822i<T> implements InterfaceC6848f<T> {

    /* renamed from: e */
    public static final InterfaceC6848f<Object> f18268e = new a();

    /* renamed from: a */
    public final InterfaceC6848f<T> f18269a;

    /* renamed from: b */
    public final List<T> f18270b;

    /* renamed from: c */
    public final List<Throwable> f18271c;

    /* renamed from: d */
    public final List<Notification<T>> f18272d;

    public C5822i(InterfaceC6848f<T> interfaceC6848f) {
        this.f18270b = new ArrayList();
        this.f18271c = new ArrayList();
        this.f18272d = new ArrayList();
        this.f18269a = interfaceC6848f;
    }

    /* renamed from: M */
    public List<T> m19605M() {
        return Collections.unmodifiableList(this.f18270b);
    }

    /* renamed from: a */
    public void m19606a(List<T> list) {
        if (this.f18270b.size() != list.size()) {
            m19608c("Number of items does not match. Provided: " + list.size() + "  Actual: " + this.f18270b.size() + ".\nProvided values: " + list + "\nActual values: " + this.f18270b + "\n");
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            T t9 = list.get(i9);
            T t10 = this.f18270b.get(i9);
            if (t9 == null) {
                if (t10 != null) {
                    m19608c("Value at index: " + i9 + " expected to be [null] but was: [" + t10 + "]\n");
                }
            } else if (!t9.equals(t10)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Value at index: ");
                sb.append(i9);
                sb.append(" expected to be [");
                sb.append(t9);
                sb.append("] (");
                sb.append(t9.getClass().getSimpleName());
                sb.append(") but was: [");
                sb.append(t10);
                sb.append("] (");
                sb.append(t10 != null ? t10.getClass().getSimpleName() : "null");
                sb.append(")\n");
                m19608c(sb.toString());
            }
        }
    }

    /* renamed from: b */
    public void m19607b() {
        if (this.f18271c.size() > 1) {
            m19608c("Too many onError events: " + this.f18271c.size());
        }
        if (this.f18272d.size() > 1) {
            m19608c("Too many onCompleted events: " + this.f18272d.size());
        }
        if (this.f18272d.size() == 1 && this.f18271c.size() == 1) {
            m19608c("Received both an onError and onCompleted. Should be one or the other.");
        }
        if (this.f18272d.isEmpty() && this.f18271c.isEmpty()) {
            m19608c("No terminal events received.");
        }
    }

    /* renamed from: c */
    public final void m19608c(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 32);
        sb.append(str);
        sb.append(" (");
        int size = this.f18272d.size();
        sb.append(size);
        sb.append(" completion");
        if (size != 1) {
            sb.append('s');
        }
        sb.append(')');
        if (!this.f18271c.isEmpty()) {
            int size2 = this.f18271c.size();
            sb.append(" (+");
            sb.append(size2);
            sb.append(" error");
            if (size2 != 1) {
                sb.append('s');
            }
            sb.append(')');
        }
        AssertionError assertionError = new AssertionError(sb.toString());
        if (this.f18271c.isEmpty()) {
            throw assertionError;
        }
        if (this.f18271c.size() == 1) {
            assertionError.initCause(this.f18271c.get(0));
            throw assertionError;
        }
        assertionError.initCause(new CompositeException(this.f18271c));
        throw assertionError;
    }

    /* renamed from: d */
    public List<Object> m19609d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f18270b);
        arrayList.add(this.f18271c);
        arrayList.add(this.f18272d);
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: e */
    public List<Notification<T>> m19610e() {
        return Collections.unmodifiableList(this.f18272d);
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        this.f18272d.add(Notification.m22410b());
        this.f18269a.onCompleted();
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.f18271c.add(th);
        this.f18269a.onError(th);
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f18270b.add(t9);
        this.f18269a.onNext(t9);
    }

    /* renamed from: q */
    public List<Throwable> m19611q() {
        return Collections.unmodifiableList(this.f18271c);
    }

    public C5822i() {
        this.f18270b = new ArrayList();
        this.f18271c = new ArrayList();
        this.f18272d = new ArrayList();
        this.f18269a = (InterfaceC6848f<T>) f18268e;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.i$a */
    public static class a implements InterfaceC6848f<Object> {
        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(Object obj) {
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
        }
    }
}
