package com.alibaba.sdk.android.httpdns;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.exception.InitException;
import com.alibaba.sdk.android.httpdns.ranking.IPRankingBean;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class InitConfig {
    private final String mBizTags;
    private final CacheTtlChanger mCacheTtlChanger;
    private final DegradationFilter mDegradationFilter;
    private final boolean mEnableCacheIp;
    private final boolean mEnableCrashDefend;
    private final boolean mEnableDegradationLocalDns;
    private final boolean mEnableExpiredIp;
    private final boolean mEnableHttps;
    private final boolean mEnableObservable;
    private final long mExpiredThresholdMillis;
    private final List<String> mHostListWithFixedIp;
    private final List<IPRankingBean> mIPRankingList;
    private final NotUseHttpDnsFilter mNotUseHttpDnsFilter;
    private final String mRegion;
    private final boolean mResolveAfterNetworkChange;
    private final Map<String, String> mSdnsGlobalParams;
    private final int mTimeout;
    private static final Map<String, InitConfig> configs = new ConcurrentHashMap();
    public static final String NOT_SET = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private boolean enableExpiredIp = true;
        private boolean enableCacheIp = false;
        private long expiredThresholdMillis = 0;
        private int timeout = 2000;
        private boolean enableDegradationLocalDns = false;
        private boolean enableHttps = false;
        private List<IPRankingBean> ipRankingList = null;
        private String region = InitConfig.NOT_SET;
        private CacheTtlChanger cacheTtlChanger = null;
        private List<String> hostListWithFixedIp = null;
        private boolean resolveAfterNetworkChange = true;
        private DegradationFilter degradationFilter = null;
        private NotUseHttpDnsFilter notUseHttpDnsFilter = null;
        private boolean enableCrashDefend = false;
        private boolean enableObservable = true;
        private Map<String, String> sdnsGlobalParams = null;
        private String bizTags = null;

        public Builder setEnableCacheIp(boolean z11) {
            this.enableCacheIp = z11;
            return this;
        }

        public Builder setRegion(Region region) {
            if (region != null) {
                this.region = region.getRegion();
            }
            return this;
        }

        public InitConfig build() {
            return new InitConfig(this);
        }

        public InitConfig buildFor(String str) {
            InitConfig initConfig = new InitConfig(this);
            InitConfig.addConfig(str, initConfig);
            return initConfig;
        }

        public Builder configCacheTtlChanger(CacheTtlChanger cacheTtlChanger) {
            this.cacheTtlChanger = cacheTtlChanger;
            return this;
        }

        public Builder configHostWithFixedIp(List<String> list) {
            this.hostListWithFixedIp = list;
            return this;
        }

        public Builder enableCrashDefend(boolean z11) {
            this.enableCrashDefend = z11;
            return this;
        }

        public Builder enableObservable(boolean z11) {
            this.enableObservable = z11;
            return this;
        }

        public Builder setBizTags(List<String> list) {
            if (list == null) {
                return this;
            }
            if (list.size() > 5) {
                throw new InitException("The number of tags cannot be greater than 5");
            }
            Pattern patternCompile = Pattern.compile("[^a-zA-Z0-9-]");
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 != list.size(); i11++) {
                String str = list.get(i11);
                if (!TextUtils.isEmpty(str)) {
                    if (patternCompile.matcher(str).find()) {
                        throw new InitException("tag can only contain a-z and A-Z and 0-9 and -");
                    }
                    if (sb2.indexOf(str) == -1) {
                        sb2.append(str);
                        if (i11 != list.size() - 1) {
                            sb2.append(",");
                        }
                    }
                }
            }
            int iLastIndexOf = sb2.lastIndexOf(",");
            if (iLastIndexOf == sb2.length() - 1) {
                sb2.deleteCharAt(iLastIndexOf);
            }
            if (sb2.length() > 64) {
                throw new InitException("The length of all tags cannot be greater than 64");
            }
            this.bizTags = sb2.toString();
            return this;
        }

        @Deprecated
        public Builder setDegradationFilter(DegradationFilter degradationFilter) {
            this.degradationFilter = degradationFilter;
            return this;
        }

        public Builder setEnableCacheIp(boolean z11, long j11) {
            this.enableCacheIp = z11;
            if (j11 >= 0 && j11 <= 31449600000L) {
                this.expiredThresholdMillis = j11;
            }
            return this;
        }

        public Builder setEnableDegradationLocalDns(boolean z11) {
            this.enableDegradationLocalDns = z11;
            return this;
        }

        public Builder setEnableExpiredIp(boolean z11) {
            this.enableExpiredIp = z11;
            return this;
        }

        public Builder setEnableHttps(boolean z11) {
            this.enableHttps = z11;
            return this;
        }

        public Builder setIPRankingList(List<IPRankingBean> list) {
            this.ipRankingList = list;
            return this;
        }

        public Builder setNotUseHttpDnsFilter(NotUseHttpDnsFilter notUseHttpDnsFilter) {
            this.notUseHttpDnsFilter = notUseHttpDnsFilter;
            return this;
        }

        public Builder setPreResolveAfterNetworkChanged(boolean z11) {
            this.resolveAfterNetworkChange = z11;
            return this;
        }

        @Deprecated
        public Builder setRegion(String str) {
            this.region = str;
            return this;
        }

        public Builder setSdnsGlobalParams(Map<String, String> map) {
            this.sdnsGlobalParams = map;
            return this;
        }

        @Deprecated
        public Builder setTimeout(int i11) {
            this.timeout = i11;
            return this;
        }

        public Builder setTimeoutMillis(int i11) {
            this.timeout = i11;
            return this;
        }
    }

    private InitConfig(Builder builder) {
        this.mEnableExpiredIp = builder.enableExpiredIp;
        this.mEnableCacheIp = builder.enableCacheIp;
        this.mExpiredThresholdMillis = builder.expiredThresholdMillis;
        this.mTimeout = builder.timeout;
        this.mEnableHttps = builder.enableHttps;
        this.mIPRankingList = builder.ipRankingList;
        this.mRegion = builder.region;
        this.mCacheTtlChanger = builder.cacheTtlChanger;
        this.mHostListWithFixedIp = builder.hostListWithFixedIp;
        this.mResolveAfterNetworkChange = builder.resolveAfterNetworkChange;
        this.mDegradationFilter = builder.degradationFilter;
        this.mNotUseHttpDnsFilter = builder.notUseHttpDnsFilter;
        this.mEnableCrashDefend = builder.enableCrashDefend;
        this.mSdnsGlobalParams = builder.sdnsGlobalParams;
        this.mEnableDegradationLocalDns = builder.enableDegradationLocalDns;
        this.mEnableObservable = builder.enableObservable;
        this.mBizTags = builder.bizTags;
    }

    public static void addConfig(String str, InitConfig initConfig) {
        configs.put(str, initConfig);
    }

    public static InitConfig getInitConfig(String str) {
        return configs.get(str);
    }

    public static void removeConfig(String str) {
        if (str == null || str.isEmpty()) {
            configs.clear();
        } else {
            configs.remove(str);
        }
    }

    public String getBizTags() {
        return this.mBizTags;
    }

    public CacheTtlChanger getCacheTtlChanger() {
        return this.mCacheTtlChanger;
    }

    @Deprecated
    public DegradationFilter getDegradationFilter() {
        return this.mDegradationFilter;
    }

    public long getExpiredThresholdMillis() {
        return this.mExpiredThresholdMillis;
    }

    public List<String> getHostListWithFixedIp() {
        return this.mHostListWithFixedIp;
    }

    public List<IPRankingBean> getIPRankingList() {
        return this.mIPRankingList;
    }

    public NotUseHttpDnsFilter getNotUseHttpDnsFilter() {
        return this.mNotUseHttpDnsFilter;
    }

    public String getRegion() {
        return this.mRegion;
    }

    public Map<String, String> getSdnsGlobalParams() {
        return this.mSdnsGlobalParams;
    }

    public int getTimeout() {
        return this.mTimeout;
    }

    public boolean isEnableCacheIp() {
        return this.mEnableCacheIp;
    }

    public boolean isEnableCrashDefend() {
        return this.mEnableCrashDefend;
    }

    public boolean isEnableDegradationLocalDns() {
        return this.mEnableDegradationLocalDns;
    }

    public boolean isEnableExpiredIp() {
        return this.mEnableExpiredIp;
    }

    public boolean isEnableHttps() {
        return this.mEnableHttps;
    }

    public boolean isEnableObservable() {
        return this.mEnableObservable;
    }

    public boolean isResolveAfterNetworkChange() {
        return this.mResolveAfterNetworkChange;
    }
}
