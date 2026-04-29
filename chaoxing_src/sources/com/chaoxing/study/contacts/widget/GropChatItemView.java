package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.study.contacts.C24133R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GropChatItemView extends LinearLayout implements View.OnClickListener {

    /* renamed from: f */
    public static boolean f93252f = true;

    /* renamed from: a */
    public CheckBox f93253a;

    /* renamed from: b */
    public boolean f93254b;

    /* renamed from: c */
    public ConversationInfo f93255c;

    /* renamed from: d */
    public InterfaceC24525a f93256d;

    /* renamed from: e */
    public Context f93257e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.GropChatItemView$a */
    public interface InterfaceC24525a {
        /* renamed from: a */
        void m100278a(ConversationInfo item, boolean selected);
    }

    public GropChatItemView(Context context) {
        this(context, null);
    }

    public GropChatItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93254b = false;
        this.f93257e = context;
    }

    /* renamed from: a */
    public void m100275a() {
        if (!this.f93254b) {
            this.f93255c.getType();
            return;
        }
        if (this.f93253a.isChecked()) {
            this.f93253a.setChecked(false);
        } else {
            this.f93253a.setChecked(true);
        }
        InterfaceC24525a interfaceC24525a = this.f93256d;
        if (interfaceC24525a != null) {
            interfaceC24525a.m100278a(this.f93255c, this.f93253a.isChecked());
        }
    }

    /* renamed from: b */
    public boolean m100276b() {
        return this.f93253a.isChecked();
    }

    /* renamed from: c */
    public void m100277c(boolean select) {
        this.f93253a.setChecked(select);
    }

    public ConversationInfo getDepartmentInfo() {
        return this.f93255c;
    }

    public void setPersonInfo(ConversationInfo personInfo) {
        this.f93255c = personInfo;
    }

    public void setPersonItemListener(InterfaceC24525a personItemListener) {
        this.f93256d = personItemListener;
    }

    public void setSelect(boolean select) {
        this.f93254b = select;
        if (select) {
            this.f93253a.setVisibility(0);
        } else {
            this.f93253a.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        CheckBox checkBox = (CheckBox) findViewById(C24133R.id.cb_selected);
        this.f93253a = checkBox;
        checkBox.setClickable(false);
    }
}
