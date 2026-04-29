package com.chaoxing.mobile.group.viewmodel;

import ai.C0150c;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.bean.CreatedGroupFolder;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Data1;
import com.fanzhou.loader.SimpleData;
import de.C32518b;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupFolderEditorViewModel extends AndroidViewModel {
    public GroupFolderEditorViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public LiveData<C32518b<Data1<CreatedGroupFolder>>> m61600a(String name, String pid) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(uid)) {
            uid = "";
        }
        if (C33960f.m137127c(pid)) {
            return C0150c.m761m().m767f(uid, puid, name);
        }
        return C0150c.m761m().m768g(uid, puid, name, pid);
    }

    /* renamed from: b */
    public LiveData<C32518b<SimpleData>> m61601b(String folderId, String name) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C0150c.m761m().m772k(puid, folderId, name);
    }
}
