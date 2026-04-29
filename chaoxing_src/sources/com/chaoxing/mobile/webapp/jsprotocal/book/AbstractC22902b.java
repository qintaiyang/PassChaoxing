package com.chaoxing.mobile.webapp.jsprotocal.book;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.core.util.C6773b;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.document.Book;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.pathserver.AbstractHandlerC23484a;
import com.chaoxing.pathserver.PathRequestActivity;
import com.chaoxing.pathserver.PathResponse;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import cw.C32307c;
import ie.C33960f;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import mm.C37784b;
import p1100xv.C41488a;
import p584ft.C33162v;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC22902b extends AbstractC22898a {

    /* renamed from: t */
    public static final int f84539t = 7940;

    /* renamed from: u */
    public static final int f84540u = -1;

    /* renamed from: v */
    public static final int f84541v = 1;

    /* renamed from: w */
    public static final int f84542w = 2;

    /* renamed from: k */
    public SharedPreferences f84543k;

    /* renamed from: l */
    public InterfaceC6834g f84544l;

    /* renamed from: m */
    public String f84545m;

    /* renamed from: n */
    public AbstractHandlerC23484a f84546n;

    /* renamed from: o */
    public BookDownloadProvider f84547o;

    /* renamed from: p */
    public long f84548p;

    /* renamed from: q */
    public Handler f84549q;

    /* renamed from: r */
    public String f84550r;

    /* renamed from: s */
    public String f84551s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.b$a */
    public class a extends AbstractHandlerC23484a {
        public a() {
        }

        @Override // com.chaoxing.pathserver.AbstractHandlerC23484a
        public void processPathResponse(String bookProtocol, PathResponse response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.b$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            AbstractC22902b.this.m91928H();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.b$c */
    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            AbstractC22902b.this.m91928H();
        }
    }

    /* renamed from: I */
    public int m91929I(String url, int pageType, int pageNo) throws NumberFormatException {
        try {
            Uri uri = Uri.parse(url);
            String queryParameter = uri.getQueryParameter("ssid");
            int i11 = Integer.parseInt(uri.getQueryParameter("usestyle"));
            if (TextUtils.isEmpty(queryParameter)) {
                return -1;
            }
            if (i11 == 2 && this.f84544l.isExist(queryParameter)) {
                C6773b.m24663b(m91909j(), "这本书已经存在!");
                return -1;
            }
            this.f84550r = queryParameter;
            try {
                C6335d.m22919d().mo22910v("zyl", "--------" + url);
                Intent intent = new Intent();
                intent.setFlags(1073741824);
                intent.setClass(m91909j(), PathRequestActivity.class);
                intent.putExtra("bookProtocal", url);
                String strM131669m = C32307c.m131657h().m131669m();
                intent.putExtra(C41199a.f149530c, strM131669m);
                intent.putExtra("uniqueId", this.f84545m);
                intent.putExtra("page_type", pageType);
                intent.putExtra("page_no", pageNo);
                intent.putExtra("extra_user_name", strM131669m);
                intent.putExtra("extra_cloud_svr", "https://cloud.chaoxing.com/chaoxing_cloud");
                if (C33960f.m137137m(this.f84551s)) {
                    intent.putExtra("statisticExt", this.f84551s);
                }
                m91909j().startActivityForResult(intent, f84539t);
            } catch (ActivityNotFoundException unused) {
            }
            return i11;
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* renamed from: J */
    public int m91930J(String url, int pageType, int pageNo, int startPage, long flippingTime) throws NumberFormatException {
        try {
            Uri uri = Uri.parse(url);
            String queryParameter = uri.getQueryParameter("ssid");
            int i11 = Integer.parseInt(uri.getQueryParameter("usestyle"));
            if (TextUtils.isEmpty(queryParameter)) {
                return -1;
            }
            if (i11 == 2 && this.f84544l.isExist(queryParameter)) {
                C6773b.m24663b(m91909j(), "这本书已经存在!");
                return -1;
            }
            this.f84550r = queryParameter;
            try {
                C6335d.m22919d().mo22910v("zyl", "--------" + url);
                Intent intent = new Intent();
                intent.setFlags(1073741824);
                intent.setClass(m91909j(), PathRequestActivity.class);
                intent.putExtra("bookProtocal", url);
                String strM131669m = C32307c.m131657h().m131669m();
                intent.putExtra(C41199a.f149530c, strM131669m);
                intent.putExtra("uniqueId", this.f84545m);
                intent.putExtra("page_type", pageType);
                intent.putExtra("page_no", pageNo);
                intent.putExtra("courseChapterBook", true);
                intent.putExtra("startPage", startPage);
                intent.putExtra("flippingTime", flippingTime);
                intent.putExtra("extra_user_name", strM131669m);
                intent.putExtra("extra_cloud_svr", "https://cloud.chaoxing.com/chaoxing_cloud");
                if (C33960f.m137137m(this.f84551s)) {
                    intent.putExtra("statisticExt", this.f84551s);
                }
                m91909j().startActivityForResult(intent, f84539t);
            } catch (ActivityNotFoundException unused) {
            }
            return i11;
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* renamed from: G */
    public static String m91927G(String downUrl) throws UnsupportedEncodingException {
        String strEncode;
        int iLastIndexOf = downUrl.lastIndexOf("coverurl=");
        if (iLastIndexOf == -1) {
            return downUrl;
        }
        int length = downUrl.length();
        int i11 = iLastIndexOf + 9;
        String strSubstring = downUrl.substring(0, i11);
        String strSubstring2 = downUrl.substring(i11, length);
        StringBuffer stringBuffer = new StringBuffer(strSubstring);
        try {
            strEncode = URLEncoder.encode(strSubstring2, "gb2312");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            strEncode = null;
        }
        stringBuffer.append(strEncode);
        return stringBuffer.toString();
    }

    /* renamed from: H */
    public void m91928H() {
        Intent intent = new Intent(m91909j(), (Class<?>) BookShelf.class);
        intent.setFlags(67108864);
        m91909j().startActivity(intent);
    }

    /* renamed from: K */
    public boolean m91931K(PathResponse resData, String bookProtocol) {
        Book book = new Book();
        book.title = resData.getBookName();
        book.author = resData.getAuthor();
        book.ssid = resData.getSSId();
        book.publisher = resData.getPublisher();
        book.publishdate = resData.getPublishDate();
        book.pageNum = resData.getPages();
        book.cover = C41488a.m167905e(bookProtocol, "coverurl", "");
        book.bookProtocol = bookProtocol;
        if (resData.getMediaType() == null || !resData.getMediaType().equals("book/epubpdg")) {
            book.bookType = 0;
        } else {
            book.bookType = 5;
        }
        String pdzUrl = resData.getPdzUrl();
        if (pdzUrl != null && !TextUtils.isEmpty(book.ssid)) {
            try {
                int iLastIndexOf = pdzUrl.lastIndexOf(47);
                if (iLastIndexOf > -1) {
                    int i11 = iLastIndexOf + 1;
                    pdzUrl = pdzUrl.substring(0, i11) + URLEncoder.encode(pdzUrl.substring(i11), "utf-8");
                }
                book.pdzUrl = pdzUrl;
                book.classify = this.f84543k.getString("classify", null);
                this.f84547o.m25048m(book, this.f84544l, null);
                this.f84547o.m25056u(m91909j(), String.valueOf(book.ssid), book.cover, C33162v.m134752r(m91909j(), book).getAbsolutePath());
                return true;
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public AbstractC22902b(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84549q = new Handler(Looper.getMainLooper());
        this.f84548p = System.currentTimeMillis();
        this.f84543k = activity.getSharedPreferences("ssreader", 0);
        this.f84544l = new C6619i(m91909j());
        this.f84545m = C37784b.m155439e();
        BookDownloadProvider bookDownloadProvider = new BookDownloadProvider();
        this.f84547o = bookDownloadProvider;
        bookDownloadProvider.m25063c(m91909j());
        this.f84546n = new a().setContext(m91909j());
    }

    /* renamed from: L */
    public void m91932L(int message) {
        CustomerDialog customerDialog = new CustomerDialog(m91909j());
        customerDialog.m24883z(message);
        customerDialog.m24862G(C25727R.string.goto_bookshelf, new b());
        customerDialog.m24867L(C25727R.string.i_know, null);
        customerDialog.show();
        C6778g.m24682d().m24683a(customerDialog);
    }

    /* renamed from: M */
    public void m91933M(String message) {
        CustomerDialog customerDialog = new CustomerDialog(m91909j());
        customerDialog.m24858C(message);
        customerDialog.m24862G(C25727R.string.goto_bookshelf, new c());
        customerDialog.m24867L(C25727R.string.i_know, null);
        customerDialog.show();
        C6778g.m24682d().m24683a(customerDialog);
    }

    /* renamed from: N */
    public void m91934N() {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(m91909j()).setMessage("暂不支持的资源类型!").setPositiveButton(C25727R.string.i_know, (DialogInterface.OnClickListener) null).create();
        alertDialogCreate.show();
        C6778g.m24682d().m24683a(alertDialogCreate);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 7940) {
            if (resultCode != -1) {
                this.f84546n.sendEmptyMessage(resultCode);
                return;
            }
            if (resultCode == -1 && data != null) {
                int intExtra = data.getIntExtra("usestyle", -1);
                PathResponse pathResponse = (PathResponse) data.getSerializableExtra("response");
                String stringExtra = data.getStringExtra("bookProtocal");
                if (intExtra != 1 && intExtra == 2 && m91931K(pathResponse, stringExtra)) {
                    m91932L(C25727R.string.already_add_to_bookshelf);
                }
            }
        }
    }
}
