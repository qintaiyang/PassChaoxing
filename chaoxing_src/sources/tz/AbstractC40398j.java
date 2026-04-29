package tz;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC40398j implements Cloneable {

    /* renamed from: a */
    public float f147207a;

    /* renamed from: b */
    public Class f147208b;

    /* renamed from: c */
    public Interpolator f147209c = null;

    /* renamed from: d */
    public boolean f147210d = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.j$a */
    public static class a extends AbstractC40398j {

        /* renamed from: e */
        public float f147211e;

        public a(float f11, float f12) {
            this.f147207a = f11;
            this.f147211e = f12;
            this.f147208b = Float.TYPE;
            this.f147210d = true;
        }

        @Override // tz.AbstractC40398j
        /* renamed from: e */
        public Object mo164087e() {
            return Float.valueOf(this.f147211e);
        }

        @Override // tz.AbstractC40398j
        /* renamed from: q */
        public void mo164091q(Object obj) {
            if (obj == null || obj.getClass() != Float.class) {
                return;
            }
            this.f147211e = ((Float) obj).floatValue();
            this.f147210d = true;
        }

        @Override // tz.AbstractC40398j
        /* renamed from: r, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a(m164084b(), this.f147211e);
            aVar.m164090p(m164085c());
            return aVar;
        }

        /* renamed from: s */
        public float m164093s() {
            return this.f147211e;
        }

        public a(float f11) {
            this.f147207a = f11;
            this.f147208b = Float.TYPE;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.j$b */
    public static class b extends AbstractC40398j {

        /* renamed from: e */
        public int f147212e;

        public b(float f11, int i11) {
            this.f147207a = f11;
            this.f147212e = i11;
            this.f147208b = Integer.TYPE;
            this.f147210d = true;
        }

        @Override // tz.AbstractC40398j
        /* renamed from: e */
        public Object mo164087e() {
            return Integer.valueOf(this.f147212e);
        }

        @Override // tz.AbstractC40398j
        /* renamed from: q */
        public void mo164091q(Object obj) {
            if (obj == null || obj.getClass() != Integer.class) {
                return;
            }
            this.f147212e = ((Integer) obj).intValue();
            this.f147210d = true;
        }

        @Override // tz.AbstractC40398j
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public b clone() {
            b bVar = new b(m164084b(), this.f147212e);
            bVar.m164090p(m164085c());
            return bVar;
        }

        /* renamed from: s */
        public int m164095s() {
            return this.f147212e;
        }

        public b(float f11) {
            this.f147207a = f11;
            this.f147208b = Integer.TYPE;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.j$c */
    public static class c extends AbstractC40398j {

        /* renamed from: e */
        public Object f147213e;

        @Override // tz.AbstractC40398j
        /* renamed from: e */
        public Object mo164087e() {
            return this.f147213e;
        }

        @Override // tz.AbstractC40398j
        /* renamed from: q */
        public void mo164091q(Object obj) {
            this.f147213e = obj;
            this.f147210d = obj != null;
        }

        @Override // tz.AbstractC40398j
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public c clone() {
            c cVar = new c(m164084b(), this.f147213e);
            cVar.m164090p(m164085c());
            return cVar;
        }

        public c(float f11, Object obj) {
            boolean z11;
            Class<?> cls;
            this.f147207a = f11;
            this.f147213e = obj;
            if (obj != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f147210d = z11;
            if (z11) {
                cls = obj.getClass();
            } else {
                cls = Object.class;
            }
            this.f147208b = cls;
        }
    }

    @Override // 
    /* renamed from: a */
    public abstract AbstractC40398j clone();

    /* renamed from: e */
    public abstract Object mo164087e();

    /* renamed from: q */
    public abstract void mo164091q(Object obj);

    /* renamed from: g */
    public static AbstractC40398j m164077g(float f11) {
        return new a(f11);
    }

    /* renamed from: j */
    public static AbstractC40398j m164078j(float f11, float f12) {
        return new a(f11, f12);
    }

    /* renamed from: k */
    public static AbstractC40398j m164079k(float f11) {
        return new b(f11);
    }

    /* renamed from: l */
    public static AbstractC40398j m164080l(float f11, int i11) {
        return new b(f11, i11);
    }

    /* renamed from: m */
    public static AbstractC40398j m164081m(float f11) {
        return new c(f11, null);
    }

    /* renamed from: n */
    public static AbstractC40398j m164082n(float f11, Object obj) {
        return new c(f11, obj);
    }

    /* renamed from: b */
    public float m164084b() {
        return this.f147207a;
    }

    /* renamed from: c */
    public Interpolator m164085c() {
        return this.f147209c;
    }

    /* renamed from: d */
    public Class m164086d() {
        return this.f147208b;
    }

    /* renamed from: f */
    public boolean m164088f() {
        return this.f147210d;
    }

    /* renamed from: o */
    public void m164089o(float f11) {
        this.f147207a = f11;
    }

    /* renamed from: p */
    public void m164090p(Interpolator interpolator) {
        this.f147209c = interpolator;
    }
}
