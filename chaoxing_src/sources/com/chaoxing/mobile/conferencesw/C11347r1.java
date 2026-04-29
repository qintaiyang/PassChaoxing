package com.chaoxing.mobile.conferencesw;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.opengl.GLSurfaceView;
import com.chaoxing.mobile.conferencesw.C11347r1;
import java.nio.IntBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class C11347r1 {

    /* renamed from: a */
    @NotNull
    public static final a f38489a = new a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.r1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: b */
        public final void m43535b(@NotNull GLSurfaceView surfaceView, @NotNull Canvas canvas) throws InterruptedException {
            C35645f0.m144276p(surfaceView, "surfaceView");
            C35645f0.m144276p(canvas, "canvas");
            if (surfaceView.getWindowToken() != null) {
                surfaceView.getLocationOnScreen(new int[2]);
                final int width = surfaceView.getWidth();
                final int height = surfaceView.getHeight();
                int[] iArr = new int[width * height];
                final IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
                intBufferWrap.position(0);
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final int i11 = 0;
                final int i12 = 0;
                surfaceView.queueEvent(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.q1
                    @Override // java.lang.Runnable
                    public final void run() throws InterruptedException {
                        C11347r1.a.m43534c(i11, width, i12, height, intBufferWrap, countDownLatch);
                    }
                });
                try {
                    countDownLatch.await();
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
                int[] iArr2 = new int[width * height];
                int i13 = 0;
                int i14 = 0;
                while (i13 < height) {
                    for (int i15 = 0; i15 < width; i15++) {
                        int i16 = iArr[(i13 * width) + i15];
                        iArr2[(((height - i14) - 1) * width) + i15] = (i16 & (-16711936)) | ((i16 << 16) & 16711680) | ((i16 >> 16) & 255);
                    }
                    i13++;
                    i14++;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, width, height, Bitmap.Config.ARGB_8888);
                C35645f0.m144275o(bitmapCreateBitmap, "createBitmap(...)");
                Paint paint = new Paint();
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
                canvas.drawBitmap(bitmapCreateBitmap, r1[0], r1[1], paint);
                bitmapCreateBitmap.recycle();
            }
        }

        /* renamed from: c */
        public static final void m43534c(int i11, int i12, int i13, int i14, IntBuffer intBuffer, CountDownLatch countDownLatch) throws InterruptedException {
            EGL egl = EGLContext.getEGL();
            C35645f0.m144274n(egl, "null cannot be cast to non-null type javax.microedition.khronos.egl.EGL10");
            EGL10 egl10 = (EGL10) egl;
            egl10.eglWaitGL();
            GL gl2 = egl10.eglGetCurrentContext().getGL();
            C35645f0.m144274n(gl2, "null cannot be cast to non-null type javax.microedition.khronos.opengles.GL10");
            GL10 gl10 = (GL10) gl2;
            gl10.glFinish();
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            gl10.glReadPixels(i11, 0, i12, i13 + i14, 6408, 5121, intBuffer);
            countDownLatch.countDown();
        }
    }
}
