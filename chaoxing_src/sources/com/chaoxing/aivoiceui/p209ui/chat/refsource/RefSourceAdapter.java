package com.chaoxing.aivoiceui.p209ui.chat.refsource;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.C5414j;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RefSourceAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiSearchTextResult> f18302a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.refsource.RefSourceAdapter$a */
    public static class C6067a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f18303a;

        /* renamed from: b */
        public ImageView f18304b;

        /* renamed from: k */
        public final void m21404k() {
            this.f18304b.setImageResource(C5947R.drawable.cxai_ic_knowledge_ref_source);
        }

        /* renamed from: l */
        public final void m21405l(String str) {
            this.f18304b.setImageResource(C5947R.drawable.cxai_icon_default_from);
            C5414j<Bitmap> c5414jMo17592t = ComponentCallbacks2C5403c.m17354E(this.itemView.getContext()).mo17592t();
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            c5414jMo17592t.load(str).mo18336x0(C5947R.drawable.cxai_icon_default_from).mo18337y(C5947R.drawable.cxai_icon_default_from).m17547m1(this.f18304b);
        }

        public C6067a(@NonNull View view) {
            super(view);
            this.f18303a = (TextView) view.findViewById(C5947R.id.tv_ref_title);
            this.f18304b = (ImageView) view.findViewById(C5947R.id.iv_ref_icon);
        }

        /* renamed from: j */
        public void m21403j(AiSearchTextResult aiSearchTextResult) {
            int adapterPosition = getAdapterPosition() + 1;
            this.f18303a.setText(adapterPosition + C3734b.f7400h + aiSearchTextResult.getTitle());
            if (aiSearchTextResult.getRefSourceList() != null) {
                m21404k();
            } else {
                m21405l(aiSearchTextResult.getIcon());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18302a.size();
    }

    /* renamed from: n */
    public AiSearchTextResult m21401n(int i11) {
        if (i11 < 0 || i11 >= this.f18302a.size()) {
            return null;
        }
        return this.f18302a.get(i11);
    }

    /* renamed from: o */
    public void m21402o(List<AiSearchTextResult> list) {
        this.f18302a.clear();
        if (list != null) {
            this.f18302a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6067a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_ref_source, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        ((C6067a) viewHolder).m21403j(this.f18302a.get(i11));
    }
}
