package com.chaoxing.mobile.webapp.preload;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface PreloadTask {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PreloadType {
        NOTE(1);

        private int value;

        public int value() {
            return this.value;
        }

        PreloadType(int value) {
            this.value = value;
        }
    }

    /* renamed from: a */
    int mo93277a(PreloadTask oldTask);

    /* renamed from: b */
    String mo93278b();

    /* renamed from: c */
    PreloadType mo93279c();

    Boolean getData();
}
