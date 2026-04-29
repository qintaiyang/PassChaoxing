package p002a1;

import com.alibaba.fastjson2.C3842a0;
import com.alibaba.fastjson2.InterfaceC3857e;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import com.baidu.speech.utils.cuid.util.DeviceId;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a1.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0035j implements JSONReader.InterfaceC3836a {

    /* renamed from: d */
    public static final Class[] f102d = {Object.class, Byte.TYPE, Byte.class, Short.TYPE, Short.class, Integer.TYPE, Integer.class, Long.TYPE, Long.class, Float.TYPE, Float.class, Double.TYPE, Double.class, Number.class, BigInteger.class, BigDecimal.class, AtomicInteger.class, AtomicLong.class, AtomicBoolean.class, AtomicIntegerArray.class, AtomicLongArray.class, AtomicReference.class, Boolean.TYPE, Boolean.class, Character.TYPE, Character.class, String.class, UUID.class, Currency.class, BitSet.class, EnumSet.class, Date.class, Calendar.class, C0027e.m107a(), C0029f.m108a(), C0031g.m117a(), C3842a0.m10395a(), SimpleDateFormat.class, C0033h.m118a(), TimeUnit.class, Set.class, HashSet.class, LinkedHashSet.class, TreeSet.class, List.class, ArrayList.class, LinkedList.class, ConcurrentLinkedQueue.class, ConcurrentSkipListSet.class, CopyOnWriteArrayList.class, Collections.EMPTY_LIST.getClass(), Collections.EMPTY_MAP.getClass(), C4271s0.f8935d, C4271s0.f8937f, C4271s0.f8938g, C4271s0.f8939h, C4271s0.f8940i, C4271s0.f8941j, Collections.unmodifiableMap(new HashMap()).getClass(), Collections.unmodifiableNavigableMap(new TreeMap()).getClass(), Collections.unmodifiableSortedMap(new TreeMap()).getClass(), Map.class, HashMap.class, Hashtable.class, TreeMap.class, LinkedHashMap.class, WeakHashMap.class, IdentityHashMap.class, ConcurrentMap.class, ConcurrentHashMap.class, ConcurrentSkipListMap.class, Exception.class, IllegalAccessError.class, IllegalAccessException.class, IllegalArgumentException.class, IllegalMonitorStateException.class, IllegalStateException.class, IllegalThreadStateException.class, IndexOutOfBoundsException.class, InstantiationError.class, InstantiationException.class, InternalError.class, InterruptedException.class, LinkageError.class, NegativeArraySizeException.class, NoClassDefFoundError.class, NoSuchFieldError.class, NoSuchFieldException.class, NoSuchMethodError.class, NoSuchMethodException.class, NullPointerException.class, NumberFormatException.class, OutOfMemoryError.class, RuntimeException.class, SecurityException.class, StackOverflowError.class, StringIndexOutOfBoundsException.class, TypeNotPresentException.class, VerifyError.class, StackTraceElement.class};

    /* renamed from: a */
    public final long[] f103a;

    /* renamed from: b */
    public final ConcurrentMap<Integer, ConcurrentHashMap<Long, Class>> f104b;

    /* renamed from: c */
    public final Map<Long, Class> f105c;

    public C0035j(Class... clsArr) {
        this(false, clsArr);
    }

    public C0035j(boolean z11, Class... clsArr) {
        this(z11, m120k(Arrays.asList(clsArr)));
    }

    /* renamed from: k */
    public static String[] m120k(Collection<Class> collection) {
        HashSet hashSet = new HashSet();
        for (Class cls : collection) {
            if (cls != null) {
                hashSet.add(C4271s0.m11196l(cls));
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    @Override // com.alibaba.fastjson2.JSONReader.InterfaceC3836a
    /* renamed from: c */
    public Class<?> mo121c(String str, Class<?> cls, long j11) {
        long j12;
        Class<?> clsM123l;
        if (DeviceId.CUIDInfo.I_FIXED.equals(str)) {
            str = "Object";
        }
        int length = str.length();
        long j13 = -3750763034362895579L;
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '$') {
                cCharAt = '.';
            }
            long j14 = (j13 ^ cCharAt) * 1099511628211L;
            if (Arrays.binarySearch(this.f103a, j14) >= 0) {
                long jM11246a = C4279x.m11246a(str);
                Class<?> clsMo122e = mo122e(jM11246a, cls, j11);
                if (clsMo122e == null && (clsMo122e = C4271s0.m11198n(str)) != null && (clsM123l = m123l(jM11246a, clsMo122e)) != null) {
                    clsMo122e = clsM123l;
                }
                if (clsMo122e != null) {
                    return clsMo122e;
                }
            }
            i11++;
            j13 = j14;
        }
        long jM11246a2 = C4279x.m11246a(str);
        if (str.length() <= 0 || str.charAt(0) != '[') {
            j12 = j11;
        } else {
            j12 = j11;
            Class<?> clsMo122e2 = mo122e(jM11246a2, cls, j12);
            if (clsMo122e2 != null) {
                return clsMo122e2;
            }
            String strSubstring = str.substring(1);
            Class<?> componentType = cls != null ? cls.getComponentType() : null;
            Class<?> clsMo121c = mo121c(strSubstring, componentType, j12);
            if (clsMo121c != null) {
                if (clsMo121c != componentType) {
                    cls = C4271s0.m11189e(clsMo121c);
                }
                Class<?> clsM123l2 = m123l(jM11246a2, cls);
                return clsM123l2 != null ? clsM123l2 : cls;
            }
        }
        Class clsM11194j = C4271s0.m11194j(str);
        if (clsM11194j != null) {
            String strM11196l = C4271s0.m11196l(clsM11194j);
            if (!str.equals(strM11196l)) {
                Class<?> clsMo121c2 = mo121c(strM11196l, cls, j12);
                if (clsMo121c2 != null) {
                    m123l(jM11246a2, clsMo121c2);
                }
                return clsMo121c2;
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader.InterfaceC3836a
    /* renamed from: e */
    public Class<?> mo122e(long j11, Class<?> cls, long j12) {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null && contextClassLoader != InterfaceC3857e.class.getClassLoader()) {
            ConcurrentHashMap<Long, Class> concurrentHashMap = this.f104b.get(Integer.valueOf(System.identityHashCode(contextClassLoader)));
            if (concurrentHashMap != null) {
                return concurrentHashMap.get(Long.valueOf(j11));
            }
        }
        return this.f105c.get(Long.valueOf(j11));
    }

    /* renamed from: l */
    public final Class m123l(long j11, Class cls) {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null && contextClassLoader != InterfaceC3857e.class.getClassLoader()) {
            int iIdentityHashCode = System.identityHashCode(contextClassLoader);
            ConcurrentHashMap<Long, Class> concurrentHashMap = this.f104b.get(Integer.valueOf(iIdentityHashCode));
            if (concurrentHashMap == null) {
                this.f104b.putIfAbsent(Integer.valueOf(iIdentityHashCode), new ConcurrentHashMap<>());
                concurrentHashMap = this.f104b.get(Integer.valueOf(iIdentityHashCode));
            }
            return concurrentHashMap.putIfAbsent(Long.valueOf(j11), cls);
        }
        return (Class) this.f105c.putIfAbsent(Long.valueOf(j11), cls);
    }

    public C0035j(String... strArr) {
        this(false, strArr);
    }

    public C0035j(boolean z11) {
        this(z11, new String[0]);
    }

    public C0035j(boolean z11, String... strArr) {
        this.f104b = new ConcurrentHashMap();
        this.f105c = new ConcurrentHashMap(16, 0.75f, 1);
        HashSet<String> hashSet = new HashSet();
        if (z11) {
            for (Class cls : f102d) {
                hashSet.add(C4271s0.m11196l(cls));
            }
        }
        for (String str : strArr) {
            if (str != null && !str.isEmpty()) {
                Class clsM11194j = C4271s0.m11194j(str);
                hashSet.add(clsM11194j != null ? C4271s0.m11196l(clsM11194j) : str);
            }
        }
        int size = hashSet.size();
        long[] jArrCopyOf = new long[size];
        int i11 = 0;
        for (String str2 : hashSet) {
            long j11 = -3750763034362895579L;
            for (int i12 = 0; i12 < str2.length(); i12++) {
                char cCharAt = str2.charAt(i12);
                if (cCharAt == '$') {
                    cCharAt = '.';
                }
                j11 = (j11 ^ cCharAt) * 1099511628211L;
            }
            jArrCopyOf[i11] = j11;
            i11++;
        }
        jArrCopyOf = i11 != size ? Arrays.copyOf(jArrCopyOf, i11) : jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.f103a = jArrCopyOf;
    }
}
