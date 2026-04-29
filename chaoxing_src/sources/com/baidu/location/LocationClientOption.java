package com.baidu.location;

import android.text.TextUtils;
import cn.fly.tools.utils.C3479DH;
import com.iflytek.cloud.ErrorCode;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class LocationClientOption {
    public static final int FUZZY_MODE = 4;
    public static final int GPS_FIRST = 1;
    public static final int GPS_ONLY = 2;
    public static final int LOC_SENSITIVITY_HIGHT = 1;
    public static final int LOC_SENSITIVITY_LOW = 3;
    public static final int LOC_SENSITIVITY_MIDDLE = 2;
    public static final int MIN_AUTO_NOTIFY_INTERVAL = 10000;
    public static final int MIN_SCAN_SPAN = 1000;
    public static final int NETWORK_FIRST = 3;

    /* renamed from: a */
    protected LocationMode f10479a;
    public String addrType;
    public float autoNotifyLocSensitivity;
    public int autoNotifyMaxInterval;
    public int autoNotifyMinDistance;
    public int autoNotifyMinTimeInterval;
    public String coorType;
    public boolean disableLocCache;
    public boolean enableSimulateGps;
    public FirstLocType firstLocType;
    public boolean isEnableBeidouMode;
    public boolean isIgnoreCacheException;
    public boolean isIgnoreKillProcess;
    public boolean isNeedAltitude;
    public boolean isNeedAptag;
    public boolean isNeedAptagd;
    public boolean isNeedNewVersionRgc;
    public boolean isNeedPoiRegion;
    public boolean isNeedRegular;
    public boolean isOnceLocation;
    public int locLegalStatus;
    public boolean location_change_notify;
    public boolean mIsNeedDeviceDirect;
    public String mPassword;
    public String mProxyHost;
    public int mProxyPort;
    public String mUsername;
    public boolean openGps;
    public int priority;
    public String prodName;
    public int scanSpan;
    public String serviceName;
    public int timeOut;
    public int wifiCacheTimeOut;

    public enum BDLocationPurpose {
        SignIn,
        Sport,
        Transport
    }

    public enum FirstLocType {
        SPEED_IN_FIRST_LOC,
        ACCURACY_IN_FIRST_LOC
    }

    public enum LocationMode {
        Hight_Accuracy,
        Battery_Saving,
        Device_Sensors,
        Fuzzy_Locating
    }

    public LocationClientOption() {
        this.coorType = "gcj02";
        this.addrType = "noaddr";
        this.openGps = false;
        this.scanSpan = 0;
        this.timeOut = ErrorCode.MSP_ERROR_HTTP_BASE;
        this.prodName = "SDK6.0";
        this.priority = 1;
        this.location_change_notify = false;
        this.disableLocCache = true;
        this.enableSimulateGps = false;
        this.serviceName = "com.baidu.location.service_v2.9";
        this.isIgnoreCacheException = true;
        this.isIgnoreKillProcess = true;
        this.mIsNeedDeviceDirect = false;
        this.isNeedAptag = false;
        this.isNeedAptagd = false;
        this.isNeedPoiRegion = false;
        this.isNeedRegular = false;
        this.isNeedAltitude = false;
        this.isNeedNewVersionRgc = true;
        this.isOnceLocation = false;
        this.autoNotifyMaxInterval = 0;
        this.autoNotifyLocSensitivity = 0.5f;
        this.autoNotifyMinTimeInterval = 0;
        this.autoNotifyMinDistance = 0;
        this.wifiCacheTimeOut = Integer.MAX_VALUE;
        this.locLegalStatus = 1;
        this.isEnableBeidouMode = false;
        this.firstLocType = FirstLocType.SPEED_IN_FIRST_LOC;
        this.mProxyHost = null;
        this.mProxyPort = -1;
        this.mUsername = null;
        this.mPassword = null;
    }

    public void setOpenAutoNotifyMode() {
        setOpenAutoNotifyMode(0, 0, 1);
    }

    @Deprecated
    public void setPriority(int i11) {
        if (i11 == 1 || i11 == 3) {
            this.priority = i11;
        }
    }

    /* renamed from: com.baidu.location.LocationClientOption$1 */
    public static /* synthetic */ class C46661 {

        /* renamed from: a */
        static final /* synthetic */ int[] f10480a;

        static {
            int[] iArr = new int[LocationMode.values().length];
            f10480a = iArr;
            try {
                iArr[LocationMode.Hight_Accuracy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10480a[LocationMode.Battery_Saving.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10480a[LocationMode.Device_Sensors.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10480a[LocationMode.Fuzzy_Locating.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public LocationClientOption(LocationClientOption locationClientOption) {
        this.coorType = "gcj02";
        this.addrType = "noaddr";
        this.openGps = false;
        this.scanSpan = 0;
        this.timeOut = ErrorCode.MSP_ERROR_HTTP_BASE;
        this.prodName = "SDK6.0";
        this.priority = 1;
        this.location_change_notify = false;
        this.disableLocCache = true;
        this.enableSimulateGps = false;
        this.serviceName = "com.baidu.location.service_v2.9";
        this.isIgnoreCacheException = true;
        this.isIgnoreKillProcess = true;
        this.mIsNeedDeviceDirect = false;
        this.isNeedAptag = false;
        this.isNeedAptagd = false;
        this.isNeedPoiRegion = false;
        this.isNeedRegular = false;
        this.isNeedAltitude = false;
        this.isNeedNewVersionRgc = true;
        this.isOnceLocation = false;
        this.autoNotifyMaxInterval = 0;
        this.autoNotifyLocSensitivity = 0.5f;
        this.autoNotifyMinTimeInterval = 0;
        this.autoNotifyMinDistance = 0;
        this.wifiCacheTimeOut = Integer.MAX_VALUE;
        this.locLegalStatus = 1;
        this.isEnableBeidouMode = false;
        this.firstLocType = FirstLocType.SPEED_IN_FIRST_LOC;
        this.mProxyHost = null;
        this.mProxyPort = -1;
        this.mUsername = null;
        this.mPassword = null;
        this.coorType = locationClientOption.coorType;
        this.addrType = locationClientOption.addrType;
        this.openGps = locationClientOption.openGps;
        this.scanSpan = locationClientOption.scanSpan;
        this.timeOut = locationClientOption.timeOut;
        this.prodName = locationClientOption.prodName;
        this.priority = locationClientOption.priority;
        this.location_change_notify = locationClientOption.location_change_notify;
        this.serviceName = locationClientOption.serviceName;
        this.disableLocCache = locationClientOption.disableLocCache;
        this.isIgnoreCacheException = locationClientOption.isIgnoreCacheException;
        this.isIgnoreKillProcess = locationClientOption.isIgnoreKillProcess;
        this.enableSimulateGps = locationClientOption.enableSimulateGps;
        this.f10479a = locationClientOption.f10479a;
        this.isNeedAptag = locationClientOption.isNeedAptag;
        this.isNeedAptagd = locationClientOption.isNeedAptagd;
        this.isNeedPoiRegion = locationClientOption.isNeedPoiRegion;
        this.isNeedRegular = locationClientOption.isNeedRegular;
        this.mIsNeedDeviceDirect = locationClientOption.mIsNeedDeviceDirect;
        this.isNeedAltitude = locationClientOption.isNeedAltitude;
        this.autoNotifyMaxInterval = locationClientOption.autoNotifyMaxInterval;
        this.autoNotifyLocSensitivity = locationClientOption.autoNotifyLocSensitivity;
        this.autoNotifyMinTimeInterval = locationClientOption.autoNotifyMinTimeInterval;
        this.autoNotifyMinDistance = locationClientOption.autoNotifyMinDistance;
        this.wifiCacheTimeOut = locationClientOption.wifiCacheTimeOut;
        this.isNeedNewVersionRgc = locationClientOption.isNeedNewVersionRgc;
        this.isOnceLocation = locationClientOption.isOnceLocation;
        this.locLegalStatus = locationClientOption.locLegalStatus;
        this.isEnableBeidouMode = locationClientOption.isEnableBeidouMode;
        this.firstLocType = locationClientOption.firstLocType;
        this.mProxyHost = locationClientOption.mProxyHost;
        this.mProxyPort = locationClientOption.mProxyPort;
        this.mUsername = locationClientOption.mUsername;
        this.mPassword = locationClientOption.mPassword;
    }

    public void SetIgnoreCacheException(boolean z11) {
        this.isIgnoreCacheException = z11;
    }

    /* renamed from: a */
    public int m12833a() {
        return this.autoNotifyMaxInterval;
    }

    /* renamed from: b */
    public float m12834b() {
        return this.autoNotifyLocSensitivity;
    }

    @Deprecated
    public void disableCache(boolean z11) {
        this.disableLocCache = z11;
    }

    public String getAddrType() {
        return this.addrType;
    }

    public int getAutoNotifyMinDistance() {
        return this.autoNotifyMinDistance;
    }

    public int getAutoNotifyMinTimeInterval() {
        return this.autoNotifyMinTimeInterval;
    }

    public String getCoorType() {
        return this.coorType;
    }

    public LocationMode getLocationMode() {
        return this.f10479a;
    }

    public int getPriority() {
        return this.priority;
    }

    public String getProdName() {
        return this.prodName;
    }

    public int getScanSpan() {
        return this.scanSpan;
    }

    @Deprecated
    public String getServiceName() {
        return this.serviceName;
    }

    @Deprecated
    public int getTimeOut() {
        return this.timeOut;
    }

    @Deprecated
    public boolean isDisableCache() {
        return this.disableLocCache;
    }

    public boolean isLocationNotify() {
        return this.location_change_notify;
    }

    public boolean isOnceLocation() {
        return this.isOnceLocation;
    }

    public boolean isOpenGnss() {
        return this.openGps;
    }

    @Deprecated
    public boolean isOpenGps() {
        return this.openGps;
    }

    public boolean optionEquals(LocationClientOption locationClientOption) {
        return this.coorType.equals(locationClientOption.coorType) && this.addrType.equals(locationClientOption.addrType) && this.openGps == locationClientOption.openGps && this.scanSpan == locationClientOption.scanSpan && this.timeOut == locationClientOption.timeOut && this.prodName.equals(locationClientOption.prodName) && this.location_change_notify == locationClientOption.location_change_notify && this.priority == locationClientOption.priority && this.disableLocCache == locationClientOption.disableLocCache && this.isIgnoreCacheException == locationClientOption.isIgnoreCacheException && this.isNeedNewVersionRgc == locationClientOption.isNeedNewVersionRgc && this.isIgnoreKillProcess == locationClientOption.isIgnoreKillProcess && this.isNeedAptag == locationClientOption.isNeedAptag && this.isNeedAptagd == locationClientOption.isNeedAptagd && this.isNeedPoiRegion == locationClientOption.isNeedPoiRegion && this.isNeedRegular == locationClientOption.isNeedRegular && this.mIsNeedDeviceDirect == locationClientOption.mIsNeedDeviceDirect && this.autoNotifyMaxInterval == locationClientOption.autoNotifyMaxInterval && this.autoNotifyLocSensitivity == locationClientOption.autoNotifyLocSensitivity && this.autoNotifyMinTimeInterval == locationClientOption.autoNotifyMinTimeInterval && this.autoNotifyMinDistance == locationClientOption.autoNotifyMinDistance && this.wifiCacheTimeOut == locationClientOption.wifiCacheTimeOut && this.isOnceLocation == locationClientOption.isOnceLocation && this.locLegalStatus == locationClientOption.locLegalStatus && this.isEnableBeidouMode == locationClientOption.isEnableBeidouMode && this.isNeedAltitude == locationClientOption.isNeedAltitude && this.f10479a == locationClientOption.f10479a && this.enableSimulateGps == locationClientOption.enableSimulateGps && this.firstLocType == locationClientOption.firstLocType;
    }

    public void setEnableSimulateGnss(boolean z11) {
        this.enableSimulateGps = z11;
    }

    @Deprecated
    public void setEnableSimulateGps(boolean z11) {
        this.enableSimulateGps = z11;
    }

    public void setFirstLocType(FirstLocType firstLocType) {
        this.firstLocType = firstLocType;
    }

    public void setHttpProxyUsernameAndPassword(String str, String str2) {
        this.mUsername = str;
        this.mPassword = str2;
    }

    public void setIgnoreKillProcess(boolean z11) {
        this.isIgnoreKillProcess = z11;
    }

    public void setIsEnableBeidouMode(boolean z11) {
        this.isEnableBeidouMode = z11;
    }

    public void setIsNeedAddress(boolean z11) {
        this.addrType = z11 ? "all" : "noaddr";
    }

    public void setIsNeedAltitude(boolean z11) {
        this.isNeedAltitude = z11;
    }

    public void setIsNeedLocationDescribe(boolean z11) {
        this.isNeedAptag = z11;
    }

    public void setIsNeedLocationPoiList(boolean z11) {
        this.isNeedAptagd = z11;
    }

    public void setLocStatus(boolean z11) {
        this.locLegalStatus = z11 ? 1 : !z11 ? -2 : 0;
    }

    public void setLocationMode(LocationMode locationMode) {
        int i11 = C46661.f10480a[locationMode.ordinal()];
        if (i11 == 1) {
            this.openGps = true;
            this.priority = 1;
        } else if (i11 == 2) {
            this.openGps = false;
            this.priority = 3;
        } else if (i11 == 3) {
            this.priority = 2;
            this.openGps = true;
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("Illegal this mode : " + locationMode);
            }
            this.priority = 4;
            this.openGps = false;
        }
        this.f10479a = locationMode;
    }

    public void setLocationNotify(boolean z11) {
        this.location_change_notify = z11;
    }

    public void setLocationPurpose(BDLocationPurpose bDLocationPurpose) {
        if (bDLocationPurpose != null) {
            if (bDLocationPurpose == BDLocationPurpose.SignIn) {
                setLocationMode(LocationMode.Hight_Accuracy);
                setLocationNotify(false);
                setScanSpan(0);
                setNeedNewVersionRgc(true);
                setIsNeedAddress(true);
                setIsNeedLocationPoiList(true);
                setIsNeedAltitude(true);
                setIsNeedLocationDescribe(true);
                setWifiCacheTimeOut(10000);
                return;
            }
            if (bDLocationPurpose == BDLocationPurpose.Sport) {
                setLocationMode(LocationMode.Hight_Accuracy);
                setLocationNotify(true);
                setScanSpan(3000);
                setNeedNewVersionRgc(true);
                setIsNeedAddress(true);
                setIsNeedLocationPoiList(false);
                setIsNeedAltitude(true);
                setIsNeedLocationDescribe(false);
                setWifiCacheTimeOut(1000);
                return;
            }
            if (bDLocationPurpose == BDLocationPurpose.Transport) {
                setLocationMode(LocationMode.Hight_Accuracy);
                setLocationNotify(true);
                setScanSpan(1000);
                setNeedNewVersionRgc(true);
                setIsNeedAddress(true);
                setIsNeedLocationPoiList(false);
                setIsNeedAltitude(true);
                setIsNeedLocationDescribe(false);
                setWifiCacheTimeOut(1000);
            }
        }
    }

    public void setNeedDeviceDirect(boolean z11) {
        this.mIsNeedDeviceDirect = z11;
    }

    public void setNeedNewVersionRgc(boolean z11) {
        this.isNeedNewVersionRgc = z11;
    }

    public void setOnceLocation(boolean z11) {
        this.isOnceLocation = z11;
    }

    public void setOpenAutoNotifyMode(int i11, int i12, int i13) {
        float f11;
        int i14 = C3479DH.GPI_STRATEGY_VALIDITY_3_MINUTE;
        if (i11 > 180000) {
            i14 = i11 + 1000;
        }
        if (i14 < 10000) {
            throw new IllegalArgumentException("Illegal this maxLocInterval : " + i14 + " , maxLocInterval must >= 10000");
        }
        if (i13 == 1) {
            f11 = 0.5f;
        } else if (i13 == 2) {
            f11 = 0.3f;
        } else {
            if (i13 != 3) {
                throw new IllegalArgumentException("Illegal this locSensitivity : " + i13);
            }
            f11 = 0.1f;
        }
        this.autoNotifyLocSensitivity = f11;
        this.autoNotifyMaxInterval = i14;
        this.autoNotifyMinTimeInterval = i11;
        this.autoNotifyMinDistance = i12;
    }

    public void setOpenGnss(boolean z11) {
        this.openGps = z11;
    }

    @Deprecated
    public void setOpenGps(boolean z11) {
        this.openGps = z11;
    }

    public void setProxy(String str, int i11) {
        this.mProxyHost = str;
        this.mProxyPort = i11;
    }

    public void setScanSpan(int i11) {
        if (i11 >= 0) {
            this.scanSpan = i11;
        }
    }

    @Deprecated
    public void setSema(boolean z11, boolean z12, boolean z13) {
        this.isNeedAptag = z11;
        this.isNeedPoiRegion = z12;
        this.isNeedRegular = z13;
    }

    @Deprecated
    public void setServiceName(String str) {
        this.serviceName = str;
    }

    @Deprecated
    public void setTimeOut(int i11) {
        this.timeOut = i11;
    }

    public void setWifiCacheTimeOut(int i11) {
        if (i11 >= 10000) {
            this.wifiCacheTimeOut = i11;
        }
    }

    @Deprecated
    public void setAddrType(String str) {
        boolean z11;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("all".equals(str)) {
            z11 = true;
        } else {
            z11 = false;
        }
        setIsNeedAddress(z11);
    }

    public void setCoorType(String str) {
        String lowerCase = str.toLowerCase();
        if (!lowerCase.equals("gcj02") && !lowerCase.equals("bd09") && !lowerCase.equals("bd09ll")) {
            return;
        }
        this.coorType = lowerCase;
    }

    public void setProdName(String str) {
        if (str.length() > 64) {
            str = str.substring(0, 64);
        }
        this.prodName = str;
    }
}
