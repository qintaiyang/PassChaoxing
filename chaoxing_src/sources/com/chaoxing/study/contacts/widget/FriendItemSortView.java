package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FriendItemSortView extends LinearLayout {

    /* renamed from: a */
    public View f93202a;

    /* renamed from: b */
    public CheckBox f93203b;

    /* renamed from: c */
    public ImageView f93204c;

    /* renamed from: d */
    public TextView f93205d;

    /* renamed from: e */
    public TextView f93206e;

    /* renamed from: f */
    public TextView f93207f;

    /* renamed from: g */
    public TextView f93208g;

    /* renamed from: h */
    public TextView f93209h;

    /* renamed from: i */
    public TextView f93210i;

    /* renamed from: j */
    public TextView f93211j;

    /* renamed from: k */
    public ImageView f93212k;

    /* renamed from: l */
    public TextView f93213l;

    /* renamed from: m */
    public TextView f93214m;

    /* renamed from: n */
    public TextView f93215n;

    /* renamed from: o */
    public FriendFlowerData f93216o;

    /* renamed from: p */
    public StatisUserDataView f93217p;

    /* renamed from: q */
    public LinearLayout f93218q;

    /* renamed from: r */
    public ContactPersonInfo f93219r;

    /* renamed from: s */
    public Context f93220s;

    /* renamed from: t */
    public C24207u f93221t;

    /* renamed from: u */
    public TextView f93222u;

    /* renamed from: v */
    public boolean f93223v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.FriendItemSortView$a */
    public class ViewOnClickListenerC24523a implements View.OnClickListener {
        public ViewOnClickListenerC24523a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FriendItemSortView friendItemSortView = FriendItemSortView.this;
            friendItemSortView.m100262d(Integer.parseInt(friendItemSortView.f93219r.getUid()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public FriendItemSortView(Context context) {
        this(context, null);
    }

    public FriendItemSortView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93223v = false;
        this.f93220s = context;
        this.f93221t = C24207u.m98746M(context);
    }

    /* renamed from: c */
    public void m100261c(boolean isShowFrom) {
        this.f93223v = isShowFrom;
    }

    /* renamed from: e */
    public void m100263e(ContactPersonInfo contactPersonInfo, boolean z11) {
        String showName;
        this.f93219r = contactPersonInfo;
        C24207u c24207u = this.f93221t;
        if (c24207u != null) {
            showName = c24207u.m98815b0(this.f93219r.getUid() + "", this.f93219r.getShowName());
        } else {
            showName = contactPersonInfo.getShowName();
        }
        C22796u.m91479f(this.f93205d, showName);
        if (C26117w.m106867s(this.f93219r.getSchoolname())) {
            this.f93206e.setVisibility(8);
        } else {
            this.f93206e.setText(this.f93219r.getSchoolname());
            this.f93206e.setVisibility(0);
        }
        UserFlowerData userFlowerData = contactPersonInfo.getUserFlowerData();
        if (userFlowerData != null) {
            this.f93217p.m83335l(userFlowerData, contactPersonInfo.toUserInfo(), z11 ? 1 : 0);
            this.f93217p.setVisibility(0);
        } else {
            this.f93217p.setVisibility(8);
        }
        this.f93217p.setVisibility(8);
        C26119y.m106942q(this.f93220s, this.f93219r.getPic(), this.f93204c, C25727R.drawable.icon_user_head_portrait);
        this.f93204c.setOnClickListener(new ViewOnClickListenerC24523a());
        if (this.f93223v) {
            m100265g(contactPersonInfo);
        }
    }

    /* renamed from: f */
    public void m100264f() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93202a.getLayoutParams();
        this.f93209h.setVisibility(0);
        this.f93207f.setVisibility(8);
        marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(getContext(), 60));
        this.f93202a.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: g */
    public final void m100265g(ContactPersonInfo conversationInfo) {
        this.f93222u.setVisibility(0);
        int type = conversationInfo.getType();
        this.f93222u.setClickable(false);
        if (type == 11) {
            this.f93222u.setText(C25727R.string.common_all_web);
        } else {
            this.f93222u.setText("通讯录");
        }
    }

    public ContactPersonInfo getPersonInfo() {
        return this.f93219r;
    }

    public void setShowAttentionDelButton(boolean show) {
        this.f93207f.setVisibility(8);
        this.f93209h.setVisibility(8);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93202a.getLayoutParams();
        int iM23592a = (int) C6514d.m23592a(getContext(), 80.0f);
        this.f93208g.setVisibility(show ? 0 : 8);
        if (!show) {
            iM23592a = 0;
        }
        marginLayoutParams.rightMargin = -iM23592a;
        this.f93202a.setLayoutParams(marginLayoutParams);
    }

    public void setShowDelButton(boolean show) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93202a.getLayoutParams();
        this.f93209h.setVisibility(show ? 0 : 8);
        this.f93207f.setVisibility(show ? 0 : 8);
        marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(getContext(), show ? 120 : 0));
        this.f93202a.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: d */
    public final void m100262d(int uId) {
        C40307a.m163727u().mo63343a(this.f93220s, uId + "", null);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f93202a = findViewById(C24133R.id.itemContainerls);
        this.f93203b = (CheckBox) findViewById(C24133R.id.cb_selected);
        this.f93204c = (ImageView) findViewById(C24133R.id.iv_icon);
        this.f93205d = (TextView) findViewById(C24133R.id.tv_name);
        this.f93207f = (TextView) findViewById(C24133R.id.tvDelete);
        this.f93208g = (TextView) findViewById(C24133R.id.tvAttentionDelete);
        this.f93209h = (TextView) findViewById(C24133R.id.tvMove);
        this.f93206e = (TextView) findViewById(C24133R.id.tv_unit);
        this.f93211j = (TextView) findViewById(C24133R.id.tv_attention);
        this.f93212k = (ImageView) findViewById(C24133R.id.ivRightArrow);
        this.f93213l = (TextView) findViewById(C24133R.id.tvCount);
        this.f93214m = (TextView) findViewById(C24133R.id.tvGroupName);
        this.f93210i = (TextView) findViewById(C24133R.id.tvTime);
        this.f93217p = (StatisUserDataView) findViewById(C24133R.id.userFlower);
        this.f93215n = (TextView) findViewById(C24133R.id.tvAttentionMe);
        this.f93218q = (LinearLayout) findViewById(C24133R.id.linearl_attention);
        this.f93222u = (TextView) findViewById(C24133R.id.tvFrom);
    }
}
