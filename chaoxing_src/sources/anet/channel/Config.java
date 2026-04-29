package anet.channel;

import android.text.TextUtils;
import anet.channel.entity.ENV;
import anet.channel.security.C2664c;
import anet.channel.security.ISecurity;
import anet.channel.util.ALog;
import anet.channel.util.StringUtils;
import com.umeng.analytics.pro.C30761bd;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Config {

    /* renamed from: b */
    private String f1931b;

    /* renamed from: c */
    private String f1932c;

    /* renamed from: d */
    private ENV f1933d = ENV.ONLINE;

    /* renamed from: e */
    private ISecurity f1934e;

    /* renamed from: a */
    private static Map<String, Config> f1930a = new HashMap();
    public static final Config DEFAULT_CONFIG = new Builder().setTag("[default]").setAppkey("[default]").setEnv(ENV.ONLINE).build();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {

        /* renamed from: a */
        private String f1935a;

        /* renamed from: b */
        private String f1936b;

        /* renamed from: c */
        private ENV f1937c = ENV.ONLINE;

        /* renamed from: d */
        private String f1938d;

        /* renamed from: e */
        private String f1939e;

        public Config build() {
            if (TextUtils.isEmpty(this.f1936b)) {
                throw new RuntimeException("appkey can not be null or empty!");
            }
            synchronized (Config.f1930a) {
                try {
                    for (Config config : Config.f1930a.values()) {
                        if (config.f1933d == this.f1937c && config.f1932c.equals(this.f1936b)) {
                            ALog.m2657w("awcn.Config", "duplicated config exist!", null, "appkey", this.f1936b, C30761bd.f117862a, this.f1937c);
                            if (!TextUtils.isEmpty(this.f1935a)) {
                                Config.f1930a.put(this.f1935a, config);
                            }
                            return config;
                        }
                    }
                    Config config2 = new Config();
                    config2.f1932c = this.f1936b;
                    config2.f1933d = this.f1937c;
                    if (TextUtils.isEmpty(this.f1935a)) {
                        config2.f1931b = StringUtils.concatString(this.f1936b, "$", this.f1937c.toString());
                    } else {
                        config2.f1931b = this.f1935a;
                    }
                    if (TextUtils.isEmpty(this.f1939e)) {
                        config2.f1934e = C2664c.m2520a().createSecurity(this.f1938d);
                    } else {
                        config2.f1934e = C2664c.m2520a().createNonSecurity(this.f1939e);
                    }
                    synchronized (Config.f1930a) {
                        Config.f1930a.put(config2.f1931b, config2);
                    }
                    return config2;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public Builder setAppSecret(String str) {
            this.f1939e = str;
            return this;
        }

        public Builder setAppkey(String str) {
            this.f1936b = str;
            return this;
        }

        public Builder setAuthCode(String str) {
            this.f1938d = str;
            return this;
        }

        public Builder setEnv(ENV env) {
            this.f1937c = env;
            return this;
        }

        public Builder setTag(String str) {
            this.f1935a = str;
            return this;
        }
    }

    public static Config getConfig(String str, ENV env) {
        synchronized (f1930a) {
            try {
                for (Config config : f1930a.values()) {
                    if (config.f1933d == env && config.f1932c.equals(str)) {
                        return config;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static Config getConfigByTag(String str) {
        Config config;
        synchronized (f1930a) {
            config = f1930a.get(str);
        }
        return config;
    }

    public String getAppkey() {
        return this.f1932c;
    }

    public ENV getEnv() {
        return this.f1933d;
    }

    public ISecurity getSecurity() {
        return this.f1934e;
    }

    public String getTag() {
        return this.f1931b;
    }

    public String toString() {
        return this.f1931b;
    }
}
