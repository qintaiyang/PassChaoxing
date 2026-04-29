package tz;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import uz.AbstractC40589a;
import uz.AbstractC40590b;
import uz.AbstractC40591c;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40402n implements Cloneable {

    /* renamed from: k */
    public static final InterfaceC40404p f147239k = new C40396h();

    /* renamed from: l */
    public static final InterfaceC40404p f147240l = new C40394f();

    /* renamed from: m */
    public static Class[] f147241m;

    /* renamed from: n */
    public static Class[] f147242n;

    /* renamed from: o */
    public static Class[] f147243o;

    /* renamed from: p */
    public static final HashMap<Class, HashMap<String, Method>> f147244p;

    /* renamed from: q */
    public static final HashMap<Class, HashMap<String, Method>> f147245q;

    /* renamed from: a */
    public String f147246a;

    /* renamed from: b */
    public AbstractC40591c f147247b;

    /* renamed from: c */
    public Method f147248c;

    /* renamed from: d */
    public Method f147249d;

    /* renamed from: e */
    public Class f147250e;

    /* renamed from: f */
    public C40399k f147251f;

    /* renamed from: g */
    public final ReentrantReadWriteLock f147252g;

    /* renamed from: h */
    public final Object[] f147253h;

    /* renamed from: i */
    public InterfaceC40404p f147254i;

    /* renamed from: j */
    public Object f147255j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.n$b */
    public static class b extends C40402n {

        /* renamed from: r */
        public AbstractC40589a f147256r;

        /* renamed from: s */
        public C40395g f147257s;

        /* renamed from: t */
        public float f147258t;

        public b(String str, C40395g c40395g) {
            super(str);
            this.f147250e = Float.TYPE;
            this.f147251f = c40395g;
            this.f147257s = c40395g;
        }

        @Override // tz.C40402n
        /* renamed from: B */
        public void mo164163B(Class cls) {
            if (this.f147247b != null) {
                return;
            }
            super.mo164163B(cls);
        }

        @Override // tz.C40402n
        /* renamed from: a */
        public void mo164168a(float f11) {
            this.f147258t = this.f147257s.m164073i(f11);
        }

        @Override // tz.C40402n
        /* renamed from: c */
        public Object mo164170c() {
            return Float.valueOf(this.f147258t);
        }

        @Override // tz.C40402n
        /* renamed from: r */
        public void mo164174r(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            AbstractC40589a abstractC40589a = this.f147256r;
            if (abstractC40589a != null) {
                abstractC40589a.mo164123h(obj, this.f147258t);
                return;
            }
            AbstractC40591c abstractC40591c = this.f147247b;
            if (abstractC40591c != null) {
                abstractC40591c.mo165164f(obj, Float.valueOf(this.f147258t));
                return;
            }
            if (this.f147248c != null) {
                try {
                    this.f147253h[0] = Float.valueOf(this.f147258t);
                    this.f147248c.invoke(obj, this.f147253h);
                } catch (IllegalAccessException e11) {
                    Log.e("PropertyValuesHolder", e11.toString());
                } catch (InvocationTargetException e12) {
                    Log.e("PropertyValuesHolder", e12.toString());
                }
            }
        }

        @Override // tz.C40402n
        /* renamed from: G, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public b clone() {
            b bVar = (b) super.clone();
            bVar.f147257s = (C40395g) bVar.f147251f;
            return bVar;
        }

        @Override // tz.C40402n
        /* renamed from: t */
        public void mo164176t(float... fArr) {
            super.mo164176t(fArr);
            this.f147257s = (C40395g) this.f147251f;
        }

        public b(AbstractC40591c abstractC40591c, C40395g c40395g) {
            super(abstractC40591c);
            this.f147250e = Float.TYPE;
            this.f147251f = c40395g;
            this.f147257s = c40395g;
            if (abstractC40591c instanceof AbstractC40589a) {
                this.f147256r = (AbstractC40589a) this.f147247b;
            }
        }

        public b(String str, float... fArr) {
            super(str);
            mo164176t(fArr);
        }

        public b(AbstractC40591c abstractC40591c, float... fArr) {
            super(abstractC40591c);
            mo164176t(fArr);
            if (abstractC40591c instanceof AbstractC40589a) {
                this.f147256r = (AbstractC40589a) this.f147247b;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.n$c */
    public static class c extends C40402n {

        /* renamed from: r */
        public AbstractC40590b f147259r;

        /* renamed from: s */
        public C40397i f147260s;

        /* renamed from: t */
        public int f147261t;

        public c(String str, C40397i c40397i) {
            super(str);
            this.f147250e = Integer.TYPE;
            this.f147251f = c40397i;
            this.f147260s = c40397i;
        }

        @Override // tz.C40402n
        /* renamed from: B */
        public void mo164163B(Class cls) {
            if (this.f147247b != null) {
                return;
            }
            super.mo164163B(cls);
        }

        @Override // tz.C40402n
        /* renamed from: a */
        public void mo164168a(float f11) {
            this.f147261t = this.f147260s.m164076i(f11);
        }

        @Override // tz.C40402n
        /* renamed from: c */
        public Object mo164170c() {
            return Integer.valueOf(this.f147261t);
        }

        @Override // tz.C40402n
        /* renamed from: r */
        public void mo164174r(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            AbstractC40590b abstractC40590b = this.f147259r;
            if (abstractC40590b != null) {
                abstractC40590b.mo164126h(obj, this.f147261t);
                return;
            }
            AbstractC40591c abstractC40591c = this.f147247b;
            if (abstractC40591c != null) {
                abstractC40591c.mo165164f(obj, Integer.valueOf(this.f147261t));
                return;
            }
            if (this.f147248c != null) {
                try {
                    this.f147253h[0] = Integer.valueOf(this.f147261t);
                    this.f147248c.invoke(obj, this.f147253h);
                } catch (IllegalAccessException e11) {
                    Log.e("PropertyValuesHolder", e11.toString());
                } catch (InvocationTargetException e12) {
                    Log.e("PropertyValuesHolder", e12.toString());
                }
            }
        }

        @Override // tz.C40402n
        /* renamed from: G, reason: merged with bridge method [inline-methods] */
        public c clone() {
            c cVar = (c) super.clone();
            cVar.f147260s = (C40397i) cVar.f147251f;
            return cVar;
        }

        @Override // tz.C40402n
        /* renamed from: u */
        public void mo164177u(int... iArr) {
            super.mo164177u(iArr);
            this.f147260s = (C40397i) this.f147251f;
        }

        public c(AbstractC40591c abstractC40591c, C40397i c40397i) {
            super(abstractC40591c);
            this.f147250e = Integer.TYPE;
            this.f147251f = c40397i;
            this.f147260s = c40397i;
            if (abstractC40591c instanceof AbstractC40590b) {
                this.f147259r = (AbstractC40590b) this.f147247b;
            }
        }

        public c(String str, int... iArr) {
            super(str);
            mo164177u(iArr);
        }

        public c(AbstractC40591c abstractC40591c, int... iArr) {
            super(abstractC40591c);
            mo164177u(iArr);
            if (abstractC40591c instanceof AbstractC40590b) {
                this.f147259r = (AbstractC40590b) this.f147247b;
            }
        }
    }

    /* renamed from: v */
    public void m164178v(AbstractC40398j... abstractC40398jArr) {
        int length = abstractC40398jArr.length;
        AbstractC40398j[] abstractC40398jArr2 = new AbstractC40398j[Math.max(length, 2)];
        this.f147250e = abstractC40398jArr[0].m164086d();
        for (int i11 = 0; i11 < length; i11++) {
            abstractC40398jArr2[i11] = abstractC40398jArr[i11];
        }
        this.f147251f = new C40399k(abstractC40398jArr2);
    }

    /* renamed from: w */
    public void m164179w(Object... objArr) {
        this.f147250e = objArr[0].getClass();
        this.f147251f = C40399k.m164100f(objArr);
    }

    static {
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        f147241m = new Class[]{cls, Float.class, cls2, cls3, Double.class, Integer.class};
        f147242n = new Class[]{cls3, Integer.class, cls, cls2, Float.class, Double.class};
        f147243o = new Class[]{cls2, Double.class, cls, cls3, Float.class, Integer.class};
        f147244p = new HashMap<>();
        f147245q = new HashMap<>();
    }

    /* renamed from: d */
    public static String m164153d(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + Character.toUpperCase(str2.charAt(0)) + str2.substring(1);
    }

    /* renamed from: j */
    public static C40402n m164154j(String str, float... fArr) {
        return new b(str, fArr);
    }

    /* renamed from: k */
    public static C40402n m164155k(AbstractC40591c<?, Float> abstractC40591c, float... fArr) {
        return new b(abstractC40591c, fArr);
    }

    /* renamed from: l */
    public static C40402n m164156l(String str, int... iArr) {
        return new c(str, iArr);
    }

    /* renamed from: m */
    public static C40402n m164157m(AbstractC40591c<?, Integer> abstractC40591c, int... iArr) {
        return new c(abstractC40591c, iArr);
    }

    /* renamed from: p */
    public static C40402n m164160p(String str, InterfaceC40404p interfaceC40404p, Object... objArr) {
        C40402n c40402n = new C40402n(str);
        c40402n.m164179w(objArr);
        c40402n.m164175s(interfaceC40404p);
        return c40402n;
    }

    /* renamed from: q */
    public static <V> C40402n m164161q(AbstractC40591c abstractC40591c, InterfaceC40404p<V> interfaceC40404p, V... vArr) {
        C40402n c40402n = new C40402n(abstractC40591c);
        c40402n.m164179w(vArr);
        c40402n.m164175s(interfaceC40404p);
        return c40402n;
    }

    /* renamed from: A */
    public final void m164162A(Class cls) {
        this.f147249d = m164165D(cls, f147245q, C40592d.f148095f, null);
    }

    /* renamed from: B */
    public void mo164163B(Class cls) {
        this.f147248c = m164165D(cls, f147244p, C40592d.f148097h, this.f147250e);
    }

    /* renamed from: C */
    public void m164164C(Object obj) {
        AbstractC40591c abstractC40591c = this.f147247b;
        if (abstractC40591c != null) {
            try {
                abstractC40591c.mo164122a(obj);
                Iterator<AbstractC40398j> it = this.f147251f.f147218e.iterator();
                while (it.hasNext()) {
                    AbstractC40398j next = it.next();
                    if (!next.m164088f()) {
                        next.mo164091q(this.f147247b.mo164122a(obj));
                    }
                }
                return;
            } catch (ClassCastException unused) {
                Log.e("PropertyValuesHolder", "No such property (" + this.f147247b.m165168b() + ") on target object " + obj + ". Trying reflection instead");
                this.f147247b = null;
            }
        }
        Class<?> cls = obj.getClass();
        if (this.f147248c == null) {
            mo164163B(cls);
        }
        Iterator<AbstractC40398j> it2 = this.f147251f.f147218e.iterator();
        while (it2.hasNext()) {
            AbstractC40398j next2 = it2.next();
            if (!next2.m164088f()) {
                if (this.f147249d == null) {
                    m164162A(cls);
                }
                try {
                    next2.mo164091q(this.f147249d.invoke(obj, null));
                } catch (IllegalAccessException e11) {
                    Log.e("PropertyValuesHolder", e11.toString());
                } catch (InvocationTargetException e12) {
                    Log.e("PropertyValuesHolder", e12.toString());
                }
            }
        }
    }

    /* renamed from: D */
    public final Method m164165D(Class cls, HashMap<Class, HashMap<String, Method>> map, String str, Class cls2) {
        try {
            this.f147252g.writeLock().lock();
            HashMap<String, Method> map2 = map.get(cls);
            Method methodM164171e = map2 != null ? map2.get(this.f147246a) : null;
            if (methodM164171e == null) {
                methodM164171e = m164171e(cls, str, cls2);
                if (map2 == null) {
                    map2 = new HashMap<>();
                    map.put(cls, map2);
                }
                map2.put(this.f147246a, methodM164171e);
            }
            this.f147252g.writeLock().unlock();
            return methodM164171e;
        } catch (Throwable th2) {
            this.f147252g.writeLock().unlock();
            throw th2;
        }
    }

    /* renamed from: E */
    public void m164166E(Object obj) {
        m164167F(obj, this.f147251f.f147218e.get(0));
    }

    /* renamed from: F */
    public final void m164167F(Object obj, AbstractC40398j abstractC40398j) {
        AbstractC40591c abstractC40591c = this.f147247b;
        if (abstractC40591c != null) {
            abstractC40398j.mo164091q(abstractC40591c.mo164122a(obj));
        }
        try {
            if (this.f147249d == null) {
                m164162A(obj.getClass());
            }
            abstractC40398j.mo164091q(this.f147249d.invoke(obj, null));
        } catch (IllegalAccessException e11) {
            Log.e("PropertyValuesHolder", e11.toString());
        } catch (InvocationTargetException e12) {
            Log.e("PropertyValuesHolder", e12.toString());
        }
    }

    /* renamed from: a */
    public void mo164168a(float f11) {
        this.f147255j = this.f147251f.mo164071b(f11);
    }

    /* renamed from: c */
    public Object mo164170c() {
        return this.f147255j;
    }

    /* renamed from: e */
    public final Method m164171e(Class cls, String str, Class cls2) throws NoSuchMethodException, SecurityException {
        String strM164153d = m164153d(str, this.f147246a);
        Method declaredMethod = null;
        if (cls2 == null) {
            try {
                return cls.getMethod(strM164153d, null);
            } catch (NoSuchMethodException e11) {
                try {
                    declaredMethod = cls.getDeclaredMethod(strM164153d, null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (NoSuchMethodException unused) {
                    Log.e("PropertyValuesHolder", "Couldn't find no-arg method for property " + this.f147246a + ": " + e11);
                    return declaredMethod;
                }
            }
        }
        for (Class<?> cls3 : this.f147250e.equals(Float.class) ? f147241m : this.f147250e.equals(Integer.class) ? f147242n : this.f147250e.equals(Double.class) ? f147243o : new Class[]{this.f147250e}) {
            Class<?>[] clsArr = {cls3};
            try {
                try {
                    Method method = cls.getMethod(strM164153d, clsArr);
                    this.f147250e = cls3;
                    return method;
                } catch (NoSuchMethodException unused2) {
                    declaredMethod = cls.getDeclaredMethod(strM164153d, clsArr);
                    declaredMethod.setAccessible(true);
                    this.f147250e = cls3;
                    return declaredMethod;
                }
            } catch (NoSuchMethodException unused3) {
            }
        }
        Log.e("PropertyValuesHolder", "Couldn't find setter/getter for property " + this.f147246a + " with value type " + this.f147250e);
        return declaredMethod;
    }

    /* renamed from: f */
    public String m164172f() {
        return this.f147246a;
    }

    /* renamed from: g */
    public void m164173g() {
        if (this.f147254i == null) {
            Class cls = this.f147250e;
            this.f147254i = cls == Integer.class ? f147239k : cls == Float.class ? f147240l : null;
        }
        InterfaceC40404p interfaceC40404p = this.f147254i;
        if (interfaceC40404p != null) {
            this.f147251f.m164101g(interfaceC40404p);
        }
    }

    /* renamed from: r */
    public void mo164174r(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AbstractC40591c abstractC40591c = this.f147247b;
        if (abstractC40591c != null) {
            abstractC40591c.mo165164f(obj, mo164170c());
        }
        if (this.f147248c != null) {
            try {
                this.f147253h[0] = mo164170c();
                this.f147248c.invoke(obj, this.f147253h);
            } catch (IllegalAccessException e11) {
                Log.e("PropertyValuesHolder", e11.toString());
            } catch (InvocationTargetException e12) {
                Log.e("PropertyValuesHolder", e12.toString());
            }
        }
    }

    /* renamed from: s */
    public void m164175s(InterfaceC40404p interfaceC40404p) {
        this.f147254i = interfaceC40404p;
        this.f147251f.m164101g(interfaceC40404p);
    }

    /* renamed from: t */
    public void mo164176t(float... fArr) {
        this.f147250e = Float.TYPE;
        this.f147251f = C40399k.m164097c(fArr);
    }

    public String toString() {
        return this.f147246a + ": " + this.f147251f.toString();
    }

    /* renamed from: u */
    public void mo164177u(int... iArr) {
        this.f147250e = Integer.TYPE;
        this.f147251f = C40399k.m164098d(iArr);
    }

    /* renamed from: x */
    public void m164180x(AbstractC40591c abstractC40591c) {
        this.f147247b = abstractC40591c;
    }

    /* renamed from: y */
    public void m164181y(String str) {
        this.f147246a = str;
    }

    /* renamed from: z */
    public void m164182z(Object obj) {
        m164167F(obj, this.f147251f.f147218e.get(r0.size() - 1));
    }

    public C40402n(String str) {
        this.f147248c = null;
        this.f147249d = null;
        this.f147251f = null;
        this.f147252g = new ReentrantReadWriteLock();
        this.f147253h = new Object[1];
        this.f147246a = str;
    }

    /* renamed from: n */
    public static C40402n m164158n(String str, AbstractC40398j... abstractC40398jArr) {
        C40399k c40399kM164099e = C40399k.m164099e(abstractC40398jArr);
        if (c40399kM164099e instanceof C40397i) {
            return new c(str, (C40397i) c40399kM164099e);
        }
        if (c40399kM164099e instanceof C40395g) {
            return new b(str, (C40395g) c40399kM164099e);
        }
        C40402n c40402n = new C40402n(str);
        c40402n.f147251f = c40399kM164099e;
        c40402n.f147250e = abstractC40398jArr[0].m164086d();
        return c40402n;
    }

    /* renamed from: o */
    public static C40402n m164159o(AbstractC40591c abstractC40591c, AbstractC40398j... abstractC40398jArr) {
        C40399k c40399kM164099e = C40399k.m164099e(abstractC40398jArr);
        if (c40399kM164099e instanceof C40397i) {
            return new c(abstractC40591c, (C40397i) c40399kM164099e);
        }
        if (c40399kM164099e instanceof C40395g) {
            return new b(abstractC40591c, (C40395g) c40399kM164099e);
        }
        C40402n c40402n = new C40402n(abstractC40591c);
        c40402n.f147251f = c40399kM164099e;
        c40402n.f147250e = abstractC40398jArr[0].m164086d();
        return c40402n;
    }

    @Override // 
    /* renamed from: b */
    public C40402n clone() {
        try {
            C40402n c40402n = (C40402n) super.clone();
            c40402n.f147246a = this.f147246a;
            c40402n.f147247b = this.f147247b;
            c40402n.f147251f = this.f147251f.clone();
            c40402n.f147254i = this.f147254i;
            return c40402n;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public C40402n(AbstractC40591c abstractC40591c) {
        this.f147248c = null;
        this.f147249d = null;
        this.f147251f = null;
        this.f147252g = new ReentrantReadWriteLock();
        this.f147253h = new Object[1];
        this.f147247b = abstractC40591c;
        if (abstractC40591c != null) {
            this.f147246a = abstractC40591c.m165168b();
        }
    }
}
