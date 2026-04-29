package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.group.UserTitle;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.manager.C24183b;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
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
/* renamed from: com.chaoxing.mobile.group.ui.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15917q0 extends ArrayAdapter<GroupMember> {

    /* renamed from: j */
    public static int f56483j = C8207R.layout.item_group_member;

    /* renamed from: a */
    public Context f56484a;

    /* renamed from: b */
    public C25836a f56485b;

    /* renamed from: c */
    public LayoutInflater f56486c;

    /* renamed from: d */
    public GroupAuth f56487d;

    /* renamed from: e */
    public Group f56488e;

    /* renamed from: f */
    public C24207u f56489f;

    /* renamed from: g */
    public g f56490g;

    /* renamed from: h */
    public boolean f56491h;

    /* renamed from: i */
    public C24183b f56492i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f56493a;

        public a(final GroupMember val$member) {
            this.f56493a = val$member;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15917q0.this.f56490g.mo58289c(this.f56493a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f56495a;

        public b(final GroupMember val$member) {
            this.f56495a = val$member;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15917q0.this.f56490g.mo58293g(this.f56495a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f56497a;

        public c(final GroupMember val$member) {
            this.f56497a = val$member;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15917q0.this.f56490g.mo58294h(this.f56497a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f56499a;

        public d(final GroupMember val$member) {
            this.f56499a = val$member;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15917q0.this.f56490g != null) {
                C15917q0.this.f56490g.mo58291e(this.f56499a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q0$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f56501a;

        public e(final GroupMember val$member) {
            this.f56501a = val$member;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15917q0.this.f56490g != null) {
                C15917q0.this.f56490g.mo58290d(this.f56501a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q0$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f56503a;

        public f(final GroupMember val$member) {
            this.f56503a = val$member;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15917q0.this.f56490g != null) {
                C15917q0.this.f56490g.mo58292f(this.f56503a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.q0$g */
    public interface g {
        /* renamed from: b */
        void mo58288b();

        /* renamed from: c */
        void mo58289c(GroupMember member);

        /* renamed from: d */
        void mo58290d(GroupMember member);

        /* renamed from: e */
        void mo58291e(GroupMember member);

        /* renamed from: f */
        void mo58292f(GroupMember member);

        /* renamed from: g */
        void mo58293g(GroupMember member);

        /* renamed from: h */
        void mo58294h(GroupMember member);

        /* renamed from: i */
        UserFlower mo58295i(GroupMember member);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.q0$h */
    public static class h {

        /* renamed from: a */
        public LinearLayout f56505a;

        /* renamed from: b */
        public RelativeLayout f56506b;

        /* renamed from: c */
        public TextView f56507c;

        /* renamed from: d */
        public TextView f56508d;

        /* renamed from: e */
        public RelativeLayout f56509e;

        /* renamed from: f */
        public CircleImageView f56510f;

        /* renamed from: g */
        public TextView f56511g;

        /* renamed from: h */
        public TextView f56512h;

        /* renamed from: i */
        public TextView f56513i;

        /* renamed from: j */
        public TextView f56514j;

        /* renamed from: k */
        public LinearLayout f56515k;

        /* renamed from: l */
        public TextView f56516l;

        /* renamed from: m */
        public TextView f56517m;

        /* renamed from: n */
        public TextView f56518n;

        /* renamed from: o */
        public StatisUserDataView f56519o;

        /* renamed from: p */
        public TextView f56520p;

        /* renamed from: q */
        public TextView f56521q;

        /* renamed from: r */
        public ImageView f56522r;

        /* renamed from: s */
        public ImageView f56523s;
    }

    /* renamed from: j */
    public final void m61457j(h viewHolder) {
        viewHolder.f56515k.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewHolder.f56515k.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewHolder.f56505a.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        viewHolder.f56505a.setLayoutParams(marginLayoutParams);
    }

    public C15917q0(Context context, List<GroupMember> objects, GroupAuth groupAuth) {
        super(context, f56483j, objects);
        this.f56485b = C25836a.m105597h();
        this.f56491h = true;
        this.f56484a = context;
        this.f56486c = LayoutInflater.from(context);
        this.f56487d = groupAuth;
        if (groupAuth == null) {
            this.f56487d = new GroupAuth();
        }
        this.f56489f = C24207u.m98746M(context);
    }

    /* renamed from: b */
    public final String m61449b(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: c */
    public final void m61450c(h viewHolder) {
        viewHolder.f56506b.setVisibility(8);
        viewHolder.f56509e.setVisibility(8);
        viewHolder.f56510f.setImageResource(C25727R.drawable.icon_user_head_portrait);
        viewHolder.f56512h.setText("");
        viewHolder.f56512h.setVisibility(8);
        viewHolder.f56514j.setVisibility(8);
        viewHolder.f56514j.setOnClickListener(null);
        viewHolder.f56516l.setOnClickListener(null);
        viewHolder.f56516l.setVisibility(8);
        viewHolder.f56517m.setOnClickListener(null);
        viewHolder.f56517m.setVisibility(8);
        viewHolder.f56518n.setOnClickListener(null);
        viewHolder.f56518n.setVisibility(8);
        m61457j(viewHolder);
        viewHolder.f56519o.setVisibility(8);
        viewHolder.f56508d.setVisibility(8);
    }

    /* renamed from: d */
    public void m61451d(C24183b mFollowStatusManager) {
        this.f56492i = mFollowStatusManager;
    }

    /* renamed from: f */
    public void m61453f(Group group) {
        this.f56488e = group;
        if (group == null) {
            this.f56488e = new Group();
        }
    }

    /* renamed from: g */
    public void m61454g(GroupAuth groupAuth) {
        this.f56487d = groupAuth;
        if (groupAuth == null) {
            this.f56487d = new GroupAuth();
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        h hVar;
        if (convertView == null) {
            convertView = this.f56486c.inflate(f56483j, (ViewGroup) null);
            hVar = new h();
            hVar.f56505a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            hVar.f56506b = (RelativeLayout) convertView.findViewById(C8207R.id.rlCategory);
            hVar.f56507c = (TextView) convertView.findViewById(C8207R.id.tvCategory);
            hVar.f56508d = (TextView) convertView.findViewById(C8207R.id.tvTopicCount);
            hVar.f56509e = (RelativeLayout) convertView.findViewById(C8207R.id.rlMember);
            hVar.f56510f = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            hVar.f56511g = (TextView) convertView.findViewById(C8207R.id.tvMemberName);
            hVar.f56512h = (TextView) convertView.findViewById(C8207R.id.tvMemberTag);
            hVar.f56513i = (TextView) convertView.findViewById(C8207R.id.tvUnit);
            hVar.f56514j = (TextView) convertView.findViewById(C8207R.id.tvAddFriend);
            hVar.f56515k = (LinearLayout) convertView.findViewById(C8207R.id.rlOperationPanel);
            hVar.f56516l = (TextView) convertView.findViewById(C8207R.id.btnRight_1);
            hVar.f56517m = (TextView) convertView.findViewById(C8207R.id.btnRight);
            hVar.f56518n = (TextView) convertView.findViewById(C8207R.id.btnRight2);
            hVar.f56519o = (StatisUserDataView) convertView.findViewById(C8207R.id.statisDataView);
            hVar.f56520p = (TextView) convertView.findViewById(C8207R.id.tvJoinTime);
            hVar.f56521q = (TextView) convertView.findViewById(C8207R.id.tvAttentionMe);
            hVar.f56522r = (ImageView) convertView.findViewById(C8207R.id.userTitle);
            hVar.f56523s = (ImageView) convertView.findViewById(C8207R.id.userTitles);
            convertView.setTag(hVar);
        } else {
            hVar = (h) convertView.getTag();
        }
        GroupMember groupMember = (GroupMember) getItem(position);
        m61450c(hVar);
        C26119y.m106942q(this.f56484a, groupMember.getPic(), hVar.f56510f, C25727R.drawable.icon_user_head_portrait);
        if (groupMember.getMemberType() == 1) {
            hVar.f56507c.setText(groupMember.getName());
            hVar.f56506b.setVisibility(0);
            m61458k(convertView, false);
            return convertView;
        }
        if (groupMember.getMemberType() == 2) {
            String name = groupMember.getName();
            if (C26117w.m106867s(name)) {
                if (!C26117w.m106867s(groupMember.getTopicCount())) {
                    name = groupMember.getTopicCount();
                }
            } else if (!C26117w.m106867s(groupMember.getTopicCount())) {
                name = name + "," + groupMember.getTopicCount();
            }
            hVar.f56507c.setText(name);
            hVar.f56508d.setVisibility(8);
            hVar.f56506b.setVisibility(0);
            m61458k(convertView, false);
            return convertView;
        }
        C24207u c24207u = this.f56489f;
        if (c24207u != null) {
            String strM98814a0 = c24207u.m98814a0(groupMember.getUid());
            if (C26117w.m106867s(strM98814a0)) {
                hVar.f56511g.setText(groupMember.getName());
            } else {
                hVar.f56511g.setText(strM98814a0);
            }
        } else {
            hVar.f56511g.setText(groupMember.getName());
        }
        if (C26117w.m106867s(groupMember.getSchoolname())) {
            hVar.f56513i.setVisibility(8);
        } else {
            hVar.f56513i.setVisibility(8);
        }
        hVar.f56520p.setText(m61449b(groupMember.getJoinTime()));
        if (groupMember.getManager() == 5) {
            hVar.f56512h.setText(this.f56484a.getString(C8207R.string.topiclist_code_Owner));
            hVar.f56512h.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff);
            hVar.f56512h.setVisibility(0);
        } else if (groupMember.getManager() == 1) {
            hVar.f56512h.setText(this.f56484a.getString(C8207R.string.topiclist_code_Admin));
            hVar.f56512h.setBackgroundResource(C8207R.drawable.bg_circular_bead_ffecab2e);
            hVar.f56512h.setVisibility(0);
        }
        m61462o(hVar, convertView, groupMember);
        m61459l(hVar, groupMember);
        hVar.f56509e.setVisibility(0);
        m61461n(hVar, groupMember);
        return convertView;
    }

    /* renamed from: h */
    public void m61455h(g onOptionListener) {
        this.f56490g = onOptionListener;
    }

    /* renamed from: i */
    public void m61456i(boolean slidable) {
        this.f56491h = slidable;
    }

    /* renamed from: k */
    public void m61458k(View view, boolean b11) {
        if (ViewSwipeListItem.class.isInstance(view)) {
            ((ViewSwipeListItem) view).setSlideable(b11);
        }
    }

    /* renamed from: l */
    public final void m61459l(h viewHolder, GroupMember member) {
        viewHolder.f56519o.setVisibility(8);
    }

    /* renamed from: n */
    public final void m61461n(h holder, final GroupMember item) {
        if (item == null || item.getUserTitles() == null) {
            holder.f56522r.setVisibility(8);
            holder.f56523s.setVisibility(8);
            return;
        }
        List<UserTitle> userTitles = item.getUserTitles();
        if (userTitles.size() == 1) {
            m61460m(holder.f56522r, userTitles.get(0));
        } else if (userTitles.size() > 1) {
            m61460m(holder.f56522r, userTitles.get(0));
            m61460m(holder.f56523s, userTitles.get(1));
        }
    }

    /* renamed from: e */
    public final void m61452e(h viewHolder, final GroupMember member, final int followStatus) {
        if (C26117w.m106852d(member.getUid(), AccountManager.m97946E().m97969F().getUid())) {
            viewHolder.f56514j.setVisibility(8);
            return;
        }
        viewHolder.f56521q.setVisibility(8);
        int iM98819g0 = this.f56489f.m98819g0(member.getUid());
        if (iM98819g0 != 0) {
            if (iM98819g0 == 1) {
                viewHolder.f56514j.setText(this.f56484a.getString(C8207R.string.pcenter_message_addfirend_Added));
            } else {
                viewHolder.f56514j.setText(this.f56484a.getString(C8207R.string.persioninfo_added_friend));
            }
            viewHolder.f56514j.setTextColor(this.f56484a.getResources().getColor(C8207R.color.color_cccccc));
            viewHolder.f56514j.setBackgroundResource(C8207R.drawable.gray_btn_border_top5);
            viewHolder.f56514j.setOnClickListener(new a(member));
        } else {
            viewHolder.f56514j.setText(this.f56484a.getString(C8207R.string.pcenter_message_addfirend_addFriend));
            viewHolder.f56514j.setTextColor(this.f56484a.getResources().getColor(C8207R.color.user_change_btn));
            viewHolder.f56514j.setBackgroundResource(C8207R.drawable.blue_btn_border_top5);
            viewHolder.f56514j.setOnClickListener(new b(member));
        }
        viewHolder.f56514j.setVisibility(0);
        if (followStatus == 1) {
            viewHolder.f56521q.setVisibility(0);
        } else {
            viewHolder.f56521q.setVisibility(8);
        }
    }

    /* renamed from: m */
    public final void m61460m(ImageView view, UserTitle userTitle) {
        if (!C26117w.m106867s(userTitle.getLogo())) {
            view.setVisibility(0);
            if (userTitle.getHeight() > 0 && userTitle.getWidth() > 0) {
                int width = (int) ((userTitle.getWidth() / userTitle.getHeight()) * C6514d.m23592a(this.f56484a, 18.0f));
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = width;
                view.setLayoutParams(layoutParams);
                C26119y.m106942q(this.f56484a, userTitle.getLogo(), view, C25727R.drawable.icon_user_head_portrait);
                return;
            }
            view.setVisibility(8);
            return;
        }
        view.setVisibility(8);
    }

    /* renamed from: o */
    public final void m61462o(h viewHolder, View convertView, final GroupMember member) {
        if (!C26117w.m106852d(member.getUid(), AccountManager.m97946E().m97969F().getUid()) && this.f56491h) {
            if (this.f56487d.getAddManager() == 1) {
                if (member.getManager() == 0) {
                    viewHolder.f56517m.setText(this.f56484a.getString(C8207R.string.topiclist_code_Appoint));
                    viewHolder.f56517m.setOnClickListener(new c(member));
                    viewHolder.f56517m.setVisibility(0);
                    m61458k(convertView, true);
                } else if (member.getManager() == 1) {
                    viewHolder.f56517m.setText(this.f56484a.getString(C8207R.string.topiclist_code_DismissAppoint));
                    viewHolder.f56517m.setOnClickListener(new d(member));
                    viewHolder.f56517m.setVisibility(0);
                    m61458k(convertView, true);
                }
            }
            if (this.f56487d.getDelMem() == 1 && (member.getManager() == 0 || (member.getManager() == 1 && this.f56487d.getAddManager() == 1))) {
                viewHolder.f56518n.setOnClickListener(new e(member));
                viewHolder.f56518n.setVisibility(0);
                m61458k(convertView, true);
            }
            GroupAuth groupAuth = this.f56487d;
            if (groupAuth != null && groupAuth.getModifyName() == 1 && member.getManager() == 1) {
                viewHolder.f56516l.setOnClickListener(new f(member));
                m61458k(convertView, true);
                viewHolder.f56516l.setVisibility(0);
            }
            Group group = this.f56488e;
            if (group != null && group.getLimitSetUpCircleManager() == 1) {
                viewHolder.f56517m.setVisibility(8);
            }
            Group group2 = this.f56488e;
            if (group2 != null && group2.getLimitAddMember() == 1) {
                viewHolder.f56518n.setVisibility(8);
            }
            m61457j(viewHolder);
            return;
        }
        m61458k(convertView, false);
    }
}
