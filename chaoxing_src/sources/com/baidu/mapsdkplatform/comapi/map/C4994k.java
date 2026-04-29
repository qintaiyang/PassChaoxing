package com.baidu.mapsdkplatform.comapi.map;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.EnvironmentUtilities;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4994k {

    /* renamed from: a */
    private static C4994k f14081a;

    /* renamed from: b */
    @SuppressLint({"HandlerLeak"})
    private static Handler f14082b;

    /* renamed from: c */
    private AppBaseMap f14083c;

    /* renamed from: d */
    private C4998o f14084d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.k$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // android.os.Handler
        @SuppressLint({"HandlerLeak"})
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            if (C4994k.f14081a != null) {
                C4994k.this.f14084d.m15100a(message);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: f */
    public static C4994k m15080f() {
        if (f14081a == null) {
            C4994k c4994k = new C4994k();
            f14081a = c4994k;
            c4994k.m15081g();
        }
        return f14081a;
    }

    /* renamed from: g */
    private void m15081g() {
        m15082h();
        this.f14084d = new C4998o();
        a aVar = new a();
        f14082b = aVar;
        MessageCenter.registMessage(65289, aVar);
    }

    /* renamed from: b */
    public void m15088b() {
        MessageCenter.unregistMessage(65289, f14082b);
        this.f14083c.releaseFromOfflineMap();
        f14081a = null;
    }

    /* renamed from: c */
    public boolean m15091c(int i11) {
        AppBaseMap appBaseMap = this.f14083c;
        if (appBaseMap == null || i11 < 0) {
            return false;
        }
        return appBaseMap.OnRecordRemove(i11, false);
    }

    /* renamed from: d */
    public boolean m15093d(int i11) {
        AppBaseMap appBaseMap = this.f14083c;
        if (appBaseMap == null || i11 < 0) {
            return false;
        }
        if (i11 <= 2000 || i11 == 2912 || i11 == 2911 || i11 == 9000) {
            return appBaseMap.OnRecordStart(i11, false, 0);
        }
        return false;
    }

    /* renamed from: e */
    public boolean m15095e(int i11) {
        AppBaseMap appBaseMap = this.f14083c;
        if (appBaseMap == null || i11 < 0) {
            return false;
        }
        return appBaseMap.OnRecordSuspend(i11, false, 0);
    }

    /* renamed from: h */
    private void m15082h() {
        EnvironmentUtilities.initAppDirectory(BMapManager.getContext());
        AppBaseMap appBaseMap = new AppBaseMap();
        this.f14083c = appBaseMap;
        appBaseMap.Create();
        String moduleFileName = SysOSUtil.getModuleFileName();
        String appSDCardPath = EnvironmentUtilities.getAppSDCardPath();
        String appCachePath = EnvironmentUtilities.getAppCachePath();
        String appSecondCachePath = EnvironmentUtilities.getAppSecondCachePath();
        int mapTmpStgMax = EnvironmentUtilities.getMapTmpStgMax();
        int domTmpStgMax = EnvironmentUtilities.getDomTmpStgMax();
        int itsTmpStgMax = EnvironmentUtilities.getItsTmpStgMax();
        int ssgTmpStgMax = EnvironmentUtilities.getSsgTmpStgMax();
        String str = com.baidu.platform.comapi.util.SysOSUtil.getInstance().getDensityDPI() >= 180 ? "/h/" : "/l/";
        String str2 = moduleFileName + "/cfg";
        String str3 = appSDCardPath + "/vmp";
        String str4 = str2 + "/idrres/";
        String str5 = str3 + str;
        String str6 = str3 + str;
        String str7 = appCachePath + "/tmp/";
        this.f14083c.Init(str2 + "/a/", str4, str5, str7, appSecondCachePath + "/tmp/", str6, str2 + "/a/", com.baidu.platform.comapi.util.SysOSUtil.getInstance().getScreenWidth(), com.baidu.platform.comapi.util.SysOSUtil.getInstance().getScreenHeight(), com.baidu.platform.comapi.util.SysOSUtil.getInstance().getDensityDPI(), mapTmpStgMax, domTmpStgMax, itsTmpStgMax, ssgTmpStgMax, false, false);
        this.f14083c.OnResume();
    }

    private C4994k() {
    }

    /* renamed from: a */
    public void m15084a(InterfaceC4997n interfaceC4997n) {
        C4998o c4998o = this.f14084d;
        if (c4998o != null) {
            c4998o.m15101a(interfaceC4997n);
        }
    }

    /* renamed from: c */
    public ArrayList<C4993j> m15090c() {
        ArrayList<C4993j> arrayList;
        AppBaseMap appBaseMap = this.f14083c;
        ArrayList<C4993j> arrayList2 = null;
        if (appBaseMap == null) {
            return null;
        }
        String strOnSchcityGet = appBaseMap.OnSchcityGet("");
        ArrayList<C4993j> arrayList3 = new ArrayList<>();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strOnSchcityGet).optJSONArray("dataset");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int i11 = 0;
            while (i11 < jSONArrayOptJSONArray.length()) {
                C4993j c4993j = new C4993j();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                int iOptInt = jSONObjectOptJSONObject.optInt("id");
                if (iOptInt <= 2000 || iOptInt == 2912 || iOptInt == 2911 || iOptInt == 9000) {
                    c4993j.f14076a = iOptInt;
                    c4993j.f14077b = jSONObjectOptJSONObject.optString("name");
                    c4993j.f14078c = jSONObjectOptJSONObject.optInt("mapsize");
                    c4993j.f14079d = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                    if (jSONObjectOptJSONObject.has(MapBundleKey.OfflineMapKey.OFFLINE_CHILD)) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                        ArrayList<C4993j> arrayList4 = new ArrayList<>();
                        int i12 = 0;
                        while (i12 < jSONArrayOptJSONArray2.length()) {
                            C4993j c4993j2 = new C4993j();
                            ArrayList<C4993j> arrayList5 = arrayList2;
                            try {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i12);
                                c4993j2.f14076a = jSONObjectOptJSONObject2.optInt("id");
                                c4993j2.f14077b = jSONObjectOptJSONObject2.optString("name");
                                c4993j2.f14078c = jSONObjectOptJSONObject2.optInt("mapsize");
                                c4993j2.f14079d = jSONObjectOptJSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                                arrayList4.add(c4993j2);
                                i12++;
                                arrayList2 = arrayList5;
                            } catch (JSONException | Exception unused) {
                                return arrayList5;
                            }
                        }
                        arrayList = arrayList2;
                        c4993j.m15077a(arrayList4);
                    } else {
                        arrayList = arrayList2;
                    }
                    arrayList3.add(c4993j);
                } else {
                    arrayList = arrayList2;
                }
                i11++;
                arrayList2 = arrayList;
            }
            return arrayList3;
        } catch (JSONException unused2) {
            return arrayList2;
        } catch (Exception unused3) {
            return arrayList2;
        }
    }

    /* renamed from: d */
    public ArrayList<C4996m> m15092d() {
        String strOnRecordGetAll;
        AppBaseMap appBaseMap = this.f14083c;
        if (appBaseMap != null && (strOnRecordGetAll = appBaseMap.OnRecordGetAll()) != null && !strOnRecordGetAll.equals("")) {
            ArrayList<C4996m> arrayList = new ArrayList<>();
            try {
                JSONObject jSONObject = new JSONObject(strOnRecordGetAll);
                if (jSONObject.length() == 0) {
                    return null;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset");
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    C4996m c4996m = new C4996m();
                    C4995l c4995l = new C4995l();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    c4995l.f14086a = jSONObjectOptJSONObject.optInt("id");
                    c4995l.f14087b = jSONObjectOptJSONObject.optString("name");
                    c4995l.f14088c = jSONObjectOptJSONObject.optString("pinyin");
                    c4995l.f14093h = jSONObjectOptJSONObject.optInt("mapoldsize");
                    c4995l.f14094i = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
                    c4995l.f14097l = jSONObjectOptJSONObject.optInt("status");
                    c4995l.f14092g = new GeoPoint(jSONObjectOptJSONObject.optInt("y"), jSONObjectOptJSONObject.optInt("x"));
                    boolean z11 = true;
                    if (jSONObjectOptJSONObject.optInt("up") != 1) {
                        z11 = false;
                    }
                    c4995l.f14095j = z11;
                    c4995l.f14090e = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_LEVEL);
                    if (c4995l.f14095j) {
                        c4995l.f14096k = jSONObjectOptJSONObject.optInt("mapsize");
                    } else {
                        c4995l.f14096k = 0;
                    }
                    c4996m.m15099a(c4995l);
                    arrayList.add(c4996m);
                }
                return arrayList;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: e */
    public ArrayList<C4993j> m15094e() {
        ArrayList<C4993j> arrayList;
        ArrayList<C4993j> arrayList2;
        AppBaseMap appBaseMap = this.f14083c;
        ArrayList<C4993j> arrayList3 = null;
        if (appBaseMap == null) {
            return null;
        }
        String strOnHotcityGet = appBaseMap.OnHotcityGet();
        ArrayList<C4993j> arrayList4 = new ArrayList<>();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strOnHotcityGet).optJSONArray("dataset");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int i11 = 0;
            while (i11 < jSONArrayOptJSONArray.length()) {
                C4993j c4993j = new C4993j();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                c4993j.f14076a = jSONObjectOptJSONObject.optInt("id");
                c4993j.f14077b = jSONObjectOptJSONObject.optString("name");
                c4993j.f14078c = jSONObjectOptJSONObject.optInt("mapsize");
                c4993j.f14079d = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                if (jSONObjectOptJSONObject.has(MapBundleKey.OfflineMapKey.OFFLINE_CHILD)) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                    ArrayList<C4993j> arrayList5 = new ArrayList<>();
                    int i12 = 0;
                    while (i12 < jSONArrayOptJSONArray2.length()) {
                        C4993j c4993j2 = new C4993j();
                        arrayList = arrayList3;
                        try {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i12);
                            c4993j2.f14076a = jSONObjectOptJSONObject2.optInt("id");
                            c4993j2.f14077b = jSONObjectOptJSONObject2.optString("name");
                            c4993j2.f14078c = jSONObjectOptJSONObject2.optInt("mapsize");
                            c4993j2.f14079d = jSONObjectOptJSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                            arrayList5.add(c4993j2);
                            i12++;
                            arrayList3 = arrayList;
                        } catch (JSONException e11) {
                            e = e11;
                            e.printStackTrace();
                            return arrayList;
                        }
                    }
                    arrayList2 = arrayList3;
                    c4993j.m15077a(arrayList5);
                } else {
                    arrayList2 = arrayList3;
                }
                arrayList4.add(c4993j);
                i11++;
                arrayList3 = arrayList2;
            }
            return arrayList4;
        } catch (JSONException e12) {
            e = e12;
            arrayList = arrayList3;
        }
    }

    /* renamed from: b */
    public void m15089b(InterfaceC4997n interfaceC4997n) {
        C4998o c4998o = this.f14084d;
        if (c4998o != null) {
            c4998o.m15102b(interfaceC4997n);
        }
    }

    /* renamed from: a */
    public boolean m15085a(int i11) {
        AppBaseMap appBaseMap = this.f14083c;
        if (appBaseMap == null || i11 < 0) {
            return false;
        }
        if (i11 <= 2000 || i11 == 2912 || i11 == 2911 || i11 == 9000) {
            return appBaseMap.OnRecordAdd(i11);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m15096f(int i11) {
        AppBaseMap appBaseMap = this.f14083c;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.OnRecordSuspend(0, true, i11);
    }

    /* renamed from: g */
    public boolean m15097g(int i11) {
        AppBaseMap appBaseMap = this.f14083c;
        if (appBaseMap == null || i11 < 0) {
            return false;
        }
        if (i11 <= 2000 || i11 == 2912 || i11 == 2911 || i11 == 9000) {
            return appBaseMap.OnRecordReload(i11, false);
        }
        return false;
    }

    /* renamed from: b */
    public C4996m m15087b(int i11) {
        String strOnRecordGetAt;
        AppBaseMap appBaseMap = this.f14083c;
        if (appBaseMap != null && i11 >= 0 && (strOnRecordGetAt = appBaseMap.OnRecordGetAt(i11)) != null && !strOnRecordGetAt.equals("")) {
            C4996m c4996m = new C4996m();
            C4995l c4995l = new C4995l();
            try {
                JSONObject jSONObject = new JSONObject(strOnRecordGetAt);
                if (jSONObject.length() == 0) {
                    return null;
                }
                int iOptInt = jSONObject.optInt("id");
                if (iOptInt > 2000 && iOptInt != 2912 && iOptInt != 2911 && iOptInt != 9000) {
                    return null;
                }
                c4995l.f14086a = iOptInt;
                c4995l.f14087b = jSONObject.optString("name");
                c4995l.f14088c = jSONObject.optString("pinyin");
                c4995l.f14089d = jSONObject.optString("headchar");
                c4995l.f14093h = jSONObject.optInt("mapoldsize");
                c4995l.f14094i = jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
                c4995l.f14097l = jSONObject.optInt("status");
                c4995l.f14092g = new GeoPoint(jSONObject.optInt("y"), jSONObject.optInt("x"));
                boolean z11 = true;
                if (jSONObject.optInt("up") != 1) {
                    z11 = false;
                }
                c4995l.f14095j = z11;
                c4995l.f14090e = jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_LEVEL);
                if (c4995l.f14095j) {
                    c4995l.f14096k = jSONObject.optInt("mapsize");
                } else {
                    c4995l.f14096k = 0;
                }
                c4995l.f14091f = jSONObject.optInt("ver");
                c4996m.m15099a(c4995l);
                return c4996m;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public boolean m15086a(boolean z11, boolean z12) {
        AppBaseMap appBaseMap = this.f14083c;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.OnRecordImport(z11, z12);
    }

    /* renamed from: a */
    public ArrayList<C4993j> m15083a(String str) {
        AppBaseMap appBaseMap;
        ArrayList<C4993j> arrayList;
        JSONArray jSONArrayOptJSONArray;
        ArrayList<C4993j> arrayList2;
        ArrayList<C4993j> arrayList3 = null;
        if (!str.equals("") && (appBaseMap = this.f14083c) != null) {
            String strOnSchcityGet = appBaseMap.OnSchcityGet(str);
            if (strOnSchcityGet == null || strOnSchcityGet.equals("")) {
                return null;
            }
            ArrayList<C4993j> arrayList4 = new ArrayList<>();
            try {
                JSONObject jSONObject = new JSONObject(strOnSchcityGet);
                if (jSONObject.length() == 0 || (jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset")) == null) {
                    return null;
                }
                int i11 = 0;
                while (i11 < jSONArrayOptJSONArray.length()) {
                    C4993j c4993j = new C4993j();
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                    int iOptInt = jSONObject2.optInt("id");
                    if (iOptInt <= 2000 || iOptInt == 2912 || iOptInt == 2911 || iOptInt == 9000) {
                        c4993j.f14076a = iOptInt;
                        c4993j.f14077b = jSONObject2.optString("name");
                        c4993j.f14078c = jSONObject2.optInt("mapsize");
                        c4993j.f14079d = jSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                        if (jSONObject2.has(MapBundleKey.OfflineMapKey.OFFLINE_CHILD)) {
                            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                            ArrayList<C4993j> arrayList5 = new ArrayList<>();
                            int i12 = 0;
                            while (i12 < jSONArrayOptJSONArray2.length()) {
                                C4993j c4993j2 = new C4993j();
                                arrayList = arrayList3;
                                try {
                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i12);
                                    c4993j2.f14076a = jSONObjectOptJSONObject.optInt("id");
                                    c4993j2.f14077b = jSONObjectOptJSONObject.optString("name");
                                    c4993j2.f14078c = jSONObjectOptJSONObject.optInt("mapsize");
                                    c4993j2.f14079d = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                                    arrayList5.add(c4993j2);
                                    i12++;
                                    arrayList3 = arrayList;
                                } catch (JSONException e11) {
                                    e = e11;
                                    e.printStackTrace();
                                    return arrayList;
                                }
                            }
                            arrayList2 = arrayList3;
                            c4993j.m15077a(arrayList5);
                        } else {
                            arrayList2 = arrayList3;
                        }
                        arrayList4.add(c4993j);
                    } else {
                        arrayList2 = arrayList3;
                    }
                    i11++;
                    arrayList3 = arrayList2;
                }
                return arrayList4;
            } catch (JSONException e12) {
                e = e12;
                arrayList = arrayList3;
            }
        }
        return null;
    }
}
