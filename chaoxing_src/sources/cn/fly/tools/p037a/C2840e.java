package cn.fly.tools.p037a;

import androidx.exifinterface.media.ExifInterface;
import cn.fly.commons.C2787m;
import cn.fly.tools.xcrash.XCrash;
import java.util.AbstractMap;
import java.util.LinkedList;

/* renamed from: cn.fly.tools.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2840e implements InterfaceC2836a {

    /* renamed from: a */
    private static volatile C2840e f3680a;

    /* renamed from: cn.fly.tools.a.e$a */
    public static final class a {

        /* renamed from: cn.fly.tools.a.e$a$a, reason: collision with other inner class name */
        public static final class C2939a {

            /* renamed from: a */
            private Object f3681a;

            /* renamed from: b */
            private String f3682b;

            /* renamed from: c */
            private boolean f3683c;

            private C2939a(Object obj, String str, boolean z) {
                this.f3681a = obj;
                this.f3682b = str;
                this.f3683c = z;
            }

            /* renamed from: a */
            public Object m3975a(Class<?> cls) throws Throwable {
                return XCrash.get0(this.f3681a, this.f3682b, this.f3683c, a.m3974c(cls));
            }
        }

        /* renamed from: cn.fly.tools.a.e$a$b */
        public static final class b {

            /* renamed from: a */
            private Object f3684a;

            /* renamed from: b */
            private String f3685b;

            /* renamed from: c */
            private boolean f3686c;

            /* renamed from: d */
            private LinkedList<AbstractMap.SimpleEntry<Class<?>, Object>> f3687d;

            /* renamed from: e */
            private Class<?> f3688e;

            /* renamed from: a */
            public <T, O extends T> b m3977a(Class<T> cls, O o2) {
                this.f3687d.add(new AbstractMap.SimpleEntry<>(cls, o2));
                return this;
            }

            private b(Object obj, String str, boolean z) {
                this.f3684a = obj;
                this.f3685b = str;
                this.f3686c = z;
                this.f3687d = new LinkedList<>();
            }

            /* renamed from: a */
            public b m3976a(Class<?> cls) {
                this.f3688e = cls;
                return this;
            }

            /* renamed from: a */
            public Object m3978a() throws Throwable {
                int size = this.f3687d.size();
                String[] strArr = new String[size];
                Object[] objArr = new Object[size];
                if (!this.f3687d.isEmpty()) {
                    for (int i2 = 0; i2 < size; i2++) {
                        AbstractMap.SimpleEntry<Class<?>, Object> simpleEntry = this.f3687d.get(i2);
                        strArr[i2] = a.m3974c(simpleEntry.getKey());
                        objArr[i2] = simpleEntry.getValue();
                    }
                }
                Class<?> cls = this.f3688e;
                return XCrash.inv0(this.f3684a, this.f3685b, this.f3686c, cls == null ? ExifInterface.GPS_MEASUREMENT_INTERRUPTED : a.m3974c(cls), strArr, objArr);
            }
        }

        /* renamed from: a */
        public static Class<?> m3970a(String str) throws Throwable {
            return XCrash.fC(str.replace(".", C2787m.m3318a("001n")));
        }

        /* renamed from: a */
        public static b m3969a(Object obj, String str) {
            return new b(obj, str, false);
        }

        /* renamed from: b */
        public static C2939a m3972b(Object obj, String str) {
            return new C2939a(obj, str, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static String m3974c(Class<?> cls) {
            if (cls == Byte.TYPE) {
                return "B";
            }
            if (cls == Short.TYPE) {
                return ExifInterface.LATITUDE_SOUTH;
            }
            if (cls == Integer.TYPE) {
                return "I";
            }
            if (cls == Long.TYPE) {
                return "J";
            }
            if (cls == Float.TYPE) {
                return "F";
            }
            if (cls == Double.TYPE) {
                return "D";
            }
            if (cls == Character.TYPE) {
                return "C";
            }
            if (cls == Boolean.TYPE) {
                return "Z";
            }
            if (cls.isArray()) {
                return "[" + m3974c(cls.getComponentType());
            }
            if (cls.getEnclosingClass() == null) {
                return "L" + cls.getName().replace(".", C2787m.m3318a("001n")) + ";";
            }
            return m3974c(cls.getEnclosingClass()).substring(0, r0.length() - 1) + "$" + cls.getSimpleName() + ";";
        }

        /* renamed from: a */
        public static b m3968a(Class<?> cls, String str) {
            return new b(cls, str, true);
        }

        /* renamed from: b */
        public static C2939a m3971b(Class<?> cls, String str) {
            return new C2939a(cls, str, true);
        }

        /* renamed from: a */
        public static b m3967a(Class<?> cls) {
            return m3968a(cls, C2787m.m3318a("006Nkgfk:g fkWkKki"));
        }
    }

    /* renamed from: a */
    public static C2840e m3966a() {
        if (f3680a == null) {
            synchronized (C2840e.class) {
                try {
                    if (f3680a == null && XCrash.nrInited()) {
                        f3680a = new C2840e();
                    }
                } finally {
                }
            }
        }
        return f3680a;
    }

    private C2840e() {
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: b */
    public Class mo3819b(String str) throws Throwable {
        return a.m3970a(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3814a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        a.b bVarM3968a;
        if (obj != null) {
            bVarM3968a = a.m3969a(obj, str);
        } else {
            bVarM3968a = a.m3968a((Class<?>) cls, str);
        }
        if (clsArr != null && clsArr.length > 0) {
            for (int i2 = 0; i2 < clsArr.length; i2++) {
                bVarM3968a.m3977a(clsArr[i2], objArr[i2]);
            }
        }
        return (T) bVarM3968a.m3976a(cls2).m3978a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3816a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        a.b bVarM3968a;
        Class<?> clsM3970a = a.m3970a(str);
        if (clsM3970a == null) {
            return null;
        }
        if (obj != null) {
            bVarM3968a = a.m3969a(obj, str2);
        } else {
            bVarM3968a = a.m3968a(clsM3970a, str2);
        }
        if (clsArr != null && clsArr.length > 0) {
            for (int i2 = 0; i2 < clsArr.length; i2++) {
                bVarM3968a.m3977a(clsArr[i2], objArr[i2]);
            }
        }
        return (T) bVarM3968a.m3976a(cls).m3978a();
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3815a(String str) throws Throwable {
        Class<?> clsM3970a = a.m3970a(str);
        if (clsM3970a != null) {
            return (T) a.m3967a(clsM3970a).m3978a();
        }
        return null;
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3817a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        Class<?> clsM3970a = a.m3970a(str);
        if (clsM3970a == null) {
            return null;
        }
        if (obj == null) {
            return (T) a.m3971b(clsM3970a, str2).m3975a(cls);
        }
        return (T) a.m3972b((Object) clsM3970a, str2).m3975a(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3818a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        Class<?> clsM3970a = a.m3970a(str);
        if (clsM3970a == null) {
            return null;
        }
        a.b bVarM3967a = a.m3967a(clsM3970a);
        if (clsArr != null && clsArr.length > 0) {
            for (int i2 = 0; i2 < clsArr.length; i2++) {
                bVarM3967a.m3977a(clsArr[i2], objArr[i2]);
            }
        }
        return (T) bVarM3967a.m3978a();
    }
}
