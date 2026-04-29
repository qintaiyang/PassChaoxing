package com.chaoxing.library.data;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.data.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8160b implements InterfaceC8159a {
    private boolean single = true;
    private int maxCount = 1;

    @Override // com.chaoxing.library.data.InterfaceC8159a
    public int getMaxCount() {
        return this.maxCount;
    }

    @Override // com.chaoxing.library.data.InterfaceC8159a
    public boolean isSingle() {
        return this.single;
    }

    @Override // com.chaoxing.library.data.InterfaceC8159a
    public C8160b setMaxCount(int maxCount) {
        this.maxCount = maxCount;
        return this;
    }

    @Override // com.chaoxing.library.data.InterfaceC8159a
    public C8160b setSingle(boolean single) {
        this.single = single;
        return this;
    }
}
