package com.chaoxing.mobile.office;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.BluetoothInfoBean;
import com.chaoxing.mobile.util.C22766f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BluetoothListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<BluetoothInfoBean> f72759a;

    /* renamed from: b */
    public final View.OnClickListener f72760b = new ViewOnClickListenerC19775a();

    /* renamed from: c */
    public InterfaceC19777c f72761c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.BluetoothListAdapter$a */
    public class ViewOnClickListenerC19775a implements View.OnClickListener {
        public ViewOnClickListenerC19775a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (BluetoothListAdapter.this.f72761c != null) {
                BluetoothListAdapter.this.f72761c.mo77977a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.BluetoothListAdapter$b */
    public static class C19776b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final ImageView f72763a;

        /* renamed from: b */
        public final TextView f72764b;

        /* renamed from: c */
        public final TextView f72765c;

        /* renamed from: d */
        public final View f72766d;

        public C19776b(View itemView) {
            super(itemView);
            this.f72766d = itemView;
            this.f72763a = (ImageView) itemView.findViewById(C8207R.id.selectorIv);
            this.f72764b = (TextView) itemView.findViewById(C8207R.id.bluetoothNameTv);
            this.f72765c = (TextView) itemView.findViewById(C8207R.id.macAddressTv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.BluetoothListAdapter$c */
    public interface InterfaceC19777c {
        /* renamed from: a */
        void mo77977a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f72759a)) {
            return 0;
        }
        return this.f72759a.size();
    }

    /* renamed from: o */
    public void m77972o(InterfaceC19777c onItemClickListener) {
        this.f72761c = onItemClickListener;
    }

    public BluetoothListAdapter(List<BluetoothInfoBean> bluetoothListBeans) {
        this.f72759a = bluetoothListBeans;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C19776b) {
            C19776b c19776b = (C19776b) holder;
            if (!C22766f.m91330a(this.f72759a)) {
                BluetoothInfoBean bluetoothInfoBean = this.f72759a.get(position);
                c19776b.f72765c.setText(bluetoothInfoBean.getBluetoothMac());
                c19776b.f72764b.setText(bluetoothInfoBean.getBluetoothName());
                c19776b.f72763a.setSelected(bluetoothInfoBean.isSelect());
                c19776b.f72766d.setTag(Integer.valueOf(position));
                c19776b.f72766d.setOnClickListener(this.f72760b);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19776b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_blue_tooth_list, parent, false));
    }
}
