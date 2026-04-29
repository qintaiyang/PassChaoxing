package com.chaoxing.mobile.chat.widget.textview;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.study.account.AccountManager;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.textview.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10245a {

    /* renamed from: b */
    public static volatile C10245a f34688b;

    /* renamed from: a */
    public final Map<Object, List<Class<?>>> f34689a = new HashMap();

    /* renamed from: c */
    public synchronized boolean m39089c(Object subscriber) {
        if (EventBus.getDefault().isRegistered(subscriber)) {
            return true;
        }
        return this.f34689a.containsKey(subscriber);
    }

    /* renamed from: e */
    public synchronized void m39091e() {
        try {
            Iterator<Object> it = this.f34689a.keySet().iterator();
            while (it.hasNext()) {
                EventBus.getDefault().unregister(it.next());
            }
            this.f34689a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: f */
    public synchronized void m39092f(Object subscriber) {
        if (this.f34689a.containsKey(subscriber)) {
            EventBus.getDefault().unregister(subscriber);
            this.f34689a.remove(subscriber);
        }
    }

    /* renamed from: b */
    public static C10245a m39087b() {
        if (f34688b == null) {
            synchronized (C10245a.class) {
                try {
                    if (f34688b == null) {
                        f34688b = new C10245a();
                    }
                } finally {
                }
            }
        }
        return f34688b;
    }

    /* renamed from: a */
    public void m39088a(Object event) {
        EventBus.getDefault().post(event);
    }

    /* renamed from: d */
    public void m39090d(Object subscriber, Class eventClass) {
        try {
            EventBus.getDefault().register(subscriber);
            List<Class<?>> arrayList = this.f34689a.get(subscriber);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f34689a.put(subscriber, arrayList);
            }
            arrayList.add(eventClass);
        } catch (Throwable th2) {
            C6335d.m22919d().m23008u().mo22954v("registerEventBus e" + th2.toString());
            String puid = AccountManager.m97946E().m97969F().getPuid();
            MobclickAgent.reportError(C8104e.m30969l().m30979m(), new Throwable(puid + "_" + th2.getMessage(), th2.getCause()));
        }
    }
}
