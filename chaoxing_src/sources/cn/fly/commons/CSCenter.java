package cn.fly.commons;

import android.content.pm.PackageInfo;
import android.location.Location;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import cn.fly.FlyCustomController;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class CSCenter implements PublicMemberKeeper {

    /* renamed from: a */
    private static volatile CSCenter f4656a;

    /* renamed from: b */
    private volatile FlyCustomController f4657b;

    /* renamed from: c */
    private C3298a f4658c = new C3298a();

    /* renamed from: cn.fly.commons.CSCenter$a */
    public class C3298a {

        /* renamed from: b */
        private boolean f4660b = false;

        public C3298a() {
        }

        /* renamed from: a */
        public boolean m6209a() {
            return this.f4660b;
        }
    }

    public static CSCenter getInstance() {
        if (f4656a == null) {
            synchronized (CSCenter.class) {
                try {
                    if (f4656a == null) {
                        f4656a = new CSCenter();
                    }
                } finally {
                }
            }
        }
        return f4656a;
    }

    public int getActiveSubscriptionInfoCount() {
        if (this.f4657b == null) {
            return -1;
        }
        try {
            return this.f4657b.getActiveSubscriptionInfoCount();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return -1;
        }
    }

    public List<SubscriptionInfo> getActiveSubscriptionInfoList() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getActiveSubscriptionInfoList();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public String getAdvertisingId() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getAdvertisingId();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public List<CellInfo> getAllCellInfo() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getAllCellInfo();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public String getAndroidId() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getAndroidId();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public String getBrand() {
        if (this.f4657b == null) {
            return "";
        }
        try {
            return this.f4657b.getBrand();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return "";
        }
    }

    public String getCellIpv4() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getCellIpv4();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public String getCellIpv6() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getCellIpv6();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public CellLocation getCellLocation() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getCellLocation();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public WifiInfo getConnectionInfo() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getConnectionInfo();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public String getIpAddress() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getIpAddress();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public Location getLocation() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getLocation();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public String getManufacturer() {
        if (this.f4657b == null) {
            return "";
        }
        try {
            return this.f4657b.getManufacturer();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return "";
        }
    }

    public String getModel() {
        if (this.f4657b == null) {
            return "";
        }
        try {
            return this.f4657b.getModel();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return "";
        }
    }

    public List<NeighboringCellInfo> getNeighboringCellInfo() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getNeighboringCellInfo();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public int getNetworkType() {
        if (this.f4657b == null) {
            return -1;
        }
        try {
            return this.f4657b.getNetworkType();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return -1;
        }
    }

    public String getOaid() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            this.f4658c.f4660b = true;
            return this.f4657b.getOaid();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public List<PackageInfo> getPackageInfos() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getPackageInfos();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public String getROMName() {
        if (this.f4657b == null) {
            return "";
        }
        try {
            return this.f4657b.getROMName();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return "";
        }
    }

    public String getROMVersion() {
        if (this.f4657b == null) {
            return "";
        }
        try {
            return this.f4657b.getROMVersion();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return "";
        }
    }

    public ServiceState getServiceState() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getServiceState();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public String getSimOperator() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getSimOperator();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public String getSimOperatorName() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getSimOperatorName();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public int getSystemVersionCode() {
        if (this.f4657b != null) {
            try {
                return this.f4657b.getSystemVersionCode();
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return Build.VERSION.SDK_INT;
    }

    public String getSystemVersionName() {
        if (this.f4657b != null) {
            try {
                return this.f4657b.getSystemVersionName();
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return Build.VERSION.RELEASE;
    }

    public List<ScanResult> getWifiScanResults() {
        if (this.f4657b == null) {
            return null;
        }
        try {
            return this.f4657b.getWifiScanResults();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    public C3298a invocationRecord() {
        return this.f4658c;
    }

    public boolean isAdvertisingIdEnable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isAdvertisingIdEnable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isAndroidIdEnable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isAndroidIdEnable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isAppListDataEnable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isAppListDataEnable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isCellLocationDataEnable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isCellLocationDataEnable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isConfigEnable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isConfigEnable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isCusControllerNotNull() {
        return this.f4657b != null;
    }

    public boolean isDREnable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isDREnable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isIpAddressEnable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isIpAddressEnable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isLocationDataEnable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isLocationDataEnable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isManufacturerAvailable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isManufacturerAvailable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isModelAvailable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isModelAvailable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isOaidEnable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isOaidEnable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isPhoneStateDataEnable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isPhoneStateDataEnable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isSocietyPlatformDataEnable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isSocietyPlatformDataEnable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isSystemInfoAvailable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isSystemInfoAvailable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public boolean isWifiDataEnable() {
        if (this.f4657b == null) {
            return true;
        }
        try {
            return this.f4657b.isWifiDataEnable();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }

    public void updateCustomController(FlyCustomController flyCustomController) {
        FlyLog.getInstance().m7919d("W reg mcc. pre: " + this.f4657b + " cur: " + flyCustomController, new Object[0]);
        this.f4657b = flyCustomController;
    }
}
