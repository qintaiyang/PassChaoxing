package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.LastTopic;
import com.chaoxing.mobile.group.widget.BadgeView;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.mobile.group.widget.GroupHead;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.document.SpeechInfo;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.ViewSwipeListItem;
import com.huawei.hms.framework.common.ExceptionCode;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import l30.C37317b;
import ml.C37773j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.g2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15874g2 extends BaseAdapter {

    /* renamed from: a */
    public final int f56002a;

    /* renamed from: b */
    public final int f56003b;

    /* renamed from: c */
    public final int f56004c;

    /* renamed from: d */
    public final int f56005d;

    /* renamed from: e */
    public final int f56006e;

    /* renamed from: f */
    public final int f56007f;

    /* renamed from: g */
    public List<Group> f56008g;

    /* renamed from: h */
    public List<Group> f56009h;

    /* renamed from: i */
    public List<GroupFolder> f56010i;

    /* renamed from: j */
    public Context f56011j;

    /* renamed from: k */
    public h f56012k;

    /* renamed from: l */
    public g f56013l;

    /* renamed from: m */
    public boolean f56014m;

    /* renamed from: n */
    public boolean f56015n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g2$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56016a;

        /* renamed from: b */
        public final /* synthetic */ Group f56017b;

        public a(final int val$position, final Group val$info) {
            this.f56016a = val$position;
            this.f56017b = val$info;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C15874g2.this.f56013l != null) {
                C15874g2.this.f56013l.m61277a(this.f56016a, this.f56017b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g2$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56019a;

        public b(final int val$position) {
            this.f56019a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15874g2.this.f56013l != null) {
                g gVar = C15874g2.this.f56013l;
                int i11 = this.f56019a;
                gVar.m61281e(i11, C15874g2.this.getItem(i11));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g2$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56021a;

        public c(final int val$position) {
            this.f56021a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15874g2.this.f56013l != null) {
                g gVar = C15874g2.this.f56013l;
                int i11 = this.f56021a;
                gVar.m61279c(i11, C15874g2.this.getItem(i11));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g2$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56023a;

        public d(final int val$position) {
            this.f56023a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15874g2.this.f56013l != null) {
                g gVar = C15874g2.this.f56013l;
                int i11 = this.f56023a;
                gVar.m61280d(i11, C15874g2.this.getItem(i11));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g2$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f56025a;

        public e(final Group val$info) {
            this.f56025a = val$info;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15874g2.this.f56012k != null) {
                C15874g2.this.f56012k.m61282y(this.f56025a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g2$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f56027a;

        /* renamed from: b */
        public final /* synthetic */ boolean f56028b;

        public f(final Group val$info, final boolean val$isExist) {
            this.f56027a = val$info;
            this.f56028b = val$isExist;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15874g2.this.f56013l != null) {
                C15874g2.this.f56013l.m61278b(this.f56027a, !this.f56028b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.g2$g */
    public interface g {
        /* renamed from: a */
        void m61277a(int position, Group item);

        /* renamed from: b */
        void m61278b(Group item, boolean isSub);

        /* renamed from: c */
        void m61279c(int position, Object item);

        /* renamed from: d */
        void m61280d(int position, Object item);

        /* renamed from: e */
        void m61281e(int position, Object item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.g2$h */
    public interface h {
        /* renamed from: y */
        void m61282y(Group groupInfo);
    }

    public C15874g2(ArrayList<Group> dirGroups, Context context) {
        this(new ArrayList(), dirGroups, new ArrayList(), context);
        this.f56015n = true;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: p */
    public final void m61266p(Group info, i vHolder, boolean isJoined) {
        if (isJoined) {
            vHolder.f56040k.setText("");
            vHolder.f56040k.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.group_state_joined, 0, 0, 0);
        } else {
            vHolder.f56040k.setText("");
            if (info.getIsCheck() == 1 && info.getCheck() == 0) {
                vHolder.f56040k.setText("等待验证");
                vHolder.f56040k.setTextColor(Color.parseColor("#FF666666"));
                vHolder.f56040k.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            } else {
                vHolder.f56040k.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.group_state_unjoin, 0, 0, 0);
            }
        }
        vHolder.f56040k.setEnabled(!isJoined);
        vHolder.f56040k.setVisibility(0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.g2$i */
    public static class i {

        /* renamed from: a */
        public LinearLayout f56030a;

        /* renamed from: b */
        public RelativeLayout f56031b;

        /* renamed from: c */
        public RelativeLayout f56032c;

        /* renamed from: d */
        public RelativeLayout f56033d;

        /* renamed from: e */
        public TextView f56034e;

        /* renamed from: f */
        public FrameLayout f56035f;

        /* renamed from: g */
        public GroupHead f56036g;

        /* renamed from: h */
        public TextView f56037h;

        /* renamed from: i */
        public TextView f56038i;

        /* renamed from: j */
        public TextView f56039j;

        /* renamed from: k */
        public Button f56040k;

        /* renamed from: l */
        public TextView f56041l;

        /* renamed from: m */
        public BadgeView f56042m;

        /* renamed from: n */
        public BadgeView f56043n;

        /* renamed from: o */
        public ImageView f56044o;

        /* renamed from: p */
        public TextView f56045p;

        /* renamed from: q */
        public TextView f56046q;

        /* renamed from: r */
        public TextView f56047r;

        /* renamed from: s */
        public TextView f56048s;

        /* renamed from: t */
        public GroupHead f56049t;

        /* renamed from: u */
        public TextView f56050u;

        /* renamed from: v */
        public TextView f56051v;

        /* renamed from: w */
        public Button f56052w;

        /* renamed from: x */
        public ImageView f56053x;

        public i(View convertView) {
            this.f56030a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            this.f56031b = (RelativeLayout) convertView.findViewById(C8207R.id.rlMyGroup);
            this.f56032c = (RelativeLayout) convertView.findViewById(C8207R.id.rlRecommend);
            this.f56033d = (RelativeLayout) convertView.findViewById(C8207R.id.rlFolder);
            this.f56034e = (TextView) convertView.findViewById(C8207R.id.tvCategory);
            this.f56036g = (GroupHead) convertView.findViewById(C8207R.id.imageView);
            this.f56037h = (TextView) convertView.findViewById(C8207R.id.tvName);
            this.f56038i = (TextView) convertView.findViewById(C8207R.id.tvContent);
            this.f56039j = (TextView) convertView.findViewById(C8207R.id.tvFolderName);
            this.f56040k = (Button) convertView.findViewById(C8207R.id.btnJoin);
            this.f56041l = (TextView) convertView.findViewById(C8207R.id.tvTime);
            this.f56044o = (CircleImageView) convertView.findViewById(C8207R.id.ivFolderLogo);
            BadgeView badgeView = new BadgeView(convertView.getContext());
            this.f56042m = badgeView;
            badgeView.setTargetView(this.f56036g);
            BadgeView badgeView2 = new BadgeView(convertView.getContext());
            this.f56043n = badgeView2;
            badgeView2.setTargetView(this.f56044o);
            this.f56047r = (TextView) convertView.findViewById(C8207R.id.tvDelete);
            this.f56046q = (TextView) convertView.findViewById(C8207R.id.tvMove);
            this.f56045p = (TextView) convertView.findViewById(C8207R.id.tvStick);
            this.f56048s = (TextView) convertView.findViewById(C8207R.id.tvTag);
            this.f56049t = (GroupHead) convertView.findViewById(C8207R.id.viewRecommendAvatar);
            this.f56050u = (TextView) convertView.findViewById(C8207R.id.tvGroupName);
            this.f56051v = (TextView) convertView.findViewById(C8207R.id.tvOverview);
            this.f56052w = (Button) convertView.findViewById(C8207R.id.btnJoinGroup);
            this.f56053x = (ImageView) convertView.findViewById(C8207R.id.ibtnAdd);
        }
    }

    /* renamed from: c */
    public final String m61253c(String value) {
        try {
            return URLDecoder.decode(value + "", "UTF-8");
        } catch (Exception e11) {
            e11.printStackTrace();
            return value;
        }
    }

    /* renamed from: d */
    public final String m61254d(int count) {
        if (count < 1000) {
            return count + "";
        }
        if (count < 10000) {
            return (count / 1000) + "k";
        }
        if (count < 10000000) {
            return (count / 10000) + SpeechInfo.WORD;
        }
        return (count / ExceptionCode.CRASH_EXCEPTION) + "kw";
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f56010i.size() + this.f56008g.size() + this.f56009h.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return position < this.f56010i.size() ? this.f56010i.get(position) : position < this.f56010i.size() + this.f56008g.size() ? this.f56008g.get(position - this.f56010i.size()) : this.f56009h.get((position - this.f56010i.size()) - this.f56008g.size());
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (position < this.f56010i.size()) {
            return 0;
        }
        return position < this.f56010i.size() + this.f56008g.size() ? 1 : 2;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        i iVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f56011j).inflate(C8207R.layout.my_group_item, (ViewGroup) null);
            iVar = new i(convertView);
            convertView.setTag(iVar);
        } else {
            iVar = (i) convertView.getTag();
        }
        int itemViewType = getItemViewType(position);
        if (itemViewType == 0) {
            m61260j(position, convertView, iVar);
        } else if (itemViewType == 1) {
            m61261k(position - this.f56010i.size(), convertView, iVar);
        } else if (itemViewType == 2) {
            m61262l((position - this.f56010i.size()) - this.f56008g.size(), convertView, iVar);
        }
        m61268r(position, iVar);
        return convertView;
    }

    /* renamed from: j */
    public final void m61260j(int position, View convertView, i vHolder) {
        ((ViewSwipeListItem) convertView).setSlideable(this.f56014m);
        vHolder.f56031b.setVisibility(8);
        vHolder.f56032c.setVisibility(8);
        vHolder.f56034e.setVisibility(8);
        vHolder.f56033d.setVisibility(0);
        vHolder.f56039j.setText(this.f56010i.get(position).getName());
        m61263m(vHolder);
        if (this.f56010i.get(position).getUnReadMsgCount() <= 0) {
            vHolder.f56043n.setVisibility(8);
        } else {
            vHolder.f56043n.setText("");
            vHolder.f56043n.setVisibility(0);
        }
    }

    /* renamed from: k */
    public final void m61261k(final int position, View convertView, i vHolder) {
        Group group = this.f56008g.get(position);
        ((ViewSwipeListItem) convertView).setSlideable(this.f56014m);
        vHolder.f56033d.setVisibility(8);
        vHolder.f56034e.setVisibility(8);
        vHolder.f56032c.setVisibility(8);
        vHolder.f56034e.setText("");
        vHolder.f56031b.setVisibility(0);
        if (group != null) {
            m61264n(vHolder, group);
            m61276z(vHolder, group);
            m61270t(vHolder, group);
            vHolder.f56037h.setText(group.getName());
            m61267q(vHolder, group);
            if (group.getLogo_img() == null) {
                vHolder.f56036g.setPhotoList(group.getPhotoList());
            } else {
                vHolder.f56036g.setUrl(group.getLogo_img().getLitimg());
            }
        }
    }

    /* renamed from: l */
    public final void m61262l(final int position, View convertView, i vHolder) {
        vHolder.f56033d.setVisibility(8);
        vHolder.f56031b.setVisibility(8);
        ((ViewSwipeListItem) convertView).setSlideable(false);
        Group group = this.f56009h.get(position);
        if (group.getSource() == -1) {
            vHolder.f56032c.setVisibility(8);
            vHolder.f56034e.setVisibility(0);
            vHolder.f56034e.setText(group.getName());
            return;
        }
        if (group.getSource() == 1) {
            vHolder.f56034e.setVisibility(8);
            vHolder.f56034e.setText("");
            vHolder.f56032c.setVisibility(0);
            if (group.getLogo_img() == null) {
                vHolder.f56049t.setPhotoList(group.getPhotoList());
            } else {
                vHolder.f56049t.setUrl(group.getLogo_img().getLitimg());
            }
            vHolder.f56050u.setText(group.getName());
            vHolder.f56051v.setText(group.getCreateRealName() + ", " + group.getMem_count() + "人 " + group.getTopic_Count() + "话题");
            vHolder.f56040k.setTextColor(Color.parseColor("#FF333333"));
            vHolder.f56052w.setTextColor(Color.parseColor("#FF0099FF"));
            if (group.getJoinState() == 1) {
                vHolder.f56052w.setText("");
                vHolder.f56052w.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.group_state_joined, 0, 0, 0);
                vHolder.f56052w.setOnClickListener(null);
                return;
            }
            vHolder.f56052w.setText("");
            if (group.getIsCheck() == 1 && group.getCheck() == 0) {
                vHolder.f56052w.setText("等待验证");
                vHolder.f56052w.setTextColor(Color.parseColor("#FF666666"));
                vHolder.f56052w.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            } else {
                vHolder.f56052w.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.group_state_unjoin, 0, 0, 0);
            }
            vHolder.f56052w.setOnClickListener(new a(position, group));
        }
    }

    /* renamed from: m */
    public final void m61263m(i vHolder) {
        vHolder.f56045p.setVisibility(8);
        vHolder.f56046q.setText("编辑");
        vHolder.f56046q.setVisibility(0);
        TextView textView = vHolder.f56046q;
        int i11 = this.f56003b;
        textView.setPadding(i11, 0, i11, 0);
        int i12 = (this.f56003b * 2) + (this.f56002a * 2);
        vHolder.f56047r.setText("删除");
        vHolder.f56047r.setVisibility(0);
        TextView textView2 = vHolder.f56047r;
        int i13 = this.f56003b;
        textView2.setPadding(i13, 0, i13, 0);
        int i14 = i12 + (this.f56003b * 2) + (this.f56002a * 2);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vHolder.f56030a.getLayoutParams();
        marginLayoutParams.rightMargin = -i14;
        vHolder.f56030a.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: n */
    public final void m61264n(i vHolder, Group info) {
        int i11;
        int i12;
        int i13;
        if (this.f56012k != null) {
            return;
        }
        if (info.getGroupAuth() == null || info.getGroupAuth().getQuit() != 1) {
            vHolder.f56047r.setVisibility(8);
            i11 = 0;
        } else {
            if (info.getGroupAuth() == null || info.getGroupAuth().getDismiss() != 1) {
                vHolder.f56047r.setText("退出");
            } else {
                vHolder.f56047r.setText("解散");
            }
            i11 = (this.f56003b * 2) + (this.f56002a * 2);
            vHolder.f56047r.setVisibility(0);
        }
        if (this.f56015n) {
            vHolder.f56045p.setVisibility(8);
        } else {
            vHolder.f56045p.setVisibility(0);
            if (info.getTop() == 0) {
                vHolder.f56045p.setText(this.f56011j.getString(C8207R.string.grouplist_Top));
                TextView textView = vHolder.f56045p;
                int i14 = this.f56003b;
                textView.setPadding(i14, 0, i14, 0);
                i12 = this.f56003b * 2;
                i13 = this.f56002a * 2;
            } else {
                vHolder.f56045p.setText(this.f56011j.getString(C8207R.string.grouplist_Unpin));
                TextView textView2 = vHolder.f56045p;
                int i15 = this.f56004c;
                textView2.setPadding(i15, 0, i15, 0);
                i12 = this.f56004c * 2;
                i13 = this.f56002a * 4;
            }
            i11 += i12 + i13;
        }
        if (m61265o()) {
            vHolder.f56046q.setVisibility(0);
            vHolder.f56046q.setText(this.f56011j.getString(C8207R.string.common_move));
            TextView textView3 = vHolder.f56046q;
            int i16 = this.f56003b;
            textView3.setPadding(i16, 0, i16, 0);
            i11 += (this.f56003b * 2) + (this.f56002a * 2);
        } else {
            vHolder.f56046q.setVisibility(8);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vHolder.f56030a.getLayoutParams();
        marginLayoutParams.rightMargin = -i11;
        vHolder.f56030a.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: o */
    public final boolean m61265o() {
        return this.f56015n || this.f56010i.size() > 0;
    }

    /* renamed from: q */
    public void m61267q(i vHolder, final Group info) {
        if (this.f56012k != null) {
            vHolder.f56042m.setVisibility(8);
        } else if (info.getGroupUnReadMsgCount() <= 0) {
            vHolder.f56042m.setVisibility(8);
        } else {
            vHolder.f56042m.setText("");
            vHolder.f56042m.setVisibility(0);
        }
    }

    /* renamed from: r */
    public final void m61268r(final int position, i vHolder) {
        TextView textView = vHolder.f56047r;
        if (textView != null) {
            textView.setOnClickListener(new b(position));
        }
        vHolder.f56045p.setOnClickListener(new c(position));
        vHolder.f56046q.setOnClickListener(new d(position));
    }

    /* renamed from: s */
    public void m61269s(boolean isCanSlidLeft) {
        this.f56014m = isCanSlidLeft;
    }

    /* renamed from: t */
    public void m61270t(i vHolder, Group info) {
        vHolder.f56038i.setVisibility(0);
        if (this.f56012k == null) {
            m61271u(vHolder, info);
        } else {
            m61272v(vHolder, info);
        }
    }

    /* renamed from: v */
    public final void m61272v(i vHolder, Group info) {
        StringBuilder sb2 = new StringBuilder(20);
        if (!C26117w.m106867s(info.getCreateRealName())) {
            sb2.append(info.getCreateRealName() + "，");
        }
        sb2.append(m61254d(info.getMem_count()));
        sb2.append("人\t\t");
        sb2.append(m61254d(info.getTopic_Count()));
        sb2.append("话题");
        vHolder.f56038i.setText(sb2.toString());
    }

    /* renamed from: w */
    public void m61273w(g itemListener) {
        this.f56013l = itemListener;
    }

    /* renamed from: x */
    public void m61274x(h listener) {
        this.f56012k = listener;
    }

    /* renamed from: z */
    public void m61276z(i vHolder, final Group info) {
        if (this.f56012k != null) {
            vHolder.f56040k.setVisibility(0);
            vHolder.f56041l.setVisibility(8);
            vHolder.f56053x.setVisibility(0);
            if (info.getStatus_join() == 1) {
                m61266p(info, vHolder, true);
            } else if (info.getStatus_join() == 1 || info.getGroupAuth() == null || info.getGroupAuth().getJoin() == 1) {
                m61266p(info, vHolder, false);
                if (info.getStatus_join() < 0) {
                    vHolder.f56040k.setVisibility(8);
                }
            } else {
                vHolder.f56040k.setVisibility(8);
            }
            vHolder.f56040k.setOnClickListener(new e(info));
        } else {
            vHolder.f56040k.setVisibility(8);
            boolean zM155416p = C37773j.m155402w(this.f56011j).m155416p(AccountManager.m97946E().m97969F().getUid(), "100000013", info.getBbsid());
            if (zM155416p) {
                vHolder.f56053x.setImageResource(C8207R.drawable.channel_btn_unadd);
            } else {
                vHolder.f56053x.setImageResource(C8207R.drawable.channel_btn_add);
            }
            vHolder.f56053x.setOnClickListener(new f(info, zM155416p));
            if (info.getLastUpdateTime() > 0) {
                vHolder.f56041l.setVisibility(0);
                vHolder.f56041l.setText(m61258h(info.getLastUpdateTime()));
            } else {
                vHolder.f56041l.setVisibility(8);
            }
        }
        vHolder.f56053x.setVisibility(8);
    }

    public C15874g2(List<GroupFolder> groupFolders, List<Group> groups, List<Group> recommend, Context mContext) {
        this.f56005d = 0;
        this.f56006e = 1;
        this.f56007f = 2;
        this.f56014m = true;
        this.f56010i = groupFolders;
        this.f56008g = groups;
        this.f56009h = recommend;
        this.f56011j = mContext;
        this.f56015n = false;
        this.f56002a = (int) C6514d.m23595d(mContext, 16.0f);
        this.f56003b = (int) C6514d.m23592a(mContext, 18.0f);
        this.f56004c = (int) C6514d.m23592a(mContext, 12.0f);
    }

    /* renamed from: e */
    public final long m61255e() {
        return m61256f() * 24;
    }

    /* renamed from: f */
    public final long m61256f() {
        return m61257g() * 60;
    }

    /* renamed from: g */
    public final long m61257g() {
        return 60000L;
    }

    /* renamed from: h */
    public final String m61258h(long lastUpdateTime) {
        long jCurrentTimeMillis = System.currentTimeMillis() - lastUpdateTime;
        if (jCurrentTimeMillis < m61257g()) {
            return this.f56011j.getString(C8207R.string.pcenter_replyme_Justnow);
        }
        if (jCurrentTimeMillis < m61256f()) {
            return (jCurrentTimeMillis / m61257g()) + this.f56011j.getString(C8207R.string.pcenter_replyme_minutesago);
        }
        if (jCurrentTimeMillis < m61255e()) {
            return (jCurrentTimeMillis / m61256f()) + this.f56011j.getString(C8207R.string.pcenter_replyme_hoursago);
        }
        if (jCurrentTimeMillis < m61259i()) {
            return this.f56011j.getString(C8207R.string.pcenter_replyme_yestoday);
        }
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        calendar.setTimeInMillis(lastUpdateTime);
        if (i11 == calendar.get(1)) {
            return new SimpleDateFormat(C17202j.f61500e).format(new Date(lastUpdateTime)).toString();
        }
        return new SimpleDateFormat(C37317b.f137893b).format(new Date(lastUpdateTime)).toString();
    }

    /* renamed from: i */
    public final long m61259i() {
        return m61255e() * 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        if ((getItem(position) instanceof Group) && ((Group) getItem(position)).getSource() == -1) {
            return false;
        }
        return super.isEnabled(position);
    }

    /* renamed from: u */
    public final void m61271u(i vHolder, Group info) {
        String str;
        String topicContent;
        LastTopic lastTopic = info.getLastTopic();
        if (lastTopic == null || C26117w.m106867s(lastTopic.getCreaterName())) {
            str = "";
        } else {
            str = "" + lastTopic.getCreaterName() + "：";
        }
        if (lastTopic == null) {
            topicContent = "";
        } else if (!C26117w.m106867s(lastTopic.getTopicTitle())) {
            topicContent = lastTopic.getTopicTitle();
        } else if (!C26117w.m106867s(lastTopic.getTopicContent())) {
            topicContent = lastTopic.getTopicContent();
        } else {
            topicContent = "[图片]";
        }
        if (!C26117w.m106867s(topicContent)) {
            vHolder.f56038i.setText(str + topicContent);
        } else {
            vHolder.f56038i.setText("");
        }
        if (info.getTop() == 1) {
            vHolder.f56048s.setVisibility(0);
        } else {
            vHolder.f56048s.setVisibility(8);
        }
    }

    /* renamed from: y */
    public void m61275y(Group info, View view, int statue) {
        if (view.getTag() instanceof i) {
            i iVar = (i) view.getTag();
            if (statue == -1) {
                m61266p(info, iVar, false);
            } else if (statue == 0) {
                m61266p(info, iVar, true);
            } else {
                iVar.f56040k.setVisibility(8);
            }
        }
    }
}
