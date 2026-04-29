package com.landicorp.android.band.openmobileapi.interfaces;

import com.landicorp.android.band.openmobileapi.service.OpenLogicalChannelResponse;
import com.landicorp.android.band.openmobileapi.service.SmartcardError;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface ILDTerminalService {
    void connect();

    void disconnect();

    byte[] getAtr();

    String getSeStateChangedAction();

    byte[] initSE();

    void internalCloseLogicalChannel(int i11, SmartcardError smartcardError);

    OpenLogicalChannelResponse internalOpenLogicalChannel(byte[] bArr, byte b11, SmartcardError smartcardError);

    byte[] internalTransmit(byte[] bArr, SmartcardError smartcardError);

    boolean isCardPresent();

    byte[] simIOExchange(int i11, String str, byte[] bArr, SmartcardError smartcardError);

    void uninitSE();
}
