package cn.fly.tools.p052a;

import android.content.Context;
import android.os.Build;
import cn.fly.commons.C2881x;
import cn.fly.commons.C2883z;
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
public class C2922d implements InterfaceC2919a {

    /* renamed from: cn.fly.tools.a.d$a */
    public static class a {

        /* renamed from: a */
        private static long f3863a;

        /* renamed from: b */
        private static long f3864b;

        /* renamed from: c */
        private static long f3865c;

        /* renamed from: d */
        private static long f3866d;

        /* renamed from: e */
        private static long f3867e;

        /* renamed from: f */
        private static long f3868f;

        /* renamed from: g */
        private static long f3869g;

        /* renamed from: h */
        private static long f3870h;

        /* renamed from: i */
        private static long f3871i;

        /* renamed from: j */
        private static long f3872j;

        /* renamed from: k */
        private static long f3873k;

        /* renamed from: l */
        private static boolean f3874l;

        /* renamed from: a */
        private static synchronized void m4088a(int i9) {
            C2883z.m3695a().m3697a("usf", Integer.valueOf(i9)).m3711h();
        }

        /* renamed from: b */
        private static synchronized boolean m4092b() {
            int iIntValue = ((Integer) C2883z.m3695a().m3702b("usf", -1)).intValue();
            if (iIntValue == 1) {
                C2924f.m4166a("36u ckFe f", new String[0]);
                return false;
            }
            if (iIntValue != -1 && iIntValue != 0) {
                return false;
            }
            m4088a(1);
            return true;
        }

        /* renamed from: c */
        private static synchronized void m4093c() {
            m4088a(0);
        }

        /* renamed from: d */
        private static boolean m4094d() {
            try {
                int length = b.f.class.getDeclaredFields().length;
                String str = "f" + length;
                if (length != 5) {
                    C2924f.m4166a("36u ckHpCz " + str, new String[0]);
                    return false;
                }
                int length2 = b.g.class.getDeclaredFields().length;
                String str2 = str + "|f" + length2;
                if (length2 != 3) {
                    C2924f.m4166a("36u ckHpCz " + str2, new String[0]);
                    return false;
                }
                int length3 = b.d.class.getDeclaredFields().length;
                String str3 = str2 + "|f" + length3;
                if (length3 != 2) {
                    C2924f.m4166a("36u ckHpCz " + str3, new String[0]);
                    return false;
                }
                int length4 = b.C7963b.class.getDeclaredFields().length;
                String str4 = str3 + "|f" + length4;
                if (length4 != 25) {
                    C2924f.m4166a("36u ckHpCz " + str4, new String[0]);
                    return false;
                }
                int length5 = b.a.class.getDeclaredFields().length;
                String str5 = str4 + "|f" + length5;
                if (length5 != 1) {
                    C2924f.m4166a("36u ckHpCz " + str5, new String[0]);
                    return false;
                }
                int length6 = b.c.class.getDeclaredFields().length;
                String str6 = str5 + "|f" + length6;
                if (length6 != 5) {
                    C2924f.m4166a("36u ckHpCz " + str6, new String[0]);
                    return false;
                }
                int length7 = b.h.class.getDeclaredFields().length;
                String str7 = str6 + "|f" + length7;
                if (length7 != 4) {
                    C2924f.m4166a("36u ckHpCz " + str7, new String[0]);
                    return false;
                }
                int length8 = b.i.class.getDeclaredMethods().length;
                String str8 = str7 + "|m" + length8;
                if (length8 < 2) {
                    C2924f.m4166a("36u ckHpCz " + str8, new String[0]);
                    return false;
                }
                int length9 = b.e.class.getDeclaredMethods().length;
                String str9 = str8 + "|m" + length9;
                if (length9 >= 1) {
                    return true;
                }
                C2924f.m4166a("36u ckHpCz " + str9, new String[0]);
                return false;
            } catch (Throwable th) {
                C2924f.m4167a(th);
                return false;
            }
        }

