package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import a5.d;
import a5.f;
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
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicore.coze.C5183k;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.request.agent.ppt.C5374c;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.ppt.AiPPTStyleView;
import com.chaoxing.aivoiceui.p176ui.chat.widget.CreateProgressView;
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
import p179d1.C5684o;
import p279m7.InterfaceC6246f;
import p297o5.C6334b;
import p297o5.InterfaceC6333a;
import p363u5.AbstractC7384m;
import p363u5.C7387p;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerPPTView extends RelativeLayout implements InterfaceC5510p, View.OnClickListener, InterfaceC6333a {

    /* renamed from: a */
    public AiPPTStyleView f16215a;

    /* renamed from: b */
    public View f16216b;

    /* renamed from: c */
    public ShapeableImageView f16217c;

    /* renamed from: d */
    public BlurView f16218d;

    /* renamed from: e */
    public ImageView f16219e;

    /* renamed from: f */
    public CreateProgressView f16220f;

    /* renamed from: g */
    public TextView f16221g;

    /* renamed from: h */
    public ShapeTextView f16222h;

    /* renamed from: i */
    public View f16223i;

    /* renamed from: j */
    public C7387p f16224j;

    /* renamed from: k */
    public final RunnableC5490b f16225k;

    /* renamed from: l */
    public final RunnableC5491c f16226l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.AiAnswerPPTView$a */
    public class C5489a extends ViewOutlineProvider {
        public C5489a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            AiAnswerPPTView.this.f16218d.getBackground().getOutline(outline);
            outline.setAlpha(1.0f);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.AiAnswerPPTView$b */
    public class RunnableC5490b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int progress;

        public RunnableC5490b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i9 = this.progress;
            if (i9 <= 99) {
                AiAnswerPPTView.this.m17733m(i9);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.AiAnswerPPTView$c */
    public class RunnableC5491c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int progress;

        public RunnableC5491c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i9 = this.progress;
            if (i9 <= 99) {
                AiAnswerPPTView.this.m17722n(i9);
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
    public void m17722n(int i9) {
        this.f16224j.m24734D0(i9);
        this.f16220f.setNormal(getResources().getString(C5421R.string.cxai_creating2));
        this.f16220f.setProgress(i9);
        this.f16220f.setVisibility(0);
        RunnableC5491c runnableC5491c = this.f16226l;
        runnableC5491c.progress = i9 + 1;
        postDelayed(runnableC5491c, 350L);
    }

    /* renamed from: o */
    public static void m17723o(Context context, File file) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addFlags(C5684o.f17438p);
        intent.addFlags(1);
        intent.setDataAndType(FileProvider.getUriForFile(context, context.getPackageName() + ".AiStarFileProvider", file), "application/vnd.ms-powerpoint");
        context.startActivity(intent);
    }

    /* renamed from: q */
    private void m17724q() {
        this.f16215a.m17932n();
        this.f16216b.setVisibility(8);
        this.f16218d.setVisibility(8);
        this.f16219e.setVisibility(8);
        this.f16220f.setVisibility(8);
        this.f16221g.setVisibility(8);
        this.f16223i.setVisibility(8);
        this.f16222h.setVisibility(8);
        removeCallbacks(this.f16226l);
        removeCallbacks(this.f16225k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m17725s() throws NoSuchAlgorithmException {
        int createState = this.f16224j.m24731A0().getCreateState();
        if (createState == 1) {
            m17732k();
        } else if (createState == 2) {
            C5374c.m16649o(this.f16224j);
        }
    }

    private void setDownloadProgress(int i9) {
        this.f16220f.setNormal(getResources().getString(C5421R.string.cxai_downloading2));
        this.f16220f.setProgress(i9);
        this.f16220f.setVisibility(0);
        m17735r(false);
    }

    private void setPPTFailed(@StringRes int i9) {
        this.f16220f.setError(getResources().getString(i9));
        this.f16220f.setVisibility(0);
    }

    /* renamed from: A */
    public final void m17726A() {
        File fileM16644j;
        if (this.f16224j.m24731A0().getCreateState() == 1 && (fileM16644j = C5374c.m16644j(this.f16224j)) != null && fileM16644j.exists()) {
            m17723o(getContext(), fileM16644j);
        }
    }

    @Override // p297o5.InterfaceC6333a
    /* renamed from: a */
    public void mo17728a(String str) {
        if (TextUtils.equals(str, this.f16224j.m24731A0().getDownloadUrl())) {
            setDownloadProgress(0);
        }
    }

    @Override // p297o5.InterfaceC6333a
    /* renamed from: b */
    public void mo17729b(String str) throws NoSuchAlgorithmException {
        if (TextUtils.equals(str, this.f16224j.m24731A0().getDownloadUrl())) {
            this.f16224j.m24735E0(1);
            this.f16220f.setVisibility(8);
            m17735r(true);
            m17737u();
        }
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) throws NoSuchAlgorithmException {
        this.f16224j = (C7387p) abstractC7384m;
        m17724q();
        if (this.f16224j.m24731A0().getCreateState() < 0) {
            if (this.f16224j.m24731A0().getStructState() == 1) {
                this.f16215a.setData(this.f16224j);
            }
        } else {
            m17739w();
            m17742z();
            m17738v();
            m17737u();
        }
    }

    @Override // p297o5.InterfaceC6333a
    /* renamed from: d */
    public void mo17730d(String str, int i9, String str2) {
        if (TextUtils.equals(str, this.f16224j.m24731A0().getDownloadUrl())) {
            if (i9 == 403) {
                m17734p();
            } else {
                this.f16224j.m24735E0(2);
                setPPTFailed(C5421R.string.cxai_download_failed);
            }
        }
    }

    @Override // p297o5.InterfaceC6333a
    /* renamed from: e */
    public void mo17731e(String str, long j9, long j10) {
        if (TextUtils.equals(str, this.f16224j.m24731A0().getDownloadUrl())) {
            setDownloadProgress((int) ((j9 * 100) / j10));
        }
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
        this.f16215a.m17932n();
        C6334b.m21117e().m21127k(this);
        removeCallbacks(this.f16226l);
        removeCallbacks(this.f16225k);
    }

    /* renamed from: k */
    public final void m17732k() throws NoSuchAlgorithmException {
        File fileM16644j = C5374c.m16644j(this.f16224j);
        if (fileM16644j == null) {
            return;
        }
        if (fileM16644j.exists()) {
            m17723o(getContext(), fileM16644j);
            return;
        }
        setDownloadProgress(0);
        this.f16224j.m24735E0(0);
        C6334b.m21117e().m21121d(this.f16224j.m24731A0().getDownloadUrl(), fileM16644j.getParent(), fileM16644j.getName());
        C6334b.m21117e().m21118a(this);
    }

    /* renamed from: m */
    public final void m17733m(int i9) {
        this.f16224j.m24733C0(i9);
        this.f16220f.setNormal(getResources().getString(C5421R.string.cxai_saving));
        this.f16220f.setProgress(i9);
        this.f16220f.setVisibility(0);
        RunnableC5490b runnableC5490b = this.f16225k;
        runnableC5490b.progress = i9 + 1;
        postDelayed(runnableC5490b, 20L);
    }

    /* renamed from: p */
    public final void m17734p() {
        if (C5374c.m16646l(this.f16224j.m24731A0().getTaskKeyTime())) {
            this.f16224j.m24732B0(true);
            C5374c.m16650p(this.f16224j);
        } else {
            setDownloadProgress(0);
            this.f16224j.m24732B0(true);
            C5374c.m16651q(this.f16224j);
        }
    }

    /* renamed from: r */
    public final void m17735r(boolean z9) {
        this.f16221g.setVisibility(z9 ? 0 : 8);
        this.f16223i.setVisibility(z9 ? 0 : 8);
    }

    /* renamed from: t */
    public final void m17736t() throws NoSuchAlgorithmException {
        File fileM16644j = C5374c.m16644j(this.f16224j);
        if (fileM16644j == null || !fileM16644j.exists()) {
            return;
        }
        Uri uriFromFile = Uri.fromFile(fileM16644j);
        if (this.f16224j.m24663C(uriFromFile)) {
            return;
        }
        if (d.e().m15749k().m15797a() && TextUtils.isEmpty(this.f16224j.m24731A0().getSimpleName())) {
            this.f16224j.m24675S(uriFromFile, true);
            MessageCenter.m16064q().m16069E(this.f16224j, new MessageSetting());
            C5183k.m15888h().m15894g(this.f16224j.m24700j(), this.f16224j.m24731A0().getStructure(), C5183k.f15247c, this.f16224j.m24710o());
        } else {
            String strM16640f = C5374c.m16640f(this.f16224j);
            f fVar = new f(0);
            fVar.h(strM16640f);
            fVar.g("PPT");
            C7910b.m26178b().mo26138F(getContext(), this.f16224j, uriFromFile, fVar);
        }
    }

    /* renamed from: u */
    public final void m17737u() throws NoSuchAlgorithmException {
        File fileM16644j = C5374c.m16644j(this.f16224j);
        if (fileM16644j != null && this.f16224j.m24663C(Uri.fromFile(fileM16644j))) {
            m17733m(this.f16224j.m24736w0());
            return;
        }
        if (this.f16224j.mo16183D(0)) {
            this.f16222h.setText(C5421R.string.cxai_view_my_profile);
            this.f16222h.setVisibility(0);
        } else {
            if (fileM16644j == null || !fileM16644j.exists()) {
                return;
            }
            this.f16222h.setText(C5421R.string.cxai_save_cloud);
            this.f16222h.setVisibility(0);
        }
    }

    /* renamed from: v */
    public final void m17738v() {
        int createState = this.f16224j.m24731A0().getCreateState();
        String coverUrl = this.f16224j.m24731A0().getCoverUrl();
        if ((createState == 0 || createState == 2) && TextUtils.isEmpty(coverUrl)) {
            this.f16218d.j(15.0f);
            this.f16218d.postInvalidate();
            this.f16218d.setVisibility(0);
        }
        if (createState == 0) {
            ComponentCallbacks2C4877c.m14085F(this).m14325w().mo14242p(Integer.valueOf(C5421R.drawable.cxai_gif_loading_double_dot)).m14277m1(this.f16219e);
            this.f16219e.setVisibility(0);
        }
    }

    /* renamed from: w */
    public final void m17739w() {
        String coverUrl = this.f16224j.m24731A0().getCoverUrl();
        if (TextUtils.isEmpty(coverUrl)) {
            coverUrl = this.f16224j.m24731A0().getTemplateImg();
        }
        ComponentCallbacks2C4877c.m14084E(getContext()).m14322t().load(coverUrl).m15066x0(C5421R.drawable.cxai_ic_image_placeholder).m15067y(C5421R.drawable.cxai_ic_image_placeholder).m14277m1(this.f16217c);
        this.f16216b.setVisibility(0);
    }

    /* renamed from: x */
    public final void m17740x() {
        m17722n(this.f16224j.m24737x0() + 1);
    }

    /* renamed from: y */
    public final void m17741y() {
        if (!C6334b.m21117e().m21122f(this.f16224j.m24731A0().getDownloadUrl()) && this.f16224j.m24738y0() != 0) {
            m17735r(true);
        } else {
            setDownloadProgress(0);
            C6334b.m21117e().m21118a(this);
        }
    }

    /* renamed from: z */
    public final void m17742z() {
        int createState = this.f16224j.m24731A0().getCreateState();
        if (createState == 0) {
            m17740x();
        } else if (createState == 1) {
            m17741y();
        } else if (createState == 2) {
            setPPTFailed(C5421R.string.cxai_create_failed);
        }
    }

    public AiAnswerPPTView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16225k = new RunnableC5490b();
        this.f16226l = new RunnableC5491c();
        m17721l();
    }

    /* renamed from: l */
    private void m17721l() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_ppt, this);
        this.f16215a = (AiPPTStyleView) viewInflate.findViewById(C5421R.id.view_ppt_style);
        this.f16216b = viewInflate.findViewById(C5421R.id.cl_cover_container);
        this.f16217c = viewInflate.findViewById(C5421R.id.iv_ppt_cover);
        BlurTarget blurTargetFindViewById = viewInflate.findViewById(C5421R.id.view_blur_target);
        this.f16218d = viewInflate.findViewById(C5421R.id.view_blur);
        this.f16219e = (ImageView) viewInflate.findViewById(C5421R.id.iv_loading);
        this.f16220f = (CreateProgressView) viewInflate.findViewById(C5421R.id.view_create_progress);
        this.f16221g = (TextView) viewInflate.findViewById(C5421R.id.tv_download);
        this.f16222h = viewInflate.findViewById(C5421R.id.tv_save_to_cloud);
        this.f16223i = viewInflate.findViewById(C5421R.id.ll_bottom_buttons);
        this.f16217c.setOnClickListener(this);
        this.f16221g.setOnClickListener(this);
        this.f16222h.setOnClickListener(this);
        this.f16220f.setCallback(new CreateProgressView.InterfaceC5575a() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.j
            @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.CreateProgressView.InterfaceC5575a
            /* renamed from: a */
            public final void mo17777a() throws NoSuchAlgorithmException {
                this.f16323a.m17725s();
            }
        });
        this.f16218d.l(blurTargetFindViewById);
        this.f16218d.setClipToOutline(true);
        this.f16218d.setOutlineProvider(new C5489a());
    }

    /* renamed from: B */
    public final void m17727B() {
        C7910b.m26178b().mo26161k(getContext(), 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoSuchAlgorithmException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16217c) {
            m17726A();
        } else if (view == this.f16222h) {
            if (this.f16224j.mo16183D(0)) {
                m17727B();
            } else {
                m17736t();
            }
        } else if (view == this.f16221g) {
            m17732k();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
