package com.chaoxing.reader.util;

import com.chaoxing.core.C6759c;
import com.chaoxing.reader.C23724l;
import com.fanzhou.C25727R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C23894s {

    /* renamed from: a */
    public static List<C23724l> f89702a;

    /* renamed from: b */
    public static int f89703b;

    /* renamed from: c */
    public static int f89704c;

    /* renamed from: b */
    public static int m97232b(int state) {
        for (int i11 = 0; i11 < f89702a.size(); i11++) {
            if (state == f89702a.get(i11).m95863c()) {
                return i11;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static List<C23724l> m97231a() {
        return f89702a;
    }

    /* renamed from: c */
    public static int m97233c() {
        return f89703b;
    }

    /* renamed from: d */
    public static int m97234d() {
        return f89704c;
    }

    static {
        m97235e();
    }

    /* renamed from: e */
    public static void m97235e() {
        if (C6759c.m24570a() == null) {
            return;
        }
        f89702a = new ArrayList();
        C23724l c23724l = new C23724l();
        c23724l.m95872l(C25727R.string.page_mode_txt_book);
        c23724l.m95867g(C25727R.drawable.pm_page);
        c23724l.m95868h(C25727R.drawable.pm_page);
        c23724l.m95870j(C25727R.drawable.pm_sel);
        c23724l.m95871k(C25727R.drawable.pm_sel_night);
        c23724l.m95869i(1);
        f89702a.add(c23724l);
        C23724l c23724l2 = new C23724l();
        c23724l2.m95872l(C25727R.string.page_mode_txt_hor);
        c23724l2.m95867g(C25727R.drawable.pm_hor);
        c23724l2.m95868h(C25727R.drawable.pm_hor);
        c23724l2.m95870j(C25727R.drawable.pm_sel);
        c23724l2.m95871k(C25727R.drawable.pm_sel_night);
        c23724l2.m95869i(0);
        f89702a.add(c23724l2);
        f89703b = C25727R.drawable.pm_sel;
        f89704c = C25727R.drawable.pm_sel_night;
    }
}
