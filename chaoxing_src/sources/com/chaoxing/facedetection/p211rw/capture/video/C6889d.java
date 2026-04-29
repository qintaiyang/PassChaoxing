package com.chaoxing.facedetection.p211rw.capture.video;

import android.content.Context;
import android.hardware.Camera;
import android.media.MediaRecorder;
import android.view.Surface;
import com.chaoxing.camera.JCameraView;
import com.chaoxing.facedetection.widget.C6916b;
import com.chaoxing.facedetection.widget.CameraView;
import java.io.File;
import java.util.List;
import p782nb.C37900b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.rw.capture.video.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6889d {

    /* renamed from: a */
    public CameraView f21627a;

    /* renamed from: b */
    public MediaRecorder f21628b;

    /* renamed from: c */
    public boolean f21629c;

    /* renamed from: d */
    public String f21630d = "";

    /* renamed from: g */
    public synchronized void m25351g() {
        try {
            m25349e();
            this.f21628b.prepare();
            this.f21628b.start();
            this.f21629c = true;
        } catch (Exception e11) {
            e11.printStackTrace();
            m25352h();
        }
    }

    /* renamed from: h */
    public synchronized void m25352h() {
        MediaRecorder mediaRecorder = this.f21628b;
        if (mediaRecorder != null) {
            try {
                try {
                    if (this.f21629c) {
                        mediaRecorder.stop();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } finally {
                m25350f();
                this.f21629c = false;
            }
        }
    }

    /* renamed from: a */
    public final int m25345a(List<int[]> list) {
        int i11;
        if (list == null || list.isEmpty()) {
            return 30;
        }
        for (int[] iArr : list) {
            if (iArr != null && iArr.length > 0 && (i11 = iArr[0]) > 20000) {
                return i11 / 1000;
            }
        }
        return 30;
    }

    /* renamed from: b */
    public final int m25346b() {
        int cameraDisplayOrientation = this.f21627a.getCameraDisplayOrientation();
        if (cameraDisplayOrientation == 90) {
            return 270;
        }
        if (cameraDisplayOrientation == 270) {
            return 90;
        }
        return cameraDisplayOrientation;
    }

    /* renamed from: c */
    public String m25347c() {
        return this.f21630d;
    }

    /* renamed from: d */
    public final Camera.Size m25348d(List<Camera.Size> list, Camera.Size size) {
        if (list == null || size == null) {
            return null;
        }
        for (Camera.Size size2 : list) {
            if (size2.width == size.width && size2.height == size.height) {
                return size2;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final void m25349e() throws IllegalStateException {
        Camera camera = this.f21627a.getCamera();
        List<Camera.Size> supportedVideoSizes = camera.getParameters().getSupportedVideoSizes();
        Camera.Size sizeM25348d = m25348d(supportedVideoSizes, camera.getParameters().getPreviewSize());
        if (sizeM25348d == null) {
            sizeM25348d = C6916b.m25550e(supportedVideoSizes, camera.getParameters().getSupportedPreviewSizes(), this.f21627a.getMeasuredHeight(), this.f21627a.getMeasuredWidth());
        }
        int i11 = sizeM25348d == null ? 1280 : sizeM25348d.width;
        int i12 = sizeM25348d == null ? 720 : sizeM25348d.height;
        camera.unlock();
        MediaRecorder mediaRecorder = new MediaRecorder();
        this.f21628b = mediaRecorder;
        mediaRecorder.setCamera(camera);
        this.f21628b.setVideoSource(1);
        this.f21628b.setOutputFormat(2);
        this.f21628b.setVideoSize(i11, i12);
        this.f21628b.setVideoEncoder(2);
        if (C37900b.m155887c()) {
            this.f21628b.setVideoEncodingBitRate(JCameraView.MEDIA_QUALITY_FUNNY);
        } else {
            this.f21628b.setVideoEncodingBitRate(JCameraView.MEDIA_QUALITY_MIDDLE);
        }
        this.f21628b.setPreviewDisplay(new Surface(this.f21627a.getTextureView().getSurfaceTexture()));
        this.f21628b.setOrientationHint(m25346b());
        Context applicationContext = this.f21627a.getContext().getApplicationContext();
        File file = applicationContext.getExternalCacheDir() != null ? new File(applicationContext.getExternalCacheDir(), "face_detect") : new File(applicationContext.getCacheDir(), "face_detect");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = new File(file, System.currentTimeMillis() + ".mp4").getAbsolutePath();
        this.f21630d = absolutePath;
        this.f21628b.setOutputFile(absolutePath);
    }

    /* renamed from: f */
    public final void m25350f() {
        MediaRecorder mediaRecorder = this.f21628b;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.reset();
                this.f21628b.release();
                this.f21628b = null;
                if (this.f21627a.getCamera() != null) {
                    this.f21627a.getCamera().lock();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public C6889d(CameraView cameraView) {
        this.f21627a = cameraView;
    }
}
