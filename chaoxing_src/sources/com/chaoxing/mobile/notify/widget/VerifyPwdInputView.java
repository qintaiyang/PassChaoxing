package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VerifyPwdInputView extends LinearLayout {

    /* renamed from: d */
    public static final int f72242d = 6;

    /* renamed from: e */
    public static final int f72243e = 1;

    /* renamed from: a */
    public StringBuilder f72244a;

    /* renamed from: b */
    public TextView[] f72245b;

    /* renamed from: c */
    public Handler f72246c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.VerifyPwdInputView$a */
    public class HandlerC19682a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC19682a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1 && VerifyPwdInputView.this.f72244a.length() > msg.arg1) {
                VerifyPwdInputView.this.f72245b[msg.arg1].setText("●");
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public VerifyPwdInputView(Context context) {
        super(context);
        this.f72244a = new StringBuilder();
        this.f72245b = new TextView[6];
        this.f72246c = new HandlerC19682a();
        m77585f();
    }

    /* renamed from: c */
    public void m77582c(String text) {
        int length = this.f72244a.length();
        if (length == 6) {
            return;
        }
        this.f72244a.append(text);
        this.f72245b[length].setText(text);
        Message message = new Message();
        message.what = 1;
        message.arg1 = length;
        this.f72246c.sendMessageDelayed(message, 500L);
    }

    /* renamed from: d */
    public void m77583d() {
        this.f72244a = new StringBuilder();
        this.f72246c.removeMessages(1);
        for (TextView textView : this.f72245b) {
            textView.setText("");
        }
    }

    /* renamed from: e */
    public void m77584e() {
        int length = this.f72244a.length();
        if (length == 0) {
            return;
        }
        this.f72245b[length - 1].setText("");
        this.f72244a.deleteCharAt(r0.length() - 1);
    }

    /* renamed from: f */
    public final void m77585f() {
        setBackgroundResource(C8207R.drawable.border_verify_pwd_input_view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, (int) C6514d.m23592a(getContext(), 47.0f));
        layoutParams.weight = 1.0f;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(1, (int) C6514d.m23592a(getContext(), 47.0f));
        for (int i11 = 0; i11 < 6; i11++) {
            TextView textView = new TextView(getContext());
            textView.setGravity(17);
            textView.setTextSize(16.0f);
            textView.setTextColor(-13421773);
            addView(textView, layoutParams);
            this.f72245b[i11] = textView;
            if (i11 < 5) {
                View view = new View(getContext());
                view.setBackgroundColor(-5000269);
                addView(view, layoutParams2);
            }
        }
    }

    public String getInputText() {
        return this.f72244a.toString();
    }

    public VerifyPwdInputView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f72244a = new StringBuilder();
        this.f72245b = new TextView[6];
        this.f72246c = new HandlerC19682a();
        m77585f();
    }
}
