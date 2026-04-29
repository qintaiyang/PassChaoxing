package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.bean.DeviceInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupScreenFeituAdapter extends RecyclerView.Adapter<C16192a> {

    /* renamed from: a */
    public List<DeviceInfo> f57896a;

    /* renamed from: b */
    public DeviceInfo f57897b;

    /* renamed from: c */
    public InterfaceC16193b f57898c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.GroupScreenFeituAdapter$a */
    public static class C16192a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f57899a;

        /* renamed from: b */
        public final CheckBox f57900b;

        /* renamed from: c */
        public final TextView f57901c;

        /* renamed from: d */
        public final TextView f57902d;

        public C16192a(View itemView) {
            super(itemView);
            this.f57899a = itemView;
            this.f57900b = (CheckBox) itemView.findViewById(C8207R.id.select_ip);
            this.f57901c = (TextView) itemView.findViewById(C8207R.id.screen_name);
            this.f57902d = (TextView) itemView.findViewById(C8207R.id.f26736ip);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.GroupScreenFeituAdapter$b */
    public interface InterfaceC16193b {
        /* renamed from: Y0 */
        void mo62579Y0(DeviceInfo screenInfo);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DeviceInfo> list = this.f57896a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m62624o(@NonNull C16192a holder, int position) {
        final DeviceInfo deviceInfo = this.f57896a.get(position);
        holder.f57899a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupScreenFeituAdapter.m62623n(this.f58335a, deviceInfo, view);
            }
        });
        holder.f57900b.setChecked(deviceInfo == this.f57897b);
        holder.f57901c.setText(deviceInfo.devname);
        holder.f57902d.setText(deviceInfo.f116086ip);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C16192a onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C16192a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_group_screen, parent, false));
    }

    /* renamed from: q */
    public void m62626q(InterfaceC16193b onGroupScreenAdapterListener) {
        this.f57898c = onGroupScreenAdapterListener;
    }

    /* renamed from: r */
    public void m62627r(List<DeviceInfo> mDatas) {
        this.f57896a = mDatas;
        notifyDataSetChanged();
    }

    public GroupScreenFeituAdapter(List<DeviceInfo> mDatas) {
        this.f57896a = mDatas;
    }

    /* renamed from: n */
    public static /* synthetic */ void m62623n(GroupScreenFeituAdapter groupScreenFeituAdapter, DeviceInfo deviceInfo, View view) {
        groupScreenFeituAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC16193b interfaceC16193b = groupScreenFeituAdapter.f57898c;
        if (interfaceC16193b != null) {
            if (deviceInfo == groupScreenFeituAdapter.f57897b) {
                deviceInfo = null;
            }
            groupScreenFeituAdapter.f57897b = deviceInfo;
            interfaceC16193b.mo62579Y0(deviceInfo);
        }
        groupScreenFeituAdapter.notifyDataSetChanged();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m62624o((C16192a) holder, position);
    }
}
