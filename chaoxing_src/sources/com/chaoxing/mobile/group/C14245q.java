package com.chaoxing.mobile.group;

import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.group.dao.C14147i;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.study.account.AccountManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p010a9.C0112b;
import tg.C40282a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14245q {

    /* renamed from: c */
    public static C14245q f49140c;

    /* renamed from: a */
    public Context f49141a;

    /* renamed from: b */
    public int f49142b = 0;

    /* renamed from: a */
    public synchronized void m55011a(List<Group> groupList) {
        try {
            this.f49142b = 0;
            if (groupList == null) {
                return;
            }
            for (Group group : groupList) {
                if (group.getSource() == 0) {
                    this.f49142b += group.getGroupUnReadMsgCount();
                }
            }
            Intent intent = new Intent(C0112b.m560a() + "GroupHasUnreadMsg");
            intent.putExtra("unreadMsgCount", this.f49142b);
            this.f49141a.sendBroadcast(intent);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public synchronized void m55012b(List<Group> groupList, List<GroupFolder> folders) {
        try {
            this.f49142b = 0;
            if (groupList == null) {
                return;
            }
            for (Group group : groupList) {
                if (group.getSource() == 0) {
                    this.f49142b += group.getGroupUnReadMsgCount();
                }
            }
            Iterator<GroupFolder> it = folders.iterator();
            while (it.hasNext()) {
                this.f49142b += it.next().getUnReadMsgCount();
            }
            Intent intent = new Intent(C0112b.m560a() + "GroupHasUnreadMsg");
            intent.putExtra("unreadMsgCount", this.f49142b);
            this.f49141a.sendBroadcast(intent);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public void m55013c(List<Group> list) {
        m55014d(list, null);
    }

    /* renamed from: e */
    public static synchronized C14245q m55010e(Context context) {
        try {
            if (f49140c == null) {
                f49140c = new C14245q(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f49140c;
    }

    /* renamed from: d */
    public boolean m55014d(List<Group> list, List<GroupFolder> groupFolders) {
        ArrayList<Group> arrayList = new ArrayList();
        arrayList.addAll(list);
        Iterator<GroupFolder> it = groupFolders.iterator();
        while (it.hasNext()) {
            Iterator<Group> it2 = it.next().getList().iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
        boolean z11 = false;
        if (list != null && !arrayList.isEmpty()) {
            long jM163626c = C40282a.m163626c(this.f49141a, C40282a.f146752c);
            if (jM163626c <= 0) {
                jM163626c = System.currentTimeMillis();
                C40282a.m163631h(this.f49141a, C40282a.f146752c, jM163626c);
            }
            for (Group group : arrayList) {
                if (group.getSource() == 0 && group.getLastUpdateTime() > jM163626c) {
                    GroupUnreadMessage groupUnreadMessageM54431k = C14147i.m54424l(this.f49141a, AccountManager.m97946E().m97969F().getUid()).m54431k(group.getBbsid());
                    if (groupUnreadMessageM54431k != null) {
                        if (!groupUnreadMessageM54431k.isCancelUnreadMsgRemind() && groupUnreadMessageM54431k.getLastUpdateTime() < group.getLastUpdateTime() && (group.getLastTopic() == null || !AccountManager.m97946E().m97969F().getUid().equals(group.getLastTopic().getLastUpdateUid()))) {
                            group.setGroupUnReadMsgCount(1);
                            m55016g(groupFolders, group.getFolderId());
                            z11 = true;
                        }
                    } else if (group.getCreateTime() < group.getLastUpdateTime() && group.getLastTopic() != null && !AccountManager.m97946E().m97969F().getUid().equals(group.getLastTopic().getLastUpdateUid())) {
                        group.setGroupUnReadMsgCount(1);
                        m55016g(groupFolders, group.getFolderId());
                        z11 = true;
                    }
                }
            }
        }
        return z11;
    }

    /* renamed from: f */
    public int m55015f() {
        return this.f49142b;
    }

    /* renamed from: g */
    public final void m55016g(List<GroupFolder> groupFolders, long folderId) {
        if (groupFolders != null) {
            for (GroupFolder groupFolder : groupFolders) {
                if (groupFolder.getId() == folderId) {
                    groupFolder.setUnReadMsgCount(groupFolder.getUnReadMsgCount() + 1);
                }
            }
        }
    }

    /* renamed from: h */
    public void m55017h(int unreadMsgCount) {
        this.f49142b = unreadMsgCount;
    }

    public C14245q(Context context) {
        this.f49141a = context;
    }
}
