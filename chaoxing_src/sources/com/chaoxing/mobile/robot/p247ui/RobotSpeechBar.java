package com.chaoxing.mobile.robot.p247ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.robot.p247ui.widget.RobotSpeechWaveView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotSpeechBar extends RelativeLayout {

    /* renamed from: a */
    public RobotSpeechWaveView f80375a;

    /* renamed from: b */
    public RobotSpeechWaveView f80376b;

    /* renamed from: c */
    public InterfaceC21812d f80377c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.ui.RobotSpeechBar$a */
    public class ViewOnClickListenerC21804a implements View.OnClickListener {
        public ViewOnClickListenerC21804a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RobotSpeechBar.this.f80377c != null) {
                RobotSpeechBar.this.f80377c.mo86159c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public RobotSpeechBar(Context context) {
        this(context, null);
    }

    public RobotSpeechBar(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public void m86225c(int minValue, int maxValue) {
        this.f80375a.m86289c(minValue, maxValue);
    }

    /* renamed from: d */
    public void m86226d(int minValue, int maxValue) {
        this.f80376b.m86289c(minValue, maxValue);
    }

    public void setLeftVolume(int value) {
        this.f80375a.setValue(value);
    }

    public void setOnRobotListener(InterfaceC21812d onRobotVoiceListener) {
        this.f80377c = onRobotVoiceListener;
    }

    public void setRightVolume(int value) {
        this.f80376b.setValue(value);
    }

    public RobotSpeechBar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m86224b();
    }

    /* renamed from: b */
    public final void m86224b() {
        View.inflate(getContext(), C8207R.layout.view_robot_speech, this);
        findViewById(C8207R.id.speech).setOnClickListener(new ViewOnClickListenerC21804a());
        this.f80375a = (RobotSpeechWaveView) findViewById(C8207R.id.left_view);
        this.f80376b = (RobotSpeechWaveView) findViewById(C8207R.id.right_view);
    }
}
