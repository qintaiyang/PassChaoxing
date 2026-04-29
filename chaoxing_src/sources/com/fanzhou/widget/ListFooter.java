package com.fanzhou.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ListFooter extends RelativeLayout {

    /* renamed from: i */
    public static String f100340i = "加载更多";

    /* renamed from: j */
    public static String f100341j = "正在努力加载";

    /* renamed from: k */
    public static String f100342k = "没有更多了";

    /* renamed from: l */
    public static final int f100343l = 0;

    /* renamed from: m */
    public static final int f100344m = 1;

    /* renamed from: n */
    public static final int f100345n = 2;

    /* renamed from: a */
    public Context f100346a;

    /* renamed from: b */
    public View f100347b;

    /* renamed from: c */
    public View f100348c;

    /* renamed from: d */
    public ProgressBar f100349d;

    /* renamed from: e */
    public TextView f100350e;

    /* renamed from: f */
    public boolean f100351f;

    /* renamed from: g */
    public int f100352g;

    /* renamed from: h */
    public InterfaceC26135b f100353h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.widget.ListFooter$a */
    public class ViewOnClickListenerC26134a implements View.OnClickListener {
        public ViewOnClickListenerC26134a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ListFooter.this.m107024j();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.ListFooter$b */
    public interface InterfaceC26135b {
        /* renamed from: b */
        void mo26402b();
    }

    public ListFooter(Context context) {
        super(context);
        m107016b(context);
    }

    /* renamed from: f */
    public void m107020f(String hint) {
        this.f100352g = 2;
        m107025k(hint);
    }

    /* renamed from: h */
    public void m107022h(String hint) {
        this.f100352g = 0;
        m107025k(hint);
    }

    /* renamed from: a */
    public void m107015a() {
        this.f100347b.setVisibility(8);
    }

    /* renamed from: b */
    public final void m107016b(Context context) {
        this.f100346a = context;
        m107017c(getResources().getString(C25727R.string.list_load_more), getResources().getString(C25727R.string.list_loading), getResources().getString(C25727R.string.list_end));
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.common_list_footer, (ViewGroup) this, true);
        this.f100347b = viewInflate;
        m107018d(viewInflate);
        setOnClickListener(null);
    }

    /* renamed from: c */
    public final void m107017c(String normal, String loading, String completion) {
        f100340i = normal;
        f100341j = loading;
        f100342k = completion;
    }

    /* renamed from: d */
    public final void m107018d(View view) {
        view.setOnClickListener(new ViewOnClickListenerC26134a());
        this.f100348c = view.findViewById(C25727R.id.content_view);
        this.f100349d = (ProgressBar) view.findViewById(C25727R.id.pb_loading);
        this.f100350e = (TextView) view.findViewById(C25727R.id.tv_hint);
        m107021g();
    }

    /* renamed from: e */
    public void m107019e() {
        m107020f(f100342k);
    }

    /* renamed from: g */
    public void m107021g() {
        m107022h(f100340i);
    }

    public int getStatus() {
        return this.f100352g;
    }

    /* renamed from: i */
    public void m107023i() {
        this.f100347b.setVisibility(0);
    }

    /* renamed from: j */
    public void m107024j() {
        int i11;
        if (!this.f100351f || (i11 = this.f100352g) == 1 || i11 == 2) {
            return;
        }
        this.f100352g = 1;
        m107025k(f100341j);
        InterfaceC26135b interfaceC26135b = this.f100353h;
        if (interfaceC26135b != null) {
            interfaceC26135b.mo26402b();
        }
    }

    /* renamed from: k */
    public final void m107025k(String hint) {
        this.f100350e.setText(hint);
        if (this.f100352g == 1) {
            this.f100349d.setVisibility(0);
        } else {
            this.f100349d.setVisibility(8);
        }
    }

    public void setColor(int color) {
        this.f100347b.setBackground(getResources().getDrawable(C25727R.color.white));
    }

    public void setLoadEnable(boolean loadEnable) {
        this.f100351f = loadEnable;
        if (loadEnable) {
            m107021g();
            m107023i();
        } else {
            m107019e();
            m107015a();
        }
    }

    public void setOnLoadMoreListener(InterfaceC26135b onLoadMoreListener) {
        this.f100353h = onLoadMoreListener;
    }

    public ListFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        m107016b(context);
    }

    public ListFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m107016b(context);
    }
}
