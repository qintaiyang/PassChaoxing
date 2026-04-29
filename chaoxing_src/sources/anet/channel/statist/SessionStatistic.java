package anet.channel.statist;

import anet.channel.AwcnConfig;
import anet.channel.entity.C2638a;
import anet.channel.fulltrace.C2642a;
import anet.channel.fulltrace.C2643b;
import anet.channel.p031e.C2631a;
import anet.channel.strategy.IConnStrategy;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.C30836f;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Monitor(module = "networkPrefer", monitorPoint = C30836f.f118337aC)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SessionStatistic extends StatObject {
    public static int maxRetryTime;

    @Measure
    public long ackTime;

    @Measure(max = 15000.0d)
    public long authTime;

    @Measure
    public long cfRCount;

    @Dimension
    public String closeReason;

    @Dimension
    public int congControlKind;

    @Measure(max = 15000.0d, name = "connTime")
    public long connectionTime;

    @Dimension(name = "protocolType")
    public String conntype;

    @Dimension
    public String dcid;

    @Dimension
    public long errorCode;

    @Dimension
    public String host;

    @Measure
    public long inceptCount;

    /* renamed from: ip */
    @Dimension
    public String f2274ip;

    @Dimension
    public int ipRefer;

    @Dimension
    public int ipType;

    @Dimension
    public boolean isBackground;

    @Dimension
    public long isKL;

    @Dimension
    public String isTunnel;

    @Measure
    public int lastPingInterval;

    @Measure
    public double lossRate;

    @Dimension
    public String netType;

    @Measure
    public long pRate;

    @Dimension
    public int port;

    @Measure
    public long ppkgCount;

    @Measure
    public long recvSizeCount;

    @Dimension
    public int ret;

    @Measure
    public double retransmissionRate;

    @Dimension
    public long retryTimes;

    @Measure
    public int rtoCount;

    @Dimension
    public String scid;

    @Dimension
    public int sdkv;

    @Measure
    public long sendSizeCount;

    @Measure
    public long srtt;

    @Measure(max = 15000.0d)
    public long sslCalTime;

    @Measure(max = 15000.0d)
    public long sslTime;

    @Measure
    public int tlpCount;

    @Dimension
    public int xqc0RttStatus;

    @Dimension
    public String xqcConnEnv;

    @Dimension
    public int isProxy = 0;

    @Dimension
    public JSONObject extra = null;

    @Measure(max = 86400.0d)
    public long liveTime = 0;

    @Measure(constantValue = 1.0d)
    public long requestCount = 1;

    @Measure(constantValue = 0.0d)
    public long stdRCount = 1;
    public boolean isCommitted = false;

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r3 != (-2601)) goto L14;
     */
    @Override // anet.channel.statist.StatObject
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean beforeCommit() {
        if (this.ret == 0) {
            if (this.retryTimes == maxRetryTime) {
                long j11 = this.errorCode;
                if (j11 != -2613) {
                }
            }
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("SessionStat no need commit", null, "retry:", Long.valueOf(this.retryTimes), "maxRetryTime", Integer.valueOf(maxRetryTime), Constants.KEY_ERROR_CODE, Long.valueOf(this.errorCode));
            }
            return false;
        }
        if (this.isCommitted) {
            return false;
        }
        this.isCommitted = true;
        return true;
    }

    public AlarmObject getAlarmObject() {
        AlarmObject alarmObject = new AlarmObject();
        alarmObject.module = "networkPrefer";
        alarmObject.modulePoint = "connect_succ_rate";
        boolean z11 = this.ret != 0;
        alarmObject.isSuccess = z11;
        if (z11) {
            alarmObject.arg = this.closeReason;
            return alarmObject;
        }
        alarmObject.errorCode = String.valueOf(this.errorCode);
        return alarmObject;
    }

    public SessionStatistic(C2638a c2638a) {
        this.ipRefer = 0;
        this.ipType = 1;
        if (c2638a == null) {
            return;
        }
        this.f2274ip = c2638a.m2447a();
        this.port = c2638a.m2448b();
        IConnStrategy iConnStrategy = c2638a.f2105a;
        if (iConnStrategy != null) {
            this.ipRefer = iConnStrategy.getIpSource();
            this.ipType = c2638a.f2105a.getIpType();
        }
        this.pRate = c2638a.m2453g();
        this.conntype = c2638a.m2449c().toString();
        this.retryTimes = c2638a.f2106b;
        maxRetryTime = c2638a.f2107c;
        C2643b sceneInfo = C2642a.m2455a().getSceneInfo();
        String str = sceneInfo != null ? sceneInfo.f2127f : null;
        boolean zM2436b = C2631a.m2436b();
        this.xqcConnEnv = AwcnConfig.isHttp3OrangeEnable() + "_" + zM2436b + "_" + str;
    }
}
