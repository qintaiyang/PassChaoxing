package p1035w1;

import com.alibaba.fastjson2.C3842a0;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.C4008i;
import com.alibaba.fastjson2.reader.C4166w3;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4280y;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p002a1.C0027e;
import p002a1.C0029f;
import p002a1.C0031g;
import p642i1.InterfaceC33752a;
import p642i1.InterfaceC33760i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.c7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40917c7 implements InterfaceC33752a {

    /* renamed from: g */
    public static final int f148868g = 2;

    /* renamed from: h */
    public static final int f148869h = 4;

    /* renamed from: i */
    public static final int f148870i = 8;

    /* renamed from: j */
    public static final int f148871j = 16;

    /* renamed from: k */
    public static final int f148872k = 32;

    /* renamed from: l */
    public static final int f148873l = 16384;

    /* renamed from: m */
    public static final int[] f148874m;

    /* renamed from: n */
    public static final int[] f148875n;

    /* renamed from: d */
    public final C41043s3 f148879d;

    /* renamed from: f */
    public volatile long f148881f;

    /* renamed from: a */
    public final ConcurrentMap<Type, InterfaceC41010o2> f148876a = new ConcurrentHashMap();

    /* renamed from: b */
    public final ConcurrentMap<Type, InterfaceC41010o2> f148877b = new ConcurrentHashMap();

    /* renamed from: c */
    public final ConcurrentMap<Class, Class> f148878c = new ConcurrentHashMap();

    /* renamed from: e */
    public final List<InterfaceC33760i> f148880e = new ArrayList();

    public C40917c7() {
        m166030k();
        this.f148879d = C41043s3.f149170a;
    }

    /* renamed from: g */
    public InterfaceC41010o2 m166026g(Class cls) {
        return m166028i(cls, cls, false);
    }

    /* renamed from: h */
    public InterfaceC41010o2 m166027h(Type type, Class cls) {
        return m166028i(type, cls, false);
    }

    /* renamed from: l */
    public static boolean m166019l(Class<?> cls) {
        if (Arrays.binarySearch(f148875n, System.identityHashCode(cls)) < 0) {
            return (cls.getModifiers() & 16384) != 0 && cls.getSuperclass() == Enum.class;
        }
        return true;
    }

    /* renamed from: m */
    public static boolean m166020m(Class<?> cls) {
        if (Arrays.binarySearch(f148874m, System.identityHashCode(cls)) < 0) {
            return (cls.getModifiers() & 16384) != 0 && cls.getSuperclass() == Enum.class;
        }
        return true;
    }

    @Override // p642i1.InterfaceC33752a
    /* renamed from: a */
    public Class mo10660a(Class cls) {
        return this.f148878c.get(cls);
    }

    /* renamed from: b */
    public void m166021b(Class cls) {
        this.f148878c.remove(cls);
        this.f148876a.remove(cls);
        this.f148877b.remove(cls);
        BeanUtils.m11090m(cls);
    }

    /* renamed from: c */
    public void m166022c(ClassLoader classLoader) {
        Iterator<Map.Entry<Class, Class>> it = this.f148878c.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().getClassLoader() == classLoader) {
                it.remove();
            }
        }
        Iterator<Map.Entry<Type, InterfaceC41010o2>> it2 = this.f148876a.entrySet().iterator();
        while (it2.hasNext()) {
            Class<?> clsM11190f = C4271s0.m11190f(it2.next().getKey());
            if (clsM11190f != null && clsM11190f.getClassLoader() == classLoader) {
                it2.remove();
            }
        }
        Iterator<Map.Entry<Type, InterfaceC41010o2>> it3 = this.f148877b.entrySet().iterator();
        while (it3.hasNext()) {
            Class<?> clsM11190f2 = C4271s0.m11190f(it3.next().getKey());
            if (clsM11190f2 != null && clsM11190f2.getClassLoader() == classLoader) {
                it3.remove();
            }
        }
        BeanUtils.m11091n(classLoader);
    }

    /* renamed from: d */
    public void m166023d() {
        this.f148878c.clear();
    }

    /* renamed from: f */
    public List<InterfaceC33760i> m166025f() {
        return this.f148880e;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC41010o2 m166028i(Type type, Class cls, boolean z11) {
        InterfaceC41010o2 interfaceC41010o2Mo9775d = z11 ? this.f148877b.get(type) : this.f148876a.get(type);
        if (interfaceC41010o2Mo9775d != null) {
            return interfaceC41010o2Mo9775d;
        }
        if (!z11 || cls == null || !Iterable.class.isAssignableFrom(cls) || Collection.class.isAssignableFrom(cls)) {
            for (int i11 = 0; i11 < this.f148880e.size(); i11++) {
                interfaceC41010o2Mo9775d = this.f148880e.get(i11).mo9775d(type, cls);
                if (interfaceC41010o2Mo9775d != null) {
                    InterfaceC41010o2 interfaceC41010o2PutIfAbsent = z11 ? this.f148877b.putIfAbsent(type, interfaceC41010o2Mo9775d) : this.f148876a.putIfAbsent(type, interfaceC41010o2Mo9775d);
                    return interfaceC41010o2PutIfAbsent != null ? interfaceC41010o2PutIfAbsent : interfaceC41010o2Mo9775d;
                }
            }
        }
        if (interfaceC41010o2Mo9775d == null && cls != null && !z11) {
            String name = cls.getName();
            if (name.equals("com.google.common.collect.HashMultimap")) {
                interfaceC41010o2Mo9775d = C4280y.m11249a(cls);
            } else if (name.equals("com.alibaba.fastjson.JSONObject")) {
                interfaceC41010o2Mo9775d = C40989l5.m166120a(cls);
            } else if (name.equals("com.google.common.collect.LinkedListMultimap") || name.equals("com.google.common.collect.TreeMultimap") || name.equals("com.google.common.collect.ArrayListMultimap") || name.equals("com.google.common.collect.LinkedHashMultimap")) {
            }
        }
        if (interfaceC41010o2Mo9775d != null) {
            return interfaceC41010o2Mo9775d;
        }
        C41043s3 c41043s3M166024e = m166024e();
        if (cls == null) {
            cls = C4271s0.m11195k(type);
        }
        InterfaceC41010o2 interfaceC41010o2M166174y = c41043s3M166024e.m166174y(cls, z11 ? JSONWriter.Feature.FieldBased.mask : 0L, this);
        InterfaceC41010o2 interfaceC41010o2PutIfAbsent2 = z11 ? this.f148877b.putIfAbsent(type, interfaceC41010o2M166174y) : this.f148876a.putIfAbsent(type, interfaceC41010o2M166174y);
        return interfaceC41010o2PutIfAbsent2 != null ? interfaceC41010o2PutIfAbsent2 : interfaceC41010o2M166174y;
    }

    /* renamed from: j */
    public InterfaceC41010o2 m166029j(Type type, Class cls, boolean z11) {
        return z11 ? this.f148877b.get(type) : this.f148876a.get(type);
    }

    /* renamed from: k */
    public void m166030k() {
        this.f148880e.add(new C40939f3(this));
    }

    /* renamed from: n */
    public void m166031n(Class cls, Class cls2) {
        if (cls2 == null) {
            this.f148878c.remove(cls);
        } else {
            this.f148878c.put(cls, cls2);
        }
        this.f148876a.remove(cls);
    }

    /* renamed from: o */
    public InterfaceC41010o2 m166032o(Type type, InterfaceC41010o2 interfaceC41010o2) {
        if (type == Integer.class) {
            if (interfaceC41010o2 == null || interfaceC41010o2 == C41052t4.f149177b) {
                this.f148881f &= -3;
            } else {
                this.f148881f |= 2;
            }
        } else if (type == Long.class || type == Long.TYPE) {
            if (interfaceC41010o2 == null || interfaceC41010o2 == C41076w4.f149216c) {
                this.f148881f &= -5;
            } else {
                this.f148881f |= 4;
            }
        } else if (type == BigDecimal.class) {
            if (interfaceC41010o2 == null || interfaceC41010o2 == C40896a4.f148820b) {
                this.f148881f &= -9;
            } else {
                this.f148881f |= 8;
            }
        } else if (type == Date.class) {
            if (interfaceC41010o2 == null || interfaceC41010o2 == C40980k4.f149014o) {
                this.f148881f &= -17;
            } else {
                this.f148881f |= 16;
            }
        } else if (type == Enum.class) {
            if (interfaceC41010o2 == null) {
                this.f148881f &= -33;
            } else {
                this.f148881f |= 32;
            }
        }
        return interfaceC41010o2 == null ? this.f148876a.remove(type) : this.f148876a.put(type, interfaceC41010o2);
    }

    /* renamed from: p */
    public boolean m166033p(InterfaceC33760i interfaceC33760i) {
        for (int size = this.f148880e.size() - 1; size >= 0; size--) {
            if (this.f148880e.get(size) == interfaceC33760i) {
                return false;
            }
        }
        interfaceC33760i.mo9774c(this);
        this.f148880e.add(0, interfaceC33760i);
        return true;
    }

    /* renamed from: q */
    public InterfaceC41010o2 m166034q(Type type, InterfaceC41010o2 interfaceC41010o2) {
        return this.f148876a.putIfAbsent(type, interfaceC41010o2);
    }

    /* renamed from: r */
    public InterfaceC41010o2 m166035r(Type type) {
        return this.f148876a.remove(type);
    }

    /* renamed from: s */
    public boolean m166036s(InterfaceC33760i interfaceC33760i) {
        return this.f148880e.remove(interfaceC33760i);
    }

    /* renamed from: t */
    public boolean m166037t(Type type, InterfaceC41010o2 interfaceC41010o2) {
        return this.f148876a.remove(type, interfaceC41010o2);
    }

    static {
        Class[] clsArr = {Boolean.TYPE, Boolean.class, Character.class, Character.TYPE, Byte.class, Byte.TYPE, Short.class, Short.TYPE, Integer.class, Integer.TYPE, Long.class, Long.TYPE, Float.class, Float.TYPE, Double.class, Double.TYPE, BigInteger.class, BigDecimal.class, String.class, Currency.class, Date.class, UUID.class, Locale.class, C0027e.m107a(), C0029f.m108a(), C0031g.m117a(), C3842a0.m10395a(), C4166w3.m10984a(), C4008i.m10858a(), C41042s2.m166143a(), C41034r2.m166140a(), String.class, Collections.EMPTY_LIST.getClass(), Collections.EMPTY_MAP.getClass(), Collections.EMPTY_SET.getClass()};
        int[] iArr = new int[35];
        for (int i11 = 0; i11 < 35; i11++) {
            iArr[i11] = System.identityHashCode(clsArr[i11]);
        }
        Arrays.sort(iArr);
        f148874m = iArr;
        int[] iArrCopyOf = Arrays.copyOf(iArr, 38);
        iArrCopyOf[iArrCopyOf.length - 1] = System.identityHashCode(Class.class);
        iArrCopyOf[iArrCopyOf.length - 2] = System.identityHashCode(int[].class);
        iArrCopyOf[iArrCopyOf.length - 3] = System.identityHashCode(long[].class);
        Arrays.sort(iArrCopyOf);
        f148875n = iArrCopyOf;
    }

    /* renamed from: e */
    public C41043s3 m166024e() {
        C41043s3 c41043s3M10610n = C3885l.m10610n();
        if (c41043s3M10610n != null) {
            return c41043s3M10610n;
        }
        return this.f148879d;
    }

    public C40917c7(C41043s3 c41043s3) {
        m166030k();
        this.f148879d = c41043s3;
    }
}
