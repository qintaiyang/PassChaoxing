package p1070x1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.alipay.C38428a;
import org.json.alipay.C38429b;
import p1107y1.C41510a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41270f {

    /* renamed from: a */
    public static List<InterfaceC41274j> f149972a;

    static {
        ArrayList arrayList = new ArrayList();
        f149972a = arrayList;
        arrayList.add(new C41276l());
        f149972a.add(new C41268d());
        f149972a.add(new C41267c());
        f149972a.add(new C41272h());
        f149972a.add(new C41266b());
        f149972a.add(new C41265a());
        f149972a.add(new C41271g());
    }

    /* renamed from: a */
    public static String m167041a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objM167042b = m167042b(obj);
        if (C41510a.m167927b(objM167042b.getClass())) {
            return C38429b.m158129c(objM167042b.toString());
        }
        if (Collection.class.isAssignableFrom(objM167042b.getClass())) {
            return new C38428a((Collection) objM167042b).toString();
        }
        if (Map.class.isAssignableFrom(objM167042b.getClass())) {
            return new C38429b((Map) objM167042b).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + objM167042b.getClass());
    }

    /* renamed from: b */
    public static Object m167042b(Object obj) {
        Object objMo167035a;
        if (obj == null) {
            return null;
        }
        for (InterfaceC41274j interfaceC41274j : f149972a) {
            if (interfaceC41274j.mo167036a(obj.getClass()) && (objMo167035a = interfaceC41274j.mo167035a(obj)) != null) {
                return objMo167035a;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}
