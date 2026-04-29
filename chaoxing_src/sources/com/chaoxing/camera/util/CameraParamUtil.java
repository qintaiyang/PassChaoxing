package com.chaoxing.camera.util;

import android.content.Context;
import android.hardware.Camera;
import android.util.Log;
import android.view.WindowManager;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CameraParamUtil {
    private static final String TAG = "JCameraView";
    private static CameraParamUtil cameraParamUtil;
    private CameraSizeComparator sizeComparator = new CameraSizeComparator();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CameraSizeComparator implements Comparator<Camera.Size> {
        private CameraSizeComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Camera.Size size, Camera.Size size2) {
            int i11 = size.width;
            int i12 = size2.width;
            if (i11 == i12) {
                return 0;
            }
            return i11 > i12 ? 1 : -1;
        }
    }

    public boolean isSupportedFocusMode(List<String> list, String str) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (str.equals(list.get(i11))) {
                Log.i(TAG, "FocusMode supported " + str);
                return true;
            }
        }
        Log.i(TAG, "FocusMode not supported " + str);
        return false;
    }

    public boolean isSupportedPictureFormats(List<Integer> list, int i11) {
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (i11 == list.get(i12).intValue()) {
                Log.i(TAG, "Formats supported " + i11);
                return true;
            }
        }
        Log.i(TAG, "Formats not supported " + i11);
        return false;
    }

    private boolean equalRate(Camera.Size size, float f11) {
        return ((double) Math.abs((((float) size.width) / ((float) size.height)) - f11)) <= 0.2d;
    }

    private Camera.Size getBestSize(List<Camera.Size> list, int i11, float f11) {
        float fAbs = 100.0f;
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            int i14 = list.get(i13).width;
            if (i14 > i11) {
                float f12 = f11 - (i14 / r3.height);
                if (Math.abs(f12) < fAbs) {
                    fAbs = Math.abs(f12);
                    i12 = i13;
                }
            }
        }
        return list.get(i12);
    }

    public static CameraParamUtil getInstance() {
        CameraParamUtil cameraParamUtil2 = cameraParamUtil;
        if (cameraParamUtil2 != null) {
            return cameraParamUtil2;
        }
        CameraParamUtil cameraParamUtil3 = new CameraParamUtil();
        cameraParamUtil = cameraParamUtil3;
        return cameraParamUtil3;
    }

    public int getCameraDisplayOrientation(Context context, int i11) {
        try {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i11, cameraInfo);
            int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
            int i12 = 0;
            if (rotation != 0) {
                if (rotation == 1) {
                    i12 = 90;
                } else if (rotation == 2) {
                    i12 = 180;
                } else if (rotation == 3) {
                    i12 = 270;
                }
            }
            return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i12) % 360)) % 360 : ((cameraInfo.orientation - i12) + 360) % 360;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 90;
        }
    }

    public Camera.Size getPictureSize(List<Camera.Size> list, int i11, float f11) {
        Collections.sort(list, this.sizeComparator);
        Iterator<Camera.Size> it = list.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Camera.Size next = it.next();
            if (next.width > i11 && equalRate(next, f11)) {
                Log.i(TAG, "MakeSure Picture :w = " + next.width + " h = " + next.height);
                break;
            }
            i12++;
        }
        return i12 == list.size() ? getBestSize(list, i11, f11) : list.get(i12);
    }

    public Camera.Size getPreviewSize(List<Camera.Size> list, int i11, float f11) {
        Collections.sort(list, this.sizeComparator);
        Iterator<Camera.Size> it = list.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Camera.Size next = it.next();
            if (next.width > i11 && equalRate(next, f11)) {
                Log.i(TAG, "MakeSure Preview :w = " + next.width + " h = " + next.height);
                break;
            }
            i12++;
        }
        return i12 == list.size() ? getBestSize(list, i11, f11) : list.get(i12);
    }

    public Camera.Size getVideoSize(List<Camera.Size> list, int i11, float f11) {
        Collections.sort(list, this.sizeComparator);
        Iterator<Camera.Size> it = list.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Camera.Size next = it.next();
            if (Math.min(next.height, next.width) >= i11 && equalRate(next, f11)) {
                Log.i(TAG, "MakeSure Picture :w = " + next.width + " h = " + next.height);
                break;
            }
            i12++;
        }
        return i12 == list.size() ? getBestSize(list, i11, f11) : list.get(i12);
    }

    private CameraParamUtil() {
    }
}
