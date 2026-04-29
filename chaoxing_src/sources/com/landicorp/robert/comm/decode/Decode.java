package com.landicorp.robert.comm.decode;

import com.landicorp.robert.comm.setting.CSetting;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class Decode {
    public abstract int DecodeDataStream(short[] sArr);

    public abstract byte[] GetDecodeResult();

    public abstract void InitDecoder(CSetting cSetting);
}
