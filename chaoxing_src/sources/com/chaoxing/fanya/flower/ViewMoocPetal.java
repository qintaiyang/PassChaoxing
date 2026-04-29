package com.chaoxing.fanya.flower;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewMoocPetal extends AppCompatImageView {

    /* renamed from: a */
    public int f23581a;

    /* renamed from: b */
    public int f23582b;

    /* renamed from: c */
    public Handler f23583c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.flower.ViewMoocPetal$a */
    public class RunnableC7429a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$imageSize;
        final /* synthetic */ float[] val$ratios;
        final /* synthetic */ int[] val$stages;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.flower.ViewMoocPetal$a$a */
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
                    ViewMoocPetal.this.setImageBitmap(this.val$bmp);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC7429a(final int val$imageSize, final float[] val$ratios, final int[] val$stages) {
            this.val$imageSize = val$imageSize;
            this.val$ratios = val$ratios;
            this.val$stages = val$stages;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapM27566g = ViewMoocPetal.this.m27566g(this.val$imageSize, this.val$ratios, this.val$stages);
            if (bitmapM27566g != null) {
                ViewMoocPetal.this.f23583c.post(new a(bitmapM27566g));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public ViewMoocPetal(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public static boolean m27564c(Bitmap candidate, BitmapFactory.Options targetOptions) {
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
    public final int m27567h(int stage) {
        return (stage >= 6 || stage <= 0) ? stage == 6 ? C8207R.drawable.dialog_mooc_flower_first : stage == 7 ? C8207R.drawable.dialog_mooc_flower_second : stage == 8 ? C8207R.drawable.dialog_mooc_flower_third : stage == 9 ? C8207R.drawable.dialog_mooc_flower_forth : C8207R.drawable.mooc_flower_null : C8207R.drawable.dialog_mooc_flower_first;
    }

    public ViewMoocPetal(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: f */
    public static Bitmap m27565f(Context context, int id2, Bitmap cache) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inMutable = true;
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), id2, options);
        if (m27564c(cache, options)) {
            options.inBitmap = cache;
        }
        options.inJustDecodeBounds = false;
        return NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), id2, options);
    }

    /* renamed from: g */
    public final Bitmap m27566g(int imageSize, float[] ratios, int[] stages) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(imageSize, imageSize, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.mooc_flower_null);
        Bitmap bitmapM27565f = m27565f(getContext(), m27567h(stages[0]), null);
        m27568i(bitmapM27565f, ratios[0], canvas, imageSize, bitmapDecodeResource);
        float f11 = imageSize / 2;
        canvas.rotate(360 / this.f23582b, f11, f11);
        Bitmap bitmapM27565f2 = m27565f(getContext(), m27567h(stages[1]), bitmapM27565f);
        m27568i(bitmapM27565f2, ratios[1], canvas, imageSize, bitmapDecodeResource);
        canvas.rotate(360 / this.f23582b, f11, f11);
        Bitmap bitmapM27565f3 = m27565f(getContext(), m27567h(stages[2]), bitmapM27565f2);
        m27568i(bitmapM27565f3, ratios[2], canvas, imageSize, bitmapDecodeResource);
        bitmapM27565f3.recycle();
        return bitmapCreateBitmap;
    }

    /* renamed from: i */
    public final void m27568i(Bitmap bmp, float ratio, Canvas canvas, int size, Bitmap bmpNone) {
        if (ratio <= 0.0f) {
            Matrix matrix = new Matrix();
            matrix.postScale(0.5f, 0.5f);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bmpNone, 0, 0, bmpNone.getWidth(), bmpNone.getHeight(), matrix, true);
            canvas.drawBitmap(bitmapCreateBitmap, (size - bitmapCreateBitmap.getWidth()) / 2.0f, ((size / 2.0f) - bitmapCreateBitmap.getHeight()) - 0.5f, (Paint) null);
            bitmapCreateBitmap.recycle();
            return;
        }
        if (ratio >= 1.0f) {
            canvas.drawBitmap(bmp, (size - bmp.getWidth()) / 2.0f, ((size / 2.0f) - bmp.getHeight()) - 0.5f, (Paint) null);
            return;
        }
        Matrix matrix2 = new Matrix();
        matrix2.postScale(ratio, ratio);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bmp, 0, 0, bmp.getWidth(), bmp.getHeight(), matrix2, true);
        canvas.drawBitmap(bitmapCreateBitmap2, (size - bitmapCreateBitmap2.getWidth()) / 2.0f, ((size / 2.0f) - bitmapCreateBitmap2.getHeight()) - 0.5f, (Paint) null);
        bitmapCreateBitmap2.recycle();
    }

    /* renamed from: j */
    public void m27569j(final int imageSize, final float[] ratios, final int[] stages) {
        new Thread(new RunnableC7429a(imageSize, ratios, stages)).start();
    }

    /* renamed from: k */
    public void m27570k(float[] ratios, int[] stages) {
        m27569j(this.f23581a, ratios, stages);
    }

    /* renamed from: m */
    public void m27572m(final int imageSizePx, float[] ratios, int[] stages) {
        this.f23581a = imageSizePx;
        m27569j(imageSizePx, ratios, stages);
    }

    public ViewMoocPetal(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f23582b = 3;
        this.f23583c = new Handler();
        this.f23581a = (int) C6514d.m23592a(getContext(), 30.0f);
        if (attrs != null) {
            this.f23581a = context.obtainStyledAttributes(attrs, C25727R.styleable.userPetal).getDimensionPixelSize(C25727R.styleable.userPetal_canvasSize, this.f23581a);
        }
    }

    /* renamed from: l */
    public void m27571l(final int imageSizeDp, float[] ratios, int[] stages) {
        int iM23592a = (int) C6514d.m23592a(getContext(), imageSizeDp);
        this.f23581a = iM23592a;
        m27569j(iM23592a, ratios, stages);
    }
}
