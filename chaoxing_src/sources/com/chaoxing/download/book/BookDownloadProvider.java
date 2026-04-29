package com.chaoxing.download.book;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6843b;
import com.chaoxing.download.C6860g;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.download.error.FileAlreadyExistException;
import com.chaoxing.download.service.DownloadService;
import com.fanzhou.util.C26117w;
import java.io.File;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.client.HttpClient;
import p010a9.C0112b;
import p064cb.C3171b;
import p549el.C32828a;
import p584ft.C33161u;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookDownloadProvider extends AbstractServiceConnectionC6847a {

    /* renamed from: g */
    public DownloadService.BinderC6861a f21435g;

    /* renamed from: h */
    public Map<String, C6860g> f21436h = new HashMap();

    /* renamed from: i */
    public InterfaceC6846b f21437i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.download.book.BookDownloadProvider$a */
    public class C6845a extends C6843b {

        /* renamed from: a */
        public final /* synthetic */ String f21439a;

        /* renamed from: b */
        public final /* synthetic */ Context f21440b;

        public C6845a(final String val$taskId, final Context val$context) {
            this.f21439a = val$taskId;
            this.f21440b = val$context;
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: d */
        public void mo23739d(String id2) {
            Intent intent = new Intent(C3171b.f3823b);
            intent.putExtra("id", this.f21439a);
            LocalBroadcastManager.getInstance(this.f21440b).sendBroadcast(intent);
            BookDownloadProvider.this.f21436h.remove(this.f21439a);
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: j */
        public void mo23745j(String id2, Throwable error) {
            if (error instanceof FileAlreadyExistException) {
                mo23739d(id2);
            }
            BookDownloadProvider.this.f21436h.remove(this.f21439a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.download.book.BookDownloadProvider$b */
    public interface InterfaceC6846b {
        void onReady();
    }

    @Override // com.chaoxing.download.book.AbstractServiceConnectionC6847a
    /* renamed from: d */
    public void mo25042d() {
        this.f21437i = null;
        super.mo25042d();
    }

    /* renamed from: m */
    public void m25048m(Book book, InterfaceC6834g shelfDao, InterfaceC6842a listener) {
        m25049n(book, shelfDao, listener, null, null, null);
    }

    @Override // com.chaoxing.download.book.AbstractServiceConnectionC6847a
    /* renamed from: e */
    public String mo25043e() {
        return C0112b.m560a() + ".SsreaderBookDownloadManager";
    }

    /* renamed from: i */
    public void m25044i(Book book, InterfaceC6834g shelfDao) {
        this.f21435g.m25163b(book.ssid, book.bookProtocol, m25057v(this.f21444b, book), C6851e.m25080a(null, null, null), new C6848b(this.f21444b, book, shelfDao), null);
    }

    /* renamed from: j */
    public void m25045j(Book book, InterfaceC6834g shelfDao, InterfaceC6842a downloadListener) {
        if (downloadListener == null) {
            downloadListener = new C6848b(this.f21444b, book, shelfDao);
        }
        this.f21435g.m25163b(book.ssid, book.bookProtocol, m25057v(this.f21444b, book), C6851e.m25080a(null, null, null), downloadListener, null);
    }

    /* renamed from: k */
    public void m25046k(String taskId, InterfaceC6842a listener) {
        this.f21435g.m25162a(taskId, listener);
    }

    /* renamed from: l */
    public void m25047l(Book book) {
        try {
            C6850d c6850d = new C6850d(this.f21444b, book);
            this.f21435g.m25163b(book.ssid, book.pdzUrl, new File(C39258a.m159704f(this.f21444b).getDirectory(), book.ssid + Book.exts[book.bookType]).getAbsolutePath(), C6851e.m25080a(null, null, null), c6850d, null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: n */
    public void m25049n(Book book, InterfaceC6834g shelfDao, InterfaceC6842a listener, String userAgent, String username, String passwd) {
        C6848b c6848b = new C6848b(this.f21444b, book, shelfDao);
        DownloadService.BinderC6861a binderC6861a = this.f21435g;
        String str = book.ssid;
        String str2 = book.pdzUrl;
        String absolutePath = book.bookPath;
        if (absolutePath == null) {
            absolutePath = C33161u.m134739t(this.f21444b, book).getAbsolutePath();
        }
        binderC6861a.m25163b(str, str2, absolutePath, C6851e.m25080a(userAgent, username, passwd), c6848b, listener);
    }

    /* renamed from: o */
    public void m25050o(Book book, InterfaceC6834g shelfDao, HttpClient httpClient, InterfaceC6842a listener) {
        this.f21435g.m25163b(book.ssid, book.pdzUrl, C33161u.m134739t(this.f21444b, book).getAbsolutePath(), httpClient, new C6848b(this.f21444b, book, shelfDao), listener);
    }

    /* renamed from: p */
    public void m25051p(Book book, InterfaceC6834g shelfDao, Header[] header, InterfaceC6842a listener) {
        this.f21435g.m25165d(book.ssid, book.pdzUrl, C33161u.m134739t(this.f21444b, book).getAbsolutePath(), header, new C6848b(this.f21444b, book, shelfDao), listener);
    }

    /* renamed from: q */
    public void m25052q(Book book, InterfaceC6842a downloadListener) {
        this.f21435g.m25163b(book.ssid, book.pdzUrl, new File(C39258a.m159704f(this.f21444b).getDirectory(), book.ssid + Book.exts[book.bookType]).getAbsolutePath(), C6851e.m25080a(null, null, null), downloadListener, null);
    }

    /* renamed from: r */
    public void m25053r(Book book, ArrayList<String> mIds) {
        C32828a c32828a = new C32828a(this.f21444b, book, mIds);
        this.f21435g.m25163b(book.ssid, book.pdzUrl, new File(C39258a.m159704f(this.f21444b).getDirectory(), book.ssid + Book.exts[book.bookType]).getAbsolutePath(), C6851e.m25080a(null, null, null), c32828a, null);
    }

    /* renamed from: t */
    public void m25055t(String taskId) {
        this.f21435g.m25167f(taskId);
    }

    /* renamed from: u */
    public void m25056u(final Context context, final String taskId, String coverUrl, String coverPath) {
        try {
            if (this.f21436h.containsKey(taskId)) {
                return;
            }
            C6860g c6860g = new C6860g(context, coverUrl, coverPath);
            c6860g.m25155s(new C6845a(taskId, context));
            this.f21436h.put(taskId, c6860g);
            c6860g.m25027f(new Void[0]);
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: v */
    public final String m25057v(Context context, Book book) {
        return new File(C39258a.m159705g(context, C39258a.f142641e, new String[0]).createDirectory("subscript").getDirectory(), book.ssid + ".zip").getAbsolutePath();
    }

    /* renamed from: w */
    public boolean m25058w(String taskId) {
        return this.f21435g.m25168g(taskId);
    }

    /* renamed from: x */
    public void m25059x(String taskId, InterfaceC6842a listener) {
        this.f21435g.m25169h(taskId, listener);
    }

    /* renamed from: y */
    public void m25060y(LifecycleOwner owner, InterfaceC6846b serviceCallback) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.download.book.BookDownloadProvider.2
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    BookDownloadProvider.this.f21437i = null;
                    source.getLifecycle().removeObserver(this);
                }
            }
        });
        this.f21437i = serviceCallback;
    }

    @Override // com.chaoxing.download.book.AbstractServiceConnectionC6847a, android.content.ServiceConnection
    public void onServiceConnected(ComponentName className, IBinder service) {
        super.onServiceConnected(className, service);
        this.f21435g = (DownloadService.BinderC6861a) service;
        InterfaceC6846b interfaceC6846b = this.f21437i;
        if (interfaceC6846b != null) {
            interfaceC6846b.onReady();
        }
    }

    /* renamed from: s */
    public void m25054s(String taskId) {
        if (C26117w.m106867s(taskId)) {
            return;
        }
        this.f21435g.m25166e(taskId);
    }
}
