package com.chaoxing.mobile.webapp.p260ui;

import android.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.activity.C0264s;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.net.MailTo;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.webkit.WebSettingsCompat;
import be.C2947a;
import bi.C2982g;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.document.Book;
import com.chaoxing.download.book.C6850d;
import com.chaoxing.libhtmleditor.p215ui.C7988k0;
import com.chaoxing.libhtmleditor.p215ui.C7997n0;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.chat.manager.C8750m3;
import com.chaoxing.mobile.chat.p217ui.RiskWarningActivity;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.p219ui.CloudPreviewActivity;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.courseschedule.C12014c;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.rss.p248ui.RssImageActivity;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.mobile.subject.C22702k;
import com.chaoxing.mobile.subject.audioplayer.PlayStatus;
import com.chaoxing.mobile.webapp.C22894j;
import com.chaoxing.mobile.webapp.C23295r;
import com.chaoxing.mobile.webapp.C23296s;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.ForceOprationMsgEvent;
import com.chaoxing.mobile.webapp.InterfaceC23363v;
import com.chaoxing.mobile.webapp.ReadSubjectController;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.chaoxing.mobile.webapp.jsprotocal.media.C23082d;
import com.chaoxing.mobile.webapp.jsprotocal.security.C23205b;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23264s;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebActionView;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebToolbar;
import com.chaoxing.reader.CReader;
import com.chaoxing.record.manager.C23916d;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.AbstractC26089e;
import com.fanzhou.p295ui.ScrollWebView;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.C26167c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import ie.C33964j;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Stack;
import kw.C37267a;
import kw.C37268b;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p509d9.InterfaceC32467c;
import p584ft.C33161u;
import p664iw.AbstractC34985u;
import p664iw.C34976l;
import p664iw.C34977m;
import p664iw.ViewOnTouchListenerC34983s;
import p697jw.InterfaceC35223a;
import p697jw.InterfaceC35225c;
import p878q9.C39258a;
import p899qv.C39327a;
import p928rp.C39591a;
import p928rp.C39592b;
import p948sp.InterfaceC40079a;
import p948sp.InterfaceC40081c;
import p966tp.C40337a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebAppViewerFragment extends BaseFragment2 implements InterfaceC32467c, C16970h.a, InterfaceC23363v, InterfaceC8101b {

    /* renamed from: C0 */
    public static final String f86021C0 = "WebAppViewerFragment_pageId";

    /* renamed from: P0 */
    public static final String f86022P0 = "jsbridge://";

    /* renamed from: V0 */
    public static final String f86023V0 = "NotificationReady";

    /* renamed from: W0 */
    public static final String f86024W0 = "androidjsbridge";

    /* renamed from: X0 */
    public static final String f86025X0 = "androidjsfirstimg";

    /* renamed from: Y0 */
    public static final String f86026Y0 = "com.chaoxing.mobile.broadcast.hide_web_dialog";

    /* renamed from: Z0 */
    public static final String f86027Z0 = "com.chaoxing.mobile.broadcast.audio_play_status";

    /* renamed from: a1 */
    public static final String f86028a1 = "m_o_d_e";

    /* renamed from: b1 */
    public static final String f86029b1 = "nightmode";

    /* renamed from: c0 */
    public static final String f86030c0 = "WebAppViewerFragment";

    /* renamed from: c1 */
    public static final String f86031c1 = "CLIENT_NIGHT_MODE";

    /* renamed from: d1 */
    public static final int f86032d1 = 20567;

    /* renamed from: e1 */
    public static String f86033e1;

    /* renamed from: A */
    public HidUserPetalReceiver f86034A;

    /* renamed from: B */
    public SendAudioPlayStatusReceiver f86035B;

    /* renamed from: C */
    public boolean f86036C;

    /* renamed from: D */
    public boolean f86037D;

    /* renamed from: E */
    public boolean f86038E;

    /* renamed from: F */
    public int f86039F;

    /* renamed from: G */
    public boolean f86040G;

    /* renamed from: H */
    public boolean f86041H;

    /* renamed from: P */
    public OnKeyboardShowListener f86049P;

    /* renamed from: Q */
    public C23264s f86050Q;

    /* renamed from: T */
    public C7988k0 f86053T;

    /* renamed from: U */
    public OnLoadUrlListener f86054U;

    /* renamed from: W */
    public int f86056W;

    /* renamed from: Y */
    public boolean f86058Y;

    /* renamed from: b0 */
    public CustomerDialog f86061b0;

    /* renamed from: i */
    public FragmentActivity f86062i;

    /* renamed from: j */
    public View f86063j;

    /* renamed from: k */
    public WebToolbar f86064k;

    /* renamed from: l */
    public C39592b f86065l;

    /* renamed from: m */
    public C39591a f86066m;

    /* renamed from: n */
    public ViewOnTouchListenerC34983s f86067n;

    /* renamed from: o */
    public Stack<String> f86068o;

    /* renamed from: q */
    public WebViewerParams f86070q;

    /* renamed from: r */
    public WebClient f86071r;

    /* renamed from: s */
    public String f86072s;

    /* renamed from: t */
    public String f86073t;

    /* renamed from: u */
    public C23296s f86074u;

    /* renamed from: v */
    public C23295r f86075v;

    /* renamed from: w */
    public C40337a f86076w;

    /* renamed from: x */
    public InterfaceC40081c f86077x;

    /* renamed from: y */
    public InterfaceC40079a f86078y;

    /* renamed from: z */
    public DownloadFinishedBroadcastReceiver f86079z;

    /* renamed from: p */
    public Handler f86069p = new Handler();

    /* renamed from: I */
    public int f86042I = -1;

    /* renamed from: J */
    public int f86043J = -1;

    /* renamed from: K */
    public int f86044K = 0;

    /* renamed from: L */
    public boolean f86045L = false;

    /* renamed from: M */
    public long f86046M = 30000;

    /* renamed from: N */
    public int f86047N = 0;

    /* renamed from: O */
    public int f86048O = -2;

    /* renamed from: R */
    public HashMap<String, Integer> f86051R = new HashMap<>();

    /* renamed from: S */
    public Map<String, Integer> f86052S = new LinkedHashMap();

    /* renamed from: V */
    public AbstractC34985u.a f86055V = new AbstractC34985u.a() { // from class: com.chaoxing.mobile.webapp.ui.WebAppViewerFragment.1
        @Override // p664iw.AbstractC34985u.a
        public void onScrollToolbar(float deltaY) throws Resources.NotFoundException {
            if (WebAppViewerFragment.this.f86044K != 1) {
                WebAppViewerFragment.this.m93567lb(deltaY);
            }
        }

        @Override // p664iw.AbstractC34985u.a
        public void onWebViewScroll(WebView webView) {
            if (WebAppViewerFragment.this.f86077x != null) {
                WebAppViewerFragment.this.f86077x.mo83587a(webView);
            }
        }
    };

    /* renamed from: X */
    public AbstractC26089e f86057X = new C233305();

    /* renamed from: Z */
    public InterfaceC35225c f86059Z = new InterfaceC35225c() { // from class: com.chaoxing.mobile.webapp.ui.WebAppViewerFragment.9
        @Override // p697jw.InterfaceC35225c
        public void onScroll(float dx2, float dy2) {
            if (WebAppViewerFragment.this.mo93574u5()) {
                WebAppViewerFragment.this.f86076w.m163784e(dy2);
            }
        }

        @Override // p697jw.InterfaceC35225c
        public void onScrollCancel() {
            if (WebAppViewerFragment.this.mo93574u5()) {
                WebAppViewerFragment.this.f86076w.m163786g();
            }
        }
    };

    /* renamed from: a0 */
    public C40337a.b f86060a0 = new C40337a.b() { // from class: com.chaoxing.mobile.webapp.ui.b
        @Override // p966tp.C40337a.b
        /* renamed from: a */
        public final void mo93632a(int i11) {
            WebAppViewerFragment.m93485o9(this.f86126a, i11);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerFragment$5 */
    public class C233305 extends AbstractC26089e {
        boolean isInnelWeb = false;

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            URL url;
            String url2 = view.getUrl();
            if (C26117w.m106867s(url2)) {
                return;
            }
            if (C26117w.m106867s(url2) || url2.startsWith("http://") || url2.startsWith("https://")) {
                try {
                    url = new URL(url2);
                } catch (MalformedURLException e11) {
                    e11.printStackTrace();
                    url = null;
                }
                String host = url != null ? url.getHost() : null;
                if (C26117w.m106867s(host)) {
                    handler.proceed();
                    return;
                }
                if (WebAppViewerFragment.this.f86051R.containsKey(host) && WebAppViewerFragment.this.f86051R.get(host) != null && WebAppViewerFragment.this.f86051R.get(host).intValue() == 1) {
                    handler.proceed();
                    return;
                }
                handler.cancel();
                if (WebAppViewerFragment.this.f86052S.containsKey(host)) {
                    return;
                }
                if (WebAppViewerFragment.this.f86052S.containsValue(1)) {
                    WebAppViewerFragment.this.f86052S.put(host, 0);
                } else {
                    WebAppViewerFragment.this.f86052S.put(host, 1);
                    WebAppViewerFragment.this.m93514M9(view, url2);
                }
            }
        }

        public C233305() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m93580a(final C233305 c233305, final WebView webView) {
            if (WebAppViewerFragment.this.isAdded()) {
                try {
                    if (c233305.isInnelWeb) {
                        webView.evaluateJavascript("javascript:window['jsBridge']", new ValueCallback() { // from class: com.chaoxing.mobile.webapp.ui.l
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(Object obj) {
                                WebAppViewerFragment.C233305.m93581b(this.f86139a, (String) obj);
                            }
                        });
                    } else {
                        webView.evaluateJavascript("javascript:window['jsBridge']", new ValueCallback() { // from class: com.chaoxing.mobile.webapp.ui.k
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(Object obj) {
                                WebAppViewerFragment.C233305.m93582c(this.f86137a, webView, (String) obj);
                            }
                        });
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        /* renamed from: b */
        public static /* synthetic */ void m93581b(C233305 c233305, String str) {
            if (WebAppViewerFragment.this.isAdded()) {
                c233305.isInnelWeb = !C26117w.m106852d("null", str);
            }
        }

        /* renamed from: c */
        public static /* synthetic */ void m93582c(C233305 c233305, WebView webView, String str) {
            if (WebAppViewerFragment.this.isAdded()) {
                c233305.isInnelWeb = !C26117w.m106852d("null", str);
                WebAppViewerFragment.this.m93563jb(webView, str);
            }
        }

        private String loadCrawlJsFile() throws IOException {
            InputStream fileInputStream;
            String string = "";
            try {
                Uri uri = Uri.parse(C12014c.m46298l(WebAppViewerFragment.this.getContext()).m46307k());
                C6335d.m22919d().m23008u().mo22905d(WebAppViewerFragment.f86030c0, "loadCrawlJsFile..uri = " + uri.getPath());
                File file = new File(new File(uri.getPath()).getParentFile(), "js/crawl.js");
                C6335d.m22919d().m23008u().mo22905d(WebAppViewerFragment.f86030c0, "loadCrawlJsFile..crawlJs = " + file.getPath());
                if (file.isFile()) {
                    fileInputStream = new FileInputStream(file);
                } else {
                    String path = file.getPath();
                    int iIndexOf = path.indexOf("android_asset/");
                    if (iIndexOf < 0) {
                        return null;
                    }
                    fileInputStream = WebAppViewerFragment.this.getContext().getAssets().open(path.substring(iIndexOf + 14));
                }
                byte[] bArr = new byte[1024];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int i11 = fileInputStream.read(bArr);
                    if (i11 <= 0) {
                        string = byteArrayOutputStream.toString();
                        fileInputStream.close();
                        byteArrayOutputStream.close();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                }
            } catch (IOException e11) {
                e11.printStackTrace();
                return string;
            }
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onPageFinished(final WebView view, String url) throws IOException {
            if (WebAppViewerFragment.this.f86054U != null) {
                WebAppViewerFragment.this.f86054U.onLoadFinish();
            }
            if (WebAppViewerFragment.this.isAdded()) {
                WebViewerParams webViewerParams = WebAppViewerFragment.this.f86070q;
                if (webViewerParams != null && webViewerParams.getCurriculumJSInsertFlag() == 1) {
                    String strLoadCrawlJsFile = loadCrawlJsFile();
                    if (!TextUtils.isEmpty(strLoadCrawlJsFile)) {
                        view.evaluateJavascript(strLoadCrawlJsFile, null);
                    }
                }
                if (WebAppViewerFragment.this.f86071r.m106542l() != null) {
                    WebAppViewerFragment.this.f86069p.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.webapp.ui.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            WebAppViewerFragment.C233305.m93580a(this.f86140a, view);
                        }
                    }, 500L);
                }
                WebAppViewerFragment.this.mo46330ya(view, url);
            }
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onReceivedTitle(WebView view, String title) {
            WebAppViewerFragment.this.mo93549d4(title);
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onGoBackOrForward(int step) {
            super.onGoBackOrForward(step);
            if (step < 0) {
                for (int i11 = 0; i11 < (-step); i11++) {
                    try {
                        WebAppViewerFragment.this.f86068o.pop();
                    } catch (EmptyStackException e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                if (!WebAppViewerFragment.this.f86068o.empty()) {
                    WebAppViewerFragment webAppViewerFragment = WebAppViewerFragment.this;
                    webAppViewerFragment.f86071r.m106522E(webAppViewerFragment.f86068o.peek());
                }
            }
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public boolean onOverridUrlLoading(WebView webView, String url) {
            Uri uri = Uri.parse(url);
            String scheme = uri.getScheme();
            if (url.startsWith("jsbridge://")) {
                if (url.contains("NotificationReady")) {
                    if (!C0264s.m968a(webView)) {
                        webView.loadUrl("javascript:jsBridge.setDevice('android')");
                    } else {
                        NBSWebLoadInstrument.loadUrl((View) webView, "javascript:jsBridge.setDevice('android')");
                    }
                }
                return true;
            }
            if (url.startsWith("tel:")) {
                WebAppViewerFragment.this.m93566kb(url);
                return true;
            }
            if (!url.startsWith(MailTo.MAILTO_SCHEME) && url.startsWith("imgclick")) {
                WebAppViewerFragment.this.m93501Ca(url);
                return true;
            }
            if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme) && !"ftp".equalsIgnoreCase(scheme) && !"file".equalsIgnoreCase(scheme)) {
                if (C8750m3.m33574y(WebAppViewerFragment.this.f86062i).m33575A(url) == 5) {
                    WebAppViewerFragment.this.m93499Aa(uri);
                }
                return true;
            }
            return false;
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            URL url2;
            if (C26117w.m106867s(url)) {
                WebAppViewerFragment.this.m93548cb();
                return;
            }
            if (!C26117w.m106867s(url) && !url.startsWith("http://") && !url.startsWith("https://") && !url.startsWith("file://")) {
                url = "http://" + url;
            }
            String host = null;
            try {
                url2 = new URL(url);
            } catch (MalformedURLException e11) {
                e11.printStackTrace();
                url2 = null;
            }
            if (url2 != null) {
                host = url2.getHost();
            }
            if (C26117w.m106867s(host) || WebAppViewerFragment.this.f86051R.containsKey(host)) {
                WebAppViewerFragment.this.m93548cb();
                return;
            }
            try {
                if (!Objects.equals(url, WebLink.URL_ABOUT_BLANK)) {
                    WebAppViewerFragment.this.m93516N9(view, url);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            C6335d.m22919d().m23008u().mo22907e(WebAppViewerFragment.f86030c0, String.format("onReceivedError errorCode=%d, decripiton=%s, failingUrl=%s", Integer.valueOf(errorCode), description, failingUrl));
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onUpdateVisitedHistory(WebView view, String url, boolean isReload) {
            super.onUpdateVisitedHistory(view, url, isReload);
            if (WebAppViewerFragment.this.f86036C && C26117w.m106852d(view.getOriginalUrl(), WebAppViewerFragment.this.f86070q.getUrl())) {
                view.clearHistory();
                WebAppViewerFragment.this.f86036C = false;
            }
            int currentIndex = view.copyBackForwardList().getCurrentIndex();
            if (currentIndex == WebAppViewerFragment.this.f86068o.size()) {
                WebAppViewerFragment webAppViewerFragment = WebAppViewerFragment.this;
                webAppViewerFragment.f86068o.push(webAppViewerFragment.f86071r.m106538h());
                return;
            }
            if (currentIndex > WebAppViewerFragment.this.f86068o.size() && !WebAppViewerFragment.this.f86068o.isEmpty()) {
                String strPeek = WebAppViewerFragment.this.f86068o.peek();
                for (int size = WebAppViewerFragment.this.f86068o.size(); size < currentIndex; size++) {
                    WebAppViewerFragment.this.f86068o.push(strPeek);
                }
                WebAppViewerFragment webAppViewerFragment2 = WebAppViewerFragment.this;
                webAppViewerFragment2.f86068o.push(webAppViewerFragment2.f86071r.m106538h());
                return;
            }
            for (int size2 = WebAppViewerFragment.this.f86068o.size() - 1; size2 > currentIndex && !WebAppViewerFragment.this.f86068o.empty(); size2--) {
                WebAppViewerFragment.this.f86068o.pop();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerFragment$8 */
    public class C233338 implements C26167c.e {
        final /* synthetic */ C26167c val$pwMenu;
        final /* synthetic */ WebView val$webView;

        public C233338(final C26167c val$pwMenu, final WebView val$webView) {
            this.val$pwMenu = val$pwMenu;
            this.val$webView = val$webView;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) {
            if (!CommonUtils.isFastClick()) {
                this.val$pwMenu.m107252f();
                if (C26117w.m106852d(item, WebAppViewerFragment.this.getString(C8207R.string.menu_group_list_transfer))) {
                    AccountManager accountManagerM97946E = AccountManager.m97946E();
                    WebAppViewerFragment webAppViewerFragment = WebAppViewerFragment.this;
                    final WebView webView = this.val$webView;
                    accountManagerM97946E.m98008Y0(webAppViewerFragment, new InterfaceC24110v() { // from class: com.chaoxing.mobile.webapp.ui.n
                        @Override // com.chaoxing.study.account.InterfaceC24110v
                        /* renamed from: a */
                        public final void mo30046a() {
                            WebAppViewerFragment.C233338 c233338 = this.f86142a;
                            WebView webView2 = webView;
                            WebAppViewerFragment.this.m93551db(webView2, webView2.getOriginalUrl());
                        }
                    });
                    return;
                }
                if (C26117w.m106852d(item, WebAppViewerFragment.this.getString(C8207R.string.topic_Report))) {
                    WebAppViewerFragment.this.m93517Na("webURL", this.val$webView.getUrl());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class DownloadFinishedBroadcastReceiver extends BroadcastReceiver {
        private DownloadFinishedBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (C6850d.f21456c.equals(intent.getAction())) {
                ViewOnTouchListenerC34983s viewOnTouchListenerC34983s = WebAppViewerFragment.this.f86067n;
                if (viewOnTouchListenerC34983s != null) {
                    viewOnTouchListenerC34983s.mo138933e();
                }
                Book book = (Book) intent.getSerializableExtra("bookinfo");
                File file = new File(C39258a.m159704f(context).getDirectory(), book.ssid + Book.exts[book.bookType]);
                int i11 = book.bookType;
                if (i11 >= 6 && i11 <= 11) {
                    String strM134717F = C33161u.m134717F(i11);
                    if (C26117w.m106865q(strM134717F)) {
                        return;
                    }
                    C33161u.m134728Q(WebAppViewerFragment.this.f86062i, file, strM134717F);
                    return;
                }
                CBook cBookM134733n = C33161u.m134733n(context, book, file);
                if (cBookM134733n != null) {
                    CReader.openBook(WebAppViewerFragment.this.f86062i, cBookM134733n);
                    return;
                }
                if (!file.exists()) {
                    file = C33161u.m134740u(C6606a.m24016a(context).getDirectory(), book);
                }
                if (file.exists()) {
                    String absolutePath = file.getAbsolutePath();
                    C10355f0.m39441D0(WebAppViewerFragment.this.f86062i, absolutePath, absolutePath.substring(absolutePath.lastIndexOf(C3734b.f7400h) + 1));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class HidUserPetalReceiver extends BroadcastReceiver {
        private HidUserPetalReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            WebAppViewerFragment webAppViewerFragment = WebAppViewerFragment.this;
            if (webAppViewerFragment.f86071r == null || !webAppViewerFragment.isAdded()) {
                return;
            }
            WebAppViewerFragment.this.f86071r.m106554x("CLIENT_DISMISS_MASK");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class JsInterfaceBridge {
        private static final String TAG = "JS-BRIDGE";

        public JsInterfaceBridge() {
        }

        @JavascriptInterface
        public void getFirstImage(final String html) {
            WebAppViewerFragment.this.f86072s = html;
        }

        @JavascriptInterface
        public void getTitle(String title) {
            WebAppViewerFragment.this.f86073t = title;
        }

        @JavascriptInterface
        public void postNotification(final String name, final String value) {
            C6335d.m22919d().m23008u().mo22905d(TAG, name + ": " + value);
            WebAppViewerFragment.this.f86069p.post(new Runnable() { // from class: com.chaoxing.mobile.webapp.ui.WebAppViewerFragment.JsInterfaceBridge.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    if (WebAppViewerFragment.this.isAdded() && !C26119y.m106919e0(WebAppViewerFragment.this.getActivity())) {
                        WebAppViewerFragment webAppViewerFragment = WebAppViewerFragment.this;
                        AbstractC22898a abstractC22898aM93325e = webAppViewerFragment.f86075v.m93325e(name, webAppViewerFragment.getActivity(), WebAppViewerFragment.this.f86071r);
                        if (abstractC22898aM93325e != null) {
                            abstractC22898aM93325e.mo91918s(WebAppViewerFragment.this);
                            abstractC22898aM93325e.mo91903A(WebAppViewerFragment.this.f86070q);
                            abstractC22898aM93325e.m91921z(WebAppViewerFragment.this);
                            WebClient webClient = WebAppViewerFragment.this.f86071r;
                            String url = null;
                            if (webClient != null && webClient.m106541k() != null) {
                                url = WebAppViewerFragment.this.f86071r.m106541k().getUrl();
                            }
                            int iM93321a = C23295r.m93321a(url, value);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("result", 0);
                            if (iM93321a == 3) {
                                WebAppViewerFragment.this.m93506Ga("CLIENT_JSAUTH_EXPIRED");
                                WebAppViewerFragment.this.m93507Ha(abstractC22898aM93325e.m91911l(), jSONObject.toString());
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            } else if (iM93321a == 4) {
                                WebAppViewerFragment.this.m93507Ha(abstractC22898aM93325e.m91911l(), jSONObject.toString());
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            } else if (!(abstractC22898aM93325e instanceof C23205b) || iM93321a == 1) {
                                abstractC22898aM93325e.execute(value);
                            } else {
                                ((C23205b) abstractC22898aM93325e).m93025I(value, 0);
                            }
                        } else {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("protocolUnavailable", 1);
                            WebAppViewerFragment.this.m93507Ha(name, jSONObject2.toString());
                            C6335d.m22919d().m23008u().mo22905d(JsInterfaceBridge.TAG, "未实现协议: " + name);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnKeyboardShowListener {
        void keyboardShow(boolean visible);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnLoadUrlListener {
        void onLoadFinish();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SendAudioPlayStatusReceiver extends BroadcastReceiver {
        private SendAudioPlayStatusReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PlayStatus playStatus;
            WebAppViewerFragment webAppViewerFragment = WebAppViewerFragment.this;
            if (webAppViewerFragment.f86071r == null || !webAppViewerFragment.isAdded() || (playStatus = (PlayStatus) intent.getParcelableExtra("status")) == null) {
                return;
            }
            WebAppViewerFragment.this.f86071r.m106555y(C23082d.f85198k, C41243d.m166798a().m107913D(playStatus));
        }
    }

    /* renamed from: ea */
    public static void m93482ea(Fragment fragment, WebViewerParams webViewerParams) {
        m93483fa(null, fragment, webViewerParams);
    }

    /* renamed from: qa */
    public static WebAppViewerFragment m93488qa(WebViewerParams webViewerParams) {
        return m93490ra(null, webViewerParams);
    }

    /* renamed from: Qa */
    public void m93524Qa() {
        m93522Pa(0, 0);
    }

    /* renamed from: va */
    public void m93576va() {
        m93577wa(0);
    }

    /* renamed from: I9 */
    private void m93480I9(WebView webView) {
        if (C2982g.m4431a("FORCE_DARK")) {
            try {
                webView.setBackgroundColor(0);
                if (C22002o.m87784a().m87790f(getContext())) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        WebSettingsCompat.setAlgorithmicDarkeningAllowed(webView.getSettings(), true);
                        return;
                    } else {
                        WebSettingsCompat.setForceDark(webView.getSettings(), 2);
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    WebSettingsCompat.setAlgorithmicDarkeningAllowed(webView.getSettings(), false);
                } else {
                    WebSettingsCompat.setForceDark(webView.getSettings(), 0);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m93481J9() {
        FragmentActivity fragmentActivity = this.f86062i;
        if (fragmentActivity instanceof WebAppViewerActivity) {
            ((WebAppViewerActivity) fragmentActivity).m93456i5();
        } else {
            fragmentActivity.onBackPressed();
        }
    }

    /* renamed from: fa */
    public static void m93483fa(String pageId, Fragment fragment, WebViewerParams webViewerParams) {
        Bundle bundle = new Bundle();
        bundle.putString(f86021C0, pageId);
        bundle.putParcelable("webViewerParams", webViewerParams);
        fragment.setArguments(bundle);
    }

    /* renamed from: ra */
    public static WebAppViewerFragment m93490ra(String pageId, WebViewerParams webViewerParams) {
        WebAppViewerFragment webAppViewerFragment = new WebAppViewerFragment();
        m93483fa(pageId, webAppViewerFragment, webViewerParams);
        return webAppViewerFragment;
    }

    /* renamed from: Aa */
    public void m93499Aa(Uri uri) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            intent.setFlags(268435456);
            intent.setData(uri);
            startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
            C6518a.m23606k(getContext(), "Unsupported scheme").m23623s();
        }
    }

    /* renamed from: Ba */
    public void m93500Ba(WebView webView, String url) {
        try {
            String str = String.format("https://specie.chaoxing.com/res/sensitive/warning.html?url=%s", URLEncoder.encode(url, "UTF-8"));
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadUrl((View) webView, str);
            } else {
                webView.loadUrl(str);
            }
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Da */
    public final void m93502Da(WebView webView) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(C8207R.string.menu_group_list_transfer));
        arrayList.add(getString(C8207R.string.topic_Report));
        C26167c c26167c = new C26167c();
        c26167c.m107249c(getActivity(), arrayList);
        c26167c.m107259m(this.f86064k.getRightWebAction2(), 53, (int) C6514d.m23592a(getContext(), 3.0f), 0);
        c26167c.m107256j(new C233338(c26167c, webView));
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23363v
    /* renamed from: F8 */
    public void mo93504F8(int enable, long timeInternal) {
        this.f86046M = timeInternal;
        this.f86045L = enable == 1;
    }

    /* renamed from: Fa */
    public final void m93505Fa(int state) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("stateFlag", state);
            this.f86071r.m106555y("CLIENT_FULL_SCREEN", jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ga */
    public void m93506Ga(String name) {
        WebClient webClient = this.f86071r;
        if (webClient != null) {
            webClient.m106554x(name);
        }
    }

    /* renamed from: Ha */
    public void m93507Ha(String name, String value) {
        WebClient webClient = this.f86071r;
        if (webClient != null) {
            webClient.m106555y(name, value);
        }
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23363v
    /* renamed from: I8 */
    public void mo93508I8(int up2) {
        this.f86065l.m160613b(up2);
    }

    /* renamed from: Ia */
    public final void m93509Ia() {
        this.f86079z = new DownloadFinishedBroadcastReceiver();
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f86079z, new IntentFilter(C6850d.f21456c));
    }

    /* renamed from: J3 */
    public void mo27068J3(Activity activity, int what, Bundle message) {
        if (what != 14720 || this.f86071r == null || !isAdded() || message == null || C33960f.m137127c(message.getString("value"))) {
            return;
        }
        this.f86071r.m106555y("CLIENT_WEB_EXTRAINFO", message.getString("value"));
    }

    /* renamed from: Ja */
    public final void m93510Ja() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f86026Y0);
        this.f86034A = new HidUserPetalReceiver();
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f86034A, intentFilter);
    }

    /* renamed from: K9 */
    public LiveData<Boolean> m93511K9() {
        LiveData<Boolean> liveDataMo91907h;
        for (AbstractC22898a abstractC22898a : this.f86075v.m93326f()) {
            if (abstractC22898a != null && (liveDataMo91907h = abstractC22898a.mo91907h()) != null) {
                return liveDataMo91907h;
            }
        }
        return null;
    }

    /* renamed from: Ka */
    public final void m93512Ka() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f86027Z0);
        this.f86035B = new SendAudioPlayStatusReceiver();
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f86035B, intentFilter);
    }

    /* renamed from: La */
    public void m93513La() {
        WebViewerParams webViewerParams = this.f86070q;
        if (webViewerParams == null || webViewerParams.getUrl() == null || this.f86070q.getUrl().trim().equals("")) {
            WebViewerParams webViewerParams2 = this.f86070q;
            if (webViewerParams2 != null) {
                mo25806pa(webViewerParams2.getHtml());
                return;
            }
            return;
        }
        if (this.f86070q.getPostFields() == null && this.f86071r.m106541k().getUrl() != null) {
            this.f86071r.m106541k().reload();
            return;
        }
        if (this.f86070q.getPostFields() != null) {
            this.f86036C = true;
        }
        if (this.f86050Q == null) {
            this.f86050Q = new C23264s(getActivity(), this, this.f86071r, this.f86070q.getUseClientTool());
        }
        this.f86050Q.m93193b0(this.f86070q, false);
    }

    /* renamed from: Ma */
    public void m93515Ma() {
        this.f86069p.removeCallbacksAndMessages(null);
        EventBus.getDefault().unregister(this);
        if (this.f86079z != null) {
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.f86079z);
        }
        if (this.f86034A != null) {
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.f86034A);
        }
        if (this.f86035B != null) {
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.f86035B);
        }
        C16970h.m65790m(this);
        KeyEventDispatcher.Component component = this.f86062i;
        if (component instanceof InterfaceC8100a) {
            ((InterfaceC8100a) component).removeMessageReceiver(new C23347a(this));
        }
    }

    /* renamed from: Na */
    public final void m93517Na(String type, String sourceStr) {
        Intent intent = new Intent(this.f86062i, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putString("sourceIdstr", C33964j.m137169c(sourceStr));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("url", sourceStr);
            try {
                HashMap<String, String> postFields = this.f86070q.getPostFields();
                if (postFields != null) {
                    String str = postFields.get("bePuid");
                    String str2 = postFields.get("reportModule");
                    String str3 = postFields.get("reportModuleURL");
                    jSONObject.putOpt("reportModule", str2);
                    jSONObject.putOpt("reportModuleURL", str3);
                    jSONObject.putOpt("bePuid", str);
                }
            } catch (Exception unused) {
            }
            bundle.putString("sourceContent", jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.main.C16970h.a
    /* renamed from: O1 */
    public void mo36092O1() {
        this.f86063j.findViewById(C25727R.id.web_view_fragment_web_view_layout).setBackgroundResource(C16970h.m65785g(this.f86062i, C8207R.color.homeBottomBar));
        if (this.f86070q.getUseClientTool() != 3) {
            this.f86064k.setTitleColor(C16970h.m65782d(this.f86062i, C8207R.color.CommentTextColor));
            if (C16970h.m65784f() == 0) {
                this.f86064k.getLeftWebAction().setActionIcon(C6447R.mipmap.cx_ic_navigation_arrow_back_24dp_white);
            } else {
                this.f86064k.getLeftWebAction().setActionIcon(C6447R.mipmap.cx_ic_navigation_arrow_back_24dp);
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (C39327a.f143040r == 1) {
                jSONObject.put(f86028a1, "");
            } else {
                jSONObject.put(f86028a1, f86029b1);
            }
            this.f86071r.m106555y(f86031c1, jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: O9 */
    public final String m93519O9() {
        return "(function(){ var name; try{ name = document.getElementById('activity-name').innerText.replace(/(^\\s+)|(\\s+$)/, '');}catch(e){} if(name) { androidjsbridge.getTitle(name); } })()";
    }

    /* renamed from: Oa */
    public void m93520Oa(int x11, int y11) {
        WebClient webClient = this.f86071r;
        if (webClient != null) {
            webClient.m106541k().scrollBy(x11, y11);
        }
    }

    /* renamed from: P9 */
    public int m93521P9() {
        int i11 = this.f86048O;
        return i11 == -2 ? C8104e.m30969l().m30979m().getResources().getColor(C8096R.color.cl_lightStatusBarColor) : i11;
    }

    /* renamed from: Pa */
    public void m93522Pa(int x11, int y11) {
        WebClient webClient = this.f86071r;
        if (webClient != null) {
            webClient.m106541k().scrollTo(x11, y11);
        }
    }

    /* renamed from: R9 */
    public int m93525R9() {
        return this.f86044K;
    }

    /* renamed from: Ra */
    public void m93526Ra(int color) {
        this.f86048O = color;
    }

    /* renamed from: S9 */
    public int mo46778S9() {
        return C8207R.layout.fragment_web_view;
    }

    /* renamed from: Sa */
    public final void m93527Sa(ViewGroup rootView) {
        if (this.f86070q.getCurriculumJSInsertFlag() == 1) {
            View viewInflate = LayoutInflater.from(this.f86062i).inflate(C8207R.layout.view_webapp_step, (ViewGroup) null);
            viewInflate.setId(C8207R.id.web_view_fragment_class_schedule_import_step);
            ((ViewGroup) rootView.findViewById(C8207R.id.web_view_fragment)).addView(viewInflate, -1, -2);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewInflate.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) C6514d.m23592a(this.f86062i, 45.0f);
            layoutParams.topToBottom = C25727R.id.web_view_fragment_toolbar;
            viewInflate.setLayoutParams(layoutParams);
            View viewFindViewById = rootView.findViewById(C25727R.id.web_view_fragment_web_view_layout);
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams2.topToBottom = C8207R.id.web_view_fragment_class_schedule_import_step;
            viewFindViewById.setLayoutParams(layoutParams2);
        }
    }

    /* renamed from: T9 */
    public View m93528T9() {
        return this.f86063j;
    }

    /* renamed from: Ta */
    public final void m93529Ta() {
        View viewFindViewById = this.f86063j.findViewById(C8207R.id.web_view_fragment_class_schedule_import_step);
        if (viewFindViewById != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams.topToTop = C8207R.id.web_view_fragment;
            viewFindViewById.setLayoutParams(layoutParams);
        } else {
            View viewFindViewById2 = this.f86063j.findViewById(C25727R.id.web_view_fragment_web_view_layout);
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) viewFindViewById2.getLayoutParams();
            layoutParams2.topToTop = C8207R.id.web_view_fragment;
            viewFindViewById2.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23363v
    /* renamed from: U8 */
    public void mo93530U8(boolean interceptSwipeBackGesture) {
        this.f86038E = interceptSwipeBackGesture;
    }

    /* renamed from: U9 */
    public float m93531U9() {
        return this.f86067n.mo138931c();
    }

    /* renamed from: Ua */
    public void m93532Ua(InterfaceC40079a mFragmentListener) {
        this.f86078y = mFragmentListener;
    }

    /* renamed from: V9 */
    public InterfaceC40079a m93533V9() {
        return this.f86078y;
    }

    /* renamed from: W9 */
    public C7988k0 m93535W9() {
        return this.f86053T;
    }

    /* renamed from: Wa */
    public void m93536Wa(boolean needRefresh, int mode) {
        this.f86040G = needRefresh;
        if (this.f86042I != 0) {
            this.f86042I = mode;
        }
    }

    /* renamed from: X9 */
    public final String m93537X9() {
        return "(function(){ var src;  try{   src = document.getElementById('js_content').getElementsByTagName('img')[0].getAttribute('data-src'); }catch(e){} if(!src){     try{ src = document.getElementsByTagName('img')[0].getAttribute('src'); } catch(e){} }  if(src){ androidjsbridge.getFirstImage(src); }})()";
    }

    /* renamed from: Xa */
    public void m93538Xa(OnKeyboardShowListener onKeyboardShowListener) {
        this.f86049P = onKeyboardShowListener;
    }

    /* renamed from: Y9 */
    public C23295r m93539Y9() {
        return this.f86075v;
    }

    /* renamed from: Ya */
    public void m93540Ya(OnLoadUrlListener onLoadUrlListener) {
        this.f86054U = onLoadUrlListener;
    }

    /* renamed from: Z9 */
    public WebClient m93541Z9() {
        return this.f86071r;
    }

    /* renamed from: Za */
    public void m93542Za(InterfaceC40081c onScrollListener) {
        this.f86077x = onScrollListener;
    }

    /* renamed from: aa */
    public long m93543aa() {
        return this.f86046M;
    }

    /* renamed from: ab */
    public void m93544ab(boolean refreshConfig, int type) {
        this.f86041H = refreshConfig;
        if (type != 0) {
            this.f86043J = type;
        }
    }

    /* renamed from: bb */
    public void m93546bb() {
        if (this.f86070q.getUseClientTool() == 3) {
            this.f86066m.m160610a(this.f86062i.getWindow());
        } else {
            this.f86066m.m160611b(this.f86062i.getWindow(), m93521P9());
        }
        if (this.f86070q.getLoadType() == 0 && this.f86047N == 1) {
            m93534Va();
        }
    }

    /* renamed from: cb */
    public final void m93548cb() {
        if (C33960f.m137127c(this.f86071r.m106538h())) {
            return;
        }
        mo93549d4(this.f86071r.m106538h());
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23363v
    /* renamed from: d4 */
    public void mo93549d4(String title) {
        this.f86065l.m160612a(title);
    }

    /* renamed from: db */
    public void m93551db(WebView view, String url) {
        String title;
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(25);
        AttWebPage attWebPage = new AttWebPage();
        if (C26117w.m106867s(this.f86073t)) {
            WebToolbar webToolbar = this.f86064k;
            if (webToolbar != null) {
                title = webToolbar.getTitleView().getText().toString();
                if (C33960f.m137129e(title)) {
                    title = view.getTitle();
                }
            } else {
                title = view.getTitle();
            }
            attWebPage.setTitle(title);
        } else {
            attWebPage.setTitle(this.f86073t);
        }
        attWebPage.setUrl(url);
        attWebPage.setLogo(this.f86072s);
        sourceData.setAttWebPage(attWebPage);
        C13449m.m51823M(this.f86062i, sourceData);
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23363v
    /* renamed from: e7 */
    public void mo93552e7(boolean leftButtonEnable) {
        this.f86037D = leftButtonEnable;
    }

    /* renamed from: eb */
    public void m93554eb(boolean isShow) {
        WebActionView leftWebAction = this.f86064k.getLeftWebAction();
        if (!isShow) {
            leftWebAction.setVisibility(8);
            leftWebAction.setOnClickListener(null);
            return;
        }
        leftWebAction.setVisibility(0);
        if (this.f86070q.getUseClientTool() == 3) {
            leftWebAction.setActionIcon(C8207R.drawable.navigation_red_packet);
        } else {
            leftWebAction.setActionIcon(C16970h.m65784f() == 1 ? C6447R.mipmap.cx_ic_navigation_arrow_back_24dp_white : this.f86064k.getIconArrowLeft());
        }
        leftWebAction.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.webapp.ui.WebAppViewerFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                WebAppViewerFragment webAppViewerFragment = WebAppViewerFragment.this;
                if (webAppViewerFragment.f86038E) {
                    webAppViewerFragment.m93481J9();
                } else {
                    webAppViewerFragment.f86062i.onBackPressed();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }

    /* renamed from: fb */
    public void m93555fb(boolean isShow) {
        ImageView leftWebClose = this.f86064k.getLeftWebClose();
        if (!isShow) {
            leftWebClose.setVisibility(8);
            leftWebClose.setOnClickListener(null);
        } else {
            leftWebClose.setVisibility(0);
            leftWebClose.setImageResource(C6447R.mipmap.cx_ic_navigation_close_24dp);
            leftWebClose.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.webapp.ui.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WebAppViewerFragment.m93493u9(this.f86136a, view);
                }
            });
        }
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23363v
    /* renamed from: g8 */
    public void mo93556g8(int status) {
        this.f86065l.m160615d(status);
        if (status == 0 && this.f86047N == 1) {
            m93534Va();
        }
    }

    /* renamed from: gb */
    public void m93558gb(boolean isShow) {
        WebActionView rightWebAction3 = this.f86064k.getRightWebAction3();
        if (!isShow) {
            rightWebAction3.setVisibility(8);
            rightWebAction3.setOnClickListener(null);
        } else {
            rightWebAction3.setVisibility(0);
            rightWebAction3.setActionIcon(C8207R.drawable.ibtn_web_home);
            rightWebAction3.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.webapp.ui.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WebAppViewerFragment.m93492t9(this.f86129a, view);
                }
            });
        }
    }

    /* renamed from: ha */
    public void mo25805ha() {
        WebView webView = (WebView) this.f86063j.findViewById(C25727R.id.web_view_fragment_web_view);
        webView.setOverScrollMode(0);
        webView.setLayerType(2, null);
        this.f86071r = WebClient.m106517N(webView).setCacheMode(this.f86070q.getCacheMode()).setWebAppSettings(new C37267a()).setWebViewClient(new C34977m()).setWebChromeClient(new C34976l(this.f86062i)).setWebDownloadListener(new C37268b(this.f86062i)).create();
        m93480I9(webView);
        ViewOnTouchListenerC34983s viewOnTouchListenerC34983s = new ViewOnTouchListenerC34983s(this.f86063j, this.f86071r);
        this.f86067n = viewOnTouchListenerC34983s;
        viewOnTouchListenerC34983s.mo138936h(this.f86070q.isCanPull());
        this.f86067n.m138941i(this.f86055V);
        this.f86071r.m106526I(this.f86067n);
        this.f86071r.m106525H(this.f86057X);
        this.f86071r.m106521D(new InterfaceC35223a() { // from class: com.chaoxing.mobile.webapp.ui.e
            @Override // p697jw.InterfaceC35223a
            /* renamed from: a */
            public final void mo93633a() {
                this.f86130a.m93513La();
            }
        });
        this.f86053T = new C7988k0(this.f86071r.m106541k(), m22178i9());
        C7997n0 c7997n0 = new C7997n0(requireActivity(), "javaJs");
        c7997n0.m30390c(this.f86053T);
        this.f86071r.m106541k().addJavascriptInterface(c7997n0, "javaJs");
        this.f86071r.m106541k().addJavascriptInterface(new JsInterfaceBridge(), "androidjsbridge");
    }

    public boolean hasPrevious() {
        WebClient webClient;
        if (this.f86038E || (webClient = this.f86071r) == null) {
            return true;
        }
        return webClient.m106532b();
    }

    /* renamed from: hb */
    public void m93559hb(boolean isShow) {
        C39592b c39592b = this.f86065l;
        if (c39592b != null) {
            c39592b.m160616e(isShow);
        }
    }

    /* renamed from: ia */
    public void m93560ia() {
        boolean z11 = false;
        this.f86064k.setVisibility((this.f86070q.getUseClientTool() != 0 || (this.f86070q.getToolbarType() != -1 && this.f86070q.getToolbarType() != 0)) && this.f86070q.getToolbarType() != 4 ? 0 : 8);
        this.f86064k.getBottomLine().setVisibility(8);
        if (this.f86070q.getUseClientTool() == 3) {
            this.f86064k.setBackgroundColor(Color.parseColor("#f35d4c"));
            this.f86064k.setTitleColor(-1);
        } else {
            this.f86064k.setTitleColor(C16970h.m65782d(this.f86062i, C8207R.color.CommentTextColor));
        }
        String title = this.f86070q.getTitle();
        this.f86071r.m106522E(title);
        mo93549d4(title);
        m93554eb(this.f86070q.getShowBackBtnOnFrontPage() == 0);
        if (this.f86070q.getShowWebHomeBtn() == 1 && this.f86070q.getShowWebHomeBtnOnFrontPage() == 0) {
            z11 = true;
        }
        m93558gb(z11);
        C40337a c40337a = new C40337a(this.f86064k);
        this.f86076w = c40337a;
        c40337a.m163785f(this.f86060a0);
        if (this.f86044K == 1) {
            if (this.f86071r.m106541k() instanceof ScrollWebView) {
                ((ScrollWebView) this.f86071r.m106541k()).setOnScrollListener2(this.f86059Z);
            }
            m93529Ta();
        }
    }

    /* renamed from: ib */
    public final void m93561ib(String message) {
        CustomerDialog customerDialog = new CustomerDialog(this.f86062i);
        this.f86061b0 = customerDialog;
        customerDialog.m24858C(message);
        this.f86061b0.setCanceledOnTouchOutside(false);
        this.f86061b0.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.chaoxing.mobile.webapp.ui.WebAppViewerFragment.10
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                return keyCode == 4 && event.getAction() == 0;
            }
        });
        if (this.f86061b0.isShowing()) {
            return;
        }
        this.f86061b0.show();
    }

    public void initView(View view) {
        this.f86064k = (WebToolbar) view.findViewById(C25727R.id.web_view_fragment_toolbar);
        this.f86063j.findViewById(C25727R.id.web_view_fragment_web_view_layout).setBackgroundResource(C16970h.m65786h(this.f86062i, C8207R.color.transparent, C16970h.m65784f()));
        this.f86065l = new C39592b(this.f86064k, this.f86070q);
        this.f86066m = new C39591a();
        m93527Sa((ViewGroup) view);
    }

    /* renamed from: ja */
    public boolean m93562ja() {
        return this.f86038E;
    }

    /* renamed from: jb */
    public final void m93563jb(final WebView webView, String jsValue) {
        if (this.f86064k.getRightWebAction2().m93637d() || this.f86064k.getRightWebAction2().isClickable()) {
            return;
        }
        if (!C26117w.m106852d("null", jsValue)) {
            if (this.f86058Y) {
                this.f86064k.getRightWebAction2().setVisibility(8);
            }
            this.f86058Y = false;
        } else {
            this.f86058Y = true;
            this.f86064k.getRightWebAction2().setActionIcon(C8207R.drawable.home_menu_left);
            this.f86064k.getRightWebAction2().setVisibility(0);
            this.f86064k.getRightWebAction2().setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.webapp.ui.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WebAppViewerFragment.m93489r9(this.f86134a, webView, view);
                }
            });
        }
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23363v
    /* renamed from: k7 */
    public void mo93564k7(int fullScreenEnable) {
        this.f86039F = fullScreenEnable;
    }

    /* renamed from: ka */
    public boolean m93565ka() {
        return this.f86067n.mo138935g();
    }

    /* renamed from: kb */
    public void m93566kb(String url) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(url));
        intent.addFlags(268435456);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: l9 */
    public void mo29604l9() {
        OnKeyboardShowListener onKeyboardShowListener = this.f86049P;
        if (onKeyboardShowListener != null) {
            onKeyboardShowListener.keyboardShow(false);
        }
    }

    /* renamed from: la */
    public boolean mo93435la() {
        return !this.f86074u.m93332d();
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        OnKeyboardShowListener onKeyboardShowListener = this.f86049P;
        if (onKeyboardShowListener != null) {
            onKeyboardShowListener.keyboardShow(true);
        }
    }

    /* renamed from: ma */
    public boolean m93568ma() {
        return this.f86045L;
    }

    /* renamed from: na */
    public void m93569na() {
        if (this.f86070q.getUrl() == null || this.f86070q.getUrl().trim().equals("")) {
            mo25806pa(this.f86070q.getHtml());
            return;
        }
        if (this.f86050Q == null) {
            this.f86050Q = new C23264s(getActivity(), this, this.f86071r, this.f86070q.getUseClientTool());
        }
        this.f86050Q.m93193b0(this.f86070q, false);
    }

    /* renamed from: oa */
    public void m93570oa(final WebViewerParams params) {
        if (this.f86071r != null) {
            this.f86069p.post(new Runnable() { // from class: com.chaoxing.mobile.webapp.ui.c
                @Override // java.lang.Runnable
                public final void run() {
                    WebAppViewerFragment.m93491s9(this.f86127a, params);
                }
            });
        }
    }

    public boolean onBackPressed() {
        ViewGroup viewGroup;
        if (this.f86038E) {
            return true;
        }
        if (getView() != null && (viewGroup = (ViewGroup) getView().findViewById(C8207R.id.web_view_fragment_options_panel)) != null) {
            viewGroup.setVisibility(8);
        }
        if (this.f86074u.m93330b()) {
            WebViewerParams webViewerParams = this.f86070q;
            if (webViewerParams == null || webViewerParams.getPostFields() == null) {
                this.f86074u.m93329a();
            } else {
                m93513La();
            }
        } else {
            if (getParentFragment() instanceof HubFragment) {
                return false;
            }
            if (!this.f86038E) {
                getActivity().finish();
                return true;
            }
        }
        m93572sa();
        m93555fb(mo93435la());
        return true;
    }

    /* renamed from: pa */
    public void mo25806pa(String html) {
        this.f86071r.m106549s(html);
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23363v
    /* renamed from: s2 */
    public void mo93571s2(boolean flag) {
        this.f86065l.m160617f(flag);
    }

    /* renamed from: ta */
    public final void m93573ta() {
        WebViewerParams webViewerParams = this.f86070q;
        if (webViewerParams == null || webViewerParams.getScreenCastEnable() != 1) {
            return;
        }
        ClassCastScreenManager.m101093h().m101140x(2);
    }

    /* renamed from: ua */
    public final void m93575ua() {
        if (this.f86041H) {
            if (this.f86071r != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", this.f86043J);
                    this.f86071r.m106555y("CLIENT_CONFIG_REFRESH", jSONObject.toString());
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            this.f86041H = false;
            this.f86043J = -1;
        }
    }

    /* renamed from: wa */
    public void m93577wa(int mode) {
        if (this.f86071r != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", mode);
                this.f86071r.m106555y("CLIENT_REFRESH_EVENT", jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: xa */
    public final void m93578xa() {
        WebViewerParams webViewerParams = this.f86070q;
        if (webViewerParams == null || webViewerParams.getScreenCastEnable() != 1) {
            return;
        }
        ClassCastScreenManager.m101093h().m101106K(this.f86070q.getUrl(), 2);
    }

    /* renamed from: ya */
    public void mo46330ya(WebView view, String url) {
        if (this.f86071r.m106532b()) {
            if (!this.f86037D) {
                m93554eb(true);
            }
            if (this.f86070q.getShowWebHomeBtn() == 1) {
                m93558gb(true);
            }
        } else {
            if (this.f86070q.getShowBackBtnOnFrontPage() == 1) {
                m93554eb(false);
            }
            if (this.f86070q.getShowWebHomeBtnOnFrontPage() == 1) {
                m93558gb(false);
            }
        }
        if (!mo93435la()) {
            m93555fb(false);
        } else if (this.f86070q.getShowCloseBtnOnForwardPage() == 1) {
            m93555fb(true);
        }
        String str = "javascript:" + m93537X9();
        if (C0264s.m968a(view)) {
            NBSWebLoadInstrument.loadUrl((View) view, str);
        } else {
            view.loadUrl(str);
        }
        String str2 = "javascript:" + m93519O9();
        if (C0264s.m968a(view)) {
            NBSWebLoadInstrument.loadUrl((View) view, str2);
        } else {
            view.loadUrl(str2);
        }
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m93484n9(WebAppViewerFragment webAppViewerFragment) {
        webAppViewerFragment.getClass();
        ReadSubjectController.m91825h().m91833o(webAppViewerFragment.f86062i);
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m93485o9(WebAppViewerFragment webAppViewerFragment, int i11) {
        webAppViewerFragment.getClass();
        int i12 = 1;
        if (i11 == 1) {
            i12 = 0;
        }
        webAppViewerFragment.m93505Fa(i12);
    }

    /* renamed from: p9 */
    public static /* synthetic */ void m93486p9(WebAppViewerFragment webAppViewerFragment, View view) {
        webAppViewerFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        webAppViewerFragment.m93524Qa();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m93489r9(WebAppViewerFragment webAppViewerFragment, WebView webView, View view) {
        webAppViewerFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        webAppViewerFragment.m93502Da(webView);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m93491s9(WebAppViewerFragment webAppViewerFragment, WebViewerParams webViewerParams) {
        if (webAppViewerFragment.isAdded()) {
            webAppViewerFragment.f86036C = true;
            webAppViewerFragment.f86070q = webViewerParams;
            if (webViewerParams != null) {
                if (webAppViewerFragment.f86050Q == null) {
                    webAppViewerFragment.f86050Q = new C23264s(webAppViewerFragment.getActivity(), webAppViewerFragment, webAppViewerFragment.f86071r, webAppViewerFragment.f86070q.getUseClientTool());
                }
                webAppViewerFragment.f86050Q.m93193b0(webAppViewerFragment.f86070q, false);
            }
        }
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m93492t9(WebAppViewerFragment webAppViewerFragment, View view) {
        webAppViewerFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        String homeAction = webAppViewerFragment.f86070q.getHomeAction();
        String homeBroadcastAction = webAppViewerFragment.f86070q.getHomeBroadcastAction();
        if (C33960f.m137129e(homeAction) && C33960f.m137129e(homeBroadcastAction)) {
            webAppViewerFragment.f86071r.m106545o();
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (C33960f.m137139o(homeAction)) {
            Intent intent = new Intent(webAppViewerFragment.f86070q.getHomeAction());
            intent.setFlags(67108864);
            intent.addFlags(536870912);
            webAppViewerFragment.startActivity(intent);
        }
        if (C33960f.m137139o(homeBroadcastAction)) {
            webAppViewerFragment.f86062i.sendBroadcast(new Intent(homeBroadcastAction));
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m93493u9(WebAppViewerFragment webAppViewerFragment, View view) {
        webAppViewerFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (webAppViewerFragment.getActivity() instanceof MainTabActivity) {
            webAppViewerFragment.f86062i.onBackPressed();
        } else {
            webAppViewerFragment.f86062i.finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: Ca */
    public void m93501Ca(String url) {
        int iIndexOf;
        if (C33960f.m137136l(getActivity()) && (iIndexOf = url.indexOf(Constants.COLON_SEPARATOR)) > -1) {
            String strSubstring = url.substring(iIndexOf + 1, url.length());
            Intent intent = new Intent(getActivity(), (Class<?>) RssImageActivity.class);
            intent.putExtra("imgUrl", strSubstring);
            getActivity().startActivity(intent);
            getActivity().overridePendingTransition(R.anim.fade_in, C6447R.anim.cx_empty);
        }
    }

    /* renamed from: Ea */
    public final void m93503Ea(int status) {
        String strM106816P;
        if (isAdded() && !AccountManager.m97946E().m98012c0()) {
            String dateTimeMillis = DateUtils.getDateTimeMillis(System.currentTimeMillis());
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (this.f86070q.getIsOffline() == 0) {
                strM106816P = C26115u.m106816P(this.f86070q.getUrl());
            } else {
                strM106816P = C26115u.m106816P(this.f86070q.getExtraUrl());
            }
            final String strM86813Oa = C21883s.m86813Oa(status, puid, strM106816P, dateTimeMillis, C26104j.m106658d(strM106816P + status + dateTimeMillis + puid + "qK`b3XjC").toUpperCase());
            C10881c.f36807b.execute(new Runnable() { // from class: com.chaoxing.mobile.webapp.ui.WebAppViewerFragment.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        C26107m.m106677j(strM86813Oa);
                    } catch (Exception unused) {
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* renamed from: M9 */
    public final void m93514M9(final WebView webView, final String link) {
        C6335d.m22917b().m22960c("---checkSslUrl----link=" + link);
        C8750m3.m33574y(this.f86062i).m33589q(link, new C8750m3.o() { // from class: com.chaoxing.mobile.webapp.ui.WebAppViewerFragment.6
            @Override // com.chaoxing.mobile.chat.manager.C8750m3.o
            public void onCheckResultType(int i11, boolean z11) {
                URL url;
                if (C26119y.m106919e0(WebAppViewerFragment.this.f86062i)) {
                    return;
                }
                try {
                    url = new URL(link);
                } catch (MalformedURLException e11) {
                    e11.printStackTrace();
                    url = null;
                }
                String host = url != null ? url.getHost() : null;
                if (!C26117w.m106867s(host)) {
                    WebAppViewerFragment.this.f86052S.remove(host);
                }
                if (!C39327a.f143005K) {
                    if (i11 != 2) {
                        WebAppViewerFragment.this.f86052S.clear();
                        WebAppViewerFragment.this.m93579za(webView, link);
                        return;
                    }
                    if (!C26117w.m106867s(host)) {
                        WebAppViewerFragment.this.f86051R.put(host, Integer.valueOf(!z11 ? 1 : 0));
                    }
                    WebAppViewerFragment.this.f86052S.clear();
                    if (z11) {
                        WebAppViewerFragment.this.m93545ba(link);
                        return;
                    } else {
                        WebAppViewerFragment.this.m93569na();
                        return;
                    }
                }
                if (i11 == 1) {
                    WebAppViewerFragment.this.f86052S.clear();
                    WebAppViewerFragment.this.m93500Ba(webView, link);
                    return;
                }
                if (i11 != 2) {
                    if (i11 == 0) {
                        WebAppViewerFragment.this.f86052S.clear();
                        WebAppViewerFragment.this.m93545ba(link);
                        return;
                    }
                    return;
                }
                if (!C26117w.m106867s(host)) {
                    WebAppViewerFragment.this.f86051R.put(host, Integer.valueOf(!z11 ? 1 : 0));
                }
                WebAppViewerFragment.this.f86052S.clear();
                if (z11) {
                    WebAppViewerFragment.this.m93545ba(link);
                } else {
                    WebAppViewerFragment.this.m93569na();
                }
            }
        });
    }

    /* renamed from: N9 */
    public final void m93516N9(final WebView webView, final String link) {
        C6335d.m22917b().m22960c("---openUrl----link=" + link);
        C8750m3.m33574y(this.f86062i).m33589q(link, new C8750m3.o() { // from class: com.chaoxing.mobile.webapp.ui.WebAppViewerFragment.7
            @Override // com.chaoxing.mobile.chat.manager.C8750m3.o
            public void onCheckResultType(int i11, boolean z11) {
                URL url;
                if (C26119y.m106919e0(WebAppViewerFragment.this.f86062i)) {
                    return;
                }
                String str = link;
                if (!C26117w.m106867s(str) && !str.startsWith("http://") && !str.startsWith("https://") && !str.startsWith("file://")) {
                    str = "http://" + str;
                }
                try {
                    url = new URL(str);
                } catch (MalformedURLException e11) {
                    e11.printStackTrace();
                    url = null;
                }
                String host = url != null ? url.getHost() : null;
                if (!C39327a.f143005K) {
                    if (i11 != 2) {
                        WebAppViewerFragment.this.m93579za(webView, str);
                        WebAppViewerFragment.this.m93548cb();
                        return;
                    } else {
                        if (!C26117w.m106867s(host)) {
                            WebAppViewerFragment.this.f86051R.put(host, Integer.valueOf(!z11 ? 1 : 0));
                        }
                        WebAppViewerFragment.this.m93548cb();
                        return;
                    }
                }
                if (i11 == 0) {
                    WebView webView2 = webView;
                    if (C0264s.m968a(webView2)) {
                        NBSWebLoadInstrument.loadUrl((View) webView2, WebLink.URL_ABOUT_BLANK);
                    } else {
                        webView2.loadUrl(WebLink.URL_ABOUT_BLANK);
                    }
                    WebAppViewerFragment.this.m93545ba(str);
                    return;
                }
                if (i11 == 2) {
                    if (!C26117w.m106867s(host)) {
                        WebAppViewerFragment.this.f86051R.put(host, Integer.valueOf(!z11 ? 1 : 0));
                    }
                    WebAppViewerFragment.this.m93548cb();
                } else if (i11 == 1) {
                    WebAppViewerFragment.this.m93500Ba(webView, str);
                    WebAppViewerFragment.this.m93548cb();
                }
            }
        });
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23363v
    /* renamed from: O7 */
    public void mo93518O7(int orientation) {
        Activity activity;
        if (getActivity() instanceof WebAppViewerActivity) {
            activity = (WebAppViewerActivity) getActivity();
        } else if (getActivity() instanceof CloudPreviewActivity) {
            activity = (CloudPreviewActivity) getActivity();
        } else {
            activity = null;
        }
        if (activity != null) {
            if (orientation == 4) {
                activity.setRequestedOrientation(0);
            } else if (orientation == 1) {
                activity.setRequestedOrientation(1);
            } else if (orientation == 3) {
                activity.setRequestedOrientation(8);
            }
        }
    }

    /* renamed from: Q9 */
    public final int m93523Q9(String url, String key) {
        if (C33960f.m137137m(url)) {
            try {
                String queryParameter = Uri.parse(url).getQueryParameter(key);
                if (queryParameter != null && TextUtils.isDigitsOnly(queryParameter)) {
                    return Integer.parseInt(queryParameter);
                }
                return 0;
            } catch (Throwable th2) {
                th2.printStackTrace();
                return 0;
            }
        }
        return 0;
    }

    /* renamed from: Va */
    public final void m93534Va() {
        getActivity().getWindow().addFlags(6815872);
        getActivity().getWindow().getDecorView().setSystemUiVisibility(1280);
        getActivity().getWindow().setStatusBarColor(0);
    }

    /* renamed from: ba */
    public final void m93545ba(String link) {
        C6335d.m22919d().m23008u().mo22905d(f86030c0, "gotoRiskPage");
        Intent intent = new Intent(this.f86062i, (Class<?>) RiskWarningActivity.class);
        intent.putExtra("webpageUrl", link);
        startActivityForResult(intent, f86032d1);
    }

    /* renamed from: ca */
    public void m93547ca() {
        String string;
        this.f86062i = getActivity();
        this.f86068o = new Stack<>();
        if (getArguments() != null) {
            string = getArguments().getString(f86021C0);
        } else {
            string = null;
        }
        C23365x.m93659c().m93661b(this, string);
    }

    /* renamed from: da */
    public void m93550da() {
        m93578xa();
        m93569na();
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23363v
    /* renamed from: e9 */
    public boolean mo93553e9() {
        if (!mo93574u5()) {
            return false;
        }
        if (this.f86044K == 1) {
            if (this.f86064k.getTranslationY() > (-this.f86064k.getMeasuredHeight())) {
                return false;
            }
            return true;
        }
        if (this.f86067n.mo138932d() > 0.0f) {
            if (this.f86064k.getVisibility() != 8) {
                return false;
            }
            return true;
        }
        if (this.f86064k.getVisibility() == 0 && this.f86064k.getTop() >= 0) {
            return false;
        }
        return true;
    }

    /* renamed from: ga */
    public void m93557ga() {
        EventBus.getDefault().register(this);
        this.f86064k.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.webapp.ui.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebAppViewerFragment.m93486p9(this.f86132a, view);
            }
        });
        m93509Ia();
        m93510Ja();
        m93512Ka();
        C16970h.m65788k(this);
        C2947a.m4223g(C23916d.f89994f).observe(getViewLifecycleOwner(), new Observer<Object>() { // from class: com.chaoxing.mobile.webapp.ui.WebAppViewerFragment.3
            @Override // androidx.lifecycle.Observer
            public void onChanged(Object object) {
                if (object instanceof String) {
                    WebAppViewerFragment.this.m93507Ha(C23017d.f84934g, (String) object);
                }
            }
        });
    }

    /* renamed from: lb */
    public final void m93567lb(float deltaY) throws Resources.NotFoundException {
        if (mo93574u5()) {
            if (deltaY > 0.0f) {
                if (this.f86064k.getVisibility() == 8) {
                    if (Build.VERSION.SDK_INT <= 27) {
                        WindowManager.LayoutParams attributes = getActivity().getWindow().getAttributes();
                        attributes.flags &= -1025;
                        getActivity().getWindow().setAttributes(attributes);
                    }
                    this.f86064k.startAnimation(AnimationUtils.loadAnimation(getActivity(), C8207R.anim.anim_web_toolbar_in));
                    this.f86064k.setVisibility(0);
                    m93505Fa(0);
                    return;
                }
                return;
            }
            if (this.f86064k.getVisibility() == 0) {
                if (Build.VERSION.SDK_INT <= 27) {
                    WindowManager.LayoutParams attributes2 = getActivity().getWindow().getAttributes();
                    attributes2.flags |= 1024;
                    getActivity().getWindow().setAttributes(attributes2);
                }
                this.f86064k.startAnimation(AnimationUtils.loadAnimation(getActivity(), C8207R.anim.anim_web_toolbar_out));
                this.f86064k.setVisibility(8);
                m93505Fa(1);
            }
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m22178i9().post(new Runnable() { // from class: com.chaoxing.mobile.webapp.ui.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f86133a.m93546bb();
            }
        });
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(new C23347a(this));
        }
        this.f86074u = new C23296s(this.f86071r);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        URL url;
        super.onActivityResult(requestCode, resultCode, data);
        List<AbstractC22898a> listM93326f = this.f86075v.m93326f();
        Iterator<AbstractC22898a> it = listM93326f.iterator();
        while (it.hasNext()) {
            if (it.next().m91912m(requestCode, resultCode, data)) {
                return;
            }
        }
        Iterator<AbstractC22898a> it2 = listM93326f.iterator();
        while (it2.hasNext()) {
            it2.next().mo88545a(requestCode, resultCode, data);
        }
        C23264s c23264s = this.f86050Q;
        if (c23264s != null) {
            c23264s.mo88545a(requestCode, resultCode, data);
        }
        if (requestCode == 20567) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("url");
                if (!C26117w.m106867s(stringExtra)) {
                    String host = null;
                    try {
                        url = new URL(stringExtra);
                    } catch (MalformedURLException e11) {
                        e11.printStackTrace();
                        url = null;
                    }
                    if (url != null) {
                        host = url.getHost();
                    }
                    if (!C26117w.m106867s(host)) {
                        this.f86051R.put(host, 1);
                    }
                    m93569na();
                    return;
                }
                return;
            }
            this.f86062i.finish();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m93547ca();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        int i11 = newConfig.orientation;
        if (this.f86056W != i11) {
            WebViewerParams webViewerParams = this.f86070q;
            int i12 = 0;
            boolean z11 = true;
            if (webViewerParams != null && webViewerParams.getUseClientTool() == 0 && (this.f86070q.getToolbarType() == -1 || this.f86070q.getToolbarType() == 0 || (this.f86070q.getLoadType() == 0 && this.f86047N == 1))) {
                z11 = false;
            }
            WebToolbar webToolbar = this.f86064k;
            if (!z11) {
                i12 = 8;
            }
            webToolbar.setVisibility(i12);
            this.f86056W = i11;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f86063j = inflater.inflate(mo46778S9(), container, false);
        if (getArguments() != null) {
            this.f86070q = (WebViewerParams) getArguments().get("webViewerParams");
        }
        WebViewerParams webViewerParams = this.f86070q;
        if (webViewerParams == null) {
            webViewerParams = new WebViewerParams();
        }
        this.f86070q = webViewerParams;
        HashMap<String, Integer> hosts = webViewerParams.getHosts();
        this.f86051R = hosts;
        if (hosts == null) {
            this.f86051R = new HashMap<>();
        }
        this.f86044K = m93523Q9(this.f86070q.getUrl(), "cxs_toolbar");
        this.f86047N = m93523Q9(this.f86070q.getUrl(), "cxs_toolbar_immersed");
        initView(this.f86063j);
        mo25805ha();
        this.f86075v = new C23295r();
        m93560ia();
        m93557ga();
        m93550da();
        mo93469L9(this.f86063j);
        View view = this.f86063j;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        m93515Ma();
        WebViewerUtil.m93623c().m93627f(this);
        m93572sa();
        m93573ta();
        C23264s c23264s = this.f86050Q;
        if (c23264s != null) {
            c23264s.destory();
        }
        this.f86075v.m93324d();
        if (this.f86071r.m106541k() != null) {
            this.f86071r.m106541k().clearCache(true);
            this.f86071r.m106541k().clearHistory();
        }
        this.f86071r.m106534d();
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.mobile.webapp.ui.f
            @Override // ie.InterfaceC33958d
            public final void run() {
                WebAppViewerFragment.m93484n9(this.f86131a);
            }
        });
        C23365x.m93659c().m93666h(this);
        C2947a.m4223g(C23916d.f89994f).removeObservers(getViewLifecycleOwner());
        super.onDestroyView();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C23264s c23264s = this.f86050Q;
        if (c23264s != null) {
            c23264s.mo91914o();
        }
        m93503Ea(0);
        this.f86075v.m93327g();
    }

    @Subscribe
    public void onPostPenetrateMsg(C22894j msgEvent) {
        String strM91895a = msgEvent.m91895a();
        if (C33960f.m137137m(strM91895a)) {
            m93507Ha("CLIENT_WEB_NOTIFY", strM91895a);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        C23264s c23264s = this.f86050Q;
        if (c23264s != null) {
            c23264s.mo91915p();
        }
        if (this.f86070q.isCanLandscape()) {
            this.f86062i.setRequestedOrientation(2);
        }
        if (this.f86040G) {
            m93577wa(this.f86042I);
            this.f86040G = false;
            this.f86042I = -1;
        }
        m93575ua();
        m93503Ea(1);
        WebViewerUtil.m93623c().m93624b(this);
        this.f86071r.m106520C();
        this.f86075v.m93328h();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Subscribe
    public void onShowMessageTip(ForceOprationMsgEvent msgEvent) {
        CustomerDialog customerDialog;
        if (msgEvent.getEventType() == 1) {
            m93561ib(msgEvent.getMessage());
        } else if (msgEvent.getEventType() == 2 && (customerDialog = this.f86061b0) != null && customerDialog.isShowing()) {
            this.f86061b0.dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: sa */
    public void m93572sa() {
        C22702k.m90966y(requireContext()).m90967j().m23295M();
    }

    @Override // com.chaoxing.mobile.webapp.InterfaceC23363v
    /* renamed from: u5 */
    public boolean mo93574u5() {
        if (C26119y.m106919e0(getActivity())) {
            return false;
        }
        if ((this.f86039F == 0 && this.f86044K != 1) || this.f86070q.getUseClientTool() == 0 || getResources().getConfiguration().orientation == 2) {
            return false;
        }
        return true;
    }

    /* renamed from: za */
    public void m93579za(WebView webView, String url) {
        try {
            C6335d.m22919d().m23008u().mo22905d(f86030c0, "openErrorUrl:" + url);
            String str = String.format(C2986a.f3179e + "html/web_stop.html?errorUrl=%s", URLEncoder.encode(url, "UTF-8"));
            if (!C0264s.m968a(webView)) {
                webView.loadUrl(str);
            } else {
                NBSWebLoadInstrument.loadUrl((View) webView, str);
            }
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: L9 */
    public void mo93469L9(View rootView) {
    }
}
