package io.agora.rtc2.internal;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import io.agora.base.internal.ContextUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HuaweiHardwareEarMonitor implements IHardwareEarMonitor {
    private static final String TAG = "HuaweiHardwareEarMonitor";
    private Context mContext;
    private Class<?> mHwAudioKaraokeFeatureKitClass;
    private Class<?> mHwAudioKitClass;
    private HardwareEarMonitorListener mListener;
    private Class<?> mParamNameClass;
    private AudioKitCallbackImpl mAudioKitCallbackImpl = new AudioKitCallbackImpl();
    private Object mHwAudioKit = null;
    private Object mHwAudioKaraokeFeatureKit = null;
    private volatile boolean mInitialized = false;
    private volatile boolean mEarMonitorEnabled = false;

    public class AudioKitCallbackImpl implements InvocationHandler {
        private AudioKitCallbackImpl() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] args) {
            String str;
            String str2;
            try {
                Logging.m137360i(HuaweiHardwareEarMonitor.TAG, "invoke, method: " + method.getName());
                if ("onResult".equals(method.getName())) {
                    int iIntValue = ((Integer) args[0]).intValue();
                    if (iIntValue == 0) {
                        str = HuaweiHardwareEarMonitor.TAG;
                        str2 = "IAudioKitCallback: HwAudioKit init success";
                    } else if (iIntValue == 2) {
                        str = HuaweiHardwareEarMonitor.TAG;
                        str2 = "IAudioKitCallback: audio kit not installed";
                    } else {
                        if (iIntValue != 1000) {
                            Logging.m137357e(HuaweiHardwareEarMonitor.TAG, "IAudioKitCallback: onResult error number " + iIntValue);
                            return proxy;
                        }
                        HuaweiHardwareEarMonitor.this.mInitialized = true;
                        if (HuaweiHardwareEarMonitor.this.mListener != null) {
                            HuaweiHardwareEarMonitor.this.mListener.onInitSuccess();
                        }
                        str = HuaweiHardwareEarMonitor.TAG;
                        str2 = "IAudioKitCallback: HwAudioKaraokeFeatureKit init success ";
                    }
                    Logging.m137360i(str, str2);
                    return proxy;
                }
                return proxy;
            } catch (Exception e11) {
                Logging.m137358e(HuaweiHardwareEarMonitor.TAG, "AudioKitCallbackImpl invoke failed ", e11);
                return proxy;
            }
        }
    }

    @Override // io.agora.rtc2.internal.IHardwareEarMonitor
    public void destroy() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str = TAG;
        Logging.m137360i(str, ">>destroy");
        this.mListener = null;
        if (this.mInitialized) {
            this.mInitialized = false;
            try {
                this.mHwAudioKaraokeFeatureKitClass.getDeclaredMethod("destroy", null).invoke(this.mHwAudioKaraokeFeatureKit, null);
                this.mHwAudioKitClass.getDeclaredMethod("destroy", null).invoke(this.mHwAudioKit, null);
                Logging.m137360i(str, ">>destroy success");
            } catch (Exception e11) {
                Logging.m137358e(TAG, "destroy failed ", e11);
            }
        }
    }

    @Override // io.agora.rtc2.internal.IHardwareEarMonitor
    public int enableHardwareEarMonitor(boolean enable) {
        String str = TAG;
        Logging.m137360i(str, ">>enableHardwareEarMonitor " + enable);
        if (!this.mInitialized) {
            return -7;
        }
        if (!isHardwareEarMonitorSupported()) {
            Logging.m137357e(str, "karaoke not supported");
            return -1;
        }
        try {
            int iIntValue = ((Integer) this.mHwAudioKaraokeFeatureKitClass.getDeclaredMethod("enableKaraokeFeature", Boolean.TYPE).invoke(this.mHwAudioKaraokeFeatureKit, Boolean.valueOf(enable))).intValue();
            if (iIntValue != 0) {
                Logging.m137357e(str, "enableKaraokeFeature failed ret " + iIntValue);
                return -1;
            }
            this.mEarMonitorEnabled = enable;
            if (this.mEarMonitorEnabled) {
                Logging.m137360i(str, "latency: " + ((Integer) this.mHwAudioKaraokeFeatureKitClass.getDeclaredMethod("getKaraokeLatency", null).invoke(this.mHwAudioKaraokeFeatureKit, null)).intValue());
            }
            return 0;
        } catch (Exception e11) {
            Logging.m137358e(TAG, "enableHardwareEarMonitor failed ", e11);
            return -1;
        }
    }

    @VisibleForTesting
    public InvocationHandler getInvocationHandler() {
        return this.mAudioKitCallbackImpl;
    }

    @Override // io.agora.rtc2.internal.IHardwareEarMonitor
    public void initialize() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        String str = TAG;
        Logging.m137360i(str, ">>initialize");
        if (this.mContext == null) {
            Logging.m137357e(str, "mContext is null!");
            return;
        }
        if (this.mInitialized) {
            Logging.m137362w(str, "already initialized, ignore");
            return;
        }
        try {
            this.mHwAudioKaraokeFeatureKitClass = Class.forName("com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit");
            this.mHwAudioKitClass = Class.forName("com.huawei.multimedia.audiokit.interfaces.HwAudioKit");
            Class<?> cls = Class.forName("com.huawei.multimedia.audiokit.interfaces.IAudioKitCallback");
            Class<?> cls2 = Class.forName("com.huawei.multimedia.audiokit.interfaces.HwAudioKit$FeatureType");
            this.mParamNameClass = Class.forName("com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit$ParameName");
            this.mHwAudioKit = this.mHwAudioKitClass.getConstructor(Context.class, cls).newInstance(this.mContext, Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, this.mAudioKitCallbackImpl));
            this.mHwAudioKitClass.getDeclaredMethod("initialize", null).invoke(this.mHwAudioKit, null);
            this.mHwAudioKaraokeFeatureKit = this.mHwAudioKitClass.getDeclaredMethod("createFeature", cls2).invoke(this.mHwAudioKit, cls2.getEnumConstants()[0]);
            Logging.m137360i(str, "initialize success ");
        } catch (Exception unused) {
            Logging.m137357e(TAG, "initialize failed ");
        }
    }

    @Override // io.agora.rtc2.internal.IHardwareEarMonitor
    public boolean isHardwareEarMonitorSupported() {
        String str = TAG;
        Logging.m137360i(str, ">>isHardwareEarMonitorSupported");
        if (!this.mInitialized) {
            return false;
        }
        try {
            boolean zBooleanValue = ((Boolean) this.mHwAudioKaraokeFeatureKitClass.getDeclaredMethod("isKaraokeFeatureSupport", null).invoke(this.mHwAudioKaraokeFeatureKit, null)).booleanValue();
            Logging.m137360i(str, "isSupported " + zBooleanValue);
            return zBooleanValue;
        } catch (Exception e11) {
            Logging.m137358e(TAG, "isHardwareEarMonitorSupported false ", e11);
            return false;
        }
    }

    @Override // io.agora.rtc2.internal.IHardwareEarMonitor
    public int setHardwareEarMonitorVolume(int vol) {
        if (!this.mInitialized || !this.mEarMonitorEnabled) {
            return -7;
        }
        String str = TAG;
        Logging.m137360i(str, ">>setHardwareEarMonitorVolume " + vol);
        if (vol < 0) {
            vol = 0;
        } else if (vol > 100) {
            vol = 100;
        }
        try {
            int iIntValue = ((Integer) this.mHwAudioKaraokeFeatureKitClass.getDeclaredMethod("setParameter", this.mParamNameClass, Integer.TYPE).invoke(this.mHwAudioKaraokeFeatureKit, this.mParamNameClass.getEnumConstants()[1], Integer.valueOf(vol))).intValue();
            Logging.m137360i(str, "setParameter ret " + iIntValue);
            return iIntValue != 0 ? -1 : 0;
        } catch (Exception e11) {
            Logging.m137358e(TAG, "setHardwareEarMonitorVolume failed ", e11);
            return -1;
        }
    }

    @VisibleForTesting
    public void setHwAudioKaraokeFeatureKit(Object hwAudioKaraokeFeatureKit) {
        this.mHwAudioKaraokeFeatureKit = hwAudioKaraokeFeatureKit;
    }

    public HuaweiHardwareEarMonitor(HardwareEarMonitorListener listener) {
        Logging.m137360i(TAG, ">>ctor");
        this.mListener = listener;
        this.mContext = ContextUtils.getApplicationContext();
    }
}
