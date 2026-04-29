package com.chaoxing.mobile.messagecenter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.weixin.WeiXinLoadingActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.video.player.SsvideoPlayerActivity;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.BookInfo;
import com.fanzhou.bookstore.p292ui.OpdsBookDetailActivity;
import com.fanzhou.scholarship.p293ui.BookDetailActivity;
import com.fanzhou.scholarship.p293ui.JournalDetailActivity;
import com.fanzhou.scholarship.p293ui.NewsPaperWebViewer;
import com.fanzhou.task.C26058b;
import org.json.JSONException;
import org.json.JSONObject;
import p1000uv.C40581i;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.messagecenter.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17167f {

    /* renamed from: a */
    public Context f61370a;

    /* renamed from: b */
    public C17163b f61371b;

    /* renamed from: c */
    public MessageCategory f61372c;

    /* renamed from: d */
    public b f61373d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.f$a */
    public class a extends C26058b {
        public a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null) {
                C6518a.m23606k(C17167f.this.f61370a, "消息内容为空").m23623s();
            } else if (obj instanceof MessageBody) {
                MessageBody messageBody = (MessageBody) obj;
                C17167f.this.m66585j(messageBody);
                C17167f.this.f61371b.m66564l(messageBody);
            } else {
                C6518a.m23606k(C17167f.this.f61370a, (String) obj).m23623s();
            }
            if (C17167f.this.f61373d != null) {
                C17167f.this.f61373d.mo66541a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.f$b */
    public interface b {
        /* renamed from: a */
        void mo66541a();
    }

    /* renamed from: e */
    public b m66580e() {
        return this.f61373d;
    }

    /* renamed from: g */
    public final void m66582g(String json) throws JSONException {
        JSONObject jSONObject = new JSONObject(json);
        String strOptString = jSONObject.optString("d", "");
        String strOptString2 = jSONObject.optString("dxNumber", "");
        String strOptString3 = jSONObject.optString("languageType", "");
        jSONObject.optString("isbn", "");
        jSONObject.optString("publishdate", "");
        jSONObject.optString("title", "");
        Bundle bundle = new Bundle();
        bundle.putCharSequence(BookDetailActivity.f99072o, strOptString);
        bundle.putCharSequence(BookDetailActivity.f99071n, strOptString2);
        bundle.putBoolean(BookDetailActivity.f99073p, strOptString3.equals("0"));
        bundle.putInt(WeiXinLoadingActivity.f86184k, 1);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        intent.setClass(this.f61370a, WeiXinLoadingActivity.class);
        if (!Activity.class.isInstance(this.f61370a)) {
            intent.addFlags(268435456);
        }
        this.f61370a.startActivity(intent);
    }

    /* renamed from: h */
    public final void m66583h(String json) throws JSONException {
        JSONObject jSONObject = new JSONObject(json);
        String strOptString = jSONObject.optString("d", "");
        String strOptString2 = jSONObject.optString("dxNumber", "");
        String strOptString3 = jSONObject.optString("languageType", "");
        jSONObject.optString("isbn", "");
        jSONObject.optString("publishdate", "");
        jSONObject.optString("title", "");
        Bundle bundle = new Bundle();
        bundle.putCharSequence(JournalDetailActivity.f99335j, strOptString);
        bundle.putCharSequence(JournalDetailActivity.f99334i, strOptString2);
        bundle.putBoolean(JournalDetailActivity.f99328c, strOptString3.equals("0"));
        bundle.putInt(JournalDetailActivity.f99333h, 3);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        intent.setClass(this.f61370a, JournalDetailActivity.class);
        if (!Activity.class.isInstance(this.f61370a)) {
            intent.addFlags(268435456);
        }
        this.f61370a.startActivity(intent);
    }

    /* renamed from: i */
    public void m66584i(MessageProfile messageProfile) throws Throwable {
        MessageBody messageBodyM66560h = this.f61371b.m66560h(messageProfile.getId());
        MessageCategory messageCategoryM66559g = this.f61371b.m66559g(messageProfile.getCataid(), AccountManager.m97946E().m97969F().getFid());
        this.f61372c = messageCategoryM66559g;
        if (messageCategoryM66559g == null) {
            this.f61372c = messageProfile.getCategory();
        }
        if (messageBodyM66560h == null) {
            new C17162a(this.f61370a, messageProfile).m66549f(new a());
            return;
        }
        m66585j(messageBodyM66560h);
        b bVar = this.f61373d;
        if (bVar != null) {
            bVar.mo66541a();
        }
    }

    /* renamed from: k */
    public final void m66586k(String json) throws JSONException {
        JSONObject jSONObject = new JSONObject(json);
        String strOptString = jSONObject.optString("d", "");
        String strOptString2 = jSONObject.optString("dxNumber", "");
        jSONObject.optString("languageType", "");
        String strOptString3 = jSONObject.optString("title", "");
        String str = String.format(C8510b0.f27889P0, strOptString2, strOptString);
        Intent intent = new Intent();
        intent.putExtra("title", strOptString3);
        intent.putExtra("jsonurl", str);
        intent.putExtra(C41948a.c.f152355i, strOptString2);
        intent.setClass(this.f61370a, NewsPaperWebViewer.class);
        if (!Activity.class.isInstance(this.f61370a)) {
            intent.addFlags(268435456);
        }
        this.f61370a.startActivity(intent);
    }

    /* renamed from: l */
    public final void m66587l(String json) throws JSONException {
        JSONObject jSONObject = new JSONObject(json);
        BookInfo bookInfo = new BookInfo();
        bookInfo.setAuthor(jSONObject.optString("author"));
        bookInfo.setBookCover(jSONObject.optString("bookCover"));
        bookInfo.setBookPath(jSONObject.optString("downloadUrl"));
        bookInfo.setCategory(jSONObject.optString("category"));
        bookInfo.setDxid(jSONObject.optString(C41948a.c.f152355i));
        bookInfo.setIssued(jSONObject.optString(C40581i.f148042z));
        bookInfo.setSummary(jSONObject.optString("summary"));
        bookInfo.setTitle(jSONObject.optString("title"));
        bookInfo.setFileType(jSONObject.optString("fileType"));
        Intent intent = new Intent(this.f61370a, (Class<?>) OpdsBookDetailActivity.class);
        intent.putExtra("bookInfo", bookInfo);
        if (!Activity.class.isInstance(this.f61370a)) {
            intent.addFlags(268435456);
        }
        this.f61370a.startActivity(intent);
    }

    /* renamed from: m */
    public final void m66588m(String json) throws JSONException {
        WebViewerParams webViewerParams = new WebViewerParams();
        MessageCategory messageCategory = this.f61372c;
        if (messageCategory != null) {
            webViewerParams.setTitle(messageCategory.getName());
        }
        webViewerParams.setUseClientTool(1);
        JSONObject jSONObject = new JSONObject(json);
        webViewerParams.setUrl(jSONObject.has("content") ? jSONObject.getString("content") : "");
        Intent intent = new Intent(this.f61370a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f61370a.startActivity(intent);
    }

    /* renamed from: n */
    public final void m66589n(String json) throws JSONException {
        JSONObject jSONObject = new JSONObject(json);
        String strOptString = jSONObject.optString("id");
        jSONObject.optString("pubDate");
        String strOptString2 = jSONObject.optString("siteID");
        String strOptString3 = jSONObject.optString("title");
        new Intent();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(strOptString3);
        webViewerParams.setUrl(String.format("https://learn.chaoxing.com/webapp/scribe/detail?skey=%s&id=%s&stype=rss", strOptString2, strOptString));
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this.f61370a, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(this.f61370a)) {
            intent.addFlags(268435456);
        }
        this.f61370a.startActivity(intent);
    }

    /* renamed from: o */
    public final void m66590o(String json) throws JSONException {
        JSONObject jSONObject = new JSONObject(json);
        String strOptString = jSONObject.optString(C41948a.c.f152355i);
        String strOptString2 = jSONObject.optString("id");
        jSONObject.optString("pubDate");
        String strOptString3 = jSONObject.optString("title");
        new Intent();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(strOptString3);
        webViewerParams.setUrl(String.format("https://learn.chaoxing.com/webapp/scribe/detail?skey=%s&id=%s&stype=np", strOptString, strOptString2));
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this.f61370a, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(this.f61370a)) {
            intent.addFlags(268435456);
        }
        this.f61370a.startActivity(intent);
    }

    /* renamed from: p */
    public final void m66591p(String json) throws JSONException {
        WebViewerParams webViewerParams = new WebViewerParams();
        MessageCategory messageCategory = this.f61372c;
        if (messageCategory != null) {
            webViewerParams.setTitle(messageCategory.getName());
        }
        webViewerParams.setUseClientTool(1);
        JSONObject jSONObject = new JSONObject(json);
        webViewerParams.setHtml(jSONObject.has("content") ? jSONObject.getString("content") : "");
        Intent intent = new Intent(this.f61370a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(this.f61370a)) {
            intent.addFlags(268435456);
        }
        this.f61370a.startActivity(intent);
    }

    /* renamed from: q */
    public final void m66592q(String json) {
        Intent intent = new Intent(this.f61370a, (Class<?>) SsvideoPlayerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("videoType", 1);
        bundle.putBoolean("canTraceAfter", true);
        bundle.putInt("moduleId", 6);
        bundle.putString("from", "webapp");
        bundle.putString("videoListString", json);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(this.f61370a)) {
            intent.addFlags(268435456);
        }
        this.f61370a.startActivity(intent);
    }

    /* renamed from: r */
    public void m66593r(b openMessageListener) {
        this.f61373d = openMessageListener;
    }

    public C17167f(Context context) {
        this.f61370a = context;
        this.f61371b = new C17163b(context);
    }

    /* renamed from: j */
    public final void m66585j(MessageBody messageBody) {
        int typeId = messageBody.getTypeId();
        String body = messageBody.getBody();
        if (TextUtils.isEmpty(body)) {
            C6518a.m23605j(this.f61370a, C8207R.string.no_data).m23623s();
        }
        try {
            if (typeId == 1) {
                m66589n(body);
                return;
            }
            if (typeId == 3) {
                m66582g(body);
                return;
            }
            if (typeId == 4) {
                m66583h(body);
                return;
            }
            if (typeId == 5) {
                m66586k(body);
                return;
            }
            if (typeId == 2) {
                m66590o(body);
                return;
            }
            if (typeId == 6) {
                m66587l(body);
                return;
            }
            if (typeId == 8) {
                m66591p(body);
                return;
            }
            if (typeId == 7) {
                m66588m(body);
            } else if (typeId == 9) {
                m66592q(body);
            } else if (typeId == 10) {
                m66581f(body);
            }
        } catch (Exception unused) {
            C6518a.m23605j(this.f61370a, C25727R.string.loading_failed).m23623s();
        }
    }

    /* renamed from: f */
    public final void m66581f(String body) {
    }
}
