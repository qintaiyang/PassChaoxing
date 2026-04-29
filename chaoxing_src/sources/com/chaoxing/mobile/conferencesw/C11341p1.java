package com.chaoxing.mobile.conferencesw;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.opengl.GLSurfaceView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.IntBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11341p1 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.p1$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ CountDownLatch val$countDownLatch;
        final /* synthetic */ int val$height;
        final /* synthetic */ IntBuffer val$ib;
        final /* synthetic */ int val$width;

        public a(final int val$width, final int val$height, final IntBuffer val$ib, final CountDownLatch val$countDownLatch) {
            this.val$width = val$width;
            this.val$height = val$height;
            this.val$ib = val$ib;
            this.val$countDownLatch = val$countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            EGL egl = EGLContext.getEGL();
            if (egl != null) {
                EGL10 egl10 = (EGL10) egl;
                egl10.eglWaitGL();
                GL gl2 = egl10.eglGetCurrentContext().getGL();
                if (gl2 != null) {
                    GL10 gl10 = (GL10) gl2;
                    gl10.glFinish();
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    gl10.glReadPixels(0, 0, this.val$width, this.val$height, 6408, 5121, this.val$ib);
                    this.val$countDownLatch.countDown();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ClassCastException classCastException = new ClassCastException("null cannot be cast to non-null type javax.microedition.khronos.opengles.GL10");
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw classCastException;
            }
            ClassCastException classCastException2 = new ClassCastException("null cannot be cast to non-null type javax.microedition.khronos.egl.EGL10");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw classCastException2;
        }
    }

    /* renamed from: a */
    public static void m43530a(GLSurfaceView surfaceView, Canvas canvas) throws InterruptedException {
        if (surfaceView.getWindowToken() != null) {
            surfaceView.getLocationOnScreen(new int[2]);
            int width = surfaceView.getWidth();
            int height = surfaceView.getHeight();
            int[] iArr = new int[width * height];
            IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
            intBufferWrap.position(0);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            surfaceView.queueEvent(new a(width, height, intBufferWrap, countDownLatch));
            try {
                countDownLatch.await();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            int[] iArr2 = new int[width * height];
            int i11 = 0;
            int i12 = 0;
            while (i11 < height) {
                for (int i13 = 0; i13 < width; i13++) {
                    int i14 = iArr[(i11 * width) + i13];
                    iArr2[(((height - i12) - 1) * width) + i13] = (i14 & (-16711936)) | ((i14 << 16) & 16711680) | ((i14 >> 16) & 255);
                }
                i11++;
                i12++;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, width, height, Bitmap.Config.ARGB_8888);
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
            bitmapCreateBitmap.recycle();
        }
    }

    /* renamed from: b */
    public static Bitmap m43531b(GLSurfaceView surfaceView) throws InterruptedException {
        if (surfaceView.getWindowToken() != null) {
            surfaceView.getLocationOnScreen(new int[2]);
            int width = surfaceView.getWidth();
            int height = surfaceView.getHeight();
            int[] iArr = new int[width * height];
            IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
            intBufferWrap.position(0);
            EGL egl = EGLContext.getEGL();
            if (egl != null) {
                EGL10 egl10 = (EGL10) egl;
                egl10.eglWaitGL();
                GL gl2 = egl10.eglGetCurrentContext().getGL();
                if (gl2 != null) {
                    GL10 gl10 = (GL10) gl2;
                    gl10.glFinish();
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    gl10.glReadPixels(0, 0, width, height, 6408, 5121, intBufferWrap);
                    int[] iArr2 = new int[width * height];
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < height) {
                        for (int i13 = 0; i13 < width; i13++) {
                            int i14 = iArr[(i11 * width) + i13];
                            iArr2[(((height - i12) - 1) * width) + i13] = (i14 & (-16711936)) | ((i14 << 16) & 16711680) | ((i14 >> 16) & 255);
                        }
                        i11++;
                        i12++;
                    }
                    return Bitmap.createBitmap(iArr2, width, height, Bitmap.Config.ARGB_8888);
                }
                throw new ClassCastException("null cannot be cast to non-null type javax.microedition.khronos.opengles.GL10");
            }
            throw new ClassCastException("null cannot be cast to non-null type javax.microedition.khronos.egl.EGL10");
        }
        return null;
    }
}
