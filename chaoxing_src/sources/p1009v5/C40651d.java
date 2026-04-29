package p1009v5;

import android.content.Context;
import com.chaoxing.aicore.persistent.notice.p208db.AiNoticeCacheDatabase;
import com.chaoxing.aicore.persistent.notice.p208db.model.AiNoticeCache;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p006a5.C0092b;
import p1039w5.InterfaceC41129a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40651d {
    /* renamed from: a */
    public static /* synthetic */ int m165379a(AiNoticeCache aiNoticeCache, AiNoticeCache aiNoticeCache2) {
        long endTime;
        long endTime2;
        if (aiNoticeCache.getSourceType() == 2) {
            endTime = aiNoticeCache.getStartTime();
        } else {
            endTime = aiNoticeCache.getEndTime();
        }
        if (aiNoticeCache2.getSourceType() == 2) {
            endTime2 = aiNoticeCache2.getStartTime();
        } else {
            endTime2 = aiNoticeCache2.getEndTime();
        }
        return Long.compare(endTime, endTime2);
    }

    /* renamed from: b */
    public static /* synthetic */ int m165380b(AiNoticeCache aiNoticeCache, AiNoticeCache aiNoticeCache2) {
        long endTime;
        long endTime2;
        if (aiNoticeCache.getSourceType() == 2) {
            endTime = aiNoticeCache.getStartTime();
        } else {
            endTime = aiNoticeCache.getEndTime();
        }
        if (aiNoticeCache2.getSourceType() == 2) {
            endTime2 = aiNoticeCache2.getStartTime();
        } else {
            endTime2 = aiNoticeCache2.getEndTime();
        }
        return Long.compare(endTime, endTime2);
    }

    /* renamed from: c */
    public static /* synthetic */ int m165381c(AiNoticeCache aiNoticeCache, AiNoticeCache aiNoticeCache2) {
        long endTime;
        long endTime2;
        if (aiNoticeCache.getSourceType() == 2) {
            endTime = aiNoticeCache.getStartTime();
        } else {
            endTime = aiNoticeCache.getEndTime();
        }
        if (aiNoticeCache2.getSourceType() == 2) {
            endTime2 = aiNoticeCache2.getStartTime();
        } else {
            endTime2 = aiNoticeCache2.getEndTime();
        }
        return Long.compare(endTime, endTime2);
    }

    /* renamed from: d */
    public static boolean m165382d(String puid) {
        InterfaceC41129a interfaceC41129aM165384f = m165384f(C0092b.m378f().m385g(), puid);
        List<AiNoticeCache> listM165390l = m165390l(C0092b.m378f().m385g(), puid);
        Iterator<AiNoticeCache> it = listM165390l.iterator();
        while (it.hasNext()) {
            it.next().setReadStatus(1);
        }
        if (interfaceC41129aM165384f.mo166413j(listM165390l) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static long m165383e(Context context, String puid, List<AiNoticeCache> noticeCache) {
        m165384f(context, puid).mo166407d(noticeCache);
        return 1L;
    }

    /* renamed from: f */
    public static InterfaceC41129a m165384f(Context context, String puid) {
        return AiNoticeCacheDatabase.m19535h(context, puid).mo19536i();
    }

    /* renamed from: g */
    public static List<AiNoticeCache> m165385g(Context context, String puid) {
        List<AiNoticeCache> listMo166412i = m165384f(context, puid).mo166412i(2, 3, System.currentTimeMillis(), System.currentTimeMillis() + TimeUnit.HOURS.toMillis(24L));
        Collections.sort(listMo166412i, new Comparator() { // from class: v5.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C40651d.m165379a((AiNoticeCache) obj, (AiNoticeCache) obj2);
            }
        });
        return listMo166412i;
    }

    /* renamed from: h */
    public static int m165386h(Context context, String puid) {
        return m165384f(context, puid).mo166410g(2, 3, System.currentTimeMillis(), 0).size();
    }

    /* renamed from: i */
    public static long m165387i(Context context, String puid) {
        List<AiNoticeCache> listMo166414k = m165384f(context, puid).mo166414k();
        if (listMo166414k != null && !listMo166414k.isEmpty()) {
            return listMo166414k.get(0).getNoticeId();
        }
        return 0L;
    }

    /* renamed from: j */
    public static List<AiNoticeCache> m165388j(Context context, String puid, List<String> ids) {
        return m165384f(context, puid).mo166411h(ids);
    }

    /* renamed from: k */
    public static List<AiNoticeCache> m165389k(Context context, String puid) {
        List<AiNoticeCache> listMo166406c = m165384f(context, puid).mo166406c(1);
        Collections.sort(listMo166406c, new Comparator() { // from class: v5.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C40651d.m165380b((AiNoticeCache) obj, (AiNoticeCache) obj2);
            }
        });
        return listMo166406c;
    }

    /* renamed from: l */
    public static List<AiNoticeCache> m165390l(Context context, String puid) {
        List<AiNoticeCache> listMo166404a = m165384f(context, puid).mo166404a(2, 3, System.currentTimeMillis());
        Collections.sort(listMo166404a, new Comparator() { // from class: v5.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C40651d.m165381c((AiNoticeCache) obj, (AiNoticeCache) obj2);
            }
        });
        return listMo166404a;
    }

    /* renamed from: m */
    public static void m165391m(String puid, List<AiNoticeCache> aiNoticeCaches, int pushStatus) {
        long endTime;
        InterfaceC41129a interfaceC41129aM165384f = m165384f(C0092b.m378f().m385g(), puid);
        int pushMessage = 0;
        if (pushStatus > 0) {
            List<AiNoticeCache> listMo166408e = interfaceC41129aM165384f.mo166408e();
            if (listMo166408e != null && !listMo166408e.isEmpty()) {
                pushMessage = listMo166408e.get(0).getPushMessage();
            }
            pushMessage++;
        }
        for (AiNoticeCache aiNoticeCache : aiNoticeCaches) {
            aiNoticeCache.setReadStatus(1);
            aiNoticeCache.setPushMessage(pushMessage);
            if (aiNoticeCache.getSourceType() == 2) {
                endTime = aiNoticeCache.getStartTime();
            } else {
                endTime = aiNoticeCache.getEndTime();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (0 < endTime && endTime <= jCurrentTimeMillis + TimeUnit.HOURS.toMillis(24L)) {
                int readCount = aiNoticeCache.getReadCount();
                if (readCount > 0) {
                    aiNoticeCache.setReadCount(readCount - 1);
                }
            } else {
                aiNoticeCache.setReadCount(-1);
            }
        }
        interfaceC41129aM165384f.mo166413j(aiNoticeCaches);
    }
}
