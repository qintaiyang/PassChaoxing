package com.chaoxing.mobile.course.p225ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseTipsFooter extends RelativeLayout {

    /* renamed from: a */
    public View f41029a;

    /* renamed from: b */
    public View f41030b;

    /* renamed from: c */
    public TextView f41031c;

    /* renamed from: d */
    public InterfaceC11943b f41032d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.view.CourseTipsFooter$a */
    public class ViewOnClickListenerC11942a implements View.OnClickListener {
        public ViewOnClickListenerC11942a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseTipsFooter.this.f41032d != null) {
                CourseTipsFooter.this.f41032d.m45896a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.view.CourseTipsFooter$b */
    public interface InterfaceC11943b {
        /* renamed from: a */
        void m45896a();
    }

    public CourseTipsFooter(Context context) {
        super(context);
        m45893c(context);
    }

    /* renamed from: b */
    public void m45892b() {
        this.f41030b.setVisibility(8);
    }

    /* renamed from: d */
    public final void m45894d(View view) {
        this.f41031c = (TextView) findViewById(C8207R.id.help_tips);
        view.setOnClickListener(new ViewOnClickListenerC11942a());
        this.f41030b = view.findViewById(C8207R.id.content_view);
    }

    /* renamed from: e */
    public void m45895e() {
        this.f41030b.setVisibility(0);
    }

    public void setListener(InterfaceC11943b listener) {
        this.f41032d = listener;
    }

    public CourseTipsFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        m45893c(context);
    }

    /* renamed from: c */
    public final void m45893c(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.course_help_tips_footer, (ViewGroup) this, true);
        this.f41029a = viewInflate;
        m45894d(viewInflate);
        setOnClickListener(null);
    }

    public CourseTipsFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m45893c(context);
    }
}
