package com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display.AiChooseFileAnalysisAdapter;
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display.AiImageDisplayViewHolder;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiCircleProgressBar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiImageDisplayViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public final ImageView f16509a;

    /* renamed from: b */
    public final AiCircleProgressBar f16510b;

    /* renamed from: c */
    public final ImageView f16511c;

    /* renamed from: d */
    public AiChooseFileAnalysisAdapter.InterfaceC5532a f16512d;

    /* renamed from: o */
    private void m18062o(AiAgentImage aiAgentImage) {
        this.f16509a.setImageResource(C5421R.drawable.cxai_ic_resource_default);
        Uri uriM18061m = m18061m(aiAgentImage);
        if (uriM18061m != null) {
            ComponentCallbacks2C4877c.m14084E(this.itemView.getContext()).m14322t().mo14239k(uriM18061m).m15066x0(C5421R.drawable.cxai_ic_resource_default).m15067y(C5421R.drawable.cxai_ic_resource_default).m14277m1(this.f16509a);
        }
    }

    /* renamed from: n */
    public void m18064n(AiChooseFileAnalysisAdapter.InterfaceC5532a interfaceC5532a) {
        this.f16512d = interfaceC5532a;
    }

    /* renamed from: p */
    public final void m18065p(final AiAnalysisFile aiAnalysisFile) {
        this.f16510b.setOnClickListener(null);
        if (aiAnalysisFile.m15673g() == AiAnalysisFile.UploadState.success) {
            this.f16510b.setVisibility(8);
        } else if (aiAnalysisFile.m15673g() != AiAnalysisFile.UploadState.failed) {
            this.f16510b.setProgress(aiAnalysisFile.m15672f());
        } else {
            this.f16510b.m18360c();
            this.f16510b.setOnClickListener(new View.OnClickListener() { // from class: w7.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiImageDisplayViewHolder.m18060k(this.f23642a, aiAnalysisFile, view);
                }
            });
        }
    }

    public AiImageDisplayViewHolder(@NonNull View view) {
        super(view);
        this.f16509a = (ImageView) view.findViewById(C5421R.id.iv_image);
        AiCircleProgressBar aiCircleProgressBar = (AiCircleProgressBar) view.findViewById(C5421R.id.iv_image_progress);
        this.f16510b = aiCircleProgressBar;
        this.f16511c = (ImageView) view.findViewById(C5421R.id.iv_remove);
        aiCircleProgressBar.setCircleRadius(C5133d.m15540a(view.getContext(), 10.0f));
    }

    /* renamed from: j */
    public static /* synthetic */ void m18059j(AiImageDisplayViewHolder aiImageDisplayViewHolder, AiAnalysisFile aiAnalysisFile, View view) {
        aiImageDisplayViewHolder.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        AiChooseFileAnalysisAdapter.InterfaceC5532a interfaceC5532a = aiImageDisplayViewHolder.f16512d;
        if (interfaceC5532a != null) {
            interfaceC5532a.mo18041e(aiAnalysisFile, aiImageDisplayViewHolder.getAdapterPosition());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k */
    public static /* synthetic */ void m18060k(AiImageDisplayViewHolder aiImageDisplayViewHolder, AiAnalysisFile aiAnalysisFile, View view) {
        aiImageDisplayViewHolder.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        AiChooseFileAnalysisAdapter.InterfaceC5532a interfaceC5532a = aiImageDisplayViewHolder.f16512d;
        if (interfaceC5532a != null) {
            interfaceC5532a.mo18040d(aiAnalysisFile, aiImageDisplayViewHolder.getAdapterPosition());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: m */
    private static Uri m18061m(AiAgentImage aiAgentImage) {
        if (!TextUtils.isEmpty(aiAgentImage.getLocalUri())) {
            return Uri.parse(aiAgentImage.getLocalUri());
        }
        if (!TextUtils.isEmpty(aiAgentImage.getUrl())) {
            return Uri.parse(aiAgentImage.getUrl());
        }
        return null;
    }

    /* renamed from: l */
    public void m18063l(final AiAnalysisFile aiAnalysisFile) {
        m18062o(aiAnalysisFile.m15670d());
        m18065p(aiAnalysisFile);
        this.f16511c.setOnClickListener(new View.OnClickListener() { // from class: w7.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiImageDisplayViewHolder.m18059j(this.f23640a, aiAnalysisFile, view);
            }
        });
    }
}
