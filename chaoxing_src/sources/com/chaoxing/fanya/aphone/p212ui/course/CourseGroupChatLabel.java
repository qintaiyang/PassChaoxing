package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.util.C10025l;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseGroupChatLabel extends LinearLayout {

    /* renamed from: a */
    public View f22204a;

    /* renamed from: b */
    public TextView f22205b;

    /* renamed from: c */
    public TextView f22206c;

    /* renamed from: d */
    public TextView f22207d;

    /* renamed from: e */
    public InterfaceC7025b f22208e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseGroupChatLabel$a */
    public class ViewOnClickListenerC7024a implements View.OnClickListener {
        public ViewOnClickListenerC7024a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseGroupChatLabel.this.f22208e != null) {
                CourseGroupChatLabel.this.f22208e.mo26041a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseGroupChatLabel$b */
    public interface InterfaceC7025b {
        /* renamed from: a */
        void mo26041a();
    }

    public CourseGroupChatLabel(Context context) {
        this(context, null);
    }

    public CourseGroupChatLabel(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public void m26040c(ConversationInfo conversationInfo) {
        if (conversationInfo == null) {
            return;
        }
        String strM38270c = C10025l.m38270c(conversationInfo.getLastMsgTime(), getContext());
        if (C26117w.m106867s(strM38270c)) {
            this.f22206c.setText("");
            this.f22206c.setVisibility(8);
        } else {
            this.f22206c.setText(strM38270c);
            this.f22206c.setVisibility(0);
        }
        Spannable content = conversationInfo.getContent();
        if (content == null) {
            this.f22207d.setVisibility(8);
        } else {
            this.f22207d.setText(content);
            this.f22207d.setVisibility(0);
        }
    }

    public void setOnClickListener(InterfaceC7025b onClickListener) {
        this.f22208e = onClickListener;
    }

    public void setTvLabel(String label) {
        this.f22205b.setText(label);
    }

    public CourseGroupChatLabel(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m26039b();
    }

    /* renamed from: b */
    public final void m26039b() {
        this.f22204a = View.inflate(getContext(), C8207R.layout.student_group_chat_label, this);
        this.f22205b = (TextView) findViewById(C8207R.id.tv_label);
        this.f22206c = (TextView) findViewById(C8207R.id.tv_recent_time);
        this.f22207d = (TextView) findViewById(C8207R.id.tv_content);
        this.f22204a.setOnClickListener(new ViewOnClickListenerC7024a());
    }
}
