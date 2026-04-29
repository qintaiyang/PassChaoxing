package p501d1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;
import p1106y0.InterfaceC41506e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32373v {

    /* renamed from: e */
    public static final String f125314e = C32358g.m131839a(InterfaceC41506e.class);

    /* renamed from: f */
    public static final Map<String, String> f125315f;

    /* renamed from: a */
    public final String f125316a;

    /* renamed from: b */
    public final Class<?>[] f125317b;

    /* renamed from: c */
    public C32367p f125318c = null;

    /* renamed from: d */
    public boolean f125319d;

    static {
        HashMap map = new HashMap();
        map.put("int", "I");
        map.put(TypedValues.Custom.S_BOOLEAN, "Z");
        map.put("byte", NBSSpanMetricUnit.Byte);
        map.put("char", "C");
        map.put("short", ExifInterface.LATITUDE_SOUTH);
        map.put(TypedValues.Custom.S_FLOAT, "F");
        map.put("long", "J");
        map.put("double", "D");
        f125315f = map;
    }

    /* renamed from: b */
    public String[] m131935b() {
        C32367p c32367p = this.f125318c;
        return (c32367p == null || !c32367p.f125112e) ? new String[0] : c32367p.m131888a().split(",");
    }

    /* renamed from: c */
    public void m131936c(String str) {
        if (f125314e.equals(str)) {
            this.f125319d = true;
        }
    }

    /* renamed from: d */
    public C32367p m131937d(int i11, String str, String str2) {
        if (this.f125318c != null || !str.equals(this.f125316a)) {
            return null;
        }
        C32372u[] c32372uArrM131928a = C32372u.m131928a(str2);
        int i12 = 0;
        for (C32372u c32372u : c32372uArrM131928a) {
            String strM131931c = c32372u.m131931c();
            if ("long".equals(strM131931c) || "double".equals(strM131931c)) {
                i12++;
            }
        }
        if (c32372uArrM131928a.length != this.f125317b.length) {
            return null;
        }
        for (int i13 = 0; i13 < c32372uArrM131928a.length; i13++) {
            if (!m131934a(c32372uArrM131928a[i13], this.f125317b[i13].getName())) {
                return null;
            }
        }
        C32367p c32367p = new C32367p(!Modifier.isStatic(i11) ? 1 : 0, c32372uArrM131928a.length + i12);
        this.f125318c = c32367p;
        return c32367p;
    }

    public C32373v(String str, Class<?>[] clsArr) {
        this.f125316a = str;
        this.f125317b = clsArr;
    }

    /* renamed from: a */
    public final boolean m131934a(C32372u c32372u, String str) {
        String strM131931c = c32372u.m131931c();
        StringBuilder sb2 = new StringBuilder();
        while (strM131931c.endsWith(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
            sb2.append('[');
            strM131931c = strM131931c.substring(0, strM131931c.length() - 2);
        }
        if (sb2.length() != 0) {
            Map<String, String> map = f125315f;
            if (map.containsKey(strM131931c)) {
                sb2.append(map.get(strM131931c));
                strM131931c = sb2.toString();
            } else {
                sb2.append('L');
                sb2.append(strM131931c);
                sb2.append(';');
                strM131931c = sb2.toString();
            }
        }
        return strM131931c.equals(str);
    }
}
