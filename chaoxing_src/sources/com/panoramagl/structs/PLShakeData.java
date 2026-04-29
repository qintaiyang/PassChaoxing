package com.panoramagl.structs;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLShakeData implements PLIStruct<PLShakeData> {
    public long lastTime;
    public PLPosition shakeLastPosition;
    public PLPosition shakePosition;

    public PLShakeData() {
        this(0L);
    }

    public static PLShakeData PLShakeDataMake() {
        return new PLShakeData();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof PLShakeData)) {
            if (this == obj) {
                return true;
            }
            PLShakeData pLShakeData = (PLShakeData) obj;
            if (this.lastTime == pLShakeData.lastTime && this.shakePosition.equals(pLShakeData.shakePosition) && this.shakeLastPosition.equals(pLShakeData.shakeLastPosition)) {
                return true;
            }
        }
        return false;
    }

    public void finalize() throws Throwable {
        this.shakePosition = null;
        this.shakeLastPosition = null;
        super.finalize();
    }

    public PLShakeData(long j11) {
        this.lastTime = j11;
        this.shakePosition = PLPosition.PLPositionMake(0.0f, 0.0f, 0.0f);
        this.shakeLastPosition = PLPosition.PLPositionMake(0.0f, 0.0f, 0.0f);
    }

    public static PLShakeData PLShakeDataMake(long j11) {
        return new PLShakeData(j11);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLShakeData clone() {
        return new PLShakeData(this);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return this.lastTime == 0 && this.shakePosition.isResetted() && this.shakeLastPosition.isResetted();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLShakeData reset() {
        this.lastTime = 0L;
        this.shakePosition.reset();
        this.shakeLastPosition.reset();
        return this;
    }

    @Override // com.panoramagl.structs.PLIStruct
    public PLShakeData setValues(PLShakeData pLShakeData) {
        this.lastTime = pLShakeData.lastTime;
        this.shakePosition.setValues(pLShakeData.shakePosition);
        this.shakeLastPosition.setValues(pLShakeData.shakeLastPosition);
        return this;
    }

    public static PLShakeData PLShakeDataMake(PLShakeData pLShakeData) {
        return new PLShakeData(pLShakeData);
    }

    public PLShakeData(PLShakeData pLShakeData) {
        this(pLShakeData.lastTime);
        this.shakePosition.setValues(pLShakeData.shakePosition);
        this.shakeLastPosition.setValues(pLShakeData.shakeLastPosition);
    }
}
