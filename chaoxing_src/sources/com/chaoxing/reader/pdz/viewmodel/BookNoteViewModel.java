package com.chaoxing.reader.pdz.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.reader.pdz.bean.BookNote;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p1059wq.C41224b;
import p1095xq.AbstractC41454a;
import p929rq.C39597e;
import p929rq.C39599g;
import p949sq.C40086e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookNoteViewModel extends BaseBookViewModel {

    /* renamed from: j */
    public static final String f89275j = "BookNoteViewModel";

    /* renamed from: b */
    public MediatorLiveData<List<BookNote>> f89276b;

    /* renamed from: c */
    public MediatorLiveData<BookNote> f89277c;

    /* renamed from: d */
    public MediatorLiveData<Integer> f89278d;

    /* renamed from: e */
    public MediatorLiveData<Boolean> f89279e;

    /* renamed from: f */
    public MediatorLiveData<Boolean> f89280f;

    /* renamed from: g */
    public C41224b f89281g;

    /* renamed from: h */
    public List<BookNote> f89282h;

    /* renamed from: i */
    public Comparator<BookNote> f89283i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.viewmodel.BookNoteViewModel$a */
    public class C23830a implements Observer<C40086e> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f89284a;

        public C23830a(final LiveData val$noteLiveData) {
            this.f89284a = val$noteLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C40086e bookResource) {
            BookNoteViewModel.this.f89276b.removeSource(this.f89284a);
            if (bookResource != null && bookResource.m162969o()) {
                BookNoteViewModel.this.f89282h.clear();
                BookNoteViewModel.this.f89282h.addAll((List) bookResource.m162962h());
                Collections.sort(BookNoteViewModel.this.f89282h, BookNoteViewModel.this.f89283i);
            }
            BookNoteViewModel.this.f89276b.postValue(BookNoteViewModel.this.f89282h);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.viewmodel.BookNoteViewModel$b */
    public class C23831b implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f89286a;

        /* renamed from: b */
        public final /* synthetic */ BookNote f89287b;

        public C23831b(final LiveData val$notesDeleteLiveData, final BookNote val$bookNote) {
            this.f89286a = val$notesDeleteLiveData;
            this.f89287b = val$bookNote;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean success) {
            BookNoteViewModel.this.f89277c.removeSource(this.f89286a);
            if (Boolean.TRUE == success) {
                BookNoteViewModel.this.f89277c.setValue(this.f89287b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.viewmodel.BookNoteViewModel$c */
    public class C23832c implements Observer<C40086e> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f89289a;

        /* renamed from: b */
        public final /* synthetic */ C39597e f89290b;

        /* renamed from: c */
        public final /* synthetic */ int f89291c;

        public C23832c(final LiveData val$pageNoteLiveData, final C39597e val$bookPageInfo, final int val$position) {
            this.f89289a = val$pageNoteLiveData;
            this.f89290b = val$bookPageInfo;
            this.f89291c = val$position;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C40086e bookResource) {
            BookNoteViewModel.this.f89278d.removeSource(this.f89289a);
            if (!bookResource.m162969o()) {
                this.f89290b.m160686s(3);
                C6335d.m22919d().mo22905d(BookNoteViewModel.f89275j, bookResource.m162963i());
                BookNoteViewModel.this.f89278d.setValue(-1);
                return;
            }
            this.f89290b.m160686s(2);
            List<AbstractC41454a> list = (List) bookResource.m162962h();
            this.f89290b.f143715g = list;
            BookNoteViewModel.this.f89278d.setValue(Integer.valueOf(this.f89291c));
            C6335d.m22919d().mo22905d(BookNoteViewModel.f89275j, "get page: " + this.f89290b.m160673f() + " note " + list.size());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.viewmodel.BookNoteViewModel$d */
    public class C23833d implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f89293a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC41454a f89294b;

        public C23833d(final LiveData val$noteAddLiveData, final AbstractC41454a val$note) {
            this.f89293a = val$noteAddLiveData;
            this.f89294b = val$note;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean success) {
            BookNoteViewModel.this.f89279e.removeSource(this.f89293a);
            if (success == null || !success.booleanValue()) {
                BookNoteViewModel.this.f89279e.setValue(Boolean.FALSE);
                return;
            }
            C39597e c39597eM160726h = BookNoteViewModel.this.f89267a.m160726h();
            if (c39597eM160726h == null) {
                BookNoteViewModel.this.f89279e.setValue(Boolean.FALSE);
                return;
            }
            if (c39597eM160726h.f143715g == null) {
                c39597eM160726h.f143715g = new ArrayList();
            }
            c39597eM160726h.f143715g.add(this.f89294b);
            if (BookNoteViewModel.this.m96616p(c39597eM160726h.m160673f(), c39597eM160726h.m160674g()) != -1) {
                BookNoteViewModel.this.f89279e.setValue(Boolean.FALSE);
                return;
            }
            BookNote bookNote = new BookNote();
            bookNote.setPageNo(c39597eM160726h.f143710b);
            bookNote.setPageType(c39597eM160726h.m160674g());
            bookNote.setSsid(BookNoteViewModel.this.f89267a.m160736r());
            bookNote.setTime(System.currentTimeMillis());
            BookNoteViewModel.this.f89282h.add(bookNote);
            Collections.sort(BookNoteViewModel.this.f89282h, BookNoteViewModel.this.f89283i);
            BookNoteViewModel.this.f89279e.setValue(Boolean.TRUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.viewmodel.BookNoteViewModel$e */
    public class C23834e implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f89296a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC41454a f89297b;

        public C23834e(final LiveData val$noteDeleteLiveData, final AbstractC41454a val$note) {
            this.f89296a = val$noteDeleteLiveData;
            this.f89297b = val$note;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean success) {
            C39597e c39597eM160726h;
            List<AbstractC41454a> list;
            BookNoteViewModel.this.f89280f.removeSource(this.f89296a);
            Boolean bool = Boolean.TRUE;
            if (bool != success || (c39597eM160726h = BookNoteViewModel.this.f89267a.m160726h()) == null || (list = c39597eM160726h.f143715g) == null || !list.remove(this.f89297b) || !c39597eM160726h.f143715g.isEmpty()) {
                BookNoteViewModel.this.f89280f.setValue(Boolean.FALSE);
                return;
            }
            int iM96616p = BookNoteViewModel.this.m96616p(c39597eM160726h.m160673f(), c39597eM160726h.m160674g());
            if (iM96616p >= 0 && iM96616p < BookNoteViewModel.this.f89282h.size() - 1) {
                BookNoteViewModel.this.f89282h.remove(iM96616p);
            }
            BookNoteViewModel.this.f89280f.setValue(bool);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.viewmodel.BookNoteViewModel$f */
    public class C23835f implements Comparator<BookNote> {
        public C23835f() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(BookNote note1, BookNote note2) {
            int pageType = note1.getPageType();
            int pageType2 = note2.getPageType();
            if (pageType > pageType2) {
                return 1;
            }
            if (pageType < pageType2) {
                return -1;
            }
            return Integer.compare(note1.getPageNo(), note2.getPageNo());
        }
    }

    /* renamed from: p */
    public final int m96616p(int pageNo, int pageType) {
        for (int i11 = 0; i11 < this.f89282h.size(); i11++) {
            BookNote bookNote = this.f89282h.get(i11);
            if (bookNote.getPageNo() == pageNo && bookNote.getPageType() == pageType) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: j */
    public void m96610j(AbstractC41454a note) {
        LiveData<Boolean> liveDataM166670p = this.f89281g.m166670p(note);
        this.f89279e.addSource(liveDataM166670p, new C23833d(liveDataM166670p, note));
    }

    /* renamed from: k */
    public void m96611k(BookNote bookNote) {
        LiveData<Boolean> liveDataM166672r = this.f89281g.m166672r(bookNote);
        this.f89277c.addSource(liveDataM166672r, new C23831b(liveDataM166672r, bookNote));
    }

    /* renamed from: l */
    public void m96612l(AbstractC41454a note) {
        LiveData<Boolean> liveDataM166671q = this.f89281g.m166671q(note);
        this.f89280f.addSource(liveDataM166671q, new C23834e(liveDataM166671q, note));
    }

    /* renamed from: m */
    public LiveData<BookNote> m96613m() {
        return this.f89277c;
    }

    /* renamed from: n */
    public List<BookNote> m96614n() {
        return this.f89282h;
    }

    /* renamed from: o */
    public LiveData<List<BookNote>> m96615o() {
        return this.f89276b;
    }

    /* renamed from: q */
    public int m96617q(BookNote bookNote) {
        if (bookNote != null) {
            return m96616p(bookNote.getPageNo(), bookNote.getPageType());
        }
        return -1;
    }

    /* renamed from: r */
    public LiveData<Boolean> m96618r() {
        return this.f89279e;
    }

    /* renamed from: s */
    public LiveData<Boolean> m96619s() {
        return this.f89280f;
    }

    /* renamed from: t */
    public LiveData<Integer> m96620t() {
        return this.f89278d;
    }

    /* renamed from: u */
    public void m96621u(C40086e<C39597e> resource, int position) {
        if (resource == null || resource.m162962h() == null) {
            return;
        }
        C39597e c39597eM162962h = resource.m162962h();
        if (c39597eM162962h.m160679l()) {
            C6335d.m22919d().mo22905d(f89275j, "start get page: " + c39597eM162962h.m160673f() + " note ");
            LiveData<C40086e> liveDataM166674t = this.f89281g.m166674t(c39597eM162962h);
            c39597eM162962h.m160686s(1);
            this.f89278d.addSource(liveDataM166674t, new C23832c(liveDataM166674t, c39597eM162962h, position));
        }
    }

    /* renamed from: v */
    public void m96622v() {
        LiveData<C40086e> liveDataM166673s = this.f89281g.m166673s();
        this.f89276b.addSource(liveDataM166673s, new C23830a(liveDataM166673s));
    }

    /* renamed from: w */
    public void m96623w() {
        this.f89281g.m166676v();
    }

    /* renamed from: x */
    public void m96624x(AbstractC41454a note) {
        this.f89281g.m166677w(note);
    }

    public BookNoteViewModel(@NonNull Application application, C39599g bookStorage) {
        super(application, bookStorage);
        this.f89276b = new MediatorLiveData<>();
        this.f89277c = new MediatorLiveData<>();
        this.f89278d = new MediatorLiveData<>();
        this.f89279e = new MediatorLiveData<>();
        this.f89280f = new MediatorLiveData<>();
        this.f89283i = new C23835f();
        this.f89281g = new C41224b(this.f89267a);
        this.f89282h = new ArrayList();
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.f89281g.destroy();
    }
}
