package com.chaoxing.bookshelf;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.document.Book;
import com.chaoxing.document.Classify;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookshelfViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C6663p f20320a;

    /* renamed from: b */
    public String f20321b;

    /* renamed from: c */
    public MediatorLiveData<Classify> f20322c;

    /* renamed from: d */
    public MediatorLiveData<List<Book>> f20323d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfViewModel$a */
    public class C6575a implements Observer<List<Book>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f20324a;

        public C6575a(final LiveData val$bookListSource) {
            this.f20324a = val$bookListSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Book> bookList) {
            BookshelfViewModel.this.f20323d.removeSource(this.f20324a);
            BookshelfViewModel.this.f20323d.postValue(bookList);
        }
    }

    /* renamed from: b */
    public String m23886b() {
        return this.f20321b;
    }

    /* renamed from: c */
    public MediatorLiveData<List<Book>> m23887c() {
        return this.f20323d;
    }

    /* renamed from: d */
    public void m23888d(String argsTitle) {
        this.f20321b = argsTitle;
    }

    /* renamed from: e */
    public void m23889e() {
        LiveData<List<Book>> liveDataM24301b = this.f20320a.m24301b();
        this.f20323d.addSource(liveDataM24301b, new C6575a(liveDataM24301b));
    }

    public BookshelfViewModel(@NonNull Application application) {
        super(application);
        this.f20322c = new MediatorLiveData<>();
        this.f20323d = new MediatorLiveData<>();
        this.f20320a = new C6663p(application);
    }
}
