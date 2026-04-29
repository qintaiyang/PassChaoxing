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
public class ViewTopicReplyListFooter extends RelativeLayout {

    /* renamed from: j */
    public static final int f55682j = 0;

    /* renamed from: k */
    public static final int f55683k = 1;

    /* renamed from: a */
    public Context f55684a;

    /* renamed from: b */
    public View f55685b;

    /* renamed from: c */
    public int f55686c;

    /* renamed from: d */
    public TextView f55687d;

    /* renamed from: e */
    public RelativeLayout f55688e;

    /* renamed from: f */
    public TextView f55689f;

    /* renamed from: g */
    public InterfaceC15840c f55690g;

    /* renamed from: h */
    public boolean f55691h;

    /* renamed from: i */
    public int f55692i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicReplyListFooter$a */
    public class ViewOnClickListenerC15838a implements View.OnClickListener {
        public ViewOnClickListenerC15838a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewTopicReplyListFooter.this.f55690g != null) {
                if (ViewTopicReplyListFooter.this.f55692i != 1 && ViewTopicReplyListFooter.this.m61079f()) {
                    ViewTopicReplyListFooter.this.m61081h();
                } else {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicReplyListFooter$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC15839b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC15839b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTopicReplyListFooter viewTopicReplyListFooter = ViewTopicReplyListFooter.this;
            viewTopicReplyListFooter.f55686c = viewTopicReplyListFooter.getHeight();
            ViewTopicReplyListFooter.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicReplyListFooter$c */
    public interface InterfaceC15840c {
        /* renamed from: i */
        void mo59571i();
    }

    public ViewTopicReplyListFooter(Context context) {
        super(context);
        m61077d(context);
    }

    /* renamed from: g */
    public void m61080g() {
        this.f55692i = 0;
        setLoadMoreEnable(this.f55691h);
    }

    /* renamed from: h */
    public void m61081h() {
        this.f55692i = 1;
        this.f55690g.mo59571i();
        this.f55687d.setVisibility(8);
        this.f55689f.setVisibility(8);
        this.f55688e.setVisibility(0);
    }

    /* renamed from: d */
    public final void m61077d(Context context) {
        this.f55684a = context;
        this.f55685b = LayoutInflater.from(context).inflate(C8207R.layout.topic_reply_list_footer, (ViewGroup) null);
        addView(this.f55685b, new RelativeLayout.LayoutParams(-1, -2));
        m61078e(this.f55685b);
        setOnClickListener(new ViewOnClickListenerC15838a());
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC15839b());
    }

    /* renamed from: e */
    public final void m61078e(View view) {
        TextView textView = (TextView) view.findViewById(C8207R.id.tvLoadMore);
        this.f55687d = textView;
        textView.setVisibility(8);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rlLoading);
        this.f55688e = relativeLayout;
        relativeLayout.setVisibility(8);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tvNoMore);
        this.f55689f = textView2;
        textView2.setVisibility(8);
    }

    /* renamed from: f */
    public boolean m61079f() {
        return this.f55691h;
    }

    public int getState() {
        return this.f55692i;
    }

    /* renamed from: i */
    public void m61082i(String hint) {
        this.f55689f.setText(hint);
    }

    /* renamed from: j */
    public void m61083j(String str) {
        this.f55687d.setText(str);
    }

    public void setLoadMoreEnable(boolean enable) {
        this.f55691h = enable;
        this.f55688e.setVisibility(8);
        this.f55689f.setVisibility(8);
        if (enable) {
            this.f55687d.setVisibility(0);
            return;
        }
        this.f55687d.setVisibility(8);
        this.f55688e.setVisibility(8);
        this.f55689f.setVisibility(0);
    }

    public void setTopicReplyListFooterListener(InterfaceC15840c topicReplyListFooterListener) {
        this.f55690g = topicReplyListFooterListener;
    }

    public ViewTopicReplyListFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        m61077d(context);
    }

    public ViewTopicReplyListFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m61077d(context);
    }
}
