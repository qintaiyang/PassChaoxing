package com.chaoxing.mobile.note.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.note.bean.TShareNoteDataList;
import de.C32518b;
import p548ek.C32827h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareNoteListViewModel extends AndroidViewModel {
    public ShareNoteListViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public LiveData<C32518b<TShareNoteDataList>> m73933a(String puid, String fpuid, String notebookCid, String friendsGroupId, String kw2, int contSize, int maxW, int page, int pageSize) {
        return C32827h.m133638a().m133639b(puid, fpuid, notebookCid, friendsGroupId, kw2, contSize, maxW, page, pageSize);
    }
}
