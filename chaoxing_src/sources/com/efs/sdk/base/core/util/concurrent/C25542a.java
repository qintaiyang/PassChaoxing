package com.efs.sdk.base.core.util.concurrent;

import android.os.HandlerThread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.util.concurrent.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25542a {

    /* renamed from: a */
    public static HandlerThread f97280a;

    static {
        HandlerThread handlerThread = new HandlerThread("efs-base", 10);
        f97280a = handlerThread;
        handlerThread.start();
    }
}
