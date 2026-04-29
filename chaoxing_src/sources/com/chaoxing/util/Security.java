package com.chaoxing.util;

import com.fort.andjni.JniLib;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Security {
    public Security() {
        JniLib.m107279cV(Security.class, this, Integer.valueOf(InterfaceC32369r.f125165Q0));
    }

    public native String BindingInfo(String strData, int nDid);

    public native String Decode(String strData, String strKey, int encType);

    public native byte[] DecodeData(byte[] bData, int nLength);

    public native String DecodeString(String strData, String strKey, int nEncType);

    public native String Encode(String strData, String strKey, int encType);

    public native String EncodeSSId(String strData);

    public native String MakeAuthCodeV1(String strData);

    public native String MakeAuthCodeV2(String strData);

    public native String UlibInfo(String strData, String strUserName, String strDid);

    static {
        System.loadLibrary("security8");
    }
}
