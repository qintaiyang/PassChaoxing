package com.umeng.message.proguard;

import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.api.UPushInAppMessageHandler;
import com.umeng.message.common.UPLog;
import java.io.File;
import java.util.Collections;
import java.util.LinkedList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31131j {

    /* renamed from: a */
    public final LinkedList f119985a = new LinkedList();

    /* renamed from: b */
    public transient boolean f119986b = true;

    /* renamed from: c */
    public ScheduledFuture f119987c;

    /* renamed from: a */
    public final void m126751a(C31252u c31252u) {
        synchronized (this.f119985a) {
            try {
                this.f119985a.addFirst(c31252u);
                if (this.f119985a.size() > 1) {
                    Collections.sort(this.f119985a, new C31109h());
                }
                int i11 = C31087f.f119887e.f119891d.f120042b;
                while (this.f119985a.size() > i11) {
                    C31252u c31252u2 = (C31252u) this.f119985a.removeLast();
                    try {
                        UPLog.m126627i("Pop", "add unShow msgId", c31252u2.f120253a.getMsgId());
                        UPushInAppMessageHandler uPushInAppMessageHandler = AbstractC31283w8.f120324a.f120335k;
                        if (uPushInAppMessageHandler != null) {
                            uPushInAppMessageHandler.onMessageIgnored(AbstractC31313z5.m126914a(), c31252u2.f120253a);
                        }
                    } catch (Throwable th2) {
                        UPLog.m126625e("Pop", th2);
                    }
                }
                m126754c();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* renamed from: b */
    public final boolean m126753b(C31252u c31252u) {
        boolean zRemove;
        synchronized (this.f119985a) {
            zRemove = this.f119985a.remove(c31252u);
        }
        if (zRemove) {
            m126754c();
        }
        return zRemove;
    }

    /* renamed from: c */
    public final void m126754c() {
        ScheduledFuture scheduledFuture = this.f119987c;
        if (scheduledFuture != null && !scheduledFuture.isDone() && !scheduledFuture.isCancelled()) {
            UPLog.m126627i("Pop", "cancel cache task", Boolean.valueOf(scheduledFuture.cancel(false)));
        }
        LinkedList linkedList = new LinkedList();
        synchronized (this.f119985a) {
            try {
                if (!this.f119985a.isEmpty()) {
                    linkedList.addAll(this.f119985a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f119986b = linkedList.isEmpty();
        UPLog.m126627i("Pop", "save task", Integer.valueOf(linkedList.size()));
        this.f119987c = AbstractC31173m8.m126782b(new RunnableC31120i(this, linkedList), 1L, TimeUnit.SECONDS);
    }

    /* renamed from: b */
    public final void m126752b() {
        LinkedList linkedList = (LinkedList) AbstractC31223r3.m126807a(new File(AbstractC31313z5.m126914a().getFilesDir(), "umeng_push_notify"));
        if (linkedList != null && !linkedList.isEmpty()) {
            synchronized (this.f119985a) {
                this.f119985a.clear();
                this.f119985a.addAll(linkedList);
            }
            this.f119986b = false;
        }
        if (this.f119986b) {
            return;
        }
        UPLog.m126627i("Pop", TrackLoadSettingsAtom.TYPE, linkedList);
    }

    /* renamed from: a */
    public final C31252u m126750a() {
        C31252u c31252u;
        UPushInAppMessageHandler uPushInAppMessageHandler;
        synchronized (this.f119985a) {
            boolean z11 = false;
            while (true) {
                if (this.f119985a.isEmpty()) {
                    c31252u = null;
                    break;
                }
                c31252u = (C31252u) this.f119985a.getFirst();
                if (!c31252u.m126828a() || ((uPushInAppMessageHandler = AbstractC31283w8.f120324a.f120335k) != null && uPushInAppMessageHandler.isOnlyShowLatestMessage() && c31252u.f120253a.getMsgTime() <= MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126874a("ia_latest_ts", -1L))) {
                    this.f119985a.remove(c31252u);
                    UPLog.m126627i("Pop", "get unShow msgId", c31252u.f120253a.getMsgId());
                    try {
                        UPushInAppMessageHandler uPushInAppMessageHandler2 = AbstractC31283w8.f120324a.f120335k;
                        if (uPushInAppMessageHandler2 != null) {
                            uPushInAppMessageHandler2.onMessageIgnored(AbstractC31313z5.m126914a(), c31252u.f120253a);
                        }
                    } catch (Throwable th2) {
                        UPLog.m126625e("Pop", th2);
                    }
                    z11 = true;
                }
            }
            if (z11) {
                m126754c();
            }
        }
        return c31252u;
    }
}
