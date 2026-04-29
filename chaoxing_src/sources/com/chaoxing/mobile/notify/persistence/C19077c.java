package com.chaoxing.mobile.notify.persistence;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ax.C2815a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.notify.IssuingArray;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.ExtendParam;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import hk.C33659h;
import java.util.ArrayList;
import java.util.List;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.persistence.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19077c {

    /* renamed from: a */
    public static volatile C19077c f69800a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.persistence.c$a */
    public class a extends C2815a<ArrayList<TopicImage>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.persistence.c$b */
    public class b extends C2815a<ArrayList<NoticeInfo>> {
        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.persistence.c$c */
    public class c extends C2815a<ArrayList<String>> {
        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.persistence.c$d */
    public class d extends C2815a<ExtendParam> {
        public d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.persistence.c$e */
    public class e extends C2815a<ArrayList<IssuingArray>> {
        public e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.persistence.c$f */
    public class f extends C2815a<ArrayList<NoticePersonnelInfo>> {
        public f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.persistence.c$g */
    public class g extends C2815a<ArrayList<NoticePersonnelInfo>> {
        public g() {
        }
    }

    /* renamed from: b */
    public static C19077c m75179b() {
        if (f69800a == null) {
            synchronized (C19077c.class) {
                try {
                    if (f69800a == null) {
                        f69800a = new C19077c();
                    }
                } finally {
                }
            }
        }
        return f69800a;
    }

    /* renamed from: c */
    public LiveData<NoticeInfo> m75180c(final int noticeId, final int sendTag) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        if (noticeId <= 0) {
            mutableLiveData.postValue(null);
            return mutableLiveData;
        }
        new Thread(new Runnable() { // from class: com.chaoxing.mobile.notify.persistence.b
            @Override // java.lang.Runnable
            public final void run() {
                C19077c.m75178a(this.f69796a, noticeId, sendTag, mutableLiveData);
            }
        }).start();
        return mutableLiveData;
    }

    /* renamed from: a */
    public static /* synthetic */ void m75178a(C19077c c19077c, int i11, int i12, MutableLiveData mutableLiveData) {
        c19077c.getClass();
        try {
            NoticeInfo noticeInfoM136092D = C33659h.m136085t(C8104e.m30969l().m30979m()).m136092D(i11, i12);
            if (noticeInfoM136092D != null) {
                noticeInfoM136092D.setImgs((List) C40262a.m163449b(noticeInfoM136092D.getImgStr(), c19077c.new a().m2969g()));
                noticeInfoM136092D.setReply((ArrayList) C40262a.m163449b(noticeInfoM136092D.getReplyStr(), c19077c.new b().m2969g()));
                noticeInfoM136092D.setToNames((List) C40262a.m163449b(noticeInfoM136092D.getToNameStr(), c19077c.new c().m2969g()));
                noticeInfoM136092D.setExtendParam((ExtendParam) C40262a.m163449b(noticeInfoM136092D.getExtendParamStr(), c19077c.new d().m2969g()));
                noticeInfoM136092D.setIssuingArray((List) C40262a.m163449b(noticeInfoM136092D.getIssuingArrayStr(), c19077c.new e().m2969g()));
                noticeInfoM136092D.setReceiverArray((ArrayList) C40262a.m163449b(noticeInfoM136092D.getReceiverArrayStr(), c19077c.new f().m2969g()));
                noticeInfoM136092D.setTocc((ArrayList) C40262a.m163449b(noticeInfoM136092D.getToccStr(), c19077c.new g().m2969g()));
            }
            mutableLiveData.postValue(noticeInfoM136092D);
        } catch (Throwable th2) {
            mutableLiveData.postValue(null);
            th2.printStackTrace();
        }
    }
}
