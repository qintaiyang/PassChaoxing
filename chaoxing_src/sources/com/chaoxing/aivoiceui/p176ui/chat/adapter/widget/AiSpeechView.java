package com.chaoxing.aivoiceui.p176ui.chat.adapter.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import com.chaoxing.aicore.persistent.message.model.MessageReadState;
import com.chaoxing.aivoiceui.C5421R;
import com.hjq.shape.view.ShapeImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSpeechView extends ShapeImageView {

    /* renamed from: c */
    public AnimationDrawable f16348c;

    public AiSpeechView(Context context) {
        this(context, null);
    }

    public AiSpeechView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m17832b() {
        setImageResource(C5421R.drawable.cxai_anim_voice_play);
        AnimationDrawable animationDrawable = (AnimationDrawable) getDrawable();
        this.f16348c = animationDrawable;
        animationDrawable.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    private void m17833c() {
        AnimationDrawable animationDrawable = this.f16348c;
        if (animationDrawable != null) {
            animationDrawable.stop();
            this.f16348c = null;
        }
        setImageResource(C5421R.drawable.cxai_ic_message_speech);
    }

    public void setState(MessageReadState messageReadState) {
        if (messageReadState == MessageReadState.reading) {
            m17832b();
        } else {
            m17831a();
        }
    }

    public AiSpeechView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m17831a() {
        m17833c();
        setImageResource(C5421R.drawable.cxai_ic_message_speech);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.widget.ImageView*/.onAttachedToWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.widget.ImageView*/.onDetachedFromWindow();
        AnimationDrawable animationDrawable = this.f16348c;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }
}
