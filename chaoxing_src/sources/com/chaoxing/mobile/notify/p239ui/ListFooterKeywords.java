package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ListFooterKeywords extends RelativeLayout {

    /* renamed from: f */
    public static String f70238f = "查看更多";

    /* renamed from: g */
    public static String f70239g = "收起";

    /* renamed from: a */
    public View f70240a;

    /* renamed from: b */
    public TextView f70241b;

    /* renamed from: c */
    public ImageView f70242c;

    /* renamed from: d */
    public boolean f70243d;

    /* renamed from: e */
    public InterfaceC19201b f70244e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.ListFooterKeywords$a */
    public class ViewOnClickListenerC19200a implements View.OnClickListener {
        public ViewOnClickListenerC19200a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ListFooterKeywords.this.f70244e != null) {
                ListFooterKeywords.this.f70244e.mo75641a(ListFooterKeywords.this.f70243d);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ListFooterKeywords$b */
    public interface InterfaceC19201b {
        /* renamed from: a */
        void mo75641a(boolean isMore);
    }

    public ListFooterKeywords(Context context) {
        super(context);
        this.f70243d = false;
        m75636d(context);
    }

    /* renamed from: c */
    public void m75635c() {
        this.f70240a.setVisibility(8);
    }

    /* renamed from: d */
    public final void m75636d(Context context) {
        m75637e(context.getString(C8207R.string.notice_see_more), context.getString(C8207R.string.notice_retract));
        m75638f(LayoutInflater.from(context).inflate(C8207R.layout.notice_folfer_footer_view, (ViewGroup) this, true));
    }

    /* renamed from: e */
    public final void m75637e(String more, String retract) {
        f70238f = more;
        f70239g = retract;
    }

    /* renamed from: f */
    public final void m75638f(View view) {
        this.f70240a = view.findViewById(C8207R.id.content_view);
        View viewFindViewById = view.findViewById(C8207R.id.rl_content_view);
        this.f70241b = (TextView) view.findViewById(C8207R.id.tv_hint);
        this.f70242c = (ImageView) view.findViewById(C8207R.id.iv_foot);
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC19200a());
    }

    /* renamed from: g */
    public void m75639g() {
        this.f70240a.setVisibility(0);
    }

    /* renamed from: h */
    public void m75640h(boolean isMore) {
        this.f70243d = isMore;
        if (isMore) {
            this.f70241b.setText(f70238f);
            this.f70242c.setBackgroundResource(C8207R.drawable.icon_notice_down);
        } else {
            this.f70241b.setText(f70239g);
            this.f70242c.setBackgroundResource(C8207R.drawable.icon_notice_up);
        }
    }

    public void setOnFootViewClickListener(InterfaceC19201b onFootViewClickListener) {
        this.f70244e = onFootViewClickListener;
    }

    public ListFooterKeywords(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f70243d = false;
        m75636d(context);
    }

    public ListFooterKeywords(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f70243d = false;
        m75636d(context);
    }
}
