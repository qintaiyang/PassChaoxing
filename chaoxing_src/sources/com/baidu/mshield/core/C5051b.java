package com.baidu.mshield.core;

import com.baidu.mshield.utility.C5064a;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.core.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5051b {

    /* renamed from: a */
    public static String f14298a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* renamed from: a */
    public static byte[] m15359a() {
        try {
            char[] charArray = f14298a.toCharArray();
            char[] cArr = new char[16];
            for (int i11 = 0; i11 < 16; i11++) {
                cArr[i11] = charArray[new Random().nextInt(62)];
            }
            return new String(cArr).getBytes();
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return new byte[0];
        }
    }
}
