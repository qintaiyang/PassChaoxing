package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.bean.RewardListUserBean;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.manager.C24183b;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.t2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15931t2 extends ArrayAdapter<RewardListUserBean> {

    /* renamed from: h */
    public static int f56650h = C8207R.layout.item_reward_user;

    /* renamed from: a */
    public Context f56651a;

    /* renamed from: b */
    public List<RewardListUserBean> f56652b;

    /* renamed from: c */
    public List<UserFlower> f56653c;

    /* renamed from: d */
    public d f56654d;

    /* renamed from: e */
    public String f56655e;

    /* renamed from: f */
    public C24183b f56656f;

    /* renamed from: g */
    public C24207u f56657g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.t2$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RewardListUserBean f56658a;

        public a(final RewardListUserBean val$praiseUser) {
            this.f56658a = val$praiseUser;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15931t2.this.f56654d != null) {
                C15931t2.this.f56654d.mo59173c(this.f56658a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.t2$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f56660a;

        /* renamed from: b */
        public final /* synthetic */ RewardListUserBean f56661b;

        public b(final boolean val$alreadyFriend, final RewardListUserBean val$praiseUser) {
            this.f56660a = val$alreadyFriend;
            this.f56661b = val$praiseUser;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15931t2.this.f56654d == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (this.f56660a) {
                C15931t2.this.f56654d.mo59171a(this.f56661b);
            } else {
                C15931t2.this.f56654d.mo59172b(this.f56661b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.t2$c */
    public class c {

        /* renamed from: a */
        public CircleImageView f56663a;

        /* renamed from: b */
        public TextView f56664b;

        /* renamed from: c */
        public TextView f56665c;

        /* renamed from: d */
        public TextView f56666d;

        /* renamed from: e */
        public StatisUserDataView f56667e;

        /* renamed from: f */
        public LinearLayout f56668f;

        /* renamed from: g */
        public TextView f56669g;

        /* renamed from: h */
        public TextView f56670h;

        /* renamed from: i */
        public TextView f56671i;

        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.t2$d */
    public interface d {
        /* renamed from: a */
        void mo59171a(RewardListUserBean praiseUser);

        /* renamed from: b */
        void mo59172b(RewardListUserBean praiseUser);

        /* renamed from: c */
        void mo59173c(RewardListUserBean praiseUser);
    }

    /* renamed from: c */
    public final UserFlower m61526c(String puid) {
        for (int i11 = 0; i11 < this.f56653c.size(); i11++) {
            if (puid.equals(this.f56653c.get(i11).getPuid())) {
                return this.f56653c.get(i11);
            }
        }
        return null;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        c cVar;
        String name;
        if (convertView == null) {
            cVar = new c();
            viewInflate = LayoutInflater.from(this.f56651a).inflate(f56650h, (ViewGroup) null);
            cVar.f56663a = (CircleImageView) viewInflate.findViewById(C8207R.id.ivAvatar);
            cVar.f56664b = (TextView) viewInflate.findViewById(C8207R.id.tvName);
            cVar.f56665c = (TextView) viewInflate.findViewById(C8207R.id.tvUnit);
            cVar.f56666d = (TextView) viewInflate.findViewById(C8207R.id.tvAddFriend);
            cVar.f56667e = (StatisUserDataView) viewInflate.findViewById(C8207R.id.suView);
            cVar.f56668f = (LinearLayout) viewInflate.findViewById(C8207R.id.llShowTimeAndMoeny);
            cVar.f56669g = (TextView) viewInflate.findViewById(C8207R.id.tvRewardTime);
            cVar.f56670h = (TextView) viewInflate.findViewById(C8207R.id.tvRewardMoney);
            cVar.f56671i = (TextView) viewInflate.findViewById(C8207R.id.tvAttentionMe);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertView;
            cVar = (c) convertView.getTag();
        }
        RewardListUserBean rewardListUserBean = (RewardListUserBean) getItem(position);
        cVar.f56666d.setVisibility(8);
        cVar.f56666d.setOnClickListener(null);
        cVar.f56667e.setVisibility(8);
        cVar.f56668f.setVisibility(0);
        m61528e(cVar.f56663a, rewardListUserBean.getPhoto());
        C24207u c24207u = this.f56657g;
        if (c24207u != null) {
            name = c24207u.m98815b0(rewardListUserBean.getUid() + "", rewardListUserBean.getName());
        } else {
            name = rewardListUserBean.getName();
        }
        cVar.f56664b.setText(name);
        m61529f(cVar, rewardListUserBean);
        cVar.f56669g.setText(rewardListUserBean.getDstime());
        viewInflate.setOnClickListener(new a(rewardListUserBean));
        return viewInflate;
    }

    public C15931t2(Context context, List<RewardListUserBean> praiseUsers, List<UserFlower> userFlowers, String createid) {
        super(context, f56650h, praiseUsers);
        this.f56651a = context;
        this.f56652b = praiseUsers;
        this.f56653c = userFlowers;
        this.f56655e = createid;
        this.f56657g = C24207u.m98746M(context);
    }

    /* renamed from: b */
    public final String m61525b(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: d */
    public final Account m61527d(RewardListUserBean praiseUser) {
        if (praiseUser == null) {
            return null;
        }
        Account account = new Account();
        account.setName(praiseUser.getName());
        account.setUid(praiseUser.getUid() + "");
        return account;
    }

    /* renamed from: g */
    public void m61530g(C24183b mFollowStatusManager) {
        this.f56656f = mFollowStatusManager;
    }

    /* renamed from: i */
    public void m61532i(d listener) {
        this.f56654d = listener;
    }

    /* renamed from: e */
    public final void m61528e(CircleImageView ivAvatar, String imageUrl) {
        if (C26117w.m106865q(imageUrl)) {
            return;
        }
        String strM4697f = C3030c.m4697f(imageUrl);
        if (!C26117w.m106865q(strM4697f) && new File(strM4697f).exists()) {
            imageUrl = Uri.fromFile(new File(strM4697f)).toString();
        }
        C26119y.m106942q(this.f56651a, imageUrl, ivAvatar, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: f */
    public final void m61529f(c viewHolder, RewardListUserBean praiseUser) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        String str = this.f56655e;
        if (str != null) {
            if (uid.equals(str)) {
                viewHolder.f56670h.setText(praiseUser.getFee());
                viewHolder.f56670h.setVisibility(0);
                return;
            } else {
                viewHolder.f56670h.setVisibility(8);
                return;
            }
        }
        viewHolder.f56670h.setVisibility(8);
    }

    /* renamed from: h */
    public final void m61531h(final RewardListUserBean praiseUser, final boolean alreadyFriend, c viewHolder, final int followStatus, final int friendStatus) {
        String string;
        int i11;
        int i12;
        if (!String.valueOf(praiseUser.getUid()).equals(AccountManager.m97946E().m97969F().getUid())) {
            if (friendStatus != 0) {
                i11 = C8207R.drawable.gray_btn_border_top5_left7;
                i12 = C8207R.color.account_gray;
                if (friendStatus == 1) {
                    string = this.f56651a.getString(C8207R.string.pcenter_message_addfirend_Added);
                } else if (friendStatus == 2) {
                    string = this.f56651a.getString(C8207R.string.persioninfo_added_friend);
                } else {
                    string = "";
                }
            } else {
                string = this.f56651a.getString(C8207R.string.pcenter_message_addfirend_addFriend);
                i11 = C8207R.drawable.blue_btn_border_top5_left7;
                i12 = C8207R.color.user_change_btn;
            }
            viewHolder.f56666d.setText(string);
            viewHolder.f56666d.setTextColor(this.f56651a.getResources().getColor(i12));
            viewHolder.f56666d.setBackgroundResource(i11);
            viewHolder.f56666d.setOnClickListener(new b(alreadyFriend, praiseUser));
            viewHolder.f56666d.setVisibility(0);
            if (followStatus == 1) {
                viewHolder.f56671i.setVisibility(0);
            } else {
                viewHolder.f56671i.setVisibility(8);
            }
        }
    }
}
