package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.bean.HelpMessage;
import com.chaoxing.mobile.conferencesw.bean.LessonGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HelpMessageItemView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f38568a;

    /* renamed from: b */
    public TextView f38569b;

    /* renamed from: c */
    public TextView f38570c;

    /* renamed from: d */
    public HelpMessage f38571d;

    /* renamed from: e */
    public InterfaceC11359a f38572e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.HelpMessageItemView$a */
    public interface InterfaceC11359a {
        /* renamed from: R2 */
        void mo42591R2(int action, HelpMessage helpMessage);
    }

    public HelpMessageItemView(Context context) {
        super(context);
        m43635a(context);
    }

    public void setData(HelpMessage helpMessage) {
        this.f38571d = helpMessage;
        LessonGroup lessonGroupM42035a4 = LessonOnlineManager.m41732W3(getContext()).m42035a4(helpMessage.getGroupId());
        if (lessonGroupM42035a4 == null) {
            setVisibility(8);
        } else {
            setVisibility(0);
            this.f38568a.setText(String.format(getContext().getString(C8207R.string.course_online_teacher_for_help), lessonGroupM42035a4.getGroupName()));
        }
    }

    public void setListener(InterfaceC11359a listener) {
        this.f38572e = listener;
    }

    public HelpMessageItemView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m43635a(context);
    }

    /* renamed from: a */
    public final void m43635a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.activity_lesson_online_help_item, (ViewGroup) null);
        this.f38568a = (TextView) viewInflate.findViewById(C8207R.id.tv_help);
        this.f38569b = (TextView) viewInflate.findViewById(C8207R.id.tv_go);
        this.f38570c = (TextView) viewInflate.findViewById(C8207R.id.tv_cancel);
        this.f38569b.setOnClickListener(this);
        this.f38570c.setOnClickListener(this);
        addView(viewInflate);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC11359a interfaceC11359a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f38569b) {
            InterfaceC11359a interfaceC11359a2 = this.f38572e;
            if (interfaceC11359a2 != null) {
                interfaceC11359a2.mo42591R2(1, this.f38571d);
            }
        } else if (view == this.f38570c && (interfaceC11359a = this.f38572e) != null) {
            interfaceC11359a.mo42591R2(2, this.f38571d);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public HelpMessageItemView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m43635a(context);
    }
}
