package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.Closeable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25663i {
    /* renamed from: a */
    public static void m104982a(Closeable closeable) {
        try {
            closeable.close();
        } catch (Throwable unused) {
        }
    }
}
