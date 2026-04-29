package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item;

import a5.d;
import a5.f;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.coze.C5183k;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.widget.CreateProgressView;
import com.chaoxing.aivoiceui.p176ui.chat.widget.RatioShapeableImageView;
import com.hjq.shape.view.ShapeTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import p185d7.C5718p;
import p312p5.C6615c;
import p312p5.C6616d;
import p363u5.AbstractC7384m;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ImageGalleryItemViewHolder extends ItemBaseViewHolder<AiAgentImage> implements View.OnClickListener {

    /* renamed from: b */
    public final RatioShapeableImageView f16273b;

    /* renamed from: c */
    public final ShapeTextView f16274c;

    /* renamed from: d */
    public final ImageView f16275d;

    /* renamed from: e */
    public final ImageView f16276e;

    /* renamed from: f */
    public final CreateProgressView f16277f;

    /* renamed from: g */
    public final View f16278g;

    /* renamed from: h */
    public final TextView f16279h;

    /* renamed from: i */
    public final TextView f16280i;

    /* renamed from: j */
    public final Handler f16281j;

    /* renamed from: k */
    public AiAgentImage f16282k;

    /* renamed from: l */
    public final RunnableC5502a f16283l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.item.ImageGalleryItemViewHolder$a */
    public class RunnableC5502a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int progress;

        public RunnableC5502a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i9 = this.progress;
            if (i9 <= 99) {
                ImageGalleryItemViewHolder.this.m17782o(i9);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m17782o(int i9) {
        this.f16277f.setNormal(this.itemView.getContext().getString(C5421R.string.cxai_saving));
        this.f16277f.setProgress(i9);
        this.f16277f.setVisibility(0);
        RunnableC5502a runnableC5502a = this.f16283l;
        runnableC5502a.progress = i9 + 1;
        this.f16281j.postDelayed(runnableC5502a, 20L);
    }

    /* renamed from: p */
    private void m17783p() {
        this.f16276e.setVisibility(8);
        this.f16275d.setVisibility(8);
        this.f16277f.setVisibility(8);
        this.f16278g.setVisibility(8);
        this.f16279h.setVisibility(8);
        this.f16280i.setVisibility(8);
        this.f16281j.removeCallbacks(this.f16283l);
    }

    /* renamed from: q */
    private void m17784q() throws NoSuchAlgorithmException {
        File fileM21764d = C6616d.m21764d(this.f16282k.getUrl());
        if (fileM21764d.exists()) {
            Uri uriFromFile = Uri.fromFile(fileM21764d);
            if (this.f16288a.m24663C(uriFromFile)) {
                return;
            }
            if (d.e().m15749k().m15797a() && TextUtils.isEmpty(this.f16282k.getSimpleName())) {
                this.f16288a.m24675S(uriFromFile, true);
                MessageCenter.m16064q().m16069E(this.f16288a, new MessageSetting());
                C5183k.m15888h().m15893f(this.f16288a.m24700j(), uriFromFile, C5183k.f15248d, this.f16288a.m24710o());
                return;
            }
            f fVar = new f(getAdapterPosition());
            fVar.g("图片");
            fVar.i(C6616d.m21763c(this.itemView.getContext(), fileM21764d));
            fVar.f(true);
            if (!TextUtils.isEmpty(this.f16282k.getSimpleName())) {
                fVar.h(C6616d.m21762b(this.f16282k.getUrl(), this.f16282k.getSimpleName()));
            }
            C7910b.m26178b().mo26138F(this.itemView.getContext(), this.f16288a, uriFromFile, fVar);
        }
    }

    /* renamed from: r */
    private void m17785r() throws NoSuchAlgorithmException {
        File fileM21764d = C6616d.m21764d(this.f16282k.getUrl());
        if (fileM21764d.exists()) {
            Uri uriFromFile = Uri.fromFile(fileM21764d);
            AbstractC7384m abstractC7384m = this.f16288a;
            if (abstractC7384m == null || abstractC7384m.m24663C(uriFromFile)) {
                return;
            }
            C5718p.m19234b(this.f16288a, uriFromFile);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: k */
    public void mo17787k() {
        this.f16281j.removeCallbacks(this.f16283l);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo17779j(AiAgentImage aiAgentImage) throws NoSuchAlgorithmException {
        this.f16282k = aiAgentImage;
        m17783p();
        this.f16273b.setRatio(aiAgentImage.getAspectRatio());
        this.f16274c.setVisibility(8);
        if (aiAgentImage.getState() == -1) {
            m17792v();
        } else if (aiAgentImage.getState() == -2 || aiAgentImage.getState() == -3) {
            m17790t();
        } else {
            m17791u(aiAgentImage);
        }
        m17789s();
    }

    /* renamed from: s */
    public final void m17789s() throws NoSuchAlgorithmException {
        File fileM21764d = C6616d.m21764d(this.f16282k.getUrl());
        if (this.f16288a.m24663C(Uri.fromFile(fileM21764d))) {
            m17782o(getAdapterPosition());
            return;
        }
        boolean zExists = fileM21764d.exists();
        this.f16278g.setVisibility(0);
        if (this.f16288a.mo16183D(getAdapterPosition())) {
            this.f16279h.setText(C5421R.string.cxai_view_my_profile);
            this.f16279h.setVisibility(0);
        } else if (fileM21764d.exists()) {
            this.f16279h.setText(C5421R.string.cxai_save_cloud);
            this.f16279h.setVisibility(0);
        }
        this.f16280i.setVisibility(zExists ? 0 : 8);
    }

    /* renamed from: t */
    public final void m17790t() {
        this.f16275d.setVisibility(0);
        this.f16273b.setImageResource(C5421R.drawable.cxai_placeholder_image_gallery2);
    }

    /* renamed from: u */
    public final void m17791u(AiAgentImage aiAgentImage) throws NoSuchAlgorithmException {
        this.f16274c.setVisibility(0);
        File fileM21764d = C6616d.m21764d(aiAgentImage.getUrl());
        if (fileM21764d.exists()) {
            ComponentCallbacks2C4877c.m14084E(this.f16273b.getContext()).mo14236c(fileM21764d).m15066x0(C5421R.drawable.cxai_placeholder_image_gallery2).m15067y(C5421R.drawable.cxai_placeholder_image_gallery2).m14277m1(this.f16273b);
        } else {
            this.f16273b.setImageResource(C5421R.drawable.cxai_placeholder_image_gallery2);
            C6615c.m21753h().m21759g(this.f16288a, aiAgentImage.getUrl(), fileM21764d);
        }
    }

    /* renamed from: v */
    public final void m17792v() {
        ComponentCallbacks2C4877c.m14085F(this.f16276e).m14325w().mo14242p(Integer.valueOf(C5421R.drawable.cxai_gif_loading_double_dot)).m14277m1(this.f16276e);
        this.f16276e.setVisibility(0);
        this.f16273b.setImageResource(C5421R.drawable.cxai_placeholder_image_gallery2);
    }

    public ImageGalleryItemViewHolder(@NonNull View view) {
        super(view);
        this.f16281j = new Handler();
        this.f16283l = new RunnableC5502a();
        RatioShapeableImageView ratioShapeableImageView = (RatioShapeableImageView) view.findViewById(C5421R.id.iv_image);
        this.f16273b = ratioShapeableImageView;
        this.f16274c = view.findViewById(C5421R.id.tv_aigc_tip);
        this.f16275d = (ImageView) view.findViewById(C5421R.id.iv_error);
        this.f16276e = (ImageView) view.findViewById(C5421R.id.iv_loading);
        this.f16277f = (CreateProgressView) view.findViewById(C5421R.id.view_create_progress);
        this.f16278g = view.findViewById(C5421R.id.ll_bottom_buttons);
        TextView textView = (TextView) view.findViewById(C5421R.id.tv_save_to_cloud);
        this.f16279h = textView;
        TextView textView2 = (TextView) view.findViewById(C5421R.id.tv_save_to_gallery);
        this.f16280i = textView2;
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        ratioShapeableImageView.setShapeAppearanceModel(ratioShapeableImageView.getShapeAppearanceModel().toBuilder().setAllCornerSizes(C5133d.m15540a(view.getContext(), 4.0f)).build());
    }

    /* renamed from: w */
    private void m17786w() {
        C7910b.m26178b().mo26161k(this.itemView.getContext(), 2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoSuchAlgorithmException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16279h) {
            if (this.f16288a.mo16183D(getAdapterPosition())) {
                m17786w();
            } else {
                m17784q();
            }
        } else if (view == this.f16280i) {
            m17785r();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
