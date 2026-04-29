package com.umeng.socialize.p459a;

import java.lang.ref.WeakReference;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.a.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31343j {

    /* renamed from: a */
    private static WeakReference<Future<?>> f120575a;

    /* renamed from: b */
    private static WeakReference<Future<?>> f120576b;

    /* renamed from: a */
    public static void m127008a() {
        Future<?> future;
        WeakReference<Future<?>> weakReference = f120575a;
        if (weakReference == null || (future = weakReference.get()) == null || future.isDone() || future.isCancelled()) {
            f120575a = new WeakReference<>(C31345l.m127011a(new RunnableC31341h()));
        }
    }

    /* renamed from: a */
    public static void m127009a(JSONObject jSONObject) {
        Future<?> future;
        WeakReference<Future<?>> weakReference = f120576b;
        if (weakReference == null || (future = weakReference.get()) == null || future.isDone() || future.isCancelled()) {
            f120576b = new WeakReference<>(C31345l.m127011a(new RunnableC31342i(jSONObject)));
        }
    }
}
