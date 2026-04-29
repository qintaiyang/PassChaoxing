package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassPPTAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f42905a;

    /* renamed from: b */
    public List<ClassPPT> f42906b;

    /* renamed from: c */
    public boolean f42907c = false;

    /* renamed from: d */
    public InterfaceC12485b f42908d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        ITEM_TYPE_FOLDER,
        ITEM_TYPE_PPT,
        ITEM_TYPE_FOLDER_UN_TOP,
        ITEM_TYPE_PPT_UN_TOP
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTAdapter$a */
    public class C12484a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ ClassPPT f42914a;

        public C12484a(final ClassPPT val$task) {
            this.f42914a = val$task;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ClassPPTAdapter.this.f42908d.mo48332b(isChecked, this.f42914a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTAdapter$b */
    public interface InterfaceC12485b {
        /* renamed from: a */
        boolean mo48331a(ClassPPT item);

        /* renamed from: b */
        void mo48332b(boolean select, ClassPPT item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTAdapter$c */
    public class C12486c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f42916a;

        /* renamed from: b */
        public TextView f42917b;

        /* renamed from: c */
        public TextView f42918c;

        /* renamed from: d */
        public TextView f42919d;

        /* renamed from: e */
        public TextView f42920e;

        /* renamed from: f */
        public CheckBox f42921f;

        public C12486c(View view) {
            super(view);
            this.f42921f = (CheckBox) this.itemView.findViewById(C8207R.id.cb_selector);
            this.f42916a = (ImageView) view.findViewById(C8207R.id.iv_logo);
            this.f42920e = (TextView) this.itemView.findViewById(C8207R.id.tv_top_tag);
            this.f42917b = (TextView) view.findViewById(C8207R.id.tv_title);
            this.f42918c = (TextView) view.findViewById(C8207R.id.tv_subtitle);
            this.f42919d = (TextView) view.findViewById(C8207R.id.tv_count);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PptHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f42909a;

        /* renamed from: b */
        public TextView f42910b;

        /* renamed from: c */
        public TextView f42911c;

        /* renamed from: d */
        public TextView f42912d;

        /* renamed from: e */
        public CheckBox f42913e;

        public PptHolder(View itemView) {
            super(itemView);
            this.f42909a = (RoundedImageView) itemView.findViewById(C8207R.id.iv_task);
            this.f42910b = (TextView) itemView.findViewById(C8207R.id.tv_task_title);
            this.f42911c = (TextView) itemView.findViewById(C8207R.id.tv_task_content);
            this.f42912d = (TextView) itemView.findViewById(C8207R.id.tv_top_tag);
            this.f42913e = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f42906b.size();
    }

    /* renamed from: o */
    public ClassPPT m48323o(int position) {
        List<ClassPPT> list = this.f42906b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return (viewType == ItemType.ITEM_TYPE_FOLDER.ordinal() || viewType == ItemType.ITEM_TYPE_FOLDER_UN_TOP.ordinal()) ? new C12486c(LayoutInflater.from(this.f42905a).inflate(C8207R.layout.class_ppt_folder_item, (ViewGroup) null)) : new PptHolder(LayoutInflater.from(this.f42905a).inflate(C8207R.layout.class_ppt_item, (ViewGroup) null));
    }

    /* renamed from: p */
    public InterfaceC12485b m48324p() {
        return this.f42908d;
    }

    /* renamed from: q */
    public final void m48325q(PptHolder holder, ClassPPT task) {
        holder.f42913e.setOnCheckedChangeListener(null);
        if (!this.f42907c) {
            holder.f42913e.setVisibility(8);
            return;
        }
        holder.f42913e.setVisibility(0);
        InterfaceC12485b interfaceC12485b = this.f42908d;
        if (interfaceC12485b != null) {
            boolean zMo48331a = interfaceC12485b.mo48331a(task);
            holder.f42913e.setEnabled(true);
            holder.f42913e.setChecked(zMo48331a);
            holder.f42913e.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f42913e.setOnCheckedChangeListener(new C12484a(task));
        }
    }

    /* renamed from: u */
    public void m48329u(InterfaceC12485b onItemOperationCallbacks) {
        this.f42908d = onItemOperationCallbacks;
    }

    /* renamed from: v */
    public void m48330v(boolean select) {
        this.f42907c = select;
    }

    public ClassPPTAdapter(Context context, List<ClassPPT> classTaskList) {
        this.f42905a = context;
        this.f42906b = classTaskList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        ClassPPT classPPTM48323o = m48323o(position);
        if (classPPTM48323o.getType() != 4 && classPPTM48323o.getType() != 7) {
            if (classPPTM48323o.getTopsign() == 1) {
                return ItemType.ITEM_TYPE_PPT_UN_TOP.ordinal();
            }
            return ItemType.ITEM_TYPE_PPT.ordinal();
        }
        if (classPPTM48323o.getTopsign() == 1) {
            return ItemType.ITEM_TYPE_FOLDER_UN_TOP.ordinal();
        }
        return ItemType.ITEM_TYPE_FOLDER.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ClassPPT classPPT = this.f42906b.get(position);
        if (holder instanceof PptHolder) {
            m48326r((PptHolder) holder, classPPT);
        } else if (holder instanceof C12486c) {
            m48327s((C12486c) holder, classPPT);
        }
    }

    /* renamed from: r */
    public final void m48326r(PptHolder holder, ClassPPT task) {
        String title = task.getTitle();
        if (C26117w.m106865q(title)) {
            title = "[" + task.getTypeTitle() + "]";
        }
        holder.f42910b.setText(title);
        if (C26117w.m106867s(task.getSubtitle())) {
            holder.f42911c.setVisibility(8);
        } else {
            holder.f42911c.setVisibility(0);
            holder.f42911c.setText(task.getSubtitle());
        }
        if (task.getTopsign() == 1) {
            holder.f42912d.setVisibility(0);
        } else {
            holder.f42912d.setVisibility(8);
        }
        m48328t(holder, task);
        m48325q(holder, task);
    }

    /* renamed from: s */
    public final void m48327s(C12486c holder, ClassPPT item) {
        if (item.getShareType() == 2) {
            holder.f42916a.setImageResource(C25727R.drawable.ic_folder_private);
            holder.f42918c.setText(this.f42905a.getResources().getString(C8207R.string.cloud_private));
        } else {
            holder.f42916a.setImageResource(C25727R.drawable.ic_cloud_share_folder);
            holder.f42918c.setText(this.f42905a.getResources().getString(C8207R.string.share_to_teacher));
        }
        holder.f42918c.setVisibility(0);
        holder.f42921f.setVisibility(8);
        holder.f42917b.setText(item.getTitle());
        holder.f42919d.setText("");
        if (item.getTopsign() == 1) {
            holder.f42920e.setVisibility(0);
        } else {
            holder.f42920e.setVisibility(8);
        }
    }

    /* renamed from: t */
    public final void m48328t(PptHolder holder, ClassPPT task) {
        int i11;
        int type = task.getType();
        if (type != 1) {
            if (type != 5) {
                if (type != 8) {
                    if (type != 9) {
                        i11 = C8207R.drawable.course_task_default_normal;
                    } else {
                        i11 = C8207R.drawable.ic_word_file;
                    }
                } else {
                    i11 = C8207R.drawable.ic_pdf_file;
                }
            } else {
                i11 = C8207R.drawable.course_task_teach_plan_normal;
            }
        } else {
            i11 = C8207R.drawable.course_task_pptactive_normal;
        }
        if (C33960f.m137137m(task.getLogo())) {
            C33962h.m137154c(this.f42905a, task.getLogo(), holder.f42909a, i11, i11);
        } else {
            holder.f42909a.setImageResource(i11);
        }
    }
}
