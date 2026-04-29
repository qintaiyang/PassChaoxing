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
public class HoriClarityAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f95442a;

    /* renamed from: b */
    public List<ClarityItem> f95443b;

    /* renamed from: c */
    public String f95444c;

    /* renamed from: d */
    public InterfaceC25028c f95445d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.view.HoriClarityAdapter$a */
    public class ViewOnClickListenerC25026a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f95446a;

        /* renamed from: b */
        public final /* synthetic */ ClarityItem f95447b;

        public ViewOnClickListenerC25026a(final String val$text, final ClarityItem val$clarityItem) {
            this.f95446a = val$text;
            this.f95447b = val$clarityItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TextUtils.equals(HoriClarityAdapter.this.f95444c, this.f95446a)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            HoriClarityAdapter.this.notifyDataSetChanged();
            if (HoriClarityAdapter.this.f95445d != null) {
                HoriClarityAdapter.this.f95445d.mo102634a(this.f95447b);
            }
            HoriClarityAdapter.this.f95444c = this.f95446a;
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.HoriClarityAdapter$b */
    public class C25027b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f95449a;

        public C25027b(@NonNull View itemView) {
            super(itemView);
            this.f95449a = (TextView) itemView.findViewById(C24946R.id.tvItem);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.HoriClarityAdapter$c */
    public interface InterfaceC25028c {
        /* renamed from: a */
        void mo102634a(ClarityItem clarityItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ClarityItem> list = this.f95443b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C25027b(LayoutInflater.from(this.f95442a).inflate(C24946R.layout.item_clarity_horizon, (ViewGroup) null));
    }

    /* renamed from: q */
    public void m102632q(InterfaceC25028c itemClickListener) {
        this.f95445d = itemClickListener;
    }

    public HoriClarityAdapter(Context context, List<ClarityItem> clarities) {
        this.f95444c = "";
        this.f95442a = context;
        this.f95443b = clarities;
        this.f95444c = context.getString(C24946R.string.clarity_HD);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C25027b c25027b = (C25027b) holder;
        ClarityItem clarityItem = this.f95443b.get(position);
        String clarityString = clarityItem.getClarityString();
        c25027b.f95449a.setText(clarityString);
        if (TextUtils.equals(this.f95444c, clarityString)) {
            c25027b.f95449a.setTextColor(Color.parseColor("#0099ff"));
        } else {
            c25027b.f95449a.setTextColor(-1);
        }
        c25027b.itemView.setOnClickListener(new ViewOnClickListenerC25026a(clarityString, clarityItem));
    }

    /* renamed from: r */
    public void m102633r(ClarityItem clarityItem) {
        this.f95444c = clarityItem.getClarityString();
    }
}
