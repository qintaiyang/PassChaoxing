package kotlinx.coroutines.internal;

import androidx.concurrent.futures.C0995a;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.internal.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37078x<E> {

    /* renamed from: a */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137238a = AtomicReferenceFieldUpdater.newUpdater(C37078x.class, Object.class, "_cur");

    @InterfaceC38939x
    @Nullable
    private volatile Object _cur;

    /* renamed from: a */
    public final boolean m152597a(@NotNull E e11) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137238a;
        while (true) {
            C37080y c37080y = (C37080y) atomicReferenceFieldUpdater.get(this);
            int iM152607a = c37080y.m152607a(e11);
            if (iM152607a == 0) {
                return true;
            }
            if (iM152607a == 1) {
                C0995a.m1537a(f137238a, this, c37080y, c37080y.m152619m());
            } else if (iM152607a == 2) {
                return false;
            }
        }
    }

    /* renamed from: b */
    public final void m152598b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137238a;
        while (true) {
            C37080y c37080y = (C37080y) atomicReferenceFieldUpdater.get(this);
            if (c37080y.m152610d()) {
                return;
            } else {
                C0995a.m1537a(f137238a, this, c37080y, c37080y.m152619m());
            }
        }
    }

    /* renamed from: c */
    public final int m152599c() {
        return ((C37080y) f137238a.get(this)).m152612f();
    }

    /* renamed from: d */
    public final boolean m152600d() {
        return ((C37080y) f137238a.get(this)).m152613g();
    }

    /* renamed from: e */
    public final boolean m152601e() {
        return ((C37080y) f137238a.get(this)).m152614h();
    }

    @NotNull
    /* renamed from: g */
    public final <R> List<R> m152603g(@NotNull InterfaceC39210l<? super E, ? extends R> interfaceC39210l) {
        return ((C37080y) f137238a.get(this)).m152617k(interfaceC39210l);
    }

    @Nullable
    /* renamed from: h */
    public final E m152604h() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137238a;
        while (true) {
            C37080y c37080y = (C37080y) atomicReferenceFieldUpdater.get(this);
            E e11 = (E) c37080y.m152620n();
            if (e11 != C37080y.f137254t) {
                return e11;
            }
            C0995a.m1537a(f137238a, this, c37080y, c37080y.m152619m());
        }
    }

    public C37078x(boolean z11) {
        this._cur = new C37080y(8, z11);
    }

    /* renamed from: f */
    public final void m152602f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }
}
