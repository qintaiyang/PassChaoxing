package com.chaoxing.aivoiceui.p209ui.chat.input;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5667l;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.input.AiInputLayout;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.AiToolSwitchButton;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display.AiChooseFileAnalysisView;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiLongPressRelativeLayout;
import com.chaoxing.android.log.C6335d;
import com.hjq.shape.layout.ShapeRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p006a5.C0094d;
import p1041w7.InterfaceC41144f;
import p876q7.InterfaceC39235i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiInputLayout extends AiLongPressRelativeLayout implements InterfaceC39235i, InterfaceC41144f, View.OnClickListener, TextWatcher {

    /* renamed from: A */
    public static final String f18083A = "AiInputLayout";

    /* renamed from: c */
    public ShapeRelativeLayout f18084c;

    /* renamed from: d */
    public ImageView f18085d;

    /* renamed from: e */
    public ImageView f18086e;

    /* renamed from: f */
    public AiEditText f18087f;

    /* renamed from: g */
    public AiChooseFileAnalysisView f18088g;

    /* renamed from: h */
    public View f18089h;

    /* renamed from: i */
    public AiToolSwitchButton f18090i;

    /* renamed from: j */
    public AiStopReceiveView f18091j;

    /* renamed from: k */
    public ImageView f18092k;

    /* renamed from: l */
    public View f18093l;

    /* renamed from: m */
    public View f18094m;

    /* renamed from: n */
    public ShapeRelativeLayout f18095n;

    /* renamed from: o */
    public VoiceWaveView f18096o;

    /* renamed from: p */
    public DrawerLayout f18097p;

    /* renamed from: q */
    public int f18098q;

    /* renamed from: r */
    public int f18099r;

    /* renamed from: s */
    public boolean f18100s;

    /* renamed from: t */
    public boolean f18101t;

    /* renamed from: u */
    public String f18102u;

    /* renamed from: v */
    public String f18103v;

    /* renamed from: w */
    public String f18104w;

    /* renamed from: x */
    public int f18105x;

    /* renamed from: y */
    public InterfaceC6042a f18106y;

    /* renamed from: z */
    public final Rect f18107z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TouchState {
        start,
        move,
        moveOver,
        finish,
        cancel
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.input.AiInputLayout$a */
    public interface InterfaceC6042a {
        /* renamed from: a */
        void mo20700a(TouchState touchState);

        /* renamed from: b */
        void mo20701b(View view);

        /* renamed from: c */
        void mo20702c(String str);
    }

    public AiInputLayout(Context context) {
        this(context, null);
    }

    /* renamed from: B */
    public final void m21104B() {
        this.f18100s = true;
        this.f18087f.setCursorVisible(false);
        this.f18087f.clearFocus();
        this.f18095n.setSelected(false);
        this.f18094m.setVisibility(8);
        this.f18095n.setVisibility(0);
        this.f18089h.setVisibility(8);
        m21120u(false);
        InterfaceC6042a interfaceC6042a = this.f18106y;
        if (interfaceC6042a != null) {
            interfaceC6042a.mo20700a(TouchState.start);
        }
    }

    @Override // p1041w7.InterfaceC41144f
    /* renamed from: Y8 */
    public void mo20660Y8() {
        setSendEnable(true);
        m21121v("");
        setVoiceInputMargin(0);
        this.f18084c.setPadding(0, 0, 0, 0);
    }

    @Override // p876q7.InterfaceC39235i
    /* renamed from: b */
    public void mo21108b() {
        this.f18101t = true;
        this.f18087f.setKeyboardState(true);
        this.f18087f.m21093f(0L);
        C6335d.m22919d().m23008u().mo22905d(f18083A, "onSoftKeyboardShow::hasFocus:" + this.f18087f.hasFocus());
    }

    public void setCameraEnable(boolean z11) {
        boolean z12 = z11 && C0094d.m405e().m19007i();
        this.f18085d.setEnabled(z12);
        this.f18085d.setVisibility(z12 ? 0 : 8);
    }

    public void setToolSwitchEnable(boolean z11) {
        boolean z12 = z11 && C0094d.m405e().m19007i();
        this.f18090i.setEnabled(z12);
        this.f18090i.setVisibility(z12 ? 0 : 8);
    }

    public AiInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: A */
    private void m21096A() {
        InterfaceC6042a interfaceC6042a = this.f18106y;
        if (interfaceC6042a != null) {
            interfaceC6042a.mo20701b(this.f18085d);
        }
    }

    /* renamed from: C */
    private void m21097C() {
        this.f18094m.setVisibility(m21112m() ? 0 : 8);
        this.f18095n.setVisibility(8);
        this.f18089h.setVisibility(0);
        m21120u(true);
        InterfaceC6042a interfaceC6042a = this.f18106y;
        if (interfaceC6042a != null) {
            interfaceC6042a.mo20700a(this.f18100s ? TouchState.finish : TouchState.cancel);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m21099g(AiInputLayout aiInputLayout, String str) throws Resources.NotFoundException {
        aiInputLayout.f18087f.setText("");
        aiInputLayout.f18091j.setVisibility(0);
        InterfaceC6042a interfaceC6042a = aiInputLayout.f18106y;
        if (interfaceC6042a != null) {
            interfaceC6042a.mo20702c(str);
        }
    }

    private String getCurrentHint() {
        return !TextUtils.isEmpty(this.f18104w) ? this.f18104w : (!this.f18087f.isFocused() || TextUtils.isEmpty(this.f18103v)) ? this.f18102u : this.f18103v;
    }

    /* renamed from: k */
    public static DrawerLayout m21102k(ViewParent viewParent) {
        if (viewParent == null) {
            return null;
        }
        if (viewParent instanceof DrawerLayout) {
            DrawerLayout drawerLayout = (DrawerLayout) viewParent;
            if (drawerLayout.getDrawerLockMode(GravityCompat.START) == 0) {
                return drawerLayout;
            }
        }
        return m21102k(viewParent.getParent());
    }

    private void setVoiceInputMargin(int i11) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f18095n.getLayoutParams();
        layoutParams.leftMargin = i11;
        layoutParams.rightMargin = i11;
        this.f18095n.setLayoutParams(layoutParams);
    }

    /* renamed from: D */
    public void m21105D() {
        this.f18099r = this.f18099r > 0 ? 0 : 1;
        m21122w(this.f18087f.getContent());
        if (m21112m()) {
            this.f18086e.setImageResource(C5947R.drawable.cxai_ic_text_input);
            this.f18093l.setVisibility(0);
            this.f18094m.setVisibility(0);
            C5667l.m18893a(this.f18087f);
            return;
        }
        this.f18086e.setImageResource(C5947R.drawable.cxai_ic_voice_input);
        this.f18093l.setVisibility(8);
        this.f18094m.setVisibility(8);
        if (this.f18105x == 1) {
            C5667l.m18897e(this.f18087f);
        }
    }

    /* renamed from: E */
    public AiToolSwitchButton m21106E() {
        return this.f18090i;
    }

    @Override // p876q7.InterfaceC39235i
    /* renamed from: c */
    public void mo21109c() {
        C5667l.m18893a(this.f18087f);
    }

    @Override // p876q7.InterfaceC39235i
    /* renamed from: h0 */
    public void mo21110h0(boolean z11) {
        this.f18101t = z11;
        this.f18087f.setKeyboardState(z11);
        if (z11) {
            return;
        }
        this.f18087f.setCursorVisible(false);
        this.f18087f.clearFocus();
    }

    /* renamed from: j */
    public View m21111j() {
        return this.f18085d;
    }

    /* renamed from: m */
    public boolean m21112m() {
        return this.f18099r > 0;
    }

    /* renamed from: p */
    public final void m21115p() {
        String strTrim = this.f18087f.getContent().trim();
        if (this.f18088g.getVisibility() == 0 && TextUtils.isEmpty(strTrim)) {
            strTrim = getContext().getString(C5947R.string.cxai_organize_core_content);
        }
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        m21124y(strTrim);
    }

    /* renamed from: r */
    public final void m21117r() throws Resources.NotFoundException {
        this.f18091j.setVisibility(8);
        C5993c.m20588a().mo4015g();
    }

    /* renamed from: s */
    public final void m21118s() {
        if (this.f18090i.m21280b()) {
            this.f18090i.close();
        } else {
            this.f18090i.open();
        }
        InterfaceC6042a interfaceC6042a = this.f18106y;
        if (interfaceC6042a != null) {
            interfaceC6042a.mo20701b(this.f18090i);
        }
    }

    public void setCallback(InterfaceC6042a interfaceC6042a) {
        this.f18106y = interfaceC6042a;
    }

    public void setDefFocusHint(String str) {
        this.f18103v = str;
    }

    public void setDefHint(String str) {
        this.f18102u = str;
        this.f18087f.setHint(str);
        AiEditText aiEditText = this.f18087f;
        aiEditText.setText(aiEditText.getText());
    }

    public void setInputText(String str) {
        this.f18087f.setText(str);
    }

    public void setInputTheme(int i11) {
        this.f18105x = i11;
        if (i11 == 1) {
            this.f18087f.setTextSize(2, 13.0f);
            this.f18087f.setHintTextColor(-6710887);
            this.f18093l.setBackgroundColor(-1117963);
            this.f18084c.getShapeDrawableBuilder().m170142m0(-1117963).m170108R();
            this.f18090i.setVisibility(8);
            return;
        }
        this.f18087f.setTextSize(2, 15.0f);
        this.f18087f.setHintTextColor(-3355444);
        this.f18093l.setBackgroundColor(-1);
        this.f18084c.getShapeDrawableBuilder().m170142m0(-1).m170108R();
        AiToolSwitchButton aiToolSwitchButton = this.f18090i;
        aiToolSwitchButton.setVisibility(aiToolSwitchButton.isEnabled() ? 0 : 8);
    }

    public void setSendEnable(boolean z11) {
        this.f18092k.setEnabled(z11);
        this.f18092k.setBackgroundColor(z11 ? -16737793 : -5054209);
    }

    public void setVoiceDecibel(int i11) {
        this.f18096o.setVoiceDb(i11);
    }

    /* renamed from: t */
    public final void m21119t(int i11, int i12) {
        this.f18095n.getGlobalVisibleRect(this.f18107z);
        boolean z11 = i12 >= this.f18107z.top;
        this.f18100s = z11;
        this.f18095n.setSelected(!z11);
        InterfaceC6042a interfaceC6042a = this.f18106y;
        if (interfaceC6042a != null) {
            interfaceC6042a.mo20700a(this.f18100s ? TouchState.move : TouchState.moveOver);
        }
    }

    /* renamed from: u */
    public final void m21120u(boolean z11) {
        if (this.f18097p == null) {
            DrawerLayout drawerLayoutM21102k = m21102k(getParent());
            this.f18097p = drawerLayoutM21102k;
            if (drawerLayoutM21102k != null) {
                this.f18098q = drawerLayoutM21102k.getDrawerLockMode(GravityCompat.START);
            }
        }
        DrawerLayout drawerLayout = this.f18097p;
        if (drawerLayout != null) {
            drawerLayout.setDrawerLockMode(z11 ? this.f18098q : 1);
        }
    }

    /* renamed from: v */
    public void m21121v(String str) {
        this.f18104w = str;
        this.f18087f.setHint(getCurrentHint());
        String content = this.f18087f.getContent();
        this.f18087f.setText(content);
        this.f18087f.setSelection(content.length());
    }

    /* renamed from: w */
    public final void m21122w(@NonNull String str) {
        boolean zIsEmpty = this.f18088g.getChooseFileList().isEmpty();
        AiToolSwitchButton aiToolSwitchButton = this.f18090i;
        aiToolSwitchButton.setVisibility((zIsEmpty && aiToolSwitchButton.isEnabled()) ? 0 : 8);
        if (m21112m()) {
            this.f18092k.setVisibility(8);
        } else if (str.trim().isEmpty()) {
            this.f18092k.setVisibility(zIsEmpty ? 8 : 0);
        } else {
            this.f18092k.setVisibility(0);
        }
    }

    /* renamed from: x */
    public void m21123x(boolean z11) throws Resources.NotFoundException {
        this.f18091j.setVisibility(z11 ? 0 : 8);
    }

    /* renamed from: y */
    public void m21124y(final String str) {
        if (this.f18092k.isEnabled()) {
            if (this.f18101t) {
                mo21109c();
            }
            postDelayed(new Runnable() { // from class: p7.c
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    AiInputLayout.m21099g(this.f141918a, str);
                }
            }, this.f18101t ? 150L : 0L);
        }
    }

    /* renamed from: z */
    public void m21125z() {
        this.f18087f.setCursorVisible(false);
        this.f18087f.clearFocus();
        this.f18087f.setText("");
        this.f18088g.m21296j();
        setInputTheme(0);
    }

    public AiInputLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18107z = new Rect();
        m21103l();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: l */
    private void m21103l() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_input, this);
        this.f18084c = (ShapeRelativeLayout) viewInflate.findViewById(C5947R.id.rl_input_container);
        this.f18085d = (ImageView) viewInflate.findViewById(C5947R.id.iv_camera);
        this.f18086e = (ImageView) viewInflate.findViewById(C5947R.id.iv_voice);
        this.f18088g = (AiChooseFileAnalysisView) viewInflate.findViewById(C5947R.id.view_choose_file);
        this.f18087f = (AiEditText) viewInflate.findViewById(C5947R.id.et_input);
        this.f18089h = viewInflate.findViewById(C5947R.id.ll_right_buttons);
        this.f18090i = (AiToolSwitchButton) viewInflate.findViewById(C5947R.id.view_tool_panel_open);
        this.f18091j = (AiStopReceiveView) viewInflate.findViewById(C5947R.id.view_stop_receive);
        this.f18092k = (ImageView) viewInflate.findViewById(C5947R.id.iv_send);
        this.f18093l = viewInflate.findViewById(C5947R.id.view_speak);
        this.f18094m = viewInflate.findViewById(C5947R.id.tv_hold_down_speak);
        this.f18095n = (ShapeRelativeLayout) viewInflate.findViewById(C5947R.id.rl_voice_input_container);
        this.f18096o = (VoiceWaveView) viewInflate.findViewById(C5947R.id.view_voice_wave);
        this.f18087f.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p7.d
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                this.f141920a.m21113n(view, z11);
            }
        });
        this.f18087f.addTextChangedListener(this);
        this.f18085d.setOnClickListener(this);
        this.f18086e.setOnClickListener(this);
        this.f18090i.setOnClickListener(this);
        this.f18092k.setOnClickListener(this);
        this.f18091j.setOnClickListener(this);
        this.f18093l.setOnTouchListener(new View.OnTouchListener() { // from class: p7.e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f141921a.m21116q(view, motionEvent);
            }
        });
        setOnLongClickListener(new View.OnLongClickListener() { // from class: p7.f
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f141922a.m21114o(view);
            }
        });
    }

    @Override // p1041w7.InterfaceC41144f
    /* renamed from: D7 */
    public void mo20634D7() {
        setVoiceInputMargin((int) C5659d.m18810a(getContext(), 15.0f));
        this.f18084c.setPadding(0, 0, 0, (int) C5659d.m18810a(getContext(), 10.0f));
    }

    @Override // p876q7.InterfaceC39235i
    /* renamed from: a */
    public void mo21107a() {
        if (!m21112m()) {
            C5667l.m18897e(this.f18087f);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i11;
        C6335d.m22919d().m23008u().mo22905d(f18083A, "afterTextChanged:" + editable.toString());
        ImageView imageView = this.f18085d;
        int i12 = 8;
        if (imageView.isEnabled() && editable.length() == 0) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView.setVisibility(i11);
        ImageView imageView2 = this.f18086e;
        if (editable.toString().trim().isEmpty()) {
            i12 = 0;
        }
        imageView2.setVisibility(i12);
        m21122w(editable.toString());
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.AiLongPressRelativeLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.f18493a) {
            m21116q(this, motionEvent);
        }
        return zDispatchTouchEvent;
    }

    @Override // p1041w7.InterfaceC41144f
    /* renamed from: j6 */
    public void mo20674j6(boolean z11) {
        setSendEnable(z11);
        m21121v(getContext().getString(C5947R.string.cxai_organize_core_content));
    }

    /* renamed from: n */
    public final void m21113n(View view, boolean z11) {
        C6335d.m22919d().m23008u().mo22905d(f18083A, "onEditFocusChange:" + z11);
        this.f18087f.setHint(getCurrentHint());
        AiEditText aiEditText = this.f18087f;
        aiEditText.setText(aiEditText.getText());
    }

    /* renamed from: o */
    public final boolean m21114o(View view) {
        if (!m21112m() && !this.f18087f.isFocused() && this.f18087f.getContent().isEmpty()) {
            m21104B();
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18085d) {
            m21096A();
        } else if (view == this.f18086e) {
            m21105D();
        } else if (view == this.f18090i) {
            m21118s();
        } else if (view == this.f18092k) {
            m21115p();
        } else if (view == this.f18091j) {
            m21117r();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m21116q(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else {
                    m21119t((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                }
            } else {
                m21097C();
            }
        } else {
            m21104B();
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
