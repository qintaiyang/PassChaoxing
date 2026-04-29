package com.chaoxing.mobile.player.danmu.view;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.live.C16605b;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.LiveEmojiPanel;
import com.chaoxing.mobile.player.danmu.view.VideoDanmuEditText;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SendDanmuView extends RelativeLayout {

    /* renamed from: a */
    public VideoDanmuEditText f75855a;

    /* renamed from: b */
    public ImageView f75856b;

    /* renamed from: c */
    public ImageView f75857c;

    /* renamed from: d */
    public TextView f75858d;

    /* renamed from: e */
    public LiveEmojiPanel f75859e;

    /* renamed from: f */
    public InputMethodManager f75860f;

    /* renamed from: g */
    public final Handler f75861g;

    /* renamed from: h */
    public InterfaceC20640i f75862h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.SendDanmuView$a */
    public class C20632a implements LiveEmojiPanel.InterfaceC16469e {
        public C20632a() {
        }

        @Override // com.chaoxing.mobile.live.LiveEmojiPanel.InterfaceC16469e
        /* renamed from: a */
        public void mo63732a(C16605b.b info) {
            if (SendDanmuView.this.f75862h != null) {
                SendDanmuView.this.f75862h.mo81631a(info.m64570b(), true);
            }
            SendDanmuView.this.setSmilePanelState(false);
        }

        @Override // com.chaoxing.mobile.live.LiveEmojiPanel.InterfaceC16469e
        /* renamed from: b */
        public void mo63733b(SmileUtils.C10002a smileData) {
            try {
                if ("[del]".equals(smileData.f33455a)) {
                    SendDanmuView.this.f75855a.onKeyDown(67, new KeyEvent(0, 67));
                    return;
                }
                int selectionStart = SendDanmuView.this.f75855a.getSelectionStart();
                Spannable smiledText = SmileUtils.getSmiledText(SendDanmuView.this.getContext(), smileData);
                Editable editableText = SendDanmuView.this.f75855a.getEditableText();
                if (selectionStart >= 0 && selectionStart < editableText.length()) {
                    editableText.insert(selectionStart, smiledText);
                    return;
                }
                editableText.append((CharSequence) smiledText);
            } catch (Exception e11) {
                C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.SendDanmuView$b */
    public class C20633b implements TextView.OnEditorActionListener {
        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (actionId != 4) {
                return true;
            }
            SendDanmuView.this.m81658l();
            return true;
        }

        public C20633b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.view.SendDanmuView$c */
    public class ViewOnLongClickListenerC20634c implements View.OnLongClickListener {
        public ViewOnLongClickListenerC20634c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            SendDanmuView.this.m81657k();
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.SendDanmuView$d */
    public class C20635d implements TextWatcher {
        public C20635d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            SendDanmuView.this.m81664r();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.SendDanmuView$e */
    public class C20636e implements VideoDanmuEditText.InterfaceC20641a {
        public C20636e() {
        }

        @Override // com.chaoxing.mobile.player.danmu.view.VideoDanmuEditText.InterfaceC20641a
        /* renamed from: a */
        public void mo81665a() {
            SendDanmuView.this.m81655i();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.view.SendDanmuView$f */
    public class RunnableC20637f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC20637f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SendDanmuView.this.setSmilePanelState(true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.view.SendDanmuView$g */
    public class RunnableC20638g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC20638g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SendDanmuView.this.f75860f.showSoftInput(SendDanmuView.this.f75855a, 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.view.SendDanmuView$h */
    public class ViewOnClickListenerC20639h implements View.OnClickListener {
        public ViewOnClickListenerC20639h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btn_emoji) {
                SendDanmuView.this.m81656j();
            } else if (id2 == C8207R.id.write_message || id2 == C8207R.id.btn_keyboard) {
                SendDanmuView.this.m81657k();
            } else if (id2 == C8207R.id.btn_send) {
                SendDanmuView.this.m81658l();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.SendDanmuView$i */
    public interface InterfaceC20640i {
        /* renamed from: a */
        void mo81631a(String message, boolean isBigSmile);
    }

    public SendDanmuView(Context context) {
        super(context);
        this.f75861g = new Handler();
        m81661o();
    }

    /* renamed from: k */
    public final void m81657k() {
        setSmilePanelState(false);
        m81659m();
        m81663q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSmilePanelState(boolean isShow) {
        if (isShow) {
            this.f75859e.setVisibility(0);
            this.f75856b.setVisibility(8);
            this.f75857c.setVisibility(0);
        } else {
            this.f75859e.setVisibility(8);
            this.f75856b.setVisibility(0);
            this.f75857c.setVisibility(8);
        }
    }

    /* renamed from: l */
    public final void m81658l() {
        Editable text = this.f75855a.getText();
        InterfaceC20640i interfaceC20640i = this.f75862h;
        if (interfaceC20640i != null) {
            interfaceC20640i.mo81631a(text.toString(), false);
        }
        m81655i();
        this.f75855a.setText("");
    }

    /* renamed from: m */
    public final void m81659m() {
        this.f75855a.setFocusable(true);
        this.f75855a.setFocusableInTouchMode(true);
        this.f75855a.requestFocus();
    }

    /* renamed from: n */
    public final void m81660n() {
        this.f75860f.hideSoftInputFromWindow(this.f75855a.getWindowToken(), 2);
    }

    /* renamed from: p */
    public final void m81662p() {
        this.f75855a.setOnClickListener(new ViewOnClickListenerC20639h());
        this.f75856b.setOnClickListener(new ViewOnClickListenerC20639h());
        this.f75857c.setOnClickListener(new ViewOnClickListenerC20639h());
        this.f75858d.setOnClickListener(new ViewOnClickListenerC20639h());
        this.f75859e.setOnEmojiListener(new C20632a());
        this.f75855a.setOnEditorActionListener(new C20633b());
        this.f75855a.setOnLongClickListener(new ViewOnLongClickListenerC20634c());
        this.f75855a.addTextChangedListener(new C20635d());
        this.f75855a.m81666b(new C20636e());
    }

    /* renamed from: q */
    public final void m81663q() {
        this.f75861g.postDelayed(new RunnableC20638g(), 150L);
    }

    /* renamed from: r */
    public final void m81664r() {
        if (TextUtils.isEmpty(this.f75855a.getText())) {
            this.f75858d.setEnabled(false);
        } else {
            this.f75858d.setEnabled(true);
        }
    }

    public void setSendDanmuBarListener(InterfaceC20640i sendDanmuBarListener) {
        this.f75862h = sendDanmuBarListener;
    }

    /* renamed from: i */
    public void m81655i() {
        m81660n();
        setSmilePanelState(false);
    }

    /* renamed from: j */
    public final void m81656j() {
        m81660n();
        this.f75861g.postDelayed(new RunnableC20637f(), 12L);
    }

    /* renamed from: o */
    public final void m81661o() {
        View.inflate(getContext(), C8207R.layout.video_send_danmu_bar, this);
        findViewById(C8207R.id.rootView).setBackgroundColor(Color.parseColor("#F4F5F6"));
        VideoDanmuEditText videoDanmuEditText = (VideoDanmuEditText) findViewById(C8207R.id.write_message);
        this.f75855a = videoDanmuEditText;
        videoDanmuEditText.setBackgroundResource(C8207R.drawable.bg_live_chat_input);
        this.f75856b = (ImageView) findViewById(C8207R.id.btn_emoji);
        this.f75857c = (ImageView) findViewById(C8207R.id.btn_keyboard);
        this.f75858d = (TextView) findViewById(C8207R.id.btn_send);
        LiveEmojiPanel liveEmojiPanel = (LiveEmojiPanel) findViewById(C8207R.id.emoji_panel);
        this.f75859e = liveEmojiPanel;
        liveEmojiPanel.setVisibility(8);
        this.f75860f = (InputMethodManager) getContext().getSystemService("input_method");
        m81662p();
    }

    public SendDanmuView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f75861g = new Handler();
        m81661o();
    }

    public SendDanmuView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f75861g = new Handler();
        m81661o();
    }
}
