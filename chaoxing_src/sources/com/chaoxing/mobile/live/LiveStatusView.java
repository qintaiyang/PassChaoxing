package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveStatusView extends LinearLayout {

    /* renamed from: a */
    public ProgressBar f59080a;

    /* renamed from: b */
    public TextView f59081b;

    /* renamed from: c */
    public Button f59082c;

    /* renamed from: d */
    public InterfaceC16556b f59083d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStatusView$a */
    public class ViewOnClickListenerC16555a implements View.OnClickListener {
        public ViewOnClickListenerC16555a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (LiveStatusView.this.f59083d != null) {
                LiveStatusView.this.f59083d.onFinish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStatusView$b */
    public interface InterfaceC16556b {
        void onFinish();
    }

    public LiveStatusView(Context context) {
        super(context);
        m64310b();
    }

    /* renamed from: b */
    public final void m64310b() {
        setOrientation(1);
        setGravity(17);
        View.inflate(getContext(), C8207R.layout.view_live_status, this);
        this.f59080a = (ProgressBar) findViewById(C8207R.id.pb_loading);
        this.f59081b = (TextView) findViewById(C8207R.id.tv_status);
        Button button = (Button) findViewById(C8207R.id.btn_status_operate);
        this.f59082c = button;
        button.setOnClickListener(new ViewOnClickListenerC16555a());
    }

    /* renamed from: d */
    public LiveStatusView m64312d(int visibility) {
        this.f59080a.setVisibility(visibility);
        return this;
    }

    /* renamed from: e */
    public LiveStatusView m64313e(int resId) {
        this.f59081b.setText(resId);
        return this;
    }

    /* renamed from: f */
    public LiveStatusView m64314f(CharSequence status) {
        this.f59081b.setText(status);
        return this;
    }

    /* renamed from: g */
    public LiveStatusView m64315g(int visibility) {
        this.f59082c.setVisibility(visibility);
        return this;
    }

    /* renamed from: h */
    public LiveStatusView m64316h(int visibility) {
        this.f59081b.setVisibility(visibility);
        return this;
    }

    public void setOnLiveStatusListener(InterfaceC16556b onLiveStatusListener) {
        this.f59083d = onLiveStatusListener;
    }

    public LiveStatusView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m64310b();
    }

    /* renamed from: c */
    public LiveStatusView m64311c(int resId) {
        setBackgroundColor(getContext().getResources().getColor(resId));
        return this;
    }

    public LiveStatusView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m64310b();
    }
}
