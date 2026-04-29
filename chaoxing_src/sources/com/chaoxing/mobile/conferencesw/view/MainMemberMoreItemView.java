package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.LessonMemberSwActivity;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MainMemberMoreItemView extends RelativeLayout {

    /* renamed from: a */
    public ViewGroup f38631a;

    /* renamed from: b */
    public TextView f38632b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MainMemberMoreItemView$a */
    public class ViewOnClickListenerC11371a implements View.OnClickListener {
        public ViewOnClickListenerC11371a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C26119y.m106919e0(MainMemberMoreItemView.this.getContext())) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(MainMemberMoreItemView.this.getContext(), (Class<?>) LessonMemberSwActivity.class);
            intent.putExtra("currentPage", 1);
            MainMemberMoreItemView.this.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public MainMemberMoreItemView(Context context) {
        super(context);
        m43691a();
    }

    public void setMember(int member) {
        if (member == 0) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (member > 500) {
            this.f38632b.setText("500+");
        } else {
            this.f38632b.setText(String.format(getContext().getString(C8207R.string.course_online_many_people), member + ""));
        }
        setOnClickListener(new ViewOnClickListenerC11371a());
    }

    public MainMemberMoreItemView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m43691a();
    }

    /* renamed from: a */
    public final void m43691a() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.course_online_mian_more_item, (ViewGroup) null);
        this.f38631a = (ViewGroup) viewInflate.findViewById(C8207R.id.rl_member);
        this.f38632b = (TextView) viewInflate.findViewById(C8207R.id.tvMember);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(1);
        addView(viewInflate, layoutParams);
    }

    public MainMemberMoreItemView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m43691a();
    }
}
