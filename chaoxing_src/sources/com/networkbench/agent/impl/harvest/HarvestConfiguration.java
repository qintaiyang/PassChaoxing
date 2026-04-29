package com.networkbench.agent.impl.harvest;

import android.text.TextUtils;
import com.chaoxing.mobile.resource.p246ui.SystemAppActivity;
import com.heytap.mcssdk.constant.C27108b;
import com.networkbench.agent.impl.data.C29289j;
import com.networkbench.agent.impl.data.p394c.C29269a;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.plugin.p418c.C29574b;
import com.networkbench.agent.impl.session.screen.NBSSessionConfig;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.agent.impl.util.C29696g;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.agent.impl.webview.JsPageUtil;
import com.taobao.accs.common.Constants;
import com.umeng.ccg.C30869a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p774n2.C37850f;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HarvestConfiguration {
    public static final int ANR_ACTIONS_MAX_COUNT = 20;
    public static final int ANR_THRESHOLD = 5000;
    private static final String FILTER_TYPE_TAG = "*";
    public static final int SLOW_START_THRESHOLD = 3000;
    public static final long SLOW_USER_ACTION_THRESHOLD = 3000;
    public static final int S_DOM_THR = 2100;
    public static final int S_FIRSTPAINT_THR = 1400;
    public static final int S_FIRSTSCREEN_THR = 2800;
    public static final int S_PAGE_THR = 7000;
    private static String TAG = "NBSAgent.HarvestConfiguration";
    private static HarvestConfiguration defaultHarvestConfiguration;
    private int actionAge;
    private int actionFailureThreshold;
    private int actions;
    private String apmsIssue;
    private String batteryConfig;
    private int betaonFlag;
    private String brsAgent;
    private String cdnHeaderName;
    private int crashTrails;
    private String deviceId;
    private boolean dnsconn;
    private boolean enableBrsAgent;
    private boolean enableErrTrace;
    private int enabled;
    private int errRspSize;
    private int errs;
    private int feature;
    private long hotStartThreshold;
    private ArrayList<C29289j.a> ignoreErrRules;
    private String ignoredErrorRulesToSting;
    private int intervalOnIdle;
    private C29574b logTrackConfig;
    private NBSSessionConfig nbsSessionConfig;
    private boolean pluginSwitch;
    private int slowDomThreshold;
    private int slowFirstPaintThreshold;
    private int slowFirstScreenThreshold;
    private int slowInteractionThreshold;
    private int slowPageDurationThreshold;
    private int slowPageLoadThreshold;
    private int slowPageThreshold;
    private long slowStartThreshold;
    private long slowUserActionThreshold;
    private int stackDepth;
    private int stackInterval;
    private String token;
    private String tyId;
    private int uiPages;
    private int uiTraceRetries;
    private int uiTraceSize;
    private float uiTraceThreshold;
    private int uiTraces;
    private int urlFilterMode;
    private ArrayList<C29289j.b> urlRules;
    private String urlRulesToString;
    private String whiteList;
    private static InterfaceC29242e log = C29243f.m117462a();

    /* renamed from: a */
    static List<String> f111056a = new ArrayList();
    public static int HOT_START_THRESHOLD = 180;
    private long interval = 60;
    private boolean enableNdk = true;
    private long httpBodyMaxSize = 10;
    private int anrThreshold = 5000;
    private int anrAction = 20;
    private ConcurrentHashMap<UrlFilter, C29289j.c> urlParamArray = new ConcurrentHashMap<>();
    private ConcurrentHashMap<UrlFilter, C29289j.c> urlParamBlackArray = new ConcurrentHashMap<>();
    private boolean controllerEnable = false;
    private float uiTraceMaxTime = 100000.0f;
    private int userActions = 10;
    private int tyPlatformValue = 0;
    private String tyIdNew = "";
    private int controllerInterval = 60;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum FILTERTYPE {
        NONE,
        FIRST_FILTER,
        MIDDLE_FILTER,
        LAST_FILTER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class UrlFilter {
        public FILTERTYPE filtertype;
        public String url;

        public UrlFilter() {
        }

        public boolean isAvalidUrl(String str) throws NullPointerException {
            if (this.filtertype == FILTERTYPE.FIRST_FILTER && str.endsWith(this.url)) {
                return true;
            }
            if (this.filtertype == FILTERTYPE.LAST_FILTER && str.startsWith(this.url)) {
                return true;
            }
            if (this.filtertype == FILTERTYPE.MIDDLE_FILTER && str.contains(this.url)) {
                return true;
            }
            return this.filtertype == FILTERTYPE.NONE && str.contains(this.url);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HarvestConfiguration harvestConfiguration = (HarvestConfiguration) obj;
        if (this.actionAge != harvestConfiguration.actionAge || this.actions != harvestConfiguration.actions || this.dnsconn != harvestConfiguration.dnsconn || this.enableErrTrace != harvestConfiguration.enableErrTrace || this.errRspSize != harvestConfiguration.errRspSize || this.errs != harvestConfiguration.errs) {
            return false;
        }
        ArrayList<C29289j.a> arrayList = this.ignoreErrRules;
        if (arrayList == null) {
            if (harvestConfiguration.ignoreErrRules != null) {
                return false;
            }
        } else if (!arrayList.equals(harvestConfiguration.ignoreErrRules)) {
            return false;
        }
        if (this.interval != harvestConfiguration.interval || this.intervalOnIdle != harvestConfiguration.intervalOnIdle || this.stackDepth != harvestConfiguration.stackDepth || this.uiTraceRetries != harvestConfiguration.uiTraceRetries || this.uiTraceSize != harvestConfiguration.uiTraceSize || Float.floatToIntBits(this.uiTraceThreshold) != Float.floatToIntBits(harvestConfiguration.uiTraceThreshold) || this.uiTraces != harvestConfiguration.uiTraces || this.urlFilterMode != harvestConfiguration.urlFilterMode || this.controllerInterval != harvestConfiguration.controllerInterval) {
            return false;
        }
        ArrayList<C29289j.b> arrayList2 = this.urlRules;
        if (arrayList2 == null) {
            if (harvestConfiguration.urlRules != null) {
                return false;
            }
        } else if (!arrayList2.equals(harvestConfiguration.urlRules)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0419 A[Catch: all -> 0x044f, TRY_LEAVE, TryCatch #31 {all -> 0x044f, blocks: (B:96:0x0406, B:98:0x040c, B:101:0x0413, B:103:0x0419), top: B:315:0x0406 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x046b A[Catch: all -> 0x04a9, TryCatch #3 {all -> 0x04a9, blocks: (B:115:0x0465, B:117:0x046b, B:120:0x0472, B:122:0x0478), top: B:260:0x0465 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0478 A[Catch: all -> 0x04a9, TRY_LEAVE, TryCatch #3 {all -> 0x04a9, blocks: (B:115:0x0465, B:117:0x046b, B:120:0x0472, B:122:0x0478), top: B:260:0x0465 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04b1 A[Catch: all -> 0x04be, TryCatch #16 {all -> 0x04be, blocks: (B:126:0x04ab, B:128:0x04b1, B:130:0x04b7), top: B:285:0x04ab }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04c6 A[Catch: all -> 0x04ce, TRY_LEAVE, TryCatch #30 {all -> 0x04ce, blocks: (B:132:0x04c0, B:134:0x04c6), top: B:313:0x04c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04f5 A[Catch: all -> 0x04ff, TryCatch #17 {all -> 0x04ff, blocks: (B:140:0x04ef, B:142:0x04f5, B:146:0x0501, B:148:0x0507, B:149:0x050e, B:151:0x0516, B:152:0x051d, B:154:0x0525), top: B:287:0x04ef }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0507 A[Catch: all -> 0x04ff, TryCatch #17 {all -> 0x04ff, blocks: (B:140:0x04ef, B:142:0x04f5, B:146:0x0501, B:148:0x0507, B:149:0x050e, B:151:0x0516, B:152:0x051d, B:154:0x0525), top: B:287:0x04ef }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0516 A[Catch: all -> 0x04ff, TryCatch #17 {all -> 0x04ff, blocks: (B:140:0x04ef, B:142:0x04f5, B:146:0x0501, B:148:0x0507, B:149:0x050e, B:151:0x0516, B:152:0x051d, B:154:0x0525), top: B:287:0x04ef }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0525 A[Catch: all -> 0x04ff, TRY_LEAVE, TryCatch #17 {all -> 0x04ff, blocks: (B:140:0x04ef, B:142:0x04f5, B:146:0x0501, B:148:0x0507, B:149:0x050e, B:151:0x0516, B:152:0x051d, B:154:0x0525), top: B:287:0x04ef }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0576 A[Catch: all -> 0x058b, TryCatch #25 {all -> 0x058b, blocks: (B:161:0x0570, B:163:0x0576, B:165:0x0580, B:167:0x0586, B:170:0x058d, B:172:0x059a, B:173:0x059e), top: B:278:0x0570, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x059e A[Catch: all -> 0x058b, TRY_LEAVE, TryCatch #25 {all -> 0x058b, blocks: (B:161:0x0570, B:163:0x0576, B:165:0x0580, B:167:0x0586, B:170:0x058d, B:172:0x059a, B:173:0x059e), top: B:278:0x0570, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05c3 A[Catch: all -> 0x05cb, TRY_LEAVE, TryCatch #24 {all -> 0x05cb, blocks: (B:177:0x05bd, B:179:0x05c3), top: B:301:0x05bd, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05f0 A[Catch: all -> 0x061d, TRY_LEAVE, TryCatch #37 {all -> 0x061d, blocks: (B:186:0x05ea, B:188:0x05f0), top: B:327:0x05ea, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0642 A[Catch: all -> 0x0684, TRY_LEAVE, TryCatch #18 {all -> 0x0684, blocks: (B:195:0x063c, B:197:0x0642), top: B:289:0x063c, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06b1 A[Catch: all -> 0x06bc, TryCatch #14 {all -> 0x06bc, blocks: (B:203:0x06ab, B:205:0x06b1, B:208:0x06b9), top: B:281:0x06ab, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06e4 A[Catch: all -> 0x06ef, TRY_LEAVE, TryCatch #5 {all -> 0x06ef, blocks: (B:216:0x06de, B:218:0x06e4), top: B:264:0x06de, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0720 A[Catch: all -> 0x0725, TRY_LEAVE, TryCatch #0 {all -> 0x0725, blocks: (B:222:0x0709, B:226:0x0720), top: B:254:0x0709, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0735 A[Catch: all -> 0x075c, TRY_LEAVE, TryCatch #36 {all -> 0x075c, blocks: (B:231:0x072f, B:233:0x0735), top: B:325:0x072f, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x024f A[Catch: all -> 0x0270, TryCatch #6 {all -> 0x0270, blocks: (B:42:0x0249, B:44:0x024f, B:47:0x0272, B:49:0x0278), top: B:266:0x0249 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0278 A[Catch: all -> 0x0270, TRY_LEAVE, TryCatch #6 {all -> 0x0270, blocks: (B:42:0x0249, B:44:0x024f, B:47:0x0272, B:49:0x0278), top: B:266:0x0249 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03f8 A[Catch: all -> 0x0406, TryCatch #19 {all -> 0x0406, blocks: (B:92:0x03e8, B:94:0x03f8, B:95:0x0403), top: B:291:0x03e8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HarvestConfiguration parseHarvestConfigFromResult(JSONObject jSONObject) throws Exception {
        String str;
        char c11;
        String str2;
        long jOptLong;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        int i11;
        JSONArray jSONArray3;
        int i12;
        String string;
        int i13;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(C30869a.f118761l);
        log.mo117454a("cfgObj:" + jSONObject2.toString());
        try {
            String string2 = jSONObject.getString("did");
            if (!TextUtils.isEmpty(string2)) {
                setTingyunId(string2);
            }
            try {
                setToken(jSONObject.getString("token"));
            } catch (Throwable unused) {
            }
            try {
                setEnabled(jSONObject.getInt("enabled"));
            } catch (Throwable unused2) {
            }
            try {
                InterfaceC29242e interfaceC29242e = log;
                StringBuilder sb2 = new StringBuilder();
                str = "urlParamsBlacklist";
                try {
                    sb2.append("parseHarvestConfigFromResult   isEncrypt : ");
                    sb2.append(C29705p.m119822v().f112239C);
                    interfaceC29242e.mo117454a(sb2.toString());
                    String string3 = jSONObject.getString("tySecretKey");
                    C29705p.m119822v().m119919e(string3);
                    if (C29705p.m119822v().f112239C) {
                        C29705p.m119822v().m119856a(new C29696g(string3));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C29705p.m119822v().m119919e("");
                        log.mo117455a("tySecretKey  has an error : ", th);
                        log.mo117454a("did:" + string2 + ", token:" + this.token + ", enabled:" + this.enabled + "");
                    } catch (Throwable unused3) {
                    }
                    i13 = jSONObject2.getInt("interval");
                    if (i13 <= 0) {
                    }
                    setInterval(i13);
                    setIntervalOnIdle(jSONObject2.getInt("intervalOnIdle"));
                    setActions(jSONObject2.getInt("actions"));
                    setActionAge(jSONObject2.getInt("actionAge"));
                    setEnableErrTrace(jSONObject2.getBoolean("enableErrTrace"));
                    setErrs(jSONObject2.getInt("errs"));
                    setErrRspSize(jSONObject2.getInt("errRspSize"));
                    setStackDepth(jSONObject2.getInt("stackDepth"));
                    setAnrAction(jSONObject2.getInt("anrActions"));
                    setUiTraces(jSONObject2.getInt("uiTraces"));
                    setUiTraceSize(jSONObject2.getInt("uiTraceSize"));
                    setUiTraceRetries(jSONObject2.getInt("uiTraceRetries"));
                    setUiTraceThreshold(jSONObject2.getInt("uiTraceThreshold"));
                    setAnrThreshold(jSONObject2.optInt(ConfigurationName.anrThresholdName, 5001));
                    setSlowPageThreshold(jSONObject2.getInt("slowPageThreshold"));
                    setSlowFirstPaintThreshold(jSONObject2.getInt("slowFirstPaintThreshold"));
                    setSlowFirstScreenThreshold(jSONObject2.getInt("slowFirstScreenThreshold"));
                    setSlowDomThreshold(jSONObject2.getInt("slowDomThreshold"));
                    setHotStartThreshold(jSONObject2.getInt("hotStartThreshold"));
                    setSlowStartThreshold(jSONObject2.getInt("slowStartThreshold"));
                    if (isNull_Or_Exist(jSONObject2, "slowUserActionThreshold")) {
                    }
                    if (isNull_Or_Exist(jSONObject2, "userActions")) {
                    }
                    setCrashTrails(jSONObject2.getInt("crashTrails"));
                    setBetaonFlag(jSONObject2.getInt("betaOn"));
                    setFeature(jSONObject2.getInt(ConfigurationName.features));
                    setTyId(jSONObject.getString("tyId"));
                    string = jSONObject.getString("tyIdNew");
                    this.tyIdNew = string;
                    if (string.startsWith("{")) {
                        this.tyIdNew = "";
                    }
                    C29705p.m119822v().m119961p(this.tyIdNew);
                    this.tyPlatformValue = jSONObject.getInt("tyPlatform");
                    C29705p.m119822v().m119927g(this.tyPlatformValue);
                    setEnableBrsAgent(this.tyPlatformValue != 1);
                    C29705p.m119822v().m119951l(this.tyPlatformValue != 1);
                    int i14 = jSONObject2.getInt("slowInteractionThreshold");
                    setSlowInteractionThreshold(i14);
                    log.mo117454a("slowInteractionThreshold:" + i14);
                    f111056a = getCellInfoType(jSONObject2.getJSONArray("netCellInfo"));
                    setPluginSwitch(jSONObject2.optBoolean("enableExtension", false));
                    log.mo117454a("parseHarvestConfigFromResult  enableExtension:" + isPluginSwitch());
                    int i15 = jSONObject2.getInt("urlFilterMode");
                    this.urlFilterMode = i15;
                    setUrlFilterMode(i15);
                    setUrlRules(this.urlFilterMode != 0 ? jSONObject2.getJSONArray("urlRules").toString() : "");
                    if (jSONObject2.has("urlParams")) {
                        while (i12 < jSONArray3.length()) {
                        }
                    }
                    str2 = str;
                    if (jSONObject2.has(str2)) {
                        while (i11 < jSONArray2.length()) {
                        }
                    }
                    if (isNull_Or_Exist(jSONObject2, "ignoredErrRules")) {
                        setIgnoreErrRules(jSONArray.toString());
                    }
                    if (isNull_Or_Exist(jSONObject2, "cdnHeaderName")) {
                    }
                    if (isNull_Or_Exist(jSONObject2, "actionFailureThreshold")) {
                    }
                    if (isNull_Or_Exist(jSONObject2, "slowPageLoadThreshold")) {
                    }
                    if (isNull_Or_Exist(jSONObject2, "slowPageDurationThreshold")) {
                    }
                    if (isNull_Or_Exist(jSONObject2, "uiPages")) {
                    }
                    setControllerInterval(jSONObject.getJSONObject("ctl").getInt("interval"));
                    try {
                        if (isNull_Or_Exist(jSONObject2, "brsAgent")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, "enableNdk")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, "apms")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, "sessionConfig")) {
                        }
                        this.logTrackConfig.m118921a(jSONObject2.toString());
                        if (isNull_Or_Exist(jSONObject2, "stack_interval")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, ConfigurationName.BATTERYCONFIG)) {
                        }
                        jOptLong = jSONObject2.optLong("httpBodyMaxSize", 10L);
                        this.httpBodyMaxSize = jOptLong;
                        if (jOptLong < 0) {
                            this.httpBodyMaxSize = 10L;
                            if (isNull_Or_Exist(jSONObject2, "taskConfig")) {
                            }
                        }
                    } catch (Throwable th3) {
                        log.mo117454a("Error while unpacking JSON response during connect" + th3.getMessage());
                    }
                    return this;
                }
            } catch (Throwable th4) {
                th = th4;
                str = "urlParamsBlacklist";
            }
            log.mo117454a("did:" + string2 + ", token:" + this.token + ", enabled:" + this.enabled + "");
        } catch (Throwable unused4) {
            str = "urlParamsBlacklist";
        }
        try {
            i13 = jSONObject2.getInt("interval");
            if (i13 <= 0) {
                i13 = 60;
            }
            setInterval(i13);
            setIntervalOnIdle(jSONObject2.getInt("intervalOnIdle"));
            setActions(jSONObject2.getInt("actions"));
            setActionAge(jSONObject2.getInt("actionAge"));
            setEnableErrTrace(jSONObject2.getBoolean("enableErrTrace"));
            setErrs(jSONObject2.getInt("errs"));
            setErrRspSize(jSONObject2.getInt("errRspSize"));
            setStackDepth(jSONObject2.getInt("stackDepth"));
        } catch (Throwable unused5) {
        }
        try {
            setAnrAction(jSONObject2.getInt("anrActions"));
        } catch (Throwable unused6) {
        }
        try {
            setUiTraces(jSONObject2.getInt("uiTraces"));
            setUiTraceSize(jSONObject2.getInt("uiTraceSize"));
            setUiTraceRetries(jSONObject2.getInt("uiTraceRetries"));
            setUiTraceThreshold(jSONObject2.getInt("uiTraceThreshold"));
            setAnrThreshold(jSONObject2.optInt(ConfigurationName.anrThresholdName, 5001));
        } catch (Throwable unused7) {
            log.mo117460d("Error while unpacking UITrace JSON response during connect");
        }
        try {
            setSlowPageThreshold(jSONObject2.getInt("slowPageThreshold"));
            setSlowFirstPaintThreshold(jSONObject2.getInt("slowFirstPaintThreshold"));
            setSlowFirstScreenThreshold(jSONObject2.getInt("slowFirstScreenThreshold"));
            setSlowDomThreshold(jSONObject2.getInt("slowDomThreshold"));
        } catch (Throwable th5) {
            log.mo117461e("error parse webview param error" + th5.getMessage());
        }
        try {
            setHotStartThreshold(jSONObject2.getInt("hotStartThreshold"));
            setSlowStartThreshold(jSONObject2.getInt("slowStartThreshold"));
        } catch (Throwable th6) {
            log.mo117461e("error parse 2.2.7协议 param error" + th6.getMessage());
        }
        try {
            if (isNull_Or_Exist(jSONObject2, "slowUserActionThreshold")) {
                setSlowUserActionThreshold(jSONObject2.getLong("slowUserActionThreshold"));
                C29245h.m117483j("setSlowUserActionThreshold : " + getSlowUserActionThreshold());
            }
            if (isNull_Or_Exist(jSONObject2, "userActions")) {
                setUserActions(jSONObject2.getInt("userActions"));
                C29245h.m117483j("setUserActions : " + getUserActions());
            }
        } catch (Throwable th7) {
            log.mo117460d("Error while unpacking JSON response during connect" + th7.getMessage());
        }
        try {
            setCrashTrails(jSONObject2.getInt("crashTrails"));
        } catch (Throwable unused8) {
            log.mo117460d("Error while unpacking JSON response during connect");
        }
        try {
            setBetaonFlag(jSONObject2.getInt("betaOn"));
        } catch (Throwable unused9) {
        }
        try {
            setFeature(jSONObject2.getInt(ConfigurationName.features));
        } catch (Throwable unused10) {
        }
        try {
            setTyId(jSONObject.getString("tyId"));
        } catch (Throwable unused11) {
        }
        try {
            string = jSONObject.getString("tyIdNew");
            this.tyIdNew = string;
            if (string.startsWith("{") && this.tyIdNew.endsWith(C37850f.f139769d)) {
                this.tyIdNew = "";
            }
            C29705p.m119822v().m119961p(this.tyIdNew);
        } catch (Throwable th8) {
            log.mo117461e("tyIdNew error:" + th8.getMessage());
        }
        try {
            this.tyPlatformValue = jSONObject.getInt("tyPlatform");
            C29705p.m119822v().m119927g(this.tyPlatformValue);
            setEnableBrsAgent(this.tyPlatformValue != 1);
            C29705p.m119822v().m119951l(this.tyPlatformValue != 1);
        } catch (Throwable th9) {
            log.mo117461e("typlatform error:" + th9.getMessage());
        }
        try {
            int i142 = jSONObject2.getInt("slowInteractionThreshold");
            setSlowInteractionThreshold(i142);
            log.mo117454a("slowInteractionThreshold:" + i142);
        } catch (Throwable th10) {
            log.mo117455a("Error while unpacking JSON response during connect", th10);
        }
        try {
            f111056a = getCellInfoType(jSONObject2.getJSONArray("netCellInfo"));
        } catch (Throwable unused12) {
            log.mo117461e("error whie parse cellinfo config");
        }
        try {
            setPluginSwitch(jSONObject2.optBoolean("enableExtension", false));
            log.mo117454a("parseHarvestConfigFromResult  enableExtension:" + isPluginSwitch());
        } catch (Throwable th11) {
            log.mo117461e("error whie unpacking cellinfo config" + th11.getMessage());
        }
        try {
            int i152 = jSONObject2.getInt("urlFilterMode");
            this.urlFilterMode = i152;
            setUrlFilterMode(i152);
            setUrlRules(this.urlFilterMode != 0 ? jSONObject2.getJSONArray("urlRules").toString() : "");
        } catch (Throwable unused13) {
        }
        try {
            if (jSONObject2.has("urlParams") && (jSONArray3 = jSONObject2.getJSONArray("urlParams")) != null) {
                for (i12 = 0; i12 < jSONArray3.length(); i12++) {
                    JSONObject jSONObject3 = (JSONObject) jSONArray3.get(i12);
                    C29289j.c urlParamsItem = getUrlParamsItem(jSONObject3);
                    String string4 = jSONObject3.getString("url");
                    InterfaceC29242e interfaceC29242e2 = log;
                    StringBuilder sb3 = new StringBuilder();
                    c11 = 0;
                    try {
                        sb3.append("urlparam url:");
                        sb3.append(string4);
                        interfaceC29242e2.mo117454a(sb3.toString());
                        try {
                            this.urlParamArray.put(getUrlFilterKey(string4), urlParamsItem);
                        } catch (Throwable unused14) {
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        InterfaceC29242e interfaceC29242e3 = log;
                        Object[] objArr = new Object[1];
                        objArr[c11] = th;
                        interfaceC29242e3.mo117456a("Error while unpacking Json response during connect (urlParams)", objArr);
                        str2 = str;
                        if (jSONObject2.has(str2)) {
                        }
                        if (isNull_Or_Exist(jSONObject2, "ignoredErrRules")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, "cdnHeaderName")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, "actionFailureThreshold")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, "slowPageLoadThreshold")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, "slowPageDurationThreshold")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, "uiPages")) {
                        }
                        setControllerInterval(jSONObject.getJSONObject("ctl").getInt("interval"));
                        if (isNull_Or_Exist(jSONObject2, "brsAgent")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, "enableNdk")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, "apms")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, "sessionConfig")) {
                        }
                        this.logTrackConfig.m118921a(jSONObject2.toString());
                        if (isNull_Or_Exist(jSONObject2, "stack_interval")) {
                        }
                        if (isNull_Or_Exist(jSONObject2, ConfigurationName.BATTERYCONFIG)) {
                        }
                        jOptLong = jSONObject2.optLong("httpBodyMaxSize", 10L);
                        this.httpBodyMaxSize = jOptLong;
                        if (jOptLong < 0) {
                        }
                        return this;
                    }
                }
            }
        } catch (Throwable th13) {
            th = th13;
            c11 = 0;
        }
        str2 = str;
        try {
            if (jSONObject2.has(str2) && (jSONArray2 = jSONObject2.getJSONArray(str2)) != null) {
                for (i11 = 0; i11 < jSONArray2.length(); i11++) {
                    JSONObject jSONObject4 = (JSONObject) jSONArray2.get(i11);
                    C29289j.c urlParamsItem2 = getUrlParamsItem(jSONObject4);
                    String string5 = jSONObject4.getString("url");
                    log.mo117454a("urlparamBlack url:" + string5);
                    try {
                        this.urlParamBlackArray.put(getUrlFilterKey(string5), urlParamsItem2);
                    } catch (Throwable unused15) {
                    }
                }
            }
        } catch (Throwable unused16) {
        }
        try {
            if (isNull_Or_Exist(jSONObject2, "ignoredErrRules") && (jSONArray = jSONObject2.getJSONArray("ignoredErrRules")) != null) {
                setIgnoreErrRules(jSONArray.toString());
            }
        } catch (Throwable unused17) {
        }
        try {
            if (isNull_Or_Exist(jSONObject2, "cdnHeaderName")) {
                setCdnHeaderName(jSONObject2.getString("cdnHeaderName"));
            }
        } catch (Throwable th14) {
            log.mo117454a("Error while unpacking Json response during connect " + th14.getMessage());
        }
        try {
            if (isNull_Or_Exist(jSONObject2, "actionFailureThreshold")) {
                setActionFailureThreshold(jSONObject2.getInt("actionFailureThreshold"));
            }
            if (isNull_Or_Exist(jSONObject2, "slowPageLoadThreshold")) {
                setSlowPageLoadThreshold(jSONObject2.getInt("slowPageLoadThreshold"));
            }
            if (isNull_Or_Exist(jSONObject2, "slowPageDurationThreshold")) {
                setSlowPageDurationThreshold(jSONObject2.getInt("slowPageDurationThreshold"));
            }
            if (isNull_Or_Exist(jSONObject2, "uiPages")) {
                setUiPages(jSONObject2.getInt("uiPages"));
            }
        } catch (Throwable th15) {
            log.mo117454a("Error while unpacking JSON response during connect" + th15.getMessage());
        }
        try {
            setControllerInterval(jSONObject.getJSONObject("ctl").getInt("interval"));
        } catch (Throwable th16) {
            log.mo117454a("Error while unpacking JSON response during connect" + th16.getMessage());
        }
        try {
            if (isNull_Or_Exist(jSONObject2, "brsAgent")) {
                String string6 = jSONObject2.getString("brsAgent");
                if (string6.startsWith("{") && string6.endsWith(C37850f.f139769d)) {
                    setEnableBrsAgent(false);
                } else {
                    setBrsAgent(string6);
                    if (C29705p.m119822v().m119881af()) {
                        JsPageUtil.setJSAgentCon(string6);
                    }
                }
            } else {
                JsPageUtil.isppdate = true;
            }
        } catch (Throwable th17) {
            C29245h.m117489p(" cfgObj, \"brsAgent\"  has error " + th17.getMessage());
        }
        try {
            if (isNull_Or_Exist(jSONObject2, "enableNdk")) {
                setEnableNdk(jSONObject2.getBoolean("enableNdk"));
            }
        } catch (Throwable th18) {
            C29245h.m117489p(" cfgObj, \"enableNdk\"  has error " + th18.getMessage());
        }
        try {
            if (isNull_Or_Exist(jSONObject2, "apms")) {
                JSONArray jSONArray4 = jSONObject2.getJSONArray("apms");
                C29245h.m117489p("JSONArray apms : " + jSONArray4.toString());
                this.apmsIssue = jSONArray4.toString();
                C29705p.m119822v().m119903b(this.apmsIssue);
            }
        } catch (Throwable th19) {
            C29245h.m117489p(" cfgObj, \"apms\"  has error " + th19.getMessage());
        }
        try {
            if (isNull_Or_Exist(jSONObject2, "sessionConfig")) {
                JSONObject jSONObject5 = jSONObject2.getJSONObject("sessionConfig");
                log.mo117454a("parseHarvestConfigFromResult JSONArray sessionConfig : " + jSONObject5.toString());
                NBSSessionConfig nBSSessionConfig = new NBSSessionConfig(jSONObject5);
                log.mo117454a("NBSSessionConfig : " + nBSSessionConfig.toString());
                this.nbsSessionConfig = nBSSessionConfig;
            }
        } catch (Throwable th20) {
            log.mo117454a("Error while unpacking JSON sessionConfig " + th20.getMessage());
        }
        this.logTrackConfig.m118921a(jSONObject2.toString());
        try {
            if (isNull_Or_Exist(jSONObject2, "stack_interval")) {
                int i16 = jSONObject2.getInt("stack_interval");
                if (i16 < 0) {
                    i16 = 100;
                }
                this.stackInterval = i16;
            }
        } catch (Throwable th21) {
            this.stackInterval = -1;
            C29245h.m117489p(" cfgObj, \"stack_interval\"  has error " + th21.getMessage());
        }
        try {
            if (isNull_Or_Exist(jSONObject2, ConfigurationName.BATTERYCONFIG)) {
                this.batteryConfig = jSONObject2.getJSONObject(ConfigurationName.BATTERYCONFIG).toString();
            }
        } catch (Throwable th22) {
            C29245h.m117499z("batteryConfig has error " + th22.getMessage());
        }
        try {
            jOptLong = jSONObject2.optLong("httpBodyMaxSize", 10L);
            this.httpBodyMaxSize = jOptLong;
            if (jOptLong < 0 || jOptLong > 1024) {
                this.httpBodyMaxSize = 10L;
            }
        } catch (Throwable th23) {
            Logger.error(TAG, "get httpBodyMaxSize error", th23);
        }
        try {
            if (isNull_Or_Exist(jSONObject2, "taskConfig")) {
                JSONObject jSONObject6 = jSONObject2.getJSONObject("taskConfig");
                log.mo117454a("parseHarvestConfigFromResult JSONArray taskConfig : " + jSONObject6.toString());
                C29269a.m117711a().m117714a(jSONObject6);
            }
        } catch (Throwable th24) {
            log.mo117454a("Error while unpacking JSON taskConfig " + th24.getMessage());
        }
        return this;
    }

    public static List<String> getCellInfoConfig() {
        return f111056a;
    }

    private static List<String> getCellInfoType(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            try {
                arrayList.add(jSONArray.getString(i11));
            } catch (Throwable th2) {
                log.mo117460d("cellInfoJsonArray error :" + th2.getMessage());
                return arrayList;
            }
        }
        return arrayList;
    }

    public static HarvestConfiguration getDefaultHarvestConfiguration() {
        HarvestConfiguration harvestConfiguration = defaultHarvestConfiguration;
        if (harvestConfiguration != null) {
            return harvestConfiguration;
        }
        HarvestConfiguration harvestConfiguration2 = new HarvestConfiguration();
        defaultHarvestConfiguration = harvestConfiguration2;
        return harvestConfiguration2;
    }

    private C29289j.c getUrlParamsItem(JSONObject jSONObject) throws Exception {
        String[] strArrFilterStrParam;
        String[] strArrFilterStrParam2;
        String[] strArrFilterStrParam3;
        String[] strArrFilterStrParam4;
        String[] strArrFilterStrParam5;
        if (jSONObject == null) {
            return null;
        }
        C29289j.c cVar = new C29289j.c();
        if (jSONObject.has(C40592d.f148095f) && (strArrFilterStrParam5 = filterStrParam(jSONObject.getString(C40592d.f148095f))) != null) {
            cVar.f110620a = strArrFilterStrParam5;
        }
        if (jSONObject.has("post") && (strArrFilterStrParam4 = filterStrParam(jSONObject.getString("post"))) != null) {
            cVar.f110621b = strArrFilterStrParam4;
        }
        if (jSONObject.has("headers") && (strArrFilterStrParam3 = filterStrParam(jSONObject.getString("headers"))) != null) {
            cVar.f110622c = strArrFilterStrParam3;
        }
        if (jSONObject.has("resHeaders")) {
            String[] strArrFilterStrParam6 = filterStrParam(jSONObject.getString("resHeaders"));
            C29245h.m117489p("parseHarvestConfigFromResult  resHeaders: " + strArrFilterStrParam6);
            if (strArrFilterStrParam6 != null) {
                cVar.f110623d = strArrFilterStrParam6;
            }
        }
        if (jSONObject.has("reqBodys") && (strArrFilterStrParam2 = filterStrParam(jSONObject.getString("reqBodys"))) != null) {
            cVar.f110624e = strArrFilterStrParam2;
        }
        if (jSONObject.has("resBodys") && (strArrFilterStrParam = filterStrParam(jSONObject.getString("resBodys"))) != null) {
            cVar.f110625f = strArrFilterStrParam;
        }
        log.mo117454a("add param filer urlparam: " + cVar.toString());
        return cVar;
    }

    private void setTYIdNew(String str) {
        this.tyIdNew = str;
    }

    public int getActionAge() {
        return this.actionAge;
    }

    public int getActionFailureThreshold() {
        return this.actionFailureThreshold;
    }

    public int getActions() {
        return this.actions;
    }

    public int getAnrAction() {
        return this.anrAction;
    }

    public int getAnrThreshold() {
        return this.anrThreshold;
    }

    public String getApmsIssue() {
        return this.apmsIssue;
    }

    public String getBatteryConfig() {
        return this.batteryConfig;
    }

    public int getBetaonFlag() {
        return this.betaonFlag;
    }

    public String getBrsAgent() {
        return this.brsAgent;
    }

    public String getCdnHeaderName() {
        return this.cdnHeaderName;
    }

    public boolean getControllerEnable() {
        return this.controllerEnable;
    }

    public int getControllerInterval() {
        return this.controllerInterval;
    }

    public int getCrashTrails() {
        return this.crashTrails;
    }

    public int getEnabled() {
        return this.enabled;
    }

    public int getErrRspSize() {
        return this.errRspSize;
    }

    public int getErrs() {
        return this.errs;
    }

    public int getFeature() {
        return this.feature;
    }

    public long getHotStartThreshold() {
        return this.hotStartThreshold;
    }

    public long getHttpBodyMaxSize() {
        return this.httpBodyMaxSize;
    }

    public ArrayList<C29289j.a> getIgnoreErrRules() {
        return this.ignoreErrRules;
    }

    public String getIgnoredErrorRulestoString() {
        return this.ignoredErrorRulesToSting;
    }

    public long getInterval() {
        return this.interval;
    }

    public int getIntervalOnIdle() {
        return this.intervalOnIdle;
    }

    public C29574b getLogTrackConfig() {
        return this.logTrackConfig;
    }

    public NBSSessionConfig getNbsSessionConfig() {
        return this.nbsSessionConfig;
    }

    public int getSlowDomThreshold() {
        return this.slowDomThreshold;
    }

    public int getSlowFirstPaintThreshold() {
        return this.slowFirstPaintThreshold;
    }

    public int getSlowFirstScreenThreshold() {
        return this.slowFirstScreenThreshold;
    }

    public int getSlowPageDurationThreshold() {
        return this.slowPageDurationThreshold;
    }

    public int getSlowPageLoadThreshold() {
        return this.slowPageLoadThreshold;
    }

    public int getSlowPageThreshold() {
        return this.slowPageThreshold;
    }

    public long getSlowStartThreshold() {
        return this.slowStartThreshold;
    }

    public long getSlowUserActionThreshold() {
        return this.slowUserActionThreshold;
    }

    public int getStackDepth() {
        return this.stackDepth;
    }

    public int getStackInterval() {
        return this.stackInterval;
    }

    public String getTingyunId() {
        return this.deviceId;
    }

    public String getToken() {
        return this.token;
    }

    public String getTyId() {
        return this.tyId;
    }

    public String getTyIdNew() {
        return this.tyIdNew;
    }

    public int getTyPlatformValue() {
        return this.tyPlatformValue;
    }

    public int getUiPages() {
        return this.uiPages;
    }

    public double getUiTraceMaxTime() {
        return this.uiTraceMaxTime;
    }

    public int getUiTraceRetries() {
        return this.uiTraceRetries;
    }

    public int getUiTraceSize() {
        return this.uiTraceSize;
    }

    public float getUiTraceThreshold() {
        return this.uiTraceThreshold;
    }

    public int getUiTraces() {
        return this.uiTraces;
    }

    public UrlFilter getUrlFilterKey(String str) throws Exception {
        FILTERTYPE urlFilterType = getUrlFilterType(str, "*");
        UrlFilter urlFilter = new UrlFilter();
        urlFilter.filtertype = urlFilterType;
        if (urlFilterType == FILTERTYPE.FIRST_FILTER) {
            if (str.length() > 1) {
                urlFilter.url = str.substring(1, str.length()).trim();
            }
        } else if (urlFilterType == FILTERTYPE.LAST_FILTER) {
            if (str.length() > 1) {
                urlFilter.url = str.substring(0, str.length() - 1).trim();
            }
        } else if (urlFilterType == FILTERTYPE.MIDDLE_FILTER) {
            if (str.length() > 2) {
                urlFilter.url = str.substring(1, str.length() - 1).trim();
            }
        } else if (urlFilterType.ordinal() == FILTERTYPE.NONE.ordinal()) {
            urlFilter.url = str.trim();
        }
        if (TextUtils.isEmpty(urlFilter.url)) {
            return null;
        }
        return urlFilter;
    }

    public int getUrlFilterMode() {
        return this.urlFilterMode;
    }

    public FILTERTYPE getUrlFilterType(String str, String str2) throws NullPointerException {
        FILTERTYPE filtertype = FILTERTYPE.NONE;
        if (str.startsWith(str2)) {
            return str.endsWith(str2) ? FILTERTYPE.MIDDLE_FILTER : FILTERTYPE.FIRST_FILTER;
        }
        return str.endsWith(str2) ? FILTERTYPE.LAST_FILTER : filtertype;
    }

    public ConcurrentHashMap<UrlFilter, C29289j.c> getUrlParamArray() {
        return this.urlParamArray;
    }

    public ConcurrentHashMap<UrlFilter, C29289j.c> getUrlParamBlackArray() {
        return this.urlParamBlackArray;
    }

    public ArrayList<C29289j.b> getUrlRules() {
        return this.urlRules;
    }

    public String getUrlRulesToString() {
        return this.urlRulesToString;
    }

    public int getUserActions() {
        return this.userActions;
    }

    public String getWhiteList() {
        return this.whiteList;
    }

    public int hashCode() {
        int i11 = (((((((((((this.actionAge + 31) * 31) + this.actions) * 31) + (this.dnsconn ? 1231 : 1237)) * 31) + (this.enableErrTrace ? 1231 : 1237)) * 31) + this.errRspSize) * 31) + this.errs) * 31;
        ArrayList<C29289j.a> arrayList = this.ignoreErrRules;
        int iHashCode = arrayList == null ? 0 : arrayList.hashCode();
        long j11 = this.interval;
        int iFloatToIntBits = (((((((((((((((((i11 + iHashCode) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.intervalOnIdle) * 31) + this.stackDepth) * 31) + this.uiTraceRetries) * 31) + this.uiTraceSize) * 31) + Float.floatToIntBits(this.uiTraceThreshold)) * 31) + this.uiTraces) * 31) + this.urlFilterMode) * 31;
        ArrayList<C29289j.b> arrayList2 = this.urlRules;
        return iFloatToIntBits + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public boolean isDnsconn() {
        return this.dnsconn;
    }

    public boolean isEnableBrsAgent() {
        return this.enableBrsAgent;
    }

    public boolean isEnableErrTrace() {
        return this.enableErrTrace;
    }

    public boolean isEnableNdk() {
        return this.enableNdk;
    }

    public boolean isPluginSwitch() {
        return this.pluginSwitch;
    }

    public void reconfigurePb(JSONObject jSONObject) throws Exception {
        reconfigure(new HarvestConfiguration().parseHarvestConfigFromResult(jSONObject));
    }

    public void setActionAge(int i11) {
        this.actionAge = i11;
    }

    public void setActionFailureThreshold(int i11) {
        this.actionFailureThreshold = i11;
    }

    public void setActions(int i11) {
        this.actions = i11;
    }

    public void setAnrAction(int i11) {
        this.anrAction = i11;
    }

    public void setAnrThreshold(int i11) {
        if (i11 > 10000) {
            i11 = 10000;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        this.anrThreshold = i11;
    }

    public void setApmsIssue(String str) {
        this.apmsIssue = str;
    }

    public void setBatteryConfig(String str) {
        this.batteryConfig = str;
    }

    public void setBetaonFlag(int i11) {
        this.betaonFlag = i11;
    }

    public void setBrsAgent(String str) {
        this.brsAgent = str;
    }

    public void setCdnHeaderName(String str) {
        if (str == null) {
            this.cdnHeaderName = "";
        }
        this.cdnHeaderName = str;
    }

    public void setControllerInterval(int i11) {
        this.controllerInterval = i11;
    }

    public void setCrashTrails(int i11) {
        this.crashTrails = i11;
    }

    public void setDefaultValues() {
        this.interval = 60L;
        this.intervalOnIdle = 20;
        this.actions = 1000;
        this.actionAge = 600;
        this.enableErrTrace = true;
        this.errs = 100;
        this.errRspSize = 2048;
        this.stackDepth = 10;
        this.dnsconn = false;
        this.urlFilterMode = 0;
        this.urlRules = new ArrayList<>();
        this.ignoreErrRules = new ArrayList<>();
        this.uiTraceThreshold = 300.0f;
        this.uiTraces = 1;
        this.uiTraceSize = SystemAppActivity.f79242l;
        this.uiTraceRetries = 1;
        this.crashTrails = 20;
        this.controllerInterval = 60;
        this.controllerEnable = false;
        this.cdnHeaderName = "";
        this.slowPageThreshold = 7000;
        this.slowFirstPaintThreshold = 1400;
        this.slowFirstScreenThreshold = S_FIRSTSCREEN_THR;
        this.slowDomThreshold = 2100;
        this.hotStartThreshold = HOT_START_THRESHOLD;
        this.slowStartThreshold = 3000L;
        this.slowUserActionThreshold = 3000L;
        this.actionFailureThreshold = 100;
        this.slowPageLoadThreshold = 1000;
        this.slowPageDurationThreshold = 3000;
        this.uiPages = 100;
        this.pluginSwitch = false;
        this.anrAction = 20;
        this.tyId = "";
        this.tyIdNew = "";
        this.apmsIssue = "";
        this.nbsSessionConfig = new NBSSessionConfig();
        this.logTrackConfig = C29574b.m118919a();
        this.stackInterval = -1;
    }

    public void setDnsconn(boolean z11) {
        this.dnsconn = z11;
    }

    public void setEnableBrsAgent(boolean z11) {
        this.enableBrsAgent = z11;
    }

    public void setEnableErrTrace(boolean z11) {
        this.enableErrTrace = z11;
    }

    public void setEnableNdk(boolean z11) {
        this.enableNdk = z11;
        C29705p.m119822v().m119863a(z11);
    }

    public void setEnabled(int i11) {
        this.enabled = i11;
    }

    public void setErrRspSize(int i11) {
        this.errRspSize = i11;
    }

    public void setErrs(int i11) {
        this.errs = i11;
    }

    public void setFeature(int i11) {
        this.feature = i11;
    }

    public void setHotStartThreshold(long j11) {
        this.hotStartThreshold = j11;
    }

    public void setHttpBodyMaxSize(long j11) {
        this.httpBodyMaxSize = j11;
    }

    public void setIgnoredErrorRulesToString(String str) {
        if (str == null) {
            this.ignoredErrorRulesToSting = "";
        }
        this.ignoredErrorRulesToSting = str;
    }

    public void setInterval(long j11) {
        this.interval = j11;
    }

    public void setIntervalOnIdle(int i11) {
        this.intervalOnIdle = i11;
    }

    public void setLogTrackConfig(C29574b c29574b) {
        this.logTrackConfig = c29574b;
    }

    public void setPluginSwitch(boolean z11) {
        this.pluginSwitch = z11;
    }

    public void setSlowDomThreshold(int i11) {
        this.slowDomThreshold = i11;
    }

    public void setSlowFirstPaintThreshold(int i11) {
        this.slowFirstPaintThreshold = i11;
    }

    public void setSlowFirstScreenThreshold(int i11) {
        this.slowFirstScreenThreshold = i11;
    }

    public void setSlowInteractionThreshold(int i11) {
        this.slowInteractionThreshold = i11;
        C29705p.m119822v().m119932h(i11);
    }

    public void setSlowPageDurationThreshold(int i11) {
        this.slowPageDurationThreshold = i11;
    }

    public void setSlowPageLoadThreshold(int i11) {
        this.slowPageLoadThreshold = i11;
    }

    public void setSlowPageThreshold(int i11) {
        this.slowPageThreshold = i11;
    }

    public void setSlowStartThreshold(long j11) {
        this.slowStartThreshold = j11;
    }

    public void setSlowUserActionThreshold(long j11) {
        this.slowUserActionThreshold = j11;
    }

    public void setStackDepth(int i11) {
        this.stackDepth = i11;
        C29705p.m119822v().m119949l(i11);
    }

    public void setStackInterval(int i11) {
        this.stackInterval = i11;
    }

    public void setTingyunId(String str) {
        this.deviceId = str;
        C29705p.m119822v().m119955n(str);
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setTyId(String str) {
        this.tyId = str;
        C29705p.m119822v().m119958o(str);
    }

    public HarvestConfiguration setTyPlatformValue(int i11) {
        this.tyPlatformValue = i11;
        return this;
    }

    public void setUiPages(int i11) {
        this.uiPages = i11;
    }

    public void setUiTraceRetries(int i11) {
        this.uiTraceRetries = i11;
    }

    public void setUiTraceSize(int i11) {
        this.uiTraceSize = i11;
    }

    public void setUiTraceThreshold(float f11) {
        this.uiTraceThreshold = f11;
    }

    public void setUiTraces(int i11) {
        this.uiTraces = i11;
    }

    public void setUrlFilterMode(int i11) {
        this.urlFilterMode = i11;
    }

    public void setUrlRulesToString(String str) {
        this.urlRulesToString = str;
    }

    public void setUserActions(int i11) {
        this.userActions = i11;
    }

    public void setWhiteList(String str) {
        this.whiteList = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("did:" + this.deviceId + ",");
        sb2.append("token:" + this.token + ",");
        sb2.append("interval:" + this.interval + ",");
        sb2.append("intervalOnIdle:" + this.intervalOnIdle + ",");
        sb2.append("urlFilterMode:" + this.urlFilterMode + ",");
        sb2.append("uiTraces:" + this.uiTraces + ",");
        sb2.append("uiTraceSize:" + this.uiTraceSize + ",");
        sb2.append("uiTraceRetries:" + this.uiTraceRetries + ",");
        sb2.append("uiTraceThreshold:" + this.uiTraceThreshold + ",");
        sb2.append("crashTrails:" + this.crashTrails + ",");
        sb2.append("controllerInterval:" + this.controllerInterval + ",");
        sb2.append("cdnHeaderName:" + this.cdnHeaderName + ",");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("hotStartThreshold:");
        sb3.append(this.hotStartThreshold);
        sb2.append(sb3.toString());
        sb2.append("slowStartThreshold : " + this.slowStartThreshold);
        sb2.append("slowUserActionThreshold :" + this.slowUserActionThreshold);
        sb2.append("userActions : " + this.userActions);
        sb2.append("features :" + this.feature);
        sb2.append("apms  :  " + this.apmsIssue);
        sb2.append("pluginSwitch : " + this.pluginSwitch);
        ArrayList<C29289j.b> arrayList = this.urlRules;
        if (arrayList != null) {
            Iterator<C29289j.b> it = arrayList.iterator();
            sb2.append("urlRules:");
            while (it.hasNext()) {
                C29289j.b next = it.next();
                sb2.append("matchMode:" + next.f110618a + ",");
                sb2.append("rule:" + next.f110619b + ",");
            }
        }
        sb2.append(this.nbsSessionConfig.toString());
        if (this.urlParamArray != null) {
            sb2.append("urlParamArray:");
            for (Map.Entry<UrlFilter, C29289j.c> entry : this.urlParamArray.entrySet()) {
                C29289j.c value = entry.getValue();
                sb2.append("url" + entry.getKey().url + ", item:" + value.toString() + ";");
            }
        }
        if (this.urlParamBlackArray != null) {
            sb2.append("urlParamBlackArray");
            for (Map.Entry<UrlFilter, C29289j.c> entry2 : this.urlParamBlackArray.entrySet()) {
                C29289j.c value2 = entry2.getValue();
                sb2.append("url" + entry2.getKey().url + ", black item:" + value2.toString() + ";");
            }
        }
        if (this.ignoreErrRules != null) {
            sb2.append("ignoreErrRules:");
            Iterator<C29289j.a> it2 = this.ignoreErrRules.iterator();
            while (it2.hasNext()) {
                C29289j.a next2 = it2.next();
                sb2.append(Constants.KEY_ERROR_CODE + next2.f110617c + ", rule:" + next2.f110616b + ",matchMode:" + next2.f110615a);
            }
        }
        return sb2.toString();
    }

    public HarvestConfiguration() {
        setDefaultValues();
    }

    private String[] filterStrParam(String str) {
        String[] strArrM120075c;
        if (TextUtils.isEmpty(str) || (strArrM120075c = C29713x.m120075c(str, ",")) == null || strArrM120075c.length <= 0) {
            return null;
        }
        return strArrM120075c;
    }

    private boolean isNull_Or_Exist(JSONObject jSONObject, String str) {
        if (jSONObject.has(str) && !jSONObject.isNull(str)) {
            return true;
        }
        return false;
    }

    public int calcState(long j11, long j12) {
        int i11;
        if (j12 >= getSlowPageDurationThreshold()) {
            i11 = 2;
        } else {
            i11 = 0;
        }
        if (j11 >= getSlowPageLoadThreshold()) {
            return 1;
        }
        return i11;
    }

    public String encryptAesToHeader() throws Exception {
        if (C29705p.m119822v().m119941j() != null) {
            return C29705p.m119822v().m119941j().m119791c(new String(C29705p.m119822v().m119941j().m119790b()));
        }
        throw new C29693d("encryptContent is not init");
    }

    public boolean isUrlBlackListEnabled() {
        if (getUrlParamBlackArray().size() > 0 && getUrlParamArray().size() == 0) {
            return true;
        }
        return false;
    }

    public boolean isUrlWhiteListEnabled() {
        if (getUrlParamArray().size() > 0) {
            return true;
        }
        return false;
    }

    public void reconfigure(HarvestConfiguration harvestConfiguration) {
        this.deviceId = harvestConfiguration.getTingyunId();
        this.token = harvestConfiguration.getToken();
        this.interval = harvestConfiguration.getInterval();
        this.intervalOnIdle = harvestConfiguration.getIntervalOnIdle();
        this.actions = harvestConfiguration.getActions();
        this.actionAge = harvestConfiguration.getActionAge();
        this.enableErrTrace = harvestConfiguration.isEnableErrTrace();
        this.errs = harvestConfiguration.getErrs();
        this.errRspSize = harvestConfiguration.getErrRspSize();
        this.stackDepth = harvestConfiguration.getStackDepth();
        this.dnsconn = harvestConfiguration.isDnsconn();
        this.urlFilterMode = harvestConfiguration.getUrlFilterMode();
        if (harvestConfiguration.getUrlRules() != null) {
            this.urlRules = harvestConfiguration.getUrlRules();
        }
        if (harvestConfiguration.getIgnoreErrRules() != null) {
            this.ignoreErrRules = harvestConfiguration.getIgnoreErrRules();
        }
        this.uiTraceThreshold = harvestConfiguration.getUiTraceThreshold();
        this.uiTraces = harvestConfiguration.getUiTraces();
        this.uiTraceSize = harvestConfiguration.getUiTraceSize();
        this.uiTraceRetries = harvestConfiguration.getUiTraceRetries();
        this.ignoreErrRules = harvestConfiguration.getIgnoreErrRules();
        this.urlParamArray = harvestConfiguration.getUrlParamArray();
        this.urlParamBlackArray = harvestConfiguration.getUrlParamBlackArray();
        this.crashTrails = harvestConfiguration.getCrashTrails();
        this.betaonFlag = harvestConfiguration.getBetaonFlag();
        this.controllerInterval = harvestConfiguration.getControllerInterval();
        this.whiteList = harvestConfiguration.getWhiteList();
        this.cdnHeaderName = harvestConfiguration.getCdnHeaderName();
        this.slowDomThreshold = harvestConfiguration.getSlowDomThreshold();
        this.slowFirstScreenThreshold = harvestConfiguration.getSlowFirstScreenThreshold();
        this.slowFirstPaintThreshold = harvestConfiguration.getSlowFirstPaintThreshold();
        this.slowPageThreshold = harvestConfiguration.getSlowPageThreshold();
        this.hotStartThreshold = harvestConfiguration.getHotStartThreshold();
        this.slowStartThreshold = harvestConfiguration.getSlowStartThreshold();
        this.userActions = harvestConfiguration.getUserActions();
        this.slowUserActionThreshold = harvestConfiguration.getSlowUserActionThreshold();
        this.urlRulesToString = harvestConfiguration.getUrlRulesToString();
        this.ignoredErrorRulesToSting = harvestConfiguration.getIgnoredErrorRulestoString();
        this.actionFailureThreshold = harvestConfiguration.getActionFailureThreshold();
        this.enabled = harvestConfiguration.getEnabled();
        this.controllerEnable = harvestConfiguration.getControllerEnable();
        this.feature = harvestConfiguration.getFeature();
        this.anrThreshold = harvestConfiguration.getAnrThreshold();
        this.slowPageLoadThreshold = harvestConfiguration.getSlowPageLoadThreshold();
        this.slowPageDurationThreshold = harvestConfiguration.getSlowPageDurationThreshold();
        this.uiPages = harvestConfiguration.getUiPages();
        this.anrAction = harvestConfiguration.getAnrAction();
        this.pluginSwitch = harvestConfiguration.isPluginSwitch();
        this.brsAgent = harvestConfiguration.getBrsAgent();
        this.enableBrsAgent = harvestConfiguration.isEnableBrsAgent();
        this.enableNdk = harvestConfiguration.isEnableNdk();
        this.tyId = harvestConfiguration.getTyId();
        this.tyIdNew = harvestConfiguration.getTyIdNew();
        this.tyPlatformValue = harvestConfiguration.getTyPlatformValue();
        this.apmsIssue = harvestConfiguration.getApmsIssue();
        this.nbsSessionConfig = harvestConfiguration.getNbsSessionConfig();
        log.mo117454a("nbsSessionConfig :  " + this.nbsSessionConfig.toString());
        this.logTrackConfig = harvestConfiguration.logTrackConfig;
        this.stackInterval = harvestConfiguration.stackInterval;
        this.batteryConfig = harvestConfiguration.getBatteryConfig();
        this.httpBodyMaxSize = harvestConfiguration.httpBodyMaxSize;
    }

    public void setIgnoreErrRules(String str) {
        setIgnoredErrorRulesToString(str);
        ArrayList<C29289j.a> arrayList = new ArrayList<>();
        try {
        } catch (JSONException e11) {
            log.mo117454a("set ignoreErrors info" + e11.toString());
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JSONArray jSONArray = new JSONArray(str);
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            int i12 = jSONObject.getInt("matchMode");
            String string = jSONObject.getString(C27108b.f102109p);
            String string2 = jSONObject.getString("errs");
            C29289j.a aVar = new C29289j.a();
            aVar.f110615a = i12;
            aVar.f110616b = string;
            aVar.f110617c = string2;
            arrayList.add(aVar);
        }
        this.ignoreErrRules = arrayList;
    }

    public void setUrlRules(String str) {
        setUrlRulesToString(str);
        ArrayList<C29289j.b> arrayList = new ArrayList<>();
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    int i12 = jSONObject.getInt("matchMode");
                    String string = jSONObject.getString(C27108b.f102109p);
                    C29289j.b bVar = new C29289j.b();
                    bVar.f110618a = i12;
                    bVar.f110619b = string;
                    arrayList.add(bVar);
                    this.urlRules = arrayList;
                }
            }
        } catch (JSONException e11) {
            log.mo117454a("set UrlRules info" + e11.toString());
        }
    }

    public String encryptContentAES(String str) {
        return str;
    }
}
