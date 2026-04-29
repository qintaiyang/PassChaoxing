package cn.fly.tools.p085a;

import androidx.exifinterface.media.ExifInterface;
import cn.fly.commons.C3386m;
import cn.fly.tools.xcrash.XCrash;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.util.AbstractMap;
import java.util.LinkedList;

/* renamed from: cn.fly.tools.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C3439e implements InterfaceC3435a {

    /* renamed from: a */
    private static volatile C3439e f5629a;

    /* renamed from: cn.fly.tools.a.e$a */
    public static final class a {

        /* renamed from: cn.fly.tools.a.e$a$a, reason: collision with other inner class name */
        public static final class C42031a {

            /* renamed from: a */
            private Object f5630a;

            /* renamed from: b */
            private String f5631b;

            /* renamed from: c */
            private boolean f5632c;

            private C42031a(Object obj, String str, boolean z11) {
                this.f5630a = obj;
                this.f5631b = str;
                this.f5632c = z11;
            }

            /* renamed from: a */
            public Object m7451a(Class<?> cls) throws Throwable {
                return XCrash.get0(this.f5630a, this.f5631b, this.f5632c, a.m7450c(cls));
            }
        }

        /* renamed from: cn.fly.tools.a.e$a$b */
        public static final class b {

            /* renamed from: a */
            private Object f5633a;

            /* renamed from: b */
            private String f5634b;

            /* renamed from: c */
            private boolean f5635c;

            /* renamed from: d */
            private LinkedList<AbstractMap.SimpleEntry<Class<?>, Object>> f5636d;

            /* renamed from: e */
            private Class<?> f5637e;

            /* renamed from: a */
            public <T, O extends T> b m7453a(Class<T> cls, O o11) {
                this.f5636d.add(new AbstractMap.SimpleEntry<>(cls, o11));
                return this;
            }

            private b(Object obj, String str, boolean z11) {
                this.f5633a = obj;
                this.f5634b = str;
                this.f5635c = z11;
                this.f5636d = new LinkedList<>();
            }

            /* renamed from: a */
            public b m7452a(Class<?> cls) {
                this.f5637e = cls;
                return this;
            }

            /* renamed from: a */
            public Object m7454a() throws Throwable {
                int size = this.f5636d.size();
                String[] strArr = new String[size];
                Object[] objArr = new Object[size];
                if (!this.f5636d.isEmpty()) {
                    for (int i11 = 0; i11 < size; i11++) {
                        AbstractMap.SimpleEntry<Class<?>, Object> simpleEntry = this.f5636d.get(i11);
                        strArr[i11] = a.m7450c(simpleEntry.getKey());
                        objArr[i11] = simpleEntry.getValue();
                    }
                }
                Class<?> cls = this.f5637e;
                return XCrash.inv0(this.f5633a, this.f5634b, this.f5635c, cls == null ? ExifInterface.GPS_MEASUREMENT_INTERRUPTED : a.m7450c(cls), strArr, objArr);
            }
        }

        /* renamed from: a */
        public static Class<?> m7446a(String str) throws Throwable {
            return XCrash.m8352fC(str.replace(C3734b.f7400h, C3386m.m6881a("001n")));
        }

        /* renamed from: a */
        public static b m7445a(Object obj, String str) {
            return new b(obj, str, false);
        }

        /* renamed from: b */
        public static C42031a m7448b(Object obj, String str) {
            return new C42031a(obj, str, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static String m7450c(Class<?> cls) {
            if (cls == Byte.TYPE) {
                return NBSSpanMetricUnit.Byte;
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
                return "[" + m7450c(cls.getComponentType());
            }
            if (cls.getEnclosingClass() == null) {
                return "L" + cls.getName().replace(C3734b.f7400h, C3386m.m6881a("001n")) + ";";
            }
            return m7450c(cls.getEnclosingClass()).substring(0, r0.length() - 1) + "$" + cls.getSimpleName() + ";";
        }

        /* renamed from: a */
        public static b m7444a(Class<?> cls, String str) {
            return new b(cls, str, true);
        }

        /* renamed from: b */
        public static C42031a m7447b(Class<?> cls, String str) {
            return new C42031a(cls, str, true);
        }

        /* renamed from: a */
        public static b m7443a(Class<?> cls) {
            return m7444a(cls, C3386m.m6881a("006Nkgfk:g fkWkKki"));
        }
    }

    /* renamed from: a */
    public static C3439e m7442a() {
        if (f5629a == null) {
            synchronized (C3439e.class) {
                try {
                    if (f5629a == null && XCrash.nrInited()) {
                        f5629a = new C3439e();
                    }
                } finally {
                }
            }
        }
        return f5629a;
    }

    private C3439e() {
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: b */
    public Class mo7295b(String str) throws Throwable {
        return a.m7446a(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7290a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        a.b bVarM7444a;
        if (obj != null) {
            bVarM7444a = a.m7445a(obj, str);
        } else {
            bVarM7444a = a.m7444a((Class<?>) cls, str);
        }
        if (clsArr != null && clsArr.length > 0) {
            for (int i11 = 0; i11 < clsArr.length; i11++) {
                bVarM7444a.m7453a(clsArr[i11], objArr[i11]);
            }
        }
        return (T) bVarM7444a.m7452a(cls2).m7454a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7292a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        a.b bVarM7444a;
        Class<?> clsM7446a = a.m7446a(str);
        if (clsM7446a == null) {
            return null;
        }
        if (obj != null) {
            bVarM7444a = a.m7445a(obj, str2);
        } else {
            bVarM7444a = a.m7444a(clsM7446a, str2);
        }
        if (clsArr != null && clsArr.length > 0) {
            for (int i11 = 0; i11 < clsArr.length; i11++) {
                bVarM7444a.m7453a(clsArr[i11], objArr[i11]);
            }
        }
        return (T) bVarM7444a.m7452a(cls).m7454a();
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7291a(String str) throws Throwable {
        Class<?> clsM7446a = a.m7446a(str);
        if (clsM7446a != null) {
            return (T) a.m7443a(clsM7446a).m7454a();
        }
        return null;
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7293a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        Class<?> clsM7446a = a.m7446a(str);
        if (clsM7446a == null) {
            return null;
        }
        if (obj == null) {
            return (T) a.m7447b(clsM7446a, str2).m7451a(cls);
        }
        return (T) a.m7448b((Object) clsM7446a, str2).m7451a(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7294a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        Class<?> clsM7446a = a.m7446a(str);
        if (clsM7446a == null) {
            return null;
        }
        a.b bVarM7443a = a.m7443a(clsM7446a);
        if (clsArr != null && clsArr.length > 0) {
            for (int i11 = 0; i11 < clsArr.length; i11++) {
                bVarM7443a.m7453a(clsArr[i11], objArr[i11]);
            }
        }
        return (T) bVarM7443a.m7454a();
    }
}
