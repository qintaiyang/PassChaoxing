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
public class C4468k {

    /* renamed from: a */
    private static C4468k f12354a;

    /* renamed from: b */
    @SuppressLint({"HandlerLeak"})
    private static Handler f12355b;

    /* renamed from: c */
    private AppBaseMap f12356c;

    /* renamed from: d */
    private C4472o f12357d;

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
            if (C4468k.f12354a != null) {
                C4468k.this.f12357d.m11819a(message);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: f */
    public static C4468k m11799f() {
        if (f12354a == null) {
            C4468k c4468k = new C4468k();
            f12354a = c4468k;
            c4468k.m11800g();
        }
        return f12354a;
    }

    /* renamed from: g */
    private void m11800g() {
        m11801h();
        this.f12357d = new C4472o();
        a aVar = new a();
        f12355b = aVar;
        MessageCenter.registMessage(65289, aVar);
    }

    /* renamed from: b */
    public void m11807b() {
        MessageCenter.unregistMessage(65289, f12355b);
        this.f12356c.releaseFromOfflineMap();
        f12354a = null;
    }

    /* renamed from: c */
    public boolean m11810c(int i9) {
        AppBaseMap appBaseMap = this.f12356c;
        if (appBaseMap == null || i9 < 0) {
            return false;
        }
        return appBaseMap.OnRecordRemove(i9, false);
    }

    /* renamed from: d */
    public boolean m11812d(int i9) {
        AppBaseMap appBaseMap = this.f12356c;
        if (appBaseMap == null || i9 < 0) {
            return false;
        }
        if (i9 <= 2000 || i9 == 2912 || i9 == 2911 || i9 == 9000) {
            return appBaseMap.OnRecordStart(i9, false, 0);
        }
        return false;
    }

    /* renamed from: e */
    public boolean m11814e(int i9) {
        AppBaseMap appBaseMap = this.f12356c;
        if (appBaseMap == null || i9 < 0) {
            return false;
        }
        return appBaseMap.OnRecordSuspend(i9, false, 0);
    }

    /* renamed from: h */
    private void m11801h() {
        EnvironmentUtilities.initAppDirectory(BMapManager.getContext());
        AppBaseMap appBaseMap = new AppBaseMap();
        this.f12356c = appBaseMap;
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
        this.f12356c.Init(str2 + "/a/", str4, str5, str7, appSecondCachePath + "/tmp/", str6, str2 + "/a/", com.baidu.platform.comapi.util.SysOSUtil.getInstance().getScreenWidth(), com.baidu.platform.comapi.util.SysOSUtil.getInstance().getScreenHeight(), com.baidu.platform.comapi.util.SysOSUtil.getInstance().getDensityDPI(), mapTmpStgMax, domTmpStgMax, itsTmpStgMax, ssgTmpStgMax, false, false);
        this.f12356c.OnResume();
    }

    private C4468k() {
    }

    /* renamed from: a */
    public void m11803a(InterfaceC4471n interfaceC4471n) {
        C4472o c4472o = this.f12357d;
        if (c4472o != null) {
            c4472o.m11820a(interfaceC4471n);
        }
    }

    /* renamed from: c */
    public ArrayList<C4467j> m11809c() {
        ArrayList<C4467j> arrayList;
        AppBaseMap appBaseMap = this.f12356c;
        ArrayList<C4467j> arrayList2 = null;
        if (appBaseMap == null) {
            return null;
        }
        String strOnSchcityGet = appBaseMap.OnSchcityGet("");
        ArrayList<C4467j> arrayList3 = new ArrayList<>();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strOnSchcityGet).optJSONArray("dataset");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int i9 = 0;
            while (i9 < jSONArrayOptJSONArray.length()) {
                C4467j c4467j = new C4467j();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i9);
                int iOptInt = jSONObjectOptJSONObject.optInt("id");
                if (iOptInt <= 2000 || iOptInt == 2912 || iOptInt == 2911 || iOptInt == 9000) {
                    c4467j.f12349a = iOptInt;
                    c4467j.f12350b = jSONObjectOptJSONObject.optString("name");
                    c4467j.f12351c = jSONObjectOptJSONObject.optInt("mapsize");
                    c4467j.f12352d = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                    if (jSONObjectOptJSONObject.has(MapBundleKey.OfflineMapKey.OFFLINE_CHILD)) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                        ArrayList<C4467j> arrayList4 = new ArrayList<>();
                        int i10 = 0;
                        while (i10 < jSONArrayOptJSONArray2.length()) {
                            C4467j c4467j2 = new C4467j();
                            ArrayList<C4467j> arrayList5 = arrayList2;
                            try {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i10);
                                c4467j2.f12349a = jSONObjectOptJSONObject2.optInt("id");
                                c4467j2.f12350b = jSONObjectOptJSONObject2.optString("name");
                                c4467j2.f12351c = jSONObjectOptJSONObject2.optInt("mapsize");
                                c4467j2.f12352d = jSONObjectOptJSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                                arrayList4.add(c4467j2);
                                i10++;
                                arrayList2 = arrayList5;
                            } catch (JSONException | Exception unused) {
                                return arrayList5;
                            }
                        }
                        arrayList = arrayList2;
                        c4467j.m11796a(arrayList4);
                    } else {
                        arrayList = arrayList2;
                    }
                    arrayList3.add(c4467j);
                } else {
                    arrayList = arrayList2;
                }
                i9++;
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
    public ArrayList<C4470m> m11811d() {
        String strOnRecordGetAll;
        AppBaseMap appBaseMap = this.f12356c;
        if (appBaseMap != null && (strOnRecordGetAll = appBaseMap.OnRecordGetAll()) != null && !strOnRecordGetAll.equals("")) {
            ArrayList<C4470m> arrayList = new ArrayList<>();
            try {
                JSONObject jSONObject = new JSONObject(strOnRecordGetAll);
                if (jSONObject.length() == 0) {
                    return null;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset");
                for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                    C4470m c4470m = new C4470m();
                    C4469l c4469l = new C4469l();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i9);
                    c4469l.f12359a = jSONObjectOptJSONObject.optInt("id");
                    c4469l.f12360b = jSONObjectOptJSONObject.optString("name");
                    c4469l.f12361c = jSONObjectOptJSONObject.optString("pinyin");
                    c4469l.f12366h = jSONObjectOptJSONObject.optInt("mapoldsize");
                    c4469l.f12367i = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
                    c4469l.f12370l = jSONObjectOptJSONObject.optInt("status");
                    c4469l.f12365g = new GeoPoint(jSONObjectOptJSONObject.optInt("y"), jSONObjectOptJSONObject.optInt("x"));
                    boolean z9 = true;
                    if (jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE) != 1) {
                        z9 = false;
                    }
                    c4469l.f12368j = z9;
                    c4469l.f12363e = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_LEVEL);
                    if (c4469l.f12368j) {
                        c4469l.f12369k = jSONObjectOptJSONObject.optInt("mapsize");
                    } else {
                        c4469l.f12369k = 0;
                    }
                    c4470m.m11818a(c4469l);
                    arrayList.add(c4470m);
                }
                return arrayList;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: e */
    public ArrayList<C4467j> m11813e() {
        ArrayList<C4467j> arrayList;
        ArrayList<C4467j> arrayList2;
        AppBaseMap appBaseMap = this.f12356c;
        ArrayList<C4467j> arrayList3 = null;
        if (appBaseMap == null) {
            return null;
        }
        String strOnHotcityGet = appBaseMap.OnHotcityGet();
        ArrayList<C4467j> arrayList4 = new ArrayList<>();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strOnHotcityGet).optJSONArray("dataset");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int i9 = 0;
            while (i9 < jSONArrayOptJSONArray.length()) {
                C4467j c4467j = new C4467j();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i9);
                c4467j.f12349a = jSONObjectOptJSONObject.optInt("id");
                c4467j.f12350b = jSONObjectOptJSONObject.optString("name");
                c4467j.f12351c = jSONObjectOptJSONObject.optInt("mapsize");
                c4467j.f12352d = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                if (jSONObjectOptJSONObject.has(MapBundleKey.OfflineMapKey.OFFLINE_CHILD)) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                    ArrayList<C4467j> arrayList5 = new ArrayList<>();
                    int i10 = 0;
                    while (i10 < jSONArrayOptJSONArray2.length()) {
                        C4467j c4467j2 = new C4467j();
                        arrayList = arrayList3;
                        try {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i10);
                            c4467j2.f12349a = jSONObjectOptJSONObject2.optInt("id");
                            c4467j2.f12350b = jSONObjectOptJSONObject2.optString("name");
                            c4467j2.f12351c = jSONObjectOptJSONObject2.optInt("mapsize");
                            c4467j2.f12352d = jSONObjectOptJSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                            arrayList5.add(c4467j2);
                            i10++;
                            arrayList3 = arrayList;
                        } catch (JSONException e10) {
                            e = e10;
                            e.printStackTrace();
                            return arrayList;
                        }
                    }
                    arrayList2 = arrayList3;
                    c4467j.m11796a(arrayList5);
                } else {
                    arrayList2 = arrayList3;
                }
                arrayList4.add(c4467j);
                i9++;
                arrayList3 = arrayList2;
            }
            return arrayList4;
        } catch (JSONException e11) {
            e = e11;
            arrayList = arrayList3;
        }
    }

    /* renamed from: b */
    public void m11808b(InterfaceC4471n interfaceC4471n) {
        C4472o c4472o = this.f12357d;
        if (c4472o != null) {
            c4472o.m11821b(interfaceC4471n);
        }
    }

    /* renamed from: a */
    public boolean m11804a(int i9) {
        AppBaseMap appBaseMap = this.f12356c;
        if (appBaseMap == null || i9 < 0) {
            return false;
        }
        if (i9 <= 2000 || i9 == 2912 || i9 == 2911 || i9 == 9000) {
            return appBaseMap.OnRecordAdd(i9);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m11815f(int i9) {
        AppBaseMap appBaseMap = this.f12356c;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.OnRecordSuspend(0, true, i9);
    }

    /* renamed from: g */
    public boolean m11816g(int i9) {
        AppBaseMap appBaseMap = this.f12356c;
        if (appBaseMap == null || i9 < 0) {
            return false;
        }
        if (i9 <= 2000 || i9 == 2912 || i9 == 2911 || i9 == 9000) {
            return appBaseMap.OnRecordReload(i9, false);
        }
        return false;
    }

    /* renamed from: b */
    public C4470m m11806b(int i9) {
        String strOnRecordGetAt;
        AppBaseMap appBaseMap = this.f12356c;
        if (appBaseMap != null && i9 >= 0 && (strOnRecordGetAt = appBaseMap.OnRecordGetAt(i9)) != null && !strOnRecordGetAt.equals("")) {
            C4470m c4470m = new C4470m();
            C4469l c4469l = new C4469l();
            try {
                JSONObject jSONObject = new JSONObject(strOnRecordGetAt);
                if (jSONObject.length() == 0) {
                    return null;
                }
                int iOptInt = jSONObject.optInt("id");
                if (iOptInt > 2000 && iOptInt != 2912 && iOptInt != 2911 && iOptInt != 9000) {
                    return null;
                }
                c4469l.f12359a = iOptInt;
                c4469l.f12360b = jSONObject.optString("name");
                c4469l.f12361c = jSONObject.optString("pinyin");
                c4469l.f12362d = jSONObject.optString("headchar");
                c4469l.f12366h = jSONObject.optInt("mapoldsize");
                c4469l.f12367i = jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
                c4469l.f12370l = jSONObject.optInt("status");
                c4469l.f12365g = new GeoPoint(jSONObject.optInt("y"), jSONObject.optInt("x"));
                boolean z9 = true;
                if (jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE) != 1) {
                    z9 = false;
                }
                c4469l.f12368j = z9;
                c4469l.f12363e = jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_LEVEL);
                if (c4469l.f12368j) {
                    c4469l.f12369k = jSONObject.optInt("mapsize");
                } else {
                    c4469l.f12369k = 0;
                }
                c4469l.f12364f = jSONObject.optInt("ver");
                c4470m.m11818a(c4469l);
                return c4470m;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public boolean m11805a(boolean z9, boolean z10) {
        AppBaseMap appBaseMap = this.f12356c;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.OnRecordImport(z9, z10);
    }

    /* renamed from: a */
    public ArrayList<C4467j> m11802a(String str) throws JSONException {
        AppBaseMap appBaseMap;
        ArrayList<C4467j> arrayList;
        JSONArray jSONArrayOptJSONArray;
        ArrayList<C4467j> arrayList2;
        ArrayList<C4467j> arrayList3 = null;
        if (!str.equals("") && (appBaseMap = this.f12356c) != null) {
            String strOnSchcityGet = appBaseMap.OnSchcityGet(str);
            if (strOnSchcityGet == null || strOnSchcityGet.equals("")) {
                return null;
            }
            ArrayList<C4467j> arrayList4 = new ArrayList<>();
            try {
                JSONObject jSONObject = new JSONObject(strOnSchcityGet);
                if (jSONObject.length() == 0 || (jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset")) == null) {
                    return null;
                }
                int i9 = 0;
                while (i9 < jSONArrayOptJSONArray.length()) {
                    C4467j c4467j = new C4467j();
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i9);
                    int iOptInt = jSONObject2.optInt("id");
                    if (iOptInt <= 2000 || iOptInt == 2912 || iOptInt == 2911 || iOptInt == 9000) {
                        c4467j.f12349a = iOptInt;
                        c4467j.f12350b = jSONObject2.optString("name");
                        c4467j.f12351c = jSONObject2.optInt("mapsize");
                        c4467j.f12352d = jSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                        if (jSONObject2.has(MapBundleKey.OfflineMapKey.OFFLINE_CHILD)) {
                            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                            ArrayList<C4467j> arrayList5 = new ArrayList<>();
                            int i10 = 0;
                            while (i10 < jSONArrayOptJSONArray2.length()) {
                                C4467j c4467j2 = new C4467j();
                                arrayList = arrayList3;
                                try {
                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i10);
                                    c4467j2.f12349a = jSONObjectOptJSONObject.optInt("id");
                                    c4467j2.f12350b = jSONObjectOptJSONObject.optString("name");
                                    c4467j2.f12351c = jSONObjectOptJSONObject.optInt("mapsize");
                                    c4467j2.f12352d = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                                    arrayList5.add(c4467j2);
                                    i10++;
                                    arrayList3 = arrayList;
                                } catch (JSONException e10) {
                                    e = e10;
                                    e.printStackTrace();
                                    return arrayList;
                                }
                            }
                            arrayList2 = arrayList3;
                            c4467j.m11796a(arrayList5);
                        } else {
                            arrayList2 = arrayList3;
                        }
                        arrayList4.add(c4467j);
                    } else {
                        arrayList2 = arrayList3;
                    }
                    i9++;
                    arrayList3 = arrayList2;
                }
                return arrayList4;
            } catch (JSONException e11) {
                e = e11;
                arrayList = arrayList3;
            }
        }
        return null;
    }
}