        /* renamed from: a */
        public static synchronized boolean m4089a() throws Throwable {
            Field[] declaredFields;
            C2924f.m4166a("36u ck", new String[0]);
            if (Build.VERSION.SDK_INT < 29) {
                return false;
            }
            if (c.m4149a()) {
                if (!m4092b() || !m4094d()) {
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
                            f3863a = c.m4145a(field);
                            break;
                        }
                        i9++;
                    }
                } catch (Throwable unused) {
                }
                if (m4090a("", f3863a)) {
                    return false;
                }
                int length2 = declaredFields.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        break;
                    }
                    Field field2 = declaredFields[i10];
                    if (field2.getType() == b.C7963b.class) {
                        f3864b = c.m4145a(field2);
                        break;
                    }
                    i10++;
                }
                if (m4090a("", f3864b)) {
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
                        f3865c = c.m4145a(field3);
                        break;
                    }
                    i11++;
                }
                if (m4090a("", f3865c)) {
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
                    if (field4.getType() == b.C7963b.class) {
                        f3866d = c.m4145a(field4);
                        break;
                    }
                    i12++;
                }
                if (m4090a("", f3866d)) {
                    return false;
                }
                Field[] declaredFields4 = b.C7963b.class.getDeclaredFields();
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
                            f3868f = c.m4145a(field5);
                            i14++;
                        } else if (i14 == 2) {
                            f3867e = c.m4145a(field5);
                            break;
                        }
                    }
                    i13++;
                }
                if (m4090a("", f3868f)) {
                    return false;
                }
                if (m4090a("", f3867e)) {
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
                        f3869g = c.m4145a(field6);
                        break;
                    }
                    i15++;
                }
                if (m4090a("", f3869g)) {
                    return false;
                }
                Method[] declaredMethods = b.i.class.getDeclaredMethods();
                int length7 = declaredMethods.length;
                long jM4144a = 0;
                long jM4144a2 = 0;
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
                            jM4144a2 = c.m4144a(MethodHandles.lookup().unreflect(method), f3865c);
                            i17++;
                        } else if (i17 == 2) {
                            method.setAccessible(true);
                            jM4144a = c.m4144a(MethodHandles.lookup().unreflect(method), f3865c);
                            break;
                        }
                    }
                    i16++;
                }
                long j9 = jM4144a - jM4144a2;
                f3870h = j9;
                if (m4090a("", j9)) {
                    return false;
                }
                long jM4144a3 = (jM4144a2 - c.m4144a(b.i.class, f3867e)) - f3870h;
                f3871i = jM4144a3;
                if (m4090a("", jM4144a3)) {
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
                long jM4144a4 = c.m4144a(methodHandleUnreflectGetter2, f3865c);
                long jM4144a5 = c.m4144a(methodHandleUnreflectGetter, f3865c) - jM4144a4;
                f3872j = jM4144a5;
                if (m4090a("", jM4144a5)) {
                    return false;
                }
                long jM4144a6 = jM4144a4 - c.m4144a(b.h.class, f3868f);
                f3873k = jM4144a6;
                if (m4090a("", jM4144a6)) {
                    return false;
                }
                C2922d.m4080b();
                m4093c();
            }
            f3874l = true;
            return true;
        }

        /* renamed from: a */
        public static synchronized <T> T m4087a(String str, Object... objArr) throws Throwable {
            return (T) m4084a(Class.forName(str), objArr);
        }

        /* renamed from: a */
        public static synchronized <T> T m4084a(Class<?> cls, Object... objArr) throws Throwable {
            Method method;
            T t9;
            try {
                boolean zM4092b = m4092b();
                if (f3874l && zM4092b) {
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
                        long jM4144a = c.m4144a(cls, f3867e);
                        if (jM4144a != 0) {
                            int iM4143a = c.m4143a(jM4144a);
                            for (int i10 = 0; i10 < iM4143a; i10++) {
                                long j9 = i10;
                                long j10 = f3870h;
                                Long.signum(j9);
                                long j11 = (j9 * j10) + jM4144a + f3871i;
                                c.m4147a(method, f3863a, j11);
                                if (C2881x.m3681b("006ShdchLd<ch!h4hf").equals(method.getName())) {
                                    c.m4147a(declaredConstructor, f3863a, j11);
                                    c.m4148a(declaredConstructor, f3864b, cls);
                                    if (m4091a(declaredConstructor.getParameterTypes(), objArr)) {
                                        try {
                                            t9 = (T) declaredConstructor.newInstance(objArr);
                                            m4093c();
                                        } catch (Throwable unused) {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        m4093c();
                        throw new NoSuchMethodException("n1");
                    }
                    throw new Throwable("x22");
                }
                throw new Throwable("x1 " + f3874l + "|" + zM4092b);
            } finally {
            }
            return t9;
        }

        /* renamed from: a */
        public static synchronized <T> T m4085a(String str, Object obj, String str2, Object... objArr) throws Throwable {
            return (T) m4082a(Class.forName(str), obj, str2, objArr);
        }

        /* renamed from: a */
        public static synchronized <T> T m4082a(Class<?> cls, Object obj, String str, Object... objArr) throws Throwable {
            Method method;
            T t9;
            try {
                boolean zM4092b = m4092b();
                if (f3874l && zM4092b) {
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
                        long jM4144a = c.m4144a(cls, f3867e);
                        if (jM4144a != 0) {
                            int iM4143a = c.m4143a(jM4144a);
                            for (int i10 = 0; i10 < iM4143a; i10++) {
                                long j9 = i10;
                                long j10 = f3870h;
                                Long.signum(j9);
                                c.m4147a(method, f3863a, (j9 * j10) + jM4144a + f3871i);
                                if (str.equals(method.getName()) && m4091a(method.getParameterTypes(), objArr)) {
                                    try {
                                        t9 = (T) method.invoke(obj, objArr);
                                        m4093c();
                                    } catch (Throwable unused) {
                                        continue;
                                    }
                                }
                            }
                        }
                        m4093c();
                        throw new NoSuchMethodException("n2");
                    }
                    throw new Throwable("x22");
                }
                throw new Throwable("x2 " + f3874l + "|" + zM4092b);
            } finally {
            }
            return t9;
        }

        /* renamed from: a */
        public static synchronized <T> T m4086a(String str, String str2, Object obj) throws Throwable {
            return (T) m4083a(Class.forName(str), str2, obj);
        }

        /* renamed from: a */
        public static synchronized <T> T m4083a(Class<?> cls, String str, Object obj) throws Throwable {
            MethodHandle methodHandleUnreflectGetter;
            T t9;
            try {
                boolean zM4092b = m4092b();
                if (f3874l && zM4092b) {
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
                            long jM4144a = c.m4144a(cls, f3868f);
                            if (jM4144a != 0) {
                                int iM4143a = c.m4143a(jM4144a);
                                for (int i9 = 0; i9 < iM4143a; i9++) {
                                    long j9 = i9;
                                    long j10 = f3872j;
                                    Long.signum(j9);
                                    c.m4147a(methodHandleUnreflectGetter, f3865c, (j9 * j10) + jM4144a + f3873k);
                                    c.m4148a(methodHandleUnreflectGetter, f3866d, (Object) null);
                                    try {
                                        MethodHandles.Lookup lookup = MethodHandles.lookup();
                                        Method method = lookup.getClass().getMethod(C2881x.m3681b("0121ciYe>ccKecf(ekchciBebh"), C2928j.m4188a());
                                        method.setAccessible(true);
                                        method.invoke(lookup, methodHandleUnreflectGetter);
                                    } catch (Throwable unused) {
                                    }
                                    Field field2 = (Field) c.m4150b(c.m4150b(methodHandleUnreflectGetter, f3866d), f3869g);
                                    if (field2.getName().equals(str)) {
                                        field2.setAccessible(true);
                                        try {
                                            t9 = (T) field2.get(obj);
                                            m4093c();
                                        } catch (Throwable unused2) {
                                            continue;
                                        }
                                    }
                                }
                            }
                            m4093c();
                            throw new NoSuchMethodException("n3");
                        }
                        throw new Throwable("x34");
                    }
                    throw new Throwable("x33");
                }
                throw new Throwable("x3 " + f3874l + "|" + zM4092b);
            } catch (Throwable th) {
                throw th;
            }
            return t9;
        }

        /* renamed from: a */
        private static boolean m4090a(String str, long j9) {
            if (j9 != 0) {
                return false;
            }
            try {
                String str2 = str + j9 + "|";
                C2924f.m4166a("36u ckZr " + str2.substring(0, str2.length() - 1), new String[0]);
            } catch (Throwable unused) {
            }
            return true;
        }

        /* renamed from: a */
        private static boolean m4091a(Class<?>[] clsArr, Object[] objArr) {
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

    /* renamed from: cn.fly.tools.a.d$b */
    public static class b {

        /* renamed from: cn.fly.tools.a.d$b$a */
        public static class a {

            /* renamed from: a */
            private boolean f3875a;
        }

        /* renamed from: cn.fly.tools.a.d$b$b, reason: collision with other inner class name */
        public static final class C7963b {

            /* renamed from: a */
            private transient ClassLoader f3876a;

            /* renamed from: b */
            private transient Class<?> f3877b;

            /* renamed from: c */
            private transient Object f3878c;

            /* renamed from: d */
            private transient Object f3879d;

            /* renamed from: e */
            private transient Object[] f3880e;

            /* renamed from: f */
            private transient String f3881f;

            /* renamed from: g */
            private transient Class<?> f3882g;

            /* renamed from: h */
            private transient Object f3883h;

            /* renamed from: i */
            private transient long f3884i;

            /* renamed from: j */
            private transient long f3885j;

            /* renamed from: k */
            private transient int f3886k;

            /* renamed from: l */
            private transient int f3887l;

            /* renamed from: m */
            private transient int f3888m;

            /* renamed from: n */
            private transient int f3889n;

            /* renamed from: o */
            private transient int f3890o;

            /* renamed from: p */
            private volatile transient int f3891p;

            /* renamed from: q */
            private transient int f3892q;

            /* renamed from: r */
            private transient int f3893r;

            /* renamed from: s */
            private transient int f3894s;

            /* renamed from: t */
            private transient int f3895t;

            /* renamed from: u */
            private transient int f3896u;

            /* renamed from: v */
            private transient int f3897v;

            /* renamed from: w */
            private transient int f3898w;

            /* renamed from: x */
            private transient short f3899x;

            /* renamed from: y */
            private transient short f3900y;
        }

        /* renamed from: cn.fly.tools.a.d$b$c */
        public static final class c extends a {

            /* renamed from: a */
            private C7963b f3901a;

            /* renamed from: b */
            private C7963b f3902b;

            /* renamed from: c */
            private Object[] f3903c;

            /* renamed from: d */
            private long f3904d;

            /* renamed from: e */
            private int f3905e;
        }

        /* renamed from: cn.fly.tools.a.d$b$d */
        public static final class d {

            /* renamed from: a */
            private final f f3906a = null;

            /* renamed from: b */
            private final Member f3907b = null;
        }

        /* renamed from: cn.fly.tools.a.d$b$e */
        public static class e {
            private e(Object... objArr) {
                throw new IllegalStateException("i2");
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: b */
            public static Object m4129b(Object... objArr) {
                throw new IllegalStateException("i1");
            }
        }

        /* renamed from: cn.fly.tools.a.d$b$f */
        public static class f {

            /* renamed from: d */
            private f f3911d;

            /* renamed from: e */
            private f f3912e;

            /* renamed from: c */
            private final MethodType f3910c = null;

            /* renamed from: a */
            protected final int f3908a = 0;

            /* renamed from: b */
            protected final long f3909b = 0;
        }

        /* renamed from: cn.fly.tools.a.d$b$g */
        public static final class g extends f {

            /* renamed from: c */
            private final Field f3913c = null;

            /* renamed from: d */
            private final C7963b f3914d = null;

            /* renamed from: e */
            private final long f3915e = 0;
        }

        /* renamed from: cn.fly.tools.a.d$b$h */
        public static class h {

            /* renamed from: a */
            private static int f3916a;

            /* renamed from: b */
            private static int f3917b;

            /* renamed from: c */
            private int f3918c;

            /* renamed from: d */
            private int f3919d;
        }

        /* renamed from: cn.fly.tools.a.d$b$i */
        public static class i {
            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: c */
            public static void m4141c() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: d */
            public static void m4142d() {
            }
        }
    }

    /* renamed from: cn.fly.tools.a.d$c */
    public static class c {

        /* renamed from: a */
        private static Object f3920a;

        /* renamed from: b */
        private static Method f3921b;

        /* renamed from: a */
        public static boolean m4149a() throws Throwable {
            Object objInvoke = m4146a(Class.forName(C2881x.m3681b("015Hehcf1dZckcecheh%b ckdj6d!eh@c8de9e")), C2881x.m3681b("009Edi_eh4dj@d.ehKc'de6e"), new Class[0]).invoke(null, null);
            f3920a = objInvoke;
            return objInvoke != null;
        }

        /* renamed from: b */
        public static Object m4150b(Object obj, long j9) throws Throwable {
            return m4146a(f3920a.getClass(), C2881x.m3681b("009?di:eh0fgeegf@ebh"), Object.class, Long.TYPE).invoke(f3920a, obj, Long.valueOf(j9));
        }

        /* renamed from: a */
        public static long m4144a(Object obj, long j9) throws Throwable {
            return ((Long) m4146a(f3920a.getClass(), C2881x.m3681b("007AdiDeh2edcj*dQdi"), Object.class, Long.TYPE).invoke(f3920a, obj, Long.valueOf(j9))).longValue();
        }

        /* renamed from: a */
        public static void m4147a(Object obj, long j9, long j10) throws Throwable {
            Class<?> cls = f3920a.getClass();
            String strM3681b = C2881x.m3681b("007i(cf1h-edcj:d]di");
            Class cls2 = Long.TYPE;
            m4146a(cls, strM3681b, Object.class, cls2, cls2).invoke(f3920a, obj, Long.valueOf(j9), Long.valueOf(j10));
        }

        /* renamed from: a */
        public static void m4148a(Object obj, long j9, Object obj2) throws Throwable {
            m4146a(f3920a.getClass(), C2881x.m3681b("009iHcf>h fgeegfHebh"), Object.class, Long.TYPE, Object.class).invoke(f3920a, obj, Long.valueOf(j9), obj2);
        }

        /* renamed from: a */
        public static int m4143a(long j9) throws Throwable {
            return ((Integer) m4146a(f3920a.getClass(), C2881x.m3681b("006Edi,eh8ddTdh"), Long.TYPE).invoke(f3920a, Long.valueOf(j9))).intValue();
        }

        /* renamed from: a */
        public static long m4145a(Field field) throws Throwable {
            return ((Long) m4146a(f3920a.getClass(), C2881x.m3681b("017 cjeegfFebh9fbch9ef*cbfgdedeeh.eh"), Field.class).invoke(f3920a, field)).longValue();
        }

        /* renamed from: a */
        private static Method m4146a(Class cls, String str, Class... clsArr) throws Throwable {
            try {
                if (f3921b == null) {
                    f3921b = Class.class.getDeclaredMethod(C2881x.m3681b("0178di'ehOekYebfcAci.eVcbgbPehgPcjcb"), String.class, Class[].class);
                }
                Method method = (Method) f3921b.invoke(cls, str, clsArr);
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
    public static void m4080b() {
        try {
            b.f fVar = new b.f();
            String str = "" + fVar.f3910c + fVar.f3911d + fVar.f3912e + "00";
            b.g gVar = new b.g();
            String str2 = str + "" + gVar.f3914d + gVar.f3913c + 0L;
            b.d dVar = new b.d();
            String str3 = str2 + "" + dVar.f3907b + dVar.f3906a;
            b.C7963b c7963b = new b.C7963b();
            String str4 = (str3 + "" + c7963b.f3876a + c7963b.f3877b + c7963b.f3878c + c7963b.f3879d + Arrays.toString(c7963b.f3880e) + c7963b.f3881f + c7963b.f3882g + c7963b.f3883h + c7963b.f3885j + c7963b.f3884i + c7963b.f3886k + c7963b.f3887l + c7963b.f3888m + c7963b.f3889n + c7963b.f3890o + c7963b.f3891p + c7963b.f3892q + c7963b.f3893r + c7963b.f3894s + c7963b.f3895t + c7963b.f3896u + c7963b.f3897v + c7963b.f3898w + ((int) c7963b.f3899x) + ((int) c7963b.f3900y)) + "" + new b.a().f3875a;
            b.c cVar = new b.c();
            String str5 = str4 + "" + cVar.f3901a + cVar.f3902b + Arrays.toString(cVar.f3903c) + cVar.f3904d + cVar.f3905e;
            b.h hVar = new b.h();
            String str6 = str5 + "" + hVar.f3918c + hVar.f3919d + b.h.f3916a + b.h.f3917b;
            new b.i();
            b.i.m4141c();
            b.i.m4142d();
            b.e.m4129b(new Object[0]);
            new b.e(new Object[]{str6});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public boolean m4081a(Context context) {
        try {
            return a.m4089a();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo3999a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        return (T) a.m4082a((Class<?>) cls, obj, str, objArr);
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo4001a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        return (T) a.m4085a(str, obj, str2, objArr);
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo4000a(String str) throws Throwable {
        return (T) a.m4087a(str, new Object[0]);
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo4002a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        return (T) a.m4086a(str, str2, obj);
    }

    @Override // cn.fly.tools.p052a.InterfaceC2919a
    /* renamed from: a */
    public <T> T mo4003a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.m4087a(str, objArr);
    }
}
