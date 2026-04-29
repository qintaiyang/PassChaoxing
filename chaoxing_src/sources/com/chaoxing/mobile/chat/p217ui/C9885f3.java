package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.fanya.flower.ViewMoocPetal;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.ViewSwipeListItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p784nh.C37957e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.f3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9885f3 extends ArrayAdapter<ContactPersonInfo> {

    /* renamed from: k */
    public static String f33046k = "ImGroupMemberAdapter";

    /* renamed from: l */
    public static int f33047l = C8207R.layout.item_mooc_cource_member;

    /* renamed from: a */
    public Context f33048a;

    /* renamed from: b */
    public LayoutInflater f33049b;

    /* renamed from: c */
    public i f33050c;

    /* renamed from: d */
    public GroupAuth f33051d;

    /* renamed from: e */
    public C24207u f33052e;

    /* renamed from: f */
    public List<UserFlower> f33053f;

    /* renamed from: g */
    public C24183b f33054g;

    /* renamed from: h */
    public int f33055h;

    /* renamed from: i */
    public int f33056i;

    /* renamed from: j */
    public boolean f33057j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.f3$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f33058a;

        public a(final ContactPersonInfo val$item) {
            this.f33058a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C9885f3.this.f33050c != null) {
                if (this.f33058a.getMute() == 0) {
                    C9885f3.this.f33050c.mo34786d(this.f33058a);
                } else {
                    C9885f3.this.f33050c.mo34788f(this.f33058a);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.f3$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f33060a;

        public b(final ContactPersonInfo val$item) {
            this.f33060a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C9885f3.this.f33050c != null) {
                if (this.f33060a.getManager() == 0) {
                    C9885f3.this.f33050c.mo34789g(this.f33060a);
                } else {
                    C9885f3.this.f33050c.mo34787e(this.f33060a);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.f3$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f33062a;

        public c(final ContactPersonInfo val$item) {
            this.f33062a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C9885f3.this.f33050c != null) {
                C9885f3.this.f33050c.mo34783a(this.f33062a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.f3$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f33064a;

        public d(final ContactPersonInfo val$groupMember) {
            this.f33064a = val$groupMember;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C9885f3.this.f33050c != null) {
                C9885f3.this.f33050c.mo34785c(this.f33064a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.f3$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f33066a;

        public e(final ContactPersonInfo val$groupMember) {
            this.f33066a = val$groupMember;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C9885f3.this.f33050c != null) {
                C9885f3.this.f33050c.mo34785c(this.f33066a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.f3$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f33068a;

        public f(final ContactPersonInfo val$groupMember) {
            this.f33068a = val$groupMember;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C9885f3.this.f33050c != null) {
                C9885f3.this.f33050c.mo34784b(this.f33068a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.f3$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f33070a;

        public g(final ContactPersonInfo val$groupMember) {
            this.f33070a = val$groupMember;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C9885f3.this.f33050c != null) {
                C9885f3.this.f33050c.mo34784b(this.f33070a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.f3$h */
    public static class h {

        /* renamed from: a */
        public LinearLayout f33072a;

        /* renamed from: b */
        public RelativeLayout f33073b;

        /* renamed from: c */
        public TextView f33074c;

        /* renamed from: d */
        public RelativeLayout f33075d;

        /* renamed from: e */
        public CircleImageView f33076e;

        /* renamed from: f */
        public TextView f33077f;

        /* renamed from: g */
        public TextView f33078g;

        /* renamed from: h */
        public ImageView f33079h;

        /* renamed from: i */
        public TextView f33080i;

        /* renamed from: j */
        public TextView f33081j;

        /* renamed from: k */
        public LinearLayout f33082k;

        /* renamed from: l */
        public TextView f33083l;

        /* renamed from: m */
        public TextView f33084m;

        /* renamed from: n */
        public TextView f33085n;

        /* renamed from: o */
        public ViewMoocPetal f33086o;

        /* renamed from: p */
        public StatisUserDataView f33087p;

        /* renamed from: q */
        public TextView f33088q;

        /* renamed from: r */
        public LinearLayout f33089r;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.f3$i */
    public interface i {
        /* renamed from: a */
        void mo34783a(ContactPersonInfo delMember);

        /* renamed from: b */
        void mo34784b(ContactPersonInfo member);

        /* renamed from: c */
        void mo34785c(ContactPersonInfo member);

        /* renamed from: d */
        void mo34786d(ContactPersonInfo member);

        /* renamed from: e */
        void mo34787e(ContactPersonInfo member);

        /* renamed from: f */
        void mo34788f(ContactPersonInfo member);

        /* renamed from: g */
        void mo34789g(ContactPersonInfo member);
    }

    public C9885f3(Context context, List<ContactPersonInfo> objects, GroupAuth groupAuth) {
        super(context, f33047l, objects);
        this.f33048a = context;
        this.f33049b = LayoutInflater.from(context);
        this.f33051d = groupAuth;
        if (groupAuth == null) {
            this.f33051d = new GroupAuth();
        }
        this.f33052e = C24207u.m98746M(this.f33048a);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        h hVar;
        if (convertView == null) {
            convertView = this.f33049b.inflate(f33047l, (ViewGroup) null);
            hVar = new h();
            hVar.f33072a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            hVar.f33073b = (RelativeLayout) convertView.findViewById(C8207R.id.rlCategory);
            hVar.f33074c = (TextView) convertView.findViewById(C8207R.id.tvCategory);
            hVar.f33075d = (RelativeLayout) convertView.findViewById(C8207R.id.rlMember);
            hVar.f33076e = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            hVar.f33077f = (TextView) convertView.findViewById(C8207R.id.tvMemberName);
            hVar.f33078g = (TextView) convertView.findViewById(C8207R.id.tvMemberTag);
            hVar.f33079h = (ImageView) convertView.findViewById(C8207R.id.ivMuteSign);
            hVar.f33080i = (TextView) convertView.findViewById(C8207R.id.tvUnit);
            hVar.f33081j = (TextView) convertView.findViewById(C8207R.id.tvAddFriend);
            hVar.f33089r = (LinearLayout) convertView.findViewById(C8207R.id.linearl_attention);
            hVar.f33088q = (TextView) convertView.findViewById(C8207R.id.tvAttentionMe);
            hVar.f33082k = (LinearLayout) convertView.findViewById(C8207R.id.rlOperationPanel);
            hVar.f33083l = (TextView) convertView.findViewById(C8207R.id.btnMute);
            hVar.f33084m = (TextView) convertView.findViewById(C8207R.id.btnRight);
            hVar.f33085n = (TextView) convertView.findViewById(C8207R.id.btnRight2);
            hVar.f33086o = (ViewMoocPetal) convertView.findViewById(C8207R.id.statisDataView);
            hVar.f33087p = (StatisUserDataView) convertView.findViewById(C8207R.id.userFlower);
            convertView.setTag(hVar);
        } else {
            hVar = (h) convertView.getTag();
        }
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) getItem(position);
        if (contactPersonInfo == null) {
            return convertView;
        }
        m37975f(hVar);
        m37977h(hVar.f33076e, contactPersonInfo.getPic());
        if (contactPersonInfo.getMemberType() == 1) {
            hVar.f33074c.setText("创建者、管理员");
            hVar.f33073b.setVisibility(0);
            m37983n(convertView, false);
            return convertView;
        }
        if (contactPersonInfo.getMemberType() == 2) {
            hVar.f33074c.setText(getContext().getString(C8207R.string.validate_group_wfwmang));
            hVar.f33073b.setVisibility(0);
            m37983n(convertView, false);
            return convertView;
        }
        if (contactPersonInfo.getMemberType() == 3) {
            hVar.f33074c.setText("成员（按最新加入排序）");
            hVar.f33073b.setVisibility(0);
            m37983n(convertView, false);
            return convertView;
        }
        if (contactPersonInfo.getMemberType() == 4) {
            hVar.f33074c.setText(this.f33048a.getString(C8207R.string.pcenter_wechat_Owner));
            hVar.f33073b.setVisibility(0);
            m37983n(convertView, false);
            return convertView;
        }
        hVar.f33077f.setText(C8768q1.m33759m0(contactPersonInfo));
        hVar.f33080i.setVisibility(8);
        if (contactPersonInfo.getManager() == 5) {
            hVar.f33078g.setText(this.f33048a.getString(C8207R.string.pcenter_wechat_Owner));
            hVar.f33078g.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff);
            hVar.f33078g.setVisibility(0);
        } else if (contactPersonInfo.getManager() == 1) {
            hVar.f33078g.setText(this.f33057j ? getContext().getString(C8207R.string.teacher) : getContext().getString(C8207R.string.validate_group_wfwmang));
            hVar.f33078g.setBackgroundResource(C8207R.drawable.bg_circular_bead_ffecab2e);
            hVar.f33078g.setVisibility(0);
        } else if (contactPersonInfo.isSmartService()) {
            hVar.f33078g.setText(this.f33048a.getString(C8207R.string.pcenter_wechat_customer_service));
            hVar.f33078g.setBackgroundResource(C8207R.drawable.bg_validate_wechat);
            hVar.f33078g.setVisibility(0);
        } else if (contactPersonInfo.getMute() == 1) {
            hVar.f33079h.setVisibility(0);
        }
        if (this.f33051d.getShowSignbanSet() == 1 && contactPersonInfo.getManager() == 0) {
            hVar.f33083l.setOnClickListener(new a(contactPersonInfo));
            if (contactPersonInfo.getMute() == 0) {
                hVar.f33083l.setText(this.f33048a.getString(C8207R.string.message_tip_mute_person));
            } else if (this.f33051d.getAddManager() == 1) {
                hVar.f33083l.setText(this.f33048a.getString(C8207R.string.message_tip_unMute_person));
            } else {
                hVar.f33083l.setText(this.f33048a.getString(C8207R.string.message_tip_unMute_person2));
            }
            hVar.f33083l.setVisibility(0);
            m37983n(convertView, true);
        }
        if (this.f33051d.getAddManager() == 1 && (contactPersonInfo.getManager() == 0 || contactPersonInfo.getManager() == 1)) {
            hVar.f33084m.setOnClickListener(new b(contactPersonInfo));
            if (contactPersonInfo.getManager() == 0) {
                hVar.f33084m.setText(this.f33057j ? "设为教师" : this.f33048a.getString(C8207R.string.topiclist_code_Appoint));
            } else {
                hVar.f33084m.setText(this.f33057j ? "取消教师" : this.f33048a.getString(C8207R.string.topiclist_code_DismissAppoint));
            }
            hVar.f33084m.setVisibility(0);
            if (m37972c()) {
                hVar.f33084m.setVisibility(8);
                C6335d.m22919d().m23008u().mo22909i(f33046k, this.f33057j + " = btnRight GONE = " + this.f33055h);
            }
            m37983n(convertView, true);
        }
        if (this.f33051d.getDelMem() == 1 && (contactPersonInfo.getManager() == 0 || (contactPersonInfo.getManager() == 1 && this.f33051d.getAddManager() == 1))) {
            hVar.f33085n.setOnClickListener(new c(contactPersonInfo));
            hVar.f33085n.setVisibility(0);
            if (contactPersonInfo.getManager() == 1 && m37972c()) {
                C6335d.m22919d().m23008u().mo22909i(f33046k, " =checkEatIsGoneView btnRight2 GONE");
                hVar.f33085n.setVisibility(8);
            }
            m37983n(convertView, true);
        }
        if (contactPersonInfo.getManager() == 0 && m37971b()) {
            C6335d.m22919d().m23008u().mo22909i(f33046k, " = checkEaSIsGoneView btnRight2 GONE");
            hVar.f33085n.setVisibility(8);
        }
        if (AccountManager.m97946E().m97969F().getUid().equals(contactPersonInfo.getUid()) || contactPersonInfo.isSmartService()) {
            m37983n(convertView, false);
        }
        m37982m(hVar);
        hVar.f33075d.setVisibility(0);
        m37974e(hVar, contactPersonInfo);
        return convertView;
    }

    /* renamed from: m */
    public final void m37982m(h viewHolder) {
        viewHolder.f33082k.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewHolder.f33082k.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewHolder.f33072a.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        viewHolder.f33072a.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: b */
    public final boolean m37971b() {
        return this.f33057j && this.f33056i == 0;
    }

    /* renamed from: c */
    public final boolean m37972c() {
        return this.f33057j && this.f33055h == 0;
    }

    /* renamed from: d */
    public final UserFlower m37973d(String puid) {
        if (this.f33053f == null) {
            return null;
        }
        for (int i11 = 0; i11 < this.f33053f.size(); i11++) {
            if (C26117w.m106852d(puid, this.f33053f.get(i11).getPuid())) {
                return this.f33053f.get(i11);
            }
        }
        return null;
    }

    /* renamed from: e */
    public void m37974e(h viewHolder, ContactPersonInfo groupMember) {
        viewHolder.f33087p.setVisibility(8);
        UserFlower userFlowerM37973d = m37973d(groupMember.getPuid());
        if (userFlowerM37973d != null) {
            viewHolder.f33087p.setVisibility(0);
            viewHolder.f33087p.m83334k(userFlowerM37973d.getCount(), groupMember.toUserInfo());
        }
        viewHolder.f33087p.setVisibility(8);
    }

    /* renamed from: f */
    public final void m37975f(h viewHolder) {
        viewHolder.f33073b.setVisibility(8);
        viewHolder.f33075d.setVisibility(8);
        viewHolder.f33076e.setImageResource(C25727R.drawable.icon_user_head_portrait);
        viewHolder.f33078g.setText("");
        viewHolder.f33078g.setVisibility(8);
        viewHolder.f33079h.setVisibility(8);
        viewHolder.f33081j.setVisibility(8);
        viewHolder.f33081j.setOnClickListener(null);
        viewHolder.f33083l.setOnClickListener(null);
        viewHolder.f33083l.setVisibility(8);
        viewHolder.f33084m.setOnClickListener(null);
        viewHolder.f33084m.setVisibility(8);
        viewHolder.f33085n.setOnClickListener(null);
        viewHolder.f33085n.setVisibility(8);
        m37982m(viewHolder);
        viewHolder.f33086o.setVisibility(8);
        viewHolder.f33088q.setVisibility(8);
    }

    /* renamed from: i */
    public void m37978i(int eat, int eas) {
        this.f33055h = eat;
        this.f33056i = eas;
        notifyDataSetChanged();
    }

    /* renamed from: j */
    public void m37979j(C24183b mFollowStatusManager) {
        this.f33054g = mFollowStatusManager;
    }

    /* renamed from: l */
    public void m37981l(i listener) {
        this.f33050c = listener;
    }

    /* renamed from: n */
    public void m37983n(View view, boolean b11) {
        if (ViewSwipeListItem.class.isInstance(view)) {
            ((ViewSwipeListItem) view).setSlideable(b11);
        }
    }

    /* renamed from: o */
    public void m37984o(List<UserFlower> userFlowers) {
        this.f33053f = userFlowers;
    }

    /* renamed from: g */
    public void m37976g(String uId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, uId);
        if (!Activity.class.isInstance(this.f33048a)) {
            intentM101055b.addFlags(268435456);
        }
        getContext().startActivity(intentM101055b);
    }

    /* renamed from: h */
    public final void m37977h(CircleImageView ivAvatar, String imageUrl) {
        if (C26117w.m106865q(imageUrl)) {
            return;
        }
        C26119y.m106942q(this.f33048a, imageUrl, ivAvatar, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: k */
    public final void m37980k(final ContactPersonInfo groupMember, h viewHolder, final int followStatus) {
        if (!groupMember.getUid().equals(AccountManager.m97946E().m97969F().getUid())) {
            viewHolder.f33081j.setVisibility(0);
            if (followStatus != 2 && followStatus != 3) {
                viewHolder.f33081j.setText(this.f33048a.getString(C8207R.string.pcenter_message_addfirend_addFriend));
                viewHolder.f33081j.setOnClickListener(new f(groupMember));
                viewHolder.f33089r.setOnClickListener(new g(groupMember));
                viewHolder.f33081j.setBackgroundResource(C8207R.drawable.blue_btn_border_5);
                viewHolder.f33081j.setTextColor(this.f33048a.getResources().getColor(C8207R.color.normal_blue));
            } else {
                if (followStatus == 2) {
                    viewHolder.f33081j.setText(this.f33048a.getString(C8207R.string.pcenter_message_addfirend_Added));
                } else {
                    viewHolder.f33081j.setText(C8207R.string.persioninfo_added_friend);
                }
                viewHolder.f33081j.setOnClickListener(new d(groupMember));
                viewHolder.f33089r.setOnClickListener(new e(groupMember));
                viewHolder.f33081j.setBackgroundResource(C25727R.drawable.gray_btn_border_5);
                viewHolder.f33081j.setTextColor(this.f33048a.getResources().getColor(C8207R.color.account_gray));
            }
            if (followStatus == 1) {
                viewHolder.f33088q.setVisibility(0);
            } else {
                viewHolder.f33088q.setVisibility(8);
            }
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    public C9885f3(Context context, List<ContactPersonInfo> objects, GroupAuth groupAuth, List<UserFlower> userFlowers) {
        this(context, objects, groupAuth);
        this.f33053f = userFlowers;
    }

    public C9885f3(Context context, List<ContactPersonInfo> objects, GroupAuth groupAuth, List<UserFlower> userFlowers, boolean isClassChat) {
        this(context, objects, groupAuth);
        this.f33053f = userFlowers;
        this.f33057j = isClassChat;
    }

    public C9885f3(Context context, List<ContactPersonInfo> objects, GroupAuth groupAuth, C37957e moocFlowerLoader, ChatCourseInfo chatCourseInfo) {
        this(context, objects, groupAuth);
    }
}
