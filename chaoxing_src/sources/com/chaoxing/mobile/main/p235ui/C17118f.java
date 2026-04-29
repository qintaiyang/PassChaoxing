package com.chaoxing.mobile.main.p235ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.main.C16887a;
import com.chaoxing.mobile.rss.p248ui.ShareCallBackRssActivity;
import com.chaoxing.mobile.weixin.WeiXinLoadingActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.bookstore.document.BookInfo;
import com.fanzhou.bookstore.p292ui.OpdsBookDetailActivity;
import com.fanzhou.scholarship.p293ui.BookDetailActivity;
import com.fanzhou.scholarship.p293ui.JournalDetailActivity;
import com.fanzhou.scholarship.p293ui.NewsPaperWebViewer;
import io.noties.markwon.image.C34306j;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import me.C37736a;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.ui.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17118f {

    /* renamed from: d */
    public static final int f61092d = 993;

    /* renamed from: e */
    public static final int f61093e = 992;

    /* renamed from: f */
    public static final int f61094f = 996;

    /* renamed from: g */
    public static final int f61095g = 500;

    /* renamed from: h */
    public static final int f61096h = 995;

    /* renamed from: i */
    public static final int f61097i = 1001;

    /* renamed from: j */
    public static final int f61098j = 889;

    /* renamed from: k */
    public static final int f61099k = 887;

    /* renamed from: l */
    public static final int f61100l = 886;

    /* renamed from: m */
    public static final int f61101m = 885;

    /* renamed from: n */
    public static final int f61102n = 884;

    /* renamed from: o */
    public static final int f61103o = 883;

    /* renamed from: a */
    public Activity f61104a;

    /* renamed from: b */
    public Bundle f61105b = null;

    /* renamed from: c */
    public C17113a f61106c = null;

    /* renamed from: c */
    public final boolean m66348c(int type) {
        AppInfo appInfoM155216k;
        if ((type != 0 && type != 2 && type != 6 && type != 4) || ((type == 4 && (appInfoM155216k = C37736a.m155211o(this.f61104a.getApplicationContext(), "0").m155216k(this.f61104a.getString(C8207R.string.site_id_my_newspaper))) != null && appInfoM155216k.getNeedLogin() != 1) || AccountManager.m97946E().m98014e0(1))) {
            return false;
        }
        if (AccountManager.m97946E().m98013d0()) {
            AccountManager.m97946E().m98036t0(1);
        } else {
            AccountManager.m97946E().m97988O0();
        }
        return true;
    }

    /* renamed from: a */
    public void m66346a() {
        String action = this.f61104a.getIntent().getAction();
        if (C6782k.m24737l(action) || !action.equals("android.intent.action.VIEW")) {
            return;
        }
        m66347b();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x018f A[Catch: Exception -> 0x006b, TryCatch #0 {Exception -> 0x006b, blocks: (B:3:0x0009, B:5:0x000d, B:8:0x0019, B:11:0x0040, B:47:0x018f, B:49:0x0197, B:50:0x01a6, B:17:0x0075, B:21:0x00a3, B:24:0x00e5, B:28:0x0122, B:29:0x012d, B:31:0x0136, B:39:0x0144, B:41:0x014a, B:37:0x013f, B:44:0x0164), top: B:54:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @SuppressLint({"NewApi"})
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m66347b() throws NumberFormatException, UnsupportedEncodingException {
        String strDecode;
        Intent intent;
        try {
            Activity activity = this.f61104a;
            if (activity != null && activity.getIntent().getData() != null) {
                Uri data = this.f61104a.getIntent().getData();
                String queryParameter = data.getQueryParameter(C16887a.a.f60064j);
                String queryParameter2 = data.getQueryParameter("source");
                int i11 = Integer.parseInt(queryParameter);
                if (i11 == 1) {
                    String queryParameter3 = data.getQueryParameter("id");
                    intent = new Intent();
                    intent.putExtra("id", queryParameter3);
                    intent.putExtra("type", 5);
                    intent.putExtra("chnlUuid", data.getQueryParameter("siteID"));
                    intent.putExtra("cataId", data.getQueryParameter("cataId"));
                    intent.putExtra("source", queryParameter2);
                    intent.setClass(this.f61104a, ShareCallBackRssActivity.class);
                } else if (i11 == 4) {
                    String queryParameter4 = data.getQueryParameter("id");
                    intent = new Intent();
                    intent.putExtra("id", queryParameter4);
                    intent.putExtra("type", 2);
                    intent.putExtra("chnlUuid", data.getQueryParameter(C41948a.c.f152355i));
                    intent.putExtra("source", queryParameter2);
                    intent.setClass(this.f61104a, ShareCallBackRssActivity.class);
                } else if (i11 == 0) {
                    String queryParameter5 = data.getQueryParameter("d");
                    String queryParameter6 = data.getQueryParameter("dxNumber");
                    String queryParameter7 = data.getQueryParameter("languageType");
                    Bundle bundle = new Bundle();
                    bundle.putCharSequence(BookDetailActivity.f99072o, queryParameter5);
                    bundle.putCharSequence(BookDetailActivity.f99071n, queryParameter6);
                    bundle.putBoolean(BookDetailActivity.f99073p, queryParameter7.equals("0"));
                    bundle.putInt(WeiXinLoadingActivity.f86184k, 1);
                    this.f61105b = bundle;
                    intent = new Intent();
                    intent.putExtras(this.f61105b);
                    intent.setClass(this.f61104a, WeiXinLoadingActivity.class);
                } else if (i11 == 2) {
                    String queryParameter8 = data.getQueryParameter("d");
                    String queryParameter9 = data.getQueryParameter("dxNumber");
                    String queryParameter10 = data.getQueryParameter("languageType");
                    Bundle bundle2 = new Bundle();
                    bundle2.putCharSequence(JournalDetailActivity.f99335j, queryParameter8);
                    bundle2.putCharSequence(JournalDetailActivity.f99334i, queryParameter9);
                    bundle2.putBoolean(JournalDetailActivity.f99328c, queryParameter10.equals("0"));
                    bundle2.putInt(JournalDetailActivity.f99333h, 3);
                    intent = new Intent();
                    intent.putExtras(bundle2);
                    intent.setClass(this.f61104a, JournalDetailActivity.class);
                } else {
                    Intent intent2 = null;
                    if (i11 == 3) {
                        try {
                            strDecode = URLDecoder.decode(data.getQueryParameter("json"), "utf-8");
                            try {
                                if (strDecode.startsWith(C34306j.f129810a)) {
                                    strDecode = URLDecoder.decode(strDecode, "utf-8");
                                }
                            } catch (UnsupportedEncodingException e11) {
                                e = e11;
                                e.printStackTrace();
                                if (strDecode != null) {
                                    BookInfo objectByJson = BookInfo.getObjectByJson(strDecode);
                                    intent2 = new Intent(this.f61104a, (Class<?>) OpdsBookDetailActivity.class);
                                    intent2.putExtra("type", 2);
                                    intent2.putExtra("bookInfo", objectByJson);
                                }
                                intent = intent2;
                                if (intent == null) {
                                }
                            }
                        } catch (UnsupportedEncodingException e12) {
                            e = e12;
                            strDecode = null;
                        }
                        if (strDecode != null && !strDecode.isEmpty()) {
                            BookInfo objectByJson2 = BookInfo.getObjectByJson(strDecode);
                            intent2 = new Intent(this.f61104a, (Class<?>) OpdsBookDetailActivity.class);
                            intent2.putExtra("type", 2);
                            intent2.putExtra("bookInfo", objectByJson2);
                        }
                    } else if (i11 == 6) {
                        String queryParameter11 = data.getQueryParameter("dxNumber");
                        String str = String.format(C8510b0.f27889P0, queryParameter11, data.getQueryParameter("d"));
                        intent = new Intent(this.f61104a, (Class<?>) NewsPaperWebViewer.class);
                        intent.putExtra("jsonurl", str);
                        intent.putExtra(C41948a.c.f152355i, queryParameter11);
                    }
                    intent = intent2;
                }
                if (intent == null) {
                    if (!m66348c(i11)) {
                        this.f61104a.startActivityForResult(intent, 1001);
                        this.f61104a.overridePendingTransition(C8207R.anim.slide_in_bottom, C6447R.anim.cx_empty);
                    } else {
                        C17113a c17113a = new C17113a(intent, C8207R.anim.slide_in_bottom, C6447R.anim.cx_empty);
                        this.f61106c = c17113a;
                        c17113a.m66313h(1001);
                    }
                }
            }
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    /* renamed from: d */
    public boolean m66349d(int requestCode, int resultCode, Intent data) {
        if (requestCode == 500) {
            if (resultCode == 1) {
                Intent intent = new Intent(this.f61104a, (Class<?>) BorrowingInformationWebViewer.class);
                intent.putExtra("url", data.getStringExtra("url"));
                intent.putExtra("title", data.getStringExtra("title"));
                this.f61104a.startActivity(intent);
                this.f61104a.overridePendingTransition(C8207R.anim.slide_in_bottom, C6447R.anim.cx_empty);
                return true;
            }
            if (resultCode == 2) {
                Intent intent2 = new Intent(this.f61104a, (Class<?>) PersonalCenter.class);
                intent2.putExtra("pcInfo", data.getParcelableArrayListExtra("pcInfo"));
                this.f61104a.startActivity(intent2);
                this.f61104a.overridePendingTransition(C8207R.anim.slide_in_bottom, C6447R.anim.cx_empty);
            }
            return true;
        }
        if (requestCode == 1001) {
            return true;
        }
        if (requestCode != 995) {
            return false;
        }
        C17113a c17113a = this.f61106c;
        if (c17113a != null && resultCode == -1) {
            int iM66309d = c17113a.m66309d();
            if (iM66309d != Integer.MIN_VALUE) {
                this.f61104a.startActivityForResult(this.f61106c.m66308c(), iM66309d);
                return true;
            }
            this.f61104a.startActivity(this.f61106c.m66308c());
        }
        return true;
    }

    public C17118f(Activity activity) {
        this.f61104a = activity;
    }
}
