package com.chaoxing.libspeechrecognizer;

import android.content.Context;
import com.iflytek.cloud.SpeechUtility;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libspeechrecognizer.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8179c {

    /* renamed from: a */
    public static volatile SpeechUtility f26622a;

    /* renamed from: a */
    public static SpeechUtility m31363a(Context context) {
        if (f26622a == null) {
            synchronized (C8179c.class) {
                try {
                    if (f26622a == null) {
                        f26622a = SpeechUtility.createUtility(context.getApplicationContext(), "appid=5c90818a");
                    }
                } finally {
                }
            }
        }
        return f26622a;
    }
}
