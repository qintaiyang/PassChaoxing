package com.chaoxing.mobile.note.util;

import android.content.Context;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17329a;
import com.chaoxing.study.account.AccountManager;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18596n {
    /* renamed from: a */
    public static List<ForwardHistory> m73182a(Context context) {
        C17329a c17329a = new C17329a();
        c17329a.m67119l(context);
        List<ForwardHistory> listM67118k = c17329a.m67118k(context, new int[]{2}, 8);
        if (listM67118k != null && !listM67118k.isEmpty()) {
            for (int size = listM67118k.size() - 1; size >= 0; size--) {
                ForwardHistory forwardHistory = listM67118k.get(size);
                m73183b(forwardHistory, context);
                if (forwardHistory.getTargetType() == 2) {
                    if (forwardHistory.getNoteBook() == null) {
                        c17329a.m67114g(context, AccountManager.m97946E().m97969F(), forwardHistory);
                        listM67118k.remove(size);
                    }
                } else if (forwardHistory.getTargetType() == 1 && forwardHistory.getGroup() == null) {
                    c17329a.m67114g(context, AccountManager.m97946E().m97969F(), forwardHistory);
                    listM67118k.remove(size);
                }
            }
        }
        return listM67118k;
    }

    /* renamed from: b */
    public static void m73183b(ForwardHistory history, Context context) {
        Group group;
        int targetType = history.getTargetType();
        if (targetType == 1) {
            if (history.getGroup() == null && (group = (Group) C41243d.m166798a().m107935r(history.getJson(), Group.class)) != null) {
                history.setGroup(group);
                return;
            }
            return;
        }
        if (targetType == 2 && history.getNoteBook() == null) {
            history.setNoteBook((NoteBook) C41243d.m166798a().m107935r(history.getJson(), NoteBook.class));
        }
    }
}
