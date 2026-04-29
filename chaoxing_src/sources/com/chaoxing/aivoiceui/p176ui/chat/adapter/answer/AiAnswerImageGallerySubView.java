package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.widget.CreateProgressView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p248j6.C6084a;
import p279m7.InterfaceC6246f;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerImageGallerySubView extends RelativeLayout implements InterfaceC5510p {

    /* renamed from: a */
    public CreateProgressView f16173a;

    /* renamed from: b */
    public ImageGalleryMessage f16174b;

    /* renamed from: c */
    public final RunnableC5487a f16175c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.AiAnswerImageGallerySubView$a */
    public class RunnableC5487a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int progress;

        public RunnableC5487a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i9 = this.progress;
            if (i9 <= 99) {
                AiAnswerImageGallerySubView.this.m17682e(i9);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public AiAnswerImageGallerySubView(Context context) {
        this(context, null);
    }

    public AiAnswerImageGallerySubView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.chaoxing.aivoiceui.ui.chat.widget.CreateProgressView] */
    /* renamed from: d */
    private void m17681d() {
        ?? createProgressView = new CreateProgressView(getContext());
        this.f16173a = createProgressView;
        addView((View) createProgressView, new RelativeLayout.LayoutParams(-1, -2));
        this.f16173a.getShapeDrawableBuilder().b0(C5133d.m15540a(getContext(), 4.0f)).m0(-1).R();
        this.f16173a.setCallback(new CreateProgressView.InterfaceC5575a() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.d
            @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.CreateProgressView.InterfaceC5575a
            /* renamed from: a */
            public final void mo17777a() {
                this.f16263a.m17683g();
            }
        });
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        this.f16174b = (ImageGalleryMessage) abstractC7384m;
        removeCallbacks(this.f16175c);
        if (this.f16174b.m16185w0() == ImageGalleryMessage.CreateState.loading) {
            m17685i();
        } else if (this.f16174b.m16185w0() == ImageGalleryMessage.CreateState.failed) {
            m17684h();
        } else {
            setVisibility(8);
        }
    }

    /* renamed from: e */
    public final void m17682e(int i9) {
        this.f16174b.m16182B0(i9);
        this.f16173a.setNormal(getResources().getString(C5421R.string.cxai_creating2));
        this.f16173a.setProgress(i9);
        RunnableC5487a runnableC5487a = this.f16175c;
        runnableC5487a.progress = i9 + 1;
        postDelayed(runnableC5487a, 100L);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
        removeCallbacks(this.f16175c);
    }

    /* renamed from: g */
    public final void m17683g() {
        MessageExtra messageExtraM24698i = this.f16174b.m24698i();
        if (messageExtraM24698i == null || TextUtils.isEmpty(messageExtraM24698i.getAskContent())) {
            return;
        }
        C6084a.m20432t(this.f16174b.m24700j(), this.f16174b.m24661A(), messageExtraM24698i.getAskContent());
    }

    /* renamed from: h */
    public final void m17684h() {
        this.f16173a.setError(getResources().getString(C5421R.string.cxai_create_failed));
        setVisibility(0);
    }

    /* renamed from: i */
    public final void m17685i() {
        m17682e(this.f16174b.m16187y0());
        setVisibility(0);
    }

    public AiAnswerImageGallerySubView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16175c = new RunnableC5487a();
        m17681d();
    }
}
