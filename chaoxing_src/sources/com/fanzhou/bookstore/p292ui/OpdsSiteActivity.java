package com.fanzhou.bookstore.p292ui;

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
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.bookshelf.imports.C6649g;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6843b;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.download.error.FileAlreadyExistException;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.BookInfo;
import com.fanzhou.bookstore.document.OpdsLibraryInfo;
import com.fanzhou.bookstore.document.OpdsLoginInfo;
import com.fanzhou.bookstore.p292ui.C25801e;
import com.fanzhou.bookstore.util.Link;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.AnimationAnimationListenerC26094a;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;
import p1000uv.C40573a;
import p1000uv.C40574b;
import p1000uv.C40575c;
import p1100xv.C41488a;
import p1135yv.C41783j;
import p584ft.AbstractC33148h;
import p584ft.C33162v;
import p951t.C40111a;
import sv.C40099c;
import sv.C40100d;
import tv.C40360c;
import tv.C40382f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OpdsSiteActivity extends DefaultActivity implements AbsListView.OnScrollListener, View.OnClickListener {

    /* renamed from: S */
    public static final int f98623S = 1026562;

    /* renamed from: T */
    public static final int f98624T = 1;

    /* renamed from: U */
    public static final String f98625U = "com.superlib.opds.downloaded";

    /* renamed from: A */
    public Animation f98626A;

    /* renamed from: B */
    public View f98627B;

    /* renamed from: C */
    public OpdsLibraryInfo f98628C;

    /* renamed from: D */
    public InterfaceC6834g f98629D;

    /* renamed from: E */
    public InterfaceC6831d f98630E;

    /* renamed from: F */
    public SharedPreferences f98631F;

    /* renamed from: G */
    public String f98632G;

    /* renamed from: H */
    public C25801e f98633H;

    /* renamed from: I */
    public InterfaceC25799c f98634I;

    /* renamed from: J */
    public BookDownloadProvider f98635J;

    /* renamed from: K */
    public C25788s f98636K;

    /* renamed from: N */
    public List<C40382f> f98639N;

    /* renamed from: d */
    public Context f98647d;

    /* renamed from: e */
    public GestureRelativeLayout f98648e;

    /* renamed from: f */
    public GestureDetector f98649f;

    /* renamed from: g */
    public C40099c f98650g;

    /* renamed from: h */
    public View f98651h;

    /* renamed from: i */
    public ImageView f98652i;

    /* renamed from: j */
    public ImageView f98653j;

    /* renamed from: k */
    public TextView f98654k;

    /* renamed from: l */
    public ListView f98655l;

    /* renamed from: m */
    public View f98656m;

    /* renamed from: n */
    public C40575c f98657n;

    /* renamed from: o */
    public C40100d f98658o;

    /* renamed from: q */
    public String f98660q;

    /* renamed from: r */
    public String f98661r;

    /* renamed from: s */
    public ArrayList<View> f98662s;

    /* renamed from: t */
    public HandlerC25789t f98663t;

    /* renamed from: v */
    public boolean f98665v;

    /* renamed from: w */
    public boolean f98666w;

    /* renamed from: x */
    public Animation f98667x;

    /* renamed from: y */
    public Animation f98668y;

    /* renamed from: z */
    public Animation f98669z;

    /* renamed from: a */
    public final String f98644a = OpdsSiteActivity.class.getSimpleName();

    /* renamed from: b */
    public final int f98645b = 64;

    /* renamed from: c */
    public final int f98646c = 512;

    /* renamed from: p */
    public HandlerC25791v f98659p = new HandlerC25791v(this, null);

    /* renamed from: u */
    public String[] f98664u = {"search=", "query=", "q=", "param=term="};

    /* renamed from: L */
    public final int f98637L = 62;

    /* renamed from: M */
    public final int f98638M = 86;

    /* renamed from: O */
    public C25836a f98640O = C25836a.m105597h();

    /* renamed from: P */
    public Handler f98641P = new HandlerC25779j();

    /* renamed from: Q */
    public BroadcastReceiver f98642Q = new C25780k();

    /* renamed from: R */
    public AdapterView.OnItemClickListener f98643R = new C25770a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$a */
    public class C25770a implements AdapterView.OnItemClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$a$a */
        public class a implements C25801e.c {
            public a() {
            }

            @Override // com.fanzhou.bookstore.p292ui.C25801e.c
            /* renamed from: b */
            public void mo105324b(final C40573a loginEntry) {
                OpdsSiteActivity opdsSiteActivity = OpdsSiteActivity.this;
                C40100d c40100d = opdsSiteActivity.f98658o;
                if (c40100d != null && c40100d.m163028e(C26104j.m106657c(opdsSiteActivity.f98657n.m165092q())) == null) {
                    OpdsSiteActivity opdsSiteActivity2 = OpdsSiteActivity.this;
                    opdsSiteActivity2.m105321i6(opdsSiteActivity2.getString(C25727R.string.opds_login_title), loginEntry, null);
                } else {
                    OpdsSiteActivity opdsSiteActivity3 = OpdsSiteActivity.this;
                    opdsSiteActivity3.m105317a6(opdsSiteActivity3.m105314X5(), loginEntry.m165060f().getLinkhref(), true, null);
                    OpdsSiteActivity.this.m105305J5().f98716i.setText(loginEntry.m165062h());
                }
            }

            @Override // com.fanzhou.bookstore.p292ui.C25801e.c
            /* renamed from: c */
            public void mo105325c(C40573a dirEntry) {
                OpdsSiteActivity opdsSiteActivity = OpdsSiteActivity.this;
                opdsSiteActivity.m105317a6(opdsSiteActivity.m105314X5(), dirEntry.m165060f().getLinkhref(), true, null);
                OpdsSiteActivity.this.m105305J5().f98716i.setText(dirEntry.m165062h());
            }

            @Override // com.fanzhou.bookstore.p292ui.C25801e.c
            /* renamed from: e */
            public void mo105327e(C40573a dataEntry) {
                OpdsSiteActivity.this.m105311T5(dataEntry);
            }

            @Override // com.fanzhou.bookstore.p292ui.C25801e.c
            /* renamed from: f */
            public void mo105328f(C40573a logoutEntry) {
                OpdsSiteActivity opdsSiteActivity = OpdsSiteActivity.this;
                if (opdsSiteActivity.f98658o.m163025b(C26104j.m106657c(opdsSiteActivity.f98657n.m165092q()))) {
                    C6335d.m22919d().mo22907e(OpdsSiteActivity.this.f98644a, "delete success");
                } else {
                    C6335d.m22919d().mo22907e(OpdsSiteActivity.this.f98644a, "delete failed");
                }
                OpdsSiteActivity.this.onBackPressed();
            }

            @Override // com.fanzhou.bookstore.p292ui.C25801e.c
            /* renamed from: a */
            public void mo105323a(C40573a dataEntry) {
                try {
                    OpdsSiteActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(dataEntry.m165060f().linkhref)));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }

            @Override // com.fanzhou.bookstore.p292ui.C25801e.c
            /* renamed from: d */
            public void mo105326d() {
            }
        }

        public C25770a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> arg0, View view, int position, long arg3) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (OpdsSiteActivity.this.m105318b6()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            OpdsSiteActivity opdsSiteActivity = OpdsSiteActivity.this;
            if (opdsSiteActivity.f98666w) {
                C6335d.m22919d().mo22909i(OpdsSiteActivity.this.f98644a, "is init content " + OpdsSiteActivity.this.f98666w);
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (position >= opdsSiteActivity.m105305J5().f98719l.getCount()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            C6335d.m22919d().mo22909i(OpdsSiteActivity.this.f98644a, "onItemClick ++");
            OpdsSiteActivity.this.m105305J5().f98719l.m105363m(new a(), OpdsSiteActivity.this.m105305J5().f98719l.getItem(position));
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$b */
    public class C25771b extends AnimationAnimationListenerC26094a {
        public C25771b() {
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            OpdsSiteActivity opdsSiteActivity = OpdsSiteActivity.this;
            opdsSiteActivity.f98666w = false;
            if (opdsSiteActivity.f98634I != null) {
                OpdsSiteActivity.this.f98634I.mo105329a();
            }
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            OpdsSiteActivity.this.f98666w = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$c */
    public class C25772c extends AnimationAnimationListenerC26094a {

        /* renamed from: a */
        public final /* synthetic */ View f98673a;

        public C25772c(final View val$vSubContent) {
            this.f98673a = val$vSubContent;
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            OpdsSiteActivity.this.m105279e6(this.f98673a);
            if (OpdsSiteActivity.this.f98627B != null) {
                OpdsSiteActivity.this.f98627B.setVisibility(0);
            }
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            OpdsSiteActivity.this.f98666w = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$d */
    public class RunnableC25773d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$vSubContent;

        public RunnableC25773d(final View val$vSubContent) {
            this.val$vSubContent = val$vSubContent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            OpdsSiteActivity.this.f98648e.removeView(this.val$vSubContent);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$e */
    public class DialogInterfaceOnClickListenerC25774e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Object f98675a;

        /* renamed from: b */
        public final /* synthetic */ C25792w f98676b;

        /* renamed from: c */
        public final /* synthetic */ EditText f98677c;

        /* renamed from: d */
        public final /* synthetic */ EditText f98678d;

        /* renamed from: e */
        public final /* synthetic */ CustomerDialog f98679e;

        public DialogInterfaceOnClickListenerC25774e(final Object val$object, final C25792w val$holder, final EditText val$etUsername, final EditText val$etPasswd, final CustomerDialog val$dialog) {
            this.f98675a = val$object;
            this.f98676b = val$holder;
            this.f98677c = val$etUsername;
            this.f98678d = val$etPasswd;
            this.f98679e = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface arg0, int arg1) {
            OpdsSiteActivity.this.m105298A5(this.f98675a, this.f98676b, this.f98677c, this.f98678d);
            this.f98679e.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$f */
    public class DialogInterfaceOnClickListenerC25775f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Object f98681a;

        /* renamed from: b */
        public final /* synthetic */ C25792w f98682b;

        /* renamed from: c */
        public final /* synthetic */ CustomerDialog f98683c;

        public DialogInterfaceOnClickListenerC25775f(final Object val$object, final C25792w val$holder, final CustomerDialog val$dialog) {
            this.f98681a = val$object;
            this.f98682b = val$holder;
            this.f98683c = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface arg0, int arg1) {
            if ((this.f98681a instanceof String) && this.f98682b != null) {
                C6335d.m22919d().mo22907e(OpdsSiteActivity.this.f98644a, "loading more is set to false");
                C25792w c25792w = this.f98682b;
                c25792w.f98714g = false;
                OpdsSiteActivity.this.f98657n.m165082j(c25792w.f98709b);
            }
            this.f98683c.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$g */
    public class C25776g extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C40573a f98685a;

        /* renamed from: b */
        public final /* synthetic */ String f98686b;

        public C25776g(final C40573a val$dataEntry, final String val$taskId) {
            this.f98685a = val$dataEntry;
            this.f98686b = val$taskId;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            OpdsSiteActivity.this.m105320d6(this.f98686b);
            String str = (String) obj;
            if (str == null) {
                this.f98685a.f147991m = 0;
                C6518a.m23605j(OpdsSiteActivity.this, C25727R.string.downloading_error).m23623s();
                OpdsSiteActivity.this.f98633H.notifyDataSetChanged();
                return;
            }
            int iLastIndexOf = str.lastIndexOf(46);
            String strSubstring = iLastIndexOf > -1 ? str.substring(iLastIndexOf) : null;
            int bookType = strSubstring != null ? Book.getBookType(strSubstring) : -1;
            if (bookType == -1) {
                bookType = OpdsSiteActivity.this.m105303H5(this.f98685a.m165060f());
            }
            String strM105304I5 = OpdsSiteActivity.this.m105304I5(this.f98685a);
            OpdsSiteActivity.this.f98632G = C26104j.m106658d(strM105304I5);
            Book book = new Book();
            C40573a c40573a = this.f98685a;
            book.ssid = c40573a.f147990l;
            book.book_source = 2;
            book.title = c40573a.m165062h() == null ? "未知" : this.f98685a.m165062h();
            book.bookProtocol = str;
            book.bookType = bookType;
            book.cover = strM105304I5;
            C6335d.m22919d().mo22909i(OpdsSiteActivity.this.f98644a, "download opds\ntitle:" + this.f98685a.m165062h() + "\nbookUrl:" + str + "\ncoverUrl:" + OpdsSiteActivity.this.m105304I5(this.f98685a) + "\ntype:" + bookType);
            if (OpdsSiteActivity.this.m105297z5(book, str)) {
                C26112r.m106717G(OpdsSiteActivity.this, C41488a.m167902b(book.toNameValuePairs()));
                OpdsSiteActivity.this.m105282g6(C25727R.string.already_add_to_bookshelf);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
            this.f98685a.f147991m = 1;
            OpdsSiteActivity.this.f98633H.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$h */
    public class DialogInterfaceOnClickListenerC25777h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC25777h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            OpdsSiteActivity.this.m105272U5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$i */
    public class C25778i extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C25792w f98689a;

        public C25778i(final C25792w val$holder) {
            this.f98689a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            this.f98689a.f98719l.notifyDataSetChanged();
            if (OpdsSiteActivity.this.f98657n.m165074b() != null) {
                C6335d.m22919d().mo22909i(OpdsSiteActivity.this.f98644a, "has more data : " + OpdsSiteActivity.this.f98657n.m165074b().getLinkhref());
                this.f98689a.f98714g = false;
            }
            this.f98689a.f98718k.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            OpdsSiteActivity.this.m105319c6(this.f98689a, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$j */
    public class HandlerC25779j extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25779j() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                OpdsSiteActivity.this.f98633H.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$k */
    public class C25780k extends BroadcastReceiver {
        public C25780k() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C25801e c25801e;
            if (intent.getAction().equals("com.superlib.opds.downloaded") && (c25801e = OpdsSiteActivity.this.f98633H) != null) {
                c25801e.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$l */
    public class C25781l extends GestureDetectorOnGestureListenerC26105k {
        public C25781l(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            if (OpdsSiteActivity.this.f98662s.size() > 1) {
                OpdsSiteActivity.this.m105286j6(false);
            } else {
                OpdsSiteActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$m */
    public class C25782m extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ String f98693a;

        /* renamed from: b */
        public final /* synthetic */ C25792w f98694b;

        /* renamed from: c */
        public final /* synthetic */ OpdsLibraryInfo f98695c;

        public C25782m(final String val$isloadingMore, final C25792w val$holder, final OpdsLibraryInfo val$libraryInfo) {
            this.f98693a = val$isloadingMore;
            this.f98694b = val$holder;
            this.f98695c = val$libraryInfo;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            this.f98694b.f98717j.setFooterDividersEnabled(true);
            this.f98694b.f98719l.notifyDataSetChanged();
            if (this.f98694b.f98719l.getCount() <= 0) {
                C6518a.m23605j(OpdsSiteActivity.this.f98647d, C25727R.string.opds_no_book).m23623s();
            }
            if (OpdsSiteActivity.this.f98657n.m165074b() != null) {
                if (OpdsSiteActivity.this.f98657n.m165074b().getLinkhref() != null) {
                    this.f98694b.f98709b = OpdsSiteActivity.this.f98657n.m165074b();
                }
                this.f98694b.f98714g = false;
            }
            C6335d.m22919d().mo22909i(OpdsSiteActivity.this.f98644a, "init path:" + OpdsSiteActivity.this.f98657n.m165092q() + "\npath:" + OpdsSiteActivity.this.f98657n.m165075c());
            if (OpdsSiteActivity.this.f98657n.m165092q().equals(OpdsSiteActivity.this.f98657n.m165075c())) {
                if (OpdsSiteActivity.this.f98657n.m165078f() != null && !OpdsSiteActivity.this.f98657n.m165078f().equals("")) {
                    C6335d.m22919d().mo22909i(OpdsSiteActivity.this.f98644a, "update summary :" + OpdsSiteActivity.this.f98657n.m165078f() + "\nfor path:" + OpdsSiteActivity.this.f98657n.m165075c());
                    this.f98695c.setSummary(OpdsSiteActivity.this.f98657n.m165078f().replaceAll("\n|\t", ""));
                }
                if (OpdsSiteActivity.this.f98657n.m165076d() != null) {
                    C6335d.m22919d().mo22909i(OpdsSiteActivity.this.f98644a, "update search url :" + OpdsSiteActivity.this.f98657n.m165076d() + "\nfor path:" + OpdsSiteActivity.this.f98657n.m165075c());
                    this.f98695c.setSearchUrl(OpdsSiteActivity.this.f98657n.m165076d());
                }
                OpdsSiteActivity.this.f98650g.m163021j(this.f98695c);
            }
            View view = this.f98694b.f98715h;
            if (view != null) {
                view.setVisibility(8);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            if (this.f98693a == null) {
                this.f98694b.f98719l.m105358h();
            }
            this.f98694b.f98717j.setFooterDividersEnabled(false);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            OpdsSiteActivity.this.m105319c6(this.f98694b, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$n */
    public class C25783n implements InterfaceC25799c {

        /* renamed from: a */
        public final /* synthetic */ C40360c f98697a;

        /* renamed from: b */
        public final /* synthetic */ String f98698b;

        public C25783n(final C40360c val$opdsTask, final String val$path) {
            this.f98697a = val$opdsTask;
            this.f98698b = val$path;
        }

        @Override // com.fanzhou.bookstore.p292ui.InterfaceC25799c
        /* renamed from: a */
        public void mo105329a() {
            this.f98697a.m106456f(this.f98698b);
        }

        @Override // com.fanzhou.bookstore.p292ui.InterfaceC25799c
        /* renamed from: b */
        public void mo105330b() {
            this.f98697a.m106455d(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$o */
    public class C25784o extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f98700a;

        /* renamed from: b */
        public final /* synthetic */ C25792w f98701b;

        public C25784o(final String val$path, final C25792w val$holder) {
            this.f98700a = val$path;
            this.f98701b = val$holder;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f98700a);
            }
            this.f98701b.f98719l.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$p */
    public class C25785p implements C25801e.b {
        public C25785p() {
        }

        @Override // com.fanzhou.bookstore.p292ui.C25801e.b
        /* renamed from: a */
        public void mo105331a(C40573a dataEntry) {
            OpdsSiteActivity.this.m105302G5(dataEntry);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$q */
    public class ViewOnClickListenerC25786q implements View.OnClickListener {
        public ViewOnClickListenerC25786q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            OpdsSiteActivity opdsSiteActivity = OpdsSiteActivity.this;
            opdsSiteActivity.f98665v = true;
            opdsSiteActivity.m105286j6(false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$r */
    public class ViewOnClickListenerC25787r implements View.OnClickListener {
        public ViewOnClickListenerC25787r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$s */
    public class C25788s extends C6843b {

        /* renamed from: a */
        public Book f98706a;

        public C25788s(Book book) {
            this.f98706a = book;
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: d */
        public void mo23739d(String id2) {
            Book book = this.f98706a;
            book.completed = 1;
            OpdsSiteActivity.this.f98629D.updateCompletedFlag(book.ssid, System.currentTimeMillis());
            OpdsSiteActivity.this.f98641P.obtainMessage(1).sendToTarget();
            Intent intent = new Intent();
            intent.setAction("com.superlib.opds.downloaded");
            intent.putExtra("ssid", id2);
            OpdsSiteActivity.this.sendBroadcast(intent);
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: e */
        public void mo23740e(String id2) throws IOException {
            OpdsSiteActivity.this.m105300E5(id2);
            OpdsSiteActivity.this.f98633H.notifyDataSetChanged();
        }

        @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
        /* renamed from: j */
        public void mo23745j(String id2, Throwable error) {
            if (error instanceof FileAlreadyExistException) {
                mo23739d(id2);
            }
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$t */
    public class HandlerC25789t extends Handler {
        public static final int HAS_SEARCH_PATH = 1;
        public static final int NOT_HAS_SEARCH_PATH = 2;
        private C25792w holder;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private HandlerC25789t() {
        }

        public /* synthetic */ HandlerC25789t(OpdsSiteActivity opdsSiteActivity, HandlerC25779j handlerC25779j) {
            this();
        }

        private C25792w getHolder() {
            return this.holder;
        }

        public void setHolder(C25792w holder) {
            this.holder = holder;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            OpdsLibraryInfo opdsLibraryInfoM163016e;
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 == 2 && !OpdsSiteActivity.this.isFinishing()) {
                    getHolder().f98711d.setVisibility(8);
                }
            } else if (!OpdsSiteActivity.this.isFinishing()) {
                getHolder().f98711d.setVisibility(0);
                if (msg.obj != null && (opdsLibraryInfoM163016e = OpdsSiteActivity.this.f98650g.m163016e(C26104j.m106657c(C40574b.f147993g))) != null && (opdsLibraryInfoM163016e.getSearchUrl() == null || !opdsLibraryInfoM163016e.getSearchUrl().equals(msg.obj))) {
                    opdsLibraryInfoM163016e.setSearchUrl((String) msg.obj);
                    OpdsSiteActivity.this.f98650g.m163021j(opdsLibraryInfoM163016e);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$u */
    public class C25790u extends Thread {
        private Handler handler;
        private C25792w holder;

        public C25790u() {
        }

        public void setHandler(Handler getSearchPathHandler) {
            this.handler = getSearchPathHandler;
        }

        public void setHolder(C25792w holder) {
            this.holder = holder;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws ParserConfigurationException, SAXException, IOException {
            C25792w c25792w;
            super.run();
            String strM165077e = OpdsSiteActivity.this.f98657n.m165077e();
            if (strM165077e != null && !strM165077e.equals("") && (c25792w = this.holder) != null && !c25792w.f98710c) {
                this.handler.obtainMessage(1, strM165077e).sendToTarget();
                return;
            }
            C25792w c25792w2 = this.holder;
            if (c25792w2 != null && !c25792w2.f98710c) {
                this.handler.sendEmptyMessage(2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$v */
    public class HandlerC25791v extends Handler {
        private C25792w holder;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private HandlerC25791v() {
        }

        public /* synthetic */ HandlerC25791v(OpdsSiteActivity opdsSiteActivity, HandlerC25779j handlerC25779j) {
            this();
        }

        public void setHolder(C25792w holder) {
            this.holder = holder;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 == 2) {
                    C6518a.m23606k(OpdsSiteActivity.this.f98647d, "连接服务器失败").m23623s();
                }
            } else {
                Map map = (Map) msg.obj;
                OpdsSiteActivity.this.m105321i6((String) map.get("message"), (String) map.get("path"), this.holder);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: H5 */
    public final int m105303H5(Link bookLink) {
        if (bookLink != null && !C26115u.m106829l(bookLink.getLinktype())) {
            int i11 = 0;
            while (true) {
                String[] strArr = Book.exts;
                if (i11 >= strArr.length) {
                    break;
                }
                C6335d.m22919d().mo22909i(this.f98644a, "book for download type:" + bookLink.getLinktype());
                if (!bookLink.getLinktype().contains(strArr[i11].substring(1))) {
                    i11++;
                } else if (i11 < 6) {
                    return i11;
                }
            }
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U5 */
    public void m105272U5() {
        Intent intent = new Intent(this, (Class<?>) BookShelf.class);
        intent.setFlags(67108864);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g6 */
    public void m105282g6(int message) {
        new CustomerDialog(this).m24883z(message).m24867L(C25727R.string.goto_bookshelf, new DialogInterfaceOnClickListenerC25777h()).m24862G(C25727R.string.i_know, null).show();
    }

    private void injectViews() {
        this.f98648e = (GestureRelativeLayout) findViewById(C25727R.id.subscriptionContentConter);
        View viewFindViewById = findViewById(C25727R.id.llContentCenter);
        this.f98651h = viewFindViewById;
        this.f98654k = (TextView) viewFindViewById.findViewById(C25727R.id.tvTitle);
        ImageView imageView = (ImageView) this.f98651h.findViewById(C25727R.id.btnSearch);
        this.f98652i = imageView;
        imageView.setVisibility(0);
        ImageView imageView2 = (ImageView) this.f98651h.findViewById(C25727R.id.btnBack);
        this.f98653j = imageView2;
        imageView2.setVisibility(0);
        this.f98655l = (ListView) this.f98651h.findViewById(C25727R.id.lvContent);
        this.f98656m = findViewById(C25727R.id.pbContentWait);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j6 */
    public void m105286j6(boolean show) {
        if (this.f98666w) {
            return;
        }
        View view = this.f98662s.get(r0.size() - 1);
        View view2 = this.f98662s.get(r1.size() - 2);
        if (this.f98662s.size() >= 3) {
            ArrayList<View> arrayList = this.f98662s;
            this.f98627B = arrayList.get(arrayList.size() - 3);
        }
        if (show) {
            View view3 = this.f98627B;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            view.setVisibility(0);
            view.setPadding(0, 0, 0, 0);
            view.startAnimation(this.f98667x);
            this.f98667x.setAnimationListener(new C25771b());
            view2.startAnimation(this.f98626A);
            return;
        }
        if (this.f98665v) {
            Object tag = view2.getTag();
            while (((C25792w) tag).f98708a.getVisibility() == 0) {
                view2.clearAnimation();
                m105279e6(view2);
                view2 = this.f98662s.get(r6.size() - 1);
                tag = view2.getTag();
            }
            this.f98665v = false;
        }
        view.clearAnimation();
        view.startAnimation(this.f98668y);
        this.f98668y.setAnimationListener(new C25772c(view));
        view2.startAnimation(this.f98669z);
    }

    /* renamed from: C5 */
    public void m105299C5(C25792w holder) {
        C40360c c40360c = holder.f98713f;
        if (c40360c != null && !c40360c.m106460k()) {
            holder.f98713f.m106455d(true);
        }
        C40360c c40360c2 = holder.f98721n;
        if (c40360c2 != null && !c40360c2.m106460k()) {
            holder.f98721n.m106455d(true);
        }
        C25801e c25801e = holder.f98719l;
        if (c25801e != null) {
            c25801e.m105358h();
        }
        holder.f98714g = false;
        holder.f98715h = null;
        holder.f98718k = null;
        holder.f98710c = true;
        C40575c c40575c = this.f98657n;
        if (c40575c != null) {
            c40575c.m165082j(null);
        }
    }

    /* renamed from: E5 */
    public final void m105300E5(String id2) throws IOException {
        String strM4699h = C3030c.m4699h(String.valueOf(this.f98632G));
        File fileM134753s = C33162v.m134753s(this, id2);
        File file = new File(strM4699h);
        if (!fileM134753s.getParentFile().exists()) {
            fileM134753s.getParentFile().mkdir();
        }
        if (fileM134753s.exists() || !file.exists()) {
            return;
        }
        new C6649g().m24132d(file, fileM134753s.getParentFile(), fileM134753s.getName());
    }

    /* renamed from: F5 */
    public final String m105301F5(String autorname) {
        if (autorname == null) {
            return "未知";
        }
        int iIndexOf = autorname.indexOf("http:");
        return iIndexOf != -1 ? autorname.substring(0, iIndexOf) : autorname;
    }

    /* renamed from: G5 */
    public final void m105302G5(final C40573a dataEntry) {
        if (C26115u.m106829l(dataEntry.f147990l)) {
            return;
        }
        String str = dataEntry.f147990l;
        C40382f c40382f = new C40382f(str, new C25776g(dataEntry, str));
        this.f98639N.add(c40382f);
        c40382f.m106456f(m105307L5(dataEntry));
    }

    /* renamed from: J5 */
    public final C25792w m105305J5() {
        return (C25792w) this.f98662s.get(r0.size() - 1).getTag();
    }

    /* renamed from: K5 */
    public final View m105306K5() {
        View viewInflate = LayoutInflater.from(this.f98647d).inflate(C25727R.layout.dialog_default_alert, (ViewGroup) null);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return viewInflate;
    }

    /* renamed from: O5 */
    public final OpdsLoginInfo m105308O5() {
        if (this.f98658o == null) {
            this.f98658o = new C40100d(this.f98647d);
        }
        return this.f98658o.m163028e(C26104j.m106657c(this.f98657n.m165092q()));
    }

    /* renamed from: P5 */
    public String m105309P5(String searchpath) {
        if (searchpath == null) {
            if (this.f98628C.getSearchUrl() == null) {
                return null;
            }
            searchpath = this.f98628C.getSearchUrl();
        }
        if (searchpath.indexOf("{searchTerms}") != -1) {
            return searchpath.replace("{searchTerms}", "%s");
        }
        int i11 = 0;
        while (true) {
            String[] strArr = this.f98664u;
            if (i11 >= strArr.length) {
                return searchpath + "%s";
            }
            if (searchpath.indexOf(strArr[i11]) != -1) {
                return searchpath.substring(0, searchpath.indexOf(this.f98664u[i11]) + this.f98664u[i11].length()) + "%s";
            }
            i11++;
        }
    }

    /* renamed from: R5 */
    public String m105310R5(String searchpath, String name) {
        if (searchpath == null) {
            if (this.f98628C.getSearchUrl() == null) {
                return null;
            }
            searchpath = this.f98628C.getSearchUrl();
        }
        if (searchpath.indexOf("{searchTerms}") != -1) {
            return searchpath.replace("{searchTerms}", Uri.encode(name));
        }
        int i11 = 0;
        while (true) {
            String[] strArr = this.f98664u;
            if (i11 >= strArr.length) {
                return searchpath + Uri.encode(name);
            }
            if (searchpath.indexOf(strArr[i11]) != -1) {
                return searchpath.substring(0, searchpath.indexOf(this.f98664u[i11]) + this.f98664u[i11].length()) + Uri.encode(name);
            }
            i11++;
        }
    }

    /* renamed from: T5 */
    public final void m105311T5(C40573a item) {
        Intent intent = new Intent(this, (Class<?>) OpdsBookDetailActivity.class);
        BookInfo bookInfo = new BookInfo();
        bookInfo.setBookPath(m105307L5(item));
        SearchResultInfo searchResultInfo = new SearchResultInfo();
        C6335d.m22919d().mo22907e(this.f98644a, "book title:" + item.m165062h());
        bookInfo.setTitle(item.m165062h() == null ? "未知" : item.m165062h());
        bookInfo.setAuthor(m105301F5(item.m165055a()));
        bookInfo.setSummary(item.m165058d() == null ? "" : item.m165058d());
        searchResultInfo.setPdfUrl(m105307L5(item));
        bookInfo.setBookCover(m105304I5(item));
        bookInfo.setSsnum(item.f147990l);
        bookInfo.setPublisher(item.m165061g());
        bookInfo.setIssued(item.m165059e());
        intent.putExtra("type", 2);
        intent.putExtra("bookType", m105303H5(item.m165060f()));
        intent.putExtra("bookInfo", bookInfo);
        startActivityForResult(intent, 64);
    }

    /* renamed from: V5 */
    public final void m105312V5() {
        C40575c c40575c = this.f98657n;
        if (c40575c == null || c40575c.m165076d() == null) {
            C6518a.m23606k(this.f98647d, "当前书源未提供搜索功能").m23623s();
            return;
        }
        Intent intent = new Intent();
        this.f98628C.setSearchUrl(m105309P5(this.f98657n.m165077e()));
        intent.putExtra("lib", this.f98628C);
        C6660m.m24253m().m24260G(this.f98647d, intent, 512);
    }

    /* renamed from: X5 */
    public final C25792w m105314X5() {
        C25801e c25801e = new C25801e(this.f98647d, new ArrayList(), this.f98629D, C25727R.layout.opds_search_book_list_item, 62, 86);
        this.f98633H = c25801e;
        c25801e.m105365o(new C25785p());
        C25792w c25792wM105315Y5 = m105315Y5(true);
        c25792wM105315Y5.f98708a.setVisibility(8);
        c25792wM105315Y5.f98708a.setOnClickListener(new ViewOnClickListenerC25786q());
        c25792wM105315Y5.f98717j.setAdapter((ListAdapter) this.f98633H);
        c25792wM105315Y5.f98711d.setOnClickListener(new ViewOnClickListenerC25787r());
        c25792wM105315Y5.f98719l = this.f98633H;
        c25792wM105315Y5.f98717j.setOnItemClickListener(this.f98643R);
        return c25792wM105315Y5;
    }

    /* renamed from: Y5 */
    public final C25792w m105315Y5(boolean isAdd) {
        C25792w c25792w = new C25792w(this, null);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.opds_center_sublist, (ViewGroup) null);
        viewInflate.setPadding(10, 0, 0, 0);
        c25792w.f98716i = (TextView) viewInflate.findViewById(C25727R.id.tvTitle);
        c25792w.f98708a = (Button) viewInflate.findViewById(C25727R.id.btnOpdsHome);
        c25792w.f98717j = (ListView) viewInflate.findViewById(C25727R.id.lvContent);
        c25792w.f98711d = (ImageView) viewInflate.findViewById(C25727R.id.btnSearch);
        ImageView imageView = (ImageView) viewInflate.findViewById(C25727R.id.btnBack);
        c25792w.f98712e = imageView;
        imageView.setVisibility(0);
        c25792w.f98712e.setOnClickListener(this);
        View viewFindViewById = viewInflate.findViewById(C25727R.id.pbSubContentWait);
        c25792w.f98715h = viewFindViewById;
        viewFindViewById.setVisibility(0);
        View viewInflate2 = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) c25792w.f98717j, false);
        c25792w.f98718k = (RelativeLayout) viewInflate2.findViewById(C25727R.id.rlWaitMore);
        ((Button) viewInflate2.findViewById(C25727R.id.btnMore)).setVisibility(8);
        c25792w.f98718k.setVisibility(8);
        c25792w.f98717j.addFooterView(viewInflate2);
        c25792w.f98717j.setTag(c25792w);
        c25792w.f98717j.setFooterDividersEnabled(false);
        c25792w.f98717j.setOnScrollListener(this);
        viewInflate.setTag(c25792w);
        if (isAdd) {
            this.f98648e.addView(viewInflate);
            this.f98662s.add(viewInflate);
        }
        return c25792w;
    }

    /* renamed from: Z5 */
    public void m105316Z5(final C25792w holder) {
        C40575c c40575c = this.f98657n;
        if (c40575c == null || c40575c.m165074b() == null || this.f98657n.m165074b().getLinkhref() == null) {
            return;
        }
        holder.f98718k.setVisibility(0);
        C40360c c40360c = new C40360c(this.f98647d);
        c40360c.mo890t(new C25778i(holder));
        holder.f98721n = c40360c;
        m105313W5();
        c40360c.m163976z(this.f98657n);
        this.f98659p.setHolder(holder);
        C6335d.m22919d().mo22909i(this.f98644a, "has more page!");
        c40360c.m106456f(this.f98657n.m165074b().getLinkhref());
    }

    /* renamed from: a6 */
    public void m105317a6(final C25792w holder, final String path, boolean withAnim, final String isloadingMore) {
        C40360c c40360c = new C40360c(this.f98647d);
        OpdsLibraryInfo opdsLibraryInfoM163016e = this.f98650g.m163016e(C26104j.m106657c(this.f98657n.m165092q()));
        if (opdsLibraryInfoM163016e != null && C26115u.m106829l(opdsLibraryInfoM163016e.getSearchUrl())) {
            m105322k6(holder);
        }
        c40360c.mo890t(new C25782m(isloadingMore, holder, opdsLibraryInfoM163016e));
        m105313W5();
        this.f98657n.m165082j(null);
        c40360c.m163976z(this.f98657n);
        holder.f98713f = c40360c;
        this.f98659p.setHolder(holder);
        C6335d.m22919d().mo22909i(this.f98644a, "load opds site path:" + path);
        this.f98634I = new C25783n(c40360c, path);
        if (withAnim) {
            m105286j6(true);
        } else {
            c40360c.m106456f(path);
        }
    }

    /* renamed from: b6 */
    public boolean m105318b6() {
        boolean zM137136l = C33960f.m137136l(this.f98647d);
        if (!zM137136l) {
            C6518a.m23605j(this.f98647d, C25727R.string.message_no_network).m23623s();
        }
        return !zM137136l;
    }

    /* renamed from: c6 */
    public final void m105319c6(final C25792w holder, Object obj) {
        Map<String, C40573a> map = (Map) obj;
        holder.f98719l.m105357g(map);
        C40573a c40573a = map.get("data");
        if (c40573a != null && c40573a.m165060f() != null && c40573a.m165060f().getLinkhref() != null) {
            c40573a.f147990l = C26104j.m106658d(c40573a.m165060f().getLinkhref());
        }
        if (c40573a == null || c40573a.m165057c() == null || c40573a.m165057c().getLinkhref() == null) {
            return;
        }
        String strM4699h = C3030c.m4699h(String.valueOf(C26104j.m106658d(m105304I5(c40573a))));
        if (C26117w.m106865q(strM4699h) || new File(strM4699h).exists()) {
            return;
        }
        this.f98640O.m105607l(c40573a.m165057c().getLinkhref(), new C25784o(strM4699h, holder));
    }

    /* renamed from: d6 */
    public final void m105320d6(String taskId) {
        C40382f c40382f = null;
        for (C40382f c40382f2 : this.f98639N) {
            if (c40382f2.m163994v().equals(taskId)) {
                c40382f = c40382f2;
            }
        }
        this.f98639N.remove(c40382f);
    }

    /* renamed from: k6 */
    public void m105322k6(C25792w holder) {
        C25790u c25790u = new C25790u();
        c25790u.setHolder(holder);
        this.f98663t.setHolder(holder);
        c25790u.setHandler(this.f98663t);
        c25790u.start();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f98662s.size() <= 1) {
            super.onBackPressed();
            finish();
        } else {
            InterfaceC25799c interfaceC25799c = this.f98634I;
            if (interfaceC25799c != null) {
                interfaceC25799c.mo105330b();
            }
            m105286j6(false);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C40100d c40100d = this.f98658o;
        if (c40100d != null) {
            c40100d.m163024a();
        }
        C40099c c40099c = this.f98650g;
        if (c40099c != null) {
            c40099c.m163012a();
        }
        if (this.f98642Q != null) {
            LocalBroadcastManager.getInstance(this).unregisterReceiver(this.f98642Q);
        }
        C25788s c25788s = this.f98636K;
        if (c25788s != null) {
            this.f98635J.m25059x(String.valueOf(c25788s.f98706a.ssid), this.f98636K);
        }
        this.f98635J.mo25042d();
        List<C40382f> list = this.f98639N;
        if (list != null && list.size() > 0) {
            for (C40382f c40382f : this.f98639N) {
                if (c40382f != null && !c40382f.m106461l()) {
                    c40382f.m106455d(true);
                }
            }
        }
        super.onDestroy();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsSiteActivity$w */
    public class C25792w {

        /* renamed from: a */
        public Button f98708a;

        /* renamed from: b */
        public Link f98709b;

        /* renamed from: c */
        public boolean f98710c;

        /* renamed from: d */
        public ImageView f98711d;

        /* renamed from: e */
        public ImageView f98712e;

        /* renamed from: f */
        public C40360c f98713f;

        /* renamed from: g */
        public boolean f98714g;

        /* renamed from: h */
        public View f98715h;

        /* renamed from: i */
        public TextView f98716i;

        /* renamed from: j */
        public ListView f98717j;

        /* renamed from: k */
        public RelativeLayout f98718k;

        /* renamed from: l */
        public C25801e f98719l;

        /* renamed from: m */
        public int f98720m;

        /* renamed from: n */
        public C40360c f98721n;

        public C25792w() {
            this.f98710c = false;
            this.f98714g = false;
        }

        public /* synthetic */ C25792w(OpdsSiteActivity opdsSiteActivity, HandlerC25779j handlerC25779j) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e6 */
    public void m105279e6(final View vSubContent) {
        m105299C5((C25792w) vSubContent.getTag());
        new Handler().post(new RunnableC25773d(vSubContent));
        this.f98666w = false;
        this.f98662s.remove(vSubContent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public boolean m105297z5(final Book book, String bookUrl) {
        C26112r.m106742X(this);
        if (!C26117w.m106867s(book.ssid)) {
            if (this.f98658o == null) {
                this.f98658o = new C40100d(this);
            }
            for (OpdsLoginInfo opdsLoginInfo : this.f98658o.m163029f()) {
                if (book.bookProtocol.contains(opdsLoginInfo.getMainUrl().substring(opdsLoginInfo.getMainUrl().indexOf(C3734b.f7400h)))) {
                    AbstractC33148h.f127440k = opdsLoginInfo.getUsername();
                    AbstractC33148h.f127441l = opdsLoginInfo.getPassword();
                }
            }
            book.classify = this.f98631F.getString("classify", null);
            book.pdzUrl = bookUrl;
            C25788s c25788s = new C25788s(book);
            this.f98636K = c25788s;
            String str = AbstractC33148h.f127434e;
            String str2 = AbstractC33148h.f127440k;
            String str3 = AbstractC33148h.f127441l;
            this.f98635J.m25049n(book, this.f98629D, c25788s, str, str2, str3);
            C6335d.m22919d().mo22909i(this.f98644a, "beginOPDSDownload " + str + ", " + str2 + ", " + str3);
            return true;
        }
        return false;
    }

    /* renamed from: A5 */
    public final void m105298A5(final Object object, final C25792w holder, final EditText etUsername, final EditText etPasswd) {
        String string = etUsername.getText().toString();
        String string2 = etPasswd.getText().toString();
        if (string != null && string2 != null && !string.equals("") && !string2.equals("")) {
            C6335d.m22919d().mo22909i(this.f98644a, "opds username:" + string + ", password:" + string2);
            this.f98660q = string;
            this.f98661r = string2;
            this.f98658o.m163032j(new OpdsLoginInfo(string, string2, this.f98657n.m165092q(), C26104j.m106657c(this.f98657n.m165092q())));
            if (object != null) {
                if (object instanceof C40573a) {
                    C40573a c40573a = (C40573a) object;
                    m105317a6(m105314X5(), c40573a.m165060f().getLinkhref(), true, null);
                    m105305J5().f98716i.setText(c40573a.m165062h());
                } else if ((object instanceof String) && holder != null) {
                    holder.f98714g = false;
                    holder.f98715h.setVisibility(0);
                    m105317a6(holder, (String) object, false, C40111a.f146200j);
                }
            }
        }
    }

    /* renamed from: I5 */
    public final String m105304I5(C40573a item) {
        if (item.m165057c() != null && item.m165057c().getLinkhref() != null) {
            return item.m165057c().getLinkhref();
        }
        C6335d.m22919d().mo22907e(this.f98644a, "error! book cover url is null!");
        return "";
    }

    /* renamed from: L5 */
    public final String m105307L5(C40573a item) {
        if (item.m165060f() == null || item.m165060f().getLinkhref() == null) {
            return "";
        }
        return item.m165060f().getLinkhref();
    }

    /* renamed from: W5 */
    public void m105313W5() {
        OpdsLoginInfo opdsLoginInfoM105308O5 = m105308O5();
        if (opdsLoginInfoM105308O5 != null) {
            this.f98657n.m165089C(opdsLoginInfoM105308O5.getUsername());
            this.f98657n.m165088B(opdsLoginInfoM105308O5.getPassword());
        } else {
            this.f98657n.m165089C(null);
            this.f98657n.m165088B(null);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i6 */
    public void m105321i6(String message, final Object object, final C25792w holder) {
        View viewM105306K5 = m105306K5();
        ((TextView) viewM105306K5.findViewById(C25727R.id.tvTitle)).setText(C25727R.string.opds_login_title);
        EditText editText = (EditText) viewM105306K5.findViewById(C25727R.id.myedit1);
        EditText editText2 = (EditText) viewM105306K5.findViewById(C25727R.id.myedit2);
        String str = this.f98660q;
        if (str != null) {
            editText.setText(str);
        }
        String str2 = this.f98661r;
        if (str2 != null) {
            editText2.setText(str2);
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f98647d);
        if (message != null && !message.equals("")) {
            customerDialog.setTitle(message);
        }
        customerDialog.m24867L(C25727R.string.yes, new DialogInterfaceOnClickListenerC25774e(object, holder, editText, editText2, customerDialog));
        customerDialog.m24862G(C25727R.string.f98431no, new DialogInterfaceOnClickListenerC25775f(object, holder, customerDialog));
        customerDialog.m24870i(viewM105306K5);
        customerDialog.show();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1026562) {
            if (resultCode == -1 && resultCode == -1 && m105297z5((Book) data.getParcelableExtra(C6606a.f20459a), data.getStringExtra("bookUrl"))) {
                m105282g6(C25727R.string.already_add_to_bookshelf);
                return;
            }
            return;
        }
        if (requestCode == 512 && resultCode == -1 && (stringExtra = data.getStringExtra("searchPath")) != null) {
            m105317a6(m105314X5(), stringExtra, true, null);
            m105305J5().f98716i.setText("搜索结果");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.btnSearch) {
            m105312V5();
        } else if (v11.getId() == C25727R.id.btnBack) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f98647d = this;
        setContentView(C25727R.layout.opds_center);
        this.f98629D = new C6619i(this);
        this.f98630E = new SqliteBookDao(this);
        this.f98631F = getSharedPreferences("ssreader", 0);
        injectViews();
        ArrayList<View> arrayList = new ArrayList<>();
        this.f98662s = arrayList;
        arrayList.add(this.f98651h);
        this.f98667x = AnimationUtils.loadAnimation(this, C25727R.anim.slide_in_right);
        this.f98668y = AnimationUtils.loadAnimation(this, C25727R.anim.slide_out_right);
        this.f98669z = AnimationUtils.loadAnimation(this, C25727R.anim.scale_in_left);
        this.f98626A = AnimationUtils.loadAnimation(this, C25727R.anim.scale_out_left);
        this.f98650g = new C40099c(this.f98647d);
        this.f98657n = new C40575c();
        this.f98663t = new HandlerC25789t(this, null);
        this.f98657n.m165087A(this.f98659p);
        this.f98628C = (OpdsLibraryInfo) getIntent().getParcelableExtra("library");
        C6335d.m22919d().mo22909i("wsg", this.f98628C.getSearchUrl() + " , " + this.f98628C.getMainUrl());
        this.f98657n.m165084l(this.f98628C.getSearchUrl());
        this.f98657n.m165101z(this.f98628C.getMainUrl());
        m105313W5();
        C25792w c25792wM105315Y5 = m105315Y5(false);
        this.f98651h.setTag(c25792wM105315Y5);
        this.f98655l.setTag(c25792wM105315Y5);
        c25792wM105315Y5.f98715h = this.f98656m;
        this.f98654k.setText(this.f98628C.getTitle());
        C25801e c25801e = new C25801e(this.f98647d, new ArrayList(), C25727R.layout.opds_search_book_list_item);
        c25792wM105315Y5.f98719l = c25801e;
        this.f98655l.setAdapter((ListAdapter) c25801e);
        m105317a6(c25792wM105315Y5, this.f98628C.getMainUrl(), false, null);
        this.f98652i.setVisibility(0);
        this.f98655l.setOnScrollListener(this);
        this.f98655l.setOnItemClickListener(this.f98643R);
        this.f98652i.setOnClickListener(this);
        this.f98653j.setOnClickListener(this);
        GestureDetector gestureDetector = new GestureDetector(this, new C25781l(this));
        this.f98649f = gestureDetector;
        this.f98648e.setGestureDetector(gestureDetector);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.superlib.opds.downloaded");
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f98642Q, intentFilter);
        BookDownloadProvider bookDownloadProvider = new BookDownloadProvider();
        this.f98635J = bookDownloadProvider;
        bookDownloadProvider.m25063c(this);
        this.f98639N = new ArrayList();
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
        C25801e c25801e = this.f98633H;
        if (c25801e != null) {
            c25801e.notifyDataSetChanged();
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        C25792w c25792w = (C25792w) view.getTag();
        if (c25792w != null && totalItemCount > 1) {
            if ((firstVisibleItem > 0 || totalItemCount - 1 == c25792w.f98720m) && visibleItemCount + firstVisibleItem == totalItemCount && !c25792w.f98714g) {
                c25792w.f98714g = true;
                m105316Z5(c25792w);
            }
        }
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
