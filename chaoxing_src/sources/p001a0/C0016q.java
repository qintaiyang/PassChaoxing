package p001a0;

import androidx.annotation.Nullable;
import java.util.Collections;
import p669j0.C34998a;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0016q<K, A> extends AbstractC0000a<K, A> {

    /* renamed from: i */
    public final A f81i;

    public C0016q(C35007j<A> c35007j) {
        this(c35007j, null);
    }

    public C0016q(C35007j<A> c35007j, @Nullable A a11) {
        super(Collections.EMPTY_LIST);
        m30n(c35007j);
        this.f81i = a11;
    }

    @Override // p001a0.AbstractC0000a
    /* renamed from: c */
    public float mo19c() {
        return 1.0f;
    }

    @Override // p001a0.AbstractC0000a
    /* renamed from: h */
    public A mo24h() {
        C35007j<A> c35007j = this.f22e;
        A a11 = this.f81i;
        return c35007j.m139016b(0.0f, 0.0f, a11, a11, m22f(), m22f(), m22f());
    }

    @Override // p001a0.AbstractC0000a
    /* renamed from: k */
    public void mo27k() {
        if (this.f22e != null) {
            super.mo27k();
        }
    }

    @Override // p001a0.AbstractC0000a
    /* renamed from: m */
    public void mo29m(float f11) {
        this.f21d = f11;
    }

    @Override // p001a0.AbstractC0000a
    /* renamed from: i */
    public A mo25i(C34998a<K> c34998a, float f11) {
        return mo24h();
    }
}
