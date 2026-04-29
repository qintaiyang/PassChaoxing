package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LieaveItemView extends LinearLayout implements View.OnClickListener {

    /* renamed from: g */
    public static boolean f93269g = true;

    /* renamed from: a */
    public CheckBox f93270a;

    /* renamed from: b */
    public TextView f93271b;

    /* renamed from: c */
    public boolean f93272c;

    /* renamed from: d */
    public ContactsDepartmentInfo f93273d;

    /* renamed from: e */
    public InterfaceC24526a f93274e;

    /* renamed from: f */
    public Context f93275f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.LieaveItemView$a */
    public interface InterfaceC24526a {
        /* renamed from: a */
        void m100287a(ContactsDepartmentInfo item, boolean selected);
    }

    public LieaveItemView(Context context) {
        this(context, null);
    }

    public LieaveItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93272c = false;
        this.f93275f = context;
    }

    /* renamed from: a */
    public void m100284a() {
        if (!this.f93272c) {
            this.f93273d.getType();
            return;
        }
        if (this.f93270a.isChecked()) {
            this.f93270a.setChecked(false);
        } else {
            this.f93270a.setChecked(true);
        }
        InterfaceC24526a interfaceC24526a = this.f93274e;
        if (interfaceC24526a != null) {
            interfaceC24526a.m100287a(this.f93273d, this.f93270a.isChecked());
        }
    }

    /* renamed from: b */
    public boolean m100285b() {
        return this.f93270a.isChecked();
    }

    /* renamed from: c */
    public void m100286c(boolean select) {
        this.f93270a.setChecked(select);
    }

    public ContactsDepartmentInfo getDepartmentInfo() {
        return this.f93273d;
    }

    public void setPersonInfo(ContactsDepartmentInfo personInfo) {
        this.f93273d = personInfo;
    }

    public void setPersonItemListener(InterfaceC24526a personItemListener) {
        this.f93274e = personItemListener;
    }

    public void setSelect(boolean select) {
        this.f93272c = select;
        if (select) {
            this.f93270a.setVisibility(0);
        } else {
            this.f93270a.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f93271b && this.f93272c) {
            if (this.f93270a.isChecked()) {
                this.f93270a.setChecked(false);
            } else {
                this.f93270a.setChecked(true);
            }
            InterfaceC24526a interfaceC24526a = this.f93274e;
            if (interfaceC24526a != null) {
                interfaceC24526a.m100287a(this.f93273d, this.f93270a.isChecked());
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f93271b = (TextView) findViewById(C24133R.id.tv_name);
        CheckBox checkBox = (CheckBox) findViewById(C24133R.id.cb_selected);
        this.f93270a = checkBox;
        checkBox.setClickable(false);
    }
}
