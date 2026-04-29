package p584ft;

import com.chaoxing.mobile.note.dao.C17340l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33143c {
    /* renamed from: b */
    public static boolean m134568b(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return ((Class) obj.getClass().getField(C17340l.f61902g).get(null)).isPrimitive();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static void m134569c(String[] args) {
        System.out.println(m134568b(12));
        System.out.println(m134568b("12"));
    }

    /* renamed from: a */
    public static boolean m134567a(Class clz) {
        try {
            if (clz.isPrimitive()) {
                return true;
            }
            return ((Class) clz.getField(C17340l.f61902g).get(null)).isPrimitive();
        } catch (Exception unused) {
            return false;
        }
    }
}
