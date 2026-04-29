package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.content.AsyncTaskLoader;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37773j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceLoader extends AsyncTaskLoader<List<Resource>> {

    /* renamed from: a */
    public Context f79030a;

    /* renamed from: b */
    public Bundle f79031b;

    /* renamed from: b */
    public final boolean m84793b(Resource parentFolder, List<String> supportsExpName) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(parentFolder);
        boolean zM83144d = false;
        while (arrayDeque.size() != 0) {
            Resource resource = (Resource) arrayDeque.poll();
            if (resource.getSubResource() != null && !resource.getSubResource().isEmpty()) {
                for (Resource resource2 : resource.getSubResource()) {
                    if (!C26117w.m106852d(resource2.getCataid(), "100000017")) {
                        zM83144d = C21081a0.m83144d(resource2, supportsExpName);
                        if (zM83144d) {
                            break;
                        }
                    } else {
                        arrayDeque.add(resource2);
                    }
                }
                if (zM83144d) {
                    break;
                }
            }
        }
        return zM83144d;
    }

    /* renamed from: c */
    public final void m84794c(Resource folder, List<String> supportsExpName) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(folder);
        while (arrayDeque.size() != 0) {
            Resource resource = (Resource) arrayDeque.poll();
            if (m84793b(resource, supportsExpName)) {
                List<Resource> subResource = resource.getSubResource();
                if (subResource != null) {
                    for (Resource resource2 : subResource) {
                        if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                            arrayDeque.add(resource2);
                        }
                    }
                }
            } else {
                Resource parent = resource.getParent();
                if (parent == null) {
                    resource.setSubResource(new ArrayList());
                } else {
                    Iterator<Resource> it = parent.getSubResource().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Resource next = it.next();
                            if (C26117w.m106852d(next.getCataid(), resource.getCataid()) && C26117w.m106852d(next.getKey(), resource.getKey())) {
                                it.remove();
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public List<Resource> loadInBackground() {
        long j11 = this.f79031b.getLong("folderId");
        boolean z11 = this.f79031b.getBoolean(ResourceSelectorFragment.f79090a0);
        List<String> stringArrayList = this.f79031b.getStringArrayList(ResourceSelectorFragment.f79086X);
        List<String> stringArrayList2 = this.f79031b.getStringArrayList(ResourceSelectorFragment.f79084W);
        if (!z11) {
            List<Resource> listM155417q = j11 == -2 ? C37773j.m155402w(this.f79030a).m155417q(AccountManager.m97946E().m97969F().getUid()) : C37773j.m155402w(this.f79030a).m155421u(AccountManager.m97946E().m97969F().getUid(), j11);
            ArrayList arrayList = new ArrayList();
            Iterator<Resource> it = listM155417q.iterator();
            while (it.hasNext()) {
                Resource next = it.next();
                if (next.getTopsign() == 1) {
                    arrayList.add(next);
                    it.remove();
                }
            }
            listM155417q.addAll(0, arrayList);
            arrayList.clear();
            return listM155417q;
        }
        List<Resource> listM155417q2 = C37773j.m155402w(this.f79030a).m155417q(AccountManager.m97946E().m97969F().getUid());
        ArrayList arrayList2 = new ArrayList();
        Iterator<Resource> it2 = listM155417q2.iterator();
        while (it2.hasNext()) {
            Resource next2 = it2.next();
            if (next2.getTopsign() == 1) {
                arrayList2.add(next2);
                it2.remove();
            }
        }
        listM155417q2.addAll(0, arrayList2);
        arrayList2.clear();
        Resource resourceM83142b = C21081a0.m83142b();
        m84792a(resourceM83142b, listM155417q2, stringArrayList2, stringArrayList);
        m84794c(resourceM83142b, stringArrayList);
        return resourceM83142b.getSubResource();
    }

    public ResourceLoader(Context context, Bundle args) {
        super(context);
        this.f79030a = context.getApplicationContext();
        this.f79031b = args;
    }

    /* renamed from: a */
    public final void m84792a(Resource parent, List<Resource> resourceList, List<String> supports, List<String> supportsExpName) {
        long cfid = C21081a0.m83141a(parent).getCfid();
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = resourceList.iterator();
        while (it.hasNext()) {
            Resource next = it.next();
            if (next.getCfid() == cfid) {
                boolean zM83143c = C21081a0.m83143c(next.getCataid(), supports);
                if (C26117w.m106852d(next.getCataid(), "100000019") && zM83143c) {
                    zM83143c = C21081a0.m83144d(next, supportsExpName);
                }
                if (zM83143c) {
                    next.setParent(parent);
                    arrayList.add(next);
                }
                it.remove();
            }
        }
        parent.setSubResource(arrayList);
        for (Resource resource : arrayList) {
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                m84792a(resource, resourceList, supports, supportsExpName);
            }
        }
    }

    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        forceLoad();
    }
}
