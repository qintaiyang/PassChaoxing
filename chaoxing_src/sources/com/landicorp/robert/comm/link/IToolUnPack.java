package com.landicorp.robert.comm.link;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface IToolUnPack {
    int AddPack(CommPackage commPackage);

    int AddPack(byte[] bArr);

    boolean IsUnPack();

    byte[] UnPackData();
}
