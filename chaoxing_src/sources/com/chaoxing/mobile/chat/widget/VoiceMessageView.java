package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.InterfaceC8612c;
import com.chaoxing.mobile.chat.bean.VoiceToTextCacheBean;
import com.chaoxing.mobile.chat.manager.C8688a4;
import com.chaoxing.mobile.chat.manager.C8815z3;
import com.chaoxing.mobile.chat.util.C10026l0;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMVoiceMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.text.SimpleDateFormat;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoiceMessageView extends LinearLayout implements View.OnClickListener {

    /* renamed from: j */
    public static final String f34408j = "VoiceMessageView";

    /* renamed from: k */
    public static final String f34409k = "voiceToTextShowIfValid";

    /* renamed from: l */
    public static final String f34410l = "NO_VALID";

    /* renamed from: m */
    public static final String f34411m = "LONG_CLICK_FOR_NO_VALID";

    /* renamed from: a */
    public ImageView f34412a;

    /* renamed from: b */
    public ImageView f34413b;

    /* renamed from: c */
    public TextView f34414c;

    /* renamed from: d */
    public TextView f34415d;

    /* renamed from: e */
    public ViewGroup f34416e;

    /* renamed from: f */
    public VoiceToTextView f34417f;

    /* renamed from: g */
    public EMMessage f34418g;

    /* renamed from: h */
    public EMVoiceMessageBody f34419h;

    /* renamed from: i */
    public String f34420i;

    public VoiceMessageView(Context context) {
        super(context);
    }

    /* renamed from: b */
    public final void m38929b(boolean choiceModel) {
        EMMessage eMMessage;
        if (!choiceModel && (eMMessage = this.f34418g) != null && eMMessage.direct() == EMMessage.Direct.RECEIVE && !this.f34418g.isListened()) {
            C6784m.m24779o(this.f34413b, true);
            C6784m.m24779o(this.f34415d, true);
            C6784m.m24776l(this.f34415d, getContext().getText(C8207R.string.convert_to_text));
            this.f34415d.setCompoundDrawables(null, null, null, null);
            return;
        }
        C6784m.m24779o(this.f34413b, false);
        boolean zM34333r = C8815z3.m34333r(getContext(), this.f34418g.getMsgId());
        String str = C8815z3.f29575c;
        boolean z11 = str != null && str.equals(this.f34418g.getMsgId()) && C8815z3.m34335t();
        if (choiceModel || !zM34333r || z11) {
            C6784m.m24779o(this.f34415d, false);
        } else {
            C6784m.m24779o(this.f34415d, true);
            m38930c();
        }
    }

    public VoiceMessageView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: c */
    public final void m38930c() {
        this.f34415d.setText("继续播放");
        Drawable drawable = ContextCompat.getDrawable(getContext(), C8207R.drawable.ic_chat_message_voice_play);
        if (drawable != null) {
            int iM23592a = (int) C6514d.m23592a(getContext(), 6.0f);
            drawable.setBounds(0, 0, iM23592a, iM23592a);
            this.f34415d.setCompoundDrawables(drawable, null, null, null);
            this.f34415d.setCompoundDrawablePadding((int) C6514d.m23592a(getContext(), 4.0f));
        }
    }

    /* renamed from: d */
    public void m38931d(final EMMessage emMessage, boolean choiceModel, final InterfaceC8612c chatRecordCallback) {
        this.f34418g = emMessage;
        EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) emMessage.getBody();
        this.f34419h = eMVoiceMessageBody;
        int length = eMVoiceMessageBody.getLength();
        if (length <= 60) {
            this.f34414c.setText(length + "\"");
        } else if (length < 3600) {
            this.f34414c.setText((length / 60) + "'" + (length % 60) + "\"");
        } else {
            this.f34414c.setText(new SimpleDateFormat("H:mm:ss").format(Integer.valueOf(length * 1000)));
        }
        int i11 = length >= 2 ? length <= 10 ? 70 + ((length - 2) * 9) : length <= 60 ? length + InterfaceC32369r.f125242t0 : 192 : 70;
        C10209f.m38995d().m38999g(emMessage);
        this.f34416e.getLayoutParams().width = (int) C6514d.m23592a(getContext(), i11);
        m38932e();
        m38929b(choiceModel);
        C6784m.m24775k(this.f34415d, new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IllegalStateException, Resources.NotFoundException, IOException, SecurityException, IllegalArgumentException {
                VoiceMessageView.m38928a(this.f34469a, chatRecordCallback, emMessage, view);
            }
        });
    }

    public String getText() {
        return this.f34420i;
    }

    /* renamed from: a */
    public static /* synthetic */ void m38928a(VoiceMessageView voiceMessageView, InterfaceC8612c interfaceC8612c, EMMessage eMMessage, View view) throws IllegalStateException, Resources.NotFoundException, IOException, SecurityException, IllegalArgumentException {
        voiceMessageView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (interfaceC8612c != null) {
            if (voiceMessageView.f34415d.getText().toString().contains("继续播放")) {
                C8815z3.m34340y(voiceMessageView.getContext(), eMMessage, C8688a4.m32908c(voiceMessageView.getContext()).m32911d(eMMessage.getMsgId()));
            } else {
                interfaceC8612c.mo32481Y7(eMMessage);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e */
    public final void m38932e() {
        int showStatus;
        VoiceToTextCacheBean voiceToTextCacheBeanM153793e = C10026l0.m38287g().m153793e(this.f34418g.getMsgId());
        if (voiceToTextCacheBeanM153793e != null) {
            showStatus = voiceToTextCacheBeanM153793e.getShowStatus();
        } else {
            showStatus = 0;
        }
        this.f34420i = null;
        if (showStatus == 0) {
            this.f34417f.setVisibility(8);
            return;
        }
        this.f34417f.setVisibility(0);
        if (showStatus == 1) {
            String stringAttribute = this.f34418g.getStringAttribute("voiceToTextShowIfValid", null);
            if (!C26117w.m106867s(stringAttribute) && "NO_VALID".equals(stringAttribute)) {
                this.f34417f.f34434a.setVisibility(8);
                this.f34417f.f34435b.setVisibility(8);
                this.f34417f.f34436c.setText(C8207R.string.no_valid_text_recognition);
                this.f34417f.f34436c.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), C8207R.drawable.ic_no_valid_text), (Drawable) null, (Drawable) null, (Drawable) null);
                this.f34417f.f34436c.setVisibility(0);
                this.f34420i = "LONG_CLICK_FOR_NO_VALID";
                return;
            }
            this.f34417f.f34434a.setVisibility(8);
            this.f34417f.f34435b.setVisibility(0);
            this.f34417f.f34435b.setText(voiceToTextCacheBeanM153793e.getText());
            this.f34417f.f34436c.setText(C8207R.string.conversation_transfer_complete);
            this.f34417f.f34436c.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), C8207R.drawable.ic_complete), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f34417f.f34436c.setVisibility(0);
            this.f34420i = voiceToTextCacheBeanM153793e.getText();
            return;
        }
        this.f34417f.f34434a.setVisibility(0);
        this.f34417f.f34435b.setVisibility(8);
        this.f34417f.f34436c.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f34412a = (ImageView) findViewById(C8207R.id.iv_voice);
        this.f34414c = (TextView) findViewById(C8207R.id.tv_duration);
        this.f34417f = (VoiceToTextView) findViewById(C8207R.id.viewVoiceToText);
        this.f34416e = (ViewGroup) findViewById(C8207R.id.vg_voice_message);
        this.f34413b = (ImageView) findViewById(C8207R.id.iv_unread);
        this.f34415d = (TextView) findViewById(C8207R.id.tv_to_text);
    }
}
