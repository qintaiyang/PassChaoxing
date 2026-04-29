package cn.fly.tools.p037a;

import android.content.Context;
import cn.fly.commons.C2787m;
import cn.fly.commons.C2800z;
import cn.fly.tools.utils.DH;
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
public class C2838c implements InterfaceC2836a {

    /* renamed from: cn.fly.tools.a.c$a */
    public static class a {

        /* renamed from: a */
        private static long f3562a;

        /* renamed from: b */
        private static long f3563b;

        /* renamed from: c */
        private static long f3564c;

        /* renamed from: d */
        private static long f3565d;

        /* renamed from: e */
        private static long f3566e;

        /* renamed from: f */
        private static long f3567f;

        /* renamed from: g */
        private static long f3568g;

        /* renamed from: h */
        private static long f3569h;

        /* renamed from: i */
        private static long f3570i;

        /* renamed from: j */
        private static long f3571j;

        /* renamed from: k */
        private static long f3572k;

        /* renamed from: l */
        private static long f3573l;

        /* renamed from: m */
        private static boolean f3574m;

        /* renamed from: a */
        private static synchronized void m3831a(int i2) {
            C2800z.m3427a().m3429a("usf", Integer.valueOf(i2)).m3443h();
        }

        /* renamed from: b */
        private static synchronized boolean m3835b() {
            int iIntValue = ((Integer) C2800z.m3427a().m3434b("usf", -1)).intValue();
            if (iIntValue == 1) {
                C2841f.m3981a("3xu ckFe f", new String[0]);
                return false;
            }
            if (iIntValue != -1 && iIntValue != 0) {
                return false;
            }
            m3831a(1);
            return true;
        }

        /* renamed from: c */
        private static synchronized void m3836c() {
            m3831a(0);
        }

        /* renamed from: d */
        private static boolean m3837d() {
            try {
                int length = b.f.class.getDeclaredFields().length;
                String str = "f" + length;
                if (length != 5) {
                    C2841f.m3981a("3xu ckHpCz " + str, new String[0]);
                    return false;
                }
                int length2 = b.g.class.getDeclaredFields().length;
                String str2 = str + "|f" + length2;
                if (length2 != 1) {
                    C2841f.m3981a("3xu ckHpCz " + str2, new String[0]);
                    return false;
                }
                int length3 = b.d.class.getDeclaredFields().length;
                String str3 = str2 + "|f" + length3;
                if (length3 != 2) {
                    C2841f.m3981a("3xu ckHpCz " + str3, new String[0]);
                    return false;
                }
                int length4 = b.C2937b.class.getDeclaredFields().length;
                String str4 = str3 + "|f" + length4;
                if (length4 != 26) {
                    C2841f.m3981a("3xu ckHpCz " + str4, new String[0]);
                    return false;
                }
                int length5 = b.a.class.getDeclaredFields().length;
                String str5 = str4 + "|f" + length5;
                if (length5 != 1) {
                    C2841f.m3981a("3xu ckHpCz " + str5, new String[0]);
                    return false;
                }
                int length6 = b.c.class.getDeclaredFields().length;
                String str6 = str5 + "|f" + length6;
                if (length6 != 5) {
                    C2841f.m3981a("3xu ckHpCz " + str6, new String[0]);
                    return false;
                }
                int length7 = b.h.class.getDeclaredFields().length;
                String str7 = str6 + "|f" + length7;
                if (length7 != 4) {
                    C2841f.m3981a("3xu ckHpCz " + str7, new String[0]);
                    return false;
                }
                int length8 = b.i.class.getDeclaredMethods().length;
                String str8 = str7 + "|m" + length8;
                if (length8 < 2) {
                    C2841f.m3981a("3xu ckHpCz " + str8, new String[0]);
                    return false;
                }
                int length9 = b.e.class.getDeclaredMethods().length;
                String str9 = str8 + "|m" + length9;
                if (length9 >= 1) {
                    return true;
                }
                C2841f.m3981a("3xu ckHpCz " + str9, new String[0]);
                return false;
            } catch (Throwable th) {
                C2841f.m3982a(th);
                return false;
            }
        }

