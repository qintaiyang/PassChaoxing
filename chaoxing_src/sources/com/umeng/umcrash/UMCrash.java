package com.umeng.umcrash;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.concurrent.WorkThreadUtil;
import com.efs.sdk.base.custommapping.IUMPerfCallback;
import com.efs.sdk.base.custommapping.InnerCustomMappingManager;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.efs.sdk.fluttersdk.FlutterManager;
import com.efs.sdk.h5pagesdk.H5Manager;
import com.efs.sdk.launch.LaunchManager;
import com.efs.sdk.memleaksdk.IMemLeakClient;
import com.efs.sdk.memleaksdk.MemLeakManager;
import com.efs.sdk.memoryinfo.UMMemoryMonitor;
import com.efs.sdk.net.NetManager;
import com.efs.sdk.p290pa.IPaClient;
import com.efs.sdk.p290pa.PAFactory;
import com.efs.sdk.p290pa.config.IEfsReporter;
import com.efs.sdk.p290pa.config.PackageLevel;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.p457uc.crashsdk.export.CrashApi;
import com.p457uc.crashsdk.export.ICrashClient;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.crash.UCrash;
import com.umeng.crash.UCrashCallback;
import com.umeng.crash.UCrashConfig;
import com.umeng.logsdk.ULogManager;
import com.umeng.logsdk.UploadFileFilterCodeLog;
import com.umeng.pagesdk.PageManger;
import com.umeng.powersdk.PowerManager;
import com.umeng.umcrash.IUMCrashCallbackWithType;
import com.umeng.umcrash.custom_exception.UAPMCustomException;
import com.umeng.umcrash.custominfo.UAPMCustomInfo;
import com.umeng.umcrash.customlog.UAPMCustomLogManager;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p056c2.C3087b;
import p502d2.C32377b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMCrash {
    private static final long DEFAULT_PA_TIMEOUT_TIME = 2000;
    private static final boolean DEFAULT_VALUE_CODE_LOG = true;
    private static final boolean DEFAULT_VALUE_CRASH_ANR = true;
    private static final boolean DEFAULT_VALUE_CRASH_JAVA = true;
    private static final boolean DEFAULT_VALUE_CRASH_NATIVE = true;
    private static final boolean DEFAULT_VALUE_CRASH_UNEXP = false;
    private static final boolean DEFAULT_VALUE_FLUTTER = true;
    private static final boolean DEFAULT_VALUE_H5PAGE = true;
    private static final boolean DEFAULT_VALUE_LAUNCH = true;
    private static final boolean DEFAULT_VALUE_MEM = true;
    private static final boolean DEFAULT_VALUE_MEMLEAK = true;
    private static final boolean DEFAULT_VALUE_NET = true;
    private static final boolean DEFAULT_VALUE_PA = true;
    private static final boolean DEFAULT_VALUE_PAGE = true;
    private static final boolean DEFAULT_VALUE_POWER = true;
    private static final String INTEGRATIONTESTING_SP = "itconfig";
    private static final String IT_DEBUGKEY = "apm_debugkey";
    private static final String IT_SENDAGING = "apm_sendaging";
    private static final String KEY_ACTIITY_ON_CREATED = "onCreated";
    private static final String KEY_ACTIITY_ON_DESTROYED = "onDestroyed";
    private static final String KEY_ACTIITY_ON_PAUSED = "onPaused";
    private static final String KEY_ACTIITY_ON_RESUMED = "onResumed";
    private static final String KEY_ACTIITY_ON_STARTED = "onStarted";
    private static final String KEY_ACTIITY_ON_STOPPED = "onStopped";
    public static final String KEY_APM_DEFAULT_SECRET = "NEej8y@anWa*8hep";
    public static final String KEY_APM_ROOT_NAME = "UApm";
    public static final String KEY_CALLBACK_CUSTOM_LOG = "um_custom_log";
    public static final String KEY_CALLBACK_CUSTOM_MAPPING = "um_custom_mapping";
    public static final String KEY_CALLBACK_PAGE_ACTION = "um_action_log";
    public static final String KEY_CALLBACK_SESSION_ID = "um_session_id";
    public static final String KEY_CALLBACK_UMID = "um_umid";
    public static final String KEY_CALLBACK_UM_INFOS = "um_infos:";
    public static final String KEY_CALLBACK_USER_STRING = "um_user_string";
    private static final String KEY_CALLBACK_USER_STRING_ANR = "um_user_str_anr:";
    public static final String KEY_CALLBACK_USER_STRING_CUSTOM_LOG = "um_user_str_custom_log:";
    private static final String KEY_CALLBACK_USER_STRING_JAVA = "um_user_str_java:";
    private static final String KEY_CALLBACK_USER_STRING_NATIVE = "um_user_str_native:";
    public static final String KEY_DEBUGKEY = "um_dk";
    public static final String KEY_ENABLE_ANR = "enableANRLog";
    public static final String KEY_ENABLE_CODE_LOG = "enableCodeLog";
    public static final String KEY_ENABLE_CRASH_JAVA = "enableJavaLog";
    public static final String KEY_ENABLE_CRASH_NATIVE = "enableNativeLog";
    public static final String KEY_ENABLE_CRASH_UNEXP = "enableUnexpLog";
    public static final String KEY_ENABLE_FLUTTER = "enableFlutterLog";
    public static final String KEY_ENABLE_H5PAGE = "enableH5PageLog";
    public static final String KEY_ENABLE_LAUNCH = "enableLaunchLog";
    public static final String KEY_ENABLE_MEM = "enableMemLog";
    public static final String KEY_ENABLE_MEMLEAK = "enableMemLeakLog";
    public static final String KEY_ENABLE_NET = "enableNetLog";
    public static final String KEY_ENABLE_PA = "enablePaLog";
    public static final String KEY_ENABLE_PAGE = "enablePageLog";
    public static final String KEY_ENABLE_POWER = "enablePowerLog";
    public static final String KEY_HEADER_ACCESS = "um_access";
    public static final String KEY_HEADER_ACCESS_SUBTYPE = "um_access_subtype";
    public static final String KEY_HEADER_APPKEY = "um_app_key";
    public static final String KEY_HEADER_BESRIAL = "um_bserial";
    public static final String KEY_HEADER_BSVER = "um_bsver";
    public static final String KEY_HEADER_BVER = "um_bver";
    public static final String KEY_HEADER_CARRIER = "um_app_carrier";
    public static final String KEY_HEADER_CHANNEL = "um_app_channel";
    public static final String KEY_HEADER_CRASH_VERSION = "um_crash_sdk_version";
    public static final String KEY_HEADER_DEBUGKEY = "um_dk";
    public static final String KEY_HEADER_NETWORK_TYPE = "um_network_type";
    public static final String KEY_HEADER_OS = "um_os";
    public static final String KEY_HEADER_PROVIDER = "um_app_provider";
    public static final String KEY_HEADER_PUID = "um_app_puid";
    public static final String KEY_HEADER_START_TIME = "um_app_start_time";
    public static final String KEY_HEADER_UMID = "um_umid_header";
    public static final String KEY_LOG_DEVICES_ID = "log_devices_id";
    public static final String KEY_LOG_USER_ID = "log_user_id";
    private static final int KEY_MAX_LENGTH = 20480;
    private static final int KEY_MAX_LENGTH_128 = 128;
    public static final String KEY_PA_TIMEOUT_TIME = "pa_timeout_time";
    public static final String SP_KEY_DEBUG = "debugkey";
    public static final String SP_KEY_TIMESTAMP = "timestamp";
    private static final String TAG = "UMCrash";
    private static String crashSdkVersion = "2.0.6";
    private static boolean isBuildId = true;
    private static boolean isDebug = true;
    private static boolean isEncrypt = false;
    private static boolean isIntl = false;
    private static boolean isZip = true;
    private static Context mContext = null;
    private static UMCrashCallback mUMCrashCallback = null;
    private static IUMCrashCallbackWithType mUMCrashCallbackWithType = null;
    private static boolean sIsDumpAllStackTrace = true;
    private static boolean sIsEnableLogBackup = false;
    private static boolean sIsKillProcessAfterCrash = true;
    public static EfsReporter sReporter;
    private static String userBesrial;
    private static String userBsver;
    private static String userBver;
    private static Object pageArrayLock = new Object();
    private static ArrayList<String> mArrayList = new ArrayList<>(10);
    private static int sApmCallbackLimit = 0;
    private static boolean isPA = false;
    private static boolean isLa = false;
    private static boolean isNet = false;
    private static boolean isPage = false;
    private static boolean isPower = false;
    private static boolean isFlutter = false;
    private static boolean isCodeLog = false;
    private static boolean isMemLeak = false;
    private static boolean enableJavaLog = true;
    private static boolean enableNativeLog = true;
    private static boolean enableANRLog = true;
    private static boolean enablePaLog = true;
    private static boolean enableLaunchLog = true;
    private static boolean enableMemLog = true;
    private static boolean enableNetLog = true;
    private static boolean enableH5PageLog = true;
    private static boolean enablePageLog = true;
    private static boolean enableCodeLog = true;
    private static boolean enablePowerLog = true;
    private static boolean enableFlutterLog = true;
    private static boolean enableMemLeakLog = true;
    private static boolean enableUCJavaLog = false;
    private static boolean enableUCNativeLog = false;
    private static boolean enableUCANRLog = false;
    private static boolean enableUCUserLog = false;
    private static boolean enableUMJavaLog = true;
    private static boolean enableUMNativeLog = true;
    private static boolean enableUMANRLog = true;
    private static boolean enableUMUserLog = true;
    private static boolean enableUMAnrTrace = true;
    private static long paTimeoutTime = 2000;
    private static int index = 0;
    private static boolean isOpenUserCrash = true;
    private static boolean isUploadNowUserCrash = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class UCrashCallbackImpl implements UCrashCallback {
        private UCrashCallbackImpl() {
        }

        @Override // com.umeng.crash.UCrashCallback
        public Map<String, String> getExtras(String str) {
            HashMap map = new HashMap();
            map.put(UMCrash.KEY_CALLBACK_USER_STRING, UMCrash.generateNormalUserString());
            if ("java".equals(str)) {
                map.put(UMCrash.KEY_CALLBACK_USER_STRING_JAVA, UMCrash.generateJavaUserString());
            } else if ("jni".equals(str)) {
                map.put(UMCrash.KEY_CALLBACK_USER_STRING_NATIVE, UMCrash.generateNativeUserString());
            } else if ("anr".equals(str)) {
                map.put(UMCrash.KEY_CALLBACK_USER_STRING_ANR, UMCrash.generateANRUserString());
            } else if ("exception".equals(str)) {
                map.put(UMCrash.KEY_CALLBACK_USER_STRING_CUSTOM_LOG, UMCrash.generateCustomUserString());
            }
            map.put(UMCrash.KEY_CALLBACK_UMID, UMCrashUtils.getUMID(UMCrash.mContext));
            map.put(UMCrash.KEY_CALLBACK_UM_INFOS, UMCrash.generateUMInfos());
            return map;
        }
    }

    public static void enableJavaScriptBridge(WebView webView) {
        enableJavaScriptBridge((View) webView);
    }

    public static void generateCustomLog(Throwable th2, String str) {
        generateCustomLog(th2, str, false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02ea A[Catch: all -> 0x02e8, TRY_LEAVE, TryCatch #3 {all -> 0x02e8, blocks: (B:96:0x02d2, B:99:0x02db, B:102:0x02ea), top: B:384:0x02d2, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0301 A[Catch: all -> 0x0130, TRY_LEAVE, TryCatch #12 {all -> 0x0130, blocks: (B:82:0x023b, B:83:0x0247, B:85:0x025f, B:86:0x026f, B:88:0x0277, B:89:0x0287, B:91:0x028f, B:105:0x02fa, B:107:0x0301, B:104:0x02f7, B:95:0x02cf, B:96:0x02d2, B:99:0x02db, B:102:0x02ea, B:92:0x029f), top: B:401:0x023b, inners: #3, #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x030f A[Catch: all -> 0x03ca, TRY_LEAVE, TryCatch #31 {all -> 0x03ca, blocks: (B:109:0x0308, B:116:0x0333, B:119:0x03a8, B:114:0x0323, B:110:0x030f, B:115:0x0327, B:111:0x0319), top: B:431:0x01e0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0327 A[Catch: all -> 0x03ca, TryCatch #31 {all -> 0x03ca, blocks: (B:109:0x0308, B:116:0x0333, B:119:0x03a8, B:114:0x0323, B:110:0x030f, B:115:0x0327, B:111:0x0319), top: B:431:0x01e0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03dc A[Catch: all -> 0x03f4, TryCatch #19 {all -> 0x03f4, blocks: (B:121:0x03cc, B:123:0x03dc, B:127:0x03f8, B:129:0x03fc, B:143:0x0449, B:145:0x044d, B:131:0x0407, B:133:0x040b, B:134:0x0413, B:136:0x0417, B:138:0x0421, B:140:0x042b, B:141:0x0442, B:142:0x0445), top: B:413:0x03cc }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03f8 A[Catch: all -> 0x03f4, TryCatch #19 {all -> 0x03f4, blocks: (B:121:0x03cc, B:123:0x03dc, B:127:0x03f8, B:129:0x03fc, B:143:0x0449, B:145:0x044d, B:131:0x0407, B:133:0x040b, B:134:0x0413, B:136:0x0417, B:138:0x0421, B:140:0x042b, B:141:0x0442, B:142:0x0445), top: B:413:0x03cc }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x044d A[Catch: all -> 0x03f4, TRY_LEAVE, TryCatch #19 {all -> 0x03f4, blocks: (B:121:0x03cc, B:123:0x03dc, B:127:0x03f8, B:129:0x03fc, B:143:0x0449, B:145:0x044d, B:131:0x0407, B:133:0x040b, B:134:0x0413, B:136:0x0417, B:138:0x0421, B:140:0x042b, B:141:0x0442, B:142:0x0445), top: B:413:0x03cc }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x048d A[Catch: all -> 0x049c, TryCatch #33 {all -> 0x049c, blocks: (B:152:0x0472, B:154:0x048d, B:156:0x0493, B:159:0x049e), top: B:435:0x0472 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x049e A[Catch: all -> 0x049c, TRY_LEAVE, TryCatch #33 {all -> 0x049c, blocks: (B:152:0x0472, B:154:0x048d, B:156:0x0493, B:159:0x049e), top: B:435:0x0472 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04b6 A[Catch: all -> 0x04bf, TryCatch #27 {all -> 0x04bf, blocks: (B:162:0x04b2, B:164:0x04b6, B:167:0x04c1, B:169:0x04c5), top: B:426:0x04b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04c1 A[Catch: all -> 0x04bf, TryCatch #27 {all -> 0x04bf, blocks: (B:162:0x04b2, B:164:0x04b6, B:167:0x04c1, B:169:0x04c5), top: B:426:0x04b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04d5 A[Catch: all -> 0x04fc, TRY_LEAVE, TryCatch #25 {all -> 0x04fc, blocks: (B:172:0x04d1, B:174:0x04d5, B:181:0x04ef, B:183:0x04f5, B:188:0x04fe, B:190:0x0502, B:191:0x050a, B:180:0x04ec, B:192:0x051a, B:194:0x051e, B:175:0x04da, B:177:0x04e0), top: B:423:0x04d1, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x051a A[Catch: all -> 0x04fc, TryCatch #25 {all -> 0x04fc, blocks: (B:172:0x04d1, B:174:0x04d5, B:181:0x04ef, B:183:0x04f5, B:188:0x04fe, B:190:0x0502, B:191:0x050a, B:180:0x04ec, B:192:0x051a, B:194:0x051e, B:175:0x04da, B:177:0x04e0), top: B:423:0x04d1, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x052e A[Catch: all -> 0x0538, TryCatch #22 {all -> 0x0538, blocks: (B:197:0x052a, B:199:0x052e, B:202:0x053a, B:204:0x053e), top: B:419:0x052a }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x053a A[Catch: all -> 0x0538, TryCatch #22 {all -> 0x0538, blocks: (B:197:0x052a, B:199:0x052e, B:202:0x053a, B:204:0x053e), top: B:419:0x052a }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x055a A[Catch: all -> 0x0572, TryCatch #15 {all -> 0x0572, blocks: (B:207:0x054a, B:209:0x055a, B:213:0x0576, B:215:0x057a, B:217:0x0585, B:219:0x0589, B:220:0x0591, B:222:0x0595, B:228:0x05ac, B:229:0x05b0, B:231:0x05b4, B:223:0x059a, B:225:0x05a0), top: B:406:0x054a, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0576 A[Catch: all -> 0x0572, TryCatch #15 {all -> 0x0572, blocks: (B:207:0x054a, B:209:0x055a, B:213:0x0576, B:215:0x057a, B:217:0x0585, B:219:0x0589, B:220:0x0591, B:222:0x0595, B:228:0x05ac, B:229:0x05b0, B:231:0x05b4, B:223:0x059a, B:225:0x05a0), top: B:406:0x054a, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x05d0 A[Catch: all -> 0x05e8, TryCatch #2 {all -> 0x05e8, blocks: (B:234:0x05c0, B:236:0x05d0, B:240:0x05ec, B:242:0x05f0, B:244:0x05fb, B:246:0x05ff, B:247:0x0607, B:249:0x060b, B:250:0x0611, B:252:0x0615), top: B:383:0x05c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05ec A[Catch: all -> 0x05e8, TryCatch #2 {all -> 0x05e8, blocks: (B:234:0x05c0, B:236:0x05d0, B:240:0x05ec, B:242:0x05f0, B:244:0x05fb, B:246:0x05ff, B:247:0x0607, B:249:0x060b, B:250:0x0611, B:252:0x0615), top: B:383:0x05c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0631 A[Catch: all -> 0x0649, TryCatch #30 {all -> 0x0649, blocks: (B:255:0x0621, B:257:0x0631, B:261:0x064d, B:263:0x0651, B:265:0x065c, B:267:0x0660, B:268:0x0668, B:270:0x066c, B:276:0x0685, B:277:0x0689, B:279:0x068d, B:271:0x0673, B:273:0x0679), top: B:430:0x0621, inners: #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x064d A[Catch: all -> 0x0649, TryCatch #30 {all -> 0x0649, blocks: (B:255:0x0621, B:257:0x0631, B:261:0x064d, B:263:0x0651, B:265:0x065c, B:267:0x0660, B:268:0x0668, B:270:0x066c, B:276:0x0685, B:277:0x0689, B:279:0x068d, B:271:0x0673, B:273:0x0679), top: B:430:0x0621, inners: #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x06a9 A[Catch: all -> 0x06c1, TryCatch #28 {all -> 0x06c1, blocks: (B:282:0x0699, B:284:0x06a9, B:288:0x06c5, B:290:0x06c9, B:292:0x06d4, B:294:0x06d8, B:295:0x06e0, B:297:0x06e4, B:303:0x06fd, B:304:0x0701, B:306:0x0705, B:298:0x06eb, B:300:0x06f1), top: B:427:0x0699, inners: #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06c5 A[Catch: all -> 0x06c1, TryCatch #28 {all -> 0x06c1, blocks: (B:282:0x0699, B:284:0x06a9, B:288:0x06c5, B:290:0x06c9, B:292:0x06d4, B:294:0x06d8, B:295:0x06e0, B:297:0x06e4, B:303:0x06fd, B:304:0x0701, B:306:0x0705, B:298:0x06eb, B:300:0x06f1), top: B:427:0x0699, inners: #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:26:0x007a, B:28:0x0088, B:35:0x00a8), top: B:379:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0721 A[Catch: all -> 0x0739, TryCatch #23 {all -> 0x0739, blocks: (B:309:0x0711, B:311:0x0721, B:315:0x073d, B:317:0x0741, B:319:0x074c, B:321:0x0750, B:322:0x0758, B:324:0x075c, B:330:0x0775, B:331:0x0779, B:333:0x077d, B:325:0x0763, B:327:0x0769), top: B:420:0x0711, inners: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x073d A[Catch: all -> 0x0739, TryCatch #23 {all -> 0x0739, blocks: (B:309:0x0711, B:311:0x0721, B:315:0x073d, B:317:0x0741, B:319:0x074c, B:321:0x0750, B:322:0x0758, B:324:0x075c, B:330:0x0775, B:331:0x0779, B:333:0x077d, B:325:0x0763, B:327:0x0769), top: B:420:0x0711, inners: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0799 A[Catch: all -> 0x07b1, TryCatch #13 {all -> 0x07b1, blocks: (B:336:0x0789, B:338:0x0799, B:342:0x07b5, B:344:0x07b9, B:346:0x07c4, B:348:0x07c8, B:349:0x07d0, B:351:0x07d4, B:357:0x07f3, B:358:0x07f7, B:360:0x07fb, B:352:0x07e1, B:354:0x07e7), top: B:403:0x0789, inners: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x07b5 A[Catch: all -> 0x07b1, TryCatch #13 {all -> 0x07b1, blocks: (B:336:0x0789, B:338:0x0799, B:342:0x07b5, B:344:0x07b9, B:346:0x07c4, B:348:0x07c8, B:349:0x07d0, B:351:0x07d4, B:357:0x07f3, B:358:0x07f7, B:360:0x07fb, B:352:0x07e1, B:354:0x07e7), top: B:403:0x0789, inners: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0819 A[Catch: all -> 0x0833, TRY_LEAVE, TryCatch #17 {all -> 0x0833, blocks: (B:363:0x0807, B:365:0x0819), top: B:409:0x0807 }] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:436:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0140 A[Catch: all -> 0x0129, TryCatch #4 {all -> 0x0129, blocks: (B:46:0x0110, B:52:0x013c, B:54:0x0140, B:55:0x016f, B:59:0x01a1, B:61:0x01b1, B:65:0x01d4, B:67:0x01e2, B:62:0x01ba, B:64:0x01cc), top: B:385:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ba A[Catch: all -> 0x0129, TryCatch #4 {all -> 0x0129, blocks: (B:46:0x0110, B:52:0x013c, B:54:0x0140, B:55:0x016f, B:59:0x01a1, B:61:0x01b1, B:65:0x01d4, B:67:0x01e2, B:62:0x01ba, B:64:0x01cc), top: B:385:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e2 A[Catch: all -> 0x0129, TRY_LEAVE, TryCatch #4 {all -> 0x0129, blocks: (B:46:0x0110, B:52:0x013c, B:54:0x0140, B:55:0x016f, B:59:0x01a1, B:61:0x01b1, B:65:0x01d4, B:67:0x01e2, B:62:0x01ba, B:64:0x01cc), top: B:385:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x025f A[Catch: all -> 0x0130, TryCatch #12 {all -> 0x0130, blocks: (B:82:0x023b, B:83:0x0247, B:85:0x025f, B:86:0x026f, B:88:0x0277, B:89:0x0287, B:91:0x028f, B:105:0x02fa, B:107:0x0301, B:104:0x02f7, B:95:0x02cf, B:96:0x02d2, B:99:0x02db, B:102:0x02ea, B:92:0x029f), top: B:401:0x023b, inners: #3, #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0277 A[Catch: all -> 0x0130, TryCatch #12 {all -> 0x0130, blocks: (B:82:0x023b, B:83:0x0247, B:85:0x025f, B:86:0x026f, B:88:0x0277, B:89:0x0287, B:91:0x028f, B:105:0x02fa, B:107:0x0301, B:104:0x02f7, B:95:0x02cf, B:96:0x02d2, B:99:0x02db, B:102:0x02ea, B:92:0x029f), top: B:401:0x023b, inners: #3, #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x028f A[Catch: all -> 0x0130, TRY_LEAVE, TryCatch #12 {all -> 0x0130, blocks: (B:82:0x023b, B:83:0x0247, B:85:0x025f, B:86:0x026f, B:88:0x0277, B:89:0x0287, B:91:0x028f, B:105:0x02fa, B:107:0x0301, B:104:0x02f7, B:95:0x02cf, B:96:0x02d2, B:99:0x02db, B:102:0x02ea, B:92:0x029f), top: B:401:0x023b, inners: #3, #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02db A[Catch: all -> 0x02e8, TRY_ENTER, TryCatch #3 {all -> 0x02e8, blocks: (B:96:0x02d2, B:99:0x02db, B:102:0x02ea), top: B:384:0x02d2, outer: #12 }] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void init(final Context context, final String str, String str2) {
        String str3;
        int innerConfig;
        int innerConfig2;
        int innerConfig3;
        int innerConfig4;
        int innerConfig5;
        int innerConfig6;
        int innerConfig7;
        SharedPreferences sharedPreferences;
        String str4;
        boolean z11;
        String str5;
        String str6;
        final CrashApi crashApiCreateInstanceEx;
        String str7;
        String str8;
        String str9 = KEY_HEADER_UMID;
        ?? r72 = "android";
        if (context == null || str == null) {
            Log.e(TAG, "context is null or appkey is null, init failed.");
            return;
        }
        Log.e(TAG, "==================可接入免费的网络分析能力!!!===================\n============================详情见============================\nhttps://developer.umeng.com/docs/193624/detail/194590#h2-n5n-d0l-fmj");
        mContext = context;
        try {
            WorkThreadUtil.submit(new Runnable() { // from class: com.umeng.umcrash.UMCrash.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        ImprintHandler.getImprintService(UMCrash.mContext).registImprintCallback(UMCrashContent.KEY_APM_CTR_FLAG, new UMImprintChangeCallback() { // from class: com.umeng.umcrash.UMCrash.1.1
                            @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                            public void onImprintValueChanged(String str10, String str11) {
                                try {
                                    if (!TextUtils.isEmpty(str10) && UMCrashContent.KEY_APM_CTR_FLAG.equals(str10)) {
                                        if (UMCrash.isDebug) {
                                            Log.i(UMCrash.TAG, "common callback. apm ctr flag is " + str11);
                                        }
                                        UMCrashUtils.saveInnerConfig(context.getApplicationContext(), str10, str11);
                                    }
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                }
                            }
                        });
                        String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMCrash.mContext, UMCrashContent.KEY_APM_CTR_FLAG, "0");
                        if (UMCrash.isDebug) {
                            Log.i(UMCrash.TAG, "get common. apm ctr flag is " + strImprintProperty);
                        }
                        if (strImprintProperty != null && !TextUtils.isEmpty(strImprintProperty)) {
                            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.KEY_APM_CTR_FLAG, strImprintProperty);
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            int innerConfig8 = UMCrashUtils.getInnerConfig(mContext, UMCrashContent.KEY_APM_CTR_FLAG, 0);
            if (isDebug) {
                String str10 = TAG;
                StringBuilder sb2 = new StringBuilder();
                str3 = KEY_HEADER_CARRIER;
                try {
                    sb2.append("int apm. flag is ");
                    sb2.append(innerConfig8);
                    Log.i(str10, sb2.toString());
                } catch (Throwable th3) {
                    th = th3;
                    th.printStackTrace();
                    int innerConfig9 = UMCrashUtils.getInnerConfig(mContext, UMCrashContent.APM_STATE_HIT_WL, 0);
                    if (isDebug) {
                    }
                    SamplingWhiteListUtil.setHitWL(innerConfig9 != 1);
                    SharedPreferences sharedPreferences2 = SharedPreferencesUtils.getSharedPreferences(context, INTEGRATIONTESTING_SP);
                    initCrashState(context);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("mDebug", isDebug);
                    bundle.putBoolean("mEncryptLog", isEncrypt);
                    bundle.putBoolean("mZipLog", isZip);
                    bundle.putBoolean("mEnableKillProcessAfterCrash", sIsKillProcessAfterCrash);
                    bundle.putBoolean(KEY_ENABLE_CRASH_JAVA, enableUCJavaLog);
                    bundle.putBoolean(KEY_ENABLE_CRASH_NATIVE, enableUCNativeLog);
                    bundle.putBoolean(KEY_ENABLE_ANR, enableUCANRLog);
                    if (sIsEnableLogBackup) {
                    }
                    if (isDebug) {
                    }
                    bundle.putBoolean(KEY_ENABLE_CRASH_UNEXP, false);
                    bundle.putBoolean("mIsInternational", isIntl);
                    bundle.putBoolean("mDumpUserSolibBuildId", isBuildId);
                    z11 = isIntl;
                    str5 = UMCrashContent.UM_DOMAIN_APM_URL;
                    if (z11) {
                    }
                    crashApiCreateInstanceEx = CrashApi.createInstanceEx(context, str, isDebug, bundle, new CrashClientImpl());
                    if (crashApiCreateInstanceEx == null) {
                    }
                    UCrashConfig.Builder javaCrashRethrow = new UCrashConfig.Builder().setLogEnable(isDebug).setJavaCrashEnable(enableUMJavaLog).setNativeCrashEnable(enableUMNativeLog).setAnrEnable(enableUMANRLog).setAnrTraceHkEnable(enableUMAnrTrace).setCustomEnable(enableUMUserLog).setCustomUploadImmediately(isUploadNowUserCrash).setBackupEnable(sIsEnableLogBackup).setBackupDir(context.getApplicationInfo().dataDir + File.separator + "apm_backup_files").setJavaDumpAllThreads(sIsDumpAllStackTrace).setNativeDumpAllThreads(sIsDumpAllStackTrace).setJavaCrashRethrow(!sIsKillProcessAfterCrash);
                    StringBuilder sb3 = new StringBuilder();
                    if (isIntl) {
                    }
                    sb3.append(str5);
                    sb3.append("/upload");
                    UCrash.init(context, javaCrashRethrow.setUrl(sb3.toString()).setCallback(new UCrashCallbackImpl()).build());
                    innerConfig7 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_CODE_LOG, -1);
                    if (isDebug) {
                    }
                    if (innerConfig7 != 0) {
                    }
                    if (isDebug) {
                    }
                    initReporter(context, str, str2);
                    String string = r72.getString("debugkey", str9);
                    if (r72.getLong("timestamp", 0L) - System.currentTimeMillis() >= 0) {
                        r72.edit().clear().apply();
                        IntegrationTestingUtil.setIntegrationTestingInPeriod(false);
                    }
                    if (!enablePaLog) {
                    }
                    if (!enableLaunchLog) {
                    }
                    if (!enableMemLog) {
                    }
                    innerConfig6 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NET, -1);
                    if (isDebug) {
                    }
                    if (innerConfig6 != 0) {
                    }
                    innerConfig5 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NATIVE_H5, -1);
                    if (isDebug) {
                    }
                    if (innerConfig5 != 0) {
                    }
                    innerConfig4 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_PAGE, -1);
                    if (isDebug) {
                    }
                    if (innerConfig4 != 0) {
                    }
                    innerConfig3 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_POWER, -1);
                    if (isDebug) {
                    }
                    if (innerConfig3 != 0) {
                    }
                    innerConfig2 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_FLUTTER, -1);
                    if (isDebug) {
                    }
                    if (innerConfig2 != 0) {
                    }
                    innerConfig = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_MEMLEAK, -1);
                    if (isDebug) {
                    }
                    if (innerConfig != 0) {
                    }
                    sApmCallbackLimit = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CALLBACK_LIMIT, -1);
                    if (isDebug) {
                    }
                    if (isCodeLog) {
                    }
                }
            } else {
                str3 = KEY_HEADER_CARRIER;
            }
            if (innerConfig8 == -1) {
                return;
            }
        } catch (Throwable th4) {
            th = th4;
            str3 = KEY_HEADER_CARRIER;
        }
        try {
            int innerConfig92 = UMCrashUtils.getInnerConfig(mContext, UMCrashContent.APM_STATE_HIT_WL, 0);
            if (isDebug) {
                Log.i(TAG, "int apm. hitWlState is " + innerConfig92);
            }
            SamplingWhiteListUtil.setHitWL(innerConfig92 != 1);
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        SharedPreferences sharedPreferences22 = SharedPreferencesUtils.getSharedPreferences(context, INTEGRATIONTESTING_SP);
        try {
            initCrashState(context);
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("mDebug", isDebug);
            bundle2.putBoolean("mEncryptLog", isEncrypt);
            bundle2.putBoolean("mZipLog", isZip);
            bundle2.putBoolean("mEnableKillProcessAfterCrash", sIsKillProcessAfterCrash);
            bundle2.putBoolean(KEY_ENABLE_CRASH_JAVA, enableUCJavaLog);
            bundle2.putBoolean(KEY_ENABLE_CRASH_NATIVE, enableUCNativeLog);
            bundle2.putBoolean(KEY_ENABLE_ANR, enableUCANRLog);
            if (sIsEnableLogBackup) {
                sharedPreferences = sharedPreferences22;
                str4 = "";
            } else {
                sharedPreferences = sharedPreferences22;
                try {
                    bundle2.putBoolean("mBackupLogs", true);
                    StringBuilder sb4 = new StringBuilder();
                    str4 = "";
                    try {
                        sb4.append(context.getApplicationInfo().dataDir);
                        sb4.append(File.separator);
                        sb4.append("apm_backup_files");
                        bundle2.putString("mLogsBackupPathName", sb4.toString());
                    } catch (Throwable unused) {
                        r72 = sharedPreferences;
                        str9 = str4;
                    }
                } catch (Throwable unused2) {
                    str9 = "";
                    r72 = sharedPreferences;
                    innerConfig7 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_CODE_LOG, -1);
                    if (isDebug) {
                    }
                    if (innerConfig7 != 0) {
                    }
                    if (isDebug) {
                    }
                    initReporter(context, str, str2);
                    String string2 = r72.getString("debugkey", str9);
                    if (r72.getLong("timestamp", 0L) - System.currentTimeMillis() >= 0) {
                    }
                    if (!enablePaLog) {
                    }
                    if (!enableLaunchLog) {
                    }
                    if (!enableMemLog) {
                    }
                    innerConfig6 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NET, -1);
                    if (isDebug) {
                    }
                    if (innerConfig6 != 0) {
                    }
                    innerConfig5 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NATIVE_H5, -1);
                    if (isDebug) {
                    }
                    if (innerConfig5 != 0) {
                    }
                    innerConfig4 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_PAGE, -1);
                    if (isDebug) {
                    }
                    if (innerConfig4 != 0) {
                    }
                    innerConfig3 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_POWER, -1);
                    if (isDebug) {
                    }
                    if (innerConfig3 != 0) {
                    }
                    innerConfig2 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_FLUTTER, -1);
                    if (isDebug) {
                    }
                    if (innerConfig2 != 0) {
                    }
                    innerConfig = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_MEMLEAK, -1);
                    if (isDebug) {
                    }
                    if (innerConfig != 0) {
                    }
                    sApmCallbackLimit = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CALLBACK_LIMIT, -1);
                    if (isDebug) {
                    }
                    if (isCodeLog) {
                    }
                }
            }
            if (isDebug) {
                Log.i(TAG, "enable : java is " + enableJavaLog + ", native is " + enableNativeLog + ", anr is " + enableANRLog);
            }
            bundle2.putBoolean(KEY_ENABLE_CRASH_UNEXP, false);
            bundle2.putBoolean("mIsInternational", isIntl);
            bundle2.putBoolean("mDumpUserSolibBuildId", isBuildId);
            z11 = isIntl;
            str5 = UMCrashContent.UM_DOMAIN_APM_URL;
            if (z11) {
                str6 = KEY_HEADER_PUID;
                bundle2.putString("mCrashLogUploadUrl", "https://errnewlog.umeng.com/upload");
                bundle2.putString("mCrashSDKAuthUrl", UMCrashContent.UM_DOMAIN_APM_URL);
                bundle2.putString("mCrashRateUploadUrl", UMCrashContent.UM_DOMAIN_APM_URL);
                if (isDebug) {
                    Log.i(TAG, "crash rate domain is https://errnewlog.umeng.com");
                }
            } else {
                str6 = KEY_HEADER_PUID;
                bundle2.putString("mCrashLogUploadUrl", "https://errnewlogos.umeng.com/upload");
                bundle2.putString("mCrashSDKAuthUrl", UMCrashContent.UM_DOMAIN_APM_URL_INTL);
                bundle2.putString("mCrashRateUploadUrl", UMCrashContent.UM_DOMAIN_APM_URL_INTL);
                if (isDebug) {
                    Log.i(TAG, "crash log domain is https://errnewlogos.umeng.com");
                }
            }
            crashApiCreateInstanceEx = CrashApi.createInstanceEx(context, str, isDebug, bundle2, new CrashClientImpl());
            try {
                if (crashApiCreateInstanceEx == null) {
                    crashApiCreateInstanceEx.addHeaderInfo(KEY_HEADER_APPKEY, str);
                    crashApiCreateInstanceEx.addHeaderInfo(KEY_HEADER_CHANNEL, str2);
                    crashApiCreateInstanceEx.addHeaderInfo(KEY_HEADER_OS, "android");
                    crashApiCreateInstanceEx.addHeaderInfo(KEY_HEADER_CRASH_VERSION, crashSdkVersion);
                    String umid = UMCrashUtils.getUMID(context);
                    crashApiCreateInstanceEx.addHeaderInfo(KEY_HEADER_UMID, umid);
                    UCrash.addHeader(KEY_HEADER_APPKEY, str);
                    UCrash.addHeader(KEY_HEADER_CHANNEL, str2);
                    UCrash.addHeader(KEY_HEADER_OS, "android");
                    UCrash.addHeader(KEY_HEADER_CRASH_VERSION, crashSdkVersion);
                    UCrash.addHeader(KEY_HEADER_UMID, umid);
                    try {
                        String[] activeUser = UMCrashUtils.getActiveUser(context);
                        if (activeUser != null && activeUser.length == 2) {
                            str7 = str6;
                            try {
                                crashApiCreateInstanceEx.addHeaderInfo(str7, activeUser[1]);
                                String str11 = activeUser[0];
                                str8 = KEY_HEADER_PROVIDER;
                                try {
                                    crashApiCreateInstanceEx.addHeaderInfo(str8, str11);
                                    UCrash.addHeader(str7, activeUser[1]);
                                    UCrash.addHeader(str8, activeUser[0]);
                                } catch (Throwable unused3) {
                                    str9 = str4;
                                    try {
                                        crashApiCreateInstanceEx.addHeaderInfo(str7, str9);
                                        crashApiCreateInstanceEx.addHeaderInfo(str8, str9);
                                        UCrash.addHeader(str7, str9);
                                        UCrash.addHeader(str8, str9);
                                        String str12 = str3;
                                        crashApiCreateInstanceEx.addHeaderInfo(str12, UMCrashUtils.getNetworkOperatorName(context));
                                        UCrash.addHeader(str12, UMCrashUtils.getNetworkOperatorName(context));
                                        if (!TextUtils.isEmpty(userBver)) {
                                        }
                                        if (!TextUtils.isEmpty(userBsver)) {
                                        }
                                        if (!TextUtils.isEmpty(userBesrial)) {
                                        }
                                        int networkTypeUmeng = NetworkUtil.getNetworkTypeUmeng(context);
                                        crashApiCreateInstanceEx.addHeaderInfo(KEY_HEADER_NETWORK_TYPE, str9 + networkTypeUmeng);
                                        UCrash.addHeader(KEY_HEADER_NETWORK_TYPE, str9 + networkTypeUmeng);
                                        if (UMCrashUtils.isHarmony(context)) {
                                        }
                                        registerInfoCallback(crashApiCreateInstanceEx);
                                        if (context instanceof Application) {
                                        }
                                        WorkThreadUtil.submit(new Runnable() { // from class: com.umeng.umcrash.UMCrash.3
                                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                            @Override // java.lang.Runnable
                                            public void run() {
                                                NBSRunnableInstrumentation.preRunMethod(this);
                                                try {
                                                    String[] networkAccessMode = NetworkUtil.getNetworkAccessMode(context);
                                                    if ("Wi-Fi".equals(networkAccessMode[0])) {
                                                        crashApiCreateInstanceEx.addHeaderInfo(UMCrash.KEY_HEADER_ACCESS, "wifi");
                                                        UCrash.addHeader(UMCrash.KEY_HEADER_ACCESS, "wifi");
                                                    } else if ("2G/3G".equals(networkAccessMode[0])) {
                                                        crashApiCreateInstanceEx.addHeaderInfo(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
                                                        UCrash.addHeader(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
                                                    } else {
                                                        crashApiCreateInstanceEx.addHeaderInfo(UMCrash.KEY_HEADER_ACCESS, "unknow");
                                                        UCrash.addHeader(UMCrash.KEY_HEADER_ACCESS, "unknow");
                                                    }
                                                    if (!"".equals(networkAccessMode[1])) {
                                                        crashApiCreateInstanceEx.addHeaderInfo(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
                                                        UCrash.addHeader(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
                                                    }
                                                } catch (Throwable th6) {
                                                    th6.printStackTrace();
                                                }
                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                            }
                                        });
                                        r72 = r72;
                                        UCrashConfig.Builder javaCrashRethrow2 = new UCrashConfig.Builder().setLogEnable(isDebug).setJavaCrashEnable(enableUMJavaLog).setNativeCrashEnable(enableUMNativeLog).setAnrEnable(enableUMANRLog).setAnrTraceHkEnable(enableUMAnrTrace).setCustomEnable(enableUMUserLog).setCustomUploadImmediately(isUploadNowUserCrash).setBackupEnable(sIsEnableLogBackup).setBackupDir(context.getApplicationInfo().dataDir + File.separator + "apm_backup_files").setJavaDumpAllThreads(sIsDumpAllStackTrace).setNativeDumpAllThreads(sIsDumpAllStackTrace).setJavaCrashRethrow(!sIsKillProcessAfterCrash);
                                        StringBuilder sb32 = new StringBuilder();
                                        if (isIntl) {
                                        }
                                        sb32.append(str5);
                                        sb32.append("/upload");
                                        UCrash.init(context, javaCrashRethrow2.setUrl(sb32.toString()).setCallback(new UCrashCallbackImpl()).build());
                                    } catch (Throwable unused4) {
                                        r72 = sharedPreferences;
                                        innerConfig7 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_CODE_LOG, -1);
                                        if (isDebug) {
                                        }
                                        if (innerConfig7 != 0) {
                                        }
                                        if (isDebug) {
                                        }
                                        initReporter(context, str, str2);
                                        String string22 = r72.getString("debugkey", str9);
                                        if (r72.getLong("timestamp", 0L) - System.currentTimeMillis() >= 0) {
                                        }
                                        if (!enablePaLog) {
                                        }
                                        if (!enableLaunchLog) {
                                        }
                                        if (!enableMemLog) {
                                        }
                                        innerConfig6 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NET, -1);
                                        if (isDebug) {
                                        }
                                        if (innerConfig6 != 0) {
                                        }
                                        innerConfig5 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NATIVE_H5, -1);
                                        if (isDebug) {
                                        }
                                        if (innerConfig5 != 0) {
                                        }
                                        innerConfig4 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_PAGE, -1);
                                        if (isDebug) {
                                        }
                                        if (innerConfig4 != 0) {
                                        }
                                        innerConfig3 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_POWER, -1);
                                        if (isDebug) {
                                        }
                                        if (innerConfig3 != 0) {
                                        }
                                        innerConfig2 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_FLUTTER, -1);
                                        if (isDebug) {
                                        }
                                        if (innerConfig2 != 0) {
                                        }
                                        innerConfig = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_MEMLEAK, -1);
                                        if (isDebug) {
                                        }
                                        if (innerConfig != 0) {
                                        }
                                        sApmCallbackLimit = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CALLBACK_LIMIT, -1);
                                        if (isDebug) {
                                        }
                                        if (isCodeLog) {
                                        }
                                    }
                                    innerConfig7 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_CODE_LOG, -1);
                                    if (isDebug) {
                                    }
                                    if (innerConfig7 != 0) {
                                    }
                                    if (isDebug) {
                                    }
                                    initReporter(context, str, str2);
                                    String string222 = r72.getString("debugkey", str9);
                                    if (r72.getLong("timestamp", 0L) - System.currentTimeMillis() >= 0) {
                                    }
                                    if (!enablePaLog) {
                                    }
                                    if (!enableLaunchLog) {
                                    }
                                    if (!enableMemLog) {
                                    }
                                    innerConfig6 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NET, -1);
                                    if (isDebug) {
                                    }
                                    if (innerConfig6 != 0) {
                                    }
                                    innerConfig5 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NATIVE_H5, -1);
                                    if (isDebug) {
                                    }
                                    if (innerConfig5 != 0) {
                                    }
                                    innerConfig4 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_PAGE, -1);
                                    if (isDebug) {
                                    }
                                    if (innerConfig4 != 0) {
                                    }
                                    innerConfig3 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_POWER, -1);
                                    if (isDebug) {
                                    }
                                    if (innerConfig3 != 0) {
                                    }
                                    innerConfig2 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_FLUTTER, -1);
                                    if (isDebug) {
                                    }
                                    if (innerConfig2 != 0) {
                                    }
                                    innerConfig = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_MEMLEAK, -1);
                                    if (isDebug) {
                                    }
                                    if (innerConfig != 0) {
                                    }
                                    sApmCallbackLimit = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CALLBACK_LIMIT, -1);
                                    if (isDebug) {
                                    }
                                    if (isCodeLog) {
                                    }
                                }
                            } catch (Throwable unused5) {
                                str8 = KEY_HEADER_PROVIDER;
                                str9 = str4;
                                crashApiCreateInstanceEx.addHeaderInfo(str7, str9);
                                crashApiCreateInstanceEx.addHeaderInfo(str8, str9);
                                UCrash.addHeader(str7, str9);
                                UCrash.addHeader(str8, str9);
                                String str122 = str3;
                                crashApiCreateInstanceEx.addHeaderInfo(str122, UMCrashUtils.getNetworkOperatorName(context));
                                UCrash.addHeader(str122, UMCrashUtils.getNetworkOperatorName(context));
                                if (!TextUtils.isEmpty(userBver)) {
                                }
                                if (!TextUtils.isEmpty(userBsver)) {
                                }
                                if (!TextUtils.isEmpty(userBesrial)) {
                                }
                                int networkTypeUmeng2 = NetworkUtil.getNetworkTypeUmeng(context);
                                crashApiCreateInstanceEx.addHeaderInfo(KEY_HEADER_NETWORK_TYPE, str9 + networkTypeUmeng2);
                                UCrash.addHeader(KEY_HEADER_NETWORK_TYPE, str9 + networkTypeUmeng2);
                                if (UMCrashUtils.isHarmony(context)) {
                                }
                                registerInfoCallback(crashApiCreateInstanceEx);
                                if (context instanceof Application) {
                                }
                                WorkThreadUtil.submit(new Runnable() { // from class: com.umeng.umcrash.UMCrash.3
                                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        NBSRunnableInstrumentation.preRunMethod(this);
                                        try {
                                            String[] networkAccessMode = NetworkUtil.getNetworkAccessMode(context);
                                            if ("Wi-Fi".equals(networkAccessMode[0])) {
                                                crashApiCreateInstanceEx.addHeaderInfo(UMCrash.KEY_HEADER_ACCESS, "wifi");
                                                UCrash.addHeader(UMCrash.KEY_HEADER_ACCESS, "wifi");
                                            } else if ("2G/3G".equals(networkAccessMode[0])) {
                                                crashApiCreateInstanceEx.addHeaderInfo(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
                                                UCrash.addHeader(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
                                            } else {
                                                crashApiCreateInstanceEx.addHeaderInfo(UMCrash.KEY_HEADER_ACCESS, "unknow");
                                                UCrash.addHeader(UMCrash.KEY_HEADER_ACCESS, "unknow");
                                            }
                                            if (!"".equals(networkAccessMode[1])) {
                                                crashApiCreateInstanceEx.addHeaderInfo(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
                                                UCrash.addHeader(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
                                            }
                                        } catch (Throwable th6) {
                                            th6.printStackTrace();
                                        }
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                });
                                r72 = r72;
                                UCrashConfig.Builder javaCrashRethrow22 = new UCrashConfig.Builder().setLogEnable(isDebug).setJavaCrashEnable(enableUMJavaLog).setNativeCrashEnable(enableUMNativeLog).setAnrEnable(enableUMANRLog).setAnrTraceHkEnable(enableUMAnrTrace).setCustomEnable(enableUMUserLog).setCustomUploadImmediately(isUploadNowUserCrash).setBackupEnable(sIsEnableLogBackup).setBackupDir(context.getApplicationInfo().dataDir + File.separator + "apm_backup_files").setJavaDumpAllThreads(sIsDumpAllStackTrace).setNativeDumpAllThreads(sIsDumpAllStackTrace).setJavaCrashRethrow(!sIsKillProcessAfterCrash);
                                StringBuilder sb322 = new StringBuilder();
                                if (isIntl) {
                                }
                                sb322.append(str5);
                                sb322.append("/upload");
                                UCrash.init(context, javaCrashRethrow22.setUrl(sb322.toString()).setCallback(new UCrashCallbackImpl()).build());
                                innerConfig7 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_CODE_LOG, -1);
                                if (isDebug) {
                                }
                                if (innerConfig7 != 0) {
                                }
                                if (isDebug) {
                                }
                                initReporter(context, str, str2);
                                String string2222 = r72.getString("debugkey", str9);
                                if (r72.getLong("timestamp", 0L) - System.currentTimeMillis() >= 0) {
                                }
                                if (!enablePaLog) {
                                }
                                if (!enableLaunchLog) {
                                }
                                if (!enableMemLog) {
                                }
                                innerConfig6 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NET, -1);
                                if (isDebug) {
                                }
                                if (innerConfig6 != 0) {
                                }
                                innerConfig5 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NATIVE_H5, -1);
                                if (isDebug) {
                                }
                                if (innerConfig5 != 0) {
                                }
                                innerConfig4 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_PAGE, -1);
                                if (isDebug) {
                                }
                                if (innerConfig4 != 0) {
                                }
                                innerConfig3 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_POWER, -1);
                                if (isDebug) {
                                }
                                if (innerConfig3 != 0) {
                                }
                                innerConfig2 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_FLUTTER, -1);
                                if (isDebug) {
                                }
                                if (innerConfig2 != 0) {
                                }
                                innerConfig = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_MEMLEAK, -1);
                                if (isDebug) {
                                }
                                if (innerConfig != 0) {
                                }
                                sApmCallbackLimit = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CALLBACK_LIMIT, -1);
                                if (isDebug) {
                                }
                                if (isCodeLog) {
                                }
                            }
                        }
                        str9 = str4;
                    } catch (Throwable unused6) {
                        str7 = str6;
                    }
                    String str1222 = str3;
                    crashApiCreateInstanceEx.addHeaderInfo(str1222, UMCrashUtils.getNetworkOperatorName(context));
                    UCrash.addHeader(str1222, UMCrashUtils.getNetworkOperatorName(context));
                    if (!TextUtils.isEmpty(userBver)) {
                        crashApiCreateInstanceEx.addHeaderInfo(KEY_HEADER_BVER, userBver);
                        UCrash.addHeader(KEY_HEADER_BVER, userBver);
                    }
                    if (!TextUtils.isEmpty(userBsver)) {
                        crashApiCreateInstanceEx.addHeaderInfo(KEY_HEADER_BSVER, userBsver);
                        UCrash.addHeader(KEY_HEADER_BSVER, userBsver);
                    }
                    if (!TextUtils.isEmpty(userBesrial)) {
                        crashApiCreateInstanceEx.addHeaderInfo(KEY_HEADER_BESRIAL, userBesrial);
                        UCrash.addHeader(KEY_HEADER_BESRIAL, userBesrial);
                    }
                    try {
                        int networkTypeUmeng22 = NetworkUtil.getNetworkTypeUmeng(context);
                        crashApiCreateInstanceEx.addHeaderInfo(KEY_HEADER_NETWORK_TYPE, str9 + networkTypeUmeng22);
                        UCrash.addHeader(KEY_HEADER_NETWORK_TYPE, str9 + networkTypeUmeng22);
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                    try {
                        if (UMCrashUtils.isHarmony(context)) {
                            crashApiCreateInstanceEx.addHeaderInfo("others_OS", "harmony");
                            UCrash.addHeader("others_OS", "harmony");
                        } else {
                            crashApiCreateInstanceEx.addHeaderInfo("others_OS", "Android");
                            UCrash.addHeader("others_OS", "Android");
                        }
                    } catch (Throwable th7) {
                        th7.printStackTrace();
                    }
                    registerInfoCallback(crashApiCreateInstanceEx);
                    if (context instanceof Application) {
                        final SharedPreferences sharedPreferences3 = sharedPreferences;
                        ((Application) context).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.umcrash.UMCrash.2
                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityCreated(Activity activity, Bundle bundle3) throws NumberFormatException {
                                Intent intent;
                                Uri data;
                                String scheme;
                                long j11;
                                UMCrash.saveActivityState(activity.getClass().getName(), UMCrash.KEY_ACTIITY_ON_CREATED);
                                if (UMCrash.index == 0 && (intent = activity.getIntent()) != null && (data = intent.getData()) != null && (scheme = data.getScheme()) != null && !scheme.isEmpty()) {
                                    if (scheme.contains("um." + str)) {
                                        Set<String> queryParameterNames = data.getQueryParameterNames();
                                        if (queryParameterNames.contains(UMCrash.IT_DEBUGKEY) && queryParameterNames.contains(UMCrash.IT_SENDAGING)) {
                                            String queryParameter = data.getQueryParameter(UMCrash.IT_DEBUGKEY);
                                            try {
                                                j11 = Long.parseLong(data.getQueryParameter(UMCrash.IT_SENDAGING));
                                            } catch (NumberFormatException unused7) {
                                                j11 = 0;
                                            }
                                            if (j11 < 0) {
                                                sharedPreferences3.edit().clear().apply();
                                                IntegrationTestingUtil.setIntegrationTestingInPeriod(false);
                                                return;
                                            }
                                            if (j11 > 6) {
                                                j11 = 6;
                                            }
                                            sharedPreferences3.edit().putString("debugkey", queryParameter).apply();
                                            sharedPreferences3.edit().putLong("timestamp", System.currentTimeMillis() + (j11 * 3600000)).apply();
                                            UMCrashUtils.setIntegrationTesingParams(queryParameter);
                                            IntegrationTestingUtil.setIntegrationTestingInPeriod(true);
                                        }
                                    }
                                }
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityDestroyed(Activity activity) {
                                UMCrash.saveActivityState(activity.getClass().getName(), UMCrash.KEY_ACTIITY_ON_DESTROYED);
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityPaused(Activity activity) {
                                UMCrash.saveActivityState(activity.getClass().getName(), UMCrash.KEY_ACTIITY_ON_PAUSED);
                                UMCrash.access$1610();
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityResumed(Activity activity) {
                                UMCrash.saveActivityState(activity.getClass().getName(), UMCrash.KEY_ACTIITY_ON_RESUMED);
                                UMMemoryMonitor.get().onActivityResumed(activity);
                                PowerManager.onActivityResumed(activity);
                                UMCrash.access$1608();
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityStarted(Activity activity) {
                                UMCrash.saveActivityState(activity.getClass().getName(), UMCrash.KEY_ACTIITY_ON_STARTED);
                                UMMemoryMonitor.get().onActivityStarted(activity);
                                PowerManager.onActivityStarted(activity);
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityStopped(Activity activity) {
                                UMCrash.saveActivityState(activity.getClass().getName(), UMCrash.KEY_ACTIITY_ON_STOPPED);
                                UMMemoryMonitor.get().onActivityStopped(activity);
                                PowerManager.onActivityStopped(activity);
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public void onActivitySaveInstanceState(Activity activity, Bundle bundle3) {
                            }
                        });
                        r72 = sharedPreferences3;
                    } else {
                        r72 = sharedPreferences;
                        Log.e(TAG, "context not instanceof application.");
                    }
                    try {
                        WorkThreadUtil.submit(new Runnable() { // from class: com.umeng.umcrash.UMCrash.3
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                try {
                                    String[] networkAccessMode = NetworkUtil.getNetworkAccessMode(context);
                                    if ("Wi-Fi".equals(networkAccessMode[0])) {
                                        crashApiCreateInstanceEx.addHeaderInfo(UMCrash.KEY_HEADER_ACCESS, "wifi");
                                        UCrash.addHeader(UMCrash.KEY_HEADER_ACCESS, "wifi");
                                    } else if ("2G/3G".equals(networkAccessMode[0])) {
                                        crashApiCreateInstanceEx.addHeaderInfo(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
                                        UCrash.addHeader(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
                                    } else {
                                        crashApiCreateInstanceEx.addHeaderInfo(UMCrash.KEY_HEADER_ACCESS, "unknow");
                                        UCrash.addHeader(UMCrash.KEY_HEADER_ACCESS, "unknow");
                                    }
                                    if (!"".equals(networkAccessMode[1])) {
                                        crashApiCreateInstanceEx.addHeaderInfo(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
                                        UCrash.addHeader(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
                                    }
                                } catch (Throwable th62) {
                                    th62.printStackTrace();
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                        r72 = r72;
                    } catch (Throwable th8) {
                        th8.printStackTrace();
                        r72 = r72;
                    }
                } else {
                    r72 = sharedPreferences;
                    str9 = str4;
                    Log.e(TAG, "create CrashAPI is null.");
                }
                UCrashConfig.Builder javaCrashRethrow222 = new UCrashConfig.Builder().setLogEnable(isDebug).setJavaCrashEnable(enableUMJavaLog).setNativeCrashEnable(enableUMNativeLog).setAnrEnable(enableUMANRLog).setAnrTraceHkEnable(enableUMAnrTrace).setCustomEnable(enableUMUserLog).setCustomUploadImmediately(isUploadNowUserCrash).setBackupEnable(sIsEnableLogBackup).setBackupDir(context.getApplicationInfo().dataDir + File.separator + "apm_backup_files").setJavaDumpAllThreads(sIsDumpAllStackTrace).setNativeDumpAllThreads(sIsDumpAllStackTrace).setJavaCrashRethrow(!sIsKillProcessAfterCrash);
                StringBuilder sb3222 = new StringBuilder();
                if (isIntl) {
                    str5 = UMCrashContent.UM_DOMAIN_APM_URL_INTL;
                }
                sb3222.append(str5);
                sb3222.append("/upload");
                UCrash.init(context, javaCrashRethrow222.setUrl(sb3222.toString()).setCallback(new UCrashCallbackImpl()).build());
            } catch (Throwable unused7) {
            }
        } catch (Throwable unused8) {
            r72 = sharedPreferences22;
            str9 = "";
        }
        try {
            innerConfig7 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_CODE_LOG, -1);
            if (isDebug) {
                Log.i(TAG, "inner config : code log rate is " + innerConfig7);
            }
            if (innerConfig7 != 0) {
                if (isDebug) {
                    Log.i(TAG, "inner config : code log close.");
                }
            } else if (innerConfig7 == 100) {
                if (isDebug) {
                    Log.i(TAG, "inner config : code log open.");
                }
                if (enableCodeLog) {
                    if (TextUtils.isEmpty(ULogManager.getDeviceID())) {
                        String umid2 = UMCrashUtils.getUMID(mContext);
                        if (isDebug) {
                            Log.i(TAG, "inner config : code log set umid is " + umid2);
                        }
                        ULogManager.setDeviceID(umid2);
                    }
                    isCodeLog = true;
                }
            }
            if (isDebug) {
                Log.i(TAG, "enable codeLog is " + isCodeLog);
            }
        } catch (Throwable th9) {
            th9.printStackTrace();
        }
        try {
            initReporter(context, str, str2);
        } catch (Throwable th10) {
            th10.printStackTrace();
        }
        try {
            String string22222 = r72.getString("debugkey", str9);
            if (r72.getLong("timestamp", 0L) - System.currentTimeMillis() >= 0 || TextUtils.isEmpty(string22222)) {
                r72.edit().clear().apply();
                IntegrationTestingUtil.setIntegrationTestingInPeriod(false);
            } else {
                IntegrationTestingUtil.setIntegrationTestingInPeriod(true);
                UMCrashUtils.setIntegrationTesingParams(string22222);
            }
        } catch (Throwable th11) {
            th11.printStackTrace();
        }
        try {
            if (!enablePaLog) {
                WorkThreadUtil.submit(new Runnable() { // from class: com.umeng.umcrash.UMCrash.4
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            PAFactory.Builder builder = new PAFactory.Builder(context.getApplicationContext(), new IEfsReporter() { // from class: com.umeng.umcrash.UMCrash.4.1
                                @Override // com.efs.sdk.p290pa.config.IEfsReporter
                                public EfsReporter getReporter() {
                                    return UMCrash.sReporter;
                                }
                            });
                            builder.packageLevel(PackageLevel.RELEASE);
                            builder.timeoutTime(UMCrash.paTimeoutTime);
                            builder.setPaClient(new PaClientImpl());
                            PAFactory pAFactoryBuild = builder.build();
                            pAFactoryBuild.getPaInstance().start();
                            boolean unused9 = UMCrash.isPA = pAFactoryBuild.getConfigManager().enableTracer();
                        } catch (Throwable th12) {
                            th12.printStackTrace();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            } else if (isDebug) {
                Log.e(TAG, "enablePaLog is false");
            }
        } catch (Throwable th12) {
            th12.printStackTrace();
        }
        try {
            if (!enableLaunchLog) {
                LaunchManager.init(context, sReporter);
                try {
                    if (LaunchManager.getLaunchConfigManager() != null) {
                        isLa = LaunchManager.getLaunchConfigManager().enableTracer();
                    }
                } catch (Throwable th13) {
                    th13.printStackTrace();
                }
                String umid3 = UMCrashUtils.getUMID(context);
                if (umid3 == null || TextUtils.isEmpty(umid3)) {
                    if (isDebug) {
                        Log.i(TAG, "begin register common callback.  key is umid.");
                    }
                    ImprintHandler.getImprintService(context).registImprintCallback("umid", new UMImprintChangeCallback() { // from class: com.umeng.umcrash.UMCrash.5
                        @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                        public void onImprintValueChanged(String str13, String str14) {
                            if (UMCrash.isDebug) {
                                Log.i(UMCrash.TAG, "common callback.  key is " + str13 + "; value is " + str14);
                            }
                            try {
                                if ("umid".equals(str13)) {
                                    LaunchManager.sendLaunchCache(context, str14);
                                    ImprintHandler.getImprintService(context).unregistImprintCallback("umid", this);
                                }
                            } catch (Throwable th14) {
                                th14.printStackTrace();
                            }
                        }
                    });
                }
            } else if (isDebug) {
                Log.e(TAG, "enableLaunchLog is false");
            }
        } catch (Throwable th14) {
            th14.printStackTrace();
        }
        try {
            if (!enableMemLog) {
                UMMemoryMonitor.get().start(context, sReporter);
            } else if (isDebug) {
                Log.e(TAG, "enableMemLog is false");
            }
        } catch (Throwable th15) {
            th15.printStackTrace();
        }
        try {
            innerConfig6 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NET, -1);
            if (isDebug) {
                Log.i(TAG, "inner config : net rate is " + innerConfig6);
            }
            if (innerConfig6 != 0) {
                if (isDebug) {
                    Log.i(TAG, "inner config : net close.");
                }
            } else if (innerConfig6 == 100) {
                if (isDebug) {
                    Log.i(TAG, "inner config : net open.");
                }
                if (enableNetLog) {
                    NetManager.init(context, sReporter);
                    try {
                        if (NetManager.getNetConfigManager() != null) {
                            isNet = NetManager.getNetConfigManager().enableTracer();
                        }
                    } catch (Throwable th16) {
                        th16.printStackTrace();
                    }
                } else if (isDebug) {
                    Log.e(TAG, "enableNetLog is false");
                }
            }
        } catch (Throwable th17) {
            th17.printStackTrace();
        }
        try {
            innerConfig5 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NATIVE_H5, -1);
            if (isDebug) {
                Log.i(TAG, "inner config : nativeH5Rate is " + innerConfig5);
            }
            if (innerConfig5 != 0) {
                if (isDebug) {
                    Log.i(TAG, "inner config : h5 close.");
                }
            } else if (innerConfig5 == 100) {
                if (isDebug) {
                    Log.i(TAG, "inner config : h5 open.");
                }
                if (enableH5PageLog) {
                    H5Manager.init(context, sReporter);
                } else if (isDebug) {
                    Log.e(TAG, "enableH5PageLog is false");
                }
            }
        } catch (Throwable th18) {
            th18.printStackTrace();
        }
        try {
            innerConfig4 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_PAGE, -1);
            if (isDebug) {
                Log.i(TAG, "inner config : page rate is " + innerConfig4);
            }
            if (innerConfig4 != 0) {
                if (isDebug) {
                    Log.i(TAG, "inner config : page close.");
                }
            } else if (innerConfig4 == 100) {
                if (isDebug) {
                    Log.i(TAG, "inner config : page open.");
                }
                if (enablePageLog) {
                    PageManger.init(mContext, sReporter);
                    try {
                        if (PageManger.getPageConfigManger() != null) {
                            isPage = PageManger.getPageConfigManger().enableTracer();
                        }
                    } catch (Throwable th19) {
                        th19.printStackTrace();
                    }
                } else if (isDebug) {
                    Log.e(TAG, "enablePageLog is false");
                }
            }
        } catch (Throwable th20) {
            th20.printStackTrace();
        }
        try {
            innerConfig3 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_POWER, -1);
            if (isDebug) {
                Log.i(TAG, "inner config : power rate is " + innerConfig3);
            }
            if (innerConfig3 != 0) {
                if (isDebug) {
                    Log.i(TAG, "inner config : power close.");
                }
            } else if (innerConfig3 == 100) {
                if (isDebug) {
                    Log.i(TAG, "inner config : power open.");
                }
                if (enablePowerLog) {
                    PowerManager.init(mContext, sReporter);
                    try {
                        if (PowerManager.getPowerConfigManager() != null) {
                            isPower = PowerManager.getPowerConfigManager().enableTracer();
                        }
                    } catch (Throwable th21) {
                        th21.printStackTrace();
                    }
                } else if (isDebug) {
                    Log.e(TAG, "enablePowerLog is false");
                }
            }
        } catch (Throwable th22) {
            th22.printStackTrace();
        }
        try {
            innerConfig2 = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_FLUTTER, -1);
            if (isDebug) {
                Log.i(TAG, "inner config : flutter rate is " + innerConfig2);
            }
            if (innerConfig2 != 0) {
                if (isDebug) {
                    Log.i(TAG, "inner config : flutter close.");
                }
            } else if (innerConfig2 == 100) {
                if (isDebug) {
                    Log.i(TAG, "inner config : flutter open.");
                }
                if (enableFlutterLog) {
                    FlutterManager.init(mContext, sReporter);
                    try {
                        if (FlutterManager.getFlutterConfigManager() != null) {
                            isFlutter = FlutterManager.getFlutterConfigManager().isFlutterEnable();
                        }
                    } catch (Throwable th23) {
                        th23.printStackTrace();
                    }
                } else if (isDebug) {
                    Log.e(TAG, "enableFlutterLog is false");
                }
            }
        } catch (Throwable th24) {
            th24.printStackTrace();
        }
        try {
            innerConfig = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_MEMLEAK, -1);
            if (isDebug) {
                Log.i(TAG, "inner config : memleak rate is " + innerConfig);
            }
            if (innerConfig != 0) {
                if (isDebug) {
                    Log.i(TAG, "inner config : memleak close.");
                }
            } else if (innerConfig == 100) {
                if (isDebug) {
                    Log.i(TAG, "inner config : memleak open.");
                }
                if (enableMemLeakLog) {
                    MemLeakManager.init(mContext, sReporter, new MemLeakClientImpl());
                    try {
                        if (MemLeakManager.getMemLeakConfigManager() != null) {
                            isMemLeak = MemLeakManager.getMemLeakConfigManager().enableTracer();
                        }
                    } catch (Throwable th25) {
                        th25.printStackTrace();
                    }
                } else if (isDebug) {
                    Log.e(TAG, "enableMemLeakLog is false");
                }
            }
        } catch (Throwable th26) {
            th26.printStackTrace();
        }
        try {
            sApmCallbackLimit = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CALLBACK_LIMIT, -1);
            if (isDebug) {
                Log.i(TAG, "inner config : callback limit is " + sApmCallbackLimit);
            }
        } catch (Throwable th27) {
            th27.printStackTrace();
        }
        if (isCodeLog) {
            return;
        }
        ULogManager.init(mContext, sReporter);
    }

    public static void registerUMCrashCallback(UMCrashCallback uMCrashCallback) {
        if (uMCrashCallback == null) {
            Log.e(TAG, "callback error.");
            return;
        }
        mUMCrashCallback = uMCrashCallback;
        if (CrashApi.getInstance() != null) {
            CrashApi.getInstance().registerInfoCallback(KEY_CALLBACK_USER_STRING, 1048593);
        } else {
            Log.e(TAG, "callback error, instance is null.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CrashClientImpl implements ICrashClient {
        private CrashClientImpl() {
        }

        @Override // com.p457uc.crashsdk.export.ICrashClient
        public String onGetCallbackInfo(String str, boolean z11) {
            if (UMCrash.KEY_CALLBACK_UMID.equals(str)) {
                return UMCrashUtils.getUMID(UMCrash.mContext);
            }
            if (UMCrash.KEY_CALLBACK_UM_INFOS.equals(str)) {
                return UMCrash.generateUMInfos();
            }
            if (UMCrash.KEY_CALLBACK_USER_STRING.equals(str)) {
                return UMCrash.generateNormalUserString();
            }
            if (UMCrash.KEY_CALLBACK_USER_STRING_JAVA.equals(str)) {
                return UMCrash.generateJavaUserString();
            }
            if (UMCrash.KEY_CALLBACK_USER_STRING_NATIVE.equals(str)) {
                return UMCrash.generateNativeUserString();
            }
            if (UMCrash.KEY_CALLBACK_USER_STRING_ANR.equals(str)) {
                return UMCrash.generateANRUserString();
            }
            if (UMCrash.KEY_CALLBACK_USER_STRING_CUSTOM_LOG.equals(str)) {
                return UMCrash.generateCustomUserString();
            }
            return null;
        }

        @Override // com.p457uc.crashsdk.export.ICrashClient
        public File onBeforeUploadLog(File file) {
            return file;
        }

        @Override // com.p457uc.crashsdk.export.ICrashClient
        public void onCrashRestarting(boolean z11) {
        }

        @Override // com.p457uc.crashsdk.export.ICrashClient
        public void onLogGenerated(File file, String str) {
        }

        @Override // com.p457uc.crashsdk.export.ICrashClient
        public void onAddCrashStats(String str, int i11, int i12) {
        }

        @Override // com.p457uc.crashsdk.export.ICrashClient
        public void onClientProcessLogGenerated(String str, File file, String str2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MemLeakClientImpl implements IMemLeakClient {
        private MemLeakClientImpl() {
        }

        @Override // com.efs.sdk.memleaksdk.IMemLeakClient
        public String onGetCallbackInfo(String str) {
            String strOnCallback;
            String string = null;
            if (UMCrash.KEY_CALLBACK_PAGE_ACTION.equals(str)) {
                try {
                    if (UMCrash.mArrayList != null && UMCrash.mArrayList.size() > 0) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("source", 0);
                        jSONObject.put("action_name", "page_view");
                        jSONObject.put("action_page_state", UMCrash.isPage);
                        JSONArray jSONArray = new JSONArray();
                        for (int i11 = 0; i11 < UMCrash.mArrayList.size(); i11++) {
                            String str2 = (String) UMCrash.mArrayList.get(i11);
                            if (str2 != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("name", str2);
                                jSONArray.put(jSONObject2);
                            }
                        }
                        jSONObject.put("action_parameter", jSONArray);
                        string = jSONObject.toString();
                        if (UMCrash.isDebug) {
                            Log.i(UMCrash.TAG, "page json is " + string);
                        }
                    }
                } catch (Throwable unused) {
                }
                return string;
            }
            if (UMCrash.KEY_CALLBACK_USER_STRING.equals(str)) {
                if (UMCrash.mUMCrashCallbackWithType != null) {
                    String strOnCallback2 = UMCrash.mUMCrashCallbackWithType.onCallback(IUMCrashCallbackWithType.CrashType.CRASH_TYPE_MEM_LEAK);
                    if (strOnCallback2 == null) {
                        return null;
                    }
                    if (strOnCallback2.trim().getBytes().length > Math.max(20480, UMCrash.sApmCallbackLimit)) {
                        return UMCrashUtils.splitByByte(strOnCallback2, Math.max(20480, UMCrash.sApmCallbackLimit));
                    }
                    return strOnCallback2;
                }
                if (UMCrash.mUMCrashCallback == null || (strOnCallback = UMCrash.mUMCrashCallback.onCallback()) == null) {
                    return null;
                }
                if (strOnCallback.trim().getBytes().length > Math.max(20480, UMCrash.sApmCallbackLimit)) {
                    return UMCrashUtils.splitByByte(strOnCallback, Math.max(20480, UMCrash.sApmCallbackLimit));
                }
                return strOnCallback;
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PaClientImpl implements IPaClient {
        private PaClientImpl() {
        }

        @Override // com.efs.sdk.p290pa.IPaClient
        public String onGetCallbackInfo(String str) {
            String strOnCallback;
            String string = null;
            if (UMCrash.KEY_CALLBACK_PAGE_ACTION.equals(str)) {
                try {
                    if (UMCrash.mArrayList != null && UMCrash.mArrayList.size() > 0) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("source", 0);
                        jSONObject.put("action_name", "page_view");
                        jSONObject.put("action_page_state", UMCrash.isPage);
                        JSONArray jSONArray = new JSONArray();
                        for (int i11 = 0; i11 < UMCrash.mArrayList.size(); i11++) {
                            String str2 = (String) UMCrash.mArrayList.get(i11);
                            if (str2 != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("name", str2);
                                jSONArray.put(jSONObject2);
                            }
                        }
                        jSONObject.put("action_parameter", jSONArray);
                        string = jSONObject.toString();
                        if (UMCrash.isDebug) {
                            Log.i(UMCrash.TAG, "page json is " + string);
                        }
                    }
                } catch (Throwable unused) {
                }
                return string;
            }
            if (UMCrash.KEY_CALLBACK_USER_STRING.equals(str)) {
                if (UMCrash.mUMCrashCallbackWithType != null) {
                    String strOnCallback2 = UMCrash.mUMCrashCallbackWithType.onCallback(IUMCrashCallbackWithType.CrashType.CRASH_TYPE_BLOCK);
                    if (strOnCallback2 == null) {
                        return null;
                    }
                    if (strOnCallback2.trim().getBytes().length > Math.max(20480, UMCrash.sApmCallbackLimit)) {
                        return UMCrashUtils.splitByByte(strOnCallback2, Math.max(20480, UMCrash.sApmCallbackLimit));
                    }
                    return strOnCallback2;
                }
                if (UMCrash.mUMCrashCallback == null || (strOnCallback = UMCrash.mUMCrashCallback.onCallback()) == null) {
                    return null;
                }
                if (strOnCallback.trim().getBytes().length > Math.max(20480, UMCrash.sApmCallbackLimit)) {
                    return UMCrashUtils.splitByByte(strOnCallback, Math.max(20480, UMCrash.sApmCallbackLimit));
                }
                return strOnCallback;
            }
            return null;
        }
    }

    public static /* synthetic */ int access$1608() {
        int i11 = index;
        index = i11 + 1;
        return i11;
    }

    public static /* synthetic */ int access$1610() {
        int i11 = index;
        index = i11 - 1;
        return i11;
    }

    @Deprecated
    public static void enableANRLog(boolean z11) {
        enableANRLog = z11;
    }

    public static void enableDumpAllStackTrace(boolean z11) {
        sIsDumpAllStackTrace = z11;
    }

    public static void enableJavaScriptBridge(View view) {
        try {
            H5Manager.setWebView(view);
        } catch (Throwable unused) {
        }
    }

    public static void enableKillProcessAfterCrash(boolean z11) {
        sIsKillProcessAfterCrash = z11;
    }

    public static void enableLogBackup(boolean z11) {
        sIsEnableLogBackup = z11;
    }

    @Deprecated
    public static void enableNativeLog(boolean z11) {
        enableNativeLog = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateANRUserString() {
        String strOnCallback;
        IUMCrashCallbackWithType iUMCrashCallbackWithType = mUMCrashCallbackWithType;
        if (iUMCrashCallbackWithType == null || (strOnCallback = iUMCrashCallbackWithType.onCallback(IUMCrashCallbackWithType.CrashType.CRASH_TYPE_ANR)) == null) {
            return null;
        }
        return strOnCallback.trim().getBytes().length > Math.max(20480, sApmCallbackLimit) ? UMCrashUtils.splitByByte(strOnCallback, Math.max(20480, sApmCallbackLimit)) : strOnCallback;
    }

    public static void generateCustomLog(Throwable th2, String str, boolean z11, boolean z12) {
        generateCustomLog(th2, str, (String) null, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateCustomUserString() {
        String strOnCallback;
        IUMCrashCallbackWithType iUMCrashCallbackWithType = mUMCrashCallbackWithType;
        if (iUMCrashCallbackWithType == null || (strOnCallback = iUMCrashCallbackWithType.onCallback(IUMCrashCallbackWithType.CrashType.CRASH_TYPE_CUSTOM_LOG)) == null) {
            return null;
        }
        return strOnCallback.trim().getBytes().length > Math.max(20480, sApmCallbackLimit) ? UMCrashUtils.splitByByte(strOnCallback, Math.max(20480, sApmCallbackLimit)) : strOnCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateJavaUserString() {
        String strOnCallback;
        IUMCrashCallbackWithType iUMCrashCallbackWithType = mUMCrashCallbackWithType;
        if (iUMCrashCallbackWithType == null || (strOnCallback = iUMCrashCallbackWithType.onCallback(IUMCrashCallbackWithType.CrashType.CRASH_TYPE_JAVA)) == null) {
            return null;
        }
        return strOnCallback.trim().getBytes().length > Math.max(20480, sApmCallbackLimit) ? UMCrashUtils.splitByByte(strOnCallback, Math.max(20480, sApmCallbackLimit)) : strOnCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateNativeUserString() {
        String strOnCallback;
        IUMCrashCallbackWithType iUMCrashCallbackWithType = mUMCrashCallbackWithType;
        if (iUMCrashCallbackWithType == null || (strOnCallback = iUMCrashCallbackWithType.onCallback(IUMCrashCallbackWithType.CrashType.CRASH_TYPE_NATIVE)) == null) {
            return null;
        }
        return strOnCallback.trim().getBytes().length > Math.max(20480, sApmCallbackLimit) ? UMCrashUtils.splitByByte(strOnCallback, Math.max(20480, sApmCallbackLimit)) : strOnCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateNormalUserString() {
        UMCrashCallback uMCrashCallback;
        String strOnCallback;
        if (mUMCrashCallbackWithType != null || (uMCrashCallback = mUMCrashCallback) == null || (strOnCallback = uMCrashCallback.onCallback()) == null) {
            return null;
        }
        return strOnCallback.trim().getBytes().length > Math.max(20480, sApmCallbackLimit) ? UMCrashUtils.splitByByte(strOnCallback, Math.max(20480, sApmCallbackLimit)) : strOnCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateUMInfos() {
        JSONObject jSONObject = new JSONObject();
        try {
            ArrayList<String> arrayList = mArrayList;
            if (arrayList != null && arrayList.size() > 0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("source", 0);
                jSONObject2.put("action_name", "page_view");
                jSONObject2.put("action_page_state", isPage);
                JSONArray jSONArray = new JSONArray();
                for (int i11 = 0; i11 < mArrayList.size(); i11++) {
                    String str = mArrayList.get(i11);
                    if (str != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("name", str);
                        jSONArray.put(jSONObject3);
                    }
                }
                jSONObject2.put("action_parameter", jSONArray);
                String string = jSONObject2.toString();
                if (isDebug) {
                    Log.i(TAG, "page json is " + string);
                }
                jSONObject.put(KEY_CALLBACK_PAGE_ACTION, string);
            }
        } catch (Throwable unused) {
        }
        try {
            jSONObject.put(KEY_CALLBACK_SESSION_ID, UMCrashUtils.getSessionId(mContext));
            jSONObject.put(KEY_CALLBACK_CUSTOM_LOG, UAPMCustomLogManager.getCustomLogs());
            jSONObject.put(KEY_CALLBACK_CUSTOM_MAPPING, InnerCustomMappingManager.getCustomMappingJsonStr());
            return jSONObject.toString();
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static EfsReporter getReporter() {
        return sReporter;
    }

    public static String getUMAPMFlag() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 0);
            jSONObject.put(CrashHianalyticsData.EVENT_ID_CRASH, 1);
            if (enableJavaLog) {
                jSONObject.put("crashJava", 1);
            } else {
                jSONObject.put("crashJava", 0);
            }
            if (enableNativeLog) {
                jSONObject.put("crashNative", 1);
            } else {
                jSONObject.put("crashNative", 0);
            }
            if (enableANRLog) {
                jSONObject.put("anr", 1);
            } else {
                jSONObject.put("anr", 0);
            }
            if (isPA) {
                jSONObject.put(C32377b.f125357k, 1);
            } else {
                jSONObject.put(C32377b.f125357k, 0);
            }
            if (isLa) {
                jSONObject.put("la", 1);
            } else {
                jSONObject.put("la", 0);
            }
            if (UMMemoryMonitor.get().isEnable()) {
                jSONObject.put("mem", 1);
            } else {
                jSONObject.put("mem", 0);
            }
            if (isNet) {
                jSONObject.put(C3087b.f3580k, 1);
            } else {
                jSONObject.put(C3087b.f3580k, 0);
            }
            if (H5Manager.getH5ConfigMananger() == null || !H5Manager.getH5ConfigMananger().isH5TracerEnable()) {
                jSONObject.put("h5", 0);
            } else {
                jSONObject.put("h5", 1);
            }
            if (isOpenUserCrash) {
                jSONObject.put("crashUser", 1);
            } else {
                jSONObject.put("crashUser", 0);
            }
            if (isPage) {
                jSONObject.put("page", 1);
            } else {
                jSONObject.put("page", 0);
            }
            if (isPower) {
                jSONObject.put("power", 1);
            } else {
                jSONObject.put("power", 0);
            }
            if (isCodeLog) {
                jSONObject.put("codelog", 1);
            } else {
                jSONObject.put("codelog", 0);
            }
            if (isMemLeak) {
                jSONObject.put("memleak", 1);
            } else {
                jSONObject.put("memleak", 0);
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public static void initConfig(Bundle bundle) {
        if (bundle != null) {
            if (bundle.getBoolean(KEY_ENABLE_CRASH_JAVA, true)) {
                enableJavaLog = true;
            } else {
                enableJavaLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_CRASH_NATIVE, true)) {
                enableNativeLog = true;
            } else {
                enableNativeLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_ANR, true)) {
                enableANRLog = true;
            } else {
                enableANRLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_PA, true)) {
                enablePaLog = true;
            } else {
                enablePaLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_LAUNCH, true)) {
                enableLaunchLog = true;
            } else {
                enableLaunchLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_MEM, true)) {
                enableMemLog = true;
            } else {
                enableMemLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_NET, true)) {
                enableNetLog = true;
            } else {
                enableNetLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_H5PAGE, true)) {
                enableH5PageLog = true;
            } else {
                enableH5PageLog = false;
            }
            paTimeoutTime = bundle.getLong(KEY_PA_TIMEOUT_TIME, 2000L);
            if (bundle.getBoolean(KEY_ENABLE_PAGE, true)) {
                enablePageLog = true;
            } else {
                enablePageLog = false;
            }
            try {
                if (bundle.getBoolean(KEY_ENABLE_CODE_LOG, true)) {
                    enableCodeLog = true;
                } else {
                    enableCodeLog = false;
                }
                ULogManager.setUserID(bundle.getString(KEY_LOG_USER_ID, ""));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (bundle.getBoolean(KEY_ENABLE_POWER, true)) {
                enablePowerLog = true;
            } else {
                enablePowerLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_FLUTTER, true)) {
                enableFlutterLog = true;
            } else {
                enableFlutterLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_MEMLEAK, true)) {
                enableMemLeakLog = true;
            } else {
                enableMemLeakLog = false;
            }
        }
    }

    private static void initCrashState(Context context) {
        try {
            if (enableJavaLog) {
                boolean zRandom = UMCrashUtils.random(UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_UM_CRASH_JAVA_SAMPLING_RATE, 100));
                enableUMJavaLog = zRandom;
                if (!zRandom) {
                    enableUCJavaLog = UMCrashUtils.random(UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CRASH_JAVA_SAMPLING_RATE, 100));
                }
                enableJavaLog = enableUMJavaLog || enableUCJavaLog;
            } else {
                enableUMJavaLog = false;
                enableUCJavaLog = false;
            }
            if (enableNativeLog) {
                boolean zRandom2 = UMCrashUtils.random(UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_UM_CRASH_NATIVE_SAMPLING_RATE, 100));
                enableUMNativeLog = zRandom2;
                if (!zRandom2) {
                    enableUCNativeLog = UMCrashUtils.random(UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CRASH_NATIVE_SAMPLING_RATE, 100));
                }
                enableNativeLog = enableUMNativeLog || enableUCNativeLog;
            } else {
                enableUMNativeLog = false;
                enableUCNativeLog = false;
            }
            if (enableANRLog) {
                boolean zRandom3 = UMCrashUtils.random(UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_UM_CRASH_ANR_SAMPLING_RATE, 100));
                enableUMANRLog = zRandom3;
                if (!zRandom3) {
                    enableUCANRLog = UMCrashUtils.random(UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CRASH_ANR_SAMPLING_RATE, 100));
                }
                enableANRLog = enableUMANRLog || enableUCANRLog;
            } else {
                enableUMANRLog = false;
                enableUCANRLog = false;
            }
            boolean zRandom4 = UMCrashUtils.random(UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_UM_CRASH_USER_SAMPLING_RATE, 100));
            enableUMUserLog = zRandom4;
            if (!zRandom4) {
                enableUCUserLog = UMCrashUtils.random(UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CRASH_USER_SAMPLING_RATE, 100));
            }
            isOpenUserCrash = enableUMUserLog || enableUCUserLog;
            enableUMAnrTrace = UMCrashUtils.random(UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_UM_CRASH_ANR_TRACE_STATE, 100));
            if (UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CRASH_USER_UPLOAD_TYPE, -1) == 0) {
                isUploadNowUserCrash = true;
            } else {
                isUploadNowUserCrash = false;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void isBuildId(boolean z11) {
        isBuildId = z11;
    }

    public static void reRegisterAnrHandler() {
        if (enableUMANRLog) {
            UCrash.reRegisterAnrHandler();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveActivityState(String str, String str2) {
        try {
            ArrayList<String> arrayList = mArrayList;
            if (arrayList != null) {
                if (arrayList.size() >= 20) {
                    mArrayList.remove(0);
                }
                mArrayList.add(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + System.currentTimeMillis() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveLocalCrashSampling(Context context, Map<String, Object> map) {
        if (context == null || map == null) {
            return;
        }
        Object obj = map.get(UMCrashContent.APM_UM_CRASH_JAVA_SAMPLING_RATE);
        if (obj != null) {
            if (isDebug) {
                Log.i("efs.config", "callback umCrashJavaSampling is " + obj);
            }
            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_UM_CRASH_JAVA_SAMPLING_RATE, obj);
        }
        Object obj2 = map.get(UMCrashContent.APM_UM_CRASH_NATIVE_SAMPLING_RATE);
        if (obj2 != null) {
            if (isDebug) {
                Log.i("efs.config", "callback umCrashNativeSampling is " + obj2);
            }
            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_UM_CRASH_NATIVE_SAMPLING_RATE, obj2);
        }
        Object obj3 = map.get(UMCrashContent.APM_UM_CRASH_ANR_SAMPLING_RATE);
        if (obj3 != null) {
            if (isDebug) {
                Log.i("efs.config", "callback umCrashANRSampling is " + obj3);
            }
            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_UM_CRASH_ANR_SAMPLING_RATE, obj3);
        }
        Object obj4 = map.get(UMCrashContent.APM_UM_CRASH_USER_SAMPLING_RATE);
        if (obj4 != null) {
            if (isDebug) {
                Log.i("efs.config", "callback umCrashUserSampling is " + obj4);
            }
            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_UM_CRASH_USER_SAMPLING_RATE, obj4);
        }
        Object obj5 = map.get(UMCrashContent.APM_UM_CRASH_ANR_TRACE_STATE);
        if (obj5 != null) {
            if (isDebug) {
                Log.i("efs.config", "callback umCrashANRTraceSampling is " + obj5);
            }
            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_UM_CRASH_ANR_TRACE_STATE, obj5);
        }
        Object obj6 = map.get(UMCrashContent.APM_CRASH_JAVA_SAMPLING_RATE);
        if (obj6 != null) {
            if (isDebug) {
                Log.i("efs.config", "callback ucCrashJavaSampling is " + obj6);
            }
            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CRASH_JAVA_SAMPLING_RATE, obj6);
        }
        Object obj7 = map.get(UMCrashContent.APM_CRASH_NATIVE_SAMPLING_RATE);
        if (obj7 != null) {
            if (isDebug) {
                Log.i("efs.config", "callback ucCrashNativeSampling is " + obj7);
            }
            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CRASH_NATIVE_SAMPLING_RATE, obj7);
        }
        Object obj8 = map.get(UMCrashContent.APM_CRASH_ANR_SAMPLING_RATE);
        if (obj8 != null) {
            if (isDebug) {
                Log.i("efs.config", "callback ucCrashANRSampling is " + obj8);
            }
            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CRASH_ANR_SAMPLING_RATE, obj8);
        }
        Object obj9 = map.get(UMCrashContent.APM_CRASH_USER_SAMPLING_RATE);
        if (obj9 != null) {
            if (isDebug) {
                Log.i("efs.config", "callback ucCrashUserSampling is " + obj9);
            }
            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CRASH_USER_SAMPLING_RATE, obj9);
        }
    }

    public static void setDebug(boolean z11) {
        isDebug = z11;
        LaunchManager.isDebug = z11;
        H5Manager.isDebug = z11;
        PageManger.isDebug = z11;
        PowerManager.isDebug = z11;
        ULogManager.isDebug = z11;
        MemLeakManager.isDebug = z11;
    }

    public static void setPaTimeoutTime(long j11) {
        paTimeoutTime = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateLocalCrashConfig(Context context, Map<String, Object> map) {
        if (context == null || map == null) {
            return;
        }
        Bundle bundle = new Bundle();
        Object obj = map.get(UMCrashContent.APM_CRASH_USER_MAX_COUNT);
        if (obj != null) {
            if (isDebug) {
                Log.i("efs.config", "callback crashMaxUserCount is " + obj.toString());
            }
            bundle.putInt("mMaxCustomLogCountPerTypePerDay", Integer.valueOf(obj.toString()).intValue());
            bundle.putInt("mMaxUploadCustomLogCountPerDay", Integer.valueOf(obj.toString()).intValue());
            UCrash.updateCustomLogLimit(Integer.valueOf(obj.toString()).intValue(), Integer.valueOf(obj.toString()).intValue());
        }
        CrashApi.getInstance().updateCustomInfo(bundle);
    }

    private static void useIntlServices(boolean z11) {
        isIntl = z11;
        if (isDebug) {
            Log.i(TAG, "useIntlServices is " + isIntl);
        }
    }

    public static void addCustomInfo(String str, String str2) {
        UAPMCustomInfo.addCustomInfo(str, str2);
    }

    @Deprecated
    public static void enableMemoryMonitor(boolean z11) {
        UMMemoryMonitor.get().setEnable(z11);
    }

    public static void generateCustomLog(Throwable th2, String str, String str2, boolean z11, boolean z12) {
        UAPMCustomException.generateCustomLog(enableUMUserLog, enableUCUserLog, isUploadNowUserCrash, th2, str, str2, z11, z12);
    }

    private static void initReporter(final Context context, String str, String str2) {
        HashMap map = new HashMap(1);
        map.put(KEY_HEADER_UMID, UMCrashUtils.getUMID(context));
        map.put(KEY_HEADER_CHANNEL, str2);
        map.put(KEY_HEADER_CARRIER, UMCrashUtils.getNetworkOperatorName(context));
        map.put(KEY_HEADER_OS, "android");
        map.put(KEY_HEADER_CRASH_VERSION, crashSdkVersion);
        try {
            String[] activeUser = UMCrashUtils.getActiveUser(context);
            if (activeUser != null && activeUser.length == 2) {
                map.put(KEY_HEADER_PUID, activeUser[1]);
                map.put(KEY_HEADER_PROVIDER, activeUser[0]);
            }
        } catch (Throwable unused) {
            map.put(KEY_HEADER_PUID, "");
            map.put(KEY_HEADER_PROVIDER, "");
        }
        if (!TextUtils.isEmpty(userBver)) {
            map.put(KEY_HEADER_BVER, userBver);
        }
        if (!TextUtils.isEmpty(userBsver)) {
            map.put(KEY_HEADER_BSVER, userBsver);
        }
        if (!TextUtils.isEmpty(userBesrial)) {
            map.put(KEY_HEADER_BESRIAL, userBesrial);
        }
        try {
            if (UMCrashUtils.isHarmony(context)) {
                map.put("others_OS", "harmony");
            } else {
                map.put("others_OS", "Android");
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        EfsReporter efsReporterBuild = new EfsReporter.Builder(context.getApplicationContext(), str, KEY_APM_DEFAULT_SECRET).debug(isDebug).enablePaBackup(sIsEnableLogBackup).efsDirRootName(KEY_APM_ROOT_NAME).printLogDetail(isDebug).intl(isIntl).enableWaStat(false).logUid(ULogManager.getUserID()).logDid(ULogManager.getDeviceID()).setOpenCodeLog(isCodeLog).build();
        sReporter = efsReporterBuild;
        efsReporterBuild.addPublicParams(map);
        try {
            if (isCodeLog) {
                sReporter.setFileFilterCodeLog(new UploadFileFilterCodeLog());
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        try {
            sReporter.getAllSdkConfig(new String[]{UMCrashContent.APM_STATE_CODE_LOG, UMCrashContent.APM_STATE_HIT_WL, UMCrashContent.APM_STATE_MEMLEAK, UMCrashContent.APM_STATE_FLUTTER, UMCrashContent.APM_STATE_POWER, UMCrashContent.APM_STATE_PAGE, UMCrashContent.APM_STATE_NET, UMCrashContent.APM_STATE_NATIVE_H5, UMCrashContent.APM_CRASH_JAVA_SAMPLING_RATE, UMCrashContent.APM_CRASH_NATIVE_SAMPLING_RATE, UMCrashContent.APM_CRASH_ANR_SAMPLING_RATE, UMCrashContent.APM_CRASH_USER_SAMPLING_RATE, UMCrashContent.APM_CRASH_USER_MAX_COUNT, UMCrashContent.APM_CRASH_USER_UPLOAD_TYPE, UMCrashContent.APM_CALLBACK_LIMIT, UMCrashContent.APM_UM_CRASH_JAVA_SAMPLING_RATE, UMCrashContent.APM_UM_CRASH_NATIVE_SAMPLING_RATE, UMCrashContent.APM_UM_CRASH_ANR_SAMPLING_RATE, UMCrashContent.APM_UM_CRASH_USER_SAMPLING_RATE, UMCrashContent.APM_UM_CRASH_ANR_TRACE_STATE}, new IConfigCallback() { // from class: com.umeng.umcrash.UMCrash.6
                @Override // com.efs.sdk.base.observer.IConfigCallback
                public void onChange(Map<String, Object> map2) {
                    try {
                        Object obj = map2.get(UMCrashContent.APM_STATE_NET);
                        if (obj != null) {
                            if (UMCrash.isDebug) {
                                Log.i("efs.config", "callback netRate is " + obj.toString());
                            }
                            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NET, obj);
                        }
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                    try {
                        Object obj2 = map2.get(UMCrashContent.APM_STATE_NATIVE_H5);
                        if (obj2 != null) {
                            if (UMCrash.isDebug) {
                                Log.i("efs.config", "callback nativeH5Rate is " + obj2.toString());
                            }
                            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NATIVE_H5, obj2);
                        }
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                    try {
                        UMCrash.saveLocalCrashSampling(context, map2);
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                    try {
                        UMCrash.updateLocalCrashConfig(context, map2);
                    } catch (Throwable th7) {
                        th7.printStackTrace();
                    }
                    try {
                        Object obj3 = map2.get(UMCrashContent.APM_CRASH_USER_UPLOAD_TYPE);
                        if (obj3 != null) {
                            if (UMCrash.isDebug) {
                                Log.i("efs.config", "callback uploadType is " + obj3.toString());
                            }
                            if (Integer.valueOf(obj3.toString()).intValue() == 0) {
                                boolean unused2 = UMCrash.isUploadNowUserCrash = true;
                            } else {
                                boolean unused3 = UMCrash.isUploadNowUserCrash = false;
                            }
                            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CRASH_USER_UPLOAD_TYPE, obj3);
                        }
                    } catch (Throwable th8) {
                        th8.printStackTrace();
                    }
                    try {
                        Object obj4 = map2.get(UMCrashContent.APM_STATE_PAGE);
                        if (obj4 != null) {
                            if (UMCrash.isDebug) {
                                Log.i("efs.config", "callback pageRate is " + obj4.toString());
                            }
                            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_PAGE, obj4);
                        }
                    } catch (Throwable th9) {
                        th9.printStackTrace();
                    }
                    try {
                        Object obj5 = map2.get(UMCrashContent.APM_STATE_CODE_LOG);
                        if (obj5 != null) {
                            if (UMCrash.isDebug) {
                                Log.i("efs.config", "callback codeLogRate is " + obj5.toString());
                            }
                            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_CODE_LOG, obj5);
                        }
                    } catch (Throwable th10) {
                        th10.printStackTrace();
                    }
                    try {
                        Object obj6 = map2.get(UMCrashContent.APM_STATE_POWER);
                        if (obj6 != null) {
                            if (UMCrash.isDebug) {
                                Log.i("efs.config", "callback powerRate is " + obj6);
                            }
                            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_POWER, obj6);
                        }
                    } catch (Throwable th11) {
                        th11.printStackTrace();
                    }
                    try {
                        Object obj7 = map2.get(UMCrashContent.APM_STATE_HIT_WL);
                        if (obj7 != null) {
                            if (UMCrash.isDebug) {
                                Log.i("efs.config", "callback hitwl is " + obj7);
                            }
                            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_HIT_WL, obj7);
                        }
                    } catch (Throwable th12) {
                        th12.printStackTrace();
                    }
                    try {
                        Object obj8 = map2.get(UMCrashContent.APM_STATE_FLUTTER);
                        if (obj8 != null) {
                            if (UMCrash.isDebug) {
                                Log.i("efs.config", "callback flutterRate is " + obj8);
                            }
                            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_FLUTTER, obj8);
                        }
                    } catch (Throwable th13) {
                        th13.printStackTrace();
                    }
                    try {
                        Object obj9 = map2.get(UMCrashContent.APM_STATE_MEMLEAK);
                        if (obj9 != null) {
                            if (UMCrash.isDebug) {
                                Log.i("efs.config", "callback memLeakRate is " + obj9);
                            }
                            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_MEMLEAK, obj9);
                        }
                    } catch (Throwable th14) {
                        th14.printStackTrace();
                    }
                    try {
                        Object obj10 = map2.get(UMCrashContent.APM_CALLBACK_LIMIT);
                        if (obj10 != null) {
                            if (UMCrash.isDebug) {
                                Log.i("efs.config", "callback callbackLimit is " + obj10);
                            }
                            UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_CALLBACK_LIMIT, obj10);
                        }
                    } catch (Throwable th15) {
                        th15.printStackTrace();
                    }
                }
            });
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
    }

    private static void registerInfoCallback(CrashApi crashApi) {
        crashApi.registerInfoCallback(KEY_CALLBACK_USER_STRING_JAVA, 16);
        crashApi.registerInfoCallback(KEY_CALLBACK_USER_STRING_NATIVE, 1);
        crashApi.registerInfoCallback(KEY_CALLBACK_USER_STRING_ANR, 1048576);
        crashApi.registerInfoCallback(KEY_CALLBACK_USER_STRING_CUSTOM_LOG, 256);
        crashApi.registerInfoCallback(KEY_CALLBACK_UM_INFOS, 1048593);
        crashApi.registerInfoCallback(KEY_CALLBACK_UMID, 1048593);
    }

    public static void registerPerfCallback(IUMPerfCallback iUMPerfCallback) {
        EfsReporter.registerPerfCallback(iUMPerfCallback);
    }

    public static void setAppVersion(String str, String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (str.trim().getBytes().length > 128) {
                    str = UMCrashUtils.splitByByte(str, 128);
                }
                userBver = str;
            } else if (isDebug) {
                Log.e(TAG, "version is null or empty !");
            }
            if (!TextUtils.isEmpty(str2)) {
                if (str2.trim().getBytes().length > 128) {
                    str2 = UMCrashUtils.splitByByte(str2, 128);
                }
                userBsver = str2;
            } else if (isDebug) {
                Log.e(TAG, "sub version is null or empty !");
            }
            if (!TextUtils.isEmpty(str3)) {
                if (str3.trim().getBytes().length > 128) {
                    str3 = UMCrashUtils.splitByByte(str3, 128);
                }
                userBesrial = str3;
            } else if (isDebug) {
                Log.e(TAG, "build id is null or empty !");
            }
            CrashApi crashApi = CrashApi.getInstance();
            if (crashApi != null) {
                if (!TextUtils.isEmpty(userBver)) {
                    crashApi.addHeaderInfo(KEY_HEADER_BVER, userBver);
                    UCrash.addHeader(KEY_HEADER_BVER, userBver);
                }
                if (!TextUtils.isEmpty(userBsver)) {
                    crashApi.addHeaderInfo(KEY_HEADER_BSVER, userBsver);
                    UCrash.addHeader(KEY_HEADER_BSVER, userBsver);
                }
                if (!TextUtils.isEmpty(userBesrial)) {
                    crashApi.addHeaderInfo(KEY_HEADER_BESRIAL, userBesrial);
                    UCrash.addHeader(KEY_HEADER_BESRIAL, userBesrial);
                }
            } else if (isDebug) {
                Log.e(TAG, "set app version. crashApi is null");
            }
            HashMap map = new HashMap(1);
            if (!TextUtils.isEmpty(userBver)) {
                map.put(KEY_HEADER_BVER, userBver);
            }
            if (!TextUtils.isEmpty(userBsver)) {
                map.put(KEY_HEADER_BSVER, userBsver);
            }
            if (!TextUtils.isEmpty(userBesrial)) {
                map.put(KEY_HEADER_BESRIAL, userBesrial);
            }
            EfsReporter efsReporter = sReporter;
            if (efsReporter != null) {
                efsReporter.addPublicParams(map);
            } else if (isDebug) {
                Log.e(TAG, "set app version.  sReporter is null");
            }
            if (!TextUtils.isEmpty(userBver)) {
                UMCrashUtils.setCommonTag(KEY_HEADER_BVER, userBver);
            }
            if (!TextUtils.isEmpty(userBsver)) {
                UMCrashUtils.setCommonTag(KEY_HEADER_BSVER, userBsver);
            }
            if (!TextUtils.isEmpty(userBesrial)) {
                UMCrashUtils.setCommonTag(KEY_HEADER_BESRIAL, userBesrial);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void setLogCollectSaveSize(long j11) {
        ULogManager.setsLogMaxCache(j11);
    }

    private static void updateLocalCrashSampling(Object obj, Object obj2, Object obj3, Object obj4) {
        CrashApi crashApi = CrashApi.getInstance();
        if (crashApi != null) {
            if (obj != null && UMCrashUtils.random(Integer.valueOf(obj.toString()).intValue())) {
                crashApi.disableLog(16);
            }
            if (obj2 != null && UMCrashUtils.random(Integer.valueOf(obj2.toString()).intValue())) {
                crashApi.disableLog(1);
            }
            if (obj3 != null && UMCrashUtils.random(Integer.valueOf(obj3.toString()).intValue())) {
                crashApi.disableLog(1048576);
            }
            if (obj4 != null && UMCrashUtils.random(Integer.valueOf(obj4.toString()).intValue())) {
                isOpenUserCrash = false;
            }
        }
    }

    public static void generateCustomLog(String str, String str2) {
        generateCustomLog(str, str2, false, false);
    }

    public static void generateCustomLog(String str, String str2, boolean z11, boolean z12) {
        generateCustomLog(str, str2, (String) null, z11, z12);
    }

    public static void generateCustomLog(String str, String str2, String str3, boolean z11, boolean z12) {
        UAPMCustomException.generateCustomLog(enableUMUserLog, enableUCUserLog, isUploadNowUserCrash, str, str2, str3, z11, z12);
    }

    public static void registerUMCrashCallback(IUMCrashCallbackWithType iUMCrashCallbackWithType) {
        if (iUMCrashCallbackWithType != null) {
            mUMCrashCallbackWithType = iUMCrashCallbackWithType;
        } else {
            Log.e(TAG, "callback error.");
        }
    }
}
