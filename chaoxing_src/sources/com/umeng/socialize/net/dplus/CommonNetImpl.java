package com.umeng.socialize.net.dplus;

import android.content.Context;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.net.dplus.p464db.DBConfig;
import com.umeng.socialize.net.dplus.p464db.DBManager;
import com.umeng.socialize.p459a.C31343j;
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
public class CommonNetImpl implements UMLogDataProtocol {
    public static final String AID = "aid";

    /* renamed from: AM */
    public static final String f120782AM = "am";

    /* renamed from: AS */
    public static final String f120783AS = "as";

    /* renamed from: AT */
    public static final String f120784AT = "at";
    public static final String AUTH = "auth";
    public static final String A_B = "a_b";
    public static final String CANCEL = "cancel";
    public static final String CONTENT = "content";
    public static final String DAU = "dau";
    public static final String E_M = "e_m";
    public static final String FAIL = "fail";
    public static final int FLAG_AUTH = 268435456;
    public static final int FLAG_SHARE = 536870912;
    public static final int FLAG_SHARE_EDIT = 16777216;
    public static final int FLAG_SHARE_JUMP = 33554432;
    public static final String HEADER = "header";
    public static final String IMEI = "imei";
    public static final int MAX_FILE_SIZE_IN_KB = 65536;
    public static final int MAX_SEND_SIZE_IN_KB = 524288;
    public static final int MAX_SIZE_IN_KB = 5242880;
    public static final String MENUBG = "menubg";
    public static final String NAME = "name";
    public static final String PCV = "s_pcv";

    /* renamed from: PF */
    public static final String f120785PF = "pf";
    public static final String POSITION = "position";
    public static final String RESULT = "result";
    public static final String SDKT = "sdkt";
    public static final String SDKVERSON = "s_sdk_v";
    public static final String SHARE = "share";
    public static final String SHARETYPE = "s_t";

    /* renamed from: SM */
    public static final String f120786SM = "sm";
    public static final String STATS = "stats";
    public static final String STATS_TAG = "stats";
    public static final String STYPE = "stype";
    public static final String SUCCESS = "success";
    public static final String S_A_E = "s_a_e";
    public static final String S_A_S = "s_a_s";
    public static final String S_DAU = "s_dau";
    public static final String S_E = "s_e";
    public static final String S_I = "s_i";
    public static final String S_I_E = "s_i_e";
    public static final String S_I_S = "s_i_s";
    public static final String S_S_E = "s_s_e";
    public static final String S_S_S = "s_s_s";
    public static final String TAG = "tag";

    /* renamed from: TS */
    public static final String f120787TS = "ts";
    public static final String UID = "uid";
    public static final String UMID = "umid";
    public static final String UNIONID = "unionid";
    public static final String USERINFO = "userinfo";
    public static final String U_C = "u_c";
    public static final String click_key = "at";
    private static boolean isSendStats;
    private static CommonNetImpl singleton;
    private Context mConetxt;
    private final int MAX_SIZE = 1048576;
    private ArrayList<Integer> shareList = new ArrayList<>();
    private ArrayList<Integer> authList = new ArrayList<>();
    private ArrayList<Integer> infoList = new ArrayList<>();
    private ArrayList<Integer> dauList = new ArrayList<>();
    private ArrayList<Integer> statsList = new ArrayList<>();

    private JSONObject constructHeader() {
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("s_sdk_v", "7.3.7");
                jSONObject.put(PCV, SocializeConstants.PROTOCOL_VERSON);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j11) {
        return null;
    }

    private void clearAllList() {
        this.shareList.clear();
        this.authList.clear();
        this.infoList.clear();
        this.dauList.clear();
        this.statsList.clear();
    }

    public static CommonNetImpl get(Context context) {
        if (singleton == null) {
            singleton = new CommonNetImpl(context);
        }
        return singleton;
    }

    private void saveFile(Object obj, int i11) {
        if (obj != null && (obj instanceof JSONObject)) {
            JSONObject jSONObject = (JSONObject) obj;
            switch (i11) {
                case 24577:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> Share: DAU_EVENT");
                    DBManager.get(this.mConetxt).insertDau(jSONObject);
                    break;
                case 24578:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> Share: SHARE_EVENT");
                    DBManager.get(this.mConetxt).insertS_E(jSONObject);
                    break;
                case SocializeConstants.AUTH_EVENT /* 24579 */:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> Share: AUTH_EVENT");
                    DBManager.get(this.mConetxt).insertAuth(jSONObject);
                    break;
                case SocializeConstants.GET_EVENT /* 24580 */:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> Share: GET_EVENT");
                    DBManager.get(this.mConetxt).insertUserInfo(jSONObject);
                    break;
                case SocializeConstants.SAVE_STATS_EVENT /* 24581 */:
                case SocializeConstants.SEND_DAU_STATS_EVENT /* 24583 */:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> Share: SAVE_STATS_EVENT");
                    DBManager.get(this.mConetxt).insertStats(jSONObject);
                    break;
                case SocializeConstants.CHECK_STATS_EVENT /* 24582 */:
                default:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> Share: default case.");
                    DBManager.get(this.mConetxt).insertStats(jSONObject);
                    break;
            }
            if (UMWorkDispatch.eventHasExist(SocializeConstants.BUILD_ENVELOPE)) {
                return;
            }
            UMWorkDispatch.sendEvent(this.mConetxt, SocializeConstants.BUILD_ENVELOPE, this, null);
        }
    }

