package com.chaoxing.mobile.common;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TitleBarView extends LinearLayout {

    /* renamed from: a */
    public Button f36796a;

    /* renamed from: b */
    public Button f36797b;

    /* renamed from: c */
    public TextView f36798c;

    /* renamed from: d */
    public LinearLayout f36799d;

    /* renamed from: e */
    public Button f36800e;

    /* renamed from: f */
    public Button f36801f;

    /* renamed from: g */
    public TextView f36802g;

    /* renamed from: h */
    public CheckBox f36803h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.TitleBarView$a */
    public class ViewOnClickListenerC10878a implements View.OnClickListener {
        public ViewOnClickListenerC10878a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TitleBarView.this.getContext() instanceof Activity) {
                ((Activity) TitleBarView.this.getContext()).onBackPressed();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public TitleBarView(Context context) {
        super(context);
        m41479b();
    }

    /* renamed from: a */
    public final void m41478a() {
        this.f36796a = (Button) findViewById(C25727R.id.btnLeft);
        this.f36797b = (Button) findViewById(C25727R.id.btnLeft2);
        this.f36798c = (TextView) findViewById(C25727R.id.tvTitle);
        this.f36799d = (LinearLayout) findViewById(C25727R.id.llRight);
        this.f36800e = (Button) findViewById(C25727R.id.btnRight2);
        this.f36801f = (Button) findViewById(C25727R.id.btnRight);
        this.f36802g = (TextView) findViewById(C25727R.id.btnRight3);
        this.f36803h = (CheckBox) findViewById(C25727R.id.btnLeft3);
    }

    public TitleBarView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m41479b();
    }

    /* renamed from: b */
    public final void m41479b() {
        LayoutInflater.from(getContext()).inflate(C25727R.layout.common_title_bar_4, this);
        m41478a();
        this.f36796a.setOnClickListener(new ViewOnClickListenerC10878a());
    }
}
