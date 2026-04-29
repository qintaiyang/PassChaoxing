package p772n0;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Properties;
import p797o0.InterfaceC38037e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n0.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37835j {

    /* renamed from: e */
    public static final String f139700e = "fastjson.parser.deny";

    /* renamed from: f */
    public static final String f139701f = "fastjson.parser.autoTypeAccept";

    /* renamed from: g */
    public static C37835j f139702g = new C37835j((ClassLoader) null);

    /* renamed from: a */
    public ObjectReaderProvider f139703a;

    /* renamed from: b */
    public final boolean f139704b;

    /* renamed from: c */
    public boolean f139705c;

    /* renamed from: d */
    public boolean f139706d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n0.j$a */
    public interface a extends JSONReader.InterfaceC3836a {
        @Override // com.alibaba.fastjson2.JSONReader.InterfaceC3836a
        /* renamed from: c */
        Class<?> mo121c(String str, Class<?> cls, long j11);

        @Override // com.alibaba.fastjson2.JSONReader.InterfaceC3836a
        /* renamed from: e */
        Class<?> mo122e(long j11, Class<?> cls, long j12);

        /* renamed from: h */
        Class<?> m155651h(String str, Class<?> cls, int i11);
    }

    public C37835j() {
        this.f139704b = false;
    }

    /* renamed from: m */
    public static C37835j m155628m() {
        return f139702g;
    }

    /* renamed from: x */
    public static String[] m155630x(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str.split(",");
    }

    /* renamed from: b */
    public void m155632b(a aVar) {
        if (this.f139703a.m10668i() != null) {
            throw new JSONException("not support operation");
        }
        this.f139703a.m10655A(aVar);
    }

    /* renamed from: c */
    public void m155633c(String str) {
        this.f139703a.m10662c(str);
    }

    /* renamed from: d */
    public void m155634d(String str) {
        this.f139703a.m10662c(str);
    }

    /* renamed from: e */
    public final void m155635e(String[] strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            m155631a(str);
        }
    }

    /* renamed from: f */
    public final void m155636f(String[] strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            m155633c(str);
        }
    }

    /* renamed from: h */
    public void m155638h(Properties properties) {
        m155636f(m155630x(properties.getProperty(f139700e)));
        m155635e(m155630x(properties.getProperty(f139701f)));
    }

    /* renamed from: i */
    public InterfaceC38037e m155639i(Type type) {
        InterfaceC4144u3 interfaceC4144u3M10675p = this.f139703a.m10675p(type);
        return interfaceC4144u3M10675p instanceof InterfaceC38037e ? (InterfaceC38037e) interfaceC4144u3M10675p : new C37833h(interfaceC4144u3M10675p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public InterfaceC38037e m155640j(Class<?> cls, Type type) {
        if (type != 0) {
            cls = type;
        }
        InterfaceC4144u3 interfaceC4144u3M10675p = this.f139703a.m10675p(cls);
        return interfaceC4144u3M10675p instanceof InterfaceC38037e ? (InterfaceC38037e) interfaceC4144u3M10675p : new C37833h(interfaceC4144u3M10675p);
    }

    /* renamed from: k */
    public InterfaceC38037e m155641k(Type type) {
        InterfaceC4144u3 interfaceC4144u3M10675p = this.f139703a.m10675p(type);
        return interfaceC4144u3M10675p instanceof InterfaceC38037e ? (InterfaceC38037e) interfaceC4144u3M10675p : new C37833h(interfaceC4144u3M10675p);
    }

    /* renamed from: n */
    public ObjectReaderProvider m155642n() {
        ObjectReaderProvider objectReaderProvider = this.f139703a;
        return objectReaderProvider == null ? C3885l.m10613q() : objectReaderProvider;
    }

    /* renamed from: o */
    public boolean m155643o() {
        return this.f139705c;
    }

    /* renamed from: p */
    public boolean m155644p() {
        return this.f139706d;
    }

    /* renamed from: q */
    public boolean m155645q() {
        return ObjectReaderProvider.f7954n;
    }

    /* renamed from: t */
    public void m155647t(boolean z11) {
        this.f139705c = z11;
    }

    /* renamed from: u */
    public void m155648u(boolean z11) {
        this.f139706d = z11;
    }

    /* renamed from: w */
    public void m155650w(boolean z11) {
        if (z11 != ObjectReaderProvider.f7954n) {
            throw new JSONException("not support operation");
        }
    }

    public C37835j(ClassLoader classLoader) {
        this.f139704b = false;
    }

    /* renamed from: l */
    public static Field m155627l(String str, Map<String, Field> map) {
        Field field = map.get(str);
        if (field == null) {
            field = map.get("_" + str);
        }
        if (field == null) {
            field = map.get("m_" + str);
        }
        if (field == null) {
            char cCharAt = str.charAt(0);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                charArray[0] = (char) (charArray[0] - ' ');
                field = map.get(new String(charArray));
            }
            if (str.length() > 2) {
                char cCharAt2 = str.charAt(1);
                if (cCharAt >= 'a' && cCharAt <= 'z' && cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                    for (Map.Entry<String, Field> entry : map.entrySet()) {
                        if (str.equalsIgnoreCase(entry.getKey())) {
                            return entry.getValue();
                        }
                    }
                }
            }
        }
        return field;
    }

    /* renamed from: r */
    public static void m155629r(Class<?> cls, Map<String, Field> map) {
        for (Field field : cls.getDeclaredFields()) {
            String name = field.getName();
            if (!map.containsKey(name)) {
                map.put(name, field);
            }
        }
        if (cls.getSuperclass() != null && cls.getSuperclass() != Object.class) {
            m155629r(cls.getSuperclass(), map);
        }
    }

    /* renamed from: a */
    public void m155631a(String str) {
        m155642n().m10661b(str);
    }

    /* renamed from: g */
    public Class<?> m155637g(Class cls) {
        return C3885l.m10613q().m10664e(cls.getName(), null, 0L);
    }

    /* renamed from: s */
    public void m155646s(Type type, InterfaceC38037e interfaceC38037e) {
        m155642n().m10681v(type, interfaceC38037e);
    }

    public C37835j(boolean z11) {
        this.f139704b = z11;
    }

    @Deprecated
    /* renamed from: v */
    public void m155649v(ClassLoader classLoader) {
    }
}
