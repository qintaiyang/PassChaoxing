package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.group.UserTitle;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.ViewSwipeListItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15913p0 extends ArrayAdapter<GroupMember> {

    /* renamed from: h */
    public static int f56443h = C8207R.layout.item_group_member;

    /* renamed from: a */
    public Context f56444a;

    /* renamed from: b */
    public LayoutInflater f56445b;

    /* renamed from: c */
    public g f56446c;

    /* renamed from: d */
    public GroupAuth f56447d;

    /* renamed from: e */
    public C24207u f56448e;

    /* renamed from: f */
    public List<UserFlower> f56449f;

    /* renamed from: g */
    public UserTitle f56450g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.p0$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15913p0.this.f56446c != null) {
                C15913p0.this.f56446c.mo57720a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.p0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f56452a;

        public b(final GroupMember val$item) {
            this.f56452a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15913p0.this.f56446c.mo57725f(this.f56452a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.p0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f56454a;

        public c(final GroupMember val$item) {
            this.f56454a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15913p0.this.f56446c != null) {
                C15913p0.this.f56446c.mo57721b(this.f56454a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.p0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f56456a;

        public d(final GroupMember val$item) {
            this.f56456a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15913p0.this.f56446c != null) {
                C15913p0.this.f56446c.mo57723d(this.f56456a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.p0$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f56458a;

        /* renamed from: b */
        public final /* synthetic */ GroupMember f56459b;

        public e(final boolean val$alreadyFriend, final GroupMember val$groupMember) {
            this.f56458a = val$alreadyFriend;
            this.f56459b = val$groupMember;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15913p0.this.f56446c == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (this.f56458a) {
                C15913p0.this.f56446c.mo57724e(this.f56459b);
            } else {
                C15913p0.this.f56446c.mo57722c(this.f56459b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.p0$f */
    public static class f {

        /* renamed from: a */
        public LinearLayout f56461a;

        /* renamed from: b */
        public RelativeLayout f56462b;

        /* renamed from: c */
        public TextView f56463c;

        /* renamed from: d */
        public TextView f56464d;

        /* renamed from: e */
        public RelativeLayout f56465e;

        /* renamed from: f */
        public CircleImageView f56466f;

        /* renamed from: g */
        public TextView f56467g;

        /* renamed from: h */
        public TextView f56468h;

        /* renamed from: i */
        public TextView f56469i;

        /* renamed from: j */
        public TextView f56470j;

        /* renamed from: k */
        public LinearLayout f56471k;

        /* renamed from: l */
        public TextView f56472l;

        /* renamed from: m */
        public TextView f56473m;

        /* renamed from: n */
        public StatisUserDataView f56474n;

        /* renamed from: o */
        public TextView f56475o;

        /* renamed from: p */
        public ImageView f56476p;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.p0$g */
    public interface g {
        /* renamed from: a */
        void mo57720a();

        /* renamed from: b */
        void mo57721b(GroupMember member);

        /* renamed from: c */
        void mo57722c(GroupMember member);

        /* renamed from: d */
        void mo57723d(GroupMember delMember);

        /* renamed from: e */
        void mo57724e(GroupMember member);

        /* renamed from: f */
        void mo57725f(GroupMember member);
    }

    public C15913p0(Context context, List<GroupMember> objects, GroupAuth groupAuth) {
        super(context, f56443h, objects);
        this.f56444a = context;
        this.f56445b = LayoutInflater.from(context);
        this.f56447d = groupAuth;
        if (groupAuth == null) {
            this.f56447d = new GroupAuth();
        }
        this.f56448e = C24207u.m98746M(context);
    }

    /* renamed from: c */
    public final UserFlower m61422c(String puid) {
        for (int i11 = 0; i11 < this.f56449f.size(); i11++) {
            if (C26117w.m106852d(puid, this.f56449f.get(i11).getPuid())) {
                return this.f56449f.get(i11);
            }
        }
        return null;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        f fVar;
        if (convertView == null) {
            convertView = this.f56445b.inflate(f56443h, (ViewGroup) null);
            fVar = new f();
            fVar.f56461a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            fVar.f56462b = (RelativeLayout) convertView.findViewById(C8207R.id.rlCategory);
            fVar.f56463c = (TextView) convertView.findViewById(C8207R.id.tvCategory);
            fVar.f56464d = (TextView) convertView.findViewById(C8207R.id.tvTopicCount);
            fVar.f56465e = (RelativeLayout) convertView.findViewById(C8207R.id.rlMember);
            fVar.f56466f = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            fVar.f56467g = (TextView) convertView.findViewById(C8207R.id.tvMemberName);
            fVar.f56468h = (TextView) convertView.findViewById(C8207R.id.tvMemberTag);
            fVar.f56469i = (TextView) convertView.findViewById(C8207R.id.tvUnit);
            fVar.f56470j = (TextView) convertView.findViewById(C8207R.id.tvAddFriend);
            fVar.f56471k = (LinearLayout) convertView.findViewById(C8207R.id.rlOperationPanel);
            fVar.f56472l = (TextView) convertView.findViewById(C8207R.id.btnRight);
            fVar.f56473m = (TextView) convertView.findViewById(C8207R.id.btnRight2);
            fVar.f56474n = (StatisUserDataView) convertView.findViewById(C8207R.id.statisDataView);
            fVar.f56475o = (TextView) convertView.findViewById(C8207R.id.tvJoinTime);
            fVar.f56476p = (ImageView) convertView.findViewById(C8207R.id.userTitle);
            convertView.setTag(fVar);
        } else {
            fVar = (f) convertView.getTag();
        }
        GroupMember groupMember = (GroupMember) getItem(position);
        m61424e(fVar);
        m61426g(fVar.f56466f, groupMember.getPic());
        if (groupMember.getMemberType() == 1) {
            fVar.f56463c.setText(groupMember.getName());
            fVar.f56462b.setVisibility(0);
            m61430k(convertView, false);
            return convertView;
        }
        if (groupMember.getMemberType() == 2) {
            fVar.f56463c.setText(groupMember.getName());
            fVar.f56462b.setVisibility(0);
            if (groupMember.getTopicCount().equals(GroupMemberFragment.f51911U)) {
                fVar.f56464d.setText(this.f56444a.getString(C8207R.string.grouplist_list_addmember));
                fVar.f56464d.setTextColor(Color.parseColor("#0099ff"));
                fVar.f56464d.setVisibility(0);
                fVar.f56464d.setOnClickListener(new a());
            } else if (groupMember.getTopicCount().equals(GroupMemberFragment.f51912V)) {
                fVar.f56464d.setVisibility(8);
            } else {
                fVar.f56464d.setText(groupMember.getTopicCount());
                fVar.f56464d.setTextColor(Color.parseColor("#FF999999"));
                fVar.f56464d.setOnClickListener(null);
                fVar.f56464d.setVisibility(0);
            }
            m61430k(convertView, false);
            return convertView;
        }
        fVar.f56467g.setText(groupMember.getName());
        fVar.f56469i.setText(groupMember.getSchoolname());
        fVar.f56475o.setText(m61421b(groupMember.getJoinTime()));
        if (groupMember.getManager() == 5) {
            fVar.f56468h.setText(C8207R.string.topiclist_code_Owner);
            fVar.f56468h.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff);
            fVar.f56468h.setVisibility(0);
        } else if (groupMember.getManager() == 1) {
            fVar.f56468h.setText(C8207R.string.topiclist_code_Admin);
            fVar.f56468h.setBackgroundResource(C8207R.drawable.bg_circular_bead_ffecab2e);
            fVar.f56468h.setVisibility(0);
        }
        if (this.f56447d.getAddManager() == 1) {
            if (groupMember.getManager() == 0) {
                fVar.f56472l.setText(C8207R.string.topiclist_code_Appoint);
                fVar.f56472l.setOnClickListener(new b(groupMember));
                fVar.f56472l.setVisibility(0);
                m61430k(convertView, true);
            } else if (groupMember.getManager() == 1) {
                fVar.f56472l.setText(C8207R.string.topiclist_code_DismissAppoint);
                fVar.f56472l.setOnClickListener(new c(groupMember));
                fVar.f56472l.setVisibility(0);
                m61430k(convertView, true);
            }
        }
        if (this.f56447d.getDelMem() == 1 && (groupMember.getManager() == 0 || (groupMember.getManager() == 1 && this.f56447d.getAddManager() == 1))) {
            fVar.f56473m.setOnClickListener(new d(groupMember));
            fVar.f56473m.setVisibility(0);
            m61430k(convertView, true);
        }
        if (AccountManager.m97946E().m97969F().getUid().equals(groupMember.getUid())) {
            m61430k(convertView, false);
        }
        m61429j(fVar);
        fVar.f56465e.setVisibility(0);
        fVar.f56474n.setVisibility(8);
        return convertView;
    }

    /* renamed from: j */
    public final void m61429j(f viewHolder) {
        viewHolder.f56471k.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewHolder.f56471k.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewHolder.f56461a.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        viewHolder.f56461a.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: b */
    public final String m61421b(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: d */
    public final Account m61423d(GroupMember groupMember) {
        if (groupMember == null) {
            return null;
        }
        Account account = new Account();
        account.setUid(groupMember.getUid());
        account.setPuid(groupMember.getPuid());
        account.setName(groupMember.getName());
        return account;
    }

    /* renamed from: e */
    public final void m61424e(f viewHolder) {
        viewHolder.f56462b.setVisibility(8);
        viewHolder.f56465e.setVisibility(8);
        viewHolder.f56466f.setImageResource(C25727R.drawable.icon_user_head_portrait);
        viewHolder.f56468h.setText("");
        viewHolder.f56468h.setVisibility(8);
        viewHolder.f56470j.setVisibility(8);
        viewHolder.f56470j.setOnClickListener(null);
        viewHolder.f56472l.setOnClickListener(null);
        viewHolder.f56472l.setVisibility(8);
        viewHolder.f56473m.setOnClickListener(null);
        viewHolder.f56473m.setVisibility(8);
        m61429j(viewHolder);
        viewHolder.f56474n.setVisibility(8);
    }

    /* renamed from: g */
    public final void m61426g(CircleImageView ivAvatar, String imageUrl) {
        C26119y.m106942q(this.f56444a, imageUrl, ivAvatar, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: i */
    public void m61428i(g listener) {
        this.f56446c = listener;
    }

    /* renamed from: k */
    public void m61430k(View view, boolean b11) {
        if (ViewSwipeListItem.class.isInstance(view)) {
            ((ViewSwipeListItem) view).setSlideable(b11);
        }
    }

    /* renamed from: f */
    public void m61425f(String uId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, uId + "");
        if (!Activity.class.isInstance(this.f56444a)) {
            intentM101055b.addFlags(268435456);
        }
        getContext().startActivity(intentM101055b);
    }

    /* renamed from: h */
    public final void m61427h(final GroupMember groupMember, final boolean alreadyFriend, f viewHolder) {
        String string;
        int i11;
        int i12;
        if (C26117w.m106852d(groupMember.getUid(), AccountManager.m97946E().m97969F().getUid())) {
            viewHolder.f56470j.setVisibility(8);
            return;
        }
        if (alreadyFriend) {
            string = this.f56444a.getString(C8207R.string.pcenter_message_addfirend_Added);
            i11 = C8207R.drawable.gray_btn_border_top5_left7;
            i12 = C8207R.color.account_gray;
        } else {
            string = this.f56444a.getString(C8207R.string.pcenter_message_addfirend_addFriend);
            i11 = C8207R.drawable.blue_btn_border_top5_left7;
            i12 = C8207R.color.user_change_btn;
        }
        viewHolder.f56470j.setText(string);
        viewHolder.f56470j.setTextColor(this.f56444a.getResources().getColor(i12));
        viewHolder.f56470j.setBackgroundResource(i11);
        viewHolder.f56470j.setOnClickListener(new e(alreadyFriend, groupMember));
        viewHolder.f56470j.setVisibility(0);
    }

    public C15913p0(Context context, List<GroupMember> objects, GroupAuth groupAuth, List<UserFlower> userFlowers) {
        this(context, objects, groupAuth);
        this.f56449f = userFlowers;
    }
}
