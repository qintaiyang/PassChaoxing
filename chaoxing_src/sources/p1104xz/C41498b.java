package p1104xz;

import android.content.Context;
import com.chaoxing.input.CInput;
import com.coremedia.iso.boxes.TrackReferenceTypeBox;
import java.util.Map;
import p1067wz.C41253b;
import p1152zc.C41921b;
import p682jd.C35137c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xz.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41498b {
    /* renamed from: a */
    public static void m167913a(C41253b c41253b, Map<String, Object> map) {
        try {
            c41253b.f149823i = C41921b.m169584D(map, "label", "");
            c41253b.f149814C = C41921b.m169584D(map, "label_symbol", "");
            c41253b.f149824j = C41921b.m169584D(map, TrackReferenceTypeBox.TYPE1, "");
            if (map.containsKey("send_bindings")) {
                c41253b.f149817c = C41921b.m169590f(map, "send_bindings", true);
            }
            c41253b.f149832r = C41921b.m169610z(map, "key_text_size", 0.0f);
            c41253b.f149833s = C41921b.m169610z(map, "symbol_text_size", 0.0f);
            c41253b.f149828n = C41921b.m169592h(map, "key_text_color");
            c41253b.f149830p = C41921b.m169592h(map, "hilited_key_text_color");
            c41253b.f149825k = C41921b.m169583C(map, "key_back_drawable");
            c41253b.f149826l = C41921b.m169592h(map, "key_back_color");
            c41253b.f149827m = C41921b.m169592h(map, "hilited_key_back_color");
            c41253b.f149829o = C41921b.m169592h(map, "key_symbol_color");
            c41253b.f149831q = C41921b.m169592h(map, "hilited_key_symbol_color");
            c41253b.f149834t = C41921b.m169610z(map, "round_corner", 0.0f);
            Context contextM28644e = CInput.m28633f().m28644e();
            if (C41921b.m169600p(map, "key_text_offset_x", -1.0f) >= 0.0f) {
                c41253b.f149835u = C35137c.m139326a(contextM28644e, r2);
            }
            if (C41921b.m169600p(map, "key_text_offset_y", -1.0f) >= 0.0f) {
                c41253b.f149836v = C35137c.m139326a(contextM28644e, r2);
            }
            if (C41921b.m169600p(map, "key_symbol_offset_x", -1.0f) >= 0.0f) {
                c41253b.f149837w = C35137c.m139326a(contextM28644e, r2);
            }
            if (C41921b.m169600p(map, "key_symbol_offset_y", -1.0f) >= 0.0f) {
                c41253b.f149838x = C35137c.m139326a(contextM28644e, r6);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
