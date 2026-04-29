package com.chaoxing.videoplayer.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ClarityAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f95404a;

    /* renamed from: b */
    public List<ClarityItem> f95405b;

    /* renamed from: c */
    public String f95406c;

    /* renamed from: d */
    public InterfaceC25023c f95407d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.view.ClarityAdapter$a */
    public class ViewOnClickListenerC25021a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f95408a;

        /* renamed from: b */
        public final /* synthetic */ ClarityItem f95409b;

        public ViewOnClickListenerC25021a(final String val$text, final ClarityItem val$clarityItem) {
            this.f95408a = val$text;
            this.f95409b = val$clarityItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TextUtils.equals(ClarityAdapter.this.f95406c, this.f95408a)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            ClarityAdapter.this.notifyDataSetChanged();
            if (ClarityAdapter.this.f95407d != null) {
                ClarityAdapter.this.f95407d.mo102603a(this.f95409b);
            }
            ClarityAdapter.this.f95406c = this.f95408a;
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.ClarityAdapter$b */
    public class C25022b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f95411a;

        public C25022b(@NonNull View itemView) {
            super(itemView);
            this.f95411a = (TextView) itemView.findViewById(C24946R.id.tvItem);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.ClarityAdapter$c */
    public interface InterfaceC25023c {
        /* renamed from: a */
        void mo102603a(ClarityItem clarityItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ClarityItem> list = this.f95405b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C25022b(LayoutInflater.from(this.f95404a).inflate(C24946R.layout.item_rv_video_clarity, parent, false));
    }

    /* renamed from: q */
    public void m102623q(InterfaceC25023c itemClickListener) {
        this.f95407d = itemClickListener;
    }

    /* renamed from: r */
    public void m102624r(ClarityItem clarityItem) {
        if (clarityItem != null) {
            this.f95406c = clarityItem.getClarityString();
        }
    }

    public ClarityAdapter(Context context, List<ClarityItem> clarities) {
        this.f95406c = "";
        this.f95404a = context;
        this.f95405b = clarities;
        this.f95406c = context.getString(C24946R.string.clarity_MD);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C25022b c25022b = (C25022b) holder;
        ClarityItem clarityItem = this.f95405b.get(position);
        String clarityString = clarityItem.getClarityString();
        c25022b.f95411a.setText(clarityString);
        if (TextUtils.equals(this.f95406c, clarityString)) {
            c25022b.f95411a.setTextColor(Color.parseColor("#0099ff"));
        } else {
            c25022b.f95411a.setTextColor(-1);
        }
        c25022b.itemView.setOnClickListener(new ViewOnClickListenerC25021a(clarityString, clarityItem));
    }
}
