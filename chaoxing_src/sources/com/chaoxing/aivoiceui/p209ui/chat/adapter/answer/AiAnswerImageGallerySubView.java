package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.widget.CreateProgressView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p675j6.C35078a;
import p762m7.InterfaceC37685f;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerImageGallerySubView extends RelativeLayout implements InterfaceC6036p {

    /* renamed from: a */
    public CreateProgressView f17900a;

    /* renamed from: b */
    public ImageGalleryMessage f17901b;

    /* renamed from: c */
    public final RunnableC6013a f17902c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.AiAnswerImageGallerySubView$a */
    public class RunnableC6013a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int progress;

        public RunnableC6013a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = this.progress;
            if (i11 <= 99) {
                AiAnswerImageGallerySubView.this.m20941e(i11);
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

    /* renamed from: d */
    private void m20940d() {
        CreateProgressView createProgressView = new CreateProgressView(getContext());
        this.f17900a = createProgressView;
        addView(createProgressView, new RelativeLayout.LayoutParams(-1, -2));
        this.f17900a.getShapeDrawableBuilder().m170120b0(C5659d.m18810a(getContext(), 4.0f)).m170142m0(-1).m170108R();
        this.f17900a.setCallback(new CreateProgressView.InterfaceC6101a() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.d
            @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.CreateProgressView.InterfaceC6101a
            /* renamed from: a */
            public final void mo21029a() {
                this.f17990a.m20942g();
            }
        });
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        this.f17901b = (ImageGalleryMessage) abstractC40454m;
        removeCallbacks(this.f17902c);
        if (this.f17901b.m19445w0() == ImageGalleryMessage.CreateState.loading) {
            m20944i();
        } else if (this.f17901b.m19445w0() == ImageGalleryMessage.CreateState.failed) {
            m20943h();
        } else {
            setVisibility(8);
        }
    }

    /* renamed from: e */
    public final void m20941e(int i11) {
        this.f17901b.m19442B0(i11);
        this.f17900a.setNormal(getResources().getString(C5947R.string.cxai_creating2));
        this.f17900a.setProgress(i11);
        RunnableC6013a runnableC6013a = this.f17902c;
        runnableC6013a.progress = i11 + 1;
        postDelayed(runnableC6013a, 100L);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
        removeCallbacks(this.f17902c);
    }

    /* renamed from: g */
    public final void m20942g() {
        MessageExtra messageExtraM164476i = this.f17901b.m164476i();
        if (messageExtraM164476i == null || TextUtils.isEmpty(messageExtraM164476i.getAskContent())) {
            return;
        }
        C35078a.m139136t(this.f17901b.m164478j(), this.f17901b.m164439A(), messageExtraM164476i.getAskContent());
    }

    /* renamed from: h */
    public final void m20943h() {
        this.f17900a.setError(getResources().getString(C5947R.string.cxai_create_failed));
        setVisibility(0);
    }

    /* renamed from: i */
    public final void m20944i() {
        m20941e(this.f17901b.m19447y0());
        setVisibility(0);
    }

    public AiAnswerImageGallerySubView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17902c = new RunnableC6013a();
        m20940d();
    }
}
