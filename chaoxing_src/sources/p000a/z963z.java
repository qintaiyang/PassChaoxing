package p000a;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.iflytek.cloud.msc.util.log.DebugLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class z963z extends View {

    /* renamed from: a */
    private Drawable f11a;

    /* renamed from: b */
    private Drawable f12b;

    /* renamed from: c */
    private PaintFlagsDrawFilter f13c;

    /* renamed from: d */
    Path f14d;

    public void finalize() throws Throwable {
        this.f11a = null;
        this.f12b = null;
        super.finalize();
    }

    public void setVolume(int i11) {
        this.f14d.reset();
        this.f14d.addCircle(0.0f, 0.0f, (this.f11a.getIntrinsicWidth() * i11) / 12, Path.Direction.CCW);
    }

    public z963z(Context context) {
        super(context);
        this.f13c = new PaintFlagsDrawFilter(1, 2);
        try {
            this.f11a = z895z.m12b(getContext(), "voice_empty");
            this.f12b = z895z.m12b(getContext(), "voice_full");
            this.f11a.setBounds(new Rect((-this.f11a.getIntrinsicWidth()) / 2, (-this.f11a.getIntrinsicHeight()) / 2, this.f11a.getIntrinsicWidth() / 2, this.f11a.getIntrinsicHeight() / 2));
            this.f12b.setBounds(new Rect((-this.f12b.getIntrinsicWidth()) / 2, (-this.f12b.getIntrinsicHeight()) / 2, this.f12b.getIntrinsicWidth() / 2, this.f12b.getIntrinsicHeight() / 2));
            this.f14d = new Path();
            setVolume(0);
        } catch (Exception e11) {
            DebugLog.LogE(e11);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        canvas.setDrawFilter(this.f13c);
        canvas.translate(getWidth() / 2, getHeight() / 2);
        this.f11a.draw(canvas);
        canvas.clipPath(this.f14d);
        this.f12b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        Drawable background = getBackground();
        if (background != null) {
            size = background.getMinimumWidth();
            size2 = background.getMinimumHeight();
        }
        setMeasuredDimension(View.resolveSize(size, i11), View.resolveSize(size2, i12));
    }
}
