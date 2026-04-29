package com.chaoxing.mobile.rklive;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkPlayOperationLayout extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f80032a;

    /* renamed from: b */
    public RelativeLayout f80033b;

    /* renamed from: c */
    public TextView f80034c;

    /* renamed from: d */
    public TextView f80035d;

    /* renamed from: e */
    public TextView f80036e;

    /* renamed from: f */
    public TextView f80037f;

    /* renamed from: g */
    public TextView f80038g;

    /* renamed from: h */
    public RelativeLayout f80039h;

    /* renamed from: i */
    public TextView f80040i;

    /* renamed from: j */
    public TextView f80041j;

    /* renamed from: k */
    public TextView f80042k;

    /* renamed from: l */
    public Button f80043l;

    /* renamed from: m */
    public EditText f80044m;

    /* renamed from: n */
    public boolean f80045n;

    /* renamed from: o */
    public boolean f80046o;

    /* renamed from: p */
    public InputMethodManager f80047p;

    /* renamed from: q */
    public boolean f80048q;

    /* renamed from: r */
    public boolean f80049r;

    /* renamed from: s */
    public boolean f80050s;

    /* renamed from: t */
    public long f80051t;

    /* renamed from: u */
    public long f80052u;

    /* renamed from: v */
    public Runnable f80053v;

    /* renamed from: w */
    public InterfaceC21678e f80054w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkPlayOperationLayout$a */
    public class ViewOnTouchListenerC21674a implements View.OnTouchListener {
        public ViewOnTouchListenerC21674a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            RkPlayOperationLayout.this.m85894t();
            RkPlayOperationLayout.this.f80045n = !r1.f80045n;
            RkPlayOperationLayout rkPlayOperationLayout = RkPlayOperationLayout.this;
            rkPlayOperationLayout.m85880J(rkPlayOperationLayout.f80045n);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkPlayOperationLayout$b */
    public class ViewOnFocusChangeListenerC21675b implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC21675b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v11, boolean hasFocus) {
            RkPlayOperationLayout.this.f80046o = hasFocus;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkPlayOperationLayout$c */
    public class RunnableC21676c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21676c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RkPlayOperationLayout.this.m85885k();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkPlayOperationLayout$d */
    public class RunnableC21677d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21677d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RkPlayOperationLayout.this.f80045n = false;
            RkPlayOperationLayout rkPlayOperationLayout = RkPlayOperationLayout.this;
            rkPlayOperationLayout.m85880J(rkPlayOperationLayout.f80045n);
            if (RkPlayOperationLayout.this.f80054w != null) {
                RkPlayOperationLayout.this.f80054w.mo85469m0(RkPlayOperationLayout.this.f80045n);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkPlayOperationLayout$e */
    public interface InterfaceC21678e {
        /* renamed from: I2 */
        boolean mo85438I2(String msg);

        /* renamed from: O */
        void mo85442O(boolean isPlaying);

        /* renamed from: X */
        void mo85449X();

        /* renamed from: b0 */
        void mo85455b0(boolean isVideoVisible);

        /* renamed from: c0 */
        void mo85457c0(boolean isDanmakuOn);

        /* renamed from: c4 */
        void mo85458c4(String msg);

        /* renamed from: j0 */
        void mo85467j0();

        /* renamed from: m0 */
        void mo85469m0(boolean isVisible);

        void onBack();

        /* renamed from: w */
        void mo85476w();
    }

    public RkPlayOperationLayout(Context context) {
        super(context);
        this.f80045n = true;
        this.f80046o = false;
        this.f80048q = true;
        this.f80049r = true;
        this.f80050s = true;
        this.f80051t = 0L;
        this.f80052u = 0L;
        this.f80053v = new RunnableC21677d();
        m85895u();
    }

    /* renamed from: A */
    public RkPlayOperationLayout m85871A(boolean isVisible) {
        this.f80044m.setVisibility(isVisible ? 0 : 8);
        return this;
    }

    /* renamed from: B */
    public RkPlayOperationLayout m85872B(int position) {
        this.f80044m.setSelection(position);
        return this;
    }

    /* renamed from: C */
    public RkPlayOperationLayout m85873C(boolean isVisible) {
        this.f80043l.setVisibility(isVisible ? 0 : 8);
        return this;
    }

    /* renamed from: D */
    public RkPlayOperationLayout m85874D(boolean isVisible) {
        this.f80036e.setVisibility(isVisible ? 0 : 8);
        return this;
    }

    /* renamed from: E */
    public RkPlayOperationLayout m85875E(boolean isVisible) {
        this.f80042k.setVisibility(isVisible ? 0 : 8);
        return this;
    }

    /* renamed from: F */
    public RkPlayOperationLayout m85876F(boolean isVisible) {
        this.f80037f.setVisibility(isVisible ? 0 : 8);
        return this;
    }

    /* renamed from: G */
    public RkPlayOperationLayout m85877G(boolean isVisible) {
        this.f80038g.setVisibility(isVisible ? 0 : 8);
        return this;
    }

    /* renamed from: H */
    public RkPlayOperationLayout m85878H(boolean isVisible) {
        this.f80041j.setVisibility(isVisible ? 0 : 8);
        return this;
    }

    /* renamed from: I */
    public RkPlayOperationLayout m85879I(boolean isPlaying) throws Resources.NotFoundException {
        this.f80049r = isPlaying;
        if (isPlaying) {
            Drawable drawable = getResources().getDrawable(C8207R.drawable.rk_play);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f80040i.setCompoundDrawables(drawable, null, null, null);
            return this;
        }
        Drawable drawable2 = getResources().getDrawable(C8207R.drawable.rk_pause);
        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
        this.f80040i.setCompoundDrawables(drawable2, null, null, null);
        return this;
    }

    /* renamed from: J */
    public final void m85880J(boolean isToolBarVisible) {
        this.f80033b.setVisibility(isToolBarVisible ? 0 : 8);
        this.f80039h.setVisibility((this.f80046o || isToolBarVisible) ? 0 : 8);
        InterfaceC21678e interfaceC21678e = this.f80054w;
        if (interfaceC21678e != null) {
            interfaceC21678e.mo85469m0(this.f80046o);
        }
        if (!isToolBarVisible) {
            removeCallbacks(this.f80053v);
        } else {
            removeCallbacks(this.f80053v);
            postDelayed(this.f80053v, 5000L);
        }
    }

    /* renamed from: K */
    public RkPlayOperationLayout m85881K(boolean isVideoVisible) throws Resources.NotFoundException {
        this.f80048q = isVideoVisible;
        m85882h();
        return this;
    }

    public RelativeLayout getBottomBar() {
        return this.f80039h;
    }

    public CharSequence getContent() {
        return this.f80044m.getText();
    }

    public int getSelection() {
        return this.f80044m.getSelectionStart();
    }

    /* renamed from: h */
    public final void m85882h() throws Resources.NotFoundException {
        if (this.f80048q) {
            Drawable drawable = getResources().getDrawable(C8207R.drawable.rk_show_video);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f80037f.setCompoundDrawables(drawable, null, null, null);
        } else {
            Drawable drawable2 = getResources().getDrawable(C8207R.drawable.rk_hide_video);
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            this.f80037f.setCompoundDrawables(drawable2, null, null, null);
        }
    }

    /* renamed from: i */
    public final boolean m85883i(String msg) {
        InterfaceC21678e interfaceC21678e = this.f80054w;
        if (interfaceC21678e != null) {
            return interfaceC21678e.mo85438I2(msg);
        }
        return false;
    }

    /* renamed from: k */
    public final void m85885k() {
        this.f80044m.setText("");
        m85894t();
    }

    /* renamed from: l */
    public final void m85886l() {
        InterfaceC21678e interfaceC21678e = this.f80054w;
        if (interfaceC21678e != null) {
            interfaceC21678e.onBack();
        }
    }

    /* renamed from: n */
    public final void m85888n() {
        InterfaceC21678e interfaceC21678e = this.f80054w;
        if (interfaceC21678e != null) {
            interfaceC21678e.mo85467j0();
        }
    }

    /* renamed from: o */
    public final void m85889o() throws Resources.NotFoundException {
        boolean z11 = this.f80050s;
        this.f80050s = !z11;
        if (z11) {
            Drawable drawable = getResources().getDrawable(C8207R.drawable.rk_switch_danmaku_off);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f80042k.setCompoundDrawables(drawable, null, null, null);
        } else {
            Drawable drawable2 = getResources().getDrawable(C8207R.drawable.rk_switch_danmaku_on);
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            this.f80042k.setCompoundDrawables(drawable2, null, null, null);
        }
        InterfaceC21678e interfaceC21678e = this.f80054w;
        if (interfaceC21678e != null) {
            interfaceC21678e.mo85457c0(this.f80050s);
        }
    }

    /* renamed from: p */
    public final void m85890p() throws Resources.NotFoundException {
        boolean z11 = this.f80049r;
        this.f80049r = !z11;
        if (z11) {
            Drawable drawable = getResources().getDrawable(C8207R.drawable.rk_pause);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f80040i.setCompoundDrawables(drawable, null, null, null);
        } else {
            Drawable drawable2 = getResources().getDrawable(C8207R.drawable.rk_play);
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            this.f80040i.setCompoundDrawables(drawable2, null, null, null);
        }
        InterfaceC21678e interfaceC21678e = this.f80054w;
        if (interfaceC21678e != null) {
            interfaceC21678e.mo85442O(this.f80049r);
        }
    }

    /* renamed from: q */
    public final void m85891q() {
        InterfaceC21678e interfaceC21678e = this.f80054w;
        if (interfaceC21678e != null) {
            interfaceC21678e.mo85449X();
        }
    }

    /* renamed from: r */
    public final void m85892r() throws Resources.NotFoundException {
        this.f80048q = !this.f80048q;
        m85882h();
        InterfaceC21678e interfaceC21678e = this.f80054w;
        if (interfaceC21678e != null) {
            interfaceC21678e.mo85455b0(this.f80048q);
        }
    }

    /* renamed from: s */
    public final void m85893s() {
        InterfaceC21678e interfaceC21678e = this.f80054w;
        if (interfaceC21678e != null) {
            interfaceC21678e.mo85476w();
        }
    }

    public void setOnRkPlayOperationListener(InterfaceC21678e onRkPlayOperationListener) {
        this.f80054w = onRkPlayOperationListener;
    }

    /* renamed from: t */
    public final void m85894t() {
        this.f80047p.hideSoftInputFromWindow(this.f80044m.getWindowToken(), 0);
    }

    /* renamed from: v */
    public final void m85896v() {
        this.f80032a.setOnTouchListener(new ViewOnTouchListenerC21674a());
        this.f80034c.setOnClickListener(this);
        this.f80036e.setOnClickListener(this);
        this.f80037f.setOnClickListener(this);
        this.f80038g.setOnClickListener(this);
        this.f80040i.setOnClickListener(this);
        this.f80041j.setOnClickListener(this);
        this.f80042k.setOnClickListener(this);
        this.f80043l.setOnClickListener(this);
        this.f80044m.setOnClickListener(this);
        this.f80044m.setOnFocusChangeListener(new ViewOnFocusChangeListenerC21675b());
    }

    /* renamed from: x */
    public boolean m85898x() {
        return this.f80049r;
    }

    /* renamed from: y */
    public RkPlayOperationLayout m85899y(CharSequence content) {
        this.f80044m.requestFocus();
        this.f80044m.setText(content);
        return this;
    }

    /* renamed from: z */
    public RkPlayOperationLayout m85900z(CharSequence name) {
        this.f80035d.setText(name);
        return this;
    }

    /* renamed from: j */
    public final boolean m85884j() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f80051t;
        this.f80052u = jCurrentTimeMillis;
        if (jCurrentTimeMillis <= 5000) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public final void m85887m(String msg) {
        if (TextUtils.isEmpty(msg)) {
            return;
        }
        if (m85883i(msg)) {
            C6518a.m23605j(getContext(), C8207R.string.cc_chat_not_repeat).m23623s();
            return;
        }
        if (m85884j()) {
            C6518a.m23606k(getContext(), getResources().getString(C8207R.string.cc_talk_prefix) + Math.round(this.f80052u / 1000) + getResources().getString(C8207R.string.cc_talk_suffix)).m23623s();
            return;
        }
        this.f80051t = System.currentTimeMillis();
        InterfaceC21678e interfaceC21678e = this.f80054w;
        if (interfaceC21678e != null) {
            interfaceC21678e.mo85458c4(msg);
        }
        postDelayed(new RunnableC21676c(), 200L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.back) {
            m85886l();
        } else if (id2 == C8207R.id.switch_video_doc) {
            m85891q();
        } else if (id2 == C8207R.id.switch_video_visible) {
            m85892r();
        } else if (id2 == C8207R.id.share) {
            m85888n();
        } else if (id2 == C8207R.id.play) {
            m85890p();
        } else if (id2 == C8207R.id.zoom) {
            m85893s();
        } else if (id2 == C8207R.id.switch_danmaku) {
            m85889o();
        } else if (id2 == C8207R.id.send) {
            m85887m(this.f80044m.getText().toString());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: u */
    public final void m85895u() {
        m85897w();
        m85896v();
        m85880J(this.f80045n);
    }

    /* renamed from: w */
    public final void m85897w() {
        this.f80047p = (InputMethodManager) getContext().getSystemService("input_method");
        this.f80032a = View.inflate(getContext(), C8207R.layout.view_rk_operation_play, this);
        setBackgroundColor(getResources().getColor(C8207R.color.transparent));
        this.f80033b = (RelativeLayout) findViewById(C8207R.id.top_bar);
        this.f80034c = (TextView) findViewById(C8207R.id.back);
        this.f80035d = (TextView) findViewById(C8207R.id.course_name);
        this.f80036e = (TextView) findViewById(C8207R.id.share);
        this.f80037f = (TextView) findViewById(C8207R.id.switch_video_visible);
        this.f80038g = (TextView) findViewById(C8207R.id.switch_video_doc);
        this.f80039h = (RelativeLayout) findViewById(C8207R.id.bottom_bar);
        this.f80040i = (TextView) findViewById(C8207R.id.play);
        this.f80041j = (TextView) findViewById(C8207R.id.zoom);
        this.f80042k = (TextView) findViewById(C8207R.id.switch_danmaku);
        this.f80043l = (Button) findViewById(C8207R.id.send);
        this.f80044m = (EditText) findViewById(C8207R.id.edit_chat);
    }

    public RkPlayOperationLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f80045n = true;
        this.f80046o = false;
        this.f80048q = true;
        this.f80049r = true;
        this.f80050s = true;
        this.f80051t = 0L;
        this.f80052u = 0L;
        this.f80053v = new RunnableC21677d();
        m85895u();
    }

    public RkPlayOperationLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f80045n = true;
        this.f80046o = false;
        this.f80048q = true;
        this.f80049r = true;
        this.f80050s = true;
        this.f80051t = 0L;
        this.f80052u = 0L;
        this.f80053v = new RunnableC21677d();
        m85895u();
    }
}
