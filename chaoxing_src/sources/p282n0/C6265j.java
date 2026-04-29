package p282n0;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Properties;
import p292o0.InterfaceC6306e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n0.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6265j {

    /* renamed from: e */
    public static final String f19261e = "fastjson.parser.deny";

    /* renamed from: f */
    public static final String f19262f = "fastjson.parser.autoTypeAccept";

    /* renamed from: g */
    public static C6265j f19263g = new C6265j((ClassLoader) null);

    /* renamed from: a */
    public ObjectReaderProvider f19264a;

    /* renamed from: b */
    public final boolean f19265b;

    /* renamed from: c */
    public boolean f19266c;

    /* renamed from: d */
    public boolean f19267d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n0.j$a */
    public interface a extends JSONReader.a {
        /* renamed from: c */
        Class<?> m20852c(String str, Class<?> cls, long j9);

        /* renamed from: e */
        Class<?> m20853e(long j9, Class<?> cls, long j10);

        /* renamed from: h */
        Class<?> m20854h(String str, Class<?> cls, int i9);
    }

    public C6265j() {
        this.f19265b = false;
    }

    /* renamed from: m */
    public static C6265j m20829m() {
        return f19263g;
    }

    /* renamed from: x */
    public static String[] m20831x(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str.split(",");
    }

    /* renamed from: b */
    public void m20833b(a aVar) {
        if (this.f19264a.m7386i() != null) {
            throw new JSONException("not support operation");
        }
        this.f19264a.m7373A(aVar);
    }

    /* renamed from: c */
    public void m20834c(String str) {
        this.f19264a.m7380c(str);
    }

    /* renamed from: d */
    public void m20835d(String str) {
        this.f19264a.m7380c(str);
    }

    /* renamed from: e */
    public final void m20836e(String[] strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            m20832a(str);
        }
    }

    /* renamed from: f */
    public final void m20837f(String[] strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            m20834c(str);
        }
    }

    /* renamed from: h */
    public void m20839h(Properties properties) {
        m20837f(m20831x(properties.getProperty(f19261e)));
        m20836e(m20831x(properties.getProperty(f19262f)));
    }

    /* renamed from: i */
    public InterfaceC6306e m20840i(Type type) {
        InterfaceC3618u3 interfaceC3618u3M7393p = this.f19264a.m7393p(type);
        return interfaceC3618u3M7393p instanceof InterfaceC6306e ? (InterfaceC6306e) interfaceC3618u3M7393p : new C6263h(interfaceC3618u3M7393p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public InterfaceC6306e m20841j(Class<?> cls, Type type) {
        if (type != 0) {
            cls = type;
        }
        InterfaceC3618u3 interfaceC3618u3M7393p = this.f19264a.m7393p(cls);
        return interfaceC3618u3M7393p instanceof InterfaceC6306e ? (InterfaceC6306e) interfaceC3618u3M7393p : new C6263h(interfaceC3618u3M7393p);
    }

    /* renamed from: k */
    public InterfaceC6306e m20842k(Type type) {
        InterfaceC3618u3 interfaceC3618u3M7393p = this.f19264a.m7393p(type);
        return interfaceC3618u3M7393p instanceof InterfaceC6306e ? (InterfaceC6306e) interfaceC3618u3M7393p : new C6263h(interfaceC3618u3M7393p);
    }

    /* renamed from: n */
    public ObjectReaderProvider m20843n() {
        ObjectReaderProvider objectReaderProvider = this.f19264a;
        return objectReaderProvider == null ? C3359l.m7331q() : objectReaderProvider;
    }

    /* renamed from: o */
    public boolean m20844o() {
        return this.f19266c;
    }

    /* renamed from: p */
    public boolean m20845p() {
        return this.f19267d;
    }

    /* renamed from: q */
    public boolean m20846q() {
        return ObjectReaderProvider.f6227n;
    }

    /* renamed from: t */
    public void m20848t(boolean z9) {
        this.f19266c = z9;
    }

    /* renamed from: u */
    public void m20849u(boolean z9) {
        this.f19267d = z9;
    }

    /* renamed from: w */
    public void m20851w(boolean z9) {
        if (z9 != ObjectReaderProvider.f6227n) {
            throw new JSONException("not support operation");
        }
    }

    public C6265j(ClassLoader classLoader) {
        this.f19265b = false;
    }

    /* renamed from: l */
    public static Field m20828l(String str, Map<String, Field> map) {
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
    public static void m20830r(Class<?> cls, Map<String, Field> map) {
        for (Field field : cls.getDeclaredFields()) {
            String name = field.getName();
            if (!map.containsKey(name)) {
                map.put(name, field);
            }
        }
        if (cls.getSuperclass() != null && cls.getSuperclass() != Object.class) {
            m20830r(cls.getSuperclass(), map);
        }
    }

    /* renamed from: a */
    public void m20832a(String str) {
        m20843n().m7379b(str);
    }

    /* renamed from: g */
    public Class<?> m20838g(Class cls) {
        return C3359l.m7331q().m7382e(cls.getName(), null, 0L);
    }

    /* renamed from: s */
    public void m20847s(Type type, InterfaceC6306e interfaceC6306e) {
        m20843n().m7399v(type, interfaceC6306e);
    }

    public C6265j(boolean z9) {
        this.f19265b = z9;
    }

    @Deprecated
    /* renamed from: v */
    public void m20850v(ClassLoader classLoader) {
    }
}
