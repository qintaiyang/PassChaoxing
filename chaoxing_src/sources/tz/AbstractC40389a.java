package tz;

import android.view.animation.Interpolator;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC40389a implements Cloneable {

    /* renamed from: a */
    public ArrayList<a> f147152a = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.a$a */
    public interface a {
        /* renamed from: a */
        void mo120736a(AbstractC40389a abstractC40389a);

        /* renamed from: b */
        void mo120737b(AbstractC40389a abstractC40389a);

        /* renamed from: c */
        void mo120738c(AbstractC40389a abstractC40389a);

        /* renamed from: e */
        void mo120740e(AbstractC40389a abstractC40389a);
    }

    /* renamed from: d */
    public abstract long mo164029d();

    /* renamed from: f */
    public abstract long mo164031f();

    /* renamed from: g */
    public abstract boolean mo164032g();

    /* renamed from: m */
    public abstract AbstractC40389a mo164036m(long j11);

    /* renamed from: n */
    public abstract void mo164037n(Interpolator interpolator);

    /* renamed from: o */
    public abstract void mo164038o(long j11);

    /* renamed from: a */
    public void m164026a(a aVar) {
        if (this.f147152a == null) {
            this.f147152a = new ArrayList<>();
        }
        this.f147152a.add(aVar);
    }

    /* renamed from: e */
    public ArrayList<a> m164030e() {
        return this.f147152a;
    }

    /* renamed from: k */
    public void m164034k() {
        ArrayList<a> arrayList = this.f147152a;
        if (arrayList != null) {
            arrayList.clear();
            this.f147152a = null;
        }
    }

    /* renamed from: l */
    public void m164035l(a aVar) {
        ArrayList<a> arrayList = this.f147152a;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(aVar);
        if (this.f147152a.size() == 0) {
            this.f147152a = null;
        }
    }

    @Override // 
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC40389a clone() {
        try {
            AbstractC40389a abstractC40389a = (AbstractC40389a) super.clone();
            ArrayList<a> arrayList = this.f147152a;
            if (arrayList != null) {
                abstractC40389a.f147152a = new ArrayList<>();
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    abstractC40389a.f147152a.add(arrayList.get(i11));
                }
            }
            return abstractC40389a;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    /* renamed from: j */
    public boolean mo164033j() {
        return mo164032g();
    }

    /* renamed from: c */
    public void mo164028c() {
    }

    public void cancel() {
    }

    /* renamed from: q */
    public void mo164040q() {
    }

    /* renamed from: r */
    public void mo164041r() {
    }

    /* renamed from: s */
    public void mo164042s() {
    }

    /* renamed from: p */
    public void mo164039p(Object obj) {
    }
}
