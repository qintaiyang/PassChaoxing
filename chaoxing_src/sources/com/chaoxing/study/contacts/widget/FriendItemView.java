package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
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
public class FriendItemView extends LinearLayout {

    /* renamed from: a */
    public View f93225a;

    /* renamed from: b */
    public View f93226b;

    /* renamed from: c */
    public View f93227c;

    /* renamed from: d */
    public View f93228d;

    /* renamed from: e */
    public CheckBox f93229e;

    /* renamed from: f */
    public ImageView f93230f;

    /* renamed from: g */
    public TextView f93231g;

    /* renamed from: h */
    public TextView f93232h;

    /* renamed from: i */
    public TextView f93233i;

    /* renamed from: j */
    public TextView f93234j;

    /* renamed from: k */
    public TextView f93235k;

    /* renamed from: l */
    public TextView f93236l;

    /* renamed from: m */
    public TextView f93237m;

    /* renamed from: n */
    public ImageView f93238n;

    /* renamed from: o */
    public TextView f93239o;

    /* renamed from: p */
    public TextView f93240p;

    /* renamed from: q */
    public TextView f93241q;

    /* renamed from: r */
    public FriendFlowerData f93242r;

    /* renamed from: s */
    public StatisUserDataView f93243s;

    /* renamed from: t */
    public LinearLayout f93244t;

    /* renamed from: u */
    public ContactPersonInfo f93245u;

    /* renamed from: v */
    public Context f93246v;

    /* renamed from: w */
    public C24207u f93247w;

    /* renamed from: x */
    public TextView f93248x;

    /* renamed from: y */
    public boolean f93249y;

    /* renamed from: z */
    public boolean f93250z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.FriendItemView$a */
    public class ViewOnClickListenerC24524a implements View.OnClickListener {
        public ViewOnClickListenerC24524a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FriendItemView friendItemView = FriendItemView.this;
            friendItemView.m100271f(friendItemView.f93245u.getUid(), FriendItemView.this.f93245u.getPuid());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public FriendItemView(Context context) {
        this(context, null);
    }

    public FriendItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93249y = false;
        this.f93246v = context;
        this.f93247w = C24207u.m98746M(context);
    }

    /* renamed from: d */
    public void m100269d(boolean isShowFrom) {
        this.f93249y = isShowFrom;
    }

    /* renamed from: e */
    public void m100270e(boolean pIsShowContacts) {
        if (pIsShowContacts) {
            this.f93232h.setVisibility(0);
        } else {
            this.f93232h.setVisibility(8);
        }
    }

    /* renamed from: g */
    public void m100272g(ContactPersonInfo pInfo, boolean isFriend) {
        this.f93245u = pInfo;
        String strM100268c = m100268c(pInfo.getPuid());
        if (C26117w.m106867s(strM100268c)) {
            C24207u c24207u = this.f93247w;
            if (c24207u != null) {
                strM100268c = c24207u.m98815b0(this.f93245u.getUid() + "", this.f93245u.getShowName());
            } else {
                strM100268c = this.f93245u.getShowName();
            }
        }
        C22796u.m91479f(this.f93231g, strM100268c);
        if (this.f93250z) {
            if (C26117w.m106867s(this.f93245u.getDeptDesc())) {
                this.f93232h.setVisibility(8);
            } else {
                this.f93232h.setText(this.f93245u.getDeptDesc());
                this.f93232h.setVisibility(0);
            }
        } else if (!C26117w.m106867s(this.f93245u.getDescription())) {
            this.f93232h.setText(this.f93245u.getDescription());
            this.f93232h.setVisibility(0);
        } else if (C26117w.m106867s(this.f93245u.getDept())) {
            this.f93232h.setVisibility(8);
        } else {
            this.f93232h.setText(this.f93245u.getDept());
            this.f93232h.setVisibility(0);
        }
        this.f93243s.setVisibility(8);
        C26119y.m106942q(this.f93246v, this.f93245u.getPic(), this.f93230f, C25727R.drawable.icon_user_head_portrait);
        this.f93230f.setOnClickListener(new ViewOnClickListenerC24524a());
        if (this.f93249y) {
            m100274i(pInfo);
        }
    }

    public ContactPersonInfo getPersonInfo() {
        return this.f93245u;
    }

