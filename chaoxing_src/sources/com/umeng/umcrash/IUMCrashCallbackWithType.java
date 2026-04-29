package com.umeng.umcrash;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IUMCrashCallbackWithType {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CrashType {
        CRASH_TYPE_NATIVE(1),
        CRASH_TYPE_JAVA(2),
        CRASH_TYPE_ANR(3),
        CRASH_TYPE_BLOCK(4),
        CRASH_TYPE_CUSTOM_LOG(5),
        CRASH_TYPE_MEM_LEAK(6);

        int mType;

        public int getType() {
            return this.mType;
        }

        CrashType(int i11) {
            this.mType = i11;
        }
    }

    String onCallback(CrashType crashType);
}
