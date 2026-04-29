package p548ek;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.note.EditRecord;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.TShareNoteDataList;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.util.C18588f;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import fk.InterfaceC33095a;
import fk.InterfaceC33096b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p047bk.C2986a;
import p1063wv.C41243d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ek.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C32825f {

    /* renamed from: a */
    public static C32825f f126528a = new C32825f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$a */
    public class a implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126529a;

        public a(final MediatorLiveData val$liveData) {
            this.f126529a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> data) {
            MediatorLiveData mediatorLiveData = this.f126529a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(data);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$a0 */
    public class a0 implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126531a;

        public a0(final MediatorLiveData val$liveData) {
            this.f126531a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            MediatorLiveData mediatorLiveData = this.f126531a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(noteBook);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$b */
    public class b implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126533a;

        public b(final MediatorLiveData val$liveData) {
            this.f126533a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> data) {
            MediatorLiveData mediatorLiveData = this.f126533a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(data);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$b0 */
    public class b0 implements InterfaceC40498c<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ Context f126535a;

        /* renamed from: b */
        public final /* synthetic */ String f126536b;

        public b0(final Context val$context, final String val$defaultNoteBookCid) {
            this.f126535a = val$context;
            this.f126536b = val$defaultNoteBookCid;
        }

        /* renamed from: a */
        public NoteBook m133611a() {
            NoteBook noteBook;
            NBSRunnableInstrumentation.preRunMethod(this);
            EditRecord editRecordM73073a = C18588f.m73073a(this.f126535a, 1);
            NoteBook noteBookM67177D = null;
            if (editRecordM73073a != null) {
                String info_json = editRecordM73073a.getInfo_json();
                if (!C26117w.m106867s(info_json)) {
                    try {
                        NoteBook noteBook2 = (NoteBook) C41243d.m166798a().m107935r(info_json, NoteBook.class);
                        if (noteBook2 == null) {
                            String cid = editRecordM73073a.getCid();
                            if (!"-1".equals(cid) && !TextUtils.isEmpty(cid)) {
                                noteBook2 = C17334f.m67173u(this.f126535a).m67176C(cid);
                            } else {
                                noteBook2 = new NoteBook();
                                try {
                                    noteBook2.setCid("");
                                } catch (Exception unused) {
                                }
                            }
                        }
                        noteBookM67177D = noteBook2;
                    } catch (Exception unused2) {
                    }
                } else {
                    String cid2 = editRecordM73073a.getCid();
                    if (!"-1".equals(cid2) && !TextUtils.isEmpty(cid2)) {
                        noteBook = C17334f.m67173u(this.f126535a).m67176C(cid2);
                    } else {
                        noteBook = new NoteBook();
                        noteBook.setCid("");
                    }
                    noteBookM67177D = noteBook;
                }
            } else if (!TextUtils.isEmpty(this.f126536b)) {
                noteBookM67177D = C17334f.m67173u(this.f126535a).m67177D(null, this.f126536b);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67177D;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM133611a = m133611a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM133611a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$c */
    public class c implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126538a;

        public c(final MediatorLiveData val$liveData) {
            this.f126538a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            MediatorLiveData mediatorLiveData = this.f126538a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(o11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$c0 */
    public class c0 implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126540a;

        public c0(final MediatorLiveData val$liveData) {
            this.f126540a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            MediatorLiveData mediatorLiveData = this.f126540a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(noteBook);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$d */
    public class d implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ Note f126542a;

        /* renamed from: b */
        public final /* synthetic */ Context f126543b;

        public d(final Note val$note, final Context val$context) {
            this.f126542a = val$note;
            this.f126543b = val$context;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f126542a == null) {
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            try {
                Boolean boolValueOf = Boolean.valueOf(C17337i.m67293t(this.f126543b).m67305P(this.f126542a));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolValueOf;
            } catch (Exception e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$d0 */
    public class d0 implements InterfaceC40498c<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f126545a;

        /* renamed from: b */
        public final /* synthetic */ boolean f126546b;

        /* renamed from: c */
        public final /* synthetic */ Context f126547c;

        public d0(final NoteBook val$noteBook, final boolean val$isSync, final Context val$context) {
            this.f126545a = val$noteBook;
            this.f126546b = val$isSync;
            this.f126547c = val$context;
        }

        /* renamed from: a */
        public NoteBook m133613a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f126545a == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            if (this.f126546b) {
                C17334f.m67173u(this.f126547c).m67190S(this.f126545a);
            } else {
                C17334f.m67173u(this.f126547c).m67189R(this.f126545a);
            }
            NoteBook noteBook = this.f126545a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBook;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM133613a = m133613a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM133613a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$e */
    public class e implements InterfaceC40499d<Note> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126549a;

        public e(final MediatorLiveData val$liveData) {
            this.f126549a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            MediatorLiveData mediatorLiveData = this.f126549a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(note);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$e0 */
    public class e0 implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126551a;

        public e0(final MediatorLiveData val$liveData) {
            this.f126551a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void noteBook) {
            MediatorLiveData mediatorLiveData = this.f126551a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$f */
    public class f implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ Note f126553a;

        /* renamed from: b */
        public final /* synthetic */ Context f126554b;

        public f(final Note val$note, final Context val$context) {
            this.f126553a = val$note;
            this.f126554b = val$context;
        }

        /* renamed from: a */
        public Note m133616a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (this.f126553a == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            C17337i.m67293t(this.f126554b).m67295F(this.f126553a);
            Note note = this.f126553a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return note;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM133616a = m133616a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM133616a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$f0 */
    public class f0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ Note f126556a;

        /* renamed from: b */
        public final /* synthetic */ boolean f126557b;

        /* renamed from: c */
        public final /* synthetic */ Context f126558c;

        public f0(final Note val$note, final boolean val$isSync, final Context val$context) {
            this.f126556a = val$note;
            this.f126557b = val$isSync;
            this.f126558c = val$context;
        }

        /* renamed from: a */
        public Void m133617a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f126556a == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            try {
                if (this.f126557b) {
                    C17335g.m67238p(this.f126558c).m67249L(this.f126556a);
                } else {
                    C17335g.m67238p(this.f126558c).m67246I(this.f126556a);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM133617a = m133617a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM133617a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$g */
    public class g implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126560a;

        public g(final MediatorLiveData val$liveData) {
            this.f126560a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            MediatorLiveData mediatorLiveData = this.f126560a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(o11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$g0 */
    public class g0 implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ String f126562a;

        /* renamed from: b */
        public final /* synthetic */ Context f126563b;

        public g0(final String val$noteCid, final Context val$context) {
            this.f126562a = val$noteCid;
            this.f126563b = val$context;
        }

        /* renamed from: a */
        public Note m133618a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(this.f126562a)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            Note noteM67335w = C17337i.m67293t(this.f126563b).m67335w(this.f126562a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM67335w;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM133618a = m133618a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM133618a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$h */
    public class h implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ Note f126565a;

        /* renamed from: b */
        public final /* synthetic */ Context f126566b;

        public h(final Note val$note, final Context val$context) {
            this.f126565a = val$note;
            this.f126566b = val$context;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (this.f126565a == null) {
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            C17335g.m67238p(this.f126566b).m67243F(this.f126565a);
            Boolean bool2 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$h0 */
    public class h0 implements InterfaceC40499d<List<Note>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126568a;

        public h0(final MediatorLiveData val$liveData) {
            this.f126568a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Note> list) {
            MediatorLiveData mediatorLiveData = this.f126568a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(list);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$i */
    public class i implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126570a;

        public i(final MediatorLiveData val$liveData) {
            this.f126570a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            MediatorLiveData mediatorLiveData = this.f126570a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(o11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$i0 */
    public class i0 implements InterfaceC40498c<List<Note>> {

        /* renamed from: a */
        public final /* synthetic */ Context f126572a;

        /* renamed from: b */
        public final /* synthetic */ String f126573b;

        public i0(final Context val$context, final String val$releateId) {
            this.f126572a = val$context;
            this.f126573b = val$releateId;
        }

        /* renamed from: a */
        public List<Note> m133620a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Note> listM67267r = C17335g.m67238p(this.f126572a).m67267r(5, this.f126573b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM67267r;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Note> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Note> listM133620a = m133620a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM133620a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$j */
    public class j implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ Context f126575a;

        /* renamed from: b */
        public final /* synthetic */ String f126576b;

        public j(final Context val$context, final String val$noteCid) {
            this.f126575a = val$context;
            this.f126576b = val$noteCid;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Note noteM67335w = C17337i.m67293t(this.f126575a).m67335w(this.f126576b);
                if (noteM67335w != null) {
                    Boolean boolValueOf = Boolean.valueOf(C17337i.m67293t(this.f126575a).m67305P(noteM67335w));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return boolValueOf;
                }
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            } catch (Exception e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$j0 */
    public class j0 implements InterfaceC40499d<Double> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126578a;

        public j0(final MediatorLiveData val$liveData) {
            this.f126578a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Double d11) {
            MediatorLiveData mediatorLiveData = this.f126578a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(d11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22909i("ShareRange", "-----onError----notebookCid---" + throwable.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$k */
    public class k implements InterfaceC40499d<Integer> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126580a;

        public k(final MediatorLiveData val$liveData) {
            this.f126580a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer integer) {
            MediatorLiveData mediatorLiveData = this.f126580a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(integer);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$k0 */
    public class k0 implements InterfaceC40498c<Double> {

        /* renamed from: a */
        public final /* synthetic */ String f126582a;

        /* renamed from: b */
        public final /* synthetic */ Context f126583b;

        public k0(final String val$notebookCid, final Context val$context) {
            this.f126582a = val$notebookCid;
            this.f126583b = val$context;
        }

        /* renamed from: a */
        public Double m133623a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(this.f126582a)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            Double dValueOf = Double.valueOf(C17337i.m67293t(this.f126583b).m67333u(this.f126582a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return dValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Double doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Double dM133623a = m133623a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return dM133623a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$l */
    public class l implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126585a;

        public l(final MediatorLiveData val$liveData) {
            this.f126585a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            MediatorLiveData mediatorLiveData = this.f126585a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(o11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$l0 */
    public class l0 implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126587a;

        public l0(final MediatorLiveData val$liveData) {
            this.f126587a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            String cid;
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("-----onComplete----noteBook---");
            if (noteBook == null) {
                cid = "";
            } else {
                cid = noteBook.getCid();
            }
            sb2.append(cid);
            abstractC6346oM23008u.mo22909i("ShareRange", sb2.toString());
            MediatorLiveData mediatorLiveData = this.f126587a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(noteBook);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22909i("ShareRange", "-----onError----notebookCid---" + throwable.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$m */
    public class m implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ Context f126589a;

        /* renamed from: b */
        public final /* synthetic */ Note f126590b;

        public m(final Context val$context, final Note val$note) {
            this.f126589a = val$context;
            this.f126590b = val$note;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Boolean boolValueOf = Boolean.valueOf(C17337i.m67293t(this.f126589a).m67307R(this.f126590b));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolValueOf;
            } catch (Exception e11) {
                e11.printStackTrace();
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$m0 */
    public class m0 implements InterfaceC40498c<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ String f126592a;

        /* renamed from: b */
        public final /* synthetic */ Context f126593b;

        public m0(final String val$notebookCid, final Context val$context) {
            this.f126592a = val$notebookCid;
            this.f126593b = val$context;
        }

        /* renamed from: a */
        public NoteBook m133625a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(this.f126592a)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            NoteBook noteBookM67176C = C17334f.m67173u(this.f126593b).m67176C(this.f126592a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67176C;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM133625a = m133625a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM133625a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$n */
    public class n implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126595a;

        public n(final MediatorLiveData val$liveData) {
            this.f126595a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            MediatorLiveData mediatorLiveData = this.f126595a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(o11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$n0 */
    public class n0 implements InterfaceC40499d<Integer> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126597a;

        public n0(final MediatorLiveData val$liveData) {
            this.f126597a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer integer) {
            MediatorLiveData mediatorLiveData = this.f126597a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(integer);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$o */
    public class o implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ Context f126599a;

        /* renamed from: b */
        public final /* synthetic */ NoteBook f126600b;

        public o(final Context val$context, final NoteBook val$noteBook) {
            this.f126599a = val$context;
            this.f126600b = val$noteBook;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17334f.m67173u(this.f126599a).m67196Z(this.f126600b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$o0 */
    public class o0 implements InterfaceC40498c<Integer> {

        /* renamed from: a */
        public final /* synthetic */ Context f126602a;

        public o0(final Context val$context) {
            this.f126602a = val$context;
        }

        /* renamed from: a */
        public Integer m133627a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numValueOf = Integer.valueOf(C17334f.m67173u(this.f126602a).m67213l());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM133627a = m133627a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM133627a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$p */
    public class p implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126604a;

        public p(final MediatorLiveData val$liveData) {
            this.f126604a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            MediatorLiveData mediatorLiveData = this.f126604a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(o11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$q */
    public class q implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ Context f126606a;

        /* renamed from: b */
        public final /* synthetic */ String f126607b;

        public q(final Context val$context, final String val$noteBookCid) {
            this.f126606a = val$context;
            this.f126607b = val$noteBookCid;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17334f.m67173u(this.f126606a).m67199c0(this.f126607b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$r */
    public class r implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126609a;

        public r(final MediatorLiveData val$liveData) {
            this.f126609a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            MediatorLiveData mediatorLiveData = this.f126609a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(o11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$s */
    public class s implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ Context f126611a;

        public s(final Context val$context) {
            this.f126611a = val$context;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17335g.m67238p(this.f126611a).m67248K();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$t */
    public class t implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126613a;

        public t(final MediatorLiveData val$liveData) {
            this.f126613a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            MediatorLiveData mediatorLiveData = this.f126613a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(o11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$u */
    public class u implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ Context f126615a;

        /* renamed from: b */
        public final /* synthetic */ Note f126616b;

        public u(final Context val$context, final Note val$note) {
            this.f126615a = val$context;
            this.f126616b = val$note;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17335g.m67238p(this.f126615a).m67246I(this.f126616b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$v */
    public class v implements InterfaceC40499d<Note> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126618a;

        public v(final MediatorLiveData val$liveData) {
            this.f126618a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            MediatorLiveData mediatorLiveData = this.f126618a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(note);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$w */
    public class w implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126620a;

        public w(final MediatorLiveData val$liveData) {
            this.f126620a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean o11) {
            MediatorLiveData mediatorLiveData = this.f126620a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(o11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$x */
    public class x implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Context f126622a;

        /* renamed from: b */
        public final /* synthetic */ String f126623b;

        public x(final Context val$context, final String val$cid) {
            this.f126622a = val$context;
            this.f126623b = val$cid;
        }

        /* renamed from: a */
        public Boolean m133630a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(C17334f.m67173u(this.f126622a).m67192U(this.f126623b));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM133630a = m133630a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM133630a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.f$y */
    public class y implements InterfaceC40499d<Note> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126625a;

        public y(final MediatorLiveData val$liveData) {
            this.f126625a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            MediatorLiveData mediatorLiveData = this.f126625a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(note);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.f$z */
    public class z implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ String f126627a;

        /* renamed from: b */
        public final /* synthetic */ Context f126628b;

        public z(final String val$noteCid, final Context val$context) {
            this.f126627a = val$noteCid;
            this.f126628b = val$context;
        }

        /* renamed from: a */
        public Note m133632a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(this.f126627a)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            Note noteM67271v = C17335g.m67238p(this.f126628b).m67271v(this.f126627a);
            if (noteM67271v == null) {
                noteM67271v = C17337i.m67293t(this.f126628b).m67335w(this.f126627a);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM67271v;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM133632a = m133632a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM133632a;
        }
    }

    /* renamed from: j */
    public static C32825f m133578j() {
        return f126528a;
    }

    /* renamed from: A */
    public MediatorLiveData<Object> m133579A(Note note, Context context) {
        MediatorLiveData<Object> mediatorLiveData = new MediatorLiveData<>();
        C40496a.m164886b().mo31222a(new m(context, note)).mo31205b(new l(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: B */
    public LiveData<NoteBook> m133580B(Context context, NoteBook noteBook, boolean isSync) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new d0(noteBook, isSync, context)).mo31205b(new c0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: C */
    public MediatorLiveData<TData<String>> m133581C(String noteCid, Context context) {
        MediatorLiveData<TData<String>> mediatorLiveData = new MediatorLiveData<>();
        if (TextUtils.isEmpty(noteCid)) {
            return mediatorLiveData;
        }
        C17373o.m67576n(context).m67579j(noteCid, new b(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: D */
    public MediatorLiveData<TData<String>> m133582D(String noteBookCid, Context context) {
        MediatorLiveData<TData<String>> mediatorLiveData = new MediatorLiveData<>();
        if (TextUtils.isEmpty(noteBookCid)) {
            return mediatorLiveData;
        }
        C17373o.m67576n(context).m67580k(noteBookCid, new a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: b */
    public Note m133584b(Note selectedNote) {
        Note note = new Note();
        note.setCid(selectedNote.getCid());
        note.setNotebookCid(selectedNote.getNotebookCid());
        note.setEditStatus(selectedNote.getEditStatus());
        note.setIsNewNote(selectedNote.getIsNewNote());
        note.setIsRtf(selectedNote.getIsRtf());
        note.setCategory(selectedNote.getCategory());
        note.setTag(selectedNote.getTag());
        note.setExtension(selectedNote.getExtension());
        return note;
    }

    /* renamed from: c */
    public ArrayList<Note> m133585c(List<Note> listSelectedNote) {
        ArrayList<Note> arrayList = new ArrayList<>();
        if (listSelectedNote != null && !listSelectedNote.isEmpty()) {
            Iterator<Note> it = listSelectedNote.iterator();
            while (it.hasNext()) {
                arrayList.add(m133584b(it.next()));
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public ArrayList<Note> m133586d(List<NoteInfo> listSelectedNote) {
        ArrayList<Note> arrayList = new ArrayList<>();
        if (listSelectedNote != null && !listSelectedNote.isEmpty()) {
            Iterator<NoteInfo> it = listSelectedNote.iterator();
            while (it.hasNext()) {
                arrayList.add(m133584b(it.next()));
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public MediatorLiveData<Object> m133587e(Context context) {
        MediatorLiveData<Object> mediatorLiveData = new MediatorLiveData<>();
        C40496a.m164886b().mo31222a(new s(context)).mo31205b(new r(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: g */
    public LiveData<Integer> m133589g(Context context) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new o0(context)).mo31205b(new n0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: h */
    public LiveData<Note> m133590h(Context context, String noteCid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new z(noteCid, context)).mo31205b(new y(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: i */
    public LiveData<NoteBook> m133591i(Context context, String defaultNoteBookCid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new b0(context, defaultNoteBookCid)).mo31205b(new a0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: k */
    public LiveData<Double> m133592k(Context context, String notebookCid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new k0(notebookCid, context)).mo31205b(new j0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: l */
    public LiveData<Note> m133593l(Context context, String noteCid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new g0(noteCid, context)).mo31205b(new v(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: m */
    public LiveData<NoteBook> m133594m(Context context, String notebookCid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new m0(notebookCid, context)).mo31205b(new l0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: n */
    public LiveData<List<Note>> m133595n(Context context, String releateId) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new i0(context, releateId)).mo31205b(new h0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: o */
    public LiveData<Integer> m133596o(Context context) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C17373o.m67576n(context).m67583o(new k(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: p */
    public LiveData<C32518b<TShareNoteDataList>> m133597p(String puid, String fpuid, String notebookCid, String noteCids, int getDetail, String kw2, int contSize, int maxW, int page, int pageSize) {
        return ((InterfaceC33096b) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33096b.class)).m134474e(puid, fpuid, notebookCid, noteCids, getDetail, kw2, contSize, maxW, page, pageSize);
    }

    /* renamed from: q */
    public LiveData<C32518b<TDataList<NoteBook>>> m133598q(String puid, String fpuid, String notebookCid, String lastValue, int pageSize) {
        return ((InterfaceC33096b) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33096b.class)).m134476g(puid, fpuid, notebookCid, lastValue, pageSize);
    }

    /* renamed from: r */
    public MediatorLiveData<Boolean> m133599r(Context context, String cid) {
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        C40496a.m164886b().mo31222a(new x(context, cid)).mo31205b(new w(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: s */
    public MediatorLiveData<Note> m133600s(Note note, Context context) {
        MediatorLiveData<Note> mediatorLiveData = new MediatorLiveData<>();
        C40496a.m164886b().mo31222a(new f(note, context)).mo31205b(new e(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: t */
    public MediatorLiveData<Object> m133601t(Note note, Context context) {
        MediatorLiveData<Object> mediatorLiveData = new MediatorLiveData<>();
        C40496a.m164886b().mo31222a(new h(note, context)).mo31205b(new g(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: u */
    public LiveData<Void> m133602u(Context context, Note note, boolean isSync) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new f0(note, isSync, context)).mo31205b(new e0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: v */
    public MediatorLiveData<Object> m133603v(Note note, Context context) {
        MediatorLiveData<Object> mediatorLiveData = new MediatorLiveData<>();
        C40496a.m164886b().mo31222a(new d(note, context)).mo31205b(new c(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: w */
    public MediatorLiveData<Object> m133604w(String noteCid, Context context) {
        MediatorLiveData<Object> mediatorLiveData = new MediatorLiveData<>();
        C40496a.m164886b().mo31222a(new j(context, noteCid)).mo31205b(new i(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: x */
    public MediatorLiveData<Object> m133605x(NoteBook noteBook, Context context) {
        MediatorLiveData<Object> mediatorLiveData = new MediatorLiveData<>();
        C40496a.m164886b().mo31222a(new o(context, noteBook)).mo31205b(new n(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: y */
    public MediatorLiveData<Object> m133606y(String noteBookCid, Context context) {
        MediatorLiveData<Object> mediatorLiveData = new MediatorLiveData<>();
        C40496a.m164886b().mo31222a(new q(context, noteBookCid)).mo31205b(new p(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: z */
    public MediatorLiveData<Object> m133607z(Context context, Note note) {
        MediatorLiveData<Object> mediatorLiveData = new MediatorLiveData<>();
        C40496a.m164886b().mo31222a(new u(context, note)).mo31205b(new t(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: a */
    public LiveData<C32518b<TData<String>>> m133583a() {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134404B(AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: f */
    public LiveData<C32518b<TData<String>>> m133588f(Note note) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134468y(note.getCid(), 1, AccountManager.m97946E().m97969F().getPuid());
    }
}
