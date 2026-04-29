package com.baidu.location.indoor.mapversion;

import android.util.Log;
import com.baidu.location.p143h.p144a.C4795b;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class IndoorJni {
    public static boolean loadJniSuccess;

    /* renamed from: sb */
    private static StringBuffer f12245sb;
    private static StringBuffer sbReport;
    private static StringBuffer sbStartPoint;

    private static native void addRecord(int i11, String str);

    public static void addRecord(int i11, String str, Object... objArr) {
        addRecord(i11, String.format(str, objArr));
    }

    public static native String decrypt(int i11, int i12, byte[] bArr, byte[] bArr2);

    public static native int destroyGpsChecker();

    public static native void destroyHeavyVdrPf();

    public static native void destroyPaddleSpeedPredict();

    public static native void destroyVdrPf();

    public static native float gameToOritation(float f11, float f12, float f13, float f14);

    public static native String getAndroidRawToObs();

    public static native double[] getAzG();

    public static native double[] getAzGEC();

    public static native double[] getBleRes();

    public static native String getBuildingId(long j11);

    public static native double[] getElG();

    public static native double[] getElGEC();

    public static native String getFloor(long j11, int i11);

    public static native int getGpsStatus(int i11, String str);

    public static native String getIndoorArea();

    public static native String getIndoorLocName();

    public static native String getIndoorParkUid();

    public static native String getIndoorParkingLotName();

    public static native String getIndoorParkingLotUid();

    public static native int getIndoorUserStatus(long j11);

    public static native int getInout(long j11, int i11);

    public static native int getMotionState();

    public static native double[] getNewIndoorLocRes(long j11);

    public static native String getOffLineLoc(String str);

    public static native String getParkArea();

    public static native String getParkLocName();

    public static native String getParkParkUid();

    public static native String getParkParkingLotName();

    public static native String getParkParkingLotUid();

    public static native int[] getPrnG();

    public static native int[] getPrnGEC();

    public static native String getStartPreInfoStr();

    public static native String getSubwayStatus(String str);

    public static native String getSubwayTrace();

    public static native String getTrafficStatus(String str, String str2);

    public static native double[] getVdrNaviRes(long j11);

    public static native double[] getVdrPfRes(long j11);

    public static native double getVdrSpeed();

    public static native double[] getWalkNaviPdrRes(long j11);

    public static native void init(String str, String str2, String str3);

    public static native void initBle();

    public static native int initGpsChecker(int i11, String str, String str2);

    public static native void initHDYaw(int i11, int i12);

    public static native void initHeavyVdrPf();

    public static native int initOfflineLoc(int i11, String str, String str2);

    public static native void initPaddleSpeedPredict();

    public static native void initPf();

    public static native int initSubwayRecognition(String str, String str2);

    public static native int initTrafficRecognition(String str, String str2);

    public static native void initVdrParkingScenarioDetector(String str);

    public static native void initVdrPf();

    public static native boolean isNearBorderPoint(long j11);

    public static native void loadNav(long j11, double d11, double d12, double d13);

    public static native void newIndoorLocInit(String str);

    public static native void newIndoorLocReset();

    public static native void parkManagerInit();

    public static native void parkManagerReset();

    public static native void parkManagerSetParkDataDir(String str);

    public static native float pgo();

    public static native String phs(int i11, float f11, float f12, float f13, long j11);

    public static native int removeRoadnet();

    public static native void reset();

    public static native void resetPf();

    public static native void resetVdrPfIndoor();

    public static native void setAlgoRect(String str);

    public static native int setAndroidRawToObs(int i11, boolean z11, int i12, long j11, long j12, double d11, long j13, float f11, double d12, double d13, int i13, int i14, double d14);

    public static native void setBarometers(float f11, long j11);

    public static native void setBasementMode(int i11);

    public static native void setBatteryStatus(boolean z11);

    public static native void setBleLoc(double d11, double d12, long j11);

    public static native void setBleLoc4Scenario(double d11, double d12, String str, int i11, long j11, int i12);

    public static native void setBleParams(int i11, float f11, float f12, float f13, float f14, int i12);

    public static native void setBleReckon(long j11);

    public static native void setBleRoadData(String str);

    public static native void setCommonConfig(int i11, String str);

    public static native void setEndPoint(float f11, float f12);

    public static native void setExtraData(String str, long j11, int i11);

    public static native void setGameRotation(float f11, float f12, float f13, float f14, long j11);

    public static native void setGps(double d11, double d12, float f11, float f12, float f13, double d13, int i11, long j11);

    public static native void setGpsPark(double d11, double d12, float f11, float f12, float f13, double d13, int i11, long j11);

    public static native void setHDYawConf(String str);

    public static native void setHDYawGnss(double d11, double d12, double d13, double d14, double d15, double d16, long j11, double d17, double d18);

    public static native void setHDYawHDGnss(double d11, double d12, double d13, double d14, double d15, double d16, long j11, int i11);

    public static native void setHDYawMMData(double d11, double d12, String str, long j11);

    public static native void setHDYawSensor(int i11, double d11, double d12, double d13, long j11);

    public static native void setIsVdrHighWay(int i11);

    public static native void setLastHighGpsSpeedTimestamp(long j11);

    public static native void setLogFilePath(String str);

    public static native void setNavPath(String str);

    public static native void setNewIndoorLocBleLoc(double d11, double d12, double d13, String str, int i11, long j11);

    public static native void setNewIndoorLocGnssSPP(double d11, double d12, double d13, double d14, double d15, long j11);

    public static native void setNewIndoorLocGps(double d11, double d12, double d13, double d14, double d15, double d16, long j11, int i11, int i12);

    public static native void setOutsideMotionState(int i11);

    public static native void setPaddleModelPath(String str, int i11, int i12, int i13, int i14, String str2, int i15);

    public static native void setParklotDataDir(String str);

    public static native void setPdrCoordInfo(double d11, double d12, double d13, double d14);

    public static native void setPdrRoadNet(String str);

    public static native void setPdrUsingStatus(int i11);

    public static native double[] setPfBle(double d11, double d12, double d13, double d14, String str, String str2, long j11, int i11, String str3);

    public static native void setPfCfgs(float[] fArr);

    public static native double[] setPfDr(double d11, double d12, String str, long j11);

    public static native void setPfGeoMap(double[][] dArr, String str, int i11, int i12);

    public static native void setPfGeoMapAll(String str, double[][] dArr, double d11, double d12, int i11, int i12, double d13, double d14);

    public static native void setPfGeomag(double d11);

    public static native double[] setPfGps(double d11, double d12, double d13, double d14, double d15, int i11, long j11);

    public static native void setPfRdnt(String str, short[][] sArr, double d11, double d12, int i11, int i12, double d13, double d14, String str2);

    public static native double[] setPfWf(double d11, double d12, double d13, long j11);

    public static native void setSensorData(float f11, float f12, float f13, long j11, long j12);

    public static native void setTunnelInfo(float f11, float f12, float f13, int i11, int i12, float f14, float f15, float f16, float f17, int i13, float f18, float f19, float f21, float f22, float f23, float f24, int i14, float f25, float f26, float f27);

    public static native void setVdrBleLoc(double d11, double d12, double d13, double d14, int i11, String str, int i12, long j11);

    public static native void setVdrCellLoc(double d11, double d12, double d13, String str, String str2, long j11);

    public static native void setVdrGnssLoc(double d11, double d12, double d13, long j11);

    public static native void setVdrGnssSPP(double d11, double d12, double d13, double d14, double d15, long j11);

    public static native void setVdrGps(double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, float f11, int i11, double d19, long j11, int i12, int i13, double d21, double d22, int i14, long j12, int i15);

    public static native void setVdrIndoorFloor(String str, long j11);

    public static native void setVdrLogState(int i11);

    public static native void setVdrNaviCurStartPoint(double d11, double d12, double d13, long j11);

    public static native void setVdrNaviFinalEndPoint(double d11, double d12, long j11, String str);

    public static native void setVdrNaviMm(double d11, double d12, double d13, String str, long j11);

    public static native void setVdrNaviYaw();

    public static native void setVdrOrientation(float f11, float f12, long j11);

    public static native void setVdrParams(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, int i11, int i12, int i13, float f21, float f22, float f23, float f24, float f25, float f26, float f27, float f28, float f29, int i14, float f31, float f32, float f33, float f34, float f35, float f36, float f37, float f38, float f39, int i15, int i16, int i17, float f41, int i18, int i19, int i21, int i22, int i23, float f42, int i24, int i25, int i26, int i27, int i28, int i29, float f43, float[] fArr, int i31, int i32, int i33, int i34, int i35);

    public static native void setVdrRoadData(String str, int i11, String str2, long j11);

    public static native void setVdrRoadDataBorderPoint(double d11, double d12, String str, String str2);

    public static native void setVdrRoadLinkInfo(int i11, int i12, String str, long j11);

    public static native void setVdrWfFp(String str, long j11);

    public static native void setVdrWfLoc(String str, double d11, double d12, double d13, double d14, int i11, long j11);

    public static native void setVdrWfLocWithMm(double d11, double d12, double d13, double d14, int i11, long j11, double d15);

    public static native void setWalkNaviBindingPoint(double d11, double d12);

    public static native void setWalkNaviPdrGps(double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, int i11, long j11);

    public static native void setWalkNaviPdrRoadData(String str, long j11);

    public static native void startAndStopControl(boolean z11);

    public static native void startHDYaw();

    public static native void startPdr();

    public static native void startWalkNaviPdr(int i11);

    public static native int stopAndroidRawToObs();

    public static native void stopHDYaw();

    public static native int stopOfflineLoc();

    public static native void stopPdr();

    public static native boolean stopSubwayRecognition();

    public static native boolean stopTrafficRecognition();

    public static native void stopWalkNaviPdr();

    public static native void triggerStepCount(double d11, long j11);

    public static native void updateHDYawColorData(String str, int i11);

    public static native void updateHDYawNaviLink(String str, long j11);

    public static native void updateStartControl(String str);

    public static native void updateStartLocationInfo(double d11, double d12, double d13, float f11, float f12, float f13, int i11, int i12, int i13);

    public static native void updateStartSensorInfo(double d11, double d12, double d13, int i11);

    public static native void updateWalkNaviPdrConfig(double[] dArr);

    public static native void updateWalkNaviPdrSensor(int i11, double d11, double d12, double d13, long j11);

    public static native void updateYaw(int i11);

    public static native float[] vdrPgo();

    public static native void vdrPhs(int i11, float[] fArr, int i12, long j11, long j12);

    static {
        try {
            System.loadLibrary("indoor");
            loadJniSuccess = true;
            System.err.println("load vdr indoor lib success.");
            Log.i("indoorJNI", "indoor lib loadJniSuccess:" + loadJniSuccess);
        } catch (Throwable th2) {
            Log.i("indoorJNI", "indoor lib annot load indoor lib:" + th2.toString());
            System.err.println("Cannot load indoor lib");
            th2.printStackTrace();
            loadJniSuccess = false;
        }
    }

    public static int hdYawCallback(String str, int i11, int i12) {
        StringBuffer stringBuffer;
        if (f12245sb == null) {
            f12245sb = new StringBuffer();
        }
        if (i11 == 0) {
            f12245sb = null;
            stringBuffer = new StringBuffer();
            f12245sb = stringBuffer;
        } else {
            stringBuffer = f12245sb;
        }
        stringBuffer.append(str);
        if (i11 != i12 - 1) {
            return 0;
        }
        f12245sb.getClass();
        return 0;
    }

    public static int hdYawReportCallback(String str, int i11, int i12) {
        StringBuffer stringBuffer;
        if (sbReport == null) {
            sbReport = new StringBuffer();
        }
        if (i11 == 0) {
            sbReport = null;
            stringBuffer = new StringBuffer();
            sbReport = stringBuffer;
        } else {
            stringBuffer = sbReport;
        }
        stringBuffer.append(str);
        if (i11 != i12 - 1) {
            return 0;
        }
        sbReport.toString();
        return 0;
    }

    public static int onParkingActionCallback(int i11, String str, int i12, int i13) {
        StringBuffer stringBuffer;
        if (sbStartPoint == null) {
            sbStartPoint = new StringBuffer();
        }
        if (i12 == 0) {
            sbStartPoint = null;
            stringBuffer = new StringBuffer();
            sbStartPoint = stringBuffer;
        } else {
            stringBuffer = sbStartPoint;
        }
        stringBuffer.append(str);
        if (i12 != i13 - 1) {
            return 0;
        }
        sbStartPoint.getClass();
        return 0;
    }

    /* renamed from: z */
    public static void m14158z(int i11, String str) {
        C4795b.m13818a(i11, str);
    }
}
