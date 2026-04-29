package com.chaoxing.libspeechrecognizer;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libspeechrecognizer.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8184h {

    /* renamed from: a */
    public static final /* synthetic */ boolean f26625a = false;

    /* renamed from: a */
    public static void m31383a(File file, File file2) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        byte[] bArr = new byte[1024000];
        int i11 = 0;
        for (int i12 = fileInputStream.read(bArr); i12 != -1; i12 = fileInputStream.read(bArr)) {
            i11 += i12;
        }
        fileInputStream.close();
        C8187k c8187k = new C8187k();
        c8187k.f26629b = i11 + 36;
        c8187k.f26632e = 16;
        c8187k.f26638k = (short) 16;
        c8187k.f26634g = (short) 1;
        c8187k.f26633f = (short) 1;
        c8187k.f26635h = 16000;
        short s11 = (short) (16 / 8);
        c8187k.f26637j = s11;
        c8187k.f26636i = s11 * 16000;
        c8187k.f26640m = i11;
        byte[] bArrM31393d = c8187k.m31393d();
        fileOutputStream.write(bArrM31393d, 0, bArrM31393d.length);
        FileInputStream fileInputStream2 = new FileInputStream(file);
        for (int i13 = fileInputStream2.read(bArr); i13 != -1; i13 = fileInputStream2.read(bArr)) {
            fileOutputStream.write(bArr, 0, i13);
        }
        fileInputStream2.close();
        fileOutputStream.close();
    }
}
