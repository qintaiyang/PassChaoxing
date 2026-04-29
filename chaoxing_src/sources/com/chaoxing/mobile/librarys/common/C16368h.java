package com.chaoxing.mobile.librarys.common;

import android.content.Intent;
import android.text.TextUtils;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import java.util.ArrayList;
import p990uj.InterfaceC40525h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16368h implements InterfaceC40525h {
    @Override // p990uj.InterfaceC40525h
    /* renamed from: a */
    public Object mo63281a(Intent data) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        String stringExtra = data.getStringExtra("_note_data_holder_id");
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
            arrayList.addAll(selectNoteData);
        }
        return arrayList;
    }

    @Override // p990uj.InterfaceC40525h
    public void remove(String id2) {
    }
}
