package p981u8;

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
public class C40484a {

    /* renamed from: a */
    public SpannableString f147779a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: u8.a$a */
    public class a extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ View.OnClickListener f147780a;

        /* renamed from: b */
        public final /* synthetic */ int f147781b;

        /* renamed from: c */
        public final /* synthetic */ boolean f147782c;

        public a(View.OnClickListener onClickListener, int i11, boolean z11) {
            this.f147780a = onClickListener;
            this.f147781b = i11;
            this.f147782c = z11;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(this.f147781b);
            textPaint.setUnderlineText(this.f147782c);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            View.OnClickListener onClickListener = this.f147780a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: a */
    public SpannableString m164585a() {
        return this.f147779a;
    }

    /* renamed from: b */
    public void m164586b(TextView textView) {
        textView.setText(this.f147779a);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: c */
    public C40484a m164587c(int i11, int i12) {
        this.f147779a.setSpan(new StyleSpan(1), i11, i12, 33);
        this.f147779a.setSpan(new RelativeSizeSpan(1.2f), i11, i12, 33);
        return this;
    }

    /* renamed from: d */
    public C40484a m164588d(int i11, int i12, int i13, boolean z11, View.OnClickListener onClickListener) {
        this.f147779a.setSpan(new a(onClickListener, i13, z11), i11, i12, 33);
        return this;
    }

    /* renamed from: e */
    public C40484a m164589e(int i11, int i12, int i13) {
        this.f147779a.setSpan(new ForegroundColorSpan(i13), i11, i12, 33);
        return this;
    }

    /* renamed from: f */
    public C40484a m164590f(int i11, int i12) {
        this.f147779a.setSpan(new StyleSpan(2), i11, i12, 33);
        return this;
    }

    public C40484a(String str) {
        this.f147779a = new SpannableString(str);
    }
}
