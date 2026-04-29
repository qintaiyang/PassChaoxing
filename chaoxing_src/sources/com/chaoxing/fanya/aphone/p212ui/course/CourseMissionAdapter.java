package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.CourseMissionItem;
import com.chaoxing.fanya.common.model.StudentMission;
import com.chaoxing.fanya.common.model.StudentMissionGroup;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseMissionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: e */
    public static final int f22380e = 24720;

    /* renamed from: f */
    public static final int f22381f = 24721;

    /* renamed from: a */
    public List<CourseMissionItem> f22382a;

    /* renamed from: b */
    public Context f22383b;

    /* renamed from: c */
    public InterfaceC7073f f22384c;

    /* renamed from: d */
    public boolean f22385d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        MISSION_GROUP,
        MISSION
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseMissionAdapter$a */
    public class ViewOnClickListenerC7068a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CourseMissionItem f22386a;

        public ViewOnClickListenerC7068a(final CourseMissionItem val$item) {
            this.f22386a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseMissionAdapter.this.f22384c != null) {
                CourseMissionAdapter.this.f22384c.mo26168b(this.f22386a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseMissionAdapter$b */
    public class ViewOnClickListenerC7069b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CourseMissionItem f22388a;

        public ViewOnClickListenerC7069b(final CourseMissionItem val$item) {
            this.f22388a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseMissionAdapter.this.f22384c != null) {
                CourseMissionAdapter.this.f22384c.mo26167a(this.f22388a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseMissionAdapter$c */
    public class ViewOnClickListenerC7070c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CourseMissionItem f22390a;

        public ViewOnClickListenerC7070c(final CourseMissionItem val$item) {
            this.f22390a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseMissionAdapter.this.f22384c != null) {
                CourseMissionAdapter.this.f22384c.mo26167a(this.f22390a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseMissionAdapter$f */
    public interface InterfaceC7073f {
        /* renamed from: a */
        void mo26167a(CourseMissionItem item);

        /* renamed from: b */
        void mo26168b(CourseMissionItem item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseMissionAdapter$d */
    public static class C7071d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f22392a;

        /* renamed from: b */
        public TextView f22393b;

        /* renamed from: c */
        public TextView f22394c;

        /* renamed from: d */
        public View f22395d;

        public C7071d(View itemView) {
            super(itemView);
            this.f22392a = itemView;
            this.f22393b = (TextView) itemView.findViewById(C8207R.id.tv_group);
            this.f22394c = (TextView) itemView.findViewById(C8207R.id.tv_fold);
            this.f22395d = itemView.findViewById(C8207R.id.divider);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseMissionAdapter$e */
    public static class C7072e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f22396a;

        /* renamed from: b */
        public RoundedImageView f22397b;

        /* renamed from: c */
        public RoundedImageView f22398c;

        /* renamed from: d */
        public TextView f22399d;

        /* renamed from: e */
        public TextView f22400e;

        /* renamed from: f */
        public TextView f22401f;

        /* renamed from: g */
        public TextView f22402g;

        /* renamed from: h */
        public View f22403h;

        public C7072e(View itemView) {
            super(itemView);
            this.f22396a = itemView;
            this.f22400e = (TextView) itemView.findViewById(C8207R.id.tv_mission_content);
            this.f22399d = (TextView) itemView.findViewById(C8207R.id.tv_mission_name);
            this.f22397b = (RoundedImageView) itemView.findViewById(C8207R.id.iv_mission);
            this.f22398c = (RoundedImageView) itemView.findViewById(C8207R.id.iv_video_play);
            this.f22401f = (TextView) itemView.findViewById(C8207R.id.mission_time);
            this.f22402g = (TextView) itemView.findViewById(C8207R.id.tv_mission_tip);
            this.f22403h = itemView.findViewById(C8207R.id.divider);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f22382a.size();
    }

    /* renamed from: o */
    public Object m26161o(int position) {
        return this.f22382a.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == ItemType.MISSION_GROUP.ordinal() ? new C7071d(LayoutInflater.from(this.f22383b).inflate(C8207R.layout.item_mission_group, parent, false)) : new C7072e(LayoutInflater.from(this.f22383b).inflate(C8207R.layout.item_student_task, parent, false));
    }

    /* renamed from: p */
    public final void m26162p(C7072e holder, final CourseMissionItem item) {
        if (this.f22385d) {
            holder.f22403h.setVisibility(0);
        } else {
            holder.f22403h.setVisibility(8);
        }
        StudentMission mission = item.getMission();
        String nameOne = mission.getNameOne();
        String nameTwo = mission.getNameTwo();
        holder.f22399d.setText(nameOne);
        if (C26117w.m106867s(nameTwo)) {
            holder.f22400e.setVisibility(8);
        } else {
            holder.f22400e.setText(nameTwo);
            holder.f22400e.setVisibility(0);
        }
        if (mission.getIsLook() == 1) {
            holder.f22402g.setVisibility(8);
        } else {
            holder.f22402g.setVisibility(0);
        }
        m26164r(holder, item);
        String nameFour = mission.getNameFour();
        if (C26117w.m106865q(nameFour)) {
            holder.f22401f.setVisibility(8);
        } else {
            holder.f22401f.setVisibility(0);
            holder.f22401f.setText(nameFour);
        }
        holder.f22396a.setOnClickListener(new ViewOnClickListenerC7070c(item));
    }

    /* renamed from: q */
    public final void m26163q(C7071d holder, final CourseMissionItem item) {
        if (this.f22385d) {
            holder.f22395d.setVisibility(0);
        } else {
            holder.f22395d.setVisibility(8);
        }
        StudentMissionGroup group = item.getGroup();
        if (group.getId() == 2) {
            holder.f22394c.setVisibility(0);
            holder.f22394c.setText(this.f22383b.getResources().getString(C8207R.string.mission_fold));
        } else {
            holder.f22394c.setVisibility(8);
        }
        holder.f22393b.setText(group.getName());
        holder.f22394c.setOnClickListener(new ViewOnClickListenerC7068a(item));
        holder.f22392a.setOnClickListener(new ViewOnClickListenerC7069b(item));
        holder.f22392a.setVisibility(8);
    }

    /* renamed from: s */
    public void m26165s(boolean showDivider) {
        this.f22385d = showDivider;
    }

    /* renamed from: t */
    public void m26166t(InterfaceC7073f onItemOptionListener) {
        this.f22384c = onItemOptionListener;
    }

    public CourseMissionAdapter(Context context, List<CourseMissionItem> list) {
        this.f22382a = list;
        this.f22383b = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (((CourseMissionItem) m26161o(position)).getType() == 24720) {
            return ItemType.MISSION_GROUP.ordinal();
        }
        return ItemType.MISSION.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        CourseMissionItem courseMissionItem = (CourseMissionItem) m26161o(position);
        if (holder instanceof C7071d) {
            m26163q((C7071d) holder, courseMissionItem);
        } else {
            m26162p((C7072e) holder, courseMissionItem);
        }
    }

    /* renamed from: r */
    public final void m26164r(C7072e holder, CourseMissionItem item) {
        StudentMission mission = item.getMission();
        int missionIcon = CourseMissionItem.getMissionIcon(mission.getStatus(), mission.getActiveType());
        holder.f22398c.setVisibility(8);
        if (mission.getActiveType() == 44) {
            if (C26117w.m106865q(mission.getPicUrl())) {
                holder.f22397b.setImageResource(missionIcon);
                return;
            }
            Context context = this.f22383b;
            String picUrl = mission.getPicUrl();
            RoundedImageView roundedImageView = holder.f22397b;
            int i11 = C8207R.drawable.ic_default_image;
            C26119y.m106944r(context, picUrl, roundedImageView, i11, i11);
            if (mission.getResourceType() == 1004) {
                holder.f22398c.setVisibility(0);
                return;
            } else {
                holder.f22398c.setVisibility(8);
                return;
            }
        }
        if (C33960f.m137137m(mission.getPicUrl())) {
            C26119y.m106944r(this.f22383b, mission.getPicUrl(), holder.f22397b, missionIcon, missionIcon);
        } else {
            holder.f22397b.setImageResource(missionIcon);
        }
    }
}
