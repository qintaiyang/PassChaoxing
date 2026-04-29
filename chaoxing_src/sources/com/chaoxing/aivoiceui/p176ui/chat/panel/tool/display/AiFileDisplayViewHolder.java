package com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display.AiChooseFileAnalysisAdapter;
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display.AiFileDisplayViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p342s4.C7183e;
import p416z8.C7921a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiFileDisplayViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public final ImageView f16504a;

    /* renamed from: b */
    public final TextView f16505b;

    /* renamed from: c */
    public final TextView f16506c;

    /* renamed from: d */
    public final ImageView f16507d;

    /* renamed from: e */
    public AiChooseFileAnalysisAdapter.InterfaceC5532a f16508e;

    /* renamed from: l */
    public void m18058l(AiChooseFileAnalysisAdapter.InterfaceC5532a interfaceC5532a) {
        this.f16508e = interfaceC5532a;
    }

    public AiFileDisplayViewHolder(@NonNull View view) {
        super(view);
        this.f16504a = (ImageView) view.findViewById(C5421R.id.iv_file);
        this.f16505b = (TextView) view.findViewById(C5421R.id.tv_file_name);
        this.f16506c = (TextView) view.findViewById(C5421R.id.tv_file_desc);
        this.f16507d = (ImageView) view.findViewById(C5421R.id.iv_remove);
    }

    /* renamed from: j */
    public static /* synthetic */ void m18056j(AiFileDisplayViewHolder aiFileDisplayViewHolder, AiAnalysisFile aiAnalysisFile, View view) {
        aiFileDisplayViewHolder.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        AiChooseFileAnalysisAdapter.InterfaceC5532a interfaceC5532a = aiFileDisplayViewHolder.f16508e;
        if (interfaceC5532a != null) {
            interfaceC5532a.mo18041e(aiAnalysisFile, aiFileDisplayViewHolder.getAdapterPosition());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k */
    public void m18057k(final AiAnalysisFile aiAnalysisFile) {
        AiAgentFile aiAgentFileM15669c = aiAnalysisFile.m15669c();
        ComponentCallbacks2C4877c.m14084E(this.itemView.getContext()).mo14242p(Integer.valueOf(C7921a.m26257b(C7183e.m24099d(aiAgentFileM15669c.getMimeType())))).m14277m1(this.f16504a);
        this.f16505b.setText(aiAgentFileM15669c.getName());
        if (aiAnalysisFile.m15673g() == AiAnalysisFile.UploadState.success) {
            this.f16506c.setText(C7921a.m26256a(aiAgentFileM15669c.getLength()));
        } else if (aiAnalysisFile.m15673g() == AiAnalysisFile.UploadState.failed) {
            this.f16506c.setText(this.itemView.getContext().getString(C5421R.string.cxai_file_upload_fail));
        } else {
            this.f16506c.setText(String.format(this.itemView.getContext().getString(C5421R.string.cxai_file_uploading), Integer.valueOf(aiAnalysisFile.m15672f())));
        }
        this.f16507d.setOnClickListener(new View.OnClickListener() { // from class: w7.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiFileDisplayViewHolder.m18056j(this.f23638a, aiAnalysisFile, view);
            }
        });
    }
}
