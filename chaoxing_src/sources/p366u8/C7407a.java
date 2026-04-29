package p366u8;

import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u8.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7407a {

    /* renamed from: a */
    public SpannableString f23066a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: u8.a$a */
    public class a extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ View.OnClickListener f23067a;

        /* renamed from: b */
        public final /* synthetic */ int f23068b;

        /* renamed from: c */
        public final /* synthetic */ boolean f23069c;

        public a(View.OnClickListener onClickListener, int i9, boolean z9) {
            this.f23067a = onClickListener;
            this.f23068b = i9;
            this.f23069c = z9;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(this.f23068b);
            textPaint.setUnderlineText(this.f23069c);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            View.OnClickListener onClickListener = this.f23067a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: a */
    public SpannableString m24788a() {
        return this.f23066a;
    }

    /* renamed from: b */
    public void m24789b(TextView textView) {
        textView.setText(this.f23066a);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: c */
    public C7407a m24790c(int i9, int i10) {
        this.f23066a.setSpan(new StyleSpan(1), i9, i10, 33);
        this.f23066a.setSpan(new RelativeSizeSpan(1.2f), i9, i10, 33);
        return this;
    }

    /* renamed from: d */
    public C7407a m24791d(int i9, int i10, int i11, boolean z9, View.OnClickListener onClickListener) {
        this.f23066a.setSpan(new a(onClickListener, i11, z9), i9, i10, 33);
        return this;
    }

    /* renamed from: e */
    public C7407a m24792e(int i9, int i10, int i11) {
        this.f23066a.setSpan(new ForegroundColorSpan(i11), i9, i10, 33);
        return this;
    }

    /* renamed from: f */
    public C7407a m24793f(int i9, int i10) {
        this.f23066a.setSpan(new StyleSpan(2), i9, i10, 33);
        return this;
    }

    public C7407a(String str) {
        this.f23066a = new SpannableString(str);
    }
}
