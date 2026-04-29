package com.chaoxing.reader.pdz.viewmodel;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.pdz.bookcatalog.C23802a;
import com.chaoxing.reader.pdz.viewmodel.BookViewModel;
import com.chaoxing.reader.statistics.C23870a;
import ie.C33960f;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1131yq.C41755b;
import p929rq.C39597e;
import p929rq.C39598f;
import p929rq.C39599g;
import p929rq.C39601i;
import p949sq.C40085d;
import p949sq.C40086e;
import p996uq.C40554b;
import p996uq.InterfaceC40555c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookViewModel extends BaseBookViewModel {

    /* renamed from: l */
    public static final String f89300l = "BookViewModel";

    /* renamed from: b */
    public MediatorLiveData<C40086e<?>> f89301b;

    /* renamed from: c */
    public MediatorLiveData<C40086e<?>> f89302c;

    /* renamed from: d */
    public MediatorLiveData<C40086e<C39597e>> f89303d;

    /* renamed from: e */
    public MediatorLiveData<Integer> f89304e;

    /* renamed from: f */
    public List<C40086e<C39597e>> f89305f;

    /* renamed from: g */
    public C39598f f89306g;

    /* renamed from: h */
    public C41755b f89307h;

    /* renamed from: i */
    public C40554b f89308i;

    /* renamed from: j */
    public C23802a f89309j;

    /* renamed from: k */
    public boolean f89310k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.viewmodel.BookViewModel$a */
    public class C23836a implements Observer<C40086e<?>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f89311a;

        public C23836a(final LiveData val$catalogLiveData) {
            this.f89311a = val$catalogLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C40086e bookResource) {
            BookViewModel.this.f89302c.removeSource(this.f89311a);
            BookViewModel.this.f89302c.postValue(bookResource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.viewmodel.BookViewModel$b */
    public class C23837b implements Observer<C40086e<C39597e>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f89313a;

        /* renamed from: b */
        public final /* synthetic */ int f89314b;

        /* renamed from: c */
        public final /* synthetic */ C39597e f89315c;

        public C23837b(final LiveData val$pageLivData, final int val$position, final C39597e val$pageInfo) {
            this.f89313a = val$pageLivData;
            this.f89314b = val$position;
            this.f89315c = val$pageInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C40086e<C39597e> resource) {
            BookViewModel.this.f89303d.removeSource(this.f89313a);
            if (resource.m162965k()) {
                BookViewModel.this.f89305f.set(this.f89314b, C40086e.m162958d(this.f89315c));
                return;
            }
            if (resource.m162969o()) {
                C39597e c39597eM162962h = resource.m162962h();
                if (this.f89315c.m160673f() == c39597eM162962h.m160673f() && this.f89315c.m160674g() == c39597eM162962h.m160674g()) {
                    this.f89315c.m160682o(c39597eM162962h.m160669b());
                    resource = C40086e.m162960f(this.f89315c);
                    BookViewModel.this.f89305f.set(this.f89314b, resource);
                }
            } else if (resource.m162966l()) {
                BookViewModel.this.f89305f.set(this.f89314b, resource);
            }
            BookViewModel.this.f89303d.setValue(resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.viewmodel.BookViewModel$c */
    public class C23838c implements Observer<C40086e<C39597e>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f89317a;

        /* renamed from: b */
        public final /* synthetic */ C40086e f89318b;

        /* renamed from: c */
        public final /* synthetic */ int f89319c;

        /* renamed from: d */
        public final /* synthetic */ float f89320d;

        public C23838c(final LiveData val$pageScaleLiveData, final C40086e val$resource, final int val$position, final float val$scale) {
            this.f89317a = val$pageScaleLiveData;
            this.f89318b = val$resource;
            this.f89319c = val$position;
            this.f89320d = val$scale;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C40086e<C39597e> newResource) {
            BookViewModel.this.f89304e.removeSource(this.f89317a);
            if (newResource.m162969o()) {
                int iM160727i = BookViewModel.this.f89267a.m160727i();
                C39597e c39597e = (C39597e) this.f89318b.m162962h();
                C39597e c39597eM162962h = newResource.m162962h();
                if (iM160727i == this.f89319c && this.f89320d == C39601i.m160753b().m160757c() && c39597e.m160673f() == c39597eM162962h.m160673f() && c39597e.m160674g() == c39597eM162962h.m160674g()) {
                    c39597e.m160682o(c39597eM162962h.m160669b());
                    BookViewModel.this.f89304e.setValue(Integer.valueOf(this.f89319c));
                    return;
                }
                newResource.m162962h().m160680m();
            }
            BookViewModel.this.f89304e.setValue(-1);
        }
    }

    /* renamed from: p */
    public int m96650p(int pageType, int pageNo) {
        for (int i11 = 0; i11 < this.f89305f.size(); i11++) {
            C40086e<C39597e> c40086e = this.f89305f.get(i11);
            if (c40086e != null && c40086e.m162962h() != null && c40086e.m162962h().m160673f() == pageNo && c40086e.m162962h().m160674g() == pageType) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: q */
    public int m96651q(C39597e pageInfo) {
        for (int i11 = 0; i11 < this.f89305f.size(); i11++) {
            C40086e<C39597e> c40086e = this.f89305f.get(i11);
            if (c40086e != null && c40086e.m162962h() != null && c40086e.m162962h().m160673f() == pageInfo.m160673f() && c40086e.m162962h().m160674g() == pageInfo.m160674g()) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: y */
    public boolean m96659y(int position) {
        if (position < 0 || position >= this.f89305f.size()) {
            return false;
        }
        C40086e<C39597e> c40086e = this.f89305f.get(position);
        if (c40086e.m162967m()) {
            return false;
        }
        C39597e c39597eM162962h = c40086e.m162962h();
        if (c39597eM162962h.m160678k()) {
            c39597eM162962h.m160680m();
        }
        c39597eM162962h.m160685r(false);
        this.f89305f.set(position, C40086e.m162958d(c39597eM162962h));
        return true;
    }

    /* renamed from: a */
    public static /* synthetic */ void m96631a(BookViewModel bookViewModel, LiveData liveData, C40086e c40086e) {
        bookViewModel.f89301b.removeSource(liveData);
        bookViewModel.f89310k = c40086e != null && c40086e.m162969o();
        bookViewModel.f89301b.postValue(c40086e);
    }

    /* renamed from: A */
    public final void m96636A() {
        if (this.f89267a.m160741w()) {
            C39597e c39597eM160726h = this.f89267a.m160726h();
            CReader.get().getCallback().sendReadBookJob(this.f89267a.m160736r(), c39597eM160726h.m160673f(), c39597eM160726h.m160674g(), this.f89267a.m160733o());
        }
    }

    /* renamed from: B */
    public void m96637B(int position) {
        if (position < 0 || position >= this.f89305f.size()) {
            return;
        }
        int iM160727i = this.f89267a.m160727i();
        this.f89267a.m160705E(position);
        this.f89267a.m160704D(this.f89305f.get(position).m162962h());
        if (iM160727i != position) {
            m96636A();
            m96639D(1);
        }
    }

    /* renamed from: C */
    public void m96638C() {
        this.f89308i.m164986t(this.f89267a);
    }

    /* renamed from: D */
    public void m96639D(int state) {
        try {
            if (this.f89310k) {
                String str = "";
                if (this.f89267a.m160724f() == 3) {
                    str = "pdg";
                } else if (this.f89267a.m160724f() == 2) {
                    str = "pdf";
                }
                String str2 = str;
                if (!C33960f.m137137m(str2) || CReader.get().getCallback() == null || !CReader.get().getCallback().isSupportAnalysis(str2) || this.f89267a.m160726h() == null) {
                    return;
                }
                C23870a.m96829a(this.f89267a.m160736r(), str2, state, this.f89267a.m160741w() ? this.f89267a.m160725g().getSource() : this.f89267a.m160721c().getSource(), this.f89267a.m160741w() ? this.f89267a.m160725g().getReadFrom() : this.f89267a.m160721c().getReadFrom(), this.f89267a.m160726h().m160673f(), this.f89267a.m160733o(), -1, this.f89267a.m160741w() ? this.f89267a.m160725g().getAnalysisExt() : this.f89267a.m160721c().getAnalysisExt());
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: f */
    public final void m96640f() {
        StringBuilder sb2 = new StringBuilder(0);
        for (int i11 = 0; i11 < this.f89305f.size(); i11++) {
            if (this.f89305f.get(i11).m162962h().m160678k()) {
                sb2.append(i11);
                sb2.append(" ");
            }
        }
        C6335d.m22919d().mo22905d(f89300l, "not recycle position:" + sb2.toString());
    }

    /* renamed from: g */
    public void m96641g() {
        try {
            if (this.f89267a.m160721c().isDeleteAfterRead()) {
                File file = new File(this.f89267a.m160721c().getBookPath());
                if (file.exists()) {
                    file.delete();
                }
            }
        } catch (Exception unused) {
        }
        try {
            int iM160723e = this.f89267a.m160723e();
            if (iM160723e == 2 || iM160723e == 51) {
                String strM160735q = this.f89267a.m160735q();
                if (C33960f.m137137m(strM160735q)) {
                    for (File file2 : new File(strM160735q).listFiles()) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h */
    public LiveData<C40086e<?>> m96642h() {
        return this.f89302c;
    }

    /* renamed from: i */
    public int m96643i() {
        return this.f89308i.m164978l();
    }

    /* renamed from: j */
    public LiveData<C40086e<?>> m96644j() {
        return this.f89301b;
    }

    /* renamed from: k */
    public List<C40086e<C39597e>> m96645k() {
        return this.f89305f;
    }

    /* renamed from: l */
    public LiveData<C40086e<C39597e>> m96646l() {
        return this.f89303d;
    }

    /* renamed from: m */
    public LiveData<Integer> m96647m() {
        return this.f89304e;
    }

    /* renamed from: n */
    public C39599g m96648n() {
        return this.f89267a;
    }

    /* renamed from: o */
    public C41755b m96649o() {
        return this.f89307h;
    }

    /* renamed from: r */
    public C39598f m96652r() {
        return this.f89306g;
    }

    /* renamed from: s */
    public void m96653s(boolean openByURI) {
        final LiveData<C40086e<?>> liveDataM164980n = this.f89308i.m164980n(openByURI);
        this.f89301b.addSource(liveDataM164980n, new Observer() { // from class: hr.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BookViewModel.m96631a(this.f128855a, liveDataM164980n, (C40086e) obj);
            }
        });
    }

    /* renamed from: t */
    public void m96654t() {
        if (this.f89309j == null) {
            this.f89309j = new C23802a(this.f89267a);
        }
        LiveData<C40086e<?>> liveDataM96461j = this.f89309j.m96461j();
        this.f89302c.addSource(liveDataM96461j, new C23836a(liveDataM96461j));
    }

    /* renamed from: u */
    public boolean m96655u() {
        return this.f89267a.m160741w() && this.f89267a.m160725g() != null && this.f89267a.m160725g().getFlippingTime() > 0;
    }

    /* renamed from: v */
    public void m96656v(final C39597e pageInfo, final int position) {
        InterfaceC40555c interfaceC40555cM164979m = this.f89308i.m164979m();
        if (interfaceC40555cM164979m == null) {
            return;
        }
        LiveData<C40086e<C39597e>> liveDataMo164963a = interfaceC40555cM164979m.mo164963a(pageInfo);
        this.f89303d.addSource(liveDataMo164963a, new C23837b(liveDataMo164963a, position, pageInfo));
    }

    /* renamed from: w */
    public void m96657w(final int position, final float scale) {
        InterfaceC40555c interfaceC40555cM164979m = this.f89308i.m164979m();
        if (interfaceC40555cM164979m == null) {
            return;
        }
        C40086e<C39597e> c40086e = this.f89305f.get(position);
        LiveData<C40086e<C39597e>> liveDataMo164963a = interfaceC40555cM164979m.mo164963a(c40086e.m162962h());
        this.f89304e.addSource(liveDataMo164963a, new C23838c(liveDataMo164963a, c40086e, position, scale));
    }

    /* renamed from: x */
    public void m96658x(int position, int currentPosition) {
        C40086e<C39597e> c40086e = this.f89305f.get(position);
        Bitmap bitmapM160669b = c40086e.m162962h().m160669b();
        if (bitmapM160669b == null || bitmapM160669b.isRecycled()) {
            c40086e.m162962h().m160681n();
            return;
        }
        int i11 = currentPosition - 1;
        if (i11 < 0) {
            i11 = currentPosition;
        }
        if (currentPosition != this.f89305f.size() - 1) {
            currentPosition++;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (int i12 = 0; i12 < this.f89305f.size(); i12++) {
            if (i12 < i11 || i12 > currentPosition) {
                C39597e c39597eM162962h = this.f89305f.get(i12).m162962h();
                c39597eM162962h.m160681n();
                if (c39597eM162962h.m160678k()) {
                    c39597eM162962h.m160680m();
                    this.f89305f.set(i12, C40086e.m162958d(c39597eM162962h));
                }
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C6335d.m22919d().mo22905d(f89300l, "recycle time:" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
        m96640f();
    }

    /* renamed from: z */
    public void m96660z() {
        Iterator<C40086e<C39597e>> it = this.f89305f.iterator();
        while (it.hasNext()) {
            C39597e c39597eM162962h = it.next().m162962h();
            c39597eM162962h.m160680m();
            c39597eM162962h.m160681n();
        }
    }

    public BookViewModel(@NonNull Application application, C39599g bookStorage) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        super(application, bookStorage);
        this.f89301b = new MediatorLiveData<>();
        this.f89302c = new MediatorLiveData<>();
        this.f89303d = new MediatorLiveData<>();
        this.f89304e = new MediatorLiveData<>();
        C39601i.m160753b().m160764k(application);
        this.f89305f = new ArrayList();
        this.f89308i = new C40554b(this.f89267a).m164985s(this.f89305f);
        this.f89307h = new C41755b();
        this.f89306g = new C39598f(application);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        InterfaceC40555c interfaceC40555cM164979m = this.f89308i.m164979m();
        if (interfaceC40555cM164979m != null) {
            interfaceC40555cM164979m.destroy();
        }
        C40085d.m162949a().m162954f();
        C39601i.m160753b().m160756a();
    }
}
