package y30;

import android.graphics.Paint;
import android.text.Spanned;
import android.text.style.LineHeightSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Px;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y30.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41531h implements LineHeightSpan {

    /* renamed from: a */
    public final int f150892a;

    @NonNull
    /* renamed from: a */
    public static C41531h m168019a(@Px int i11) {
        return new C41531h(i11);
    }

    /* renamed from: b */
    public static boolean m168020b(int i11, CharSequence charSequence, Object obj) {
        int spanEnd = ((Spanned) charSequence).getSpanEnd(obj);
        return spanEnd == i11 || spanEnd == i11 - 1;
    }

    public C41531h(@Px int i11) {
        this.f150892a = i11;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i11, int i12, int i13, int i14, Paint.FontMetricsInt fontMetricsInt) {
        if (m168020b(i12, charSequence, this)) {
            int i15 = fontMetricsInt.descent;
            int i16 = this.f150892a;
            fontMetricsInt.descent = i15 + i16;
            fontMetricsInt.bottom += i16;
        }
    }
}
