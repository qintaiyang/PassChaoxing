package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.Quirk;
import com.landicorp.android.band.services.bean.LDDeviceOperatorMessage;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import com.panoramagl.enumerations.PLCameraParameterType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ExcludedSupportedSizesQuirk implements Quirk {
    private static final String TAG = "ExcludedSupportedSizesQuirk";

    @NonNull
    private List<Size> getHuaweiP20LiteExcludedSizes(@NonNull String str, int i11) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && (i11 == 34 || i11 == 35)) {
            arrayList.add(new Size(720, 720));
            arrayList.add(new Size(400, 400));
        }
        return arrayList;
    }

    @NonNull
    private List<Size> getOnePlus6ExcludedSizes(@NonNull String str, int i11) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i11 == 256) {
            arrayList.add(new Size(LDDeviceOperatorMessage.MSG_RESPONSE_READ_7816, 3120));
            arrayList.add(new Size(4000, 3000));
        }
        return arrayList;
    }

    @NonNull
    private List<Size> getOnePlus6TExcludedSizes(@NonNull String str, int i11) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i11 == 256) {
            arrayList.add(new Size(LDDeviceOperatorMessage.MSG_RESPONSE_READ_7816, 3120));
            arrayList.add(new Size(4000, 3000));
        }
        return arrayList;
    }

    @NonNull
    private List<Size> getSamsungJ7Api27AboveExcludedSizes(@NonNull String str, int i11) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0")) {
            if (i11 == 34) {
                arrayList.add(new Size(LDDeviceOperatorMessage.MSG_RESPONSE_GET_CONSUME_RECORD, 3096));
                arrayList.add(new Size(LDDeviceOperatorMessage.MSG_RESPONSE_GET_CONSUME_RECORD, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, PLCameraParameterType.PLCameraParameterTypeFovRange));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(1920, 1080));
                return arrayList;
            }
            if (i11 == 35) {
                arrayList.add(new Size(2048, PLCameraParameterType.PLCameraParameterTypeFovRange));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(1920, 1080));
                return arrayList;
            }
        } else if (str.equals("1") && (i11 == 34 || i11 == 35)) {
            arrayList.add(new Size(2576, 1932));
            arrayList.add(new Size(2560, 1440));
            arrayList.add(new Size(1920, 1920));
            arrayList.add(new Size(2048, PLCameraParameterType.PLCameraParameterTypeFovRange));
            arrayList.add(new Size(2048, 1152));
            arrayList.add(new Size(1920, 1080));
        }
        return arrayList;
    }

    @NonNull
    private List<Size> getSamsungJ7PrimeApi27AboveExcludedSizes(@NonNull String str, int i11) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0")) {
            if (i11 == 34) {
                arrayList.add(new Size(LDDeviceOperatorMessage.MSG_RESPONSE_GET_CONSUME_RECORD, 3096));
                arrayList.add(new Size(LDDeviceOperatorMessage.MSG_RESPONSE_GET_CONSUME_RECORD, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, PLCameraParameterType.PLCameraParameterTypeFovRange));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(1920, 1080));
                return arrayList;
            }
            if (i11 == 35) {
                arrayList.add(new Size(LDDeviceOperatorMessage.MSG_RESPONSE_GET_CONSUME_RECORD, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, PLCameraParameterType.PLCameraParameterTypeFovRange));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(1920, 1080));
                return arrayList;
            }
        } else if (str.equals("1") && (i11 == 34 || i11 == 35)) {
            arrayList.add(new Size(3264, 2448));
            arrayList.add(new Size(3264, 1836));
            arrayList.add(new Size(2448, 2448));
            arrayList.add(new Size(1920, 1920));
            arrayList.add(new Size(2048, PLCameraParameterType.PLCameraParameterTypeFovRange));
            arrayList.add(new Size(2048, 1152));
            arrayList.add(new Size(1920, 1080));
        }
        return arrayList;
    }

    private static boolean isHuaweiP20Lite() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "HWANE".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean isOnePlus6() {
        return AndroidReferenceMatchers.ONE_PLUS.equalsIgnoreCase(Build.BRAND) && "OnePlus6".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean isOnePlus6T() {
        return AndroidReferenceMatchers.ONE_PLUS.equalsIgnoreCase(Build.BRAND) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean isSamsungJ7Api27Above() {
        String str = Build.BRAND;
        Locale locale = Locale.US;
        return "SAMSUNG".equalsIgnoreCase(str.toUpperCase(locale)) && "J7XELTE".equalsIgnoreCase(Build.DEVICE.toUpperCase(locale)) && Build.VERSION.SDK_INT >= 27;
    }

    private static boolean isSamsungJ7PrimeApi27Above() {
        String str = Build.BRAND;
        Locale locale = Locale.US;
        return "SAMSUNG".equalsIgnoreCase(str.toUpperCase(locale)) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE.toUpperCase(locale)) && Build.VERSION.SDK_INT >= 27;
    }

    public static boolean load() {
        if (!isOnePlus6() && !isOnePlus6T() && !isHuaweiP20Lite() && !isSamsungJ7PrimeApi27Above() && !isSamsungJ7Api27Above()) {
            return false;
        }
        return true;
    }

    @NonNull
    public List<Size> getExcludedSizes(@NonNull String str, int i11) {
        if (isOnePlus6()) {
            return getOnePlus6ExcludedSizes(str, i11);
        }
        if (isOnePlus6T()) {
            return getOnePlus6TExcludedSizes(str, i11);
        }
        if (isHuaweiP20Lite()) {
            return getHuaweiP20LiteExcludedSizes(str, i11);
        }
        if (isSamsungJ7PrimeApi27Above()) {
            return getSamsungJ7PrimeApi27AboveExcludedSizes(str, i11);
        }
        if (isSamsungJ7Api27Above()) {
            return getSamsungJ7Api27AboveExcludedSizes(str, i11);
        }
        Logger.m1216w(TAG, "Cannot retrieve list of supported sizes to exclude on this device.");
        return Collections.EMPTY_LIST;
    }
}
