package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bm.C2994b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8784t2;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14133d0;
import com.chaoxing.mobile.group.C14168f0;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.DynamicGroup;
import com.chaoxing.mobile.group.DynamicNote;
import com.chaoxing.mobile.group.DynamicPersonInfo;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.DynamicRecommendList;
import com.chaoxing.mobile.group.DynamicSubject;
import com.chaoxing.mobile.group.DynamicTopic;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Group4Newest;
import com.chaoxing.mobile.group.GroupUnreadMessage;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.dao.C14147i;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.group.p230ui.C15935u2;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.C17355j;
import com.chaoxing.mobile.note.DataDynamicListLoader;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.widget.DynamicListTitleBar;
import com.chaoxing.mobile.note.widget.FloatListRelativeLayout;
import com.chaoxing.mobile.note.widget.FloatListView;
import com.chaoxing.mobile.note.widget.ShareDynamicItemView;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.MsgLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32607e;
import dk.C32625w;
import dk.C32626x;
import dk.C32627y;
import hk.C33668q;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p548ek.C32825f;
import p578fh.C33064b;
import p770mj.C37762k;
import p985ud.InterfaceC40499d;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FlowerDynamicListFragment extends BaseFragment implements View.OnClickListener, C16970h.a, InterfaceC0165e {

    /* renamed from: Z0 */
    public static final int f63686Z0 = 1;

    /* renamed from: a1 */
    public static final String f63687a1 = "hideHeader";

    /* renamed from: b1 */
    public static final int f63688b1 = 3;

    /* renamed from: c1 */
    public static final int f63689c1 = 1;

    /* renamed from: d1 */
    public static final int f63690d1 = 2;

    /* renamed from: e1 */
    public static final int f63691e1 = 62227;

    /* renamed from: f1 */
    public static final int f63692f1 = 62228;

    /* renamed from: g1 */
    public static final int f63693g1 = 1085;

    /* renamed from: h1 */
    public static final int f63694h1 = 1004;

    /* renamed from: i1 */
    public static final int f63695i1 = 65320;

    /* renamed from: j1 */
    public static final int f63696j1 = 62241;

    /* renamed from: k1 */
    public static final int f63697k1 = 662;

    /* renamed from: l1 */
    public static final String f63698l1 = "FlowerDynamicListFragment";

    /* renamed from: m1 */
    public static final int f63699m1 = 20;

    /* renamed from: n1 */
    public static final int f63700n1 = 66;

    /* renamed from: o1 */
    public static final int f63701o1 = 65059;

    /* renamed from: p1 */
    public static final int f63702p1 = 5;

    /* renamed from: q1 */
    public static final int f63703q1 = 18;

    /* renamed from: r1 */
    public static final int f63704r1 = 19;

    /* renamed from: s1 */
    public static final int f63705s1 = 6;

    /* renamed from: t1 */
    public static final int f63706t1 = 2;

    /* renamed from: u1 */
    public static final int f63707u1 = 68;

    /* renamed from: v1 */
    public static final int f63708v1 = 33;

    /* renamed from: w1 */
    public static final int f63709w1 = 34;

    /* renamed from: A */
    public DynamicListTitleBar f63710A;

    /* renamed from: B */
    public C17337i f63711B;

    /* renamed from: C0 */
    public View f63713C0;

    /* renamed from: G */
    public int f63717G;

    /* renamed from: I */
    public C8784t2 f63719I;

    /* renamed from: K */
    public String f63721K;

    /* renamed from: M */
    public View f63723M;

    /* renamed from: N */
    public View f63724N;

    /* renamed from: O */
    public View f63725O;

    /* renamed from: P0 */
    public TextView f63727P0;

    /* renamed from: R */
    public int f63729R;

    /* renamed from: S */
    public C24207u f63730S;

    /* renamed from: T */
    public View f63731T;

    /* renamed from: V0 */
    public TextView f63734V0;

    /* renamed from: W */
    public C2994b f63735W;

    /* renamed from: W0 */
    public boolean f63736W0;

    /* renamed from: X */
    public View f63737X;

    /* renamed from: X0 */
    public int f63738X0;

    /* renamed from: Y */
    public FloatListRelativeLayout f63739Y;

    /* renamed from: a0 */
    public Activity f63742a0;

    /* renamed from: b0 */
    public InterfaceC0162b f63743b0;

    /* renamed from: c0 */
    public View f63744c0;

    /* renamed from: e */
    public List<Parcelable> f63745e;

    /* renamed from: f */
    public FloatListView f63746f;

    /* renamed from: g */
    public View f63747g;

    /* renamed from: h */
    public View f63748h;

    /* renamed from: i */
    public Button f63749i;

    /* renamed from: j */
    public Button f63750j;

    /* renamed from: k */
    public Button f63751k;

    /* renamed from: l */
    public TextView f63752l;

    /* renamed from: m */
    public ImageView f63753m;

    /* renamed from: n */
    public LoaderManager f63754n;

    /* renamed from: o */
    public String f63755o;

    /* renamed from: p */
    public String f63756p;

    /* renamed from: q */
    public String f63757q;

    /* renamed from: r */
    public String f63758r;

    /* renamed from: s */
    public String f63759s;

    /* renamed from: t */
    public ShareDynamicListAdapter f63760t;

    /* renamed from: u */
    public TextView f63761u;

    /* renamed from: v */
    public C40302u f63762v;

    /* renamed from: w */
    public C17334f f63763w;

    /* renamed from: x */
    public int f63764x;

    /* renamed from: y */
    public SearchBar f63765y;

    /* renamed from: z */
    public String f63766z;

    /* renamed from: C */
    public Boolean f63712C = Boolean.FALSE;

    /* renamed from: D */
    public int f63714D = 1;

    /* renamed from: E */
    public int f63715E = 0;

    /* renamed from: F */
    public Handler f63716F = new Handler();

    /* renamed from: H */
    public boolean f63718H = false;

    /* renamed from: J */
    public String f63720J = "";

    /* renamed from: L */
    public long f63722L = 0;

    /* renamed from: P */
    public String f63726P = "";

    /* renamed from: Q */
    public String f63728Q = "";

    /* renamed from: U */
    public boolean f63732U = false;

    /* renamed from: V */
    public int f63733V = -1;

    /* renamed from: Z */
    public String f63741Z = "";

    /* renamed from: Y0 */
    public C17328d f63740Y0 = new C17756l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$a */
    public class C17734a implements AdapterView.OnItemLongClickListener {
        public C17734a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            DynamicDataInfo dynamicDataInfo;
            int type;
            if (CommonUtils.isFastClick(500L) || C26119y.m106919e0(FlowerDynamicListFragment.this.f63742a0)) {
                return false;
            }
            Parcelable parcelable = (Parcelable) parent.getItemAtPosition(position);
            if (parcelable != null && (parcelable instanceof DynamicDataInfo) && ((type = (dynamicDataInfo = (DynamicDataInfo) parcelable).getType()) == 1 || type == 2)) {
                if (view instanceof ShareDynamicItemView) {
                    FlowerDynamicListFragment.this.m69287Ta(dynamicDataInfo, (ShareDynamicItemView) view, type);
                } else {
                    View viewM69307za = FlowerDynamicListFragment.this.m69307za(position);
                    if (viewM69307za instanceof ShareDynamicItemView) {
                        FlowerDynamicListFragment.this.m69287Ta(dynamicDataInfo, (ShareDynamicItemView) viewM69307za, type);
                    }
                }
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$a0 */
    public class DialogInterfaceOnClickListenerC17735a0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f63768a;

        public DialogInterfaceOnClickListenerC17735a0(final Topic4Newest val$topic4Newest) {
            this.f63768a = val$topic4Newest;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            FlowerDynamicListFragment.this.m69247jb(this.f63768a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$b */
    public class C17736b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ ShareDynamicItemView f63770a;

        public C17736b(final ShareDynamicItemView val$item) {
            this.f63770a = val$item;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f63770a.f69075X0.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$b0 */
    public class DialogInterfaceOnClickListenerC17737b0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f63772a;

        public DialogInterfaceOnClickListenerC17737b0(final NoteInfo val$mNote) {
            this.f63772a = val$mNote;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            FlowerDynamicListFragment.this.m69243hb(this.f63772a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$c */
    public class ViewOnClickListenerC17738c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f63774a;

        /* renamed from: b */
        public final /* synthetic */ int f63775b;

        /* renamed from: c */
        public final /* synthetic */ DynamicDataInfo f63776c;

        public ViewOnClickListenerC17738c(final PopupWindow val$pw, final int val$type, final DynamicDataInfo val$dataInfo) {
            this.f63774a = val$pw;
            this.f63775b = val$type;
            this.f63776c = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f63774a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f63774a.dismiss();
            }
            if (this.f63775b == 1) {
                Topic4Newest topic = this.f63776c.getTopic();
                Group4Newest circle = this.f63776c.getCircle();
                Group group = new Group();
                group.setId(circle.getId());
                group.setLogo(circle.getLogo());
                group.setName(circle.getName());
                group.setIsCheck(circle.getIsCheck());
                topic.setGroup(group);
                C17351f.m67369e(FlowerDynamicListFragment.this.f63742a0, C13449m.m51853n(topic));
            } else {
                C17351f.m67369e(FlowerDynamicListFragment.this.f63742a0, C13449m.m51839b(FlowerDynamicListFragment.this.f63742a0, this.f63776c.getNote()));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$c0 */
    public class ViewOnClickListenerC17739c0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f63778a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f63779b;

        public ViewOnClickListenerC17739c0(final DynamicDataInfo val$mNoteInfo, final PopupWindow val$popupWindow) {
            this.f63778a = val$mNoteInfo;
            this.f63779b = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FlowerDynamicListFragment.this.m69212La(this.f63778a);
            this.f63779b.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$d */
    public class ViewOnClickListenerC17740d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f63781a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f63782b;

        public ViewOnClickListenerC17740d(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f63781a = val$pw;
            this.f63782b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f63781a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f63781a.dismiss();
            }
            FlowerDynamicListFragment.this.m69299na(this.f63782b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$d0 */
    public class ViewOnClickListenerC17741d0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f63784a;

        public ViewOnClickListenerC17741d0(final PopupWindow val$popupWindow) {
            this.f63784a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f63784a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$e */
    public class ViewOnClickListenerC17742e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f63786a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f63787b;

        public ViewOnClickListenerC17742e(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f63786a = val$pw;
            this.f63787b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f63786a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f63786a.dismiss();
            }
            FlowerDynamicListFragment.this.m69283Oa(this.f63787b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$e0 */
    public class ViewOnClickListenerC17743e0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f63789a;

        public ViewOnClickListenerC17743e0(final PopupWindow val$popupWindow) {
            this.f63789a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f63789a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$f */
    public class ViewOnClickListenerC17744f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f63791a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f63792b;

        public ViewOnClickListenerC17744f(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f63791a = val$pw;
            this.f63792b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f63791a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f63791a.dismiss();
            }
            FlowerDynamicListFragment.this.m69215Na(this.f63792b.getNote());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$f0 */
    public class C17745f0 implements AdapterView.OnItemClickListener {
        public C17745f0() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (!CommonUtils.isFastClick(1000L) && !C26119y.m106919e0(FlowerDynamicListFragment.this.f63742a0)) {
                Parcelable parcelable = (Parcelable) parent.getItemAtPosition(position);
                if (parcelable == null) {
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                if (parcelable instanceof DynamicDataInfo) {
                    FlowerDynamicListFragment.this.m69298lb((DynamicDataInfo) parcelable, 1);
                } else if (parcelable instanceof DynamicRecommend) {
                    FlowerDynamicListFragment.this.m69286Sa((DynamicRecommend) parcelable);
                } else if (parcelable instanceof DynamicRecommendList) {
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                if (!C26117w.m106867s(FlowerDynamicListFragment.this.f63766z)) {
                    EventBus.getDefault().post(new C33064b(FlowerDynamicListFragment.this.f63742a0));
                }
                if (FlowerDynamicListFragment.this.f63743b0 != null) {
                    FlowerDynamicListFragment.this.f63743b0.mo914w8();
                }
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$g */
    public class ViewOnTouchListenerC17746g implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ int f63795a;

        /* renamed from: b */
        public final /* synthetic */ int f63796b;

        /* renamed from: c */
        public final /* synthetic */ PopupWindow f63797c;

        public ViewOnTouchListenerC17746g(final int val$finalW, final int val$finalH, final PopupWindow val$pw) {
            this.f63795a = val$finalW;
            this.f63796b = val$finalH;
            this.f63797c = val$pw;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int x11 = (int) event.getX();
            int y11 = (int) event.getY();
            int i11 = this.f63795a;
            int i12 = this.f63796b;
            if (event.getAction() == 0 && (x11 < 0 || x11 >= i11 || y11 < 0 || y11 >= i12)) {
                PopupWindow popupWindow = this.f63797c;
                if (popupWindow != null && popupWindow.isShowing()) {
                    this.f63797c.dismiss();
                }
                return true;
            }
            if (event.getAction() == 4) {
                PopupWindow popupWindow2 = this.f63797c;
                if (popupWindow2 != null && popupWindow2.isShowing()) {
                    this.f63797c.dismiss();
                }
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$g0 */
    public class C17747g0 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public DynamicDataInfo f63799a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 6) {
                return new DepDataLoader(FlowerDynamicListFragment.this.f63742a0, args, String.class);
            }
            return null;
        }

        public C17747g0(DynamicDataInfo dynamicDataInfo) {
            this.f63799a = dynamicDataInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            FlowerDynamicListFragment.this.f63754n.destroyLoader(6);
            FlowerDynamicListFragment.this.f63747g.setVisibility(8);
            String errorMsg = "";
            if (data == null || data.getResult() != 1) {
                if (data != null && !C26117w.m106867s(data.getErrorMsg())) {
                    errorMsg = data.getErrorMsg();
                }
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，关闭动态中该内容失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(FlowerDynamicListFragment.this.f63742a0, errorMsg).m23623s();
                return;
            }
            C6518a.m23606k(FlowerDynamicListFragment.this.f63742a0, data.getMsg()).m23623s();
            int i11 = 0;
            while (i11 < FlowerDynamicListFragment.this.f63745e.size()) {
                Parcelable parcelable = (Parcelable) FlowerDynamicListFragment.this.f63745e.get(i11);
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (dynamicDataInfo.getType() == 1 && C26117w.m106852d(dynamicDataInfo.getCircle().getId(), this.f63799a.getCircle().getId())) {
                        FlowerDynamicListFragment.this.f63745e.remove(dynamicDataInfo);
                        i11--;
                    }
                }
                i11++;
            }
            if (!FlowerDynamicListFragment.this.f63745e.isEmpty()) {
                FlowerDynamicListFragment.this.f63760t.notifyDataSetChanged();
                return;
            }
            FlowerDynamicListFragment.this.f63745e = new ArrayList();
            FlowerDynamicListFragment flowerDynamicListFragment = FlowerDynamicListFragment.this;
            flowerDynamicListFragment.f63714D = 1;
            flowerDynamicListFragment.f63715E = 0;
            FlowerDynamicListFragment.this.f63760t.m71079f(true);
            FlowerDynamicListFragment.this.f63728Q = "";
            FlowerDynamicListFragment.this.f63726P = "";
            FlowerDynamicListFragment.this.m69277Fa(true);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$h */
    public class C17748h implements Observer<Note> {
        public C17748h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note != null) {
                Intent intent = new Intent(FlowerDynamicListFragment.this.f63742a0, (Class<?>) MoveFolderActivity.class);
                intent.putExtra("selNote", C32825f.m133578j().m133584b(note));
                FlowerDynamicListFragment.this.startActivityForResult(intent, 662);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$h0 */
    public class C17749h0 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public DynamicDataInfo f63802a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 5) {
                return new DepDataLoader(FlowerDynamicListFragment.this.f63742a0, args, String.class);
            }
            return null;
        }

        public C17749h0(DynamicDataInfo dynamicDataInfo) {
            this.f63802a = dynamicDataInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            FlowerDynamicListFragment.this.f63754n.destroyLoader(5);
            FlowerDynamicListFragment.this.f63747g.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，话题删除失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(FlowerDynamicListFragment.this.f63742a0, errorMsg).m23623s();
                return;
            }
            C14183l.m54785a().m54786b();
            C6518a.m23606k(FlowerDynamicListFragment.this.f63742a0, data.getMsg()).m23623s();
            FlowerDynamicListFragment.this.f63745e.remove(this.f63802a);
            FlowerDynamicListFragment.this.f63760t.notifyDataSetChanged();
            FlowerDynamicListFragment.this.m69257ob();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$i */
    public class DialogInterfaceOnClickListenerC17750i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f63804a;

        public DialogInterfaceOnClickListenerC17750i(final DynamicDataInfo val$dynamicDataInfo) {
            this.f63804a = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            FlowerDynamicListFragment.this.m69302ta(this.f63804a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$i0 */
    public class C17751i0 implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C17751i0() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 2) {
                return new DepDataLoader(FlowerDynamicListFragment.this.getActivity(), args, String.class);
            }
            return null;
        }

        public /* synthetic */ C17751i0(FlowerDynamicListFragment flowerDynamicListFragment, ViewOnClickListenerC17754k viewOnClickListenerC17754k) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x003d A[PHI: r1
  0x003d: PHI (r1v1 int) = (r1v0 int), (r1v0 int), (r1v3 int) binds: [B:3:0x0010, B:5:0x001c, B:13:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            int iOptInt;
            int iOptInt2;
            FlowerDynamicListFragment.this.f63754n.destroyLoader(2);
            int i11 = 0;
            if (data.getResult() == 1) {
                String data2 = data.getData();
                if (C26117w.m106867s(data2)) {
                    iOptInt = 0;
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(data2);
                        iOptInt2 = jSONObject.optInt("totalPraiseCount", 0);
                        try {
                            i11 = iOptInt2;
                            iOptInt = jSONObject.optInt("totalReadCount", 0);
                        } catch (JSONException e11) {
                            e = e11;
                            e.printStackTrace();
                            i11 = iOptInt2;
                            iOptInt = 0;
                            FlowerDynamicListFragment.this.f63727P0.setText(String.valueOf(i11));
                            FlowerDynamicListFragment.this.f63734V0.setText(String.valueOf(iOptInt));
                        }
                    } catch (JSONException e12) {
                        e = e12;
                        iOptInt2 = 0;
                    }
                }
            }
            FlowerDynamicListFragment.this.f63727P0.setText(String.valueOf(i11));
            FlowerDynamicListFragment.this.f63734V0.setText(String.valueOf(iOptInt));
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$j */
    public class DialogInterfaceOnClickListenerC17752j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f63807a;

        public DialogInterfaceOnClickListenerC17752j(final DynamicDataInfo val$dynamicDataInfo) {
            this.f63807a = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            FlowerDynamicListFragment.this.m69301sa(this.f63807a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$j0 */
    public class C17753j0 implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public ContactPersonInfo f63809a;

        public C17753j0(ContactPersonInfo personInfo) {
            this.f63809a = personInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> data) {
            FlowerDynamicListFragment.this.f63754n.destroyLoader(33);
            FlowerDynamicListFragment.this.f63747g.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败了，稍候再试吧";
                }
                C6518a.m23606k(FlowerDynamicListFragment.this.f63742a0, errorMsg).m23623s();
                return;
            }
            if (this.f63809a.getTopsign() == 1) {
                FlowerDynamicListFragment.this.f63730S.m98845z(this.f63809a.getUid());
            } else {
                FlowerDynamicListFragment.this.f63730S.m98775D0(this.f63809a.getUid());
            }
            FlowerDynamicListFragment.this.f63760t.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 33) {
                return new MsgLoader(FlowerDynamicListFragment.this.f63742a0, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$k */
    public class ViewOnClickListenerC17754k implements View.OnClickListener {
        public ViewOnClickListenerC17754k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!C26117w.m106867s(FlowerDynamicListFragment.this.f63757q)) {
                C37762k.m155292b(FlowerDynamicListFragment.this.f63742a0, FlowerDynamicListFragment.this.f63757q);
            } else if (!C26117w.m106867s(FlowerDynamicListFragment.this.f63758r)) {
                C37762k.m155294d(FlowerDynamicListFragment.this.f63742a0, FlowerDynamicListFragment.this.f63758r);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$k0 */
    public class C17755k0 implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public DynamicDataInfo f63812a;

        /* renamed from: b */
        public Boolean f63813b;

        public C17755k0(DynamicDataInfo dynamicDataInfo, Boolean add) {
            this.f63812a = dynamicDataInfo;
            this.f63813b = add;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> tMsg) {
            FlowerDynamicListFragment.this.f63754n.destroyLoader(34);
            FlowerDynamicListFragment.this.f63747g.setVisibility(8);
            if (tMsg == null || tMsg.getResult() != 1) {
                String errorMsg = (tMsg == null || C26117w.m106867s(tMsg.getErrorMsg())) ? "" : tMsg.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败了，稍候再试吧";
                }
                C6518a.m23606k(FlowerDynamicListFragment.this.f63742a0, errorMsg).m23623s();
                return;
            }
            boolean zBooleanValue = this.f63813b.booleanValue();
            for (Parcelable parcelable : FlowerDynamicListFragment.this.f63745e) {
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (dynamicDataInfo.getType() == 1 && dynamicDataInfo.getCircle().getId().equals(this.f63812a.getCircle().getId())) {
                        dynamicDataInfo.getCircle().setAttention(zBooleanValue ? 1 : 0);
                    }
                }
            }
            FlowerDynamicListFragment.this.f63760t.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 34) {
                return new MsgLoader(FlowerDynamicListFragment.this.f63742a0, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$l */
    public class C17756l extends C17328d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$l$a */
        public class a implements Observer<NoteBook> {

            /* renamed from: a */
            public final /* synthetic */ DynamicDataInfo f63816a;

            public a(final DynamicDataInfo val$mNoteInfo) {
                this.f63816a = val$mNoteInfo;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(NoteBook noteBook) {
                if (noteBook != null) {
                    NoteListResultFragment.m70746Ya(FlowerDynamicListFragment.this.f63742a0, noteBook);
                } else {
                    FlowerDynamicListFragment.this.m69259pa(this.f63816a);
                }
            }
        }

        public C17756l() {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: A */
        public void mo67080A(DynamicDataInfo dynamicDataInfo) {
            FlowerDynamicListFragment.this.m69224Ua(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: B */
        public void mo67081B(NoteInfo noteInfo) {
            FlowerDynamicListFragment.this.m69226Va(noteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: b */
        public void mo67083b(DynamicDataInfo dynamicDataInfo) {
            FlowerDynamicListFragment.this.m69295ja(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: d */
        public void mo67085d(DynamicDataInfo dynamicDataInfo) {
            FlowerDynamicListFragment.this.m69296ka(dynamicDataInfo, true);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: e */
        public void mo67086e(DynamicDataInfo mNoteInfo) {
            FlowerDynamicListFragment.this.m69281Ka(mNoteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: f */
        public void mo67087f(DynamicDataInfo dynamicDataInfo) {
            FlowerDynamicListFragment.this.m69259pa(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: g */
        public void mo67088g(DynamicDataInfo dynamicDataInfo) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            FlowerDynamicListFragment.this.m69300oa(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: h */
        public void mo67089h(String notebookCid, String notebookName) {
            FlowerDynamicListFragment.this.m69261qa(notebookCid, notebookName);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: m */
        public void mo67094m(DynamicDataInfo dynamicDataInfo) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            FlowerDynamicListFragment.this.m69263ra(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: n */
        public void mo67095n(DynamicDataInfo mNoteInfo) {
            FlowerDynamicListFragment.this.m69282Ma(mNoteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: o */
        public void mo67096o(DynamicDataInfo dynamicDataInfo) {
            FlowerDynamicListFragment.this.m69283Oa(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: z */
        public void mo67107z(DynamicDataInfo dynamicDataInfo) {
            FlowerDynamicListFragment.this.m69239fb(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: w */
        public void mo67104w(DynamicDataInfo mNoteInfo) {
            String notebookCid = mNoteInfo.getNote().getNotebookCid();
            if (C26117w.m106867s(notebookCid)) {
                FlowerDynamicListFragment.this.m69220Ra();
            } else {
                C32825f.m133578j().m133594m(FlowerDynamicListFragment.this.getContext().getApplicationContext(), notebookCid).observe(FlowerDynamicListFragment.this, new a(mNoteInfo));
            }
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: x */
        public void mo67105x(DynamicDataInfo mNoteInfo, View v11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$l0 */
    public final class C17757l0 implements LoaderManager.LoaderCallbacks<TDataDynamicList<DynamicDataInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$l0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ TDataDynamicList val$data;

            public a(final TDataDynamicList val$data) {
                this.val$data = val$data;
            }

            @Override // java.lang.Runnable
            public void run() {
                String errorMsg;
                NBSRunnableInstrumentation.preRunMethod(this);
                FlowerDynamicListFragment.this.f63747g.setVisibility(8);
                if (FlowerDynamicListFragment.this.f63760t != null && FlowerDynamicListFragment.this.f63760t.getCount() == 0) {
                    FlowerDynamicListFragment.this.f63748h.setVisibility(0);
                    FlowerDynamicListFragment.this.f63724N.setVisibility(8);
                }
                TDataDynamicList tDataDynamicList = this.val$data;
                if (tDataDynamicList != null && !C26117w.m106867s(tDataDynamicList.getErrorMsg())) {
                    errorMsg = this.val$data.getErrorMsg();
                } else {
                    errorMsg = "";
                }
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败";
                }
                if (FlowerDynamicListFragment.this.f63745e.isEmpty()) {
                    C6518a.m23606k(FlowerDynamicListFragment.this.f63742a0, errorMsg).m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$l0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!FlowerDynamicListFragment.this.f63746f.m107071v() && !FlowerDynamicListFragment.this.f63746f.m107070u()) {
                    FlowerDynamicListFragment.this.f63746f.m107074y();
                } else {
                    FlowerDynamicListFragment.this.f63746f.m107075z(true, null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17757l0() {
        }

        public /* synthetic */ C17757l0(FlowerDynamicListFragment flowerDynamicListFragment, ViewOnClickListenerC17754k viewOnClickListenerC17754k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataDynamicList<DynamicDataInfo>> loader, final TDataDynamicList<DynamicDataInfo> data) {
            FlowerDynamicListFragment.this.f63754n.destroyLoader(66);
            FlowerDynamicListFragment.this.f63746f.m107125i();
            FlowerDynamicListFragment.this.f63761u.setVisibility(8);
            FlowerDynamicListFragment.this.f63748h.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                FlowerDynamicListFragment.this.f63716F.postDelayed(new a(data), 1000L);
            } else {
                FlowerDynamicListFragment flowerDynamicListFragment = FlowerDynamicListFragment.this;
                if (flowerDynamicListFragment.f63714D == 1) {
                    flowerDynamicListFragment.f63745e.clear();
                }
                FlowerDynamicListFragment.this.f63726P = data.getData().getIndex_updateTime() + "";
                FlowerDynamicListFragment.this.f63728Q = data.getData().getIndex_Id() + "";
                if (FlowerDynamicListFragment.this.f63745e.isEmpty()) {
                    FlowerDynamicListFragment.this.f63760t.m71081h(FlowerDynamicListFragment.this.f63745e);
                }
                List<DynamicDataInfo> list = data.getData().getList();
                if (FlowerDynamicListFragment.this.f63743b0 == null) {
                    FlowerDynamicListFragment.this.m69290Za(list, false);
                } else if (list != null && !list.isEmpty()) {
                    FlowerDynamicListFragment.this.f63745e.addAll(list);
                }
                FlowerDynamicListFragment flowerDynamicListFragment2 = FlowerDynamicListFragment.this;
                if (flowerDynamicListFragment2.f63714D == 3) {
                    flowerDynamicListFragment2.f63715E = flowerDynamicListFragment2.f63745e.size();
                }
                if (FlowerDynamicListFragment.this.f63726P.equals("-1")) {
                    FlowerDynamicListFragment.this.f63746f.setHasMoreData(false);
                } else {
                    FlowerDynamicListFragment.this.f63746f.setHasMoreData(true);
                }
                if (FlowerDynamicListFragment.this.f63745e.isEmpty() || !FlowerDynamicListFragment.this.f63732U) {
                    FlowerDynamicListFragment.this.f63724N.setVisibility(0);
                    FlowerDynamicListFragment.this.f63732U = false;
                    FlowerDynamicListFragment.this.f63747g.setVisibility(8);
                } else {
                    FlowerDynamicListFragment.this.f63724N.setVisibility(0);
                }
                FlowerDynamicListFragment.this.f63760t.notifyDataSetChanged();
                FlowerDynamicListFragment.this.f63747g.setVisibility(8);
                if (FlowerDynamicListFragment.this.f63745e.isEmpty()) {
                    FlowerDynamicListFragment.this.f63761u.setVisibility(0);
                    if (C26117w.m106867s(data.getMsg())) {
                        FlowerDynamicListFragment.this.f63761u.setText(C8207R.string.has_no_data);
                    } else {
                        FlowerDynamicListFragment.this.m69291bb(data.getMsg());
                    }
                } else {
                    FlowerDynamicListFragment.this.m69276Ea();
                }
                FlowerDynamicListFragment.this.f63714D++;
            }
            FlowerDynamicListFragment.this.f63716F.post(new b());
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataDynamicList<DynamicDataInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 66) {
                return new DataDynamicListLoader(FlowerDynamicListFragment.this.f63742a0, args, DynamicDataInfo.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataDynamicList<DynamicDataInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$m */
    public class DialogInterfaceOnClickListenerC17758m implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f63819a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f63820b;

        public DialogInterfaceOnClickListenerC17758m(final int val$type, final DynamicDataInfo val$dynamicDataInfo) {
            this.f63819a = val$type;
            this.f63820b = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            int i11 = this.f63819a;
            if (i11 == 1) {
                FlowerDynamicListFragment.this.m69293db(this.f63820b, false);
            } else if (i11 == 2) {
                FlowerDynamicListFragment.this.m69294eb(this.f63820b.getCreateId(), false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$m0 */
    public class C17759m0 implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public DynamicDataInfo f63822a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 2) {
                return new MsgLoader(FlowerDynamicListFragment.this.f63742a0, args, String.class);
            }
            return null;
        }

        public C17759m0(DynamicDataInfo dynamicDataInfo) {
            this.f63822a = dynamicDataInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> data) {
            FlowerDynamicListFragment.this.f63754n.destroyLoader(2);
            FlowerDynamicListFragment.this.f63747g.setVisibility(8);
            String errorMsg = "";
            if (data == null || data.getResult() != 1) {
                if (data != null && !C26117w.m106867s(data.getErrorMsg())) {
                    errorMsg = data.getErrorMsg();
                }
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "关闭失败了,请重试";
                }
                C6518a.m23606k(FlowerDynamicListFragment.this.f63742a0, errorMsg).m23623s();
                return;
            }
            C6518a.m23606k(FlowerDynamicListFragment.this.f63742a0, data.getMsg()).m23623s();
            int i11 = 0;
            while (i11 < FlowerDynamicListFragment.this.f63745e.size()) {
                Parcelable parcelable = (Parcelable) FlowerDynamicListFragment.this.f63745e.get(i11);
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (dynamicDataInfo.getType() == 2 && C26117w.m106852d(dynamicDataInfo.getNote().getCreaterPuid(), this.f63822a.getNote().getCreaterPuid())) {
                        FlowerDynamicListFragment.this.f63745e.remove(dynamicDataInfo);
                        i11--;
                    }
                }
                i11++;
            }
            if (!FlowerDynamicListFragment.this.f63745e.isEmpty()) {
                FlowerDynamicListFragment.this.f63760t.notifyDataSetChanged();
                return;
            }
            FlowerDynamicListFragment.this.f63745e = new ArrayList();
            FlowerDynamicListFragment flowerDynamicListFragment = FlowerDynamicListFragment.this;
            flowerDynamicListFragment.f63714D = 1;
            flowerDynamicListFragment.f63760t.m71079f(true);
            FlowerDynamicListFragment.this.f63715E = 0;
            FlowerDynamicListFragment.this.f63728Q = "";
            FlowerDynamicListFragment.this.f63726P = "";
            FlowerDynamicListFragment.this.m69277Fa(true);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$n */
    public class DialogInterfaceOnClickListenerC17760n implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f63824a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f63825b;

        public DialogInterfaceOnClickListenerC17760n(final int val$type, final DynamicDataInfo val$dynamicDataInfo) {
            this.f63824a = val$type;
            this.f63825b = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (this.f63824a != 1) {
                if (FlowerDynamicListFragment.this.f63730S.m98823k0(this.f63825b.getCreateId())) {
                    FlowerDynamicListFragment.this.m69294eb(this.f63825b.getCreateId(), false);
                    return;
                } else {
                    FlowerDynamicListFragment.this.m69275Ca(this.f63825b);
                    return;
                }
            }
            Group4Newest circle = this.f63825b.getCircle();
            if (circle == null || circle.getAttention() != 1) {
                FlowerDynamicListFragment.this.m69297la(this.f63825b);
            } else {
                FlowerDynamicListFragment.this.m69293db(this.f63825b, false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$n0 */
    public final class C17761n0 implements LoaderManager.LoaderCallbacks<TMsg<DynamicDataInfo>> {
        public C17761n0() {
        }

        public /* synthetic */ C17761n0(FlowerDynamicListFragment flowerDynamicListFragment, ViewOnClickListenerC17754k viewOnClickListenerC17754k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<DynamicDataInfo>> loader, TMsg<DynamicDataInfo> data) {
            DynamicDataInfo msg;
            FlowerDynamicListFragment.this.f63754n.destroyLoader(18);
            if (data.getResult() != 1 || (msg = data.getMsg()) == null) {
                return;
            }
            int type = msg.getType();
            for (Parcelable parcelable : FlowerDynamicListFragment.this.f63745e) {
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (type == 2 && dynamicDataInfo.getType() == 2 && dynamicDataInfo.getNote().getCid().equals(msg.getNote().getCid())) {
                        msg.getNote().setFlowerData(dynamicDataInfo.getNote().getFlowerData());
                        msg.getNote().setOpenedState(dynamicDataInfo.getNote().getOpenedState());
                        dynamicDataInfo.setNote(msg.getNote());
                        if (FlowerDynamicListFragment.this.f63760t != null) {
                            FlowerDynamicListFragment.this.f63760t.notifyDataSetChanged();
                            return;
                        }
                        return;
                    }
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<DynamicDataInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 18) {
                return new MsgLoader(FlowerDynamicListFragment.this.f63742a0, args, DynamicDataInfo.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<DynamicDataInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$o */
    public class C17762o implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f63828a;

        public C17762o(final DynamicDataInfo val$dynamicDataInfo) {
            this.f63828a = val$dynamicDataInfo;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object object) {
            C17373o.m67576n(FlowerDynamicListFragment.this.f63742a0).m67579j(this.f63828a.getNote().getCid(), null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$o0 */
    public final class C17763o0 implements LoaderManager.LoaderCallbacks<TMsg<DynamicDataInfo>> {

        /* renamed from: a */
        public String f63830a;

        public C17763o0(String id2) {
            this.f63830a = id2;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<DynamicDataInfo>> loader, TMsg<DynamicDataInfo> data) {
            DynamicDataInfo msg;
            FlowerDynamicListFragment.this.f63754n.destroyLoader(19);
            if (data.getResult() != 1 || (msg = data.getMsg()) == null || msg.getTopic() == null || msg.getCircle() == null) {
                return;
            }
            int type = msg.getType();
            for (int i11 = 0; i11 < FlowerDynamicListFragment.this.f63745e.size(); i11++) {
                Parcelable parcelable = (Parcelable) FlowerDynamicListFragment.this.f63745e.get(i11);
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (type == 1 && dynamicDataInfo.getType() == 1) {
                        Topic4Newest topic = dynamicDataInfo.getTopic();
                        if (this.f63830a.equals(topic.getId() + "")) {
                            FlowerDynamicListFragment.this.f63745e.remove(parcelable);
                            FlowerDynamicListFragment.this.f63745e.add(i11, msg);
                            if (FlowerDynamicListFragment.this.f63760t != null) {
                                FlowerDynamicListFragment.this.f63760t.notifyDataSetChanged();
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<DynamicDataInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 19) {
                return new MsgLoader(FlowerDynamicListFragment.this.f63742a0, args, DynamicDataInfo.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<DynamicDataInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$p */
    public class RunnableC17764p implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17764p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FlowerDynamicListFragment.this.f63746f.m107074y();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$q */
    public class RunnableC17765q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17765q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FlowerDynamicListFragment.this.f63746f.m107075z(true, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$r */
    public class ViewOnClickListenerC17766r implements View.OnClickListener {
        public ViewOnClickListenerC17766r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FlowerDynamicListFragment.this.m69253mb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$s */
    public class C17767s implements PullToRefreshListView.InterfaceC26152c {
        public C17767s() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            FlowerDynamicListFragment.this.m69229Xa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$t */
    public class C17768t implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C17768t() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            if (C26119y.m106919e0(FlowerDynamicListFragment.this.f63742a0)) {
                return;
            }
            FlowerDynamicListFragment.this.m69277Fa(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$u */
    public class C17769u implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (firstVisibleItem + visibleItemCount <= FlowerDynamicListFragment.this.f63715E || totalItemCount <= 0 || FlowerDynamicListFragment.this.f63715E <= 0) {
                FlowerDynamicListFragment.this.f63753m.setVisibility(8);
            } else {
                FlowerDynamicListFragment.this.f63753m.setVisibility(0);
            }
        }

        public C17769u() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$v */
    public class ViewOnClickListenerC17770v implements View.OnClickListener {
        public ViewOnClickListenerC17770v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FlowerDynamicListFragment.this.m69253mb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$w */
    public class RunnableC17771w implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17771w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FlowerDynamicListFragment.this.f63746f.smoothScrollToPosition(0);
            FlowerDynamicListFragment.this.m69229Xa();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$x */
    public class C17772x implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f63837a;

        public C17772x(final NoteInfo val$noteInfo) {
            this.f63837a = val$noteInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData.getResult() == 1) {
                C14183l.m54785a().m54786b();
                C17355j.m67430a().m67433d(this.f63837a, NotifyFrom.TOPICBODY);
            }
            this.f63837a.setPraiseing(false);
            C17355j.m67430a().m67436g(this.f63837a.isPraiseing(), NotifyFrom.TOPICBODY, this.f63837a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$y */
    public class C17773y implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f63839a;

        public C17773y(final Topic4Newest val$topic4Newest) {
            this.f63839a = val$topic4Newest;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData.getResult() == 1) {
                C14183l.m54785a().m54786b();
                C14133d0.m54344a().m54347d(this.f63839a, NotifyFrom.TOPICBODY);
            }
            FlowerDynamicListFragment.this.f63712C = Boolean.FALSE;
            C14133d0.m54344a().m54350g(FlowerDynamicListFragment.this.f63712C.booleanValue(), NotifyFrom.TOPICBODY, this.f63839a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FlowerDynamicListFragment$z */
    public class C17774z implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f63841a;

        public C17774z(final NoteInfo val$noteInfo) {
            this.f63841a = val$noteInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note == null || !(note.getEditStatus() == 5 || note.getEditStatus() == 3)) {
                FlowerDynamicListFragment.this.m69241gb(this.f63841a);
            } else {
                C6518a.m23606k(FlowerDynamicListFragment.this.f63742a0, FlowerDynamicListFragment.this.f63742a0.getResources().getString(C8207R.string.forward_note_sync_message)).m23623s();
            }
        }
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* renamed from: Da */
    private void m69202Da(View view) {
        this.f63724N = this.f63765y.findViewById(C8207R.id.container);
        this.f63737X = this.f63731T.findViewById(C8207R.id.noteNoticeBar);
        DynamicListTitleBar dynamicListTitleBar = (DynamicListTitleBar) view.findViewById(C8207R.id.viewTitleBar);
        this.f63710A = dynamicListTitleBar;
        dynamicListTitleBar.setOnClickListener(new ViewOnClickListenerC17766r());
        this.f63727P0 = (TextView) this.f63713C0.findViewById(C8207R.id.tvPraiseCount);
        this.f63734V0 = (TextView) this.f63713C0.findViewById(C8207R.id.tvReadCount);
        this.f63739Y = (FloatListRelativeLayout) view.findViewById(C8207R.id.vgFloat);
        FloatListView floatListView = (FloatListView) view.findViewById(C8207R.id.listView);
        this.f63746f = floatListView;
        floatListView.setFooterBackground(-657672);
        this.f63746f.setFooterPaddingBottom((int) C6514d.m23592a(this.f63742a0, 8.0f));
        TextView textView = (TextView) this.f63731T.findViewById(C8207R.id.tvNotice);
        int i11 = this.f63733V;
        String str = (i11 == 1 ? "他" : i11 == 0 ? "她" : "TA") + "的部分笔记，不在查看权限范围内哦";
        this.f63741Z = str;
        textView.setText(str);
        View viewFindViewById = view.findViewById(C8207R.id.viewCover);
        this.f63744c0 = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f63747g = view.findViewById(C8207R.id.viewLoading);
        this.f63748h = view.findViewById(C8207R.id.viewReload);
        View viewFindViewById2 = view.findViewById(C8207R.id.viewReload2);
        this.f63725O = viewFindViewById2;
        viewFindViewById2.setClickable(false);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f63761u = textView2;
        textView2.setText("亲，小伙伴还没有共享笔记哦");
        this.f63748h.setOnClickListener(this);
        this.f63746f.mo107119c();
        this.f63746f.setOnRefreshListener(new C17767s());
        this.f63746f.setLoadNextPageListener(new C17768t());
        this.f63746f.setOnScrollListener(new C17769u());
        if (this.f63743b0 == null && TextUtils.isEmpty(this.f63755o) && this.f63717G != 1) {
            this.f63746f.m107148O(this.f63765y);
            this.f63732U = true;
        }
        if ((!TextUtils.isEmpty(this.f63757q) || !TextUtils.isEmpty(this.f63758r)) && this.f63743b0 == null) {
            String uid = AccountManager.m97946E().m97969F().getUid();
            if (uid.equals(this.f63757q) || uid.equals(this.f63758r)) {
                if (this.f63738X0 != 1) {
                    this.f63746f.addHeaderView(this.f63713C0);
                }
                this.f63736W0 = true;
                m69278Ga();
            }
        }
        this.f63765y.setOnClickListener(this);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f63749i = button;
        button.setOnClickListener(this);
        this.f63749i.setText("");
        this.f63749i.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.navigation_img_back, 0, 0, 0);
        this.f63750j = (Button) view.findViewById(C8207R.id.btnRight);
        this.f63751k = (Button) view.findViewById(C8207R.id.btnRight2);
        this.f63752l = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f63753m = (ImageView) view.findViewById(C8207R.id.ivBackTop);
        this.f63723M = view.findViewById(C8207R.id.container);
        this.f63753m.setOnClickListener(new ViewOnClickListenerC17770v());
        C16970h.m65788k(this);
        m69252ma();
    }

    /* renamed from: Ia */
    public static FlowerDynamicListFragment m69208Ia(String noteBookCid, String noteBookName, String kw2) {
        FlowerDynamicListFragment flowerDynamicListFragment = new FlowerDynamicListFragment();
        if (!C26117w.m106867s(noteBookCid)) {
            Bundle bundle = new Bundle();
            bundle.putString("noteBookCid", noteBookCid);
            bundle.putString("noteBookName", noteBookName);
            flowerDynamicListFragment.setArguments(bundle);
        }
        return flowerDynamicListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m69215Na(NoteInfo noteInfo) {
        if (noteInfo == null) {
            return;
        }
        C17267s.m66914h(this.f63742a0, 1, new Gson().m107913D(C13449m.m51839b(this.f63742a0, noteInfo)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ra */
    public void m69220Ra() {
        C8107h.m31050e(this, NoteListResultFragment.class, new Bundle(), 1085);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xa */
    public void m69229Xa() {
        this.f63745e = new ArrayList();
        this.f63714D = 1;
        this.f63715E = 0;
        this.f63726P = "";
        this.f63728Q = "";
        m69277Fa(false);
        if (!(TextUtils.isEmpty(this.f63757q) && TextUtils.isEmpty(this.f63758r)) && TextUtils.isEmpty(this.f63766z)) {
            String uid = AccountManager.m97946E().m97969F().getUid();
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (C26117w.m106852d(uid, this.f63757q) || C26117w.m106852d(puid, this.f63758r)) {
                m69278Ga();
            }
        }
    }

    /* renamed from: ab */
    private void m69233ab() {
        this.f63746f.setOnItemClickListener(new C17745f0());
        this.f63746f.setOnItemLongClickListener(new C17734a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m69239fb(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        if (dynamicDataInfo.getType() != 1) {
            NoteInfo note = dynamicDataInfo.getNote();
            C32825f.m133578j().m133593l(getContext().getApplicationContext(), note.getCid()).observe(this, new C17774z(note));
            return;
        }
        Topic4Newest topic = dynamicDataInfo.getTopic();
        Group4Newest circle = dynamicDataInfo.getCircle();
        Group group = new Group();
        group.setId(circle.getId());
        group.setLogo(circle.getLogo());
        group.setName(circle.getName());
        group.setIsCheck(circle.getIsCheck());
        topic.setGroup(group);
        if (circle.getIsCheck() == 1) {
            m69249kb(topic);
        } else {
            m69247jb(topic);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gb */
    public void m69241gb(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        if (C26117w.m106852d(mNote.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) || !(mNote.getOpenedState() == 0 || mNote.getOpenedState() == 2)) {
            m69243hb(mNote);
        } else {
            m69245ib(mNote);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hb */
    public void m69243hb(NoteInfo mNote) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51839b(this.f63742a0, mNote));
        C13449m.m51823M(this.f63742a0, sourceData);
    }

    /* renamed from: ib */
    private void m69245ib(final NoteInfo mNote) {
        CustomerDialog customerDialog = new CustomerDialog(this.f63742a0);
        if (mNote.getOpenedState() == 0) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_private_message));
        } else if (mNote.getOpenedState() == 2) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_limit_message));
        }
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC17737b0(mNote));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jb */
    public void m69247jb(Topic mTopic) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51853n(mTopic));
        C13449m.m51823M(this.f63742a0, sourceData);
    }

    /* renamed from: kb */
    private void m69249kb(final Topic4Newest topic4Newest) {
        CustomerDialog customerDialog = new CustomerDialog(this.f63742a0);
        customerDialog.m24858C(getString(C8207R.string.forward_topic_share_message));
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC17735a0(topic4Newest));
        customerDialog.show();
    }

    /* renamed from: ma */
    private void m69252ma() {
        this.f63723M.setBackgroundResource(C16970h.m65785g(this.f63742a0, C8207R.color.background));
        this.f63746f.setBackgroundResource(C16970h.m65785g(this.f63742a0, C8207R.color.background));
        this.f63752l.setTextColor(C16970h.m65782d(this.f63742a0, C8207R.color.CommentTextColor));
        this.f63710A.f68845c.setTextColor(C16970h.m65782d(this.f63742a0, C8207R.color.CommentTextColor));
        this.f63765y.m87451a(C16970h.m65784f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: mb */
    public void m69253mb() {
        FloatListView floatListView = this.f63746f;
        if (floatListView != null) {
            int firstVisiblePosition = floatListView.getFirstVisiblePosition();
            int lastVisiblePosition = this.f63746f.getLastVisiblePosition();
            if (firstVisiblePosition != 0 && lastVisiblePosition > 10) {
                this.f63746f.setSelection(10);
            }
            this.f63746f.postDelayed(new RunnableC17771w(), 20L);
            this.f63753m.setVisibility(8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        r4.setFlowerData(r3);
     */
    /* renamed from: nb */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m69255nb(List<UserFlower> list) {
        NoteInfo note;
        List<Parcelable> list2 = this.f63745e;
        if (list2 == null || list == null) {
            return;
        }
        for (Parcelable parcelable : list2) {
            if (parcelable instanceof DynamicDataInfo) {
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                int i11 = 0;
                while (true) {
                    if (i11 >= list.size()) {
                        break;
                    }
                    UserFlower userFlower = list.get(i11);
                    if (userFlower != null) {
                        int type = dynamicDataInfo.getType();
                        if (type != 1) {
                            if (type == 2 && (note = dynamicDataInfo.getNote()) != null && C26117w.m106852d(note.getCreaterPuid(), userFlower.getPuid())) {
                                note.setFlowerData(userFlower);
                                break;
                            }
                        } else {
                            Topic4Newest topic = dynamicDataInfo.getTopic();
                            if (topic != null) {
                                if (C26117w.m106852d(topic.getCreaterId() + "", userFlower.getUid()) || C26117w.m106852d(topic.getCreate_puid(), userFlower.getPuid())) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    i11++;
                }
            }
        }
        this.f63760t.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ob */
    public void m69257ob() {
        if (!this.f63745e.isEmpty()) {
            this.f63761u.setVisibility(8);
            this.f63716F.postDelayed(new RunnableC17765q(), 500L);
        } else {
            this.f63761u.setVisibility(0);
            this.f63716F.postDelayed(new RunnableC17764p(), 500L);
            m69291bb("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qa */
    public void m69261qa(String notebookCid, String notebookName) {
        Intent intent = new Intent(this.f63742a0, (Class<?>) ShareNoteListActivity.class);
        intent.putExtra("noteBookCid", notebookCid);
        intent.putExtra("noteBookName", notebookName);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ra */
    public void m69263ra(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        m69298lb(dynamicDataInfo, 2);
    }

    /* renamed from: xa */
    private void m69270xa(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        this.f63754n.destroyLoader(18);
        String strM86909V8 = C21883s.m86909V8(this.f63742a0, mNote.getCid(), 1, 200);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86909V8);
        this.f63754n.initLoader(18, bundle, new C17761n0(this, null));
    }

    /* renamed from: Aa */
    public final void m69273Aa(DynamicSubject dynamicSubject) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(dynamicSubject.getResUrl());
        webViewerParams.setTitle(dynamicSubject.getResTitle());
        webViewerParams.setUseClientTool(1);
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(this.f63742a0, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f63742a0.startActivity(intent);
    }

    /* renamed from: Ba */
    public final void m69274Ba() {
        if (this.f63738X0 == 1) {
            DynamicListTitleBar dynamicListTitleBar = this.f63710A;
            if (dynamicListTitleBar != null) {
                dynamicListTitleBar.setVisibility(8);
            }
            FloatListView floatListView = this.f63746f;
            if (floatListView != null) {
                floatListView.setCanRefresh(false);
            }
        }
    }

    /* renamed from: Fa */
    public final void m69277Fa(boolean forceRefresh) {
        if ((!C26117w.m106867s(this.f63766z) || this.f63743b0 == null) && !AccountManager.m97946E().m98012c0()) {
            if (!C33960f.m137136l(this.f63742a0)) {
                this.f63748h.setVisibility(0);
                return;
            }
            this.f63754n.destroyLoader(66);
            if (this.f63760t.getCount() == 0) {
                this.f63747g.setVisibility(0);
                this.f63761u.setVisibility(8);
            }
            this.f63748h.setVisibility(8);
            String strM69305wa = m69305wa(forceRefresh);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM69305wa);
            if (!this.f63720J.equals("note") && !this.f63720J.equals("topic")) {
                this.f63720J.equals(UserFlowerDetailDialog.f77516A);
            }
            this.f63754n.initLoader(66, bundle, new C17757l0(this, null));
        }
    }

    /* renamed from: Ga */
    public final void m69278Ga() {
        this.f63754n.destroyLoader(2);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87130k9(AccountManager.m97946E().m97969F().getPuid()));
        this.f63754n.initLoader(2, bundle, new C17751i0(this, null));
    }

    /* renamed from: Ha */
    public final GroupUnreadMessage m69279Ha(Group group) {
        GroupUnreadMessage groupUnreadMessage = new GroupUnreadMessage();
        groupUnreadMessage.setGroupId(group.getBbsid());
        groupUnreadMessage.setGroupName(group.getName());
        groupUnreadMessage.setLastUpdateTime(group.getLastUpdateTime());
        return groupUnreadMessage;
    }

    /* renamed from: Ja */
    public final void m69280Ja(final DynamicDataInfo dynamicDataInfo) {
        CustomerDialog customerDialog = new CustomerDialog(this.f63742a0);
        int type = dynamicDataInfo.getType();
        if (type == 1 || type == 2) {
            if (type == 1) {
                customerDialog.m24858C(getString(C8207R.string.Timeline_Donotshowatta));
            } else if (type == 2) {
                customerDialog.m24858C("确定取消特别关注？");
            }
            customerDialog.m24864I(getString(C8207R.string.Timeline_code_Cancel), null);
            customerDialog.m24869N(getString(C8207R.string.Timeline_code_Sure), new DialogInterfaceOnClickListenerC17758m(type, dynamicDataInfo));
            customerDialog.show();
        }
    }

    /* renamed from: Ka */
    public final void m69281Ka(final DynamicDataInfo dynamicDataInfo) {
        CustomerDialog customerDialog = new CustomerDialog(this.f63742a0);
        int type = dynamicDataInfo.getType();
        if (type == 1 || type == 2) {
            if (type == 1) {
                Group4Newest circle = dynamicDataInfo.getCircle();
                if (circle == null || circle.getAttention() != 1) {
                    customerDialog.m24858C(getString(C8207R.string.Timeline_Donotshow));
                } else {
                    customerDialog.m24858C(getString(C8207R.string.Timeline_Donotshowatta));
                }
            } else if (type == 2) {
                if (this.f63730S.m98823k0(dynamicDataInfo.getCreateId())) {
                    customerDialog.m24858C(getString(C8207R.string.Timeline_Donotshowatta));
                } else {
                    customerDialog.m24858C(getString(C8207R.string.Timeline_Donotshow));
                }
            }
            customerDialog.m24864I(getString(C8207R.string.Timeline_code_Cancel), null);
            customerDialog.m24869N(getString(C8207R.string.Timeline_code_Sure), new DialogInterfaceOnClickListenerC17760n(type, dynamicDataInfo));
            customerDialog.show();
        }
    }

    /* renamed from: Ma */
    public void m69282Ma(DynamicDataInfo mNoteInfo) {
        Group parent;
        if (this.f63720J.equals(UserFlowerDetailDialog.f77516A) || this.f63720J.equals("note") || this.f63720J.equals("topic")) {
            if (mNoteInfo.getType() == 2) {
                Bundle arguments = getArguments();
                NoteInfo note = mNoteInfo.getNote();
                if (note != null) {
                    arguments.putString("noteBookCid", note.getNotebookCid());
                    arguments.putString("noteBookName", note.getNotebookName());
                }
                C8107h.m31047b(this.f63742a0, FlowerDynamicListFragment.class, arguments, true);
                return;
            }
            if (mNoteInfo.getType() == 1) {
                mNoteInfo.getTopic();
                Group4Newest circle = mNoteInfo.getCircle();
                if (circle == null || (parent = circle.getParent()) == null) {
                    return;
                }
                try {
                    if (C26117w.m106865q(parent.getId())) {
                        return;
                    }
                    if (Integer.parseInt(parent.getId()) <= 0) {
                        return;
                    }
                    C14125v.m54295j(getActivity(), parent);
                    if (parent.getGroupUnReadMsgCount() > 0) {
                        m69303ua().m54433p(m69279Ha(parent));
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f63766z = keyword;
        this.f63745e.clear();
        this.f63714D = 1;
        this.f63715E = 0;
        this.f63728Q = "";
        this.f63726P = "";
        m69277Fa(true);
    }

    /* renamed from: Pa */
    public final void m69284Pa(final DynamicDataInfo mNoteInfo, View v11) {
        View viewInflate = LayoutInflater.from(this.f63742a0).inflate(C8207R.layout.dynamic_popwindow_view, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvAddAttention);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvShield);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.tvCancel);
        viewInflate.findViewById(C8207R.id.llReport);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rlpop);
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.llShield);
        textView.setVisibility(8);
        if (mNoteInfo.getType() == 1) {
            textView2.setText("不显示该小组动态");
        } else {
            textView2.setText("不显示Ta的动态");
        }
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC17739c0(mNoteInfo, popupWindow));
        textView3.setOnClickListener(new ViewOnClickListenerC17741d0(popupWindow));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC17743e0(popupWindow));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(v11, 80, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: Qa */
    public final void m69285Qa(DynamicDataInfo noteInfo, int openType) {
        NoteInfo note;
        LastReply lastReply;
        int type = noteInfo.getType();
        if (openType == 1) {
            if (type == 2) {
                NoteInfo note2 = noteInfo.getNote();
                Intent intent = new Intent(this.f63742a0, (Class<?>) ShowNoteActivity.class);
                intent.putExtra("noteId", note2.getCid());
                if (noteInfo.getIsRecom() == 1) {
                    intent.putExtra(C10883e.f36843a, C10883e.f36893z);
                } else {
                    intent.putExtra(C10883e.f36843a, C10883e.f36814A);
                }
                intent.putExtra("canClickTitle", true);
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, note2.isCooperateNote());
                intent.putExtra("createrId", note2.getCreaterId());
                intent.putExtra("createrPuId", note2.getCreaterPuid());
                intent.putExtra("notebookCid", note2.getNotebookCid());
                if (TextUtils.isEmpty(note2.getNotebookName())) {
                    note2.setNotebookName(getString(C8207R.string.comment_root_folder));
                }
                intent.putExtra("notebookName", note2.getNotebookName());
                startActivity(intent);
                return;
            }
            if (type == 1) {
                Topic4Newest topic = noteInfo.getTopic();
                Group group = new Group();
                group.setId(topic.getCircleId() + "");
                group.setName(topic.getCircleName());
                if (noteInfo.getCircle() != null) {
                    group.setBbsid(noteInfo.getCircle().getBbsid());
                }
                TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 5);
                if (noteInfo.getIsRecom() == 1) {
                    topicArgsBean.setExtraFrom(C10883e.f36893z);
                } else {
                    topicArgsBean.setExtraFrom(C10883e.f36814A);
                }
                C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
                Bundle bundle = new Bundle();
                C12265d.m47318b().m47322e("topic", noteInfo.getTopic());
                bundle.putLong("topicId", noteInfo.getTopic().getId());
                bundle.putString("groupId", noteInfo.getTopic().getCircleId() + "");
                bundle.putString(C14164z.f48667f, noteInfo.getTopic().getCircleName());
                if (noteInfo.getCircle() != null) {
                    bundle.putString("groupBBSId", noteInfo.getCircle().getBbsid());
                }
                bundle.putInt("from", 5);
                if (noteInfo.getIsRecom() == 1) {
                    bundle.putInt(C10883e.f36843a, C10883e.f36893z);
                } else {
                    bundle.putInt(C10883e.f36843a, C10883e.f36814A);
                }
                Intent intent2 = new Intent(this.f63742a0, (Class<?>) TopicBodyActivity.class);
                intent2.putExtra("args", bundle);
                startActivityForResult(intent2, 62228);
                return;
            }
            return;
        }
        if (openType == 2) {
            if (type != 1) {
                if (type == 2) {
                    NoteInfo note3 = noteInfo.getNote();
                    Intent intent3 = new Intent(this.f63742a0, (Class<?>) ShowNoteActivity.class);
                    intent3.putExtra("noteId", note3.getCid());
                    intent3.putExtra(NewCommonHtmlEditorFragment.f25548R1, note3.isCooperateNote());
                    if (noteInfo.getIsRecom() == 1) {
                        intent3.putExtra(C10883e.f36843a, C10883e.f36893z);
                    } else {
                        intent3.putExtra(C10883e.f36843a, C10883e.f36814A);
                    }
                    intent3.putExtra("canClickTitle", true);
                    intent3.putExtra("createrPuId", note3.getCreaterPuid());
                    intent3.putExtra("createrId", note3.getCreaterId());
                    intent3.putExtra("notebookCid", note3.getNotebookCid());
                    intent3.putExtra("notebookName", note3.getNotebookName());
                    intent3.putExtra("isScrollToReply", true);
                    this.f63742a0.startActivity(intent3);
                    return;
                }
                return;
            }
            Topic4Newest topic2 = noteInfo.getTopic();
            Group group2 = new Group();
            group2.setId(topic2.getCircleId() + "");
            group2.setName(topic2.getCircleName());
            if (noteInfo.getCircle() != null) {
                group2.setBbsid(noteInfo.getCircle().getBbsid());
            }
            TopicArgsBean topicArgsBean2 = new TopicArgsBean(group2, topic2, 9);
            if (noteInfo.getIsRecom() == 1) {
                topicArgsBean2.setExtraFrom(C10883e.f36893z);
            } else {
                topicArgsBean2.setExtraFrom(C10883e.f36814A);
            }
            C14108f0.m54197h().m54217p(getActivity(), topicArgsBean2);
            Bundle bundle2 = new Bundle();
            C12265d.m47318b().m47322e("topic", noteInfo.getTopic());
            bundle2.putLong("topicId", noteInfo.getTopic().getId());
            bundle2.putString("groupId", noteInfo.getTopic().getCircleId() + "");
            bundle2.putString(C14164z.f48667f, noteInfo.getTopic().getCircleName());
            if (noteInfo.getCircle() != null) {
                bundle2.putString("groupBBSId", noteInfo.getCircle().getBbsid());
            }
            bundle2.putInt("from", 9);
            if (noteInfo.getIsRecom() == 1) {
                bundle2.putInt(C10883e.f36843a, C10883e.f36893z);
            } else {
                bundle2.putInt(C10883e.f36843a, C10883e.f36814A);
            }
            Intent intent4 = new Intent(this.f63742a0, (Class<?>) TopicBodyActivity.class);
            intent4.putExtra("args", bundle2);
            this.f63742a0.startActivity(intent4);
            return;
        }
        if (openType == 3) {
            if (type != 1) {
                if (type != 2 || (lastReply = (note = noteInfo.getNote()).getLastReply()) == null) {
                    return;
                }
                Intent intent5 = new Intent(this.f63742a0, (Class<?>) ShowNoteActivity.class);
                intent5.putExtra("noteId", note.getCid());
                intent5.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
                intent5.putExtra("from", C10883e.f36823G);
                intent5.putExtra(C33668q.f128739i, lastReply.getReplyId());
                if (noteInfo.getIsRecom() == 1) {
                    intent5.putExtra(C10883e.f36843a, C10883e.f36893z);
                } else {
                    intent5.putExtra(C10883e.f36843a, C10883e.f36814A);
                }
                intent5.putExtra("canClickTitle", true);
                intent5.putExtra("createrPuId", note.getCreaterPuid());
                intent5.putExtra("createrId", note.getCreaterId());
                intent5.putExtra("notebookCid", note.getNotebookCid());
                intent5.putExtra("notebookName", note.getNotebookName());
                this.f63742a0.startActivity(intent5);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f63698l1, "openDynamicInfo...openType 31");
            Topic4Newest topic3 = noteInfo.getTopic();
            Group group3 = new Group();
            group3.setId(topic3.getCircleId() + "");
            group3.setName(topic3.getCircleName());
            if (noteInfo.getCircle() != null) {
                group3.setBbsid(noteInfo.getCircle().getBbsid());
            }
            TopicArgsBean topicArgsBean3 = new TopicArgsBean(group3, topic3, 3);
            if (noteInfo.getIsRecom() == 1) {
                topicArgsBean3.setExtraFrom(C10883e.f36893z);
            } else {
                topicArgsBean3.setExtraFrom(C10883e.f36814A);
            }
            C14108f0.m54197h().m54217p(getActivity(), topicArgsBean3);
            Topic4Newest topic4 = noteInfo.getTopic();
            LastReply lastReply2 = topic4.getLastReply();
            if (lastReply2 == null) {
                return;
            }
            Bundle bundle3 = new Bundle();
            C12265d.m47318b().m47322e("topic", topic3);
            bundle3.putLong("topicId", topic4.getId());
            bundle3.putString("groupId", topic4.getCircleId() + "");
            bundle3.putString(C14164z.f48667f, topic4.getCircleName());
            if (noteInfo.getCircle() != null) {
                bundle3.putString("groupBBSId", noteInfo.getCircle().getBbsid());
            }
            bundle3.putInt("from", 3);
            bundle3.putLong(C33668q.f128739i, lastReply2.getReplyId());
            if (noteInfo.getIsRecom() == 1) {
                bundle3.putInt(C10883e.f36843a, C10883e.f36893z);
            } else {
                bundle3.putInt(C10883e.f36843a, C10883e.f36814A);
            }
            Intent intent6 = new Intent(this.f63742a0, (Class<?>) TopicBodyActivity.class);
            intent6.putExtra("args", bundle3);
            this.f63742a0.startActivity(intent6);
        }
    }

    /* renamed from: Ta */
    public final void m69287Ta(final DynamicDataInfo dataInfo, final ShareDynamicItemView item, int type) {
        if (dataInfo == null) {
            return;
        }
        if (type == 1) {
            Topic4Newest topic = dataInfo.getTopic();
            if (topic == null) {
                return;
            }
            if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), topic.getCreate_puid())) {
                if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), topic.getCreaterId() + "")) {
                    return;
                }
            }
        }
        item.f69075X0.setVisibility(0);
        View viewInflate = LayoutInflater.from(this.f63742a0).inflate(C8207R.layout.pw_toolbar_3, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f63742a0.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new C17736b(item));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn0_0);
        button.setVisibility(0);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.line0_0);
        viewFindViewById.setVisibility(0);
        button.setText(getString(C8207R.string.forward_copy));
        button.setOnClickListener(new ViewOnClickListenerC17738c(popupWindow, type, dataInfo));
        Button button2 = (Button) viewInflate.findViewById(C8207R.id.btn0);
        button2.setText(getString(C8207R.string.common_move));
        button2.setOnClickListener(new ViewOnClickListenerC17740d(popupWindow, dataInfo));
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.line0);
        View viewFindViewById3 = viewInflate.findViewById(C8207R.id.line1);
        Button button3 = (Button) viewInflate.findViewById(C8207R.id.btn1);
        button3.setText(getString(C25727R.string.common_delete));
        button3.setOnClickListener(new ViewOnClickListenerC17742e(popupWindow, dataInfo));
        Button button4 = (Button) viewInflate.findViewById(C8207R.id.btn2);
        button4.setText(getString(C8207R.string.pcenter_notice_daiban));
        button4.setOnClickListener(new ViewOnClickListenerC17744f(popupWindow, dataInfo));
        if (type == 2) {
            button2.setVisibility(0);
            button3.setVisibility(0);
            viewFindViewById2.setVisibility(0);
            button4.setVisibility(8);
            viewFindViewById3.setVisibility(8);
            NoteInfo note = dataInfo.getNote();
            if (note != null && !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), note.getCreaterPuid()) && !C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), note.getCreaterId())) {
                button2.setVisibility(8);
                button3.setVisibility(8);
                viewFindViewById2.setVisibility(8);
                viewFindViewById3.setVisibility(8);
                viewFindViewById.setVisibility(8);
            }
        } else if (type == 1) {
            button2.setVisibility(8);
            button3.setVisibility(0);
            viewFindViewById2.setVisibility(8);
            button4.setVisibility(8);
            viewFindViewById3.setVisibility(8);
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        popupWindow.setTouchInterceptor(new ViewOnTouchListenerC17746g(measuredWidth, measuredHeight, popupWindow));
        Rect rect = new Rect();
        if (item.getVisibility() == 0) {
            item.getGlobalVisibleRect(rect);
        }
        int i11 = (-measuredHeight) + rect.top;
        int iM23592a = (int) C6514d.m23592a(getContext(), 30.0f);
        if (i11 < iM23592a) {
            i11 = iM23592a;
        }
        popupWindow.showAtLocation(item, 48, 0, i11);
        C6778g.m24682d().m24684b(popupWindow);
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f63743b0 = listener;
    }

    /* renamed from: Ya */
    public void m69289Ya() {
        this.f63745e.clear();
        this.f63760t.notifyDataSetChanged();
        FloatListView floatListView = this.f63746f;
        if (floatListView == null) {
            return;
        }
        floatListView.m107074y();
        this.f63746f.setSelection(0);
        this.f63747g.setVisibility(0);
        this.f63714D = 1;
        this.f63726P = "";
        this.f63728Q = "";
        this.f63715E = 0;
        m69277Fa(true);
    }

    /* renamed from: Za */
    public final void m69290Za(List<DynamicDataInfo> tempList, boolean isAddFirst) {
        if (tempList == null) {
            return;
        }
        int i11 = 0;
        while (i11 < tempList.size()) {
            DynamicDataInfo dynamicDataInfo = tempList.get(i11);
            int type = dynamicDataInfo.getType();
            int i12 = 0;
            while (true) {
                if (i12 < this.f63745e.size()) {
                    Parcelable parcelable = this.f63745e.get(i12);
                    if (parcelable instanceof DynamicDataInfo) {
                        DynamicDataInfo dynamicDataInfo2 = (DynamicDataInfo) parcelable;
                        if (type != dynamicDataInfo2.getType()) {
                            continue;
                        } else if (type == 1) {
                            if (dynamicDataInfo.getTopic().getId() == dynamicDataInfo2.getTopic().getId()) {
                                this.f63745e.remove(dynamicDataInfo2);
                                break;
                            }
                        } else if (type == 2) {
                            if (C26117w.m106852d(dynamicDataInfo.getNote().getCid(), dynamicDataInfo2.getNote().getCid())) {
                                this.f63745e.remove(dynamicDataInfo2);
                                break;
                            }
                        } else if ((type == 3 || type == 4) && C26117w.m106852d(dynamicDataInfo.getData().getResUrl(), dynamicDataInfo2.getData().getResUrl())) {
                            tempList.remove(dynamicDataInfo);
                            i11--;
                            break;
                        }
                    }
                    i12++;
                }
            }
            i11++;
        }
        if (isAddFirst) {
            if (tempList.isEmpty()) {
                return;
            }
            this.f63745e.addAll(0, tempList);
        } else {
            if (tempList.isEmpty()) {
                return;
            }
            this.f63745e.addAll(tempList);
        }
    }

    /* renamed from: cb */
    public final void m69292cb(DynamicDataInfo dynamicDataInfo, String puid, int status) {
        this.f63754n.destroyLoader(2);
        this.f63747g.setVisibility(0);
        String strM86979a8 = C21883s.m86979a8(AccountManager.m97946E().m97969F().getPuid(), puid, status);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86979a8);
        this.f63754n.initLoader(2, bundle, new C17759m0(dynamicDataInfo));
    }

    /* renamed from: db */
    public final void m69293db(DynamicDataInfo dynamicDataInfo, boolean z11) {
        this.f63754n.destroyLoader(34);
        String strM86930X1 = C21883s.m86930X1(dynamicDataInfo.getCircle().getId(), AccountManager.m97946E().m97969F().getUid(), z11 ? 1 : 0);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86930X1);
        this.f63747g.setVisibility(0);
        this.f63754n.initLoader(34, bundle, new C17755k0(dynamicDataInfo, Boolean.valueOf(z11)));
    }

    /* renamed from: eb */
    public void m69294eb(String str, boolean z11) {
        this.f63754n.destroyLoader(33);
        String strM86922W7 = C21883s.m86922W7(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), "", str, z11 ? 1 : 0);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86922W7);
        this.f63747g.setVisibility(0);
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(str);
        contactPersonInfo.setTopsign(z11 ? 1 : 0);
        this.f63754n.initLoader(33, bundle, new C17753j0(contactPersonInfo));
    }

    /* renamed from: ka */
    public void m69296ka(DynamicDataInfo dynamicDataInfo, boolean add) {
        NoteInfo note;
        if (dynamicDataInfo == null) {
            return;
        }
        int type = dynamicDataInfo.getType();
        if (type != 1) {
            if (type != 2 || (note = dynamicDataInfo.getNote()) == null) {
                return;
            }
            String createrPuid = note.getCreaterPuid();
            if (C26117w.m106867s(createrPuid)) {
                return;
            }
            ValidateFriendActivity.m100023s5(this.f63742a0, 65059, createrPuid, !add);
            return;
        }
        Topic4Newest topic = dynamicDataInfo.getTopic();
        if (topic == null) {
            return;
        }
        String str = topic.getCreaterId() + "";
        String create_puid = topic.getCreate_puid();
        if (!C26117w.m106867s(str)) {
            ValidateFriendActivity.m100022q5(this.f63742a0, 65059, str, !add);
        } else {
            if (C26117w.m106867s(create_puid)) {
                return;
            }
            ValidateFriendActivity.m100023s5(this.f63742a0, 65059, create_puid, !add);
        }
    }

    /* renamed from: la */
    public final void m69297la(DynamicDataInfo dynamicDataInfo) {
        try {
            this.f63754n.destroyLoader(6);
            this.f63747g.setVisibility(0);
            String strM86774M = C21883s.m86774M(dynamicDataInfo.getTopic().getCircleId(), AccountManager.m97946E().m97969F().getUid(), 0);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86774M);
            this.f63754n.initLoader(6, bundle, new C17747g0(dynamicDataInfo));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: oa */
    public void m69300oa(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        m69298lb(dynamicDataInfo, 3);
    }

    @Subscribe
    public void onNoteDel(C32625w event) {
        Note noteM132613a;
        List<Parcelable> list;
        NoteInfo note;
        if (C26119y.m106919e0(this.f63742a0) || (noteM132613a = event.m132613a()) == null || noteM132613a.getEditStatus() == 5 || (list = this.f63745e) == null || list.isEmpty()) {
            return;
        }
        Iterator<Parcelable> it = this.f63745e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Parcelable next = it.next();
            if (next instanceof DynamicDataInfo) {
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) next;
                if (dynamicDataInfo.getType() == 2 && (note = dynamicDataInfo.getNote()) != null && C26117w.m106852d(noteM132613a.getCid(), note.getCid())) {
                    this.f63745e.remove(dynamicDataInfo);
                    break;
                }
            }
        }
        this.f63760t.notifyDataSetChanged();
    }

    /* renamed from: sa */
    public final void m69301sa(DynamicDataInfo dynamicDataInfo) {
        this.f63745e.remove(dynamicDataInfo);
        this.f63760t.notifyDataSetChanged();
        EventBus.getDefault().post(new C32625w(dynamicDataInfo.getNote()));
        this.f63722L = System.currentTimeMillis();
        m69257ob();
        C32825f.m133578j().m133603v(dynamicDataInfo.getNote(), getContext().getApplicationContext()).observe(this, new C17762o(dynamicDataInfo));
    }

    /* renamed from: ta */
    public final void m69302ta(DynamicDataInfo dynamicDataInfo) {
        try {
            this.f63754n.destroyLoader(5);
            this.f63747g.setVisibility(0);
            Topic4Newest topic = dynamicDataInfo.getTopic();
            String strM87227r1 = C21883s.m87227r1(AccountManager.m97946E().m97969F().getPuid(), String.valueOf(topic.getCircleId()), topic.getBbsid(), topic.getUuid(), String.valueOf(topic.getId()));
            Bundle bundle = new Bundle();
            bundle.putString("url", strM87227r1);
            this.f63754n.initLoader(5, bundle, new C17749h0(dynamicDataInfo));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: va */
    public int m69304va() {
        return C8207R.layout.fragment_share_group_list;
    }

    /* renamed from: wa */
    public String m69305wa(boolean forceRefresh) {
        int width = (int) (C6515e.m23596a(this.f63742a0).getWidth() - C6514d.m23592a(this.f63742a0, 30.0f));
        return this.f63720J.equals("note") ? C21883s.m86906V5(this.f63742a0, 5, "", this.f63758r, this.f63717G, 20, this.f63766z, this.f63721K, null, width, this.f63726P, this.f63728Q) : this.f63720J.equals("topic") ? C21883s.m86906V5(this.f63742a0, 4, "", this.f63758r, this.f63717G, 20, this.f63766z, this.f63721K, null, width, this.f63726P, this.f63728Q) : C21883s.m86906V5(this.f63742a0, 1, "", this.f63758r, this.f63717G, 20, this.f63766z, this.f63721K, null, width, this.f63726P, this.f63728Q);
    }

    /* renamed from: za */
    public View m69307za(int pos) {
        int firstVisiblePosition = this.f63746f.getFirstVisiblePosition();
        int childCount = (this.f63746f.getChildCount() + firstVisiblePosition) - 1;
        if (pos < firstVisiblePosition || pos > childCount) {
            return this.f63746f.getAdapter().getView(pos, null, this.f63746f);
        }
        return this.f63746f.getChildAt(pos - firstVisiblePosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: La */
    public void m69212La(final DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1 || type == 2) {
            if (type == 1) {
                m69297la(dynamicDataInfo);
            } else if (type == 2) {
                m69275Ca(dynamicDataInfo);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ua */
    public void m69224Ua(DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            m69288Wa(dynamicDataInfo.getTopic());
        } else if (type == 2) {
            m69226Va(dynamicDataInfo.getNote());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Va */
    public void m69226Va(NoteInfo noteInfo) {
        String strM86830Q;
        if (noteInfo.isPraiseing()) {
            return;
        }
        if (noteInfo.getIsPraise() == 0) {
            strM86830Q = C21883s.m86827Pa(this.f63742a0, noteInfo.getCid());
        } else {
            strM86830Q = C21883s.m86830Q(this.f63742a0, noteInfo.getCid());
        }
        if (noteInfo.getIsPraise() == 0) {
            noteInfo.setIsPraise(1);
            noteInfo.setPraise_count(noteInfo.getPraise_count() + 1);
            noteInfo.addS_praisecount(1);
        } else {
            noteInfo.setIsPraise(0);
            noteInfo.setPraise_count(noteInfo.getPraise_count() - 1);
            noteInfo.delS_praisecount(1);
        }
        this.f63760t.notifyDataSetChanged();
        C14168f0 c14168f0 = new C14168f0(this.f63742a0);
        noteInfo.setPraiseing(true);
        C17355j.m67430a().m67436g(noteInfo.isPraiseing(), NotifyFrom.TOPICBODY, noteInfo);
        c14168f0.m54600d(this, strM86830Q, new C17772x(noteInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m69259pa(DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            int circleId = dynamicDataInfo.getTopic().getCircleId();
            if (circleId > 0) {
                C14125v.m54296k(getActivity(), circleId + "", null, dynamicDataInfo.getTopic().getCircleName());
                return;
            }
            return;
        }
        if (type == 2) {
            NoteInfo note = dynamicDataInfo.getNote();
            m69261qa(note.getNotebookCid(), note.getNotebookName() + "(" + note.getCreaterName() + ")");
        }
    }

    /* renamed from: Ca */
    public final void m69275Ca(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo.getNote() == null) {
            return;
        }
        m69292cb(dynamicDataInfo, dynamicDataInfo.getNote().getCreaterPuid(), 1);
    }

    @Override // com.chaoxing.mobile.main.C16970h.a
    /* renamed from: O1 */
    public void mo36092O1() {
        m69252ma();
        this.f63760t.notifyDataSetChanged();
    }

    /* renamed from: Oa */
    public final void m69283Oa(final DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            new CustomerDialog(this.f63742a0).m24858C("话题删除后将无法恢复！\n确认删除？").m24864I(getString(C8207R.string.Timeline_code_Cancel), null).m24869N(getString(C8207R.string.gTimeline_Delete), new DialogInterfaceOnClickListenerC17750i(dynamicDataInfo)).show();
        } else if (type == 2) {
            new CustomerDialog(this.f63742a0).m24858C(getString(C8207R.string.note_deletenoteinfo)).m24864I(getString(C8207R.string.Timeline_code_Cancel), null).m24869N(getString(C8207R.string.gTimeline_Delete), new DialogInterfaceOnClickListenerC17752j(dynamicDataInfo)).show();
        }
    }

    /* renamed from: Sa */
    public final void m69286Sa(DynamicRecommend dynamicRecommend) {
        int id2;
        int type = dynamicRecommend.getType();
        if (type == 1) {
            DynamicTopic dynamicTopic = dynamicRecommend.getDynamicTopic();
            if (dynamicTopic != null) {
                Group group = new Group();
                group.setId(dynamicTopic.getCircleId() + "");
                group.setName(dynamicTopic.getCircleName());
                Topic topic = new Topic();
                topic.setId((long) dynamicTopic.getId());
                TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 5);
                topicArgsBean.setExtraFrom(C10883e.f36814A);
                C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
                Bundle bundle = new Bundle();
                bundle.putLong("topicId", dynamicTopic.getId());
                bundle.putString("groupId", dynamicTopic.getCircleId() + "");
                bundle.putString(C14164z.f48667f, dynamicTopic.getCircleName());
                bundle.putInt("from", 5);
                bundle.putInt(C10883e.f36843a, C10883e.f36814A);
                Intent intent = new Intent(this.f63742a0, (Class<?>) TopicBodyActivity.class);
                intent.putExtra("args", bundle);
                startActivityForResult(intent, 62228);
                return;
            }
            return;
        }
        if (type == 4) {
            DynamicNote dynamicNote = dynamicRecommend.getDynamicNote();
            if (dynamicNote != null) {
                Intent intent2 = new Intent(this.f63742a0, (Class<?>) ShowNoteActivity.class);
                intent2.putExtra("noteId", dynamicNote.getCid() + "");
                intent2.putExtra(C10883e.f36843a, C10883e.f36814A);
                intent2.putExtra("createrPuId", dynamicRecommend.getPuid());
                intent2.putExtra("notebookCid", dynamicNote.getNotebookCid());
                if (TextUtils.isEmpty(dynamicNote.getNotebookName())) {
                    dynamicNote.setNotebookName(getString(C8207R.string.comment_root_folder));
                }
                intent2.putExtra("canClickTitle", true);
                intent2.putExtra("notebookName", dynamicNote.getNotebookName());
                startActivity(intent2);
                return;
            }
            return;
        }
        if (type == 5) {
            DynamicGroup dynamicGroup = dynamicRecommend.getDynamicGroup();
            if (dynamicGroup != null && (id2 = dynamicGroup.getId()) > 0) {
                C14125v.m54296k(getActivity(), id2 + "", null, dynamicGroup.getName());
                return;
            }
            return;
        }
        if (type == 100000001) {
            DynamicSubject dynamicSubject = dynamicRecommend.getDynamicSubject();
            if (dynamicSubject != null) {
                m69273Aa(dynamicSubject);
                return;
            }
            return;
        }
        if (type == 100000006) {
            DynamicSubject dynamicSubject2 = dynamicRecommend.getDynamicSubject();
            if (dynamicSubject2 != null) {
                m69273Aa(dynamicSubject2);
                return;
            }
            return;
        }
        if (type == 200000001) {
            DynamicPersonInfo dynamicPersonInfo = dynamicRecommend.getDynamicPersonInfo();
            startActivity(C24702w.m101054a(getContext(), dynamicPersonInfo.getPuid() + ""));
        }
    }

    /* renamed from: Wa */
    public final void m69288Wa(Topic4Newest topic4Newest) {
        String strM86858S;
        if (topic4Newest.getIsPraise() == 0) {
            strM86858S = C21883s.m86883Ta(topic4Newest.getUuid(), AccountManager.m97946E().m97969F().getPuid(), topic4Newest.getBbsid());
        } else {
            strM86858S = C21883s.m86858S(topic4Newest.getUuid(), AccountManager.m97946E().m97969F().getPuid(), topic4Newest.getBbsid());
        }
        if (topic4Newest.getIsPraise() == 0) {
            topic4Newest.setIsPraise(1);
            topic4Newest.setPraise_count(topic4Newest.getPraise_count() + 1);
        } else {
            topic4Newest.setIsPraise(0);
            topic4Newest.setPraise_count(topic4Newest.getPraise_count() - 1);
        }
        this.f63760t.notifyDataSetChanged();
        C14168f0 c14168f0 = new C14168f0(this.f63742a0);
        this.f63712C = Boolean.TRUE;
        C14133d0.m54344a().m54350g(this.f63712C.booleanValue(), NotifyFrom.TOPICBODY, topic4Newest);
        c14168f0.m54600d(this, strM86858S, new C17773y(topic4Newest));
    }

    /* renamed from: bb */
    public final void m69291bb(String tip) {
        if (C26117w.m106867s(tip)) {
            this.f63761u.setText("亲，小伙伴还没有共享笔记哦");
        } else {
            this.f63761u.setText(tip);
        }
    }

    /* renamed from: ja */
    public void m69295ja(DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            m69293db(dynamicDataInfo, true);
        } else if (type == 2) {
            m69294eb(dynamicDataInfo.getCreateId(), true);
        }
    }

    /* renamed from: lb */
    public final void m69298lb(final DynamicDataInfo dynamicDataInfo, final int openType) {
        int type = dynamicDataInfo.getType();
        if (type != 3 && type != 4) {
            m69285Qa(dynamicDataInfo, openType);
        } else {
            m69273Aa(dynamicDataInfo.getData());
        }
    }

    /* renamed from: na */
    public void m69299na(DynamicDataInfo dataInfo) {
        if (dataInfo.getNote() == null) {
            return;
        }
        C32825f.m133578j().m133593l(getContext().getApplicationContext(), dataInfo.getNote().getCid()).observe(this, new C17748h());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f63745e = new ArrayList();
        ShareDynamicListAdapter shareDynamicListAdapter = new ShareDynamicListAdapter(this.f63742a0);
        this.f63760t = shareDynamicListAdapter;
        shareDynamicListAdapter.m71078e(!C26117w.m106867s(this.f63755o));
        this.f63764x = (int) ((C6515e.m23596a(this.f63742a0).getWidth() - C6514d.m23592a(this.f63742a0, 36.0f)) / 3.0f);
        this.f63729R = getResources().getDisplayMetrics().heightPixels;
        if (this.f63743b0 != null) {
            this.f63710A.setVisibility(8);
        } else if (!C26117w.m106867s(this.f63755o) || !C26117w.m106867s(this.f63757q) || !C26117w.m106867s(this.f63758r)) {
            this.f63760t.m71077d(false);
            this.f63710A.f68844b.setVisibility(8);
            this.f63752l.setVisibility(0);
            this.f63749i.setVisibility(0);
            String string = "";
            if (getArguments() != null) {
                string = getArguments().getString("aboutUserName", "");
            }
            if (!C26117w.m106867s(this.f63755o)) {
                this.f63752l.setText(this.f63756p);
            } else if (!C26117w.m106867s(this.f63757q) || !C26117w.m106867s(this.f63758r)) {
                if (!C26117w.m106867s(this.f63759s)) {
                    this.f63752l.setText(this.f63759s);
                } else if (!C26117w.m106867s(string)) {
                    if (this.f63720J.equals("topic")) {
                        SpannableString spannableString = new SpannableString(string + "的话题");
                        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0099ff")), 0, string.length(), 33);
                        this.f63752l.setText(spannableString);
                    } else {
                        SpannableString spannableString2 = new SpannableString(string + "的笔记");
                        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#0099ff")), 0, string.length(), 33);
                        this.f63752l.setText(spannableString2);
                    }
                    this.f63752l.setOnClickListener(new ViewOnClickListenerC17754k());
                } else {
                    this.f63752l.setText(this.f63742a0.getString(C8207R.string.tab_note));
                }
            }
            this.f63750j.setVisibility(8);
        }
        this.f63760t.m71076c(this.f63740Y0);
        this.f63760t.m71080g(null);
        this.f63760t.m71082i(null);
        this.f63760t.m71079f(false);
        this.f63760t.m71083j(this.f63720J);
        this.f63746f.setAdapter((BaseAdapter) this.f63760t);
        m69233ab();
        m69277Fa(false);
        m69274Ba();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65059) {
            if (resultCode == -1) {
                this.f63760t.notifyDataSetChanged();
            }
        } else if (requestCode != 62228 && requestCode == 1004 && resultCode == -1) {
            m69289Ya();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f63742a0 = activity;
        this.f63754n = getLoaderManager();
        C8784t2 c8784t2M34122d = C8784t2.m34122d(activity);
        this.f63719I = c8784t2M34122d;
        c8784t2M34122d.m34132l();
        this.f63719I.m34134n();
        this.f63762v = C40302u.m163653k(activity);
        this.f63763w = C17334f.m67173u(this.f63742a0);
        this.f63711B = C17337i.m67293t(this.f63742a0);
        this.f63735W = C2994b.m4529l(this.f63742a0);
        this.f63730S = C24207u.m98746M(this.f63742a0);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f63755o = arguments.getString("noteBookCid");
            this.f63756p = arguments.getString("noteBookName");
            this.f63757q = arguments.getString("fuid");
            this.f63759s = arguments.getString("title");
            this.f63717G = arguments.getInt(C21091c.f77346c);
            this.f63758r = arguments.getString("puid");
            this.f63733V = arguments.getInt("gender", -1);
            this.f63720J = getArguments().getString("tag", "");
            this.f63738X0 = arguments.getInt(f63687a1);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f63749i) {
            this.f63742a0.finish();
        } else if (v11 != this.f63710A.f68845c) {
            if (v11 == this.f63765y) {
                Intent intent = new Intent(this.f63742a0, (Class<?>) FlowerDynamicSearchActivity.class);
                intent.putExtras(getArguments());
                startActivity(intent);
            } else if (v11 != this.f63750j && v11 == this.f63748h) {
                m69277Fa(true);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        super.onCreateView(inflater, container, savedInstanceState);
        this.f63765y = (SearchBar) inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f63731T = inflater.inflate(C8207R.layout.note_bar_less_notice, (ViewGroup) null);
        this.f63713C0 = inflater.inflate(C8207R.layout.flowernote_praisecount_readcount_bar, (ViewGroup) null);
        this.f63765y.setMode(C16970h.m65784f());
        View viewInflate = inflater.inflate(m69304va(), (ViewGroup) null);
        m69202Da(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        C16970h.m65790m(this);
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMoveNote(C32607e event) {
        List<Parcelable> list;
        ArrayList<NoteInfo> arrayListM132555a = event.m132555a();
        if (arrayListM132555a != null && !arrayListM132555a.isEmpty() && (list = this.f63745e) != null && !list.isEmpty()) {
            Iterator<NoteInfo> it = arrayListM132555a.iterator();
            while (it.hasNext()) {
                NoteInfo next = it.next();
                int i11 = 0;
                while (true) {
                    if (i11 < this.f63745e.size()) {
                        Parcelable parcelable = this.f63745e.get(i11);
                        if (parcelable instanceof DynamicDataInfo) {
                            DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                            if (dynamicDataInfo.getType() == 2 && C26117w.m106852d(dynamicDataInfo.getNote().getCid(), next.getCid())) {
                                NoteInfo note = dynamicDataInfo.getNote();
                                note.setNotebookCid(next.getNotebookCid());
                                note.setNotebookName(next.getNotebookName());
                                note.setParent(next.getParent());
                                note.setOpenedState(next.getOpenedState());
                                if (C26117w.m106867s(next.getNotebookCid()) || C26117w.m106852d(next.getNotebookCid(), "-1")) {
                                    note.setNotebookName(getString(C8207R.string.comment_root_folder));
                                    note.setOpenedState(0);
                                    note.setNotebookCid("");
                                }
                            }
                        }
                        i11++;
                    }
                }
            }
        }
        ArrayList<NoteBook> arrayListM132556b = event.m132556b();
        if (arrayListM132556b != null && !arrayListM132556b.isEmpty()) {
            Iterator<NoteBook> it2 = arrayListM132556b.iterator();
            while (it2.hasNext()) {
                NoteBook next2 = it2.next();
                int i12 = 0;
                while (true) {
                    if (i12 < this.f63745e.size()) {
                        Parcelable parcelable2 = this.f63745e.get(i12);
                        if (parcelable2 instanceof DynamicDataInfo) {
                            DynamicDataInfo dynamicDataInfo2 = (DynamicDataInfo) parcelable2;
                            if (dynamicDataInfo2.getType() == 5 && dynamicDataInfo2.getNotebook() != null && C26117w.m106852d(dynamicDataInfo2.getNotebook().getCid(), next2.getCid())) {
                                dynamicDataInfo2.getNotebook().setParent(next2.getParent());
                                dynamicDataInfo2.getNotebook().setPcid(next2.getPcid());
                                dynamicDataInfo2.getNotebook().setOpenedState(next2.getOpenedState());
                                break;
                            }
                        }
                        i12++;
                    }
                }
            }
        }
        this.f63760t.notifyDataSetChanged();
    }

    @Subscribe
    public void onNoteOpend(C32626x shareNoteOpenEvent) {
        NoteInfo noteInfoM132614a = shareNoteOpenEvent.m132614a();
        boolean zM132615b = shareNoteOpenEvent.m132615b();
        String cid = noteInfoM132614a.getCid();
        if (zM132615b) {
            m69270xa(noteInfoM132614a);
            return;
        }
        for (Parcelable parcelable : this.f63745e) {
            if (parcelable instanceof DynamicDataInfo) {
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                if (dynamicDataInfo.getType() == 2) {
                    NoteInfo note = dynamicDataInfo.getNote();
                    if (note.getCid().equals(cid)) {
                        note.setPraise_count(noteInfoM132614a.getPraise_count());
                        note.setReadPersonCount(noteInfoM132614a.getReadPersonCount());
                        note.setReply_count(noteInfoM132614a.getReply_count());
                        note.setS_readcount(noteInfoM132614a.getS_readcount());
                        note.setS_replycount(noteInfoM132614a.getS_replycount());
                        note.setS_praisecount(noteInfoM132614a.getS_praisecount());
                        note.setCanClickReadCount(noteInfoM132614a.getCanClickReadCount());
                        note.setShowFloor(noteInfoM132614a.getShowFloor());
                        note.setShowRead(noteInfoM132614a.getShowRead());
                        note.setShowPraise(noteInfoM132614a.getShowPraise());
                        note.setShowReplyPart(noteInfoM132614a.getShowReplyPart());
                        note.setClickPraise(noteInfoM132614a.getClickPraise());
                        if (noteInfoM132614a.getReply_count() == 0) {
                            note.setLastReply(null);
                        }
                        if (!C26117w.m106867s(noteInfoM132614a.getNotebookName())) {
                            note.setNotebookName(noteInfoM132614a.getNotebookName());
                        }
                        note.setIsPraise(noteInfoM132614a.getIsPraise());
                        dynamicDataInfo.setNote(note);
                    }
                }
            }
        }
        this.f63760t.notifyDataSetChanged();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f63719I.m34132l();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f63719I.m34133m();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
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

    @Subscribe
    public void onTopicDel(C32627y event) {
        Topic4Newest topic;
        Topic topicM132616a = event.m132616a();
        Iterator<Parcelable> it = this.f63745e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Parcelable next = it.next();
            if (next instanceof DynamicDataInfo) {
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) next;
                if (dynamicDataInfo.getType() == 1 && (topic = dynamicDataInfo.getTopic()) != null && topicM132616a.getId() == topic.getId()) {
                    this.f63745e.remove(dynamicDataInfo);
                    break;
                }
            }
        }
        this.f63760t.notifyDataSetChanged();
    }

    @Subscribe
    public void onTopicOpend(C15935u2 shareTopicOpenEvent) {
        boolean zM61564b = shareTopicOpenEvent.m61564b();
        Topic topicM61563a = shareTopicOpenEvent.m61563a();
        if (zM61564b) {
            m69306ya(topicM61563a.getId() + "", topicM61563a.getUuid() + "", topicM61563a.getBbsid());
        } else {
            for (int i11 = 0; i11 < this.f63745e.size(); i11++) {
                Parcelable parcelable = this.f63745e.get(i11);
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (dynamicDataInfo.getType() == 1) {
                        Topic4Newest topic = dynamicDataInfo.getTopic();
                        if (topic.getId() == topicM61563a.getId()) {
                            topic.setPraise_count(topicM61563a.getPraise_count());
                            topic.setReadPersonCount(topicM61563a.getReadPersonCount());
                            topic.setReply_count(topicM61563a.getReply_count());
                            topic.setIsPraise(topicM61563a.getIsPraise());
                            dynamicDataInfo.setTopic(topic);
                        }
                    }
                }
            }
        }
        this.f63760t.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
    }

    /* renamed from: ua */
    public final C14147i m69303ua() {
        return C14147i.m54424l(getActivity(), AccountManager.m97946E().m97969F().getUid());
    }

    /* renamed from: ya */
    public final void m69306ya(String topic_id, String uuid, String bbsid) {
        if (C26117w.m106867s(topic_id)) {
            return;
        }
        this.f63754n.destroyLoader(19);
        String strM86923W8 = C21883s.m86923W8(uuid, topic_id, 200, bbsid);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86923W8);
        this.f63754n.initLoader(19, bundle, new C17763o0(topic_id));
    }

    /* renamed from: Ea */
    public void m69276Ea() {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
