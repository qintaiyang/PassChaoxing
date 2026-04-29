package com.chaoxing.mobile.study.account;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NationalCodeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: d */
    public static final int f81458d = 1;

    /* renamed from: e */
    public static final int f81459e = 2;

    /* renamed from: a */
    public List<NationalCode> f81460a;

    /* renamed from: b */
    public boolean f81461b;

    /* renamed from: c */
    public InterfaceC22068d f81462c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.NationalCodeAdapter$a */
    public class ViewOnClickListenerC22065a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NationalCode f81463a;

        public ViewOnClickListenerC22065a(final NationalCode val$code) {
            this.f81463a = val$code;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NationalCodeAdapter.this.f81462c != null) {
                NationalCodeAdapter.this.f81462c.mo87966a(this.f81463a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.NationalCodeAdapter$d */
    public interface InterfaceC22068d {
        /* renamed from: a */
        void mo87966a(NationalCode code);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        return viewType == 1 ? new C22067c(LayoutInflater.from(viewGroup.getContext()).inflate(C8207R.layout.item_national_code_indicator, viewGroup, false)) : new C22066b(LayoutInflater.from(viewGroup.getContext()).inflate(C8207R.layout.item_national_code, viewGroup, false));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.NationalCodeAdapter$b */
    public static class C22066b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f81465a;

        /* renamed from: b */
        public TextView f81466b;

        public C22066b(@NonNull View itemView) {
            super(itemView);
            this.f81465a = (TextView) itemView.findViewById(C8207R.id.tv_country);
            this.f81466b = (TextView) itemView.findViewById(C8207R.id.tv_code);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.NationalCodeAdapter$c */
    public static class C22067c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f81467a;

        public C22067c(@NonNull View itemView) {
            super(itemView);
            this.f81467a = (TextView) itemView.findViewById(C8207R.id.tv_indicator);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<NationalCode> list = this.f81460a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public NationalCode m87968o(int position) {
        return this.f81460a.get(position);
    }

    /* renamed from: p */
    public void m87969p(InterfaceC22068d mClickListener) {
        this.f81462c = mClickListener;
    }

    public NationalCodeAdapter(List<NationalCode> codeList, boolean isChineseLanguage) {
        this.f81460a = codeList;
        this.f81461b = isChineseLanguage;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (m87968o(position).getCode() == null) {
            return 1;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        NationalCode nationalCodeM87968o = m87968o(position);
        if (getItemViewType(position) == 1) {
            ((C22067c) viewHolder).f81467a.setText(nationalCodeM87968o.getIndicator());
            return;
        }
        C22066b c22066b = (C22066b) viewHolder;
        if (this.f81461b) {
            c22066b.f81465a.setText(nationalCodeM87968o.getZh());
        } else {
            c22066b.f81465a.setText(nationalCodeM87968o.getEn());
        }
        c22066b.f81466b.setText("+" + nationalCodeM87968o.getCode());
        c22066b.itemView.setOnClickListener(new ViewOnClickListenerC22065a(nationalCodeM87968o));
    }
}
