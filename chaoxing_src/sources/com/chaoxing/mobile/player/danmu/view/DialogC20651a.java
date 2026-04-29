package com.chaoxing.mobile.player.danmu.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
/* renamed from: com.chaoxing.mobile.player.danmu.view.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC20651a extends Dialog {

    /* renamed from: a */
    public VideoDanmuEditText f75889a;

    /* renamed from: b */
    public ImageView f75890b;

    /* renamed from: c */
    public ImageView f75891c;

    /* renamed from: d */
    public TextView f75892d;

    /* renamed from: e */
    public LiveEmojiPanel f75893e;

    /* renamed from: f */
    public InputMethodManager f75894f;

    /* renamed from: g */
    public final Handler f75895g;

    /* renamed from: h */
    public j f75896h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.a$a */
    public class a implements LiveEmojiPanel.InterfaceC16469e {
        public a() {
        }

        @Override // com.chaoxing.mobile.live.LiveEmojiPanel.InterfaceC16469e
        /* renamed from: a */
        public void mo63732a(C16605b.b info) {
            if (DialogC20651a.this.f75896h != null) {
                DialogC20651a.this.f75896h.mo81355a(info.m64570b(), true);
            }
            DialogC20651a.this.dismiss();
        }

        @Override // com.chaoxing.mobile.live.LiveEmojiPanel.InterfaceC16469e
        /* renamed from: b */
        public void mo63733b(SmileUtils.C10002a smileData) {
            try {
                if ("[del]".equals(smileData.f33455a)) {
                    DialogC20651a.this.f75889a.onKeyDown(67, new KeyEvent(0, 67));
                    return;
                }
                int selectionStart = DialogC20651a.this.f75889a.getSelectionStart();
                Spannable smiledText = SmileUtils.getSmiledText(DialogC20651a.this.getContext(), smileData);
                Editable editableText = DialogC20651a.this.f75889a.getEditableText();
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
    /* renamed from: com.chaoxing.mobile.player.danmu.view.a$b */
    public class b implements TextView.OnEditorActionListener {
        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (actionId != 4) {
                return true;
            }
            DialogC20651a.this.m81703l();
            return true;
        }

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.view.a$c */
    public class c implements View.OnLongClickListener {
        public c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            DialogC20651a.this.m81702k();
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.a$d */
    public class d implements TextWatcher {
        public d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            DialogC20651a.this.m81711t();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.a$e */
    public class e implements VideoDanmuEditText.InterfaceC20641a {
        public e() {
        }

        @Override // com.chaoxing.mobile.player.danmu.view.VideoDanmuEditText.InterfaceC20641a
        /* renamed from: a */
        public void mo81665a() {
            DialogC20651a.this.m81700i();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.a$f */
    public class f implements DialogInterface.OnKeyListener {
        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
            if (keyCode != 4) {
                return false;
            }
            DialogC20651a.this.dismiss();
            if (DialogC20651a.this.f75896h == null) {
                return true;
            }
            DialogC20651a.this.f75896h.mo81356b();
            return true;
        }

        public f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.view.a$g */
    public class g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            DialogC20651a.this.m81709r(true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.view.a$h */
    public class h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            DialogC20651a.this.f75894f.showSoftInput(DialogC20651a.this.f75889a, 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.view.a$i */
    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btn_emoji) {
                DialogC20651a.this.m81701j();
            } else if (id2 == C8207R.id.write_message || id2 == C8207R.id.btn_keyboard) {
                DialogC20651a.this.m81702k();
            } else if (id2 == C8207R.id.btn_send) {
                DialogC20651a.this.m81703l();
                DialogC20651a.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.a$j */
    public interface j {
        /* renamed from: a */
        void mo81355a(String message, boolean isBigSmile);

        /* renamed from: b */
        void mo81356b();
    }

    public DialogC20651a(@NonNull Context context) {
        super(context);
        this.f75895g = new Handler();
    }

    /* renamed from: k */
    public final void m81702k() {
        m81709r(false);
        m81704m();
        m81710s();
    }

    /* renamed from: o */
    public final void m81706o() {
        setCancelable(true);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.flags = 32;
            attributes.width = -1;
            attributes.height = -2;
            attributes.softInputMode = 16;
            window.setAttributes(attributes);
        }
        this.f75889a = (VideoDanmuEditText) findViewById(C8207R.id.write_message);
        this.f75890b = (ImageView) findViewById(C8207R.id.btn_emoji);
        this.f75891c = (ImageView) findViewById(C8207R.id.btn_keyboard);
        this.f75892d = (TextView) findViewById(C8207R.id.btn_send);
        LiveEmojiPanel liveEmojiPanel = (LiveEmojiPanel) findViewById(C8207R.id.emoji_panel);
        this.f75893e = liveEmojiPanel;
        liveEmojiPanel.setVisibility(8);
        this.f75894f = (InputMethodManager) getContext().getSystemService("input_method");
        m81707p();
    }

    /* renamed from: l */
    public final void m81703l() {
        Editable text = this.f75889a.getText();
        j jVar = this.f75896h;
        if (jVar != null) {
            jVar.mo81355a(text.toString(), false);
        }
        m81700i();
        this.f75889a.setText("");
    }

    /* renamed from: m */
    public final void m81704m() {
        this.f75889a.setFocusable(true);
        this.f75889a.setFocusableInTouchMode(true);
        this.f75889a.requestFocus();
    }

    /* renamed from: n */
    public final void m81705n() {
        this.f75894f.hideSoftInputFromWindow(this.f75889a.getWindowToken(), 2);
    }

    /* renamed from: p */
    public final void m81707p() {
        this.f75889a.setOnClickListener(new i());
        this.f75890b.setOnClickListener(new i());
        this.f75891c.setOnClickListener(new i());
        this.f75892d.setOnClickListener(new i());
        this.f75893e.setOnEmojiListener(new a());
        this.f75889a.setOnEditorActionListener(new b());
        this.f75889a.setOnLongClickListener(new c());
        this.f75889a.addTextChangedListener(new d());
        this.f75889a.m81666b(new e());
        setOnKeyListener(new f());
    }

    /* renamed from: q */
    public void m81708q(j sendDanmuBarListener) {
        this.f75896h = sendDanmuBarListener;
    }

    /* renamed from: r */
    public final void m81709r(boolean isShow) {
        if (isShow) {
            this.f75893e.setVisibility(0);
            this.f75890b.setVisibility(8);
            this.f75891c.setVisibility(0);
        } else {
            this.f75893e.setVisibility(8);
            this.f75890b.setVisibility(0);
            this.f75891c.setVisibility(8);
        }
    }

    /* renamed from: s */
    public final void m81710s() {
        this.f75895g.postDelayed(new h(), 150L);
    }

    /* renamed from: t */
    public final void m81711t() {
        if (TextUtils.isEmpty(this.f75889a.getText())) {
            this.f75892d.setEnabled(false);
        } else {
            this.f75892d.setEnabled(true);
        }
    }

    public DialogC20651a(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        this.f75895g = new Handler();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        m81700i();
        super.dismiss();
    }

    /* renamed from: i */
    public void m81700i() {
        m81705n();
        m81709r(false);
    }

    /* renamed from: j */
    public final void m81701j() {
        m81705n();
        this.f75895g.postDelayed(new g(), 12L);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.video_send_danmu_bar);
        m81706o();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        m81704m();
        m81710s();
    }

    public DialogC20651a(@NonNull Context context, boolean cancelable, @Nullable DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f75895g = new Handler();
    }
}
