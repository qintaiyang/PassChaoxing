package com.chaoxing.mobile.user.settings;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.user.bean.Certificate;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonalCertificatesAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<Certificate> f84010a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.settings.PersonalCertificatesAdapter$a */
    public static class C22739a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final ImageView f84011a;

        /* renamed from: b */
        public final TextView f84012b;

        public C22739a(@NonNull View itemView) {
            super(itemView);
            this.f84011a = (ImageView) itemView.findViewById(C8207R.id.ivIcon);
            this.f84012b = (TextView) itemView.findViewById(C8207R.id.tvName);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f84010a.size();
    }

    /* renamed from: n */
    public Certificate m91132n(int index) {
        return this.f84010a.get(index);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: o */
    public void m91133o(List<Certificate> certificates) {
        int size = this.f84010a.size();
        this.f84010a.clear();
        if (certificates != null) {
            this.f84010a.addAll(certificates);
        }
        if (size == 0) {
            notifyItemRangeInserted(0, this.f84010a.size());
        } else {
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22739a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_personal_certificate, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C22739a c22739a = (C22739a) holder;
        Certificate certificateM91132n = m91132n(position);
        ComponentCallbacks2C5403c.m17355F(c22739a.f84011a).load(certificateM91132n.getIcon()).m17547m1(c22739a.f84011a);
        c22739a.f84012b.setText(certificateM91132n.getCertificate());
    }
}
