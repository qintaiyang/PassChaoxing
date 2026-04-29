package p1118yc;

import android.content.Context;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFont;
import java.util.HashMap;
import java.util.Iterator;
import lc.C37432a;
import lc.InterfaceC37433b;
import p681jc.C35132b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41623a {

    /* renamed from: a */
    public HashMap<String, C37432a> f151093a = new HashMap<>();

    /* renamed from: a */
    public void m168535a() {
        Iterator<String> it = this.f151093a.keySet().iterator();
        while (it.hasNext()) {
            C37432a c37432a = this.f151093a.get(it.next());
            if (c37432a != null) {
                c37432a.cancel();
            }
        }
        this.f151093a.clear();
    }

    /* renamed from: b */
    public void m168536b(Context context, WatermarkFont watermarkFont, InterfaceC37433b.a aVar) {
        if (this.f151093a.containsKey(watermarkFont.getUrl())) {
            return;
        }
        C37432a c37432a = new C37432a();
        c37432a.mo153761a(watermarkFont.getUrl());
        c37432a.mo153763c(C35132b.m139301b(context).getAbsolutePath());
        c37432a.mo153762b(watermarkFont.getName());
        c37432a.mo153764d(aVar);
        this.f151093a.put(watermarkFont.getUrl(), c37432a);
    }
}
