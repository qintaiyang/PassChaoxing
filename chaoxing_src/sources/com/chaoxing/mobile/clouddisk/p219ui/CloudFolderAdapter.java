package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudFolderAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: e */
    public static final int f35698e = 0;

    /* renamed from: f */
    public static final int f35699f = 1;

    /* renamed from: g */
    public static final int f35700g = 32920;

    /* renamed from: h */
    public static final int f35701h = 32921;

    /* renamed from: i */
    public static final int f35702i = 32919;

    /* renamed from: j */
    public static final int f35703j = 33024;

    /* renamed from: a */
    public Context f35704a;

    /* renamed from: b */
    public List<CloudDiskFile1> f35705b;

    /* renamed from: c */
    public InterfaceC10579g f35706c;

    /* renamed from: d */
    public InterfaceC10576d f35707d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderAdapter$a */
    public class ViewOnLongClickListenerC10573a implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35708a;

        public ViewOnLongClickListenerC10573a(final CloudDiskFile1 val$item) {
            this.f35708a = val$item;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (CloudFolderAdapter.this.f35706c != null) {
                CloudFolderAdapter.this.f35706c.mo40316c(this.f35708a);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderAdapter$b */
    public class ViewOnLongClickListenerC10574b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35710a;

        public ViewOnLongClickListenerC10574b(final CloudDiskFile1 val$item) {
            this.f35710a = val$item;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (CloudFolderAdapter.this.f35706c != null) {
                CloudFolderAdapter.this.f35706c.mo40316c(this.f35710a);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderAdapter$c */
    public class ViewOnClickListenerC10575c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35712a;

        public ViewOnClickListenerC10575c(final CloudDiskFile1 val$item) {
            this.f35712a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CloudFolderAdapter.this.f35707d != null) {
                CloudFolderAdapter.this.f35707d.mo40311a(this.f35712a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderAdapter$d */
    public interface InterfaceC10576d {
        /* renamed from: a */
        void mo40311a(CloudDiskFile1 folder);

        /* renamed from: b */
        boolean mo40312b(CloudDiskFile1 folder);

        /* renamed from: c */
        boolean mo40313c(CloudDiskFile1 folder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderAdapter$e */
    public class C10577e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f35714a;

        /* renamed from: b */
        public View f35715b;

        /* renamed from: c */
        public TextView f35716c;

        /* renamed from: d */
        public CheckBox f35717d;

        public C10577e(View itemView) {
            super(itemView);
            this.f35715b = itemView;
            this.f35714a = (RoundedImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f35716c = (TextView) this.f35715b.findViewById(C8207R.id.tv_name);
            this.f35717d = (CheckBox) this.f35715b.findViewById(C8207R.id.cb_selector);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderAdapter$f */
    public class C10578f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f35719a;

        /* renamed from: b */
        public ImageView f35720b;

        /* renamed from: c */
        public TextView f35721c;

        /* renamed from: d */
        public Button f35722d;

        /* renamed from: e */
        public TextView f35723e;

        /* renamed from: f */
        public View f35724f;

        /* renamed from: g */
        public View f35725g;

        public C10578f(View itemView) {
            super(itemView);
            this.f35719a = itemView;
            this.f35720b = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f35721c = (TextView) this.f35719a.findViewById(C8207R.id.tv_name);
            this.f35722d = (Button) this.f35719a.findViewById(C8207R.id.btn_next);
            this.f35723e = (TextView) this.f35719a.findViewById(C8207R.id.tv_subtitle);
            this.f35724f = this.f35719a.findViewById(C8207R.id.divier1);
            this.f35725g = this.f35719a.findViewById(C8207R.id.divier2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudFolderAdapter$g */
    public interface InterfaceC10579g {
        /* renamed from: a */
        boolean mo40314a(CloudDiskFile1 item);

        /* renamed from: b */
        void mo40315b(boolean select, CloudDiskFile1 item);

        /* renamed from: c */
        void mo40316c(CloudDiskFile1 item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == 0 ? new C10578f(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_cloud_folder_move, parent, false)) : new C10577e(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_cloud_file, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f35705b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f35705b.get(i11).isIsfile() ? 1 : 0;
    }

    /* renamed from: p */
    public CloudDiskFile1 m40306p(int position) {
        return this.f35705b.get(position);
    }

    /* renamed from: q */
    public void m40307q(InterfaceC10576d callbackListener) {
        this.f35707d = callbackListener;
    }

    /* renamed from: r */
    public final void m40308r(C10577e holder, final CloudDiskFile1 item) {
        holder.f35717d.setOnCheckedChangeListener(null);
        holder.f35715b.setOnLongClickListener(new ViewOnLongClickListenerC10573a(item));
        holder.f35717d.setVisibility(8);
        holder.f35716c.setText(item.getName());
        holder.f35714a.setImageResource(C10355f0.m39442E(this.f35704a, item));
    }

    /* renamed from: s */
    public final void m40309s(C10578f holder, final CloudDiskFile1 item) {
        boolean zMo40313c;
        holder.f35719a.setOnLongClickListener(new ViewOnLongClickListenerC10574b(item));
        InterfaceC10576d interfaceC10576d = this.f35707d;
        if (interfaceC10576d != null) {
            boolean zMo40312b = interfaceC10576d.mo40312b(item);
            zMo40313c = this.f35707d.mo40313c(item);
            if (zMo40312b) {
                holder.f35721c.setTextColor(this.f35704a.getResources().getColor(C8207R.color.color_333333));
            } else {
                holder.f35721c.setTextColor(this.f35704a.getResources().getColor(C8207R.color.color_cccccc));
            }
        } else {
            zMo40313c = false;
        }
        holder.f35721c.setText(item.getName());
        holder.f35724f.setVisibility(0);
        holder.f35725g.setVisibility(8);
        holder.f35723e.setVisibility(8);
        if ("-1".equals(item.getObjectId())) {
            holder.f35720b.setVisibility(8);
        } else {
            holder.f35720b.setVisibility(0);
            if (C10355f0.m39473c0(item)) {
                holder.f35722d.setText("");
                holder.f35720b.setImageResource(C25727R.drawable.ic_cloud_other_share_folder);
                holder.f35725g.setVisibility(0);
                holder.f35724f.setVisibility(8);
            } else if (!C26117w.m106852d(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER.name(), item.getRestype())) {
                holder.f35720b.setImageResource(C25727R.drawable.ic_folder_private);
            } else if (item.getShareInfo() == null || !C33960f.m137137m(item.getShareInfo().getOwner()) || Objects.equals(item.getShareInfo().getOwner(), AccountManager.m97946E().m97969F().getPuid())) {
                holder.f35720b.setImageResource(C25727R.drawable.ic_cloud_share_folder);
            } else {
                holder.f35720b.setImageResource(C25727R.drawable.ic_folder_private);
            }
        }
        if (item.isIsempty() || !zMo40313c) {
            holder.f35722d.setVisibility(8);
            return;
        }
        if (C10355f0.m39473c0(item)) {
            holder.f35722d.setText("");
            holder.f35722d.setVisibility(0);
        } else {
            holder.f35722d.setText(this.f35704a.getResources().getString(C8207R.string.common_enter));
            holder.f35722d.setVisibility(0);
            holder.f35722d.setOnClickListener(new ViewOnClickListenerC10575c(item));
        }
    }

    /* renamed from: t */
    public void m40310t(InterfaceC10579g onItemOperationCallbacks) {
        this.f35706c = onItemOperationCallbacks;
    }

    public CloudFolderAdapter(Context context, List<CloudDiskFile1> mList) {
        this.f35704a = context;
        this.f35705b = mList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C10578f) {
            m40309s((C10578f) holder, m40306p(position));
        } else {
            m40308r((C10577e) holder, m40306p(position));
        }
    }
}
