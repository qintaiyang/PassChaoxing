package p558ey;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ey.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32913b extends AbstractC32912a {

    /* renamed from: e */
    public static final int f126812e = 0;

    /* renamed from: f */
    public static final int f126813f = 1;

    /* renamed from: b */
    public int f126814b;

    /* renamed from: c */
    public int[] f126815c;

    /* renamed from: d */
    public float[] f126816d;

    /* renamed from: d */
    public static SpannableStringBuilder m133852d(CharSequence charSequence, int[] iArr, float[] fArr, int i11) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new C32913b().m133853e(iArr).m133854f(i11).m133855g(fArr), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // p558ey.AbstractC32912a
    /* renamed from: b */
    public void mo133850b(@NonNull Canvas canvas, @NonNull Paint paint, CharSequence charSequence, int i11, int i12, float f11, int i13, int i14, int i15) {
        paint.setShader(this.f126814b == 1 ? new LinearGradient(0.0f, 0.0f, 0.0f, paint.descent() - paint.ascent(), this.f126815c, this.f126816d, Shader.TileMode.REPEAT) : new LinearGradient(f11, 0.0f, f11 + m133849a(), 0.0f, this.f126815c, this.f126816d, Shader.TileMode.REPEAT));
        canvas.drawText(charSequence, i11, i12, f11, i14, paint);
    }

    /* renamed from: e */
    public C32913b m133853e(int[] iArr) {
        this.f126815c = iArr;
        return this;
    }

    /* renamed from: f */
    public C32913b m133854f(int i11) {
        this.f126814b = i11;
        return this;
    }

    /* renamed from: g */
    public C32913b m133855g(float[] fArr) {
        this.f126816d = fArr;
        return this;
    }
}
