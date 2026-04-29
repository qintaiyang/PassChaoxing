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
import com.chaoxing.android.util.C6515e;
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
public class DeptItemView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public Context f93165a;

    /* renamed from: b */
    public TextView f93166b;

    /* renamed from: c */
    public TextView f93167c;

    /* renamed from: d */
    public ContactsDepartmentInfo f93168d;

    /* renamed from: e */
    public boolean f93169e;

    /* renamed from: f */
    public int f93170f;

    /* renamed from: g */
    public View f93171g;

    /* renamed from: h */
    public TextView f93172h;

    /* renamed from: i */
    public TextView f93173i;

    /* renamed from: j */
    public TextView f93174j;

    /* renamed from: k */
    public TextView f93175k;

    /* renamed from: l */
    public TextView f93176l;

    /* renamed from: m */
    public CheckBox f93177m;

    /* renamed from: n */
    public View f93178n;

    /* renamed from: o */
    public TextView f93179o;

    /* renamed from: p */
    public View f93180p;

    /* renamed from: q */
    public boolean f93181q;

    /* renamed from: r */
    public int f93182r;

    /* renamed from: s */
    public int f93183s;

    public DeptItemView(Context context) {
        super(context);
        this.f93169e = false;
        this.f93181q = false;
        this.f93182r = 70;
        this.f93183s = 56;
        this.f93165a = context;
    }

    /* renamed from: a */
    public void m100243a(boolean isItemSelected) {
        if (isItemSelected) {
            this.f93177m.setChecked(false);
            this.f93177m.setButtonDrawable(C25727R.drawable.state_unchecked);
        } else {
            this.f93177m.setChecked(true);
            this.f93177m.setButtonDrawable(C25727R.drawable.group_member_checked);
        }
    }

    /* renamed from: b */
    public boolean m100244b() {
        return this.f93177m.isChecked();
    }

    /* renamed from: c */
    public void m100245c(boolean select) {
        this.f93177m.setChecked(select);
    }

    /* renamed from: d */
    public void m100246d(ContactsDepartmentInfo departmentInfo, boolean choiceModel) {
        this.f93168d = departmentInfo;
        this.f93169e = choiceModel;
        String name = departmentInfo.getName();
        if (getContext() instanceof InterfaceC10884f) {
            this.f93166b.setText(C22796u.m91476c(name, ((InterfaceC10884f) getContext()).mo31697D5()));
        } else {
            this.f93166b.setText(name);
        }
        if (departmentInfo.getUsercount() > 0) {
            this.f93179o.setText(departmentInfo.getUsercount() + "");
        } else {
            this.f93179o.setText("0");
        }
        if (departmentInfo.getCustom() == 1 && departmentInfo.getCreatorid() == this.f93170f) {
            m100249g(true);
        } else {
            m100249g(false);
        }
    }

    /* renamed from: e */
    public void m100247e(boolean showEditBtn, boolean showDelBtn, boolean showCreateGroupBtn, boolean showSortBtn) {
        int i11;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93171g.getLayoutParams();
        if (showCreateGroupBtn) {
            this.f93175k.setVisibility(0);
            this.f93176l.setVisibility(0);
            int i12 = this.f93183s;
            i11 = i12 + i12;
        } else {
            this.f93175k.setVisibility(8);
            this.f93176l.setVisibility(8);
            i11 = 0;
        }
        if (showSortBtn) {
            this.f93174j.setVisibility(0);
            i11 += this.f93183s;
        } else {
            marginLayoutParams.rightMargin = 0;
            this.f93174j.setVisibility(8);
        }
        if (showEditBtn) {
            this.f93172h.setVisibility(0);
            i11 += this.f93182r;
        } else {
            marginLayoutParams.rightMargin = 0;
            this.f93172h.setVisibility(8);
        }
        if (showDelBtn) {
            this.f93173i.setVisibility(0);
            i11 += this.f93183s;
        } else {
            marginLayoutParams.rightMargin = 0;
            this.f93173i.setVisibility(8);
        }
        marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(getContext(), i11));
        this.f93171g.setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m100248f(boolean showEditBtn, boolean showDelBtn, boolean showCreateGroupBtn, int levelId, boolean showSortBtn) {
        int i11;
        int i12;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93171g.getLayoutParams();
        if (showCreateGroupBtn) {
            this.f93175k.setVisibility(0);
            this.f93176l.setVisibility(8);
            i11 = this.f93183s;
        } else {
            if (levelId == 1) {
                this.f93176l.setVisibility(8);
                this.f93175k.setVisibility(8);
                i12 = 0;
                if (showSortBtn) {
                    marginLayoutParams.rightMargin = 0;
                    this.f93174j.setVisibility(8);
                } else {
                    this.f93174j.setVisibility(0);
                    i12 += this.f93183s;
                }
                if (showEditBtn) {
                    marginLayoutParams.rightMargin = 0;
                    this.f93172h.setVisibility(8);
                } else {
                    this.f93172h.setVisibility(0);
                    i12 += this.f93182r;
                }
                if (showDelBtn) {
                    marginLayoutParams.rightMargin = 0;
                    this.f93173i.setVisibility(8);
                } else {
                    this.f93173i.setVisibility(0);
                    i12 += this.f93183s;
                }
                marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(getContext(), i12));
                this.f93171g.setLayoutParams(marginLayoutParams);
            }
            this.f93175k.setVisibility(8);
            this.f93176l.setVisibility(0);
            i11 = this.f93182r;
        }
        i12 = i11 + i11;
        if (showSortBtn) {
        }
        if (showEditBtn) {
        }
        if (showDelBtn) {
        }
        marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(getContext(), i12));
        this.f93171g.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: g */
    public void m100249g(boolean show) {
        this.f93168d.setCanDel(show);
        this.f93167c.setVisibility((this.f93168d.getLevel() == 1 && show) ? 0 : 8);
        if (this.f93168d.getLevel() != 1 || !show) {
            this.f93179o.measure(0, 0);
            this.f93177m.measure(0, 0);
            C6515e.m23597b(C6515e.m23600e(this.f93165a)).getWidth();
            this.f93179o.getMeasuredWidth();
            C6514d.m23592a(this.f93165a, 20.0f);
            if (this.f93169e) {
                this.f93177m.getMeasuredWidth();
                C6514d.m23592a(this.f93165a, 15.0f);
                return;
            }
            return;
        }
        this.f93167c.measure(0, 0);
        this.f93179o.measure(0, 0);
        this.f93177m.measure(0, 0);
        C6515e.m23597b(C6515e.m23600e(this.f93165a)).getWidth();
        this.f93167c.getMeasuredWidth();
        this.f93179o.getMeasuredWidth();
        C6514d.m23592a(this.f93165a, 25.0f);
        if (this.f93169e) {
            this.f93177m.getMeasuredWidth();
            C6514d.m23592a(this.f93165a, 15.0f);
        }
    }

    public ContactsDepartmentInfo getDepartmentInfo() {
        return this.f93168d;
    }

    public void setDepartmentInfo(ContactsDepartmentInfo departmentInfo) {
        this.f93168d = departmentInfo;
        String name = departmentInfo.getName();
        if (getContext() instanceof InterfaceC10884f) {
            this.f93166b.setText(C22796u.m91476c(name, ((InterfaceC10884f) getContext()).mo31697D5()));
        } else {
            this.f93166b.setText(name);
        }
        if (departmentInfo.getUsercount() > 0) {
            this.f93179o.setText(departmentInfo.getUsercount() + "");
        } else {
            this.f93179o.setText("0");
        }
        if (departmentInfo.getCustom() == 1 && departmentInfo.getCreatorid() == this.f93170f) {
            m100249g(true);
        } else {
            m100249g(false);
        }
    }

    public void setSelect(boolean select) {
        this.f93181q = select;
        if (select) {
            this.f93177m.setVisibility(0);
        } else {
            this.f93177m.setVisibility(8);
            this.f93178n.setVisibility(8);
        }
    }

    public void setTvCountVisibility(boolean visible) {
        TextView textView = this.f93179o;
        if (textView != null) {
            textView.setVisibility(visible ? 0 : 8);
            this.f93179o.setText("");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        Intent intent = new Intent(getContext(), (Class<?>) ContactsPersonActivity.class);
        intent.putExtra(C40304w.f146834n, this.f93168d);
        getContext().startActivity(intent);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f93171g = findViewById(C24133R.id.itemContainer);
        this.f93166b = (TextView) findViewById(C24133R.id.tv_name);
        this.f93167c = (TextView) findViewById(C24133R.id.tv_self_create);
        this.f93178n = findViewById(C24133R.id.v_left_area);
        try {
            this.f93170f = Integer.parseInt(AccountManager.m97946E().m97969F().getUid());
        } catch (NumberFormatException unused) {
        }
        this.f93172h = (TextView) findViewById(C24133R.id.tvEdit);
        this.f93173i = (TextView) findViewById(C24133R.id.tvDelete);
        this.f93174j = (TextView) findViewById(C24133R.id.tvSort);
        this.f93175k = (TextView) findViewById(C24133R.id.tvChatGroup);
        this.f93176l = (TextView) findViewById(C24133R.id.tvGroup);
        this.f93177m = (CheckBox) findViewById(C24133R.id.cb_selected);
        this.f93179o = (TextView) findViewById(C24133R.id.tvCount);
        this.f93177m.setClickable(false);
        this.f93180p = findViewById(C24133R.id.vLine);
    }

    public DeptItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93169e = false;
        this.f93181q = false;
        this.f93182r = 70;
        this.f93183s = 56;
        this.f93165a = context;
    }
}
