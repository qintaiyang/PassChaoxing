package com.chaoxing.aivoiceui.p176ui.chat.input;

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
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicommon.utils.C5141l;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.input.AiInputLayout;
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.AiToolSwitchButton;
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display.AiChooseFileAnalysisView;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiLongPressRelativeLayout;
import com.chaoxing.android.log.d;
import com.hjq.shape.layout.ShapeRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p324q7.InterfaceC6704i;
import p385w7.InterfaceC7696f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiInputLayout extends AiLongPressRelativeLayout implements InterfaceC6704i, InterfaceC7696f, View.OnClickListener, TextWatcher {

    /* renamed from: A */
    public static final String f16356A = "AiInputLayout";

    /* renamed from: c */
    public ShapeRelativeLayout f16357c;

    /* renamed from: d */
    public ImageView f16358d;

    /* renamed from: e */
    public ImageView f16359e;

    /* renamed from: f */
    public AiEditText f16360f;

    /* renamed from: g */
    public AiChooseFileAnalysisView f16361g;

    /* renamed from: h */
    public View f16362h;

    /* renamed from: i */
    public AiToolSwitchButton f16363i;

    /* renamed from: j */
    public AiStopReceiveView f16364j;

    /* renamed from: k */
    public ImageView f16365k;

    /* renamed from: l */
    public View f16366l;

    /* renamed from: m */
    public View f16367m;

    /* renamed from: n */
    public ShapeRelativeLayout f16368n;

    /* renamed from: o */
    public VoiceWaveView f16369o;

    /* renamed from: p */
    public DrawerLayout f16370p;

    /* renamed from: q */
    public int f16371q;

    /* renamed from: r */
    public int f16372r;

    /* renamed from: s */
    public boolean f16373s;

    /* renamed from: t */
    public boolean f16374t;

    /* renamed from: u */
    public String f16375u;

    /* renamed from: v */
    public String f16376v;

    /* renamed from: w */
    public String f16377w;

    /* renamed from: x */
    public int f16378x;

    /* renamed from: y */
    public InterfaceC5516a f16379y;

    /* renamed from: z */
    public final Rect f16380z;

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
    public interface InterfaceC5516a {
        /* renamed from: a */
        void mo17441a(TouchState touchState);

        /* renamed from: b */
        void mo17442b(View view);

        /* renamed from: c */
        void mo17443c(String str);
    }

    public AiInputLayout(Context context) {
        this(context, null);
    }

    /* renamed from: B */
    public final void m17853B() {
        this.f16373s = true;
        this.f16360f.setCursorVisible(false);
        this.f16360f.clearFocus();
        this.f16368n.setSelected(false);
        this.f16367m.setVisibility(8);
        this.f16368n.setVisibility(0);
        this.f16362h.setVisibility(8);
        m17869u(false);
        InterfaceC5516a interfaceC5516a = this.f16379y;
        if (interfaceC5516a != null) {
            interfaceC5516a.mo17441a(TouchState.start);
        }
    }

    @Override // p385w7.InterfaceC7696f
    /* renamed from: Y8 */
    public void mo17401Y8() {
        setSendEnable(true);
        m17870v("");
        setVoiceInputMargin(0);
        this.f16357c.setPadding(0, 0, 0, 0);
    }

    @Override // p324q7.InterfaceC6704i
    /* renamed from: b */
    public void mo17857b() {
        this.f16374t = true;
        this.f16360f.setKeyboardState(true);
        this.f16360f.m17842f(0L);
        d.d().u().d(f16356A, "onSoftKeyboardShow::hasFocus:" + this.f16360f.hasFocus());
    }

    public void setCameraEnable(boolean z9) {
        boolean z10 = z9 && a5.d.e().m15747i();
        this.f16358d.setEnabled(z10);
        this.f16358d.setVisibility(z10 ? 0 : 8);
    }

    public void setToolSwitchEnable(boolean z9) {
        boolean z10 = z9 && a5.d.e().m15747i();
        this.f16363i.setEnabled(z10);
        this.f16363i.setVisibility(z10 ? 0 : 8);
    }

    public AiInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: A */
    private void m17845A() {
        InterfaceC5516a interfaceC5516a = this.f16379y;
        if (interfaceC5516a != null) {
            interfaceC5516a.mo17442b(this.f16358d);
        }
    }

    /* renamed from: C */
    private void m17846C() {
        this.f16367m.setVisibility(m17861m() ? 0 : 8);
        this.f16368n.setVisibility(8);
        this.f16362h.setVisibility(0);
        m17869u(true);
        InterfaceC5516a interfaceC5516a = this.f16379y;
        if (interfaceC5516a != null) {
            interfaceC5516a.mo17441a(this.f16373s ? TouchState.finish : TouchState.cancel);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m17848g(AiInputLayout aiInputLayout, String str) throws Resources.NotFoundException {
        aiInputLayout.f16360f.setText("");
        aiInputLayout.f16364j.setVisibility(0);
        InterfaceC5516a interfaceC5516a = aiInputLayout.f16379y;
        if (interfaceC5516a != null) {
            interfaceC5516a.mo17443c(str);
        }
    }

    private String getCurrentHint() {
        return !TextUtils.isEmpty(this.f16377w) ? this.f16377w : (!this.f16360f.isFocused() || TextUtils.isEmpty(this.f16376v)) ? this.f16375u : this.f16376v;
    }

    /* renamed from: k */
    public static DrawerLayout m17851k(ViewParent viewParent) {
        if (viewParent == null) {
            return null;
        }
        if (viewParent instanceof DrawerLayout) {
            DrawerLayout drawerLayout = (DrawerLayout) viewParent;
            if (drawerLayout.getDrawerLockMode(GravityCompat.START) == 0) {
                return drawerLayout;
            }
        }
        return m17851k(viewParent.getParent());
    }

    private void setVoiceInputMargin(int i9) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f16368n.getLayoutParams();
        layoutParams.leftMargin = i9;
        layoutParams.rightMargin = i9;
        this.f16368n.setLayoutParams(layoutParams);
    }

    /* renamed from: D */
    public void m17854D() {
        this.f16372r = this.f16372r > 0 ? 0 : 1;
        m17871w(this.f16360f.getContent());
        if (m17861m()) {
            this.f16359e.setImageResource(C5421R.drawable.cxai_ic_text_input);
            this.f16366l.setVisibility(0);
            this.f16367m.setVisibility(0);
            C5141l.m15633a(this.f16360f);
            return;
        }
        this.f16359e.setImageResource(C5421R.drawable.cxai_ic_voice_input);
        this.f16366l.setVisibility(8);
        this.f16367m.setVisibility(8);
        if (this.f16378x == 1) {
            C5141l.m15637e(this.f16360f);
        }
    }

    /* renamed from: E */
    public AiToolSwitchButton m17855E() {
        return this.f16363i;
    }

    @Override // p324q7.InterfaceC6704i
    /* renamed from: c */
    public void mo17858c() {
        C5141l.m15633a(this.f16360f);
    }

    @Override // p324q7.InterfaceC6704i
    /* renamed from: h0 */
    public void mo17859h0(boolean z9) {
        this.f16374t = z9;
        this.f16360f.setKeyboardState(z9);
        if (z9) {
            return;
        }
        this.f16360f.setCursorVisible(false);
        this.f16360f.clearFocus();
    }

    /* renamed from: j */
    public View m17860j() {
        return this.f16358d;
    }

    /* renamed from: m */
    public boolean m17861m() {
        return this.f16372r > 0;
    }

    /* renamed from: p */
    public final void m17864p() {
        String strTrim = this.f16360f.getContent().trim();
        if (this.f16361g.getVisibility() == 0 && TextUtils.isEmpty(strTrim)) {
            strTrim = getContext().getString(C5421R.string.cxai_organize_core_content);
        }
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        m17873y(strTrim);
    }

    /* renamed from: r */
    public final void m17866r() throws Resources.NotFoundException {
        this.f16364j.setVisibility(8);
        C5467c.m17329a().mo1978g();
    }

    /* renamed from: s */
    public final void m17867s() {
        if (this.f16363i.m18030b()) {
            this.f16363i.close();
        } else {
            this.f16363i.open();
        }
        InterfaceC5516a interfaceC5516a = this.f16379y;
        if (interfaceC5516a != null) {
            interfaceC5516a.mo17442b(this.f16363i);
        }
    }

    public void setCallback(InterfaceC5516a interfaceC5516a) {
        this.f16379y = interfaceC5516a;
    }

    public void setDefFocusHint(String str) {
        this.f16376v = str;
    }

    public void setDefHint(String str) {
        this.f16375u = str;
        this.f16360f.setHint(str);
        AiEditText aiEditText = this.f16360f;
        aiEditText.setText(aiEditText.getText());
    }

    public void setInputText(String str) {
        this.f16360f.setText(str);
    }

    public void setInputTheme(int i9) {
        this.f16378x = i9;
        if (i9 == 1) {
            this.f16360f.setTextSize(2, 13.0f);
            this.f16360f.setHintTextColor(-6710887);
            this.f16366l.setBackgroundColor(-1117963);
            this.f16357c.getShapeDrawableBuilder().m0(-1117963).R();
            this.f16363i.setVisibility(8);
            return;
        }
        this.f16360f.setTextSize(2, 15.0f);
        this.f16360f.setHintTextColor(-3355444);
        this.f16366l.setBackgroundColor(-1);
        this.f16357c.getShapeDrawableBuilder().m0(-1).R();
        AiToolSwitchButton aiToolSwitchButton = this.f16363i;
        aiToolSwitchButton.setVisibility(aiToolSwitchButton.isEnabled() ? 0 : 8);
    }

    public void setSendEnable(boolean z9) {
        this.f16365k.setEnabled(z9);
        this.f16365k.setBackgroundColor(z9 ? -16737793 : -5054209);
    }

    public void setVoiceDecibel(int i9) {
        this.f16369o.setVoiceDb(i9);
    }

    /* renamed from: t */
    public final void m17868t(int i9, int i10) {
        this.f16368n.getGlobalVisibleRect(this.f16380z);
        boolean z9 = i10 >= this.f16380z.top;
        this.f16373s = z9;
        this.f16368n.setSelected(!z9);
        InterfaceC5516a interfaceC5516a = this.f16379y;
        if (interfaceC5516a != null) {
            interfaceC5516a.mo17441a(this.f16373s ? TouchState.move : TouchState.moveOver);
        }
    }

    /* renamed from: u */
    public final void m17869u(boolean z9) {
        if (this.f16370p == null) {
            DrawerLayout drawerLayoutM17851k = m17851k(getParent());
            this.f16370p = drawerLayoutM17851k;
            if (drawerLayoutM17851k != null) {
                this.f16371q = drawerLayoutM17851k.getDrawerLockMode(GravityCompat.START);
            }
        }
        DrawerLayout drawerLayout = this.f16370p;
        if (drawerLayout != null) {
            drawerLayout.setDrawerLockMode(z9 ? this.f16371q : 1);
        }
    }

    /* renamed from: v */
    public void m17870v(String str) {
        this.f16377w = str;
        this.f16360f.setHint(getCurrentHint());
        String content = this.f16360f.getContent();
        this.f16360f.setText(content);
        this.f16360f.setSelection(content.length());
    }

    /* renamed from: w */
    public final void m17871w(@NonNull String str) {
        boolean zIsEmpty = this.f16361g.getChooseFileList().isEmpty();
        AiToolSwitchButton aiToolSwitchButton = this.f16363i;
        aiToolSwitchButton.setVisibility((zIsEmpty && aiToolSwitchButton.isEnabled()) ? 0 : 8);
        if (m17861m()) {
            this.f16365k.setVisibility(8);
        } else if (str.trim().isEmpty()) {
            this.f16365k.setVisibility(zIsEmpty ? 8 : 0);
        } else {
            this.f16365k.setVisibility(0);
        }
    }

    /* renamed from: x */
    public void m17872x(boolean z9) throws Resources.NotFoundException {
        this.f16364j.setVisibility(z9 ? 0 : 8);
    }

    /* renamed from: y */
    public void m17873y(final String str) {
        if (this.f16365k.isEnabled()) {
            if (this.f16374t) {
                mo17858c();
            }
            postDelayed(new Runnable() { // from class: p7.c
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    AiInputLayout.m17848g(this.f20003a, str);
                }
            }, this.f16374t ? 150L : 0L);
        }
    }

    /* renamed from: z */
    public void m17874z() {
        this.f16360f.setCursorVisible(false);
        this.f16360f.clearFocus();
        this.f16360f.setText("");
        this.f16361g.m18046j();
        setInputTheme(0);
    }

    public AiInputLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16380z = new Rect();
        m17852l();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: l */
    private void m17852l() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_input, this);
        this.f16357c = viewInflate.findViewById(C5421R.id.rl_input_container);
        this.f16358d = (ImageView) viewInflate.findViewById(C5421R.id.iv_camera);
        this.f16359e = (ImageView) viewInflate.findViewById(C5421R.id.iv_voice);
        this.f16361g = (AiChooseFileAnalysisView) viewInflate.findViewById(C5421R.id.view_choose_file);
        this.f16360f = (AiEditText) viewInflate.findViewById(C5421R.id.et_input);
        this.f16362h = viewInflate.findViewById(C5421R.id.ll_right_buttons);
        this.f16363i = (AiToolSwitchButton) viewInflate.findViewById(C5421R.id.view_tool_panel_open);
        this.f16364j = (AiStopReceiveView) viewInflate.findViewById(C5421R.id.view_stop_receive);
        this.f16365k = (ImageView) viewInflate.findViewById(C5421R.id.iv_send);
        this.f16366l = viewInflate.findViewById(C5421R.id.view_speak);
        this.f16367m = viewInflate.findViewById(C5421R.id.tv_hold_down_speak);
        this.f16368n = viewInflate.findViewById(C5421R.id.rl_voice_input_container);
        this.f16369o = (VoiceWaveView) viewInflate.findViewById(C5421R.id.view_voice_wave);
        this.f16360f.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p7.d
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z9) {
                this.f20005a.m17862n(view, z9);
            }
        });
        this.f16360f.addTextChangedListener(this);
        this.f16358d.setOnClickListener(this);
        this.f16359e.setOnClickListener(this);
        this.f16363i.setOnClickListener(this);
        this.f16365k.setOnClickListener(this);
        this.f16364j.setOnClickListener(this);
        this.f16366l.setOnTouchListener(new View.OnTouchListener() { // from class: p7.e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f20006a.m17865q(view, motionEvent);
            }
        });
        setOnLongClickListener(new View.OnLongClickListener() { // from class: p7.f
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f20007a.m17863o(view);
            }
        });
    }

    @Override // p385w7.InterfaceC7696f
    /* renamed from: D7 */
    public void mo17375D7() {
        setVoiceInputMargin((int) C5133d.m15540a(getContext(), 15.0f));
        this.f16357c.setPadding(0, 0, 0, (int) C5133d.m15540a(getContext(), 10.0f));
    }

    @Override // p324q7.InterfaceC6704i
    /* renamed from: a */
    public void mo17856a() {
        if (!m17861m()) {
            C5141l.m15637e(this.f16360f);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i9;
        d.d().u().d(f16356A, "afterTextChanged:" + editable.toString());
        ImageView imageView = this.f16358d;
        int i10 = 8;
        if (imageView.isEnabled() && editable.length() == 0) {
            i9 = 0;
        } else {
            i9 = 8;
        }
        imageView.setVisibility(i9);
        ImageView imageView2 = this.f16359e;
        if (editable.toString().trim().isEmpty()) {
            i10 = 0;
        }
        imageView2.setVisibility(i10);
        m17871w(editable.toString());
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.AiLongPressRelativeLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.f16766a) {
            m17865q(this, motionEvent);
        }
        return zDispatchTouchEvent;
    }

    @Override // p385w7.InterfaceC7696f
    /* renamed from: j6 */
    public void mo17415j6(boolean z9) {
        setSendEnable(z9);
        m17870v(getContext().getString(C5421R.string.cxai_organize_core_content));
    }

    /* renamed from: n */
    public final void m17862n(View view, boolean z9) {
        d.d().u().d(f16356A, "onEditFocusChange:" + z9);
        this.f16360f.setHint(getCurrentHint());
        AiEditText aiEditText = this.f16360f;
        aiEditText.setText(aiEditText.getText());
    }

    /* renamed from: o */
    public final boolean m17863o(View view) {
        if (!m17861m() && !this.f16360f.isFocused() && this.f16360f.getContent().isEmpty()) {
            m17853B();
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16358d) {
            m17845A();
        } else if (view == this.f16359e) {
            m17854D();
        } else if (view == this.f16363i) {
            m17867s();
        } else if (view == this.f16365k) {
            m17864p();
        } else if (view == this.f16364j) {
            m17866r();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m17865q(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else {
                    m17868t((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                }
            } else {
                m17846C();
            }
        } else {
            m17853B();
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
    }
}
