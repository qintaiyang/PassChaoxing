package p001a0;

import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3665e;
import java.util.ArrayList;
import java.util.List;
import p669j0.C34998a;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC0000a<K, A> {

    /* renamed from: c */
    public final d<K> f20c;

    /* renamed from: e */
    @Nullable
    public C35007j<A> f22e;

    /* renamed from: a */
    public final List<b> f18a = new ArrayList(1);

    /* renamed from: b */
    public boolean f19b = false;

    /* renamed from: d */
    public float f21d = 0.0f;

    /* renamed from: f */
    @Nullable
    public A f23f = null;

    /* renamed from: g */
    public float f24g = -1.0f;

    /* renamed from: h */
    public float f25h = -1.0f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a0.a$b */
    public interface b {
        /* renamed from: e */
        void mo31e();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a0.a$c */
    public static final class c<T> implements d<T> {
        public c() {
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: b */
        public float mo33b() {
            return 0.0f;
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: d */
        public boolean mo35d(float f11) {
            return false;
        }

        @Override // p001a0.AbstractC0000a.d
        public boolean isEmpty() {
            return true;
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: a */
        public C34998a<T> mo32a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: c */
        public boolean mo34c(float f11) {
            throw new IllegalStateException("not implemented");
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: e */
        public float mo36e() {
            return 1.0f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a0.a$d */
    public interface d<T> {
        /* renamed from: a */
        C34998a<T> mo32a();

        @FloatRange(from = 0.0d, m969to = 1.0d)
        /* renamed from: b */
        float mo33b();

        /* renamed from: c */
        boolean mo34c(float f11);

        /* renamed from: d */
        boolean mo35d(float f11);

        @FloatRange(from = 0.0d, m969to = 1.0d)
        /* renamed from: e */
        float mo36e();

        boolean isEmpty();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a0.a$e */
    public static final class e<T> implements d<T> {

        /* renamed from: a */
        public final List<? extends C34998a<T>> f26a;

        /* renamed from: c */
        public C34998a<T> f28c = null;

        /* renamed from: d */
        public float f29d = -1.0f;

        /* renamed from: b */
        @NonNull
        public C34998a<T> f27b = m37f(0.0f);

        @Override // p001a0.AbstractC0000a.d
        public boolean isEmpty() {
            return false;
        }

        @Override // p001a0.AbstractC0000a.d
        @NonNull
        /* renamed from: a */
        public C34998a<T> mo32a() {
            return this.f27b;
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: b */
        public float mo33b() {
            return this.f26a.get(0).m138994e();
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: c */
        public boolean mo34c(float f11) {
            C34998a<T> c34998a = this.f28c;
            C34998a<T> c34998a2 = this.f27b;
            if (c34998a == c34998a2 && this.f29d == f11) {
                return true;
            }
            this.f28c = c34998a2;
            this.f29d = f11;
            return false;
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: d */
        public boolean mo35d(float f11) {
            if (this.f27b.m138990a(f11)) {
                return !this.f27b.m138997h();
            }
            this.f27b = m37f(f11);
            return true;
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: e */
        public float mo36e() {
            return this.f26a.get(r0.size() - 1).m138991b();
        }

        /* renamed from: f */
        public final C34998a<T> m37f(float f11) {
            List<? extends C34998a<T>> list = this.f26a;
            C34998a<T> c34998a = list.get(list.size() - 1);
            if (f11 >= c34998a.m138994e()) {
                return c34998a;
            }
            for (int size = this.f26a.size() - 2; size >= 1; size--) {
                C34998a<T> c34998a2 = this.f26a.get(size);
                if (this.f27b != c34998a2 && c34998a2.m138990a(f11)) {
                    return c34998a2;
                }
            }
            return this.f26a.get(0);
        }

        public e(List<? extends C34998a<T>> list) {
            this.f26a = list;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a0.a$f */
    public static final class f<T> implements d<T> {

        /* renamed from: a */
        @NonNull
        public final C34998a<T> f30a;

        /* renamed from: b */
        public float f31b = -1.0f;

        @Override // p001a0.AbstractC0000a.d
        public boolean isEmpty() {
            return false;
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: a */
        public C34998a<T> mo32a() {
            return this.f30a;
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: b */
        public float mo33b() {
            return this.f30a.m138994e();
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: c */
        public boolean mo34c(float f11) {
            if (this.f31b == f11) {
                return true;
            }
            this.f31b = f11;
            return false;
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: d */
        public boolean mo35d(float f11) {
            return !this.f30a.m138997h();
        }

        @Override // p001a0.AbstractC0000a.d
        /* renamed from: e */
        public float mo36e() {
            return this.f30a.m138991b();
        }

        public f(List<? extends C34998a<T>> list) {
            this.f30a = list.get(0);
        }
    }

    /* renamed from: i */
    public abstract A mo25i(C34998a<K> c34998a, float f11);

    /* renamed from: k */
    public void mo27k() {
        for (int i11 = 0; i11 < this.f18a.size(); i11++) {
            this.f18a.get(i11).mo31e();
        }
    }

    /* renamed from: l */
    public void m28l() {
        this.f19b = true;
    }

    /* renamed from: a */
    public void m17a(b bVar) {
        this.f18a.add(bVar);
    }

    /* renamed from: b */
    public C34998a<K> m18b() {
        C3665e.m9360a("BaseKeyframeAnimation#getCurrentKeyframe");
        C34998a<K> c34998aMo32a = this.f20c.mo32a();
        C3665e.m9361b("BaseKeyframeAnimation#getCurrentKeyframe");
        return c34998aMo32a;
    }

    @FloatRange(from = 0.0d, m969to = 1.0d)
    /* renamed from: c */
    public float mo19c() {
        if (this.f25h == -1.0f) {
            this.f25h = this.f20c.mo36e();
        }
        return this.f25h;
    }

    /* renamed from: e */
    public float m21e() {
        if (this.f19b) {
            return 0.0f;
        }
        C34998a<K> c34998aM18b = m18b();
        if (c34998aM18b.m138997h()) {
            return 0.0f;
        }
        return (this.f21d - c34998aM18b.m138994e()) / (c34998aM18b.m138991b() - c34998aM18b.m138994e());
    }

    /* renamed from: f */
    public float m22f() {
        return this.f21d;
    }

    @FloatRange(from = 0.0d, m969to = 1.0d)
    /* renamed from: g */
    public final float m23g() {
        if (this.f24g == -1.0f) {
            this.f24g = this.f20c.mo33b();
        }
        return this.f24g;
    }

    /* renamed from: j */
    public A mo26j(C34998a<K> c34998a, float f11, float f12, float f13) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* renamed from: m */
    public void mo29m(@FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        if (this.f20c.isEmpty()) {
            return;
        }
        if (f11 < m23g()) {
            f11 = m23g();
        } else if (f11 > mo19c()) {
            f11 = mo19c();
        }
        if (f11 == this.f21d) {
            return;
        }
        this.f21d = f11;
        if (this.f20c.mo35d(f11)) {
            mo27k();
        }
    }

    /* renamed from: n */
    public void m30n(@Nullable C35007j<A> c35007j) {
        C35007j<A> c35007j2 = this.f22e;
        if (c35007j2 != null) {
            c35007j2.m139017c(null);
        }
        this.f22e = c35007j;
        if (c35007j != null) {
            c35007j.m139017c(this);
        }
    }

    public AbstractC0000a(List<? extends C34998a<K>> list) {
        this.f20c = m16o(list);
    }

    /* renamed from: o */
    public static <T> d<T> m16o(List<? extends C34998a<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        if (list.size() == 1) {
            return new f(list);
        }
        return new e(list);
    }

    /* renamed from: d */
    public float m20d() {
        C34998a<K> c34998aM18b = m18b();
        if (c34998aM18b != null && !c34998aM18b.m138997h()) {
            return c34998aM18b.f132436d.getInterpolation(m21e());
        }
        return 0.0f;
    }

    /* renamed from: h */
    public A mo24h() {
        A aMo25i;
        float fM21e = m21e();
        if (this.f22e == null && this.f20c.mo34c(fM21e)) {
            return this.f23f;
        }
        C34998a<K> c34998aM18b = m18b();
        Interpolator interpolator = c34998aM18b.f132437e;
        if (interpolator != null && c34998aM18b.f132438f != null) {
            aMo25i = mo26j(c34998aM18b, fM21e, interpolator.getInterpolation(fM21e), c34998aM18b.f132438f.getInterpolation(fM21e));
        } else {
            aMo25i = mo25i(c34998aM18b, m20d());
        }
        this.f23f = aMo25i;
        return aMo25i;
    }
}
