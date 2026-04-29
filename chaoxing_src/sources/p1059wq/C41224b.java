package p1059wq;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.pdz.bean.BookNote;
import gr.C33384d;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p1095xq.AbstractC41454a;
import p1131yq.C41757d;
import p929rq.C39597e;
import p929rq.C39599g;
import p949sq.AbstractC40082a;
import p949sq.C40084c;
import p949sq.C40086e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41224b extends AbstractC40082a {

    /* renamed from: f */
    public static final String f149664f = "b";

    /* renamed from: e */
    public C41225c f149665e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wq.b$a */
    public class a extends C40084c.e<C40086e> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f149666a;

        public a(final MutableLiveData val$liveData) {
            this.f149666a = val$liveData;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            this.f149666a.postValue(C40086e.m162957c(e11.getMessage()));
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C40086e mo96465a() throws Exception {
            C41224b.this.m166675u();
            List<Map<String, Object>> listM166709o = C41224b.this.f149665e.m166709o();
            if (listM166709o == null) {
                return C40086e.m162957c("get book note null");
            }
            ArrayList arrayList = new ArrayList();
            for (Map<String, Object> map : listM166709o) {
                BookNote bookNote = new BookNote();
                if (map.containsKey("pageNum")) {
                    bookNote.setPageNo(Integer.parseInt((String) map.get("pageNum")));
                }
                if (map.containsKey("pageType")) {
                    bookNote.setPageType(((Integer) map.get("pageType")).intValue());
                }
                if (map.containsKey("datetime")) {
                    bookNote.setTime(((Long) map.get("datetime")).longValue());
                }
                arrayList.add(bookNote);
            }
            return C40086e.m162960f(arrayList);
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(C40086e resource) {
            this.f149666a.postValue(resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wq.b$b */
    public class b extends C40084c.e<C40086e> {

        /* renamed from: a */
        public final /* synthetic */ C39597e f149668a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f149669b;

        public b(final C39597e val$pageInfo, final MutableLiveData val$liveData) {
            this.f149668a = val$pageInfo;
            this.f149669b = val$liveData;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            this.f149669b.setValue(C40086e.m162957c(e11.getMessage()));
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C40086e mo96465a() throws Exception {
            C41224b.this.m166675u();
            List<C41757d> listM166710p = C41224b.this.f149665e.m166710p(this.f149668a.f143710b + "", this.f149668a.f143709a + "", this.f149668a.m160671d().x, this.f149668a.m160671d().y);
            if (listM166710p == null) {
                return C40086e.m162957c(String.format("get page:%d note null", Integer.valueOf(this.f149668a.m160673f())));
            }
            ArrayList arrayList = new ArrayList();
            Iterator<C41757d> it = listM166710p.iterator();
            while (it.hasNext()) {
                AbstractC41454a abstractC41454aM168858a = it.next().m168858a();
                if (abstractC41454aM168858a != null) {
                    arrayList.add(abstractC41454aM168858a);
                }
            }
            return C40086e.m162960f(arrayList);
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(C40086e resource) {
            this.f149669b.setValue(resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wq.b$c */
    public class c extends C40084c.e<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC41454a f149671a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f149672b;

        public c(final AbstractC41454a val$note, final MutableLiveData val$liveData) {
            this.f149671a = val$note;
            this.f149672b = val$liveData;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            this.f149672b.setValue(Boolean.FALSE);
            C6335d.m22919d().mo22905d(C41224b.f149664f, "add note error: " + e11.getMessage());
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo96465a() throws Exception {
            if (C41224b.this.f146078a.m160726h() == null || this.f149671a == null) {
                return Boolean.FALSE;
            }
            C41224b.this.m166675u();
            C41757d c41757dMo167798e = this.f149671a.mo167798e();
            c41757dMo167798e.f151402a = String.valueOf(C41224b.this.f146078a.m160726h().f143710b);
            c41757dMo167798e.f151403b = String.valueOf(C41224b.this.f146078a.m160726h().f143709a);
            boolean zM166697c = C41224b.this.f149665e.m166697c(c41757dMo167798e);
            if (zM166697c) {
                this.f149671a.mo167804k(c41757dMo167798e.f151417p);
            }
            return Boolean.valueOf(zM166697c);
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(Boolean aBoolean) {
            this.f149672b.setValue(aBoolean);
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            String str = C41224b.f149664f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("add note ");
            sb2.append(aBoolean.booleanValue() ? "success" : "fail");
            abstractC6346oM22919d.mo22905d(str, sb2.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wq.b$d */
    public class d extends C40084c.e<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC41454a f149674a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f149675b;

        public d(final AbstractC41454a val$note, final MutableLiveData val$liveData) {
            this.f149674a = val$note;
            this.f149675b = val$liveData;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            this.f149675b.setValue(Boolean.FALSE);
            C6335d.m22919d().mo22905d(C41224b.f149664f, "delete note error: " + e11.getMessage());
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo96465a() throws Exception {
            if (C41224b.this.f146078a.m160726h() == null || this.f149674a == null) {
                return Boolean.FALSE;
            }
            C41224b.this.m166675u();
            C41757d c41757dMo167798e = this.f149674a.mo167798e();
            c41757dMo167798e.f151402a = String.valueOf(C41224b.this.f146078a.m160726h().f143710b);
            c41757dMo167798e.f151403b = String.valueOf(C41224b.this.f146078a.m160726h().f143709a);
            return Boolean.valueOf(C41224b.this.f149665e.m166714t(c41757dMo167798e));
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(Boolean aBoolean) {
            this.f149675b.setValue(aBoolean);
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            String str = C41224b.f149664f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("delete note ");
            sb2.append(aBoolean.booleanValue() ? "success" : "fail");
            abstractC6346oM22919d.mo22905d(str, sb2.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wq.b$e */
    public class e extends C40084c.e<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ BookNote f149677a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f149678b;

        public e(final BookNote val$pageNote, final MutableLiveData val$liveData) {
            this.f149677a = val$pageNote;
            this.f149678b = val$liveData;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            this.f149678b.setValue(Boolean.FALSE);
            C6335d.m22919d().mo22905d(C41224b.f149664f, "delete page notes error: " + e11.getMessage());
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo96465a() throws Exception {
            if (this.f149677a == null) {
                return Boolean.FALSE;
            }
            C41224b.this.m166675u();
            return Boolean.valueOf(C41224b.this.f149665e.m166716v(this.f149677a.getPageNo() + "", this.f149677a.getPageType() + ""));
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(Boolean aBoolean) {
            this.f149678b.setValue(aBoolean);
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            String str = C41224b.f149664f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("delete page notes ");
            sb2.append(aBoolean.booleanValue() ? "success" : "fail");
            abstractC6346oM22919d.mo22905d(str, sb2.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wq.b$f */
    public class f extends C40084c.e<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC41454a f149680a;

        public f(final AbstractC41454a val$note) {
            this.f149680a = val$note;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo96465a() throws Exception {
            if (C41224b.this.f146078a.m160726h() == null || this.f149680a == null) {
                return Boolean.FALSE;
            }
            C41224b.this.m166675u();
            C41757d c41757dMo167798e = this.f149680a.mo167798e();
            c41757dMo167798e.f151402a = String.valueOf(C41224b.this.f146078a.m160726h().f143710b);
            c41757dMo167798e.f151403b = String.valueOf(C41224b.this.f146078a.m160726h().f143709a);
            boolean zM166694C = C41224b.this.f149665e.m166694C(c41757dMo167798e);
            if (zM166694C) {
                this.f149680a.mo167804k(c41757dMo167798e.f151417p);
            }
            return Boolean.valueOf(zM166694C);
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            C6335d.m22919d().mo22905d(C41224b.f149664f, "save note error: " + e11.getMessage());
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(Boolean aBoolean) {
            String str;
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            String str2 = C41224b.f149664f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("save note ");
            if (aBoolean.booleanValue()) {
                str = "success";
            } else {
                str = "fail";
            }
            sb2.append(str);
            abstractC6346oM22919d.mo22905d(str2, sb2.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wq.b$g */
    public class g extends C40084c.e<Boolean> {
        public g() {
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo96465a() throws Exception {
            C41224b.this.m166675u();
            return Boolean.valueOf(C41224b.this.f149665e.m166717w());
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            C6335d.m22919d().mo22905d(C41224b.f149664f, "save all note error: " + e11.getMessage());
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(Boolean aBoolean) {
            String str;
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            String str2 = C41224b.f149664f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("save all note ");
            if (aBoolean.booleanValue()) {
                str = "success";
            } else {
                str = "fail";
            }
            sb2.append(str);
            abstractC6346oM22919d.mo22905d(str2, sb2.toString());
        }
    }

    /* renamed from: u */
    public final synchronized void m166675u() {
        try {
            String strM160736r = (this.f146078a.m160741w() || this.f146078a.m160736r() != null) ? this.f146078a.m160736r() : C33384d.m135286c(this.f146078a.m160721c().getBookPath());
            if (this.f149665e == null) {
                C41225c c41225c = new C41225c(strM160736r, this.f146078a.m160741w() ? this.f146078a.m160725g().getBookName() : this.f146078a.m160721c().getTitle());
                this.f149665e = c41225c;
                c41225c.m166719y(this.f146078a.m160729k());
                this.f149665e.m166720z(CReader.get().getCallback().getCReaderPublicDir());
            }
            if (!this.f149665e.m166712r()) {
                String cReaderCurUserRootDir = CReader.get().getCallback().getCReaderCurUserRootDir();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(cReaderCurUserRootDir);
                String str = File.separator;
                sb2.append(str);
                sb2.append("note");
                String string = sb2.toString();
                File file = new File(string);
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.f149665e.m166713s(string + str + strM160736r + C41225c.f149684w);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: p */
    public LiveData<Boolean> m166670p(AbstractC41454a note) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f146079b.m162946d(new c(note, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: q */
    public LiveData<Boolean> m166671q(AbstractC41454a note) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f146079b.m162946d(new d(note, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: r */
    public LiveData<Boolean> m166672r(BookNote pageNote) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f146079b.m162946d(new e(pageNote, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: s */
    public LiveData<C40086e> m166673s() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f146079b.m162946d(new a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: t */
    public LiveData<C40086e> m166674t(C39597e pageInfo) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f146079b.m162946d(new b(pageInfo, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: v */
    public void m166676v() {
        this.f146079b.m162946d(new g());
    }

    /* renamed from: w */
    public void m166677w(AbstractC41454a note) {
        this.f146079b.m162946d(new f(note));
    }

    public C41224b(C39599g bookStorage) {
        super(bookStorage);
    }
}
