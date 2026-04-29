package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.notify.bean.ExternalReadListInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ContentExternalView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public Context f72101a;

    /* renamed from: b */
    public CircleImageView f72102b;

    /* renamed from: c */
    public TextView f72103c;

    /* renamed from: d */
    public ExternalReadListInfo f72104d;

    public ContentExternalView(Context context) {
        this(context, null);
        this.f72101a = context;
    }

    public void setExternalText(ExternalReadListInfo pExternalReadListInfo) {
        this.f72104d = pExternalReadListInfo;
        m77500b();
        C26119y.m106942q(this.f72101a, pExternalReadListInfo.getIcon(), this.f72102b, C25727R.drawable.icon_user_head_portrait);
        this.f72103c.setText(pExternalReadListInfo.getName());
    }

    public ContentExternalView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f72101a = context;
        m77499a();
    }

    /* renamed from: a */
    public final void m77499a() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_externallistview, this);
        this.f72102b = (CircleImageView) findViewById(C8207R.id.iv_icon);
        this.f72103c = (TextView) findViewById(C8207R.id.tv_name);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b */
    public void m77500b() {
    }
}
