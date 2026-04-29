package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewGropChatSwipeListItem extends LinearLayout {

    /* renamed from: a */
    public CheckBox f93339a;

    /* renamed from: b */
    public boolean f93340b;

    /* renamed from: c */
    public ContactPersonInfo f93341c;

    /* renamed from: d */
    public InterfaceC24528a f93342d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.ViewGropChatSwipeListItem$a */
    public interface InterfaceC24528a {
        /* renamed from: a */
        void m100307a(ContactPersonInfo item, boolean selected);
    }

    public ViewGropChatSwipeListItem(Context context) {
        super(context);
        this.f93340b = false;
    }

    /* renamed from: a */
    public void m100304a() {
        if (!this.f93340b) {
            this.f93341c.getType();
            return;
        }
        if (this.f93339a.isChecked()) {
            this.f93339a.setChecked(false);
        } else {
            this.f93339a.setChecked(true);
        }
        InterfaceC24528a interfaceC24528a = this.f93342d;
        if (interfaceC24528a != null) {
            interfaceC24528a.m100307a(this.f93341c, this.f93339a.isChecked());
        }
    }

    /* renamed from: b */
    public boolean m100305b() {
        return this.f93339a.isChecked();
    }

    /* renamed from: c */
    public void m100306c(boolean select) {
        this.f93339a.setChecked(select);
    }

    public ContactPersonInfo getDepartmentInfo() {
        return this.f93341c;
    }

    public void setPersonInfo(ContactPersonInfo personInfo) {
        this.f93341c = personInfo;
    }

    public void setPersonItemListener(InterfaceC24528a personItemListener) {
        this.f93342d = personItemListener;
    }

    public void setSelect(boolean select) {
        this.f93340b = select;
        if (select) {
            this.f93339a.setVisibility(0);
        } else {
            this.f93339a.setVisibility(8);
        }
    }

    public ViewGropChatSwipeListItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93340b = false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        CheckBox checkBox = (CheckBox) findViewById(C24133R.id.cb_selected);
        this.f93339a = checkBox;
        checkBox.setClickable(false);
    }

    public ViewGropChatSwipeListItem(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f93340b = false;
    }
}
