package com.baidu.location.p102b;

import android.location.Location;
import android.os.Bundle;
import com.baidu.location.p106f.C4238d;
import com.baidu.location.p110h.p112b.C4273b;
import java.util.ArrayList;
import java.util.Iterator;
import p284n2.C6273f;

/* renamed from: com.baidu.location.b.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4157h {

    /* renamed from: b */
    private static String f9138b = "NULL";

    /* renamed from: a */
    private boolean f9139a = false;

    /* renamed from: c */
    private long f9140c = -1;

    /* renamed from: d */
    private int f9141d = -1;

    /* renamed from: com.baidu.location.b.h$a */
    public static class a {

        /* renamed from: a */
        private static final C4157h f9142a = new C4157h();
    }

    /* renamed from: b */
    private String m9688b(Location location) {
        StringBuilder sb = new StringBuilder();
        sb.append(location.getAccuracy());
        sb.append("|");
        sb.append(C4238d.f9760a);
        sb.append("|");
        Bundle extras = location.getExtras();
        if (extras == null || !extras.containsKey("meanCn0")) {
            sb.append(-1);
        } else {
            sb.append(extras.get("meanCn0"));
        }
        sb.append("|");
        if (extras == null || !extras.containsKey("SourceType")) {
            sb.append(-1);
        } else {
            sb.append(extras.get("SourceType"));
        }
        sb.append("|");
        sb.append(f9138b);
        return sb.toString();
    }

    /* renamed from: a */
    public int m9690a(Location location) {
        if (location == null) {
            return -1;
        }
        this.f9140c = System.currentTimeMillis() / 1000;
        if (!m9692b()) {
            m9689d();
        }
        int iM9686a = m9692b() ? m9686a(m9688b(location)) : -1;
        this.f9141d = iM9686a;
        return iM9686a;
    }

    /* renamed from: a */
    private int m9686a(String str) {
        return C4151d.m9632a(str);
    }

    /* renamed from: b */
    public boolean m9692b() {
        return this.f9139a;
    }

    /* renamed from: a */
    public static C4157h m9687a() {
        return a.f9142a;
    }

    /* renamed from: d */
    private void m9689d() {
        String strM10553a = C4273b.m10552a().m10553a(C4273b.b.GPS_CHECKER_STATUS);
        if (strM10553a != null && C4151d.m9633a(strM10553a, C4149c.m9617a().f8993ca) == 0) {
            this.f9139a = true;
        }
    }

    /* renamed from: c */
    public void m9693c() {
        C4151d.m9635b();
        this.f9139a = false;
        f9138b = "";
        this.f9140c = -1L;
        this.f9141d = -1;
    }

    /* renamed from: a */
    public void m9691a(ArrayList<ArrayList<Float>> arrayList) {
        String string;
        StringBuilder sb = new StringBuilder();
        if (arrayList.size() == 0) {
            string = "NULL";
        } else {
            Iterator<ArrayList<Float>> it = arrayList.iterator();
            boolean z9 = true;
            while (it.hasNext()) {
                ArrayList<Float> next = it.next();
                if (next.size() == 6) {
                    if (z9) {
                        z9 = false;
                    } else {
                        sb.append(C6273f.f19308b);
                    }
                    sb.append(String.format("%.1f,", next.get(2)));
                    sb.append(String.format("%.0f", next.get(3)));
                }
            }
            string = sb.toString();
        }
        f9138b = string;
    }
}
