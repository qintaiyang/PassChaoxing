package com.chaoxing.mobile.note.util;

import android.content.Context;
import com.chaoxing.mobile.note.EditRecord;
import com.chaoxing.mobile.note.dao.C17332d;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18588f {
    /* renamed from: a */
    public static EditRecord m73073a(Context context, int type) {
        EditRecord editRecord;
        if (C22775j0.m91363b(context, "sp_new_dynamic_note_book")) {
            String strM91367f = C22775j0.m91367f(context, "sp_new_dynamic_note_book", "");
            editRecord = new EditRecord();
            editRecord.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
            editRecord.setCid(strM91367f);
            editRecord.setType(1);
            C17332d.m67146k(context).m67154o(editRecord);
            C22775j0.m91372k(context, "sp_new_dynamic_note_book");
        } else {
            editRecord = null;
        }
        EditRecord editRecordM67151j = C17332d.m67146k(context).m67151j(type);
        return editRecordM67151j != null ? editRecordM67151j : editRecord;
    }
}
