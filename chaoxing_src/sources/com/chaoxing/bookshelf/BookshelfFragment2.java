package com.chaoxing.bookshelf;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.AsyncTaskC6662o;
import com.chaoxing.bookshelf.BookAdapter2;
import com.chaoxing.bookshelf.dao.C6616f;
import com.chaoxing.bookshelf.imports.ImportLocalBooksActivity;
import com.chaoxing.bookshelf.wifi.WifiSendActivity;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6833f;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6857d;
import com.chaoxing.download.C6858e;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.download.book.C6849c;
import com.chaoxing.download.book.old.AbstractC6852a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.pathserver.AbstractHandlerC23484a;
import com.chaoxing.pathserver.AsynPathRequest;
import com.chaoxing.pathserver.C23486c;
import com.chaoxing.pathserver.PathResponse;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import p065ce.C3185a;
import p1100xv.C41488a;
import p584ft.AbstractC33148h;
import p584ft.C33161u;
import p584ft.C33162v;
import p622hc.C33621c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookshelfFragment2 extends BaseFragment {

    /* renamed from: A */
    public static final int f20243A = 61188;

    /* renamed from: B */
    public static final int f20244B = 61189;

    /* renamed from: C */
    public static final int f20245C = 61190;

    /* renamed from: D */
    public static final int f20246D = 61191;

    /* renamed from: y */
    public static final String f20247y = "title";

    /* renamed from: z */
    public static final int f20248z = 61187;

    /* renamed from: e */
    public CToolbar f20249e;

    /* renamed from: f */
    public SwipeRecyclerView f20250f;

    /* renamed from: g */
    public BookAdapter2 f20251g;

    /* renamed from: h */
    public BookshelfViewModel f20252h;

    /* renamed from: i */
    public InterfaceC6834g f20253i;

    /* renamed from: j */
    public InterfaceC6831d f20254j;

    /* renamed from: k */
    public InterfaceC6833f f20255k;

    /* renamed from: l */
    public C33621c f20256l;

    /* renamed from: m */
    public AsynPathRequest f20257m;

    /* renamed from: n */
    public HandlerC6563p f20258n;

    /* renamed from: o */
    public BookDownloadProvider f20259o;

    /* renamed from: p */
    public Map<String, BookDownloadListener> f20260p = new HashMap();

    /* renamed from: q */
    public CToolbar.InterfaceC8173c f20261q = new C6554g();

    /* renamed from: r */
    public InterfaceC37626h f20262r = new C6556i();

    /* renamed from: s */
    public Paint f20263s = new Paint();

    /* renamed from: t */
    public InterfaceC37623e f20264t = new C6557j();

    /* renamed from: u */
    public BookAdapter2.InterfaceC6539d f20265u = new C6561n();

    /* renamed from: v */
    public InterfaceC37621c f20266v = new C6550c();

    /* renamed from: w */
    public InterfaceC37622d f20267w = new C6551d();

    /* renamed from: x */
    public boolean f20268x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$a */
    public class C6548a implements InterfaceC6564q {

        /* renamed from: a */
        public final /* synthetic */ HandlerC6565r f20269a;

        /* renamed from: b */
        public final /* synthetic */ Book f20270b;

        public C6548a(final HandlerC6565r val$pathRequestHelper, final Book val$book) {
            this.f20269a = val$pathRequestHelper;
            this.f20270b = val$book;
        }

        @Override // com.chaoxing.bookshelf.BookshelfFragment2.InterfaceC6564q
        /* renamed from: a */
        public void mo23856a() {
            BookshelfFragment2.this.f20258n.setParams(this.f20269a, this.f20270b);
            BookshelfFragment2.this.f20258n.sendEmptyMessage(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$b */
    public class C6549b implements Observer<String> {

        /* renamed from: a */
        public final /* synthetic */ BookDownloadListener f20272a;

        public C6549b(final BookDownloadListener val$downloadListener) {
            this.f20272a = val$downloadListener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String downloadUrl) {
            try {
                Book bookM23746s = this.f20272a.m23746s();
                bookM23746s.setPdzUrl(downloadUrl);
                bookM23746s.setBookProtocol(downloadUrl);
                BookshelfFragment2.this.f20259o.m25048m(bookM23746s, BookshelfFragment2.this.f20253i, this.f20272a);
                File fileM134752r = C33162v.m134752r(BookshelfFragment2.this.getContext(), bookM23746s);
                if (fileM134752r.exists() || C26117w.m106867s(bookM23746s.cover)) {
                    return;
                }
                BookshelfFragment2.this.f20259o.m25056u(BookshelfFragment2.this.getContext(), bookM23746s.ssid, bookM23746s.cover, fileM134752r.getAbsolutePath());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$c */
    public class C6550c implements InterfaceC37621c {
        public C6550c() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) throws IOException {
            BookAdapter2.C6538c c6538c = (BookAdapter2.C6538c) BookshelfFragment2.this.f20250f.findViewHolderForAdapterPosition(adapterPosition);
            if (c6538c.f20144b.getCompleted() == 1) {
                BookshelfFragment2.this.m23850R9(c6538c.f20144b);
                return;
            }
            int iM23750w = c6538c.f20145c.m23750w();
            if (iM23750w == 0 || iM23750w == 3) {
                BookshelfFragment2.this.m23842F9(c6538c);
            } else {
                BookshelfFragment2.this.m23851S9(c6538c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$d */
    public class C6551d implements InterfaceC37622d {
        public C6551d() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int adapterPosition) {
            NewBookShelfActivity.m23945T4(BookshelfFragment2.this, null, 61188);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$e */
    public class C6552e extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ HandlerC6565r f20276a;

        /* renamed from: b */
        public final /* synthetic */ Book f20277b;

        public C6552e(final HandlerC6565r val$pathRequestHelper, final Book val$book) {
            this.f20276a = val$pathRequestHelper;
            this.f20277b = val$book;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj != null) {
                if ("该图书已下架，下载失败!".equals(obj)) {
                    this.f20276a.listener.mo23745j(String.valueOf(this.f20277b.ssid), null);
                    C6518a.m23606k(BookshelfFragment2.this.getActivity(), "该图书无法下载！").m23623s();
                    return;
                }
                if (!obj.equals("验证错误")) {
                    String str = (String) obj;
                    this.f20277b.bookProtocol = str;
                    InterfaceC6834g interfaceC6834g = BookshelfFragment2.this.f20253i;
                    Book book = this.f20277b;
                    interfaceC6834g.updateBookProtocol(book.ssid, book.bookProtocol);
                    BookshelfFragment2.this.m23847K9(this.f20276a, str);
                    return;
                }
                if (!C6660m.m24253m().m24282u(BookshelfFragment2.this.getActivity())) {
                    C6518a.m23606k(BookshelfFragment2.this.getActivity().getApplicationContext(), String.format("请登录后继续下载:《%s》", this.f20277b.title)).m23623s();
                    this.f20276a.listener.mo23745j(String.valueOf(this.f20277b.ssid), null);
                    return;
                }
                BookshelfFragment2.this.f20259o.m25054s(String.valueOf(this.f20277b.getSsid()));
                BookshelfFragment2.this.f20253i.updateCompletedFlag(this.f20277b.getSsid(), 2);
                this.f20276a.listener.mo23738b(this.f20277b.getSsid());
                if (!AccountManager.m97946E().m98009Z(1)) {
                    AccountManager.m97946E().m98029q(1);
                } else {
                    if (AccountManager.m97946E().m98014e0(1)) {
                        return;
                    }
                    AccountManager.m97946E().m98036t0(1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$f */
    public class C6553f implements AsyncTaskC6662o.a {
        public C6553f() {
        }

        @Override // com.chaoxing.bookshelf.AsyncTaskC6662o.a
        /* renamed from: a */
        public void mo23859a() {
            BookshelfFragment2.this.f20268x = false;
            if (BookshelfFragment2.this.isAdded()) {
                BookshelfFragment2.this.f20252h.m23889e();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$g */
    public class C6554g implements CToolbar.InterfaceC8173c {
        public C6554g() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == toolbar.getLeftAction()) {
                BookshelfFragment2.this.getActivity().onBackPressed();
            } else if (view == toolbar.getRightAction()) {
                BookshelfFragment2.this.m23820T9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$h */
    public class C6555h implements C3185a.c {
        public C6555h() {
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String menuItem) {
            if (C26117w.m106852d(menuItem, BookshelfFragment2.this.getString(C25727R.string.includ_book_by_local))) {
                BookshelfFragment2.this.startActivityForResult(new Intent(BookshelfFragment2.this.getContext(), (Class<?>) ImportLocalBooksActivity.class), 61190);
            } else if (C26117w.m106852d(menuItem, BookshelfFragment2.this.getString(C25727R.string.includ_book_by_wifi))) {
                BookshelfFragment2.this.startActivityForResult(new Intent(BookshelfFragment2.this.getContext(), (Class<?>) WifiSendActivity.class), BookshelfFragment2.f20246D);
            } else if (C26117w.m106852d(menuItem, BookshelfFragment2.this.getString(C25727R.string.bookshelf_batch_edit))) {
                NewBookShelfActivity.m23945T4(BookshelfFragment2.this, null, 61188);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$i */
    public class C6556i implements InterfaceC37626h {
        public C6556i() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            if (BookshelfFragment2.this.f20251g.m23716q(position).isImport == 1) {
                BookshelfFragment2 bookshelfFragment2 = BookshelfFragment2.this;
                rightMenu.m154641a(bookshelfFragment2.m23816L9(bookshelfFragment2.getString(C25727R.string.common_rename), -27392));
            }
            BookshelfFragment2 bookshelfFragment22 = BookshelfFragment2.this;
            rightMenu.m154641a(bookshelfFragment22.m23816L9(bookshelfFragment22.getString(C25727R.string.delete), SupportMenu.CATEGORY_MASK));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$j */
    public class C6557j implements InterfaceC37623e {
        public C6557j() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int adapterPosition) {
            Book bookM23716q = BookshelfFragment2.this.f20251g.m23716q(adapterPosition);
            int iM154651c = menuBridge.m154651c();
            if (bookM23716q.isImport != 1) {
                if (iM154651c == 0) {
                    BookshelfFragment2.this.m23840D9(bookM23716q, menuBridge);
                }
            } else if (iM154651c == 0) {
                BookshelfFragment2.this.m23852U9(bookM23716q);
                menuBridge.m154649a();
            } else if (iM154651c == 1) {
                BookshelfFragment2.this.m23840D9(bookM23716q, menuBridge);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$k */
    public class DialogInterfaceOnClickListenerC6558k implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C37625g f20284a;

        public DialogInterfaceOnClickListenerC6558k(final C37625g val$menuBridge) {
            this.f20284a = val$menuBridge;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f20284a.m154649a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$l */
    public class DialogInterfaceOnClickListenerC6559l implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Book f20286a;

        /* renamed from: b */
        public final /* synthetic */ C37625g f20287b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$l$a */
        public class a implements InterfaceC40499d<Void> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(Void unused) {
                List<Book> value = BookshelfFragment2.this.f20252h.m23887c().getValue();
                if (value == null) {
                    value = new ArrayList<>();
                }
                Iterator<Book> it = value.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Objects.equals(it.next().getSsid(), DialogInterfaceOnClickListenerC6559l.this.f20286a.getSsid())) {
                        it.remove();
                        break;
                    }
                }
                BookshelfFragment2.this.f20252h.m23887c().setValue(value);
                BookshelfFragment2.this.f20252h.m23889e();
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$l$b */
        public class b implements InterfaceC40498c<Void> {
            public b() {
            }

            /* renamed from: a */
            public Void m23863a() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(DialogInterfaceOnClickListenerC6559l.this.f20286a);
                C6660m.m24253m().m24266d(arrayList);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ Void doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Void voidM23863a = m23863a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return voidM23863a;
            }
        }

        public DialogInterfaceOnClickListenerC6559l(final Book val$delBook, final C37625g val$menuBridge) {
            this.f20286a = val$delBook;
            this.f20287b = val$menuBridge;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C40496a.m164887c().mo31222a(new b()).mo31204a(BookshelfFragment2.this, new a());
            this.f20287b.m154649a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$m */
    public class C6560m implements Observer<List<Book>> {
        public C6560m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Book> bookList) {
            BookshelfFragment2.this.m23855Z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$n */
    public class C6561n implements BookAdapter2.InterfaceC6539d {
        public C6561n() {
        }

        @Override // com.chaoxing.bookshelf.BookAdapter2.InterfaceC6539d
        /* renamed from: a */
        public BookDownloadListener mo23724a(Book book) {
            BookDownloadListener bookDownloadListener = (BookDownloadListener) BookshelfFragment2.this.f20260p.get(book.getSsid());
            if (bookDownloadListener == null) {
                bookDownloadListener = new BookDownloadListener(BookshelfFragment2.this.getContext(), BookshelfFragment2.this);
                bookDownloadListener.m23751x(book);
                bookDownloadListener.m23753z(C6857d.m25089i(BookshelfFragment2.this.getContext(), book.getSsid()));
                C6858e c6858eM25090j = C6857d.m25090j(book.getSsid());
                if (c6858eM25090j != null) {
                    c6858eM25090j.m25121s(bookDownloadListener);
                    if (C6857d.m25096p(c6858eM25090j.m25107B())) {
                        bookDownloadListener.mo23740e(c6858eM25090j.m25107B());
                        return bookDownloadListener;
                    }
                    if (C6857d.m25095o(c6858eM25090j.m25107B())) {
                        bookDownloadListener.mo23741f(c6858eM25090j.m25107B());
                    }
                }
            }
            return bookDownloadListener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$o */
    public class DialogInterfaceOnClickListenerC6562o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Book f20293a;

        public DialogInterfaceOnClickListenerC6562o(final Book val$book) {
            this.f20293a = val$book;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BookshelfFragment2.this.f20253i.delete(this.f20293a.ssid);
            BookshelfFragment2.this.f20255k.delete(this.f20293a.ssid);
            List<Book> value = BookshelfFragment2.this.f20252h.m23887c().getValue();
            Iterator<Book> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (Objects.equals(it.next().getSsid(), this.f20293a.getSsid())) {
                    it.remove();
                    break;
                }
            }
            BookshelfFragment2.this.f20252h.m23887c().postValue(value);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$p */
    public class HandlerC6563p extends Handler {
        private Book book;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private HandlerC6565r pathRequestHelper;

        public HandlerC6563p() {
        }

        public void setParams(HandlerC6565r pathRequestHelper, Book book) {
            this.pathRequestHelper = pathRequestHelper;
            this.book = book;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            BookshelfFragment2.this.m23846J9(this.pathRequestHelper, this.book);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$q */
    public interface InterfaceC6564q {
        /* renamed from: a */
        void mo23856a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookshelfFragment2$r */
    public class HandlerC6565r extends AbstractHandlerC23484a {
        private static final int MAX_PATH_EXPIRED_TIMES = 3;
        InterfaceC6842a listener;
        InterfaceC6564q pathExpiredListener;
        private int pathExpiredTimes = 0;

        public HandlerC6565r() {
        }

        @Override // com.chaoxing.pathserver.AbstractHandlerC23484a
        public void onException(int errorCode, Exception exception, PathResponse response) {
            String str;
            if (errorCode == 300 || (response != null && response.getErrorCode() == 300)) {
                int i11 = this.pathExpiredTimes;
                this.pathExpiredTimes = i11 + 1;
                if (i11 < 3) {
                    InterfaceC6564q interfaceC6564q = this.pathExpiredListener;
                    if (interfaceC6564q != null) {
                        interfaceC6564q.mo23856a();
                        return;
                    }
                    return;
                }
            }
            this.pathExpiredTimes = 0;
            BookDownloadListener bookDownloadListener = (BookDownloadListener) this.listener;
            Book bookM23746s = bookDownloadListener.m23746s();
            if (bookM23746s.completed == 2) {
                return;
            }
            BookshelfFragment2.this.f20253i.updateCompletedFlag(bookM23746s.ssid, 2);
            String str2 = "can't reach path server exception. ";
            if (response != null && response.getErrorMsg() != null) {
                str2 = "can't reach path server exception. " + response.getErrorMsg();
            }
            if (exception != null) {
                str2 = str2 + exception.getClass().getName();
            }
            if (response != null) {
                str = str2 + " errorCode=" + response.getErrorCode();
            } else {
                str = str2 + " errorCode=" + errorCode;
            }
            IOException iOException = new IOException(str);
            BookAdapter2.C6538c c6538cM23747t = bookDownloadListener.m23747t();
            if (c6538cM23747t != null) {
                c6538cM23747t.f20145c.mo23745j(bookM23746s.getSsid(), iOException);
            }
        }

        @Override // com.chaoxing.pathserver.AbstractHandlerC23484a
        public void processPathResponse(String bookProtocol, PathResponse response) {
            InterfaceC6842a interfaceC6842a = this.listener;
            if (interfaceC6842a == null || !(interfaceC6842a instanceof BookDownloadListener)) {
                return;
            }
            Book bookM23746s = ((BookDownloadListener) interfaceC6842a).m23746s();
            if (bookM23746s.completed == 2) {
                return;
            }
            Book book = new Book();
            book.ssid = response.getSSId();
            book.bookProtocol = bookProtocol;
            book.title = response.getBookName();
            if (response.getMediaType() == null || !response.getMediaType().equals("book/epubpdg")) {
                book.bookType = 0;
            } else {
                book.bookType = 5;
            }
            try {
                String pdzUrl = response.getPdzUrl();
                int iLastIndexOf = pdzUrl.lastIndexOf(47);
                if (iLastIndexOf > -1) {
                    int i11 = iLastIndexOf + 1;
                    pdzUrl = pdzUrl.substring(0, i11) + URLEncoder.encode(pdzUrl.substring(i11), "utf-8");
                }
                book.pdzUrl = pdzUrl;
                Book book2 = BookshelfFragment2.this.f20254j.getBook(bookM23746s.getSsid());
                book2.setBookType(book.getBookType());
                BookshelfFragment2.this.f20254j.update(book2);
                obtainMessage(1, book).sendToTarget();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            C6849c.m25077d(String.valueOf(book.ssid));
        }

        public void setListener(InterfaceC6842a listener) {
            this.listener = listener;
        }

        public void setPathExpiredListener(InterfaceC6564q pathExpiredListener) {
            this.pathExpiredListener = pathExpiredListener;
        }

        @Override // com.chaoxing.pathserver.AbstractHandlerC23484a, android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what == 1) {
                Book book = (Book) msg.obj;
                BookshelfFragment2.this.f20259o.m25048m(book, BookshelfFragment2.this.f20253i, this.listener);
                File fileM134752r = C33162v.m134752r(BookshelfFragment2.this.getContext(), book);
                if (!fileM134752r.exists() && !C26117w.m106867s(book.cover)) {
                    BookshelfFragment2.this.f20259o.m25056u(BookshelfFragment2.this.getActivity(), book.ssid, book.cover, fileM134752r.getAbsolutePath());
                }
            }
        }
    }

    /* renamed from: N9 */
    public final Intent m23848N9(Book book) {
        return C33161u.m134722K(true, getContext(), book);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public C37627i m23816L9(String menu, int backgroundColor) {
        this.f20263s.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f20263s.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: M9 */
    private List<String> m23817M9() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(C25727R.string.includ_book_by_wifi));
        List<Book> value = this.f20252h.m23887c().getValue();
        if (value != null && !value.isEmpty()) {
            arrayList.add(getString(C25727R.string.bookshelf_batch_edit));
        }
        return arrayList;
    }

    /* renamed from: P9 */
    public static BookshelfFragment2 m23818P9(Bundle args) {
        BookshelfFragment2 bookshelfFragment2 = new BookshelfFragment2();
        bookshelfFragment2.setArguments(args);
        return bookshelfFragment2;
    }

    /* renamed from: Q9 */
    private void m23819Q9(int requestCode) {
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", getContext().getPackageName(), null));
            intent.addFlags(268435456);
            startActivityForResult(intent, requestCode);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m23820T9() {
        CToolbar cToolbar = this.f20249e;
        cToolbar.m31338d(cToolbar.getRightAction(), m23817M9(), new C6555h());
    }

    /* renamed from: V9 */
    private void m23821V9() {
        String strM23886b = this.f20252h.m23886b();
        if (strM23886b == null) {
            strM23886b = getString(C25727R.string.my_bookshelf);
        }
        this.f20249e.setTitle(strM23886b);
    }

    /* renamed from: W9 */
    private void m23822W9() {
        this.f20252h.m23887c().observe(getViewLifecycleOwner(), new C6560m());
        this.f20252h.m23889e();
    }

    /* renamed from: D9 */
    public final void m23840D9(Book delBook, C37625g menuBridge) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24883z(C25727R.string.common_delete_message);
        customerDialog.m24867L(C25727R.string.delete, new DialogInterfaceOnClickListenerC6559l(delBook, menuBridge)).m24862G(C25727R.string.cancel, new DialogInterfaceOnClickListenerC6558k(menuBridge)).show();
    }

    /* renamed from: E9 */
    public final void m23841E9(Book book) {
        try {
            File file = new File(C6606a.m24016a(getContext()).getDirectory(), String.valueOf(book.ssid));
            File file2 = new File(file, "dl.temp");
            File file3 = new File(file, "dl.index");
            File file4 = new File(C33161u.m134739t(getContext(), book).getAbsolutePath() + ".temp");
            file2.delete();
            file3.delete();
            file4.delete();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: F9 */
    public final void m23842F9(BookAdapter2.C6538c holder) throws IOException {
        int book_source = holder.f20144b.getBook_source();
        if (book_source == 12) {
            m23845I9(holder);
            return;
        }
        if (book_source == 14) {
            m23843G9(holder);
            return;
        }
        if (holder.f20144b.getBookProtocol() == null) {
            AbstractC6852a index = AbstractC6852a.getIndex(C6606a.m24016a(getContext()).getDirectory(), holder.f20144b.ssid, true);
            if (index != null) {
                holder.f20144b.setBookProtocol(index.getBookProtocol());
            }
            if (holder.f20144b.getBookProtocol() != null && this.f20253i.updateBookProtocol(holder.f20144b.getSsid(), holder.f20144b.getBookProtocol())) {
                m23841E9(holder.f20144b);
            }
        }
        if (holder.f20144b.getBookProtocol() == null) {
            return;
        }
        if (!holder.f20144b.getBookProtocol().startsWith("book://")) {
            m23844H9(holder);
            return;
        }
        String strM24277p = C6660m.m24253m().m24277p(getContext());
        if (C33960f.m137129e(strM24277p) || Objects.equals(strM24277p, "guest")) {
            strM24277p = "unRegister";
        }
        String str = C6660m.m24253m().m24278q() + "";
        this.f20257m.setUserName(strM24277p);
        this.f20257m.setUniqueId(str);
        this.f20257m.setClient(this.f20256l);
        BookDownloadListener bookDownloadListener = holder.f20145c;
        HandlerC6565r handlerC6565r = new HandlerC6565r();
        handlerC6565r.setContext(getActivity()).setPathClient(this.f20257m).setAlert(false);
        handlerC6565r.setListener(bookDownloadListener);
        this.f20258n = new HandlerC6563p();
        Book book = holder.f20144b;
        handlerC6565r.setPathExpiredListener(new C6548a(handlerC6565r, book));
        holder.f20145c.mo23740e(book.getSsid());
        if (book.completed == 2) {
            this.f20253i.updateCompletedFlag(book.getSsid(), 0);
            book.completed = 0;
        }
        if (book.getBookProtocol() == null) {
            handlerC6565r.onException(0, null, null);
        } else {
            m23847K9(handlerC6565r, book.getBookProtocol());
            C6849c.m25076c(String.valueOf(book.ssid), handlerC6565r);
        }
    }

    /* renamed from: G9 */
    public final void m23843G9(BookAdapter2.C6538c holder) {
        BookDownloadListener bookDownloadListener = holder.f20145c;
        C6660m.m24253m().m24271i().mo24307a(holder.f20144b).observe(this, new C6549b(bookDownloadListener));
        Book book = holder.f20144b;
        if (book.completed == 2) {
            this.f20253i.updateCompletedFlag(book.getSsid(), 0);
            book.completed = 0;
        }
        File fileM134752r = C33162v.m134752r(getContext(), book);
        if (!fileM134752r.exists() && !C26117w.m106867s(book.cover)) {
            this.f20259o.m25056u(getActivity(), book.ssid, book.cover, fileM134752r.getAbsolutePath());
        }
        bookDownloadListener.mo23740e(book.getSsid());
    }

    /* renamed from: H9 */
    public final void m23844H9(BookAdapter2.C6538c holder) {
        if (!this.f20256l.isReady()) {
            this.f20256l.m135938f(getContext());
            this.f20256l.m135936d();
        }
        try {
            C6660m.m24253m().m24255B(getActivity(), holder.f20144b.bookProtocol);
            Book book = holder.f20144b;
            book.pdzUrl = book.bookProtocol;
            this.f20259o.m25049n(book, this.f20253i, holder.f20145c, AbstractC33148h.f127434e, AbstractC33148h.f127440k, AbstractC33148h.f127441l);
            File fileM134752r = C33162v.m134752r(getContext(), holder.f20144b);
            if (!fileM134752r.exists() && !C26117w.m106867s(holder.f20144b.cover)) {
                BookDownloadProvider bookDownloadProvider = this.f20259o;
                Context context = getContext();
                Book book2 = holder.f20144b;
                bookDownloadProvider.m25056u(context, book2.ssid, book2.cover, fileM134752r.getAbsolutePath());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Book book3 = holder.f20144b;
        if (book3.completed == 2) {
            this.f20253i.updateCompletedFlag(book3.getSsid(), 0);
            holder.f20144b.completed = 0;
        }
        holder.m23722j();
    }

    /* renamed from: I9 */
    public final void m23845I9(BookAdapter2.C6538c holder) {
        Book book = holder.f20144b;
        if (!this.f20256l.isReady()) {
            this.f20256l.m135938f(getActivity());
            this.f20256l.m135936d();
        }
        try {
            BookDownloadListener bookDownloadListener = holder.f20145c;
            this.f20259o.m25045j(book, this.f20253i, bookDownloadListener);
            File file = new File(C33162v.m134756v(getContext(), book));
            if (!file.exists() && !C26117w.m106867s(book.cover)) {
                this.f20259o.m25056u(getContext(), book.ssid, book.cover, file.getAbsolutePath());
            }
            bookDownloadListener.mo23740e(book.getSsid());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (book.completed == 2) {
            this.f20253i.updateCompletedFlag(book.getSsid(), 0);
            book.completed = 0;
        }
    }

    /* renamed from: K9 */
    public final void m23847K9(HandlerC6565r pathRequestHelper, String bookProtocol) {
        if (!this.f20256l.isReady()) {
            this.f20256l.m135938f(getActivity());
            this.f20256l.m135936d();
        }
        pathRequestHelper.execute(bookProtocol);
    }

    /* renamed from: O9 */
    public final void m23849O9() {
        this.f20253i = new SqliteShelfDao(getContext());
        this.f20254j = new SqliteBookDao(getContext());
        this.f20255k = new C6616f(getContext());
        C33621c c33621c = new C33621c();
        this.f20256l = c33621c;
        c33621c.m135938f(getContext());
        this.f20257m = new AsynPathRequest(new C23486c());
        BookDownloadProvider bookDownloadProvider = new BookDownloadProvider();
        this.f20259o = bookDownloadProvider;
        bookDownloadProvider.m25063c(getContext());
    }

    /* renamed from: S9 */
    public final void m23851S9(BookAdapter2.C6538c holder) {
        this.f20253i.updateCompletedFlag(holder.f20144b.getSsid(), 2);
        Book book = holder.f20144b;
        book.completed = 2;
        this.f20259o.m25054s(String.valueOf(book.getSsid()));
    }

    /* renamed from: U9 */
    public final void m23852U9(Book book) {
        Intent intent = new Intent(getContext(), (Class<?>) RenameBookActivity.class);
        intent.putExtra(RenameBookActivity.f20441j, book.ssid);
        startActivityForResult(intent, 61189);
    }

    /* renamed from: X9 */
    public final void m23853X9(final Book book) {
        new CustomerDialog(getActivity()).m24883z(C25727R.string.book_not_exist_sure_to_delte).m24862G(C25727R.string.cancel, null).m24867L(C25727R.string.delete, new DialogInterfaceOnClickListenerC6562o(book)).show();
    }

    /* renamed from: Y9 */
    public final void m23854Y9() {
        if (this.f20268x) {
            return;
        }
        this.f20268x = true;
        AsyncTaskC6662o asyncTaskC6662o = new AsyncTaskC6662o(getContext(), this.f20253i);
        asyncTaskC6662o.setSyncListener(new C6553f());
        asyncTaskC6662o.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
    }

    /* renamed from: Z9 */
    public final void m23855Z9() {
        List<Book> value = this.f20252h.m23887c().getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        this.f20251g.m23720u(value);
        this.f20251g.notifyDataSetChanged();
    }

    /* renamed from: J9 */
    public final void m23846J9(final HandlerC6565r pathRequestHelper, final Book book) {
        C6660m.m24253m().m24254A(getActivity(), book, new C6552e(pathRequestHelper, book));
    }

    /* renamed from: R9 */
    public final void m23850R9(Book book) {
        Resource resourceM24264b;
        Intent intentM23848N9 = m23848N9(book);
        if (intentM23848N9 != null) {
            String strM24277p = C6660m.m24253m().m24277p(getContext());
            if (strM24277p != null) {
                intentM23848N9.putExtra("extra_user_name", strM24277p);
                intentM23848N9.putExtra("extra_cloud_svr", "https://cloud.chaoxing.com/chaoxing_cloud");
            }
            startActivityForResult(intentM23848N9, 61187);
            int i11 = book.book_source;
            String str = book.extras;
            if (((i11 == 4 && book.bookType == 1) || i11 == 14) && !C33960f.m137127c(str) && (resourceM24264b = C6660m.m24253m().m24264b(book)) != null) {
                C6660m.m24253m().m24263a(getContext(), resourceM24264b);
            }
            C26112r.m106791x(getActivity(), C41488a.m167902b(book.toNameValuePairs()));
            return;
        }
        m23853X9(book);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m23849O9();
        this.f20252h = (BookshelfViewModel) new ViewModelProvider(this).get(BookshelfViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f20252h.m23888d(arguments.getString("title"));
        }
        m23821V9();
        m23822W9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61187) {
            this.f20251g.m23715p();
            this.f20252h.m23889e();
            return;
        }
        if (requestCode == 61188) {
            if (resultCode == -1) {
                this.f20252h.m23889e();
            }
        } else if (requestCode == 61189) {
            if (resultCode == -1) {
                this.f20252h.m23889e();
            }
        } else {
            if (requestCode != 61190 && requestCode != 61191) {
                return;
            }
            this.f20252h.m23889e();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.fragment_bookshelf, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        BookDownloadProvider bookDownloadProvider = this.f20259o;
        if (bookDownloadProvider != null) {
            bookDownloadProvider.mo25042d();
            this.f20259o = null;
        }
        C33621c c33621c = this.f20256l;
        if (c33621c != null) {
            c33621c.m135939g();
            this.f20256l = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m23854Y9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        CToolbar cToolbar = (CToolbar) view.findViewById(C25727R.id.toolbar);
        this.f20249e = cToolbar;
        cToolbar.getRightAction().setActionIcon(C25727R.drawable.home_menu_left);
        this.f20249e.setOnActionClickListener(this.f20261q);
        this.f20250f = (SwipeRecyclerView) view.findViewById(C25727R.id.rv_book);
        this.f20250f.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f20250f.setSwipeMenuCreator(this.f20262r);
        this.f20250f.setOnItemClickListener(this.f20266v);
        this.f20250f.setOnItemLongClickListener(this.f20267w);
        this.f20250f.setOnItemMenuClickListener(this.f20264t);
        BookAdapter2 bookAdapter2 = new BookAdapter2(getContext());
        this.f20251g = bookAdapter2;
        bookAdapter2.m23719t(this.f20265u);
        this.f20250f.setAdapter(this.f20251g);
    }
}
