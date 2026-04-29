package com.networkbench.agent.impl.floatbtnmanager;

import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.AbstractRunnableC29711v;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29694e;
import com.networkbench.agent.impl.util.C29715z;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29367o {

    /* renamed from: a */
    private static InterfaceC29242e f110956a = C29243f.m117462a();

    /* renamed from: a */
    public static Bitmap m118202a(View[] viewArr) {
        C29366n c29366n;
        View decorView;
        List<C29366n> listM118172a = C29358f.m118172a();
        Bitmap bitmapCreateBitmap = null;
        if (listM118172a.size() == 0) {
            return null;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= listM118172a.size()) {
                c29366n = null;
                break;
            }
            c29366n = listM118172a.get(i11);
            if (!m118209a(c29366n.m118197a().getClass().getName())) {
                i11++;
            } else if (i11 != 0) {
                C29366n c29366n2 = listM118172a.get(0);
                listM118172a.set(0, c29366n);
                listM118172a.set(i11, c29366n2);
            }
        }
        if (c29366n == null) {
            return null;
        }
        try {
            decorView = ((Window) m118203a(c29366n.m118197a())).getDecorView();
        } catch (IllegalArgumentException unused) {
        } catch (Throwable th2) {
            th2.printStackTrace();
            f110956a.mo117455a("create bitmap error:", th2);
        }
        if (decorView.getWidth() > 0 && decorView.getHeight() > 0) {
            bitmapCreateBitmap = ((long) ((decorView.getWidth() * decorView.getHeight()) * 4)) < m118201a() ? Bitmap.createBitmap(decorView.getWidth(), decorView.getHeight(), Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(decorView.getWidth(), decorView.getHeight(), Bitmap.Config.RGB_565);
            m118208a(listM118172a, bitmapCreateBitmap, viewArr);
            return bitmapCreateBitmap;
        }
        return null;
    }

    private C29367o() {
    }

    /* renamed from: a */
    private static boolean m118209a(String str) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 24) {
            return str.equals("android.widget.PopupWindow$PopupDecorView") || str.equals("com.android.internal.policy.DecorView");
        }
        if (i11 == 23) {
            return str.equals("com.android.internal.policy.PhoneWindow$DecorView") || str.equals("android.widget.PopupWindow$PopupDecorView");
        }
        if (i11 < 23) {
            return str.equals("com.android.internal.policy.impl.PhoneWindow$DecorView") || str.equals("android.widget.PopupWindow$PopupViewContainer");
        }
        return false;
    }

    /* renamed from: a */
    public static Object m118203a(View view) throws Exception {
        if (Build.VERSION.SDK_INT >= 24 && view.getClass().getName().equals("com.android.internal.policy.DecorView")) {
            return C29715z.m120090a(view, "mWindow");
        }
        return C29715z.m120090a(view, "this$0");
    }

    /* renamed from: a */
    public static long m118201a() {
        try {
            ActivityManager activityManager = (ActivityManager) C29682ag.m119645e().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo.availMem;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    private static void m118208a(List<C29366n> list, Bitmap bitmap, View[] viewArr) throws InterruptedException {
        Iterator<C29366n> it = list.iterator();
        while (it.hasNext()) {
            m118207a(it.next(), bitmap, viewArr);
        }
    }

    /* renamed from: a */
    private static void m118207a(C29366n c29366n, Bitmap bitmap, View[] viewArr) throws InterruptedException {
        if ((c29366n.m118200d().flags & 2) == 2) {
            new Canvas(bitmap).drawARGB((int) (c29366n.m118200d().dimAmount * 255.0f), 0, 0, 0);
        }
        Canvas canvas = new Canvas(bitmap);
        canvas.translate(c29366n.m118199c(), c29366n.m118198b());
        int[] iArr = viewArr != null ? new int[viewArr.length] : null;
        if (viewArr != null) {
            for (int i11 = 0; i11 < viewArr.length; i11++) {
                View view = viewArr[i11];
                if (view != null) {
                    iArr[i11] = view.getVisibility();
                    viewArr[i11].setVisibility(4);
                }
            }
        }
        c29366n.m118197a().draw(canvas);
        m118204a(c29366n.m118197a(), canvas);
        if (viewArr != null) {
            for (int i12 = 0; i12 < viewArr.length; i12++) {
                View view2 = viewArr[i12];
                if (view2 != null) {
                    view2.setVisibility(iArr[i12]);
                }
            }
        }
    }

    /* renamed from: a */
    private static ArrayList<View> m118204a(View view, Canvas canvas) throws InterruptedException {
        if (!(view instanceof ViewGroup)) {
            ArrayList<View> arrayList = new ArrayList<>();
            arrayList.add(view);
            return arrayList;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(view);
            arrayList3.addAll(m118204a(childAt, canvas));
            if (childAt instanceof TextureView) {
                m118206a((TextureView) childAt, canvas);
            }
            if (childAt instanceof GLSurfaceView) {
                m118205a((GLSurfaceView) childAt, canvas);
            }
            arrayList2.addAll(arrayList3);
        }
        return arrayList2;
    }

    /* renamed from: a */
    private static void m118205a(GLSurfaceView gLSurfaceView, Canvas canvas) throws InterruptedException {
        C29694e.m119764c("Drawing GLSurfaceView");
        if (gLSurfaceView.getWindowToken() != null) {
            gLSurfaceView.getLocationOnScreen(new int[2]);
            final int width = gLSurfaceView.getWidth();
            final int height = gLSurfaceView.getHeight();
            int[] iArr = new int[width * height];
            final IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
            intBufferWrap.position(0);
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            gLSurfaceView.queueEvent(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.floatbtnmanager.o.1
                @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
                public void tryCatchRun() {
                    try {
                        EGL10 egl10 = (EGL10) EGLContext.getEGL();
                        egl10.eglWaitGL();
                        GL10 gl10 = (GL10) egl10.eglGetCurrentContext().getGL();
                        gl10.glFinish();
                        try {
                            Thread.sleep(200L);
                        } catch (InterruptedException unused) {
                        }
                        gl10.glReadPixels(0, 0, width, height, 6408, 5121, intBufferWrap);
                        countDownLatch.countDown();
                    } catch (Throwable th2) {
                        C29245h.m117490q(" drawGLSurfaceView run  has an error : " + th2.getMessage());
                    }
                }
            });
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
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
            canvas.drawBitmap(bitmapCreateBitmap, r0[0], r0[1], paint);
            bitmapCreateBitmap.recycle();
        }
    }

    /* renamed from: a */
    private static void m118206a(TextureView textureView, Canvas canvas) {
        C29694e.m119764c("Drawing TextureView");
        textureView.getLocationOnScreen(new int[2]);
        Bitmap bitmap = textureView.getBitmap();
        if (bitmap != null) {
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
            canvas.drawBitmap(bitmap, r0[0], r0[1], paint);
            bitmap.recycle();
        }
    }
}
