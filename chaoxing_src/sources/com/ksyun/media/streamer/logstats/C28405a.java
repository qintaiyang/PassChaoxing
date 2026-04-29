package com.ksyun.media.streamer.logstats;

import android.content.Context;
import android.os.Build;
import com.ksy.statlibrary.log.LogClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.logstats.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28405a {
    /* renamed from: a */
    public static JSONObject m114368a(Context context) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("sdk_type", StatsConstant.SDK_TYPE_VALUE);
                jSONObject2.put("sdk_ver", StatsConstant.SDK_VERSION_VALUE);
                jSONObject2.put("platform", "android");
                jSONObject2.put("os_ver", Build.VERSION.RELEASE);
                if (context != null) {
                    jSONObject2.put("pkg", context.getPackageName());
                } else {
                    jSONObject2.put("pkg", "UNKNOWN");
                }
                jSONObject2.put("dev_model", Build.MODEL);
                String strM114436a = C28407c.m114436a(context);
                if (strM114436a != null) {
                    jSONObject2.put("dev_id", strM114436a);
                } else {
                    jSONObject2.put("dev_id", "UNKNOWN");
                }
                jSONObject2.put("log_ver", LogClient.getInstance().getBuildVersion());
                jSONObject2.put("log_vn", 102);
                return jSONObject2;
            } catch (JSONException e11) {
                e = e11;
                jSONObject = jSONObject2;
                e.printStackTrace();
                return jSONObject;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: b */
    public static JSONObject m114382b(Context context) {
        return m114368a(context);
    }

    /* renamed from: c */
    private static int m114383c(int i11) {
        int iM114425o = i11 - C28406b.m114396a().m114425o();
        C28406b.m114396a().m114411d(i11);
        return iM114425o;
    }

    /* renamed from: b */
    public static JSONObject m114381b(long j11, Context context, String... strArr) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 100);
            jSONObject.put("body_type", StatsConstant.BODY_TYPE_AUDIO_FILTER);
            if (strArr.length > 0) {
                StringBuilder sb2 = new StringBuilder(strArr[0]);
                if (strArr.length > 1) {
                    for (int i11 = 1; i11 < strArr.length; i11++) {
                        if (strArr[i11] != null) {
                            sb2.append("_");
                            sb2.append(strArr[i11]);
                        }
                    }
                }
                jSONObject.put("net_type", C28407c.m114443b(context));
                jSONObject.put(StatsConstant.AUDIO_FILTER_TYPE, sb2.toString());
            }
            jSONObject.put("date", j11);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    private static long m114385c(long j11) {
        long jM114431u = j11 - C28406b.m114396a().m114431u();
        C28406b.m114396a().m114412d(j11);
        return jM114431u;
    }

    /* renamed from: d */
    private static int m114386d(int i11) {
        return Math.min(i11, C28406b.m114396a().m114430t());
    }

    /* renamed from: e */
    private static int m114387e(int i11) {
        int iM114430t = C28406b.m114396a().m114430t();
        C28406b.m114396a().m114416f(i11);
        return Math.max(i11, iM114430t);
    }

    /* renamed from: f */
    private static int m114388f(int i11) {
        int iM114421k = i11 - C28406b.m114396a().m114421k();
        C28406b.m114396a().m114403a(i11);
        return iM114421k / 5;
    }

    /* renamed from: c */
    private static long m114384c() {
        return C28406b.m114396a().m114415f();
    }

    /* renamed from: b */
    private static int m114379b(int i11) {
        int iM114424n = i11 - C28406b.m114396a().m114424n();
        C28406b.m114396a().m114408c(i11);
        return iM114424n;
    }

    /* renamed from: a */
    public static JSONObject m114375a(String str, String str2, String str3, Context context, String str4, long j11) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_id", str2);
            jSONObject.put("type", 100);
            jSONObject.put("body_type", StatsConstant.BODY_TYPE_START_STREAMING);
            jSONObject.put("action_id", str3);
            jSONObject.put("streamId", str3);
            jSONObject.put("url", str);
            jSONObject.put(StatsConstant.STREAM_STATUS, "ok");
            jSONObject.put("net_type", C28407c.m114443b(context));
            jSONObject.put("net_des", C28407c.m114445c(context));
            if (str4 == null) {
                str4 = "unknown";
            }
            jSONObject.put("serverIp", str4);
            jSONObject.put("date", j11);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: b */
    private static long m114380b(long j11) {
        long jM114429s = j11 - C28406b.m114396a().m114429s();
        C28406b.m114396a().m114409c(j11);
        return jM114429s;
    }

    /* renamed from: b */
    private static int m114378b() {
        return C28406b.m114396a().m114419i();
    }

    /* renamed from: a */
    public static JSONObject m114376a(String str, String str2, String str3, Context context, String str4, boolean z11, int i11, long j11, int i12, long j12) {
        JSONObject jSONObject = new JSONObject();
        try {
            float fM114363a = m114363a(z11, i11);
            jSONObject.put("_id", str2);
            jSONObject.put("type", 100);
            jSONObject.put("body_type", "event");
            jSONObject.put(StatsConstant.EVENT_TYPE, StatsConstant.EVENT_TYPE_AUTO_BITRATE);
            jSONObject.put("action_id", str3);
            jSONObject.put("streamId", str3);
            jSONObject.put("url", str);
            if (z11) {
                jSONObject.put(StatsConstant.STREAM_STATUS, StatsConstant.EVENT_TYPE_SUB_AUTOBITRATE_RAISE);
            } else {
                jSONObject.put(StatsConstant.STREAM_STATUS, StatsConstant.EVENT_TYPE_SUB_AUTOBITRATE_DROP);
            }
            jSONObject.put(StatsConstant.EVENT_AUTOBITRATE_THRESHOLD, fM114363a);
            jSONObject.put(StatsConstant.EVENT_AUTOBITRATE_BANDWIDTH, j11);
            jSONObject.put("net_type", C28407c.m114443b(context));
            jSONObject.put("net_des", C28407c.m114445c(context));
            if (str4 == null) {
                str4 = "unknown";
            }
            jSONObject.put("serverIp", str4);
            if (i12 == 0) {
                jSONObject.put(StatsConstant.BW_ESTIMATE_MODE, "default");
            } else if (i12 == 1) {
                jSONObject.put(StatsConstant.BW_ESTIMATE_MODE, StatsConstant.BW_EST_STRATEGY_NEGATIVE);
            }
            jSONObject.put("date", j12);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: a */
    public static JSONObject m114371a(String str, String str2, int i11, long j11, int i12, int i13, long j12) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_id", str);
            jSONObject.put("type", 100);
            jSONObject.put("body_type", StatsConstant.BODY_TYPE_NETWORKING_STATUS);
            jSONObject.put("action_id", str2);
            jSONObject.put("streamId", str2);
            jSONObject = m114377a(jSONObject, j11);
            jSONObject.put(StatsConstant.DROP_FRAME_COUNT, m114365a(i12 + i13));
            jSONObject.put(StatsConstant.DROP_FRAME_COUNT_AM, m114379b(i12));
            jSONObject.put(StatsConstant.DROP_FRAME_COUNT_BM, m114383c(i13));
            jSONObject.put(StatsConstant.SEND_SLOW_COUNT, m114364a());
            jSONObject.put(StatsConstant.UPLOAD_SPEED, m114388f(i11));
            jSONObject.put(StatsConstant.NETWORK_STAT_FREQUENCY, 5000);
            jSONObject.put("date", j12);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: a */
    public static JSONObject m114369a(String str, long j11, long j12, int i11, int i12, int i13, long j13) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 100);
            jSONObject.put("body_type", StatsConstant.BODY_TYPE_WLD_UPLOAD);
            jSONObject.put("streamId", str);
            jSONObject.put(StatsConstant.END_ROLE, StatsConstant.BODY_TYPE_END_TYPE);
            jSONObject.put(StatsConstant.END_ROLE, StatsConstant.BODY_TYPE_END_TYPE);
            jSONObject.put(StatsConstant.PTS, j11);
            jSONObject.put(StatsConstant.PTS_DIFF, m114366a(j11));
            jSONObject.put(StatsConstant.AUDIO_DURATION, m114385c(j12));
            jSONObject.put(StatsConstant.TIME_COST, m114380b(j13));
            jSONObject.put(StatsConstant.VIDEO_FRAME_NUM, i11);
            jSONObject.put(StatsConstant.AUDIO_DELAY_MIN, m114386d(i13));
            jSONObject.put(StatsConstant.AUDIO_DELAY_MAX, m114387e(i13));
            jSONObject.put(StatsConstant.ENCODE_DELAY, i12);
            jSONObject.put(StatsConstant.SEND_DELAY, i13);
            jSONObject.put("date", j13);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: a */
    public static JSONObject m114373a(String str, String str2, String str3, int i11, int i12, long j11) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_id", str);
            jSONObject.put("type", 100);
            jSONObject.put("body_type", StatsConstant.BODY_TYPE_CONNECTION_STATUS);
            jSONObject.put("action_id", str2);
            jSONObject.put("streamId", str2);
            jSONObject.put(StatsConstant.DNS_PARSE_TIME, i11);
            jSONObject.put(StatsConstant.DNS_IP, str3);
            jSONObject.put("connectDt", i12);
            jSONObject.put("date", j11);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static JSONObject m114374a(String str, String str2, String str3, Context context, int i11, String str4, long j11) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_id", str2);
            jSONObject.put("type", 100);
            jSONObject.put("body_type", StatsConstant.BODY_TYPE_START_STREAMING);
            jSONObject.put("action_id", str3);
            jSONObject.put("streamId", str3);
            jSONObject.put("url", str);
            jSONObject.put(StatsConstant.STREAM_STATUS, "fail");
            jSONObject.put("fail_code", i11);
            jSONObject.put("net_type", C28407c.m114443b(context));
            jSONObject.put("net_des", C28407c.m114445c(context));
            if (str4 == null) {
                str4 = "unknown";
            }
            jSONObject.put("serverIp", str4);
            jSONObject.put("date", j11);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static JSONObject m114372a(String str, String str2, Context context, int i11, int i12, long j11, int i13, int i14, long j12) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_id", str);
            jSONObject.put("type", 100);
            jSONObject.put("body_type", StatsConstant.BODY_TYPE_END_STREAMING);
            jSONObject.put("action_id", str2);
            jSONObject.put("streamId", str2);
            jSONObject.put(StatsConstant.STREAM_TIME_LENGTH, m114384c());
            jSONObject.put(StatsConstant.SEND_SLOW_COUNT, m114378b());
            jSONObject.put(StatsConstant.DROP_FRAME_COUNT, i13 + i14);
            jSONObject.put(StatsConstant.DROP_FRAME_COUNT_AM, i13);
            jSONObject.put(StatsConstant.DROP_FRAME_COUNT_BM, i14);
            jSONObject.put("net_type", C28407c.m114443b(context));
            jSONObject.put("net_des", C28407c.m114445c(context));
            jSONObject.put(StatsConstant.UPLOAD_SIZE, i12);
            jSONObject.put(StatsConstant.ENCODE_FRAME_COUNT, j11);
            jSONObject.put(StatsConstant.END_TYPE, i11);
            jSONObject.put(StatsConstant.END_ROLE, StatsConstant.BODY_TYPE_END_TYPE);
            jSONObject.put("date", j12);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static JSONObject m114367a(long j11, Context context, String... strArr) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 100);
            jSONObject.put("body_type", StatsConstant.BODY_TYPE_BEAUTY);
            if (strArr.length > 0) {
                StringBuilder sb2 = new StringBuilder(strArr[0]);
                if (strArr.length > 1) {
                    for (int i11 = 1; i11 < strArr.length; i11++) {
                        if (strArr[i11] != null) {
                            sb2.append("_");
                            sb2.append(strArr[i11]);
                        }
                    }
                }
                jSONObject.put(StatsConstant.BEAUTY_TYPE, sb2.toString());
            }
            jSONObject.put("net_type", C28407c.m114443b(context));
            jSONObject.put("date", j11);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static JSONObject m114370a(String str, Context context, long j11) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 100);
            jSONObject.put("body_type", StatsConstant.BODY_TYPE_FUNCTION_POINT);
            jSONObject.put(StatsConstant.FUNCTION_TYPE, str);
            jSONObject.put("net_type", C28407c.m114443b(context));
            jSONObject.put("date", j11);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static int m114365a(int i11) {
        int iM114423m = i11 - C28406b.m114396a().m114423m();
        C28406b.m114396a().m114405b(i11);
        return iM114423m;
    }

    /* renamed from: a */
    private static int m114364a() {
        int iM114419i = C28406b.m114396a().m114419i();
        int iM114426p = iM114419i - C28406b.m114396a().m114426p();
        C28406b.m114396a().m114414e(iM114419i);
        return iM114426p;
    }

    /* renamed from: a */
    private static long m114366a(long j11) {
        long jM114428r = j11 - C28406b.m114396a().m114428r();
        C28406b.m114396a().m114406b(j11);
        return jM114428r;
    }

    /* renamed from: a */
    public static JSONObject m114377a(JSONObject jSONObject, long j11) {
        long jM114422l = j11 - C28406b.m114396a().m114422l();
        C28406b.m114396a().m114404a(j11);
        try {
            jSONObject.put(StatsConstant.ENCODE_FRAME_COUNT, jM114422l);
            jSONObject.put(StatsConstant.AVERAGE_FRAME, jM114422l < 5 ? 1 : (int) (jM114422l / 5));
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: a */
    private static float m114363a(boolean z11, float f11) {
        float fM114427q = C28406b.m114396a().m114427q();
        if (z11) {
            float f12 = f11 - fM114427q;
            C28406b.m114396a().m114402a(f11);
            return f12;
        }
        float f13 = fM114427q - f11;
        C28406b.m114396a().m114402a(f11);
        return f13;
    }
}
