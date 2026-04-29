package p389x1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.alipay.a;
import org.json.alipay.b;
import p399y1.C7800a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7731f {

    /* renamed from: a */
    public static List<InterfaceC7735j> f23758a;

    static {
        ArrayList arrayList = new ArrayList();
        f23758a = arrayList;
        arrayList.add(new C7737l());
        f23758a.add(new C7729d());
        f23758a.add(new C7728c());
        f23758a.add(new C7733h());
        f23758a.add(new C7727b());
        f23758a.add(new C7726a());
        f23758a.add(new C7732g());
    }

    /* renamed from: a */
    public static String m25345a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objM25346b = m25346b(obj);
        if (C7800a.m25743b(objM25346b.getClass())) {
            return b.c(objM25346b.toString());
        }
        if (Collection.class.isAssignableFrom(objM25346b.getClass())) {
            return new a((List) objM25346b).toString();
        }
        if (Map.class.isAssignableFrom(objM25346b.getClass())) {
            return new b((Map) objM25346b).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + objM25346b.getClass());
    }

    /* renamed from: b */
    public static Object m25346b(Object obj) {
        Object objMo25339a;
        if (obj == null) {
            return null;
        }
        for (InterfaceC7735j interfaceC7735j : f23758a) {
            if (interfaceC7735j.mo25340a(obj.getClass()) && (objMo25339a = interfaceC7735j.mo25339a(obj)) != null) {
                return objMo25339a;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}
