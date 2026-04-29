package com.networkbench.agent.impl.session.screen;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.PixelCopy;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.floatbtnmanager.C29355c;
import com.networkbench.agent.impl.floatbtnmanager.C29357e;
import com.networkbench.agent.impl.floatbtnmanager.C29366n;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.AbstractRunnableC29711v;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.C29715z;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.agent.impl.util.p430b.C29688c;
import java.io.File;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSScreenRecordingUtil {
    private static final String TAG = "NBSAgent.NBSScreenRecordingUtil";
    private static float scaleValue = 1.0f;
    static Rect hideRect = new Rect();
    private static NBSPaint mPaint = new NBSPaint();
    static Handler handler = new Handler(Looper.getMainLooper());

    private static void drawRootToBitmapHigh(List<C29366n> list, NBSBitmapBean nBSBitmapBean, int i11, int i12) throws C29693d {
        if ((list.get(0).m118200d().flags & 2) == 2) {
            new Canvas(nBSBitmapBean.image_data).drawARGB((int) (list.get(0).m118200d().dimAmount * 255.0f), 0, 0, 0);
        }
        Logger.debug(TAG, "Build.VERSION.SDK_INT >= Build.VERSION_CODES.O");
        if (C29355c.m118140a().m118158d() == null || C29355c.m118140a().m118158d().get() == null) {
            throw new C29693d("current activity is not get");
        }
        Logger.debug(TAG, "begin captureViewOverO");
        captureViewOverO(list, C29355c.m118140a().m118158d().get().getWindow(), nBSBitmapBean, i11, i12);
    }

    @VisibleForTesting
    public static float getScale(int i11, int i12) {
        float f11 = i11 / i12;
        scaleValue = f11;
        return f11;
    }

    private static void attachContentView(String str, Context context, Canvas canvas, Rect rect) {
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(-16777216);
        textPaint.setTextSize(80.0f);
        StaticLayout staticLayout = new StaticLayout(vectorToString(getTextLinesVector(textPaint, str, rect.height(), rect.width())), textPaint, rect.width(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        canvas.save();
        textPaint.setTextAlign(Paint.Align.CENTER);
        canvas.translate(rect.left + (rect.width() / 2.0f), rect.top + ((rect.height() - (getFontHeight(textPaint) * r8.size())) / 2.0f));
        staticLayout.draw(canvas);
    }

    private static List<NBSMaskViewRect> calcIgnoredRects(View view, int i11, int i12) {
        ArrayList<NBSMaskViewRect> arrayList = new ArrayList();
        if (NBSScreenRecordControl.getInstance().isActivityInIgnore()) {
            if (i11 > 0 && i12 > 0) {
                arrayList.add(NBSScreenRecordControl.getInstance().getCurrentActivityMaskRect(i11, i12));
            }
            return arrayList;
        }
        if (NBSScreenRecordControl.getInstance().getIgnoreFragmentRect().size() > 0) {
            arrayList.addAll(NBSScreenRecordControl.getInstance().getIgnoreFragmentRect());
        }
        ArrayList<NBSMaskViewRect> ignoredRects = NBSScreenRecordControl.getInstance().getIgnoredRects();
        ignoredRects.addAll(NBSScreenRecordControl.getInstance().getIgnoreViewsRectFromRoot(view));
        if (arrayList.size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            for (NBSMaskViewRect nBSMaskViewRect : ignoredRects) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((NBSMaskViewRect) it.next()).isContainViewRect(nBSMaskViewRect.getRect())) {
                        arrayList2.add(nBSMaskViewRect);
                        break;
                    }
                }
            }
            ignoredRects.removeAll(arrayList2);
            arrayList.addAll(ignoredRects);
        } else {
            arrayList.addAll(ignoredRects);
        }
        ArrayList arrayList3 = new ArrayList();
        for (NBSMaskViewRect nBSMaskViewRect2 : arrayList) {
            if (nBSMaskViewRect2.isRectOutofScreen(i11, i12)) {
                arrayList3.add(nBSMaskViewRect2);
            }
        }
        arrayList.removeAll(arrayList3);
        return arrayList;
    }

    private static synchronized void captureViewOverO(List<C29366n> list, Window window, final NBSBitmapBean nBSBitmapBean, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Logger.debug(TAG, "captureViewOverO rootSize:" + list.size());
                View rootView = window.getDecorView().getRootView();
                int[] iArr = new int[2];
                rootView.getLocationInWindow(iArr);
                final List<NBSMaskViewRect> listCalcIgnoredRects = calcIgnoredRects(rootView, i11, i12);
                int i13 = iArr[0];
                PixelCopy.request(window, new Rect(i13, iArr[1], rootView.getWidth() + i13, iArr[1] + rootView.getHeight()), nBSBitmapBean.image_data, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.networkbench.agent.impl.session.screen.NBSScreenRecordingUtil.1
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public void onPixelCopyFinished(int i14) {
                        if (i14 == 0) {
                            try {
                                C29688c.m119730a().m119733a(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.session.screen.NBSScreenRecordingUtil.1.1
                                    @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
                                    public void tryCatchRun() {
                                        PixelCopyOnPixelCopyFinishedListenerC296261 pixelCopyOnPixelCopyFinishedListenerC296261 = PixelCopyOnPixelCopyFinishedListenerC296261.this;
                                        NBSScreenRecordingUtil.extracted(nBSBitmapBean, listCalcIgnoredRects);
                                    }
                                });
                            } catch (Throwable th2) {
                                Logger.error(NBSScreenRecordingUtil.TAG, " PixelCopy request  drawRootToBitmap error :", th2);
                            }
                        }
                    }
                }, new Handler(Looper.getMainLooper()));
            } catch (Throwable th2) {
                Logger.error(TAG, " PixelCopy request error :", th2);
            }
        }
    }

    private static void draw(Rect rect, Canvas canvas, NBSBitmapBean nBSBitmapBean) {
        canvas.scale(nBSBitmapBean.frame_width / nBSBitmapBean.width, nBSBitmapBean.frame_height / nBSBitmapBean.height);
        canvas.rotate(0.0f, rect.width() / 2.0f, rect.height() / 2.0f);
        canvas.translate(rect.left, rect.top);
    }

    private static void drawGLSurfaceView(GLSurfaceView gLSurfaceView, Canvas canvas) throws InterruptedException {
        C29245h.m117498y("Drawing GLSurfaceView");
        if (gLSurfaceView.getWindowToken() != null) {
            gLSurfaceView.getLocationOnScreen(new int[2]);
            final int width = gLSurfaceView.getWidth();
            final int height = gLSurfaceView.getHeight();
            int[] iArr = new int[width * height];
            final IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
            intBufferWrap.position(0);
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            gLSurfaceView.queueEvent(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.session.screen.NBSScreenRecordingUtil.2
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
                        C29245h.m117490q("surfaceView queueEvent has an error : " + th2.getMessage());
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

    private static void drawHideRects(Canvas canvas, List<NBSMaskViewRect> list, NBSBitmapBean nBSBitmapBean) {
        Iterator<NBSMaskViewRect> it;
        Logger.debug(TAG, "drawHideRects begin");
        if (list == null || list.size() <= 0) {
            return;
        }
        Logger.debug(TAG, "drawHideRects size:" + list.size());
        try {
            Iterator<NBSMaskViewRect> it2 = list.iterator();
            while (it2.hasNext()) {
                NBSMaskViewRect next = it2.next();
                Rect rect = next.getRect();
                if (rect.width() != 0 && rect.height() != 0) {
                    int iSave = canvas.save();
                    draw(rect, canvas, nBSBitmapBean);
                    hideRect.set(0, 0, rect.width(), rect.height());
                    int color = Color.parseColor("#C8C9CC");
                    NBSMaskViewType viewType = next.getViewType();
                    NBSMaskViewType nBSMaskViewType = NBSMaskViewType.WEB_VIEW;
                    if (viewType == nBSMaskViewType || next.getViewType() == NBSMaskViewType.ACTIVITY || next.getViewType() == NBSMaskViewType.FRAGMENT) {
                        it = it2;
                        Paint paint = new Paint();
                        paint.setColor(color);
                        canvas.drawRect(hideRect, paint);
                        if (!C29713x.m120074c(next.getClassName())) {
                            attachContentView(next.getClassName(), C29705p.m119822v().m119833K(), canvas, hideRect);
                        }
                        if (next.getViewType() == nBSMaskViewType) {
                            nBSBitmapBean.addWebViewItem(new NBSWebViewItem(next.getViewId(), (int) (next.getRect().width() * scaleValue), (int) (next.getRect().height() * scaleValue), (int) (next.getRect().left * scaleValue), (int) (next.getRect().top * scaleValue)));
                        }
                    } else if (next.getViewType() == NBSMaskViewType.IMAGE) {
                        Paint paint2 = new Paint();
                        paint2.setColor(Color.parseColor("#FAFAFA"));
                        canvas.drawRect(hideRect, paint2);
                        Paint paint3 = new Paint(1);
                        paint3.setAntiAlias(true);
                        paint3.setStyle(Paint.Style.STROKE);
                        paint3.setColor(color);
                        paint3.setStrokeWidth(2.0f);
                        Rect rect2 = hideRect;
                        int i11 = rect2.left;
                        int i12 = rect2.top;
                        int i13 = rect2.right;
                        it = it2;
                        int i14 = rect2.bottom;
                        canvas.drawLines(new float[]{i11, i12, i13, i12, i11, i12, i11, i14, i11, i14, i13, i14, i13, i12, i13, i14, i11, i12, i13, i14, i11, i14, i13, i12}, paint3);
                    } else {
                        it = it2;
                        Paint paint4 = new Paint();
                        paint4.setColor(color);
                        canvas.drawRect(hideRect, paint4);
                    }
                    canvas.restoreToCount(iSave);
                    it2 = it;
                }
                Logger.warning(TAG, "maskViewRect rect is wrong");
                return;
            }
        } catch (Throwable unused) {
        }
    }

    private static void drawRootToBitmap(C29366n c29366n, NBSBitmapBean nBSBitmapBean) throws InterruptedException, C29693d {
        Canvas canvas = new Canvas(nBSBitmapBean.image_data);
        if ((c29366n.m118200d().flags & 2) == 2) {
            canvas.drawARGB((int) (c29366n.m118200d().dimAmount * 255.0f), 0, 0, 0);
        }
        canvas.translate(c29366n.m118199c(), c29366n.m118198b());
        Logger.debug(TAG, "canvas scale:" + scaleValue);
        float f11 = scaleValue;
        canvas.scale(f11, f11);
        c29366n.m118197a().draw(canvas);
        drawUnDrawableViews(c29366n.m118197a(), canvas);
    }

    private static void drawTextureView(TextureView textureView, Canvas canvas) {
        Logger.error(TAG, "Drawing TextureView");
        textureView.getLocationOnScreen(new int[2]);
        Bitmap bitmap = textureView.getBitmap();
        if (bitmap != null) {
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
            canvas.drawBitmap(bitmap, r0[0], r0[1], paint);
            bitmap.recycle();
        }
    }

    private static ArrayList<View> drawUnDrawableViews(View view, Canvas canvas) throws InterruptedException {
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
            arrayList3.addAll(drawUnDrawableViews(childAt, canvas));
            if (childAt instanceof TextureView) {
                drawTextureView((TextureView) childAt, canvas);
            }
            if (childAt instanceof GLSurfaceView) {
                drawGLSurfaceView((GLSurfaceView) childAt, canvas);
            }
            arrayList2.addAll(arrayList3);
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void extracted(NBSBitmapBean nBSBitmapBean, List<NBSMaskViewRect> list) {
        try {
            if (nBSBitmapBean.image_data == null) {
                return;
            }
            drawHideRects(new Canvas(nBSBitmapBean.image_data), list, nBSBitmapBean);
            if (nBSBitmapBean.getImage_data() != null && nBSBitmapBean.getImage_data().getByteCount() > 0) {
                StringBuilder sb2 = new StringBuilder();
                String str = File.separator;
                sb2.append(str);
                sb2.append("tingyunScreen");
                sb2.append(str);
                sb2.append(NBSBitmapBeansControl.getInstance().getSessionId());
                String str2 = C29357e.m118161a(C29705p.m119822v().m119833K()) + sb2.toString();
                C29357e.m118167a(str2, nBSBitmapBean);
                Logger.debug(TAG, "NBSScreenRecordTimer  bitmap path : " + str2);
                return;
            }
            nBSBitmapBean.firstBean = false;
            Logger.error(TAG, "screenRecordBitmap is null : " + nBSBitmapBean.sessionId);
        } catch (Throwable th2) {
            Logger.error(TAG, "NBSScreenRecordTimer  extracted error : ", th2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void getScreenRecordBitmap(NBSBitmapBean nBSBitmapBean) {
        Bitmap bitmapCreateBitmap;
        C29366n c29366n;
        int i11;
        int height;
        View decorView;
        int replayQuality;
        int iCalcuCaptureHeight;
        List<C29366n> rootViews = NBSViewHelper.getRootViews();
        if (rootViews.size() == 0) {
            return;
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            bitmapCreateBitmap = null;
            if (i13 >= rootViews.size()) {
                c29366n = null;
                break;
            }
            c29366n = rootViews.get(i13);
            if (!isDecorViewClass(c29366n.m118197a().getClass().getName())) {
                i13++;
            } else if (i13 != 0) {
                C29366n c29366n2 = rootViews.get(0);
                rootViews.set(0, c29366n);
                rootViews.set(i13, c29366n2);
            }
        }
        if (c29366n == null) {
            return;
        }
        try {
            try {
                decorView = ((Window) getWindowByRootview(c29366n.m118197a())).getDecorView();
                Logger.debug(TAG, "create bitmap, width:" + decorView.getWidth() + ", height:" + decorView.getHeight());
            } catch (IllegalArgumentException e11) {
                Logger.error(TAG, "IllegalArgumentException createBmp", e11);
                return;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (decorView.getWidth() > 0 && decorView.getHeight() > 0) {
            int width = decorView.getWidth();
            try {
                height = decorView.getHeight();
            } catch (Throwable th3) {
                th = th3;
                i12 = width;
                i11 = 0;
                Logger.error(TAG, "create bitmap error:" + th.getMessage());
                width = i12;
                height = i11;
                if (bitmapCreateBitmap == null) {
                }
            }
            try {
                nBSBitmapBean.setWidthAndHeight(decorView.getWidth(), decorView.getHeight());
                if (decorView.getWidth() > decorView.getHeight()) {
                    iCalcuCaptureHeight = NBSSessionConfig.getInstance().getReplayQuality();
                    replayQuality = calcuCaptureWidth(iCalcuCaptureHeight, decorView.getWidth(), decorView.getHeight());
                } else {
                    replayQuality = NBSSessionConfig.getInstance().getReplayQuality();
                    iCalcuCaptureHeight = calcuCaptureHeight(replayQuality, decorView.getWidth(), decorView.getHeight());
                }
                nBSBitmapBean.frame_width = replayQuality;
                nBSBitmapBean.frame_height = iCalcuCaptureHeight;
            } catch (Throwable th4) {
                th = th4;
                i11 = height;
                i12 = width;
                Logger.error(TAG, "create bitmap error:" + th.getMessage());
                width = i12;
                height = i11;
                if (bitmapCreateBitmap == null) {
                }
            }
            if (decorView.getWidth() * decorView.getHeight() * 4 < getAvailableMemory()) {
                Logger.debug(TAG, "Bitmap.createBitmap width:" + replayQuality + ", height:" + iCalcuCaptureHeight);
                bitmapCreateBitmap = Bitmap.createBitmap(replayQuality, iCalcuCaptureHeight, Bitmap.Config.ARGB_8888);
                if (bitmapCreateBitmap == null) {
                    Logger.error(TAG, "bitmap == null, skip");
                    return;
                }
                nBSBitmapBean.image_data = bitmapCreateBitmap;
                try {
                    drawRootsToBitmap(rootViews, nBSBitmapBean, width, height);
                    return;
                } catch (C29693d e12) {
                    Logger.error(TAG, "CustomException happened, please check", e12);
                    return;
                }
            }
            return;
        }
        Logger.debug(TAG, "decorView width or height is small zero, skip");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062 A[LOOP:0: B:3:0x0014->B:16:0x0062, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064 A[EDGE_INSN: B:19:0x0064->B:17:0x0064 BREAK  A[LOOP:0: B:3:0x0014->B:16:0x0062], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Vector<String> getTextLinesVector(TextPaint textPaint, String str, float f11, float f12) {
        Vector<String> vector = new Vector<>();
        int fontHeight = (int) (f11 / getFontHeight(textPaint));
        int length = str.length();
        int i11 = 0;
        int iCeil = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            textPaint.getTextWidths(String.valueOf(cCharAt), new float[1]);
            if (cCharAt == '\n') {
                i12++;
                vector.addElement(str.substring(i13, i11));
                i13 = i11 + 1;
            } else {
                iCeil += (int) Math.ceil(r9[0]);
                if (iCeil > f12) {
                    i12++;
                    vector.addElement(str.substring(i13, i11));
                    i13 = i11;
                    i11--;
                } else {
                    if (i11 == length - 1) {
                        i12++;
                        vector.addElement(str.substring(i13, length));
                    }
                    if (i12 != fontHeight) {
                        break;
                    }
                    i11++;
                }
            }
            iCeil = 0;
            if (i12 != fontHeight) {
            }
        }
        return vector;
    }

    public static Object getWindowByRootview(View view) throws Exception {
        return (Build.VERSION.SDK_INT < 24 || !view.getClass().getName().equals("com.android.internal.policy.DecorView")) ? C29715z.m120090a(view, "this$0") : C29715z.m120090a(view, "mWindow");
    }

    private static boolean isDecorViewClass(String str) {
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

    private static String vectorToString(Vector<String> vector) {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = vector.iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next() + "\n");
        }
        return stringBuffer.toString();
    }

    @VisibleForTesting
    public static int calcuCaptureHeight(int i11, int i12, int i13) {
        return (int) (getScale(i11, i12) * i13);
    }

    @VisibleForTesting
    public static int calcuCaptureWidth(int i11, int i12, int i13) {
        return (int) (getScale(i11, i13) * i12);
    }

    private static void drawRootsToBitmap(List<C29366n> list, NBSBitmapBean nBSBitmapBean, int i11, int i12) throws C29693d {
        if (list.size() <= 0) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                drawRootToBitmapHigh(list, nBSBitmapBean, i11, i12);
            } catch (C29693d unused) {
            }
        }
        nBSBitmapBean.drawPath = true;
    }

    public static long getAvailableMemory() {
        try {
            ActivityManager activityManager = (ActivityManager) C29682ag.m119645e().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo.availMem;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    private static float getFontHeight(TextPaint textPaint) {
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        return fontMetrics.bottom - fontMetrics.top;
    }
}
