package e90;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p933rx.InterfaceC39631f;
import p933rx.Notification;
import p933rx.exceptions.CompositeException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: e90.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C32793i<T> implements InterfaceC39631f<T> {

    /* renamed from: e */
    public static final InterfaceC39631f<Object> f126409e = new a();

    /* renamed from: a */
    public final InterfaceC39631f<T> f126410a;

    /* renamed from: b */
    public final List<T> f126411b;

    /* renamed from: c */
    public final List<Throwable> f126412c;

    /* renamed from: d */
    public final List<Notification<T>> f126413d;

    public C32793i(InterfaceC39631f<T> interfaceC39631f) {
        this.f126411b = new ArrayList();
        this.f126412c = new ArrayList();
        this.f126413d = new ArrayList();
        this.f126410a = interfaceC39631f;
    }

    /* renamed from: M */
    public List<T> m133292M() {
        return Collections.unmodifiableList(this.f126411b);
    }

    /* renamed from: a */
    public void m133293a(List<T> list) {
        if (this.f126411b.size() != list.size()) {
            m133295c("Number of items does not match. Provided: " + list.size() + "  Actual: " + this.f126411b.size() + ".\nProvided values: " + list + "\nActual values: " + this.f126411b + "\n");
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            T t11 = list.get(i11);
            T t12 = this.f126411b.get(i11);
            if (t11 == null) {
                if (t12 != null) {
                    m133295c("Value at index: " + i11 + " expected to be [null] but was: [" + t12 + "]\n");
                }
            } else if (!t11.equals(t12)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Value at index: ");
                sb2.append(i11);
                sb2.append(" expected to be [");
                sb2.append(t11);
                sb2.append("] (");
                sb2.append(t11.getClass().getSimpleName());
                sb2.append(") but was: [");
                sb2.append(t12);
                sb2.append("] (");
                sb2.append(t12 != null ? t12.getClass().getSimpleName() : "null");
                sb2.append(")\n");
                m133295c(sb2.toString());
            }
        }
    }

    /* renamed from: b */
    public void m133294b() {
        if (this.f126412c.size() > 1) {
            m133295c("Too many onError events: " + this.f126412c.size());
        }
        if (this.f126413d.size() > 1) {
            m133295c("Too many onCompleted events: " + this.f126413d.size());
        }
        if (this.f126413d.size() == 1 && this.f126412c.size() == 1) {
            m133295c("Received both an onError and onCompleted. Should be one or the other.");
        }
        if (this.f126413d.isEmpty() && this.f126412c.isEmpty()) {
            m133295c("No terminal events received.");
        }
    }

    /* renamed from: c */
    public final void m133295c(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() + 32);
        sb2.append(str);
        sb2.append(" (");
        int size = this.f126413d.size();
        sb2.append(size);
        sb2.append(" completion");
        if (size != 1) {
            sb2.append('s');
        }
        sb2.append(')');
        if (!this.f126412c.isEmpty()) {
            int size2 = this.f126412c.size();
            sb2.append(" (+");
            sb2.append(size2);
            sb2.append(" error");
            if (size2 != 1) {
                sb2.append('s');
            }
            sb2.append(')');
        }
        AssertionError assertionError = new AssertionError(sb2.toString());
        if (this.f126412c.isEmpty()) {
            throw assertionError;
        }
        if (this.f126412c.size() == 1) {
            assertionError.initCause(this.f126412c.get(0));
            throw assertionError;
        }
        assertionError.initCause(new CompositeException(this.f126412c));
        throw assertionError;
    }

    /* renamed from: d */
    public List<Object> m133296d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f126411b);
        arrayList.add(this.f126412c);
        arrayList.add(this.f126413d);
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: e */
    public List<Notification<T>> m133297e() {
        return Collections.unmodifiableList(this.f126413d);
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        this.f126413d.add(Notification.m160856b());
        this.f126410a.onCompleted();
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.f126412c.add(th2);
        this.f126410a.onError(th2);
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f126411b.add(t11);
        this.f126410a.onNext(t11);
    }

    /* renamed from: q */
    public List<Throwable> m133298q() {
        return Collections.unmodifiableList(this.f126412c);
    }

    public C32793i() {
        this.f126411b = new ArrayList();
        this.f126412c = new ArrayList();
        this.f126413d = new ArrayList();
        this.f126410a = (InterfaceC39631f<T>) f126409e;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.i$a */
    public static class a implements InterfaceC39631f<Object> {
        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(Object obj) {
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
        }
    }
}
