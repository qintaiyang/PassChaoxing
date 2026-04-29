package com.chaoxing.core.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceRunnableC6777f extends Runnable {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.f$a */
    public static abstract class a implements InterfaceRunnableC6777f {
        @Override // com.chaoxing.core.util.InterfaceRunnableC6777f
        public int getPriority() {
            return 5;
        }

        @Override // com.chaoxing.core.util.InterfaceRunnableC6777f
        public boolean isDaemon() {
            return false;
        }
    }

    int getPriority();

    boolean isDaemon();
}
