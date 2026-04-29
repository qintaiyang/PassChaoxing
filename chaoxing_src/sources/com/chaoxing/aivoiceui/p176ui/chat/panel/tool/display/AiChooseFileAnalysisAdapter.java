package com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChooseFileAnalysisAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiAnalysisFile> f16488a = new ArrayList();

    /* renamed from: b */
    public InterfaceC5532a f16489b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.tool.display.AiChooseFileAnalysisAdapter$a */
    public interface InterfaceC5532a {
        /* renamed from: d */
        void mo18040d(AiAnalysisFile aiAnalysisFile, int i9);

        /* renamed from: e */
        void mo18041e(AiAnalysisFile aiAnalysisFile, int i9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16488a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i9) {
        return this.f16488a.get(i9).m15671e().ordinal();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: n */
    public void m18031n(List<AiAnalysisFile> list) {
        if (list != null) {
            this.f16488a.addAll(list);
            notifyDataSetChanged();
        }
    }

    /* renamed from: o */
    public final void m18032o(AiFileDisplayViewHolder aiFileDisplayViewHolder, int i9) {
        AiAnalysisFile aiAnalysisFile = this.f16488a.get(i9);
        aiFileDisplayViewHolder.m18058l(this.f16489b);
        aiFileDisplayViewHolder.m18057k(aiAnalysisFile);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return i9 == AnalysisFileType.image.ordinal() ? new AiImageDisplayViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_choose_image, viewGroup, false)) : new AiFileDisplayViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_choose_file, viewGroup, false));
    }

    /* renamed from: p */
    public final void m18033p(AiImageDisplayViewHolder aiImageDisplayViewHolder, int i9) {
        AiAnalysisFile aiAnalysisFile = this.f16488a.get(i9);
        aiImageDisplayViewHolder.m18064n(this.f16489b);
        aiImageDisplayViewHolder.m18063l(aiAnalysisFile);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: q */
    public void m18034q() {
        this.f16488a.clear();
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public List<AiAnalysisFile> m18036s() {
        return this.f16488a;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: t */
    public void m18037t(int i9) {
        if (i9 < 0 || i9 >= this.f16488a.size()) {
            return;
        }
        this.f16488a.remove(i9);
        notifyDataSetChanged();
    }

    /* renamed from: u */
    public void m18038u(InterfaceC5532a interfaceC5532a) {
        this.f16489b = interfaceC5532a;
    }

    /* renamed from: v */
    public void m18039v(AiAnalysisFile aiAnalysisFile) {
        notifyItemChanged(this.f16488a.indexOf(aiAnalysisFile));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        if (viewHolder instanceof AiImageDisplayViewHolder) {
            m18033p((AiImageDisplayViewHolder) viewHolder, i9);
        } else if (viewHolder instanceof AiFileDisplayViewHolder) {
            m18032o((AiFileDisplayViewHolder) viewHolder, i9);
        }
    }

    /* renamed from: r */
    public AnalysisFileType m18035r(int i9) {
        if (getItemCount() > 0) {
            return AnalysisFileType.value(getItemViewType(i9));
        }
        return null;
    }
}
