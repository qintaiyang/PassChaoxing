package p1104xz;

import android.content.Context;
import com.chaoxing.input.ime.widget.RimeInputLayout;
import gd.C33335b;
import gd.C33336c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p1067wz.C41253b;
import p1067wz.C41254c;
import p1152zc.C41921b;
import p1152zc.C41923d;
import p1152zc.C41924e;
import p682jd.C35137c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xz.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41499c {
    /* renamed from: b */
    public static C33336c m167915b(Map<String, ?> map) {
        try {
            C33336c c33336c = new C33336c();
            Map map2 = (Map) map.get("key_category");
            if (map2 == null) {
                return null;
            }
            c33336c.f127862a = C41921b.m169589e(map2, "show_category");
            c33336c.f127863b = C41921b.m169609y(map2, "category_round_corner");
            c33336c.f127864c = C41921b.m169609y(map2, "category_round_stoke_width");
            c33336c.f127865d = C41921b.m169592h(map2, "category_round_stoke_color");
            c33336c.f127866e = C41921b.m169592h(map2, "category_back_color");
            ArrayList arrayList = new ArrayList();
            List list = (List) map2.get("groups");
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Map map3 = (Map) map.get((String) it.next());
                    C33335b c33335b = new C33335b();
                    c33335b.f127845a = C41921b.m169583C(map3, "id");
                    c33335b.f127846b = C41921b.m169583C(map3, "name");
                    c33335b.f127847c = C41921b.m169603s(map3, "ascii_mode");
                    c33335b.f127848d = C41921b.m169603s(map3, "index");
                    c33335b.f127849e = C41921b.m169603s(map3, "rows");
                    c33335b.f127850f = C41921b.m169603s(map3, "columns");
                    c33335b.f127851g = C41921b.m169599o(map3, "weight");
                    c33335b.f127853i = C41921b.m169609y(map3, "round_corner");
                    c33335b.f127854j = C41921b.m169609y(map3, "round_stoke_width");
                    c33335b.f127855k = C41921b.m169592h(map3, "round_stoke_color");
                    c33335b.f127856l = C41921b.m169592h(map3, "back_color");
                    List list2 = (List) map3.get("keys");
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new C41253b((Map) it2.next()));
                    }
                    c33335b.f127852h = arrayList2;
                    arrayList.add(c33335b);
                }
                c33336c.f127867f = arrayList;
            }
            return c33336c;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static void m167914a(Context context, C41254c c41254c) {
        try {
            Map<String, ?> mapM169621f = C41924e.m169615b().m169621f(c41254c.f149872b);
            c41254c.f149873c = mapM169621f;
            c41254c.f149875e = C41921b.m169609y(mapM169621f, RimeInputLayout.f24680o);
            int iM169592h = C41921b.m169592h(mapM169621f, "keyboard_back_color");
            c41254c.f149889s = iM169592h;
            c41254c.f149888r = C41923d.m169613a(iM169592h);
            float fM169609y = C41921b.m169609y(mapM169621f, "round_corner");
            c41254c.f149884n = fM169609y;
            if (fM169609y == 0.0f) {
                c41254c.f149884n = C41921b.m169608x("round_corner", 5);
            }
            c41254c.f149885o = C41921b.m169609y(mapM169621f, "key_text_offset_y");
            c41254c.f149886p = C41921b.m169609y(mapM169621f, "key_symbol_offset_y");
            c41254c.f149887q = C41921b.m169609y(mapM169621f, "key_correct");
            c41254c.f149892v = C41921b.m169584D(mapM169621f, "label_transform", "none");
            c41254c.f149890t = C41921b.m169604t(mapM169621f, "ascii_mode", 1);
            c41254c.f149891u = C41921b.m169590f(mapM169621f, "reset_ascii_mode", false);
            c41254c.f149893w = C41921b.m169590f(mapM169621f, "lock", false);
            c41254c.f149894x = C41921b.m169590f(mapM169621f, "auto_layout", true);
            c41254c.f149895y = m167915b(mapM169621f);
            m167916c(context, c41254c);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public static boolean m167917d(C41254c c41254c, int i11) {
        if (c41254c.f149874d == i11) {
            return false;
        }
        c41254c.f149874d = i11;
        if (c41254c.f149871a == 2) {
            return true;
        }
        Map<String, ?> mapM169621f = C41924e.m169615b().m169621f(c41254c.f149872b);
        c41254c.f149876f = (c41254c.f149874d - c41254c.m166937p()) - c41254c.m166938q();
        float fM169599o = C41921b.m169599o(mapM169621f, "width");
        int i12 = c41254c.f149876f;
        float f11 = (fM169599o * i12) / 100.0f;
        c41254c.f149882l = f11;
        if (f11 == 0.0f) {
            c41254c.f149882l = (i12 * C41921b.m169597m("key_width")) / 100.0f;
        }
        float fM169610z = C41921b.m169610z(mapM169621f, "height", 0.0f);
        c41254c.f149883m = fM169610z;
        if (fM169610z == 0.0f) {
            c41254c.f149883m = C41921b.m169607w("key_height");
        }
        return true;
    }

    /* renamed from: c */
    public static void m167916c(Context context, C41254c c41254c) {
        Map<String, ?> mapM169621f = C41924e.m169615b().m169621f(c41254c.f149872b);
        List<?> listM169606v = C41921b.m169606v(mapM169621f, "padding");
        if (listM169606v != null) {
            int[] iArr = c41254c.f149877g;
            for (int i11 = 0; i11 < iArr.length && i11 < listM169606v.size(); i11++) {
                iArr[i11] = C35137c.m139326a(context, Float.parseFloat((String) listM169606v.get(i11)));
            }
        }
        List<?> listM169606v2 = C41921b.m169606v(mapM169621f, "padding_land");
        if (listM169606v2 != null) {
            int[] iArr2 = c41254c.f149878h;
            for (int i12 = 0; i12 < iArr2.length && i12 < listM169606v2.size(); i12++) {
                iArr2[i12] = C35137c.m139326a(context, Float.parseFloat((String) listM169606v2.get(i12)));
            }
        }
        List<?> listM169606v3 = C41921b.m169606v(mapM169621f, "gap");
        if (listM169606v3 != null) {
            int[] iArr3 = c41254c.f149879i;
            for (int i13 = 0; i13 < iArr3.length && i13 < listM169606v3.size(); i13++) {
                iArr3[i13] = C35137c.m139326a(context, Float.parseFloat((String) listM169606v3.get(i13)));
            }
        }
        List<?> listM169606v4 = C41921b.m169606v(mapM169621f, "gap_land");
        if (listM169606v4 != null) {
            int[] iArr4 = c41254c.f149880j;
            for (int i14 = 0; i14 < iArr4.length && i14 < listM169606v4.size(); i14++) {
                iArr4[i14] = C35137c.m139326a(context, Float.parseFloat((String) listM169606v4.get(i14)));
            }
        }
    }
}
