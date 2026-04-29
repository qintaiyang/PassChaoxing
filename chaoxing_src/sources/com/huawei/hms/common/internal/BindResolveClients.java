package com.huawei.hms.common.internal;

import java.util.ArrayList;
import java.util.ListIterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BindResolveClients {

    /* renamed from: b */
    private static final Object f102811b = new Object();

    /* renamed from: a */
    private ArrayList<ResolveClientBean> f102812a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.common.internal.BindResolveClients$b */
    public static class C27297b {

        /* renamed from: a */
        private static final BindResolveClients f102813a = new BindResolveClients();
    }

    private BindResolveClients() {
        this.f102812a = new ArrayList<>();
    }

    public boolean isClientRegistered(ResolveClientBean resolveClientBean) {
        boolean zContains;
        synchronized (f102811b) {
            zContains = this.f102812a.contains(resolveClientBean);
        }
        return zContains;
    }

    public void notifyClientReconnect() {
        synchronized (f102811b) {
            try {
                ListIterator<ResolveClientBean> listIterator = this.f102812a.listIterator();
                while (listIterator.hasNext()) {
                    listIterator.next().clientReconnect();
                }
                this.f102812a.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void register(ResolveClientBean resolveClientBean) {
        if (resolveClientBean == null) {
            return;
        }
        synchronized (f102811b) {
            try {
                if (!this.f102812a.contains(resolveClientBean)) {
                    this.f102812a.add(resolveClientBean);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void unRegister(ResolveClientBean resolveClientBean) {
        if (resolveClientBean == null) {
            return;
        }
        synchronized (f102811b) {
            try {
                if (this.f102812a.contains(resolveClientBean)) {
                    ListIterator<ResolveClientBean> listIterator = this.f102812a.listIterator();
                    while (true) {
                        if (!listIterator.hasNext()) {
                            break;
                        } else if (resolveClientBean.equals(listIterator.next())) {
                            listIterator.remove();
                            break;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void unRegisterAll() {
        synchronized (f102811b) {
            this.f102812a.clear();
        }
    }

    public static BindResolveClients getInstance() {
        return C27297b.f102813a;
    }
}
