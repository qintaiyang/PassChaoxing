package com.baidu.location.p135b;

import android.location.Location;
import android.os.Bundle;
import com.baidu.location.p139f.C4764d;
import com.baidu.location.p143h.p145b.C4799b;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.baidu.location.b.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4683h {

    /* renamed from: b */
    private static String f10865b = "NULL";

    /* renamed from: a */
    private boolean f10866a = false;

    /* renamed from: c */
    private long f10867c = -1;

    /* renamed from: d */
    private int f10868d = -1;

    /* renamed from: com.baidu.location.b.h$a */
    public static class a {

        /* renamed from: a */
        private static final C4683h f10869a = new C4683h();
    }

    /* renamed from: b */
    private String m12969b(Location location) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(location.getAccuracy());
        sb2.append("|");
        sb2.append(C4764d.f11487a);
        sb2.append("|");
        Bundle extras = location.getExtras();
        if (extras == null || !extras.containsKey("meanCn0")) {
            sb2.append(-1);
        } else {
            sb2.append(extras.get("meanCn0"));
        }
        sb2.append("|");
        if (extras == null || !extras.containsKey("SourceType")) {
            sb2.append(-1);
        } else {
            sb2.append(extras.get("SourceType"));
        }
        sb2.append("|");
        sb2.append(f10865b);
        return sb2.toString();
    }

    /* renamed from: a */
    public int m12971a(Location location) {
        if (location == null) {
            return -1;
        }
        this.f10867c = System.currentTimeMillis() / 1000;
        if (!m12973b()) {
            m12970d();
        }
        int iM12967a = m12973b() ? m12967a(m12969b(location)) : -1;
        this.f10868d = iM12967a;
        return iM12967a;
    }

    /* renamed from: a */
    private int m12967a(String str) {
        return C4677d.m12913a(str);
    }

    /* renamed from: b */
    public boolean m12973b() {
        return this.f10866a;
    }

    /* renamed from: a */
    public static C4683h m12968a() {
        return a.f10869a;
    }

    /* renamed from: d */
    private void m12970d() {
        String strM13834a = C4799b.m13833a().m13834a(C4799b.b.GPS_CHECKER_STATUS);
        if (strM13834a != null && C4677d.m12914a(strM13834a, C4675c.m12898a().f10720ca) == 0) {
            this.f10866a = true;
        }
    }

    /* renamed from: c */
    public void m12974c() {
        C4677d.m12916b();
        this.f10866a = false;
        f10865b = "";
        this.f10867c = -1L;
        this.f10868d = -1;
    }

    /* renamed from: a */
    public void m12972a(ArrayList<ArrayList<Float>> arrayList) {
        String string;
        StringBuilder sb2 = new StringBuilder();
        if (arrayList.size() == 0) {
            string = "NULL";
        } else {
            Iterator<ArrayList<Float>> it = arrayList.iterator();
            boolean z11 = true;
            while (it.hasNext()) {
                ArrayList<Float> next = it.next();
                if (next.size() == 6) {
                    if (z11) {
                        z11 = false;
                    } else {
                        sb2.append(";");
                    }
                    sb2.append(String.format("%.1f,", next.get(2)));
                    sb2.append(String.format("%.0f", next.get(3)));
                }
            }
            string = sb2.toString();
        }
        f10865b = string;
    }
}
