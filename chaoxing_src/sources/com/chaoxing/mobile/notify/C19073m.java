package com.chaoxing.mobile.notify;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.notify.bean.ExtendParam;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.notify.bean.NoticeFolderOperInfo;
import com.chaoxing.mobile.notify.bean.NoticeOperInfo;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.bean.NoticePraiseOperInfo;
import com.chaoxing.mobile.notify.bean.PullFolderData;
import com.chaoxing.mobile.notify.bean.PullNoticeData;
import com.chaoxing.mobile.notify.bean.SyncDataInfo;
import com.chaoxing.mobile.notify.bean.UploadResult;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26108n;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.common.Constants;
import de.C32518b;
import de.C32535s;
import hk.C33655d;
import hk.C33656e;
import hk.C33659h;
import hk.C33660i;
import hk.C33661j;
import hk.C33668q;
import ie.C33960f;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;
import p047bk.C2986a;
import p1147z6.C41879b;
import p658ik.C33985g;
import p658ik.C33990l;
import p688jk.C35157c;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19073m {

    /* renamed from: o */
    public static final String f69738o = "NoticeSyncManager";

    /* renamed from: p */
    public static C19073m f69739p = null;

    /* renamed from: q */
    public static Executor f69740q = C10881c.m41487g();

    /* renamed from: r */
    public static final String f69741r = "notice_last_update_time_";

    /* renamed from: s */
    public static final String f69742s = "notice_Last_Update_Time_Aux";

    /* renamed from: t */
    public static final String f69743t = "notice_folder_last_update_time_";

    /* renamed from: u */
    public static final String f69744u = "notice_tag_time_";

    /* renamed from: v */
    public static final String f69745v = "notice_folder_tag_time_";

    /* renamed from: a */
    public Context f69746a;

    /* renamed from: b */
    public boolean f69747b;

    /* renamed from: c */
    public C33655d f69748c;

    /* renamed from: d */
    public C33659h f69749d;

    /* renamed from: e */
    public C33660i f69750e;

    /* renamed from: f */
    public C33656e f69751f;

    /* renamed from: g */
    public C33661j f69752g;

    /* renamed from: i */
    public C8814z2 f69754i;

    /* renamed from: j */
    public List<NoticeInfo> f69755j;

    /* renamed from: k */
    public boolean f69756k;

    /* renamed from: m */
    public int f69758m;

    /* renamed from: n */
    public String f69759n;

    /* renamed from: h */
    public List<NoticeInfo> f69753h = new ArrayList();

    /* renamed from: l */
    public List<String> f69757l = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.m$a */
    public class a implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f69760a;

        public a(final String val$puid) {
            this.f69760a = val$puid;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            C19073m.this.f69747b = false;
            C19073m.this.m75088G(this.f69760a);
            C6335d.m22919d().m23008u().mo22909i(C19073m.f69738o, "startSync onComplete");
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C19073m.this.f69747b = false;
            if (!C33960f.m137131g(C19073m.this.f69757l)) {
                C19073m.this.f69757l.clear();
            }
            C6335d.m22919d().m23008u().mo22909i(C19073m.f69738o, "startSync onError = " + throwable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.m$b */
    public class b implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f69762a;

        /* renamed from: b */
        public final /* synthetic */ String f69763b;

        /* renamed from: c */
        public final /* synthetic */ String f69764c;

        public b(final String val$type, final String val$updateNotice, final String val$updateFolder) {
            this.f69762a = val$type;
            this.f69763b = val$updateNotice;
            this.f69764c = val$updateFolder;
        }

        /* renamed from: a */
        public Void m75110a() throws IllegalAccessException, SQLiteException, InterruptedException, IllegalArgumentException, InvocationTargetException {
            boolean z11;
            int iM75086E;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C33960f.m137136l(C19073m.this.f69746a)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            if (!TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPuid())) {
                C19073m.this.m75101r();
                int iM75087F = 0;
                if (C22775j0.m91365d(C19073m.this.f69746a, C19073m.f69741r + AccountManager.m97946E().m97969F().getPuid(), 0L) == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                EventBus.getDefault().post(new C33985g(0, this.f69762a, z11, 0));
                C19073m c19073m = C19073m.this;
                c19073m.f69758m = c19073m.f69749d.m136089B();
                if (TextUtils.equals("1", this.f69763b)) {
                    iM75086E = C19073m.this.m75086E();
                } else {
                    iM75086E = 0;
                }
                if (TextUtils.equals("1", this.f69764c)) {
                    iM75087F = C19073m.this.m75087F();
                }
                EventBus.getDefault().post(new C33985g(2, this.f69762a, z11, iM75086E + iM75087F));
                C19073m.this.m75100S();
                C19073m.this.m75097P();
                C19073m.this.m75098Q();
                C19073m.this.m75099R();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws IllegalAccessException, SQLiteException, InterruptedException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM75110a = m75110a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM75110a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.m$c */
    public class c implements Observer<C32518b<TData<SyncDataInfo>>> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<SyncDataInfo>> response) {
            SyncDataInfo data;
            if (response.m132375f()) {
                C19073m.this.f69756k = true;
                return;
            }
            if (response.m132376g()) {
                C6335d.m22919d().m23008u().mo22909i(C19073m.f69738o, "getSyncDataStatus isSuccessful");
                TData<SyncDataInfo> tData = response.f125855c;
                C19073m.this.f69756k = false;
                if (tData != null && tData.getResult() == 1 && (data = tData.getData()) != null) {
                    int noticeStatus = data.getNoticeStatus();
                    int folderStatus = data.getFolderStatus();
                    if (noticeStatus == 1 || folderStatus == 1) {
                        C6335d.m22919d().m23008u().mo22909i(C19073m.f69738o, "getSyncDataStatus startSync");
                        C19073m.this.m75096O("0", noticeStatus + "", folderStatus + "");
                        return;
                    }
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                C19073m.this.f69756k = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.m$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$kw;
        final /* synthetic */ MutableLiveData val$liveData;
        final /* synthetic */ int val$offset;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.m$d$a */
        public class a extends C2815a<ArrayList<String>> {
            public a() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.m$d$b */
        public class b extends C2815a<ExtendParam> {
            public b() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.m$d$c */
        public class c extends C2815a<ArrayList<IssuingArray>> {
            public c() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.m$d$d, reason: collision with other inner class name */
        public class C42119d extends C2815a<ArrayList<NoticePersonnelInfo>> {
            public C42119d() {
            }
        }

        public d(final String val$kw, final int val$offset, final MutableLiveData val$liveData) {
            this.val$kw = val$kw;
            this.val$offset = val$offset;
            this.val$liveData = val$liveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> listM136098J = C19073m.this.f69749d.m136098J(this.val$kw, 0, 0, null, this.val$offset);
            if (!C33960f.m137131g(listM136098J)) {
                for (NoticeInfo noticeInfo : listM136098J) {
                    if (noticeInfo != null) {
                        noticeInfo.setToNames((List) C40262a.m163449b(noticeInfo.getToNameStr(), new a().m2969g()));
                        noticeInfo.setExtendParam((ExtendParam) C40262a.m163449b(noticeInfo.getExtendParamStr(), new b().m2969g()));
                        noticeInfo.setIssuingArray((List) C40262a.m163449b(noticeInfo.getIssuingArrayStr(), new c().m2969g()));
                        noticeInfo.setReceiverArray((ArrayList) C40262a.m163449b(noticeInfo.getReceiverArrayStr(), new C42119d().m2969g()));
                    }
                }
            }
            this.val$liveData.postValue(listM136098J);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.m$e */
    public class e implements InterfaceC40499d<Void> {
        public e() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void v11) {
            EventBus.getDefault().post(new C33990l());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22907e(C19073m.f69738o, " onError " + tr2.getMessage());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.m$f */
    public class f implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f69772a;

        public f(final NoticeInfo val$noticeInfo) {
            this.f69772a = val$noticeInfo;
        }

        /* renamed from: a */
        public Void m75113a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(C19073m.f69738o, "refreshName CreaterName= " + this.f69772a.getCreaterName() + " CreaterPuid==  " + this.f69772a.getCreaterPuid());
            C19073m.this.f69749d.m136154y0(this.f69772a.getCreaterPuid(), this.f69772a.getCreaterName());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM75113a = m75113a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM75113a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.m$g */
    public class g implements Observer<AiCallData<Long>> {

        /* renamed from: a */
        public final /* synthetic */ String f69774a;

        public g(final String val$puid) {
            this.f69774a = val$puid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable AiCallData<Long> longAiCallData) {
            if (longAiCallData == null) {
                C6335d.m22919d().m23008u().mo22907e(C19073m.f69738o, "pushAiVoice error: longAiCallData is null");
                C19073m.this.m75089H(this.f69774a);
                return;
            }
            Long data = longAiCallData.getData();
            if (data == null) {
                C6335d.m22919d().m23008u().mo22907e(C19073m.f69738o, "pushAiVoice: noticeIdFromAiVoice is null...");
                C19073m.this.m75089H(this.f69774a);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(C19073m.f69738o, " pushAiVoice... " + C19073m.this.f69758m + "---" + data);
            if (data.longValue() < C19073m.this.f69758m) {
                C19073m.this.m75089H(this.f69774a);
                return;
            }
            if (C33960f.m137131g(C19073m.this.f69757l)) {
                C6335d.m22919d().m23008u().mo22911w(C19073m.f69738o, "pushAiVoice: empty notice list");
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(C19073m.f69738o, "pushAiVoice: sending " + C19073m.this.f69757l.size() + " notices");
            C41879b.m169325b().mo91626R(C19073m.this.f69746a, this.f69774a, (String[]) C19073m.this.f69757l.toArray(new String[0]));
            C19073m.this.f69757l.clear();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.m$h */
    public class h implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f69776a;

        public h(final String val$puid) {
            this.f69776a = val$puid;
        }

        /* renamed from: a */
        public Void m75115a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> listM136141r = C19073m.this.f69749d.m136141r();
            if (!C33960f.m137131g(listM136141r)) {
                C6335d.m22919d().m23008u().mo22909i(C19073m.f69738o, " pushAllNoticeRawType23... list size = " + listM136141r.size());
                ArrayList arrayList = new ArrayList();
                Iterator<NoticeInfo> it = listM136141r.iterator();
                while (it.hasNext()) {
                    arrayList.add(C40262a.m163454g(it.next()));
                }
                C41879b.m169325b().mo91626R(C19073m.this.f69746a, this.f69776a, (String[]) arrayList.toArray(new String[0]));
                if (!C33960f.m137131g(C19073m.this.f69757l)) {
                    C19073m.this.f69757l.clear();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM75115a = m75115a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM75115a;
        }
    }

    /* renamed from: D */
    public synchronized LiveData<List<Parcelable>> m75085D(final String uuid, final List<Parcelable> list) throws Throwable {
        try {
            try {
                final MediatorLiveData mediatorLiveData = new MediatorLiveData();
                if (list == null || list.isEmpty()) {
                    return mediatorLiveData;
                }
                this.f69759n = uuid;
                final C33659h c33659hM136085t = C33659h.m136085t(this.f69746a);
                C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.notify.l
                    @Override // p985ud.InterfaceC40498c
                    public final Object doInBackground() {
                        return C19073m.m75064a(this.f69733a, list, uuid, mediatorLiveData, c33659hM136085t);
                    }
                }).execute();
                return mediatorLiveData;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: J */
    public void m75091J() {
        f69739p = null;
    }

    /* renamed from: x */
    public synchronized void m75106x() {
        if (this.f69756k) {
            return;
        }
        this.f69756k = true;
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("noticeLastTime", m75104v() + "");
        map.put("folderLastTime", m75103u() + "");
        map.put(C10256w.f34819A, C26108n.f100227a + "");
        ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74865g(map).observeForever(new c());
    }

    /* renamed from: t */
    public static C19073m m75081t(Context context) {
        if (f69739p == null) {
            f69739p = new C19073m(context.getApplicationContext());
        }
        return f69739p;
    }

    /* renamed from: A */
    public final HashMap<String, String> m75082A(NoticeFolderOperInfo info) {
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        if (info.getStatus() == 2) {
            map.put("delete", "1");
            map.put("folderId", info.getId() + "");
            return map;
        }
        map.put("folderId", info.getId() + "");
        map.put("pid", info.getPid() + "");
        map.put("folderName", info.getFolderName() + "");
        map.put("top", info.getTop() + "");
        map.put(C21091c.f77346c, info.getOrder() + "");
        return map;
    }

    /* renamed from: B */
    public final HashMap<String, String> m75083B(NoticePraiseOperInfo info) {
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("type", info.getType() + "");
        if (info.getType() == 0) {
            map.put(C13436b.f46169f, info.getNoticeId() + "");
        } else {
            map.put(C13436b.f46169f, info.getReplyId() + "");
        }
        map.put(C33668q.f128740j, info.getIsPraise() + "");
        return map;
    }

    /* renamed from: C */
    public boolean m75084C() {
        return this.f69747b;
    }

    /* renamed from: E */
    public final int m75086E() throws InterruptedException {
        long j11;
        long j12;
        C39533e0<TData<PullNoticeData>> c39533e0Execute;
        long lastValue;
        long j13 = 0;
        long jM91365d = C22775j0.m91365d(this.f69746a, f69741r + AccountManager.m97946E().m97969F().getPuid(), 0L);
        long jM91365d2 = C22775j0.m91365d(this.f69746a, f69742s + AccountManager.m97946E().m97969F().getPuid(), 0L);
        int i11 = 0;
        if (jM91365d == 0) {
            int iM136149w = this.f69749d.m136149w();
            if (iM136149w > 0) {
                this.f69754i.m34278L(iM136149w, false);
            }
            this.f69749d.m136128k();
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        int lastPage = 0;
        int size = 0;
        int i12 = 0;
        while (lastPage != 1) {
            try {
                j12 = j13;
                try {
                    c39533e0Execute = ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74867i(m75107y(jM91365d, jM91365d2, false, puid)).execute();
                } catch (Exception e11) {
                    e = e11;
                    j11 = jM91365d;
                    e.printStackTrace();
                    C6335d.m22919d().m23008u().mo22907e(f69738o, "pullNotice e= " + e);
                    jM91365d = j11;
                    j13 = j12;
                    lastPage = 1;
                    i11 = 0;
                }
            } catch (Exception e12) {
                e = e12;
                j11 = jM91365d;
                j12 = j13;
            }
            if (!c39533e0Execute.m160417g() || c39533e0Execute.m160413a() == null) {
                j11 = jM91365d;
            } else {
                TData<PullNoticeData> tDataM160413a = c39533e0Execute.m160413a();
                if (tDataM160413a.getResult() == 1) {
                    PullNoticeData data = tDataM160413a.getData();
                    if (data != null) {
                        Collection[] collectionArr = new Collection[1];
                        collectionArr[i11] = data.getList();
                        if (!C33960f.m137131g(collectionArr)) {
                            this.f69753h.addAll(data.getList());
                            size += data.getList().size();
                        }
                        if (jM91365d == j12) {
                            if (this.f69753h.size() > 0) {
                                long updateTime = this.f69753h.get(i11).getUpdateTime();
                                if (updateTime > j12) {
                                    C22775j0.m91370i(this.f69746a, f69744u + AccountManager.m97946E().m97969F().getPuid(), Long.valueOf(updateTime));
                                }
                            }
                            boolean zM75092K = m75092K(puid);
                            C6335d.m22919d().m23008u().mo22909i(f69738o, "pullNotice : saved = " + zM75092K);
                            j11 = jM91365d;
                            try {
                                EventBus.getDefault().post(new C33985g(1, "0", true, 0));
                            } catch (Exception e13) {
                                e = e13;
                                e.printStackTrace();
                                C6335d.m22919d().m23008u().mo22907e(f69738o, "pullNotice e= " + e);
                                jM91365d = j11;
                                j13 = j12;
                                lastPage = 1;
                                i11 = 0;
                            }
                        } else {
                            j11 = jM91365d;
                        }
                        lastValue = data.getLastValue();
                        if (lastValue <= j12) {
                            lastValue = j11;
                        }
                        try {
                            long lastAuxValue = data.getLastAuxValue();
                            if (lastAuxValue > j12) {
                                jM91365d2 = lastAuxValue;
                            }
                            lastPage = data.getLastPage();
                            data.getOffsetValue();
                            data.getPageSize();
                            i12++;
                            if (i12 >= 10 || lastPage == 1) {
                                try {
                                    if (!m75092K(puid)) {
                                        C6335d.m22919d().m23008u().mo22909i(f69738o, "pullNotice : saved break...");
                                        break;
                                    }
                                    try {
                                        this.f69754i.m34279M();
                                        C22775j0.m91370i(this.f69746a, f69741r + puid, Long.valueOf(lastValue));
                                        C22775j0.m91370i(this.f69746a, f69742s + puid, Long.valueOf(jM91365d2));
                                        C6335d.m22919d().m23008u().mo22909i(f69738o, "pullNotice : noticeLastUpdateTime = " + lastValue);
                                        i12 = 0;
                                    } catch (Exception e14) {
                                        e = e14;
                                        j11 = lastValue;
                                        i12 = 0;
                                    }
                                } catch (Exception e15) {
                                    e = e15;
                                    j11 = lastValue;
                                    e.printStackTrace();
                                    C6335d.m22919d().m23008u().mo22907e(f69738o, "pullNotice e= " + e);
                                    jM91365d = j11;
                                    j13 = j12;
                                    lastPage = 1;
                                    i11 = 0;
                                }
                            }
                        } catch (Exception e16) {
                            e = e16;
                        }
                    } else {
                        lastValue = jM91365d;
                    }
                    jM91365d = lastValue;
                    j13 = j12;
                    i11 = 0;
                } else {
                    j11 = jM91365d;
                    try {
                        C6335d.m22919d().m23008u().mo22907e(f69738o, " tData.getErrorMsg()= " + tDataM160413a.getErrorMsg());
                    } catch (Exception e17) {
                        e = e17;
                    }
                }
                e.printStackTrace();
                C6335d.m22919d().m23008u().mo22907e(f69738o, "pullNotice e= " + e);
            }
            jM91365d = j11;
            j13 = j12;
            lastPage = 1;
            i11 = 0;
        }
        return size;
    }

    /* renamed from: F */
    public final int m75087F() throws InterruptedException {
        long j11;
        C39533e0<TData<PullFolderData>> c39533e0Execute;
        long j12;
        long j13 = 0;
        long jM91365d = C22775j0.m91365d(this.f69746a, f69743t + AccountManager.m97946E().m97969F().getPuid(), 0L);
        if (jM91365d == 0) {
            this.f69748c.m136031i();
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        int lastPage = 0;
        int size = 0;
        while (lastPage != 1) {
            try {
                c39533e0Execute = ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74860b(m75107y(jM91365d, 0L, true, puid)).execute();
            } catch (Exception e11) {
                e = e11;
                j11 = j13;
            }
            if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                TData<PullFolderData> tDataM160413a = c39533e0Execute.m160413a();
                if (tDataM160413a.getResult() == 1) {
                    PullFolderData data = tDataM160413a.getData();
                    if (data != null) {
                        if (!C33960f.m137131g(data.getList())) {
                            size += data.getList().size();
                            for (Folders folders : data.getList()) {
                                if (folders == null) {
                                    j11 = j13;
                                } else if (folders.getStatus() == 1) {
                                    j11 = j13;
                                    try {
                                        C6335d.m22919d().m23008u().mo22909i(f69738o, " pullNoticeFolder delete");
                                        this.f69748c.delete(folders.getId() + "");
                                        this.f69751f.delete(folders.getId() + "");
                                    } catch (Exception e12) {
                                        e = e12;
                                        e.printStackTrace();
                                        j13 = j11;
                                        lastPage = 1;
                                    }
                                } else {
                                    j11 = j13;
                                    NoticeFolderOperInfo noticeFolderOperInfoM136048k = this.f69751f.m136048k(folders.getId() + "");
                                    if (noticeFolderOperInfoM136048k == null) {
                                        this.f69748c.m136038q(folders);
                                    } else if (noticeFolderOperInfoM136048k.getStatus() != 2) {
                                        folders.setFolderName(noticeFolderOperInfoM136048k.getFolderName());
                                        folders.setTop(noticeFolderOperInfoM136048k.getTop());
                                        folders.setOrder(noticeFolderOperInfoM136048k.getOrder());
                                        this.f69748c.m136038q(folders);
                                    }
                                }
                                j13 = j11;
                            }
                        }
                        j12 = j13;
                        if (jM91365d == j12) {
                            long j14 = data.getsTagTime();
                            if (j14 > j12) {
                                C22775j0.m91370i(this.f69746a, f69745v + AccountManager.m97946E().m97969F().getPuid(), Long.valueOf(j14));
                            }
                        }
                        long lastValue = data.getLastValue();
                        if (lastValue > j12) {
                            jM91365d = lastValue;
                        }
                        C22775j0.m91370i(this.f69746a, f69743t + AccountManager.m97946E().m97969F().getPuid(), Long.valueOf(jM91365d));
                        C6335d.m22919d().m23008u().mo22909i(f69738o, "pullNoticeFolder : noticeFolderLastUpdateTime = " + jM91365d);
                        lastPage = data.getLastPage();
                        int mySendNoticeCount = data.getMySendNoticeCount();
                        C22775j0.m91369h(this.f69746a, "sendNoticeCount", mySendNoticeCount);
                        C6335d.m22919d().m23008u().mo22909i(f69738o, "pullNoticeFolder : mySendNoticeCount = " + mySendNoticeCount);
                        data.getOffsetValue();
                        data.getPageSize();
                    } else {
                        j12 = j13;
                    }
                    j13 = j12;
                }
            }
            j11 = j13;
            j13 = j11;
            lastPage = 1;
        }
        return size;
    }

    /* renamed from: K */
    public final boolean m75092K(String puid) throws InterruptedException {
        List<NoticeInfo> list = this.f69753h;
        if (list == null || list.size() == 0) {
            C6335d.m22919d().m23008u().mo22909i(f69738o, "noticeList is null");
            return false;
        }
        C6335d.m22919d().m23008u().mo22909i(f69738o, "saveNotice = " + this.f69753h.size());
        boolean z11 = true;
        for (NoticeInfo noticeInfo : this.f69753h) {
            if (noticeInfo != null) {
                if ((noticeInfo.getPersonStatus() == -1 && noticeInfo.getRecycle() == 0) || (noticeInfo.getSendTag() == 0 && noticeInfo.getStatus() == 1)) {
                    this.f69749d.m136126j(noticeInfo);
                    this.f69750e.delete(noticeInfo.getId() + "");
                    C6335d.m22919d().m23008u().mo22909i(f69738o, "personStatus -1 recycle 0 = " + noticeInfo.getId());
                } else {
                    if (noticeInfo.getExtendParam() != null && (noticeInfo.getExtendParam().getRawType() == 2 || noticeInfo.getExtendParam().getRawType() == 3)) {
                        try {
                            this.f69757l.add(C40262a.m163454g(noticeInfo));
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                    NoticeInfo noticeInfoM136093E = this.f69749d.m136093E(noticeInfo);
                    NoticeOperInfo noticeOperInfoM136164k = this.f69750e.m136164k(noticeInfo.getId() + "");
                    if (noticeInfoM136093E != null) {
                        noticeInfo.setReadStatus(noticeInfoM136093E.getReadStatus());
                        if (noticeOperInfoM136164k != null) {
                            noticeInfo.setTop(noticeOperInfoM136164k.getTop());
                            noticeInfo.setIsread(noticeOperInfoM136164k.getIsread());
                            noticeInfo.setRedDot(noticeOperInfoM136164k.getRedDot());
                            noticeInfo.setFolderId(noticeOperInfoM136164k.getFolderId());
                        }
                        noticeInfo.setImgStr(C40262a.m163454g(noticeInfo.getImgs()));
                        noticeInfo.setToNameStr(C40262a.m163454g(noticeInfo.getToNames()));
                        noticeInfo.setReplyStr(C40262a.m163454g(noticeInfo.getReply()));
                        if (!this.f69749d.m136146u0(noticeInfo, puid)) {
                            C6335d.m22919d().m23008u().mo22909i(f69738o, "!sqliteNoticeInfoListDao.update(noticeInfo)");
                            z11 = false;
                        }
                        if (noticeInfo.getFoldId() > 0 && noticeInfo.getSendTag() == 0) {
                            this.f69749d.m136148v0(noticeInfo.getFolderId(), noticeInfo.getFoldId());
                        }
                    } else if (noticeOperInfoM136164k == null) {
                        noticeInfo.setImgStr(C40262a.m163454g(noticeInfo.getImgs()));
                        noticeInfo.setToNameStr(C40262a.m163454g(noticeInfo.getToNames()));
                        noticeInfo.setReplyStr(C40262a.m163454g(noticeInfo.getReply()));
                        if (!this.f69749d.m136144s0(noticeInfo, puid)) {
                            C6335d.m22919d().m23008u().mo22909i(f69738o, "!sqliteNoticeInfoListDao.insert(noticeInfo)");
                            z11 = false;
                        }
                        if (noticeInfo.getFoldId() > 0 && noticeInfo.getSendTag() == 0) {
                            this.f69749d.m136148v0(noticeInfo.getFolderId(), noticeInfo.getFoldId());
                        }
                    }
                }
            }
        }
        this.f69753h.clear();
        return z11;
    }

    /* renamed from: M */
    public void m75094M(String mUUID) {
        this.f69759n = mUUID;
    }

    /* renamed from: N */
    public void m75095N(String type) {
        m75096O(type, "1", "1");
    }

    /* renamed from: P */
    public final void m75097P() throws SQLiteException {
        List<NoticeOperInfo> listM136163j = this.f69750e.m136163j();
        if (C33960f.m137131g(listM136163j)) {
            return;
        }
        int i11 = 0;
        for (NoticeOperInfo noticeOperInfo : listM136163j) {
            try {
                C39533e0<TData<UploadResult>> c39533e0Execute = ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74866h(m75108z(noticeOperInfo)).execute();
                if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                    TData<UploadResult> tDataM160413a = c39533e0Execute.m160413a();
                    if (tDataM160413a.getResult() == 1) {
                        UploadResult data = tDataM160413a.getData();
                        if (data != null && TextUtils.equals("delete", data.getAction())) {
                            NoticeInfo noticeInfo = new NoticeInfo();
                            noticeInfo.setId(noticeOperInfo.getId());
                            if (this.f69749d.m136132m(noticeInfo)) {
                                NoticeInfo noticeInfoM136092D = this.f69749d.m136092D(noticeOperInfo.getId(), noticeOperInfo.getSendTag());
                                if (noticeInfoM136092D.getIsread() == 0 || noticeInfoM136092D.getReadStatus() == 1) {
                                    i11++;
                                }
                            }
                            this.f69749d.m136088A0(noticeOperInfo.getId(), noticeOperInfo.getSendTag(), 1);
                        }
                        this.f69750e.delete(noticeOperInfo.getId() + "");
                        C35157c.m139515a(this.f69746a, "===deleteRecord===" + noticeOperInfo.getId() + "---" + noticeOperInfo.getIsread());
                    }
                }
                C35157c.m139515a(this.f69746a, "===uploadRecord===" + noticeOperInfo.getId() + "---" + noticeOperInfo.getIsread());
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        if (i11 > 0) {
            this.f69754i.m34278L(i11, false);
        }
    }

    /* renamed from: Q */
    public final void m75098Q() throws SQLiteException, InterruptedException {
        List<NoticeFolderOperInfo> listM136047j = this.f69751f.m136047j();
        if (C33960f.m137131g(listM136047j)) {
            return;
        }
        for (NoticeFolderOperInfo noticeFolderOperInfo : listM136047j) {
            try {
                C39533e0<TData<UploadResult>> c39533e0Execute = ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74859a(m75082A(noticeFolderOperInfo)).execute();
                if (c39533e0Execute.m160413a() != null && c39533e0Execute.m160417g()) {
                    TData<UploadResult> tDataM160413a = c39533e0Execute.m160413a();
                    if (tDataM160413a.getResult() == 1) {
                        UploadResult data = tDataM160413a.getData();
                        if (data != null && TextUtils.equals("delete", data.getAction())) {
                            C6335d.m22919d().m23008u().mo22909i(f69738o, "uploadNoticeFolder DELETE");
                            this.f69748c.delete(noticeFolderOperInfo.getId() + "");
                        }
                        this.f69751f.delete(noticeFolderOperInfo.getId() + "");
                    }
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: R */
    public final void m75099R() {
        List<NoticePraiseOperInfo> listM136173j = this.f69752g.m136173j();
        if (C33960f.m137131g(listM136173j)) {
            return;
        }
        for (NoticePraiseOperInfo noticePraiseOperInfo : listM136173j) {
            try {
                C39533e0<TData<PraiseResult>> c39533e0Execute = ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74864f(m75083B(noticePraiseOperInfo)).execute();
                if (c39533e0Execute.m160413a() != null && c39533e0Execute.m160417g() && c39533e0Execute.m160413a().getResult() == 1) {
                    this.f69752g.m136172i(noticePraiseOperInfo);
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: S */
    public final void m75100S() throws SQLiteException {
        List<NoticeInfo> listM136151x = this.f69749d.m136151x();
        if (C33960f.m137131g(listM136151x)) {
            return;
        }
        for (NoticeInfo noticeInfo : listM136151x) {
            try {
                C39533e0<TData<String>> c39533e0Execute = ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74863e(AccountManager.m97946E().m97969F().getPuid(), noticeInfo.getIdCode(), noticeInfo.getUuid()).execute();
                if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null && c39533e0Execute.m160413a().getResult() == 1 && this.f69749d.m136132m(noticeInfo)) {
                    noticeInfo.setIsread(0);
                    noticeInfo.setRedDot(0);
                    noticeInfo.setReadStatus(0);
                    this.f69749d.m136146u0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
                    NoticeOperInfo noticeOperInfoM136164k = this.f69750e.m136164k(noticeInfo.getId() + "");
                    if (noticeOperInfoM136164k != null) {
                        noticeOperInfoM136164k.setIsread(0);
                        noticeOperInfoM136164k.setRedDot(0);
                        this.f69750e.m136166n(noticeOperInfoM136164k);
                    }
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: r */
    public final void m75101r() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f69749d.m136135o() == 0) {
            C22775j0.m91370i(this.f69746a, f69741r + AccountManager.m97946E().m97969F().getPuid(), 0L);
            C22775j0.m91370i(this.f69746a, f69743t + AccountManager.m97946E().m97969F().getPuid(), 0L);
        }
    }

    /* renamed from: s */
    public NoticeFolderOperInfo m75102s(Folders folders, int status) {
        if (folders == null) {
            return null;
        }
        NoticeFolderOperInfo noticeFolderOperInfo = new NoticeFolderOperInfo();
        noticeFolderOperInfo.setId(folders.getId());
        noticeFolderOperInfo.setStatus(status);
        noticeFolderOperInfo.setInsert_time(System.currentTimeMillis());
        noticeFolderOperInfo.setPid(folders.getPid());
        noticeFolderOperInfo.setFolderName(folders.getFolderName());
        noticeFolderOperInfo.setTop(folders.getTop());
        noticeFolderOperInfo.setOrder(folders.getOrder());
        return noticeFolderOperInfo;
    }

    /* renamed from: u */
    public long m75103u() {
        return C22775j0.m91365d(this.f69746a, f69743t + AccountManager.m97946E().m97969F().getPuid(), 0L);
    }

    /* renamed from: v */
    public long m75104v() {
        return C22775j0.m91365d(this.f69746a, f69741r + AccountManager.m97946E().m97969F().getPuid(), 0L);
    }

    /* renamed from: w */
    public NoticeOperInfo m75105w(NoticeInfo noticeInfo, int status) {
        if (noticeInfo == null) {
            return null;
        }
        NoticeOperInfo noticeOperInfo = new NoticeOperInfo();
        noticeOperInfo.setId(noticeInfo.getId());
        noticeOperInfo.setStatus(status);
        noticeOperInfo.setInsert_time(System.currentTimeMillis());
        noticeOperInfo.setIdCode(noticeInfo.getIdCode());
        noticeOperInfo.setTop(noticeInfo.getTop());
        noticeOperInfo.setIsread(noticeInfo.getIsread());
        noticeOperInfo.setFolderId(noticeInfo.getFolderId());
        noticeOperInfo.setSendTag(noticeInfo.getSendTag());
        noticeOperInfo.setRedDot(noticeInfo.getRedDot());
        return noticeOperInfo;
    }

    /* renamed from: y */
    public final HashMap<String, String> m75107y(long lastTime, long lastId, boolean isFolder, String puid) {
        long jM91365d;
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", puid);
        if (isFolder) {
            map.put("lastTime", lastTime + "");
            map.put("filterFolder", "0");
            jM91365d = C22775j0.m91365d(this.f69746a, f69745v + puid, 0L);
        } else {
            map.put("maxW", Constants.DEFAULT_UIN);
            map.put("lastTime", lastTime + "");
            map.put("lastId", lastId + "");
            jM91365d = C22775j0.m91365d(this.f69746a, f69744u + puid, 0L);
        }
        if (jM91365d > 0) {
            map.put("tagTime", jM91365d + "");
        }
        return map;
    }

    /* renamed from: z */
    public final HashMap<String, String> m75108z(NoticeOperInfo info) {
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("sendTag", info.getSendTag() + "");
        if (info.getStatus() == 2) {
            map.put("delete", "1");
            map.put(C33668q.f128738h, info.getId() + "");
            map.put("sid", info.getIdCode());
            return map;
        }
        map.put(C33668q.f128738h, info.getId() + "");
        map.put("sid", info.getIdCode() + "");
        map.put("top", info.getTop() + "");
        map.put("isread", info.getIsread() + "");
        map.put("redDot", info.getRedDot() + "");
        map.put("folderId", info.getFolderId() + "");
        return map;
    }

    public C19073m(Context context) {
        this.f69746a = context;
        this.f69748c = C33655d.m136028m(context);
        this.f69749d = C33659h.m136085t(context);
        this.f69750e = C33660i.m136161l(context);
        this.f69751f = C33656e.m136045l(context);
        this.f69752g = C33661j.m136169l(context);
        this.f69754i = C8814z2.m34267t(context);
    }

    /* renamed from: a */
    public static /* synthetic */ MutableLiveData m75064a(C19073m c19073m, List list, String str, MutableLiveData mutableLiveData, C33659h c33659h) {
        int iM136147v;
        int iM136125i0;
        c19073m.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Parcelable parcelable = (Parcelable) it.next();
            if (!TextUtils.equals(str, c19073m.f69759n)) {
                return mutableLiveData;
            }
            if (parcelable instanceof NoticeInfo) {
                NoticeInfo noticeInfo = (NoticeInfo) parcelable;
                if (noticeInfo.getSendTag() == 0) {
                    if (noticeInfo.getFoldId() > 0) {
                        if (noticeInfo.getFolderId() > 0) {
                            iM136125i0 = c33659h.m136139q(noticeInfo.getFoldId(), noticeInfo.getFolderId());
                        } else {
                            iM136125i0 = c33659h.m136125i0(noticeInfo.getFoldId());
                        }
                        if (iM136125i0 <= 0) {
                            iM136125i0 = 0;
                        }
                        noticeInfo.setAllCount(iM136125i0);
                    }
                    if (noticeInfo.getFolderId() > 0) {
                        iM136147v = c33659h.m136145u(noticeInfo.getFoldId(), noticeInfo.getFolderId());
                    } else {
                        iM136147v = c33659h.m136147v(noticeInfo.getFoldId());
                    }
                    noticeInfo.setUnReadCount(iM136147v);
                }
            }
        }
        mutableLiveData.postValue(list);
        C6335d.m22919d().m23008u().mo22909i(f69738o, "loadCount--finish--" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return null;
    }

    /* renamed from: G */
    public final void m75088G(String puid) {
        try {
            C41879b.m169325b().mo91642n(this.f69746a, puid).observeForever(new g(puid));
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f69738o, " pushAiVoice error = ", e11);
        }
    }

    /* renamed from: H */
    public final void m75089H(String puid) {
        C40496a.m164886b().mo31222a(new h(puid)).execute();
    }

    /* renamed from: I */
    public void m75090I(NoticeInfo noticeInfo) {
        C40496a.m164886b().mo31222a(new f(noticeInfo)).mo31205b(new e());
    }

    /* renamed from: L */
    public LiveData<List<NoticeInfo>> m75093L(String kw2, int offset, int pageSize) {
        C6335d.m22919d().m23008u().mo22909i(f69738o, "searchNoticeInfoFromExecutor = " + kw2 + " offset = " + offset + ";pageSize = " + pageSize);
        MutableLiveData mutableLiveData = new MutableLiveData();
        f69740q.execute(new d(kw2, offset, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: O */
    public void m75096O(String type, String updateNotice, String updateFolder) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (TextUtils.isEmpty(puid) || this.f69747b) {
            return;
        }
        this.f69747b = true;
        C40496a.m164886b().mo31222a(new b(type, updateNotice, updateFolder)).mo31205b(new a(puid));
    }
}
