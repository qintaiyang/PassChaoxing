package cn.fly.tools.p085a;

import android.content.Context;
import android.os.Build;
import cn.fly.commons.C3397x;
import cn.fly.commons.C3399z;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Arrays;
import p929rq.C39598f;

/* renamed from: cn.fly.tools.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3438d implements InterfaceC3435a {

    /* renamed from: cn.fly.tools.a.d$a */
    public static class a {

        /* renamed from: a */
        private static long f5570a;

        /* renamed from: b */
        private static long f5571b;

        /* renamed from: c */
        private static long f5572c;

        /* renamed from: d */
        private static long f5573d;

        /* renamed from: e */
        private static long f5574e;

        /* renamed from: f */
        private static long f5575f;

        /* renamed from: g */
        private static long f5576g;

        /* renamed from: h */
        private static long f5577h;

        /* renamed from: i */
        private static long f5578i;

        /* renamed from: j */
        private static long f5579j;

        /* renamed from: k */
        private static long f5580k;

        /* renamed from: l */
        private static boolean f5581l;

        /* renamed from: a */
        private static synchronized void m7379a(int i11) {
            C3399z.m6986a().m6988a("usf", Integer.valueOf(i11)).m7002h();
        }

        /* renamed from: b */
        private static synchronized boolean m7383b() {
            int iIntValue = ((Integer) C3399z.m6986a().m6993b("usf", -1)).intValue();
            if (iIntValue == 1) {
                C3440f.m7457a("36u ckFe f", new String[0]);
                return false;
            }
            if (iIntValue != -1 && iIntValue != 0) {
                return false;
            }
            m7379a(1);
            return true;
        }

        /* renamed from: c */
        private static synchronized void m7384c() {
            m7379a(0);
        }

        /* renamed from: d */
        private static boolean m7385d() {
            try {
                int length = b.f.class.getDeclaredFields().length;
                String str = "" + C39598f.f143720f + length;
                if (length != 5) {
                    C3440f.m7457a("36u ckHpCz " + str, new String[0]);
                    return false;
                }
                int length2 = b.g.class.getDeclaredFields().length;
                String str2 = str + "|f" + length2;
                if (length2 != 3) {
                    C3440f.m7457a("36u ckHpCz " + str2, new String[0]);
                    return false;
                }
                int length3 = b.d.class.getDeclaredFields().length;
                String str3 = str2 + "|f" + length3;
                if (length3 != 2) {
                    C3440f.m7457a("36u ckHpCz " + str3, new String[0]);
                    return false;
                }
                int length4 = b.C42030b.class.getDeclaredFields().length;
                String str4 = str3 + "|f" + length4;
                if (length4 != 25) {
                    C3440f.m7457a("36u ckHpCz " + str4, new String[0]);
                    return false;
                }
                int length5 = b.a.class.getDeclaredFields().length;
                String str5 = str4 + "|f" + length5;
                if (length5 != 1) {
                    C3440f.m7457a("36u ckHpCz " + str5, new String[0]);
                    return false;
                }
                int length6 = b.c.class.getDeclaredFields().length;
                String str6 = str5 + "|f" + length6;
                if (length6 != 5) {
                    C3440f.m7457a("36u ckHpCz " + str6, new String[0]);
                    return false;
                }
                int length7 = b.h.class.getDeclaredFields().length;
                String str7 = str6 + "|f" + length7;
                if (length7 != 4) {
                    C3440f.m7457a("36u ckHpCz " + str7, new String[0]);
                    return false;
                }
                int length8 = b.i.class.getDeclaredMethods().length;
                String str8 = str7 + "|m" + length8;
                if (length8 < 2) {
                    C3440f.m7457a("36u ckHpCz " + str8, new String[0]);
                    return false;
                }
                int length9 = b.e.class.getDeclaredMethods().length;
                String str9 = str8 + "|m" + length9;
                if (length9 >= 1) {
                    return true;
                }
                C3440f.m7457a("36u ckHpCz " + str9, new String[0]);
                return false;
            } catch (Throwable th2) {
                C3440f.m7458a(th2);
                return false;
            }
        }

        /* renamed from: a */
        public static synchronized boolean m7380a() throws Throwable {
            Field[] declaredFields;
            C3440f.m7457a("36u ck", new String[0]);
            if (Build.VERSION.SDK_INT < 29) {
                return false;
            }
            if (c.m7440a()) {
                if (!m7383b() || !m7385d()) {
                    return false;
                }
                try {
                    declaredFields = b.c.class.getDeclaredFields();
                    int length = declaredFields.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            break;
                        }
                        Field field = declaredFields[i11];
                        if (field.getType() == Long.TYPE) {
                            f5570a = c.m7436a(field);
                            break;
                        }
                        i11++;
                    }
                } catch (Throwable unused) {
                }
                if (m7381a("", f5570a)) {
                    return false;
                }
                int length2 = declaredFields.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        break;
                    }
                    Field field2 = declaredFields[i12];
                    if (field2.getType() == b.C42030b.class) {
                        f5571b = c.m7436a(field2);
                        break;
                    }
                    i12++;
                }
                if (m7381a("", f5571b)) {
                    return false;
                }
                Field[] declaredFields2 = b.f.class.getDeclaredFields();
                int length3 = declaredFields2.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length3) {
                        break;
                    }
                    Field field3 = declaredFields2[i13];
                    if (field3.getType() == Long.TYPE) {
                        f5572c = c.m7436a(field3);
                        break;
                    }
                    i13++;
                }
                if (m7381a("", f5572c)) {
                    return false;
                }
                Field[] declaredFields3 = b.g.class.getDeclaredFields();
                int length4 = declaredFields3.length;
                int i14 = 0;
                while (true) {
                    if (i14 >= length4) {
                        break;
                    }
                    Field field4 = declaredFields3[i14];
                    if (field4.getType() == b.C42030b.class) {
                        f5573d = c.m7436a(field4);
                        break;
                    }
                    i14++;
                }
                if (m7381a("", f5573d)) {
                    return false;
                }
                Field[] declaredFields4 = b.C42030b.class.getDeclaredFields();
                int length5 = declaredFields4.length;
                int i15 = 0;
                int i16 = 1;
                while (true) {
                    if (i15 >= length5) {
                        break;
                    }
                    Field field5 = declaredFields4[i15];
                    if (field5.getType() == Long.TYPE) {
                        if (i16 == 1) {
                            f5575f = c.m7436a(field5);
                            i16++;
                        } else if (i16 == 2) {
                            f5574e = c.m7436a(field5);
                            break;
                        }
                    }
                    i15++;
                }
                if (m7381a("", f5575f)) {
                    return false;
                }
                if (m7381a("", f5574e)) {
                    return false;
                }
                Field[] declaredFields5 = b.d.class.getDeclaredFields();
                int length6 = declaredFields5.length;
                int i17 = 0;
                while (true) {
                    if (i17 >= length6) {
                        break;
                    }
                    Field field6 = declaredFields5[i17];
                    if (field6.getType() == Member.class) {
                        f5576g = c.m7436a(field6);
                        break;
                    }
                    i17++;
                }
                if (m7381a("", f5576g)) {
                    return false;
                }
                Method[] declaredMethods = b.i.class.getDeclaredMethods();
                int length7 = declaredMethods.length;
                long jM7435a = 0;
                long jM7435a2 = 0;
                int i18 = 0;
                int i19 = 1;
                while (true) {
                    if (i18 >= length7) {
                        break;
                    }
                    Method method = declaredMethods[i18];
                    if (method.getReturnType() == Void.TYPE) {
                        if (i19 == 1) {
                            method.setAccessible(true);
                            jM7435a2 = c.m7435a(MethodHandles.lookup().unreflect(method), f5572c);
                            i19++;
                        } else if (i19 == 2) {
                            method.setAccessible(true);
                            jM7435a = c.m7435a(MethodHandles.lookup().unreflect(method), f5572c);
                            break;
                        }
                    }
                    i18++;
                }
                long j11 = jM7435a - jM7435a2;
                f5577h = j11;
                if (m7381a("", j11)) {
                    return false;
                }
                long jM7435a3 = (jM7435a2 - c.m7435a(b.i.class, f5574e)) - f5577h;
                f5578i = jM7435a3;
                if (m7381a("", jM7435a3)) {
                    return false;
                }
                Field[] declaredFields6 = b.h.class.getDeclaredFields();
                int length8 = declaredFields6.length;
                MethodHandle methodHandleUnreflectGetter = null;
                MethodHandle methodHandleUnreflectGetter2 = null;
                int i21 = 0;
                int i22 = 1;
                while (true) {
                    if (i21 >= length8) {
                        break;
                    }
                    Field field7 = declaredFields6[i21];
                    if (field7.getType() == Integer.TYPE) {
                        if (i22 == 1) {
                            field7.setAccessible(true);
                            methodHandleUnreflectGetter2 = MethodHandles.lookup().unreflectGetter(field7);
                            i22++;
                        } else if (i22 == 2) {
                            field7.setAccessible(true);
                            methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(field7);
                            break;
                        }
                    }
                    i21++;
                }
                long jM7435a4 = c.m7435a(methodHandleUnreflectGetter2, f5572c);
                long jM7435a5 = c.m7435a(methodHandleUnreflectGetter, f5572c) - jM7435a4;
                f5579j = jM7435a5;
                if (m7381a("", jM7435a5)) {
                    return false;
                }
                long jM7435a6 = jM7435a4 - c.m7435a(b.h.class, f5575f);
                f5580k = jM7435a6;
                if (m7381a("", jM7435a6)) {
                    return false;
                }
                C3438d.m7371b();
                m7384c();
            }
            f5581l = true;
            return true;
        }

        /* renamed from: a */
        public static synchronized <T> T m7378a(String str, Object... objArr) throws Throwable {
            return (T) m7375a(Class.forName(str), objArr);
        }

        /* renamed from: a */
        public static synchronized <T> T m7375a(Class<?> cls, Object... objArr) throws Throwable {
            Method method;
            T t11;
            try {
                boolean zM7383b = m7383b();
                if (f5581l && zM7383b) {
                    Method[] declaredMethods = b.e.class.getDeclaredMethods();
                    int length = declaredMethods.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            method = null;
                            break;
                        }
                        method = declaredMethods[i11];
                        if (method.getReturnType() != Object.class) {
                            i11++;
                        }
                    }
                    if (method != null) {
                        Constructor declaredConstructor = b.e.class.getDeclaredConstructor(Object[].class);
                        declaredConstructor.setAccessible(true);
                        long jM7435a = c.m7435a(cls, f5574e);
                        if (jM7435a != 0) {
                            int iM7434a = c.m7434a(jM7435a);
                            for (int i12 = 0; i12 < iM7434a; i12++) {
                                long j11 = i12;
                                long j12 = f5577h;
                                Long.signum(j11);
                                long j13 = (j11 * j12) + jM7435a + f5578i;
                                c.m7438a(method, f5570a, j13);
                                if (C3397x.m6972b("006ShdchLd<ch!h4hf").equals(method.getName())) {
                                    c.m7438a(declaredConstructor, f5570a, j13);
                                    c.m7439a(declaredConstructor, f5571b, cls);
                                    if (m7382a(declaredConstructor.getParameterTypes(), objArr)) {
                                        try {
                                            t11 = (T) declaredConstructor.newInstance(objArr);
                                            m7384c();
                                        } catch (Throwable unused) {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        m7384c();
                        throw new NoSuchMethodException("n1");
                    }
                    throw new Throwable("x22");
                }
                throw new Throwable("x1 " + f5581l + "|" + zM7383b);
            } finally {
            }
            return t11;
        }

        /* renamed from: a */
        public static synchronized <T> T m7376a(String str, Object obj, String str2, Object... objArr) throws Throwable {
            return (T) m7373a(Class.forName(str), obj, str2, objArr);
        }

        /* renamed from: a */
        public static synchronized <T> T m7373a(Class<?> cls, Object obj, String str, Object... objArr) throws Throwable {
            Method method;
            T t11;
            try {
                boolean zM7383b = m7383b();
                if (f5581l && zM7383b) {
                    Method[] declaredMethods = b.e.class.getDeclaredMethods();
                    int length = declaredMethods.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            method = null;
                            break;
                        }
                        method = declaredMethods[i11];
                        if (method.getReturnType() != Object.class) {
                            i11++;
                        }
                    }
                    if (method != null) {
                        method.setAccessible(true);
                        long jM7435a = c.m7435a(cls, f5574e);
                        if (jM7435a != 0) {
                            int iM7434a = c.m7434a(jM7435a);
                            for (int i12 = 0; i12 < iM7434a; i12++) {
                                long j11 = i12;
                                long j12 = f5577h;
                                Long.signum(j11);
                                c.m7438a(method, f5570a, (j11 * j12) + jM7435a + f5578i);
                                if (str.equals(method.getName()) && m7382a(method.getParameterTypes(), objArr)) {
                                    try {
                                        t11 = (T) method.invoke(obj, objArr);
                                        m7384c();
                                    } catch (Throwable unused) {
                                        continue;
                                    }
                                }
                            }
                        }
                        m7384c();
                        throw new NoSuchMethodException("n2");
                    }
                    throw new Throwable("x22");
                }
                throw new Throwable("x2 " + f5581l + "|" + zM7383b);
            } finally {
            }
            return t11;
        }

        /* renamed from: a */
        public static synchronized <T> T m7377a(String str, String str2, Object obj) throws Throwable {
            return (T) m7374a(Class.forName(str), str2, obj);
        }

        /* renamed from: a */
        public static synchronized <T> T m7374a(Class<?> cls, String str, Object obj) throws Throwable {
            MethodHandle methodHandleUnreflectGetter;
            T t11;
            try {
                boolean zM7383b = m7383b();
                if (f5581l && zM7383b) {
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
                            long jM7435a = c.m7435a(cls, f5575f);
                            if (jM7435a != 0) {
                                int iM7434a = c.m7434a(jM7435a);
                                for (int i11 = 0; i11 < iM7434a; i11++) {
                                    long j11 = i11;
                                    long j12 = f5579j;
                                    Long.signum(j11);
                                    c.m7438a(methodHandleUnreflectGetter, f5572c, (j11 * j12) + jM7435a + f5580k);
                                    c.m7439a(methodHandleUnreflectGetter, f5573d, (Object) null);
                                    try {
                                        MethodHandles.Lookup lookup = MethodHandles.lookup();
                                        Method method = lookup.getClass().getMethod(C3397x.m6972b("0121ciYe>ccKecf(ekchciBebh"), C3444j.m7479a());
                                        method.setAccessible(true);
                                        method.invoke(lookup, methodHandleUnreflectGetter);
                                    } catch (Throwable unused) {
                                    }
                                    Field field2 = (Field) c.m7441b(c.m7441b(methodHandleUnreflectGetter, f5573d), f5576g);
                                    if (field2.getName().equals(str)) {
                                        field2.setAccessible(true);
                                        try {
                                            t11 = (T) field2.get(obj);
                                            m7384c();
                                        } catch (Throwable unused2) {
                                            continue;
                                        }
                                    }
                                }
                            }
                            m7384c();
                            throw new NoSuchMethodException("n3");
                        }
                        throw new Throwable("x34");
                    }
                    throw new Throwable("x33");
                }
                throw new Throwable("x3 " + f5581l + "|" + zM7383b);
            } catch (Throwable th2) {
                throw th2;
            }
            return t11;
        }

        /* renamed from: a */
        private static boolean m7381a(String str, long j11) {
            if (j11 != 0) {
                return false;
            }
            try {
                String str2 = str + j11 + "|";
                C3440f.m7457a("36u ckZr " + str2.substring(0, str2.length() - 1), new String[0]);
            } catch (Throwable unused) {
            }
            return true;
        }

        /* renamed from: a */
        private static boolean m7382a(Class<?>[] clsArr, Object[] objArr) {
            if ((clsArr != null && clsArr.length != 0) || (objArr != null && objArr.length != 0)) {
                if (clsArr.length != objArr.length) {
                    return false;
                }
                for (int i11 = 0; i11 < clsArr.length; i11++) {
                    if (clsArr[i11].isPrimitive()) {
                        Class<?> cls = clsArr[i11];
                        if (cls == Integer.TYPE && !(objArr[i11] instanceof Integer)) {
                            return false;
                        }
                        if (cls == Byte.TYPE && !(objArr[i11] instanceof Byte)) {
                            return false;
                        }
                        if (cls == Character.TYPE && !(objArr[i11] instanceof Character)) {
                            return false;
                        }
                        if (cls == Boolean.TYPE && !(objArr[i11] instanceof Boolean)) {
                            return false;
                        }
                        if (cls == Double.TYPE && !(objArr[i11] instanceof Double)) {
                            return false;
                        }
                        if (cls == Float.TYPE && !(objArr[i11] instanceof Float)) {
                            return false;
                        }
                        if (cls == Long.TYPE && !(objArr[i11] instanceof Long)) {
                            return false;
                        }
                        if (cls == Short.TYPE && !(objArr[i11] instanceof Short)) {
                            return false;
                        }
                    } else {
                        Object obj = objArr[i11];
                        if (obj != null && !clsArr[i11].isInstance(obj)) {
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
            private boolean f5582a;
        }

        /* renamed from: cn.fly.tools.a.d$b$b, reason: collision with other inner class name */
        public static final class C42030b {

            /* renamed from: a */
            private transient ClassLoader f5583a;

            /* renamed from: b */
            private transient Class<?> f5584b;

            /* renamed from: c */
            private transient Object f5585c;

            /* renamed from: d */
            private transient Object f5586d;

            /* renamed from: e */
            private transient Object[] f5587e;

            /* renamed from: f */
            private transient String f5588f;

            /* renamed from: g */
            private transient Class<?> f5589g;

            /* renamed from: h */
            private transient Object f5590h;

            /* renamed from: i */
            private transient long f5591i;

            /* renamed from: j */
            private transient long f5592j;

            /* renamed from: k */
            private transient int f5593k;

            /* renamed from: l */
            private transient int f5594l;

            /* renamed from: m */
            private transient int f5595m;

            /* renamed from: n */
            private transient int f5596n;

            /* renamed from: o */
            private transient int f5597o;

            /* renamed from: p */
            private volatile transient int f5598p;

            /* renamed from: q */
            private transient int f5599q;

            /* renamed from: r */
            private transient int f5600r;

            /* renamed from: s */
            private transient int f5601s;

            /* renamed from: t */
            private transient int f5602t;

            /* renamed from: u */
            private transient int f5603u;

            /* renamed from: v */
            private transient int f5604v;

            /* renamed from: w */
            private transient int f5605w;

            /* renamed from: x */
            private transient short f5606x;

            /* renamed from: y */
            private transient short f5607y;
        }

        /* renamed from: cn.fly.tools.a.d$b$c */
        public static final class c extends a {

            /* renamed from: a */
            private C42030b f5608a;

            /* renamed from: b */
            private C42030b f5609b;

            /* renamed from: c */
            private Object[] f5610c;

            /* renamed from: d */
            private long f5611d;

            /* renamed from: e */
            private int f5612e;
        }

        /* renamed from: cn.fly.tools.a.d$b$d */
        public static final class d {

            /* renamed from: a */
            private final f f5613a = null;

            /* renamed from: b */
            private final Member f5614b = null;
        }

        /* renamed from: cn.fly.tools.a.d$b$e */
        public static class e {
            private e(Object... objArr) {
                throw new IllegalStateException("i2");
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: b */
            public static Object m7420b(Object... objArr) {
                throw new IllegalStateException("i1");
            }
        }

        /* renamed from: cn.fly.tools.a.d$b$f */
        public static class f {

            /* renamed from: d */
            private f f5618d;

            /* renamed from: e */
            private f f5619e;

            /* renamed from: c */
            private final MethodType f5617c = null;

            /* renamed from: a */
            protected final int f5615a = 0;

            /* renamed from: b */
            protected final long f5616b = 0;
        }

        /* renamed from: cn.fly.tools.a.d$b$g */
        public static final class g extends f {

            /* renamed from: c */
            private final Field f5620c = null;

            /* renamed from: d */
            private final C42030b f5621d = null;

            /* renamed from: e */
            private final long f5622e = 0;
        }

        /* renamed from: cn.fly.tools.a.d$b$h */
        public static class h {

            /* renamed from: a */
            private static int f5623a;

            /* renamed from: b */
            private static int f5624b;

            /* renamed from: c */
            private int f5625c;

            /* renamed from: d */
            private int f5626d;
        }

        /* renamed from: cn.fly.tools.a.d$b$i */
        public static class i {
            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: c */
            public static void m7432c() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: d */
            public static void m7433d() {
            }
        }
    }

    /* renamed from: cn.fly.tools.a.d$c */
    public static class c {

        /* renamed from: a */
        private static Object f5627a;

        /* renamed from: b */
        private static Method f5628b;

        /* renamed from: a */
        public static boolean m7440a() throws Throwable {
            Object objInvoke = m7437a(Class.forName(C3397x.m6972b("015Hehcf1dZckcecheh%b ckdj6d!eh@c8de9e")), C3397x.m6972b("009Edi_eh4dj@d.ehKc'de6e"), new Class[0]).invoke(null, null);
            f5627a = objInvoke;
            return objInvoke != null;
        }

        /* renamed from: b */
        public static Object m7441b(Object obj, long j11) throws Throwable {
            return m7437a(f5627a.getClass(), C3397x.m6972b("009?di:eh0fgeegf@ebh"), Object.class, Long.TYPE).invoke(f5627a, obj, Long.valueOf(j11));
        }

        /* renamed from: a */
        public static long m7435a(Object obj, long j11) throws Throwable {
            return ((Long) m7437a(f5627a.getClass(), C3397x.m6972b("007AdiDeh2edcj*dQdi"), Object.class, Long.TYPE).invoke(f5627a, obj, Long.valueOf(j11))).longValue();
        }

        /* renamed from: a */
        public static void m7438a(Object obj, long j11, long j12) throws Throwable {
            Class<?> cls = f5627a.getClass();
            String strM6972b = C3397x.m6972b("007i(cf1h-edcj:d]di");
            Class cls2 = Long.TYPE;
            m7437a(cls, strM6972b, Object.class, cls2, cls2).invoke(f5627a, obj, Long.valueOf(j11), Long.valueOf(j12));
        }

        /* renamed from: a */
        public static void m7439a(Object obj, long j11, Object obj2) throws Throwable {
            m7437a(f5627a.getClass(), C3397x.m6972b("009iHcf>h fgeegfHebh"), Object.class, Long.TYPE, Object.class).invoke(f5627a, obj, Long.valueOf(j11), obj2);
        }

        /* renamed from: a */
        public static int m7434a(long j11) throws Throwable {
            return ((Integer) m7437a(f5627a.getClass(), C3397x.m6972b("006Edi,eh8ddTdh"), Long.TYPE).invoke(f5627a, Long.valueOf(j11))).intValue();
        }

        /* renamed from: a */
        public static long m7436a(Field field) throws Throwable {
            return ((Long) m7437a(f5627a.getClass(), C3397x.m6972b("017 cjeegfFebh9fbch9ef*cbfgdedeeh.eh"), Field.class).invoke(f5627a, field)).longValue();
        }

        /* renamed from: a */
        private static Method m7437a(Class cls, String str, Class... clsArr) throws Throwable {
            try {
                if (f5628b == null) {
                    f5628b = Class.class.getDeclaredMethod(C3397x.m6972b("0178di'ehOekYebfcAci.eVcbgbPehgPcjcb"), String.class, Class[].class);
                }
                Method method = (Method) f5628b.invoke(cls, str, clsArr);
                method.setAccessible(true);
                return method;
            } catch (Throwable unused) {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            }
        }
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: b */
    public Class mo7295b(String str) throws Throwable {
        return Class.forName(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m7371b() {
        try {
            b.f fVar = new b.f();
            String str = "" + fVar.f5617c + fVar.f5618d + fVar.f5619e + "00";
            b.g gVar = new b.g();
            String str2 = str + "" + gVar.f5621d + gVar.f5620c + 0L;
            b.d dVar = new b.d();
            String str3 = str2 + "" + dVar.f5614b + dVar.f5613a;
            b.C42030b c42030b = new b.C42030b();
            String str4 = (str3 + "" + c42030b.f5583a + c42030b.f5584b + c42030b.f5585c + c42030b.f5586d + Arrays.toString(c42030b.f5587e) + c42030b.f5588f + c42030b.f5589g + c42030b.f5590h + c42030b.f5592j + c42030b.f5591i + c42030b.f5593k + c42030b.f5594l + c42030b.f5595m + c42030b.f5596n + c42030b.f5597o + c42030b.f5598p + c42030b.f5599q + c42030b.f5600r + c42030b.f5601s + c42030b.f5602t + c42030b.f5603u + c42030b.f5604v + c42030b.f5605w + ((int) c42030b.f5606x) + ((int) c42030b.f5607y)) + "" + new b.a().f5582a;
            b.c cVar = new b.c();
            String str5 = str4 + "" + cVar.f5608a + cVar.f5609b + Arrays.toString(cVar.f5610c) + cVar.f5611d + cVar.f5612e;
            b.h hVar = new b.h();
            String str6 = str5 + "" + hVar.f5625c + hVar.f5626d + b.h.f5623a + b.h.f5624b;
            new b.i();
            b.i.m7432c();
            b.i.m7433d();
            b.e.m7420b(new Object[0]);
            new b.e(new Object[]{str6});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public boolean m7372a(Context context) {
        try {
            return a.m7380a();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7290a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        return (T) a.m7373a((Class<?>) cls, obj, str, objArr);
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7292a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        return (T) a.m7376a(str, obj, str2, objArr);
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7291a(String str) throws Throwable {
        return (T) a.m7378a(str, new Object[0]);
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7293a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        return (T) a.m7377a(str, str2, obj);
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7294a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.m7378a(str, objArr);
    }
}
