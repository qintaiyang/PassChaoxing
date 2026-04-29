package com.landicorp.android.band.services;

import java.io.ByteArrayOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface LDEMVInterface {
    int emvAddAid(byte[] bArr);

    int emvAddAidItem(byte[] bArr, int i11);

    int emvAddPuk(byte[] bArr);

    int emvClearAids();

    int emvClearPuks();

    int emvContinueTrade(int i11, ByteArrayOutputStream byteArrayOutputStream);

    int emvGetDolData(byte[] bArr, ByteArrayOutputStream byteArrayOutputStream);

    int emvGetKernelVersion(int i11, ByteArrayOutputStream byteArrayOutputStream);

    int emvGetTradeLog(ByteArrayOutputStream byteArrayOutputStream);

    int emvInit();

    int emvSecondIssuance(byte[] bArr, ByteArrayOutputStream byteArrayOutputStream);

    int emvStartTrade(int i11, int i12, byte[] bArr, int i13, ByteArrayOutputStream byteArrayOutputStream);

    int emvStop();
}
