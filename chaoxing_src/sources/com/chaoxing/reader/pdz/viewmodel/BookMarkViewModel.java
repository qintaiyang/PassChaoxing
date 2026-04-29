package com.chaoxing.reader.pdz.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.reader.pdz.bookmark.C23806a;
import com.chaoxing.router.reader.bean.CBookOnline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import p929rq.C39596d;
import p929rq.C39599g;
import p949sq.C40086e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookMarkViewModel extends BaseBookViewModel {

    /* renamed from: b */
    public MediatorLiveData<List<C39596d>> f89268b;

    /* renamed from: c */
    public C23806a f89269c;

    /* renamed from: d */
    public List<C39596d> f89270d;

    /* renamed from: e */
    public Comparator<C39596d> f89271e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.viewmodel.BookMarkViewModel$a */
    public class C23828a implements Comparator<C39596d> {
        public C23828a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C39596d m12, C39596d m22) {
            int iM160654c;
            int iM160654c2;
            if (m12.m160654c() == m22.m160654c()) {
                iM160654c = m12.m160653b();
                iM160654c2 = m22.m160653b();
            } else {
                iM160654c = m12.m160654c();
                iM160654c2 = m22.m160654c();
            }
            return iM160654c - iM160654c2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.viewmodel.BookMarkViewModel$b */
    public class C23829b implements Observer<C40086e> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f89273a;

        public C23829b(final LiveData val$markLiveData) {
            this.f89273a = val$markLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C40086e bookResource) {
            BookMarkViewModel.this.f89268b.removeSource(this.f89273a);
            if (bookResource != null && bookResource.m162969o()) {
                List list = (List) bookResource.m162962h();
                BookMarkViewModel.this.f89270d.clear();
                BookMarkViewModel.this.f89270d.addAll(list);
                Collections.sort(BookMarkViewModel.this.f89270d, BookMarkViewModel.this.f89271e);
            }
            BookMarkViewModel.this.f89268b.postValue(BookMarkViewModel.this.f89270d);
        }
    }

    /* renamed from: h */
    public int m96594h(C39596d bookMark) {
        for (int i11 = 0; i11 < this.f89270d.size(); i11++) {
            C39596d c39596d = this.f89270d.get(i11);
            if (Objects.equals(c39596d.f143701a, bookMark.f143701a) && c39596d.f143703c == bookMark.f143703c && c39596d.f143704d == bookMark.f143704d) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: e */
    public void m96591e(int position) {
        if (position < 0 || position >= this.f89270d.size()) {
            return;
        }
        this.f89269c.m96482g(this.f89270d.get(position));
        this.f89270d.remove(position);
    }

    /* renamed from: f */
    public List<C39596d> m96592f() {
        return this.f89270d;
    }

    /* renamed from: g */
    public LiveData<List<C39596d>> m96593g() {
        return this.f89268b;
    }

    /* renamed from: i */
    public C39596d m96595i() {
        String strM160736r = this.f89267a.m160736r();
        C39596d c39596dM96596j = this.f89267a.m160741w() ? m96596j(strM160736r) : this.f89269c.m96483h(strM160736r);
        if (c39596dM96596j != null) {
            return c39596dM96596j;
        }
        C39596d c39596d = new C39596d();
        c39596d.f143701a = strM160736r;
        return c39596d;
    }

    /* renamed from: j */
    public final C39596d m96596j(String ssid) {
        CBookOnline cBookOnlineM160725g = this.f89267a.m160725g();
        int extraPageType = cBookOnlineM160725g.getExtraPageType();
        int extraPageNo = cBookOnlineM160725g.getExtraPageNo();
        if (extraPageType > 0 && extraPageNo > 0) {
            C39596d c39596d = new C39596d();
            c39596d.f143701a = ssid;
            c39596d.f143703c = extraPageType;
            c39596d.f143704d = extraPageNo;
            return c39596d;
        }
        C39596d c39596dM96483h = this.f89269c.m96483h(ssid);
        if (c39596dM96483h != null) {
            int startPage = cBookOnlineM160725g.getStartPage();
            int pages = (cBookOnlineM160725g.getPages() + startPage) - 1;
            int iM160653b = c39596dM96483h.m160653b();
            if (startPage <= 0 || pages <= 0 || (iM160653b >= startPage && iM160653b <= pages)) {
                return c39596dM96483h;
            }
            c39596dM96483h.f143704d = startPage;
        }
        return c39596dM96483h;
    }

    /* renamed from: k */
    public void m96597k() {
        LiveData<C40086e> liveDataM96485j = this.f89269c.m96485j();
        this.f89268b.addSource(liveDataM96485j, new C23829b(liveDataM96485j));
    }

    /* renamed from: l */
    public void m96598l(C39596d bookMark) {
        this.f89269c.m96486k(bookMark);
    }

    public BookMarkViewModel(@NonNull Application application, C39599g bookStorage) {
        super(application, bookStorage);
        this.f89268b = new MediatorLiveData<>();
        this.f89271e = new C23828a();
        this.f89269c = new C23806a(this.f89267a);
        this.f89270d = new ArrayList();
    }

    /* renamed from: d */
    public void m96590d(C39596d bookMark) {
        bookMark.m160666o(System.currentTimeMillis());
        this.f89270d.add(bookMark);
        Collections.sort(this.f89270d, this.f89271e);
        this.f89269c.m96481f(bookMark);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.f89269c.destroy();
    }
}
