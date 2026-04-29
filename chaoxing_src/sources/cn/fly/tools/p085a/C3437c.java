package cn.fly.tools.p085a;

import android.content.Context;
import cn.fly.commons.C3386m;
import cn.fly.commons.C3399z;
import cn.fly.tools.utils.C3479DH;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Arrays;
import p929rq.C39598f;

/* renamed from: cn.fly.tools.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3437c implements InterfaceC3435a {

    /* renamed from: cn.fly.tools.a.c$a */
    public static class a {

        /* renamed from: a */
        private static long f5511a;

        /* renamed from: b */
        private static long f5512b;

        /* renamed from: c */
        private static long f5513c;

        /* renamed from: d */
        private static long f5514d;

        /* renamed from: e */
        private static long f5515e;

        /* renamed from: f */
        private static long f5516f;

        /* renamed from: g */
        private static long f5517g;

        /* renamed from: h */
        private static long f5518h;

        /* renamed from: i */
        private static long f5519i;

        /* renamed from: j */
        private static long f5520j;

        /* renamed from: k */
        private static long f5521k;

        /* renamed from: l */
        private static long f5522l;

        /* renamed from: m */
        private static boolean f5523m;

        /* renamed from: a */
        private static synchronized void m7307a(int i11) {
            C3399z.m6986a().m6988a("usf", Integer.valueOf(i11)).m7002h();
        }

        /* renamed from: b */
        private static synchronized boolean m7311b() {
            int iIntValue = ((Integer) C3399z.m6986a().m6993b("usf", -1)).intValue();
            if (iIntValue == 1) {
                C3440f.m7457a("3xu ckFe f", new String[0]);
                return false;
            }
            if (iIntValue != -1 && iIntValue != 0) {
                return false;
            }
            m7307a(1);
            return true;
        }

        /* renamed from: c */
        private static synchronized void m7312c() {
            m7307a(0);
        }

        /* renamed from: d */
        private static boolean m7313d() {
            try {
                int length = b.f.class.getDeclaredFields().length;
                String str = "" + C39598f.f143720f + length;
                if (length != 5) {
                    C3440f.m7457a("3xu ckHpCz " + str, new String[0]);
                    return false;
                }
                int length2 = b.g.class.getDeclaredFields().length;
                String str2 = str + "|f" + length2;
                if (length2 != 1) {
                    C3440f.m7457a("3xu ckHpCz " + str2, new String[0]);
                    return false;
                }
                int length3 = b.d.class.getDeclaredFields().length;
                String str3 = str2 + "|f" + length3;
                if (length3 != 2) {
                    C3440f.m7457a("3xu ckHpCz " + str3, new String[0]);
                    return false;
                }
                int length4 = b.C42029b.class.getDeclaredFields().length;
                String str4 = str3 + "|f" + length4;
                if (length4 != 26) {
                    C3440f.m7457a("3xu ckHpCz " + str4, new String[0]);
                    return false;
                }
                int length5 = b.a.class.getDeclaredFields().length;
                String str5 = str4 + "|f" + length5;
                if (length5 != 1) {
                    C3440f.m7457a("3xu ckHpCz " + str5, new String[0]);
                    return false;
                }
                int length6 = b.c.class.getDeclaredFields().length;
                String str6 = str5 + "|f" + length6;
                if (length6 != 5) {
                    C3440f.m7457a("3xu ckHpCz " + str6, new String[0]);
                    return false;
                }
                int length7 = b.h.class.getDeclaredFields().length;
                String str7 = str6 + "|f" + length7;
                if (length7 != 4) {
                    C3440f.m7457a("3xu ckHpCz " + str7, new String[0]);
                    return false;
                }
                int length8 = b.i.class.getDeclaredMethods().length;
                String str8 = str7 + "|m" + length8;
                if (length8 < 2) {
                    C3440f.m7457a("3xu ckHpCz " + str8, new String[0]);
                    return false;
                }
                int length9 = b.e.class.getDeclaredMethods().length;
                String str9 = str8 + "|m" + length9;
                if (length9 >= 1) {
                    return true;
                }
                C3440f.m7457a("3xu ckHpCz " + str9, new String[0]);
                return false;
            } catch (Throwable th2) {
                C3440f.m7458a(th2);
                return false;
            }
        }

        /* renamed from: a */
        public static synchronized boolean m7308a() throws Throwable {
            Field[] declaredFields;
            C3440f.m7457a("3xu ck", new String[0]);
            if (C3479DH.SyncMtd.getOSVersionIntForFly() < 29) {
                return false;
            }
            if (c.m7368a()) {
                if (!m7311b() || !m7313d()) {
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
                            f5511a = c.m7364a(field);
                            break;
                        }
                        i11++;
                    }
                } catch (Throwable unused) {
                }
                if (m7309a("", f5511a)) {
                    return false;
                }
                int length2 = declaredFields.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        break;
                    }
                    Field field2 = declaredFields[i12];
                    if (field2.getType() == b.C42029b.class) {
                        f5512b = c.m7364a(field2);
                        break;
                    }
                    i12++;
                }
                if (m7309a("", f5512b)) {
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
                        f5513c = c.m7364a(field3);
                        break;
                    }
                    i13++;
                }
                if (m7309a("", f5513c)) {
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
                    if (field4.getType() == b.C42029b.class) {
                        f5514d = c.m7364a(field4);
                        break;
                    }
                    i14++;
                }
                if (m7309a("", f5514d)) {
                    return false;
                }
                Field[] declaredFields4 = b.C42029b.class.getDeclaredFields();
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
                            f5516f = c.m7364a(field5);
                        } else if (i16 == 2) {
                            f5515e = c.m7364a(field5);
                        } else if (i16 == 3) {
                            f5517g = c.m7364a(field5);
                            break;
                        }
                        i16++;
                    }
                    i15++;
                }
                if (m7309a("", f5516f)) {
                    return false;
                }
                if (m7309a("", f5515e)) {
                    return false;
                }
                if (m7309a("", f5517g)) {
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
                        f5518h = c.m7364a(field6);
                        break;
                    }
                    i17++;
                }
                if (m7309a("", f5518h)) {
                    return false;
                }
                Method[] declaredMethods = b.i.class.getDeclaredMethods();
                int length7 = declaredMethods.length;
                long jM7363a = 0;
                long jM7363a2 = 0;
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
                            jM7363a2 = c.m7363a(MethodHandles.lookup().unreflect(method), f5513c);
                            i19++;
                        } else if (i19 == 2) {
                            method.setAccessible(true);
                            jM7363a = c.m7363a(MethodHandles.lookup().unreflect(method), f5513c);
                            break;
                        }
                    }
                    i18++;
                }
                long j11 = jM7363a - jM7363a2;
                f5519i = j11;
                if (m7309a("", j11)) {
                    return false;
                }
                long jM7363a3 = (jM7363a2 - c.m7363a(b.i.class, f5515e)) - f5519i;
                f5520j = jM7363a3;
                if (m7309a("", jM7363a3)) {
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
                long jM7363a4 = c.m7363a(methodHandleUnreflectGetter2, f5513c);
                long jM7363a5 = c.m7363a(methodHandleUnreflectGetter, f5513c) - jM7363a4;
                f5521k = jM7363a5;
                if (m7309a("", jM7363a5)) {
                    return false;
                }
                long jM7363a6 = jM7363a4 - c.m7363a(b.h.class, f5516f);
                f5522l = jM7363a6;
                if (m7309a("", jM7363a6)) {
                    return false;
                }
                C3437c.m7299b();
                m7312c();
            }
            f5523m = true;
            return true;
        }

        /* renamed from: a */
        public static synchronized <T> T m7306a(String str, Object... objArr) throws Throwable {
            return (T) m7303a(Class.forName(str), objArr);
        }

        /* renamed from: a */
        public static synchronized <T> T m7303a(Class<?> cls, Object... objArr) throws Throwable {
            Method method;
            T t11;
            try {
                boolean zM7311b = m7311b();
                if (f5523m && zM7311b) {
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
                        long jM7363a = c.m7363a(cls, f5515e);
                        if (jM7363a != 0) {
                            int iM7362a = c.m7362a(jM7363a);
                            for (int i12 = 0; i12 < iM7362a; i12++) {
                                long j11 = i12;
                                long j12 = f5519i;
                                Long.signum(j11);
                                long j13 = (j11 * j12) + jM7363a + f5520j;
                                c.m7366a(method, f5511a, j13);
                                if (C3386m.m6881a("006HkgfkIg2fk4kRki").equals(method.getName())) {
                                    c.m7366a(declaredConstructor, f5511a, j13);
                                    c.m7367a(declaredConstructor, f5512b, cls);
                                    if (m7310a(declaredConstructor.getParameterTypes(), objArr)) {
                                        try {
                                            t11 = (T) declaredConstructor.newInstance(objArr);
                                            m7312c();
                                        } catch (Throwable unused) {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        m7312c();
                        throw new NoSuchMethodException("n1");
                    }
                    throw new Throwable("x22");
                }
                throw new Throwable("x1 " + f5523m + "|" + zM7311b);
            } finally {
            }
            return t11;
        }

        /* renamed from: a */
        public static synchronized <T> T m7304a(String str, Object obj, String str2, Object... objArr) throws Throwable {
            return (T) m7301a(Class.forName(str), obj, str2, objArr);
        }

        /* renamed from: a */
        public static synchronized <T> T m7301a(Class<?> cls, Object obj, String str, Object... objArr) throws Throwable {
            Method method;
            T t11;
            try {
                boolean zM7311b = m7311b();
                if (f5523m && zM7311b) {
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
                        long jM7363a = c.m7363a(cls, f5515e);
                        if (jM7363a != 0) {
                            int iM7362a = c.m7362a(jM7363a);
                            for (int i12 = 0; i12 < iM7362a; i12++) {
                                long j11 = i12;
                                long j12 = f5519i;
                                Long.signum(j11);
                                c.m7366a(method, f5511a, (j11 * j12) + jM7363a + f5520j);
                                if (str.equals(method.getName()) && m7310a(method.getParameterTypes(), objArr)) {
                                    try {
                                        t11 = (T) method.invoke(obj, objArr);
                                        m7312c();
                                    } catch (Throwable unused) {
                                        continue;
                                    }
                                }
                            }
                        }
                        m7312c();
                        throw new NoSuchMethodException("n2");
                    }
                    throw new Throwable("x22");
                }
                throw new Throwable("x2 " + f5523m + "|" + zM7311b);
            } finally {
            }
            return t11;
        }

        /* renamed from: a */
        public static synchronized <T> T m7305a(String str, String str2, Object obj) throws Throwable {
            return (T) m7302a(Class.forName(str), str2, obj);
        }

        /* renamed from: a */
        public static synchronized <T> T m7302a(Class<?> cls, String str, Object obj) throws Throwable {
            MethodHandle methodHandleUnreflectGetter;
            T t11;
            try {
                boolean zM7311b = m7311b();
                if (f5523m && zM7311b) {
                    if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 26) {
                        for (Field field : b.h.class.getDeclaredFields()) {
                            if (field.getType() == Integer.TYPE && (obj != null || (field.getModifiers() & 8) != 0)) {
                                field.setAccessible(true);
                                methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(field);
                                break;
                            }
                        }
                        methodHandleUnreflectGetter = null;
                        if (methodHandleUnreflectGetter != null) {
                            long jM7363a = c.m7363a(cls, obj == null ? f5517g : f5516f);
                            if (jM7363a != 0) {
                                int iM7362a = c.m7362a(jM7363a);
                                for (int i11 = 0; i11 < iM7362a; i11++) {
                                    long j11 = i11;
                                    long j12 = f5521k;
                                    Long.signum(j11);
                                    c.m7366a(methodHandleUnreflectGetter, f5513c, (j11 * j12) + jM7363a + f5522l);
                                    c.m7367a(methodHandleUnreflectGetter, f5514d, (Object) null);
                                    try {
                                        MethodHandles.Lookup lookup = MethodHandles.lookup();
                                        Method method = lookup.getClass().getMethod(C3386m.m6881a("012CflYh<ffRhfi7hnfkfl?hek"), C3444j.m7479a());
                                        method.setAccessible(true);
                                        method.invoke(lookup, methodHandleUnreflectGetter);
                                    } catch (Throwable unused) {
                                    }
                                    Field field2 = (Field) c.m7369b(c.m7369b(methodHandleUnreflectGetter, f5514d), f5518h);
                                    if (field2.getName().equals(str)) {
                                        field2.setAccessible(true);
                                        try {
                                            t11 = (T) field2.get(obj);
                                            m7312c();
                                        } catch (Throwable unused2) {
                                            continue;
                                        }
                                    }
                                }
                            }
                            m7312c();
                            throw new NoSuchMethodException("n3");
                        }
                        throw new Throwable("x34");
                    }
                    throw new Throwable("x33");
                }
                throw new Throwable("x3 " + f5523m + "|" + zM7311b);
            } catch (Throwable th2) {
                throw th2;
            }
            return t11;
        }

        /* renamed from: a */
        private static boolean m7309a(String str, long j11) {
            if (j11 != 0) {
                return false;
            }
            try {
                String str2 = str + j11 + "|";
                C3440f.m7457a("3xu ckZr " + str2.substring(0, str2.length() - 1), new String[0]);
            } catch (Throwable unused) {
            }
            return true;
        }

        /* renamed from: a */
        private static boolean m7310a(Class<?>[] clsArr, Object[] objArr) {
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

    /* renamed from: cn.fly.tools.a.c$b */
    public static class b {

        /* renamed from: cn.fly.tools.a.c$b$a */
        public static class a {

            /* renamed from: a */
            private boolean f5524a;
        }

        /* renamed from: cn.fly.tools.a.c$b$b, reason: collision with other inner class name */
        public static final class C42029b {

            /* renamed from: a */
            private transient ClassLoader f5525a;

            /* renamed from: b */
            private transient Class<?> f5526b;

            /* renamed from: c */
            private transient Object f5527c;

            /* renamed from: d */
            private transient Object f5528d;

            /* renamed from: e */
            private transient Object[] f5529e;

            /* renamed from: f */
            private transient String f5530f;

            /* renamed from: g */
            private transient Class<?> f5531g;

            /* renamed from: h */
            private transient Object f5532h;

            /* renamed from: i */
            private transient long f5533i;

            /* renamed from: j */
            private transient long f5534j;

            /* renamed from: k */
            private transient long f5535k;

            /* renamed from: l */
            private transient int f5536l;

            /* renamed from: m */
            private transient int f5537m;

            /* renamed from: n */
            private transient int f5538n;

            /* renamed from: o */
            private transient int f5539o;

            /* renamed from: p */
            private transient int f5540p;

            /* renamed from: q */
            private volatile transient int f5541q;

            /* renamed from: r */
            private transient int f5542r;

            /* renamed from: s */
            private transient int f5543s;

            /* renamed from: t */
            private transient int f5544t;

            /* renamed from: u */
            private transient int f5545u;

            /* renamed from: v */
            private transient int f5546v;

            /* renamed from: w */
            private transient int f5547w;

            /* renamed from: x */
            private transient int f5548x;

            /* renamed from: y */
            private transient short f5549y;

            /* renamed from: z */
            private transient short f5550z;
        }

        /* renamed from: cn.fly.tools.a.c$b$c */
        public static final class c extends a {

            /* renamed from: a */
            private C42029b f5551a;

            /* renamed from: b */
            private C42029b f5552b;

            /* renamed from: c */
            private Object[] f5553c;

            /* renamed from: d */
            private long f5554d;

            /* renamed from: e */
            private int f5555e;
        }

        /* renamed from: cn.fly.tools.a.c$b$d */
        public static final class d {

            /* renamed from: a */
            private final f f5556a = null;

            /* renamed from: b */
            private final Member f5557b = null;
        }

        /* renamed from: cn.fly.tools.a.c$b$e */
        public static class e {
            private e(Object... objArr) {
                throw new IllegalStateException("i2");
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: b */
            public static Object m7349b(Object... objArr) {
                throw new IllegalStateException("i1");
            }
        }

        /* renamed from: cn.fly.tools.a.c$b$f */
        public static class f {

            /* renamed from: d */
            private MethodType f5561d;

            /* renamed from: e */
            private f f5562e;

            /* renamed from: c */
            private final MethodType f5560c = null;

            /* renamed from: a */
            protected final int f5558a = 0;

            /* renamed from: b */
            protected final long f5559b = 0;
        }

        /* renamed from: cn.fly.tools.a.c$b$g */
        public static final class g extends f {

            /* renamed from: c */
            private final C42029b f5563c = null;
        }

        /* renamed from: cn.fly.tools.a.c$b$h */
        public static class h {

            /* renamed from: a */
            private static int f5564a;

            /* renamed from: b */
            private static int f5565b;

            /* renamed from: c */
            private int f5566c;

            /* renamed from: d */
            private int f5567d;
        }

        /* renamed from: cn.fly.tools.a.c$b$i */
        public static class i {
            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: c */
            public static void m7360c() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: d */
            public static void m7361d() {
            }
        }
    }

    /* renamed from: cn.fly.tools.a.c$c */
    public static class c {

        /* renamed from: a */
        private static Object f5568a;

        /* renamed from: b */
        private static Method f5569b;

        /* renamed from: a */
        public static boolean m7368a() throws Throwable {
            Object objInvoke = m7365a(Class.forName(C3386m.m6881a("015Ihkfi<g'fnfhfkhk.eKfngmXg5hkRfWghWh")), C3386m.m6881a("009?gl^hk8gm!g)hk$f2gh?h"), new Class[0]).invoke(null, null);
            f5568a = objInvoke;
            return objInvoke != null;
        }

        /* renamed from: b */
        public static Object m7369b(Object obj, long j11) throws Throwable {
            return m7365a(f5568a.getClass(), C3386m.m6881a("009-gl!hkQijhhjiYhek"), Object.class, Long.TYPE).invoke(f5568a, obj, Long.valueOf(j11));
        }

        /* renamed from: a */
        public static long m7363a(Object obj, long j11) throws Throwable {
            return ((Long) m7365a(f5568a.getClass(), C3386m.m6881a("007<gl$hk8hgfm@g<gl"), Object.class, Long.TYPE).invoke(f5568a, obj, Long.valueOf(j11))).longValue();
        }

        /* renamed from: a */
        public static void m7366a(Object obj, long j11, long j12) throws Throwable {
            Class<?> cls = f5568a.getClass();
            String strM6881a = C3386m.m6881a("007lSfiIk@hgfm2gCgl");
            Class cls2 = Long.TYPE;
            m7365a(cls, strM6881a, Object.class, cls2, cls2).invoke(f5568a, obj, Long.valueOf(j11), Long.valueOf(j12));
        }

        /* renamed from: a */
        public static void m7367a(Object obj, long j11, Object obj2) throws Throwable {
            m7365a(f5568a.getClass(), C3386m.m6881a("009lKfi3k9ijhhjiGhek"), Object.class, Long.TYPE, Object.class).invoke(f5568a, obj, Long.valueOf(j11), obj2);
        }

        /* renamed from: a */
        public static int m7362a(long j11) throws Throwable {
            return ((Integer) m7365a(f5568a.getClass(), C3386m.m6881a("006Pgl7hkVgg3gk"), Long.TYPE).invoke(f5568a, Long.valueOf(j11))).intValue();
        }

        /* renamed from: a */
        public static long m7364a(Field field) throws Throwable {
            return ((Long) m7365a(f5568a.getClass(), C3386m.m6881a("017Kfmhhji[hek?iefk)hi=feijghghhk;hk"), Field.class).invoke(f5568a, field)).longValue();
        }

        /* renamed from: a */
        private static Method m7365a(Class cls, String str, Class... clsArr) throws Throwable {
            try {
                if (f5569b == null) {
                    f5569b = Class.class.getDeclaredMethod(C3386m.m6881a("017;glAhk hn>heifLfl*hVfeje1hkj+fmfe"), String.class, Class[].class);
                }
                Method method = (Method) f5569b.invoke(cls, str, clsArr);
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
    public static void m7299b() {
        try {
            b.f fVar = new b.f();
            String str = ("" + fVar.f5560c + fVar.f5561d + fVar.f5562e + "00") + "" + new b.g().f5563c;
            b.d dVar = new b.d();
            String str2 = str + "" + dVar.f5557b + dVar.f5556a;
            b.C42029b c42029b = new b.C42029b();
            String str3 = (str2 + "" + c42029b.f5525a + c42029b.f5526b + c42029b.f5527c + c42029b.f5528d + Arrays.toString(c42029b.f5529e) + c42029b.f5530f + c42029b.f5531g + c42029b.f5532h + c42029b.f5533i + c42029b.f5534j + c42029b.f5535k + c42029b.f5536l + c42029b.f5537m + c42029b.f5538n + c42029b.f5539o + c42029b.f5540p + c42029b.f5541q + c42029b.f5542r + c42029b.f5543s + c42029b.f5544t + c42029b.f5545u + c42029b.f5546v + c42029b.f5547w + c42029b.f5548x + ((int) c42029b.f5549y) + ((int) c42029b.f5550z)) + "" + new b.a().f5524a;
            b.c cVar = new b.c();
            String str4 = str3 + "" + cVar.f5551a + cVar.f5552b + Arrays.toString(cVar.f5553c) + cVar.f5554d + cVar.f5555e;
            b.h hVar = new b.h();
            String str5 = str4 + "" + hVar.f5566c + hVar.f5567d + b.h.f5564a + b.h.f5565b;
            new b.i();
            b.i.m7360c();
            b.i.m7361d();
            b.e.m7349b(new Object[0]);
            new b.e(new Object[]{str5});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public boolean m7300a(Context context) {
        try {
            return a.m7308a();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7290a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        return (T) a.m7301a((Class<?>) cls, obj, str, objArr);
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7292a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        return (T) a.m7304a(str, obj, str2, objArr);
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7291a(String str) throws Throwable {
        return (T) a.m7306a(str, new Object[0]);
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7293a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        return (T) a.m7305a(str, str2, obj);
    }

    @Override // cn.fly.tools.p085a.InterfaceC3435a
    /* renamed from: a */
    public <T> T mo7294a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.m7306a(str, objArr);
    }
}
