package p633hq;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.pickerview.lib.WheelView;
import com.chaoxing.pickerview.view.C23497a;
import com.chaoxing.pickerview.view.C23498b;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p691jq.InterfaceC35179a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewOnClickListenerC33682a<T> extends C23497a implements View.OnClickListener {

    /* renamed from: Y0 */
    public static final String f128781Y0 = "submit";

    /* renamed from: Z0 */
    public static final String f128782Z0 = "cancel";

    /* renamed from: A */
    public Button f128783A;

    /* renamed from: B */
    public TextView f128784B;

    /* renamed from: C */
    public RelativeLayout f128785C;

    /* renamed from: C0 */
    public Typeface f128786C0;

    /* renamed from: D */
    public b f128787D;

    /* renamed from: E */
    public String f128788E;

    /* renamed from: F */
    public String f128789F;

    /* renamed from: G */
    public String f128790G;

    /* renamed from: H */
    public int f128791H;

    /* renamed from: I */
    public int f128792I;

    /* renamed from: J */
    public int f128793J;

    /* renamed from: K */
    public int f128794K;

    /* renamed from: L */
    public int f128795L;

    /* renamed from: M */
    public int f128796M;

    /* renamed from: N */
    public int f128797N;

    /* renamed from: O */
    public int f128798O;

    /* renamed from: P */
    public int f128799P;

    /* renamed from: P0 */
    public int f128800P0;

    /* renamed from: Q */
    public int f128801Q;

    /* renamed from: R */
    public int f128802R;

    /* renamed from: S */
    public float f128803S;

    /* renamed from: T */
    public boolean f128804T;

    /* renamed from: U */
    public boolean f128805U;

    /* renamed from: V */
    public boolean f128806V;

    /* renamed from: V0 */
    public int f128807V0;

    /* renamed from: W */
    public boolean f128808W;

    /* renamed from: W0 */
    public int f128809W0;

    /* renamed from: X */
    public String f128810X;

    /* renamed from: X0 */
    public WheelView.DividerType f128811X0;

    /* renamed from: Y */
    public String f128812Y;

    /* renamed from: Z */
    public String f128813Z;

    /* renamed from: a0 */
    public boolean f128814a0;

    /* renamed from: b0 */
    public boolean f128815b0;

    /* renamed from: c0 */
    public boolean f128816c0;

    /* renamed from: w */
    public C23498b<T> f128817w;

    /* renamed from: x */
    public int f128818x;

    /* renamed from: y */
    public InterfaceC35179a f128819y;

    /* renamed from: z */
    public Button f128820z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hq.a$a */
    public static class a {

        /* renamed from: D */
        public Typeface f128824D;

        /* renamed from: E */
        public int f128825E;

        /* renamed from: F */
        public int f128826F;

        /* renamed from: G */
        public int f128827G;

        /* renamed from: H */
        public WheelView.DividerType f128828H;

        /* renamed from: b */
        public InterfaceC35179a f128830b;

        /* renamed from: c */
        public Context f128831c;

        /* renamed from: d */
        public b f128832d;

        /* renamed from: e */
        public String f128833e;

        /* renamed from: f */
        public String f128834f;

        /* renamed from: g */
        public String f128835g;

        /* renamed from: h */
        public int f128836h;

        /* renamed from: i */
        public int f128837i;

        /* renamed from: j */
        public int f128838j;

        /* renamed from: k */
        public int f128839k;

        /* renamed from: l */
        public int f128840l;

        /* renamed from: s */
        public int f128847s;

        /* renamed from: t */
        public int f128848t;

        /* renamed from: u */
        public int f128849u;

        /* renamed from: w */
        public boolean f128851w;

        /* renamed from: x */
        public String f128852x;

        /* renamed from: y */
        public String f128853y;

        /* renamed from: z */
        public String f128854z;

        /* renamed from: a */
        public int f128829a = C25727R.layout.cx_pickerview_options;

        /* renamed from: m */
        public int f128841m = 17;

        /* renamed from: n */
        public int f128842n = 18;

        /* renamed from: o */
        public int f128843o = 18;

        /* renamed from: p */
        public boolean f128844p = true;

        /* renamed from: q */
        public boolean f128845q = true;

        /* renamed from: r */
        public boolean f128846r = true;

        /* renamed from: v */
        public float f128850v = 1.6f;

        /* renamed from: A */
        public boolean f128821A = false;

        /* renamed from: B */
        public boolean f128822B = false;

        /* renamed from: C */
        public boolean f128823C = false;

        /* renamed from: I */
        public ViewOnClickListenerC33682a m136265I() {
            return new ViewOnClickListenerC33682a(this);
        }

        /* renamed from: J */
        public a m136266J(boolean isCenterLabel) {
            this.f128846r = isCenterLabel;
            return this;
        }

        /* renamed from: K */
        public a m136267K(boolean isDialog) {
            this.f128851w = isDialog;
            return this;
        }

        /* renamed from: L */
        public a m136268L(int Color_Background_Wheel) {
            this.f128839k = Color_Background_Wheel;
            return this;
        }

        /* renamed from: M */
        public a m136269M(int Color_Cancel) {
            this.f128837i = Color_Cancel;
            return this;
        }

        /* renamed from: N */
        public a m136270N(String Str_Cancel) {
            this.f128834f = Str_Cancel;
            return this;
        }

        /* renamed from: O */
        public a m136271O(int Size_Content) {
            this.f128843o = Size_Content;
            return this;
        }

        /* renamed from: P */
        public a m136272P(boolean cyclic1, boolean cyclic2, boolean cyclic3) {
            this.f128821A = cyclic1;
            this.f128822B = cyclic2;
            this.f128823C = cyclic3;
            return this;
        }

        /* renamed from: Q */
        public a m136273Q(int dividerColor) {
            this.f128849u = dividerColor;
            return this;
        }

        /* renamed from: R */
        public a m136274R(WheelView.DividerType dividerType) {
            this.f128828H = dividerType;
            return this;
        }

        /* renamed from: S */
        public a m136275S(String label1, String label2, String label3) {
            this.f128852x = label1;
            this.f128853y = label2;
            this.f128854z = label3;
            return this;
        }

        /* renamed from: T */
        public a m136276T(int res, InterfaceC35179a listener) {
            this.f128829a = res;
            this.f128830b = listener;
            return this;
        }

        /* renamed from: U */
        public a m136277U(float lineSpacingMultiplier) {
            this.f128850v = lineSpacingMultiplier;
            return this;
        }

        @Deprecated
        /* renamed from: V */
        public a m136278V(boolean linkage) {
            this.f128845q = linkage;
            return this;
        }

        /* renamed from: W */
        public a m136279W(boolean cancelable) {
            this.f128844p = cancelable;
            return this;
        }

        /* renamed from: X */
        public a m136280X(int option1) {
            this.f128825E = option1;
            return this;
        }

        /* renamed from: Y */
        public a m136281Y(int option1, int option2) {
            this.f128825E = option1;
            this.f128826F = option2;
            return this;
        }

        /* renamed from: Z */
        public a m136282Z(int option1, int option2, int option3) {
            this.f128825E = option1;
            this.f128826F = option2;
            this.f128827G = option3;
            return this;
        }

        /* renamed from: a0 */
        public a m136283a0(int Size_Submit_Cancel) {
            this.f128841m = Size_Submit_Cancel;
            return this;
        }

        /* renamed from: b0 */
        public a m136284b0(int Color_Submit) {
            this.f128836h = Color_Submit;
            return this;
        }

        /* renamed from: c0 */
        public a m136285c0(String Str_Cancel) {
            this.f128833e = Str_Cancel;
            return this;
        }

        /* renamed from: d0 */
        public a m136286d0(int textColorCenter) {
            this.f128848t = textColorCenter;
            return this;
        }

        /* renamed from: e0 */
        public a m136287e0(int textColorOut) {
            this.f128847s = textColorOut;
            return this;
        }

        /* renamed from: f0 */
        public a m136288f0(int Color_Background_Title) {
            this.f128840l = Color_Background_Title;
            return this;
        }

        /* renamed from: g0 */
        public a m136289g0(int Color_Title) {
            this.f128838j = Color_Title;
            return this;
        }

        /* renamed from: h0 */
        public a m136290h0(int Size_Title) {
            this.f128842n = Size_Title;
            return this;
        }

        /* renamed from: i0 */
        public a m136291i0(String Str_Title) {
            this.f128835g = Str_Title;
            return this;
        }

        /* renamed from: j0 */
        public a m136292j0(Typeface font) {
            this.f128824D = font;
            return this;
        }

        public a(Context context, b listener) {
            this.f128831c = context;
            this.f128832d = listener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hq.a$b */
    public interface b {
        /* renamed from: a */
        void mo80376a(int options1, int options2, int options3, View v11);
    }

    /* renamed from: A */
    public void m136221A(List<T> optionsItems) {
        m136223C(optionsItems, null, null);
    }

    /* renamed from: B */
    public void m136222B(List<T> options1Items, List<List<T>> options2Items) {
        m136223C(options1Items, options2Items, null);
    }

    /* renamed from: C */
    public void m136223C(List<T> options1Items, List<List<T>> options2Items, List<List<List<T>>> options3Items) {
        this.f128817w.m94470v(options1Items, options2Items, options3Items);
        m136227w();
    }

    /* renamed from: D */
    public void m136224D(int option1) {
        this.f128800P0 = option1;
        m136227w();
    }

    /* renamed from: E */
    public void m136225E(int option1, int option2) {
        this.f128800P0 = option1;
        this.f128807V0 = option2;
        m136227w();
    }

    /* renamed from: F */
    public void m136226F(int option1, int option2, int option3) {
        this.f128800P0 = option1;
        this.f128807V0 = option2;
        this.f128809W0 = option3;
        m136227w();
    }

    @Override // com.chaoxing.pickerview.view.C23497a
    /* renamed from: m */
    public boolean mo94272m() {
        return this.f128804T;
    }

    /* renamed from: w */
    public final void m136227w() {
        C23498b<T> c23498b = this.f128817w;
        if (c23498b != null) {
            c23498b.m94459k(this.f128800P0, this.f128807V0, this.f128809W0);
        }
    }

    /* renamed from: x */
    public final void m136228x(Context context) {
        m94439p(this.f128805U);
        m94436l();
        m94434j();
        m94435k();
        InterfaceC35179a interfaceC35179a = this.f128819y;
        if (interfaceC35179a == null) {
            LayoutInflater.from(context).inflate(this.f128818x, this.f87179c);
            this.f128784B = (TextView) m94431g(C25727R.id.tvTitle);
            this.f128785C = (RelativeLayout) m94431g(C25727R.id.rv_topbar);
            this.f128820z = (Button) m94431g(C25727R.id.btnSubmit);
            this.f128783A = (Button) m94431g(C25727R.id.btnCancel);
            this.f128820z.setTag("submit");
            this.f128783A.setTag("cancel");
            this.f128820z.setOnClickListener(this);
            this.f128783A.setOnClickListener(this);
            this.f128820z.setText(TextUtils.isEmpty(this.f128788E) ? context.getResources().getString(C25727R.string.pickerview_submit) : this.f128788E);
            this.f128783A.setText(TextUtils.isEmpty(this.f128789F) ? context.getResources().getString(C25727R.string.pickerview_cancel) : this.f128789F);
            this.f128784B.setText(TextUtils.isEmpty(this.f128790G) ? "" : this.f128790G);
            Button button = this.f128820z;
            int i11 = this.f128791H;
            if (i11 == 0) {
                i11 = this.f87183g;
            }
            button.setTextColor(i11);
            Button button2 = this.f128783A;
            int i12 = this.f128792I;
            if (i12 == 0) {
                i12 = this.f87183g;
            }
            button2.setTextColor(i12);
            TextView textView = this.f128784B;
            int i13 = this.f128793J;
            if (i13 == 0) {
                i13 = this.f87186j;
            }
            textView.setTextColor(i13);
            RelativeLayout relativeLayout = this.f128785C;
            int i14 = this.f128795L;
            if (i14 == 0) {
                i14 = this.f87185i;
            }
            relativeLayout.setBackgroundColor(i14);
            this.f128820z.setTextSize(this.f128796M);
            this.f128783A.setTextSize(this.f128796M);
            this.f128784B.setTextSize(this.f128797N);
            this.f128784B.setText(this.f128790G);
        } else {
            interfaceC35179a.mo97835a(LayoutInflater.from(context).inflate(this.f128818x, this.f87179c));
        }
        LinearLayout linearLayout = (LinearLayout) m94431g(C25727R.id.optionspicker);
        int i15 = this.f128794K;
        if (i15 == 0) {
            i15 = this.f87187k;
        }
        linearLayout.setBackgroundColor(i15);
        C23498b<T> c23498b = new C23498b<>(linearLayout, Boolean.valueOf(this.f128806V));
        this.f128817w = c23498b;
        c23498b.m94452A(this.f128798O);
        this.f128817w.m94466r(this.f128810X, this.f128812Y, this.f128813Z);
        this.f128817w.m94461m(this.f128814a0, this.f128815b0, this.f128816c0);
        this.f128817w.m94453B(this.f128786C0);
        m94442s(this.f128805U);
        TextView textView2 = this.f128784B;
        if (textView2 != null) {
            textView2.setText(this.f128790G);
        }
        this.f128817w.m94463o(this.f128802R);
        this.f128817w.m94465q(this.f128811X0);
        this.f128817w.m94468t(this.f128803S);
        this.f128817w.m94474z(this.f128799P);
        this.f128817w.m94472x(this.f128801Q);
        this.f128817w.m94457i(Boolean.valueOf(this.f128808W));
    }

    /* renamed from: y */
    public void m136229y() {
        if (this.f128787D != null) {
            int[] iArrM94455g = this.f128817w.m94455g();
            this.f128787D.mo80376a(iArrM94455g[0], iArrM94455g[1], iArrM94455g[2], this.f87196t);
        }
    }

    /* renamed from: z */
    public void m136230z(List<T> options1Items, List<T> options2Items, List<T> options3Items) {
        this.f128817w.m94469u(options1Items, options2Items, options3Items);
        m136227w();
    }

    public ViewOnClickListenerC33682a(a builder) {
        super(builder.f128831c);
        this.f128803S = 1.6f;
        this.f128787D = builder.f128832d;
        this.f128788E = builder.f128833e;
        this.f128789F = builder.f128834f;
        this.f128790G = builder.f128835g;
        this.f128791H = builder.f128836h;
        this.f128792I = builder.f128837i;
        this.f128793J = builder.f128838j;
        this.f128794K = builder.f128839k;
        this.f128795L = builder.f128840l;
        this.f128796M = builder.f128841m;
        this.f128797N = builder.f128842n;
        this.f128798O = builder.f128843o;
        this.f128814a0 = builder.f128821A;
        this.f128815b0 = builder.f128822B;
        this.f128816c0 = builder.f128823C;
        this.f128805U = builder.f128844p;
        this.f128806V = builder.f128845q;
        this.f128808W = builder.f128846r;
        this.f128810X = builder.f128852x;
        this.f128812Y = builder.f128853y;
        this.f128813Z = builder.f128854z;
        this.f128786C0 = builder.f128824D;
        this.f128800P0 = builder.f128825E;
        this.f128807V0 = builder.f128826F;
        this.f128809W0 = builder.f128827G;
        this.f128801Q = builder.f128848t;
        this.f128799P = builder.f128847s;
        this.f128802R = builder.f128849u;
        this.f128803S = builder.f128850v;
        this.f128819y = builder.f128830b;
        this.f128818x = builder.f128829a;
        this.f128804T = builder.f128851w;
        this.f128811X0 = builder.f128828H;
        m136228x(builder.f128831c);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (((String) v11.getTag()).equals("submit")) {
            m136229y();
        }
        m94428d();
        NBSActionInstrumentation.onClickEventExit();
    }
}
