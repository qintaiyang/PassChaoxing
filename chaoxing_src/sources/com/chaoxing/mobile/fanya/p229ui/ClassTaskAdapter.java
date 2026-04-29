package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.CourseMissionItem;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassTaskAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public boolean f43257a;

    /* renamed from: b */
    public Context f43258b;

    /* renamed from: c */
    public List<ClassTaskItem> f43259c;

    /* renamed from: d */
    public String f43260d;

    /* renamed from: e */
    public InterfaceC12610h f43261e;

    /* renamed from: f */
    public SparseArray f43262f = new SparseArray();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        ITEM_TYPE_GROUP,
        ITEM_TYPE_TASK,
        ITEM_TYPE_PPT,
        ITEM_TYPE_TASK_UN_START,
        ITEM_TYPE_TASK_GROUP,
        ITEM_TYPE_TASK_EMPTY
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskAdapter$a */
    public class ViewOnClickListenerC12603a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassTaskItem f43273a;

        /* renamed from: b */
        public final /* synthetic */ int f43274b;

        public ViewOnClickListenerC12603a(final ClassTaskItem val$taskGroup, final int val$position) {
            this.f43273a = val$taskGroup;
            this.f43274b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ClassTaskAdapter.this.f43261e != null) {
                ClassTaskAdapter.this.f43261e.mo48818b(this.f43273a, this.f43274b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskAdapter$b */
    public class ViewOnClickListenerC12604b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassTask f43276a;

        public ViewOnClickListenerC12604b(final ClassTask val$task) {
            this.f43276a = val$task;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ClassTaskAdapter.this.f43261e != null) {
                ClassTaskAdapter.this.f43261e.mo48819c(this.f43276a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskAdapter$c */
    public class ViewOnClickListenerC12605c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassTask f43278a;

        public ViewOnClickListenerC12605c(final ClassTask val$task) {
            this.f43278a = val$task;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ClassTaskAdapter.this.f43261e != null) {
                ClassTaskAdapter.this.f43261e.mo48819c(this.f43278a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskAdapter$d */
    public class ViewOnClickListenerC12606d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassTask f43280a;

        public ViewOnClickListenerC12606d(final ClassTask val$task) {
            this.f43280a = val$task;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ClassTaskAdapter.this.f43261e != null) {
                ClassTaskAdapter.this.f43261e.mo48819c(this.f43280a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskAdapter$e */
    public class C12607e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f43282a;

        /* renamed from: b */
        public TextView f43283b;

        /* renamed from: c */
        public View f43284c;

        public C12607e(View view) {
            super(view);
            this.f43282a = (TextView) this.itemView.findViewById(C8207R.id.tv_group);
            this.f43283b = (TextView) this.itemView.findViewById(C8207R.id.tv_fold);
            this.f43284c = this.itemView.findViewById(C8207R.id.rl_content);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskAdapter$f */
    public class C12608f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f43286a;

        /* renamed from: b */
        public TextView f43287b;

        /* renamed from: c */
        public View f43288c;

        public C12608f(View view) {
            super(view);
            this.f43286a = (TextView) this.itemView.findViewById(C8207R.id.tv_group);
            this.f43287b = (TextView) this.itemView.findViewById(C8207R.id.tv_fold);
            this.f43288c = this.itemView.findViewById(C8207R.id.rl_content);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskAdapter$g */
    public class C12609g extends RecyclerView.ViewHolder {
        public C12609g(View view) {
            super(view);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskAdapter$h */
    public interface InterfaceC12610h {
        /* renamed from: a */
        void mo48817a(ClassTask task);

        /* renamed from: b */
        void mo48818b(ClassTaskItem fold, int position);

        /* renamed from: c */
        void mo48819c(ClassTask task);

        /* renamed from: d */
        void mo48820d(boolean fold);
    }

    public ClassTaskAdapter(Context context, List<ClassTaskItem> classTaskList) {
        this.f43257a = false;
        this.f43258b = context;
        this.f43259c = classTaskList;
        this.f43257a = false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ClassTaskHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f43263a;

        /* renamed from: b */
        public RoundedImageView f43264b;

        /* renamed from: c */
        public TextView f43265c;

        /* renamed from: d */
        public TextView f43266d;

        /* renamed from: e */
        public TextView f43267e;

        /* renamed from: f */
        public TextView f43268f;

        /* renamed from: g */
        public View f43269g;

        /* renamed from: h */
        public ImageView f43270h;

        /* renamed from: i */
        public ImageView f43271i;

        /* renamed from: j */
        public TextView f43272j;

        public ClassTaskHolder(View itemView) {
            super(itemView);
            this.f43263a = (RoundedImageView) itemView.findViewById(C8207R.id.iv_task);
            this.f43264b = (RoundedImageView) itemView.findViewById(C8207R.id.iv_video_play);
            this.f43265c = (TextView) itemView.findViewById(C8207R.id.tv_task_title);
            this.f43266d = (TextView) itemView.findViewById(C8207R.id.tv_task_content);
            this.f43267e = (TextView) itemView.findViewById(C8207R.id.tv_task_time);
            this.f43268f = (TextView) itemView.findViewById(C8207R.id.tv_status);
            this.f43269g = itemView.findViewById(C8207R.id.rl_content);
            this.f43270h = (ImageView) itemView.findViewById(C8207R.id.iv_code1);
            this.f43271i = (ImageView) itemView.findViewById(C8207R.id.iv_code2);
            this.f43272j = (TextView) itemView.findViewById(C8207R.id.tv_red_point);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ClassTaskItem> list;
        if (this.f43257a || !((list = this.f43259c) == null || list.size() == 0)) {
            return this.f43259c.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.f43259c.isEmpty()) {
            return ItemType.ITEM_TYPE_TASK_EMPTY.ordinal();
        }
        ClassTaskItem classTaskItem = this.f43259c.get(position);
        return classTaskItem.getItemType() == ClassTaskItem.ITEM_TYPE_GROUP ? ItemType.ITEM_TYPE_GROUP.ordinal() : (classTaskItem.getItemType() == ClassTaskItem.ITEM_TYPE_TASK || classTaskItem.getItemType() == ClassTaskItem.ITEM_TYPE_PPT) ? (classTaskItem.getClassTask() == null || classTaskItem.getClassTask().getStatus() != 0) ? ItemType.ITEM_TYPE_TASK.ordinal() : ItemType.ITEM_TYPE_TASK_UN_START.ordinal() : ItemType.ITEM_TYPE_TASK_GROUP.ordinal();
    }

    /* renamed from: o */
    public ClassTaskItem m48806o(int position) {
        List<ClassTaskItem> list = this.f43259c;
        if (list == null || list.size() == 0) {
            return null;
        }
        return this.f43259c.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return (viewType == ItemType.ITEM_TYPE_TASK.ordinal() || viewType == ItemType.ITEM_TYPE_TASK_UN_START.ordinal() || viewType == ItemType.ITEM_TYPE_PPT.ordinal()) ? new ClassTaskHolder(LayoutInflater.from(this.f43258b).inflate(C8207R.layout.class_task_item, (ViewGroup) null)) : viewType == ItemType.ITEM_TYPE_GROUP.ordinal() ? new C12607e(LayoutInflater.from(this.f43258b).inflate(C8207R.layout.item_task_group, (ViewGroup) null)) : viewType == ItemType.ITEM_TYPE_TASK_EMPTY.ordinal() ? new C12607e(LayoutInflater.from(this.f43258b).inflate(C8207R.layout.item_task_empty, (ViewGroup) null)) : new C12608f(LayoutInflater.from(this.f43258b).inflate(C8207R.layout.item_task_label_group, (ViewGroup) null));
    }

    /* renamed from: s */
    public void m48810s(InterfaceC12610h onOptionListener) {
        this.f43261e = onOptionListener;
    }

    /* renamed from: u */
    public final void m48812u(ClassTaskHolder holder, ClassTask task) {
        holder.f43270h.setVisibility(8);
        holder.f43271i.setVisibility(8);
        if (task.getStatus() == 2) {
            if (task.getActivityTranMode() == 2) {
                holder.f43270h.setVisibility(0);
            } else {
                holder.f43270h.setVisibility(8);
            }
        } else if (task.getActivityTranMode() == 2) {
            holder.f43271i.setVisibility(0);
        } else {
            holder.f43271i.setVisibility(8);
        }
        holder.f43271i.setOnClickListener(new ViewOnClickListenerC12604b(task));
        holder.f43271i.setOnClickListener(new ViewOnClickListenerC12605c(task));
        holder.f43270h.setOnClickListener(new ViewOnClickListenerC12606d(task));
    }

    /* renamed from: v */
    public void m48813v(String keyword) {
        this.f43260d = keyword;
    }

    /* renamed from: w */
    public final void m48814w(C12607e holder, TaskGroup task) {
        holder.f43284c.setVisibility(8);
        holder.itemView.setVisibility(8);
    }

    /* renamed from: x */
    public final void m48815x(C12608f holder, ClassTaskItem taskGroup, int position) {
        holder.f43288c.setVisibility(0);
        holder.itemView.setVisibility(0);
        holder.f43287b.setVisibility(0);
        if (taskGroup.isFold()) {
            holder.f43287b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.mission_group_open, 0, 0, 0);
        } else {
            holder.f43287b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.mission_group_close, 0, 0, 0);
        }
        holder.f43287b.setOnClickListener(new ViewOnClickListenerC12603a(taskGroup, position));
        holder.f43286a.setText(taskGroup.getTaskGroup().getName());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (this.f43259c.size() > 0) {
            ClassTaskItem classTaskItem = this.f43259c.get(position);
            if (holder instanceof ClassTaskHolder) {
                if (classTaskItem.getItemType() == ClassTaskItem.ITEM_TYPE_PPT) {
                    m48811t((ClassTaskHolder) holder, classTaskItem.getClassPPT());
                    return;
                } else {
                    m48808q((ClassTaskHolder) holder, classTaskItem.getClassTask());
                    return;
                }
            }
            if (holder instanceof C12607e) {
                m48814w((C12607e) holder, classTaskItem.getTaskGroup());
            } else if (holder instanceof C12608f) {
                m48815x((C12608f) holder, classTaskItem, position);
            }
        }
    }

    /* renamed from: p */
    public final CharSequence m48807p(String text, String keyword) {
        if (!C26117w.m106867s(keyword) && !C26117w.m106867s(text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
            String lowerCase = text.toLowerCase();
            String lowerCase2 = keyword.toLowerCase();
            int iIndexOf = lowerCase.indexOf(lowerCase2);
            while (iIndexOf >= 0) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.f43258b, C8207R.color.chaoxing_blue)), iIndexOf, keyword.length() + iIndexOf, 33);
                iIndexOf = lowerCase.indexOf(lowerCase2, iIndexOf + keyword.length());
            }
            return spannableStringBuilder;
        }
        return text;
    }

    /* renamed from: q */
    public final void m48808q(ClassTaskHolder holder, ClassTask task) {
        String typeTitle = task.getTypeTitle();
        if (C26117w.m106865q(typeTitle)) {
            typeTitle = "[" + task.getTitle() + "]";
        }
        holder.f43265c.setText(m48807p(typeTitle, this.f43260d));
        if (task.getStatus() == 0) {
            holder.f43269g.setVisibility(8);
        } else if (task.getStatus() == 1) {
            if (C26117w.m106867s(task.getTjTitle())) {
                holder.f43269g.setVisibility(8);
            } else {
                holder.f43269g.setVisibility(0);
                holder.f43266d.setText(m48807p(task.getTjTitle(), this.f43260d));
            }
            holder.f43267e.setText("");
            holder.f43267e.setVisibility(8);
        } else {
            if (C26117w.m106867s(task.getTjTitle())) {
                holder.f43269g.setVisibility(8);
            } else {
                holder.f43269g.setVisibility(0);
                holder.f43266d.setText(m48807p(task.getTjTitle(), this.f43260d));
            }
            holder.f43267e.setText(task.getStartends());
            holder.f43267e.setVisibility(0);
        }
        m48812u(holder, task);
        m48816y(holder, task);
        int missionIcon = CourseMissionItem.getMissionIcon(task.getStatus(), task.getActiveType());
        if (task.getActiveType() == 44) {
            if (C26117w.m106865q(task.getLogo())) {
                holder.f43263a.setImageResource(missionIcon);
                return;
            }
            Context context = this.f43258b;
            String logo = task.getLogo();
            RoundedImageView roundedImageView = holder.f43263a;
            int i11 = C8207R.drawable.ic_default_image;
            C26119y.m106944r(context, logo, roundedImageView, i11, i11);
            if (task.getResourceType() == 1004) {
                holder.f43264b.setVisibility(0);
                return;
            } else {
                holder.f43264b.setVisibility(8);
                return;
            }
        }
        holder.f43264b.setVisibility(8);
        if (C33960f.m137137m(task.getLogo())) {
            C26119y.m106944r(this.f43258b, task.getLogo(), holder.f43263a, missionIcon, missionIcon);
        } else {
            holder.f43263a.setImageResource(missionIcon);
        }
    }

    /* renamed from: r */
    public final void m48809r(ClassTaskHolder holder, ClassPPT task) {
        int i11;
        if (task.getType() != 1) {
            i11 = C8207R.drawable.course_task_default_normal;
        } else {
            i11 = C8207R.drawable.course_task_pptactive_normal;
        }
        holder.f43263a.setImageResource(i11);
    }

    /* renamed from: t */
    public final void m48811t(ClassTaskHolder holder, ClassPPT ppt) {
        String title = ppt.getTitle();
        if (C26117w.m106865q(title)) {
            title = "[" + ppt.getTypeTitle() + "]";
        }
        holder.f43265c.setText(m48807p(title, this.f43260d));
        if (C26117w.m106867s(ppt.getTjTitle())) {
            holder.f43269g.setVisibility(8);
        } else {
            holder.f43269g.setVisibility(0);
        }
        holder.f43266d.setText(m48807p(ppt.getTjTitle(), this.f43260d));
        holder.f43267e.setVisibility(8);
        m48809r(holder, ppt);
    }

    /* renamed from: y */
    public final void m48816y(ClassTaskHolder holder, ClassTask task) {
        if (task.getStatus() == 2) {
            holder.f43268f.setVisibility(8);
            holder.f43272j.setVisibility(8);
            return;
        }
        holder.f43268f.setVisibility(8);
        if (task.getStatus() == 0) {
            holder.f43268f.setVisibility(0);
            holder.f43268f.setText(C8207R.string.task_status_un_start);
            holder.f43272j.setVisibility(8);
        } else if (task.getStatus() == 1) {
            holder.f43268f.setVisibility(8);
            if (task.getActiveType() != 44) {
                holder.f43272j.setVisibility(8);
            } else {
                holder.f43272j.setVisibility(8);
            }
        }
    }

    public ClassTaskAdapter(Context context, List<ClassTaskItem> classTaskList, int mFrom) {
        this.f43257a = false;
        this.f43258b = context;
        this.f43259c = classTaskList;
        this.f43257a = mFrom == 37654;
    }
}
