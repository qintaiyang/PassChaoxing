package p379w1;

import a1.e;
import a1.f;
import a1.g;
import com.alibaba.fastjson2.C3316a0;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.C3482i;
import com.alibaba.fastjson2.reader.C3640w3;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3754y;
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
import p233i1.InterfaceC6008a;
import p233i1.InterfaceC6016i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.c7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7484c7 implements InterfaceC6008a {

    /* renamed from: g */
    public static final int f23211g = 2;

    /* renamed from: h */
    public static final int f23212h = 4;

    /* renamed from: i */
    public static final int f23213i = 8;

    /* renamed from: j */
    public static final int f23214j = 16;

    /* renamed from: k */
    public static final int f23215k = 32;

    /* renamed from: l */
    public static final int f23216l = 16384;

    /* renamed from: m */
    public static final int[] f23217m;

    /* renamed from: n */
    public static final int[] f23218n;

    /* renamed from: d */
    public final C7610s3 f23222d;

    /* renamed from: f */
    public volatile long f23224f;

    /* renamed from: a */
    public final ConcurrentMap<Type, InterfaceC7577o2> f23219a = new ConcurrentHashMap();

    /* renamed from: b */
    public final ConcurrentMap<Type, InterfaceC7577o2> f23220b = new ConcurrentHashMap();

    /* renamed from: c */
    public final ConcurrentMap<Class, Class> f23221c = new ConcurrentHashMap();

    /* renamed from: e */
    public final List<InterfaceC6016i> f23223e = new ArrayList();

    public C7484c7() {
        m24974k();
        this.f23222d = C7610s3.f23513a;
    }

    /* renamed from: g */
    public InterfaceC7577o2 m24970g(Class cls) {
        return m24972i(cls, cls, false);
    }

    /* renamed from: h */
    public InterfaceC7577o2 m24971h(Type type, Class cls) {
        return m24972i(type, cls, false);
    }

    /* renamed from: l */
    public static boolean m24963l(Class<?> cls) {
        if (Arrays.binarySearch(f23218n, System.identityHashCode(cls)) < 0) {
            return (cls.getModifiers() & 16384) != 0 && cls.getSuperclass() == Enum.class;
        }
        return true;
    }

    /* renamed from: m */
    public static boolean m24964m(Class<?> cls) {
        if (Arrays.binarySearch(f23217m, System.identityHashCode(cls)) < 0) {
            return (cls.getModifiers() & 16384) != 0 && cls.getSuperclass() == Enum.class;
        }
        return true;
    }

    @Override // p233i1.InterfaceC6008a
    /* renamed from: a */
    public Class mo7378a(Class cls) {
        return this.f23221c.get(cls);
    }

    /* renamed from: b */
    public void m24965b(Class cls) {
        this.f23221c.remove(cls);
        this.f23219a.remove(cls);
        this.f23220b.remove(cls);
        BeanUtils.m7808m(cls);
    }

    /* renamed from: c */
    public void m24966c(ClassLoader classLoader) {
        Iterator<Map.Entry<Class, Class>> it = this.f23221c.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().getClassLoader() == classLoader) {
                it.remove();
            }
        }
        Iterator<Map.Entry<Type, InterfaceC7577o2>> it2 = this.f23219a.entrySet().iterator();
        while (it2.hasNext()) {
            Class<?> clsM7908f = C3745s0.m7908f(it2.next().getKey());
            if (clsM7908f != null && clsM7908f.getClassLoader() == classLoader) {
                it2.remove();
            }
        }
        Iterator<Map.Entry<Type, InterfaceC7577o2>> it3 = this.f23220b.entrySet().iterator();
        while (it3.hasNext()) {
            Class<?> clsM7908f2 = C3745s0.m7908f(it3.next().getKey());
            if (clsM7908f2 != null && clsM7908f2.getClassLoader() == classLoader) {
                it3.remove();
            }
        }
        BeanUtils.m7809n(classLoader);
    }

    /* renamed from: d */
    public void m24967d() {
        this.f23221c.clear();
    }

    /* renamed from: f */
    public List<InterfaceC6016i> m24969f() {
        return this.f23223e;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC7577o2 m24972i(Type type, Class cls, boolean z9) {
        InterfaceC7577o2 interfaceC7577o2Mo6487d = z9 ? this.f23220b.get(type) : this.f23219a.get(type);
        if (interfaceC7577o2Mo6487d != null) {
            return interfaceC7577o2Mo6487d;
        }
        if (!z9 || cls == null || !Iterable.class.isAssignableFrom(cls) || Collection.class.isAssignableFrom(cls)) {
            for (int i9 = 0; i9 < this.f23223e.size(); i9++) {
                interfaceC7577o2Mo6487d = this.f23223e.get(i9).mo6487d(type, cls);
                if (interfaceC7577o2Mo6487d != null) {
                    InterfaceC7577o2 interfaceC7577o2PutIfAbsent = z9 ? this.f23220b.putIfAbsent(type, interfaceC7577o2Mo6487d) : this.f23219a.putIfAbsent(type, interfaceC7577o2Mo6487d);
                    return interfaceC7577o2PutIfAbsent != null ? interfaceC7577o2PutIfAbsent : interfaceC7577o2Mo6487d;
                }
            }
        }
        if (interfaceC7577o2Mo6487d == null && cls != null && !z9) {
            String name = cls.getName();
            if (name.equals("com.google.common.collect.HashMultimap")) {
                interfaceC7577o2Mo6487d = C3754y.m7967a(cls);
            } else if (name.equals("com.alibaba.fastjson.JSONObject")) {
                interfaceC7577o2Mo6487d = C7556l5.m25064a(cls);
            } else if (name.equals("com.google.common.collect.LinkedListMultimap") || name.equals("com.google.common.collect.TreeMultimap") || name.equals("com.google.common.collect.ArrayListMultimap") || name.equals("com.google.common.collect.LinkedHashMultimap")) {
            }
        }
        if (interfaceC7577o2Mo6487d != null) {
            return interfaceC7577o2Mo6487d;
        }
        C7610s3 c7610s3M24968e = m24968e();
        if (cls == null) {
            cls = C3745s0.m7913k(type);
        }
        InterfaceC7577o2 interfaceC7577o2M25118y = c7610s3M24968e.m25118y(cls, z9 ? JSONWriter.Feature.FieldBased.mask : 0L, this);
        InterfaceC7577o2 interfaceC7577o2PutIfAbsent2 = z9 ? this.f23220b.putIfAbsent(type, interfaceC7577o2M25118y) : this.f23219a.putIfAbsent(type, interfaceC7577o2M25118y);
        return interfaceC7577o2PutIfAbsent2 != null ? interfaceC7577o2PutIfAbsent2 : interfaceC7577o2M25118y;
    }

    /* renamed from: j */
    public InterfaceC7577o2 m24973j(Type type, Class cls, boolean z9) {
        return z9 ? this.f23220b.get(type) : this.f23219a.get(type);
    }

    /* renamed from: k */
    public void m24974k() {
        this.f23223e.add(new C7506f3(this));
    }

    /* renamed from: n */
    public void m24975n(Class cls, Class cls2) {
        if (cls2 == null) {
            this.f23221c.remove(cls);
        } else {
            this.f23221c.put(cls, cls2);
        }
        this.f23219a.remove(cls);
    }

    /* renamed from: o */
    public InterfaceC7577o2 m24976o(Type type, InterfaceC7577o2 interfaceC7577o2) {
        if (type == Integer.class) {
            if (interfaceC7577o2 == null || interfaceC7577o2 == C7619t4.f23520b) {
                this.f23224f &= -3;
            } else {
                this.f23224f |= 2;
            }
        } else if (type == Long.class || type == Long.TYPE) {
            if (interfaceC7577o2 == null || interfaceC7577o2 == C7643w4.f23559c) {
                this.f23224f &= -5;
            } else {
                this.f23224f |= 4;
            }
        } else if (type == BigDecimal.class) {
            if (interfaceC7577o2 == null || interfaceC7577o2 == C7463a4.f23163b) {
                this.f23224f &= -9;
            } else {
                this.f23224f |= 8;
            }
        } else if (type == Date.class) {
            if (interfaceC7577o2 == null || interfaceC7577o2 == C7547k4.f23357o) {
                this.f23224f &= -17;
            } else {
                this.f23224f |= 16;
            }
        } else if (type == Enum.class) {
            if (interfaceC7577o2 == null) {
                this.f23224f &= -33;
            } else {
                this.f23224f |= 32;
            }
        }
        return interfaceC7577o2 == null ? this.f23219a.remove(type) : this.f23219a.put(type, interfaceC7577o2);
    }

    /* renamed from: p */
    public boolean m24977p(InterfaceC6016i interfaceC6016i) {
        for (int size = this.f23223e.size() - 1; size >= 0; size--) {
            if (this.f23223e.get(size) == interfaceC6016i) {
                return false;
            }
        }
        interfaceC6016i.mo6486c(this);
        this.f23223e.add(0, interfaceC6016i);
        return true;
    }

    /* renamed from: q */
    public InterfaceC7577o2 m24978q(Type type, InterfaceC7577o2 interfaceC7577o2) {
        return this.f23219a.putIfAbsent(type, interfaceC7577o2);
    }

    /* renamed from: r */
    public InterfaceC7577o2 m24979r(Type type) {
        return this.f23219a.remove(type);
    }

    /* renamed from: s */
    public boolean m24980s(InterfaceC6016i interfaceC6016i) {
        return this.f23223e.remove(interfaceC6016i);
    }

    /* renamed from: t */
    public boolean m24981t(Type type, InterfaceC7577o2 interfaceC7577o2) {
        return this.f23219a.remove(type, interfaceC7577o2);
    }

    static {
        Class[] clsArr = {Boolean.TYPE, Boolean.class, Character.class, Character.TYPE, Byte.class, Byte.TYPE, Short.class, Short.TYPE, Integer.class, Integer.TYPE, Long.class, Long.TYPE, Float.class, Float.TYPE, Double.class, Double.TYPE, BigInteger.class, BigDecimal.class, String.class, Currency.class, Date.class, UUID.class, Locale.class, e.a(), f.a(), g.a(), C3316a0.m7113a(), C3640w3.m7702a(), C3482i.m7576a(), C7609s2.m25087a(), C7601r2.m25084a(), String.class, Collections.EMPTY_LIST.getClass(), Collections.EMPTY_MAP.getClass(), Collections.EMPTY_SET.getClass()};
        int[] iArr = new int[35];
        for (int i9 = 0; i9 < 35; i9++) {
            iArr[i9] = System.identityHashCode(clsArr[i9]);
        }
        Arrays.sort(iArr);
        f23217m = iArr;
        int[] iArrCopyOf = Arrays.copyOf(iArr, 38);
        iArrCopyOf[iArrCopyOf.length - 1] = System.identityHashCode(Class.class);
        iArrCopyOf[iArrCopyOf.length - 2] = System.identityHashCode(int[].class);
        iArrCopyOf[iArrCopyOf.length - 3] = System.identityHashCode(long[].class);
        Arrays.sort(iArrCopyOf);
        f23218n = iArrCopyOf;
    }

    /* renamed from: e */
    public C7610s3 m24968e() {
        C7610s3 c7610s3M7328n = C3359l.m7328n();
        if (c7610s3M7328n != null) {
            return c7610s3M7328n;
        }
        return this.f23222d;
    }

    public C7484c7(C7610s3 c7610s3) {
        m24974k();
        this.f23222d = c7610s3;
    }
}
