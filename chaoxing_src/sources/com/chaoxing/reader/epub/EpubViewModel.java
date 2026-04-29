package com.chaoxing.reader.epub;

import android.app.Application;
import android.graphics.Rect;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.core.util.C6774c;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.C23521c;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.C23609a;
import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.animation.PageMode;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.chaoxing.reader.epub.widget.DocumentPager;
import com.chaoxing.reader.p262db.Preference;
import com.chaoxing.reader.p262db.ReadingRecord;
import com.chaoxing.reader.pdz.C23823c;
import com.chaoxing.reader.statistics.C23870a;
import com.chaoxing.reader.util.C23893r;
import com.chaoxing.reader.util.FontUtil;
import com.chaoxing.router.reader.bean.CBook;
import com.google.gson.Gson;
import ie.C33960f;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import p863pq.C39126b;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubViewModel extends AndroidViewModel {

    /* renamed from: C */
    public static final String f87777C = "EPUB_READER";

    /* renamed from: A */
    public WeakReference<BottomBar> f87778A;

    /* renamed from: B */
    public WeakReference<C23618b> f87779B;

    /* renamed from: a */
    public final Gson f87780a;

    /* renamed from: b */
    public final C23669p f87781b;

    /* renamed from: c */
    public final Set<Integer> f87782c;

    /* renamed from: d */
    public final Set<C23692w1> f87783d;

    /* renamed from: e */
    public final Set<Bookmark> f87784e;

    /* renamed from: f */
    public final C23688v0 f87785f;

    /* renamed from: g */
    public final C23714y1 f87786g;

    /* renamed from: h */
    public final C23666o f87787h;

    /* renamed from: i */
    public InterfaceC23599e f87788i;

    /* renamed from: j */
    public final MediatorLiveData<C23717z1<C23691w0>> f87789j;

    /* renamed from: k */
    public final MediatorLiveData<C23717z1<C23691w0>> f87790k;

    /* renamed from: l */
    public final MutableLiveData<String[]> f87791l;

    /* renamed from: m */
    public final LiveData<C23717z1<C23691w0>> f87792m;

    /* renamed from: n */
    public final MediatorLiveData<C23717z1<C23691w0>> f87793n;

    /* renamed from: o */
    public final MediatorLiveData<C23717z1<C23691w0>> f87794o;

    /* renamed from: p */
    public final MediatorLiveData<Preference> f87795p;

    /* renamed from: q */
    public final MediatorLiveData<C23717z1<Boolean>> f87796q;

    /* renamed from: r */
    public final MediatorLiveData<ReadingRecord> f87797r;

    /* renamed from: s */
    public final MediatorLiveData<C23717z1<Object[]>> f87798s;

    /* renamed from: t */
    public final MediatorLiveData<C23717z1<Object[]>> f87799t;

    /* renamed from: u */
    public final MediatorLiveData<C23717z1<C23682t0>> f87800u;

    /* renamed from: v */
    public final MediatorLiveData<C23717z1<EpubPage>> f87801v;

    /* renamed from: w */
    public final MediatorLiveData<C23717z1<C23672q>> f87802w;

    /* renamed from: x */
    public final MediatorLiveData<C23717z1<Object[]>> f87803x;

    /* renamed from: y */
    public final MediatorLiveData<C23717z1<Object[]>> f87804y;

    /* renamed from: z */
    public int f87805z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubViewModel$a */
    public class C23595a implements Observer<Preference> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f87806a;

        public C23595a(final LiveData val$preferenceLiveData) {
            this.f87806a = val$preferenceLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Preference preference) {
            EpubViewModel.this.f87795p.removeSource(this.f87806a);
            EpubViewModel.this.f87795p.postValue(preference);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubViewModel$b */
    public class C23596b implements Observer<ReadingRecord> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f87808a;

        public C23596b(final LiveData val$readingRecordLiveData) {
            this.f87808a = val$readingRecordLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ReadingRecord readingRecord) {
            EpubViewModel.this.f87797r.removeSource(this.f87808a);
            EpubViewModel.this.f87797r.postValue(readingRecord);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubViewModel$c */
    public class C23597c implements Observer<C23717z1<Object[]>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f87810a;

        public C23597c(final LiveData val$liveData) {
            this.f87810a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C23717z1<Object[]> resource) {
            if (resource.m95817h()) {
                return;
            }
            EpubViewModel.this.f87803x.removeSource(this.f87810a);
            EpubViewModel.this.f87803x.postValue(resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubViewModel$d */
    public class C23598d implements Observer<C23717z1<Object[]>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f87812a;

        public C23598d(final LiveData val$liveData) {
            this.f87812a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C23717z1<Object[]> resource) {
            if (resource.m95817h()) {
                return;
            }
            EpubViewModel.this.f87804y.removeSource(this.f87812a);
            EpubViewModel.this.f87804y.postValue(resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubViewModel$e */
    public interface InterfaceC23599e {
        void onComplete();
    }

    /* renamed from: c0 */
    public int[] m95256c0() {
        int[] iArr = new int[2];
        if (m95276u().m95578o().m95358l() == PageMode.SLIDE.ordinal()) {
            if (C23893r.m97229g(this.f87778A) && C23893r.m97229g(this.f87778A.get())) {
                iArr[0] = this.f87778A.get().getPageNo();
                iArr[1] = this.f87778A.get().getPageCount();
                return iArr;
            }
        } else if (C23893r.m97229g(this.f87779B) && C23893r.m97229g(this.f87779B.get())) {
            iArr[0] = this.f87779B.get().m95441s();
            iArr[1] = this.f87779B.get().m95439q();
        }
        return iArr;
    }

    /* renamed from: p0 */
    public void m95267p0(Bookmark bookmark) {
        m95269q0(bookmark, false);
    }

    /* renamed from: c */
    public static /* synthetic */ void m95214c(EpubViewModel epubViewModel, LiveData liveData, C23717z1 c23717z1) {
        if (c23717z1 != null) {
            epubViewModel.getClass();
            if (c23717z1.m95817h()) {
                return;
            }
        }
        epubViewModel.f87796q.removeSource(liveData);
        epubViewModel.f87796q.postValue(c23717z1);
    }

    /* renamed from: f */
    public static /* synthetic */ void m95217f(EpubViewModel epubViewModel, C23609a c23609a, int i11) {
        if (epubViewModel.f87788i == null || epubViewModel.f87785f.m95340d() + epubViewModel.f87786g.m95340d() != 0) {
            return;
        }
        epubViewModel.f87788i.onComplete();
    }

    /* renamed from: h */
    public static /* synthetic */ void m95219h(EpubViewModel epubViewModel, LiveData liveData, C23717z1 c23717z1) {
        if (c23717z1 != null) {
            epubViewModel.getClass();
            if (!c23717z1.m95817h()) {
                epubViewModel.f87798s.removeSource(liveData);
            }
        }
        epubViewModel.f87798s.postValue(c23717z1);
    }

    /* renamed from: A */
    public MediatorLiveData<C23717z1<EpubPage>> m95228A() {
        return this.f87801v;
    }

    /* renamed from: B */
    public MediatorLiveData<C23717z1<Object[]>> m95229B() {
        return this.f87804y;
    }

    /* renamed from: C */
    public MediatorLiveData<C23717z1<Object[]>> m95230C() {
        return this.f87798s;
    }

    /* renamed from: D */
    public LiveData<C23717z1<C23691w0>> m95231D() {
        return this.f87790k;
    }

    /* renamed from: E */
    public MediatorLiveData<Preference> m95232E() {
        return this.f87795p;
    }

    /* renamed from: F */
    public MediatorLiveData<ReadingRecord> m95233F() {
        return this.f87797r;
    }

    /* renamed from: H */
    public int m95235H() {
        return this.f87785f.m95340d() + this.f87786g.m95340d();
    }

    /* renamed from: I */
    public LiveData<C23717z1<C23691w0>> m95236I() {
        return this.f87794o;
    }

    /* renamed from: J */
    public LiveData<C23717z1<C23691w0>> m95237J() {
        return this.f87793n;
    }

    /* renamed from: K */
    public MediatorLiveData<C23717z1<Object[]>> m95238K() {
        return this.f87799t;
    }

    /* renamed from: L */
    public void m95239L() {
        final LiveData<C23717z1<Boolean>> liveDataM95628g = this.f87785f.m95628g(getApplication(), this.f87781b);
        this.f87796q.addSource(liveDataM95628g, new Observer() { // from class: com.chaoxing.reader.epub.i1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EpubViewModel.m95214c(this.f88034a, liveDataM95628g, (C23717z1) obj);
            }
        });
    }

    /* renamed from: N */
    public final boolean m95241N() {
        return !this.f87782c.isEmpty();
    }

    /* renamed from: R */
    public void m95245R(Catalog catalog) {
        LiveData<C23717z1<Object[]>> liveDataM95629h = this.f87785f.m95629h(catalog);
        this.f87803x.addSource(liveDataM95629h, new C23597c(liveDataM95629h));
    }

    /* renamed from: S */
    public void m95246S() {
        final LiveData<C23717z1<C23691w0>> liveDataM95545g = this.f87787h.m95545g(getApplication(), this.f87781b.m95567d().getId());
        this.f87789j.addSource(liveDataM95545g, new Observer() { // from class: com.chaoxing.reader.epub.z0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EpubViewModel.m95213b(this.f88401a, liveDataM95545g, (C23717z1) obj);
            }
        });
    }

    /* renamed from: U */
    public void m95248U() {
        if (this.f87805z != this.f87781b.m95572i().fileId) {
            this.f87805z = this.f87781b.m95572i().fileId;
            this.f87791l.setValue(new String[]{this.f87781b.m95567d().getId(), String.valueOf(this.f87781b.m95572i().fileId)});
        }
    }

    /* renamed from: X */
    public void m95251X() {
        final LiveData<C23717z1<C23691w0>> liveDataM95547i = this.f87787h.m95547i(getApplication(), this.f87781b.m95567d().getId());
        this.f87790k.addSource(liveDataM95547i, new Observer() { // from class: com.chaoxing.reader.epub.e1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EpubViewModel.m95223l(this.f88016a, liveDataM95547i, (C23717z1) obj);
            }
        });
    }

    /* renamed from: Y */
    public void m95252Y(Bookmark bookmark) {
        if (this.f87784e.isEmpty()) {
            this.f87784e.add(bookmark.copy());
            this.f87804y.addSource(this.f87785f.m95633l(bookmark), new C23598d(this.f87785f.m95633l(bookmark)));
        }
    }

    /* renamed from: f0 */
    public void m95258f0() {
        this.f87791l.setValue(new String[]{this.f87781b.m95567d().getId(), String.valueOf(this.f87781b.m95572i().fileId)});
    }

    /* renamed from: g0 */
    public void m95259g0(Bookmark bookmark) {
        for (Bookmark bookmark2 : this.f87784e) {
            if (bookmark2.location(bookmark)) {
                this.f87784e.remove(bookmark2);
                return;
            }
        }
    }

    /* renamed from: h0 */
    public void m95260h0(int fileId) {
        this.f87782c.remove(Integer.valueOf(fileId));
    }

    /* renamed from: i0 */
    public void m95261i0() {
        this.f87782c.clear();
    }

    /* renamed from: j0 */
    public void m95262j0(C23692w1 pageKey) {
        for (C23692w1 c23692w1 : this.f87783d) {
            if (c23692w1.m95655a() == pageKey.m95655a() && c23692w1.m95656b() == pageKey.m95656b()) {
                this.f87783d.remove(c23692w1);
                return;
            }
        }
    }

    /* renamed from: k0 */
    public void m95263k0(WeakReference<BottomBar> bottomBarWeakReference) {
        this.f87778A = bottomBarWeakReference;
    }

    /* renamed from: m0 */
    public void m95264m0(WeakReference<C23618b> dataLoaderWeakReference) {
        this.f87779B = dataLoaderWeakReference;
    }

    /* renamed from: n0 */
    public void m95265n0(InterfaceC23599e listener) {
        this.f87788i = listener;
    }

    /* renamed from: q */
    public void m95268q() {
        this.f87785f.m95339c();
    }

    /* renamed from: q0 */
    public void m95269q0(Bookmark bookmark, boolean power) {
        Bookmark bookmarkM95572i = this.f87781b.m95572i();
        this.f87781b.m95558D(bookmark);
        if (power || !bookmarkM95572i.location(bookmark)) {
            String userId = CReader.get().getCallback().getUserId();
            CBook cBookM95567d = this.f87781b.m95567d();
            Bookmark bookmark2 = new Bookmark();
            bookmark2.fileId = bookmark.fileId;
            bookmark2.contentId = bookmark.contentId;
            bookmark2.offset = bookmark.offset;
            C23521c.m94828c(getApplication()).m94835i(new ReadingRecord(userId, cBookM95567d.getId(), this.f87781b.m95576m(bookmark), this.f87781b.m95574k(), this.f87780a.m107913D(bookmark2)));
        }
    }

    /* renamed from: r0 */
    public void m95271r0() {
        C23612a2 c23612a2M95578o = this.f87781b.m95578o();
        Preference preferenceM95577n = this.f87781b.m95577n();
        if (preferenceM95577n == null) {
            preferenceM95577n = new Preference();
        }
        preferenceM95577n.setUserId(CReader.get().getCallback().getUserId());
        preferenceM95577n.setStyle(c23612a2M95578o.m95359m());
        preferenceM95577n.setTextLevel(c23612a2M95578o.m95360n());
        preferenceM95577n.setBrightness(c23612a2M95578o.m95352e());
        preferenceM95577n.setFontId_ZH(c23612a2M95578o.m95355h());
        preferenceM95577n.setFontId_EN(c23612a2M95578o.m95354g());
        preferenceM95577n.setPageStyle(c23612a2M95578o.m95358l());
        C23521c.m94828c(getApplication()).m94834h(preferenceM95577n);
    }

    /* renamed from: s */
    public MediatorLiveData<C23717z1<Boolean>> m95272s() {
        return this.f87796q;
    }

    /* renamed from: s0 */
    public void m95273s0(C23612a2 settings, C23612a2 newSettings) {
        final LiveData<C23717z1<Object[]>> liveDataM95636o = this.f87785f.m95636o(getApplication(), m95276u(), settings, newSettings);
        this.f87799t.addSource(liveDataM95636o, new Observer() { // from class: com.chaoxing.reader.epub.a1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EpubViewModel.m95222k(this.f87861a, liveDataM95636o, (C23717z1) obj);
            }
        });
    }

    /* renamed from: t */
    public LiveData<C23717z1<C23691w0>> m95274t() {
        return this.f87789j;
    }

    /* renamed from: t0 */
    public void m95275t0() {
        final LiveData<C23717z1<C23691w0>> liveDataM95548j = this.f87787h.m95548j(getApplication(), this.f87781b.m95567d().getId());
        this.f87794o.addSource(liveDataM95548j, new Observer() { // from class: com.chaoxing.reader.epub.j1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EpubViewModel.m95220i(this.f88039a, liveDataM95548j, (C23717z1) obj);
            }
        });
    }

    /* renamed from: u */
    public C23669p m95276u() {
        return this.f87781b;
    }

    /* renamed from: u0 */
    public void m95277u0() {
        final LiveData<C23717z1<C23691w0>> liveDataM95549k = this.f87787h.m95549k(getApplication(), this.f87781b.m95567d().getId());
        this.f87793n.addSource(liveDataM95549k, new Observer() { // from class: com.chaoxing.reader.epub.b1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EpubViewModel.m95216e(this.f87979a, liveDataM95549k, (C23717z1) obj);
            }
        });
    }

    /* renamed from: v */
    public LiveData<C23717z1<C23691w0>> m95278v() {
        return this.f87792m;
    }

    /* renamed from: x */
    public MediatorLiveData<C23717z1<Object[]>> m95280x() {
        return this.f87803x;
    }

    /* renamed from: y */
    public MediatorLiveData<C23717z1<C23672q>> m95281y() {
        return this.f87802w;
    }

    /* renamed from: z */
    public MediatorLiveData<C23717z1<C23682t0>> m95282z() {
        return this.f87800u;
    }

    public EpubViewModel(@NonNull Application application) {
        super(application);
        this.f87780a = new Gson();
        this.f87782c = new HashSet();
        this.f87783d = new HashSet();
        this.f87784e = new HashSet();
        C23688v0 c23688v0 = new C23688v0();
        this.f87785f = c23688v0;
        C23714y1 c23714y1 = new C23714y1();
        this.f87786g = c23714y1;
        this.f87787h = new C23666o();
        this.f87789j = new MediatorLiveData<>();
        this.f87790k = new MediatorLiveData<>();
        MutableLiveData<String[]> mutableLiveData = new MutableLiveData<>();
        this.f87791l = mutableLiveData;
        this.f87793n = new MediatorLiveData<>();
        this.f87794o = new MediatorLiveData<>();
        this.f87795p = new MediatorLiveData<>();
        this.f87796q = new MediatorLiveData<>();
        this.f87797r = new MediatorLiveData<>();
        this.f87798s = new MediatorLiveData<>();
        this.f87799t = new MediatorLiveData<>();
        this.f87800u = new MediatorLiveData<>();
        this.f87801v = new MediatorLiveData<>();
        this.f87802w = new MediatorLiveData<>();
        this.f87803x = new MediatorLiveData<>();
        this.f87804y = new MediatorLiveData<>();
        this.f87805z = -1;
        this.f87781b = new C23669p();
        C23609a.a aVar = new C23609a.a() { // from class: com.chaoxing.reader.epub.c1
            @Override // com.chaoxing.reader.epub.C23609a.a
            /* renamed from: a */
            public final void mo95343a(C23609a c23609a, int i11) {
                EpubViewModel.m95217f(this.f87985a, c23609a, i11);
            }
        };
        c23688v0.m95338b(aVar);
        c23714y1.m95338b(aVar);
        this.f87792m = Transformations.switchMap(mutableLiveData, new InterfaceC39210l() { // from class: com.chaoxing.reader.epub.d1
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                EpubViewModel epubViewModel = this.f87988a;
                return epubViewModel.f87787h.m95546h(epubViewModel.getApplication(), (String[]) obj);
            }
        });
    }

    /* renamed from: b */
    public static /* synthetic */ void m95213b(EpubViewModel epubViewModel, LiveData liveData, C23717z1 c23717z1) {
        epubViewModel.getClass();
        if (c23717z1.m95817h()) {
            return;
        }
        epubViewModel.f87789j.removeSource(liveData);
        epubViewModel.f87789j.setValue(c23717z1);
    }

    /* renamed from: d */
    public static /* synthetic */ void m95215d(EpubViewModel epubViewModel, LiveData liveData, C23717z1 c23717z1) {
        epubViewModel.getClass();
        if (c23717z1.m95817h()) {
            return;
        }
        epubViewModel.f87801v.removeSource(liveData);
        epubViewModel.f87801v.postValue(c23717z1);
    }

    /* renamed from: e */
    public static /* synthetic */ void m95216e(EpubViewModel epubViewModel, LiveData liveData, C23717z1 c23717z1) {
        epubViewModel.getClass();
        if (c23717z1.m95817h()) {
            return;
        }
        epubViewModel.f87793n.removeSource(liveData);
        epubViewModel.f87793n.setValue(c23717z1);
    }

    /* renamed from: g */
    public static /* synthetic */ void m95218g(EpubViewModel epubViewModel, LiveData liveData, C23717z1 c23717z1) {
        epubViewModel.getClass();
        if (c23717z1.m95817h()) {
            return;
        }
        epubViewModel.f87802w.removeSource(liveData);
        epubViewModel.f87802w.postValue(c23717z1);
    }

    /* renamed from: i */
    public static /* synthetic */ void m95220i(EpubViewModel epubViewModel, LiveData liveData, C23717z1 c23717z1) {
        epubViewModel.getClass();
        if (c23717z1.m95817h()) {
            return;
        }
        epubViewModel.f87794o.removeSource(liveData);
        epubViewModel.f87794o.setValue(c23717z1);
    }

    /* renamed from: j */
    public static /* synthetic */ void m95221j(EpubViewModel epubViewModel, LiveData liveData, C23717z1 c23717z1) {
        epubViewModel.getClass();
        if (c23717z1.m95817h()) {
            return;
        }
        epubViewModel.f87800u.removeSource(liveData);
        epubViewModel.f87800u.postValue(c23717z1);
    }

    /* renamed from: k */
    public static /* synthetic */ void m95222k(EpubViewModel epubViewModel, LiveData liveData, C23717z1 c23717z1) {
        epubViewModel.getClass();
        if (c23717z1.m95817h()) {
            return;
        }
        epubViewModel.f87799t.removeSource(liveData);
        epubViewModel.f87799t.postValue(c23717z1);
    }

    /* renamed from: l */
    public static /* synthetic */ void m95223l(EpubViewModel epubViewModel, LiveData liveData, C23717z1 c23717z1) {
        epubViewModel.getClass();
        if (c23717z1.m95817h()) {
            return;
        }
        epubViewModel.f87790k.removeSource(liveData);
        epubViewModel.f87790k.setValue(c23717z1);
    }

    /* renamed from: G */
    public Rect m95234G() {
        int iM95361o = m95276u().m95578o().m95361o();
        return new Rect((iM95361o / 5) * 4, 0, iM95361o, m95276u().m95578o().m95357k());
    }

    /* renamed from: M */
    public void m95240M(int width, int height, Preference preference) {
        int i11;
        int pageStyle;
        int brightness;
        String fontId_ZH;
        String fontId_EN;
        int textLevel;
        int style;
        C23669p c23669pM95276u = m95276u();
        c23669pM95276u.m95562H(preference);
        int iM96836a = FontUtil.m96836a();
        try {
            i11 = (int) ((Settings.System.getInt(getApplication().getContentResolver(), C6774c.f20997b) / 255.0f) * 100.0f);
        } catch (Exception e11) {
            Log.e("EPUB_READER", Log.getStackTraceString(e11));
            i11 = 60;
        }
        if (preference != null) {
            style = preference.getStyle();
            textLevel = preference.getTextLevel();
            brightness = preference.getBrightness();
            fontId_ZH = preference.getFontId_ZH();
            fontId_EN = preference.getFontId_EN();
            pageStyle = preference.getPageStyle();
        } else {
            pageStyle = 0;
            brightness = i11;
            fontId_ZH = null;
            fontId_EN = null;
            textLevel = iM96836a;
            style = 0;
        }
        C23612a2 c23612a2 = new C23612a2();
        c23612a2.m95367v(fontId_ZH);
        c23612a2.m95366u(fontId_EN);
        c23612a2.m95371z(style);
        c23612a2.m95370y(pageStyle);
        c23612a2.m95362q(C23612a2.m95344c(getApplication().getApplicationContext(), c23612a2.m95359m()));
        c23612a2.m95368w(C23612a2.m95345j(getApplication().getApplicationContext(), c23612a2.m95359m()));
        c23612a2.m95347A(textLevel);
        c23612a2.m95364s(brightness);
        c23612a2.m95365t(getApplication().getResources().getDisplayMetrics().density);
        c23612a2.m95348B(width);
        c23612a2.m95369x(height);
        c23612a2.m95363r(new Rect((int) getApplication().getResources().getDimension(C23502R.dimen.lib_reader_page_padding_left), (int) getApplication().getResources().getDimension(C23502R.dimen.lib_reader_page_padding_top), c23612a2.m95361o() - ((int) getApplication().getResources().getDimension(C23502R.dimen.lib_reader_page_padding_right)), c23612a2.m95357k() - ((int) getApplication().getResources().getDimension(C23502R.dimen.lib_reader_page_padding_bottom))));
        c23669pM95276u.m95563I(c23612a2);
        c23669pM95276u.m95559E(null);
        C23823c.m96575c().m96580f(m95276u().m95578o());
    }

    /* renamed from: O */
    public boolean m95242O() {
        if (m95276u().m95578o().m95358l() == PageMode.SIMULATION.ordinal()) {
            return true;
        }
        return false;
    }

    /* renamed from: P */
    public boolean m95243P(C23618b dataLoader) {
        if (m95276u().m95578o().m95358l() == PageMode.SIMULATION.ordinal() && dataLoader != null) {
            return true;
        }
        return false;
    }

    /* renamed from: Q */
    public boolean m95244Q() {
        if (m95276u().m95578o().m95358l() == PageMode.SLIDE.ordinal()) {
            return true;
        }
        return false;
    }

    /* renamed from: T */
    public void m95247T() {
        if (!m95276u().m95585v() && !m95241N()) {
            C23672q c23672q = new C23672q();
            this.f87782c.clear();
            C23672q c23672qM95571h = m95276u().m95571h();
            if (c23672qM95571h != null) {
                for (int i11 = 0; i11 < c23672qM95571h.m95596g(); i11++) {
                    this.f87782c.add(Integer.valueOf(i11));
                }
                c23672q.m95602m(c23672qM95571h.m95596g());
            }
            final LiveData<C23717z1<C23672q>> liveDataM95631j = this.f87785f.m95631j(c23672q);
            this.f87802w.addSource(liveDataM95631j, new Observer() { // from class: com.chaoxing.reader.epub.f1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    EpubViewModel.m95218g(this.f88021a, liveDataM95631j, (C23717z1) obj);
                }
            });
        }
    }

    /* renamed from: V */
    public void m95249V(EpubPage page) {
        if (!m95276u().m95585v() && this.f87783d.isEmpty()) {
            this.f87783d.add(new C23692w1(page.m95182b().m95607a(), page.m95184d()));
            C23682t0 c23682t0 = new C23682t0();
            c23682t0.m95610d(page.m95182b().m95607a());
            c23682t0.m95611e(page.m95182b().m95608b());
            EpubPage epubPage = new EpubPage();
            epubPage.m95194n(page.m95186f());
            epubPage.m95190j(c23682t0);
            epubPage.m95192l(page.m95184d());
            epubPage.m95193m(EpubPage.PageType.PAGE);
            final LiveData<C23717z1<EpubPage>> liveDataM95805h = this.f87786g.m95805h(m95276u(), epubPage);
            this.f87801v.addSource(liveDataM95805h, new Observer() { // from class: com.chaoxing.reader.epub.y0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    EpubViewModel.m95215d(this.f88395a, liveDataM95805h, (C23717z1) obj);
                }
            });
        }
    }

    /* renamed from: W */
    public void m95250W(C23682t0 file) {
        if (!m95276u().m95585v() && this.f87782c.isEmpty()) {
            this.f87782c.add(Integer.valueOf(file.m95607a()));
            C23682t0 c23682t0 = new C23682t0();
            c23682t0.m95610d(file.m95607a());
            final LiveData<C23717z1<C23682t0>> liveDataM95632k = this.f87785f.m95632k(c23682t0);
            this.f87800u.addSource(liveDataM95632k, new Observer() { // from class: com.chaoxing.reader.epub.g1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    EpubViewModel.m95221j(this.f88027a, liveDataM95632k, (C23717z1) obj);
                }
            });
        }
    }

    /* renamed from: Z */
    public void m95253Z(String userId) {
        LiveData<Preference> liveDataM94830d = C23521c.m94828c(getApplication()).m94830d(userId);
        this.f87795p.addSource(liveDataM94830d, new C23595a(liveDataM94830d));
    }

    /* renamed from: a0 */
    public void m95254a0(String userId, String bookId) {
        LiveData<ReadingRecord> liveDataM94832f = C23521c.m94828c(getApplication()).m94832f(userId, bookId);
        this.f87797r.addSource(liveDataM94832f, new C23596b(liveDataM94832f));
    }

    /* renamed from: b0 */
    public void m95255b0(ReadingRecord record) {
        C23669p c23669pM95276u = m95276u();
        Bookmark bookmarkM159291c = C39126b.m159289b().m159291c(this);
        if (record != null) {
            String mark = record.getMark();
            if (!C23893r.m97225c(mark)) {
                Bookmark bookmark = (Bookmark) new Gson().m107935r(mark, Bookmark.class);
                if (bookmarkM159291c == null) {
                    bookmarkM159291c = bookmark;
                }
                c23669pM95276u.m95558D(bookmarkM159291c);
            }
        } else if (bookmarkM159291c != null) {
            c23669pM95276u.m95558D(bookmarkM159291c);
        }
        final LiveData<C23717z1<Object[]>> liveDataM95635n = this.f87785f.m95635n(getApplication(), this.f87781b);
        this.f87798s.addSource(liveDataM95635n, new Observer() { // from class: com.chaoxing.reader.epub.h1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EpubViewModel.m95219h(this.f88030a, liveDataM95635n, (C23717z1) obj);
            }
        });
    }

    /* renamed from: d0 */
    public void m95257d0(DocumentPager pager, EpubPagerAdapter pagerAdapter) {
        EpubPage epubPageM95812b;
        EpubPage epubPageM95812b2;
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) pager.getLayoutManager()).findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition != -1 && iFindFirstVisibleItemPosition < pagerAdapter.getItemCount()) {
            if (m95270r(pagerAdapter.m95201p(iFindFirstVisibleItemPosition).m95812b())) {
                Log.i("EPUB_READER", "position = " + iFindFirstVisibleItemPosition);
                return;
            }
            int i11 = iFindFirstVisibleItemPosition + 1;
            if (i11 < pagerAdapter.getItemCount() && (epubPageM95812b2 = pagerAdapter.m95201p(i11).m95812b()) != null && m95270r(epubPageM95812b2)) {
                Log.i("EPUB_READER", "position = " + i11);
                return;
            }
            int i12 = iFindFirstVisibleItemPosition - 1;
            if (i12 >= 0 && i12 < pagerAdapter.getItemCount() && (epubPageM95812b = pagerAdapter.m95201p(i12).m95812b()) != null) {
                Log.i("EPUB_READER", "position = " + i12);
                m95270r(epubPageM95812b);
            }
        }
    }

    /* renamed from: o0 */
    public void m95266o0(int state) {
        try {
            if (m95276u().m95583t() && !C23893r.m97226d(m95276u().m95567d().getSsid())) {
                CBook cBookM95567d = m95276u().m95567d();
                String str = "";
                if (!m95276u().m95567d().getFormat().isEpub() && !m95276u().m95567d().getFormat().isPdzx()) {
                    if (m95276u().m95567d().getFormat().isTxt()) {
                        str = "txt";
                    }
                } else {
                    str = "epub";
                }
                String str2 = str;
                if (C33960f.m137137m(str2) && CReader.get().getCallback() != null && CReader.get().getCallback().isSupportAnalysis(str2)) {
                    C23870a.m96829a(cBookM95567d.getSsid(), str2, state, cBookM95567d.getSource(), cBookM95567d.getReadFrom(), m95256c0()[0], m95256c0()[1], -1, cBookM95567d.getAnalysisExt());
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: r */
    public final boolean m95270r(EpubPage page) {
        if (page.m95185e() == EpubPage.PageType.FILE) {
            m95250W(page.m95182b());
            return true;
        }
        if (page.m95181a() != null && !page.m95181a().isRecycled()) {
            return false;
        }
        m95249V(page);
        return true;
    }

    /* renamed from: w */
    public Rect m95279w() {
        return new Rect(0, 0, m95276u().m95578o().m95361o() / 5, m95276u().m95578o().m95357k());
    }
}
