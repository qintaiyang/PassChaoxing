package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.utils.C20089e1;
import com.chaoxing.mobile.office.utils.C20140v1;
import com.chaoxing.mobile.office.utils.C20152z1;
import com.chaoxing.mobile.office.widget.DialogC20211n;
import com.chaoxing.pickerview.TextPickerView;
import com.chaoxing.pickerview.TimePickerView;
import com.fanzhou.util.C26117w;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchTimeSettingLayout extends LinearLayout implements View.OnClickListener, TimePickerView.InterfaceC23491b {

    /* renamed from: a */
    public TextView f74291a;

    /* renamed from: b */
    public TextView f74292b;

    /* renamed from: c */
    public TextView f74293c;

    /* renamed from: d */
    public TextView f74294d;

    /* renamed from: e */
    public SwitchButton f74295e;

    /* renamed from: f */
    public LinearLayout f74296f;

    /* renamed from: g */
    public RelativeLayout f74297g;

    /* renamed from: h */
    public RelativeLayout f74298h;

    /* renamed from: i */
    public DialogC20211n f74299i;

    /* renamed from: j */
    public boolean f74300j;

    /* renamed from: k */
    public int[] f74301k;

    /* renamed from: l */
    public int[] f74302l;

    /* renamed from: m */
    public boolean f74303m;

    /* renamed from: n */
    public boolean f74304n;

    /* renamed from: o */
    public final List<String> f74305o;

    /* renamed from: p */
    public int f74306p;

    /* renamed from: q */
    public int f74307q;

    public PunchTimeSettingLayout(Context context) {
        this(context, null);
    }

    /* renamed from: r */
    public final void m79905r(TextView textView, int[] hourMin) {
        if (hourMin[1] < 10) {
            textView.setText(hourMin[0] + ":0" + hourMin[1]);
            return;
        }
        textView.setText(hourMin[0] + Constants.COLON_SEPARATOR + hourMin[1]);
    }

    public PunchTimeSettingLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: e */
    public static /* synthetic */ void m79892e(PunchTimeSettingLayout punchTimeSettingLayout, String str, int i11) {
        if (punchTimeSettingLayout.f74300j) {
            punchTimeSettingLayout.f74306p = i11;
            punchTimeSettingLayout.m79906s(punchTimeSettingLayout.f74293c, str);
            punchTimeSettingLayout.m79902o(punchTimeSettingLayout.f74301k, i11);
        } else {
            punchTimeSettingLayout.f74307q = i11;
            punchTimeSettingLayout.m79906s(punchTimeSettingLayout.f74294d, str);
            punchTimeSettingLayout.m79901n(punchTimeSettingLayout.f74302l, i11);
        }
    }

    private List<String> getTimeTextList() {
        this.f74305o.clear();
        if (this.f74304n) {
            this.f74305o.addAll(this.f74300j ? C20140v1.m79474j(getContext()) : C20140v1.m79472h(getContext()));
        } else {
            this.f74305o.addAll(this.f74300j ? C20140v1.m79468d(getContext()) : C20140v1.m79466b(getContext()));
        }
        return this.f74305o;
    }

    /* renamed from: h */
    private void m79894h() {
        this.f74297g.setOnClickListener(this);
        this.f74298h.setOnClickListener(this);
        this.f74295e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.chaoxing.mobile.office.widget.k0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                PunchTimeSettingLayout.m79888a(this.f74474a, compoundButton, z11);
            }
        });
    }

    /* renamed from: f */
    public final void m79895f(boolean isChecked) {
        boolean z11 = true;
        if (!this.f74303m ? !(!this.f74304n ? !C26117w.m106867s(C20089e1.m79288o(getContext())) || !C26117w.m106867s(C20089e1.m79287n(getContext())) : !C26117w.m106867s(C20089e1.m79290q(getContext())) || !C26117w.m106867s(C20089e1.m79289p(getContext()))) : !(!this.f74304n ? !C26117w.m106867s(C20089e1.m79292s(getContext())) || !C26117w.m106867s(C20089e1.m79291r(getContext())) : !C26117w.m106867s(C20089e1.m79296w(getContext())) || !C26117w.m106867s(C20089e1.m79295v(getContext())))) {
            z11 = false;
        }
        if (!isChecked || z11) {
            return;
        }
        m79901n(this.f74302l, this.f74307q);
        m79902o(this.f74301k, this.f74306p);
    }

    /* renamed from: i */
    public void m79896i() {
        this.f74291a.setText(getContext().getResources().getString(C8207R.string.auto_punch_out_of_work_tips));
        this.f74292b.setText(getContext().getResources().getString(C8207R.string.auto_punch_after_work));
        this.f74295e.setChecked(C20089e1.m79282i(getContext()));
        this.f74296f.setVisibility(C20089e1.m79282i(getContext()) ? 0 : 8);
        m79899l();
    }

    /* renamed from: j */
    public void m79897j() {
        this.f74291a.setText(getContext().getResources().getString(C8207R.string.auto_punch_at_work_tips));
        this.f74292b.setText(getContext().getResources().getString(C8207R.string.auto_punch_card));
        this.f74295e.setChecked(C20089e1.m79285l(getContext()));
        this.f74296f.setVisibility(C20089e1.m79285l(getContext()) ? 0 : 8);
        m79899l();
    }

    /* renamed from: l */
    public final void m79899l() {
        if (!this.f74303m) {
            String strM79290q = C20089e1.m79290q(getContext());
            String strM79289p = C20089e1.m79289p(getContext());
            if (!this.f74304n) {
                strM79290q = C20089e1.m79288o(getContext());
                strM79289p = C20089e1.m79287n(getContext());
            }
            m79898k(strM79290q, true);
            m79898k(strM79289p, false);
            return;
        }
        this.f74306p = 0;
        if (this.f74304n) {
            String strM79296w = C20089e1.m79296w(getContext());
            String strM79295v = C20089e1.m79295v(getContext());
            this.f74307q = C20140v1.m79473i(getContext()).size() - 1;
            if (!C26117w.m106867s(strM79296w) && !strM79296w.contains(",")) {
                this.f74306p = C20140v1.m79471g(strM79296w, C20140v1.m79475k(getContext()));
            }
            if (!C26117w.m106867s(strM79295v) && !strM79295v.contains(",")) {
                this.f74307q = C20140v1.m79471g(strM79295v, C20140v1.m79473i(getContext()));
            }
            m79906s(this.f74293c, C20140v1.m79470f(this.f74306p, C20140v1.m79474j(getContext())));
            m79906s(this.f74294d, C20140v1.m79470f(this.f74307q, C20140v1.m79472h(getContext())));
            return;
        }
        this.f74307q = C20140v1.m79467c(getContext()).size() - 1;
        String strM79292s = C20089e1.m79292s(getContext());
        String strM79291r = C20089e1.m79291r(getContext());
        if (!C26117w.m106867s(strM79292s) && !strM79292s.contains(",")) {
            this.f74306p = C20140v1.m79471g(strM79292s, C20140v1.m79469e(getContext()));
        }
        if (!C26117w.m106867s(strM79291r) && !strM79291r.contains(",")) {
            this.f74307q = C20140v1.m79471g(strM79291r, C20140v1.m79467c(getContext()));
        }
        m79906s(this.f74293c, C20140v1.m79470f(this.f74306p, C20140v1.m79468d(getContext())));
        m79906s(this.f74294d, C20140v1.m79470f(this.f74307q, C20140v1.m79466b(getContext())));
    }

    /* renamed from: m */
    public final void m79900m(boolean isChecked) {
        if (this.f74304n) {
            C20089e1.m79263D(getContext(), isChecked);
        } else {
            C20089e1.m79260A(getContext(), isChecked);
        }
    }

    /* renamed from: n */
    public final void m79901n(int[] hourMin, int position) {
        if (this.f74303m) {
            if (this.f74304n) {
                C20089e1.m79272M(getContext(), C20140v1.m79473i(getContext()).get(position));
            } else {
                C20089e1.m79269J(getContext(), C20140v1.m79467c(getContext()).get(position));
            }
        } else if (this.f74304n) {
            C20089e1.m79267H(getContext(), hourMin[0] + "," + hourMin[1]);
        } else {
            C20089e1.m79265F(getContext(), hourMin[0] + "," + hourMin[1]);
        }
        m79910w();
    }

    /* renamed from: o */
    public final void m79902o(int[] hourMin, int position) {
        if (this.f74303m) {
            if (this.f74304n) {
                C20089e1.m79273N(getContext(), C20140v1.m79475k(getContext()).get(position));
            } else {
                C20089e1.m79270K(getContext(), C20140v1.m79469e(getContext()).get(position));
            }
        } else if (this.f74304n) {
            C20089e1.m79268I(getContext(), hourMin[0] + "," + hourMin[1]);
        } else {
            C20089e1.m79266G(getContext(), hourMin[0] + "," + hourMin[1]);
        }
        m79910w();
    }

    /* renamed from: p */
    public PunchTimeSettingLayout m79903p(boolean isAutoPunchCard) {
        this.f74304n = isAutoPunchCard;
        if (isAutoPunchCard) {
            this.f74301k = new int[]{6, 0};
            this.f74302l = new int[]{18, 0};
            return this;
        }
        this.f74301k = new int[]{18, 0};
        this.f74302l = new int[]{23, 59};
        return this;
    }

    /* renamed from: q */
    public PunchTimeSettingLayout m79904q(boolean isHasAttendanceRules) {
        this.f74303m = isHasAttendanceRules;
        return this;
    }

    /* renamed from: t */
    public final void m79907t() {
        new TextPickerView.C23488a(getContext(), new TextPickerView.InterfaceC23489b() { // from class: com.chaoxing.mobile.office.widget.j0
            @Override // com.chaoxing.pickerview.TextPickerView.InterfaceC23489b
            /* renamed from: a */
            public final void mo79086a(String str, int i11) {
                PunchTimeSettingLayout.m79892e(this.f74465a, str, i11);
            }
        }).m94310K(false).m94328c0(this.f74300j ? this.f74306p : this.f74307q).m94320U(2.0f).m94311L(false).m94312M(false).m94314O(getResources().getColor(C8207R.color.chaoxing_blue)).m94324Y(getResources().getColor(C8207R.color.chaoxing_blue)).m94309J(17).m94329d0(getTimeTextList()).m94308I().m94443t();
    }

    /* renamed from: u */
    public final void m79908u(boolean start) {
        this.f74300j = start;
        if (this.f74303m) {
            m79907t();
        } else {
            m79909v();
        }
    }

    /* renamed from: v */
    public final void m79909v() {
        DialogC20211n dialogC20211nM80069f = new DialogC20211n.b(getContext()).m80071h(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PunchTimeSettingLayout.m79890c(this.f74505a, view);
            }
        }).m80072i(this.f74300j).m80070g(this.f74304n).m80073j(this.f74302l).m80074k(this.f74301k).m80069f();
        this.f74299i = dialogC20211nM80069f;
        dialogC20211nM80069f.show();
    }

    public PunchTimeSettingLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f74301k = new int[]{6, 0};
        this.f74302l = new int[]{18, 0};
        this.f74305o = new ArrayList();
        m79893g();
        m79894h();
    }

    /* renamed from: a */
    public static /* synthetic */ void m79888a(final PunchTimeSettingLayout punchTimeSettingLayout, CompoundButton compoundButton, final boolean z11) {
        int i11;
        if (C20089e1.m79298y(punchTimeSettingLayout.getContext())) {
            C20152z1.m79534c().m79541h(punchTimeSettingLayout.getContext(), "已在其他单位配置极速打卡,继续配置其他单位极速打卡将默认失效,是否继续操作?", true, new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.h0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PunchTimeSettingLayout.m79891d(this.f74448a, z11, view);
                }
            }, new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PunchTimeSettingLayout.m79889b(this.f74463a, view);
                }
            });
            return;
        }
        punchTimeSettingLayout.m79900m(z11);
        punchTimeSettingLayout.m79895f(z11);
        LinearLayout linearLayout = punchTimeSettingLayout.f74296f;
        if (z11) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        linearLayout.setVisibility(i11);
    }

    /* renamed from: b */
    public static /* synthetic */ void m79889b(PunchTimeSettingLayout punchTimeSettingLayout, View view) {
        punchTimeSettingLayout.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        punchTimeSettingLayout.f74295e.setChecked(false);
        C20152z1.m79534c().m79536b();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m79890c(PunchTimeSettingLayout punchTimeSettingLayout, View view) {
        punchTimeSettingLayout.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        punchTimeSettingLayout.f74299i.dismiss();
        if (view.getId() == C8207R.id.btnSubmit) {
            int[] iArrM80061j = punchTimeSettingLayout.f74299i.m80061j();
            if (punchTimeSettingLayout.f74300j) {
                punchTimeSettingLayout.f74301k = iArrM80061j;
                punchTimeSettingLayout.m79902o(iArrM80061j, 0);
                punchTimeSettingLayout.m79905r(punchTimeSettingLayout.f74293c, iArrM80061j);
            } else {
                punchTimeSettingLayout.f74302l = iArrM80061j;
                punchTimeSettingLayout.m79901n(iArrM80061j, 0);
                punchTimeSettingLayout.m79905r(punchTimeSettingLayout.f74294d, iArrM80061j);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: d */
    public static /* synthetic */ void m79891d(PunchTimeSettingLayout punchTimeSettingLayout, boolean z11, View view) {
        int i11;
        punchTimeSettingLayout.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        punchTimeSettingLayout.m79900m(z11);
        punchTimeSettingLayout.m79895f(z11);
        LinearLayout linearLayout = punchTimeSettingLayout.f74296f;
        if (z11) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        linearLayout.setVisibility(i11);
        C20089e1.m79278e(punchTimeSettingLayout.getContext());
        C20152z1.m79534c().m79536b();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: g */
    private void m79893g() {
        View.inflate(getContext(), C8207R.layout.view_punch_time_settings, this);
        setOrientation(1);
        this.f74291a = (TextView) findViewById(C8207R.id.tipsTv);
        this.f74292b = (TextView) findViewById(C8207R.id.autoPunchTextTv);
        this.f74293c = (TextView) findViewById(C8207R.id.startTimeTv);
        this.f74294d = (TextView) findViewById(C8207R.id.endTimeTv);
        this.f74295e = (SwitchButton) findViewById(C8207R.id.switchBtn);
        this.f74296f = (LinearLayout) findViewById(C8207R.id.timeSettingLayout);
        this.f74297g = (RelativeLayout) findViewById(C8207R.id.timeStartLayout);
        this.f74298h = (RelativeLayout) findViewById(C8207R.id.timeEndLayout);
    }

    /* renamed from: k */
    public final void m79898k(String time, boolean start) {
        String[] strArrSplit;
        if (!C26117w.m106867s(time) && time.contains(",")) {
            strArrSplit = time.split(",");
        } else {
            strArrSplit = null;
        }
        if (start) {
            if (strArrSplit == null) {
                m79905r(this.f74293c, this.f74301k);
                return;
            }
            int[] iArr = {Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1])};
            this.f74301k = iArr;
            m79905r(this.f74293c, iArr);
            return;
        }
        if (strArrSplit == null) {
            m79905r(this.f74294d, this.f74302l);
            return;
        }
        int[] iArr2 = {Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1])};
        this.f74302l = iArr2;
        m79905r(this.f74294d, iArr2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f74298h) {
            m79908u(false);
        } else if (v11 == this.f74297g) {
            m79908u(true);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: s */
    public final void m79906s(TextView textView, String text) {
        if (!C26117w.m106867s(text)) {
            textView.setText(text);
        }
    }

    /* renamed from: w */
    public final void m79910w() {
        if (!C20089e1.m79297x(getContext())) {
            C20089e1.m79280g(getContext());
        }
    }

    @Override // com.chaoxing.pickerview.TimePickerView.InterfaceC23491b
    /* renamed from: M */
    public void mo56619M(Date date, View v11) {
    }
}
