package com.chaoxing.aivoiceui.p209ui.chat.adapter.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import com.chaoxing.aicore.persistent.message.model.MessageReadState;
import com.chaoxing.aivoiceui.C5947R;
import com.hjq.shape.view.ShapeImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSpeechView extends ShapeImageView {

    /* renamed from: c */
    public AnimationDrawable f18075c;

    public AiSpeechView(Context context) {
        this(context, null);
    }

    public AiSpeechView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    private void m21083b() {
        setImageResource(C5947R.drawable.cxai_anim_voice_play);
        AnimationDrawable animationDrawable = (AnimationDrawable) getDrawable();
        this.f18075c = animationDrawable;
        animationDrawable.start();
    }

    /* renamed from: c */
    private void m21084c() {
        AnimationDrawable animationDrawable = this.f18075c;
        if (animationDrawable != null) {
            animationDrawable.stop();
            this.f18075c = null;
        }
        setImageResource(C5947R.drawable.cxai_ic_message_speech);
    }

    public void setState(MessageReadState messageReadState) {
        if (messageReadState == MessageReadState.reading) {
            m21083b();
        } else {
            m21082a();
        }
    }

    public AiSpeechView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    /* renamed from: a */
    private void m21082a() {
        m21084c();
        setImageResource(C5947R.drawable.cxai_ic_message_speech);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimationDrawable animationDrawable = this.f18075c;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }
}
