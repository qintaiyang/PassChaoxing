package com.chaoxing.mobile.chat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@SuppressLint({"AppCompatCustomView"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceToFaceInputItemView extends TextView {

    /* renamed from: a */
    public Bitmap f34076a;

    public FaceToFaceInputItemView(Context context) {
        this(context, null);
    }

    public FaceToFaceInputItemView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m38697a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (!"".equals(getText())) {
            super.onDraw(canvas);
            return;
        }
        canvas.drawBitmap(this.f34076a, (getWidth() - this.f34076a.getWidth()) / 2, (getHeight() - this.f34076a.getHeight()) / 2, (Paint) null);
    }

    /* renamed from: a */
    public final void m38697a() {
        this.f34076a = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.icon_face_to_face_input);
    }
}
