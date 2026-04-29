package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.bean.CloudApplyRecord;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.util.C22785o0;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudApplyRecordListAdapter extends RecyclerView.Adapter {

    /* renamed from: d */
    public static final int f35318d = 0;

    /* renamed from: e */
    public static final int f35319e = 1;

    /* renamed from: a */
    public Context f35320a;

    /* renamed from: b */
    public List<CloudApplyRecord> f35321b;

    /* renamed from: c */
    public InterfaceC10438e f35322c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordListAdapter$a */
    public class ViewOnClickListenerC10434a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f35323a;

        /* renamed from: b */
        public final /* synthetic */ CloudApplyRecord f35324b;

        /* renamed from: c */
        public final /* synthetic */ C10437d f35325c;

        public ViewOnClickListenerC10434a(final int val$position, final CloudApplyRecord val$record, final C10437d val$holder) {
            this.f35323a = val$position;
            this.f35324b = val$record;
            this.f35325c = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CloudApplyRecordListAdapter.this.f35322c != null) {
                CloudApplyRecordListAdapter.this.f35322c.mo39857a(this.f35323a, this.f35324b);
                if (this.f35324b.isExpanded()) {
                    this.f35325c.f35339b.setImageResource(C8207R.drawable.gray_ic_up_reply);
                } else {
                    this.f35325c.f35339b.setImageResource(C8207R.drawable.gray_ic_down_reply);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordListAdapter$b */
    public class ViewOnClickListenerC10435b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f35327a;

        /* renamed from: b */
        public final /* synthetic */ CloudApplyRecord f35328b;

        public ViewOnClickListenerC10435b(final int val$position, final CloudApplyRecord val$item) {
            this.f35327a = val$position;
            this.f35328b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CloudApplyRecordListAdapter.this.f35322c.mo39858b(this.f35327a, this.f35328b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordListAdapter$c */
    public class C10436c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f35330a;

        /* renamed from: b */
        public ImageView f35331b;

        /* renamed from: c */
        public View f35332c;

        /* renamed from: d */
        public TextView f35333d;

        /* renamed from: e */
        public ImageView f35334e;

        /* renamed from: f */
        public TextView f35335f;

        /* renamed from: g */
        public TextView f35336g;

        public C10436c(View itemView) {
            super(itemView);
            this.f35332c = itemView;
            this.f35330a = (RoundedImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f35331b = (ImageView) this.f35332c.findViewById(C8207R.id.iv_play);
            this.f35333d = (TextView) this.f35332c.findViewById(C8207R.id.tv_name);
            this.f35334e = (ImageView) this.f35332c.findViewById(C8207R.id.iv_download_tag);
            this.f35335f = (TextView) this.f35332c.findViewById(C8207R.id.tv_size);
            this.f35336g = (TextView) this.f35332c.findViewById(C8207R.id.tv_duration);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordListAdapter$d */
    public class C10437d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f35338a;

        /* renamed from: b */
        public AppCompatImageView f35339b;

        /* renamed from: c */
        public View f35340c;

        public C10437d(View view) {
            super(view);
            this.f35338a = (TextView) view.findViewById(C8207R.id.tv_node_title);
            this.f35339b = (AppCompatImageView) view.findViewById(C8207R.id.iv_status);
            this.f35340c = view.findViewById(C8207R.id.v_divider);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordListAdapter$e */
    public interface InterfaceC10438e {
        /* renamed from: a */
        void mo39857a(int position, CloudApplyRecord record);

        /* renamed from: b */
        void mo39858b(int position, CloudApplyRecord record);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        if (viewType == 0) {
            return new C10437d(LayoutInflater.from(this.f35320a).inflate(C8207R.layout.item_author_record_node, (ViewGroup) null));
        }
        if (viewType == 1) {
            return new C10436c(LayoutInflater.from(this.f35320a).inflate(C8207R.layout.item_cloud_file_author_record, (ViewGroup) null));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<CloudApplyRecord> list = this.f35321b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* renamed from: o */
    public CloudApplyRecord m39863o(int position) {
        List<CloudApplyRecord> list = this.f35321b;
        if (list != null) {
            return list.get(position);
        }
        return null;
    }

    /* renamed from: p */
    public final void m39864p(C10436c holder, final CloudApplyRecord item, int position) {
        holder.f35335f.setVisibility(8);
        holder.f35334e.setVisibility(8);
        holder.f35333d.setText("");
        if (item.getFileInfo() != null) {
            holder.f35333d.setText(item.getFileInfo().getName());
            holder.f35335f.setVisibility(8);
            try {
                String strM91434a = C26117w.m106852d(item.getFileInfo().getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name()) ? C22785o0.m91434a(Long.parseLong(item.getFileInfo().getUploadDate())) : C10849w.m41364a(Double.parseDouble(item.getFileInfo().getSize()));
                if (C26117w.m106865q(strM91434a)) {
                    holder.f35335f.setVisibility(8);
                } else {
                    holder.f35335f.setText(strM91434a);
                    holder.f35335f.setVisibility(0);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (item.getAuditStatus() == 2 && item.getAuditType() == 2) {
                holder.f35334e.setVisibility(0);
                if (this.f35322c != null) {
                    holder.f35334e.setOnClickListener(new ViewOnClickListenerC10435b(position, item));
                }
            }
            m39866r(holder, item.getFileInfo());
            m39869u(holder, item.getFileInfo());
        }
    }

    /* renamed from: q */
    public void m39865q(List<CloudApplyRecord> authSettings) {
        this.f35321b.clear();
        this.f35321b.addAll(authSettings);
        notifyDataSetChanged();
    }

    /* renamed from: r */
    public final void m39866r(C10436c holder, CloudDiskFile1 item) {
        holder.f35336g.setVisibility(8);
        if ((C10355f0.m39513w0(item) || C10355f0.m39455N(item)) && item.getDuration() > 0) {
            holder.f35336g.setText(TimeFormatter.m31327f(item.getDuration() * 1000, TimeFormatter.Format.TT, 2));
            holder.f35336g.setVisibility(0);
        }
    }

    /* renamed from: s */
    public final void m39867s(int position, CloudApplyRecord record, C10437d holder) {
        holder.f35338a.setText(record.getLayerName());
        holder.f35339b.setVisibility(8);
        if (C26117w.m106852d(record.getLayerName(), "已通过")) {
            holder.f35340c.setVisibility(8);
        } else {
            holder.f35340c.setVisibility(0);
        }
        holder.itemView.setOnClickListener(new ViewOnClickListenerC10434a(position, record, holder));
        ArrayList<CloudApplyRecord> arrayList = record.childList;
        if (arrayList == null || arrayList.isEmpty()) {
            holder.f35339b.setVisibility(8);
            return;
        }
        holder.f35339b.setVisibility(0);
        if (record.isExpanded()) {
            holder.f35339b.setImageResource(C8207R.drawable.gray_ic_up_reply);
        } else {
            holder.f35339b.setImageResource(C8207R.drawable.gray_ic_down_reply);
        }
    }

    /* renamed from: t */
    public void m39868t(InterfaceC10438e onOptionSelectedListener) {
        this.f35322c = onOptionSelectedListener;
    }

    /* renamed from: u */
    public final void m39869u(C10436c holder, CloudDiskFile1 item) {
        int iM39442E = C10355f0.m39442E(this.f35320a, item);
        String thumbnail = item.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39466Y(item) || C10355f0.m39513w0(item)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        if (C10355f0.m39513w0(item)) {
            holder.f35331b.setVisibility(0);
        } else {
            holder.f35331b.setVisibility(8);
        }
        C26119y.m106944r(this.f35320a, strM39434A, holder.f35330a, iM39442E, iM39442E);
    }

    public CloudApplyRecordListAdapter(Context context, ArrayList<CloudApplyRecord> mCloudList) {
        this.f35320a = context;
        this.f35321b = mCloudList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (m39863o(position).layer != 1) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        CloudApplyRecord cloudApplyRecordM39863o = m39863o(position);
        if (cloudApplyRecordM39863o.layer == 1) {
            m39867s(position, cloudApplyRecordM39863o, (C10437d) holder);
        } else {
            m39864p((C10436c) holder, cloudApplyRecordM39863o, position);
        }
    }
}
