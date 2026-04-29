package com.chaoxing.mobile.chat.manager;

import ae.C0133a;
import android.content.Context;
import android.text.TextUtils;
import ax.C2815a;
import bf.C2959l;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.chat.bean.GroupChatInfo;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10881c;
import com.fanzhou.p294to.TDataList;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;
import p514df.C32569p0;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.l2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8744l2 extends C10880b {

    /* renamed from: d */
    public static C8744l2 f28958d = null;

    /* renamed from: e */
    public static final int f28959e = 3;

    /* renamed from: f */
    public static Executor f28960f = C10881c.m41487g();

    /* renamed from: b */
    public Map<String, c> f28961b;

    /* renamed from: c */
    public C2959l f28962c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.l2$a */
    public class a implements InterfaceC40499d<TDataList<GroupChatInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f28963a;

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TDataList<GroupChatInfo> tDataList) {
            if (tDataList != null && tDataList.getResult() == 1) {
                List<GroupChatInfo> list = tDataList.getData().getList();
                int size = list.size();
                for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                    GroupChatInfo groupChatInfo = list.get(size2);
                    String groupChatId = groupChatInfo.getGroupChatId();
                    if (!TextUtils.isEmpty(groupChatId)) {
                        int i11 = 0;
                        while (true) {
                            if (i11 < this.f28963a.size()) {
                                c cVar = (c) this.f28963a.get(i11);
                                if (groupChatId.equals(cVar.f28970a)) {
                                    cVar.f28971b = groupChatInfo;
                                    C8744l2.this.f28962c.m4329m(groupChatInfo);
                                    cVar.f28972c = false;
                                    this.f28963a.remove(i11);
                                    list.remove(size2);
                                    break;
                                }
                                i11++;
                            }
                        }
                    }
                }
                for (GroupChatInfo groupChatInfo2 : list) {
                    c cVar2 = new c(C8744l2.this, null);
                    cVar2.f28970a = groupChatInfo2.getGroupChatId();
                    cVar2.f28971b = groupChatInfo2;
                    C8744l2.this.f28961b.put(cVar2.f28970a, cVar2);
                    C8744l2.this.f28962c.m4329m(groupChatInfo2);
                }
                if (size > 0) {
                    EventBus.getDefault().post(new C32569p0());
                }
            }
            for (c cVar3 : this.f28963a) {
                c.m33537h(cVar3);
                cVar3.f28972c = false;
            }
        }

        public a(final List val$listCacheBean) {
            this.f28963a = val$listCacheBean;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.l2$b */
    public class b implements InterfaceC40498c<TDataList<GroupChatInfo>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f28965a;

        /* renamed from: b */
        public final /* synthetic */ String f28966b;

        /* renamed from: c */
        public final /* synthetic */ HashMap f28967c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.l2$b$a */
        public class a extends C2815a<TDataList<GroupChatInfo>> {
            public a() {
            }
        }

        public b(final boolean val$loadAll, final String val$url, final HashMap val$hashMap) {
            this.f28965a = val$loadAll;
            this.f28966b = val$url;
            this.f28967c = val$hashMap;
        }

        /* renamed from: a */
        public TDataList<GroupChatInfo> m33529a() {
            String strM135960h;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (this.f28965a) {
                    strM135960h = C33627c.m135959g(this.f28966b);
                } else {
                    strM135960h = C33627c.m135960h(this.f28966b, this.f28967c);
                }
                TDataList<GroupChatInfo> tDataList = (TDataList) C0133a.m638c(strM135960h, new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataList;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TDataList<GroupChatInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TDataList<GroupChatInfo> tDataListM33529a = m33529a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataListM33529a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.l2$c */
    public class c {

        /* renamed from: a */
        public String f28970a;

        /* renamed from: b */
        public GroupChatInfo f28971b;

        /* renamed from: c */
        public boolean f28972c;

        /* renamed from: d */
        public int f28973d;

        public c() {
        }

        public /* synthetic */ c(C8744l2 c8744l2, a aVar) {
            this();
        }

        /* renamed from: h */
        public static /* synthetic */ int m33537h(c cVar) {
            int i11 = cVar.f28973d;
            cVar.f28973d = i11 + 1;
            return i11;
        }
    }

    /* renamed from: h */
    public final void m33525h(List<c> listCacheBean) {
        m33526i(listCacheBean, false);
    }

    /* renamed from: e */
    public static C8744l2 m33520e(Context mContext) {
        if (f28958d == null) {
            f28958d = new C8744l2(mContext.getApplicationContext());
        }
        return f28958d;
    }

    /* renamed from: c */
    public void m33521c(String circleId) {
        this.f28962c.delete(circleId);
        this.f28961b.remove(circleId);
    }

    /* renamed from: d */
    public GroupChatInfo m33522d(String chatId) {
        GroupChatInfo groupChatInfoM4327j;
        c cVar = this.f28961b.get(chatId);
        a aVar = null;
        if (cVar == null) {
            cVar = new c(this, aVar);
            cVar.f28970a = chatId;
        }
        if (cVar.f28971b == null && (groupChatInfoM4327j = this.f28962c.m4327j(chatId)) != null) {
            return groupChatInfoM4327j;
        }
        if (cVar.f28971b != null) {
            return cVar.f28971b;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar);
        m33523f(arrayList);
        return null;
    }

    /* renamed from: f */
    public final void m33523f(final List<c> listCacheBean) {
        if (listCacheBean == null || listCacheBean.isEmpty()) {
            return;
        }
        boolean zIsEmpty = this.f28961b.isEmpty();
        for (int size = listCacheBean.size() - 1; size >= 0; size--) {
            c cVar = listCacheBean.get(size);
            if (cVar.f28971b != null || cVar.f28972c || cVar.f28973d >= 3) {
                listCacheBean.remove(size);
            } else {
                cVar.f28972c = true;
                this.f28961b.put(cVar.f28970a, cVar);
            }
        }
        m33526i(listCacheBean, zIsEmpty);
    }

    /* renamed from: g */
    public void m33524g(List<String> listChatId) {
        if (listChatId == null || listChatId.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : listChatId) {
            c cVar = this.f28961b.get(str);
            if (cVar == null) {
                cVar = new c(this, null);
                cVar.f28970a = str;
            }
            arrayList.add(cVar);
        }
        m33523f(arrayList);
    }

    /* renamed from: i */
    public final void m33526i(final List<c> listCacheBean, boolean loadAll) {
        String strM86703H2;
        if ((listCacheBean == null || listCacheBean.isEmpty()) && !loadAll) {
            return;
        }
        HashMap map = new HashMap();
        if (loadAll) {
            strM86703H2 = C21883s.m86703H2(this.f36805a);
        } else {
            StringBuilder sb2 = new StringBuilder();
            Iterator<c> it = listCacheBean.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().f28970a);
                sb2.append(",");
            }
            String strM86688G2 = C21883s.m86688G2(this.f36805a);
            map.put("groupChatIds", sb2.toString());
            strM86703H2 = strM86688G2;
        }
        C40496a.m164887c().m31224b(new b(loadAll, strM86703H2, map), f28960f).mo31205b(new a(listCacheBean));
    }

    public C8744l2(Context mContext) {
        super(mContext);
        this.f28961b = new HashMap();
        this.f28962c = C2959l.m4323k(mContext);
    }

    /* renamed from: j */
    public void m33527j(String circleId, String name, String lcGroupChatType) {
        C6335d.m22919d().mo22954v("updateGroupChatInfo...");
        GroupChatInfo groupChatInfoM4326i = this.f28962c.m4326i(circleId);
        if (groupChatInfoM4326i != null) {
            groupChatInfoM4326i.setCircleName(name);
            groupChatInfoM4326i.setLcGroupChatType(lcGroupChatType);
            c cVar = this.f28961b.get(groupChatInfoM4326i.getGroupChatId());
            if (cVar != null) {
                cVar.f28971b = groupChatInfoM4326i;
            }
            this.f28962c.m4329m(groupChatInfoM4326i);
        }
    }
}
