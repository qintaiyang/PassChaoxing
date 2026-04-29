package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.mobile.C8207R;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.live.y2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC16743y2 extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public ConstraintLayout f59617a;

    /* renamed from: b */
    public RadioGroup f59618b;

    /* renamed from: c */
    public InterfaceC16676o3 f59619c;

    public ViewOnClickListenerC16743y2(Context context) {
        super(context);
    }

    public ViewOnClickListenerC16743y2(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: a */
    public static /* synthetic */ void m64918a(InterfaceC16676o3 interfaceC16676o3, RadioGroup radioGroup, int i11) {
        String str = i11 == C8207R.id.speed1 ? "0.75" : i11 == C8207R.id.speed3 ? "1.25" : i11 == C8207R.id.speed4 ? "1.5" : i11 == C8207R.id.speed5 ? "2" : "1";
        if (interfaceC16676o3 != null) {
            interfaceC16676o3.mo64185W(str);
        }
    }

    /* renamed from: c */
    public final void m64920c() {
        InterfaceC16676o3 interfaceC16676o3 = this.f59619c;
        if (interfaceC16676o3 != null) {
            interfaceC16676o3.onClose();
        }
    }

    /* renamed from: d */
    public final void m64921d(boolean isChecked) {
        InterfaceC16676o3 interfaceC16676o3 = this.f59619c;
        if (interfaceC16676o3 != null) {
            interfaceC16676o3.mo63941X(isChecked);
        }
    }

    /* renamed from: e */
    public final void m64922e() {
        InterfaceC16676o3 interfaceC16676o3 = this.f59619c;
        if (interfaceC16676o3 != null) {
            interfaceC16676o3.mo63942a();
        }
    }

    /* renamed from: f */
    public void m64923f(boolean isLandscape, boolean isDanmakuing, boolean isJob, WindowStyle style, final InterfaceC16676o3 onLiveMoreListener) {
        this.f59619c = onLiveMoreListener;
        View.inflate(getContext(), isLandscape ? C8207R.layout.view_livereplay_more_landscape : style == WindowStyle.NORMAL ? C8207R.layout.view_livereplay_more_protrait_normal : C8207R.layout.view_livereplay_more_protrait_large, this);
        View viewFindViewById = findViewById(C8207R.id.close_view);
        this.f59617a = (ConstraintLayout) findViewById(C8207R.id.content_container);
        TextView textView = (TextView) findViewById(C8207R.id.speed);
        this.f59618b = (RadioGroup) findViewById(C8207R.id.speed_group);
        if (isLandscape || style == WindowStyle.LARGE) {
            SwitchButton switchButton = (SwitchButton) findViewById(C8207R.id.danmaku_switch);
            switchButton.setChecked(isDanmakuing);
            switchButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.chaoxing.mobile.live.w2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    this.f59594a.m64921d(z11);
                }
            });
        }
        if (!isLandscape) {
            ((TextView) findViewById(C8207R.id.close)).setOnClickListener(this);
        }
        textView.setVisibility(0);
        this.f59618b.setVisibility(0);
        TextView textView2 = (TextView) findViewById(C8207R.id.report);
        viewFindViewById.setOnClickListener(this);
        textView2.setOnClickListener(this);
        this.f59618b.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.chaoxing.mobile.live.x2
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                ViewOnClickListenerC16743y2.m64918a(onLiveMoreListener, radioGroup, i11);
            }
        });
        if (onLiveMoreListener != null ? onLiveMoreListener.mo64184V() : true) {
            return;
        }
        for (int i11 = 0; i11 < this.f59618b.getChildCount(); i11++) {
            this.f59618b.getChildAt(i11).setEnabled(false);
        }
    }

    /* renamed from: g */
    public void m64924g(int width, int height) {
        ViewGroup.LayoutParams layoutParams = this.f59617a.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        this.f59617a.setLayoutParams(layoutParams);
    }

    /* renamed from: h */
    public ViewOnClickListenerC16743y2 m64925h(String speed) {
        if ("0.75".equals(speed)) {
            this.f59618b.check(C8207R.id.speed1);
            return this;
        }
        if ("1".equals(speed) || "1.0".equals(speed)) {
            this.f59618b.check(C8207R.id.speed2);
            return this;
        }
        if ("1.25".equals(speed)) {
            this.f59618b.check(C8207R.id.speed3);
            return this;
        }
        if ("1.5".equals(speed)) {
            this.f59618b.check(C8207R.id.speed4);
            return this;
        }
        if (!"2".equals(speed) && !"2.0".equals(speed)) {
            return this;
        }
        this.f59618b.check(C8207R.id.speed5);
        return this;
    }

    public ViewOnClickListenerC16743y2(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.report) {
            m64922e();
        } else if (id2 == C8207R.id.close_view || id2 == C8207R.id.close) {
            m64920c();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
