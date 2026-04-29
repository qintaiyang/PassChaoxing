package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.mobile.group.widget.GroupHead;
import com.fanzhou.document.SpeechInfo;
import com.fanzhou.widget.ViewSwipeListItem;
import com.huawei.hms.framework.common.ExceptionCode;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.net.URLDecoder;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15862e0 extends BaseAdapter {

    /* renamed from: a */
    public List<Group> f55794a;

    /* renamed from: b */
    public Context f55795b;

    /* renamed from: c */
    public h f55796c;

    /* renamed from: d */
    public g f55797d;

    /* renamed from: e */
    public boolean f55798e = true;

    /* renamed from: f */
    public f f55799f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.e0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f55800a;

        /* renamed from: b */
        public final /* synthetic */ Group f55801b;

        public a(final int val$position, final Group val$info) {
            this.f55800a = val$position;
            this.f55801b = val$info;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C15862e0.this.f55797d != null) {
                C15862e0.this.f55797d.m61141a(this.f55800a, this.f55801b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.e0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupFolder f55803a;

        public b(final GroupFolder val$folder) {
            this.f55803a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15862e0.this.f55799f.m61139a(this.f55803a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.e0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f55805a;

        /* renamed from: b */
        public final /* synthetic */ Group f55806b;

        public c(final int val$position, final Group val$info) {
            this.f55805a = val$position;
            this.f55806b = val$info;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15862e0.this.f55797d != null) {
                C15862e0.this.f55797d.m61142b(this.f55805a, this.f55806b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.e0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f55808a;

        /* renamed from: b */
        public final /* synthetic */ Group f55809b;

        public d(final int val$position, final Group val$info) {
            this.f55808a = val$position;
            this.f55809b = val$info;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15862e0.this.f55797d != null) {
                C15862e0.this.f55797d.m61143c(this.f55808a, this.f55809b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.e0$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f55811a;

        public e(final Group val$info) {
            this.f55811a = val$info;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15862e0.this.f55796c != null) {
                C15862e0.this.f55796c.mo57275y(this.f55811a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.e0$f */
    public interface f {
        /* renamed from: a */
        void m61139a(GroupFolder groupFolder);

        /* renamed from: b */
        GroupFolder m61140b(Group group);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.e0$g */
    public interface g {
        /* renamed from: a */
        void m61141a(int position, Group item);

        /* renamed from: b */
        void m61142b(int position, Group item);

        /* renamed from: c */
        void m61143c(int position, Group item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.e0$h */
    public interface h {
        /* renamed from: y */
        void mo57275y(Group groupInfo);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        i iVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f55795b).inflate(C8207R.layout.group_item, (ViewGroup) null);
            iVar = new i(convertView);
            convertView.setTag(iVar);
        } else {
            iVar = (i) convertView.getTag();
        }
        Group group = this.f55794a.get(position);
        if (group.getSource() == -1) {
            ((ViewSwipeListItem) convertView).setSlideable(false);
            iVar.f55814b.setVisibility(8);
            iVar.f55815c.setVisibility(8);
            iVar.f55816d.setVisibility(0);
            iVar.f55816d.setText(group.getName());
            return convertView;
        }
        if (group.getSource() != 1) {
            ((ViewSwipeListItem) convertView).setSlideable(this.f55798e);
            iVar.f55816d.setVisibility(8);
            iVar.f55815c.setVisibility(8);
            iVar.f55816d.setText("");
            iVar.f55814b.setVisibility(0);
            m61127i(iVar, group);
            m61138t(iVar, group);
            m61131m(iVar, group);
            iVar.f55819g.setText(group.getName());
            m61129k(iVar, group);
            if (group.getLogo_img() == null) {
                iVar.f55818f.setPhotoList(group.getPhotoList());
            } else {
                iVar.f55818f.setUrl(group.getLogo_img().getLitimg());
            }
            f fVar = this.f55799f;
            if (fVar != null) {
                GroupFolder groupFolderM61140b = fVar.m61140b(group);
                iVar.f55830r.setVisibility(0);
                if (groupFolderM61140b != null) {
                    iVar.f55830r.setText(groupFolderM61140b.getName());
                    iVar.f55830r.setTextColor(Color.parseColor("#FF0099FF"));
                    iVar.f55830r.setOnClickListener(new b(groupFolderM61140b));
                } else {
                    iVar.f55830r.setText(group.getTopic_Count() + "");
                    iVar.f55830r.setTextColor(Color.parseColor("#999999"));
                }
            }
            TextView textView = iVar.f55823k;
            if (textView != null) {
                textView.setOnClickListener(new c(position, group));
            }
            iVar.f55824l.setOnClickListener(new d(position, group));
            return convertView;
        }
        ((ViewSwipeListItem) convertView).setSlideable(false);
        iVar.f55814b.setVisibility(8);
        iVar.f55816d.setVisibility(8);
        iVar.f55816d.setText("");
        iVar.f55815c.setVisibility(0);
        if (group.getLogo_img() == null) {
            iVar.f55826n.setPhotoList(group.getPhotoList());
        } else {
            iVar.f55826n.setUrl(group.getLogo_img().getLitimg());
        }
        iVar.f55827o.setText(group.getName());
        if (group.isShowTopicCount() && group.isShowMemberCount()) {
            iVar.f55828p.setText(group.getCreateRealName() + ", " + group.getS_memCount2() + "人 " + group.getS_topicCount2() + "话题");
        } else if (group.isShowTopicCount() && !group.isShowMemberCount()) {
            iVar.f55828p.setText(group.getCreateRealName() + ", " + group.getS_topicCount2() + "话题");
        } else if (!group.isShowTopicCount() && group.isShowMemberCount()) {
            iVar.f55828p.setText(group.getCreateRealName() + ", " + group.getS_memCount2() + "人 ");
        }
        iVar.f55821i.setTextColor(Color.parseColor("#FF333333"));
        iVar.f55829q.setTextColor(Color.parseColor("#FF0099FF"));
        if (group.getJoinState() == 1) {
            iVar.f55829q.setText("");
            iVar.f55829q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.group_state_joined, 0, 0, 0);
            iVar.f55829q.setOnClickListener(null);
            return convertView;
        }
        iVar.f55829q.setText("");
        if (group.getIsCheck() == 1 && group.getCheck() == 0) {
            iVar.f55829q.setText("等待验证");
            iVar.f55829q.setTextColor(Color.parseColor("#FF666666"));
            iVar.f55829q.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            iVar.f55829q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.group_state_unjoin, 0, 0, 0);
        }
        iVar.f55829q.setOnClickListener(new a(position, group));
        return convertView;
    }

    /* renamed from: j */
    public final void m61128j(Group info, i vHolder, boolean isJoined) {
        if (isJoined) {
            vHolder.f55821i.setText("");
            vHolder.f55821i.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.group_state_joined, 0, 0, 0);
        } else {
            vHolder.f55821i.setText("");
            if (info.getIsCheck() == 1 && info.getCheck() == 0) {
                vHolder.f55821i.setText("等待验证");
                vHolder.f55821i.setTextColor(Color.parseColor("#FF666666"));
                vHolder.f55821i.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            } else {
                vHolder.f55821i.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.group_state_unjoin, 0, 0, 0);
            }
        }
        vHolder.f55821i.setEnabled(!isJoined);
        vHolder.f55821i.setVisibility(0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.e0$i */
    public static class i {

        /* renamed from: a */
        public LinearLayout f55813a;

        /* renamed from: b */
        public RelativeLayout f55814b;

        /* renamed from: c */
        public RelativeLayout f55815c;

        /* renamed from: d */
        public TextView f55816d;

        /* renamed from: e */
        public FrameLayout f55817e;

        /* renamed from: f */
        public GroupHead f55818f;

        /* renamed from: g */
        public TextView f55819g;

        /* renamed from: h */
        public TextView f55820h;

        /* renamed from: i */
        public Button f55821i;

        /* renamed from: j */
        public TextView f55822j;

        /* renamed from: k */
        public TextView f55823k;

        /* renamed from: l */
        public TextView f55824l;

        /* renamed from: m */
        public TextView f55825m;

        /* renamed from: n */
        public GroupHead f55826n;

        /* renamed from: o */
        public TextView f55827o;

        /* renamed from: p */
        public TextView f55828p;

        /* renamed from: q */
        public Button f55829q;

        /* renamed from: r */
        public TextView f55830r;

        public i(View convertView) {
            this.f55813a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            this.f55814b = (RelativeLayout) convertView.findViewById(C8207R.id.rlMyGroup);
            this.f55815c = (RelativeLayout) convertView.findViewById(C8207R.id.rlRecommend);
            this.f55816d = (TextView) convertView.findViewById(C8207R.id.tvCategory);
            this.f55818f = (GroupHead) convertView.findViewById(C8207R.id.imageView);
            this.f55819g = (TextView) convertView.findViewById(C8207R.id.tvName);
            this.f55820h = (TextView) convertView.findViewById(C8207R.id.tvContent);
            this.f55821i = (Button) convertView.findViewById(C8207R.id.btnJoin);
            this.f55822j = (TextView) convertView.findViewById(C8207R.id.tvTime);
            this.f55823k = (TextView) convertView.findViewById(C8207R.id.tvDelete);
            this.f55824l = (TextView) convertView.findViewById(C8207R.id.tvStick);
            this.f55825m = (TextView) convertView.findViewById(C8207R.id.tvTag);
            this.f55826n = (GroupHead) convertView.findViewById(C8207R.id.viewRecommendAvatar);
            this.f55827o = (TextView) convertView.findViewById(C8207R.id.tvGroupName);
            this.f55828p = (TextView) convertView.findViewById(C8207R.id.tvOverview);
            this.f55829q = (Button) convertView.findViewById(C8207R.id.btnJoinGroup);
            this.f55830r = (TextView) convertView.findViewById(C8207R.id.tvCount);
        }
    }

    /* renamed from: c */
    public final String m61121c(String value) {
        try {
            return URLDecoder.decode(value + "", "UTF-8");
        } catch (Exception e11) {
            e11.printStackTrace();
            return value;
        }
    }

    /* renamed from: d */
    public final String m61122d(int count) {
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
        return this.f55794a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f55794a.get(position);
    }

    /* renamed from: i */
    public final void m61127i(i vHolder, Group info) {
        int iM23592a;
        float f11;
        float fM23592a;
        float fM23595d;
        if (this.f55796c != null) {
            return;
        }
        if (info.getGroupAuth() == null || info.getGroupAuth().getQuit() != 1) {
            vHolder.f55823k.setVisibility(8);
            iM23592a = 0;
        } else {
            if (info.getGroupAuth() == null || info.getGroupAuth().getDismiss() != 1) {
                vHolder.f55823k.setText("退出");
            } else {
                vHolder.f55823k.setText("解散");
            }
            iM23592a = (int) (0 + C6514d.m23592a(this.f55795b, 36.0f) + C6514d.m23595d(this.f55795b, 32.0f));
            vHolder.f55823k.setVisibility(0);
        }
        vHolder.f55824l.setVisibility(0);
        if (info.getTop() == 0) {
            vHolder.f55824l.setText(this.f55795b.getString(C8207R.string.grouplist_Top));
            vHolder.f55824l.setPadding((int) C6514d.m23592a(this.f55795b, 18.0f), 0, (int) C6514d.m23592a(this.f55795b, 18.0f), 0);
            f11 = iM23592a;
            fM23592a = C6514d.m23592a(this.f55795b, 36.0f);
            fM23595d = C6514d.m23595d(this.f55795b, 32.0f);
        } else {
            vHolder.f55824l.setText(this.f55795b.getString(C8207R.string.grouplist_Unpin));
            vHolder.f55824l.setPadding((int) C6514d.m23592a(this.f55795b, 12.0f), 0, (int) C6514d.m23592a(this.f55795b, 12.0f), 0);
            f11 = iM23592a;
            fM23592a = C6514d.m23592a(this.f55795b, 24.0f);
            fM23595d = C6514d.m23595d(this.f55795b, 64.0f);
        }
        int i11 = (int) (f11 + fM23592a + fM23595d);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vHolder.f55813a.getLayoutParams();
        marginLayoutParams.rightMargin = -i11;
        vHolder.f55813a.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: l */
    public void m61130l(boolean isCanSlidLeft) {
        this.f55798e = isCanSlidLeft;
    }

    /* renamed from: m */
    public void m61131m(i vHolder, Group info) {
        vHolder.f55820h.setVisibility(0);
        if (this.f55796c == null) {
            m61132n(vHolder, info);
        } else {
            m61134p(vHolder, info);
        }
    }

    /* renamed from: o */
    public void m61133o(f callBack) {
        this.f55799f = callBack;
    }

    /* renamed from: q */
    public void m61135q(g itemListener) {
        this.f55797d = itemListener;
    }

    /* renamed from: r */
    public void m61136r(h listener) {
        this.f55796c = listener;
    }

    /* renamed from: t */
    public void m61138t(i vHolder, final Group info) {
        if (this.f55796c == null) {
            vHolder.f55821i.setVisibility(8);
            if (info.getLastUpdateTime() > 0) {
                return;
            }
            vHolder.f55822j.setVisibility(8);
            return;
        }
        vHolder.f55821i.setVisibility(0);
        vHolder.f55822j.setVisibility(8);
        if (info.getStatus_join() == 1) {
            m61128j(info, vHolder, true);
        } else if (info.getStatus_join() == 1 || info.getGroupAuth() == null || info.getGroupAuth().getJoin() == 1) {
            m61128j(info, vHolder, false);
            if (info.getStatus_join() < 0) {
                vHolder.f55821i.setVisibility(8);
            }
        } else {
            vHolder.f55821i.setVisibility(8);
        }
        vHolder.f55821i.setOnClickListener(new e(info));
    }

    public C15862e0(List<Group> list, Context mContext) {
        this.f55794a = list;
        this.f55795b = mContext;
    }

    /* renamed from: e */
    public final long m61123e() {
        return m61124f() * 24;
    }

    /* renamed from: f */
    public final long m61124f() {
        return m61125g() * 60;
    }

    /* renamed from: g */
    public final long m61125g() {
        return 60000L;
    }

    /* renamed from: h */
    public final long m61126h() {
        return m61123e() * 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        if (((Group) getItem(position)).getSource() == -1) {
            return false;
        }
        return super.isEnabled(position);
    }

    /* renamed from: n */
    public final void m61132n(i vHolder, Group info) {
        if (info.isShowMemberCount()) {
            vHolder.f55820h.setText("共享给" + info.getS_memCount2() + "人");
        }
    }

    /* renamed from: p */
    public final void m61134p(i vHolder, Group info) {
        if (info.isShowMemberCount()) {
            vHolder.f55820h.setText("共享给" + info.getS_memCount2() + "人");
        }
    }

    /* renamed from: s */
    public void m61137s(Group info, View view, int statue) {
        if (view.getTag() instanceof i) {
            i iVar = (i) view.getTag();
            if (statue == -1) {
                m61128j(info, iVar, false);
            } else if (statue == 0) {
                m61128j(info, iVar, true);
            } else {
                iVar.f55821i.setVisibility(8);
            }
        }
    }

    /* renamed from: k */
    public void m61129k(i vHolder, final Group info) {
    }
}
