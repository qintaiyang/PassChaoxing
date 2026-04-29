package com.chaoxing.mobile.resource;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FolderChooserAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f76446a;

    /* renamed from: b */
    public List<Resource> f76447b;

    /* renamed from: c */
    public InterfaceC20819c f76448c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.FolderChooserAdapter$a */
    public class ViewOnClickListenerC20817a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76449a;

        public ViewOnClickListenerC20817a(final Resource val$folder) {
            this.f76449a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (FolderChooserAdapter.this.f76448c != null) {
                FolderChooserAdapter.this.f76448c.mo82309c(this.f76449a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.FolderChooserAdapter$c */
    public interface InterfaceC20819c {
        /* renamed from: a */
        boolean mo82307a(Resource folder);

        /* renamed from: b */
        boolean mo82308b(Resource folder);

        /* renamed from: c */
        void mo82309c(Resource folder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.FolderChooserAdapter$b */
    public static class C20818b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f76451a;

        /* renamed from: b */
        public ImageView f76452b;

        /* renamed from: c */
        public TextView f76453c;

        /* renamed from: d */
        public TextView f76454d;

        /* renamed from: e */
        public TextView f76455e;

        public C20818b(View itemView) {
            super(itemView);
            this.f76451a = itemView;
            this.f76452b = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f76453c = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f76454d = (TextView) itemView.findViewById(C8207R.id.tv_content);
            this.f76455e = (TextView) itemView.findViewById(C8207R.id.tv_next);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f76447b.size();
    }

    /* renamed from: o */
    public Resource m82304o(int position) {
        return this.f76447b.get(position);
    }

    /* renamed from: q */
    public void m82306q(InterfaceC20819c onItemOperationListener) {
        this.f76448c = onItemOperationListener;
    }

    public FolderChooserAdapter(Context context, List<Resource> folderList) {
        this.f76446a = context;
        this.f76447b = folderList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m82305p((C20818b) holder, m82304o(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C20818b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_resource_folder_chooser_adapter, parent, false));
    }

    /* renamed from: p */
    public final void m82305p(C20818b holder, final Resource folder) {
        String string;
        boolean zMo82307a;
        if (((FolderInfo) folder.getContents()).getCfid() == -1) {
            holder.f76453c.setText(((FolderInfo) folder.getContents()).getFolderName());
            InterfaceC20819c interfaceC20819c = this.f76448c;
            if (interfaceC20819c != null && interfaceC20819c.mo82308b(folder)) {
                holder.f76453c.setTextColor(-6710887);
            } else {
                holder.f76453c.setTextColor(-13421773);
            }
            holder.f76452b.setVisibility(8);
            holder.f76454d.setVisibility(8);
            holder.f76455e.setVisibility(4);
            return;
        }
        int shareType = ((FolderInfo) folder.getContents()).getShareType();
        int i11 = C25727R.drawable.ic_folder_private;
        if (shareType == 0) {
            string = this.f76446a.getString(C8207R.string.note_SharewithPublic);
            i11 = C25727R.drawable.ic_cloud_share_folder;
        } else if (shareType == 2) {
            string = this.f76446a.getString(C8207R.string.bookCollections_Private);
            i11 = C25727R.drawable.ic_folder_private;
        } else if (shareType == 3) {
            string = this.f76446a.getString(C8207R.string.note_SharewithFriends);
            i11 = C25727R.drawable.ic_cloud_share_folder;
        } else {
            string = null;
        }
        holder.f76453c.setText(((FolderInfo) folder.getContents()).getFolderName());
        InterfaceC20819c interfaceC20819c2 = this.f76448c;
        if (interfaceC20819c2 != null && interfaceC20819c2.mo82308b(folder)) {
            holder.f76453c.setTextColor(-6710887);
        } else {
            holder.f76453c.setTextColor(-13421773);
        }
        holder.f76452b.setImageResource(i11);
        holder.f76452b.setVisibility(0);
        holder.f76454d.setText(string);
        holder.f76454d.setVisibility(0);
        InterfaceC20819c interfaceC20819c3 = this.f76448c;
        if (interfaceC20819c3 != null) {
            zMo82307a = interfaceC20819c3.mo82307a(folder);
        } else {
            zMo82307a = false;
        }
        if (zMo82307a) {
            holder.f76455e.setVisibility(0);
            holder.f76455e.setOnClickListener(new ViewOnClickListenerC20817a(folder));
        } else {
            holder.f76455e.setVisibility(4);
            holder.f76455e.setOnClickListener(null);
        }
    }
}
