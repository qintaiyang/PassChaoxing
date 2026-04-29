package com.chaoxing.mobile.note.manager;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.note.DataListBean;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteVersion;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26110p;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;
import p678j9.C35095f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.manager.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17366h {

    /* renamed from: e */
    public static C17366h f62220e;

    /* renamed from: a */
    public Context f62221a;

    /* renamed from: b */
    public C17337i f62222b;

    /* renamed from: c */
    public boolean f62223c = false;

    /* renamed from: d */
    public List<InterfaceC40499d<Integer>> f62224d = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.h$a */
    public class a implements InterfaceC40499d<Integer> {
        public a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer integer) {
            C26110p.m106690a(C17366h.this.f62221a.getApplicationContext(), "---HasNoteSyncLoader----check---onComplete====");
            if (!C17366h.this.f62224d.isEmpty()) {
                for (InterfaceC40499d interfaceC40499d : C17366h.this.f62224d) {
                    if (interfaceC40499d != null) {
                        interfaceC40499d.onComplete(integer);
                    }
                }
            }
            C17366h.this.f62224d.clear();
            C17366h.this.f62223c = false;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C26110p.m106690a(C17366h.this.f62221a.getApplicationContext(), "---HasNoteSyncLoader----check---onError====" + tr2.getMessage());
            if (!C17366h.this.f62224d.isEmpty()) {
                for (InterfaceC40499d interfaceC40499d : C17366h.this.f62224d) {
                    if (interfaceC40499d != null) {
                        interfaceC40499d.onError(tr2);
                    }
                }
            }
            C17366h.this.f62224d.clear();
            C17366h.this.f62223c = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.h$b */
    public class b implements InterfaceC40498c<Integer> {
        public b() {
        }

        /* renamed from: a */
        public Integer m67522a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17366h.this.f62223c = true;
            Integer numValueOf = Integer.valueOf(C17366h.this.m67520h());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM67522a = m67522a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM67522a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.h$c */
    public class c extends C2815a<TData<DataListBean<NoteVersion>>> {
        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.h$d */
    public class d implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f62228a;

        /* renamed from: b */
        public final /* synthetic */ Class f62229b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public d(final Type[] val$args, final Class val$raw) {
            this.f62228a = val$args;
            this.f62229b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f62228a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f62229b;
        }
    }

    /* renamed from: g */
    public static synchronized C17366h m67516g(Context context) {
        try {
            if (f62220e == null) {
                f62220e = new C17366h(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f62220e;
    }

    /* renamed from: i */
    public static ParameterizedType m67517i(final Class raw, final Type... args) {
        return new d(args, raw);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        r5 = false;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m67518e(List<NoteVersion> listNoteVersion, List<Note> listLocalChanged) {
        boolean z11;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        while (i12 < listNoteVersion.size()) {
            NoteVersion noteVersion = listNoteVersion.get(i12);
            int i13 = 0;
            while (true) {
                if (i13 >= listLocalChanged.size()) {
                    break;
                }
                Note note = listLocalChanged.get(i13);
                long updateTime = note.getUpdateTime() / 1000;
                long updateTime2 = noteVersion.getUpdateTime() / 1000;
                if (!TextUtils.equals(noteVersion.getNoteCid(), note.getCid())) {
                    i13++;
                } else if (noteVersion.getDeleted() != 1 && updateTime2 <= updateTime) {
                    listNoteVersion.remove(noteVersion);
                    i12--;
                    z11 = true;
                } else {
                    listLocalChanged.remove(note);
                }
            }
            if (!z11) {
                if (noteVersion.getDeleted() != 1) {
                    arrayList.add(noteVersion.getNoteCid());
                } else if (this.f62222b.m67335w(noteVersion.getNoteCid()) == null) {
                    listNoteVersion.remove(noteVersion);
                    i12--;
                } else {
                    arrayList.add(noteVersion.getNoteCid());
                }
            }
            i12++;
        }
        List<Note> listM67334v = this.f62222b.m67334v(arrayList);
        if (!listM67334v.isEmpty()) {
            while (i11 < listNoteVersion.size()) {
                NoteVersion noteVersion2 = listNoteVersion.get(i11);
                Iterator<Note> it = listM67334v.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Note next = it.next();
                        if (TextUtils.equals(noteVersion2.getNoteCid(), next.getCid())) {
                            if (noteVersion2.getVersion() <= next.getVersion()) {
                                listNoteVersion.remove(noteVersion2);
                                arrayList.remove(noteVersion2.getNoteCid());
                                i11--;
                            }
                        }
                    }
                }
                i11++;
            }
        }
        C6335d.m22919d().mo22935D("calculateCount... listNeedUpdate = " + arrayList.size());
        return arrayList.size();
    }

    /* renamed from: f */
    public void m67519f(InterfaceC40499d<Integer> jobCallback) {
        C26110p.m106690a(this.f62221a.getApplicationContext(), "---HasNoteSyncLoader----check---");
        if (!this.f62224d.contains(jobCallback)) {
            this.f62224d.add(jobCallback);
        }
        if (!this.f62223c) {
            C40496a.m164887c().mo31222a(new b()).mo31205b(new a());
            return;
        }
        C26110p.m106690a(this.f62221a.getApplicationContext(), "---HasNoteSyncLoader----check---isLoading====" + this.f62223c);
    }

    public C17366h(Context context) {
        this.f62221a = context;
        this.f62222b = C17337i.m67293t(context);
    }

    /* renamed from: h */
    public final int m67520h() throws SQLiteException {
        C6335d.m22919d().mo22935D("getNoteVersionList...");
        List<Note> listM67294A = this.f62222b.m67294A();
        int iM67328o = this.f62222b.m67328o();
        int size = listM67294A.size();
        C26110p.m106690a(this.f62221a.getApplicationContext(), "---HasNoteSyncLoader----getNoteVersionList====count====" + size + "----allCountLocal==" + iM67328o);
        Context context = this.f62221a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C17374p.f62280m);
        sb2.append(AccountManager.m97946E().m97969F().getPuid());
        long jM91365d = C22775j0.m91365d(context, sb2.toString(), 0L);
        String strM87262t6 = C21883s.m87262t6(jM91365d + "", C22775j0.m91367f(this.f62221a, C17374p.f62281n + AccountManager.m97946E().m97969F().getPuid(), ""), "500", 1);
        C26110p.m106690a(this.f62221a.getApplicationContext(), "---HasNoteSyncLoader----getNoteVersionList====url====" + strM87262t6);
        try {
            String strM139179k = C35095f.m139230l(strM87262t6).m139277n().m139179k();
            if (!TextUtils.isEmpty(strM139179k)) {
                TData tData = (TData) C41243d.m166798a().m107936s(strM139179k, new c().m2969g());
                if (tData.getResult() == 1 && tData.getData() != null && ((DataListBean) tData.getData()).getList() != null) {
                    int realCount = ((DataListBean) tData.getData()).getRealCount();
                    int size2 = listM67294A.size() + iM67328o;
                    C26110p.m106690a(this.f62221a.getApplicationContext(), "---HasNoteSyncLoader----getNoteVersionList====realCount====" + realCount + "---size===" + size2 + "---allCountLocal===" + iM67328o);
                    if (realCount - size2 <= 99 && size2 - realCount <= 99) {
                        size += m67518e(((DataListBean) tData.getData()).getList(), listM67294A);
                        C26110p.m106690a(this.f62221a.getApplicationContext(), "---HasNoteSyncLoader----getNoteVersionList====count====" + size);
                        return size;
                    }
                    return 100;
                }
            }
            return size;
        } catch (Exception e11) {
            e11.printStackTrace();
            return size;
        }
    }
}
