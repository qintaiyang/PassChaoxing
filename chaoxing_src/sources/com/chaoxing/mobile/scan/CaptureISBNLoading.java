package com.chaoxing.mobile.scan;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelfFragment;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6843b;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.pathserver.LoadingActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.util.Security;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.OpdsLoginInfo;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.scholarship.p293ui.C26016g;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26111q;
import com.fanzhou.util.C26112r;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Date;
import java.util.List;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;
import p1100xv.C41488a;
import p584ft.AbstractC33148h;
import p584ft.C33162v;
import p678j9.C35095f;
import sv.C40100d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CaptureISBNLoading extends LoadingActivity {

    /* renamed from: l */
    public static final int f80789l = 0;

    /* renamed from: m */
    public static final int f80790m = 1;

    /* renamed from: n */
    public static final int f80791n = 2;

    /* renamed from: o */
    public static final int f80792o = 3;

    /* renamed from: p */
    public static final int f80793p = 4;

    /* renamed from: q */
    public static final int f80794q = 5;

    /* renamed from: c */
    public String f80795c;

    /* renamed from: d */
    public SearchResultInfo f80796d;

    /* renamed from: f */
    public C40100d f80798f;

    /* renamed from: g */
    public InterfaceC6834g f80799g;

    /* renamed from: h */
    public BookDownloadProvider f80800h;

    /* renamed from: i */
    public C21887d f80801i;

    /* renamed from: j */
    public C26016g f80802j;

    /* renamed from: e */
    public boolean f80797e = false;

    /* renamed from: k */
    public Handler f80803k = new HandlerC21884a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.scan.CaptureISBNLoading$a */
    public class HandlerC21884a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC21884a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                if (i11 == 5) {
                                    C6518a.m23606k(CaptureISBNLoading.this, msg.obj.toString()).m23623s();
                                }
                            } else {
                                CaptureISBNLoading.this.m87362X4((Book) msg.obj);
                            }
                        } else {
                            C6518a.m23606k(CaptureISBNLoading.this, msg.obj.toString()).m23623s();
                        }
                    } else {
                        C6518a.m23605j(CaptureISBNLoading.this, C25727R.string.no_network).m23623s();
                        CaptureISBNLoading.this.finish();
                    }
                } else {
                    C6518a.m23605j(CaptureISBNLoading.this, C25727R.string.message_no_network).m23623s();
                    CaptureISBNLoading.this.finish();
                }
            } else {
                C6518a.m23606k(CaptureISBNLoading.this, "抱歉，没有查到此书！").m23623s();
                CaptureISBNLoading.this.finish();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.scan.CaptureISBNLoading$b */
    public class C21885b extends Thread {
        final /* synthetic */ String val$bookName;

        public C21885b(final String val$bookName) {
            this.val$bookName = val$bookName;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                String fid = AccountManager.m97946E().m97969F().getFid();
                String puid = AccountManager.m97946E().m97969F().getPuid();
                String str = this.val$bookName;
                long time = new Date().getTime();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("1");
                sb2.append(C33960f.m137137m(str) ? str : "");
                sb2.append(fid);
                sb2.append("943");
                sb2.append("1");
                sb2.append(puid);
                sb2.append(time);
                sb2.append("jUsn&(6$sdJsh%hn671@sd");
                C26107m.m106675h(String.format("https://tvu.chaoxing.com/api/score/server/common/pushScore?fid=%s&uid=%s&score=%s&itemId=%s&dataType=%s&ext=%s&time=%s&enc=%s", fid, puid, "1", "943", "1", str, Long.valueOf(time), C26104j.m106656b(sb2.toString())));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.scan.CaptureISBNLoading$c */
    public class C21886c extends Thread {
        public C21886c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.scan.CaptureISBNLoading$d */
    public class C21887d extends C6843b {

        /* renamed from: a */
        public Book f80804a;

        public C21887d(Book book) {
            this.f80804a = book;
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: b */
        public void mo23738b(String id2) {
            Intent intent = new Intent();
            intent.setAction("com.superlib.opds.downloaded");
            LocalBroadcastManager.getInstance(CaptureISBNLoading.this).sendBroadcast(intent);
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: e */
        public void mo23740e(String id2) {
            C6335d.m22919d().mo22905d("wsg", "onStart()");
        }
    }

    @Override // com.chaoxing.pathserver.LoadingActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f80797e = true;
        C26016g c26016g = this.f80802j;
        if (c26016g != null) {
            c26016g.m106236i();
        }
        finish();
    }

    @Override // com.chaoxing.pathserver.LoadingActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(CaptureISBNLoading.class, this, savedInstanceState, 101);
    }

    @Override // com.chaoxing.pathserver.LoadingActivity
    /* renamed from: U4 */
    public int mo65939U4(Intent response) throws UnsupportedEncodingException {
        int iIndexOf;
        List<SearchResultInfo> listM106234g;
        if (this.f80795c.contains(BookShelfFragment.f20178p)) {
            int iIndexOf2 = this.f80795c.indexOf(BookShelfFragment.f20178p);
            if (iIndexOf2 > -1) {
                String strSubstring = this.f80795c.substring(iIndexOf2 + 5);
                this.f80795c = strSubstring;
                String strM87365c5 = m87365c5(strSubstring);
                if (C6782k.m24737l(strM87365c5)) {
                    return 0;
                }
                return m87369i5(strM87365c5);
            }
        } else if (this.f80795c.contains(BookShelfFragment.f20177o) && (iIndexOf = this.f80795c.indexOf(BookShelfFragment.f20177o)) > -1) {
            this.f80795c = this.f80795c.substring(iIndexOf);
            return m87369i5(new Security().Decode(this.f80795c.replace(BookShelfFragment.f20177o, ""), "m83yEnt^24(", 0));
        }
        if (TextUtils.isEmpty(AccountManager.m97946E().m97969F().getFid())) {
            return 0;
        }
        if (!C26109o.m106682b(this.f80795c)) {
            this.f80803k.obtainMessage(5, "ISBN不合法").sendToTarget();
            return 0;
        }
        C26016g c26016g = new C26016g(this);
        this.f80802j = c26016g;
        try {
            listM106234g = c26016g.m106234g(this.f80795c, "");
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f80803k.obtainMessage(0).sendToTarget();
            listM106234g = null;
        }
        if (listM106234g != null && listM106234g.size() > 0) {
            m87366e5(listM106234g.get(0));
        }
        return 0;
    }

    /* renamed from: X4 */
    public final void m87362X4(Book book) {
        if (!this.f80800h.m25064f()) {
            this.f80800h.m25063c(this);
            this.f80800h.m25061a();
        }
        if (this.f80801i == null) {
            this.f80801i = new C21887d(book);
        }
        this.f80800h.m25048m(book, this.f80799g, this.f80801i);
        if (!TextUtils.isEmpty(this.f80796d.getCoverUrl())) {
            C6335d.m22919d().mo22935D(this.f80796d.getCoverUrl());
            this.f80800h.m25056u(this, String.valueOf(book.ssid), this.f80796d.getCoverUrl(), C33162v.m134752r(this, book).getAbsolutePath());
        }
        C26112r.m106717G(this, C41488a.m167902b(book.toNameValuePairs()));
    }

    /* renamed from: c5 */
    public final String m87365c5(String isbn2) throws UnsupportedEncodingException {
        try {
            isbn2 = URLDecoder.decode(isbn2, "utf-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        int iLastIndexOf = isbn2.lastIndexOf("/") + 1;
        int iIndexOf = isbn2.indexOf(".h");
        String strSubstring = (iLastIndexOf <= -1 || iIndexOf <= iLastIndexOf) ? "" : isbn2.substring(iLastIndexOf, iIndexOf);
        if (C6782k.m24737l(strSubstring)) {
            return "";
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        if (C6782k.m24737l(strValueOf)) {
            return "";
        }
        try {
            String strM106699f = C26111q.m106699f(strSubstring + "&" + strValueOf, "u^xwdx(}");
            if (C6782k.m24737l(strM106699f)) {
                return "";
            }
            String strEncode = URLEncoder.encode(strM106699f, "utf-8");
            return "http://" + isbn2 + ((isbn2.contains("m=") || isbn2.contains("c=") || isbn2.contains("?")) ? "&key=" : "?key=") + strEncode;
        } catch (Exception e12) {
            e12.printStackTrace();
            return "";
        }
    }

    /* renamed from: e5 */
    public final void m87366e5(final SearchResultInfo searchResultInfo) {
        new C21886c().start();
    }

    /* renamed from: g5 */
    public final void m87367g5(String bookName) {
        new C21885b(bookName).start();
    }

    /* renamed from: i5 */
    public final int m87369i5(String url) {
        if (!this.f80797e && !C6782k.m24737l(url)) {
            if (!C33960f.m137136l(getApplicationContext())) {
                this.f80803k.obtainMessage(1).sendToTarget();
                return 0;
            }
            int iM87361f5 = m87361f5(url, this.f80796d);
            m87367g5(this.f80796d.getTitle());
            if (iM87361f5 == 0) {
                if (C6782k.m24737l(this.f80796d.getQiHao())) {
                    this.f80803k.obtainMessage(0).sendToTarget();
                } else {
                    this.f80803k.obtainMessage(3, this.f80796d.getQiHao()).sendToTarget();
                }
                return 0;
            }
            SearchResultInfo searchResultInfo = this.f80796d;
            searchResultInfo.setPdfUrl(m87368h5(searchResultInfo.getPdfUrl()));
            if (this.f80799g.isExist(C26104j.m106655a(this.f80796d.getCoverUrl(), this.f80796d.getPdfUrl()))) {
                return 1;
            }
            String ssnum = !C6782k.m24737l(this.f80796d.getSsnum()) ? this.f80796d.getSsnum() : C26104j.m106658d(this.f80796d.getPdfUrl());
            if (this.f80799g.isExist(ssnum)) {
                return 1;
            }
            Book book = new Book();
            book.book_source = 3;
            book.setSsid(ssnum);
            book.title = this.f80796d.getTitle();
            book.bookProtocol = this.f80796d.getPdfUrl();
            book.bookType = m87364b5(this.f80796d.getPdfUrl());
            book.cover = this.f80796d.getCoverUrl();
            book.pageUrl = this.f80796d.getReferenceUrl();
            if (m87363a5(book, this.f80796d.getPdfUrl())) {
                return 1;
            }
            this.f80803k.obtainMessage(3, "下载失败").sendToTarget();
        }
        return 0;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C40100d c40100d = this.f80798f;
        if (c40100d != null) {
            c40100d.m163024a();
        }
        C21887d c21887d = this.f80801i;
        if (c21887d != null) {
            this.f80800h.m25059x(String.valueOf(c21887d.f80804a.ssid), this.f80801i);
        }
        this.f80800h.mo25042d();
        super.onDestroy();
    }

    /* renamed from: f5 */
    public static int m87361f5(String url, SearchResultInfo searchResultInfo) {
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            int iOptInt = jSONObject.optInt("result", 0);
            if (iOptInt == 1) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("msg");
                searchResultInfo.setSsnum(jSONObject2.optString("bookNum"));
                searchResultInfo.setAuthor(jSONObject2.optString("author"));
                searchResultInfo.setTitle(jSONObject2.optString("title"));
                searchResultInfo.setCoverUrl(jSONObject2.optString("cover"));
                searchResultInfo.setPdfUrl(jSONObject2.optString("path"));
                searchResultInfo.setReferenceUrl(jSONObject2.optString("referenceUrl"));
                return iOptInt;
            }
            searchResultInfo.setQiHao(jSONObject.optString("errorMsg"));
            return iOptInt;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a5 */
    public final boolean m87363a5(final Book book, String bookUrl) {
        C26112r.m106742X(getApplicationContext());
        if (!TextUtils.isEmpty(book.ssid)) {
            if (this.f80798f == null) {
                this.f80798f = new C40100d(getApplicationContext());
            }
            for (OpdsLoginInfo opdsLoginInfo : this.f80798f.m163029f()) {
                if (book.bookProtocol.contains(opdsLoginInfo.getMainUrl().substring(opdsLoginInfo.getMainUrl().indexOf(C3734b.f7400h)))) {
                    AbstractC33148h.f127440k = opdsLoginInfo.getUsername();
                    AbstractC33148h.f127441l = opdsLoginInfo.getPassword();
                }
            }
            book.pdzUrl = bookUrl;
            while (!this.f80800h.m25064f()) {
                this.f80800h.m25063c(this);
                this.f80800h.m25061a();
            }
            this.f80803k.obtainMessage(4, book).sendToTarget();
            return true;
        }
        return false;
    }

    /* renamed from: b5 */
    public final int m87364b5(String pdfUrl) {
        String strSubstring;
        int bookType;
        int iLastIndexOf;
        if (!C6782k.m24737l(pdfUrl) && (iLastIndexOf = pdfUrl.lastIndexOf(C3734b.f7400h)) > -1) {
            strSubstring = pdfUrl.substring(iLastIndexOf);
        } else {
            strSubstring = null;
        }
        if (strSubstring != null) {
            bookType = Book.getBookType(strSubstring);
        } else {
            bookType = -1;
        }
        if (bookType == -1) {
            return 2;
        }
        return bookType;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final String m87368h5(String pdzUrl) {
        String strHeader;
        try {
            Response responseExecute = C35095f.m139230l(pdzUrl).m139278o().m139204q(false).m139209v().execute();
            try {
                if (responseExecute.code() == 302 && (strHeader = responseExecute.header("Location")) != null) {
                    m87368h5(strHeader);
                }
                responseExecute.close();
                return pdzUrl;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return pdzUrl;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        this.f80797e = true;
        C26016g c26016g = this.f80802j;
        if (c26016g != null) {
            c26016g.m106236i();
        }
        super.onStop();
    }
}
