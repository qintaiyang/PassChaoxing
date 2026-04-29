package com.chaoxing.aivoiceui.p176ui.chat.input;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.input.AiInputLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VoicePromptView extends RelativeLayout {

    /* renamed from: a */
    public View f16384a;

    /* renamed from: b */
    public TextView f16385b;

    public VoicePromptView(Context context) {
        this(context, null);
    }

    public VoicePromptView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public void m17879b() {
        this.f16384a.setBackgroundResource(C5421R.drawable.cxai_bg_voice_shadow_white);
        this.f16385b.setBackgroundColor(-1);
        setPromptPadding(6);
        m17882e(80.0f, 16.5f);
        setElevation(C5133d.m15540a(getContext(), 2.0f));
    }

    /* renamed from: c */
    public void m17880c() {
        this.f16384a.setBackgroundResource(C5421R.drawable.cxai_bg_voice_shadow_white);
        this.f16385b.setBackgroundColor(-1);
        setPromptPadding(14);
        m17882e(78.0f, 16.5f);
        setElevation(0.0f);
    }

    /* renamed from: d */
    public void m17881d() {
        this.f16384a.setBackgroundResource(C5421R.drawable.cxai_bg_voice_shadow);
        this.f16385b.setBackgroundColor(-657672);
        setPromptPadding(14);
        m17882e(68.0f, 0.0f);
        setElevation(0.0f);
    }

    public void setPromptByTouchState(AiInputLayout.TouchState touchState) {
        if (touchState == AiInputLayout.TouchState.start || touchState == AiInputLayout.TouchState.move) {
            this.f16385b.setTextColor(-7696231);
            this.f16385b.setText(C5421R.string.cxai_release_to_send_move_up_to_cancel);
            setVisibility(0);
        } else if (touchState == AiInputLayout.TouchState.moveOver) {
            this.f16385b.setTextColor(-43700);
            this.f16385b.setText(C5421R.string.cxai_move_up_to_cancel);
            setVisibility(0);
        } else if (touchState == AiInputLayout.TouchState.finish || touchState == AiInputLayout.TouchState.cancel) {
            setVisibility(8);
        }
    }

    public VoicePromptView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17878a();
    }

    private void setPromptPadding(int i9) {
        int iM15540a = (int) C5133d.m15540a(getContext(), i9);
        TextView textView = this.f16385b;
        textView.setPadding(0, iM15540a, 0, textView.getPaddingBottom());
    }

    /* renamed from: a */
    public final void m17878a() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_voice_prompt, this);
        this.f16384a = viewInflate.findViewById(C5421R.id.view_shadow);
        this.f16385b = (TextView) viewInflate.findViewById(C5421R.id.tv_voice_prompt);
        m17881d();
    }

    /* renamed from: e */
    public final void m17882e(float f10, float f11) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = (int) C5133d.m15540a(getContext(), f10);
            setLayoutParams(layoutParams);
        }
        int iM15540a = (int) C5133d.m15540a(getContext(), f11);
        setPadding(iM15540a, 0, iM15540a, 0);
    }
}
