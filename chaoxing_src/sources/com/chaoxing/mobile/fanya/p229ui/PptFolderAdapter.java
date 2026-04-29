package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PptFolderAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f44419a;

    /* renamed from: b */
    public List<ClassPPT> f44420b;

    /* renamed from: c */
    public InterfaceC12946b f44421c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderAdapter$a */
    public class ViewOnClickListenerC12945a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassPPT f44422a;

        public ViewOnClickListenerC12945a(final ClassPPT val$item) {
            this.f44422a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (PptFolderAdapter.this.f44421c != null) {
                PptFolderAdapter.this.f44421c.mo50005a(this.f44422a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderAdapter$b */
    public interface InterfaceC12946b {
        /* renamed from: a */
        void mo50005a(ClassPPT item);

        /* renamed from: b */
        boolean mo50006b(ClassPPT item);

        /* renamed from: c */
        boolean mo50007c(ClassPPT item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderAdapter$c */
    public class C12947c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f44424a;

        /* renamed from: b */
        public TextView f44425b;

        /* renamed from: c */
        public TextView f44426c;

        /* renamed from: d */
        public Button f44427d;

        public C12947c(View view) {
            super(view);
            this.f44424a = (ImageView) view.findViewById(C8207R.id.iv_logo);
            this.f44425b = (TextView) view.findViewById(C8207R.id.tv_title);
            this.f44426c = (TextView) view.findViewById(C8207R.id.tv_subtitle);
            this.f44427d = (Button) view.findViewById(C8207R.id.btnNext);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f44420b.size();
    }

    /* renamed from: o */
    public ClassPPT m50001o(int position) {
        List<ClassPPT> list = this.f44420b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C12947c(LayoutInflater.from(this.f44419a).inflate(C8207R.layout.ppt_folder_item, (ViewGroup) null));
    }

    /* renamed from: p */
    public InterfaceC12946b m50002p() {
        return this.f44421c;
    }

    /* renamed from: q */
    public final void m50003q(C12947c holder, ClassPPT item) {
        holder.f44425b.setText(item.getTitle());
        InterfaceC12946b interfaceC12946b = this.f44421c;
        if (interfaceC12946b != null) {
            if (interfaceC12946b.mo50006b(item)) {
                holder.f44427d.setVisibility(0);
            } else {
                holder.f44427d.setVisibility(8);
            }
            if (this.f44421c.mo50007c(item)) {
                holder.f44425b.setTextColor(this.f44419a.getResources().getColor(C8207R.color.color_333333));
            } else {
                holder.f44425b.setTextColor(this.f44419a.getResources().getColor(C25727R.color.gray_b2b2b2));
            }
        }
        if (item.getAid() == -1) {
            holder.f44424a.setVisibility(8);
        } else {
            holder.f44424a.setVisibility(0);
            if (item.getShareType() == 2) {
                holder.f44424a.setImageResource(C25727R.drawable.ic_folder_private);
                holder.f44426c.setText(this.f44419a.getResources().getString(C8207R.string.cloud_private));
            } else {
                holder.f44424a.setImageResource(C25727R.drawable.ic_cloud_share_folder);
                holder.f44426c.setText(this.f44419a.getResources().getString(C8207R.string.share_to_teacher));
            }
        }
        holder.f44426c.setVisibility(8);
        holder.f44427d.setOnClickListener(new ViewOnClickListenerC12945a(item));
    }

    /* renamed from: r */
    public void m50004r(InterfaceC12946b onItemOperationCallbacks) {
        this.f44421c = onItemOperationCallbacks;
    }

    public PptFolderAdapter(Context context, List<ClassPPT> classTaskList) {
        this.f44419a = context;
        this.f44420b = classTaskList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ClassPPT classPPT = this.f44420b.get(position);
        if (holder instanceof C12947c) {
            m50003q((C12947c) holder, classPPT);
        }
    }
}
