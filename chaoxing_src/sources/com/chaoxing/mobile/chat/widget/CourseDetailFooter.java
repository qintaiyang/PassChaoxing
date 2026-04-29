package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseDetailFooter extends RelativeLayout {

    /* renamed from: a */
    public Context f34022a;

    /* renamed from: b */
    public View f34023b;

    /* renamed from: c */
    public InterfaceC10147b f34024c;

    /* renamed from: d */
    public EMGroup f34025d;

    /* renamed from: e */
    public ContactPersonInfo f34026e;

    /* renamed from: f */
    public TextView f34027f;

    /* renamed from: g */
    public View f34028g;

    /* renamed from: h */
    public String f34029h;

    /* renamed from: i */
    public ViewGroup f34030i;

    /* renamed from: j */
    public View f34031j;

    /* renamed from: k */
    public TextView f34032k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.CourseDetailFooter$a */
    public class ViewOnClickListenerC10146a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f34033a;

        /* renamed from: b */
        public final /* synthetic */ boolean f34034b;

        public ViewOnClickListenerC10146a(final EMGroup val$groupInfo, final boolean val$isGroupOwner) {
            this.f34033a = val$groupInfo;
            this.f34034b = val$isGroupOwner;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseDetailFooter.this.f34024c != null) {
                CourseDetailFooter.this.f34024c.mo36984G(this.f34033a, this.f34034b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.CourseDetailFooter$b */
    public interface InterfaceC10147b {
        /* renamed from: G */
        void mo36984G(EMGroup groupInfo, boolean dismiss);
    }

    public CourseDetailFooter(Context context) {
        super(context);
        m38674b(context);
    }

    /* renamed from: b */
    public final void m38674b(Context context) {
        this.f34022a = context;
        this.f34023b = LayoutInflater.from(context).inflate(C8207R.layout.view_course_detail_footer, (ViewGroup) null);
        addView(this.f34023b, new RelativeLayout.LayoutParams(-1, -2));
        m38675c(this.f34023b);
        this.f34029h = AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: c */
    public final void m38675c(View view) {
        this.f34030i = (ViewGroup) view.findViewById(C8207R.id.rlQuitGroup);
        this.f34027f = (TextView) view.findViewById(C8207R.id.btnQuitGroup);
        this.f34030i.setVisibility(8);
        this.f34028g = view.findViewById(C8207R.id.v_member_more);
        View viewFindViewById = view.findViewById(C8207R.id.vLoadFooter);
        this.f34031j = viewFindViewById;
        this.f34032k = (TextView) viewFindViewById.findViewById(C8207R.id.tv_loading);
        this.f34031j.findViewById(C8207R.id.head_progressBar).setVisibility(8);
        this.f34032k.setText(view.getContext().getString(C8207R.string.list_end));
        this.f34031j.setVisibility(8);
    }

    /* renamed from: d */
    public void m38676d(final EMGroup groupInfo, ChatCourseInfo courseInfo) {
        if (groupInfo == null) {
            return;
        }
        this.f34025d = groupInfo;
        boolean zIsTeacher = courseInfo.isTeacher();
        C6335d.m22919d().m23008u().mo22935D("isGroupOwner = " + zIsTeacher);
        this.f34030i.setVisibility(8);
        if (zIsTeacher) {
            this.f34027f.setText("解散班级");
        } else {
            this.f34027f.setText("退出课程");
            this.f34030i.setVisibility(0);
        }
        this.f34027f.setOnClickListener(new ViewOnClickListenerC10146a(groupInfo, zIsTeacher));
    }

    public void setCourseDetailFooterListener(InterfaceC10147b courseDetailFooterListener) {
        this.f34024c = courseDetailFooterListener;
    }

    public CourseDetailFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38674b(context);
    }

    public CourseDetailFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m38674b(context);
    }
}
