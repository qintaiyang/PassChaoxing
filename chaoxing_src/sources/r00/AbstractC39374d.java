package r00;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r00.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC39374d {
    /* renamed from: a */
    public static File m160147a(Context context, String str) {
        return new File(m160152f(context, str), CrashHianalyticsData.EVENT_ID_CRASH);
    }

    /* renamed from: b */
    public static String m160148b() {
        return m160150d("hw_sc.build.platform.version", "");
    }

    /* renamed from: d */
    public static String m160150d(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getDeclaredMethod(C40592d.f148095f, String.class).invoke(cls, str);
        } catch (Throwable unused) {
        }
        return TextUtils.isEmpty(str3) ? str2 : str3;
    }

    /* renamed from: g */
    public static String m160153g(Context context) throws CameraAccessException {
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        try {
            for (String str : cameraManager.getCameraIdList()) {
                Integer num = (Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
                if (num != null) {
                    if (num.intValue() == 0) {
                        arrayList.add(str);
                    } else if (num.intValue() == 1) {
                        arrayList2.add(str);
                    } else if (num.intValue() == 2) {
                        arrayList3.add(str);
                    }
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("CameraIds{");
            if (arrayList.size() > 0) {
                stringBuffer.append("front[");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    stringBuffer.append((String) it.next());
                    stringBuffer.append(",");
                }
                stringBuffer.deleteCharAt(stringBuffer.length() - 1).append("],");
            }
            if (arrayList2.size() > 0) {
                stringBuffer.append(" back[");
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    stringBuffer.append((String) it2.next());
                    stringBuffer.append(",");
                }
                stringBuffer.deleteCharAt(stringBuffer.length() - 1).append("],");
            }
            if (arrayList3.size() > 0) {
                stringBuffer.append(" external[");
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    stringBuffer.append((String) it3.next());
                    stringBuffer.append(",");
                }
                stringBuffer.deleteCharAt(stringBuffer.length() - 1).append("],");
            }
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static boolean m160154h() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return "Harmony".equalsIgnoreCase(cls.getMethod("getOsBrand", null).invoke(cls, null).toString());
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static String m160149c(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
    }

    /* renamed from: e */
    public static boolean m160151e(AudioDeviceInfo audioDeviceInfo) {
        int type = audioDeviceInfo.getType();
        if (Build.VERSION.SDK_INT >= 31) {
            if (8 == type || 7 == type || 26 == type || 27 == type) {
                return true;
            }
            return false;
        }
        if (8 == type || 7 == type) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public static File m160152f(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return context.getExternalFilesDir("rkSdkLog");
        }
        return new File(str, "rkSdkLog");
    }

    /* renamed from: i */
    public static boolean m160155i(AudioDeviceInfo audioDeviceInfo) {
        int type = audioDeviceInfo.getType();
        if (Build.VERSION.SDK_INT >= 26) {
            if (3 == type || 4 == type || 11 == type || 22 == type) {
                return true;
            }
            return false;
        }
        if (3 == type || 4 == type || 11 == type) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public static Point m160156j(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            point.x = bounds.width();
            point.y = bounds.height();
            return point;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        point.x = displayMetrics.widthPixels;
        point.y = displayMetrics.heightPixels;
        return point;
    }

    /* renamed from: k */
    public static String m160157k(Context context) throws CameraAccessException {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        Point pointM160156j = m160156j(context);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("android_id=");
        stringBuffer.append(m160149c(context));
        if (m160154h()) {
            stringBuffer.append(", 操作系统=");
            stringBuffer.append("HarmonyOs ");
            stringBuffer.append(m160148b());
        }
        stringBuffer.append(", 处理器=");
        stringBuffer.append(Build.HARDWARE);
        stringBuffer.append(", 系统版本=");
        stringBuffer.append(Build.VERSION.RELEASE);
        stringBuffer.append(", 系统SDK版本值=");
        stringBuffer.append(Build.VERSION.SDK);
        stringBuffer.append(", 系统的API级别=");
        stringBuffer.append(Build.VERSION.SDK_INT);
        stringBuffer.append(", 设备品牌=");
        stringBuffer.append(Build.BRAND);
        stringBuffer.append(", 手机型号=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append(", 设备版本号=");
        stringBuffer.append(Build.ID);
        stringBuffer.append(", 设备制造商=");
        stringBuffer.append(Build.MANUFACTURER);
        String strM160153g = m160153g(context);
        if (strM160153g != null) {
            stringBuffer.append(", 摄像头信息=");
            stringBuffer.append(strM160153g);
        }
        stringBuffer.append(", 屏幕密度(像素比例)=");
        stringBuffer.append(displayMetrics.density);
        stringBuffer.append(", 屏幕密度(每寸像素)=");
        stringBuffer.append(displayMetrics.densityDpi);
        stringBuffer.append(", 屏幕尺寸 w x h =");
        stringBuffer.append(pointM160156j.x);
        stringBuffer.append(" x ");
        stringBuffer.append(pointM160156j.y);
        return stringBuffer.toString();
    }

    /* renamed from: l */
    public static boolean m160158l(Context context) {
        PackageManager packageManager = context.getPackageManager();
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (Build.VERSION.SDK_INT >= 23 && packageManager.hasSystemFeature("android.hardware.audio.output")) {
            for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(2)) {
                if (m160155i(audioDeviceInfo)) {
                    return true;
                }
            }
            return false;
        }
        return audioManager.isWiredHeadsetOn();
    }
}
