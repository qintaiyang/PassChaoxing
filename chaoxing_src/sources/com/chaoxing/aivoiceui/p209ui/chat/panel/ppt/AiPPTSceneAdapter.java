package com.chaoxing.aivoiceui.p209ui.chat.panel.ppt;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.request.agent.bean.PPTOption;
import com.chaoxing.aivoiceui.C5947R;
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
    public final List<PPTOption> f18136a = new ArrayList();

    /* renamed from: b */
    public final List<PPTOption> f18137b = new ArrayList();

    /* renamed from: c */
    @ColorInt
    public int f18138c = -657672;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.ppt.AiPPTSceneAdapter$a */
    public static class C6045a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ShapeTextView f18139a;

        public C6045a(@NonNull View view) {
            super(view);
            this.f18139a = (ShapeTextView) view.findViewById(C5947R.id.tv_scene);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18136a.size();
    }

    /* renamed from: n */
    public PPTOption m21164n(int i11) {
        if (this.f18136a.isEmpty()) {
            return null;
        }
        return this.f18136a.get(i11);
    }

    /* renamed from: o */
    public int m21165o(PPTOption pPTOption) {
        return this.f18136a.indexOf(pPTOption);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6045a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_panel_item_ppt_scene, viewGroup, false));
    }

    /* renamed from: p */
    public PPTOption m21166p() {
        if (this.f18137b.isEmpty()) {
            return null;
        }
        return this.f18137b.get(0);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: q */
    public void m21167q(PPTOption pPTOption) {
        this.f18137b.clear();
        this.f18137b.add(pPTOption);
        notifyDataSetChanged();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: r */
    public void m21168r(List<PPTOption> list) {
        this.f18137b.clear();
        this.f18136a.clear();
        if (list != null) {
            this.f18136a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m21169s(@ColorInt int i11) {
        this.f18138c = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        C6045a c6045a = (C6045a) viewHolder;
        c6045a.f18139a.getShapeDrawableBuilder().m170142m0(this.f18138c).m170108R();
        PPTOption pPTOption = this.f18136a.get(i11);
        c6045a.f18139a.setText(pPTOption.getTitle());
        c6045a.f18139a.setSelected(this.f18137b.contains(pPTOption));
    }
}
