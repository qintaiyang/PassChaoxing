package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LocationMapView extends View {

    /* renamed from: a */
    public Bitmap f34204a;

    public LocationMapView(Context context) {
        super(context);
        m38810a();
    }

    public Bitmap getIconBitmap() {
        return this.f34204a;
    }

    public LocationMapView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m38810a();
    }

    /* renamed from: a */
    public final void m38810a() {
        this.f34204a = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.icon_sel_location);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.f34204a, (getWidth() - this.f34204a.getWidth()) / 2, (getHeight() / 2) - this.f34204a.getHeight(), (Paint) null);
    }

    public LocationMapView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m38810a();
    }
}
