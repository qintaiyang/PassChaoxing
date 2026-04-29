package cn.fly.commons.p031cc;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: cn.fly.commons.cc.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2765r {

    /* renamed from: a */
    private C2767t f3006a;

    /* renamed from: c */
    private HashMap<String, Object> f3008c;

    /* renamed from: e */
    private C2765r f3010e;

    /* renamed from: f */
    private boolean f3011f;

    /* renamed from: b */
    private LinkedList<Object> f3007b = new LinkedList<>();

    /* renamed from: d */
    private HashMap<String, Class<?>> f3009d = new HashMap<>();

    /* renamed from: a */
    public void m3115a(Object obj) {
        this.f3007b.push(obj);
    }

    /* renamed from: b */
    public void m3122b(String str, Object obj) {
        if (this.f3008c.containsKey(str)) {
            this.f3008c.put(str, obj);
            return;
        }
        C2765r c2765r = this.f3010e;
        if (c2765r != null) {
            c2765r.m3122b(str, obj);
            return;
        }
        throw new RuntimeException("\"" + str + "\" has not defined");
    }

    /* renamed from: e */
    public void m3125e() {
        this.f3011f = true;
    }

    /* renamed from: a */
    public Object m3112a() {
        return this.f3007b.pop();
    }

    /* renamed from: c */
    public C2765r m3123c() {
        return this.f3010e;
    }

    /* renamed from: d */
    public int m3124d() {
        return this.f3007b.size();
    }

    /* renamed from: f */
    public boolean m3126f() {
        return this.f3011f;
    }

    /* renamed from: g */
    public C2767t m3127g() {
        return this.f3006a;
    }

    public C2765r(HashMap<String, Object> map, C2767t c2767t) {
        this.f3006a = c2767t;
        this.f3008c = new HashMap<>(map);
    }

    /* renamed from: a */
    public void m3117a(String str, Object obj) {
        if (!this.f3008c.containsKey(str)) {
            this.f3008c.put(str, obj);
            return;
        }
        throw new RuntimeException("\"" + str + "\" has defined");
    }

    /* renamed from: a */
    public Object m3114a(String str) {
        for (C2765r c2765r = this; c2765r != null; c2765r = c2765r.f3010e) {
            if (c2765r.f3008c.containsKey(str)) {
                return c2765r.f3008c.get(str);
            }
        }
        throw new RuntimeException("Can not find \"" + str + "\"");
    }

    /* renamed from: b */
    public Class<?> m3121b(String str) {
        for (C2765r c2765r = this; c2765r != null; c2765r = c2765r.f3010e) {
            if (c2765r.f3009d.containsKey(str)) {
                return c2765r.f3009d.get(str);
            }
        }
        throw new RuntimeException("Can not find class " + str);
    }

    /* renamed from: a */
    public void m3116a(String str, Class<?> cls) {
        this.f3009d.put(str, cls);
    }

    /* renamed from: b */
    public C2765r m3120b() {
        C2765r c2765r = new C2765r(new HashMap(), this.f3006a);
        c2765r.f3010e = this;
        return c2765r;
    }

    /* renamed from: a */
    public Object m3113a(final Object obj, final boolean z, Class<?>... clsArr) {
        return Proxy.newProxyInstance(getClass().getClassLoader(), clsArr, new InvocationHandler() { // from class: cn.fly.commons.cc.r.1
            /* JADX WARN: Finally extract failed */
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj2, Method method, Object[] objArr) throws Throwable {
                Throwable th;
                C2772y c2772y;
                LinkedList<Object> linkedListMo3187b;
                try {
                    Object obj3 = obj;
                    c2772y = obj3 != null ? obj3 instanceof C2772y ? (C2772y) obj3 : (C2772y) ((Map) obj3).get(method.getName()) : null;
                } catch (Throwable unused) {
                }
                if (c2772y != null) {
                    if (objArr == null) {
                        objArr = new Object[0];
                    }
                    if (z) {
                        linkedListMo3187b = c2772y.mo3187b(objArr);
                    } else {
                        try {
                            linkedListMo3187b = c2772y.mo3187b(objArr);
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                    if (linkedListMo3187b.isEmpty()) {
                        return null;
                    }
                    return linkedListMo3187b.get(0);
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
    public void m3118a(Method method, int i2) throws Throwable {
        Object[] objArr = new Object[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = m3112a();
        }
        m3119a(method, objArr);
    }

    /* renamed from: a */
    public void m3119a(Method method, Object[] objArr) throws Throwable {
        Object obj;
        if (Modifier.isStatic(method.getModifiers())) {
            obj = null;
        } else if (objArr.length > 0) {
            obj = objArr[0];
            int length = objArr.length - 1;
            Object[] objArr2 = new Object[length];
            int i2 = 0;
            while (i2 < length) {
                int i3 = i2 + 1;
                objArr2[i2] = objArr[i3];
                i2 = i3;
            }
            objArr = objArr2;
        } else {
            throw new RuntimeException("receiver not found");
        }
        method.setAccessible(true);
        for (int i4 = 0; i4 < objArr.length; i4++) {
            if (method.getParameterTypes()[i4].isInterface()) {
                Object obj2 = objArr[i4];
                if (obj2 instanceof C2772y) {
                    objArr[i4] = m3113a(obj2, true, method.getParameterTypes()[i4]);
                }
            }
        }
        if (method.getReturnType() == Void.TYPE) {
            method.invoke(obj, objArr);
        } else {
            m3115a(method.invoke(obj, objArr));
        }
    }
}
