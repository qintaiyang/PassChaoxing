package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import com.xiaomi.push.C32097j;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32181d {

    /* renamed from: a */
    private static List<a> f124120a = new CopyOnWriteArrayList();

    /* renamed from: a */
    public static void m130959a(Context context, StatusBarNotification statusBarNotification, int i11) {
        if (!C32097j.m130562a(context) || i11 <= 0 || statusBarNotification == null) {
            return;
        }
        m130960a(new a(statusBarNotification.getKey(), SystemClock.elapsedRealtime(), i11, C32153ag.m130801a(statusBarNotification.getNotification())));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.d$a */
    public static class a {

        /* renamed from: a */
        public final int f124121a;

        /* renamed from: a */
        public final long f124122a;

        /* renamed from: a */
        public final String f124123a;

        /* renamed from: a */
        public final Notification.Action[] f124124a;

        public a(String str, long j11, int i11, Notification.Action[] actionArr) {
            this.f124123a = str;
            this.f124122a = j11;
            this.f124121a = i11;
            this.f124124a = actionArr;
        }
    }

    /* renamed from: a */
    private static void m130960a(a aVar) {
        f124120a.add(aVar);
        m130958a();
    }

    /* renamed from: a */
    private static void m130958a() {
        for (int size = f124120a.size() - 1; size >= 0; size--) {
            a aVar = f124120a.get(size);
            if (SystemClock.elapsedRealtime() - aVar.f124122a > 5000) {
                f124120a.remove(aVar);
            }
        }
        if (f124120a.size() > 10) {
            f124120a.remove(0);
        }
    }
}
