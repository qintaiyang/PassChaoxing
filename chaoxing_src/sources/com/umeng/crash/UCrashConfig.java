package com.umeng.crash;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UCrashConfig {
    boolean anrEnable;
    boolean anrTraceHkEnable;
    String backupDir;
    boolean backupEnable;
    UCrashCallback callback;
    boolean customEnable;
    int customFileSaveLimit;
    int customFileUploadLimit;
    boolean customUploadImmediately;
    boolean javaCrashEnable;
    boolean javaCrashRethrow;
    boolean javaDumpAllThreads;
    boolean logEnable;
    boolean nativeCrashEnable;
    boolean nativeCrashRethrow;
    boolean nativeDumpAllThreads;
    String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private boolean anrEnable;
        private boolean anrTraceHkEnable;
        private String backupDir;
        private boolean backupEnable;
        private UCrashCallback callback;
        private boolean customEnable;
        private boolean customUploadImmediately;
        private boolean javaCrashEnable;
        private boolean javaDumpAllThreads;
        private boolean logEnable;
        private boolean nativeCrashEnable;
        private boolean nativeDumpAllThreads;
        private String url;
        private boolean nativeCrashRethrow = true;
        private boolean javaCrashRethrow = true;
        private int customFileSaveLimit = 20;
        private int customFileUploadLimit = 20;

        public UCrashConfig build() {
            UCrashConfig uCrashConfig = new UCrashConfig();
            uCrashConfig.logEnable = this.logEnable;
            uCrashConfig.nativeCrashEnable = this.nativeCrashEnable;
            uCrashConfig.nativeCrashRethrow = this.nativeCrashRethrow;
            uCrashConfig.nativeDumpAllThreads = this.nativeDumpAllThreads;
            uCrashConfig.anrEnable = this.anrEnable;
            uCrashConfig.anrTraceHkEnable = this.anrTraceHkEnable;
            uCrashConfig.url = this.url;
            uCrashConfig.callback = this.callback;
            uCrashConfig.javaCrashEnable = this.javaCrashEnable;
            uCrashConfig.javaCrashRethrow = this.javaCrashRethrow;
            uCrashConfig.javaDumpAllThreads = this.javaDumpAllThreads;
            uCrashConfig.customEnable = this.customEnable;
            uCrashConfig.customUploadImmediately = this.customUploadImmediately;
            uCrashConfig.customFileSaveLimit = this.customFileSaveLimit;
            uCrashConfig.customFileUploadLimit = this.customFileUploadLimit;
            uCrashConfig.backupDir = this.backupDir;
            uCrashConfig.backupEnable = this.backupEnable;
            return uCrashConfig;
        }

        public Builder setAnrEnable(boolean z11) {
            this.anrEnable = z11;
            return this;
        }

        public Builder setAnrTraceHkEnable(boolean z11) {
            this.anrTraceHkEnable = this.anrEnable;
            return this;
        }

        public Builder setBackupDir(String str) {
            this.backupDir = str;
            return this;
        }

        public Builder setBackupEnable(boolean z11) {
            this.backupEnable = z11;
            return this;
        }

        public Builder setCallback(UCrashCallback uCrashCallback) {
            this.callback = uCrashCallback;
            return this;
        }

        public Builder setCustomEnable(boolean z11) {
            this.customEnable = z11;
            return this;
        }

        public Builder setCustomFileSaveLimit(int i11) {
            this.customFileSaveLimit = i11;
            return this;
        }

        public Builder setCustomFileUploadLimit(int i11) {
            this.customFileUploadLimit = i11;
            return this;
        }

        public Builder setCustomUploadImmediately(boolean z11) {
            this.customUploadImmediately = z11;
            return this;
        }

        public Builder setJavaCrashEnable(boolean z11) {
            this.javaCrashEnable = z11;
            return this;
        }

        public Builder setJavaCrashRethrow(boolean z11) {
            this.javaCrashRethrow = z11;
            return this;
        }

        public Builder setJavaDumpAllThreads(boolean z11) {
            this.javaDumpAllThreads = z11;
            return this;
        }

        public Builder setLogEnable(boolean z11) {
            this.logEnable = z11;
            return this;
        }

        public Builder setNativeCrashEnable(boolean z11) {
            this.nativeCrashEnable = z11;
            return this;
        }

        public Builder setNativeCrashRethrow(boolean z11) {
            this.nativeCrashRethrow = z11;
            return this;
        }

        public Builder setNativeDumpAllThreads(boolean z11) {
            this.nativeDumpAllThreads = z11;
            return this;
        }

        public Builder setUrl(String str) {
            this.url = str;
            return this;
        }
    }
}
