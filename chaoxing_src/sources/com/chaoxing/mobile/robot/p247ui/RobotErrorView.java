package com.chaoxing.mobile.robot.p247ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotErrorView extends RelativeLayout {

    /* renamed from: a */
    public InterfaceC21812d f80370a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.ui.RobotErrorView$a */
    public class ViewOnClickListenerC21803a implements View.OnClickListener {
        public ViewOnClickListenerC21803a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RobotErrorView.this.f80370a != null) {
                RobotErrorView.this.f80370a.mo86166a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public RobotErrorView(Context context) {
        this(context, null);
    }

    public RobotErrorView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setOnRobotListener(InterfaceC21812d onRobotListener) {
        this.f80370a = onRobotListener;
    }

    public RobotErrorView(Context context, AttributeSet attrs, int defStyleAttr) throws Resources.NotFoundException {
        super(context, attrs, defStyleAttr);
        m86216b();
    }

    /* renamed from: b */
    public final void m86216b() throws Resources.NotFoundException {
        View.inflate(getContext(), C8207R.layout.view_robot_error, this).setOnClickListener(new ViewOnClickListenerC21803a());
        TextView textView = (TextView) findViewById(C8207R.id.error);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String string = getResources().getString(C8207R.string.robot_click);
        int length = string.length();
        String string2 = getResources().getString(C8207R.string.robot_screen);
        int length2 = string2.length();
        String string3 = getResources().getString(C8207R.string.robot_reload);
        int length3 = string3.length();
        spannableStringBuilder.append((CharSequence) string).append((CharSequence) string2).append((CharSequence) string3);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(C8207R.color.color_cccccc)), 0, length, 17);
        int i11 = length2 + length;
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(C8207R.color.chaoxing_blue)), length, i11, 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(C8207R.color.color_cccccc)), i11, length3 + i11, 17);
        textView.setText(spannableStringBuilder);
    }
}
