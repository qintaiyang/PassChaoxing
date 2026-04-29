package com.landicorp.android.band.openmobileapi.interfaces;

import com.landicorp.android.band.openmobileapi.service.SmartcardError;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface ILDSmartcardServiceSession {
    void close(SmartcardError smartcardError);

    void closeChannels(SmartcardError smartcardError);

    byte[] getAtr();

    boolean isClosed();

    ILDSmartcardServiceChannel openBasicChannel(byte[] bArr, byte b11, ILDSmartcardServiceCallback iLDSmartcardServiceCallback, SmartcardError smartcardError);

    ILDSmartcardServiceChannel openLogicalChannel(byte[] bArr, byte b11, ILDSmartcardServiceCallback iLDSmartcardServiceCallback, SmartcardError smartcardError);
}
