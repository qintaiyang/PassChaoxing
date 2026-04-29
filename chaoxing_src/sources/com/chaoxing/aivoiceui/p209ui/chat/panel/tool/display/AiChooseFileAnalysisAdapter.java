package com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChooseFileAnalysisAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiAnalysisFile> f18215a = new ArrayList();

    /* renamed from: b */
    public InterfaceC6058a f18216b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.tool.display.AiChooseFileAnalysisAdapter$a */
    public interface InterfaceC6058a {
        /* renamed from: d */
        void mo21290d(AiAnalysisFile aiAnalysisFile, int i11);

        /* renamed from: e */
        void mo21291e(AiAnalysisFile aiAnalysisFile, int i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18215a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f18215a.get(i11).m18931e().ordinal();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: n */
    public void m21281n(List<AiAnalysisFile> list) {
        if (list != null) {
            this.f18215a.addAll(list);
            notifyDataSetChanged();
        }
    }

    /* renamed from: o */
    public final void m21282o(AiFileDisplayViewHolder aiFileDisplayViewHolder, int i11) {
        AiAnalysisFile aiAnalysisFile = this.f18215a.get(i11);
        aiFileDisplayViewHolder.m21308l(this.f18216b);
        aiFileDisplayViewHolder.m21307k(aiAnalysisFile);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == AnalysisFileType.image.ordinal() ? new AiImageDisplayViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_choose_image, viewGroup, false)) : new AiFileDisplayViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_choose_file, viewGroup, false));
    }

    /* renamed from: p */
    public final void m21283p(AiImageDisplayViewHolder aiImageDisplayViewHolder, int i11) {
        AiAnalysisFile aiAnalysisFile = this.f18215a.get(i11);
        aiImageDisplayViewHolder.m21314n(this.f18216b);
        aiImageDisplayViewHolder.m21313l(aiAnalysisFile);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: q */
    public void m21284q() {
        this.f18215a.clear();
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public List<AiAnalysisFile> m21286s() {
        return this.f18215a;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: t */
    public void m21287t(int i11) {
        if (i11 < 0 || i11 >= this.f18215a.size()) {
            return;
        }
        this.f18215a.remove(i11);
        notifyDataSetChanged();
    }

    /* renamed from: u */
    public void m21288u(InterfaceC6058a interfaceC6058a) {
        this.f18216b = interfaceC6058a;
    }

    /* renamed from: v */
    public void m21289v(AiAnalysisFile aiAnalysisFile) {
        notifyItemChanged(this.f18215a.indexOf(aiAnalysisFile));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof AiImageDisplayViewHolder) {
            m21283p((AiImageDisplayViewHolder) viewHolder, i11);
        } else if (viewHolder instanceof AiFileDisplayViewHolder) {
            m21282o((AiFileDisplayViewHolder) viewHolder, i11);
        }
    }

    /* renamed from: r */
    public AnalysisFileType m21285r(int i11) {
        if (getItemCount() > 0) {
            return AnalysisFileType.value(getItemViewType(i11));
        }
        return null;
    }
}
