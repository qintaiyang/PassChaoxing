package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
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
public class ClassPPTEditAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f42923a;

    /* renamed from: b */
    public List<ClassPPT> f42924b;

    /* renamed from: c */
    public InterfaceC12489c f42925c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTEditAdapter$a */
    public class ViewOnTouchListenerC12487a implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ ClassTaskHolder f42933a;

        public ViewOnTouchListenerC12487a(final ClassTaskHolder val$holder) {
            this.f42933a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getActionMasked() == 0 && ClassPPTEditAdapter.this.f42925c != null) {
                ClassPPTEditAdapter.this.f42925c.mo48340b(this.f42933a);
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTEditAdapter$b */
    public class C12488b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ ClassPPT f42935a;

        public C12488b(final ClassPPT val$task) {
            this.f42935a = val$task;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (ClassPPTEditAdapter.this.f42925c != null) {
                ClassPPTEditAdapter.this.f42925c.mo48341c(this.f42935a, isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPPTEditAdapter$c */
    public interface InterfaceC12489c {
        /* renamed from: a */
        boolean mo48339a(ClassPPT resource);

        /* renamed from: b */
        void mo48340b(RecyclerView.ViewHolder viewHolder);

        /* renamed from: c */
        void mo48341c(ClassPPT resource, boolean isChecked);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ClassTaskHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f42926a;

        /* renamed from: b */
        public CheckBox f42927b;

        /* renamed from: c */
        public TextView f42928c;

        /* renamed from: d */
        public TextView f42929d;

        /* renamed from: e */
        public TextView f42930e;

        /* renamed from: f */
        public ImageView f42931f;

        /* renamed from: g */
        public View f42932g;

        public ClassTaskHolder(View itemView) {
            super(itemView);
            this.f42926a = (RoundedImageView) itemView.findViewById(C8207R.id.iv_task);
            this.f42928c = (TextView) itemView.findViewById(C8207R.id.tv_task_title);
            this.f42929d = (TextView) itemView.findViewById(C8207R.id.tv_task_content);
            this.f42930e = (TextView) itemView.findViewById(C8207R.id.tv_task_time);
            this.f42931f = (ImageView) itemView.findViewById(C8207R.id.iv_sort);
            this.f42927b = (CheckBox) itemView.findViewById(C8207R.id.cb_select);
            this.f42932g = itemView.findViewById(C8207R.id.rl_content);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f42924b.size();
    }

    /* renamed from: o */
    public ClassPPT m48334o(int position) {
        List<ClassPPT> list = this.f42924b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ClassTaskHolder(LayoutInflater.from(this.f42923a).inflate(C8207R.layout.class_task_edit_item, (ViewGroup) null));
    }

    /* renamed from: p */
    public final void m48335p(ClassTaskHolder holder, ClassPPT task) {
        holder.f42927b.setButtonDrawable(C25727R.drawable.checkbox_group_member);
        holder.f42927b.setOnCheckedChangeListener(null);
        InterfaceC12489c interfaceC12489c = this.f42925c;
        holder.f42927b.setChecked(interfaceC12489c != null ? interfaceC12489c.mo48339a(task) : false);
        holder.f42927b.setOnCheckedChangeListener(new C12488b(task));
    }

    /* renamed from: s */
    public void m48338s(InterfaceC12489c onItemOperationListener) {
        this.f42925c = onItemOperationListener;
    }

    public ClassPPTEditAdapter(Context context, List<ClassPPT> classTaskList) {
        this.f42923a = context;
        this.f42924b = classTaskList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ClassPPT classPPT = this.f42924b.get(position);
        if (holder instanceof ClassTaskHolder) {
            m48336q((ClassTaskHolder) holder, classPPT);
        }
    }

    /* renamed from: q */
    public final void m48336q(ClassTaskHolder holder, ClassPPT task) {
        String title = task.getTitle();
        if (C26117w.m106865q(title)) {
            title = "[" + task.getTypeTitle() + "]";
        }
        holder.f42928c.setText(title);
        holder.f42932g.setVisibility(8);
        holder.f42929d.setText(task.getTjTitle());
        m48337r(holder, task);
        m48335p(holder, task);
        holder.f42931f.setOnTouchListener(new ViewOnTouchListenerC12487a(holder));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0024  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m48337r(ClassTaskHolder holder, ClassPPT task) {
        int i11;
        int type = task.getType();
        if (type != 1) {
            if (type != 4) {
                if (type != 5) {
                    if (type != 7) {
                        if (type != 8) {
                            if (type != 9) {
                                i11 = C8207R.drawable.course_task_default_normal;
                            } else {
                                i11 = C8207R.drawable.ic_word_file;
                            }
                        } else {
                            i11 = C8207R.drawable.ic_pdf_file;
                        }
                    }
                } else {
                    i11 = C8207R.drawable.course_task_teach_plan_normal;
                }
            } else if (task.getShareType() == 2) {
                i11 = C25727R.drawable.ic_folder_private;
            } else {
                i11 = C25727R.drawable.ic_cloud_share_folder;
            }
        } else {
            i11 = C8207R.drawable.course_task_pptactive_normal;
        }
        if (C33960f.m137137m(task.getLogo())) {
            C33962h.m137154c(this.f42923a, task.getLogo(), holder.f42926a, i11, i11);
        } else {
            holder.f42926a.setImageResource(i11);
        }
    }
}
