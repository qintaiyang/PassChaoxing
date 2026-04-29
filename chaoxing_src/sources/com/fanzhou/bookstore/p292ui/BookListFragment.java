package com.fanzhou.bookstore.p292ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.bookshelf.C6661n;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.bookshelf.imports.C6649g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6843b;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.download.error.FileAlreadyExistException;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.BookInfo;
import com.fanzhou.bookstore.p292ui.C25798b;
import com.fanzhou.document.C25820b;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26113s;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p1100xv.C41488a;
import p1135yv.C41783j;
import p584ft.C33162v;
import sv.C40097a;
import tv.C40361d;
import tv.C40382f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookListFragment extends Fragment implements AdapterView.OnItemClickListener, AbsListView.OnScrollListener, C25798b.b {

    /* renamed from: E */
    public static final int f98445E = 1026562;

    /* renamed from: F */
    public static final int f98446F = 1;

    /* renamed from: G */
    public static final int f98447G = 2;

    /* renamed from: H */
    public static final int f98448H = 3;

    /* renamed from: I */
    public static final String f98449I = "com.superlib.opds.downloaded";

    /* renamed from: A */
    public List<C40382f> f98450A;

    /* renamed from: d */
    public View f98454d;

    /* renamed from: e */
    public ListView f98455e;

    /* renamed from: f */
    public View f98456f;

    /* renamed from: g */
    public RelativeLayout f98457g;

    /* renamed from: h */
    public View f98458h;

    /* renamed from: i */
    public List<BookInfo> f98459i;

    /* renamed from: j */
    public List<BookInfo> f98460j;

    /* renamed from: k */
    public C25798b f98461k;

    /* renamed from: l */
    public String f98462l;

    /* renamed from: n */
    public String f98464n;

    /* renamed from: o */
    public int f98465o;

    /* renamed from: t */
    public C40361d f98470t;

    /* renamed from: u */
    public InterfaceC6834g f98471u;

    /* renamed from: v */
    public InterfaceC6831d f98472v;

    /* renamed from: w */
    public SharedPreferences f98473w;

    /* renamed from: x */
    public String f98474x;

    /* renamed from: y */
    public BookDownloadProvider f98475y;

    /* renamed from: z */
    public C25741g f98476z;

    /* renamed from: m */
    public boolean f98463m = false;

    /* renamed from: p */
    public int f98466p = 1;

    /* renamed from: q */
    public int f98467q = 0;

    /* renamed from: r */
    public boolean f98468r = false;

    /* renamed from: s */
    public final int f98469s = 64;

    /* renamed from: B */
    public C25836a f98451B = C25836a.m105597h();

    /* renamed from: C */
    public BroadcastReceiver f98452C = new C25735a();

    /* renamed from: D */
    @SuppressLint({"HandlerLeak"})
    public Handler f98453D = new HandlerC25736b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.BookListFragment$a */
    public class C25735a extends BroadcastReceiver {
        public C25735a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.superlib.opds.downloaded") && BookListFragment.this.f98461k != null) {
                BookListFragment.this.f98461k.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.bookstore.ui.BookListFragment$b */
    public class HandlerC25736b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25736b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C25820b c25820b = (C25820b) msg.obj;
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3 && c25820b != null) {
                        BookListFragment.this.f98466p = c25820b.m105396a();
                    }
                } else if (c25820b != null) {
                    BookListFragment.this.f98457g.setVisibility(8);
                    BookListFragment.this.f98467q = c25820b.m105399d();
                    BookListFragment.this.f98466p = c25820b.m105396a();
                } else {
                    C6518a.m23606k(BookListFragment.this.getActivity(), "数据加载失败").m23623s();
                }
            } else {
                BookListFragment.this.f98461k.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.BookListFragment$c */
    public class C25737c extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ boolean f98478a;

        public C25737c(final boolean val$add) {
            this.f98478a = val$add;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            BookListFragment.this.f98457g.setVisibility(8);
            BookListFragment.this.f98458h.setVisibility(8);
            BookListFragment.this.f98455e.setFooterDividersEnabled(false);
            BookListFragment.this.f98468r = false;
            C25820b c25820b = (C25820b) obj;
            if (c25820b != null) {
                if (this.f98478a) {
                    BookListFragment.this.f98453D.obtainMessage(3, c25820b).sendToTarget();
                } else {
                    if (c25820b.m105399d() == 1) {
                        BookListFragment.this.f98455e.setFooterDividersEnabled(true);
                        BookListFragment.this.f98455e.removeFooterView(BookListFragment.this.f98456f);
                    }
                    BookListFragment.this.f98453D.obtainMessage(2, c25820b).sendToTarget();
                }
            }
            BookListFragment.this.f98459i.addAll(BookListFragment.this.f98460j);
            BookListFragment.this.f98461k.notifyDataSetChanged();
            if (BookListFragment.this.f98463m && !this.f98478a && BookListFragment.this.f98459i.size() == 0) {
                C6518a.m23605j(BookListFragment.this.getActivity(), C25727R.string.search_null).m23623s();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            BookListFragment.this.f98468r = true;
            if (this.f98478a) {
                BookListFragment.this.f98455e.setFooterDividersEnabled(true);
                BookListFragment.this.f98457g.setVisibility(0);
            } else {
                BookListFragment.this.f98458h.setVisibility(0);
                BookListFragment.this.f98457g.setVisibility(8);
                BookListFragment.this.f98455e.setFooterDividersEnabled(false);
                BookListFragment.this.f98459i.clear();
                BookListFragment.this.f98461k.notifyDataSetChanged();
            }
            BookListFragment.this.f98468r = true;
            BookListFragment.this.f98460j.clear();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            BookInfo bookInfo = (BookInfo) obj;
            BookListFragment.this.f98460j.add(bookInfo);
            if (C26113s.m106797a(bookInfo.getBookCover())) {
                BookListFragment.this.m105162B9(bookInfo.getBookCover());
            }
            if (C26113s.m106797a(bookInfo.getBookPath())) {
                bookInfo.setSsnum(C26104j.m106658d(bookInfo.getBookPath()));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.BookListFragment$d */
    public class C25738d extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f98480a;

        public C25738d(final String val$path) {
            this.f98480a = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f98480a);
            }
            BookListFragment.this.f98461k.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.bookstore.ui.BookListFragment$e */
    public class RunnableC25739e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC25739e() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            FragmentActivity activity = BookListFragment.this.getActivity();
            if (activity != null) {
                C6661n.m24289c().m24296i(activity);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.BookListFragment$f */
    public class DialogInterfaceOnClickListenerC25740f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC25740f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BookListFragment.this.m105140F9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.BookListFragment$g */
    public class C25741g extends C6843b {

        /* renamed from: a */
        public Book f98483a;

        public C25741g(Book book) {
            this.f98483a = book;
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: d */
        public void mo23739d(String id2) {
            Book book = this.f98483a;
            book.completed = 1;
            BookListFragment.this.f98471u.updateCompletedFlag(book.ssid, System.currentTimeMillis());
            BookListFragment.this.f98453D.obtainMessage(1).sendToTarget();
            Intent intent = new Intent();
            intent.setAction("com.superlib.opds.downloaded");
            intent.putExtra("ssid", id2);
            if (BookListFragment.this.getActivity() != null) {
                LocalBroadcastManager.getInstance(BookListFragment.this.getActivity()).sendBroadcast(intent);
            }
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: e */
        public void mo23740e(String id2) throws IOException {
            BookListFragment.this.m105160y9(id2);
            BookListFragment.this.f98461k.notifyDataSetChanged();
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: j */
        public void mo23745j(String id2, Throwable error) {
            if (error instanceof FileAlreadyExistException) {
                mo23739d(id2);
            }
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: f */
        public void mo23741f(String id2) throws IOException {
            super.mo23741f(id2);
            mo23740e(id2);
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: b */
        public void mo23738b(String id2) {
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: g */
        public void mo23742g(String id2, long existLength, long totalLength, long speed) {
        }
    }

    /* renamed from: A9 */
    public final void m105161A9(final BookInfo bookInfo) throws Throwable {
        bookInfo.setState(1);
        bookInfo.setBookType(Book.getBookType(bookInfo.getFileType()));
        String bookPath = bookInfo.getBookPath();
        String bookCover = bookInfo.getBookCover();
        this.f98474x = C26104j.m106658d(bookCover);
        Book book = new Book();
        book.setSsid(bookInfo.getSsnum());
        if ("1".equals(bookInfo.getBookCls())) {
            book.book_source = 7;
        } else if ("2".equals(bookInfo.getBookCls())) {
            book.book_source = 6;
        } else if ("3".equals(bookInfo.getBookCls())) {
            book.book_source = 8;
        }
        book.title = bookInfo.getTitle();
        book.bookProtocol = bookPath;
        int bookType = Book.getBookType(bookInfo.getFileType());
        book.bookType = bookType;
        if (bookType == -1) {
            book.bookType = 5;
        }
        book.cover = bookCover;
        if (m105159x9(book, bookPath)) {
            m105143K9(C25727R.string.already_add_to_bookshelf);
            ArrayList arrayList = new ArrayList();
            arrayList.add(C25797a.m105338b().m105339a(getActivity(), bookInfo));
            C6661n.m24289c().m24297j(getActivity(), arrayList);
            new Thread(new RunnableC25739e()).start();
            C26112r.m106717G(getActivity(), C41488a.m167902b(book.toNameValuePairs()));
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (totalItemCount <= 1 || firstVisibleItem <= 0 || Math.abs((totalItemCount - firstVisibleItem) - visibleItemCount) > 1 || !C33960f.m137136l(getActivity()) || this.f98468r || this.f98466p >= this.f98467q) {
            return;
        }
        m105141H9();
    }

    /* renamed from: E9 */
    private void m105139E9(BookInfo bookInfo) {
        Intent intent = new Intent(getActivity(), (Class<?>) OpdsBookDetailActivity.class);
        intent.putExtra("bookInfo", bookInfo);
        startActivityForResult(intent, 64);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m105140F9() {
        Intent intent = new Intent(getContext(), (Class<?>) BookShelf.class);
        intent.setFlags(67108864);
        startActivity(intent);
    }

    /* renamed from: H9 */
    private void m105141H9() {
        this.f98466p++;
        this.f98456f.setVisibility(0);
        m105165G9(true);
    }

    /* renamed from: I9 */
    private void m105142I9(String taskId) {
        C40382f c40382f = null;
        for (C40382f c40382f2 : this.f98450A) {
            if (c40382f2.m163994v().equals(taskId)) {
                c40382f = c40382f2;
            }
        }
        this.f98450A.remove(c40382f);
    }

    /* renamed from: K9 */
    private void m105143K9(int message) {
        new CustomerDialog(getActivity()).m24883z(message).m24867L(C25727R.string.goto_bookshelf, new DialogInterfaceOnClickListenerC25740f()).m24862G(C25727R.string.i_know, null).show();
    }

    /* renamed from: x9 */
    private boolean m105159x9(final Book book, String bookUrl) {
        if (C26117w.m106867s(book.ssid)) {
            return false;
        }
        book.classify = this.f98473w.getString("classify", null);
        book.pdzUrl = bookUrl;
        C25741g c25741g = new C25741g(book);
        this.f98476z = c25741g;
        this.f98475y.m25048m(book, this.f98471u, c25741g);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y9 */
    public void m105160y9(String id2) throws IOException {
        String strM4699h = C3030c.m4699h(String.valueOf(this.f98474x));
        File fileM134753s = C33162v.m134753s(getContext(), id2);
        File file = new File(strM4699h);
        if (!fileM134753s.getParentFile().exists()) {
            fileM134753s.getParentFile().mkdir();
        }
        if (fileM134753s.exists() || !file.exists()) {
            return;
        }
        new C6649g().m24132d(file, fileM134753s.getParentFile(), fileM134753s.getName());
    }

    /* renamed from: C9 */
    public final String m105163C9(int seriesId) {
        return String.format(this.f98462l, Integer.valueOf(seriesId), Integer.valueOf(this.f98466p));
    }

    /* renamed from: D9 */
    public final String m105164D9(String keyWord) {
        return String.format(this.f98462l, keyWord, Integer.valueOf(this.f98466p));
    }

    /* renamed from: G9 */
    public void m105165G9(final boolean add) {
        if (!add) {
            this.f98466p = 1;
            C40361d c40361d = this.f98470t;
            if (c40361d != null && !c40361d.m106461l()) {
                this.f98470t.m106455d(true);
            }
        }
        C40361d c40361d2 = new C40361d(new C25737c(add));
        this.f98470t = c40361d2;
        int i11 = this.f98465o;
        if (i11 > -1) {
            c40361d2.m106456f(m105163C9(i11));
        } else {
            c40361d2.m106456f(m105164D9(this.f98464n));
        }
    }

    /* renamed from: J9 */
    public void m105166J9(String keyWord) {
        this.f98464n = keyWord;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        if (this.f98452C != null) {
            LocalBroadcastManager.getInstance(getActivity()).unregisterReceiver(this.f98452C);
        }
        C25741g c25741g = this.f98476z;
        if (c25741g != null) {
            this.f98475y.m25059x(String.valueOf(c25741g.f98483a.ssid), this.f98476z);
        }
        this.f98475y.mo25042d();
        C40361d c40361d = this.f98470t;
        if (c40361d != null && !c40361d.m106461l()) {
            this.f98470t.m106455d(true);
        }
        List<C40382f> list = this.f98450A;
        if (list != null && list.size() > 0) {
            for (C40382f c40382f : this.f98450A) {
                if (c40382f != null && !c40382f.m106461l()) {
                    c40382f.m106455d(true);
                }
            }
        }
        super.onDestroy();
    }

    /* renamed from: z9 */
    public void m105168z9() {
        this.f98458h.setVisibility(8);
    }

    /* renamed from: B9 */
    public final void m105162B9(String bookCover) {
        String strM4699h = C3030c.m4699h(C26104j.m106658d(bookCover));
        if (!C26117w.m106865q(strM4699h) && !new File(strM4699h).exists()) {
            this.f98451B.m105607l(bookCover, new C25738d(strM4699h));
        }
    }

    @Override // com.fanzhou.bookstore.p292ui.C25798b.b
    /* renamed from: Z6 */
    public void mo105167Z6(BookInfo bookInfo) throws Throwable {
        m105161A9(bookInfo);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getArguments() != null) {
            this.f98462l = getArguments().getString(C40097a.c.f146145g);
            this.f98463m = getArguments().getBoolean("isSearch", false);
            this.f98464n = getArguments().getString("keyWord");
            this.f98465o = getArguments().getInt("seriesId", -1);
        }
        this.f98450A = new ArrayList();
        this.f98459i = new ArrayList();
        this.f98460j = new ArrayList();
        C25798b c25798b = new C25798b(getActivity(), this.f98459i, this.f98471u);
        this.f98461k = c25798b;
        c25798b.m105342c(this);
        this.f98455e.setAdapter((ListAdapter) this.f98461k);
        this.f98455e.setOnItemClickListener(this);
        this.f98455e.setOnScrollListener(this);
        if (this.f98462l != null && this.f98464n != null) {
            m105165G9(false);
        }
        if (this.f98465o > -1) {
            m105165G9(false);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.superlib.opds.downloaded");
        LocalBroadcastManager.getInstance(getActivity()).registerReceiver(this.f98452C, intentFilter);
        BookDownloadProvider bookDownloadProvider = new BookDownloadProvider();
        this.f98475y = bookDownloadProvider;
        bookDownloadProvider.m25063c(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f98471u = new C6619i(requireContext());
        this.f98472v = new SqliteBookDao(requireContext());
        this.f98473w = requireContext().getSharedPreferences("ssreader", 0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.fragment_book_list, (ViewGroup) null);
        this.f98454d = viewInflate;
        this.f98455e = (ListView) viewInflate.findViewById(C25727R.id.contentLv);
        this.f98458h = this.f98454d.findViewById(C25727R.id.waitPressBar);
        View viewInflate2 = inflater.inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        this.f98456f = viewInflate2;
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate2.findViewById(C25727R.id.rlWaitMore);
        this.f98457g = relativeLayout;
        relativeLayout.setVisibility(8);
        this.f98455e.addFooterView(this.f98456f);
        this.f98458h.setVisibility(0);
        this.f98455e.setFooterDividersEnabled(false);
        View view = this.f98454d;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
        NBSActionInstrumentation.onItemClickEnter(arg1, arg2);
        m105139E9(this.f98459i.get(arg2));
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
