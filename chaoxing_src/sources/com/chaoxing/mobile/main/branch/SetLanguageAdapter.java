package com.chaoxing.mobile.main.branch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.branch.model.LanguageItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SetLanguageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f60202a;

    /* renamed from: b */
    public List<LanguageItem> f60203b;

    /* renamed from: c */
    public int f60204c;

    /* renamed from: d */
    public InterfaceC16930c f60205d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.SetLanguageAdapter$a */
    public class ViewOnClickListenerC16928a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ LanguageItem f60206a;

        /* renamed from: b */
        public final /* synthetic */ int f60207b;

        public ViewOnClickListenerC16928a(final LanguageItem val$item, final int val$position) {
            this.f60206a = val$item;
            this.f60207b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SetLanguageAdapter.this.f60205d != null) {
                SetLanguageAdapter.this.f60205d.mo65538a(this.f60206a);
            }
            SetLanguageAdapter.this.f60204c = this.f60207b;
            SetLanguageAdapter.this.notifyDataSetChanged();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.SetLanguageAdapter$b */
    public class C16929b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f60209a;

        /* renamed from: b */
        public TextView f60210b;

        public C16929b(View itemView) {
            super(itemView);
            this.f60209a = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f60210b = (TextView) itemView.findViewById(C8207R.id.tvChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.SetLanguageAdapter$c */
    public interface InterfaceC16930c {
        /* renamed from: a */
        void mo65538a(LanguageItem item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<LanguageItem> list = this.f60203b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C16929b(LayoutInflater.from(this.f60202a).inflate(C8207R.layout.item_set_language, parent, false));
    }

    /* renamed from: p */
    public void m65541p(int choosePosition) {
        this.f60204c = choosePosition;
    }

    /* renamed from: q */
    public void m65542q(InterfaceC16930c clickListener) {
        this.f60205d = clickListener;
    }

    public SetLanguageAdapter(Context context, List<LanguageItem> languageItems) {
        this.f60202a = context;
        this.f60203b = languageItems;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C16929b c16929b = (C16929b) holder;
        LanguageItem languageItem = this.f60203b.get(position);
        c16929b.f60209a.setText(languageItem.getName());
        if (this.f60204c == position) {
            c16929b.f60210b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.folder_selected, 0, 0, 0);
        } else {
            c16929b.f60210b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        c16929b.itemView.setOnClickListener(new ViewOnClickListenerC16928a(languageItem, position));
    }
}
