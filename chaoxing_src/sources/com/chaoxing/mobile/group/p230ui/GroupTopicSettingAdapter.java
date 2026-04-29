package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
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
public class GroupTopicSettingAdapter extends RecyclerView.Adapter<C15165f> {

    /* renamed from: a */
    public final Context f52917a;

    /* renamed from: b */
    public final List<TopicFolder> f52918b;

    /* renamed from: c */
    public InterfaceC15166g f52919c;

    /* renamed from: d */
    public InterfaceC15167h f52920d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingAdapter$a */
    public class ViewOnClickListenerC15160a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f52921a;

        public ViewOnClickListenerC15160a(final TopicFolder val$folder) {
            this.f52921a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (GroupTopicSettingAdapter.this.f52919c != null) {
                GroupTopicSettingAdapter.this.f52919c.mo58620b(this.f52921a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingAdapter$b */
    public class ViewOnLongClickListenerC15161b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f52923a;

        public ViewOnLongClickListenerC15161b(final TopicFolder val$folder) {
            this.f52923a = val$folder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (GroupTopicSettingAdapter.this.f52920d != null) {
                GroupTopicSettingAdapter.this.f52920d.mo58623a(this.f52923a);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingAdapter$c */
    public class ViewOnClickListenerC15162c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f52925a;

        public ViewOnClickListenerC15162c(final TopicFolder val$folder) {
            this.f52925a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupTopicSettingAdapter.this.f52919c.mo58619a(this.f52925a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingAdapter$d */
    public class ViewOnClickListenerC15163d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f52927a;

        public ViewOnClickListenerC15163d(final TopicFolder val$folder) {
            this.f52927a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupTopicSettingAdapter.this.f52919c.mo58622d(this.f52927a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingAdapter$e */
    public class ViewOnClickListenerC15164e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f52929a;

        public ViewOnClickListenerC15164e(final TopicFolder val$folder) {
            this.f52929a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupTopicSettingAdapter.this.f52919c.mo58621c(this.f52929a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingAdapter$f */
    public class C15165f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f52931a;

        /* renamed from: b */
        public final TextView f52932b;

        /* renamed from: c */
        public final TextView f52933c;

        /* renamed from: d */
        public final View f52934d;

        /* renamed from: e */
        public final View f52935e;

        /* renamed from: f */
        public final TextView f52936f;

        /* renamed from: g */
        public final TextView f52937g;

        /* renamed from: h */
        public final TextView f52938h;

        public C15165f(View itemView) {
            super(itemView);
            this.f52931a = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f52932b = (TextView) itemView.findViewById(C8207R.id.tv_topicfolder_delete);
            this.f52933c = (TextView) itemView.findViewById(C8207R.id.tv_topicfolder_updata);
            this.f52934d = itemView.findViewById(C8207R.id.line);
            this.f52935e = itemView.findViewById(C8207R.id.mainview);
            this.f52936f = (TextView) itemView.findViewById(C8207R.id.tv_topicfolder_updata);
            this.f52937g = (TextView) itemView.findViewById(C8207R.id.tv_topicfolder_delete);
            this.f52938h = (TextView) itemView.findViewById(C8207R.id.tv_topicfolder_move);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingAdapter$g */
    public interface InterfaceC15166g {
        /* renamed from: a */
        void mo58619a(TopicFolder folder);

        /* renamed from: b */
        void mo58620b(TopicFolder folder);

        /* renamed from: c */
        void mo58621c(TopicFolder folder);

        /* renamed from: d */
        void mo58622d(TopicFolder folder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingAdapter$h */
    public interface InterfaceC15167h {
        /* renamed from: a */
        void mo58623a(TopicFolder folder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<TopicFolder> list = this.f52918b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: p */
    public void m58627p(C15165f holder, int position) {
        TopicFolder topicFolder = this.f52918b.get(position);
        holder.f52931a.setText(topicFolder.getName());
        holder.f52934d.setVisibility(0);
        holder.f52935e.setOnClickListener(new ViewOnClickListenerC15160a(topicFolder));
        holder.f52935e.setOnLongClickListener(new ViewOnLongClickListenerC15161b(topicFolder));
        if (this.f52919c != null) {
            holder.f52937g.setOnClickListener(new ViewOnClickListenerC15162c(topicFolder));
            holder.f52936f.setOnClickListener(new ViewOnClickListenerC15163d(topicFolder));
            holder.f52938h.setOnClickListener(new ViewOnClickListenerC15164e(topicFolder));
            holder.f52937g.setVisibility(0);
            holder.f52936f.setVisibility(0);
            holder.f52938h.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C15165f onCreateViewHolder(ViewGroup parent, int viewType) {
        TopicFolderListItem topicFolderListItem = (TopicFolderListItem) LayoutInflater.from(this.f52917a).inflate(C8207R.layout.item_topiclist_folder, (ViewGroup) null);
        topicFolderListItem.setCanSlide(true);
        return new C15165f(topicFolderListItem);
    }

    /* renamed from: r */
    public void m58629r(InterfaceC15166g onTopicFolderItemClickListener) {
        this.f52919c = onTopicFolderItemClickListener;
    }

    /* renamed from: s */
    public void m58630s(InterfaceC15167h onTopicFolderItemLongClickListener) {
        this.f52920d = onTopicFolderItemLongClickListener;
    }

    public GroupTopicSettingAdapter(Context context, List<TopicFolder> folders) {
        this.f52917a = context;
        this.f52918b = folders;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m58627p((C15165f) holder, position);
    }
}
