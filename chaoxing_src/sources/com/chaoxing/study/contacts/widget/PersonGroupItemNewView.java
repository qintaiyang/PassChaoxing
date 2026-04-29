package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.PersonGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonGroupItemNewView extends LinearLayout {

    /* renamed from: a */
    public LinearLayout f93279a;

    /* renamed from: b */
    public CheckBox f93280b;

    /* renamed from: c */
    public TextView f93281c;

    /* renamed from: d */
    public TextView f93282d;

    /* renamed from: e */
    public TextView f93283e;

    /* renamed from: f */
    public TextView f93284f;

    /* renamed from: g */
    public ImageView f93285g;

    /* renamed from: h */
    public ImageView f93286h;

    /* renamed from: i */
    public TextView f93287i;

    /* renamed from: j */
    public PersonGroup f93288j;

    /* renamed from: k */
    public Context f93289k;

    public PersonGroupItemNewView(Context context) {
        this(context, null);
    }

    public PersonGroupItemNewView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93289k = context;
    }

    public PersonGroup getPersonInfo() {
        return this.f93288j;
    }

    public void setPersonInfo(PersonGroup personInfo) {
        this.f93288j = personInfo;
    }

    public void setShowAttentionDelButton(boolean show) {
        this.f93282d.setVisibility(8);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93279a.getLayoutParams();
        int iM23592a = (int) C6514d.m23592a(getContext(), 80.0f);
        if (!show) {
            iM23592a = 0;
        }
        marginLayoutParams.rightMargin = -iM23592a;
        this.f93279a.setLayoutParams(marginLayoutParams);
    }

    public void setShowDelButton(boolean show) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93279a.getLayoutParams();
        this.f93282d.setVisibility(show ? 0 : 8);
        marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(getContext(), show ? 120 : 0));
        this.f93279a.setLayoutParams(marginLayoutParams);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f93279a = (LinearLayout) findViewById(C24133R.id.itemContainer);
        this.f93280b = (CheckBox) findViewById(C24133R.id.cb_selected);
        this.f93281c = (TextView) findViewById(C24133R.id.tv_name);
        this.f93284f = (TextView) findViewById(C24133R.id.tvCount);
        this.f93282d = (TextView) findViewById(C24133R.id.tvDelete);
        this.f93283e = (TextView) findViewById(C24133R.id.tvRename);
        this.f93285g = (ImageView) findViewById(C24133R.id.iv_sort);
        this.f93286h = (ImageView) findViewById(C24133R.id.ivRightArrow);
        this.f93287i = (TextView) findViewById(C24133R.id.tv_more_editpx);
    }
}
