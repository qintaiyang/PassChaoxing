package p373v5;

import a5.b;
import android.content.Context;
import com.chaoxing.aicore.persistent.notice.p175db.AiNoticeCacheDatabase;
import com.chaoxing.aicore.persistent.notice.p175db.model.AiNoticeCache;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p383w5.InterfaceC7688a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7434d {
    /* renamed from: a */
    public static /* synthetic */ int m24881a(AiNoticeCache aiNoticeCache, AiNoticeCache aiNoticeCache2) {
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
    public static /* synthetic */ int m24882b(AiNoticeCache aiNoticeCache, AiNoticeCache aiNoticeCache2) {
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
    public static /* synthetic */ int m24883c(AiNoticeCache aiNoticeCache, AiNoticeCache aiNoticeCache2) {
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
    public static boolean m24884d(String puid) {
        InterfaceC7688a interfaceC7688aM24886f = m24886f(b.f().g(), puid);
        List<AiNoticeCache> listM24892l = m24892l(b.f().g(), puid);
        Iterator<AiNoticeCache> it = listM24892l.iterator();
        while (it.hasNext()) {
            it.next().setReadStatus(1);
        }
        if (interfaceC7688aM24886f.mo25182j(listM24892l) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static long m24885e(Context context, String puid, List<AiNoticeCache> noticeCache) {
        m24886f(context, puid).mo25176d(noticeCache);
        return 1L;
    }

    /* renamed from: f */
    public static InterfaceC7688a m24886f(Context context, String puid) {
        return AiNoticeCacheDatabase.m16275h(context, puid).mo16276i();
    }

    /* renamed from: g */
    public static List<AiNoticeCache> m24887g(Context context, String puid) {
        List<AiNoticeCache> listMo25181i = m24886f(context, puid).mo25181i(2, 3, System.currentTimeMillis(), System.currentTimeMillis() + TimeUnit.HOURS.toMillis(24L));
        Collections.sort(listMo25181i, new Comparator() { // from class: v5.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C7434d.m24881a((AiNoticeCache) obj, (AiNoticeCache) obj2);
            }
        });
        return listMo25181i;
    }

    /* renamed from: h */
    public static int m24888h(Context context, String puid) {
        return m24886f(context, puid).mo25179g(2, 3, System.currentTimeMillis(), 0).size();
    }

    /* renamed from: i */
    public static long m24889i(Context context, String puid) {
        List<AiNoticeCache> listMo25183k = m24886f(context, puid).mo25183k();
        if (listMo25183k != null && !listMo25183k.isEmpty()) {
            return listMo25183k.get(0).getNoticeId();
        }
        return 0L;
    }

    /* renamed from: j */
    public static List<AiNoticeCache> m24890j(Context context, String puid, List<String> ids) {
        return m24886f(context, puid).mo25180h(ids);
    }

    /* renamed from: k */
    public static List<AiNoticeCache> m24891k(Context context, String puid) {
        List<AiNoticeCache> listMo25175c = m24886f(context, puid).mo25175c(1);
        Collections.sort(listMo25175c, new Comparator() { // from class: v5.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C7434d.m24882b((AiNoticeCache) obj, (AiNoticeCache) obj2);
            }
        });
        return listMo25175c;
    }

    /* renamed from: l */
    public static List<AiNoticeCache> m24892l(Context context, String puid) {
        List<AiNoticeCache> listMo25173a = m24886f(context, puid).mo25173a(2, 3, System.currentTimeMillis());
        Collections.sort(listMo25173a, new Comparator() { // from class: v5.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C7434d.m24883c((AiNoticeCache) obj, (AiNoticeCache) obj2);
            }
        });
        return listMo25173a;
    }

    /* renamed from: m */
    public static void m24893m(String puid, List<AiNoticeCache> aiNoticeCaches, int pushStatus) {
        long endTime;
        InterfaceC7688a interfaceC7688aM24886f = m24886f(b.f().g(), puid);
        int pushMessage = 0;
        if (pushStatus > 0) {
            List<AiNoticeCache> listMo25177e = interfaceC7688aM24886f.mo25177e();
            if (listMo25177e != null && !listMo25177e.isEmpty()) {
                pushMessage = listMo25177e.get(0).getPushMessage();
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
        interfaceC7688aM24886f.mo25182j(aiNoticeCaches);
    }
}
