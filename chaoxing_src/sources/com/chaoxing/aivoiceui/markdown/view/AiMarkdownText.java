package com.chaoxing.aivoiceui.markdown.view;

import android.content.Context;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.C5947R;
import io.noties.markwon.image.C34308l;
import j40.C35046g;
import p599g7.C33265d;
import p617h7.AbstractC33592e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMarkdownText extends FrameLayout implements InterfaceC5983a {

    /* renamed from: a */
    public TextView f17704a;

    /* renamed from: b */
    public boolean f17705b;

    public AiMarkdownText(@NonNull Context context) {
        this(context, null);
    }

    public AiMarkdownText(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.aivoiceui.markdown.view.InterfaceC5983a
    /* renamed from: b */
    public void mo20516b(@NonNull AbstractC33592e abstractC33592e, @NonNull C34308l c34308l) {
        if (this.f17705b != abstractC33592e.m135891e()) {
            m20530d();
            this.f17705b = !abstractC33592e.m135891e();
        }
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) C33265d.m135036h(abstractC33592e.m135888a(), abstractC33592e.m135889b());
        if (abstractC33592e.m135890c() && spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
            spannableStringBuilder = (SpannableStringBuilder) spannableStringBuilder.subSequence(0, spannableStringBuilder.length() - 1);
        }
        c34308l.m137749d(spannableStringBuilder);
        C33265d.m135038j(this.f17704a, spannableStringBuilder);
        c34308l.m137751f(this.f17704a);
    }

    /* renamed from: c */
    public final void m20529c() {
        this.f17704a.setTextSize(1, C33265d.m135032d().m135005e());
        if (Build.VERSION.SDK_INT >= 28) {
            this.f17704a.setLineHeight(C33265d.m135032d().m135003c());
        } else {
            this.f17704a.setLineSpacing(C33265d.m135032d().m135002b(), C33265d.m135032d().m135004d());
        }
        this.f17704a.setTextColor(-14999770);
    }

    /* renamed from: d */
    public final void m20530d() {
        this.f17704a.setTextSize(1, C33265d.m135032d().m135014n());
        if (Build.VERSION.SDK_INT >= 28) {
            this.f17704a.setLineHeight(C33265d.m135032d().m135012l());
        } else {
            this.f17704a.setLineSpacing(C33265d.m135032d().m135011k(), C33265d.m135032d().m135013m());
        }
        this.f17704a.setTextColor(-9209472);
    }

    public TextView getContent() {
        return this.f17704a;
    }

    @Override // com.chaoxing.aivoiceui.markdown.view.InterfaceC5983a
    public String getCopyText() {
        return this.f17704a.getText().toString();
    }

    public AiMarkdownText(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20528a();
    }

    /* renamed from: a */
    private void m20528a() {
        TextView textView = (TextView) View.inflate(getContext(), C5947R.layout.cxai_view_markdown_text, this).findViewById(C5947R.id.tv_markdown);
        this.f17704a = textView;
        textView.setSpannableFactory(C35046g.m139088a());
        m20529c();
    }
}
