package p389x1;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.alipay.a;
import org.json.alipay.b;
import p284n2.C6273f;
import p399y1.C7800a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7730e {

    /* renamed from: a */
    public static List<InterfaceC7734i> f23757a;

    static {
        ArrayList arrayList = new ArrayList();
        f23757a = arrayList;
        arrayList.add(new C7737l());
        f23757a.add(new C7729d());
        f23757a.add(new C7728c());
        f23757a.add(new C7733h());
        f23757a.add(new C7736k());
        f23757a.add(new C7727b());
        f23757a.add(new C7726a());
        f23757a.add(new C7732g());
    }

    /* renamed from: a */
    public static final <T> T m25343a(Object obj, Type type) {
        T t9;
        for (InterfaceC7734i interfaceC7734i : f23757a) {
            if (interfaceC7734i.mo25340a(C7800a.m25742a(type)) && (t9 = (T) interfaceC7734i.mo25341b(obj, type)) != null) {
                return t9;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final Object m25344b(String str, Type type) {
        a bVar;
        if (str == null || str.length() == 0) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("[") && strTrim.endsWith("]")) {
            bVar = new a(strTrim);
        } else {
            if (!strTrim.startsWith("{") || !strTrim.endsWith(C6273f.f19310d)) {
                return m25343a(strTrim, type);
            }
            bVar = new b(strTrim);
        }
        return m25343a(bVar, type);
    }
}
