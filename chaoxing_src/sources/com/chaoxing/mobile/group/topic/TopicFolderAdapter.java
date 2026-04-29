package com.chaoxing.mobile.group.topic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.TopicFolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicFolderAdapter extends RecyclerView.Adapter<C14387c> {

    /* renamed from: a */
    public final List<TopicFolder> f49694a;

    /* renamed from: b */
    public InterfaceC14388d f49695b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicFolderAdapter$a */
    public class ViewOnClickListenerC14385a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49696a;

        public ViewOnClickListenerC14385a(final TopicFolder val$folder) {
            this.f49696a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            TopicFolderAdapter.this.f49695b.mo54625c(this.f49696a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicFolderAdapter$b */
    public class ViewOnClickListenerC14386b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49698a;

        public ViewOnClickListenerC14386b(final TopicFolder val$folder) {
            this.f49698a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            TopicFolderAdapter.this.f49695b.mo54623a(this.f49698a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicFolderAdapter$c */
    public class C14387c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f49700a;

        /* renamed from: b */
        public TextView f49701b;

        /* renamed from: c */
        public View f49702c;

        /* renamed from: d */
        public View f49703d;

        public C14387c(View itemView) {
            super(itemView);
            this.f49701b = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f49700a = (TextView) itemView.findViewById(C8207R.id.tvEnter);
            this.f49703d = itemView.findViewById(C8207R.id.ivTag);
            this.f49702c = itemView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicFolderAdapter$d */
    public interface InterfaceC14388d {
        /* renamed from: a */
        void mo54623a(TopicFolder folder);

        /* renamed from: b */
        boolean mo54624b(TopicFolder folder);

        /* renamed from: c */
        void mo54625c(TopicFolder folder);

        /* renamed from: d */
        boolean mo54626d(TopicFolder folder);

        /* renamed from: e */
        boolean mo54627e(TopicFolder folder);

        /* renamed from: f */
        boolean mo54628f(TopicFolder folder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<TopicFolder> list = this.f49694a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m55555o(C14387c holder, int position) {
        TopicFolder topicFolder = this.f49694a.get(position);
        holder.f49700a.setOnClickListener(null);
        InterfaceC14388d interfaceC14388d = this.f49695b;
        if (interfaceC14388d != null) {
            boolean zMo54627e = interfaceC14388d.mo54627e(topicFolder);
            if (this.f49695b.mo54628f(topicFolder) || !this.f49695b.mo54624b(topicFolder) || zMo54627e) {
                holder.f49700a.setVisibility(8);
            } else {
                holder.f49700a.setVisibility(0);
                holder.f49700a.setOnClickListener(new ViewOnClickListenerC14385a(topicFolder));
            }
            if (this.f49695b.mo54626d(topicFolder) || this.f49695b.mo54628f(topicFolder)) {
                holder.f49701b.setTextColor(-7829368);
                holder.f49702c.setOnClickListener(null);
            } else {
                holder.f49701b.setTextColor(-16777216);
                holder.f49702c.setOnClickListener(new ViewOnClickListenerC14386b(topicFolder));
            }
            if (topicFolder.getId() == 0 || zMo54627e) {
                holder.f49703d.setVisibility(8);
            } else {
                holder.f49703d.setVisibility(0);
            }
        } else {
            holder.f49700a.setVisibility(8);
        }
        holder.f49701b.setText(topicFolder.getName());
    }

    /* renamed from: q */
    public void m55557q(InterfaceC14388d onItemClickListener) {
        this.f49695b = onItemClickListener;
    }

    public TopicFolderAdapter(List<TopicFolder> folderList) {
        this.f49694a = folderList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m55555o((C14387c) holder, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C14387c onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C14387c(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_topicfolder, (ViewGroup) null));
    }
}
