package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicListFooter extends RelativeLayout {

    /* renamed from: h */
    public static String f57077h = "加载更多";

    /* renamed from: i */
    public static String f57078i = "正在努力加载";

    /* renamed from: j */
    public static String f57079j = "没有更多了";

    /* renamed from: k */
    public static final int f57080k = 0;

    /* renamed from: l */
    public static final int f57081l = 1;

    /* renamed from: m */
    public static final int f57082m = 2;

    /* renamed from: a */
    public Context f57083a;

    /* renamed from: b */
    public View f57084b;

    /* renamed from: c */
    public ProgressBar f57085c;

    /* renamed from: d */
    public TextView f57086d;

    /* renamed from: e */
    public boolean f57087e;

    /* renamed from: f */
    public int f57088f;

    /* renamed from: g */
    public ListFooter.InterfaceC26135b f57089g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.TopicListFooter$a */
    public class ViewOnClickListenerC15998a implements View.OnClickListener {
        public ViewOnClickListenerC15998a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicListFooter.this.m61893k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.TopicListFooter$b */
    public interface InterfaceC15999b {
        /* renamed from: b */
        void m61895b();
    }

    public TopicListFooter(Context context) {
        super(context);
        m61885c(context);
    }

    /* renamed from: g */
    public void m61889g(String hint) {
        this.f57088f = 2;
        m61894l(hint);
    }

    /* renamed from: i */
    public void m61891i(String hint) {
        this.f57088f = 0;
        m61894l(hint);
    }

    /* renamed from: a */
    public boolean m61883a() {
        return this.f57084b.isShown();
    }

    /* renamed from: b */
    public void m61884b() {
        this.f57084b.setVisibility(8);
    }

    /* renamed from: c */
    public final void m61885c(Context context) {
        this.f57083a = context;
        m61886d("加载更多", "正在努力加载", getResources().getString(C8207R.string.list_end));
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.topic_list_footer_new, (ViewGroup) this, true);
        this.f57084b = viewInflate;
        m61887e(viewInflate);
        setOnClickListener(null);
    }

    /* renamed from: d */
    public final void m61886d(String normal, String loading, String completion) {
        f57077h = normal;
        f57078i = loading;
        f57079j = completion;
    }

    /* renamed from: e */
    public final void m61887e(View view) {
        view.setOnClickListener(new ViewOnClickListenerC15998a());
        this.f57085c = (ProgressBar) view.findViewById(C8207R.id.pb_loading);
        this.f57086d = (TextView) view.findViewById(C8207R.id.tv_hint);
        m61890h();
    }

    /* renamed from: f */
    public void m61888f() {
        m61889g(f57079j);
    }

    public int getStatus() {
        return this.f57088f;
    }

    /* renamed from: h */
    public void m61890h() {
        m61891i(f57077h);
    }

    /* renamed from: j */
    public void m61892j() {
        this.f57084b.setVisibility(0);
    }

    /* renamed from: k */
    public void m61893k() {
        int i11;
        if (!this.f57087e || (i11 = this.f57088f) == 1 || i11 == 2) {
            return;
        }
        this.f57088f = 1;
        m61894l(f57078i);
        ListFooter.InterfaceC26135b interfaceC26135b = this.f57089g;
        if (interfaceC26135b != null) {
            interfaceC26135b.mo26402b();
        }
    }

    /* renamed from: l */
    public final void m61894l(String hint) {
        this.f57086d.setText(hint);
        if (this.f57088f == 1) {
            this.f57085c.setVisibility(0);
        } else {
            this.f57085c.setVisibility(8);
        }
    }

    public void setColor(int color) {
        this.f57084b.setBackground(getResources().getDrawable(C8207R.color.white));
    }

    public void setLoadEnable(boolean loadEnable) {
        this.f57087e = loadEnable;
        if (loadEnable) {
            m61890h();
            m61892j();
        } else {
            m61888f();
            m61884b();
        }
    }

    public void setOnLoadMoreListener(ListFooter.InterfaceC26135b onLoadMoreListener) {
        this.f57089g = onLoadMoreListener;
    }

    public TopicListFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        m61885c(context);
    }

    public TopicListFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m61885c(context);
    }
}
