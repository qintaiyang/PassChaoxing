package com.chaoxing.mobile.resource.persistence;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.bean.SortResource;
import com.chaoxing.study.account.AccountManager;
import java.util.ArrayList;
import java.util.List;
import ml.C37773j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.persistence.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21240f {

    /* renamed from: b */
    public static volatile C21240f f78132b;

    /* renamed from: a */
    public Context f78133a = C8104e.m30969l().m30979m();

    /* renamed from: h */
    public static C21240f m83875h() {
        if (f78132b == null) {
            synchronized (C21240f.class) {
                try {
                    if (f78132b == null) {
                        f78132b = new C21240f();
                    }
                } finally {
                }
            }
        }
        return f78132b;
    }

    /* renamed from: d */
    public boolean m83876d(Resource folder) {
        if (folder == null) {
            return false;
        }
        folder.setOwner(AccountManager.m97946E().m97969F().getUid());
        folder.setUnitId(AccountManager.m97946E().m97969F().getFid());
        folder.setOrder(C37773j.m155402w(this.f78133a).m155423x());
        return C37773j.m155402w(this.f78133a).m155407g(folder);
    }

    /* renamed from: e */
    public LiveData<Boolean> m83877e(final Resource folder) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        if (folder != null) {
            new Thread(new Runnable() { // from class: com.chaoxing.mobile.resource.persistence.c
                @Override // java.lang.Runnable
                public final void run() {
                    mutableLiveData.postValue(Boolean.valueOf(this.f78122a.m83876d(folder)));
                }
            }).start();
            return mutableLiveData;
        }
        mutableLiveData.postValue(Boolean.FALSE);
        return mutableLiveData;
    }

    /* renamed from: f */
    public LiveData<Boolean> m83878f(final Resource newFolder, final String editFolderKey) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        if (newFolder != null) {
            new Thread(new Runnable() { // from class: com.chaoxing.mobile.resource.persistence.e
                @Override // java.lang.Runnable
                public final void run() {
                    mutableLiveData.postValue(Boolean.valueOf(this.f78128a.m83880i(newFolder, editFolderKey)));
                }
            }).start();
            return mutableLiveData;
        }
        mutableLiveData.postValue(Boolean.FALSE);
        return mutableLiveData;
    }

    /* renamed from: g */
    public LiveData<Boolean> m83879g(final List<SortResource> sortResourceList) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        if (sortResourceList != null) {
            new Thread(new Runnable() { // from class: com.chaoxing.mobile.resource.persistence.d
                @Override // java.lang.Runnable
                public final void run() {
                    mutableLiveData.postValue(Boolean.valueOf(this.f78125a.m83881j(sortResourceList)));
                }
            }).start();
            return mutableLiveData;
        }
        mutableLiveData.postValue(Boolean.FALSE);
        return mutableLiveData;
    }

    /* renamed from: i */
    public boolean m83880i(Resource newFolder, String editFolderKey) {
        if (newFolder == null) {
            return false;
        }
        newFolder.setOwner(AccountManager.m97946E().m97969F().getUid());
        newFolder.setUnitId(AccountManager.m97946E().m97969F().getFid());
        C37773j.m155402w(this.f78133a).m155425z(newFolder);
        Resource resourceM85251D = C21586v.m85231G(this.f78133a).m85251D("100000017", editFolderKey);
        if (resourceM85251D == null || ((FolderInfo) newFolder.getContents()).getShareType() == ((FolderInfo) resourceM85251D.getContents()).getShareType()) {
            return true;
        }
        C21586v.m85231G(this.f78133a).m85287p0(this.f78133a, resourceM85251D, ((FolderInfo) newFolder.getContents()).getShareType());
        return true;
    }

    /* renamed from: j */
    public boolean m83881j(List<SortResource> sortResourceList) {
        if (sortResourceList == null || sortResourceList.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (SortResource sortResource : sortResourceList) {
            Resource resource = new Resource();
            resource.setOwner(AccountManager.m97946E().m97969F().getUid());
            resource.setUnitId(AccountManager.m97946E().m97969F().getFid());
            resource.setCataid(sortResource.getCataid());
            resource.setKey(sortResource.getKey());
            resource.setOrder(sortResource.getNorder());
            arrayList.add(resource);
        }
        C37773j.m155402w(this.f78133a).m155404B(arrayList);
        return true;
    }
}
