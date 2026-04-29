package com.xiaomi.clientreport.processor;

import android.content.Context;
import android.text.TextUtils;
import com.coremedia.iso.boxes.PerformerBox;
import com.xiaomi.clientreport.data.C31820a;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.push.C31907bl;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.clientreport.processor.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31823b implements IPerfProcessor {

    /* renamed from: a */
    protected Context f121758a;

    /* renamed from: a */
    private HashMap<String, HashMap<String, C31820a>> f121759a;

    @Override // com.xiaomi.clientreport.processor.InterfaceC31824c
    /* renamed from: a */
    public void mo128278a() throws Throwable {
        C31907bl.m128801a(this.f121758a, PerformerBox.TYPE, "perfUploading");
        File[] fileArrM128806a = C31907bl.m128806a(this.f121758a, "perfUploading");
        if (fileArrM128806a == null || fileArrM128806a.length <= 0) {
            return;
        }
        for (File file : fileArrM128806a) {
            if (file != null) {
                List<String> listM128293a = C31826e.m128293a(this.f121758a, file.getAbsolutePath());
                file.delete();
                mo128287a(listM128293a);
            }
        }
    }

    @Override // com.xiaomi.clientreport.processor.InterfaceC31825d
    /* renamed from: b */
    public void mo128283b() throws IOException {
        HashMap<String, HashMap<String, C31820a>> map = this.f121759a;
        if (map == null) {
            return;
        }
        if (map.size() > 0) {
            Iterator<String> it = this.f121759a.keySet().iterator();
            while (it.hasNext()) {
                HashMap<String, C31820a> map2 = this.f121759a.get(it.next());
                if (map2 != null && map2.size() > 0) {
                    C31820a[] c31820aArr = new C31820a[map2.size()];
                    map2.values().toArray(c31820aArr);
                    m128288a(c31820aArr);
                }
            }
        }
        this.f121759a.clear();
    }

    @Override // com.xiaomi.clientreport.processor.IPerfProcessor
    public void setPerfMap(HashMap<String, HashMap<String, C31820a>> map) {
        this.f121759a = map;
    }

    public C31823b(Context context) {
        this.f121758a = context;
    }

    /* renamed from: c */
    private String m128286c(C31820a c31820a) {
        String strM128285b = m128285b(c31820a);
        if (TextUtils.isEmpty(strM128285b)) {
            return null;
        }
        for (int i11 = 0; i11 < 20; i11++) {
            String str = strM128285b + i11;
            if (C31907bl.m128804a(this.f121758a, str)) {
                return str;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void mo128287a(List<String> list) {
        C31907bl.m128802a(this.f121758a, list);
    }

    /* renamed from: a */
    public void m128288a(C31820a[] c31820aArr) throws IOException {
        String strM128286c = m128286c(c31820aArr[0]);
        if (TextUtils.isEmpty(strM128286c)) {
            return;
        }
        C31826e.m128295a(strM128286c, c31820aArr);
    }

    /* renamed from: b */
    private String m128285b(C31820a c31820a) {
        String str;
        int i11 = c31820a.production;
        String str2 = c31820a.clientInterfaceId;
        if (i11 > 0 && !TextUtils.isEmpty(str2)) {
            str = String.valueOf(i11) + "#" + str2;
        } else {
            str = "";
        }
        File file = new File(this.f121758a.getFilesDir(), PerformerBox.TYPE);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str).getAbsolutePath();
    }

    @Override // com.xiaomi.clientreport.processor.InterfaceC31825d
    /* renamed from: a */
    public void mo128280a(C31820a c31820a) {
        if ((c31820a instanceof PerfClientReport) && this.f121759a != null) {
            PerfClientReport perfClientReport = (PerfClientReport) c31820a;
            String strM128284a = m128284a((C31820a) perfClientReport);
            String strM128291a = C31826e.m128291a(perfClientReport);
            HashMap<String, C31820a> map = this.f121759a.get(strM128284a);
            if (map == null) {
                map = new HashMap<>();
            }
            PerfClientReport perfClientReport2 = (PerfClientReport) map.get(strM128291a);
            if (perfClientReport2 != null) {
                perfClientReport.perfCounts += perfClientReport2.perfCounts;
                perfClientReport.perfLatencies += perfClientReport2.perfLatencies;
            }
            map.put(strM128291a, perfClientReport);
            this.f121759a.put(strM128284a, map);
        }
    }

    /* renamed from: a */
    public static String m128284a(C31820a c31820a) {
        return String.valueOf(c31820a.production) + "#" + c31820a.clientInterfaceId;
    }
}
