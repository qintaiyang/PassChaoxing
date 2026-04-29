package com.chaoxing.aicore.tencent.tts;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum TencentTimbre {
    girl_native(601003),
    girl(601000),
    boy(601002),
    child(601015);


    /* renamed from: id */
    final int f17417id;

    public static TencentTimbre valueOf(int index) {
        TencentTimbre[] tencentTimbreArrValues = values();
        return (index < 0 || index >= tencentTimbreArrValues.length) ? girl_native : tencentTimbreArrValues[index];
    }

    TencentTimbre(int id2) {
        this.f17417id = id2;
    }
}
