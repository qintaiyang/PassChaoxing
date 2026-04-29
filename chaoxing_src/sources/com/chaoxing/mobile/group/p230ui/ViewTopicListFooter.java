package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewTopicListFooter extends RelativeLayout {

    /* renamed from: j */
    public static final int f55646j = 0;

    /* renamed from: k */
    public static final int f55647k = 1;

    /* renamed from: a */
    public Context f55648a;

    /* renamed from: b */
    public View f55649b;

    /* renamed from: c */
    public int f55650c;

    /* renamed from: d */
    public RelativeLayout f55651d;

    /* renamed from: e */
    public RelativeLayout f55652e;

    /* renamed from: f */
    public RelativeLayout f55653f;

    /* renamed from: g */
    public InterfaceC15833c f55654g;

    /* renamed from: h */
    public boolean f55655h;

    /* renamed from: i */
    public int f55656i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicListFooter$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC15831a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC15831a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTopicListFooter viewTopicListFooter = ViewTopicListFooter.this;
            viewTopicListFooter.f55650c = viewTopicListFooter.getHeight();
            ViewTopicListFooter.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicListFooter$b */
    public class ViewOnClickListenerC15832b implements View.OnClickListener {
        public ViewOnClickListenerC15832b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewTopicListFooter.this.f55654g != null) {
                if (!ViewTopicListFooter.this.m61057f()) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                ViewTopicListFooter.this.m61060i();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicListFooter$c */
    public interface InterfaceC15833c {
        /* renamed from: i */
        void mo37059i();
    }

    public ViewTopicListFooter(Context context) {
        super(context);
        m61054c(context);
    }

    /* renamed from: g */
    public void m61058g() {
        this.f55656i = 0;
        m61059h(this.f55655h, false);
    }

    /* renamed from: i */
    public void m61060i() {
        this.f55656i = 1;
        this.f55651d.setVisibility(8);
        this.f55653f.setVisibility(8);
        this.f55652e.setVisibility(0);
        this.f55654g.mo37059i();
    }

    /* renamed from: c */
    public final void m61054c(Context context) {
        this.f55648a = context;
        this.f55649b = LayoutInflater.from(context).inflate(C8207R.layout.topic_list_footer, (ViewGroup) null);
        addView(this.f55649b, new RelativeLayout.LayoutParams(-1, -2));
        m61056e(this.f55649b);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC15831a());
        setOnClickListener(null);
    }

    /* renamed from: d */
    public void m61055d(String hint) {
        ((TextView) this.f55653f.findViewById(C8207R.id.tvPublishHint)).setText(hint);
    }

    /* renamed from: e */
    public final void m61056e(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rlLoadMore);
        this.f55651d = relativeLayout;
        relativeLayout.setVisibility(8);
        this.f55651d.setOnClickListener(new ViewOnClickListenerC15832b());
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(C8207R.id.rlLoading);
        this.f55652e = relativeLayout2;
        relativeLayout2.setVisibility(8);
        RelativeLayout relativeLayout3 = (RelativeLayout) view.findViewById(C8207R.id.rlPublishHint);
        this.f55653f = relativeLayout3;
        relativeLayout3.setVisibility(8);
    }

    /* renamed from: f */
    public boolean m61057f() {
        return this.f55655h;
    }

    public int getState() {
        return this.f55656i;
    }

    /* renamed from: h */
    public void m61059h(boolean enable, boolean endFlag) {
        this.f55655h = enable;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f55649b.getLayoutParams();
        layoutParams.height = -2;
        this.f55649b.setLayoutParams(layoutParams);
        if (enable) {
            this.f55653f.setVisibility(8);
            this.f55652e.setVisibility(8);
            this.f55651d.setVisibility(0);
            return;
        }
        this.f55652e.setVisibility(8);
        this.f55651d.setVisibility(8);
        if (endFlag) {
            this.f55653f.setVisibility(0);
            return;
        }
        this.f55653f.setVisibility(8);
        layoutParams.height = 0;
        this.f55649b.setLayoutParams(layoutParams);
    }

    public void setTopicListFooterListener(InterfaceC15833c topicListFooterListener) {
        this.f55654g = topicListFooterListener;
    }

    public ViewTopicListFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        m61054c(context);
    }

    public ViewTopicListFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m61054c(context);
    }
}
