package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.live.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC16747z1 extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f59623a;

    /* renamed from: b */
    public RelativeLayout f59624b;

    /* renamed from: c */
    public InterfaceC16676o3 f59625c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.z1$a */
    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ViewOnClickListenerC16747z1.this.m64928c(isChecked);
        }
    }

    public ViewOnClickListenerC16747z1(Context context) {
        super(context);
    }

    public ViewOnClickListenerC16747z1(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: b */
    public final void m64927b() {
        InterfaceC16676o3 interfaceC16676o3 = this.f59625c;
        if (interfaceC16676o3 != null) {
            interfaceC16676o3.onClose();
        }
    }

    /* renamed from: c */
    public final void m64928c(boolean isChecked) {
        InterfaceC16676o3 interfaceC16676o3 = this.f59625c;
        if (interfaceC16676o3 != null) {
            interfaceC16676o3.mo63941X(isChecked);
        }
    }

    /* renamed from: d */
    public final void m64929d() {
        InterfaceC16676o3 interfaceC16676o3 = this.f59625c;
        if (interfaceC16676o3 != null) {
            interfaceC16676o3.mo63942a();
        }
    }

    /* renamed from: f */
    public void m64931f(int width, int height) {
        ViewGroup.LayoutParams layoutParams = this.f59624b.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        this.f59624b.setLayoutParams(layoutParams);
    }

    /* renamed from: g */
    public void m64932g(InterfaceC16676o3 onLiveMoreListener) {
        this.f59625c = onLiveMoreListener;
    }

    public ViewOnClickListenerC16747z1(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: e */
    public void m64930e(boolean isLandscape, boolean isDanmakuing, WindowStyle style) {
        int i11;
        Context context = getContext();
        if (isLandscape) {
            i11 = C8207R.layout.view_liveplay_more_landscape;
        } else if (style == WindowStyle.NORMAL) {
            i11 = C8207R.layout.view_liveplay_more_protrait_normal;
        } else {
            i11 = C8207R.layout.view_liveplay_more_protrait_large;
        }
        View.inflate(context, i11, this);
        this.f59623a = findViewById(C8207R.id.close_view);
        this.f59624b = (RelativeLayout) findViewById(C8207R.id.content_container);
        ((TextView) findViewById(C8207R.id.report)).setOnClickListener(this);
        if (isLandscape || style == WindowStyle.LARGE) {
            SwitchButton switchButton = (SwitchButton) findViewById(C8207R.id.danmaku_switch);
            switchButton.setChecked(isDanmakuing);
            switchButton.setOnCheckedChangeListener(new a());
        }
        if (!isLandscape && style == WindowStyle.LARGE) {
            ((TextView) findViewById(C8207R.id.close)).setOnClickListener(this);
        }
        if (!isLandscape && style == WindowStyle.NORMAL) {
            ((TextView) findViewById(C8207R.id.cancel)).setOnClickListener(this);
        }
        this.f59623a.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.report) {
            m64929d();
        } else if (id2 == C8207R.id.cancel || id2 == C8207R.id.close_view || id2 == C8207R.id.close) {
            m64927b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
