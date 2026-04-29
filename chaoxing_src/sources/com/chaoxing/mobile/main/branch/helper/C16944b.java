package com.chaoxing.mobile.main.branch.helper;

import android.content.Context;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.main.branch.C16961r;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.branch.helper.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16944b {

    /* renamed from: c */
    public static C16944b f60256c;

    /* renamed from: a */
    public Timer f60257a = new Timer();

    /* renamed from: b */
    public List<Integer> f60258b = new ArrayList();

    /* renamed from: e */
    public int m65584e(int time) {
        for (int i11 = 0; i11 < this.f60258b.size(); i11++) {
            if (this.f60258b.get(i11).intValue() == time) {
                return i11;
            }
        }
        return 0;
    }

    /* renamed from: c */
    public static C16944b m65580c() {
        if (f60256c == null) {
            f60256c = new C16944b();
        }
        return f60256c;
    }

    /* renamed from: a */
    public void m65581a(Context context) {
        C16961r.m65661d(context, C16961r.f60312q);
    }

    /* renamed from: d */
    public List<Integer> m65583d() {
        return this.f60258b;
    }

    /* renamed from: f */
    public int m65585f(Context context) {
        return C16961r.m65660c(context, C16961r.f60312q, 90);
    }

    /* renamed from: g */
    public int m65586g(int position) {
        return (position < 0 || position >= this.f60258b.size()) ? this.f60258b.get(0).intValue() : this.f60258b.get(position).intValue();
    }

    /* renamed from: h */
    public boolean m65587h(Context context) {
        return C16961r.m65659b(context, C16961r.f60311p) == 1;
    }

    /* renamed from: i */
    public boolean m65588i(Context context) {
        return ((long) C16961r.m65660c(context, C16961r.f60312q, 0)) != 0;
    }

    /* renamed from: j */
    public void m65589j(Context context, int time) {
        C16961r.m65663f(context, C16961r.f60312q, time);
    }

    /* renamed from: k */
    public void m65590k(Context context, boolean z11) {
        C16961r.m65663f(context, C16961r.f60311p, z11 ? 1 : 0);
    }

    public C16944b() {
        for (int i11 = 4; i11 <= 12; i11++) {
            this.f60258b.add(Integer.valueOf(i11 * 10));
        }
    }

    /* renamed from: b */
    public void m65582b() {
        m65581a(C6759c.m24570a());
        m65590k(C6759c.m24570a(), false);
        C16943a.m65568j().m65579r();
    }
}
