package com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display.AiChooseFileAnalysisAdapter;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display.AiFileDisplayViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1149z8.C41894a;
import p941s4.C39983e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiFileDisplayViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public final ImageView f18231a;

    /* renamed from: b */
    public final TextView f18232b;

    /* renamed from: c */
    public final TextView f18233c;

    /* renamed from: d */
    public final ImageView f18234d;

    /* renamed from: e */
    public AiChooseFileAnalysisAdapter.InterfaceC6058a f18235e;

    /* renamed from: l */
    public void m21308l(AiChooseFileAnalysisAdapter.InterfaceC6058a interfaceC6058a) {
        this.f18235e = interfaceC6058a;
    }

    public AiFileDisplayViewHolder(@NonNull View view) {
        super(view);
        this.f18231a = (ImageView) view.findViewById(C5947R.id.iv_file);
        this.f18232b = (TextView) view.findViewById(C5947R.id.tv_file_name);
        this.f18233c = (TextView) view.findViewById(C5947R.id.tv_file_desc);
        this.f18234d = (ImageView) view.findViewById(C5947R.id.iv_remove);
    }

    /* renamed from: j */
    public static /* synthetic */ void m21306j(AiFileDisplayViewHolder aiFileDisplayViewHolder, AiAnalysisFile aiAnalysisFile, View view) {
        aiFileDisplayViewHolder.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        AiChooseFileAnalysisAdapter.InterfaceC6058a interfaceC6058a = aiFileDisplayViewHolder.f18235e;
        if (interfaceC6058a != null) {
            interfaceC6058a.mo21291e(aiAnalysisFile, aiFileDisplayViewHolder.getAdapterPosition());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k */
    public void m21307k(final AiAnalysisFile aiAnalysisFile) {
        AiAgentFile aiAgentFileM18929c = aiAnalysisFile.m18929c();
        ComponentCallbacks2C5403c.m17354E(this.itemView.getContext()).mo17512p(Integer.valueOf(C41894a.m169420b(C39983e.m162611d(aiAgentFileM18929c.getMimeType())))).m17547m1(this.f18231a);
        this.f18232b.setText(aiAgentFileM18929c.getName());
        if (aiAnalysisFile.m18933g() == AiAnalysisFile.UploadState.success) {
            this.f18233c.setText(C41894a.m169419a(aiAgentFileM18929c.getLength()));
        } else if (aiAnalysisFile.m18933g() == AiAnalysisFile.UploadState.failed) {
            this.f18233c.setText(this.itemView.getContext().getString(C5947R.string.cxai_file_upload_fail));
        } else {
            this.f18233c.setText(String.format(this.itemView.getContext().getString(C5947R.string.cxai_file_uploading), Integer.valueOf(aiAnalysisFile.m18932f())));
        }
        this.f18234d.setOnClickListener(new View.OnClickListener() { // from class: w7.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiFileDisplayViewHolder.m21306j(this.f149409a, aiAnalysisFile, view);
            }
        });
    }
}
