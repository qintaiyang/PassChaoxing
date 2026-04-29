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
public class BluetoothManagerListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<BluetoothInfoBean> f72767a;

    /* renamed from: b */
    public boolean f72768b;

    /* renamed from: c */
    public final View.OnClickListener f72769c = new ViewOnClickListenerC19778a();

    /* renamed from: d */
    public InterfaceC19780c f72770d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.BluetoothManagerListAdapter$a */
    public class ViewOnClickListenerC19778a implements View.OnClickListener {
        public ViewOnClickListenerC19778a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (BluetoothManagerListAdapter.this.f72770d != null) {
                BluetoothManagerListAdapter.this.f72770d.mo77987a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.BluetoothManagerListAdapter$b */
    public static class C19779b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final ImageView f72772a;

        /* renamed from: b */
        public final TextView f72773b;

        /* renamed from: c */
        public final TextView f72774c;

        /* renamed from: d */
        public final TextView f72775d;

        /* renamed from: e */
        public final TextView f72776e;

        /* renamed from: f */
        public final View f72777f;

        public C19779b(View itemView) {
            super(itemView);
            this.f72777f = itemView;
            this.f72772a = (ImageView) itemView.findViewById(C8207R.id.selectorIv);
            this.f72773b = (TextView) itemView.findViewById(C8207R.id.bluetoothNameTv);
            this.f72774c = (TextView) itemView.findViewById(C8207R.id.macAddressTv);
            this.f72775d = (TextView) itemView.findViewById(C8207R.id.indexTv);
            this.f72776e = (TextView) itemView.findViewById(C8207R.id.unameTv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.BluetoothManagerListAdapter$c */
    public interface InterfaceC19780c {
        /* renamed from: a */
        void mo77987a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f72767a)) {
            return 0;
        }
        return this.f72767a.size();
    }

    /* renamed from: o */
    public void m77979o(boolean isBatchDelete) {
        this.f72768b = isBatchDelete;
        notifyDataSetChanged();
    }

    /* renamed from: p */
    public void m77980p(InterfaceC19780c onItemClickListener) {
        this.f72770d = onItemClickListener;
    }

    public BluetoothManagerListAdapter(List<BluetoothInfoBean> bluetoothListBeans) {
        this.f72767a = bluetoothListBeans;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C19779b) {
            C19779b c19779b = (C19779b) holder;
            if (!C22766f.m91330a(this.f72767a)) {
                BluetoothInfoBean bluetoothInfoBean = this.f72767a.get(position);
                c19779b.f72774c.setText(bluetoothInfoBean.getBluetoothMac());
                c19779b.f72773b.setText(bluetoothInfoBean.getBluetoothName());
                c19779b.f72772a.setSelected(bluetoothInfoBean.isSelect());
                c19779b.f72776e.setText(bluetoothInfoBean.getUname());
                c19779b.f72775d.setText(String.valueOf(position + 1));
                c19779b.f72772a.setVisibility(8);
                c19779b.f72776e.setVisibility(0);
                if (this.f72768b) {
                    c19779b.f72776e.setVisibility(8);
                    c19779b.f72772a.setVisibility(0);
                }
                c19779b.f72777f.setTag(Integer.valueOf(position));
                c19779b.f72777f.setOnClickListener(this.f72769c);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19779b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_blue_tooth_manager_list, parent, false));
    }
}
