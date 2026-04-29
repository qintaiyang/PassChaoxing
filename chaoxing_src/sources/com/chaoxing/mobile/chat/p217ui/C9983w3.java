package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.fanya.flower.ViewMoocPetal;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.widget.ViewGropChatSwipeListItem;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.w3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9983w3 extends ArrayAdapter<ContactPersonInfo> {

    /* renamed from: l */
    public static int f33372l = C8207R.layout.item_gropchat_cource_member;

    /* renamed from: a */
    public Context f33373a;

    /* renamed from: b */
    public LayoutInflater f33374b;

    /* renamed from: c */
    public C24183b f33375c;

    /* renamed from: d */
    public int f33376d;

    /* renamed from: e */
    public boolean f33377e;

    /* renamed from: f */
    public int f33378f;

    /* renamed from: g */
    public a f33379g;

    /* renamed from: h */
    public boolean f33380h;

    /* renamed from: i */
    public ArrayList<ContactPersonInfo> f33381i;

    /* renamed from: j */
    public boolean f33382j;

    /* renamed from: k */
    public ArrayList<ContactPersonInfo> f33383k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.w3$a */
    public interface a {
        /* renamed from: c */
        void mo37741c(ContactPersonInfo personInfo, boolean add);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.w3$b */
    public static class b {

        /* renamed from: a */
        public LinearLayout f33384a;

        /* renamed from: b */
        public RelativeLayout f33385b;

        /* renamed from: c */
        public TextView f33386c;

        /* renamed from: d */
        public RelativeLayout f33387d;

        /* renamed from: e */
        public CircleImageView f33388e;

        /* renamed from: f */
        public TextView f33389f;

        /* renamed from: g */
        public TextView f33390g;

        /* renamed from: h */
        public TextView f33391h;

        /* renamed from: i */
        public LinearLayout f33392i;

        /* renamed from: j */
        public TextView f33393j;

        /* renamed from: k */
        public TextView f33394k;

        /* renamed from: l */
        public ViewMoocPetal f33395l;

        /* renamed from: m */
        public StatisUserDataView f33396m;

        /* renamed from: n */
        public TextView f33397n;

        /* renamed from: o */
        public LinearLayout f33398o;

        /* renamed from: p */
        public CheckBox f33399p;

        /* renamed from: q */
        public TextView f33400q;
    }

    public C9983w3(Context context, List<ContactPersonInfo> objects) {
        super(context, f33372l, objects);
        this.f33376d = 0;
        this.f33377e = false;
        this.f33378f = 0;
        this.f33381i = new ArrayList<>();
        this.f33382j = true;
        this.f33383k = new ArrayList<>();
        this.f33373a = context;
        this.f33374b = LayoutInflater.from(context);
    }

    /* renamed from: b */
    public boolean m38099b(String puid, int falg) {
        ArrayList<ContactPersonInfo> arrayList;
        ArrayList<ContactPersonInfo> arrayList2;
        if (falg == 0) {
            if (TextUtils.isEmpty(puid) || (arrayList2 = this.f33381i) == null) {
                return false;
            }
            Iterator<ContactPersonInfo> it = arrayList2.iterator();
            while (it.hasNext()) {
                if (puid.equals(it.next().getPuid())) {
                    return true;
                }
            }
        } else if (!TextUtils.isEmpty(puid) && (arrayList = this.f33383k) != null) {
            Iterator<ContactPersonInfo> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (puid.equals(it2.next().getPuid())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m38098a(b viewHolder) {
        viewHolder.f33385b.setVisibility(8);
        viewHolder.f33387d.setVisibility(8);
        viewHolder.f33388e.setImageResource(C25727R.drawable.icon_user_head_portrait);
        viewHolder.f33390g.setText("");
        viewHolder.f33390g.setVisibility(8);
        viewHolder.f33391h.setOnClickListener(null);
        viewHolder.f33393j.setOnClickListener(null);
        viewHolder.f33393j.setVisibility(8);
        viewHolder.f33394k.setOnClickListener(null);
        viewHolder.f33394k.setVisibility(8);
        viewHolder.f33395l.setVisibility(8);
    }

    /* renamed from: e */
    public void m38102e(boolean choiceModel) {
        this.f33382j = choiceModel;
    }

    /* renamed from: f */
    public void m38103f(C24183b mFollowStatusManager) {
        this.f33375c = mFollowStatusManager;
    }

    /* renamed from: g */
    public void m38104g(int from) {
        this.f33376d = from;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = this.f33374b.inflate(f33372l, (ViewGroup) null);
            bVar = new b();
            bVar.f33384a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            bVar.f33385b = (RelativeLayout) convertView.findViewById(C8207R.id.rlCategory);
            bVar.f33386c = (TextView) convertView.findViewById(C8207R.id.tvCategory);
            bVar.f33387d = (RelativeLayout) convertView.findViewById(C8207R.id.rlMember);
            bVar.f33388e = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            bVar.f33389f = (TextView) convertView.findViewById(C8207R.id.tvMemberName);
            bVar.f33390g = (TextView) convertView.findViewById(C8207R.id.tvMemberTag);
            bVar.f33391h = (TextView) convertView.findViewById(C8207R.id.tvAddFriend);
            bVar.f33398o = (LinearLayout) convertView.findViewById(C8207R.id.linearl_attention);
            bVar.f33397n = (TextView) convertView.findViewById(C8207R.id.tvAttentionMe);
            bVar.f33392i = (LinearLayout) convertView.findViewById(C8207R.id.rlOperationPanel);
            bVar.f33393j = (TextView) convertView.findViewById(C8207R.id.btnRight);
            bVar.f33394k = (TextView) convertView.findViewById(C8207R.id.btnRight2);
            bVar.f33395l = (ViewMoocPetal) convertView.findViewById(C8207R.id.statisDataView);
            bVar.f33396m = (StatisUserDataView) convertView.findViewById(C8207R.id.userFlower);
            bVar.f33399p = (CheckBox) convertView.findViewById(C8207R.id.cb_selected);
            bVar.f33400q = (TextView) convertView.findViewById(C8207R.id.tvMessageCount);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        if (this.f33378f != C10883e.f36889x && this.f33382j) {
            bVar.f33399p.setVisibility(0);
        } else {
            bVar.f33399p.setVisibility(8);
        }
        ViewGropChatSwipeListItem viewGropChatSwipeListItem = (ViewGropChatSwipeListItem) convertView;
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) getItem(position);
        if (this.f33376d == C10883e.f36874p0 && this.f33377e) {
            C6784m.m24779o(bVar.f33400q, true);
            C6784m.m24777m(bVar.f33400q, String.valueOf(contactPersonInfo.getMessageCount()));
        } else {
            C6784m.m24779o(bVar.f33400q, false);
        }
        viewGropChatSwipeListItem.setPersonInfo(contactPersonInfo);
        m38098a(bVar);
        m38101d(bVar.f33388e, contactPersonInfo.getPic());
        if (contactPersonInfo.getMemberType() == 1) {
            bVar.f33386c.setText("创建者、管理员");
            bVar.f33385b.setVisibility(0);
            return convertView;
        }
        if (contactPersonInfo.getMemberType() == 2) {
            bVar.f33386c.setText(getContext().getString(C8207R.string.validate_group_wfwmang));
            bVar.f33385b.setVisibility(0);
            return convertView;
        }
        if (contactPersonInfo.getMemberType() == 3) {
            bVar.f33386c.setText("成员（按最新加入排序）");
            bVar.f33385b.setVisibility(0);
            return convertView;
        }
        if (contactPersonInfo.getMemberType() == 4) {
            bVar.f33386c.setText(this.f33373a.getString(C8207R.string.pcenter_wechat_Owner));
            bVar.f33385b.setVisibility(0);
            return convertView;
        }
        bVar.f33389f.setText(contactPersonInfo.getShowName(this.f33373a));
        if (contactPersonInfo.getManager() == 5) {
            bVar.f33390g.setText(this.f33373a.getString(C8207R.string.pcenter_wechat_Owner));
            bVar.f33390g.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff);
            bVar.f33390g.setVisibility(0);
        } else if (contactPersonInfo.getManager() == 1) {
            bVar.f33390g.setText(this.f33380h ? getContext().getString(C8207R.string.teacher) : getContext().getString(C8207R.string.validate_group_wfwmang));
            bVar.f33390g.setBackgroundResource(C8207R.drawable.bg_circular_bead_ffecab2e);
            bVar.f33390g.setVisibility(0);
        } else if (contactPersonInfo.getManager() == 3) {
            bVar.f33390g.setText(this.f33373a.getString(C8207R.string.pcenter_wechat_customer_service));
            bVar.f33390g.setBackgroundResource(C8207R.drawable.bg_validate_wechat);
            bVar.f33390g.setVisibility(0);
        }
        bVar.f33387d.setVisibility(0);
        if (!this.f33382j) {
            bVar.f33398o.setVisibility(8);
        }
        if (m38099b(contactPersonInfo.getPuid(), 1)) {
            viewGropChatSwipeListItem.f93339a.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
            return convertView;
        }
        if (m38099b(contactPersonInfo.getPuid(), 0)) {
            viewGropChatSwipeListItem.f93339a.setChecked(true);
            viewGropChatSwipeListItem.f93339a.setButtonDrawable(C25727R.drawable.group_member_checked);
            return convertView;
        }
        viewGropChatSwipeListItem.f93339a.setChecked(false);
        viewGropChatSwipeListItem.f93339a.setButtonDrawable(C25727R.drawable.state_unchecked);
        return convertView;
    }

    /* renamed from: h */
    public void m38105h(int from) {
        this.f33378f = from;
    }

    /* renamed from: i */
    public void m38106i(a itemListener) {
        this.f33379g = itemListener;
    }

    /* renamed from: j */
    public void m38107j(ArrayList<ContactPersonInfo> mSelectedFixedItemList) {
        this.f33383k = mSelectedFixedItemList;
    }

    /* renamed from: k */
    public void m38108k(boolean showMessageCount) {
        this.f33377e = showMessageCount;
    }

    /* renamed from: l */
    public void m38109l(ArrayList<ContactPersonInfo> selectedItemList) {
        this.f33381i = selectedItemList;
    }

    /* renamed from: c */
    public void m38100c(String uId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, uId);
        if (!Activity.class.isInstance(this.f33373a)) {
            intentM101055b.addFlags(268435456);
        }
        this.f33373a.startActivity(intentM101055b);
    }

    /* renamed from: d */
    public final void m38101d(CircleImageView ivAvatar, String imageUrl) {
        if (C26117w.m106865q(imageUrl)) {
            return;
        }
        C26119y.m106942q(this.f33373a, imageUrl, ivAvatar, C25727R.drawable.icon_user_head_portrait);
    }

    public C9983w3(Context context, List<ContactPersonInfo> objects, boolean isClassChat) {
        super(context, f33372l, objects);
        this.f33376d = 0;
        this.f33377e = false;
        this.f33378f = 0;
        this.f33381i = new ArrayList<>();
        this.f33382j = true;
        this.f33383k = new ArrayList<>();
        this.f33373a = context;
        this.f33374b = LayoutInflater.from(context);
        this.f33380h = isClassChat;
    }
}
