package cn.fly.tools.p052a;

import android.content.Context;
import cn.fly.commons.C2870m;
import cn.fly.commons.C2883z;
import cn.fly.tools.utils.C2963DH;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Arrays;

/* renamed from: cn.fly.tools.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2921c implements InterfaceC2919a {

    /* renamed from: cn.fly.tools.a.c$a */
    public static class a {

        /* renamed from: a */
        private static long f3804a;

        /* renamed from: b */
        private static long f3805b;

        /* renamed from: c */
        private static long f3806c;

        /* renamed from: d */
        private static long f3807d;

        /* renamed from: e */
        private static long f3808e;

        /* renamed from: f */
        private static long f3809f;

        /* renamed from: g */
        private static long f3810g;

        /* renamed from: h */
        private static long f3811h;

        /* renamed from: i */
        private static long f3812i;

        /* renamed from: j */
        private static long f3813j;

        /* renamed from: k */
        private static long f3814k;

        /* renamed from: l */
        private static long f3815l;

        /* renamed from: m */
        private static boolean f3816m;

        /* renamed from: a */
        private static synchronized void m4016a(int i9) {
            C2883z.m3695a().m3697a("usf", Integer.valueOf(i9)).m3711h();
        }

        /* renamed from: b */
        private static synchronized boolean m4020b() {
            int iIntValue = ((Integer) C2883z.m3695a().m3702b("usf", -1)).intValue();
            if (iIntValue == 1) {
                C2924f.m4166a("3xu ckFe f", new String[0]);
                return false;
            }
            if (iIntValue != -1 && iIntValue != 0) {
                return false;
            }
            m4016a(1);
            return true;
        }

        /* renamed from: c */
        private static synchronized void m4021c() {
            m4016a(0);
        }

        /* renamed from: d */
        private static boolean m4022d() {
            try {
                int length = b.f.class.getDeclaredFields().length;
                String str = "f" + length;
                if (length != 5) {
                    C2924f.m4166a("3xu ckHpCz " + str, new String[0]);
                    return false;
                }
                int length2 = b.g.class.getDeclaredFields().length;
                String str2 = str + "|f" + length2;
                if (length2 != 1) {
                    C2924f.m4166a("3xu ckHpCz " + str2, new String[0]);
                    return false;
                }
                int length3 = b.d.class.getDeclaredFields().length;
                String str3 = str2 + "|f" + length3;
                if (length3 != 2) {
                    C2924f.m4166a("3xu ckHpCz " + str3, new String[0]);
                    return false;
                }
                int length4 = b.C7962b.class.getDeclaredFields().length;
                String str4 = str3 + "|f" + length4;
                if (length4 != 26) {
                    C2924f.m4166a("3xu ckHpCz " + str4, new String[0]);
                    return false;
                }
                int length5 = b.a.class.getDeclaredFields().length;
                String str5 = str4 + "|f" + length5;
                if (length5 != 1) {
                    C2924f.m4166a("3xu ckHpCz " + str5, new String[0]);
                    return false;
                }
                int length6 = b.c.class.getDeclaredFields().length;
                String str6 = str5 + "|f" + length6;
                if (length6 != 5) {
                    C2924f.m4166a("3xu ckHpCz " + str6, new String[0]);
                    return false;
                }
                int length7 = b.h.class.getDeclaredFields().length;
                String str7 = str6 + "|f" + length7;
                if (length7 != 4) {
                    C2924f.m4166a("3xu ckHpCz " + str7, new String[0]);
                    return false;
                }
                int length8 = b.i.class.getDeclaredMethods().length;
                String str8 = str7 + "|m" + length8;
                if (length8 < 2) {
                    C2924f.m4166a("3xu ckHpCz " + str8, new String[0]);
                    return false;
                }
                int length9 = b.e.class.getDeclaredMethods().length;
                String str9 = str8 + "|m" + length9;
                if (length9 >= 1) {
                    return true;
                }
                C2924f.m4166a("3xu ckHpCz " + str9, new String[0]);
                return false;
            } catch (Throwable th) {
                C2924f.m4167a(th);
                return false;
            }
        }

        /* renamed from: a */
        public static synchronized boolean m4017a() throws Throwable {
            Field[] declaredFields;
            C2924f.m4166a("3xu ck", new String[0]);
            if (C2963DH.SyncMtd.getOSVersionIntForFly() < 29) {
                return false;
            }
            if (c.m4077a()) {
                if (!m4020b() || !m4022d()) {
                    return false;
                }
                try {
                    declaredFields = b.c.class.getDeclaredFields();
                    int length = declaredFields.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            break;
                        }
                        Field field = declaredFields[i9];
                        if (field.getType() == Long.TYPE) {
                            f3804a = c.m4073a(field);
                            break;
                        }
                        i9++;
                    }
                } catch (Throwable unused) {
                }
                if (m4018a("", f3804a)) {
                    return false;
                }
                int length2 = declaredFields.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        break;
                    }
                    Field field2 = declaredFields[i10];
                    if (field2.getType() == b.C7962b.class) {
                        f3805b = c.m4073a(field2);
                        break;
                    }
                    i10++;
                }
                if (m4018a("", f3805b)) {
                    return false;
                }
                Field[] declaredFields2 = b.f.class.getDeclaredFields();
                int length3 = declaredFields2.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length3) {
                        break;
                    }
                    Field field3 = declaredFields2[i11];
                    if (field3.getType() == Long.TYPE) {
                        f3806c = c.m4073a(field3);
                        break;
                    }
                    i11++;
                }
                if (m4018a("", f3806c)) {
                    return false;
                }
                Field[] declaredFields3 = b.g.class.getDeclaredFields();
                int length4 = declaredFields3.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length4) {
                        break;
                    }
                    Field field4 = declaredFields3[i12];
                    if (field4.getType() == b.C7962b.class) {
                        f3807d = c.m4073a(field4);
                        break;
                    }
                    i12++;
                }
                if (m4018a("", f3807d)) {
                    return false;
                }
                Field[] declaredFields4 = b.C7962b.class.getDeclaredFields();
                int length5 = declaredFields4.length;
                int i13 = 0;
                int i14 = 1;
                while (true) {
                    if (i13 >= length5) {
                        break;
                    }
                    Field field5 = declaredFields4[i13];
                    if (field5.getType() == Long.TYPE) {
                        if (i14 == 1) {
                            f3809f = c.m4073a(field5);
                        } else if (i14 == 2) {
                            f3808e = c.m4073a(field5);
                        } else if (i14 == 3) {
                            f3810g = c.m4073a(field5);
                            break;
                        }
                        i14++;
                    }
                    i13++;
                }
                if (m4018a("", f3809f)) {
                    return false;
                }
                if (m4018a("", f3808e)) {
                    return false;
                }
                if (m4018a("", f3810g)) {
                    return false;
                }
                Field[] declaredFields5 = b.d.class.getDeclaredFields();
                int length6 = declaredFields5.length;
                int i15 = 0;
                while (true) {
                    if (i15 >= length6) {
                        break;
                    }
                    Field field6 = declaredFields5[i15];
                    if (field6.getType() == Member.class) {
                        f3811h = c.m4073a(field6);
                        break;
                    }
                    i15++;
                }
                if (m4018a("", f3811h)) {
                    return false;
                }
                Method[] declaredMethods = b.i.class.getDeclaredMethods();
                int length7 = declaredMethods.length;
                long jM4072a = 0;
                long jM4072a2 = 0;
                int i16 = 0;
                int i17 = 1;
                while (true) {
                    if (i16 >= length7) {
                        break;
                    }
                    Method method = declaredMethods[i16];
                    if (method.getReturnType() == Void.TYPE) {
                        if (i17 == 1) {
                            method.setAccessible(true);
                            jM4072a2 = c.m4072a(MethodHandles.lookup().unreflect(method), f3806c);
                            i17++;
                        } else if (i17 == 2) {
                            method.setAccessible(true);
                            jM4072a = c.m4072a(MethodHandles.lookup().unreflect(method), f3806c);
                            break;
                        }
                    }
                    i16++;
                }
                long j9 = jM4072a - jM4072a2;
                f3812i = j9;
                if (m4018a("", j9)) {
                    return false;
                }
                long jM4072a3 = (jM4072a2 - c.m4072a(b.i.class, f3808e)) - f3812i;
                f3813j = jM4072a3;
                if (m4018a("", jM4072a3)) {
                    return false;
                }
                Field[] declaredFields6 = b.h.class.getDeclaredFields();
                int length8 = declaredFields6.length;
                MethodHandle methodHandleUnreflectGetter = null;
                MethodHandle methodHandleUnreflectGetter2 = null;
                int i18 = 0;
                int i19 = 1;
                while (true) {
                    if (i18 >= length8) {
                        break;
                    }
                    Field field7 = declaredFields6[i18];
                    if (field7.getType() == Integer.TYPE) {
                        if (i19 == 1) {
                            field7.setAccessible(true);
                            methodHandleUnreflectGetter2 = MethodHandles.lookup().unreflectGetter(field7);
                            i19++;
                        } else if (i19 == 2) {
                            field7.setAccessible(true);
                            methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(field7);
                            break;
                        }
                    }
                    i18++;
                }
                long jM4072a4 = c.m4072a(methodHandleUnreflectGetter2, f3806c);
                long jM4072a5 = c.m4072a(methodHandleUnreflectGetter, f3806c) - jM4072a4;
                f3814k = jM4072a5;
                if (m4018a("", jM4072a5)) {
                    return false;
                }
                long jM4072a6 = jM4072a4 - c.m4072a(b.h.class, f3809f);
                f3815l = jM4072a6;
                if (m4018a("", jM4072a6)) {
                    return false;
                }
                C2921c.m4008b();
                m4021c();
            }
            f3816m = true;
            return true;
        }

        /* renamed from: a */
        public static synchronized <T> T m4015a(String str, Object... objArr) throws Throwable {
            return (T) m4012a(Class.forName(str), objArr);
        }

        /* renamed from: a */
        public static synchronized <T> T m4012a(Class<?> cls, Object... objArr) throws Throwable {
            Method method;
            T t9;
            try {
                boolean zM4020b = m4020b();
                if (f3816m && zM4020b) {
                    Method[] declaredMethods = b.e.class.getDeclaredMethods();
                    int length = declaredMethods.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            method = null;
                            break;
                        }
                        method = declaredMethods[i9];
                        if (method.getReturnType() != Object.class) {
                            i9++;
                        }
                    }
                    if (method != null) {
                        Constructor declaredConstructor = b.e.class.getDeclaredConstructor(Object[].class);
                        declaredConstructor.setAccessible(true);
                        long jM4072a = c.m4072a(cls, f3808e);
                        if (jM4072a != 0) {
                            int iM4071a = c.m4071a(jM4072a);
                            for (int i10 = 0; i10 < iM4071a; i10++) {
                                long j9 = i10;
                                long j10 = f3812i;
                                Long.signum(j9);
                                long j11 = (j9 * j10) + jM4072a + f3813j;
                                c.m4075a(method, f3804a, j11);
                                if (C2870m.m3590a("006HkgfkIg2fk4kRki").equals(method.getName())) {
                                    c.m4075a(declaredConstructor, f3804a, j11);
                                    c.m4076a(declaredConstructor, f3805b, cls);
                                    if (m4019a(declaredConstructor.getParameterTypes(), objArr)) {
                                        try {
                                            t9 = (T) declaredConstructor.newInstance(objArr);
                                            m4021c();
                                        } catch (Throwable unused) {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        m4021c();
                        throw new NoSuchMethodException("n1");
                    }
                    throw new Throwable("x22");
                }
                throw new Throwable("x1 " + f3816m + "|" + zM4020b);
            } finally {
            }
            return t9;
        }

        /* renamed from: a */
        public static synchronized <T> T m4013a(String str, Object obj, String str2, Object... objArr) throws Throwable {
            return (T) m4010a(Class.forName(str), obj, str2, objArr);
        }

        /* renamed from: a */
        public static synchronized <T> T m4010a(Class<?> cls, Object obj, String str, Object... objArr) throws Throwable {
            Method method;
            T t9;
            try {
                boolean zM4020b = m4020b();
                if (f3816m && zM4020b) {
                    Method[] declaredMethods = b.e.class.getDeclaredMethods();
                    int length = declaredMethods.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            method = null;
                            break;
                        }
                        method = declaredMethods[i9];
                        if (method.getReturnType() != Object.class) {
                            i9++;
                        }
                    }
                    if (method != null) {
                        method.setAccessible(true);
                        long jM4072a = c.m4072a(cls, f3808e);
                        if (jM4072a != 0) {
                            int iM4071a = c.m4071a(jM4072a);
                            for (int i10 = 0; i10 < iM4071a; i10++) {
                                long j9 = i10;
                                long j10 = f3812i;
                                Long.signum(j9);
                                c.m4075a(method, f3804a, (j9 * j10) + jM4072a + f3813j);
                                if (str.equals(method.getName()) && m4019a(method.getParameterTypes(), objArr)) {
                                    try {
                                        t9 = (T) method.invoke(obj, objArr);
                                        m4021c();
                                    } catch (Throwable unused) {
                                        continue;
                                    }
                                }
                            }
                        }
                        m4021c();
                        throw new NoSuchMethodException("n2");
                    }
                    throw new Throwable("x22");
                }
                throw new Throwable("x2 " + f3816m + "|" + zM4020b);
            } finally {
            }
            return t9;
        }

        /* renamed from: a */
        public static synchronized <T> T m4014a(String str, String str2, Object obj) throws Throwable {
            return (T) m4011a(Class.forName(str), str2, obj);
        }

        /* renamed from: a */
        public static synchronized <T> T m4011a(Class<?> cls, String str, Object obj) throws Throwable {
            MethodHandle methodHandleUnreflectGetter;
            T t9;
            try {
                boolean zM4020b = m4020b();
                if (f3816m && zM4020b) {
                    if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 26) {
                        for (Field field : b.h.class.getDeclaredFields()) {
                            if (field.getType() == Integer.TYPE && (obj != null || (field.getModifiers() & 8) != 0)) {
                                field.setAccessible(true);
                                methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(field);
                                break;
                            }
                        }
                        methodHandleUnreflectGetter = null;
                        if (methodHandleUnreflectGetter != null) {
                            long jM4072a = c.m4072a(cls, obj == null ? f3810g : f3809f);
                            if (jM4072a != 0) {
                                int iM4071a = c.m4071a(jM4072a);
                                for (int i9 = 0; i9 < iM4071a; i9++) {
                                    long j9 = i9;
                                    long j10 = f3814k;
                                    Long.signum(j9);
                                    c.m4075a(methodHandleUnreflectGetter, f3806c, (j9 * j10) + jM4072a + f3815l);
                                    c.m4076a(methodHandleUnreflectGetter, f3807d, (Object) null);
                                    try {
                                        MethodHandles.Lookup lookup = MethodHandles.lookup();
                                        Method method = lookup.getClass().getMethod(C2870m.m3590a("012CflYh<ffRhfi7hnfkfl?hek"), C2928j.m4188a());
                                        method.setAccessible(true);
                                        method.invoke(lookup, methodHandleUnreflectGetter);
                                    } catch (Throwable unused) {
                                    }
                                    Field field2 = (Field) c.m4078b(c.m4078b(methodHandleUnreflectGetter, f3807d), f3811h);
                                    if (field2.getName().equals(str)) {
                                        field2.setAccessible(true);
                                        try {
                                            t9 = (T) field2.get(obj);
                                            m4021c();
                                        } catch (Throwable unused2) {
                                            continue;
                                        }
                                    }
                                }
                            }
                            m4021c();
                            throw new NoSuchMethodException("n3");
                        }
                        throw new Throwable("x34");
                    }
                    throw new Throwable("x33");
                }
                throw new Throwable("x3 " + f3816m + "|" + zM4020b);
            } catch (Throwable th) {
                throw th;
            }
            return t9;
        }

        /* renamed from: a */
        private static boolean m4018a(String str, long j9) {
            if (j9 != 0) {
                return false;
            }
            try {
                String str2 = str + j9 + "|";
                C2924f.m4166a("3xu ckZr " + str2.substring(0, str2.length() - 1), new String[0]);
            } catch (Throwable unused) {
            }
            return true;
        }

        /* renamed from: a */
        private static boolean m4019a(Class<?>[] clsArr, Object[] objArr) {
            if ((clsArr != null && clsArr.length != 0) || (objArr != null && objArr.length != 0)) {
                if (clsArr.length != objArr.length) {
                    return false;
                }
                for (int i9 = 0; i9 < clsArr.length; i9++) {
                    if (clsArr[i9].isPrimitive()) {
                        Class<?> cls = clsArr[i9];
                        if (cls == Integer.TYPE && !(objArr[i9] instanceof Integer)) {
                            return false;
                        }
                        if (cls == Byte.TYPE && !(objArr[i9] instanceof Byte)) {
                            return false;
                        }
                        if (cls == Character.TYPE && !(objArr[i9] instanceof Character)) {
                            return false;
                        }
                        if (cls == Boolean.TYPE && !(objArr[i9] instanceof Boolean)) {
                            return false;
                        }
                        if (cls == Double.TYPE && !(objArr[i9] instanceof Double)) {
                            return false;
                        }
                        if (cls == Float.TYPE && !(objArr[i9] instanceof Float)) {
                            return false;
                        }
                        if (cls == Long.TYPE && !(objArr[i9] instanceof Long)) {
                            return false;
                        }
                        if (cls == Short.TYPE && !(objArr[i9] instanceof Short)) {
                            return false;
                        }
                    } else {
                        Object obj = objArr[i9];
                        if (obj != null && !clsArr[i9].isInstance(obj)) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
    }

    /* renamed from: cn.fly.tools.a.c$b */
    public static class b {

        /* renamed from: cn.fly.tools.a.c$b$a */
        public static class a {

            /* renamed from: a */
            private boolean f3817a;
        }

        /* renamed from: cn.fly.tools.a.c$b$b, reason: collision with other inner class name */
        public static final class C7962b {

            /* renamed from: a */
            private transient ClassLoader f3818a;

            /* renamed from: b */
            private transient Class<?> f3819b;

            /* renamed from: c */
            private transient Object f3820c;

            /* renamed from: d */
            private transient Object f3821d;

            /* renamed from: e */
            private transient Object[] f3822e;

            /* renamed from: f */
            private transient String f3823f;

            /* renamed from: g */
            private transient Class<?> f3824g;

            /* renamed from: h */
            private transient Object f3825h;

            /* renamed from: i */
            private transient long f3826i;

            /* renamed from: j */
            private transient long f3827j;

            /* renamed from: k */
            private transient long f3828k;

            /* renamed from: l */
            private transient int f3829l;

            /* renamed from: m */
            private transient int f3830m;

            /* renamed from: n */
            private transient int f3831n;

            /* renamed from: o */
            private transient int f3832o;

            /* renamed from: p */
            private transient int f3833p;

            /* renamed from: q */
            private volatile transient int f3834q;

            /* renamed from: r */
            private transient int f3835r;

            /* renamed from: s */
            private transient int f3836s;

            /* renamed from: t */
            private transient int f3837t;

            /* renamed from: u */
            private transient int f3838u;

            /* renamed from: v */
            private transient int f3839v;

            /* renamed from: w */
            private transient int f3840w;

            /* renamed from: x */
            private transient int f3841x;

            /* renamed from: y */
            private transient short f3842y;

            /* renamed from: z */
            private transient short f3843z;
        }

        /* renamed from: cn.fly.tools.a.c$b$c */
        public static final class c extends a {

            /* renamed from: a */
            private C7962b f3844a;

            /* renamed from: b */
            private C7962b f3845b;

            /* renamed from: c */
            private Object[] f3846c;

            /* renamed from: d */
            private long f3847d;

            /* renamed from: e */
            private int f3848e;
        }

        /* renamed from: cn.fly.tools.a.c$b$d */
        public static final class d {

            /* renamed from: a */
            private final f f3849a = null;

            /* renamed from: b */
            private final Member f3850b = null;
        }

        /* renamed from: cn.fly.tools.a.c$b$e */
        public static class e {
            private e(Object... objArr) {
                throw new IllegalStateException("i2");
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: b */
            public static Object m4058b(Object... objArr) {
                throw new IllegalStateException("i1");
            }
        }

        /* renamed from: cn.fly.tools.a.c$b$f */
        public static class f {

            /* renamed from: d */
            private MethodType f3854d;

            /* renamed from: e */
            private f f3855e;

            /* renamed from: c */
            private final MethodType f3853c = null;

            /* renamed from: a */
            protected final int f3851a = 0;

            /* renamed from: b */
            protected final long f3852b = 0;
        }

        /* renamed from: cn.fly.tools.a.c$b$g */
        public static final class g extends f {

            /* renamed from: c */
            private final C7962b f3856c = null;
        }

        /* renamed from: cn.fly.tools.a.c$b$h */
        public static class h {

            /* renamed from: a */
            private static int f3857a;

            /* renamed from: b */
            private static int f3858b;

            /* renamed from: c */
            private int f3859c;

            /* renamed from: d */
            private int f3860d;
        }

        /* renamed from: cn.fly.tools.a.c$b$i */
        public static class i {
            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: c */
            public static void m4069c() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: d */
            public static void m4070d() {
            }
        }
    }

    /* renamed from: cn.fly.tools.a.c$c */
    public static class c {

        /* renamed from: a */
        private static Object f3861a;

        /* renamed from: b */
        private static Method f3862b;

        /* renamed from: a */
        public static boolean m4077a() throws Throwable {
            Object objInvoke = m4074a(Class.forName(C2870m.m3590a("015Ihkfi<g'fnfhfkhk.eKfngmXg5hkRfWghWh")), C2870m.m3590a("009?gl^hk8gm!g)hk$f2gh?h"), new Class[0]).invoke(null, null);
            f3861a = objInvoke;
            return objInvoke != null;
        }

        /* renamed from: b */
        public static Object m4078b(Object obj, long j9) throws Throwable {
            return m4074a(f3861a.getClass(), C2870m.m3590a("009-gl!hkQijhhjiYhek"), Object.class, Long.TYPE).invoke(f3861a, obj, Long.valueOf(j9));
        }

        /* renamed from: a */
        public static long m4072a(Object obj, long j9) throws Throwable {
            return ((Long) m4074a(f3861a.getClass(), C2870m.m3590a("007<gl$hk8hgfm@g<gl"), Object.class, Long.TYPE).invoke(f3861a, obj, Long.valueOf(j9))).longValue();
        }

        /* renamed from: a */
        public static void m4075a(Object obj, long j9, long j10) throws Throwable {
            Class<?> cls = f3861a.getClass();
            String strM3590a = C2870m.m3590a("007lSfiIk@hgfm2gCgl");
            Class cls2 = Long.TYPE;
            m4074a(cls, strM3590a, Object.class, cls2, cls2).invoke(f3861a, obj, Long.valueOf(j9), Long.valueOf(j10));
        }

        /* renamed from: a */
        public static void m4076a(Object obj, long j9, Object obj2) throws Throwable {
            m4074a(f3861a.getClass(), C2870m.m3590a("009lKfi3k9ijhhjiGhek"), Object.class, Long.TYPE, Object.class).invoke(f3861a, obj, Long.valueOf(j9), obj2);
        }

        /* renamed from: a */
        public static int m4071a(long j9) throws Throwable {
            return ((Integer) m4074a(f3861a.getClass(), C2870m.m3590a("006Pgl7hkVgg3gk"), Long.TYPE).invoke(f3861a, Long.valueOf(j9))).intValue();
        }

        /* renamed from: a */
        public static long m4073a(Field field) throws Throwable {
            return ((Long) m4074a(f3861a.getClass(), C2870m.m3590a("017Kfmhhji[hek?iefk)hi=feijghghhk;hk"), Field.class).invoke(f3861a, field)).longValue();
        }

        /* renamed from: a */
        private static Method m4074a(Class cls, String str, Class... clsArr) throws Throwable {
            try {
                if (f3862b == null) {
                    f3862b = Class.class.getDeclaredMethod(C2870m.m3590a("017;glAhk hn>heifLfl*hVfeje1hkj+fmfe"), String.class, Class[].class);
                }
                Method method = (Method) f3862b.invoke(cls, str, clsArr);
                method.setAccessible(true);
                return method;
            } catch (Throwable unused) {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            }
        }
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: b */
    public Class mo4004b(String str) throws Throwable {
        return Class.forName(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m4008b() {
        try {
            b.f fVar = new b.f();
            String str = ("" + fVar.f3853c + fVar.f3854d + fVar.f3855e + "00") + "" + new b.g().f3856c;
            b.d dVar = new b.d();
            String str2 = str + "" + dVar.f3850b + dVar.f3849a;
            b.C7962b c7962b = new b.C7962b();
            String str3 = (str2 + "" + c7962b.f3818a + c7962b.f3819b + c7962b.f3820c + c7962b.f3821d + Arrays.toString(c7962b.f3822e) + c7962b.f3823f + c7962b.f3824g + c7962b.f3825h + c7962b.f3826i + c7962b.f3827j + c7962b.f3828k + c7962b.f3829l + c7962b.f3830m + c7962b.f3831n + c7962b.f3832o + c7962b.f3833p + c7962b.f3834q + c7962b.f3835r + c7962b.f3836s + c7962b.f3837t + c7962b.f3838u + c7962b.f3839v + c7962b.f3840w + c7962b.f3841x + ((int) c7962b.f3842y) + ((int) c7962b.f3843z)) + "" + new b.a().f3817a;
            b.c cVar = new b.c();
            String str4 = str3 + "" + cVar.f3844a + cVar.f3845b + Arrays.toString(cVar.f3846c) + cVar.f3847d + cVar.f3848e;
            b.h hVar = new b.h();
            String str5 = str4 + "" + hVar.f3859c + hVar.f3860d + b.h.f3857a + b.h.f3858b;
            new b.i();
            b.i.m4069c();
            b.i.m4070d();
            b.e.m4058b(new Object[0]);
            new b.e(new Object[]{str5});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public boolean m4009a(Context context) {
        try {
            return a.m4017a();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo3999a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        return (T) a.m4010a((Class<?>) cls, obj, str, objArr);
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo4001a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        return (T) a.m4013a(str, obj, str2, objArr);
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo4000a(String str) throws Throwable {
        return (T) a.m4015a(str, new Object[0]);
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo4002a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        return (T) a.m4014a(str, str2, obj);
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo4003a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.m4015a(str, objArr);
    }
}
