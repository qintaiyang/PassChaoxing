package com.chaoxing.bookshelf;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.bookshelf.dao.C6620j;
import com.chaoxing.bookshelf.dao.ClassifyDao;
import com.chaoxing.core.dao.C6768h;
import com.chaoxing.dao.InterfaceC6832e;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.document.Classify;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6663p {

    /* renamed from: a */
    public Context f20706a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.p$a */
    public class a implements InterfaceC40499d<Classify> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f20707a;

        public a(final MediatorLiveData val$classifyLiveData) {
            this.f20707a = val$classifyLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Classify classify) {
            this.f20707a.postValue(classify);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            this.f20707a.postValue(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.p$b */
    public class b implements InterfaceC40498c<Classify> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6832e f20709a;

        /* renamed from: b */
        public final /* synthetic */ String f20710b;

        public b(final InterfaceC6832e val$classifyDao, final String val$classify) {
            this.f20709a = val$classifyDao;
            this.f20710b = val$classify;
        }

        /* renamed from: a */
        public Classify m24304a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Classify classify = this.f20709a.get(this.f20710b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return classify;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Classify doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Classify classifyM24304a = m24304a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return classifyM24304a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.p$c */
    public class c implements InterfaceC40499d<List<Book>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f20712a;

        public c(final MediatorLiveData val$bookListLiveData) {
            this.f20712a = val$bookListLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Book> bookList) {
            this.f20712a.postValue(bookList);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable t11) {
            this.f20712a.postValue(new ArrayList());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.p$d */
    public class d implements InterfaceC40498c<List<Book>> {
        public d() {
        }

        /* renamed from: a */
        public List<Book> m24306a() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Book> listM24300a = C6663p.this.m24300a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM24300a;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Book> doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Book> listM24306a = m24306a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM24306a;
        }
    }

    /* renamed from: a */
    public List<Book> m24300a() throws SQLiteException {
        ArrayList arrayList = new ArrayList();
        new C6768h().query(arrayList, this.f20706a.getContentResolver().query(C6620j.m24045k(), null, "classify IS NULL", null, "t_shelf.orderBy desc,t_shelf.updateTime desc"), SqliteShelfDao.BOOK_INFO_MAPPER);
        return arrayList;
    }

    /* renamed from: b */
    public LiveData<List<Book>> m24301b() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164887c().mo31222a(new d()).mo31205b(new c(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: c */
    public LiveData<Classify> m24302c(String classify) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (classify == null) {
            mediatorLiveData.postValue(null);
            return mediatorLiveData;
        }
        C40496a.m164887c().mo31222a(new b(new ClassifyDao(this.f20706a), classify)).mo31205b(new a(mediatorLiveData));
        return mediatorLiveData;
    }

    public C6663p(Context context) {
        this.f20706a = context.getApplicationContext();
    }
}
