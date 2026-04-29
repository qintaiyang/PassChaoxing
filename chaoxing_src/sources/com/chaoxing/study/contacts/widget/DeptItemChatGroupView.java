package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DeptItemChatGroupView extends LinearLayout implements View.OnClickListener {

    /* renamed from: l */
    public static final int f93142l = 1;

    /* renamed from: a */
    public Context f93143a;

    /* renamed from: b */
    public TextView f93144b;

    /* renamed from: c */
    public View f93145c;

    /* renamed from: d */
    public CheckBox f93146d;

    /* renamed from: e */
    public TextView f93147e;

    /* renamed from: f */
    public ContactsDepartmentInfo f93148f;

    /* renamed from: g */
    public int f93149g;

    /* renamed from: h */
    public boolean f93150h;

    /* renamed from: i */
    public TextView f93151i;

    /* renamed from: j */
    public TextView f93152j;

    /* renamed from: k */
    public InterfaceC24519a f93153k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.DeptItemChatGroupView$a */
    public interface InterfaceC24519a {
        /* renamed from: a1 */
        void mo100156a1();
    }

    public DeptItemChatGroupView(Context context) {
        super(context);
        this.f93150h = false;
        this.f93143a = context;
    }

    /* renamed from: a */
    public void m100233a(boolean isItemSelected) {
        if (isItemSelected) {
            this.f93146d.setChecked(false);
            this.f93146d.setButtonDrawable(C25727R.drawable.state_unchecked);
        } else {
            this.f93146d.setChecked(true);
            this.f93146d.setButtonDrawable(C25727R.drawable.group_member_checked);
        }
    }

    /* renamed from: b */
    public boolean m100234b() {
        return this.f93146d.isChecked();
    }

    /* renamed from: c */
    public void m100235c(boolean select) {
        this.f93146d.setChecked(select);
    }

    public ContactsDepartmentInfo getDepartmentInfo() {
        return this.f93148f;
    }

    public InterfaceC24519a getOnOpenChatGroupListener() {
        return this.f93153k;
    }

    public void setDepartmentInfo(ContactsDepartmentInfo departmentInfo) {
        this.f93148f = departmentInfo;
        this.f93144b.setText(departmentInfo.getName());
        if (departmentInfo.isShowContact()) {
            this.f93152j.setVisibility(0);
        } else {
            this.f93152j.setVisibility(8);
        }
    }

    public void setOnOpenChatGroupListener(InterfaceC24519a onOpenChatGroupListener) {
        this.f93153k = onOpenChatGroupListener;
    }

    public void setSelect(boolean select) {
        this.f93150h = select;
        if (select) {
            this.f93146d.setVisibility(0);
        } else {
            this.f93146d.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        InterfaceC24519a interfaceC24519a = this.f93153k;
        if (interfaceC24519a != null) {
            interfaceC24519a.mo100156a1();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f93145c = findViewById(C24133R.id.itemContainer);
        this.f93144b = (TextView) findViewById(C24133R.id.tv_name);
        try {
            this.f93149g = Integer.parseInt(AccountManager.m97946E().m97969F().getUid());
        } catch (NumberFormatException unused) {
        }
        this.f93146d = (CheckBox) findViewById(C24133R.id.cb_selected);
        this.f93147e = (TextView) findViewById(C24133R.id.tvCount);
        this.f93146d.setClickable(false);
        this.f93151i = (TextView) findViewById(C24133R.id.tv_label);
        TextView textView = (TextView) findViewById(C24133R.id.tv_contact_label);
        this.f93152j = textView;
        textView.setVisibility(8);
        this.f93145c.setOnClickListener(this);
    }

    public DeptItemChatGroupView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93150h = false;
        this.f93143a = context;
    }
}
