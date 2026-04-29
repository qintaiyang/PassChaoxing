package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttMapLocation;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewMapLocation extends AttachmentView {

    /* renamed from: m */
    public Context f27321m;

    /* renamed from: n */
    public LayoutInflater f27322n;

    /* renamed from: o */
    public RoundedImageView f27323o;

    /* renamed from: p */
    public TextView f27324p;

    /* renamed from: q */
    public TextView f27325q;

    /* renamed from: r */
    public ImageView f27326r;

    /* renamed from: s */
    public ViewGroup f27327s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewMapLocation$a */
    public class ViewOnClickListenerC8398a implements View.OnClickListener {
        public ViewOnClickListenerC8398a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewMapLocation.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewMapLocation$b */
    public class ViewOnClickListenerC8399b implements View.OnClickListener {
        public ViewOnClickListenerC8399b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewMapLocation attachmentViewMapLocation = AttachmentViewMapLocation.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewMapLocation.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewMapLocation.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewMapLocation(Context context) {
        super(context);
        m31965j(context);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewMapLocation$c */
    public static final class C8400c extends ImageSpan {
        public C8400c(Context context, int i11) {
            super(context, i11);
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i11, int i12, float f11, int i13, int i14, int i15, @NonNull Paint paint) {
            canvas.save();
            canvas.translate(f11, (((i15 - i13) / 2) - (getDrawable().getBounds().height() / 2)) + 2);
            getDrawable().draw(canvas);
            canvas.restore();
        }
    }

    /* renamed from: j */
    private void m31965j(Context context) {
        this.f27321m = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f27322n = layoutInflaterFrom;
        layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_map_location, (ViewGroup) this, true);
        m31966k(this);
    }

    /* renamed from: k */
    private void m31966k(View view) {
        this.f27323o = (RoundedImageView) findViewById(C8279R.id.ivImage);
        this.f27324p = (TextView) findViewById(C8279R.id.tvTitle);
        this.f27325q = (TextView) findViewById(C8279R.id.tvContent);
        this.f27326r = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27327s = (ViewGroup) findViewById(C8279R.id.llContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27324p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        boolean z11 = attachment != null && attachment.getAttachmentType() == 33;
        Attachment attachment2 = this.f27118g;
        if (attachment2 == null || attachment2.getAtt_map_location() == null || !z11) {
            mo31894f();
            return;
        }
        AttMapLocation att_map_location = this.f27118g.getAtt_map_location();
        if (att_map_location == null) {
            return;
        }
        C33962h.m137153b(getContext(), ImageUrlBuilder.m98169l(att_map_location.getIconUrl()).m98180k((int) C6514d.m23592a(this.f27321m, 50.0f)).m98174e((int) C6514d.m23592a(this.f27321m, 50.0f)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b(), this.f27323o, C8279R.drawable.lib_attachment_icon_resource_default);
        this.f27324p.setText(m31968i(att_map_location.getName()));
        this.f27325q.setText(att_map_location.getAddress());
        setClickable(true);
        m31967l();
        if (this.f27116e == 1) {
            this.f27326r.setVisibility(0);
            this.f27326r.setOnClickListener(new ViewOnClickListenerC8398a());
        } else {
            this.f27326r.setVisibility(8);
            this.f27326r.setOnClickListener(null);
        }
        m31895g(this.f27326r, this.f27327s);
    }

    public AttachmentViewMapLocation(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m31965j(context);
    }

    /* renamed from: l */
    private void m31967l() {
        if (isClickable()) {
            setOnClickListener(new ViewOnClickListenerC8399b());
        }
    }

    /* renamed from: i */
    public final SpannableString m31968i(String str) {
        String str2 = "L";
        if (C33960f.m137137m(str)) {
            str2 = "L" + str;
        }
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new C8400c(getContext(), C8279R.drawable.lib_attachment_icon_location_tag), 0, 1, 17);
        return spannableString;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}
