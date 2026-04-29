package com.chaoxing.mobile.resource.p246ui;

import android.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import ax.C2815a;
import bi.C2980e;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.bookshelf.BookShelfFragment;
import com.chaoxing.bookshelf.BookshelfActivity;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.document.Book;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.model.AttStudyRoom;
import com.chaoxing.mobile.attention.model.SharedData;
import com.chaoxing.mobile.attention.model.SharedDataList;
import com.chaoxing.mobile.bookmark.BookmarkListFragment;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.common.LabelHeader;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.AddGroupByQRCodeActivity;
import com.chaoxing.mobile.group.p230ui.ContainerFragmentActivity;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupActivity;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.login.p231ui.InvitationCodeActivity;
import com.chaoxing.mobile.login.p231ui.InvitationCodeFragment;
import com.chaoxing.mobile.main.C16969g;
import com.chaoxing.mobile.main.p235ui.C17117e;
import com.chaoxing.mobile.main.p235ui.C17118f;
import com.chaoxing.mobile.main.p235ui.C17122j;
import com.chaoxing.mobile.main.p235ui.MySubDataSearchActivity;
import com.chaoxing.mobile.resource.C21080a;
import com.chaoxing.mobile.resource.C21096e0;
import com.chaoxing.mobile.resource.C21129h;
import com.chaoxing.mobile.resource.C21227k;
import com.chaoxing.mobile.resource.C21232n;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21249s;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.C21591w;
import com.chaoxing.mobile.resource.C21594z;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.RecommendResource;
import com.chaoxing.mobile.resource.RecommendSubscripData;
import com.chaoxing.mobile.resource.ResCourseFragment;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.SubscribePublicCnt;
import com.chaoxing.mobile.resource.TalentData;
import com.chaoxing.mobile.resource.TalentDataList;
import com.chaoxing.mobile.resource.UseRecordFragment;
import com.chaoxing.mobile.resource.flower.C21120c;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.mobile.resource.market.ResourceMarketFragment;
import com.chaoxing.mobile.resource.p246ui.C21584x;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.mobile.resource.p246ui.HeaderSubscripItemView;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.scan.CaptureISBNLoading;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.util.C22803x0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.subject.C23218i;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.p292ui.OpdsBookDetailActivity;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.scholarship.p293ui.BookDetailActivity;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.MobclickAgent;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import ml.C37770g;
import ml.C37773j;
import org.apache.http.entity.mime.MultipartEntity;
import org.apache.http.entity.mime.content.StringBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1000uv.C40582j;
import p1063wv.C41243d;
import p1135yv.C41778e;
import p1161zl.C41948a;
import p1161zl.C41950c;
import p770mj.C37762k;
import p816oj.C38152b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyAndFriendsSubDataFragment extends ChildFragment implements View.OnClickListener, AdapterView.OnItemClickListener, C21249s.f, ListFooter.InterfaceC26135b, DataLoader.OnCompleteListener {

    /* renamed from: A1 */
    public static final int f78740A1 = 1;

    /* renamed from: B1 */
    public static final int f78741B1 = 4;

    /* renamed from: C1 */
    public static final int f78742C1 = 65440;

    /* renamed from: D1 */
    public static final int f78743D1 = 61409;

    /* renamed from: E1 */
    public static final int f78744E1 = 61410;

    /* renamed from: F1 */
    public static final int f78745F1 = 61411;

    /* renamed from: G1 */
    public static final int f78746G1 = 61412;

    /* renamed from: H1 */
    public static final int f78747H1 = 3846;

    /* renamed from: I1 */
    public static final int f78748I1 = 3847;

    /* renamed from: J1 */
    public static final int f78749J1 = 20;

    /* renamed from: K1 */
    public static final String f78750K1 = "com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment";

    /* renamed from: v1 */
    public static final String f78751v1 = "https://yz4.chaoxing.com/circlemarket/relative?resourceId=%s&cataid=%s";

    /* renamed from: w1 */
    public static final String f78752w1 = "folderId";

    /* renamed from: x1 */
    public static final int f78753x1 = 65520;

    /* renamed from: y1 */
    public static final int f78754y1 = 1;

    /* renamed from: z1 */
    public static final int f78755z1 = 2;

    /* renamed from: A */
    public SharedData f78756A;

    /* renamed from: B */
    public View f78757B;

    /* renamed from: C */
    public Group f78758C;

    /* renamed from: C0 */
    public LabelHeader f78759C0;

    /* renamed from: E */
    public RelativeLayout f78761E;

    /* renamed from: F */
    public CircleImageView f78762F;

    /* renamed from: G */
    public StatisUserDataView f78763G;

    /* renamed from: H */
    public Button f78764H;

    /* renamed from: I */
    public int f78765I;

    /* renamed from: J */
    public UserFlowerData f78766J;

    /* renamed from: K */
    public C41778e f78767K;

    /* renamed from: L */
    public C21120c f78768L;

    /* renamed from: M */
    public C21591w f78769M;

    /* renamed from: N */
    public C21129h f78770N;

    /* renamed from: P */
    public int f78772P;

    /* renamed from: P0 */
    public LabelHeader f78773P0;

    /* renamed from: S */
    public ListFooter f78776S;

    /* renamed from: U */
    public int f78778U;

    /* renamed from: W */
    public int f78781W;

    /* renamed from: Z0 */
    public boolean f78788Z0;

    /* renamed from: a0 */
    public Button f78789a0;

    /* renamed from: a1 */
    public boolean f78790a1;

    /* renamed from: b0 */
    public LabelHeader f78791b0;

    /* renamed from: c0 */
    public HeaderCommonUse f78793c0;

    /* renamed from: g1 */
    public boolean f78798g1;

    /* renamed from: h */
    public Activity f78799h;

    /* renamed from: j */
    public SwipeListView f78803j;

    /* renamed from: k */
    public C21584x f78805k;

    /* renamed from: k1 */
    public int f78806k1;

    /* renamed from: l */
    public TextView f78807l;

    /* renamed from: m */
    public View f78809m;

    /* renamed from: m1 */
    public View f78810m1;

    /* renamed from: n */
    public Button f78811n;

    /* renamed from: n1 */
    public EditText f78812n1;

    /* renamed from: o */
    public Button f78813o;

    /* renamed from: o1 */
    public Button f78814o1;

    /* renamed from: p */
    public SearchBar f78815p;

    /* renamed from: p1 */
    public Button f78816p1;

    /* renamed from: q1 */
    public Animation f78818q1;

    /* renamed from: r1 */
    public Animation f78820r1;

    /* renamed from: s1 */
    public RefreshFolderReceiver f78822s1;

    /* renamed from: t */
    public List<Resource> f78823t;

    /* renamed from: t1 */
    public C21467w0 f78824t1;

    /* renamed from: u */
    public Resource f78825u;

    /* renamed from: v */
    public Resource f78827v;

    /* renamed from: w */
    public ImageView f78828w;

    /* renamed from: y */
    public ArrayList<Group> f78830y;

    /* renamed from: i */
    public Handler f78801i = new Handler();

    /* renamed from: q */
    public C21234p f78817q = new C21234p();

    /* renamed from: r */
    public long f78819r = 0;

    /* renamed from: s */
    public List<Resource> f78821s = new ArrayList();

    /* renamed from: x */
    public int f78829x = 5;

    /* renamed from: z */
    public List<SharedData> f78831z = new ArrayList();

    /* renamed from: D */
    public boolean f78760D = false;

    /* renamed from: O */
    public boolean f78771O = false;

    /* renamed from: Q */
    public int f78774Q = 0;

    /* renamed from: R */
    public List<TalentData> f78775R = new ArrayList();

    /* renamed from: T */
    public int f78777T = 1;

    /* renamed from: V */
    public int f78779V = 1;

    /* renamed from: X */
    public List<Integer> f78783X = new ArrayList();

    /* renamed from: Y */
    public List<Integer> f78785Y = new ArrayList();

    /* renamed from: Z */
    public boolean f78787Z = false;

    /* renamed from: V0 */
    public List<Resource> f78780V0 = new ArrayList();

    /* renamed from: W0 */
    public List<RecommendResource> f78782W0 = new ArrayList();

    /* renamed from: X0 */
    public List<RecommendSubscripData> f78784X0 = new ArrayList();

    /* renamed from: Y0 */
    public C21586v.y f78786Y0 = new C21442k();

    /* renamed from: b1 */
    public C21586v.x f78792b1 = new C21464v();

    /* renamed from: c1 */
    public C21591w.d f78794c1 = new C21435g0();

    /* renamed from: d1 */
    public int f78795d1 = 1;

    /* renamed from: e1 */
    public C21584x.c0 f78796e1 = new C21434g();

    /* renamed from: f1 */
    public InterfaceC24057a f78797f1 = new C21466w();

    /* renamed from: h1 */
    public int f78800h1 = 1;

    /* renamed from: i1 */
    public int f78802i1 = 0;

    /* renamed from: j1 */
    public int f78804j1 = 0;

    /* renamed from: l1 */
    public int f78808l1 = 1;

    /* renamed from: u1 */
    public HeaderSubscripItemView.InterfaceC21407d f78826u1 = new C21449n0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class RefreshFolderReceiver extends BroadcastReceiver {
        public RefreshFolderReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C6335d.m22919d().mo22909i("RefreshReceiver", "has received *********");
            if (MyAndFriendsSubDataFragment.this.isAdded()) {
                MyAndFriendsSubDataFragment.this.m84590Wb();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$a */
    public class C21422a implements AdapterView.OnItemLongClickListener {
        public C21422a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if (position < MyAndFriendsSubDataFragment.this.f78803j.getHeaderViewsCount()) {
                return false;
            }
            if (position - MyAndFriendsSubDataFragment.this.f78803j.getHeaderViewsCount() < MyAndFriendsSubDataFragment.this.f78821s.size()) {
                Object itemAtPosition = parent.getItemAtPosition(position);
                if (itemAtPosition instanceof Resource) {
                    MyAndFriendsSubDataFragment.this.m84648ub(((Resource) itemAtPosition).getTopsign() == 1 ? 1 : 0);
                }
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$a0 */
    public class DialogInterfaceOnClickListenerC21423a0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21423a0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MyAndFriendsSubDataFragment.this.m84544Gb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$b */
    public class C21424b implements InterfaceC24110v {
        public C21424b() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            MyAndFriendsSubDataFragment.this.f78803j.m107220N();
            MyAndFriendsSubDataFragment.this.startActivity(new Intent(MyAndFriendsSubDataFragment.this.f78799h, (Class<?>) SystemAppActivity.class));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$b0 */
    public class DialogInterfaceOnClickListenerC21425b0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f78836a;

        public DialogInterfaceOnClickListenerC21425b0(final CustomerDialog val$cd) {
            this.f78836a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f78836a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$c */
    public class C21426c implements C21584x.d0 {
        public C21426c() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.d0
        /* renamed from: a */
        public void mo84704a(SharedData user) {
            Intent intent = new Intent(MyAndFriendsSubDataFragment.this.f78799h, (Class<?>) ContainerFragmentActivity.class);
            intent.putExtra("class", HisSubscripeDataFragment.class.getName());
            Bundle bundle = new Bundle();
            bundle.putString("uid", user.getUid() + "");
            bundle.putString("name", user.getUname());
            intent.putExtra("data", bundle);
            MyAndFriendsSubDataFragment.this.f78799h.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$c0 */
    public class DialogInterfaceOnClickListenerC21427c0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f78839a;

        public DialogInterfaceOnClickListenerC21427c0(final Resource val$item) {
            this.f78839a = val$item;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MyAndFriendsSubDataFragment.this.f78803j.m107220N();
            MyAndFriendsSubDataFragment.this.m84591Wc(this.f78839a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$d */
    public class C21428d implements C21584x.g0 {
        public C21428d() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.g0
        /* renamed from: a */
        public void mo84456a(String keyId, Object resourceObj, String cataId) {
            MyAndFriendsSubDataFragment.this.m84632nc(keyId, resourceObj, cataId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$d0 */
    public class C21429d0 extends C2815a<List<SubscribePublicCnt>> {
        public C21429d0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$e */
    public class C21430e implements C21584x.w {
        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.w
        /* renamed from: a */
        public void mo84705a(int type) {
            if (type == 0) {
                MyAndFriendsSubDataFragment.this.f78776S.setLoadEnable(true);
                MyAndFriendsSubDataFragment.this.f78774Q = 0;
                MyAndFriendsSubDataFragment.this.f78787Z = false;
                if (MyAndFriendsSubDataFragment.this.f78808l1 >= 1) {
                    MyAndFriendsSubDataFragment.this.m84685Xb(true);
                }
                MyAndFriendsSubDataFragment.this.f78805k.notifyDataSetChanged();
                if (MyAndFriendsSubDataFragment.this.f78785Y.isEmpty() && !MyAndFriendsSubDataFragment.this.f78782W0.isEmpty()) {
                    MyAndFriendsSubDataFragment.this.f78776S.m107019e();
                    return;
                } else {
                    MyAndFriendsSubDataFragment.this.f78776S.setLoadEnable(true);
                    MyAndFriendsSubDataFragment.this.f78776S.m107024j();
                    return;
                }
            }
            if (type == 1) {
                MyAndFriendsSubDataFragment.this.f78776S.setLoadEnable(true);
                MyAndFriendsSubDataFragment.this.f78774Q = 1;
                MyAndFriendsSubDataFragment.this.f78805k.notifyDataSetChanged();
                if (MyAndFriendsSubDataFragment.this.f78831z.size() < MyAndFriendsSubDataFragment.this.f78806k1 || MyAndFriendsSubDataFragment.this.f78831z.isEmpty()) {
                    MyAndFriendsSubDataFragment.this.f78776S.m107024j();
                    return;
                } else {
                    MyAndFriendsSubDataFragment.this.f78776S.m107019e();
                    return;
                }
            }
            if (type == 2) {
                MyAndFriendsSubDataFragment.this.f78774Q = 2;
                MyAndFriendsSubDataFragment.this.f78787Z = false;
                if (MyAndFriendsSubDataFragment.this.f78795d1 >= 1) {
                    MyAndFriendsSubDataFragment.this.m84687Zb(true);
                }
                MyAndFriendsSubDataFragment.this.f78805k.notifyDataSetChanged();
                if (MyAndFriendsSubDataFragment.this.f78783X.isEmpty() && !MyAndFriendsSubDataFragment.this.f78775R.isEmpty()) {
                    MyAndFriendsSubDataFragment.this.f78776S.m107019e();
                } else {
                    MyAndFriendsSubDataFragment.this.f78776S.setLoadEnable(true);
                    MyAndFriendsSubDataFragment.this.f78776S.m107024j();
                }
            }
        }

        public C21430e() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.w
        /* renamed from: b */
        public int mo84706b() {
            return MyAndFriendsSubDataFragment.this.f78774Q;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$e0 */
    public class C21431e0 implements TextView.OnEditorActionListener {
        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
                MyAndFriendsSubDataFragment.this.m84535Dc();
            }
            return true;
        }

        public C21431e0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$f */
    public class C21432f implements AbsListView.OnScrollListener {
        public C21432f() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (firstVisibleItem == 0) {
                MyAndFriendsSubDataFragment.this.f78829x = visibleItemCount;
            }
            if (firstVisibleItem > MyAndFriendsSubDataFragment.this.f78829x * 7) {
                MyAndFriendsSubDataFragment.this.f78828w.setVisibility(0);
            } else {
                MyAndFriendsSubDataFragment.this.f78828w.setVisibility(8);
            }
            int iM84540Fb = MyAndFriendsSubDataFragment.this.m84540Fb(firstVisibleItem);
            if (iM84540Fb != -1 && iM84540Fb > MyAndFriendsSubDataFragment.this.f78765I * 3 && C16969g.m65746l().m65750D(MyAndFriendsSubDataFragment.this.f78799h)) {
                C16969g.m65746l().m65747A(0);
                C16969g.m65746l().m65766m();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState != 0 || AccountManager.m97946E().m98012c0()) {
                return;
            }
            MyAndFriendsSubDataFragment.this.m84691dc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$f0 */
    public class C21433f0 extends TimerTask {
        public C21433f0() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ((InputMethodManager) MyAndFriendsSubDataFragment.this.getActivity().getSystemService("input_method")).showSoftInput(MyAndFriendsSubDataFragment.this.f78812n1, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$g */
    public class C21434g implements C21584x.c0 {
        public C21434g() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.c0
        /* renamed from: a */
        public int mo84457a(long cfId) {
            return MyAndFriendsSubDataFragment.this.f78769M.m85357o(cfId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$g0 */
    public class C21435g0 implements C21591w.d {
        public C21435g0() {
        }

        @Override // com.chaoxing.mobile.resource.C21591w.d
        public void onUpdate() {
            if (!MyAndFriendsSubDataFragment.this.isAdded() || MyAndFriendsSubDataFragment.this.f78805k == null) {
                return;
            }
            MyAndFriendsSubDataFragment.this.f78805k.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$h */
    public class AsyncTaskC21436h extends AsyncTask<String, Void, Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Boolean doInBackground(String[] params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolDoInBackground2 = doInBackground2(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolDoInBackground2;
        }

        public AsyncTaskC21436h() {
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Boolean doInBackground2(String... params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM106677j = C26107m.m106677j(String.format(C40492a.m164802m2(), params[0]));
                if (strM106677j != null) {
                    Boolean boolValueOf = Boolean.valueOf(new JSONObject(strM106677j).optBoolean("succ"));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return boolValueOf;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean b11) {
            super.onPostExecute((AsyncTaskC21436h) b11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$h0 */
    public class C21437h0 implements InterfaceC24110v {
        public C21437h0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            MyAndFriendsSubDataFragment.this.f20927g.mo24543i7(BookmarkListFragment.m32248C9());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$i */
    public class C21438i implements DialogC21578r.h {

        /* renamed from: a */
        public final /* synthetic */ int f78849a;

        public C21438i(final int val$position) {
            this.f78849a = val$position;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
        /* renamed from: a */
        public void mo44002a(long folderId, Resource folder) {
            if (folderId == -1 || folderId == MyAndFriendsSubDataFragment.this.f78825u.getCfid()) {
                return;
            }
            MyAndFriendsSubDataFragment.this.f78825u.setCfid(folderId);
            MyAndFriendsSubDataFragment.this.f78825u.setOrder(C37773j.m155402w(MyAndFriendsSubDataFragment.this.f78799h).m155423x());
            MyAndFriendsSubDataFragment.this.f78821s.remove(this.f78849a);
            MyAndFriendsSubDataFragment.this.f78770N.m83508c(AccountManager.m97946E().m97969F(), MyAndFriendsSubDataFragment.this.f78769M, folderId, MyAndFriendsSubDataFragment.this.f78825u);
            MyAndFriendsSubDataFragment.this.f78825u.setOrder(C37773j.m155402w(MyAndFriendsSubDataFragment.this.f78799h).m155423x());
            C37773j.m155402w(MyAndFriendsSubDataFragment.this.f78799h).m155403A(MyAndFriendsSubDataFragment.this.f78825u);
            if (MyAndFriendsSubDataFragment.this.isAdded()) {
                C6518a.m23606k(MyAndFriendsSubDataFragment.this.f78799h, "操作成功").m23623s();
                C41950c.m169863q(MyAndFriendsSubDataFragment.this.f78799h, System.currentTimeMillis());
                C41950c.m169864r(MyAndFriendsSubDataFragment.this.f78799h, System.currentTimeMillis());
                MyAndFriendsSubDataFragment.this.m84653wb();
            }
            C21096e0 c21096e0 = new C21096e0();
            c21096e0.m83250w(true);
            c21096e0.m106456f(C21883s.m86766L5(MyAndFriendsSubDataFragment.this.f78799h, folderId, MyAndFriendsSubDataFragment.this.f78825u.getKey(), MyAndFriendsSubDataFragment.this.f78825u.getCataid()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$i0 */
    public class C21439i0 implements C22803x0.c {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f78851a;

        /* renamed from: b */
        public final /* synthetic */ String f78852b;

        /* renamed from: c */
        public final /* synthetic */ String f78853c;

        /* renamed from: d */
        public final /* synthetic */ String f78854d;

        public C21439i0(final CustomerDialog val$dialog, final String val$name, final String val$appName, final String val$path) {
            this.f78851a = val$dialog;
            this.f78852b = val$name;
            this.f78853c = val$appName;
            this.f78854d = val$path;
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        /* renamed from: a */
        public void mo756a(File[] files) throws Throwable {
            MyAndFriendsSubDataFragment.this.f78771O = false;
            MyAndFriendsSubDataFragment.this.m84650vb(this.f78852b);
            MyAndFriendsSubDataFragment.this.m84692ic(this.f78852b, this.f78853c);
            this.f78851a.dismiss();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onError() {
            MyAndFriendsSubDataFragment.this.f78771O = false;
            MyAndFriendsSubDataFragment.this.m84672Kc(this.f78854d, this.f78852b, this.f78853c);
            this.f78851a.dismiss();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onStart() {
            MyAndFriendsSubDataFragment.this.f78771O = true;
            this.f78851a.show();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onProgress(int progress) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$j */
    public class C21440j implements DialogC21578r.j {
        public C21440j() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.j
        /* renamed from: a */
        public void mo84374a() {
            MyAndFriendsSubDataFragment.this.m84653wb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$j0 */
    public class DialogInterfaceOnClickListenerC21441j0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f78857a;

        /* renamed from: b */
        public final /* synthetic */ String f78858b;

        /* renamed from: c */
        public final /* synthetic */ String f78859c;

        public DialogInterfaceOnClickListenerC21441j0(final String val$path, final String val$name, final String val$appName) {
            this.f78857a = val$path;
            this.f78858b = val$name;
            this.f78859c = val$appName;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MyAndFriendsSubDataFragment.this.m84684Vc(this.f78857a, this.f78858b, this.f78859c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$k */
    public class C21442k implements C21586v.y {
        public C21442k() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.y
        /* renamed from: b */
        public void mo65714b() {
            if (MyAndFriendsSubDataFragment.this.m24547l9()) {
                return;
            }
            MyAndFriendsSubDataFragment.this.m84590Wb();
        }

        @Override // com.chaoxing.mobile.resource.C21586v.y
        /* renamed from: c */
        public void mo65715c() {
            if (MyAndFriendsSubDataFragment.this.m24547l9()) {
                return;
            }
            MyAndFriendsSubDataFragment.this.m84590Wb();
        }

        @Override // com.chaoxing.mobile.resource.C21586v.y
        /* renamed from: a */
        public void mo65713a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$k0 */
    public class C21443k0 implements InterfaceC24110v {
        public C21443k0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            Intent intent = new Intent(MyAndFriendsSubDataFragment.this.getActivity(), (Class<?>) ContainerFragmentActivity.class);
            intent.putExtra("class", UseRecordFragment.class.getName());
            MyAndFriendsSubDataFragment.this.f78799h.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$l */
    public class C21444l implements C21586v.c0 {

        /* renamed from: a */
        public final /* synthetic */ Resource f78863a;

        public C21444l(final Resource val$resource) {
            this.f78863a = val$resource;
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        /* renamed from: b */
        public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
            if (status) {
                if (C26117w.m106852d(this.f78863a.getCataid(), "100000017")) {
                    C6518a.m23606k(MyAndFriendsSubDataFragment.this.getActivity(), "操作成功").m23623s();
                    return;
                }
                if (!C26117w.m106852d(this.f78863a.getCataid(), "100000001") || ResourceClassBridge.m82686e(this.f78863a.getContent()) == null || !ResourceClassBridge.m82686e(this.f78863a.getContent()).equals(AccountManager.m97946E().m97969F().getPuid())) {
                    C6518a.m23605j(MyAndFriendsSubDataFragment.this.getActivity(), C8207R.string.cancel_subscription).m23623s();
                    return;
                }
                C6518a.m23606k(MyAndFriendsSubDataFragment.this.getActivity(), "操作成功").m23623s();
                Resource resource = resourceList.get(0);
                MyAndFriendsSubDataFragment.this.m84659zb(resource.getCataid(), resource.getKey());
            }
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        /* renamed from: a */
        public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$l0 */
    public class C21445l0 implements InterfaceC24110v {
        public C21445l0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            Intent intent = new Intent(MyAndFriendsSubDataFragment.this.getActivity(), (Class<?>) ContainerFragmentActivity.class);
            intent.putExtra("class", ResCourseFragment.class.getName());
            Bundle bundle = new Bundle();
            bundle.putInt("toolBar", 1);
            bundle.putInt("mode", 26928);
            intent.putExtra("data", bundle);
            MyAndFriendsSubDataFragment.this.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$m */
    public class RunnableC21446m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21446m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MyAndFriendsSubDataFragment.this.f78803j.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$m0 */
    public class C21447m0 implements InterfaceC24110v {
        public C21447m0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            CloudParams cloudParams = new CloudParams();
            cloudParams.setFolderEnable(1);
            cloudParams.setTitleClickAble(0);
            cloudParams.setCloudType(0);
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39759b(MyAndFriendsSubDataFragment.this.getContext(), cloudParams);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$n */
    public class C21448n extends C17122j {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$n$a */
        public class a implements InterfaceC24110v {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                MyAndFriendsSubDataFragment.this.m84585Uc();
            }
        }

        public C21448n() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: a */
        public void mo66335a() {
            MyAndFriendsSubDataFragment.this.m84680Rc();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: b */
        public void mo66336b() {
            MyAndFriendsSubDataFragment.this.m84661Ab();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: c */
        public void mo66337c() {
            MyAndFriendsSubDataFragment.this.m84550Ib();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: d */
        public void mo66338d() {
            MyAndFriendsSubDataFragment.this.m24553s9(new Intent(MyAndFriendsSubDataFragment.this.f78799h, (Class<?>) SortSubResourceFragment.class), 2);
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: e */
        public void mo66339e() {
            MyAndFriendsSubDataFragment.this.m84612fc();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: f */
        public void mo66340f() {
            MyAndFriendsSubDataFragment.this.m84648ub(0);
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: g */
        public void mo66284g() {
            MyAndFriendsSubDataFragment.this.m84664Cc();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: h */
        public void mo66341h() {
            MyAndFriendsSubDataFragment.this.m84697pc();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: i */
        public void mo66342i() {
            MyAndFriendsSubDataFragment.this.m84578Sc();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: k */
        public void mo66344k() {
            MyAndFriendsSubDataFragment.this.m84573Qc();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: m */
        public void mo66345m() {
            MyAndFriendsSubDataFragment.this.m84570Pc();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: l */
        public void mo66285l() {
            AccountManager.m97946E().m98008Y0(MyAndFriendsSubDataFragment.this, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$n0 */
    public class C21449n0 implements HeaderSubscripItemView.InterfaceC21407d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$n0$a */
        public class a implements InterfaceC24110v {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                MyAndFriendsSubDataFragment.this.m84695mc();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$n0$b */
        public class b implements InterfaceC24110v {
            public b() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                MyAndFriendsSubDataFragment.this.m84609ec();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$n0$c */
        public class c implements InterfaceC24110v {
            public c() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                MyAndFriendsSubDataFragment.this.m84615gc();
            }
        }

        public C21449n0() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.HeaderSubscripItemView.InterfaceC21407d
        /* renamed from: c */
        public void mo84479c() {
            MyAndFriendsSubDataFragment.this.m84694lc();
        }

        @Override // com.chaoxing.mobile.resource.p246ui.HeaderSubscripItemView.InterfaceC21407d
        /* renamed from: a */
        public void mo84477a() {
            AccountManager.m97946E().m98008Y0(MyAndFriendsSubDataFragment.this, new b());
        }

        @Override // com.chaoxing.mobile.resource.p246ui.HeaderSubscripItemView.InterfaceC21407d
        /* renamed from: b */
        public void mo84478b() {
            AccountManager.m97946E().m98008Y0(MyAndFriendsSubDataFragment.this, new a());
        }

        @Override // com.chaoxing.mobile.resource.p246ui.HeaderSubscripItemView.InterfaceC21407d
        /* renamed from: d */
        public void mo84480d() {
            AccountManager.m97946E().m98008Y0(MyAndFriendsSubDataFragment.this, new c());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$o */
    public class C21450o implements InterfaceC24110v {
        public C21450o() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(22);
            AttStudyRoom attStudyRoom = new AttStudyRoom();
            attStudyRoom.setUid(AccountManager.m97946E().m97969F().getUid());
            attStudyRoom.setpUid(AccountManager.m97946E().m97969F().getPuid());
            attStudyRoom.setUserName(AccountManager.m97946E().m97969F().getName());
            sourceData.setAttStudyRoom(attStudyRoom);
            C13449m.m51823M(MyAndFriendsSubDataFragment.this.f78799h, sourceData);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$o0 */
    public class ViewOnClickListenerC21451o0 implements View.OnClickListener {
        public ViewOnClickListenerC21451o0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyAndFriendsSubDataFragment.this.m84695mc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$p */
    public class C21452p implements InterfaceC24110v {

        /* renamed from: a */
        public final /* synthetic */ int f78875a;

        public C21452p(final int val$editMode) {
            this.f78875a = val$editMode;
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            Intent intent = new Intent(MyAndFriendsSubDataFragment.this.f78799h, (Class<?>) EditSubResourceFragment.class);
            Bundle bundle = new Bundle();
            bundle.putLong("folderId", -1L);
            bundle.putInt("editMode", this.f78875a);
            intent.putExtras(bundle);
            MyAndFriendsSubDataFragment.this.m24552r9(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$p0 */
    public class ViewOnClickListenerC21453p0 implements View.OnClickListener {
        public ViewOnClickListenerC21453p0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyAndFriendsSubDataFragment.this.m84696oc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$q */
    public class C21454q implements InterfaceC24110v {
        public C21454q() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            Intent intent = new Intent(MyAndFriendsSubDataFragment.this.getActivity(), (Class<?>) CreateSubjectActivity.class);
            intent.putExtra("type", CreateSubjectActivity.f78502A);
            MyAndFriendsSubDataFragment.this.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$q0 */
    public class ViewOnClickListenerC21455q0 implements View.OnClickListener {
        public ViewOnClickListenerC21455q0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyAndFriendsSubDataFragment.this.m84625kc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$r */
    public class C21456r implements InterfaceC24110v {
        public C21456r() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            Intent intent = new Intent(MyAndFriendsSubDataFragment.this.f78799h, (Class<?>) WebAppCommonViewer.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(2);
            webViewerParams.setUrl(C40492a.m164795l0());
            webViewerParams.setTitle("新建课程");
            intent.putExtra("webViewerParams", webViewerParams);
            MyAndFriendsSubDataFragment.this.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$r0 */
    public class ViewOnClickListenerC21457r0 implements View.OnClickListener {
        public ViewOnClickListenerC21457r0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyAndFriendsSubDataFragment.this.m84694lc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$s */
    public class C21458s implements InterfaceC24110v {
        public C21458s() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            MyAndFriendsSubDataFragment.this.startActivity(new Intent(MyAndFriendsSubDataFragment.this.getActivity(), (Class<?>) CreateNewGroupActivity.class));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$s0 */
    public class ViewOnClickListenerC21459s0 implements View.OnClickListener {
        public ViewOnClickListenerC21459s0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyAndFriendsSubDataFragment.this.m84615gc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$t */
    public class C21460t implements InterfaceC24110v {
        public C21460t() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            MyAndFriendsSubDataFragment.this.startActivity(new Intent(MyAndFriendsSubDataFragment.this.getActivity(), (Class<?>) CreateFolderActivity.class));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$t0 */
    public class ViewOnClickListenerC21461t0 implements View.OnClickListener {
        public ViewOnClickListenerC21461t0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyAndFriendsSubDataFragment.this.m84670Jb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$u */
    public class C21462u implements InterfaceC24110v {
        public C21462u() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            MyAndFriendsSubDataFragment.this.getActivity().startActivityForResult(new Intent(MyAndFriendsSubDataFragment.this.getActivity(), (Class<?>) MySubDataSearchActivity.class), 65520);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$u0 */
    public class C21463u0 implements LoaderManager.LoaderCallbacks<TData<SharedDataList>> {

        /* renamed from: a */
        public boolean f78887a;

        public C21463u0(boolean isRefresh) {
            this.f78887a = isRefresh;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<SharedDataList>> loader, TData<SharedDataList> data) {
            MyAndFriendsSubDataFragment.this.getLoaderManager().destroyLoader(1);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = MyAndFriendsSubDataFragment.this.f78799h.getString(C25727R.string.exception_data_get_error);
                }
                C6518a.m23606k(MyAndFriendsSubDataFragment.this.f78799h, errorMsg).m23623s();
                if (MyAndFriendsSubDataFragment.this.f78774Q == 1) {
                    MyAndFriendsSubDataFragment.this.f78776S.setLoadEnable(true);
                    MyAndFriendsSubDataFragment.this.f78776S.m107021g();
                    return;
                }
                return;
            }
            MyAndFriendsSubDataFragment.this.m84676Nb();
            if (data.getData() == null) {
                MyAndFriendsSubDataFragment.this.f78776S.setLoadEnable(true);
                MyAndFriendsSubDataFragment.this.f78776S.m107020f(MyAndFriendsSubDataFragment.this.f78799h.getString(C8207R.string.bookCollections_noFirendCollections));
                return;
            }
            if (data.getData().getList() != null && !data.getData().getList().isEmpty()) {
                MyAndFriendsSubDataFragment.this.f78806k1 = data.getData().getAllCount();
                if (this.f78887a) {
                    MyAndFriendsSubDataFragment.this.f78831z.clear();
                }
                MyAndFriendsSubDataFragment.this.f78831z.addAll(data.getData().getList());
                MyAndFriendsSubDataFragment.this.f78805k.notifyDataSetChanged();
            }
            if (MyAndFriendsSubDataFragment.this.f78774Q == 1) {
                MyAndFriendsSubDataFragment.this.f78776S.setLoadEnable(true);
                if (MyAndFriendsSubDataFragment.this.f78831z.size() < MyAndFriendsSubDataFragment.this.f78806k1) {
                    MyAndFriendsSubDataFragment.this.f78776S.m107021g();
                } else if (data.getData().getList() == null && MyAndFriendsSubDataFragment.this.f78831z.isEmpty()) {
                    MyAndFriendsSubDataFragment.this.f78776S.m107020f(MyAndFriendsSubDataFragment.this.f78799h.getString(C8207R.string.bookCollections_noFirendCollections));
                } else {
                    MyAndFriendsSubDataFragment.this.f78776S.m107019e();
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<SharedDataList>> onCreateLoader(int id2, Bundle args) {
            return new DepDataLoader(MyAndFriendsSubDataFragment.this.f78799h, args, SharedDataList.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<SharedDataList>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$v */
    public class C21464v implements C21586v.x {
        public C21464v() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.x
        /* renamed from: b */
        public void mo84373b(long folderId, List<Resource> resourceList, Account user) {
            MyAndFriendsSubDataFragment.this.f78790a1 = false;
            if (MyAndFriendsSubDataFragment.this.m24547l9() || MyAndFriendsSubDataFragment.this.f78805k == null) {
                resourceList.clear();
                return;
            }
            if (Objects.equals(user.getPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                synchronized (MyAndFriendsSubDataFragment.class) {
                    try {
                        MyAndFriendsSubDataFragment.this.f78821s.clear();
                        MyAndFriendsSubDataFragment.this.f78821s.addAll(resourceList);
                        if (!AccountManager.m97946E().m98012c0()) {
                            MyAndFriendsSubDataFragment.this.f78821s.add(MyAndFriendsSubDataFragment.this.f78827v);
                        }
                        MyAndFriendsSubDataFragment.this.f78805k.notifyDataSetChanged();
                        resourceList.clear();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                MyAndFriendsSubDataFragment myAndFriendsSubDataFragment = MyAndFriendsSubDataFragment.this;
                myAndFriendsSubDataFragment.f78780V0 = C37770g.m155356m(myAndFriendsSubDataFragment.f78799h).m155363l(AccountManager.m97946E().m97969F().getUid(), "100000009", "-1");
                MyAndFriendsSubDataFragment.this.f78821s.addAll(0, MyAndFriendsSubDataFragment.this.f78780V0);
                if (MyAndFriendsSubDataFragment.this.f78780V0.size() == 4) {
                    MyAndFriendsSubDataFragment.this.f78773P0.m41454a();
                } else {
                    MyAndFriendsSubDataFragment.this.f78773P0.m41458e();
                }
                MyAndFriendsSubDataFragment.this.f78772P += MyAndFriendsSubDataFragment.this.f78821s.size();
                MyAndFriendsSubDataFragment.this.f78805k.notifyDataSetChanged();
                MyAndFriendsSubDataFragment.this.f78769M.m85361s(MyAndFriendsSubDataFragment.this.f78799h);
                if (MyAndFriendsSubDataFragment.this.f78788Z0) {
                    return;
                }
                MyAndFriendsSubDataFragment.this.f78788Z0 = true;
                MyAndFriendsSubDataFragment.this.m84584Ub();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21586v.x
        /* renamed from: a */
        public void mo84372a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$v0 */
    public class C21465v0 implements C21584x.e0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$v0$a */
        public class a implements C21586v.c0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: b */
            public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
                MyAndFriendsSubDataFragment.this.f78805k.notifyDataSetChanged();
                C6518a.m23606k(MyAndFriendsSubDataFragment.this.getActivity(), message).m23623s();
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            public void onStart() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: a */
            public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$v0$b */
        public class b implements C21594z.f {
            public b() {
            }

            @Override // com.chaoxing.mobile.resource.C21594z.f
            /* renamed from: a */
            public void mo84711a(int status, String message) {
                MyAndFriendsSubDataFragment.this.f78809m.setVisibility(8);
                MyAndFriendsSubDataFragment.this.f78805k.notifyDataSetChanged();
                C6518a.m23606k(MyAndFriendsSubDataFragment.this.getActivity(), message).m23623s();
            }

            @Override // com.chaoxing.mobile.resource.C21594z.f
            public void onStart() {
                MyAndFriendsSubDataFragment.this.f78809m.setVisibility(0);
            }
        }

        public C21465v0() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.e0
        /* renamed from: a */
        public RecommendSubscripData mo84708a(Resource resource) {
            for (RecommendSubscripData recommendSubscripData : MyAndFriendsSubDataFragment.this.f78784X0) {
                if (C26117w.m106852d(resource.getKey(), recommendSubscripData.getMooc_courseId())) {
                    return recommendSubscripData;
                }
            }
            return null;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.e0
        /* renamed from: c */
        public void mo84710c(Resource resource) {
            new C21594z().m85402d(MyAndFriendsSubDataFragment.this.getActivity(), resource, new b());
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.e0
        /* renamed from: b */
        public void mo84709b(final Resource resource) {
            C21586v.m85230F().m85280i0(MyAndFriendsSubDataFragment.this.getActivity(), resource, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$w */
    public class C21466w extends C24062c0 {
        public C21466w() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            MyAndFriendsSubDataFragment.this.f78788Z0 = false;
            MyAndFriendsSubDataFragment.this.m84668Hc();
            MyAndFriendsSubDataFragment.this.m84590Wb();
            MyAndFriendsSubDataFragment.this.f78776S.setLoadEnable(true);
            MyAndFriendsSubDataFragment.this.f78776S.m107024j();
            if (MyAndFriendsSubDataFragment.this.f78793c0 != null) {
                MyAndFriendsSubDataFragment.this.f78793c0.m84469c();
            }
            if (MyAndFriendsSubDataFragment.this.f78759C0 != null) {
                MyAndFriendsSubDataFragment.this.f78759C0.m41458e();
            }
            if (MyAndFriendsSubDataFragment.this.f78791b0 != null) {
                MyAndFriendsSubDataFragment.this.f78791b0.m41458e();
            }
            if (MyAndFriendsSubDataFragment.this.f78773P0 != null) {
                MyAndFriendsSubDataFragment.this.f78773P0.m41458e();
            }
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
            MyAndFriendsSubDataFragment.this.f78788Z0 = false;
            if (MyAndFriendsSubDataFragment.this.f78793c0 != null) {
                MyAndFriendsSubDataFragment.this.f78793c0.m84467a();
            }
            if (MyAndFriendsSubDataFragment.this.f78759C0 != null) {
                MyAndFriendsSubDataFragment.this.f78759C0.m41454a();
            }
            if (MyAndFriendsSubDataFragment.this.f78791b0 != null) {
                MyAndFriendsSubDataFragment.this.f78791b0.m41454a();
            }
            if (MyAndFriendsSubDataFragment.this.f78791b0 != null) {
                MyAndFriendsSubDataFragment.this.f78791b0.m41454a();
            }
            if (MyAndFriendsSubDataFragment.this.f78773P0 != null) {
                MyAndFriendsSubDataFragment.this.f78773P0.m41454a();
            }
            MyAndFriendsSubDataFragment.this.f78821s.clear();
            MyAndFriendsSubDataFragment.this.f78831z.clear();
            MyAndFriendsSubDataFragment.this.f78775R.clear();
            MyAndFriendsSubDataFragment.this.f78795d1 = 1;
            MyAndFriendsSubDataFragment.this.f78783X.clear();
            MyAndFriendsSubDataFragment.this.f78785Y.clear();
            MyAndFriendsSubDataFragment.this.f78777T = 1;
            MyAndFriendsSubDataFragment.this.f78778U = 0;
            MyAndFriendsSubDataFragment.this.f78779V = 1;
            MyAndFriendsSubDataFragment.this.f78781W = 0;
            MyAndFriendsSubDataFragment.this.f78787Z = false;
            MyAndFriendsSubDataFragment.this.f78776S.setLoadEnable(false);
            MyAndFriendsSubDataFragment.this.f78805k.notifyDataSetChanged();
            MyAndFriendsSubDataFragment.this.m84590Wb();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$w0 */
    public class C21467w0 extends BroadcastReceiver {
        public C21467w0() {
        }

        public /* synthetic */ C21467w0(MyAndFriendsSubDataFragment myAndFriendsSubDataFragment, C21442k c21442k) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (MyAndFriendsSubDataFragment.this.isAdded() && C26117w.m106852d(SystemAppActivity.f79240j, intent.getAction())) {
                MyAndFriendsSubDataFragment.this.m84590Wb();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$x */
    public class C21468x implements InterfaceC24110v {

        /* renamed from: a */
        public final /* synthetic */ SharedData f78895a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$x$a */
        public class a implements InterfaceC24110v {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                Bundle bundle = new Bundle();
                bundle.putInt("type", 6);
                bundle.putString(C41948a.a.f152335q, C21468x.this.f78895a.getInterfdetailurl());
                Intent intent = new Intent(MyAndFriendsSubDataFragment.this.f78799h, (Class<?>) BookDetailActivity.class);
                intent.putExtras(bundle);
                MyAndFriendsSubDataFragment.this.f78799h.startActivity(intent);
                MyAndFriendsSubDataFragment.this.f78756A = null;
            }
        }

        public C21468x(final SharedData val$itemData) {
            this.f78895a = val$itemData;
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            AccountManager.m97946E().m98038u0(1, MyAndFriendsSubDataFragment.this, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$x0 */
    public class C21469x0 implements C21584x.b0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$x0$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                MyAndFriendsSubDataFragment.this.f78803j.m107220N();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$x0$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ Resource f78900a;

            public b(final Resource val$item) {
                this.f78900a = val$item;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                MyAndFriendsSubDataFragment.this.f78803j.m107220N();
                MyAndFriendsSubDataFragment.this.m84591Wc(this.f78900a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$x0$c */
        public class c implements InterfaceC24110v {

            /* renamed from: a */
            public final /* synthetic */ Resource f78902a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$x0$c$a */
            public class a implements C21586v.c0 {
                public a() {
                }

                @Override // com.chaoxing.mobile.resource.C21586v.c0
                /* renamed from: b */
                public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
                    if (status) {
                        C6518a.m23606k(MyAndFriendsSubDataFragment.this.f78799h, message).m23623s();
                    }
                }

                @Override // com.chaoxing.mobile.resource.C21586v.c0
                public void onStart() {
                }

                @Override // com.chaoxing.mobile.resource.C21586v.c0
                /* renamed from: a */
                public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
                }
            }

            public c(final Resource val$resource) {
                this.f78902a = val$resource;
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                if (C16758f.m64957a(MyAndFriendsSubDataFragment.this.getContext(), false)) {
                    C21586v.m85230F().m85280i0(MyAndFriendsSubDataFragment.this.getActivity(), this.f78902a, new a());
                }
            }
        }

        public C21469x0() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: a */
        public void mo84458a() {
            new Resource().setCataid(C21232n.f78071J);
            C21234p unused = MyAndFriendsSubDataFragment.this.f78817q;
            MobclickAgent.onEvent(MyAndFriendsSubDataFragment.this.f78799h, "getIntoSharedResource");
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: b */
        public void mo84459b(int position, Resource item) {
            C21572l.m85067e(MyAndFriendsSubDataFragment.this.f78799h, item);
            MyAndFriendsSubDataFragment.this.f78803j.m107220N();
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: c */
        public void mo84460c() {
            MyAndFriendsSubDataFragment.this.f78787Z = false;
            if (MyAndFriendsSubDataFragment.this.f78774Q == 0) {
                MyAndFriendsSubDataFragment.this.m84685Xb(true);
            } else if (MyAndFriendsSubDataFragment.this.f78774Q == 1) {
                MyAndFriendsSubDataFragment.this.m84683Vb(true);
            } else {
                MyAndFriendsSubDataFragment.this.m84687Zb(true);
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: d */
        public void mo84461d() {
            MyAndFriendsSubDataFragment.this.m84696oc();
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: g */
        public void mo84464g(int position, Resource item) {
            MyAndFriendsSubDataFragment.this.f78803j.m107220N();
            MyAndFriendsSubDataFragment.this.f78825u = item;
            AppInfo appInfoM82701t = ResourceClassBridge.m82701t(item);
            if (appInfoM82701t == null || !(C26117w.m106852d(appInfoM82701t.getAppId(), MyAndFriendsSubDataFragment.this.f78799h.getResources().getString(C8207R.string.site_id_res_book_mark)) || C26117w.m106852d(appInfoM82701t.getAppId(), MyAndFriendsSubDataFragment.this.f78799h.getResources().getString(C8207R.string.site_id_res_course)) || C26117w.m106852d(appInfoM82701t.getAppId(), MyAndFriendsSubDataFragment.this.f78799h.getResources().getString(C8207R.string.site_id_res_cloud)) || C26117w.m106852d(appInfoM82701t.getAppId(), MyAndFriendsSubDataFragment.this.f78799h.getResources().getString(C8207R.string.site_id_res_down)))) {
                MyAndFriendsSubDataFragment.this.m84689bc(position);
            } else {
                MyAndFriendsSubDataFragment.this.m84690cc(item);
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: h */
        public void mo84465h(int position, Resource item) {
            MyAndFriendsSubDataFragment.this.f78803j.m107220N();
            if (C26117w.m106852d(item.getCataid(), "100000017")) {
                Intent intent = new Intent(MyAndFriendsSubDataFragment.this.f78799h, (Class<?>) CreateFolderActivity.class);
                intent.putExtra("resFolder", item);
                MyAndFriendsSubDataFragment.this.startActivity(intent);
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: i */
        public void mo84466i(Resource item) {
            MyAndFriendsSubDataFragment.this.f78803j.m107220N();
            if (item.getTopsign() == 1) {
                item.setTopsign(0);
                MyAndFriendsSubDataFragment.this.m84594Xc(C21883s.m87123k2(AccountManager.m97946E().m97969F().getUid(), item.getKey(), item.getCataid(), item.getCfid()), null);
            } else {
                item.setTopsign(1);
                MyAndFriendsSubDataFragment.this.m84594Xc(C21883s.m87084h8(AccountManager.m97946E().m97969F().getUid(), item.getKey(), item.getCataid(), item.getCfid()), null);
            }
            C37773j.m155402w(MyAndFriendsSubDataFragment.this.f78799h).m155406D(item.getOwner(), item.getCataid(), item.getKey(), item.getTopsign());
            MyAndFriendsSubDataFragment.this.m84590Wb();
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: e */
        public void mo84462e(final int position, final Resource item) {
            if (C26117w.m106852d(item.getCataid(), "100000017")) {
                MyAndFriendsSubDataFragment.this.m84669Ic(position, item);
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(MyAndFriendsSubDataFragment.this.f78799h);
            String string = MyAndFriendsSubDataFragment.this.getString(C8207R.string.something_xuexitong_isremoveclloction, "(>﹏<)");
            if (C26117w.m106852d(item.getCataid(), "100000001") && ResourceClassBridge.m82686e(item.getContent()) != null && ResourceClassBridge.m82686e(item.getContent()).equals(AccountManager.m97946E().m97969F().getPuid())) {
                string = MyAndFriendsSubDataFragment.this.getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>﹏<)");
            }
            customerDialog.m24858C(string);
            customerDialog.m24864I(MyAndFriendsSubDataFragment.this.getString(C8207R.string.something_xuexitong_cancle), new a());
            customerDialog.m24869N(MyAndFriendsSubDataFragment.this.getString(C8207R.string.something_xuexitong_ok), new b(item));
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: f */
        public void mo84463f(final Resource resource) {
            AccountManager.m97946E().m98008Y0(MyAndFriendsSubDataFragment.this, new c(resource));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$y */
    public class RunnableC21470y implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Resource val$resource;

        public RunnableC21470y(final Resource val$resource) {
            this.val$resource = val$resource;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C37770g.m155356m(MyAndFriendsSubDataFragment.this.f78799h).m155365p(this.val$resource);
            Intent intent = new Intent();
            intent.setAction(MyAndFriendsSubDataFragment.f78750K1);
            MyAndFriendsSubDataFragment.this.f78799h.sendBroadcast(intent);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$y0 */
    public class C21471y0 implements LoaderManager.LoaderCallbacks<TData<TalentDataList>> {

        /* renamed from: a */
        public boolean f78905a;

        public C21471y0(boolean refresh) {
            this.f78905a = refresh;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<TalentDataList>> loader, TData<TalentDataList> data) {
            MyAndFriendsSubDataFragment.this.getLoaderManager().destroyLoader(4);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = MyAndFriendsSubDataFragment.this.f78799h.getString(C25727R.string.exception_data_get_error);
                }
                C6518a.m23606k(MyAndFriendsSubDataFragment.this.f78799h, errorMsg).m23623s();
                if (MyAndFriendsSubDataFragment.this.f78774Q != 2) {
                    MyAndFriendsSubDataFragment.this.f78776S.m107019e();
                    return;
                }
                MyAndFriendsSubDataFragment.this.f78776S.setLoadEnable(true);
                if (MyAndFriendsSubDataFragment.this.f78775R.isEmpty()) {
                    MyAndFriendsSubDataFragment.this.f78776S.m107019e();
                    return;
                }
                return;
            }
            MyAndFriendsSubDataFragment.this.m84676Nb();
            if (data.getData() == null || data.getData().getList() == null || data.getData().getList().isEmpty()) {
                return;
            }
            List<TalentData> list = data.getData().getList();
            for (int i11 = 0; i11 < list.size(); i11++) {
                list.get(i11).setSubCnt(0);
            }
            MyAndFriendsSubDataFragment.this.m84688ac(list);
            if (this.f78905a) {
                MyAndFriendsSubDataFragment.this.f78775R.clear();
            }
            MyAndFriendsSubDataFragment.this.f78778U = data.getData().getPageCount();
            if (MyAndFriendsSubDataFragment.this.f78795d1 <= 1 || MyAndFriendsSubDataFragment.this.f78783X.isEmpty() || this.f78905a) {
                MyAndFriendsSubDataFragment myAndFriendsSubDataFragment = MyAndFriendsSubDataFragment.this;
                myAndFriendsSubDataFragment.m84702xc(myAndFriendsSubDataFragment.f78778U);
            }
            MyAndFriendsSubDataFragment.this.f78783X.remove(Integer.decode(data.getData().getPage() + ""));
            MyAndFriendsSubDataFragment.this.f78775R.addAll(list);
            if (this.f78905a && MyAndFriendsSubDataFragment.this.f78777T == data.getData().getPage()) {
                MyAndFriendsSubDataFragment.this.f78776S.setEnabled(false);
            }
            MyAndFriendsSubDataFragment.this.f78805k.notifyDataSetChanged();
            MyAndFriendsSubDataFragment.m84613ga(MyAndFriendsSubDataFragment.this);
            if (MyAndFriendsSubDataFragment.this.f78774Q == 2) {
                if (MyAndFriendsSubDataFragment.this.f78783X.size() <= 0) {
                    MyAndFriendsSubDataFragment.this.f78776S.m107019e();
                } else {
                    MyAndFriendsSubDataFragment.this.f78776S.setLoadEnable(true);
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<TalentDataList>> onCreateLoader(int id2, Bundle args) {
            return new DepDataLoader(MyAndFriendsSubDataFragment.this.f78799h, args, TalentDataList.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<TalentDataList>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$z */
    public class DialogInterfaceOnClickListenerC21472z implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21472z() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MyAndFriendsSubDataFragment.this.m84664Cc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndFriendsSubDataFragment$z0 */
    public class C21473z0 implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public List<TalentData> f78908a;

        /* renamed from: b */
        public int f78909b;

        /* renamed from: c */
        public HashMap<String, String> f78910c;

        /* renamed from: d */
        public boolean f78911d;

        public C21473z0(int page, boolean refresh) {
            this.f78908a = new ArrayList();
            this.f78909b = page;
            this.f78911d = refresh;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            MyAndFriendsSubDataFragment.this.getLoaderManager().destroyLoader(loader.getId());
            int id2 = loader.getId();
            if (id2 == 3846) {
                MyAndFriendsSubDataFragment.this.m84673Lb(data, this.f78909b, this.f78911d);
            } else if (id2 == 3847) {
                MyAndFriendsSubDataFragment.this.m84674Mb(data);
            } else {
                if (id2 != 61411) {
                    return;
                }
                MyAndFriendsSubDataFragment.this.m84671Kb(data, this.f78908a);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 3847) {
                DataLoader dataLoader = new DataLoader(MyAndFriendsSubDataFragment.this.f78799h, args);
                dataLoader.setOnCompleteListener(MyAndFriendsSubDataFragment.this);
                return dataLoader;
            }
            args.putSerializable("fieldsMap", this.f78910c);
            DataLoader dataLoader2 = new DataLoader(MyAndFriendsSubDataFragment.this.f78799h, args);
            dataLoader2.setOnCompleteListener(MyAndFriendsSubDataFragment.this);
            return dataLoader2;
        }

        public C21473z0(List<TalentData> list) {
            new ArrayList();
            this.f78908a = list;
        }

        public C21473z0(HashMap<String, String> fieldsMap) {
            this.f78908a = new ArrayList();
            this.f78910c = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: Fc */
    private void m84541Fc(boolean b11) {
        if (b11) {
            if (this.f78818q1 == null) {
                this.f78818q1 = AnimationUtils.loadAnimation(this.f78799h, R.anim.fade_in);
            }
            this.f78810m1.setVisibility(0);
            this.f78810m1.startAnimation(this.f78818q1);
            return;
        }
        if (this.f78820r1 == null) {
            this.f78820r1 = AnimationUtils.loadAnimation(this.f78799h, R.anim.fade_out);
        }
        this.f78810m1.setVisibility(8);
        this.f78810m1.startAnimation(this.f78820r1);
        InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        if (inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(this.f78812n1.getWindowToken(), 0);
        }
    }

    /* renamed from: Oc */
    private void m84566Oc(SharedData itemData, int useClientTool) {
        Intent intent = useClientTool == 2 ? new Intent(this.f78799h, (Class<?>) WebAppCommonViewer.class) : new Intent(this.f78799h, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(useClientTool);
        webViewerParams.setUrl(itemData.getInterfdetailurl());
        webViewerParams.setTitle(itemData.getTitle());
        intent.putExtra("webViewerParams", webViewerParams);
        this.f78799h.startActivity(intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[SYNTHETIC] */
    /* renamed from: xb */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m84655xb(String newName, String name, String filename) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(C12046d.m46429d(getContext()).createDirectory(filename).getDirectory(), name);
            if (file.exists()) {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(C12046d.m46429d(getContext()).createDirectory(filename).createDirectory("images").getDirectory(), newName)));
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i11 = bufferedInputStream2.read(bArr);
                            if (i11 == -1) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, i11);
                            bufferedOutputStream.flush();
                        }
                        file.delete();
                        bufferedInputStream = bufferedInputStream2;
                    } catch (IOException e11) {
                        e = e11;
                        bufferedInputStream = bufferedInputStream2;
                        try {
                            e.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                            }
                            if (bufferedOutputStream == null) {
                                return;
                            }
                            bufferedOutputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            if (bufferedOutputStream != null) {
                                throw th;
                            }
                            try {
                                bufferedOutputStream.close();
                                throw th;
                            } catch (IOException e14) {
                                e14.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                        }
                        if (bufferedOutputStream != null) {
                        }
                    }
                } catch (IOException e15) {
                    e = e15;
                    bufferedOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedOutputStream = null;
                }
            } else {
                bufferedOutputStream = null;
            }
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
            }
            if (bufferedOutputStream == null) {
                return;
            }
        } catch (IOException e17) {
            e = e17;
            bufferedOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedOutputStream = null;
        }
        try {
            bufferedOutputStream.close();
        } catch (IOException e18) {
            e18.printStackTrace();
        }
    }

    /* renamed from: Cb */
    public FolderShelfFragment m84663Cb() {
        return null;
    }

    @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
    /* renamed from: b */
    public void mo26402b() {
        this.f78787Z = true;
        int i11 = this.f78774Q;
        if (i11 == 0) {
            m84685Xb(false);
        } else if (i11 == 1) {
            m84683Vb(false);
        } else {
            m84687Zb(false);
        }
    }

    /* renamed from: yb */
    public final boolean m84703yb(List<Resource> resourcesList) {
        for (int i11 = 0; i11 < resourcesList.size(); i11++) {
            if (this.f78825u.getKey().equals(resourcesList.get(i11).getKey())) {
                resourcesList.remove(i11);
                return true;
            }
        }
        return false;
    }

    /* renamed from: Ac */
    private void m84528Ac() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SystemAppActivity.f79240j);
        this.f78824t1 = new C21467w0(this, null);
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f78822s1, intentFilter);
    }

    /* renamed from: Bb */
    private String m84530Bb(String key) {
        int iIndexOf = key.indexOf("_");
        return iIndexOf != -1 ? key.substring(iIndexOf + 1) : key;
    }

    /* renamed from: Db */
    public static MyAndFriendsSubDataFragment m84534Db() {
        MyAndFriendsSubDataFragment myAndFriendsSubDataFragment = new MyAndFriendsSubDataFragment();
        myAndFriendsSubDataFragment.setArguments(new Bundle());
        return myAndFriendsSubDataFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Dc */
    public void m84535Dc() {
        String string = this.f78812n1.getText().toString();
        if (C6782k.m24737l(string)) {
            C6518a.m23605j(this.f78799h, C8207R.string.scan_please_input_isbn).m23623s();
            return;
        }
        m84541Fc(false);
        Intent intent = new Intent(this.f78799h, (Class<?>) CaptureISBNLoading.class);
        intent.putExtra("CaptureIsbn", string);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fb */
    public int m84540Fb(int firstVisibleItem) {
        SwipeListView swipeListView = this.f78803j;
        View childAt = swipeListView.getChildAt(swipeListView.getHeaderViewsCount());
        if (childAt == null) {
            return -1;
        }
        return childAt.getHeight() * firstVisibleItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gb */
    public void m84544Gb() {
        Intent intent = new Intent(getContext(), (Class<?>) BookShelf.class);
        intent.setFlags(67108864);
        startActivity(intent);
    }

    /* renamed from: Jc */
    private void m84553Jc() {
        new CustomerDialog(getActivity()).m24883z(C25727R.string.already_add_to_bookshelf).m24862G(C25727R.string.goto_bookshelf, new DialogInterfaceOnClickListenerC21423a0()).m24867L(C25727R.string.continue_to_scan, new DialogInterfaceOnClickListenerC21472z()).show();
    }

    /* renamed from: Tc */
    private void m84581Tc() {
        int firstVisiblePosition = this.f78803j.getFirstVisiblePosition();
        int lastVisiblePosition = this.f78803j.getLastVisiblePosition();
        if (firstVisiblePosition == 0) {
            return;
        }
        if (lastVisiblePosition > 10) {
            this.f78803j.setSelection(10);
        }
        this.f78803j.postDelayed(new RunnableC21446m(), 20L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Uc */
    public void m84585Uc() {
        Intent intent = new Intent(getActivity(), (Class<?>) InvitationCodeActivity.class);
        intent.putExtra("fromWhere", InvitationCodeFragment.f59880r);
        getActivity().startActivityForResult(intent, C17118f.f61098j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wb */
    public void m84590Wb() {
        if (this.f78790a1) {
            return;
        }
        this.f78790a1 = true;
        C21586v.m85230F().m85260O(getActivity(), -1L, this.f78792b1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xc */
    public void m84594Xc(String url, Map<String, String> pairs) {
        C21227k c21227k = new C21227k(this.f78799h);
        if (pairs != null) {
            c21227k.m83811v(pairs);
        }
        c21227k.m106456f(url);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ec */
    public void m84609ec() {
        Intent intent = new Intent(getActivity(), (Class<?>) ContainerFragmentActivity.class);
        intent.putExtra("class", BookmarkListFragment.class.getName());
        this.f78799h.startActivity(intent);
    }

    /* renamed from: ga */
    public static /* synthetic */ int m84613ga(MyAndFriendsSubDataFragment myAndFriendsSubDataFragment) {
        int i11 = myAndFriendsSubDataFragment.f78795d1;
        myAndFriendsSubDataFragment.f78795d1 = i11 + 1;
        return i11;
    }

    /* renamed from: hc */
    private void m84618hc() {
        new Timer().schedule(new C21433f0(), 300L);
    }

    /* renamed from: sc */
    public static void m84643sc(List<RecommendResource> resources, JSONArray array) {
        if (array == null || array.length() <= 0) {
            return;
        }
        for (int i11 = 0; i11 < array.length(); i11++) {
            try {
                Resource resourceM83997d = C21267t.m83997d(array.getJSONObject(i11));
                if (resourceM83997d != null) {
                    RecommendResource recommendResource = new RecommendResource();
                    recommendResource.setResource(resourceM83997d);
                    resources.add(recommendResource);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: vb */
    public void m84650vb(String path) throws Throwable {
        File[] fileArrListFiles;
        File file = new File(C12046d.m46429d(getContext()).getDirectory(), path);
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (name.contains("images\\")) {
                m84655xb(name.substring(7), name, path);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zb */
    public void m84659zb(String cataId, String key) {
        if (!"100000001".equals(cataId) || key == null) {
            return;
        }
        String strM84530Bb = m84530Bb(key);
        String absolutePath = new File(C12046d.m46428c(getContext()).getDirectory(), strM84530Bb + ".zip").getAbsolutePath();
        File file = new File(C12046d.m46429d(getContext()).getDirectory(), strM84530Bb);
        File file2 = new File(absolutePath);
        if (file.exists()) {
            C22784o.m91409i(file);
        }
        if (file2.exists()) {
            file2.delete();
        }
    }

    /* renamed from: zc */
    private void m84660zc() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(FolderShelfFragment.f78621N);
        this.f78822s1 = new RefreshFolderReceiver();
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f78822s1, intentFilter);
    }

    /* renamed from: Gc */
    public final void m84667Gc(RadioButton vChecked, RadioButton vUnChecked) {
        vChecked.setTextColor(this.f78799h.getResources().getColor(C8207R.color.white));
        vUnChecked.setTextColor(this.f78799h.getResources().getColor(C8207R.color.blue_0099ff));
    }

    /* renamed from: Hc */
    public void m84668Hc() {
        this.f78807l.setText(C8207R.string.maintab_maetag);
    }

    /* renamed from: Ic */
    public void m84669Ic(final int position, final Resource item) {
        int iMo84457a = this.f78796e1.mo84457a(((FolderInfo) item.getContents()).getCfid());
        if (iMo84457a <= 0) {
            this.f78803j.m107220N();
            m84591Wc(item);
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f78799h);
        customerDialog.m24858C("该文件夹有" + iMo84457a + "个收藏，是否全部删除？");
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC21425b0(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC21427c0(item));
        customerDialog.show();
    }

    /* renamed from: Kb */
    public final void m84671Kb(Result data, List<TalentData> list) {
        if (data == null || data.getStatus() != 1) {
            return;
        }
        Iterator it = ((ArrayList) data.getData()).iterator();
        while (it.hasNext()) {
            SubscribePublicCnt subscribePublicCnt = (SubscribePublicCnt) it.next();
            for (TalentData talentData : list) {
                if (C26117w.m106852d(talentData.getPuid(), subscribePublicCnt.getPuid())) {
                    talentData.setSubCnt(subscribePublicCnt.getCnt());
                }
            }
        }
        this.f78805k.notifyDataSetChanged();
    }

    /* renamed from: Kc */
    public final void m84672Kc(final String path, final String name, final String appName) {
        CustomerDialog customerDialog = new CustomerDialog(this.f78799h);
        customerDialog.m24858C("专题解压失败，请重新点击进行解压！");
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC21441j0(path, name, appName)).m24864I(getString(C8207R.string.comment_cancle), null).show();
    }

    /* renamed from: Mc */
    public final void m84675Mc(TalentData itemData) {
        Intent intent = new Intent(this.f78799h, (Class<?>) ContainerFragmentActivity.class);
        intent.putExtra("class", HisSubscripeDataFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putString("name", itemData.getName());
        bundle.putParcelable("talentData", itemData);
        bundle.putString("puid", itemData.getPuid());
        bundle.putString("uid", itemData.getTid());
        intent.putExtra("data", bundle);
        this.f78799h.startActivity(intent);
    }

    /* renamed from: Nb */
    public final void m84676Nb() {
        if (this.f78827v == null) {
            Resource resource = new Resource();
            this.f78827v = resource;
            resource.setCataid(C21232n.f78070I);
            this.f78827v.setCataName(this.f78799h.getString(C8207R.string.bookCollections_recommend_resource));
        }
    }

    /* renamed from: Nc */
    public void m84677Nc(Intent data) {
        String stringExtra = data.getStringExtra("CaptureIsbn");
        if (stringExtra != null) {
            C26112r.m106776p0(this.f78799h);
            Intent intent = new Intent(this.f78799h, (Class<?>) CaptureISBNLoading.class);
            intent.putExtra("CaptureIsbn", stringExtra);
            if (stringExtra.contains(BookShelfFragment.f20177o) || stringExtra.contains(BookShelfFragment.f20178p)) {
                getActivity().startActivityForResult(intent, 993);
                return;
            }
            if (stringExtra.startsWith(C2980e.f3157b)) {
                Intent intent2 = new Intent(this.f78799h, (Class<?>) AddGroupByQRCodeActivity.class);
                intent2.putExtra("CaptureIsbn", stringExtra);
                this.f78799h.startActivity(intent2);
                return;
            }
            if (stringExtra.startsWith(C2980e.f3159d)) {
                C37762k.m155292b(this.f78799h, stringExtra.replace(C2980e.f3159d, ""));
                return;
            }
            if (C26109o.m106686f(stringExtra)) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUseClientTool(1);
                webViewerParams.setUrl(stringExtra);
                Intent intent3 = new Intent(this.f78799h, (Class<?>) WebAppViewerActivity.class);
                intent3.putExtra("webViewerParams", webViewerParams);
                startActivity(intent3);
                return;
            }
            if (!C26109o.m106682b(stringExtra)) {
                C6518a.m23605j(getActivity(), C8207R.string.scan_result_cannot_process).m23623s();
                return;
            }
            AppInfo appInfo = new AppInfo();
            appInfo.setCataId("100000009");
            appInfo.setAppId(getString(C8207R.string.site_id_scan));
            appInfo.setResourceType(0);
            appInfo.setAvailable(1);
            appInfo.setNeedLogin(1);
            appInfo.setLoginId(1);
            appInfo.setDescription(stringExtra);
        }
    }

    /* renamed from: Qb */
    public final void m84678Qb(View rootView) {
        View viewFindViewById = rootView.findViewById(C8207R.id.manualInputIsbn);
        this.f78810m1 = viewFindViewById;
        EditText editText = (EditText) viewFindViewById.findViewById(C8207R.id.etISBN);
        this.f78812n1 = editText;
        editText.setOnEditorActionListener(new C21431e0());
        this.f78814o1 = (Button) this.f78810m1.findViewById(C8207R.id.btnCancel);
        this.f78816p1 = (Button) this.f78810m1.findViewById(C8207R.id.btnSearch);
        this.f78814o1.setOnClickListener(this);
        this.f78816p1.setOnClickListener(this);
        ((TextView) this.f78810m1.findViewById(C8207R.id.tvTop)).setOnClickListener(this);
        ((TextView) this.f78810m1.findViewById(C8207R.id.tvBottom)).setOnClickListener(this);
    }

    /* renamed from: Rb */
    public final void m84679Rb(final LayoutInflater inflater, View rootView) {
        rootView.findViewById(C8207R.id.headerBar).setOnClickListener(this);
        this.f78762F = (CircleImageView) rootView.findViewById(C8207R.id.ivPhoto);
        RelativeLayout relativeLayout = (RelativeLayout) rootView.findViewById(C8207R.id.rlLeft);
        this.f78761E = relativeLayout;
        relativeLayout.setOnClickListener(this);
        StatisUserDataView statisUserDataView = (StatisUserDataView) rootView.findViewById(C8207R.id.userFlower);
        this.f78763G = statisUserDataView;
        statisUserDataView.setOnClickListener(this);
        this.f78763G.setStarNum(3);
        this.f78763G.setVisibility(8);
        ImageView imageView = (ImageView) rootView.findViewById(C8207R.id.to_top);
        this.f78828w = imageView;
        imageView.setOnClickListener(this);
        this.f78803j = (SwipeListView) rootView.findViewById(C8207R.id.listView);
        this.f78807l = (TextView) rootView.findViewById(C8207R.id.tvAppTitle);
        View viewFindViewById = rootView.findViewById(C8207R.id.pbWait);
        this.f78809m = viewFindViewById;
        viewFindViewById.setVisibility(8);
        Button button = (Button) m24555u9(rootView, C8207R.id.btnMy);
        this.f78811n = button;
        button.setVisibility(8);
        Button button2 = (Button) m24555u9(rootView, C8207R.id.btnScan);
        this.f78813o = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) m24555u9(rootView, C8207R.id.btnBack);
        this.f78764H = button3;
        button3.setOnClickListener(this);
        Button button4 = (Button) m24555u9(rootView, C8207R.id.btnNote);
        this.f78789a0 = button4;
        button4.setOnClickListener(null);
        this.f78789a0.setVisibility(8);
        Bundle bundleExtra = this.f78799h.getIntent().getBundleExtra("args");
        if (bundleExtra != null ? bundleExtra.getBoolean("isShowBackBtn") : false) {
            this.f78764H.setVisibility(0);
        } else {
            this.f78764H.setVisibility(8);
        }
        SearchBar searchBar = new SearchBar(this.f78799h);
        this.f78815p = searchBar;
        searchBar.setSearchText(C8207R.string.chaoxing_finding);
        this.f78815p.setOnClickListener(this);
        this.f78803j.addHeaderView(this.f78815p);
        HeaderCommonUse headerCommonUse = new HeaderCommonUse(this.f78799h);
        this.f78793c0 = headerCommonUse;
        headerCommonUse.setOnClickListener(new ViewOnClickListenerC21451o0());
        LabelHeader labelHeader = new LabelHeader(this.f78799h);
        labelHeader.setIcon(C8207R.drawable.ic_resource_bookmark);
        labelHeader.m41456c();
        labelHeader.setLabel(getString(C8207R.string.subscrip_res_center));
        labelHeader.setLabelTextColor(-16750900);
        labelHeader.m41460g();
        labelHeader.setOnClickListener(new ViewOnClickListenerC21453p0());
        this.f78803j.addHeaderView(labelHeader);
        LabelHeader labelHeader2 = new LabelHeader(getActivity());
        this.f78791b0 = labelHeader2;
        labelHeader2.setIcon(C8207R.drawable.ic_resource_course);
        this.f78791b0.setLabel(getString(C8207R.string.bookCollections_myCourse));
        this.f78791b0.setOnClickListener(new ViewOnClickListenerC21455q0());
        if (AccountManager.m97946E().m98012c0()) {
            this.f78791b0.m41454a();
        }
        LabelHeader labelHeader3 = new LabelHeader(this.f78799h);
        labelHeader3.setIcon(C8207R.drawable.ic_resource_download);
        labelHeader3.setLabel(getString(C8207R.string.downloadcenter_title));
        labelHeader3.setOnClickListener(new ViewOnClickListenerC21457r0());
        LabelHeader labelHeader4 = new LabelHeader(getActivity());
        this.f78759C0 = labelHeader4;
        labelHeader4.setIcon(C8207R.drawable.ic_resource_cloud);
        this.f78759C0.setLabel(getString(C8207R.string.bookCollections_PCSyncCloudDrive));
        this.f78759C0.setOnClickListener(new ViewOnClickListenerC21459s0());
        if (AccountManager.m97946E().m98012c0()) {
            this.f78759C0.m41454a();
        }
        LabelHeader labelHeader5 = new LabelHeader(this.f78799h);
        this.f78773P0 = labelHeader5;
        labelHeader5.setIcon(C25727R.drawable.ic_folder_private);
        this.f78773P0.setLabel(getResources().getString(C8207R.string.system_app));
        this.f78773P0.setOnClickListener(new ViewOnClickListenerC21461t0());
        if (AccountManager.m97946E().m98012c0()) {
            this.f78773P0.m41454a();
        }
        this.f78803j.m107217F(SwipeListView.f100641V0);
        this.f78803j.setOnItemLongClickListener(new C21422a());
        this.f78803j.setOnItemClickListener(this);
        this.f78803j.setHasMoreData(false);
        this.f78803j.m107073x(false);
        ListFooter listFooter = new ListFooter(this.f78799h);
        this.f78776S = listFooter;
        listFooter.setOnLoadMoreListener(this);
        this.f78776S.setLoadEnable(false);
        this.f78803j.addFooterView(this.f78776S);
        m84678Qb(rootView);
        m84565Ob();
    }

    /* renamed from: Sb */
    public final boolean m84681Sb() {
        return this.f78821s.isEmpty() || (this.f78821s.size() == 1 && this.f78821s.contains(this.f78827v));
    }

    /* renamed from: Tb */
    public final boolean m84682Tb(SharedData itemData) throws InterruptedException {
        String strSubstring;
        C12049g c12049gM46431n = C12049g.m46431n(this.f78799h);
        String interfdetailurl = itemData.getInterfdetailurl();
        int iLastIndexOf = interfdetailurl.lastIndexOf("/");
        if (iLastIndexOf == -1 || (strSubstring = interfdetailurl.substring(iLastIndexOf + 1)) == null) {
            return false;
        }
        String absolutePath = new File(C12046d.m46428c(getContext()).getDirectory(), strSubstring + ".zip").getAbsolutePath();
        DownloadTask downloadTaskM46450u = c12049gM46431n.m46450u(strSubstring);
        File file = new File(C12046d.m46429d(getContext()).getDirectory(), strSubstring);
        if (downloadTaskM46450u == null) {
            if (!file.exists()) {
                return false;
            }
            m84692ic(strSubstring, itemData.getTitle());
            return true;
        }
        if (file.exists()) {
            m84692ic(strSubstring, itemData.getTitle());
            return true;
        }
        m84684Vc(absolutePath, strSubstring, itemData.getTitle());
        return true;
    }

    /* renamed from: Vc */
    public final void m84684Vc(final String path, final String name, final String appName) {
        C22803x0 c22803x0 = new C22803x0();
        CustomerDialog customerDialog = new CustomerDialog(this.f78799h);
        customerDialog.setTitle("提示");
        customerDialog.m24858C("专题包正在解压，请耐心等待");
        customerDialog.setCancelable(false);
        c22803x0.m91568e(new C21439i0(customerDialog, name, appName, path));
        File file = new File(path);
        if (file.exists()) {
            c22803x0.m91569i(file, C12046d.m46429d(getContext()).getDirectory().getAbsolutePath(), "q1w2e3r4", true);
        }
    }

    /* renamed from: ac */
    public final void m84688ac(List<TalentData> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i11 = 0; i11 < list.size(); i11++) {
            jSONArray.put(list.get(i11).getPuid());
        }
        getLoaderManager().destroyLoader(61411);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m87219q8(jSONArray.toString()));
        getLoaderManager().initLoader(61411, bundle, new C21473z0(list));
    }

    /* renamed from: bc */
    public final void m84689bc(final int position) {
        C21080a c21080a = new C21080a(getActivity());
        c21080a.m83133e(C8207R.string.sub_moveToFolder);
        c21080a.m83132d(new C21438i(position));
        c21080a.m83131c(new C21440j());
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f78825u);
        c21080a.m83136h(this.f78825u.getCfid(), -1L, false, true, arrayList);
    }

    /* renamed from: cc */
    public final void m84690cc(Resource item) {
        Intent intent = new Intent(this.f78799h, (Class<?>) SystemAppEditActivity.class);
        intent.putExtra("resource", item);
        this.f78799h.startActivityForResult(intent, 61412);
    }

    /* renamed from: dc */
    public final void m84691dc() {
        if (this.f78803j.getLastVisiblePosition() == this.f78803j.getCount() - 1) {
            int i11 = this.f78774Q;
            if (i11 == 0) {
                if (this.f78785Y.size() <= 0 && !this.f78782W0.isEmpty()) {
                    this.f78776S.m107019e();
                    return;
                } else {
                    this.f78776S.setLoadEnable(true);
                    this.f78776S.m107024j();
                    return;
                }
            }
            if (i11 != 1) {
                if (this.f78783X.size() <= 0 && !this.f78775R.isEmpty()) {
                    this.f78776S.m107019e();
                    return;
                } else {
                    this.f78776S.setLoadEnable(true);
                    this.f78776S.m107024j();
                    return;
                }
            }
            if (this.f78831z.isEmpty() && this.f78806k1 == 0) {
                this.f78776S.setLoadEnable(false);
            } else if (this.f78831z.size() < this.f78806k1 || this.f78831z.isEmpty()) {
                this.f78776S.setLoadEnable(true);
                this.f78776S.m107024j();
            }
        }
    }

    /* renamed from: ic */
    public final void m84692ic(String filename, String name) throws InterruptedException {
        String absolutePath = new File(C12046d.m46429d(getContext()).createDirectory(filename).getDirectory(), "index.html").getAbsolutePath();
        String absolutePath2 = new File(C12046d.m46429d(getContext()).getDirectory(), filename).getAbsolutePath();
        String absolutePath3 = new File(C12046d.m46428c(getContext()).getDirectory(), filename + ".zip").getAbsolutePath();
        if (!new File(absolutePath).exists()) {
            Activity activity = this.f78799h;
            C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_localfilenotexists)).m23623s();
            File file = new File(absolutePath2);
            File file2 = new File(absolutePath3);
            if (file.exists()) {
                C22784o.m91409i(file);
            }
            if (file2.exists()) {
                C22784o.m91409i(file2);
            }
            C12049g.m46431n(this.f78799h).m46435d(new DownloadTask(filename, null, null, null, null, null, 0));
            this.f78805k.notifyDataSetChanged();
            return;
        }
        String str = "file://" + new File(C12046d.m46429d(getContext()).createDirectory(filename).getDirectory(), "index.html").getAbsolutePath();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(name);
        webViewerParams.setUrl(str);
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f78799h, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.putExtra("isLocal", true);
        C23218i.f85665p = false;
        this.f78799h.startActivity(intent);
    }

    /* renamed from: jc */
    public final void m84693jc(View v11, boolean isLeft) throws Resources.NotFoundException {
        C17117e c17117e = new C17117e(getActivity());
        c17117e.m66329e(C8207R.array.home_popup_Add);
        c17117e.m66330f(new C21448n());
        if (isLeft) {
            c17117e.m66332h(v11);
        } else {
            c17117e.m66331g(v11);
        }
    }

    @Override // com.chaoxing.core.ChildFragment, com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        if (this.f78803j.m107218G()) {
            this.f78803j.m107220N();
        } else {
            super.mo24536n9();
        }
    }

    /* renamed from: oc */
    public final void m84696oc() {
        Intent intent = new Intent(this.f78799h, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setTitle(getString(C8207R.string.subscrip_res_center));
        webViewerParams.setUrl(C21883s.m86618B7("专题市场", AccountManager.m97946E().m97969F().getFid()));
        webViewerParams.setShowCloseBtnOnForwardPage(0);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f78799h.startActivity(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        FolderInfo folderInfo;
        Resource resource;
        SharedData sharedData;
        if (requestCode == 992) {
            if (resultCode != -1 || (sharedData = this.f78756A) == null) {
                return;
            }
            m84558Lc(sharedData);
            return;
        }
        if (requestCode == 993 && resultCode == 1) {
            return;
        }
        if (requestCode == 887 && resultCode == -1) {
            m84585Uc();
            return;
        }
        if (requestCode != 1 || resultCode != -1) {
            if (requestCode == 65520 && resultCode == -1 && data != null) {
                Bundle bundleExtra = data.getBundleExtra("data");
                if (bundleExtra != null) {
                    return;
                }
                return;
            }
            if (requestCode == 61412 && resultCode == -1 && data != null) {
                new Thread(new RunnableC21470y((Resource) data.getBundleExtra("data").getParcelable("resource"))).start();
                m84590Wb();
                return;
            }
            return;
        }
        this.f78803j.m107220N();
        if (data == null || (folderInfo = (FolderInfo) data.getParcelableExtra("folder")) == null) {
            return;
        }
        long cfid = folderInfo.getCfid();
        if (cfid == -1 || (resource = this.f78825u) == null) {
            return;
        }
        if (this.f78821s.contains(resource)) {
            this.f78821s.remove(this.f78825u);
        }
        this.f78825u.setCfid(cfid);
        this.f78825u.setOrder(C37773j.m155402w(this.f78799h).m155423x());
        C37773j.m155402w(this.f78799h).m155403A(this.f78825u);
        folderInfo.setSubsCount(folderInfo.getSubsCount() + 1);
        C37773j.m155402w(this.f78799h).m155425z(ResourceClassBridge.m82684c(folderInfo));
        C21096e0 c21096e0 = new C21096e0();
        c21096e0.m83250w(true);
        c21096e0.m106456f(C21883s.m86766L5(this.f78799h, cfid, this.f78825u.getKey(), this.f78825u.getCataid()));
    }

    /* renamed from: pc */
    public final void m84697pc() {
        if (this.f20927g != null) {
            this.f20927g.mo24543i7(ResourceMarketFragment.m83819H9(C21883s.m87129k8(this.f78799h, 0L), this.f78799h.getResources().getString(C8207R.string.app_market_title)));
        }
    }

    /* renamed from: qc */
    public final void m84698qc(Result result) {
        if (result == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(result.getRawData()).optJSONArray("msg");
            new ArrayList();
            List list = (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new C21429d0().m2969g());
            result.setStatus(1);
            result.setData(list);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: uc */
    public final void m84700uc(Resource resource) {
        if (C26117w.m106852d("100000017", resource.getCataid())) {
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(11);
            sourceData.setResource(resource);
            Account account = new Account();
            account.setUid(resource.getOwner());
            if (!C26117w.m106865q(account.getUid())) {
                sourceData.setUser(account);
            }
            C13449m.m51823M(this.f78799h, sourceData);
            this.f78803j.m107220N();
        }
    }

    /* renamed from: wc */
    public final void m84701wc(int totalPage) {
        if (totalPage <= 0) {
            return;
        }
        this.f78785Y.clear();
        for (int i11 = 1; i11 <= totalPage; i11++) {
            this.f78785Y.add(Integer.valueOf(i11));
        }
        Collections.shuffle(this.f78785Y);
    }

    /* renamed from: xc */
    public final void m84702xc(int totalPage) {
        if (totalPage <= 0) {
            return;
        }
        this.f78783X.clear();
        for (int i11 = 1; i11 <= totalPage; i11++) {
            this.f78783X.add(Integer.valueOf(i11));
        }
        Collections.shuffle(this.f78783X);
    }

    /* renamed from: Hb */
    private void m84547Hb() {
        AccountManager.m97946E().m98008Y0(this, new C21462u());
    }

    /* renamed from: Lc */
    private void m84558Lc(SharedData itemData) {
        int source = itemData.getSource();
        if (source != 0 && source != 2) {
            if (Book.isFromShuCheng(source)) {
                Intent intent = new Intent(this.f78799h, (Class<?>) OpdsBookDetailActivity.class);
                intent.putExtra(OpdsBookDetailActivity.f98531f, itemData.getBookuid());
                this.f78799h.startActivity(intent);
                return;
            }
            return;
        }
        AccountManager.m97946E().m98008Y0(this, new C21468x(itemData));
    }

    /* renamed from: Pb */
    private void m84569Pb() {
        m84668Hc();
        this.f78823t = new ArrayList();
        this.f78830y = new ArrayList<>();
        this.f78775R = new ArrayList();
        C21584x c21584x = new C21584x(this.f78799h, this.f78821s, this.f78831z, this.f78775R, this.f78782W0);
        this.f78805k = c21584x;
        c21584x.m85188P(new C21469x0());
        this.f78805k.m85189Q(new C21465v0());
        this.f78805k.m85186N(new C21426c());
        this.f78805k.m85185M(this.f78796e1);
        this.f78805k.m85191S(new C21428d());
        this.f78805k.m85173A(new C21430e());
        this.f78803j.setAdapter((BaseAdapter) this.f78805k);
        this.f78803j.setOnScrollListener(new C21432f());
        this.f78817q.m83868x(this.f20927g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pc */
    public void m84570Pc() {
        AccountManager.m97946E().m98008Y0(this, new C21456r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qc */
    public void m84573Qc() {
        AccountManager.m97946E().m98008Y0(this, new C21460t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sc */
    public void m84578Sc() {
        AccountManager.m97946E().m98008Y0(this, new C21454q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ub */
    public void m84584Ub() {
        C21586v.m85230F().m85272a0(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wc */
    public void m84591Wc(final Resource resource) {
        C21586v.m85230F().m85285n0(getActivity(), resource, new C21444l(resource));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fc */
    public void m84612fc() {
        AccountManager.m97946E().m98008Y0(this, new C21437h0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gc */
    public void m84615gc() {
        AccountManager.m97946E().m98008Y0(this, new C21447m0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: kc */
    public void m84625kc() {
        AccountManager.m97946E().m98008Y0(this, new C21445l0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nc */
    public void m84632nc(String keyId, Object resourceObj, String cataId) {
        String channel;
        if (C26117w.m106865q(keyId)) {
            return;
        }
        if (resourceObj instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) resourceObj;
            if (appInfo.getCataId().equals("100000001")) {
                keyId = keyId.substring(5);
            }
            channel = appInfo.getName();
        } else if (resourceObj instanceof RssChannelInfo) {
            channel = ((RssChannelInfo) resourceObj).getChannel();
        } else {
            channel = "";
        }
        String str = String.format("https://yz4.chaoxing.com/circlemarket/relative?resourceId=%s&cataid=%s", keyId, cataId);
        Intent intent = new Intent(this.f78799h, (Class<?>) WebAppCommonViewer.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(str);
        if (!C26117w.m106865q(channel)) {
            webViewerParams.setTitle(channel);
        }
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: tc */
    private void m84646tc(Context context, int loaderId, Result result) {
        DataParser.parseResultStatus(context, result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ub */
    public void m84648ub(int editMode) {
        AccountManager.m97946E().m98008Y0(this, new C21452p(editMode));
    }

    /* renamed from: vc */
    private void m84651vc(final Resource item) {
        new AsyncTaskC21436h().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, ((Clazz) ResourceClassBridge.m82675A(item)).f23564id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wb */
    public void m84653wb() {
        if (!C26119y.m106919e0(getActivity())) {
            long jM169852f = C41950c.m169852f(this.f78799h);
            if (jM169852f == this.f78819r && !m84681Sb()) {
                return;
            }
            LocalBroadcastManager.getInstance(getContext()).sendBroadcast(new Intent(FolderShelfFragment.f78621N));
            this.f78819r = jM169852f;
        }
    }

    /* renamed from: yc */
    public static void m84657yc(Context context) {
        C6335d.m22919d().mo22952m(MyAndFriendsSubDataFragment.class.getSimpleName() + " ->  refreshResource2() start");
        if (context == null) {
            return;
        }
        LocalBroadcastManager.getInstance(context).sendBroadcast(new Intent(FolderShelfFragment.f78621N));
        C6335d.m22919d().mo22952m(MyAndFriendsSubDataFragment.class.getSimpleName() + " ->  refreshResource2() end");
    }

    /* renamed from: Ab */
    public final void m84661Ab() {
        AccountManager.m97946E().m98008Y0(this, new C21450o());
    }

    /* renamed from: Eb */
    public final void m84665Eb(List<RecommendResource> resourceList, MultipartEntity entity) {
        int size = resourceList.size();
        String str = "";
        for (int i11 = 0; i11 < size; i11++) {
            Resource resource = resourceList.get(i11).getResource();
            if (resource != null) {
                if (i11 == size - 1) {
                    str = str + resource.getKey();
                } else {
                    str = str + resource.getKey() + ",";
                }
            }
        }
        try {
            entity.addPart("courseId", new StringBody(str, Charset.forName("UTF-8")));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ec */
    public void m84666Ec() {
        if (AccountManager.m97946E().m98012c0()) {
            this.f78762F.setImageResource(C25727R.drawable.icon_user_head_portrait);
            return;
        }
        String pic = AccountManager.m97946E().m97969F().getPic();
        if (pic != null && !pic.trim().equals("")) {
            C26119y.m106942q(this.f78799h, ImageUrlBuilder.m98169l(pic).m98180k(120).m98171b(), this.f78762F, C25727R.drawable.icon_user_head_portrait);
        } else {
            this.f78762F.setImageResource(C25727R.drawable.icon_user_head_portrait);
        }
    }

    /* renamed from: Jb */
    public final void m84670Jb() {
        AccountManager.m97946E().m98008Y0(this, new C21424b());
    }

    /* renamed from: Lb */
    public final void m84673Lb(Result result, int page, boolean refresh) {
        if (result.getStatus() == 1) {
            ListData listData = (ListData) result.getData();
            int allCount = listData.getAllCount();
            int i11 = allCount / 20;
            if (allCount % 20 != 0) {
                i11++;
            }
            if (refresh) {
                this.f78782W0.clear();
            }
            this.f78781W = i11;
            if (this.f78808l1 <= 1 || this.f78785Y.isEmpty() || refresh) {
                m84701wc(this.f78781W);
            }
            this.f78785Y.remove(Integer.decode(page + ""));
            this.f78782W0.addAll(listData.getList());
            if (refresh && this.f78781W == page) {
                this.f78776S.setEnabled(false);
            }
            this.f78805k.notifyDataSetChanged();
            this.f78808l1++;
            if (this.f78774Q == 0) {
                if (this.f78783X.size() <= 0) {
                    if (this.f78782W0.isEmpty()) {
                        this.f78776S.setLoadEnable(true);
                        this.f78776S.m107020f("暂无推荐收藏");
                    }
                } else {
                    this.f78776S.setLoadEnable(true);
                }
            }
            m84686Yb(listData.getList());
        } else if (this.f78774Q == 0) {
            this.f78776S.m107021g();
        }
        this.f78805k.notifyDataSetChanged();
    }

    /* renamed from: Mb */
    public final void m84674Mb(Result result) {
        if (result.getStatus() == 1) {
            ArrayList arrayList = (ArrayList) result.getData();
            if (arrayList != null && !arrayList.isEmpty() && this.f78774Q == 0) {
                this.f78784X0.addAll(arrayList);
            }
            this.f78805k.notifyDataSetChanged();
        }
    }

    /* renamed from: Rc */
    public final void m84680Rc() {
        AccountManager.m97946E().m98008Y0(this, new C21458s());
    }

    /* renamed from: Vb */
    public final void m84683Vb(boolean isRefresh) {
        int size;
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        getLoaderManager().destroyLoader(1);
        Bundle bundle = new Bundle();
        if (!isRefresh) {
            size = (this.f78831z.size() / 20) + 1;
        } else {
            size = 1;
        }
        bundle.putString("url", C21883s.m86964Z7(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), size, 20));
        getLoaderManager().initLoader(1, bundle, new C21463u0(isRefresh));
    }

    /* renamed from: Xb */
    public final void m84685Xb(boolean refresh) {
        List<Integer> list;
        getLoaderManager().destroyLoader(f78747H1);
        Bundle bundle = new Bundle();
        if (refresh) {
            int i11 = this.f78779V + 1;
            this.f78779V = i11;
            if (i11 > this.f78781W) {
                this.f78779V = 1;
            }
        }
        int iIntValue = this.f78779V;
        if (this.f78808l1 <= 1) {
            iIntValue = (int) ((Math.random() * 9.0d) + 1.0d);
            this.f78779V = iIntValue;
        }
        if (this.f78787Z && (list = this.f78785Y) != null && !list.isEmpty()) {
            iIntValue = this.f78785Y.get(0).intValue();
        }
        bundle.putString("apiUrl", C21883s.m87087hb(AccountManager.m97946E().m97969F().getPuid(), iIntValue, 20));
        getLoaderManager().initLoader(f78747H1, bundle, new C21473z0(iIntValue, refresh));
    }

    /* renamed from: Zb */
    public final void m84687Zb(boolean refresh) {
        List<Integer> list;
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        getLoaderManager().destroyLoader(4);
        Bundle bundle = new Bundle();
        if (refresh) {
            int i11 = this.f78777T + 1;
            this.f78777T = i11;
            if (i11 > this.f78778U) {
                this.f78777T = 1;
            }
        }
        int iIntValue = this.f78777T;
        if (this.f78795d1 <= 1) {
            iIntValue = (int) ((Math.random() * 9.0d) + 1.0d);
            this.f78777T = iIntValue;
        }
        if (this.f78787Z && (list = this.f78783X) != null && !list.isEmpty()) {
            iIntValue = this.f78783X.get(0).intValue();
        }
        bundle.putString("url", C21883s.m87204p8(iIntValue, 20, 1));
        getLoaderManager().initLoader(4, bundle, new C21471y0(refresh));
    }

    /* renamed from: lc */
    public final void m84694lc() {
        BookshelfActivity.m23811T4(getActivity(), null);
    }

    /* renamed from: mc */
    public final void m84695mc() {
        AccountManager.m97946E().m98008Y0(this, new C21443k0());
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m84677Nc(getActivity().getIntent());
        this.f78765I = getResources().getDisplayMetrics().heightPixels;
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f78799h = activity;
        C21586v.m85230F().m85278g0(this.f78786Y0);
        C21249s.m83936c().m83940g(this);
        this.f78767K = new C41778e(getResources().getInteger(C8207R.integer.avatar_width), getResources().getInteger(C8207R.integer.avatar_height));
        C21591w c21591wM85350n = C21591w.m85350n();
        this.f78769M = c21591wM85350n;
        c21591wM85350n.m85365w(this.f78794c1);
        this.f78770N = new C21129h(this.f78799h);
        EventBus.getDefault().register(this);
    }

    @Subscribe
    public void onBackTop(C38152b event) {
        SwipeListView swipeListView;
        if (isAdded() && !m24547l9() && event.m157074a() == 2 && (swipeListView = this.f78803j) != null && swipeListView.getSelectedItemPosition() != 0) {
            this.f78803j.setSelection(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnScan) {
            m84693jc(v11, false);
        } else if (id2 == this.f78815p.getId()) {
            m84547Hb();
        } else if (id2 == C8207R.id.btnMy) {
            m84573Qc();
        } else if (id2 == C8207R.id.to_top) {
            this.f78803j.setSelection(0);
        } else if (id2 == C8207R.id.rlLeft) {
            m84550Ib();
        } else if (id2 == C8207R.id.btnBack) {
            this.f78799h.finish();
        } else if (id2 == C8207R.id.headerBar) {
            m84581Tc();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (!C26117w.m106865q(result.getRawData())) {
            if (loaderId != 3846) {
                if (loaderId != 3847) {
                    switch (loaderId) {
                        case 61410:
                            m84646tc(context, loaderId, result);
                            break;
                        case 61411:
                            m84698qc(result);
                            break;
                    }
                    return;
                }
                DataParser.parseList3(context, result, RecommendSubscripData.class);
                return;
            }
            m84699rc(result);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f78819r = C41950c.m169852f(this.f78799h);
        this.f78768L = C21120c.m83426a();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        AccountManager.m97946E().m98021l(this, this.f78797f1);
        m84676Nb();
        View viewInflate = inflater.inflate(C8207R.layout.my_and_friends_sub_data, container, false);
        m84679Rb(inflater, viewInflate);
        m84569Pb();
        m84685Xb(true);
        ViewGroup viewGroup = (ViewGroup) viewInflate.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(viewInflate);
        }
        this.f78776S.m107024j();
        m84660zc();
        m84528Ac();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C21586v.m85230F().m85274c0(this.f78786Y0);
        C21249s.m83936c().m83939f(this);
        if (this.f78824t1 != null) {
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.f78822s1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        AccountManager.m97946E().m97972G0(this.f78797f1);
        m84662Bc();
        C40582j.m165150b(this.f78799h, "", "");
        if (this.f78822s1 != null) {
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.f78822s1);
        }
        EventBus.getDefault().unregister(this);
        C21591w c21591w = this.f78769M;
        if (c21591w != null) {
            c21591w.m85364v(this.f78794c1);
        }
        super.onDestroyView();
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ad  */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (position < this.f78803j.getHeaderViewsCount()) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        this.f78760D = true;
        if (position - this.f78803j.getHeaderViewsCount() < this.f78821s.size()) {
            this.f78821s.get(position - this.f78803j.getHeaderViewsCount());
        } else {
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof SharedData) {
                SharedData sharedData = this.f78831z.get((position - this.f78803j.getHeaderViewsCount()) - this.f78821s.size());
                if (!C26117w.m106852d(sharedData.getType() + "", "100000001")) {
                    if (!C26117w.m106852d(sharedData.getType() + "", "100000006")) {
                        if (C26117w.m106852d(sharedData.getType() + "", "100000004")) {
                            m84558Lc(sharedData);
                        }
                    } else {
                        m84566Oc(sharedData, 2);
                    }
                }
            } else if (itemAtPosition instanceof TalentData) {
                m84675Mc(this.f78775R.get((position - this.f78803j.getHeaderViewsCount()) - this.f78821s.size()));
            } else if ((itemAtPosition instanceof RecommendResource) && this.f78817q != null) {
                ((RecommendResource) itemAtPosition).getResource();
            }
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        this.f78798g1 = true;
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: rc */
    public final void m84699rc(Result result) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            int iOptInt = jSONObject.optInt("result");
            result.setStatus(iOptInt);
            if (iOptInt == 0) {
                result.setMessage(jSONObject.optString("errorMsg"));
                return;
            }
            ListData listData = new ListData();
            int iOptInt2 = jSONObject.optInt("cpage");
            int iOptInt3 = jSONObject.optInt("totalPage");
            int iOptInt4 = jSONObject.optInt("count");
            ArrayList arrayList = new ArrayList();
            m84643sc(arrayList, jSONObject.optJSONArray("channelList"));
            listData.setPage(iOptInt2);
            listData.setPageCount(iOptInt3);
            listData.setList(arrayList);
            listData.setAllCount(iOptInt4);
            result.setData(listData);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.resource.C21249s.f
    /* renamed from: s8 */
    public void mo83945s8() {
        if (isAdded()) {
            m84590Wb();
        }
    }

    @Override // com.chaoxing.core.ChildFragment
    /* renamed from: y9 */
    public void mo24540y9() {
        super.mo24540y9();
        if (this.f78774Q == 0) {
            this.f78787Z = false;
            m84685Xb(true);
        }
        if (this.f78798g1) {
            m84653wb();
        }
    }

    /* renamed from: Yb */
    public final void m84686Yb(List<RecommendResource> resourceList) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ib */
    public void m84550Ib() {
    }

    /* renamed from: Ob */
    private void m84565Ob() {
    }

    /* renamed from: Bc */
    public final void m84662Bc() {
    }

    /* renamed from: Cc */
    public void m84664Cc() {
    }
}
