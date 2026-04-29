package com.chaoxing.reader.pdz.booknote.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.reader.C23502R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NotePanelView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f89219a;

    /* renamed from: b */
    public ImageView f89220b;

    /* renamed from: c */
    public ImageView f89221c;

    /* renamed from: d */
    public ImageView f89222d;

    /* renamed from: e */
    public ImageView f89223e;

    /* renamed from: f */
    public ImageView f89224f;

    /* renamed from: g */
    public ImageView f89225g;

    /* renamed from: h */
    public InterfaceC23817c f89226h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NotePanelView$a */
    public class AnimationAnimationListenerC23815a implements Animation.AnimationListener {
        public AnimationAnimationListenerC23815a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            NotePanelView.this.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NotePanelView$b */
    public class AnimationAnimationListenerC23816b implements Animation.AnimationListener {
        public AnimationAnimationListenerC23816b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            NotePanelView.this.setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NotePanelView$c */
    public interface InterfaceC23817c {
        /* renamed from: a */
        void mo96428a(int tag);
    }

    public NotePanelView(Context context) {
        this(context, null);
    }

    public NotePanelView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m96518a(int tag) {
        this.f89219a.setSelected(tag == -1);
        this.f89220b.setSelected(tag == 2);
        this.f89221c.setSelected(tag == 3);
        this.f89222d.setSelected(tag == 5);
        this.f89223e.setSelected(tag == 1);
        this.f89224f.setSelected(tag == 4);
    }

    /* renamed from: c */
    public final void m96520c() {
        this.f89219a.setOnClickListener(this);
        this.f89220b.setOnClickListener(this);
        this.f89221c.setOnClickListener(this);
        this.f89222d.setOnClickListener(this);
        this.f89223e.setOnClickListener(this);
        this.f89224f.setOnClickListener(this);
        this.f89225g.setOnClickListener(this);
    }

    /* renamed from: d */
    public final void m96521d() {
        this.f89219a = (ImageView) findViewById(C23502R.id.iv_note_close);
        this.f89220b = (ImageView) findViewById(C23502R.id.iv_note_tag);
        this.f89221c = (ImageView) findViewById(C23502R.id.iv_note_line);
        this.f89222d = (ImageView) findViewById(C23502R.id.iv_note_free_line);
        this.f89223e = (ImageView) findViewById(C23502R.id.iv_note_highlt);
        this.f89224f = (ImageView) findViewById(C23502R.id.iv_note_rect);
        this.f89225g = (ImageView) findViewById(C23502R.id.iv_note_revoke);
        this.f89219a.setTag(-1);
        this.f89220b.setTag(2);
        this.f89221c.setTag(3);
        this.f89222d.setTag(5);
        this.f89223e.setTag(1);
        this.f89224f.setTag(4);
        this.f89225g.setTag(-2);
    }

    public void setOnNotePanelClickListener(InterfaceC23817c onNotePanelClickListener) {
        this.f89226h = onNotePanelClickListener;
    }

    public void setRevokeState(boolean hasNote) {
        this.f89225g.setEnabled(hasNote);
    }

    public NotePanelView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: b */
    public void m96519b() {
        if (getVisibility() == 0) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
            translateAnimation.setDuration(150L);
            translateAnimation.setAnimationListener(new AnimationAnimationListenerC23816b());
            startAnimation(translateAnimation);
        }
    }

    /* renamed from: e */
    public void m96522e() {
        if (getVisibility() != 0) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
            translateAnimation.setDuration(150L);
            translateAnimation.setAnimationListener(new AnimationAnimationListenerC23815a());
            startAnimation(translateAnimation);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int iIntValue = ((Integer) v11.getTag()).intValue();
        if (iIntValue != -2) {
            m96518a(iIntValue);
        }
        InterfaceC23817c interfaceC23817c = this.f89226h;
        if (interfaceC23817c != null) {
            interfaceC23817c.mo96428a(iIntValue);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m96521d();
        m96520c();
    }

    public void setSelect(int tag) {
        m96518a(tag);
    }
}
