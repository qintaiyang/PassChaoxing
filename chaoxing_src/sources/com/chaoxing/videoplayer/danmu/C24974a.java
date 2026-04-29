package com.chaoxing.videoplayer.danmu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import com.chaoxing.android.util.C6514d;
import l70.AbstractC37394d;
import m70.C37695g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.videoplayer.danmu.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24974a extends C37695g {

    /* renamed from: c */
    public Paint f95240c;

    /* renamed from: d */
    public Context f95241d;

    /* renamed from: e */
    public a f95242e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.danmu.a$a */
    public interface a {
        /* renamed from: a */
        boolean mo80648a(AbstractC37394d danmaku);
    }

    @Override // m70.C37695g, master.flame.danmaku.danmaku.model.android.C37716c, master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: e */
    public void mo102398e(AbstractC37394d danmaku, TextPaint paint, boolean fromWorkerThread) {
        a aVar = this.f95242e;
        if (aVar != null ? aVar.mo80648a(danmaku) : false) {
            danmaku.f138009n = (int) C6514d.m23592a(this.f95241d, 12.0f);
        }
        super.mo102398e(danmaku, paint, fromWorkerThread);
    }

    @Override // master.flame.danmaku.danmaku.model.android.C37716c
    /* renamed from: i */
    public void mo102400i(AbstractC37394d danmaku, Canvas canvas, float left, float top2) {
        a aVar = this.f95242e;
        if (aVar != null ? aVar.mo80648a(danmaku) : false) {
            RectF rectF = new RectF(left, (danmaku.f138009n / 2.0f) + top2, danmaku.f138011p + left, (top2 + danmaku.f138012q) - (danmaku.f138009n / 2.0f));
            float fM23592a = (int) C6514d.m23592a(this.f95241d, 18.0f);
            canvas.drawRoundRect(rectF, fM23592a, fM23592a, this.f95240c);
            canvas.save();
        }
    }

    /* renamed from: m */
    public void m102402m(a listenr) {
        this.f95242e = listenr;
    }

    public C24974a(Context context) {
        Paint paint = new Paint();
        this.f95240c = paint;
        this.f95241d = context;
        paint.setStyle(Paint.Style.FILL);
        this.f95240c.setColor(-16777216);
        this.f95240c.setAlpha(77);
        this.f95240c.setAntiAlias(true);
    }

    @Override // m70.C37695g, master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: g */
    public void mo102399g(AbstractC37394d danmaku) {
        super.mo102399g(danmaku);
    }

    @Override // m70.C37695g, master.flame.danmaku.danmaku.model.android.C37716c
    /* renamed from: j */
    public void mo102401j(AbstractC37394d danmaku, String lineText, Canvas canvas, float left, float top2, Paint paint) {
    }
}
