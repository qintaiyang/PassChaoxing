package com.chaoxing.mobile.rss.p248ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.activity.C0264s;
import androidx.fragment.app.Fragment;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fragment.LoadSateCallback;
import com.chaoxing.mobile.fragment.LoadStateFragment;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssNewsDetailInfo;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer;
import com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import ng.C37952a;
import org.json.JSONException;
import org.json.JSONObject;
import p1126yl.C41645a;
import p1126yl.C41647c;
import p1126yl.C41658n;
import p1126yl.C41666v;
import p1135yv.C41783j;
import p1161zl.C41948a;
import p1161zl.C41950c;
import p1161zl.C41951d;
import p1161zl.C41952e;
import p1161zl.C41954g;
import p1161zl.C41955h;
import p664iw.C34979o;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NewRssArticleFragment extends Fragment implements View.OnLongClickListener, View.OnClickListener, InterfaceC26057a, LoadStateFragment.InterfaceC13458a {

    /* renamed from: C0 */
    public static String f80520C0 = "rssChannelItemInfo";

    /* renamed from: Q */
    public static final String f80521Q = "rss";

    /* renamed from: R */
    public static final String f80522R = "webCache";

    /* renamed from: S */
    public static final String f80523S = "jsbridge://";

    /* renamed from: T */
    public static final String f80524T = "NotificationReady";

    /* renamed from: U */
    public static final String f80525U = "CLIENT_WEB_TEXT_FONT";

    /* renamed from: V */
    public static final String f80526V = "CLIENT_OPEN_URL";

    /* renamed from: W */
    public static final int f80527W = 20;

    /* renamed from: X */
    public static final int f80528X = 14;

    /* renamed from: Y */
    public static final String f80529Y = "NewRssArticleFragment";

    /* renamed from: Z */
    public static final int f80530Z = 50;

    /* renamed from: a0 */
    public static String f80531a0 = "curUUID";

    /* renamed from: b0 */
    public static String f80532b0 = "position";

    /* renamed from: c0 */
    public static String f80533c0 = "cataId";

    /* renamed from: A */
    public String f80534A;

    /* renamed from: B */
    public RssChannelItemInfo f80535B;

    /* renamed from: C */
    public C41955h f80536C;

    /* renamed from: D */
    public C41666v f80537D;

    /* renamed from: E */
    public LoadSateCallback f80538E;

    /* renamed from: F */
    public C41658n f80539F;

    /* renamed from: G */
    public View f80540G;

    /* renamed from: H */
    public Activity f80541H;

    /* renamed from: I */
    public Animation f80542I;

    /* renamed from: J */
    public Animation f80543J;

    /* renamed from: L */
    public int f80545L;

    /* renamed from: d */
    public WebView f80550d;

    /* renamed from: e */
    public View f80551e;

    /* renamed from: f */
    public ImageView f80552f;

    /* renamed from: g */
    public ImageView f80553g;

    /* renamed from: h */
    public ImageView f80554h;

    /* renamed from: i */
    public int f80555i;

    /* renamed from: l */
    public ImageView f80558l;

    /* renamed from: m */
    public View f80559m;

    /* renamed from: n */
    public RssNewsDetailInfo f80560n;

    /* renamed from: o */
    public C41952e f80561o;

    /* renamed from: p */
    public C41954g f80562p;

    /* renamed from: q */
    public C41951d f80563q;

    /* renamed from: s */
    public String f80565s;

    /* renamed from: x */
    public OnAddRssSubscriptionListener f80570x;

    /* renamed from: z */
    public int f80572z;

    /* renamed from: j */
    public int f80556j = 2;

    /* renamed from: k */
    public int f80557k = 2;

    /* renamed from: r */
    public C25836a f80564r = C25836a.m105597h();

    /* renamed from: t */
    public boolean f80566t = false;

    /* renamed from: u */
    public boolean f80567u = false;

    /* renamed from: v */
    public boolean f80568v = false;

    /* renamed from: w */
    public boolean f80569w = false;

    /* renamed from: y */
    public boolean f80571y = false;

    /* renamed from: K */
    public boolean f80544K = false;

    /* renamed from: M */
    public int f80546M = 50;

    /* renamed from: N */
    public int f80547N = 200;

    /* renamed from: O */
    public int f80548O = 20;

    /* renamed from: P */
    public Handler f80549P = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class JsBridge {
        public JsBridge() {
        }

        private void executeAddSubscription(String value, final long folderId) {
            final RssChannelInfo rssChannelInfoM86461Y9 = NewRssArticleFragment.this.m86461Y9(value);
            final String strM86447G9 = NewRssArticleFragment.this.m86447G9(value);
            if (rssChannelInfoM86461Y9 == null || strM86447G9 == null) {
                return;
            }
            NewRssArticleFragment.this.f80550d.post(new Runnable() { // from class: com.chaoxing.mobile.rss.ui.NewRssArticleFragment.JsBridge.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C41647c c41647c = new C41647c(NewRssArticleFragment.this.getActivity(), NewRssArticleFragment.this.f80563q);
                    c41647c.mo890t(new C26058b() { // from class: com.chaoxing.mobile.rss.ui.NewRssArticleFragment.JsBridge.2.1
                        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
                        public void onPostExecute(Object obj) {
                            if (NewRssArticleFragment.this.f80570x != null) {
                                OnAddRssSubscriptionListener onAddRssSubscriptionListener = NewRssArticleFragment.this.f80570x;
                                RunnableC218552 runnableC218552 = RunnableC218552.this;
                                onAddRssSubscriptionListener.onAddChannel(rssChannelInfoM86461Y9, strM86447G9, NewRssArticleFragment.this.f80572z, folderId);
                            }
                            NewRssArticleFragment.this.f80571y = true;
                            NewRssArticleFragment.this.m86466da();
                        }
                    });
                    c41647c.m106456f(rssChannelInfoM86461Y9);
                    C26112r.m106749c(NewRssArticleFragment.this.getActivity());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @JavascriptInterface
        public void postNotification(final String name, final String value) {
            NewRssArticleFragment.this.f80549P.post(new Runnable() { // from class: com.chaoxing.mobile.rss.ui.NewRssArticleFragment.JsBridge.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    WebViewerParams webViewerParamsM86449I9;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (NewRssArticleFragment.this.isAdded() && NewRssArticleFragment.this.getActivity() != null && !NewRssArticleFragment.this.getActivity().isFinishing()) {
                        if (name.endsWith("CLIENT_OPEN_URL") && (webViewerParamsM86449I9 = NewRssArticleFragment.this.m86449I9(value)) != null) {
                            Intent intent = new Intent(NewRssArticleFragment.this.getActivity(), (Class<?>) WebAppWebViewer.class);
                            webViewerParamsM86449I9.setLoadType(0);
                            intent.putExtra("webViewerParams", webViewerParamsM86449I9);
                            NewRssArticleFragment.this.getActivity().startActivity(intent);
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
    public interface OnAddRssSubscriptionListener {
        int getOnItemClickPosition();

        void onAddChannel(RssChannelInfo channelInfo, String cataId, int position, long folderId);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface RssImgOnClickListener {
        void onClick(String imgUrl);
    }

    /* renamed from: Q9 */
    private void m86422Q9(String name, String jsonStr) {
        String str = String.format("javascript:jsBridge.trigger('%s', %s)", name, jsonStr);
        WebView webView = this.f80550d;
        if (C0264s.m968a(webView)) {
            NBSWebLoadInstrument.loadUrl((View) webView, str);
        } else {
            webView.loadUrl(str);
        }
    }

    /* renamed from: R9 */
    private void m86423R9(String name, String parmName, String parmValue) {
        m86422Q9(name, String.format("{'%s':'%s'}", parmName, parmValue));
    }

    /* renamed from: S9 */
    private void m86424S9(String name, String parmName1, String parmValue1, String parmName2, String parmValue2) {
        m86422Q9(name, String.format("{'%s':'%s','%s':'%s'}", parmName1, parmValue1, parmName2, parmValue2));
    }

    /* renamed from: G9 */
    public final String m86447G9(String jsonString) {
        if (jsonString == null) {
            return null;
        }
        try {
            return new JSONObject(jsonString).optString("cataid");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: Y9 */
    public final RssChannelInfo m86461Y9(String jsonString) {
        if (jsonString == null) {
            return null;
        }
        RssChannelInfo rssChannelInfo = new RssChannelInfo();
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            rssChannelInfo.setUuid(jSONObject.optString("siteUUID"));
            rssChannelInfo.setChannel(jSONObject.optString(C41948a.e.f152385f));
            rssChannelInfo.setImgUrl(jSONObject.optString("siteLogoURL"));
            rssChannelInfo.setResourceType(jSONObject.optInt("scribeType"));
            this.f80565s = jSONObject.optString("cataid");
            if (rssChannelInfo.getResourceType() == 2) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("npName", rssChannelInfo.getChannel());
                jSONObject2.put(C41948a.c.f152355i, rssChannelInfo.getUuid());
                jSONObject2.put("cover", rssChannelInfo.getImgUrl());
                jSONObject2.put(C41948a.c.f152356j, "");
                rssChannelInfo.setJsonStr(jSONObject2.toString());
                return rssChannelInfo;
            }
            if (rssChannelInfo.getResourceType() == 5) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("channel", rssChannelInfo.getChannel());
                jSONObject3.put("uuid", rssChannelInfo.getUuid());
                jSONObject3.put("imgUrl", rssChannelInfo.getImgUrl());
                jSONObject3.put("cataName", "");
                rssChannelInfo.setJsonStr(jSONObject3.toString());
            }
            return rssChannelInfo;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPreExecute() {
        this.f80566t = false;
        this.f80568v = true;
        this.f80569w = false;
        this.f80559m.setVisibility(8);
        if (this.f80535B != null) {
            m86455O9(this.f80550d, null, "正在载入...");
        }
        this.f80551e.setVisibility(0);
        this.f80551e.bringToFront();
    }

    /* renamed from: D9 */
    public static Bitmap m86420D9(Drawable drawable) {
        return ((BitmapDrawable) drawable).getBitmap();
    }

    /* renamed from: P9 */
    public static NewRssArticleFragment m86421P9(String uuid, int position, RssChannelItemInfo rssChannelItemInfo, String cataId) {
        NewRssArticleFragment newRssArticleFragment = new NewRssArticleFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f80531a0, uuid);
        bundle.putInt(f80532b0, position);
        bundle.putParcelable(f80520C0, rssChannelItemInfo);
        bundle.putString(f80533c0, cataId);
        newRssArticleFragment.setArguments(bundle);
        return newRssArticleFragment;
    }

    @SuppressLint({"JavascriptInterface", "SetJavaScriptEnabled"})
    private void initViews() {
        WebSettings settings = this.f80550d.getSettings();
        settings.setDefaultTextEncodingName("utf-8");
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setSavePassword(false);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        this.f80550d.addJavascriptInterface(new JsBridge(), "androidjsbridge");
        this.f80550d.setWebChromeClient(new WebChromeClient());
        WebView webView = this.f80550d;
        C34979o c34979o = new C34979o() { // from class: com.chaoxing.mobile.rss.ui.NewRssArticleFragment.4
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                int iIndexOf;
                if (url.startsWith("jsbridge://")) {
                    if (url.contains("NotificationReady")) {
                        WebView webView2 = NewRssArticleFragment.this.f80550d;
                        if (C0264s.m968a(webView2)) {
                            NBSWebLoadInstrument.loadUrl((View) webView2, "javascript:jsBridge.setDevice('android')");
                        } else {
                            webView2.loadUrl("javascript:jsBridge.setDevice('android')");
                        }
                        if (NewRssArticleFragment.this.f80571y) {
                            NewRssArticleFragment.this.m86466da();
                        }
                    }
                    return true;
                }
                if (!url.startsWith("imgclick")) {
                    return super.shouldOverrideUrlLoading(view, url);
                }
                if (C33960f.m137136l(NewRssArticleFragment.this.getActivity()) && (iIndexOf = url.indexOf(Constants.COLON_SEPARATOR)) > -1) {
                    String strSubstring = url.substring(iIndexOf + 1, url.length());
                    Intent intent = new Intent(NewRssArticleFragment.this.getActivity(), (Class<?>) RssImageActivity.class);
                    intent.putExtra("imgUrl", strSubstring);
                    NewRssArticleFragment.this.getActivity().startActivity(intent);
                }
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                NewRssArticleFragment.this.m86467ea();
                if (NewRssArticleFragment.this.f80566t && NewRssArticleFragment.this.f80572z == NewRssArticleFragment.this.f80570x.getOnItemClickPosition()) {
                    NewRssArticleFragment.this.f80551e.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.rss.ui.NewRssArticleFragment.4.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            NewRssArticleFragment.this.f80551e.setVisibility(8);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }, 500L);
                }
            }
        };
        if (C0264s.m968a(webView)) {
            NBSWebLoadInstrument.setWebViewClient(webView, c34979o);
        } else {
            webView.setWebViewClient(c34979o);
        }
        this.f80550d.setFocusable(true);
        this.f80550d.setOnLongClickListener(this);
        this.f80553g.setOnClickListener(this);
        this.f80558l.setOnClickListener(this);
        this.f80552f.setOnClickListener(this);
        this.f80554h.setOnClickListener(this);
    }

    /* renamed from: B9 */
    public final void m86443B9() {
        this.f80558l.setImageResource(C8207R.drawable.rss_img_collect);
        C41645a c41645a = new C41645a(this.f80561o, true);
        c41645a.mo890t(new C26058b() { // from class: com.chaoxing.mobile.rss.ui.NewRssArticleFragment.7
            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    NewRssArticleFragment.this.f80558l.setImageResource(C8207R.drawable.rss_img_uncollect);
                } else {
                    C41950c.m169856j(NewRssArticleFragment.this.f80558l.getContext(), System.currentTimeMillis());
                    NewRssArticleFragment.this.m86458V9(true);
                }
            }
        });
        c41645a.m106456f(this.f80560n);
    }

    /* renamed from: C9 */
    public final void m86444C9() {
        this.f80555i = (this.f80557k * this.f80556j) + 14;
    }

    /* renamed from: E9 */
    public final void m86445E9() {
        this.f80558l.setImageResource(C8207R.drawable.rss_img_uncollect);
        C41645a c41645a = new C41645a(this.f80561o, false);
        c41645a.mo890t(new C26058b() { // from class: com.chaoxing.mobile.rss.ui.NewRssArticleFragment.6
            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    NewRssArticleFragment.this.f80558l.setImageResource(C8207R.drawable.rss_img_collect);
                } else {
                    C41950c.m169856j(NewRssArticleFragment.this.f80558l.getContext(), System.currentTimeMillis());
                    NewRssArticleFragment.this.m86458V9(false);
                }
            }
        });
        c41645a.m106456f(this.f80560n);
    }

    /* renamed from: F9 */
    public String[] m86446F9() {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile("<img[^>]*/>").matcher(this.f80560n.getArticle());
        while (matcher.find()) {
            String strGroup = matcher.group();
            int iIndexOf = strGroup.indexOf("src=\"") + 5;
            int iIndexOf2 = strGroup.indexOf("\"", iIndexOf);
            if (iIndexOf2 > iIndexOf && iIndexOf > 0) {
                arrayList.add(strGroup.substring(iIndexOf, iIndexOf2));
            }
        }
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i11 = 0; i11 < size; i11++) {
            strArr[i11] = (String) arrayList.get(i11);
        }
        return strArr;
    }

    /* renamed from: H9 */
    public C41666v m86448H9() {
        if (this.f80536C == null) {
            this.f80536C = C41955h.m169929d(getActivity().getApplicationContext());
        }
        return this.f80536C.m169932c(AccountManager.m97946E().m97969F().getUid());
    }

    /* renamed from: I9 */
    public final WebViewerParams m86449I9(String jsonString) {
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(jSONObject.optString(C37952a.f140201d));
            webViewerParams.setLoadType(jSONObject.optInt("loadType"));
            webViewerParams.setCheckLogin(jSONObject.optInt("checkLogin"));
            webViewerParams.setTitle(jSONObject.optString("title"));
            return webViewerParams;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: K9 */
    public final boolean m86451K9() {
        String str = this.f80534A;
        if (str != null && this.f80563q.m169870e(str, AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid())) {
            return true;
        }
        RssChannelItemInfo rssChannelItemInfo = this.f80535B;
        return (rssChannelItemInfo == null || rssChannelItemInfo.getChnlUuid() == null || this.f80571y || !this.f80563q.m169870e(this.f80535B.getChnlUuid(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid())) ? false : true;
    }

    /* renamed from: L9 */
    public final void m86452L9() {
        m86460X9(this.f80560n.getArticle());
    }

    /* renamed from: N9 */
    public final void m86454N9() {
        RssChannelItemInfo rssChannelItemInfo = this.f80535B;
        if (rssChannelItemInfo == null) {
            String string = getArguments().getString(f80531a0);
            RssChannelItemInfo rssChannelItemInfo2 = new RssChannelItemInfo();
            rssChannelItemInfo2.setId(string);
            rssChannelItemInfo = rssChannelItemInfo2;
        }
        if (rssChannelItemInfo.getId() != null) {
            if (this.f80561o.m169895d(rssChannelItemInfo.getId())) {
                this.f80558l.setImageResource(C8207R.drawable.rss_img_collect);
            } else {
                this.f80558l.setImageResource(C8207R.drawable.rss_img_uncollect);
            }
        }
        C41658n c41658n = this.f80539F;
        if (c41658n != null && !c41658n.m106461l()) {
            this.f80539F.m106455d(true);
        }
        C41658n c41658n2 = new C41658n(getActivity());
        this.f80539F = c41658n2;
        c41658n2.m168744C(this.f80562p);
        this.f80539F.m168742A(this.f80561o);
        this.f80539F.mo890t(this);
        if (rssChannelItemInfo.getVersion() == 0) {
            this.f80539F.m168743B(false);
        }
        this.f80539F.m106456f(rssChannelItemInfo);
    }

    /* renamed from: V9 */
    public final void m86458V9(boolean isFavorite) {
        RssNewsDetailInfo rssNewsDetailInfo = this.f80560n;
        if (rssNewsDetailInfo == null) {
            return;
        }
        rssNewsDetailInfo.setFavorite(isFavorite);
        if (isFavorite) {
            C6518a.m23606k(getActivity(), getActivity().getString(C8207R.string.message_add_to_favorite)).m23623s();
        } else {
            C6518a.m23606k(getActivity(), getActivity().getString(C8207R.string.message_remove_from_favorite)).m23623s();
        }
    }

    /* renamed from: W9 */
    public final String m86459W9(String imgTag) {
        int iIndexOf = imgTag.indexOf("src=\"");
        if (iIndexOf > 0) {
            int i11 = iIndexOf + 5;
            String strSubstring = imgTag.substring(i11, imgTag.indexOf("\"", i11));
            final String strM4695d = C3030c.m4695d(strSubstring);
            if (!C26117w.m106865q(strM4695d) && !new File(strM4695d).exists()) {
                this.f80564r.m105607l(strSubstring, new C41783j() { // from class: com.chaoxing.mobile.rss.ui.NewRssArticleFragment.5
                    @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
                    public void onComplete(String imageUri, View view, Bitmap loadedImage) {
                        if (loadedImage != null) {
                            C26119y.m106935m0(loadedImage, strM4695d);
                        }
                    }
                });
            }
        }
        return imgTag;
    }

    /* renamed from: X9 */
    public final void m86460X9(String data) {
        Matcher matcher = Pattern.compile("<img[^>]*/>").matcher(data);
        while (matcher.find()) {
            m86459W9(matcher.group());
        }
    }

    /* renamed from: Z9 */
    public final void m86462Z9() {
        this.f80550d.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.mobile.rss.ui.NewRssArticleFragment.1
            /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean onTouch(View v11, MotionEvent event) throws Resources.NotFoundException {
                int action = event.getAction();
                if (action == 0) {
                    NewRssArticleFragment.this.f80545L = (int) event.getRawY();
                } else if (action == 2) {
                    int rawY = ((int) event.getRawY()) - NewRssArticleFragment.this.f80545L;
                    if (rawY < 0) {
                        int iAbs = Math.abs(rawY);
                        NewRssArticleFragment newRssArticleFragment = NewRssArticleFragment.this;
                        if (iAbs > newRssArticleFragment.f80547N && newRssArticleFragment.f80550d.getScrollY() > NewRssArticleFragment.this.f80548O) {
                            System.out.println("<<<<<<<<<<<<<<<<<<<<<      &&&&&&&    " + NewRssArticleFragment.this.f80550d.getScrollY());
                            NewRssArticleFragment.this.m86463aa(false);
                        } else if (rawY > 0) {
                            NewRssArticleFragment newRssArticleFragment2 = NewRssArticleFragment.this;
                            if (rawY > newRssArticleFragment2.f80546M && newRssArticleFragment2.f80550d.getScrollY() > NewRssArticleFragment.this.f80548O) {
                                System.out.println(">>>>>>>>>>>>>>>>>>>>      &&&&&&&      " + NewRssArticleFragment.this.f80550d.getScrollY());
                                NewRssArticleFragment.this.m86463aa(true);
                            }
                        }
                    }
                }
                return false;
            }
        });
    }

    /* renamed from: aa */
    public final void m86463aa(boolean isShow) throws Resources.NotFoundException {
        if (this.f80541H == null) {
            this.f80541H = getActivity();
        }
        if (this.f80542I == null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f80541H, C25727R.anim.slide_in_top);
            this.f80542I = animationLoadAnimation;
            animationLoadAnimation.setAnimationListener(new AnimationAnimationListenerC23400a() { // from class: com.chaoxing.mobile.rss.ui.NewRssArticleFragment.2
                @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    NewRssArticleFragment.this.f80540G.setVisibility(0);
                    NewRssArticleFragment.this.f80544K = false;
                }

                @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    NewRssArticleFragment.this.f80544K = true;
                }
            });
        }
        if (this.f80543J == null) {
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f80541H, C6447R.anim.cx_slide_out_top);
            this.f80543J = animationLoadAnimation2;
            animationLoadAnimation2.setAnimationListener(new AnimationAnimationListenerC23400a() { // from class: com.chaoxing.mobile.rss.ui.NewRssArticleFragment.3
                @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    NewRssArticleFragment.this.f80540G.setVisibility(8);
                    NewRssArticleFragment.this.f80550d.setPadding(0, 0, 0, 0);
                    NewRssArticleFragment.this.f80550d.requestLayout();
                    NewRssArticleFragment.this.f80544K = false;
                }

                @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    NewRssArticleFragment.this.f80544K = true;
                }
            });
        }
        if (isShow) {
            if (this.f80540G.getVisibility() != 8 || this.f80544K) {
                return;
            }
            System.out.println("in  animation              &&&&&&&& ");
            this.f80540G.startAnimation(this.f80542I);
            return;
        }
        if (this.f80540G.getVisibility() != 0 || this.f80544K) {
            return;
        }
        System.out.println("out  animation              &&&&&&&& ");
        this.f80540G.startAnimation(this.f80543J);
    }

    /* renamed from: ba */
    public final void m86464ba(InputStream zipStream, String outputDirectory) throws IOException {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(zipStream);
            File file = new File(outputDirectory);
            if (!file.exists()) {
                file.mkdir();
            }
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name != null && name.indexOf("../") < 0) {
                    if (nextEntry.isDirectory()) {
                        new File(outputDirectory + File.separator + name.substring(0, name.length() - 1)).mkdir();
                    } else {
                        File file2 = new File(outputDirectory + File.separator + name);
                        file2.createNewFile();
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i11 = zipInputStream.read(bArr);
                            if (i11 == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i11);
                            }
                        }
                        fileOutputStream.close();
                    }
                    nextEntry = zipInputStream.getNextEntry();
                }
            }
            zipInputStream.close();
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: fa */
    public final void m86468fa() {
        int iM168808a = this.f80537D.m168808a();
        int i11 = this.f80557k;
        if (iM168808a != i11) {
            this.f80537D.m168812e(i11);
            this.f80536C.m169934f(this.f80537D);
        }
    }

    @Override // com.chaoxing.mobile.fragment.LoadStateFragment.InterfaceC13458a
    /* renamed from: l8 */
    public void mo51892l8() {
        if (this.f80568v) {
            return;
        }
        m86454N9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        C41658n c41658n = this.f80539F;
        if (c41658n != null && !c41658n.m106461l()) {
            this.f80539F.m106455d(true);
        }
        super.onDetach();
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPostExecute(Object obj) {
        RssNewsDetailInfo rssNewsDetailInfo = (RssNewsDetailInfo) obj;
        this.f80560n = rssNewsDetailInfo;
        this.f80568v = false;
        if (rssNewsDetailInfo == null) {
            this.f80551e.setVisibility(8);
            this.f80559m.setVisibility(0);
            LoadSateCallback loadSateCallback = this.f80538E;
            if (loadSateCallback != null) {
                loadSateCallback.loadFailed(getString(C8207R.string.retry_load), 0);
                return;
            }
            return;
        }
        this.f80559m.setVisibility(8);
        String str = this.f80565s;
        if (str != null) {
            this.f80560n.setCataId(str);
        }
        if (this.f80560n.isFavorite()) {
            this.f80558l.setImageResource(C8207R.drawable.rss_img_collect);
        } else {
            this.f80558l.setImageResource(C8207R.drawable.rss_img_uncollect);
        }
        String article = this.f80560n.getArticle();
        if (this.f80538E != null && getActivity() != null) {
            this.f80538E.loadSuccess(getChildFragmentManager());
        }
        m86452L9();
        File file = new File(C39258a.m159705g(getContext(), f80521Q, new String[0]).createDirectory(f80522R).getDirectory(), "CXJSBridge.js");
        if (article.contains("https://mc.m.5read.com/CXJSBridge.js") && file.exists()) {
            article = article.replace("https://mc.m.5read.com/CXJSBridge.js", new File(C39258a.m159705g(getContext(), f80521Q, new String[0]).createDirectory(f80522R).getDirectory(), "CXJSBridge.js").getAbsolutePath());
        }
        if (article.contains("/js/jquery/jquery.js") && new File(C39258a.m159705g(getContext(), f80521Q, new String[0]).createDirectory(f80522R).getDirectory(), "jquery.js").exists()) {
            article = article.replace("/js/jquery/jquery.js", new File(C39258a.m159705g(getContext(), f80521Q, new String[0]).createDirectory(f80522R).getDirectory(), "jquery.js").getAbsolutePath());
        }
        this.f80566t = true;
        this.f80569w = true;
        m86455O9(this.f80550d, C26107m.m106674g(this.f80535B.getLink()), article);
        if (this.f80567u) {
            this.f80551e.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.rss.ui.NewRssArticleFragment.8
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    NewRssArticleFragment.this.f80551e.setVisibility(8);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 300L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        View view = this.f80551e;
        if (view != null && isVisibleToUser) {
            this.f80567u = isVisibleToUser;
            if (this.f80566t) {
                view.setVisibility(8);
            }
            int iM168808a = m86448H9().m168808a();
            if (this.f80557k != iM168808a) {
                this.f80557k = iM168808a;
                m86444C9();
                m86467ea();
            }
        }
        super.setUserVisibleHint(isVisibleToUser);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, isVisibleToUser);
    }

    /* renamed from: J9 */
    public String[] m86450J9(String imgUrl) {
        return new String[]{C3030c.m4695d(imgUrl)};
    }

    /* renamed from: M9 */
    public final void m86453M9() {
        C41666v c41666vM86448H9 = m86448H9();
        if (c41666vM86448H9 == null) {
            c41666vM86448H9 = new C41666v();
            c41666vM86448H9.m168812e(2);
            c41666vM86448H9.m168814g(AccountManager.m97946E().m97969F().getUid());
            this.f80536C.m169934f(c41666vM86448H9);
            this.f80557k = 2;
        } else {
            this.f80557k = c41666vM86448H9.m168808a();
        }
        this.f80537D = c41666vM86448H9;
        C6335d.m22919d().mo22909i(f80529Y, "curFontLevel=" + this.f80557k);
        m86444C9();
    }

    /* renamed from: O9 */
    public final void m86455O9(WebView webView, String baseUrl, String content) {
        if (!C0264s.m968a(webView)) {
            webView.loadDataWithBaseURL(baseUrl, content, "text/html", "utf-8", null);
        } else {
            NBSWebLoadInstrument.loadDataWithBaseURL((View) webView, baseUrl, content, "text/html", "utf-8", (String) null);
        }
    }

    /* renamed from: T9 */
    public void m86456T9() {
        boolean zM86451K9 = m86451K9();
        if (zM86451K9) {
            this.f80571y = zM86451K9;
            m86466da();
        }
    }

    /* renamed from: U9 */
    public void m86457U9() {
        if (getActivity() != null && this.f80550d != null) {
            m86453M9();
        }
    }

    /* renamed from: ca */
    public final boolean m86465ca() throws IOException {
        File directory = C39258a.m159705g(getContext(), f80521Q, new String[0]).createDirectory(f80522R).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        File file = new File(directory, "CXJSBridge.js");
        File file2 = new File(directory, "jquery.js");
        if (file2.exists() && file.exists()) {
            return true;
        }
        file2.delete();
        file.delete();
        m86464ba(getResources().openRawResource(C8207R.raw.webcache), directory.getAbsolutePath());
        return false;
    }

    /* renamed from: da */
    public final void m86466da() {
        getActivity();
    }

    /* renamed from: ea */
    public final void m86467ea() {
        if (getActivity() != null && this.f80550d != null) {
            m86423R9(f80525U, "font", "" + this.f80555i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws IOException {
        super.onActivityCreated(savedInstanceState);
        m86465ca();
        this.f80572z = getArguments().getInt("position");
        this.f80561o = C41952e.m169891h(getActivity().getApplicationContext(), AccountManager.m97946E().m97969F().getUid());
        this.f80534A = getArguments().getString(f80531a0);
        this.f80565s = getArguments().getString(f80533c0);
        this.f80562p = C41954g.m169913g(getActivity().getApplicationContext(), this.f80534A);
        this.f80563q = C41951d.m169865o(getActivity());
        this.f80535B = (RssChannelItemInfo) getArguments().getParcelable("rssChannelItemInfo");
        this.f80571y = m86451K9();
        if (this.f80538E == null) {
            this.f80538E = (LoadSateCallback) LoadStateFragment.m51891k9(this, getChildFragmentManager(), C8207R.id.loadStateContainer, 0, 0);
        }
        m86453M9();
        initViews();
        this.f80563q = C41951d.m169865o(getActivity());
        m86454N9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof OnAddRssSubscriptionListener) {
            this.f80570x = (OnAddRssSubscriptionListener) activity;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.rss_read_text) {
            if (!this.f80569w) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (this.f80555i < 20) {
                this.f80557k++;
            } else {
                this.f80557k = 1;
            }
            m86444C9();
            m86468fa();
            m86467ea();
        } else if (id2 == C25727R.id.rss_read_collect) {
            RssNewsDetailInfo rssNewsDetailInfo = this.f80560n;
            if (rssNewsDetailInfo == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else if (rssNewsDetailInfo.isFavorite()) {
                m86445E9();
            } else if (this.f80569w) {
                m86443B9();
            }
        } else if (id2 == C25727R.id.rss_read_back) {
            getActivity().onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.rss_channel_content_scrollview, (ViewGroup) null);
        this.f80550d = (WebView) viewInflate.findViewById(C8207R.id.rss_read_txt);
        this.f80551e = viewInflate.findViewById(C8207R.id.pbRssReadWait);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.top_bar);
        this.f80540G = viewFindViewById;
        ImageView imageView = (ImageView) viewFindViewById.findViewById(C25727R.id.rss_read_text);
        this.f80553g = imageView;
        imageView.setImageResource(C8207R.drawable.rss_img_text);
        ImageView imageView2 = (ImageView) this.f80540G.findViewById(C25727R.id.rss_read_collect);
        this.f80558l = imageView2;
        imageView2.setImageResource(C8207R.drawable.rss_img_uncollect);
        ImageView imageView3 = (ImageView) this.f80540G.findViewById(C25727R.id.rss_read_back);
        this.f80554h = imageView3;
        imageView3.setImageResource(C25727R.drawable.navigation_img_back);
        this.f80554h.setVisibility(0);
        ImageView imageView4 = (ImageView) this.f80540G.findViewById(C25727R.id.rss_read_share);
        this.f80552f = imageView4;
        imageView4.setImageResource(C8207R.drawable.rss_img_share);
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.loadStateContainer);
        this.f80559m = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v11) {
        NBSActionInstrumentation.onLongClickEventEnter(v11);
        NBSActionInstrumentation.onLongClickEventExit();
        return false;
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

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onUpdateProgress(Object obj) {
    }
}
