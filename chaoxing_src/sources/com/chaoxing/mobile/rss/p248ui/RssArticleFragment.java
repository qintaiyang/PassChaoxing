package com.chaoxing.mobile.rss.p248ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.activity.C0264s;
import androidx.fragment.app.Fragment;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fragment.ImagesViewPagerFragment;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssNewsDetailInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p1126yl.C41645a;
import p1126yl.C41658n;
import p1126yl.C41666v;
import p1135yv.C41783j;
import p1161zl.C41950c;
import p1161zl.C41952e;
import p1161zl.C41954g;
import p1161zl.C41955h;
import p664iw.C34979o;
import p774n2.C37850f;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssArticleFragment extends Fragment implements View.OnLongClickListener, View.OnClickListener, InterfaceC26057a {

    /* renamed from: A */
    public static String f80573A = "curUUID";

    /* renamed from: B */
    public static String f80574B = "position";

    /* renamed from: C */
    public static String f80575C = "rssChannelItemInfo";

    /* renamed from: w */
    public static final int f80576w = 14;

    /* renamed from: x */
    public static final int f80577x = 8;

    /* renamed from: y */
    public static final String f80578y = "RssArticleFragment";

    /* renamed from: z */
    public static final int f80579z = 50;

    /* renamed from: d */
    public WebView f80580d;

    /* renamed from: e */
    public View f80581e;

    /* renamed from: f */
    public ImageView f80582f;

    /* renamed from: g */
    public ImageView f80583g;

    /* renamed from: h */
    public ImageView f80584h;

    /* renamed from: i */
    public int f80585i;

    /* renamed from: l */
    public ImageView f80588l;

    /* renamed from: m */
    public RssNewsDetailInfo f80589m;

    /* renamed from: n */
    public C41952e f80590n;

    /* renamed from: o */
    public C41954g f80591o;

    /* renamed from: r */
    public int f80594r;

    /* renamed from: s */
    public RssChannelItemInfo f80595s;

    /* renamed from: t */
    public C41955h f80596t;

    /* renamed from: u */
    public C41666v f80597u;

    /* renamed from: j */
    public int f80586j = 2;

    /* renamed from: k */
    public int f80587k = 1;

    /* renamed from: p */
    public C25836a f80592p = C25836a.m105597h();

    /* renamed from: q */
    public RssImgOnClickListener f80593q = new RssImgOnClickListener() { // from class: com.chaoxing.mobile.rss.ui.RssArticleFragment.1
        @Override // com.chaoxing.mobile.rss.ui.RssArticleFragment.RssImgOnClickListener
        public void onClick(String itemPosition, String imagePosition) {
            Intent intent = new Intent(RssArticleFragment.this.getActivity(), (Class<?>) RssChannelContentImageActivity.class);
            intent.putExtra(ImagesViewPagerFragment.f46256k, RssArticleFragment.this.m86489r9());
            intent.putExtra(ImagesViewPagerFragment.f46255j, Integer.valueOf(imagePosition));
            RssArticleFragment.this.getActivity().startActivityForResult(intent, 200);
        }
    };

    /* renamed from: v */
    public Handler f80598v = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Js2Java {
        private Handler mHandler;

        private Js2Java() {
            this.mHandler = new Handler();
        }

        @JavascriptInterface
        public void openImage(final String itemPosition, final String imagePosition) {
            if (RssArticleFragment.this.f80593q != null) {
                this.mHandler.post(new Runnable() { // from class: com.chaoxing.mobile.rss.ui.RssArticleFragment.Js2Java.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (RssArticleFragment.this.isAdded() && RssArticleFragment.this.getActivity() != null && !RssArticleFragment.this.getActivity().isFinishing()) {
                            RssArticleFragment.this.f80593q.onClick(itemPosition, imagePosition);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        } else {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                });
            }
        }

        @JavascriptInterface
        public void openLink(final String url) {
            this.mHandler.post(new Runnable() { // from class: com.chaoxing.mobile.rss.ui.RssArticleFragment.Js2Java.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (RssArticleFragment.this.isAdded() && RssArticleFragment.this.getActivity() != null && !RssArticleFragment.this.getActivity().isFinishing()) {
                        String str = url;
                        if (C6782k.m24737l(str)) {
                            C6518a.m23606k(RssArticleFragment.this.getActivity(), "原文链接为空，打开失败。").m23623s();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (!C26117w.m106871w(str)) {
                            str = "http://" + str;
                        }
                        Intent intent = new Intent("android.intent.action.VIEW");
                        C6335d.m22919d().mo22909i(RssArticleFragment.f80578y, "@JavascriptInterface openLink" + str);
                        intent.setData(Uri.parse(str));
                        RssArticleFragment.this.startActivity(intent);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface RssImgOnClickListener {
        void onClick(String position, String imagePosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m86469C9(boolean isFavorite) {
        RssNewsDetailInfo rssNewsDetailInfo = this.f80589m;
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

    /* renamed from: D9 */
    private String m86470D9(String imgTag) {
        int iIndexOf = imgTag.indexOf("src=\"");
        if (iIndexOf <= 0) {
            return imgTag;
        }
        int i11 = iIndexOf + 5;
        String strSubstring = imgTag.substring(i11, imgTag.indexOf("\"", i11));
        final String strM4695d = C3030c.m4695d(strSubstring);
        if (C26117w.m106865q(strM4695d)) {
            return imgTag;
        }
        if (!new File(strM4695d).exists()) {
            this.f80592p.m105607l(strSubstring, new C41783j() { // from class: com.chaoxing.mobile.rss.ui.RssArticleFragment.5
                @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
                public void onComplete(String imageUri, View view, Bitmap loadedImage) {
                    if (loadedImage != null) {
                        C26119y.m106935m0(loadedImage, strM4695d);
                    }
                }
            });
            return imgTag;
        }
        return imgTag.replace(strSubstring, "file://" + strM4695d);
    }

    /* renamed from: G9 */
    private void m86472G9() {
        int iM168808a = this.f80597u.m168808a();
        int i11 = this.f80587k;
        if (iM168808a != i11) {
            this.f80597u.m168812e(i11);
            this.f80596t.m169934f(this.f80597u);
        }
    }

    @SuppressLint({"JavascriptInterface"})
    private void initViews() {
        WebSettings settings = this.f80580d.getSettings();
        settings.setDefaultTextEncodingName("utf-8");
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setSavePassword(false);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        this.f80580d.addJavascriptInterface(new Js2Java(), "js2java");
        this.f80580d.setWebChromeClient(new WebChromeClient());
        WebView webView = this.f80580d;
        C34979o c34979o = new C34979o() { // from class: com.chaoxing.mobile.rss.ui.RssArticleFragment.2
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
            }
        };
        if (C0264s.m968a(webView)) {
            NBSWebLoadInstrument.setWebViewClient(webView, c34979o);
        } else {
            webView.setWebViewClient(c34979o);
        }
        this.f80580d.setFocusable(true);
        this.f80580d.setOnLongClickListener(this);
        this.f80583g.setOnClickListener(this);
        this.f80588l.setOnClickListener(this);
        this.f80582f.setOnClickListener(this);
        this.f80584h.setOnClickListener(this);
    }

    /* renamed from: o9 */
    private void m86477o9() {
        this.f80588l.setImageResource(C8207R.drawable.rss_img_collect);
        C41645a c41645a = new C41645a(this.f80590n, true);
        c41645a.mo890t(new C26058b() { // from class: com.chaoxing.mobile.rss.ui.RssArticleFragment.4
            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    RssArticleFragment.this.f80588l.setImageResource(C8207R.drawable.rss_img_uncollect);
                } else {
                    C41950c.m169856j(RssArticleFragment.this.f80588l.getContext(), System.currentTimeMillis());
                    RssArticleFragment.this.m86469C9(true);
                }
            }
        });
        c41645a.m106456f(this.f80589m);
    }

    /* renamed from: p9 */
    private void m86478p9() {
        this.f80585i = (this.f80587k * this.f80586j) + 8;
    }

    /* renamed from: q9 */
    private void m86479q9() {
        this.f80588l.setImageResource(C8207R.drawable.rss_img_uncollect);
        C41645a c41645a = new C41645a(this.f80590n, false);
        c41645a.mo890t(new C26058b() { // from class: com.chaoxing.mobile.rss.ui.RssArticleFragment.3
            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    RssArticleFragment.this.f80588l.setImageResource(C8207R.drawable.rss_img_collect);
                } else {
                    C41950c.m169856j(RssArticleFragment.this.f80588l.getContext(), System.currentTimeMillis());
                    RssArticleFragment.this.m86469C9(false);
                }
            }
        });
        c41645a.m106456f(this.f80589m);
    }

    /* renamed from: w9 */
    private void m86481w9() {
        RssChannelItemInfo rssChannelItemInfo = this.f80595s;
        if (rssChannelItemInfo == null) {
            String string = getArguments().getString(f80573A);
            RssChannelItemInfo rssChannelItemInfo2 = new RssChannelItemInfo();
            rssChannelItemInfo2.setId(string);
            rssChannelItemInfo = rssChannelItemInfo2;
        }
        C41658n c41658n = new C41658n(getActivity());
        c41658n.m168744C(this.f80591o);
        c41658n.m168742A(this.f80590n);
        c41658n.mo890t(this);
        c41658n.m106456f(rssChannelItemInfo);
    }

    /* renamed from: y9 */
    public static RssArticleFragment m86483y9(String uuid, int position, RssChannelItemInfo rssChannelItemInfo) {
        RssArticleFragment rssArticleFragment = new RssArticleFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f80573A, uuid);
        bundle.putInt(f80574B, position);
        bundle.putParcelable(f80575C, rssChannelItemInfo);
        rssArticleFragment.setArguments(bundle);
        return rssArticleFragment;
    }

    /* renamed from: E9 */
    public final String m86486E9(Context context) {
        return "<script language=\"javascript\" type=\"text/javascript\">function setFont(size) {\tvar obj = document.getElementsByTagName('div');\tfor( i = 0; i< obj.length; i++ ){\t\tobj[i].style.fontSize = size;\t}" + C37850f.f139769d + "window.onload=function setFonts() {var obj = document.getElementsByTagName('div');obj[0].style.fontSize = '" + C6514d.m23595d(context, this.f80585i) + "px';" + C37850f.f139769d + "</script>";
    }

    /* renamed from: m9 */
    public final String m86487m9(String data) {
        return data.replace("<img", "<img onload=\"ResizeImage(this);\" ");
    }

    /* renamed from: n9 */
    public final String m86488n9(RssChannelItemInfo itemInfo) {
        if (itemInfo == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<span style=\"padding:3 \"><font size=\"5\"><strong>");
        if (itemInfo.getTitle() != null) {
            sb2.append(itemInfo.getTitle());
        }
        sb2.append("</strong></font>");
        sb2.append("<br />");
        sb2.append("<font size=\"2\" color=\"#666666\">");
        if (itemInfo.getPubDate() != null) {
            sb2.append(itemInfo.getPubDate());
        }
        if (itemInfo.getSource() != null) {
            sb2.append("  " + itemInfo.getSource());
        }
        sb2.append("</font></span>");
        if (!C6782k.m24737l(itemInfo.getSourceUrl())) {
            sb2.append("<span style=\"float:right; background-color:#00A0DE; padding:3 \" >");
            sb2.append("<a onclick=\"window.js2java.openLink('" + itemInfo.getSourceUrl() + "')\"><font size=\"2\" color=\"white\"  >阅读原文</font></a>");
            sb2.append("</span>");
        }
        sb2.append("<hr>");
        return sb2.toString();
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPostExecute(Object obj) {
        String strM86488n9;
        RssNewsDetailInfo rssNewsDetailInfo = (RssNewsDetailInfo) obj;
        this.f80589m = rssNewsDetailInfo;
        String strM86492u9 = "内容加载失败";
        if (rssNewsDetailInfo != null) {
            RssChannelItemInfo rssChannelItemInfo = this.f80595s;
            if (rssChannelItemInfo != null && !C26115u.m106829l(rssChannelItemInfo.getAuthor())) {
                this.f80589m.setAuthor(this.f80595s.getAuthor());
            }
            if (this.f80589m.isFavorite()) {
                this.f80588l.setImageResource(C8207R.drawable.rss_img_collect);
            } else {
                this.f80588l.setImageResource(C8207R.drawable.rss_img_uncollect);
            }
            if (C6782k.m24737l(this.f80589m.getArticle())) {
                strM86488n9 = m86488n9(this.f80595s);
            } else {
                strM86488n9 = m86488n9(this.f80589m);
                strM86492u9 = m86492u9();
            }
        } else {
            strM86488n9 = m86488n9(this.f80595s);
        }
        m86482x9(this.f80580d, strM86488n9, strM86492u9);
        this.f80581e.setVisibility(8);
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPreExecute() {
        RssChannelItemInfo rssChannelItemInfo = this.f80595s;
        if (rssChannelItemInfo != null) {
            m86482x9(this.f80580d, m86488n9(rssChannelItemInfo), "正在载入...");
        }
        this.f80581e.setVisibility(0);
        this.f80581e.bringToFront();
    }

    /* renamed from: r9 */
    public String[] m86489r9() {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile("<img[^>]*/>").matcher(this.f80589m.getArticle());
        while (matcher.find()) {
            String strGroup = matcher.group();
            int iIndexOf = strGroup.indexOf("src=\"") + 5;
            int iIndexOf2 = strGroup.indexOf("\"", iIndexOf);
            if (iIndexOf2 <= iIndexOf || iIndexOf <= 0) {
                arrayList.add("");
            } else {
                arrayList.add(C3030c.m4695d(strGroup.substring(iIndexOf, iIndexOf2)));
            }
        }
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i11 = 0; i11 < size; i11++) {
            strArr[i11] = (String) arrayList.get(i11);
        }
        return strArr;
    }

    /* renamed from: s9 */
    public final String m86490s9(Context context, String title, String content) {
        return "<html><head><style type=\"text/css\">p{text-indent:2em;line-height:1.6;word-break:break-all;}h4{margin-top:5px;margin-bottom:5px;}img{display:block;}</style>" + m86485B9(context) + m86486E9(context) + "</head><body>" + title + "<div>" + content + "</div></body></html>";
    }

    /* renamed from: t9 */
    public C41666v m86491t9() {
        if (this.f80596t == null) {
            this.f80596t = C41955h.m169929d(getActivity().getApplicationContext());
        }
        C41666v c41666vM169932c = this.f80596t.m169932c(AccountManager.m97946E().m97969F().getUid());
        if (c41666vM169932c != null) {
            return c41666vM169932c;
        }
        C41666v c41666v = new C41666v();
        c41666v.m168812e(2);
        c41666v.m168814g(AccountManager.m97946E().m97969F().getUid());
        return c41666v;
    }

    /* renamed from: u9 */
    public final String m86492u9() {
        return m86493z9(m86487m9(this.f80589m.getArticle()), this.f80594r);
    }

    /* renamed from: z9 */
    public final String m86493z9(String data, final int position) {
        String strReplaceAll = Pattern.compile("</?(?!br|/?p|img|a)[^>]*>|&nbsp;").matcher(data).replaceAll("");
        Matcher matcher = Pattern.compile("<img[^>]*/>").matcher(strReplaceAll);
        int i11 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("<a onclick=\"window.js2java.openImage(");
            sb2.append("'" + position + "', '" + i11 + "'");
            sb2.append("); \">");
            sb2.append(m86470D9(strGroup));
            sb2.append("</a>");
            i11++;
            strReplaceAll = strReplaceAll.replace(strGroup, sb2.toString());
        }
        return strReplaceAll;
    }

    /* renamed from: F9 */
    private void m86471F9() {
        int iM23595d = (int) C6514d.m23595d(getActivity(), this.f80585i);
        WebView webView = this.f80580d;
        String str = "javascript:setFont('" + iM23595d + "px')";
        if (!C0264s.m968a(webView)) {
            webView.loadUrl(str);
        } else {
            NBSWebLoadInstrument.loadUrl((View) webView, str);
        }
    }

    /* renamed from: v9 */
    private void m86480v9() {
        C41666v c41666vM86491t9 = m86491t9();
        if (c41666vM86491t9 == null) {
            c41666vM86491t9 = new C41666v();
            c41666vM86491t9.m168812e(2);
            c41666vM86491t9.m168814g(AccountManager.m97946E().m97969F().getUid());
            this.f80596t.m169934f(c41666vM86491t9);
            this.f80587k = 1;
        } else {
            this.f80587k = c41666vM86491t9.m168808a();
        }
        this.f80597u = c41666vM86491t9;
        m86478p9();
    }

    /* renamed from: x9 */
    private void m86482x9(WebView webView, String title, String content) {
        NBSWebLoadInstrument.loadDataWithBaseURL((View) webView, "file://" + C39258a.m159706h(webView.getContext()).getDirectory().getAbsolutePath(), m86490s9(webView.getContext(), title, content), "text/html", "utf-8", (String) null);
    }

    /* renamed from: A9 */
    public void m86484A9() {
        if (getActivity() != null && this.f80580d != null) {
            m86480v9();
            m86471F9();
        }
    }

    /* renamed from: B9 */
    public final String m86485B9(Context context) {
        int iM23593b = (int) C6514d.m23593b(context, C6515e.m23596a(requireActivity()).getWidth());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<script language=\"javascript\" type=\"text/javascript\">");
        sb2.append("function ResizeImage(myimg) {");
        sb2.append("var image = new Image();");
        sb2.append("image.src = myimg.src;");
        sb2.append("var oldwidth;");
        sb2.append("var width=image.width;");
        sb2.append("var height=image.height;");
        sb2.append("var maxwidth=" + iM23593b + ";");
        sb2.append("var minwidth=" + (iM23593b / 3) + ";");
        sb2.append("\tif(width > minwidth){");
        sb2.append("\t\toldwidth = width;");
        sb2.append("\t\twidth = maxwidth;");
        sb2.append("\t\theight = height * maxwidth / oldwidth;");
        sb2.append("\t}");
        sb2.append("\telse {");
        sb2.append("\t\twidth = width * 3;");
        sb2.append("\t\theight = height * 3;");
        sb2.append("\t}");
        sb2.append("myimg.width = width;");
        sb2.append("myimg.height = height;");
        sb2.append(C37850f.f139769d);
        sb2.append("</script>");
        return sb2.toString();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f80594r = getArguments().getInt("position");
        this.f80590n = C41952e.m169891h(getActivity().getApplicationContext(), AccountManager.m97946E().m97969F().getUid());
        this.f80591o = C41954g.m169913g(getActivity().getApplicationContext(), getArguments().getString(f80573A));
        this.f80595s = (RssChannelItemInfo) getArguments().getParcelable("rssChannelItemInfo");
        m86480v9();
        initViews();
        m86481w9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.rss_read_text) {
            if (this.f80585i < 14) {
                this.f80587k++;
            } else {
                this.f80587k = 1;
            }
            m86478p9();
            m86472G9();
            m86471F9();
        } else if (id2 == C25727R.id.rss_read_collect) {
            RssNewsDetailInfo rssNewsDetailInfo = this.f80589m;
            if (rssNewsDetailInfo == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else if (rssNewsDetailInfo.isFavorite()) {
                m86479q9();
            } else {
                m86477o9();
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
        this.f80580d = (WebView) viewInflate.findViewById(C8207R.id.rss_read_txt);
        this.f80581e = viewInflate.findViewById(C8207R.id.pbRssReadWait);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.top_bar);
        ImageView imageView = (ImageView) viewFindViewById.findViewById(C25727R.id.rss_read_text);
        this.f80583g = imageView;
        imageView.setImageResource(C8207R.drawable.rss_img_text);
        ImageView imageView2 = (ImageView) viewFindViewById.findViewById(C25727R.id.rss_read_collect);
        this.f80588l = imageView2;
        imageView2.setImageResource(C8207R.drawable.rss_img_uncollect);
        ImageView imageView3 = (ImageView) viewFindViewById.findViewById(C25727R.id.rss_read_back);
        this.f80584h = imageView3;
        imageView3.setImageResource(C8207R.drawable.rss_img_back);
        this.f80584h.setVisibility(0);
        ImageView imageView4 = (ImageView) viewFindViewById.findViewById(C25727R.id.rss_read_share);
        this.f80582f = imageView4;
        imageView4.setImageResource(C8207R.drawable.rss_img_share);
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

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onUpdateProgress(Object obj) {
    }
}
