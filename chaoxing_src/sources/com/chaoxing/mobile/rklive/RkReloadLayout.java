package com.chaoxing.mobile.rklive;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkReloadLayout extends RelativeLayout {

    /* renamed from: a */
    public TextView f80057a;

    /* renamed from: b */
    public InterfaceC21679a f80058b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkReloadLayout$a */
    public interface InterfaceC21679a {
        /* renamed from: a */
        void mo85905a();
    }

    public RkReloadLayout(Context context) {
        super(context);
        m85902b();
    }

    /* renamed from: c */
    public RkReloadLayout m85903c(CharSequence errorInfo) {
        this.f80057a.setText(errorInfo);
        return this;
    }

    /* renamed from: d */
    public RkReloadLayout m85904d(int resId) {
        this.f80057a.setTextColor(getResources().getColor(resId));
        return this;
    }

    public CharSequence getErrorInfo() {
        return this.f80057a.getText();
    }

    public void setOnReloadListener(InterfaceC21679a onReloadListener) {
        this.f80058b = onReloadListener;
    }

    public RkReloadLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        m85902b();
    }

    /* renamed from: a */
    public static /* synthetic */ void m85901a(RkReloadLayout rkReloadLayout, View view) {
        rkReloadLayout.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC21679a interfaceC21679a = rkReloadLayout.f80058b;
        if (interfaceC21679a != null) {
            interfaceC21679a.mo85905a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b */
    public final void m85902b() {
        View.inflate(getContext(), C8207R.layout.view_rk_reload, this);
        TextView textView = (TextView) findViewById(C8207R.id.reload);
        this.f80057a = (TextView) findViewById(C8207R.id.error_info);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.rklive.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RkReloadLayout.m85901a(this.f80237a, view);
            }
        });
    }

    public RkReloadLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m85902b();
    }
}
