package com.fanzhou.bookstore.p292ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.Html;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.bookshelf.C6661n;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.bookshelf.imports.C6649g;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6843b;
import com.chaoxing.download.C6857d;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.download.error.FileAlreadyExistException;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.BookInfo;
import com.fanzhou.bookstore.document.OpdsLoginInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.C26062f;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26113s;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import junit.framework.C35212b;
import mm.C37784b;
import org.apache.http.NameValuePair;
import org.json.JSONObject;
import p1000uv.C40581i;
import p1100xv.C41488a;
import p1135yv.C41778e;
import p1135yv.C41783j;
import p1161zl.C41948a;
import p501d1.InterfaceC32369r;
import p584ft.AbstractC33148h;
import p584ft.C33161u;
import p584ft.C33162v;
import sv.C40100d;
import tv.C40382f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OpdsBookDetailActivity extends DefaultFragmentActivity {

    /* renamed from: a */
    public static final int f98526a = 2;

    /* renamed from: b */
    public static final int f98527b = 4;

    /* renamed from: c */
    public static final String f98528c = "com.superlib.opdsbookdetail.downloaded";

    /* renamed from: d */
    public static final int f98529d = 50;

    /* renamed from: e */
    public static String f98530e = "bookInfo";

    /* renamed from: f */
    public static String f98531f = "dxNumber";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class OpdsBookDetailFragment extends Fragment implements View.OnClickListener {

        /* renamed from: W */
        public static final int f98532W = 0;

        /* renamed from: A */
        public String f98533A;

        /* renamed from: B */
        public int f98534B;

        /* renamed from: C */
        public HandlerC25759k f98535C;

        /* renamed from: D */
        public GestureDetector f98536D;

        /* renamed from: E */
        public BookInfo f98537E;

        /* renamed from: F */
        public ProgressDialog f98538F;

        /* renamed from: G */
        public String f98539G;

        /* renamed from: H */
        public String f98540H;

        /* renamed from: I */
        public C40382f f98541I;

        /* renamed from: J */
        public C26062f f98542J;

        /* renamed from: K */
        public C40100d f98543K;

        /* renamed from: N */
        public BookDownloadProvider f98546N;

        /* renamed from: O */
        public C25760l f98547O;

        /* renamed from: P */
        public Context f98548P;

        /* renamed from: Q */
        public String f98549Q;

        /* renamed from: R */
        public View f98550R;

        /* renamed from: S */
        public View f98551S;

        /* renamed from: T */
        public TextView f98552T;

        /* renamed from: V */
        public View f98554V;

        /* renamed from: d */
        public InterfaceC6834g f98555d;

        /* renamed from: e */
        public InterfaceC6831d f98556e;

        /* renamed from: g */
        public SharedPreferences f98558g;

        /* renamed from: h */
        public List<NameValuePair> f98559h;

        /* renamed from: i */
        public String f98560i;

        /* renamed from: j */
        public GestureRelativeLayout f98561j;

        /* renamed from: k */
        public TextView f98562k;

        /* renamed from: l */
        public TextView f98563l;

        /* renamed from: m */
        public TextView f98564m;

        /* renamed from: n */
        public TextView f98565n;

        /* renamed from: o */
        public TextView f98566o;

        /* renamed from: p */
        public TextView f98567p;

        /* renamed from: q */
        public ImageView f98568q;

        /* renamed from: r */
        public Button f98569r;

        /* renamed from: s */
        public Button f98570s;

        /* renamed from: t */
        public Button f98571t;

        /* renamed from: u */
        public TextView f98572u;

        /* renamed from: v */
        public LinearLayout f98573v;

        /* renamed from: w */
        public RelativeLayout f98574w;

        /* renamed from: x */
        public RelativeLayout f98575x;

        /* renamed from: y */
        public View f98576y;

        /* renamed from: z */
        public ImageView f98577z;

        /* renamed from: f */
        public String f98557f = C37784b.m155439e();

        /* renamed from: L */
        public C25836a f98544L = C25836a.m105597h();

        /* renamed from: M */
        public boolean f98545M = true;

        /* renamed from: U */
        public BroadcastReceiver f98553U = new C25750b();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$a */
        public class RunnableC25749a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC25749a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                OpdsBookDetailFragment.this.f98538F.dismiss();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$b */
        public class C25750b extends BroadcastReceiver {
            public C25750b() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context mContext, Intent intent) {
                String stringExtra = intent.getStringExtra("ssid");
                if (stringExtra == null || !stringExtra.equals(OpdsBookDetailFragment.this.f98539G)) {
                    return;
                }
                OpdsBookDetailFragment.this.f98569r.setVisibility(4);
                OpdsBookDetailFragment.this.f98570s.setVisibility(0);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$c */
        public class RunnableC25751c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$c$a */
            public class a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    OpdsBookDetailFragment.this.f98550R.setVisibility(8);
                    if (OpdsBookDetailFragment.this.f98537E != null) {
                        OpdsBookDetailFragment.this.m105228E9();
                    } else {
                        OpdsBookDetailFragment.this.f98551S.setVisibility(0);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public RunnableC25751c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                HandlerC25759k handlerC25759k;
                a aVar;
                JSONObject jSONObjectOptJSONObject;
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    try {
                        String strM106675h = C26107m.m106675h("https://mc.m.5read.com/apis/bookrack/epubBookDetail.jspx?dxid=" + OpdsBookDetailFragment.this.f98549Q);
                        if (!C26117w.m106865q(strM106675h)) {
                            JSONObject jSONObject = new JSONObject(strM106675h);
                            if (jSONObject.optInt("result") == 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("msg")) != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("author");
                                String strOptString2 = jSONObjectOptJSONObject.optString("bookCover");
                                String strOptString3 = jSONObjectOptJSONObject.optString("downloadUrl");
                                String strOptString4 = jSONObjectOptJSONObject.optString("category");
                                String strOptString5 = jSONObjectOptJSONObject.optString(C41948a.c.f152355i);
                                String strM106658d = C26104j.m106658d(OpdsBookDetailFragment.this.f98537E.getBookPath());
                                String strOptString6 = jSONObjectOptJSONObject.optString(C40581i.f148042z);
                                String strOptString7 = jSONObjectOptJSONObject.optString("owner");
                                jSONObjectOptJSONObject.optString("source");
                                String strOptString8 = jSONObjectOptJSONObject.optString("summary");
                                String strOptString9 = jSONObjectOptJSONObject.optString("title");
                                String strOptString10 = jSONObjectOptJSONObject.optString("fileType");
                                OpdsBookDetailFragment.this.f98537E = new BookInfo();
                                OpdsBookDetailFragment.this.f98537E.setIssued(strOptString6);
                                OpdsBookDetailFragment.this.f98537E.setBookPath(strOptString3);
                                OpdsBookDetailFragment.this.f98537E.setSummary(strOptString8);
                                OpdsBookDetailFragment.this.f98537E.setDxid(strOptString5);
                                OpdsBookDetailFragment.this.f98537E.setSsnum(strM106658d);
                                OpdsBookDetailFragment.this.f98537E.setCategory(strOptString4);
                                OpdsBookDetailFragment.this.f98537E.setAuthor(strOptString);
                                OpdsBookDetailFragment.this.f98537E.setUploadAutor(strOptString7);
                                OpdsBookDetailFragment.this.f98537E.setBookCover(strOptString2);
                                OpdsBookDetailFragment.this.f98537E.setTitle(strOptString9);
                                OpdsBookDetailFragment.this.f98537E.setBookCls(jSONObjectOptJSONObject.optString("bookType"));
                                OpdsBookDetailFragment.this.f98537E.setFileType(strOptString10);
                                OpdsBookDetailFragment.this.f98537E.setJson(jSONObjectOptJSONObject.toString());
                            }
                        }
                        handlerC25759k = OpdsBookDetailFragment.this.f98535C;
                        aVar = new a();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        handlerC25759k = OpdsBookDetailFragment.this.f98535C;
                        aVar = new a();
                    }
                    handlerC25759k.post(aVar);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th2) {
                    OpdsBookDetailFragment.this.f98535C.post(new a());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$d */
        public class C25752d extends GestureDetectorOnGestureListenerC26105k {
            public C25752d(Context context) {
                super(context);
            }

            @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
            /* renamed from: g */
            public void mo43977g() {
                OpdsBookDetailFragment.this.requireActivity().finish();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$e */
        public class ViewOnClickListenerC25753e implements View.OnClickListener {
            public ViewOnClickListenerC25753e() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                OpdsBookDetailFragment.this.m105207T9();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$f */
        public class C25754f extends C41783j {

            /* renamed from: a */
            public final /* synthetic */ String f98581a;

            public C25754f(final String val$coverPath) {
                this.f98581a = val$coverPath;
            }

            @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
            public void onComplete(String imageUri, View view, Bitmap loadedImage) {
                if (loadedImage != null) {
                    OpdsBookDetailFragment.this.f98568q.setImageBitmap(loadedImage);
                    C26119y.m106935m0(loadedImage, this.f98581a);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$g */
        public class C25755g implements C26062f.a {
            public C25755g() {
            }

            @Override // com.fanzhou.task.C26062f.a
            public void run() {
                SystemClock.sleep(1000L);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$h */
        public class C25756h extends C26058b {

            /* renamed from: a */
            public final /* synthetic */ Book f98584a;

            public C25756h(final Book val$book) {
                this.f98584a = val$book;
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                if (OpdsBookDetailFragment.this.f98546N.m25064f() && OpdsBookDetailFragment.this.f98547O == null && C6857d.m25097q(OpdsBookDetailFragment.this.f98539G)) {
                    OpdsBookDetailFragment opdsBookDetailFragment = OpdsBookDetailFragment.this;
                    opdsBookDetailFragment.f98547O = opdsBookDetailFragment.new C25760l(this.f98584a);
                    OpdsBookDetailFragment.this.f98546N.m25046k(OpdsBookDetailFragment.this.f98539G, OpdsBookDetailFragment.this.f98547O);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$i */
        public class RunnableC25757i implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC25757i() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                FragmentActivity activity = OpdsBookDetailFragment.this.getActivity();
                if (activity != null) {
                    C6661n.m24289c().m24296i(activity);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$j */
        public class DialogInterfaceOnClickListenerC25758j implements DialogInterface.OnClickListener {
            public DialogInterfaceOnClickListenerC25758j() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                OpdsBookDetailFragment.this.m105205M9();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        @SuppressLint({"HandlerLeak"})
        /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$k */
        public class HandlerC25759k extends Handler {
            private static final int DOWNLOAD_COMPLETED = 4;
            private static final int RECOMMEND_BUY_OK = 3;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC25759k() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = msg.what;
                if (i11 != 3) {
                    if (i11 == 4) {
                        C6335d.m22919d().mo22905d("wsg", "onCompleted()");
                    }
                } else {
                    String str = (String) msg.obj;
                    OpdsBookDetailFragment.this.f98538F.dismiss();
                    C6518a.m23606k(OpdsBookDetailFragment.this.f98548P, str).m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$l */
        public class C25760l extends C6843b {

            /* renamed from: a */
            public Book f98587a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$l$a */
            public class a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    OpdsBookDetailFragment.this.f98569r.setVisibility(4);
                    OpdsBookDetailFragment.this.f98570s.setVisibility(0);
                    OpdsBookDetailFragment.this.f98570s.setText(C25727R.string.book_downloading);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.fanzhou.bookstore.ui.OpdsBookDetailActivity$OpdsBookDetailFragment$l$b */
            public class b implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    OpdsBookDetailFragment.this.f98569r.setVisibility(4);
                    OpdsBookDetailFragment.this.f98570s.setVisibility(4);
                    OpdsBookDetailFragment.this.f98571t.setVisibility(0);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public C25760l(Book book) {
                this.f98587a = book;
            }

            @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
            /* renamed from: d */
            public void mo23739d(String id2) {
                OpdsBookDetailFragment.this.f98539G = id2;
                OpdsBookDetailFragment.this.f98535C.obtainMessage(4).sendToTarget();
                Intent intent = new Intent();
                intent.setAction("com.superlib.opds.downloaded");
                LocalBroadcastManager.getInstance(OpdsBookDetailFragment.this.getActivity()).sendBroadcast(intent);
                if (OpdsBookDetailFragment.this.m105237Q9()) {
                    return;
                }
                OpdsBookDetailFragment.this.f98570s.setText(C25727R.string.downloaded);
                OpdsBookDetailFragment.this.f98535C.postDelayed(new b(), 500L);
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
                OpdsBookDetailFragment.this.f98539G = id2;
                OpdsBookDetailFragment.this.m105229F9();
                if (OpdsBookDetailFragment.this.m105237Q9()) {
                    return;
                }
                OpdsBookDetailFragment.this.f98535C.postDelayed(new a(), 300L);
            }

            @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
            /* renamed from: f */
            public void mo23741f(String id2) throws IOException {
                super.mo23741f(id2);
                mo23740e(id2);
            }

            @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
            /* renamed from: b */
            public void mo23738b(String id2) {
            }

            @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
            /* renamed from: g */
            public void mo23742g(String id2, long existLength, long totalLength, long speed) {
            }
        }

        /* renamed from: J9 */
        private Intent m105204J9(Book book) {
            return C33161u.m134722K(true, getActivity(), book);
        }

        /* renamed from: D9 */
        private boolean m105203D9(final Book book, String bookUrl) {
            C26112r.m106742X(this.f98548P);
            if (C26117w.m106867s(book.ssid)) {
                return false;
            }
            if (this.f98543K == null) {
                this.f98543K = new C40100d(this.f98548P);
            }
            for (OpdsLoginInfo opdsLoginInfo : this.f98543K.m163029f()) {
                if (book.bookProtocol.contains(opdsLoginInfo.getMainUrl().substring(opdsLoginInfo.getMainUrl().indexOf(C3734b.f7400h)))) {
                    AbstractC33148h.f127440k = opdsLoginInfo.getUsername();
                    AbstractC33148h.f127441l = opdsLoginInfo.getPassword();
                }
            }
            book.pdzUrl = bookUrl;
            book.classify = this.f98558g.getString("classify", null);
            book.cover = this.f98537E.getBookCover();
            C25760l c25760l = new C25760l(book);
            this.f98547O = c25760l;
            this.f98546N.m25049n(book, this.f98555d, c25760l, AbstractC33148h.f127434e, AbstractC33148h.f127440k, AbstractC33148h.f127441l);
            if (C26117w.m106867s(this.f98537E.getBookCover())) {
                return true;
            }
            this.f98546N.m25056u(getActivity(), book.ssid, this.f98537E.getBookCover(), C33161u.m134736q(getContext(), book.ssid).getAbsolutePath() + "/Cover.jpg");
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: M9 */
        public void m105205M9() {
            Intent intent = new Intent(getContext(), (Class<?>) BookShelf.class);
            intent.setFlags(67108864);
            startActivity(intent);
        }

        /* renamed from: P9 */
        private void m105206P9() {
            this.f98561j = (GestureRelativeLayout) this.f98554V.findViewById(C25727R.id.grlContainer);
            this.f98562k = (TextView) this.f98554V.findViewById(C25727R.id.tvBookTitle);
            ImageView imageView = (ImageView) this.f98554V.findViewById(C25727R.id.ivBookCover);
            this.f98568q = imageView;
            imageView.setVisibility(0);
            this.f98563l = (TextView) this.f98554V.findViewById(C25727R.id.tvBookAuthor);
            this.f98564m = (TextView) this.f98554V.findViewById(C25727R.id.tvBookData);
            this.f98565n = (TextView) this.f98554V.findViewById(C25727R.id.tvBookIsbn);
            this.f98566o = (TextView) this.f98554V.findViewById(C25727R.id.tvBookPages);
            this.f98567p = (TextView) this.f98554V.findViewById(C25727R.id.tvBookPress);
            this.f98569r = (Button) this.f98554V.findViewById(C25727R.id.btnDownload);
            this.f98570s = (Button) this.f98554V.findViewById(C25727R.id.btnDownloaded);
            this.f98571t = (Button) this.f98554V.findViewById(C25727R.id.btnRead);
            this.f98572u = (TextView) this.f98554V.findViewById(C25727R.id.tvContentData);
            this.f98573v = (LinearLayout) this.f98554V.findViewById(C25727R.id.llSummaryContent);
            this.f98574w = (RelativeLayout) this.f98554V.findViewById(C25727R.id.rlDownload);
            this.f98575x = (RelativeLayout) this.f98554V.findViewById(C25727R.id.rlTop);
            this.f98576y = this.f98554V.findViewById(C25727R.id.viewLoading2);
            ImageView imageView2 = (ImageView) this.f98554V.findViewById(C25727R.id.book_read_share);
            this.f98577z = imageView2;
            imageView2.setEnabled(true);
            TextView textView = (TextView) this.f98554V.findViewById(C25727R.id.tvDiscuss);
            this.f98552T = textView;
            textView.setOnClickListener(this);
            this.f98550R = this.f98554V.findViewById(C25727R.id.viewLoading);
            View viewFindViewById = this.f98554V.findViewById(C25727R.id.viewReload);
            this.f98551S = viewFindViewById;
            viewFindViewById.setOnClickListener(new ViewOnClickListenerC25753e());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: T9 */
        public void m105207T9() {
            this.f98550R.setVisibility(0);
            this.f98551S.setVisibility(8);
            new Thread(new RunnableC25751c()).start();
        }

        /* renamed from: W9 */
        private void m105208W9() {
            Context context = this.f98548P;
            GestureDetector gestureDetector = new GestureDetector(context, new C25752d(context));
            this.f98536D = gestureDetector;
            this.f98561j.setGestureDetector(gestureDetector);
        }

        /* renamed from: E9 */
        public void m105228E9() {
            if (this.f98537E.getTitle() != null) {
                this.f98552T.setVisibility(0);
                m105244Z9(this.f98537E.getTitle());
            }
            if (this.f98537E.getAuthor() != null) {
                m105243Y9(this.f98563l, m105232I9());
            }
            m105243Y9(this.f98564m, getString(C25727R.string.publishDate) + " " + m105233K9(this.f98537E.getIssued()));
            m105243Y9(this.f98565n, getString(C25727R.string.isbn) + " " + m105233K9(this.f98537E.getIsbn()));
            if (this.f98537E.getPageNum() > 0) {
                this.f98566o.setText(getString(C25727R.string.pagenum) + this.f98537E.getPageNum());
            } else {
                this.f98566o.setText(getString(C25727R.string.pagenum) + getString(C25727R.string.unknown));
            }
            m105243Y9(this.f98567p, getString(C25727R.string.publisher) + " " + m105233K9(this.f98537E.getPublisher()));
            this.f98573v.setVisibility(0);
            if (C6782k.m24737l(this.f98537E.getSummary())) {
                this.f98573v.setVisibility(8);
            } else {
                this.f98572u.setText("    " + ((Object) Html.fromHtml(this.f98537E.getSummary())));
            }
            if (C26113s.m106797a(this.f98537E.getBookCover())) {
                this.f98540H = C26104j.m106658d(this.f98537E.getBookCover());
            }
            m105242X9();
            if (C26117w.m106867s(this.f98537E.getBookPath())) {
                this.f98569r.setVisibility(4);
            }
            m105238R9();
        }

        /* renamed from: F9 */
        public final void m105229F9() throws IOException {
            if (C26117w.m106867s(this.f98537E.getSsnum())) {
                return;
            }
            String strM4699h = C3030c.m4699h(String.valueOf(this.f98540H));
            File fileM134753s = C33162v.m134753s(getContext(), this.f98537E.getSsnum());
            File file = new File(strM4699h);
            if (!fileM134753s.getParentFile().exists()) {
                fileM134753s.getParentFile().mkdir();
            }
            if (fileM134753s.exists() || !file.exists()) {
                return;
            }
            new C6649g().m24132d(file, fileM134753s.getParentFile(), fileM134753s.getName());
        }

        /* renamed from: G9 */
        public final Book m105230G9(String ssid) {
            if (this.f98555d.isExist(ssid)) {
                return this.f98555d.get(ssid, SqliteShelfDao.BOOK_INFO_MAPPER);
            }
            return null;
        }

        /* renamed from: H9 */
        public String m105231H9(String downUrl) throws UnsupportedEncodingException {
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

        /* renamed from: I9 */
        public final String m105232I9() {
            String strReplaceAll = this.f98537E.getAuthor().replaceAll("\n|\t", "");
            if (strReplaceAll.contains("作者")) {
                return strReplaceAll;
            }
            return getResources().getString(C25727R.string.deatil_autor) + " " + strReplaceAll;
        }

        /* renamed from: N9 */
        public void m105235N9() {
            this.f98535C = new HandlerC25759k();
            BookInfo bookInfo = (BookInfo) getArguments().getParcelable(OpdsBookDetailActivity.f98530e);
            this.f98537E = bookInfo;
            if (bookInfo == null) {
                this.f98549Q = getArguments().getString(OpdsBookDetailActivity.f98531f);
            }
        }

        /* renamed from: O9 */
        public void m105236O9() {
            this.f98569r.setOnClickListener(this);
            this.f98577z.setOnClickListener(this);
            this.f98571t.setOnClickListener(this);
        }

        /* renamed from: R9 */
        public final void m105238R9() {
            Book bookM105239S9 = m105239S9(this.f98537E.getSsnum(), this.f98537E.getDxid());
            if (bookM105239S9 == null) {
                if (C26117w.m106867s(this.f98537E.getSsnum())) {
                    return;
                }
                this.f98570s.setVisibility(4);
                this.f98569r.setVisibility(0);
                this.f98571t.setVisibility(4);
                return;
            }
            this.f98539G = bookM105239S9.ssid;
            this.f98569r.setVisibility(4);
            if (bookM105239S9.completed == 1) {
                this.f98570s.setVisibility(4);
                this.f98571t.setVisibility(0);
                return;
            }
            this.f98570s.setText(C25727R.string.book_downloading);
            this.f98570s.setVisibility(0);
            this.f98571t.setVisibility(4);
            C26062f c26062f = this.f98542J;
            if (c26062f == null || c26062f.m106461l()) {
                C26062f c26062f2 = new C26062f();
                this.f98542J = c26062f2;
                c26062f2.m106476x(new C25755g());
                this.f98542J.mo890t(new C25756h(bookM105239S9));
                this.f98542J.m106456f(new Void[0]);
            }
        }

        /* renamed from: S9 */
        public final Book m105239S9(String ssid, String dxid) {
            InterfaceC6834g interfaceC6834g = this.f98555d;
            if (interfaceC6834g == null || this.f98556e == null) {
                return null;
            }
            if (dxid != null && interfaceC6834g.isExist(dxid)) {
                return this.f98555d.get(dxid, SqliteShelfDao.BOOK_INFO_MAPPER);
            }
            if (this.f98555d.isExist(ssid)) {
                return this.f98555d.get(ssid, SqliteShelfDao.BOOK_INFO_MAPPER);
            }
            return null;
        }

        /* renamed from: V9 */
        public final void m105241V9(final BookInfo bookInfo) throws Throwable {
            ArrayList arrayList = new ArrayList();
            arrayList.add(C25797a.m105338b().m105339a(getActivity(), bookInfo));
            C6661n.m24289c().m24297j(getActivity(), arrayList);
            new Thread(new RunnableC25757i()).start();
        }

        /* renamed from: X9 */
        public void m105242X9() {
            if (C26113s.m106797a(this.f98537E.getBookCover())) {
                String strM4699h = C3030c.m4699h(String.valueOf(this.f98540H));
                Bitmap bitmapM105614s = this.f98544L.m105614s(strM4699h, new C41778e((int) C6514d.m23592a(this.f98548P, 92.0f), (int) C6514d.m23592a(this.f98548P, 132.0f)));
                if (bitmapM105614s == null) {
                    this.f98544L.m105606k(this.f98537E.getBookCover(), new C41778e((int) C6514d.m23592a(this.f98548P, 92.0f), (int) C6514d.m23592a(this.f98548P, 132.0f)), null, new C25754f(strM4699h), null);
                    return;
                }
                this.f98568q.setImageBitmap(bitmapM105614s);
                this.f98568q.setBackgroundResource(C25727R.drawable.default_cover_bg);
                this.f98568q.setScaleType(ImageView.ScaleType.FIT_XY);
            }
        }

        /* renamed from: ba */
        public final void m105245ba() throws Throwable {
            int bookType = Book.getBookType(this.f98537E.getFileType());
            this.f98534B = bookType;
            if (bookType == -1) {
                this.f98534B = 5;
            }
            Book book = new Book();
            book.title = this.f98537E.getTitle();
            book.bookProtocol = this.f98537E.getBookPath();
            book.bookType = this.f98534B;
            book.cover = this.f98537E.getBookCover();
            book.subject = this.f98533A;
            book.setSsid(this.f98537E.getSsnum());
            if ("1".equals(this.f98537E.getBookCls())) {
                book.book_source = 7;
            } else if ("2".equals(this.f98537E.getBookCls())) {
                book.book_source = 6;
            } else if ("3".equals(this.f98537E.getBookCls())) {
                book.book_source = 8;
            } else {
                book.book_source = 1;
            }
            if (m105203D9(book, this.f98537E.getBookPath())) {
                m105209aa(C25727R.string.already_add_to_bookshelf);
                if (!C26117w.m106865q(this.f98537E.getJson())) {
                    m105241V9(this.f98537E);
                }
                C26112r.m106717G(this.f98548P, C41488a.m167902b(book.toNameValuePairs()));
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            C40100d c40100d = this.f98543K;
            if (c40100d != null) {
                c40100d.m163024a();
            }
            if (this.f98553U != null) {
                LocalBroadcastManager.getInstance(getActivity()).unregisterReceiver(this.f98553U);
            }
            C25760l c25760l = this.f98547O;
            if (c25760l != null) {
                this.f98546N.m25059x(String.valueOf(c25760l.f98587a.ssid), this.f98547O);
            }
            this.f98546N.mo25042d();
            C40382f c40382f = this.f98541I;
            if (c40382f != null && !c40382f.m106461l()) {
                this.f98541I.m106455d(true);
            }
            C26062f c26062f = this.f98542J;
            if (c26062f != null && !c26062f.m106461l()) {
                this.f98542J.m106455d(true);
            }
            super.onDestroy();
        }

        /* renamed from: aa */
        private void m105209aa(int message) {
            if (m105237Q9()) {
                return;
            }
            new CustomerDialog(getActivity()).m24883z(message).m24867L(C25727R.string.goto_bookshelf, new DialogInterfaceOnClickListenerC25758j()).m24862G(C25727R.string.i_know, null).show();
        }

        /* renamed from: K9 */
        public final String m105233K9(String content) {
            if (C6782k.m24737l(content)) {
                return getString(C25727R.string.unknown);
            }
            return content;
        }

        /* renamed from: L9 */
        public final String m105234L9() {
            return C6660m.m24253m().m24277p(getActivity());
        }

        /* renamed from: Q9 */
        public final boolean m105237Q9() {
            if (getActivity() != null && !getActivity().isFinishing() && !isDetached()) {
                return false;
            }
            return true;
        }

        /* renamed from: U9 */
        public void m105240U9(Book book) {
            Intent intentM105204J9 = m105204J9(book);
            if (intentM105204J9 != null) {
                this.f98538F.setMessage(getString(C25727R.string.opening_book_please_wait));
                this.f98538F.show();
                getActivity().getWindow().getDecorView().postDelayed(new RunnableC25749a(), 1000L);
                String strM105234L9 = m105234L9();
                if (!C26117w.m106865q(strM105234L9)) {
                    intentM105204J9.putExtra("extra_user_name", strM105234L9);
                    intentM105204J9.putExtra("extra_cloud_svr", "https://cloud.chaoxing.com/chaoxing_cloud");
                }
                getActivity().startActivity(intentM105204J9);
                C26112r.m106791x(getActivity(), C41488a.m167902b(book.toNameValuePairs()));
            }
        }

        /* renamed from: Y9 */
        public final void m105243Y9(TextView tv2, String content) {
            if (!C6782k.m24737l(content)) {
                tv2.setText(content);
                tv2.setVisibility(0);
            }
        }

        /* renamed from: Z9 */
        public final void m105244Z9(String title) {
            if (C6782k.m24737l(title)) {
                this.f98562k.setVisibility(8);
                return;
            }
            int width = C6515e.m23597b(C6515e.m23600e(this.f98548P)).getWidth();
            int iM23595d = (int) C6514d.m23595d(this.f98548P, 24.0f);
            int iM23592a = (int) C6514d.m23592a(this.f98548P, 20.0f);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f98574w.getLayoutParams();
            int iM23595d2 = ((width - ((int) ((C6514d.m23595d(this.f98548P, 16.0f) * 4.0f) + C6514d.m23592a(this.f98548P, 6.0f)))) - iM23592a) / iM23595d;
            int i11 = ((width - iM23592a) / iM23595d) + iM23595d2;
            if (title.length() <= iM23595d2) {
                layoutParams.addRule(15);
                this.f98574w.setLayoutParams(layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f98562k.getLayoutParams();
                layoutParams2.addRule(15);
                this.f98562k.setLayoutParams(layoutParams2);
            } else {
                ViewGroup.LayoutParams layoutParams3 = this.f98575x.getLayoutParams();
                layoutParams3.height = (int) (iM23595d + C6514d.m23595d(this.f98548P, 16.0f) + C6514d.m23592a(this.f98548P, 20.0f) + (iM23595d / 2));
                this.f98575x.setLayoutParams(layoutParams3);
                if (title.length() > i11) {
                    title = title.substring(0, i11 - 1) + C35212b.f133044f;
                }
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f98562k.getLayoutParams();
                layoutParams4.topMargin = (int) C6514d.m23592a(this.f98548P, 2.0f);
                this.f98562k.setLayoutParams(layoutParams4);
                layoutParams.addRule(12);
                layoutParams.bottomMargin = (int) C6514d.m23592a(this.f98548P, 6.0f);
                this.f98574w.setLayoutParams(layoutParams);
            }
            this.f98562k.setText(title);
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle savedInstanceState) {
            super.onActivityCreated(savedInstanceState);
            m105235N9();
            m105206P9();
            if (this.f98537E != null) {
                m105228E9();
            } else {
                m105207T9();
            }
            m105208W9();
            m105236O9();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(OpdsBookDetailActivity.f98528c);
            LocalBroadcastManager.getInstance(getActivity()).registerReceiver(this.f98553U, intentFilter);
            BookDownloadProvider bookDownloadProvider = new BookDownloadProvider();
            this.f98546N = bookDownloadProvider;
            bookDownloadProvider.m25063c(getActivity());
            ProgressDialog progressDialog = new ProgressDialog(getActivity());
            this.f98538F = progressDialog;
            progressDialog.setCancelable(false);
        }

        @Override // androidx.fragment.app.Fragment
        public void onAttach(Activity activity) {
            super.onAttach(activity);
            this.f98548P = getActivity();
            this.f98555d = new C6619i(requireContext());
            this.f98556e = new SqliteBookDao(requireContext());
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Throwable {
            Book bookM105230G9;
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C25727R.id.btnDownload) {
                if (!C6782k.m24737l(this.f98537E.getBookPath())) {
                    m105245ba();
                }
            } else if (id2 == C25727R.id.btnRead) {
                if (!C26117w.m106867s(this.f98539G) && (bookM105230G9 = m105230G9(this.f98539G)) != null) {
                    m105240U9(bookM105230G9);
                }
            } else if (id2 == C25727R.id.tvDiscuss) {
                C6660m.m24253m().m24269g(getActivity(), this.f98537E.getSsnum(), this.f98537E.getTitle(), this.f98537E.getBookCls());
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
            View viewInflate = inflater.inflate(C25727R.layout.book_detail_opds, (ViewGroup) null);
            this.f98554V = viewInflate;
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
            BookInfo bookInfo = this.f98537E;
            if (bookInfo != null && !C26117w.m106867s(bookInfo.getBookPath())) {
                m105238R9();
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
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(-1);
        super.finish();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(OpdsBookDetailActivity.class, this, savedInstanceState, Integer.valueOf(InterfaceC32369r.f125171T0));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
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
