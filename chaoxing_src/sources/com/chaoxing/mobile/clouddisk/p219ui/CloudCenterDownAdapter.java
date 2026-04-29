package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudCenterDownAdapter extends RecyclerView.Adapter {

    /* renamed from: b */
    public Context f35446b;

    /* renamed from: c */
    public InterfaceC10483i f35447c;

    /* renamed from: a */
    public List<DownCloudData> f35445a = new ArrayList();

    /* renamed from: d */
    public SparseBooleanArray f35448d = new SparseBooleanArray();

    /* renamed from: e */
    public SparseBooleanArray f35449e = new SparseBooleanArray();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        TYPE_LABEL,
        TYPE_ITEM
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCenterDownAdapter$a */
    public class ViewOnClickListenerC10475a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f35450a;

        public ViewOnClickListenerC10475a(final boolean val$finalPauseAll) {
            this.f35450a = val$finalPauseAll;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CloudCenterDownAdapter.this.f35447c != null) {
                CloudCenterDownAdapter.this.f35447c.mo40013b(this.f35450a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCenterDownAdapter$b */
    public class ViewOnClickListenerC10476b implements View.OnClickListener {
        public ViewOnClickListenerC10476b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CloudCenterDownAdapter.this.f35447c != null) {
                CloudCenterDownAdapter.this.f35447c.mo40015d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCenterDownAdapter$c */
    public class ViewOnClickListenerC10477c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownCloudData f35453a;

        public ViewOnClickListenerC10477c(final DownCloudData val$item) {
            this.f35453a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CloudCenterDownAdapter.this.f35447c != null) {
                CloudCenterDownAdapter.this.f35447c.mo40014c(this.f35453a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCenterDownAdapter$d */
    public class ViewOnClickListenerC10478d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownCloudData f35455a;

        /* renamed from: b */
        public final /* synthetic */ boolean f35456b;

        /* renamed from: c */
        public final /* synthetic */ int f35457c;

        public ViewOnClickListenerC10478d(final DownCloudData val$item, final boolean val$pauseAll, final int val$position) {
            this.f35455a = val$item;
            this.f35456b = val$pauseAll;
            this.f35457c = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CloudCenterDownAdapter.this.f35447c != null) {
                InterfaceC10483i interfaceC10483i = CloudCenterDownAdapter.this.f35447c;
                DownCloudData downCloudData = this.f35455a;
                interfaceC10483i.mo40012a(downCloudData, downCloudData.getDownState(), this.f35456b);
                CloudCenterDownAdapter.this.f35448d.put(this.f35457c, !this.f35456b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCenterDownAdapter$e */
    public class ViewOnClickListenerC10479e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownCloudData f35459a;

        public ViewOnClickListenerC10479e(final DownCloudData val$item) {
            this.f35459a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CloudCenterDownAdapter.this.f35447c != null) {
                CloudCenterDownAdapter.this.f35447c.mo40014c(this.f35459a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCenterDownAdapter$f */
    public class ViewOnClickListenerC10480f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownCloudData f35461a;

        /* renamed from: b */
        public final /* synthetic */ boolean f35462b;

        /* renamed from: c */
        public final /* synthetic */ int f35463c;

        public ViewOnClickListenerC10480f(final DownCloudData val$item, final boolean val$pauseAll, final int val$position) {
            this.f35461a = val$item;
            this.f35462b = val$pauseAll;
            this.f35463c = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CloudCenterDownAdapter.this.f35447c != null) {
                InterfaceC10483i interfaceC10483i = CloudCenterDownAdapter.this.f35447c;
                DownCloudData downCloudData = this.f35461a;
                interfaceC10483i.mo40012a(downCloudData, downCloudData.getDownState(), this.f35462b);
                CloudCenterDownAdapter.this.f35448d.put(this.f35463c, !this.f35462b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCenterDownAdapter$g */
    public class C10481g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f35465a;

        /* renamed from: b */
        public TextView f35466b;

        /* renamed from: c */
        public TextView f35467c;

        /* renamed from: d */
        public TextView f35468d;

        /* renamed from: e */
        public ImageView f35469e;

        /* renamed from: f */
        public ImageView f35470f;

        /* renamed from: g */
        public View f35471g;

        /* renamed from: h */
        public View f35472h;

        /* renamed from: i */
        public ProgressBar f35473i;

        public C10481g(View itemView) {
            super(itemView);
            this.f35465a = (RoundedImageView) itemView.findViewById(C8207R.id.iv_logo);
            this.f35466b = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f35467c = (TextView) itemView.findViewById(C8207R.id.tv_down_progress);
            this.f35468d = (TextView) itemView.findViewById(C8207R.id.tv_down_speed);
            this.f35469e = (ImageView) itemView.findViewById(C8207R.id.iv_delete);
            this.f35470f = (ImageView) itemView.findViewById(C8207R.id.iv_down_state);
            this.f35471g = itemView.findViewById(C8207R.id.iv_delete);
            this.f35472h = itemView.findViewById(C8207R.id.view_pause_start);
            this.f35473i = (ProgressBar) itemView.findViewById(C8207R.id.progress_bar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCenterDownAdapter$h */
    public class C10482h extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f35475a;

        /* renamed from: b */
        public TextView f35476b;

        public C10482h(View itemView) {
            super(itemView);
            this.f35475a = (TextView) itemView.findViewById(C8207R.id.tv_label);
            this.f35476b = (TextView) itemView.findViewById(C8207R.id.tv_right);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCenterDownAdapter$i */
    public interface InterfaceC10483i {
        /* renamed from: a */
        void mo40012a(DownCloudData item, int downState, boolean pauseAll);

        /* renamed from: b */
        void mo40013b(boolean pauseAll);

        /* renamed from: c */
        void mo40014c(DownCloudData item);

        /* renamed from: d */
        void mo40015d();

        /* renamed from: e */
        boolean mo40016e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f35445a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        DownCloudData downCloudData = this.f35445a.get(position);
        return ("-1000".equals(downCloudData.getResId()) || CloudFragment.f35803o1.equals(downCloudData.getResId())) ? ViewType.TYPE_LABEL.ordinal() : ViewType.TYPE_ITEM.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == ViewType.TYPE_LABEL.ordinal()) {
            return new C10482h(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_down_cloud_label, parent, false));
        }
        if (viewType == ViewType.TYPE_ITEM.ordinal()) {
            return new C10481g(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_down_cloud_item, parent, false));
        }
        return null;
    }

    /* renamed from: p */
    public DownCloudData m39990p(int adapterPosition) {
        if (C33960f.m137131g(this.f35445a)) {
            return null;
        }
        return this.f35445a.get(adapterPosition);
    }

    /* renamed from: r */
    public InterfaceC10483i m39992r() {
        return this.f35447c;
    }

    /* renamed from: s */
    public void m39993s(boolean hasTask) {
        this.f35449e.put(0, hasTask);
        notifyDataSetChanged();
    }

    /* renamed from: t */
    public void m39994t(List<DownCloudData> list) {
        this.f35445a.clear();
        this.f35445a.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: u */
    public final void m39995u(C10481g holder, DownCloudData item, int position) {
        int iM39448H = C10355f0.m39448H(this.f35446b, item.getName());
        holder.f35468d.setVisibility(8);
        holder.f35473i.setVisibility(8);
        holder.f35471g.setVisibility(8);
        holder.f35472h.setVisibility(8);
        holder.f35465a.setImageResource(iM39448H);
        holder.f35466b.setText(item.getName());
        String strM41364a = C10849w.m41364a(item.getDownSize());
        if (C33960f.m137127c(strM41364a)) {
            strM41364a = "0";
        }
        if (item.getTotalSize() > 0) {
            holder.f35473i.setProgress((int) ((item.getDownSize() / item.getTotalSize()) * 100.0f));
        }
        String speed = item.getSpeed();
        String strM41364a2 = C10849w.m41364a(item.getTotalSize());
        boolean z11 = this.f35448d.get(position, true);
        if (item.getDownState() == DownCloudData.DownState.STATE_DOWNLOADING.ordinal() || item.getDownState() == DownCloudData.DownState.STATE_PREPARE.ordinal()) {
            holder.f35467c.setText(strM41364a + "/" + strM41364a2);
            holder.f35473i.setProgressDrawable(this.f35446b.getResources().getDrawable(C8207R.drawable.cloud_down_item_progress));
            holder.f35473i.setVisibility(0);
            if (C33960f.m137137m(speed)) {
                holder.f35468d.setText(speed);
            }
            holder.f35468d.setVisibility(0);
            holder.f35469e.setImageResource(C8207R.drawable.cloud_down_cancel);
            holder.f35471g.setVisibility(0);
            holder.f35471g.setOnClickListener(new ViewOnClickListenerC10477c(item));
            holder.f35470f.setImageResource(C8207R.drawable.cloud_down_start);
            holder.f35472h.setVisibility(0);
            holder.f35472h.setOnClickListener(new ViewOnClickListenerC10478d(item, z11, position));
            return;
        }
        if (item.getDownState() != DownCloudData.DownState.STATE_PAUSE.ordinal() && item.getDownState() != DownCloudData.DownState.STATE_ERROR.ordinal()) {
            if (item.getDownState() == DownCloudData.DownState.STATE_COMPLETE.ordinal()) {
                holder.f35467c.setText(strM41364a2);
                holder.f35468d.setVisibility(8);
                holder.f35473i.setVisibility(8);
                holder.f35471g.setVisibility(8);
                holder.f35472h.setVisibility(8);
                return;
            }
            return;
        }
        holder.f35467c.setText(strM41364a + "/" + strM41364a2);
        holder.f35473i.setProgressDrawable(this.f35446b.getResources().getDrawable(C8207R.drawable.cloud_down_item_pause_progress));
        holder.f35473i.setVisibility(0);
        if (C33960f.m137137m(speed)) {
            holder.f35468d.setText(speed);
        }
        holder.f35468d.setVisibility(0);
        holder.f35469e.setImageResource(C8207R.drawable.cloud_down_cancel);
        holder.f35471g.setVisibility(0);
        holder.f35471g.setOnClickListener(new ViewOnClickListenerC10479e(item));
        holder.f35470f.setImageResource(C8207R.drawable.cloud_down_retry);
        holder.f35472h.setVisibility(0);
        holder.f35472h.setOnClickListener(new ViewOnClickListenerC10480f(item, z11, position));
    }

    /* renamed from: v */
    public final void m39996v(C10482h holder, DownCloudData item, int position) {
        boolean zMo40016e;
        if (!"-1000".equals(item.getResId())) {
            if (CloudFragment.f35803o1.equals(item.getResId())) {
                holder.f35475a.setText("下载成功");
                holder.f35476b.setText("清空");
                holder.f35476b.setOnClickListener(new ViewOnClickListenerC10476b());
                return;
            }
            return;
        }
        holder.f35475a.setText("正在下载");
        InterfaceC10483i interfaceC10483i = this.f35447c;
        if (interfaceC10483i != null) {
            zMo40016e = interfaceC10483i.mo40016e();
            if (zMo40016e) {
                holder.f35476b.setText("全部暂停");
            } else {
                holder.f35476b.setText("全部开始");
            }
        } else {
            zMo40016e = false;
        }
        holder.f35476b.setOnClickListener(new ViewOnClickListenerC10475a(zMo40016e));
    }

    /* renamed from: x */
    public void m39998x(InterfaceC10483i optionListener) {
        this.f35447c = optionListener;
    }

    public CloudCenterDownAdapter(Context context) {
        this.f35446b = context;
    }

    /* renamed from: A */
    public void m39988A(DownCloudData updateData) {
        DownCloudData downCloudDataM39991q = m39991q(updateData.getObjectId());
        if (downCloudDataM39991q != null) {
            downCloudDataM39991q.setDownState(updateData.getDownState());
            downCloudDataM39991q.setSpeed("");
            notifyItemChanged(this.f35445a.indexOf(downCloudDataM39991q));
        }
    }

    /* renamed from: B */
    public void m39989B(String tag, long currentOffset, String speed) {
        DownCloudData downCloudDataM39991q = m39991q(tag);
        if (downCloudDataM39991q != null) {
            downCloudDataM39991q.setDownState(DownCloudData.DownState.STATE_DOWNLOADING.ordinal());
            downCloudDataM39991q.setDownSize(currentOffset);
            if (!C33960f.m137127c(speed)) {
                downCloudDataM39991q.setSpeed(speed);
            }
            notifyItemChanged(this.f35445a.indexOf(downCloudDataM39991q));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        DownCloudData downCloudData = this.f35445a.get(position);
        if (viewHolder instanceof C10482h) {
            m39996v((C10482h) viewHolder, downCloudData, position);
        } else if (viewHolder instanceof C10481g) {
            m39995u((C10481g) viewHolder, downCloudData, position);
        }
    }

    /* renamed from: q */
    public final DownCloudData m39991q(String tag) {
        if (C33960f.m137127c(tag)) {
            return null;
        }
        for (DownCloudData downCloudData : this.f35445a) {
            if (Objects.equals(tag, downCloudData.getObjectId())) {
                return downCloudData;
            }
        }
        return null;
    }

    /* renamed from: w */
    public void m39997w(String tag, int totalLength) {
        DownCloudData downCloudDataM39991q = m39991q(tag);
        if (downCloudDataM39991q != null) {
            downCloudDataM39991q.setTotalSize(totalLength);
            notifyDataSetChanged();
        }
    }

    /* renamed from: y */
    public void m39999y(DownCloudData updateData) {
        DownCloudData downCloudDataM39991q = m39991q(updateData.getObjectId());
        if (downCloudDataM39991q != null) {
            downCloudDataM39991q.setDownState(updateData.getDownState());
            downCloudDataM39991q.setSpeed("");
            notifyItemChanged(this.f35445a.indexOf(downCloudDataM39991q));
        }
    }

    /* renamed from: z */
    public void m40000z(DownCloudData updateData) {
        DownCloudData downCloudDataM39991q = m39991q(updateData.getObjectId());
        if (downCloudDataM39991q != null) {
            downCloudDataM39991q.setDownState(updateData.getDownState());
            downCloudDataM39991q.setDownSize(updateData.getDownSize());
            downCloudDataM39991q.setTotalSize(updateData.getTotalSize());
            downCloudDataM39991q.setSpeed("");
            notifyItemChanged(this.f35445a.indexOf(downCloudDataM39991q));
        }
    }
}
