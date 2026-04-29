package com.huawei.hms.adapter.sysobs;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class SystemManager {

    /* renamed from: a */
    private static SystemManager f102611a = new SystemManager();

    /* renamed from: b */
    private static final Object f102612b = new Object();

    /* renamed from: c */
    private static SystemNotifier f102613c = new C27250a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.adapter.sysobs.SystemManager$a */
    public class C27250a implements SystemNotifier {

        /* renamed from: a */
        private final List<SystemObserver> f102614a = new ArrayList();

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(Intent intent, String str) {
            synchronized (SystemManager.f102612b) {
                try {
                    Iterator<SystemObserver> it = this.f102614a.iterator();
                    while (it.hasNext()) {
                        if (it.next().onSolutionResult(intent, str)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void registerObserver(SystemObserver systemObserver) {
            if (systemObserver == null || this.f102614a.contains(systemObserver)) {
                return;
            }
            synchronized (SystemManager.f102612b) {
                this.f102614a.add(systemObserver);
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyNoticeObservers(int i11) {
            synchronized (SystemManager.f102612b) {
                try {
                    Iterator<SystemObserver> it = this.f102614a.iterator();
                    while (it.hasNext()) {
                        if (it.next().onNoticeResult(i11)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void unRegisterObserver(SystemObserver systemObserver) {
            synchronized (SystemManager.f102612b) {
                this.f102614a.remove(systemObserver);
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(int i11) {
            synchronized (SystemManager.f102612b) {
                try {
                    Iterator<SystemObserver> it = this.f102614a.iterator();
                    while (it.hasNext()) {
                        if (it.next().onUpdateResult(i11)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static SystemManager getInstance() {
        return f102611a;
    }

    public static SystemNotifier getSystemNotifier() {
        return f102613c;
    }

    public void notifyNoticeResult(int i11) {
        f102613c.notifyNoticeObservers(i11);
    }

    public void notifyResolutionResult(Intent intent, String str) {
        f102613c.notifyObservers(intent, str);
    }

    public void notifyUpdateResult(int i11) {
        f102613c.notifyObservers(i11);
    }

    private SystemManager() {
    }
}
