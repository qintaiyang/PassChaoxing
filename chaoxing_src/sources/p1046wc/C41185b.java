package p1046wc;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41185b extends AbstractC41184a {
    @Override // p1046wc.AbstractC41184a
    /* renamed from: d */
    public void mo166570d(Context context) {
        Paint paint = new Paint();
        this.f149505a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f149506b = paint2;
        paint2.setColor(-1);
        this.f149506b.setStyle(Paint.Style.STROKE);
        this.f149506b.setShadowLayer(6.0f, 1.0f, 1.0f, Color.parseColor("#40000000"));
        this.f149506b.setAntiAlias(true);
        this.f149506b.setStrokeWidth(C6514d.m23592a(context, 1.5f));
    }

    /* renamed from: e */
    public void m166571e(int i11) {
        this.f149505a.setAlpha(m166567a(i11));
    }

    public C41185b(Context context) {
        super(context);
    }
}
