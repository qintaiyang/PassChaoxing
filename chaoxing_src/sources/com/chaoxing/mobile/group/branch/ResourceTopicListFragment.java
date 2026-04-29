package com.chaoxing.mobile.group.branch;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.viewpager.widget.ViewPager;
import ax.C2815a;
import bi.C2978c;
import com.alibaba.android.arouter.launcher.C3731a;
import com.android.common.utils.NetworkUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.imports.ImportFileInfo;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.ChapterDiscuss;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8744l2;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.CreateChatOrAddMemberActivity;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14131c0;
import com.chaoxing.mobile.group.C14167f;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.C14184l0;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.LearningCommMenu;
import com.chaoxing.mobile.group.LearningCommunity;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicReplyOrder;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.GroupErrorData;
import com.chaoxing.mobile.group.bean.GroupInTopicCache;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14097a;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.branch.TopicRootListFragment;
import com.chaoxing.mobile.group.dao.C14148j;
import com.chaoxing.mobile.group.p230ui.C15859d2;
import com.chaoxing.mobile.group.p230ui.C15864e2;
import com.chaoxing.mobile.group.p230ui.ChangeAvatarBaseFragmet;
import com.chaoxing.mobile.group.p230ui.CourseGroupAdvancedSetup;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.GroupMissionActivity;
import com.chaoxing.mobile.group.p230ui.GroupProfileEditorActivity;
import com.chaoxing.mobile.group.p230ui.GroupResourceFragmentNew;
import com.chaoxing.mobile.group.p230ui.GroupTopicSettingActivity;
import com.chaoxing.mobile.group.p230ui.TopicCreateFolderActivity;
import com.chaoxing.mobile.group.p230ui.TopicResouceSearchActivity;
import com.chaoxing.mobile.group.p230ui.TopicSubListFragment;
import com.chaoxing.mobile.group.participate.TopicParticipateActivity;
import com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity;
import com.chaoxing.mobile.group.topic.CourseGroupInfo;
import com.chaoxing.mobile.group.topic.TopicCheckListActivity;
import com.chaoxing.mobile.group.topic.TopicRecycleBinActivity;
import com.chaoxing.mobile.group.topic.UsersTopicTabActivity;
import com.chaoxing.mobile.group.viewmodel.GroupModel;
import com.chaoxing.mobile.group.viewmodel.TopicListViewModel;
import com.chaoxing.mobile.group.widget.BoldPagerTitleView;
import com.chaoxing.mobile.group.widget.C16007e;
import com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog;
import com.chaoxing.mobile.group.widget.TopicLinePagerIndicator;
import com.chaoxing.mobile.librarys.common.C16364d;
import com.chaoxing.mobile.login.C16756d;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListFragment;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.study.home.mainpage.view.ScalePagerTitleView;
import com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView;
import com.chaoxing.mobile.util.C22795t0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppGroupSupermaketFragment;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.DispatchViewPager;
import com.fanzhou.widget.SwipeBackLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.MobclickAgent;
import cu.C32300a;
import de.C32518b;
import e20.InterfaceC32703g;
import hk.C33665n;
import i20.InterfaceC33815h;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import ie.C33961g;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import jm.C35164d;
import jp.wasabeef.blurry.Blurry;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1017vh.C40739b;
import p1017vh.C40752o;
import p1017vh.C40753p;
import p1017vh.C40754q;
import p1063wv.C41240a;
import p1063wv.C41243d;
import p1144z3.C41850c;
import p584ft.C33147g;
import p899qv.C39327a;
import p983ub.C40492a;
import tf.C40279a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ResourceTopicListFragment extends ChangeAvatarBaseFragmet implements View.OnClickListener, AppBarLayout.OnOffsetChangedListener {

    /* renamed from: A2 */
    public static Executor f47521A2 = C10881c.m41487g();

    /* renamed from: I1 */
    public static final String f47522I1 = "ResourceTopicListFragment";

    /* renamed from: J1 */
    public static String f47523J1 = "小组详情";

    /* renamed from: K1 */
    public static String f47524K1 = "一键群聊";

    /* renamed from: L1 */
    public static String f47525L1 = "发通知";

    /* renamed from: M1 */
    public static String f47526M1 = "发签到";

    /* renamed from: N1 */
    public static String f47527N1 = "小组设置";

    /* renamed from: O1 */
    public static String f47528O1 = "小组管理";

    /* renamed from: P1 */
    public static String f47529P1 = "话题管理";

    /* renamed from: Q1 */
    public static String f47530Q1 = "建文件夹";

    /* renamed from: R1 */
    public static String f47531R1 = "批量编辑";

    /* renamed from: S1 */
    public static String f47532S1 = "批量编辑";

    /* renamed from: T1 */
    public static String f47533T1 = "转发小组";

    /* renamed from: U1 */
    public static String f47534U1 = "资料管理";

    /* renamed from: V1 */
    public static String f47535V1 = "活动管理";

    /* renamed from: W1 */
    public static String f47536W1 = "小组群聊";

    /* renamed from: X1 */
    public static String f47537X1 = "发群聊";

    /* renamed from: Y1 */
    public static String f47538Y1 = "小组统计";

    /* renamed from: Z1 */
    public static String f47539Z1 = "统计";

    /* renamed from: a2 */
    public static String f47540a2 = "话题排序";

    /* renamed from: b2 */
    public static String f47541b2 = "高级设置";

    /* renamed from: c2 */
    public static final int f47542c2 = 12177;

    /* renamed from: d2 */
    public static final int f47543d2 = 12178;

    /* renamed from: e2 */
    public static final int f47544e2 = 12179;

    /* renamed from: f2 */
    public static final int f47545f2 = 12180;

    /* renamed from: g2 */
    public static final int f47546g2 = 12181;

    /* renamed from: h2 */
    public static final int f47547h2 = 13809;

    /* renamed from: i2 */
    public static final int f47548i2 = 13810;

    /* renamed from: j2 */
    public static final int f47549j2 = 36928;

    /* renamed from: k2 */
    public static final int f47550k2 = 36929;

    /* renamed from: l2 */
    public static final int f47551l2 = 62247;

    /* renamed from: m2 */
    public static final int f47552m2 = 62244;

    /* renamed from: n2 */
    public static final int f47553n2 = 62245;

    /* renamed from: o2 */
    public static final int f47554o2 = 62248;

    /* renamed from: p2 */
    public static final int f47555p2 = 0;

    /* renamed from: q2 */
    public static final int f47556q2 = 1;

    /* renamed from: r2 */
    public static final int f47557r2 = 2;

    /* renamed from: s2 */
    public static final int f47558s2 = 10;

    /* renamed from: t2 */
    public static final int f47559t2 = 3;

    /* renamed from: u2 */
    public static final int f47560u2 = 2;

    /* renamed from: v2 */
    public static final int f47561v2 = 1;

    /* renamed from: w2 */
    public static final String f47562w2 = "imgMaxSize";

    /* renamed from: x2 */
    public static final int f47563x2 = 62242;

    /* renamed from: y2 */
    public static final int f47564y2 = 20633;

    /* renamed from: z2 */
    public static final int f47565z2 = 62241;

    /* renamed from: A */
    public TextView f47566A;

    /* renamed from: B */
    public TextView f47568B;

    /* renamed from: C */
    public TextView f47570C;

    /* renamed from: C0 */
    public GroupModel f47571C0;

    /* renamed from: C1 */
    public int f47572C1;

    /* renamed from: D */
    public ImageView f47573D;

    /* renamed from: E */
    public MagicIndicator f47575E;

    /* renamed from: F */
    public CommonNavigator f47577F;

    /* renamed from: G */
    public DispatchViewPager f47579G;

    /* renamed from: H */
    public View f47581H;

    /* renamed from: H1 */
    public EditorData f47582H1;

    /* renamed from: I */
    public View f47583I;

    /* renamed from: J */
    public View f47584J;

    /* renamed from: K */
    public AppBarLayout f47585K;

    /* renamed from: L */
    public CoordinatorLayout f47586L;

    /* renamed from: M */
    public BannerView f47587M;

    /* renamed from: N */
    public LinearLayout f47588N;

    /* renamed from: O */
    public UserAuth f47589O;

    /* renamed from: P */
    public String f47590P;

    /* renamed from: P0 */
    public int f47591P0;

    /* renamed from: Q */
    public String f47592Q;

    /* renamed from: R */
    public String f47593R;

    /* renamed from: S */
    public String f47594S;

    /* renamed from: T */
    public int f47595T;

    /* renamed from: U */
    public SmartRefreshLayout f47596U;

    /* renamed from: V */
    public View f47597V;

    /* renamed from: V0 */
    public C13906p0 f47598V0;

    /* renamed from: W */
    public CourseGroupInfo f47599W;

    /* renamed from: X */
    public View f47601X;

    /* renamed from: Y */
    public ArrayList<CourseGroupClassItem> f47603Y;

    /* renamed from: Y0 */
    public C14148j f47604Y0;

    /* renamed from: Z */
    public CourseTopicListTitleBarDialog f47605Z;

    /* renamed from: Z0 */
    public ChapterDiscuss f47606Z0;

    /* renamed from: a0 */
    public CourseGroupClassItem f47607a0;

    /* renamed from: a1 */
    public AbstractC33877a f47608a1;

    /* renamed from: b0 */
    public TextView f47609b0;

    /* renamed from: b1 */
    public List<LearningCommunity> f47610b1;

    /* renamed from: c0 */
    public TextView f47611c0;

    /* renamed from: e1 */
    public TopicListViewModel f47614e1;

    /* renamed from: f1 */
    public View f47615f1;

    /* renamed from: g1 */
    public Button f47616g1;

    /* renamed from: h1 */
    public CollapsingToolbarLayout f47617h1;

    /* renamed from: i1 */
    public View f47618i1;

    /* renamed from: j1 */
    public View f47619j1;

    /* renamed from: k1 */
    public ImageView f47620k1;

    /* renamed from: l1 */
    public View f47621l1;

    /* renamed from: m1 */
    public View f47622m1;

    /* renamed from: n1 */
    public View f47623n1;

    /* renamed from: o1 */
    public View f47624o1;

    /* renamed from: r1 */
    public String f47627r1;

    /* renamed from: s */
    public Group f47628s;

    /* renamed from: t */
    public View f47630t;

    /* renamed from: u */
    public TextView f47632u;

    /* renamed from: v */
    public Button f47634v;

    /* renamed from: w */
    public Button f47636w;

    /* renamed from: w1 */
    public boolean f47637w1;

    /* renamed from: x */
    public Button f47638x;

    /* renamed from: y */
    public View f47640y;

    /* renamed from: z */
    public CircleImageView f47642z;

    /* renamed from: W0 */
    public TopicTagsInfo f47600W0 = null;

    /* renamed from: X0 */
    public boolean f47602X0 = false;

    /* renamed from: c1 */
    public boolean f47612c1 = false;

    /* renamed from: d1 */
    public boolean f47613d1 = false;

    /* renamed from: p1 */
    public int f47625p1 = 0;

    /* renamed from: q1 */
    public List<String> f47626q1 = new ArrayList();

    /* renamed from: s1 */
    public C14108f0.f f47629s1 = new C13890h0();

    /* renamed from: t1 */
    public int f47631t1 = 1;

    /* renamed from: u1 */
    public DialogInterface.OnDismissListener f47633u1 = new DialogInterfaceOnDismissListenerC13900m0();

    /* renamed from: v1 */
    public CourseTopicListTitleBarDialog.InterfaceC15974e<CourseGroupClassItem> f47635v1 = new C13875a();

    /* renamed from: x1 */
    public ViewPager.OnPageChangeListener f47639x1 = new C13877b();

    /* renamed from: y1 */
    public C14097a.e f47641y1 = new C13879c();

    /* renamed from: z1 */
    public TopicRootListFragment.InterfaceC14006l0 f47643z1 = new C13881d();

    /* renamed from: A1 */
    public TopicRootListFragment.InterfaceC14004k0 f47567A1 = new C13883e();

    /* renamed from: B1 */
    public C14123t.a f47569B1 = new C13885f();

    /* renamed from: D1 */
    public TopicReplyOrder f47574D1 = new TopicReplyOrder();

    /* renamed from: E1 */
    public Observer f47576E1 = new C13909r();

    /* renamed from: F1 */
    public DataLoader.OnCompleteListener f47578F1 = new C13912t();

    /* renamed from: G1 */
    public HandlerC13910r0 f47580G1 = new HandlerC13910r0(this, null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TabResource implements Parcelable {
        public static final Parcelable.Creator<TabResource> CREATOR = new C13874a();
        private List<Resource> list;
        private int rootFilesCount;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$TabResource$a */
        public class C13874a implements Parcelable.Creator<TabResource> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public TabResource createFromParcel(Parcel in2) {
                return new TabResource(in2, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public TabResource[] newArray(int size) {
                return new TabResource[size];
            }
        }

        public /* synthetic */ TabResource(Parcel parcel, ViewOnApplyWindowInsetsListenerC13895k viewOnApplyWindowInsetsListenerC13895k) {
            this(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        private TabResource(Parcel in2) {
            this.list = in2.createTypedArrayList(Resource.CREATOR);
            this.rootFilesCount = in2.readInt();
        }

        public List<Resource> getList() {
            return this.list;
        }

        public int getRootFilesCount() {
            return this.rootFilesCount;
        }

        public void setList(List<Resource> list) {
            this.list = list;
        }

        public void setRootFilesCount(int rootFilesCount) {
            this.rootFilesCount = rootFilesCount;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeTypedList(this.list);
            dest.writeInt(this.rootFilesCount);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$a */
    public class C13875a implements CourseTopicListTitleBarDialog.InterfaceC15974e<CourseGroupClassItem> {
        public C13875a() {
        }

        @Override // com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog.InterfaceC15974e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo49479a(CourseGroupClassItem item) {
            ResourceTopicListFragment.this.f47607a0 = item;
            ResourceTopicListFragment.this.m53399Ec();
            if (ResourceTopicListFragment.this.f47605Z != null) {
                ResourceTopicListFragment.this.f47605Z.dismiss();
            }
            TopicRootListFragment topicRootListFragmentM53546lb = ResourceTopicListFragment.this.m53546lb();
            if (topicRootListFragmentM53546lb == null || !topicRootListFragmentM53546lb.isAdded()) {
                return;
            }
            topicRootListFragmentM53546lb.m53872Lb(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$a0 */
    public class C13876a0 implements Observer<UriFile> {
        public C13876a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            ResourceTopicListFragment.this.f47614e1.m61687g(ResourceTopicListFragment.this.getContext(), uriFile, ResourceTopicListFragment.this.m53538gb());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$b */
    public class C13877b implements ViewPager.OnPageChangeListener {
        public C13877b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
            ResourceTopicListFragment.this.f47575E.m156236a(state);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            ResourceTopicListFragment.this.f47575E.m156237b(position, positionOffset, positionOffsetPixels);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            TopicTagsInfo topicTagsInfo;
            ResourceTopicListFragment.this.f47575E.m156238c(position);
            if (ResourceTopicListFragment.this.m53502Lb()) {
                List<TopicTagsInfo> circleLabel = ResourceTopicListFragment.this.f47628s.getCircleLabel();
                if (position <= 0 || circleLabel == null) {
                    ResourceTopicListFragment.this.f47637w1 = false;
                } else {
                    try {
                        topicTagsInfo = circleLabel.get(position - 1);
                    } catch (Exception unused) {
                        topicTagsInfo = null;
                    }
                    if (topicTagsInfo == null || TextUtils.equals("choice-topic", topicTagsInfo.getUuid())) {
                        ResourceTopicListFragment.this.f47637w1 = false;
                    } else {
                        ResourceTopicListFragment.this.f47637w1 = false;
                    }
                }
            }
            ResourceTopicListFragment.this.m53507Nc(1);
            ResourceTopicListFragment.this.m53562vb();
            ResourceTopicListFragment.this.m53568xc();
            if (position == 0) {
                ResourceTopicListFragment.this.f47596U.mo121881n0(true);
            } else if (position == 2) {
                ResourceTopicListFragment.this.f47596U.mo121881n0(true);
            } else {
                ResourceTopicListFragment.this.f47596U.mo121881n0(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$b0 */
    public class C13878b0 implements Observer<Result> {
        public C13878b0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            if (result != null) {
                ResourceTopicListFragment.this.m53560ub(result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$c */
    public class C13879c implements C14097a.e {
        public C13879c() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14097a.e
        /* renamed from: a */
        public void mo53576a(Resource folder, String errorMsg) {
            if (ResourceTopicListFragment.this.isAdded()) {
                ResourceTopicListFragment.this.f47581H.setVisibility(8);
                C6518a.m23606k(ResourceTopicListFragment.this.f50677i, errorMsg).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.group.branch.C14097a.e
        /* renamed from: b */
        public void mo53577b() {
            if (ResourceTopicListFragment.this.isAdded()) {
                ResourceTopicListFragment.this.f47581H.setVisibility(0);
            }
        }

        @Override // com.chaoxing.mobile.group.branch.C14097a.e
        /* renamed from: c */
        public void mo53578c(Resource folder, List<Resource> resources) {
            if (ResourceTopicListFragment.this.isAdded() && !C39327a.f143039q) {
                ResourceTopicListFragment.this.f47581H.setVisibility(8);
                if (ResourceTopicListFragment.this.f47598V0 != null) {
                    ((ResourceListFragment) ResourceTopicListFragment.this.f47598V0.getItem(ResourceTopicListFragment.this.f47579G.getCurrentItem())).m53383w9();
                }
            }
        }

        @Override // com.chaoxing.mobile.group.branch.C14097a.e
        /* renamed from: d */
        public void mo53579d() {
            if (!ResourceTopicListFragment.this.isAdded() || C39327a.f143039q || ResourceTopicListFragment.this.f47598V0 == null) {
                return;
            }
            ((ResourceListFragment) ResourceTopicListFragment.this.f47598V0.getItem(ResourceTopicListFragment.this.f47579G.getCurrentItem())).m53383w9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$c0 */
    public class C13880c0 extends C2815a<List<String>> {
        public C13880c0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$d */
    public class C13881d implements TopicRootListFragment.InterfaceC14006l0 {
        public C13881d() {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootListFragment.InterfaceC14006l0
        /* renamed from: a */
        public void mo53580a(GroupErrorData errorData) {
            if (ResourceTopicListFragment.this.f47628s != null && ResourceTopicListFragment.this.f47628s.getShowTopicList() == 1) {
                ResourceTopicListFragment.this.m53503Lc(true);
                return;
            }
            ResourceTopicListFragment.this.m53503Lc(false);
            if (errorData == null || errorData.getMsg() == null || errorData.getMsg().getErrorCode() != -2) {
                return;
            }
            ResourceTopicListFragment.this.m53513Rc(errorData.getErrorMsg());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$d0 */
    public class C13882d0 implements C40279a.h {
        public C13882d0() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, ResourceTopicListFragment.this.f50677i.getResources().getString(C8207R.string.choose_from_cloud))) {
                ResourceTopicListFragment.this.m53475qb();
                return;
            }
            if (C26117w.m106852d(item, ResourceTopicListFragment.this.f50677i.getResources().getString(C8207R.string.choose_pick))) {
                ResourceTopicListFragment.this.m53529ab(1);
            } else if (C26117w.m106852d(item, ResourceTopicListFragment.this.f50677i.getResources().getString(C25727R.string.pc_file))) {
                C16364d.m63212y(ResourceTopicListFragment.this.f50677i, null, 62245);
            } else if (C26117w.m106852d(item, ResourceTopicListFragment.this.f50677i.getResources().getString(C8207R.string.attach_take_pic))) {
                ResourceTopicListFragment.this.m53448Yc();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$e */
    public class C13883e implements TopicRootListFragment.InterfaceC14004k0 {
        public C13883e() {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootListFragment.InterfaceC14004k0
        /* renamed from: a */
        public void mo53581a(UserAuth userAuth) {
            if (ResourceTopicListFragment.this.isAdded()) {
                ResourceTopicListFragment.this.f47589O = userAuth;
                ResourceTopicListFragment.this.m53568xc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$e0 */
    public class C13884e0 implements Observer<List<Object>> {
        public C13884e0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<Object> it = selectedCloudList.iterator();
                while (it.hasNext()) {
                    arrayList.add((CloudDiskFile1) it.next());
                }
                if (arrayList.size() > 0) {
                    ResourceTopicListFragment.this.m53524Xc(null, arrayList);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$f */
    public class C13885f implements C14123t.a {
        public C13885f() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup == null || selectedGroup.size() <= 0) {
                return;
            }
            Group group = selectedGroup.get(0);
            if (group.getIsFolder() == 1) {
                group.getId();
            }
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            if (!selectedGroup.isEmpty()) {
                Group group = selectedGroup.get(0);
                if (group.getIsFolder() == 1) {
                    group.getId();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$f0 */
    public class RunnableC13886f0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Uri val$videoUri;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$f0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$uploadAttachment;

            public a(final UploadAttachment val$uploadAttachment) {
                this.val$uploadAttachment = val$uploadAttachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                AttVideo att_video;
                NBSRunnableInstrumentation.preRunMethod(this);
                UploadAttachment uploadAttachment = this.val$uploadAttachment;
                if (uploadAttachment != null && (att_video = uploadAttachment.getAttachment().getAtt_video()) != null) {
                    String file_path = att_video.getFile_path();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new ImportFileInfo(file_path));
                    ResourceTopicListFragment.this.m53524Xc(arrayList, null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC13886f0(final Uri val$videoUri) {
            this.val$videoUri = val$videoUri;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ResourceTopicListFragment.this.f47580G1.post(new a(C22795t0.m91472b(ResourceTopicListFragment.this.getContext(), this.val$videoUri, ResourceTopicListFragment.this.f47582H1.getId(), C10883e.f36841Y)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$g */
    public class DialogInterfaceOnClickListenerC13887g implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13887g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (ResourceTopicListFragment.this.getActivity() != null) {
                ResourceTopicListFragment.this.getActivity().onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$g0 */
    public class C13888g0 extends C2815a<List<CourseGroupClassItem>> {
        public C13888g0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$h */
    public class DialogInterfaceOnClickListenerC13889h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13889h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ResourceTopicListFragment.this.m53506Nb(null);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$h0 */
    public class C13890h0 implements C14108f0.f {
        public C13890h0() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.f
        /* renamed from: a */
        public void mo53583a(String groupId, int status) {
            if (ResourceTopicListFragment.this.isAdded() && C26117w.m106852d(groupId, ResourceTopicListFragment.this.f47628s.getId())) {
                ResourceTopicListFragment.this.f47628s.setShowPic(status);
                ResourceTopicListFragment.this.m53569yc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$i */
    public class C13891i implements C2978c.c {

        /* renamed from: a */
        public final /* synthetic */ C2978c f47659a;

        public C13891i(final C2978c val$pwMenu) {
            this.f47659a = val$pwMenu;
        }

        @Override // bi.C2978c.c
        public void onClickItem(String item) {
            this.f47659a.m4401f();
            if (C33147g.m134601b(100L)) {
                return;
            }
            ResourceTopicListFragment.this.m53454bc(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$i0 */
    public class ViewOnClickListenerC13892i0 implements View.OnClickListener {
        public ViewOnClickListenerC13892i0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceTopicListFragment.this.m53444Vc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$j */
    public class C13893j extends C16007e.e {
        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            C35164d.m139657g(1);
            ResourceTopicListFragment.this.f47574D1.setOrders(0);
            EventBus.getDefault().post(new C40753p(C40753p.f148409h, 0));
        }

        public C13893j() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_list_order_default;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$j0 */
    public class C13894j0 implements InterfaceC33815h {
        public C13894j0() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) throws Resources.NotFoundException {
            ResourceTopicListFragment.this.m53532cc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$k */
    public class ViewOnApplyWindowInsetsListenerC13895k implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ int f47664a;

        /* renamed from: b */
        public final /* synthetic */ int f47665b;

        public ViewOnApplyWindowInsetsListenerC13895k(final int val$paddingBottom, final int val$paddingTop) {
            this.f47664a = val$paddingBottom;
            this.f47665b = val$paddingTop;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View v11, WindowInsets insets) {
            v11.setPadding(v11.getPaddingLeft(), v11.getPaddingTop(), v11.getPaddingRight(), this.f47664a + insets.getSystemWindowInsetBottom());
            if (ResourceTopicListFragment.this.f47601X != null) {
                ResourceTopicListFragment.this.f47601X.setPadding(ResourceTopicListFragment.this.f47601X.getPaddingLeft(), this.f47665b + insets.getSystemWindowInsetTop(), ResourceTopicListFragment.this.f47601X.getPaddingRight(), ResourceTopicListFragment.this.f47601X.getPaddingBottom());
                ResourceTopicListFragment.this.f47601X.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = ResourceTopicListFragment.this.f47601X.getMeasuredHeight();
                ResourceTopicListFragment.this.f47618i1.setPadding(ResourceTopicListFragment.this.f47618i1.getPaddingLeft(), measuredHeight, ResourceTopicListFragment.this.f47618i1.getPaddingRight(), ResourceTopicListFragment.this.f47618i1.getPaddingBottom());
                ResourceTopicListFragment.this.f47617h1.setMinimumHeight(measuredHeight + (-((ViewGroup.MarginLayoutParams) ResourceTopicListFragment.this.f47619j1.getLayoutParams()).topMargin));
            }
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$k0 */
    public class ViewTreeObserverOnGlobalLayoutListenerC13896k0 implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC13896k0() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ResourceTopicListFragment.this.f47632u.getLineCount() >= 2) {
                ResourceTopicListFragment.this.f47632u.setTextSize(14.0f);
            } else {
                ResourceTopicListFragment.this.f47632u.setTextSize(18.0f);
            }
            ResourceTopicListFragment.this.f47632u.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$l */
    public class C13897l extends C16007e.e {
        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            C35164d.m139657g(2);
            ResourceTopicListFragment.this.f47574D1.setOrders(1);
            EventBus.getDefault().post(new C40753p(C40753p.f148409h, 3));
        }

        public C13897l() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_list_order_posting_time;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$l0 */
    public class ViewTreeObserverOnGlobalLayoutListenerC13898l0 implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC13898l0() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ResourceTopicListFragment.this.f47566A.getLineCount() >= 2) {
                ResourceTopicListFragment.this.f47566A.setTextSize(14.0f);
            } else {
                ResourceTopicListFragment.this.f47566A.setTextSize(18.0f);
            }
            ResourceTopicListFragment.this.f47566A.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$m */
    public class C13899m extends C16007e.e {
        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            C35164d.m139657g(3);
            ResourceTopicListFragment.this.f47574D1.setOrders(2);
            EventBus.getDefault().post(new C40753p(C40753p.f148409h, 2));
        }

        public C13899m() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_list_order_parise;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$m0 */
    public class DialogInterfaceOnDismissListenerC13900m0 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC13900m0() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) throws Resources.NotFoundException {
            ResourceTopicListFragment.this.m53396Dc(C8207R.drawable.blue_ic_down);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$n */
    public class C13901n extends C16007e.e {
        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            C35164d.m139657g(4);
            ResourceTopicListFragment.this.f47574D1.setOrders(3);
            EventBus.getDefault().post(new C40753p(C40753p.f148409h, 1));
        }

        public C13901n() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_list_order_reply_count;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$n0 */
    public class C13902n0 extends AbstractC33877a {

        /* renamed from: b */
        public List<SimplePagerTitleView> f47673b = new ArrayList();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$n0$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f47675a;

            public a(final int val$index) {
                this.f47675a = val$index;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ResourceTopicListFragment.this.f47579G.setCurrentItem(this.f47675a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C13902n0(Context context) {
            int width = C6515e.m23596a(ResourceTopicListFragment.this.getActivity()).getWidth();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int measuredWidth = 0;
            for (int i11 = 0; i11 < ResourceTopicListFragment.this.f47579G.getAdapter().getCount(); i11++) {
                SimplePagerTitleView simplePagerTitleViewM53586i = m53586i(context, ResourceTopicListFragment.this.f47579G.getAdapter().getPageTitle(i11));
                simplePagerTitleViewM53586i.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                measuredWidth += simplePagerTitleViewM53586i.getMeasuredWidth();
                this.f47673b.add(simplePagerTitleViewM53586i);
            }
            if (this.f47673b.size() != 5) {
                int size = width / this.f47673b.size();
                for (int i12 = 0; i12 < this.f47673b.size(); i12++) {
                    this.f47673b.get(i12).setWidth(size);
                }
                return;
            }
            int iM23592a = (int) C6514d.m23592a(context, 15.0f);
            int size2 = (((width - (iM23592a * 2)) - measuredWidth) / (this.f47673b.size() - 1)) / 2;
            for (int i13 = 0; i13 < this.f47673b.size(); i13++) {
                SimplePagerTitleView simplePagerTitleView = this.f47673b.get(i13);
                if (i13 == 0) {
                    simplePagerTitleView.setPadding(iM23592a, 0, size2, 0);
                } else if (i13 == this.f47673b.size() - 1) {
                    simplePagerTitleView.setPadding(size2, 0, iM23592a, 0);
                } else {
                    simplePagerTitleView.setPadding(size2, 0, size2, 0);
                }
            }
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return ResourceTopicListFragment.this.f47579G.getAdapter().getCount();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            TopicLinePagerIndicator topicLinePagerIndicator = new TopicLinePagerIndicator(context);
            topicLinePagerIndicator.setColors(Integer.valueOf(Color.parseColor("#0099ff")));
            topicLinePagerIndicator.setMode(2);
            topicLinePagerIndicator.setRoundRadius(C6514d.m23592a(context, 2.0f));
            topicLinePagerIndicator.setLineHeight(C6514d.m23592a(context, 2.0f));
            topicLinePagerIndicator.setLineWidth(C6514d.m23592a(context, 16.0f));
            return topicLinePagerIndicator;
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, int index) {
            SimplePagerTitleView simplePagerTitleView = this.f47673b.get(index);
            simplePagerTitleView.setOnClickListener(new a(index));
            return simplePagerTitleView;
        }

        /* renamed from: i */
        public final SimplePagerTitleView m53586i(Context context, CharSequence title) {
            BoldPagerTitleView boldPagerTitleView = new BoldPagerTitleView(context);
            boldPagerTitleView.setText(title);
            boldPagerTitleView.setTextSize(15.0f);
            boldPagerTitleView.setNormalColor(Color.parseColor("#666666"));
            boldPagerTitleView.setSelectedColor(Color.parseColor("#333333"));
            return boldPagerTitleView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$o */
    public class DialogInterfaceOnClickListenerC13903o implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13903o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ResourceTopicListFragment.this.m53514Sb();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$o0 */
    public class C13904o0 extends AbstractC33877a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$o0$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f47679a;

            public a(final int val$index) {
                this.f47679a = val$index;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ResourceTopicListFragment resourceTopicListFragment = ResourceTopicListFragment.this;
                resourceTopicListFragment.f47600W0 = resourceTopicListFragment.m53545kb(this.f47679a);
                ResourceTopicListFragment.this.f47579G.setCurrentItem(this.f47679a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C13904o0(Context context) {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return ResourceTopicListFragment.this.f47579G.getAdapter().getCount();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(Color.parseColor("#0099ff")));
            linePagerIndicator.setMode(2);
            linePagerIndicator.setRoundRadius(C6514d.m23592a(context, 2.0f));
            linePagerIndicator.setLineHeight(C6514d.m23592a(context, 2.0f));
            linePagerIndicator.setLineWidth(C6514d.m23592a(context, 16.0f));
            return linePagerIndicator;
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, int index) {
            ScalePagerTitleView scalePagerTitleView = new ScalePagerTitleView(context);
            scalePagerTitleView.setText(((Object) ResourceTopicListFragment.this.f47579G.getAdapter().getPageTitle(index)) + "");
            scalePagerTitleView.setTextSize(15.0f);
            scalePagerTitleView.setMinScale(1.0f);
            scalePagerTitleView.setNormalColor(Color.parseColor("#666666"));
            scalePagerTitleView.setSelectedColor(Color.parseColor("#333333"));
            scalePagerTitleView.setOnClickListener(new a(index));
            return scalePagerTitleView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$p */
    public class C13905p extends C41850c {
        public C13905p(ImageView view) {
            super(view);
        }

        @Override // p1144z3.C41850c, p1144z3.AbstractC41857j
        /* renamed from: w */
        public void mo53587u(Bitmap bitmap) {
            super.mo53587u(bitmap);
            if (bitmap != null) {
                ResourceTopicListFragment.this.m53570zc(bitmap);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$p0 */
    public class C13906p0 extends FragmentStatePagerAdapter {

        /* renamed from: a */
        public List<Fragment> f47682a;

        /* renamed from: b */
        public List<LearningCommunity> f47683b;

        /* renamed from: c */
        public List<TopicTagsInfo> f47684c;

        /* renamed from: d */
        public Bundle f47685d;

        public /* synthetic */ C13906p0(ResourceTopicListFragment resourceTopicListFragment, FragmentManager fragmentManager, ViewOnApplyWindowInsetsListenerC13895k viewOnApplyWindowInsetsListenerC13895k) {
            this(fragmentManager);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object object) {
            return -2;
        }

        public C13906p0(FragmentManager fm2) {
            super(fm2);
            this.f47682a = new ArrayList();
            this.f47683b = new ArrayList();
            this.f47684c = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public void m53593g(Fragment fragment) {
            this.f47682a.add(fragment);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f47682a.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            return this.f47682a.get(position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int position) {
            List<LearningCommunity> list = this.f47683b;
            if (list != null && !list.isEmpty()) {
                if (position < 0 || position >= this.f47683b.size()) {
                    return null;
                }
                return this.f47683b.get(position).getName();
            }
            List<TopicTagsInfo> list2 = this.f47684c;
            if (list2 == null || list2.isEmpty() || position < 0 || position >= this.f47684c.size()) {
                return null;
            }
            return this.f47684c.get(position).getName();
        }

        /* renamed from: h */
        public void m53594h() {
            this.f47682a.clear();
            this.f47683b.clear();
            notifyDataSetChanged();
        }

        /* renamed from: i */
        public Fragment m53595i(int type) {
            List<LearningCommunity> list = this.f47683b;
            if (list == null || list.isEmpty()) {
                return null;
            }
            for (int i11 = 0; i11 < this.f47683b.size(); i11++) {
                if (this.f47683b.get(i11).getType() == type) {
                    return getItem(i11);
                }
            }
            return null;
        }

        /* renamed from: j */
        public Object m53596j(int position) {
            List<LearningCommunity> list = this.f47683b;
            if (list != null && !list.isEmpty()) {
                if (position < 0 || position >= this.f47683b.size()) {
                    return null;
                }
                return this.f47683b.get(position);
            }
            List<TopicTagsInfo> list2 = this.f47684c;
            if (list2 == null || list2.isEmpty() || position < 0 || position >= this.f47684c.size()) {
                return null;
            }
            return this.f47684c.get(position);
        }

        /* renamed from: k */
        public LearningCommunity m53597k(int type) {
            List<LearningCommunity> list = this.f47683b;
            if (list == null || list.isEmpty()) {
                return null;
            }
            for (int i11 = 0; i11 < this.f47683b.size(); i11++) {
                LearningCommunity learningCommunity = this.f47683b.get(i11);
                if (learningCommunity.getType() == type) {
                    return learningCommunity;
                }
            }
            return null;
        }

        /* renamed from: l */
        public String m53598l(int position) {
            List<TopicTagsInfo> list = this.f47684c;
            return (list == null || list.isEmpty() || position < 0 || position >= this.f47684c.size()) ? "" : this.f47684c.get(position).getUuid();
        }

        /* renamed from: m */
        public final void m53599m(Bundle bundle) {
            this.f47685d = bundle;
        }

        /* renamed from: n */
        public final void m53600n(List<LearningCommunity> communityList) {
            this.f47683b.clear();
            if (communityList != null) {
                this.f47683b.addAll(communityList);
            }
            this.f47682a.clear();
            for (LearningCommunity learningCommunity : communityList) {
                int type = learningCommunity.getType();
                String url = learningCommunity.getUrl();
                if (type == 1) {
                    this.f47682a.add(ResourceTopicListFragment.this.m53542ic(url, ""));
                } else if (type == 2) {
                    this.f47682a.add(ResourceTopicListFragment.this.m53542ic(url, ""));
                } else if (type == 4) {
                    TopicRootListFragment topicRootListFragmentM53835pb = TopicRootListFragment.m53835pb(this.f47685d);
                    topicRootListFragmentM53835pb.m53874Mb(ResourceTopicListFragment.this.f47567A1);
                    topicRootListFragmentM53835pb.m53875Nb(ResourceTopicListFragment.this.f47643z1);
                    this.f47682a.add(topicRootListFragmentM53835pb);
                } else if (type == 5) {
                    Resource resourceM54287b = C14125v.m54287b(ResourceTopicListFragment.this.f50677i);
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("group", ResourceTopicListFragment.this.f47628s);
                    bundle.putString("groupId", ResourceTopicListFragment.this.f47628s.getId());
                    bundle.putString("bbsId", ResourceTopicListFragment.this.f47628s.getBbsid());
                    bundle.putParcelable("folder", resourceM54287b);
                    bundle.putInt("from", 0);
                    bundle.putInt("aboutResourceCount", 1);
                    this.f47682a.add(GroupResourceFragmentNew.m58566ya(bundle));
                } else {
                    this.f47682a.add(ResourceTopicListFragment.this.m53542ic(url, ""));
                }
            }
        }

        /* renamed from: o */
        public final void m53601o(List<TopicTagsInfo> tagInfos) {
            this.f47684c.clear();
            TopicTagsInfo topicTagsInfo = new TopicTagsInfo();
            topicTagsInfo.setUuid("-1");
            topicTagsInfo.setName("全部");
            tagInfos.add(0, topicTagsInfo);
            this.f47684c.addAll(tagInfos);
            this.f47682a.clear();
            for (int i11 = 0; i11 < this.f47684c.size(); i11++) {
                TopicTagsInfo topicTagsInfo2 = this.f47684c.get(i11);
                Bundle bundle = new Bundle(this.f47685d);
                bundle.putParcelable("topicTagsInfo", topicTagsInfo2);
                TopicRootListFragment topicRootListFragmentM53835pb = TopicRootListFragment.m53835pb(bundle);
                if (i11 == 0) {
                    topicRootListFragmentM53835pb.m53874Mb(ResourceTopicListFragment.this.f47567A1);
                    topicRootListFragmentM53835pb.m53875Nb(ResourceTopicListFragment.this.f47643z1);
                    topicRootListFragmentM53835pb.m53866Hb(true);
                }
                this.f47682a.add(topicRootListFragmentM53835pb);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$q */
    public class ViewOnClickListenerC13907q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f47687a;

        public ViewOnClickListenerC13907q(final String val$imgUrl) {
            this.f47687a = val$imgUrl;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceTopicListFragment.this.m56489t9(this.f47687a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$q0 */
    public final class C13908q0 implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f47689a;

        /* renamed from: b */
        public HashMap<String, File> f47690b;

        public /* synthetic */ C13908q0(ResourceTopicListFragment resourceTopicListFragment, ViewOnApplyWindowInsetsListenerC13895k viewOnApplyWindowInsetsListenerC13895k) {
            this();
        }

        public C13908q0() {
        }

        public C13908q0(HashMap<String, String> fields, HashMap<String, File> files) {
            this.f47689a = fields;
            this.f47690b = files;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) throws Resources.NotFoundException {
            int id2 = loader.getId();
            ResourceTopicListFragment.this.getLoaderManager().destroyLoader(id2);
            switch (id2) {
                case ResourceTopicListFragment.f47542c2 /* 12177 */:
                    ResourceTopicListFragment.this.m53477rb(data);
                    break;
                case ResourceTopicListFragment.f47543d2 /* 12178 */:
                    ResourceTopicListFragment.this.m53556sb(data);
                    break;
                case ResourceTopicListFragment.f47545f2 /* 12180 */:
                    ResourceTopicListFragment.this.m53558tb(data);
                    break;
                case ResourceTopicListFragment.f47546g2 /* 12181 */:
                    ResourceTopicListFragment.this.m53560ub(data);
                    break;
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            switch (id2) {
                case ResourceTopicListFragment.f47542c2 /* 12177 */:
                case ResourceTopicListFragment.f47543d2 /* 12178 */:
                case ResourceTopicListFragment.f47545f2 /* 12180 */:
                    DataLoader dataLoader = new DataLoader(ResourceTopicListFragment.this.getActivity(), args);
                    dataLoader.setOnCompleteListener(ResourceTopicListFragment.this.f47578F1);
                    return dataLoader;
                case ResourceTopicListFragment.f47544e2 /* 12179 */:
                default:
                    return null;
                case ResourceTopicListFragment.f47546g2 /* 12181 */:
                    args.putSerializable("fieldsMap", this.f47689a);
                    args.putSerializable("filesMap", this.f47690b);
                    DataLoader dataLoader2 = new DataLoader(ResourceTopicListFragment.this.getActivity(), args);
                    dataLoader2.setOnCompleteListener(ResourceTopicListFragment.this.f47578F1);
                    return dataLoader2;
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$r */
    public class C13909r implements Observer<C32518b<TData<Group>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$r$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ResourceTopicListFragment.this.m53429Pb();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C13909r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Group>> apiResponse) throws Resources.NotFoundException {
            if (apiResponse.m132376g()) {
                C6335d.m22919d().m23008u().mo22909i("ResourceTopicListFragment", "mGroupInfoObserver.isSuccessful.");
                TData<Group> tData = apiResponse.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        ResourceTopicListFragment.this.f47596U.mo121849V();
                        ResourceTopicListFragment.this.m53566wc("", apiResponse, false);
                    } else {
                        ResourceTopicListFragment.this.f47583I.setVisibility(0);
                        ResourceTopicListFragment.this.f47583I.setOnClickListener(new a());
                        ResourceTopicListFragment.this.f47581H.setVisibility(8);
                        if (!C26117w.m106867s(apiResponse.f125855c.getErrorMsg())) {
                            C6518a.m23606k(ResourceTopicListFragment.this.getActivity(), apiResponse.f125855c.getErrorMsg()).m23623s();
                        }
                    }
                }
                ResourceTopicListFragment.this.m53500Jb();
                return;
            }
            if (apiResponse.m132373d()) {
                ResourceTopicListFragment.this.f47581H.setVisibility(8);
                C6518a.m23606k(ResourceTopicListFragment.this.getActivity(), ResourceTopicListFragment.this.getString(C8207R.string.error_network)).m23623s();
            } else {
                ResourceTopicListFragment.this.f47581H.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$r0 */
    public static class HandlerC13910r0 extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        WeakReference<ResourceTopicListFragment> weakReference;

        public /* synthetic */ HandlerC13910r0(ResourceTopicListFragment resourceTopicListFragment, ViewOnApplyWindowInsetsListenerC13895k viewOnApplyWindowInsetsListenerC13895k) {
            this(resourceTopicListFragment);
        }

        private HandlerC13910r0(ResourceTopicListFragment fragment) {
            this.weakReference = new WeakReference<>(fragment);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$s */
    public class C13911s implements InterfaceC26057a {
        public C13911s() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null) {
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() != 1) {
                C6518a.m23606k(ResourceTopicListFragment.this.f50677i, tData.getErrorMsg()).m23623s();
                return;
            }
            TopicRootListFragment topicRootListFragmentM53546lb = ResourceTopicListFragment.this.m53546lb();
            if (topicRootListFragmentM53546lb == null || !topicRootListFragmentM53546lb.isAdded()) {
                return;
            }
            topicRootListFragmentM53546lb.m53903lb();
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$t */
    public class C13912t implements DataLoader.OnCompleteListener {
        public C13912t() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            switch (loaderId) {
                case ResourceTopicListFragment.f47542c2 /* 12177 */:
                    DataParser.parseObject(context, result, Group.class);
                    break;
                case ResourceTopicListFragment.f47543d2 /* 12178 */:
                    DataParser.parseObject(context, result, TabResource.class);
                    break;
                case ResourceTopicListFragment.f47545f2 /* 12180 */:
                    DataParser.parseResultStatus(context, result);
                    break;
                case ResourceTopicListFragment.f47546g2 /* 12181 */:
                    DataParser.parseResultStatus(context, result);
                    break;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$u */
    public class ViewOnClickListenerC13913u implements View.OnClickListener {
        public ViewOnClickListenerC13913u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceTopicListFragment.this.m53429Pb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$v */
    public class C13914v implements SwipeBackLayout.InterfaceC26159c {
        public C13914v() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            ResourceTopicListFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$w */
    public class RunnableC13915w implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13915w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ResourceTopicListFragment.this.f47581H.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$x */
    public class ViewOnClickListenerC13916x implements View.OnClickListener {
        public ViewOnClickListenerC13916x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceTopicListFragment.this.m53510Qb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$y */
    public class C13917y implements C15859d2.b {
        public C13917y() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onFinish() {
            if (ResourceTopicListFragment.this.isAdded()) {
                ResourceTopicListFragment.this.f47638x.setEnabled(true);
                ResourceTopicListFragment.this.f47581H.setVisibility(8);
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onStart() {
            ResourceTopicListFragment.this.f47638x.setEnabled(false);
            ResourceTopicListFragment.this.f47581H.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onSuccess() {
            if (ResourceTopicListFragment.this.isAdded()) {
                ResourceTopicListFragment.this.f47628s.setStatus_join(1);
                ResourceTopicListFragment.this.f47628s.setMem_count(ResourceTopicListFragment.this.f47628s.getMem_count() + 1);
                ResourceTopicListFragment.this.m53568xc();
                TopicRootListFragment topicRootListFragmentM53546lb = ResourceTopicListFragment.this.m53546lb();
                if (topicRootListFragmentM53546lb != null && topicRootListFragmentM53546lb.isAdded()) {
                    topicRootListFragmentM53546lb.m53903lb();
                }
                if (TextUtils.isEmpty(ResourceTopicListFragment.this.f47590P)) {
                    EventBus.getDefault().post(new C14131c0("", 2));
                } else {
                    EventBus.getDefault().post(new C14131c0(ResourceTopicListFragment.this.f47590P, 1));
                }
                GroupManager.m53092I(ResourceTopicListFragment.this.f50677i).m53151q0(ResourceTopicListFragment.this.f50677i, ResourceTopicListFragment.this.f47628s.getId(), System.currentTimeMillis());
                C6518a.m23606k(ResourceTopicListFragment.this.f50677i, "欢迎加入" + ResourceTopicListFragment.this.f47628s.getName() + "小组，快去留下你的足迹吧").m23623s();
                GroupManager.m53092I(ResourceTopicListFragment.this.f50677i).m53128Y(ResourceTopicListFragment.this.f50677i, GroupManager.LoadMode.REFRESH);
                ResourceTopicListFragment.this.m53548mc();
                ResourceTopicListFragment.this.m53472oc();
                ResourceTopicListFragment.this.m53509Pc();
                ResourceTopicListFragment.this.m53503Lc(true);
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        /* renamed from: b */
        public void mo53605b(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "加入小组失败";
            }
            C6518a.m23606k(ResourceTopicListFragment.this.f50677i, failedMessage).m23623s();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        /* renamed from: a */
        public void mo53604a(TData<String> data) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$z */
    public class C13918z implements C15864e2.e {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.ResourceTopicListFragment$z$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ResourceTopicListFragment.this.getActivity() != null) {
                    ResourceTopicListFragment.this.getActivity().onBackPressed();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: d */
        public void mo53608d(Group group, String msg) {
            group.setCheck(0);
            if (C26117w.m106865q(msg)) {
                msg = "您的申请已发送成功";
            }
            C6518a.m23606k(ResourceTopicListFragment.this.getContext(), msg).m23623s();
            new Handler().postDelayed(new a(), 3000L);
        }

        public C13918z() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: c */
        public void mo53607c() {
            if (ResourceTopicListFragment.this.getActivity() != null) {
                ResourceTopicListFragment.this.getActivity().onBackPressed();
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: e */
        public void mo53609e(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "请求发送失败";
            }
            C6518a.m23606k(ResourceTopicListFragment.this.f50677i, failedMessage).m23623s();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: a */
        public void mo53606a(TData<String> data) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        public void onRequestStart() {
        }
    }

    /* renamed from: Ab */
    private boolean m53388Ab(Group group) {
        return group != null && group.getIsCheck() == 1;
    }

    /* renamed from: Fb */
    private boolean m53402Fb(Group group) {
        return (group == null || group.getGroupAuth() == null || group.getGroupAuth().getAddDataFolder() != 1) ? false : true;
    }

    /* renamed from: Hb */
    private boolean m53408Hb(Group group) {
        return group != null && group.getStatus_join() == 1;
    }

    /* renamed from: Gb */
    public final boolean m53497Gb(Group group) {
        return (group == null || group.getGroupAuth() == null || group.getGroupAuth().getAddMem() != 1) ? false : true;
    }

    /* renamed from: gc */
    public final void m53539gc() {
        C35164d.m139660j(2);
        Intent intent = new Intent(this.f50677i, (Class<?>) GroupProfileEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f47628s);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65026);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
    public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
        if (verticalOffset == 0) {
            if (this.f47625p1 != 0) {
                this.f47625p1 = 0;
            }
        } else if (Math.abs(verticalOffset) >= appBarLayout.getTotalScrollRange()) {
            if (this.f47625p1 != 1) {
                this.f47625p1 = 1;
            }
        } else if (this.f47625p1 != 2) {
            this.f47625p1 = 2;
        }
        Group group = this.f47628s;
        if (group == null || group.getExtendType() != 1) {
            if (verticalOffset >= 0) {
                this.f47596U.mo121881n0(true);
                this.f47579G.getParent().requestDisallowInterceptTouchEvent(true);
            } else {
                this.f47596U.mo121881n0(false);
                this.f47579G.getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else if (m53504Mb() != 4 || verticalOffset < 0) {
            this.f47596U.mo121881n0(false);
            this.f47579G.getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            this.f47596U.mo121881n0(true);
            this.f47579G.getParent().requestDisallowInterceptTouchEvent(true);
        }
        m53493Cc(appBarLayout, verticalOffset);
    }

    /* renamed from: Bc */
    private void m53391Bc() {
        m53438Tb("setSystemUI");
        if (m53491Bb()) {
            return;
        }
        Window window = getActivity().getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        getView().setSystemUiVisibility(1808);
        View view = this.f47601X;
        getView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC13895k(getView().getPaddingBottom(), view != null ? view.getPaddingTop() : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ec */
    public void m53399Ec() {
        if (this.f47599W == null) {
            this.f47632u.setText(this.f47628s.getName());
        } else if (m53543jb() == 0) {
            this.f47632u.setText(this.f47599W.getSimpleCourseInfo() != null ? this.f47599W.getSimpleCourseInfo().name : this.f47628s.getName());
        } else if (this.f47607a0 == null || this.f47603Y.size() < 1) {
            this.f47632u.setText(this.f47628s.getName());
        } else {
            this.f47632u.setText(this.f47607a0.getName());
        }
        this.f47632u.setTextSize(18.0f);
        m53519Wa();
    }

    /* renamed from: Ic */
    private void m53411Ic() throws Resources.NotFoundException {
        if (this.f47599W == null || m53543jb() == 0) {
            return;
        }
        m53396Dc(C8207R.drawable.blue_ic_up);
        CourseTopicListTitleBarDialog courseTopicListTitleBarDialog = new CourseTopicListTitleBarDialog(getActivity(), C8207R.style.StudyTheme_Light_Dialog);
        this.f47605Z = courseTopicListTitleBarDialog;
        courseTopicListTitleBarDialog.m61820m(this.f47635v1);
        this.f47605Z.setCanceledOnTouchOutside(false);
        this.f47605Z.setOnDismissListener(this.f47633u1);
        this.f47605Z.m61819l(this.f47603Y);
        this.f47605Z.m61818k(this.f47607a0);
        this.f47605Z.m61821n(36929);
        this.f47605Z.show();
    }

    /* renamed from: Kb */
    private boolean m53416Kb() {
        return this.f47628s.getHasRecs() > 0 || m53402Fb(this.f47628s);
    }

    /* renamed from: Kc */
    private void m53417Kc(String message) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(message);
        customerDialog.setCancelable(false);
        customerDialog.m24869N(getString(C8207R.string.schedule_join), new DialogInterfaceOnClickListenerC13889h()).m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC13887g()).show();
    }

    /* renamed from: Oc */
    private void m53426Oc() {
        C16007e c16007e = new C16007e();
        c16007e.m61922c(this.f47574D1.getOrders());
        c16007e.m61921b(new C13893j()).m61926a(0).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C13897l()).m61926a(1).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C13899m()).m61926a(2).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C13901n()).m61926a(3).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61925f(this.f50677i, this.f47596U);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pb */
    public void m53429Pb() throws Resources.NotFoundException {
        if (!NetworkUtils.isNetworkAvailable(this.f50677i)) {
            C6335d.m22919d().m23008u().mo22909i("ResourceTopicListFragment", "loadGroup.!NetworkAvailable.");
            GroupInTopicCache groupInTopicCacheM54451o = this.f47604Y0.m54451o(AccountManager.m97946E().m97969F().getPuid(), this.f47628s.getId());
            if (groupInTopicCacheM54451o != null) {
                m53566wc(groupInTopicCacheM54451o.getCacheContent(), null, true);
            } else {
                C6518a.m23606k(getContext(), "暂无数据").m23623s();
            }
            this.f47596U.mo121849V();
            return;
        }
        if (this.f47602X0) {
            this.f47581H.setVisibility(8);
        } else {
            this.f47581H.setVisibility(0);
        }
        this.f47583I.setVisibility(8);
        this.f47583I.setOnClickListener(null);
        HashMap map = new HashMap();
        int i11 = this.f47595T;
        if (i11 == 1) {
            map.put("sourceType", Integer.valueOf(i11));
        }
        C6335d.m22919d().m23008u().mo22909i("ResourceTopicListFragment", "loadGroup.getGroupInfo.");
        this.f47571C0.m61617b(this.f47628s.getBbsid(), this.f47628s.getId(), 256, map).observe(getViewLifecycleOwner(), this.f47576E1);
    }

    /* renamed from: Tc */
    private void m53439Tc() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f47628s);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra(C33665n.f128666z, selPersonInfo);
        intent.putExtra("canChangeReceiver", false);
        intent.putExtra(C10883e.f36843a, C10883e.f36833Q);
        intent.putExtra("tag", "circleId" + this.f47628s.getId());
        startActivityForResult(intent, 36928);
    }

    /* renamed from: Ua */
    private void m53441Ua(Uri videoUri) {
        if (videoUri == null) {
            return;
        }
        EditorData editorData = new EditorData();
        this.f47582H1 = editorData;
        editorData.setId(UUID.randomUUID().toString());
        f47521A2.execute(new RunnableC13886f0(videoUri));
    }

    /* renamed from: Vb */
    public static ResourceTopicListFragment m53443Vb(Bundle args) {
        ResourceTopicListFragment resourceTopicListFragment = new ResourceTopicListFragment();
        resourceTopicListFragment.setArguments(args);
        return resourceTopicListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Vc */
    public void m53444Vc() {
        if (this.f47579G == null || this.f47598V0 == null) {
            return;
        }
        m53508Ob();
    }

    /* renamed from: Za */
    private boolean m53450Za(Group group) {
        UserAuth userAuth = this.f47589O;
        return (userAuth == null || userAuth.getOperationAuth() == null || this.f47589O.getOperationAuth().getAdd() != 1) ? false : true;
    }

    /* renamed from: ac */
    private void m53452ac() {
        String rankUrl = this.f47628s.getRankUrl();
        if (C26117w.m106867s(rankUrl)) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(rankUrl);
        webViewerParams.setUseClientTool(0);
        Intent intent = new Intent(this.f50677i, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f50677i.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bc */
    public void m53454bc(String item) {
        if (C26117w.m106852d(item, f47530Q1)) {
            if (m53504Mb() != 5) {
                m53459fb();
                return;
            }
            Fragment fragmentM53595i = this.f47598V0.m53595i(5);
            if (fragmentM53595i != null && fragmentM53595i.isAdded() && (fragmentM53595i instanceof GroupResourceFragmentNew)) {
                ((GroupResourceFragmentNew) fragmentM53595i).m58573ea();
                return;
            }
            return;
        }
        if (C26117w.m106852d(item, f47524K1)) {
            m53533db();
            return;
        }
        if (C26117w.m106852d(item, f47525L1)) {
            m53439Tc();
            return;
        }
        if (C26117w.m106852d(item, f47528O1)) {
            C35164d.m139660j(0);
            m53528Zc();
            return;
        }
        if (C26117w.m106852d(item, f47534U1)) {
            C14125v.m54299n(getActivity(), this.f47628s.getId(), this.f47628s.getBbsid(), 0, TopicListActivity.f47780m);
            return;
        }
        if (C26117w.m106852d(item, f47533T1)) {
            m53463ib();
            return;
        }
        if (C26117w.m106852d(item, f47535V1)) {
            m53537fc();
            return;
        }
        if (C26117w.m106852d(item, f47523J1)) {
            C35164d.m139658h(1);
            m53528Zc();
            return;
        }
        if (C26117w.m106852d(item, f47536W1)) {
            m53552pb(this.f47628s.getGroupChatId());
            return;
        }
        if (C26117w.m106852d(item, f47526M1)) {
            m53517Uc();
            return;
        }
        if (C26117w.m106852d(item, f47537X1)) {
            m53514Sb();
            return;
        }
        if (C26117w.m106852d(item, f47538Y1) || C26117w.m106852d(item, f47539Z1)) {
            m53452ac();
            return;
        }
        if (C26117w.m106852d(item, f47529P1)) {
            m53515Sc();
            return;
        }
        if (C26117w.m106852d(item, f47531R1)) {
            m53534dc(0);
            return;
        }
        if (C26117w.m106852d(item, f47532S1)) {
            Group group = this.f47628s;
            if (group == null || group.getExtendType() != 1) {
                m53534dc(1);
                return;
            }
            Fragment item2 = this.f47598V0.getItem(this.f47579G.getCurrentItem());
            if (item2 != null && item2.isAdded() && (item2 instanceof GroupResourceFragmentNew)) {
                ((GroupResourceFragmentNew) item2).m58572Z9();
                return;
            } else {
                m53534dc(1);
                return;
            }
        }
        if (C26117w.m106852d(item, f47540a2)) {
            C35164d.m139657g(0);
            m53426Oc();
            return;
        }
        if (C26117w.m106852d(item, getString(C8207R.string.menu_group_add_resource))) {
            Fragment fragmentM53595i2 = this.f47598V0.m53595i(5);
            if (fragmentM53595i2 != null && fragmentM53595i2.isAdded() && (fragmentM53595i2 instanceof GroupResourceFragmentNew)) {
                ((GroupResourceFragmentNew) fragmentM53595i2).m58571Ma();
                return;
            }
            return;
        }
        if (C26117w.m106852d(item, getString(C8207R.string.topic_delete_reason))) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("group", this.f47628s);
            bundle.putParcelable("courseGroupClassInfo", this.f47607a0);
            bundle.putString("topTitleText", getString(C8207R.string.topic_delete_reason));
            bundle.putInt("recycleType", 2);
            bundle.putBoolean("choiceModel", false);
            TopicRecycleBinActivity.m55633c7(this.f50677i, bundle);
            return;
        }
        if (C26117w.m106852d(item, getString(C8207R.string.personcenter_myTopic))) {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("group", this.f47628s);
            bundle2.putBoolean("choiceModel", false);
            UsersTopicTabActivity.m55948h5(this.f50677i, bundle2);
            return;
        }
        if (C26117w.m106852d(item, getString(C8207R.string.topic_i_participate_in))) {
            Bundle bundle3 = new Bundle();
            bundle3.putParcelable("group", this.f47628s);
            Intent intent = new Intent(this.f50677i, (Class<?>) TopicParticipateActivity.class);
            intent.putExtras(bundle3);
            if (!Activity.class.isInstance(this.f50677i)) {
                intent.addFlags(268435456);
            }
            this.f50677i.startActivity(intent);
            return;
        }
        if (C26117w.m106852d(item, f47541b2)) {
            Bundle bundle4 = new Bundle();
            bundle4.putParcelable("group", this.f47628s);
            Intent intent2 = new Intent(this.f50677i, (Class<?>) CourseGroupAdvancedSetup.class);
            intent2.putExtras(bundle4);
            if (!Activity.class.isInstance(this.f50677i)) {
                intent2.addFlags(268435456);
            }
            this.f50677i.startActivityForResult(intent2, 62248);
            return;
        }
        if (m53504Mb() == 1) {
            m53530bb(item, 1);
        } else if (m53504Mb() == 2) {
            m53530bb(item, 2);
        } else if (m53504Mb() == 3) {
            m53530bb(item, 3);
        }
    }

    /* renamed from: fb */
    private void m53459fb() {
        Intent intent = new Intent(this.f50677i, (Class<?>) TopicCreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCreate", true);
        bundle.putInt("from", 61217);
        bundle.putParcelable("courseGroupClassInfo", this.f47607a0);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f47628s);
        bundle.putBoolean("isResFolder", false);
        intent.putExtras(bundle);
        startActivityForResult(intent, 13809);
    }

    /* renamed from: ib */
    private void m53463ib() {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(7);
        sourceData.setGroup(this.f47628s);
        C13449m.m51823M(getActivity(), sourceData);
    }

    /* renamed from: mb */
    private List<String> m53469mb() {
        ArrayList arrayList = new ArrayList();
        GroupAuth groupAuth = this.f47628s.getGroupAuth();
        if (!m53494Db()) {
            if (groupAuth.getAddMem() == 1) {
                arrayList.add(f47528O1);
            } else {
                arrayList.add(f47523J1);
            }
        }
        if (this.f47598V0 != null) {
            if (!m53502Lb() && m53504Mb() == 5 && groupAuth.getAddData() == 1) {
                m53490Ac(arrayList);
            }
        } else if (groupAuth.getAddData() == 1) {
            m53490Ac(arrayList);
        }
        if ((groupAuth.getAddTopicFolder() == 1 || m53543jb() != 0) && m53494Db()) {
            arrayList.add(f47530Q1);
        }
        if (groupAuth.getBatchOperation() == 1) {
            arrayList.add(f47531R1);
        }
        groupAuth.getShowActivityManage();
        if (groupAuth.getShowRank2() == 1 && m53494Db()) {
            arrayList.add(f47539Z1);
        }
        if (!m53495Eb(this.f47628s) || m53504Mb() == 4) {
            arrayList.add(f47540a2);
        }
        if (!m53494Db() && !m53495Eb(this.f47628s) && groupAuth.getBatchOperation() == 1) {
            arrayList.add(f47532S1);
        } else if (!m53494Db() && groupAuth.getBatchOperation() == 1 && m53504Mb() == 4) {
            arrayList.add(f47532S1);
        }
        if (!m53494Db()) {
            arrayList.add(getResources().getString(C8207R.string.personcenter_myTopic));
        }
        if (this.f47628s.getGroupAuth().getShowDelReason() == 1) {
            if (!m53494Db()) {
                groupAuth.getAddMem();
            } else if (m53543jb() == 0) {
                arrayList.add(getString(C8207R.string.topic_delete_reason));
            }
        }
        if (groupAuth.getShowActivityManage() == 1 && m53494Db() && m53543jb() > 0) {
            arrayList.add(f47525L1);
        }
        groupAuth.getShowForward();
        if (m53494Db() && m53543jb() == 0) {
            arrayList.add(getString(C8207R.string.topic_i_participate_in));
        }
        if (m53494Db() && m53543jb() == 1) {
            arrayList.add(f47541b2);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oc */
    public void m53472oc() {
        Intent intent = new Intent();
        intent.setAction(WebAppViewerActivity.f85997q);
        LocalBroadcastManager.getInstance(getContext()).sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qb */
    public void m53475qb() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C10355f0.m39447G0());
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(1);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setSupportExp(arrayList);
        cloudSelectRules.setSubscribeSupportExp(new ArrayList());
        cloudSelectRules.setFilterType(CloudFragment.Category.video.name());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39766k(getContext(), cloudSelectRules).observe(this, new C13884e0());
    }

    /* renamed from: zb */
    private void m53489zb(View rootView) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        View viewFindViewById = rootView.findViewById(C8207R.id.toolbar);
        this.f47601X = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC13892i0());
        this.f47617h1 = (CollapsingToolbarLayout) rootView.findViewById(C8207R.id.collapsing_toolbar);
        this.f47618i1 = rootView.findViewById(C8207R.id.header_view);
        this.f47619j1 = rootView.findViewById(C8207R.id.list_view_layout);
        this.f47615f1 = rootView.findViewById(C8207R.id.viewTitleBar);
        ImageView imageView = (ImageView) rootView.findViewById(C8207R.id.iv_write_topic);
        this.f47620k1 = imageView;
        imageView.setOnClickListener(this);
        this.f47621l1 = rootView.findViewById(C8207R.id.rl_llBarLayout);
        this.f47622m1 = rootView.findViewById(C8207R.id.il_search_bar);
        this.f47623n1 = rootView.findViewById(C8207R.id.ve_view_rounded);
        this.f47624o1 = rootView.findViewById(C8207R.id.line);
        this.f47596U = (SmartRefreshLayout) rootView.findViewById(C8207R.id.pull_refresh_resource);
        this.f47597V = rootView.findViewById(C8207R.id.tablayout_below_divider);
        this.f47585K = (AppBarLayout) rootView.findViewById(C8207R.id.appbar);
        this.f47586L = (CoordinatorLayout) rootView.findViewById(C8207R.id.clbarLayout);
        this.f47630t = rootView.findViewById(C8207R.id.parentView);
        Button button = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f47616g1 = button;
        button.setContentDescription("返回");
        this.f47616g1.setOnClickListener(this);
        this.f47632u = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        if (this.f47599W == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = (int) C6514d.m23592a(this.f50677i, 40.0f);
            layoutParams.rightMargin = (int) C6514d.m23592a(this.f50677i, 122.0f);
            layoutParams.addRule(15);
            this.f47632u.setGravity(3);
            this.f47632u.setLayoutParams(layoutParams);
        }
        Button button2 = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f47634v = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) rootView.findViewById(C25727R.id.btnRight1);
        this.f47636w = button3;
        button3.setOnClickListener(this);
        this.f47636w.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_topic_notice, 0, 0, 0);
        this.f47636w.setBackgroundResource(0);
        Button button4 = (Button) rootView.findViewById(C8207R.id.btnRight2);
        this.f47638x = button4;
        button4.setOnClickListener(this);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.searchBar);
        this.f47640y = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        CircleImageView circleImageView = (CircleImageView) rootView.findViewById(C8207R.id.ga_avatar);
        this.f47642z = circleImageView;
        circleImageView.setOnClickListener(this);
        this.f47566A = (TextView) rootView.findViewById(C8207R.id.tv_name);
        this.f47568B = (TextView) rootView.findViewById(C8207R.id.tv_member_count);
        this.f47570C = (TextView) rootView.findViewById(C8207R.id.tv_topic_count);
        this.f47573D = (ImageView) rootView.findViewById(C8207R.id.iv_group_cover);
        MagicIndicator magicIndicator = (MagicIndicator) rootView.findViewById(C8207R.id.tabs_home_page);
        this.f47575E = magicIndicator;
        magicIndicator.setVisibility(8);
        this.f47577F = new CommonNavigator(getContext());
        DispatchViewPager dispatchViewPager = (DispatchViewPager) rootView.findViewById(C8207R.id.vp_resource);
        this.f47579G = dispatchViewPager;
        dispatchViewPager.setCanScroll(false);
        C14184l0 c14184l0 = new C14184l0(this.f50677i);
        c14184l0.m54794b(0);
        c14184l0.m54793a(this.f47579G);
        View viewFindViewById3 = rootView.findViewById(C8207R.id.pbWait);
        this.f47581H = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        View viewFindViewById4 = rootView.findViewById(C8207R.id.reload);
        this.f47583I = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
        this.f47579G.addOnPageChangeListener(this.f47639x1);
        this.f47596U.mo121848U(new C13894j0());
        this.f47585K.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this);
        this.f47632u.setMaxLines(2);
        m53399Ec();
        this.f47609b0 = (TextView) rootView.findViewById(C8207R.id.tvResentMessage);
        this.f47611c0 = (TextView) rootView.findViewById(C8207R.id.tvChatTime);
        m53567xb();
        View viewFindViewById5 = rootView.findViewById(C8207R.id.rltopiccheckview);
        this.f47584J = viewFindViewById5;
        viewFindViewById5.setOnClickListener(this);
        m53555rc();
    }

    /* renamed from: Ac */
    public final void m53490Ac(List<String> menus) {
        if (this.f47628s.getGroupAuth().getAddDataFolder() == 1) {
            menus.add(getString(C8207R.string.menu_group_list_new_folder));
        }
        if (this.f47628s.getGroupAuth().getAddData() == 1) {
            menus.add(f47532S1);
            menus.add(getString(C8207R.string.menu_group_add_resource));
        }
    }

    /* renamed from: Bb */
    public final boolean m53491Bb() {
        return this.f47631t1 == 0;
    }

    /* renamed from: Cb */
    public final boolean m53492Cb() {
        List<LearningCommunity> list;
        Group group = this.f47628s;
        return (group == null || group.getExtendType() != 1 || (list = this.f47610b1) == null || list.isEmpty() || this.f47610b1.size() != 1 || this.f47610b1.get(0).getType() == 4) ? false : true;
    }

    /* renamed from: Db */
    public boolean m53494Db() {
        return this.f47628s.getDeptId() == 10000;
    }

    /* renamed from: Eb */
    public final boolean m53495Eb(Group mGroup) {
        return mGroup != null && mGroup.getExtendType() == 1;
    }

    /* renamed from: Hc */
    public void m53498Hc() throws Resources.NotFoundException {
        if (this.f47598V0 == null) {
            this.f47598V0 = new C13906p0(this, getChildFragmentManager(), null);
        }
        int currentItem = this.f47579G.getCurrentItem();
        this.f47598V0.m53594h();
        this.f47579G.removeAllViews();
        Bundle bundle = new Bundle();
        bundle.putAll(getArguments());
        bundle.putParcelable("group", this.f47628s);
        bundle.putParcelable("courseGroupClassInfo", this.f47607a0);
        if (this.f47603Y != null) {
            C12265d.m47318b().m47322e(CreateTopicActivityNew.f51319j1, this.f47603Y);
        }
        bundle.putParcelable(CreateTopicActivityNew.f51322m1, this.f47606Z0);
        bundle.putBoolean(TopicRootListFragment.f47945A1, this.f47602X0);
        bundle.putBoolean(TopicRootListFragment.f47948D1, m53543jb() == 0);
        bundle.putString(TopicSubListFragment.f55034H2, this.f47627r1);
        Group group = this.f47628s;
        if (group != null) {
            if (group.getExtendType() == 1) {
                List<LearningCommunity> extendItem = this.f47628s.getExtendItem();
                this.f47610b1 = extendItem;
                if (extendItem != null && !extendItem.isEmpty()) {
                    this.f47598V0.m53599m(bundle);
                    this.f47598V0.m53600n(this.f47610b1);
                }
            } else {
                Group group2 = this.f47628s;
                if (group2 == null || group2.getCircleLabel() == null || !C26117w.m106867s(this.f47627r1)) {
                    if (!m53491Bb()) {
                        this.f47623n1.setVisibility(0);
                    }
                    TopicRootListFragment topicRootListFragmentM53835pb = TopicRootListFragment.m53835pb(bundle);
                    topicRootListFragmentM53835pb.m53874Mb(this.f47567A1);
                    topicRootListFragmentM53835pb.m53875Nb(this.f47643z1);
                    this.f47598V0.m53593g(topicRootListFragmentM53835pb);
                } else {
                    ArrayList arrayList = new ArrayList(this.f47628s.getCircleLabel());
                    if (arrayList.isEmpty()) {
                        if (!m53491Bb()) {
                            this.f47623n1.setVisibility(0);
                        }
                        TopicRootListFragment topicRootListFragmentM53835pb2 = TopicRootListFragment.m53835pb(bundle);
                        topicRootListFragmentM53835pb2.m53874Mb(this.f47567A1);
                        topicRootListFragmentM53835pb2.m53875Nb(this.f47643z1);
                        this.f47598V0.m53593g(topicRootListFragmentM53835pb2);
                    } else {
                        this.f47623n1.setVisibility(8);
                        C13906p0 c13906p0 = this.f47598V0;
                        if (c13906p0 != null) {
                            c13906p0.m53594h();
                        }
                        this.f47598V0.m53599m(new Bundle(bundle));
                        this.f47598V0.m53601o(arrayList);
                    }
                }
            }
        }
        m53499Ib();
        try {
            this.f47579G.setAdapter(this.f47598V0);
            Group group3 = this.f47628s;
            if (group3 == null || group3.getExtendType() != 1) {
                if (this.f47608a1 == null) {
                    this.f47608a1 = new C13904o0(getContext());
                }
            } else if (this.f47608a1 == null) {
                this.f47608a1 = new C13902n0(getContext());
            }
            this.f47577F.setAdapter(this.f47608a1);
            this.f47577F.setAdjustMode(false);
            this.f47577F.setIndicatorOnTop(true);
            this.f47575E.setNavigator(this.f47577F);
            this.f47575E.m156238c(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        m53509Pc();
        if (currentItem >= this.f47598V0.getCount()) {
            currentItem = 0;
        }
        if (currentItem != 0) {
            this.f47579G.setCurrentItem(currentItem);
        }
        if (this.f47612c1) {
            m53520Wb();
            this.f47612c1 = false;
        }
    }

    /* renamed from: Ib */
    public final boolean m53499Ib() {
        return this.f47628s.getShowChatRoom() == 1;
    }

    /* renamed from: Jb */
    public final void m53500Jb() {
        Group group = this.f47628s;
        if (group != null) {
            if (group.getCircleLabel() == null || this.f47628s.getCircleLabel().size() <= 0) {
                C6784m.m24779o(this.f47624o1, false);
            } else {
                C6784m.m24779o(this.f47624o1, true);
            }
        }
    }

    /* renamed from: Jc */
    public final boolean m53501Jc(String user, int addMem, int isCreate) {
        if (user.equals("0")) {
            return true;
        }
        if ((user.equals("1") || user.equals("15")) && addMem == 1) {
            return true;
        }
        return user.equals("5") && isCreate == 1;
    }

    /* renamed from: Lb */
    public final boolean m53502Lb() {
        List<TopicTagsInfo> circleLabel;
        Group group = this.f47628s;
        return (group == null || (circleLabel = group.getCircleLabel()) == null || circleLabel.isEmpty()) ? false : true;
    }

    /* renamed from: Mb */
    public final int m53504Mb() {
        Object objM53596j;
        C13906p0 c13906p0 = this.f47598V0;
        if (c13906p0 == null || (objM53596j = c13906p0.m53596j(this.f47579G.getCurrentItem())) == null || !(objM53596j instanceof LearningCommunity)) {
            return 0;
        }
        return ((LearningCommunity) objM53596j).getType();
    }

    /* renamed from: Mc */
    public final void m53505Mc(boolean isShow) {
        if (!isShow) {
            this.f47640y.setVisibility(8);
            this.f47597V.setVisibility(8);
            return;
        }
        m53405Gc();
        if (m53416Kb()) {
            Group group = this.f47628s;
            if (group != null && group.getExtendType() == 1) {
                List<LearningCommunity> list = this.f47610b1;
                if (list == null || list.isEmpty() || this.f47610b1.size() != 1) {
                    return;
                }
                this.f47575E.setVisibility(8);
                this.f47597V.setVisibility(8);
                return;
            }
            if (m53502Lb()) {
                this.f47575E.setVisibility(0);
                this.f47597V.setVisibility(0);
                return;
            }
            Group group2 = this.f47628s;
            if (group2 == null || group2.getExtendType() == 1) {
                return;
            }
            this.f47575E.setVisibility(8);
            this.f47597V.setVisibility(8);
        }
    }

    /* renamed from: Nb */
    public final void m53506Nb(String dialogTitle) {
        if (this.f47628s.getStatus_join() != 1) {
            C15859d2 c15859d2M61111h = C15859d2.m61111h(this.f50677i, this.f47628s, getLoaderManager(), f47544e2);
            c15859d2M61111h.m61116j(new C13917y());
            c15859d2M61111h.m61115g(this.f47630t, dialogTitle, new C13918z());
        }
    }

    /* renamed from: Nc */
    public final void m53507Nc(int isExpanded) {
        Group group = this.f47628s;
        if (group == null || group.getExtendType() != 1) {
            this.f47640y.setVisibility(0);
            if (isExpanded == 1) {
                m53554qc();
                return;
            }
            return;
        }
        LearningCommunity learningCommunityM53597k = this.f47598V0.m53597k(1);
        if ((m53504Mb() == 1 && learningCommunityM53597k != null && !TextUtils.isEmpty(learningCommunityM53597k.getSearchUrl())) || m53504Mb() == 4 || m53504Mb() == 5) {
            this.f47640y.setVisibility(0);
            if (isExpanded == 1) {
                m53554qc();
                return;
            }
            return;
        }
        this.f47640y.setVisibility(8);
        if (isExpanded == 1) {
            m53554qc();
        }
    }

    /* renamed from: Ob */
    public final void m53508Ob() {
        Fragment item = this.f47598V0.getItem(this.f47579G.getCurrentItem());
        if (item == null || !item.isAdded()) {
            return;
        }
        if (item instanceof TopicRootListFragment) {
            ((TopicRootListFragment) item).m53863Fb();
        } else if (item instanceof ResourceListFragment) {
            ((ResourceListFragment) item).m53380A9();
        }
    }

    /* renamed from: Pc */
    public final void m53509Pc() {
        Group group = this.f47628s;
        if (group == null || group.getExtendType() != 1) {
            if (m53502Lb() && C26117w.m106867s(this.f47627r1)) {
                this.f47575E.setVisibility(0);
                this.f47597V.setVisibility(0);
                return;
            } else {
                this.f47575E.setVisibility(8);
                this.f47597V.setVisibility(8);
                return;
            }
        }
        List<LearningCommunity> list = this.f47610b1;
        if (list == null || list.isEmpty() || this.f47610b1.size() != 1) {
            this.f47575E.setVisibility(0);
            this.f47597V.setVisibility(0);
        } else {
            this.f47575E.setVisibility(8);
            this.f47597V.setVisibility(8);
        }
    }

    /* renamed from: Qb */
    public final void m53510Qb() {
        m53512Rb(this.f47628s);
    }

    /* renamed from: Qc */
    public final void m53511Qc(boolean isShow) {
        if (!isShow) {
            this.f47584J.setVisibility(8);
            return;
        }
        Group group = this.f47628s;
        if (group != null) {
            if (group.getExtendType() == 1) {
                this.f47584J.setVisibility(8);
            } else if (m53497Gb(this.f47628s)) {
                this.f47584J.setVisibility(0);
            } else {
                this.f47584J.setVisibility(8);
            }
        }
    }

    /* renamed from: Rb */
    public void m53512Rb(Group group) {
        this.f47628s = group;
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86755K9(1, this.f47628s.getId(), -1L, 0));
        getLoaderManager().destroyLoader(f47543d2);
        this.f47581H.setVisibility(0);
        this.f47583I.setVisibility(8);
        getLoaderManager().initLoader(f47543d2, bundle, new C13908q0(this, null));
    }

    /* renamed from: Rc */
    public final void m53513Rc(String title) {
        if (m53388Ab(this.f47628s)) {
            m53506Nb(getString(C8207R.string.join_group_dialog_title_message));
        } else {
            m53417Kc(title);
        }
    }

    /* renamed from: Sc */
    public final void m53515Sc() {
        Intent intent = new Intent(this.f50677i, (Class<?>) GroupTopicSettingActivity.class);
        intent.putExtra("group", this.f47628s);
        startActivity(intent);
    }

    /* renamed from: Ub */
    public final String m53516Ub(String avatarUrl, int width, int height) {
        m53438Tb("newAvatarUrl");
        return ImageUrlBuilder.m98169l(avatarUrl).m98180k(width).m98174e(height).m98171b();
    }

    /* renamed from: Uc */
    public final void m53517Uc() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164700Q0(), this.f47628s.getId(), AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 17));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(getActivity(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Va */
    public final void m53518Va() {
        C40279a c40279a = new C40279a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f50677i.getResources().getString(C8207R.string.attach_take_pic));
        arrayList.add(this.f50677i.getResources().getString(C8207R.string.choose_pick));
        arrayList.add(this.f50677i.getResources().getString(C8207R.string.choose_from_cloud));
        c40279a.m163559i(this.f50677i, arrayList);
        c40279a.m163576z(this.f47630t);
        c40279a.m163574x(new C13882d0());
    }

    /* renamed from: Wa */
    public final void m53519Wa() {
        this.f47632u.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC13896k0());
    }

    /* renamed from: Wb */
    public final void m53520Wb() {
        CommonNavigator commonNavigator = this.f47577F;
        if (commonNavigator != null) {
            commonNavigator.notifyDataSetChanged();
        }
        m53500Jb();
        C13906p0 c13906p0 = this.f47598V0;
        if (c13906p0 != null) {
            c13906p0.notifyDataSetChanged();
        }
    }

    /* renamed from: Xa */
    public final void m53522Xa() {
        this.f47566A.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC13898l0());
    }

    /* renamed from: Xb */
    public final void m53523Xb() {
        if (this.f47628s == null) {
            return;
        }
        if (this.f47598V0 != null && m53504Mb() == 1) {
            if (this.f47628s.getStatus_join() == 1) {
                m53518Va();
                return;
            } else {
                m53506Nb(null);
                return;
            }
        }
        if (this.f47628s.getStatus_join() != 1) {
            m53506Nb(null);
            return;
        }
        this.f47638x.setEnabled(true);
        if (ServiceAppConfig.getCurConfig().getNoPhone() == 0 && TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPhone())) {
            C16756d.m64950c(getContext());
            return;
        }
        if (C16758f.m64957a(getContext(), false)) {
            Intent intent = new Intent(getActivity(), (Class<?>) CreateTopicActivityNew.class);
            Bundle bundle = new Bundle();
            TopicTagsInfo topicTagsInfo = this.f47600W0;
            if (topicTagsInfo != null) {
                bundle.putParcelable("createTopicLable", topicTagsInfo);
            }
            if (!C26117w.m106867s(this.f47627r1)) {
                bundle.putInt("topicType", 15);
                bundle.putString(TopicSubListFragment.f55034H2, this.f47627r1);
            }
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f47628s);
            bundle.putParcelable("courseGroupClassInfo", this.f47607a0);
            if (this.f47603Y != null) {
                C12265d.m47318b().m47322e(CreateTopicActivityNew.f51319j1, this.f47603Y);
            }
            bundle.putParcelable(CreateTopicActivityNew.f51322m1, this.f47606Z0);
            bundle.putBoolean("isStudent", m53543jb() == 0);
            intent.putExtra("args", bundle);
            startActivityForResult(intent, 65298);
        }
    }

    /* renamed from: Xc */
    public final void m53524Xc(List<ImportFileInfo> chooseList, List<CloudDiskFile1> chooseCloudDiskFile1) {
        Intent intent = new Intent(getContext(), (Class<?>) TopicUploadActivity.class);
        Bundle bundle = new Bundle();
        if (chooseList != null && !chooseList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(chooseList);
            bundle.putSerializable("selectFile", arrayList);
        }
        if (chooseCloudDiskFile1 != null && !chooseCloudDiskFile1.isEmpty()) {
            bundle.putSerializable("selectCloudDiskFile1", (Serializable) chooseCloudDiskFile1);
        }
        Group group = this.f47628s;
        if (group != null) {
            bundle.putString("bbsid", !TextUtils.isEmpty(group.getBbsid()) ? this.f47628s.getBbsid() : "");
        }
        intent.putExtras(bundle);
        startActivityForResult(intent, 20633);
    }

    /* renamed from: Ya */
    public final void m53525Ya() {
        AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) ((CoordinatorLayout.LayoutParams) this.f47585K.getLayoutParams()).getBehavior();
        if (behavior != null) {
            this.f47591P0 = behavior.getTopAndBottomOffset();
        }
    }

    /* renamed from: Yb */
    public final void m53526Yb() {
        Bundle bundle = new Bundle();
        bundle.putString("kw", "");
        bundle.putString("groupId", this.f47628s.getId());
        bundle.putInt(C10883e.f36843a, C10883e.f36853f);
        bundle.putParcelable("group", this.f47628s);
        C8107h.m31046a(this.f50677i, NoticeListFragment.class, bundle);
    }

    /* renamed from: Zb */
    public final void m53527Zb() {
        if (this.f47628s != null) {
            int iM53504Mb = m53504Mb();
            if (iM53504Mb != 5) {
                if (iM53504Mb != 1) {
                    C14125v.m54304s(getActivity(), this.f47628s, null, this.f47607a0, (ChatCourseInfo) getArguments().getParcelable("clazzData"));
                    return;
                }
                LearningCommunity learningCommunityM53597k = this.f47598V0.m53597k(1);
                if (learningCommunityM53597k == null || TextUtils.isEmpty(learningCommunityM53597k.getSearchUrl())) {
                    return;
                }
                C32300a.m131644a().m131646b().mo4595a(this.f50677i, new WebLink().setTitle("").setToolbarType(0).setUrl(learningCommunityM53597k.getSearchUrl()));
                return;
            }
            Intent intent = new Intent(this.f50677i, (Class<?>) TopicResouceSearchActivity.class);
            Bundle bundle = new Bundle();
            Resource resourceM54287b = C14125v.m54287b(this.f50677i);
            bundle.putParcelable("group", this.f47628s);
            bundle.putString("groupId", this.f47628s.getId());
            bundle.putString("bbsId", this.f47628s.getBbsid());
            bundle.putParcelable("folder", resourceM54287b);
            bundle.putInt("from", 0);
            bundle.putInt("aboutResourceCount", 1);
            intent.putExtra("args", bundle);
            this.f50677i.startActivity(intent);
        }
    }

    /* renamed from: ab */
    public void m53529ab(int type) {
        Bundle bundle = new Bundle();
        bundle.putInt("canChooseOriginalImg", 1);
        bundle.putSerializable(C41240a.f149751n, new ArrayList());
        bundle.putInt("imgMaxSize", 1);
        bundle.putInt(C41240a.f149752o, type);
        C40307a.m163709c().mo63222i(this.f50677i, this, bundle, 62242);
    }

    /* renamed from: bb */
    public final void m53530bb(String item, int souceType) {
        List<LearningCommMenu> menu;
        LearningCommunity learningCommunityM53597k = this.f47598V0.m53597k(souceType);
        if (learningCommunityM53597k == null || (menu = learningCommunityM53597k.getMenu()) == null || menu.isEmpty()) {
            return;
        }
        for (LearningCommMenu learningCommMenu : menu) {
            int type = learningCommMenu.getType();
            int toolbarType = learningCommMenu.getToolbarType();
            String name = learningCommMenu.getName();
            String url = learningCommMenu.getUrl();
            if (type == 1 || type == 2 || type == 3) {
                if (C26117w.m106852d(item, name)) {
                    WebLink webLink = new WebLink();
                    webLink.setTitle(name);
                    webLink.setUrl(url);
                    webLink.setToolbarType(toolbarType);
                    C32300a.m131644a().m131646b().mo4595a(this.f50677i, webLink);
                }
            }
        }
    }

    /* renamed from: cb */
    public final Attachment m53531cb(AttChatGroup chatGroup) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(30);
        AttMission attMission = new AttMission();
        attMission.setAtype(37);
        attachment.setAtt_mission(attMission);
        attachment.setAtt_chat_group(chatGroup);
        return attachment;
    }

    /* renamed from: db */
    public final void m53533db() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f47628s);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(this.f50677i, (Class<?>) CreateChatOrAddMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(C33665n.f128666z, selPersonInfo);
        bundle.putInt("chatCreateFrom", 1);
        intent.putExtras(bundle);
        startActivityForResult(intent, f47548i2);
    }

    /* renamed from: eb */
    public void m53535eb(String messageId, String groupName, ArrayList<String> logos) {
        AttChatGroup attChatGroup = new AttChatGroup();
        attChatGroup.setGroupId(messageId);
        attChatGroup.setListPic(logos);
        attChatGroup.setGroupName(groupName);
        ArrayList arrayList = new ArrayList();
        arrayList.add(m53531cb(attChatGroup));
        C14167f.m54592c().m54594b(this.f50677i, this.f47628s, AccountManager.m97946E().m97969F(), arrayList, new C13911s());
    }

    /* renamed from: fc */
    public final void m53537fc() {
        Intent intent = new Intent(getActivity(), (Class<?>) GroupMissionActivity.class);
        intent.putExtra(CreateTopicActivityNew.f51311b1, this.f47628s);
        startActivity(intent);
    }

    /* renamed from: gb */
    public final HashMap<String, String> m53538gb() {
        HashMap<String, String> map = new HashMap<>();
        if (C26117w.m106865q(AccountManager.m97946E().m97969F().getUid())) {
            map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        } else {
            map.put("uid", AccountManager.m97946E().m97969F().getUid());
        }
        Group group = this.f47628s;
        if (group != null) {
            if (!TextUtils.isEmpty(group.getBbsid())) {
                map.put("bbsid", this.f47628s.getBbsid());
                return map;
            }
            map.put("circleId", this.f47628s.getId());
        }
        return map;
    }

    /* renamed from: hc */
    public final void m53541hc() {
        if (this.f47628s == null || C33147g.m134601b(150L)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f47628s);
        TopicCheckListActivity.m55481T4(this.f50677i, bundle);
    }

    /* renamed from: ic */
    public final Fragment m53542ic(String url, String title) {
        WebViewerParams webViewerParams = new WebViewerParams();
        if (!C26117w.m106867s(url)) {
            url = !url.contains("?") ? url.concat("?cxs_toolbar_immersed=1") : url.concat("&cxs_toolbar_immersed=1");
        }
        webViewerParams.setUrl(url);
        if (!TextUtils.isEmpty(title)) {
            webViewerParams.setTitle(title);
        }
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        webViewerParams.setCanLandscape(false);
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        return WebAppViewerFragment.m93488qa(webViewerParams);
    }

    /* renamed from: jb */
    public int m53543jb() {
        CourseGroupInfo courseGroupInfo = this.f47599W;
        if (courseGroupInfo == null) {
            return -1;
        }
        return courseGroupInfo.getRole();
    }

    /* renamed from: jc */
    public final void m53544jc() {
        if (this.f47599W == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("ResourceTopicListFragment", "pariseCourseGroupInfo..");
        String classInfos = this.f47599W.getClassInfos();
        if (C26117w.m106867s(classInfos)) {
            this.f47603Y = new ArrayList<>();
            return;
        }
        ArrayList<CourseGroupClassItem> arrayList = (ArrayList) C41243d.m166798a().m107936s(classInfos, new C13888g0().m2969g());
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.f47603Y = arrayList;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            CourseGroupClassItem courseGroupClassItem = arrayList.get(i11);
            if (courseGroupClassItem != null) {
                courseGroupClassItem.setbName(courseGroupClassItem.getName());
                courseGroupClassItem.setbId(i11);
            }
        }
        int position = this.f47599W.getPosition();
        if (position == -1) {
            this.f47607a0 = CourseTopicListTitleBarDialog.m61812h(this.f47599W.getCourseId(), m53543jb());
        } else {
            if (position < 0 || position >= arrayList.size()) {
                return;
            }
            this.f47607a0 = arrayList.get(position);
        }
    }

    /* renamed from: kb */
    public final TopicTagsInfo m53545kb(int index) {
        int i11 = index - 1;
        if (!m53502Lb()) {
            return null;
        }
        List<TopicTagsInfo> circleLabel = this.f47628s.getCircleLabel();
        if (i11 < 0 || i11 >= circleLabel.size()) {
            return null;
        }
        return circleLabel.get(i11);
    }

    /* renamed from: lb */
    public final TopicRootListFragment m53546lb() {
        Fragment item;
        C13906p0 c13906p0 = this.f47598V0;
        if (c13906p0 == null || (item = c13906p0.getItem(this.f47579G.getCurrentItem())) == null || !item.isAdded() || !(item instanceof TopicRootListFragment)) {
            return null;
        }
        return (TopicRootListFragment) item;
    }

    /* renamed from: lc */
    public final void m53547lc(int pWebSourceType) {
        Fragment fragmentM53595i = this.f47598V0.m53595i(pWebSourceType);
        if (fragmentM53595i != null && fragmentM53595i.isAdded() && (fragmentM53595i instanceof WebAppViewerFragment)) {
            WebAppViewerFragment webAppViewerFragment = (WebAppViewerFragment) fragmentM53595i;
            if (webAppViewerFragment.m93541Z9() != null) {
                webAppViewerFragment.m93541Z9().m106556z();
            }
        }
    }

    /* renamed from: mc */
    public final void m53548mc() {
        Intent intent = new Intent();
        intent.setAction(WebAppGroupSupermaketFragment.f85992h1);
        LocalBroadcastManager.getInstance(getContext()).sendBroadcast(intent);
    }

    /* renamed from: nb */
    public final List<String> m53549nb() {
        ArrayList arrayList = new ArrayList();
        GroupAuth groupAuth = this.f47628s.getGroupAuth();
        if (groupAuth.getAddMem() == 1) {
            arrayList.add(f47528O1);
        } else {
            arrayList.add(f47523J1);
        }
        if (m53402Fb(this.f47628s)) {
            m53490Ac(arrayList);
        }
        groupAuth.getShowForward();
        return arrayList;
    }

    /* renamed from: nc */
    public final void m53550nc(boolean isSendTag) {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f47628s);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(this.f50677i, (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra(C33665n.f128666z, selPersonInfo);
        intent.putExtra("canChangeReceiver", false);
        if (isSendTag) {
            intent.putExtra("tag", "circleId" + this.f47628s.getId());
        }
        startActivity(intent);
    }

    /* renamed from: ob */
    public final List<String> m53551ob() {
        LearningCommunity learningCommunityM53597k;
        List<LearningCommMenu> menu;
        List<LearningCommMenu> menu2;
        List<LearningCommMenu> menu3;
        ArrayList arrayList = new ArrayList();
        GroupAuth groupAuth = this.f47628s.getGroupAuth();
        if (groupAuth.getAddMem() == 1) {
            arrayList.add(f47528O1);
        } else {
            arrayList.add(f47523J1);
        }
        if (m53504Mb() == 1) {
            LearningCommunity learningCommunityM53597k2 = this.f47598V0.m53597k(1);
            if (learningCommunityM53597k2 != null && (menu3 = learningCommunityM53597k2.getMenu()) != null && !menu3.isEmpty()) {
                for (LearningCommMenu learningCommMenu : menu3) {
                    int type = learningCommMenu.getType();
                    String name = learningCommMenu.getName();
                    String user = learningCommMenu.getUser();
                    if (type == 1 && m53501Jc(user, groupAuth.getAddMem(), groupAuth.getModifyName())) {
                        arrayList.add(name);
                    }
                }
            }
        } else if (m53504Mb() == 2) {
            LearningCommunity learningCommunityM53597k3 = this.f47598V0.m53597k(2);
            if (learningCommunityM53597k3 != null && (menu2 = learningCommunityM53597k3.getMenu()) != null && !menu2.isEmpty()) {
                for (LearningCommMenu learningCommMenu2 : menu2) {
                    int type2 = learningCommMenu2.getType();
                    String name2 = learningCommMenu2.getName();
                    String user2 = learningCommMenu2.getUser();
                    if (type2 == 2 && m53501Jc(user2, groupAuth.getAddMem(), groupAuth.getModifyName())) {
                        arrayList.add(name2);
                    }
                }
            }
        } else if (m53504Mb() == 3 && (learningCommunityM53597k = this.f47598V0.m53597k(3)) != null && (menu = learningCommunityM53597k.getMenu()) != null && !menu.isEmpty()) {
            for (LearningCommMenu learningCommMenu3 : menu) {
                int type3 = learningCommMenu3.getType();
                String name3 = learningCommMenu3.getName();
                String user3 = learningCommMenu3.getUser();
                if (type3 == 3 && m53501Jc(user3, groupAuth.getAddMem(), groupAuth.getModifyName())) {
                    arrayList.add(name3);
                }
            }
        }
        groupAuth.getShowForward();
        return arrayList;
    }

    /* renamed from: pb */
    public final void m53552pb(String groupChatId) {
        Intent intent = new Intent(this.f50677i, (Class<?>) ChattingActivity.class);
        Bundle bundle = new Bundle();
        bundle.getParcelable("group");
        bundle.putString("imGroupName", groupChatId);
        intent.putExtras(bundle);
        this.f50677i.startActivity(intent);
    }

    /* renamed from: pc */
    public final void m53553pc() {
        CustomerDialog customerDialog = new CustomerDialog(this.f50677i);
        customerDialog.m24858C("此群聊需要被邀请人同意才能加入,确定发送群聊？");
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC13903o()).m24864I(getString(C8207R.string.comment_cancle), null).show();
    }

    /* renamed from: qc */
    public final void m53554qc() {
        if (this.f47625p1 == 1) {
            this.f47585K.setExpanded(false);
        } else {
            this.f47585K.setExpanded(true);
        }
    }

    /* renamed from: rc */
    public final void m53555rc() {
        m53438Tb("setBgVagueTitle");
        if (this.f47599W != null) {
            this.f47631t1 = 0;
        }
        if (this.f47631t1 == 1) {
            this.f47615f1.setBackground(null);
            this.f47615f1.setBackgroundResource(0);
            this.f47616g1.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_g_t_back, 0, 0, 0);
            this.f47632u.setTextColor(-1);
            return;
        }
        this.f47621l1.setVisibility(8);
        if (C26117w.m106867s(this.f47627r1)) {
            this.f47622m1.setVisibility(0);
        }
    }

    @Subscribe
    public void refreshGroupInfoChatRoom(C40739b type) throws Resources.NotFoundException {
        int i11 = type.f148390a;
        if (i11 == 5) {
            m53547lc(1);
        } else {
            this.f47628s.setShowChatRoom(i11);
            m53498Hc();
        }
    }

    @Subscribe
    public void refreshTopicHomeTags(C40752o pTopicTagsEvent) throws Resources.NotFoundException {
        if (pTopicTagsEvent != null) {
            int i11 = pTopicTagsEvent.f148406a;
            if (i11 != 1) {
                if (i11 == 3) {
                    this.f47608a1 = null;
                    m53429Pb();
                    return;
                }
                return;
            }
            Group group = this.f47628s;
            if (group == null || group.getExtendType() == 1) {
                this.f47613d1 = true;
                this.f47602X0 = true;
                this.f47612c1 = false;
            } else {
                this.f47602X0 = false;
                this.f47612c1 = true;
            }
            m53429Pb();
        }
    }

    /* renamed from: sc */
    public final void m53557sc() {
        if (!m53408Hb(this.f47628s)) {
            this.f47636w.setVisibility(8);
        } else if (this.f47599W == null) {
            this.f47636w.setVisibility(0);
        }
    }

    /* renamed from: tc */
    public final void m53559tc() {
        if (!m53408Hb(this.f47628s)) {
            this.f47638x.setText(getString(C8207R.string.grouplist_join));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f47638x.getLayoutParams();
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = (int) C6514d.m23592a(getActivity(), 5.0f);
                this.f47638x.setLayoutParams(marginLayoutParams);
            }
            this.f47638x.setMinWidth((int) C6514d.m23592a(getActivity(), 48.0f));
            this.f47638x.setTextColor(Color.parseColor("#FFFFFF"));
            this.f47638x.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f47638x.setBackgroundResource(C25727R.drawable.bg_round_rect_blue);
            if (this.f47628s.getIsShow() == 0) {
                this.f47638x.setVisibility(8);
                m53496Fc(1, true);
                return;
            }
            m53496Fc(1, false);
            TopicRootListFragment topicRootListFragmentM53546lb = m53546lb();
            if (topicRootListFragmentM53546lb != null && topicRootListFragmentM53546lb.isAdded()) {
                topicRootListFragmentM53546lb.m53877Ob(true);
            }
            this.f47638x.setVisibility(0);
            return;
        }
        if (this.f47598V0 != null) {
            this.f47579G.getCurrentItem();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f47638x.getLayoutParams();
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.rightMargin = 0;
            this.f47638x.setLayoutParams(marginLayoutParams2);
        }
        this.f47638x.setMinWidth(0);
        this.f47638x.setText("");
        if (this.f47631t1 == 1) {
            this.f47638x.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_g_topic_search, 0, 0, 0);
            this.f47638x.setBackgroundResource(0);
            this.f47572C1 = 1;
            this.f47638x.setVisibility(0);
            if (m53450Za(this.f47628s)) {
                m53496Fc(1, true);
                return;
            } else {
                m53496Fc(1, false);
                return;
            }
        }
        this.f47638x.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_write_topic_24dp, 0, 0, 0);
        this.f47638x.setContentDescription("写话题");
        this.f47638x.setBackgroundResource(0);
        this.f47572C1 = 0;
        if (m53450Za(this.f47628s)) {
            this.f47638x.setVisibility(0);
            m53496Fc(1, true);
        } else {
            this.f47638x.setVisibility(8);
            m53496Fc(1, false);
        }
    }

    /* renamed from: ub */
    public final void m53560ub(Result data) {
        this.f47581H.setVisibility(8);
        if (data.getStatus() != 1) {
            String message = data.getMessage();
            if (C26117w.m106865q(message)) {
                message = "抱歉，小组封面修改失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(this.f50677i, message).m23623s();
            return;
        }
        try {
            List list = (List) new Gson().m107936s(new JSONObject(data.getRawData()).optJSONObject("data").optString("introduceImgList"), new C13880c0().m2969g());
            if (list != null) {
                this.f47628s.getIntroduceImgList().clear();
                this.f47628s.getIntroduceImgList().addAll(list);
                m53569yc();
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e("ResourceTopicListFragment", "handleUpdateCoverFinish e", e11);
        }
    }

    /* renamed from: uc */
    public final void m53561uc() {
        if (this.f47631t1 == 1) {
            this.f47634v.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left_new, 0, 0, 0);
        } else {
            this.f47634v.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
            this.f47634v.setContentDescription("设置");
        }
        this.f47634v.setText("");
        this.f47634v.setBackgroundResource(C8207R.color.transparent);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f47634v.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = (int) C6514d.m23592a(getActivity(), 0.0f);
            this.f47634v.setLayoutParams(marginLayoutParams);
        }
        if (m53504Mb() == 1 || m53504Mb() == 2 || m53504Mb() == 3 || m53504Mb() == 6) {
            if (m53551ob().isEmpty()) {
                this.f47634v.setVisibility(8);
                return;
            } else {
                this.f47634v.setVisibility(0);
                return;
            }
        }
        if (m53469mb().isEmpty()) {
            this.f47634v.setVisibility(8);
        } else {
            this.f47634v.setVisibility(0);
        }
    }

    @Subscribe
    public void updateTopicCheckSubscribe(C40754q updateTopicCheck) {
        if (updateTopicCheck.f148417a != 1) {
            m53511Qc(false);
            return;
        }
        Group group = this.f47628s;
        if (group == null || group.getTopicNeedCheckCount() <= 0) {
            m53511Qc(false);
        } else {
            m53511Qc(true);
        }
    }

    /* renamed from: vb */
    public final void m53562vb() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f47632u.getContext().getSystemService("input_method");
        if (inputMethodManager == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.f47632u.getApplicationWindowToken(), 0);
    }

    /* renamed from: vc */
    public final void m53563vc() {
        if (!m53408Hb(this.f47628s) || !C26117w.m106867s(this.f47627r1)) {
            this.f47634v.setVisibility(8);
            return;
        }
        C13906p0 c13906p0 = this.f47598V0;
        if (c13906p0 == null) {
            m53561uc();
            return;
        }
        Object objM53596j = c13906p0.m53596j(this.f47579G.getCurrentItem());
        if (objM53596j == null || !(objM53596j instanceof LearningCommunity)) {
            m53561uc();
            return;
        }
        LearningCommunity learningCommunity = (LearningCommunity) objM53596j;
        if (learningCommunity.getType() == 5) {
            m53561uc();
            this.f47638x.setVisibility(0);
            this.f47638x.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_g_topic_search, 0, 0, 0);
            this.f47638x.setBackgroundResource(0);
            this.f47572C1 = 1;
            m53496Fc(1, false);
            return;
        }
        if (learningCommunity.getType() == 1) {
            m53561uc();
            if (this.f47631t1 == 1) {
                this.f47638x.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_g_topic_search, 0, 0, 0);
                this.f47638x.setBackgroundResource(0);
                this.f47572C1 = 1;
                m53496Fc(2, true);
            } else {
                this.f47572C1 = 0;
                this.f47638x.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_share_chat_add, 0, 0, 0);
                this.f47638x.setText("");
                this.f47638x.setBackgroundResource(C8207R.color.transparent);
            }
            this.f47638x.setVisibility(0);
            return;
        }
        if (learningCommunity.getType() != 4) {
            m53561uc();
            this.f47638x.setVisibility(8);
            m53496Fc(1, !m53495Eb(this.f47628s));
        } else {
            m53561uc();
            this.f47638x.setVisibility(0);
            this.f47638x.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_g_topic_search, 0, 0, 0);
            this.f47638x.setBackgroundResource(0);
            this.f47572C1 = 1;
            m53496Fc(1, true);
        }
    }

    /* renamed from: wb */
    public final void m53565wb() throws Resources.NotFoundException {
        if (this.f47602X0) {
            return;
        }
        m53498Hc();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d1  */
    /* renamed from: wc */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m53566wc(String context, C32518b<TData<Group>> apiResponse, boolean isLocalData) throws Resources.NotFoundException {
        boolean z11;
        this.f47581H.setVisibility(8);
        long lastUpdateTime = this.f47628s.getLastUpdateTime();
        if (isLocalData) {
            this.f47628s = (Group) C41243d.m166798a().m107935r(context, Group.class);
        } else {
            Group data = apiResponse.f125855c.getData();
            this.f47628s = data;
            if (data != null) {
                C6335d.m22919d().m23008u().mo22909i("ResourceTopicListFragment", "mGroupgetBbsid = " + this.f47628s.getBbsid());
                List<LearningCommunity> extendItem = this.f47628s.getExtendItem();
                if (extendItem != null) {
                    C6335d.m22919d().m23008u().mo22909i("ResourceTopicListFragment", "extendItem = " + extendItem.toString());
                    for (LearningCommunity learningCommunity : extendItem) {
                        int type = learningCommunity.getType();
                        C6335d.m22919d().m23008u().mo22909i("ResourceTopicListFragment", "l = " + learningCommunity.toString());
                        if (type == 6) {
                            z11 = true;
                            break;
                        }
                    }
                    z11 = false;
                    C8744l2.m33520e(this.f50677i).m33527j(this.f47628s.getId(), this.f47628s.getName(), !z11 ? "6" : "");
                    this.f47604Y0.m54455v(this.f47628s.getId(), this.f47628s.getId(), 1, AccountManager.m97946E().m97969F().getPuid(), C41243d.m166798a().m107913D(this.f47628s));
                } else {
                    z11 = false;
                    C8744l2.m33520e(this.f50677i).m33527j(this.f47628s.getId(), this.f47628s.getName(), !z11 ? "6" : "");
                    this.f47604Y0.m54455v(this.f47628s.getId(), this.f47628s.getId(), 1, AccountManager.m97946E().m97969F().getPuid(), C41243d.m166798a().m107913D(this.f47628s));
                }
            }
        }
        if (lastUpdateTime > 0) {
            this.f47628s.setLastUpdateTime(lastUpdateTime);
        }
        if (this.f47628s.getGroupAuth() == null) {
            this.f47628s.setGroupAuth(new GroupAuth());
        }
        int isShow = this.f47628s.getIsShow();
        int showTopicList = this.f47628s.getShowTopicList();
        m53565wb();
        TopicRootListFragment topicRootListFragmentM53546lb = m53546lb();
        Group group = this.f47628s;
        if (group != null && group.getExtendType() == 1 && topicRootListFragmentM53546lb != null && topicRootListFragmentM53546lb.isAdded()) {
            topicRootListFragmentM53546lb.m53912yb(this.f47628s);
            if (this.f47613d1) {
                EventBus.getDefault().post(new C40753p());
            }
            this.f47613d1 = false;
        }
        this.f47602X0 = false;
        if (showTopicList == 1 || m53408Hb(this.f47628s) || isShow != 0) {
            m53503Lc(true);
        } else {
            m53503Lc(false);
        }
        Group group2 = this.f47628s;
        if (group2 != null) {
            if (group2.getTopicNeedCheck() != 1 || this.f47628s.getTopicNeedCheckCount() <= 0) {
                m53511Qc(false);
            } else {
                m53511Qc(true);
            }
        }
    }

    /* renamed from: xb */
    public final void m53567xb() throws Resources.NotFoundException {
        CourseGroupInfo courseGroupInfo = this.f47599W;
        if (courseGroupInfo == null || courseGroupInfo.getRole() == 0) {
            return;
        }
        this.f47632u.setOnClickListener(this);
        m53396Dc(C8207R.drawable.blue_ic_down);
    }

    /* renamed from: yc */
    public final void m53569yc() {
        List<String> introduceImgList = this.f47628s.getIntroduceImgList();
        if (introduceImgList != null && !introduceImgList.isEmpty()) {
            int width = (C6515e.m23596a(getActivity()).getWidth() * 25) / 75;
            String str = introduceImgList.get(0);
            if (TextUtils.equals(this.f47628s.getLogo_img().getImgUrl(), str)) {
                ViewGroup.LayoutParams layoutParams = this.f47573D.getLayoutParams();
                layoutParams.height = width;
                this.f47573D.setLayoutParams(layoutParams);
                ComponentCallbacks2C5403c.m17356G(this).mo17592t().load(m53516Ub(str, 1080, 1080)).m17544j1(new C13905p(this.f47573D));
            } else {
                C26119y.m106940p(getActivity(), str, this.f47573D);
            }
            GroupAuth groupAuth = this.f47628s.getGroupAuth();
            if (groupAuth != null && groupAuth.getModifyShowPic() == 1) {
                m56488s9(1);
                this.f47573D.setOnClickListener(new ViewOnClickListenerC13907q(str));
            }
            this.f47573D.setVisibility(0);
        }
        m53525Ya();
    }

    /* renamed from: zc */
    public final void m53570zc(Bitmap bitmap) {
        m53438Tb("setHeaderBackground");
        this.f47573D.setImageBitmap(bitmap);
        Blurry.with(getContext()).async().radius(10).sampling(3).from(bitmap).into(this.f47573D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Dc */
    public void m53396Dc(int id2) throws Resources.NotFoundException {
        Drawable drawable = getResources().getDrawable(id2);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f47632u.setCompoundDrawables(null, null, drawable, null);
            this.f47632u.setCompoundDrawablePadding(20);
        }
    }

    /* renamed from: Gc */
    private void m53405Gc() {
        m53568xc();
        m53399Ec();
        if (this.f47628s.getLogo_img() != null) {
            C26119y.m106942q(this.f50677i, ImageUrlBuilder.m98169l(this.f47628s.getLogo_img().getLitimg()).m98180k(120).m98171b(), this.f47642z, C25727R.drawable.icon_user_head_portrait);
        }
        this.f47566A.setText(this.f47628s.getName());
        m53522Xa();
        if (this.f47628s.isShowTopicCount() && this.f47628s.isShowMemberCount()) {
            this.f47568B.setText(this.f47628s.getS_topicCount2() + "话题  |  " + this.f47628s.getS_memCount2() + "人");
        } else if (this.f47628s.isShowTopicCount() && !this.f47628s.isShowMemberCount()) {
            this.f47568B.setText(this.f47628s.getS_topicCount2() + "话题");
        } else if (!this.f47628s.isShowTopicCount() && this.f47628s.isShowMemberCount()) {
            this.f47568B.setText(this.f47628s.getS_memCount2() + "人");
        } else {
            this.f47568B.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.f47628s.getIntroduce())) {
            this.f47570C.setVisibility(0);
            this.f47570C.setText(this.f47628s.getIntroduce());
        } else {
            this.f47570C.setVisibility(8);
        }
        m53569yc();
        new C14097a(this.f47628s, AccountManager.m97946E().m97969F(), this.f50677i).m54175k(this.f47641y1);
    }

    /* renamed from: Tb */
    private void m53438Tb(String log) {
        C6335d.m22919d().m23008u().mo22909i(getClass().getSimpleName(), log);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Yc */
    public void m53448Yc() {
        C8162a.m31301a(getActivity().getCurrentFocus());
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(1);
        c13697b.m52642q(true);
        if (C40307a.m163710d().mo63242c()) {
            c13697b.m52641p(258);
            c13697b.m52640o("正在语音通话，请稍后再试");
        } else {
            c13697b.m52641p(258);
        }
        c13697b.m52629d(2);
        c13697b.m52635j(1);
        C40307a.m163709c().mo63233t(this.f50677i, this, c13697b.m52626a(), 62241);
    }

    /* renamed from: kc */
    private void m53466kc() {
        List<String> listM53551ob;
        Group group;
        if (m53502Lb() && (group = this.f47628s) != null && group.getExtendType() != 1) {
            listM53551ob = m53469mb();
        } else if (m53504Mb() != 1 && m53504Mb() != 2 && m53504Mb() != 3 && m53504Mb() != 6) {
            if (m53504Mb() == 5) {
                listM53551ob = m53549nb();
            } else {
                listM53551ob = m53469mb();
            }
        } else {
            listM53551ob = m53551ob();
        }
        C2978c c2978c = new C2978c();
        c2978c.m4399d(getActivity(), listM53551ob, this.f47574D1);
        c2978c.m4404i(this.f50677i, C8096R.mipmap.cl_toolbar_menu_background_r20dp);
        c2978c.m4409n(this.f47634v, 8388693, (int) C6514d.m23592a(getContext(), 2.0f), -C33961g.m137143a(getContext(), 2.0f));
        c2978c.m4405j(new C13891i(c2978c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rb */
    public void m53477rb(Result result) throws Resources.NotFoundException {
        if (result.getStatus() == 1) {
            this.f47581H.setVisibility(8);
            long lastUpdateTime = this.f47628s.getLastUpdateTime();
            Group group = (Group) result.getData();
            this.f47628s = group;
            if (lastUpdateTime > 0) {
                group.setLastUpdateTime(lastUpdateTime);
            }
            if (this.f47628s.getGroupAuth() == null) {
                this.f47628s.setGroupAuth(new GroupAuth());
            }
            int isShow = this.f47628s.getIsShow();
            m53565wb();
            this.f47602X0 = false;
            if (!m53408Hb(this.f47628s) && isShow == 0) {
                m53503Lc(false);
            } else {
                m53503Lc(true);
            }
            this.f47596U.mo121849V();
            return;
        }
        this.f47583I.setVisibility(0);
        this.f47583I.setOnClickListener(new ViewOnClickListenerC13913u());
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* renamed from: yb */
    private void m53486yb() {
        Resources resources = getActivity().getResources();
        f47524K1 = resources.getString(C8207R.string.pcenter_notes_group_topic_groupchat);
        f47525L1 = resources.getString(C8207R.string.pcenter_notes_group_topic_sendNotice);
        f47527N1 = resources.getString(C8207R.string.pcenter_notes_group_topic_groupsetting);
        f47523J1 = resources.getString(C8207R.string.pcenter_notes_group_topic_groupinfo);
        f47528O1 = resources.getString(C8207R.string.pcenter_notes_group_topic_setting);
        f47530Q1 = resources.getString(C8207R.string.pcenter_notes_group_topic_createFolder);
        f47533T1 = resources.getString(C8207R.string.pcenter_notes_group_topic_forward);
        f47538Y1 = resources.getString(C8207R.string.pcenter_notes_group_topic_rank);
        f47529P1 = resources.getString(C8207R.string.pcenter_notes_group_topic_topicsetting);
        f47531R1 = resources.getString(C8207R.string.menu_group_ht_manage);
        f47532S1 = resources.getString(C8207R.string.menu_group_list_edit);
        f47540a2 = resources.getString(C8207R.string.menu_group_topic_sort);
    }

    /* renamed from: Cc */
    public final void m53493Cc(AppBarLayout appBarLayout, int verticalOffset) {
        if (m53491Bb()) {
            return;
        }
        float fAbs = Math.abs(verticalOffset) / (appBarLayout.getHeight() - this.f47617h1.getMinimumHeight());
        this.f47632u.setAlpha(fAbs);
        float f11 = 1.0f - fAbs;
        this.f47618i1.setAlpha(f11);
        if (f11 == 0.0f) {
            this.f47632u.setVisibility(0);
            this.f47618i1.setVisibility(4);
        } else {
            this.f47632u.setVisibility(4);
            this.f47618i1.setVisibility(0);
        }
    }

    /* renamed from: Fc */
    public final void m53496Fc(int type, boolean isShow) {
        if (m53491Bb()) {
            C6335d.m22919d().m23008u().mo22909i("ResourceTopicListFragment", "setfloatingWindow isClassVagueStyle");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("ResourceTopicListFragment", "setfloatingWindow type = " + type + " ;isShow = " + isShow + " ;isEssence = " + this.f47637w1);
        if (type == 1) {
            this.f47620k1.setImageResource(C8207R.drawable.ic_write_topic_60dp);
            if (isShow) {
                if (this.f47637w1) {
                    this.f47620k1.setVisibility(8);
                    return;
                } else {
                    this.f47620k1.setVisibility(0);
                    return;
                }
            }
            this.f47620k1.setVisibility(8);
            return;
        }
        if (type == 2) {
            this.f47620k1.setImageResource(C8207R.drawable.iocn_meun_addvideo);
            if (isShow) {
                this.f47620k1.setVisibility(0);
            } else {
                this.f47620k1.setVisibility(8);
            }
        }
    }

    /* renamed from: Lc */
    public final void m53503Lc(boolean isShow) {
        m53505Mc(isShow);
        if (isShow) {
            this.f47579G.setVisibility(0);
            m53507Nc(0);
        } else {
            this.f47579G.setVisibility(8);
            this.f47575E.setVisibility(8);
        }
    }

    /* renamed from: Sb */
    public final void m53514Sb() {
        getLoaderManager().destroyLoader(f47545f2);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86894U7(AccountManager.m97946E().m97969F().getPuid(), this.f47628s.getId()));
        getLoaderManager().initLoader(f47545f2, bundle, new C13908q0(this, null));
    }

    /* renamed from: Wc */
    public final void m53521Wc(Uri uri) {
        UriFile.factory().mo22841d().mo22828a(getContext(), uri).observe(this, new C13876a0());
        this.f47614e1.m61683c().observe(this, new C13878b0());
    }

    /* renamed from: Zc */
    public final void m53528Zc() {
        m53539gc();
    }

    /* renamed from: cc */
    public void m53532cc() throws Resources.NotFoundException {
        if (m53504Mb() != 1 && m53504Mb() != 2) {
            Group group = this.f47628s;
            if (group != null && group.getExtendType() != 1) {
                this.f47602X0 = false;
                this.f47612c1 = true;
                m53429Pb();
                return;
            } else {
                this.f47602X0 = true;
                this.f47612c1 = false;
                m53429Pb();
                EventBus.getDefault().post(new C40753p());
                return;
            }
        }
        m53547lc(m53504Mb());
        this.f47596U.mo121849V();
    }

    /* renamed from: dc */
    public final void m53534dc(int vagueType) {
        C6335d.m22919d().m23008u().mo22909i("ResourceTopicListFragment", "openBatchEdit = " + vagueType);
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", null);
        bundle.putParcelable("group", this.f47628s);
        bundle.putParcelable("courseGroupClassInfo", this.f47607a0);
        if (m53494Db()) {
            bundle.putString("batchEditTitle", f47531R1);
        } else if (vagueType == 1) {
            bundle.putString("batchEditTitle", f47532S1);
            bundle.putInt(BatchEditTopicFolderActivity.f49156Z, 1);
        } else {
            bundle.putString("batchEditTitle", f47531R1);
            bundle.putInt(BatchEditTopicFolderActivity.f49156Z, 2);
        }
        TopicRootListFragment topicRootListFragmentM53546lb = m53546lb();
        if (topicRootListFragmentM53546lb != null && topicRootListFragmentM53546lb.isAdded()) {
            C12265d.m47318b().m47322e("topicList", topicRootListFragmentM53546lb.m53869Ka());
        }
        BatchEditTopicFolderActivity.m55035B6(getActivity(), bundle);
    }

    /* renamed from: ec */
    public final void m53536ec(String chatId, CourseGroupClassItem mSelectClass, Course course) {
        if (!C26117w.m106867s(chatId) && course != null) {
            Clazz clazz = new Clazz();
            clazz.f23564id = mSelectClass.getClassId();
            clazz.bbsid = mSelectClass.getClassBbsid();
            clazz.chatid = mSelectClass.getChatId();
            clazz.course = course;
            C6934g.m25647g().m25668k(this.f50677i, clazz, false);
        }
    }

    /* renamed from: hb */
    public final String m53540hb(int count) {
        if (count < 100000) {
            return this.f47628s.getMem_count() + "人";
        }
        return "10万+人";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        MobclickAgent.onEvent(this.f50677i, "getIntoBBSSection");
        m53391Bc();
    }

    @Override // com.chaoxing.mobile.group.p230ui.ChangeAvatarBaseFragmet, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws Resources.NotFoundException {
        Bundle bundleExtra;
        TopicRootListFragment topicRootListFragmentM53546lb;
        List list;
        CourseTopicListTitleBarDialog courseTopicListTitleBarDialog;
        TopicRootListFragment topicRootListFragmentM53546lb2;
        Bundle bundleExtra2;
        Bundle bundleExtra3;
        TopicRootListFragment topicRootListFragmentM53546lb3;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 13809) {
            if (resultCode == -1 && data != null && data.getExtras().getInt("folderType") != 2 && (topicRootListFragmentM53546lb3 = m53546lb()) != null && topicRootListFragmentM53546lb3.isAdded()) {
                topicRootListFragmentM53546lb3.m53904nb(true);
                return;
            }
            return;
        }
        if (requestCode == 13810) {
            if (resultCode == -1 && (bundleExtra3 = data.getBundleExtra("data")) != null) {
                String string = bundleExtra3.getString("groupChatId");
                if (!C26117w.m106865q(string)) {
                    this.f47628s.setGroupChatId(string);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65298) {
            if (data != null && data.getLongExtra("TopicId", 0L) > 0) {
                C14183l.m54785a().m54786b();
                TopicRootListFragment topicRootListFragmentM53546lb4 = m53546lb();
                if (topicRootListFragmentM53546lb4 != null && isAdded()) {
                    topicRootListFragmentM53546lb4.m53903lb();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65026) {
            if (data != null && (bundleExtra2 = data.getBundleExtra("data")) != null) {
                Group group = (Group) bundleExtra2.getParcelable("group");
                if (bundleExtra2.getBoolean("isQuit")) {
                    this.f50677i.onBackPressed();
                }
                if (group != null) {
                    this.f47628s = group;
                    m53429Pb();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 36928) {
            if (resultCode == -1 && (topicRootListFragmentM53546lb2 = m53546lb()) != null && topicRootListFragmentM53546lb2.isAdded()) {
                topicRootListFragmentM53546lb2.m53903lb();
                return;
            }
            return;
        }
        if (requestCode == 36929) {
            if (resultCode == -1 && (courseTopicListTitleBarDialog = this.f47605Z) != null) {
                courseTopicListTitleBarDialog.m61817j(data);
                return;
            }
            return;
        }
        if (requestCode == 62242) {
            if (resultCode == -1 && (list = (List) data.getSerializableExtra(C41240a.f149751n)) != null && list.size() > 0) {
                String mediaPath = ((AlbumItem) list.get(0)).getMediaPath();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ImportFileInfo(mediaPath));
                m53524Xc(arrayList, null);
                return;
            }
            return;
        }
        if (requestCode == 20633) {
            if (resultCode == -1) {
                m53547lc(1);
                return;
            }
            return;
        }
        if (requestCode == 62241) {
            if (resultCode == -1) {
                JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
                if (jCameraResult.getOptMode() == 2) {
                    m53441Ua(jCameraResult.getVideoUri());
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 4069) {
            if (resultCode == -1 && data != null && (topicRootListFragmentM53546lb = m53546lb()) != null && topicRootListFragmentM53546lb.isAdded()) {
                Bundle bundleExtra4 = data.getBundleExtra("args");
                if (bundleExtra4 != null && bundleExtra4.getBoolean("isReload")) {
                    topicRootListFragmentM53546lb.m53904nb(true);
                    return;
                } else {
                    topicRootListFragmentM53546lb.m53904nb(false);
                    return;
                }
            }
            return;
        }
        if (requestCode == 4065) {
            TopicRootListFragment topicRootListFragmentM53546lb5 = m53546lb();
            if (topicRootListFragmentM53546lb5 != null && topicRootListFragmentM53546lb5.isAdded()) {
                topicRootListFragmentM53546lb5.onActivityResult(requestCode, resultCode, data);
                return;
            }
            return;
        }
        if (requestCode == 62248 && resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("data")) != null) {
            this.f47628s = (Group) bundleExtra.getParcelable("group");
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.ChangeAvatarBaseFragmet, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        C14108f0.m54197h().m54227z(this.f47629s1);
        C14123t.m54263b().m54276n(this.f47569B1);
        this.f47604Y0 = C14148j.m54440n(this.f50677i);
        EventBus.getDefault().register(this);
        this.f50674f = 750;
        this.f50675g = 414;
        this.f50676h = false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            getActivity().onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            if (C33147g.m134601b(150L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m53466kc();
        } else if (id2 == C25727R.id.btnRight1) {
            m53526Yb();
        } else if (id2 == C8207R.id.btnRight2) {
            if (this.f47572C1 == 1 && this.f47631t1 == 1) {
                m53527Zb();
            } else {
                m53523Xb();
            }
        } else if (id2 == C8207R.id.iv_write_topic) {
            if (m53504Mb() == 1) {
                m53518Va();
            } else {
                m53523Xb();
            }
        } else if (id2 == C8207R.id.searchBar) {
            m53527Zb();
        } else if (id2 == C8207R.id.tvTitle) {
            m53411Ic();
        } else if (id2 == C8207R.id.rltopiccheckview) {
            m53541hc();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.activity_resource_list_tonew, container, false);
        this.f47571C0 = (GroupModel) new ViewModelProvider(this).get(GroupModel.class);
        this.f47614e1 = (TopicListViewModel) new ViewModelProvider(this).get(TopicListViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f47628s = (Group) arguments.getParcelable("group");
            this.f47592Q = arguments.getString("groupId");
            this.f47593R = arguments.getString("bbsId");
            this.f47594S = arguments.getString("name");
            this.f47590P = arguments.getString("validateMsgId");
            Object objM47321d = C12265d.m47318b().m47321d("courseGroupInfo");
            if (objM47321d != null) {
                this.f47599W = (CourseGroupInfo) objM47321d;
                C12265d.m47318b().m47320c("courseGroupInfo");
            }
            this.f47595T = arguments.getInt("webSourceType");
            this.f47606Z0 = (ChapterDiscuss) arguments.getParcelable(CreateTopicActivityNew.f51322m1);
            this.f47627r1 = arguments.getString(TopicSubListFragment.f55034H2);
        }
        if (this.f47628s == null && C26117w.m106865q(this.f47593R) && C26117w.m106865q(this.f47592Q)) {
            getActivity().onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }
        if (this.f47628s == null) {
            Group group = new Group();
            this.f47628s = group;
            group.setId(this.f47592Q);
            this.f47628s.setBbsid(this.f47593R);
            this.f47628s.setName(this.f47594S);
        }
        if (this.f47628s.getGroupAuth() == null) {
            this.f47628s.setGroupAuth(new GroupAuth());
        }
        m53544jc();
        m53489zb(viewInflate);
        m53429Pb();
        m53486yb();
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        swipeBackLayout.m107196u();
        swipeBackLayout.setOnSwipeBackListener(new C13914v());
        View viewM107188m = swipeBackLayout.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C14108f0.m54197h().m54225x(this.f47629s1);
        C14123t.m54263b().m54274l();
        AppBarLayout appBarLayout = this.f47585K;
        if (appBarLayout != null) {
            appBarLayout.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this);
        }
        EventBus.getDefault().unregister(this);
        super.onDestroy();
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

    /* renamed from: sb */
    public final void m53556sb(Result result) {
        if (result.getStatus() == 1) {
            TabResource tabResource = (TabResource) result.getData();
            if (tabResource.getList() == null) {
                tabResource.setList(new ArrayList());
            }
            tabResource.getList();
            this.f47580G1.post(new RunnableC13915w());
            return;
        }
        this.f47583I.setVisibility(0);
        this.f47583I.setOnClickListener(new ViewOnClickListenerC13916x());
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* renamed from: tb */
    public final void m53558tb(Result data) {
        if (data.getStatus() == 1) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(data.getRawData()).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("groupChatId");
                    String strOptString2 = jSONObjectOptJSONObject.optString("groupname");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("chatLogo");
                    ArrayList<String> arrayList = new ArrayList<>();
                    if (jSONArrayOptJSONArray != null) {
                        for (int i11 = 0; jSONArrayOptJSONArray.length() > i11; i11++) {
                            arrayList.add(jSONArrayOptJSONArray.getString(i11));
                        }
                    }
                    if (!C26117w.m106867s(strOptString)) {
                        m53535eb(strOptString, strOptString2, arrayList);
                        return;
                    }
                    return;
                }
                return;
            } catch (JSONException e11) {
                e11.printStackTrace();
                return;
            }
        }
        C6518a.m23606k(this.f50677i, data.getMessage()).m23623s();
    }

    @Override // com.chaoxing.mobile.group.p230ui.ChangeAvatarBaseFragmet
    /* renamed from: w9 */
    public void mo53564w9(Uri uri) {
        m53521Wc(uri);
    }

    /* renamed from: xc */
    public final void m53568xc() {
        m53559tc();
        m53563vc();
        m53557sc();
    }
}
