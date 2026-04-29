package cn.fly.commons.p079cc;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: cn.fly.commons.cc.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3364r {

    /* renamed from: a */
    private C3366t f4955a;

    /* renamed from: c */
    private HashMap<String, Object> f4957c;

    /* renamed from: e */
    private C3364r f4959e;

    /* renamed from: f */
    private boolean f4960f;

    /* renamed from: b */
    private LinkedList<Object> f4956b = new LinkedList<>();

    /* renamed from: d */
    private HashMap<String, Class<?>> f4958d = new HashMap<>();

    /* renamed from: a */
    public void m6685a(Object obj) {
        this.f4956b.push(obj);
    }

    /* renamed from: b */
    public void m6692b(String str, Object obj) {
        if (this.f4957c.containsKey(str)) {
            this.f4957c.put(str, obj);
            return;
        }
        C3364r c3364r = this.f4959e;
        if (c3364r != null) {
            c3364r.m6692b(str, obj);
            return;
        }
        throw new RuntimeException("\"" + str + "\" has not defined");
    }

    /* renamed from: e */
    public void m6695e() {
        this.f4960f = true;
    }

    /* renamed from: a */
    public Object m6682a() {
        return this.f4956b.pop();
    }

    /* renamed from: c */
    public C3364r m6693c() {
        return this.f4959e;
    }

    /* renamed from: d */
    public int m6694d() {
        return this.f4956b.size();
    }

    /* renamed from: f */
    public boolean m6696f() {
        return this.f4960f;
    }

    /* renamed from: g */
    public C3366t m6697g() {
        return this.f4955a;
    }

    public C3364r(HashMap<String, Object> map, C3366t c3366t) {
        this.f4955a = c3366t;
        this.f4957c = new HashMap<>(map);
    }

    /* renamed from: a */
    public void m6687a(String str, Object obj) {
        if (!this.f4957c.containsKey(str)) {
            this.f4957c.put(str, obj);
            return;
        }
        throw new RuntimeException("\"" + str + "\" has defined");
    }

    /* renamed from: a */
    public Object m6684a(String str) {
        for (C3364r c3364r = this; c3364r != null; c3364r = c3364r.f4959e) {
            if (c3364r.f4957c.containsKey(str)) {
                return c3364r.f4957c.get(str);
            }
        }
        throw new RuntimeException("Can not find \"" + str + "\"");
    }

    /* renamed from: b */
    public Class<?> m6691b(String str) {
        for (C3364r c3364r = this; c3364r != null; c3364r = c3364r.f4959e) {
            if (c3364r.f4958d.containsKey(str)) {
                return c3364r.f4958d.get(str);
            }
        }
        throw new RuntimeException("Can not find class " + str);
    }

    /* renamed from: a */
    public void m6686a(String str, Class<?> cls) {
        this.f4958d.put(str, cls);
    }

    /* renamed from: b */
    public C3364r m6690b() {
        C3364r c3364r = new C3364r(new HashMap(), this.f4955a);
        c3364r.f4959e = this;
        return c3364r;
    }

    /* renamed from: a */
    public Object m6683a(final Object obj, final boolean z11, Class<?>... clsArr) {
        return Proxy.newProxyInstance(getClass().getClassLoader(), clsArr, new InvocationHandler() { // from class: cn.fly.commons.cc.r.1
            /* JADX WARN: Finally extract failed */
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj2, Method method, Object[] objArr) throws Throwable {
                Throwable th2;
                C3371y c3371y;
                LinkedList<Object> linkedListMo6757b;
                try {
                    Object obj3 = obj;
                    c3371y = obj3 != null ? obj3 instanceof C3371y ? (C3371y) obj3 : (C3371y) ((Map) obj3).get(method.getName()) : null;
                } catch (Throwable unused) {
                }
                if (c3371y != null) {
                    if (objArr == null) {
                        objArr = new Object[0];
                    }
                    if (z11) {
                        linkedListMo6757b = c3371y.mo6757b(objArr);
                    } else {
                        try {
                            linkedListMo6757b = c3371y.mo6757b(objArr);
                        } catch (Throwable th3) {
                            th2 = th3;
                            try {
                                throw th2;
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                    if (linkedListMo6757b.isEmpty()) {
                        return null;
                    }
                    return linkedListMo6757b.get(0);
                }
                th2 = null;
                if (th2 == null) {
                    return null;
                }
                throw th2;
            }
        });
    }

    /* renamed from: a */
    public void m6688a(Method method, int i11) throws Throwable {
        Object[] objArr = new Object[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = m6682a();
        }
        m6689a(method, objArr);
    }

    /* renamed from: a */
    public void m6689a(Method method, Object[] objArr) throws Throwable {
        Object obj;
        if (Modifier.isStatic(method.getModifiers())) {
            obj = null;
        } else if (objArr.length > 0) {
            obj = objArr[0];
            int length = objArr.length - 1;
            Object[] objArr2 = new Object[length];
            int i11 = 0;
            while (i11 < length) {
                int i12 = i11 + 1;
                objArr2[i11] = objArr[i12];
                i11 = i12;
            }
            objArr = objArr2;
        } else {
            throw new RuntimeException("receiver not found");
        }
        method.setAccessible(true);
        for (int i13 = 0; i13 < objArr.length; i13++) {
            if (method.getParameterTypes()[i13].isInterface()) {
                Object obj2 = objArr[i13];
                if (obj2 instanceof C3371y) {
                    objArr[i13] = m6683a(obj2, true, method.getParameterTypes()[i13]);
                }
            }
        }
        if (method.getReturnType() == Void.TYPE) {
            method.invoke(obj, objArr);
        } else {
            m6685a(method.invoke(obj, objArr));
        }
    }
}
