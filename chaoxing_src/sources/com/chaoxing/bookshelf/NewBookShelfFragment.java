package com.chaoxing.bookshelf;

import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelfTouchHelpCallback;
import com.chaoxing.bookshelf.NewBookShelfAdapter;
import com.chaoxing.bookshelf.dao.BookSync;
import com.chaoxing.bookshelf.dao.C6616f;
import com.chaoxing.bookshelf.dao.C6620j;
import com.chaoxing.bookshelf.view.BookShelfRecyclerView;
import com.chaoxing.core.dao.C6768h;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6833f;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.reader.ReadingRecordLoader;
import com.chaoxing.reader.ReadingRecordLoaderCallback;
import com.chaoxing.reader.p262db.ReadingRecord;
import com.chaoxing.router.reader.bean.CBook;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o40.C38092b;
import p584ft.C33161u;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NewBookShelfFragment extends Fragment {

    /* renamed from: d */
    public String f20406d;

    /* renamed from: e */
    public View f20407e;

    /* renamed from: f */
    public TextView f20408f;

    /* renamed from: g */
    public Button f20409g;

    /* renamed from: h */
    public BookShelfRecyclerView f20410h;

    /* renamed from: k */
    public NewBookShelfAdapter f20413k;

    /* renamed from: l */
    public BookShelfTouchHelpCallback f20414l;

    /* renamed from: m */
    public ItemTouchHelper f20415m;

    /* renamed from: o */
    public InterfaceC6831d f20417o;

    /* renamed from: p */
    public InterfaceC6834g f20418p;

    /* renamed from: r */
    public ReadingRecordLoader f20420r;

    /* renamed from: s */
    public String f20421s;

    /* renamed from: t */
    public Button f20422t;

    /* renamed from: u */
    public TextView f20423u;

    /* renamed from: v */
    public BookDownloadProvider f20424v;

    /* renamed from: w */
    public InterfaceC6833f f20425w;

    /* renamed from: x */
    public boolean f20426x;

    /* renamed from: i */
    public List<Book> f20411i = new ArrayList();

    /* renamed from: j */
    public List<Book> f20412j = new ArrayList();

    /* renamed from: n */
    public Map<String, ReadingRecord> f20416n = new HashMap();

    /* renamed from: q */
    public HandlerC6598l f20419q = new HandlerC6598l(this, null);

    /* renamed from: y */
    public NewBookShelfAdapter.InterfaceC6586c f20427y = new C6588b();

    /* renamed from: z */
    public BookShelfTouchHelpCallback.InterfaceC6541a f20428z = new C6593g();

    /* renamed from: A */
    public ReadingRecordLoaderCallback f20405A = new C6587a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$a */
    public class C6587a implements ReadingRecordLoaderCallback {
        public C6587a() {
        }

        @Override // com.chaoxing.reader.ReadingRecordLoaderCallback
        public void onComplete(String userId, CBook cBook, ReadingRecord record) {
            NewBookShelfFragment.this.f20416n.put(cBook.getSsid(), record);
            NewBookShelfFragment.this.m23994S9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$b */
    public class C6588b implements NewBookShelfAdapter.InterfaceC6586c {
        public C6588b() {
        }

        @Override // com.chaoxing.bookshelf.NewBookShelfAdapter.InterfaceC6586c
        /* renamed from: a */
        public boolean mo23952a(Book book) {
            return NewBookShelfFragment.this.m23987E9(book);
        }

        @Override // com.chaoxing.bookshelf.NewBookShelfAdapter.InterfaceC6586c
        /* renamed from: b */
        public Book mo23953b(Book book) {
            return NewBookShelfFragment.this.m23990I9(book);
        }

        @Override // com.chaoxing.bookshelf.NewBookShelfAdapter.InterfaceC6586c
        /* renamed from: c */
        public float mo23954c(Book book) {
            return NewBookShelfFragment.this.m23991J9(book);
        }

        @Override // com.chaoxing.bookshelf.NewBookShelfAdapter.InterfaceC6586c
        /* renamed from: d */
        public void mo23955d(NewBookShelfAdapter.BookViewHolder holder) {
            NewBookShelfFragment.this.f20415m.startDrag(holder);
        }

        @Override // com.chaoxing.bookshelf.NewBookShelfAdapter.InterfaceC6586c
        /* renamed from: e */
        public void mo23956e(Book book) {
            if (NewBookShelfFragment.this.m23987E9(book)) {
                NewBookShelfFragment.this.m23993R9(book);
            } else {
                NewBookShelfFragment.this.f20412j.add(book);
            }
            NewBookShelfFragment.this.m23966Q9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$c */
    public class DialogInterfaceOnClickListenerC6589c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC6589c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NewBookShelfFragment.this.m23988F9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$d */
    public class C6590d implements InterfaceC40499d<Long> {
        public C6590d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Long clearSize) {
            NewBookShelfFragment.this.f20426x = true;
            C6518a.m23606k(NewBookShelfFragment.this.getActivity(), "操作成功").m23623s();
            NewBookShelfFragment newBookShelfFragment = NewBookShelfFragment.this;
            newBookShelfFragment.m23992O9(newBookShelfFragment.f20421s);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$e */
    public class C6591e implements InterfaceC40498c<Long> {

        /* renamed from: a */
        public final /* synthetic */ List f20433a;

        public C6591e(final List val$delBooks) {
            this.f20433a = val$delBooks;
        }

        /* renamed from: a */
        public Long m23997a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6660m.m24253m().m24266d(this.f20433a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return 0L;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Long doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lM23997a = m23997a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lM23997a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$f */
    public class RunnableC6592f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (NewBookShelfFragment.this.getActivity() != null && !NewBookShelfFragment.this.getActivity().isFinishing()) {
                    C6518a.m23606k(NewBookShelfFragment.this.getActivity(), "操作成功").m23623s();
                    NewBookShelfFragment.this.getActivity().setResult(-1);
                    NewBookShelfFragment.this.getActivity().finish();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC6592f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int size = NewBookShelfFragment.this.f20411i.size();
            for (int i11 = 0; i11 < size; i11++) {
                NewBookShelfFragment.this.f20418p.updateOrder(((Book) NewBookShelfFragment.this.f20411i.get(i11)).getSsid(), size - i11);
            }
            NewBookShelfFragment.this.f20408f.post(new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$g */
    public class C6593g implements BookShelfTouchHelpCallback.InterfaceC6541a {
        @Override // com.chaoxing.bookshelf.BookShelfTouchHelpCallback.InterfaceC6541a
        public boolean onMove(int srcPosition, int targetPosition) {
            if (srcPosition == targetPosition) {
                return true;
            }
            NewBookShelfFragment.this.f20409g.setVisibility(0);
            NewBookShelfFragment.this.f20413k.notifyItemMoved(srcPosition, targetPosition);
            Collections.swap(NewBookShelfFragment.this.f20411i, srcPosition, targetPosition);
            return true;
        }

        public C6593g() {
        }

        @Override // com.chaoxing.bookshelf.BookShelfTouchHelpCallback.InterfaceC6541a
        /* renamed from: a */
        public void mo23757a(int adapterPosition) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$h */
    public class C6594h implements InterfaceC39432g<List<Book>> {
        public C6594h() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<Book> books) throws Exception {
            NewBookShelfFragment.this.f20411i.clear();
            NewBookShelfFragment.this.f20412j.clear();
            NewBookShelfFragment.this.f20411i.addAll(books);
            NewBookShelfFragment.this.f20413k.notifyDataSetChanged();
            NewBookShelfFragment.this.m23966Q9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$i */
    public class C6595i implements InterfaceC39440o<Cursor, List<Book>> {
        public C6595i() {
        }

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Book> apply(Cursor s11) throws Exception {
            ArrayList arrayList = new ArrayList();
            new C6768h().query(arrayList, s11, SqliteShelfDao.BOOK_INFO_MAPPER);
            s11.close();
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (C26117w.m106852d(((Book) arrayList.get(i11)).ssid, BookShelfFragment.f20179q)) {
                    arrayList.remove(i11);
                    return arrayList;
                }
            }
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$j */
    public class C6596j implements InterfaceC34336c0<Cursor> {

        /* renamed from: a */
        public final /* synthetic */ String f20438a;

        public C6596j(final String val$classifyId) {
            this.f20438a = val$classifyId;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Cursor> emitter) throws Exception {
            FragmentActivity activity = NewBookShelfFragment.this.getActivity();
            emitter.onNext(!C26117w.m106867s(this.f20438a) ? activity.getContentResolver().query(C6620j.m24045k(), null, "classify=?", new String[]{this.f20438a}, "t_shelf.orderBy desc,t_shelf.updateTime desc") : activity.getContentResolver().query(C6620j.m24045k(), null, "classify is null", null, "t_shelf.orderBy desc,t_shelf.updateTime desc"));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$k */
    public class ViewOnClickListenerC6597k implements View.OnClickListener {
        public ViewOnClickListenerC6597k() {
        }

        public /* synthetic */ ViewOnClickListenerC6597k(NewBookShelfFragment newBookShelfFragment, C6588b c6588b) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C25727R.id.btnLeft) {
                if (NewBookShelfFragment.this.f20426x) {
                    NewBookShelfFragment.this.getActivity().setResult(-1);
                }
                NewBookShelfFragment.this.getActivity().finish();
            } else if (id2 == C25727R.id.btnRight) {
                NewBookShelfFragment.this.m23995U9();
            } else if (id2 == C25727R.id.btn_delete) {
                NewBookShelfFragment.this.m23967T9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfFragment$l */
    public class HandlerC6598l extends Handler {
        public static final int MESSAGE_REFRESH_PROGRESS = 240;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private HandlerC6598l() {
        }

        public /* synthetic */ HandlerC6598l(NewBookShelfFragment newBookShelfFragment, C6588b c6588b) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 240) {
                NewBookShelfFragment.this.f20413k.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: R9 */
    public final void m23993R9(Book book) {
        for (int i11 = 0; i11 < this.f20412j.size(); i11++) {
            if (C26117w.m106852d(this.f20412j.get(i11).ssid, book.ssid)) {
                this.f20412j.remove(i11);
                return;
            }
        }
    }

    /* renamed from: H9 */
    private void m23960H9(Book book) {
        File file = new File(C6606a.m24016a(getContext()).getDirectory(), String.valueOf(book.ssid));
        File file2 = new File(file, "dl.temp");
        File file3 = new File(file, "dl.index");
        File file4 = new File(C33161u.m134739t(getContext(), book).getAbsolutePath() + ".temp");
        file2.delete();
        file3.delete();
        file4.delete();
    }

    /* renamed from: K9 */
    private void m23961K9() {
        this.f20417o = new SqliteBookDao(getActivity());
        this.f20418p = new SqliteShelfDao(getActivity());
        this.f20425w = new C6616f(requireContext());
        BookDownloadProvider bookDownloadProvider = new BookDownloadProvider();
        this.f20424v = bookDownloadProvider;
        bookDownloadProvider.m25063c(getActivity());
        this.f20420r = new ReadingRecordLoader(getActivity());
        this.f20410h.setLayoutManager(new LinearLayoutManager(getActivity()));
        NewBookShelfAdapter newBookShelfAdapter = new NewBookShelfAdapter(getActivity(), this.f20411i);
        this.f20413k = newBookShelfAdapter;
        this.f20410h.setAdapter(newBookShelfAdapter);
        BookShelfTouchHelpCallback bookShelfTouchHelpCallback = new BookShelfTouchHelpCallback(this.f20428z);
        this.f20414l = bookShelfTouchHelpCallback;
        bookShelfTouchHelpCallback.m23754a(true);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(this.f20414l);
        this.f20415m = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.f20410h);
    }

    /* renamed from: L9 */
    private void m23962L9() {
        C6588b c6588b = null;
        this.f20407e.setOnClickListener(new ViewOnClickListenerC6597k(this, c6588b));
        this.f20409g.setOnClickListener(new ViewOnClickListenerC6597k(this, c6588b));
        this.f20422t.setOnClickListener(new ViewOnClickListenerC6597k(this, c6588b));
        this.f20423u.setOnClickListener(new ViewOnClickListenerC6597k(this, c6588b));
        this.f20413k.m23950r(this.f20427y);
    }

    /* renamed from: N9 */
    private boolean m23964N9() {
        return this.f20412j.size() == this.f20411i.size();
    }

    /* renamed from: P9 */
    public static NewBookShelfFragment m23965P9(Bundle data) {
        NewBookShelfFragment newBookShelfFragment = new NewBookShelfFragment();
        newBookShelfFragment.setArguments(data);
        return newBookShelfFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m23966Q9() {
        if (this.f20412j.isEmpty()) {
            this.f20423u.setTextColor(Color.parseColor("#999999"));
            this.f20423u.setBackgroundColor(0);
        } else {
            this.f20423u.setTextColor(-1);
            this.f20423u.setBackgroundColor(Color.parseColor("#FB362D"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m23967T9() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24883z(C25727R.string.common_delete_message);
        customerDialog.m24867L(C25727R.string.delete, new DialogInterfaceOnClickListenerC6589c());
        customerDialog.m24862G(C25727R.string.cancel, null);
        customerDialog.show();
    }

    private void initView(View rootView) {
        this.f20407e = rootView.findViewById(C25727R.id.btnLeft);
        this.f20408f = (TextView) rootView.findViewById(C25727R.id.tvTitle);
        Button button = (Button) rootView.findViewById(C25727R.id.btnRight);
        this.f20409g = button;
        button.setVisibility(8);
        this.f20409g.setText(C7649b.f24733I);
        this.f20409g.setTextColor(Color.parseColor("#0099ff"));
        this.f20410h = (BookShelfRecyclerView) rootView.findViewById(C25727R.id.rvBookList);
        this.f20408f.setText(this.f20406d);
        this.f20408f.setVisibility(0);
        Button button2 = (Button) rootView.findViewById(C25727R.id.btnLeft2);
        this.f20422t = button2;
        button2.setVisibility(8);
        this.f20423u = (TextView) rootView.findViewById(C25727R.id.btn_delete);
    }

    /* renamed from: D9 */
    public final BookSync m23986D9(Book book) {
        BookSync bookSync = new BookSync();
        bookSync.setUid(C6660m.m24253m().m24277p(getActivity()));
        bookSync.setKey(book.getSsid());
        bookSync.setOperate(0);
        bookSync.setSource(book.getBook_source());
        return bookSync;
    }

    /* renamed from: E9 */
    public final boolean m23987E9(Book book) {
        Iterator<Book> it = this.f20412j.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(it.next().ssid, book.ssid)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: F9 */
    public final void m23988F9() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f20412j);
        C40496a.m164887c().mo31222a(new C6591e(arrayList)).mo31204a(this, new C6590d());
    }

    /* renamed from: I9 */
    public final Book m23990I9(Book book) {
        return this.f20417o.get(book.ssid, SqliteBookDao.BOOK_INFO_MAPPER);
    }

    /* renamed from: O9 */
    public final void m23992O9(String classifyId) {
        AbstractC34882z.create(new C6596j(classifyId)).map(new C6595i()).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new C6594h());
    }

    /* renamed from: S9 */
    public final void m23994S9() {
        this.f20419q.removeMessages(240);
        this.f20419q.sendEmptyMessageDelayed(240, 200L);
    }

    /* renamed from: U9 */
    public final void m23995U9() {
        new Thread(new RunnableC6592f()).start();
    }

    /* renamed from: M9 */
    private void m23963M9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            this.f20406d = getString(C25727R.string.bookshelf_batch_edit);
            return;
        }
        String string = arguments.getString("title");
        if (C26117w.m106867s(string)) {
            this.f20406d = getString(C25727R.string.bookshelf_batch_edit);
        } else {
            this.f20406d = string;
        }
        this.f20421s = arguments.getString("classify");
    }

    /* renamed from: G9 */
    public final void m23989G9(Book book) {
        File fileM134739t = C33161u.m134739t(getContext(), book);
        if (fileM134739t.exists()) {
            File absoluteFile = fileM134739t.getParentFile().getAbsoluteFile();
            File file = new File(fileM134739t.getParentFile().getAbsolutePath() + System.currentTimeMillis());
            absoluteFile.renameTo(file);
            C26119y.m106928j(file.getAbsolutePath());
        }
        m23960H9(book);
    }

    /* renamed from: J9 */
    public final float m23991J9(Book book) {
        CBook cBookM134732m = C33161u.m134732m(getContext(), book);
        if (cBookM134732m != null) {
            if (this.f20416n.containsKey(cBookM134732m.getSsid())) {
                ReadingRecord readingRecord = this.f20416n.get(cBookM134732m.getSsid());
                if (readingRecord != null && readingRecord.getPageCount() > 0) {
                    return (readingRecord.getPageNumber() / readingRecord.getPageCount()) * 100.0f;
                }
                return -1.0f;
            }
            this.f20420r.loadReadingRecord(C6660m.m24253m().m24275n(getActivity()), cBookM134732m, this.f20405A);
            return -1.0f;
        }
        return -1.0f;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.fragment_new_bookshelf, (ViewGroup) null);
        m23963M9();
        initView(viewInflate);
        m23961K9();
        m23962L9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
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
        m23992O9(this.f20421s);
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
}
