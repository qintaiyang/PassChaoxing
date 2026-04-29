package com.xiaomi.push;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.aj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31878aj implements InterfaceC31877ai, InvocationHandler {

    /* renamed from: a */
    private static final String[][] f121933a = {new String[]{"com.bun.supplier.IIdentifierListener", "com.bun.supplier.IdSupplier"}, new String[]{"com.bun.miitmdid.core.IIdentifierListener", "com.bun.miitmdid.supplier.IdSupplier"}};

    /* renamed from: a */
    private Context f121936a;

    /* renamed from: a */
    private Class f121938a = null;

    /* renamed from: b */
    private Class f121941b = null;

    /* renamed from: a */
    private Method f121940a = null;

    /* renamed from: b */
    private Method f121942b = null;

    /* renamed from: c */
    private Method f121943c = null;

    /* renamed from: d */
    private Method f121944d = null;

    /* renamed from: e */
    private Method f121945e = null;

    /* renamed from: f */
    private Method f121946f = null;

    /* renamed from: g */
    private Method f121947g = null;

    /* renamed from: a */
    private final Object f121939a = new Object();

    /* renamed from: a */
    private volatile int f121934a = 0;

    /* renamed from: a */
    private volatile long f121935a = 0;

    /* renamed from: a */
    private volatile a f121937a = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.aj$a */
    public class a {

        /* renamed from: a */
        Boolean f121949a;

        /* renamed from: a */
        String f121950a;

        /* renamed from: b */
        String f121951b;

        /* renamed from: c */
        String f121952c;

        /* renamed from: d */
        String f121953d;

        private a() {
            this.f121949a = null;
            this.f121950a = null;
            this.f121951b = null;
            this.f121952c = null;
            this.f121953d = null;
        }

        /* renamed from: a */
        public boolean m128630a() {
            if (!TextUtils.isEmpty(this.f121950a) || !TextUtils.isEmpty(this.f121951b) || !TextUtils.isEmpty(this.f121952c) || !TextUtils.isEmpty(this.f121953d)) {
                this.f121949a = Boolean.TRUE;
            }
            return this.f121949a != null;
        }
    }

    /* renamed from: b */
    private void m128628b(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j11 = -jElapsedRealtime;
        Class cls = this.f121941b;
        if (cls != null) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    classLoader = context.getClassLoader();
                }
                m128622a(this.f121940a, this.f121938a.newInstance(), context, Proxy.newProxyInstance(classLoader, new Class[]{this.f121941b}, this));
            } catch (Throwable th2) {
                m128629b("call init sdk error:" + th2);
            }
        } else {
            jElapsedRealtime = j11;
        }
        this.f121935a = jElapsedRealtime;
    }

    @Override // com.xiaomi.push.InterfaceC31877ai
    /* renamed from: a */
    public boolean mo128618a() {
        m128626a("isSupported");
        return this.f121937a != null && Boolean.TRUE.equals(this.f121937a.f121949a);
    }

    public C31878aj(Context context) {
        this.f121936a = context.getApplicationContext();
        m128625a(context);
        m128628b(context);
    }

    @Override // com.xiaomi.push.InterfaceC31877ai
    /* renamed from: a */
    public String mo128617a() {
        m128626a("getOAID");
        if (this.f121937a == null) {
            return null;
        }
        return this.f121937a.f121951b;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        this.f121935a = SystemClock.elapsedRealtime();
        if (objArr != null) {
            a aVar = new a();
            int length = objArr.length;
            boolean z11 = false;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                Object obj2 = objArr[i11];
                if (obj2 != null && !m128627a(obj2)) {
                    aVar.f121951b = (String) m128622a(this.f121943c, obj2, new Object[0]);
                    aVar.f121949a = (Boolean) m128622a(this.f121946f, obj2, new Object[0]);
                    m128622a(this.f121947g, obj2, new Object[0]);
                    if (aVar.m128630a()) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("has get succ, check duplicate:");
                        if (this.f121937a != null) {
                            z11 = true;
                        }
                        sb2.append(z11);
                        m128629b(sb2.toString());
                        synchronized (C31878aj.class) {
                            try {
                                if (this.f121937a == null) {
                                    this.f121937a = aVar;
                                }
                            } finally {
                            }
                        }
                    }
                }
                i11++;
            }
        }
        m128624a();
        return null;
    }

    /* renamed from: a */
    private void m128625a(Context context) {
        Class<?> clsM128621a = m128621a(context, "com.bun.miitmdid.core.MdidSdk");
        Class<?> cls = null;
        Class<?> cls2 = null;
        int i11 = 0;
        while (true) {
            String[][] strArr = f121933a;
            if (i11 >= strArr.length) {
                break;
            }
            String[] strArr2 = strArr[i11];
            Class<?> clsM128621a2 = m128621a(context, strArr2[0]);
            Class<?> clsM128621a3 = m128621a(context, strArr2[1]);
            if (clsM128621a2 != null && clsM128621a3 != null) {
                m128629b("found class in index " + i11);
                cls2 = clsM128621a3;
                cls = clsM128621a2;
                break;
            }
            i11++;
            cls2 = clsM128621a3;
            cls = clsM128621a2;
        }
        this.f121938a = clsM128621a;
        this.f121940a = m128623a(clsM128621a, "InitSdk", (Class<?>[]) new Class[]{Context.class, cls});
        this.f121941b = cls;
        this.f121943c = m128623a(cls2, "getOAID", (Class<?>[]) new Class[0]);
        this.f121946f = m128623a(cls2, "isSupported", (Class<?>[]) new Class[0]);
        this.f121947g = m128623a(cls2, "shutDown", (Class<?>[]) new Class[0]);
    }

    /* renamed from: b */
    private static void m128629b(String str) {
        AbstractC31818b.m128227a("mdid:" + str);
    }

    /* renamed from: a */
    private void m128626a(String str) {
        if (this.f121937a != null) {
            return;
        }
        long j11 = this.f121935a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j11);
        int i11 = this.f121934a;
        if (jElapsedRealtime > 3000 && i11 < 3) {
            synchronized (this.f121939a) {
                try {
                    if (this.f121935a == j11 && this.f121934a == i11) {
                        m128629b("retry, current count is " + i11);
                        this.f121934a = this.f121934a + 1;
                        m128628b(this.f121936a);
                        j11 = this.f121935a;
                        jElapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j11);
                    }
                } finally {
                }
            }
        }
        if (this.f121937a != null || j11 < 0 || jElapsedRealtime > 3000 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f121939a) {
            if (this.f121937a == null) {
                try {
                    m128629b(str + " wait...");
                    this.f121939a.wait(3000L);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: a */
    private void m128624a() {
        synchronized (this.f121939a) {
            try {
                this.f121939a.notifyAll();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private static boolean m128627a(Object obj) {
        return (obj instanceof Boolean) || (obj instanceof Character) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double);
    }

    /* renamed from: a */
    private static Class<?> m128621a(Context context, String str) {
        try {
            return C32106r.m130597a(context, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static Method m128623a(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod(str, clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static <T> T m128622a(Method method, Object obj, Object... objArr) {
        if (method == null) {
            return null;
        }
        try {
            T t11 = (T) method.invoke(obj, objArr);
            if (t11 != null) {
                return t11;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