    /* renamed from: h */
    public void m100273h() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93225a.getLayoutParams();
        this.f93235k.setVisibility(0);
        this.f93233i.setVisibility(8);
        marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(getContext(), 60));
        this.f93225a.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: i */
    public final void m100274i(ContactPersonInfo conversationInfo) {
        this.f93248x.setVisibility(0);
        int type = conversationInfo.getType();
        int cata = conversationInfo.getCata();
        this.f93248x.setClickable(false);
        if (type == 11) {
            this.f93248x.setText(C25727R.string.common_all_web);
            return;
        }
        if (type == 14) {
            this.f93248x.setText(this.f93246v.getString(C24133R.string.pcenter_contents_contants));
            return;
        }
        if (type == 8) {
            this.f93248x.setText(C25727R.string.pcenter_contents_hint_team);
            return;
        }
        if (type == 201) {
            this.f93248x.setText(C24133R.string.pcenter_message_SendWeChat_OrganizationContacts);
            return;
        }
        if (type == 19) {
            this.f93248x.setText(C25727R.string.forward_messages);
        } else if (cata == 2) {
            this.f93248x.setText(C25727R.string.pcenter_contents_hint_team);
        } else {
            this.f93248x.setText(C24133R.string.pcenter_notes_group_addmember_organization);
        }
    }

    public void setCustomizedChoose(boolean customizedChoose) {
        this.f93250z = customizedChoose;
    }

    public void setShowAttentionDelButton(boolean show) {
        this.f93233i.setVisibility(8);
        this.f93235k.setVisibility(8);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93225a.getLayoutParams();
        int iM23592a = (int) C6514d.m23592a(getContext(), 80.0f);
        this.f93234j.setVisibility(show ? 0 : 8);
        if (!show) {
            iM23592a = 0;
        }
        marginLayoutParams.rightMargin = -iM23592a;
        this.f93225a.setLayoutParams(marginLayoutParams);
    }

    public void setShowDelButton(boolean show) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93225a.getLayoutParams();
        this.f93235k.setVisibility(show ? 0 : 8);
        this.f93233i.setVisibility(show ? 0 : 8);
        marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(getContext(), show ? 120 : 0));
        this.f93225a.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: c */
    public final String m100268c(String puid) {
        ContactPersonInfo contactPersonInfoM98784I;
        if (!TextUtils.isEmpty(puid) && (contactPersonInfoM98784I = C24207u.m98746M(C6759c.m24570a()).m98784I(puid)) != null && !TextUtils.isEmpty(contactPersonInfoM98784I.getAlias())) {
            return contactPersonInfoM98784I.getAlias();
        }
        return "";
    }

    /* renamed from: f */
    public final void m100271f(String uId, String puid) {
        C40307a.m163727u().mo63343a(getContext(), uId, puid);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f93225a = findViewById(C24133R.id.itemContainer);
        this.f93226b = findViewById(C24133R.id.ll_unitlayout);
        this.f93229e = (CheckBox) findViewById(C24133R.id.cb_selected);
        this.f93230f = (ImageView) findViewById(C24133R.id.iv_icon);
        this.f93231g = (TextView) findViewById(C24133R.id.tv_name);
        this.f93233i = (TextView) findViewById(C24133R.id.tvDelete);
        this.f93234j = (TextView) findViewById(C24133R.id.tvAttentionDelete);
        this.f93235k = (TextView) findViewById(C24133R.id.tvMove);
        this.f93232h = (TextView) findViewById(C24133R.id.tv_unit);
        this.f93237m = (TextView) findViewById(C24133R.id.tv_attention);
        this.f93238n = (ImageView) findViewById(C24133R.id.ivRightArrow);
        this.f93239o = (TextView) findViewById(C24133R.id.tvCount);
        this.f93240p = (TextView) findViewById(C24133R.id.tvGroupName);
        this.f93236l = (TextView) findViewById(C24133R.id.tvTime);
        this.f93243s = (StatisUserDataView) findViewById(C24133R.id.userFlower);
        this.f93241q = (TextView) findViewById(C24133R.id.tvAttentionMe);
        this.f93244t = (LinearLayout) findViewById(C24133R.id.linearl_attention);
        this.f93248x = (TextView) findViewById(C24133R.id.tvFrom);
        this.f93227c = findViewById(C24133R.id.line_view);
        this.f93228d = findViewById(C24133R.id.line_view_choice);
    }
}
