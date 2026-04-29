package com.chaoxing.mobile.player.course;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HoriClarityAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f75493a;

    /* renamed from: b */
    public List<ClarityItem> f75494b;

    /* renamed from: c */
    public String f75495c;

    /* renamed from: d */
    public InterfaceC20517c f75496d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.HoriClarityAdapter$a */
    public class ViewOnClickListenerC20515a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f75497a;

        /* renamed from: b */
        public final /* synthetic */ ClarityItem f75498b;

        public ViewOnClickListenerC20515a(final String val$text, final ClarityItem val$clarityItem) {
            this.f75497a = val$text;
            this.f75498b = val$clarityItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TextUtils.equals(HoriClarityAdapter.this.f75495c, this.f75497a)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            HoriClarityAdapter.this.notifyDataSetChanged();
            if (HoriClarityAdapter.this.f75496d != null) {
                HoriClarityAdapter.this.f75496d.mo81268a(this.f75498b);
            }
            HoriClarityAdapter.this.f75495c = this.f75497a;
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.HoriClarityAdapter$b */
    public class C20516b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f75500a;

        public C20516b(@NonNull View itemView) {
            super(itemView);
            this.f75500a = (TextView) itemView.findViewById(C24946R.id.tvItem);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.HoriClarityAdapter$c */
    public interface InterfaceC20517c {
        /* renamed from: a */
        void mo81268a(ClarityItem clarityItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ClarityItem> list = this.f75494b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C20516b(LayoutInflater.from(this.f75493a).inflate(C8207R.layout.item_clarity_horizon, (ViewGroup) null));
    }

    /* renamed from: q */
    public void m81265q(InterfaceC20517c itemClickListener) {
        this.f75496d = itemClickListener;
    }

    /* renamed from: r */
    public void m81266r(String lastClickText) {
        this.f75495c = lastClickText;
        notifyDataSetChanged();
    }

    public HoriClarityAdapter(Context context, List<ClarityItem> clarities) {
        this.f75495c = "";
        this.f75493a = context;
        this.f75494b = clarities;
        this.f75495c = context.getString(C24946R.string.clarity_HD);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C20516b c20516b = (C20516b) holder;
        ClarityItem clarityItem = this.f75494b.get(position);
        String clarityString = clarityItem.getClarityString();
        c20516b.f75500a.setText(clarityString);
        if (TextUtils.equals(this.f75495c, clarityString)) {
            c20516b.f75500a.setTextColor(ContextCompat.getColor(this.f75493a, C8207R.color.chaoxing_blue));
        } else {
            c20516b.f75500a.setTextColor(ContextCompat.getColor(this.f75493a, C25727R.color.color_666666));
        }
        c20516b.itemView.setOnClickListener(new ViewOnClickListenerC20515a(clarityString, clarityItem));
    }

    /* renamed from: s */
    public void m81267s(ClarityItem clarityItem) {
        this.f75495c = clarityItem.getClarityString();
        notifyDataSetChanged();
    }
}
