package com.rkcloud.conferenceengine.entity;

import android.content.Context;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RKEngineConfig {
    private String clientKey;
    private Context context;
    private String ext;
    private boolean hardwareVideoDecoder;
    private boolean hardwareVideoEncoder;
    private String host;
    private boolean logDebug;
    private int logLevel;
    private String logPath;
    private String password;
    private String roomId;
    private boolean useMedia;
    private String userId;
    private String userName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder {
        private String clientKey;
        private Context context;
        private String ext;
        private boolean hardwareVideoDecoder;
        private boolean hardwareVideoEncoder;
        private String host;
        private boolean logDebug;
        private int logLevel;
        private String logPath;
        private String password;
        private String roomId;
        private boolean useMedia;
        private String userId;
        private String userName;

        public Builder() {
            this.userId = "";
            this.userName = "";
            this.password = "";
            this.roomId = "";
            this.ext = "";
            this.clientKey = "";
            this.logDebug = true;
            this.logLevel = 3;
            this.logPath = "";
            this.host = "";
            this.useMedia = true;
            this.hardwareVideoEncoder = true;
            this.hardwareVideoDecoder = true;
        }

        public final RKEngineConfig build() {
            return new RKEngineConfig(this);
        }

        public final String getClientKey$RKCloudConferenceEngine_release() {
            return this.clientKey;
        }

        public final Context getContext$RKCloudConferenceEngine_release() {
            return this.context;
        }

        public final String getExt$RKCloudConferenceEngine_release() {
            return this.ext;
        }

        public final boolean getHardwareVideoDecoder$RKCloudConferenceEngine_release() {
            return this.hardwareVideoDecoder;
        }

        public final boolean getHardwareVideoEncoder$RKCloudConferenceEngine_release() {
            return this.hardwareVideoEncoder;
        }

        public final String getHost$RKCloudConferenceEngine_release() {
            return this.host;
        }

        public final boolean getLogDebug$RKCloudConferenceEngine_release() {
            return this.logDebug;
        }

        public final int getLogLevel$RKCloudConferenceEngine_release() {
            return this.logLevel;
        }

        public final String getLogPath$RKCloudConferenceEngine_release() {
            return this.logPath;
        }

        public final String getPassword$RKCloudConferenceEngine_release() {
            return this.password;
        }

        public final String getRoomId$RKCloudConferenceEngine_release() {
            return this.roomId;
        }

        public final boolean getUseMedia$RKCloudConferenceEngine_release() {
            return this.useMedia;
        }

        public final String getUserId$RKCloudConferenceEngine_release() {
            return this.userId;
        }

        public final String getUserName$RKCloudConferenceEngine_release() {
            return this.userName;
        }

        public final Builder setClientKey(String clientKey) {
            C35645f0.m144276p(clientKey, "clientKey");
            this.clientKey = clientKey;
            return this;
        }

        public final void setClientKey$RKCloudConferenceEngine_release(String str) {
            C35645f0.m144276p(str, "<set-?>");
            this.clientKey = str;
        }

        public final Builder setContext(Context context) {
            this.context = context;
            return this;
        }

        public final void setContext$RKCloudConferenceEngine_release(Context context) {
            this.context = context;
        }

        public final Builder setExt(String ext) {
            C35645f0.m144276p(ext, "ext");
            this.ext = ext;
            return this;
        }

        public final void setExt$RKCloudConferenceEngine_release(String str) {
            C35645f0.m144276p(str, "<set-?>");
            this.ext = str;
        }

        public final Builder setHardwareVideoDecoder(boolean z11) {
            this.hardwareVideoDecoder = z11;
            return this;
        }

        public final void setHardwareVideoDecoder$RKCloudConferenceEngine_release(boolean z11) {
            this.hardwareVideoDecoder = z11;
        }

        public final Builder setHardwareVideoEncoder(boolean z11) {
            this.hardwareVideoEncoder = z11;
            return this;
        }

        public final void setHardwareVideoEncoder$RKCloudConferenceEngine_release(boolean z11) {
            this.hardwareVideoEncoder = z11;
        }

        public final Builder setHost(String host) {
            C35645f0.m144276p(host, "host");
            this.host = host;
            return this;
        }

        public final void setHost$RKCloudConferenceEngine_release(String str) {
            C35645f0.m144276p(str, "<set-?>");
            this.host = str;
        }

        public final Builder setLogDebug(boolean z11) {
            this.logDebug = z11;
            return this;
        }

        public final void setLogDebug$RKCloudConferenceEngine_release(boolean z11) {
            this.logDebug = z11;
        }

        public final Builder setLogLevel(int i11) {
            this.logLevel = i11;
            return this;
        }

        public final void setLogLevel$RKCloudConferenceEngine_release(int i11) {
            this.logLevel = i11;
        }

        public final Builder setLogPath(String logPath) {
            C35645f0.m144276p(logPath, "logPath");
            this.logPath = logPath;
            return this;
        }

        public final void setLogPath$RKCloudConferenceEngine_release(String str) {
            C35645f0.m144276p(str, "<set-?>");
            this.logPath = str;
        }

        public final Builder setPassword(String password) {
            C35645f0.m144276p(password, "password");
            this.password = password;
            return this;
        }

        public final void setPassword$RKCloudConferenceEngine_release(String str) {
            C35645f0.m144276p(str, "<set-?>");
            this.password = str;
        }

        public final Builder setRoomId(String roomId) {
            C35645f0.m144276p(roomId, "roomId");
            this.roomId = roomId;
            return this;
        }

        public final void setRoomId$RKCloudConferenceEngine_release(String str) {
            C35645f0.m144276p(str, "<set-?>");
            this.roomId = str;
        }

        public final Builder setUseMedia(boolean z11) {
            this.useMedia = z11;
            return this;
        }

        public final void setUseMedia$RKCloudConferenceEngine_release(boolean z11) {
            this.useMedia = z11;
        }

        public final void setUserId$RKCloudConferenceEngine_release(String str) {
            C35645f0.m144276p(str, "<set-?>");
            this.userId = str;
        }

        public final void setUserName$RKCloudConferenceEngine_release(String str) {
            C35645f0.m144276p(str, "<set-?>");
            this.userName = str;
        }

        public final Builder setUserId(String userId) {
            C35645f0.m144276p(userId, "userId");
            this.userId = userId;
            return this;
        }

        public final Builder setUserName(String userName) {
            C35645f0.m144276p(userName, "userName");
            this.userName = userName;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(RKEngineConfig config) {
            this();
            C35645f0.m144276p(config, "config");
            this.context = config.getContext$RKCloudConferenceEngine_release();
            this.userId = config.getUserId$RKCloudConferenceEngine_release();
            this.userName = config.getUserName$RKCloudConferenceEngine_release();
            this.password = config.getPassword$RKCloudConferenceEngine_release();
            this.roomId = config.getRoomId$RKCloudConferenceEngine_release();
            this.ext = config.getExt$RKCloudConferenceEngine_release();
            this.clientKey = config.getClientKey$RKCloudConferenceEngine_release();
            this.logDebug = config.getLogDebug$RKCloudConferenceEngine_release();
            this.logLevel = config.getLogLevel$RKCloudConferenceEngine_release();
            this.logPath = config.getLogPath$RKCloudConferenceEngine_release();
            this.host = config.getHost$RKCloudConferenceEngine_release();
            this.useMedia = config.getUseMedia$RKCloudConferenceEngine_release();
            this.hardwareVideoEncoder = config.getHardwareVideoEncoder$RKCloudConferenceEngine_release();
            this.hardwareVideoDecoder = config.getHardwareVideoDecoder$RKCloudConferenceEngine_release();
        }
    }

    public RKEngineConfig(Builder builder) {
        C35645f0.m144276p(builder, "builder");
        this.context = builder.getContext$RKCloudConferenceEngine_release();
        this.userId = builder.getUserId$RKCloudConferenceEngine_release();
        this.userName = builder.getUserName$RKCloudConferenceEngine_release();
        this.password = builder.getPassword$RKCloudConferenceEngine_release();
        this.roomId = builder.getRoomId$RKCloudConferenceEngine_release();
        this.ext = builder.getExt$RKCloudConferenceEngine_release();
        this.clientKey = builder.getClientKey$RKCloudConferenceEngine_release();
        this.logDebug = builder.getLogDebug$RKCloudConferenceEngine_release();
        this.logLevel = builder.getLogLevel$RKCloudConferenceEngine_release();
        this.logPath = builder.getLogPath$RKCloudConferenceEngine_release();
        this.host = builder.getHost$RKCloudConferenceEngine_release();
        this.useMedia = builder.getUseMedia$RKCloudConferenceEngine_release();
        this.hardwareVideoEncoder = builder.getHardwareVideoEncoder$RKCloudConferenceEngine_release();
        this.hardwareVideoDecoder = builder.getHardwareVideoDecoder$RKCloudConferenceEngine_release();
    }

    public final void copyFrom$RKCloudConferenceEngine_release(RKEngineConfig config) {
        C35645f0.m144276p(config, "config");
        this.context = config.context;
        this.userId = config.userId;
        this.userName = config.userName;
        this.password = config.password;
        this.roomId = config.roomId;
        this.ext = config.ext;
        this.clientKey = config.clientKey;
        this.logDebug = config.logDebug;
        this.logLevel = config.logLevel;
        this.logPath = config.logPath;
        this.host = config.host;
        this.useMedia = config.useMedia;
        this.hardwareVideoEncoder = config.hardwareVideoEncoder;
        this.hardwareVideoDecoder = config.hardwareVideoDecoder;
    }

    public final String getClientKey$RKCloudConferenceEngine_release() {
        return this.clientKey;
    }

    public final Context getContext$RKCloudConferenceEngine_release() {
        return this.context;
    }

    public final String getExt$RKCloudConferenceEngine_release() {
        return this.ext;
    }

    public final boolean getHardwareVideoDecoder$RKCloudConferenceEngine_release() {
        return this.hardwareVideoDecoder;
    }

    public final boolean getHardwareVideoEncoder$RKCloudConferenceEngine_release() {
        return this.hardwareVideoEncoder;
    }

    public final String getHost$RKCloudConferenceEngine_release() {
        return this.host;
    }

    public final boolean getLogDebug$RKCloudConferenceEngine_release() {
        return this.logDebug;
    }

    public final int getLogLevel$RKCloudConferenceEngine_release() {
        return this.logLevel;
    }

    public final String getLogPath$RKCloudConferenceEngine_release() {
        return this.logPath;
    }

    public final String getPassword$RKCloudConferenceEngine_release() {
        return this.password;
    }

    public final String getRoomId$RKCloudConferenceEngine_release() {
        return this.roomId;
    }

    public final boolean getUseMedia$RKCloudConferenceEngine_release() {
        return this.useMedia;
    }

    public final String getUserId$RKCloudConferenceEngine_release() {
        return this.userId;
    }

    public final String getUserName$RKCloudConferenceEngine_release() {
        return this.userName;
    }

    public final Builder newBuilder() {
        return new Builder(this);
    }

    public final void setClientKey$RKCloudConferenceEngine_release(String str) {
        C35645f0.m144276p(str, "<set-?>");
        this.clientKey = str;
    }

    public final void setContext$RKCloudConferenceEngine_release(Context context) {
        this.context = context;
    }

    public final void setExt$RKCloudConferenceEngine_release(String str) {
        C35645f0.m144276p(str, "<set-?>");
        this.ext = str;
    }

    public final void setHardwareVideoDecoder$RKCloudConferenceEngine_release(boolean z11) {
        this.hardwareVideoDecoder = z11;
    }

    public final void setHardwareVideoEncoder$RKCloudConferenceEngine_release(boolean z11) {
        this.hardwareVideoEncoder = z11;
    }

    public final void setHost$RKCloudConferenceEngine_release(String str) {
        C35645f0.m144276p(str, "<set-?>");
        this.host = str;
    }

    public final void setLogDebug$RKCloudConferenceEngine_release(boolean z11) {
        this.logDebug = z11;
    }

    public final void setLogLevel$RKCloudConferenceEngine_release(int i11) {
        this.logLevel = i11;
    }

    public final void setLogPath$RKCloudConferenceEngine_release(String str) {
        C35645f0.m144276p(str, "<set-?>");
        this.logPath = str;
    }

    public final void setPassword$RKCloudConferenceEngine_release(String str) {
        C35645f0.m144276p(str, "<set-?>");
        this.password = str;
    }

    public final void setRoomId$RKCloudConferenceEngine_release(String str) {
        C35645f0.m144276p(str, "<set-?>");
        this.roomId = str;
    }

    public final void setUseMedia$RKCloudConferenceEngine_release(boolean z11) {
        this.useMedia = z11;
    }

    public final void setUserId$RKCloudConferenceEngine_release(String str) {
        C35645f0.m144276p(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserName$RKCloudConferenceEngine_release(String str) {
        C35645f0.m144276p(str, "<set-?>");
        this.userName = str;
    }

    public String toString() {
        return "RKEngineConfig(context=" + this.context + ", userId='" + this.userId + "', userName='" + this.userName + "', password='" + this.password + "', roomId='" + this.roomId + "', ext='" + this.ext + "', clientKey='" + this.clientKey + "', logDebug=" + this.logDebug + ", logLevel=" + this.logLevel + ", logPath='" + this.logPath + "', host='" + this.host + "', useMedia=" + this.useMedia + ", hardwareVideoEncoder=" + this.hardwareVideoEncoder + ", hardwareVideoDecoder=" + this.hardwareVideoDecoder + ")";
    }

    public RKEngineConfig() {
        this(new Builder());
    }
}
