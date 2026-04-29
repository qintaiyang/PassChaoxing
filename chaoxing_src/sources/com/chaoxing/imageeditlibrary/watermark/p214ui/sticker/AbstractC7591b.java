package com.chaoxing.imageeditlibrary.watermark.p214ui.sticker;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import com.chaoxing.imageeditlibrary.C7489R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1046wc.AbstractC41184a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.sticker.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC7591b {

    /* renamed from: l */
    public static Bitmap f24468l;

    /* renamed from: m */
    public static Bitmap f24469m;

    /* renamed from: a */
    public Context f24470a;

    /* renamed from: b */
    public StickerConfig f24471b;

    /* renamed from: d */
    public float f24473d;

    /* renamed from: e */
    public float f24474e;

    /* renamed from: h */
    public RectF f24477h;

    /* renamed from: i */
    public RectF f24478i;

    /* renamed from: j */
    public RectF f24479j;

    /* renamed from: k */
    public RectF f24480k;

    /* renamed from: c */
    public RectF f24472c = new RectF();

    /* renamed from: f */
    public RectF f24475f = new RectF();

    /* renamed from: g */
    public boolean f24476g = true;

    /* renamed from: a */
    public abstract int mo28550a();

    /* renamed from: b */
    public abstract int mo28551b();

    /* renamed from: c */
    public abstract AbstractC7591b mo28552c(float f11, float f12);

    /* renamed from: d */
    public abstract void mo28553d(Canvas canvas, AbstractC41184a abstractC41184a, boolean z11);

    /* renamed from: e */
    public abstract float mo28554e();

    /* renamed from: f */
    public abstract int mo28555f();

    /* renamed from: g */
    public abstract void mo28556g();

    /* renamed from: h */
    public abstract void mo28557h(float f11, float f12);

    /* renamed from: i */
    public abstract void mo28558i(float f11, float f12);

    /* renamed from: j */
    public abstract void mo28559j(float f11, float f12, C7593d c7593d);

    /* renamed from: k */
    public abstract void mo28560k(float f11, float f12);

    /* renamed from: l */
    public abstract int mo28561l();

    public AbstractC7591b(Context context, StickerConfig stickerConfig) {
        Context applicationContext = context.getApplicationContext();
        this.f24470a = applicationContext;
        this.f24471b = stickerConfig;
        if (f24468l == null) {
            f24468l = NBSBitmapFactoryInstrumentation.decodeResource(applicationContext.getResources(), C7489R.drawable.image_edit_icon_watermark_replace);
        }
        this.f24477h = new RectF(0.0f, 0.0f, f24468l.getWidth(), f24468l.getHeight());
        this.f24478i = new RectF(this.f24477h);
        if (f24469m == null) {
            f24469m = NBSBitmapFactoryInstrumentation.decodeResource(this.f24470a.getResources(), C7489R.drawable.image_edit_icon_watermark_scale);
        }
        this.f24479j = new RectF(0.0f, 0.0f, f24468l.getWidth(), f24468l.getHeight());
        this.f24480k = new RectF(this.f24479j);
    }
}
