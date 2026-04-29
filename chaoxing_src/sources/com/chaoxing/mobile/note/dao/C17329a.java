package com.chaoxing.mobile.note.dao;

import android.content.Context;
import android.database.SQLException;
import android.text.TextUtils;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.dao.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17329a {
    /* renamed from: h */
    public NoteBook m67115h(Context context, NoteBook mNoteBook) {
        NoteBook noteBook = null;
        boolean z11 = true;
        while (z11) {
            if (!TextUtils.isEmpty(mNoteBook.getPcid())) {
                NoteBook noteBookM67176C = C17334f.m67173u(context).m67176C(mNoteBook.getPcid());
                if (noteBookM67176C != null && noteBookM67176C.getCategory() == 5) {
                    noteBook = noteBookM67176C;
                } else if (noteBookM67176C != null && noteBookM67176C.getCategory() == 6) {
                    mNoteBook = noteBookM67176C;
                }
            }
            z11 = false;
        }
        return noteBook;
    }

    /* renamed from: a */
    public void m67108a(Context context, Group group) {
        if (group == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(group);
        m67109b(context, arrayList);
    }

    /* renamed from: b */
    public void m67109b(Context context, List<Group> groups) {
        if (context == null || groups == null || groups.isEmpty()) {
            return;
        }
        try {
            String uid = AccountManager.m97946E().m97969F().getUid();
            for (Group group : groups) {
                ForwardHistory forwardHistory = new ForwardHistory();
                forwardHistory.setUserId(uid);
                forwardHistory.setTargetType(1);
                forwardHistory.setId(group.getId());
                forwardHistory.setJson(C41243d.m166798a().m107913D(group));
                forwardHistory.setUpdateTime(System.currentTimeMillis());
                m67110c(context, forwardHistory);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public final void m67110c(Context context, ForwardHistory history) throws SQLException {
        C17330b c17330b = new C17330b(context);
        ForwardHistory forwardHistoryM67129g = c17330b.m67129g(history.getUserId(), history.getId(), history.getTargetType());
        if (forwardHistoryM67129g != null) {
            history.setTopSign(forwardHistoryM67129g.getTopSign());
            if (forwardHistoryM67129g.getTopSign() == 0) {
                history.setOrderNumber(c17330b.m67133k(history.getUserId()));
            } else {
                history.setOrderNumber(forwardHistoryM67129g.getOrderNumber());
            }
        } else {
            history.setTopSign(0);
            history.setOrderNumber(c17330b.m67133k(history.getUserId()));
        }
        if (forwardHistoryM67129g != null) {
            c17330b.m67124b(forwardHistoryM67129g.getUserId(), forwardHistoryM67129g.getId(), forwardHistoryM67129g.getTargetType());
        }
        c17330b.m67124b(history.getUserId(), history.getId(), history.getTargetType());
        c17330b.m67134l(history);
        m67113f(context, history.getUserId(), 20);
    }

    /* renamed from: d */
    public void m67111d(Context context, NoteBook noteBook) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(noteBook);
        m67112e(context, arrayList);
    }

    /* renamed from: f */
    public final void m67113f(Context context, String userId, int maxCount) throws SQLException {
        new C17330b(context).m67123a(userId, maxCount);
    }

    /* renamed from: g */
    public void m67114g(Context context, Account user, ForwardHistory history) {
        new C17330b(context).m67124b(user.getUid(), history.getId(), history.getTargetType());
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0236 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0177 A[PHI: r6
  0x0177: PHI (r6v8 int) = (r6v4 int), (r6v4 int), (r6v6 int), (r6v4 int) binds: [B:112:0x0219, B:101:0x01ea, B:80:0x018c, B:74:0x0175] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017d  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m67119l(Context context) {
        ForwardHistory forwardHistory;
        NoteBook noteBookM67115h;
        NoteBook noteBookM67115h2;
        List<ForwardHistory> listM67117j = m67117j(context, 2, 0);
        if (listM67117j == null || listM67117j.isEmpty()) {
            return;
        }
        C15932u c15932u = new C15932u();
        int i11 = 0;
        while (i11 < listM67117j.size()) {
            ForwardHistory forwardHistory2 = listM67117j.get(i11);
            if (forwardHistory2 != null && forwardHistory2.getTargetType() == 2) {
                if (forwardHistory2.getNoteBook() == null) {
                    forwardHistory2.setNoteBook((NoteBook) C41243d.m166798a().m107935r(forwardHistory2.getJson(), NoteBook.class));
                }
                NoteBook noteBook = forwardHistory2.getNoteBook();
                if (noteBook != null && !C26117w.m106867s(noteBook.getCid())) {
                    NoteBook noteBookM67176C = C17334f.m67173u(context).m67176C(noteBook.getCid());
                    if (noteBookM67176C != null) {
                        if (noteBookM67176C.equals(noteBook)) {
                            if (noteBookM67176C.getCategory() == 6 && noteBookM67176C.getParent() == null && (noteBookM67115h2 = m67115h(context, noteBookM67176C)) != null) {
                                noteBookM67176C.setParent(noteBookM67115h2);
                                forwardHistory2.setNoteBook(noteBookM67176C);
                                forwardHistory2.setJson(C41243d.m166798a().m107913D(noteBookM67176C));
                                m67122o(context, forwardHistory2);
                                c15932u.m61554v(context, forwardHistory2);
                            }
                            if (noteBook != null) {
                            }
                        } else {
                            if (noteBookM67176C.getCategory() == 6 && (noteBookM67115h = m67115h(context, noteBookM67176C)) != null) {
                                noteBookM67176C.setParent(noteBookM67115h);
                            }
                            forwardHistory2.setNoteBook(noteBookM67176C);
                            forwardHistory2.setJson(C41243d.m166798a().m107913D(noteBookM67176C));
                            m67122o(context, forwardHistory2);
                            c15932u.m61554v(context, forwardHistory2);
                        }
                        noteBook = noteBookM67176C;
                        if (noteBook != null) {
                        }
                    } else {
                        c15932u.m61550r(context, forwardHistory2);
                        m67120m(context, forwardHistory2);
                        listM67117j.remove(i11);
                        i11--;
                    }
                } else if (noteBook != null && ((noteBook.getParent() != null && noteBook.getParent().getCategory() == 5) || noteBook.getCategory() == 5)) {
                    int i12 = 0;
                    while (i12 < listM67117j.size()) {
                        if (i11 != i12 && (forwardHistory = listM67117j.get(i12)) != null && forwardHistory.getTargetType() == 2) {
                            if (forwardHistory2.getNoteBook() == null) {
                                forwardHistory2.setNoteBook((NoteBook) C41243d.m166798a().m107935r(forwardHistory2.getJson(), NoteBook.class));
                            }
                            NoteBook noteBook2 = forwardHistory.getNoteBook();
                            if (noteBook2 != null) {
                                if (noteBook2.getParent() == null || noteBook2.getParent().getCategory() != 5) {
                                    if (noteBook2.getCategory() == 5) {
                                        if (noteBook.getParent() != null && noteBook.getParent().getCategory() == 5 && C26117w.m106852d(noteBook.getParent().getCid(), noteBook2.getCid())) {
                                            listM67117j.remove(i12);
                                            c15932u.m61550r(context, forwardHistory);
                                            m67120m(context, forwardHistory);
                                            if (i11 >= i12) {
                                                if (i11 > i12) {
                                                }
                                            }
                                        } else if (noteBook.getCategory() == 5 && C26117w.m106852d(noteBook.getCid(), noteBook2.getCid())) {
                                            if (forwardHistory2.getUpdateTime() >= forwardHistory.getUpdateTime()) {
                                                listM67117j.remove(i12);
                                                c15932u.m61550r(context, forwardHistory);
                                                m67120m(context, forwardHistory);
                                                if (i11 < i12) {
                                                    i12--;
                                                } else if (i11 > i12) {
                                                    i11--;
                                                }
                                            } else {
                                                listM67117j.remove(i11);
                                                c15932u.m61550r(context, forwardHistory2);
                                                m67120m(context, forwardHistory2);
                                                if (i11 >= i12) {
                                                    if (i11 > i12) {
                                                    }
                                                }
                                                i11--;
                                                i12--;
                                            }
                                        }
                                    }
                                } else if (noteBook.getParent() != null && noteBook.getParent().getCategory() == 5 && C26117w.m106852d(noteBook.getParent().getCid(), noteBook2.getParent().getCid())) {
                                    if (forwardHistory2.getUpdateTime() >= forwardHistory.getUpdateTime()) {
                                        listM67117j.remove(i12);
                                        c15932u.m61550r(context, forwardHistory);
                                        m67120m(context, forwardHistory);
                                        if (i11 >= i12) {
                                            if (i11 > i12) {
                                            }
                                        }
                                    } else {
                                        listM67117j.remove(i11);
                                        c15932u.m61550r(context, forwardHistory2);
                                        m67120m(context, forwardHistory2);
                                        if (i11 >= i12) {
                                            if (i11 > i12) {
                                            }
                                        }
                                        i11--;
                                        i12--;
                                    }
                                } else if (noteBook.getCategory() == 5 && C26117w.m106852d(noteBook.getCid(), noteBook2.getParent().getCid())) {
                                    listM67117j.remove(i11);
                                    c15932u.m61550r(context, forwardHistory2);
                                    m67120m(context, forwardHistory2);
                                    if (i11 >= i12) {
                                        if (i11 > i12) {
                                        }
                                    }
                                    i11--;
                                    i12--;
                                }
                            }
                        }
                        i12++;
                    }
                }
            }
            i11++;
        }
    }

    /* renamed from: m */
    public int m67120m(Context context, ForwardHistory history) {
        return new C17330b(context).m67124b(history.getUserId(), history.getId(), history.getTargetType());
    }

    /* renamed from: n */
    public int m67121n(Context context, String userId, String id2, int type) {
        return new C17330b(context).m67124b(userId, id2, type);
    }

    /* renamed from: o */
    public void m67122o(Context context, ForwardHistory history) {
        C17330b c17330b = new C17330b(context);
        c17330b.m67124b(history.getUserId(), history.getId(), history.getTargetType());
        c17330b.m67134l(history);
    }

    /* renamed from: e */
    public void m67112e(Context context, List<NoteBook> notebookList) throws SQLException {
        String uid = AccountManager.m97946E().m97969F().getUid();
        for (NoteBook noteBook : notebookList) {
            ForwardHistory forwardHistory = new ForwardHistory();
            forwardHistory.setUserId(uid);
            forwardHistory.setTargetType(2);
            forwardHistory.setId(noteBook.getCid());
            forwardHistory.setJson(C41243d.m166798a().m107913D(noteBook));
            forwardHistory.setUpdateTime(System.currentTimeMillis());
            m67110c(context, forwardHistory);
        }
    }

    /* renamed from: i */
    public List<ForwardHistory> m67116i(Context context) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        C17330b c17330b = new C17330b(context);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c17330b.m67130h(uid, 1, 0));
        arrayList.addAll(c17330b.m67130h(uid, 0, 5));
        return arrayList;
    }

    /* renamed from: j */
    public List<ForwardHistory> m67117j(Context context, int type, int limit) {
        return new C17330b(context).m67127e(AccountManager.m97946E().m97969F().getUid(), type, limit);
    }

    /* renamed from: k */
    public List<ForwardHistory> m67118k(Context context, int[] types, int limit) {
        return new C17330b(context).m67128f(AccountManager.m97946E().m97969F().getUid(), types, limit);
    }
}
