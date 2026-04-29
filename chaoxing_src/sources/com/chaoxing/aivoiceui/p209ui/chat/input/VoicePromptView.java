package com.chaoxing.aivoiceui.p209ui.chat.input;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.input.AiInputLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VoicePromptView extends RelativeLayout {

    /* renamed from: a */
    public View f18111a;

    /* renamed from: b */
    public TextView f18112b;

    public VoicePromptView(Context context) {
        this(context, null);
    }

    public VoicePromptView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public void m21130b() {
        this.f18111a.setBackgroundResource(C5947R.drawable.cxai_bg_voice_shadow_white);
        this.f18112b.setBackgroundColor(-1);
        setPromptPadding(6);
        m21133e(80.0f, 16.5f);
        setElevation(C5659d.m18810a(getContext(), 2.0f));
    }

    /* renamed from: c */
    public void m21131c() {
        this.f18111a.setBackgroundResource(C5947R.drawable.cxai_bg_voice_shadow_white);
        this.f18112b.setBackgroundColor(-1);
        setPromptPadding(14);
        m21133e(78.0f, 16.5f);
        setElevation(0.0f);
    }

    /* renamed from: d */
    public void m21132d() {
        this.f18111a.setBackgroundResource(C5947R.drawable.cxai_bg_voice_shadow);
        this.f18112b.setBackgroundColor(-657672);
        setPromptPadding(14);
        m21133e(68.0f, 0.0f);
        setElevation(0.0f);
    }

    public void setPromptByTouchState(AiInputLayout.TouchState touchState) {
        if (touchState == AiInputLayout.TouchState.start || touchState == AiInputLayout.TouchState.move) {
            this.f18112b.setTextColor(-7696231);
            this.f18112b.setText(C5947R.string.cxai_release_to_send_move_up_to_cancel);
            setVisibility(0);
        } else if (touchState == AiInputLayout.TouchState.moveOver) {
            this.f18112b.setTextColor(-43700);
            this.f18112b.setText(C5947R.string.cxai_move_up_to_cancel);
            setVisibility(0);
        } else if (touchState == AiInputLayout.TouchState.finish || touchState == AiInputLayout.TouchState.cancel) {
            setVisibility(8);
        }
    }

    public VoicePromptView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21129a();
    }

    private void setPromptPadding(int i11) {
        int iM18810a = (int) C5659d.m18810a(getContext(), i11);
        TextView textView = this.f18112b;
        textView.setPadding(0, iM18810a, 0, textView.getPaddingBottom());
    }

    /* renamed from: a */
    public final void m21129a() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_voice_prompt, this);
        this.f18111a = viewInflate.findViewById(C5947R.id.view_shadow);
        this.f18112b = (TextView) viewInflate.findViewById(C5947R.id.tv_voice_prompt);
        m21132d();
    }

    /* renamed from: e */
    public final void m21133e(float f11, float f12) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = (int) C5659d.m18810a(getContext(), f11);
            setLayoutParams(layoutParams);
        }
        int iM18810a = (int) C5659d.m18810a(getContext(), f12);
        setPadding(iM18810a, 0, iM18810a, 0);
    }
}
