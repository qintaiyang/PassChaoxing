package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.content.Intent;
import android.graphics.Outline;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.content.FileProvider;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.coze.C5709k;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.request.agent.ppt.C5900c;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.ppt.AiPPTStyleView;
import com.chaoxing.aivoiceui.p209ui.chat.widget.CreateProgressView;
import com.google.android.material.imageview.ShapeableImageView;
import com.hjq.shape.view.ShapeTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import p006a5.C0094d;
import p006a5.C0096f;
import p1147z6.C41879b;
import p762m7.InterfaceC37685f;
import p802o5.C38095b;
import p802o5.InterfaceC38094a;
import p978u5.AbstractC40454m;
import p978u5.C40457p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerPPTView extends RelativeLayout implements InterfaceC6036p, View.OnClickListener, InterfaceC38094a {

    /* renamed from: a */
    public AiPPTStyleView f17942a;

    /* renamed from: b */
    public View f17943b;

    /* renamed from: c */
    public ShapeableImageView f17944c;

    /* renamed from: d */
    public BlurView f17945d;

    /* renamed from: e */
    public ImageView f17946e;

    /* renamed from: f */
    public CreateProgressView f17947f;

    /* renamed from: g */
    public TextView f17948g;

    /* renamed from: h */
    public ShapeTextView f17949h;

    /* renamed from: i */
    public View f17950i;

    /* renamed from: j */
    public C40457p f17951j;

    /* renamed from: k */
    public final RunnableC6016b f17952k;

    /* renamed from: l */
    public final RunnableC6017c f17953l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.AiAnswerPPTView$a */
    public class C6015a extends ViewOutlineProvider {
        public C6015a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            AiAnswerPPTView.this.f17945d.getBackground().getOutline(outline);
            outline.setAlpha(1.0f);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.AiAnswerPPTView$b */
    public class RunnableC6016b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int progress;

        public RunnableC6016b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = this.progress;
            if (i11 <= 99) {
                AiAnswerPPTView.this.m20987m(i11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.AiAnswerPPTView$c */
    public class RunnableC6017c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int progress;

        public RunnableC6017c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = this.progress;
            if (i11 <= 99) {
                AiAnswerPPTView.this.m20976n(i11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public AiAnswerPPTView(Context context) {
        this(context, null);
    }

    public AiAnswerPPTView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m20976n(int i11) {
        this.f17951j.m164512D0(i11);
        this.f17947f.setNormal(getResources().getString(C5947R.string.cxai_creating2));
        this.f17947f.setProgress(i11);
        this.f17947f.setVisibility(0);
        RunnableC6017c runnableC6017c = this.f17953l;
        runnableC6017c.progress = i11 + 1;
        postDelayed(runnableC6017c, 350L);
    }

    /* renamed from: o */
    public static void m20977o(Context context, File file) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addFlags(268435456);
        intent.addFlags(1);
        intent.setDataAndType(FileProvider.getUriForFile(context, context.getPackageName() + ".AiStarFileProvider", file), "application/vnd.ms-powerpoint");
        context.startActivity(intent);
    }

    /* renamed from: q */
    private void m20978q() {
        this.f17942a.m21183n();
        this.f17943b.setVisibility(8);
        this.f17945d.setVisibility(8);
        this.f17946e.setVisibility(8);
        this.f17947f.setVisibility(8);
        this.f17948g.setVisibility(8);
        this.f17950i.setVisibility(8);
        this.f17949h.setVisibility(8);
        removeCallbacks(this.f17953l);
        removeCallbacks(this.f17952k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m20979s() throws NoSuchAlgorithmException {
        int createState = this.f17951j.m164509A0().getCreateState();
        if (createState == 1) {
            m20986k();
        } else if (createState == 2) {
            C5900c.m19908o(this.f17951j);
        }
    }

    private void setDownloadProgress(int i11) {
        this.f17947f.setNormal(getResources().getString(C5947R.string.cxai_downloading2));
        this.f17947f.setProgress(i11);
        this.f17947f.setVisibility(0);
        m20989r(false);
    }

    private void setPPTFailed(@StringRes int i11) {
        this.f17947f.setError(getResources().getString(i11));
        this.f17947f.setVisibility(0);
    }

    /* renamed from: A */
    public final void m20980A() {
        File fileM19903j;
        if (this.f17951j.m164509A0().getCreateState() == 1 && (fileM19903j = C5900c.m19903j(this.f17951j)) != null && fileM19903j.exists()) {
            m20977o(getContext(), fileM19903j);
        }
    }

    @Override // p802o5.InterfaceC38094a
    /* renamed from: a */
    public void mo20982a(String str) {
        if (TextUtils.equals(str, this.f17951j.m164509A0().getDownloadUrl())) {
            setDownloadProgress(0);
        }
    }

    @Override // p802o5.InterfaceC38094a
    /* renamed from: b */
    public void mo20983b(String str) throws NoSuchAlgorithmException {
        if (TextUtils.equals(str, this.f17951j.m164509A0().getDownloadUrl())) {
            this.f17951j.m164513E0(1);
            this.f17947f.setVisibility(8);
            m20989r(true);
            m20991u();
        }
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) throws NoSuchAlgorithmException {
        this.f17951j = (C40457p) abstractC40454m;
        m20978q();
        if (this.f17951j.m164509A0().getCreateState() < 0) {
            if (this.f17951j.m164509A0().getStructState() == 1) {
                this.f17942a.setData(this.f17951j);
            }
        } else {
            m20993w();
            m20996z();
            m20992v();
            m20991u();
        }
    }

    @Override // p802o5.InterfaceC38094a
    /* renamed from: d */
    public void mo20984d(String str, int i11, String str2) {
        if (TextUtils.equals(str, this.f17951j.m164509A0().getDownloadUrl())) {
            if (i11 == 403) {
                m20988p();
            } else {
                this.f17951j.m164513E0(2);
                setPPTFailed(C5947R.string.cxai_download_failed);
            }
        }
    }

    @Override // p802o5.InterfaceC38094a
    /* renamed from: e */
    public void mo20985e(String str, long j11, long j12) {
        if (TextUtils.equals(str, this.f17951j.m164509A0().getDownloadUrl())) {
            setDownloadProgress((int) ((j11 * 100) / j12));
        }
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
        this.f17942a.m21183n();
        C38095b.m156824e().m156834k(this);
        removeCallbacks(this.f17953l);
        removeCallbacks(this.f17952k);
    }

    /* renamed from: k */
    public final void m20986k() throws NoSuchAlgorithmException {
        File fileM19903j = C5900c.m19903j(this.f17951j);
        if (fileM19903j == null) {
            return;
        }
        if (fileM19903j.exists()) {
            m20977o(getContext(), fileM19903j);
            return;
        }
        setDownloadProgress(0);
        this.f17951j.m164513E0(0);
        C38095b.m156824e().m156828d(this.f17951j.m164509A0().getDownloadUrl(), fileM19903j.getParent(), fileM19903j.getName());
        C38095b.m156824e().m156825a(this);
    }

    /* renamed from: m */
    public final void m20987m(int i11) {
        this.f17951j.m164511C0(i11);
        this.f17947f.setNormal(getResources().getString(C5947R.string.cxai_saving));
        this.f17947f.setProgress(i11);
        this.f17947f.setVisibility(0);
        RunnableC6016b runnableC6016b = this.f17952k;
        runnableC6016b.progress = i11 + 1;
        postDelayed(runnableC6016b, 20L);
    }

    /* renamed from: p */
    public final void m20988p() {
        if (C5900c.m19905l(this.f17951j.m164509A0().getTaskKeyTime())) {
            this.f17951j.m164510B0(true);
            C5900c.m19909p(this.f17951j);
        } else {
            setDownloadProgress(0);
            this.f17951j.m164510B0(true);
            C5900c.m19910q(this.f17951j);
        }
    }

    /* renamed from: r */
    public final void m20989r(boolean z11) {
        this.f17948g.setVisibility(z11 ? 0 : 8);
        this.f17950i.setVisibility(z11 ? 0 : 8);
    }

    /* renamed from: t */
    public final void m20990t() throws NoSuchAlgorithmException {
        File fileM19903j = C5900c.m19903j(this.f17951j);
        if (fileM19903j == null || !fileM19903j.exists()) {
            return;
        }
        Uri uriFromFile = Uri.fromFile(fileM19903j);
        if (this.f17951j.m164441C(uriFromFile)) {
            return;
        }
        if (C0094d.m405e().m19009k().m19057a() && TextUtils.isEmpty(this.f17951j.m164509A0().getSimpleName())) {
            this.f17951j.m164453S(uriFromFile, true);
            MessageCenter.m19324q().m19329E(this.f17951j, new MessageSetting());
            C5709k.m19148h().m19154g(this.f17951j.m164478j(), this.f17951j.m164509A0().getStructure(), C5709k.f16974c, this.f17951j.m164488o());
        } else {
            String strM19899f = C5900c.m19899f(this.f17951j);
            C0096f c0096f = new C0096f(0);
            c0096f.m435h(strM19899f);
            c0096f.m434g(C0096f.f296f);
            C41879b.m169325b().mo91614F(getContext(), this.f17951j, uriFromFile, c0096f);
        }
    }

    /* renamed from: u */
    public final void m20991u() throws NoSuchAlgorithmException {
        File fileM19903j = C5900c.m19903j(this.f17951j);
        if (fileM19903j != null && this.f17951j.m164441C(Uri.fromFile(fileM19903j))) {
            m20987m(this.f17951j.m164514w0());
            return;
        }
        if (this.f17951j.mo19443D(0)) {
            this.f17949h.setText(C5947R.string.cxai_view_my_profile);
            this.f17949h.setVisibility(0);
        } else {
            if (fileM19903j == null || !fileM19903j.exists()) {
                return;
            }
            this.f17949h.setText(C5947R.string.cxai_save_cloud);
            this.f17949h.setVisibility(0);
        }
    }

    /* renamed from: v */
    public final void m20992v() {
        int createState = this.f17951j.m164509A0().getCreateState();
        String coverUrl = this.f17951j.m164509A0().getCoverUrl();
        if ((createState == 0 || createState == 2) && TextUtils.isEmpty(coverUrl)) {
            this.f17945d.m133502j(15.0f);
            this.f17945d.postInvalidate();
            this.f17945d.setVisibility(0);
        }
        if (createState == 0) {
            ComponentCallbacks2C5403c.m17355F(this).mo17595w().mo17512p(Integer.valueOf(C5947R.drawable.cxai_gif_loading_double_dot)).m17547m1(this.f17946e);
            this.f17946e.setVisibility(0);
        }
    }

    /* renamed from: w */
    public final void m20993w() {
        String coverUrl = this.f17951j.m164509A0().getCoverUrl();
        if (TextUtils.isEmpty(coverUrl)) {
            coverUrl = this.f17951j.m164509A0().getTemplateImg();
        }
        ComponentCallbacks2C5403c.m17354E(getContext()).mo17592t().load(coverUrl).mo18336x0(C5947R.drawable.cxai_ic_image_placeholder).mo18337y(C5947R.drawable.cxai_ic_image_placeholder).m17547m1(this.f17944c);
        this.f17943b.setVisibility(0);
    }

    /* renamed from: x */
    public final void m20994x() {
        m20976n(this.f17951j.m164515x0() + 1);
    }

    /* renamed from: y */
    public final void m20995y() {
        if (!C38095b.m156824e().m156829f(this.f17951j.m164509A0().getDownloadUrl()) && this.f17951j.m164516y0() != 0) {
            m20989r(true);
        } else {
            setDownloadProgress(0);
            C38095b.m156824e().m156825a(this);
        }
    }

    /* renamed from: z */
    public final void m20996z() {
        int createState = this.f17951j.m164509A0().getCreateState();
        if (createState == 0) {
            m20994x();
        } else if (createState == 1) {
            m20995y();
        } else if (createState == 2) {
            setPPTFailed(C5947R.string.cxai_create_failed);
        }
    }

    public AiAnswerPPTView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17952k = new RunnableC6016b();
        this.f17953l = new RunnableC6017c();
        m20975l();
    }

    /* renamed from: l */
    private void m20975l() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_ppt, this);
        this.f17942a = (AiPPTStyleView) viewInflate.findViewById(C5947R.id.view_ppt_style);
        this.f17943b = viewInflate.findViewById(C5947R.id.cl_cover_container);
        this.f17944c = (ShapeableImageView) viewInflate.findViewById(C5947R.id.iv_ppt_cover);
        BlurTarget blurTarget = (BlurTarget) viewInflate.findViewById(C5947R.id.view_blur_target);
        this.f17945d = (BlurView) viewInflate.findViewById(C5947R.id.view_blur);
        this.f17946e = (ImageView) viewInflate.findViewById(C5947R.id.iv_loading);
        this.f17947f = (CreateProgressView) viewInflate.findViewById(C5947R.id.view_create_progress);
        this.f17948g = (TextView) viewInflate.findViewById(C5947R.id.tv_download);
        this.f17949h = (ShapeTextView) viewInflate.findViewById(C5947R.id.tv_save_to_cloud);
        this.f17950i = viewInflate.findViewById(C5947R.id.ll_bottom_buttons);
        this.f17944c.setOnClickListener(this);
        this.f17948g.setOnClickListener(this);
        this.f17949h.setOnClickListener(this);
        this.f17947f.setCallback(new CreateProgressView.InterfaceC6101a() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.j
            @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.CreateProgressView.InterfaceC6101a
            /* renamed from: a */
            public final void mo21029a() throws NoSuchAlgorithmException {
                this.f18050a.m20979s();
            }
        });
        this.f17945d.m133504l(blurTarget);
        this.f17945d.setClipToOutline(true);
        this.f17945d.setOutlineProvider(new C6015a());
    }

    /* renamed from: B */
    public final void m20981B() {
        C41879b.m169325b().mo91639k(getContext(), 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoSuchAlgorithmException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f17944c) {
            m20980A();
        } else if (view == this.f17949h) {
            if (this.f17951j.mo19443D(0)) {
                m20981B();
            } else {
                m20990t();
            }
        } else if (view == this.f17948g) {
            m20986k();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
