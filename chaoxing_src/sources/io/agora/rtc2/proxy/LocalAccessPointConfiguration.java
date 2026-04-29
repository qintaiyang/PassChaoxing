package io.agora.rtc2.proxy;

import io.agora.base.internal.CalledByNative;
import java.util.ArrayList;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LocalAccessPointConfiguration {
    public ArrayList<String> ipList = null;
    public ArrayList<String> domainList = null;
    public String verifyDomainName = null;
    public int mode = 0;
    public AdvancedConfigInfo advancedConfig = null;

    public static class AdvancedConfigInfo {
        public LogUploadServerInfo logUploadServer;

        @CalledByNative("AdvancedConfigInfo")
        public LogUploadServerInfo getLogUploadServerInfo() {
            return this.logUploadServer;
        }

        public AdvancedConfigInfo() {
            this.logUploadServer = null;
            this.logUploadServer = new LogUploadServerInfo();
        }
    }

    public static class LogUploadServerInfo {
        public String serverDomain;
        public boolean serverHttps;
        public String serverPath;
        public int serverPort;

        public LogUploadServerInfo() {
            this.serverDomain = null;
            this.serverPath = null;
            this.serverPort = 0;
            this.serverHttps = true;
        }

        public LogUploadServerInfo(String domain, String path, int port, boolean https) {
            this.serverDomain = domain;
            this.serverPath = path;
            this.serverPort = port;
            this.serverHttps = https;
        }

        @CalledByNative("LogUploadServerInfo")
        public String getServerDomain() {
            return this.serverDomain;
        }

        @CalledByNative("LogUploadServerInfo")
        public boolean getServerHttps() {
            return this.serverHttps;
        }

        @CalledByNative("LogUploadServerInfo")
        public String getServerPath() {
            return this.serverPath;
        }

        @CalledByNative("LogUploadServerInfo")
        public int getServerPort() {
            return this.serverPort;
        }
    }
}
