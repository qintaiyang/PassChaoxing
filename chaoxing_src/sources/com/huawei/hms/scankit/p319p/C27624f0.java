package com.huawei.hms.scankit.p319p;

import android.graphics.Point;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlinx.coroutines.C37120q0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27624f0 {

    /* renamed from: a */
    private C27614e0 f104138a;

    /* renamed from: b */
    private Point f104139b;

    /* renamed from: c */
    private Point f104140c;

    /* renamed from: a */
    public void m111322a(Camera camera, C27614e0 c27614e0) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (camera == null || c27614e0 == null) {
            throw new IllegalArgumentException("initCameraParameters param is invalid");
        }
        Camera.Parameters parameters = camera.getParameters();
        this.f104138a = c27614e0;
        this.f104139b = m111314a(parameters, c27614e0.m111264a(), false);
        Log.d("CameraManager", "initCameraParameters previewCameraSize: " + this.f104139b.toString());
        if (c27614e0.m111268c() == 0) {
            this.f104140c = m111314a(parameters, c27614e0.m111264a(), true);
            Log.d("CameraManager", "initCameraParameters pictureCameraSize: " + this.f104140c.toString());
        }
        m111318a(camera, this.f104139b, this.f104140c);
    }

    /* renamed from: c */
    private void m111320c(Camera.Parameters parameters) {
        String str;
        String[] strArr = {"continuous-picture", "continuous-video", "auto"};
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (supportedFocusModes == null) {
            Log.w("CameraManager", "setFocusMode failed, use default");
            return;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= 3) {
                str = null;
                break;
            }
            str = strArr[i11];
            if (supportedFocusModes.contains(str)) {
                break;
            } else {
                i11++;
            }
        }
        if (str != null) {
            Log.i("CameraManager", "setFocusMode: " + str);
            parameters.setFocusMode(str);
        }
    }

    /* renamed from: b */
    private void m111319b(Camera.Parameters parameters) {
        if (parameters.isZoomSupported()) {
            parameters.setZoom(1);
        } else {
            Log.w("CameraManager", "initCameraParameters::setDefaultZoom not support zoom");
        }
    }

    /* renamed from: a */
    public Point m111321a() {
        return this.f104139b;
    }

    /* renamed from: a */
    private void m111318a(Camera camera, Point point, Point point2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.f104138a == null) {
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        parameters.setPreviewSize(point.x, point.y);
        if (this.f104138a.m111268c() == 0) {
            parameters.setPictureSize(point2.x, point2.y);
        }
        if (this.f104138a.m111267b() != 1) {
            m111316a(parameters);
        }
        m111320c(parameters);
        m111319b(parameters);
        if (this.f104138a.m111270e()) {
            parameters.setRecordingHint(true);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            m111317a(parameters, true);
        }
        camera.setParameters(parameters);
    }

    /* renamed from: a */
    public static void m111317a(Camera.Parameters parameters, boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = Camera.Parameters.class.getMethod("setScanOptEnable", Boolean.TYPE);
            if (method != null) {
                method.invoke(parameters, Boolean.valueOf(z11));
                Log.i("CameraManager", "setScanOptEnable isOpt " + z11);
            }
        } catch (IllegalAccessException unused) {
            Log.e("CameraManager", "setScanOptEnable reflection IllegalAccessException");
        } catch (NoSuchMethodException unused2) {
            Log.e("CameraManager", "setScanOptEnable reflection NoSuchMethodException");
        } catch (InvocationTargetException unused3) {
            Log.e("CameraManager", "setScanOptEnable reflection InvocationTargetException");
        } catch (Exception unused4) {
            Log.e("CameraManager", "setScanOptEnable reflection Exception");
        }
    }

    /* renamed from: a */
    private Point m111314a(Camera.Parameters parameters, Point point, boolean z11) {
        List<Camera.Size> supportedPictureSizes;
        if (!z11) {
            supportedPictureSizes = parameters.getSupportedPreviewSizes();
        } else {
            supportedPictureSizes = parameters.getSupportedPictureSizes();
        }
        if (supportedPictureSizes != null && !supportedPictureSizes.isEmpty()) {
            return m111315a(supportedPictureSizes, point);
        }
        Log.e("CameraManager", "CameraConfigImpl::findCameraResolution camera not support");
        return new Point(0, 0);
    }

    /* renamed from: a */
    private Point m111315a(List<Camera.Size> list, Point point) {
        double d11 = point.x / point.y;
        int i11 = 0;
        double dAbs = Double.MAX_VALUE;
        int i12 = 0;
        for (Camera.Size size : list) {
            int i13 = size.width;
            int i14 = size.height;
            if (i13 == point.x && i14 == point.y) {
                return new Point(i13, i14);
            }
            if (i13 * i14 >= 153600.0d) {
                double d12 = (i13 / i14) - d11;
                if (Math.abs(d12) < dAbs) {
                    dAbs = Math.abs(d12);
                    i12 = i14;
                    i11 = i13;
                }
            }
        }
        return new Point(i11, i12);
    }

    /* renamed from: a */
    private void m111316a(Camera.Parameters parameters) {
        C27614e0 c27614e0 = this.f104138a;
        if (c27614e0 == null) {
            return;
        }
        String strM111271f = c27614e0.m111271f();
        if (!strM111271f.equals(C37120q0.f137322e) && !strM111271f.equals("torch")) {
            strM111271f = C37120q0.f137322e;
        }
        parameters.setFlashMode(strM111271f);
    }
}
