package com.efs.sdk.p290pa;

import android.content.Context;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.p290pa.config.ConfigManager;
import com.efs.sdk.p290pa.config.IEfsReporter;
import com.efs.sdk.p290pa.config.PackageLevel;
import com.efs.sdk.p290pa.p291a.C25716c;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PAFactory {
    private static final long DEFAULT_TIME_OUT_TIME = 2000;
    private static final long INVALID_TIME_OUT_TIME = 0;
    private static final long MAX_TIME_OUT_TIME = 4000;
    private static final String TAG = "pafactory";
    static final ThreadLocal<InterfaceC25711PA> sThreadLocal = new ThreadLocal<>();
    private ConfigManager mConfigManager;
    private Context mContext;
    private HashMap<String, String> mExtend;
    private IPaClient mPaClient;
    private EfsReporter mReporter;
    private IEfsReporter mReporterFactory;
    private String mSerial;
    private String mSver;
    private long mTimeOutTime;
    private PATraceListener mTraceListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {

        /* renamed from: a */
        private PackageLevel f98365a;

        /* renamed from: b */
        private IEfsReporter f98366b;

        /* renamed from: c */
        private boolean f98367c;

        /* renamed from: d */
        private Context f98368d;

        /* renamed from: e */
        private String f98369e;

        /* renamed from: f */
        private HashMap<String, String> f98370f;

        /* renamed from: g */
        private String f98371g;

        /* renamed from: h */
        private long f98372h = 2000;

        /* renamed from: i */
        private PATraceListener f98373i;

        /* renamed from: j */
        private IPaClient f98374j;

        public PAFactory build() {
            if (this.f98365a != null) {
                return new PAFactory(this.f98368d, this.f98365a, this.f98366b, this.f98367c, this.f98369e, this.f98370f, this.f98371g, this.f98372h, this.f98373i, this.f98374j);
            }
            throw new RuntimeException(String.format("%s Should Not Null", ""));
        }

        public Builder extendLogInfo(HashMap<String, String> map) {
            this.f98370f = map;
            return this;
        }

        public Builder isNewInstall(boolean z11) {
            this.f98367c = z11;
            return this;
        }

        public Builder packageLevel(PackageLevel packageLevel) {
            this.f98365a = packageLevel;
            return this;
        }

        public Builder serial(String str) {
            this.f98369e = str;
            return this;
        }

        public Builder setPaClient(IPaClient iPaClient) {
            this.f98374j = iPaClient;
            return this;
        }

        public Builder sver(String str) {
            this.f98371g = str;
            return this;
        }

        public Builder timeoutTime(long j11) {
            if (j11 <= 0) {
                Log.w(PAFactory.TAG, "Timeout time is invalid, and the default value 2s will be used");
                this.f98372h = 2000L;
                return this;
            }
            if (j11 <= 4000) {
                this.f98372h = j11;
                return this;
            }
            Log.w(PAFactory.TAG, "Timeout time over 4s is not recommended, and the default value 2s will be used");
            this.f98372h = 2000L;
            return this;
        }

        public Builder traceListener(PATraceListener pATraceListener) {
            this.f98373i = pATraceListener;
            return this;
        }

        public Builder(Context context, IEfsReporter iEfsReporter) {
            if (context != null) {
                if (iEfsReporter != null) {
                    this.f98366b = iEfsReporter;
                    this.f98368d = context;
                    return;
                }
                throw new RuntimeException("reporter Should Not Empty");
            }
            throw new RuntimeException("context Should Not null");
        }
    }

    public synchronized InterfaceC25711PA getPaInstance() {
        InterfaceC25711PA c25716c;
        ThreadLocal<InterfaceC25711PA> threadLocal = sThreadLocal;
        c25716c = threadLocal.get();
        if (c25716c == null) {
            c25716c = new C25716c(this.mConfigManager.enableTracer());
            c25716c.registerPAANRListener(this.mContext, new C25713a(this), this.mTimeOutTime);
            threadLocal.set(c25716c);
        }
        return c25716c;
    }

    private PAFactory(Context context, PackageLevel packageLevel, IEfsReporter iEfsReporter, boolean z11, String str, HashMap<String, String> map, String str2, long j11, PATraceListener pATraceListener, IPaClient iPaClient) {
        this.mReporterFactory = iEfsReporter;
        this.mSerial = str;
        this.mExtend = map;
        this.mSver = str2;
        this.mContext = context;
        this.mTraceListener = pATraceListener;
        this.mPaClient = iPaClient;
        this.mTimeOutTime = j11;
        this.mConfigManager = new ConfigManager(context, packageLevel, iEfsReporter, z11);
    }

    public ConfigManager getConfigManager() {
        return this.mConfigManager;
    }

    public Context getContext() {
        return this.mContext;
    }

    public HashMap<String, String> getExtend() {
        return this.mExtend;
    }

    public IPaClient getPaClient() {
        return this.mPaClient;
    }

    public EfsReporter getReporter() {
        if (this.mReporter == null) {
            IEfsReporter iEfsReporter = this.mReporterFactory;
            this.mReporter = iEfsReporter != null ? iEfsReporter.getReporter() : null;
        }
        return this.mReporter;
    }

    public String getSerial() {
        return this.mSerial;
    }

    public String getSver() {
        return this.mSver;
    }

    public PATraceListener getTraceListener() {
        return this.mTraceListener;
    }
}
