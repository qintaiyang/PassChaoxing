package com.huawei.hms.scankit.p319p;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27654i0 implements Camera.AutoFocusCallback {

    /* renamed from: i */
    private static final Set<String> f104258i;

    /* renamed from: a */
    private final boolean f104259a;

    /* renamed from: b */
    private Camera f104260b;

    /* renamed from: c */
    private AsyncTask<?, ?, ?> f104261c;

    /* renamed from: d */
    private boolean f104262d = false;

    /* renamed from: e */
    private boolean f104263e = false;

    /* renamed from: f */
    private int f104264f = -1;

    /* renamed from: g */
    private int f104265g = 2;

    /* renamed from: h */
    private String f104266h = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.scankit.p.i0$a */
    public static class a extends AsyncTask<Object, Object, Object> {

        /* renamed from: a */
        private WeakReference<C27654i0> f104267a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(C27654i0 c27654i0) {
            this.f104267a = new WeakReference<>(c27654i0);
        }

        @Override // android.os.AsyncTask
        public Object doInBackground(Object... objArr) throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C27654i0 c27654i0 = this.f104267a.get();
            if (c27654i0 == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            c27654i0.m111431d();
            try {
                Thread.sleep(Math.max(c27654i0.m111429c(), 0));
            } catch (InterruptedException unused) {
                Log.e("CameraManager", "CameraFocusManager::doInBackground InterruptedException");
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* renamed from: b */
    private synchronized void m111428b() {
        try {
            AsyncTask<?, ?, ?> asyncTask = this.f104261c;
            if (asyncTask != null) {
                if (asyncTask.getStatus() != AsyncTask.Status.FINISHED) {
                    this.f104261c.cancel(true);
                }
                this.f104261c = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public synchronized int m111429c() {
        return this.f104264f;
    }

    /* renamed from: d */
    public synchronized void m111431d() {
        if (this.f104259a) {
            this.f104261c = null;
            if (!this.f104262d && !this.f104263e) {
                try {
                    this.f104260b.autoFocus(this);
                    this.f104263e = true;
                } catch (RuntimeException e11) {
                    Log.w("CameraManager", "Unexpected exception while focusing" + e11.getMessage());
                    m111426a();
                }
            }
        }
    }

    /* renamed from: e */
    public synchronized void m111432e() {
        this.f104262d = true;
        if (this.f104259a) {
            m111428b();
            try {
                Camera camera = this.f104260b;
                if (camera != null) {
                    camera.cancelAutoFocus();
                }
            } catch (RuntimeException e11) {
                Log.w("CameraManager", "Unexpected exception while cancelling focusing" + e11.getMessage());
            }
        }
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public synchronized void onAutoFocus(boolean z11, Camera camera) {
        this.f104263e = false;
        m111426a();
        if (camera != null) {
            try {
                camera.cancelAutoFocus();
            } catch (RuntimeException e11) {
                Log.i("CameraManager", "Unexpected exception while cancelling focusing" + e11.getMessage());
            }
            try {
                Camera.Parameters parameters = camera.getParameters();
                parameters.setFocusMode(this.f104266h);
                camera.setParameters(parameters);
            } catch (RuntimeException e12) {
                Log.i("CameraManager", "CameraFocusManager::setCameraFocusArea failed: " + e12.getMessage());
            }
        }
    }

    static {
        HashSet hashSet = new HashSet();
        f104258i = hashSet;
        hashSet.add("auto");
        hashSet.add("macro");
    }

    public C27654i0(Camera camera) {
        String focusMode;
        this.f104260b = camera;
        try {
            focusMode = camera.getParameters().getFocusMode();
        } catch (RuntimeException e11) {
            Log.e("CameraManager", "Unexpected exception while getFocusMode" + e11.getMessage());
            focusMode = "auto";
        }
        boolean zContains = f104258i.contains(focusMode);
        this.f104259a = zContains;
        Log.i("CameraManager", "CameraFocusManager useAutoFocus： " + zContains);
    }

    /* renamed from: a */
    private synchronized void m111426a() {
        if (!this.f104262d && this.f104261c == null) {
            a aVar = new a(this);
            try {
                aVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
                this.f104261c = aVar;
            } catch (RejectedExecutionException e11) {
                Log.w("CameraManager", "CameraFocusManager::autoFocusAgainLater RejectedExecutionException: " + e11.getMessage());
            }
        }
    }

    /* renamed from: a */
    public void m111430a(Rect rect, int i11, int i12, boolean z11, boolean z12) {
        int i13 = this.f104265g;
        if (i13 < 1) {
            return;
        }
        this.f104265g = i13 - 1;
        Rect rectM111425a = m111425a(rect.centerX(), rect.centerY(), 1.0f, i12, i11, false, z11 ? 90 : 0);
        if (rectM111425a == null) {
            this.f104265g--;
            return;
        }
        Camera camera = this.f104260b;
        if (camera != null) {
            try {
                camera.cancelAutoFocus();
                Camera.Parameters parameters = this.f104260b.getParameters();
                if (parameters.getMaxNumFocusAreas() <= 0) {
                    Log.i("CameraManager", "focus areas not supported");
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new Camera.Area(rectM111425a, 1000));
                    parameters.setFocusAreas(arrayList);
                }
                if (parameters.getMaxNumMeteringAreas() <= 0) {
                    Log.i("CameraManager", "metering areas not supported");
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new Camera.Area(rectM111425a, 1000));
                    parameters.setMeteringAreas(arrayList2);
                }
                this.f104266h = parameters.getFocusMode();
                parameters.setFocusMode("macro");
                this.f104260b.setParameters(parameters);
                this.f104260b.autoFocus(this);
            } catch (RuntimeException e11) {
                Log.i("CameraManager", "CameraFocusManager::setCameraFocusArea failed: " + e11.getMessage());
                this.f104265g = this.f104265g + 1;
            }
        }
    }

    /* renamed from: a */
    private static Rect m111425a(float f11, float f12, float f13, int i11, int i12, boolean z11, int i13) {
        int i14 = (int) (((f11 / i11) * 2000.0f) - 1000.0f);
        int i15 = (int) (((f12 / i12) * 2000.0f) - 1000.0f);
        RectF rectF = new RectF(m111423a(i14 - 150), m111423a(i15 - 150), m111423a(i14 + 150), m111423a(i15 + 150));
        Matrix matrix = new Matrix();
        try {
            m111427a(matrix, z11, i13);
            matrix.mapRect(rectF);
            return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        } catch (RuntimeException e11) {
            Log.i("CameraManager", "CameraFocusManager::prepareMatrix failed: " + e11.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static void m111427a(Matrix matrix, boolean z11, int i11) {
        if (matrix == null) {
            return;
        }
        Matrix matrix2 = new Matrix();
        try {
            matrix.reset();
            matrix2.setScale(z11 ? -1.0f : 1.0f, 1.0f);
            matrix2.postRotate(i11);
            matrix2.invert(matrix);
        } catch (RuntimeException e11) {
            Log.i("CameraManager", "CameraFocusManager::prepareMatrix failed: " + e11.getMessage());
        }
    }

    /* renamed from: a */
    private static int m111423a(int i11) {
        if (i11 > 1000) {
            return 1000;
        }
        return Math.max(i11, -1000);
    }
}
