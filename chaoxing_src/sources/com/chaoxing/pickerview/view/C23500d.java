package com.chaoxing.pickerview.view;

import android.view.View;
import com.chaoxing.pickerview.TimePickerView;
import com.chaoxing.pickerview.lib.WheelView;
import com.fanzhou.C25727R;
import iq.C34950b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import p691jq.InterfaceC35181c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.pickerview.view.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23500d {

    /* renamed from: t */
    public static DateFormat f87261t = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: u */
    public static final int f87262u = 1900;

    /* renamed from: v */
    public static final int f87263v = 2100;

    /* renamed from: w */
    public static final int f87264w = 1;

    /* renamed from: x */
    public static final int f87265x = 12;

    /* renamed from: y */
    public static final int f87266y = 1;

    /* renamed from: z */
    public static final int f87267z = 31;

    /* renamed from: a */
    public View f87268a;

    /* renamed from: b */
    public WheelView f87269b;

    /* renamed from: c */
    public WheelView f87270c;

    /* renamed from: d */
    public int f87271d;

    /* renamed from: l */
    public int f87279l;

    /* renamed from: n */
    public int f87281n;

    /* renamed from: o */
    public int f87282o;

    /* renamed from: p */
    public int f87283p;

    /* renamed from: r */
    public WheelView.DividerType f87285r;

    /* renamed from: s */
    public c f87286s;

    /* renamed from: f */
    public int f87273f = 1900;

    /* renamed from: g */
    public int f87274g = 2100;

    /* renamed from: h */
    public int f87275h = 1;

    /* renamed from: i */
    public int f87276i = 12;

    /* renamed from: j */
    public int f87277j = 1;

    /* renamed from: k */
    public int f87278k = 31;

    /* renamed from: m */
    public int f87280m = 18;

    /* renamed from: q */
    public float f87284q = 1.6f;

    /* renamed from: e */
    public TimePickerView.Type f87272e = TimePickerView.Type.HOURS_MINS;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.d$a */
    public class a implements InterfaceC35181c {
        public a() {
        }

        @Override // p691jq.InterfaceC35181c
        /* renamed from: a */
        public void mo51030a(int index) {
            if (C23500d.this.f87286s != null) {
                C23500d.this.f87286s.mo78338b(index);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.d$b */
    public class b implements InterfaceC35181c {
        public b() {
        }

        @Override // p691jq.InterfaceC35181c
        /* renamed from: a */
        public void mo51030a(int index) {
            if (C23500d.this.f87286s != null) {
                C23500d.this.f87286s.mo78337a(index);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.d$c */
    public interface c {
        /* renamed from: a */
        void mo78337a(int min);

        /* renamed from: b */
        void mo78338b(int hour);
    }

    /* renamed from: b */
    public String m94514b() {
        return new StringBuffer().toString();
    }

    /* renamed from: c */
    public View m94515c() {
        return this.f87268a;
    }

    /* renamed from: d */
    public void m94516d(Boolean isCenterLabel) {
        this.f87269b.m94415g(isCenterLabel);
        this.f87270c.m94415g(isCenterLabel);
    }

    /* renamed from: e */
    public final void m94517e() {
        this.f87269b.setTextSize(this.f87280m);
        this.f87270c.setTextSize(this.f87280m);
    }

    /* renamed from: f */
    public void m94518f(boolean cyclic) {
        this.f87269b.setCyclic(cyclic);
        this.f87270c.setCyclic(cyclic);
    }

    /* renamed from: g */
    public final void m94519g() {
        this.f87269b.setDividerColor(this.f87283p);
        this.f87270c.setDividerColor(this.f87283p);
    }

    /* renamed from: h */
    public void m94520h(int dividerColor) {
        this.f87283p = dividerColor;
        m94519g();
    }

    /* renamed from: i */
    public final void m94521i() {
        this.f87269b.setDividerType(this.f87285r);
        this.f87270c.setDividerType(this.f87285r);
    }

    /* renamed from: j */
    public void m94522j(WheelView.DividerType dividerType) {
        this.f87285r = dividerType;
        m94521i();
    }

    /* renamed from: k */
    public void m94523k(int gravity) {
        this.f87271d = gravity;
        this.f87269b.setGravity(gravity);
        this.f87270c.setGravity(gravity);
    }

    /* renamed from: l */
    public void m94524l(int gravity) {
        this.f87271d = gravity;
        this.f87269b.setGravity(5);
    }

    /* renamed from: m */
    public void m94525m(String label_hours, String label_mins) {
        if (label_hours != null) {
            this.f87269b.setLabel(label_hours);
        } else {
            this.f87269b.setLabel(this.f87268a.getContext().getString(C25727R.string.pickerview_hours));
        }
        if (label_mins != null) {
            this.f87270c.setLabel(label_mins);
        } else {
            this.f87270c.setLabel(this.f87268a.getContext().getString(C25727R.string.pickerview_minutes));
        }
    }

    /* renamed from: n */
    public final void m94526n() {
        this.f87269b.setLineSpacingMultiplier(this.f87284q);
        this.f87270c.setLineSpacingMultiplier(this.f87284q);
    }

    /* renamed from: o */
    public void m94527o(float lineSpacingMultiplier) {
        this.f87284q = lineSpacingMultiplier;
        m94526n();
    }

    /* renamed from: p */
    public void m94528p(int gravity) {
        this.f87271d = gravity;
        this.f87270c.setGravity(3);
    }

    /* renamed from: q */
    public void m94529q(c onScrollIdleSelectDateListener) {
        this.f87286s = onScrollIdleSelectDateListener;
    }

    /* renamed from: r */
    public void m94530r(int padding) {
        this.f87270c.setPaddingLeft(padding);
    }

    /* renamed from: s */
    public void m94531s(int padding) {
        this.f87269b.setPaddingRight(padding);
    }

    /* renamed from: t */
    public void m94532t(int h11, final int m11) {
        this.f87269b.setAdapter(new C34950b(0, 23));
        this.f87269b.setCurrentItem(h11);
        this.f87270c.setAdapter(new C34950b(0, 59));
        this.f87270c.setCurrentItem(m11);
        m94517e();
        this.f87269b.setOnItemSelectedListener(new a());
        this.f87270c.setOnItemSelectedListener(new b());
    }

    /* renamed from: u */
    public final void m94533u() {
        this.f87269b.setTextColorCenter(this.f87282o);
        this.f87270c.setTextColorCenter(this.f87282o);
    }

    /* renamed from: v */
    public void m94534v(int textColorCenter) {
        this.f87282o = textColorCenter;
        m94533u();
    }

    /* renamed from: w */
    public final void m94535w() {
        this.f87269b.setTextColorOut(this.f87281n);
        this.f87270c.setTextColorOut(this.f87281n);
    }

    /* renamed from: x */
    public void m94536x(int textColorOut) {
        this.f87281n = textColorOut;
        m94535w();
    }

    /* renamed from: y */
    public void m94537y(View view) {
        this.f87268a = view;
    }

    public C23500d(WheelView hour, WheelView min) {
        this.f87269b = hour;
        this.f87270c = min;
    }
}
