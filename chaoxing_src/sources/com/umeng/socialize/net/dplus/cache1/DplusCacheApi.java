package com.umeng.socialize.net.dplus.cache1;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import com.umeng.socialize.net.dplus.p464db.DBConfig;
import com.umeng.socialize.net.dplus.p464db.DBManager;
import com.umeng.socialize.p461c.p463b.C31355a;
import com.umeng.socialize.utils.ContextUtil;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.UmengText;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DplusCacheApi {

    /* renamed from: a */
    private static final String f120801a = "DplusCacheApi";

    /* renamed from: b */
    private HandlerThread f120802b;

    /* renamed from: c */
    private Handler f120803c;

    /* renamed from: d */
    private final int f120804d;

    /* renamed from: e */
    private ArrayList<Integer> f120805e;

    /* renamed from: f */
    private ArrayList<Integer> f120806f;

    /* renamed from: g */
    private ArrayList<Integer> f120807g;

    /* renamed from: h */
    private ArrayList<Integer> f120808h;

    /* renamed from: i */
    private ArrayList<Integer> f120809i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SingletonHolder {

        /* renamed from: a */
        private static final DplusCacheApi f120826a = new DplusCacheApi();

        private SingletonHolder() {
        }
    }

    private DplusCacheApi() {
        this.f120804d = 1048576;
        this.f120805e = new ArrayList<>();
        this.f120806f = new ArrayList<>();
        this.f120807g = new ArrayList<>();
        this.f120808h = new ArrayList<>();
        this.f120809i = new ArrayList<>();
        HandlerThread handlerThread = new HandlerThread(f120801a, 10);
        this.f120802b = handlerThread;
        handlerThread.start();
        this.f120803c = new Handler(this.f120802b.getLooper());
    }

    /* renamed from: a */
    private static JSONObject m127159a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("s_sdk_v", "7.3.7");
        jSONObject.put(CommonNetImpl.PCV, SocializeConstants.PROTOCOL_VERSON);
        return jSONObject;
    }

    public void cleanCache(final Context context) {
        this.f120803c.post(new Runnable() { // from class: com.umeng.socialize.net.dplus.cache1.DplusCacheApi.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C31355a.m127100a(context);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void closeDBConnection(final Context context) {
        this.f120803c.post(new Runnable() { // from class: com.umeng.socialize.net.dplus.cache1.DplusCacheApi.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                DBManager.get(context).closeDatabase();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void deleteAll(Context context) {
        this.f120803c.post(new Runnable() { // from class: com.umeng.socialize.net.dplus.cache1.DplusCacheApi.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                DBManager.get(ContextUtil.getContext()).deleteTable("stats");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void deleteFile(final Context context) {
        this.f120803c.post(new Runnable() { // from class: com.umeng.socialize.net.dplus.cache1.DplusCacheApi.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (DplusCacheApi.this.f120805e.size() > 0) {
                    DBManager.get(context).delete(DplusCacheApi.this.f120805e, "s_e");
                    DplusCacheApi.this.f120805e.clear();
                }
                if (DplusCacheApi.this.f120806f.size() > 0) {
                    DBManager.get(context).delete(DplusCacheApi.this.f120806f, "auth");
                    DplusCacheApi.this.f120806f.clear();
                }
                if (DplusCacheApi.this.f120808h.size() > 0) {
                    DBManager.get(context).delete(DplusCacheApi.this.f120808h, "dau");
                    DplusCacheApi.this.f120808h.clear();
                }
                if (DplusCacheApi.this.f120807g.size() > 0) {
                    DBManager.get(context).delete(DplusCacheApi.this.f120807g, "userinfo");
                    DplusCacheApi.this.f120807g.clear();
                }
                if (DplusCacheApi.this.f120809i.size() > 0) {
                    DBManager.get(context).delete(DplusCacheApi.this.f120809i, "stats");
                    DplusCacheApi.this.f120809i.clear();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void deleteFileAsnc(Context context) {
        if (this.f120805e.size() > 0) {
            DBManager.get(context).delete(this.f120805e, "s_e");
            this.f120805e.clear();
        }
        if (this.f120806f.size() > 0) {
            DBManager.get(context).delete(this.f120806f, "auth");
            this.f120806f.clear();
        }
        if (this.f120808h.size() > 0) {
            DBManager.get(context).delete(this.f120808h, "dau");
            this.f120808h.clear();
        }
        if (this.f120807g.size() > 0) {
            DBManager.get(context).delete(this.f120807g, "userinfo");
            this.f120807g.clear();
        }
        if (this.f120809i.size() > 0) {
            DBManager.get(context).delete(this.f120809i, "stats");
            this.f120809i.clear();
        }
    }

    public void readFile(final Context context, final int i11, final DplusCacheListener dplusCacheListener) {
        this.f120803c.post(new Runnable() { // from class: com.umeng.socialize.net.dplus.cache1.DplusCacheApi.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                double d11;
                JSONArray jSONArray;
                JSONArray jSONArray2;
                JSONArray jSONArray3;
                JSONArray jSONArray4;
                JSONArray jSONArraySelect;
                NBSRunnableInstrumentation.preRunMethod(this);
                double dCheckFile = DplusCacheApi.checkFile();
                if (dCheckFile >= 5242880.0d) {
                    DBManager.get(ContextUtil.getContext()).deleteTable("stats");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                boolean z11 = 1048576.0d <= dCheckFile + 24576.0d;
                JSONObject jSONObject = new JSONObject();
                try {
                    new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONArray jSONArraySelect2 = DBManager.get(context).select("s_e", DplusCacheApi.this.f120805e, 1047552.0d, z11);
                    double length = jSONArraySelect2.toString().getBytes().length + 1024.0d;
                    JSONArray jSONArraySelect3 = DBManager.get(context).select("auth", DplusCacheApi.this.f120806f, 1048576.0d - length, z11);
                    double length2 = length + jSONArraySelect3.toString().getBytes().length;
                    JSONArray jSONArraySelect4 = DBManager.get(context).select("userinfo", DplusCacheApi.this.f120807g, 1048576.0d - length2, z11);
                    double length3 = length2 + jSONArraySelect4.toString().getBytes().length;
                    JSONArray jSONArraySelect5 = DBManager.get(context).select("dau", DplusCacheApi.this.f120808h, 1048576.0d - length3, z11);
                    double length4 = length3 + jSONArraySelect5.toString().getBytes().length;
                    double dCheckFile2 = DplusCacheApi.checkFile();
                    if (jSONArraySelect5.length() != 0) {
                        jSONObject2.put("dau", jSONArraySelect5);
                    }
                    if (jSONArraySelect2.length() != 0) {
                        jSONObject2.put("s_e", jSONArraySelect2);
                    }
                    if (jSONArraySelect3.length() != 0) {
                        jSONArray = jSONArraySelect3;
                        jSONObject2.put("auth", jSONArray);
                    } else {
                        jSONArray = jSONArraySelect3;
                    }
                    if (jSONArraySelect4.length() != 0) {
                        d11 = 1048576.0d;
                        jSONArray2 = jSONArraySelect4;
                        try {
                            jSONObject2.put("userinfo", jSONArray2);
                        } catch (JSONException e11) {
                            e = e11;
                            SLog.error(UmengText.CACHE.CACHEFILE, e);
                            if (jSONObject != null) {
                                dplusCacheListener.onResult(null);
                            }
                            dplusCacheListener.onResult(jSONObject);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    } else {
                        d11 = 1048576.0d;
                        jSONArray2 = jSONArraySelect4;
                    }
                    JSONArray jSONArray5 = new JSONArray();
                    if (dCheckFile2 >= 524288.0d || i11 == 24583) {
                        double d12 = d11 - length4;
                        jSONArray3 = jSONArray;
                        jSONArray4 = jSONArraySelect5;
                        jSONArraySelect = DBManager.get(context).select("stats", DplusCacheApi.this.f120809i, d12, z11);
                        if (jSONArraySelect.length() != 0) {
                            jSONObject2.put("stats", jSONArraySelect);
                        }
                    } else {
                        jSONArray4 = jSONArraySelect5;
                        jSONArraySelect = jSONArray5;
                        jSONArray3 = jSONArray;
                    }
                    jSONObject.put("share", jSONObject2);
                    if (jSONArraySelect2.length() == 0 && jSONArray3.length() == 0 && jSONArray2.length() == 0 && jSONArray4.length() == 0) {
                        if (jSONArraySelect.length() == 0) {
                            jSONObject = null;
                        }
                    }
                } catch (JSONException e12) {
                    e = e12;
                    d11 = 1048576.0d;
                }
                if (jSONObject != null && jSONObject.toString().getBytes().length > d11) {
                    dplusCacheListener.onResult(null);
                }
                dplusCacheListener.onResult(jSONObject);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public JSONObject readFileAsnc(Context context, int i11) {
        double d11;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        JSONArray jSONArraySelect;
        double dCheckFile = checkFile();
        if (dCheckFile >= 5242880.0d) {
            DBManager.get(ContextUtil.getContext()).deleteTable("stats");
            return null;
        }
        boolean z11 = 1048576.0d <= dCheckFile + 24576.0d;
        JSONObject jSONObject = new JSONObject();
        try {
            new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArraySelect2 = DBManager.get(context).select("s_e", this.f120805e, 1047552.0d, z11);
            double length = jSONArraySelect2.toString().getBytes().length + 1024.0d;
            JSONArray jSONArraySelect3 = DBManager.get(context).select("auth", this.f120806f, 1048576.0d - length, z11);
            double length2 = length + jSONArraySelect3.toString().getBytes().length;
            JSONArray jSONArraySelect4 = DBManager.get(context).select("userinfo", this.f120807g, 1048576.0d - length2, z11);
            double length3 = length2 + jSONArraySelect4.toString().getBytes().length;
            JSONArray jSONArraySelect5 = DBManager.get(context).select("dau", this.f120808h, 1048576.0d - length3, z11);
            double length4 = length3 + jSONArraySelect5.toString().getBytes().length;
            double dCheckFile2 = checkFile();
            if (jSONArraySelect5.length() != 0) {
                jSONObject2.put("dau", jSONArraySelect5);
            }
            if (jSONArraySelect2.length() != 0) {
                jSONObject2.put("s_e", jSONArraySelect2);
            }
            if (jSONArraySelect3.length() != 0) {
                jSONArray = jSONArraySelect3;
                jSONObject2.put("auth", jSONArray);
            } else {
                jSONArray = jSONArraySelect3;
            }
            if (jSONArraySelect4.length() != 0) {
                d11 = 1048576.0d;
                jSONArray2 = jSONArraySelect4;
                try {
                    jSONObject2.put("userinfo", jSONArray2);
                } catch (JSONException e11) {
                    e = e11;
                    SLog.error(UmengText.CACHE.CACHEFILE, e);
                    if (jSONObject != null) {
                    }
                    return jSONObject;
                }
            } else {
                d11 = 1048576.0d;
                jSONArray2 = jSONArraySelect4;
            }
            JSONArray jSONArray5 = new JSONArray();
            if (dCheckFile2 >= 524288.0d || i11 == 24583) {
                double d12 = d11 - length4;
                jSONArray3 = jSONArray;
                jSONArray4 = jSONArraySelect5;
                jSONArraySelect = DBManager.get(context).select("stats", this.f120809i, d12, z11);
                if (jSONArraySelect.length() != 0) {
                    jSONObject2.put("stats", jSONArraySelect);
                }
            } else {
                jSONArray4 = jSONArraySelect5;
                jSONArraySelect = jSONArray5;
                jSONArray3 = jSONArray;
            }
            jSONObject.put("share", jSONObject2);
            if (jSONArraySelect2.length() == 0 && jSONArray3.length() == 0 && jSONArray2.length() == 0 && jSONArray4.length() == 0) {
                if (jSONArraySelect.length() == 0) {
                    jSONObject = null;
                }
            }
        } catch (JSONException e12) {
            e = e12;
            d11 = 1048576.0d;
        }
        if (jSONObject != null || jSONObject.toString().getBytes().length <= d11) {
            return jSONObject;
        }
        return null;
    }

    public void saveFile(final Context context, final JSONObject jSONObject, final int i11, final DplusCacheListener dplusCacheListener) {
        this.f120803c.post(new Runnable() { // from class: com.umeng.socialize.net.dplus.cache1.DplusCacheApi.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                switch (i11) {
                    case 24577:
                        DBManager.get(context).insertDau(jSONObject);
                        break;
                    case 24578:
                        DBManager.get(context).insertS_E(jSONObject);
                        break;
                    case SocializeConstants.AUTH_EVENT /* 24579 */:
                        DBManager.get(context).insertAuth(jSONObject);
                        break;
                    case SocializeConstants.GET_EVENT /* 24580 */:
                        DBManager.get(context).insertUserInfo(jSONObject);
                        break;
                    case SocializeConstants.SAVE_STATS_EVENT /* 24581 */:
                    case SocializeConstants.SEND_DAU_STATS_EVENT /* 24583 */:
                        DBManager.get(context).insertStats(jSONObject);
                        break;
                    case SocializeConstants.CHECK_STATS_EVENT /* 24582 */:
                    default:
                        DBManager.get(context).insertStats(jSONObject);
                        break;
                }
                dplusCacheListener.onResult(null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static double checkFile() {
        File dataFile = ContextUtil.getDataFile(DBConfig.DB_NAME);
        if (dataFile == null || !dataFile.exists()) {
            return 0.0d;
        }
        return dataFile.length();
    }

    public static final DplusCacheApi getInstance() {
        return SingletonHolder.f120826a;
    }

    public void deleteAllAsnc(Context context) {
        DBManager.get(ContextUtil.getContext()).deleteTable("stats");
    }
}
