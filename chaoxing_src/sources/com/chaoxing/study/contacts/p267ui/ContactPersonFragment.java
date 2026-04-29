package com.chaoxing.study.contacts.p267ui;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.database.SQLException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.annotation.Nullable;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.alipay.sdk.widget.C4504d;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22777k0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.C24174g;
import com.chaoxing.study.contacts.C24178k;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonGroup;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.InterfaceC24500v;
import com.chaoxing.study.contacts.ListContactsDepartmentInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.PersonsDeptsInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.bean.C24156c;
import com.chaoxing.study.contacts.bean.ContactRoleInfo;
import com.chaoxing.study.contacts.bean.CreateDeptData;
import com.chaoxing.study.contacts.bean.RoleGroupInfo;
import com.chaoxing.study.contacts.bean.SortTeamsData;
import com.chaoxing.study.contacts.blacklist.model.BlackedPersonEntity;
import com.chaoxing.study.contacts.event.UpdateContactEvent;
import com.chaoxing.study.contacts.manager.C24182a;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.manager.C24184c;
import com.chaoxing.study.contacts.manager.C24190i;
import com.chaoxing.study.contacts.manager.InterfaceC24187f;
import com.chaoxing.study.contacts.p267ui.C24493t;
import com.chaoxing.study.contacts.p267ui.ContactPersonFragment;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.chaoxing.study.contacts.viewmodel.BuildDeptViewModel;
import com.chaoxing.study.contacts.viewmodel.ContactAllViewModel;
import com.chaoxing.study.contacts.widget.C24536h;
import com.chaoxing.study.contacts.widget.ContactVerifyPwdDialog;
import com.chaoxing.study.contacts.widget.ContactsPersonList;
import com.chaoxing.study.contacts.widget.CreateChatGroupTipsDialog;
import com.chaoxing.study.contacts.widget.DeptItemChatGroupView;
import com.chaoxing.study.contacts.widget.DeptItemView;
import com.chaoxing.study.contacts.widget.DialogC24548t;
import com.chaoxing.study.contacts.widget.LetterBar;
import com.chaoxing.study.contacts.widget.PersonItemView;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.p294to.TMsgList2;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26116v;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadExpandableListView;
import com.fanzhou.widget.PullToRefreshExpandableListView;
import com.fanzhou.widget.SwipeExpandableListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.MobclickAgent;
import de.C32518b;
import hk.C33665n;
import ie.C33960f;
import ie.C33961g;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import ml.C37777n;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p065ce.C3185a;
import p509d9.InterfaceC32467c;
import p578fh.C33064b;
import p583fs.C33140i;
import p584ft.C33147g;
import p693js.C35187a;
import p693js.C35189c;
import p693js.C35192f;
import p693js.C35193g;
import p790ns.C38006a;
import p951t.C40111a;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p986ue.InterfaceC40501a;
import p990uj.InterfaceC40527j;
import p990uj.InterfaceC40538u;
import retrofit2.C39533e0;
import tj.C40307a;
import tj.C40308b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactPersonFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener, C24493t.p, InterfaceC0165e, InterfaceC24187f {

    /* renamed from: L2 */
    public static final String f91772L2 = "ContactPersonFragment";

    /* renamed from: M2 */
    public static final String f91773M2 = "addGroupMember";

    /* renamed from: N2 */
    public static final int f91774N2 = 2;

    /* renamed from: O2 */
    public static final int f91775O2 = 3;

    /* renamed from: P2 */
    public static final int f91776P2 = 65281;

    /* renamed from: Q2 */
    public static int f91777Q2 = 2046;

    /* renamed from: R2 */
    public static final int f91778R2 = 65280;

    /* renamed from: S2 */
    public static final int f91779S2 = 65282;

    /* renamed from: T2 */
    public static final int f91780T2 = 69;

    /* renamed from: U2 */
    public static final int f91781U2 = 20;

    /* renamed from: V2 */
    public static final String f91782V2 = "pick_dept_list_id";

    /* renamed from: W2 */
    public static final int f91783W2 = 1;

    /* renamed from: X2 */
    public static final int f91784X2 = 2;

    /* renamed from: Y2 */
    public static final int f91785Y2 = 3;

    /* renamed from: Z2 */
    public static final int f91786Z2 = 5;

    /* renamed from: a3 */
    public static final int f91787a3 = 11;

    /* renamed from: b3 */
    public static final int f91788b3 = 65283;

    /* renamed from: c3 */
    public static final int f91789c3 = 1044534;

    /* renamed from: d3 */
    public static final String f91790d3 = "teamList";

    /* renamed from: e3 */
    public static final String f91791e3 = "teamList_result";

    /* renamed from: k3 */
    public static final int f91797k3 = 21;

    /* renamed from: m3 */
    public static final String f91799m3 = "contrast";

    /* renamed from: A */
    public C35187a f91802A;

    /* renamed from: B */
    public C35189c f91805B;

    /* renamed from: B1 */
    public int f91806B1;

    /* renamed from: C1 */
    public String f91810C1;

    /* renamed from: D2 */
    public int f91814D2;

    /* renamed from: E1 */
    public int f91816E1;

    /* renamed from: F */
    public int f91818F;

    /* renamed from: F1 */
    public ContactAllViewModel f91819F1;

    /* renamed from: G */
    public int f91821G;

    /* renamed from: G1 */
    public LiveData<TMsg<String>> f91822G1;

    /* renamed from: H1 */
    public LiveData<TMsgList2<ListContactsDepartmentInfo>> f91825H1;

    /* renamed from: I1 */
    public InterfaceC40497b f91828I1;

    /* renamed from: J */
    public int f91830J;

    /* renamed from: J1 */
    public InterfaceC40497b f91831J1;

    /* renamed from: J2 */
    public int f91832J2;

    /* renamed from: L */
    public ViewGroup f91836L;

    /* renamed from: M */
    public View f91838M;

    /* renamed from: N */
    public Button f91840N;

    /* renamed from: O */
    public Button f91842O;

    /* renamed from: O1 */
    public ArrayList<CommonReceiver> f91843O1;

    /* renamed from: P */
    public TextView f91844P;

    /* renamed from: P1 */
    public boolean f91846P1;

    /* renamed from: Q */
    public Button f91847Q;

    /* renamed from: Q1 */
    public int f91848Q1;

    /* renamed from: R */
    public View f91849R;

    /* renamed from: R1 */
    public int f91850R1;

    /* renamed from: S */
    public View f91851S;

    /* renamed from: S1 */
    public int f91852S1;

    /* renamed from: T */
    public TextView f91853T;

    /* renamed from: T1 */
    public int f91854T1;

    /* renamed from: U */
    public C24169d f91855U;

    /* renamed from: U1 */
    public int f91856U1;

    /* renamed from: V */
    public C24493t f91857V;

    /* renamed from: V1 */
    public int f91859V1;

    /* renamed from: W1 */
    public int f91862W1;

    /* renamed from: X1 */
    public LetterBar f91865X1;

    /* renamed from: Y */
    public List<ContactsDepartmentInfo> f91866Y;

    /* renamed from: Y1 */
    public int f91868Y1;

    /* renamed from: Z */
    public String f91869Z;

    /* renamed from: Z1 */
    public String f91871Z1;

    /* renamed from: a0 */
    public C24183b f91872a0;

    /* renamed from: b0 */
    public FragmentActivity f91875b0;

    /* renamed from: b2 */
    public ArrayList<AttChatGroup> f91877b2;

    /* renamed from: c0 */
    public InterfaceC0162b f91878c0;

    /* renamed from: c1 */
    public int f91879c1;

    /* renamed from: d1 */
    public int f91881d1;

    /* renamed from: d2 */
    public boolean f91882d2;

    /* renamed from: e */
    public ContactsPersonList f91883e;

    /* renamed from: f */
    public CheckBox f91886f;

    /* renamed from: g */
    public View f91889g;

    /* renamed from: h */
    public View f91892h;

    /* renamed from: i */
    public ProgressBar f91895i;

    /* renamed from: j */
    public ImageView f91898j;

    /* renamed from: j1 */
    public boolean f91899j1;

    /* renamed from: k */
    public ContactsDepartmentInfo f91901k;

    /* renamed from: k1 */
    public int f91902k1;

    /* renamed from: l */
    public String f91904l;

    /* renamed from: m */
    public boolean f91907m;

    /* renamed from: m1 */
    public LoaderManager f91908m1;

    /* renamed from: n */
    public boolean f91910n;

    /* renamed from: s2 */
    public DialogC24548t f91927s2;

    /* renamed from: t1 */
    public C35192f f91929t1;

    /* renamed from: v1 */
    public BuildDeptViewModel f91935v1;

    /* renamed from: w1 */
    public LiveData<TMsgList<MultipleUnitsInfo>> f91938w1;

    /* renamed from: x1 */
    public LiveData<TDataList<String>> f91941x1;

    /* renamed from: y */
    public String f91943y;

    /* renamed from: y1 */
    public LiveData<C32518b<String>> f91944y1;

    /* renamed from: y2 */
    public List<ContactsDepartmentInfo> f91945y2;

    /* renamed from: z */
    public View f91946z;

    /* renamed from: z1 */
    public C24156c<ContactsDepartmentInfo> f91947z1;

    /* renamed from: f3 */
    public static Executor f91792f3 = C10881c.m41487g();

    /* renamed from: g3 */
    public static Executor f91793g3 = C10881c.m41487g();

    /* renamed from: h3 */
    public static ArrayList<ContactPersonInfo> f91794h3 = new ArrayList<>();

    /* renamed from: i3 */
    public static int f91795i3 = 0;

    /* renamed from: j3 */
    public static boolean f91796j3 = false;

    /* renamed from: l3 */
    public static ArrayList<ContactPersonInfo> f91798l3 = new ArrayList<>();

    /* renamed from: n3 */
    public static boolean f91800n3 = false;

    /* renamed from: o3 */
    public static int f91801o3 = 20;

    /* renamed from: o */
    public ArrayList<ContactPersonInfo> f91913o = new ArrayList<>();

    /* renamed from: p */
    public ArrayList<ContactsDepartmentInfo> f91916p = new ArrayList<>();

    /* renamed from: q */
    public ArrayList<ContactsDepartmentInfo> f91919q = new ArrayList<>();

    /* renamed from: r */
    public ArrayList<RoleGroupInfo> f91922r = new ArrayList<>();

    /* renamed from: s */
    public ArrayList<ContactRoleInfo> f91925s = new ArrayList<>();

    /* renamed from: t */
    public ArrayList<ContactPersonInfo> f91928t = new ArrayList<>();

    /* renamed from: u */
    public ArrayList<ContactPersonInfo> f91931u = new ArrayList<>();

    /* renamed from: v */
    public boolean f91934v = false;

    /* renamed from: w */
    public boolean f91937w = false;

    /* renamed from: x */
    public int f91940x = 0;

    /* renamed from: C */
    public boolean f91808C = false;

    /* renamed from: D */
    public int f91812D = 1;

    /* renamed from: E */
    public boolean f91815E = false;

    /* renamed from: H */
    public int f91824H = 0;

    /* renamed from: I */
    public boolean f91827I = false;

    /* renamed from: K */
    public boolean f91833K = false;

    /* renamed from: W */
    public List<FriendFlowerData> f91860W = new ArrayList();

    /* renamed from: X */
    public int f91863X = 0;

    /* renamed from: C0 */
    public boolean f91809C0 = false;

    /* renamed from: P0 */
    public boolean f91845P0 = false;

    /* renamed from: V0 */
    public boolean f91858V0 = false;

    /* renamed from: W0 */
    public String f91861W0 = "";

    /* renamed from: X0 */
    public String f91864X0 = "";

    /* renamed from: Y0 */
    public int f91867Y0 = 0;

    /* renamed from: Z0 */
    public int f91870Z0 = 0;

    /* renamed from: a1 */
    public int f91873a1 = 0;

    /* renamed from: b1 */
    public int f91876b1 = 0;

    /* renamed from: e1 */
    public ArrayList<ContactPersonInfo> f91884e1 = new ArrayList<>();

    /* renamed from: f1 */
    public int f91887f1 = 0;

    /* renamed from: g1 */
    public String f91890g1 = "";

    /* renamed from: h1 */
    public int f91893h1 = 0;

    /* renamed from: i1 */
    public boolean f91896i1 = false;

    /* renamed from: l1 */
    public boolean f91905l1 = false;

    /* renamed from: n1 */
    public String f91911n1 = "";

    /* renamed from: o1 */
    public int f91914o1 = 0;

    /* renamed from: p1 */
    public String f91917p1 = "";

    /* renamed from: q1 */
    public boolean f91920q1 = false;

    /* renamed from: r1 */
    public boolean f91923r1 = true;

    /* renamed from: s1 */
    public String f91926s1 = "";

    /* renamed from: u1 */
    public String f91932u1 = "";

    /* renamed from: A1 */
    public boolean f91803A1 = false;

    /* renamed from: D1 */
    public String f91813D1 = "";

    /* renamed from: K1 */
    public ContactPersonInfo f91834K1 = null;

    /* renamed from: L1 */
    public int f91837L1 = 0;

    /* renamed from: M1 */
    public String f91839M1 = "";

    /* renamed from: N1 */
    public int f91841N1 = 0;

    /* renamed from: a2 */
    public boolean f91874a2 = false;

    /* renamed from: c2 */
    public boolean f91880c2 = true;

    /* renamed from: e2 */
    public SelPersonInfo f91885e2 = new SelPersonInfo();

    /* renamed from: f2 */
    public List<ContactPersonInfo> f91888f2 = null;

    /* renamed from: g2 */
    public List<PersonsDeptsInfo> f91891g2 = new ArrayList();

    /* renamed from: h2 */
    public String f91894h2 = "";

    /* renamed from: i2 */
    public int f91897i2 = 0;

    /* renamed from: j2 */
    public int f91900j2 = 0;

    /* renamed from: k2 */
    public int f91903k2 = 0;

    /* renamed from: l2 */
    @SuppressLint({"HandlerLeak"})
    public Handler f91906l2 = new HandlerC24305i();

    /* renamed from: m2 */
    public List<ContactsDepartmentInfo> f91909m2 = new ArrayList();

    /* renamed from: n2 */
    public List<ContactPersonInfo> f91912n2 = null;

    /* renamed from: o2 */
    public boolean f91915o2 = false;

    /* renamed from: p2 */
    public int f91918p2 = 0;

    /* renamed from: q2 */
    public ArrayList<ContactPersonInfo> f91921q2 = new ArrayList<>();

    /* renamed from: r2 */
    public ArrayList<ContactPersonInfo> f91924r2 = new ArrayList<>();

    /* renamed from: t2 */
    public boolean f91930t2 = false;

    /* renamed from: u2 */
    public List<ContactPersonInfo> f91933u2 = null;

    /* renamed from: v2 */
    public String f91936v2 = "";

    /* renamed from: w2 */
    public int f91939w2 = 0;

    /* renamed from: x2 */
    public boolean f91942x2 = false;

    /* renamed from: z2 */
    public Map<Integer, Integer> f91948z2 = new HashMap();

    /* renamed from: A2 */
    public int f91804A2 = 0;

    /* renamed from: B2 */
    public Comparator<ContactPersonInfo> f91807B2 = new C24328t0();

    /* renamed from: C2 */
    public boolean f91811C2 = false;

    /* renamed from: E2 */
    public int f91817E2 = 1;

    /* renamed from: F2 */
    public String f91820F2 = "";

    /* renamed from: G2 */
    public String f91823G2 = "";

    /* renamed from: H2 */
    public Map<String, List<ContactsDepartmentInfo>> f91826H2 = new ConcurrentHashMap();

    /* renamed from: I2 */
    public List<ContactPersonInfo> f91829I2 = new ArrayList();

    /* renamed from: K2 */
    public String f91835K2 = "https://photo.chaoxing.com/p/%s_80";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$a */
    public class C24283a implements InterfaceC40499d<BlackedPersonEntity> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f91949a;

        /* renamed from: b */
        public final /* synthetic */ PersonItemView f91950b;

        public C24283a(final ContactPersonInfo val$personInfo, final PersonItemView val$personItemView) {
            this.f91949a = val$personInfo;
            this.f91950b = val$personItemView;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(BlackedPersonEntity blackedPersonEntity) {
            if (blackedPersonEntity != null) {
                C6518a.m23606k(ContactPersonFragment.this.getContext(), ContactPersonFragment.this.getActivity().getString(C24133R.string.declined_your_invitation, this.f91949a.getName())).m23618n(17, 0, 0).m23623s();
            } else {
                this.f91950b.m100290b();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            this.f91950b.m100290b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$a0 */
    public class DialogInterfaceOnClickListenerC24284a0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24284a0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ContactsPersonList contactsPersonList = ContactPersonFragment.this.f91883e;
            if (contactsPersonList != null) {
                contactsPersonList.m107203C();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$a1 */
    public class ViewOnClickListenerC24285a1 implements View.OnClickListener {
        public ViewOnClickListenerC24285a1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            ArrayList<ContactsDepartmentInfo> arrayList;
            List<ContactsDepartmentInfo> list;
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!ContactPersonFragment.this.f91886f.isChecked()) {
                ContactPersonFragment.this.f91857V.m100147r();
                ContactPersonFragment.this.m99273Tc(false);
                if (ContactPersonFragment.this.m99321lc() && (list = ContactPersonFragment.this.f91866Y) != null && !list.isEmpty()) {
                    for (ContactsDepartmentInfo contactsDepartmentInfo : ContactPersonFragment.this.f91866Y) {
                        Iterator<ContactsDepartmentInfo> it = ContactPersonFragment.this.f91916p.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if ((it.next().getId() + "").equals(contactsDepartmentInfo.getId())) {
                                    break;
                                }
                            } else {
                                ContactPersonFragment.this.f91916p.add(contactsDepartmentInfo);
                                break;
                            }
                        }
                    }
                }
            } else {
                ContactPersonFragment.this.f91857V.m100132b();
                ContactPersonFragment.this.m99273Tc(true);
                if (ContactPersonFragment.this.m99321lc() && (arrayList = ContactPersonFragment.this.f91916p) != null) {
                    arrayList.clear();
                }
            }
            ContactPersonFragment.this.mo99003pd();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$b */
    public class DialogInterfaceOnClickListenerC24286b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f91954a;

        public DialogInterfaceOnClickListenerC24286b(final ContactPersonInfo val$personInfo) {
            this.f91954a = val$personInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ContactPersonFragment.this.m99373Jc(this.f91954a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$b0 */
    public class DialogInterfaceOnClickListenerC24287b0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactsDepartmentInfo f91956a;

        public DialogInterfaceOnClickListenerC24287b0(final ContactsDepartmentInfo val$departmentInfo) {
            this.f91956a = val$departmentInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ContactPersonFragment.this.m99372Jb(this.f91956a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$b1 */
    public class ViewOnClickListenerC24288b1 implements View.OnClickListener {
        public ViewOnClickListenerC24288b1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
            if (contactPersonFragment.f91863X != 0) {
                contactPersonFragment.m99299ed(v11);
                ContactPersonFragment.this.m99416rd(true);
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$c */
    public class C24289c implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f91959a;

        public C24289c(final List val$listAll) {
            this.f91959a = val$listAll;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ContactPersonFragment.this.f91883e.m107113g();
            ContactPersonFragment.this.f91889g.setVisibility(8);
            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "getDeptNetworkData---onComplete---b=" + aBoolean + ",listAll=" + this.f91959a.size());
            if (aBoolean.booleanValue()) {
                ContactPersonFragment.this.m99388Uc(true);
                ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                contactPersonFragment.f91809C0 = false;
                contactPersonFragment.mo98914Pc(this.f91959a);
                if (this.f91959a.isEmpty()) {
                    ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                    contactPersonFragment2.f91866Y = contactPersonFragment2.f91857V.m100137f();
                    List<ContactsDepartmentInfo> list = ContactPersonFragment.this.f91866Y;
                    if (list == null || list.isEmpty()) {
                        C6335d.m22919d().m23008u().mo22911w(ContactPersonFragment.f91772L2, "getDeptNetworkData showNoDataView...");
                        ContactPersonFragment.this.mo98916bd(true);
                        ContactPersonFragment.this.f91838M.setVisibility(8);
                        ContactPersonFragment.this.f91853T.setVisibility(0);
                    }
                    if (ContactPersonFragment.this.f91804A2 > 0) {
                        ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                        if (contactPersonFragment3.f91858V0) {
                            contactPersonFragment3.f91894h2 = contactPersonFragment3.f91901k.getName();
                            ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
                            contactPersonFragment4.m99392Xc(contactPersonFragment4.f91804A2);
                        }
                    }
                } else {
                    ContactPersonFragment contactPersonFragment5 = ContactPersonFragment.this;
                    if (contactPersonFragment5.f91821G != C10883e.f36889x) {
                        if ("contrast".equals(contactPersonFragment5.f91813D1) && ContactPersonFragment.this.f91804A2 == 0) {
                            ContactPersonFragment.this.m99375Kc(false);
                        } else {
                            ContactPersonFragment.this.m99375Kc(true);
                        }
                    }
                    if (this.f91959a.size() > 0) {
                        ContactPersonFragment contactPersonFragment6 = ContactPersonFragment.this;
                        contactPersonFragment6.f91858V0 = false;
                        contactPersonFragment6.f91894h2 = contactPersonFragment6.f91901k.getName();
                        ContactPersonFragment.this.m99392Xc(this.f91959a.size() + ContactPersonFragment.this.f91897i2);
                    } else if (ContactPersonFragment.this.f91804A2 > 0) {
                        ContactPersonFragment contactPersonFragment7 = ContactPersonFragment.this;
                        if (contactPersonFragment7.f91858V0) {
                            contactPersonFragment7.f91894h2 = contactPersonFragment7.f91901k.getName();
                            ContactPersonFragment contactPersonFragment8 = ContactPersonFragment.this;
                            contactPersonFragment8.m99392Xc(contactPersonFragment8.f91804A2);
                        }
                    }
                }
            } else {
                ContactPersonFragment.this.f91898j.setVisibility(8);
            }
            ContactPersonFragment contactPersonFragment9 = ContactPersonFragment.this;
            if (contactPersonFragment9.f91907m) {
                return;
            }
            contactPersonFragment9.m99375Kc(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$c0 */
    public class DialogInterfaceOnClickListenerC24290c0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24290c0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ContactsPersonList contactsPersonList = ContactPersonFragment.this.f91883e;
            if (contactsPersonList != null) {
                contactsPersonList.m107203C();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$c1 */
    public class C24291c1 implements AdapterView.OnItemLongClickListener {
        public C24291c1() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof ContactPersonInfo) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) itemAtPosition;
                if (contactPersonInfo.getStatus() == 2 && !TextUtils.isEmpty(contactPersonInfo.getPhone())) {
                    ContactPersonFragment.this.mo99097V7(contactPersonInfo);
                    return true;
                }
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$d */
    public class C24292d implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f91963a;

        /* renamed from: b */
        public final /* synthetic */ String[] f91964b;

        public C24292d(final List val$listAll, final String[] val$errorMsg) {
            this.f91963a = val$listAll;
            this.f91964b = val$errorMsg;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
        
            if (r4 == null) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
        
            r9.f91964b[0] = r4.getErrorMsg();
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Boolean m99431a() throws InterruptedException {
            String id2;
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactsDepartmentInfo contactsDepartmentInfo = ContactPersonFragment.this.f91901k;
            boolean z11 = false;
            if (contactsDepartmentInfo != null) {
                id2 = contactsDepartmentInfo.getId();
            } else {
                id2 = "";
            }
            String str = id2;
            int i11 = 1;
            int pageCount = 0;
            while (true) {
                ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                C39533e0<TMsgList<ContactPersonInfo>> c39533e0M100196h = contactPersonFragment.f91819F1.m100196h(contactPersonFragment.f91864X0, str, contactPersonFragment.m99370Ib(contactPersonFragment.f91904l), i11);
                if (c39533e0M100196h == null) {
                    break;
                }
                TMsgList<ContactPersonInfo> tMsgListM160413a = c39533e0M100196h.m160413a();
                if (tMsgListM160413a == null || tMsgListM160413a.getResult() != 1) {
                    break;
                }
                List<ContactPersonInfo> msg = tMsgListM160413a.getMsg();
                if (i11 == 1) {
                    pageCount = tMsgListM160413a.getPageCount();
                }
                if (msg != null) {
                    this.f91963a.addAll(msg);
                }
                i11++;
                if (i11 > pageCount) {
                    z11 = true;
                    break;
                }
            }
            if (!this.f91963a.isEmpty()) {
                ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                contactPersonFragment2.f91805B.m139926z("1", contactPersonFragment2.m99260Ob(), ContactPersonFragment.this.f91864X0);
                if (ContactPersonFragment.this.f91929t1 != null) {
                    ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                    if (contactPersonFragment3.f91901k != null) {
                        contactPersonFragment3.f91929t1.m139973l(ContactPersonFragment.this.f91901k.getId());
                    }
                }
                for (ContactPersonInfo contactPersonInfo : this.f91963a) {
                    contactPersonInfo.setCata(1);
                    ContactsDepartmentInfo contactsDepartmentInfo2 = ContactPersonFragment.this.f91901k;
                    if (contactsDepartmentInfo2 != null) {
                        contactPersonInfo.setDeptID(contactsDepartmentInfo2.getId());
                    }
                }
                ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
                contactPersonFragment4.f91805B.m139909q0(this.f91963a, "1", str, contactPersonFragment4.f91864X0, "getDeptNetworkData");
                if (ContactPersonFragment.this.f91929t1 != null) {
                    C35192f c35192f = ContactPersonFragment.this.f91929t1;
                    ContactPersonFragment contactPersonFragment5 = ContactPersonFragment.this;
                    c35192f.m139968H(contactPersonFragment5.f91901k, this.f91963a, contactPersonFragment5.f91864X0);
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM99431a = m99431a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM99431a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$d0 */
    public class DialogInterfaceOnClickListenerC24293d0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f91966a;

        public DialogInterfaceOnClickListenerC24293d0(final ContactPersonInfo val$personInfo) {
            this.f91966a = val$personInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ContactPersonFragment.this.m99366Fb(this.f91966a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$d1 */
    public class C24294d1 implements AbsListView.OnScrollListener {
        public C24294d1() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
            if (contactPersonFragment.f91878c0 == null || scrollState == 0) {
                return;
            }
            C8162a.m31301a(contactPersonFragment.getActivity().getCurrentFocus());
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$e */
    public class C24295e implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f91969a;

        public C24295e(final List val$listAll) {
            this.f91969a = val$listAll;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ContactPersonFragment.this.f91883e.m107113g();
            ContactPersonFragment.this.f91889g.setVisibility(8);
            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "onComplete---aBoolean=" + aBoolean + ",choiceModel=" + ContactPersonFragment.this.f91907m);
            if (aBoolean.booleanValue()) {
                ContactPersonFragment.this.m99388Uc(true);
                ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                contactPersonFragment.f91809C0 = false;
                contactPersonFragment.mo98914Pc(this.f91969a);
                List list = this.f91969a;
                if (list == null || list.isEmpty()) {
                    C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "onComplete--1 listAll is empty");
                    ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                    contactPersonFragment2.f91866Y = contactPersonFragment2.f91857V.m100137f();
                    List<ContactsDepartmentInfo> list2 = ContactPersonFragment.this.f91866Y;
                    if (list2 == null || list2.isEmpty()) {
                        ContactPersonFragment.this.mo98916bd(true);
                        ContactPersonFragment.this.f91838M.setVisibility(8);
                        ContactPersonFragment.this.f91853T.setVisibility(0);
                    }
                    if (ContactPersonFragment.this.f91804A2 > 0) {
                        ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                        if (contactPersonFragment3.f91858V0) {
                            contactPersonFragment3.f91894h2 = contactPersonFragment3.f91901k.getName();
                            ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
                            contactPersonFragment4.m99392Xc(contactPersonFragment4.f91804A2);
                        }
                    }
                } else {
                    C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "onComplete---2---from1=contrast,from2=" + ContactPersonFragment.this.f91813D1 + ",unitUserCount=" + ContactPersonFragment.this.f91804A2);
                    ContactPersonFragment contactPersonFragment5 = ContactPersonFragment.this;
                    if (contactPersonFragment5.f91821G != C10883e.f36889x) {
                        if ("contrast".equals(contactPersonFragment5.f91813D1) && ContactPersonFragment.this.f91804A2 == 0) {
                            ContactPersonFragment.this.m99375Kc(false);
                        } else {
                            ContactPersonFragment.this.m99375Kc(true);
                        }
                    }
                    ContactPersonFragment.this.m99333qc(this.f91969a);
                    List list3 = this.f91969a;
                    if (list3 == null || list3.size() <= 0) {
                        if (ContactPersonFragment.this.f91804A2 > 0) {
                            ContactPersonFragment contactPersonFragment6 = ContactPersonFragment.this;
                            if (contactPersonFragment6.f91858V0) {
                                contactPersonFragment6.f91894h2 = contactPersonFragment6.f91901k.getName();
                                ContactPersonFragment contactPersonFragment7 = ContactPersonFragment.this;
                                contactPersonFragment7.m99392Xc(contactPersonFragment7.f91804A2);
                            }
                        }
                        C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "---4----listAll is empty");
                    } else {
                        ContactPersonFragment contactPersonFragment8 = ContactPersonFragment.this;
                        contactPersonFragment8.f91858V0 = false;
                        contactPersonFragment8.f91894h2 = contactPersonFragment8.f91901k.getName();
                        ContactPersonFragment.this.m99392Xc(this.f91969a.size() + ContactPersonFragment.this.f91897i2);
                        C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "-----------------onComplete---3----------");
                    }
                }
            } else {
                ContactPersonFragment.this.f91898j.setVisibility(8);
            }
            ContactPersonFragment contactPersonFragment9 = ContactPersonFragment.this;
            if (contactPersonFragment9.f91907m) {
                return;
            }
            contactPersonFragment9.m99375Kc(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "getDeptNetworkDataNew onError..." + throwable.toString());
            ContactPersonFragment.this.f91883e.m107113g();
            ContactPersonFragment.this.f91889g.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$e0 */
    public class C24296e0 implements CreateChatGroupTipsDialog.InterfaceC24518a {

        /* renamed from: a */
        public final /* synthetic */ ContactsDepartmentInfo f91971a;

        public C24296e0(final ContactsDepartmentInfo val$departmentInfo) {
            this.f91971a = val$departmentInfo;
        }

        @Override // com.chaoxing.study.contacts.widget.CreateChatGroupTipsDialog.InterfaceC24518a
        /* renamed from: a */
        public void mo99434a() {
            final ContactVerifyPwdDialog contactVerifyPwdDialog = new ContactVerifyPwdDialog(ContactPersonFragment.this.f91875b0);
            contactVerifyPwdDialog.setCancelable(false);
            contactVerifyPwdDialog.m100213f();
            final ContactsDepartmentInfo contactsDepartmentInfo = this.f91971a;
            contactVerifyPwdDialog.m100216i(new ContactVerifyPwdDialog.InterfaceC24511b() { // from class: com.chaoxing.study.contacts.ui.p
                @Override // com.chaoxing.study.contacts.widget.ContactVerifyPwdDialog.InterfaceC24511b
                public final void onClick() {
                    ContactPersonFragment.C24296e0.m99433c(this.f92950a, contactVerifyPwdDialog, contactsDepartmentInfo);
                }
            });
            if (contactVerifyPwdDialog.isShowing()) {
                return;
            }
            contactVerifyPwdDialog.show();
        }

        @Override // com.chaoxing.study.contacts.widget.CreateChatGroupTipsDialog.InterfaceC24518a
        /* renamed from: b */
        public void mo99435b() {
            ContactPersonFragment.this.m99360Bc(this.f91971a, "");
        }

        /* renamed from: c */
        public static /* synthetic */ void m99433c(C24296e0 c24296e0, ContactVerifyPwdDialog contactVerifyPwdDialog, ContactsDepartmentInfo contactsDepartmentInfo) {
            c24296e0.getClass();
            String strM100214g = contactVerifyPwdDialog.m100214g();
            if (strM100214g.length() < 6) {
                contactVerifyPwdDialog.m100213f();
                FragmentActivity fragmentActivity = ContactPersonFragment.this.f91875b0;
                C6518a.m23606k(fragmentActivity, fragmentActivity.getString(C24133R.string.contact_incorrect_password)).m23618n(17, 0, 0).m23623s();
            } else {
                contactVerifyPwdDialog.dismiss();
                ContactPersonFragment.this.m99360Bc(contactsDepartmentInfo, strM100214g);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$e1 */
    public class C24297e1 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public ContactsDepartmentInfo f91973a;

        public C24297e1(ContactsDepartmentInfo group) {
            this.f91973a = group;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            ContactPersonFragment.this.f91908m1.destroyLoader(loader.getId());
            ContactPersonFragment.this.f91889g.setVisibility(8);
            String json = data.getJson();
            if (TextUtils.isEmpty(json)) {
                C6518a.m23606k(ContactPersonFragment.this.f91875b0, "一键小组失败").m23623s();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(json);
                if (jSONObject.optInt("result", 0) != 1) {
                    C6518a.m23606k(ContactPersonFragment.this.f91875b0, "一键小组失败").m23623s();
                    return;
                }
                String strOptString = jSONObject.getJSONObject("msg").optString("circleid", "");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                BuildNewDeptActivity.f91630o = true;
                BuildPersonActivity.f91652H = true;
                new Group().setId(strOptString);
                C40307a.m163717k().mo63313b(ContactPersonFragment.this.f91875b0, strOptString, "", "");
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            return new DepDataLoader(ContactPersonFragment.this.f91875b0, args, String.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$f */
    public class C24298f implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f91975a;

        /* renamed from: b */
        public final /* synthetic */ String[] f91976b;

        public C24298f(final List val$listAll, final String[] val$errorMsg) {
            this.f91975a = val$listAll;
            this.f91976b = val$errorMsg;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x008f, code lost:
        
            if (r0 == null) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0091, code lost:
        
            com.chaoxing.android.log.C6335d.m22919d().m23008u().mo22911w(com.chaoxing.study.contacts.p267ui.ContactPersonFragment.f91772L2, "getDeptNetworkDataNew do.." + r0.getErrorMsg());
            r9.f91976b[0] = r0.getErrorMsg();
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Boolean m99437a() throws InterruptedException {
            String id2;
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactsDepartmentInfo contactsDepartmentInfo = ContactPersonFragment.this.f91901k;
            String str = "";
            if (contactsDepartmentInfo == null) {
                id2 = "";
            } else {
                id2 = contactsDepartmentInfo.getId();
            }
            while (true) {
                C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "getDeptNetworkDataNew offset=" + str);
                ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                C39533e0<TData<TList<ContactPersonInfo>>> c39533e0M100197i = contactPersonFragment.f91819F1.m100197i(contactPersonFragment.f91864X0, id2, contactPersonFragment.m99370Ib(contactPersonFragment.f91904l), str);
                z11 = false;
                if (c39533e0M100197i == null) {
                    break;
                }
                TData<TList<ContactPersonInfo>> tDataM160413a = c39533e0M100197i.m160413a();
                if (tDataM160413a == null || tDataM160413a.getResult() != 1 || tDataM160413a.getData() == null) {
                    break;
                }
                int lastPage = tDataM160413a.getData().getLastPage();
                List<ContactPersonInfo> list = tDataM160413a.getData().getList();
                if (list != null) {
                    this.f91975a.addAll(list);
                }
                String lastValue = tDataM160413a.getData().getLastValue();
                if (TextUtils.isEmpty(lastValue) || lastPage == 1) {
                    break;
                }
                str = lastValue;
            }
            z11 = true;
            List list2 = this.f91975a;
            if (list2 != null && !list2.isEmpty()) {
                C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "getDeptNetworkDataNew listAll=" + this.f91975a.size());
                ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                contactPersonFragment2.f91805B.m139926z("1", contactPersonFragment2.m99260Ob(), ContactPersonFragment.this.f91864X0);
                if (ContactPersonFragment.this.f91929t1 != null) {
                    ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                    if (contactPersonFragment3.f91901k != null) {
                        contactPersonFragment3.f91929t1.m139973l(ContactPersonFragment.this.f91901k.getId());
                    }
                }
                for (ContactPersonInfo contactPersonInfo : this.f91975a) {
                    contactPersonInfo.setCata(1);
                    ContactsDepartmentInfo contactsDepartmentInfo2 = ContactPersonFragment.this.f91901k;
                    if (contactsDepartmentInfo2 != null) {
                        contactPersonInfo.setDeptID(contactsDepartmentInfo2.getId());
                    }
                }
                ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
                contactPersonFragment4.f91805B.m139909q0(this.f91975a, "1", id2, contactPersonFragment4.f91864X0, "getDeptNetworkDataNew");
                if (ContactPersonFragment.this.f91929t1 != null) {
                    C35192f c35192f = ContactPersonFragment.this.f91929t1;
                    ContactPersonFragment contactPersonFragment5 = ContactPersonFragment.this;
                    c35192f.m139968H(contactPersonFragment5.f91901k, this.f91975a, contactPersonFragment5.f91864X0);
                }
            }
            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "doInBackground---end=" + z11);
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM99437a = m99437a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM99437a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$f0 */
    public class C24299f0 implements Observer<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ ContactsDepartmentInfo f91978a;

        public C24299f0(final ContactsDepartmentInfo val$departmentInfo) {
            this.f91978a = val$departmentInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsg<String> pStringTData) {
            if (ContactPersonFragment.this.isAdded()) {
                ContactPersonFragment.this.f91889g.setVisibility(8);
                if (pStringTData != null) {
                    if (pStringTData.getResult() == 1) {
                        string = TextUtils.isEmpty(null) ? ContactPersonFragment.this.getString(C24133R.string.resource_delete_success) : null;
                        ContactPersonFragment.this.f91808C = false;
                        List<ContactsDepartmentInfo> listM100137f = ContactPersonFragment.this.f91857V.m100137f();
                        if (listM100137f != null) {
                            listM100137f.remove(this.f91978a);
                            ContactPersonFragment.this.f91883e.m100227J();
                            ContactPersonFragment.this.mo98951Oc(listM100137f);
                        }
                        ContactPersonFragment.this.f91802A.m139809H(this.f91978a.getId());
                    } else if (TextUtils.isEmpty(null)) {
                        string = "删除失败";
                    }
                    C6518a.m23606k(ContactPersonFragment.this.f91875b0, string).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$f1 */
    public final class C24300f1 implements LoaderManager.LoaderCallbacks<TDataList<ContactPersonInfo>> {
        public C24300f1() {
        }

        public /* synthetic */ C24300f1(ContactPersonFragment contactPersonFragment, C24309k c24309k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<ContactPersonInfo>> loader, TDataList<ContactPersonInfo> data) {
            ContactPersonFragment.this.f91908m1.destroyLoader(69);
            if (data.getResult() == 1) {
                if (data.getData() == null || data.getData().getList() == null || data.getData().getList().size() <= 0) {
                    ContactPersonFragment.this.m99344uc();
                    return;
                }
                ContactPersonFragment.this.f91924r2.clear();
                ContactPersonFragment.this.f91924r2.addAll(data.getData().getList());
                ContactPersonFragment.this.m99328ob(data.getData().getList());
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<ContactPersonInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 69) {
                return new DataListLoader(ContactPersonFragment.this.f91875b0, args, ContactPersonInfo.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<ContactPersonInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$g */
    public class RunnableC24301g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24301g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactPersonFragment.this.f91883e.m107114h();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$g0 */
    public class ViewOnClickListenerC24302g0 implements View.OnClickListener {
        public ViewOnClickListenerC24302g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ContactPersonFragment.this.m99421vb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$h */
    public class ViewTreeObserverOnGlobalLayoutListenerC24303h implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC24303h() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ContactPersonFragment.this.f91844P.getLineCount() >= 2) {
                ContactPersonFragment.this.f91844P.setTextSize(1, 14.0f);
                ContactPersonFragment.this.f91900j2 = 14;
            } else {
                ContactPersonFragment.this.f91844P.setTextSize(1, 18.0f);
                ContactPersonFragment.this.f91900j2 = 18;
            }
            ContactPersonFragment.this.f91844P.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$h0 */
    public class C24304h0 implements Observer<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ ContactsDepartmentInfo f91983a;

        public C24304h0(final ContactsDepartmentInfo val$departmentInfo) {
            this.f91983a = val$departmentInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsg<String> pStringTMsg) {
            ContactPersonFragment.this.f91889g.setVisibility(8);
            if (pStringTMsg != null) {
                if (pStringTMsg.getResult() == 1) {
                    str = TextUtils.isEmpty(null) ? "退出成功" : null;
                    ContactPersonFragment.this.f91808C = false;
                    List<ContactsDepartmentInfo> listM100137f = ContactPersonFragment.this.f91857V.m100137f();
                    if (listM100137f != null) {
                        listM100137f.remove(this.f91983a);
                        ContactPersonFragment.this.f91883e.m100227J();
                        ContactPersonFragment.this.mo98951Oc(listM100137f);
                    }
                    ContactPersonFragment.this.f91802A.m139809H(this.f91983a.getId());
                } else if (TextUtils.isEmpty(null)) {
                    str = "退出失败";
                }
                C6518a.m23606k(ContactPersonFragment.this.f91875b0, str).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$i */
    public class HandlerC24305i extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC24305i() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 == 2) {
                    if (ContactPersonFragment.this.f91909m2 != null && ContactPersonFragment.this.f91909m2.size() > 0) {
                        if (ContactPersonFragment.this.f91934v) {
                            ContactPersonFragment.this.f91866Y = new ArrayList();
                            for (Object obj : ContactPersonFragment.this.f91909m2) {
                                if (obj instanceof ContactsDepartmentInfo) {
                                    ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) obj;
                                    contactsDepartmentInfo.setType(2);
                                    ContactPersonFragment.this.f91866Y.add(contactsDepartmentInfo);
                                    ContactPersonFragment.m99264Q9(ContactPersonFragment.this, contactsDepartmentInfo.getUsercount());
                                }
                            }
                            ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                            contactPersonFragment.m99417sb(contactPersonFragment.f91866Y);
                        }
                        if (ContactPersonFragment.this.f91903k2 > 0) {
                            ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                            contactPersonFragment2.m99392Xc(contactPersonFragment2.f91903k2);
                        }
                    }
                    if ((ContactPersonFragment.this.f91909m2 != null && ContactPersonFragment.this.f91909m2.size() > 0) || (ContactPersonFragment.this.f91912n2 != null && ContactPersonFragment.this.f91912n2.size() > 0)) {
                        ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                        contactPersonFragment3.m99386Tb(contactPersonFragment3.f91912n2);
                    } else {
                        C6335d.m22919d().m23008u().mo22911w(ContactPersonFragment.f91772L2, "222 getSelfNetworkData...");
                        ContactPersonFragment.this.m99387Ub();
                    }
                } else if (i11 == 3) {
                    ContactPersonFragment.this.f91889g.setVisibility(8);
                    if (!C33960f.m137136l(ContactPersonFragment.this.f91875b0)) {
                        ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
                        contactPersonFragment4.m99358Ac(contactPersonFragment4.f91888f2);
                    } else {
                        boolean z11 = false;
                        if (ContactPersonFragment.this.f91888f2 != null && ContactPersonFragment.this.f91888f2.size() > 0) {
                            ContactPersonFragment contactPersonFragment5 = ContactPersonFragment.this;
                            contactPersonFragment5.f91858V0 = false;
                            contactPersonFragment5.m99358Ac(contactPersonFragment5.f91888f2);
                        } else {
                            ContactPersonFragment contactPersonFragment6 = ContactPersonFragment.this;
                            contactPersonFragment6.f91858V0 = false;
                            contactPersonFragment6.m99358Ac(contactPersonFragment6.f91888f2);
                            ContactPersonFragment contactPersonFragment7 = ContactPersonFragment.this;
                            if (contactPersonFragment7.f91905l1 && !C33960f.m137131g(ContactPersonFragment.this.f91866Y)) {
                                z11 = true;
                            }
                            contactPersonFragment7.m99388Uc(z11);
                            List<ContactsDepartmentInfo> list = ContactPersonFragment.this.f91866Y;
                            if (list == null || list.isEmpty()) {
                                C6335d.m22919d().m23008u().mo22911w(ContactPersonFragment.f91772L2, "3333 deptAPerson empty,net!!!!");
                                ContactPersonFragment.this.m99377Mb();
                            }
                        }
                    }
                } else if (i11 == -1) {
                    ContactPersonFragment.this.f91889g.setVisibility(8);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$i0 */
    public class C24306i0 implements Observer<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f91985a;

        public C24306i0(final ContactPersonInfo val$personInfo) {
            this.f91985a = val$personInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsg<String> pStringTMsg) throws IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
            String errorMsg;
            ContactPersonFragment.this.f91889g.setVisibility(8);
            if (pStringTMsg != null) {
                if (pStringTMsg.getResult() == 1) {
                    errorMsg = pStringTMsg.getMsg();
                    boolean unused = ContactPersonFragment.f91796j3 = true;
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = "删除联系人成功";
                    }
                    List<ContactPersonInfo> list_person = ContactPersonFragment.this.f91883e.getList_person();
                    ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                    ContactsDepartmentInfo contactsDepartmentInfo = contactPersonFragment.f91901k;
                    if (contactsDepartmentInfo == null) {
                        contactPersonFragment.f91808C = false;
                        C6518a.m23606k(ContactPersonFragment.this.f91875b0, errorMsg).m23623s();
                        ContactPersonFragment.this.m99419tc();
                        return;
                    }
                    if (list_person != null) {
                        ContactPersonInfo contactPersonInfo = this.f91985a;
                        if (contactPersonInfo != null && contactsDepartmentInfo != null) {
                            contactPersonFragment.f91805B.m139910r(contactPersonInfo.getPuid(), ContactPersonFragment.this.f91901k.getId());
                            list_person.remove(this.f91985a);
                            ArrayList<ContactPersonInfo> arrayList = ContactPersonFragment.f91798l3;
                            if (arrayList != null && arrayList.size() > 0) {
                                ContactPersonFragment.f91798l3.remove(this.f91985a);
                            }
                            C24169d c24169d = ContactPersonFragment.this.f91855U;
                            if (c24169d != null) {
                                c24169d.m98365h0(null);
                            }
                        }
                        int size = list_person.size() + 1;
                        ContactPersonFragment.this.f91844P.setText(ContactPersonFragment.this.f91901k.getName() + "(" + size + ")");
                        ContactsDepartmentInfo contactsDepartmentInfo2 = ContactPersonFragment.this.f91901k;
                        if (contactsDepartmentInfo2 != null) {
                            contactsDepartmentInfo2.setUsercount(size);
                            ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                            contactPersonFragment2.f91802A.m139808G(contactPersonFragment2.f91901k);
                            AllContactNewFragment.f91416E3 = true;
                            ContactPersonFragment.f91800n3 = true;
                        }
                        ContactPersonFragment.this.mo98914Pc(list_person);
                    }
                } else {
                    errorMsg = pStringTMsg.getErrorMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = "删除联系人失败";
                    }
                }
                C6518a.m23606k(ContactPersonFragment.this.f91875b0, errorMsg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$j */
    public class RunnableC24307j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24307j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
            ContactsDepartmentInfo contactsDepartmentInfo = contactPersonFragment.f91901k;
            if (contactsDepartmentInfo != null) {
                contactPersonFragment.f91909m2 = contactPersonFragment.f91802A.m139823s(contactsDepartmentInfo.getId());
                ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                contactPersonFragment2.f91912n2 = contactPersonFragment2.f91805B.m139902m0(contactPersonFragment2.f91901k.getId(), 2, ContactPersonFragment.this.f91901k.getFid());
                ContactPersonFragment.f91798l3 = (ArrayList) ContactPersonFragment.this.f91912n2;
                C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "loadTeamAllData dept=" + ContactPersonFragment.this.f91909m2.size() + ",per=" + ContactPersonFragment.this.f91912n2.size() + "," + ContactPersonFragment.this.f91901k.getFid());
            }
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("loadTeamAllData send2 dept=");
            if (ContactPersonFragment.this.f91901k == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            sb2.append(z11);
            abstractC6346oM23008u.mo22905d(ContactPersonFragment.f91772L2, sb2.toString());
            ContactPersonFragment.this.f91906l2.sendEmptyMessage(2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$j0 */
    public class C24308j0 implements Observer<TMsg<String>> {
        public C24308j0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsg<String> pStringTMsg) {
            String errorMsg;
            ContactPersonFragment.this.f91889g.setVisibility(8);
            if (pStringTMsg != null) {
                if (pStringTMsg.getResult() == 1) {
                    errorMsg = pStringTMsg.getMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = "发送邀请成功";
                    }
                } else {
                    errorMsg = pStringTMsg.getErrorMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = "发送邀请失败";
                    }
                }
                C6518a.m23606k(ContactPersonFragment.this.f91875b0, errorMsg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$k */
    public class C24309k implements ContactsPersonList.InterfaceC24517f {
        public C24309k() {
        }

        @Override // com.chaoxing.study.contacts.widget.ContactsPersonList.InterfaceC24517f
        public void onUpdate(List<ContactPersonInfo> selectedList) {
            ContactPersonFragment.this.mo99003pd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$k0 */
    public class C24310k0 implements C3185a.c {
        public C24310k0() {
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String item) {
            ContactPersonFragment contactPersonFragment;
            ContactsDepartmentInfo contactsDepartmentInfo;
            if (TextUtils.equals(item, ContactPersonFragment.this.getString(C24133R.string.myfriend_addmember))) {
                ContactPersonFragment.this.m99337rb();
                return;
            }
            if (!TextUtils.equals(item, ContactPersonFragment.this.getString(C24133R.string.pcenter_contents_ApplicationRanks))) {
                if (TextUtils.equals(item, ContactPersonFragment.this.getString(C25727R.string.inviteCode_title))) {
                    ContactPersonFragment.this.m99362Cc();
                    return;
                } else {
                    if (!TextUtils.equals(item, ContactPersonFragment.this.getString(C24133R.string.pcenter_notes_group_topic_groupchat)) || (contactsDepartmentInfo = (contactPersonFragment = ContactPersonFragment.this).f91901k) == null) {
                        return;
                    }
                    contactPersonFragment.m99359Bb(contactsDepartmentInfo);
                    return;
                }
            }
            if (!ContactPersonFragment.this.f91883e.getList_person().isEmpty()) {
                ContactPersonFragment.this.m99422wb();
                return;
            }
            C6518a.m23606k(ContactPersonFragment.this.f91875b0, "没有可排序人员").m23623s();
            View view = ContactPersonFragment.this.f91889g;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$l */
    public class C24311l implements PullToRefreshExpandableListView.InterfaceC26148a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ContactPersonFragment.this.f91883e.m107113g();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$l$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ContactPersonFragment.this.f91883e.m107113g();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$l$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ContactPersonFragment.this.f91883e.m107113g();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C24311l() {
        }

        @Override // com.fanzhou.widget.PullToRefreshExpandableListView.InterfaceC26148a
        public void onRefresh() {
            if (ContactPersonFragment.this.f91880c2) {
                ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                if (contactPersonFragment.f91855U.f90936j && contactPersonFragment.f91812D == 1) {
                    C6335d.m22919d().m23008u().mo22911w(ContactPersonFragment.f91772L2, "mListView onRefresh by unit...,return");
                    ContactPersonFragment.this.f91906l2.postDelayed(new a(), 1000L);
                    return;
                }
                contactPersonFragment.mo99034Fc();
                if (ContactPersonFragment.this.m99321lc()) {
                    ContactPersonFragment.this.f91906l2.postDelayed(new b(), 500L);
                    C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "refresh isCustomizedChoose return...");
                    return;
                }
                if (C24169d.f90922v) {
                    ContactPersonFragment.this.f91906l2.postDelayed(new c(), 1000L);
                    C6335d.m22919d().m23008u().mo22911w(ContactPersonFragment.f91772L2, "ContactManager.isLoading...return");
                    return;
                }
                BuildNewDeptActivity.f91630o = false;
                BuildPersonActivity.f91652H = false;
                ContactPersonFragment.this.f91920q1 = true;
                ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                if (contactPersonFragment2.f91821G != C10883e.f36889x) {
                    contactPersonFragment2.f91851S.setVisibility(8);
                }
                ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                int i11 = contactPersonFragment3.f91812D;
                if (i11 == 2 || i11 == 3) {
                    contactPersonFragment3.f91809C0 = true;
                }
                contactPersonFragment3.f91891g2.clear();
                ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
                contactPersonFragment4.mo98920pc(contactPersonFragment4.f91812D);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$l0 */
    public class C24312l0 implements Observer<TData<CreateDeptData.Deptconfig>> {
        public C24312l0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<CreateDeptData.Deptconfig> pDeptconfigTData) {
            ContactPersonFragment.this.f91889g.setVisibility(8);
            if (pDeptconfigTData.getResult() != 1) {
                String errorMsg = pDeptconfigTData.getErrorMsg();
                if (TextUtils.isEmpty(errorMsg)) {
                    errorMsg = "开启部门二维码失败";
                }
                C6518a.m23606k(ContactPersonFragment.this.f91875b0, errorMsg).m23623s();
                return;
            }
            UserProfile userProfile = new UserProfile();
            userProfile.setInviteCode(pDeptconfigTData.getData().getIncode());
            userProfile.setInviteCodeUrl(pDeptconfigTData.getData().getConfig().getShortlink());
            if (ContactPersonFragment.this.f91927s2 == null) {
                ContactPersonFragment.this.f91927s2 = new DialogC24548t(ContactPersonFragment.this.f91875b0);
            }
            ContactPersonFragment.this.f91927s2.m100419j(userProfile);
            if (ContactPersonFragment.this.f91927s2.isShowing() || ContactPersonFragment.this.f91927s2 == null) {
                return;
            }
            ContactPersonFragment.this.f91927s2.show();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$m */
    public class RunnableC24313m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24313m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactPersonFragment.this.f91889g.setVisibility(8);
            ContactPersonFragment.this.f91883e.m107113g();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$m0 */
    public class C24314m0 implements C24536h.d {
        public C24314m0() {
        }

        @Override // com.chaoxing.study.contacts.widget.C24536h.d
        /* renamed from: a */
        public void mo99444a(int sortItem) {
            ContactPersonFragment.this.m99307hd(sortItem);
            ContactPersonFragment.this.m99416rd(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$n */
    public class C24315n implements Observer<TMsgList2<ListContactsDepartmentInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$n$a */
        public class a implements InterfaceC40499d<Boolean> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
                ContactPersonFragment.this.f91883e.m107113g();
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(Boolean aBoolean) {
                C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "getSelfNetworkData getNetTeamDeptPerson....");
                ContactPersonFragment.this.m99263Pb();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$n$b */
        public class b implements InterfaceC40498c<Boolean> {

            /* renamed from: a */
            public final /* synthetic */ TMsgList2 f91995a;

            public b(final TMsgList2 val$departmentInfo) {
                this.f91995a = val$departmentInfo;
            }

            /* renamed from: a */
            public Boolean m99447a() {
                List<ContactsDepartmentInfo> depts;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.f91995a.getResult() == 1 && ContactPersonFragment.this.f91934v && (depts = ((ListContactsDepartmentInfo) this.f91995a.getData()).getDepts()) != null && depts.size() > 0) {
                    ContactPersonFragment.this.f91866Y = new ArrayList();
                    for (ContactsDepartmentInfo contactsDepartmentInfo : depts) {
                        contactsDepartmentInfo.setType(2);
                        ContactPersonFragment.this.f91802A.m139808G(contactsDepartmentInfo);
                        ContactPersonFragment.this.f91866Y.add(contactsDepartmentInfo);
                        ContactPersonFragment.m99264Q9(ContactPersonFragment.this, contactsDepartmentInfo.getUsercount());
                    }
                    ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                    contactPersonFragment.m99417sb(contactPersonFragment.f91866Y);
                    C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "getSelfNetworkData ss=" + ContactPersonFragment.this.f91866Y.size());
                }
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ Boolean doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Boolean boolM99447a = m99447a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolM99447a;
            }
        }

        public C24315n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsgList2<ListContactsDepartmentInfo> pTMsgList2) {
            if (pTMsgList2 != null) {
                C40496a.m164886b().mo31222a(new b(pTMsgList2)).mo31205b(new a());
            }
            ContactPersonFragment.this.f91883e.m107113g();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$n0 */
    public class C24316n0 implements PopupWindow.OnDismissListener {
        public C24316n0() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
            if (contactPersonFragment.f91863X != 0) {
                contactPersonFragment.f91844P.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_down, 0);
            } else {
                contactPersonFragment.f91844P.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                ContactPersonFragment.this.m99375Kc(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$o */
    public class C24317o implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f91998a;

        /* renamed from: b */
        public final /* synthetic */ List f91999b;

        /* renamed from: c */
        public final /* synthetic */ List f92000c;

        public C24317o(final List val$listAll, final List val$list_person1, final List val$list_person) {
            this.f91998a = val$listAll;
            this.f91999b = val$list_person1;
            this.f92000c = val$list_person;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            View view = ContactPersonFragment.this.f91889g;
            if (view != null) {
                view.setVisibility(8);
            }
            ContactPersonFragment.this.f91883e.m107113g();
            if (!aBoolean.booleanValue()) {
                if (ContactPersonFragment.this.f91808C) {
                    return;
                }
                ContactPersonFragment.this.f91898j.setVisibility(8);
                return;
            }
            if (!this.f91998a.isEmpty()) {
                ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                if (contactPersonFragment.f91821G != C10883e.f36889x) {
                    contactPersonFragment.m99375Kc(true);
                }
            }
            if (this.f91999b.size() > 0) {
                ContactPersonFragment.this.m99333qc(this.f91999b);
                ContactPersonFragment.f91798l3 = (ArrayList) this.f91999b;
            }
            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "getNetTeamDeptPerson setListPersonData per=" + this.f92000c.size() + ",lp1=" + this.f91999b.size());
            ContactPersonFragment.this.mo98914Pc(this.f92000c);
            if (this.f91999b.size() > 0) {
                int size = this.f91999b.size();
                if (ContactPersonFragment.this.f91903k2 > 0) {
                    size += ContactPersonFragment.this.f91903k2;
                }
                ContactPersonFragment.this.m99392Xc(size);
                ContactsDepartmentInfo contactsDepartmentInfo = ContactPersonFragment.this.f91901k;
                if (contactsDepartmentInfo != null) {
                    contactsDepartmentInfo.setUsercount(size);
                    ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                    contactPersonFragment2.f91802A.m139808G(contactPersonFragment2.f91901k);
                    AllContactNewFragment.f91416E3 = true;
                    ContactPersonFragment.f91800n3 = true;
                }
            } else if (ContactPersonFragment.this.f91903k2 > 0) {
                ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                contactPersonFragment3.m99392Xc(contactPersonFragment3.f91903k2);
            }
            ContactPersonFragment.this.f91808C = true;
            ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
            contactPersonFragment4.f91809C0 = false;
            if (contactPersonFragment4.f91857V.getGroupCount() != 0) {
                ContactPersonFragment.this.mo98916bd(false);
                return;
            }
            ContactPersonFragment.this.mo98916bd(true);
            ContactPersonFragment.this.f91853T.setVisibility(0);
            if (ContactPersonFragment.this.f91815E) {
                ContactPersonFragment.this.f91838M.setVisibility(8);
            } else {
                ContactPersonFragment.this.f91838M.setVisibility(8);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$o0 */
    public class C24318o0 implements InterfaceC40527j.b {
        @Override // p990uj.InterfaceC40527j.b
        /* renamed from: a */
        public void mo99449a(int loadResult) {
            if (loadResult == 2) {
                ContactPersonFragment.this.f91857V.notifyDataSetChanged();
            }
        }

        public C24318o0() {
        }

        @Override // p990uj.InterfaceC40527j.b
        /* renamed from: b */
        public void mo99450b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$p */
    public class C24319p implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f92003a;

        /* renamed from: b */
        public final /* synthetic */ String[] f92004b;

        /* renamed from: c */
        public final /* synthetic */ List f92005c;

        /* renamed from: d */
        public final /* synthetic */ List f92006d;

        public C24319p(final List val$listAll, final String[] val$errorMsg, final List val$list_person1, final List val$list_person) {
            this.f92003a = val$listAll;
            this.f92004b = val$errorMsg;
            this.f92005c = val$list_person1;
            this.f92006d = val$list_person;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
        
            if (r5 == null) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
        
            r11.f92004b[0] = r5.getErrorMsg();
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Boolean m99451a() throws InterruptedException {
            String id2;
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactsDepartmentInfo contactsDepartmentInfo = ContactPersonFragment.this.f91901k;
            boolean z11 = false;
            if (contactsDepartmentInfo == null) {
                id2 = "";
            } else {
                id2 = contactsDepartmentInfo.getId();
            }
            int i11 = 1;
            int pageCount = 0;
            while (true) {
                ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                C39533e0<TMsgList<ContactPersonInfo>> c39533e0M100196h = contactPersonFragment.f91819F1.m100196h("-1", id2, contactPersonFragment.m99370Ib(contactPersonFragment.f91904l), i11);
                if (c39533e0M100196h == null) {
                    break;
                }
                TMsgList<ContactPersonInfo> tMsgListM160413a = c39533e0M100196h.m160413a();
                if (tMsgListM160413a == null || tMsgListM160413a.getResult() != 1) {
                    break;
                }
                List<ContactPersonInfo> msg = tMsgListM160413a.getMsg();
                if (i11 == 1) {
                    pageCount = tMsgListM160413a.getPageCount();
                }
                if (msg != null) {
                    this.f92003a.addAll(msg);
                }
                i11++;
                if (i11 > pageCount) {
                    z11 = true;
                    break;
                }
            }
            if (!this.f92003a.isEmpty()) {
                String str = ContactPersonFragment.this.f91901k.getCreatorid() + "";
                String dxfid = AccountManager.m97946E().m97969F().getDxfid();
                if (TextUtils.isEmpty(dxfid)) {
                    dxfid = "-2";
                }
                for (ContactPersonInfo contactPersonInfo : this.f92003a) {
                    this.f92005c.add(contactPersonInfo);
                    if (str.equals(contactPersonInfo.getUid())) {
                        contactPersonInfo.setShowType(3);
                        ContactsDepartmentInfo contactsDepartmentInfo2 = ContactPersonFragment.this.f91901k;
                        if (contactsDepartmentInfo2 != null && contactsDepartmentInfo2.getCustom() == 1) {
                            ContactPersonFragment.this.f91857V.m100122Q(contactPersonInfo);
                            ContactPersonFragment.this.f91834K1 = contactPersonInfo;
                            ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                            contactPersonFragment2.f91936v2 = contactPersonFragment2.f91834K1.getDept();
                        }
                    } else {
                        if (ContactPersonFragment.this.f91815E) {
                            contactPersonInfo.setCanDel(true);
                            if (!dxfid.equals(contactPersonInfo.getDxfid())) {
                                contactPersonInfo.setShowType(2);
                            }
                        }
                        this.f92006d.add(contactPersonInfo);
                    }
                }
                if (!this.f92005c.isEmpty()) {
                    ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                    contactPersonFragment3.f91805B.m139926z("2", contactPersonFragment3.m99260Ob(), "-1");
                    if (ContactPersonFragment.this.f91929t1 != null) {
                        ContactPersonFragment.this.f91929t1.m139973l(id2);
                    }
                    for (ContactPersonInfo contactPersonInfo2 : this.f92005c) {
                        contactPersonInfo2.setCata(2);
                        ContactsDepartmentInfo contactsDepartmentInfo3 = ContactPersonFragment.this.f91901k;
                        if (contactsDepartmentInfo3 != null) {
                            contactPersonInfo2.setDeptID(contactsDepartmentInfo3.getId());
                        }
                    }
                    ContactPersonFragment.this.f91805B.m139909q0(this.f92005c, "2", id2, "-1", "getNetTeamDeptPerson");
                    if (ContactPersonFragment.this.f91929t1 != null) {
                        ContactPersonFragment.this.f91929t1.m139968H(ContactPersonFragment.this.f91901k, this.f92005c, "-1");
                    }
                }
            }
            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "getNetTeamDeptPerson list=" + this.f92003a.size() + ",lp=" + this.f92006d.size() + ",load=" + z11);
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM99451a = m99451a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM99451a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$p0 */
    public class C24320p0 implements InterfaceC40499d<List<ContactPersonGroup>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f92008a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$p0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ContactPersonFragment.this.mo98916bd(true);
                ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                contactPersonFragment.mo98953cd(contactPersonFragment.f91866Y);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C24320p0(final boolean val$init) {
            this.f92008a = val$init;
        }

        /* JADX WARN: Removed duplicated region for block: B:67:0x0194  */
        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onComplete(List<ContactPersonGroup> list_group) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            List<ContactsDepartmentInfo> list;
            if (C26119y.m106919e0(ContactPersonFragment.this.f91875b0)) {
                return;
            }
            if ((ContactPersonFragment.this.f91933u2 == null || ContactPersonFragment.this.f91933u2.isEmpty()) && ((list = ContactPersonFragment.this.f91866Y) == null || list.isEmpty())) {
                C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "updateRootListView null reload = " + this.f92008a);
                if (this.f92008a) {
                    ContactPersonFragment.this.m99419tc();
                    ContactPersonFragment.this.f91930t2 = false;
                    ContactPersonFragment.this.f91906l2.postDelayed(new a(), 500L);
                    return;
                }
                C6335d.m22919d().m23008u().mo22911w(ContactPersonFragment.f91772L2, "updateRootListView complete NoData ");
                ContactPersonFragment.this.mo98916bd(true);
                ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                if (contactPersonFragment.f91821G == C10883e.f36889x) {
                    contactPersonFragment.f91838M.setVisibility(8);
                } else {
                    contactPersonFragment.f91838M.setVisibility(8);
                }
                ContactPersonFragment.this.m99384Rc(new ArrayList(), new ArrayList());
                ContactPersonFragment.this.f91853T.setText("暂无该架构下的可查看数据");
                ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                if (contactPersonFragment2.f91845P0 && contactPersonFragment2.f91812D == 1) {
                    contactPersonFragment2.f91853T.setVisibility(8);
                } else {
                    contactPersonFragment2.f91853T.setVisibility(0);
                }
                ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                contactPersonFragment3.mo98953cd(contactPersonFragment3.f91866Y);
            } else {
                AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ContactPersonFragment.this.f91821G);
                sb2.append(" = updateRootListView onComplete else = ");
                sb2.append(ContactPersonFragment.this.f91933u2 == null ? -1 : ContactPersonFragment.this.f91933u2.size());
                abstractC6346oM23008u.mo22909i(ContactPersonFragment.f91772L2, sb2.toString());
                ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
                contactPersonFragment4.m99333qc(contactPersonFragment4.f91933u2);
                ContactPersonFragment contactPersonFragment5 = ContactPersonFragment.this;
                contactPersonFragment5.m99384Rc(list_group, contactPersonFragment5.f91933u2);
                ContactPersonFragment contactPersonFragment6 = ContactPersonFragment.this;
                if (contactPersonFragment6.f91821G == C10883e.f36889x && contactPersonFragment6.f91824H == 2) {
                    contactPersonFragment6.mo98916bd(true);
                    ContactPersonFragment.this.f91836L.setVisibility(8);
                } else {
                    contactPersonFragment6.mo98916bd(false);
                }
                ContactPersonFragment contactPersonFragment7 = ContactPersonFragment.this;
                contactPersonFragment7.mo98953cd(contactPersonFragment7.f91866Y);
                ContactPersonFragment.this.f91808C = true;
            }
            ContactPersonFragment contactPersonFragment8 = ContactPersonFragment.this;
            if (contactPersonFragment8.f91821G == C10883e.f36889x && contactPersonFragment8.f91824H == 2) {
                if (contactPersonFragment8.f91876b1 == 1) {
                    contactPersonFragment8.m99375Kc(true);
                }
            } else if (contactPersonFragment8.f91933u2 == null || ContactPersonFragment.this.f91933u2.isEmpty()) {
                ContactPersonFragment contactPersonFragment9 = ContactPersonFragment.this;
                if (contactPersonFragment9.f91821G == C10883e.f36889x || contactPersonFragment9.f91867Y0 == 5 || contactPersonFragment9.f91870Z0 == 1) {
                    ContactPersonFragment.this.m99375Kc(true);
                } else if (contactPersonFragment9.f91876b1 == 1) {
                    if (contactPersonFragment9.f91818F == C10883e.f36871o) {
                        contactPersonFragment9.m99375Kc(false);
                    } else {
                        contactPersonFragment9.m99375Kc(true);
                    }
                } else if (contactPersonFragment9.f91907m) {
                    contactPersonFragment9.m99375Kc(true);
                } else {
                    contactPersonFragment9.m99375Kc(false);
                }
            }
            ContactPersonFragment.this.f91889g.setVisibility(8);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$q */
    public class C24321q implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f92010a;

        /* renamed from: b */
        public final /* synthetic */ List[] f92011b;

        public C24321q(final boolean val$isFromContact, final List[] val$list_dept) {
            this.f92010a = val$isFromContact;
            this.f92011b = val$list_dept;
        }

        /* renamed from: a */
        public Boolean m99453a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f92010a) {
                List[] listArr = this.f92011b;
                ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                C35187a c35187a = contactPersonFragment.f91802A;
                String str = contactPersonFragment.f91904l;
                boolean z11 = this.f92010a;
                ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                listArr[0] = c35187a.m139829z(str, z11, contactPersonFragment2.f91864X0, contactPersonFragment2.f91932u1);
            } else {
                ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                if (contactPersonFragment3.f91907m && contactPersonFragment3.f91867Y0 == 5) {
                    this.f92011b[0] = contactPersonFragment3.f91802A.m139828y(contactPersonFragment3.f91904l, this.f92010a, ContactPersonFragment.this.f91932u1);
                } else if (contactPersonFragment3.f91915o2) {
                    List[] listArr2 = this.f92011b;
                    ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
                    listArr2[0] = contactPersonFragment4.f91802A.m139828y(contactPersonFragment4.f91904l, this.f92010a, ContactPersonFragment.this.f91932u1);
                }
            }
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM99453a = m99453a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM99453a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$q0 */
    public class C24322q0 implements InterfaceC40498c<List<ContactPersonGroup>> {
        public C24322q0() {
        }

        /* renamed from: a */
        public List<ContactPersonGroup> m99454a() {
            boolean z11;
            int iM99393Yb;
            boolean z12;
            boolean z13;
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean z14 = false;
            if (ContactPersonFragment.this.f91934v) {
                int size = -1;
                if (!ContactPersonFragment.this.m99321lc()) {
                    if (!TextUtils.isEmpty(ContactPersonFragment.this.f91864X0)) {
                        ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                        C35187a c35187a = contactPersonFragment.f91802A;
                        if (contactPersonFragment.f91821G != C10883e.f36889x) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        contactPersonFragment.f91866Y = c35187a.m139827x(z13, contactPersonFragment.f91864X0);
                        ContactPersonFragment.this.m99404id(true);
                    } else {
                        ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                        if (contactPersonFragment2.f91821G != C10883e.f36889x) {
                            contactPersonFragment2.f91866Y = contactPersonFragment2.f91802A.m139826w(true);
                            ContactPersonFragment.this.m99404id(true);
                        } else if (contactPersonFragment2.f91846P1) {
                            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "updateRootListView showTeam=");
                            ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                            contactPersonFragment3.f91866Y = contactPersonFragment3.f91802A.m139826w(false);
                            ContactPersonFragment.this.m99405jd();
                        }
                    }
                    AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("updateRootListView getRoot size=");
                    List<ContactsDepartmentInfo> list = ContactPersonFragment.this.f91866Y;
                    if (list != null) {
                        size = list.size();
                    }
                    sb2.append(size);
                    abstractC6346oM23008u.mo22909i(ContactPersonFragment.f91772L2, sb2.toString());
                } else {
                    C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "updateRootListView else f1=" + ContactPersonFragment.this.f91870Z0 + ",ss=" + TextUtils.isEmpty(ContactPersonFragment.this.f91839M1));
                    ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
                    if (contactPersonFragment4.f91879c1 == 0 && contactPersonFragment4.f91870Z0 == 1 && (TextUtils.isEmpty(contactPersonFragment4.f91864X0) || !TextUtils.isEmpty(ContactPersonFragment.this.f91839M1))) {
                        ContactPersonFragment contactPersonFragment5 = ContactPersonFragment.this;
                        C35187a c35187a2 = contactPersonFragment5.f91802A;
                        if (contactPersonFragment5.f91821G != C10883e.f36889x) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        contactPersonFragment5.f91866Y = c35187a2.m139826w(z12);
                        ContactPersonFragment.this.m99404id(true);
                    }
                    AbstractC6346o abstractC6346oM23008u2 = C6335d.m22919d().m23008u();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("updateRootListView else size=");
                    List<ContactsDepartmentInfo> list2 = ContactPersonFragment.this.f91866Y;
                    if (list2 != null) {
                        size = list2.size();
                    }
                    sb3.append(size);
                    abstractC6346oM23008u2.mo22909i(ContactPersonFragment.f91772L2, sb3.toString());
                }
            }
            List<ContactsDepartmentInfo> list3 = ContactPersonFragment.this.f91866Y;
            if (list3 != null && list3.size() > 0) {
                StringBuffer stringBuffer = new StringBuffer();
                for (int i11 = 0; i11 < ContactPersonFragment.this.f91866Y.size(); i11++) {
                    if (ContactPersonFragment.this.f91866Y.get(i11).getDeptConfig() != null) {
                        String chatgroupid = ContactPersonFragment.this.f91866Y.get(i11).getDeptConfig().getChatgroupid();
                        if (!TextUtils.isEmpty(chatgroupid) && (iM99393Yb = ContactPersonFragment.this.m99393Yb(chatgroupid)) > 0) {
                            ContactPersonFragment.this.f91866Y.get(i11).setChatUnreadCount(iM99393Yb);
                        }
                        String circleid = ContactPersonFragment.this.f91866Y.get(i11).getDeptConfig().getCircleid();
                        if (!TextUtils.isEmpty(circleid)) {
                            stringBuffer.append(circleid + ",");
                        }
                    }
                }
            }
            ContactPersonFragment contactPersonFragment6 = ContactPersonFragment.this;
            int i12 = contactPersonFragment6.f91821G;
            int i13 = C10883e.f36889x;
            if (i12 != i13 || i12 == i13) {
                contactPersonFragment6.f91933u2 = new ArrayList();
            } else {
                C35189c c35189c = contactPersonFragment6.f91805B;
                if (i12 != i13) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                contactPersonFragment6.f91933u2 = c35189c.m139867L(z11);
                if (ContactPersonFragment.this.f91933u2 == null || ContactPersonFragment.this.f91933u2.isEmpty()) {
                    C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "updateRootListView getHomeContactPerson = null");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
            }
            for (ContactPersonInfo contactPersonInfo : ContactPersonFragment.this.f91933u2) {
                contactPersonInfo.setShowType(1);
                if (ContactPersonFragment.this.f91821G == C10883e.f36889x) {
                    contactPersonInfo.setCanDel(false);
                }
            }
            ContactPersonFragment contactPersonFragment7 = ContactPersonFragment.this;
            if (contactPersonFragment7.f91863X != 0) {
                Collections.sort(contactPersonFragment7.f91933u2, ContactPersonFragment.this.f91807B2);
            }
            C24178k c24178kM98396b = C24178k.m98396b();
            List<ContactPersonInfo> list4 = ContactPersonFragment.this.f91933u2;
            if (ContactPersonFragment.this.f91863X == 0) {
                z14 = true;
            }
            ArrayList<ContactPersonGroup> arrayListM98397a = c24178kM98396b.m98397a(list4, z14);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM98397a;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ContactPersonGroup> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactPersonGroup> listM99454a = m99454a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM99454a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$r */
    public class C24323r implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List[] f92014a;

        /* renamed from: b */
        public final /* synthetic */ boolean f92015b;

        public C24323r(final List[] val$list_dept, final boolean val$isFromContact) {
            this.f92014a = val$list_dept;
            this.f92015b = val$isFromContact;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ContactPersonFragment.this.f91857V.m100113H(this.f92014a[0]);
            ContactPersonFragment.this.f91857V.notifyDataSetChanged();
            ContactPersonFragment.this.f91866Y = this.f92014a[0];
            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, ContactPersonFragment.this.f91904l + "loadSearchData=" + this.f92015b + "," + ContactPersonFragment.this.f91864X0 + "," + ContactPersonFragment.this.f91821G);
            ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
            if (!contactPersonFragment.f91907m || contactPersonFragment.f91867Y0 != 5) {
                contactPersonFragment.m99423wc(null);
            } else {
                ContactPersonFragment.this.m99385Sc(new ArrayList());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$r0 */
    public class RunnableC24324r0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24324r0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "refreshUnitDept....");
            ContactPersonFragment.this.m99403hc();
            C24493t c24493t = ContactPersonFragment.this.f91857V;
            if (c24493t != null) {
                c24493t.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$s */
    public class C24325s implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List[] f92017a;

        public C24325s(final List[] val$list_person) {
            this.f92017a = val$list_person;
        }

        /* renamed from: a */
        public Boolean m99456a() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
            if (contactPersonFragment.f91821G == C10883e.f36889x) {
                boolean z12 = true;
                if (!TextUtils.isEmpty(contactPersonFragment.f91890g1)) {
                    List[] listArr = this.f92017a;
                    ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                    C35189c c35189c = contactPersonFragment2.f91805B;
                    String str = contactPersonFragment2.f91904l;
                    ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                    if (contactPersonFragment3.f91821G != C10883e.f36889x) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    listArr[0] = c35189c.m139888e0(str, z11, 0, contactPersonFragment3.f91890g1);
                }
                List list = this.f92017a[0];
                if (list == null || list.isEmpty()) {
                    List[] listArr2 = this.f92017a;
                    ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
                    C35189c c35189c2 = contactPersonFragment4.f91805B;
                    String str2 = contactPersonFragment4.f91904l;
                    String strM99260Ob = ContactPersonFragment.this.m99260Ob();
                    ContactPersonFragment contactPersonFragment5 = ContactPersonFragment.this;
                    if (contactPersonFragment5.f91821G == C10883e.f36889x) {
                        z12 = false;
                    }
                    listArr2[0] = c35189c2.m139884a0(str2, strM99260Ob, z12, contactPersonFragment5.f91864X0);
                }
            }
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM99456a = m99456a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM99456a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$s0 */
    public class C24326s0 implements Comparator<ContactPersonInfo> {
        public C24326s0() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo o12, ContactPersonInfo o22) {
            String strM106844a = C26116v.m106844a(o12.getCategory());
            String strM106844a2 = C26116v.m106844a(o22.getCategory());
            if (TextUtils.isEmpty(strM106844a) && !TextUtils.isEmpty(strM106844a2)) {
                ContactPersonFragment.this.f91942x2 = true;
                return 1;
            }
            if (!TextUtils.isEmpty(strM106844a) && TextUtils.isEmpty(strM106844a2)) {
                ContactPersonFragment.this.f91942x2 = true;
                return -1;
            }
            if (!TextUtils.isEmpty(strM106844a) && !TextUtils.isEmpty(strM106844a2)) {
                ContactPersonFragment.this.f91942x2 = true;
                return strM106844a.compareTo(strM106844a2);
            }
            return C26116v.m106844a(o12.getHeadPinyin()).compareTo(C26116v.m106844a(o22.getHeadPinyin()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$t */
    public class C24327t implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List[] f92020a;

        public C24327t(final List[] val$list_person) {
            this.f92020a = val$list_person;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
            if (contactPersonFragment.f91821G == C10883e.f36889x) {
                contactPersonFragment.m99385Sc(contactPersonFragment.m99390Wb(this.f92020a[0]));
            } else {
                contactPersonFragment.m99418sc(contactPersonFragment.f91904l);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$t0 */
    public class C24328t0 implements Comparator<ContactPersonInfo> {
        public C24328t0() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo lhs, ContactPersonInfo rhs) {
            UserFlowerData userFlowerData = lhs.getUserFlowerData();
            UserFlowerData userFlowerData2 = rhs.getUserFlowerData();
            if (userFlowerData == null) {
                if (userFlowerData2 != null) {
                    return 1;
                }
                return 0;
            }
            if (userFlowerData2 == null) {
                return -1;
            }
            int i11 = ContactPersonFragment.this.f91863X;
            if (i11 == 1) {
                long mySpecialsSubCount = userFlowerData2.getMySpecialsSubCount() - userFlowerData.getMySpecialsSubCount();
                if (mySpecialsSubCount == 0) {
                    return 0;
                }
                if (mySpecialsSubCount > 0) {
                    return 1;
                }
                return -1;
            }
            if (i11 == 2) {
                return Integer.compare(userFlowerData2.getPv(), userFlowerData.getPv());
            }
            if (i11 == 3) {
                return Integer.compare(userFlowerData2.getNote_topic_count(), userFlowerData.getNote_topic_count());
            }
            if (i11 == 4) {
                return Integer.compare(userFlowerData2.getSubCount(), userFlowerData.getSubCount());
            }
            if (i11 != 5) {
                return 0;
            }
            return Integer.compare(userFlowerData2.getReadDuration(), userFlowerData.getReadDuration());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$u */
    public class C24329u implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f92023a;

        public C24329u(final List val$list) {
            this.f92023a = val$list;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (this.f92023a != null) {
                ContactPersonFragment.this.f91924r2.clear();
                ContactPersonFragment.this.f91924r2.addAll(this.f92023a);
                ContactPersonFragment.this.m99328ob(this.f92023a);
            } else {
                ContactPersonFragment.this.m99328ob(new ArrayList());
            }
            ContactPersonFragment.this.f91857V.notifyDataSetChanged();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$u0 */
    public class C24330u0 implements Observer<TMsgList2<TList<ContactsDepartmentInfo>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$u0$a */
        public class a implements InterfaceC40499d<Boolean> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(Boolean aBoolean) {
                ContactPersonFragment.this.m99361Cb(aBoolean.booleanValue());
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
                ContactPersonFragment.this.f91883e.m107113g();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$u0$b */
        public class b implements InterfaceC40498c<Boolean> {

            /* renamed from: a */
            public final /* synthetic */ TMsgList2 f92027a;

            public b(final TMsgList2 val$pTMsgList2) {
                this.f92027a = val$pTMsgList2;
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0153  */
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Boolean m99463a() {
                NBSRunnableInstrumentation.preRunMethod(this);
                boolean z11 = false;
                if (this.f92027a.getResult() == 1) {
                    if (this.f92027a.getData() != null && ((TList) this.f92027a.getData()).getList() != null && ((TList) this.f92027a.getData()).getList().size() > 0) {
                        int lastPage = ((TList) this.f92027a.getData()).getLastPage();
                        ContactPersonFragment.this.f91820F2 = ((TList) this.f92027a.getData()).getLastValue();
                        ContactPersonFragment.this.f91823G2 = ((TList) this.f92027a.getData()).getLastAuxValue();
                        List<ContactsDepartmentInfo> list = ((TList) this.f92027a.getData()).getList();
                        if (ContactPersonFragment.this.f91811C2) {
                            int type = ((TList) this.f92027a.getData()).getType();
                            for (ContactsDepartmentInfo contactsDepartmentInfo : list) {
                                if (contactsDepartmentInfo != null && contactsDepartmentInfo.getLevel() == 1) {
                                    contactsDepartmentInfo.setType(2);
                                    ContactPersonFragment.this.f91866Y.add(contactsDepartmentInfo);
                                    ContactPersonFragment.m99264Q9(ContactPersonFragment.this, contactsDepartmentInfo.getUsercount());
                                }
                                List listM99395Zb = ContactPersonFragment.this.m99395Zb(contactsDepartmentInfo.getPid());
                                listM99395Zb.add(contactsDepartmentInfo);
                                ContactPersonFragment.this.f91826H2.put(contactsDepartmentInfo.getPid(), listM99395Zb);
                            }
                            ContactPersonFragment.this.m99404id(false);
                            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, type + " = getDepartmentByUnitList list_depts = " + ContactPersonFragment.this.f91866Y.size() + ",listShow = " + list.size() + ",serviceId=" + ContactPersonFragment.this.f91839M1);
                        } else {
                            for (ContactsDepartmentInfo contactsDepartmentInfo2 : list) {
                                contactsDepartmentInfo2.setType(2);
                                ContactPersonFragment.this.f91866Y.add(contactsDepartmentInfo2);
                                ContactPersonFragment.m99264Q9(ContactPersonFragment.this, contactsDepartmentInfo2.getUsercount());
                            }
                        }
                        if (lastPage == 1) {
                        }
                    } else {
                        z11 = true;
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z11);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolValueOf;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ Boolean doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Boolean boolM99463a = m99463a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolM99463a;
            }
        }

        public C24330u0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsgList2<TList<ContactsDepartmentInfo>> pTMsgList2) {
            if (pTMsgList2 != null) {
                ContactPersonFragment.this.f91889g.setVisibility(8);
                C40496a.m164886b().mo31222a(new b(pTMsgList2)).mo31205b(new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$v */
    public class C24331v implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f92029a;

        public C24331v(final List val$list) {
            this.f92029a = val$list;
        }

        /* renamed from: a */
        public Boolean m99464a() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
            C35189c c35189c = contactPersonFragment.f91805B;
            String str = contactPersonFragment.f91904l;
            ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
            List<ContactPersonInfo> listM139889f0 = c35189c.m139889f0(str, true, 1, contactPersonFragment2.f91864X0, contactPersonFragment2.m99381Qb());
            if (listM139889f0 == null || listM139889f0.isEmpty()) {
                ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                C35189c c35189c2 = contactPersonFragment3.f91805B;
                String str2 = contactPersonFragment3.f91904l;
                String strM99260Ob = ContactPersonFragment.this.m99260Ob();
                ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
                if (contactPersonFragment4.f91821G != C10883e.f36889x) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                listM139889f0 = c35189c2.m139884a0(str2, strM99260Ob, z11, contactPersonFragment4.f91864X0);
            }
            if (listM139889f0 != null && !listM139889f0.isEmpty()) {
                for (ContactPersonInfo contactPersonInfo : listM139889f0) {
                    if (!this.f92029a.contains(contactPersonInfo)) {
                        contactPersonInfo.setType(0);
                        this.f92029a.add(contactPersonInfo);
                    }
                }
            }
            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, ContactPersonFragment.this.f91904l + "loadSearchContact=" + this.f92029a.size());
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM99464a = m99464a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM99464a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$v0 */
    public class RunnableC24332v0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24332v0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactPersonFragment.this.f91883e.m107062u(true, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$w */
    public class C24333w extends C26058b {
        public C24333w() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContactPersonFragment.this.f91857V.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$w0 */
    public class C24334w0 implements Observer<TMsgList2<TList<ContactPersonInfo>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$w0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ContactPersonFragment.this.f91883e.m107062u(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C24334w0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsgList2<TList<ContactPersonInfo>> contactPersonInfoTMsgList) {
            View view = ContactPersonFragment.this.f91889g;
            if (view != null) {
                view.setVisibility(8);
            }
            ContactPersonFragment.this.f91883e.m107113g();
            if (contactPersonInfoTMsgList == null || contactPersonInfoTMsgList.getResult() != 1) {
                if (ContactPersonFragment.this.f91808C) {
                    return;
                }
                C6518a.m23606k(ContactPersonFragment.this.f91875b0, contactPersonInfoTMsgList != null ? contactPersonInfoTMsgList.getErrorMsg() : "").m23623s();
                ContactPersonFragment.this.f91898j.setVisibility(8);
                return;
            }
            ContactPersonFragment.this.m99388Uc(true);
            ContactPersonFragment.this.f91809C0 = false;
            if (contactPersonInfoTMsgList.getData() != null && !contactPersonInfoTMsgList.getData().getList().isEmpty()) {
                ContactPersonFragment.this.f91829I2.addAll(contactPersonInfoTMsgList.getData().getList());
            }
            ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
            contactPersonFragment.m99382Qc(contactPersonFragment.f91829I2);
            ContactPersonFragment.this.f91832J2 = contactPersonInfoTMsgList.getData().getAllCount();
            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "getUnitDeptByPerson mTotalCount =" + ContactPersonFragment.this.f91832J2 + ",lpA=" + ContactPersonFragment.this.f91829I2.size());
            if (ContactPersonFragment.this.f91829I2.size() >= ContactPersonFragment.this.f91832J2) {
                ContactPersonFragment.this.f91883e.setHasMoreData(false);
                new Handler().postDelayed(new a(), 120L);
            } else {
                ContactPersonFragment.this.f91814D2 = 2;
                ContactPersonFragment.this.f91883e.setHasMoreData(true);
            }
            if (ContactPersonFragment.this.f91829I2 == null || ContactPersonFragment.this.f91829I2.isEmpty()) {
                if (ContactPersonFragment.this.f91886f != null) {
                    ContactPersonFragment.this.f91886f.setVisibility(8);
                }
                ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                contactPersonFragment2.f91866Y = contactPersonFragment2.f91857V.m100137f();
                List<ContactsDepartmentInfo> list = ContactPersonFragment.this.f91866Y;
                if (list == null || list.isEmpty()) {
                    C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "getUnitDeptByPerson NoDataView..!!.");
                    ContactPersonFragment.this.mo98916bd(true);
                    ContactPersonFragment.this.f91838M.setVisibility(8);
                    ContactPersonFragment.this.f91853T.setVisibility(0);
                }
                ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                if (contactPersonFragment3.f91858V0) {
                    contactPersonFragment3.f91894h2 = contactPersonFragment3.f91901k.getName();
                    ContactPersonFragment.this.m99378Mc();
                }
            } else {
                ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
                if (contactPersonFragment4.f91821G != C10883e.f36889x) {
                    if ("contrast".equals(contactPersonFragment4.f91813D1) && ContactPersonFragment.this.f91804A2 == 0) {
                        ContactPersonFragment.this.m99375Kc(false);
                    } else {
                        ContactPersonFragment.this.m99375Kc(true);
                    }
                }
                if (ContactPersonFragment.this.f91829I2 == null || ContactPersonFragment.this.f91829I2.size() <= 0) {
                    ContactPersonFragment contactPersonFragment5 = ContactPersonFragment.this;
                    if (contactPersonFragment5.f91858V0) {
                        contactPersonFragment5.f91894h2 = contactPersonFragment5.f91901k.getName();
                        ContactPersonFragment.this.m99378Mc();
                    }
                } else {
                    ContactPersonFragment contactPersonFragment6 = ContactPersonFragment.this;
                    contactPersonFragment6.f91858V0 = false;
                    contactPersonFragment6.m99378Mc();
                }
            }
            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "getUnitDeptByPerson from3=" + ContactPersonFragment.this.f91821G + ",choiceModel=" + ContactPersonFragment.this.f91907m);
            ContactPersonFragment contactPersonFragment7 = ContactPersonFragment.this;
            if (contactPersonFragment7.f91907m) {
                return;
            }
            contactPersonFragment7.m99375Kc(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$x */
    public class C24335x extends C26058b {
        public C24335x() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContactPersonFragment.this.f91857V.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$x0 */
    public class C24336x0 implements Observer<TMsgList2<TList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ int f92034a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$x0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ContactPersonFragment.this.f91883e.m107062u(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C24336x0(final int val$page) {
            this.f92034a = val$page;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsgList2<TList<ContactPersonInfo>> msgList2) {
            ContactPersonFragment.this.f91889g.setVisibility(8);
            ContactPersonFragment.this.f91883e.m107113g();
            if (msgList2 == null || msgList2.getResult() != 1) {
                String errorMsg = msgList2 != null ? msgList2.getErrorMsg() : "";
                if (TextUtils.isEmpty(errorMsg)) {
                    errorMsg = "加载失败";
                }
                C6518a.m23606k(ContactPersonFragment.this.getActivity(), errorMsg).m23623s();
                return;
            }
            if (msgList2.getData() != null && !msgList2.getData().getList().isEmpty()) {
                List<ContactPersonInfo> list = msgList2.getData().getList();
                ContactPersonFragment.this.m99322ld(list);
                ContactPersonFragment.this.f91924r2.addAll(list);
            }
            if (ContactPersonFragment.this.f91924r2 != null) {
                ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                contactPersonFragment.m99414pb(contactPersonFragment.f91924r2);
            } else {
                ContactPersonFragment.this.m99328ob(new ArrayList());
            }
            if (this.f92034a >= msgList2.getData().getPageCount()) {
                ContactPersonFragment.this.f91883e.setHasMoreData(false);
                new Handler().postDelayed(new a(), 120L);
            } else {
                ContactPersonFragment.this.f91883e.setHasMoreData(true);
            }
            if (!ContactPersonFragment.this.f91924r2.isEmpty()) {
                ContactPersonFragment.this.f91838M.setVisibility(8);
                ContactPersonFragment.this.f91853T.setVisibility(8);
            } else {
                ContactPersonFragment.this.mo98916bd(true);
                ContactPersonFragment.this.f91838M.setVisibility(8);
                ContactPersonFragment.this.f91853T.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$y */
    public class C24337y extends C26058b {
        public C24337y() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContactPersonFragment.this.f91889g.setVisibility(8);
            ContactPersonFragment.this.f91851S.setVisibility(8);
            ContactPersonFragment.this.f91923r1 = true;
            ContactPersonFragment.this.f91883e.m107113g();
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onPostExecute ob=");
            sb2.append(obj != null);
            abstractC6346oM23008u.mo22909i(ContactPersonFragment.f91772L2, sb2.toString());
            if (obj == null) {
                ContactPersonFragment.this.mo98947Hb(1);
                return;
            }
            ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
            int i11 = contactPersonFragment.f91812D;
            if (i11 == 4) {
                contactPersonFragment.mo98920pc(i11);
                return;
            }
            TMsg tMsg = (TMsg) obj;
            contactPersonFragment.mo98947Hb(1);
            if (tMsg.getResult() == 1) {
                ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                contactPersonFragment2.mo98919od(contactPersonFragment2.f91930t2);
                ContactPersonFragment contactPersonFragment3 = ContactPersonFragment.this;
                if (contactPersonFragment3.f91821G == C10883e.f36889x || TextUtils.isEmpty(contactPersonFragment3.f91917p1)) {
                    return;
                }
                C22775j0.m91371j(ContactPersonFragment.this.f91875b0, ContactPersonFragment.this.f91926s1 + ContactPersonFragment.this.f91864X0 + C37777n.f139419r, ContactPersonFragment.this.f91917p1);
                return;
            }
            if (tMsg.getResult() != 2) {
                if (ContactPersonFragment.this.f91808C) {
                    return;
                }
                C6518a.m23606k(ContactPersonFragment.this.f91875b0, tMsg.getErrorMsg()).m23623s();
                ContactPersonFragment.this.f91898j.setVisibility(8);
                return;
            }
            ContactPersonFragment contactPersonFragment4 = ContactPersonFragment.this;
            contactPersonFragment4.mo98919od(contactPersonFragment4.f91930t2);
            ContactPersonFragment contactPersonFragment5 = ContactPersonFragment.this;
            if (contactPersonFragment5.f91821G == C10883e.f36889x || TextUtils.isEmpty(contactPersonFragment5.f91917p1)) {
                return;
            }
            C22775j0.m91371j(ContactPersonFragment.this.f91875b0, ContactPersonFragment.this.f91926s1 + ContactPersonFragment.this.f91864X0 + C37777n.f139419r, ContactPersonFragment.this.f91917p1);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            if (ContactPersonFragment.this.f91808C) {
                return;
            }
            ContactPersonFragment.this.f91889g.setVisibility(0);
            ContactPersonFragment.this.f91895i.setVisibility(8);
            ContactPersonFragment.this.f91898j.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$y0 */
    public class C24338y0 implements PullToRefreshAndLoadExpandableListView.InterfaceC26139b {
        public C24338y0() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadExpandableListView.InterfaceC26139b
        /* renamed from: a */
        public void mo99122a() {
            C6335d.m22919d().m23008u().mo22909i(ContactPersonFragment.f91772L2, "LoadNextPage onLoad mLoadMoreType=" + ContactPersonFragment.this.f91814D2);
            if (ContactPersonFragment.this.f91814D2 == 1) {
                ContactPersonFragment.this.m99376Lb();
            } else if (ContactPersonFragment.this.f91814D2 == 2) {
                ContactPersonFragment.this.m99397ac();
            } else {
                ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
                contactPersonFragment.m99270Sb(contactPersonFragment.f91904l);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$z */
    public class DialogInterfaceOnClickListenerC24339z implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactsDepartmentInfo f92038a;

        public DialogInterfaceOnClickListenerC24339z(final ContactsDepartmentInfo val$departmentInfo) {
            this.f92038a = val$departmentInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ContactPersonFragment.this.m99365Eb(this.f92038a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactPersonFragment$z0 */
    public class C24340z0 implements ExpandableListView.OnChildClickListener {
        public C24340z0() {
        }

        @Override // android.widget.ExpandableListView.OnChildClickListener
        public boolean onChildClick(ExpandableListView parent, View v11, int groupPosition, int childPosition, long id2) {
            InterfaceC0162b interfaceC0162b;
            Object child = ContactPersonFragment.this.f91857V.getChild(groupPosition, childPosition);
            if (!TextUtils.isEmpty(ContactPersonFragment.this.f91904l) && (interfaceC0162b = ContactPersonFragment.this.f91878c0) != null) {
                interfaceC0162b.mo914w8();
            }
            if (child instanceof ContactsDepartmentInfo) {
                if (v11 instanceof DeptItemChatGroupView) {
                    return false;
                }
                return ContactPersonFragment.this.m99364Dc((ContactsDepartmentInfo) child, (DeptItemView) v11);
            }
            if (!(v11 instanceof PersonItemView)) {
                return true;
            }
            C6335d.m22919d().m23008u().mo22905d(ContactPersonFragment.f91772L2, "onItemClick objectinstanceof PersonItemView");
            PersonItemView personItemView = (PersonItemView) v11;
            ContactPersonInfo personInfo = personItemView.getPersonInfo();
            ContactPersonFragment contactPersonFragment = ContactPersonFragment.this;
            if (contactPersonFragment.f91907m) {
                ArrayList<ContactPersonInfo> arrayList = ContactPersonFragment.f91794h3;
                if (arrayList != null && arrayList.size() > 0) {
                    for (int i11 = 0; i11 < ContactPersonFragment.f91794h3.size(); i11++) {
                        if (personInfo.getPuid().equals(ContactPersonFragment.f91794h3.get(i11).getPuid())) {
                            return false;
                        }
                    }
                }
                if (ContactPersonFragment.this.f91884e1 != null && ContactPersonFragment.this.f91884e1.size() > 0) {
                    for (int i12 = 0; i12 < ContactPersonFragment.this.f91884e1.size(); i12++) {
                        if (TextUtils.equals(personInfo.getPuid(), ((ContactPersonInfo) ContactPersonFragment.this.f91884e1.get(i12)).getPuid())) {
                            return false;
                        }
                    }
                }
                if (ContactPersonFragment.this.m99407mc(personInfo)) {
                    return false;
                }
                ContactPersonFragment.this.m99412o9(personItemView, personInfo);
                return true;
            }
            int i13 = contactPersonFragment.f91818F;
            if (i13 == C10883e.f36859i) {
                Bundle bundle = new Bundle();
                if (ContactPersonFragment.this.getArguments() != null) {
                    bundle.putAll(ContactPersonFragment.this.getArguments());
                }
                bundle.putParcelable("personInfo", personInfo);
                C40307a.m163710d().mo63241b(ContactPersonFragment.this.getContext(), bundle);
                ContactPersonFragment.this.f91875b0.setResult(-1, new Intent());
                ContactPersonFragment.this.f91875b0.finish();
                return true;
            }
            if (i13 == C10883e.f36861j) {
                contactPersonFragment.m99238Ec(personInfo);
                return true;
            }
            if (i13 != C10883e.f36871o) {
                EventBus.getDefault().post(new C33064b(ContactPersonFragment.this.getContext()));
                InterfaceC40538u interfaceC40538uM163727u = C40307a.m163727u();
                ContactPersonFragment contactPersonFragment2 = ContactPersonFragment.this;
                interfaceC40538uM163727u.mo63344b(contactPersonFragment2.f91875b0, contactPersonFragment2, personInfo.getUid(), personInfo.getPuid(), 65283);
                return true;
            }
            contactPersonFragment.f91913o.clear();
            ContactPersonFragment.this.f91913o.add(personInfo);
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("selectedItems", ContactPersonFragment.this.f91913o);
            ContactPersonFragment.this.f91875b0.setResult(-1, intent);
            ContactPersonFragment.this.f91875b0.finish();
            return true;
        }
    }

    /* renamed from: fc */
    private void m99302fc(List<ContactPersonInfo> list) {
        int i11 = 0;
        while (i11 < list.size()) {
            ContactPersonInfo contactPersonInfo = list.get(i11);
            i11++;
            m99298ec(i11, contactPersonInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ld */
    public void m99322ld(List<ContactPersonInfo> infoList) {
        for (int i11 = 0; i11 < infoList.size(); i11++) {
            ContactPersonInfo contactPersonInfo = infoList.get(i11);
            if (TextUtils.isEmpty(contactPersonInfo.getPic()) && !TextUtils.isEmpty(contactPersonInfo.getPuid())) {
                contactPersonInfo.setPic(String.format(this.f91835K2, contactPersonInfo.getPuid()));
            }
        }
    }

    /* renamed from: Hc */
    public final void m99369Hc(DeptItemView deptItemView) {
        ArrayList<ContactsDepartmentInfo> arrayList;
        int i11 = 0;
        f91795i3 = 0;
        ContactsDepartmentInfo departmentInfo = deptItemView.getDepartmentInfo();
        if (!m99321lc()) {
            ArrayList<ContactsDepartmentInfo> arrayList2 = this.f91919q;
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator<ContactsDepartmentInfo> it = this.f91919q.iterator();
                while (it.hasNext()) {
                    if (departmentInfo.getId().equals(it.next().getId())) {
                        return;
                    }
                }
            }
        } else if (this.f91870Z0 == 1) {
            departmentInfo.setNoticeReceiveType(1);
        }
        deptItemView.m100243a(!deptItemView.m100244b());
        if (!deptItemView.m100244b()) {
            while (true) {
                if (i11 >= this.f91916p.size()) {
                    break;
                }
                if (departmentInfo.getId().equals(this.f91916p.get(i11).getId())) {
                    this.f91916p.remove(i11);
                    break;
                }
                i11++;
            }
        } else {
            if (this.f91806B1 >= 0 && (arrayList = this.f91916p) != null && arrayList.size() >= this.f91806B1) {
                deptItemView.m100243a(true);
                C6518a.m23606k(this.f91875b0, "" + this.f91810C1).m23623s();
                return;
            }
            if ("contrast".equals(this.f91813D1)) {
                ArrayList<ContactsDepartmentInfo> arrayList3 = this.f91916p;
                if (arrayList3 != null && arrayList3.size() > 0) {
                    this.f91916p.clear();
                    this.f91857V.notifyDataSetChanged();
                }
                C24156c<ContactsDepartmentInfo> c24156c = this.f91947z1;
                if (c24156c != null && c24156c.m98271m() > 0) {
                    this.f91947z1.m98263d();
                }
                this.f91947z1.m98262c(departmentInfo);
            }
            if (C24169d.m98313e0(this.f91864X0)) {
                C6335d.m22919d().m23008u().mo22909i(f91772L2, "setNoticeReceiveType isAddressBookDataType fid = " + this.f91864X0);
                departmentInfo.setNoticeReceiveType(1);
            }
            this.f91916p.add(departmentInfo);
        }
        mo99003pd();
    }

    /* renamed from: Ic */
    public final void m99371Ic(DeptItemView deptItemView, boolean isItemChecked) {
        ArrayList<ContactsDepartmentInfo> arrayList;
        f91795i3 = 0;
        ContactsDepartmentInfo departmentInfo = deptItemView.getDepartmentInfo();
        if (!m99321lc() && (arrayList = this.f91919q) != null && arrayList.size() > 0) {
            Iterator<ContactsDepartmentInfo> it = this.f91919q.iterator();
            while (it.hasNext()) {
                if (departmentInfo.getId().equals(it.next().getId())) {
                    return;
                }
            }
        }
        if (!isItemChecked) {
            if (this.f91867Y0 != 5) {
                deptItemView.m100243a(!deptItemView.m100244b());
            } else if (isItemChecked) {
                deptItemView.m100243a(true);
            } else {
                deptItemView.m100243a(false);
            }
            if (!deptItemView.m100244b()) {
                int i11 = 0;
                while (true) {
                    if (i11 >= this.f91916p.size()) {
                        break;
                    }
                    if (departmentInfo.getId().equals(this.f91916p.get(i11).getId())) {
                        if (this.f91821G == C10883e.f36889x) {
                            m99408md(this.f91916p.get(i11), false);
                        }
                        this.f91916p.remove(i11);
                    } else {
                        i11++;
                    }
                }
            } else {
                this.f91916p.add(departmentInfo);
                if (this.f91821G == C10883e.f36889x) {
                    m99408md(departmentInfo, true);
                }
            }
        } else {
            deptItemView.m100243a(true);
            int i12 = 0;
            while (true) {
                if (i12 >= this.f91916p.size()) {
                    break;
                }
                if (departmentInfo.getId().equals(this.f91916p.get(i12).getId())) {
                    if (this.f91821G == C10883e.f36889x) {
                        m99408md(this.f91916p.get(i12), false);
                    }
                    this.f91916p.remove(i12);
                } else {
                    i12++;
                }
            }
        }
        mo99003pd();
    }

    /* renamed from: Nb */
    public final void m99379Nb() {
        this.f91804A2 = 0;
        if (this.f91901k == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "getDeptNetworkDataNew...HideUser=" + this.f91901k.getHideUser());
        if (this.f91901k.getHideUser() == 1) {
            m99358Ac(new ArrayList());
            return;
        }
        this.f91889g.setVisibility(0);
        this.f91895i.setVisibility(8);
        this.f91898j.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        C40496a.m164886b().mo31222a(new C24298f(arrayList, new String[1])).mo31204a(this, new C24295e(arrayList));
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: hc */
    public final void m99403hc() {
        this.f91866Y = null;
        mo98919od(true);
    }

    @SuppressLint({"StringFormatMatches"})
    /* renamed from: vb */
    public final void m99421vb() {
        ArrayList<ContactPersonInfo> arrayList;
        f91795i3 = 0;
        if (C33147g.m134601b(500L)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "checkboxSumbitData..from=" + this.f91818F + ",cFrom=" + this.f91813D1);
        if (this.f91818F == C10883e.f36857h) {
            Intent intent = new Intent();
            C38006a.m156581c(this.f91913o);
            intent.putParcelableArrayListExtra("selectedDeptItems", this.f91916p);
            this.f91875b0.setResult(-1, intent);
            this.f91875b0.finish();
            return;
        }
        if (this.f91916p.isEmpty() && this.f91913o.isEmpty() && this.f91925s.isEmpty() && this.f91922r.isEmpty() && this.f91928t.isEmpty()) {
            if ("addGroupMember".equals(this.f91869Z)) {
                if (!Pattern.matches("^(1[3|4|5|7|8])[\\d]{9}$", this.f91904l) && !Pattern.matches("^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$", this.f91904l)) {
                    C6518a.m23606k(this.f91875b0, "请输入正确的邮箱或者手机号!").m23623s();
                    return;
                }
                Intent intent2 = new Intent();
                intent2.putParcelableArrayListExtra("selectedItems", new ArrayList<>());
                intent2.putParcelableArrayListExtra("selectedDeptItems", new ArrayList<>());
                intent2.putExtra("kw", this.f91904l);
                this.f91875b0.setResult(-1, intent2);
                this.f91875b0.finish();
                return;
            }
            return;
        }
        if ("contrast".equals(this.f91813D1)) {
            ArrayList<ContactsDepartmentInfo> arrayList2 = this.f91916p;
            if (((arrayList2 == null || arrayList2.size() <= 0) ? 0 : this.f91916p.get(0).getUsercount()) > this.f91816E1) {
                C6518a.m23606k(getActivity(), isAdded() ? getResources().getString(C24133R.string.pcenter_contents_contrasthint, Integer.valueOf(this.f91816E1), "部门") : "").m23623s();
                return;
            }
        }
        Intent intent3 = new Intent();
        if (this.f91870Z0 == 1 && (arrayList = f91794h3) != null && arrayList.size() > 0) {
            Iterator<ContactPersonInfo> it = f91794h3.iterator();
            while (it.hasNext()) {
                this.f91913o.add(it.next());
            }
        }
        if (!this.f91928t.isEmpty()) {
            this.f91913o.addAll(this.f91928t);
        }
        C38006a.m156581c(this.f91913o);
        intent3.putParcelableArrayListExtra("selectedDeptItems", this.f91916p);
        ArrayList<ContactRoleInfo> arrayList3 = this.f91925s;
        if (arrayList3 != null) {
            intent3.putParcelableArrayListExtra("selectRoleInfoList", arrayList3);
        }
        ArrayList<RoleGroupInfo> arrayList4 = this.f91922r;
        if (arrayList4 != null) {
            intent3.putParcelableArrayListExtra("selectRoleGroupList", arrayList4);
        }
        this.f91875b0.setResult(-1, intent3);
        this.f91875b0.finish();
    }

    /* renamed from: wc */
    public final void m99423wc(List<ContactPersonInfo> contactPersonInfoList) {
        List[] listArr = {contactPersonInfoList};
        InterfaceC40497b interfaceC40497b = this.f91831J1;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f91831J1.cancel();
        }
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new C24325s(listArr));
        this.f91831J1 = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31204a(this, new C24327t(listArr));
    }

    /* renamed from: Q9 */
    public static /* synthetic */ int m99264Q9(ContactPersonFragment contactPersonFragment, int i11) {
        int i12 = contactPersonFragment.f91903k2 + i11;
        contactPersonFragment.f91903k2 = i12;
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sb */
    public void m99270Sb(String keyword) {
        String id2;
        if (this.f91878c0 == null && TextUtils.isEmpty(this.f91904l)) {
            return;
        }
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
        if (contactsDepartmentInfo != null) {
            id2 = contactsDepartmentInfo.getId();
            m99389Vc();
        } else {
            id2 = "";
        }
        String str = id2;
        int size = (this.f91924r2.size() / f91801o3) + 1;
        if (size == 1) {
            this.f91924r2.clear();
            this.f91889g.setVisibility(0);
        }
        this.f91819F1.m100203o(this.f91864X0, str, keyword, size, f91801o3, this.f91839M1).observe(getViewLifecycleOwner(), new C24336x0(size));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Tc */
    public void m99273Tc(boolean selAll) {
        if (selAll) {
            this.f91886f.setChecked(true);
            this.f91886f.setText(getString(C25727R.string.public_select_all));
        } else {
            this.f91886f.setChecked(false);
            this.f91886f.setText(getString(C25727R.string.public_cancel_select_all));
        }
    }

    /* renamed from: Xb */
    private String m99282Xb(int time) {
        int i11 = time / 60;
        int i12 = time % 60;
        if (i11 <= 0) {
            return "" + i12 + getString(C24133R.string.message_contacts_time_fz);
        }
        String str = "" + i11 + getString(C24133R.string.message_contacts_time_xs);
        if (i12 <= 0) {
            return str;
        }
        return str + i12 + getString(C24133R.string.message_contacts_time_fz);
    }

    /* renamed from: dd */
    private void m99295dd(View v11) {
        if (this.f91821G == C10883e.f36889x) {
            m99396Zc(v11);
        } else {
            m99402gd(v11);
        }
    }

    @SuppressLint({"StringFormatInvalid"})
    /* renamed from: ec */
    private void m99298ec(int postion, ContactPersonInfo personInfo) {
        if (this.f91863X == 0) {
            personInfo.setShowDesc(null);
            return;
        }
        String string = String.format(postion == 1 ? getString(C24133R.string.message_contacts_pm) : postion == 2 ? getString(C24133R.string.message_contacts_pm1) : postion == 3 ? getString(C24133R.string.message_contacts_pm2) : getString(C24133R.string.message_contacts_pm3), Integer.valueOf(postion));
        UserFlowerData userFlowerData = personInfo.getUserFlowerData();
        int i11 = this.f91863X;
        if (i11 == 1) {
            String str = string + getString(C24133R.string.message_contacts_bscl);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(userFlowerData == null ? 0L : userFlowerData.getMySpecialsSubCount());
            string = sb2.toString();
        } else if (i11 == 2) {
            String str2 = string + getString(C24133R.string.message_contacts);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str2);
            sb3.append(userFlowerData != null ? userFlowerData.getPv() : 0);
            string = sb3.toString();
        } else if (i11 == 3) {
            String str3 = string + getString(C24133R.string.message_contacts_bjs);
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str3);
            sb4.append(userFlowerData != null ? userFlowerData.getNote_topic_count() : 0);
            string = sb4.toString();
        } else if (i11 == 4) {
            String str4 = string + getString(C24133R.string.message_contacts_scs);
            StringBuilder sb5 = new StringBuilder();
            sb5.append(str4);
            sb5.append(userFlowerData != null ? userFlowerData.getSubCount() : 0);
            string = sb5.toString();
        } else if (i11 == 5) {
            String str5 = string + getString(C24133R.string.message_contacts_ydsc);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str5);
            sb6.append(userFlowerData == null ? 0 : m99282Xb(userFlowerData.getReadDuration()));
            string = sb6.toString();
        }
        personInfo.setShowDesc(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ed */
    public void m99299ed(View v11) {
        C24536h c24536h = new C24536h(this.f91863X);
        c24536h.m100333e(new C24314m0());
        int[] iArr = new int[2];
        v11.getLocationInWindow(iArr);
        PopupWindow popupWindowM100332d = c24536h.m100332d(this.f91875b0, C6515e.m23596a(requireActivity()).getHeight() - (iArr[1] + v11.getHeight()));
        popupWindowM100332d.setOnDismissListener(new C24316n0());
        int[] iArrM100331c = c24536h.m100331c(v11, popupWindowM100332d.getContentView());
        int i11 = iArrM100331c[0] - 20;
        iArrM100331c[0] = i11;
        popupWindowM100332d.showAtLocation(v11, 8388659, i11, iArrM100331c[1]);
        m99416rd(true);
        C6778g.m24682d().m24684b(popupWindowM100332d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hd */
    public void m99307hd(int sortItem) {
        this.f91863X = sortItem;
        m99411nd();
        List<ContactsDepartmentInfo> list = this.f91866Y;
        if (list == null || list.isEmpty()) {
            this.f91883e.smoothScrollToPosition(0);
        } else {
            this.f91883e.setSelectedGroup(1);
        }
    }

    /* renamed from: j9 */
    public static /* synthetic */ int m99310j9(ContactsDepartmentInfo contactsDepartmentInfo, ContactsDepartmentInfo contactsDepartmentInfo2) {
        if (contactsDepartmentInfo == null || contactsDepartmentInfo2 == null) {
            return 0;
        }
        return contactsDepartmentInfo.getFullpinyin().compareTo(contactsDepartmentInfo2.getFullpinyin());
    }

    /* renamed from: jc */
    private void m99313jc(ContactPersonInfo personInfo) throws ConcurrentModificationException {
        ArrayList arrayList = new ArrayList(this.f91860W);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            FriendFlowerData friendFlowerData = (FriendFlowerData) arrayList.get(i11);
            if (friendFlowerData != null && !TextUtils.isEmpty(friendFlowerData.getPuid()) && TextUtils.equals(friendFlowerData.getPuid(), personInfo.getPuid())) {
                personInfo.setUserFlowerData(friendFlowerData.getCount());
                return;
            }
        }
    }

    /* renamed from: kc */
    private void m99317kc(View view) {
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C24133R.id.vg_no_list_tip);
        this.f91836L = viewGroup;
        viewGroup.setVisibility(8);
        this.f91838M = view.findViewById(C24133R.id.view_arrow);
        TextView textView = (TextView) view.findViewById(C24133R.id.tv_no_data_tip);
        this.f91853T = textView;
        textView.setVisibility(8);
        this.f91886f = (CheckBox) view.findViewById(C24133R.id.btnAllSel);
        ContactsPersonList contactsPersonList = (ContactsPersonList) view.findViewById(C24133R.id.listView);
        this.f91883e = contactsPersonList;
        contactsPersonList.setCacheColorHint(0);
        this.f91889g = view.findViewById(C24133R.id.pbWait);
        this.f91892h = view.findViewById(C24133R.id.view_updating_contact);
        this.f91895i = (ProgressBar) view.findViewById(C25727R.id.spin_kit);
        this.f91898j = (ImageView) view.findViewById(C24133R.id.ivLoad);
        this.f91865X1 = (LetterBar) view.findViewById(C24133R.id.vg_letter_bar);
        if (!m99321lc()) {
            this.f91883e.setLetterBar(this.f91865X1);
        }
        this.f91898j.setOnClickListener(this);
        this.f91889g.setVisibility(8);
        this.f91898j.setVisibility(8);
        Button button = (Button) view.findViewById(C24133R.id.btnLeft);
        this.f91842O = button;
        button.setContentDescription("返回");
        this.f91847Q = (Button) view.findViewById(C24133R.id.btnRight);
        TextView textView2 = (TextView) view.findViewById(C24133R.id.tvTitle);
        this.f91844P = textView2;
        textView2.setContentDescription("通讯录");
        this.f91849R = view.findViewById(C24133R.id.f152696top);
        View viewFindViewById = view.findViewById(C24133R.id.dept_change_view);
        this.f91851S = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        ActivityResultCaller parentFragment = getParentFragment();
        if (parentFragment != null && (parentFragment instanceof InterfaceC40501a)) {
            this.f91847Q = ((InterfaceC40501a) parentFragment).mo32135d9();
            this.f91849R.setVisibility(8);
        }
        this.f91844P.setVisibility(0);
        m99401gc();
        mo98993bc(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lc */
    public boolean m99321lc() {
        return this.f91837L1 == ChooseContactsPersonnelActivity.f91771b;
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m99323m9(ContactPersonFragment contactPersonFragment) {
        ContactsDepartmentInfo contactsDepartmentInfo = contactPersonFragment.f91901k;
        if (contactsDepartmentInfo != null) {
            contactPersonFragment.f91888f2 = contactPersonFragment.f91805B.m139902m0(contactsDepartmentInfo.getId(), 1, contactPersonFragment.f91901k.getFid());
            contactPersonFragment.f91891g2 = contactPersonFragment.f91929t1.m139977p(contactPersonFragment.f91901k.getId());
            C6335d.m22919d().m23008u().mo22909i(f91772L2, "end=getUnitsDepartmentPersonInfoData = " + contactPersonFragment.f91888f2.size() + "," + contactPersonFragment.f91901k.getFid());
        }
        contactPersonFragment.f91906l2.sendEmptyMessage(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ob */
    public void m99328ob(List<ContactPersonInfo> list) {
        List<ContactsDepartmentInfo> list2;
        this.f91921q2.addAll(list);
        Iterator<ContactPersonInfo> it = list.iterator();
        while (true) {
            boolean z11 = true;
            if (!it.hasNext()) {
                break;
            }
            ContactPersonInfo next = it.next();
            Iterator<ContactPersonInfo> it2 = this.f91924r2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z11 = false;
                    break;
                }
                ContactPersonInfo next2 = it2.next();
                if (!TextUtils.isEmpty(next2.getUid())) {
                    if (next.getUid().equals(next2.getUid())) {
                        break;
                    }
                } else {
                    if (next.getPuid().equals(next2.getPuid())) {
                        break;
                    }
                }
            }
            next.setType(11);
            if (!z11) {
                this.f91924r2.add(next);
            }
        }
        ArrayList<ContactPersonInfo> arrayList = this.f91924r2;
        if ((arrayList == null || arrayList.size() <= 0) && ((list2 = this.f91866Y) == null || list2.size() <= 0)) {
            this.f91883e.setVisibility(8);
            m99368Gc();
            return;
        }
        this.f91883e.setVisibility(0);
        this.f91836L.setVisibility(8);
        for (ContactPersonInfo contactPersonInfo : arrayList) {
            int cata = contactPersonInfo.getCata();
            contactPersonInfo.setCanDel(cata == 2 || cata == 6);
        }
        if (this.f91827I) {
            m99333qc(arrayList);
        }
        if (!this.f91907m) {
            this.f91872a0.m98435n(arrayList, new C24333w());
        }
        mo98914Pc(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uc */
    public void m99344uc() {
        ArrayList arrayList = new ArrayList();
        C40496a.m164886b().mo31222a(new C24331v(arrayList)).mo31205b(new C24329u(arrayList));
    }

    /* renamed from: vc */
    private void m99347vc() {
        if (TextUtils.isEmpty(this.f91904l)) {
            return;
        }
        this.f91889g.setVisibility(8);
        ContactsPersonList contactsPersonList = this.f91883e;
        if (contactsPersonList != null) {
            contactsPersonList.m107113g();
        }
        if (this.f91827I && !getArguments().getBoolean("alreadyLoadFriend", false)) {
            getArguments().putBoolean("alreadyLoadFriend", true);
        }
        List[] listArr = {null};
        boolean z11 = this.f91821G != C10883e.f36889x;
        InterfaceC40497b interfaceC40497b = this.f91828I1;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f91828I1.cancel();
        }
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new C24321q(z11, listArr));
        this.f91828I1 = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31204a(this, new C24323r(listArr, z11));
    }

    @Override // com.chaoxing.study.contacts.manager.InterfaceC24187f
    /* renamed from: A3 */
    public void mo98500A3() {
        this.f91875b0.runOnUiThread(new RunnableC24324r0());
    }

    /* renamed from: Ab */
    public final void m99357Ab(final ContactsDepartmentInfo departmentInfo) {
        this.f91908m1.destroyLoader(21);
        this.f91889g.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87151m0(departmentInfo.getId(), departmentInfo.getName()));
        this.f91908m1.initLoader(21, bundle, new C24297e1(departmentInfo));
    }

    /* renamed from: Bb */
    public final void m99359Bb(ContactsDepartmentInfo departmentInfo) {
        if (departmentInfo != null) {
            this.f91883e.m107203C();
            if (departmentInfo.getUsercount() > 20) {
                m99398ad(departmentInfo);
            } else {
                m99360Bc(departmentInfo, "");
            }
        }
    }

    /* renamed from: Bc */
    public final void m99360Bc(ContactsDepartmentInfo departmentInfo, String password) {
        Bundle bundle = new Bundle();
        if (getArguments() != null) {
            bundle.putAll(getArguments());
        }
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        selPersonInfo.list_dept.add((SelPersonInfo.ArrayListObj<ContactsDepartmentInfo>) departmentInfo);
        bundle.putParcelable(C33665n.f128666z, selPersonInfo);
        bundle.putString(C14164z.f48667f, departmentInfo.getName());
        bundle.putInt("chatCreateFrom", 3);
        bundle.putString("password", password);
        C40307a.m163710d().mo63251l(getContext(), bundle);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: C3 */
    public void mo99083C3(final ContactPersonInfo personInfo) {
        new CustomerDialog(this.f91875b0).m24858C(this.f91875b0.getResources().getString(C24133R.string.pcenter_contents_delete_hint4)).m24864I(this.f91875b0.getResources().getString(R.string.cancel), null).m24869N(this.f91875b0.getResources().getString(C24133R.string.pcenter_contents_button_hint2), new DialogInterfaceOnClickListenerC24293d0(personInfo)).show();
    }

    /* renamed from: Cc */
    public final void m99362Cc() {
        if (this.f91901k == null) {
            return;
        }
        this.f91889g.setVisibility(0);
        this.f91819F1.m100204p(this.f91901k.getId() + "").observe(getViewLifecycleOwner(), new C24312l0());
    }

    /* renamed from: Db */
    public final boolean m99363Db() {
        return this.f91902k1 == 1 || this.f91899j1 || this.f91905l1;
    }

    /* renamed from: Dc */
    public boolean m99364Dc(ContactsDepartmentInfo departmentInfo, DeptItemView deptItemView) {
        String str;
        Map<String, List<ContactsDepartmentInfo>> map;
        ArrayList<ContactsDepartmentInfo> arrayList;
        if (C33147g.m134601b(500L) || TextUtils.equals(departmentInfo.getFid(), "-1000")) {
            return false;
        }
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "openTeamDept Cm=" + this.f91907m);
        if (this.f91907m) {
            if (this.f91870Z0 == 1 && (arrayList = this.f91919q) != null && arrayList.size() > 0) {
                Iterator<ContactsDepartmentInfo> it = this.f91919q.iterator();
                while (it.hasNext()) {
                    if (departmentInfo.getId().equals(it.next().getId())) {
                        return false;
                    }
                }
            }
            if (!deptItemView.m100244b()) {
                Bundle bundle = new Bundle();
                if (getArguments() != null) {
                    bundle.putAll(getArguments());
                }
                bundle.remove("kw");
                bundle.putParcelableArrayList("selectedItems", this.f91913o);
                C38006a.m156581c(f91794h3);
                bundle.putParcelable("dept", departmentInfo);
                bundle.putInt(C35193g.f132912m, departmentInfo.getUsercount());
                bundle.putBoolean("classChat", this.f91899j1);
                bundle.putBoolean("showDeptList", true);
                bundle.putBoolean("showSearchHeader", true);
                if (this.f91811C2 && (map = this.f91826H2) != null && map.size() > 0) {
                    bundle.putString(f91782V2, DataHolder.m31235r(this.f91875b0, Map.class).m31238j(false).m31239k(this.f91826H2).m31237g());
                }
                if (this.f91811C2 || this.f91882d2) {
                    bundle.putBoolean("typeIsUnit_child_bool", true);
                }
                if (this.f91867Y0 == 5) {
                    List<ContactsDepartmentInfo> listM139823s = this.f91802A.m139823s(departmentInfo.getId());
                    if (listM139823s == null || listM139823s.size() != 0) {
                        C8107h.m31048c(this.f91875b0, ContactPersonFragment.class, bundle, 2);
                    } else {
                        m99371Ic(deptItemView, deptItemView.m100244b());
                    }
                } else {
                    C8107h.m31048c(this.f91875b0, ContactPersonFragment.class, bundle, 2);
                    C24204b.m98723j();
                }
            } else if ("contrast".equals(this.f91813D1)) {
                m99425yb(departmentInfo, deptItemView);
            } else {
                m99371Ic(deptItemView, deptItemView.m100244b());
            }
        } else {
            Bundle bundle2 = new Bundle();
            if (getArguments() != null) {
                bundle2.putAll(getArguments());
            }
            if (this.f91821G != C10883e.f36889x) {
                bundle2.putBoolean("deptMenu", true);
            }
            bundle2.putParcelable("dept", departmentInfo);
            bundle2.putInt(C35193g.f132912m, departmentInfo.getUsercount());
            bundle2.putString("fid_mu", departmentInfo.getFid());
            if (TextUtils.isEmpty(this.f91894h2)) {
                str = departmentInfo.getName() + "\\";
            } else {
                str = this.f91894h2 + "\\" + departmentInfo.getName() + "\\";
            }
            bundle2.putString("fullName", str.substring(0, str.length() - 1));
            bundle2.putBoolean("showDeptList", true);
            bundle2.putBoolean("showSearchHeader", true);
            C8107h.m31048c(this.f91875b0, ContactPersonFragment.class, bundle2, 2);
        }
        return true;
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: E5 */
    public void mo99086E5(List<ContactsDepartmentInfo> departmentInfoLists) {
        ArrayList arrayList = new ArrayList();
        if (departmentInfoLists != null) {
            Iterator<ContactsDepartmentInfo> it = departmentInfoLists.iterator();
            while (it.hasNext()) {
                arrayList.add((ContactsDepartmentInfo) C22765e0.m91329a(it.next()));
            }
        }
        SortTeamsData sortTeamsData = new SortTeamsData();
        sortTeamsData.addAll(arrayList);
        DataHolder dataHolderM31238j = DataHolder.m31235r(this, SortTeamsData.class).m31239k(sortTeamsData).m31238j(true);
        Intent intent = new Intent(this.f91875b0, (Class<?>) ContactTeamBatchEditActivity.class);
        intent.putExtra(f91790d3, dataHolderM31238j.m31237g());
        startActivityForResult(intent, f91789c3);
        this.f91883e.m107203C();
    }

    /* renamed from: Eb */
    public void m99365Eb(final ContactsDepartmentInfo departmentInfo) {
        this.f91883e.m107203C();
        this.f91889g.setVisibility(0);
        this.f91898j.setVisibility(8);
        LiveData<TMsg<String>> liveDataM100189a = this.f91819F1.m100189a(departmentInfo.getId());
        this.f91822G1 = liveDataM100189a;
        liveDataM100189a.observe(getViewLifecycleOwner(), new C24299f0(departmentInfo));
    }

    /* renamed from: Fb */
    public void m99366Fb(final ContactPersonInfo personInfo) {
        this.f91883e.m107203C();
        this.f91889g.setVisibility(0);
        this.f91898j.setVisibility(8);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(personInfo.getPuid());
        HashMap map = new HashMap();
        map.put("userids", jSONArray.toString());
        ContactAllViewModel contactAllViewModel = this.f91819F1;
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
        LiveData<TMsg<String>> liveDataM100190b = contactAllViewModel.m100190b(contactsDepartmentInfo != null ? contactsDepartmentInfo.getId() : "", map);
        this.f91822G1 = liveDataM100190b;
        liveDataM100190b.observe(getViewLifecycleOwner(), new C24306i0(personInfo));
    }

    /* renamed from: Gb */
    public InterfaceC26057a m99367Gb() {
        return new C24337y();
    }

    /* renamed from: Gc */
    public final void m99368Gc() {
        this.f91836L.setVisibility(0);
        this.f91853T.setVisibility(0);
        this.f91838M.setVisibility(8);
        this.f91853T.setText(mo98915Vb(C25727R.string.common_no_search_result));
    }

    /* renamed from: Jb */
    public void m99372Jb(final ContactsDepartmentInfo departmentInfo) {
        this.f91883e.m107203C();
        this.f91889g.setVisibility(0);
        this.f91898j.setVisibility(8);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(AccountManager.m97946E().m97969F().getPuid());
        HashMap map = new HashMap();
        map.put("userids", jSONArray.toString());
        LiveData<TMsg<String>> liveDataM100190b = this.f91819F1.m100190b(departmentInfo.getId(), map);
        this.f91822G1 = liveDataM100190b;
        liveDataM100190b.observe(getViewLifecycleOwner(), new C24304h0(departmentInfo));
    }

    /* renamed from: Jc */
    public void m99373Jc(final ContactPersonInfo personInfo) {
        this.f91883e.m107203C();
        this.f91889g.setVisibility(0);
        this.f91898j.setVisibility(8);
        LiveData<TMsg<String>> liveDataM100205q = this.f91819F1.m100205q(personInfo.getUid(), personInfo.getPhone(), personInfo.getEmail());
        this.f91822G1 = liveDataM100205q;
        liveDataM100205q.observe(getViewLifecycleOwner(), new C24308j0());
    }

    /* renamed from: Kb */
    public final void m99374Kb(StringBuilder stb_uids, List<String> personsDeptsInfoList) {
        if (personsDeptsInfoList != null && personsDeptsInfoList.size() > 0) {
            for (int i11 = 0; i11 < personsDeptsInfoList.size(); i11++) {
                stb_uids.append(personsDeptsInfoList.get(i11) + ",");
            }
        }
        if (TextUtils.isEmpty(stb_uids.toString()) || !stb_uids.substring(stb_uids.length() - 1, stb_uids.length()).equals(",")) {
            return;
        }
        stb_uids.deleteCharAt(stb_uids.length() - 1);
    }

    /* renamed from: Kc */
    public final void m99375Kc(boolean visible) {
        Button button = this.f91847Q;
        if (button == null) {
            return;
        }
        if (visible) {
            button.setVisibility(0);
        } else {
            button.setVisibility(8);
        }
    }

    /* renamed from: Mb */
    public final void m99377Mb() {
        if (C24169d.m98313e0(this.f91864X0) || this.f91882d2) {
            m99379Nb();
            return;
        }
        this.f91804A2 = 0;
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
        if (contactsDepartmentInfo == null) {
            C6335d.m22919d().m23008u().mo22911w(f91772L2, "getDeptNetworkData dept ,,,empty");
            return;
        }
        if (contactsDepartmentInfo.getHideUser() == 1) {
            m99358Ac(new ArrayList());
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "getDeptNetworkData...");
        this.f91889g.setVisibility(0);
        this.f91895i.setVisibility(8);
        this.f91898j.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        C40496a.m164886b().mo31222a(new C24292d(arrayList, new String[1])).mo31205b(new C24289c(arrayList));
    }

    /* renamed from: Mc */
    public final void m99378Mc() {
        if (this.f91863X == 0) {
            if (TextUtils.isEmpty(this.f91911n1)) {
                ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
                if (contactsDepartmentInfo != null) {
                    this.f91844P.setText(contactsDepartmentInfo.getName());
                }
            } else {
                this.f91844P.setText(this.f91911n1);
                this.f91894h2 = this.f91911n1;
            }
            if (this.f91920q1) {
                return;
            }
            m99391Wc();
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: N7 */
    public void mo99092N7(ContactsDepartmentInfo departmentInfo) {
        this.f91883e.m107203C();
        Bundle bundle = new Bundle();
        if (getArguments() != null) {
            bundle.putAll(getArguments());
        }
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        selPersonInfo.list_dept.add((SelPersonInfo.ArrayListObj<ContactsDepartmentInfo>) departmentInfo);
        bundle.putParcelable(C33665n.f128666z, selPersonInfo);
        bundle.putString(C14164z.f48667f, departmentInfo.getName());
        bundle.putInt("chatCreateFrom", 2);
        C40307a.m163710d().mo63251l(getContext(), bundle);
    }

    /* renamed from: Qb */
    public final String m99381Qb() throws SQLException {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(this.f91932u1) && !TextUtils.isEmpty(this.f91864X0)) {
            List<PersonsDeptsInfo> listM139979r = this.f91929t1.m139979r(this.f91932u1, this.f91864X0);
            if (listM139979r != null && listM139979r.size() > 0) {
                for (int i11 = 0; i11 < listM139979r.size(); i11++) {
                    sb2.append(listM139979r.get(i11).getUid() + ",");
                }
            }
            if (!TextUtils.isEmpty(sb2.toString()) && sb2.substring(sb2.length() - 1, sb2.length()).equals(",")) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
        }
        return sb2.toString();
    }

    /* renamed from: Rc */
    public void m99384Rc(List<ContactPersonGroup> list, List<ContactPersonInfo> listPersonInfo) {
        List<ContactsDepartmentInfo> list2;
        if (this.f91866Y != null) {
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("setListPersonGroupData start...");
            sb2.append(listPersonInfo == null);
            sb2.append(",dept=");
            sb2.append(this.f91866Y.size());
            abstractC6346oM23008u.mo22909i(f91772L2, sb2.toString());
            if (this.f91821G != C10883e.f36889x) {
                if (this.f91804A2 > 0) {
                    this.f91804A2 = 0;
                }
                Iterator<ContactsDepartmentInfo> it = this.f91866Y.iterator();
                while (it.hasNext()) {
                    this.f91804A2 += it.next().getUsercount();
                }
            }
            if (this.f91866Y.size() > 0 && (this.f91867Y0 == 5 || this.f91918p2 == 20)) {
                this.f91915o2 = true;
                for (int i11 = 0; i11 < this.f91866Y.size(); i11++) {
                    List<ContactsDepartmentInfo> listM139823s = this.f91802A.m139823s(this.f91866Y.get(i11).getId());
                    this.f91945y2 = listM139823s;
                    if (listM139823s == null || listM139823s.size() != 0) {
                        this.f91948z2.put(Integer.valueOf(i11), 3);
                    } else {
                        this.f91948z2.put(Integer.valueOf(i11), 1);
                    }
                }
                Map<Integer, Integer> map = this.f91948z2;
                if (map != null && this.f91867Y0 == 5) {
                    this.f91857V.m100152w(map);
                }
            }
        }
        this.f91857V.m100113H(this.f91866Y);
        if (list == null) {
            List<ContactsDepartmentInfo> list3 = this.f91866Y;
            if (list3 != null && !list3.isEmpty() && this.f91905l1) {
                m99388Uc(true);
            }
            C6335d.m22919d().m23008u().mo22909i(f91772L2, "setListPersonGroupData..list..return..");
            return;
        }
        AbstractC6346o abstractC6346oM23008u2 = C6335d.m22919d().m23008u();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("setListPersonGroupData s.=");
        sb3.append(this.f91863X);
        sb3.append(",de=");
        sb3.append(this.f91866Y == null);
        sb3.append(",list=");
        sb3.append(list.size());
        abstractC6346oM23008u2.mo22909i(f91772L2, sb3.toString());
        if (this.f91863X == 0) {
            m99380Nc(true);
            m99302fc(listPersonInfo);
            this.f91883e.setList_group(list);
            this.f91883e.m100227J();
        } else {
            m99380Nc(false);
            m99302fc(listPersonInfo);
            this.f91883e.setList_group(list);
            this.f91883e.m100227J();
            if (this.f91824H == 2) {
                this.f91883e.m107061t();
            } else {
                this.f91883e.m107062u(true, null);
            }
        }
        if (!(list.isEmpty() && ((list2 = this.f91866Y) == null || list2.isEmpty())) && this.f91905l1) {
            m99388Uc(true);
        }
    }

    /* renamed from: Sc */
    public final void m99385Sc(List<ContactPersonInfo> list_person) {
        List<ContactsDepartmentInfo> list;
        if ((list_person == null || list_person.size() <= 0) && ((list = this.f91866Y) == null || list.size() <= 0)) {
            this.f91883e.setVisibility(8);
            m99368Gc();
        } else {
            this.f91883e.setVisibility(0);
            this.f91836L.setVisibility(8);
            for (ContactPersonInfo contactPersonInfo : list_person) {
                int cata = contactPersonInfo.getCata();
                contactPersonInfo.setCanDel(cata == 2 || cata == 6);
            }
            if (this.f91827I) {
                m99333qc(list_person);
            }
            mo98914Pc(list_person);
        }
        C24493t c24493t = this.f91857V;
        if (c24493t != null) {
            c24493t.notifyDataSetChanged();
        }
    }

    /* renamed from: Tb */
    public final void m99386Tb(List<ContactPersonInfo> obj) {
        this.f91883e.m107113g();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (obj != null && !obj.isEmpty()) {
            String str = this.f91901k.getCreatorid() + "";
            String dxfid = AccountManager.m97946E().m97969F().getDxfid();
            if (TextUtils.isEmpty(dxfid)) {
                dxfid = "-2";
            }
            for (ContactPersonInfo contactPersonInfo : obj) {
                arrayList2.add(contactPersonInfo);
                if (str.equals(contactPersonInfo.getUid())) {
                    contactPersonInfo.setShowType(3);
                    ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
                    if (contactsDepartmentInfo != null && contactsDepartmentInfo.getCustom() == 1) {
                        this.f91857V.m100122Q(contactPersonInfo);
                        this.f91834K1 = contactPersonInfo;
                        this.f91936v2 = contactPersonInfo.getDept();
                    }
                } else {
                    if (this.f91815E) {
                        contactPersonInfo.setCanDel(true);
                        if (!dxfid.equals(contactPersonInfo.getDxfid())) {
                            contactPersonInfo.setShowType(2);
                        }
                    }
                    arrayList.add(contactPersonInfo);
                }
            }
            if (this.f91821G != C10883e.f36889x) {
                m99375Kc(true);
            }
        }
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getSelfCacheData obj=");
        sb2.append(obj == null);
        sb2.append(",lison=");
        sb2.append(arrayList.size());
        abstractC6346oM23008u.mo22909i(f91772L2, sb2.toString());
        mo98914Pc(arrayList);
        this.f91808C = true;
        if (this.f91857V.getGroupCount() == 0) {
            m99388Uc(false);
            mo98916bd(true);
            this.f91853T.setVisibility(0);
            if (this.f91815E) {
                this.f91838M.setVisibility(8);
            } else {
                this.f91838M.setVisibility(8);
            }
        } else {
            if (this.f91905l1) {
                m99388Uc(true);
            } else {
                m99388Uc(this.f91899j1);
            }
            mo98916bd(false);
        }
        this.f91889g.setVisibility(8);
        if (arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i11 = this.f91903k2;
            if (i11 > 0) {
                size += i11;
            }
            m99392Xc(size);
            C6335d.m22919d().m23008u().mo22909i(f91772L2, "getSelfCacheData uc=" + this.f91914o1 + ",uCount=" + size);
            if (this.f91914o1 != size) {
                this.f91906l2.postDelayed(new Runnable() { // from class: com.chaoxing.study.contacts.ui.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f92947a.f91883e.m107114h();
                    }
                }, 350L);
            }
        }
    }

    /* renamed from: Uc */
    public final void m99388Uc(boolean visible) {
        if (this.f91886f == null) {
            return;
        }
        if (m99321lc()) {
            if (this.f91841N1 == 1 && this.f91907m) {
                this.f91886f.setVisibility(0);
                return;
            } else {
                this.f91886f.setVisibility(8);
                return;
            }
        }
        if (visible && this.f91857V.m100141k()) {
            this.f91886f.setVisibility(m99363Db() ? 0 : 8);
        } else {
            this.f91886f.setVisibility(8);
        }
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f91878c0 = listener;
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: V7 */
    public void mo99097V7(final ContactPersonInfo personInfo) {
        new CustomerDialog(this.f91875b0).m24858C(personInfo.getShowName() + "还没有使用超星客户端\n快邀请你的小伙伴吧").m24864I(EditorForHtmlFragment.f41743O1, null).m24869N("发送", new DialogInterfaceOnClickListenerC24286b(personInfo)).show();
    }

    /* renamed from: Vc */
    public void m99389Vc() {
        if (TextUtils.isEmpty(this.f91839M1)) {
            this.f91839M1 = TextUtils.isEmpty(this.f91901k.getServiceId()) ? "" : this.f91901k.getServiceId();
        }
    }

    /* renamed from: Wb */
    public final List<ContactPersonInfo> m99390Wb(List<ContactPersonInfo> personInfoList) {
        ArrayList arrayList = new ArrayList();
        if (personInfoList != null && !personInfoList.isEmpty()) {
            List<ContactPersonInfo> listM98509h = C24190i.m98503i(this.f91875b0).m98509h(this.f91805B.m139892h0(this.f91904l));
            Iterator<ContactPersonInfo> it = personInfoList.iterator();
            while (it.hasNext()) {
                String puid = it.next().getPuid();
                if (listM98509h != null && !listM98509h.isEmpty()) {
                    for (ContactPersonInfo contactPersonInfo : listM98509h) {
                        if (TextUtils.equals(puid, contactPersonInfo.getPuid())) {
                            arrayList.add(contactPersonInfo);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: Wc */
    public final void m99391Wc() {
        this.f91844P.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC24303h());
    }

    /* renamed from: Xc */
    public final void m99392Xc(int mSize) {
        if (this.f91863X == 0) {
            if (TextUtils.isEmpty(this.f91911n1)) {
                this.f91844P.setText(this.f91901k.getName() + "(" + mSize + ")");
            } else {
                this.f91844P.setText(this.f91911n1 + "(" + mSize + ")");
                this.f91894h2 = this.f91911n1;
            }
            if (this.f91920q1) {
                return;
            }
            m99391Wc();
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: Y5 */
    public void mo99102Y5(ContactsDepartmentInfo departmentInfo) {
        this.f91883e.m107203C();
        if (departmentInfo != null) {
            if (this.f91821G == C10883e.f36889x) {
                m99357Ab(departmentInfo);
                return;
            }
            if (departmentInfo.getDeptConfig() == null) {
                Bundle bundle = new Bundle();
                bundle.putString("deptId", departmentInfo.getId());
                C40307a.m163717k().mo63315d(this.f91875b0, bundle);
                return;
            }
            String circleid = departmentInfo.getDeptConfig().getCircleid();
            if (!TextUtils.isEmpty(circleid)) {
                new Group().setId(circleid);
                C40307a.m163717k().mo63313b(this.f91875b0, circleid, "", "");
            } else {
                Bundle bundle2 = new Bundle();
                bundle2.putString("deptId", departmentInfo.getId());
                C40307a.m163717k().mo63315d(this.f91875b0, bundle2);
            }
        }
    }

    /* renamed from: Yc */
    public final void m99394Yc(int mSize) {
        if (TextUtils.isEmpty(this.f91911n1)) {
            this.f91844P.setText(this.f91901k.getName() + "(" + mSize + ")");
        } else {
            this.f91844P.setText(this.f91911n1 + "(" + mSize + ")");
            this.f91894h2 = this.f91911n1;
        }
        this.f91844P.setTextSize(1, this.f91900j2);
    }

    /* renamed from: Zb */
    public final List<ContactsDepartmentInfo> m99395Zb(String pid) {
        List<ContactsDepartmentInfo> list = this.f91826H2.get(pid);
        return list == null ? new ArrayList() : list;
    }

    /* renamed from: Zc */
    public final void m99396Zc(View v11) {
        new C3185a().m5473g(Arrays.asList(this.f91815E ? new String[]{getString(C24133R.string.myfriend_addmember), getString(C24133R.string.pcenter_notes_group_topic_groupchat), getString(C25727R.string.inviteCode_title)} : new String[]{getString(C25727R.string.inviteCode_title)})).m5471e(getResources().getDrawable(C8096R.mipmap.cl_toolbar_menu_background_r20dp)).m5475i(new C24310k0()).m5479m(this.f91847Q, -C33961g.m137143a(getContext(), 4.0f), -C33961g.m137143a(getContext(), -2.0f), 8388693);
    }

    /* renamed from: ad */
    public final void m99398ad(ContactsDepartmentInfo departmentInfo) {
        CreateChatGroupTipsDialog createChatGroupTipsDialog = new CreateChatGroupTipsDialog(this.f91875b0);
        createChatGroupTipsDialog.setCancelable(false);
        createChatGroupTipsDialog.m100232f(new C24296e0(departmentInfo));
        if (createChatGroupTipsDialog.isShowing()) {
            return;
        }
        createChatGroupTipsDialog.show();
    }

    /* renamed from: bd */
    public void mo98916bd(boolean isShow) {
        this.f91836L.setVisibility(isShow ? 0 : 8);
    }

    /* renamed from: cd */
    public void mo98953cd(List<ContactsDepartmentInfo> list_depts) {
        View view = this.f91889g;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: id */
    public final void m99404id(boolean asc) {
        List<ContactsDepartmentInfo> list = this.f91866Y;
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            if (asc) {
                Collections.sort(this.f91866Y, new Comparator() { // from class: com.chaoxing.study.contacts.ui.k
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ((ContactsDepartmentInfo) obj).getCategory().compareTo(((ContactsDepartmentInfo) obj2).getCategory());
                    }
                });
            } else {
                Collections.sort(this.f91866Y, new Comparator() { // from class: com.chaoxing.study.contacts.ui.l
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ((ContactsDepartmentInfo) obj2).getCategory().compareTo(((ContactsDepartmentInfo) obj).getCategory());
                    }
                });
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f91772L2, "sortDeptsByCategory ex=" + e11);
        }
    }

    /* renamed from: jd */
    public final void m99405jd() {
        if (C33960f.m137131g(this.f91866Y)) {
            return;
        }
        try {
            Collections.sort(this.f91866Y, ContactTeamBatchEditActivity.f92042h);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f91772L2, "sortDeptsBySort ex=" + e11);
        }
    }

    /* renamed from: kd */
    public final void m99406kd(List<ContactPersonInfo> list, boolean isSort) {
        for (PersonsDeptsInfo personsDeptsInfo : this.f91891g2) {
            Iterator<ContactPersonInfo> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    ContactPersonInfo next = it.next();
                    if (!TextUtils.isEmpty(personsDeptsInfo.getUid()) && personsDeptsInfo.getUid().equals(next.getUid())) {
                        next.setCategory(personsDeptsInfo.getCategory());
                        break;
                    }
                }
            }
        }
        boolean z11 = false;
        this.f91942x2 = false;
        Collections.sort(list, new C24326s0());
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "sortPersonListByCategory=" + this.f91942x2 + ",list=" + list.size() + ",tempDeptsInfoList=" + this.f91891g2.size() + ",isSort=" + isSort);
        C24178k c24178kM98396b = C24178k.m98396b();
        if (isSort && !this.f91942x2) {
            z11 = true;
        }
        m99384Rc(c24178kM98396b.m98397a(list, z11), list);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: l3 */
    public void mo99112l3(ContactsDepartmentInfo departmentInfo) {
        Intent intent = new Intent(this.f91875b0, (Class<?>) BuildNewDeptActivity.class);
        intent.putExtra("dept", departmentInfo);
        startActivity(intent);
        this.f91883e.m107203C();
    }

    /* renamed from: mb */
    public void mo98918mb() {
        if (this.f91880c2) {
            this.f91883e.m107107a();
        }
    }

    /* renamed from: mc */
    public final boolean m99407mc(ContactPersonInfo personInfo) {
        return this.f91862W1 == 1 && TextUtils.equals(AccountManager.m97946E().m97969F().getPuid(), personInfo.getPuid());
    }

    /* renamed from: nb */
    public void m99409nb() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
        if (contactsDepartmentInfo != null) {
            bundle.putString("pid", contactsDepartmentInfo.getId());
        }
        bundle.putString("from", "addGroupMember");
        bundle.putInt(C10883e.f36843a, C10883e.f36863k);
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(f91798l3);
        C8107h.m31046a(getContext(), AllContactNewFragment2.class, bundle);
    }

    /* renamed from: nc */
    public boolean m99410nc() {
        return this.f91940x == 2;
    }

    /* renamed from: nd */
    public void m99411nd() {
        mo98914Pc(this.f91883e.getList_person());
    }

    /* renamed from: o9 */
    public final void m99412o9(PersonItemView personItemView, ContactPersonInfo personInfo) {
        if (this.f91881d1 != 0) {
            personItemView.m100290b();
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null || !"addGroupMember".equals(arguments.getString("from"))) {
            personItemView.m100290b();
        } else {
            C33140i.m134546m(getContext()).m134550k(personInfo.getPuid(), new C24283a(personInfo, personItemView));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f91872a0.m98438q();
        C24190i.m98503i(this.f91875b0).m98511k(this);
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void onUpdateContactEvent(UpdateContactEvent event) {
        if (event != null) {
            String fid = event.getFid();
            C6335d.m22919d().m23008u().mo22909i(f91772L2, "onUpdateContactEvent f=" + fid + ";" + this.f91864X0);
            if (TextUtils.equals(fid, this.f91864X0)) {
                this.f91883e.m107113g();
            }
        }
    }

    /* renamed from: pd */
    public void mo99003pd() {
        ArrayList<ContactPersonInfo> arrayList = this.f91913o;
        if (arrayList == null) {
            return;
        }
        Iterator<ContactPersonInfo> it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (!TextUtils.isEmpty(next.getPuid()) || !TextUtils.isEmpty(next.getUid())) {
                i11++;
            }
        }
        if (this.f91907m) {
            Button button = this.f91840N;
            if (button != null) {
                mo99004tb(this.f91916p, i11, button);
            }
            C24493t c24493t = this.f91857V;
            if (c24493t == null || c24493t.m100138g() == null || this.f91857V.m100138g().size() <= 0) {
                return;
            }
            m99273Tc(!this.f91857V.m100146q(true));
        }
    }

    /* renamed from: qb */
    public void m99415qb() {
        Intent intent = new Intent(this.f91875b0, (Class<?>) BuildNewDeptActivity.class);
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
        if (contactsDepartmentInfo != null) {
            intent.putExtra("pid", contactsDepartmentInfo.getId());
        }
        int i11 = this.f91824H;
        if (i11 == 2) {
            intent.putExtra("newTeamDept", i11);
        }
        startActivity(intent);
    }

    /* renamed from: rd */
    public void m99416rd(final boolean choosing) {
        int i11 = this.f91863X;
        if (i11 != 0) {
            this.f91844P.setText(C24174g.f90972a[i11]);
            this.f91844P.setCompoundDrawablePadding((int) C6514d.m23592a(this.f91875b0, 2.0f));
            if (choosing) {
                this.f91844P.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_up, 0);
            } else {
                this.f91844P.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_down, 0);
            }
            m99375Kc(false);
            this.f91844P.setTextSize(1, 18.0f);
            return;
        }
        if (this.f91901k != null) {
            this.f91920q1 = false;
            if (this.f91821G == C10883e.f36889x) {
                m99394Yc(this.f91883e.getList_person().size() + 1 + this.f91903k2);
            } else {
                m99394Yc(this.f91883e.getList_person().size() + this.f91897i2);
            }
        } else if (this.f91821G == C10883e.f36889x) {
            this.f91844P.setText(this.f91875b0.getString(C25727R.string.pcenter_contents_hint_team));
        } else {
            this.f91844P.setText(this.f91875b0.getString(C24133R.string.pcenter_message_SendWeChat_OrganizationContacts));
        }
        this.f91844P.setCompoundDrawablePadding((int) C6514d.m23592a(this.f91875b0, 0.0f));
        m99375Kc(false);
    }

    /* renamed from: sb */
    public final void m99417sb(List<ContactsDepartmentInfo> list_depts) {
        if (list_depts == null || list_depts.size() == 0) {
            return;
        }
        Collections.sort(list_depts, new Comparator() { // from class: com.chaoxing.study.contacts.ui.n
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ContactPersonFragment.m99310j9((ContactsDepartmentInfo) obj, (ContactsDepartmentInfo) obj2);
            }
        });
    }

    /* renamed from: tb */
    public void mo99004tb(ArrayList<ContactsDepartmentInfo> selectedDeptItems, int num, Button btnRight) {
        int i11;
        if (this.f91907m && !this.f91937w && (i11 = this.f91818F) != C10883e.f36863k && i11 != C10883e.f36869n) {
            if (!"contrast".equals(this.f91813D1)) {
                if (selectedDeptItems.size() > 0 || num > 0) {
                    int size = (m99321lc() && this.f91870Z0 == 1) ? selectedDeptItems.size() : selectedDeptItems.size();
                    num += size;
                }
                if (!C33960f.m137131g(this.f91928t)) {
                    Iterator<ContactPersonInfo> it = this.f91928t.iterator();
                    while (it.hasNext()) {
                        ContactPersonInfo next = it.next();
                        if (!TextUtils.isEmpty(next.getPuid()) || !TextUtils.isEmpty(next.getUid())) {
                            num++;
                        }
                    }
                }
                if (!C33960f.m137131g(this.f91922r)) {
                    num += this.f91922r.size();
                }
                if (!C33960f.m137131g(this.f91925s)) {
                    num += this.f91922r.size();
                }
            } else if (selectedDeptItems.size() > 0) {
                num = selectedDeptItems.size();
            }
        }
        InterfaceC0162b interfaceC0162b = this.f91878c0;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo913k4(num);
        } else {
            C22777k0.m91377a(this.f91875b0, btnRight, num);
        }
    }

    /* renamed from: wb */
    public void m99422wb() {
        m99299ed(this.f91844P);
    }

    /* renamed from: xc */
    public final void m99424xc() {
        if (this.f91878c0 != null) {
            return;
        }
        this.f91918p2 = 20;
        List<ContactsDepartmentInfo> list = this.f91909m2;
        if (list != null && list.size() > 0) {
            this.f91909m2.clear();
        }
        if (this.f91809C0) {
            m99387Ub();
        } else {
            new Thread(new RunnableC24307j()).start();
        }
    }

    /* renamed from: yb */
    public final void m99425yb(ContactsDepartmentInfo departmentInfo, DeptItemView deptItemView) {
        Bundle bundle = new Bundle();
        if (getArguments() != null) {
            bundle.putAll(getArguments());
        }
        bundle.remove("kw");
        bundle.putParcelableArrayList("selectedItems", this.f91913o);
        C38006a.m156581c(f91794h3);
        bundle.putParcelable("dept", departmentInfo);
        bundle.putInt(C35193g.f132912m, departmentInfo.getUsercount());
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        if (this.f91867Y0 != 5) {
            C8107h.m31048c(this.f91875b0, ContactPersonFragment.class, bundle, 2);
            return;
        }
        List<ContactsDepartmentInfo> listM139823s = this.f91802A.m139823s(departmentInfo.getId());
        if (listM139823s == null || listM139823s.size() != 0) {
            C8107h.m31048c(this.f91875b0, ContactPersonFragment.class, bundle, 2);
        } else {
            m99371Ic(deptItemView, deptItemView.m100244b());
        }
    }

    /* renamed from: zb */
    public final <T> List<T> m99427zb(List<Object> list_obj) {
        if (list_obj == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Object> it = list_obj.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* renamed from: zc */
    public void m99428zc(boolean hasFocus) {
        C24493t c24493t;
        if (this.f91883e == null || (c24493t = this.f91857V) == null) {
            return;
        }
        c24493t.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ec */
    public void m99238Ec(final ContactPersonInfo personInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        C40307a.m163716j().mo63303o(getActivity(), this, personInfo, arguments, 5);
    }

    /* renamed from: Lc */
    private void m99253Lc() {
        EventBus.getDefault().register(this);
        this.f91883e.setOnChildClickListener(new C24340z0());
        this.f91886f.setOnClickListener(new ViewOnClickListenerC24285a1());
        this.f91844P.setOnClickListener(new ViewOnClickListenerC24288b1());
        this.f91883e.setOnItemLongClickListener(new C24291c1());
        this.f91883e.setOnScrollListener(new C24294d1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ob */
    public String m99260Ob() {
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "start===================:" + System.currentTimeMillis());
        StringBuilder sb2 = new StringBuilder();
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
        if (contactsDepartmentInfo != null && !TextUtils.isEmpty(contactsDepartmentInfo.getId())) {
            C6335d.m22919d().m23008u().mo22909i(f91772L2, "start=sql===================:" + System.currentTimeMillis());
            List<String> listM139985y = this.f91929t1.m139985y(this.f91901k.getId());
            C6335d.m22919d().m23008u().mo22909i(f91772L2, "end=sql====================:" + System.currentTimeMillis());
            m99374Kb(sb2, listM139985y);
        } else if (!TextUtils.isEmpty(this.f91864X0)) {
            m99374Kb(sb2, this.f91929t1.m139986z(this.f91864X0));
        }
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "end===================:" + System.currentTimeMillis());
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pb */
    public void m99263Pb() {
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "getNetTeamDeptPerson start..." + this.f91808C);
        if (!this.f91808C) {
            this.f91889g.setVisibility(0);
            this.f91898j.setVisibility(8);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C40496a.m164886b().mo31222a(new C24319p(arrayList, new String[1], arrayList3, arrayList2)).mo31205b(new C24317o(arrayList, arrayList3, arrayList2));
    }

    /* renamed from: qd */
    private boolean m99334qd(List<ContactPersonInfo> list0, ContactPersonInfo personInfo) {
        int iIndexOf = list0.indexOf(personInfo);
        if (iIndexOf > -1) {
            ContactPersonInfo contactPersonInfo = list0.get(iIndexOf);
            if (!TextUtils.isEmpty(contactPersonInfo.getPuid())) {
                return true;
            }
            list0.remove(iIndexOf);
            personInfo.setLastReadTime(contactPersonInfo.getLastReadTime());
            personInfo.setType(contactPersonInfo.getType());
            list0.add(iIndexOf, personInfo);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rb */
    public void m99337rb() {
        m99409nb();
    }

    /* renamed from: xb */
    private boolean m99352xb(String value, String kw2) {
        if (TextUtils.isEmpty(value) || !value.replaceAll(" ", "").contains(kw2)) {
            return false;
        }
        return true;
    }

    /* renamed from: Ac */
    public final void m99358Ac(List<ContactPersonInfo> unitsPersonInfolist) {
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "onUnitsPostExecute...");
        this.f91883e.m107113g();
        this.f91889g.setVisibility(8);
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
        boolean z11 = true;
        if (contactsDepartmentInfo != null && contactsDepartmentInfo.getHideUser() == 1) {
            unitsPersonInfolist = new ArrayList<>();
        }
        mo98914Pc(unitsPersonInfolist);
        if (unitsPersonInfolist != null && !unitsPersonInfolist.isEmpty()) {
            m99388Uc(true);
            if (this.f91821G != C10883e.f36889x) {
                int i11 = this.f91818F;
                if (i11 == C10883e.f36869n) {
                    m99375Kc(true);
                } else if (i11 != C10883e.f36861j && this.f91887f1 != 11) {
                    if (unitsPersonInfolist.size() > 0 && this.f91897i2 == 0 && "contrast".equals(this.f91813D1)) {
                        m99375Kc(false);
                    } else {
                        m99375Kc(true);
                    }
                } else if (this.f91907m) {
                    m99375Kc(true);
                } else {
                    m99375Kc(false);
                }
            }
            if (!this.f91907m) {
                m99375Kc(false);
            }
            this.f91894h2 = this.f91901k.getName();
            m99392Xc(unitsPersonInfolist.size() + this.f91897i2);
            m99333qc(unitsPersonInfolist);
            if (this.f91914o1 != unitsPersonInfolist.size() + this.f91897i2) {
                this.f91906l2.postDelayed(new RunnableC24301g(), 350L);
                return;
            }
            return;
        }
        List<ContactsDepartmentInfo> listM100137f = this.f91857V.m100137f();
        this.f91866Y = listM100137f;
        if (listM100137f == null || listM100137f.isEmpty()) {
            mo98916bd(true);
            this.f91838M.setVisibility(8);
            this.f91853T.setVisibility(0);
        }
        if (this.f91804A2 > 0 && this.f91858V0) {
            this.f91894h2 = this.f91901k.getName();
            m99392Xc(this.f91804A2);
        }
        if (!this.f91905l1 || C33960f.m137131g(this.f91866Y)) {
            z11 = false;
        }
        m99388Uc(z11);
        m99391Wc();
    }

    /* renamed from: Cb */
    public final void m99361Cb(boolean aBoolean) {
        boolean z11;
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("dealDeptData ...= ");
        sb2.append(aBoolean);
        sb2.append(",dt=");
        if (this.f91901k == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        sb2.append(z11);
        abstractC6346oM23008u.mo22909i(f91772L2, sb2.toString());
        if (aBoolean) {
            this.f91883e.m107113g();
            ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
            if (contactsDepartmentInfo == null) {
                mo98914Pc(new ArrayList());
                List<ContactsDepartmentInfo> list = this.f91866Y;
                if (list == null || list.isEmpty()) {
                    CheckBox checkBox = this.f91886f;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    this.f91836L.setVisibility(0);
                    this.f91853T.setText("暂无该架构下的可查看数据");
                    this.f91838M.setVisibility(8);
                    this.f91853T.setVisibility(0);
                }
            } else if (contactsDepartmentInfo.getHideUser() == 1) {
                m99384Rc(new ArrayList(), new ArrayList());
            } else {
                m99397ac();
            }
            this.f91883e.setHasMoreData(false);
            new Handler().postDelayed(new RunnableC24332v0(), 20L);
            return;
        }
        this.f91814D2 = 1;
        this.f91883e.setHasMoreData(true);
        mo98914Pc(new ArrayList());
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: H4 */
    public void mo99089H4(final ContactsDepartmentInfo departmentInfo) throws Resources.NotFoundException {
        String string;
        String string2;
        if (departmentInfo.isCanDel()) {
            if (this.f91901k != null) {
                string2 = this.f91875b0.getResources().getString(C24133R.string.pcenter_contents_delete_hint);
            } else {
                string2 = this.f91875b0.getResources().getString(C24133R.string.pcenter_contents_delete_hint1);
            }
            new CustomerDialog(this.f91875b0).m24858C(string2).m24864I(this.f91875b0.getResources().getString(R.string.cancel), new DialogInterfaceOnClickListenerC24284a0()).m24869N(this.f91875b0.getResources().getString(C24133R.string.pcenter_contents_button_hint2), new DialogInterfaceOnClickListenerC24339z(departmentInfo)).show();
            return;
        }
        if (this.f91901k != null) {
            string = this.f91875b0.getResources().getString(C24133R.string.pcenter_contents_delete_hint);
        } else {
            string = this.f91875b0.getResources().getString(C24133R.string.pcenter_contents_delete_hint2);
        }
        new CustomerDialog(this.f91875b0).m24858C(string).m24864I(this.f91875b0.getResources().getString(R.string.cancel), new DialogInterfaceOnClickListenerC24290c0()).m24869N(this.f91875b0.getResources().getString(C25727R.string.exit), new DialogInterfaceOnClickListenerC24287b0(departmentInfo)).show();
    }

    /* renamed from: Ib */
    public final String m99370Ib(String parm) {
        if (TextUtils.isEmpty(parm)) {
            return "";
        }
        try {
            return URLEncoder.encode(parm, "utf-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: Lb */
    public void m99376Lb() {
        String id2;
        int i11;
        LiveData<TMsgList2<TList<ContactsDepartmentInfo>>> liveDataM100192d;
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "getDepartmentByUnitList...ch=" + this.f91882d2);
        if (this.f91878c0 != null) {
            return;
        }
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
        if (contactsDepartmentInfo != null) {
            id2 = contactsDepartmentInfo.getId();
            m99389Vc();
        } else {
            id2 = "";
        }
        String str = id2;
        if (this.f91882d2) {
            m99426yc();
            List<ContactsDepartmentInfo> listM99383Rb = m99383Rb(str);
            if (listM99383Rb != null) {
                for (ContactsDepartmentInfo contactsDepartmentInfo2 : listM99383Rb) {
                    contactsDepartmentInfo2.setType(2);
                    this.f91866Y.add(contactsDepartmentInfo2);
                    this.f91903k2 += contactsDepartmentInfo2.getUsercount();
                }
                m99404id(false);
                m99361Cb(true);
                ContactsDepartmentInfo contactsDepartmentInfo3 = this.f91901k;
                if (contactsDepartmentInfo3 != null && contactsDepartmentInfo3.getHideUser() == 1) {
                    mo98916bd(false);
                    this.f91883e.m100227J();
                }
            }
            C6335d.m22919d().m23008u().mo22909i(f91772L2, "getDepartmentByUnitList...return typeIsUnit " + this.f91811C2 + "ser=" + this.f91839M1);
            return;
        }
        if (!this.f91808C) {
            this.f91889g.setVisibility(0);
            this.f91898j.setVisibility(8);
        }
        if (TextUtils.isEmpty(this.f91820F2) && TextUtils.isEmpty(this.f91823G2)) {
            ArrayList arrayList = new ArrayList();
            this.f91866Y = arrayList;
            arrayList.clear();
            this.f91889g.setVisibility(0);
        }
        this.f91826H2.clear();
        int i12 = this.f91881d1;
        if (i12 == 1 || i12 == 2 || this.f91940x == 2) {
            C24184c c24184cM98451m = C24184c.m98451m(this.f91875b0);
            String str2 = this.f91864X0;
            if (this.f91940x == 2) {
                i11 = 3;
            } else {
                i11 = this.f91881d1;
            }
            this.f91811C2 = c24184cM98451m.m98454C(str2, i11);
            C6335d.m22919d().m23008u().mo22909i(f91772L2, "getDepartmentByUnitList isNotShowAllDept= " + this.f91811C2);
        }
        if (this.f91811C2) {
            f91801o3 = 1000;
            liveDataM100192d = this.f91819F1.m100192d(this.f91864X0, str, this.f91820F2, this.f91823G2, 1000, this.f91839M1, "unit");
        } else {
            f91801o3 = 20;
            liveDataM100192d = this.f91819F1.m100192d(this.f91864X0, str, this.f91820F2, this.f91823G2, 20, this.f91839M1, "");
        }
        liveDataM100192d.observe(getViewLifecycleOwner(), new C24330u0());
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        if (!TextUtils.isEmpty(keyword)) {
            C24493t c24493t = this.f91857V;
            if (c24493t != null) {
                c24493t.m100110E(true);
                this.f91834K1 = null;
            }
            this.f91904l = keyword;
            if (m99321lc()) {
                ArrayList<ContactPersonInfo> arrayList = this.f91924r2;
                if (arrayList != null) {
                    arrayList.clear();
                }
                this.f91889g.setVisibility(0);
                this.f91814D2 = 0;
                m99270Sb(this.f91904l);
                return;
            }
            this.f91812D = 4;
            mo98920pc(4);
        }
    }

    /* renamed from: Nc */
    public final void m99380Nc(boolean groupByLetter) {
        if (!m99321lc()) {
            this.f91883e.setGroupByLetter(groupByLetter);
        }
    }

    /* renamed from: Pc */
    public void mo98914Pc(List<ContactPersonInfo> list) {
        boolean z11;
        ContactPersonInfo contactPersonInfo;
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" = setListPersonData start...sortType=");
        sb2.append(this.f91863X);
        sb2.append(",from3=");
        sb2.append(this.f91821G);
        sb2.append(",s=");
        if (this.f91834K1 != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        sb2.append(z11);
        abstractC6346oM23008u.mo22909i(f91772L2, sb2.toString());
        if (this.f91863X != 0 && this.f91834K1 != null && this.f91821G == C10883e.f36889x) {
            boolean z12 = false;
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (this.f91834K1.getPuid().equals(list.get(i11).getPuid())) {
                    z12 = true;
                }
            }
            if (!z12 && this.f91939w2 <= 0) {
                list.add(this.f91834K1);
                this.f91939w2++;
            }
            this.f91857V.m100122Q(null);
        } else if (this.f91834K1 != null && this.f91821G == C10883e.f36889x) {
            this.f91939w2 = 0;
            boolean z13 = false;
            for (int i12 = 0; i12 < list.size(); i12++) {
                if (this.f91834K1.getPuid().equals(list.get(i12).getPuid())) {
                    z13 = true;
                }
            }
            if (z13 && (contactPersonInfo = this.f91834K1) != null) {
                list.remove(contactPersonInfo);
            }
            this.f91834K1.setDept(this.f91936v2);
            this.f91834K1.setShowDesc("");
            this.f91857V.m100122Q(this.f91834K1);
        }
        if (!TextUtils.isEmpty(this.f91904l) && this.f91812D == 4) {
            this.f91857V.m100122Q(null);
            m99384Rc(C24178k.m98396b().m98397a(list, false), list);
        } else {
            m99406kd(list, true);
        }
    }

    /* renamed from: Qc */
    public final void m99382Qc(List<ContactPersonInfo> list) {
        boolean z11;
        ContactPersonInfo contactPersonInfo;
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" = setListPersonData start...sortType=");
        sb2.append(this.f91863X);
        sb2.append(",from3=");
        sb2.append(this.f91821G);
        sb2.append(",s=");
        if (this.f91834K1 != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        sb2.append(z11);
        abstractC6346oM23008u.mo22909i(f91772L2, sb2.toString());
        if (this.f91863X != 0 && this.f91834K1 != null && this.f91821G == C10883e.f36889x) {
            boolean z12 = false;
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (this.f91834K1.getPuid().equals(list.get(i11).getPuid())) {
                    z12 = true;
                }
            }
            if (!z12 && this.f91939w2 <= 0) {
                list.add(this.f91834K1);
                this.f91939w2++;
            }
            this.f91857V.m100122Q(null);
        } else if (this.f91834K1 != null && this.f91821G == C10883e.f36889x) {
            this.f91939w2 = 0;
            boolean z13 = false;
            for (int i12 = 0; i12 < list.size(); i12++) {
                if (this.f91834K1.getPuid().equals(list.get(i12).getPuid())) {
                    z13 = true;
                }
            }
            if (z13 && (contactPersonInfo = this.f91834K1) != null) {
                list.remove(contactPersonInfo);
            }
            this.f91834K1.setDept(this.f91936v2);
            this.f91834K1.setShowDesc("");
            this.f91857V.m100122Q(this.f91834K1);
        }
        if (!TextUtils.isEmpty(this.f91904l) && this.f91812D == 4) {
            this.f91857V.m100122Q(null);
            m99384Rc(C24178k.m98396b().m98397a(list, false), list);
        } else {
            m99406kd(list, false);
        }
    }

    /* renamed from: Rb */
    public final List<ContactsDepartmentInfo> m99383Rb(String deptId) {
        Map map;
        if (TextUtils.isEmpty(deptId)) {
            C6335d.m22919d().m23008u().mo22911w(f91772L2, "getPickDeptList deptId is empty,return");
            return null;
        }
        DataHolder dataHolderM31229e = DataHolder.m31229e(this.f91871Z1, Map.class);
        if (dataHolderM31229e != null && (map = (Map) dataHolderM31229e.m31236f()) != null && !map.isEmpty()) {
            try {
                List<ContactsDepartmentInfo> list = (List) map.get(deptId);
                if (list != null && list.size() > 0) {
                    return list;
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(f91772L2, "getPickDeptList ex=" + e11);
            }
        }
        return null;
    }

    /* renamed from: Ub */
    public final void m99387Ub() {
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "getSelfNetworkData start..." + this.f91863X);
        if (this.f91863X == 0 && C33960f.m137136l(this.f91875b0)) {
            this.f91903k2 = 0;
            if (this.f91901k == null) {
                C6335d.m22919d().m23008u().mo22911w(f91772L2, "getSelfNetworkData dept empty,return");
                return;
            }
            if (!this.f91808C) {
                this.f91889g.setVisibility(0);
                this.f91898j.setVisibility(8);
            }
            LiveData<TMsgList2<ListContactsDepartmentInfo>> liveDataM100194f = this.f91819F1.m100194f(this.f91901k.getId(), this.f91901k.getLevel() + 1);
            this.f91825H1 = liveDataM100194f;
            liveDataM100194f.observe(getViewLifecycleOwner(), new C24315n());
            return;
        }
        this.f91889g.postDelayed(new RunnableC24313m(), 100L);
    }

    /* renamed from: Vb */
    public String mo98915Vb(int id2) {
        if (isAdded()) {
            return this.f91875b0.getString(id2);
        }
        return "";
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: X7 */
    public void mo99100X7(ContactsDepartmentInfo departmentInfo) {
        m99359Bb(departmentInfo);
    }

    /* renamed from: Yb */
    public final int m99393Yb(String chatId) {
        return C40307a.m163710d().mo63245f(chatId);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: a1 */
    public void mo99105a1() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putInt(C10883e.f36843a, this.f91818F);
        arguments.putString("title", mo98915Vb(C24133R.string.pcenter_notes_group_addmember_MyGrouChatme));
        C40307a.m163710d().mo63243d(this.f91875b0, this, arguments, 1);
    }

    /* renamed from: ac */
    public final void m99397ac() {
        String id2;
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "getUnitDeptByPerson start...");
        if (this.f91878c0 != null) {
            return;
        }
        if (!this.f91808C) {
            this.f91889g.setVisibility(0);
            this.f91898j.setVisibility(8);
        }
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
        if (contactsDepartmentInfo != null) {
            id2 = contactsDepartmentInfo.getId();
            m99389Vc();
        } else {
            id2 = "";
        }
        String str = id2;
        int size = (this.f91829I2.size() / f91801o3) + 1;
        if (size == 1) {
            List<ContactPersonInfo> list = this.f91829I2;
            if (list != null) {
                list.clear();
            }
            this.f91889g.setVisibility(0);
        }
        this.f91819F1.m100203o(this.f91864X0, str, "", size, f91801o3, this.f91839M1).observe(getViewLifecycleOwner(), new C24334w0());
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: b6 */
    public void mo99106b6(DeptItemView deptItemView) {
        m99369Hc(deptItemView);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: c */
    public void mo99107c(ContactPersonInfo personInfo, boolean add) {
        String uid;
        String puid = "";
        if (TextUtils.isEmpty(personInfo.getUid())) {
            uid = "";
        } else {
            uid = personInfo.getUid();
        }
        if (!TextUtils.isEmpty(personInfo.getPuid())) {
            puid = personInfo.getPuid();
        }
        ValidateFriendActivity.m100024t5(this.f91875b0, 3, uid, puid, !add);
    }

    /* renamed from: cc */
    public void mo99222cc() {
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "initFieldAndLoadData..");
        if (this.f91901k == null && this.f91878c0 == null) {
            if (AccountManager.m97946E().m97969F().getType() != 1) {
                this.f91833K = true;
            }
            if (this.f91845P0) {
                this.f91853T.setVisibility(8);
                mo98920pc(1);
                return;
            } else {
                if (m99321lc()) {
                    if (!TextUtils.isEmpty(this.f91864X0) && !TextUtils.isEmpty(this.f91839M1)) {
                        m99376Lb();
                        return;
                    }
                    return;
                }
                m99403hc();
                return;
            }
        }
        m99399dc();
    }

    /* renamed from: dc */
    public final void m99399dc() {
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "initFieldAndLoadData2");
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
        if (contactsDepartmentInfo == null && this.f91878c0 != null) {
            mo98920pc(4);
        } else if (contactsDepartmentInfo.getCustom() == 1) {
            mo98920pc(3);
        } else {
            mo98920pc(2);
        }
    }

    /* renamed from: fd */
    public final void m99400fd(String kw2) {
        String str;
        if (kw2.length() == 0) {
            C6518a.m23605j(this.f91875b0, C24133R.string.message_create_group_name_null).m23623s();
            return;
        }
        if (Pattern.matches("^[0-9]+$", kw2)) {
            int length = kw2.length();
            if (length < 11) {
                str = String.format(this.f91875b0.getResources().getString(C24133R.string.message_create_group_phone_less), Integer.valueOf(length));
            } else if (length > 11) {
                str = String.format(this.f91875b0.getResources().getString(C24133R.string.message_create_group_phone_more), Integer.valueOf(length));
            } else if (length == 11) {
                str = "亲，这个手机号不存在哦╯﹏╰";
            } else {
                str = "";
            }
            C6518a.m23606k(this.f91875b0, str).m23623s();
            return;
        }
        C6518a.m23605j(this.f91875b0, C24133R.string.message_create_group_email_error).m23623s();
    }

    /* renamed from: gc */
    public final void m99401gc() {
        if (m99321lc()) {
            this.f91883e.setLoadNextPageListener(new C24338y0());
        }
    }

    /* renamed from: ic */
    public void mo98917ic() {
        Fragment parentFragment = getParentFragment();
        if (this.f91878c0 == null && this.f91880c2) {
            this.f91883e.addHeaderView(this.f91946z);
            this.f91946z.setOnClickListener(this);
        }
        boolean z11 = false;
        this.f91842O.setVisibility(0);
        if (this.f91878c0 != null) {
            this.f91849R.setVisibility(8);
        } else {
            ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
            if (contactsDepartmentInfo != null) {
                this.f91844P.setText(contactsDepartmentInfo.getName());
                if (this.f91818F != C10883e.f36861j && this.f91887f1 != 11) {
                    if ("contrast".equals(this.f91813D1)) {
                        m99375Kc(false);
                    } else {
                        m99375Kc(true);
                    }
                } else if (this.f91907m) {
                    m99375Kc(true);
                } else {
                    m99375Kc(false);
                }
                if (this.f91815E) {
                    if (!this.f91907m) {
                        this.f91847Q.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.toolbar_menu, 0);
                    }
                } else if (!this.f91907m) {
                    this.f91847Q.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.toolbar_menu, 0);
                }
                if (this.f91907m) {
                    m99273Tc(true);
                } else if (this.f91821G != C10883e.f36889x) {
                    if (this.f91858V0) {
                        m99375Kc(true);
                    } else {
                        m99375Kc(false);
                    }
                    this.f91847Q.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.toolbar_menu, 0);
                }
            } else {
                if (parentFragment == null || !(parentFragment instanceof InterfaceC40501a)) {
                    m99375Kc(true);
                }
                if (this.f91907m) {
                    if (m99321lc() && !TextUtils.isEmpty(this.f91861W0)) {
                        this.f91844P.setText(this.f91861W0 + "");
                    } else {
                        this.f91844P.setText(getString(C24133R.string.pcenter_contents_selectcontants));
                    }
                } else if (this.f91821G == C10883e.f36889x) {
                    this.f91844P.setText(this.f91875b0.getString(C24133R.string.pcenter_message_SendWeChat_MyContacts));
                    this.f91847Q.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.toolbar_menu, 0);
                } else {
                    if (!TextUtils.isEmpty(this.f91861W0)) {
                        this.f91844P.setText(this.f91861W0 + "");
                        m99391Wc();
                    } else {
                        this.f91844P.setText(this.f91875b0.getString(C24133R.string.pcenter_message_SendWeChat_OrganizationContacts));
                    }
                    this.f91847Q.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.toolbar_menu, 0);
                }
            }
        }
        if (!this.f91907m) {
            if (this.f91821G == C10883e.f36889x) {
                if (this.f91818F != C10883e.f36861j) {
                    z11 = true;
                }
                m99375Kc(z11);
            } else {
                m99375Kc(false);
            }
        }
        this.f91842O.setOnClickListener(this);
        this.f91847Q.setOnClickListener(this);
    }

    /* renamed from: md */
    public final void m99408md(ContactsDepartmentInfo departmentInfo, boolean isAdd) {
        if (m99321lc() && this.f91870Z0 == 1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setPic("");
        contactPersonInfo.setDeptID(departmentInfo.getId());
        contactPersonInfo.setName(departmentInfo.getName());
        if (isAdd) {
            arrayList.add(contactPersonInfo);
            this.f91885e2.addPersonList(arrayList, 11);
            return;
        }
        ArrayList<ContactPersonInfo> personList = this.f91885e2.getPersonList(11);
        for (int i11 = 0; i11 < personList.size(); i11++) {
            if (TextUtils.equals(contactPersonInfo.getDeptID(), personList.get(i11).getDeptID())) {
                this.f91885e2.removeItem(personList.get(i11));
            }
        }
        arrayList.remove(contactPersonInfo);
    }

    /* renamed from: oc */
    public boolean m99413oc(ContactPersonInfo personInfo, String kw2) {
        if (m99352xb(personInfo.getName(), kw2) || m99352xb(personInfo.getFullpinyin(), kw2) || m99352xb(personInfo.getSimplepinyin(), kw2)) {
            return true;
        }
        if (kw2.length() > 3) {
            if (m99352xb(personInfo.getPhone(), kw2) || m99352xb(personInfo.getEmail(), kw2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: od */
    public void mo98919od(final boolean init) {
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "updateRootListView = " + init + ",from3=" + this.f91821G + ",fi=" + this.f91864X0 + ",showDeptList=" + this.f91934v);
        this.f91889g.setVisibility(0);
        this.f91898j.setVisibility(8);
        C40496a.m164887c().mo31222a(new C24322q0()).mo31205b(new C24320p0(init));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        int i11;
        ArrayList<ContactPersonInfo> arrayList;
        super.onActivityCreated(savedInstanceState);
        System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
        this.f91926s1 = AccountManager.m97946E().m97969F().getPuid() + "_";
        this.f91834K1 = null;
        this.f91908m1 = this.f91875b0.getSupportLoaderManager();
        this.f91855U = C24169d.m98307S(this.f91875b0);
        this.f91872a0 = new C24183b(this.f91875b0);
        C24493t c24493t = new C24493t(this.f91875b0);
        this.f91857V = c24493t;
        c24493t.m100154y(this.f91872a0);
        if (this.f91907m) {
            KeyEventDispatcher.Component component = this.f91875b0;
            if (component instanceof InterfaceC24500v) {
                Button buttonM100176a = ((InterfaceC24500v) component).m100176a();
                this.f91840N = buttonM100176a;
                buttonM100176a.setBackgroundColor(0);
                this.f91840N.setVisibility(0);
            } else {
                this.f91840N = this.f91847Q;
            }
            if ("contrast".equals(this.f91813D1)) {
                m99375Kc(false);
            } else {
                m99375Kc(true);
            }
        }
        int i12 = this.f91818F;
        if (i12 == C10883e.f36859i || i12 == C10883e.f36871o || i12 == C10883e.f36861j) {
            m99375Kc(false);
        }
        if (!this.f91907m) {
            m99375Kc(false);
        }
        this.f91802A = C35187a.m139803v(this.f91875b0);
        this.f91805B = C35189c.m139842N(this.f91875b0);
        this.f91929t1 = C35192f.m139960t(this.f91875b0);
        Bundle arguments = getArguments();
        this.f91901k = (ContactsDepartmentInfo) arguments.getParcelable("dept");
        this.f91914o1 = arguments.getInt(C35193g.f132912m, 0);
        this.f91904l = arguments.getString("kw", "");
        this.f91934v = arguments.getBoolean("showDeptList", false);
        this.f91845P0 = arguments.getBoolean(C4504d.f9769w, false);
        this.f91858V0 = arguments.getBoolean("deptMenu", false);
        this.f91861W0 = arguments.getString("topTitle", "");
        this.f91864X0 = arguments.getString("fid_mu", "");
        this.f91867Y0 = arguments.getInt("fromNote", 0);
        this.f91870Z0 = arguments.getInt("fromNotice", 0);
        this.f91879c1 = arguments.getInt("fromNoticeReceiver", 0);
        this.f91873a1 = arguments.getInt("fromType", 0);
        this.f91876b1 = arguments.getInt("NEWJSP", 0);
        this.f91890g1 = arguments.getString("searchDeptID_", "");
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "onActivityCreated serviceId = " + this.f91839M1);
        this.f91932u1 = arguments.getString("ppath", "");
        this.f91893h1 = arguments.getInt(C35193g.f132911l, 0);
        this.f91915o2 = arguments.getBoolean("hasChildDept", false);
        this.f91911n1 = arguments.getString("fullName", "");
        this.f91887f1 = arguments.getInt("AddGroupNewMember2Activity", 0);
        this.f91902k1 = arguments.getInt("fromCourseAddMember");
        this.f91899j1 = arguments.getBoolean("classChat", false);
        this.f91905l1 = arguments.getBoolean("isNoticeSelAll", false);
        this.f91884e1 = arguments.getParcelableArrayList("groupPuidList");
        this.f91881d1 = arguments.getInt("fromPick", 0);
        this.f91871Z1 = arguments.getString(f91782V2);
        this.f91882d2 = arguments.getBoolean("typeIsUnit_child_bool", false);
        this.f91880c2 = arguments.getBoolean("showSearchHeader_role", true);
        m99253Lc();
        this.f91857V.m100150u(this.f91893h1);
        this.f91857V.m100124S(this.f91907m);
        this.f91857V.m100121P(this.f91937w);
        this.f91857V.m100155z(this.f91818F);
        this.f91857V.m100108C(this.f91867Y0);
        this.f91857V.m100106A(this.f91821G);
        this.f91857V.m100127W(this.f91913o);
        this.f91857V.m100125T(this.f91916p);
        this.f91857V.m100126U(this.f91919q);
        this.f91857V.m100118M(this.f91824H);
        this.f91857V.m100111F(this.f91887f1);
        this.f91857V.m100112G(this.f91870Z0);
        this.f91857V.m100117L(this.f91915o2);
        this.f91857V.m100149t(this.f91813D1);
        this.f91857V.m100109D(this.f91837L1);
        this.f91857V.m100107B(this.f91862W1);
        this.f91857V.m100119N(this.f91905l1);
        if (this.f91907m) {
            ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
            if (arrayListM156580b != null) {
                f91794h3 = arrayListM156580b;
            } else {
                f91794h3 = new ArrayList<>();
            }
            if (f91794h3.size() == 0 && (arrayList = this.f91884e1) != null && arrayList.size() > 0) {
                this.f91857V.mo100100V(this.f91884e1);
                this.f91931u = this.f91884e1;
            } else {
                this.f91857V.mo100100V(f91794h3);
                this.f91931u = f91794h3;
            }
        }
        this.f91883e.setOnSelectedItemUpdateListener(new C24309k());
        C6335d.m22919d().m23008u().mo22909i(f91772L2, this.f91864X0 + "=onActivityCreated = " + C24169d.f90922v);
        ContactsPersonList contactsPersonList = this.f91883e;
        if (!this.f91907m && this.f91818F != C10883e.f36861j) {
            i11 = SwipeExpandableListView.f100625c0;
        } else {
            i11 = SwipeExpandableListView.f100623a0;
        }
        contactsPersonList.m107204w(i11);
        mo98918mb();
        this.f91883e.setOnRefreshListener(new C24311l());
        this.f91883e.setOpenLongClickMod(true);
        try {
            this.f91830J = Integer.parseInt(AccountManager.m97946E().m97969F().getUid());
        } catch (NumberFormatException e11) {
            e11.printStackTrace();
            this.f91830J = -1;
        }
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
        if (contactsDepartmentInfo != null && contactsDepartmentInfo.getCustom() == 1 && this.f91901k.getCreatorid() == this.f91830J) {
            this.f91815E = true;
        } else {
            this.f91815E = false;
        }
        mo98917ic();
        this.f91883e.setAdapter(this.f91857V);
        this.f91857V.m100151v(this);
        if (this.f91821G != C10883e.f36889x && !this.f91858V0) {
            if (C33960f.m137136l(this.f91875b0) && !TextUtils.isEmpty(this.f91864X0) && this.f91878c0 != null) {
                this.f91851S.setVisibility(8);
            }
        } else {
            this.f91851S.setVisibility(8);
        }
        if (this.f91880c2) {
            mo99222cc();
        }
        m99420ub();
        if (this.f91907m) {
            this.f91840N.setBackgroundColor(0);
            this.f91840N.setOnClickListener(new ViewOnClickListenerC24302g0());
            m99273Tc(true);
        }
        this.f91883e.setHasMoreData(false);
        this.f91883e.m107061t();
        if (this.f91812D == 1) {
            C24190i.m98503i(this.f91875b0).m98504c(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        DataHolder dataHolderM31229e;
        SortTeamsData sortTeamsData;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 2 && requestCode != 1) {
            if (requestCode == 3) {
                if (resultCode == -1) {
                    this.f91883e.m100227J();
                    return;
                }
                return;
            }
            if (requestCode == 5) {
                if (resultCode == -1) {
                    Intent intent = new Intent();
                    intent.putParcelableArrayListExtra("selectedItems", this.f91913o);
                    intent.putParcelableArrayListExtra("selectedDeptItems", this.f91916p);
                    this.f91875b0.setResult(-1, intent);
                    this.f91875b0.finish();
                    return;
                }
                return;
            }
            if (requestCode == 65281) {
                if (resultCode == -1) {
                    C40307a.m163716j().mo63289a(requestCode, resultCode, data);
                    return;
                }
                return;
            }
            if (requestCode == 65283) {
                if (resultCode == -1) {
                    ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
                    if (contactsDepartmentInfo == null) {
                        mo99046rc();
                        return;
                    }
                    if (this.f91878c0 != null) {
                        mo98920pc(4);
                        return;
                    } else if (contactsDepartmentInfo.getCustom() == 1) {
                        mo98920pc(3);
                        return;
                    } else {
                        mo98920pc(2);
                        return;
                    }
                }
                return;
            }
            if (requestCode == 1044534 && resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra(f91791e3);
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SortTeamsData.class)) != null && (sortTeamsData = (SortTeamsData) dataHolderM31229e.m31236f()) != null) {
                    arrayList.addAll(sortTeamsData);
                }
                if (!C33960f.m137131g(arrayList)) {
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    this.f91866Y = arrayList2;
                    this.f91857V.m100113H(arrayList2);
                    this.f91883e.m100227J();
                    mo98953cd(this.f91866Y);
                    return;
                }
                return;
            }
            return;
        }
        if (resultCode == 11 && data != null) {
            ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
            ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectRoleGroupList");
            ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectRoleInfoList");
            ArrayList parcelableArrayListExtra5 = data.getParcelableArrayListExtra("selectRolePersonInfoList");
            if (parcelableArrayListExtra != null) {
                this.f91913o.clear();
                this.f91913o.addAll(parcelableArrayListExtra);
                parcelableArrayListExtra.clear();
            }
            if (parcelableArrayListExtra2 != null) {
                this.f91916p.clear();
                this.f91916p.addAll(parcelableArrayListExtra2);
                parcelableArrayListExtra2.clear();
            }
            if (parcelableArrayListExtra3 != null) {
                this.f91922r.clear();
                this.f91922r.addAll(parcelableArrayListExtra3);
                parcelableArrayListExtra3.clear();
            }
            if (parcelableArrayListExtra4 != null) {
                this.f91925s.clear();
                this.f91925s.addAll(parcelableArrayListExtra4);
                parcelableArrayListExtra4.clear();
            }
            if (parcelableArrayListExtra5 != null) {
                this.f91928t.clear();
                this.f91928t.addAll(parcelableArrayListExtra5);
                parcelableArrayListExtra5.clear();
            }
            this.f91857V.notifyDataSetChanged();
            mo99003pd();
            return;
        }
        if (resultCode == -1) {
            C6335d.m22919d().m23008u().mo22909i(f91772L2, "onActivityResult..111");
            this.f91875b0.setResult(-1, data);
            this.f91875b0.overridePendingTransition(0, 0);
            this.f91875b0.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        this.f91875b0 = activity;
        MobclickAgent.onEvent(activity, "getIntoContacts");
        this.f91935v1 = (BuildDeptViewModel) new ViewModelProvider(this).get(BuildDeptViewModel.class);
        this.f91947z1 = C24156c.m98261g();
        this.f91819F1 = (ContactAllViewModel) new ViewModelProvider(this).get(ContactAllViewModel.class);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "onBackPressed cFrom=" + this.f91813D1);
        Intent intent = new Intent();
        f91795i3 = 11;
        if ("contrast".equals(this.f91813D1)) {
            ArrayList<ContactsDepartmentInfo> arrayList = this.f91916p;
            if (arrayList != null && arrayList.size() > 0) {
                this.f91916p.clear();
            }
            C24156c<ContactsDepartmentInfo> c24156c = this.f91947z1;
            if (c24156c != null && c24156c.m98271m() > 0) {
                this.f91916p.add(this.f91947z1.m98265f(0));
            }
            intent.putParcelableArrayListExtra("selectedDeptItems", this.f91916p);
        }
        if (!this.f91880c2) {
            ArrayList<RoleGroupInfo> arrayList2 = this.f91922r;
            if (arrayList2 != null) {
                intent.putParcelableArrayListExtra("selectRoleGroupList", arrayList2);
            }
            ArrayList<ContactRoleInfo> arrayList3 = this.f91925s;
            if (arrayList3 != null) {
                intent.putParcelableArrayListExtra("selectRoleInfoList", arrayList3);
            }
            ArrayList<ContactPersonInfo> arrayList4 = this.f91928t;
            if (arrayList4 != null) {
                intent.putParcelableArrayListExtra("selectRolePersonInfoList", arrayList4);
            }
        }
        this.f91875b0.setResult(11, intent);
        this.f91875b0.finish();
        return true;
    }

    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C24133R.id.btnLeft) {
            this.f91875b0.onBackPressed();
        } else if (v11.getId() == C24133R.id.btnRight) {
            m99295dd(v11);
        } else if (v11.getId() == C24133R.id.ivLoad) {
            mo98920pc(this.f91812D);
        } else if (v11 == this.f91946z) {
            Intent intent = new Intent(this.f91875b0, (Class<?>) ContactPersonSearchActivity.class);
            BuildNewDeptActivity.f91630o = false;
            Bundle arguments = getArguments();
            Bundle bundle = new Bundle();
            if (arguments != null) {
                bundle.putAll(arguments);
            }
            ContactsDepartmentInfo contactsDepartmentInfo = this.f91901k;
            if (contactsDepartmentInfo != null) {
                bundle.putString("searchDeptID_", contactsDepartmentInfo.getId());
                bundle.putInt(C35193g.f132911l, this.f91901k.getCreatorid());
                bundle.putString("ppath", this.f91901k.getPpath());
            }
            bundle.putBoolean("hasChildDept", this.f91915o2);
            if (this.f91907m) {
                bundle.putParcelableArrayList("selectedItems", this.f91913o);
                bundle.putParcelableArrayList("selectedDeptItems", this.f91916p);
                bundle.putInt("selCount", this.f91913o.size() + this.f91916p.size());
                ArrayList<ContactPersonInfo> arrayList = f91794h3;
                if (arrayList != null && arrayList.size() > 0) {
                    C38006a.m156581c(f91794h3);
                }
                intent.putExtras(bundle);
                startActivityForResult(intent, 1);
            } else {
                intent.putExtras(bundle);
                startActivityForResult(intent, 1);
            }
        } else if (v11.getId() == C24133R.id.dept_change_view && this.f91821G != C10883e.f36889x) {
            this.f91851S.setVisibility(8);
            C22775j0.m91371j(this.f91875b0, this.f91926s1 + this.f91864X0 + C37777n.f139419r, this.f91917p1);
            this.f91923r1 = true;
            this.f91883e.m107114h();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f91946z = viewInflate;
        viewInflate.setContentDescription("搜索");
        View viewInflate2 = inflater.inflate(C24133R.layout.fragment_person, (ViewGroup) null);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int i11;
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        mo99003pd();
        if ((BuildNewDeptActivity.f91630o || BuildPersonActivity.f91652H) && (((i11 = this.f91812D) == 1 || i11 == 3) && !this.f91845P0)) {
            C6335d.m22919d().m23008u().mo22909i(f91772L2, "onResume loadType=" + this.f91812D);
            this.f91808C = false;
            this.f91809C0 = true;
            this.f91923r1 = true;
            f91800n3 = true;
            int i12 = this.f91812D;
            if (i12 == 3 && BuildPersonActivity.f91652H) {
                this.f91896i1 = true;
            }
            mo98920pc(i12);
            BuildNewDeptActivity.f91630o = false;
            BuildPersonActivity.f91652H = false;
        } else if (f91796j3) {
            m99424xc();
            f91796j3 = false;
        }
        m99428zc(true);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        int i11;
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f91818F = arguments.getInt(C10883e.f36843a);
            this.f91821G = arguments.getInt(C10883e.f36847c);
            this.f91824H = arguments.getInt("newTeamDept", 0);
            this.f91869Z = arguments.getString("addMemberFrom");
            this.f91827I = arguments.getBoolean("fromAddChatPersonSearch", false);
            this.f91803A1 = arguments.getBoolean("fromConference", false);
            this.f91806B1 = arguments.getInt("selectmaxCount", -1);
            this.f91810C1 = arguments.getString("selectmaxCountTips", "");
            this.f91813D1 = arguments.getString("contrastFrom", "");
            this.f91816E1 = arguments.getInt("maxPerson", 0);
            ArrayList<ContactPersonInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
            ArrayList<ContactsDepartmentInfo> parcelableArrayList2 = arguments.getParcelableArrayList("selectedDeptItems");
            ArrayList<RoleGroupInfo> parcelableArrayList3 = arguments.getParcelableArrayList("selectRoleGroupList");
            if (parcelableArrayList3 != null) {
                this.f91922r = parcelableArrayList3;
            }
            ArrayList<ContactRoleInfo> parcelableArrayList4 = arguments.getParcelableArrayList("selectRoleInfoList");
            if (parcelableArrayList4 != null) {
                this.f91925s = parcelableArrayList4;
            }
            ArrayList<ContactPersonInfo> parcelableArrayList5 = arguments.getParcelableArrayList("selectRolePersonInfoList");
            if (parcelableArrayList5 != null) {
                this.f91928t = parcelableArrayList5;
            }
            this.f91874a2 = arguments.getBoolean("isClientChoose", false);
            this.f91877b2 = arguments.getParcelableArrayList("selectFixChatGroupList");
            if (parcelableArrayList != null) {
                this.f91913o = parcelableArrayList;
            }
            if (parcelableArrayList2 != null) {
                this.f91916p = parcelableArrayList2;
                if (!"contrast".equals(this.f91813D1) && !this.f91874a2) {
                    this.f91919q.addAll(parcelableArrayList2);
                }
            }
            ArrayList<ContactsDepartmentInfo> arrayListM98418b = C24182a.m98418b(false);
            if (this.f91874a2 && !C33960f.m137131g(arrayListM98418b)) {
                this.f91919q.addAll(arrayListM98418b);
            }
            this.f91907m = arguments.getBoolean("choiceModel");
            if ("addGroupMember".equals(arguments.getString("from")) || (i11 = this.f91818F) == C10883e.f36857h || i11 == C10883e.f36869n || i11 == C10883e.f36867m) {
                this.f91907m = true;
                arguments.putBoolean("choiceModel", true);
            }
            int i12 = this.f91818F;
            if (i12 == C10883e.f36857h || i12 == C10883e.f36859i) {
                C40307a.m163710d().mo63240a(getContext());
            }
            this.f91937w = arguments.getBoolean("onlyChoicePerson", false);
            this.f91940x = arguments.getInt("chatSign", 0);
            this.f91943y = arguments.getString("imGroupId", "");
            this.f91910n = arguments.getBoolean("showSelectMessage", false);
            this.f91837L1 = arguments.getInt("from_customized", 0);
            this.f91839M1 = arguments.getString(Constants.KEY_SERVICE_ID, "");
            this.f91841N1 = arguments.getInt("isShowSelAll", 0);
            this.f91843O1 = arguments.getParcelableArrayList("selectedCommonReceiver");
            this.f91854T1 = arguments.getInt("fromNewGenericType", 0);
            this.f91846P1 = arguments.getBoolean("showTeam", true);
            this.f91848Q1 = arguments.getInt("showChatGroup", 0);
            this.f91850R1 = arguments.getInt("showMyFollower", 0);
            this.f91852S1 = arguments.getInt("showFollowerMy", 0);
            this.f91856U1 = arguments.getInt("chooseChatGroup", 0);
            this.f91859V1 = arguments.getInt("choosePerson", 0);
            this.f91862W1 = arguments.getInt("fromAddGroupMemberMode", 0);
            this.f91868Y1 = arguments.getInt("showJoinTeam", 0);
        }
        m99317kc(view);
        this.f91920q1 = false;
    }

    /* renamed from: pb */
    public final void m99414pb(List<ContactPersonInfo> list) {
        List<ContactsDepartmentInfo> list2;
        Iterator<ContactPersonInfo> it = list.iterator();
        while (true) {
            boolean z11 = false;
            if (!it.hasNext()) {
                break;
            }
            ContactPersonInfo next = it.next();
            next.setType(11);
            int cata = next.getCata();
            if (cata == 2 || cata == 6) {
                z11 = true;
            }
            next.setCanDel(z11);
        }
        if (list.isEmpty() && ((list2 = this.f91866Y) == null || list2.isEmpty())) {
            this.f91883e.setVisibility(8);
            m99368Gc();
            return;
        }
        this.f91883e.setVisibility(0);
        this.f91836L.setVisibility(8);
        if (!this.f91907m) {
            this.f91872a0.m98435n(list, new C24335x());
        }
        m99382Qc(list);
    }

    /* renamed from: pc */
    public void mo98920pc(int type) {
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "loadData type = " + type);
        this.f91812D = type;
        if (type == 1) {
            m99419tc();
            return;
        }
        if (type == 2) {
            if (m99321lc()) {
                m99376Lb();
                return;
            } else {
                m99426yc();
                return;
            }
        }
        if (type == 3) {
            m99424xc();
        } else if (type == 4) {
            m99347vc();
        }
    }

    /* renamed from: sc */
    public final void m99418sc(String key) {
        if (!C40308b.m163733a().m163734b(key)) {
            m99344uc();
            return;
        }
        this.f91908m1.destroyLoader(69);
        String strM86727Ib = C21883s.m86727Ib(key, 1, 20);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86727Ib);
        this.f91908m1.initLoader(69, bundle, new C24300f1(this, null));
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        m99421vb();
    }

    /* renamed from: tc */
    public final void m99419tc() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "loadRootData from3 = " + this.f91821G + "; fid_mu = " + this.f91864X0 + ",loadType=" + this.f91812D);
        if (this.f91821G != C10883e.f36889x) {
            if (!TextUtils.isEmpty(this.f91864X0)) {
                this.f91855U.m98367j0(m99367Gb(), this.f91864X0, this.f91923r1);
                return;
            } else {
                this.f91855U.m98365h0(m99367Gb());
                return;
            }
        }
        if (this.f91812D == 1) {
            if (!this.f91920q1 && !f91800n3) {
                return;
            }
            C6335d.m22919d().m23008u().mo22905d(f91772L2, "loadRootData loadContactTeamData..");
            this.f91855U.m98368k0(m99367Gb());
            return;
        }
        this.f91855U.m98365h0(m99367Gb());
    }

    /* renamed from: ub */
    public final void m99420ub() {
        C40307a.m163715i().mo63284b(this.f91875b0, new C24318o0());
    }

    /* renamed from: yc */
    public final void m99426yc() {
        C6335d.m22919d().m23008u().mo22909i(f91772L2, "loadUnitsAllData...");
        if (this.f91878c0 != null) {
            return;
        }
        this.f91889g.setVisibility(0);
        if (this.f91934v) {
            this.f91866Y = this.f91802A.m139823s(this.f91901k.getId());
            m99404id(true);
            this.f91897i2 = 0;
            List<ContactsDepartmentInfo> list = this.f91866Y;
            if (list != null && list.size() > 0) {
                for (int i11 = 0; i11 < this.f91866Y.size(); i11++) {
                    this.f91897i2 += this.f91866Y.get(i11).getUsercount();
                }
            }
            this.f91857V.m100113H(this.f91866Y);
        }
        if (!this.f91809C0 && !this.f91882d2) {
            new Thread(new Runnable() { // from class: com.chaoxing.study.contacts.ui.o
                @Override // java.lang.Runnable
                public final void run() {
                    ContactPersonFragment.m99323m9(this.f92949a);
                }
            }).start();
        } else {
            m99377Mb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qc */
    public void m99333qc(List<ContactPersonInfo> lists) {
    }

    /* renamed from: Hb */
    public void mo98947Hb(int pFromType) {
    }

    /* renamed from: Oc */
    public void mo98951Oc(List<ContactsDepartmentInfo> list) {
    }

    /* renamed from: bc */
    public void mo98993bc(View view) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: e4 */
    public void mo99110e4(ContactPersonInfo personInfo) {
    }

    /* renamed from: gd */
    public final void m99402gd(View v11) {
    }

    /* renamed from: Fc */
    public void mo99034Fc() {
    }

    /* renamed from: rc */
    public void mo99046rc() {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: n3 */
    public void mo99113n3(ContactPersonInfo personInfo, boolean add) {
    }
}
