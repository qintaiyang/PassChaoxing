package p1104xz;

import android.content.Context;
import gd.C33334a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p1067wz.C41253b;
import p1152zc.C41921b;
import p1152zc.C41924e;
import p682jd.C35137c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41497a {
    /* renamed from: b */
    public static void m167912b(Context context, Map<String, ?> map, C33334a c33334a) {
        List<?> listM169606v = C41921b.m169606v(map, "padding");
        if (listM169606v != null) {
            int[] iArr = c33334a.f127837a;
            for (int i11 = 0; i11 < iArr.length && i11 < listM169606v.size(); i11++) {
                iArr[i11] = C35137c.m139326a(context, Float.parseFloat((String) listM169606v.get(i11)));
            }
        }
        List<?> listM169606v2 = C41921b.m169606v(map, "gap");
        if (listM169606v2 != null) {
            int[] iArr2 = c33334a.f127838b;
            for (int i12 = 0; i12 < iArr2.length && i12 < listM169606v2.size(); i12++) {
                iArr2[i12] = C35137c.m139326a(context, Float.parseFloat((String) listM169606v2.get(i12)));
            }
        }
    }

    /* renamed from: a */
    public static C33334a m167911a(Context context) {
        Map<String, ?> mapM169618c = C41924e.m169615b().m169618c();
        if (mapM169618c == null) {
            return null;
        }
        try {
            C33334a c33334a = new C33334a();
            m167912b(context, mapM169618c, c33334a);
            c33334a.f127839c = C41921b.m169599o(mapM169618c, "key_width");
            c33334a.f127840d = C41921b.m169609y(mapM169618c, "round_corner");
            c33334a.f127841e = C41921b.m169592h(mapM169618c, "candidate_back_color");
            c33334a.f127842f = C41921b.m169592h(mapM169618c, "page_back_color");
            c33334a.f127843g = C41921b.m169609y(mapM169618c, "key_correct");
            List<Map> list = (List) mapM169618c.get("keys");
            if (list != null) {
                c33334a.f127844h = new ArrayList();
                for (Map map : list) {
                    if (map.containsKey("click")) {
                        c33334a.f127844h.add(new C41253b(map));
                    }
                }
            }
            return c33334a;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
