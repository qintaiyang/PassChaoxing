package com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display.AiChooseFileAnalysisAdapter;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display.AiImageDisplayViewHolder;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiCircleProgressBar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiImageDisplayViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public final ImageView f18236a;

    /* renamed from: b */
    public final AiCircleProgressBar f18237b;

    /* renamed from: c */
    public final ImageView f18238c;

    /* renamed from: d */
    public AiChooseFileAnalysisAdapter.InterfaceC6058a f18239d;

    /* renamed from: o */
    private void m21312o(AiAgentImage aiAgentImage) {
        this.f18236a.setImageResource(C5947R.drawable.cxai_ic_resource_default);
        Uri uriM21311m = m21311m(aiAgentImage);
        if (uriM21311m != null) {
            ComponentCallbacks2C5403c.m17354E(this.itemView.getContext()).mo17592t().mo17509k(uriM21311m).mo18336x0(C5947R.drawable.cxai_ic_resource_default).mo18337y(C5947R.drawable.cxai_ic_resource_default).m17547m1(this.f18236a);
        }
    }

    /* renamed from: n */
    public void m21314n(AiChooseFileAnalysisAdapter.InterfaceC6058a interfaceC6058a) {
        this.f18239d = interfaceC6058a;
    }

    /* renamed from: p */
    public final void m21315p(final AiAnalysisFile aiAnalysisFile) {
        this.f18237b.setOnClickListener(null);
        if (aiAnalysisFile.m18933g() == AiAnalysisFile.UploadState.success) {
            this.f18237b.setVisibility(8);
        } else if (aiAnalysisFile.m18933g() != AiAnalysisFile.UploadState.failed) {
            this.f18237b.setProgress(aiAnalysisFile.m18932f());
        } else {
            this.f18237b.m21609c();
            this.f18237b.setOnClickListener(new View.OnClickListener() { // from class: w7.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiImageDisplayViewHolder.m21310k(this.f149413a, aiAnalysisFile, view);
                }
            });
        }
    }

    public AiImageDisplayViewHolder(@NonNull View view) {
        super(view);
        this.f18236a = (ImageView) view.findViewById(C5947R.id.iv_image);
        AiCircleProgressBar aiCircleProgressBar = (AiCircleProgressBar) view.findViewById(C5947R.id.iv_image_progress);
        this.f18237b = aiCircleProgressBar;
        this.f18238c = (ImageView) view.findViewById(C5947R.id.iv_remove);
        aiCircleProgressBar.setCircleRadius(C5659d.m18810a(view.getContext(), 10.0f));
    }

    /* renamed from: j */
    public static /* synthetic */ void m21309j(AiImageDisplayViewHolder aiImageDisplayViewHolder, AiAnalysisFile aiAnalysisFile, View view) {
        aiImageDisplayViewHolder.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        AiChooseFileAnalysisAdapter.InterfaceC6058a interfaceC6058a = aiImageDisplayViewHolder.f18239d;
        if (interfaceC6058a != null) {
            interfaceC6058a.mo21291e(aiAnalysisFile, aiImageDisplayViewHolder.getAdapterPosition());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k */
    public static /* synthetic */ void m21310k(AiImageDisplayViewHolder aiImageDisplayViewHolder, AiAnalysisFile aiAnalysisFile, View view) {
        aiImageDisplayViewHolder.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        AiChooseFileAnalysisAdapter.InterfaceC6058a interfaceC6058a = aiImageDisplayViewHolder.f18239d;
        if (interfaceC6058a != null) {
            interfaceC6058a.mo21290d(aiAnalysisFile, aiImageDisplayViewHolder.getAdapterPosition());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: m */
    private static Uri m21311m(AiAgentImage aiAgentImage) {
        if (!TextUtils.isEmpty(aiAgentImage.getLocalUri())) {
            return Uri.parse(aiAgentImage.getLocalUri());
        }
        if (!TextUtils.isEmpty(aiAgentImage.getUrl())) {
            return Uri.parse(aiAgentImage.getUrl());
        }
        return null;
    }

    /* renamed from: l */
    public void m21313l(final AiAnalysisFile aiAnalysisFile) {
        m21312o(aiAnalysisFile.m18930d());
        m21315p(aiAnalysisFile);
        this.f18238c.setOnClickListener(new View.OnClickListener() { // from class: w7.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiImageDisplayViewHolder.m21309j(this.f149411a, aiAnalysisFile, view);
            }
        });
    }
}
