package com.chaoxing.mobile.webapp.jsprotocal.book;

import android.app.Activity;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.document.Book;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterCardFragment;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.viewmodel.ChapterDetailViewModel;
import com.chaoxing.fanya.aphone.p212ui.webapp.JobInfo;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.webapp.C23367z;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.widget.readerex.JobBookEvent;
import com.chaoxing.widget.readerex.JobBookEvent2;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import de.C32535s;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p584ft.C33161u;
import p684jg.InterfaceC35144c;
import p878q9.C39258a;
import p879qb.C39267b;
import p963tb.C40267b;
import p983ub.C40492a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_READ_BOOK")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22907g extends AbstractC22902b {

    /* renamed from: x */
    public JobInfo f84563x;

    /* renamed from: y */
    public boolean f84564y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.g$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$value;

        public a(final String val$value) {
            this.val$value = val$value;
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchAlgorithmException, NumberFormatException, UnsupportedEncodingException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C22907g.this.execute(this.val$value);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.g$b */
    public class b implements BookDownloadProvider.InterfaceC6846b {

        /* renamed from: a */
        public final /* synthetic */ Book f84565a;

        public b(final Book val$book) {
            this.f84565a = val$book;
        }

        @Override // com.chaoxing.download.book.BookDownloadProvider.InterfaceC6846b
        public void onReady() {
            C22907g.this.f84547o.m25047l(this.f84565a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.g$c */
    public class c implements InterfaceC39534f<String> {
        public c() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g()) {
                try {
                    boolean zOptBoolean = new JSONObject(response.m160413a()).optBoolean("status");
                    if (C22907g.this.m91910k() == null || C22907g.this.m91910k().isAdded()) {
                        if (zOptBoolean) {
                            C22907g.this.f84564y = true;
                            C22907g.this.f84533d.m106554x("CLIENT_REFRESH_EVENT");
                        } else {
                            C22907g.this.f84564y = false;
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* renamed from: Q */
    public final String m91947Q(String jsonString) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(jsonString).optJSONObject(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
            return jSONObjectOptJSONObject == null ? "" : jSONObjectOptJSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: R */
    public final void m91948R(Book book, File file) {
        int i11 = book.bookType;
        if (i11 >= 6 && i11 <= 11) {
            String strM134717F = C33161u.m134717F(i11);
            if (C26117w.m106865q(strM134717F)) {
                return;
            }
            C33161u.m134728Q(this.f84530a, file, strM134717F);
            return;
        }
        CBook cBookM134733n = C33161u.m134733n(m91909j(), book, file);
        if (cBookM134733n != null) {
            CReader.openBook(this.f84530a, cBookM134733n);
            return;
        }
        if (file == null || !file.exists()) {
            file = C33161u.m134740u(C6606a.m24016a(this.f84530a).getDirectory(), book);
        }
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            C10355f0.m39441D0(this.f84530a, absolutePath, absolutePath.substring(absolutePath.lastIndexOf(C3734b.f7400h) + 1));
        }
    }

    /* renamed from: T */
    public final void m91950T(C39267b dataSource) {
        if (this.f84564y) {
            return;
        }
        this.f84564y = true;
        if (TextUtils.isEmpty(this.f84563x.getJobid()) || TextUtils.isEmpty(this.f84563x.getJtoken())) {
            return;
        }
        ((InterfaceC35144c) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139403B(C40492a.m164823q3(this.f84563x.getJobid(), dataSource.m159802u(), dataSource.m159796o(), dataSource.m159792k(), this.f84563x.getJtoken())).mo160392i(new c());
    }

    @Subscribe
    public void onFinishReadBookJob(JobBookEvent event) {
        JobInfo jobInfo;
        int i11;
        Activity activity = this.f84530a;
        if (activity instanceof ChapterDetailActivity) {
            C39267b c39267bM25970G = ((ChapterDetailViewModel) new ViewModelProvider((ChapterDetailActivity) activity).get(ChapterDetailViewModel.class)).m25970G();
            if (!TextUtils.equals(ChapterDetailActivity.f21979P, c39267bM25970G.m159793l()) || (jobInfo = this.f84563x) == null || TextUtils.isEmpty(jobInfo.getJobid()) || this.f84563x.isPass()) {
                return;
            }
            C23512e bookReaderInfo = event.getBookReaderInfo();
            if (TextUtils.isEmpty(this.f84550r)) {
                return;
            }
            if (bookReaderInfo == null || !TextUtils.equals(this.f84550r, bookReaderInfo.f87412j)) {
                i11 = 0;
            } else {
                PageInfo pageInfo = bookReaderInfo.f87428z;
                i = pageInfo != null ? pageInfo.pageNo : 0;
                i11 = bookReaderInfo.f87422t;
            }
            if (i == i11) {
                m91950T(c39267bM25970G);
            }
        }
    }

    @Subscribe
    public void onFinishReadBookJob2(JobBookEvent2 event) {
        JobInfo jobInfo;
        Activity activity = this.f84530a;
        if (activity instanceof ChapterDetailActivity) {
            C39267b c39267bM25970G = ((ChapterDetailViewModel) new ViewModelProvider((ChapterDetailActivity) activity).get(ChapterDetailViewModel.class)).m25970G();
            if (!TextUtils.equals(ChapterDetailActivity.f21979P, c39267bM25970G.m159793l()) || (jobInfo = this.f84563x) == null || TextUtils.isEmpty(jobInfo.getJobid()) || this.f84563x.isPass()) {
                return;
            }
            JobBookEvent2.JobBook jobBook = event.getJobBook();
            if (!TextUtils.isEmpty(this.f84550r) && jobBook != null && TextUtils.equals(this.f84550r, jobBook.getSsid()) && jobBook.getCurPageNo() == jobBook.getPages()) {
                m91950T(c39267bM25970G);
            }
        }
    }

    public C22907g(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84564y = false;
        EventBus.getDefault().register(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f4  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m91949S(String str) throws NoSuchAlgorithmException, NumberFormatException, UnsupportedEncodingException {
        int iOptInt;
        int iOptInt2;
        File file;
        JSONObject jSONObject;
        Book bookM93677h = C23367z.m93677h(str);
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("jobInfor");
            if (jSONObjectOptJSONObject != null) {
                this.f84563x = (JobInfo) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), JobInfo.class);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        this.f84551s = m91947Q(str);
        if (bookM93677h != null && bookM93677h.getBookType() >= 0) {
            long jOptLong = 0;
            try {
                jSONObject = new JSONObject(str);
                iOptInt = jSONObject.optInt("startPage");
                try {
                    iOptInt2 = jSONObject.optInt("lastPage");
                } catch (JSONException e12) {
                    e = e12;
                    iOptInt2 = -1;
                    e.printStackTrace();
                    int i11 = iOptInt;
                    long j11 = jOptLong;
                    int i12 = iOptInt2;
                    if (TextUtils.isEmpty(bookM93677h.bookProtocol)) {
                    }
                    if (!TextUtils.isEmpty(bookM93677h.bookProtocol)) {
                        String strM91927G = AbstractC22902b.m91927G(bookM93677h.bookProtocol);
                        bookM93677h.bookProtocol = strM91927G;
                        bookM93677h.pdzUrl = strM91927G;
                        bookM93677h.statisticFrom = this.f84531b instanceof ChapterCardFragment ? 1 : 0;
                        bookM93677h.statisticExt = this.f84551s;
                        file = new File(C39258a.m159704f(this.f84530a).getDirectory(), bookM93677h.ssid + Book.exts[bookM93677h.bookType]);
                        File fileM134739t = C33161u.m134739t(m91909j(), bookM93677h);
                        if (!file.exists()) {
                        }
                        return true;
                    }
                    return false;
                }
            } catch (JSONException e13) {
                e = e13;
                iOptInt = -1;
            }
            try {
                jOptLong = jSONObject.optLong("flippingTime", 0L) * 1000;
            } catch (JSONException e14) {
                e = e14;
                e.printStackTrace();
                int i112 = iOptInt;
                long j112 = jOptLong;
                int i122 = iOptInt2;
                if (TextUtils.isEmpty(bookM93677h.bookProtocol)) {
                }
                if (!TextUtils.isEmpty(bookM93677h.bookProtocol)) {
                }
                return false;
            }
            int i1122 = iOptInt;
            long j1122 = jOptLong;
            int i1222 = iOptInt2;
            if (TextUtils.isEmpty(bookM93677h.bookProtocol) && bookM93677h.bookProtocol.startsWith("book://")) {
                String strM91927G2 = AbstractC22902b.m91927G(bookM93677h.bookProtocol);
                bookM93677h.bookProtocol = strM91927G2;
                if (i1122 == -1 && i1222 == -1) {
                    m91929I(strM91927G2, 0, 0);
                } else {
                    m91930J(strM91927G2, 0, i1222, i1122, j1122);
                }
                return true;
            }
            if (!TextUtils.isEmpty(bookM93677h.bookProtocol) && C26117w.m106871w(bookM93677h.bookProtocol)) {
                String strM91927G3 = AbstractC22902b.m91927G(bookM93677h.bookProtocol);
                bookM93677h.bookProtocol = strM91927G3;
                bookM93677h.pdzUrl = strM91927G3;
                bookM93677h.statisticFrom = this.f84531b instanceof ChapterCardFragment ? 1 : 0;
                bookM93677h.statisticExt = this.f84551s;
                file = new File(C39258a.m159704f(this.f84530a).getDirectory(), bookM93677h.ssid + Book.exts[bookM93677h.bookType]);
                File fileM134739t2 = C33161u.m134739t(m91909j(), bookM93677h);
                if (!file.exists()) {
                    m91948R(bookM93677h, file);
                } else if (fileM134739t2.exists()) {
                    m91948R(bookM93677h, fileM134739t2);
                } else {
                    if (this.f84547o.m25064f()) {
                        this.f84547o.m25047l(bookM93677h);
                    } else {
                        this.f84547o.m25060y(m91910k().getViewLifecycleOwner(), new b(bookM93677h));
                    }
                    this.f84533d.m106528K();
                    WebAppViewerFragment.f86033e1 = bookM93677h.ssid;
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        EventBus.getDefault().unregister(this);
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) throws NoSuchAlgorithmException, NumberFormatException, UnsupportedEncodingException {
        if (System.currentTimeMillis() - this.f84548p < 100) {
            this.f84549q.postDelayed(new a(value), 100L);
        } else {
            m91949S(value);
        }
    }
}
