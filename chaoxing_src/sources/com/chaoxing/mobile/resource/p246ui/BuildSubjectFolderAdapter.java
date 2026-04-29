package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BuildSubjectFolderAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public int f78287a = 0;

    /* renamed from: b */
    public int f78288b = 1;

    /* renamed from: c */
    public Context f78289c;

    /* renamed from: d */
    public List<Resource> f78290d;

    /* renamed from: e */
    public InterfaceC21300e f78291e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderAdapter$a */
    public class ViewOnClickListenerC21296a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f78292a;

        public ViewOnClickListenerC21296a(final Resource val$resource) {
            this.f78292a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (BuildSubjectFolderAdapter.this.f78291e != null) {
                BuildSubjectFolderAdapter.this.f78291e.mo84083a(this.f78292a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderAdapter$b */
    public class ViewOnClickListenerC21297b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f78294a;

        public ViewOnClickListenerC21297b(final Resource val$resource) {
            this.f78294a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (BuildSubjectFolderAdapter.this.f78291e != null) {
                BuildSubjectFolderAdapter.this.f78291e.mo84086d(this.f78294a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderAdapter$c */
    public class ViewOnClickListenerC21298c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f78296a;

        public ViewOnClickListenerC21298c(final Resource val$resource) {
            this.f78296a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (BuildSubjectFolderAdapter.this.f78291e != null) {
                BuildSubjectFolderAdapter.this.f78291e.mo84084b(this.f78296a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderAdapter$d */
    public static class C21299d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f78298a;

        /* renamed from: b */
        public ImageView f78299b;

        /* renamed from: c */
        public TextView f78300c;

        /* renamed from: d */
        public TextView f78301d;

        public C21299d(View itemView) {
            super(itemView);
            this.f78298a = itemView;
            this.f78299b = (ImageView) itemView.findViewById(C8207R.id.ivIcon);
            this.f78300c = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f78301d = (TextView) itemView.findViewById(C8207R.id.tv_top);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderAdapter$e */
    public interface InterfaceC21300e {
        /* renamed from: a */
        void mo84083a(Resource resource);

        /* renamed from: b */
        void mo84084b(Resource resource);

        /* renamed from: c */
        void mo84085c(Resource resource);

        /* renamed from: d */
        void mo84086d(Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderAdapter$f */
    public static class C21301f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f78302a;

        /* renamed from: b */
        public RoundedImageView f78303b;

        /* renamed from: c */
        public TextView f78304c;

        /* renamed from: d */
        public TextView f78305d;

        /* renamed from: e */
        public TextView f78306e;

        /* renamed from: f */
        public TextView f78307f;

        /* renamed from: g */
        public TextView f78308g;

        public C21301f(View itemView) {
            super(itemView);
            this.f78302a = itemView;
            this.f78303b = (RoundedImageView) itemView.findViewById(C8207R.id.ivIcon);
            this.f78305d = (TextView) itemView.findViewById(C8207R.id.tvTitle);
            this.f78306e = (TextView) itemView.findViewById(C8207R.id.tvTop);
            this.f78307f = (TextView) itemView.findViewById(C8207R.id.tvContent);
            this.f78308g = (TextView) itemView.findViewById(C8207R.id.tvCollection);
            this.f78304c = (TextView) itemView.findViewById(C8207R.id.tvTagSelf);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Resource> list = this.f78290d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return C26117w.m106852d(this.f78290d.get(position).getCataid(), "100000017") ? this.f78288b : this.f78287a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == this.f78287a ? new C21301f(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_buildsubject_resource, parent, false)) : new C21299d(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_share_buildself_folder, parent, false));
    }

    /* renamed from: q */
    public void m84078q(InterfaceC21300e onItemClickListener) {
        this.f78291e = onItemClickListener;
    }

    public BuildSubjectFolderAdapter(Context context, List<Resource> list) {
        this.f78289c = context;
        this.f78290d = list;
    }

    /* renamed from: o */
    public final void m84076o(C21299d holder, final Resource resource) {
        Object contents = resource.getContents();
        if (contents instanceof FolderInfo) {
            holder.f78300c.setText(((FolderInfo) contents).getFolderName());
            holder.f78299b.setImageResource(C25727R.drawable.ic_folder_private);
            if (resource.getTopsign() == 1) {
                holder.f78301d.setVisibility(0);
            } else {
                holder.f78301d.setVisibility(8);
            }
            holder.f78298a.setOnClickListener(new ViewOnClickListenerC21298c(resource));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C21301f) {
            m84077p((C21301f) holder, this.f78290d.get(position));
        } else if (holder instanceof C21299d) {
            m84076o((C21299d) holder, this.f78290d.get(position));
        }
    }

    /* renamed from: p */
    public final void m84077p(C21301f holder, final Resource resource) {
        holder.f78304c.setVisibility(8);
        holder.f78306e.setVisibility(8);
        Object contents = resource.getContents();
        if (contents instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) contents;
            C26119y.m106942q(this.f78289c, ImageUrlBuilder.m98169l(appInfo.getLogoUrl()).m98180k(120).m98171b(), holder.f78303b, C25727R.drawable.ic_resource_default);
            if (appInfo.getOtherConfigs() != null && C26117w.m106852d(appInfo.getOtherConfigs().m31654a(), AccountManager.m97946E().m97969F().getPuid())) {
                holder.f78304c.setVisibility(0);
            }
            holder.f78305d.setText(appInfo.getName());
            holder.f78307f.setText(appInfo.getAuthor());
            if (resource.getTopsign() == 1) {
                holder.f78306e.setVisibility(0);
            }
            holder.f78308g.setText("收藏");
            holder.f78308g.setTextColor(-16737793);
            holder.f78308g.setBackgroundResource(C8207R.drawable.border_radius_blue);
            holder.f78308g.setOnClickListener(new ViewOnClickListenerC21296a(resource));
            holder.f78302a.setOnClickListener(new ViewOnClickListenerC21297b(resource));
        }
    }
}
