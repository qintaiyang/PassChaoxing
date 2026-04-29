package com.chaoxing.mobile.robot.p247ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotOperationBar extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public InterfaceC21812d f80374a;

    public RobotOperationBar(Context context) {
        this(context, null);
    }

    public RobotOperationBar(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setOnRobotListener(InterfaceC21812d onRobotListener) {
        this.f80374a = onRobotListener;
    }

    public RobotOperationBar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m86222a();
    }

    /* renamed from: a */
    public final void m86222a() {
        View.inflate(getContext(), C8207R.layout.view_robot_operation_bar, this);
        ImageView imageView = (ImageView) findViewById(C8207R.id.keyboard);
        ImageView imageView2 = (ImageView) findViewById(C8207R.id.speech);
        ImageView imageView3 = (ImageView) findViewById(C8207R.id.camera);
        imageView.setOnClickListener(this);
        imageView2.setOnClickListener(this);
        imageView3.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f80374a == null) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 == C8207R.id.keyboard) {
            this.f80374a.mo86147d();
        } else if (id2 == C8207R.id.speech) {
            this.f80374a.mo86159c();
        } else if (id2 == C8207R.id.camera) {
            this.f80374a.mo86148e();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
