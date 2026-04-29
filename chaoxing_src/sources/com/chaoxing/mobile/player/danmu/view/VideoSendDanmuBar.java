package com.chaoxing.mobile.player.danmu.view;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.live.C16605b;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.LiveEmojiPanel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoSendDanmuBar extends RelativeLayout {

    /* renamed from: a */
    public EditText f75876a;

    /* renamed from: b */
    public ImageView f75877b;

    /* renamed from: c */
    public ImageView f75878c;

    /* renamed from: d */
    public TextView f75879d;

    /* renamed from: e */
    public LiveEmojiPanel f75880e;

    /* renamed from: f */
    public InputMethodManager f75881f;

    /* renamed from: g */
    public final Handler f75882g;

    /* renamed from: h */
    public boolean f75883h;

    /* renamed from: i */
    public InterfaceC20650f f75884i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.VideoSendDanmuBar$a */
    public class C20645a implements LiveEmojiPanel.InterfaceC16469e {
        public C20645a() {
        }

        @Override // com.chaoxing.mobile.live.LiveEmojiPanel.InterfaceC16469e
        /* renamed from: a */
        public void mo63732a(C16605b.b info) {
            if (VideoSendDanmuBar.this.f75884i != null) {
                VideoSendDanmuBar.this.f75884i.m81691a(info.m64570b());
            }
            VideoSendDanmuBar.this.m81685o();
        }

        @Override // com.chaoxing.mobile.live.LiveEmojiPanel.InterfaceC16469e
        /* renamed from: b */
        public void mo63733b(SmileUtils.C10002a smileData) {
            try {
                if ("[del]".equals(smileData.f33455a)) {
                    VideoSendDanmuBar.this.f75876a.onKeyDown(67, new KeyEvent(0, 67));
                    return;
                }
                int selectionStart = VideoSendDanmuBar.this.f75876a.getSelectionStart();
                Spannable smiledText = SmileUtils.getSmiledText(VideoSendDanmuBar.this.getContext(), smileData);
                Editable editableText = VideoSendDanmuBar.this.f75876a.getEditableText();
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
    /* renamed from: com.chaoxing.mobile.player.danmu.view.VideoSendDanmuBar$b */
    public class C20646b implements TextView.OnEditorActionListener {
        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (actionId != 4) {
                return true;
            }
            VideoSendDanmuBar.this.m81683m();
            return true;
        }

        public C20646b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.view.VideoSendDanmuBar$c */
    public class ViewOnLongClickListenerC20647c implements View.OnLongClickListener {
        public ViewOnLongClickListenerC20647c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            VideoSendDanmuBar.this.m81682l();
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.view.VideoSendDanmuBar$d */
    public class RunnableC20648d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC20648d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            VideoSendDanmuBar.this.m81688r();
            VideoSendDanmuBar.this.m81679i(Color.parseColor("#f4f4f6"));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.view.VideoSendDanmuBar$e */
    public class ViewOnClickListenerC20649e implements View.OnClickListener {
        public ViewOnClickListenerC20649e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btn_emoji) {
                VideoSendDanmuBar.this.m81681k();
            } else if (id2 == C8207R.id.write_message || id2 == C8207R.id.btn_keyboard) {
                VideoSendDanmuBar.this.m81682l();
            } else if (id2 == C8207R.id.btn_send) {
                VideoSendDanmuBar.this.m81683m();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.VideoSendDanmuBar$f */
    public interface InterfaceC20650f {
        /* renamed from: a */
        void m81691a(String message);
    }

    public VideoSendDanmuBar(Context context) {
        super(context);
        this.f75882g = new Handler();
        m81686p(context);
    }

    /* renamed from: i */
    public final void m81679i(int color) {
        if (this.f75883h) {
            setBackgroundColor(color);
        }
    }

    /* renamed from: m */
    public final void m81683m() {
        Editable text = this.f75876a.getText();
        InterfaceC20650f interfaceC20650f = this.f75884i;
        if (interfaceC20650f != null) {
            interfaceC20650f.m81691a(text.toString());
        }
        m81680j();
    }

    /* renamed from: n */
    public final void m81684n() {
        this.f75881f.hideSoftInputFromWindow(this.f75876a.getWindowToken(), 2);
    }

    /* renamed from: o */
    public final void m81685o() {
        this.f75880e.setVisibility(8);
        this.f75877b.setVisibility(0);
        this.f75878c.setVisibility(8);
    }

    /* renamed from: p */
    public final void m81686p(Context context) {
        View.inflate(context, C8207R.layout.video_send_danmu_bar, this);
        this.f75876a = (EditText) findViewById(C8207R.id.write_message);
        this.f75877b = (ImageView) findViewById(C8207R.id.btn_emoji);
        this.f75878c = (ImageView) findViewById(C8207R.id.btn_keyboard);
        this.f75879d = (TextView) findViewById(C8207R.id.btn_send);
        LiveEmojiPanel liveEmojiPanel = (LiveEmojiPanel) findViewById(C8207R.id.emoji_panel);
        this.f75880e = liveEmojiPanel;
        liveEmojiPanel.setVisibility(8);
        this.f75881f = (InputMethodManager) getContext().getSystemService("input_method");
        m81687q();
    }

    /* renamed from: q */
    public final void m81687q() {
        this.f75876a.setOnClickListener(new ViewOnClickListenerC20649e());
        this.f75877b.setOnClickListener(new ViewOnClickListenerC20649e());
        this.f75878c.setOnClickListener(new ViewOnClickListenerC20649e());
        this.f75879d.setOnClickListener(new ViewOnClickListenerC20649e());
        this.f75880e.setOnEmojiListener(new C20645a());
        this.f75876a.setOnEditorActionListener(new C20646b());
        this.f75876a.setOnLongClickListener(new ViewOnLongClickListenerC20647c());
    }

    /* renamed from: r */
    public final void m81688r() {
        this.f75876a.setFocusable(true);
        this.f75876a.setFocusableInTouchMode(true);
        this.f75876a.requestFocus();
        this.f75881f.showSoftInput(this.f75876a, 1);
    }

    /* renamed from: s */
    public final void m81689s() {
        this.f75880e.setVisibility(0);
        this.f75877b.setVisibility(8);
        this.f75878c.setVisibility(0);
    }

    public void setSendDanmuBarListener(InterfaceC20650f sendDanmuBarListener) {
        this.f75884i = sendDanmuBarListener;
    }

    /* renamed from: t */
    public final void m81690t() {
        if (TextUtils.isEmpty(this.f75876a.getText())) {
            this.f75879d.setVisibility(8);
            this.f75879d.setEnabled(false);
        } else {
            this.f75879d.setVisibility(0);
            this.f75879d.setEnabled(true);
        }
    }

    /* renamed from: j */
    public void m81680j() {
        m81684n();
        m81685o();
        m81679i(getContext().getResources().getColor(R.color.transparent));
    }

    /* renamed from: k */
    public final void m81681k() {
        m81684n();
        m81689s();
        m81679i(Color.parseColor("#f4f4f6"));
    }

    /* renamed from: l */
    public final void m81682l() {
        m81685o();
        this.f75882g.postDelayed(new RunnableC20648d(), 50L);
    }

    public VideoSendDanmuBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f75882g = new Handler();
        m81686p(context);
    }

    public VideoSendDanmuBar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f75882g = new Handler();
        m81686p(context);
    }
}
