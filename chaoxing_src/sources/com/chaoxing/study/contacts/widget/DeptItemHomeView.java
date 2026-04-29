package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.p267ui.ContactsPersonActivity;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DeptItemHomeView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public Context f93154a;

    /* renamed from: b */
    public TextView f93155b;

    /* renamed from: c */
    public View f93156c;

    /* renamed from: d */
    public CheckBox f93157d;

    /* renamed from: e */
    public TextView f93158e;

    /* renamed from: f */
    public ContactsDepartmentInfo f93159f;

    /* renamed from: g */
    public boolean f93160g;

    /* renamed from: h */
    public int f93161h;

    /* renamed from: i */
    public boolean f93162i;

    /* renamed from: j */
    public int f93163j;

    /* renamed from: k */
    public int f93164k;

    public DeptItemHomeView(Context context) {
        super(context);
        this.f93160g = false;
        this.f93162i = false;
        this.f93163j = 70;
        this.f93164k = 56;
        this.f93154a = context;
    }

    /* renamed from: a */
    public void m100236a(boolean isItemSelected) {
        if (isItemSelected) {
            this.f93157d.setChecked(false);
            this.f93157d.setButtonDrawable(C25727R.drawable.state_unchecked);
        } else {
            this.f93157d.setChecked(true);
            this.f93157d.setButtonDrawable(C25727R.drawable.group_member_checked);
        }
    }

    /* renamed from: b */
    public boolean m100237b() {
        return this.f93157d.isChecked();
    }

    /* renamed from: c */
    public void m100238c(boolean select) {
        this.f93157d.setChecked(select);
    }

    /* renamed from: d */
    public void m100239d(ContactsDepartmentInfo departmentInfo, boolean choiceModel) {
        this.f93159f = departmentInfo;
        this.f93160g = choiceModel;
        String name = departmentInfo.getName();
        if (getContext() instanceof InterfaceC10884f) {
            this.f93155b.setText(C22796u.m91476c(name, ((InterfaceC10884f) getContext()).mo31697D5()));
        } else {
            this.f93155b.setText(name);
        }
        if (departmentInfo.getCustom() == 1 && departmentInfo.getCreatorid() == this.f93161h) {
            m100242g(true);
        } else {
            m100242g(false);
        }
    }

    /* renamed from: e */
    public void m100240e(boolean showEditBtn, boolean showDelBtn, boolean showCreateGroupBtn) {
        int i11;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93156c.getLayoutParams();
        if (showCreateGroupBtn) {
            int i12 = this.f93164k;
            i11 = i12 + i12;
        } else {
            i11 = 0;
        }
        if (showEditBtn) {
            i11 += this.f93163j;
        } else {
            marginLayoutParams.rightMargin = 0;
        }
        if (showDelBtn) {
            i11 += this.f93164k;
        } else {
            marginLayoutParams.rightMargin = 0;
        }
        marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(getContext(), i11));
        this.f93156c.setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m100241f(boolean showEditBtn, boolean showDelBtn, boolean showCreateGroupBtn, int levelId) {
        int i11;
        int i12;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93156c.getLayoutParams();
        if (showCreateGroupBtn) {
            i11 = this.f93164k;
        } else {
            if (levelId == 1) {
                i12 = 0;
                if (showEditBtn) {
                    marginLayoutParams.rightMargin = 0;
                } else {
                    i12 += this.f93163j;
                }
                if (showDelBtn) {
                    marginLayoutParams.rightMargin = 0;
                } else {
                    i12 += this.f93164k;
                }
                marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(getContext(), i12));
                this.f93156c.setLayoutParams(marginLayoutParams);
            }
            i11 = this.f93163j;
        }
        i12 = i11 + i11;
        if (showEditBtn) {
        }
        if (showDelBtn) {
        }
        marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(getContext(), i12));
        this.f93156c.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: g */
    public void m100242g(boolean show) {
        this.f93159f.setCanDel(show);
    }

    public ContactsDepartmentInfo getDepartmentInfo() {
        return this.f93159f;
    }

    public void setDepartmentInfo(ContactsDepartmentInfo departmentInfo) {
        this.f93159f = departmentInfo;
        String name = departmentInfo.getName();
        if (getContext() instanceof InterfaceC10884f) {
            this.f93155b.setText(C22796u.m91476c(name, ((InterfaceC10884f) getContext()).mo31697D5()));
        } else {
            this.f93155b.setText(name);
        }
        if (departmentInfo.getCustom() == 1 && departmentInfo.getCreatorid() == this.f93161h) {
            m100242g(true);
        } else {
            m100242g(false);
        }
    }

    public void setSelect(boolean select) {
        this.f93162i = select;
        if (select) {
            this.f93157d.setVisibility(0);
        } else {
            this.f93157d.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        Intent intent = new Intent(getContext(), (Class<?>) ContactsPersonActivity.class);
        intent.putExtra(C40304w.f146834n, this.f93159f);
        getContext().startActivity(intent);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f93156c = findViewById(C24133R.id.itemContainer);
        this.f93155b = (TextView) findViewById(C24133R.id.tv_name);
        try {
            this.f93161h = Integer.parseInt(AccountManager.m97946E().m97969F().getUid());
        } catch (NumberFormatException unused) {
        }
        this.f93157d = (CheckBox) findViewById(C24133R.id.cb_selected);
        this.f93158e = (TextView) findViewById(C24133R.id.tvCount);
        this.f93157d.setClickable(false);
    }

    public DeptItemHomeView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93160g = false;
        this.f93162i = false;
        this.f93163j = 70;
        this.f93164k = 56;
        this.f93154a = context;
    }
}
