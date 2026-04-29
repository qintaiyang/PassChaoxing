package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.fanya.common.model.StudentMission;
import com.chaoxing.fanya.common.model.StudentMissionData;
import com.chaoxing.fanya.common.model.StudentMissionGroup;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.course.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7326j extends BaseExpandableListAdapter {

    /* renamed from: a */
    public List<StudentMissionData> f23324a;

    /* renamed from: b */
    public Context f23325b;

    /* renamed from: c */
    public c f23326c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.j$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ StudentMission f23327a;

        public a(final StudentMission val$mission) {
            this.f23327a = val$mission;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C7326j.this.f23326c != null) {
                C7326j.this.f23326c.m27230a(this.f23327a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.j$c */
    public interface c {
        /* renamed from: a */
        void m27230a(StudentMission mission);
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
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.j$b */
    public static class b {

        /* renamed from: a */
        public TextView f23329a;

        /* renamed from: b */
        public TextView f23330b;

        /* renamed from: c */
        public View f23331c;

        public b(View convertView) {
            this.f23329a = (TextView) convertView.findViewById(C8207R.id.tv_group);
            this.f23330b = (TextView) convertView.findViewById(C8207R.id.tv_right_arrow);
            this.f23331c = convertView.findViewById(C8207R.id.item_container);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.j$d */
    public static class d {

        /* renamed from: a */
        public ImageView f23332a;

        /* renamed from: b */
        public TextView f23333b;

        /* renamed from: c */
        public TextView f23334c;

        /* renamed from: d */
        public TextView f23335d;

        /* renamed from: e */
        public TextView f23336e;

        /* renamed from: f */
        public View f23337f;

        public d(View convertView) {
            this.f23334c = (TextView) convertView.findViewById(C8207R.id.tv_mission_content);
            this.f23333b = (TextView) convertView.findViewById(C8207R.id.tv_mission_name);
            this.f23332a = (ImageView) convertView.findViewById(C8207R.id.iv_mission);
            this.f23335d = (TextView) convertView.findViewById(C8207R.id.mission_time);
            this.f23336e = (TextView) convertView.findViewById(C8207R.id.tv_mission_tip);
            this.f23337f = convertView.findViewById(C8207R.id.itemContainer);
        }
    }

    /* renamed from: b */
    public final boolean m27226b(int position) {
        StudentMissionData studentMissionData;
        List<StudentMissionData> list = this.f23324a;
        return (list == null || (studentMissionData = list.get(position)) == null || !studentMissionData.getChildList().isEmpty()) ? false : true;
    }

    /* renamed from: d */
    public void m27228d(c itemClickListener) {
        this.f23326c = itemClickListener;
    }

    /* renamed from: e */
    public final int m27229e(List<StudentMissionData> dataList) {
        ArrayList arrayList = new ArrayList();
        for (StudentMissionData studentMissionData : dataList) {
            List<StudentMission> childList = studentMissionData.getChildList();
            if (childList != null && !childList.isEmpty()) {
                arrayList.add(studentMissionData);
            }
        }
        return arrayList.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int groupPosition, int childPosition) {
        return this.f23324a.get(groupPosition).getChildList().get(childPosition);
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {
        d dVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f23325b).inflate(C8207R.layout.student_mission_item, (ViewGroup) null);
            dVar = new d(convertView);
            convertView.setTag(dVar);
        } else {
            dVar = (d) convertView.getTag();
        }
        StudentMission studentMission = this.f23324a.get(groupPosition).getChildList().get(childPosition);
        String nameOne = studentMission.getNameOne();
        String nameTwo = studentMission.getNameTwo();
        dVar.f23333b.setText(nameOne);
        dVar.f23334c.setText(nameTwo);
        if (C26117w.m106867s(nameTwo)) {
            dVar.f23334c.setVisibility(8);
        } else {
            dVar.f23334c.setVisibility(0);
        }
        if (studentMission.getIsLook() == 1) {
            dVar.f23336e.setVisibility(8);
        } else {
            dVar.f23336e.setVisibility(0);
        }
        C26119y.m106940p(this.f23325b, studentMission.getPicUrl(), dVar.f23332a);
        dVar.f23335d.setText(studentMission.getNameFour());
        dVar.f23337f.setOnClickListener(new a(studentMission));
        return convertView;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int groupPosition) {
        return this.f23324a.get(groupPosition).getChildList().size();
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int groupPosition) {
        return this.f23324a.get(groupPosition).getGroup();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f23324a.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f23325b).inflate(C8207R.layout.student_mission_item_group, (ViewGroup) null);
            bVar = new b(convertView);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        m27227c(bVar, isExpanded, (StudentMissionGroup) getGroup(groupPosition), groupPosition);
        return convertView;
    }

    public C7326j(List<StudentMissionData> missionList, Context mContext) {
        this.f23324a = missionList;
        this.f23325b = mContext;
    }

    /* renamed from: c */
    public final void m27227c(b holder, boolean isExpanded, StudentMissionGroup missionGroup, int position) {
        if (m27226b(position)) {
            holder.f23331c.setVisibility(8);
            return;
        }
        holder.f23331c.setVisibility(0);
        holder.f23329a.setText(missionGroup.getName());
        if (isExpanded) {
            holder.f23330b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.mission_group_close, 0, 0, 0);
        } else {
            holder.f23330b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.mission_group_open, 0, 0, 0);
        }
        holder.f23330b.setVisibility(8);
    }
}
