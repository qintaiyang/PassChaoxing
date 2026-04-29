package com.chaoxing.aivoiceui.p176ui.chat.panel.ppt;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.request.agent.bean.PPTTemplate;
import com.chaoxing.aivoiceui.C5421R;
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
    public final List<PPTTemplate> f16424a = new ArrayList();

    /* renamed from: b */
    public final Map<String, PPTTemplate> f16425b = new HashMap();

    /* renamed from: c */
    public String f16426c = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.ppt.AiPPTTemplateAdapter$a */
    public static class C5521a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ShapeableImageView f16427a;

        public C5521a(@NonNull View view) {
            super(view);
            ShapeableImageView shapeableImageViewFindViewById = view.findViewById(C5421R.id.iv_template);
            this.f16427a = shapeableImageViewFindViewById;
            this.f16427a.setShapeAppearanceModel(shapeableImageViewFindViewById.getShapeAppearanceModel().toBuilder().setAllCornerSizes(C5133d.m15540a(view.getContext(), 6.0f)).build());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16424a.size();
    }

    /* renamed from: n */
    public PPTTemplate m17937n(String str) {
        return this.f16425b.get(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5521a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_panel_item_ppt_template, viewGroup, false));
    }

    /* renamed from: p */
    public PPTTemplate m17939p(int i9) {
        return this.f16424a.get(i9);
    }

    /* renamed from: r */
    public void m17941r() {
        this.f16425b.clear();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: s */
    public void m17942s(PPTTemplate pPTTemplate) {
        this.f16425b.put(this.f16426c, pPTTemplate);
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public int m17938o(String str) {
        PPTTemplate pPTTemplateM17937n = m17937n(str);
        if (pPTTemplateM17937n == null) {
            return 0;
        }
        return Math.max(0, this.f16424a.indexOf(pPTTemplateM17937n));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        C5521a c5521a = (C5521a) viewHolder;
        PPTTemplate pPTTemplate = this.f16424a.get(i9);
        ComponentCallbacks2C4877c.m14085F(c5521a.itemView).m14322t().load(pPTTemplate.getCover_img()).m15066x0(C5421R.drawable.cxai_ic_image_placeholder).m15067y(C5421R.drawable.cxai_ic_image_placeholder).m14277m1(c5521a.f16427a);
        c5521a.itemView.setSelected(m17940q(this.f16426c, pPTTemplate));
    }

    /* renamed from: q */
    public final boolean m17940q(String str, PPTTemplate pPTTemplate) {
        if (m17937n(str) == pPTTemplate) {
            return true;
        }
        return false;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: t */
    public void m17943t(String str, List<PPTTemplate> list) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.f16426c = str2;
        this.f16424a.clear();
        if (list != null) {
            this.f16424a.addAll(list);
        }
        if (this.f16424a.isEmpty()) {
            this.f16425b.remove(str);
        }
        notifyDataSetChanged();
    }
}
