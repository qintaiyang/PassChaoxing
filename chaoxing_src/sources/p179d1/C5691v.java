package p179d1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;
import p398y0.InterfaceC7799e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5691v {

    /* renamed from: e */
    public static final String f17657e = C5676g.m19084a(InterfaceC7799e.class);

    /* renamed from: f */
    public static final Map<String, String> f17658f;

    /* renamed from: a */
    public final String f17659a;

    /* renamed from: b */
    public final Class<?>[] f17660b;

    /* renamed from: c */
    public C5685p f17661c = null;

    /* renamed from: d */
    public boolean f17662d;

    static {
        HashMap map = new HashMap();
        map.put("int", "I");
        map.put(TypedValues.Custom.S_BOOLEAN, "Z");
        map.put("byte", "B");
        map.put("char", "C");
        map.put("short", ExifInterface.LATITUDE_SOUTH);
        map.put(TypedValues.Custom.S_FLOAT, "F");
        map.put("long", "J");
        map.put("double", "D");
        f17658f = map;
    }

    /* renamed from: b */
    public String[] m19180b() {
        C5685p c5685p = this.f17661c;
        return (c5685p == null || !c5685p.f17455e) ? new String[0] : c5685p.m19133a().split(",");
    }

    /* renamed from: c */
    public void m19181c(String str) {
        if (f17657e.equals(str)) {
            this.f17662d = true;
        }
    }

    /* renamed from: d */
    public C5685p m19182d(int i9, String str, String str2) {
        if (this.f17661c != null || !str.equals(this.f17659a)) {
            return null;
        }
        C5690u[] c5690uArrM19173a = C5690u.m19173a(str2);
        int i10 = 0;
        for (C5690u c5690u : c5690uArrM19173a) {
            String strM19176c = c5690u.m19176c();
            if ("long".equals(strM19176c) || "double".equals(strM19176c)) {
                i10++;
            }
        }
        if (c5690uArrM19173a.length != this.f17660b.length) {
            return null;
        }
        for (int i11 = 0; i11 < c5690uArrM19173a.length; i11++) {
            if (!m19179a(c5690uArrM19173a[i11], this.f17660b[i11].getName())) {
                return null;
            }
        }
        C5685p c5685p = new C5685p(!Modifier.isStatic(i9) ? 1 : 0, c5690uArrM19173a.length + i10);
        this.f17661c = c5685p;
        return c5685p;
    }

    public C5691v(String str, Class<?>[] clsArr) {
        this.f17659a = str;
        this.f17660b = clsArr;
    }

    /* renamed from: a */
    public final boolean m19179a(C5690u c5690u, String str) {
        String strM19176c = c5690u.m19176c();
        StringBuilder sb = new StringBuilder();
        while (strM19176c.endsWith("[]")) {
            sb.append('[');
            strM19176c = strM19176c.substring(0, strM19176c.length() - 2);
        }
        if (sb.length() != 0) {
            Map<String, String> map = f17658f;
            if (map.containsKey(strM19176c)) {
                sb.append(map.get(strM19176c));
                strM19176c = sb.toString();
            } else {
                sb.append('L');
                sb.append(strM19176c);
                sb.append(';');
                strM19176c = sb.toString();
            }
        }
        return strM19176c.equals(str);
    }
}
