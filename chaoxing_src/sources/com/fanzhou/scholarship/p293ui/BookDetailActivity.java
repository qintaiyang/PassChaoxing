package com.fanzhou.scholarship.p293ui;

import android.R;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Html;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.bookshelf.C6661n;
import com.chaoxing.bookshelf.dao.BookSync;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.core.util.C6773b;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6843b;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.download.error.FileAlreadyExistException;
import com.chaoxing.pathserver.AbstractHandlerC23484a;
import com.chaoxing.pathserver.PathRequestActivity;
import com.chaoxing.pathserver.PathResponse;
import com.chaoxing.reader.note.C23762d;
import com.fanzhou.C25727R;
import com.fanzhou.document.BookDetailUrlInfo;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.p295ui.TitledWebViewer;
import com.fanzhou.scholarship.document.C25893a;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26113s;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C30836f;
import cw.C32306b;
import cw.C32307c;
import cw.C32308d;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mm.C37784b;
import p010a9.C0112b;
import p1100xv.C41488a;
import p1135yv.InterfaceC41779f;
import p1161zl.C41948a;
import p20.C38876c;
import p556ew.C32910b;
import p584ft.C33162v;
import p899qv.C39328b;
import r40.InterfaceC39432g;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BookDetailActivity extends DefaultFragmentActivity {

    /* renamed from: b */
    public static final int f99059b = 0;

    /* renamed from: c */
    public static final int f99060c = 1;

    /* renamed from: d */
    public static final int f99061d = 2;

    /* renamed from: e */
    public static final int f99062e = 3;

    /* renamed from: f */
    public static final int f99063f = 5;

    /* renamed from: g */
    public static final int f99064g = 4;

    /* renamed from: h */
    public static final int f99065h = 6;

    /* renamed from: i */
    public static final int f99066i = 7;

    /* renamed from: j */
    public static final String f99067j = "com.superlib.bookdetail.downloaded";

    /* renamed from: k */
    public static String f99068k = "type";

    /* renamed from: l */
    public static String f99069l = "searchResultInfo";

    /* renamed from: m */
    public static String f99070m = "bookType";

    /* renamed from: n */
    public static String f99071n = "dxNumberUrl";

    /* renamed from: o */
    public static String f99072o = "d";

    /* renamed from: p */
    public static String f99073p = "language";

    /* renamed from: q */
    public static String f99074q = "bookDetailUrlInfo";

    /* renamed from: r */
    public static String f99075r = "jsonString";

    /* renamed from: a */
    public C38876c f99076a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class BookDetailFragment extends Fragment implements View.OnClickListener {

        /* renamed from: C0 */
        public static final int f99077C0 = 2;

        /* renamed from: c0 */
        public static final int f99078c0 = 1;

        /* renamed from: A */
        public LinearLayout f99079A;

        /* renamed from: B */
        public View f99080B;

        /* renamed from: C */
        public ImageView f99081C;

        /* renamed from: D */
        public ImageView f99082D;

        /* renamed from: E */
        public ImageView f99083E;

        /* renamed from: F */
        public String f99084F;

        /* renamed from: G */
        public List<BookDetailUrlInfo> f99085G;

        /* renamed from: H */
        public String f99086H;

        /* renamed from: I */
        public String f99087I;

        /* renamed from: J */
        public String f99088J;

        /* renamed from: K */
        public HandlerC25908k f99089K;

        /* renamed from: L */
        public BookDetailUrlInfo f99090L;

        /* renamed from: M */
        public int f99091M;

        /* renamed from: O */
        public GestureDetector f99093O;

        /* renamed from: P */
        public SearchResultInfo f99094P;

        /* renamed from: Q */
        public SearchResultInfo f99095Q;

        /* renamed from: R */
        public ProgressDialog f99096R;

        /* renamed from: V */
        public C25836a f99100V;

        /* renamed from: X */
        public C32307c f99102X;

        /* renamed from: Y */
        public Bitmap f99103Y;

        /* renamed from: Z */
        public Context f99104Z;

        /* renamed from: b0 */
        public View f99106b0;

        /* renamed from: d */
        public InterfaceC6834g f99107d;

        /* renamed from: f */
        public SharedPreferences f99109f;

        /* renamed from: g */
        public BookDownloadProvider f99110g;

        /* renamed from: h */
        public C25909l f99111h;

        /* renamed from: j */
        public AbstractHandlerC23484a f99113j;

        /* renamed from: k */
        public String f99114k;

        /* renamed from: l */
        public GestureRelativeLayout f99115l;

        /* renamed from: m */
        public TextView f99116m;

        /* renamed from: n */
        public TextView f99117n;

        /* renamed from: o */
        public TextView f99118o;

        /* renamed from: p */
        public TextView f99119p;

        /* renamed from: q */
        public TextView f99120q;

        /* renamed from: r */
        public ImageView f99121r;

        /* renamed from: s */
        public LinearLayout f99122s;

        /* renamed from: t */
        public LinearLayout f99123t;

        /* renamed from: u */
        public TextView f99124u;

        /* renamed from: v */
        public LinearLayout f99125v;

        /* renamed from: w */
        public LinearLayout f99126w;

        /* renamed from: x */
        public LinearLayout f99127x;

        /* renamed from: y */
        public TextView f99128y;

        /* renamed from: z */
        public TextView f99129z;

        /* renamed from: e */
        public String f99108e = C37784b.m155439e();

        /* renamed from: i */
        public String f99112i = BookDetailFragment.class.getSimpleName();

        /* renamed from: N */
        public boolean f99092N = false;

        /* renamed from: S */
        public boolean f99097S = false;

        /* renamed from: T */
        public String f99098T = null;

        /* renamed from: U */
        public String f99099U = null;

        /* renamed from: W */
        public boolean f99101W = true;

        /* renamed from: a0 */
        public BroadcastReceiver f99105a0 = new C25899b();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.BookDetailActivity$BookDetailFragment$a */
        /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
        public class DialogInterfaceOnClickListenerC25898a implements DialogInterface.OnClickListener {
            public DialogInterfaceOnClickListenerC25898a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                BookDetailFragment.this.m105805J9();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.BookDetailActivity$BookDetailFragment$b */
        /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
        public class C25899b extends BroadcastReceiver {
            public C25899b() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context mContext, Intent intent) {
                String stringExtra = intent.getStringExtra("ssid");
                C6335d.m22919d().mo22907e("wsg", "接受ssid = " + stringExtra);
                if (stringExtra == null || BookDetailFragment.this.f99098T == null || !BookDetailFragment.this.f99098T.equals(stringExtra)) {
                    return;
                }
                BookDetailFragment.this.f99124u.setText("已下载\u3000");
                BookDetailFragment.this.f99123t.setBackgroundResource(C25727R.color.dark_blue);
                BookDetailFragment.this.f99123t.setEnabled(false);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.BookDetailActivity$BookDetailFragment$c */
        /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
        public class HandlerC25900c extends AbstractHandlerC23484a {
            public HandlerC25900c() {
            }

            @Override // com.chaoxing.pathserver.AbstractHandlerC23484a
            public void processPathResponse(String bookProtocol, PathResponse response) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.BookDetailActivity$BookDetailFragment$d */
        /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
        public class C25901d extends GestureDetectorOnGestureListenerC26105k {
            public C25901d(Context context) {
                super(context);
            }

            @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
            /* renamed from: g */
            public void mo43977g() {
                BookDetailFragment.this.requireActivity().finish();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.scholarship.ui.BookDetailActivity$BookDetailFragment$e */
        public class ViewOnClickListenerC25902e implements View.OnClickListener {
            public ViewOnClickListenerC25902e() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                BookDetailFragment.this.getActivity().onBackPressed();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.BookDetailActivity$BookDetailFragment$f */
        public class C25903f implements InterfaceC41779f {

            /* renamed from: a */
            public final /* synthetic */ String f99134a;

            public C25903f(final String val$coverPath) {
                this.f99134a = val$coverPath;
            }

            @Override // p1135yv.InterfaceC41779f
            public void onCancelled(String imageUri, View view) {
                BookDetailFragment.this.f99121r.setBackgroundResource(C25727R.drawable.opds_book_loading_cover);
                BookDetailFragment.this.f99121r.setImageDrawable(null);
            }

            @Override // p1135yv.InterfaceC41779f
            public void onComplete(String imageUri, View view, Bitmap loadedImage) throws Throwable {
                if (loadedImage == null) {
                    BookDetailFragment.this.f99121r.setBackgroundResource(C25727R.drawable.opds_book_loading_cover);
                    BookDetailFragment.this.f99121r.setImageDrawable(null);
                } else {
                    BookDetailFragment.this.f99121r.setImageBitmap(loadedImage);
                    BookDetailFragment.this.f99121r.setBackgroundResource(C25727R.drawable.book_cover_bg);
                    BookDetailFragment.this.f99103Y = loadedImage;
                    C26119y.m106937n0(loadedImage, this.f99134a, 100);
                }
            }

            @Override // p1135yv.InterfaceC41779f
            public void onFailed(String imageUri, View view, LoadingException loadingException) {
                BookDetailFragment.this.f99121r.setBackgroundResource(C25727R.drawable.opds_book_loading_cover);
                BookDetailFragment.this.f99121r.setImageDrawable(null);
            }

            @Override // p1135yv.InterfaceC41779f
            public void onStarted(String imageUri, View view) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.BookDetailActivity$BookDetailFragment$g */
        public class C25904g implements InterfaceC41779f {

            /* renamed from: a */
            public final /* synthetic */ String f99136a;

            public C25904g(final String val$path) {
                this.f99136a = val$path;
            }

            @Override // p1135yv.InterfaceC41779f
            public void onCancelled(String imageUri, View view) {
                BookDetailFragment.this.f99121r.setBackgroundResource(C25727R.drawable.book_loading_cover);
                BookDetailFragment.this.f99121r.setImageDrawable(null);
            }

            @Override // p1135yv.InterfaceC41779f
            public void onComplete(String imageUri, View view, Bitmap loadedImage) throws Throwable {
                if (loadedImage == null) {
                    BookDetailFragment.this.f99121r.setBackgroundResource(C25727R.drawable.book_loading_cover);
                    BookDetailFragment.this.f99121r.setImageDrawable(null);
                } else {
                    BookDetailFragment.this.f99121r.setImageBitmap(loadedImage);
                    BookDetailFragment.this.f99121r.setBackgroundResource(C25727R.drawable.book_cover_bg);
                    BookDetailFragment.this.f99103Y = loadedImage;
                    C26119y.m106937n0(loadedImage, this.f99136a, 100);
                }
            }

            @Override // p1135yv.InterfaceC41779f
            public void onFailed(String imageUri, View view, LoadingException loadingException) {
                BookDetailFragment.this.f99121r.setBackgroundResource(C25727R.drawable.book_loading_cover);
                BookDetailFragment.this.f99121r.setImageDrawable(null);
            }

            @Override // p1135yv.InterfaceC41779f
            public void onStarted(String imageUri, View view) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.BookDetailActivity$BookDetailFragment$h */
        public class C25905h extends Thread {
            public C25905h() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    ArrayList arrayList = new ArrayList();
                    C6335d.m22919d().mo22905d("wsg", "phone's detailUrl = " + BookDetailFragment.this.f99087I);
                    C32910b.m133815o(BookDetailFragment.this.f99087I, arrayList, BookDetailFragment.this.f99095Q);
                    BookDetailFragment.this.f99089K.obtainMessage(0, arrayList).sendToTarget();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.BookDetailActivity$BookDetailFragment$i */
        public class C25906i extends Thread {
            final /* synthetic */ String val$url;

            public C25906i(final String val$url) {
                this.val$url = val$url;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (C32910b.m133800Q(this.val$url) == 1) {
                    BookDetailFragment.this.f99089K.obtainMessage(3, "推荐购买成功").sendToTarget();
                } else {
                    BookDetailFragment.this.f99089K.obtainMessage(3, "推荐购买失败").sendToTarget();
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.scholarship.ui.BookDetailActivity$BookDetailFragment$j */
        public class RunnableC25907j implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC25907j() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6661n.m24289c().m24296i(BookDetailFragment.this.getActivity());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.scholarship.ui.BookDetailActivity$BookDetailFragment$k */
        public class HandlerC25908k extends Handler {
            private static final int COMPLETED_EMAIL = 5;
            private static final int DOWNLOAD_COMPLETED = 4;
            private static final int RECOMMEND_BUY_OK = 3;
            private static final int URL_READY = 0;
            private static final int URL_RESET = 2;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC25908k() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                C25893a c25893a;
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = msg.what;
                if (i11 == 0) {
                    BookDetailFragment.this.m105829B9((List) msg.obj);
                } else if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5 && (c25893a = (C25893a) msg.obj) != null) {
                                if (c25893a.m105746a() != 0) {
                                    BookDetailFragment.this.m105832E9();
                                } else {
                                    C6518a.m23606k(BookDetailFragment.this.getActivity(), c25893a.m105747b()).m23623s();
                                }
                            }
                        } else {
                            C6335d.m22919d().mo22905d("wsg", "onCompleted()");
                            BookDetailFragment.this.f99124u.setText("已下载\u3000");
                        }
                    } else {
                        String str = (String) msg.obj;
                        BookDetailFragment.this.f99096R.dismiss();
                        C6518a.m23606k(BookDetailFragment.this.f99104Z, str).m23623s();
                    }
                } else {
                    BookDetailFragment.this.f99080B.setVisibility(0);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.BookDetailActivity$BookDetailFragment$l */
        public class C25909l extends C6843b {

            /* renamed from: a */
            public Book f99138a;

            public C25909l(Book book) {
                this.f99138a = book;
            }

            @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
            /* renamed from: d */
            public void mo23739d(String id2) {
                BookDetailFragment.this.f99089K.obtainMessage(4).sendToTarget();
            }

            @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
            /* renamed from: j */
            public void mo23745j(String id2, Throwable error) {
                if (error instanceof FileAlreadyExistException) {
                    mo23739d(id2);
                }
            }

            @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
            /* renamed from: e */
            public void mo23740e(String id2) throws IOException {
                C6335d.m22919d().mo22905d("wsg", "onStart()");
                BookDetailFragment.this.m105828A9();
                BookDetailFragment.this.f99124u.setText("正在下载");
                BookDetailFragment.this.f99123t.setEnabled(false);
                BookDetailFragment.this.f99123t.setBackgroundResource(C25727R.color.dark_blue);
            }

            @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
            /* renamed from: f */
            public void mo23741f(String id2) throws IOException {
                super.mo23741f(id2);
                mo23740e(id2);
            }

            @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
            /* renamed from: g */
            public void mo23742g(String id2, long existLength, long totalLength, long speed) {
            }
        }

        /* renamed from: P9 */
        public boolean m105837P9(String url, int pageType, int pageNo) throws NumberFormatException {
            try {
                Uri uri = Uri.parse(url);
                String queryParameter = uri.getQueryParameter("ssid");
                int i11 = Integer.parseInt(uri.getQueryParameter("usestyle"));
                if (C6782k.m24737l(queryParameter)) {
                    return false;
                }
                if (i11 == 2 && this.f99107d.isExist(queryParameter)) {
                    Context parent = ((Activity) this.f99104Z).getParent();
                    if (parent == null) {
                        parent = this.f99104Z;
                    }
                    C6773b.m24663b(parent, "这本书已经存在!");
                    return false;
                }
                try {
                    C6335d.m22919d().mo22910v("zyl", "--------" + url);
                    Intent intent = new Intent();
                    intent.setFlags(1073741824);
                    intent.setClass(this.f99104Z, PathRequestActivity.class);
                    intent.putExtra("bookProtocal", url);
                    String strM131669m = C32307c.m131657h().m131669m();
                    intent.putExtra(C41199a.f149530c, strM131669m);
                    intent.putExtra("uniqueId", this.f99108e);
                    intent.putExtra("page_type", pageType);
                    intent.putExtra("page_no", pageNo);
                    intent.putExtra("extra_user_name", strM131669m);
                    intent.putExtra("extra_cloud_svr", "https://cloud.chaoxing.com/chaoxing_cloud");
                    getActivity().startActivityForResult(intent, 1);
                } catch (ActivityNotFoundException unused) {
                }
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
                return false;
            }
        }

        /* renamed from: G9 */
        private RssFavoriteInfo m105803G9() {
            RssFavoriteInfo rssFavoriteInfo = new RssFavoriteInfo();
            rssFavoriteInfo.setNewsId(this.f99099U);
            if (!this.f99097S) {
                rssFavoriteInfo.setTitle(this.f99094P.getTitle());
                rssFavoriteInfo.setAuthor(this.f99094P.getAuthor());
                rssFavoriteInfo.setPubData(this.f99094P.getYear());
                rssFavoriteInfo.setIsbn(this.f99094P.getIsbn());
                rssFavoriteInfo.setCover(this.f99094P.getCoverUrl());
                rssFavoriteInfo.setAbstracts(this.f99084F);
                rssFavoriteInfo.setDetailUrl(this.f99094P.getDetailUrl());
                rssFavoriteInfo.setArticle(getArguments().getString(BookDetailActivity.f99072o));
                rssFavoriteInfo.setResourceType(11);
                rssFavoriteInfo.setInsertTime((int) System.currentTimeMillis());
            }
            return rssFavoriteInfo;
        }

        /* renamed from: H9 */
        private String m105804H9() {
            String strReplaceAll = this.f99094P.getAuthor().replaceAll("\n|\t", "");
            if (strReplaceAll.contains("作者")) {
                return strReplaceAll;
            }
            return "作者:" + strReplaceAll;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: J9 */
        public void m105805J9() {
            Intent intent = new Intent(getActivity(), (Class<?>) BookShelf.class);
            intent.setFlags(67108864);
            startActivity(intent);
        }

        /* renamed from: M9 */
        private void m105806M9() {
            this.f99115l = (GestureRelativeLayout) this.f99106b0.findViewById(C25727R.id.grlContainer);
            this.f99106b0.findViewById(C25727R.id.tv_left).setOnClickListener(new ViewOnClickListenerC25902e());
            this.f99116m = (TextView) this.f99106b0.findViewById(C25727R.id.tvTitle);
            this.f99121r = (ImageView) this.f99106b0.findViewById(C25727R.id.ivCover);
            this.f99117n = (TextView) this.f99106b0.findViewById(C25727R.id.tvAuthor);
            this.f99118o = (TextView) this.f99106b0.findViewById(C25727R.id.tvData);
            this.f99119p = (TextView) this.f99106b0.findViewById(C25727R.id.tvIsbn);
            this.f99120q = (TextView) this.f99106b0.findViewById(C25727R.id.tvPages);
            this.f99126w = (LinearLayout) this.f99106b0.findViewById(C25727R.id.llCollected);
            this.f99123t = (LinearLayout) this.f99106b0.findViewById(C25727R.id.llDownload);
            this.f99124u = (TextView) this.f99106b0.findViewById(C25727R.id.tvDownload);
            this.f99125v = (LinearLayout) this.f99106b0.findViewById(C25727R.id.llDocument);
            this.f99122s = (LinearLayout) this.f99106b0.findViewById(C25727R.id.llReadImage);
            this.f99127x = (LinearLayout) this.f99106b0.findViewById(C25727R.id.llRecommendBuy);
            this.f99128y = (TextView) this.f99106b0.findViewById(C25727R.id.tvCollected);
            this.f99102X.m131666j();
            if (this.f99102X.m131666j() == 72) {
                this.f99127x.setVisibility(8);
            }
            this.f99129z = (TextView) this.f99106b0.findViewById(C25727R.id.tvContentData);
            this.f99079A = (LinearLayout) this.f99106b0.findViewById(C25727R.id.llContent);
            this.f99080B = this.f99106b0.findViewById(C25727R.id.pbWait);
            View viewFindViewById = this.f99106b0.findViewById(C25727R.id.bottom_bar);
            this.f99082D = (ImageView) viewFindViewById.findViewById(C25727R.id.rss_read_collect);
            this.f99081C = (ImageView) viewFindViewById.findViewById(C25727R.id.rss_read_share);
            ImageView imageView = (ImageView) viewFindViewById.findViewById(C25727R.id.book_review);
            this.f99083E = imageView;
            imageView.setVisibility(8);
        }

        /* renamed from: O9 */
        public static BookDetailFragment m105808O9(Bundle bundle) {
            BookDetailFragment bookDetailFragment = new BookDetailFragment();
            bookDetailFragment.setArguments(bundle);
            return bookDetailFragment;
        }

        /* renamed from: S9 */
        private void m105810S9(boolean favorite) {
            if (favorite) {
                this.f99097S = true;
                this.f99082D.setImageResource(C25727R.drawable.rss_collected);
                Context context = this.f99104Z;
                C6518a.m23606k(context, context.getString(C25727R.string.message_add_to_favorite)).m23623s();
                return;
            }
            this.f99097S = false;
            this.f99082D.setImageResource(C25727R.drawable.rss_uncollected);
            Context context2 = this.f99104Z;
            C6518a.m23606k(context2, context2.getString(C25727R.string.message_remove_from_favorite)).m23623s();
        }

        /* renamed from: U9 */
        private void m105811U9() {
            Context context = this.f99104Z;
            GestureDetector gestureDetector = new GestureDetector(context, new C25901d(context));
            this.f99093O = gestureDetector;
            this.f99115l.setGestureDetector(gestureDetector);
        }

        /* renamed from: X9 */
        private void m105812X9(int message) {
            ((Activity) this.f99104Z).getParent();
            new CustomerDialog(getActivity()).m24883z(message).m24867L(C25727R.string.goto_bookshelf, new DialogInterfaceOnClickListenerC25898a()).m24862G(C25727R.string.i_know, null).show();
        }

        /* renamed from: A9 */
        public final void m105828A9() throws IOException {
            if (C26117w.m106865q(this.f99099U) || C26117w.m106865q(this.f99098T)) {
                return;
            }
            String strM4701j = C3030c.m4701j(this.f99099U);
            File fileM134753s = C33162v.m134753s(getContext(), this.f99098T);
            File file = new File(strM4701j);
            if (!fileM134753s.getParentFile().exists()) {
                fileM134753s.getParentFile().mkdir();
            }
            if (fileM134753s.exists() || !file.exists()) {
                return;
            }
            C23762d.m96128d(file, fileM134753s.getParentFile(), fileM134753s.getName());
        }

        /* renamed from: B9 */
        public final void m105829B9(List<BookDetailUrlInfo> urlInfo) {
            this.f99080B.setVisibility(8);
            m105844x9(urlInfo);
            m105839T9();
            boolean zM131670n = this.f99102X.m131670n(this.f99099U);
            this.f99097S = zM131670n;
            if (zM131670n) {
                this.f99082D.setImageResource(C25727R.drawable.rss_collected);
            } else {
                this.f99082D.setImageResource(C25727R.drawable.rss_uncollected);
            }
            if (this.f99085G.size() > 0) {
                this.f99090L = this.f99085G.get(0);
                m105838R9();
            }
            String str = this.f99084F;
            if (str == null || str.equals("") || this.f99091M == 2) {
                return;
            }
            this.f99079A.setVisibility(0);
            this.f99129z.setText(this.f99084F);
        }

        /* renamed from: C9 */
        public final Book m105830C9(PathResponse resData) {
            Book book = new Book();
            book.title = resData.getBookName();
            book.author = resData.getAuthor();
            book.ssid = resData.getSSId();
            book.publisher = resData.getPublisher();
            book.publishdate = resData.getPublishDate();
            book.pageNum = resData.getPages();
            book.book_source = 2;
            SearchResultInfo searchResultInfo = this.f99094P;
            if (searchResultInfo != null) {
                book.cover = searchResultInfo.getCoverUrl();
                book.subject = this.f99094P.getIntroduce();
            } else {
                SearchResultInfo searchResultInfo2 = this.f99095Q;
                if (searchResultInfo2 != null) {
                    book.cover = searchResultInfo2.getCoverUrl();
                    book.subject = this.f99095Q.getIntroduce();
                }
            }
            if (resData.getMediaType() == null || !resData.getMediaType().equals("book/epubpdg")) {
                book.bookType = 0;
                return book;
            }
            book.bookType = 5;
            return book;
        }

        /* renamed from: E9 */
        public final void m105832E9() {
            new C25905h().start();
        }

        /* renamed from: F9 */
        public String m105833F9(String downUrl) throws UnsupportedEncodingException {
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

        /* renamed from: K9 */
        public void m105835K9() {
            this.f99085G = new ArrayList();
            this.f99095Q = new SearchResultInfo();
            this.f99089K = new HandlerC25908k();
            this.f99090L = new BookDetailUrlInfo();
            this.f99100V = C25836a.m105597h();
            this.f99102X = C32307c.m131657h();
        }

        /* renamed from: L9 */
        public void m105836L9() {
            this.f99122s.setOnClickListener(this);
            this.f99123t.setOnClickListener(this);
            this.f99125v.setOnClickListener(this);
            this.f99126w.setOnClickListener(this);
            this.f99127x.setOnClickListener(this);
            this.f99081C.setOnClickListener(this);
            this.f99083E.setOnClickListener(this);
            this.f99082D.setOnClickListener(this);
        }

        /* renamed from: R9 */
        public final void m105838R9() {
            SearchResultInfo searchResultInfo;
            BookDetailUrlInfo bookDetailUrlInfo = this.f99090L;
            if (bookDetailUrlInfo == null) {
                return;
            }
            if (bookDetailUrlInfo.getEpuburl() == null || this.f99090L.getEpuburl().equals("")) {
                if (this.f99090L.getReadurl() != null && !this.f99090L.getReadurl().equals("")) {
                    this.f99122s.setVisibility(0);
                }
                if (this.f99090L.getDownurl() != null && !this.f99090L.getDownurl().equals("")) {
                    if (C6782k.m24737l(this.f99098T)) {
                        Map<String, String> mapM167906f = C41488a.m167906f(this.f99090L.getDownurl());
                        this.f99098T = mapM167906f.containsKey("ssid") ? mapM167906f.get("ssid") : "";
                    }
                    m105807N9();
                    this.f99123t.setVisibility(0);
                } else if (this.f99090L.getReadurl() == null || this.f99090L.getReadurl().equals("")) {
                    this.f99122s.setVisibility(8);
                    this.f99123t.setVisibility(8);
                }
            } else {
                m105807N9();
                this.f99122s.setVisibility(8);
                this.f99123t.setVisibility(0);
            }
            int i11 = this.f99091M;
            if (i11 == 1) {
                if (this.f99090L.getGcurl() != null && !this.f99090L.getGcurl().equals("")) {
                    this.f99128y.setText("本馆馆藏");
                    this.f99126w.setVisibility(0);
                    this.f99092N = true;
                } else if (this.f99090L.getOthergcurl() != null && !this.f99090L.getOthergcurl().equals("")) {
                    if (this.f99102X.m131666j() == 72) {
                        this.f99126w.setVisibility(8);
                    } else if (C6782k.m24737l(this.f99086H) && (searchResultInfo = this.f99095Q) != null && !C6782k.m24737l(searchResultInfo.getDxid())) {
                        this.f99088J = this.f99095Q.getDxid();
                        this.f99086H = "dxNumber=" + this.f99088J;
                    }
                    this.f99126w.setVisibility(0);
                    this.f99092N = false;
                }
                if (this.f99102X.m131666j() == 72 || C6782k.m24737l(this.f99090L.getRecommendBuyUrl())) {
                    this.f99127x.setVisibility(8);
                } else {
                    this.f99127x.setVisibility(0);
                }
            } else if ((i11 == 0 || i11 == 3 || i11 == 4 || i11 == 5) && this.f99090L.getOthergcurl() != null && !this.f99090L.getOthergcurl().equals("")) {
                if (this.f99102X.m131666j() == 72) {
                    this.f99126w.setVisibility(8);
                } else {
                    this.f99126w.setVisibility(0);
                }
                this.f99092N = false;
            }
            if (!C6782k.m24737l(this.f99090L.getFirsturl()) || this.f99095Q.isHasFirst() || this.f99094P.isHasFirst()) {
                this.f99125v.setVisibility(0);
                m105843Z9(this.f99090L.getFirsturl());
            } else if (this.f99126w.getVisibility() != 0) {
                this.f99126w.setVisibility(8);
            }
            if (this.f99090L.getCommenturl() == null || this.f99090L.getCommenturl().equals("")) {
                this.f99083E.setVisibility(8);
            } else {
                this.f99083E.setVisibility(0);
            }
            this.f99082D.setEnabled(true);
        }

        /* renamed from: T9 */
        public final void m105839T9() {
            if (C26117w.m106865q(this.f99088J)) {
                this.f99088J = this.f99095Q.getDxid();
            }
            if (C26117w.m106865q(this.f99098T)) {
                this.f99098T = this.f99095Q.getSsnum();
            }
            this.f99095Q.getDxid();
            SearchResultInfo searchResultInfo = this.f99094P;
            if (searchResultInfo == null || (C6782k.m24737l(searchResultInfo.getTitle()) && !C6782k.m24737l(this.f99095Q.getTitle()))) {
                this.f99116m.setVisibility(0);
                this.f99116m.setText(this.f99095Q.getTitle());
            }
            SearchResultInfo searchResultInfo2 = this.f99094P;
            if (searchResultInfo2 == null || (C6782k.m24737l(searchResultInfo2.getAuthor()) && !C6782k.m24737l(this.f99095Q.getAuthor()))) {
                this.f99117n.setText("作者:" + this.f99095Q.getAuthor());
                this.f99117n.setVisibility(0);
            }
            SearchResultInfo searchResultInfo3 = this.f99094P;
            if (searchResultInfo3 == null || (C6782k.m24737l(searchResultInfo3.getYear()) && !C6782k.m24737l(this.f99095Q.getYear()))) {
                this.f99118o.setText("出版日期:" + this.f99095Q.getYear());
                this.f99118o.setVisibility(0);
            }
            SearchResultInfo searchResultInfo4 = this.f99094P;
            if (searchResultInfo4 == null || (C6782k.m24737l(searchResultInfo4.getIsbn()) && !C6782k.m24737l(this.f99095Q.getIsbn()))) {
                this.f99119p.setText("ISBN:" + this.f99095Q.getIsbn());
                this.f99119p.setVisibility(0);
            }
            SearchResultInfo searchResultInfo5 = this.f99094P;
            if (searchResultInfo5 == null || (C6782k.m24737l(searchResultInfo5.getPages()) && !C6782k.m24737l(this.f99095Q.getPages()))) {
                this.f99120q.setText("页数:" + this.f99095Q.getPages());
                this.f99120q.setVisibility(0);
            }
            if (this.f99094P == null || (C6782k.m24737l(this.f99084F) && !C6782k.m24737l(this.f99095Q.getIntroduce()))) {
                this.f99084F = this.f99095Q.getIntroduce();
            }
            if (this.f99094P == null || (this.f99098T == null && this.f99095Q != null)) {
                this.f99098T = this.f99095Q.getSsnum();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
        /* renamed from: V9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m105840V9() {
            Bitmap bitmapM105608m;
            if (this.f99094P.getCoverUrl() == null || this.f99094P.getCoverUrl().equals("")) {
                return;
            }
            this.f99121r.setVisibility(0);
            String strM4701j = C3030c.m4701j(this.f99099U);
            if (!C26117w.m106865q(strM4701j)) {
                File file = new File(strM4701j);
                bitmapM105608m = file.exists() ? this.f99100V.m105608m(Uri.fromFile(file).toString()) : null;
            }
            if (bitmapM105608m != null) {
                this.f99121r.setImageBitmap(bitmapM105608m);
                this.f99121r.setBackgroundResource(C25727R.drawable.book_cover_bg);
                this.f99103Y = bitmapM105608m;
            } else {
                this.f99121r.setBackgroundResource(C25727R.drawable.book_loading_cover);
                this.f99121r.setImageDrawable(null);
                this.f99100V.m105607l(this.f99094P.getCoverUrl(), new C25904g(strM4701j));
            }
        }

        /* renamed from: W9 */
        public void m105841W9() {
            Bitmap bitmapM105608m = null;
            if (!C26113s.m106797a(this.f99094P.getCoverUrl())) {
                this.f99121r.setBackgroundResource(C25727R.drawable.opds_book_loading_cover);
                this.f99121r.setImageDrawable(null);
                return;
            }
            String strM4699h = C3030c.m4699h(this.f99099U);
            if (!C26117w.m106865q(strM4699h)) {
                File file = new File(strM4699h);
                if (file.exists()) {
                    bitmapM105608m = this.f99100V.m105608m(Uri.fromFile(file).toString());
                }
            }
            if (bitmapM105608m == null) {
                this.f99100V.m105607l(this.f99094P.getCoverUrl(), new C25903f(strM4699h));
                return;
            }
            this.f99121r.setImageBitmap(bitmapM105608m);
            this.f99121r.setBackgroundResource(C25727R.drawable.book_cover_bg);
            this.f99103Y = bitmapM105608m;
        }

        /* renamed from: Y9 */
        public final void m105842Y9() {
            String recommendBuyUrl = this.f99090L.getRecommendBuyUrl();
            if (this.f99096R == null) {
                this.f99096R = new ProgressDialog(this.f99104Z);
            }
            this.f99096R.setMessage("正在推荐购买…");
            this.f99096R.show();
            C6778g.m24682d().m24683a(this.f99096R);
            new C25906i(recommendBuyUrl).start();
        }

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            if (this.f99105a0 != null) {
                LocalBroadcastManager.getInstance(getActivity()).unregisterReceiver(this.f99105a0);
            }
            C25909l c25909l = this.f99111h;
            if (c25909l != null) {
                this.f99110g.m25059x(String.valueOf(c25909l.f99138a.ssid), this.f99111h);
            }
            BookDownloadProvider bookDownloadProvider = this.f99110g;
            if (bookDownloadProvider != null) {
                bookDownloadProvider.mo25042d();
            }
            super.onDestroy();
        }

        /* renamed from: z9 */
        public void m105846z9() {
            int i11 = this.f99091M;
            if (i11 == 0 || i11 == 3) {
                this.f99088J = getArguments().getString(BookDetailActivity.f99071n);
                String string = getArguments().getString(BookDetailActivity.f99072o);
                if (C6782k.m24737l(this.f99088J)) {
                    this.f99088J = this.f99094P.getDxid();
                }
                if (!C6782k.m24737l(this.f99094P.getDetailUrl())) {
                    this.f99087I = this.f99094P.getDetailUrl();
                    m105832E9();
                    return;
                }
                String str = this.f99088J;
                if (str == null || str.equals("")) {
                    return;
                }
                this.f99086H = "dxNumber=" + this.f99088J;
                String str2 = "&d=" + string;
                boolean z11 = getArguments().getBoolean(BookDetailActivity.f99073p, true);
                this.f99101W = z11;
                if (z11) {
                    this.f99087I = C32308d.f124820m0 + this.f99086H + str2;
                } else {
                    this.f99087I = String.format(C32308d.f124822n0, this.f99088J, string);
                }
                m105832E9();
                return;
            }
            if (i11 == 1 || i11 == 5) {
                BookDetailUrlInfo bookDetailUrlInfo = (BookDetailUrlInfo) getArguments().getParcelable(BookDetailActivity.f99074q);
                this.f99088J = getArguments().getString(BookDetailActivity.f99071n);
                this.f99094P = (SearchResultInfo) getArguments().getParcelable(BookDetailActivity.f99069l);
                this.f99087I = getArguments().getString(C41948a.a.f152335q);
                ArrayList arrayList = new ArrayList();
                arrayList.add(bookDetailUrlInfo);
                m105829B9(arrayList);
                return;
            }
            if (i11 == 4) {
                this.f99088J = getArguments().getString(BookDetailActivity.f99071n);
                String string2 = getArguments().getString(BookDetailActivity.f99072o);
                String str3 = this.f99088J;
                this.f99099U = str3;
                if (str3 == null || str3.equals("")) {
                    return;
                }
                this.f99086H = "dxNumber=" + this.f99088J;
                String str4 = "&d=" + string2;
                boolean z12 = getArguments().getBoolean(BookDetailActivity.f99073p, true);
                this.f99101W = z12;
                if (z12) {
                    this.f99087I = C32308d.f124820m0 + this.f99086H + str4;
                } else {
                    this.f99087I = String.format(C32308d.f124822n0, this.f99088J, string2);
                }
                m105832E9();
                return;
            }
            if (i11 == 2) {
                BookDetailUrlInfo bookDetailUrlInfo2 = (BookDetailUrlInfo) getArguments().getParcelable(BookDetailActivity.f99074q);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bookDetailUrlInfo2);
                this.f99089K.obtainMessage(0, arrayList2).sendToTarget();
                return;
            }
            if (i11 == 6) {
                this.f99087I = getArguments().getString(C41948a.a.f152335q);
                m105832E9();
                return;
            }
            if (i11 == 7) {
                this.f99088J = getArguments().getString(BookDetailActivity.f99071n);
                String string3 = getArguments().getString(BookDetailActivity.f99072o);
                this.f99086H = "dxNumber=" + this.f99088J;
                String str5 = "&d=" + string3;
                boolean z13 = getArguments().getBoolean(BookDetailActivity.f99073p, true);
                this.f99101W = z13;
                if (z13) {
                    this.f99087I = C32308d.f124820m0 + this.f99086H + str5;
                } else {
                    this.f99087I = String.format(C32308d.f124822n0, this.f99088J, string3);
                }
                m105832E9();
            }
        }

        /* renamed from: N9 */
        private void m105807N9() {
            C6335d.m22919d().mo22909i("wsg", "SSID : " + this.f99098T);
            C6335d.m22919d().mo22909i("wsg", "isExist ? " + this.f99107d.isExist(this.f99098T));
            if (!C6782k.m24737l(this.f99098T) && this.f99107d.isExist(this.f99098T)) {
                if (this.f99107d.get(this.f99098T, SqliteShelfDao.BOOK_INFO_MAPPER).getCompleted() == 1) {
                    this.f99124u.setText("已下载\u3000");
                } else {
                    this.f99124u.setText("正在下载");
                }
                this.f99123t.setBackgroundResource(C25727R.color.dark_blue);
                this.f99123t.setEnabled(false);
            }
        }

        /* renamed from: Q9 */
        private boolean m105809Q9(PathResponse resData, String bookProtocol) {
            Book bookM105830C9 = m105830C9(resData);
            bookM105830C9.bookProtocol = bookProtocol;
            String pdzUrl = resData.getPdzUrl();
            if (pdzUrl != null && !C6782k.m24737l(bookM105830C9.ssid)) {
                try {
                    int iLastIndexOf = pdzUrl.lastIndexOf(47);
                    if (iLastIndexOf > -1) {
                        int i11 = iLastIndexOf + 1;
                        pdzUrl = pdzUrl.substring(0, i11) + URLEncoder.encode(pdzUrl.substring(i11), "utf-8");
                    }
                    bookM105830C9.pdzUrl = pdzUrl;
                    bookM105830C9.classify = this.f99109f.getString("classify", null);
                    String strM167905e = C41488a.m167905e(bookProtocol, "coverurl", "");
                    bookM105830C9.cover = strM167905e;
                    C25909l c25909l = new C25909l(bookM105830C9);
                    this.f99111h = c25909l;
                    this.f99110g.m25048m(bookM105830C9, this.f99107d, c25909l);
                    if (!C26117w.m106865q(strM167905e)) {
                        this.f99110g.m25056u(getActivity(), bookM105830C9.ssid, strM167905e, C33162v.m134752r(getContext(), bookM105830C9).getAbsolutePath());
                    }
                    String string = getArguments().getString(BookDetailActivity.f99072o);
                    C32307c c32307c = this.f99102X;
                    c32307c.m131671o(c32307c.m131666j(), this.f99088J, bookM105830C9.getSsid(), string);
                    return true;
                } catch (IOException e11) {
                    C6335d.m22919d().mo22908e(this.f99112i, (String) null, e11);
                }
            }
            return false;
        }

        /* renamed from: D9 */
        public final String m105831D9() {
            String string = getArguments().getString(BookDetailActivity.f99072o);
            if (C6782k.m24737l(string)) {
                Map<String, String> mapM167906f = C41488a.m167906f(this.f99087I);
                if (mapM167906f.containsKey("d")) {
                    return mapM167906f.get("d");
                }
                return "";
            }
            return string;
        }

        /* renamed from: I9 */
        public final String m105834I9() {
            int i11 = !getArguments().getBoolean(BookDetailActivity.f99073p, true) ? 1 : 0;
            StringBuffer stringBuffer = new StringBuffer("shareMediaType=");
            stringBuffer.append("0");
            stringBuffer.append("&dxNumber=");
            stringBuffer.append(this.f99094P.getDxid());
            stringBuffer.append("&d=");
            stringBuffer.append(m105831D9());
            stringBuffer.append("&languageType=");
            stringBuffer.append(i11);
            stringBuffer.append("&source=");
            stringBuffer.append("");
            return stringBuffer.toString();
        }

        /* renamed from: Z9 */
        public final void m105843Z9(String firstUrl) {
            String str;
            if (!C6782k.m24737l(firstUrl)) {
                Map<String, String> mapM167906f = C41488a.m167906f(firstUrl);
                if (mapM167906f.containsKey(C30836f.f118393t)) {
                    str = mapM167906f.get(C30836f.f118393t);
                } else {
                    str = "";
                }
                this.f99114k = str;
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle savedInstanceState) {
            super.onActivityCreated(savedInstanceState);
            m105835K9();
            m105806M9();
            m105845y9();
            m105811U9();
            m105836L9();
            this.f99113j = new HandlerC25900c().setContext(this.f99104Z);
            m105846z9();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(BookDetailActivity.f99067j);
            LocalBroadcastManager.getInstance(getActivity()).registerReceiver(this.f99105a0, intentFilter);
            BookDownloadProvider bookDownloadProvider = new BookDownloadProvider();
            this.f99110g = bookDownloadProvider;
            bookDownloadProvider.m25063c(this.f99104Z);
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int requestCode, int resultCode, Intent data) throws Throwable {
            BookDetailUrlInfo bookDetailUrlInfo;
            int i11;
            super.onActivityResult(requestCode, resultCode, data);
            if (requestCode == 1) {
                if (resultCode != -1) {
                    this.f99113j.sendEmptyMessage(resultCode);
                    return;
                }
                if (resultCode == -1) {
                    int intExtra = data.getIntExtra("usestyle", -1);
                    PathResponse pathResponse = (PathResponse) data.getSerializableExtra("response");
                    String stringExtra = data.getStringExtra("bookProtocal");
                    Book bookM105830C9 = m105830C9(pathResponse);
                    if (intExtra == 1) {
                        C26112r.m106758g0(this.f99104Z, C41488a.m167902b(bookM105830C9.toNameValuePairs()));
                        return;
                    }
                    if (intExtra == 2 && m105809Q9(pathResponse, stringExtra)) {
                        m105812X9(C25727R.string.already_add_to_bookshelf);
                        if (C6660m.m24253m().m24282u(getActivity()) && ((i11 = this.f99091M) == 0 || i11 == 3 || i11 == 6 || i11 == 7)) {
                            BookSync bookSync = new BookSync();
                            bookSync.setUid(C6660m.m24253m().m24277p(getActivity()));
                            bookSync.setSource(2);
                            bookSync.setOperate(1);
                            SearchResultInfo searchResultInfo = this.f99095Q;
                            if (searchResultInfo != null) {
                                bookSync.setKey(searchResultInfo.getSsnum());
                            } else {
                                SearchResultInfo searchResultInfo2 = this.f99094P;
                                if (searchResultInfo2 != null) {
                                    bookSync.setKey(searchResultInfo2.getSsnum());
                                }
                            }
                            bookSync.setContent(this.f99090L.getJson());
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bookSync);
                            C6661n.m24289c().m24297j(getActivity(), arrayList);
                            new Thread(new RunnableC25907j()).start();
                        }
                        C26112r.m106717G(this.f99104Z, C41488a.m167902b(bookM105830C9.toNameValuePairs()));
                        return;
                    }
                    return;
                }
                return;
            }
            if (requestCode == 2 && data != null && !C6782k.m24737l(data.getStringExtra("transferUrl")) && (bookDetailUrlInfo = this.f99090L) != null) {
                bookDetailUrlInfo.setFirsturl(data.getStringExtra("transferUrl"));
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onAttach(Activity activity) {
            super.onAttach(activity);
            this.f99104Z = getActivity();
            this.f99107d = new C6619i(requireContext());
            this.f99109f = requireContext().getSharedPreferences("ssreader", 0);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws NumberFormatException {
            String title;
            Intent intent;
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            String d11 = "";
            if (id2 == C25727R.id.llReadImage) {
                if (this.f99090L.getReadurl() != null && !this.f99090L.getReadurl().equals("") && this.f99090L.getReadurl().startsWith(C39328b.f143049a)) {
                    m105837P9(new String(this.f99090L.getReadurl().replace(C39328b.f143049a, "")), 0, 0);
                    MobclickAgent.onEvent(this.f99104Z, "openBookOnline");
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                C6518a.m23606k(this.f99104Z, "获取阅读地址出错").m23623s();
            } else if (id2 == C25727R.id.llDownload) {
                if (this.f99090L.getEpuburl() != null && !this.f99090L.getEpuburl().equals("")) {
                    if (this.f99090L.getEpuburl().startsWith(C39328b.f143050b)) {
                        String epuburl = this.f99090L.getEpuburl();
                        if (!this.f99090L.getEpuburl().contains("&coverurl=") && this.f99094P.getCoverUrl() != null && !this.f99094P.getCoverUrl().equals("")) {
                            epuburl = this.f99090L.getEpuburl() + "&coverurl=" + this.f99094P.getCoverUrl();
                        }
                        m105837P9(m105833F9(new String(epuburl.replace(C39328b.f143050b, ""))), 0, 0);
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                } else if (this.f99090L.getDownurl().startsWith(C39328b.f143049a)) {
                    m105837P9(m105833F9(new String(this.f99090L.getDownurl().replace(C39328b.f143049a, ""))), 0, 0);
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                C6518a.m23606k(this.f99104Z, "获取下载地址出错").m23623s();
            } else if (id2 == C25727R.id.llDocument) {
                if (C6782k.m24737l(this.f99114k)) {
                    if (!C6782k.m24737l(this.f99094P.getPages())) {
                        this.f99114k = this.f99094P.getPages();
                    } else {
                        this.f99114k = this.f99095Q.getPages();
                    }
                }
                if (C6782k.m24737l(this.f99114k)) {
                    C6518a.m23606k(this.f99104Z, "图书页码获取失败").m23623s();
                } else {
                    Intent intent2 = new Intent(this.f99104Z, (Class<?>) BookDocumentTransfer.class);
                    intent2.putExtra("pageNum", this.f99114k);
                    intent2.putExtra("transferUrl", this.f99090L.getFirsturl());
                    intent2.putExtra(C41948a.a.f152335q, this.f99087I);
                    getActivity().startActivityForResult(intent2, 2);
                }
            } else if (id2 == C25727R.id.llCollected) {
                if (this.f99092N) {
                    if (C32306b.f124759e) {
                        intent = new Intent();
                        intent.setAction(C0112b.m560a() + ".WebAppViewer");
                    } else {
                        intent = new Intent(this.f99104Z, (Class<?>) TitledWebViewer.class);
                    }
                    intent.putExtra("url", this.f99090L.getGcurl());
                    intent.putExtra("title", "本馆馆藏查阅");
                } else {
                    intent = new Intent(this.f99104Z, (Class<?>) BookNationwideCollected.class);
                    intent.putExtra("dxNumber", "dxNumber=" + this.f99099U);
                }
                startActivity(intent);
            } else if (id2 == C25727R.id.llRecommendBuy) {
                m105842Y9();
            } else if (id2 == C25727R.id.book_review) {
                if (this.f99090L.getCommenturl() != null && !this.f99090L.getCommenturl().equals("")) {
                    SearchResultInfo searchResultInfo = this.f99094P;
                    if (searchResultInfo != null) {
                        d11 = searchResultInfo.getTitle();
                    } else {
                        SearchResultInfo searchResultInfo2 = this.f99095Q;
                        if (searchResultInfo2 != null) {
                            d11 = searchResultInfo2.getTitle();
                        }
                    }
                    Intent intent3 = new Intent(this.f99104Z, (Class<?>) BookReviewActivity.class);
                    intent3.putExtra(C41948a.c.f152355i, this.f99088J);
                    intent3.putExtra("commentUrl", this.f99090L.getCommenturl());
                    intent3.putExtra("bookName", d11);
                    startActivity(intent3);
                } else {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            } else if (id2 == C25727R.id.rss_read_collect) {
                if (this.f99097S) {
                    this.f99102X.m131661d(m105803G9());
                    m105810S9(false);
                } else {
                    this.f99102X.m131658a(m105803G9());
                    m105810S9(true);
                }
            } else if (id2 == C25727R.id.tvDiscuss) {
                SearchResultInfo searchResultInfo3 = this.f99094P;
                if (searchResultInfo3 != null) {
                    title = searchResultInfo3.getTitle();
                } else {
                    SearchResultInfo searchResultInfo4 = this.f99095Q;
                    if (searchResultInfo4 == null) {
                        title = "";
                    } else {
                        title = searchResultInfo4.getTitle();
                    }
                }
                SearchResultInfo searchResultInfo5 = this.f99095Q;
                if (searchResultInfo5 != null) {
                    d11 = searchResultInfo5.getD();
                } else {
                    SearchResultInfo searchResultInfo6 = this.f99094P;
                    if (searchResultInfo6 != null) {
                        d11 = searchResultInfo6.getD();
                    }
                }
                C32307c.m131657h().m131663f(this.f99088J, d11, title, ResourceChannelActivity.f99466R);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
            View viewInflate = inflater.inflate(C25727R.layout.book_detail, (ViewGroup) null);
            this.f99106b0 = viewInflate;
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void onHiddenChanged(boolean z11) {
            super.onHiddenChanged(z11);
            FragmentTrackHelper.trackOnHiddenChanged(this, z11);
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
            if (!C6782k.m24737l(this.f99098T) && !this.f99107d.isExist(this.f99098T)) {
                this.f99124u.setText("下\u3000\u3000载");
                this.f99123t.setBackgroundResource(C25727R.color.light_blue);
                this.f99123t.setEnabled(true);
            }
            NBSFragmentSession.fragmentResumeEnd(this);
        }

        @Override // androidx.fragment.app.Fragment
        public void onStart() {
            NBSFragmentSession.fragmentStartBegin(this);
            super.onStart();
            NBSFragmentSession.fragmentStartEnd(this);
        }

        @Override // androidx.fragment.app.Fragment
        public void onStop() {
            super.onStop();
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

        /* renamed from: x9 */
        public final void m105844x9(List<BookDetailUrlInfo> tempList) {
            if (tempList.size() > 0) {
                this.f99085G.addAll(tempList);
                tempList.clear();
            }
        }

        /* renamed from: y9 */
        public void m105845y9() {
            int i11 = getArguments().getInt(BookDetailActivity.f99068k);
            this.f99091M = i11;
            if (!C32306b.f124755a || i11 == 2) {
                this.f99082D.setVisibility(8);
            }
            this.f99082D.setEnabled(false);
            SearchResultInfo searchResultInfo = (SearchResultInfo) getArguments().getParcelable(BookDetailActivity.f99069l);
            this.f99094P = searchResultInfo;
            if (searchResultInfo == null) {
                return;
            }
            C6335d.m22919d().mo22909i(this.f99112i, "searchResultInfo:" + this.f99094P.toString());
            if (this.f99091M != 0) {
                this.f99098T = this.f99094P.getSsnum();
                if (this.f99091M != 2) {
                    this.f99099U = this.f99094P.getDxid();
                } else {
                    this.f99099U = this.f99094P.getSsnum();
                }
            } else {
                this.f99099U = getArguments().getString(BookDetailActivity.f99071n);
            }
            String year = this.f99094P.getYear();
            this.f99116m.setText(this.f99094P.getTitle());
            if (this.f99091M != 2) {
                if (!C6782k.m24737l(this.f99094P.getAuthor())) {
                    this.f99117n.setVisibility(0);
                    this.f99117n.setText("作者:" + this.f99094P.getAuthor());
                } else {
                    this.f99117n.setVisibility(8);
                }
                if (year != null && !year.equals("")) {
                    this.f99118o.setVisibility(0);
                    this.f99118o.setText("出版日期:" + year);
                } else {
                    this.f99118o.setVisibility(8);
                }
                if (this.f99094P.getIsbn() != null && !this.f99094P.getIsbn().equals("")) {
                    this.f99119p.setVisibility(0);
                    this.f99119p.setText("ISBN:" + this.f99094P.getIsbn());
                } else {
                    this.f99119p.setVisibility(8);
                }
                if (!C6782k.m24737l(this.f99094P.getPages())) {
                    this.f99120q.setVisibility(0);
                    this.f99120q.setText("页数:" + this.f99094P.getPages());
                } else {
                    this.f99120q.setVisibility(8);
                }
                this.f99084F = this.f99094P.getIntroduce();
                m105840V9();
                return;
            }
            this.f99117n.setText("\n" + this.f99094P.getTitle());
            if (year != null && !year.equals("")) {
                this.f99118o.setVisibility(0);
                TextView textView = this.f99118o;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("更新时间: ");
                if (year.length() >= 10) {
                    year = year.substring(0, 10);
                }
                sb2.append(year);
                textView.setText(sb2.toString());
            } else {
                this.f99118o.setVisibility(8);
            }
            this.f99119p.setVisibility(0);
            this.f99119p.setText(m105804H9());
            this.f99079A.setVisibility(0);
            if (!C6782k.m24737l(this.f99094P.getIntroduce())) {
                this.f99129z.setText(Html.fromHtml(this.f99094P.getIntroduce()));
            } else {
                this.f99079A.setVisibility(8);
            }
            this.f99080B.setVisibility(8);
            m105841W9();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(-1);
        super.finish();
    }

    /* renamed from: Q4 */
    public static /* synthetic */ void m105802Q4(BookDetailActivity bookDetailActivity, Boolean bool) {
        bookDetailActivity.getClass();
        if (bool.booleanValue()) {
            FragmentManager supportFragmentManager = bookDetailActivity.getSupportFragmentManager();
            if (supportFragmentManager.findFragmentById(R.id.content) == null) {
                BookDetailFragment bookDetailFragment = new BookDetailFragment();
                Bundle bundle = new Bundle();
                bundle.putInt(f99068k, bookDetailActivity.getIntent().getIntExtra(f99068k, 0));
                bundle.putParcelable(f99069l, bookDetailActivity.getIntent().getParcelableExtra(f99069l));
                bundle.putInt(f99070m, bookDetailActivity.getIntent().getIntExtra(f99070m, 1));
                bundle.putString(f99071n, bookDetailActivity.getIntent().getStringExtra(f99071n));
                bundle.putString(f99072o, bookDetailActivity.getIntent().getStringExtra(f99072o));
                bundle.putBoolean(f99073p, bookDetailActivity.getIntent().getBooleanExtra(f99073p, true));
                bundle.putParcelable(f99074q, bookDetailActivity.getIntent().getParcelableExtra(f99074q));
                bundle.putString(f99075r, bookDetailActivity.getIntent().getStringExtra(f99075r));
                bundle.putString(C41948a.a.f152335q, bookDetailActivity.getIntent().getStringExtra(C41948a.a.f152335q));
                bookDetailFragment.setArguments(bundle);
                supportFragmentManager.beginTransaction().add(R.id.content, bookDetailFragment).commit();
                return;
            }
            return;
        }
        C6518a.m23605j(bookDetailActivity, C25727R.string.fz_permission_write_external_storage).m23623s();
        bookDetailActivity.finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws Throwable {
        super.onActivityResult(requestCode, resultCode, data);
        BookDetailFragment bookDetailFragment = (BookDetailFragment) getSupportFragmentManager().findFragmentById(R.id.content);
        if (bookDetailFragment != null) {
            bookDetailFragment.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
        super.onBackPressed();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        if (findViewById(R.id.content) == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            C38876c c38876c = new C38876c(this);
            this.f99076a = c38876c;
            c38876c.m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.fanzhou.scholarship.ui.c
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    BookDetailActivity.m105802Q4(this.f99763a, (Boolean) obj);
                }
            });
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C26112r.m106754e0(this);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        C26112r.m106774o0(this);
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
