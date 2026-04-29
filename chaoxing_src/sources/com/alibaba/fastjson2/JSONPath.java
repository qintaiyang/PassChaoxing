package com.alibaba.fastjson2;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.android.arouter.utils.C3734b;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC3955d5;
import com.alibaba.fastjson2.reader.AbstractC4030k;
import com.alibaba.fastjson2.reader.InterfaceC3996ga;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import com.alibaba.fastjson2.util.C4281z;
import io.noties.markwon.image.C34306j;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.regex.Pattern;
import kotlin.text.C36700v0;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import p055c1.C3055f;
import p1035w1.AbstractC40927e;
import p1035w1.C40917c7;
import p1035w1.C41018p2;
import p1035w1.InterfaceC41010o2;
import p865pv.C39136a;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class JSONPath {

    /* renamed from: e */
    public static final JSONReader.C3837b f7491e = C3885l.m10600d();

    /* renamed from: f */
    public static C3802i f7492f = new C3802i(new Function() { // from class: com.alibaba.fastjson2.o
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return JSONPath.m9933V(obj);
        }
    });

    /* renamed from: g */
    public static C3802i f7493g = new C3802i(new C3055f(null));

    /* renamed from: h */
    public static C3802i f7494h = new C3802i(new Function() { // from class: com.alibaba.fastjson2.p
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return JSONPath.m9944v(obj);
        }
    });

    /* renamed from: i */
    public static C3802i f7495i = new C3802i(new Function() { // from class: com.alibaba.fastjson2.q
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return JSONPath.m9935c(obj);
        }
    });

    /* renamed from: j */
    public static C3802i f7496j = new C3802i(new Function() { // from class: com.alibaba.fastjson2.r
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return JSONPath.m9934a(obj);
        }
    });

    /* renamed from: k */
    public static C3802i f7497k = new C3802i(new Function() { // from class: com.alibaba.fastjson2.s
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return JSONPath.m9922A(obj);
        }
    });

    /* renamed from: l */
    public static C3802i f7498l = new C3802i(new Function() { // from class: com.alibaba.fastjson2.t
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return JSONPath.m9941k(obj);
        }
    });

    /* renamed from: a */
    public JSONReader.C3837b f7499a;

    /* renamed from: b */
    public JSONWriter.C3839a f7500b;

    /* renamed from: c */
    public final String f7501c;

    /* renamed from: d */
    public final long f7502d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Operator {
        EQ,
        NE,
        GT,
        GE,
        LT,
        LE,
        LIKE,
        NOT_LIKE,
        RLIKE,
        NOT_RLIKE,
        IN,
        NOT_IN,
        BETWEEN,
        NOT_BETWEEN,
        AND,
        OR,
        REG_MATCH,
        STARTS_WITH,
        CONTAINS,
        NOT_CONTAINS
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$a0 */
    public static final class C3787a0 extends AbstractC3830w {

        /* renamed from: f */
        public final long[] f7512f;

        /* renamed from: g */
        public final boolean f7513g;

        public C3787a0(String str, long j11, String[] strArr, long[] jArr, long[] jArr2, boolean z11) {
            super(str, j11, strArr, jArr, null);
            this.f7512f = jArr2;
            this.f7513g = z11;
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo9970j(Object obj) {
            if (obj instanceof Collection) {
                Collection collection = (Collection) obj;
                for (long j11 : this.f7512f) {
                    for (Object obj2 : collection) {
                        if ((((obj2 instanceof Byte) || (obj2 instanceof Short) || (obj2 instanceof Integer) || (obj2 instanceof Long)) && ((Number) obj2).longValue() == j11) || (((obj2 instanceof Float) && j11 == ((Float) obj2).floatValue()) || ((obj2 instanceof Double) && j11 == ((Double) obj2).doubleValue()))) {
                            break;
                        }
                        if (obj2 instanceof BigDecimal) {
                            BigDecimal bigDecimal = (BigDecimal) obj2;
                            if (j11 != bigDecimal.longValue() || !bigDecimal.equals(BigDecimal.valueOf(j11))) {
                                if (obj2 instanceof BigInteger) {
                                    BigInteger bigInteger = (BigInteger) obj2;
                                    if (j11 != bigInteger.longValue() || !bigInteger.equals(BigInteger.valueOf(j11))) {
                                    }
                                }
                            }
                        }
                    }
                }
                return !this.f7513g;
            }
            return this.f7513g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$b */
    public static final class C3788b extends AbstractC3813n0 {

        /* renamed from: b */
        public static final C3788b f7514b = new C3788b(false);

        /* renamed from: c */
        public static final C3788b f7515c = new C3788b(true);

        /* renamed from: a */
        public final boolean f7516a;

        /* JADX WARN: Code restructure failed: missing block: B:66:0x00e8, code lost:
        
            r11.f7531g = r3;
            r11.f7532h = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00ec, code lost:
        
            return;
         */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x00f2  */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            Object objMo10101e3;
            C3792d c3792d2 = c3792d.f7526b;
            if (c3792d2 != null && c3792d2.f7532h) {
                mo9972c(c3792d);
                return;
            }
            if (jSONReader.mo10062S0()) {
                JSONArray jSONArray = new JSONArray();
                if (!jSONReader.mo10116j1(InterfaceC3877j.a.f7839k)) {
                    if (!jSONReader.mo10049L0() || c3792d.f7528d == null) {
                        throw new JSONException("TODO");
                    }
                    return;
                }
                while (!jSONReader.mo10116j1((byte) -91)) {
                    if (jSONReader.mo10133n3()) {
                        Object objMo10083Z1 = jSONReader.mo10083Z1();
                        if (this.f7516a && (objMo10083Z1 instanceof Collection)) {
                            jSONArray.addAll((Collection) objMo10083Z1);
                        } else {
                            jSONArray.add(objMo10083Z1);
                        }
                    }
                }
                c3792d.f7531g = jSONArray;
                return;
            }
            boolean z11 = c3792d.f7528d == null && (c3792d.f7525a.f7502d & Feature.AlwaysReturnList.mask) != 0;
            JSONArray jSONArray2 = new JSONArray();
            if (!jSONReader.mo10119k1('{')) {
                if (jSONReader.f7646d != '[') {
                    throw new JSONException("TODO");
                }
                jSONReader.mo10106g1();
                while (jSONReader.f7646d != ']') {
                    Object objMo10083Z12 = jSONReader.mo10083Z1();
                    if (c3792d.f7528d == null && (objMo10083Z12 instanceof Map)) {
                        jSONArray2.addAll(((Map) objMo10083Z12).values());
                    } else {
                        jSONArray2.add(objMo10083Z12);
                    }
                    if (jSONReader.f7646d == ',') {
                        jSONReader.mo10106g1();
                    }
                }
                jSONReader.mo10106g1();
                if (c3792d.f7528d != null) {
                    c3792d.f7531g = new C3817p0(jSONArray2);
                } else {
                    c3792d.f7531g = jSONArray2;
                }
                c3792d.f7532h = true;
                return;
            }
            while (true) {
                if (jSONReader.f7646d == '}') {
                    jSONReader.mo10106g1();
                } else {
                    jSONReader.mo10133n3();
                    char c11 = jSONReader.f7646d;
                    if (c11 == '\"' || c11 == '\'') {
                        objMo10101e3 = jSONReader.mo10101e3();
                    } else if (c11 == '+' || c11 == '-') {
                        jSONReader.mo10081Y2();
                        objMo10101e3 = jSONReader.m10026A0();
                    } else if (c11 == '[') {
                        objMo10101e3 = jSONReader.mo10087a2();
                    } else if (c11 == ']') {
                        jSONReader.mo10106g1();
                    } else if (c11 == 'f') {
                        objMo10101e3 = Boolean.valueOf(jSONReader.mo10117j2());
                    } else if (c11 == 'n') {
                        jSONReader.mo10069U2();
                        objMo10101e3 = null;
                    } else if (c11 != 't') {
                        if (c11 != '{') {
                            switch (c11) {
                                case '0':
                                case '1':
                                case '2':
                                case '3':
                                case '4':
                                case '5':
                                case '6':
                                case '7':
                                case '8':
                                case '9':
                                    break;
                                default:
                                    throw new JSONException("TODO : " + jSONReader.f7646d);
                            }
                        } else {
                            objMo10101e3 = jSONReader.mo10084Z2();
                        }
                    }
                    if (!(objMo10101e3 instanceof Collection) || z11) {
                        jSONArray2.add(objMo10101e3);
                    } else {
                        jSONArray2.addAll((Collection) objMo10101e3);
                    }
                    if (jSONReader.f7646d == ',') {
                        jSONReader.mo10106g1();
                    }
                }
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj == null) {
                c3792d.f7531g = null;
                c3792d.f7532h = true;
                return;
            }
            if (obj instanceof Map) {
                Map map = (Map) obj;
                JSONArray jSONArray = new JSONArray(map.size());
                for (Object obj2 : map.values()) {
                    if (this.f7516a && (obj2 instanceof Collection)) {
                        jSONArray.addAll((Collection) obj2);
                    } else {
                        jSONArray.add(obj2);
                    }
                }
                if (c3792d.f7528d != null) {
                    c3792d.f7531g = new C3817p0(jSONArray);
                } else {
                    c3792d.f7531g = jSONArray;
                }
                c3792d.f7532h = true;
                return;
            }
            if (obj instanceof List) {
                List list = (List) obj;
                JSONArray jSONArray2 = new JSONArray(list.size());
                AbstractC3813n0 abstractC3813n0 = c3792d.f7528d;
                if (abstractC3813n0 != null || this.f7516a) {
                    if (abstractC3813n0 != null) {
                        c3792d.f7531g = new C3817p0(list);
                    } else {
                        c3792d.f7531g = obj;
                    }
                    c3792d.f7532h = true;
                    return;
                }
                for (Object obj3 : list) {
                    if (obj3 instanceof Map) {
                        jSONArray2.addAll(((Map) obj3).values());
                    } else {
                        jSONArray2.add(obj3);
                    }
                }
                c3792d.f7531g = jSONArray2;
                c3792d.f7532h = true;
                return;
            }
            if (obj instanceof Collection) {
                c3792d.f7531g = obj;
                c3792d.f7532h = true;
                return;
            }
            if (!(obj instanceof C3817p0)) {
                List<AbstractC40927e> listMo9782J = c3792d.f7525a.m9967x().m10365q().m166026g(obj.getClass()).mo9782J();
                int size = listMo9782J.size();
                JSONArray jSONArray3 = new JSONArray(size);
                for (int i11 = 0; i11 < size; i11++) {
                    jSONArray3.add(listMo9782J.get(i11).mo165991a(obj));
                }
                c3792d.f7531g = jSONArray3;
                c3792d.f7532h = true;
                return;
            }
            List list2 = ((C3817p0) obj).f7588a;
            JSONArray jSONArray4 = new JSONArray(list2.size());
            AbstractC3813n0 abstractC3813n02 = c3792d.f7528d;
            if (abstractC3813n02 != null || this.f7516a) {
                if (abstractC3813n02 != null) {
                    c3792d.f7531g = new C3817p0(list2);
                } else {
                    c3792d.f7531g = obj;
                }
                c3792d.f7532h = true;
                return;
            }
            for (Object obj4 : list2) {
                if (obj4 instanceof Map) {
                    jSONArray4.addAll(((Map) obj4).values());
                } else {
                    jSONArray4.add(obj4);
                }
            }
            c3792d.f7531g = jSONArray4;
            c3792d.f7532h = true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: d */
        public boolean mo9973d(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj instanceof Map) {
                ((Map) obj).clear();
                return true;
            }
            if (obj instanceof Collection) {
                ((Collection) obj).clear();
                return true;
            }
            throw new JSONException("UnsupportedOperation " + C3788b.class);
        }

        public C3788b(boolean z11) {
            this.f7516a = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$b0 */
    public static final class C3789b0 extends AbstractC3830w {

        /* renamed from: f */
        public final String f7517f;

        /* renamed from: g */
        public final String f7518g;

        /* renamed from: h */
        public final String[] f7519h;

        /* renamed from: i */
        public final int f7520i;

        /* renamed from: j */
        public final boolean f7521j;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        public boolean mo9970j(Object obj) {
            int length;
            if (!(obj instanceof String)) {
                return false;
            }
            String str = (String) obj;
            if (str.length() < this.f7520i) {
                return this.f7521j;
            }
            String str2 = this.f7517f;
            if (str2 == null) {
                length = 0;
            } else {
                if (!str.startsWith(str2)) {
                    return this.f7521j;
                }
                length = this.f7517f.length();
            }
            String[] strArr = this.f7519h;
            if (strArr != null) {
                for (String str3 : strArr) {
                    int iIndexOf = str.indexOf(str3, length);
                    if (iIndexOf == -1) {
                        return this.f7521j;
                    }
                    length = iIndexOf + str3.length();
                }
            }
            String str4 = this.f7518g;
            return (str4 == null || str.endsWith(str4)) ? !this.f7521j : this.f7521j;
        }

        public C3789b0(String str, long j11, String str2, String str3, String[] strArr, boolean z11) {
            int length;
            super(str, j11);
            this.f7517f = str2;
            this.f7518g = str3;
            this.f7519h = strArr;
            this.f7521j = z11;
            if (str2 != null) {
                length = str2.length();
            } else {
                length = 0;
            }
            length = str3 != null ? length + str3.length() : length;
            if (strArr != null) {
                for (String str4 : strArr) {
                    length += str4.length();
                }
            }
            this.f7520i = length;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$c */
    public static final class C3790c implements BiFunction {

        /* renamed from: a */
        public final Function f7522a;

        @Override // java.util.function.BiFunction
        public Object apply(Object obj, Object obj2) {
            return this.f7522a.apply(obj2);
        }

        public C3790c(Function function) {
            this.f7522a = function;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$c0 */
    public static final class C3791c0 extends AbstractC3830w {

        /* renamed from: f */
        public final Operator f7523f;

        /* renamed from: g */
        public final JSONObject f7524g;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        public boolean mo9970j(Object obj) {
            if (C3786a.f7511a[this.f7523f.ordinal()] == 3) {
                return this.f7524g.equals(obj);
            }
            throw new JSONException("not support operator : " + this.f7523f);
        }

        public C3791c0(String str, long j11, String[] strArr, long[] jArr, Function function, Operator operator, JSONObject jSONObject) {
            super(str, j11, strArr, jArr, function);
            this.f7523f = operator;
            this.f7524g = jSONObject;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$e */
    public static final class C3794e extends AbstractC3813n0 {

        /* renamed from: c */
        public static final long f7535c = C4279x.m11246a("*");

        /* renamed from: a */
        public final String f7536a;

        /* renamed from: b */
        public final long f7537b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.alibaba.fastjson2.JSONPath$e$a */
        public class a {

            /* renamed from: a */
            public final C3792d f7538a;

            /* renamed from: b */
            public final BiFunction f7539b;

            public a(C3792d c3792d, BiFunction biFunction) {
                this.f7538a = c3792d;
                this.f7539b = biFunction;
            }

            /* renamed from: a */
            public void m9977a(Object obj) {
                if (obj instanceof Map) {
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        Object value = entry.getValue();
                        if (C3794e.this.f7536a.equals(entry.getKey())) {
                            entry.setValue(this.f7539b.apply(obj, value));
                            this.f7538a.f7532h = true;
                        } else if (value != null) {
                            m9977a(value);
                        }
                    }
                    return;
                }
                if (obj instanceof Collection) {
                    Iterator it = ((List) obj).iterator();
                    while (it.hasNext()) {
                        m9977a(it.next());
                    }
                    return;
                }
                Class<?> cls = obj.getClass();
                InterfaceC4144u3 interfaceC4144u3M10675p = C3885l.m10613q().m10675p(cls);
                InterfaceC41010o2 interfaceC41010o2M166026g = C3885l.m10615s().m166026g(cls);
                if (interfaceC4144u3M10675p instanceof AbstractC3955d5) {
                    AbstractC4030k abstractC4030kMo9762k = interfaceC4144u3M10675p.mo9762k(C3794e.this.f7537b);
                    AbstractC40927e abstractC40927eMo9784N = interfaceC41010o2M166026g.mo9784N(C3794e.this.f7537b);
                    if (abstractC40927eMo9784N != null && abstractC4030kMo9762k != null) {
                        abstractC4030kMo9762k.mo10691i(obj, this.f7539b.apply(obj, abstractC40927eMo9784N.mo165991a(obj)));
                        this.f7538a.f7532h = true;
                        return;
                    }
                }
                Iterator<AbstractC40927e> it2 = interfaceC41010o2M166026g.mo9782J().iterator();
                while (it2.hasNext()) {
                    m9977a(it2.next().mo165991a(obj));
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.alibaba.fastjson2.JSONPath$e$b */
        public class b {

            /* renamed from: a */
            public final C3792d f7541a;

            /* renamed from: b */
            public final Object f7542b;

            public b(C3792d c3792d, Object obj) {
                this.f7541a = c3792d;
                this.f7542b = obj;
            }

            /* renamed from: a */
            public void m9978a(Object obj) {
                AbstractC4030k abstractC4030kMo9762k;
                if (obj instanceof Map) {
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        if (C3794e.this.f7536a.equals(entry.getKey())) {
                            entry.setValue(this.f7542b);
                            this.f7541a.f7532h = true;
                        } else {
                            Object value = entry.getValue();
                            if (value != null) {
                                m9978a(value);
                            }
                        }
                    }
                    return;
                }
                if (obj instanceof Collection) {
                    Iterator it = ((List) obj).iterator();
                    while (it.hasNext()) {
                        m9978a(it.next());
                    }
                    return;
                }
                Class<?> cls = obj.getClass();
                InterfaceC4144u3 interfaceC4144u3M10675p = C3885l.m10613q().m10675p(cls);
                if ((interfaceC4144u3M10675p instanceof AbstractC3955d5) && (abstractC4030kMo9762k = interfaceC4144u3M10675p.mo9762k(C3794e.this.f7537b)) != null) {
                    abstractC4030kMo9762k.mo10691i(obj, this.f7542b);
                    this.f7541a.f7532h = true;
                } else {
                    Iterator<AbstractC40927e> it2 = C3885l.m10615s().m166026g(cls).mo9782J().iterator();
                    while (it2.hasNext()) {
                        m9978a(it2.next().mo165991a(obj));
                    }
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.alibaba.fastjson2.JSONPath$e$c */
        public class c implements BiConsumer, Consumer {

            /* renamed from: a */
            public final C3792d f7544a;

            /* renamed from: b */
            public final List f7545b;

            @Override // java.util.function.BiConsumer
            public void accept(Object obj, Object obj2) {
                if (C3794e.this.f7536a.equals(obj)) {
                    this.f7545b.add(obj2);
                    return;
                }
                if (obj2 instanceof Map) {
                    ((Map) obj2).forEach(this);
                } else if (obj2 instanceof List) {
                    ((List) obj2).forEach(this);
                } else if (C3794e.this.f7537b == C3794e.f7535c) {
                    this.f7545b.add(obj2);
                }
            }

            public c(C3792d c3792d, List list) {
                this.f7544a = c3792d;
                this.f7545b = list;
            }

            @Override // java.util.function.Consumer
            public void accept(Object obj) {
                if (obj == null) {
                    return;
                }
                if (obj instanceof Map) {
                    ((Map) obj).forEach(this);
                    return;
                }
                if (obj instanceof List) {
                    ((List) obj).forEach(this);
                    return;
                }
                InterfaceC41010o2 interfaceC41010o2M10361m = this.f7544a.f7525a.m9967x().m10361m(obj.getClass());
                if (!(interfaceC41010o2M10361m instanceof C41018p2)) {
                    if (C3794e.this.f7537b == C3794e.f7535c) {
                        this.f7545b.add(obj);
                        return;
                    }
                    return;
                }
                AbstractC40927e abstractC40927eMo9784N = interfaceC41010o2M10361m.mo9784N(C3794e.this.f7537b);
                if (abstractC40927eMo9784N != null) {
                    Object objMo165991a = abstractC40927eMo9784N.mo165991a(obj);
                    if (objMo165991a != null) {
                        this.f7545b.add(objMo165991a);
                        return;
                    }
                    return;
                }
                for (int i11 = 0; i11 < interfaceC41010o2M10361m.mo9782J().size(); i11++) {
                    accept(interfaceC41010o2M10361m.mo9782J().get(i11).mo165991a(obj));
                }
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: d */
        public boolean mo9973d(C3792d c3792d) {
            mo9974e(c3792d, null);
            c3792d.f7532h = true;
            return true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            JSONArray jSONArray = new JSONArray();
            m9976i(jSONReader, c3792d, jSONArray);
            c3792d.f7531g = jSONArray;
            c3792d.f7532h = true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            JSONArray jSONArray = new JSONArray();
            c cVar = new c(c3792d, jSONArray);
            if (obj instanceof Map) {
                ((Map) obj).forEach(cVar);
            } else if (obj instanceof Collection) {
                ((Collection) obj).forEach(cVar);
            } else if (obj != null && (c3792d.f7525a.m9967x().m10361m(obj.getClass()) instanceof C41018p2)) {
                cVar.accept(obj);
            }
            if (jSONArray.size() == 1 && (jSONArray.get(0) instanceof Collection)) {
                c3792d.f7531g = jSONArray.get(0);
            } else {
                c3792d.f7531g = jSONArray;
            }
            c3792d.f7532h = true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: e */
        public void mo9974e(C3792d c3792d, Object obj) {
            C3792d c3792d2 = c3792d.f7526b;
            new b(c3792d, obj).m9978a(c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g);
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: f */
        public void mo9975f(C3792d c3792d, BiFunction biFunction) {
            C3792d c3792d2 = c3792d.f7526b;
            new a(c3792d, biFunction).m9977a(c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g);
        }

        public String toString() {
            return ".." + this.f7536a;
        }

        public C3794e(String str, long j11) {
            this.f7536a = str;
            this.f7537b = j11;
        }

        /* JADX WARN: Removed duplicated region for block: B:133:0x010a A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:134:0x012c A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:140:0x00fe A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:146:0x0087 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x011f  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0125  */
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m9976i(JSONReader jSONReader, C3792d c3792d, List<Object> list) {
            boolean z11;
            Object objMo10101e3;
            if (jSONReader.mo10062S0()) {
                if (jSONReader.mo10116j1(InterfaceC3877j.a.f7839k)) {
                    while (!jSONReader.mo10116j1((byte) -91)) {
                        long jMo10136o2 = jSONReader.mo10136o2();
                        if (jMo10136o2 != 0) {
                            if (jMo10136o2 == this.f7537b) {
                                if (jSONReader.mo10049L0()) {
                                    list.addAll(jSONReader.mo10087a2());
                                } else {
                                    list.add(jSONReader.mo10083Z1());
                                }
                            } else if (!jSONReader.mo10076X0() && !jSONReader.mo10049L0()) {
                                jSONReader.mo10137o3();
                            } else {
                                m9976i(jSONReader, c3792d, list);
                            }
                        }
                    }
                    return;
                }
                if (jSONReader.mo10049L0()) {
                    int iMo10141p3 = jSONReader.mo10141p3();
                    for (int i11 = 0; i11 < iMo10141p3; i11++) {
                        if (!jSONReader.mo10076X0() && !jSONReader.mo10049L0()) {
                            jSONReader.mo10137o3();
                        } else {
                            m9976i(jSONReader, c3792d, list);
                        }
                    }
                    return;
                }
                jSONReader.mo10137o3();
                return;
            }
            char c11 = jSONReader.f7646d;
            if (c11 == '{') {
                jSONReader.mo10106g1();
                while (jSONReader.f7646d != '}') {
                    if (jSONReader.mo10136o2() == this.f7537b) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    char c12 = jSONReader.f7646d;
                    if (!z11 && c12 != '{' && c12 != '[') {
                        jSONReader.mo10137o3();
                    } else if (c12 != '\"' && c12 != '\'') {
                        if (c12 != '+' && c12 != '-') {
                            if (c12 != '[') {
                                if (c12 != 'f') {
                                    if (c12 != 'n') {
                                        if (c12 != 't') {
                                            if (c12 != '{') {
                                                switch (c12) {
                                                    case '0':
                                                    case '1':
                                                    case '2':
                                                    case '3':
                                                    case '4':
                                                    case '5':
                                                    case '6':
                                                    case '7':
                                                    case '8':
                                                    case '9':
                                                        break;
                                                    default:
                                                        throw new JSONException("TODO : " + jSONReader.f7646d);
                                                }
                                                if (!(objMo10101e3 instanceof Collection)) {
                                                }
                                                if (jSONReader.f7646d != ',') {
                                                }
                                            }
                                            if (!z11) {
                                            }
                                        }
                                    } else {
                                        jSONReader.mo10069U2();
                                        objMo10101e3 = null;
                                        if (!(objMo10101e3 instanceof Collection)) {
                                        }
                                        if (jSONReader.f7646d != ',') {
                                        }
                                    }
                                }
                                objMo10101e3 = Boolean.valueOf(jSONReader.mo10117j2());
                                if (!(objMo10101e3 instanceof Collection)) {
                                }
                                if (jSONReader.f7646d != ',') {
                                }
                            } else if (!z11) {
                                if (c12 == '[') {
                                    objMo10101e3 = jSONReader.mo10087a2();
                                } else {
                                    objMo10101e3 = jSONReader.mo10084Z2();
                                }
                                if (!(objMo10101e3 instanceof Collection)) {
                                }
                                if (jSONReader.f7646d != ',') {
                                }
                            } else {
                                m9976i(jSONReader, c3792d, list);
                            }
                        }
                        jSONReader.mo10081Y2();
                        objMo10101e3 = jSONReader.m10026A0();
                        if (!(objMo10101e3 instanceof Collection)) {
                        }
                        if (jSONReader.f7646d != ',') {
                        }
                    } else {
                        objMo10101e3 = jSONReader.mo10101e3();
                        if (!(objMo10101e3 instanceof Collection)) {
                            list.addAll((Collection) objMo10101e3);
                        } else {
                            list.add(objMo10101e3);
                        }
                        if (jSONReader.f7646d != ',') {
                            jSONReader.mo10106g1();
                        }
                    }
                }
                jSONReader.mo10106g1();
                if (jSONReader.f7646d == ',') {
                    jSONReader.mo10106g1();
                    return;
                }
                return;
            }
            if (c11 == '[') {
                jSONReader.mo10106g1();
                while (true) {
                    char c13 = jSONReader.f7646d;
                    if (c13 == ']') {
                        jSONReader.mo10106g1();
                        break;
                    }
                    if (c13 != '{' && c13 != '[') {
                        jSONReader.mo10137o3();
                    } else {
                        m9976i(jSONReader, c3792d, list);
                    }
                    if (jSONReader.f7646d == ',') {
                        jSONReader.mo10106g1();
                        break;
                    }
                }
                if (jSONReader.f7646d == ',') {
                    jSONReader.mo10106g1();
                    return;
                }
                return;
            }
            jSONReader.mo10137o3();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$e0 */
    public static class C3795e0 extends AbstractC3813n0 {

        /* renamed from: c */
        public static final long f7547c = C4279x.m11246a("name");

        /* renamed from: d */
        public static final long f7548d = C4279x.m11246a("ordinal");

        /* renamed from: a */
        public final String f7549a;

        /* renamed from: b */
        public final long f7550b;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: d */
        public boolean mo9973d(C3792d c3792d) {
            mo9974e(c3792d, null);
            c3792d.f7532h = true;
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
        
            if ((r3 instanceof com.alibaba.fastjson2.JSONPath.C3818q) == false) goto L12;
         */
        /* JADX WARN: Removed duplicated region for block: B:110:0x016f  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x0211  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x014c  */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            C3792d c3792d2;
            Object objMo10101e3;
            Object objMo10101e32;
            C3792d c3792d3;
            C3792d c3792d4 = c3792d.f7526b;
            if (c3792d4 != null) {
                if (!c3792d4.f7532h) {
                    AbstractC3813n0 abstractC3813n0 = c3792d4.f7527c;
                    if (!(abstractC3813n0 instanceof AbstractC3800h)) {
                    }
                }
                mo9972c(c3792d);
                return;
            }
            if (jSONReader.mo10062S0()) {
                if (jSONReader.mo10146r1()) {
                    while (!jSONReader.mo10143q1()) {
                        long jMo10136o2 = jSONReader.mo10136o2();
                        if (jMo10136o2 != 0) {
                            if (jMo10136o2 == this.f7550b) {
                                if ((jSONReader.mo10049L0() || jSONReader.mo10076X0()) && c3792d.f7528d != null) {
                                    return;
                                }
                                c3792d.f7531g = jSONReader.mo10083Z1();
                                c3792d.f7532h = true;
                                return;
                            }
                            jSONReader.mo10137o3();
                        }
                    }
                    return;
                }
                if (!jSONReader.mo10049L0() || (c3792d3 = c3792d.f7526b) == null || !(c3792d3.f7527c instanceof C3788b)) {
                    throw new JSONException("TODO");
                }
                JSONArray jSONArray = new JSONArray();
                int iMo10141p3 = jSONReader.mo10141p3();
                for (int i11 = 0; i11 < iMo10141p3; i11++) {
                    if (jSONReader.mo10116j1(InterfaceC3877j.a.f7839k)) {
                        while (!jSONReader.mo10116j1((byte) -91)) {
                            if (jSONReader.mo10136o2() != this.f7550b) {
                                jSONReader.mo10137o3();
                            } else if ((jSONReader.mo10049L0() || jSONReader.mo10076X0()) && c3792d.f7528d != null) {
                                break;
                            } else {
                                jSONArray.add(jSONReader.mo10083Z1());
                            }
                        }
                    } else {
                        jSONReader.mo10137o3();
                    }
                }
                c3792d.f7531g = jSONArray;
                c3792d.f7532h = true;
                return;
            }
            char c11 = '}';
            char c12 = '{';
            if (jSONReader.mo10146r1()) {
                if (jSONReader.f7646d == '}') {
                    jSONReader.mo10106g1();
                }
                while (!jSONReader.mo10143q1()) {
                    if (jSONReader.mo10136o2() == this.f7550b) {
                        char c13 = jSONReader.f7646d;
                        if (c13 == '\"' || c13 == '\'') {
                            objMo10101e32 = jSONReader.mo10101e3();
                        } else if (c13 == '+' || c13 == '-') {
                            jSONReader.mo10081Y2();
                            objMo10101e32 = jSONReader.m10026A0();
                        } else if (c13 == '[') {
                            AbstractC3813n0 abstractC3813n02 = c3792d.f7528d;
                            if (abstractC3813n02 != null && !(abstractC3813n02 instanceof InterfaceC3798g) && !(abstractC3813n02 instanceof C3795e0) && !(abstractC3813n02 instanceof C3788b)) {
                                return;
                            }
                            objMo10101e32 = jSONReader.mo10087a2();
                            c3792d.f7532h = true;
                        } else if (c13 == 'f') {
                            objMo10101e32 = Boolean.valueOf(jSONReader.mo10117j2());
                        } else if (c13 == 'n') {
                            jSONReader.mo10069U2();
                            objMo10101e32 = null;
                        } else if (c13 != 't') {
                            if (c13 != '{') {
                                switch (c13) {
                                    case '0':
                                    case '1':
                                    case '2':
                                    case '3':
                                    case '4':
                                    case '5':
                                    case '6':
                                    case '7':
                                    case '8':
                                    case '9':
                                        break;
                                    default:
                                        throw new JSONException("TODO : " + jSONReader.f7646d);
                                }
                            } else {
                                AbstractC3813n0 abstractC3813n03 = c3792d.f7528d;
                                if (abstractC3813n03 != null && !(abstractC3813n03 instanceof InterfaceC3798g) && !(abstractC3813n03 instanceof C3788b)) {
                                    return;
                                }
                                objMo10101e32 = jSONReader.mo10084Z2();
                                c3792d.f7532h = true;
                            }
                        }
                        c3792d.f7531g = objMo10101e32;
                        return;
                    }
                    jSONReader.mo10137o3();
                    if (jSONReader.f7646d == ',') {
                        jSONReader.mo10106g1();
                    }
                }
                jSONReader.mo10106g1();
                return;
            }
            if (jSONReader.f7646d == '[' && (c3792d2 = c3792d.f7526b) != null && (c3792d2.f7527c instanceof C3788b)) {
                jSONReader.mo10106g1();
                JSONArray jSONArray2 = new JSONArray();
                while (true) {
                    char c14 = jSONReader.f7646d;
                    if (c14 != 26) {
                        if (c14 == ']') {
                            jSONReader.mo10106g1();
                        } else {
                            if (c14 == c12) {
                                jSONReader.mo10106g1();
                                while (true) {
                                    if (jSONReader.f7646d == c11) {
                                        jSONReader.mo10106g1();
                                    } else {
                                        if (jSONReader.mo10136o2() == this.f7550b) {
                                            char c15 = jSONReader.f7646d;
                                            if (c15 == '\"' || c15 == '\'') {
                                                objMo10101e3 = jSONReader.mo10101e3();
                                            } else {
                                                if (c15 != '+') {
                                                    if (c15 != '[') {
                                                        if (c15 == 'f') {
                                                            objMo10101e3 = Boolean.valueOf(jSONReader.mo10117j2());
                                                        } else if (c15 == 'n') {
                                                            jSONReader.mo10069U2();
                                                            objMo10101e3 = null;
                                                        } else if (c15 != 't') {
                                                            if (c15 != '{') {
                                                                if (c15 != '-' && c15 != '.') {
                                                                    switch (c15) {
                                                                        case '0':
                                                                        case '1':
                                                                        case '2':
                                                                        case '3':
                                                                        case '4':
                                                                        case '5':
                                                                        case '6':
                                                                        case '7':
                                                                        case '8':
                                                                        case '9':
                                                                            break;
                                                                        default:
                                                                            throw new JSONException("TODO : " + jSONReader.f7646d);
                                                                    }
                                                                }
                                                            } else if (c3792d.f7528d == null) {
                                                                objMo10101e3 = jSONReader.mo10084Z2();
                                                            }
                                                        }
                                                    } else if (c3792d.f7528d == null) {
                                                        objMo10101e3 = jSONReader.mo10087a2();
                                                    }
                                                }
                                                jSONReader.mo10081Y2();
                                                objMo10101e3 = jSONReader.m10026A0();
                                            }
                                            jSONArray2.add(objMo10101e3);
                                        } else {
                                            jSONReader.mo10137o3();
                                            if (jSONReader.f7646d == ',') {
                                                jSONReader.mo10106g1();
                                            }
                                        }
                                        c11 = '}';
                                    }
                                }
                            } else {
                                jSONReader.mo10137o3();
                            }
                            if (jSONReader.f7646d == ',') {
                                jSONReader.mo10106g1();
                            }
                            c11 = '}';
                            c12 = '{';
                        }
                    }
                }
                c3792d.f7531g = jSONArray2;
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: b */
        public boolean mo9979b(C3792d c3792d) {
            AbstractC40927e abstractC40927eMo9784N;
            AbstractC40927e abstractC40927eMo9784N2;
            AbstractC40927e abstractC40927eMo9784N3;
            AbstractC40927e abstractC40927eMo9784N4;
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj == null) {
                return false;
            }
            if (obj instanceof Map) {
                return ((Map) obj).containsKey(this.f7549a);
            }
            if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    if (obj2 != null) {
                        if ((obj2 instanceof Map) && ((Map) obj2).get(this.f7549a) != null) {
                            return true;
                        }
                        InterfaceC41010o2 interfaceC41010o2M10361m = c3792d.f7525a.m9967x().m10361m(obj2.getClass());
                        if ((interfaceC41010o2M10361m instanceof C41018p2) && (abstractC40927eMo9784N4 = interfaceC41010o2M10361m.mo9784N(this.f7550b)) != null && abstractC40927eMo9784N4.mo165991a(obj2) != null) {
                            return true;
                        }
                    }
                }
                return false;
            }
            if (obj instanceof C3817p0) {
                for (Object obj3 : ((C3817p0) obj).f7588a) {
                    if (obj3 != null) {
                        if ((obj3 instanceof Map) && ((Map) obj3).get(this.f7549a) != null) {
                            return true;
                        }
                        InterfaceC41010o2 interfaceC41010o2M10361m2 = c3792d.f7525a.m9967x().m10361m(obj3.getClass());
                        if ((interfaceC41010o2M10361m2 instanceof C41018p2) && (abstractC40927eMo9784N3 = interfaceC41010o2M10361m2.mo9784N(this.f7550b)) != null && abstractC40927eMo9784N3.mo165991a(obj3) != null) {
                            return true;
                        }
                    }
                }
                return false;
            }
            if (obj instanceof Object[]) {
                for (Object obj4 : (Object[]) obj) {
                    if (obj4 != null) {
                        if ((obj4 instanceof Map) && ((Map) obj4).get(this.f7549a) != null) {
                            return true;
                        }
                        InterfaceC41010o2 interfaceC41010o2M10361m3 = c3792d.f7525a.m9967x().m10361m(obj4.getClass());
                        if ((interfaceC41010o2M10361m3 instanceof C41018p2) && (abstractC40927eMo9784N2 = interfaceC41010o2M10361m3.mo9784N(this.f7550b)) != null && abstractC40927eMo9784N2.mo165991a(obj4) != null) {
                            return true;
                        }
                    }
                }
            }
            InterfaceC41010o2 interfaceC41010o2M10361m4 = c3792d.f7525a.m9967x().m10361m(obj.getClass());
            return (!(interfaceC41010o2M10361m4 instanceof C41018p2) || (abstractC40927eMo9784N = interfaceC41010o2M10361m4.mo9784N(this.f7550b)) == null || abstractC40927eMo9784N.mo165991a(obj) == null) ? false : true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v7, types: [java.util.Collection] */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            Object obj;
            C3792d c3792d2 = c3792d.f7526b;
            Object obj2 = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj2 == null) {
                return;
            }
            JSONArray jSONArray = null;
            Long lValueOf = null;
            if (obj2 instanceof Map) {
                Map map = (Map) obj2;
                Object value = map.get(this.f7549a);
                if (value == null) {
                    boolean zM11265k = C4281z.m11265k(this.f7549a);
                    Iterator it = map.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        if ((key instanceof Enum) && ((Enum) key).name().equals(this.f7549a)) {
                            value = entry.getValue();
                            break;
                        } else if (key instanceof Long) {
                            if (lValueOf == null && zM11265k) {
                                lValueOf = Long.valueOf(Long.parseLong(this.f7549a));
                            }
                            if (key.equals(lValueOf)) {
                                value = entry.getValue();
                                break;
                            }
                        }
                    }
                }
                c3792d.f7531g = value;
                return;
            }
            if (obj2 instanceof Collection) {
                Collection collection = (Collection) obj2;
                int size = collection.size();
                for (Object obj3 : collection) {
                    if ((obj3 instanceof Map) && (obj = ((Map) obj3).get(this.f7549a)) != null) {
                        if (!(obj instanceof Collection)) {
                            if (jSONArray == null) {
                                jSONArray = new JSONArray(size);
                            }
                            jSONArray.add(obj);
                        } else if (size == 1) {
                            jSONArray = (Collection) obj;
                        } else {
                            if (jSONArray == null) {
                                jSONArray = new JSONArray(size);
                            }
                            jSONArray.addAll((Collection) obj);
                        }
                    }
                }
                c3792d.f7531g = jSONArray;
                return;
            }
            int i11 = 0;
            if (obj2 instanceof C3817p0) {
                List list = ((C3817p0) obj2).f7588a;
                JSONArray jSONArray2 = new JSONArray(list.size());
                while (i11 < list.size()) {
                    c3792d.f7531g = list.get(i11);
                    C3792d c3792d3 = c3792d;
                    C3792d c3792d4 = new C3792d(c3792d.f7525a, c3792d3, c3792d.f7527c, c3792d.f7528d, c3792d.f7529e);
                    mo9972c(c3792d4);
                    Object obj4 = c3792d4.f7531g;
                    if (obj4 != null) {
                        if (obj4 instanceof Collection) {
                            jSONArray2.addAll((Collection) obj4);
                        } else {
                            jSONArray2.add(obj4);
                        }
                    }
                    i11++;
                    c3792d = c3792d3;
                }
                C3792d c3792d5 = c3792d;
                if (c3792d5.f7528d != null) {
                    c3792d5.f7531g = new C3817p0(jSONArray2);
                } else {
                    c3792d5.f7531g = jSONArray2;
                }
                c3792d5.f7532h = true;
                return;
            }
            InterfaceC41010o2 interfaceC41010o2M10361m = c3792d.f7525a.m9967x().m10361m(obj2.getClass());
            if (interfaceC41010o2M10361m instanceof C41018p2) {
                AbstractC40927e abstractC40927eMo9784N = interfaceC41010o2M10361m.mo9784N(this.f7550b);
                if (abstractC40927eMo9784N != null) {
                    c3792d.f7531g = abstractC40927eMo9784N.mo165991a(obj2);
                    return;
                }
                return;
            }
            long j11 = this.f7550b;
            if (j11 == f7547c && (obj2 instanceof Enum)) {
                c3792d.f7531g = ((Enum) obj2).name();
                return;
            }
            if (j11 == f7548d && (obj2 instanceof Enum)) {
                c3792d.f7531g = Integer.valueOf(((Enum) obj2).ordinal());
                return;
            }
            if (!(obj2 instanceof String)) {
                if ((obj2 instanceof Number) || (obj2 instanceof Boolean)) {
                    c3792d.f7531g = null;
                    return;
                }
                throw new JSONException("not support : " + obj2.getClass());
            }
            String str = (String) obj2;
            if (str.isEmpty() || str.charAt(0) != '{') {
                c3792d.f7531g = null;
                return;
            }
            c3792d.f7531g = JSONPath.m9923B("$." + this.f7549a).mo9958l(JSONReader.m9991A1(str));
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: e */
        public void mo9974e(C3792d c3792d, Object obj) {
            Class<?> cls;
            Class<?> cls2;
            Function functionM10678s;
            C3792d c3792d2 = c3792d.f7526b;
            Object obj2 = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (!(obj2 instanceof Map)) {
                ObjectReaderProvider objectReaderProviderM10191q = c3792d.f7525a.m9966w().m10191q();
                AbstractC4030k abstractC4030kMo9762k = objectReaderProviderM10191q.m10675p(obj2.getClass()).mo9762k(this.f7550b);
                if (abstractC4030kMo9762k == null) {
                    return;
                }
                if (obj != null && (cls = obj.getClass()) != (cls2 = abstractC4030kMo9762k.f8271c) && (functionM10678s = objectReaderProviderM10191q.m10678s(cls, cls2)) != null) {
                    obj = functionM10678s.apply(obj);
                }
                abstractC4030kMo9762k.mo10691i(obj2, obj);
                return;
            }
            Map map = (Map) obj2;
            Object objPut = map.put(this.f7549a, obj);
            if (objPut == null || (c3792d.f7529e & JSONReader.Feature.DuplicateKeyValueAsArray.mask) == 0) {
                return;
            }
            if (!(objPut instanceof Collection)) {
                map.put(this.f7549a, JSONArray.m9907of(objPut, obj));
            } else {
                ((Collection) objPut).add(obj);
                map.put(this.f7549a, obj);
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: f */
        public void mo9975f(C3792d c3792d, BiFunction biFunction) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj instanceof Map) {
                Map map = (Map) obj;
                Object obj2 = map.get(this.f7549a);
                if (obj2 != null) {
                    map.put(this.f7549a, biFunction.apply(map, obj2));
                    return;
                }
                return;
            }
            InterfaceC4144u3 interfaceC4144u3M10675p = c3792d.f7525a.m9966w().m10191q().m10675p(obj.getClass());
            InterfaceC41010o2 interfaceC41010o2M166026g = c3792d.f7525a.m9967x().m10365q().m166026g(obj.getClass());
            AbstractC4030k abstractC4030kMo9762k = interfaceC4144u3M10675p.mo9762k(this.f7550b);
            AbstractC40927e abstractC40927eMo9784N = interfaceC41010o2M166026g.mo9784N(this.f7550b);
            if (abstractC4030kMo9762k == null || abstractC40927eMo9784N == null) {
                return;
            }
            abstractC4030kMo9762k.mo10691i(obj, biFunction.apply(obj, abstractC40927eMo9784N.mo165991a(obj)));
        }

        public String toString() {
            return this.f7549a;
        }

        public C3795e0(String str, long j11) {
            this.f7549a = str;
            this.f7550b = j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$f */
    public static final class C3796f extends AbstractC3813n0 implements InterfaceC3798g {

        /* renamed from: a */
        public static final C3796f f7551a = new C3796f();

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (!(obj instanceof Map)) {
                throw new JSONException("TODO");
            }
            Map map = (Map) obj;
            JSONArray jSONArray = new JSONArray(map.size());
            for (Map.Entry entry : map.entrySet()) {
                jSONArray.add(JSONObject.m9914of("key", entry.getKey(), "value", entry.getValue()));
            }
            c3792d.f7531g = jSONArray;
            c3792d.f7532h = true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            if (jSONReader.mo10076X0()) {
                jSONReader.mo10106g1();
                JSONArray jSONArray = new JSONArray();
                while (!jSONReader.mo10143q1()) {
                    jSONArray.add(JSONObject.m9914of("key", (Object) jSONReader.mo10132n2(), "value", jSONReader.mo10083Z1()));
                }
                c3792d.f7531g = jSONArray;
                return;
            }
            throw new JSONException("TODO");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$f0 */
    public static final class C3797f0 extends AbstractC3830w {

        /* renamed from: f */
        public final String[] f7552f;

        /* renamed from: g */
        public final boolean f7553g;

        public C3797f0(String str, long j11, String[] strArr, long[] jArr, String[] strArr2, boolean z11) {
            super(str, j11, strArr, jArr, null);
            this.f7552f = strArr2;
            this.f7553g = z11;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        public boolean mo9970j(Object obj) {
            if (obj instanceof Collection) {
                Collection collection = (Collection) obj;
                for (String str : this.f7552f) {
                    if (collection.contains(str)) {
                    }
                }
                return !this.f7553g;
            }
            return this.f7553g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$g */
    public interface InterfaceC3798g {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$g0 */
    public static final class C3799g0 extends AbstractC3830w {

        /* renamed from: f */
        public final String[] f7554f;

        /* renamed from: g */
        public final boolean f7555g;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        public boolean mo9970j(Object obj) {
            boolean z11;
            for (String str : this.f7554f) {
                if (str == obj) {
                    z11 = this.f7555g;
                } else if (str != null && str.equals(obj)) {
                    z11 = this.f7555g;
                }
                return !z11;
            }
            return this.f7555g;
        }

        public C3799g0(String str, long j11, String[] strArr, boolean z11) {
            super(str, j11);
            this.f7554f = strArr;
            this.f7555g = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$h */
    public static abstract class AbstractC3800h extends AbstractC3813n0 implements InterfaceC3798g {
        /* renamed from: i */
        public abstract boolean mo9980i(C3792d c3792d, Object obj);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$h0 */
    public static final class C3801h0 extends AbstractC3830w {

        /* renamed from: f */
        public final Operator f7556f;

        /* renamed from: g */
        public final String f7557g;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        public boolean mo9970j(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            int iCompareTo = ((String) obj).compareTo(this.f7557g);
            switch (C3786a.f7511a[this.f7556f.ordinal()]) {
                case 1:
                    return iCompareTo < 0;
                case 2:
                    return iCompareTo <= 0;
                case 3:
                    return iCompareTo == 0;
                case 4:
                    return iCompareTo != 0;
                case 5:
                    return iCompareTo > 0;
                case 6:
                    return iCompareTo >= 0;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public C3801h0(String str, long j11, String[] strArr, long[] jArr, Function function, Operator operator, String str2) {
            super(str, j11, strArr, jArr, function);
            this.f7556f = operator;
            this.f7557g = str2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$i */
    public static final class C3802i extends AbstractC3813n0 implements InterfaceC3798g {

        /* renamed from: a */
        public final Function f7558a;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            if (c3792d.f7526b == null) {
                c3792d.f7530f = jSONReader.mo10083Z1();
                c3792d.f7532h = true;
            }
            mo9972c(c3792d);
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            c3792d.f7531g = this.f7558a.apply(c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g);
        }

        public C3802i(Function function) {
            this.f7558a = function;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$i0 */
    public static final class C3803i0 extends JSONPath {

        /* renamed from: m */
        public static final C3803i0 f7559m = new C3803i0("#-1");

        public C3803i0(String str) {
            super(str, new Feature[0]);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: y */
        public boolean mo9968y() {
            return true;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: I */
        public boolean mo9946I(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: L */
        public void mo9947L(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: M */
        public void mo9948M(Object obj, Object obj2, JSONReader.Feature... featureArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: P */
        public void mo9949P(Object obj, BiFunction biFunction) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: R */
        public void mo9951R(Object obj, int i11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: S */
        public void mo9952S(Object obj, long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: f */
        public boolean mo9956f(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: h */
        public Object mo9957h(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: l */
        public Object mo9958l(JSONReader jSONReader) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: t */
        public String mo9964t(JSONReader jSONReader) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: z */
        public boolean mo9969z() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$j */
    public static final class C3804j extends AbstractC3813n0 implements InterfaceC3798g {

        /* renamed from: a */
        public final boolean f7560a;

        /* renamed from: b */
        public final List<AbstractC3800h> f7561b;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            if (c3792d.f7526b == null) {
                c3792d.f7530f = jSONReader.mo10083Z1();
            }
            mo9972c(c3792d);
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            boolean z11 = false;
            if (!(obj instanceof List)) {
                boolean z12 = this.f7560a;
                Iterator<AbstractC3800h> it = this.f7561b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z11 = z12;
                        break;
                    }
                    boolean zMo9980i = it.next().mo9980i(c3792d, obj);
                    if (!this.f7560a) {
                        if (zMo9980i) {
                            z11 = true;
                            break;
                        }
                    } else {
                        if (!zMo9980i) {
                            break;
                        }
                    }
                }
                if (z11) {
                    c3792d.f7531g = obj;
                }
                c3792d.f7532h = true;
                return;
            }
            List list = (List) obj;
            JSONArray jSONArray = new JSONArray(list.size());
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj2 = list.get(i11);
                boolean z13 = this.f7560a;
                Iterator<AbstractC3800h> it2 = this.f7561b.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    boolean zMo9980i2 = it2.next().mo9980i(c3792d, obj2);
                    if (!this.f7560a) {
                        if (zMo9980i2) {
                            z13 = true;
                            break;
                        }
                    } else {
                        if (!zMo9980i2) {
                            z13 = false;
                            break;
                        }
                    }
                }
                if (z13) {
                    jSONArray.add(obj2);
                }
            }
            c3792d.f7531g = jSONArray;
            c3792d.f7532h = true;
        }

        public C3804j(List<AbstractC3800h> list, boolean z11) {
            this.f7560a = z11;
            this.f7561b = list;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$j0 */
    public static final class C3805j0 extends AbstractC3813n0 {

        /* renamed from: b */
        public static final C3805j0 f7562b = new C3805j0();

        /* renamed from: a */
        public Random f7563a;

        /* JADX WARN: Code restructure failed: missing block: B:59:0x00dc, code lost:
        
            if (r5.f7563a != null) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00de, code lost:
        
            r5.f7563a = new java.util.Random();
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00e5, code lost:
        
            r7.f7531g = r0.get(java.lang.Math.abs(r5.f7563a.nextInt()) % r0.size());
            r7.f7532h = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00fc, code lost:
        
            return;
         */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00bc  */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            Object objMo10101e3;
            C3792d c3792d2 = c3792d.f7526b;
            if (c3792d2 != null && (c3792d2.f7532h || ((c3792d2.f7527c instanceof C3794e) && c3792d.f7528d == null))) {
                mo9972c(c3792d);
                return;
            }
            if (jSONReader.mo10062S0()) {
                JSONArray jSONArray = new JSONArray();
                int iMo10141p3 = jSONReader.mo10141p3();
                for (int i11 = 0; i11 < iMo10141p3; i11++) {
                    jSONArray.add(jSONReader.mo10083Z1());
                }
                if (this.f7563a == null) {
                    this.f7563a = new Random();
                }
                c3792d.f7531g = jSONArray.get(Math.abs(this.f7563a.nextInt()) % jSONArray.size());
                c3792d.f7532h = true;
                return;
            }
            JSONArray jSONArray2 = new JSONArray();
            jSONReader.mo10106g1();
            while (true) {
                char c11 = jSONReader.f7646d;
                if (c11 != 26) {
                    if (c11 == ']') {
                        jSONReader.mo10106g1();
                    } else {
                        if (c11 == '\"' || c11 == '\'') {
                            objMo10101e3 = jSONReader.mo10101e3();
                        } else if (c11 == '+') {
                            jSONReader.mo10081Y2();
                            objMo10101e3 = jSONReader.m10026A0();
                        } else if (c11 == '[') {
                            objMo10101e3 = jSONReader.mo10087a2();
                        } else if (c11 == 'f') {
                            objMo10101e3 = Boolean.valueOf(jSONReader.mo10117j2());
                        } else if (c11 == 'n') {
                            jSONReader.mo10069U2();
                            objMo10101e3 = null;
                        } else if (c11 != 't') {
                            if (c11 != '{') {
                                if (c11 != '-' && c11 != '.') {
                                    switch (c11) {
                                        case '0':
                                        case '1':
                                        case '2':
                                        case '3':
                                        case '4':
                                        case '5':
                                        case '6':
                                        case '7':
                                        case '8':
                                        case '9':
                                            break;
                                        default:
                                            throw new JSONException("TODO : " + jSONReader.f7646d);
                                    }
                                }
                                jSONReader.mo10081Y2();
                                objMo10101e3 = jSONReader.m10026A0();
                            } else {
                                objMo10101e3 = jSONReader.mo10084Z2();
                            }
                        }
                        jSONArray2.add(objMo10101e3);
                    }
                }
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.isEmpty()) {
                    return;
                }
                if (this.f7563a == null) {
                    this.f7563a = new Random();
                }
                c3792d.f7531g = list.get(Math.abs(this.f7563a.nextInt()) % list.size());
                c3792d.f7532h = true;
                return;
            }
            if (!(obj instanceof Object[])) {
                throw new JSONException("TODO");
            }
            Object[] objArr = (Object[]) obj;
            if (objArr.length == 0) {
                return;
            }
            if (this.f7563a == null) {
                this.f7563a = new Random();
            }
            c3792d.f7531g = objArr[this.f7563a.nextInt() % objArr.length];
            c3792d.f7532h = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$k */
    public static final class C3806k extends AbstractC3813n0 {

        /* renamed from: b */
        public static final C3806k f7564b = new C3806k(0);

        /* renamed from: c */
        public static final C3806k f7565c = new C3806k(1);

        /* renamed from: d */
        public static final C3806k f7566d = new C3806k(2);

        /* renamed from: e */
        public static final C3806k f7567e = new C3806k(-1);

        /* renamed from: a */
        public final int f7568a;

        /* renamed from: j */
        public static C3806k m9981j(int i11) {
            return i11 == 0 ? f7564b : i11 == 1 ? f7565c : i11 == 2 ? f7566d : i11 == -1 ? f7567e : new C3806k(i11);
        }

        /* JADX WARN: Removed duplicated region for block: B:75:0x00d9  */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            Object objMo10101e3;
            C3792d c3792d2 = c3792d.f7526b;
            if (c3792d2 != null && (c3792d2.f7532h || ((c3792d2.f7527c instanceof C3794e) && c3792d.f7528d == null))) {
                mo9972c(c3792d);
                return;
            }
            int i11 = 0;
            if (jSONReader.mo10062S0()) {
                int iMo10141p3 = jSONReader.mo10141p3();
                while (i11 < iMo10141p3) {
                    if (this.f7568a == i11) {
                        if ((jSONReader.mo10049L0() || jSONReader.mo10076X0()) && c3792d.f7528d != null) {
                            return;
                        }
                        c3792d.f7531g = jSONReader.mo10083Z1();
                        c3792d.f7532h = true;
                        return;
                    }
                    jSONReader.mo10137o3();
                    i11++;
                }
                return;
            }
            if (jSONReader.f7646d == '{') {
                c3792d.f7531g = m9984i(jSONReader.mo10084Z2());
                c3792d.f7532h = true;
                return;
            }
            jSONReader.mo10106g1();
            while (true) {
                char c11 = jSONReader.f7646d;
                if (c11 == 26) {
                    return;
                }
                if (c11 == ']') {
                    jSONReader.mo10106g1();
                    return;
                }
                int i12 = this.f7568a;
                if (i12 == -1 || i12 == i11) {
                    if (c11 == '\"' || c11 == '\'') {
                        objMo10101e3 = jSONReader.mo10101e3();
                    } else if (c11 == '+') {
                        jSONReader.mo10081Y2();
                        objMo10101e3 = jSONReader.m10026A0();
                    } else if (c11 == '[') {
                        AbstractC3813n0 abstractC3813n0 = c3792d.f7528d;
                        if (abstractC3813n0 != null && !(abstractC3813n0 instanceof InterfaceC3798g)) {
                            return;
                        } else {
                            objMo10101e3 = jSONReader.mo10087a2();
                        }
                    } else if (c11 == 'f') {
                        objMo10101e3 = Boolean.valueOf(jSONReader.mo10117j2());
                    } else if (c11 == 'n') {
                        jSONReader.mo10069U2();
                        objMo10101e3 = null;
                    } else if (c11 != 't') {
                        if (c11 != '{') {
                            if (c11 != '-' && c11 != '.') {
                                switch (c11) {
                                    case '0':
                                    case '1':
                                    case '2':
                                    case '3':
                                    case '4':
                                    case '5':
                                    case '6':
                                    case '7':
                                    case '8':
                                    case '9':
                                        break;
                                    default:
                                        throw new JSONException("TODO : " + jSONReader.f7646d);
                                }
                            }
                            jSONReader.mo10081Y2();
                            objMo10101e3 = jSONReader.m10026A0();
                        } else {
                            AbstractC3813n0 abstractC3813n02 = c3792d.f7528d;
                            if (abstractC3813n02 != null && !(abstractC3813n02 instanceof InterfaceC3798g)) {
                                return;
                            } else {
                                objMo10101e3 = jSONReader.mo10084Z2();
                            }
                        }
                    }
                    if (this.f7568a != -1) {
                        c3792d.f7531g = objMo10101e3;
                    } else if (jSONReader.f7646d == ']') {
                        c3792d.f7531g = objMo10101e3;
                    }
                } else {
                    jSONReader.mo10137o3();
                    if (jSONReader.f7646d == ',') {
                        jSONReader.mo10106g1();
                    }
                }
                i11++;
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj == null) {
                c3792d.f7532h = true;
                return;
            }
            if (obj instanceof List) {
                List list = (List) obj;
                int i11 = this.f7568a;
                if (i11 < 0) {
                    int size = list.size() + this.f7568a;
                    if (size >= 0) {
                        c3792d.f7531g = list.get(size);
                    }
                } else if (i11 < list.size()) {
                    c3792d.f7531g = list.get(this.f7568a);
                }
                c3792d.f7532h = true;
                return;
            }
            int i12 = 0;
            if ((obj instanceof SortedSet) || (obj instanceof LinkedHashSet) || (this.f7568a == 0 && (obj instanceof Collection) && ((Collection) obj).size() == 1)) {
                Iterator it = ((Collection) obj).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (i12 == this.f7568a) {
                        c3792d.f7531g = next;
                        break;
                    }
                    i12++;
                }
                c3792d.f7532h = true;
                return;
            }
            if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                int i13 = this.f7568a;
                if (i13 < 0) {
                    int length = objArr.length + i13;
                    if (length >= 0) {
                        c3792d.f7531g = objArr[length];
                    }
                } else if (i13 < objArr.length) {
                    c3792d.f7531g = objArr[i13];
                }
                c3792d.f7532h = true;
                return;
            }
            Class<?> cls = obj.getClass();
            if (cls.isArray()) {
                int length2 = Array.getLength(obj);
                int i14 = this.f7568a;
                if (i14 < 0) {
                    int i15 = length2 + i14;
                    if (i15 >= 0) {
                        c3792d.f7531g = Array.get(obj, i15);
                    }
                } else if (i14 < length2) {
                    c3792d.f7531g = Array.get(obj, i14);
                }
                c3792d.f7532h = true;
                return;
            }
            if (!(obj instanceof C3817p0)) {
                if (Map.class.isAssignableFrom(cls)) {
                    c3792d.f7531g = m9984i((Map) obj);
                    c3792d.f7532h = true;
                    return;
                } else {
                    if (this.f7568a == 0) {
                        c3792d.f7531g = obj;
                        c3792d.f7532h = true;
                        return;
                    }
                    throw new JSONException("jsonpath not support operate : " + c3792d.f7525a + ", objectClass" + cls.getName());
                }
            }
            List list2 = ((C3817p0) obj).f7588a;
            JSONArray jSONArray = new JSONArray(list2.size());
            while (i12 < list2.size()) {
                c3792d.f7531g = list2.get(i12);
                C3792d c3792d3 = c3792d;
                C3792d c3792d4 = new C3792d(c3792d.f7525a, c3792d3, c3792d.f7527c, c3792d.f7528d, c3792d.f7529e);
                mo9972c(c3792d4);
                jSONArray.add(c3792d4.f7531g);
                i12++;
                c3792d = c3792d3;
            }
            C3792d c3792d5 = c3792d;
            if (c3792d5.f7528d != null) {
                c3792d5.f7531g = new C3817p0(jSONArray);
            } else {
                c3792d5.f7531g = jSONArray;
            }
            c3792d5.f7532h = true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: d */
        public boolean mo9973d(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (!(obj instanceof List)) {
                throw new JSONException("UnsupportedOperation");
            }
            List list = (List) obj;
            int i11 = this.f7568a;
            if (i11 >= 0) {
                if (i11 >= list.size()) {
                    return false;
                }
                list.remove(this.f7568a);
                return true;
            }
            int size = list.size() + this.f7568a;
            if (size < 0) {
                return false;
            }
            list.remove(size);
            return true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: e */
        public void mo9974e(C3792d c3792d, Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj2 = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj2 instanceof List) {
                List list = (List) obj2;
                int i11 = this.f7568a;
                if (i11 < 0) {
                    int size = list.size() + this.f7568a;
                    if (size >= 0) {
                        list.set(size, obj);
                        return;
                    }
                    return;
                }
                if (i11 > list.size()) {
                    for (int size2 = list.size(); size2 < this.f7568a; size2++) {
                        list.add(null);
                    }
                }
                if (this.f7568a < list.size()) {
                    list.set(this.f7568a, obj);
                    return;
                } else {
                    if (this.f7568a <= list.size()) {
                        list.add(obj);
                        return;
                    }
                    return;
                }
            }
            if (obj2 instanceof Object[]) {
                Object[] objArr = (Object[]) obj2;
                int i12 = this.f7568a;
                if (i12 >= 0) {
                    objArr[i12] = obj;
                    return;
                } else {
                    objArr[objArr.length + i12] = obj;
                    return;
                }
            }
            if (obj2 == null || !obj2.getClass().isArray()) {
                throw new JSONException("UnsupportedOperation");
            }
            int length = Array.getLength(obj2);
            int i13 = this.f7568a;
            if (i13 >= 0) {
                if (i13 < length) {
                    Array.set(obj2, i13, obj);
                }
            } else {
                int i14 = length + i13;
                if (i14 >= 0) {
                    Array.set(obj2, i14, obj);
                }
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: f */
        public void mo9975f(C3792d c3792d, BiFunction biFunction) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj instanceof List) {
                List list = (List) obj;
                int i11 = this.f7568a;
                if (i11 >= 0) {
                    if (i11 < list.size()) {
                        list.set(this.f7568a, biFunction.apply(obj, list.get(this.f7568a)));
                        return;
                    }
                    return;
                } else {
                    int size = list.size();
                    int i12 = this.f7568a;
                    int i13 = size + i12;
                    if (i13 >= 0) {
                        list.set(i13, biFunction.apply(obj, list.get(i12)));
                        return;
                    }
                    return;
                }
            }
            if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                int i14 = this.f7568a;
                if (i14 < 0) {
                    objArr[objArr.length + this.f7568a] = biFunction.apply(obj, objArr[i14]);
                    return;
                } else {
                    if (i14 < objArr.length) {
                        objArr[this.f7568a] = biFunction.apply(obj, objArr[i14]);
                        return;
                    }
                    return;
                }
            }
            if (obj == null || !obj.getClass().isArray()) {
                throw new JSONException("UnsupportedOperation");
            }
            int length = Array.getLength(obj);
            int i15 = this.f7568a;
            if (i15 >= 0) {
                if (i15 < length) {
                    Array.set(obj, this.f7568a, biFunction.apply(obj, Array.get(obj, i15)));
                }
            } else {
                int i16 = length + i15;
                if (i16 >= 0) {
                    Array.set(obj, i16, biFunction.apply(obj, Array.get(obj, i15)));
                }
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: g */
        public void mo9982g(C3792d c3792d, int i11) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                int i12 = this.f7568a;
                if (i12 >= 0) {
                    if (i12 < iArr.length) {
                        iArr[i12] = i11;
                        return;
                    }
                    return;
                } else {
                    int length = iArr.length + i12;
                    if (length >= 0) {
                        iArr[length] = i11;
                        return;
                    }
                    return;
                }
            }
            if (!(obj instanceof long[])) {
                mo9974e(c3792d, Integer.valueOf(i11));
                return;
            }
            long[] jArr = (long[]) obj;
            int i13 = this.f7568a;
            if (i13 >= 0) {
                if (i13 < jArr.length) {
                    jArr[i13] = i11;
                }
            } else {
                int length2 = jArr.length + i13;
                if (length2 >= 0) {
                    jArr[length2] = i11;
                }
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: h */
        public void mo9983h(C3792d c3792d, long j11) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                int i11 = this.f7568a;
                if (i11 >= 0) {
                    if (i11 < iArr.length) {
                        iArr[i11] = (int) j11;
                        return;
                    }
                    return;
                } else {
                    int length = iArr.length + i11;
                    if (length >= 0) {
                        iArr[length] = (int) j11;
                        return;
                    }
                    return;
                }
            }
            if (!(obj instanceof long[])) {
                mo9974e(c3792d, Long.valueOf(j11));
                return;
            }
            long[] jArr = (long[]) obj;
            int i12 = this.f7568a;
            if (i12 >= 0) {
                if (i12 < jArr.length) {
                    jArr[i12] = j11;
                }
            } else {
                int length2 = jArr.length + i12;
                if (length2 >= 0) {
                    jArr[length2] = j11;
                }
            }
        }

        /* renamed from: i */
        public final Object m9984i(Map map) {
            Object obj = map.get(Integer.valueOf(this.f7568a));
            if (obj == null) {
                obj = map.get(Integer.toString(this.f7568a));
            }
            if (obj == null) {
                int size = map.size();
                Iterator it = map.entrySet().iterator();
                int i11 = 0;
                if (size == 1 || (map instanceof LinkedHashMap) || (map instanceof SortedMap)) {
                    while (i11 <= this.f7568a && i11 < size && it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (key instanceof Long) {
                            if (key.equals(Long.valueOf(this.f7568a))) {
                                return value;
                            }
                        } else if (i11 == this.f7568a) {
                            obj = value;
                        }
                        i11++;
                    }
                } else {
                    while (i11 <= this.f7568a && i11 < map.size() && it.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it.next();
                        Object key2 = entry2.getKey();
                        Object value2 = entry2.getValue();
                        if ((key2 instanceof Long) && key2.equals(Long.valueOf(this.f7568a))) {
                            return value2;
                        }
                        i11++;
                    }
                }
            }
            return obj;
        }

        public String toString() {
            int i11 = this.f7568a;
            int iM11266l = i11 < 0 ? C4281z.m11266l(-i11) + 1 : C4281z.m11266l(i11);
            byte[] bArr = new byte[iM11266l + 2];
            bArr[0] = 91;
            int i12 = iM11266l + 1;
            C4281z.m11260f(this.f7568a, i12, bArr);
            bArr[i12] = 93;
            return new String(bArr, StandardCharsets.ISO_8859_1);
        }

        public C3806k(int i11) {
            this.f7568a = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$k0 */
    public static final class C3807k0 extends AbstractC3813n0 {

        /* renamed from: a */
        public final int f7569a;

        /* renamed from: b */
        public final int f7570b;

        /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            Object objMo10101e3;
            C3792d c3792d2 = c3792d.f7526b;
            if (c3792d2 != null && (c3792d2.f7532h || ((c3792d2.f7527c instanceof C3794e) && c3792d.f7528d == null))) {
                mo9972c(c3792d);
                return;
            }
            int i11 = 0;
            if (jSONReader.mo10062S0()) {
                JSONArray jSONArray = new JSONArray();
                int iMo10141p3 = jSONReader.mo10141p3();
                while (i11 < iMo10141p3) {
                    int i12 = this.f7569a;
                    if (i12 < 0 || (i11 >= i12 && i11 < this.f7570b)) {
                        jSONArray.add(jSONReader.mo10083Z1());
                    } else {
                        jSONReader.mo10137o3();
                    }
                    i11++;
                }
                if (this.f7569a < 0) {
                    int size = jSONArray.size();
                    for (int i13 = size - 1; i13 >= 0; i13--) {
                        int i14 = i13 - size;
                        if (i14 < this.f7569a || i14 >= this.f7570b) {
                            jSONArray.remove(i13);
                        }
                    }
                }
                c3792d.f7531g = jSONArray;
                c3792d.f7532h = true;
                return;
            }
            JSONArray jSONArray2 = new JSONArray();
            jSONReader.mo10106g1();
            while (true) {
                char c11 = jSONReader.f7646d;
                if (c11 != 26) {
                    if (c11 == ']') {
                        jSONReader.mo10106g1();
                    } else {
                        int i15 = this.f7569a;
                        if (i15 < 0 || (i11 >= i15 && i11 < this.f7570b)) {
                            if (c11 == '\"' || c11 == '\'') {
                                objMo10101e3 = jSONReader.mo10101e3();
                            } else if (c11 == '+') {
                                jSONReader.mo10081Y2();
                                objMo10101e3 = jSONReader.m10026A0();
                            } else if (c11 == '[') {
                                objMo10101e3 = jSONReader.mo10087a2();
                            } else if (c11 == 'f') {
                                objMo10101e3 = Boolean.valueOf(jSONReader.mo10117j2());
                            } else if (c11 == 'n') {
                                jSONReader.mo10069U2();
                                objMo10101e3 = null;
                            } else if (c11 != 't') {
                                if (c11 != '{') {
                                    if (c11 != '-' && c11 != '.') {
                                        switch (c11) {
                                            case '0':
                                            case '1':
                                            case '2':
                                            case '3':
                                            case '4':
                                            case '5':
                                            case '6':
                                            case '7':
                                            case '8':
                                            case '9':
                                                break;
                                            default:
                                                throw new JSONException("TODO : " + jSONReader.f7646d);
                                        }
                                    }
                                    jSONReader.mo10081Y2();
                                    objMo10101e3 = jSONReader.m10026A0();
                                } else {
                                    objMo10101e3 = jSONReader.mo10084Z2();
                                }
                            }
                            jSONArray2.add(objMo10101e3);
                        } else {
                            jSONReader.mo10137o3();
                            if (jSONReader.f7646d == ',') {
                                jSONReader.mo10106g1();
                            }
                        }
                        i11++;
                    }
                }
            }
            if (this.f7569a < 0) {
                int size2 = jSONArray2.size();
                for (int i16 = size2 - 1; i16 >= 0; i16--) {
                    int i17 = i16 - size2;
                    if (i17 < this.f7569a || i17 >= this.f7570b) {
                        jSONArray2.remove(i16);
                    }
                }
            }
            c3792d.f7531g = jSONArray2;
            c3792d.f7532h = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            JSONArray jSONArray = new JSONArray();
            int i11 = 0;
            if (!(obj instanceof List)) {
                if (!(obj instanceof Object[])) {
                    throw new JSONException("TODO");
                }
                Object[] objArr = (Object[]) obj;
                while (i11 < objArr.length) {
                    int i12 = this.f7569a;
                    if ((i11 >= i12 && i11 <= this.f7570b) || (i11 - objArr.length > i12 && i11 - objArr.length <= this.f7570b)) {
                        jSONArray.add(objArr[i11]);
                    }
                    i11++;
                }
                c3792d.f7531g = jSONArray;
                c3792d.f7532h = true;
                return;
            }
            List list = (List) obj;
            int size = list.size();
            while (i11 < size) {
                int i13 = this.f7569a;
                if (i13 < 0) {
                    int i14 = i11 - size;
                    if (i14 < i13 || i14 >= this.f7570b) {
                    }
                } else if (i11 >= i13 && i11 < this.f7570b) {
                    jSONArray.add(list.get(i11));
                }
                i11++;
            }
            c3792d.f7531g = jSONArray;
            c3792d.f7532h = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x002c  */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo9973d(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (!(obj instanceof List)) {
                throw new JSONException("UnsupportedOperation " + C3807k0.class);
            }
            List list = (List) obj;
            int size = list.size();
            int i11 = 0;
            for (int i12 = size - 1; i12 >= 0; i12--) {
                int i13 = this.f7569a;
                if (i13 < 0) {
                    int i14 = i12 - size;
                    if (i14 < i13 || i14 >= this.f7570b) {
                    }
                } else if (i12 >= i13 && i12 < this.f7570b) {
                    list.remove(i12);
                    i11++;
                }
            }
            return i11 > 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0029  */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9974e(C3792d c3792d, Object obj) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj2 = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (!(obj2 instanceof List)) {
                throw new JSONException("UnsupportedOperation " + C3807k0.class);
            }
            List list = (List) obj2;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                int i12 = this.f7569a;
                if (i12 < 0) {
                    int i13 = i11 - size;
                    if (i13 < i12 || i13 >= this.f7570b) {
                    }
                } else if (i11 >= i12 && i11 < this.f7570b) {
                    list.set(i11, obj);
                }
            }
        }

        public C3807k0(int i11, int i12) {
            this.f7569a = i11;
            this.f7570b = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$l */
    public static class C3808l {

        /* renamed from: a */
        public final String f7571a;

        /* renamed from: b */
        public final JSONReader f7572b;

        /* renamed from: c */
        public boolean f7573c;

        /* renamed from: d */
        public boolean f7574d;

        /* renamed from: e */
        public boolean f7575e;

        /* renamed from: f */
        public int f7576f;

        /* renamed from: g */
        public AbstractC3813n0 f7577g;

        /* renamed from: h */
        public AbstractC3813n0 f7578h;

        /* renamed from: i */
        public List<AbstractC3813n0> f7579i;

        /* renamed from: j */
        public boolean f7580j;

        /* JADX WARN: Removed duplicated region for block: B:45:0x00f8  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final AbstractC3813n0 m9986b() {
            AbstractC3813n0 c3820r;
            boolean zMo10127m1;
            this.f7572b.mo10106g1();
            JSONReader jSONReader = this.f7572b;
            char c11 = jSONReader.f7646d;
            if (c11 == '\"' || c11 == '\'') {
                String strMo10101e3 = jSONReader.mo10101e3();
                if (this.f7572b.m10126m0() == ']') {
                    c3820r = new C3795e0(strMo10101e3, C4279x.m11246a(strMo10101e3));
                } else {
                    if (!this.f7572b.mo10082Z0()) {
                        throw new JSONException("TODO : " + this.f7572b.m10126m0());
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(strMo10101e3);
                    do {
                        arrayList.add(this.f7572b.mo10101e3());
                    } while (this.f7572b.mo10082Z0());
                    String[] strArr = new String[arrayList.size()];
                    arrayList.toArray(strArr);
                    c3820r = new C3820r(strArr);
                }
            } else if (c11 != '*') {
                if (c11 == '-') {
                    int iMo10167x2 = jSONReader.mo10167x2();
                    JSONReader jSONReader2 = this.f7572b;
                    if (jSONReader2.f7646d == ':') {
                        jSONReader2.mo10106g1();
                        JSONReader jSONReader3 = this.f7572b;
                        if (jSONReader3.f7646d == ']') {
                            c3820r = new C3807k0(iMo10167x2, iMo10167x2 >= 0 ? Integer.MAX_VALUE : 0);
                        } else {
                            c3820r = new C3807k0(iMo10167x2, jSONReader3.mo10167x2());
                        }
                    } else {
                        if (jSONReader2.mo10073W0()) {
                            zMo10127m1 = false;
                        } else {
                            zMo10127m1 = this.f7572b.mo10127m1('l', 'a', 's', 't');
                            if (!zMo10127m1) {
                                c3820r = C3806k.m9981j(iMo10167x2);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(iMo10167x2));
                        if (zMo10127m1) {
                            arrayList2.add(-1);
                            this.f7572b.mo10119k1(',');
                        }
                        while (true) {
                            if (this.f7572b.mo10073W0()) {
                                arrayList2.add(Integer.valueOf(this.f7572b.mo10167x2()));
                            } else if (this.f7572b.mo10127m1('l', 'a', 's', 't')) {
                                arrayList2.add(-1);
                                this.f7572b.mo10119k1(',');
                            } else {
                                int[] iArr = new int[arrayList2.size()];
                                while (i < arrayList2.size()) {
                                    iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                                    i++;
                                }
                                c3820r = new C3818q(iArr);
                            }
                        }
                    }
                } else if (c11 == '?') {
                    jSONReader.mo10106g1();
                    c3820r = m9987c();
                } else if (c11 == 'l') {
                    String strM10144q2 = jSONReader.m10144q2();
                    if (!"last".equals(strM10144q2)) {
                        throw new JSONException("not support : " + strM10144q2);
                    }
                    c3820r = C3806k.m9981j(-1);
                } else if (c11 != 'r') {
                    switch (c11) {
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                            break;
                        case ':':
                            jSONReader.mo10106g1();
                            JSONReader jSONReader4 = this.f7572b;
                            int iMo10167x22 = jSONReader4.f7646d == ']' ? 0 : jSONReader4.mo10167x2();
                            if (iMo10167x22 <= 0) {
                                c3820r = new C3807k0(Integer.MIN_VALUE, iMo10167x22);
                                break;
                            } else {
                                c3820r = new C3807k0(0, iMo10167x22);
                                break;
                            }
                        default:
                            throw new JSONException("TODO : " + this.f7572b.m10126m0());
                    }
                } else {
                    String strM10144q22 = jSONReader.m10144q2();
                    if (!"randomIndex".equals(strM10144q22)) {
                        throw new JSONException("not support : " + strM10144q22);
                    }
                    if (!this.f7572b.mo10119k1('(') || !this.f7572b.mo10119k1(')') || this.f7572b.f7646d != ']') {
                        throw new JSONException("not support : " + strM10144q22);
                    }
                    c3820r = C3805j0.f7562b;
                }
            } else {
                jSONReader.mo10106g1();
                c3820r = C3788b.f7515c;
            }
            if (this.f7572b.mo10119k1(']')) {
                return c3820r;
            }
            throw new JSONException(this.f7572b.mo10047K0("jsonpath syntax error"));
        }

        /* renamed from: a */
        public JSONPath m9985a(Feature... featureArr) {
            char c11;
            char c12;
            char c13;
            AbstractC3813n0 abstractC3813n0M9987c;
            int i11;
            if (this.f7573c && this.f7572b.f7646d == 26) {
                return this.f7580j ? new C3821r0(JSONPath.f7497k, this.f7571a, new Feature[0]) : C3809l0.f7581m;
            }
            JSONReader jSONReader = this.f7572b;
            if (jSONReader.f7646d == 'e') {
                c11 = 'a';
                c12 = '@';
                c13 = '.';
                if (jSONReader.mo10135o1('e', 'x', 'i', 's', 't', 's')) {
                    if (!this.f7572b.mo10119k1('(')) {
                        throw new JSONException("syntax error " + this.f7571a);
                    }
                    JSONReader jSONReader2 = this.f7572b;
                    if (jSONReader2.f7646d == '@') {
                        jSONReader2.mo10106g1();
                        if (!this.f7572b.mo10119k1('.')) {
                            throw new JSONException("syntax error " + this.f7571a);
                        }
                    }
                    char c14 = this.f7572b.f7646d;
                    if ((c14 < 'a' || c14 > 'z') && !((c14 >= 'A' && c14 <= 'Z') || c14 == '_' || c14 == '@')) {
                        throw new JSONException("syntax error " + this.f7571a);
                    }
                    AbstractC3813n0 abstractC3813n0M9989e = m9989e();
                    if (this.f7572b.mo10119k1(')')) {
                        return new C3829v0(this.f7571a, abstractC3813n0M9989e, JSONPath.f7498l, new Feature[0]);
                    }
                    throw new JSONException("syntax error " + this.f7571a);
                }
            } else {
                c11 = 'a';
                c12 = '@';
                c13 = '.';
            }
            while (true) {
                JSONReader jSONReader3 = this.f7572b;
                char c15 = jSONReader3.f7646d;
                if (c15 == 26) {
                    if (this.f7580j) {
                        int i12 = this.f7576f;
                        if (i12 == 1) {
                            this.f7578h = JSONPath.f7497k;
                        } else if (i12 == 2) {
                            ArrayList arrayList = new ArrayList();
                            this.f7579i = arrayList;
                            arrayList.add(this.f7577g);
                            this.f7579i.add(this.f7578h);
                            this.f7579i.add(JSONPath.f7497k);
                        } else {
                            this.f7579i.add(JSONPath.f7497k);
                        }
                        this.f7576f++;
                    }
                    int i13 = this.f7576f;
                    return i13 == 1 ? this.f7577g instanceof C3795e0 ? new C3819q0(this.f7571a, (C3795e0) this.f7577g, featureArr) : new C3821r0(this.f7577g, this.f7571a, featureArr) : i13 == 2 ? new C3829v0(this.f7571a, this.f7577g, this.f7578h, featureArr) : new C3822s(this.f7571a, this.f7579i, featureArr, null);
                }
                if (c15 == c13) {
                    jSONReader3.mo10106g1();
                    abstractC3813n0M9987c = m9989e();
                } else if (c15 == '[') {
                    abstractC3813n0M9987c = m9986b();
                } else if ((c15 >= c11 && c15 <= 'z') || ((c15 >= 'A' && c15 <= 'Z') || c15 == '_')) {
                    abstractC3813n0M9987c = m9989e();
                } else if (c15 == '?') {
                    if (this.f7573c && (i11 = this.f7576f) == 0) {
                        this.f7577g = C3811m0.f7583a;
                        this.f7576f = i11 + 1;
                    }
                    jSONReader3.mo10106g1();
                    abstractC3813n0M9987c = m9987c();
                } else {
                    if (c15 != c12) {
                        throw new JSONException("not support " + c15);
                    }
                    jSONReader3.mo10106g1();
                    abstractC3813n0M9987c = C3815o0.f7586a;
                }
                int i14 = this.f7576f;
                if (i14 == 0) {
                    this.f7577g = abstractC3813n0M9987c;
                } else if (i14 == 1) {
                    this.f7578h = abstractC3813n0M9987c;
                } else if (i14 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    this.f7579i = arrayList2;
                    arrayList2.add(this.f7577g);
                    this.f7579i.add(this.f7578h);
                    this.f7579i.add(abstractC3813n0M9987c);
                } else {
                    this.f7579i.add(abstractC3813n0M9987c);
                }
                this.f7576f++;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:104:0x022e  */
        /* JADX WARN: Removed duplicated region for block: B:125:0x027b  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x02f4  */
        /* JADX WARN: Removed duplicated region for block: B:219:0x0459  */
        /* JADX WARN: Removed duplicated region for block: B:221:0x045e  */
        /* JADX WARN: Removed duplicated region for block: B:225:0x046e  */
        /* JADX WARN: Removed duplicated region for block: B:231:0x047a  */
        /* JADX WARN: Removed duplicated region for block: B:233:0x0480  */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AbstractC3813n0 m9987c() {
            String str;
            char c11;
            char c12;
            String strMo10156u0;
            String str2;
            long j11;
            Operator operatorM9925D;
            Function function;
            String strMo10095c3;
            boolean zMo10119k1;
            AbstractC3813n0 c3834y;
            AbstractC3813n0 c3787a0;
            String str3;
            String[] strArr;
            String str4;
            String str5;
            AbstractC3813n0 c3789b0;
            Operator operator;
            AbstractC3813n0 abstractC3813n0M9988d;
            char c13;
            Function function2;
            Operator operatorM9925D2;
            JSONReader jSONReader;
            boolean zMo10119k12 = this.f7572b.mo10119k1('(');
            JSONReader jSONReader2 = this.f7572b;
            boolean z11 = jSONReader2.f7646d == '@';
            if (z11) {
                jSONReader2.mo10106g1();
                str = "jsonpath syntax error";
                c11 = 0;
            } else {
                str = "jsonpath syntax error";
                c11 = 0;
                if (jSONReader2.mo10135o1('e', 'x', 'i', 's', 't', 's')) {
                    if (!this.f7572b.mo10119k1('(')) {
                        throw new JSONException(this.f7572b.mo10047K0("exists"));
                    }
                    if (this.f7572b.mo10119k1('@') && this.f7572b.mo10119k1('.')) {
                        long jMo10140p2 = this.f7572b.mo10140p2();
                        String strMo10156u02 = this.f7572b.mo10156u0();
                        if (this.f7572b.mo10119k1(')')) {
                            if (!zMo10119k12 || this.f7572b.mo10119k1(')')) {
                                return new C3828v(strMo10156u02, jMo10140p2);
                            }
                            throw new JSONException(this.f7572b.mo10047K0(str));
                        }
                    }
                    throw new JSONException(this.f7572b.mo10047K0(str));
                }
            }
            boolean zMo10135o1 = this.f7572b.mo10135o1('s', 't', 'a', 'r', 't', 's');
            AbstractC3813n0 c3825t0 = null;
            if ((z11 && zMo10135o1) || ((c12 = this.f7572b.f7646d) != '.' && !JSONReader.m10006P0(c12))) {
                if (!z11) {
                    throw new JSONException(this.f7572b.mo10047K0(str));
                }
                if (zMo10135o1) {
                    this.f7572b.mo10140p2();
                    String strMo10156u03 = this.f7572b.mo10156u0();
                    if (!"with".equalsIgnoreCase(strMo10156u03)) {
                        throw new JSONException("not support operator : " + strMo10156u03);
                    }
                    operatorM9925D2 = Operator.STARTS_WITH;
                } else {
                    operatorM9925D2 = JSONPath.m9925D(this.f7572b);
                }
                Operator operator2 = operatorM9925D2;
                if (this.f7572b.mo10073W0()) {
                    Number numberMo10075W2 = this.f7572b.mo10075W2();
                    if ((numberMo10075W2 instanceof Integer) || (numberMo10075W2 instanceof Long)) {
                        c3825t0 = new C3835z(null, 0L, null, null, null, operator2, numberMo10075W2.longValue());
                    }
                } else if (this.f7572b.mo10082Z0()) {
                    String strMo10101e3 = this.f7572b.mo10101e3();
                    if (C3786a.f7511a[operator2.ordinal()] != 7) {
                        throw new JSONException("syntax error, " + strMo10101e3);
                    }
                    c3825t0 = new C3825t0(null, 0L, strMo10101e3);
                }
                while (true) {
                    jSONReader = this.f7572b;
                    char c14 = jSONReader.f7646d;
                    if (c14 != '&' && c14 != '|') {
                        break;
                    }
                    c3825t0 = m9988d(c3825t0);
                }
                if (c3825t0 == null) {
                    throw new JSONException(this.f7572b.mo10047K0(str));
                }
                if (!zMo10119k12 || jSONReader.mo10119k1(')')) {
                    return c3825t0;
                }
                throw new JSONException(this.f7572b.mo10047K0(str));
            }
            if (z11) {
                this.f7572b.mo10106g1();
            }
            long jMo10140p22 = this.f7572b.mo10140p2();
            String strMo10156u04 = this.f7572b.mo10156u0();
            if (zMo10119k12 && this.f7572b.mo10119k1(')')) {
                return new C3828v(strMo10156u04, jMo10140p22);
            }
            long[] jArrCopyOf = null;
            String[] strArr2 = null;
            while (true) {
                JSONReader jSONReader3 = this.f7572b;
                if (jSONReader3.f7646d != '.') {
                    strMo10156u0 = null;
                    break;
                }
                jSONReader3.mo10106g1();
                long jMo10140p23 = this.f7572b.mo10140p2();
                strMo10156u0 = this.f7572b.mo10156u0();
                if (this.f7572b.f7646d == '(') {
                    break;
                }
                if (jArrCopyOf == null) {
                    jArrCopyOf = new long[1];
                    jArrCopyOf[c11] = jMo10140p23;
                    strArr2 = new String[1];
                    strArr2[c11] = strMo10156u0;
                } else {
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, jArrCopyOf.length + 1);
                    jArrCopyOf[jArrCopyOf.length - 1] = jMo10140p23;
                    strArr2 = (String[]) Arrays.copyOf(strArr2, strArr2.length + 1);
                    strArr2[strArr2.length - 1] = strMo10156u0;
                }
            }
            if (this.f7572b.f7646d == '(') {
                if (strMo10156u0 == null) {
                    str2 = null;
                } else {
                    String str6 = strMo10156u0;
                    str2 = strMo10156u04;
                    strMo10156u04 = str6;
                }
                strMo10156u04.getClass();
                switch (strMo10156u04) {
                    case "contains":
                        operatorM9925D = Operator.CONTAINS;
                        function2 = null;
                        if (function2 != null) {
                            this.f7572b.mo10106g1();
                            if (!this.f7572b.mo10119k1(')')) {
                                throw new JSONException("syntax error, function " + strMo10156u04);
                            }
                        }
                        function = function2;
                        j11 = 0;
                        break;
                    case "size":
                        function2 = C3823s0.f7599a;
                        operatorM9925D = null;
                        if (function2 != null) {
                        }
                        function = function2;
                        j11 = 0;
                        break;
                    case "type":
                        function2 = C3831w0.f7616a;
                        operatorM9925D = null;
                        if (function2 != null) {
                        }
                        function = function2;
                        j11 = 0;
                        break;
                    default:
                        throw new JSONException("syntax error, function not support " + str2);
                }
            } else {
                str2 = strMo10156u04;
                j11 = jMo10140p22;
                operatorM9925D = null;
                function = null;
            }
            if (operatorM9925D == null) {
                operatorM9925D = JSONPath.m9925D(this.f7572b);
            }
            Operator operator3 = operatorM9925D;
            switch (C3786a.f7511a[operator3.ordinal()]) {
                case 8:
                case 9:
                case 10:
                    String str7 = str2;
                    if (this.f7572b.mo10082Z0()) {
                        strMo10095c3 = this.f7572b.mo10101e3();
                        zMo10119k1 = false;
                    } else {
                        strMo10095c3 = this.f7572b.mo10095c3();
                        zMo10119k1 = this.f7572b.mo10119k1('i');
                    }
                    C3793d0 c3793d0 = new C3793d0(str7, j11, zMo10119k1 ? Pattern.compile(strMo10095c3, 2) : Pattern.compile(strMo10095c3), operator3 == Operator.NOT_RLIKE);
                    if (this.f7572b.mo10119k1(')')) {
                        return c3793d0;
                    }
                    throw new JSONException(this.f7572b.mo10047K0(str));
                case 11:
                case 12:
                    String str8 = str2;
                    long[] jArr = jArrCopyOf;
                    String[] strArr3 = strArr2;
                    JSONReader jSONReader4 = this.f7572b;
                    if (jSONReader4.f7646d != '(') {
                        throw new JSONException(this.f7572b.mo10047K0(str));
                    }
                    jSONReader4.mo10106g1();
                    if (this.f7572b.mo10082Z0()) {
                        ArrayList arrayList = new ArrayList();
                        while (this.f7572b.mo10082Z0()) {
                            arrayList.add(this.f7572b.mo10101e3());
                        }
                        String[] strArr4 = new String[arrayList.size()];
                        arrayList.toArray(strArr4);
                        c3834y = new C3799g0(str8, j11, strArr4, operator3 == Operator.NOT_IN);
                    } else {
                        if (!this.f7572b.mo10073W0()) {
                            throw new JSONException(this.f7572b.mo10047K0(str));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        while (this.f7572b.mo10073W0()) {
                            arrayList2.add(this.f7572b.mo10075W2());
                        }
                        long[] jArr2 = new long[arrayList2.size()];
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            jArr2[i11] = ((Number) arrayList2.get(i11)).longValue();
                        }
                        c3834y = new C3834y(str8, j11, strArr3, jArr, function, jArr2, operator3 == Operator.NOT_IN);
                    }
                    if (!this.f7572b.mo10119k1(')')) {
                        throw new JSONException(this.f7572b.mo10047K0(str));
                    }
                    if (this.f7572b.mo10119k1(')')) {
                        return c3834y;
                    }
                    throw new JSONException(this.f7572b.mo10047K0(str));
                case 13:
                    String str9 = str2;
                    long[] jArr3 = jArrCopyOf;
                    String[] strArr5 = strArr2;
                    JSONReader jSONReader5 = this.f7572b;
                    if (jSONReader5.f7646d != '(') {
                        throw new JSONException(this.f7572b.mo10047K0(str));
                    }
                    jSONReader5.mo10106g1();
                    if (this.f7572b.mo10082Z0()) {
                        ArrayList arrayList3 = new ArrayList();
                        while (this.f7572b.mo10082Z0()) {
                            arrayList3.add(this.f7572b.mo10101e3());
                        }
                        String[] strArr6 = new String[arrayList3.size()];
                        arrayList3.toArray(strArr6);
                        c3787a0 = new C3797f0(str9, j11, strArr5, jArr3, strArr6, operator3 == Operator.NOT_CONTAINS);
                    } else {
                        if (!this.f7572b.mo10073W0()) {
                            throw new JSONException(this.f7572b.mo10047K0(str));
                        }
                        ArrayList arrayList4 = new ArrayList();
                        while (this.f7572b.mo10073W0()) {
                            arrayList4.add(this.f7572b.mo10075W2());
                        }
                        long[] jArr4 = new long[arrayList4.size()];
                        for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                            jArr4[i12] = ((Number) arrayList4.get(i12)).longValue();
                        }
                        c3787a0 = new C3787a0(str9, j11, strArr5, jArr3, jArr4, operator3 == Operator.NOT_CONTAINS);
                    }
                    if (!this.f7572b.mo10119k1(')')) {
                        throw new JSONException(this.f7572b.mo10047K0(str));
                    }
                    if (this.f7572b.mo10119k1(')')) {
                        return c3787a0;
                    }
                    throw new JSONException(this.f7572b.mo10047K0(str));
                case 14:
                case 15:
                    String str10 = str2;
                    if (!this.f7572b.mo10073W0()) {
                        throw new JSONException(this.f7572b.mo10047K0(str));
                    }
                    Number numberMo10075W22 = this.f7572b.mo10075W2();
                    String strM10144q2 = this.f7572b.m10144q2();
                    if (!"and".equalsIgnoreCase(strM10144q2)) {
                        throw new JSONException("syntax error, " + strM10144q2);
                    }
                    C3832x c3832x = new C3832x(str10, j11, numberMo10075W22.longValue(), this.f7572b.mo10075W2().longValue(), operator3 == Operator.NOT_BETWEEN);
                    if (!zMo10119k12 || this.f7572b.mo10119k1(')')) {
                        return c3832x;
                    }
                    throw new JSONException(this.f7572b.mo10047K0(str));
                default:
                    JSONReader jSONReader6 = this.f7572b;
                    char c15 = jSONReader6.f7646d;
                    if (c15 != '\"' && c15 != '\'') {
                        if (c15 == '+' || c15 == '-') {
                            String str11 = str2;
                            long[] jArr5 = jArrCopyOf;
                            String[] strArr7 = strArr2;
                            Number numberMo10075W23 = jSONReader6.mo10075W2();
                            if ((numberMo10075W23 instanceof Integer) || (numberMo10075W23 instanceof Long)) {
                                c3789b0 = new C3835z(str11, j11, strArr7, jArr5, function, operator3, numberMo10075W23.longValue());
                            } else {
                                if (!(numberMo10075W23 instanceof BigDecimal)) {
                                    throw new JSONException(this.f7572b.mo10047K0(str));
                                }
                                abstractC3813n0M9988d = new C3826u(str11, j11, operator3, (BigDecimal) numberMo10075W23);
                            }
                        } else if (c15 == '[') {
                            c3789b0 = new C3824t(str2, j11, strArr2, jArrCopyOf, function, operator3, (JSONArray) jSONReader6.mo10065T1(JSONArray.class));
                        } else if (c15 == 'f') {
                            String str12 = str2;
                            long[] jArr6 = jArrCopyOf;
                            String[] strArr8 = strArr2;
                            if ("false".equalsIgnoreCase(jSONReader6.m10144q2())) {
                                c3789b0 = new C3835z(str12, j11, strArr8, jArr6, function, operator3, 0L);
                            }
                            abstractC3813n0M9988d = null;
                        } else if (c15 == 't') {
                            String str13 = str2;
                            long[] jArr7 = jArrCopyOf;
                            String[] strArr9 = strArr2;
                            if (C40111a.f146200j.equalsIgnoreCase(jSONReader6.m10144q2())) {
                                c3789b0 = new C3835z(str13, j11, strArr9, jArr7, function, operator3, 1L);
                            }
                            abstractC3813n0M9988d = null;
                        } else if (c15 != '{') {
                            switch (c15) {
                                case '0':
                                case '1':
                                case '2':
                                case '3':
                                case '4':
                                case '5':
                                case '6':
                                case '7':
                                case '8':
                                case '9':
                                    break;
                                default:
                                    throw new JSONException(this.f7572b.mo10047K0(str));
                            }
                        } else {
                            c3789b0 = new C3791c0(str2, j11, strArr2, jArrCopyOf, function, operator3, (JSONObject) jSONReader6.mo10065T1(JSONObject.class));
                        }
                        c13 = this.f7572b.f7646d;
                        if (c13 == '&') {
                            abstractC3813n0M9988d = m9988d(abstractC3813n0M9988d);
                        }
                        if (zMo10119k12) {
                        }
                        return abstractC3813n0M9988d;
                    }
                    long[] jArr8 = jArrCopyOf;
                    String[] strArr10 = strArr2;
                    Operator operator4 = operator3;
                    String strMo10101e32 = jSONReader6.mo10101e3();
                    int iIndexOf = strMo10101e32.indexOf(37);
                    if (iIndexOf == -1) {
                        if (operator4 == Operator.LIKE) {
                            operator = Operator.EQ;
                        } else if (operator4 == Operator.NOT_LIKE) {
                            operator = Operator.NE;
                        }
                        operator4 = operator;
                    }
                    if (operator4 == Operator.LIKE || operator4 == Operator.NOT_LIKE) {
                        String[] strArrSplit = strMo10101e32.split(C34306j.f129810a);
                        if (iIndexOf != 0) {
                            if (strMo10101e32.charAt(strMo10101e32.length() - 1) == '%') {
                                if (strArrSplit.length == 1) {
                                    str5 = strArrSplit[0];
                                } else {
                                    strArr = strArrSplit;
                                    str4 = null;
                                    str3 = null;
                                    c3789b0 = new C3789b0(str2, j11, str4, str3, strArr, operator4 == Operator.NOT_LIKE);
                                }
                            } else if (strArrSplit.length == 1) {
                                str5 = strArrSplit[0];
                            } else if (strArrSplit.length == 2) {
                                str4 = strArrSplit[0];
                                str3 = strArrSplit[1];
                                strArr = null;
                                c3789b0 = new C3789b0(str2, j11, str4, str3, strArr, operator4 == Operator.NOT_LIKE);
                            } else {
                                String str14 = strArrSplit[0];
                                String str15 = strArrSplit[strArrSplit.length - 1];
                                int length = strArrSplit.length - 2;
                                String[] strArr11 = new String[length];
                                System.arraycopy(strArrSplit, 1, strArr11, 0, length);
                                str3 = str15;
                                strArr = strArr11;
                                str4 = str14;
                                c3789b0 = new C3789b0(str2, j11, str4, str3, strArr, operator4 == Operator.NOT_LIKE);
                            }
                            str4 = str5;
                            str3 = null;
                            strArr = null;
                            c3789b0 = new C3789b0(str2, j11, str4, str3, strArr, operator4 == Operator.NOT_LIKE);
                        } else if (strMo10101e32.charAt(strMo10101e32.length() - 1) == '%') {
                            int length2 = strArrSplit.length - 1;
                            String[] strArr12 = new String[length2];
                            System.arraycopy(strArrSplit, 1, strArr12, 0, length2);
                            strArr = strArr12;
                            str4 = null;
                            str3 = null;
                            c3789b0 = new C3789b0(str2, j11, str4, str3, strArr, operator4 == Operator.NOT_LIKE);
                        } else {
                            String str16 = strArrSplit[strArrSplit.length - 1];
                            if (strArrSplit.length > 2) {
                                int length3 = strArrSplit.length - 2;
                                String[] strArr13 = new String[length3];
                                System.arraycopy(strArrSplit, 1, strArr13, 0, length3);
                                str3 = str16;
                                strArr = strArr13;
                                str4 = null;
                                c3789b0 = new C3789b0(str2, j11, str4, str3, strArr, operator4 == Operator.NOT_LIKE);
                            } else {
                                str3 = str16;
                                str4 = null;
                                strArr = null;
                                c3789b0 = new C3789b0(str2, j11, str4, str3, strArr, operator4 == Operator.NOT_LIKE);
                            }
                        }
                        c13 = this.f7572b.f7646d;
                        if (c13 == '&' || c13 == '|' || c13 == 'a' || c13 == 'o') {
                            abstractC3813n0M9988d = m9988d(abstractC3813n0M9988d);
                        }
                        if (zMo10119k12 || this.f7572b.mo10119k1(')')) {
                            return abstractC3813n0M9988d;
                        }
                        throw new JSONException(this.f7572b.mo10047K0(str));
                    }
                    c3789b0 = new C3801h0(str2, j11, strArr10, jArr8, function, operator4, strMo10101e32);
                    abstractC3813n0M9988d = c3789b0;
                    c13 = this.f7572b.f7646d;
                    if (c13 == '&') {
                    }
                    if (zMo10119k12) {
                    }
                    return abstractC3813n0M9988d;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AbstractC3813n0 m9988d(AbstractC3813n0 abstractC3813n0) {
            String strM10144q2;
            JSONReader jSONReader = this.f7572b;
            char c11 = jSONReader.f7646d;
            boolean z11 = true;
            if (c11 == '&') {
                jSONReader.mo10106g1();
                if (!this.f7572b.mo10119k1(C36700v0.f136560d)) {
                    throw new JSONException(this.f7572b.mo10047K0("jsonpath syntax error"));
                }
            } else if (c11 == 'A') {
                strM10144q2 = jSONReader.m10144q2();
                if (!"and".equalsIgnoreCase(strM10144q2)) {
                    throw new JSONException("syntax error : " + strM10144q2);
                }
            } else if (c11 == 'O') {
                String strM10144q22 = jSONReader.m10144q2();
                if (!"or".equalsIgnoreCase(strM10144q22)) {
                    throw new JSONException("syntax error : " + strM10144q22);
                }
                z11 = false;
            } else {
                if (c11 != 'a') {
                    if (c11 != 'o') {
                        if (c11 != '|') {
                            throw new JSONException("TODO : " + this.f7572b.f7646d);
                        }
                        jSONReader.mo10106g1();
                        if (!this.f7572b.mo10119k1('|')) {
                            throw new JSONException(this.f7572b.mo10047K0("jsonpath syntax error"));
                        }
                    }
                    z11 = false;
                }
                strM10144q2 = jSONReader.m10144q2();
                if (!"and".equalsIgnoreCase(strM10144q2)) {
                }
            }
            AbstractC3813n0 abstractC3813n0M9987c = m9987c();
            if (abstractC3813n0 instanceof C3804j) {
                C3804j c3804j = (C3804j) abstractC3813n0;
                if (c3804j.f7560a == z11) {
                    c3804j.f7561b.add((AbstractC3800h) abstractC3813n0M9987c);
                    return c3804j;
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add((AbstractC3800h) abstractC3813n0);
            arrayList.add((AbstractC3800h) abstractC3813n0M9987c);
            return new C3804j(arrayList, z11);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final AbstractC3813n0 m9989e() {
            C3806k c3806kM9981j;
            AbstractC3813n0 abstractC3813n0;
            JSONReader jSONReader = this.f7572b;
            char c11 = jSONReader.f7646d;
            if (c11 == '*') {
                jSONReader.mo10106g1();
                return C3788b.f7514b;
            }
            if (c11 == '.') {
                jSONReader.mo10106g1();
                JSONReader jSONReader2 = this.f7572b;
                if (jSONReader2.f7646d == '*') {
                    jSONReader2.mo10106g1();
                    return new C3794e("*", C4279x.m11246a("*"));
                }
                return new C3794e(this.f7572b.mo10156u0(), jSONReader2.mo10140p2());
            }
            boolean zMo10073W0 = jSONReader.mo10073W0();
            long jMo10140p2 = this.f7572b.mo10140p2();
            String strMo10156u0 = this.f7572b.mo10156u0();
            char c12 = '\t';
            if (zMo10073W0) {
                if (strMo10156u0.length() > 9) {
                    zMo10073W0 = false;
                    break;
                }
                for (int i11 = 0; i11 < strMo10156u0.length(); i11++) {
                    char cCharAt = strMo10156u0.charAt(i11);
                    if (cCharAt < '0' || cCharAt > '9') {
                        zMo10073W0 = false;
                        break;
                    }
                }
            }
            if (zMo10073W0) {
                try {
                    c3806kM9981j = C3806k.m9981j(Integer.parseInt(strMo10156u0));
                } catch (NumberFormatException unused) {
                }
            } else {
                c3806kM9981j = null;
            }
            if (c3806kM9981j != null) {
                return c3806kM9981j;
            }
            if (this.f7572b.f7646d != '(') {
                return new C3795e0(strMo10156u0, jMo10140p2);
            }
            strMo10156u0.getClass();
            switch (strMo10156u0.hashCode()) {
                case -2093674864:
                    if (strMo10156u0.equals("entrySet")) {
                        c12 = 0;
                        break;
                    } else {
                        c12 = 65535;
                        break;
                    }
                case -1325958191:
                    if (strMo10156u0.equals("double")) {
                        c12 = 1;
                        break;
                    }
                    break;
                case -1106363674:
                    if (strMo10156u0.equals(C39136a.f142301d)) {
                        c12 = 2;
                        break;
                    }
                    break;
                case -823812830:
                    if (strMo10156u0.equals("values")) {
                        c12 = 3;
                        break;
                    }
                    break;
                case 96370:
                    if (strMo10156u0.equals("abs")) {
                        c12 = 4;
                        break;
                    }
                    break;
                case 107876:
                    if (strMo10156u0.equals("max")) {
                        c12 = 5;
                        break;
                    }
                    break;
                case 108114:
                    if (strMo10156u0.equals("min")) {
                        c12 = 6;
                        break;
                    }
                    break;
                case 114251:
                    if (strMo10156u0.equals("sum")) {
                        c12 = 7;
                        break;
                    }
                    break;
                case 3049733:
                    if (strMo10156u0.equals("ceil")) {
                        c12 = '\b';
                        break;
                    }
                    break;
                case 3288564:
                    if (!strMo10156u0.equals("keys")) {
                    }
                    break;
                case 3530753:
                    if (strMo10156u0.equals("size")) {
                        c12 = '\n';
                        break;
                    }
                    break;
                case 3575610:
                    if (strMo10156u0.equals("type")) {
                        c12 = 11;
                        break;
                    }
                    break;
                case 97526796:
                    if (strMo10156u0.equals("floor")) {
                        c12 = '\f';
                        break;
                    }
                    break;
                case 660387005:
                    if (strMo10156u0.equals("ceiling")) {
                        c12 = '\r';
                        break;
                    }
                    break;
                case 921111605:
                    if (strMo10156u0.equals("negative")) {
                        c12 = 14;
                        break;
                    }
                    break;
            }
            switch (c12) {
                case 0:
                    abstractC3813n0 = C3796f.f7551a;
                    break;
                case 1:
                    abstractC3813n0 = JSONPath.f7493g;
                    break;
                case 2:
                case '\n':
                    abstractC3813n0 = C3812n.f7584a;
                    break;
                case 3:
                    abstractC3813n0 = C3833x0.f7620a;
                    break;
                case 4:
                    abstractC3813n0 = JSONPath.f7496j;
                    break;
                case 5:
                    abstractC3813n0 = C3814o.f7585a;
                    break;
                case 6:
                    abstractC3813n0 = C3816p.f7587a;
                    break;
                case 7:
                    abstractC3813n0 = C3827u0.f7605a;
                    break;
                case '\b':
                case '\r':
                    abstractC3813n0 = JSONPath.f7495i;
                    break;
                case '\t':
                    abstractC3813n0 = C3810m.f7582a;
                    break;
                case 11:
                    abstractC3813n0 = JSONPath.f7492f;
                    break;
                case '\f':
                    abstractC3813n0 = JSONPath.f7494h;
                    break;
                case 14:
                    abstractC3813n0 = JSONPath.f7497k;
                    break;
                default:
                    throw new JSONException("not support syntax, path : " + this.f7571a);
            }
            this.f7572b.mo10106g1();
            if (this.f7572b.mo10119k1(')')) {
                return abstractC3813n0;
            }
            throw new JSONException("not support syntax, path : " + this.f7571a);
        }

        public C3808l(String str) {
            this.f7571a = str;
            JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, JSONPath.f7491e);
            this.f7572b = jSONReaderM9994D1;
            if (jSONReaderM9994D1.f7646d == 'l' && jSONReaderM9994D1.mo10123l1('l', 'a', 'x')) {
                this.f7574d = true;
            } else if (jSONReaderM9994D1.f7646d == 's' && jSONReaderM9994D1.mo10135o1('s', 't', 'r', 'i', 'c', 't')) {
                this.f7575e = true;
            }
            if (jSONReaderM9994D1.f7646d == '-') {
                jSONReaderM9994D1.mo10106g1();
                this.f7580j = true;
            }
            if (jSONReaderM9994D1.f7646d == '$') {
                jSONReaderM9994D1.mo10106g1();
                this.f7573c = true;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$l0 */
    public static final class C3809l0 extends JSONPath {

        /* renamed from: m */
        public static final C3809l0 f7581m = new C3809l0();

        public C3809l0() {
            super("$", new Feature[0]);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: I */
        public boolean mo9946I(Object obj) {
            return false;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: f */
        public boolean mo9956f(Object obj) {
            return false;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: z */
        public boolean mo9969z() {
            return true;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: L */
        public void mo9947L(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: M */
        public void mo9948M(Object obj, Object obj2, JSONReader.Feature... featureArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: P */
        public void mo9949P(Object obj, BiFunction biFunction) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: R */
        public void mo9951R(Object obj, int i11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: S */
        public void mo9952S(Object obj, long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: l */
        public Object mo9958l(JSONReader jSONReader) {
            if (jSONReader == null) {
                return null;
            }
            return jSONReader.mo10083Z1();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: t */
        public String mo9964t(JSONReader jSONReader) {
            return C3853d.m10462Z0(jSONReader.mo10083Z1());
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: h */
        public Object mo9957h(Object obj) {
            return obj;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$m */
    public static final class C3810m extends AbstractC3813n0 implements InterfaceC3798g {

        /* renamed from: a */
        public static final C3810m f7582a = new C3810m();

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (!(obj instanceof Map)) {
                throw new JSONException("TODO");
            }
            c3792d.f7531g = new JSONArray(((Map) obj).keySet());
            c3792d.f7532h = true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            if (jSONReader.mo10076X0()) {
                jSONReader.mo10106g1();
                JSONArray jSONArray = new JSONArray();
                while (!jSONReader.mo10143q1()) {
                    jSONArray.add(jSONReader.mo10132n2());
                    jSONReader.mo10137o3();
                }
                c3792d.f7531g = jSONArray;
                return;
            }
            throw new JSONException("TODO");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$m0 */
    public static final class C3811m0 extends AbstractC3813n0 {

        /* renamed from: a */
        public static final C3811m0 f7583a = new C3811m0();

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            if (c3792d.f7526b != null) {
                throw new JSONException("not support operation");
            }
            c3792d.f7531g = jSONReader.mo10083Z1();
            c3792d.f7532h = true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            c3792d.f7531g = c3792d2 == null ? c3792d.f7530f : c3792d2.f7530f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$n */
    public static final class C3812n extends AbstractC3813n0 implements InterfaceC3798g {

        /* renamed from: a */
        public static final C3812n f7584a = new C3812n();

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            if (c3792d.f7526b == null) {
                c3792d.f7530f = jSONReader.mo10083Z1();
                c3792d.f7532h = true;
            }
            mo9972c(c3792d);
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj == null) {
                return;
            }
            c3792d.f7531g = Integer.valueOf(obj instanceof Collection ? ((Collection) obj).size() : obj.getClass().isArray() ? Array.getLength(obj) : obj instanceof Map ? ((Map) obj).size() : obj instanceof String ? ((String) obj).length() : obj instanceof C3817p0 ? ((C3817p0) obj).f7588a.size() : 1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$n0 */
    public static abstract class AbstractC3813n0 {
        /* renamed from: a */
        public abstract void mo9971a(JSONReader jSONReader, C3792d c3792d);

        /* renamed from: c */
        public abstract void mo9972c(C3792d c3792d);

        /* renamed from: d */
        public boolean mo9973d(C3792d c3792d) {
            throw new JSONException("UnsupportedOperation " + getClass());
        }

        /* renamed from: e */
        public void mo9974e(C3792d c3792d, Object obj) {
            throw new JSONException("UnsupportedOperation " + getClass());
        }

        /* renamed from: f */
        public void mo9975f(C3792d c3792d, BiFunction biFunction) {
            throw new JSONException("UnsupportedOperation " + getClass());
        }

        /* renamed from: b */
        public boolean mo9979b(C3792d c3792d) {
            mo9972c(c3792d);
            if (c3792d.f7531g != null) {
                return true;
            }
            return false;
        }

        /* renamed from: g */
        public void mo9982g(C3792d c3792d, int i11) {
            mo9974e(c3792d, Integer.valueOf(i11));
        }

        /* renamed from: h */
        public void mo9983h(C3792d c3792d, long j11) {
            mo9974e(c3792d, Long.valueOf(j11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$o */
    public static final class C3814o extends AbstractC3813n0 implements InterfaceC3798g {

        /* renamed from: a */
        public static final C3814o f7585a = new C3814o();

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj == null) {
                return;
            }
            Object obj2 = null;
            if (obj instanceof Collection) {
                for (Object obj3 : (Collection) obj) {
                    if (obj3 != null && (obj2 == null || C4271s0.m11188d(obj2, obj3) < 0)) {
                        obj2 = obj3;
                    }
                }
            } else if (obj instanceof Object[]) {
                for (Object obj4 : (Object[]) obj) {
                    if (obj4 != null && (obj2 == null || C4271s0.m11188d(obj2, obj4) < 0)) {
                        obj2 = obj4;
                    }
                }
            } else {
                if (!(obj instanceof C3817p0)) {
                    throw new UnsupportedOperationException();
                }
                for (Object obj5 : ((C3817p0) obj).f7588a) {
                    if (obj5 != null && (obj2 == null || C4271s0.m11188d(obj2, obj5) < 0)) {
                        obj2 = obj5;
                    }
                }
            }
            c3792d.f7531g = obj2;
            c3792d.f7532h = true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            mo9972c(c3792d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$o0 */
    public static final class C3815o0 extends AbstractC3813n0 {

        /* renamed from: a */
        public static final C3815o0 f7586a = new C3815o0();

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            c3792d.f7531g = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            c3792d.f7531g = jSONReader.mo10083Z1();
            c3792d.f7532h = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$p */
    public static final class C3816p extends AbstractC3813n0 implements InterfaceC3798g {

        /* renamed from: a */
        public static final C3816p f7587a = new C3816p();

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj == null) {
                return;
            }
            Object obj2 = null;
            if (obj instanceof Collection) {
                for (Object obj3 : (Collection) obj) {
                    if (obj3 != null && (obj2 == null || C4271s0.m11188d(obj2, obj3) > 0)) {
                        obj2 = obj3;
                    }
                }
            } else if (obj instanceof Object[]) {
                for (Object obj4 : (Object[]) obj) {
                    if (obj4 != null && (obj2 == null || C4271s0.m11188d(obj2, obj4) > 0)) {
                        obj2 = obj4;
                    }
                }
            } else {
                if (!(obj instanceof C3817p0)) {
                    throw new UnsupportedOperationException();
                }
                for (Object obj5 : ((C3817p0) obj).f7588a) {
                    if (obj5 != null && (obj2 == null || C4271s0.m11188d(obj2, obj5) > 0)) {
                        obj2 = obj5;
                    }
                }
            }
            c3792d.f7531g = obj2;
            c3792d.f7532h = true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            mo9972c(c3792d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$q */
    public static final class C3818q extends AbstractC3813n0 {

        /* renamed from: a */
        public final int[] f7589a;

        /* JADX WARN: Code restructure failed: missing block: B:63:0x00db, code lost:
        
            r6.f7531g = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00dd, code lost:
        
            return;
         */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00ad  */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            Object objMo10101e3;
            C3792d c3792d2 = c3792d.f7526b;
            if (c3792d2 != null && (c3792d2.f7527c instanceof C3794e) && c3792d.f7528d == null) {
                mo9972c(c3792d);
                return;
            }
            int i11 = 0;
            if (jSONReader.mo10062S0()) {
                JSONArray jSONArray = new JSONArray();
                int iMo10141p3 = jSONReader.mo10141p3();
                while (i11 < iMo10141p3) {
                    if (Arrays.binarySearch(this.f7589a, i11) >= 0) {
                        jSONArray.add(jSONReader.mo10083Z1());
                    } else {
                        jSONReader.mo10137o3();
                    }
                    i11++;
                }
                c3792d.f7531g = jSONArray;
                return;
            }
            JSONArray jSONArray2 = new JSONArray();
            jSONReader.mo10106g1();
            while (true) {
                char c11 = jSONReader.f7646d;
                if (c11 != 26) {
                    if (c11 == ']') {
                        jSONReader.mo10106g1();
                    } else {
                        if (Arrays.binarySearch(this.f7589a, i11) >= 0) {
                            char c12 = jSONReader.f7646d;
                            if (c12 == '\"' || c12 == '\'') {
                                objMo10101e3 = jSONReader.mo10101e3();
                            } else if (c12 == '+') {
                                jSONReader.mo10081Y2();
                                objMo10101e3 = jSONReader.m10026A0();
                            } else if (c12 == '[') {
                                objMo10101e3 = jSONReader.mo10087a2();
                            } else if (c12 == 'f') {
                                objMo10101e3 = Boolean.valueOf(jSONReader.mo10117j2());
                            } else if (c12 == 'n') {
                                jSONReader.mo10069U2();
                                objMo10101e3 = null;
                            } else if (c12 != 't') {
                                if (c12 != '{') {
                                    if (c12 != '-' && c12 != '.') {
                                        switch (c12) {
                                            case '0':
                                            case '1':
                                            case '2':
                                            case '3':
                                            case '4':
                                            case '5':
                                            case '6':
                                            case '7':
                                            case '8':
                                            case '9':
                                                break;
                                            default:
                                                throw new JSONException("TODO : " + jSONReader.f7646d);
                                        }
                                    }
                                    jSONReader.mo10081Y2();
                                    objMo10101e3 = jSONReader.m10026A0();
                                } else {
                                    objMo10101e3 = jSONReader.mo10084Z2();
                                }
                            }
                            jSONArray2.add(objMo10101e3);
                        } else {
                            jSONReader.mo10137o3();
                            if (jSONReader.f7646d == ',') {
                                jSONReader.mo10106g1();
                            }
                        }
                        i11++;
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0094  */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9972c(C3792d c3792d) {
            Object obj;
            C3792d c3792d2 = c3792d.f7526b;
            Object obj2 = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            JSONArray jSONArray = new JSONArray();
            if (obj2 instanceof C3817p0) {
                Iterator it = ((C3817p0) obj2).f7588a.iterator();
                while (it.hasNext()) {
                    c3792d.f7531g = it.next();
                    C3792d c3792d3 = c3792d;
                    C3792d c3792d4 = new C3792d(c3792d.f7525a, c3792d3, c3792d.f7527c, c3792d.f7528d, c3792d.f7529e);
                    mo9972c(c3792d4);
                    Object obj3 = c3792d4.f7531g;
                    if (obj3 instanceof Collection) {
                        jSONArray.addAll((Collection) obj3);
                    } else {
                        jSONArray.add(obj3);
                    }
                    c3792d = c3792d3;
                }
                c3792d.f7531g = jSONArray;
                return;
            }
            for (int i11 : this.f7589a) {
                if (obj2 instanceof List) {
                    List list = (List) obj2;
                    if (i11 < 0) {
                        int size = list.size() + i11;
                        if (size >= 0) {
                            obj = list.get(size);
                            if (obj instanceof Collection) {
                            }
                        }
                    } else if (i11 < list.size()) {
                        obj = list.get(i11);
                        if (obj instanceof Collection) {
                            jSONArray.add(obj);
                        } else {
                            jSONArray.addAll((Collection) obj);
                        }
                    }
                } else if (obj2 instanceof Object[]) {
                    Object[] objArr = (Object[]) obj2;
                    if (i11 < 0) {
                        int length = objArr.length + i11;
                        if (length >= 0) {
                            obj = objArr[length];
                            if (obj instanceof Collection) {
                            }
                        }
                    } else if (i11 < objArr.length) {
                        obj = objArr[i11];
                        if (obj instanceof Collection) {
                        }
                    }
                }
            }
            c3792d.f7531g = jSONArray;
        }

        public C3818q(int[] iArr) {
            this.f7589a = iArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$q0 */
    public static final class C3819q0 extends JSONPath {

        /* renamed from: m */
        public final long f7590m;

        /* renamed from: n */
        public final String f7591n;

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: I */
        public boolean mo9946I(Object obj) {
            AbstractC4030k abstractC4030kMo9762k;
            if (obj == null) {
                return false;
            }
            if (obj instanceof Map) {
                return ((Map) obj).remove(this.f7591n) != null;
            }
            InterfaceC4144u3 interfaceC4144u3M10675p = m9966w().m10191q().m10675p(obj.getClass());
            if (interfaceC4144u3M10675p == null || (abstractC4030kMo9762k = interfaceC4144u3M10675p.mo9762k(this.f7590m)) == null) {
                return false;
            }
            try {
                abstractC4030kMo9762k.mo10691i(obj, null);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: z */
        public boolean mo9969z() {
            return true;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: L */
        public void mo9947L(Object obj, Object obj2) {
            Class<?> cls;
            Class<?> cls2;
            Function functionM10678s;
            if (obj instanceof Map) {
                ((Map) obj).put(this.f7591n, obj2);
                return;
            }
            ObjectReaderProvider objectReaderProviderM10191q = m9966w().m10191q();
            InterfaceC4144u3 interfaceC4144u3M10675p = objectReaderProviderM10191q.m10675p(obj.getClass());
            AbstractC4030k abstractC4030kMo9762k = interfaceC4144u3M10675p.mo9762k(this.f7590m);
            if (abstractC4030kMo9762k == null) {
                if (interfaceC4144u3M10675p instanceof AbstractC3955d5) {
                    ((AbstractC3955d5) interfaceC4144u3M10675p).m10775c(obj, this.f7591n, obj2);
                }
            } else {
                if (obj2 != null && (cls = obj2.getClass()) != (cls2 = abstractC4030kMo9762k.f8271c) && (functionM10678s = objectReaderProviderM10191q.m10678s(cls, cls2)) != null) {
                    obj2 = functionM10678s.apply(obj2);
                }
                abstractC4030kMo9762k.mo10691i(obj, obj2);
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: M */
        public void mo9948M(Object obj, Object obj2, JSONReader.Feature... featureArr) {
            Class<?> cls;
            Class<?> cls2;
            Function functionM10678s;
            if (!(obj instanceof Map)) {
                ObjectReaderProvider objectReaderProviderM10191q = m9966w().m10191q();
                AbstractC4030k abstractC4030kMo9762k = objectReaderProviderM10191q.m10675p(obj.getClass()).mo9762k(this.f7590m);
                if (obj2 != null && (cls = obj2.getClass()) != (cls2 = abstractC4030kMo9762k.f8271c) && (functionM10678s = objectReaderProviderM10191q.m10678s(cls, cls2)) != null) {
                    obj2 = functionM10678s.apply(obj2);
                }
                abstractC4030kMo9762k.mo10691i(obj, obj2);
                return;
            }
            Map map = (Map) obj;
            Object objPut = map.put(this.f7591n, obj2);
            if (objPut != null) {
                for (JSONReader.Feature feature : featureArr) {
                    if (feature == JSONReader.Feature.DuplicateKeyValueAsArray) {
                        if (!(objPut instanceof Collection)) {
                            map.put(this.f7591n, JSONArray.m9907of(objPut, obj2));
                            return;
                        } else {
                            ((Collection) objPut).add(obj2);
                            map.put(this.f7591n, obj2);
                            return;
                        }
                    }
                }
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: P */
        public void mo9949P(Object obj, BiFunction biFunction) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                Object obj2 = map.get(this.f7591n);
                if (obj2 != null || map.containsKey(this.f7591n)) {
                    map.put(this.f7591n, biFunction.apply(map, obj2));
                    return;
                }
                return;
            }
            Class<?> cls = obj.getClass();
            if (this.f7499a == null) {
                this.f7499a = C3885l.m10600d();
            }
            AbstractC4030k abstractC4030kMo9762k = this.f7499a.f7683t.m10675p(cls).mo9762k(this.f7590m);
            if (this.f7500b == null) {
                this.f7500b = C3885l.m10606j();
            }
            AbstractC40927e abstractC40927eMo9784N = this.f7500b.f7708a.m166026g(cls).mo9784N(this.f7590m);
            if (abstractC4030kMo9762k == null || abstractC40927eMo9784N == null) {
                return;
            }
            abstractC4030kMo9762k.mo10691i(obj, biFunction.apply(obj, abstractC40927eMo9784N.mo165991a(obj)));
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: R */
        public void mo9951R(Object obj, int i11) {
            if (obj instanceof Map) {
                ((Map) obj).put(this.f7591n, Integer.valueOf(i11));
            } else {
                m9966w().m10191q().m10675p(obj.getClass()).mo9771x(obj, this.f7591n, this.f7590m, i11);
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: S */
        public void mo9952S(Object obj, long j11) {
            if (obj instanceof Map) {
                ((Map) obj).put(this.f7591n, Long.valueOf(j11));
            } else {
                m9966w().m10191q().m10675p(obj.getClass()).mo9769v(obj, this.f7591n, this.f7590m, j11);
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: f */
        public boolean mo9956f(Object obj) {
            AbstractC40927e abstractC40927eMo9784N;
            if (obj instanceof Map) {
                return ((Map) obj).containsKey(this.f7591n);
            }
            InterfaceC41010o2 interfaceC41010o2M166026g = m9967x().m10365q().m166026g(obj.getClass());
            return (interfaceC41010o2M166026g == null || (abstractC40927eMo9784N = interfaceC41010o2M166026g.mo9784N(this.f7590m)) == null || abstractC40927eMo9784N.mo165991a(obj) == null) ? false : true;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: h */
        public Object mo9957h(Object obj) {
            AbstractC40927e abstractC40927eMo9784N;
            Object objMo165991a;
            Long lValueOf = null;
            if (obj instanceof Map) {
                Map map = (Map) obj;
                objMo165991a = map.get(this.f7591n);
                if (objMo165991a == null) {
                    boolean zM11265k = C4281z.m11265k(this.f7591n);
                    Iterator it = map.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        if ((key instanceof Enum) && ((Enum) key).name().equals(this.f7591n)) {
                            objMo165991a = entry.getValue();
                            break;
                        }
                        if (key instanceof Long) {
                            if (lValueOf == null && zM11265k) {
                                lValueOf = Long.valueOf(Long.parseLong(this.f7591n));
                            }
                            if (key.equals(lValueOf)) {
                                objMo165991a = entry.getValue();
                                break;
                            }
                        }
                    }
                }
            } else {
                InterfaceC41010o2 interfaceC41010o2M10361m = m9967x().m10361m(obj.getClass());
                if (interfaceC41010o2M10361m == null || (abstractC40927eMo9784N = interfaceC41010o2M10361m.mo9784N(this.f7590m)) == null) {
                    return null;
                }
                objMo165991a = abstractC40927eMo9784N.mo165991a(obj);
            }
            return (this.f7502d & Feature.AlwaysReturnList.mask) != 0 ? objMo165991a == null ? new JSONArray() : JSONArray.m9906of(objMo165991a) : objMo165991a;
        }

        public C3819q0(String str, C3795e0 c3795e0, Feature... featureArr) {
            super(str, featureArr);
            this.f7591n = c3795e0.f7549a;
            this.f7590m = c3795e0.f7550b;
        }

        /* JADX WARN: Removed duplicated region for block: B:60:0x00c0  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x00ce  */
        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object mo9958l(JSONReader jSONReader) {
            Object objMo10101e3 = null;
            if (jSONReader.mo10062S0()) {
                if (jSONReader.mo10076X0()) {
                    jSONReader.mo10146r1();
                    while (!jSONReader.mo10143q1()) {
                        long jMo10136o2 = jSONReader.mo10136o2();
                        if (jMo10136o2 != 0) {
                            if (jMo10136o2 != this.f7590m && !jSONReader.mo10076X0() && !jSONReader.mo10049L0()) {
                                jSONReader.mo10137o3();
                            } else {
                                if (jSONReader.mo10073W0()) {
                                    return jSONReader.mo10075W2();
                                }
                                throw new JSONException("TODO");
                            }
                        }
                    }
                }
                if ((this.f7502d & Feature.AlwaysReturnList.mask) == 0) {
                    return null;
                }
                return new JSONArray();
            }
            if (jSONReader.mo10146r1()) {
                while (!jSONReader.mo10143q1()) {
                    if (jSONReader.mo10136o2() == this.f7590m) {
                        char c11 = jSONReader.f7646d;
                        if (c11 != '\"' && c11 != '\'') {
                            if (c11 != '+' && c11 != '-') {
                                if (c11 != '[') {
                                    if (c11 != 'f') {
                                        if (c11 != 'n') {
                                            if (c11 != 't') {
                                                if (c11 != '{') {
                                                    switch (c11) {
                                                        case '0':
                                                        case '1':
                                                        case '2':
                                                        case '3':
                                                        case '4':
                                                        case '5':
                                                        case '6':
                                                        case '7':
                                                        case '8':
                                                        case '9':
                                                            break;
                                                        default:
                                                            throw new JSONException("TODO : " + jSONReader.f7646d);
                                                    }
                                                } else {
                                                    objMo10101e3 = jSONReader.mo10084Z2();
                                                }
                                            }
                                        } else {
                                            jSONReader.mo10069U2();
                                        }
                                    } else {
                                        objMo10101e3 = Boolean.valueOf(jSONReader.mo10117j2());
                                    }
                                } else {
                                    objMo10101e3 = jSONReader.mo10087a2();
                                }
                            } else {
                                objMo10101e3 = jSONReader.mo10075W2();
                            }
                        } else {
                            objMo10101e3 = jSONReader.mo10101e3();
                        }
                        if ((this.f7502d & Feature.AlwaysReturnList.mask) != 0) {
                            if (objMo10101e3 == null) {
                                return new JSONArray();
                            }
                            return JSONArray.m9906of(objMo10101e3);
                        }
                        return objMo10101e3;
                    }
                    jSONReader.mo10137o3();
                }
            }
            if ((this.f7502d & Feature.AlwaysReturnList.mask) == 0) {
                return null;
            }
            return new JSONArray();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: o */
        public void mo9959o(JSONReader jSONReader, InterfaceC3996ga interfaceC3996ga) {
            if (jSONReader.mo10146r1()) {
                while (jSONReader.f7646d != '}') {
                    if (jSONReader.mo10136o2() == this.f7590m) {
                        char c11 = jSONReader.f7646d;
                        if (c11 != '\"' && c11 != '\'') {
                            if (c11 != '+' && c11 != '-') {
                                if (c11 != '[') {
                                    if (c11 != 'f') {
                                        if (c11 != 'n') {
                                            if (c11 != 't') {
                                                if (c11 != '{') {
                                                    switch (c11) {
                                                        case '0':
                                                        case '1':
                                                        case '2':
                                                        case '3':
                                                        case '4':
                                                        case '5':
                                                        case '6':
                                                        case '7':
                                                        case '8':
                                                        case '9':
                                                            break;
                                                        default:
                                                            throw new JSONException("TODO : " + jSONReader.f7646d);
                                                    }
                                                } else {
                                                    interfaceC3996ga.mo10827d(jSONReader.mo10084Z2());
                                                    return;
                                                }
                                            }
                                        } else {
                                            jSONReader.mo10069U2();
                                            interfaceC3996ga.mo10825b();
                                            return;
                                        }
                                    }
                                    interfaceC3996ga.mo10824a(jSONReader.mo10117j2());
                                    return;
                                }
                                interfaceC3996ga.mo10826c(jSONReader.mo10087a2());
                                return;
                            }
                            jSONReader.mo10078X2(interfaceC3996ga, true);
                            return;
                        }
                        jSONReader.mo10104f3(interfaceC3996ga, true);
                        return;
                    }
                    jSONReader.mo10137o3();
                }
                interfaceC3996ga.mo10825b();
                return;
            }
            interfaceC3996ga.mo10825b();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: q */
        public int mo9961q(JSONReader jSONReader) {
            if (jSONReader.mo10146r1()) {
                while (jSONReader.f7646d != '}') {
                    if (jSONReader.mo10136o2() == this.f7590m) {
                        char c11 = jSONReader.f7646d;
                        if (c11 != '\"' && c11 != '\'') {
                            if (c11 != '+' && c11 != '-') {
                                if (c11 != ']') {
                                    if (c11 != 'f') {
                                        if (c11 != 'n') {
                                            if (c11 != 't') {
                                                switch (c11) {
                                                    case '0':
                                                    case '1':
                                                    case '2':
                                                    case '3':
                                                    case '4':
                                                    case '5':
                                                    case '6':
                                                    case '7':
                                                    case '8':
                                                    case '9':
                                                        break;
                                                    default:
                                                        throw new JSONException("TODO : " + jSONReader.f7646d);
                                                }
                                            }
                                        } else {
                                            jSONReader.mo10069U2();
                                            jSONReader.f7650h = true;
                                            return 0;
                                        }
                                    }
                                    return jSONReader.mo10117j2() ? 1 : 0;
                                }
                                jSONReader.mo10106g1();
                            }
                            return jSONReader.mo10167x2();
                        }
                        return Integer.parseInt(jSONReader.mo10101e3());
                    }
                    jSONReader.mo10137o3();
                }
                jSONReader.f7650h = true;
                return 0;
            }
            jSONReader.f7650h = true;
            return 0;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: s */
        public long mo9963s(JSONReader jSONReader) {
            if (jSONReader.mo10146r1()) {
                while (jSONReader.f7646d != '}') {
                    if (jSONReader.mo10136o2() == this.f7590m) {
                        char c11 = jSONReader.f7646d;
                        if (c11 != '\"' && c11 != '\'') {
                            if (c11 != '+' && c11 != '-') {
                                if (c11 != '[') {
                                    if (c11 != ']') {
                                        if (c11 != 'f') {
                                            if (c11 != 'n') {
                                                if (c11 != 't') {
                                                    if (c11 != '{') {
                                                        switch (c11) {
                                                            case '0':
                                                            case '1':
                                                            case '2':
                                                            case '3':
                                                            case '4':
                                                            case '5':
                                                            case '6':
                                                            case '7':
                                                            case '8':
                                                            case '9':
                                                                break;
                                                            default:
                                                                throw new JSONException("TODO : " + jSONReader.f7646d);
                                                        }
                                                    }
                                                }
                                            } else {
                                                jSONReader.mo10069U2();
                                                jSONReader.f7650h = true;
                                                return 0L;
                                            }
                                        }
                                        if (!jSONReader.mo10117j2()) {
                                            return 0L;
                                        }
                                        return 1L;
                                    }
                                    jSONReader.mo10106g1();
                                }
                                return jSONReader.m10155t3(jSONReader.mo10084Z2());
                            }
                            return jSONReader.mo10172z2();
                        }
                        return Long.parseLong(jSONReader.mo10101e3());
                    }
                    jSONReader.mo10137o3();
                }
                jSONReader.f7650h = true;
                return 0L;
            }
            jSONReader.f7650h = true;
            return 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0083  */
        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: t */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String mo9964t(JSONReader jSONReader) {
            boolean z11;
            Object objMo10101e3 = null;
            if (jSONReader.mo10146r1()) {
                while (jSONReader.f7646d != '}') {
                    if (jSONReader.mo10136o2() == this.f7590m) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    char c11 = jSONReader.f7646d;
                    if (!z11 && c11 != '{' && c11 != '[') {
                        jSONReader.mo10137o3();
                    } else {
                        if (c11 != '\"' && c11 != '\'') {
                            if (c11 != '+' && c11 != '-') {
                                if (c11 != '[') {
                                    if (c11 != 'f') {
                                        if (c11 != 'n') {
                                            if (c11 != 't') {
                                                if (c11 != '{') {
                                                    switch (c11) {
                                                        case '0':
                                                        case '1':
                                                        case '2':
                                                        case '3':
                                                        case '4':
                                                        case '5':
                                                        case '6':
                                                        case '7':
                                                        case '8':
                                                        case '9':
                                                            break;
                                                        default:
                                                            throw new JSONException("TODO : " + jSONReader.f7646d);
                                                    }
                                                } else {
                                                    objMo10101e3 = jSONReader.mo10084Z2();
                                                }
                                            }
                                        } else {
                                            jSONReader.mo10069U2();
                                        }
                                    } else {
                                        objMo10101e3 = Boolean.valueOf(jSONReader.mo10117j2());
                                    }
                                } else {
                                    objMo10101e3 = jSONReader.mo10087a2();
                                }
                            } else {
                                objMo10101e3 = jSONReader.mo10075W2();
                            }
                        } else {
                            objMo10101e3 = jSONReader.mo10101e3();
                        }
                        return C3853d.m10462Z0(objMo10101e3);
                    }
                }
                jSONReader.mo10106g1();
            }
            return null;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: u */
        public void mo9965u(JSONReader jSONReader, InterfaceC3996ga interfaceC3996ga) {
            if (jSONReader.mo10146r1()) {
                while (jSONReader.f7646d != '}') {
                    if (jSONReader.mo10136o2() == this.f7590m) {
                        char c11 = jSONReader.f7646d;
                        if (c11 != '\"' && c11 != '\'') {
                            if (c11 != '+' && c11 != '-') {
                                if (c11 != '[') {
                                    if (c11 != ']') {
                                        if (c11 != 'f') {
                                            if (c11 != 'n') {
                                                if (c11 != 't') {
                                                    if (c11 != '{') {
                                                        switch (c11) {
                                                            case '0':
                                                            case '1':
                                                            case '2':
                                                            case '3':
                                                            case '4':
                                                            case '5':
                                                            case '6':
                                                            case '7':
                                                            case '8':
                                                            case '9':
                                                                break;
                                                            default:
                                                                throw new JSONException("TODO : " + jSONReader.f7646d);
                                                        }
                                                    } else {
                                                        interfaceC3996ga.mo10827d(jSONReader.mo10084Z2());
                                                        return;
                                                    }
                                                }
                                            } else {
                                                jSONReader.mo10069U2();
                                                interfaceC3996ga.mo10825b();
                                                return;
                                            }
                                        }
                                        interfaceC3996ga.mo10824a(jSONReader.mo10117j2());
                                        return;
                                    }
                                    jSONReader.mo10106g1();
                                } else {
                                    interfaceC3996ga.mo10826c(jSONReader.mo10087a2());
                                    return;
                                }
                            }
                            jSONReader.mo10078X2(interfaceC3996ga, false);
                            return;
                        }
                        jSONReader.mo10104f3(interfaceC3996ga, false);
                        return;
                    }
                    jSONReader.mo10137o3();
                }
                interfaceC3996ga.mo10825b();
                return;
            }
            interfaceC3996ga.mo10825b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$r */
    public static final class C3820r extends AbstractC3813n0 {

        /* renamed from: a */
        public final String[] f7592a;

        /* renamed from: b */
        public final long[] f7593b;

        /* renamed from: c */
        public final Set<String> f7594c = new HashSet();

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0010, code lost:
        
            if ((r0 instanceof com.alibaba.fastjson2.JSONPath.C3818q) == false) goto L12;
         */
        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            if (c3792d2 != null) {
                if (!c3792d2.f7532h) {
                    AbstractC3813n0 abstractC3813n0 = c3792d2.f7527c;
                    if (!(abstractC3813n0 instanceof AbstractC3800h)) {
                    }
                }
                mo9972c(c3792d);
                return;
            }
            Object objMo10083Z1 = jSONReader.mo10083Z1();
            int i11 = 0;
            if (objMo10083Z1 instanceof Map) {
                Map map = (Map) objMo10083Z1;
                JSONArray jSONArray = new JSONArray(this.f7592a.length);
                String[] strArr = this.f7592a;
                int length = strArr.length;
                while (i11 < length) {
                    jSONArray.add(map.get(strArr[i11]));
                    i11++;
                }
                c3792d.f7531g = jSONArray;
                return;
            }
            if (objMo10083Z1 instanceof Collection) {
                c3792d.f7531g = objMo10083Z1;
                return;
            }
            InterfaceC41010o2 interfaceC41010o2M166026g = c3792d.f7525a.m9967x().m10365q().m166026g(objMo10083Z1.getClass());
            JSONArray jSONArray2 = new JSONArray(this.f7592a.length);
            while (i11 < this.f7592a.length) {
                AbstractC40927e abstractC40927eMo9784N = interfaceC41010o2M166026g.mo9784N(this.f7593b[i11]);
                jSONArray2.add(abstractC40927eMo9784N != null ? abstractC40927eMo9784N.mo165991a(objMo10083Z1) : null);
                i11++;
            }
            c3792d.f7531g = jSONArray2;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            int i11 = 0;
            if (obj instanceof Map) {
                Map map = (Map) obj;
                JSONArray jSONArray = new JSONArray(this.f7592a.length);
                String[] strArr = this.f7592a;
                int length = strArr.length;
                while (i11 < length) {
                    jSONArray.add(map.get(strArr[i11]));
                    i11++;
                }
                c3792d.f7531g = jSONArray;
                return;
            }
            if (obj instanceof Collection) {
                c3792d.f7531g = obj;
                return;
            }
            InterfaceC41010o2 interfaceC41010o2M166026g = c3792d.f7525a.m9967x().m10365q().m166026g(obj.getClass());
            JSONArray jSONArray2 = new JSONArray(this.f7592a.length);
            while (i11 < this.f7592a.length) {
                AbstractC40927e abstractC40927eMo9784N = interfaceC41010o2M166026g.mo9784N(this.f7593b[i11]);
                jSONArray2.add(abstractC40927eMo9784N != null ? abstractC40927eMo9784N.mo165991a(obj) : null);
                i11++;
            }
            c3792d.f7531g = jSONArray2;
        }

        public C3820r(String[] strArr) {
            this.f7592a = strArr;
            this.f7593b = new long[strArr.length];
            for (int i11 = 0; i11 < strArr.length; i11++) {
                this.f7593b[i11] = C4279x.m11246a(strArr[i11]);
                this.f7594c.add(strArr[i11]);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$r0 */
    public static final class C3821r0 extends JSONPath {

        /* renamed from: m */
        public final AbstractC3813n0 f7595m;

        /* renamed from: n */
        public final boolean f7596n;

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: I */
        public boolean mo9946I(Object obj) {
            C3792d c3792d = new C3792d(this, null, this.f7595m, null, 0L);
            c3792d.f7530f = obj;
            return this.f7595m.mo9973d(c3792d);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: L */
        public void mo9947L(Object obj, Object obj2) {
            C3792d c3792d = new C3792d(this, null, this.f7595m, null, 0L);
            c3792d.f7530f = obj;
            this.f7595m.mo9974e(c3792d, obj2);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: M */
        public void mo9948M(Object obj, Object obj2, JSONReader.Feature... featureArr) {
            C3792d c3792d = new C3792d(this, null, this.f7595m, null, 0L);
            c3792d.f7530f = obj;
            this.f7595m.mo9974e(c3792d, obj2);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: P */
        public void mo9949P(Object obj, BiFunction biFunction) {
            C3792d c3792d = new C3792d(this, null, this.f7595m, null, 0L);
            c3792d.f7530f = obj;
            this.f7595m.mo9975f(c3792d, biFunction);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: R */
        public void mo9951R(Object obj, int i11) {
            C3792d c3792d = new C3792d(this, null, this.f7595m, null, 0L);
            c3792d.f7530f = obj;
            this.f7595m.mo9982g(c3792d, i11);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: S */
        public void mo9952S(Object obj, long j11) {
            C3792d c3792d = new C3792d(this, null, this.f7595m, null, 0L);
            c3792d.f7530f = obj;
            this.f7595m.mo9983h(c3792d, j11);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: f */
        public boolean mo9956f(Object obj) {
            C3792d c3792d = new C3792d(this, null, this.f7595m, null, 0L);
            c3792d.f7530f = obj;
            return this.f7595m.mo9979b(c3792d);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: h */
        public Object mo9957h(Object obj) {
            C3792d c3792d = new C3792d(this, null, this.f7595m, null, 0L);
            c3792d.f7530f = obj;
            this.f7595m.mo9972c(c3792d);
            return c3792d.f7531g;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: l */
        public Object mo9958l(JSONReader jSONReader) {
            C3792d c3792d = new C3792d(this, null, this.f7595m, null, 0L);
            AbstractC3813n0 abstractC3813n0 = this.f7595m;
            if (abstractC3813n0 instanceof InterfaceC3798g) {
                c3792d.f7530f = jSONReader.mo10083Z1();
                this.f7595m.mo9972c(c3792d);
            } else {
                abstractC3813n0.mo9971a(jSONReader, c3792d);
            }
            return c3792d.f7531g;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: t */
        public String mo9964t(JSONReader jSONReader) {
            C3792d c3792d = new C3792d(this, null, this.f7595m, null, 0L);
            this.f7595m.mo9971a(jSONReader, c3792d);
            return C3853d.m10462Z0(c3792d.f7531g);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: z */
        public boolean mo9969z() {
            return this.f7596n;
        }

        public C3821r0(AbstractC3813n0 abstractC3813n0, String str, Feature... featureArr) {
            boolean z11;
            super(str, featureArr);
            this.f7595m = abstractC3813n0;
            if (!(abstractC3813n0 instanceof C3806k) && !(abstractC3813n0 instanceof C3795e0)) {
                z11 = false;
            } else {
                z11 = true;
            }
            this.f7596n = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$s */
    public static final class C3822s extends JSONPath {

        /* renamed from: m */
        public final List<AbstractC3813n0> f7597m;

        /* renamed from: n */
        public final boolean f7598n;

        public /* synthetic */ C3822s(String str, List list, Feature[] featureArr, C3786a c3786a) {
            this(str, list, featureArr);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: M */
        public void mo9948M(Object obj, Object obj2, JSONReader.Feature... featureArr) {
            long j11 = 0;
            for (JSONReader.Feature feature : featureArr) {
                j11 |= feature.mask;
            }
            int size = this.f7597m.size();
            C3792d c3792d = null;
            int i11 = 0;
            while (true) {
                int i12 = size - 1;
                if (i11 >= i12) {
                    C3792d c3792d2 = new C3792d(this, c3792d, this.f7597m.get(0), null, j11);
                    c3792d2.f7530f = obj;
                    this.f7597m.get(i12).mo9974e(c3792d2, obj2);
                    return;
                }
                AbstractC3813n0 abstractC3813n0 = this.f7597m.get(i11);
                int i13 = i11 + 1;
                C3792d c3792d3 = new C3792d(this, c3792d, abstractC3813n0, i13 < size ? this.f7597m.get(i13) : null, j11);
                if (i11 == 0) {
                    c3792d3.f7530f = obj;
                }
                abstractC3813n0.mo9972c(c3792d3);
                i11 = i13;
                c3792d = c3792d3;
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: l */
        public Object mo9958l(JSONReader jSONReader) {
            int size;
            C3822s c3822s;
            if (jSONReader == null || (size = this.f7597m.size()) == 0) {
                return null;
            }
            int i11 = 0;
            C3792d c3792d = null;
            boolean z11 = false;
            while (true) {
                if (i11 >= size) {
                    c3822s = this;
                    break;
                }
                AbstractC3813n0 abstractC3813n0 = this.f7597m.get(i11);
                i11++;
                c3822s = this;
                C3792d c3792d2 = new C3792d(c3822s, c3792d, abstractC3813n0, i11 < size ? this.f7597m.get(i11) : null, 0L);
                if (z11) {
                    abstractC3813n0.mo9972c(c3792d2);
                } else {
                    abstractC3813n0.mo9971a(jSONReader, c3792d2);
                }
                if (c3792d2.f7532h) {
                    if (c3792d2.f7531g == null) {
                        c3792d = c3792d2;
                        break;
                    }
                    z11 = true;
                }
                c3792d = c3792d2;
            }
            Object obj = c3792d.f7531g;
            if (obj instanceof C3817p0) {
                obj = ((C3817p0) obj).f7588a;
            }
            return (c3822s.f7502d & Feature.AlwaysReturnList.mask) != 0 ? obj == null ? new JSONArray() : !(obj instanceof List) ? JSONArray.m9906of(obj) : obj : obj;
        }

        public C3822s(String str, List<AbstractC3813n0> list, Feature... featureArr) {
            super(str, featureArr);
            this.f7597m = list;
            int size = list.size();
            boolean z11 = false;
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    z11 = true;
                    break;
                }
                AbstractC3813n0 abstractC3813n0 = list.get(i11);
                if (!(abstractC3813n0 instanceof C3806k) && !(abstractC3813n0 instanceof C3795e0)) {
                    break;
                } else {
                    i11++;
                }
            }
            this.f7598n = z11;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: I */
        public boolean mo9946I(Object obj) {
            int size = this.f7597m.size();
            if (size == 0) {
                return false;
            }
            C3792d c3792d = null;
            int i11 = 0;
            while (i11 < size) {
                AbstractC3813n0 abstractC3813n0 = this.f7597m.get(i11);
                int i12 = i11 + 1;
                C3792d c3792d2 = new C3792d(this, c3792d, abstractC3813n0, i12 < size ? this.f7597m.get(i12) : null, 0L);
                if (i11 == 0) {
                    c3792d2.f7530f = obj;
                }
                if (i11 == size - 1) {
                    return abstractC3813n0.mo9973d(c3792d2);
                }
                abstractC3813n0.mo9972c(c3792d2);
                if (c3792d2.f7531g == null) {
                    return false;
                }
                c3792d = c3792d2;
                i11 = i12;
            }
            return false;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: L */
        public void mo9947L(Object obj, Object obj2) {
            Object jSONObject;
            AbstractC4030k abstractC4030kMo9762k;
            int size = this.f7597m.size();
            C3792d c3792d = null;
            int i11 = 0;
            while (true) {
                int i12 = size - 1;
                if (i11 >= i12) {
                    C3792d c3792d2 = new C3792d(this, c3792d, this.f7597m.get(0), null, 0L);
                    c3792d2.f7530f = obj;
                    this.f7597m.get(i12).mo9974e(c3792d2, obj2);
                    return;
                }
                AbstractC3813n0 abstractC3813n0 = this.f7597m.get(i11);
                int i13 = i11 + 1;
                AbstractC3813n0 abstractC3813n02 = i13 < size ? this.f7597m.get(i13) : null;
                C3792d c3792d3 = new C3792d(this, c3792d, abstractC3813n0, abstractC3813n02, 0L);
                if (i11 == 0) {
                    c3792d3.f7530f = obj;
                }
                abstractC3813n0.mo9972c(c3792d3);
                if (c3792d3.f7531g == null && abstractC3813n02 != null) {
                    if (obj2 == null) {
                        return;
                    }
                    Object obj3 = i11 == 0 ? obj : c3792d3.f7526b.f7531g;
                    if (abstractC3813n02 instanceof C3806k) {
                        jSONObject = new JSONArray();
                    } else if (!(abstractC3813n02 instanceof C3795e0)) {
                        return;
                    } else {
                        jSONObject = new JSONObject();
                    }
                    c3792d3.f7531g = jSONObject;
                    if ((obj3 instanceof Map) && (abstractC3813n0 instanceof C3795e0)) {
                        ((Map) obj3).put(((C3795e0) abstractC3813n0).f7549a, jSONObject);
                    } else if ((obj3 instanceof List) && (abstractC3813n0 instanceof C3806k)) {
                        List list = (List) obj3;
                        int i14 = ((C3806k) abstractC3813n0).f7568a;
                        if (i14 == list.size()) {
                            list.add(jSONObject);
                        } else {
                            list.set(i14, jSONObject);
                        }
                    } else if (obj3 != null) {
                        Class<?> cls = obj3.getClass();
                        JSONReader.C3837b c3837bM9966w = m9966w();
                        InterfaceC4144u3 interfaceC4144u3M10186l = c3837bM9966w.m10186l(cls);
                        if ((abstractC3813n0 instanceof C3795e0) && (abstractC4030kMo9762k = interfaceC4144u3M10186l.mo9762k(((C3795e0) abstractC3813n0).f7550b)) != null) {
                            Object objMo9752L = abstractC4030kMo9762k.mo10707A(c3837bM9966w).mo9752L();
                            abstractC4030kMo9762k.mo10691i(obj3, objMo9752L);
                            c3792d3.f7531g = objMo9752L;
                        }
                    }
                }
                c3792d = c3792d3;
                i11 = i13;
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: P */
        public void mo9949P(Object obj, BiFunction biFunction) {
            int size = this.f7597m.size();
            C3792d c3792d = null;
            int i11 = 0;
            while (true) {
                int i12 = size - 1;
                if (i11 >= i12) {
                    C3792d c3792d2 = new C3792d(this, c3792d, this.f7597m.get(0), null, 0L);
                    c3792d2.f7530f = obj;
                    this.f7597m.get(i12).mo9975f(c3792d2, biFunction);
                    return;
                }
                AbstractC3813n0 abstractC3813n0 = this.f7597m.get(i11);
                int i13 = i11 + 1;
                C3792d c3792d3 = new C3792d(this, c3792d, abstractC3813n0, i13 < size ? this.f7597m.get(i13) : null, 0L);
                if (i11 == 0) {
                    c3792d3.f7530f = obj;
                }
                abstractC3813n0.mo9972c(c3792d3);
                c3792d = c3792d3;
                i11 = i13;
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: f */
        public boolean mo9956f(Object obj) {
            int size = this.f7597m.size();
            if (size == 0) {
                return obj != null;
            }
            C3792d c3792d = null;
            int i11 = 0;
            while (i11 < size) {
                AbstractC3813n0 abstractC3813n0 = this.f7597m.get(i11);
                int i12 = i11 + 1;
                C3792d c3792d2 = new C3792d(this, c3792d, abstractC3813n0, i12 < size ? this.f7597m.get(i12) : null, 0L);
                if (i11 == 0) {
                    c3792d2.f7530f = obj;
                }
                if (i11 == size - 1) {
                    return abstractC3813n0.mo9979b(c3792d2);
                }
                abstractC3813n0.mo9972c(c3792d2);
                c3792d = c3792d2;
                i11 = i12;
            }
            return false;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: h */
        public Object mo9957h(Object obj) {
            int size = this.f7597m.size();
            if (size == 0) {
                return obj;
            }
            int i11 = 0;
            C3792d c3792d = null;
            while (i11 < size) {
                AbstractC3813n0 abstractC3813n0 = this.f7597m.get(i11);
                int i12 = i11 + 1;
                C3792d c3792d2 = new C3792d(this, c3792d, abstractC3813n0, i12 < size ? this.f7597m.get(i12) : null, 0L);
                if (i11 == 0) {
                    c3792d2.f7530f = obj;
                }
                abstractC3813n0.mo9972c(c3792d2);
                c3792d = c3792d2;
                i11 = i12;
            }
            Object obj2 = c3792d.f7531g;
            return (c3792d.f7525a.f7502d & Feature.AlwaysReturnList.mask) != 0 ? obj2 == null ? new JSONArray() : !(obj2 instanceof List) ? JSONArray.m9906of(obj2) : obj2 : obj2;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: t */
        public String mo9964t(JSONReader jSONReader) {
            int size = this.f7597m.size();
            if (size == 0) {
                return null;
            }
            int i11 = 0;
            C3792d c3792d = null;
            boolean z11 = false;
            while (true) {
                if (i11 >= size) {
                    break;
                }
                AbstractC3813n0 abstractC3813n0 = this.f7597m.get(i11);
                i11++;
                C3792d c3792d2 = new C3792d(this, c3792d, abstractC3813n0, i11 < size ? this.f7597m.get(i11) : null, 0L);
                if (z11) {
                    abstractC3813n0.mo9972c(c3792d2);
                } else {
                    abstractC3813n0.mo9971a(jSONReader, c3792d2);
                }
                if (c3792d2.f7532h) {
                    if (c3792d2.f7531g == null) {
                        c3792d = c3792d2;
                        break;
                    }
                    z11 = true;
                }
                c3792d = c3792d2;
            }
            return C3853d.m10462Z0(c3792d.f7531g);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: z */
        public boolean mo9969z() {
            return this.f7598n;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: R */
        public void mo9951R(Object obj, int i11) {
            mo9947L(obj, Integer.valueOf(i11));
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: S */
        public void mo9952S(Object obj, long j11) {
            mo9947L(obj, Long.valueOf(j11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$s0 */
    public static final class C3823s0 implements Function {

        /* renamed from: a */
        public static final C3823s0 f7599a = new C3823s0();

        @Override // java.util.function.Function
        public Object apply(Object obj) {
            if (obj == null) {
                return -1;
            }
            if (obj instanceof Collection) {
                return Integer.valueOf(((Collection) obj).size());
            }
            if (obj.getClass().isArray()) {
                return Integer.valueOf(Array.getLength(obj));
            }
            if (obj instanceof Map) {
                return Integer.valueOf(((Map) obj).size());
            }
            if (obj instanceof C3817p0) {
                return Integer.valueOf(((C3817p0) obj).f7588a.size());
            }
            return 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$t */
    public static final class C3824t extends AbstractC3830w {

        /* renamed from: f */
        public final Operator f7600f;

        /* renamed from: g */
        public final JSONArray f7601g;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        public boolean mo9970j(Object obj) {
            if (C3786a.f7511a[this.f7600f.ordinal()] == 3) {
                return this.f7601g.equals(obj);
            }
            throw new JSONException("not support operator : " + this.f7600f);
        }

        public C3824t(String str, long j11, String[] strArr, long[] jArr, Function function, Operator operator, JSONArray jSONArray) {
            super(str, j11, strArr, jArr, function);
            this.f7600f = operator;
            this.f7601g = jSONArray;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$u0 */
    public static final class C3827u0 extends AbstractC3813n0 implements InterfaceC3798g {

        /* renamed from: a */
        public static final C3827u0 f7605a = new C3827u0();

        /* renamed from: i */
        public static Number m9990i(Number number, Number number2) {
            boolean z11 = true;
            boolean z12 = (number instanceof Byte) || (number instanceof Short) || (number instanceof Integer) || (number instanceof Long);
            if (!(number2 instanceof Byte) && !(number2 instanceof Short) && !(number2 instanceof Integer) && !(number2 instanceof Long)) {
                z11 = false;
            }
            if (z12 && z11) {
                return Long.valueOf(number.longValue() + number2.longValue());
            }
            throw new JSONException("not support operation");
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj == null) {
                return;
            }
            Number numberM9990i = 0;
            if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    if (obj2 != null) {
                        numberM9990i = m9990i(numberM9990i, (Number) obj2);
                    }
                }
            } else if (obj instanceof Object[]) {
                for (Object obj3 : (Object[]) obj) {
                    if (obj3 != null) {
                        numberM9990i = m9990i(numberM9990i, (Number) obj3);
                    }
                }
            } else {
                if (!(obj instanceof C3817p0)) {
                    throw new UnsupportedOperationException();
                }
                for (Object obj4 : ((C3817p0) obj).f7588a) {
                    if (obj4 != null) {
                        numberM9990i = m9990i(numberM9990i, (Number) obj4);
                    }
                }
            }
            c3792d.f7531g = numberM9990i;
            c3792d.f7532h = true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            mo9972c(c3792d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$v */
    public static final class C3828v extends AbstractC3800h {

        /* renamed from: a */
        public final String f7606a;

        /* renamed from: b */
        public final long f7607b;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            JSONArray jSONArray = new JSONArray();
            int i11 = 0;
            if (obj instanceof List) {
                List list = (List) obj;
                int size = list.size();
                while (i11 < size) {
                    Object obj2 = list.get(i11);
                    if ((obj2 instanceof Map) && ((Map) obj2).containsKey(this.f7606a)) {
                        jSONArray.add(obj2);
                    }
                    i11++;
                }
                c3792d.f7531g = jSONArray;
                return;
            }
            if (obj instanceof Map) {
                if (((Map) obj).get(this.f7606a) == null) {
                    obj = null;
                }
                c3792d.f7531g = obj;
            } else {
                if (!(obj instanceof C3817p0)) {
                    throw new UnsupportedOperationException();
                }
                List list2 = ((C3817p0) obj).f7588a;
                int size2 = list2.size();
                while (i11 < size2) {
                    Object obj3 = list2.get(i11);
                    if ((obj3 instanceof Map) && ((Map) obj3).containsKey(this.f7606a)) {
                        jSONArray.add(obj3);
                    }
                    i11++;
                }
                c3792d.f7531g = new C3817p0(jSONArray);
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3800h
        /* renamed from: i */
        public boolean mo9980i(C3792d c3792d, Object obj) {
            throw new UnsupportedOperationException();
        }

        public String toString() {
            return '?' + this.f7606a;
        }

        public C3828v(String str, long j11) {
            this.f7606a = str;
            this.f7607b = j11;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            mo9972c(c3792d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$v0 */
    public static class C3829v0 extends JSONPath {

        /* renamed from: m */
        public final AbstractC3813n0 f7608m;

        /* renamed from: n */
        public final AbstractC3813n0 f7609n;

        /* renamed from: o */
        public final boolean f7610o;

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: M */
        public void mo9948M(Object obj, Object obj2, JSONReader.Feature... featureArr) {
            long j11 = 0;
            for (JSONReader.Feature feature : featureArr) {
                j11 |= feature.mask;
            }
            C3792d c3792d = new C3792d(this, null, this.f7608m, this.f7609n, j11);
            c3792d.f7530f = obj;
            this.f7608m.mo9972c(c3792d);
            if (c3792d.f7531g == null) {
                return;
            }
            this.f7609n.mo9974e(new C3792d(this, c3792d, this.f7609n, null, j11), obj2);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: I */
        public boolean mo9946I(Object obj) {
            C3792d c3792d = new C3792d(this, null, this.f7608m, this.f7609n, 0L);
            c3792d.f7530f = obj;
            this.f7608m.mo9972c(c3792d);
            if (c3792d.f7531g == null) {
                return false;
            }
            return this.f7609n.mo9973d(new C3792d(this, c3792d, this.f7609n, null, 0L));
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: L */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9947L(Object obj, Object obj2) {
            Object jSONObject;
            AbstractC4030k abstractC4030kMo9762k;
            C3792d c3792d = new C3792d(this, null, this.f7608m, this.f7609n, 0L);
            c3792d.f7530f = obj;
            this.f7608m.mo9972c(c3792d);
            if (c3792d.f7531g == null) {
                AbstractC3813n0 abstractC3813n0 = this.f7609n;
                if (abstractC3813n0 instanceof C3806k) {
                    jSONObject = new JSONArray();
                } else if (!(abstractC3813n0 instanceof C3795e0)) {
                    return;
                } else {
                    jSONObject = new JSONObject();
                }
                c3792d.f7531g = jSONObject;
                if (obj instanceof Map) {
                    AbstractC3813n0 abstractC3813n02 = this.f7608m;
                    if (abstractC3813n02 instanceof C3795e0) {
                        ((Map) obj).put(((C3795e0) abstractC3813n02).f7549a, jSONObject);
                    } else if (obj instanceof List) {
                        AbstractC3813n0 abstractC3813n03 = this.f7608m;
                        if (abstractC3813n03 instanceof C3806k) {
                            ((List) obj).set(((C3806k) abstractC3813n03).f7568a, jSONObject);
                        } else if (obj != null) {
                            Class<?> cls = obj.getClass();
                            JSONReader.C3837b c3837bM9966w = m9966w();
                            InterfaceC4144u3 interfaceC4144u3M10186l = c3837bM9966w.m10186l(cls);
                            AbstractC3813n0 abstractC3813n04 = this.f7608m;
                            if ((abstractC3813n04 instanceof C3795e0) && (abstractC4030kMo9762k = interfaceC4144u3M10186l.mo9762k(((C3795e0) abstractC3813n04).f7550b)) != null) {
                                Object objMo9752L = abstractC4030kMo9762k.mo10707A(c3837bM9966w).mo9752L();
                                abstractC4030kMo9762k.mo10691i(obj, objMo9752L);
                                c3792d.f7531g = objMo9752L;
                            }
                        }
                    }
                }
            }
            this.f7609n.mo9974e(new C3792d(this, c3792d, this.f7609n, null, 0L), obj2);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: P */
        public void mo9949P(Object obj, BiFunction biFunction) {
            C3792d c3792d = new C3792d(this, null, this.f7608m, this.f7609n, 0L);
            c3792d.f7530f = obj;
            this.f7608m.mo9972c(c3792d);
            if (c3792d.f7531g == null) {
                return;
            }
            this.f7609n.mo9975f(new C3792d(this, c3792d, this.f7609n, null, 0L), biFunction);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: R */
        public void mo9951R(Object obj, int i11) {
            C3792d c3792d = new C3792d(this, null, this.f7608m, this.f7609n, 0L);
            c3792d.f7530f = obj;
            this.f7608m.mo9972c(c3792d);
            if (c3792d.f7531g == null) {
                return;
            }
            this.f7609n.mo9982g(new C3792d(this, c3792d, this.f7609n, null, 0L), i11);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: S */
        public void mo9952S(Object obj, long j11) {
            C3792d c3792d = new C3792d(this, null, this.f7608m, this.f7609n, 0L);
            c3792d.f7530f = obj;
            this.f7608m.mo9972c(c3792d);
            if (c3792d.f7531g == null) {
                return;
            }
            this.f7609n.mo9983h(new C3792d(this, c3792d, this.f7609n, null, 0L), j11);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: f */
        public boolean mo9956f(Object obj) {
            C3792d c3792d = new C3792d(this, null, this.f7608m, this.f7609n, 0L);
            c3792d.f7530f = obj;
            this.f7608m.mo9972c(c3792d);
            if (c3792d.f7531g == null) {
                return false;
            }
            return this.f7609n.mo9979b(new C3792d(this, c3792d, this.f7609n, null, 0L));
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: h */
        public Object mo9957h(Object obj) {
            C3792d c3792d = new C3792d(this, null, this.f7608m, this.f7609n, 0L);
            c3792d.f7530f = obj;
            this.f7608m.mo9972c(c3792d);
            if (c3792d.f7531g == null) {
                return null;
            }
            C3792d c3792d2 = new C3792d(this, c3792d, this.f7609n, null, 0L);
            this.f7609n.mo9972c(c3792d2);
            Object obj2 = c3792d2.f7531g;
            return (this.f7502d & Feature.AlwaysReturnList.mask) != 0 ? obj2 == null ? new JSONArray() : !(obj2 instanceof List) ? JSONArray.m9906of(obj2) : obj2 : obj2;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: l */
        public Object mo9958l(JSONReader jSONReader) {
            if (jSONReader == null) {
                return null;
            }
            C3792d c3792d = new C3792d(this, null, this.f7608m, this.f7609n, 0L);
            this.f7608m.mo9971a(jSONReader, c3792d);
            C3792d c3792d2 = new C3792d(this, c3792d, this.f7609n, null, 0L);
            if (c3792d.f7532h) {
                this.f7609n.mo9972c(c3792d2);
            } else {
                this.f7609n.mo9971a(jSONReader, c3792d2);
            }
            Object obj = c3792d2.f7531g;
            return (this.f7502d & Feature.AlwaysReturnList.mask) != 0 ? obj == null ? new JSONArray() : !(obj instanceof List) ? JSONArray.m9906of(obj) : obj : obj;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: t */
        public String mo9964t(JSONReader jSONReader) {
            C3792d c3792d = new C3792d(this, null, this.f7608m, this.f7609n, 0L);
            this.f7608m.mo9971a(jSONReader, c3792d);
            C3792d c3792d2 = new C3792d(this, c3792d, this.f7609n, null, 0L);
            this.f7609n.mo9971a(jSONReader, c3792d2);
            return C3853d.m10462Z0(c3792d2.f7531g);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: z */
        public boolean mo9969z() {
            return this.f7610o;
        }

        public C3829v0(String str, AbstractC3813n0 abstractC3813n0, AbstractC3813n0 abstractC3813n02, Feature... featureArr) {
            boolean z11;
            super(str, featureArr);
            this.f7608m = abstractC3813n0;
            this.f7609n = abstractC3813n02;
            if ((!(abstractC3813n0 instanceof C3806k) && !(abstractC3813n0 instanceof C3795e0)) || (!(abstractC3813n02 instanceof C3806k) && !(abstractC3813n02 instanceof C3795e0))) {
                z11 = false;
            } else {
                z11 = true;
            }
            this.f7610o = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$w */
    public static abstract class AbstractC3830w extends AbstractC3800h {

        /* renamed from: a */
        public final String f7611a;

        /* renamed from: b */
        public final long f7612b;

        /* renamed from: c */
        public final String[] f7613c;

        /* renamed from: d */
        public final long[] f7614d;

        /* renamed from: e */
        public final Function f7615e;

        public AbstractC3830w(String str, long j11) {
            this.f7611a = str;
            this.f7612b = j11;
            this.f7613c = null;
            this.f7614d = null;
            this.f7615e = null;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3800h
        /* renamed from: i */
        public final boolean mo9980i(C3792d c3792d, Object obj) {
            AbstractC40927e abstractC40927eMo9784N;
            AbstractC40927e abstractC40927eMo9784N2;
            if (obj == null) {
                return false;
            }
            JSONWriter.C3839a c3839aM9967x = c3792d.f7525a.m9967x();
            if (obj instanceof Map) {
                String str = this.f7611a;
                if (str != null) {
                    obj = ((Map) obj).get(str);
                }
                if (obj == null) {
                    return false;
                }
                if (this.f7613c != null) {
                    int i11 = 0;
                    while (true) {
                        String[] strArr = this.f7613c;
                        if (i11 >= strArr.length) {
                            break;
                        }
                        String str2 = strArr[i11];
                        if (obj instanceof Map) {
                            obj = ((Map) obj).get(str2);
                        } else {
                            InterfaceC41010o2 interfaceC41010o2M10361m = c3839aM9967x.m10361m(obj.getClass());
                            if (!(interfaceC41010o2M10361m instanceof C41018p2) || (abstractC40927eMo9784N2 = interfaceC41010o2M10361m.mo9784N(this.f7614d[i11])) == null) {
                                return false;
                            }
                            obj = abstractC40927eMo9784N2.mo165991a(obj);
                        }
                        if (obj == null) {
                            return false;
                        }
                        i11++;
                    }
                }
                Function function = this.f7615e;
                if (function != null) {
                    obj = function.apply(obj);
                }
                return mo9970j(obj);
            }
            InterfaceC41010o2 interfaceC41010o2M10361m2 = c3839aM9967x.m10361m(obj.getClass());
            if (!(interfaceC41010o2M10361m2 instanceof C41018p2)) {
                Function function2 = this.f7615e;
                if (function2 != null) {
                    return mo9970j(function2.apply(obj));
                }
                if (this.f7611a == null) {
                    return mo9970j(obj);
                }
                return false;
            }
            Object objMo165991a = interfaceC41010o2M10361m2.mo9784N(this.f7612b).mo165991a(obj);
            if (objMo165991a == null) {
                return false;
            }
            if (this.f7613c != null) {
                int i12 = 0;
                while (true) {
                    String[] strArr2 = this.f7613c;
                    if (i12 >= strArr2.length) {
                        break;
                    }
                    String str3 = strArr2[i12];
                    if (objMo165991a instanceof Map) {
                        objMo165991a = ((Map) objMo165991a).get(str3);
                    } else {
                        InterfaceC41010o2 interfaceC41010o2M10361m3 = c3839aM9967x.m10361m(objMo165991a.getClass());
                        if (!(interfaceC41010o2M10361m3 instanceof C41018p2) || (abstractC40927eMo9784N = interfaceC41010o2M10361m3.mo9784N(this.f7614d[i12])) == null) {
                            return false;
                        }
                        objMo165991a = abstractC40927eMo9784N.mo165991a(objMo165991a);
                    }
                    if (objMo165991a == null) {
                        return false;
                    }
                    i12++;
                }
            }
            Function function3 = this.f7615e;
            if (function3 != null) {
                objMo165991a = function3.apply(objMo165991a);
            }
            return mo9970j(objMo165991a);
        }

        /* renamed from: j */
        public abstract boolean mo9970j(Object obj);

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public final void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            if (c3792d.f7526b == null) {
                c3792d.f7530f = jSONReader.mo10083Z1();
            }
            mo9972c(c3792d);
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public final void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            int i11 = 0;
            if (obj instanceof List) {
                List list = (List) obj;
                JSONArray jSONArray = new JSONArray(list.size());
                int size = list.size();
                while (i11 < size) {
                    Object obj2 = list.get(i11);
                    if (mo9980i(c3792d, obj2)) {
                        jSONArray.add(obj2);
                    }
                    i11++;
                }
                c3792d.f7531g = jSONArray;
                c3792d.f7532h = true;
                return;
            }
            if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                JSONArray jSONArray2 = new JSONArray(objArr.length);
                int length = objArr.length;
                while (i11 < length) {
                    Object obj3 = objArr[i11];
                    if (mo9980i(c3792d, obj3)) {
                        jSONArray2.add(obj3);
                    }
                    i11++;
                }
                c3792d.f7531g = jSONArray2;
                c3792d.f7532h = true;
                return;
            }
            if (!(obj instanceof C3817p0)) {
                if (mo9980i(c3792d, obj)) {
                    c3792d.f7531g = obj;
                    c3792d.f7532h = true;
                    return;
                }
                return;
            }
            JSONArray jSONArray3 = new JSONArray();
            for (Object obj4 : ((C3817p0) obj).f7588a) {
                if (obj4 instanceof Collection) {
                    for (Object obj5 : (Collection) obj4) {
                        if (mo9980i(c3792d, obj5)) {
                            jSONArray3.add(obj5);
                        }
                    }
                } else if (mo9980i(c3792d, obj4)) {
                    jSONArray3.add(obj4);
                }
            }
            c3792d.f7531g = jSONArray3;
            c3792d.f7532h = true;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: d */
        public boolean mo9973d(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (!(obj instanceof List)) {
                throw new JSONException("UnsupportedOperation " + getClass());
            }
            List list = (List) obj;
            for (int size = list.size() - 1; size >= 0; size--) {
                if (mo9980i(c3792d, list.get(size))) {
                    list.remove(size);
                }
            }
            return true;
        }

        public AbstractC3830w(String str, long j11, String[] strArr, long[] jArr, Function function) {
            this.f7611a = str;
            this.f7612b = j11;
            this.f7613c = strArr;
            this.f7614d = jArr;
            this.f7615e = function;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$x */
    public static final class C3832x extends AbstractC3830w {

        /* renamed from: f */
        public final long f7617f;

        /* renamed from: g */
        public final long f7618g;

        /* renamed from: h */
        public final boolean f7619h;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        public boolean mo9970j(Object obj) {
            boolean z11;
            if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                long jLongValue = ((Number) obj).longValue();
                if (jLongValue < this.f7617f || jLongValue > this.f7618g) {
                    return this.f7619h;
                }
                z11 = this.f7619h;
            } else if ((obj instanceof Float) || (obj instanceof Double)) {
                double dDoubleValue = ((Number) obj).doubleValue();
                if (dDoubleValue < this.f7617f || dDoubleValue > this.f7618g) {
                    return this.f7619h;
                }
                z11 = this.f7619h;
            } else if (obj instanceof BigDecimal) {
                BigDecimal bigDecimal = (BigDecimal) obj;
                int iCompareTo = bigDecimal.compareTo(BigDecimal.valueOf(this.f7617f));
                int iCompareTo2 = bigDecimal.compareTo(BigDecimal.valueOf(this.f7618g));
                if (iCompareTo < 0 || iCompareTo2 > 0) {
                    return this.f7619h;
                }
                z11 = this.f7619h;
            } else {
                if (!(obj instanceof BigInteger)) {
                    return this.f7619h;
                }
                BigInteger bigInteger = (BigInteger) obj;
                int iCompareTo3 = bigInteger.compareTo(BigInteger.valueOf(this.f7617f));
                int iCompareTo4 = bigInteger.compareTo(BigInteger.valueOf(this.f7618g));
                if (iCompareTo3 < 0 || iCompareTo4 > 0) {
                    return this.f7619h;
                }
                z11 = this.f7619h;
            }
            return !z11;
        }

        public C3832x(String str, long j11, long j12, long j13, boolean z11) {
            super(str, j11);
            this.f7617f = j12;
            this.f7618g = j13;
            this.f7619h = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$x0 */
    public static final class C3833x0 extends AbstractC3813n0 implements InterfaceC3798g {

        /* renamed from: a */
        public static final C3833x0 f7620a = new C3833x0();

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(C3792d c3792d) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj == null) {
                c3792d.f7531g = null;
                c3792d.f7532h = true;
            } else {
                if (!(obj instanceof Map)) {
                    throw new JSONException("TODO");
                }
                c3792d.f7531g = new JSONArray((Collection<?>) ((Map) obj).values());
                c3792d.f7532h = true;
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public void mo9971a(JSONReader jSONReader, C3792d c3792d) {
            mo9972c(c3792d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$y */
    public static final class C3834y extends AbstractC3830w {

        /* renamed from: f */
        public final long[] f7621f;

        /* renamed from: g */
        public final boolean f7622g;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        public boolean mo9970j(Object obj) {
            boolean z11;
            int i11 = 0;
            if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                long jLongValue = ((Number) obj).longValue();
                long[] jArr = this.f7621f;
                int length = jArr.length;
                while (i11 < length) {
                    if (jArr[i11] == jLongValue) {
                        z11 = this.f7622g;
                    } else {
                        i11++;
                    }
                }
                return this.f7622g;
            }
            if ((obj instanceof Float) || (obj instanceof Double)) {
                double dDoubleValue = ((Number) obj).doubleValue();
                int length2 = this.f7621f.length;
                while (i11 < length2) {
                    if (r9[i11] == dDoubleValue) {
                        z11 = this.f7622g;
                    } else {
                        i11++;
                    }
                }
                return this.f7622g;
            }
            if (obj instanceof BigDecimal) {
                BigDecimal bigDecimal = (BigDecimal) obj;
                long jLongValue2 = bigDecimal.longValue();
                long[] jArr2 = this.f7621f;
                int length3 = jArr2.length;
                while (i11 < length3) {
                    long j11 = jArr2[i11];
                    if (j11 == jLongValue2 && bigDecimal.equals(BigDecimal.valueOf(j11))) {
                        z11 = this.f7622g;
                    } else {
                        i11++;
                    }
                }
                return this.f7622g;
            }
            if (!(obj instanceof BigInteger)) {
                return this.f7622g;
            }
            BigInteger bigInteger = (BigInteger) obj;
            long jLongValue3 = bigInteger.longValue();
            long[] jArr3 = this.f7621f;
            int length4 = jArr3.length;
            while (i11 < length4) {
                long j12 = jArr3[i11];
                if (j12 == jLongValue3 && bigInteger.equals(BigInteger.valueOf(j12))) {
                    z11 = this.f7622g;
                } else {
                    i11++;
                }
            }
            return this.f7622g;
            return !z11;
        }

        public C3834y(String str, long j11, String[] strArr, long[] jArr, Function function, long[] jArr2, boolean z11) {
            super(str, j11, strArr, jArr, function);
            this.f7621f = jArr2;
            this.f7622g = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$z */
    public static final class C3835z extends AbstractC3830w {

        /* renamed from: f */
        public final Operator f7623f;

        /* renamed from: g */
        public final long f7624g;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: e */
        public void mo9974e(C3792d c3792d, Object obj) {
            C3792d c3792d2 = c3792d.f7526b;
            Object obj2 = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (!(obj2 instanceof List)) {
                throw new JSONException("UnsupportedOperation ");
            }
            List list = (List) obj2;
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (mo9980i(c3792d, list.get(i11))) {
                    list.set(i11, obj);
                }
            }
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        public boolean mo9970j(Object obj) {
            int iCompareTo;
            boolean z11 = obj instanceof Boolean;
            if (z11 || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                long jLongValue = z11 ? ((Boolean) obj).booleanValue() ? 1L : 0L : ((Number) obj).longValue();
                switch (C3786a.f7511a[this.f7623f.ordinal()]) {
                    case 1:
                        return jLongValue < this.f7624g;
                    case 2:
                        return jLongValue <= this.f7624g;
                    case 3:
                        return jLongValue == this.f7624g;
                    case 4:
                        return jLongValue != this.f7624g;
                    case 5:
                        return jLongValue > this.f7624g;
                    case 6:
                        return jLongValue >= this.f7624g;
                    default:
                        throw new UnsupportedOperationException();
                }
            }
            if (obj instanceof BigDecimal) {
                iCompareTo = ((BigDecimal) obj).compareTo(BigDecimal.valueOf(this.f7624g));
            } else if (obj instanceof BigInteger) {
                iCompareTo = ((BigInteger) obj).compareTo(BigInteger.valueOf(this.f7624g));
            } else if (obj instanceof Float) {
                iCompareTo = ((Float) obj).compareTo(Float.valueOf(this.f7624g));
            } else if (obj instanceof Double) {
                iCompareTo = ((Double) obj).compareTo(Double.valueOf(this.f7624g));
            } else {
                if (!(obj instanceof String)) {
                    throw new UnsupportedOperationException();
                }
                String str = (String) obj;
                if (C4281z.m11265k(str)) {
                    try {
                        iCompareTo = Long.valueOf(Long.parseLong(str)).compareTo(Long.valueOf(this.f7624g));
                    } catch (Exception unused) {
                        iCompareTo = str.compareTo(Long.toString(this.f7624g));
                    }
                } else {
                    iCompareTo = str.compareTo(Long.toString(this.f7624g));
                }
            }
            switch (C3786a.f7511a[this.f7623f.ordinal()]) {
                case 1:
                    return iCompareTo < 0;
                case 2:
                    return iCompareTo <= 0;
                case 3:
                    return iCompareTo == 0;
                case 4:
                    return iCompareTo != 0;
                case 5:
                    return iCompareTo > 0;
                case 6:
                    return iCompareTo >= 0;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public C3835z(String str, long j11, String[] strArr, long[] jArr, Function function, Operator operator, long j12) {
            super(str, j11, strArr, jArr, function);
            this.f7623f = operator;
            this.f7624g = j12;
        }
    }

    /* renamed from: I */
    public abstract boolean mo9946I(Object obj);

    /* renamed from: L */
    public abstract void mo9947L(Object obj, Object obj2);

    /* renamed from: M */
    public abstract void mo9948M(Object obj, Object obj2, JSONReader.Feature... featureArr);

    /* renamed from: P */
    public abstract void mo9949P(Object obj, BiFunction biFunction);

    /* renamed from: R */
    public abstract void mo9951R(Object obj, int i11);

    /* renamed from: S */
    public abstract void mo9952S(Object obj, long j11);

    /* renamed from: f */
    public abstract boolean mo9956f(Object obj);

    /* renamed from: h */
    public abstract Object mo9957h(Object obj);

    /* renamed from: l */
    public abstract Object mo9958l(JSONReader jSONReader);

    /* renamed from: t */
    public abstract String mo9964t(JSONReader jSONReader);

    /* renamed from: y */
    public boolean mo9968y() {
        return false;
    }

    /* renamed from: z */
    public abstract boolean mo9969z();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Feature {
        AlwaysReturnList(1);

        public final long mask;

        Feature(long j11) {
            this.mask = j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$a */
    public static /* synthetic */ class C3786a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7511a;

        static {
            int[] iArr = new int[Operator.values().length];
            f7511a = iArr;
            try {
                iArr[Operator.LT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7511a[Operator.LE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7511a[Operator.EQ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7511a[Operator.NE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7511a[Operator.GT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7511a[Operator.GE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7511a[Operator.STARTS_WITH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7511a[Operator.REG_MATCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7511a[Operator.RLIKE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7511a[Operator.NOT_RLIKE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7511a[Operator.IN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7511a[Operator.NOT_IN.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7511a[Operator.CONTAINS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f7511a[Operator.BETWEEN.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f7511a[Operator.NOT_BETWEEN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$d */
    public static final class C3792d {

        /* renamed from: a */
        public final JSONPath f7525a;

        /* renamed from: b */
        public final C3792d f7526b;

        /* renamed from: c */
        public final AbstractC3813n0 f7527c;

        /* renamed from: d */
        public final AbstractC3813n0 f7528d;

        /* renamed from: e */
        public final long f7529e;

        /* renamed from: f */
        public Object f7530f;

        /* renamed from: g */
        public Object f7531g;

        /* renamed from: h */
        public boolean f7532h;

        public C3792d(JSONPath jSONPath, C3792d c3792d, AbstractC3813n0 abstractC3813n0, AbstractC3813n0 abstractC3813n02, long j11) {
            this.f7525a = jSONPath;
            this.f7527c = abstractC3813n0;
            this.f7528d = abstractC3813n02;
            this.f7526b = c3792d;
            this.f7529e = j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$d0 */
    public static final class C3793d0 extends AbstractC3830w {

        /* renamed from: f */
        public final Pattern f7533f;

        /* renamed from: g */
        public final boolean f7534g;

        public C3793d0(String str, long j11, Pattern pattern, boolean z11) {
            super(str, j11);
            this.f7533f = pattern;
            this.f7534g = z11;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        public boolean mo9970j(Object obj) {
            boolean zMatches = this.f7533f.matcher(obj.toString()).matches();
            if (this.f7534g) {
                return !zMatches;
            }
            return zMatches;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$p0 */
    public static class C3817p0 {

        /* renamed from: a */
        public final List f7588a;

        public C3817p0(List list) {
            this.f7588a = list;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$t0 */
    public static final class C3825t0 extends AbstractC3830w {

        /* renamed from: f */
        public final String f7602f;

        public C3825t0(String str, long j11, String str2) {
            super(str, j11);
            this.f7602f = str2;
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        public boolean mo9970j(Object obj) {
            String string = obj.toString();
            if (string != null && string.startsWith(this.f7602f)) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$u */
    public static final class C3826u extends AbstractC3830w {

        /* renamed from: f */
        public final Operator f7603f;

        /* renamed from: g */
        public final BigDecimal f7604g;

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3830w
        /* renamed from: j */
        public boolean mo9970j(Object obj) {
            BigDecimal bigDecimalValueOf;
            if (obj == null) {
                return false;
            }
            if (obj instanceof Boolean) {
                bigDecimalValueOf = ((Boolean) obj).booleanValue() ? BigDecimal.ONE : BigDecimal.ZERO;
            } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                bigDecimalValueOf = BigDecimal.valueOf(((Number) obj).longValue());
            } else if (obj instanceof BigDecimal) {
                bigDecimalValueOf = (BigDecimal) obj;
            } else {
                if (!(obj instanceof BigInteger)) {
                    throw new UnsupportedOperationException();
                }
                bigDecimalValueOf = new BigDecimal((BigInteger) obj);
            }
            int iCompareTo = bigDecimalValueOf.compareTo(this.f7604g);
            switch (C3786a.f7511a[this.f7603f.ordinal()]) {
                case 1:
                    return iCompareTo < 0;
                case 2:
                    return iCompareTo <= 0;
                case 3:
                    return iCompareTo == 0;
                case 4:
                    return iCompareTo != 0;
                case 5:
                    return iCompareTo > 0;
                case 6:
                    return iCompareTo >= 0;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public C3826u(String str, long j11, Operator operator, BigDecimal bigDecimal) {
            super(str, j11);
            this.f7603f = operator;
            this.f7604g = bigDecimal;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONPath$w0 */
    public static final class C3831w0 implements Function {

        /* renamed from: a */
        public static final C3831w0 f7616a = new C3831w0();

        @Override // java.util.function.Function
        public Object apply(Object obj) {
            return JSONPath.m9933V(obj);
        }
    }

    /* renamed from: A */
    public static Object m9922A(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(-((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            return Long.valueOf(-((Long) obj).longValue());
        }
        if (obj instanceof Byte) {
            return Integer.valueOf(-((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Integer.valueOf(-((Short) obj).shortValue());
        }
        if (obj instanceof Double) {
            return Double.valueOf(-((Double) obj).doubleValue());
        }
        if (obj instanceof Float) {
            return Float.valueOf(-((Float) obj).floatValue());
        }
        if (obj instanceof BigDecimal) {
            return ((BigDecimal) obj).negate();
        }
        if (obj instanceof BigInteger) {
            return ((BigInteger) obj).negate();
        }
        if (!(obj instanceof List)) {
            throw new JSONException("abs not support " + obj);
        }
        List list = (List) obj;
        JSONArray jSONArray = new JSONArray(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object objNegate = list.get(i11);
            if (objNegate instanceof Double) {
                objNegate = Double.valueOf(-((Double) objNegate).doubleValue());
            } else if (objNegate instanceof Float) {
                objNegate = Float.valueOf(-((Float) objNegate).floatValue());
            } else if (objNegate instanceof BigDecimal) {
                objNegate = ((BigDecimal) objNegate).negate();
            } else if (objNegate instanceof BigInteger) {
                objNegate = ((BigInteger) objNegate).negate();
            }
            jSONArray.add(objNegate);
        }
        return jSONArray;
    }

    /* renamed from: B */
    public static JSONPath m9923B(String str) {
        return "#-1".equals(str) ? C3803i0.f7559m : new C3808l(str).m9985a(new Feature[0]);
    }

    /* renamed from: C */
    public static JSONPath m9924C(String str, Feature... featureArr) {
        return "#-1".equals(str) ? C3803i0.f7559m : new C3808l(str).m9985a(featureArr);
    }

    /* renamed from: D */
    public static Operator m9925D(JSONReader jSONReader) {
        char c11 = jSONReader.f7646d;
        if (c11 == '!') {
            jSONReader.mo10106g1();
            if (jSONReader.f7646d == '=') {
                jSONReader.mo10106g1();
                return Operator.NE;
            }
            throw new JSONException("not support operator : !" + jSONReader.f7646d);
        }
        if (c11 != 'B') {
            if (c11 != 'I') {
                if (c11 != 'L') {
                    if (c11 != 'N') {
                        if (c11 != 'b') {
                            if (c11 != 'i') {
                                if (c11 != 'l') {
                                    if (c11 != 'n') {
                                        if (c11 != 'R') {
                                            if (c11 != 'S') {
                                                if (c11 != 'r') {
                                                    if (c11 != 's') {
                                                        switch (c11) {
                                                            case '<':
                                                                jSONReader.mo10106g1();
                                                                char c12 = jSONReader.f7646d;
                                                                if (c12 == '=') {
                                                                    jSONReader.mo10106g1();
                                                                    return Operator.LE;
                                                                }
                                                                if (c12 != '>') {
                                                                    return Operator.LT;
                                                                }
                                                                jSONReader.mo10106g1();
                                                                return Operator.NE;
                                                            case '=':
                                                                jSONReader.mo10106g1();
                                                                char c13 = jSONReader.f7646d;
                                                                if (c13 == '~') {
                                                                    jSONReader.mo10106g1();
                                                                    return Operator.REG_MATCH;
                                                                }
                                                                if (c13 != '=') {
                                                                    return Operator.EQ;
                                                                }
                                                                jSONReader.mo10106g1();
                                                                return Operator.EQ;
                                                            case '>':
                                                                jSONReader.mo10106g1();
                                                                if (jSONReader.f7646d != '=') {
                                                                    return Operator.GT;
                                                                }
                                                                jSONReader.mo10106g1();
                                                                return Operator.GE;
                                                            default:
                                                                jSONReader.mo10140p2();
                                                                throw new JSONException("not support operator : " + jSONReader.mo10156u0());
                                                        }
                                                    }
                                                }
                                            }
                                            jSONReader.mo10140p2();
                                            String strMo10156u0 = jSONReader.mo10156u0();
                                            if (!"starts".equalsIgnoreCase(strMo10156u0)) {
                                                throw new JSONException("not support operator : " + strMo10156u0);
                                            }
                                            jSONReader.mo10140p2();
                                            String strMo10156u02 = jSONReader.mo10156u0();
                                            if ("with".equalsIgnoreCase(strMo10156u02)) {
                                                return Operator.STARTS_WITH;
                                            }
                                            throw new JSONException("not support operator : " + strMo10156u02);
                                        }
                                        jSONReader.mo10140p2();
                                        String strMo10156u03 = jSONReader.mo10156u0();
                                        if ("rlike".equalsIgnoreCase(strMo10156u03)) {
                                            return Operator.RLIKE;
                                        }
                                        throw new JSONException("not support operator : " + strMo10156u03);
                                    }
                                }
                            }
                        }
                    }
                    jSONReader.mo10140p2();
                    String strMo10156u04 = jSONReader.mo10156u0();
                    if ("nin".equalsIgnoreCase(strMo10156u04)) {
                        return Operator.NOT_IN;
                    }
                    if (!"not".equalsIgnoreCase(strMo10156u04)) {
                        throw new JSONException("not support operator : " + strMo10156u04);
                    }
                    jSONReader.mo10140p2();
                    String strMo10156u05 = jSONReader.mo10156u0();
                    if ("like".equalsIgnoreCase(strMo10156u05)) {
                        return Operator.NOT_LIKE;
                    }
                    if ("rlike".equalsIgnoreCase(strMo10156u05)) {
                        return Operator.NOT_RLIKE;
                    }
                    if ("in".equalsIgnoreCase(strMo10156u05)) {
                        return Operator.NOT_IN;
                    }
                    if ("between".equalsIgnoreCase(strMo10156u05)) {
                        return Operator.NOT_BETWEEN;
                    }
                    throw new JSONException("not support operator : " + strMo10156u05);
                }
                jSONReader.mo10140p2();
                String strMo10156u06 = jSONReader.mo10156u0();
                if ("like".equalsIgnoreCase(strMo10156u06)) {
                    return Operator.LIKE;
                }
                throw new JSONException("not support operator : " + strMo10156u06);
            }
            jSONReader.mo10140p2();
            String strMo10156u07 = jSONReader.mo10156u0();
            if ("in".equalsIgnoreCase(strMo10156u07)) {
                return Operator.IN;
            }
            throw new JSONException("not support operator : " + strMo10156u07);
        }
        jSONReader.mo10140p2();
        String strMo10156u08 = jSONReader.mo10156u0();
        if ("between".equalsIgnoreCase(strMo10156u08)) {
            return Operator.BETWEEN;
        }
        throw new JSONException("not support operator : " + strMo10156u08);
    }

    /* renamed from: E */
    public static Map<String, Object> m9926E(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        HashMap map = new HashMap();
        C3809l0.f7581m.m9945F(identityHashMap, map, "$", obj);
        return map;
    }

    /* renamed from: V */
    public static String m9933V(Object obj) {
        return obj == null ? "null" : obj instanceof Collection ? "array" : obj instanceof Number ? OPPOHomeBader.f139275e : obj instanceof Boolean ? TypedValues.Custom.S_BOOLEAN : ((obj instanceof String) || (obj instanceof UUID) || (obj instanceof Enum)) ? TypedValues.Custom.S_STRING : "object";
    }

    /* renamed from: a */
    public static Object m9934a(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(Math.abs(((Integer) obj).intValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(Math.abs(((Long) obj).longValue()));
        }
        if (obj instanceof Byte) {
            return Integer.valueOf(Math.abs((int) ((Byte) obj).byteValue()));
        }
        if (obj instanceof Short) {
            return Integer.valueOf(Math.abs((int) ((Short) obj).shortValue()));
        }
        if (obj instanceof Double) {
            return Double.valueOf(Math.abs(((Double) obj).doubleValue()));
        }
        if (obj instanceof Float) {
            return Float.valueOf(Math.abs(((Float) obj).floatValue()));
        }
        if (obj instanceof BigDecimal) {
            return ((BigDecimal) obj).abs();
        }
        if (obj instanceof BigInteger) {
            return ((BigInteger) obj).abs();
        }
        if (!(obj instanceof List)) {
            throw new JSONException("abs not support " + obj);
        }
        List list = (List) obj;
        JSONArray jSONArray = new JSONArray(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object objAbs = list.get(i11);
            if (objAbs instanceof Double) {
                objAbs = Double.valueOf(Math.abs(((Double) objAbs).doubleValue()));
            } else if (objAbs instanceof Float) {
                objAbs = Float.valueOf(Math.abs(((Float) objAbs).floatValue()));
            } else if (objAbs instanceof BigDecimal) {
                objAbs = ((BigDecimal) objAbs).abs();
            } else if (objAbs instanceof BigInteger) {
                objAbs = ((BigInteger) objAbs).abs();
            }
            jSONArray.add(objAbs);
        }
        return jSONArray;
    }

    /* renamed from: c */
    public static Object m9935c(Object obj) {
        if (obj instanceof Double) {
            return Double.valueOf(Math.ceil(((Double) obj).doubleValue()));
        }
        if (obj instanceof Float) {
            return Double.valueOf(Math.ceil(((Float) obj).floatValue()));
        }
        if (obj instanceof BigDecimal) {
            return ((BigDecimal) obj).setScale(0, RoundingMode.CEILING);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj2 = list.get(i11);
                if (obj2 instanceof Double) {
                    list.set(i11, Double.valueOf(Math.floor(((Double) obj2).doubleValue())));
                } else if (obj2 instanceof Float) {
                    list.set(i11, Double.valueOf(Math.floor(((Float) obj2).floatValue())));
                } else if (obj2 instanceof BigDecimal) {
                    list.set(i11, ((BigDecimal) obj2).setScale(0, RoundingMode.FLOOR));
                }
            }
        }
        return obj;
    }

    /* renamed from: g */
    public static boolean m9938g(Object obj, String str) {
        if (obj == null) {
            return false;
        }
        return m9923B(str).mo9956f(obj);
    }

    /* renamed from: k */
    public static Object m9941k(Object obj) {
        return Boolean.valueOf(obj != null);
    }

    /* renamed from: v */
    public static Object m9944v(Object obj) {
        if (obj instanceof Double) {
            return Double.valueOf(Math.floor(((Double) obj).doubleValue()));
        }
        if (obj instanceof Float) {
            return Double.valueOf(Math.floor(((Float) obj).floatValue()));
        }
        if (obj instanceof BigDecimal) {
            return ((BigDecimal) obj).setScale(0, RoundingMode.FLOOR);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj2 = list.get(i11);
                if (obj2 instanceof Double) {
                    list.set(i11, Double.valueOf(Math.floor(((Double) obj2).doubleValue())));
                } else if (obj2 instanceof Float) {
                    list.set(i11, Double.valueOf(Math.floor(((Float) obj2).floatValue())));
                } else if (obj2 instanceof BigDecimal) {
                    list.set(i11, ((BigDecimal) obj2).setScale(0, RoundingMode.FLOOR));
                }
            }
        }
        return obj;
    }

    /* renamed from: F */
    public void m9945F(Map<Object, String> map, Map<String, Object> map2, String str, Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Class<?> cls;
        if (obj == null) {
            return;
        }
        if (map.put(obj, str) == null || (cls = obj.getClass()) == String.class || cls == Boolean.class || cls == Character.class || cls == UUID.class || (obj instanceof Enum) || (obj instanceof Number) || (obj instanceof Date)) {
            map2.put(str, obj);
            if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    if (key instanceof String) {
                        m9945F(map, map2, str + C3734b.f7400h + key, entry.getValue());
                    }
                }
                return;
            }
            int i11 = 0;
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m9945F(map, map2, str + "[" + i11 + "]", it.next());
                    i11++;
                }
                return;
            }
            Class<?> cls2 = obj.getClass();
            if (cls2.isArray()) {
                int length = Array.getLength(obj);
                while (i11 < length) {
                    m9945F(map, map2, str + "[" + i11 + "]", Array.get(obj, i11));
                    i11++;
                }
                return;
            }
            if (C40917c7.m166020m(cls2)) {
                return;
            }
            InterfaceC41010o2 interfaceC41010o2M10361m = m9967x().m10361m(cls2);
            if (interfaceC41010o2M10361m instanceof C41018p2) {
                try {
                    for (Map.Entry<String, Object> entry2 : ((C41018p2) interfaceC41010o2M10361m).m166132e(obj).entrySet()) {
                        String key2 = entry2.getKey();
                        if (key2 != null) {
                            m9945F(map, map2, str + C3734b.f7400h + key2, entry2.getValue());
                        }
                    }
                } catch (Exception e11) {
                    throw new JSONException("toJSON error", e11);
                }
            }
        }
    }

    /* renamed from: Q */
    public void m9950Q(Object obj, Function function) {
        mo9949P(obj, new C3790c(function));
    }

    /* renamed from: T */
    public JSONPath m9953T(JSONReader.C3837b c3837b) {
        this.f7499a = c3837b;
        return this;
    }

    /* renamed from: U */
    public JSONPath m9954U(JSONWriter.C3839a c3839a) {
        this.f7500b = c3839a;
        return this;
    }

    public final String toString() {
        return this.f7501c;
    }

    /* renamed from: w */
    public JSONReader.C3837b m9966w() {
        if (this.f7499a == null) {
            this.f7499a = C3885l.m10600d();
        }
        return this.f7499a;
    }

    /* renamed from: x */
    public JSONWriter.C3839a m9967x() {
        if (this.f7500b == null) {
            this.f7500b = C3885l.m10606j();
        }
        return this.f7500b;
    }

    public JSONPath(String str, Feature... featureArr) {
        this.f7501c = str;
        long j11 = 0;
        for (Feature feature : featureArr) {
            j11 |= feature.mask;
        }
        this.f7502d = j11;
    }

    /* renamed from: G */
    public static String m9927G(String str, String str2) {
        Object objM10507r = C3853d.m10507r(str);
        m9923B(str2).mo9946I(objM10507r);
        return C3853d.m10462Z0(objM10507r);
    }

    /* renamed from: H */
    public static void m9928H(Object obj, String str) {
        m9923B(str).mo9946I(obj);
    }

    /* renamed from: J */
    public static Object m9929J(Object obj, String str, Object obj2) {
        m9923B(str).mo9947L(obj, obj2);
        return obj;
    }

    /* renamed from: K */
    public static String m9930K(String str, String str2, Object obj) {
        Object objM10507r = C3853d.m10507r(str);
        m9923B(str2).mo9947L(objM10507r, obj);
        return C3853d.m10462Z0(objM10507r);
    }

    /* renamed from: N */
    public static Object m9931N(Object obj, String str, BiFunction biFunction) {
        m9923B(str).mo9949P(obj, biFunction);
        return obj;
    }

    /* renamed from: O */
    public static Object m9932O(Object obj, String str, Function function) {
        m9923B(str).m9950Q(obj, function);
        return obj;
    }

    @Deprecated
    /* renamed from: d */
    public static JSONPath m9936d(String str) {
        return m9923B(str);
    }

    /* renamed from: e */
    public static JSONPath m9937e(String str, Class cls) {
        return C3885l.m10612p().mo10623a(cls, m9923B(str));
    }

    /* renamed from: i */
    public static Object m9939i(Object obj, String str) {
        return m9923B(str).mo9957h(obj);
    }

    /* renamed from: j */
    public static Object m9940j(String str, String str2) {
        return m9942m(str, str2);
    }

    /* renamed from: m */
    public static Object m9942m(String str, String str2) {
        return m9923B(str2).mo9958l(JSONReader.m9991A1(str));
    }

    /* renamed from: n */
    public static Object m9943n(String str, String str2, Feature... featureArr) {
        return m9924C(str2, featureArr).mo9958l(JSONReader.m9991A1(str));
    }

    /* renamed from: b */
    public void m9955b(Object obj, Object... objArr) {
        Object objMo9957h = mo9957h(obj);
        if (objMo9957h == null) {
            mo9947L(obj, JSONArray.m9909of(objArr));
            return;
        }
        if (objMo9957h instanceof Collection) {
            Collection collection = (Collection) objMo9957h;
            for (Object obj2 : objArr) {
                collection.add(obj2);
            }
        }
    }

    /* renamed from: o */
    public void mo9959o(JSONReader jSONReader, InterfaceC3996ga interfaceC3996ga) {
        Object objMo9958l = mo9958l(jSONReader);
        if (objMo9958l == null) {
            interfaceC3996ga.mo10825b();
            return;
        }
        if (objMo9958l instanceof Number) {
            interfaceC3996ga.mo10829f((Number) objMo9958l);
            return;
        }
        if (objMo9958l instanceof String) {
            interfaceC3996ga.accept((String) objMo9958l);
            return;
        }
        if (objMo9958l instanceof Boolean) {
            interfaceC3996ga.mo10824a(((Boolean) objMo9958l).booleanValue());
            return;
        }
        if (objMo9958l instanceof Map) {
            interfaceC3996ga.mo10827d((Map) objMo9958l);
        } else {
            if (objMo9958l instanceof List) {
                interfaceC3996ga.mo10826c((List) objMo9958l);
                return;
            }
            throw new JSONException("TODO : " + objMo9958l.getClass());
        }
    }

    /* renamed from: p */
    public Integer m9960p(JSONReader jSONReader) {
        int iMo9961q = mo9961q(jSONReader);
        if (jSONReader.f7650h) {
            return null;
        }
        return Integer.valueOf(iMo9961q);
    }

    /* renamed from: q */
    public int mo9961q(JSONReader jSONReader) {
        Object objMo9958l = mo9958l(jSONReader);
        if (objMo9958l == null) {
            jSONReader.f7650h = true;
            return 0;
        }
        if (objMo9958l instanceof Number) {
            return ((Number) objMo9958l).intValue();
        }
        Function functionM10678s = C3885l.m10613q().m10678s(objMo9958l.getClass(), Integer.TYPE);
        if (functionM10678s != null) {
            return ((Integer) functionM10678s.apply(objMo9958l)).intValue();
        }
        throw new JSONException("can not convert to int : " + objMo9958l);
    }

    /* renamed from: r */
    public Long m9962r(JSONReader jSONReader) {
        long jMo9963s = mo9963s(jSONReader);
        if (jSONReader.f7650h) {
            return null;
        }
        return Long.valueOf(jMo9963s);
    }

    /* renamed from: s */
    public long mo9963s(JSONReader jSONReader) {
        Object objMo9958l = mo9958l(jSONReader);
        if (objMo9958l == null) {
            jSONReader.f7650h = true;
            return 0L;
        }
        if (objMo9958l instanceof Number) {
            return ((Number) objMo9958l).longValue();
        }
        Function functionM10678s = C3885l.m10613q().m10678s(objMo9958l.getClass(), Long.TYPE);
        if (functionM10678s != null) {
            return ((Long) functionM10678s.apply(objMo9958l)).longValue();
        }
        throw new JSONException("can not convert to long : " + objMo9958l);
    }

    /* renamed from: u */
    public void mo9965u(JSONReader jSONReader, InterfaceC3996ga interfaceC3996ga) {
        String strMo9964t = mo9964t(jSONReader);
        if (strMo9964t == null) {
            interfaceC3996ga.mo10825b();
        } else {
            interfaceC3996ga.accept(strMo9964t.toString());
        }
    }
}
