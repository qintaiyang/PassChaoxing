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
import com.chaoxing.pickerview.view.C23501e;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p691jq.InterfaceC35179a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TextPickerView extends C23497a implements View.OnClickListener {

    /* renamed from: Y0 */
    public static final String f86971Y0 = "submit";

    /* renamed from: Z0 */
    public static final String f86972Z0 = "cancel";

    /* renamed from: A */
    public Button f86973A;

    /* renamed from: B */
    public TextView f86974B;

    /* renamed from: C */
    public InterfaceC23489b f86975C;

    /* renamed from: C0 */
    public String f86976C0;

    /* renamed from: D */
    public C23501e.b f86977D;

    /* renamed from: E */
    public int f86978E;

    /* renamed from: F */
    public Type f86979F;

    /* renamed from: G */
    public String f86980G;

    /* renamed from: H */
    public String f86981H;

    /* renamed from: I */
    public String f86982I;

    /* renamed from: J */
    public int f86983J;

    /* renamed from: K */
    public int f86984K;

    /* renamed from: L */
    public int f86985L;

    /* renamed from: M */
    public int f86986M;

    /* renamed from: N */
    public int f86987N;

    /* renamed from: O */
    public int f86988O;

    /* renamed from: P */
    public int f86989P;

    /* renamed from: P0 */
    public String f86990P0;

    /* renamed from: Q */
    public int f86991Q;

    /* renamed from: R */
    public boolean f86992R;

    /* renamed from: S */
    public boolean f86993S;

    /* renamed from: T */
    public boolean f86994T;

    /* renamed from: U */
    public int f86995U;

    /* renamed from: V */
    public int f86996V;

    /* renamed from: V0 */
    public String f86997V0;

    /* renamed from: W */
    public int f86998W;

    /* renamed from: W0 */
    public WheelView.DividerType f86999W0;

    /* renamed from: X */
    public List<String> f87000X;

    /* renamed from: X0 */
    public int f87001X0;

    /* renamed from: Y */
    public float f87002Y;

    /* renamed from: Z */
    public boolean f87003Z;

    /* renamed from: a0 */
    public String f87004a0;

    /* renamed from: b0 */
    public String f87005b0;

    /* renamed from: c0 */
    public String f87006c0;

    /* renamed from: w */
    public int f87007w;

    /* renamed from: x */
    public InterfaceC35179a f87008x;

    /* renamed from: y */
    public C23501e f87009y;

    /* renamed from: z */
    public Button f87010z;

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
    /* renamed from: com.chaoxing.pickerview.TextPickerView$a */
    public static class C23488a {

        /* renamed from: A */
        public int f87011A;

        /* renamed from: B */
        public boolean f87012B;

        /* renamed from: C */
        public String f87013C;

        /* renamed from: D */
        public String f87014D;

        /* renamed from: E */
        public String f87015E;

        /* renamed from: F */
        public String f87016F;

        /* renamed from: G */
        public String f87017G;

        /* renamed from: H */
        public String f87018H;

        /* renamed from: b */
        public InterfaceC35179a f87020b;

        /* renamed from: c */
        public Context f87021c;

        /* renamed from: d */
        public InterfaceC23489b f87022d;

        /* renamed from: e */
        public C23501e.b f87023e;

        /* renamed from: h */
        public String f87026h;

        /* renamed from: i */
        public String f87027i;

        /* renamed from: j */
        public String f87028j;

        /* renamed from: k */
        public int f87029k;

        /* renamed from: l */
        public int f87030l;

        /* renamed from: m */
        public int f87031m;

        /* renamed from: n */
        public int f87032n;

        /* renamed from: o */
        public int f87033o;

        /* renamed from: v */
        public int f87040v;

        /* renamed from: w */
        public int f87041w;

        /* renamed from: x */
        public int f87042x;

        /* renamed from: z */
        public List<String> f87044z;

        /* renamed from: a */
        public int f87019a = C25727R.layout.pickerview_text;

        /* renamed from: f */
        public Type f87024f = Type.ALL;

        /* renamed from: g */
        public int f87025g = 17;

        /* renamed from: p */
        public int f87034p = 17;

        /* renamed from: q */
        public int f87035q = 18;

        /* renamed from: r */
        public int f87036r = 18;

        /* renamed from: s */
        public boolean f87037s = false;

        /* renamed from: t */
        public boolean f87038t = true;

        /* renamed from: u */
        public boolean f87039u = true;

        /* renamed from: y */
        public float f87043y = 1.6f;

        /* renamed from: I */
        public TextPickerView m94308I() {
            return new TextPickerView(this);
        }

        /* renamed from: J */
        public C23488a m94309J(int gravity) {
            this.f87025g = gravity;
            return this;
        }

        /* renamed from: K */
        public C23488a m94310K(boolean isCenterLabel) {
            this.f87039u = isCenterLabel;
            return this;
        }

        /* renamed from: L */
        public C23488a m94311L(boolean cyclic) {
            this.f87037s = cyclic;
            return this;
        }

        /* renamed from: M */
        public C23488a m94312M(boolean isDialog) {
            this.f87012B = isDialog;
            return this;
        }

        /* renamed from: N */
        public C23488a m94313N(int Color_Background_Wheel) {
            this.f87032n = Color_Background_Wheel;
            return this;
        }

        /* renamed from: O */
        public C23488a m94314O(int Color_Cancel) {
            this.f87030l = Color_Cancel;
            return this;
        }

        /* renamed from: P */
        public C23488a m94315P(String Str_Cancel) {
            this.f87027i = Str_Cancel;
            return this;
        }

        /* renamed from: Q */
        public C23488a m94316Q(int Size_Content) {
            this.f87036r = Size_Content;
            return this;
        }

        /* renamed from: R */
        public C23488a m94317R(int dividerColor) {
            this.f87042x = dividerColor;
            return this;
        }

        /* renamed from: S */
        public C23488a m94318S(String label_year, String label_month, String label_day, String label_hours, String label_mins, String label_seconds) {
            this.f87013C = label_year;
            this.f87014D = label_month;
            this.f87015E = label_day;
            this.f87016F = label_hours;
            this.f87017G = label_mins;
            this.f87018H = label_seconds;
            return this;
        }

        /* renamed from: T */
        public C23488a m94319T(int res, InterfaceC35179a customListener) {
            this.f87019a = res;
            this.f87020b = customListener;
            return this;
        }

        /* renamed from: U */
        public C23488a m94320U(float lineSpacingMultiplier) {
            this.f87043y = lineSpacingMultiplier;
            return this;
        }

        /* renamed from: V */
        public C23488a m94321V(C23501e.b onScrollIdleSelectDateListener) {
            this.f87023e = onScrollIdleSelectDateListener;
            return this;
        }

        /* renamed from: W */
        public C23488a m94322W(boolean cancelable) {
            this.f87038t = cancelable;
            return this;
        }

        /* renamed from: X */
        public C23488a m94323X(int Size_Submit_Cancel) {
            this.f87034p = Size_Submit_Cancel;
            return this;
        }

        /* renamed from: Y */
        public C23488a m94324Y(int Color_Submit) {
            this.f87029k = Color_Submit;
            return this;
        }

        /* renamed from: Z */
        public C23488a m94325Z(String Str_Submit) {
            this.f87026h = Str_Submit;
            return this;
        }

        /* renamed from: a0 */
        public C23488a m94326a0(int textColorCenter) {
            this.f87041w = textColorCenter;
            return this;
        }

        /* renamed from: b0 */
        public C23488a m94327b0(int textColorOut) {
            this.f87040v = textColorOut;
            return this;
        }

        /* renamed from: c0 */
        public C23488a m94328c0(int index) {
            this.f87011A = index;
            return this;
        }

        /* renamed from: d0 */
        public C23488a m94329d0(List<String> textList) {
            this.f87044z = textList;
            return this;
        }

        /* renamed from: e0 */
        public C23488a m94330e0(int Color_Background_Title) {
            this.f87033o = Color_Background_Title;
            return this;
        }

        /* renamed from: f0 */
        public C23488a m94331f0(int Color_Title) {
            this.f87031m = Color_Title;
            return this;
        }

        /* renamed from: g0 */
        public C23488a m94332g0(int Size_Title) {
            this.f87035q = Size_Title;
            return this;
        }

        /* renamed from: h0 */
        public C23488a m94333h0(String Str_Title) {
            this.f87028j = Str_Title;
            return this;
        }

        /* renamed from: i0 */
        public C23488a m94334i0(Type type) {
            this.f87024f = type;
            return this;
        }

        public C23488a(Context context, InterfaceC23489b listener) {
            this.f87021c = context;
            this.f87022d = listener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.TextPickerView$b */
    public interface InterfaceC23489b {
        /* renamed from: a */
        void mo79086a(String text, int position);
    }

    /* renamed from: x */
    private void m94271x(Context context) {
        m94439p(this.f86993S);
        m94436l();
        m94434j();
        m94435k();
        InterfaceC35179a interfaceC35179a = this.f87008x;
        if (interfaceC35179a == null) {
            LayoutInflater.from(context).inflate(C25727R.layout.pickerview_text, this.f87179c);
            this.f86974B = (TextView) m94431g(C25727R.id.tvTitle);
            this.f87010z = (Button) m94431g(C25727R.id.btnSubmit);
            this.f86973A = (Button) m94431g(C25727R.id.btnCancel);
            this.f87010z.setTag("submit");
            this.f86973A.setTag("cancel");
            this.f87010z.setOnClickListener(this);
            this.f86973A.setOnClickListener(this);
            this.f87010z.setText(TextUtils.isEmpty(this.f86980G) ? context.getResources().getString(C25727R.string.pickerview_submit) : this.f86980G);
            this.f86973A.setText(TextUtils.isEmpty(this.f86981H) ? context.getResources().getString(C25727R.string.pickerview_cancel) : this.f86981H);
            this.f86974B.setText(TextUtils.isEmpty(this.f86982I) ? "" : this.f86982I);
            Button button = this.f87010z;
            int i11 = this.f86983J;
            if (i11 == 0) {
                i11 = this.f87183g;
            }
            button.setTextColor(i11);
            Button button2 = this.f86973A;
            int i12 = this.f86984K;
            if (i12 == 0) {
                i12 = this.f87183g;
            }
            button2.setTextColor(i12);
            TextView textView = this.f86974B;
            int i13 = this.f86985L;
            if (i13 == 0) {
                i13 = this.f87186j;
            }
            textView.setTextColor(i13);
            this.f87010z.setTextSize(this.f86988O);
            this.f86973A.setTextSize(this.f86988O);
            this.f86974B.setTextSize(this.f86989P);
            RelativeLayout relativeLayout = (RelativeLayout) m94431g(C25727R.id.rv_topbar);
            int i14 = this.f86987N;
            if (i14 == 0) {
                i14 = this.f87185i;
            }
            relativeLayout.setBackgroundColor(i14);
        } else {
            interfaceC35179a.mo97835a(LayoutInflater.from(context).inflate(this.f87007w, this.f87179c));
        }
        LinearLayout linearLayout = (LinearLayout) m94431g(C25727R.id.textpicker);
        int i15 = this.f86986M;
        if (i15 == 0) {
            i15 = this.f87187k;
        }
        linearLayout.setBackgroundColor(i15);
        this.f87009y = new C23501e(this.f87000X, linearLayout, 0);
        m94442s(true);
        this.f87009y.m94553p(this.f87002Y);
        this.f87009y.m94549l(this.f86978E);
        this.f87009y.m94542e(Boolean.valueOf(this.f86994T));
        this.f87009y.m94550m(this.f87001X0);
        this.f87009y.m94544g(this.f86992R);
        this.f87009y.m94554q(this.f86977D);
    }

    @Override // com.chaoxing.pickerview.view.C23497a
    /* renamed from: m */
    public boolean mo94272m() {
        return this.f87003Z;
    }

    /* renamed from: w */
    public C23501e m94273w() {
        return this.f87009y;
    }

    public TextPickerView(C23488a builder) {
        super(builder.f87021c);
        this.f86978E = 17;
        this.f87000X = new ArrayList();
        this.f87002Y = 1.6f;
        this.f86975C = builder.f87022d;
        this.f86977D = builder.f87023e;
        this.f86978E = builder.f87025g;
        this.f86979F = builder.f87024f;
        this.f86980G = builder.f87026h;
        this.f86981H = builder.f87027i;
        this.f86982I = builder.f87028j;
        this.f86983J = builder.f87029k;
        this.f86984K = builder.f87030l;
        this.f86985L = builder.f87031m;
        this.f86986M = builder.f87032n;
        this.f86987N = builder.f87033o;
        this.f86988O = builder.f87034p;
        this.f86989P = builder.f87035q;
        this.f86991Q = builder.f87036r;
        this.f86992R = builder.f87037s;
        this.f86994T = builder.f87039u;
        this.f86993S = builder.f87038t;
        this.f87004a0 = builder.f87013C;
        this.f87005b0 = builder.f87014D;
        this.f87006c0 = builder.f87015E;
        this.f86976C0 = builder.f87016F;
        this.f86990P0 = builder.f87017G;
        this.f86997V0 = builder.f87018H;
        this.f86996V = builder.f87041w;
        this.f86995U = builder.f87040v;
        this.f87000X = builder.f87044z;
        this.f86998W = builder.f87042x;
        this.f87008x = builder.f87020b;
        this.f87007w = builder.f87019a;
        this.f87002Y = builder.f87043y;
        this.f87003Z = builder.f87012B;
        this.f87001X0 = builder.f87011A;
        m94271x(builder.f87021c);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC23489b interfaceC23489b;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (((String) v11.getTag()).equals("submit") && (interfaceC23489b = this.f86975C) != null) {
            interfaceC23489b.mo79086a(m94273w().m94540c(), m94273w().m94539b());
        }
        m94428d();
        NBSActionInstrumentation.onClickEventExit();
    }
}
