package com.chaoxing.mobile.fanya.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.model.TaskItem;
import com.chaoxing.mobile.webapp.ToolInfo;
import com.chaoxing.mobile.webapp.ToolType;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import p740le.C37446k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectTaskAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f45435a;

    /* renamed from: b */
    public List<TaskItem> f45436b;

    /* renamed from: c */
    public InterfaceC13250g f45437c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.SelectTaskAdapter$a */
    public class ViewOnClickListenerC13244a implements View.OnClickListener {
        public ViewOnClickListenerC13244a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SelectTaskAdapter.this.f45437c != null) {
                SelectTaskAdapter.this.f45437c.mo39206a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.SelectTaskAdapter$b */
    public class ViewOnClickListenerC13245b implements View.OnClickListener {
        public ViewOnClickListenerC13245b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SelectTaskAdapter.this.f45437c != null) {
                SelectTaskAdapter.this.f45437c.mo39208c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.SelectTaskAdapter$c */
    public class ViewOnClickListenerC13246c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f45440a;

        public ViewOnClickListenerC13246c(final int val$position) {
            this.f45440a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelectTaskAdapter.this.f45437c.mo39207b(this.f45440a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.SelectTaskAdapter$d */
    public class C13247d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f45442a;

        /* renamed from: b */
        public ImageView f45443b;

        public C13247d(View view) {
            super(view);
            this.f45442a = (TextView) view.findViewById(C8207R.id.tvTitle);
            this.f45443b = (ImageView) view.findViewById(C8207R.id.iv_logo);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.SelectTaskAdapter$e */
    public class C13248e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f45445a;

        public C13248e(View view) {
            super(view);
            this.f45445a = (TextView) view.findViewById(C8207R.id.tvMore);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.SelectTaskAdapter$f */
    public class C13249f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f45447a;

        /* renamed from: b */
        public ImageView f45448b;

        /* renamed from: c */
        public View f45449c;

        public C13249f(View view) {
            super(view);
            this.f45447a = (TextView) view.findViewById(C8207R.id.tvTitle);
            this.f45448b = (ImageView) view.findViewById(C8207R.id.tvRight);
            this.f45449c = view.findViewById(C8207R.id.divider);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.SelectTaskAdapter$g */
    public interface InterfaceC13250g {
        /* renamed from: a */
        void mo39206a();

        /* renamed from: b */
        void mo39207b(int position);

        /* renamed from: c */
        void mo39208c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f45436b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        TaskItem taskItem = this.f45436b.get(position);
        int type = taskItem.getType();
        TaskItem.ItemType itemType = TaskItem.ItemType.ITEM_TASK;
        if (type == itemType.ordinal() || taskItem.getType() == TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal()) {
            return itemType.ordinal();
        }
        int type2 = taskItem.getType();
        TaskItem.ItemType itemType2 = TaskItem.ItemType.ITEM_LABEL_MORE;
        return type2 == itemType2.ordinal() ? itemType2.ordinal() : TaskItem.ItemType.ITEM_LABEL_1.ordinal();
    }

    /* renamed from: o */
    public final void m50940o(ImageView ivIcon, int iconID, ToolInfo toolInfo) {
        if (toolInfo == null || TextUtils.isEmpty(toolInfo.getLogo())) {
            ComponentCallbacks2C5403c.m17354E(this.f45435a).mo17512p(Integer.valueOf(iconID)).m17547m1(ivIcon);
        } else {
            C26119y.m106942q(this.f45435a, toolInfo.getLogo(), ivIcon, C25727R.drawable.default_cover_bg);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == TaskItem.ItemType.ITEM_LABEL_1.ordinal() ? new C13249f(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.rv_item_list_label, (ViewGroup) null)) : viewType == TaskItem.ItemType.ITEM_LABEL_MORE.ordinal() ? new C13248e(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.rv_item_more_label, (ViewGroup) null)) : new C13247d(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.rv_item_grid_task, (ViewGroup) null));
    }

    /* renamed from: t */
    public void m50945t(InterfaceC13250g onOptionClickListener) {
        this.f45437c = onOptionClickListener;
    }

    public SelectTaskAdapter(Context context, List<TaskItem> list) {
        this.f45435a = context;
        this.f45436b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        TaskItem taskItem = this.f45436b.get(position);
        if (holder instanceof C13247d) {
            m50941p((C13247d) holder, taskItem, position);
        } else if (holder instanceof C13248e) {
            m50944s((C13248e) holder, taskItem);
        } else {
            m50943r((C13249f) holder, taskItem);
        }
    }

    /* renamed from: p */
    public final void m50941p(C13247d holder, TaskItem item, int position) {
        holder.f45443b.setImageResource(C25727R.drawable.default_cover_bg);
        if (item.getType() == TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal()) {
            m50942q(item, holder);
        } else {
            holder.f45442a.setText(item.getTitle());
            holder.f45442a.setTextColor(this.f45435a.getResources().getColor(C25727R.color.color_666666));
            holder.f45443b.setImageResource(item.getIcon());
        }
        if (this.f45437c != null) {
            holder.itemView.setOnClickListener(new ViewOnClickListenerC13246c(position));
        }
    }

    /* renamed from: q */
    public final void m50942q(TaskItem item, C13247d holder) {
        String title;
        String logo;
        holder.f45442a.setTextColor(this.f45435a.getResources().getColor(C25727R.color.color_666666));
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_camera.name())) {
            holder.f45442a.setText(this.f45435a.getResources().getString(C8207R.string.attach_take_pic));
            m50940o(holder.f45443b, C8207R.drawable.ic_course_task_phote, item.getInfo());
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_image.name())) {
            holder.f45442a.setText(this.f45435a.getResources().getString(C8207R.string.attach_picture));
            m50940o(holder.f45443b, C8207R.drawable.ic_course_choose_photo, item.getInfo());
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_cloud.name())) {
            holder.f45442a.setText(this.f45435a.getResources().getString(C8207R.string.attach_yun_pan));
            m50940o(holder.f45443b, C8207R.drawable.ic_course_task_cloud, item.getInfo());
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_video.name())) {
            holder.f45442a.setText(this.f45435a.getResources().getString(C8207R.string.course_video));
            m50940o(holder.f45443b, C8207R.drawable.ic_course_video, item.getInfo());
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_subscribe.name())) {
            holder.f45442a.setText(this.f45435a.getResources().getString(C8207R.string.course_task_subscribe));
            m50940o(holder.f45443b, C8207R.drawable.ic_course_task_subscribe, item.getInfo());
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_note.name())) {
            holder.f45442a.setText(this.f45435a.getResources().getString(C8207R.string.course_task_note));
            m50940o(holder.f45443b, C8207R.drawable.ic_course_task_note, item.getInfo());
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_copy_link.name())) {
            holder.f45442a.setText(this.f45435a.getResources().getString(C8207R.string.course_task_link));
            m50940o(holder.f45443b, C8207R.drawable.ic_course_task_link, item.getInfo());
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_chapter.name())) {
            holder.f45442a.setText(this.f45435a.getResources().getString(C8207R.string.course_task_chapter));
            m50940o(holder.f45443b, C8207R.drawable.ic_course_task_chapter, item.getInfo());
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_clazz_notice.name())) {
            holder.f45442a.setText(this.f45435a.getResources().getString(C8207R.string.course_task_notice));
            m50940o(holder.f45443b, C8207R.drawable.ic_course_task_notice, item.getInfo());
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_course_resource.name())) {
            holder.f45442a.setText(this.f45435a.getResources().getString(C8207R.string.attach_datum));
            m50940o(holder.f45443b, C8207R.drawable.ic_course_task_resource, item.getInfo());
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_class_discuss.name())) {
            holder.f45442a.setText(this.f45435a.getResources().getString(C8207R.string.attach_discuss_mission));
            m50940o(holder.f45443b, C8207R.drawable.ic_course_task_topic_discuss, item.getInfo());
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_discuss.name())) {
            holder.f45442a.setText(this.f45435a.getResources().getString(C8207R.string.course_task_discuss));
            m50940o(holder.f45443b, C8207R.drawable.ic_course_task_discuss, item.getInfo());
            return;
        }
        if (!C26117w.m106852d(item.getTitle(), ToolType.cx_web.name()) && !C26117w.m106852d(item.getTitle(), ToolType.cx_custom_option.name())) {
            return;
        }
        boolean zEquals = Objects.equals(Locale.ENGLISH.getLanguage(), C37446k.m153820g(this.f45435a).getLanguage());
        TextView textView = holder.f45442a;
        ToolInfo info = item.getInfo();
        if (zEquals) {
            title = info.getEnTitle();
        } else {
            title = info.getTitle();
        }
        textView.setText(title);
        if (item.getIcon() > 0) {
            holder.f45443b.setImageResource(item.getIcon());
            return;
        }
        Context context = this.f45435a;
        ToolInfo info2 = item.getInfo();
        if (zEquals) {
            logo = info2.getEnLogo();
        } else {
            logo = info2.getLogo();
        }
        C26119y.m106942q(context, logo, holder.f45443b, C25727R.drawable.default_cover_bg);
    }

    /* renamed from: r */
    public final void m50943r(C13249f holder, TaskItem item) {
        holder.f45447a.setText(item.getTitle());
        holder.f45447a.setTextColor(this.f45435a.getResources().getColor(C8207R.color.color_333333));
        if (item.getType() == TaskItem.ItemType.ITEM_LABEL_1.ordinal()) {
            if (item.getInfo() != null && item.getInfo().getShow() == 0) {
                holder.f45448b.setVisibility(8);
            } else {
                holder.f45448b.setVisibility(0);
            }
            if (item.getInfo() != null) {
                C26119y.m106942q(this.f45435a, item.getInfo().getLogo(), holder.f45448b, C8207R.drawable.ic_course_mission_lib);
            }
            holder.f45449c.setVisibility(8);
            holder.f45448b.setOnClickListener(new ViewOnClickListenerC13245b());
            return;
        }
        holder.f45448b.setVisibility(8);
        holder.f45449c.setVisibility(0);
    }

    /* renamed from: s */
    public final void m50944s(C13248e holder, TaskItem item) {
        holder.f45445a.setText(this.f45435a.getResources().getString(C8207R.string.forward_more));
        holder.f45445a.setOnClickListener(new ViewOnClickListenerC13244a());
    }
}
