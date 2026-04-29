package p1070x1;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.alipay.C38428a;
import org.json.alipay.C38429b;
import p1107y1.C41510a;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41269e {

    /* renamed from: a */
    public static List<InterfaceC41273i> f149971a;

    static {
        ArrayList arrayList = new ArrayList();
        f149971a = arrayList;
        arrayList.add(new C41276l());
        f149971a.add(new C41268d());
        f149971a.add(new C41267c());
        f149971a.add(new C41272h());
        f149971a.add(new C41275k());
        f149971a.add(new C41266b());
        f149971a.add(new C41265a());
        f149971a.add(new C41271g());
    }

    /* renamed from: a */
    public static final <T> T m167039a(Object obj, Type type) {
        T t11;
        for (InterfaceC41273i interfaceC41273i : f149971a) {
            if (interfaceC41273i.mo167036a(C41510a.m167926a(type)) && (t11 = (T) interfaceC41273i.mo167037b(obj, type)) != null) {
                return t11;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final Object m167040b(String str, Type type) {
        Object c38429b;
        if (str == null || str.length() == 0) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("[") && strTrim.endsWith("]")) {
            c38429b = new C38428a(strTrim);
        } else {
            if (!strTrim.startsWith("{") || !strTrim.endsWith(C37850f.f139769d)) {
                return m167039a(strTrim, type);
            }
            c38429b = new C38429b(strTrim);
        }
        return m167039a(c38429b, type);
    }
}
