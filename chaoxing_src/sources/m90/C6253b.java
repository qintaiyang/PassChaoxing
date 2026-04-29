package m90;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.geofence.GeoFence;
import com.baidu.speech.asr.SpeechConstant;
import com.iflytek.cloud.Setting;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechUtility;
import com.iflytek.cloud.Version;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;
import p026c2.C2656b;
import p192e2.C5792a;
import p347t.C7227a;
import x986x.z235z;
import z102z.C7869b;
import z102z.C7871d;
import z102z.C7876i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m90.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6253b {

    /* renamed from: a */
    public static String f19208a = "xiaoyan";

    /* renamed from: b */
    public static String f19209b;

    /* renamed from: a */
    public static int m20766a(z895z z895zVar) {
        return (z895zVar == null || !z895zVar.isLongInput()) ? 4000 : 5000;
    }

    /* renamed from: c */
    public static String m20768c(Context context) {
        if (context == null) {
            return "null";
        }
        C6252a c6252aM26013d = C7876i.m26013d(context);
        String strM20749c = c6252aM26013d.m20749c("os.imsi") + "|" + c6252aM26013d.m20749c("os.imei");
        if (strM20749c.length() < 10) {
            strM20749c = c6252aM26013d.m20749c("net.mac");
        }
        if (TextUtils.isEmpty(strM20749c) || strM20749c.length() <= 0) {
            return null;
        }
        return strM20749c;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.iflytek.cloud.SpeechError */
    /* renamed from: d */
    public static String m20769d(Context context, z895z z895zVar) throws SpeechError {
        if (context == null) {
            throw new SpeechError(20012);
        }
        C6252a c6252aClone = z895zVar.getParam().clone();
        f19209b = c6252aClone.m20750d("net_type", f19209b);
        m20777l(context, c6252aClone);
        c6252aClone.m20752f(C5792a.f18130Q, "20000", false);
        c6252aClone.m20752f(C2656b.f2129n, "1", false);
        c6252aClone.m20758n("msc.ver", Version.getVersion());
        c6252aClone.m20752f("mac", C7876i.m26013d(context).m20749c("net.mac"), false);
        c6252aClone.m20752f("dvc", m20768c(context), false);
        c6252aClone.m20758n("unique_id", C7869b.m25978p(context));
        c6252aClone.m20753g(C7876i.m26015f(context));
        m20772g(c6252aClone);
        c6252aClone.m20755i(z235z.f23989c);
        return c6252aClone.toString();
    }

    /* renamed from: g */
    public static void m20772g(C6252a c6252a) {
        if (c6252a == null || Setting.getLogLevel() == Setting.LOG_LEVEL.none) {
            return;
        }
        String logPath = Setting.getLogPath();
        if (TextUtils.isEmpty(logPath)) {
            logPath = "/sdcard/msc/msc.log";
        }
        int i9 = Setting.getLogLevel() == Setting.LOG_LEVEL.detail ? 31 : Setting.getLogLevel() == Setting.LOG_LEVEL.normal ? 15 : Setting.getLogLevel() == Setting.LOG_LEVEL.low ? 7 : -1;
        FileUtil.makeDir(logPath);
        c6252a.m20758n("log", logPath);
        c6252a.m20758n("lvl", "" + i9);
        c6252a.m20752f("output", "1", false);
    }

    /* renamed from: h */
    public static boolean m20773h(String str) {
        if (str != null) {
            return str.contains("sms") || str.contains("iat");
        }
        return false;
    }

    /* renamed from: i */
    public static int m20774i(z895z z895zVar) {
        return (z895zVar == null || !z895zVar.isLongInput()) ? 700 : 1800;
    }

    /* renamed from: l */
    public static void m20777l(Context context, C6252a c6252a) {
        if (TextUtils.isEmpty(c6252a.m20749c("net_type")) && !TextUtils.isEmpty(f19209b)) {
            c6252a.m20752f("net_type", f19209b, false);
            return;
        }
        if (context == null) {
            c6252a.m20752f("net_type", "none", false);
            return;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                c6252a.m20752f("net_type", "none", false);
            } else {
                c6252a.m20752f("net_type", C7871d.m25984c(activeNetworkInfo), false);
                c6252a.m20752f("net_subtype", C6252a.m20746w(C7871d.m25982a(activeNetworkInfo)), false);
            }
        } catch (SecurityException e10) {
            DebugLog.LogI("appendNetProxyParam exceptoin: " + e10.getLocalizedMessage());
        } catch (Throwable th) {
            DebugLog.LogE(th);
        }
    }

    /* renamed from: o */
    public static String m20780o(Context context, String str, z895z z895zVar) {
        if (str.equals("oneshot")) {
            return m20770e(context, z895zVar.getParam().m20749c("cloud_grammar"), z895zVar);
        }
        C6252a c6252aClone = z895zVar.getParam().clone();
        int iM20747a = c6252aClone.m20747a("ivw_net_mode", 0);
        if (iM20747a == 0) {
            c6252aClone.m20752f("ivw_net_mode", "0", true);
        } else if (2 == iM20747a || 1 == iM20747a || C7871d.m25985d(context)) {
            c6252aClone.m20752f("ivw_net_mode", "1", true);
        } else {
            c6252aClone.m20752f("ivw_net_mode", "0", true);
        }
        c6252aClone.m20755i(z235z.f23989c);
        return c6252aClone.toString();
    }

    /* renamed from: b */
    public static String m20767b() {
        return SpeechUtility.getUtility().getParameter(SpeechConstant.APP_ID);
    }

    /* renamed from: e */
    public static String m20770e(Context context, String str, z895z z895zVar) {
        C6252a c6252aClone = z895zVar.getParam().clone();
        c6252aClone.m20765v("cloud_grammar");
        m20777l(context, c6252aClone);
        m20771f(context, c6252aClone);
        c6252aClone.m20752f("language", "zh_cn", false);
        c6252aClone.m20752f("accent", "mandarin", false);
        c6252aClone.m20752f("result_type", "json", false);
        c6252aClone.m20752f("rse", z895zVar.getResultEncoding(), false);
        c6252aClone.m20752f("text_encoding", z895zVar.getTextEncoding(), false);
        c6252aClone.m20752f("ssm", "1", false);
        c6252aClone.m20752f("msc.skin", "0", false);
        if (TextUtils.isEmpty(str)) {
            c6252aClone.m20752f("subject", "iat", false);
        } else {
            c6252aClone.m20752f("subject", "asr", false);
        }
        int sampleRate = z895zVar.getSampleRate();
        c6252aClone.m20752f("auf=audio/L16;rate", Integer.toString(sampleRate), false);
        if (sampleRate == 16000) {
            c6252aClone.m20752f("aue", "speex-wb", false);
        } else {
            c6252aClone.m20752f("aue", "speex", false);
        }
        c6252aClone.m20752f("vad_bos", Integer.toString(m20766a(z895zVar)), false);
        c6252aClone.m20752f("vad_eos", Integer.toString(m20774i(z895zVar)), false);
        if (c6252aClone.m20756j("dvc_info", false)) {
            m20777l(context, c6252aClone);
            c6252aClone.m20752f("dvc", m20768c(context), false);
            c6252aClone.m20758n("unique_id", C7869b.m25978p(context));
            c6252aClone.m20752f("device_type", C7876i.m26014e(context), false);
            c6252aClone.m20753g(C7876i.m26015f(context));
        }
        c6252aClone.m20755i(z235z.f23989c);
        return c6252aClone.toString();
    }

    /* renamed from: f */
    public static void m20771f(Context context, C6252a c6252a) {
        c6252a.m20758n("act_name", C7876i.m26010a(context));
    }

    /* renamed from: j */
    public static String m20775j(Context context, z895z z895zVar) {
        C6252a c6252aClone = z895zVar.getParam().clone();
        m20777l(context, c6252aClone);
        m20771f(context, c6252aClone);
        c6252aClone.m20752f("ssm", "1", false);
        int sampleRate = z895zVar.getSampleRate();
        c6252aClone.m20752f("auf=audio/L16;rate", Integer.toString(sampleRate), false);
        if (sampleRate == 16000) {
            c6252aClone.m20752f("aue", "speex-wb", false);
        } else {
            c6252aClone.m20752f("aue", "speex", false);
        }
        c6252aClone.m20752f("text_encoding", z895zVar.getTextEncoding(), false);
        c6252aClone.m20752f("plev", "1", false);
        c6252aClone.m20752f("accent", "mandarin", false);
        c6252aClone.m20752f(DispatchConstants.DOMAIN, "ise", false);
        c6252aClone.m20752f("subject", "ise", false);
        c6252aClone.m20752f("result_type", "xml", false);
        c6252aClone.m20752f("vad_bos", "5000", false);
        c6252aClone.m20752f("vad_eos", "1800", false);
        c6252aClone.m20752f("vad_speech_timeout", "2147483647", false);
        c6252aClone.m20755i(z235z.f23989c);
        return c6252aClone.toString();
    }

    /* renamed from: k */
    public static String m20776k(Context context, String str, z895z z895zVar) {
        C6252a param = z895zVar.getParam();
        m20777l(context, param);
        param.m20752f("result_type", "json", false);
        param.m20752f("rse", "gb2312", false);
        param.m20752f("text_encoding", z895zVar.getTextEncoding(), false);
        param.m20752f("vad_enable", C7227a.f22671k, false);
        param.m20752f("ssm", "1", false);
        param.m20752f("sub", "ist", false);
        int sampleRate = z895zVar.getSampleRate();
        param.m20752f("auf=audio/L16;rate", Integer.toString(sampleRate), false);
        if (sampleRate == 16000) {
            param.m20752f("aue", "speex-wb", false);
        } else {
            param.m20752f("aue", "speex", false);
        }
        return param.toString();
    }

    /* renamed from: m */
    public static void m20778m(C6252a c6252a) {
        SpeechUtility utility = SpeechUtility.getUtility();
        if (utility != null) {
            String parameter = utility.getParameter("ver_tts");
            if (!c6252a.m20759o("speed_increase")) {
                int iM20747a = c6252a.m20747a("speed", 50);
                if (iM20747a <= 100) {
                    c6252a.m20758n("speed", "" + iM20747a);
                    c6252a.m20758n("speed_increase", "1");
                    return;
                }
                if (100 < iM20747a && iM20747a <= 150 && (TextUtils.isEmpty(parameter) || parameter.contains("5.5."))) {
                    c6252a.m20758n("speed", "" + (iM20747a - 50));
                    c6252a.m20758n("speed_increase", "2");
                    return;
                }
                if (100 < iM20747a && iM20747a <= 200) {
                    c6252a.m20758n("speed", "" + (iM20747a - 100));
                    c6252a.m20758n("speed_increase", GeoFence.BUNDLE_KEY_LOCERRORCODE);
                }
            }
        }
    }

    /* renamed from: n */
    public static String m20779n(Context context, z895z z895zVar) {
        C6252a c6252aClone = z895zVar.getParam().clone();
        m20777l(context, c6252aClone);
        c6252aClone.m20758n("result_type", "json");
        c6252aClone.m20758n("rse", z895zVar.getResultEncoding());
        c6252aClone.m20758n("text_encoding", z895zVar.getTextEncoding());
        c6252aClone.m20752f("ssm", "1", false);
        c6252aClone.m20752f("subject", "ivp", false);
        int sampleRate = z895zVar.getSampleRate();
        c6252aClone.m20752f("auf=audio/L16;rate", Integer.toString(sampleRate), false);
        if (sampleRate == 16000) {
            c6252aClone.m20752f("aue", "speex-wb;10", false);
        } else {
            c6252aClone.m20752f("aue", "speex", false);
        }
        c6252aClone.m20752f("vad_bos", "3000", false);
        c6252aClone.m20752f("vad_eos", "700", false);
        c6252aClone.m20755i(z235z.f23989c);
        return c6252aClone.toString();
    }

    /* renamed from: p */
    public static String m20781p(Context context, C6252a c6252a) {
        C6252a c6252aClone = c6252a.clone();
        c6252aClone.m20758n(SpeechConstant.APP_ID, SpeechUtility.getUtility().getParameter(SpeechConstant.APP_ID));
        c6252aClone.m20753g(C7876i.m26015f(context));
        c6252aClone.m20752f("dvc", m20768c(context), false);
        c6252aClone.m20755i(z235z.f23989c);
        return c6252aClone.toString();
    }

    /* renamed from: q */
    public static String m20782q(Context context, z895z z895zVar) {
        C6252a c6252aClone = z895zVar.getParam().clone();
        m20777l(context, c6252aClone);
        m20771f(context, c6252aClone);
        c6252aClone.m20752f("ssm", "1", false);
        c6252aClone.m20752f("result_type", "json", false);
        c6252aClone.m20752f("rse", z895zVar.getResultEncoding(), false);
        c6252aClone.m20752f("text_encoding", z895zVar.getTextEncoding(), false);
        c6252aClone.m20755i(z235z.f23989c);
        return c6252aClone.toString();
    }

    /* renamed from: r */
    public static String m20783r(Context context, String str, z895z z895zVar) {
        C6252a c6252aClone = z895zVar.getParam().clone();
        m20777l(context, c6252aClone);
        c6252aClone.m20752f("sub", "mfv", false);
        c6252aClone.m20752f("prot_ver", "50", false);
        c6252aClone.m20752f("mver", "2.0", false);
        if ("verify".equals(c6252aClone.m20749c("sst"))) {
            c6252aClone.m20752f("scene_mode", "vfy", false);
        } else {
            c6252aClone.m20752f("scene_mode", "gen", false);
        }
        c6252aClone.m20755i(z235z.f23989c);
        return c6252aClone.toString();
    }

    /* renamed from: s */
    public static String m20784s(Context context, C6252a c6252a) {
        C6252a c6252aClone = c6252a.clone();
        m20771f(context, c6252aClone);
        SpeechUtility utility = SpeechUtility.getUtility();
        if (utility != null) {
            c6252aClone.m20758n(SpeechConstant.APP_ID, utility.getParameter(SpeechConstant.APP_ID));
        }
        c6252aClone.m20753g(C7876i.m26015f(context));
        c6252aClone.m20752f("dvc", m20768c(context), false);
        c6252aClone.m20752f("aue", "raw", false);
        c6252aClone.m20755i(z235z.f23989c);
        return c6252aClone.toString();
    }

    /* renamed from: t */
    public static String m20785t(Context context, z895z z895zVar) {
        C6252a c6252aClone = z895zVar.getParam().clone();
        m20777l(context, c6252aClone);
        m20771f(context, c6252aClone);
        c6252aClone.m20752f("ssm", "1", false);
        int sampleRate = z895zVar.getSampleRate();
        c6252aClone.m20758n("auf=audio/L16;rate", Integer.toString(sampleRate));
        if (sampleRate == 16000) {
            c6252aClone.m20752f("aue", "speex-wb", false);
        } else {
            c6252aClone.m20752f("aue", "speex", false);
        }
        c6252aClone.m20752f("voice_name", c6252aClone.m20750d("voice_name", f19208a), true);
        c6252aClone.m20752f("text_encoding", z895zVar.getTextEncoding(), false);
        m20778m(c6252aClone);
        c6252aClone.m20755i(z235z.f23989c);
        return c6252aClone.toString();
    }
}
