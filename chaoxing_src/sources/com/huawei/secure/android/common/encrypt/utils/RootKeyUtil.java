package com.huawei.secure.android.common.encrypt.utils;

import android.annotation.SuppressLint;
import android.os.Build;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RootKeyUtil {

    /* renamed from: b */
    private static final String f105284b = "RootKeyUtil";

    /* renamed from: a */
    private byte[] f105285a = null;

    /* renamed from: a */
    private void m112700a(String str, String str2, String str3, String str4) {
        m112701a(str, str2, str3, HexUtil.hexStr2ByteArray(str4));
    }

    public static RootKeyUtil newInstance(String str, String str2, String str3, String str4) {
        RootKeyUtil rootKeyUtil = new RootKeyUtil();
        rootKeyUtil.m112700a(str, str2, str3, str4);
        return rootKeyUtil;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private void m112701a(String str, String str2, String str3, byte[] bArr) {
        if (Build.VERSION.SDK_INT < 26) {
            C27868b.m112718c(f105284b, "initRootKey: sha1");
            this.f105285a = BaseKeyUtil.exportRootKey(str, str2, str3, bArr, false);
        } else {
            C27868b.m112718c(f105284b, "initRootKey: sha256");
            this.f105285a = BaseKeyUtil.exportRootKey(str, str2, str3, bArr, true);
        }
    }

    public byte[] getRootKey() {
        return (byte[]) this.f105285a.clone();
    }

    public String getRootKeyHex() {
        return HexUtil.byteArray2HexStr(this.f105285a);
    }

    private RootKeyUtil() {
    }

    public static RootKeyUtil newInstance(String str, String str2, String str3, byte[] bArr) {
        RootKeyUtil rootKeyUtil = new RootKeyUtil();
        rootKeyUtil.m112701a(str, str2, str3, bArr);
        return rootKeyUtil;
    }
}
