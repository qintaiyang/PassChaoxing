package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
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
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.group.widget.BadgeView;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.mobile.group.widget.GroupHead;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18562t extends BaseAdapter {

    /* renamed from: a */
    public final int f67207a;

    /* renamed from: b */
    public final int f67208b;

    /* renamed from: c */
    public List<Group> f67209c;

    /* renamed from: d */
    public List<Group> f67210d;

    /* renamed from: e */
    public List<GroupFolder> f67211e;

    /* renamed from: f */
    public Context f67212f;

    /* renamed from: g */
    public ArrayList<C18508f> f67213g;

    /* renamed from: h */
    public boolean f67214h;

    /* renamed from: i */
    public b f67215i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.t$a */
    public interface a {
        /* renamed from: y */
        void m72945y(Group groupInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.t$b */
    public interface b {
        /* renamed from: a */
        void m72946a(int start, int end);
    }

    public C18562t(ArrayList<Group> dirGroups, Context context) {
        this(new ArrayList(), dirGroups, new ArrayList(), context);
        this.f67214h = true;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.t$c */
    public static class c {

        /* renamed from: a */
        public LinearLayout f67216a;

        /* renamed from: b */
        public RelativeLayout f67217b;

        /* renamed from: c */
        public RelativeLayout f67218c;

        /* renamed from: d */
        public RelativeLayout f67219d;

        /* renamed from: e */
        public TextView f67220e;

        /* renamed from: f */
        public FrameLayout f67221f;

        /* renamed from: g */
        public GroupAvatar f67222g;

        /* renamed from: h */
        public TextView f67223h;

        /* renamed from: i */
        public TextView f67224i;

        /* renamed from: j */
        public TextView f67225j;

        /* renamed from: k */
        public Button f67226k;

        /* renamed from: l */
        public TextView f67227l;

        /* renamed from: m */
        public BadgeView f67228m;

        /* renamed from: n */
        public ImageView f67229n;

        /* renamed from: o */
        public TextView f67230o;

        /* renamed from: p */
        public TextView f67231p;

        /* renamed from: q */
        public TextView f67232q;

        /* renamed from: r */
        public TextView f67233r;

        /* renamed from: s */
        public GroupHead f67234s;

        /* renamed from: t */
        public TextView f67235t;

        /* renamed from: u */
        public TextView f67236u;

        /* renamed from: v */
        public Button f67237v;

        /* renamed from: w */
        public ImageView f67238w;

        public c(View convertView) {
            this.f67216a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            this.f67217b = (RelativeLayout) convertView.findViewById(C8207R.id.rlMyGroup);
            this.f67218c = (RelativeLayout) convertView.findViewById(C8207R.id.rlRecommend);
            this.f67219d = (RelativeLayout) convertView.findViewById(C8207R.id.rlFolder);
            this.f67220e = (TextView) convertView.findViewById(C8207R.id.tvCategory);
            this.f67222g = (GroupAvatar) convertView.findViewById(C8207R.id.iv_icon);
            this.f67223h = (TextView) convertView.findViewById(C8207R.id.tvName);
            this.f67224i = (TextView) convertView.findViewById(C8207R.id.tvContent);
            this.f67225j = (TextView) convertView.findViewById(C8207R.id.tvFolderName);
            this.f67226k = (Button) convertView.findViewById(C8207R.id.btnCount);
            this.f67227l = (TextView) convertView.findViewById(C8207R.id.tvTime);
            this.f67229n = (ImageView) convertView.findViewById(C8207R.id.ivFolderLogo);
            BadgeView badgeView = new BadgeView(convertView.getContext());
            this.f67228m = badgeView;
            badgeView.setTargetView(this.f67229n);
            this.f67232q = (TextView) convertView.findViewById(C8207R.id.tvDelete);
            this.f67231p = (TextView) convertView.findViewById(C8207R.id.tvMove);
            this.f67230o = (TextView) convertView.findViewById(C8207R.id.tvStick);
            this.f67233r = (TextView) convertView.findViewById(C8207R.id.tvTag);
            this.f67234s = (GroupHead) convertView.findViewById(C8207R.id.viewRecommendAvatar);
            this.f67235t = (TextView) convertView.findViewById(C8207R.id.tvGroupName);
            this.f67236u = (TextView) convertView.findViewById(C8207R.id.tvOverview);
            this.f67237v = (Button) convertView.findViewById(C8207R.id.btnJoinGroup);
            this.f67238w = (ImageView) convertView.findViewById(C8207R.id.ibtnAdd);
            convertView.findViewById(C8207R.id.red_circle).setVisibility(8);
            convertView.findViewById(C8207R.id.red_circle_head).setVisibility(8);
        }
    }

    /* renamed from: a */
    public final void m72937a(int start, int end) {
        this.f67215i.m72946a(start, end);
        C18508f c18508f = this.f67213g.get(start);
        C18508f c18508f2 = this.f67213g.get(end);
        if (c18508f.m72641c() == null) {
            if (c18508f2.m72641c() == null) {
                Group groupM72640b = c18508f.m72640b();
                c18508f.m72643e(c18508f2.m72640b());
                c18508f2.m72643e(groupM72640b);
                return;
            } else {
                c18508f2.m72643e(c18508f.m72640b());
                c18508f.m72644h(c18508f2.m72641c());
                c18508f.m72643e(null);
                c18508f2.m72644h(null);
                return;
            }
        }
        if (c18508f2.m72641c() != null) {
            GroupFolder groupFolderM72641c = c18508f.m72641c();
            c18508f.m72644h(c18508f2.m72641c());
            c18508f2.m72644h(groupFolderM72641c);
        } else {
            c18508f.m72643e(c18508f2.m72640b());
            c18508f2.m72644h(c18508f.m72641c());
            c18508f.m72644h(null);
            c18508f2.m72643e(null);
        }
    }

    /* renamed from: b */
    public void m72938b(int start, int end) {
        while (start > end) {
            int i11 = start - 1;
            m72937a(start, i11);
            start = i11;
        }
        while (end > start) {
            int i12 = start + 1;
            m72937a(start, i12);
            start = i12;
        }
        notifyDataSetChanged();
    }

    /* renamed from: c */
    public ArrayList<C18508f> m72939c() {
        return this.f67213g;
    }

    /* renamed from: d */
    public final int m72940d() {
        int iIntValue = 0;
        for (GroupFolder groupFolder : this.f67211e) {
            if (groupFolder.getSort() > iIntValue) {
                iIntValue = groupFolder.getSort();
            }
        }
        for (Group group : this.f67209c) {
            if (group.getSort().intValue() > iIntValue) {
                iIntValue = group.getSort().intValue();
            }
        }
        return iIntValue;
    }

    /* renamed from: e */
    public final void m72941e(int position, View convertView, c vHolder) {
        vHolder.f67217b.setVisibility(8);
        vHolder.f67218c.setVisibility(8);
        vHolder.f67220e.setVisibility(8);
        vHolder.f67219d.setVisibility(0);
        vHolder.f67225j.setText(this.f67213g.get(position).m72641c().getName());
        vHolder.f67226k.setVisibility(8);
        vHolder.f67228m.setVisibility(8);
    }

    /* renamed from: f */
    public final void m72942f(final int position, View convertView, c vHolder) {
        Group groupM72640b = this.f67213g.get(position).m72640b();
        vHolder.f67219d.setVisibility(8);
        vHolder.f67220e.setVisibility(8);
        vHolder.f67218c.setVisibility(8);
        vHolder.f67220e.setText("");
        vHolder.f67217b.setVisibility(0);
        if (groupM72640b != null) {
            vHolder.f67224i.setText("共享给" + groupM72640b.getMem_count() + "人");
            vHolder.f67223h.setText(groupM72640b.getName());
            vHolder.f67222g.setImageResource(C8207R.drawable.ic_folder_share_to);
            if (groupM72640b.getLogo_img() == null) {
                vHolder.f67222g.setImage(groupM72640b.getPhotoList());
            } else {
                vHolder.f67222g.setImage(groupM72640b.getLogo_img().getLitimg());
            }
        }
    }

    /* renamed from: g */
    public final void m72943g() {
        this.f67213g.clear();
        for (GroupFolder groupFolder : this.f67211e) {
            this.f67213g.add(new C18508f(groupFolder.getSort(), null, groupFolder));
        }
        for (Group group : this.f67209c) {
            this.f67213g.add(new C18508f(group.getSort().intValue(), group, null));
        }
        Collections.sort(this.f67213g);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f67213g.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f67213g.get(position).m72640b() == null ? this.f67213g.get(position).m72641c() : this.f67213g.get(position).m72640b();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return position < this.f67211e.size() ? 0 : 1;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        c cVar;
        C18508f c18508f = this.f67213g.get(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f67212f).inflate(C8207R.layout.item_group_in_note, (ViewGroup) null);
            cVar = new c(convertView);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        getItemViewType(position);
        cVar.f67227l.setVisibility(8);
        cVar.f67238w.setVisibility(8);
        if (c18508f.m72640b() == null) {
            m72941e(position, convertView, cVar);
            return convertView;
        }
        m72942f(position, convertView, cVar);
        return convertView;
    }

    /* renamed from: h */
    public void m72944h(b onChangePositionListener) {
        this.f67215i = onChangePositionListener;
    }

    public C18562t(List<GroupFolder> groupFolders, List<Group> groups, List<Group> recommend, Context mContext) {
        this.f67207a = 0;
        this.f67208b = 1;
        this.f67213g = new ArrayList<>();
        this.f67211e = groupFolders;
        this.f67209c = groups;
        this.f67210d = recommend;
        this.f67212f = mContext;
        this.f67214h = false;
        m72943g();
    }
}
