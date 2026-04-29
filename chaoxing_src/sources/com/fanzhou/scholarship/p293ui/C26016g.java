package com.fanzhou.scholarship.p293ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.document.BookDetailUrlInfo;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30836f;
import cw.C32308d;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.httpclient.cookie.Cookie2;
import org.json.JSONArray;
import org.json.JSONObject;
import p1100xv.C41488a;
import p1161zl.C41948a;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26016g {

    /* renamed from: a */
    public Context f99777a;

    /* renamed from: b */
    public boolean f99778b;

    /* renamed from: c */
    public String f99779c;

    /* renamed from: d */
    public Handler f99780d = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.g$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$gcUrl;

        public a(final String val$gcUrl) {
            this.val$gcUrl = val$gcUrl;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26016g.this.f99777a != null && Activity.class.isInstance(C26016g.this.f99777a)) {
                Activity activity = (Activity) C26016g.this.f99777a;
                if (!activity.isFinishing()) {
                    C6660m.m24253m().m24259F(activity, null, this.val$gcUrl);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.g$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Intent val$intent;

        public b(final Intent val$intent) {
            this.val$intent = val$intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26016g.this.f99777a != null) {
                if (Activity.class.isInstance(C26016g.this.f99777a)) {
                    if (((Activity) C26016g.this.f99777a).isFinishing()) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } else {
                    this.val$intent.addFlags(268435456);
                }
                C26016g.this.f99777a.startActivity(this.val$intent);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: i */
    public void m106236i() {
        this.f99778b = true;
    }

    /* renamed from: b */
    public final void m106229b(List<SearchResultInfo> searchResults, JSONObject jsonResult) {
        m106233f(searchResults, jsonResult.optJSONArray("bookinfo"));
        m106233f(searchResults, jsonResult.optJSONArray("others"));
    }

    /* renamed from: c */
    public final void m106230c(ArrayList<SearchResultInfo> searchResults, BookDetailUrlInfo bookDetailUrlInfo, String isbn) {
        Intent intent = new Intent(this.f99777a, (Class<?>) ISBNSearchBookListActivity.class);
        intent.putParcelableArrayListExtra("searchResults", searchResults);
        intent.putExtra("bookDetailUrlInfo", bookDetailUrlInfo);
        intent.putExtra("type", 1);
        intent.putExtra("ISBN", isbn);
        m106238k(intent);
    }

    /* renamed from: d */
    public final BookDetailUrlInfo m106231d(JSONObject jsonDetailUrlInfo) {
        BookDetailUrlInfo bookDetailUrlInfo = new BookDetailUrlInfo();
        bookDetailUrlInfo.setGcurl(jsonDetailUrlInfo.optString("gcurl"));
        bookDetailUrlInfo.setReadurl(jsonDetailUrlInfo.optString("readurl"));
        bookDetailUrlInfo.setDownurl(jsonDetailUrlInfo.optString("downurl"));
        bookDetailUrlInfo.setEpuburl(jsonDetailUrlInfo.optString("epuburl"));
        bookDetailUrlInfo.setFirsturl(jsonDetailUrlInfo.optString("firsturl"));
        bookDetailUrlInfo.setOthergcurl(jsonDetailUrlInfo.optString("othergcurl"));
        bookDetailUrlInfo.setWenzhaiurl(jsonDetailUrlInfo.optString("wenzhaiurl"));
        bookDetailUrlInfo.setCommenturl(jsonDetailUrlInfo.optString(Cookie2.COMMENTURL));
        bookDetailUrlInfo.setRecommendBuyUrl(jsonDetailUrlInfo.optString("recommendbuy"));
        bookDetailUrlInfo.setErrorurl(jsonDetailUrlInfo.optString("errorurl"));
        return bookDetailUrlInfo;
    }

    /* renamed from: e */
    public final SearchResultInfo m106232e(JSONObject jsonResultInfo) {
        SearchResultInfo searchResultInfo = new SearchResultInfo();
        searchResultInfo.setAuthor(jsonResultInfo.optString("author"));
        searchResultInfo.setCoverUrl(jsonResultInfo.optString("coverurl"));
        searchResultInfo.setIntroduce(jsonResultInfo.optString("introduce"));
        searchResultInfo.setPdfUrl(jsonResultInfo.optString("pdfurl"));
        searchResultInfo.setReadUrl(jsonResultInfo.optString("readurl"));
        searchResultInfo.setTitle(jsonResultInfo.optString("title"));
        searchResultInfo.setUrl(jsonResultInfo.optString("url"));
        searchResultInfo.setYear(jsonResultInfo.optString("year"));
        searchResultInfo.setPublisher(jsonResultInfo.optString("publisher"));
        searchResultInfo.setIsbn(jsonResultInfo.optString("isbn"));
        searchResultInfo.setSsnum(jsonResultInfo.optString(C41948a.c.f152351e));
        searchResultInfo.setDxid(jsonResultInfo.optString(C41948a.c.f152355i));
        searchResultInfo.setPages(jsonResultInfo.optString(C30836f.f118393t));
        searchResultInfo.setHasFirst(jsonResultInfo.optBoolean("hasfirst"));
        if (C6782k.m24737l(searchResultInfo.getYear())) {
            searchResultInfo.setYear(jsonResultInfo.optString("publishdate"));
        }
        searchResultInfo.setDetailUrl(jsonResultInfo.optString("interfdetailurl"));
        return searchResultInfo;
    }

    /* renamed from: f */
    public final void m106233f(List<SearchResultInfo> searchResults, JSONArray jsonResults) {
        if (jsonResults != null) {
            for (int i11 = 0; i11 < jsonResults.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jsonResults.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null) {
                    searchResults.add(m106232e(jSONObjectOptJSONObject));
                }
            }
        }
    }

    /* renamed from: g */
    public List<SearchResultInfo> m106234g(String isbn, String domain) throws Exception {
        String str = String.format(C32308d.f124836u0, isbn, domain);
        this.f99779c = str;
        String strM106675h = C26107m.m106675h(str);
        if (TextUtils.isEmpty(strM106675h)) {
            return null;
        }
        String strReplace = strM106675h.replace("<!-- 为IPhone提供的辨别图书详细信息页的一些功能，存在则显示相应的链接 -->", "");
        JSONObject jSONObject = new JSONObject(strReplace);
        ArrayList<SearchResultInfo> arrayList = new ArrayList<>();
        m106229b(arrayList, jSONObject);
        BookDetailUrlInfo bookDetailUrlInfoM106231d = m106231d(jSONObject);
        if (this.f99778b) {
            return null;
        }
        if (arrayList.size() > 1) {
            m106230c(arrayList, bookDetailUrlInfoM106231d, isbn);
            return arrayList;
        }
        if (arrayList.size() > 0) {
            SearchResultInfo searchResultInfo = arrayList.get(0);
            if (bookDetailUrlInfoM106231d == null) {
                throw new Exception("no result exception");
            }
            m106235h(searchResultInfo, bookDetailUrlInfoM106231d, strReplace);
            return arrayList;
        }
        if (bookDetailUrlInfoM106231d == null) {
            throw new Exception("no result exception");
        }
        String gcurl = bookDetailUrlInfoM106231d.getGcurl();
        if (!C6782k.m24737l(gcurl)) {
            m106237j(gcurl);
            return arrayList;
        }
        if (C6782k.m24737l(bookDetailUrlInfoM106231d.getErrorurl())) {
            throw new Exception("no result exception");
        }
        m106237j(bookDetailUrlInfoM106231d.getErrorurl());
        return arrayList;
    }

    /* renamed from: h */
    public final void m106235h(SearchResultInfo searchResultInfo, BookDetailUrlInfo bookDetailUrlInfo, String jsonString) {
        Intent intent = new Intent(this.f99777a, (Class<?>) BookDetailActivity.class);
        intent.putExtra("type", 1);
        intent.putExtra("bookDetailUrlInfo", bookDetailUrlInfo);
        intent.putExtra("searchResultInfo", searchResultInfo);
        intent.putExtra(C41948a.a.f152335q, this.f99779c);
        intent.putExtra(C40304w.f146842v, jsonString);
        intent.putExtra(BookDetailActivity.f99071n, searchResultInfo.getDxid());
        intent.putExtra("d", C6782k.m24737l(searchResultInfo.getDetailUrl()) ? "" : C41488a.m167905e(searchResultInfo.getDetailUrl(), "d", ""));
        m106238k(intent);
    }

    /* renamed from: j */
    public final void m106237j(String gcUrl) {
        this.f99780d.post(new a(gcUrl));
    }

    /* renamed from: k */
    public final void m106238k(Intent intent) {
        this.f99780d.post(new b(intent));
    }

    public C26016g(Context context) {
        this.f99777a = context;
    }
}
