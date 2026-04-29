package com.chaoxing.fanya.aphone.p212ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseMissionFooter extends RelativeLayout {

    /* renamed from: a */
    public View f21858a;

    /* renamed from: b */
    public View f21859b;

    /* renamed from: c */
    public View f21860c;

    /* renamed from: d */
    public View f21861d;

    /* renamed from: e */
    public InterfaceC6936b f21862e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.CourseMissionFooter$a */
    public class ViewOnClickListenerC6935a implements View.OnClickListener {
        public ViewOnClickListenerC6935a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseMissionFooter.this.f21862e != null) {
                CourseMissionFooter.this.f21862e.onClick();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.CourseMissionFooter$b */
    public interface InterfaceC6936b {
        void onClick();
    }

    public CourseMissionFooter(Context context) {
        this(context, null);
    }

    public CourseMissionFooter(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public void m25690b() {
        if (this.f21858a.getVisibility() != 8) {
            this.f21858a.setVisibility(8);
        }
    }

    /* renamed from: c */
    public void m25691c() {
        this.f21859b.setVisibility(8);
    }

    /* renamed from: d */
    public void m25692d() {
        this.f21859b.setVisibility(8);
        this.f21860c.setVisibility(8);
    }

    /* renamed from: e */
    public void m25693e() {
        if (this.f21858a.getVisibility() != 0) {
            this.f21858a.setVisibility(0);
        }
    }

    /* renamed from: f */
    public void m25694f() {
        this.f21858a.setVisibility(0);
        this.f21859b.setVisibility(0);
        this.f21860c.setVisibility(8);
        this.f21861d.setVisibility(0);
    }

    /* renamed from: g */
    public void m25695g() {
        this.f21858a.setVisibility(0);
        this.f21859b.setVisibility(0);
        this.f21860c.setVisibility(8);
        this.f21861d.setVisibility(8);
    }

    /* renamed from: h */
    public void m25696h() {
        this.f21858a.setVisibility(0);
        this.f21859b.setVisibility(8);
        this.f21860c.setVisibility(0);
        this.f21858a.setOnClickListener(new ViewOnClickListenerC6935a());
    }

    public void setFooterClickListener(InterfaceC6936b listener) {
        this.f21862e = listener;
    }

    public CourseMissionFooter(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(getContext(), C8207R.layout.course_mission_footer, this);
        this.f21858a = findViewById(C8207R.id.content_view);
        this.f21859b = findViewById(C8207R.id.view_tip_list_end);
        this.f21860c = findViewById(C8207R.id.tv_un_fold_mission);
        this.f21861d = findViewById(C8207R.id.tv_hint);
    }
}
