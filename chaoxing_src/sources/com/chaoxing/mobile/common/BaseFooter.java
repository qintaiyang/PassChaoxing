package com.chaoxing.mobile.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BaseFooter extends RelativeLayout {

    /* renamed from: h */
    public static String f36647h = "加载更多";

    /* renamed from: i */
    public static String f36648i = "正在努力加载";

    /* renamed from: j */
    public static String f36649j = "没有更多了";

    /* renamed from: k */
    public static final int f36650k = 0;

    /* renamed from: l */
    public static final int f36651l = 1;

    /* renamed from: m */
    public static final int f36652m = 2;

    /* renamed from: a */
    public Context f36653a;

    /* renamed from: b */
    public View f36654b;

    /* renamed from: c */
    public ProgressBar f36655c;

    /* renamed from: d */
    public TextView f36656d;

    /* renamed from: e */
    public boolean f36657e;

    /* renamed from: f */
    public int f36658f;

    /* renamed from: g */
    public InterfaceC10856d f36659g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.BaseFooter$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC10853a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC10853a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            BaseFooter.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.BaseFooter$b */
    public class ViewOnClickListenerC10854b implements View.OnClickListener {
        public ViewOnClickListenerC10854b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (BaseFooter.this.f36658f == 0) {
                BaseFooter.this.m41395k();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.BaseFooter$c */
    public class ViewOnClickListenerC10855c implements View.OnClickListener {
        public ViewOnClickListenerC10855c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BaseFooter.this.m41395k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.BaseFooter$d */
    public interface InterfaceC10856d {
        /* renamed from: b */
        void mo41397b();
    }

    public BaseFooter(Context context) {
        super(context);
        m41387c(context);
    }

    /* renamed from: g */
    public void m41391g(String hint) {
        this.f36658f = 2;
        m41396l(hint);
    }

    /* renamed from: i */
    public void m41393i(String hint) {
        this.f36658f = 0;
        m41396l(hint);
    }

    /* renamed from: b */
    public final void m41386b() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f36654b.getLayoutParams();
        layoutParams.height = 0;
        this.f36654b.setLayoutParams(layoutParams);
    }

    /* renamed from: c */
    public final void m41387c(Context context) {
        this.f36653a = context;
        m41388d("加载更多", "正在努力加载", getResources().getString(C8207R.string.list_end));
        this.f36654b = LayoutInflater.from(context).inflate(C25727R.layout.common_list_footer, (ViewGroup) null);
        addView(this.f36654b, new RelativeLayout.LayoutParams(-1, -2));
        m41389e(this.f36654b);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC10853a());
        setOnClickListener(new ViewOnClickListenerC10854b());
    }

    /* renamed from: d */
    public final void m41388d(String normal, String loading, String completion) {
        f36647h = normal;
        f36648i = loading;
        f36649j = completion;
    }

    /* renamed from: e */
    public final void m41389e(View view) {
        view.setOnClickListener(new ViewOnClickListenerC10855c());
        this.f36655c = (ProgressBar) view.findViewById(C8207R.id.pb_loading);
        this.f36656d = (TextView) view.findViewById(C8207R.id.tv_hint);
        m41392h();
    }

    /* renamed from: f */
    public void m41390f() {
        m41391g(f36649j);
    }

    public int getStatus() {
        return this.f36658f;
    }

    /* renamed from: h */
    public void m41392h() {
        m41393i(f36647h);
    }

    /* renamed from: j */
    public final void m41394j() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f36654b.getLayoutParams();
        layoutParams.height = -2;
        this.f36654b.setLayoutParams(layoutParams);
    }

    /* renamed from: k */
    public void m41395k() {
        int i11;
        if (!this.f36657e || (i11 = this.f36658f) == 1 || i11 == 2) {
            return;
        }
        this.f36658f = 1;
        m41396l(f36648i);
        InterfaceC10856d interfaceC10856d = this.f36659g;
        if (interfaceC10856d != null) {
            interfaceC10856d.mo41397b();
        }
    }

    /* renamed from: l */
    public final void m41396l(String hint) {
        this.f36656d.setText(hint);
        if (this.f36658f == 1) {
            this.f36655c.setVisibility(0);
        } else {
            this.f36655c.setVisibility(8);
        }
    }

    public void setLoadEnable(boolean loadEnable) {
        this.f36657e = loadEnable;
        if (loadEnable) {
            m41392h();
            m41394j();
        } else {
            m41390f();
            m41386b();
        }
    }

    public void setOnLoadMoreListener(InterfaceC10856d onLoadMoreListener) {
        this.f36659g = onLoadMoreListener;
    }

    public BaseFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        m41387c(context);
    }

    public BaseFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m41387c(context);
    }
}
