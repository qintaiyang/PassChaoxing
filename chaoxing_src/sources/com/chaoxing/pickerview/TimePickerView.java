package com.chaoxing.pickerview;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.pickerview.lib.WheelView;
import com.chaoxing.pickerview.view.C23497a;
import com.chaoxing.pickerview.view.C23499c;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import p691jq.InterfaceC35179a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TimePickerView extends C23497a implements View.OnClickListener {

    /* renamed from: b1 */
    public static final String f87045b1 = "submit";

    /* renamed from: c1 */
    public static final String f87046c1 = "cancel";

    /* renamed from: A */
    public Button f87047A;

    /* renamed from: B */
    public TextView f87048B;

    /* renamed from: C */
    public InterfaceC23491b f87049C;

    /* renamed from: C0 */
    public boolean f87050C0;

    /* renamed from: D */
    public C23499c.e f87051D;

    /* renamed from: E */
    public int f87052E;

    /* renamed from: F */
    public Type f87053F;

    /* renamed from: G */
    public String f87054G;

    /* renamed from: H */
    public String f87055H;

    /* renamed from: I */
    public String f87056I;

    /* renamed from: J */
    public int f87057J;

    /* renamed from: K */
    public int f87058K;

    /* renamed from: L */
    public int f87059L;

    /* renamed from: M */
    public int f87060M;

    /* renamed from: N */
    public int f87061N;

    /* renamed from: O */
    public int f87062O;

    /* renamed from: P */
    public int f87063P;

    /* renamed from: P0 */
    public String f87064P0;

    /* renamed from: Q */
    public int f87065Q;

    /* renamed from: R */
    public Calendar f87066R;

    /* renamed from: S */
    public Calendar f87067S;

    /* renamed from: T */
    public Calendar f87068T;

    /* renamed from: U */
    public int f87069U;

    /* renamed from: V */
    public int f87070V;

    /* renamed from: V0 */
    public String f87071V0;

    /* renamed from: W */
    public boolean f87072W;

    /* renamed from: W0 */
    public String f87073W0;

    /* renamed from: X */
    public boolean f87074X;

    /* renamed from: X0 */
    public String f87075X0;

    /* renamed from: Y */
    public boolean f87076Y;

    /* renamed from: Y0 */
    public String f87077Y0;

    /* renamed from: Z */
    public int f87078Z;

    /* renamed from: Z0 */
    public String f87079Z0;

    /* renamed from: a0 */
    public int f87080a0;

    /* renamed from: a1 */
    public WheelView.DividerType f87081a1;

    /* renamed from: b0 */
    public int f87082b0;

    /* renamed from: c0 */
    public float f87083c0;

    /* renamed from: w */
    public int f87084w;

    /* renamed from: x */
    public InterfaceC35179a f87085x;

    /* renamed from: y */
    public C23499c f87086y;

    /* renamed from: z */
    public Button f87087z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        ALL,
        YEAR_MONTH_DAY,
        HOURS_MINS,
        MONTH_DAY_HOUR_MIN,
        YEAR_MONTH,
        YEAR_MONTH_DAY_HOUR_MIN,
        YEAR
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.TimePickerView$a */
    public static class C23490a {

        /* renamed from: A */
        public int f87088A;

        /* renamed from: B */
        public int f87089B;

        /* renamed from: C */
        public int f87090C;

        /* renamed from: D */
        public WheelView.DividerType f87091D;

        /* renamed from: F */
        public boolean f87093F;

        /* renamed from: G */
        public String f87094G;

        /* renamed from: H */
        public String f87095H;

        /* renamed from: I */
        public String f87096I;

        /* renamed from: J */
        public String f87097J;

        /* renamed from: K */
        public String f87098K;

        /* renamed from: L */
        public String f87099L;

        /* renamed from: b */
        public InterfaceC35179a f87101b;

        /* renamed from: c */
        public Context f87102c;

        /* renamed from: d */
        public InterfaceC23491b f87103d;

        /* renamed from: e */
        public C23499c.e f87104e;

        /* renamed from: h */
        public String f87107h;

        /* renamed from: i */
        public String f87108i;

        /* renamed from: j */
        public String f87109j;

        /* renamed from: k */
        public int f87110k;

        /* renamed from: l */
        public int f87111l;

        /* renamed from: m */
        public int f87112m;

        /* renamed from: n */
        public int f87113n;

        /* renamed from: o */
        public int f87114o;

        /* renamed from: s */
        public Calendar f87118s;

        /* renamed from: t */
        public Calendar f87119t;

        /* renamed from: u */
        public Calendar f87120u;

        /* renamed from: v */
        public int f87121v;

        /* renamed from: w */
        public int f87122w;

        /* renamed from: a */
        public int f87100a = C25727R.layout.cx_pickerview_time;

        /* renamed from: f */
        public Type f87105f = Type.ALL;

        /* renamed from: g */
        public int f87106g = 17;

        /* renamed from: p */
        public int f87115p = 17;

        /* renamed from: q */
        public int f87116q = 18;

        /* renamed from: r */
        public int f87117r = 18;

        /* renamed from: x */
        public boolean f87123x = false;

        /* renamed from: y */
        public boolean f87124y = true;

        /* renamed from: z */
        public boolean f87125z = true;

        /* renamed from: E */
        public float f87092E = 1.6f;

        /* renamed from: M */
        public TimePickerView m94380M() {
            return new TimePickerView(this);
        }

        /* renamed from: N */
        public C23490a m94381N(int gravity) {
            this.f87106g = gravity;
            return this;
        }

        /* renamed from: O */
        public C23490a m94382O(boolean isCenterLabel) {
            this.f87125z = isCenterLabel;
            return this;
        }

        /* renamed from: P */
        public C23490a m94383P(boolean cyclic) {
            this.f87123x = cyclic;
            return this;
        }

        /* renamed from: Q */
        public C23490a m94384Q(boolean isDialog) {
            this.f87093F = isDialog;
            return this;
        }

        /* renamed from: R */
        public C23490a m94385R(int Color_Background_Wheel) {
            this.f87113n = Color_Background_Wheel;
            return this;
        }

        /* renamed from: S */
        public C23490a m94386S(int Color_Cancel) {
            this.f87111l = Color_Cancel;
            return this;
        }

        /* renamed from: T */
        public C23490a m94387T(String Str_Cancel) {
            this.f87108i = Str_Cancel;
            return this;
        }

        /* renamed from: U */
        public C23490a m94388U(int Size_Content) {
            this.f87117r = Size_Content;
            return this;
        }

        /* renamed from: V */
        public C23490a m94389V(Calendar date) {
            this.f87118s = date;
            return this;
        }

        /* renamed from: W */
        public C23490a m94390W(int dividerColor) {
            this.f87090C = dividerColor;
            return this;
        }

        /* renamed from: X */
        public C23490a m94391X(WheelView.DividerType dividerType) {
            this.f87091D = dividerType;
            return this;
        }

        /* renamed from: Y */
        public C23490a m94392Y(String label_year, String label_month, String label_day, String label_hours, String label_mins, String label_seconds) {
            this.f87094G = label_year;
            this.f87095H = label_month;
            this.f87096I = label_day;
            this.f87097J = label_hours;
            this.f87098K = label_mins;
            this.f87099L = label_seconds;
            return this;
        }

        /* renamed from: Z */
        public C23490a m94393Z(int res, InterfaceC35179a customListener) {
            this.f87100a = res;
            this.f87101b = customListener;
            return this;
        }

        /* renamed from: a0 */
        public C23490a m94394a0(float lineSpacingMultiplier) {
            this.f87092E = lineSpacingMultiplier;
            return this;
        }

        /* renamed from: b0 */
        public C23490a m94395b0(C23499c.e onScrollIdleSelectDateListener) {
            this.f87104e = onScrollIdleSelectDateListener;
            return this;
        }

        /* renamed from: c0 */
        public C23490a m94396c0(boolean cancelable) {
            this.f87124y = cancelable;
            return this;
        }

        /* renamed from: d0 */
        public C23490a m94397d0(Calendar startDate, Calendar endDate) {
            this.f87119t = startDate;
            this.f87120u = endDate;
            return this;
        }

        /* renamed from: e0 */
        public C23490a m94398e0(int startYear, int endYear) {
            this.f87121v = startYear;
            this.f87122w = endYear;
            return this;
        }

        /* renamed from: f0 */
        public C23490a m94399f0(int Size_Submit_Cancel) {
            this.f87115p = Size_Submit_Cancel;
            return this;
        }

        /* renamed from: g0 */
        public C23490a m94400g0(int Color_Submit) {
            this.f87110k = Color_Submit;
            return this;
        }

        /* renamed from: h0 */
        public C23490a m94401h0(String Str_Submit) {
            this.f87107h = Str_Submit;
            return this;
        }

        /* renamed from: i0 */
        public C23490a m94402i0(int textColorCenter) {
            this.f87089B = textColorCenter;
            return this;
        }

        /* renamed from: j0 */
        public C23490a m94403j0(int textColorOut) {
            this.f87088A = textColorOut;
            return this;
        }

        /* renamed from: k0 */
        public C23490a m94404k0(int Color_Background_Title) {
            this.f87114o = Color_Background_Title;
            return this;
        }

        /* renamed from: l0 */
        public C23490a m94405l0(int Color_Title) {
            this.f87112m = Color_Title;
            return this;
        }

        /* renamed from: m0 */
        public C23490a m94406m0(int Size_Title) {
            this.f87116q = Size_Title;
            return this;
        }

        /* renamed from: n0 */
        public C23490a m94407n0(String Str_Title) {
            this.f87109j = Str_Title;
            return this;
        }

        /* renamed from: o0 */
        public C23490a m94408o0(Type type) {
            this.f87105f = type;
            return this;
        }

        public C23490a(Context context, InterfaceC23491b listener) {
            this.f87102c = context;
            this.f87103d = listener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.TimePickerView$b */
    public interface InterfaceC23491b {
        /* renamed from: M */
        void mo56619M(Date date, View v11);
    }

    /* renamed from: x */
    private void m94335x(Context context) {
        int i11;
        m94439p(this.f87074X);
        m94436l();
        m94434j();
        m94435k();
        InterfaceC35179a interfaceC35179a = this.f87085x;
        if (interfaceC35179a == null) {
            LayoutInflater.from(context).inflate(C25727R.layout.cx_pickerview_time, this.f87179c);
            this.f87048B = (TextView) m94431g(C25727R.id.tvTitle);
            this.f87087z = (Button) m94431g(C25727R.id.btnSubmit);
            this.f87047A = (Button) m94431g(C25727R.id.btnCancel);
            this.f87087z.setTag("submit");
            this.f87047A.setTag("cancel");
            this.f87087z.setOnClickListener(this);
            this.f87047A.setOnClickListener(this);
            this.f87087z.setText(TextUtils.isEmpty(this.f87054G) ? context.getResources().getString(C25727R.string.pickerview_submit) : this.f87054G);
            this.f87047A.setText(TextUtils.isEmpty(this.f87055H) ? context.getResources().getString(C25727R.string.pickerview_cancel) : this.f87055H);
            this.f87048B.setText(TextUtils.isEmpty(this.f87056I) ? "" : this.f87056I);
            Button button = this.f87087z;
            int i12 = this.f87057J;
            if (i12 == 0) {
                i12 = this.f87183g;
            }
            button.setTextColor(i12);
            Button button2 = this.f87047A;
            int i13 = this.f87058K;
            if (i13 == 0) {
                i13 = this.f87183g;
            }
            button2.setTextColor(i13);
            TextView textView = this.f87048B;
            int i14 = this.f87059L;
            if (i14 == 0) {
                i14 = this.f87186j;
            }
            textView.setTextColor(i14);
            this.f87087z.setTextSize(this.f87062O);
            this.f87047A.setTextSize(this.f87062O);
            this.f87048B.setTextSize(this.f87063P);
            RelativeLayout relativeLayout = (RelativeLayout) m94431g(C25727R.id.rv_topbar);
            int i15 = this.f87061N;
            if (i15 == 0) {
                i15 = this.f87185i;
            }
            relativeLayout.setBackgroundColor(i15);
        } else {
            interfaceC35179a.mo97835a(LayoutInflater.from(context).inflate(this.f87084w, this.f87179c));
        }
        LinearLayout linearLayout = (LinearLayout) m94431g(C25727R.id.timepicker);
        int i16 = this.f87060M;
        if (i16 == 0) {
            i16 = this.f87187k;
        }
        linearLayout.setBackgroundColor(i16);
        this.f87086y = new C23499c(linearLayout, this.f87053F, this.f87052E, this.f87065Q);
        int i17 = this.f87069U;
        if (i17 != 0 && (i11 = this.f87070V) != 0 && i17 <= i11) {
            m94337B();
        }
        Calendar calendar = this.f87067S;
        if (calendar == null || this.f87068T == null) {
            if (calendar != null && this.f87068T == null) {
                m94336A();
            } else if (calendar == null && this.f87068T != null) {
                m94336A();
            }
        } else if (calendar.getTimeInMillis() <= this.f87068T.getTimeInMillis()) {
            m94336A();
        }
        m94338C();
        this.f87086y.m94511y(this.f87064P0, this.f87071V0, this.f87073W0, this.f87075X0, this.f87077Y0, this.f87079Z0);
        m94442s(this.f87074X);
        this.f87086y.m94505s(this.f87072W);
        this.f87086y.m94507u(this.f87082b0);
        this.f87086y.m94509w(this.f87081a1);
        this.f87086y.m94486A(this.f87083c0);
        this.f87086y.m94496K(this.f87078Z);
        this.f87086y.m94494I(this.f87080a0);
        this.f87086y.m94503q(Boolean.valueOf(this.f87076Y));
        this.f87086y.m94487B(this.f87051D);
    }

    /* renamed from: A */
    public final void m94336A() {
        this.f87086y.m94490E(this.f87067S, this.f87068T);
        Calendar calendar = this.f87067S;
        if (calendar != null && this.f87068T != null) {
            Calendar calendar2 = this.f87066R;
            if (calendar2 == null || calendar2.getTimeInMillis() < this.f87067S.getTimeInMillis() || this.f87066R.getTimeInMillis() > this.f87068T.getTimeInMillis()) {
                this.f87066R = this.f87067S;
                return;
            }
            return;
        }
        if (calendar != null) {
            this.f87066R = calendar;
            return;
        }
        Calendar calendar3 = this.f87068T;
        if (calendar3 != null) {
            this.f87066R = calendar3;
        }
    }

    /* renamed from: B */
    public final void m94337B() {
        this.f87086y.m94492G(this.f87069U);
        this.f87086y.m94510x(this.f87070V);
    }

    @Override // com.chaoxing.pickerview.view.C23497a
    /* renamed from: m */
    public boolean mo94272m() {
        return this.f87050C0;
    }

    /* renamed from: w */
    public C23499c m94339w() {
        return this.f87086y;
    }

    /* renamed from: y */
    public void m94340y() throws ParseException {
        if (this.f87049C != null) {
            try {
                this.f87049C.mo56619M(C23499c.f87227x.parse(this.f87086y.m94501o()), this.f87196t);
            } catch (ParseException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: z */
    public void m94341z(Calendar date) {
        this.f87066R = date;
        m94338C();
    }

    public TimePickerView(C23490a builder) {
        super(builder.f87102c);
        this.f87052E = 17;
        this.f87083c0 = 1.6f;
        this.f87049C = builder.f87103d;
        this.f87051D = builder.f87104e;
        this.f87052E = builder.f87106g;
        this.f87053F = builder.f87105f;
        this.f87054G = builder.f87107h;
        this.f87055H = builder.f87108i;
        this.f87056I = builder.f87109j;
        this.f87057J = builder.f87110k;
        this.f87058K = builder.f87111l;
        this.f87059L = builder.f87112m;
        this.f87060M = builder.f87113n;
        this.f87061N = builder.f87114o;
        this.f87062O = builder.f87115p;
        this.f87063P = builder.f87116q;
        this.f87065Q = builder.f87117r;
        this.f87069U = builder.f87121v;
        this.f87070V = builder.f87122w;
        this.f87067S = builder.f87119t;
        this.f87068T = builder.f87120u;
        this.f87066R = builder.f87118s;
        this.f87072W = builder.f87123x;
        this.f87076Y = builder.f87125z;
        this.f87074X = builder.f87124y;
        this.f87064P0 = builder.f87094G;
        this.f87071V0 = builder.f87095H;
        this.f87073W0 = builder.f87096I;
        this.f87075X0 = builder.f87097J;
        this.f87077Y0 = builder.f87098K;
        this.f87079Z0 = builder.f87099L;
        this.f87080a0 = builder.f87089B;
        this.f87078Z = builder.f87088A;
        this.f87082b0 = builder.f87090C;
        this.f87085x = builder.f87101b;
        this.f87084w = builder.f87100a;
        this.f87083c0 = builder.f87092E;
        this.f87050C0 = builder.f87093F;
        this.f87081a1 = builder.f87091D;
        m94335x(builder.f87102c);
    }

    /* renamed from: C */
    public final void m94338C() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = this.f87066R;
        if (calendar2 == null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
            i11 = calendar.get(1);
            i12 = calendar.get(2);
            i13 = calendar.get(5);
            i14 = calendar.get(11);
            i15 = calendar.get(12);
            i16 = calendar.get(13);
        } else {
            i11 = calendar2.get(1);
            i12 = this.f87066R.get(2);
            i13 = this.f87066R.get(5);
            i14 = this.f87066R.get(11);
            i15 = this.f87066R.get(12);
            i16 = this.f87066R.get(13);
        }
        this.f87086y.m94489D(i11, i12, i13, i14, i15, i16);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws ParseException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (((String) v11.getTag()).equals("submit")) {
            m94340y();
        }
        m94428d();
        NBSActionInstrumentation.onClickEventExit();
    }
}
