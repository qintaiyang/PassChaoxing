package com.chaoxing.mobile.exam.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.TextureView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.facedetection.widget.AspectRatio;
import com.chaoxing.facedetection.widget.CameraView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ExamCameraView extends CameraView {

    /* renamed from: n */
    public ImageView f42059n;

    /* renamed from: o */
    public int f42060o;

    /* renamed from: p */
    public int f42061p;

    /* renamed from: q */
    public int f42062q;

    /* renamed from: r */
    public TextView f42063r;

    /* renamed from: s */
    public int f42064s;

    /* renamed from: t */
    public Runnable f42065t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.view.ExamCameraView$a */
    public class C12219a extends CameraView.AbstractC6911b {
        public C12219a() {
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: h */
        public void mo25337h(CameraView cameraView) {
            if (cameraView.getFacing() == 1) {
                if (ExamCameraView.this.f42062q == 1) {
                    ExamCameraView.this.m47186n();
                } else {
                    ExamCameraView.this.m47187o();
                }
                if (ExamCameraView.this.f42059n.getVisibility() == 0) {
                    ExamCameraView examCameraView = ExamCameraView.this;
                    examCameraView.postDelayed(examCameraView.f42065t, 1000L);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.view.ExamCameraView$b */
    public class RunnableC12220b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC12220b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ExamCameraView.this.m47188p();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public ExamCameraView(Context context) {
        this(context, null);
    }

    public ExamCameraView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    @Override // com.chaoxing.facedetection.widget.CameraView
    /* renamed from: d */
    public void mo25485d(int displayOrientation) {
        if (this.f42064s != displayOrientation) {
            this.f42064s = displayOrientation;
            if (this.f42062q == 1) {
                m47186n();
            }
        }
    }

    /* renamed from: n */
    public final void m47186n() {
        TextureView textureView;
        if (!AspectRatio.m25479of(16, 9).equals(getAspectRatio()) || (textureView = getTextureView()) == null) {
            return;
        }
        int i11 = this.f42064s;
        if (i11 == 90) {
            int iM23592a = (int) C6514d.m23592a(getContext(), -15.0f);
            this.f42061p = iM23592a;
            textureView.setTranslationX(iM23592a);
        } else if (i11 == 270) {
            int iM23592a2 = (int) C6514d.m23592a(getContext(), -15.0f);
            this.f42061p = iM23592a2;
            textureView.setTranslationX(iM23592a2);
        }
    }

    /* renamed from: o */
    public final void m47187o() {
        TextureView textureView;
        if (!AspectRatio.m25479of(16, 9).equals(getAspectRatio()) || (textureView = getTextureView()) == null) {
            return;
        }
        int iM23592a = (int) C6514d.m23592a(getContext(), -34.0f);
        this.f42060o = iM23592a;
        textureView.setTranslationY(iM23592a);
    }

    /* renamed from: p */
    public void m47188p() {
        this.f42059n.setImageBitmap(null);
        this.f42059n.setVisibility(8);
    }

    /* renamed from: q */
    public final void m47189q() {
        mo25482a(new C12219a());
    }

    /* renamed from: r */
    public final void m47190r() {
        ImageView imageView = new ImageView(getContext());
        this.f42059n = imageView;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f42059n.setScaleType(ImageView.ScaleType.MATRIX);
        addView(this.f42059n);
        this.f42059n.setVisibility(8);
    }

    /* renamed from: s */
    public final void m47191s() {
        TextView textView = new TextView(getContext());
        this.f42063r = textView;
        textView.setText(C8207R.string.exam_face_collecting);
        this.f42063r.setTextSize(2, 10.0f);
        this.f42063r.setTextColor(Color.parseColor("#FFFFFF"));
        this.f42063r.setGravity(17);
        this.f42063r.setSingleLine();
        this.f42063r.setEllipsize(TextUtils.TruncateAt.END);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#40000000"));
        this.f42063r.setBackground(gradientDrawable);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.height = (int) C6514d.m23592a(getContext(), 18.0f);
        layoutParams.gravity = 80;
        this.f42063r.setLayoutParams(layoutParams);
        addView(this.f42063r);
    }

    public void setScreenOrientation(int screenOrientation) {
        TextView textView;
        this.f42062q = screenOrientation;
        if (screenOrientation != 1 || (textView = this.f42063r) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public ExamCameraView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f42064s = -1;
        this.f42065t = new RunnableC12220b();
        m47190r();
        m47191s();
        m47189q();
    }

    @Override // com.chaoxing.facedetection.widget.CameraView
    /* renamed from: a */
    public void mo25482a(@NonNull CameraView.AbstractC6911b callback) {
        super.mo25482a(callback);
    }

    @Override // com.chaoxing.facedetection.widget.CameraView
    /* renamed from: e */
    public void mo25486e(@NonNull CameraView.AbstractC6911b callback) {
        super.mo25486e(callback);
    }

    public int getPictureRotation() {
        int iAbs;
        int cameraDisplayOrientation = getCameraDisplayOrientation();
        if (cameraDisplayOrientation == 90) {
            iAbs = Math.abs(cameraDisplayOrientation) % 360;
        } else if (cameraDisplayOrientation == 270) {
            iAbs = Math.abs(cameraDisplayOrientation);
        } else {
            iAbs = 0;
        }
        if (getFacing() == 1) {
            return 360 - iAbs;
        }
        return iAbs;
    }

    @Override // com.chaoxing.facedetection.widget.CameraView
    /* renamed from: h */
    public void mo25489h() {
        super.mo25489h();
    }

    @Override // com.chaoxing.facedetection.widget.CameraView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f42065t);
    }

    @Override // com.chaoxing.facedetection.widget.CameraView
    public void setFacing(int facing) {
        super.setFacing(facing);
    }

    /* renamed from: t */
    public void m47192t() {
        try {
            TextureView textureView = getTextureView();
            if (textureView != null) {
                Bitmap bitmap = textureView.getBitmap();
                this.f42059n.setVisibility(0);
                if (this.f42062q == 1) {
                    if (this.f42061p != 0) {
                        Matrix matrix = new Matrix();
                        matrix.postTranslate(this.f42061p, 0.0f);
                        this.f42059n.setImageMatrix(matrix);
                    }
                } else if (this.f42060o != 0) {
                    Matrix matrix2 = new Matrix();
                    matrix2.postTranslate(0.0f, this.f42060o);
                    this.f42059n.setImageMatrix(matrix2);
                }
                this.f42059n.setImageBitmap(bitmap);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
