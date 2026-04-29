package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem;
import com.chaoxing.mobile.fanya.MissionListData;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SlideView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15933u0 extends BaseExpandableListAdapter {

    /* renamed from: a */
    public List<MissionListData> f56674a;

    /* renamed from: b */
    public Context f56675b;

    /* renamed from: c */
    public h f56676c;

    /* renamed from: d */
    public SwipeLeftDeleteItem f56677d;

    /* renamed from: e */
    public int f56678e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.u0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f56679a;

        public a(final Attachment val$attachment) {
            this.f56679a = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15933u0.this.f56676c != null) {
                C15933u0.this.f56676c.mo57348o0(this.f56679a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.u0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f56681a;

        public b(final Attachment val$attachment) {
            this.f56681a = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15933u0.this.f56676c != null) {
                C15933u0.this.f56676c.mo57348o0(this.f56681a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.u0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56683a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f56684b;

        public c(final int val$groupPosition, final Attachment val$attachment) {
            this.f56683a = val$groupPosition;
            this.f56684b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15933u0.this.f56676c.mo57344O0(((MissionListData) C15933u0.this.f56674a.get(this.f56683a)).getMissionGroup(), this.f56684b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.u0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56686a;

        /* renamed from: b */
        public final /* synthetic */ int f56687b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f56688c;

        public d(final int val$groupPosition, final int val$childPosition, final Attachment val$attachment) {
            this.f56686a = val$groupPosition;
            this.f56687b = val$childPosition;
            this.f56688c = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15933u0.this.f56676c.mo57341D1(this.f56686a, this.f56687b, this.f56688c);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.u0$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56690a;

        /* renamed from: b */
        public final /* synthetic */ int f56691b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f56692c;

        public e(final int val$groupPosition, final int val$childPosition, final Attachment val$attachment) {
            this.f56690a = val$groupPosition;
            this.f56691b = val$childPosition;
            this.f56692c = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15933u0.this.f56676c.mo57349v0(this.f56690a, this.f56691b, this.f56692c);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.u0$h */
    public interface h {
        /* renamed from: D1 */
        void mo57341D1(int groupPositon, int childPosition, Attachment attachment);

        /* renamed from: K1 */
        void mo57342K1(Attachment attachment);

        /* renamed from: O0 */
        void mo57344O0(MissionGroup missionGroup, Attachment attachment);

        /* renamed from: S1 */
        boolean mo57345S1(Attachment attachment);

        /* renamed from: X1 */
        void mo57347X1(Attachment attachment);

        /* renamed from: o0 */
        void mo57348o0(Attachment attachment);

        /* renamed from: v0 */
        void mo57349v0(int groupPosition, int childPosition, Attachment attachment);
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
    /* renamed from: com.chaoxing.mobile.group.ui.u0$f */
    public static class f {

        /* renamed from: a */
        public View f56694a;

        /* renamed from: b */
        public TextView f56695b;

        /* renamed from: c */
        public TextView f56696c;

        /* renamed from: d */
        public ImageView f56697d;

        /* renamed from: e */
        public TextView f56698e;

        /* renamed from: f */
        public TextView f56699f;

        /* renamed from: g */
        public TextView f56700g;

        /* renamed from: h */
        public TextView f56701h;

        /* renamed from: i */
        public TextView f56702i;

        /* renamed from: j */
        public TextView f56703j;

        public f(View convertView) {
            this.f56694a = convertView;
            this.f56696c = (TextView) convertView.findViewById(C8207R.id.tv_mission_content);
            this.f56695b = (TextView) convertView.findViewById(C8207R.id.tv_mission_name);
            this.f56703j = (TextView) convertView.findViewById(C8207R.id.tv_mission_time);
            this.f56697d = (ImageView) convertView.findViewById(C8207R.id.iv_mission);
            this.f56698e = (TextView) convertView.findViewById(C8207R.id.iv_status);
            this.f56699f = (TextView) convertView.findViewById(C8207R.id.tv_tranfer);
            this.f56700g = (TextView) convertView.findViewById(C8207R.id.tv_delete);
            this.f56701h = (TextView) convertView.findViewById(C8207R.id.tv_move);
            this.f56702i = (TextView) convertView.findViewById(C8207R.id.tv_clone);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.u0$g */
    public static class g {

        /* renamed from: a */
        public TextView f56704a;

        /* renamed from: b */
        public TextView f56705b;

        /* renamed from: c */
        public View f56706c;

        public g(View convertView) {
            this.f56704a = (TextView) convertView.findViewById(C8207R.id.tv_group);
            this.f56705b = (TextView) convertView.findViewById(C8207R.id.tv_right_arrow);
            this.f56706c = convertView.findViewById(C8207R.id.item_container);
        }
    }

    /* renamed from: c */
    public final boolean m61557c(int position) {
        List<MissionListData> list = this.f56674a;
        if (list == null) {
            return false;
        }
        MissionListData missionListData = list.get(position);
        if (m61562h(this.f56674a) == 1 && missionListData.getMissionGroup().getSort() == 0) {
            return true;
        }
        return missionListData != null && missionListData.getMissionList().isEmpty();
    }

    /* renamed from: e */
    public void m61559e(h itemListener) {
        this.f56676c = itemListener;
    }

    /* renamed from: f */
    public final void m61560f(final Attachment attachment, f holder, int groupPosition, int childPosition) {
        holder.f56699f.setVisibility(8);
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            holder.f56695b.setText(att_chat_course.getTypeTitle());
            C26119y.m106940p(this.f56675b, att_chat_course.getLogo(), holder.f56697d);
            int i11 = this.f56678e;
            if (i11 == 0) {
                holder.f56698e.setText("开始");
                holder.f56698e.setVisibility(0);
                holder.f56696c.setVisibility(8);
                holder.f56703j.setVisibility(8);
            } else if (i11 == 1) {
                holder.f56696c.setVisibility(0);
                holder.f56696c.setText(att_chat_course.getTjTitle());
                holder.f56703j.setVisibility(8);
                holder.f56698e.setVisibility(0);
                holder.f56698e.setText("结束");
            } else {
                holder.f56696c.setVisibility(0);
                holder.f56696c.setText(att_chat_course.getTjTitle());
                holder.f56703j.setVisibility(0);
                holder.f56703j.setText(att_chat_course.getStartends());
                holder.f56698e.setVisibility(8);
                if (this.f56678e == 3) {
                    holder.f56696c.setVisibility(8);
                    holder.f56703j.setVisibility(8);
                }
            }
            holder.f56698e.setOnClickListener(new b(attachment));
        }
        m61561g(attachment, holder, groupPosition, childPosition);
    }

    /* renamed from: g */
    public final void m61561g(final Attachment attachment, f holder, final int groupPosition, final int childPosition) {
        int i11 = this.f56678e;
        if (i11 == 0 || i11 == 3) {
            holder.f56701h.setVisibility(0);
        } else {
            holder.f56701h.setVisibility(8);
        }
        if (this.f56678e == 3) {
            holder.f56702i.setVisibility(8);
        } else {
            holder.f56702i.setVisibility(0);
        }
        holder.f56701h.setText(this.f56675b.getResources().getString(C8207R.string.common_move));
        holder.f56701h.setOnClickListener(new c(groupPosition, attachment));
        holder.f56700g.setText(this.f56675b.getResources().getString(C25727R.string.common_delete));
        holder.f56700g.setOnClickListener(new d(groupPosition, childPosition, attachment));
        holder.f56702i.setText(this.f56675b.getResources().getString(C8207R.string.mission_clone));
        holder.f56702i.setOnClickListener(new e(groupPosition, childPosition, attachment));
        View view = holder.f56694a;
        if (view instanceof SlideView) {
            ((SlideView) view).m107175b();
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int groupPosition, int childPosition) {
        return this.f56674a.get(groupPosition).getMissionList().get(childPosition);
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int groupPosition, final int childPosition, final boolean isLastChild, View convertView, ViewGroup parent) {
        f fVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f56675b).inflate(C8207R.layout.group_mission_item, (ViewGroup) null);
            fVar = new f(convertView);
            convertView.setTag(fVar);
        } else {
            fVar = (f) convertView.getTag();
        }
        Attachment attachment = this.f56674a.get(groupPosition).getMissionList().get(childPosition);
        m61560f(attachment, fVar, groupPosition, childPosition);
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            fVar.f56695b.setText(att_chat_course.getTypeTitle());
            C26119y.m106940p(this.f56675b, att_chat_course.getLogo(), fVar.f56697d);
            int i11 = this.f56678e;
            if (i11 == 0) {
                fVar.f56698e.setText("开始");
                fVar.f56696c.setVisibility(8);
                fVar.f56703j.setVisibility(8);
            } else if (i11 == 1) {
                fVar.f56696c.setVisibility(0);
                fVar.f56696c.setText(att_chat_course.getTjTitle());
                fVar.f56703j.setVisibility(8);
                fVar.f56698e.setText("结束");
            } else {
                fVar.f56696c.setVisibility(0);
                fVar.f56696c.setText(att_chat_course.getTjTitle());
                fVar.f56703j.setVisibility(0);
                fVar.f56703j.setText(att_chat_course.getStartends());
                fVar.f56698e.setVisibility(8);
                if (this.f56678e == 3) {
                    fVar.f56696c.setVisibility(8);
                    fVar.f56703j.setVisibility(8);
                }
            }
        }
        fVar.f56698e.setOnClickListener(new a(attachment));
        return convertView;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int groupPosition) {
        return this.f56674a.get(groupPosition).getMissionList().size();
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int groupPosition) {
        return this.f56674a.get(groupPosition).getMissionGroup();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f56674a.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        g gVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f56675b).inflate(C8207R.layout.mission_item_group, (ViewGroup) null);
            gVar = new g(convertView);
            convertView.setTag(gVar);
        } else {
            gVar = (g) convertView.getTag();
        }
        m61558d(gVar, isExpanded, (MissionGroup) getGroup(groupPosition), groupPosition);
        return convertView;
    }

    /* renamed from: h */
    public final int m61562h(List<MissionListData> dataList) {
        ArrayList arrayList = new ArrayList();
        for (MissionListData missionListData : dataList) {
            List<Attachment> missionList = missionListData.getMissionList();
            if (missionList != null && !missionList.isEmpty()) {
                arrayList.add(missionListData);
            }
        }
        return arrayList.size();
    }

    public C15933u0(List<MissionListData> missionListDatas, Context mContext, int status) {
        this.f56674a = missionListDatas;
        this.f56675b = mContext;
        this.f56678e = status;
    }

    /* renamed from: d */
    public final void m61558d(g holder, boolean isExpanded, MissionGroup missionGroup, int position) {
        if (m61557c(position)) {
            holder.f56706c.setVisibility(8);
            return;
        }
        holder.f56706c.setVisibility(0);
        holder.f56704a.setText(missionGroup.getName());
        if (isExpanded) {
            holder.f56705b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.mission_group_close, 0, 0, 0);
        } else {
            holder.f56705b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.mission_group_open, 0, 0, 0);
        }
    }
}
