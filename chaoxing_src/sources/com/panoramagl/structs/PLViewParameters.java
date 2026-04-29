package com.panoramagl.structs;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLViewParameters implements PLIStruct<PLViewParameters> {
    public boolean accelerometer;
    public boolean inertia;
    public boolean reset;
    public boolean scrolling;
    public boolean sensorialRotation;

    public PLViewParameters() {
        reset();
    }

    public static PLViewParameters PLViewParametersMake() {
        return new PLViewParameters();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof PLViewParameters)) {
            if (this == obj) {
                return true;
            }
            PLViewParameters pLViewParameters = (PLViewParameters) obj;
            if (this.reset == pLViewParameters.reset && this.scrolling == pLViewParameters.scrolling && this.inertia == pLViewParameters.inertia && this.accelerometer == pLViewParameters.accelerometer && this.sensorialRotation == pLViewParameters.sensorialRotation) {
                return true;
            }
        }
        return false;
    }

    public static PLViewParameters PLViewParametersMake(PLViewParameters pLViewParameters) {
        return new PLViewParameters(pLViewParameters);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLViewParameters clone() {
        return new PLViewParameters(this);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return (this.reset || this.scrolling || this.inertia || this.accelerometer || this.sensorialRotation) ? false : true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLViewParameters reset() {
        this.sensorialRotation = false;
        this.accelerometer = false;
        this.inertia = false;
        this.scrolling = false;
        this.reset = false;
        return this;
    }

    @Override // com.panoramagl.structs.PLIStruct
    public PLViewParameters setValues(PLViewParameters pLViewParameters) {
        this.reset = pLViewParameters.reset;
        this.scrolling = pLViewParameters.scrolling;
        this.inertia = pLViewParameters.inertia;
        this.accelerometer = pLViewParameters.accelerometer;
        this.sensorialRotation = pLViewParameters.sensorialRotation;
        return this;
    }

    public PLViewParameters(PLViewParameters pLViewParameters) {
        setValues(pLViewParameters);
    }
}
