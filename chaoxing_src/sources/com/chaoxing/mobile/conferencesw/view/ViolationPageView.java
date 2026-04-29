package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.bean.ViolationPerson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViolationPageView extends RelativeLayout {

    /* renamed from: a */
    public TextView f38871a;

    /* renamed from: b */
    public TextView f38872b;

    /* renamed from: c */
    public Observer<ViolationPerson> f38873c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.view.ViolationPageView$a */
    public class ViewOnClickListenerC11410a implements View.OnClickListener {
        public ViewOnClickListenerC11410a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ViolationPageView.this.setVisibility(8);
            LessonOnlineManager.m41732W3(ViolationPageView.this.getContext()).m41837Ba();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.ViolationPageView$b */
    public class C11411b implements Observer<ViolationPerson> {
        public C11411b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ViolationPerson violationPerson) {
            C6335d.m22919d().mo22909i("violationPerson", "------onChanged------");
            ViolationPageView.this.m43829c();
        }
    }

    public ViolationPageView(Context context) {
        super(context);
        m43827a();
    }

    public ViolationPageView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m43827a();
    }

    /* renamed from: a */
    public final void m43827a() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.meet_main_violation_warn_view, this);
        this.f38871a = (TextView) findViewById(C8207R.id.tvdes);
        TextView textView = (TextView) findViewById(C8207R.id.tv_violation_know);
        this.f38872b = textView;
        textView.setOnClickListener(new ViewOnClickListenerC11410a());
        m43829c();
        this.f38873c = new C11411b();
        m43828b();
    }

    /* renamed from: b */
    public final void m43828b() {
        if (LessonOnlineManager.m41732W3(getContext()).m41992V4() != null) {
            LessonOnlineManager.m41732W3(getContext()).m41992V4().removeObserver(this.f38873c);
        }
        LessonOnlineManager.m41732W3(getContext()).m41992V4().observe((LifecycleOwner) getContext(), this.f38873c);
    }

    /* renamed from: c */
    public void m43829c() {
        if (LessonOnlineManager.m41732W3(getContext()).m41984U4() == null) {
            setVisibility(8);
            return;
        }
        if (C11350s1.m43545A().m43569G() != null && LessonOnlineManager.m41732W3(getContext()).m41984U4() != null) {
            if (!TextUtils.equals(LessonOnlineManager.m41732W3(getContext()).m41984U4().getViolationPuid(), (C11350s1.m43545A().m43569G().mUid - C11350s1.f38502r) + "")) {
                setVisibility(8);
                return;
            }
        }
        C6335d.m22919d().mo22909i("violationPerson", "------updateView------" + LessonOnlineManager.m41732W3(getContext()).m41984U4().getViolationCountTime());
        setVisibility(0);
        long violationCountTime = LessonOnlineManager.m41732W3(getContext()).m41984U4().getViolationCountTime() / 1000;
        if (violationCountTime > 0) {
            this.f38872b.setText(getContext().getString(C8207R.string.violation_know_text, Long.valueOf(violationCountTime)));
        } else {
            this.f38872b.setText(getContext().getString(C8207R.string.violation_know_text));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m43828b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (LessonOnlineManager.m41732W3(getContext()).m41992V4() != null) {
            LessonOnlineManager.m41732W3(getContext()).m41992V4().removeObserver(this.f38873c);
        }
        super.onDetachedFromWindow();
    }

    public ViolationPageView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m43827a();
    }
}
