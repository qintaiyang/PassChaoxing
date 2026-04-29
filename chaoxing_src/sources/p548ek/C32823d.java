package p548ek;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.note.C17385s;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.HeJiData;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.HeJiResult;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.notify.bean.TListNewData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import es.C32898p;
import fk.InterfaceC33095a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p678j9.C35095f;
import p678j9.C35109t;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ek.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C32823d {

    /* renamed from: a */
    public static C32823d f126512a = new C32823d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.d$a */
    public class a implements InterfaceC40499d<ArrayList<HeJiData>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126513a;

        public a(final MediatorLiveData val$liveData) {
            this.f126513a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<HeJiData> parcelables) {
            MediatorLiveData mediatorLiveData = this.f126513a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(parcelables);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MediatorLiveData mediatorLiveData = this.f126513a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.d$b */
    public class b implements InterfaceC40498c<ArrayList<HeJiData>> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f126515a;

        /* renamed from: b */
        public final /* synthetic */ Context f126516b;

        public b(final NoteBook val$mNoteBook, final Context val$context) {
            this.f126515a = val$mNoteBook;
            this.f126516b = val$context;
        }

        /* renamed from: a */
        public ArrayList<HeJiData> m133563a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<HeJiData> arrayList = new ArrayList<>();
            if (this.f126515a == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return arrayList;
            }
            List<NoteBook> listM67226s = C17334f.m67173u(this.f126516b).m67226s(this.f126515a.getCid());
            C32823d.this.m133558s(listM67226s);
            if (listM67226s != null && !listM67226s.isEmpty()) {
                boolean zM133549i = C32823d.this.m133549i(listM67226s);
                for (int i11 = 0; i11 < listM67226s.size(); i11++) {
                    NoteBook noteBook = listM67226s.get(i11);
                    if (zM133549i) {
                        noteBook.setSort(i11 + 1);
                    }
                    noteBook.setLevel(1);
                    ArrayList<HeJiData> arrayListM133553n = C32823d.this.m133553n(this.f126516b, noteBook, 2);
                    if (arrayListM133553n != null) {
                        noteBook.setChildList(arrayListM133553n);
                    }
                    HeJiData heJiData = new HeJiData();
                    heJiData.setType(1);
                    heJiData.setNotebook(noteBook);
                    arrayList.add(heJiData);
                }
                if (zM133549i) {
                    new C17385s(this.f126516b).m67705v(listM67226s);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<HeJiData> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<HeJiData> arrayListM133563a = m133563a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM133563a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.d$c */
    public class c implements Comparator<NoteBook> {
        public c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(NoteBook lp2, NoteBook rp2) {
            if (lp2.getSort() == rp2.getSort()) {
                if (lp2.getUpdateTime() == rp2.getUpdateTime()) {
                    return 0;
                }
                if (lp2.getUpdateTime() <= rp2.getUpdateTime()) {
                    return 1;
                }
                return -1;
            }
            if (lp2.getSort() > rp2.getSort()) {
                return 1;
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.d$d */
    public class d implements Comparator<Note> {
        public d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Note lp2, Note rp2) {
            if (lp2.getSort() == rp2.getSort()) {
                if (lp2.getUpdateTime() == rp2.getUpdateTime()) {
                    return 0;
                }
                if (lp2.getUpdateTime() <= rp2.getUpdateTime()) {
                    return 1;
                }
                return -1;
            }
            if (lp2.getSort() > rp2.getSort()) {
                return 1;
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.d$e */
    public class e implements Comparator<Parcelable> {
        public e() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Parcelable lp2, Parcelable rp2) {
            double sort;
            long updateTime;
            double sort2 = 0.0d;
            long updateTime2 = 0;
            if (lp2 instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) lp2;
                sort = noteBook.getSort();
                updateTime = noteBook.getUpdateTime();
            } else if (lp2 instanceof Note) {
                Note note = (Note) lp2;
                sort = note.getSort();
                updateTime = note.getUpdateTime();
            } else {
                sort = 0.0d;
                updateTime = 0;
            }
            if (rp2 instanceof NoteBook) {
                NoteBook noteBook2 = (NoteBook) rp2;
                sort2 = noteBook2.getSort();
                updateTime2 = noteBook2.getUpdateTime();
            } else if (rp2 instanceof Note) {
                Note note2 = (Note) rp2;
                sort2 = note2.getSort();
                updateTime2 = note2.getUpdateTime();
            }
            if (sort != sort2) {
                return sort > sort2 ? 1 : -1;
            }
            if (updateTime == updateTime2) {
                return 0;
            }
            return updateTime > updateTime2 ? -1 : 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.d$f */
    public class f implements InterfaceC40499d<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ long f126521a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f126522b;

        public f(final long val$time, final MediatorLiveData val$liveData) {
            this.f126521a = val$time;
            this.f126522b = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoteBook> noteBooks) {
            C6335d.m22919d().mo22909i("mObjList", "------time44444444-------" + (System.currentTimeMillis() - this.f126521a));
            if (noteBooks == null) {
                noteBooks = new ArrayList<>();
            }
            MediatorLiveData mediatorLiveData = this.f126522b;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(noteBooks);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.d$g */
    public class g implements InterfaceC40498c<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ String f126524a;

        /* renamed from: b */
        public final /* synthetic */ Context f126525b;

        public g(final String val$kw, final Context val$context) {
            this.f126524a = val$kw;
            this.f126525b = val$context;
        }

        /* renamed from: a */
        public List<NoteBook> m133568a() {
            List<NoteBook> listM67200d0;
            String name;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(this.f126524a)) {
                listM67200d0 = C17334f.m67173u(this.f126525b).m67223q(5);
            } else {
                listM67200d0 = C17334f.m67173u(this.f126525b).m67200d0(5, this.f126524a);
            }
            if (listM67200d0 != null && !listM67200d0.isEmpty()) {
                for (NoteBook noteBook : listM67200d0) {
                    if (TextUtils.isEmpty(noteBook.getAuthorName()) && !TextUtils.isEmpty(noteBook.getTag()) && noteBook.getCategory() == 5) {
                        try {
                            name = new JSONObject(noteBook.getTag()).optString(C17342n.f61919C);
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                            name = null;
                        }
                        if (TextUtils.isEmpty(name)) {
                            name = AccountManager.m97946E().m97969F().getName();
                        }
                        noteBook.setAuthorName(name);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM67200d0;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoteBook> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoteBook> listM133568a = m133568a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM133568a;
        }
    }

    /* renamed from: g */
    public boolean m133547g(List<Note> noteList) {
        for (int i11 = 0; i11 < noteList.size(); i11++) {
            Note note = noteList.get(i11);
            if (note.getSort() == 0.0d) {
                return true;
            }
            for (int i12 = 0; i12 < noteList.size(); i12++) {
                Note note2 = noteList.get(i12);
                if (i11 != i12 && note2.getSort() == note.getSort()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: h */
    public boolean m133548h(List<Parcelable> noteList) {
        return false;
    }

    /* renamed from: i */
    public boolean m133549i(List<NoteBook> noteList) {
        for (int i11 = 0; i11 < noteList.size(); i11++) {
            if (noteList.get(i11).getSort() == 0.0d) {
                return true;
            }
            for (int i12 = 0; i12 < noteList.size(); i12++) {
                NoteBook noteBook = noteList.get(i12);
                if (i11 != i12 && noteBook.getSort() == noteBook.getSort()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: k */
    public static C32823d m133542k() {
        return f126512a;
    }

    /* renamed from: c */
    public LiveData<C32518b<TData<NoteBook>>> m133543c(String puid, String id2, String name, String pcid, int openedState, int top2, double sort, int delete, String friendsGroupIds, String circleGroupIds, int version, String introduce, String usersGroupId, String deptIds, String tag, String logo, String authorname, String category) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134460q(puid, id2, name, pcid, openedState, top2, sort, delete, friendsGroupIds, circleGroupIds, version, introduce, usersGroupId, deptIds, tag, logo, authorname, category);
    }

    /* renamed from: d */
    public LiveData<C32518b<TData<PraiseResult>>> m133544d(String puid, String relationId) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134469z(puid, relationId);
    }

    /* renamed from: e */
    public LiveData<C32518b<TData<PraiseResult>>> m133545e(String puid, String relationId) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134461r(puid, relationId);
    }

    /* renamed from: f */
    public LiveData<C35109t<TData<String>>> m133546f(String puid) {
        return ((InterfaceC33095a) C35095f.m139223e(C2986a.f3177c).m140461n(C32898p.m133724f()).m140462o(InterfaceC33095a.class)).m134433c(puid);
    }

    /* renamed from: j */
    public LiveData<C32518b<TListNewData<NoteBook>>> m133550j(String puid, int pageSize, String updateTime, String kw2) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134459p(puid, pageSize, updateTime, kw2);
    }

    /* renamed from: l */
    public LiveData<C32518b<TData<HeJiResult>>> m133551l(String puid, String cid, int maxW) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134434c0(puid, cid, maxW);
    }

    /* renamed from: m */
    public LiveData<C32518b<TData<HeJiResult>>> m133552m(String puid, String cid, int maxW, int anonymous) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134443h(puid, cid, maxW, anonymous);
    }

    /* renamed from: n */
    public final ArrayList<HeJiData> m133553n(Context context, NoteBook noteBook, int level) {
        ArrayList arrayList = new ArrayList();
        List<NoteBook> listM67226s = C17334f.m67173u(context).m67226s(noteBook.getCid());
        if (listM67226s != null && !listM67226s.isEmpty()) {
            Iterator<NoteBook> it = listM67226s.iterator();
            while (it.hasNext()) {
                it.next().setHejiLevel(level);
            }
            arrayList.addAll(listM67226s);
        }
        List<Note> listM67337y = C17337i.m67293t(context).m67337y(noteBook.getCid());
        if (listM67337y != null && !listM67337y.isEmpty()) {
            for (int i11 = 0; i11 < listM67337y.size(); i11++) {
                Note note = listM67337y.get(i11);
                ContentItems contentItems = new ContentItems(context);
                contentItems.setContentText(note.getContent());
                note.setTextContent(contentItems.createTitle());
                note.setImgs(contentItems.getAllNoteImages());
                note.setHejiLevel(level);
            }
            arrayList.addAll(listM67337y);
        }
        m133560u(arrayList);
        boolean zM133548h = m133548h(arrayList);
        if (zM133548h) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                Parcelable parcelable = (Parcelable) arrayList.get(i12);
                if (parcelable instanceof NoteBook) {
                    ((NoteBook) parcelable).setSort(i12 + 1);
                } else if (parcelable instanceof Note) {
                    ((Note) parcelable).setSort(i12 + 1);
                }
            }
            if (zM133548h) {
                new C17385s(context).m67705v(arrayList);
            }
        }
        ArrayList<HeJiData> arrayList2 = new ArrayList<>();
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            Parcelable parcelable2 = (Parcelable) arrayList.get(i13);
            if (parcelable2 instanceof NoteBook) {
                NoteBook noteBook2 = (NoteBook) parcelable2;
                ArrayList<HeJiData> arrayListM133553n = m133553n(context, noteBook2, level + 1);
                if (arrayListM133553n != null) {
                    noteBook2.setChildList(arrayListM133553n);
                }
                HeJiData heJiData = new HeJiData();
                heJiData.setType(1);
                heJiData.setNotebook(noteBook2);
                arrayList2.add(heJiData);
            } else if (parcelable2 instanceof Note) {
                Note note2 = (Note) parcelable2;
                NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(note2);
                noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
                noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
                noteInfoConvertFromNote.setTextContent(note2.getTextContent());
                noteInfoConvertFromNote.setImgs(note2.getImgs());
                noteInfoConvertFromNote.setHejiLevel(note2.getHejiLevel());
                HeJiData heJiData2 = new HeJiData();
                heJiData2.setType(2);
                heJiData2.setNote(noteInfoConvertFromNote);
                arrayList2.add(heJiData2);
            }
        }
        return arrayList2;
    }

    /* renamed from: o */
    public LiveData<ArrayList<HeJiData>> m133554o(Context context, NoteBook mNoteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new b(mNoteBook, context)).mo31205b(new a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: p */
    public LiveData<List<NoteBook>> m133555p(Context context, String kw2) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new g(kw2, context)).mo31205b(new f(System.currentTimeMillis(), mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: q */
    public LiveData<C32518b<TData<String>>> m133556q(String puid, String noteCids, String notebookCid) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134449k(puid, noteCids, notebookCid);
    }

    /* renamed from: r */
    public LiveData<C32518b<TDataList<NoteInfo>>> m133557r(String puid, String notebookCid, String kw2, int page, int pageSize, int maxW) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134455n(puid, notebookCid, kw2, page, pageSize, maxW);
    }

    /* renamed from: s */
    public final void m133558s(List<NoteBook> noteBooks) {
        Collections.sort(noteBooks, new c());
    }

    /* renamed from: t */
    public final void m133559t(List<Note> notes) {
        Collections.sort(notes, new d());
    }

    /* renamed from: u */
    public final void m133560u(List<Parcelable> notes) {
        Collections.sort(notes, new e());
    }

    /* renamed from: v */
    public LiveData<C35109t<TData<String>>> m133561v(String puid, String cidStr, String notebookCid) {
        return ((InterfaceC33095a) C35095f.m139223e(C2986a.f3177c).m140461n(C32898p.m133724f()).m140462o(InterfaceC33095a.class)).m134405C(puid, cidStr, notebookCid);
    }
}
