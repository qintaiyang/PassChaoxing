package com.chaoxing.bookshelf;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.bookshelf.dao.BookSync;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.document.BookWeb;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import p584ft.C33161u;
import p584ft.C33162v;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookshelfHelper {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfHelper$a */
    public class C6568a implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ AppCompatActivity f20299a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6664q f20300b;

        /* renamed from: c */
        public final /* synthetic */ Book f20301c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC6834g f20302d;

        /* renamed from: e */
        public final /* synthetic */ BookDownloadProvider f20303e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.bookshelf.BookshelfHelper$a$a */
        public class a implements Observer<String> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable String downloadUrl) {
                AppCompatActivity appCompatActivity = C6568a.this.f20299a;
                if (appCompatActivity == null || appCompatActivity.isFinishing() || C33960f.m137127c(downloadUrl)) {
                    return;
                }
                C6568a.this.f20301c.setBookProtocol(downloadUrl);
                C6568a.this.f20301c.setPdzUrl(downloadUrl);
                C6568a c6568a = C6568a.this;
                BookshelfHelper.m23869e(c6568a.f20299a, c6568a.f20302d, c6568a.f20303e, c6568a.f20301c);
            }
        }

        public C6568a(final AppCompatActivity val$activity, final InterfaceC6664q val$downloadUrlGetter, final Book val$book, final InterfaceC6834g val$shelfDao, final BookDownloadProvider val$downloadProvider) {
            this.f20299a = val$activity;
            this.f20300b = val$downloadUrlGetter;
            this.f20301c = val$book;
            this.f20302d = val$shelfDao;
            this.f20303e = val$downloadProvider;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void unused) {
            BookshelfHelper.m23876l(this.f20299a);
            InterfaceC6664q interfaceC6664q = this.f20300b;
            if (interfaceC6664q != null) {
                interfaceC6664q.mo24307a(this.f20301c).observeForever(new a());
            } else {
                BookshelfHelper.m23869e(this.f20299a, this.f20302d, this.f20303e, this.f20301c);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.BookshelfHelper$b */
    public class C6569b implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ Book f20305a;

        /* renamed from: b */
        public final /* synthetic */ Context f20306b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6831d f20307c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC6834g f20308d;

        public C6569b(final Book val$book, final Context val$appContext, final InterfaceC6831d val$bookDao, final InterfaceC6834g val$shelfDao) {
            this.f20305a = val$book;
            this.f20306b = val$appContext;
            this.f20307c = val$bookDao;
            this.f20308d = val$shelfDao;
        }

        /* renamed from: a */
        public Void m23882a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Book book = this.f20305a;
            book.setBookPath(C33161u.m134739t(this.f20306b, book).getAbsolutePath());
            if (!this.f20307c.exist(this.f20305a.ssid)) {
                this.f20307c.insertIfNotExist(this.f20305a);
                if (!this.f20308d.isExist(this.f20305a.ssid)) {
                    this.f20308d.insertShelfAddBook(this.f20305a);
                }
                BookshelfHelper.m23879o(this.f20306b, this.f20305a);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM23882a = m23882a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM23882a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfHelper$c */
    public class C6570c implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ AppCompatActivity f20309a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6834g f20310b;

        /* renamed from: c */
        public final /* synthetic */ BookDownloadProvider f20311c;

        /* renamed from: d */
        public final /* synthetic */ Book f20312d;

        public C6570c(final AppCompatActivity val$activity, final InterfaceC6834g val$shelfDao, final BookDownloadProvider val$downloadProvider, final Book val$book) {
            this.f20309a = val$activity;
            this.f20310b = val$shelfDao;
            this.f20311c = val$downloadProvider;
            this.f20312d = val$book;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void unused) {
            BookshelfHelper.m23876l(this.f20309a);
            BookshelfHelper.m23869e(this.f20309a, this.f20310b, this.f20311c, this.f20312d);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.BookshelfHelper$d */
    public class C6571d implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ Book f20313a;

        /* renamed from: b */
        public final /* synthetic */ Context f20314b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6831d f20315c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC6834g f20316d;

        public C6571d(final Book val$book, final Context val$appContext, final InterfaceC6831d val$bookDao, final InterfaceC6834g val$shelfDao) {
            this.f20313a = val$book;
            this.f20314b = val$appContext;
            this.f20315c = val$bookDao;
            this.f20316d = val$shelfDao;
        }

        /* renamed from: a */
        public Void m23884a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Book book = this.f20313a;
            book.setBookPath(C33161u.m134739t(this.f20314b, book).getAbsolutePath());
            if (!this.f20315c.exist(this.f20313a.ssid)) {
                this.f20315c.insertIfNotExist(this.f20313a);
                if (!this.f20316d.isExist(this.f20313a.ssid)) {
                    this.f20316d.insertShelfAddBook(this.f20313a);
                }
                BookshelfHelper.m23879o(this.f20314b, this.f20313a);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM23884a = m23884a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM23884a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfHelper$e */
    public class DialogInterfaceOnClickListenerC6572e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f20317a;

        public DialogInterfaceOnClickListenerC6572e(final Activity val$activity) {
            this.f20317a = val$activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BookshelfHelper.m23875k(this.f20317a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.BookshelfHelper$f */
    public class RunnableC6573f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;

        public RunnableC6573f(final Context val$appContext) {
            this.val$appContext = val$appContext;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6661n.m24289c().m24296i(this.val$appContext);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfHelper$g */
    public class DialogInterfaceOnClickListenerC6574g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f20318a;

        /* renamed from: b */
        public final /* synthetic */ Book f20319b;

        public DialogInterfaceOnClickListenerC6574g(final Activity val$activity, final Book val$book) {
            this.f20318a = val$activity;
            this.f20319b = val$book;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BookshelfHelper.m23874j(this.f20318a, this.f20319b);
        }
    }

    /* renamed from: e */
    public static void m23869e(Activity activity, InterfaceC6834g shelfDao, BookDownloadProvider downloadProvider, Book book) {
        int i11 = 0;
        while (!downloadProvider.m25064f()) {
            i11++;
            downloadProvider.m25062b(1000L);
            if (i11 == 5) {
                break;
            }
        }
        if (!downloadProvider.m25064f() || activity.isFinishing()) {
            return;
        }
        downloadProvider.m25048m(book, shelfDao, null);
        File fileM134752r = C33162v.m134752r(activity, book);
        if (fileM134752r.exists() || C26117w.m106867s(book.cover)) {
            return;
        }
        downloadProvider.m25056u(activity, book.ssid, book.cover, fileM134752r.getAbsolutePath());
    }

    /* renamed from: j */
    public static void m23874j(Context context, Book book) {
        Intent intentM134722K = C33161u.m134722K(true, context, book);
        if (intentM134722K != null) {
            if (!Activity.class.isInstance(context)) {
                intentM134722K.addFlags(268435456);
            }
            context.startActivity(intentM134722K);
        }
    }

    /* renamed from: c */
    public static void m23867c(final AppCompatActivity activity, Book book, InterfaceC6664q downloadUrlGetter) {
        SqliteBookDao sqliteBookDao = new SqliteBookDao(activity);
        SqliteShelfDao sqliteShelfDao = new SqliteShelfDao(activity);
        if (m23871g(activity, book.ssid)) {
            return;
        }
        final BookDownloadProvider bookDownloadProvider = new BookDownloadProvider();
        bookDownloadProvider.m25063c(activity);
        activity.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.bookshelf.BookshelfHelper.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                activity.getLifecycle().removeObserver(this);
                if (event == Lifecycle.Event.ON_DESTROY) {
                    bookDownloadProvider.mo25042d();
                }
            }
        });
        C40496a.m164887c().mo31222a(new C6569b(book, activity.getApplicationContext(), sqliteBookDao, sqliteShelfDao)).mo31204a(activity, new C6568a(activity, downloadUrlGetter, book, sqliteShelfDao, bookDownloadProvider));
    }

    /* renamed from: d */
    public static void m23868d(final AppCompatActivity activity, Book book) {
        SqliteBookDao sqliteBookDao = new SqliteBookDao(activity);
        SqliteShelfDao sqliteShelfDao = new SqliteShelfDao(activity);
        if (m23871g(activity, book.ssid)) {
            return;
        }
        final BookDownloadProvider bookDownloadProvider = new BookDownloadProvider();
        bookDownloadProvider.m25063c(activity);
        activity.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.bookshelf.BookshelfHelper.4
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                activity.getLifecycle().removeObserver(this);
                if (event == Lifecycle.Event.ON_DESTROY) {
                    bookDownloadProvider.mo25042d();
                }
            }
        });
        C40496a.m164887c().mo31222a(new C6571d(book, activity.getApplicationContext(), sqliteBookDao, sqliteShelfDao)).mo31204a(activity, new C6570c(activity, sqliteShelfDao, bookDownloadProvider, book));
    }

    /* renamed from: g */
    public static boolean m23871g(Activity activity, String ssid) {
        Book book = new SqliteShelfDao(activity).get(ssid, SqliteShelfDao.BOOK_INFO_MAPPER);
        if (book == null || book.completed != 1) {
            return false;
        }
        m23878n(activity, book);
        return true;
    }

    /* renamed from: h */
    public static Book m23872h(Context context, String ssid) {
        return new SqliteShelfDao(context).get(ssid, SqliteShelfDao.BOOK_INFO_MAPPER);
    }

    /* renamed from: i */
    public static boolean m23873i(Context context, String ssid) {
        SqliteBookDao sqliteBookDao = new SqliteBookDao(context);
        if (C33960f.m137127c(ssid)) {
            return true;
        }
        return sqliteBookDao.exist(ssid);
    }

    /* renamed from: k */
    public static void m23875k(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) BookShelf.class));
    }

    /* renamed from: l */
    public static void m23876l(Activity activity) {
        m23877m(activity, activity.getString(C25727R.string.already_add_to_bookshelf));
    }

    /* renamed from: m */
    public static void m23877m(Activity activity, String message) {
        new CustomerDialog(activity).m24858C(message).m24867L(C25727R.string.goto_bookshelf, new DialogInterfaceOnClickListenerC6572e(activity)).m24862G(C25727R.string.i_know, null).show();
    }

    /* renamed from: n */
    public static void m23878n(Activity activity, Book book) {
        new CustomerDialog(activity).m24858C(String.format(activity.getString(C25727R.string.download_book_complete_message), book.getTitleWithoutExt())).m24862G(C25727R.string.i_know_download_book, null).m24867L(C25727R.string.read_immediately, new DialogInterfaceOnClickListenerC6574g(activity, book)).show();
    }

    /* renamed from: o */
    public static void m23879o(Context context, Book book) throws Throwable {
        BookSync bookSync = new BookSync();
        bookSync.setUid(AccountManager.m97946E().m97969F().getUid());
        bookSync.setSource(book.book_source);
        bookSync.setOperate(1);
        bookSync.setKey(book.ssid);
        bookSync.setContent(book.extras);
        ArrayList arrayList = new ArrayList();
        arrayList.add(bookSync);
        C6661n.m24289c().m24297j(context, arrayList);
        new Thread(new RunnableC6573f(context.getApplicationContext())).start();
    }

    /* renamed from: f */
    public static void m23870f(AppCompatActivity activity, BookWeb bookWeb) {
    }
}
