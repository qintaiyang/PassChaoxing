package com.chaoxing.mobile.office;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.WiFiBean;
import com.chaoxing.mobile.util.C22766f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WiFiListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: d */
    public static final int f72981d = 0;

    /* renamed from: e */
    public static final int f72982e = 1;

    /* renamed from: a */
    public final List<WiFiBean> f72983a;

    /* renamed from: b */
    public final View.OnClickListener f72984b = new ViewOnClickListenerC19808a();

    /* renamed from: c */
    public InterfaceC19809b f72985c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.WiFiListAdapter$a */
    public class ViewOnClickListenerC19808a implements View.OnClickListener {
        public ViewOnClickListenerC19808a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (WiFiListAdapter.this.f72985c != null) {
                WiFiListAdapter.this.f72985c.mo78289a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiListAdapter$b */
    public interface InterfaceC19809b {
        /* renamed from: a */
        void mo78289a(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiListAdapter$c */
    public static class C19810c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final ImageView f72987a;

        /* renamed from: b */
        public final TextView f72988b;

        /* renamed from: c */
        public final TextView f72989c;

        /* renamed from: d */
        public final View f72990d;

        public C19810c(View itemView) {
            super(itemView);
            this.f72990d = itemView;
            this.f72987a = (ImageView) itemView.findViewById(C8207R.id.selectorIv);
            this.f72988b = (TextView) itemView.findViewById(C8207R.id.wifiName);
            this.f72989c = (TextView) itemView.findViewById(C8207R.id.wifiMacAddress);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f72983a)) {
            return 0;
        }
        return this.f72983a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position == this.f72983a.size() ? 1 : 0;
    }

    /* renamed from: o */
    public void m78288o(InterfaceC19809b onItemClickListener) {
        this.f72985c = onItemClickListener;
    }

    public WiFiListAdapter(List<WiFiBean> wiFiBeans) {
        this.f72983a = wiFiBeans;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C19810c) {
            C19810c c19810c = (C19810c) holder;
            if (!C22766f.m91330a(this.f72983a)) {
                WiFiBean wiFiBean = this.f72983a.get(position);
                c19810c.f72989c.setText(wiFiBean.getWifiMacAddress());
                c19810c.f72988b.setText(wiFiBean.getWifiName());
                c19810c.f72987a.setSelected(wiFiBean.getSelect());
                c19810c.f72990d.setTag(Integer.valueOf(position));
                c19810c.f72990d.setOnClickListener(this.f72984b);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19810c(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_wifi_list, parent, false));
    }
}