        /* renamed from: a */
        public static synchronized boolean m3832a() throws Throwable {
            Field[] declaredFields;
            C2841f.m3981a("3xu ck", new String[0]);
            if (DH.SyncMtd.getOSVersionIntForFly() < 29) {
                return false;
            }
            if (c.m3892a()) {
                if (!m3835b() || !m3837d()) {
                    return false;
                }
                try {
                    declaredFields = b.c.class.getDeclaredFields();
                    int length = declaredFields.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        Field field = declaredFields[i2];
                        if (field.getType() == Long.TYPE) {
                            f3562a = c.m3888a(field);
                            break;
                        }
                        i2++;
                    }
                } catch (Throwable unused) {
                }
                if (m3833a("", f3562a)) {
                    return false;
                }
                int length2 = declaredFields.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        break;
                    }
                    Field field2 = declaredFields[i3];
                    if (field2.getType() == b.C2937b.class) {
                        f3563b = c.m3888a(field2);
                        break;
                    }
                    i3++;
                }
                if (m3833a("", f3563b)) {
                    return false;
                }
                Field[] declaredFields2 = b.f.class.getDeclaredFields();
                int length3 = declaredFields2.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length3) {
                        break;
                    }
                    Field field3 = declaredFields2[i4];
                    if (field3.getType() == Long.TYPE) {
                        f3564c = c.m3888a(field3);
                        break;
                    }
                    i4++;
                }
                if (m3833a("", f3564c)) {
                    return false;
                }
                Field[] declaredFields3 = b.g.class.getDeclaredFields();
                int length4 = declaredFields3.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length4) {
                        break;
                    }
                    Field field4 = declaredFields3[i5];
                    if (field4.getType() == b.C2937b.class) {
                        f3565d = c.m3888a(field4);
                        break;
                    }
                    i5++;
                }
                if (m3833a("", f3565d)) {
                    return false;
                }
                Field[] declaredFields4 = b.C2937b.class.getDeclaredFields();
                int length5 = declaredFields4.length;
                int i6 = 0;
                int i7 = 1;
                while (true) {
                    if (i6 >= length5) {
                        break;
                    }
                    Field field5 = declaredFields4[i6];
                    if (field5.getType() == Long.TYPE) {
                        if (i7 == 1) {
                            f3567f = c.m3888a(field5);
                        } else if (i7 == 2) {
                            f3566e = c.m3888a(field5);
                        } else if (i7 == 3) {
                            f3568g = c.m3888a(field5);
                            break;
                        }
                        i7++;
                    }
                    i6++;
                }
                if (m3833a("", f3567f)) {
                    return false;
                }
                if (m3833a("", f3566e)) {
                    return false;
                }
                if (m3833a("", f3568g)) {
                    return false;
                }
                Field[] declaredFields5 = b.d.class.getDeclaredFields();
                int length6 = declaredFields5.length;
                int i8 = 0;
                while (true) {
                    if (i8 >= length6) {
                        break;
                    }
                    Field field6 = declaredFields5[i8];
                    if (field6.getType() == Member.class) {
                        f3569h = c.m3888a(field6);
                        break;
                    }
                    i8++;
                }
                if (m3833a("", f3569h)) {
                    return false;
                }
                Method[] declaredMethods = b.i.class.getDeclaredMethods();
                int length7 = declaredMethods.length;
                long jM3887a = 0;
                long jM3887a2 = 0;
                int i9 = 0;
                int i10 = 1;
                while (true) {
                    if (i9 >= length7) {
                        break;
                    }
                    Method method = declaredMethods[i9];
                    if (method.getReturnType() == Void.TYPE) {
                        if (i10 == 1) {
                            method.setAccessible(true);
                            jM3887a2 = c.m3887a(MethodHandles.lookup().unreflect(method), f3564c);
                            i10++;
                        } else if (i10 == 2) {
                            method.setAccessible(true);
                            jM3887a = c.m3887a(MethodHandles.lookup().unreflect(method), f3564c);
                            break;
                        }
                    }
                    i9++;
                }
                long j2 = jM3887a - jM3887a2;
                f3570i = j2;
                if (m3833a("", j2)) {
                    return false;
                }
                long jM3887a3 = (jM3887a2 - c.m3887a(b.i.class, f3566e)) - f3570i;
                f3571j = jM3887a3;
                if (m3833a("", jM3887a3)) {
                    return false;
                }
                Field[] declaredFields6 = b.h.class.getDeclaredFields();
                int length8 = declaredFields6.length;
                MethodHandle methodHandleUnreflectGetter = null;
                MethodHandle methodHandleUnreflectGetter2 = null;
                int i11 = 0;
                int i12 = 1;
                while (true) {
                    if (i11 >= length8) {
                        break;
                    }
                    Field field7 = declaredFields6[i11];
                    if (field7.getType() == Integer.TYPE) {
                        if (i12 == 1) {
                            field7.setAccessible(true);
                            methodHandleUnreflectGetter2 = MethodHandles.lookup().unreflectGetter(field7);
                            i12++;
                        } else if (i12 == 2) {
                            field7.setAccessible(true);
                            methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(field7);
                            break;
                        }
                    }
                    i11++;
                }
                long jM3887a4 = c.m3887a(methodHandleUnreflectGetter2, f3564c);
                long jM3887a5 = c.m3887a(methodHandleUnreflectGetter, f3564c) - jM3887a4;
                f3572k = jM3887a5;
                if (m3833a("", jM3887a5)) {
                    return false;
                }
                long jM3887a6 = jM3887a4 - c.m3887a(b.h.class, f3567f);
                f3573l = jM3887a6;
                if (m3833a("", jM3887a6)) {
                    return false;
                }
                C2838c.m3823b();
                m3836c();
            }
            f3574m = true;
            return true;
        }

        /* renamed from: a */
        public static synchronized <T> T m3830a(String str, Object... objArr) throws Throwable {
            return (T) m3827a(Class.forName(str), objArr);
        }

        /* renamed from: a */
        public static synchronized <T> T m3827a(Class<?> cls, Object... objArr) throws Throwable {
            Method method;
            T t2;
            try {
                boolean zM3835b = m3835b();
                if (f3574m && zM3835b) {
                    Method[] declaredMethods = b.e.class.getDeclaredMethods();
                    int length = declaredMethods.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            method = null;
                            break;
                        }
                        method = declaredMethods[i2];
                        if (method.getReturnType() != Object.class) {
                            i2++;
                        }
                    }
                    if (method != null) {
                        Constructor declaredConstructor = b.e.class.getDeclaredConstructor(Object[].class);
                        declaredConstructor.setAccessible(true);
                        long jM3887a = c.m3887a(cls, f3566e);
                        if (jM3887a != 0) {
                            int iM3886a = c.m3886a(jM3887a);
                            for (int i3 = 0; i3 < iM3886a; i3++) {
                                long j2 = i3;
                                long j3 = f3570i;
                                Long.signum(j2);
                                long j4 = (j2 * j3) + jM3887a + f3571j;
                                c.m3890a(method, f3562a, j4);
                                if (C2787m.m3318a("006HkgfkIg2fk4kRki").equals(method.getName())) {
                                    c.m3890a(declaredConstructor, f3562a, j4);
                                    c.m3891a(declaredConstructor, f3563b, cls);
                                    if (m3834a(declaredConstructor.getParameterTypes(), objArr)) {
                                        try {
                                            t2 = (T) declaredConstructor.newInstance(objArr);
                                            m3836c();
                                        } catch (Throwable unused) {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        m3836c();
                        throw new NoSuchMethodException("n1");
                    }
                    throw new Throwable("x22");
                }
                throw new Throwable("x1 " + f3574m + "|" + zM3835b);
            } finally {
            }
            return t2;
        }

        /* renamed from: a */
        public static synchronized <T> T m3828a(String str, Object obj, String str2, Object... objArr) throws Throwable {
            return (T) m3825a(Class.forName(str), obj, str2, objArr);
        }

        /* renamed from: a */
        public static synchronized <T> T m3825a(Class<?> cls, Object obj, String str, Object... objArr) throws Throwable {
            Method method;
            T t2;
            try {
                boolean zM3835b = m3835b();
                if (f3574m && zM3835b) {
                    Method[] declaredMethods = b.e.class.getDeclaredMethods();
                    int length = declaredMethods.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            method = null;
                            break;
                        }
                        method = declaredMethods[i2];
                        if (method.getReturnType() != Object.class) {
                            i2++;
                        }
                    }
                    if (method != null) {
                        method.setAccessible(true);
                        long jM3887a = c.m3887a(cls, f3566e);
                        if (jM3887a != 0) {
                            int iM3886a = c.m3886a(jM3887a);
                            for (int i3 = 0; i3 < iM3886a; i3++) {
                                long j2 = i3;
                                long j3 = f3570i;
                                Long.signum(j2);
                                c.m3890a(method, f3562a, (j2 * j3) + jM3887a + f3571j);
                                if (str.equals(method.getName()) && m3834a(method.getParameterTypes(), objArr)) {
                                    try {
                                        t2 = (T) method.invoke(obj, objArr);
                                        m3836c();
                                    } catch (Throwable unused) {
                                        continue;
                                    }
                                }
                            }
                        }
                        m3836c();
                        throw new NoSuchMethodException("n2");
                    }
                    throw new Throwable("x22");
                }
                throw new Throwable("x2 " + f3574m + "|" + zM3835b);
            } finally {
            }
            return t2;
        }

        /* renamed from: a */
        public static synchronized <T> T m3829a(String str, String str2, Object obj) throws Throwable {
            return (T) m3826a(Class.forName(str), str2, obj);
        }

        /* renamed from: a */
        public static synchronized <T> T m3826a(Class<?> cls, String str, Object obj) throws Throwable {
            MethodHandle methodHandleUnreflectGetter;
            T t2;
            try {
                boolean zM3835b = m3835b();
                if (f3574m && zM3835b) {
                    if (DH.SyncMtd.getOSVersionIntForFly() >= 26) {
                        for (Field field : b.h.class.getDeclaredFields()) {
                            if (field.getType() == Integer.TYPE && (obj != null || (field.getModifiers() & 8) != 0)) {
                                field.setAccessible(true);
                                methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(field);
                                break;
                            }
                        }
                        methodHandleUnreflectGetter = null;
                        if (methodHandleUnreflectGetter != null) {
                            long jM3887a = c.m3887a(cls, obj == null ? f3568g : f3567f);
                            if (jM3887a != 0) {
                                int iM3886a = c.m3886a(jM3887a);
                                for (int i2 = 0; i2 < iM3886a; i2++) {
                                    long j2 = i2;
                                    long j3 = f3572k;
                                    Long.signum(j2);
                                    c.m3890a(methodHandleUnreflectGetter, f3564c, (j2 * j3) + jM3887a + f3573l);
                                    c.m3891a(methodHandleUnreflectGetter, f3565d, (Object) null);
                                    try {
                                        MethodHandles.Lookup lookup = MethodHandles.lookup();
                                        Method method = lookup.getClass().getMethod(C2787m.m3318a("012CflYh<ffRhfi7hnfkfl?hek"), C2845j.m4003a());
                                        method.setAccessible(true);
                                        method.invoke(lookup, methodHandleUnreflectGetter);
                                    } catch (Throwable unused) {
                                    }
                                    Field field2 = (Field) c.m3893b(c.m3893b(methodHandleUnreflectGetter, f3565d), f3569h);
                                    if (field2.getName().equals(str)) {
                                        field2.setAccessible(true);
                                        try {
                                            t2 = (T) field2.get(obj);
                                            m3836c();
                                        } catch (Throwable unused2) {
                                            continue;
                                        }
                                    }
                                }
                            }
                            m3836c();
                            throw new NoSuchMethodException("n3");
                        }
                        throw new Throwable("x34");
                    }
                    throw new Throwable("x33");
                }
                throw new Throwable("x3 " + f3574m + "|" + zM3835b);
            } catch (Throwable th) {
                throw th;
            }
            return t2;
        }

        /* renamed from: a */
        private static boolean m3833a(String str, long j2) {
            if (j2 != 0) {
                return false;
            }
            try {
                String str2 = str + j2 + "|";
                C2841f.m3981a("3xu ckZr " + str2.substring(0, str2.length() - 1), new String[0]);
            } catch (Throwable unused) {
            }
            return true;
        }

        /* renamed from: a */
        private static boolean m3834a(Class<?>[] clsArr, Object[] objArr) {
            if ((clsArr != null && clsArr.length != 0) || (objArr != null && objArr.length != 0)) {
                if (clsArr.length != objArr.length) {
                    return false;
                }
                for (int i2 = 0; i2 < clsArr.length; i2++) {
                    if (clsArr[i2].isPrimitive()) {
                        Class<?> cls = clsArr[i2];
                        if (cls == Integer.TYPE && !(objArr[i2] instanceof Integer)) {
                            return false;
                        }
                        if (cls == Byte.TYPE && !(objArr[i2] instanceof Byte)) {
                            return false;
                        }
                        if (cls == Character.TYPE && !(objArr[i2] instanceof Character)) {
                            return false;
                        }
                        if (cls == Boolean.TYPE && !(objArr[i2] instanceof Boolean)) {
                            return false;
                        }
                        if (cls == Double.TYPE && !(objArr[i2] instanceof Double)) {
                            return false;
                        }
                        if (cls == Float.TYPE && !(objArr[i2] instanceof Float)) {
                            return false;
                        }
                        if (cls == Long.TYPE && !(objArr[i2] instanceof Long)) {
                            return false;
                        }
                        if (cls == Short.TYPE && !(objArr[i2] instanceof Short)) {
                            return false;
                        }
                    } else {
                        Object obj = objArr[i2];
                        if (obj != null && !clsArr[i2].isInstance(obj)) {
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
            private boolean f3575a;
        }

        /* renamed from: cn.fly.tools.a.c$b$b, reason: collision with other inner class name */
        public static final class C2937b {

            /* renamed from: a */
            private transient ClassLoader f3576a;

            /* renamed from: b */
            private transient Class<?> f3577b;

            /* renamed from: c */
            private transient Object f3578c;

            /* renamed from: d */
            private transient Object f3579d;

            /* renamed from: e */
            private transient Object[] f3580e;

            /* renamed from: f */
            private transient String f3581f;

            /* renamed from: g */
            private transient Class<?> f3582g;

            /* renamed from: h */
            private transient Object f3583h;

            /* renamed from: i */
            private transient long f3584i;

            /* renamed from: j */
            private transient long f3585j;

            /* renamed from: k */
            private transient long f3586k;

            /* renamed from: l */
            private transient int f3587l;

            /* renamed from: m */
            private transient int f3588m;

            /* renamed from: n */
            private transient int f3589n;

            /* renamed from: o */
            private transient int f3590o;

            /* renamed from: p */
            private transient int f3591p;

            /* renamed from: q */
            private volatile transient int f3592q;

            /* renamed from: r */
            private transient int f3593r;

            /* renamed from: s */
            private transient int f3594s;

            /* renamed from: t */
            private transient int f3595t;

            /* renamed from: u */
            private transient int f3596u;

            /* renamed from: v */
            private transient int f3597v;

            /* renamed from: w */
            private transient int f3598w;

            /* renamed from: x */
            private transient int f3599x;

            /* renamed from: y */
            private transient short f3600y;

            /* renamed from: z */
            private transient short f3601z;
        }

        /* renamed from: cn.fly.tools.a.c$b$c */
        public static final class c extends a {

            /* renamed from: a */
            private C2937b f3602a;

            /* renamed from: b */
            private C2937b f3603b;

            /* renamed from: c */
            private Object[] f3604c;

            /* renamed from: d */
            private long f3605d;

            /* renamed from: e */
            private int f3606e;
        }

        /* renamed from: cn.fly.tools.a.c$b$d */
        public static final class d {

            /* renamed from: a */
            private final f f3607a = null;

            /* renamed from: b */
            private final Member f3608b = null;
        }

        /* renamed from: cn.fly.tools.a.c$b$e */
        public static class e {
            private e(Object... objArr) {
                throw new IllegalStateException("i2");
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: b */
            public static Object m3873b(Object... objArr) {
                throw new IllegalStateException("i1");
            }
        }

        /* renamed from: cn.fly.tools.a.c$b$f */
        public static class f {

            /* renamed from: d */
            private MethodType f3612d;

            /* renamed from: e */
            private f f3613e;

            /* renamed from: c */
            private final MethodType f3611c = null;

            /* renamed from: a */
            protected final int f3609a = 0;

            /* renamed from: b */
            protected final long f3610b = 0;
        }

        /* renamed from: cn.fly.tools.a.c$b$g */
        public static final class g extends f {

            /* renamed from: c */
            private final C2937b f3614c = null;
        }

        /* renamed from: cn.fly.tools.a.c$b$h */
        public static class h {

            /* renamed from: a */
            private static int f3615a;

            /* renamed from: b */
            private static int f3616b;

            /* renamed from: c */
            private int f3617c;

            /* renamed from: d */
            private int f3618d;
        }

        /* renamed from: cn.fly.tools.a.c$b$i */
        public static class i {
            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: c */
            public static void m3884c() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: d */
            public static void m3885d() {
            }
        }
    }

    /* renamed from: cn.fly.tools.a.c$c */
    public static class c {

        /* renamed from: a */
        private static Object f3619a;

        /* renamed from: b */
        private static Method f3620b;

        /* renamed from: a */
        public static boolean m3892a() throws Throwable {
            Object objInvoke = m3889a(Class.forName(C2787m.m3318a("015Ihkfi<g'fnfhfkhk.eKfngmXg5hkRfWghWh")), C2787m.m3318a("009?gl^hk8gm!g)hk$f2gh?h"), new Class[0]).invoke(null, null);
            f3619a = objInvoke;
            return objInvoke != null;
        }

        /* renamed from: b */
        public static Object m3893b(Object obj, long j2) throws Throwable {
            return m3889a(f3619a.getClass(), C2787m.m3318a("009-gl!hkQijhhjiYhek"), Object.class, Long.TYPE).invoke(f3619a, obj, Long.valueOf(j2));
        }

        /* renamed from: a */
        public static long m3887a(Object obj, long j2) throws Throwable {
            return ((Long) m3889a(f3619a.getClass(), C2787m.m3318a("007<gl$hk8hgfm@g<gl"), Object.class, Long.TYPE).invoke(f3619a, obj, Long.valueOf(j2))).longValue();
        }

        /* renamed from: a */
        public static void m3890a(Object obj, long j2, long j3) throws Throwable {
            Class<?> cls = f3619a.getClass();
            String strM3318a = C2787m.m3318a("007lSfiIk@hgfm2gCgl");
            Class cls2 = Long.TYPE;
            m3889a(cls, strM3318a, Object.class, cls2, cls2).invoke(f3619a, obj, Long.valueOf(j2), Long.valueOf(j3));
        }

        /* renamed from: a */
        public static void m3891a(Object obj, long j2, Object obj2) throws Throwable {
            m3889a(f3619a.getClass(), C2787m.m3318a("009lKfi3k9ijhhjiGhek"), Object.class, Long.TYPE, Object.class).invoke(f3619a, obj, Long.valueOf(j2), obj2);
        }

        /* renamed from: a */
        public static int m3886a(long j2) throws Throwable {
            return ((Integer) m3889a(f3619a.getClass(), C2787m.m3318a("006Pgl7hkVgg3gk"), Long.TYPE).invoke(f3619a, Long.valueOf(j2))).intValue();
        }

        /* renamed from: a */
        public static long m3888a(Field field) throws Throwable {
            return ((Long) m3889a(f3619a.getClass(), C2787m.m3318a("017Kfmhhji[hek?iefk)hi=feijghghhk;hk"), Field.class).invoke(f3619a, field)).longValue();
        }

        /* renamed from: a */
        private static Method m3889a(Class cls, String str, Class... clsArr) throws Throwable {
            try {
                if (f3620b == null) {
                    f3620b = Class.class.getDeclaredMethod(C2787m.m3318a("017;glAhk hn>heifLfl*hVfeje1hkj+fmfe"), String.class, Class[].class);
                }
                Method method = (Method) f3620b.invoke(cls, str, clsArr);
                method.setAccessible(true);
                return method;
            } catch (Throwable unused) {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            }
        }
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: b */
    public Class mo3819b(String str) throws Throwable {
        return Class.forName(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3823b() {
        try {
            b.f fVar = new b.f();
            String str = ("" + fVar.f3611c + fVar.f3612d + fVar.f3613e + "00") + "" + new b.g().f3614c;
            b.d dVar = new b.d();
            String str2 = str + "" + dVar.f3608b + dVar.f3607a;
            b.C2937b c2937b = new b.C2937b();
            String str3 = (str2 + "" + c2937b.f3576a + c2937b.f3577b + c2937b.f3578c + c2937b.f3579d + Arrays.toString(c2937b.f3580e) + c2937b.f3581f + c2937b.f3582g + c2937b.f3583h + c2937b.f3584i + c2937b.f3585j + c2937b.f3586k + c2937b.f3587l + c2937b.f3588m + c2937b.f3589n + c2937b.f3590o + c2937b.f3591p + c2937b.f3592q + c2937b.f3593r + c2937b.f3594s + c2937b.f3595t + c2937b.f3596u + c2937b.f3597v + c2937b.f3598w + c2937b.f3599x + ((int) c2937b.f3600y) + ((int) c2937b.f3601z)) + "" + new b.a().f3575a;
            b.c cVar = new b.c();
            String str4 = str3 + "" + cVar.f3602a + cVar.f3603b + Arrays.toString(cVar.f3604c) + cVar.f3605d + cVar.f3606e;
            b.h hVar = new b.h();
            String str5 = str4 + "" + hVar.f3617c + hVar.f3618d + b.h.f3615a + b.h.f3616b;
            new b.i();
            b.i.m3884c();
            b.i.m3885d();
            b.e.m3873b(new Object[0]);
            new b.e(new Object[]{str5});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public boolean m3824a(Context context) {
        try {
            return a.m3832a();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3814a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        return (T) a.m3825a((Class<?>) cls, obj, str, objArr);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3816a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        return (T) a.m3828a(str, obj, str2, objArr);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3815a(String str) throws Throwable {
        return (T) a.m3830a(str, new Object[0]);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3817a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        return (T) a.m3829a(str, str2, obj);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3818a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.m3830a(str, objArr);
    }
}
