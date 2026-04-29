package cn.fly.commons.p046cc;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: cn.fly.commons.cc.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2848r {

    /* renamed from: a */
    private C2850t f3248a;

    /* renamed from: c */
    private HashMap<String, Object> f3250c;

    /* renamed from: e */
    private C2848r f3252e;

    /* renamed from: f */
    private boolean f3253f;

    /* renamed from: b */
    private LinkedList<Object> f3249b = new LinkedList<>();

    /* renamed from: d */
    private HashMap<String, Class<?>> f3251d = new HashMap<>();

    /* renamed from: a */
    public void m3394a(Object obj) {
        this.f3249b.push(obj);
    }

    /* renamed from: b */
    public void m3401b(String str, Object obj) {
        if (this.f3250c.containsKey(str)) {
            this.f3250c.put(str, obj);
            return;
        }
        C2848r c2848r = this.f3252e;
        if (c2848r != null) {
            c2848r.m3401b(str, obj);
            return;
        }
        throw new RuntimeException("\"" + str + "\" has not defined");
    }

    /* renamed from: e */
    public void m3404e() {
        this.f3253f = true;
    }

    /* renamed from: a */
    public Object m3391a() {
        return this.f3249b.pop();
    }

    /* renamed from: c */
    public C2848r m3402c() {
        return this.f3252e;
    }

    /* renamed from: d */
    public int m3403d() {
        return this.f3249b.size();
    }

    /* renamed from: f */
    public boolean m3405f() {
        return this.f3253f;
    }

    /* renamed from: g */
    public C2850t m3406g() {
        return this.f3248a;
    }

    public C2848r(HashMap<String, Object> map, C2850t c2850t) {
        this.f3248a = c2850t;
        this.f3250c = new HashMap<>(map);
    }

    /* renamed from: a */
    public void m3396a(String str, Object obj) {
        if (!this.f3250c.containsKey(str)) {
            this.f3250c.put(str, obj);
            return;
        }
        throw new RuntimeException("\"" + str + "\" has defined");
    }

    /* renamed from: a */
    public Object m3393a(String str) {
        for (C2848r c2848r = this; c2848r != null; c2848r = c2848r.f3252e) {
            if (c2848r.f3250c.containsKey(str)) {
                return c2848r.f3250c.get(str);
            }
        }
        throw new RuntimeException("Can not find \"" + str + "\"");
    }

    /* renamed from: b */
    public Class<?> m3400b(String str) {
        for (C2848r c2848r = this; c2848r != null; c2848r = c2848r.f3252e) {
            if (c2848r.f3251d.containsKey(str)) {
                return c2848r.f3251d.get(str);
            }
        }
        throw new RuntimeException("Can not find class " + str);
    }

    /* renamed from: a */
    public void m3395a(String str, Class<?> cls) {
        this.f3251d.put(str, cls);
    }

    /* renamed from: b */
    public C2848r m3399b() {
        C2848r c2848r = new C2848r(new HashMap(), this.f3248a);
        c2848r.f3252e = this;
        return c2848r;
    }

    /* renamed from: a */
    public Object m3392a(final Object obj, final boolean z9, Class<?>... clsArr) {
        return Proxy.newProxyInstance(getClass().getClassLoader(), clsArr, new InvocationHandler() { // from class: cn.fly.commons.cc.r.1
            /* JADX WARN: Finally extract failed */
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj2, Method method, Object[] objArr) throws Throwable {
                Throwable th;
                C2855y c2855y;
                LinkedList<Object> linkedListMo3466b;
                try {
                    Object obj3 = obj;
                    c2855y = obj3 != null ? obj3 instanceof C2855y ? (C2855y) obj3 : (C2855y) ((Map) obj3).get(method.getName()) : null;
                } catch (Throwable unused) {
                }
                if (c2855y != null) {
                    if (objArr == null) {
                        objArr = new Object[0];
                    }
                    if (z9) {
                        linkedListMo3466b = c2855y.mo3466b(objArr);
                    } else {
                        try {
                            linkedListMo3466b = c2855y.mo3466b(objArr);
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                    if (linkedListMo3466b.isEmpty()) {
                        return null;
                    }
                    return linkedListMo3466b.get(0);
                }
                th = null;
                if (th == null) {
                    return null;
                }
                throw th;
            }
        });
    }

    /* renamed from: a */
    public void m3397a(Method method, int i9) throws Throwable {
        Object[] objArr = new Object[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = m3391a();
        }
        m3398a(method, objArr);
    }

    /* renamed from: a */
    public void m3398a(Method method, Object[] objArr) throws Throwable {
        Object obj;
        if (Modifier.isStatic(method.getModifiers())) {
            obj = null;
        } else if (objArr.length > 0) {
            obj = objArr[0];
            int length = objArr.length - 1;
            Object[] objArr2 = new Object[length];
            int i9 = 0;
            while (i9 < length) {
                int i10 = i9 + 1;
                objArr2[i9] = objArr[i10];
                i9 = i10;
            }
            objArr = objArr2;
        } else {
            throw new RuntimeException("receiver not found");
        }
        method.setAccessible(true);
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (method.getParameterTypes()[i11].isInterface()) {
                Object obj2 = objArr[i11];
                if (obj2 instanceof C2855y) {
                    objArr[i11] = m3392a(obj2, true, method.getParameterTypes()[i11]);
                }
            }
        }
        if (method.getReturnType() == Void.TYPE) {
            method.invoke(obj, objArr);
        } else {
            m3394a(method.invoke(obj, objArr));
        }
    }
}
