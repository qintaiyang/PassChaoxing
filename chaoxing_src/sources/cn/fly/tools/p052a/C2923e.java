package cn.fly.tools.p052a;

import androidx.exifinterface.media.ExifInterface;
import cn.fly.commons.C2870m;
import cn.fly.tools.xcrash.XCrash;
import com.alibaba.android.arouter.utils.C3209b;
import java.util.AbstractMap;
import java.util.LinkedList;
import p284n2.C6273f;

/* renamed from: cn.fly.tools.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2923e implements InterfaceC2919a {

    /* renamed from: a */
    private static volatile C2923e f3922a;

    /* renamed from: cn.fly.tools.a.e$a */
    public static final class a {

        /* renamed from: cn.fly.tools.a.e$a$a, reason: collision with other inner class name */
        public static final class C7964a {

            /* renamed from: a */
            private Object f3923a;

            /* renamed from: b */
            private String f3924b;

            /* renamed from: c */
            private boolean f3925c;

            private C7964a(Object obj, String str, boolean z9) {
                this.f3923a = obj;
                this.f3924b = str;
                this.f3925c = z9;
            }

            /* renamed from: a */
            public Object m4160a(Class<?> cls) throws Throwable {
                return XCrash.get0(this.f3923a, this.f3924b, this.f3925c, a.m4159c(cls));
            }
        }

        /* renamed from: cn.fly.tools.a.e$a$b */
        public static final class b {

            /* renamed from: a */
            private Object f3926a;

            /* renamed from: b */
            private String f3927b;

            /* renamed from: c */
            private boolean f3928c;

            /* renamed from: d */
            private LinkedList<AbstractMap.SimpleEntry<Class<?>, Object>> f3929d;

            /* renamed from: e */
            private Class<?> f3930e;

            /* renamed from: a */
            public <T, O extends T> b m4162a(Class<T> cls, O o9) {
                this.f3929d.add(new AbstractMap.SimpleEntry<>(cls, o9));
                return this;
            }

            private b(Object obj, String str, boolean z9) {
                this.f3926a = obj;
                this.f3927b = str;
                this.f3928c = z9;
                this.f3929d = new LinkedList<>();
            }

            /* renamed from: a */
            public b m4161a(Class<?> cls) {
                this.f3930e = cls;
                return this;
            }

            /* renamed from: a */
            public Object m4163a() throws Throwable {
                int size = this.f3929d.size();
                String[] strArr = new String[size];
                Object[] objArr = new Object[size];
                if (!this.f3929d.isEmpty()) {
                    for (int i9 = 0; i9 < size; i9++) {
                        AbstractMap.SimpleEntry<Class<?>, Object> simpleEntry = this.f3929d.get(i9);
                        strArr[i9] = a.m4159c(simpleEntry.getKey());
                        objArr[i9] = simpleEntry.getValue();
                    }
                }
                Class<?> cls = this.f3930e;
                return XCrash.inv0(this.f3926a, this.f3927b, this.f3928c, cls == null ? ExifInterface.GPS_MEASUREMENT_INTERRUPTED : a.m4159c(cls), strArr, objArr);
            }
        }

        /* renamed from: a */
        public static Class<?> m4155a(String str) throws Throwable {
            return XCrash.m5061fC(str.replace(C3209b.f5673h, C2870m.m3590a("001n")));
        }

        /* renamed from: a */
        public static b m4154a(Object obj, String str) {
            return new b(obj, str, false);
        }

        /* renamed from: b */
        public static C7964a m4157b(Object obj, String str) {
            return new C7964a(obj, str, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static String m4159c(Class<?> cls) {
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
                return "[" + m4159c(cls.getComponentType());
            }
            if (cls.getEnclosingClass() == null) {
                return "L" + cls.getName().replace(C3209b.f5673h, C2870m.m3590a("001n")) + C6273f.f19308b;
            }
            return m4159c(cls.getEnclosingClass()).substring(0, r0.length() - 1) + "$" + cls.getSimpleName() + C6273f.f19308b;
        }

        /* renamed from: a */
        public static b m4153a(Class<?> cls, String str) {
            return new b(cls, str, true);
        }

        /* renamed from: b */
        public static C7964a m4156b(Class<?> cls, String str) {
            return new C7964a(cls, str, true);
        }

        /* renamed from: a */
        public static b m4152a(Class<?> cls) {
            return m4153a(cls, C2870m.m3590a("006Nkgfk:g fkWkKki"));
        }
    }

    /* renamed from: a */
    public static C2923e m4151a() {
        if (f3922a == null) {
            synchronized (C2923e.class) {
                try {
                    if (f3922a == null && XCrash.nrInited()) {
                        f3922a = new C2923e();
                    }
                } finally {
                }
            }
        }
        return f3922a;
    }

    private C2923e() {
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: b */
    public Class mo4004b(String str) throws Throwable {
        return a.m4155a(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo3999a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        a.b bVarM4153a;
        if (obj != null) {
            bVarM4153a = a.m4154a(obj, str);
        } else {
            bVarM4153a = a.m4153a((Class<?>) cls, str);
        }
        if (clsArr != null && clsArr.length > 0) {
            for (int i9 = 0; i9 < clsArr.length; i9++) {
                bVarM4153a.m4162a(clsArr[i9], objArr[i9]);
            }
        }
        return (T) bVarM4153a.m4161a(cls2).m4163a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo4001a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        a.b bVarM4153a;
        Class<?> clsM4155a = a.m4155a(str);
        if (clsM4155a == null) {
            return null;
        }
        if (obj != null) {
            bVarM4153a = a.m4154a(obj, str2);
        } else {
            bVarM4153a = a.m4153a(clsM4155a, str2);
        }
        if (clsArr != null && clsArr.length > 0) {
            for (int i9 = 0; i9 < clsArr.length; i9++) {
                bVarM4153a.m4162a(clsArr[i9], objArr[i9]);
            }
        }
        return (T) bVarM4153a.m4161a(cls).m4163a();
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo4000a(String str) throws Throwable {
        Class<?> clsM4155a = a.m4155a(str);
        if (clsM4155a != null) {
            return (T) a.m4152a(clsM4155a).m4163a();
        }
        return null;
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo4002a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        Class<?> clsM4155a = a.m4155a(str);
        if (clsM4155a == null) {
            return null;
        }
        if (obj == null) {
            return (T) a.m4156b(clsM4155a, str2).m4160a(cls);
        }
        return (T) a.m4157b((Object) clsM4155a, str2).m4160a(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo4003a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        Class<?> clsM4155a = a.m4155a(str);
        if (clsM4155a == null) {
            return null;
        }
        a.b bVarM4152a = a.m4152a(clsM4155a);
        if (clsArr != null && clsArr.length > 0) {
            for (int i9 = 0; i9 < clsArr.length; i9++) {
                bVarM4152a.m4162a(clsArr[i9], objArr[i9]);
            }
        }
        return (T) bVarM4152a.m4163a();
    }
}
