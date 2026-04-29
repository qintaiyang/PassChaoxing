package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicHeadMeunBar extends LinearLayout {

    /* renamed from: a */
    public View f57054a;

    /* renamed from: b */
    public View f57055b;

    /* renamed from: c */
    public View f57056c;

    /* renamed from: d */
    public TextView f57057d;

    /* renamed from: e */
    public InterfaceC15996c f57058e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.TopicHeadMeunBar$a */
    public class ViewOnClickListenerC15994a implements View.OnClickListener {
        public ViewOnClickListenerC15994a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicHeadMeunBar.this.f57058e != null) {
                TopicHeadMeunBar.this.f57058e.mo53919b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.TopicHeadMeunBar$b */
    public class ViewOnClickListenerC15995b implements View.OnClickListener {
        public ViewOnClickListenerC15995b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicHeadMeunBar.this.f57058e != null) {
                TopicHeadMeunBar.this.f57058e.mo53918a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.TopicHeadMeunBar$c */
    public interface InterfaceC15996c {
        /* renamed from: a */
        void mo53918a();

        /* renamed from: b */
        void mo53919b();
    }

    public TopicHeadMeunBar(Context context) {
        this(context, null);
    }

    public TopicHeadMeunBar(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public void m61873b() {
        this.f57054a.setVisibility(8);
    }

    /* renamed from: c */
    public void m61874c() {
        this.f57056c.setVisibility(8);
    }

    /* renamed from: d */
    public void m61875d() {
        this.f57055b.setVisibility(8);
    }

    /* renamed from: f */
    public void m61877f(int topMargin, int bottomMargin) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) C6514d.m23592a(this.f57054a.getContext(), topMargin);
        layoutParams.bottomMargin = (int) C6514d.m23592a(this.f57054a.getContext(), bottomMargin);
        layoutParams.leftMargin = (int) C6514d.m23592a(this.f57054a.getContext(), 16.0f);
        layoutParams.rightMargin = (int) C6514d.m23592a(this.f57054a.getContext(), 16.0f);
        this.f57054a.setLayoutParams(layoutParams);
    }

    /* renamed from: g */
    public void m61878g() {
        this.f57054a.setVisibility(0);
    }

    /* renamed from: h */
    public void m61879h() {
        this.f57056c.setVisibility(0);
    }

    /* renamed from: i */
    public void m61880i() {
        this.f57055b.setVisibility(0);
    }

    public void setContentViewBackground(int resInt) {
        this.f57054a.setBackgroundResource(resInt);
    }

    public void setOnOperateCallbacks(InterfaceC15996c onOperateCallbacks) {
        this.f57058e = onOperateCallbacks;
    }

    public TopicHeadMeunBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m61876e();
    }

    /* renamed from: e */
    public final void m61876e() {
        this.f57054a = View.inflate(getContext(), C8207R.layout.item_topic_top_headview, this);
        setBackgroundColor(-1);
        this.f57057d = (TextView) findViewById(C8207R.id.tv_name);
        this.f57055b = findViewById(C8207R.id.content_view_yp);
        this.f57056c = findViewById(C8207R.id.content_view_ql);
        this.f57055b.setOnClickListener(new ViewOnClickListenerC15994a());
        this.f57056c.setOnClickListener(new ViewOnClickListenerC15995b());
    }

    public void setParentViewBackground(int color) {
        setBackgroundColor(color);
    }
}
