package com.rkcloud.rtcengine.device.media.video;

import a10.C0053b;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import c50.C3132g;
import com.rkcloud.data.VideoResolution;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import l00.C37291c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29947d {

    /* renamed from: a */
    public static final C29947d f113720a = new C29947d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.d$a */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C3132g.m5184l(Integer.valueOf(((C0053b) obj).m150f()), Integer.valueOf(((C0053b) obj2).m150f()));
        }
    }

    /* renamed from: c */
    public static final C29945c m121332c(Context context) throws CameraAccessException {
        C35645f0.m144276p(context, "context");
        C29945c c29945c = new C29945c(null, null, 3, null);
        Object systemService = context.getSystemService("camera");
        C35645f0.m144274n(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraManager cameraManager = (CameraManager) systemService;
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            C35645f0.m144275o(cameraIdList, "getCameraIdList(...)");
            int length = cameraIdList.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                String str = cameraIdList[i11];
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                C35645f0.m144275o(cameraCharacteristics, "getCameraCharacteristics(...)");
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                if (num != null && num.intValue() == 1) {
                    C35645f0.m144273m(str);
                    c29945c = C29945c.m121328a(c29945c, null, str, 1, null);
                    break;
                }
                i11++;
            }
            for (String str2 : cameraIdList) {
                CameraCharacteristics cameraCharacteristics2 = cameraManager.getCameraCharacteristics(str2);
                C35645f0.m144275o(cameraCharacteristics2, "getCameraCharacteristics(...)");
                Integer num2 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.LENS_FACING);
                if (num2 != null && num2.intValue() == 0) {
                    C35645f0.m144273m(str2);
                    return C29945c.m121328a(c29945c, str2, null, 2, null);
                }
            }
            return c29945c;
        } catch (CameraAccessException e11) {
            C37291c.m153263e("CameraUtils", "getCameraPair: ", e11);
            return c29945c;
        }
    }

    /* renamed from: a */
    public final C0053b m121333a(Context context, String cameraId, C0053b size) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(cameraId, "cameraId");
        C35645f0.m144276p(size, "size");
        Object systemService = context.getSystemService("camera");
        C35645f0.m144274n(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        try {
            return m121334b(m121335d(((CameraManager) systemService).getCameraCharacteristics(cameraId)), size);
        } catch (CameraAccessException e11) {
            C37291c.m153263e("CameraUtils", "findCaptureFormat: ", e11);
            return null;
        }
    }

    /* renamed from: d */
    public final List m121335d(CameraCharacteristics cameraCharacteristics) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        C35645f0.m144273m(streamConfigurationMap);
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
        C35645f0.m144273m(outputSizes);
        if (outputSizes.length == 0) {
            return C35381h0.m142535J();
        }
        List listM121337f = m121337f(outputSizes);
        C37291c.m153262d("CameraUtils", "getSupportedSizes allSize: " + listM121337f);
        List<C0053b> listM121336e = m121336e(listM121337f);
        C37291c.m153262d("CameraUtils", "getSupportedSizes SimulcastSize: " + listM121336e);
        if (Build.VERSION.SDK_INT >= 22 || num == null || num.intValue() != 2) {
            return listM121336e;
        }
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        ArrayList arrayList = new ArrayList();
        for (C0053b c0053b : listM121336e) {
            if (rect != null && rect.width() * c0053b.m149e() == rect.height() * c0053b.m150f()) {
                arrayList.add(c0053b);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public final List m121337f(Size[] sizeArr) {
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            arrayList.add(new C0053b(size.getWidth(), size.getHeight()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public final C0053b m121334b(List list, C0053b c0053b) {
        if (list.isEmpty()) {
            return null;
        }
        if (list.contains(c0053b)) {
            return c0053b;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0053b c0053b2 = (C0053b) it.next();
            if (c0053b2.m150f() * c0053b2.m149e() >= c0053b.m150f() * c0053b.m149e()) {
                return c0053b2;
            }
        }
        return (C0053b) C35411r0.m143385u3(list);
    }

    /* renamed from: e */
    public final List m121336e(List list) {
        C0053b[] allSize = VideoResolution.getAllSize();
        Log.d("CameraUtils", "getSimulcastSize: " + allSize.length);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C0053b) obj).m150f() % 320 == 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            C0053b c0053b = (C0053b) obj2;
            if (c0053b.m149e() % (c0053b.m150f() / 320) == 0) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            C35645f0.m144273m(allSize);
            if (C35340a0.m140778B8(allSize, (C0053b) obj3)) {
                arrayList3.add(obj3);
            }
        }
        return C35411r0.m143409z5(arrayList3, new a());
    }
}
