package com.umeng.commonsdk.framework;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.analytics.pro.C30779bv;
import com.umeng.analytics.pro.C30781bx;
import com.umeng.analytics.pro.C30841k;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.internal.C30902b;
import com.umeng.commonsdk.statistics.C30927b;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMEnvelopeBuild {
    public static boolean transmissionSendFlag;

    public static JSONObject buildEnvelopeWithExtHeader(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        return buildEnvelopeWithExtHeader(context, jSONObject, jSONObject2, UMServerURL.PATH_ANALYTICS, jSONObject.has("st") ? "t" : jSONObject2.has(C30777bt.f117951aA) ? "i" : "a", "9.8.0");
    }

    public static long getLastInstantBuildTime(Context context) {
        if (context == null) {
            return 0L;
        }
        return UMFrUtils.getLastInstantBuildTime(context.getApplicationContext());
    }

    public static long getLastSuccessfulBuildTime(Context context) {
        if (context == null) {
            return 0L;
        }
        return UMFrUtils.getLastSuccessfulBuildTime(context.getApplicationContext());
    }

    public static synchronized boolean getTransmissionSendFlag() {
        return transmissionSendFlag;
    }

    public static String imprintProperty(Context context, String str, String str2) {
        return context == null ? str2 : ImprintHandler.getImprintService(context.getApplicationContext()).m126237c().m126240a(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean isRet(Context context, UMLogDataProtocol.UMBusinessType uMBusinessType, boolean z11) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            boolean zIsOnline = UMFrUtils.isOnline(applicationContext);
            int iEnvelopeFileNumber = UMFrUtils.envelopeFileNumber(applicationContext);
            if (zIsOnline) {
                if (uMBusinessType == UMLogDataProtocol.UMBusinessType.U_INTERNAL) {
                    z11 = !UMFrUtils.hasEnvelopeFile(applicationContext, uMBusinessType);
                } else {
                    if (C30900a.m125969a()) {
                        UMWorkDispatch.sendDelayProcessMsg(C30900a.m125970b());
                    } else if (UMFrUtils.hasEnvelopeFile(applicationContext, uMBusinessType) || UMConfigure.needSendZcfgEnv(context)) {
                    }
                }
            }
            if (zIsOnline && iEnvelopeFileNumber > 0) {
                C30900a.m125975d();
            }
        }
        return z11;
    }

    public static long maxDataSpace(Context context) {
        if (context == null) {
            return 0L;
        }
        return C30927b.m126119a(context.getApplicationContext());
    }

    public static synchronized void setTransmissionSendFlag(boolean z11) {
        transmissionSendFlag = z11;
    }

    private static JSONObject add2CacheTable(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, String str3) {
        if (jSONObject != null && jSONObject2 != null) {
            C30841k c30841kM125646a = C30841k.m125646a(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            UUID uuidRandomUUID = UUID.randomUUID();
            ContentValues contentValues = new ContentValues();
            contentValues.put(C30781bx.f118113e, str2);
            contentValues.put(C30781bx.f118114f, c30841kM125646a.m125670c(jSONObject.toString()));
            contentValues.put(C30781bx.f118115g, c30841kM125646a.m125670c(jSONObject2.toString()));
            contentValues.put(C30781bx.f118116h, String.valueOf(jCurrentTimeMillis));
            contentValues.put(C30781bx.f118117i, uuidRandomUUID.toString());
            contentValues.put(C30781bx.f118118j, str);
            contentValues.put(C30781bx.f118119k, str3);
            C30779bv.m125369a(context).m125375a(C30781bx.f118111c, contentValues);
            if ("i".equalsIgnoreCase(str2)) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]inner业务，返回空 JSONObject。");
            } else if ("s".equalsIgnoreCase(str2)) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]分享业务 返回body。");
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("header", new JSONObject());
                    jSONObject3.put("share", jSONObject2.getJSONObject("share"));
                    return jSONObject3;
                } catch (JSONException unused) {
                }
            } else if (!"p".equalsIgnoreCase(str2)) {
                try {
                    if ("t".equalsIgnoreCase(str2)) {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]统计业务 半开报文，返回body。");
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put(C30927b.m126121a("header"), new JSONObject());
                        jSONObject4.put(C30927b.m126121a("analytics"), jSONObject2.getJSONObject("analytics"));
                        return jSONObject4;
                    }
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]统计业务 闭合报文，返回body。");
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put(C30927b.m126121a("header"), new JSONObject());
                    jSONObject5.put(C30927b.m126121a("analytics"), jSONObject2.getJSONObject("analytics"));
                    return jSONObject5;
                } catch (JSONException unused2) {
                    return jSONObject2;
                }
            }
            return new JSONObject();
        }
        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]构建信封传入 header 或 body 字段为空，直接返回");
        return null;
    }

    public static JSONObject buildSilentEnvelopeWithExtHeader(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        if (!UMUtils.isMainProgress(context)) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("exception", 120);
                    return jSONObject3;
                } catch (JSONException unused) {
                    return jSONObject3;
                }
            } catch (JSONException unused2) {
                return null;
            }
        }
        return new C30927b().m126129a(context.getApplicationContext(), jSONObject, jSONObject2, str);
    }

    public static JSONObject buildZeroEnvelopeWithExtHeader(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        if (!UMUtils.isMainProgress(context)) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("exception", 120);
                    return jSONObject3;
                } catch (JSONException unused) {
                    return jSONObject3;
                }
            } catch (JSONException unused2) {
                return null;
            }
        }
        return new C30927b().m126131b(context.getApplicationContext(), jSONObject, jSONObject2, str);
    }

    public static boolean isOnline(Context context) {
        boolean zNeedSendZcfgEnv = UMConfigure.needSendZcfgEnv(context);
        if (UMFrUtils.isOnline(context) && !zNeedSendZcfgEnv) {
            return true;
        }
        return false;
    }

    public static boolean isReadyBuild(Context context, UMLogDataProtocol.UMBusinessType uMBusinessType) {
        C30900a.m125966a(context);
        return isRet(context, uMBusinessType, false);
    }

    public static boolean isReadyBuildNew(Context context, UMLogDataProtocol.UMBusinessType uMBusinessType) {
        if (!getTransmissionSendFlag()) {
            return false;
        }
        return isRet(context, uMBusinessType, false);
    }

    public static boolean isReadyBuildStateless() {
        if (!getTransmissionSendFlag()) {
            return false;
        }
        return true;
    }

    public static void registerNetReceiver(Context context) {
        C30900a.m125972b(context);
    }

    public static void sendProcessNextMsgOnce() {
        C30900a.m125975d();
    }

    public static JSONObject buildEnvelopeWithExtHeader(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, String str3) {
        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]业务发起构建普通有状态信封请求。");
        if (TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("exception", 121);
                    return jSONObject3;
                } catch (JSONException unused) {
                    return jSONObject3;
                }
            } catch (JSONException unused2) {
                return null;
            }
        }
        if (!UMUtils.isMainProgress(context)) {
            try {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("exception", 120);
                    return jSONObject4;
                } catch (JSONException unused3) {
                    return jSONObject4;
                }
            } catch (JSONException unused4) {
                return null;
            }
        }
        if (UMConfigure.needSendZcfgEnv(context)) {
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]零号报文应答数据 未获取到，写入二级缓存");
            return add2CacheTable(context, jSONObject, jSONObject2, str, str2, str3);
        }
        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]零号报文应答数据 已获取到，判断二级缓存是否为空");
        if (C30779bv.m125369a(context).m125380c()) {
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存为空，直接打信封");
            return new C30927b().m126130a(context.getApplicationContext(), jSONObject, jSONObject2, str, str2, str3);
        }
        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存不为空，写入二级缓存");
        JSONObject jSONObjectAdd2CacheTable = add2CacheTable(context, jSONObject, jSONObject2, str, str2, str3);
        if (!UMWorkDispatch.eventHasExist(32785)) {
            UMWorkDispatch.sendEvent(context, 32785, C30902b.m125986a(context).m125987a(), null);
        }
        return jSONObjectAdd2CacheTable;
    }
}
