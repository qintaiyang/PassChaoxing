package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem;
import com.chaoxing.mobile.fanya.MissionListData;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.ui.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13223v extends BaseExpandableListAdapter {

    /* renamed from: a */
    public List<MissionListData> f45296a;

    /* renamed from: b */
    public Context f45297b;

    /* renamed from: c */
    public k f45298c;

    /* renamed from: d */
    public SwipeLeftDeleteItem f45299d;

    /* renamed from: e */
    public int f45300e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.v$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f45301a;

        public a(final Attachment val$attachment) {
            this.f45301a = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13223v.this.f45298c != null) {
                C13223v.this.f45298c.mo48307X1(this.f45301a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.v$b */
    public class b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f45303a;

        public b(final Attachment val$attachment) {
            this.f45303a = val$attachment;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (C13223v.this.f45298c != null) {
                boolean zMo48301S1 = C13223v.this.f45298c.mo48301S1(this.f45303a);
                NBSActionInstrumentation.onLongClickEventExit();
                return zMo48301S1;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.v$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f45305a;

        public c(final Attachment val$attachment) {
            this.f45305a = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13223v.this.f45298c != null) {
                C13223v.this.f45298c.mo48314o0(this.f45305a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.v$d */
    public class d implements SwipeLeftDeleteItem.InterfaceC12066b {
        public d() {
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: a */
        public void mo729a(SwipeLeftDeleteItem layout) {
            C13223v.this.f45299d = layout;
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: b */
        public void mo730b(SwipeLeftDeleteItem layout) {
            if (C13223v.this.f45299d == null || C13223v.this.f45299d == layout) {
                return;
            }
            C13223v.this.f45299d.m46525g(true);
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: c */
        public void mo731c(SwipeLeftDeleteItem layout) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: d */
        public void mo732d(SwipeLeftDeleteItem layout) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.v$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f45308a;

        /* renamed from: b */
        public final /* synthetic */ int f45309b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f45310c;

        public e(final int val$groupPosition, final int val$childPosition, final Attachment val$attachment) {
            this.f45308a = val$groupPosition;
            this.f45309b = val$childPosition;
            this.f45310c = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C13223v.this.f45298c.mo48315v0(this.f45308a, this.f45309b, this.f45310c);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.v$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f45312a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f45313b;

        public f(final int val$groupPosition, final Attachment val$attachment) {
            this.f45312a = val$groupPosition;
            this.f45313b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13223v.this.f45298c != null) {
                C13223v.this.f45298c.mo48296O0(((MissionListData) C13223v.this.f45296a.get(this.f45312a)).getMissionGroup(), this.f45313b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.v$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f45315a;

        /* renamed from: b */
        public final /* synthetic */ int f45316b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f45317c;

        public g(final int val$groupPosition, final int val$childPosition, final Attachment val$attachment) {
            this.f45315a = val$groupPosition;
            this.f45316b = val$childPosition;
            this.f45317c = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13223v.this.f45298c != null) {
                C13223v.this.f45298c.mo48288D1(this.f45315a, this.f45316b, this.f45317c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.v$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f45319a;

        public h(final Attachment val$attachment) {
            this.f45319a = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13223v.this.f45298c != null) {
                C13223v.this.f45298c.mo48293K1(this.f45319a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.v$k */
    public interface k {
        /* renamed from: D1 */
        void mo48288D1(int groupPositon, int childPosition, Attachment attachment);

        /* renamed from: K1 */
        void mo48293K1(Attachment attachment);

        /* renamed from: O0 */
        void mo48296O0(MissionGroup missionGroup, Attachment attachment);

        /* renamed from: S1 */
        boolean mo48301S1(Attachment attachment);

        /* renamed from: X1 */
        void mo48307X1(Attachment attachment);

        /* renamed from: o0 */
        void mo48314o0(Attachment attachment);

        /* renamed from: v0 */
        void mo48315v0(int groupPosition, int childPosition, Attachment attachment);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int groupPosition, int childPosition) {
        return childPosition;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.v$i */
    public static class i {

        /* renamed from: a */
        public TextView f45321a;

        /* renamed from: b */
        public TextView f45322b;

        /* renamed from: c */
        public ImageView f45323c;

        /* renamed from: d */
        public TextView f45324d;

        /* renamed from: e */
        public TextView f45325e;

        /* renamed from: f */
        public TextView f45326f;

        /* renamed from: g */
        public TextView f45327g;

        /* renamed from: h */
        public TextView f45328h;

        /* renamed from: i */
        public TextView f45329i;

        /* renamed from: j */
        public RelativeLayout f45330j;

        public i(View convertView) {
            this.f45322b = (TextView) convertView.findViewById(C8207R.id.tv_mission_content);
            this.f45321a = (TextView) convertView.findViewById(C8207R.id.tv_mission_name);
            this.f45329i = (TextView) convertView.findViewById(C8207R.id.tv_mission_time);
            this.f45323c = (ImageView) convertView.findViewById(C8207R.id.iv_mission);
            this.f45324d = (TextView) convertView.findViewById(C8207R.id.iv_status);
            this.f45325e = (TextView) convertView.findViewById(C8207R.id.tv_tranfer);
            this.f45326f = (TextView) convertView.findViewById(C8207R.id.tv_delete);
            this.f45327g = (TextView) convertView.findViewById(C8207R.id.tv_move);
            this.f45328h = (TextView) convertView.findViewById(C8207R.id.tv_clone);
            this.f45330j = (RelativeLayout) convertView.findViewById(C8207R.id.item_container);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.v$j */
    public static class j {

        /* renamed from: a */
        public TextView f45331a;

        /* renamed from: b */
        public TextView f45332b;

        /* renamed from: c */
        public View f45333c;

        public j(View convertView) {
            this.f45331a = (TextView) convertView.findViewById(C8207R.id.tv_group);
            this.f45332b = (TextView) convertView.findViewById(C8207R.id.tv_right_arrow);
            this.f45333c = convertView.findViewById(C8207R.id.item_container);
        }
    }

    /* renamed from: e */
    public final boolean m50852e(int position) {
        List<MissionListData> list = this.f45296a;
        if (list == null) {
            return false;
        }
        MissionListData missionListData = list.get(position);
        if (m50857j(this.f45296a) == 1 && missionListData.getMissionGroup().getSort() == 0) {
            return true;
        }
        return missionListData != null && missionListData.getMissionList().isEmpty();
    }

    /* renamed from: f */
    public final void m50853f(final View convertView) {
        if (convertView instanceof SwipeLeftDeleteItem) {
            SwipeLeftDeleteItem swipeLeftDeleteItem = (SwipeLeftDeleteItem) convertView;
            this.f45299d = swipeLeftDeleteItem;
            swipeLeftDeleteItem.setOnSwipeListener(new d());
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int groupPosition, int childPosition) {
        return this.f45296a.get(groupPosition).getMissionList().get(childPosition);
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int groupPosition, final int childPosition, final boolean isLastChild, View convertView, ViewGroup parent) {
        i iVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f45297b).inflate(C8207R.layout.mission_item, (ViewGroup) null);
            iVar = new i(convertView);
            convertView.setTag(iVar);
        } else {
            iVar = (i) convertView.getTag();
        }
        i iVar2 = iVar;
        View view = convertView;
        Attachment attachment = this.f45296a.get(groupPosition).getMissionList().get(childPosition);
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            iVar2.f45321a.setText(att_chat_course.getTypeTitle());
            C26119y.m106940p(this.f45297b, att_chat_course.getLogo(), iVar2.f45323c);
            int i11 = this.f45300e;
            if (i11 == 0) {
                iVar2.f45324d.setText(C8207R.string.mission_begin);
                iVar2.f45322b.setVisibility(8);
                iVar2.f45329i.setVisibility(8);
            } else if (i11 == 1) {
                iVar2.f45322b.setVisibility(0);
                iVar2.f45322b.setText(att_chat_course.getTjTitle());
                iVar2.f45329i.setVisibility(8);
                iVar2.f45324d.setText(C8207R.string.mission_end);
            } else {
                iVar2.f45322b.setVisibility(0);
                iVar2.f45322b.setText(att_chat_course.getTjTitle());
                iVar2.f45329i.setVisibility(0);
                iVar2.f45329i.setText(att_chat_course.getStartends());
                iVar2.f45324d.setVisibility(8);
                if (this.f45300e == 3) {
                    iVar2.f45322b.setVisibility(8);
                    iVar2.f45329i.setVisibility(8);
                }
            }
        }
        iVar2.f45330j.setOnClickListener(new a(attachment));
        iVar2.f45330j.setOnLongClickListener(new b(attachment));
        iVar2.f45324d.setOnClickListener(new c(attachment));
        m50853f(view);
        m50856i(groupPosition, childPosition, view, iVar2, attachment);
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int groupPosition) {
        return this.f45296a.get(groupPosition).getMissionList().size();
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int groupPosition) {
        return this.f45296a.get(groupPosition).getMissionGroup();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f45296a.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        j jVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f45297b).inflate(C8207R.layout.mission_item_group, (ViewGroup) null);
            jVar = new j(convertView);
            convertView.setTag(jVar);
        } else {
            jVar = (j) convertView.getTag();
        }
        m50854g(jVar, isExpanded, (MissionGroup) getGroup(groupPosition), groupPosition);
        return convertView;
    }

    /* renamed from: h */
    public void m50855h(k itemListener) {
        this.f45298c = itemListener;
    }

    /* renamed from: i */
    public final void m50856i(final int groupPosition, final int childPosition, View convertView, i vHolder, final Attachment attachment) {
        if (convertView instanceof SwipeLeftDeleteItem) {
            ((SwipeLeftDeleteItem) convertView).setCanSlide(true);
        }
        vHolder.f45325e.setVisibility(8);
        vHolder.f45327g.setText(this.f45297b.getResources().getString(C8207R.string.common_move));
        vHolder.f45328h.setText(this.f45297b.getResources().getString(C8207R.string.mission_sort));
        vHolder.f45326f.setText(this.f45297b.getResources().getString(C25727R.string.common_delete));
        if (this.f45300e == 0) {
            vHolder.f45328h.setVisibility(0);
        } else {
            vHolder.f45328h.setVisibility(8);
        }
        vHolder.f45328h.setOnClickListener(new e(groupPosition, childPosition, attachment));
        vHolder.f45327g.setOnClickListener(new f(groupPosition, attachment));
        vHolder.f45326f.setOnClickListener(new g(groupPosition, childPosition, attachment));
        vHolder.f45325e.setOnClickListener(new h(attachment));
    }

    /* renamed from: j */
    public final int m50857j(List<MissionListData> dataList) {
        ArrayList arrayList = new ArrayList();
        for (MissionListData missionListData : dataList) {
            List<Attachment> missionList = missionListData.getMissionList();
            if (missionList != null && !missionList.isEmpty()) {
                arrayList.add(missionListData);
            }
        }
        return arrayList.size();
    }

    public C13223v(List<MissionListData> missionListDatas, Context mContext, int status) {
        this.f45296a = missionListDatas;
        this.f45297b = mContext;
        this.f45300e = status;
    }

    /* renamed from: g */
    public final void m50854g(j holder, boolean isExpanded, MissionGroup missionGroup, int position) {
        if (m50852e(position)) {
            holder.f45333c.setVisibility(8);
            return;
        }
        holder.f45333c.setVisibility(0);
        holder.f45331a.setText(missionGroup.getName());
        holder.f45332b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.mission_group_open, 0, 0, 0);
        if (isExpanded) {
            holder.f45332b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.mission_group_close, 0, 0, 0);
        } else {
            holder.f45332b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.mission_group_open, 0, 0, 0);
        }
    }
}
