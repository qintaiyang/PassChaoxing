package com.chaoxing.aivoiceui.p209ui.chat.panel.ppt;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.request.agent.bean.PPTTemplate;
import com.chaoxing.aivoiceui.C5947R;
import com.google.android.material.imageview.ShapeableImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPPTTemplateAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<PPTTemplate> f18151a = new ArrayList();

    /* renamed from: b */
    public final Map<String, PPTTemplate> f18152b = new HashMap();

    /* renamed from: c */
    public String f18153c = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.ppt.AiPPTTemplateAdapter$a */
    public static class C6047a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ShapeableImageView f18154a;

        public C6047a(@NonNull View view) {
            super(view);
            ShapeableImageView shapeableImageView = (ShapeableImageView) view.findViewById(C5947R.id.iv_template);
            this.f18154a = shapeableImageView;
            this.f18154a.setShapeAppearanceModel(shapeableImageView.getShapeAppearanceModel().toBuilder().setAllCornerSizes(C5659d.m18810a(view.getContext(), 6.0f)).build());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18151a.size();
    }

    /* renamed from: n */
    public PPTTemplate m21188n(String str) {
        return this.f18152b.get(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6047a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_panel_item_ppt_template, viewGroup, false));
    }

    /* renamed from: p */
    public PPTTemplate m21190p(int i11) {
        return this.f18151a.get(i11);
    }

    /* renamed from: r */
    public void m21192r() {
        this.f18152b.clear();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: s */
    public void m21193s(PPTTemplate pPTTemplate) {
        this.f18152b.put(this.f18153c, pPTTemplate);
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public int m21189o(String str) {
        PPTTemplate pPTTemplateM21188n = m21188n(str);
        if (pPTTemplateM21188n == null) {
            return 0;
        }
        return Math.max(0, this.f18151a.indexOf(pPTTemplateM21188n));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        C6047a c6047a = (C6047a) viewHolder;
        PPTTemplate pPTTemplate = this.f18151a.get(i11);
        ComponentCallbacks2C5403c.m17355F(c6047a.itemView).mo17592t().load(pPTTemplate.getCover_img()).mo18336x0(C5947R.drawable.cxai_ic_image_placeholder).mo18337y(C5947R.drawable.cxai_ic_image_placeholder).m17547m1(c6047a.f18154a);
        c6047a.itemView.setSelected(m21191q(this.f18153c, pPTTemplate));
    }

    /* renamed from: q */
    public final boolean m21191q(String str, PPTTemplate pPTTemplate) {
        if (m21188n(str) == pPTTemplate) {
            return true;
        }
        return false;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: t */
    public void m21194t(String str, List<PPTTemplate> list) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.f18153c = str2;
        this.f18151a.clear();
        if (list != null) {
            this.f18151a.addAll(list);
        }
        if (this.f18151a.isEmpty()) {
            this.f18152b.remove(str);
        }
        notifyDataSetChanged();
    }
}
