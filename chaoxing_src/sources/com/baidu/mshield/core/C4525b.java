package com.baidu.mshield.core;

import com.baidu.mshield.utility.C4538a;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.core.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4525b {

    /* renamed from: a */
    public static String f12571a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* renamed from: a */
    public static byte[] m12078a() {
        try {
            char[] charArray = f12571a.toCharArray();
            char[] cArr = new char[16];
            for (int i9 = 0; i9 < 16; i9++) {
                cArr[i9] = charArray[new Random().nextInt(62)];
            }
            return new String(cArr).getBytes();
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return new byte[0];
        }
    }
}
