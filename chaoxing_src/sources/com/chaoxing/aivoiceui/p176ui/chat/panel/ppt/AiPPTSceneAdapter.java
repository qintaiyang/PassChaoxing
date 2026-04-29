package com.chaoxing.aivoiceui.p176ui.chat.panel.ppt;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.request.agent.bean.PPTOption;
import com.chaoxing.aivoiceui.C5421R;
import com.hjq.shape.view.ShapeTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPPTSceneAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<PPTOption> f16409a = new ArrayList();

    /* renamed from: b */
    public final List<PPTOption> f16410b = new ArrayList();

    /* renamed from: c */
    @ColorInt
    public int f16411c = -657672;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.ppt.AiPPTSceneAdapter$a */
    public static class C5519a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ShapeTextView f16412a;

        public C5519a(@NonNull View view) {
            super(view);
            this.f16412a = view.findViewById(C5421R.id.tv_scene);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16409a.size();
    }

    /* renamed from: n */
    public PPTOption m17913n(int i9) {
        if (this.f16409a.isEmpty()) {
            return null;
        }
        return this.f16409a.get(i9);
    }

    /* renamed from: o */
    public int m17914o(PPTOption pPTOption) {
        return this.f16409a.indexOf(pPTOption);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5519a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_panel_item_ppt_scene, viewGroup, false));
    }

    /* renamed from: p */
    public PPTOption m17915p() {
        if (this.f16410b.isEmpty()) {
            return null;
        }
        return this.f16410b.get(0);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: q */
    public void m17916q(PPTOption pPTOption) {
        this.f16410b.clear();
        this.f16410b.add(pPTOption);
        notifyDataSetChanged();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: r */
    public void m17917r(List<PPTOption> list) {
        this.f16410b.clear();
        this.f16409a.clear();
        if (list != null) {
            this.f16409a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m17918s(@ColorInt int i9) {
        this.f16411c = i9;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        C5519a c5519a = (C5519a) viewHolder;
        c5519a.f16412a.getShapeDrawableBuilder().m0(this.f16411c).R();
        PPTOption pPTOption = this.f16409a.get(i9);
        c5519a.f16412a.setText(pPTOption.getTitle());
        c5519a.f16412a.setSelected(this.f16410b.contains(pPTOption));
    }
}
