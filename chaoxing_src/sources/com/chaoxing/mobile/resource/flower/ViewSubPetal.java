package com.chaoxing.mobile.resource.flower;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Handler;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewSubPetal extends AppCompatImageView {

    /* renamed from: c */
    public static int f77563c = 4;

    /* renamed from: a */
    public int f77564a;

    /* renamed from: b */
    public Handler f77565b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.flower.ViewSubPetal$a */
    public class RunnableC21116a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$imageSize;
        final /* synthetic */ float[] val$ratios;
        final /* synthetic */ int[] val$stages;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.flower.ViewSubPetal$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$bmp;

            public a(final Bitmap val$bmp) {
                this.val$bmp = val$bmp;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Bitmap bitmap = this.val$bmp;
                if (bitmap != null && !bitmap.isRecycled()) {
                    ViewSubPetal.this.setImageBitmap(this.val$bmp);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21116a(final int val$imageSize, final float[] val$ratios, final int[] val$stages) {
            this.val$imageSize = val$imageSize;
            this.val$ratios = val$ratios;
            this.val$stages = val$stages;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapM83402g = ViewSubPetal.this.m83402g(this.val$imageSize, this.val$ratios, this.val$stages);
            if (bitmapM83402g != null) {
                ViewSubPetal.this.f77565b.post(new a(bitmapM83402g));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public ViewSubPetal(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    private static boolean m83400c(Bitmap candidate, BitmapFactory.Options targetOptions) {
        int i11;
        if (candidate != null && !candidate.isRecycled() && candidate.isMutable() && (i11 = targetOptions.inSampleSize) == 1) {
            int i12 = targetOptions.outWidth;
            if (i11 != 0) {
                i12 /= i11;
            }
            int i13 = targetOptions.outHeight;
            if (i11 != 0) {
                i13 /= i11;
            }
            if (candidate.getWidth() == i12 && candidate.getHeight() == i13) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private int m83403h(int stage) {
        return (stage > 6 || stage <= 0) ? stage == 7 ? C8207R.drawable.flower_sub_second : stage == 8 ? C8207R.drawable.flower_sub_third : stage == 9 ? C8207R.drawable.flower_sub_forth : C8207R.drawable.flower_sub_hollow : C8207R.drawable.flower_sub_first;
    }

    public ViewSubPetal(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: f */
    public static Bitmap m83401f(Context context, int id2, Bitmap cache) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inMutable = true;
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), id2, options);
        if (m83400c(cache, options)) {
            options.inBitmap = cache;
        }
        options.inJustDecodeBounds = false;
        return NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), id2, options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public Bitmap m83402g(int imageSize, float[] ratios, int[] stages) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(imageSize, imageSize, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.sub_flower_null);
        Bitmap bitmapM83401f = m83401f(getContext(), m83403h(stages[0]), null);
        m83404i(bitmapM83401f, ratios[0], canvas, imageSize, bitmapDecodeResource);
        float f11 = imageSize / 2;
        canvas.rotate(360 / f77563c, f11, f11);
        Bitmap bitmapM83401f2 = m83401f(getContext(), m83403h(stages[1]), bitmapM83401f);
        m83404i(bitmapM83401f2, ratios[1], canvas, imageSize, bitmapDecodeResource);
        canvas.rotate(360 / f77563c, f11, f11);
        Bitmap bitmapM83401f3 = m83401f(getContext(), m83403h(stages[2]), bitmapM83401f2);
        m83404i(bitmapM83401f3, ratios[2], canvas, imageSize, bitmapDecodeResource);
        canvas.rotate(360 / f77563c, f11, f11);
        Bitmap bitmapM83401f4 = m83401f(getContext(), m83403h(stages[3]), bitmapM83401f3);
        m83404i(bitmapM83401f4, ratios[3], canvas, imageSize, bitmapDecodeResource);
        bitmapM83401f4.recycle();
        return bitmapCreateBitmap;
    }

    /* renamed from: i */
    private void m83404i(Bitmap bmp, float ratio, Canvas canvas, int size, Bitmap bmpNone) {
        if (ratio <= 0.0f) {
            float f11 = size / 2.0f;
            canvas.drawBitmap(bmpNone, (f11 - bmpNone.getWidth()) - 0.5f, (f11 - bmpNone.getHeight()) - 0.5f, (Paint) null);
        } else {
            if (ratio >= 1.0f) {
                float f12 = size / 2.0f;
                canvas.drawBitmap(bmp, (f12 - bmp.getWidth()) - 0.5f, (f12 - bmp.getHeight()) - 0.5f, (Paint) null);
                return;
            }
            Matrix matrix = new Matrix();
            matrix.postScale(ratio, ratio);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bmp, 0, 0, bmp.getWidth(), bmp.getHeight(), matrix, true);
            float f13 = size / 2.0f;
            canvas.drawBitmap(bitmapCreateBitmap, (f13 - bitmapCreateBitmap.getWidth()) - 0.5f, (f13 - bitmapCreateBitmap.getHeight()) - 0.5f, (Paint) null);
            bitmapCreateBitmap.recycle();
        }
    }

    /* renamed from: j */
    public void m83405j(final int imageSize, final float[] ratios, final int[] stages) {
        new Thread(new RunnableC21116a(imageSize, ratios, stages)).start();
    }

    /* renamed from: k */
    public void m83406k(float[] ratios, int[] stages) {
        m83405j(this.f77564a, ratios, stages);
    }

    /* renamed from: m */
    public void m83408m(final int imageSizePx, float[] ratios, int[] stages) {
        this.f77564a = imageSizePx;
        m83405j(imageSizePx, ratios, stages);
    }

    public ViewSubPetal(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f77565b = new Handler();
        this.f77564a = (int) C6514d.m23592a(getContext(), 28.0f);
        if (attrs != null) {
            this.f77564a = context.obtainStyledAttributes(attrs, C25727R.styleable.userPetal).getDimensionPixelSize(C25727R.styleable.userPetal_canvasSize, this.f77564a);
        }
    }

    /* renamed from: l */
    public void m83407l(final int imageSizeDp, float[] ratios, int[] stages) {
        int iM23592a = (int) C6514d.m23592a(getContext(), imageSizeDp);
        this.f77564a = iM23592a;
        m83405j(iM23592a, ratios, stages);
    }
}
