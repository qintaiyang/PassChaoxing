package cn.fly.tools.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.location.Location;
import android.view.View;
import cn.fly.commons.C3391r;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.proguard.PublicMemberKeeper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DeviceHelper implements PublicMemberKeeper {

    /* renamed from: b */
    private static DeviceHelper f5972b = new DeviceHelper();

    /* renamed from: a */
    protected Context f5973a;

    public ApplicationInfo getAInfo() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7544ar();
    }

    public String getAppName() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7528ab();
    }

    public String getCarrier() {
        return getCarrier(false);
    }

    public String getCarrierName() {
        return getCarrierName(false);
    }

    public String getDefaultIMPkg() {
        return null;
    }

    public String getDeviceId() {
        return null;
    }

    public String getDeviceKey() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7505X();
    }

    public String getIMEI() {
        return null;
    }

    public String getIMSI() {
        return null;
    }

    public String getNetworkType() {
        return getNetworkType(false);
    }

    public PackageInfo getPInfo(String str, int i11) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7510a(false, 0, str, i11);
    }

    public int getPlatformCode() {
        return 1;
    }

    public boolean getSdcardState() {
        return false;
    }

    public String getSerialno() {
        return null;
    }

    public String getSignMD5() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7507Z();
    }

    public String getSimSerialNumber() {
        return null;
    }

    public Activity getTopActivity() {
        return null;
    }

    public <T> T invokeInstanceMethod(Object obj, String str, Object... objArr) {
        return (T) ReflectHelper.invokeInstanceMethodNoThrow(obj, str, null, objArr);
    }

    public String[] queryIMEI() {
        return null;
    }

    public String[] queryIMSI() {
        return null;
    }

    public static synchronized DeviceHelper getInstance(Context context) {
        try {
            DeviceHelper deviceHelper = f5972b;
            if (deviceHelper.f5973a == null && context != null) {
                deviceHelper.f5973a = context.getApplicationContext();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f5972b;
    }

    public boolean checkNetworkAvailable() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7577j(false);
    }

    public boolean checkPad() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7560c();
    }

    public boolean checkPermission(String str) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7566e(str);
    }

    public boolean checkUA() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7569f();
    }

    /* renamed from: cx */
    public boolean m7976cx() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7556b();
    }

    public boolean debugable() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7563d();
    }

    public boolean devEnable() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7571g();
    }

    public ApplicationInfo getAInfo(String str, int i11) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7508a(str, i11);
    }

    public HashMap<String, Object> getALLD() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7543aq();
    }

    public String getAdvertisingID() throws Throwable {
        return C3449c.m7704a(this.f5973a).m7709d().mo7576j();
    }

    public String getAppLanguage() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7490I();
    }

    public long getAppLastUpdateTime() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7537ak();
    }

    public String getAppName(String str) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7561d(str);
    }

    public int getAppVersion() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7529ac();
    }

    public String getAppVersionName() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7530ad();
    }

    public Context getApplication() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7534ah();
    }

    public ArrayList<HashMap<String, Object>> getAvailableWifiListOneKey() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7545as();
    }

    public String getBaseband() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7498Q();
    }

    public String getBoardFromSysProperty() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7499R();
    }

    public String getBoardPlatform() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7500S();
    }

    public String getBrand() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7586q();
    }

    public String getBssid() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7555b(false);
    }

    public String getCInfo() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7540an();
    }

    public HashMap<String, Object> getCPUInfo() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7484C();
    }

    public String getCarrier(boolean z11) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7559c(z11);
    }

    public String getCarrierName(boolean z11) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7564e(z11);
    }

    public String getCgroup() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7539am();
    }

    public String getCurrentProcessName() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7532af();
    }

    public HashMap<String, Object> getCurrentWifiInfo() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7591v();
    }

    public int getDataNtType() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7494M();
    }

    public String getDetailNetworkTypeForStatic() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7493L();
    }

    public String getDeviceData() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7535ai();
    }

    public String getDeviceDataNotAES() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7536aj();
    }

    public String getDeviceKey(boolean z11) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7579k(z11);
    }

    public String getDeviceName() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7538al();
    }

    public String getDeviceType() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7588s();
    }

    public String getFlavor() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7497P();
    }

    public ArrayList<HashMap<String, String>> getIA(boolean z11) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7514a(z11, false);
    }

    public String getIPAddress() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7501T();
    }

    public Location getLocation(int i11, int i12, boolean z11) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7511a(i11, i12, z11);
    }

    public String getMIUIVersion() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7578k();
    }

    public String getManufacturer() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7584o();
    }

    public HashMap<String, Long> getMemoryInfo() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7489H();
    }

    public String getModel() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7582m();
    }

    public ArrayList<HashMap<String, Object>> getNeighboringCellInfo() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7590u();
    }

    public String getNetworkType(boolean z11) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7572h(z11);
    }

    public String getNetworkTypeForStatic() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7492K();
    }

    public String getOD() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7541ao();
    }

    public String getODH() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7542ap();
    }

    public String getOSCountry() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7483B();
    }

    public String getOSLanguage() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7482A();
    }

    public int getOSVersionInt() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7592w();
    }

    public String getOSVersionName() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7594y();
    }

    public PackageInfo getPInfo(boolean z11, String str, int i11) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7510a(z11, 0, str, i11);
    }

    public String getPackageName() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7527aa();
    }

    public String getQemuKernel() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7487F();
    }

    public ArrayList<HashMap<String, String>> getSA() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7504W();
    }

    public String getSSID() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7513a(false);
    }

    public String getScreenSize() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7491J();
    }

    public String getSdcardPath() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7506Y();
    }

    public String getSignMD5(String str) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7558c(str);
    }

    public HashMap<String, HashMap<String, Long>> getSizeInfo() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7488G();
    }

    public String getSystemProperties(String str) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7512a(str);
    }

    public ArrayList<ArrayList<String>> getTTYDriversInfo() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7486E();
    }

    public String getTimezone() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7496O();
    }

    public <T> T invokeInstanceMethod(Object obj, String str, Object[] objArr, Class<?>[] clsArr) {
        return (T) ReflectHelper.invokeInstanceMethod(obj, str, objArr, clsArr, null);
    }

    public boolean isInMainProcess() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7531ae();
    }

    public boolean isPackageInstalled(String str) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7557b(str);
    }

    public boolean isRooted() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7517a();
    }

    public boolean isWifiProxy() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7575i();
    }

    public List<ResolveInfo> queryIntentServices(Intent intent, int i11) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7516a(intent, i11);
    }

    public ResolveInfo resolveActivity(Intent intent, int i11) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7553b(intent, i11);
    }

    public boolean usbEnable() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7573h();
    }

    public boolean vpn() {
        return C3449c.m7704a(this.f5973a).m7709d().mo7565e();
    }

    public static Object currentActivityThread() {
        return C3391r.m6927b();
    }

    public String Base64AES(String str, String str2) {
        return Data.Base64AES(str, str2);
    }

    public ApplicationInfo getAInfo(boolean z11, String str, int i11) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7509a(z11, str, i11);
    }

    public PackageInfo getPInfo(int i11, String str, int i12) {
        return C3449c.m7704a(this.f5973a).m7709d().mo7510a(false, i11, str, i12);
    }

    public Object getSystemServiceSafe(String str) {
        return C3391r.m6934d(str);
    }

    public void hideSoftInput(View view) {
        C3391r.m6920a(view);
    }

    public void showSoftInput(View view) {
        C3391r.m6930b(view);
    }
}
