package com.chaoxing.mobile.office.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.PunchNameBean;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.viewmodel.PunchViewModel;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.util.C22783n0;
import com.chaoxing.reminder.C23932R;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchOperationPanel extends RelativeLayout implements View.OnClickListener {

    /* renamed from: u */
    public static final int f74236u = 10;

    /* renamed from: a */
    public int f74237a;

    /* renamed from: b */
    public LinearLayout f74238b;

    /* renamed from: c */
    public TextView f74239c;

    /* renamed from: d */
    public TextView f74240d;

    /* renamed from: e */
    public ImageView f74241e;

    /* renamed from: f */
    public ImageView f74242f;

    /* renamed from: g */
    public TextView f74243g;

    /* renamed from: h */
    public TextView f74244h;

    /* renamed from: i */
    public boolean f74245i;

    /* renamed from: j */
    public int f74246j;

    /* renamed from: k */
    public final Handler f74247k;

    /* renamed from: l */
    public boolean f74248l;

    /* renamed from: m */
    public boolean f74249m;

    /* renamed from: n */
    public String f74250n;

    /* renamed from: o */
    public ObjectAnimator f74251o;

    /* renamed from: p */
    public PunchViewModel f74252p;

    /* renamed from: q */
    public int f74253q;

    /* renamed from: r */
    public String f74254r;

    /* renamed from: s */
    public String f74255s;

    /* renamed from: t */
    public final Runnable f74256t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.widget.PunchOperationPanel$a */
    public class RunnableC20172a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC20172a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean bool = C20077a2.f73720g.get(Integer.valueOf(C39002a2.m159036a()));
            if (bool != null && bool.booleanValue()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11 && PunchOperationPanel.this.f74241e.getVisibility() == 0) {
                PunchOperationPanel.m79802d(PunchOperationPanel.this);
            }
            PunchOperationPanel.this.f74243g.setText(C20143w1.m79501r(System.currentTimeMillis()));
            if (PunchOperationPanel.this.f74237a >= 10 && z11 && PunchOperationPanel.this.f74241e.getVisibility() == 0) {
                PunchOperationPanel.this.f74237a = 0;
                C20077a2.f73720g.put(Integer.valueOf(C39002a2.m159036a()), Boolean.FALSE);
                PunchOperationPanel.this.m79825y();
            }
            PunchOperationPanel.this.f74247k.postDelayed(this, 1000L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public PunchOperationPanel(Context context) {
        this(context, null);
    }

    public PunchOperationPanel(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    public static /* synthetic */ int m79802d(PunchOperationPanel punchOperationPanel) {
        int i11 = punchOperationPanel.f74237a + 1;
        punchOperationPanel.f74237a = i11;
        return i11;
    }

    /* renamed from: A */
    public PunchOperationPanel m79805A() {
        this.f74244h.setText(this.f74245i ? String.format(getResources().getString(C8207R.string.switch_punch_name), this.f74255s) : String.format(getResources().getString(C8207R.string.switch_punch_name), this.f74254r));
        return this;
    }

    /* renamed from: g */
    public final void m79807g() {
        ObjectAnimator objectAnimator = this.f74251o;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.f74251o.cancel();
        }
        this.f74251o = null;
        this.f74241e.setVisibility(8);
        this.f74252p.m79603y(false);
    }

    public int getDuty() {
        return this.f74246j;
    }

    public String getEndName() {
        return this.f74255s;
    }

    public LinearLayout getPunchLayout() {
        return this.f74238b;
    }

    public String getPunchName() {
        return this.f74250n;
    }

    public String getStartName() {
        return this.f74254r;
    }

    /* renamed from: i */
    public void m79809i() {
        this.f74247k.post(this.f74256t);
    }

    /* renamed from: j */
    public void m79810j() {
        this.f74247k.removeCallbacks(this.f74256t);
        this.f74247k.removeCallbacksAndMessages(null);
        m79807g();
        this.f74252p.m79603y(false);
    }

    /* renamed from: k */
    public void m79811k() {
        if (this.f74248l) {
            return;
        }
        m79823w();
        this.f74238b.setBackgroundResource(C8207R.drawable.wifi_punch_icon);
        this.f74244h.setBackgroundResource(C8207R.drawable.wifi_punch_card_switch_icon_blue);
        this.f74238b.setClickable(true);
        this.f74244h.setClickable(true);
        this.f74238b.setEnabled(true);
        this.f74244h.setEnabled(true);
        this.f74240d.setVisibility(8);
        if (this.f74249m) {
            this.f74240d.setVisibility(0);
            this.f74240d.setTextColor(getResources().getColor(C23932R.color.chaoxingBlue));
        }
        m79825y();
    }

    /* renamed from: l */
    public PunchOperationPanel m79812l(int mDuty) {
        this.f74246j = mDuty;
        return this;
    }

    /* renamed from: n */
    public PunchOperationPanel m79814n(int facePunch) {
        this.f74253q = facePunch;
        return this;
    }

    /* renamed from: p */
    public PunchOperationPanel m79816p(boolean punched) {
        this.f74248l = punched;
        return this;
    }

    /* renamed from: q */
    public PunchOperationPanel m79817q(boolean mobilePunch) {
        this.f74249m = mobilePunch;
        return this;
    }

    /* renamed from: r */
    public PunchOperationPanel m79818r(boolean punchCard) {
        this.f74245i = punchCard;
        return this;
    }

    /* renamed from: s */
    public PunchOperationPanel m79819s(int visible) {
        this.f74238b.setVisibility(visible);
        return this;
    }

    public void setPunchClick(boolean click) {
        this.f74238b.setClickable(click);
    }

    public void setSwitchPunchCardVisible(int visible) {
        this.f74244h.setVisibility(visible);
    }

    /* renamed from: t */
    public PunchOperationPanel m79820t(String punchName) {
        this.f74250n = punchName;
        return this;
    }

    /* renamed from: u */
    public void m79821u() {
        if (this.f74248l) {
            return;
        }
        m79823w();
        this.f74238b.setBackgroundResource(C8207R.drawable.wifi_punch_icon_yellow);
        this.f74244h.setBackgroundResource(C8207R.drawable.wifi_punch_card_switch_icon_yellow);
        this.f74238b.setClickable(true);
        this.f74244h.setClickable(true);
        this.f74238b.setEnabled(true);
        this.f74244h.setEnabled(true);
        this.f74240d.setVisibility(8);
        if (this.f74249m) {
            this.f74240d.setVisibility(0);
            this.f74240d.setTextColor(Color.parseColor("#fe8b83"));
        }
        m79825y();
    }

    /* renamed from: v */
    public PunchOperationPanel m79822v(PunchViewModel viewModel) {
        this.f74252p = viewModel;
        return this;
    }

    /* renamed from: w */
    public void m79823w() {
        this.f74242f.setVisibility(this.f74253q == 1 ? 0 : 8);
    }

    /* renamed from: x */
    public final void m79824x() {
        this.f74241e.setVisibility(0);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f74241e, "rotation", 0.0f, 360.0f).setDuration(500L);
        this.f74251o = duration;
        duration.setRepeatCount(-1);
        this.f74251o.setInterpolator(new LinearInterpolator());
        this.f74251o.start();
    }

    /* renamed from: y */
    public void m79825y() {
        if (this.f74248l) {
            m79815o();
            return;
        }
        Boolean bool = C20077a2.f73720g.get(Integer.valueOf(C39002a2.m159036a()));
        if (bool != null && bool.booleanValue()) {
            this.f74239c.setText(getResources().getString(C8207R.string.auto_punching));
            if (C20077a2.m79221I(getContext())) {
                this.f74239c.setTextSize(14.0f);
            } else if (C20077a2.m79217E(getContext())) {
                this.f74239c.setTextSize(13.0f);
            }
            m79824x();
            return;
        }
        this.f74239c.setTextSize(this.f74253q == 1 ? 15.0f : 17.0f);
        if (!C26115u.m106829l(this.f74250n)) {
            this.f74239c.setText(C22783n0.m91394a(String.format(getResources().getString(C8207R.string.punch_name), this.f74250n)));
        } else if (this.f74245i) {
            if (!C26115u.m106829l(this.f74254r)) {
                this.f74239c.setText(C22783n0.m91394a(String.format(getResources().getString(C8207R.string.punch_name), this.f74254r)));
            }
        } else if (!C26115u.m106829l(this.f74255s)) {
            this.f74239c.setText(C22783n0.m91394a(String.format(getResources().getString(C8207R.string.punch_name), this.f74255s)));
        }
        m79807g();
    }

    /* renamed from: z */
    public void m79826z() {
        this.f74239c.setText(C22783n0.m91394a(this.f74245i ? String.format(getResources().getString(C8207R.string.punch_name), this.f74254r) : String.format(getResources().getString(C8207R.string.punch_name), this.f74255s)));
        m79805A();
        this.f74246j = this.f74245i ? 1 : 2;
    }

    public PunchOperationPanel(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f74237a = 1;
        this.f74247k = new Handler(Looper.getMainLooper());
        this.f74256t = new RunnableC20172a();
        m79808h();
    }

    /* renamed from: B */
    public void m79806B() {
        this.f74243g.setText(C20143w1.m79501r(System.currentTimeMillis()));
    }

    /* renamed from: h */
    public final void m79808h() {
        View.inflate(getContext(), C8207R.layout.view_punch_operation_panel, this);
        this.f74238b = (LinearLayout) findViewById(C8207R.id.punchLayout);
        this.f74239c = (TextView) findViewById(C8207R.id.punchCardTv);
        this.f74240d = (TextView) findViewById(C8207R.id.mobilePunchFlagTv);
        this.f74241e = (ImageView) findViewById(C8207R.id.autoPunchingProgressBar);
        this.f74242f = (ImageView) findViewById(C8207R.id.facePunchIv);
        this.f74243g = (TextView) findViewById(C8207R.id.timerTv);
        TextView textView = (TextView) findViewById(C8207R.id.switchPunchCardTv);
        this.f74244h = textView;
        textView.setOnClickListener(this);
        m79815o();
    }

    /* renamed from: m */
    public PunchOperationPanel m79813m() {
        m79823w();
        this.f74238b.setBackgroundResource(C8207R.drawable.wifi_punch_enabled_icon);
        this.f74244h.setBackgroundResource(C8207R.drawable.wifi_punch_card_switch_icon_gray);
        this.f74238b.setClickable(false);
        this.f74244h.setClickable(false);
        this.f74238b.setEnabled(false);
        this.f74244h.setEnabled(false);
        this.f74241e.setVisibility(8);
        this.f74240d.setVisibility(8);
        if (this.f74248l) {
            this.f74239c.setText(C22783n0.m91394a(getResources().getString(C8207R.string.today_have_punched)));
            return this;
        }
        if (!C26115u.m106829l(this.f74250n)) {
            this.f74239c.setText(C22783n0.m91394a(String.format(getResources().getString(C8207R.string.punch_name), this.f74250n)));
            return this;
        }
        if (!C26115u.m106829l(this.f74254r)) {
            this.f74239c.setText(C22783n0.m91394a(String.format(getResources().getString(C8207R.string.punch_name), this.f74254r)));
        }
        return this;
    }

    /* renamed from: o */
    public void m79815o() {
        m79823w();
        this.f74238b.setBackgroundResource(C8207R.drawable.wifi_punch_enabled_icon);
        this.f74244h.setBackgroundResource(C8207R.drawable.wifi_punch_card_switch_icon_gray);
        this.f74238b.setClickable(false);
        this.f74238b.setEnabled(false);
        this.f74244h.setClickable(false);
        this.f74244h.setEnabled(false);
        this.f74241e.setVisibility(8);
        this.f74240d.setVisibility(8);
        if (this.f74248l) {
            this.f74239c.setText(C22783n0.m91394a(getResources().getString(C8207R.string.today_have_punched)));
            return;
        }
        if (!C26115u.m106829l(this.f74250n)) {
            this.f74239c.setText(C22783n0.m91394a(String.format(getResources().getString(C8207R.string.punch_name), this.f74250n)));
            return;
        }
        if (this.f74245i) {
            if (!C26115u.m106829l(this.f74254r)) {
                this.f74239c.setText(C22783n0.m91394a(String.format(getResources().getString(C8207R.string.punch_name), this.f74254r)));
            }
        } else if (!C26115u.m106829l(this.f74255s)) {
            this.f74239c.setText(C22783n0.m91394a(String.format(getResources().getString(C8207R.string.punch_name), this.f74255s)));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f74244h) {
            this.f74245i = !this.f74245i;
            m79826z();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    public void setPunchNameList(List<PunchNameBean> list) {
        if (!C22766f.m91330a(list)) {
            this.f74254r = list.get(0).getStartName();
            this.f74255s = list.get(0).getEndName();
        }
    }
}