    public void deleteData(Context context) {
        if (this.shareList.size() > 0) {
            DBManager.get(context).delete(this.shareList, "s_e");
            this.shareList.clear();
        }
        if (this.authList.size() > 0) {
            DBManager.get(context).delete(this.authList, "auth");
            this.authList.clear();
        }
        if (this.dauList.size() > 0) {
            DBManager.get(context).delete(this.dauList, "dau");
            this.dauList.clear();
        }
        if (this.infoList.size() > 0) {
            DBManager.get(context).delete(this.infoList, "userinfo");
            this.infoList.clear();
        }
        if (this.statsList.size() > 0) {
            DBManager.get(context).delete(this.statsList, "stats");
            this.statsList.clear();
        }
    }

    public JSONObject readData(Context context, int i11) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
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
            JSONArray jSONArraySelect = DBManager.get(context).select("s_e", this.shareList, 1047552.0d, z11);
            double length = jSONArraySelect.toString().getBytes().length + 1024.0d;
            JSONArray jSONArraySelect2 = DBManager.get(context).select("auth", this.authList, 1048576.0d - length, z11);
            double length2 = length + jSONArraySelect2.toString().getBytes().length;
            JSONArray jSONArraySelect3 = DBManager.get(context).select("userinfo", this.infoList, 1048576.0d - length2, z11);
            double length3 = length2 + jSONArraySelect3.toString().getBytes().length;
            JSONArray jSONArraySelect4 = DBManager.get(context).select("dau", this.dauList, 1048576.0d - length3, z11);
            JSONArray jSONArraySelect5 = DBManager.get(context).select("stats", this.statsList, 1048576.0d - (length3 + jSONArraySelect4.toString().getBytes().length), z11);
            int length4 = jSONArraySelect5.toString().getBytes().length;
            checkFile();
            if (jSONArraySelect4.length() != 0) {
                jSONObject2.put("dau", jSONArraySelect4);
            }
            if (jSONArraySelect.length() != 0) {
                jSONObject2.put("s_e", jSONArraySelect);
            }
            if (jSONArraySelect2.length() != 0) {
                jSONArray = jSONArraySelect2;
                jSONObject2.put("auth", jSONArray);
            } else {
                jSONArray = jSONArraySelect2;
            }
            if (jSONArraySelect3.length() != 0) {
                jSONArray2 = jSONArraySelect3;
                jSONObject2.put("userinfo", jSONArray2);
            } else {
                jSONArray2 = jSONArraySelect3;
            }
            if (jSONArraySelect5.length() != 0) {
                jSONObject2.put("stats", jSONArraySelect5);
            }
            jSONObject.put("share", jSONObject2);
            if (jSONArraySelect.length() == 0 && jSONArray.length() == 0 && jSONArray2.length() == 0 && jSONArraySelect4.length() == 0) {
                if (jSONArraySelect5.length() == 0) {
                    jSONObject = null;
                }
            }
        } catch (JSONException e11) {
            SLog.error(UmengText.CACHE.CACHEFILE, e11);
        }
        if (jSONObject == null || jSONObject.toString().getBytes().length <= 1048576.0d) {
            return jSONObject;
        }
        return null;
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void workEvent(Object obj, int i11) {
        switch (i11) {
            case SocializeConstants.REGIST_TO_WORK_QUEUE /* 24592 */:
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> Share: REGIST_TO_WORK_QUEUE");
                break;
            case SocializeConstants.BUILD_ENVELOPE /* 24593 */:
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> Share: BUILD_ENVELOPE");
                JSONObject jSONObjectConstructHeader = constructHeader();
                if (jSONObjectConstructHeader != null) {
                    JSONObject data = readData(this.mConetxt, i11);
                    if (data != null) {
                        JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(this.mConetxt, jSONObjectConstructHeader, data, "umpx_share", "s", "7.3.7");
                        if (jSONObjectBuildEnvelopeWithExtHeader != null) {
                            if (jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> Share: 构建信封失败!");
                                if (data.optInt("exception") != 101) {
                                    deleteData(this.mConetxt);
                                }
                            } else {
                                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> Share: 构建信封成功，删除本地数据!");
                                deleteData(this.mConetxt);
                            }
                        }
                    } else {
                        SLog.m127187E(UmengText.NET.BODYNULL);
                    }
                    clearAllList();
                    break;
                }
                break;
            case SocializeConstants.AZX_TRIGGER /* 24594 */:
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> Share: AZX_TRIGGER");
                try {
                    C31343j.m127008a();
                    break;
                } catch (Throwable th2) {
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> Share: AZX_TASK invoke exception!");
                    th2.printStackTrace();
                    return;
                }
            default:
                saveFile(obj, i11);
                break;
        }
    }

    private CommonNetImpl(Context context) {
        this.mConetxt = context;
    }

    private static double checkFile() {
        File dataFile = ContextUtil.getDataFile(DBConfig.DB_NAME);
        if (dataFile == null || !dataFile.exists()) {
            return 0.0d;
        }
        return dataFile.length();
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
    }
}
