package io.agora.rtc2.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import androidx.annotation.VisibleForTesting;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.ContextUtils;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HardwareEarMonitorController implements HardwareEarMonitorListener {
    private static final String MANUFACTURER_HUAWEI = "huawei";
    private static final String TAG = "HardwareEarMonitorController";
    private static HardwareEarMonitorController mInstance;
    private IHardwareEarMonitor mHardwareEarMonitor;
    protected VolumeChangeReceiver mVolumeChangeReceiver = null;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021 A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0006, B:8:0x000c, B:14:0x001d, B:16:0x0021, B:13:0x0015), top: B:21:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void destroyImpl() {
        IHardwareEarMonitor iHardwareEarMonitor;
        VolumeChangeReceiver volumeChangeReceiver;
        Context applicationContext = ContextUtils.getApplicationContext();
        try {
            volumeChangeReceiver = this.mVolumeChangeReceiver;
        } catch (Exception e11) {
            Logging.m137358e(TAG, "unregister VolumeChangeReceiver failed ", e11);
        }
        if (volumeChangeReceiver == null || applicationContext == null) {
            iHardwareEarMonitor = this.mHardwareEarMonitor;
            if (iHardwareEarMonitor != null) {
                iHardwareEarMonitor.destroy();
                this.mHardwareEarMonitor = null;
            }
        } else {
            applicationContext.unregisterReceiver(volumeChangeReceiver);
            this.mVolumeChangeReceiver = null;
            iHardwareEarMonitor = this.mHardwareEarMonitor;
            if (iHardwareEarMonitor != null) {
            }
        }
    }

    @CalledByNative
    public synchronized int enableHardwareEarMonitor(boolean enable) {
        IHardwareEarMonitor iHardwareEarMonitor = this.mHardwareEarMonitor;
        if (iHardwareEarMonitor == null) {
            return -7;
        }
        return iHardwareEarMonitor.enableHardwareEarMonitor(enable);
    }

    @CalledByNative
    public synchronized void initialize() {
        IHardwareEarMonitor iHardwareEarMonitor = this.mHardwareEarMonitor;
        if (iHardwareEarMonitor != null) {
            iHardwareEarMonitor.initialize();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f  */
    @CalledByNative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean isHardwareEarMonitorSupported() {
        boolean z11;
        IHardwareEarMonitor iHardwareEarMonitor = this.mHardwareEarMonitor;
        if (iHardwareEarMonitor != null) {
            z11 = iHardwareEarMonitor.isHardwareEarMonitorSupported();
        }
        return z11;
    }

    @Override // io.agora.rtc2.internal.HardwareEarMonitorListener
    public synchronized void onInitSuccess() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        try {
            this.mVolumeChangeReceiver = new VolumeChangeReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            applicationContext.registerReceiver(this.mVolumeChangeReceiver, intentFilter);
        } catch (Exception e11) {
            Logging.m137358e(TAG, "Unable to create VolumeChangeReceiver, ", e11);
        }
    }

    @CalledByNative
    public synchronized int setHardwareEarMonitorVolume(int vol) {
        IHardwareEarMonitor iHardwareEarMonitor = this.mHardwareEarMonitor;
        if (iHardwareEarMonitor == null) {
            return -7;
        }
        return iHardwareEarMonitor.setHardwareEarMonitorVolume(vol);
    }

    @CalledByNative
    public static synchronized void destroy() {
        try {
            HardwareEarMonitorController hardwareEarMonitorController = mInstance;
            if (hardwareEarMonitorController != null) {
                hardwareEarMonitorController.destroyImpl();
            }
            mInstance = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @CalledByNative
    public static synchronized HardwareEarMonitorController getInstance() {
        try {
            if (mInstance == null) {
                mInstance = new HardwareEarMonitorController();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mInstance;
    }

    @VisibleForTesting
    public void setHardwareEarMonitor(IHardwareEarMonitor mHardwareEarMonitor) {
        this.mHardwareEarMonitor = mHardwareEarMonitor;
    }

    private HardwareEarMonitorController() {
        this.mHardwareEarMonitor = null;
        if (Build.MANUFACTURER.trim().toLowerCase().contains("huawei")) {
            this.mHardwareEarMonitor = new HuaweiHardwareEarMonitor(this);
        }
    }
}
