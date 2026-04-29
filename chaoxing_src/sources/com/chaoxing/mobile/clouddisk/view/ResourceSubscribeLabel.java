package com.chaoxing.mobile.clouddisk.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ResourceSubscribeLabel extends LinearLayout {

    /* renamed from: a */
    public View f36514a;

    /* renamed from: b */
    public TextView f36515b;

    /* renamed from: c */
    public TextView f36516c;

    /* renamed from: d */
    public InterfaceC10824b f36517d;

    /* renamed from: e */
    public RoundedImageView f36518e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.view.ResourceSubscribeLabel$a */
    public class ViewOnClickListenerC10823a implements View.OnClickListener {
        public ViewOnClickListenerC10823a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResourceSubscribeLabel.this.f36517d != null) {
                ResourceSubscribeLabel.this.f36517d.m41201a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.view.ResourceSubscribeLabel$b */
    public interface InterfaceC10824b {
        /* renamed from: a */
        void m41201a();
    }

    public ResourceSubscribeLabel(Context context) {
        this(context, null);
    }

    public ResourceSubscribeLabel(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setLogo(int resId) {
        this.f36518e.setImageResource(resId);
    }

    public void setOnClickListener(InterfaceC10824b onClickListener) {
        this.f36517d = onClickListener;
    }

    public void setTvLabel(String label) {
        this.f36515b.setText(label);
    }

    public ResourceSubscribeLabel(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m41200b();
    }

    /* renamed from: b */
    public final void m41200b() {
        this.f36514a = View.inflate(getContext(), C8207R.layout.resource_subscribe_label, this);
        this.f36515b = (TextView) findViewById(C8207R.id.tv_label);
        this.f36516c = (TextView) findViewById(C8207R.id.tv_count);
        this.f36514a.setOnClickListener(new ViewOnClickListenerC10823a());
        this.f36518e = (RoundedImageView) findViewById(C8207R.id.iv_left);
    }
}
