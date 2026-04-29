package com.ksyun.media.streamer.capture.camera;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.ksyun.media.streamer.capture.CameraCapture;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CameraTouchHelper implements View.OnTouchListener {

    /* renamed from: a */
    private static final String f107025a = "CameraTouchHelper";

    /* renamed from: b */
    private static final boolean f107026b = true;

    /* renamed from: c */
    private CameraCapture f107027c;

    /* renamed from: d */
    private ICameraHintView f107028d;

    /* renamed from: l */
    private int f107036l;

    /* renamed from: m */
    private int f107037m;

    /* renamed from: q */
    private boolean f107041q;

    /* renamed from: r */
    private int f107042r;

    /* renamed from: s */
    private int f107043s;

    /* renamed from: v */
    private boolean f107046v;

    /* renamed from: w */
    private int f107047w;

    /* renamed from: x */
    private float f107048x;

    /* renamed from: y */
    private long f107049y;

    /* renamed from: z */
    private int f107050z;

    /* renamed from: e */
    private float f107029e = 0.083333336f;

    /* renamed from: f */
    private boolean f107030f = true;

    /* renamed from: g */
    private boolean f107031g = true;

    /* renamed from: h */
    private int f107032h = 5000;

    /* renamed from: i */
    private float f107033i = 4.0f;

    /* renamed from: j */
    private float f107034j = 1.0f;

    /* renamed from: t */
    private Rect f107044t = new Rect();

    /* renamed from: u */
    private Rect f107045u = new Rect();

    /* renamed from: n */
    private Handler f107038n = new Handler();

    /* renamed from: o */
    private Runnable f107039o = new Runnable() { // from class: com.ksyun.media.streamer.capture.camera.CameraTouchHelper.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CameraTouchHelper.this.f107027c == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            Log.d(CameraTouchHelper.f107025a, "Reset focus mode");
            Camera.Parameters cameraParameters = CameraTouchHelper.this.f107027c.getCameraParameters();
            if (cameraParameters == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C28337c.m113960a(cameraParameters);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Camera.Area(new Rect(0, 0, 1000, 1000), 1000));
            cameraParameters.setMeteringAreas(arrayList);
            CameraTouchHelper.this.f107027c.setCameraParameters(cameraParameters);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    /* renamed from: p */
    private Runnable f107040p = new Runnable() { // from class: com.ksyun.media.streamer.capture.camera.CameraTouchHelper.2
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CameraTouchHelper.this.f107028d.setFocused(CameraTouchHelper.this.f107041q);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    /* renamed from: k */
    private List<OnTouchListener> f107035k = new LinkedList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnTouchListener {
        boolean onTouch(View view, MotionEvent motionEvent);
    }

    /* renamed from: a */
    private int m113899a(int i11, int i12, int i13, int i14) {
        int i15 = i12 + i14;
        if (i11 < i15) {
            return i15;
        }
        int i16 = i13 - i14;
        return i11 > i16 ? i16 : i11;
    }

    public synchronized void addTouchListener(OnTouchListener onTouchListener) {
        if (!this.f107035k.contains(onTouchListener)) {
            this.f107035k.add(onTouchListener);
        }
    }

    public synchronized void removeAllTouchListener() {
        this.f107035k.clear();
    }

    public synchronized void removeTouchListener(OnTouchListener onTouchListener) {
        if (this.f107035k.contains(onTouchListener)) {
            this.f107035k.remove(onTouchListener);
        }
    }

    public void setFocusAreaRadius(float f11) {
        if (f11 <= 0.0f || f11 > 0.5f) {
            throw new IllegalArgumentException("radius must be > 0 && < 0.5");
        }
        this.f107029e = f11;
    }

    /* renamed from: b */
    private void m113907b(float f11, float f12) {
        int i11 = this.f107036l;
        int i12 = this.f107037m;
        int i13 = (int) ((i11 < i12 ? i11 : i12) * this.f107029e);
        int iM113899a = m113899a((int) f11, 0, i11, i13);
        int iM113899a2 = m113899a((int) f12, 0, this.f107037m, i13);
        this.f107045u.set(iM113899a - i13, iM113899a2 - i13, iM113899a + i13, iM113899a2 + i13);
    }

    public void setCameraCapture(CameraCapture cameraCapture) {
        this.f107027c = cameraCapture;
    }

    public void setCameraHintView(ICameraHintView iCameraHintView) {
        this.f107028d = iCameraHintView;
    }

    public void setEnableTouchFocus(boolean z11) {
        this.f107030f = z11;
    }

    public void setEnableZoom(boolean z11) {
        this.f107031g = z11;
    }

    public void setMaxZoomRatio(float f11) {
        if (f11 < 1.0f) {
            f11 = 1.0f;
        }
        this.f107033i = f11;
    }

    public void setRefocusDelay(int i11) {
        this.f107032h = i11;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        this.f107036l = view.getWidth();
        this.f107037m = view.getHeight();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f107046v = false;
            this.f107047w = 1;
        } else if (action == 5) {
            this.f107046v = true;
            int i11 = this.f107047w + 1;
            this.f107047w = i11;
            if (i11 == 2) {
                this.f107048x = m113898a(motionEvent);
                m113905a(0, true);
            }
        } else if (action == 6) {
            this.f107047w--;
        } else if (action == 2) {
            if (this.f107047w >= 2) {
                m113905a((int) (m113898a(motionEvent) - this.f107048x), false);
            }
        } else if (action == 1) {
            if (!this.f107046v) {
                m113904a(motionEvent.getX(), motionEvent.getY());
            }
            this.f107046v = false;
            this.f107047w = 0;
        }
        m113903a(view, motionEvent);
        return true;
    }

    public void setZoomSpeed(float f11) {
        if (f11 < 0.1f) {
            f11 = 0.1f;
        } else if (f11 > 10.0f) {
            f11 = 10.0f;
        }
        this.f107034j = f11;
    }

    /* renamed from: a */
    private float m113898a(MotionEvent motionEvent) {
        float x11 = motionEvent.getX(0) - motionEvent.getX(1);
        float y11 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x11 * x11) + (y11 * y11));
    }

    /* renamed from: a */
    private boolean m113905a(int i11, boolean z11) {
        CameraCapture cameraCapture;
        Camera.Parameters cameraParameters;
        if (!this.f107031g || (cameraCapture = this.f107027c) == null || (cameraParameters = cameraCapture.getCameraParameters()) == null || !cameraParameters.isZoomSupported()) {
            return false;
        }
        if (z11) {
            this.f107050z = cameraParameters.getZoom();
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f107049y < 40) {
            return false;
        }
        this.f107049y = jCurrentTimeMillis;
        int i12 = this.f107036l;
        int i13 = this.f107037m;
        if (i12 >= i13) {
            i12 = i13;
        }
        int i14 = i12 / 2;
        int maxZoom = cameraParameters.getMaxZoom();
        List<Integer> zoomRatios = cameraParameters.getZoomRatios();
        int i15 = (int) (this.f107033i * 100.0f);
        int i16 = maxZoom;
        while (true) {
            if (i16 < 0) {
                break;
            }
            if (i15 >= zoomRatios.get(i16).intValue()) {
                maxZoom = i16;
                break;
            }
            i16--;
        }
        if (i16 < 0) {
            maxZoom = 0;
        }
        int i17 = this.f107050z;
        int i18 = ((int) (((this.f107034j * i11) * maxZoom) / i14)) + i17;
        int i19 = i18 >= 0 ? i18 > maxZoom ? maxZoom : i18 : 0;
        if (i19 != i17) {
            cameraParameters.setZoom(i19);
            this.f107027c.setCameraParameters(cameraParameters);
        }
        if (this.f107028d == null) {
            return true;
        }
        this.f107028d.updateZoomRatio(zoomRatios.get(i19).intValue() / 100.0f);
        return true;
    }

    /* renamed from: a */
    private boolean m113904a(float f11, float f12) {
        CameraCapture cameraCapture;
        Camera.Parameters cameraParameters;
        List<String> supportedFocusModes;
        if (!this.f107030f || (cameraCapture = this.f107027c) == null || (cameraParameters = cameraCapture.getCameraParameters()) == null || (supportedFocusModes = cameraParameters.getSupportedFocusModes()) == null || !supportedFocusModes.contains("auto")) {
            return false;
        }
        m113907b(f11, f12);
        Camera.Size previewSize = cameraParameters.getPreviewSize();
        int cameraDisplayOrientation = this.f107027c.getCameraDisplayOrientation();
        m113902a(previewSize, cameraDisplayOrientation);
        m113901a(cameraDisplayOrientation);
        Log.d(f107025a, "touchRect: " + this.f107045u.toString() + " focusRect: " + this.f107044t.toString());
        cameraParameters.setFocusMode("auto");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Camera.Area(this.f107044t, 1000));
        cameraParameters.setFocusAreas(arrayList);
        cameraParameters.setMeteringAreas(arrayList);
        this.f107027c.setCameraParameters(cameraParameters);
        this.f107027c.cancelAutoFocus();
        this.f107027c.autoFocus(new Camera.AutoFocusCallback() { // from class: com.ksyun.media.streamer.capture.camera.CameraTouchHelper.3
            @Override // android.hardware.Camera.AutoFocusCallback
            public void onAutoFocus(boolean z11, Camera camera) {
                CameraTouchHelper.this.f107027c.cancelAutoFocus();
                if (CameraTouchHelper.this.f107032h > 0) {
                    CameraTouchHelper.this.f107038n.postDelayed(CameraTouchHelper.this.f107039o, CameraTouchHelper.this.f107032h);
                }
                if (CameraTouchHelper.this.f107028d != null) {
                    CameraTouchHelper.this.f107041q = z11;
                    CameraTouchHelper.this.f107038n.post(CameraTouchHelper.this.f107040p);
                }
            }
        });
        if (this.f107028d == null) {
            return true;
        }
        this.f107038n.removeCallbacks(this.f107040p);
        this.f107038n.removeCallbacks(this.f107039o);
        this.f107028d.startFocus(this.f107045u);
        return true;
    }

    /* renamed from: a */
    private void m113902a(Camera.Size size, int i11) {
        float f11 = this.f107036l / this.f107037m;
        if (i11 % 180 == 0) {
            int i12 = size.width;
            int i13 = size.height;
            if (f11 > i12 / i13) {
                this.f107043s = (int) (((i12 / f11) / i13) * 1000.0f);
                this.f107042r = 1000;
                return;
            } else {
                this.f107043s = 1000;
                this.f107042r = (int) (((i13 * f11) / i12) * 1000.0f);
                return;
            }
        }
        int i14 = size.height;
        int i15 = size.width;
        if (f11 > i14 / i15) {
            this.f107043s = (int) (((i14 / f11) / i15) * 1000.0f);
            this.f107042r = 1000;
        } else {
            this.f107043s = 1000;
            this.f107042r = (int) (((i15 * f11) / i14) * 1000.0f);
        }
    }

    /* renamed from: a */
    private void m113901a(int i11) {
        Rect rect = this.f107045u;
        float f11 = rect.left;
        int i12 = this.f107036l;
        int i13 = this.f107042r;
        float f12 = rect.top;
        int i14 = this.f107037m;
        int i15 = this.f107043s;
        RectF rectF = new RectF((((f11 / i12) * i13) * 2.0f) - i13, (((f12 / i14) * i15) * 2.0f) - i15, (((rect.right / i12) * i13) * 2.0f) - i13, (((rect.bottom / i14) * i15) * 2.0f) - i15);
        Matrix matrix = new Matrix();
        matrix.postRotate(360 - i11, 0.0f, 0.0f);
        matrix.mapRect(rectF);
        rectF.round(this.f107044t);
    }

    /* renamed from: a */
    private synchronized void m113903a(View view, MotionEvent motionEvent) {
        if (this.f107035k != null) {
            for (int i11 = 0; i11 < this.f107035k.size(); i11++) {
                this.f107035k.get(i11).onTouch(view, motionEvent);
            }
        }
    }
}
