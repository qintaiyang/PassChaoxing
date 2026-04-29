package com.chaoxing.pickerview.view;

import android.view.View;
import com.chaoxing.pickerview.lib.WheelView;
import com.fanzhou.C25727R;
import iq.C34949a;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import p691jq.InterfaceC35181c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.pickerview.view.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23501e {

    /* renamed from: m */
    public static DateFormat f87289m = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: a */
    public View f87290a;

    /* renamed from: b */
    public WheelView f87291b;

    /* renamed from: c */
    public int f87292c;

    /* renamed from: e */
    public int f87294e;

    /* renamed from: f */
    public int f87295f;

    /* renamed from: g */
    public int f87296g;

    /* renamed from: i */
    public int f87298i;

    /* renamed from: j */
    public WheelView.DividerType f87299j;

    /* renamed from: k */
    public List<String> f87300k;

    /* renamed from: l */
    public b f87301l;

    /* renamed from: d */
    public int f87293d = 18;

    /* renamed from: h */
    public float f87297h = 1.6f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.e$a */
    public class a implements InterfaceC35181c {
        public a() {
        }

        @Override // p691jq.InterfaceC35181c
        /* renamed from: a */
        public void mo51030a(int index) {
            if (C23501e.this.f87301l != null) {
                C23501e.this.f87301l.m94562b(index);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.e$b */
    public interface b {
        /* renamed from: a */
        void m94561a(int min);

        /* renamed from: b */
        void m94562b(int hour);
    }

    /* renamed from: b */
    public int m94539b() {
        return this.f87291b.getCurrentItem();
    }

    /* renamed from: c */
    public String m94540c() {
        return this.f87300k.get(this.f87291b.getCurrentItem());
    }

    /* renamed from: d */
    public View m94541d() {
        return this.f87290a;
    }

    /* renamed from: e */
    public void m94542e(Boolean isCenterLabel) {
        this.f87291b.m94415g(isCenterLabel);
    }

    /* renamed from: f */
    public final void m94543f() {
        this.f87291b.setTextSize(this.f87293d);
    }

    /* renamed from: g */
    public void m94544g(boolean cyclic) {
        this.f87291b.setCyclic(cyclic);
    }

    /* renamed from: h */
    public final void m94545h() {
        this.f87291b.setDividerColor(this.f87296g);
    }

    /* renamed from: i */
    public void m94546i(int dividerColor) {
        this.f87296g = dividerColor;
        m94545h();
    }

    /* renamed from: j */
    public final void m94547j() {
        this.f87291b.setDividerType(this.f87299j);
    }

    /* renamed from: k */
    public void m94548k(WheelView.DividerType dividerType) {
        this.f87299j = dividerType;
        m94547j();
    }

    /* renamed from: l */
    public void m94549l(int gravity) {
        this.f87292c = gravity;
        this.f87291b.setGravity(gravity);
    }

    /* renamed from: m */
    public void m94550m(int index) {
        this.f87298i = index;
        this.f87291b.setCurrentItem(index);
    }

    /* renamed from: n */
    public void m94551n(String label_hours) {
        if (label_hours != null) {
            this.f87291b.setLabel(label_hours);
        } else {
            this.f87291b.setLabel(this.f87290a.getContext().getString(C25727R.string.pickerview_hours));
        }
    }

    /* renamed from: o */
    public final void m94552o() {
        this.f87291b.setLineSpacingMultiplier(this.f87297h);
    }

    /* renamed from: p */
    public void m94553p(float lineSpacingMultiplier) {
        this.f87297h = lineSpacingMultiplier;
        m94552o();
    }

    /* renamed from: q */
    public void m94554q(b onScrollIdleSelectDateListener) {
        this.f87301l = onScrollIdleSelectDateListener;
    }

    /* renamed from: r */
    public void m94555r() {
        WheelView wheelView = this.f87291b;
        List<String> list = this.f87300k;
        wheelView.setAdapter(new C34949a(list, list.size()));
        this.f87291b.setCurrentItem(this.f87298i);
        this.f87291b.setOnItemSelectedListener(new a());
    }

    /* renamed from: s */
    public final void m94556s() {
        this.f87291b.setTextColorCenter(this.f87295f);
    }

    /* renamed from: t */
    public void m94557t(int textColorCenter) {
        this.f87295f = textColorCenter;
        m94556s();
    }

    /* renamed from: u */
    public final void m94558u() {
        this.f87291b.setTextColorOut(this.f87294e);
    }

    /* renamed from: v */
    public void m94559v(int textColorOut) {
        this.f87294e = textColorOut;
        m94558u();
    }

    /* renamed from: w */
    public void m94560w(View view) {
        this.f87290a = view;
        this.f87291b = (WheelView) view.findViewById(C25727R.id.text);
    }

    public C23501e(List<String> data, View view, int index) {
        new ArrayList();
        this.f87300k = data;
        m94560w(view);
        m94555r();
    }
}
