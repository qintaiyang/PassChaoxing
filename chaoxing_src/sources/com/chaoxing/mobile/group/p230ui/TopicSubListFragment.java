package com.chaoxing.mobile.group.p230ui;

import am.C0163c;
import am.InterfaceC0161a;
import am.InterfaceC0162b;
import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import ax.C2815a;
import bi.C2978c;
import bm.C2994b;
import com.android.common.utils.NetworkUtils;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.ChapterDiscuss;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.libhtmleditor.bean.C7677a;
import com.chaoxing.libhtmleditor.bean.C7678b;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.CreateChatOrAddMemberActivity;
import com.chaoxing.mobile.chat.util.C10014f0;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14131c0;
import com.chaoxing.mobile.group.C14133d0;
import com.chaoxing.mobile.group.C14166e0;
import com.chaoxing.mobile.group.C14167f;
import com.chaoxing.mobile.group.C14173g;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.C14185m;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAnnouncement;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.GroupPraise;
import com.chaoxing.mobile.group.GroupPraiseResult;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.ResponseResult;
import com.chaoxing.mobile.group.TopTopicList;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicLabelArray;
import com.chaoxing.mobile.group.TopicReplyOrder;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.bean.ActiveData;
import com.chaoxing.mobile.group.bean.ActiveDetailBean;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.GroupInTopicCache;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.branch.TopicListActivity;
import com.chaoxing.mobile.group.dao.C14151m;
import com.chaoxing.mobile.group.dao.C14152n;
import com.chaoxing.mobile.group.dao.C14154p;
import com.chaoxing.mobile.group.module.TopicOffsetData;
import com.chaoxing.mobile.group.module.TopicOffsetData2;
import com.chaoxing.mobile.group.module.TopicOffsetListData;
import com.chaoxing.mobile.group.p230ui.C15859d2;
import com.chaoxing.mobile.group.p230ui.C15864e2;
import com.chaoxing.mobile.group.p230ui.TopicSubListAdapter;
import com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity;
import com.chaoxing.mobile.group.topic.C14531c;
import com.chaoxing.mobile.group.topic.C14536h;
import com.chaoxing.mobile.group.topic.TopicFolderListActivity;
import com.chaoxing.mobile.group.viewmodel.GroupModel;
import com.chaoxing.mobile.group.viewmodel.TopicListViewModel;
import com.chaoxing.mobile.group.widget.C16007e;
import com.chaoxing.mobile.group.widget.TopicListFooter;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.login.C16756d;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.main.Model.CurrentUserAuth;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListFragment;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppGroupSupermaketFragment;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.MsgLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.scholarship.p293ui.BookDetailActivity;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.PullToRefreshListView;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32627y;
import hk.C33665n;
import hk.C33668q;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import jm.C35164d;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p1017vh.C40753p;
import p1063wv.C41243d;
import p1122yh.C41638e;
import p1161zl.C41948a;
import p509d9.InterfaceC32467c;
import p899qv.C39327a;
import p983ub.C40492a;
import re.C39511a;
import rw.C39620a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicSubListFragment extends ChangeAvatarBaseFragmet implements InterfaceC32467c, InterfaceC0161a {

    /* renamed from: A2 */
    public static final int f55027A2 = 65451;

    /* renamed from: B2 */
    public static final int f55028B2 = 36928;

    /* renamed from: C2 */
    public static final int f55029C2 = 65452;

    /* renamed from: D2 */
    public static final int f55030D2 = 65313;

    /* renamed from: E2 */
    public static final int f55031E2 = 65314;

    /* renamed from: F2 */
    public static final int f55032F2 = 65315;

    /* renamed from: G2 */
    public static final int f55033G2 = 65316;

    /* renamed from: H2 */
    public static final String f55034H2 = "chapterid";

    /* renamed from: I2 */
    public static final int f55035I2 = 1;

    /* renamed from: J2 */
    public static final int f55036J2 = 2;

    /* renamed from: K2 */
    public static final int f55037K2 = 3;

    /* renamed from: L2 */
    public static final int f55038L2 = 4;

    /* renamed from: M2 */
    public static final int f55039M2 = 5;

    /* renamed from: N2 */
    public static final int f55040N2 = 6;

    /* renamed from: O2 */
    public static final int f55041O2 = 9;

    /* renamed from: P2 */
    public static final int f55042P2 = 19;

    /* renamed from: Q2 */
    public static final int f55043Q2 = 20;

    /* renamed from: R2 */
    public static final String f55044R2 = "hideRight";

    /* renamed from: S2 */
    public static String f55045S2 = "一键群聊";

    /* renamed from: T2 */
    public static String f55046T2 = "发通知";

    /* renamed from: U2 */
    public static String f55047U2 = "发签到";

    /* renamed from: V2 */
    public static String f55048V2 = "小组设置";

    /* renamed from: W2 */
    public static String f55049W2 = "小组管理";

    /* renamed from: X2 */
    public static String f55050X2 = "小组详情";

    /* renamed from: Y2 */
    public static String f55051Y2 = "建文件夹";

    /* renamed from: Z2 */
    public static String f55052Z2 = "批量编辑";

    /* renamed from: a3 */
    public static String f55053a3 = "话题管理";

    /* renamed from: b2 */
    public static final String f55054b2 = "TopicSubListFragment";

    /* renamed from: b3 */
    public static String f55055b3 = "转发小组";

    /* renamed from: c2 */
    public static final int f55056c2 = 0;

    /* renamed from: c3 */
    public static String f55057c3 = "转发";

    /* renamed from: d2 */
    public static final int f55058d2 = 1;

    /* renamed from: d3 */
    public static String f55059d3 = "资料管理";

    /* renamed from: e2 */
    public static final int f55060e2 = 2;

    /* renamed from: e3 */
    public static String f55061e3 = "活动管理";

    /* renamed from: f2 */
    public static final int f55062f2 = 3;

    /* renamed from: f3 */
    public static String f55063f3 = "小组群聊";

    /* renamed from: g2 */
    public static final int f55064g2 = 4;

    /* renamed from: g3 */
    public static String f55065g3 = "发群聊";

    /* renamed from: h2 */
    public static final int f55066h2 = 5;

    /* renamed from: h3 */
    public static String f55067h3 = "小组统计";

    /* renamed from: i2 */
    public static final int f55068i2 = 6;

    /* renamed from: i3 */
    public static String f55069i3 = "统计";

    /* renamed from: j2 */
    public static final int f55070j2 = 7;

    /* renamed from: j3 */
    public static String f55071j3 = "转发";

    /* renamed from: k2 */
    public static final int f55072k2 = 8;

    /* renamed from: k3 */
    public static String f55073k3 = "话题排序";

    /* renamed from: l2 */
    public static final int f55074l2 = 9;

    /* renamed from: l3 */
    public static final int f55075l3 = 0;

    /* renamed from: m2 */
    public static final int f55076m2 = 10;

    /* renamed from: m3 */
    public static final int f55077m3 = 1;

    /* renamed from: n2 */
    public static final int f55078n2 = 11;

    /* renamed from: n3 */
    public static final int f55079n3 = 1;

    /* renamed from: o2 */
    public static final int f55080o2 = 12;

    /* renamed from: o3 */
    public static final int f55081o3 = 4072;

    /* renamed from: p2 */
    public static final int f55082p2 = 65185;

    /* renamed from: p3 */
    public static final int f55083p3 = 7;

    /* renamed from: q2 */
    public static final int f55084q2 = 65026;

    /* renamed from: q3 */
    public static final int f55085q3 = 8;

    /* renamed from: r2 */
    public static final int f55086r2 = 65027;

    /* renamed from: r3 */
    public static final int f55087r3 = 9;

    /* renamed from: s2 */
    public static final int f55088s2 = 65028;

    /* renamed from: s3 */
    public static final int f55089s3 = 10;

    /* renamed from: t2 */
    public static final int f55090t2 = 65446;

    /* renamed from: t3 */
    public static final int f55091t3 = 65330;

    /* renamed from: u2 */
    public static final int f55092u2 = 65297;

    /* renamed from: v2 */
    public static final int f55093v2 = 65298;

    /* renamed from: w2 */
    public static final int f55094w2 = 65447;

    /* renamed from: x2 */
    public static final int f55095x2 = 65448;

    /* renamed from: y2 */
    public static final int f55096y2 = 65449;

    /* renamed from: z2 */
    public static final int f55097z2 = 65450;

    /* renamed from: A */
    public TextView f55098A;

    /* renamed from: A1 */
    public TopicListViewModel f55099A1;

    /* renamed from: B */
    public Button f55100B;

    /* renamed from: B1 */
    public String f55101B1;

    /* renamed from: C */
    public Button f55102C;

    /* renamed from: C1 */
    public TopicLabelArray f55104C1;

    /* renamed from: D */
    public View f55105D;

    /* renamed from: E */
    public ViewTopicListFooter f55107E;

    /* renamed from: F */
    public TopicListFooter f55109F;

    /* renamed from: G */
    public PullToRefreshListView f55111G;

    /* renamed from: H */
    public TopicSubListAdapter f55113H;

    /* renamed from: H1 */
    public boolean f55114H1;

    /* renamed from: J */
    public View f55117J;

    /* renamed from: K */
    public boolean f55119K;

    /* renamed from: L */
    public boolean f55121L;

    /* renamed from: M */
    public RelativeLayout f55123M;

    /* renamed from: N */
    public TextView f55125N;

    /* renamed from: O */
    public String f55127O;

    /* renamed from: O1 */
    public Topic f55128O1;

    /* renamed from: P */
    public int f55129P;

    /* renamed from: P1 */
    public GroupPraise f55131P1;

    /* renamed from: Q */
    public int f55132Q;

    /* renamed from: Q1 */
    public C21127j f55133Q1;

    /* renamed from: S1 */
    public View f55137S1;

    /* renamed from: T1 */
    public LinearLayout f55139T1;

    /* renamed from: U */
    public OperationAuth f55140U;

    /* renamed from: U1 */
    public ImageView f55141U1;

    /* renamed from: W0 */
    public TopicFolder f55146W0;

    /* renamed from: X0 */
    public boolean f55149X0;

    /* renamed from: Y */
    public View f55151Y;

    /* renamed from: Z */
    public ImageView f55154Z;

    /* renamed from: a0 */
    public ViewTopicListHead f55157a0;

    /* renamed from: a1 */
    public TopicFolder f55158a1;

    /* renamed from: c0 */
    public C24207u f55162c0;

    /* renamed from: c1 */
    public C16694s1 f55163c1;

    /* renamed from: g1 */
    public long f55167g1;

    /* renamed from: h1 */
    public View f55168h1;

    /* renamed from: i1 */
    public View f55169i1;

    /* renamed from: j1 */
    public C17334f f55170j1;

    /* renamed from: k1 */
    public CourseGroupClassItem f55171k1;

    /* renamed from: l1 */
    public ArrayList<CourseGroupClassItem> f55172l1;

    /* renamed from: m1 */
    public ChapterDiscuss f55173m1;

    /* renamed from: n1 */
    public TopicFolder f55174n1;

    /* renamed from: p1 */
    public UserAuth f55176p1;

    /* renamed from: q1 */
    public int f55177q1;

    /* renamed from: r1 */
    public PopupWindow f55178r1;

    /* renamed from: s */
    public Activity f55179s;

    /* renamed from: s1 */
    public GroupModel f55180s1;

    /* renamed from: t */
    public Bundle f55181t;

    /* renamed from: u */
    public Group f55183u;

    /* renamed from: v */
    public LoaderManager f55185v;

    /* renamed from: w */
    public boolean f55187w;

    /* renamed from: w1 */
    public C14151m f55188w1;

    /* renamed from: x */
    public View f55189x;

    /* renamed from: x1 */
    public C14154p f55190x1;

    /* renamed from: y */
    public View f55191y;

    /* renamed from: y1 */
    public C7678b<Parcelable> f55192y1;

    /* renamed from: z */
    public Button f55193z;

    /* renamed from: z1 */
    public C7677a<Group> f55194z1;

    /* renamed from: I */
    public ArrayList<Topic> f55115I = new ArrayList<>();

    /* renamed from: R */
    public ArrayList<Topic> f55134R = new ArrayList<>();

    /* renamed from: S */
    public ArrayList<Topic> f55136S = new ArrayList<>();

    /* renamed from: T */
    public List<Topic> f55138T = new ArrayList();

    /* renamed from: V */
    public boolean f55142V = false;

    /* renamed from: W */
    public List<Topic> f55145W = new ArrayList();

    /* renamed from: X */
    public List<String> f55148X = new ArrayList();

    /* renamed from: b0 */
    public HandlerC15692m1 f55160b0 = new HandlerC15692m1();

    /* renamed from: C0 */
    public boolean f55103C0 = false;

    /* renamed from: P0 */
    public ArrayList<TopicFolder> f55130P0 = new ArrayList<>();

    /* renamed from: V0 */
    public ArrayList<TopicFolder> f55143V0 = new ArrayList<>();

    /* renamed from: Y0 */
    public int f55152Y0 = 0;

    /* renamed from: Z0 */
    public ArrayList<Topic> f55155Z0 = new ArrayList<>();

    /* renamed from: b1 */
    public int f55161b1 = -1;

    /* renamed from: d1 */
    public C15689l1 f55164d1 = new C15689l1();

    /* renamed from: e1 */
    public boolean f55165e1 = false;

    /* renamed from: f1 */
    public int f55166f1 = 0;

    /* renamed from: o1 */
    public String f55175o1 = "";

    /* renamed from: t1 */
    public List<Group> f55182t1 = new ArrayList();

    /* renamed from: u1 */
    public List<Topic> f55184u1 = new ArrayList();

    /* renamed from: v1 */
    public List<TopicFolder> f55186v1 = new ArrayList();

    /* renamed from: D1 */
    public C14536h.g f55106D1 = new C15684k();

    /* renamed from: E1 */
    public C14536h.h f55108E1 = new C15717v();

    /* renamed from: F1 */
    public TopicSubListAdapter.InterfaceC15627c0 f55110F1 = new C15673g0();

    /* renamed from: G1 */
    public TopicSubListAdapter.InterfaceC15625b0 f55112G1 = new C15676h0();

    /* renamed from: I1 */
    public Observer f55116I1 = new C15668e1();

    /* renamed from: J1 */
    public boolean f55118J1 = true;

    /* renamed from: K1 */
    public int f55120K1 = 0;

    /* renamed from: L1 */
    public TopicReplyOrder f55122L1 = new TopicReplyOrder();

    /* renamed from: M1 */
    public C14185m f55124M1 = new C15655a0();

    /* renamed from: N1 */
    public C14166e0 f55126N1 = new C15658b0();

    /* renamed from: R1 */
    public DataLoader.OnCompleteListener f55135R1 = new C15694n0();

    /* renamed from: V1 */
    public TopicSubListAdapter.InterfaceC15631e0 f55144V1 = new C15725y0();

    /* renamed from: W1 */
    public C14108f0.f f55147W1 = new C15727z0();

    /* renamed from: X1 */
    public List<Topic> f55150X1 = new ArrayList();

    /* renamed from: Y1 */
    public List<TopicFolder> f55153Y1 = new ArrayList();

    /* renamed from: Z1 */
    public List<Topic> f55156Z1 = new ArrayList();

    /* renamed from: a2 */
    public List<TopicFolder> f55159a2 = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$a */
    public class C15654a extends ClickableSpan {
        public C15654a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (C16758f.m64957a(TopicSubListFragment.this.getContext(), false)) {
                TopicSubListFragment.this.m60721nc();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(Color.parseColor("#0099ff"));
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$a0 */
    public class C15655a0 extends C14185m {
        public C15655a0() {
        }

        @Override // com.chaoxing.mobile.group.C14185m
        /* renamed from: c */
        public void mo54797c(Group group, NotifyFrom fromPosition) {
            if (fromPosition == NotifyFrom.GROUPINFO) {
                TopicSubListFragment.this.f55183u = group;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$a1 */
    public class C15656a1 implements Comparator<Topic> {
        public C15656a1() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Topic a11, Topic b11) {
            return String.valueOf(a11.getId()).compareTo(String.valueOf(b11.getId()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$b */
    public class ViewOnClickListenerC15657b implements View.OnClickListener {
        public ViewOnClickListenerC15657b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicSubListFragment.this.m60791Yb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$b0 */
    public class C15658b0 extends C14166e0 {
        public C15658b0() {
        }

        @Override // com.chaoxing.mobile.group.C14166e0
        /* renamed from: d */
        public void mo54589d(boolean isPraising, NotifyFrom position, Topic topic) {
            if (position == NotifyFrom.TOPICBODY) {
                int i11 = 0;
                if (isPraising) {
                    while (i11 < TopicSubListFragment.this.f55138T.size()) {
                        if (topic.getId() == ((Topic) TopicSubListFragment.this.f55138T.get(i11)).getId()) {
                            return;
                        } else {
                            i11++;
                        }
                    }
                    TopicSubListFragment.this.f55138T.add(topic);
                    return;
                }
                while (i11 < TopicSubListFragment.this.f55138T.size()) {
                    if (topic.getId() == ((Topic) TopicSubListFragment.this.f55138T.get(i11)).getId()) {
                        TopicSubListFragment.this.f55138T.remove(i11);
                        return;
                    }
                    i11++;
                }
            }
        }

        @Override // com.chaoxing.mobile.group.C14166e0
        /* renamed from: f */
        public void mo54591f(Topic topic, NotifyFrom position) {
            int i11;
            if (position == NotifyFrom.TOPICBODY) {
                Iterator it = TopicSubListFragment.this.f55145W.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Topic topic2 = (Topic) it.next();
                    if (topic2.getId() == topic.getId()) {
                        if (topic2.getIsPraise() == 0 && topic.getIsPraise() == 1) {
                            topic2.setPraise_count(topic2.getPraise_count() + 1);
                        } else if (topic2.getIsPraise() == 1 && topic.getIsPraise() == 0) {
                            int praise_count = topic2.getPraise_count() - 1;
                            if (praise_count < 0) {
                                praise_count = 0;
                            }
                            topic2.setPraise_count(praise_count);
                        }
                        topic2.setIsPraise(topic.getIsPraise());
                    }
                }
                Iterator it2 = TopicSubListFragment.this.f55115I.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Topic topic3 = (Topic) it2.next();
                    if (topic3.getId() == topic.getId()) {
                        if (topic3.getIsPraise() == 0 && topic.getIsPraise() == 1) {
                            topic3.setPraise_count(topic3.getPraise_count() + 1);
                        } else {
                            if (topic3.getIsPraise() == 1 && topic.getIsPraise() == 0) {
                                int praise_count2 = topic3.getPraise_count() - 1;
                                topic3.setPraise_count(praise_count2 >= 0 ? praise_count2 : 0);
                            }
                            topic3.setIsPraise(topic.getIsPraise());
                        }
                        i11 = 1;
                        topic3.setIsPraise(topic.getIsPraise());
                    }
                }
                if (i11 != 0) {
                    TopicSubListFragment.this.f55113H.notifyDataSetChanged();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$b1 */
    public class C15659b1 implements Comparator<TopicFolder> {
        public C15659b1() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TopicFolder a11, TopicFolder b11) {
            return String.valueOf(a11.getId()).compareTo(String.valueOf(b11.getId()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$c */
    public class ViewOnClickListenerC15660c implements View.OnClickListener {
        public ViewOnClickListenerC15660c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicSubListFragment.this.m60747xd();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$c0 */
    public class C15661c0 implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f55202a;

        public C15661c0(final View val$viewCover) {
            this.f55202a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f55202a.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$c1 */
    public class DialogInterfaceOnClickListenerC15662c1 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f55204a;

        public DialogInterfaceOnClickListenerC15662c1(final TopicFolder val$folder) {
            this.f55204a = val$folder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicSubListFragment.this.m60646Rb(this.f55204a, 1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$d */
    public class ViewOnClickListenerC15663d implements View.OnClickListener {
        public ViewOnClickListenerC15663d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicSubListFragment.this.m60747xd();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$d0 */
    public class ViewOnClickListenerC15664d0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f55207a;

        public ViewOnClickListenerC15664d0(final Topic val$topic) {
            this.f55207a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListFragment.this.f55178r1 != null && TopicSubListFragment.this.f55178r1.isShowing()) {
                TopicSubListFragment.this.f55178r1.dismiss();
            }
            if (this.f55207a.getGroup() == null && TopicSubListFragment.this.f55183u != null) {
                this.f55207a.setGroup(TopicSubListFragment.this.f55183u);
            }
            if (this.f55207a.getGroup() == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            C17351f.m67369e(TopicSubListFragment.this.f55179s, C13449m.m51853n(this.f55207a));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$d1 */
    public class C15665d1 implements TextWatcher {
        public C15665d1() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TopicSubListFragment.this.f55098A.getText().length() >= 8) {
                TopicSubListFragment.this.f55098A.setTextSize(14.0f);
            } else {
                TopicSubListFragment.this.f55098A.setTextSize(18.0f);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i22) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i22) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$e */
    public class ViewOnClickListenerC15666e implements View.OnClickListener {
        public ViewOnClickListenerC15666e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicSubListFragment.this.m60791Yb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$e0 */
    public class ViewOnClickListenerC15667e0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f55211a;

        public ViewOnClickListenerC15667e0(final Topic val$topic) {
            this.f55211a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListFragment.this.f55178r1 != null && TopicSubListFragment.this.f55178r1.isShowing()) {
                TopicSubListFragment.this.f55178r1.dismiss();
            }
            if (this.f55211a.getTop() == 1) {
                TopicSubListFragment.this.m60814le(this.f55211a);
            } else {
                TopicSubListFragment.this.m60808he(this.f55211a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$e1 */
    public class C15668e1 implements Observer<TData<Group>> {
        public C15668e1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<Group> groupTData) {
            if (groupTData == null) {
                TopicSubListFragment.this.m60653Tc();
            } else {
                if (groupTData.getResult() != 1) {
                    TopicSubListFragment.this.m60653Tc();
                    return;
                }
                TopicSubListFragment.this.f55183u = groupTData.getData();
                TopicSubListFragment.this.m60778Qd();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$f */
    public class ViewOnClickListenerC15669f implements View.OnClickListener {
        public ViewOnClickListenerC15669f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C16758f.m64957a(TopicSubListFragment.this.getContext(), false)) {
                TopicSubListFragment.this.f55152Y0 = 1;
                TopicSubListFragment.this.m60721nc();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$f0 */
    public class ViewOnClickListenerC15670f0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f55215a;

        public ViewOnClickListenerC15670f0(final Topic val$topic) {
            this.f55215a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListFragment.this.f55178r1 != null && TopicSubListFragment.this.f55178r1.isShowing()) {
                TopicSubListFragment.this.f55178r1.dismiss();
            }
            TopicSubListFragment.this.m60675ad(this.f55215a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$f1 */
    public class C15671f1 implements ListFooter.InterfaceC26135b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$f1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$str_json;

            public a(final String val$str_json) {
                this.val$str_json = val$str_json;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicSubListFragment.this.m60759Eb(this.val$str_json);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15671f1() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            if (NetworkUtils.isNetworkAvailable(TopicSubListFragment.this.f55179s) || TopicSubListFragment.this.f55183u == null || TopicSubListFragment.this.f55146W0 == null) {
                if (!TopicSubListFragment.this.f55187w || TopicSubListFragment.this.f55183u == null) {
                    TopicSubListFragment.this.m60653Tc();
                    return;
                } else {
                    TopicSubListFragment.this.m60788Vc(false);
                    return;
                }
            }
            GroupInTopicCache groupInTopicCacheM54556o = TopicSubListFragment.this.f55190x1.m54556o(AccountManager.m97946E().m97969F().getPuid(), TopicSubListFragment.this.f55183u.getId(), TopicSubListFragment.this.f55120K1 + "", TopicSubListFragment.this.f55146W0.getFolder_uuid());
            if (groupInTopicCacheM54556o != null) {
                String cacheContent = groupInTopicCacheM54556o.getCacheContent();
                if (TextUtils.isEmpty(cacheContent)) {
                    return;
                }
                new Handler().postDelayed(new a(cacheContent), 350L);
                return;
            }
            if (TopicSubListFragment.this.f55115I.isEmpty()) {
                TopicSubListFragment.this.f55109F.setLoadEnable(false);
            } else {
                TopicSubListFragment.this.f55109F.setLoadEnable(true);
                TopicSubListFragment.this.f55109F.m61888f();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$g */
    public class RunnableC15672g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$type;

        public RunnableC15672g(final int val$type) {
            this.val$type = val$type;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TopicSubListFragment.this.f55179s == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C2994b c2994bM4529l = C2994b.m4529l(TopicSubListFragment.this.f55179s.getApplicationContext());
            C0163c c0163cM4533j = c2994bM4529l.m4533j(this.val$type, TopicSubListFragment.this.f55127O);
            if (c0163cM4533j != null) {
                c0163cM4533j.m920f(c0163cM4533j.m915a() + 1);
                c0163cM4533j.m923i(System.currentTimeMillis());
                c2994bM4529l.m4538p(c0163cM4533j);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(TopicSubListFragment.this.f55127O);
            c0163c.m924j(this.val$type);
            c2994bM4529l.m4536n(c0163c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$g0 */
    public class C15673g0 implements TopicSubListAdapter.InterfaceC15627c0 {
        public C15673g0() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15627c0
        /* renamed from: b */
        public void mo60584b(View itemView, View viewCover, Topic item) {
            TopicSubListFragment.this.m60836yd(itemView, viewCover, item);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15627c0
        /* renamed from: a */
        public void mo60583a(Topic item) {
            if (!item.isActiveTopic()) {
                TopicSubListFragment.this.m60810jd(item);
            } else {
                C41638e.m168611b().m168614d(TopicSubListFragment.this.f55179s, item.getAttachment().get(0));
            }
            if (item.getTop() == 1 && item.getAlreadlyRead() == 1) {
                TopicSubListFragment.this.m60781Sd(item);
                TopicSubListFragment.this.m60662Wd(item);
            }
            item.setAlreadlyRead(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$g1 */
    public class C15674g1 implements AbsListView.OnScrollListener {

        /* renamed from: a */
        public int f55219a = 0;

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (scrollState != 0) {
                C8162a.m31301a(TopicSubListFragment.this.getActivity().getCurrentFocus());
                return;
            }
            if (view.getFirstVisiblePosition() >= 50) {
                TopicSubListFragment.this.f55154Z.setVisibility(0);
            } else {
                TopicSubListFragment.this.f55154Z.setVisibility(8);
            }
            if (view.getLastVisiblePosition() == view.getCount() - 1 && TopicSubListFragment.this.f55109F.getStatus() == 0) {
                TopicSubListFragment.this.f55109F.m61893k();
            }
        }

        public C15674g1() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (this.f55219a != firstVisibleItem && TopicSubListFragment.this.f55178r1 != null) {
                TopicSubListFragment.this.f55178r1.dismiss();
            }
            this.f55219a = firstVisibleItem;
            if (view.getLastVisiblePosition() == view.getCount() - 1 && TopicSubListFragment.this.f55109F.getStatus() == 2) {
                if (totalItemCount <= visibleItemCount) {
                    TopicSubListFragment.this.f55109F.setLoadEnable(false);
                } else {
                    TopicSubListFragment.this.f55109F.setLoadEnable(true);
                    TopicSubListFragment.this.f55109F.m61888f();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$h */
    public class DialogInterfaceOnClickListenerC15675h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f55221a;

        /* renamed from: b */
        public final /* synthetic */ Topic f55222b;

        public DialogInterfaceOnClickListenerC15675h(final int val$fromReply, final Topic val$topic) {
            this.f55221a = val$fromReply;
            this.f55222b = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (this.f55221a == 1) {
                TopicSubListFragment.this.m60820qd(this.f55222b, false);
            } else {
                TopicSubListFragment.this.m60812kd(this.f55222b, false);
            }
            C39327a.f143008N = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$h0 */
    public class C15676h0 implements TopicSubListAdapter.InterfaceC15625b0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$h0$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ CustomerDialog f55225a;

            public a(final CustomerDialog val$cd) {
                this.f55225a = val$cd;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                this.f55225a.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$h0$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ TopicFolder f55227a;

            public b(final TopicFolder val$folder) {
                this.f55227a = val$folder;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                TopicSubListFragment.this.m60646Rb(this.f55227a, 1);
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15625b0
        /* renamed from: a */
        public void mo60573a(TopicFolderListItem itemView, TopicFolder folder) {
            itemView.m60119g(true);
            TopicSubListFragment.this.m60665Xb(false, folder);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15625b0
        /* renamed from: g */
        public void mo60579g(TopicFolderListItem itemView, TopicFolder folder) throws Resources.NotFoundException {
            itemView.m60119g(true);
            if (folder == null) {
                return;
            }
            if (TopicSubListFragment.this.f55183u == null || TopicSubListFragment.this.f55183u.getGroupAuth() == null || TopicSubListFragment.this.f55183u.getGroupAuth().getAddMem() != 1) {
                TopicSubListFragment.this.m60646Rb(folder, 0);
                return;
            }
            String string = TopicSubListFragment.this.getResources().getString(C8207R.string.comment__delete_message3);
            CustomerDialog customerDialog = new CustomerDialog(TopicSubListFragment.this.getActivity());
            customerDialog.m24858C(string);
            customerDialog.m24864I(TopicSubListFragment.this.getString(C8207R.string.topiclist_code_Cancel), new a(customerDialog));
            customerDialog.m24869N(TopicSubListFragment.this.getString(C8207R.string.topiclist_code_Delete), new b(folder));
            customerDialog.show();
        }

        public C15676h0() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15625b0
        /* renamed from: b */
        public void mo60574b(TopicFolder item, View pView) {
            if (!TopicSubListFragment.this.f55149X0) {
                TopicSubListFragment.this.m60787Vb(item);
                return;
            }
            if (pView.getTag() == null) {
                return;
            }
            TopicSubListAdapter.C15623a0 c15623a0 = (TopicSubListAdapter.C15623a0) pView.getTag();
            if (!c15623a0.f54912k.isChecked()) {
                TopicSubListFragment.this.m60787Vb(item);
            } else {
                c15623a0.f54912k.setChecked(!r2.isChecked());
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15625b0
        /* renamed from: c */
        public GroupAuth mo60575c() {
            if (TopicSubListFragment.this.f55176p1 == null) {
                return null;
            }
            return TopicSubListFragment.this.f55176p1.getGroupAuth();
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15625b0
        /* renamed from: d */
        public boolean mo60576d(TopicFolder item) {
            if (TopicSubListFragment.this.f55153Y1 != null && TopicSubListFragment.this.f55153Y1.size() > 0 && item != null) {
                for (int i11 = 0; i11 < TopicSubListFragment.this.f55153Y1.size(); i11++) {
                    if (TopicSubListFragment.this.f55153Y1.get(i11) != null && (TopicSubListFragment.this.f55153Y1.get(i11) instanceof TopicFolder) && ((TopicFolder) TopicSubListFragment.this.f55153Y1.get(i11)).getId() == item.getId()) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15625b0
        /* renamed from: e */
        public boolean mo60577e() {
            TopicSubListFragment topicSubListFragment = TopicSubListFragment.this;
            return topicSubListFragment.m60765Jc(topicSubListFragment.f55183u);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15625b0
        /* renamed from: f */
        public void mo60578f(TopicFolderListItem itemView, TopicFolder folder) {
            TopicSubListFragment.this.m60702id(1);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15625b0
        /* renamed from: h */
        public void mo60580h(TopicFolder folder) {
            C14536h.m56045p(TopicSubListFragment.this.f55179s, TopicSubListFragment.this.f55183u, TopicSubListFragment.this.f55146W0, folder, TopicSubListFragment.this.f55171k1);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15625b0
        /* renamed from: i */
        public boolean mo60581i(TopicFolder item) {
            return TopicSubListFragment.this.f55159a2.contains(item);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15625b0
        /* renamed from: j */
        public void mo60582j(TopicFolder folder, boolean checked) {
            if (checked) {
                if (folder != null) {
                    TopicSubListFragment.this.f55159a2.add(folder);
                    TopicSubListFragment.this.f55192y1.m29039c(folder);
                }
            } else if (folder != null && TopicSubListFragment.this.f55159a2 != null && TopicSubListFragment.this.f55159a2.size() > 0) {
                for (int i11 = 0; i11 < TopicSubListFragment.this.f55159a2.size(); i11++) {
                    if (TopicSubListFragment.this.f55159a2.get(i11) != null && (TopicSubListFragment.this.f55159a2.get(i11) instanceof TopicFolder) && ((TopicFolder) TopicSubListFragment.this.f55159a2.get(i11)).getId() == folder.getId()) {
                        TopicFolder topicFolder = (TopicFolder) TopicSubListFragment.this.f55159a2.get(i11);
                        TopicSubListFragment.this.f55159a2.remove(topicFolder);
                        TopicSubListFragment.this.f55192y1.m29045j(topicFolder);
                    }
                }
            }
            TopicSubListFragment.this.m60771Md();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$h1 */
    public class C15677h1 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public Topic f55229a;

        public C15677h1(Topic topic) {
            this.f55229a = topic;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            TopicSubListFragment.this.f55185v.destroyLoader(9);
            TopicSubListFragment.this.f55151Y.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = TopicSubListFragment.this.getString(C8207R.string.something_xuexitong_AddHighlightFiled);
                }
                C6518a.m23606k(TopicSubListFragment.this.f55179s, errorMsg).m23623s();
                return;
            }
            this.f55229a.setChoice(1);
            C14108f0.m54197h().m54203C(this.f55229a);
            TopicSubListFragment.this.m60790Xd(1, this.f55229a.getId());
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = TopicSubListFragment.this.getString(C8207R.string.something_xuexitong_AddHighlightSuccessfully);
            }
            C6518a.m23606k(TopicSubListFragment.this.f55179s, msg).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 9) {
                return new DepDataLoader(TopicSubListFragment.this.f55179s, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$i */
    public class RunnableC15678i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15678i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicSubListFragment.this.f55111G.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$i0 */
    public class ViewOnClickListenerC15679i0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f55231a;

        public ViewOnClickListenerC15679i0(final Topic val$topic) {
            this.f55231a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListFragment.this.f55178r1 != null && TopicSubListFragment.this.f55178r1.isShowing()) {
                TopicSubListFragment.this.f55178r1.dismiss();
            }
            if (this.f55231a.getChoice() == 1) {
                TopicSubListFragment.this.m60756Cd(this.f55231a);
            } else {
                TopicSubListFragment.this.m60837zb(this.f55231a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$i1 */
    public final class ViewOnClickListenerC15680i1 implements View.OnClickListener {
        public ViewOnClickListenerC15680i1() {
        }

        public /* synthetic */ ViewOnClickListenerC15680i1(TopicSubListFragment topicSubListFragment, C15684k c15684k) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C6335d.m22919d().m23008u().mo22909i("TopicSubListFragment", "ClickListener onClic...");
            int id2 = v11.getId();
            if (id2 == C8207R.id.viewTitleBar) {
                TopicSubListFragment.this.m60710ke();
            } else if (id2 == C8207R.id.btnLeft) {
                TopicSubListFragment.this.onBackPressed();
            } else if (id2 == C8207R.id.searchBar) {
                TopicSubListFragment.this.m60713lc();
            } else if (id2 == C8207R.id.viewReload) {
                TopicSubListFragment.this.f55117J.setVisibility(8);
                TopicSubListFragment.this.f55111G.m107127k();
            } else if (id2 == C8207R.id.to_top) {
                TopicSubListFragment.this.m60710ke();
            } else if (id2 == C8207R.id.tvCreate_bar) {
                if (TopicSubListFragment.this.f55183u.getStatus_join() == 1) {
                    if (!C16758f.m64957a(TopicSubListFragment.this.getContext(), false)) {
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    Intent intent = new Intent(TopicSubListFragment.this.getActivity(), (Class<?>) CreateTopicActivityNew.class);
                    Bundle bundle = new Bundle();
                    bundle.putParcelable(CreateTopicActivityNew.f51311b1, TopicSubListFragment.this.f55183u);
                    bundle.putParcelable("courseGroupClassInfo", TopicSubListFragment.this.f55171k1);
                    if (TopicSubListFragment.this.f55172l1 != null) {
                        C12265d.m47318b().m47322e(CreateTopicActivityNew.f51319j1, TopicSubListFragment.this.f55172l1);
                    }
                    intent.putExtra("args", bundle);
                    TopicSubListFragment.this.startActivityForResult(intent, 65298);
                }
            } else if (id2 == C8207R.id.tvAddGroup) {
                TopicSubListFragment.this.m60647Rc(null);
            } else if (id2 == C8207R.id.btnRight && TopicSubListFragment.this.f55149X0) {
                if (TopicSubListFragment.this.f55150X1 != null && TopicSubListFragment.this.f55150X1.size() > 0) {
                    TopicSubListFragment.this.f55156Z1.addAll(TopicSubListFragment.this.f55150X1);
                }
                if (TopicSubListFragment.this.f55153Y1 != null && TopicSubListFragment.this.f55153Y1.size() > 0) {
                    TopicSubListFragment.this.f55159a2.addAll(TopicSubListFragment.this.f55153Y1);
                }
                TopicSubListFragment.this.m60630Mb();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$j */
    public class C15681j implements C15859d2.b {
        public C15681j() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onFinish() {
            TopicSubListFragment.this.f55102C.setEnabled(true);
            TopicSubListFragment.this.f55151Y.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onStart() {
            TopicSubListFragment.this.f55102C.setEnabled(false);
            TopicSubListFragment.this.f55151Y.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onSuccess() {
            TopicSubListFragment.this.f55183u.setStatus_join(1);
            TopicSubListFragment.this.f55183u.setMem_count(TopicSubListFragment.this.f55183u.getMem_count() + 1);
            TopicSubListFragment.this.f55183u.addS_memcount(1);
            GroupManager.m53092I(TopicSubListFragment.this.f55179s).m53151q0(TopicSubListFragment.this.f55179s, TopicSubListFragment.this.f55183u.getId(), System.currentTimeMillis());
            TopicSubListFragment.this.m60792Yc();
            C6518a.m23606k(TopicSubListFragment.this.f55179s, "欢迎加入" + TopicSubListFragment.this.f55183u.getName() + "小组，快去留下你的足迹吧").m23623s();
            GroupManager.m53092I(TopicSubListFragment.this.f55179s).m53128Y((FragmentActivity) TopicSubListFragment.this.f55179s, GroupManager.LoadMode.REFRESH);
            TopicSubListFragment.this.m60617Id();
            TopicSubListFragment.this.m60621Jd();
            if (TopicSubListFragment.this.f55161b1 != -1) {
                EventBus.getDefault().post(new C14131c0(TopicSubListFragment.this.f55161b1 + "", 1));
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        /* renamed from: b */
        public void mo53605b(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "加入小组失败";
            }
            C6518a.m23606k(TopicSubListFragment.this.f55179s, failedMessage).m23623s();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        /* renamed from: a */
        public void mo53604a(TData<String> data) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$j0 */
    public class ViewOnClickListenerC15682j0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f55235a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$j0$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ CustomerDialog f55237a;

            public a(final CustomerDialog val$cd) {
                this.f55237a = val$cd;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                this.f55237a.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$j0$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                ViewOnClickListenerC15682j0 viewOnClickListenerC15682j0 = ViewOnClickListenerC15682j0.this;
                TopicSubListFragment.this.m60650Sb(viewOnClickListenerC15682j0.f55235a, "");
            }
        }

        public ViewOnClickListenerC15682j0(final Topic val$topic) {
            this.f55235a = val$topic;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x008d  */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onClick(View v11) throws Resources.NotFoundException {
            String string;
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListFragment.this.f55178r1 != null && TopicSubListFragment.this.f55178r1.isShowing()) {
                TopicSubListFragment.this.f55178r1.dismiss();
            }
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (TopicSubListFragment.this.f55183u.getGroupAuth().getShowDelReason() == 1) {
                if (!TextUtils.equals(puid, this.f55235a.getCreate_puid() + "")) {
                    TopicSubListFragment.this.f55128O1 = (Topic) C22765e0.m91329a(this.f55235a);
                    Bundle bundle = new Bundle();
                    bundle.putParcelable(CreateTopicActivityNew.f51311b1, TopicSubListFragment.this.f55183u);
                    bundle.putBoolean("choiceModel", true);
                    C8107h.m31048c(TopicSubListFragment.this.f55179s, TopicDeleteCauseFragment.class, bundle, 4072);
                } else {
                    if (TopicSubListFragment.this.f55183u != null && TopicSubListFragment.this.f55183u.getGroupAuth() != null && TopicSubListFragment.this.f55183u.getGroupAuth().getAddMem() == 1) {
                        string = TopicSubListFragment.this.getResources().getString(C8207R.string.comment__delete_message3);
                    } else {
                        string = TopicSubListFragment.this.getResources().getString(C8207R.string.common_delete_remind);
                    }
                    CustomerDialog customerDialog = new CustomerDialog(TopicSubListFragment.this.f55179s);
                    customerDialog.m24858C(string);
                    customerDialog.m24864I(TopicSubListFragment.this.getString(C8207R.string.topiclist_code_Cancel), new a(customerDialog));
                    customerDialog.m24869N(TopicSubListFragment.this.getString(C8207R.string.topiclist_code_Delete), new b());
                    customerDialog.show();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$j1 */
    public class C15683j1 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public Topic f55240a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 5) {
                return new DepDataLoader(TopicSubListFragment.this.f55179s, args, String.class);
            }
            return null;
        }

        public C15683j1(Topic topic) {
            this.f55240a = topic;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            TopicSubListFragment.this.f55185v.destroyLoader(5);
            TopicSubListFragment.this.f55151Y.setVisibility(8);
            if (data.getResult() == 1) {
                C14108f0.m54197h().m54212g(this.f55240a);
                C14183l.m54785a().m54786b();
                C6518a.m23606k(TopicSubListFragment.this.f55179s, data.getMsg()).m23623s();
                TopicSubListFragment.this.m60802dd(this.f55240a);
                return;
            }
            String errorMsg = data.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "抱歉，话题删除失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(TopicSubListFragment.this.f55179s, errorMsg).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$k */
    public class C15684k implements C14536h.g {
        public C15684k() {
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.g
        /* renamed from: a */
        public void mo53922a(TopicFolder currentOpenFolder) {
            if (TopicSubListFragment.this.isAdded()) {
                if (currentOpenFolder.getId() == (TopicSubListFragment.this.f55146W0 == null ? 0 : TopicSubListFragment.this.f55146W0.getId())) {
                    TopicSubListFragment.this.f55119K = true;
                    TopicSubListFragment.this.m60788Vc(false);
                }
            }
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.g
        /* renamed from: b */
        public void mo53923b(TopicFolder beforeFolder, TopicFolder nowFolder, TopicFolder folder) {
            if (beforeFolder == null || nowFolder == null || folder == null) {
                return;
            }
            int id2 = TopicSubListFragment.this.f55146W0 == null ? 0 : TopicSubListFragment.this.f55146W0.getId();
            if (beforeFolder.getId() == id2) {
                TopicSubListFragment.this.m60607Fd(folder);
                TopicSubListFragment.this.f55113H.notifyDataSetChanged();
            }
            if (nowFolder.getId() == id2) {
                TopicSubListFragment.this.m60671Zc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$k0 */
    public class C15685k0 implements C21127j.b {
        public C15685k0() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            TopicSubListFragment.this.f55113H.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$k1 */
    public class C15686k1 implements LoaderManager.LoaderCallbacks<TData<String>> {
        public /* synthetic */ C15686k1(TopicSubListFragment topicSubListFragment, C15684k c15684k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 4) {
                return new DepDataLoader(TopicSubListFragment.this.f55179s, args, String.class);
            }
            return null;
        }

        public C15686k1() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            TopicSubListFragment.this.f55185v.destroyLoader(4);
            TopicSubListFragment.this.f55151Y.setVisibility(8);
            if (data.getResult() == 1) {
                TopicSubListFragment.this.f55183u.setStatus_join(1);
                TopicSubListFragment.this.f55183u.setMem_count(TopicSubListFragment.this.f55183u.getMem_count() + 1);
                TopicSubListFragment.this.f55183u.addS_memcount(1);
                Intent intent = new Intent(TopicSubListFragment.this.f55179s, (Class<?>) CreateTopicActivityNew.class);
                Bundle bundle = new Bundle();
                bundle.putParcelable(CreateTopicActivityNew.f51311b1, TopicSubListFragment.this.f55183u);
                intent.putExtra("args", bundle);
                TopicSubListFragment.this.startActivityForResult(intent, 65298);
            } else {
                C6518a.m23606k(TopicSubListFragment.this.f55179s, data.getErrorMsg()).m23623s();
            }
            TopicSubListFragment.this.f55151Y.setVisibility(8);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$l */
    public class C15687l implements C15864e2.e {
        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: d */
        public void mo53608d(Group group, String msg) {
            group.setCheck(0);
            if (C26117w.m106865q(msg)) {
                msg = "您的申请已发送成功";
            }
            C6518a.m23606k(TopicSubListFragment.this.f55179s, msg).m23623s();
        }

        public C15687l() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: e */
        public void mo53609e(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "请求发送失败";
            }
            C6518a.m23606k(TopicSubListFragment.this.f55179s, failedMessage).m23623s();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: a */
        public void mo53606a(TData<String> data) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: c */
        public void mo53607c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        public void onRequestStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$l0 */
    public class RunnableC15688l0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15688l0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicSubListFragment.this.f55113H.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$l1 */
    public class C15689l1 implements C16694s1.c {
        public C15689l1() {
        }

        @Override // com.chaoxing.mobile.live.C16694s1.c
        public void onUpdate() {
            TopicSubListFragment.this.f55113H.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$m */
    public class C15690m implements C2978c.c {

        /* renamed from: a */
        public final /* synthetic */ C2978c f55247a;

        public C15690m(final C2978c val$pwMenu) {
            this.f55247a = val$pwMenu;
        }

        @Override // bi.C2978c.c
        public void onClickItem(String item) {
            this.f55247a.m4401f();
            TopicSubListFragment.this.m60691fd(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$m0 */
    public class C15691m0 implements InterfaceC26057a {
        public C15691m0() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null) {
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() == 1) {
                TopicSubListFragment.this.f55111G.m107127k();
            } else {
                C6518a.m23606k(TopicSubListFragment.this.f55179s, tData.getErrorMsg()).m23623s();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$m1 */
    public class HandlerC15692m1 extends Handler {
        public static final int MSG_HANDLER_FINISH_LOAD = 0;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC15692m1() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 0) {
                TopicSubListFragment.this.f55113H.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$n */
    public class C15693n extends C16007e.e {
        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            C35164d.m139657g(1);
            TopicSubListFragment.this.f55122L1.setOrders(0);
            TopicSubListFragment.this.f55119K = true;
            TopicSubListFragment.this.m60671Zc();
        }

        public C15693n() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_list_order_default;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$n0 */
    public class C15694n0 implements DataLoader.OnCompleteListener {
        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            if (loaderId == 1) {
                TopicSubListFragment.this.m60832wd(result);
                return;
            }
            if (loaderId == 2) {
                TopicSubListFragment.this.m60830vd(result);
                return;
            }
            if (loaderId == 3) {
                DataParser.parseObject(context, result, Group.class);
                return;
            }
            if (loaderId == 6) {
                TopicSubListFragment.this.m60734rd(context, result);
                return;
            }
            if (loaderId != 9) {
                if (loaderId != 65313) {
                    switch (loaderId) {
                        case 65315:
                            DataParser.parseResultStatus(TopicSubListFragment.this.f55179s, result);
                            break;
                        case 65316:
                            DataParser.parseResultStatus(TopicSubListFragment.this.f55179s, result);
                            break;
                    }
                    return;
                }
                DataParser.parseObject(TopicSubListFragment.this.getActivity(), result, GroupAnnouncement.class);
            }
            TopicSubListFragment.this.m60824sd(result);
        }

        public C15694n0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$n1 */
    public class C15695n1 implements LoaderManager.LoaderCallbacks<TData<GroupPraiseResult>> {
        public C15695n1() {
        }

        public /* synthetic */ C15695n1(TopicSubListFragment topicSubListFragment, C15684k c15684k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<GroupPraiseResult>> loader, TData<GroupPraiseResult> data) {
            TopicSubListFragment.this.f55185v.destroyLoader(65330);
            TopicSubListFragment.this.f55151Y.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = TopicSubListFragment.this.f55131P1.getIsPraise() == 0 ? "亲，点赞失败了" : "亲，取消赞失败了";
                }
                C6518a.m23606k(TopicSubListFragment.this.f55179s, errorMsg).m23623s();
                return;
            }
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = TopicSubListFragment.this.f55131P1.getIsPraise() == 0 ? "亲，点赞成功啦" : "亲，取消赞成功啦";
            }
            TopicSubListFragment.this.f55131P1.setIsPraise(TopicSubListFragment.this.f55131P1.getIsPraise() != 0 ? 0 : 1);
            TopicSubListFragment.this.f55131P1.setPraise_count(data.getData().getCount());
            C6518a.m23606k(TopicSubListFragment.this.f55179s, msg).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<GroupPraiseResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65330) {
                return new DepDataLoader(TopicSubListFragment.this.f55179s, args, GroupPraiseResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<GroupPraiseResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$o */
    public class C15696o extends C16007e.e {
        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            C35164d.m139657g(2);
            TopicSubListFragment.this.f55122L1.setOrders(1);
            TopicSubListFragment.this.f55119K = true;
            TopicSubListFragment.this.m60671Zc();
        }

        public C15696o() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_list_order_posting_time;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$o0 */
    public class C15697o0 extends C2815a<ArrayList<Resource>> {
        public C15697o0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$o1 */
    public class C15698o1 implements LoaderManager.LoaderCallbacks<TData<PraiseResult>> {

        /* renamed from: a */
        public Topic f55255a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<PraiseResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 1) {
                return new DepDataLoader(TopicSubListFragment.this.f55179s, args, PraiseResult.class);
            }
            return null;
        }

        public C15698o1(Topic topic) {
            this.f55255a = topic;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<PraiseResult>> loader, TData<PraiseResult> data) {
            TopicSubListFragment.this.f55185v.destroyLoader(1);
            int i11 = 0;
            while (true) {
                if (i11 >= TopicSubListFragment.this.f55138T.size()) {
                    break;
                }
                if (this.f55255a.getId() == ((Topic) TopicSubListFragment.this.f55138T.get(i11)).getId()) {
                    TopicSubListFragment.this.f55138T.remove(i11);
                    break;
                }
                i11++;
            }
            if (data.getResult() == 1) {
                if (this.f55255a.getIsPraise() == 0) {
                    this.f55255a.setIsPraise(1);
                    Topic topic = this.f55255a;
                    topic.setPraise_count(topic.getPraise_count() + 1);
                    GroupManager.m53092I(TopicSubListFragment.this.f55179s).m53131c0(this.f55255a.getId());
                } else {
                    this.f55255a.setIsPraise(0);
                    Topic topic2 = this.f55255a;
                    topic2.setPraise_count(topic2.getPraise_count() - 1);
                    GroupManager.m53092I(TopicSubListFragment.this.f55179s).m53144n(this.f55255a.getId());
                }
                TopicSubListFragment.this.f55113H.notifyDataSetChanged();
                TopicSubListFragment.this.m60834yb(this.f55255a);
                C14133d0.m54344a().m54347d(this.f55255a, NotifyFrom.TOPICLIST);
                C14108f0.m54197h().m54206F(this.f55255a.getUuid(), this.f55255a.getIsPraise(), "");
            } else {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "点赞失败";
                }
                C6518a.m23606k(TopicSubListFragment.this.f55179s, errorMsg).m23623s();
            }
            C14133d0.m54344a().m54349f(false, NotifyFrom.TOPICLIST);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<PraiseResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$p */
    public class C15699p extends C16007e.e {
        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            C35164d.m139657g(3);
            TopicSubListFragment.this.f55122L1.setOrders(2);
            TopicSubListFragment.this.f55119K = true;
            TopicSubListFragment.this.m60671Zc();
        }

        public C15699p() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_list_order_parise;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$p0 */
    public class ViewOnClickListenerC15700p0 implements View.OnClickListener {
        public ViewOnClickListenerC15700p0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            TopicSubListFragment.this.f55111G.m107127k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$p1 */
    public class C15701p1 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public Topic f55259a;

        public C15701p1(Topic topic) {
            this.f55259a = topic;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            TopicSubListFragment.this.f55185v.destroyLoader(10);
            TopicSubListFragment.this.f55151Y.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = TopicSubListFragment.this.getString(C8207R.string.something_xuexitong_DimHighlightField);
                }
                C6518a.m23606k(TopicSubListFragment.this.f55179s, errorMsg).m23623s();
                return;
            }
            this.f55259a.setChoice(0);
            TopicSubListFragment.this.m60790Xd(0, this.f55259a.getId());
            C14108f0.m54197h().m54203C(this.f55259a);
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = TopicSubListFragment.this.getString(C8207R.string.something_xuexitong_DimHighlightSuccessfully);
            }
            C6518a.m23606k(TopicSubListFragment.this.f55179s, msg).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 10) {
                return new DepDataLoader(TopicSubListFragment.this.f55179s, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$q */
    public class C15702q extends C16007e.e {
        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            C35164d.m139657g(4);
            TopicSubListFragment.this.f55122L1.setOrders(3);
            TopicSubListFragment.this.f55119K = true;
            TopicSubListFragment.this.m60671Zc();
        }

        public C15702q() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_list_order_reply_count;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$q0 */
    public class C15703q0 extends C2815a<Result<TopTopicList>> {
        public C15703q0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$q1 */
    public class C15704q1 implements LoaderManager.LoaderCallbacks<TData<ResponseResult>> {
        public C15704q1() {
        }

        public /* synthetic */ C15704q1(TopicSubListFragment topicSubListFragment, C15684k c15684k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<ResponseResult>> loader, TData<ResponseResult> data) {
            TopicSubListFragment.this.f55185v.destroyLoader(65452);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败";
                }
                C6518a.m23606k(TopicSubListFragment.this.f55179s, errorMsg).m23623s();
                return;
            }
            EventBus.getDefault().post(new C14131c0(TopicSubListFragment.this.f55161b1 + "", 1));
            TopicSubListFragment.this.f55183u.setStatus_join(1);
            TopicSubListFragment.this.f55183u.setMem_count(TopicSubListFragment.this.f55183u.getMem_count() + 1);
            TopicSubListFragment.this.f55183u.addS_memcount(1);
            TopicSubListFragment.this.m60789Vd();
            C6518a.m23606k(TopicSubListFragment.this.f55179s, "成功加入小组").m23623s();
            GroupManager.m53092I(TopicSubListFragment.this.f55179s).m53128Y((FragmentActivity) TopicSubListFragment.this.f55179s, GroupManager.LoadMode.REFRESH);
            TopicSubListFragment.this.m60653Tc();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<ResponseResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65452) {
                return new DepDataLoader(TopicSubListFragment.this.f55179s, args, ResponseResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<ResponseResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$r */
    public class DialogInterfaceOnClickListenerC15705r implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15705r() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicSubListFragment.this.m60791Yb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$r0 */
    public class C15706r0 extends C2815a<Result<TopicOffsetData2>> {
        public C15706r0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$r1 */
    public class C15707r1 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public Topic f55266a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 7) {
                return new DepDataLoader(TopicSubListFragment.this.f55179s, args, String.class);
            }
            return null;
        }

        public C15707r1(Topic topic) {
            this.f55266a = topic;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            TopicSubListFragment.this.f55185v.destroyLoader(7);
            TopicSubListFragment.this.f55151Y.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "置顶失败";
                }
                C6518a.m23606k(TopicSubListFragment.this.f55179s, errorMsg).m23623s();
                return;
            }
            this.f55266a.setTop(1);
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = "置顶成功";
            }
            C6518a.m23606k(TopicSubListFragment.this.f55179s, msg).m23623s();
            int i11 = 0;
            if (TopicSubListFragment.this.f55132Q != 1) {
                Iterator it = TopicSubListFragment.this.f55145W.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        TopicSubListFragment.this.f55145W.add(0, this.f55266a);
                        break;
                    } else if (((Topic) it.next()).getId() == this.f55266a.getId()) {
                        break;
                    }
                }
            }
            while (true) {
                if (i11 >= TopicSubListFragment.this.f55115I.size()) {
                    break;
                }
                Topic topic = (Topic) TopicSubListFragment.this.f55115I.get(i11);
                if (topic.getId() == this.f55266a.getId()) {
                    topic.setTop(1);
                    Topic topicM60794Zb = TopicSubListFragment.this.m60794Zb(topic);
                    if (topicM60794Zb != null) {
                        topicM60794Zb.setTop(1);
                    }
                    TopicSubListFragment.this.m60834yb(topic);
                    if (TopicSubListFragment.this.f55132Q == 1) {
                        C14108f0.m54197h().m54205E(topic);
                    }
                } else {
                    i11++;
                }
            }
            TopicSubListFragment.this.f55113H.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$s */
    public class DialogInterfaceOnClickListenerC15708s implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15708s() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicSubListFragment.this.m60666Xc();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$s0 */
    public class ViewOnClickListenerC15709s0 implements View.OnClickListener {
        public ViewOnClickListenerC15709s0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            TopicSubListFragment.this.f55111G.m107127k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$s1 */
    public final class C15710s1 implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public TopicFolder f55270a;

        /* renamed from: b */
        public Resource f55271b;

        /* renamed from: c */
        public HashMap<String, String> f55272c;

        /* renamed from: d */
        public HashMap<String, File> f55273d;

        public C15710s1() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 1 && id2 != 2 && id2 != 3 && id2 != 6 && id2 != 9) {
                switch (id2) {
                    case 65313:
                    case 65314:
                    case 65315:
                        break;
                    case 65316:
                        args.putSerializable("fieldsMap", this.f55272c);
                        args.putSerializable("filesMap", this.f55273d);
                        DataLoader dataLoader = new DataLoader(TopicSubListFragment.this.getActivity(), args);
                        dataLoader.setOnCompleteListener(TopicSubListFragment.this.f55135R1);
                        return dataLoader;
                    default:
                        return null;
                }
            }
            DataLoader dataLoader2 = new DataLoader(TopicSubListFragment.this.getActivity(), args);
            dataLoader2.setOnCompleteListener(TopicSubListFragment.this.f55135R1);
            return dataLoader2;
        }

        public C15710s1(TopicFolder folder) {
            this.f55270a = folder;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            TopicSubListFragment.this.f55151Y.setVisibility(8);
            TopicSubListFragment.this.getLoaderManager().destroyLoader(id2);
            if (id2 == 1) {
                TopicSubListFragment.this.m60835yc(loader.getId(), data);
                return;
            }
            if (id2 == 2) {
                TopicSubListFragment.this.m60833xc(data);
                return;
            }
            if (id2 == 3) {
                TopicSubListFragment.this.m60831wc(data);
                return;
            }
            if (id2 == 6) {
                TopicSubListFragment.this.m60827uc(data, this.f55270a);
                return;
            }
            if (id2 != 9) {
                switch (id2) {
                    case 65313:
                        TopicSubListFragment.this.m60825tc(data);
                        break;
                    case 65314:
                        TopicSubListFragment.this.m60829vc(data);
                        break;
                    case 65315:
                        TopicSubListFragment.this.m60752zc(data);
                        break;
                    case 65316:
                        TopicSubListFragment.this.m60588Ac(data);
                        break;
                }
                return;
            }
            TopicSubListFragment.this.m60823sc(data);
        }

        public C15710s1(Resource folder) {
            this.f55271b = folder;
        }

        public C15710s1(HashMap<String, String> fieldsMap, HashMap<String, File> filesMap) {
            this.f55272c = fieldsMap;
            this.f55273d = filesMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$t */
    public class ViewTreeObserverOnGlobalLayoutListenerC15711t implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f55275a;

        /* renamed from: b */
        public final /* synthetic */ String f55276b;

        public ViewTreeObserverOnGlobalLayoutListenerC15711t(final boolean val$isSingleLine, final String val$title) {
            this.f55275a = val$isSingleLine;
            this.f55276b = val$title;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            TopicSubListFragment.this.f55098A.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            TopicSubListFragment.this.f55098A.setEllipsize(TextUtils.TruncateAt.END);
            if (this.f55275a) {
                TopicSubListFragment.this.f55098A.setLines(1);
                TopicSubListFragment.this.f55098A.setTextSize(18.0f);
                TopicSubListFragment.this.f55098A.setText(this.f55276b);
            } else {
                if (TopicSubListFragment.this.f55098A.getLineCount() <= 1) {
                    TopicSubListFragment.this.f55098A.setText(this.f55276b);
                    return;
                }
                TopicSubListFragment.this.f55098A.setMaxLines(2);
                TopicSubListFragment.this.f55098A.setTextSize(15.0f);
                TopicSubListFragment.this.f55098A.setText(this.f55276b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$t0 */
    public class ViewOnClickListenerC15712t0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f55278a;

        public ViewOnClickListenerC15712t0(final String val$finalImgUrl) {
            this.f55278a = val$finalImgUrl;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f55278a);
            TopicImageViewerActivity.m60132C5(TopicSubListFragment.this.f55179s, arrayList, 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$t1 */
    public final class C15713t1 implements PullToRefreshListView.InterfaceC26152c {
        public C15713t1() {
        }

        public /* synthetic */ C15713t1(TopicSubListFragment topicSubListFragment, C15684k c15684k) {
            this();
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            if (TopicSubListFragment.this.f55146W0 == null) {
                TopicSubListFragment topicSubListFragment = TopicSubListFragment.this;
                topicSubListFragment.f55167g1 = GroupManager.m53092I(topicSubListFragment.f55179s).m53115J(TopicSubListFragment.this.f55179s, AccountManager.m97946E().m97969F().getUid(), TopicSubListFragment.this.f55183u.getId());
            } else if (TopicSubListFragment.this.f55181t != null) {
                TopicSubListFragment topicSubListFragment2 = TopicSubListFragment.this;
                topicSubListFragment2.f55167g1 = topicSubListFragment2.f55181t.getLong("groupUndateTime");
                long jM54213j = C14108f0.m54197h().m54213j(TopicSubListFragment.this.f55179s, TopicSubListFragment.this.f55146W0.getId() + "", AccountManager.m97946E().m97969F().getUid());
                if (jM54213j > TopicSubListFragment.this.f55167g1) {
                    TopicSubListFragment.this.f55167g1 = jM54213j;
                }
            }
            if (TopicSubListFragment.this.f55167g1 == 0) {
                TopicSubListFragment.this.f55167g1 = System.currentTimeMillis();
            }
            TopicSubListFragment.this.f55119K = true;
            if (!TopicSubListFragment.this.f55187w || TopicSubListFragment.this.f55183u == null) {
                TopicSubListFragment.this.m60653Tc();
            } else {
                TopicSubListFragment.this.m60788Vc(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$u */
    public class C15714u implements C14173g.c {

        /* renamed from: a */
        public final /* synthetic */ Attachment f55281a;

        /* renamed from: b */
        public final /* synthetic */ Topic f55282b;

        public C15714u(final Attachment val$attachment, final Topic val$topic) {
            this.f55281a = val$attachment;
            this.f55282b = val$topic;
        }

        @Override // com.chaoxing.mobile.group.C14173g.c
        /* renamed from: a */
        public void mo54633a(String menu) {
            TopicSubListFragment.this.m60775Ob(menu, this.f55281a, this.f55282b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$u0 */
    public class ViewOnLongClickListenerC15715u0 implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f55284a;

        public ViewOnLongClickListenerC15715u0(final String val$finalImgUrl1) {
            this.f55284a = val$finalImgUrl1;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            TopicSubListFragment.this.m56489t9(this.f55284a);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$u1 */
    public class C15716u1 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public Topic f55286a;

        public C15716u1(Topic topic) {
            this.f55286a = topic;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            TopicSubListFragment.this.f55185v.destroyLoader(8);
            TopicSubListFragment.this.f55151Y.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "取消置顶失败";
                }
                C6518a.m23606k(TopicSubListFragment.this.f55179s, errorMsg).m23623s();
                return;
            }
            this.f55286a.setTop(0);
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = "取消置顶成功";
            }
            C6518a.m23606k(TopicSubListFragment.this.f55179s, msg).m23623s();
            if (TopicSubListFragment.this.f55132Q != 1) {
                for (int i11 = 0; i11 < TopicSubListFragment.this.f55145W.size(); i11++) {
                    if (((Topic) TopicSubListFragment.this.f55145W.get(i11)).getId() == this.f55286a.getId()) {
                        TopicSubListFragment.this.f55145W.remove(i11);
                    }
                }
            }
            int i12 = 0;
            while (true) {
                if (i12 >= TopicSubListFragment.this.f55115I.size()) {
                    break;
                }
                Topic topic = (Topic) TopicSubListFragment.this.f55115I.get(i12);
                if (topic.getId() == this.f55286a.getId()) {
                    topic.setTop(0);
                    Topic topicM60794Zb = TopicSubListFragment.this.m60794Zb(topic);
                    if (topicM60794Zb != null) {
                        topicM60794Zb.setTop(0);
                    }
                    TopicSubListFragment.this.m60834yb(topic);
                    if (TopicSubListFragment.this.f55132Q == 1) {
                        C14108f0.m54197h().m54209d(topic);
                    }
                } else {
                    i12++;
                }
            }
            TopicSubListFragment.this.f55113H.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 8) {
                return new DepDataLoader(TopicSubListFragment.this.f55179s, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$v */
    public class C15717v implements C14536h.h {
        public C15717v() {
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.h
        /* renamed from: a */
        public void mo53914a(TopicFolder parendFolder) {
            if (parendFolder == null) {
                return;
            }
            if (parendFolder.getId() == (TopicSubListFragment.this.f55146W0 == null ? 0 : TopicSubListFragment.this.f55146W0.getId())) {
                TopicSubListFragment.this.m60792Yc();
            }
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.h
        /* renamed from: b */
        public void mo53915b(TopicFolder before, TopicFolder folder, Topic topic) {
            if (before == null || folder == null || topic == null) {
                return;
            }
            int id2 = TopicSubListFragment.this.f55146W0 == null ? 0 : TopicSubListFragment.this.f55146W0.getId();
            if (before.getId() == id2) {
                TopicSubListFragment.this.m60782Tb(topic.getId());
            }
            if (folder.getId() == id2) {
                TopicSubListFragment.this.m60792Yc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$v0 */
    public class C15718v0 implements Observer<UriFile> {
        public C15718v0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            TopicSubListFragment.this.f55099A1.m61687g(TopicSubListFragment.this.getContext(), uriFile, TopicSubListFragment.this.m60643Qb());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$v1 */
    public final class C15719v1 implements LoaderManager.LoaderCallbacks<TMsg<DynamicDataInfo>> {

        /* renamed from: a */
        public String f55290a;

        /* renamed from: b */
        public Topic f55291b;

        public C15719v1(Topic pTopic1, String id2) {
            this.f55290a = id2;
            this.f55291b = pTopic1;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<DynamicDataInfo>> loader, TMsg<DynamicDataInfo> data) {
            DynamicDataInfo msg;
            Topic topic;
            TopicSubListFragment.this.f55185v.destroyLoader(19);
            if (data.getResult() != 1 || (msg = data.getMsg()) == null) {
                return;
            }
            Topic4Newest topic2 = msg.getTopic();
            if (topic2 != null && ((topic2.getLabel() == null || topic2.getLabel().isEmpty()) && (topic = this.f55291b) != null && topic.getLabel() != null && !this.f55291b.getLabel().isEmpty())) {
                topic2.setUserTitles(this.f55291b.getUserTitles());
                topic2.setLabel(this.f55291b.getLabel());
            }
            TopicSubListFragment.this.m60722ne(topic2);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<DynamicDataInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 19) {
                return new MsgLoader(TopicSubListFragment.this.f55179s, args, DynamicDataInfo.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<DynamicDataInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$w */
    public class C15720w implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f55293a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$w$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(TopicSubListFragment.this.getContext(), message).m23623s();
            }
        }

        public C15720w(final Attachment val$attachment) {
            this.f55293a = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(TopicSubListFragment.this.getContext()).m39680s(TopicSubListFragment.this.getContext(), this.f55293a, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$w0 */
    public class C15721w0 implements Observer<Result> {
        public C15721w0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            if (result != null) {
                TopicSubListFragment.this.m60588Ac(result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$x */
    public class DialogInterfaceOnClickListenerC15722x implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f55297a;

        public DialogInterfaceOnClickListenerC15722x(final CustomerDialog val$cd) {
            this.f55297a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f55297a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$x0 */
    public class C15723x0 extends C2815a<List<String>> {
        public C15723x0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$y */
    public class DialogInterfaceOnClickListenerC15724y implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f55300a;

        public DialogInterfaceOnClickListenerC15724y(final Topic val$topic) {
            this.f55300a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicSubListFragment.this.m60650Sb(this.f55300a, "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$y0 */
    public class C15725y0 implements TopicSubListAdapter.InterfaceC15631e0 {
        public C15725y0() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: a */
        public CourseGroupClassItem mo53673a() {
            return TopicSubListFragment.this.f55171k1;
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: b */
        public void mo53674b(Topic topic) {
            TopicSubListFragment.this.m60820qd(topic, true);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: c */
        public void mo53675c(Topic topic) {
            TopicSubListFragment.this.m60753Ad(topic);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: d */
        public boolean mo53676d(Topic item) {
            return TopicSubListFragment.this.f55156Z1.contains(item);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: e */
        public void mo53677e(String puId) {
            TopicSubListFragment.this.m60809j8(puId);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: f */
        public void mo53678f(View itemView, View viewCover, Topic item) {
            TopicSubListFragment.this.m60836yd(itemView, viewCover, item);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: g */
        public UserFlower mo53679g(Topic topic) {
            return TopicSubListFragment.this.m60706jc(topic.getCreate_puid());
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: h */
        public void mo53680h(View parentView, final Topic item, final Attachment attachment) {
            TopicSubListFragment.this.m60796ae(parentView, item, attachment);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: i */
        public boolean mo53681i(Topic item) {
            if (TopicSubListFragment.this.f55150X1 != null && TopicSubListFragment.this.f55150X1.size() > 0 && item != null) {
                for (int i11 = 0; i11 < TopicSubListFragment.this.f55150X1.size(); i11++) {
                    if (((Topic) TopicSubListFragment.this.f55150X1.get(i11)).getId() == item.getId()) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: j */
        public void mo53682j(Topic topic) {
            TopicSubListFragment.this.m60820qd(topic, true);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: k */
        public void mo53683k(Topic item, View pView) {
            if (!TopicSubListFragment.this.f55149X0) {
                if (C33960f.m137133i()) {
                    return;
                }
                TopicSubListFragment.this.m60810jd(item);
            } else {
                if (pView.getTag() == null) {
                    return;
                }
                TopicSubListAdapter.C15633f0 c15633f0 = (TopicSubListAdapter.C15633f0) pView.getTag();
                c15633f0.f54942I.setChecked(!r3.isChecked());
                c15633f0.f54942I.isChecked();
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: l */
        public void mo53684l(Topic topic) {
            TopicSubListFragment.this.m60591Bb(topic.getCreaterId() + "", false);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: m */
        public void mo53685m(Topic topic) {
            TopicSubListFragment.this.m60695gd(topic);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: q */
        public void mo53686q(Topic topic, boolean checked) {
            if (checked) {
                if (topic != null) {
                    TopicSubListFragment.this.f55156Z1.add(topic);
                    TopicSubListFragment.this.f55192y1.m29039c(topic);
                }
            } else if (topic != null && TopicSubListFragment.this.f55156Z1 != null && TopicSubListFragment.this.f55156Z1.size() > 0) {
                for (int i11 = 0; i11 < TopicSubListFragment.this.f55156Z1.size(); i11++) {
                    if (((Topic) TopicSubListFragment.this.f55156Z1.get(i11)).getId() == topic.getId()) {
                        Topic topic2 = (Topic) TopicSubListFragment.this.f55156Z1.get(i11);
                        TopicSubListFragment.this.f55156Z1.remove(topic2);
                        TopicSubListFragment.this.f55192y1.m29045j(topic2);
                    }
                }
            }
            TopicSubListFragment.this.m60771Md();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$z */
    public class RunnableC15726z implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15726z() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EventBus.getDefault().post(new C40753p());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListFragment$z0 */
    public class C15727z0 implements C14108f0.f {
        public C15727z0() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.f
        /* renamed from: a */
        public void mo53583a(String groupId, int status) {
            if (TopicSubListFragment.this.isAdded() && C26117w.m106852d(groupId, TopicSubListFragment.this.f55183u.getId())) {
                TopicSubListFragment.this.f55183u.setShowPic(status);
                TopicSubListFragment.this.m60779Rd();
            }
        }
    }

    /* renamed from: Hc */
    private boolean m60613Hc(Group group) {
        return group != null && group.getIsCheck() == 1;
    }

    /* renamed from: Lc */
    private boolean m60626Lc(Group group) {
        return (group == null || group.getGroupAuth() == null || group.getGroupAuth().getAddMem() != 1) ? false : true;
    }

    /* renamed from: Od */
    private void m60636Od(String context, Result result_c, boolean isLocalData) {
        TopTopicList topTopicList;
        Group group;
        List<Topic> list = null;
        if (isLocalData) {
            Result result = (Result) C41243d.m166798a().m107936s(context, new C15703q0().m2969g());
            topTopicList = result != null ? (TopTopicList) result.getData() : null;
        } else {
            topTopicList = (TopTopicList) result_c.getData();
            if (!TextUtils.isEmpty(result_c.getRawData()) && (group = this.f55183u) != null && this.f55146W0 != null && this.f55132Q != 1) {
                this.f55188w1.m54507z(group.getId(), this.f55183u.getId(), 1, AccountManager.m97946E().m97969F().getPuid(), result_c.getRawData(), this.f55146W0.getFolder_uuid());
            }
        }
        if (topTopicList != null) {
            list = topTopicList.getList();
            for (Topic topic : list) {
                if (topic.getCreate_time() >= this.f55167g1 && !C26117w.m106852d(topic.getCreate_puid(), AccountManager.m97946E().m97969F().getPuid())) {
                    if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), topic.getCreaterId() + "")) {
                        topic.setAlreadlyRead(1);
                    }
                }
            }
        }
        List<Topic> list2 = this.f55145W;
        if (list2 != null && list2.size() > 0) {
            this.f55145W.clear();
        }
        if (list != null) {
            this.f55145W.addAll(list);
        }
        this.f55113H.notifyDataSetChanged();
        if (isLocalData) {
            m60640Pd();
        } else {
            m60671Zc();
        }
    }

    /* renamed from: Pd */
    private void m60640Pd() {
        this.f55120K1 = 0;
        GroupInTopicCache groupInTopicCacheM54556o = this.f55190x1.m54556o(AccountManager.m97946E().m97969F().getPuid(), this.f55183u.getId(), this.f55120K1 + "", this.f55146W0.getFolder_uuid());
        if (groupInTopicCacheM54556o != null) {
            m60759Eb(groupInTopicCacheM54556o.getCacheContent());
            return;
        }
        m60793Yd();
        this.f55168h1.setVisibility(8);
        this.f55123M.setVisibility(0);
        this.f55169i1.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rd */
    public void m60734rd(Context context, Result result) {
        if (context == null) {
            result.setStatus(0);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            SimpleData simpleData = (SimpleData) C41243d.m166798a().m107935r(result.getRawData(), SimpleData.class);
            if (simpleData != null) {
                if (simpleData.getResult() == 1) {
                    result.setStatus(1);
                    result.setMessage(simpleData.getMsg());
                } else if (simpleData.getResult() == -1) {
                    result.setStatus(-1);
                    result.setMessage(simpleData.getErrorMsg());
                } else {
                    result.setStatus(0);
                    result.setMessage(simpleData.getErrorMsg());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }

    /* renamed from: Ad */
    public final synchronized void m60753Ad(Topic topic) {
        C35164d.m139658h(6);
        Iterator<Topic> it = this.f55138T.iterator();
        while (it.hasNext()) {
            if (topic.getId() == it.next().getId()) {
                return;
            }
        }
        this.f55138T.add(topic);
        String strM86883Ta = topic.getIsPraise() == 0 ? C21883s.m86883Ta(topic.getUuid(), AccountManager.m97946E().m97969F().getPuid(), this.f55183u.getBbsid()) : C21883s.m86858S(topic.getUuid(), AccountManager.m97946E().m97969F().getPuid(), this.f55183u.getBbsid());
        this.f55185v.destroyLoader(1);
        C14133d0.m54344a().m54349f(true, NotifyFrom.TOPICLIST);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86883Ta);
        this.f55185v.initLoader(1, bundle, new C15698o1(topic));
    }

    /* renamed from: Jc */
    public boolean m60765Jc(Group group) {
        return group != null && group.getDeptId() == 10000;
    }

    /* renamed from: Tb */
    public final void m60782Tb(long tid) {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 >= this.f55115I.size()) {
                break;
            }
            Topic topic = this.f55115I.get(i12);
            if (topic.getId() == tid) {
                this.f55115I.remove(topic);
                break;
            }
            i12++;
        }
        while (true) {
            if (i11 >= this.f55145W.size()) {
                break;
            }
            Topic topic2 = this.f55145W.get(i11);
            if (topic2.getId() == tid) {
                this.f55145W.remove(topic2);
                break;
            }
            i11++;
        }
        this.f55113H.notifyDataSetChanged();
    }

    /* renamed from: Ub */
    public final boolean m60784Ub(List<Topic> topicList, long delId) {
        for (int i11 = 0; i11 < topicList.size(); i11++) {
            if (this.f55145W.get(i11).getId() == delId) {
                topicList.remove(i11);
                return true;
            }
        }
        return false;
    }

    /* renamed from: Xd */
    public final void m60790Xd(int status, long topicid) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f55115I.size()) {
                break;
            }
            Topic topic = this.f55115I.get(i11);
            if (topic.getId() == topicid) {
                topic.setChoice(status);
                Topic topicM60794Zb = m60794Zb(topic);
                if (topicM60794Zb != null) {
                    topicM60794Zb.setChoice(status);
                }
                m60834yb(topic);
                this.f55113H.notifyDataSetChanged();
            } else {
                i11++;
            }
        }
        Iterator<Topic> it = this.f55145W.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Topic next = it.next();
            if (next.getId() == topicid) {
                next.setChoice(status);
                break;
            }
        }
        this.f55113H.notifyDataSetChanged();
    }

    /* renamed from: bd */
    public final boolean m60798bd(Topic topic) {
        List<TopicImage> content_imgs;
        return topic != null && (content_imgs = topic.getContent_imgs()) != null && content_imgs.size() >= 9 && !C33960f.m137142r(this.f55179s) && C33960f.m137136l(this.f55179s) && C39327a.f143008N;
    }

    /* renamed from: ge */
    public final int m60806ge(View viewCover) {
        int[] iArr = new int[2];
        viewCover.getLocationOnScreen(iArr);
        return iArr[1];
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: jd */
    public final void m60810jd(Topic topic) {
        m60812kd(topic, true);
    }

    /* renamed from: yb */
    public final void m60834yb(Topic topic) {
        for (int i11 = 0; i11 < this.f55134R.size(); i11++) {
            if (this.f55134R.get(i11).getId() == topic.getId()) {
                this.f55134R.set(i11, topic);
                return;
            }
        }
        this.f55134R.add(topic);
    }

    /* renamed from: zd */
    public final synchronized void m60838zd() {
        if (C26117w.m106867s(this.f55183u.getId())) {
            return;
        }
        if (this.f55131P1 == null) {
            C6518a.m23606k(this.f55179s, "接口中还没有加点赞的数据噢").m23623s();
            return;
        }
        this.f55185v.destroyLoader(1);
        this.f55151Y.setVisibility(0);
        String strM86855Ra = C21883s.m86855Ra(this.f55183u.getId(), AccountManager.m97946E().m97969F().getUid(), this.f55131P1.getIsPraise() == 0 ? 1 : -1, 0, this.f55183u.getBbsid());
        C14133d0.m54344a().m54349f(true, NotifyFrom.TOPICLIST);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86855Ra);
        this.f55185v.initLoader(65330, bundle, new C15695n1(this, null));
    }

    /* renamed from: Ab */
    private void m60587Ab(final List<Topic> topicList) {
        if (topicList == null) {
            return;
        }
        Iterator<Topic> it = topicList.iterator();
        while (it.hasNext()) {
            this.f55163c1.m64782h(it.next().getAttachment());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ac */
    public void m60588Ac(Result data) {
        this.f55151Y.setVisibility(8);
        if (data.getStatus() != 1) {
            String message = data.getMessage();
            if (C26117w.m106865q(message)) {
                message = "抱歉，小组封面修改失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(this.f55179s, message).m23623s();
            return;
        }
        try {
            List list = (List) new Gson().m107936s(new JSONObject(data.getRawData()).optJSONObject("data").optString("introduceImgList"), new C15723x0().m2969g());
            if (list != null) {
                this.f55183u.getIntroduceImgList().clear();
                this.f55183u.getIntroduceImgList().addAll(list);
                m60779Rd();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Bb */
    public void m60591Bb(String uid, boolean remove) {
        ValidateFriendActivity.m100022q5(this.f55179s, 65446, uid, remove);
    }

    /* renamed from: Bc */
    public static void m60592Bc(Activity activity) {
        ((InputMethodManager) activity.getSystemService("input_method")).toggleSoftInput(0, 2);
    }

    /* renamed from: Cb */
    private void m60595Cb(final int type) {
        if (C26117w.m106867s(this.f55127O) || this.f55132Q != 1) {
            return;
        }
        new Thread(new RunnableC15672g(type)).start();
    }

    /* renamed from: Dd */
    private List<Topic> m60598Dd(List<Topic> orderList) {
        TreeSet treeSet = new TreeSet(new C15656a1());
        treeSet.addAll(orderList);
        return new ArrayList(treeSet);
    }

    /* renamed from: Ec */
    private void m60601Ec() {
        this.f55109F.setOnLoadMoreListener(new C15671f1());
        this.f55111G.setOnScrollListener(new C15674g1());
    }

    /* renamed from: Ed */
    private List<TopicFolder> m60602Ed(List<TopicFolder> orderList) {
        TreeSet treeSet = new TreeSet(new C15659b1());
        treeSet.addAll(orderList);
        return new ArrayList(treeSet);
    }

    /* renamed from: Fb */
    private void m60605Fb() {
        if (!this.f55115I.isEmpty()) {
            this.f55123M.setVisibility(8);
            int i11 = this.f55132Q;
            if (i11 == 12 || i11 == 11) {
                return;
            }
            this.f55168h1.setVisibility(0);
            return;
        }
        if (this.f55132Q == 1) {
            this.f55168h1.setVisibility(8);
            this.f55123M.setVisibility(0);
        } else {
            if (!this.f55130P0.isEmpty()) {
                this.f55123M.setVisibility(8);
                return;
            }
            m60793Yd();
            this.f55168h1.setVisibility(8);
            this.f55123M.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fd */
    public void m60607Fd(TopicFolder folder) {
        Iterator<TopicFolder> it = this.f55130P0.iterator();
        while (it.hasNext()) {
            TopicFolder next = it.next();
            if (next != null && next.getId() == folder.getId()) {
                it.remove();
                return;
            }
        }
    }

    /* renamed from: Gb */
    private void m60610Gb() {
        if (m60613Hc(this.f55183u)) {
            m60681ce();
        } else {
            m60791Yb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Id */
    public void m60617Id() {
        Intent intent = new Intent();
        intent.setAction(WebAppGroupSupermaketFragment.f85992h1);
        LocalBroadcastManager.getInstance(getContext()).sendBroadcast(intent);
    }

    /* renamed from: Jb */
    private Attachment m60620Jb(AttChatGroup chatGroup) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(30);
        AttMission attMission = new AttMission();
        attMission.setAtype(37);
        attachment.setAtt_mission(attMission);
        attachment.setAtt_chat_group(chatGroup);
        return attachment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jd */
    public void m60621Jd() {
        Intent intent = new Intent();
        intent.setAction(WebAppViewerActivity.f85997q);
        LocalBroadcastManager.getInstance(getContext()).sendBroadcast(intent);
    }

    /* renamed from: Pb */
    private void m60639Pb(Topic topTopic) {
        Iterator<Topic> it = this.f55115I.iterator();
        while (it.hasNext()) {
            Topic next = it.next();
            if (topTopic.getId() == next.getId()) {
                next.setAlreadlyRead(0);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qb */
    public HashMap<String, String> m60643Qb() {
        HashMap<String, String> map = new HashMap<>();
        if (C26117w.m106865q(AccountManager.m97946E().m97969F().getUid())) {
            map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        } else {
            map.put("uid", AccountManager.m97946E().m97969F().getUid());
        }
        Group group = this.f55183u;
        if (group != null) {
            if (!TextUtils.isEmpty(group.getBbsid())) {
                map.put("bbsid", this.f55183u.getBbsid());
                return map;
            }
            map.put("circleId", this.f55183u.getId());
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rc */
    public void m60647Rc(String joinMessage) {
        if (this.f55183u.getStatus_join() != 1) {
            if (this.f55132Q != 9) {
                C15859d2 c15859d2M61111h = C15859d2.m61111h(this.f55179s, this.f55183u, this.f55185v, 4);
                c15859d2M61111h.m61116j(new C15681j());
                c15859d2M61111h.m61115g(this.f55189x, joinMessage, new C15687l());
            } else {
                int i11 = this.f55161b1;
                if (i11 != -1) {
                    m60816oe(i11, 1);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sb */
    public void m60650Sb(Topic topic, String reason) {
        if (C26117w.m106867s(this.f55183u.getId())) {
            return;
        }
        try {
            this.f55185v.destroyLoader(5);
            this.f55151Y.setVisibility(0);
            String strM87242s1 = C21883s.m87242s1(AccountManager.m97946E().m97969F().getPuid(), this.f55183u.getId(), topic.getBbsid(), topic.getUuid(), String.valueOf(topic.getId()), reason);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM87242s1);
            this.f55185v.initLoader(5, bundle, new C15683j1(topic));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Tc */
    public void m60653Tc() {
        String strM86630C4;
        if (!NetworkUtils.isNetworkAvailable(this.f55179s) && this.f55183u != null && this.f55146W0 != null) {
            GroupInTopicCache groupInTopicCacheM54501o = this.f55188w1.m54501o(AccountManager.m97946E().m97969F().getPuid(), this.f55183u.getId(), this.f55146W0.getFolder_uuid());
            if (groupInTopicCacheM54501o != null) {
                m60636Od(groupInTopicCacheM54501o.getCacheContent(), null, true);
                return;
            } else {
                m60640Pd();
                return;
            }
        }
        getLoaderManager().destroyLoader(3);
        this.f55117J.setVisibility(8);
        this.f55117J.setOnClickListener(null);
        Bundle bundle = new Bundle();
        if (this.f55132Q == 5) {
            if (C26117w.m106865q(this.f55183u.getSinfo())) {
                this.f55183u.setSinfo("");
            }
            strM86630C4 = C21883s.m86660E4(this.f55183u.getId(), AccountManager.m97946E().m97969F().getUid(), 256, this.f55183u.getStype(), "", this.f55183u.getBbsid());
        } else {
            strM86630C4 = C21883s.m86630C4(this.f55183u.getId() + "", this.f55183u.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), 256);
        }
        bundle.putString("apiUrl", strM86630C4);
        getLoaderManager().initLoader(3, bundle, new C15710s1());
    }

    /* renamed from: Wb */
    private boolean m60660Wb(int attachmentType) {
        return attachmentType == 29 || attachmentType == 18 || attachmentType == 38 || attachmentType == 26;
    }

    /* renamed from: Wc */
    private void m60661Wc() {
        if (this.f55133Q1 == null) {
            C21127j c21127j = new C21127j(getActivity(), this.f55185v);
            this.f55133Q1 = c21127j;
            c21127j.m83501h(new C15685k0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wd */
    public void m60662Wd(Topic item) {
        for (Topic topic : this.f55145W) {
            if (item.getId() == topic.getId()) {
                topic.setAlreadlyRead(0);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xc */
    public void m60666Xc() {
        this.f55185v.destroyLoader(65315);
        this.f55151Y.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86894U7(AccountManager.m97946E().m97969F().getPuid(), this.f55183u.getId()));
        this.f55185v.initLoader(65315, bundle, new C15710s1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Zc */
    public void m60671Zc() {
        String str;
        String strM86653Dc;
        if (C26117w.m106867s(this.f55183u.getId())) {
            return;
        }
        int width = (int) ((C6515e.m23596a(getActivity()).getWidth() - C6514d.m23592a(this.f55179s, 36.0f)) / 2.0f);
        getLoaderManager().destroyLoader(1);
        Bundle bundle = new Bundle();
        String folder_uuid = "";
        if (this.f55119K) {
            this.f55175o1 = "";
            this.f55120K1 = 0;
        }
        if (this.f55132Q != 1) {
            this.f55127O = "";
        }
        if (this.f55146W0 == null) {
            str = "";
        } else {
            str = this.f55146W0.getId() + "";
        }
        String strM56036i = C14531c.m56036i(this.f55171k1, 1);
        Group group = this.f55183u;
        if (group != null && group.getGroupAuth() != null && this.f55183u.getGroupAuth().getAddMem() == 1 && this.f55183u.getGroupAuth().getAddManager() == 0) {
            strM56036i = C14531c.m56034g(this.f55171k1, this.f55172l1);
        }
        String str2 = strM56036i;
        int i11 = this.f55132Q;
        if (i11 == 10) {
            strM86653Dc = C21883s.m86756Ka(this.f55183u.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), this.f55127O, width, this.f55175o1, 20, this.f55146W0.getFolder_uuid(), str2);
        } else if (i11 == 11) {
            strM86653Dc = C21883s.m86679F8(this.f55183u.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), this.f55127O, width, this.f55175o1, 20, "0", str2, this.f55101B1, 15);
        } else if (i11 == 12) {
            strM86653Dc = C21883s.m86638Cc(AccountManager.m97946E().m97969F().getPuid(), this.f55104C1.getUuid(), this.f55183u.getBbsid(), width, this.f55122L1.getOrders(), this.f55175o1, 20, "", str2);
        } else {
            TopicFolder topicFolder = this.f55146W0;
            if (topicFolder != null && !TextUtils.isEmpty(topicFolder.getFolder_uuid())) {
                folder_uuid = this.f55146W0.getFolder_uuid();
            }
            if (TextUtils.isEmpty(folder_uuid)) {
                strM86653Dc = C21883s.m86653Dc(this.f55183u.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), this.f55127O, width, this.f55175o1, 20, str, str2, "", m60805fe(), this.f55129P);
            } else {
                String str3 = folder_uuid;
                strM86653Dc = C21883s.m86653Dc(this.f55183u.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), this.f55127O, width, this.f55175o1, 20, str3, str2, str3, m60805fe(), this.f55129P);
            }
        }
        bundle.putString("apiUrl", strM86653Dc);
        this.f55123M.setVisibility(8);
        this.f55117J.setVisibility(8);
        this.f55117J.setOnClickListener(null);
        getLoaderManager().initLoader(1, bundle, new C15710s1());
    }

    /* renamed from: Zd */
    private void m60672Zd(Attachment attachment, Topic topic) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(1);
        sourceData.setTopic(topic);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C13449m.m51820J(this.f55179s, 1, sourceData, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ad */
    public void m60675ad(Topic topic) {
        Intent intent = new Intent(getActivity(), (Class<?>) TopicFolderListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("topic", topic);
        bundle.putParcelable("group", this.f55183u);
        bundle.putParcelable("courseGroupClassInfo", this.f55171k1);
        bundle.putParcelable("mfolder", this.f55146W0);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: cd */
    public static TopicSubListFragment m60680cd(Bundle args) {
        TopicSubListFragment topicSubListFragment = new TopicSubListFragment();
        topicSubListFragment.setArguments(args);
        return topicSubListFragment;
    }

    /* renamed from: ce */
    private void m60681ce() {
        CustomerDialog customerDialog = new CustomerDialog(this.f55179s);
        customerDialog.m24858C("分享后可能会被非本小组人员查看和分享，确定分享吗？");
        customerDialog.m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC15705r()).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* renamed from: ed */
    private void m60686ed() {
        String rankUrl = this.f55183u.getRankUrl();
        if (C26117w.m106867s(rankUrl)) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(rankUrl);
        webViewerParams.setUseClientTool(0);
        Intent intent = new Intent(this.f55179s, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f55179s.startActivity(intent);
    }

    /* renamed from: ee */
    private void m60687ee() {
        C16007e c16007e = new C16007e();
        c16007e.m61922c(this.f55122L1.getOrders());
        c16007e.m61921b(new C15693n()).m61926a(0).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C15696o()).m61926a(1).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C15699p()).m61926a(2).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C15702q()).m61926a(3).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61925f(this.f55179s, this.f55111G);
    }

    /* renamed from: fc */
    private List<String> m60690fc() {
        CourseGroupClassItem courseGroupClassItem;
        ArrayList arrayList = new ArrayList();
        UserAuth userAuth = this.f55176p1;
        if (userAuth != null && userAuth.getGroupAuth() != null) {
            if (this.f55132Q == 12) {
                arrayList.add(f55073k3);
                return arrayList;
            }
            GroupAuth groupAuth = this.f55176p1.getGroupAuth();
            if (groupAuth.getAddTopicFolder() == 1 || ((courseGroupClassItem = this.f55171k1) != null && courseGroupClassItem.getRule() != 0)) {
                if (m60765Jc(this.f55183u)) {
                    arrayList.add(f55051Y2);
                } else {
                    arrayList.add(f55051Y2);
                }
            }
            if (groupAuth.getBatchOperation() == 1) {
                arrayList.add(f55053a3);
            }
            arrayList.add(f55073k3);
            if (this.f55115I.isEmpty()) {
                for (int i11 = 0; i11 < this.f55130P0.size(); i11++) {
                    if (this.f55130P0.get(i11).getCount() > 0) {
                        arrayList.add(f55057c3);
                        return arrayList;
                    }
                }
            } else {
                arrayList.add(f55057c3);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fd */
    public void m60691fd(String item) {
        if (C26117w.m106852d(item, f55045S2)) {
            m60716mc();
            return;
        }
        if (C26117w.m106852d(item, f55046T2)) {
            m60703ie();
            return;
        }
        if (C26117w.m106852d(item, f55051Y2)) {
            m60665Xb(true, this.f55146W0);
            return;
        }
        if (C26117w.m106852d(item, f55048V2)) {
            m60726od();
            return;
        }
        if (C26117w.m106852d(item, f55049W2)) {
            C35164d.m139660j(0);
            m60729pe();
            return;
        }
        if (C26117w.m106852d(item, f55059d3)) {
            C14125v.m54299n(getActivity(), this.f55183u.getId(), this.f55183u.getBbsid(), 0, TopicListActivity.f47780m);
            return;
        }
        if (C26117w.m106852d(item, f55061e3)) {
            m60717md();
            return;
        }
        if (C26117w.m106852d(item, f55050X2)) {
            C35164d.m139658h(1);
            m60729pe();
            return;
        }
        if (C26117w.m106852d(item, f55063f3)) {
            m60725oc(this.f55183u.getGroupChatId());
            return;
        }
        if (C26117w.m106852d(item, f55047U2)) {
            m60707je();
            return;
        }
        if (C26117w.m106852d(item, f55065g3)) {
            m60666Xc();
            return;
        }
        if (C26117w.m106852d(item, f55067h3) || C26117w.m106852d(item, f55069i3)) {
            m60686ed();
            return;
        }
        if (C26117w.m106852d(item, f55057c3)) {
            m60610Gb();
            return;
        }
        if (C26117w.m106852d(item, f55052Z2)) {
            m60702id(1);
            return;
        }
        if (C26117w.m106852d(item, f55053a3)) {
            m60702id(1);
        } else if (C26117w.m106852d(item, f55073k3)) {
            C35164d.m139657g(0);
            m60687ee();
        }
    }

    /* renamed from: gc */
    private List<String> m60694gc() {
        ArrayList arrayList = new ArrayList();
        ArrayList<Topic> arrayList2 = this.f55115I;
        if (arrayList2 != null) {
            Iterator<Topic> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getCreate_puid());
            }
        }
        return arrayList;
    }

    /* renamed from: hd */
    private void m60698hd() {
        if (this.f55149X0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", this.f55146W0);
        bundle.putParcelable("group", this.f55183u);
        C12265d.m47318b().m47322e("topicList", this.f55115I);
        bundle.putParcelable("courseGroupClassInfo", this.f55171k1);
        BatchEditTopicFolderActivity.m55035B6(getActivity(), bundle);
    }

    /* renamed from: ie */
    private void m60703ie() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f55183u);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra(C33665n.f128666z, selPersonInfo);
        intent.putExtra("canChangeReceiver", false);
        intent.putExtra(C10883e.f36843a, C10883e.f36833Q);
        intent.putExtra("tag", "circleId" + this.f55183u.getId());
        startActivityForResult(intent, 36928);
    }

    private void initView(View view) {
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.to_top);
        this.f55154Z = imageView;
        C15684k c15684k = null;
        imageView.setOnClickListener(new ViewOnClickListenerC15680i1(this, c15684k));
        this.f55189x = view.findViewById(C8207R.id.parentView);
        View viewFindViewById = view.findViewById(C8207R.id.viewTitleBar);
        this.f55191y = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC15680i1(this, c15684k));
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f55193z = button;
        button.setOnClickListener(new ViewOnClickListenerC15680i1(this, c15684k));
        TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f55098A = textView;
        textView.addTextChangedListener(new C15665d1());
        this.f55098A.setMaxLines(2);
        this.f55100B = (Button) view.findViewById(C8207R.id.btnRight);
        this.f55102C = (Button) view.findViewById(C8207R.id.btnRight2);
        C6335d.m22919d().m23008u().mo22909i("TopicSubListFragment", "initView " + this.f55149X0);
        if (this.f55149X0) {
            m60771Md();
            this.f55102C.setVisibility(8);
            this.f55100B.setOnClickListener(new ViewOnClickListenerC15680i1(this, c15684k));
        } else {
            this.f55100B.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
            this.f55100B.setOnClickListener(new ViewOnClickListenerC15680i1(this, c15684k));
            this.f55100B.setVisibility(8);
            this.f55102C.setOnClickListener(new ViewOnClickListenerC15680i1(this, c15684k));
            this.f55102C.setVisibility(8);
        }
        int i11 = this.f55132Q;
        if (i11 == 1) {
            this.f55098A.setText(this.f55127O);
            this.f55191y.setVisibility(8);
        } else if (i11 == 11) {
            this.f55168h1.setVisibility(8);
            this.f55191y.setVisibility(8);
        } else if (i11 == 12) {
            this.f55168h1.setVisibility(8);
        } else {
            Group group = this.f55183u;
            if (group != null && !C26117w.m106865q(group.getName())) {
                TopicFolder topicFolder = this.f55146W0;
                if (topicFolder == null) {
                    m60786Ud(this.f55183u.getName());
                } else {
                    this.f55098A.setText(topicFolder.getName());
                }
            }
        }
        PullToRefreshListView pullToRefreshListView = (PullToRefreshListView) view.findViewById(C8207R.id.lvTopic);
        this.f55111G = pullToRefreshListView;
        pullToRefreshListView.mo107119c();
        View viewInflate = LayoutInflater.from(this.f55179s).inflate(C8207R.layout.head_topiclist_img, (ViewGroup) null);
        this.f55137S1 = viewInflate;
        this.f55139T1 = (LinearLayout) viewInflate.findViewById(C8207R.id.llContainer);
        this.f55141U1 = (ImageView) this.f55137S1.findViewById(C8207R.id.ivGroupHead);
        if (this.f55132Q != 1) {
            if (!this.f55149X0) {
                this.f55111G.addHeaderView(this.f55105D);
            }
            if (this.f55146W0 == null) {
                this.f55111G.addHeaderView(this.f55137S1);
            }
            this.f55111G.setOnRefreshListener(new C15713t1(this, c15684k));
        }
        View viewFindViewById2 = view.findViewById(C8207R.id.viewReload);
        this.f55117J = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f55117J.setOnClickListener(new ViewOnClickListenerC15680i1(this, c15684k));
        TopicSubListAdapter topicSubListAdapter = new TopicSubListAdapter(this.f55179s, this.f55145W, this.f55115I, this.f55130P0, this.f55162c0, this.f55163c1, this.f55148X);
        this.f55113H = topicSubListAdapter;
        topicSubListAdapter.m60533C(this.f55183u);
        this.f55113H.m60570x(this.f55149X0);
        this.f55113H.m60539I(this.f55110F1);
        this.f55113H.m60538H(this.f55112G1);
        this.f55113H.m60546P(this.f55144V1);
        this.f55111G.setAdapter((BaseAdapter) this.f55113H);
        TopicListFooter topicListFooter = new TopicListFooter(getActivity());
        this.f55109F = topicListFooter;
        this.f55111G.addFooterView(topicListFooter);
        this.f55109F.setLoadEnable(false);
        this.f55113H.m60572z(this.f55109F);
        this.f55123M = (RelativeLayout) view.findViewById(C8207R.id.rl_no_list_tip);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tv_no_data_tip);
        this.f55125N = textView2;
        if (this.f55132Q == 1) {
            textView2.setText(getString(C25727R.string.common_no_search_result));
        }
        View viewFindViewById3 = view.findViewById(C8207R.id.pbWait);
        this.f55151Y = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        View viewFindViewById4 = view.findViewById(C8207R.id.enterLoadding);
        this.f55169i1 = viewFindViewById4;
        viewFindViewById4.setVisibility(0);
        m60804ec();
        m60758Dc();
        m60601Ec();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc */
    public UserFlower m60706jc(String puid) {
        C21127j c21127j = this.f55133Q1;
        if (c21127j == null) {
            return null;
        }
        return c21127j.m83497d(puid);
    }

    /* renamed from: je */
    private void m60707je() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164700Q0(), this.f55183u.getId(), AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 17));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(getActivity(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ke */
    public void m60710ke() {
        PullToRefreshListView pullToRefreshListView = this.f55111G;
        if (pullToRefreshListView != null) {
            int firstVisiblePosition = pullToRefreshListView.getFirstVisiblePosition();
            int lastVisiblePosition = this.f55111G.getLastVisiblePosition();
            if (firstVisiblePosition == 0) {
                return;
            }
            if (lastVisiblePosition > 10) {
                this.f55111G.setSelection(10);
            }
            this.f55111G.postDelayed(new RunnableC15678i(), 20L);
            if (this.f55154Z.getVisibility() == 0) {
                this.f55154Z.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lc */
    public void m60713lc() {
        Intent intent = new Intent(this.f55179s, (Class<?>) TopicSearchActivity.class);
        Bundle bundle = new Bundle();
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getArguments().getParcelable("clazzData");
        if (chatCourseInfo != null) {
            bundle.putInt(C10883e.f36845b, C10883e.f36854f0);
            bundle.putParcelable("clazzData", chatCourseInfo);
        }
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f55183u);
        bundle.putParcelable("folder", this.f55146W0);
        bundle.putParcelableArrayList("folderlist", this.f55143V0);
        bundle.putParcelable("courseGroupClassInfo", this.f55171k1);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65027);
    }

    /* renamed from: mc */
    private void m60716mc() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f55183u);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(this.f55179s, (Class<?>) CreateChatOrAddMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(C33665n.f128666z, selPersonInfo);
        bundle.putInt("chatCreateFrom", 1);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65297);
    }

    /* renamed from: md */
    private void m60717md() {
        Intent intent = new Intent(getActivity(), (Class<?>) GroupMissionActivity.class);
        intent.putExtra(CreateTopicActivityNew.f51311b1, this.f55183u);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nc */
    public void m60721nc() {
        if (this.f55183u.getStatus_join() == 1) {
            if (ServiceAppConfig.getCurConfig().getNoPhone() == 0 && TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPhone())) {
                C16756d.m64950c(getContext());
                return;
            }
            Intent intent = new Intent(getActivity(), (Class<?>) CreateTopicActivityNew.class);
            Bundle bundle = new Bundle();
            if (this.f55132Q == 11) {
                bundle.putInt("topicType", 15);
                bundle.putString("chapterId", this.f55101B1);
            }
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f55183u);
            bundle.putParcelable("courseGroupClassInfo", this.f55171k1);
            if (this.f55172l1 != null) {
                C12265d.m47318b().m47322e(CreateTopicActivityNew.f51319j1, this.f55172l1);
            }
            bundle.putParcelable(CreateTopicActivityNew.f51322m1, this.f55173m1);
            TopicFolder topicFolder = this.f55146W0;
            if (topicFolder != null) {
                bundle.putParcelable("folder", topicFolder);
            }
            intent.putExtra("args", bundle);
            startActivityForResult(intent, 65298);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ne */
    public void m60722ne(Topic topic) {
        if (topic == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f55145W.size(); i11++) {
            Topic topic2 = this.f55145W.get(i11);
            if (topic2.getId() == topic.getId()) {
                this.f55145W.remove(i11);
                topic.setAlreadlyRead(topic2.getAlreadlyRead());
                this.f55145W.add(i11, topic);
                this.f55113H.notifyDataSetChanged();
                return;
            }
        }
        for (int i12 = 0; i12 < this.f55115I.size(); i12++) {
            Topic topic3 = this.f55115I.get(i12);
            if (topic3.getId() == topic.getId()) {
                this.f55115I.remove(i12);
                topic.setAlreadlyRead(topic3.getAlreadlyRead());
                this.f55115I.add(i12, topic);
                this.f55113H.notifyDataSetChanged();
                return;
            }
        }
    }

    /* renamed from: oc */
    private void m60725oc(String groupChatId) {
        Intent intent = new Intent(this.f55179s, (Class<?>) ChattingActivity.class);
        this.f55181t.putString("imGroupName", groupChatId);
        intent.putExtras(this.f55181t);
        this.f55179s.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zc */
    public void m60752zc(Result data) {
        this.f55151Y.setVisibility(8);
        if (data.getStatus() != 1) {
            C6518a.m23606k(this.f55179s, data.getMessage()).m23623s();
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(data.getRawData().toString()).optJSONObject("data");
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
                if (C26117w.m106867s(strOptString)) {
                    return;
                }
                m60769Lb(strOptString, strOptString2, arrayList);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Cc */
    public final void m60755Cc() {
        GroupPraise groupPraise = this.f55131P1;
        if (groupPraise == null || groupPraise.getIsPraise() == 0) {
            return;
        }
        this.f55131P1.getIsPraise();
    }

    /* renamed from: Cd */
    public final void m60756Cd(Topic topic) {
        this.f55151Y.setVisibility(0);
        this.f55185v.destroyLoader(10);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87177nb(topic.getUuid(), AccountManager.m97946E().m97969F().getPuid(), this.f55183u.getBbsid()));
        this.f55185v.initLoader(10, bundle, new C15701p1(topic));
    }

    /* renamed from: Db */
    public final boolean m60757Db() {
        OperationAuth operationAuth = this.f55140U;
        return operationAuth != null && operationAuth.getAdd() == 1;
    }

    /* renamed from: Gc */
    public final void m60760Gc() {
        Group group = this.f55183u;
        if (group != null) {
            if (group.getStatus_join() == 1 || this.f55183u.getIsCheck() != 1) {
                this.f55157a0.setGroupData(this.f55183u);
                this.f55157a0.setVisibility(0);
            }
        }
    }

    /* renamed from: Gd */
    public void m60761Gd() {
        if (this.f55146W0 == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f55174n1 == null) {
            GroupManager.m53092I(this.f55179s).m53151q0(this.f55179s, this.f55183u.getId(), jCurrentTimeMillis);
            return;
        }
        C14108f0.m54197h().m54207G(this.f55179s, this.f55174n1.getId() + "", this.f55183u.getId(), "uid", jCurrentTimeMillis);
    }

    /* renamed from: Hb */
    public final Topic m60762Hb(Topic mTopic, Attachment attachment) {
        Topic topic = new Topic();
        TopicBody topicBody = new TopicBody();
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        topicBody.setImg_data(mTopic.getContent_imgs());
        topicBody.setText_content("");
        topicBody.setTitle("");
        topicBody.setType(1);
        topicBody.setChoice(mTopic.getChoice());
        topicBody.setCreate_time(mTopic.getCreate_time());
        topicBody.setCreaterFacility(mTopic.getCreaterFacility());
        topicBody.setCreaterName(mTopic.getCreaterName());
        topicBody.setCreaterId(mTopic.getCreaterId());
        topicBody.setId(mTopic.getId());
        topicBody.setIsPraise(mTopic.getIsPraise());
        topicBody.setIsRepost(mTopic.getIsRepost());
        topicBody.setPhoto(mTopic.getPhoto());
        topicBody.setPraise_count(mTopic.getPraise_count());
        topicBody.setReadPersonCount(mTopic.getReadPersonCount());
        topicBody.setShareUrl("");
        topicBody.setReply_count(mTopic.getReply_count());
        topic.setAttachment(arrayList);
        topic.setTopicBody(topicBody);
        topic.setChoice(mTopic.getChoice());
        topic.setContent("");
        topic.setContent_imgs(mTopic.getContent_imgs());
        topic.setCreaterId(mTopic.getCreaterId());
        topic.setCreaterName(mTopic.getCreaterName());
        topic.setCreate_time(mTopic.getCreate_time());
        topic.setId(mTopic.getId());
        topic.setIsPraise(mTopic.getIsPraise());
        topic.setPhoto(mTopic.getPhoto());
        topic.setPraise_count(mTopic.getPraise_count());
        topic.setReply_count(mTopic.getReply_count());
        topic.setTitle("");
        topic.setTop(mTopic.getTop());
        topic.setCreaterFacility(mTopic.getCreaterFacility());
        topic.setIsRepost(mTopic.getIsRepost());
        topic.setType(mTopic.getType());
        topic.setReadPersonCount(mTopic.getReadPersonCount());
        topic.setShareUrl("");
        topic.setGroup(mTopic.getGroup());
        return topic;
    }

    /* renamed from: Ib */
    public final Resource m60763Ib() {
        Resource resource = new Resource();
        resource.setCfid(-1L);
        resource.setOwner(AccountManager.m97946E().m97969F().getUid());
        resource.setCataid("100000017");
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setFolderName(getString(C8207R.string.note_root));
        folderInfo.setUid(AccountManager.m97946E().m97969F().getUid());
        folderInfo.setCfid(-1L);
        resource.setContent(C41243d.m166798a().m107913D(folderInfo));
        return resource;
    }

    /* renamed from: Ic */
    public boolean m60764Ic() {
        Group group = this.f55183u;
        return group != null && group.getDeptId() == 10000;
    }

    /* renamed from: Kb */
    public final void m60766Kb() {
        this.f55151Y.setVisibility(0);
        this.f55185v.destroyLoader(65313);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m87334y3(puid, this.f55183u.getId()));
        this.f55185v.initLoader(65313, bundle, new C15710s1());
    }

    /* renamed from: Kc */
    public final boolean m60767Kc() {
        return this.f55115I.isEmpty() && this.f55145W.isEmpty() && this.f55130P0.isEmpty();
    }

    /* renamed from: Kd */
    public final void m60768Kd() {
        CustomerDialog customerDialog = new CustomerDialog(this.f55179s);
        customerDialog.m24858C("此群聊需要被邀请人同意才能加入,确定发送群聊？");
        customerDialog.m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC15708s()).m24864I(EditorForHtmlFragment.f41743O1, null).show();
    }

    /* renamed from: Lb */
    public void m60769Lb(String messageId, String groupname, ArrayList<String> logos) {
        AttChatGroup attChatGroup = new AttChatGroup();
        attChatGroup.setGroupId(messageId);
        attChatGroup.setListPic(logos);
        attChatGroup.setGroupName(groupname);
        ArrayList arrayList = new ArrayList();
        arrayList.add(m60620Jb(attChatGroup));
        C14167f.m54592c().m54594b(this.f55179s, this.f55183u, AccountManager.m97946E().m97969F(), arrayList, new C15691m0());
    }

    /* renamed from: Mc */
    public boolean m60770Mc() {
        Group group = this.f55183u;
        return group != null && group.getStatus_join() == 1;
    }

    /* renamed from: Md */
    public final void m60771Md() {
        if (this.f55149X0) {
            boolean zIsEmpty = this.f55182t1.isEmpty();
            List<Topic> list = this.f55184u1;
            if (list != null && list.size() > 0) {
                this.f55156Z1.addAll(this.f55184u1);
            }
            List<TopicFolder> list2 = this.f55186v1;
            if (list2 != null && list2.size() > 0) {
                this.f55159a2.addAll(this.f55186v1);
            }
            List<Topic> list3 = this.f55150X1;
            if (list3 != null && list3.size() > 0) {
                this.f55156Z1.addAll(this.f55150X1);
            }
            List<TopicFolder> list4 = this.f55153Y1;
            if (list4 != null && list4.size() > 0) {
                this.f55159a2.addAll(this.f55153Y1);
            }
            this.f55156Z1 = m60598Dd(this.f55156Z1);
            this.f55159a2 = m60602Ed(this.f55159a2);
            if (this.f55156Z1.isEmpty() && this.f55159a2.isEmpty() && zIsEmpty) {
                this.f55100B.setEnabled(false);
                this.f55100B.setText(getString(C8207R.string.comment_done));
                this.f55100B.setTextColor(-6710887);
            } else {
                int size = this.f55156Z1.size() + this.f55159a2.size();
                List<Group> list5 = this.f55182t1;
                if (list5 != null && list5.size() > 0) {
                    size += this.f55182t1.size();
                }
                this.f55100B.setEnabled(true);
                this.f55100B.setText(getString(C8207R.string.comment_done) + "(" + size + ")");
                this.f55100B.setTextColor(-16737793);
            }
            this.f55100B.setVisibility(0);
        }
    }

    /* renamed from: Nb */
    public final void m60772Nb(TopicFolder folder) {
        Iterator<TopicFolder> it = this.f55130P0.iterator();
        while (it.hasNext()) {
            TopicFolder next = it.next();
            if (next.getId() == folder.getId()) {
                next.setUnReadCount(0);
                return;
            }
        }
    }

    /* renamed from: Nc */
    public boolean m60773Nc() {
        return this.f55121L;
    }

    /* renamed from: Ob */
    public final void m60775Ob(String menu, Attachment attachment, final Topic topic) {
        if (C26117w.m106852d(getString(C8207R.string.forward_copy), menu)) {
            C17351f.m67369e(this.f55179s, attachment);
            return;
        }
        if (C26117w.m106852d(getString(C8207R.string.save_to_cloud), menu)) {
            m60614Hd(attachment);
            return;
        }
        if (C26117w.m106852d(getString(C8207R.string.topic_Report), menu)) {
            C17351f.m67385u(this.f55179s, attachment);
            return;
        }
        if (C26117w.m106852d(getString(C8207R.string.grouplist_forward), menu)) {
            m60672Zd(attachment, topic);
            return;
        }
        if (C26117w.m106852d(getString(C8207R.string.grouplist_Delete), menu)) {
            CustomerDialog customerDialog = new CustomerDialog(this.f55179s);
            customerDialog.m24858C(getResources().getString(C8207R.string.common_delete_remind));
            customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC15722x(customerDialog));
            customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC15724y(topic));
            customerDialog.show();
            return;
        }
        if (C26117w.m106852d(getString(C8207R.string.grouplist_Top), menu)) {
            m60808he(topic);
        } else if (C26117w.m106852d(getString(C8207R.string.grouplist_Unpin), menu)) {
            m60814le(topic);
        } else if (C26117w.m106852d(getString(C8207R.string.grouplist_Move), menu)) {
            m60675ad(topic);
        }
    }

    /* renamed from: Qd */
    public final void m60778Qd() {
        if (this.f55183u.getGroupAuth() == null) {
            this.f55183u.setGroupAuth(new GroupAuth());
        }
        if (this.f55183u.getDeptId() < 9000) {
            C20740h.m82046l().m82053g(getActivity(), this.f55183u);
        }
        this.f55187w = true;
        this.f55113H.m60533C(this.f55183u);
        TopicFolder topicFolder = this.f55146W0;
        if (topicFolder == null) {
            m60786Ud(this.f55183u.getName());
        } else {
            this.f55098A.setText(topicFolder.getName());
        }
        m60789Vd();
        m60779Rd();
        m60788Vc(false);
    }

    /* renamed from: Rd */
    public final void m60779Rd() {
        if (this.f55183u.getShowPic() != 1) {
            this.f55139T1.setVisibility(8);
            return;
        }
        List<String> introduceImgList = this.f55183u.getIntroduceImgList();
        if (introduceImgList == null || introduceImgList.isEmpty()) {
            this.f55139T1.setVisibility(8);
            return;
        }
        int width = C6515e.m23596a(getActivity()).getWidth();
        int i11 = (width * 25) / 72;
        String strM98171b = ImageUrlBuilder.m98169l(introduceImgList.get(0)).m98180k(width).m98174e(i11).m98171b();
        C26119y.m106940p(getActivity(), strM98171b, this.f55141U1);
        ViewGroup.LayoutParams layoutParams = this.f55141U1.getLayoutParams();
        layoutParams.height = i11;
        this.f55141U1.setLayoutParams(layoutParams);
        this.f55141U1.setOnClickListener(new ViewOnClickListenerC15712t0(strM98171b));
        if (this.f55183u.getGroupAuth().getModifyShowPic() == 1) {
            this.f55141U1.setOnLongClickListener(new ViewOnLongClickListenerC15715u0(strM98171b));
        }
        this.f55139T1.setVisibility(0);
    }

    /* renamed from: Sd */
    public final void m60781Sd(Topic item) {
        Iterator<Topic> it = this.f55115I.iterator();
        while (it.hasNext()) {
            Topic next = it.next();
            if (next.getId() == item.getId()) {
                next.setAlreadlyRead(0);
                return;
            }
        }
    }

    /* renamed from: Td */
    public final void m60783Td(final String title, final boolean isSingleLine) {
        this.f55098A.setMaxLines(2);
        this.f55098A.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC15711t(isSingleLine, title));
    }

    /* renamed from: Uc */
    public void m60785Uc(String kw2) {
        this.f55127O = kw2;
        this.f55119K = true;
        if (this.f55118J1) {
            this.f55151Y.setVisibility(0);
        }
        this.f55118J1 = false;
        m60671Zc();
        if (this.f55132Q == 1) {
            this.f55111G.setSelection(0);
        }
    }

    /* renamed from: Vc */
    public final void m60788Vc(boolean showLoading) {
        try {
            if (C26117w.m106865q(this.f55183u.getId()) || Integer.parseInt(this.f55183u.getId()) <= 0) {
                C6518a.m23606k(this.f55179s, "小组不存在").m23623s();
                if (C0112b.m563d()) {
                    C6335d.m22919d().mo22905d("TopicSubListFragment", "Group ID:" + this.f55183u.getId());
                    return;
                }
                return;
            }
            this.f55117J.setVisibility(8);
            this.f55123M.setVisibility(8);
            if (showLoading) {
                this.f55151Y.setVisibility(0);
            }
            C6515e.m23596a(this.f55179s).getWidth();
            C6514d.m23592a(this.f55179s, 36.0f);
            int i11 = this.f55132Q;
            if (i11 == 1 || i11 == 11 || i11 == 12 || !(this.f55115I.isEmpty() || this.f55119K)) {
                m60671Zc();
            } else if (this.f55149X0) {
                m60671Zc();
            } else {
                m60792Yc();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            C6518a.m23606k(this.f55179s, "小组不存在").m23623s();
            if (C0112b.m563d()) {
                C6335d.m22919d().mo22905d("TopicSubListFragment", "Group ID:" + this.f55183u.getId());
            }
        }
    }

    /* renamed from: Vd */
    public final void m60789Vd() {
        if (this.f55149X0) {
            return;
        }
        m60627Ld();
        m60774Nd();
    }

    /* renamed from: Yb */
    public final void m60791Yb() {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(47);
        sourceData.setGroup(this.f55183u);
        sourceData.setTopicFolder(this.f55146W0);
        C13449m.m51823M(this.f55179s, sourceData);
    }

    /* renamed from: Yc */
    public void m60792Yc() {
        String strM87343yc;
        if (C26117w.m106867s(this.f55183u.getId()) || getActivity() == null) {
            return;
        }
        getLoaderManager().destroyLoader(2);
        this.f55117J.setVisibility(8);
        int width = (int) ((C6515e.m23596a(getActivity()).getWidth() - C6514d.m23592a(getActivity(), 36.0f)) / 2.0f);
        Bundle bundle = new Bundle();
        TopicFolder topicFolder = this.f55146W0;
        int id2 = topicFolder == null ? 0 : topicFolder.getId();
        String strM56036i = C14531c.m56036i(this.f55171k1, 1);
        Group group = this.f55183u;
        if (group != null && group.getGroupAuth() != null && this.f55183u.getGroupAuth().getAddMem() == 1 && this.f55183u.getGroupAuth().getAddManager() == 0) {
            strM56036i = C14531c.m56034g(this.f55171k1, this.f55172l1);
        }
        String str = strM56036i;
        if (this.f55132Q == 10) {
            strM87343yc = C21883s.m86741Ja(this.f55183u.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), width, 0, this.f55146W0.getFolder_uuid(), str);
        } else {
            TopicFolder topicFolder2 = this.f55146W0;
            strM87343yc = C21883s.m87343yc(this.f55183u.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), "", width, 0, id2, str, (topicFolder2 == null || TextUtils.isEmpty(topicFolder2.getFolder_uuid())) ? "" : this.f55146W0.getFolder_uuid());
        }
        bundle.putString("apiUrl", strM87343yc);
        getLoaderManager().initLoader(2, bundle, new C15710s1());
    }

    /* renamed from: Yd */
    public final void m60793Yd() {
        if (this.f55183u == null) {
            return;
        }
        if (!m60770Mc() || !m60757Db()) {
            this.f55125N.setText(getString(C8207R.string.topiclist_nothing_message));
            return;
        }
        String string = getString(C8207R.string.topiclist_nothing);
        String string2 = getString(C8207R.string.topiclist_nothing_wirte);
        int iIndexOf = string.indexOf(string2);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new C15654a(), iIndexOf, string2.length() + iIndexOf, 33);
        this.f55125N.setText(spannableString);
        this.f55125N.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: Zb */
    public final Topic m60794Zb(Topic topic) {
        Iterator<Topic> it = this.f55134R.iterator();
        while (it.hasNext()) {
            Topic next = it.next();
            if (next != null && topic != null && next.getId() == topic.getId()) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: ac */
    public ArrayList<Topic> m60795ac() {
        return this.f55134R;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* renamed from: ae */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m60796ae(View view, final Topic topic, final Attachment attachment) {
        boolean z11;
        OperationAuth operationAuth;
        OperationAuth operationAuth2;
        if (topic == null || attachment == null) {
            return;
        }
        boolean z12 = false;
        boolean z13 = this.f55140U.getTopSet() == 1;
        boolean z14 = this.f55140U.getAddTopicToFolder() == 1;
        if (this.f55146W0 == null) {
            String str = AccountManager.m97946E().m97969F().getUid() + "";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(topic.getCreaterId());
            sb2.append("");
            z11 = str.equals(sb2.toString()) || ((operationAuth = this.f55140U) != null && operationAuth.getDelete() == 1) || ((operationAuth2 = this.f55140U) != null && operationAuth2.getDelTopicFromFolder() == 1);
        }
        boolean zM60776Pc = m60776Pc(topic, attachment);
        C14173g c14173g = new C14173g();
        int attachmentType = attachment.getAttachmentType();
        if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), topic.getCreaterId() + "") && C17351f.m67366b(attachment)) {
            z12 = true;
        }
        if (zM60776Pc) {
            if (topic.getTop() == 1) {
                if (z11 && z14 && z13) {
                    if (attachmentType == 19) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_Unpin), getString(C8207R.string.grouplist_Move), getString(C8207R.string.grouplist_Delete)}, 32);
                    } else if (!m60660Wb(attachmentType)) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Unpin), getString(C8207R.string.grouplist_Move), getString(C8207R.string.grouplist_Delete)}, 32);
                    } else if (z12) {
                        if (C39327a.f143039q) {
                            c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Unpin), getString(C8207R.string.grouplist_Move), getString(C8207R.string.grouplist_Delete), getString(C8207R.string.topic_Report)}, 32);
                        } else {
                            c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Unpin), getString(C8207R.string.grouplist_Move), getString(C8207R.string.grouplist_Delete), getString(C8207R.string.topic_Report)}, 32);
                        }
                    } else if (C39327a.f143039q) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Unpin), getString(C8207R.string.grouplist_Move), getString(C8207R.string.grouplist_Delete)}, 32);
                    } else {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Unpin), getString(C8207R.string.grouplist_Move), getString(C8207R.string.grouplist_Delete)}, 32);
                    }
                } else if (z11) {
                    if (attachmentType == 19) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_Delete)}, 32);
                    } else if (!m60660Wb(attachmentType)) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Delete)}, 32);
                    } else if (z12) {
                        if (C39327a.f143039q) {
                            c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Delete), getString(C8207R.string.topic_Report)}, 32);
                        } else {
                            c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Delete), getString(C8207R.string.topic_Report)}, 32);
                        }
                    } else if (C39327a.f143039q) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Delete)}, 32);
                    } else {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Delete)}, 32);
                    }
                } else if (attachmentType != 19) {
                    if (!m60660Wb(attachmentType)) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward)}, 32);
                    } else if (!z12) {
                        boolean z15 = C39327a.f143039q;
                        if (z15 || z15) {
                            c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward)}, 32);
                        } else {
                            c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward)}, 32);
                        }
                    } else if (C39327a.f143039q) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.topic_Report)}, 32);
                    } else {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward), getString(C8207R.string.topic_Report)}, 32);
                    }
                }
            } else if (topic.getTop() == 0) {
                if (z13 && z11 && z14) {
                    if (attachmentType == 19) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_Top), getString(C8207R.string.grouplist_Move), getString(C8207R.string.grouplist_Delete)}, 32);
                    } else if (!m60660Wb(attachmentType)) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Top), getString(C8207R.string.grouplist_Move), getString(C8207R.string.grouplist_Delete)}, 32);
                    } else if (z12) {
                        if (C39327a.f143039q) {
                            c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Top), getString(C8207R.string.grouplist_Move), getString(C8207R.string.grouplist_Delete), getString(C8207R.string.topic_Report)}, 32);
                        } else {
                            c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Top), getString(C8207R.string.grouplist_Move), getString(C8207R.string.grouplist_Delete), getString(C8207R.string.topic_Report)}, 32);
                        }
                    } else if (C39327a.f143039q) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Top), getString(C8207R.string.grouplist_Move), getString(C8207R.string.grouplist_Delete)}, 32);
                    } else {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Top), getString(C8207R.string.grouplist_Move), getString(C8207R.string.grouplist_Delete)}, 32);
                    }
                } else if (z11) {
                    if (attachmentType == 19) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_Delete)}, 32);
                    } else if (!m60660Wb(attachmentType)) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Delete)}, 32);
                    } else if (z12) {
                        if (C39327a.f143039q) {
                            c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Delete), getString(C8207R.string.topic_Report)}, 32);
                        } else {
                            c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Delete), getString(C8207R.string.topic_Report)}, 32);
                        }
                    } else if (C39327a.f143039q) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Delete)}, 32);
                    } else {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward), getString(C8207R.string.grouplist_Delete)}, 32);
                    }
                } else if (attachmentType != 19 && !m60635Oc(attachment)) {
                    if (!m60660Wb(attachmentType)) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.forward_copy), getString(C8207R.string.grouplist_forward)}, 32);
                    } else if (z12) {
                        if (C39327a.f143039q) {
                            c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.forward_copy), getString(C8207R.string.grouplist_forward), getString(C8207R.string.topic_Report)}, 32);
                        } else {
                            c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.forward_copy), getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward), getString(C8207R.string.topic_Report)}, 32);
                        }
                    } else if (C39327a.f143039q) {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.forward_copy), getString(C8207R.string.grouplist_forward)}, 32);
                    } else {
                        c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.forward_copy), getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward)}, 32);
                    }
                }
            }
        } else if (attachmentType != 19 && !m60635Oc(attachment)) {
            if (!m60660Wb(attachmentType)) {
                c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.forward_copy), getString(C8207R.string.grouplist_forward)}, 32);
            } else if (z12) {
                if (C39327a.f143039q) {
                    c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.forward_copy), getString(C8207R.string.grouplist_forward), getString(C8207R.string.topic_Report)}, 32);
                } else {
                    c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.forward_copy), getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward), getString(C8207R.string.topic_Report)}, 32);
                }
            } else if (C39327a.f143039q) {
                c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.forward_copy), getString(C8207R.string.grouplist_forward)}, 32);
            } else {
                c14173g.m54630b(this.f55179s, view, new String[]{getString(C8207R.string.forward_copy), getString(C8207R.string.save_to_cloud), getString(C8207R.string.grouplist_forward)}, 32);
            }
        }
        c14173g.m54631c(new C15714u(attachment, topic));
    }

    /* renamed from: bc */
    public ArrayList<Topic> m60797bc() {
        return this.f55136S;
    }

    /* renamed from: be */
    public final void m60799be(final TopicFolder folder, String msg) {
        if (folder == null) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.setTitle(C25727R.string.prompt);
        customerDialog.m24858C(msg);
        customerDialog.m24869N(getString(C8207R.string.pcenter_contents_button_hint2), new DialogInterfaceOnClickListenerC15662c1(folder)).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
        C6778g.m24682d().m24683a(customerDialog);
    }

    /* renamed from: cc */
    public Group m60800cc() {
        return this.f55183u;
    }

    /* renamed from: dc */
    public final void m60801dc() {
        this.f55151Y.setVisibility(0);
        this.f55185v.destroyLoader(65314);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m87307w6(this.f55179s, "", 10, "", "circleId" + this.f55183u.getId(), 30, 1, 20));
        this.f55185v.initLoader(65314, bundle, new C15710s1());
    }

    /* renamed from: dd */
    public final void m60802dd(Topic topic) {
        if (topic == null) {
            return;
        }
        this.f55183u.setTopic_Count(r0.getTopic_Count() - 1);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 >= this.f55145W.size()) {
                break;
            }
            if (this.f55145W.get(i12).getId() == topic.getId()) {
                this.f55145W.remove(i12);
                break;
            }
            i12++;
        }
        while (true) {
            if (i11 >= this.f55115I.size()) {
                break;
            }
            Topic topic2 = this.f55115I.get(i11);
            if (topic2.getId() == topic.getId()) {
                this.f55115I.remove(i11);
                this.f55136S.add(topic2);
                break;
            }
            i11++;
        }
        this.f55113H.notifyDataSetChanged();
        m60605Fb();
    }

    /* renamed from: de */
    public void m60803de(final Topic topic, final int fromReply) {
        CustomerDialog customerDialog = new CustomerDialog(this.f55179s);
        customerDialog.m24858C(getString(C8207R.string.topic_many_pics_dialog_message));
        customerDialog.m24869N(getString(C8207R.string.topic_many_pics_dialog_sure), new DialogInterfaceOnClickListenerC15675h(fromReply, topic)).m24864I(getString(C8207R.string.topic_many_pics_dialog_cancle), null);
        customerDialog.show();
    }

    /* renamed from: ec */
    public final void m60804ec() {
        if (this.f55146W0 == null) {
            this.f55167g1 = GroupManager.m53092I(this.f55179s).m53115J(this.f55179s, AccountManager.m97946E().m97969F().getUid(), this.f55183u.getId());
        } else {
            Bundle bundle = this.f55181t;
            if (bundle != null) {
                this.f55167g1 = bundle.getLong("groupUndateTime");
                long jM54213j = C14108f0.m54197h().m54213j(this.f55179s, this.f55146W0.getId() + "", AccountManager.m97946E().m97969F().getUid());
                if (jM54213j > this.f55167g1) {
                    this.f55167g1 = jM54213j;
                }
            }
        }
        if (this.f55167g1 == 0) {
            this.f55167g1 = System.currentTimeMillis();
        }
    }

    /* renamed from: fe */
    public final int m60805fe() {
        int orders = this.f55122L1.getOrders();
        if (orders == 1) {
            return 3;
        }
        if (orders == 3) {
            return 1;
        }
        return orders;
    }

    @TargetApi(17)
    /* renamed from: hc */
    public final int m60807hc() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f55179s.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i11 = displayMetrics.heightPixels;
        this.f55179s.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        int i12 = displayMetrics.heightPixels;
        if (i12 > i11) {
            return i12 - i11;
        }
        return 0;
    }

    /* renamed from: he */
    public final void m60808he(Topic topic) {
        this.f55151Y.setVisibility(0);
        this.f55185v.destroyLoader(7);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87088hc(topic.getUuid(), topic.getId()));
        this.f55185v.initLoader(7, bundle, new C15707r1(topic));
    }

    /* renamed from: kc */
    public List<String> m60811kc() {
        return this.f55148X;
    }

    /* renamed from: kd */
    public final void m60812kd(Topic topic, boolean needShowDialogFlag) {
        TopicArgsBean topicArgsBean = new TopicArgsBean(this.f55183u, topic, 9);
        topicArgsBean.setCourseGroupClassItem(this.f55171k1);
        topicArgsBean.setFolderlist(this.f55143V0);
        topicArgsBean.setFolder(this.f55146W0);
        C14108f0.m54197h().m54217p(this.f55179s, topicArgsBean);
        Bundle bundle = new Bundle();
        bundle.putAll(getArguments());
        C12265d.m47318b().m47322e("topic", topic);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f55183u);
        TopicFolder topicFolder = this.f55146W0;
        if (topicFolder != null) {
            bundle.putParcelable("folder", topicFolder);
        }
        bundle.putParcelable("courseGroupClassInfo", this.f55171k1);
        bundle.putParcelableArrayList("folderlist", this.f55143V0);
        Intent intent = new Intent(this.f55179s, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, f55082p2);
        if (topic.getTop() == 1) {
            m60639Pb(topic);
        } else {
            topic.setAlreadlyRead(0);
        }
        m60595Cb(3);
    }

    /* renamed from: le */
    public final void m60814le(Topic topic) {
        this.f55151Y.setVisibility(0);
        this.f55185v.destroyLoader(7);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86713Hc(topic.getUuid(), topic.getId()));
        this.f55185v.initLoader(8, bundle, new C15716u1(topic));
    }

    /* renamed from: nd */
    public final void m60815nd(boolean showRightBtn) {
        Intent intent = new Intent(this.f55179s, (Class<?>) ContainerFragmentActivity.class);
        intent.putExtra("class", NoticeListFragment.class.getName());
        Bundle bundle = new Bundle();
        String str = "circleId" + this.f55183u.getId();
        bundle.putString("tag", str);
        bundle.putBoolean("showRightBtn", showRightBtn);
        intent.putExtra("data", bundle);
        if (showRightBtn) {
            Bundle bundle2 = new Bundle();
            SelPersonInfo selPersonInfo = new SelPersonInfo();
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f55183u);
            selPersonInfo.list_group.addAll(arrayList);
            bundle2.putParcelable(C33665n.f128666z, selPersonInfo);
            bundle2.putBoolean("canChangeReceiver", false);
            bundle2.putString("tag", str);
            intent.putExtra("extraArgs", bundle2);
        }
        this.f55179s.startActivity(intent);
    }

    /* renamed from: oe */
    public final void m60816oe(int msgId, int id2) {
        this.f55185v.destroyLoader(65452);
        String strM87198p2 = C21883s.m87198p2(getActivity(), msgId + "", id2 + "");
        Bundle bundle = new Bundle();
        bundle.putString("url", strM87198p2);
        this.f55185v.initLoader(65452, bundle, new C15704q1(this, null));
    }

    /* renamed from: pc */
    public final void m60817pc() {
        Intent intent = new Intent(this.f55179s, (Class<?>) GroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f55183u);
        bundle.putInt("intent_from", GroupMemberFragment.f51904N);
        intent.putExtra("args", bundle);
        this.f55179s.startActivity(intent);
    }

    /* renamed from: qe */
    public final void m60821qe() {
        Intent intent = new Intent(this.f55179s, (Class<?>) GroupInfoActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f55183u);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65026);
    }

    /* renamed from: rc */
    public final void m60822rc(boolean isSendTag) {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f55183u);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(this.f55179s, (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra(C33665n.f128666z, selPersonInfo);
        intent.putExtra("canChangeReceiver", false);
        if (isSendTag) {
            intent.putExtra("tag", "circleId" + this.f55183u.getId());
        }
        startActivityForResult(intent, 65298);
    }

    /* renamed from: tc */
    public final void m60825tc(Result result) {
        this.f55151Y.setVisibility(8);
        if (result.getStatus() != 1) {
            C6518a.m23606k(this.f55179s, result.getMessage()).m23623s();
            return;
        }
        GroupAnnouncement groupAnnouncement = (GroupAnnouncement) result.getData();
        if (groupAnnouncement != null) {
            this.f55183u.setAnnouncement(groupAnnouncement);
            m60818pd(groupAnnouncement.getAnnouncementUrl());
        }
    }

    /* renamed from: td */
    public final void m60826td(Result result) {
        DataParser.parseResultStatus(this.f55179s, result);
    }

    /* renamed from: vc */
    public final void m60829vc(Result result) {
        this.f55151Y.setVisibility(8);
        if (C26117w.m106865q(result.getRawData())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            if (jSONObject.getInt("result") == 1) {
                if (jSONObject.getJSONObject("data").getInt("allCount") > 0) {
                    m60815nd(true);
                } else {
                    m60822rc(true);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0194  */
    /* renamed from: yd */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m60836yd(View itemView, View viewCover, final Topic topic) {
        View viewFindViewById;
        boolean z11;
        OperationAuth operationAuth;
        OperationAuth operationAuth2;
        if (this.f55149X0 || this.f55140U == null) {
            return;
        }
        viewCover.setVisibility(0);
        View view = null;
        View viewInflate = LayoutInflater.from(this.f55179s).inflate(C8207R.layout.pw_toolbar_1_group, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        this.f55178r1 = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent)));
        this.f55178r1.setOutsideTouchable(true);
        this.f55178r1.setOnDismissListener(new C15661c0(viewCover));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(getString(C8207R.string.forward_copy));
        button.setOnClickListener(new ViewOnClickListenerC15664d0(topic));
        boolean z12 = this.f55140U.getTopSet() == 1;
        if (z12) {
            View viewInflate2 = LayoutInflater.from(this.f55179s).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            viewInflate2.findViewById(C8207R.id.show_divler);
            Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate2);
            if (topic.getTop() == 1) {
                button2.setText(getString(C8207R.string.pcenter_replyme_Unpin));
            } else {
                button2.setText(getString(C8207R.string.pcenter_replyme_Top));
            }
            button2.setOnClickListener(new ViewOnClickListenerC15667e0(topic));
        }
        boolean z13 = this.f55140U.getAddTopicToFolder() == 1 && !topic.isActiveTopic();
        if (z13) {
            View viewInflate3 = LayoutInflater.from(this.f55179s).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            viewFindViewById = viewInflate3.findViewById(C8207R.id.show_divler);
            Button button3 = (Button) viewInflate3.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate3);
            button3.setText(getString(C8207R.string.topiclist_code_Move));
            button3.setOnClickListener(new ViewOnClickListenerC15670f0(topic));
        } else {
            viewFindViewById = null;
        }
        if (this.f55140U.getAddTopicToFolder() == 1 && !topic.isActiveTopic()) {
            View viewInflate4 = LayoutInflater.from(this.f55179s).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button4 = (Button) viewInflate4.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate4);
            if (topic.getChoice() == 1) {
                button4.setText(getString(C8207R.string.topiclist_code_Dimmed));
            } else {
                button4.setText(getString(C8207R.string.topiclist_code_Highlight));
            }
            button4.setOnClickListener(new ViewOnClickListenerC15679i0(topic));
        }
        if (!this.f55165e1) {
            String str = AccountManager.m97946E().m97969F().getUid() + "";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(topic.getCreaterId());
            sb2.append("");
            z11 = str.equals(sb2.toString()) || ((operationAuth = this.f55140U) != null && operationAuth.getDelete() == 1) || ((operationAuth2 = this.f55140U) != null && operationAuth2.getDelTopicFromFolder() == 1);
        }
        if (z11) {
            View viewInflate5 = LayoutInflater.from(this.f55179s).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            View viewFindViewById2 = viewInflate5.findViewById(C8207R.id.show_divler);
            Button button5 = (Button) viewInflate5.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate5);
            button5.setText(getString(C8207R.string.topiclist_code_Delete));
            button5.setOnClickListener(new ViewOnClickListenerC15682j0(topic));
            view = viewFindViewById2;
        }
        if (!z12 && !z13 && !z11) {
            viewCover.setVisibility(8);
            return;
        }
        int i11 = z12 ? 256 : 0;
        if (z13) {
            i11 |= 16;
        }
        if (z11) {
            i11 |= 1;
        }
        if (i11 == 0) {
            return;
        }
        if ((i11 | 17) == 17 && viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if ((i11 | 1) == 1 && view != null) {
            view.setVisibility(8);
        }
        PopupWindow popupWindow2 = this.f55178r1;
        C39620a.m160855c(popupWindow2, itemView, popupWindow2.getContentView().findViewById(C8207R.id.rlContent));
    }

    /* renamed from: zb */
    public final void m60837zb(Topic topic) {
        this.f55151Y.setVisibility(0);
        this.f55185v.destroyLoader(9);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87285v(topic.getUuid(), AccountManager.m97946E().m97969F().getPuid(), this.f55183u.getBbsid()));
        this.f55185v.initLoader(9, bundle, new C15677h1(topic));
    }

    /* renamed from: Fc */
    private void m60606Fc() {
        Resources resources = getActivity().getResources();
        f55045S2 = resources.getString(C8207R.string.pcenter_notes_group_topic_groupchat);
        f55046T2 = resources.getString(C8207R.string.pcenter_notes_group_topic_sendNotice);
        f55048V2 = resources.getString(C8207R.string.pcenter_notes_group_topic_groupsetting);
        f55050X2 = resources.getString(C8207R.string.pcenter_notes_group_topic_groupinfo);
        f55049W2 = resources.getString(C8207R.string.pcenter_notes_group_topic_setting);
        f55051Y2 = resources.getString(C8207R.string.pcenter_notes_group_topic_createFolder);
        f55055b3 = resources.getString(C8207R.string.pcenter_notes_group_topic_forward);
        f55057c3 = resources.getString(C8207R.string.pcenter_notes_group_topic_forward);
        f55073k3 = resources.getString(C8207R.string.menu_group_topic_sort);
    }

    /* renamed from: Hd */
    private void m60614Hd(final Attachment attachment) {
        C10365p.m39541a(getContext(), new C15720w(attachment));
    }

    /* renamed from: Ld */
    private void m60627Ld() {
        C6335d.m22919d().m23008u().mo22909i("TopicSubListFragment", "setBtnRight...");
        if (this.f55103C0) {
            this.f55100B.setVisibility(8);
            return;
        }
        if (m60770Mc()) {
            if (m60626Lc(this.f55183u)) {
                List<String> listM60690fc = m60690fc();
                if (listM60690fc.size() == 1 && C26117w.m106852d(listM60690fc.get(0), f55057c3)) {
                    this.f55100B.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_shared, 0, 0, 0);
                    this.f55100B.setOnClickListener(new ViewOnClickListenerC15657b());
                    this.f55100B.setVisibility(0);
                    return;
                } else {
                    this.f55100B.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
                    this.f55100B.setOnClickListener(new ViewOnClickListenerC15660c());
                    if (!listM60690fc.isEmpty()) {
                        this.f55100B.setVisibility(0);
                        return;
                    } else {
                        this.f55100B.setVisibility(8);
                        return;
                    }
                }
            }
            if (!m60765Jc(this.f55183u) && !m60767Kc()) {
                List<String> listM60690fc2 = m60690fc();
                this.f55100B.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
                this.f55100B.setOnClickListener(new ViewOnClickListenerC15663d());
                if (!listM60690fc2.isEmpty()) {
                    this.f55100B.setVisibility(0);
                    return;
                } else {
                    this.f55100B.setVisibility(8);
                    return;
                }
            }
            this.f55100B.setVisibility(8);
            return;
        }
        if (m60767Kc()) {
            this.f55100B.setVisibility(8);
            return;
        }
        this.f55100B.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_shared, 0, 0, 0);
        this.f55100B.setOnClickListener(new ViewOnClickListenerC15666e());
        this.f55100B.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Mb */
    public void m60630Mb() {
        C14123t.a aVarM54272d = C14123t.m54263b().m54272d();
        ArrayList arrayList = new ArrayList();
        Group group = this.f55183u;
        if (group != null) {
            arrayList.add(group);
            this.f55194z1.m29014c(this.f55183u);
        }
        if (aVarM54272d != null) {
            this.f55156Z1 = m60598Dd(this.f55156Z1);
            this.f55159a2 = m60602Ed(this.f55159a2);
            List<Topic> list = this.f55156Z1;
            if (list != null && list.size() > 0) {
                Collections.reverse(this.f55156Z1);
            }
            List<Group> list2 = this.f55182t1;
            if (list2 != null && list2.size() > 0) {
                aVarM54272d.mo34963b(this.f55182t1, this.f55156Z1, this.f55159a2, arrayList);
            } else {
                aVarM54272d.mo34963b(null, this.f55156Z1, this.f55159a2, arrayList);
            }
        }
        getActivity().setResult(-1);
        getActivity().finish();
    }

    /* renamed from: Oc */
    private boolean m60635Oc(Attachment attachment) {
        AttChatCourse att_chat_course;
        if (attachment.getAttachmentType() == 15 && (att_chat_course = attachment.getAtt_chat_course()) != null && att_chat_course.getType() == 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rb */
    public void m60646Rb(TopicFolder folder, int type) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        this.f55185v.destroyLoader(6);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86876T3(this.f55183u.getId(), this.f55183u.getBbsid(), folder.getId() + "", folder.getFolder_uuid(), type));
        this.f55185v.initLoader(6, bundle, new C15710s1(folder));
        C14152n.m54511k(this.f55179s, uid).m54520r(folder.getId() + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xb */
    public void m60665Xb(boolean isCreate, TopicFolder folder) {
        C6335d.m22919d().m23008u().mo22909i("TopicSubListFragment", "folderCreateAndUpdate..." + isCreate);
        Intent intent = new Intent(this.f55179s, (Class<?>) TopicCreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCreate", isCreate);
        bundle.putInt("from", 61217);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f55183u);
        int id2 = 0;
        bundle.putBoolean("isResFolder", false);
        bundle.putParcelable("courseGroupClassInfo", this.f55171k1);
        if (!isCreate) {
            bundle.putParcelable("folder", folder);
            intent.putExtras(bundle);
            startActivityForResult(intent, 65448);
        } else {
            TopicFolder topicFolder = this.f55146W0;
            if (topicFolder != null) {
                id2 = topicFolder.getId();
            }
            bundle.putInt("rootFolderId", id2);
            intent.putExtras(bundle);
            startActivityForResult(intent, 65447);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gd */
    public void m60695gd(Topic topic) {
        Group group;
        if (topic.getGroup() == null && (group = this.f55183u) != null) {
            topic.setGroup(group);
        }
        if (topic.getGroup() == null) {
            return;
        }
        C35164d.m139659i(0);
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51853n(topic));
        C13449m.m51830T(getActivity(), sourceData, 300);
    }

    /* renamed from: ic */
    private void m60701ic(Topic pTopic, String topic_id, String uuid, String bbsid) {
        if (C26117w.m106867s(topic_id)) {
            return;
        }
        this.f55185v.destroyLoader(19);
        String strM86923W8 = C21883s.m86923W8(uuid, topic_id, 200, bbsid);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86923W8);
        this.f55185v.initLoader(19, bundle, new C15719v1(pTopic, topic_id));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: id */
    public void m60702id(int vagueType) {
        C6335d.m22919d().m23008u().mo22909i("TopicSubListFragment", "openBatchEdit = " + vagueType);
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", this.f55146W0);
        bundle.putParcelable("group", this.f55183u);
        bundle.putParcelable("courseGroupClassInfo", this.f55171k1);
        if (vagueType == 1) {
            bundle.putString("batchEditTitle", f55052Z2);
            bundle.putInt(BatchEditTopicFolderActivity.f49156Z, 1);
        } else {
            bundle.putString("batchEditTitle", f55053a3);
            bundle.putInt(BatchEditTopicFolderActivity.f49156Z, 2);
        }
        C12265d.m47318b().m47322e("topicList", this.f55115I);
        BatchEditTopicFolderActivity.m55035B6(getActivity(), bundle);
    }

    /* renamed from: me */
    private void m60718me(Uri uri) {
        UriFile.factory().mo22841d().mo22828a(getContext(), uri).observe(this, new C15718v0());
        this.f55099A1.m61683c().observe(this, new C15721w0());
    }

    /* renamed from: od */
    private void m60726od() {
        C6335d.m22919d().m23008u().mo22909i("TopicSubListFragment", "openGroupProfileEditor...");
        Intent intent = new Intent(this.f55179s, (Class<?>) GroupProfileEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f55183u);
        intent.putExtras(bundle);
        startActivityForResult(intent, f55027A2);
    }

    /* renamed from: pe */
    private void m60729pe() {
        C6335d.m22919d().m23008u().mo22909i("TopicSubListFragment", "viewGroupProfile...");
        Intent intent = new Intent(this.f55179s, (Class<?>) GroupInfoActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f55183u);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65026);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xd */
    public void m60747xd() {
        List<String> listM60690fc = m60690fc();
        C2978c c2978c = new C2978c();
        c2978c.m4399d(this.f55179s, listM60690fc, this.f55122L1);
        c2978c.m4409n(this.f55100B, 8388693, (int) C6514d.m23592a(this.f55179s, 8.0f), 0);
        c2978c.m4405j(new C15690m(c2978c));
    }

    /* renamed from: Bd */
    public final void m60754Bd(TopicFolder folder, boolean isRootFolder) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (uid != null && folder != null) {
            if (isRootFolder) {
                C14108f0.m54197h().m54207G(this.f55179s, folder.getId() + "", this.f55183u.getId(), uid, folder.getUpdateTime());
                return;
            }
            C14108f0.m54197h().m54207G(this.f55179s, folder.getId() + "", this.f55183u.getId(), uid, System.currentTimeMillis());
        }
    }

    /* renamed from: Dc */
    public final void m60758Dc() {
        m60653Tc();
    }

    /* renamed from: Eb */
    public final void m60759Eb(String strjson) {
        int i11;
        C6335d.m22919d().m23008u().mo22905d("TopicSubListFragment", "chcheTopicLIstInfo = " + strjson);
        this.f55169i1.setVisibility(8);
        Result result = (Result) C41243d.m166798a().m107936s(strjson, new C15706r0().m2969g());
        if (result != null) {
            TopicOffsetData2 topicOffsetData2 = (TopicOffsetData2) result.getData();
            List<String> segWords = topicOffsetData2.getSegWords();
            this.f55148X.clear();
            if (segWords != null) {
                this.f55148X.addAll(segWords);
            }
            this.f55140U = topicOffsetData2.getUserAuth().getOperationAuth();
            this.f55176p1 = topicOffsetData2.getUserAuth();
            List<Topic> list = topicOffsetData2.getList();
            if (list != null) {
                for (Topic topic : list) {
                    topic.setGroup(this.f55183u);
                    topic.addDataTrackToAttachemt();
                }
            }
            this.f55183u.setTopic_Count(topicOffsetData2.getAllCount());
            int lastPage = topicOffsetData2.getLastPage();
            if (!this.f55119K && !C26117w.m106867s(this.f55175o1)) {
                if (list != null) {
                    this.f55115I.addAll(list);
                }
            } else {
                ArrayList<Topic> arrayList = this.f55115I;
                if (arrayList != null && arrayList.size() > 0) {
                    this.f55115I.clear();
                }
                if (list != null) {
                    this.f55115I.addAll(list);
                }
            }
            this.f55175o1 = topicOffsetData2.getLastValue();
            List<TopicFolder> folder_list = topicOffsetData2.getFolder_list();
            if (this.f55132Q == 1) {
                ArrayList<TopicFolder> arrayList2 = this.f55143V0;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    this.f55143V0.clear();
                }
                if (folder_list != null) {
                    this.f55143V0.addAll(folder_list);
                }
            } else {
                ArrayList<TopicFolder> arrayList3 = this.f55130P0;
                if (arrayList3 != null && arrayList3.size() > 0) {
                    this.f55130P0.clear();
                }
                if (folder_list != null && (i11 = this.f55132Q) != 12 && i11 != 11) {
                    this.f55130P0.addAll(folder_list);
                }
            }
            if (lastPage == 1) {
                if (this.f55115I.isEmpty()) {
                    this.f55109F.setLoadEnable(false);
                } else {
                    this.f55109F.setLoadEnable(true);
                    this.f55109F.m61888f();
                }
            } else if (list.isEmpty()) {
                this.f55109F.m61893k();
            } else {
                this.f55109F.setLoadEnable(true);
                this.f55109F.m61890h();
            }
            this.f55113H.notifyDataSetChanged();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f55123M.setVisibility(0);
            if (this.f55146W0 == null) {
                GroupManager.m53092I(this.f55179s).m53151q0(this.f55179s, this.f55183u.getId(), jCurrentTimeMillis);
            } else {
                C14108f0.m54197h().m54207G(this.f55179s, this.f55146W0.getId() + "", this.f55183u.getId(), "uid", jCurrentTimeMillis);
            }
            GroupManager.m53092I(getActivity()).m53154s(this.f55183u.getId());
            m60587Ab(list);
            m60661Wc();
            m60605Fb();
            m60789Vd();
            if (topicOffsetData2.getUpdate_time() > 0 && this.f55132Q != 1) {
                this.f55183u.setLastUpdateTime(topicOffsetData2.getUpdate_time());
            }
        }
    }

    @Override // am.InterfaceC0161a
    /* renamed from: I1 */
    public void mo910I1(String keyword, int searchType) {
        if (!TextUtils.isEmpty(keyword)) {
            this.f55129P = searchType;
            m60785Uc(keyword);
        }
    }

    /* renamed from: Nd */
    public final void m60774Nd() {
        C6335d.m22919d().m23008u().mo22909i("TopicSubListFragment", "setBtnRigth2...");
        if (this.f55132Q == 12) {
            this.f55102C.setVisibility(8);
            return;
        }
        if (m60770Mc()) {
            this.f55102C.setText("");
            this.f55102C.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_write_topic_24dp, 0, 0, 0);
            this.f55102C.setBackgroundResource(0);
            OperationAuth operationAuth = this.f55140U;
            if (operationAuth != null && operationAuth.getAdd() == 1) {
                this.f55102C.setVisibility(0);
                this.f55102C.setOnClickListener(new ViewOnClickListenerC15669f());
                return;
            } else {
                this.f55102C.setVisibility(8);
                return;
            }
        }
        this.f55102C.setVisibility(8);
    }

    /* renamed from: Pc */
    public final boolean m60776Pc(Topic topic, Attachment attachment) {
        boolean z11;
        boolean z12;
        boolean zM106865q = C26117w.m106865q(topic.getTitle());
        boolean zM106865q2 = C26117w.m106865q(topic.getContent());
        if (attachment != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (topic.getContent_imgs().size() == 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (zM106865q && zM106865q2 && z12 && z11) {
            return true;
        }
        return false;
    }

    /* renamed from: Qc */
    public final boolean m60777Qc(Activity activity) {
        int height = activity.getWindow().getDecorView().getHeight();
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        if ((height - rect.bottom) - m60807hc() != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: Sc */
    public final void m60780Sc() {
        String bbsid;
        getLoaderManager().destroyLoader(4);
        this.f55151Y.setVisibility(0);
        Bundle bundle = new Bundle();
        Group group = this.f55183u;
        if (group != null && !TextUtils.isEmpty(group.getBbsid())) {
            bbsid = this.f55183u.getBbsid();
        } else {
            bbsid = "";
        }
        bundle.putString("url", C21883s.m86896U9(AccountManager.m97946E().m97969F().getPuid(), this.f55183u.getId(), bbsid));
        getLoaderManager().initLoader(4, bundle, new C15686k1(this, null));
    }

    /* renamed from: Ud */
    public void m60786Ud(String title) {
        if (C26117w.m106865q(title)) {
            title = "";
        }
        int i11 = this.f55132Q;
        if (i11 != 7 && i11 != 8 && i11 != 4) {
            m60783Td(title, false);
            return;
        }
        this.f55098A.setTextSize(17.0f);
        String str = "[小组] " + title;
        SpannableString spannableString = new SpannableString(str);
        str.getClass();
        spannableString.setSpan(new AbsoluteSizeSpan((int) C6514d.m23595d(this.f55179s, 13.0f)), 0, 5, 33);
        m60783Td(spannableString.toString(), true);
    }

    /* renamed from: Vb */
    public final void m60787Vb(TopicFolder folder) {
        m60772Nb(folder);
        Intent intent = new Intent(this.f55179s, (Class<?>) TopicListInFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f55183u);
        bundle.putParcelable("folder", folder);
        bundle.putParcelable("parentFolder", this.f55146W0);
        bundle.putBoolean("group_choiceModel", this.f55149X0);
        bundle.putParcelable("courseGroupClassInfo", this.f55171k1);
        bundle.putLong("groupUndateTime", this.f55167g1);
        bundle.putParcelableArrayList("folderlist", this.f55143V0);
        bundle.putInt("from", this.f55132Q);
        if (this.f55149X0) {
            if (this.f55182t1 == null) {
                this.f55182t1 = new ArrayList();
            }
            if (this.f55150X1 == null) {
                this.f55150X1 = new ArrayList();
            }
            if (this.f55153Y1 == null) {
                this.f55153Y1 = new ArrayList();
            }
            if (this.f55156Z1 == null) {
                this.f55156Z1 = new ArrayList();
            }
            if (this.f55159a2 == null) {
                this.f55159a2 = new ArrayList();
            }
            bundle.putParcelableArrayList("fixedGroupList", (ArrayList) this.f55182t1);
            bundle.putParcelableArrayList("selectTopicList", (ArrayList) this.f55184u1);
            bundle.putParcelableArrayList("selectTopicFolderList", (ArrayList) this.f55186v1);
            bundle.putParcelableArrayList("currentTopicList", (ArrayList) this.f55156Z1);
            bundle.putParcelableArrayList("currentFolderList", (ArrayList) this.f55159a2);
            bundle.putParcelableArrayList("subListFixedTopicList", (ArrayList) this.f55150X1);
            bundle.putParcelableArrayList("subListFixedFolderList", (ArrayList) this.f55153Y1);
        }
        intent.putExtras(bundle);
        startActivityForResult(intent, 65450);
    }

    /* renamed from: j8 */
    public void m60809j8(String uId) {
        Intent intentM101054a = C24702w.m101054a(getContext(), uId + "");
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getArguments().getParcelable("clazzData");
        if (chatCourseInfo != null) {
            intentM101054a.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM101054a.putExtra("clazzData", chatCourseInfo);
        }
        startActivityForResult(intentM101054a, 65027);
    }

    /* renamed from: ld */
    public final void m60813ld() {
        C6335d.m22919d().m23008u().mo22909i("TopicSubListFragment", "openBookDetail...");
        try {
            JSONObject jSONObject = new JSONObject(this.f55183u.getSinfo());
            String strOptString = jSONObject.optString(C41948a.c.f152355i);
            String strOptString2 = jSONObject.optString("d");
            Intent intent = new Intent();
            intent.putExtra(BookDetailActivity.f99068k, 7);
            intent.putExtra(BookDetailActivity.f99071n, strOptString);
            intent.putExtra(BookDetailActivity.f99072o, strOptString2);
            intent.setClass(this.f55179s, BookDetailActivity.class);
            startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        EventBus.getDefault().register(this);
    }

    @Override // com.chaoxing.mobile.group.p230ui.ChangeAvatarBaseFragmet, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        Bundle extras2;
        TopicFolder topicFolder;
        Bundle bundleExtra;
        Bundle bundleExtra2;
        Group group;
        boolean z11;
        int i11 = 0;
        int i12 = 1;
        if (requestCode == 65185 && data != null) {
            Bundle bundleExtra3 = data.getBundleExtra("args");
            if (bundleExtra3 != null) {
                Topic topic = (Topic) bundleExtra3.getParcelable("topic");
                boolean z12 = bundleExtra3.getBoolean("isDeleted");
                boolean z13 = bundleExtra3.getBoolean("isUpdate");
                boolean z14 = bundleExtra3.getBoolean("isStrik");
                ArrayList parcelableArrayList = bundleExtra3.getParcelableArrayList("moveList");
                boolean z15 = bundleExtra3.getBoolean("isFulash");
                bundleExtra3.getParcelableArrayList("folderList");
                if (topic != null) {
                    if (z12) {
                        this.f55136S.add(topic);
                        if (this.f55132Q != 1) {
                            for (int i13 = 0; i13 < this.f55145W.size(); i13++) {
                                if (topic.getId() == this.f55145W.get(i13).getId()) {
                                    this.f55145W.remove(i13);
                                    this.f55113H.notifyDataSetChanged();
                                    return;
                                }
                            }
                        }
                        for (int i14 = 0; i14 < this.f55115I.size(); i14++) {
                            if (this.f55115I.get(i14).getId() == topic.getId()) {
                                this.f55115I.remove(i14);
                                int topic_Count = this.f55183u.getTopic_Count() - 1;
                                if (topic_Count < 0) {
                                    topic_Count = 0;
                                }
                                this.f55183u.setTopic_Count(topic_Count);
                                if (this.f55115I.isEmpty()) {
                                    this.f55109F.setLoadEnable(false);
                                    this.f55168h1.setVisibility(8);
                                    this.f55123M.setVisibility(0);
                                }
                            }
                        }
                        this.f55113H.notifyDataSetChanged();
                        return;
                    }
                    if (z13) {
                        Iterator<Topic> it = this.f55115I.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Topic next = it.next();
                            if (next.getId() == topic.getId()) {
                                next.setTitle(topic.getTitle());
                                next.setContent(topic.getContent());
                                next.setContent_imgs(topic.getContent_imgs());
                                next.setAttachment(topic.getAttachment());
                                next.setPhoto(topic.getPhoto());
                                next.setLastReply(topic.getLastReply());
                                next.setReply_count(topic.getReply_count());
                                i11 = 1;
                                break;
                            }
                        }
                        if (topic.getTop() == 1) {
                            for (Topic topic2 : this.f55145W) {
                                if (topic2.getId() == topic.getId()) {
                                    topic2.setTitle(topic.getTitle());
                                    topic2.setContent(topic.getContent());
                                    topic2.setContent_imgs(topic.getContent_imgs());
                                    topic2.setAttachment(topic.getAttachment());
                                    topic2.setPhoto(topic.getPhoto());
                                    topic2.setLastReply(topic.getLastReply());
                                    topic2.setReply_count(topic.getReply_count());
                                    break;
                                }
                            }
                            i12 = i11;
                        } else {
                            i12 = i11;
                        }
                        if (topic.getId() > 0) {
                            C14183l.m54785a().m54786b();
                            m60834yb(topic);
                        }
                        if (i12 != 0) {
                            this.f55113H.notifyDataSetChanged();
                            return;
                        }
                        return;
                    }
                    Iterator<Topic> it2 = this.f55115I.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Topic next2 = it2.next();
                            if (next2.getId() == topic.getId()) {
                                if (next2.getReply_count() != topic.getReply_count()) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                next2.setReply_count(topic.getReply_count());
                                if (topic.getReadPersonCount() > next2.getReadPersonCount()) {
                                    next2.setReadPersonCount(topic.getReadPersonCount());
                                    z11 = true;
                                }
                            }
                        } else {
                            z11 = false;
                            break;
                        }
                    }
                    Iterator<Topic> it3 = this.f55145W.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Topic next3 = it3.next();
                        if (next3.getId() == topic.getId()) {
                            next3.setReply_count(topic.getReply_count());
                            break;
                        }
                    }
                    if (z14) {
                        if (topic.getTop() == 1) {
                            int i15 = 0;
                            while (true) {
                                if (i15 >= this.f55115I.size()) {
                                    break;
                                }
                                Topic topic3 = this.f55115I.get(i15);
                                if (topic3.getId() == topic.getId()) {
                                    for (int i16 = 0; i16 < this.f55145W.size(); i16++) {
                                        if (this.f55145W.get(i16).getId() == topic3.getId()) {
                                            break;
                                        }
                                    }
                                    this.f55145W.add(0, topic);
                                    topic3.setTop(1);
                                    this.f55113H.notifyDataSetChanged();
                                } else {
                                    i15++;
                                }
                            }
                        } else if (this.f55132Q == 1) {
                            for (int i17 = 0; i17 < this.f55115I.size(); i17++) {
                                Topic topic4 = this.f55115I.get(i17);
                                if (topic4.getId() == topic.getId()) {
                                    topic4.setTop(topic.getTop());
                                    z11 = true;
                                    break;
                                }
                            }
                        } else {
                            for (int i18 = 0; i18 < this.f55145W.size(); i18++) {
                                Topic topic5 = this.f55145W.get(i18);
                                if (topic5.getId() == topic.getId()) {
                                    this.f55145W.remove(i18);
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 >= this.f55115I.size()) {
                                            break;
                                        }
                                        if (topic5.getId() == this.f55115I.get(i19).getId()) {
                                            this.f55115I.get(i19).setTop(0);
                                            break;
                                        }
                                        i19++;
                                    }
                                    z11 = true;
                                    break;
                                }
                            }
                        }
                    }
                    if (z11) {
                        this.f55113H.notifyDataSetChanged();
                        m60834yb(topic);
                    }
                    if (z15) {
                        this.f55119K = true;
                        m60788Vc(true);
                        return;
                    } else {
                        if (parcelableArrayList != null && parcelableArrayList.size() > 0) {
                            while (i11 < parcelableArrayList.size()) {
                                m60782Tb(((Topic) parcelableArrayList.get(i11)).getId());
                                i11++;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if ((requestCode == 65026 || requestCode == 65451) && data != null) {
            Bundle bundleExtra4 = data.getBundleExtra("data");
            if (bundleExtra4 != null) {
                if (bundleExtra4.getBoolean("isQuit", false)) {
                    if (getFragmentManager().getBackStackEntryCount() > 0) {
                        this.f55142V = true;
                    } else {
                        getActivity().finish();
                    }
                }
                Group group2 = (Group) bundleExtra4.getParcelable("group");
                if (group2 != null) {
                    this.f55183u = group2;
                    TopicFolder topicFolder2 = this.f55146W0;
                    if (topicFolder2 == null) {
                        m60786Ud(group2.getName());
                    } else {
                        this.f55098A.setText(topicFolder2.getName());
                    }
                    if (bundleExtra4.getBoolean("dataChanged")) {
                        this.f55102C.setVisibility(8);
                        this.f55111G.m107127k();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65298 && data != null) {
            if (data.getLongExtra("TopicId", 0L) > 0) {
                this.f55166f1++;
                C14183l.m54785a().m54786b();
                m60761Gd();
                this.f55160b0.postDelayed(new RunnableC15726z(), 800L);
                return;
            }
            return;
        }
        if (requestCode == 65027 && data != null) {
            Bundle bundleExtra5 = data.getBundleExtra("args");
            if (bundleExtra5 != null && this.f55115I != null) {
                ArrayList arrayList = (ArrayList) bundleExtra5.getSerializable("deletedTopicList");
                ArrayList arrayList2 = (ArrayList) bundleExtra5.getSerializable("changedTopicList");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(this.f55115I);
                for (int i21 = 0; arrayList != null && i21 < arrayList.size(); i21++) {
                    Topic topic6 = (Topic) arrayList.get(i21);
                    int i22 = 0;
                    while (true) {
                        if (i22 >= arrayList3.size()) {
                            break;
                        }
                        if (topic6.getId() == ((Topic) arrayList3.get(i22)).getId()) {
                            arrayList3.remove(i22);
                            break;
                        }
                        i22++;
                    }
                    m60784Ub(this.f55145W, topic6.getId());
                }
                for (int i23 = 0; arrayList2 != null && i23 < arrayList2.size(); i23++) {
                    Topic topic7 = (Topic) arrayList2.get(i23);
                    int i24 = 0;
                    while (true) {
                        if (i24 < arrayList3.size()) {
                            Topic topic8 = (Topic) arrayList3.get(i24);
                            if (topic7.getId() == topic8.getId()) {
                                topic8.setReply_count(topic7.getReply_count());
                                topic8.setTitle(topic7.getTitle());
                                topic8.setContent(topic7.getContent());
                                topic8.setContent_imgs(topic7.getContent_imgs());
                                topic8.setChoice(topic7.getChoice());
                                if (topic8.getIsPraise() == 0 && topic7.getIsPraise() == 1) {
                                    topic8.setPraise_count(topic8.getPraise_count() + 1);
                                } else if (topic8.getIsPraise() == 1 && topic7.getIsPraise() == 0) {
                                    int praise_count = topic8.getPraise_count() - 1;
                                    if (praise_count < 0) {
                                        praise_count = 0;
                                    }
                                    topic8.setPraise_count(praise_count);
                                }
                                topic8.setIsPraise(topic7.getIsPraise());
                                topic7.getTop();
                                topic8.getTop();
                                if (topic7.getTop() == 1 && topic8.getTop() != 1) {
                                    topic8.setTop(1);
                                    Iterator<Topic> it4 = this.f55145W.iterator();
                                    boolean z16 = false;
                                    while (it4.hasNext()) {
                                        if (it4.next().getId() == topic7.getId()) {
                                            z16 = true;
                                        }
                                    }
                                    if (!z16) {
                                        this.f55145W.add(topic7);
                                    }
                                } else if (topic7.getTop() != 1 && topic8.getTop() == 1) {
                                    topic8.setTop(0);
                                    m60784Ub(this.f55145W, topic7.getId());
                                }
                            } else {
                                i24++;
                            }
                        }
                    }
                }
                for (int i25 = 0; arrayList2 != null && i25 < arrayList2.size(); i25++) {
                    Topic topic9 = (Topic) arrayList2.get(i25);
                    for (int i26 = 0; i26 < this.f55145W.size(); i26++) {
                        Topic topic10 = this.f55145W.get(i26);
                        if (topic9.getId() == topic10.getId()) {
                            topic10.setReply_count(topic9.getReply_count());
                            topic10.setTitle(topic9.getTitle());
                            topic10.setContent(topic9.getContent());
                            topic10.setContent_imgs(topic9.getContent_imgs());
                            if (topic10.getIsPraise() == 0 && topic9.getIsPraise() == 1) {
                                topic10.setPraise_count(topic10.getPraise_count() + 1);
                            } else if (topic10.getIsPraise() == 1 && topic9.getIsPraise() == 0) {
                                int praise_count2 = topic10.getPraise_count() - 1;
                                if (praise_count2 < 0) {
                                    praise_count2 = 0;
                                }
                                topic10.setPraise_count(praise_count2);
                            }
                            topic10.setIsPraise(topic9.getIsPraise());
                        }
                    }
                }
                this.f55115I.clear();
                this.f55115I.addAll(arrayList3);
                this.f55113H.notifyDataSetChanged();
                arrayList3.clear();
                if (arrayList != null) {
                    arrayList.clear();
                }
                if (arrayList2 != null) {
                    arrayList2.clear();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65028 && resultCode == -1) {
            m60813ld();
            return;
        }
        if (requestCode == 65446 && resultCode == -1) {
            this.f55113H.notifyDataSetChanged();
            return;
        }
        if (requestCode == 65451) {
            if (resultCode == -1 && data != null && (bundleExtra2 = data.getBundleExtra("data")) != null && (group = (Group) bundleExtra2.getParcelable("group")) != null) {
                this.f55183u = group;
                return;
            }
            return;
        }
        if (requestCode == 65297) {
            if (resultCode == -1 && (bundleExtra = data.getBundleExtra("data")) != null) {
                String string = bundleExtra.getString("groupChatId");
                if (!C26117w.m106865q(string)) {
                    this.f55183u.setGroupChatId(string);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65447 && resultCode == -1) {
            if (data != null) {
                this.f55119K = true;
                m60788Vc(true);
                return;
            }
            return;
        }
        if (requestCode == 65448 && resultCode == -1) {
            if (data != null && (extras2 = data.getExtras()) != null && extras2.getInt("folderType") == 1 && (topicFolder = (TopicFolder) extras2.getParcelable("topicFolder")) != null) {
                Iterator<TopicFolder> it5 = this.f55130P0.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    TopicFolder next4 = it5.next();
                    if ((next4.getId() + "").equals(topicFolder.getId() + "")) {
                        next4.setName(topicFolder.getName());
                        break;
                    }
                }
                this.f55113H.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 65450) {
            if (data != null && resultCode == 5) {
                Bundle extras3 = data.getExtras();
                if (extras3 != null) {
                    this.f55155Z0.addAll(extras3.getParcelableArrayList("needFulsh"));
                    int i27 = extras3.getInt("isNeedFulsh");
                    extras3.getInt("folderCreateTopicCount");
                    ArrayList parcelableArrayList2 = extras3.getParcelableArrayList("folderList");
                    if (parcelableArrayList2 != null) {
                        this.f55143V0.clear();
                        this.f55143V0.addAll(parcelableArrayList2);
                        this.f55113H.notifyDataSetChanged();
                    }
                    if (i27 == 1 || this.f55155Z0.size() > 0) {
                        this.f55119K = true;
                        m60788Vc(true);
                    }
                    this.f55155Z0.clear();
                    return;
                }
                return;
            }
            if (data != null && resultCode == 1) {
                Bundle extras4 = data.getExtras();
                if (extras4 != null) {
                    ArrayList parcelableArrayList3 = extras4.getParcelableArrayList("selectTopicList");
                    ArrayList parcelableArrayList4 = extras4.getParcelableArrayList("selectTopicFolderList");
                    if (parcelableArrayList3 != null && parcelableArrayList3.size() > 0) {
                        List<Topic> list = this.f55150X1;
                        if (list != null && list.size() > 0) {
                            this.f55150X1.clear();
                        }
                        this.f55150X1.addAll(parcelableArrayList3);
                    } else {
                        this.f55150X1.clear();
                    }
                    if (parcelableArrayList4 != null && parcelableArrayList4.size() > 0) {
                        List<TopicFolder> list2 = this.f55153Y1;
                        if (list2 != null && list2.size() > 0) {
                            this.f55153Y1.clear();
                        }
                        this.f55153Y1.addAll(parcelableArrayList4);
                    } else {
                        this.f55153Y1.clear();
                    }
                    m60771Md();
                    return;
                }
                return;
            }
            if (resultCode == -1) {
                getActivity().setResult(-1);
                getActivity().finish();
                return;
            }
            return;
        }
        if (requestCode == 65449 && resultCode == -1) {
            if (data != null && (extras = data.getExtras()) != null) {
                Topic topic11 = (Topic) extras.getParcelable("needFulsh");
                ArrayList parcelableArrayList5 = extras.getParcelableArrayList("folderList");
                if (parcelableArrayList5 != null && parcelableArrayList5.size() > this.f55143V0.size()) {
                    this.f55143V0.clear();
                    this.f55143V0.addAll(parcelableArrayList5);
                }
                if (topic11 != null) {
                    m60782Tb(topic11.getId());
                    this.f55155Z0.add(topic11);
                    this.f55136S.add(topic11);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 36928) {
            if (resultCode == -1) {
                this.f55111G.m107127k();
            }
        } else {
            if (requestCode == 4072) {
                if (resultCode == -1 && data != null) {
                    String stringExtra = data.getStringExtra("reasonName");
                    Topic topic12 = this.f55128O1;
                    if (topic12 != null) {
                        m60650Sb(topic12, stringExtra);
                        return;
                    }
                    return;
                }
                return;
            }
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.ChangeAvatarBaseFragmet, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f55179s = activity;
        this.f55185v = getLoaderManager();
        C14183l.m54785a().registerObserver(this.f55124M1);
        C14133d0.m54344a().registerObserver(this.f55126N1);
        this.f55162c0 = C24207u.m98746M(this.f55179s);
        this.f55170j1 = C17334f.m67173u(this.f55179s);
        this.f55188w1 = C14151m.m54488n(activity);
        this.f55190x1 = C14154p.m54542n(activity);
        this.f55163c1 = new C16694s1(this.f55179s, this.f55164d1);
        C14108f0.m54197h().m54227z(this.f55147W1);
        C14536h.m56046t().m56047A(this.f55108E1);
        C14536h.m56046t().m56065z(this.f55106D1);
        this.f50674f = 72;
        this.f50675g = 25;
        this.f50676h = false;
        this.f55192y1 = C7678b.m29038g();
        this.f55194z1 = C7677a.m29013g();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager.getBackStackEntryCount() > 0) {
            fragmentManager.popBackStack();
            return false;
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("needFulsh", this.f55155Z0);
        bundle.putParcelable("createfolder", this.f55158a1);
        bundle.putParcelableArrayList("folderList", this.f55143V0);
        bundle.putParcelable("readFolder", this.f55146W0);
        if (this.f55149X0) {
            List<Topic> list = this.f55150X1;
            if (list != null && list.size() > 0) {
                for (int i11 = 0; i11 < this.f55150X1.size(); i11++) {
                    if (!this.f55156Z1.contains(this.f55150X1.get(i11))) {
                        this.f55156Z1.add(this.f55150X1.get(i11));
                    }
                }
            }
            List<TopicFolder> list2 = this.f55153Y1;
            if (list2 != null && list2.size() > 0) {
                for (int i12 = 0; i12 < this.f55153Y1.size(); i12++) {
                    if (!this.f55156Z1.contains(this.f55153Y1.get(i12))) {
                        this.f55159a2.add(this.f55153Y1.get(i12));
                    }
                }
            }
            List<Topic> list3 = this.f55184u1;
            if (list3 != null && list3.size() > 0) {
                for (int i13 = 0; i13 < this.f55184u1.size(); i13++) {
                    if (!this.f55156Z1.contains(this.f55184u1.get(i13))) {
                        this.f55156Z1.add(this.f55184u1.get(i13));
                    }
                }
            }
            List<TopicFolder> list4 = this.f55186v1;
            if (list4 != null && list4.size() > 0) {
                for (int i14 = 0; i14 < this.f55186v1.size(); i14++) {
                    if (!this.f55156Z1.contains(this.f55186v1.get(i14))) {
                        this.f55159a2.add(this.f55186v1.get(i14));
                    }
                }
            }
            bundle.putParcelableArrayList("selectTopicList", (ArrayList) this.f55156Z1);
            bundle.putParcelableArrayList("selectTopicFolderList", (ArrayList) this.f55159a2);
            intent.putExtras(bundle);
            getActivity().setResult(1, intent);
        } else {
            intent.putExtras(bundle);
            getActivity().setResult(5, intent);
        }
        getActivity().finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        CurrentUserAuth currentUserAuthM66321e;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        C6335d.m22919d().m23008u().mo22909i("TopicSubListFragment", "onCreateView...");
        C15684k c15684k = null;
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        Bundle arguments = getArguments();
        this.f55181t = arguments;
        if (arguments == null) {
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        this.f55180s1 = (GroupModel) new ViewModelProvider(this).get(GroupModel.class);
        this.f55099A1 = (TopicListViewModel) new ViewModelProvider(this).get(TopicListViewModel.class);
        if (isAdded() && (currentUserAuthM66321e = C17116d.m66319d().m66321e()) != null && currentUserAuthM66321e.getRole() == 1) {
            this.f55165e1 = true;
        }
        Group group = (Group) this.f55181t.getParcelable("group");
        this.f55183u = group;
        if (group == null) {
            this.f55183u = (Group) this.f55181t.getParcelable(CreateTopicActivityNew.f51311b1);
        }
        this.f55103C0 = this.f55181t.getBoolean("hideRight", false);
        this.f55121L = this.f55181t.getBoolean("newCreate");
        this.f55146W0 = (TopicFolder) this.f55181t.getParcelable("folder");
        boolean z11 = this.f55181t.getBoolean("group_choiceModel", false);
        this.f55149X0 = z11;
        if (z11) {
            ArrayList parcelableArrayList = this.f55181t.getParcelableArrayList("fixedGroupList");
            this.f55182t1 = parcelableArrayList;
            if (parcelableArrayList == null) {
                this.f55182t1 = new ArrayList();
            }
            ArrayList parcelableArrayList2 = this.f55181t.getParcelableArrayList("selectTopicList");
            ArrayList parcelableArrayList3 = this.f55181t.getParcelableArrayList("selectTopicFolderList");
            if (parcelableArrayList2 != null && parcelableArrayList2.size() > 0) {
                this.f55150X1.clear();
                this.f55150X1.addAll(parcelableArrayList2);
                for (int i11 = 0; i11 < this.f55150X1.size(); i11++) {
                    long id2 = this.f55150X1.get(i11).getId();
                    for (int i12 = 0; i12 < this.f55156Z1.size(); i12++) {
                        if (this.f55156Z1.get(i11).getId() != id2) {
                            this.f55156Z1.add(this.f55150X1.get(i11));
                        }
                    }
                }
            }
            if (parcelableArrayList3 != null && parcelableArrayList3.size() > 0) {
                this.f55153Y1.clear();
                this.f55153Y1.addAll(parcelableArrayList3);
                for (int i13 = 0; i13 < this.f55153Y1.size(); i13++) {
                    int id3 = this.f55153Y1.get(i13).getId();
                    for (int i14 = 0; i14 < this.f55159a2.size(); i14++) {
                        if (this.f55159a2.get(i14).getId() != id3) {
                            this.f55159a2.add(this.f55153Y1.get(i13));
                        }
                    }
                }
            }
            this.f55184u1 = this.f55181t.getParcelableArrayList("currentTopicList");
            this.f55186v1 = this.f55181t.getParcelableArrayList("currentFolderList");
            if (this.f55184u1 == null) {
                this.f55184u1 = new ArrayList();
            }
            if (this.f55186v1 == null) {
                this.f55186v1 = new ArrayList();
            }
            ArrayList parcelableArrayList4 = this.f55181t.getParcelableArrayList("subListFixedTopicList");
            ArrayList parcelableArrayList5 = this.f55181t.getParcelableArrayList("subListFixedFolderList");
            if (parcelableArrayList4 != null && parcelableArrayList4.size() > 0) {
                this.f55150X1.addAll(parcelableArrayList4);
            }
            if (parcelableArrayList5 != null && parcelableArrayList5.size() > 0) {
                this.f55153Y1.addAll(parcelableArrayList5);
            }
        }
        this.f55171k1 = (CourseGroupClassItem) this.f55181t.getParcelable("courseGroupClassInfo");
        Object objM47321d = C12265d.m47318b().m47321d(CreateTopicActivityNew.f51319j1);
        if (objM47321d != null) {
            this.f55172l1 = (ArrayList) objM47321d;
            C12265d.m47318b().m47320c(CreateTopicActivityNew.f51319j1);
        }
        this.f55173m1 = (ChapterDiscuss) this.f55181t.getParcelable(CreateTopicActivityNew.f51322m1);
        if (this.f55146W0 != null) {
            ArrayList parcelableArrayList6 = this.f55181t.getParcelableArrayList("folderlist");
            if (parcelableArrayList6 != null) {
                this.f55143V0.clear();
                this.f55143V0.addAll(parcelableArrayList6);
            }
            this.f55177q1 = this.f55146W0.getCount();
        }
        this.f55132Q = this.f55181t.getInt("from", 0);
        this.f55161b1 = this.f55181t.getInt(RemoteMessageConst.MSGID);
        this.f55174n1 = (TopicFolder) this.f55181t.getParcelable("parentFolder");
        int i15 = this.f55132Q;
        if (i15 == 5) {
            Group group2 = new Group();
            this.f55183u = group2;
            group2.setId(this.f55181t.getString("groupInfo4Res"));
            this.f55183u.setStype(this.f55181t.getInt("resourceType", 0));
            String string = this.f55181t.getString("resourceEntry");
            if (string == null) {
                string = "";
            }
            this.f55183u.setSinfo(string);
        } else if (i15 == 11) {
            this.f55183u = new Group();
            this.f55183u = (Group) this.f55181t.getParcelable(CreateTopicActivityNew.f51311b1);
            this.f55101B1 = this.f55181t.getString(f55034H2);
        } else if (i15 == 12) {
            this.f55104C1 = (TopicLabelArray) this.f55181t.getParcelable("topicLabelArray");
        }
        Group group3 = this.f55183u;
        if (group3 == null) {
            C6518a.m23606k(this.f55179s, "未获取到参数").m23623s();
            this.f55179s.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        if (group3.getGroupAuth() == null) {
            this.f55183u.setGroupAuth(new GroupAuth());
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topic_list, container, false);
        View viewInflate2 = inflater.inflate(C8207R.layout.search_bar_normal_parent, (ViewGroup) null);
        this.f55105D = viewInflate2;
        View viewFindViewById = viewInflate2.findViewById(C8207R.id.searchBar);
        this.f55168h1 = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC15680i1(this, c15684k));
        this.f55168h1.setVisibility(8);
        initView(viewInflate);
        m60606Fc();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Subscribe
    public void onDeleteTopic(C32627y event) {
        m60802dd(event.m132616a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f55163c1.m64790p();
        EventBus.getDefault().unregister(this);
        if (!this.f55149X0) {
            C14123t.m54263b().m54274l();
        }
        C14536h.m56046t().m56049C(this.f55108E1);
        C14536h.m56046t().m56048B(this.f55106D1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        C14183l.m54785a().unregisterObserver(this.f55124M1);
        C14133d0.m54344a().unregisterObserver(this.f55126N1);
        C14108f0.m54197h().m54225x(this.f55147W1);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C16694s1 c16694s1 = this.f55163c1;
        if (c16694s1 != null) {
            c16694s1.m64791q();
        }
    }

    @Subscribe
    public void onRefreshData(C40753p event) {
        List<Topic> list;
        Attachment attachment;
        AttMission att_mission;
        if (isAdded()) {
            if (event.m165598a().equals("all")) {
                this.f55111G.m107127k();
                return;
            }
            if (!event.m165598a().equals(C40753p.f148408g) && (list = this.f55145W) != null && !list.isEmpty()) {
                for (Topic topic : this.f55145W) {
                    if (topic.isActiveTopic() && (attachment = topic.getAttachment().get(0)) != null && (att_mission = attachment.getAtt_mission()) != null && !C26117w.m106867s(att_mission.getAid()) && att_mission.getAid().equals(event.m165598a())) {
                        topic.setAlreadlyRead(0);
                        this.f55179s.runOnUiThread(new RunnableC15688l0());
                        return;
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        C6335d.m22919d().m23008u().mo22909i("TopicSubListFragment", "onResume...");
        if (this.f55142V) {
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager.getBackStackEntryCount() > 0) {
                fragmentManager.popBackStack();
            }
            this.f55142V = false;
        }
        this.f55163c1.m64792r();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe
    public void onTopicOpend(C15935u2 shareTopicOpenEvent) {
        boolean zM61564b = shareTopicOpenEvent.m61564b();
        Topic topicM61563a = shareTopicOpenEvent.m61563a();
        if (zM61564b) {
            m60701ic(topicM61563a, topicM61563a.getId() + "", topicM61563a.getUuid() + "", topicM61563a.getBbsid());
            return;
        }
        m60722ne(topicM61563a);
    }

    @Subscribe
    public void openRedPacket(C39511a event) {
        Context contextM160345a = event.m160345a();
        Activity activity = this.f55179s;
        if (contextM160345a == activity) {
            C10014f0.m38227f(activity, event.m160346b());
        }
    }

    /* renamed from: pd */
    public final void m60818pd(String url) {
        if (C26117w.m106865q(url)) {
            return;
        }
        Intent intent = new Intent(this.f55179s, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setTitle(getString(C8207R.string.head_notice));
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f55179s.startActivity(intent);
    }

    /* renamed from: qc */
    public final void m60819qc() {
        C14125v.m54300o(getActivity(), this.f55183u, m60763Ib(), 0, TopicListActivity.f47780m);
    }

    /* renamed from: qd */
    public final void m60820qd(Topic topic, boolean isShowDialog) {
        LastReply lastReply = topic.getLastReply();
        if (lastReply != null && lastReply.getReplyId() != 0) {
            TopicArgsBean topicArgsBean = new TopicArgsBean(this.f55183u, topic, 9);
            topicArgsBean.setReplyId(lastReply.getReplyId());
            topicArgsBean.setCourseGroupClassItem(this.f55171k1);
            topicArgsBean.setFolderlist(this.f55143V0);
            C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
            Intent intent = new Intent(this.f55179s, (Class<?>) TopicBodyActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("from", 9);
            bundle.putString("groupId", this.f55183u.getId());
            bundle.putLong("topicId", topic.getId());
            bundle.putLong(C33668q.f128739i, lastReply.getReplyId());
            bundle.putParcelable("courseGroupClassInfo", this.f55171k1);
            bundle.putParcelableArrayList("folderlist", this.f55143V0);
            intent.putExtra("args", bundle);
            startActivityForResult(intent, f55082p2);
            m60595Cb(3);
            return;
        }
        m60810jd(topic);
    }

    /* renamed from: sc */
    public final void m60823sc(Result data) {
        List list;
        AttMission att_mission;
        boolean z11 = false;
        if (data.getStatus() == 1 && (list = (List) data.getData()) != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            boolean z12 = false;
            while (it.hasNext()) {
                int activeId = ((ActiveDetailBean) it.next()).getActiveId();
                Iterator<Topic> it2 = this.f55145W.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Topic next = it2.next();
                        if (next.isActiveTopic() && (att_mission = next.getAttachment().get(0).getAtt_mission()) != null && !C26117w.m106867s(att_mission.getAid())) {
                            if (att_mission.getAid().equals(activeId + "")) {
                                next.setAlreadlyRead(1);
                                z12 = true;
                                break;
                            }
                        }
                    }
                }
            }
            z11 = z12;
        }
        if (z11) {
            this.f55113H.notifyDataSetChanged();
        }
    }

    /* renamed from: sd */
    public final void m60824sd(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106865q(rawData)) {
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(getActivity(), new JsonSyntaxException("")));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            result.setStatus(jSONObject.optInt("result"));
            String strOptString = jSONObject.optString("msg");
            String strOptString2 = jSONObject.optString("errorMsg");
            if (result.getStatus() == 1) {
                List<ActiveDetailBean> data = ((ActiveData) C41243d.m166798a().m107935r(rawData, ActiveData.class)).getData();
                if (data == null) {
                    data = new ArrayList<>();
                }
                result.setData(data);
                result.setMessage(strOptString);
                return;
            }
            result.setStatus(0);
            result.setMessage(strOptString2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: uc */
    public final void m60827uc(Result result, TopicFolder folder) {
        if (result.getStatus() == 1) {
            int i11 = 0;
            while (true) {
                if (i11 >= this.f55130P0.size()) {
                    break;
                }
                if (this.f55130P0.get(i11).getId() == folder.getId()) {
                    this.f55130P0.remove(i11);
                    break;
                }
                i11++;
            }
            this.f55113H.notifyDataSetChanged();
            m60605Fb();
            C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
            return;
        }
        if (result.getStatus() == 0) {
            C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
        } else if (result.getStatus() == -1) {
            m60799be(folder, result.getMessage());
        }
    }

    /* renamed from: ud */
    public final void m60828ud(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106865q(rawData)) {
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(getActivity(), new JsonSyntaxException("")));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            result.setStatus(jSONObject.optInt("result"));
            String strOptString = jSONObject.optString("msg");
            String strOptString2 = jSONObject.optString("errorMsg");
            if (result.getStatus() == 1) {
                result.setData((List) C41243d.m166798a().m107936s(jSONObject.optJSONArray("data").toString(), new C15697o0().m2969g()));
                result.setMessage(strOptString);
            } else {
                result.setStatus(0);
                result.setMessage(strOptString2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: vd */
    public final void m60830vd(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106865q(rawData)) {
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(getActivity(), new JsonSyntaxException("")));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            result.setStatus(jSONObject.optInt("result"));
            if (result.getStatus() == 1) {
                result.setMessage(jSONObject.optString("msg"));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject == null) {
                    result.setStatus(0);
                    result.setMessage(C26119y.m106895L(getActivity(), new JsonSyntaxException("")));
                    return;
                }
                TopTopicList topTopicList = (TopTopicList) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.toString(), DataParser.type(TopTopicList.class, Topic.class));
                if (topTopicList.getList() == null) {
                    topTopicList.setList(new ArrayList());
                }
                for (Topic topic : topTopicList.getList()) {
                    topic.setGroup(this.f55183u);
                    if (topTopicList.getUserAuth() != null) {
                        topic.setUserAuth(topTopicList.getUserAuth());
                    }
                }
                result.setData(topTopicList);
                return;
            }
            result.setStatus(0);
            result.setMessage(jSONObject.optString("errorMsg"));
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(getActivity(), new JsonSyntaxException("")));
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.ChangeAvatarBaseFragmet
    /* renamed from: w9 */
    public void mo53564w9(Uri uri) {
        m60718me(uri);
    }

    /* renamed from: wc */
    public final void m60831wc(Result result) {
        if (result.getStatus() == 1) {
            this.f55183u = (Group) result.getData();
            m60778Qd();
        } else {
            this.f55117J.setVisibility(0);
            this.f55117J.setOnClickListener(new ViewOnClickListenerC15700p0());
            C6518a.m23606k(this.f55179s, result.getMessage()).m23623s();
        }
    }

    /* renamed from: wd */
    public final void m60832wd(Result result) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            result.setStatus(0);
            return;
        }
        Context applicationContext = activity.getApplicationContext();
        try {
            TopicOffsetListData topicOffsetListData = (TopicOffsetListData) C41243d.m166798a().m107936s(result.getRawData(), DataParser.type(TopicOffsetListData.class, Topic.class));
            if (topicOffsetListData.getResult() == 1) {
                result.setStatus(1);
                TopicOffsetData data = topicOffsetListData.getData();
                if (data == null) {
                    data = new TopicOffsetData();
                    topicOffsetListData.setData(data);
                }
                if (data.getUserAuth() == null) {
                    data.setUserAuth(new UserAuth());
                }
                if (data.getUserAuth().getGroupAuth() == null) {
                    data.getUserAuth().setGroupAuth(new GroupAuth());
                }
                if (data.getUserAuth().getOperationAuth() == null) {
                    data.getUserAuth().setOperationAuth(new OperationAuth());
                }
                if (data.getUserAuth().getReplyAuth() == null) {
                    data.getUserAuth().setReplyAuth(new ReplyAuth());
                }
                if (data.getList() == null) {
                    data.setList(new ArrayList());
                }
                if (data.getFolder_list() == null) {
                    data.setFolder_list(new ArrayList());
                }
                result.setData(topicOffsetListData);
                result.setMessage(topicOffsetListData.getMsg());
                List<Topic> list = data.getList();
                boolean zM60770Mc = m60770Mc();
                for (Topic topic : list) {
                    topic.setGroup(this.f55183u);
                    topic.setUserAuth(topicOffsetListData.getData().getUserAuth());
                    if (zM60770Mc && topic.getCreate_time() >= this.f55167g1) {
                        if (!AccountManager.m97946E().m97969F().getUid().equals(topic.getCreaterId() + "")) {
                            topic.setAlreadlyRead(1);
                        }
                    }
                }
                List<TopicFolder> folder_list = data.getFolder_list();
                if (zM60770Mc) {
                    for (TopicFolder topicFolder : folder_list) {
                        TopicFolder.LastTopic lastTopic = topicFolder.getLastTopic();
                        if (lastTopic != null && !C26117w.m106852d(lastTopic.getLastUpdateUid(), AccountManager.m97946E().m97969F().getUid()) && topicFolder.getLastUpdateTime() > this.f55167g1) {
                            topicFolder.setUnReadCount(1);
                        }
                    }
                    return;
                }
                return;
            }
            result.setStatus(0);
            result.setMessage(topicOffsetListData.getErrorMsg());
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }

    /* renamed from: xc */
    public final void m60833xc(Result result) {
        if (result.getStatus() == 1) {
            m60636Od("", result, false);
            return;
        }
        if (this.f55183u.getStatus_join() != 1) {
            if (this.f55111G.m107122f()) {
                this.f55111G.m107125i();
            }
            this.f55168h1.setVisibility(8);
        }
        this.f55169i1.setVisibility(8);
        this.f55109F.m61890h();
        C6518a.m23606k(this.f55179s, result.getMessage()).m23623s();
    }

    /* renamed from: yc */
    public final void m60835yc(int loaderId, Result result) {
        Group group;
        C6335d.m22919d().m23008u().mo22905d("TopicSubListFragment", "handleResultTopicList = " + loaderId);
        if (this.f55111G.m107122f()) {
            this.f55111G.m107125i();
        }
        this.f55169i1.setVisibility(8);
        if (result.getStatus() == 1) {
            TopicOffsetListData topicOffsetListData = (TopicOffsetListData) result.getData();
            TopicOffsetData data = topicOffsetListData.getData();
            if (!TextUtils.isEmpty(result.getRawData()) && (group = this.f55183u) != null && this.f55146W0 != null && this.f55132Q != 1) {
                this.f55190x1.m54562z(group.getId(), this.f55183u.getId(), this.f55120K1, AccountManager.m97946E().m97969F().getPuid(), result.getRawData(), this.f55146W0.getFolder_uuid());
            }
            List<String> segWords = data.getSegWords();
            this.f55148X.clear();
            if (segWords != null) {
                this.f55148X.addAll(segWords);
            }
            this.f55140U = data.getUserAuth().getOperationAuth();
            this.f55176p1 = data.getUserAuth();
            List<Topic> list = data.getList();
            this.f55183u.setTopic_Count(data.getAllCount());
            int lastPage = data.getLastPage();
            if (!this.f55119K && !C26117w.m106867s(this.f55175o1)) {
                this.f55115I.addAll(list);
            } else {
                this.f55115I.clear();
                this.f55115I.addAll(data.getList());
            }
            this.f55120K1++;
            this.f55175o1 = data.getLastValue();
            List<TopicFolder> folder_list = data.getFolder_list();
            int i11 = this.f55132Q;
            if (i11 == 1) {
                this.f55143V0.clear();
                this.f55143V0.addAll(folder_list);
            } else if (i11 != 12 && i11 != 11) {
                this.f55130P0.clear();
                this.f55130P0.addAll(folder_list);
            }
            if (lastPage == 1) {
                if (this.f55115I.isEmpty()) {
                    this.f55109F.setLoadEnable(false);
                } else {
                    this.f55109F.setLoadEnable(true);
                    this.f55109F.m61888f();
                }
            } else if (list.isEmpty()) {
                this.f55109F.m61893k();
            } else {
                this.f55109F.setLoadEnable(true);
                this.f55109F.m61890h();
            }
            this.f55113H.notifyDataSetChanged();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f55123M.setVisibility(0);
            if (this.f55146W0 == null) {
                GroupManager.m53092I(this.f55179s).m53151q0(this.f55179s, this.f55183u.getId(), jCurrentTimeMillis);
            } else {
                C14108f0.m54197h().m54207G(this.f55179s, this.f55146W0.getId() + "", this.f55183u.getId(), "uid", jCurrentTimeMillis);
            }
            GroupManager.m53092I(getActivity()).m53154s(this.f55183u.getId());
            m60587Ab(list);
            m60661Wc();
            m60605Fb();
            m60789Vd();
            if (topicOffsetListData.getData().getUpdate_time() > 0 && this.f55132Q != 1) {
                this.f55183u.setLastUpdateTime(topicOffsetListData.getData().getUpdate_time());
            }
        } else {
            ArrayList<Topic> arrayList = this.f55115I;
            if (arrayList == null || arrayList.size() <= 0) {
                this.f55117J.setVisibility(0);
                this.f55117J.setOnClickListener(new ViewOnClickListenerC15709s0());
            }
            String message = result.getMessage();
            if (C26117w.m106865q(message)) {
                message = this.f55179s.getString(C25727R.string.exception_data_get_error);
            }
            C6518a.m23606k(getActivity(), message).m23623s();
        }
        this.f55119K = false;
    }

    @Override // am.InterfaceC0161a
    /* renamed from: V0 */
    public void mo911V0(InterfaceC0162b listener) {
    }

    @Override // am.InterfaceC0161a
    /* renamed from: t0 */
    public void mo912t0() {
    }
}
