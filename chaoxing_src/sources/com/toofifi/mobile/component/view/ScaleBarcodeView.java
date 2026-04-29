package com.toofifi.mobile.component.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.Camera;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.journeyapps.barcodescanner.BarcodeView;
import com.journeyapps.barcodescanner.camera.CameraInstance;
import com.journeyapps.barcodescanner.camera.CameraParametersCallback;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ScaleBarcodeView extends BarcodeView {

    /* renamed from: a */
    public float f116696a;

    /* renamed from: b */
    public int f116697b;

    /* renamed from: c */
    public Handler f116698c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.ScaleBarcodeView$a */
    public class C30582a implements CameraParametersCallback {

        /* renamed from: a */
        public final /* synthetic */ MotionEvent f116699a;

        public C30582a(MotionEvent motionEvent) {
            this.f116699a = motionEvent;
        }

        /* renamed from: a */
        public Camera.Parameters m124119a(Camera.Parameters parameters) {
            ScaleBarcodeView.m124116f(ScaleBarcodeView.this, this.f116699a, parameters);
            return parameters;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.view.ScaleBarcodeView$b */
    public class RunnableC30583b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.toofifi.mobile.component.view.ScaleBarcodeView$b$a */
        public class a implements CameraParametersCallback {
            public a() {
            }

            /* renamed from: a */
            public Camera.Parameters m124120a(Camera.Parameters parameters) {
                ScaleBarcodeView.m124115e(ScaleBarcodeView.this, parameters);
                return parameters;
            }
        }

        public RunnableC30583b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraInstance cameraInstance;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ScaleBarcodeView.this.f116697b == 2 && (cameraInstance = ScaleBarcodeView.this.getCameraInstance()) != null) {
                cameraInstance.changeCameraParameters(new a());
            }
            ScaleBarcodeView.this.f116698c.removeCallbacksAndMessages(null);
            ScaleBarcodeView.this.f116697b = 0;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public ScaleBarcodeView(Context context) {
        super(context);
        this.f116696a = 0.0f;
        this.f116697b = 0;
    }

    /* renamed from: a */
    public final float m124117a(MotionEvent motionEvent) {
        float x11 = motionEvent.getX(0) - motionEvent.getX(1);
        float y11 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x11 * x11) + (y11 * y11));
    }

    public ScaleBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f116696a = 0.0f;
        this.f116697b = 0;
        this.f116698c = new Handler();
    }

    public ScaleBarcodeView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f116696a = 0.0f;
        this.f116697b = 0;
    }

    /* renamed from: e */
    public static void m124115e(ScaleBarcodeView scaleBarcodeView, Camera.Parameters parameters) {
        scaleBarcodeView.getClass();
        int maxZoom = parameters.getMaxZoom();
        if (parameters.getZoom() < maxZoom / 2) {
            parameters.setZoom(maxZoom);
        } else {
            parameters.setZoom(1);
        }
    }

    /* renamed from: f */
    public static void m124116f(ScaleBarcodeView scaleBarcodeView, MotionEvent motionEvent, Camera.Parameters parameters) {
        scaleBarcodeView.getClass();
        int maxZoom = parameters.getMaxZoom();
        int zoom = parameters.getZoom();
        float fM124117a = scaleBarcodeView.m124117a(motionEvent);
        float f11 = scaleBarcodeView.f116696a;
        if (fM124117a > f11) {
            if (zoom < maxZoom) {
                zoom++;
            }
        } else if (fM124117a < f11 && zoom > 0) {
            zoom--;
        }
        scaleBarcodeView.f116696a = fM124117a;
        parameters.setZoom(zoom);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: g */
    public boolean m124118g(MotionEvent motionEvent) {
        CameraInstance cameraInstance;
        int action = motionEvent.getAction();
        if (motionEvent.getPointerCount() > 1) {
            if (action == 5) {
                this.f116696a = m124117a(motionEvent);
            } else if (action == 2 && (cameraInstance = getCameraInstance()) != null) {
                cameraInstance.changeCameraParameters(new C30582a(motionEvent));
            }
        } else if (motionEvent.getPointerCount() == 1 && action == 0) {
            this.f116697b++;
            this.f116698c.postDelayed(new RunnableC30583b(), 300);
        }
        return true;
    }
}
