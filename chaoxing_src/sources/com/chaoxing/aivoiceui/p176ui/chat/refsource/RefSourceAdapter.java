package com.chaoxing.aivoiceui.p176ui.chat.refsource;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.utils.C3209b;
import com.bumptech.glide.C4888j;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RefSourceAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiSearchTextResult> f16575a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.refsource.RefSourceAdapter$a */
    public static class C5541a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f16576a;

        /* renamed from: b */
        public ImageView f16577b;

        /* renamed from: k */
        public final void m18154k() {
            this.f16577b.setImageResource(C5421R.drawable.cxai_ic_knowledge_ref_source);
        }

        /* renamed from: l */
        public final void m18155l(String str) {
            this.f16577b.setImageResource(C5421R.drawable.cxai_icon_default_from);
            C4888j<Bitmap> c4888jM14322t = ComponentCallbacks2C4877c.m14084E(this.itemView.getContext()).m14322t();
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            c4888jM14322t.load(str).m15066x0(C5421R.drawable.cxai_icon_default_from).m15067y(C5421R.drawable.cxai_icon_default_from).m14277m1(this.f16577b);
        }

        public C5541a(@NonNull View view) {
            super(view);
            this.f16576a = (TextView) view.findViewById(C5421R.id.tv_ref_title);
            this.f16577b = (ImageView) view.findViewById(C5421R.id.iv_ref_icon);
        }

        /* renamed from: j */
        public void m18153j(AiSearchTextResult aiSearchTextResult) {
            int adapterPosition = getAdapterPosition() + 1;
            this.f16576a.setText(adapterPosition + C3209b.f5673h + aiSearchTextResult.getTitle());
            if (aiSearchTextResult.getRefSourceList() != null) {
                m18154k();
            } else {
                m18155l(aiSearchTextResult.getIcon());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16575a.size();
    }

    /* renamed from: n */
    public AiSearchTextResult m18151n(int i9) {
        if (i9 < 0 || i9 >= this.f16575a.size()) {
            return null;
        }
        return this.f16575a.get(i9);
    }

    /* renamed from: o */
    public void m18152o(List<AiSearchTextResult> list) {
        this.f16575a.clear();
        if (list != null) {
            this.f16575a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5541a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_ref_source, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        ((C5541a) viewHolder).m18153j(this.f16575a.get(i9));
    }
}
