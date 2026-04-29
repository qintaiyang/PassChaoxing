package cn.fly.tools.p037a;

import android.content.Context;
import android.os.Build;
import cn.fly.commons.C2798x;
import cn.fly.commons.C2800z;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Arrays;

/* renamed from: cn.fly.tools.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2839d implements InterfaceC2836a {

    /* renamed from: cn.fly.tools.a.d$a */
    public static class a {

        /* renamed from: a */
        private static long f3621a;

        /* renamed from: b */
        private static long f3622b;

        /* renamed from: c */
        private static long f3623c;

        /* renamed from: d */
        private static long f3624d;

        /* renamed from: e */
        private static long f3625e;

        /* renamed from: f */
        private static long f3626f;

        /* renamed from: g */
        private static long f3627g;

        /* renamed from: h */
        private static long f3628h;

        /* renamed from: i */
        private static long f3629i;

        /* renamed from: j */
        private static long f3630j;

        /* renamed from: k */
        private static long f3631k;

        /* renamed from: l */
        private static boolean f3632l;

        /* renamed from: a */
        private static synchronized void m3903a(int i2) {
            C2800z.m3427a().m3429a("usf", Integer.valueOf(i2)).m3443h();
        }

        /* renamed from: b */
        private static synchronized boolean m3907b() {
            int iIntValue = ((Integer) C2800z.m3427a().m3434b("usf", -1)).intValue();
            if (iIntValue == 1) {
                C2841f.m3981a("36u ckFe f", new String[0]);
                return false;
            }
            if (iIntValue != -1 && iIntValue != 0) {
                return false;
            }
            m3903a(1);
            return true;
        }

        /* renamed from: c */
        private static synchronized void m3908c() {
            m3903a(0);
        }

        /* renamed from: d */
        private static boolean m3909d() {
            try {
                int length = b.f.class.getDeclaredFields().length;
                String str = "f" + length;
                if (length != 5) {
                    C2841f.m3981a("36u ckHpCz " + str, new String[0]);
                    return false;
                }
                int length2 = b.g.class.getDeclaredFields().length;
                String str2 = str + "|f" + length2;
                if (length2 != 3) {
                    C2841f.m3981a("36u ckHpCz " + str2, new String[0]);
                    return false;
                }
                int length3 = b.d.class.getDeclaredFields().length;
                String str3 = str2 + "|f" + length3;
                if (length3 != 2) {
                    C2841f.m3981a("36u ckHpCz " + str3, new String[0]);
                    return false;
                }
                int length4 = b.C2938b.class.getDeclaredFields().length;
                String str4 = str3 + "|f" + length4;
                if (length4 != 25) {
                    C2841f.m3981a("36u ckHpCz " + str4, new String[0]);
                    return false;
                }
                int length5 = b.a.class.getDeclaredFields().length;
                String str5 = str4 + "|f" + length5;
                if (length5 != 1) {
                    C2841f.m3981a("36u ckHpCz " + str5, new String[0]);
                    return false;
                }
                int length6 = b.c.class.getDeclaredFields().length;
                String str6 = str5 + "|f" + length6;
                if (length6 != 5) {
                    C2841f.m3981a("36u ckHpCz " + str6, new String[0]);
                    return false;
                }
                int length7 = b.h.class.getDeclaredFields().length;
                String str7 = str6 + "|f" + length7;
                if (length7 != 4) {
                    C2841f.m3981a("36u ckHpCz " + str7, new String[0]);
                    return false;
                }
                int length8 = b.i.class.getDeclaredMethods().length;
                String str8 = str7 + "|m" + length8;
                if (length8 < 2) {
                    C2841f.m3981a("36u ckHpCz " + str8, new String[0]);
                    return false;
                }
                int length9 = b.e.class.getDeclaredMethods().length;
                String str9 = str8 + "|m" + length9;
                if (length9 >= 1) {
                    return true;
                }
                C2841f.m3981a("36u ckHpCz " + str9, new String[0]);
                return false;
            } catch (Throwable th) {
                C2841f.m3982a(th);
                return false;
            }
        }

        /* renamed from: a */
        public static synchronized boolean m3904a() throws Throwable {
            Field[] declaredFields;
            C2841f.m3981a("36u ck", new String[0]);
            if (Build.VERSION.SDK_INT < 29) {
                return false;
            }
            if (c.m3964a()) {
                if (!m3907b() || !m3909d()) {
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
                            f3621a = c.m3960a(field);
                            break;
                        }
                        i2++;
                    }
                } catch (Throwable unused) {
                }
                if (m3905a("", f3621a)) {
                    return false;
                }
                int length2 = declaredFields.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        break;
                    }
                    Field field2 = declaredFields[i3];
                    if (field2.getType() == b.C2938b.class) {
                        f3622b = c.m3960a(field2);
                        break;
                    }
                    i3++;
                }
                if (m3905a("", f3622b)) {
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
                        f3623c = c.m3960a(field3);
                        break;
                    }
                    i4++;
                }
                if (m3905a("", f3623c)) {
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
                    if (field4.getType() == b.C2938b.class) {
                        f3624d = c.m3960a(field4);
                        break;
                    }
                    i5++;
                }
                if (m3905a("", f3624d)) {
                    return false;
                }
                Field[] declaredFields4 = b.C2938b.class.getDeclaredFields();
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
                            f3626f = c.m3960a(field5);
                            i7++;
                        } else if (i7 == 2) {
                            f3625e = c.m3960a(field5);
                            break;
                        }
                    }
                    i6++;
                }
                if (m3905a("", f3626f)) {
                    return false;
                }
                if (m3905a("", f3625e)) {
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
                        f3627g = c.m3960a(field6);
                        break;
                    }
                    i8++;
                }
                if (m3905a("", f3627g)) {
                    return false;
                }
                Method[] declaredMethods = b.i.class.getDeclaredMethods();
                int length7 = declaredMethods.length;
                long jM3959a = 0;
                long jM3959a2 = 0;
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
                            jM3959a2 = c.m3959a(MethodHandles.lookup().unreflect(method), f3623c);
                            i10++;
                        } else if (i10 == 2) {
                            method.setAccessible(true);
                            jM3959a = c.m3959a(MethodHandles.lookup().unreflect(method), f3623c);
                            break;
                        }
                    }
                    i9++;
                }
                long j2 = jM3959a - jM3959a2;
                f3628h = j2;
                if (m3905a("", j2)) {
                    return false;
                }
                long jM3959a3 = (jM3959a2 - c.m3959a(b.i.class, f3625e)) - f3628h;
                f3629i = jM3959a3;
                if (m3905a("", jM3959a3)) {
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
                long jM3959a4 = c.m3959a(methodHandleUnreflectGetter2, f3623c);
                long jM3959a5 = c.m3959a(methodHandleUnreflectGetter, f3623c) - jM3959a4;
                f3630j = jM3959a5;
                if (m3905a("", jM3959a5)) {
                    return false;
                }
                long jM3959a6 = jM3959a4 - c.m3959a(b.h.class, f3626f);
                f3631k = jM3959a6;
                if (m3905a("", jM3959a6)) {
                    return false;
                }
                C2839d.m3895b();
                m3908c();
            }
            f3632l = true;
            return true;
        }

        /* renamed from: a */
        public static synchronized <T> T m3902a(String str, Object... objArr) throws Throwable {
            return (T) m3899a(Class.forName(str), objArr);
        }

        /* renamed from: a */
        public static synchronized <T> T m3899a(Class<?> cls, Object... objArr) throws Throwable {
            Method method;
            T t2;
            try {
                boolean zM3907b = m3907b();
                if (f3632l && zM3907b) {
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
                        long jM3959a = c.m3959a(cls, f3625e);
                        if (jM3959a != 0) {
                            int iM3958a = c.m3958a(jM3959a);
                            for (int i3 = 0; i3 < iM3958a; i3++) {
                                long j2 = i3;
                                long j3 = f3628h;
                                Long.signum(j2);
                                long j4 = (j2 * j3) + jM3959a + f3629i;
                                c.m3962a(method, f3621a, j4);
                                if (C2798x.m3412b("006ShdchLd<ch!h4hf").equals(method.getName())) {
                                    c.m3962a(declaredConstructor, f3621a, j4);
                                    c.m3963a(declaredConstructor, f3622b, cls);
                                    if (m3906a(declaredConstructor.getParameterTypes(), objArr)) {
                                        try {
                                            t2 = (T) declaredConstructor.newInstance(objArr);
                                            m3908c();
                                        } catch (Throwable unused) {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        m3908c();
                        throw new NoSuchMethodException("n1");
                    }
                    throw new Throwable("x22");
                }
                throw new Throwable("x1 " + f3632l + "|" + zM3907b);
            } finally {
            }
            return t2;
        }

        /* renamed from: a */
        public static synchronized <T> T m3900a(String str, Object obj, String str2, Object... objArr) throws Throwable {
            return (T) m3897a(Class.forName(str), obj, str2, objArr);
        }

        /* renamed from: a */
        public static synchronized <T> T m3897a(Class<?> cls, Object obj, String str, Object... objArr) throws Throwable {
            Method method;
            T t2;
            try {
                boolean zM3907b = m3907b();
                if (f3632l && zM3907b) {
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
                        long jM3959a = c.m3959a(cls, f3625e);
                        if (jM3959a != 0) {
                            int iM3958a = c.m3958a(jM3959a);
                            for (int i3 = 0; i3 < iM3958a; i3++) {
                                long j2 = i3;
                                long j3 = f3628h;
                                Long.signum(j2);
                                c.m3962a(method, f3621a, (j2 * j3) + jM3959a + f3629i);
                                if (str.equals(method.getName()) && m3906a(method.getParameterTypes(), objArr)) {
                                    try {
                                        t2 = (T) method.invoke(obj, objArr);
                                        m3908c();
                                    } catch (Throwable unused) {
                                        continue;
                                    }
                                }
                            }
                        }
                        m3908c();
                        throw new NoSuchMethodException("n2");
                    }
                    throw new Throwable("x22");
                }
                throw new Throwable("x2 " + f3632l + "|" + zM3907b);
            } finally {
            }
            return t2;
        }

        /* renamed from: a */
        public static synchronized <T> T m3901a(String str, String str2, Object obj) throws Throwable {
            return (T) m3898a(Class.forName(str), str2, obj);
        }

        /* renamed from: a */
        public static synchronized <T> T m3898a(Class<?> cls, String str, Object obj) throws Throwable {
            MethodHandle methodHandleUnreflectGetter;
            T t2;
            try {
                boolean zM3907b = m3907b();
                if (f3632l && zM3907b) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        for (Field field : b.h.class.getDeclaredFields()) {
                            if (field.getType() == Integer.TYPE && (obj != null || (field.getModifiers() & 8) != 0)) {
                                field.setAccessible(true);
                                methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(field);
                                break;
                            }
                        }
                        methodHandleUnreflectGetter = null;
                        if (methodHandleUnreflectGetter != null) {
                            long jM3959a = c.m3959a(cls, f3626f);
                            if (jM3959a != 0) {
                                int iM3958a = c.m3958a(jM3959a);
                                for (int i2 = 0; i2 < iM3958a; i2++) {
                                    long j2 = i2;
                                    long j3 = f3630j;
                                    Long.signum(j2);
                                    c.m3962a(methodHandleUnreflectGetter, f3623c, (j2 * j3) + jM3959a + f3631k);
                                    c.m3963a(methodHandleUnreflectGetter, f3624d, (Object) null);
                                    try {
                                        MethodHandles.Lookup lookup = MethodHandles.lookup();
                                        Method method = lookup.getClass().getMethod(C2798x.m3412b("0121ciYe>ccKecf(ekchciBebh"), C2845j.m4003a());
                                        method.setAccessible(true);
                                        method.invoke(lookup, methodHandleUnreflectGetter);
                                    } catch (Throwable unused) {
                                    }
                                    Field field2 = (Field) c.m3965b(c.m3965b(methodHandleUnreflectGetter, f3624d), f3627g);
                                    if (field2.getName().equals(str)) {
                                        field2.setAccessible(true);
                                        try {
                                            t2 = (T) field2.get(obj);
                                            m3908c();
                                        } catch (Throwable unused2) {
                                            continue;
                                        }
                                    }
                                }
                            }
                            m3908c();
                            throw new NoSuchMethodException("n3");
                        }
                        throw new Throwable("x34");
                    }
                    throw new Throwable("x33");
                }
                throw new Throwable("x3 " + f3632l + "|" + zM3907b);
            } catch (Throwable th) {
                throw th;
            }
            return t2;
        }

        /* renamed from: a */
        private static boolean m3905a(String str, long j2) {
            if (j2 != 0) {
                return false;
            }
            try {
                String str2 = str + j2 + "|";
                C2841f.m3981a("36u ckZr " + str2.substring(0, str2.length() - 1), new String[0]);
            } catch (Throwable unused) {
            }
            return true;
        }

        /* renamed from: a */
        private static boolean m3906a(Class<?>[] clsArr, Object[] objArr) {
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

    /* renamed from: cn.fly.tools.a.d$b */
    public static class b {

        /* renamed from: cn.fly.tools.a.d$b$a */
        public static class a {

            /* renamed from: a */
            private boolean f3633a;
        }

        /* renamed from: cn.fly.tools.a.d$b$b, reason: collision with other inner class name */
        public static final class C2938b {

            /* renamed from: a */
            private transient ClassLoader f3634a;

            /* renamed from: b */
            private transient Class<?> f3635b;

            /* renamed from: c */
            private transient Object f3636c;

            /* renamed from: d */
            private transient Object f3637d;

            /* renamed from: e */
            private transient Object[] f3638e;

            /* renamed from: f */
            private transient String f3639f;

            /* renamed from: g */
            private transient Class<?> f3640g;

            /* renamed from: h */
            private transient Object f3641h;

            /* renamed from: i */
            private transient long f3642i;

            /* renamed from: j */
            private transient long f3643j;

            /* renamed from: k */
            private transient int f3644k;

            /* renamed from: l */
            private transient int f3645l;

            /* renamed from: m */
            private transient int f3646m;

            /* renamed from: n */
            private transient int f3647n;

            /* renamed from: o */
            private transient int f3648o;

            /* renamed from: p */
            private volatile transient int f3649p;

            /* renamed from: q */
            private transient int f3650q;

            /* renamed from: r */
            private transient int f3651r;

            /* renamed from: s */
            private transient int f3652s;

            /* renamed from: t */
            private transient int f3653t;

            /* renamed from: u */
            private transient int f3654u;

            /* renamed from: v */
            private transient int f3655v;

            /* renamed from: w */
            private transient int f3656w;

            /* renamed from: x */
            private transient short f3657x;

            /* renamed from: y */
            private transient short f3658y;
        }

        /* renamed from: cn.fly.tools.a.d$b$c */
        public static final class c extends a {

            /* renamed from: a */
            private C2938b f3659a;

            /* renamed from: b */
            private C2938b f3660b;

            /* renamed from: c */
            private Object[] f3661c;

            /* renamed from: d */
            private long f3662d;

            /* renamed from: e */
            private int f3663e;
        }

        /* renamed from: cn.fly.tools.a.d$b$d */
        public static final class d {

            /* renamed from: a */
            private final f f3664a = null;

            /* renamed from: b */
            private final Member f3665b = null;
        }

        /* renamed from: cn.fly.tools.a.d$b$e */
        public static class e {
            private e(Object... objArr) {
                throw new IllegalStateException("i2");
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: b */
            public static Object m3944b(Object... objArr) {
                throw new IllegalStateException("i1");
            }
        }

        /* renamed from: cn.fly.tools.a.d$b$f */
        public static class f {

            /* renamed from: d */
            private f f3669d;

            /* renamed from: e */
            private f f3670e;

            /* renamed from: c */
            private final MethodType f3668c = null;

            /* renamed from: a */
            protected final int f3666a = 0;

            /* renamed from: b */
            protected final long f3667b = 0;
        }

        /* renamed from: cn.fly.tools.a.d$b$g */
        public static final class g extends f {

            /* renamed from: c */
            private final Field f3671c = null;

            /* renamed from: d */
            private final C2938b f3672d = null;

            /* renamed from: e */
            private final long f3673e = 0;
        }

        /* renamed from: cn.fly.tools.a.d$b$h */
        public static class h {

            /* renamed from: a */
            private static int f3674a;

            /* renamed from: b */
            private static int f3675b;

            /* renamed from: c */
            private int f3676c;

            /* renamed from: d */
            private int f3677d;
        }

        /* renamed from: cn.fly.tools.a.d$b$i */
        public static class i {
            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: c */
            public static void m3956c() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: d */
            public static void m3957d() {
            }
        }
    }

    /* renamed from: cn.fly.tools.a.d$c */
    public static class c {

        /* renamed from: a */
        private static Object f3678a;

        /* renamed from: b */
        private static Method f3679b;

        /* renamed from: a */
        public static boolean m3964a() throws Throwable {
            Object objInvoke = m3961a(Class.forName(C2798x.m3412b("015Hehcf1dZckcecheh%b ckdj6d!eh@c8de9e")), C2798x.m3412b("009Edi_eh4dj@d.ehKc'de6e"), new Class[0]).invoke(null, null);
            f3678a = objInvoke;
            return objInvoke != null;
        }

        /* renamed from: b */
        public static Object m3965b(Object obj, long j2) throws Throwable {
            return m3961a(f3678a.getClass(), C2798x.m3412b("009?di:eh0fgeegf@ebh"), Object.class, Long.TYPE).invoke(f3678a, obj, Long.valueOf(j2));
        }

        /* renamed from: a */
        public static long m3959a(Object obj, long j2) throws Throwable {
            return ((Long) m3961a(f3678a.getClass(), C2798x.m3412b("007AdiDeh2edcj*dQdi"), Object.class, Long.TYPE).invoke(f3678a, obj, Long.valueOf(j2))).longValue();
        }

        /* renamed from: a */
        public static void m3962a(Object obj, long j2, long j3) throws Throwable {
            Class<?> cls = f3678a.getClass();
            String strM3412b = C2798x.m3412b("007i(cf1h-edcj:d]di");
            Class cls2 = Long.TYPE;
            m3961a(cls, strM3412b, Object.class, cls2, cls2).invoke(f3678a, obj, Long.valueOf(j2), Long.valueOf(j3));
        }

        /* renamed from: a */
        public static void m3963a(Object obj, long j2, Object obj2) throws Throwable {
            m3961a(f3678a.getClass(), C2798x.m3412b("009iHcf>h fgeegfHebh"), Object.class, Long.TYPE, Object.class).invoke(f3678a, obj, Long.valueOf(j2), obj2);
        }

        /* renamed from: a */
        public static int m3958a(long j2) throws Throwable {
            return ((Integer) m3961a(f3678a.getClass(), C2798x.m3412b("006Edi,eh8ddTdh"), Long.TYPE).invoke(f3678a, Long.valueOf(j2))).intValue();
        }

        /* renamed from: a */
        public static long m3960a(Field field) throws Throwable {
            return ((Long) m3961a(f3678a.getClass(), C2798x.m3412b("017 cjeegfFebh9fbch9ef*cbfgdedeeh.eh"), Field.class).invoke(f3678a, field)).longValue();
        }

        /* renamed from: a */
        private static Method m3961a(Class cls, String str, Class... clsArr) throws Throwable {
            try {
                if (f3679b == null) {
                    f3679b = Class.class.getDeclaredMethod(C2798x.m3412b("0178di'ehOekYebfcAci.eVcbgbPehgPcjcb"), String.class, Class[].class);
                }
                Method method = (Method) f3679b.invoke(cls, str, clsArr);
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
    public static void m3895b() {
        try {
            b.f fVar = new b.f();
            String str = "" + fVar.f3668c + fVar.f3669d + fVar.f3670e + "00";
            b.g gVar = new b.g();
            String str2 = str + "" + gVar.f3672d + gVar.f3671c + 0L;
            b.d dVar = new b.d();
            String str3 = str2 + "" + dVar.f3665b + dVar.f3664a;
            b.C2938b c2938b = new b.C2938b();
            String str4 = (str3 + "" + c2938b.f3634a + c2938b.f3635b + c2938b.f3636c + c2938b.f3637d + Arrays.toString(c2938b.f3638e) + c2938b.f3639f + c2938b.f3640g + c2938b.f3641h + c2938b.f3643j + c2938b.f3642i + c2938b.f3644k + c2938b.f3645l + c2938b.f3646m + c2938b.f3647n + c2938b.f3648o + c2938b.f3649p + c2938b.f3650q + c2938b.f3651r + c2938b.f3652s + c2938b.f3653t + c2938b.f3654u + c2938b.f3655v + c2938b.f3656w + ((int) c2938b.f3657x) + ((int) c2938b.f3658y)) + "" + new b.a().f3633a;
            b.c cVar = new b.c();
            String str5 = str4 + "" + cVar.f3659a + cVar.f3660b + Arrays.toString(cVar.f3661c) + cVar.f3662d + cVar.f3663e;
            b.h hVar = new b.h();
            String str6 = str5 + "" + hVar.f3676c + hVar.f3677d + b.h.f3674a + b.h.f3675b;
            new b.i();
            b.i.m3956c();
            b.i.m3957d();
            b.e.m3944b(new Object[0]);
            new b.e(new Object[]{str6});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public boolean m3896a(Context context) {
        try {
            return a.m3904a();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3814a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        return (T) a.m3897a((Class<?>) cls, obj, str, objArr);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3816a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        return (T) a.m3900a(str, obj, str2, objArr);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3815a(String str) throws Throwable {
        return (T) a.m3902a(str, new Object[0]);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3817a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        return (T) a.m3901a(str, str2, obj);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3818a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.m3902a(str, objArr);
    }
}
