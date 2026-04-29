package com.panoramagl.interpreters;

import com.panoramagl.enumerations.PLTokenType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLToken implements PLIToken {
    private String mSequence;
    private PLTokenType mType;

    public void finalize() throws Throwable {
        this.mType = null;
        this.mSequence = null;
        super.finalize();
    }

    @Override // com.panoramagl.interpreters.PLIToken
    public String getSequence() {
        return this.mSequence;
    }

    @Override // com.panoramagl.interpreters.PLIToken
    public PLTokenType getType() {
        return this.mType;
    }

    public void setSequence(String str) {
        this.mSequence = str;
    }

    public void setType(PLTokenType pLTokenType) {
        this.mType = pLTokenType;
    }

    public PLToken(PLTokenType pLTokenType, String str) {
        this.mType = pLTokenType;
        this.mSequence = str;
    }
}
