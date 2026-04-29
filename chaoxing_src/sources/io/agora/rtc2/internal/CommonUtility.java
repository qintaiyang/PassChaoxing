package io.agora.rtc2.internal;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.telephony.CellSignalStrength;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.manager.C5552f;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.ThreadUtils;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import uz.C40592d;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CommonUtility {
    private static final String LENGTH_SEPARATOR_CHARACTER = "agora_length_&&_";
    private static final String OFFSET_SEPARATOR_CHARACTER = "agora_offset_&&_";
    public static final String PREFIX_ASSETS = "/assets/";
    public static final String PREFIX_URI = "content://";
    private static final String TAG = "CommonUtility";
    static final int UNKNOWN_BATTERY_PERCENTAGE = 255;
    private static final String URI_PROTOCOL_HEAD = "/proc/";
    private static boolean ignoreMonitor;
    private static Handler mProcessInfoHandler;
    private int mCheckTimerCount;
    private final WeakReference<Context> mContext;
    private String mExtraConnectivityFilterActionForTesting;
    private final Handler mHandler;
    private Listener mListener;
    private long mNativeHandle;
    private final ThreadUtils.ThreadChecker mThreadChecker;
    private ConnectivityManager.NetworkCallback mobileNetworkCallback = null;
    private volatile int mBatteryPercentage = 255;
    private boolean mDisposed = false;
    private AgoraPhoneStateListener mPhoneStateListener = null;
    private boolean mPhoneListenerRegistered = false;
    private final int PHONE_STATE_PERMISSION_TIMEOUT_MS = 2000;
    private final int PHONE_STATE_PERMISSION_CHECK_MAX_CNT = 15;
    private final int WARN_ADM_REG_PHONE_LISTENNER_FAILED = 1060;
    private ConnectionChangeBroadcastReceiver mConnectionBroadcastReceiver = null;
    private PowerChangeReceiver mPowerChangeReceiver = null;
    private ProcessLifecycleOwner mProcessLifecycleOwner = null;
    private OrientationEventListener mOrientationListener = null;
    private int mLastOrientation = -1;
    private final Runnable checkPermissionRunnable = new Runnable() { // from class: io.agora.rtc2.internal.CommonUtility.2
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Logging.m137354d(CommonUtility.TAG, "timer retry left : " + CommonUtility.this.mCheckTimerCount);
            if (CommonUtility.access$010(CommonUtility.this) < 0) {
                CommonUtility.this.cancelTimer();
                CommonUtility.this.nativeNotifyCommonUtilityEvent(1060);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                if (!CommonUtility.this.registerPhoneStateListener()) {
                    CommonUtility.this.startTimer();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    };

    public static class AgoraPhoneStateListener extends PhoneStateListener {
        private final WeakReference<CommonUtility> mCommonUtilityRef;
        private final WeakReference<Handler> mHandlerRef;
        private SignalStrength mSignalStrength;
        private volatile boolean phoneStatusNeedResume = false;

        private int invokeMethod(String methodName) {
            try {
                SignalStrength signalStrength = this.mSignalStrength;
                if (signalStrength != null) {
                    return ((Integer) signalStrength.getClass().getDeclaredMethod(methodName, null).invoke(this.mSignalStrength, null)).intValue();
                }
                return 0;
            } catch (Exception unused) {
                return 0;
            }
        }

        @RequiresApi(26)
        public void fillCellInfoHighLevel(@NonNull MediaNetworkInfo cellInfo) throws NoSuchMethodException, SecurityException {
            SignalStrength signalStrength = this.mSignalStrength;
            if (signalStrength != null) {
                try {
                    Method declaredMethod = signalStrength.getClass().getDeclaredMethod("getCellSignalStrengths", null);
                    if (declaredMethod != null) {
                        fillCellInfoByNetworkType((List) declaredMethod.invoke(this.mSignalStrength, null), cellInfo);
                    }
                } catch (Exception unused) {
                    Logging.m137357e(CommonUtility.TAG, "fillCellInfoHighLevel getDeclareMethod:getCellSignalStrengths failed! ");
                    fillCellInfoLowLevel(cellInfo);
                }
            }
        }

        public void fillCellInfoIfPossible(Context context, MediaNetworkInfo cellInfo) throws NoSuchMethodException, SecurityException {
            if (Build.VERSION.SDK_INT <= 28) {
                fillCellInfoLowLevel(cellInfo);
            } else {
                fillCellInfoHighLevel(cellInfo);
            }
        }

        public int getAsuLevel() {
            return invokeMethod("getAsuLevel");
        }

        public int getLevel() {
            return invokeMethod("getLevel");
        }

        public int getRssi() {
            return invokeMethod("getDbm");
        }

        public AgoraPhoneStateListener(CommonUtility commonUtility, Handler handler) {
            this.mCommonUtilityRef = new WeakReference<>(commonUtility);
            this.mHandlerRef = new WeakReference<>(handler);
        }

        @RequiresApi(26)
        public void fillCellInfoByNetworkType(@NonNull List<CellSignalStrength> cellInfoList, @NonNull MediaNetworkInfo cellInfo) {
            for (CellSignalStrength cellSignalStrength : cellInfoList) {
                if (cellSignalStrength instanceof CellSignalStrengthLte) {
                    CellSignalStrengthLte cellSignalStrengthLte = (CellSignalStrengthLte) cellSignalStrength;
                    cellInfo.rssi = cellSignalStrengthLte.getDbm();
                    cellInfo.signalLevel = cellSignalStrengthLte.getLevel();
                    cellInfo.snr = cellSignalStrengthLte.getRssnr();
                    return;
                }
                if ((cellSignalStrength instanceof CellSignalStrengthGsm) || (cellSignalStrength instanceof CellSignalStrengthCdma) || (cellSignalStrength instanceof CellSignalStrengthWcdma)) {
                    cellInfo.rssi = cellSignalStrength.getDbm();
                    cellInfo.signalLevel = cellSignalStrength.getLevel();
                    return;
                }
            }
        }

        public void fillCellInfoLowLevel(@NonNull MediaNetworkInfo cellInfo) {
            cellInfo.rssi = getRssi();
            cellInfo.signalLevel = getLevel();
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int state, String incomingNumber) {
            super.onCallStateChanged(state, incomingNumber);
            final CommonUtility commonUtility = this.mCommonUtilityRef.get();
            Handler handler = this.mHandlerRef.get();
            if (commonUtility != null && handler != null) {
                if (state == 0) {
                    if (this.phoneStatusNeedResume) {
                        this.phoneStatusNeedResume = false;
                        Logging.m137360i(CommonUtility.TAG, "system phone call end delay 1000ms");
                        handler.postDelayed(new Runnable() { // from class: io.agora.rtc2.internal.CommonUtility.AgoraPhoneStateListener.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                commonUtility.onAudioRoutingPhoneChanged(true, 22, 0);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }, 1000L);
                        return;
                    }
                    return;
                }
                if (state == 1) {
                    Logging.m137360i(CommonUtility.TAG, "system phone call ring");
                    this.phoneStatusNeedResume = true;
                    commonUtility.onAudioRoutingPhoneChanged(false, 22, 1);
                } else if (state == 2) {
                    Logging.m137360i(CommonUtility.TAG, "system phone call start");
                    this.phoneStatusNeedResume = true;
                    commonUtility.onAudioRoutingPhoneChanged(false, 22, 2);
                }
            }
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            super.onSignalStrengthsChanged(signalStrength);
            this.mSignalStrength = signalStrength;
        }
    }

    public static class AndroidContextInfo {
        public String configDir;
        public String dataDir;
        public String device;
        public String deviceInfo;
        public String manufacturer;
        public String pkgName;
        public String pluginDir;
        public String systemInfo;

        @CalledByNative("AndroidContextInfo")
        public String getConfigDir() {
            return this.configDir;
        }

        @CalledByNative("AndroidContextInfo")
        public String getDataDir() {
            return this.dataDir;
        }

        @CalledByNative("AndroidContextInfo")
        public String getDevice() {
            return this.device;
        }

        @CalledByNative("AndroidContextInfo")
        public String getDeviceInfo() {
            return this.deviceInfo;
        }

        @CalledByNative("AndroidContextInfo")
        public String getManufacturer() {
            return this.manufacturer;
        }

        @CalledByNative("AndroidContextInfo")
        public String getPkgName() {
            return this.pkgName;
        }

        @CalledByNative("AndroidContextInfo")
        public String getPluginDir() {
            return this.pluginDir;
        }

        @CalledByNative("AndroidContextInfo")
        public String getSystemInfo() {
            return this.systemInfo;
        }
    }

    public interface Listener {
        void onAudioRoutingPhoneChanged(boolean enableAudio, int event, int arg);

        void onDispose();

        void onForegroundChanged(boolean isForeground);

        void onNetworkChange(MediaNetworkInfo networkInfo);
    }

    public static class MediaNetworkInfo {
        String localIp4 = "";
        String gatewayIp4 = "";
        String localIp6 = "";
        String gatewayIp6 = "";
        int networkType = -1;
        int networkSubtype = -1;
        int signalLevel = 0;
        int rssi = 0;
        int snr = -100;
        ArrayList<String> dnsList = null;
        int linkspeed = 0;
        int frequency = 0;
        ArrayList<String> ifconfigs = null;

        @CalledByNative("MediaNetworkInfo")
        public int getAsu() {
            return this.snr;
        }

        @CalledByNative("MediaNetworkInfo")
        public ArrayList<String> getDnsList() {
            return this.dnsList;
        }

        @CalledByNative("MediaNetworkInfo")
        public int getFrequency() {
            return this.frequency;
        }

        @CalledByNative("MediaNetworkInfo")
        public String getGatewayIp4() {
            return this.gatewayIp4;
        }

        @CalledByNative("MediaNetworkInfo")
        public String getGatewayIp6() {
            return this.gatewayIp6;
        }

        @CalledByNative("MediaNetworkInfo")
        public int getLinkspeed() {
            return this.linkspeed;
        }

        @CalledByNative("MediaNetworkInfo")
        public String getLocalIp4() {
            return this.localIp4;
        }

        @CalledByNative("MediaNetworkInfo")
        public String getLocalIp6() {
            return this.localIp6;
        }

        @CalledByNative("MediaNetworkInfo")
        public int getNetworkSubtype() {
            return this.networkSubtype;
        }

        @CalledByNative("MediaNetworkInfo")
        public int getNetworkType() {
            return this.networkType;
        }

        @CalledByNative("MediaNetworkInfo")
        public int getRssi() {
            return this.rssi;
        }

        @CalledByNative("MediaNetworkInfo")
        public int getSignalLevel() {
            return this.signalLevel;
        }

        @CalledByNative("MediaNetworkInfo")
        public ArrayList<String> getVpnIfconfigs() {
            return this.ifconfigs;
        }
    }

    public static boolean checkAccessNetworkState(Context context) {
        return context != null && context.checkPermission(C5552f.f16373b, Process.myPid(), Process.myUid()) == 0;
    }

    public static boolean checkAccessWifiState(Context context) {
        return context != null && context.checkPermission("android.permission.ACCESS_WIFI_STATE", Process.myPid(), Process.myUid()) == 0;
    }

    public static String getAssetsFilePath(Context context, String str) throws Throwable {
        String str2;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        int fd2;
        AssetFileDescriptor assetFileDescriptor = null;
        String str3 = null;
        assetFileDescriptor = null;
        if (context == null || TextUtils.isEmpty(str)) {
            Logging.m137356e("getAssetsFilePath failed for init error");
            return null;
        }
        try {
            try {
                assetFileDescriptorOpenFd = context.getAssets().openFd(str.substring(str.indexOf("/assets/") + 8));
            } catch (Exception e11) {
                e = e11;
                str2 = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fd2 = ParcelFileDescriptor.dup(assetFileDescriptorOpenFd.getFileDescriptor()).getFd();
        } catch (Exception e12) {
            e = e12;
            String str4 = str3;
            assetFileDescriptor = assetFileDescriptorOpenFd;
            str2 = str4;
            e.printStackTrace();
            if (assetFileDescriptor != null) {
                try {
                    assetFileDescriptor.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            str3 = str2;
            Logging.m137359i("getAssetsFilePath is: " + str3);
            return str3;
        } catch (Throwable th3) {
            th = th3;
            assetFileDescriptor = assetFileDescriptorOpenFd;
            if (assetFileDescriptor != null) {
                try {
                    assetFileDescriptor.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            throw th;
        }
        if (fd2 < 0) {
            try {
                assetFileDescriptorOpenFd.close();
                return null;
            } catch (IOException e15) {
                e15.printStackTrace();
                return null;
            }
        }
        str3 = "/assets/" + fd2 + OFFSET_SEPARATOR_CHARACTER + assetFileDescriptorOpenFd.getStartOffset() + LENGTH_SEPARATOR_CHARACTER + assetFileDescriptorOpenFd.getDeclaredLength();
        Logging.m137359i("getAssetsFilePath for init offset:" + assetFileDescriptorOpenFd.getStartOffset() + "," + assetFileDescriptorOpenFd.getDeclaredLength());
        try {
            assetFileDescriptorOpenFd.close();
        } catch (IOException e16) {
            e16.printStackTrace();
        }
        Logging.m137359i("getAssetsFilePath is: " + str3);
        return str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getContentFilePath(Context context, Uri uri) throws Throwable {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        int fd2;
        AssetFileDescriptor assetFileDescriptor = null;
        if (context == null || uri == null) {
            Logging.m137356e("getContentFilePath failed for init error");
            return null;
        }
        try {
            assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
            try {
                try {
                    fd2 = ParcelFileDescriptor.dup(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor()).getFd();
                    try {
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        try {
                            assetFileDescriptorOpenAssetFileDescriptor.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    fd2 = -1;
                    if (fd2 >= 0) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                assetFileDescriptor = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptor != null) {
                    try {
                        assetFileDescriptor.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e15) {
            e = e15;
            assetFileDescriptorOpenAssetFileDescriptor = null;
        } catch (Throwable th3) {
            th = th3;
            if (assetFileDescriptor != null) {
            }
            throw th;
        }
        if (fd2 >= 0) {
            return null;
        }
        String str = URI_PROTOCOL_HEAD + Process.myPid() + "/fd/" + fd2;
        Logging.m137359i("getContentFilePath is: " + str);
        return str;
    }

    private native void nativeAudioRoutingPhoneChanged(boolean enableAudio, int event, int arg);

    private native void nativeNotifyAddressBound(String addr);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeNotifyCommonUtilityEvent(int event);

    private native void nativeNotifyForegroundChanged(boolean isForeground);

    private native void nativeNotifyGravityOriChange(int mOrientation);

    private native void nativeNotifyNetworkChange(MediaNetworkInfo networkInfo);

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012 A[PHI: r1
  0x0012: PHI (r1v1 int) = (r1v0 int), (r1v2 int), (r1v3 int) binds: [B:10:0x0010, B:24:0x0033, B:17:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int checkOrientation(int orientation) {
        if (orientation == -1) {
            return -1;
        }
        if (orientation > 340 || orientation < 20) {
            int i11 = 270;
            if (this.mLastOrientation != 270) {
                this.mLastOrientation = i11;
                nativeNotifyGravityOriChange(i11);
            } else if (orientation <= 70 || orientation >= 110) {
                if (orientation > 160 && orientation < 200) {
                    i11 = 90;
                    if (this.mLastOrientation != 90) {
                    }
                }
                if (orientation > 250 && orientation < 290 && this.mLastOrientation != 0) {
                    this.mLastOrientation = 0;
                    nativeNotifyGravityOriChange(0);
                }
            } else {
                i11 = 180;
                if (this.mLastOrientation != 180) {
                }
            }
        }
        return this.mLastOrientation;
    }

    @CalledByNative
    public MediaNetworkInfo getNetworkInfo() {
        Context context = this.mContext.get();
        if (context != null) {
            return getNetworkInfo(context);
        }
        return null;
    }

    public static /* synthetic */ int access$010(CommonUtility commonUtility) {
        int i11 = commonUtility.mCheckTimerCount;
        commonUtility.mCheckTimerCount = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelTimer() {
        Logging.m137354d(TAG, "cancel check timer");
        this.mHandler.removeCallbacks(this.checkPermissionRunnable);
    }

    @CalledByNative
    public static int getAndroidVersion() {
        return Build.VERSION.SDK_INT;
    }

    private static String getAppPrivateStorageDir(Context context) {
        File externalFilesDir;
        return (!"mounted".equals(Environment.getExternalStorageState()) || (externalFilesDir = context.getExternalFilesDir(null)) == null) ? context.getFilesDir().getAbsolutePath() : externalFilesDir.getAbsolutePath();
    }

    @CalledByNative
    public static AndroidContextInfo getContextInfo(Context context) {
        if (context == null) {
            Logging.m137362w(TAG, "fail to getContextInfo, context null");
            return null;
        }
        AndroidContextInfo androidContextInfo = new AndroidContextInfo();
        androidContextInfo.device = DeviceUtils.getDeviceId();
        androidContextInfo.configDir = getAppPrivateStorageDir(context);
        androidContextInfo.dataDir = context.getCacheDir().getAbsolutePath();
        androidContextInfo.pluginDir = context.getApplicationInfo().nativeLibraryDir;
        androidContextInfo.deviceInfo = DeviceUtils.getDeviceInfo();
        androidContextInfo.systemInfo = DeviceUtils.getSystemInfo();
        androidContextInfo.manufacturer = DeviceUtils.getManufacturer();
        androidContextInfo.pkgName = context.getPackageName();
        return androidContextInfo;
    }

    private static String getIpAddressByType(InetAddress addr, boolean is_ipv4, StringBuilder first_local_ip) {
        if (is_ipv4 && (addr instanceof Inet4Address)) {
            String publicIpAddress = getPublicIpAddress(addr);
            if (!TextUtils.isEmpty(publicIpAddress) && first_local_ip.length() == 0) {
                first_local_ip.append(publicIpAddress);
            }
            return publicIpAddress;
        }
        if (is_ipv4 || !(addr instanceof Inet6Address)) {
            return null;
        }
        String publicIpAddress2 = getPublicIpAddress(addr);
        if (!TextUtils.isEmpty(publicIpAddress2) && first_local_ip.length() == 0) {
            first_local_ip.append(publicIpAddress2);
        }
        return publicIpAddress2;
    }

    private MediaNetworkInfo getNetworkInfo(Context context) throws NoSuchMethodException, SecurityException {
        StringBuilder sb2;
        String str;
        MediaNetworkInfo mediaNetworkInfo = new MediaNetworkInfo();
        if (!checkAccessNetworkState(context)) {
            Logging.m137362w(TAG, "fail to getNetworkInfo, permission ACCESS_NETWORK_STATE not granted");
            return mediaNetworkInfo;
        }
        String localHost = getLocalHost(true);
        if (!TextUtils.isEmpty(localHost)) {
            mediaNetworkInfo.localIp4 = localHost;
        }
        String localHost2 = getLocalHost(false);
        if (!TextUtils.isEmpty(localHost2)) {
            mediaNetworkInfo.localIp6 = localHost2;
        }
        NetworkInfo networkInfo = Connectivity.getNetworkInfo(context);
        mediaNetworkInfo.networkType = Connectivity.getNetworkType(networkInfo);
        if (networkInfo != null) {
            mediaNetworkInfo.networkSubtype = networkInfo.getSubtype();
        }
        mediaNetworkInfo.dnsList = Connectivity.getDnsList();
        if (mediaNetworkInfo.networkType != 2) {
            AgoraPhoneStateListener agoraPhoneStateListener = this.mPhoneStateListener;
            if (agoraPhoneStateListener != null) {
                agoraPhoneStateListener.fillCellInfoIfPossible(context, mediaNetworkInfo);
                sb2 = new StringBuilder();
                str = "networkType from Phone State Listener， rssi = ";
            }
            mediaNetworkInfo.ifconfigs = getVpnIfconfigs();
            return mediaNetworkInfo;
        }
        fillWifiInfoIfPossible(context, mediaNetworkInfo);
        sb2 = new StringBuilder();
        str = "networkType from WIFI, rssi = ";
        sb2.append(str);
        sb2.append(mediaNetworkInfo.rssi);
        sb2.append(" level = ");
        sb2.append(mediaNetworkInfo.signalLevel);
        Logging.m137354d(TAG, sb2.toString());
        mediaNetworkInfo.ifconfigs = getVpnIfconfigs();
        return mediaNetworkInfo;
    }

    private static String getSystemProperty(String name) throws Exception {
        Class<?> cls = Class.forName("android.os.SystemProperties");
        return (String) cls.getMethod(C40592d.f148095f, String.class).invoke(cls, name);
    }

    private static InetAddress intToInetAddress(int hostAddress) {
        try {
            return InetAddress.getByAddress(new byte[]{(byte) (hostAddress & 255), (byte) ((hostAddress >> 8) & 255), (byte) ((hostAddress >> 16) & 255), (byte) ((hostAddress >> 24) & 255)});
        } catch (UnknownHostException unused) {
            return null;
        }
    }

    @CalledByNative
    public static boolean isAppInForeground() {
        final ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        Runnable runnable = new Runnable() { // from class: io.agora.rtc2.internal.CommonUtility.8
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                } catch (Exception e11) {
                    Logging.m137358e(CommonUtility.TAG, "get App InForeground state failed.", e11);
                }
                countDownLatch.countDown();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        if (mProcessInfoHandler == null) {
            HandlerThread handlerThread = new HandlerThread("processInfo");
            handlerThread.start();
            mProcessInfoHandler = new Handler(handlerThread.getLooper());
        }
        mProcessInfoHandler.post(runnable);
        if (ThreadUtils.awaitUninterruptibly(countDownLatch, 100L)) {
            int i11 = runningAppProcessInfo.importance;
            return i11 == 100 || i11 == 200;
        }
        Logging.m137357e(TAG, "get App InForeground state timeout.");
        mProcessInfoHandler.removeCallbacksAndMessages(null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    @CalledByNative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isSimulator() {
        String str;
        boolean zContains;
        int i11;
        try {
            str = Build.MANUFACTURER;
        } catch (Exception unused) {
            str = "";
        }
        try {
            zContains = str.toLowerCase().contains("netease");
            try {
                Logging.m137360i(TAG, "manufacturer = " + str);
                i11 = zContains;
            } catch (Exception unused2) {
                Logging.m137357e(TAG, "get manufacturer info fail.");
                i11 = zContains;
                int i12 = i11;
                if (isSimulatorProperty()) {
                }
                if (Build.VERSION.SDK_INT > 28) {
                }
                return false;
            }
        } catch (Exception unused3) {
            zContains = false;
            Logging.m137357e(TAG, "get manufacturer info fail.");
            i11 = zContains;
            int i122 = i11;
            if (isSimulatorProperty()) {
            }
            if (Build.VERSION.SDK_INT > 28) {
            }
            return false;
        }
        int i1222 = i11;
        if (isSimulatorProperty()) {
            i1222 = i11 + 1;
        }
        if (Build.VERSION.SDK_INT > 28) {
            if ((!"nokia".equalsIgnoreCase(str) || (!"Nokia_N1".equalsIgnoreCase(Build.DEVICE) && !"N1".equalsIgnoreCase(Build.MODEL))) && i1222 > 0 && !str.toLowerCase().contains("welldo")) {
                return true;
            }
        } else if (("".toLowerCase().equals("unknown") || i1222 > 0) && !str.toLowerCase().contains("welldo")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|78|3|(10:76|5|(0)(1:10)|82|11|(3:80|13|(2:15|(1:17)))(0)|20|(4:(1:27)|70|28|(3:68|30|(5:32|(1:34)|66|37|(3:64|39|(5:41|(1:43)|74|46|(3:72|48|(1:50))(0))(0))(0))(0))(0))(1:53)|54|(1:84)(1:57))|7|82|11|(0)(0)|20|(0)(0)|54|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        r8 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0139 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0036 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean isSimulatorProperty() {
        String systemProperty;
        int i11;
        String property;
        String systemProperty2;
        String systemProperty3;
        String systemProperty4;
        String str = Build.MANUFACTURER;
        try {
            systemProperty = getSystemProperty("ro.hardware");
        } catch (Exception unused) {
            systemProperty = "";
        }
        if (systemProperty != null) {
            try {
            } catch (Exception unused2) {
                Logging.m137357e(TAG, "get property hardware fail.");
                i11 = 0;
                property = System.getProperty("os.arch");
                if (property != null) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                Logging.m137360i(TAG, "suspectCount = " + i11 + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty2 + ", productBoard = " + systemProperty3 + ", boardPlatform = " + systemProperty4 + ", manufacturer = " + str);
                if (i11 > 0) {
                }
            }
            if (!systemProperty.toLowerCase().equals("intel")) {
                i11 = 0;
            }
            property = System.getProperty("os.arch");
            if (property != null) {
                try {
                    if (property.toLowerCase().equals("i686")) {
                        if (!str.toLowerCase().contains("asus")) {
                            i11++;
                        }
                    }
                } catch (Exception unused3) {
                    Logging.m137357e(TAG, "get property arch fail.");
                    if (Build.VERSION.SDK_INT <= 28) {
                    }
                    Logging.m137360i(TAG, "suspectCount = " + i11 + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty2 + ", productBoard = " + systemProperty3 + ", boardPlatform = " + systemProperty4 + ", manufacturer = " + str);
                    if (i11 > 0) {
                    }
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                if (systemProperty == null || systemProperty.toLowerCase().contains("ttvm") || systemProperty.toLowerCase().contains("nox")) {
                    i11++;
                }
                try {
                    systemProperty2 = getSystemProperty("ro.build.flavor");
                } catch (Exception unused4) {
                    systemProperty2 = "";
                }
                if (systemProperty2 != null) {
                    try {
                    } catch (Exception unused5) {
                        Logging.m137357e(TAG, "get property buildFlavor fail.");
                        try {
                            systemProperty3 = getSystemProperty("ro.product.board");
                            if (systemProperty3 == null) {
                            }
                        } catch (Exception unused6) {
                            systemProperty3 = "";
                        }
                        Logging.m137360i(TAG, "suspectCount = " + i11 + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty2 + ", productBoard = " + systemProperty3 + ", boardPlatform = " + systemProperty4 + ", manufacturer = " + str);
                        if (i11 > 0) {
                        }
                    }
                    if (!systemProperty2.contains("vbox")) {
                        if (systemProperty2.contains("sdk_gphone")) {
                            i11++;
                        }
                        systemProperty3 = getSystemProperty("ro.product.board");
                        if (systemProperty3 == null) {
                            try {
                            } catch (Exception unused7) {
                                Logging.m137357e(TAG, "get property productBoard fail.");
                                try {
                                    systemProperty4 = getSystemProperty("ro.board.platform");
                                    if (systemProperty4 == null) {
                                    }
                                } catch (Exception unused8) {
                                    systemProperty4 = "";
                                }
                                Logging.m137360i(TAG, "suspectCount = " + i11 + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty2 + ", productBoard = " + systemProperty3 + ", boardPlatform = " + systemProperty4 + ", manufacturer = " + str);
                                if (i11 > 0) {
                                }
                            }
                            if (!systemProperty3.contains("android")) {
                                if (systemProperty3.contains("goldfish")) {
                                    i11++;
                                }
                                systemProperty4 = getSystemProperty("ro.board.platform");
                                if (systemProperty4 == null) {
                                    try {
                                        if (systemProperty4.contains("android")) {
                                            i11++;
                                        }
                                    } catch (Exception unused9) {
                                        Logging.m137357e(TAG, "get property boardPlatform fail.");
                                        Logging.m137360i(TAG, "suspectCount = " + i11 + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty2 + ", productBoard = " + systemProperty3 + ", boardPlatform = " + systemProperty4 + ", manufacturer = " + str);
                                        if (i11 > 0) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                systemProperty2 = "";
                systemProperty3 = systemProperty2;
                systemProperty4 = systemProperty3;
            }
            Logging.m137360i(TAG, "suspectCount = " + i11 + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty2 + ", productBoard = " + systemProperty3 + ", boardPlatform = " + systemProperty4 + ", manufacturer = " + str);
            return i11 > 0;
        }
        i11 = 1;
        property = System.getProperty("os.arch");
        if (property != null) {
        }
        if (Build.VERSION.SDK_INT <= 28) {
        }
        Logging.m137360i(TAG, "suspectCount = " + i11 + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty2 + ", productBoard = " + systemProperty3 + ", boardPlatform = " + systemProperty4 + ", manufacturer = " + str);
        if (i11 > 0) {
        }
    }

    @CalledByNative
    public static int isSpeakerphoneEnabled(Context context) {
        if (context != null) {
            return ((AudioManager) context.getSystemService("audio")).isSpeakerphoneOn() ? 1 : 0;
        }
        Logging.m137362w(TAG, "fail to isSpeakerphoneEnabled, context null");
        return -1;
    }

    public static void setIgnoreMonitor(boolean ignore) {
        ignoreMonitor = ignore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTimer() {
        Logging.m137354d(TAG, "start check timer ");
        this.mHandler.postDelayed(this.checkPermissionRunnable, C23470c.f86893b);
    }

    @CalledByNative
    public int VPNBehindAddress() {
        Context context = this.mContext.get();
        if (context == null) {
            return 1;
        }
        return Connectivity.VPNBehindAddress(context);
    }

    @CalledByNative
    public void bindSocket2Network(final int socketfd, String address) {
        final ConnectivityManager connectivityManager = (ConnectivityManager) this.mContext.get().getSystemService("connectivity");
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).build();
        final String string = address.toString();
        ConnectivityManager.NetworkCallback networkCallback = this.mobileNetworkCallback;
        if (networkCallback != null) {
            connectivityManager.unregisterNetworkCallback(networkCallback);
        }
        ConnectivityManager.NetworkCallback networkCallback2 = new ConnectivityManager.NetworkCallback() { // from class: io.agora.rtc2.internal.CommonUtility.6
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
                String strInetAddressToIpAddress = CommonUtility.inetAddressToIpAddress(connectivityManager.getLinkProperties(network).getLinkAddresses().get(0).getAddress());
                if (strInetAddressToIpAddress == null || !strInetAddressToIpAddress.equals(string)) {
                    return;
                }
                Logging.m137353d("start bindSocket2Network");
                Logging.m137353d("addressInner" + string);
                FileDescriptor fileDescriptor = new FileDescriptor();
                try {
                    Field declaredField = FileDescriptor.class.getDeclaredField("descriptor");
                    declaredField.setAccessible(true);
                    declaredField.setInt(fileDescriptor, socketfd);
                    network.bindSocket(fileDescriptor);
                    this.notifyAddressBound(string);
                    Logging.m137353d("bindSocket2Network success: network" + network + "+socketfd" + socketfd);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        };
        this.mobileNetworkCallback = networkCallback2;
        try {
            connectivityManager.requestNetwork(networkRequestBuild, networkCallback2);
        } catch (Exception e11) {
            this.mobileNetworkCallback = null;
            Logging.m137357e(TAG, "requestNetwork failed " + e11.toString());
        }
    }

    @CalledByNative
    public int closeGravityMonitor() {
        OrientationEventListener orientationEventListener;
        if (this.mContext.get() == null) {
            return -1;
        }
        try {
            orientationEventListener = this.mOrientationListener;
        } catch (Exception e11) {
            Logging.m137358e(TAG, "Unable to close OrientationEventListener, ", e11);
        }
        if (orientationEventListener == null) {
            Logging.m137357e(TAG, "[closeGravityMonitor] mOrientationListener is null!");
            return -1;
        }
        orientationEventListener.disable();
        this.mOrientationListener = null;
        Logging.m137360i(TAG, "[closeGravityMonitor] done!");
        return 0;
    }

    @CalledByNative
    public void dispose() throws InterruptedException {
        this.mThreadChecker.checkIsOnValidThread();
        if (this.mDisposed) {
            return;
        }
        HardwareEarMonitorController.destroy();
        this.mDisposed = true;
        this.mNativeHandle = 0L;
        Logging.m137354d(TAG, "dispose()");
        this.mHandler.post(new Runnable() { // from class: io.agora.rtc2.internal.CommonUtility.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonUtility.this.stopMonitor();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        Handler handler = mProcessInfoHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: io.agora.rtc2.internal.CommonUtility.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    CommonUtility.mProcessInfoHandler.getLooper().quit();
                    Handler unused = CommonUtility.mProcessInfoHandler = null;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mHandler.post(new Runnable() { // from class: io.agora.rtc2.internal.CommonUtility.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                countDownLatch.countDown();
                CommonUtility.this.mHandler.getLooper().quit();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onDispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00da A[Catch: IOException -> 0x00d6, TRY_LEAVE, TryCatch #2 {IOException -> 0x00d6, blocks: (B:67:0x00d2, B:71:0x00da), top: B:77:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.FileOutputStream] */
    @CalledByNative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getAssetsCacheFile(Context context, String str, String str2) throws Throwable {
        ?? r72;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        FileOutputStream fileOutputStream2;
        InputStream inputStream2;
        Logging.m137360i(TAG, "getAssetsCacheFile filePath: " + str);
        ?? StartsWith = str.startsWith(PREFIX_URI);
        File file = new File(context.getCacheDir(), str2);
        InputStream inputStream3 = null;
        try {
            if (file.exists()) {
                file.delete();
            }
            try {
                try {
                    StartsWith = StartsWith != 0 ? new FileInputStream(context.getContentResolver().openFileDescriptor(Uri.parse(str), "r").getFileDescriptor()) : context.getAssets().open(str);
                    try {
                        ?? fileOutputStream3 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i11 = StartsWith.read(bArr);
                                if (i11 > 0) {
                                    fileOutputStream3.write(bArr, 0, i11);
                                } else {
                                    try {
                                        break;
                                    } catch (IOException e11) {
                                        e11.printStackTrace();
                                    }
                                }
                            }
                            StartsWith.close();
                            fileOutputStream3.close();
                            return file.getAbsolutePath();
                        } catch (IOException e12) {
                            fileOutputStream2 = fileOutputStream3;
                            e = e12;
                            inputStream2 = StartsWith;
                            e.printStackTrace();
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                    return null;
                                }
                            }
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            return null;
                        } catch (SecurityException e14) {
                            fileOutputStream = fileOutputStream3;
                            e = e14;
                            inputStream = StartsWith;
                            e.printStackTrace();
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e15) {
                                    e15.printStackTrace();
                                    return null;
                                }
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            return null;
                        } catch (Throwable th2) {
                            str = fileOutputStream3;
                            th = th2;
                            inputStream3 = StartsWith;
                            r72 = str;
                            if (inputStream3 != null) {
                            }
                            if (r72 != 0) {
                            }
                            throw th;
                        }
                    } catch (IOException e16) {
                        e = e16;
                        fileOutputStream2 = null;
                        inputStream2 = StartsWith;
                    } catch (SecurityException e17) {
                        e = e17;
                        fileOutputStream = null;
                        inputStream = StartsWith;
                    } catch (Throwable th3) {
                        th = th3;
                        str = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (IOException e18) {
                e = e18;
                fileOutputStream2 = null;
                inputStream2 = null;
            } catch (SecurityException e19) {
                e = e19;
                fileOutputStream = null;
                inputStream = null;
            } catch (Throwable th5) {
                th = th5;
                r72 = 0;
                if (inputStream3 != null) {
                    try {
                        inputStream3.close();
                    } catch (IOException e21) {
                        e21.printStackTrace();
                        throw th;
                    }
                }
                if (r72 != 0) {
                    r72.close();
                }
                throw th;
            }
        } catch (SecurityException e22) {
            e22.printStackTrace();
            return null;
        }
    }

    @CalledByNative
    public int getBatteryLifePercent() {
        if (this.mContext.get() != null) {
            return this.mBatteryPercentage;
        }
        return 255;
    }

    @VisibleForTesting
    public Handler getHandler() {
        return this.mHandler;
    }

    @CalledByNative
    public long getNativeHandle() {
        this.mThreadChecker.checkIsOnValidThread();
        return this.mNativeHandle;
    }

    @CalledByNative
    public int getNetworkType() {
        Context context = this.mContext.get();
        if (context == null) {
            return -1;
        }
        if (checkAccessNetworkState(context)) {
            return Connectivity.getNetworkType(context);
        }
        Logging.m137362w(TAG, "fail to getNetworkType, permission ACCESS_NETWORK_STATE not granted");
        return -1;
    }

    @VisibleForTesting
    public ProcessLifecycleOwner getProcessLifecycleOwner() {
        return this.mProcessLifecycleOwner;
    }

    @CalledByNative
    public String getRealFilePath(Context context, String url) {
        if (context == null || TextUtils.isEmpty(url)) {
            Logging.m137356e("getRealFilePath failed for init error");
            return "";
        }
        String assetsFilePath = url.startsWith("/assets/") ? getAssetsFilePath(context, url) : url.startsWith(PREFIX_URI) ? getContentFilePath(context, Uri.parse(url)) : null;
        return assetsFilePath != null ? assetsFilePath : "";
    }

    public ArrayList<String> getVpnIfconfigs() {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                String name = ((NetworkInterface) it.next()).getName();
                if (name.contains("tun") || name.contains("ppp") || name.contains("ipsec") || name.contains("tap")) {
                    arrayList.add(name);
                }
            }
            return arrayList;
        } catch (Exception e11) {
            Logging.m137358e(TAG, "Fail to get network interfaces array list. ", e11);
            return arrayList;
        }
    }

    public void onAudioRoutingPhoneChanged(final boolean enableAudio, final int event, final int arg) {
        if (this.mDisposed || this.mNativeHandle == 0) {
            return;
        }
        Logging.m137354d(TAG, "onAudioRoutingPhoneChanged() enableAudio:" + enableAudio + ", event:" + event + ", arg: " + arg);
        nativeAudioRoutingPhoneChanged(enableAudio, event, arg);
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onAudioRoutingPhoneChanged(enableAudio, event, arg);
        }
    }

    public void onForegroundChanged(boolean foreground) {
        Log.d(TAG, "onForegroundChanged() " + foreground);
        if (this.mDisposed) {
            return;
        }
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onForegroundChanged(foreground);
        }
        if (this.mNativeHandle != 0) {
            nativeNotifyForegroundChanged(foreground);
        }
    }

    public void onNetworkChange() {
        if (this.mDisposed || this.mNativeHandle == 0) {
            return;
        }
        Logging.m137354d(TAG, "onNetworkChange()");
        MediaNetworkInfo networkInfo = getNetworkInfo(this.mContext.get());
        nativeNotifyNetworkChange(networkInfo);
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onNetworkChange(networkInfo);
        }
    }

    public void onPowerChange(int batteryPercentage) {
        Logging.m137354d(TAG, "onPowerChange() " + batteryPercentage);
        this.mBatteryPercentage = batteryPercentage;
    }

    public boolean registerPhoneStateListener() {
        Context context = this.mContext.get();
        if (context == null) {
            return false;
        }
        try {
            this.mPhoneStateListener = new AgoraPhoneStateListener(this, this.mHandler);
            ((TelephonyManager) context.getSystemService("phone")).listen(this.mPhoneStateListener, 288);
            this.mPhoneListenerRegistered = true;
        } catch (Exception unused) {
            this.mPhoneListenerRegistered = false;
        }
        return this.mPhoneListenerRegistered;
    }

    @VisibleForTesting
    public void setExtraConnectionActionForTesting(String action) {
        this.mExtraConnectivityFilterActionForTesting = action;
    }

    @VisibleForTesting
    public void setListener(Listener listener) {
        this.mListener = listener;
    }

    @CalledByNative
    public int setupGravityMonitor() {
        Context context = this.mContext.get();
        if (context == null) {
            return -1;
        }
        try {
            if (this.mOrientationListener == null) {
                this.mOrientationListener = new OrientationEventListener(context, 2) { // from class: io.agora.rtc2.internal.CommonUtility.7
                    @Override // android.view.OrientationEventListener
                    public void onOrientationChanged(int orientation) {
                        if (orientation == -1) {
                            return;
                        }
                        CommonUtility.this.checkOrientation(orientation);
                    }
                };
            }
            this.mOrientationListener.enable();
            Logging.m137360i(TAG, "[setupGravityMonitor] done!");
        } catch (Exception e11) {
            Logging.m137358e(TAG, "Unable to create OrientationEventListener, ", e11);
        }
        return -1;
    }

    @CalledByNative
    public int setupPermissionMonitor(boolean enable) {
        if (!enable || this.mPhoneListenerRegistered) {
            cancelTimer();
            return 0;
        }
        this.mCheckTimerCount = 15;
        startTimer();
        return 0;
    }

    @CalledByNative
    public CommonUtility(Context context, long handle) {
        Logging.m137354d(TAG, "constructor()");
        this.mContext = new WeakReference<>(context);
        this.mNativeHandle = handle;
        this.mThreadChecker = new ThreadUtils.ThreadChecker();
        HandlerThread handlerThread = new HandlerThread("UtilityThread");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.mHandler = handler;
        handler.post(new Runnable() { // from class: io.agora.rtc2.internal.CommonUtility.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonUtility.this.startMonitor();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private static void fillWifiInfoIfPossible(Context context, MediaNetworkInfo ni2) {
        DhcpInfo dhcpInfo;
        int i11;
        InetAddress inetAddressIntToInetAddress;
        if (!checkAccessWifiState(context)) {
            Logging.m137362w(TAG, "fail to fillWifiInfo, permission ACCESS_WIFI_STATE not granted");
            return;
        }
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        try {
            dhcpInfo = wifiManager.getDhcpInfo();
        } catch (Exception e11) {
            Logging.m137357e(TAG, "exception occured when getDhcpInfo: " + e11);
            dhcpInfo = null;
        }
        if (dhcpInfo != null && (inetAddressIntToInetAddress = intToInetAddress(dhcpInfo.gateway)) != null) {
            ni2.gatewayIp4 = inetAddressIntToInetAddress.getHostAddress();
        }
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        if (connectionInfo != null) {
            int rssi = connectionInfo.getRssi();
            ni2.rssi = rssi;
            ni2.signalLevel = WifiManager.calculateSignalLevel(rssi, 5);
            ni2.linkspeed = connectionInfo.getLinkSpeed();
            int frequency = connectionInfo.getFrequency();
            ni2.frequency = frequency;
            if (frequency >= 5000) {
                i11 = 101;
            } else if (frequency >= 2400) {
                i11 = 100;
            } else {
                return;
            }
            ni2.networkSubtype = i11;
            return;
        }
        Logging.m137362w(TAG, "fail to fillWifiInfo, wifiInfo null");
    }

    @CalledByNative
    public static String getAppNativeLibDir(Context context) {
        try {
            String str = context.getPackageManager().getApplicationInfo(context.getPackageName(), 1024).nativeLibraryDir;
            File file = new File(str);
            if (file.exists() && file.listFiles().length > 0) {
                return str;
            }
            File parentFile = file.getParentFile().getParentFile();
            for (File file2 : parentFile.listFiles()) {
                if (file2.isFile() && file2.getName().contains("split_config")) {
                    return parentFile.getAbsolutePath();
                }
            }
            return null;
        } catch (PackageManager.NameNotFoundException | NullPointerException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @CalledByNative
    public static int getCpuTemperature() {
        return DeviceUtils.getCpuTemperature();
    }

    @CalledByNative
    public static int[] getDisplayMetrics() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            return new int[]{0, 0};
        }
        WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager == null) {
            return new int[]{0, 0};
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay == null) {
            return new int[]{0, 0};
        }
        defaultDisplay.getRealMetrics(displayMetrics);
        Logging.m137360i(TAG, "getDisplayMetrics widthPixel: " + displayMetrics.heightPixels + " , heightPixel: " + displayMetrics.widthPixels);
        return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
    }

    @CalledByNative
    public static String getLocalHost(boolean is_ipv4) {
        try {
            ArrayList<NetworkInterface> list = Collections.list(NetworkInterface.getNetworkInterfaces());
            StringBuilder sb2 = new StringBuilder();
            for (NetworkInterface networkInterface : list) {
                if (!networkInterface.getName().startsWith("usb")) {
                    Iterator it = Collections.list(networkInterface.getInetAddresses()).iterator();
                    while (it.hasNext()) {
                        String ipAddressByType = getIpAddressByType((InetAddress) it.next(), is_ipv4, sb2);
                        if (!TextUtils.isEmpty(ipAddressByType)) {
                            return ipAddressByType;
                        }
                    }
                }
            }
            if (sb2.length() > 0) {
                return sb2.toString();
            }
            return null;
        } catch (Exception e11) {
            Logging.m137363w(TAG, "fail to getLocalHost", e11);
            return null;
        }
    }

    @CalledByNative
    public static String[] getLocalHostList() {
        try {
            ArrayList<NetworkInterface> list = Collections.list(NetworkInterface.getNetworkInterfaces());
            ArrayList arrayList = new ArrayList();
            for (NetworkInterface networkInterface : list) {
                String name = networkInterface.getName();
                if (!name.startsWith("usb")) {
                    Iterator it = Collections.list(networkInterface.getInetAddresses()).iterator();
                    while (it.hasNext()) {
                        String strInetAddressToIpAddress = inetAddressToIpAddress((InetAddress) it.next());
                        if (!TextUtils.isEmpty(strInetAddressToIpAddress)) {
                            arrayList.add(strInetAddressToIpAddress + "+" + name);
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                String[] strArr = new String[arrayList.size()];
                Iterator it2 = arrayList.iterator();
                int i11 = 0;
                while (it2.hasNext()) {
                    strArr[i11] = (String) it2.next();
                    i11++;
                }
                return strArr;
            }
            return null;
        } catch (Exception e11) {
            Logging.m137363w(TAG, "fail to getLocalHostList", e11);
            return null;
        }
    }

    private static String getPublicIpAddress(InetAddress address) {
        if (!address.isLoopbackAddress() && !address.isLinkLocalAddress() && !address.isAnyLocalAddress()) {
            return address.getHostAddress();
        }
        return null;
    }

    @CalledByNative
    public static Object getSystemService(Context context, String serviceName) {
        return context.getSystemService(serviceName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String inetAddressToIpAddress(InetAddress address) {
        if (!address.isLoopbackAddress() && (address instanceof Inet4Address)) {
            return ((Inet4Address) address).getHostAddress();
        }
        return null;
    }

    @CalledByNative
    public static int safeLoadLibrary(String path) {
        if (TextUtils.isEmpty(path)) {
            return -2;
        }
        int i11 = -1;
        try {
            System.loadLibrary(path);
            i11 = 0;
        } catch (NullPointerException | SecurityException | Exception | UnsatisfiedLinkError unused) {
        }
        if (i11 != 0) {
            Log.i(TAG, "failed to load library: " + path);
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopMonitor() {
        Logging.m137354d(TAG, "stopMonitor()");
        Context context = this.mContext.get();
        if (context == null) {
            return;
        }
        cancelTimer();
        try {
            if (this.mPhoneStateListener != null) {
                ((TelephonyManager) context.getSystemService("phone")).listen(this.mPhoneStateListener, 0);
                this.mPhoneStateListener = null;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        try {
            ConnectionChangeBroadcastReceiver connectionChangeBroadcastReceiver = this.mConnectionBroadcastReceiver;
            if (connectionChangeBroadcastReceiver != null) {
                context.unregisterReceiver(connectionChangeBroadcastReceiver);
                this.mConnectionBroadcastReceiver = null;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        try {
            PowerChangeReceiver powerChangeReceiver = this.mPowerChangeReceiver;
            if (powerChangeReceiver != null) {
                context.unregisterReceiver(powerChangeReceiver);
                this.mPowerChangeReceiver = null;
            }
        } catch (Exception e13) {
            e13.printStackTrace();
        }
        try {
            if (this.mProcessLifecycleOwner != null) {
                ((Application) context.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.mProcessLifecycleOwner);
                this.mProcessLifecycleOwner = null;
            }
        } catch (Exception e14) {
            Logging.m137358e(TAG, "unregister ProcessLifecycleOwner failed ", e14);
        }
        closeGravityMonitor();
    }

    public void notifyAddressBound(String addr) {
        nativeNotifyAddressBound(addr);
    }

    public void startMonitor() {
        Log.d(TAG, "startMonitor()");
        if (ignoreMonitor) {
            Logging.m137357e(TAG, "ignoreMonitor in simulator, just for ut");
            return;
        }
        Context context = this.mContext.get();
        if (context != null) {
            this.mPhoneListenerRegistered = false;
            registerPhoneStateListener();
            try {
                ConnectionChangeBroadcastReceiver connectionChangeBroadcastReceiver = new ConnectionChangeBroadcastReceiver(this);
                this.mConnectionBroadcastReceiver = connectionChangeBroadcastReceiver;
                context.registerReceiver(connectionChangeBroadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                if (!TextUtils.isEmpty(this.mExtraConnectivityFilterActionForTesting)) {
                    context.registerReceiver(this.mConnectionBroadcastReceiver, new IntentFilter(this.mExtraConnectivityFilterActionForTesting));
                }
            } catch (Exception e11) {
                Logging.m137358e(TAG, "Unable to create ConnectionChangeBroadcastReceiver, ", e11);
            }
            try {
                this.mPowerChangeReceiver = new PowerChangeReceiver(this);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
                context.registerReceiver(this.mPowerChangeReceiver, intentFilter);
            } catch (Exception e12) {
                Logging.m137358e(TAG, "Unable to create PowerChangeReceiver, ", e12);
            }
            try {
                this.mProcessLifecycleOwner = new ProcessLifecycleOwner(isAppInForeground(), this);
                ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this.mProcessLifecycleOwner);
            } catch (Exception e13) {
                Logging.m137358e(TAG, "Unable to registerActivityLifecycleCallbacks, ", e13);
            }
        }
    }
}
