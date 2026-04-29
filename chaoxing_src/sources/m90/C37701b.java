package m90;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.Setting;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechUtility;
import com.iflytek.cloud.Version;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.rongkecloud.chat.TipMessage;
import com.umeng.analytics.pro.C30777bt;
import java.io.UnsupportedEncodingException;
import x986x.z235z;
import z102z.C41829b;
import z102z.C41831d;
import z102z.C41836i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m90.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C37701b {

    /* renamed from: a */
    public static String f138846a = "xiaoyan";

    /* renamed from: b */
    public static String f138847b;

    /* renamed from: a */
    public static int m154857a(z895z z895zVar) {
        return (z895zVar == null || !z895zVar.isLongInput()) ? 4000 : 5000;
    }

    /* renamed from: c */
    public static String m154859c(Context context) {
        if (context == null) {
            return "null";
        }
        C37700a c37700aM169201d = C41836i.m169201d(context);
        String strM154840c = c37700aM169201d.m154840c("os.imsi") + "|" + c37700aM169201d.m154840c("os.imei");
        if (strM154840c.length() < 10) {
            strM154840c = c37700aM169201d.m154840c("net.mac");
        }
        if (TextUtils.isEmpty(strM154840c) || strM154840c.length() <= 0) {
            return null;
        }
        return strM154840c;
    }

    /* renamed from: d */
    public static String m154860d(Context context, z895z z895zVar) throws SpeechError {
        if (context == null) {
            throw new SpeechError(ErrorCode.ERROR_INVALID_PARAM);
        }
        C37700a c37700aClone = z895zVar.getParam().clone();
        f138847b = c37700aClone.m154841d("net_type", f138847b);
        m154868l(context, c37700aClone);
        c37700aClone.m154843f("timeout", "20000", false);
        c37700aClone.m154843f("auth", "1", false);
        c37700aClone.m154849n("msc.ver", Version.getVersion());
        c37700aClone.m154843f("mac", C41836i.m169201d(context).m154840c("net.mac"), false);
        c37700aClone.m154843f("dvc", m154859c(context), false);
        c37700aClone.m154849n("unique_id", C41829b.m169166p(context));
        c37700aClone.m154844g(C41836i.m169203f(context));
        m154863g(c37700aClone);
        c37700aClone.m154846i(z235z.f150243c);
        return c37700aClone.toString();
    }

    /* renamed from: g */
    public static void m154863g(C37700a c37700a) {
        if (c37700a == null || Setting.getLogLevel() == Setting.LOG_LEVEL.none) {
            return;
        }
        String logPath = Setting.getLogPath();
        if (TextUtils.isEmpty(logPath)) {
            logPath = "/sdcard/msc/msc.log";
        }
        int i11 = Setting.getLogLevel() == Setting.LOG_LEVEL.detail ? 31 : Setting.getLogLevel() == Setting.LOG_LEVEL.normal ? 15 : Setting.getLogLevel() == Setting.LOG_LEVEL.low ? 7 : -1;
        FileUtil.makeDir(logPath);
        c37700a.m154849n("log", logPath);
        c37700a.m154849n("lvl", "" + i11);
        c37700a.m154843f("output", "1", false);
    }

    /* renamed from: h */
    public static boolean m154864h(String str) {
        if (str != null) {
            return str.contains("sms") || str.contains("iat");
        }
        return false;
    }

    /* renamed from: i */
    public static int m154865i(z895z z895zVar) {
        return (z895zVar == null || !z895zVar.isLongInput()) ? 700 : 1800;
    }

    /* renamed from: l */
    public static void m154868l(Context context, C37700a c37700a) {
        if (TextUtils.isEmpty(c37700a.m154840c("net_type")) && !TextUtils.isEmpty(f138847b)) {
            c37700a.m154843f("net_type", f138847b, false);
            return;
        }
        if (context == null) {
            c37700a.m154843f("net_type", "none", false);
            return;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                c37700a.m154843f("net_type", "none", false);
            } else {
                c37700a.m154843f("net_type", C41831d.m169172c(activeNetworkInfo), false);
                c37700a.m154843f("net_subtype", C37700a.m154837w(C41831d.m169170a(activeNetworkInfo)), false);
            }
        } catch (SecurityException e11) {
            DebugLog.LogI("appendNetProxyParam exceptoin: " + e11.getLocalizedMessage());
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
        }
    }

    /* renamed from: o */
    public static String m154871o(Context context, String str, z895z z895zVar) {
        if (str.equals("oneshot")) {
            return m154861e(context, z895zVar.getParam().m154840c(SpeechConstant.CLOUD_GRAMMAR), z895zVar);
        }
        C37700a c37700aClone = z895zVar.getParam().clone();
        int iM154838a = c37700aClone.m154838a(SpeechConstant.IVW_NET_MODE, 0);
        if (iM154838a == 0) {
            c37700aClone.m154843f(SpeechConstant.IVW_NET_MODE, "0", true);
        } else if (2 == iM154838a || 1 == iM154838a || C41831d.m169173d(context)) {
            c37700aClone.m154843f(SpeechConstant.IVW_NET_MODE, "1", true);
        } else {
            c37700aClone.m154843f(SpeechConstant.IVW_NET_MODE, "0", true);
        }
        c37700aClone.m154846i(z235z.f150243c);
        return c37700aClone.toString();
    }

    /* renamed from: b */
    public static String m154858b() {
        return SpeechUtility.getUtility().getParameter("appid");
    }

    /* renamed from: e */
    public static String m154861e(Context context, String str, z895z z895zVar) {
        C37700a c37700aClone = z895zVar.getParam().clone();
        c37700aClone.m154856v(SpeechConstant.CLOUD_GRAMMAR);
        m154868l(context, c37700aClone);
        m154862f(context, c37700aClone);
        c37700aClone.m154843f("language", "zh_cn", false);
        c37700aClone.m154843f(SpeechConstant.ACCENT, "mandarin", false);
        c37700aClone.m154843f(SpeechConstant.RESULT_TYPE, "json", false);
        c37700aClone.m154843f("rse", z895zVar.getResultEncoding(), false);
        c37700aClone.m154843f(SpeechConstant.TEXT_ENCODING, z895zVar.getTextEncoding(), false);
        c37700aClone.m154843f("ssm", "1", false);
        c37700aClone.m154843f("msc.skin", "0", false);
        if (TextUtils.isEmpty(str)) {
            c37700aClone.m154843f("subject", "iat", false);
        } else {
            c37700aClone.m154843f("subject", "asr", false);
        }
        int sampleRate = z895zVar.getSampleRate();
        c37700aClone.m154843f("auf=audio/L16;rate", Integer.toString(sampleRate), false);
        if (sampleRate == 16000) {
            c37700aClone.m154843f(SpeechConstant.AUDIO_FORMAT_AUE, "speex-wb", false);
        } else {
            c37700aClone.m154843f(SpeechConstant.AUDIO_FORMAT_AUE, "speex", false);
        }
        c37700aClone.m154843f(SpeechConstant.VAD_BOS, Integer.toString(m154857a(z895zVar)), false);
        c37700aClone.m154843f(SpeechConstant.VAD_EOS, Integer.toString(m154865i(z895zVar)), false);
        if (c37700aClone.m154847j(SpeechConstant.DVC_INFO, false)) {
            m154868l(context, c37700aClone);
            c37700aClone.m154843f("dvc", m154859c(context), false);
            c37700aClone.m154849n("unique_id", C41829b.m169166p(context));
            c37700aClone.m154843f(C30777bt.f117985ai, C41836i.m169202e(context), false);
            c37700aClone.m154844g(C41836i.m169203f(context));
        }
        c37700aClone.m154846i(z235z.f150243c);
        return c37700aClone.toString();
    }

    /* renamed from: f */
    public static void m154862f(Context context, C37700a c37700a) {
        c37700a.m154849n("act_name", C41836i.m169198a(context));
    }

    /* renamed from: j */
    public static String m154866j(Context context, z895z z895zVar) {
        C37700a c37700aClone = z895zVar.getParam().clone();
        m154868l(context, c37700aClone);
        m154862f(context, c37700aClone);
        c37700aClone.m154843f("ssm", "1", false);
        int sampleRate = z895zVar.getSampleRate();
        c37700aClone.m154843f("auf=audio/L16;rate", Integer.toString(sampleRate), false);
        if (sampleRate == 16000) {
            c37700aClone.m154843f(SpeechConstant.AUDIO_FORMAT_AUE, "speex-wb", false);
        } else {
            c37700aClone.m154843f(SpeechConstant.AUDIO_FORMAT_AUE, "speex", false);
        }
        c37700aClone.m154843f(SpeechConstant.TEXT_ENCODING, z895zVar.getTextEncoding(), false);
        c37700aClone.m154843f("plev", "1", false);
        c37700aClone.m154843f(SpeechConstant.ACCENT, "mandarin", false);
        c37700aClone.m154843f("domain", "ise", false);
        c37700aClone.m154843f("subject", "ise", false);
        c37700aClone.m154843f(SpeechConstant.RESULT_TYPE, "xml", false);
        c37700aClone.m154843f(SpeechConstant.VAD_BOS, TipMessage.FLAG_ATIVE_LEAVE_GROUP, false);
        c37700aClone.m154843f(SpeechConstant.VAD_EOS, "1800", false);
        c37700aClone.m154843f("vad_speech_timeout", "2147483647", false);
        c37700aClone.m154846i(z235z.f150243c);
        return c37700aClone.toString();
    }

    /* renamed from: k */
    public static String m154867k(Context context, String str, z895z z895zVar) {
        C37700a param = z895zVar.getParam();
        m154868l(context, param);
        param.m154843f(SpeechConstant.RESULT_TYPE, "json", false);
        param.m154843f("rse", "gb2312", false);
        param.m154843f(SpeechConstant.TEXT_ENCODING, z895zVar.getTextEncoding(), false);
        param.m154843f(SpeechConstant.VAD_ENABLE, "false", false);
        param.m154843f("ssm", "1", false);
        param.m154843f("sub", "ist", false);
        int sampleRate = z895zVar.getSampleRate();
        param.m154843f("auf=audio/L16;rate", Integer.toString(sampleRate), false);
        if (sampleRate == 16000) {
            param.m154843f(SpeechConstant.AUDIO_FORMAT_AUE, "speex-wb", false);
        } else {
            param.m154843f(SpeechConstant.AUDIO_FORMAT_AUE, "speex", false);
        }
        return param.toString();
    }

    /* renamed from: m */
    public static void m154869m(C37700a c37700a) throws UnsupportedEncodingException {
        SpeechUtility utility = SpeechUtility.getUtility();
        if (utility != null) {
            String parameter = utility.getParameter("ver_tts");
            if (!c37700a.m154850o("speed_increase")) {
                int iM154838a = c37700a.m154838a(SpeechConstant.SPEED, 50);
                if (iM154838a <= 100) {
                    c37700a.m154849n(SpeechConstant.SPEED, "" + iM154838a);
                    c37700a.m154849n("speed_increase", "1");
                    return;
                }
                if (100 < iM154838a && iM154838a <= 150 && (TextUtils.isEmpty(parameter) || parameter.contains("5.5."))) {
                    c37700a.m154849n(SpeechConstant.SPEED, "" + (iM154838a - 50));
                    c37700a.m154849n("speed_increase", "2");
                    return;
                }
                if (100 < iM154838a && iM154838a <= 200) {
                    c37700a.m154849n(SpeechConstant.SPEED, "" + (iM154838a - 100));
                    c37700a.m154849n("speed_increase", "4");
                }
            }
        }
    }

    /* renamed from: n */
    public static String m154870n(Context context, z895z z895zVar) {
        C37700a c37700aClone = z895zVar.getParam().clone();
        m154868l(context, c37700aClone);
        c37700aClone.m154849n(SpeechConstant.RESULT_TYPE, "json");
        c37700aClone.m154849n("rse", z895zVar.getResultEncoding());
        c37700aClone.m154849n(SpeechConstant.TEXT_ENCODING, z895zVar.getTextEncoding());
        c37700aClone.m154843f("ssm", "1", false);
        c37700aClone.m154843f("subject", SpeechConstant.ENG_IVP, false);
        int sampleRate = z895zVar.getSampleRate();
        c37700aClone.m154843f("auf=audio/L16;rate", Integer.toString(sampleRate), false);
        if (sampleRate == 16000) {
            c37700aClone.m154843f(SpeechConstant.AUDIO_FORMAT_AUE, "speex-wb;10", false);
        } else {
            c37700aClone.m154843f(SpeechConstant.AUDIO_FORMAT_AUE, "speex", false);
        }
        c37700aClone.m154843f(SpeechConstant.VAD_BOS, "3000", false);
        c37700aClone.m154843f(SpeechConstant.VAD_EOS, "700", false);
        c37700aClone.m154846i(z235z.f150243c);
        return c37700aClone.toString();
    }

    /* renamed from: p */
    public static String m154872p(Context context, C37700a c37700a) {
        C37700a c37700aClone = c37700a.clone();
        c37700aClone.m154849n("appid", SpeechUtility.getUtility().getParameter("appid"));
        c37700aClone.m154844g(C41836i.m169203f(context));
        c37700aClone.m154843f("dvc", m154859c(context), false);
        c37700aClone.m154846i(z235z.f150243c);
        return c37700aClone.toString();
    }

    /* renamed from: q */
    public static String m154873q(Context context, z895z z895zVar) {
        C37700a c37700aClone = z895zVar.getParam().clone();
        m154868l(context, c37700aClone);
        m154862f(context, c37700aClone);
        c37700aClone.m154843f("ssm", "1", false);
        c37700aClone.m154843f(SpeechConstant.RESULT_TYPE, "json", false);
        c37700aClone.m154843f("rse", z895zVar.getResultEncoding(), false);
        c37700aClone.m154843f(SpeechConstant.TEXT_ENCODING, z895zVar.getTextEncoding(), false);
        c37700aClone.m154846i(z235z.f150243c);
        return c37700aClone.toString();
    }

    /* renamed from: r */
    public static String m154874r(Context context, String str, z895z z895zVar) {
        C37700a c37700aClone = z895zVar.getParam().clone();
        m154868l(context, c37700aClone);
        c37700aClone.m154843f("sub", "mfv", false);
        c37700aClone.m154843f("prot_ver", "50", false);
        c37700aClone.m154843f("mver", "2.0", false);
        if ("verify".equals(c37700aClone.m154840c("sst"))) {
            c37700aClone.m154843f("scene_mode", "vfy", false);
        } else {
            c37700aClone.m154843f("scene_mode", "gen", false);
        }
        c37700aClone.m154846i(z235z.f150243c);
        return c37700aClone.toString();
    }

    /* renamed from: s */
    public static String m154875s(Context context, C37700a c37700a) {
        C37700a c37700aClone = c37700a.clone();
        m154862f(context, c37700aClone);
        SpeechUtility utility = SpeechUtility.getUtility();
        if (utility != null) {
            c37700aClone.m154849n("appid", utility.getParameter("appid"));
        }
        c37700aClone.m154844g(C41836i.m169203f(context));
        c37700aClone.m154843f("dvc", m154859c(context), false);
        c37700aClone.m154843f(SpeechConstant.AUDIO_FORMAT_AUE, "raw", false);
        c37700aClone.m154846i(z235z.f150243c);
        return c37700aClone.toString();
    }

    /* renamed from: t */
    public static String m154876t(Context context, z895z z895zVar) throws UnsupportedEncodingException {
        C37700a c37700aClone = z895zVar.getParam().clone();
        m154868l(context, c37700aClone);
        m154862f(context, c37700aClone);
        c37700aClone.m154843f("ssm", "1", false);
        int sampleRate = z895zVar.getSampleRate();
        c37700aClone.m154849n("auf=audio/L16;rate", Integer.toString(sampleRate));
        if (sampleRate == 16000) {
            c37700aClone.m154843f(SpeechConstant.AUDIO_FORMAT_AUE, "speex-wb", false);
        } else {
            c37700aClone.m154843f(SpeechConstant.AUDIO_FORMAT_AUE, "speex", false);
        }
        c37700aClone.m154843f(SpeechConstant.VOICE_NAME, c37700aClone.m154841d(SpeechConstant.VOICE_NAME, f138846a), true);
        c37700aClone.m154843f(SpeechConstant.TEXT_ENCODING, z895zVar.getTextEncoding(), false);
        m154869m(c37700aClone);
        c37700aClone.m154846i(z235z.f150243c);
        return c37700aClone.toString();
    }
}
