package p029c5;

import android.content.Context;
import com.chaoxing.aicommon.utils.C5135f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2673a {

    /* renamed from: a */
    public static final int f2212a = 1000;

    /* renamed from: b */
    public static final int f2213b = 1001;

    /* renamed from: c */
    public static final int f2214c = 2000;

    /* renamed from: d */
    public static final int f2215d = 2001;

    /* renamed from: e */
    public static final int f2216e = -100;

    /* renamed from: f */
    public static final int f2217f = -101;

    /* renamed from: g */
    public static final int f2218g = -102;

    /* renamed from: h */
    public static final int f2219h = -103;

    /* renamed from: i */
    public static final int f2220i = -104;

    /* renamed from: j */
    public static final int f2221j = -105;

    /* renamed from: k */
    public static final int f2222k = -106;

    /* renamed from: l */
    public static final int f2223l = -1;

    /* renamed from: b */
    public static String m2185b(int error) {
        if (error != -1) {
            switch (error) {
                case -106:
                    return "网络连接失败，请稍后重试或使用手动输入功能";
                case -105:
                case -104:
                case -103:
                    break;
                case -102:
                    return "语音重复启动，请稍后重试或使用手动输入";
                case -101:
                    return "语音启动失败，请稍后重试或使用手动输入";
                case -100:
                    return "语音初始化失败，请稍后重试或使用手动输入";
                default:
                    return "语音识别失败，请稍后重试或使用手动输入";
            }
        }
        return "语音识别失败[" + error + "]，请稍后重试或使用手动输入";
    }

    /* renamed from: a */
    public static String m2184a(Context context, int error) {
        if (error == 1000) {
            return "暂无语音权限，请授予权限后重试";
        }
        if (error == 1001) {
            return "语音初始化异常，请稍后重试或使用手动输入功能";
        }
        if (error == 2000) {
            return C5135f.m15549a(context) ? "语音服务异常[100]，请稍后重试或使用手动输入功能" : "当前网络状态不佳，请更换网络或使用手动输入功能";
        }
        if (error == 2001) {
            return "语音服务异常[101]，请稍后重试或使用手动输入功能";
        }
        return null;
    }
}
