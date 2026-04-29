package com.alibaba.fastjson2.reader;

import androidx.core.util.C1341a;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.InterfaceC3857e;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import java.util.function.Function;
import p642i1.InterfaceC33752a;
import p642i1.InterfaceC33756e;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ObjectReaderProvider implements InterfaceC33752a {

    /* renamed from: n */
    public static final boolean f7954n;

    /* renamed from: o */
    public static final String[] f7955o;

    /* renamed from: p */
    public static final String[] f7956p;

    /* renamed from: q */
    public static JSONReader.InterfaceC3836a f7957q;

    /* renamed from: r */
    public static Consumer<Class> f7958r;

    /* renamed from: s */
    public static boolean f7959s;

    /* renamed from: t */
    public static Long f7960t;

    /* renamed from: h */
    public final C4058m5 f7968h;

    /* renamed from: k */
    public long[] f7971k;

    /* renamed from: a */
    public final ConcurrentMap<Type, InterfaceC4144u3> f7961a = new ConcurrentHashMap();

    /* renamed from: b */
    public final ConcurrentMap<Type, InterfaceC4144u3> f7962b = new ConcurrentHashMap();

    /* renamed from: c */
    public final ConcurrentMap<Integer, ConcurrentHashMap<Long, InterfaceC4144u3>> f7963c = new ConcurrentHashMap();

    /* renamed from: d */
    public final ConcurrentMap<Long, InterfaceC4144u3> f7964d = new ConcurrentHashMap();

    /* renamed from: e */
    public final ConcurrentMap<Class, Class> f7965e = new ConcurrentHashMap();

    /* renamed from: f */
    public final LRUAutoTypeCache f7966f = new LRUAutoTypeCache(1024);

    /* renamed from: g */
    public ConcurrentMap<Type, Map<Type, Function>> f7967g = new ConcurrentHashMap();

    /* renamed from: i */
    public final List<InterfaceC33756e> f7969i = new ArrayList();

    /* renamed from: l */
    public JSONReader.InterfaceC3836a f7972l = f7957q;

    /* renamed from: m */
    public Consumer<Class> f7973m = f7958r;

    /* renamed from: j */
    public long[] f7970j = {-9164606388214699518L, -8754006975464705441L, -8720046426850100497L, -8649961213709896794L, -8614556368991373401L, -8382625455832334425L, -8165637398350707645L, -8109300701639721088L, -7966123100503199569L, -7921218830998286408L, -7775351613326101303L, -7768608037458185275L, -7766605818834748097L, -6835437086156813536L, -6316154655839304624L, -6179589609550493385L, -6149130139291498841L, -6149093380703242441L, -6088208984980396913L, -6025144546313590215L, -5939269048541779808L, -5885964883385605994L, -5767141746063564198L, -5764804792063216819L, -5472097725414717105L, -5194641081268104286L, -5076846148177416215L, -4837536971810737970L, -4836620931940850535L, -4733542790109620528L, -4703320437989596122L, -4608341446948126581L, -4537258998789938600L, -4438775680185074100L, -4314457471973557243L, -4150995715611818742L, -4082057040235125754L, -3975378478825053783L, -3967588558552655563L, -3935185854875733362L, -3319207949486691020L, -3077205613010077203L, -3053747177772160511L, -2995060141064716555L, -2825378362173150292L, -2533039401923731906L, -2439930098895578154L, -2378990704010641148L, -2364987994247679115L, -2262244760619952081L, -2192804397019347313L, -2095516571388852610L, -1872417015366588117L, -1650485814983027158L, -1589194880214235129L, -965955008570215305L, -905177026366752536L, -831789045734283466L, -803541446955902575L, -731978084025273882L, -666475508176557463L, -582813228520337988L, -254670111376247151L, -219577392946377768L, -190281065685395680L, -26639035867733124L, -9822483067882491L, 4750336058574309L, 33238344207745342L, 156405680656087946L, 218512992947536312L, 313864100207897507L, 386461436234701831L, 744602970950881621L, 823641066473609950L, 1073634739308289776L, 1153291637701043748L, 1203232727967308606L, 1214780596910349029L, 1268707909007641340L, 1459860845934817624L, 1502845958873959152L, 1534439610567445754L, 1698504441317515818L, 1818089308493370394L, 2078113382421334967L, 2164696723069287854L, 2622551729063269307L, 2653453629929770569L, 2660670623866180977L, 2731823439467737506L, 2836431254737891113L, 2930861374593775110L, 3058452313624178956L, 3085473968517218653L, 3089451460101527857L, 3114862868117605599L, 3129395579983849527L, 3256258368248066264L, 3452379460455804429L, 3547627781654598988L, 3637939656440441093L, 3688179072722109200L, 3718352661124136681L, 3730752432285826863L, 3740226159580918099L, 3794316665763266033L, 3977090344859527316L, 4000049462512838776L, 4046190361520671643L, 4147696707147271408L, 4193204392725694463L, 4215053018660518963L, 4241163808635564644L, 4254584350247334433L, 4814658433570175913L, 4841947709850912914L, 4904007817188630457L, 5100336081510080343L, 5120543992130540564L, 5274044858141538265L, 5347909877633654828L, 5450448828334921485L, 5474268165959054640L, 5545425291794704408L, 5596129856135573697L, 5688200883751798389L, 5751393439502795295L, 5916409771425455946L, 5944107969236155580L, 6007332606592876737L, 6090377589998869205L, 6280357960959217660L, 6456855723474196908L, 6511035576063254270L, 6534946468240507089L, 6584624952928234050L, 6734240326434096246L, 6742705432718011780L, 6800727078373023163L, 6854854816081053523L, 7045245923763966215L, 7123326897294507060L, 7164889056054194741L, 7179336928365889465L, 7240293012336844478L, 7347653049056829645L, 7375862386996623731L, 7442624256860549330L, 7617522210483516279L, 7658177784286215602L, 8055461369741094911L, 8064026652676081192L, 8389032537095247355L, 8488266005336625107L, 8537233257283452655L, 8735538376409180149L, 8838294710098435315L, 8861402923078831179L, 9140390920032557669L, 9140416208800006522L, 9144212112462101475L};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LRUAutoTypeCache extends LinkedHashMap<String, Date> {
        private final int maxSize;

        public LRUAutoTypeCache(int i11) {
            super(16, 0.75f, false);
            this.maxSize = i11;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, Date> entry) {
            if (size() > this.maxSize) {
                return true;
            }
            return false;
        }
    }

    public ObjectReaderProvider() {
        long[] jArr;
        String[] strArr = f7956p;
        if (strArr != null) {
            jArr = new long[strArr.length + 1];
            int i11 = 0;
            while (true) {
                String[] strArr2 = f7956p;
                if (i11 >= strArr2.length) {
                    break;
                }
                jArr[i11] = C4279x.m11246a(strArr2[i11]);
                i11++;
            }
        } else {
            jArr = new long[1];
        }
        jArr[jArr.length - 1] = -6293031534589903644L;
        Arrays.sort(jArr);
        this.f7971k = jArr;
        this.f7964d.put(Long.valueOf(C3977f3.f8092d), C3977f3.f8091c);
        this.f7964d.put(Long.valueOf(C4279x.m11246a(String.class.getName())), C4128s9.f8580c);
        this.f7964d.put(Long.valueOf(C4279x.m11246a(C4271s0.m11196l(HashMap.class))), C3935b9.f8005p);
        this.f7968h = C4058m5.f8377a;
        this.f7969i.add(new C3943c5(this));
        m10679t();
    }

    /* renamed from: p */
    public InterfaceC4144u3 m10675p(Type type) {
        return m10676q(type, false);
    }

    static {
        Class clsM11198n;
        Class clsM11198n2;
        String property = System.getProperty(C3885l.f7884b);
        if (property == null) {
            property = C3885l.m10616t(C3885l.f7884b);
        }
        if (property == null || property.length() <= 0) {
            f7955o = new String[0];
        } else {
            f7955o = property.split(",");
        }
        String property2 = System.getProperty(C3885l.f7885c);
        if (property2 == null) {
            property2 = C3885l.m10616t(C3885l.f7885c);
        }
        if (property2 == null || property2.length() <= 0) {
            f7956p = new String[0];
        } else {
            f7956p = property2.split(",");
        }
        String property3 = System.getProperty(C3885l.f7887e);
        if (property3 == null || property3.isEmpty()) {
            property3 = C3885l.m10616t(C3885l.f7887e);
        }
        if (property3 != null) {
            property3 = property3.trim();
        }
        if (property3 != null && !property3.isEmpty() && (clsM11198n2 = C4271s0.m11198n(property3)) != null) {
            try {
                f7957q = (JSONReader.InterfaceC3836a) clsM11198n2.newInstance();
            } catch (Exception unused) {
                f7959s = true;
            }
        }
        String property4 = System.getProperty(C3885l.f7886d);
        if (property4 == null || property4.isEmpty()) {
            property4 = C3885l.m10616t(C3885l.f7886d);
        }
        if (property4 != null) {
            property4 = property4.trim();
        }
        if (property4 != null && !property4.isEmpty() && (clsM11198n = C4271s0.m11198n(property4)) != null) {
            try {
                f7958r = C1341a.m1793a(clsM11198n.newInstance());
            } catch (Exception unused2) {
                f7959s = true;
            }
        }
        String property5 = System.getProperty("fastjson.parser.safeMode");
        if (property5 == null || property5.isEmpty()) {
            property5 = C3885l.m10616t("fastjson.parser.safeMode");
        }
        if (property5 == null || property5.isEmpty()) {
            property5 = System.getProperty("fastjson2.parser.safeMode");
        }
        if (property5 == null || property5.isEmpty()) {
            property5 = C3885l.m10616t("fastjson2.parser.safeMode");
        }
        if (property5 != null) {
            property5 = property5.trim();
        }
        f7954n = C40111a.f146200j.equals(property5);
    }

    /* renamed from: A */
    public void m10655A(JSONReader.InterfaceC3836a interfaceC3836a) {
        this.f7972l = interfaceC3836a;
    }

    /* renamed from: B */
    public void m10656B(Consumer<Class> consumer) {
        this.f7973m = consumer;
    }

    /* renamed from: C */
    public boolean m10657C(InterfaceC33756e interfaceC33756e) {
        return this.f7969i.remove(interfaceC33756e);
    }

    /* renamed from: D */
    public InterfaceC4144u3 m10658D(Type type) {
        return this.f7961a.remove(type);
    }

    /* renamed from: E */
    public boolean m10659E(Type type, InterfaceC4144u3 interfaceC4144u3) {
        return this.f7961a.remove(type, interfaceC4144u3);
    }

    @Override // p642i1.InterfaceC33752a
    /* renamed from: a */
    public Class mo10660a(Class cls) {
        return this.f7965e.get(cls);
    }

    /* renamed from: b */
    public void m10661b(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        long jM11246a = C4279x.m11246a(str);
        if (Arrays.binarySearch(this.f7971k, jM11246a) < 0) {
            long[] jArr = this.f7971k;
            int length = jArr.length;
            long[] jArr2 = new long[length + 1];
            jArr2[length] = jM11246a;
            System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
            Arrays.sort(jArr2);
            this.f7971k = jArr2;
        }
    }

    /* renamed from: c */
    public void m10662c(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        long jM11246a = C4279x.m11246a(str);
        if (Arrays.binarySearch(this.f7970j, jM11246a) < 0) {
            long[] jArr = this.f7970j;
            int length = jArr.length;
            long[] jArr2 = new long[length + 1];
            jArr2[length] = jM11246a;
            System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
            Arrays.sort(jArr2);
            this.f7970j = jArr2;
        }
    }

    /* renamed from: d */
    public final void m10663d(String str, Class cls) {
        Consumer<Class> consumer = this.f7973m;
        if (consumer != null) {
            consumer.accept(cls);
        }
        synchronized (this.f7966f) {
            this.f7966f.putIfAbsent(str, new Date());
        }
    }

    /* renamed from: e */
    public Class<?> m10664e(String str, Class<?> cls, long j11) {
        Class<?> clsM11198n;
        Class<?> clsMo121c;
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.InterfaceC3836a interfaceC3836a = this.f7972l;
        if (interfaceC3836a != null && (clsMo121c = interfaceC3836a.mo121c(str, cls, j11)) != null) {
            m10663d(str, clsMo121c);
            return clsMo121c;
        }
        if (f7954n) {
            return null;
        }
        int length = str.length();
        if (length >= 192) {
            throw new JSONException("autoType is not support. " + str);
        }
        if (str.charAt(0) == '[') {
            m10664e(str.substring(1), null, j11);
        }
        if (cls != null && cls.getName().equals(str)) {
            m10663d(str, cls);
            return cls;
        }
        boolean z11 = (j11 & JSONReader.Feature.SupportAutoType.mask) != 0;
        if (z11) {
            int i11 = 0;
            long j12 = -3750763034362895579L;
            while (i11 < length) {
                char cCharAt = str.charAt(i11);
                if (cCharAt == '$') {
                    cCharAt = '.';
                }
                long j13 = (j12 ^ cCharAt) * 1099511628211L;
                if (Arrays.binarySearch(this.f7971k, j13) >= 0 && (clsM11198n = C4271s0.m11198n(str)) != null) {
                    if (cls == null || cls.isAssignableFrom(clsM11198n)) {
                        m10663d(str, clsM11198n);
                        return clsM11198n;
                    }
                    throw new JSONException("type not match. " + str + " -> " + cls.getName());
                }
                if (Arrays.binarySearch(this.f7970j, j13) >= 0 && C4271s0.m11194j(str) == null) {
                    throw new JSONException("autoType is not support. " + str);
                }
                i11++;
                j12 = j13;
            }
        }
        if (!z11) {
            long j14 = -3750763034362895579L;
            for (int i12 = 0; i12 < length; i12++) {
                char cCharAt2 = str.charAt(i12);
                if (cCharAt2 == '$') {
                    cCharAt2 = '.';
                }
                j14 = (cCharAt2 ^ j14) * 1099511628211L;
                if (Arrays.binarySearch(this.f7970j, j14) >= 0) {
                    throw new JSONException("autoType is not support. " + str);
                }
                if (Arrays.binarySearch(this.f7971k, j14) >= 0) {
                    Class<?> clsM11198n2 = C4271s0.m11198n(str);
                    if (clsM11198n2 == null || cls == null || cls.isAssignableFrom(clsM11198n2)) {
                        m10663d(str, clsM11198n2);
                        return clsM11198n2;
                    }
                    throw new JSONException("type not match. " + str + " -> " + cls.getName());
                }
            }
        }
        if (!z11) {
            return null;
        }
        Class<?> clsM11194j = C4271s0.m11194j(str);
        if (clsM11194j != null) {
            if (cls == null || cls == Object.class || clsM11194j == HashMap.class || cls.isAssignableFrom(clsM11194j)) {
                m10663d(str, clsM11194j);
                return clsM11194j;
            }
            throw new JSONException("type not match. " + str + " -> " + cls.getName());
        }
        Class<?> clsM11198n3 = C4271s0.m11198n(str);
        if (clsM11198n3 != null) {
            if (ClassLoader.class.isAssignableFrom(clsM11198n3) || C4237b0.m11107b(clsM11198n3)) {
                throw new JSONException("autoType is not support. " + str);
            }
            if (cls != null) {
                if (cls.isAssignableFrom(clsM11198n3)) {
                    m10663d(str, clsM11198n3);
                    return clsM11198n3;
                }
                throw new JSONException("type not match. " + str + " -> " + cls.getName());
            }
        }
        m10663d(str, clsM11198n3);
        return clsM11198n3;
    }

    /* renamed from: f */
    public void m10665f(Class cls) {
        this.f7965e.remove(cls);
        this.f7961a.remove(cls);
        this.f7962b.remove(cls);
        Iterator<ConcurrentHashMap<Long, InterfaceC4144u3>> it = this.f7963c.values().iterator();
        while (it.hasNext()) {
            Iterator<Map.Entry<Long, InterfaceC4144u3>> it2 = it.next().entrySet().iterator();
            while (it2.hasNext()) {
                if (it2.next().getValue().mo9759f() == cls) {
                    it2.remove();
                }
            }
        }
        BeanUtils.m11090m(cls);
    }

    /* renamed from: g */
    public void m10666g(ClassLoader classLoader) {
        Iterator<Map.Entry<Class, Class>> it = this.f7965e.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().getClassLoader() == classLoader) {
                it.remove();
            }
        }
        Iterator<Map.Entry<Type, InterfaceC4144u3>> it2 = this.f7961a.entrySet().iterator();
        while (it2.hasNext()) {
            Class<?> clsM11190f = C4271s0.m11190f(it2.next().getKey());
            if (clsM11190f != null && clsM11190f.getClassLoader() == classLoader) {
                it2.remove();
            }
        }
        Iterator<Map.Entry<Type, InterfaceC4144u3>> it3 = this.f7962b.entrySet().iterator();
        while (it3.hasNext()) {
            Class<?> clsM11190f2 = C4271s0.m11190f(it3.next().getKey());
            if (clsM11190f2 != null && clsM11190f2.getClassLoader() == classLoader) {
                it3.remove();
            }
        }
        this.f7963c.remove(Integer.valueOf(System.identityHashCode(classLoader)));
        BeanUtils.m11091n(classLoader);
    }

    /* renamed from: h */
    public void m10667h() {
        this.f7965e.clear();
    }

    /* renamed from: i */
    public JSONReader.InterfaceC3836a m10668i() {
        return this.f7972l;
    }

    /* renamed from: j */
    public Consumer<Class> m10669j() {
        return this.f7973m;
    }

    /* renamed from: k */
    public Map<String, Date> m10670k() {
        return this.f7966f;
    }

    /* renamed from: m */
    public List<InterfaceC33756e> m10672m() {
        return this.f7969i;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC4144u3 m10673n(long j11) {
        Long l11;
        InterfaceC4144u3 interfaceC4144u3;
        Long l12 = f7960t;
        if (l12 == null) {
            l11 = new Long(j11);
            f7960t = l11;
        } else {
            l11 = j11 == l12.longValue() ? f7960t : new Long(j11);
        }
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader == null || contextClassLoader == InterfaceC3857e.class.getClassLoader()) {
            interfaceC4144u3 = null;
        } else {
            ConcurrentHashMap<Long, InterfaceC4144u3> concurrentHashMap = this.f7963c.get(Integer.valueOf(System.identityHashCode(contextClassLoader)));
            if (concurrentHashMap != null) {
                interfaceC4144u3 = concurrentHashMap.get(l11);
            }
        }
        return interfaceC4144u3 == null ? this.f7964d.get(l11) : interfaceC4144u3;
    }

    /* renamed from: q */
    public InterfaceC4144u3 m10676q(Type type, boolean z11) {
        InterfaceC4144u3 interfaceC4144u3M10676q;
        InterfaceC4144u3 interfaceC4144u3M10676q2;
        if (type == null) {
            type = Object.class;
        }
        InterfaceC4144u3 interfaceC4144u3M10917I = z11 ? this.f7962b.get(type) : this.f7961a.get(type);
        if (interfaceC4144u3M10917I != null) {
            return interfaceC4144u3M10917I;
        }
        Iterator<InterfaceC33756e> it = this.f7969i.iterator();
        while (it.hasNext()) {
            interfaceC4144u3M10917I = it.next().mo9746c(this, type);
            if (interfaceC4144u3M10917I != null) {
                InterfaceC4144u3 interfaceC4144u3PutIfAbsent = z11 ? this.f7962b.putIfAbsent(type, interfaceC4144u3M10917I) : this.f7961a.putIfAbsent(type, interfaceC4144u3M10917I);
                return interfaceC4144u3PutIfAbsent != null ? interfaceC4144u3PutIfAbsent : interfaceC4144u3M10917I;
            }
        }
        boolean z12 = false;
        if (type instanceof TypeVariable) {
            Type[] bounds = ((TypeVariable) type).getBounds();
            if (bounds.length > 0) {
                Type type2 = bounds[0];
                if ((type2 instanceof Class) && (interfaceC4144u3M10676q2 = m10676q(type2, z11)) != null) {
                    InterfaceC4144u3 interfaceC4144u3M10677r = m10677r(z11, type, interfaceC4144u3M10676q2);
                    return interfaceC4144u3M10677r != null ? interfaceC4144u3M10677r : interfaceC4144u3M10676q2;
                }
            }
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (rawType instanceof Class) {
                Class cls = (Class) rawType;
                Class superclass = cls;
                while (true) {
                    if (superclass == Object.class) {
                        break;
                    }
                    if (superclass.getTypeParameters().length > 0) {
                        z12 = true;
                        break;
                    }
                    superclass = superclass.getSuperclass();
                }
                if ((actualTypeArguments.length == 0 || !z12) && (interfaceC4144u3M10676q = m10676q(cls, z11)) != null) {
                    InterfaceC4144u3 interfaceC4144u3M10677r2 = m10677r(z11, type, interfaceC4144u3M10676q);
                    return interfaceC4144u3M10677r2 != null ? interfaceC4144u3M10677r2 : interfaceC4144u3M10676q;
                }
            }
        }
        Class<?> clsM11195k = C4271s0.m11195k(type);
        String name = clsM11195k.getName();
        if (interfaceC4144u3M10917I == null && !z11 && name.equals("com.google.common.collect.ArrayListMultimap")) {
            interfaceC4144u3M10917I = C3935b9.m10702o(null, clsM11195k, 0L);
        }
        if (interfaceC4144u3M10917I == null) {
            interfaceC4144u3M10917I = m10671l().m10917I(clsM11195k, type, z11, this);
        }
        InterfaceC4144u3 interfaceC4144u3M10677r3 = m10677r(z11, type, interfaceC4144u3M10917I);
        return interfaceC4144u3M10677r3 != null ? interfaceC4144u3M10677r3 : interfaceC4144u3M10917I;
    }

    /* renamed from: r */
    public final InterfaceC4144u3 m10677r(boolean z11, Type type, InterfaceC4144u3 interfaceC4144u3) {
        return z11 ? this.f7962b.putIfAbsent(type, interfaceC4144u3) : this.f7961a.putIfAbsent(type, interfaceC4144u3);
    }

    /* renamed from: s */
    public Function m10678s(Type type, Type type2) {
        Map<Type, Function> map = this.f7967g.get(type);
        if (map == null) {
            return null;
        }
        return C3936ba.m10704a(map.get(type2));
    }

    /* renamed from: t */
    public void m10679t() {
        Iterator<InterfaceC33756e> it = this.f7969i.iterator();
        while (it.hasNext()) {
            it.next().mo9747d(this);
        }
    }

    /* renamed from: u */
    public void m10680u(Class cls, Class cls2) {
        if (cls2 == null) {
            this.f7965e.remove(cls);
        } else {
            this.f7965e.put(cls, cls2);
        }
        this.f7961a.remove(cls);
        this.f7962b.remove(cls);
    }

    /* renamed from: v */
    public InterfaceC4144u3 m10681v(Type type, InterfaceC4144u3 interfaceC4144u3) {
        return interfaceC4144u3 == null ? this.f7961a.remove(type) : this.f7961a.put(type, interfaceC4144u3);
    }

    /* renamed from: w */
    public boolean m10682w(InterfaceC33756e interfaceC33756e) {
        for (int size = this.f7969i.size() - 1; size >= 0; size--) {
            if (this.f7969i.get(size) == interfaceC33756e) {
                return false;
            }
        }
        interfaceC33756e.mo9747d(this);
        this.f7969i.add(0, interfaceC33756e);
        return true;
    }

    /* renamed from: x */
    public InterfaceC4144u3 m10683x(Type type, InterfaceC4144u3 interfaceC4144u3) {
        return this.f7961a.putIfAbsent(type, interfaceC4144u3);
    }

    /* renamed from: z */
    public Function m10685z(Type type, Type type2, Function function) {
        Map<Type, Function> map = this.f7967g.get(type);
        if (map == null) {
            this.f7967g.putIfAbsent(type, new ConcurrentHashMap());
            map = this.f7967g.get(type);
        }
        return C3936ba.m10704a(map.putIfAbsent(type2, function));
    }

    /* renamed from: l */
    public C4058m5 m10671l() {
        C4058m5 c4058m5M10609m = C3885l.m10609m();
        if (c4058m5M10609m != null) {
            return c4058m5M10609m;
        }
        return this.f7968h;
    }

    /* renamed from: o */
    public InterfaceC4144u3 m10674o(String str, Class<?> cls, long j11) {
        boolean z11;
        Class<?> clsM10664e = m10664e(str, cls, j11);
        if (clsM10664e == null) {
            return null;
        }
        if ((j11 & JSONReader.Feature.FieldBased.mask) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        InterfaceC4144u3 interfaceC4144u3M10676q = m10676q(clsM10664e, z11);
        m10684y(C4279x.m11246a(str), interfaceC4144u3M10676q);
        return interfaceC4144u3M10676q;
    }

    /* renamed from: y */
    public void m10684y(long j11, InterfaceC4144u3 interfaceC4144u3) {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null && contextClassLoader != InterfaceC3857e.class.getClassLoader()) {
            int iIdentityHashCode = System.identityHashCode(contextClassLoader);
            ConcurrentHashMap<Long, InterfaceC4144u3> concurrentHashMap = this.f7963c.get(Integer.valueOf(iIdentityHashCode));
            if (concurrentHashMap == null) {
                this.f7963c.putIfAbsent(Integer.valueOf(iIdentityHashCode), new ConcurrentHashMap<>());
                concurrentHashMap = this.f7963c.get(Integer.valueOf(iIdentityHashCode));
            }
            concurrentHashMap.putIfAbsent(Long.valueOf(j11), interfaceC4144u3);
        }
        this.f7964d.putIfAbsent(Long.valueOf(j11), interfaceC4144u3);
    }

    public ObjectReaderProvider(C4058m5 c4058m5) {
        long[] jArr;
        String[] strArr = f7956p;
        if (strArr == null) {
            jArr = new long[1];
        } else {
            jArr = new long[strArr.length + 1];
            int i11 = 0;
            while (true) {
                String[] strArr2 = f7956p;
                if (i11 >= strArr2.length) {
                    break;
                }
                jArr[i11] = C4279x.m11246a(strArr2[i11]);
                i11++;
            }
        }
        jArr[jArr.length - 1] = -6293031534589903644L;
        Arrays.sort(jArr);
        this.f7971k = jArr;
        this.f7964d.put(Long.valueOf(C3977f3.f8092d), C3977f3.f8091c);
        this.f7964d.put(Long.valueOf(C4279x.m11246a(String.class.getName())), C4128s9.f8580c);
        this.f7964d.put(Long.valueOf(C4279x.m11246a(C4271s0.m11196l(HashMap.class))), C3935b9.f8005p);
        this.f7968h = c4058m5;
        this.f7969i.add(new C3943c5(this));
        m10679t();
    }
}
