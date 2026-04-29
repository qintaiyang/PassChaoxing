package com.hyphenate.chat.adapter.message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMALocationMessageBody extends EMAMessageBody {
    public String address;
    public String buildingName;
    public double latitude;
    public double longitude;

    public EMALocationMessageBody(double d11, double d12, String str, String str2) {
        nativeInit(d11, d12, str, str2);
    }

    public native void nativeFinalize();

    public native void nativeInit(double d11, double d12, String str, String str2);

    public native void nativeInit(EMALocationMessageBody eMALocationMessageBody);

    public native String nativeaddress();

    public native String nativebuildingName();

    public native double nativelatitude();

    public native double nativelongitude();

    public native void nativesetAddress(String str);

    public native void nativesetBuildingName(String str);

    public native void nativesetLatitude(double d11);

    public native void nativesetLongitude(double d11);

    public EMALocationMessageBody(EMALocationMessageBody eMALocationMessageBody) {
        nativeInit(eMALocationMessageBody);
    }

    public String address() {
        return nativeaddress();
    }

    public String buildingName() {
        return nativebuildingName();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public double latitude() {
        return nativelatitude();
    }

    public double longitude() {
        return nativelongitude();
    }

    public void setAddress(String str) {
        nativesetAddress(str);
    }

    public void setBuildingName(String str) {
        nativesetBuildingName(str);
    }

    public void setLatitude(double d11) {
        nativesetLatitude(d11);
    }

    public void setLongitude(double d11) {
        nativesetLongitude(d11);
    }

    private EMALocationMessageBody() {
        nativeInit(0.0d, 0.0d, "", "");
    }
}
