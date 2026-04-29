package com.chaoxing.mobile.group;

import android.content.Context;
import com.chaoxing.mobile.group.dao.C14152n;
import com.chaoxing.study.account.AccountManager;
import java.util.List;
import tg.C40282a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13673b0 {

    /* renamed from: b */
    public static C13673b0 f46910b;

    /* renamed from: a */
    public Context f46911a;

    /* renamed from: b */
    public static C13673b0 m52578b(Context context) {
        if (f46910b == null) {
            synchronized (C13673b0.class) {
                try {
                    if (f46910b == null) {
                        f46910b = new C13673b0(context);
                    }
                } finally {
                }
            }
        }
        return f46910b;
    }

    public C13673b0(Context context) {
        this.f46911a = context;
    }

    /* renamed from: a */
    public void m52579a(List<TopicFolder> list) throws InterruptedException {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (uid != null) {
            long jM163626c = C40282a.m163626c(this.f46911a, C40282a.f146753d);
            if (jM163626c <= 0) {
                jM163626c = System.currentTimeMillis();
                C40282a.m163631h(this.f46911a, C40282a.f146753d, jM163626c);
            }
            for (TopicFolder topicFolder : list) {
                if (topicFolder.getLastTopic() != null && topicFolder.getUpdateTime() > jM163626c) {
                    TopicFolderUnreadMessage topicFolderUnreadMessageM54516m = C14152n.m54511k(this.f46911a, uid).m54516m(topicFolder.getId() + "");
                    if (topicFolderUnreadMessageM54516m != null) {
                        if (topicFolder.getUpdateTime() > topicFolderUnreadMessageM54516m.getLastUpdateTime() && topicFolderUnreadMessageM54516m.getUid().equals(uid) && !uid.equals(topicFolder.getLastTopic().getLastUpdateUid())) {
                            topicFolder.setUnReadCount(1);
                        }
                    } else if (topicFolder.getLastTopic() != null && !uid.equals(topicFolder.getLastTopic().getLastUpdateUid())) {
                        topicFolder.setUnReadCount(1);
                    }
                }
            }
        }
    }
}
