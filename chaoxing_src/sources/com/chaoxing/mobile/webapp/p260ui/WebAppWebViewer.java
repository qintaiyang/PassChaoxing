package com.chaoxing.mobile.webapp.p260ui;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.activity.C0264s;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.net.MailTo;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.scan.C6475c;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.android.scan.ScanResult;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.document.Book;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.C23367z;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.AbstractC26089e;
import com.fanzhou.p295ui.SpeechActivity;
import com.fanzhou.p295ui.TitledWebViewer;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p1100xv.C41488a;
import p584ft.C33162v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebAppWebViewer extends TitledWebViewer {

    /* renamed from: A */
    public static final String f86097A = "CLIENT_EXIT_WEBAPP";

    /* renamed from: B */
    public static final String f86098B = "CLIENT_SPEECH_RECOGNIZER";

    /* renamed from: C */
    public static final String f86099C = "CLIENT_BARCODE_SCANNER";

    /* renamed from: D */
    public static final String f86100D = "CLIENT_DOWNLOAD_BOOK";

    /* renamed from: E */
    public static final String f86101E = "CLIENT_CUSTOM_MENU";

    /* renamed from: F */
    public static final String f86102F = "CLIENT_LOGIN_STATUS";

    /* renamed from: G */
    public static final String f86103G = "CLIENT_OPEN_URL";

    /* renamed from: H */
    public static final String f86104H = "CLIENT_FILEINPUTTYPE";

    /* renamed from: I */
    public static final int f86105I = 2;

    /* renamed from: J */
    public static final int f86106J = 3;

    /* renamed from: w */
    public static final String f86107w = "WebAppWebViewer";

    /* renamed from: x */
    public static final String f86108x = "jsbridge://";

    /* renamed from: y */
    public static final String f86109y = "NotificationReady";

    /* renamed from: z */
    public static final String f86110z = "androidjsbridge";

    /* renamed from: m */
    public Button f86111m;

    /* renamed from: n */
    public ImageButton f86112n;

    /* renamed from: o */
    public SharedPreferences f86113o;

    /* renamed from: p */
    public InterfaceC6834g f86114p;

    /* renamed from: q */
    public BookDownloadProvider f86115q;

    /* renamed from: r */
    public Dialog f86116r;

    /* renamed from: s */
    public WebViewerParams f86117s;

    /* renamed from: t */
    public Bitmap f86118t;

    /* renamed from: u */
    public boolean f86119u = false;

    /* renamed from: v */
    public ActivityResultLauncher<ScanOptions> f86120v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class DealNotificationRunnable implements Runnable {
        private String name;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private String value;

        public DealNotificationRunnable(String name, String value) {
            this.name = name;
            this.value = value;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (WebAppWebViewer.this.isFinishing()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                WebAppWebViewer.this.m93612l5(this.name, this.value);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class GetBitmapThrad extends Thread {
        private String url;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                WebAppWebViewer.this.f86118t = NBSBitmapFactoryInstrumentation.decodeStream(new URL(this.url).openStream());
                WebAppWebViewer.this.f86119u = true;
            } catch (MalformedURLException e11) {
                WebAppWebViewer.this.f86119u = true;
                e11.printStackTrace();
            } catch (IOException e12) {
                WebAppWebViewer.this.f86119u = true;
                e12.printStackTrace();
            }
        }

        public GetBitmapThrad(String url) {
            this.url = url;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class JsInterfaceBridge {
        public JsInterfaceBridge() {
        }

        @JavascriptInterface
        public void postNotification(String name, String value) {
            WebAppWebViewer webAppWebViewer = WebAppWebViewer.this;
            webAppWebViewer.runOnUiThread(webAppWebViewer.new DealNotificationRunnable(name, value));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class WebAppClientCallback extends AbstractC26089e {
        public WebAppClientCallback() {
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public boolean onOverridUrlLoading(WebView webView, String url) {
            if (url.startsWith("jsbridge://")) {
                if (url.contains("NotificationReady")) {
                    if (C0264s.m968a(webView)) {
                        NBSWebLoadInstrument.loadUrl((View) webView, "javascript:jsBridge.setDevice('android')");
                    } else {
                        webView.loadUrl("javascript:jsBridge.setDevice('android')");
                    }
                }
                return true;
            }
            if (url.startsWith("tel:")) {
                WebAppWebViewer.this.m93595K5(url);
                return true;
            }
            url.startsWith(MailTo.MAILTO_SCHEME);
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadUrl((View) webView, url);
            } else {
                webView.loadUrl(url);
            }
            return true;
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            WebAppWebViewer.this.f100147j.setVisibility(0);
            C6335d.m22919d().mo22954v(String.format("received error errorCode=%d, decripiton=%s, failingUrl=%s", Integer.valueOf(errorCode), description, failingUrl));
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            if (!C0112b.m563d() && !C0112b.m561b()) {
                handler.cancel();
            } else {
                handler.proceed();
            }
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onPageFinished(WebView view, String url) {
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
        }
    }

    /* renamed from: E5 */
    private void m93592E5(String name, String jsonStr) {
        m106557Q4(String.format("jsBridge.trigger('%s', %s)", name, jsonStr));
    }

    /* renamed from: F5 */
    public final void m93606F5(String name, String parmName, String parmValue) {
        m93592E5(name, String.format("{'%s':'%s'}", parmName, parmValue));
    }

    @Override // com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(WebAppWebViewer.class, this, savedInstanceState, 103);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public void m93595K5(String url) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + url));
        intent.addFlags(268435456);
        startActivity(intent);
    }

    private void init() {
        this.f86120v = registerForActivityResult(new ActivityResultContract<ScanOptions, ScanResult>() { // from class: com.chaoxing.mobile.webapp.ui.WebAppWebViewer.1
            @Override // androidx.activity.result.contract.ActivityResultContract
            @NonNull
            public Intent createIntent(@NonNull Context context, ScanOptions scanOptions) {
                return C6475c.m23582a(context, scanOptions);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // androidx.activity.result.contract.ActivityResultContract
            public ScanResult parseResult(int resultCode, @Nullable Intent intent) {
                if (resultCode == -1) {
                    return (ScanResult) intent.getParcelableExtra("SCAN_RESULT");
                }
                return null;
            }
        }, new ActivityResultCallback<ScanResult>() { // from class: com.chaoxing.mobile.webapp.ui.WebAppWebViewer.2
            @Override // androidx.activity.result.ActivityResultCallback
            public void onActivityResult(ScanResult result) {
                ScanResult.Scan[] scanArr;
                if (result == null || (scanArr = result.scans) == null) {
                    return;
                }
                WebAppWebViewer.this.m93605C5(WebAppWebViewer.f86099C, scanArr[0].content);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m93603q5() {
        Intent intent = new Intent(this, (Class<?>) BookShelf.class);
        intent.setFlags(67108864);
        startActivity(intent);
    }

    /* renamed from: A5 */
    public void m93604A5(String url) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        startActivity(intent);
        overridePendingTransition(C8207R.anim.slide_in_right, R.anim.fade_out);
    }

    /* renamed from: C5 */
    public final void m93605C5(String name, String message) {
        m93606F5(name, "message", message);
    }

    @Override // com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer
    /* renamed from: W4 */
    public void mo65943W4() {
        setContentView(C8207R.layout.titled_webview_gccx);
    }

    @Override // com.fanzhou.p295ui.WebViewer
    /* renamed from: X4 */
    public void mo93609X4() {
        this.f100177c = new GestureDetector(this, new GestureDetectorOnGestureListenerC26105k(this));
    }

    @Override // com.fanzhou.p295ui.WebViewer
    /* renamed from: a5 */
    public void mo93610a5() {
        this.f100178d.m106541k().addJavascriptInterface(new JsInterfaceBridge(), "androidjsbridge");
        this.f100178d.m106525H(new WebAppClientCallback());
    }

    /* renamed from: l5 */
    public void m93612l5(String str, String str2) {
        if (str.equals(f86099C)) {
            m93617v5();
            return;
        }
        if (str.equals(f86098B)) {
            m93618w5();
            return;
        }
        if (str.equals(f86097A)) {
            finish();
            return;
        }
        if (str.equals("CLIENT_OPEN_URL")) {
            m93620y5(str2);
            return;
        }
        if (str.equals(f86100D)) {
            try {
                if (C26117w.m106865q(str2)) {
                    return;
                }
                String strOptString = new JSONObject(str2).optString("tipMessage");
                if (m93615t5(str2)) {
                    if (C26117w.m106865q(strOptString)) {
                        m93593H5(C25727R.string.already_add_to_bookshelf);
                        return;
                    } else {
                        m93594I5(strOptString);
                        return;
                    }
                }
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (str.equals(f86101E)) {
            m93608J5(str2);
            return;
        }
        if (f86102F.equals(str)) {
            m93606F5(f86102F, "status", (AccountManager.m97946E().m98013d0() ? 1 : 0) + "");
            return;
        }
        if (f86104H.equals(str)) {
            try {
                this.f100178d.m106524G(new JSONObject(str2).optString("type"));
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: n5 */
    public final void m93613n5(String url) {
        new GetBitmapThrad(url).start();
    }

    @Override // com.fanzhou.p295ui.WebViewer, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f86115q.mo25042d();
        super.onDestroy();
    }

    /* renamed from: s5 */
    public void m93614s5() {
        this.f86111m.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.webapp.ui.WebAppWebViewer.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                WebAppWebViewer.this.finish();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }

    /* renamed from: u5 */
    public void m93616u5(String str, String str2) {
        Intent intent = new Intent(this, getClass());
        intent.putExtra("title", str2);
        intent.putExtra("url", str);
        intent.putExtra("useClientTool", !TextUtils.isEmpty(str2) ? 1 : 0);
        startActivity(intent);
        overridePendingTransition(C8207R.anim.slide_in_right, R.anim.fade_out);
    }

    /* renamed from: v5 */
    public void m93617v5() {
        this.f86120v.launch(new ScanOptions.C6453b().m23463c(true).m23462b(true).m23461a());
    }

    /* renamed from: w5 */
    public void m93618w5() {
        startActivityForResult(new Intent(this, (Class<?>) SpeechActivity.class), 2);
    }

    /* renamed from: H5 */
    private void m93593H5(int message) {
        Activity parent = getParent();
        if (parent == null) {
            parent = this;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(parent).setTitle(C25727R.string.prompt).setMessage(message).setPositiveButton(C25727R.string.goto_bookshelf, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.ui.WebAppWebViewer.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                WebAppWebViewer.this.m93603q5();
            }
        }).setNegativeButton(C25727R.string.i_know, (DialogInterface.OnClickListener) null).create();
        alertDialogCreate.show();
        C6778g.m24682d().m24683a(alertDialogCreate);
    }

    /* renamed from: I5 */
    private void m93594I5(String message) {
        Activity parent = getParent();
        if (parent == null) {
            parent = this;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(parent).setTitle(C25727R.string.prompt).setMessage(message).setPositiveButton(C25727R.string.goto_bookshelf, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.ui.WebAppWebViewer.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                WebAppWebViewer.this.m93603q5();
            }
        }).setNegativeButton(C25727R.string.i_know, (DialogInterface.OnClickListener) null).create();
        alertDialogCreate.show();
        C6778g.m24682d().m24683a(alertDialogCreate);
    }

    /* renamed from: G5 */
    public final void m93607G5(String name, JSONObject jsonObject) {
        m93592E5(name, jsonObject.toString());
    }

    @Override // com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
    }

    @Override // com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer
    public void injectViews() {
        super.injectViews();
        Button button = (Button) findViewById(C8207R.id.btnBack);
        this.f86111m = button;
        button.setVisibility(0);
        if (getIntent().getIntExtra("useClientTool", 0) == 0) {
            this.f100147j.setVisibility(8);
        } else {
            this.f100147j.setVisibility(0);
        }
        if (getIntent().getBooleanExtra("isShowWebHomeBtn", false)) {
            ImageButton imageButton = (ImageButton) findViewById(C25727R.id.ibtnWebHome);
            this.f86112n = imageButton;
            imageButton.setVisibility(0);
            this.f86112n.setImageResource(C8207R.drawable.ibtn_web_home);
            this.f86112n.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.webapp.ui.WebAppWebViewer.3
                @Override // android.view.View.OnClickListener
                public void onClick(View v11) {
                    NBSActionInstrumentation.onClickEventEnter(v11);
                    WebAppWebViewer.this.f100178d.m106545o();
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }
        m93614s5();
    }

    /* renamed from: j5 */
    public boolean m93611j5() {
        if (AccountManager.m97946E().m98012c0()) {
            Dialog dialog = this.f86116r;
            if (dialog != null && dialog.isShowing()) {
                return false;
            }
            CustomerDialog customerDialogM24862G = new CustomerDialog(this).m24883z(C8207R.string.please_login_msg).m24867L(C8207R.string.yes, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.ui.WebAppWebViewer.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog2, int which) {
                    AccountManager.m97946E().m97988O0();
                }
            }).m24862G(C8207R.string.f26860no, null);
            this.f86116r = customerDialogM24862G;
            customerDialogM24862G.show();
            C6778g.m24682d().m24683a(this.f86116r);
            return false;
        }
        return true;
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri uriFromFile;
        String strM106537g;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 12) {
            ValueCallback<Uri> valueCallbackM106539i = this.f100178d.m106539i();
            if (valueCallbackM106539i != null) {
                if (data != null && resultCode == -1) {
                    uriFromFile = data.getData();
                } else {
                    uriFromFile = null;
                }
                if (uriFromFile == null && data == null && resultCode == -1) {
                    if (this.f100178d.m106537g() == null) {
                        strM106537g = "";
                    } else {
                        strM106537g = this.f100178d.m106537g();
                    }
                    File file = new File(strM106537g);
                    if (file.exists()) {
                        uriFromFile = Uri.fromFile(file);
                        sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriFromFile));
                    }
                }
                C6335d.m22919d().mo22909i(f86107w, "path:" + this.f100178d.m106537g() + ", " + uriFromFile);
                valueCallbackM106539i.onReceiveValue(uriFromFile);
                this.f100178d.m106523F(null);
                return;
            }
            return;
        }
        if (requestCode == 2 && resultCode == -1 && data != null) {
            m93605C5(f86098B, data.getStringExtra("result"));
        }
    }

    @Override // com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.fanzhou.p295ui.TitledWebViewer, com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: t5 */
    public boolean m93615t5(String jsonString) throws NoSuchAlgorithmException {
        Book bookM93677h = C23367z.m93677h(jsonString);
        if (bookM93677h == null) {
            return false;
        }
        bookM93677h.book_source = 4;
        if (bookM93677h.getBookType() != 0) {
            bookM93677h.pdzUrl = bookM93677h.bookProtocol;
        }
        if (TextUtils.isEmpty(bookM93677h.bookProtocol)) {
            return false;
        }
        this.f86115q.m25048m(bookM93677h, this.f86114p, null);
        this.f86115q.m25056u(this, String.valueOf(bookM93677h.ssid), bookM93677h.cover, C33162v.m134752r(this, bookM93677h).getAbsolutePath());
        C26112r.m106717G(this, C41488a.m167902b(bookM93677h.toNameValuePairs()));
        return true;
    }

    /* renamed from: x5 */
    public void m93619x5(WebViewerParams params) {
        if (!TextUtils.isEmpty(params.getUrl())) {
            if (params.getLoadType() == 0) {
                m93621z5(params.getUrl());
            } else if (params.getLoadType() == 1) {
                m93616u5(params.getUrl(), params.getTitle());
            } else if (params.getLoadType() == 2) {
                m93604A5(params.getUrl());
            }
        }
    }

    /* renamed from: y5 */
    public void m93620y5(String jsonString) {
        WebViewerParams webViewerParamsM93678i;
        if (!TextUtils.isEmpty(jsonString) && (webViewerParamsM93678i = C23367z.m93678i(jsonString)) != null) {
            if (webViewerParamsM93678i.getCheckLogin() == 1) {
                if (m93611j5()) {
                    m93619x5(webViewerParamsM93678i);
                    return;
                }
                return;
            }
            m93619x5(webViewerParamsM93678i);
        }
    }

    /* renamed from: z5 */
    public void m93621z5(String url) {
        loadUrl(url);
    }

    /* renamed from: J5 */
    public void m93608J5(String value) {
    }
}
