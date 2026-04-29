package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.PraiseUser;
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
/* renamed from: com.chaoxing.mobile.group.ui.m2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15903m2 extends ArrayAdapter<PraiseUser> {

    /* renamed from: g */
    public static int f56409g = C8207R.layout.item_praise_user;

    /* renamed from: a */
    public Context f56410a;

    /* renamed from: b */
    public List<PraiseUser> f56411b;

    /* renamed from: c */
    public List<UserFlower> f56412c;

    /* renamed from: d */
    public C24207u f56413d;

    /* renamed from: e */
    public d f56414e;

    /* renamed from: f */
    public C24183b f56415f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.m2$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PraiseUser f56416a;

        public a(final PraiseUser val$praiseUser) {
            this.f56416a = val$praiseUser;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15903m2.this.f56414e != null) {
                C15903m2.this.f56414e.mo59053a(this.f56416a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.m2$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f56418a;

        /* renamed from: b */
        public final /* synthetic */ PraiseUser f56419b;

        public b(final boolean val$alreadyFriend, final PraiseUser val$praiseUser) {
            this.f56418a = val$alreadyFriend;
            this.f56419b = val$praiseUser;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15903m2.this.f56414e == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (this.f56418a) {
                C15903m2.this.f56414e.mo59055c(this.f56419b);
            } else {
                C15903m2.this.f56414e.mo59054b(this.f56419b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.m2$c */
    public class c {

        /* renamed from: a */
        public CircleImageView f56421a;

        /* renamed from: b */
        public TextView f56422b;

        /* renamed from: c */
        public TextView f56423c;

        /* renamed from: d */
        public TextView f56424d;

        /* renamed from: e */
        public StatisUserDataView f56425e;

        /* renamed from: f */
        public TextView f56426f;

        /* renamed from: g */
        public TextView f56427g;

        /* renamed from: h */
        public TextView f56428h;

        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.m2$d */
    public interface d {
        /* renamed from: a */
        void mo59053a(PraiseUser praiseUser);

        /* renamed from: b */
        void mo59054b(PraiseUser praiseUser);

        /* renamed from: c */
        void mo59055c(PraiseUser praiseUser);
    }

    /* renamed from: c */
    public final UserFlower m61408c(String puid) {
        for (int i11 = 0; i11 < this.f56412c.size(); i11++) {
            if (puid.equals(this.f56412c.get(i11).getPuid())) {
                return this.f56412c.get(i11);
            }
        }
        return null;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        c cVar;
        String uname;
        if (convertView == null) {
            cVar = new c();
            viewInflate = LayoutInflater.from(this.f56410a).inflate(f56409g, (ViewGroup) null);
            cVar.f56421a = (CircleImageView) viewInflate.findViewById(C8207R.id.ivAvatar);
            cVar.f56422b = (TextView) viewInflate.findViewById(C8207R.id.tvName);
            cVar.f56423c = (TextView) viewInflate.findViewById(C8207R.id.tvUnit);
            cVar.f56424d = (TextView) viewInflate.findViewById(C8207R.id.tvAddFriend);
            cVar.f56425e = (StatisUserDataView) viewInflate.findViewById(C8207R.id.suView);
            cVar.f56426f = (TextView) viewInflate.findViewById(C8207R.id.tvSchool);
            cVar.f56427g = (TextView) viewInflate.findViewById(C8207R.id.tvTime);
            cVar.f56428h = (TextView) viewInflate.findViewById(C8207R.id.tvAttentionMe);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertView;
            cVar = (c) convertView.getTag();
        }
        cVar.f56424d.setVisibility(8);
        cVar.f56424d.setOnClickListener(null);
        cVar.f56425e.setVisibility(8);
        PraiseUser praiseUser = (PraiseUser) getItem(position);
        m61410e(cVar.f56421a, praiseUser.getUphoto());
        C24207u c24207u = this.f56413d;
        if (c24207u != null) {
            uname = c24207u.m98815b0(praiseUser.getUid() + "", praiseUser.getUname());
        } else {
            uname = praiseUser.getUname();
        }
        cVar.f56422b.setText(uname);
        m61414i(praiseUser, cVar);
        viewInflate.setOnClickListener(new a(praiseUser));
        return viewInflate;
    }

    public C15903m2(Context context, List<PraiseUser> praiseUsers, List<UserFlower> userFlowers) {
        super(context, f56409g, praiseUsers);
        this.f56410a = context;
        this.f56411b = praiseUsers;
        this.f56412c = userFlowers;
        this.f56413d = C24207u.m98746M(context);
    }

    /* renamed from: b */
    public final String m61407b(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: d */
    public final Account m61409d(PraiseUser praiseUser) {
        if (praiseUser == null) {
            return null;
        }
        Account account = new Account();
        account.setName(praiseUser.getUname());
        account.setUid(praiseUser.getUid() + "");
        return account;
    }

    /* renamed from: f */
    public void m61411f(C24183b mFollowStatusManager) {
        this.f56415f = mFollowStatusManager;
    }

    /* renamed from: h */
    public void m61413h(d listener) {
        this.f56414e = listener;
    }

    /* renamed from: i */
    public final void m61414i(PraiseUser praiseUser, c viewHolder) {
        viewHolder.f56426f.setVisibility(0);
        viewHolder.f56427g.setVisibility(0);
        if (C26117w.m106867s(praiseUser.getSchoolName())) {
            viewHolder.f56426f.setVisibility(8);
        } else {
            viewHolder.f56426f.setVisibility(8);
        }
        if (praiseUser.getInsertTime() != 0) {
            viewHolder.f56427g.setText(m61407b(praiseUser.getInsertTime()));
        } else {
            viewHolder.f56427g.setVisibility(8);
        }
    }

    /* renamed from: e */
    public final void m61410e(CircleImageView ivAvatar, String imageUrl) {
        if (C26117w.m106865q(imageUrl)) {
            return;
        }
        String strM4697f = C3030c.m4697f(imageUrl);
        if (!C26117w.m106865q(strM4697f) && new File(strM4697f).exists()) {
            imageUrl = Uri.fromFile(new File(strM4697f)).toString();
        }
        C26119y.m106942q(this.f56410a, imageUrl, ivAvatar, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: g */
    public final void m61412g(final PraiseUser praiseUser, final boolean alreadyFriend, c viewHolder, final int followStatus) {
        int i11;
        int i12;
        int i13;
        if (!String.valueOf(praiseUser.getUid()).equals(AccountManager.m97946E().m97969F().getUid())) {
            if (alreadyFriend) {
                i11 = C8207R.string.remove_friend_attention;
                i12 = C8207R.drawable.gray_btn_border_top5_left7;
                i13 = C8207R.color.account_gray;
            } else {
                i11 = C8207R.string.add_friend_attention;
                i12 = C8207R.drawable.blue_btn_border_top5_left7;
                i13 = C8207R.color.user_change_btn;
            }
            viewHolder.f56424d.setText(i11);
            viewHolder.f56424d.setTextColor(this.f56410a.getResources().getColor(i13));
            viewHolder.f56424d.setBackgroundResource(i12);
            viewHolder.f56424d.setOnClickListener(new b(alreadyFriend, praiseUser));
            viewHolder.f56424d.setVisibility(0);
            if (followStatus == 1) {
                viewHolder.f56428h.setVisibility(0);
            } else {
                viewHolder.f56428h.setVisibility(8);
            }
        }
    }
}
