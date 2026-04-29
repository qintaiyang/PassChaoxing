package com.chaoxing.mobile.resource.flower;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.os.Handler;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.common.C10881c;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewUserPetal extends AppCompatImageView {

    /* renamed from: f */
    public static Executor f77566f = C10881c.m41482b(5, 10, 45);

    /* renamed from: a */
    public int f77567a;

    /* renamed from: b */
    public float f77568b;

    /* renamed from: c */
    public Handler f77569c;

    /* renamed from: d */
    public float f77570d;

    /* renamed from: e */
    public PaintFlagsDrawFilter f77571e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.flower.ViewUserPetal$a */
    public class RunnableC21117a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$imageSize;
        final /* synthetic */ float[] val$ratios;
        final /* synthetic */ int[] val$stages;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.flower.ViewUserPetal$a$a */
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
                    ViewUserPetal.this.setImageBitmap(this.val$bmp);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21117a(final int val$imageSize, final float[] val$ratios, final int[] val$stages) {
            this.val$imageSize = val$imageSize;
            this.val$ratios = val$ratios;
            this.val$stages = val$stages;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Bitmap bitmapM83413g = ViewUserPetal.this.m83413g(this.val$imageSize, this.val$ratios, this.val$stages);
                if (bitmapM83413g != null) {
                    ViewUserPetal.this.f77569c.post(new a(bitmapM83413g));
                }
            } catch (OutOfMemoryError unused) {
                System.gc();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public ViewUserPetal(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    private static boolean m83411c(Bitmap candidate, BitmapFactory.Options targetOptions) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public Bitmap m83413g(int imageSize, float[] ratios, int[] stages) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(imageSize, imageSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(0);
            canvas.setDrawFilter(this.f77571e);
            Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C25727R.drawable.user_flower_null);
            Bitmap bitmapM83412f = m83412f(getContext(), m83414h(stages[0]), null);
            m83415i(bitmapM83412f, ratios[0], canvas, imageSize, bitmapDecodeResource);
            canvas.rotate(72.0f, imageSize / 2, imageSize / 2);
            Bitmap bitmapM83412f2 = m83412f(getContext(), m83414h(stages[1]), bitmapM83412f);
            m83415i(bitmapM83412f2, ratios[1], canvas, imageSize, bitmapDecodeResource);
            canvas.rotate(72.0f, imageSize / 2, imageSize / 2);
            Bitmap bitmapM83412f3 = m83412f(getContext(), m83414h(stages[2]), bitmapM83412f2);
            m83415i(bitmapM83412f3, ratios[2], canvas, imageSize, bitmapDecodeResource);
            canvas.rotate(72.0f, imageSize / 2, imageSize / 2);
            Bitmap bitmapM83412f4 = m83412f(getContext(), m83414h(stages[3]), bitmapM83412f3);
            m83415i(bitmapM83412f4, ratios[3], canvas, imageSize, bitmapDecodeResource);
            canvas.rotate(72.0f, imageSize / 2, imageSize / 2);
            Bitmap bitmapM83412f5 = m83412f(getContext(), m83414h(stages[4]), bitmapM83412f4);
            m83415i(bitmapM83412f5, ratios[4], canvas, imageSize, bitmapDecodeResource);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            paint.setColor(Color.parseColor("#B11B1B"));
            float f11 = imageSize / 2.0f;
            canvas.drawCircle(f11, f11, 3.0f, paint);
            bitmapM83412f5.recycle();
            bitmapDecodeResource.recycle();
            return bitmapCreateBitmap;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: h */
    private int m83414h(int stage) {
        return (stage > 6 || stage <= 0) ? stage == 7 ? C25727R.drawable.user_flower_second : stage == 8 ? C25727R.drawable.user_flower_third : stage == 9 ? C25727R.drawable.user_flower_forth : C25727R.drawable.user_flower_null : C25727R.drawable.user_flower_first;
    }

    /* renamed from: i */
    private void m83415i(Bitmap bmp, float ratio, Canvas canvas, int size, Bitmap bmpNone) {
        if (ratio <= 0.0f) {
            Matrix matrix = new Matrix();
            float f11 = this.f77570d;
            matrix.postScale(f11, f11);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bmpNone, 0, 0, bmpNone.getWidth(), bmpNone.getHeight(), matrix, true);
            float f12 = size / 2.0f;
            canvas.drawBitmap(bitmapCreateBitmap, (f12 - bitmapCreateBitmap.getWidth()) - this.f77568b, (f12 - bitmapCreateBitmap.getHeight()) - this.f77568b, (Paint) null);
            bitmapCreateBitmap.recycle();
            return;
        }
        if (ratio >= 1.0f) {
            float f13 = size / 2.0f;
            canvas.drawBitmap(bmp, (f13 - bmp.getWidth()) - this.f77568b, (f13 - bmp.getHeight()) - this.f77568b, (Paint) null);
            return;
        }
        Matrix matrix2 = new Matrix();
        matrix2.postScale(ratio, ratio);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bmp, 0, 0, bmp.getWidth(), bmp.getHeight(), matrix2, true);
        float f14 = size / 2.0f;
        canvas.drawBitmap(bitmapCreateBitmap2, (f14 - bitmapCreateBitmap2.getWidth()) - this.f77568b, (f14 - bitmapCreateBitmap2.getHeight()) - this.f77568b, (Paint) null);
        bitmapCreateBitmap2.recycle();
    }

    public ViewUserPetal(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: f */
    public static Bitmap m83412f(Context context, int id2, Bitmap cache) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inMutable = true;
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), id2, options);
        if (m83411c(cache, options)) {
            options.inBitmap = cache;
        }
        options.inJustDecodeBounds = false;
        return NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), id2, options);
    }

    /* renamed from: j */
    public void m83416j(final int imageSize, final float[] ratios, final int[] stages) {
        f77566f.execute(new RunnableC21117a(imageSize, ratios, stages));
    }

    /* renamed from: k */
    public void m83417k(float[] ratios, int[] stages) {
        m83416j(this.f77567a, ratios, stages);
    }

    /* renamed from: m */
    public void m83419m(final int imageSizePx, float[] ratios, int[] stages) {
        this.f77567a = imageSizePx;
        m83416j(imageSizePx, ratios, stages);
    }

    public ViewUserPetal(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f77568b = 0.8f;
        this.f77569c = new Handler();
        this.f77570d = 0.26f;
        this.f77567a = (int) C6514d.m23592a(getContext(), 24.0f);
        if (attrs != null) {
            this.f77567a = context.obtainStyledAttributes(attrs, C25727R.styleable.userPetal).getDimensionPixelSize(C25727R.styleable.userPetal_canvasSize, this.f77567a);
        }
        this.f77571e = new PaintFlagsDrawFilter(0, 3);
    }

    /* renamed from: l */
    public void m83418l(final int imageSizeDp, float[] ratios, int[] stages) {
        int iM23592a = (int) C6514d.m23592a(getContext(), imageSizeDp);
        this.f77567a = iM23592a;
        m83416j(iM23592a, ratios, stages);
    }
}
