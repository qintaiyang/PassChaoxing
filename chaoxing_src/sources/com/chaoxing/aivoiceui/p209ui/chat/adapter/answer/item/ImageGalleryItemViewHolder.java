package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.coze.C5709k;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.widget.CreateProgressView;
import com.chaoxing.aivoiceui.p209ui.chat.widget.RatioShapeableImageView;
import com.hjq.shape.view.ShapeTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import p006a5.C0094d;
import p006a5.C0096f;
import p1147z6.C41879b;
import p507d7.C32429p;
import p851p5.C38914c;
import p851p5.C38915d;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ImageGalleryItemViewHolder extends ItemBaseViewHolder<AiAgentImage> implements View.OnClickListener {

    /* renamed from: b */
    public final RatioShapeableImageView f18000b;

    /* renamed from: c */
    public final ShapeTextView f18001c;

    /* renamed from: d */
    public final ImageView f18002d;

    /* renamed from: e */
    public final ImageView f18003e;

    /* renamed from: f */
    public final CreateProgressView f18004f;

    /* renamed from: g */
    public final View f18005g;

    /* renamed from: h */
    public final TextView f18006h;

    /* renamed from: i */
    public final TextView f18007i;

    /* renamed from: j */
    public final Handler f18008j;

    /* renamed from: k */
    public AiAgentImage f18009k;

    /* renamed from: l */
    public final RunnableC6028a f18010l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.item.ImageGalleryItemViewHolder$a */
    public class RunnableC6028a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int progress;

        public RunnableC6028a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = this.progress;
            if (i11 <= 99) {
                ImageGalleryItemViewHolder.this.m21033o(i11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m21033o(int i11) {
        this.f18004f.setNormal(this.itemView.getContext().getString(C5947R.string.cxai_saving));
        this.f18004f.setProgress(i11);
        this.f18004f.setVisibility(0);
        RunnableC6028a runnableC6028a = this.f18010l;
        runnableC6028a.progress = i11 + 1;
        this.f18008j.postDelayed(runnableC6028a, 20L);
    }

    /* renamed from: p */
    private void m21034p() {
        this.f18003e.setVisibility(8);
        this.f18002d.setVisibility(8);
        this.f18004f.setVisibility(8);
        this.f18005g.setVisibility(8);
        this.f18006h.setVisibility(8);
        this.f18007i.setVisibility(8);
        this.f18008j.removeCallbacks(this.f18010l);
    }

    /* renamed from: q */
    private void m21035q() throws NoSuchAlgorithmException {
        File fileM158871d = C38915d.m158871d(this.f18009k.getUrl());
        if (fileM158871d.exists()) {
            Uri uriFromFile = Uri.fromFile(fileM158871d);
            if (this.f18015a.m164441C(uriFromFile)) {
                return;
            }
            if (C0094d.m405e().m19009k().m19057a() && TextUtils.isEmpty(this.f18009k.getSimpleName())) {
                this.f18015a.m164453S(uriFromFile, true);
                MessageCenter.m19324q().m19329E(this.f18015a, new MessageSetting());
                C5709k.m19148h().m19153f(this.f18015a.m164478j(), uriFromFile, C5709k.f16975d, this.f18015a.m164488o());
                return;
            }
            C0096f c0096f = new C0096f(getAdapterPosition());
            c0096f.m434g(C0096f.f297g);
            c0096f.m436i(C38915d.m158870c(this.itemView.getContext(), fileM158871d));
            c0096f.m433f(true);
            if (!TextUtils.isEmpty(this.f18009k.getSimpleName())) {
                c0096f.m435h(C38915d.m158869b(this.f18009k.getUrl(), this.f18009k.getSimpleName()));
            }
            C41879b.m169325b().mo91614F(this.itemView.getContext(), this.f18015a, uriFromFile, c0096f);
        }
    }

    /* renamed from: r */
    private void m21036r() throws NoSuchAlgorithmException {
        File fileM158871d = C38915d.m158871d(this.f18009k.getUrl());
        if (fileM158871d.exists()) {
            Uri uriFromFile = Uri.fromFile(fileM158871d);
            AbstractC40454m abstractC40454m = this.f18015a;
            if (abstractC40454m == null || abstractC40454m.m164441C(uriFromFile)) {
                return;
            }
            C32429p.m132069b(this.f18015a, uriFromFile);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: k */
    public void mo21038k() {
        this.f18008j.removeCallbacks(this.f18010l);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo21030j(AiAgentImage aiAgentImage) throws NoSuchAlgorithmException {
        this.f18009k = aiAgentImage;
        m21034p();
        this.f18000b.setRatio(aiAgentImage.getAspectRatio());
        this.f18001c.setVisibility(8);
        if (aiAgentImage.getState() == -1) {
            m21043v();
        } else if (aiAgentImage.getState() == -2 || aiAgentImage.getState() == -3) {
            m21041t();
        } else {
            m21042u(aiAgentImage);
        }
        m21040s();
    }

    /* renamed from: s */
    public final void m21040s() throws NoSuchAlgorithmException {
        File fileM158871d = C38915d.m158871d(this.f18009k.getUrl());
        if (this.f18015a.m164441C(Uri.fromFile(fileM158871d))) {
            m21033o(getAdapterPosition());
            return;
        }
        boolean zExists = fileM158871d.exists();
        this.f18005g.setVisibility(0);
        if (this.f18015a.mo19443D(getAdapterPosition())) {
            this.f18006h.setText(C5947R.string.cxai_view_my_profile);
            this.f18006h.setVisibility(0);
        } else if (fileM158871d.exists()) {
            this.f18006h.setText(C5947R.string.cxai_save_cloud);
            this.f18006h.setVisibility(0);
        }
        this.f18007i.setVisibility(zExists ? 0 : 8);
    }

    /* renamed from: t */
    public final void m21041t() {
        this.f18002d.setVisibility(0);
        this.f18000b.setImageResource(C5947R.drawable.cxai_placeholder_image_gallery2);
    }

    /* renamed from: u */
    public final void m21042u(AiAgentImage aiAgentImage) throws NoSuchAlgorithmException {
        this.f18001c.setVisibility(0);
        File fileM158871d = C38915d.m158871d(aiAgentImage.getUrl());
        if (fileM158871d.exists()) {
            ComponentCallbacks2C5403c.m17354E(this.f18000b.getContext()).mo17506c(fileM158871d).mo18336x0(C5947R.drawable.cxai_placeholder_image_gallery2).mo18337y(C5947R.drawable.cxai_placeholder_image_gallery2).m17547m1(this.f18000b);
        } else {
            this.f18000b.setImageResource(C5947R.drawable.cxai_placeholder_image_gallery2);
            C38914c.m158860h().m158866g(this.f18015a, aiAgentImage.getUrl(), fileM158871d);
        }
    }

    /* renamed from: v */
    public final void m21043v() {
        ComponentCallbacks2C5403c.m17355F(this.f18003e).mo17595w().mo17512p(Integer.valueOf(C5947R.drawable.cxai_gif_loading_double_dot)).m17547m1(this.f18003e);
        this.f18003e.setVisibility(0);
        this.f18000b.setImageResource(C5947R.drawable.cxai_placeholder_image_gallery2);
    }

    public ImageGalleryItemViewHolder(@NonNull View view) {
        super(view);
        this.f18008j = new Handler();
        this.f18010l = new RunnableC6028a();
        RatioShapeableImageView ratioShapeableImageView = (RatioShapeableImageView) view.findViewById(C5947R.id.iv_image);
        this.f18000b = ratioShapeableImageView;
        this.f18001c = (ShapeTextView) view.findViewById(C5947R.id.tv_aigc_tip);
        this.f18002d = (ImageView) view.findViewById(C5947R.id.iv_error);
        this.f18003e = (ImageView) view.findViewById(C5947R.id.iv_loading);
        this.f18004f = (CreateProgressView) view.findViewById(C5947R.id.view_create_progress);
        this.f18005g = view.findViewById(C5947R.id.ll_bottom_buttons);
        TextView textView = (TextView) view.findViewById(C5947R.id.tv_save_to_cloud);
        this.f18006h = textView;
        TextView textView2 = (TextView) view.findViewById(C5947R.id.tv_save_to_gallery);
        this.f18007i = textView2;
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        ratioShapeableImageView.setShapeAppearanceModel(ratioShapeableImageView.getShapeAppearanceModel().toBuilder().setAllCornerSizes(C5659d.m18810a(view.getContext(), 4.0f)).build());
    }

    /* renamed from: w */
    private void m21037w() {
        C41879b.m169325b().mo91639k(this.itemView.getContext(), 2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoSuchAlgorithmException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18006h) {
            if (this.f18015a.mo19443D(getAdapterPosition())) {
                m21037w();
            } else {
                m21035q();
            }
        } else if (view == this.f18007i) {
            m21036r();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
