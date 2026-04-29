package com.chaoxing.aivoiceui.markdown.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.persistent.message.model.MessageImageInfo;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.noties.markwon.image.C34308l;
import java.util.List;
import je.C35139a;
import org.commonmark.node.Image;
import p599g7.C33265d;
import p599g7.C33271j;
import p599g7.C33272k;
import p617h7.AbstractC33592e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMarkdownImage extends RelativeLayout implements InterfaceC5983a, View.OnClickListener, C33271j.b {

    /* renamed from: a */
    public ImageView f17698a;

    /* renamed from: b */
    public Uri f17699b;

    public AiMarkdownImage(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public static Size m20518d(Uri uri, C35139a c35139a) {
        List<MessageImageInfo> list;
        if (c35139a == null || uri == null || (list = (List) c35139a.mo137821d(C33272k.f127733b)) == null) {
            return null;
        }
        for (MessageImageInfo messageImageInfo : list) {
            if (TextUtils.equals(uri.toString(), messageImageInfo.getUri())) {
                return new Size(messageImageInfo.getWidth(), messageImageInfo.getHeight());
            }
        }
        return null;
    }

    public AiMarkdownImage(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: f */
    public static String m20520f(C35139a c35139a) {
        if (c35139a == null) {
            return null;
        }
        return (String) c35139a.mo137821d(C33272k.f127734c);
    }

    @Override // com.chaoxing.aivoiceui.markdown.view.InterfaceC5983a
    public String getCopyText() {
        return "";
    }

    public AiMarkdownImage(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20521g();
    }

    /* renamed from: c */
    public static Size m20517c(Size size) {
        float f11;
        int iM135007g = C33265d.m135032d().m135007g();
        int iM135006f = C33265d.m135032d().m135006f();
        int iM135009i = C33265d.m135032d().m135009i();
        int iM135008h = C33265d.m135032d().m135008h();
        int width = size.getWidth();
        int height = size.getHeight();
        if (width > iM135009i) {
            f11 = (width * 1.0f) / iM135007g;
        } else {
            f11 = (width * 1.0f) / iM135009i;
            iM135007g = iM135009i;
        }
        return new Size(iM135007g, Math.max(iM135008h, Math.min((int) ((height / f11) + 0.5f), iM135006f)));
    }

    /* renamed from: e */
    public static Uri m20519e(Image image) {
        try {
            return Uri.parse(image.getDestination());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: g */
    private void m20521g() {
        this.f17698a = (ImageView) View.inflate(getContext(), C5947R.layout.cxai_view_markdown_image, this).findViewById(C5947R.id.iv_image);
        setOnClickListener(this);
    }

    private int getParentWith() {
        if (getParent() instanceof ViewGroup) {
            return ((ViewGroup) getParent()).getMeasuredWidth();
        }
        return 0;
    }

    @Override // p599g7.C33271j.b
    /* renamed from: a */
    public void mo20522a(Drawable drawable) {
        Size sizeM20517c = m20517c(new Size(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f17698a.getLayoutParams();
        layoutParams.width = sizeM20517c.getWidth();
        layoutParams.height = sizeM20517c.getHeight();
        this.f17698a.setLayoutParams(layoutParams);
        this.f17698a.setImageDrawable(drawable);
    }

    @Override // com.chaoxing.aivoiceui.markdown.view.InterfaceC5983a
    /* renamed from: b */
    public void mo20516b(@NonNull AbstractC33592e abstractC33592e, @NonNull C34308l c34308l) {
        Uri uriM20519e = m20519e((Image) abstractC33592e.m135888a());
        this.f17699b = uriM20519e;
        Size sizeM20518d = m20518d(uriM20519e, abstractC33592e.m135889b());
        if (sizeM20518d != null && this.f17699b != null) {
            Size sizeM20517c = m20517c(sizeM20518d);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f17698a.getLayoutParams();
            layoutParams.width = sizeM20517c.getWidth();
            layoutParams.height = sizeM20517c.getHeight();
            this.f17698a.setLayoutParams(layoutParams);
            ComponentCallbacks2C5403c.m17354E(this.f17698a.getContext()).mo17593u().mo17509k(this.f17699b).mo18336x0(C5947R.drawable.cxai_ic_image_placeholder).mo18337y(C5947R.drawable.cxai_ic_image_placeholder).m17547m1(this.f17698a);
        } else {
            this.f17698a.setImageResource(C5947R.drawable.cxai_ic_image_placeholder);
            String strM20520f = m20520f(abstractC33592e.m135889b());
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f17698a.getLayoutParams();
            layoutParams2.width = Math.max(C33265d.m135032d().m135009i(), getParentWith());
            layoutParams2.height = C33265d.m135032d().m135008h() * 2;
            this.f17698a.setLayoutParams(layoutParams2);
            if (this.f17699b != null) {
                C33271j.m135051d().m135054e(this, strM20520f, this.f17699b, this);
            }
        }
        Log.d("zzzz::", this.f17699b.toString() + "");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (this.f17699b != null) {
            C33265d.m135031c().mo4008b(getContext(), this.f17699b);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f17699b != null) {
            C33271j.m135051d().m135052b(getContext(), this.f17699b.toString());
        }
    }
}
