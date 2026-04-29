package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewMyTopicListFooter extends RelativeLayout {

    /* renamed from: j */
    public static final int f55506j = 0;

    /* renamed from: k */
    public static final int f55507k = 1;

    /* renamed from: a */
    public Context f55508a;

    /* renamed from: b */
    public View f55509b;

    /* renamed from: c */
    public int f55510c;

    /* renamed from: d */
    public RelativeLayout f55511d;

    /* renamed from: e */
    public RelativeLayout f55512e;

    /* renamed from: f */
    public RelativeLayout f55513f;

    /* renamed from: g */
    public InterfaceC15788c f55514g;

    /* renamed from: h */
    public boolean f55515h;

    /* renamed from: i */
    public int f55516i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewMyTopicListFooter$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC15786a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC15786a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewMyTopicListFooter viewMyTopicListFooter = ViewMyTopicListFooter.this;
            viewMyTopicListFooter.f55510c = viewMyTopicListFooter.getHeight();
            ViewMyTopicListFooter.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewMyTopicListFooter$b */
    public class ViewOnClickListenerC15787b implements View.OnClickListener {
        public ViewOnClickListenerC15787b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewMyTopicListFooter.this.f55514g != null) {
                if (!ViewMyTopicListFooter.this.m60985e()) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                ViewMyTopicListFooter.this.m60988h();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewMyTopicListFooter$c */
    public interface InterfaceC15788c {
        /* renamed from: i */
        void mo58817i();
    }

    public ViewMyTopicListFooter(Context context) {
        super(context);
        m60983c(context);
    }

    /* renamed from: f */
    public void m60986f() {
        this.f55516i = 0;
        m60987g(this.f55515h, false);
    }

    /* renamed from: h */
    public void m60988h() {
        this.f55516i = 1;
        this.f55511d.setVisibility(8);
        this.f55513f.setVisibility(8);
        this.f55512e.setVisibility(0);
        this.f55514g.mo58817i();
    }

    /* renamed from: c */
    public final void m60983c(Context context) {
        this.f55508a = context;
        this.f55509b = LayoutInflater.from(context).inflate(C8207R.layout.my_topic_list_footer, (ViewGroup) null);
        addView(this.f55509b, new RelativeLayout.LayoutParams(-1, -2));
        m60984d(this.f55509b);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC15786a());
        setOnClickListener(null);
    }

    /* renamed from: d */
    public final void m60984d(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rlLoadMore);
        this.f55511d = relativeLayout;
        relativeLayout.setVisibility(8);
        this.f55511d.setOnClickListener(new ViewOnClickListenerC15787b());
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(C8207R.id.rlLoading);
        this.f55512e = relativeLayout2;
        relativeLayout2.setVisibility(8);
        RelativeLayout relativeLayout3 = (RelativeLayout) view.findViewById(C8207R.id.rlPublishHint);
        this.f55513f = relativeLayout3;
        relativeLayout3.setVisibility(8);
    }

    /* renamed from: e */
    public boolean m60985e() {
        return this.f55515h;
    }

    /* renamed from: g */
    public void m60987g(boolean enable, boolean showHint) {
        this.f55515h = enable;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f55509b.getLayoutParams();
        layoutParams.height = -2;
        this.f55509b.setLayoutParams(layoutParams);
        if (enable) {
            this.f55513f.setVisibility(8);
            this.f55512e.setVisibility(8);
            this.f55511d.setVisibility(0);
            return;
        }
        this.f55512e.setVisibility(8);
        this.f55511d.setVisibility(8);
        if (showHint) {
            this.f55513f.setVisibility(0);
            return;
        }
        this.f55513f.setVisibility(8);
        layoutParams.height = 0;
        this.f55509b.setLayoutParams(layoutParams);
    }

    public int getState() {
        return this.f55516i;
    }

    public void setTopicListFooterListener(InterfaceC15788c topicListFooterListener) {
        this.f55514g = topicListFooterListener;
    }

    public ViewMyTopicListFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        m60983c(context);
    }

    public ViewMyTopicListFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m60983c(context);
    }
}
