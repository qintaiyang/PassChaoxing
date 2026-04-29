package com.chaoxing.pathserver;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.dao.C6827b;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.document.Book;
import com.chaoxing.router.reader.bean.CBookOnline;
import com.chaoxing.router.reader.services.IReaderService;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p584ft.C33161u;
import p622hc.C33620b;
import p622hc.C33621c;
import p895qr.C39317a;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PathRequestActivity extends LoadingActivity {

    /* renamed from: A */
    public static final int f86934A = 3;

    /* renamed from: y */
    public static final String f86935y = "PathRequestActivity";

    /* renamed from: z */
    public static final int f86936z = 1;

    /* renamed from: e */
    public InterfaceC6834g f86939e;

    /* renamed from: f */
    public InterfaceC6831d f86940f;

    /* renamed from: g */
    public C23483b f86941g;

    /* renamed from: h */
    public SharedPreferences f86942h;

    /* renamed from: k */
    public C6827b f86945k;

    /* renamed from: p */
    public long f86950p;

    /* renamed from: t */
    public String f86954t;

    /* renamed from: u */
    public String f86955u;

    /* renamed from: v */
    public TextView f86956v;

    /* renamed from: w */
    public String f86957w;

    /* renamed from: c */
    public AsynPathRequest f86937c = AsynPathRequest.instance();

    /* renamed from: d */
    public C33621c f86938d = C33620b.m135942b();

    /* renamed from: i */
    public boolean f86943i = false;

    /* renamed from: j */
    public boolean f86944j = false;

    /* renamed from: l */
    public String f86946l = null;

    /* renamed from: m */
    public int f86947m = 0;

    /* renamed from: n */
    public int f86948n = 0;

    /* renamed from: o */
    public int f86949o = -1;

    /* renamed from: q */
    public boolean f86951q = false;

    /* renamed from: r */
    public boolean f86952r = false;

    /* renamed from: s */
    public boolean f86953s = false;

    /* renamed from: x */
    public final Handler f86958x = new HandlerC23482a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.pathserver.PathRequestActivity$a */
    public class HandlerC23482a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC23482a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 300) {
                C6518a.m23606k(PathRequestActivity.this, (String) msg.obj).m23623s();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pathserver.PathRequestActivity$b */
    public class C23483b {

        /* renamed from: a */
        public AbstractHandlerC23484a f86959a;

        /* renamed from: b */
        public int f86960b = 0;

        /* renamed from: c */
        public int f86961c = -1;

        /* renamed from: d */
        public int f86962d = -1;

        /* renamed from: e */
        public PathResponse f86963e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.pathserver.PathRequestActivity$b$a */
        public class a extends AbstractHandlerC23484a {
            final /* synthetic */ PathRequestActivity val$this$0;

            public a(final PathRequestActivity val$this$0) {
                this.val$this$0 = val$this$0;
            }

            @Override // com.chaoxing.pathserver.AbstractHandlerC23484a
            public void onException(int errorCode, PathResponse response) {
                String string = (response == null || TextUtils.isEmpty(response.getErrorMsg())) ? errorCode == 500 ? PathRequestActivity.this.getString(C25727R.string.pathserver_http_error_500) : errorCode == 900 ? PathRequestActivity.this.getString(C25727R.string.pathserver_http_error_connect) : PathRequestActivity.this.getString(C25727R.string.pathserver_http_error_400) : response.getErrorMsg();
                Message messageObtainMessage = PathRequestActivity.this.f86958x.obtainMessage();
                messageObtainMessage.what = 300;
                messageObtainMessage.obj = string;
                PathRequestActivity.this.f86958x.sendMessage(messageObtainMessage);
                C23483b.this.f86961c = errorCode;
            }

            @Override // com.chaoxing.pathserver.AbstractHandlerC23484a
            public void processPathResponse(String bookProtocol, PathResponse response) {
                if (PathRequestActivity.this.f86953s) {
                    return;
                }
                C6335d.m22919d().mo22910v(PathRequestActivity.f86935y, "BookProtocolHelper AsynPathRequestHelper proccesPathResponse  usestyle " + C23483b.this.f86960b + "  bookProtocol " + bookProtocol);
                C23483b c23483b = C23483b.this;
                int i11 = c23483b.f86960b;
                if (i11 == 1) {
                    c23483b.m94268g(1);
                    PathRequestActivity.this.m94261e5(bookProtocol, response);
                } else if (i11 == 2) {
                    c23483b.m94268g(2);
                }
                C23483b.this.m94266e(response);
            }
        }

        /* renamed from: d */
        public boolean m94265d(String url) {
            try {
                Uri uri = Uri.parse(url);
                String queryParameter = uri.getQueryParameter("ssid");
                this.f86960b = Integer.parseInt(uri.getQueryParameter("usestyle"));
                if (queryParameter == null) {
                    return false;
                }
                if (!PathRequestActivity.this.f86938d.isReady()) {
                    PathRequestActivity.this.f86938d.m135938f(PathRequestActivity.this);
                    PathRequestActivity.this.f86938d.m135936d();
                }
                C6335d.m22919d().mo22910v(PathRequestActivity.f86935y, "penbook pathRequestHelper.blockRequest(url)");
                try {
                    this.f86959a.blockRequest(url);
                    return true;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return false;
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                return false;
            }
        }

        public C23483b() {
            this.f86959a = new a(PathRequestActivity.this).setContext(PathRequestActivity.this).setPathClient(PathRequestActivity.this.f86937c).setAlert(false);
        }

        /* renamed from: a */
        public PathResponse m94262a() {
            return this.f86963e;
        }

        /* renamed from: b */
        public int m94263b() {
            return this.f86961c;
        }

        /* renamed from: c */
        public int m94264c() {
            return this.f86962d;
        }

        /* renamed from: e */
        public void m94266e(PathResponse response) {
            this.f86963e = response;
        }

        /* renamed from: f */
        public void m94267f(int result) {
            this.f86961c = result;
        }

        /* renamed from: g */
        public void m94268g(int useStyle) {
            this.f86962d = useStyle;
        }
    }

    @Override // com.chaoxing.pathserver.LoadingActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f86953s = true;
        finish();
    }

    /* renamed from: e5 */
    public final void m94261e5(String bookUrl, PathResponse resData) {
        Book book = new Book();
        String sSId = resData.getSSId();
        book.ssid = sSId;
        book.bookType = 0;
        if (!this.f86940f.exist(sSId)) {
            book.title = resData.getBookName();
            book.author = resData.getAuthor();
            book.publisher = resData.getPublisher();
            book.publishdate = resData.getPublishDate();
            book.pageNum = resData.getPages();
            book.book_source = 2;
            this.f86940f.insertIfNotExist(book);
        }
        book.fromType = 1;
        book.extInfo = bookUrl;
        book.bookProtocol = bookUrl;
        int pages = this.f86948n;
        if (pages <= 0) {
            pages = resData.getPages();
        }
        this.f86948n = pages;
        if (this.f86951q) {
            int i11 = pages + (-5) > 0 ? pages - 5 : 1;
            resData.setStartPage(i11);
            resData.setPages(i11 + 10);
        }
        if (this.f86952r) {
            resData.setStartPage(this.f86949o);
            resData.setPages(this.f86948n);
        }
        getWindow().getDecorView().getWindowVisibleDisplayFrame(new Rect());
        CBookOnline cBookOnlineM134729R = C33161u.m134729R(resData);
        cBookOnlineM134729R.setReadChapter(this.f86951q);
        cBookOnlineM134729R.setCourseChapterBook(this.f86952r);
        cBookOnlineM134729R.setExtraUserName(this.f86954t);
        cBookOnlineM134729R.setExtraPageType(this.f86947m);
        cBookOnlineM134729R.setExtraPageNo(this.f86948n);
        cBookOnlineM134729R.setSource(1);
        cBookOnlineM134729R.setAnalysisExt(this.f86957w);
        cBookOnlineM134729R.setFlippingTime(this.f86950p);
        if (this.f86952r) {
            cBookOnlineM134729R.setReadFrom(1);
        }
        ((IReaderService) C39317a.m160032a(IReaderService.class)).startPdgOnline(this, cBookOnlineM134729R);
    }

    @Override // com.chaoxing.pathserver.LoadingActivity
    /* renamed from: U4 */
    public int mo65939U4(Intent response) throws UnsupportedEncodingException {
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("bookProtocal");
        this.f86943i = intent.getBooleanExtra("fromJCXT", false);
        this.f86946l = intent.getStringExtra("title");
        this.f86947m = intent.getIntExtra("page_type", 0);
        this.f86948n = intent.getIntExtra("page_no", 0);
        this.f86949o = intent.getIntExtra("startPage", -1);
        this.f86950p = intent.getLongExtra("flippingTime", 0L);
        this.f86951q = intent.getBooleanExtra("readChapter", false);
        this.f86952r = intent.getBooleanExtra("courseChapterBook", false);
        String stringExtra2 = intent.getStringExtra(C41199a.f149530c);
        intent.getStringExtra("uniqueId");
        String stringExtra3 = intent.getStringExtra("extra_user_name");
        this.f86954t = stringExtra3;
        if (stringExtra3 != null) {
            try {
                String strEncode = URLEncoder.encode(stringExtra3, "utf-8");
                this.f86954t = strEncode;
                this.f86954t = strEncode.replace("+", "%20");
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
        this.f86955u = intent.getStringExtra("extra_cloud_svr");
        this.f86944j = intent.getBooleanExtra("disableOnlineLibrary", false);
        this.f86957w = intent.getStringExtra("statisticExt");
        this.f86937c.setUserName(stringExtra2);
        int iM24278q = C6660m.m24253m().m24278q();
        this.f86937c.setUniqueId(iM24278q + "");
        try {
            this.f86941g.m94265d(stringExtra);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        if (this.f86953s) {
            return 0;
        }
        int iM94264c = this.f86941g.m94264c();
        PathResponse pathResponseM94262a = this.f86941g.m94262a();
        response.putExtra("usestyle", iM94264c);
        response.putExtra("response", pathResponseM94262a);
        response.putExtra("bookProtocal", stringExtra);
        return this.f86941g.m94263b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.pathserver.LoadingActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f86939e = new C6619i(this);
        this.f86940f = new SqliteBookDao(this);
        this.f86942h = getSharedPreferences("ssreader", 0);
        this.f86941g = new C23483b();
        this.f86945k = new C6827b(this);
        if (this.f86938d == null) {
            C6335d.m22919d().mo22910v(f86935y, "clientProvider null");
        }
        this.f86937c.setClient(this.f86938d);
        TextView textView = (TextView) findViewById(C25727R.id.tvLoading);
        this.f86956v = textView;
        textView.setText(C25727R.string.loading_book);
        this.f86956v.setTextColor(getResources().getColor(C25727R.color.white));
        m94254T4();
        NBSAppInstrumentation.activityCreateEndIns();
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
        this.f86938d.m135938f(this);
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        this.f86953s = true;
        this.f86938d.m135939g();
    }
}
