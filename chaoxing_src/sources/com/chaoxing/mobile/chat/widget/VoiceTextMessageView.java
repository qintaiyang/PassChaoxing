package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMVoiceMessageBody;
import java.text.SimpleDateFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoiceTextMessageView extends LinearLayout {

    /* renamed from: a */
    public TextView f34427a;

    /* renamed from: b */
    public ImageView f34428b;

    /* renamed from: c */
    public TextView f34429c;

    /* renamed from: d */
    public ViewGroup f34430d;

    /* renamed from: e */
    public EMMessage f34431e;

    /* renamed from: f */
    public EMVoiceMessageBody f34432f;

    /* renamed from: g */
    public String f34433g;

    public VoiceTextMessageView(Context context) {
        super(context);
    }

    public VoiceTextMessageView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: a */
    public void m38935a(EMMessage emMessage, String text) {
        this.f34431e = emMessage;
        EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) emMessage.getBody();
        this.f34432f = eMVoiceMessageBody;
        int length = eMVoiceMessageBody.getLength();
        if (length <= 60) {
            this.f34429c.setText(length + "\"");
        } else if (length < 3600) {
            this.f34429c.setText((length / 60) + "'" + (length % 60) + "\"");
        } else {
            this.f34429c.setText(new SimpleDateFormat("H:mm:ss").format(Integer.valueOf(length * 1000)));
        }
        this.f34433g = text;
        this.f34427a.setText(text);
    }

    public String getText() {
        return this.f34433g;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f34427a = (TextView) findViewById(C8207R.id.tvVoiceToText);
        this.f34428b = (ImageView) findViewById(C8207R.id.iv_voice);
        this.f34429c = (TextView) findViewById(C8207R.id.tv_duration);
        this.f34430d = (ViewGroup) findViewById(C8207R.id.vg_voice_message);
        this.f34427a.setMaxWidth((int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - C6514d.m23592a(getContext(), 138.0f)));
    }
}
