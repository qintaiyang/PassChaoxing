package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.reader.C23502R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import gr.C33381a;
import java.util.Iterator;
import p929rq.C39597e;
import p929rq.C39599g;
import p929rq.C39600h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookBottomToolbarLayout extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f89327a;

    /* renamed from: b */
    public ImageView f89328b;

    /* renamed from: c */
    public ImageView f89329c;

    /* renamed from: d */
    public ImageView f89330d;

    /* renamed from: e */
    public ImageView f89331e;

    /* renamed from: f */
    public ImageView f89332f;

    /* renamed from: g */
    public InterfaceC23842c f89333g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookBottomToolbarLayout$a */
    public class AnimationAnimationListenerC23840a implements Animation.AnimationListener {
        public AnimationAnimationListenerC23840a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            BookBottomToolbarLayout.this.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookBottomToolbarLayout$b */
    public class AnimationAnimationListenerC23841b implements Animation.AnimationListener {
        public AnimationAnimationListenerC23841b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            BookBottomToolbarLayout.this.setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BookBottomToolbarLayout$c */
    public interface InterfaceC23842c {
        /* renamed from: a */
        void mo96433a();

        /* renamed from: b */
        void mo96434b();

        /* renamed from: c */
        void mo96435c();

        /* renamed from: d */
        void mo96436d();
    }

    public BookBottomToolbarLayout(Context context) {
        this(context, null);
    }

    public void setReadTip(C39599g bookStorage) {
        C39597e c39597eM160726h = bookStorage.m160726h();
        if (c39597eM160726h == null) {
            return;
        }
        int iM160674g = c39597eM160726h.m160674g();
        if (c39597eM160726h.m160674g() != 6) {
            this.f89327a.setText(C33381a.m135253i(iM160674g) + Constants.COLON_SEPARATOR + String.format(C33381a.m135254j(C23502R.string.lib_reader_page_no_tip), Integer.valueOf(c39597eM160726h.m160673f())));
            return;
        }
        Iterator<C39600h> it = bookStorage.m160734p().iterator();
        while (it.hasNext()) {
            if (it.next().m160747c() == iM160674g) {
                this.f89327a.setText(c39597eM160726h.m160673f() + "/" + bookStorage.m160733o());
                return;
            }
        }
    }

    public BookBottomToolbarLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public final void m96677b() {
        this.f89328b.setOnClickListener(this);
        this.f89329c.setOnClickListener(this);
        this.f89330d.setOnClickListener(this);
        this.f89331e.setOnClickListener(this);
        this.f89332f.setOnClickListener(this);
    }

    /* renamed from: c */
    public final void m96678c() {
        this.f89327a = (TextView) findViewById(C23502R.id.tv_read_tip);
        this.f89328b = (ImageView) findViewById(C23502R.id.iv_menu);
        this.f89329c = (ImageView) findViewById(C23502R.id.iv_note);
        this.f89330d = (ImageView) findViewById(C23502R.id.iv_light);
        this.f89331e = (ImageView) findViewById(C23502R.id.iv_gopage);
        this.f89332f = (ImageView) findViewById(C23502R.id.iv_changeov);
    }

    public void setOnPdgBottombarClickListener(InterfaceC23842c onPdgBottombarClickListener) {
        this.f89333g = onPdgBottombarClickListener;
    }

    public BookBottomToolbarLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: a */
    public void m96676a(boolean withAnim) {
        if (getVisibility() == 0) {
            if (!withAnim) {
                setVisibility(4);
                return;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
            translateAnimation.setDuration(150L);
            translateAnimation.setAnimationListener(new AnimationAnimationListenerC23841b());
            startAnimation(translateAnimation);
        }
    }

    /* renamed from: d */
    public void m96679d(boolean withAnim) {
        if (getVisibility() != 0) {
            if (!withAnim) {
                setVisibility(0);
                return;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
            translateAnimation.setDuration(150L);
            translateAnimation.setAnimationListener(new AnimationAnimationListenerC23840a());
            startAnimation(translateAnimation);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f89333g == null) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 == C23502R.id.iv_menu) {
            this.f89333g.mo96435c();
        } else if (id2 == C23502R.id.iv_note) {
            this.f89333g.mo96433a();
        } else if (id2 == C23502R.id.iv_light) {
            this.f89333g.mo96434b();
        } else if (id2 == C23502R.id.iv_gopage) {
            this.f89333g.mo96436d();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m96678c();
        m96677b();
    }

    public void setReadTip(String tip) {
        this.f89327a.setText(tip);
    }
}
