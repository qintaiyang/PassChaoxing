package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.database.SQLException;
import android.text.TextUtils;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.dao.C14139c;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17329a;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15932u {

    /* renamed from: a */
    public static final int f56673a = 30;

    /* renamed from: l */
    public NoteBook m61544l(Context context, NoteBook mNoteBook) {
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
    public void m61533a(Context context, CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
        ForwardHistory forwardHistory = new ForwardHistory();
        forwardHistory.setUserId(AccountManager.m97946E().m97969F().getUid());
        forwardHistory.setTargetType(6);
        forwardHistory.setId(chooseFolder.getResid());
        HashMap map = new HashMap();
        map.put("chooseFolder", chooseFolder);
        map.put("rootFolder", rootFolder);
        forwardHistory.setJson(C41243d.m166798a().m107913D(map));
        forwardHistory.setUpdateTime(System.currentTimeMillis());
        m61538f(context, forwardHistory);
    }

    /* renamed from: b */
    public void m61534b(Context context, List<Group> groups) {
        if (context == null || groups == null || groups.isEmpty()) {
            return;
        }
        try {
            String uid = AccountManager.m97946E().m97969F().getUid();
            for (Group group : groups) {
                ForwardHistory forwardHistory = new ForwardHistory();
                forwardHistory.setUserId(uid);
                forwardHistory.setTargetType(5);
                forwardHistory.setId(group.getId());
                forwardHistory.setJson(C41243d.m166798a().m107913D(group));
                forwardHistory.setUpdateTime(System.currentTimeMillis());
                m61538f(context, forwardHistory);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public void m61535c(Context context, Group group) {
        if (group == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(group);
        m61536d(context, arrayList);
    }

    /* renamed from: d */
    public void m61536d(Context context, List<Group> groups) {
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
                m61538f(context, forwardHistory);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: f */
    public final void m61538f(Context context, ForwardHistory history) throws SQLException {
        C14139c c14139c = new C14139c(context);
        ForwardHistory forwardHistoryM54361g = c14139c.m54361g(history.getUserId(), history.getId(), history.getTargetType());
        if (forwardHistoryM54361g != null) {
            history.setTopSign(forwardHistoryM54361g.getTopSign());
            if (forwardHistoryM54361g.getTopSign() == 0) {
                history.setOrderNumber(c14139c.m54365k(history.getUserId()));
            } else {
                history.setOrderNumber(forwardHistoryM54361g.getOrderNumber());
            }
        } else {
            history.setTopSign(0);
            history.setOrderNumber(c14139c.m54365k(history.getUserId()));
        }
        if (forwardHistoryM54361g != null) {
            c14139c.m54356b(forwardHistoryM54361g.getUserId(), forwardHistoryM54361g.getId(), forwardHistoryM54361g.getTargetType());
        }
        c14139c.m54356b(history.getUserId(), history.getId(), history.getTargetType());
        c14139c.m54366l(history);
        m61542j(context, history.getUserId(), 30);
    }

    /* renamed from: h */
    public void m61540h(Context context, NoteBook noteBook) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(noteBook);
        m61541i(context, arrayList);
    }

    /* renamed from: j */
    public final void m61542j(Context context, String userId, int maxCount) throws SQLException {
        new C14139c(context).m54355a(userId, maxCount);
    }

    /* renamed from: k */
    public void m61543k(Context context, Account user, ForwardHistory history) {
        new C14139c(context).m54356b(user.getUid(), history.getId(), history.getTargetType());
    }

    /* renamed from: p */
    public int m61548p(Context context, String id2) {
        return new C14139c(context).m54356b(AccountManager.m97946E().m97969F().getUid(), id2, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0236 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0177 A[PHI: r6
  0x0177: PHI (r6v8 int) = (r6v4 int), (r6v4 int), (r6v6 int), (r6v4 int) binds: [B:112:0x0219, B:101:0x01ea, B:80:0x018c, B:74:0x0175] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017d  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m61549q(Context context) {
        ForwardHistory forwardHistory;
        NoteBook noteBookM61544l;
        NoteBook noteBookM61544l2;
        List<ForwardHistory> listM61546n = m61546n(context, 2, 0);
        if (listM61546n == null || listM61546n.isEmpty()) {
            return;
        }
        C17329a c17329a = new C17329a();
        int i11 = 0;
        while (i11 < listM61546n.size()) {
            ForwardHistory forwardHistory2 = listM61546n.get(i11);
            if (forwardHistory2 != null && forwardHistory2.getTargetType() == 2) {
                if (forwardHistory2.getNoteBook() == null) {
                    forwardHistory2.setNoteBook((NoteBook) C41243d.m166798a().m107935r(forwardHistory2.getJson(), NoteBook.class));
                }
                NoteBook noteBook = forwardHistory2.getNoteBook();
                if (noteBook != null && !C26117w.m106867s(noteBook.getCid())) {
                    NoteBook noteBookM67176C = C17334f.m67173u(context).m67176C(noteBook.getCid());
                    if (noteBookM67176C != null) {
                        if (noteBookM67176C.equals(noteBook)) {
                            if (noteBookM67176C.getCategory() == 6 && noteBookM67176C.getParent() == null && (noteBookM61544l2 = m61544l(context, noteBookM67176C)) != null) {
                                noteBookM67176C.setParent(noteBookM61544l2);
                                forwardHistory2.setNoteBook(noteBookM67176C);
                                forwardHistory2.setJson(C41243d.m166798a().m107913D(noteBookM67176C));
                                c17329a.m67122o(context, forwardHistory2);
                                m61554v(context, forwardHistory2);
                            }
                            if (noteBook != null) {
                            }
                        } else {
                            if (noteBookM67176C.getCategory() == 6 && (noteBookM61544l = m61544l(context, noteBookM67176C)) != null) {
                                noteBookM67176C.setParent(noteBookM61544l);
                            }
                            forwardHistory2.setNoteBook(noteBookM67176C);
                            forwardHistory2.setJson(C41243d.m166798a().m107913D(noteBookM67176C));
                            c17329a.m67122o(context, forwardHistory2);
                            m61554v(context, forwardHistory2);
                        }
                        noteBook = noteBookM67176C;
                        if (noteBook != null) {
                        }
                    } else {
                        m61550r(context, forwardHistory2);
                        c17329a.m67120m(context, forwardHistory2);
                        listM61546n.remove(i11);
                        i11--;
                    }
                } else if (noteBook != null && ((noteBook.getParent() != null && noteBook.getParent().getCategory() == 5) || noteBook.getCategory() == 5)) {
                    int i12 = 0;
                    while (i12 < listM61546n.size()) {
                        if (i11 != i12 && (forwardHistory = listM61546n.get(i12)) != null && forwardHistory.getTargetType() == 2) {
                            if (forwardHistory2.getNoteBook() == null) {
                                forwardHistory2.setNoteBook((NoteBook) C41243d.m166798a().m107935r(forwardHistory2.getJson(), NoteBook.class));
                            }
                            NoteBook noteBook2 = forwardHistory.getNoteBook();
                            if (noteBook2 != null) {
                                if (noteBook2.getParent() == null || noteBook2.getParent().getCategory() != 5) {
                                    if (noteBook2.getCategory() == 5) {
                                        if (noteBook.getParent() != null && noteBook.getParent().getCategory() == 5 && C26117w.m106852d(noteBook.getParent().getCid(), noteBook2.getCid())) {
                                            listM61546n.remove(i12);
                                            m61550r(context, forwardHistory);
                                            c17329a.m67120m(context, forwardHistory);
                                            if (i11 >= i12) {
                                                if (i11 > i12) {
                                                }
                                            }
                                        } else if (noteBook.getCategory() == 5 && C26117w.m106852d(noteBook.getCid(), noteBook2.getCid())) {
                                            if (forwardHistory2.getUpdateTime() >= forwardHistory.getUpdateTime()) {
                                                listM61546n.remove(i12);
                                                m61550r(context, forwardHistory);
                                                c17329a.m67120m(context, forwardHistory);
                                                if (i11 < i12) {
                                                    i12--;
                                                } else if (i11 > i12) {
                                                    i11--;
                                                }
                                            } else {
                                                listM61546n.remove(i11);
                                                m61550r(context, forwardHistory2);
                                                c17329a.m67120m(context, forwardHistory2);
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
                                        listM61546n.remove(i12);
                                        m61550r(context, forwardHistory);
                                        c17329a.m67120m(context, forwardHistory);
                                        if (i11 >= i12) {
                                            if (i11 > i12) {
                                            }
                                        }
                                    } else {
                                        listM61546n.remove(i11);
                                        m61550r(context, forwardHistory2);
                                        c17329a.m67120m(context, forwardHistory2);
                                        if (i11 >= i12) {
                                            if (i11 > i12) {
                                            }
                                        }
                                        i11--;
                                        i12--;
                                    }
                                } else if (noteBook.getCategory() == 5 && C26117w.m106852d(noteBook.getCid(), noteBook2.getParent().getCid())) {
                                    listM61546n.remove(i11);
                                    m61550r(context, forwardHistory2);
                                    c17329a.m67120m(context, forwardHistory2);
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

    /* renamed from: r */
    public int m61550r(Context context, ForwardHistory history) {
        return new C14139c(context).m54356b(history.getUserId(), history.getId(), history.getTargetType());
    }

    /* renamed from: s */
    public int m61551s(Context context, String userId, String id2, int type) {
        return new C14139c(context).m54356b(userId, id2, type);
    }

    /* renamed from: u */
    public void m61553u(Context context, ForwardHistory history) {
        C14139c c14139c = new C14139c(context);
        ForwardHistory forwardHistoryM54361g = c14139c.m54361g(history.getUserId(), history.getId(), history.getTargetType());
        if (forwardHistoryM54361g == null) {
            return;
        }
        if (forwardHistoryM54361g.getTopSign() != 0) {
            history.setOrderNumber(c14139c.m54365k(history.getUserId()));
        } else if (history.getTopSign() == 1) {
            history.setOrderNumber(c14139c.m54364j(history.getUserId()));
        }
        c14139c.m54356b(forwardHistoryM54361g.getUserId(), forwardHistoryM54361g.getId(), forwardHistoryM54361g.getTargetType());
        c14139c.m54366l(history);
        c14139c.m54355a(history.getUserId(), 30);
    }

    /* renamed from: v */
    public void m61554v(Context context, ForwardHistory history) {
        C14139c c14139c = new C14139c(context);
        c14139c.m54356b(history.getUserId(), history.getId(), history.getTargetType());
        c14139c.m54366l(history);
    }

    /* renamed from: e */
    public void m61537e(Context context, ConversationInfo conversationInfo) {
        try {
            String uid = AccountManager.m97946E().m97969F().getUid();
            ForwardHistory forwardHistory = new ForwardHistory();
            forwardHistory.setUserId(uid);
            forwardHistory.setTargetType(3);
            forwardHistory.setId(conversationInfo.getId());
            forwardHistory.setJson(conversationInfo.toJsonStr());
            forwardHistory.setUpdateTime(System.currentTimeMillis());
            m61538f(context, forwardHistory);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g */
    public void m61539g(Context context, Resource resource) {
        try {
            String uid = AccountManager.m97946E().m97969F().getUid();
            ForwardHistory forwardHistory = new ForwardHistory();
            forwardHistory.setUserId(uid);
            forwardHistory.setTargetType(4);
            forwardHistory.setUpdateTime(System.currentTimeMillis());
            forwardHistory.setId(resource.getCataid() + "_" + resource.getKey());
            forwardHistory.setJson(C41243d.m166798a().m107913D(resource));
            m61538f(context, forwardHistory);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m61541i(Context context, List<NoteBook> notebookList) throws SQLException {
        String uid = AccountManager.m97946E().m97969F().getUid();
        for (NoteBook noteBook : notebookList) {
            ForwardHistory forwardHistory = new ForwardHistory();
            forwardHistory.setUserId(uid);
            forwardHistory.setTargetType(2);
            forwardHistory.setId(noteBook.getCid());
            forwardHistory.setJson(C41243d.m166798a().m107913D(noteBook));
            forwardHistory.setUpdateTime(System.currentTimeMillis());
            m61538f(context, forwardHistory);
        }
    }

    /* renamed from: m */
    public List<ForwardHistory> m61545m(Context context) {
        m61549q(context);
        String uid = AccountManager.m97946E().m97969F().getUid();
        C14139c c14139c = new C14139c(context);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c14139c.m54362h(uid, 1, 0));
        arrayList.addAll(c14139c.m54362h(uid, 0, 30));
        return arrayList;
    }

    /* renamed from: n */
    public List<ForwardHistory> m61546n(Context context, int type, int limit) {
        return new C14139c(context).m54359e(AccountManager.m97946E().m97969F().getUid(), type, limit);
    }

    /* renamed from: o */
    public List<ForwardHistory> m61547o(Context context, int[] types, int limit) {
        return new C14139c(context).m54360f(AccountManager.m97946E().m97969F().getUid(), types, limit);
    }

    /* renamed from: t */
    public void m61552t(Context context, ConversationInfo conversationInfo) {
        try {
            String uid = AccountManager.m97946E().m97969F().getUid();
            ForwardHistory forwardHistory = new ForwardHistory();
            forwardHistory.setUserId(uid);
            forwardHistory.setTargetType(3);
            forwardHistory.setId(conversationInfo.getId());
            forwardHistory.setJson(conversationInfo.toJsonStr());
            m61550r(context, forwardHistory);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
