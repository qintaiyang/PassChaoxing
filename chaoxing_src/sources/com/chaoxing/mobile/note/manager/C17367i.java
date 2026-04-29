package com.chaoxing.mobile.note.manager;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.TNoteListData;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;
import p951t.C40111a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.manager.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17367i {

    /* renamed from: f */
    public static final String f62230f = "notebook_last_update_time";

    /* renamed from: g */
    public static boolean f62231g;

    /* renamed from: h */
    public static C17367i f62232h;

    /* renamed from: a */
    public Context f62233a;

    /* renamed from: b */
    public C17334f f62234b;

    /* renamed from: c */
    public long f62235c;

    /* renamed from: d */
    public boolean f62236d = true;

    /* renamed from: e */
    public int f62237e = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.i$a */
    public class a implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40499d f62238a;

        public a(final InterfaceC40499d val$callback) {
            this.f62238a = val$callback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            C17367i.this.f62237e = 0;
            boolean unused = C17367i.f62231g = false;
            InterfaceC40499d interfaceC40499d = this.f62238a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(s11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C17367i.this.f62237e = 0;
            boolean unused = C17367i.f62231g = false;
            InterfaceC40499d interfaceC40499d = this.f62238a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onError(throwable);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.i$b */
    public class b implements InterfaceC40498c<String> {
        public b() {
        }

        /* renamed from: a */
        public String m67536a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean unused = C17367i.f62231g = true;
            C17367i.this.f62237e = 0;
            ArrayList arrayList = new ArrayList();
            C17367i.this.m67533k(arrayList);
            C17367i.this.m67534l(arrayList);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return C40111a.f146200j;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM67536a = m67536a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM67536a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.i$c */
    public class c implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f62241a;

        /* renamed from: b */
        public final /* synthetic */ Class f62242b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public c(final Type[] val$args, final Class val$raw) {
            this.f62241a = val$args;
            this.f62242b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f62241a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f62242b;
        }
    }

    /* renamed from: f */
    public static synchronized C17367i m67527f(Context context) {
        try {
            if (f62232h == null) {
                f62232h = new C17367i(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f62232h;
    }

    /* renamed from: i */
    public static ParameterizedType m67528i(final Class raw, final Type... args) {
        return new c(args, raw);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0187  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m67529e(NoteBook noteBook) {
        boolean z11;
        String strM135959g;
        String pcid = noteBook.getPcid();
        if (TextUtils.isEmpty(pcid)) {
            pcid = "0";
        }
        String str = pcid;
        if (noteBook.getEditStatus() == 2 && noteBook.getCanSync() == 1) {
            this.f62236d = false;
            return;
        }
        String strM86669Ed = C21883s.m86669Ed(this.f62233a, noteBook.getCid(), noteBook.getName(), str, noteBook.getOpenedState(), noteBook.getTop(), noteBook.getSort(), noteBook.getEditStatus() == 2, noteBook.getFriendsGroupIds(), noteBook.getCircleGroupIds(), noteBook.getVersion(), noteBook.getIntroduce(), noteBook.getUsersGroupId(), noteBook.getDeptIds(), null, noteBook.getLogo(), noteBook.getAuthorName(), noteBook.getCategory());
        try {
            strM135959g = C33627c.m135959g(strM86669Ed);
            C6335d.m22919d().mo22909i("noteBookUpload", "url111==" + strM86669Ed + "---sort=" + noteBook.getSort());
        } catch (Exception e11) {
            e = e11;
        }
        if (TextUtils.isEmpty(strM135959g)) {
            this.f62236d = false;
            return;
        }
        JSONObject jSONObject = new JSONObject(strM135959g);
        if (jSONObject.optInt("result", 0) == 1) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                String strOptString = jSONObjectOptJSONObject.optString("action");
                if (TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("notebook");
                    int iOptInt = jSONObjectOptJSONObject2.optInt("version");
                    long jOptLong = jSONObjectOptJSONObject2.optLong("updateTime");
                    String strOptString2 = jSONObjectOptJSONObject2.optString("tag");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        try {
                            String strOptString3 = new JSONObject(strOptString2).optString(C17342n.f61919C);
                            if (!TextUtils.isEmpty(strOptString3)) {
                                noteBook.setAuthorName(strOptString3);
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    noteBook.setVersion(iOptInt);
                    noteBook.setUpdateTime(jOptLong);
                    this.f62234b.m67190S(noteBook);
                } else if ("update".equals(strOptString)) {
                    NoteBook noteBook2 = (NoteBook) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.optString("notebook"), NoteBook.class);
                    if (noteBook2 != null && !TextUtils.isEmpty(noteBook2.getCid())) {
                        String tag = noteBook2.getTag();
                        if (!TextUtils.isEmpty(tag)) {
                            try {
                                String strOptString4 = new JSONObject(tag).optString(C17342n.f61919C);
                                if (!TextUtils.isEmpty(strOptString4)) {
                                    noteBook.setAuthorName(strOptString4);
                                }
                            } catch (JSONException unused2) {
                            }
                        }
                        this.f62234b.m67190S(noteBook2);
                    }
                } else if ("delete".equals(strOptString)) {
                    this.f62234b.m67197a0(noteBook);
                }
                z11 = false;
            } catch (Exception e12) {
                e = e12;
                e.printStackTrace();
                z11 = true;
                this.f62236d = (this.f62236d || z11) ? false : true;
            }
        } else {
            z11 = true;
        }
        this.f62236d = (this.f62236d || z11) ? false : true;
    }

    /* renamed from: h */
    public void m67531h(InterfaceC40499d callback) {
        if (f62231g) {
            return;
        }
        C40496a.m164887c().mo31222a(new b()).mo31205b(new a(callback));
    }

    /* renamed from: j */
    public final void m67532j(NoteBook serverNoteBook, NoteBook localNoteBook) {
        if (serverNoteBook == null) {
            return;
        }
        if (serverNoteBook.getDeleted() == 1) {
            if (localNoteBook != null) {
                this.f62234b.m67197a0(localNoteBook);
            }
        } else {
            if (localNoteBook == null) {
                this.f62236d = this.f62236d && this.f62234b.m67190S(serverNoteBook);
                return;
            }
            if (localNoteBook.getEditStatus() != 0) {
                m67529e(localNoteBook);
            } else if (serverNoteBook.getVersion() > localNoteBook.getVersion()) {
                serverNoteBook.setCid(localNoteBook.getCid());
                this.f62236d = this.f62236d && this.f62234b.m67190S(serverNoteBook);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [boolean] */
    /* renamed from: k */
    public final boolean m67533k(List<NoteBook> noteBookList) {
        String strM135959g;
        TNoteListData tNoteListData;
        noteBookList.clear();
        this.f62235c = C22775j0.m91365d(this.f62233a, f62230f + AccountManager.m97946E().m97969F().getPuid(), 0L);
        int i11 = 0;
        int pageCount = 1;
        boolean z11 = true;
        while (i11 < pageCount) {
            if (!m67530g()) {
                this.f62236d = false;
                return false;
            }
            i11++;
            String strM87022d6 = C21883s.m87022d6(this.f62233a, this.f62235c + "", i11 + "", "20");
            try {
                strM135959g = C33627c.m135959g(strM87022d6);
                C6335d.m22919d().mo22909i("noteBookUpload", "url222==" + strM87022d6);
                C6335d.m22919d().mo22909i("noteBookUpload", "response222==" + strM135959g);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (!TextUtils.isEmpty(strM135959g)) {
                JSONObject jSONObject = new JSONObject(strM135959g);
                if (jSONObject.optInt("result", 0) != 0 && (tNoteListData = (TNoteListData) C41243d.m166798a().m107936s(jSONObject.optString("data"), m67528i(TNoteListData.class, NoteBook.class))) != null) {
                    List list = tNoteListData.getList();
                    if (tNoteListData.getList() == null || tNoteListData.getList().isEmpty()) {
                        if (i11 == 1 && this.f62237e < 3 && tNoteListData.getRealCount() - this.f62234b.m67213l() > 0) {
                            this.f62237e++;
                            C22775j0.m91372k(this.f62233a, f62230f + AccountManager.m97946E().m97969F().getPuid());
                            noteBookList = m67533k(noteBookList);
                            return noteBookList;
                        }
                    }
                    if (list != null) {
                        noteBookList.addAll(list);
                    }
                    pageCount = tNoteListData.getPageCount();
                    if (i11 == pageCount) {
                        this.f62235c = tNoteListData.getLastUpdateTime();
                    }
                }
            }
            z11 = false;
        }
        return z11;
    }

    /* renamed from: l */
    public final void m67534l(List<NoteBook> noteBookList) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        List<NoteBook> listM67219o = this.f62234b.m67219o();
        if (noteBookList != null) {
            Iterator<NoteBook> it = noteBookList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NoteBook next = it.next();
                if (!m67530g()) {
                    this.f62236d = false;
                    break;
                }
                if (listM67219o != null) {
                    for (NoteBook noteBook : listM67219o) {
                        if (TextUtils.equals(noteBook.getCid(), next.getCid())) {
                            m67532j(next, noteBook);
                            listM67219o.remove(noteBook);
                            break;
                        }
                    }
                }
                m67532j(next, null);
            }
        }
        Iterator<NoteBook> it2 = listM67219o.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            NoteBook next2 = it2.next();
            if (!m67530g()) {
                this.f62236d = false;
                break;
            } else if (next2.getEditStatus() != 0) {
                m67529e(next2);
            }
        }
        if (this.f62236d) {
            C22775j0.m91370i(this.f62233a, f62230f + AccountManager.m97946E().m97969F().getPuid(), Long.valueOf(this.f62235c));
        }
    }

    public C17367i(Context context) {
        this.f62233a = context;
        this.f62234b = C17334f.m67173u(context);
    }

    /* renamed from: g */
    public final boolean m67530g() {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (!TextUtils.isEmpty(uid) && !"guest".equals(uid)) {
            return true;
        }
        return false;
    }
}
