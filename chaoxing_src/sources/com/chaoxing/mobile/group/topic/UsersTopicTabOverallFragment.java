package com.chaoxing.mobile.group.topic;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.C10889k;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicFolderAndTopic;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicRecycleInfo;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.TopicParseList;
import com.chaoxing.mobile.group.branch.TopicRecycleList;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.TopicListInFolderActivity;
import com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter;
import com.chaoxing.mobile.group.viewmodel.TopicRecycleViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm.C35164d;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1017vh.C40753p;
import p509d9.InterfaceC32467c;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UsersTopicTabOverallFragment extends BaseFragment implements InterfaceC32467c, DataLoader.OnCompleteListener {

    /* renamed from: M */
    public static final int f50121M = 3;

    /* renamed from: N */
    public static final int f50122N = 4068;

    /* renamed from: A */
    public RelativeLayout f50123A;

    /* renamed from: B */
    public Button f50124B;

    /* renamed from: C */
    public CourseGroupClassItem f50125C;

    /* renamed from: D */
    public Activity f50126D;

    /* renamed from: J */
    public PopupWindow f50132J;

    /* renamed from: K */
    public InterfaceC14528t f50133K;

    /* renamed from: e */
    public View f50135e;

    /* renamed from: f */
    public Button f50136f;

    /* renamed from: g */
    public Button f50137g;

    /* renamed from: h */
    public SwipeListView f50138h;

    /* renamed from: i */
    public Group f50139i;

    /* renamed from: j */
    public View f50140j;

    /* renamed from: n */
    public TextView f50144n;

    /* renamed from: o */
    public TextView f50145o;

    /* renamed from: s */
    public UsersTopicRootTabAdapter f50149s;

    /* renamed from: u */
    public TopicRecycleViewModel f50151u;

    /* renamed from: v */
    public LiveData<TData<TopicParseList<Topic>>> f50152v;

    /* renamed from: w */
    public LiveData<C32518b<TData<TopicRecycleList>>> f50153w;

    /* renamed from: x */
    public LiveData<TData<String>> f50154x;

    /* renamed from: y */
    public int f50155y;

    /* renamed from: z */
    public boolean f50156z;

    /* renamed from: k */
    public int f50141k = 0;

    /* renamed from: l */
    public Handler f50142l = new Handler();

    /* renamed from: m */
    public int f50143m = 20;

    /* renamed from: p */
    public boolean f50146p = false;

    /* renamed from: q */
    public List<Topic> f50147q = new ArrayList();

    /* renamed from: r */
    public ArrayList<Topic> f50148r = new ArrayList<>();

    /* renamed from: t */
    public List<TopicRecycleInfo> f50150t = new ArrayList();

    /* renamed from: E */
    public String f50127E = "";

    /* renamed from: F */
    public boolean f50128F = false;

    /* renamed from: G */
    public Observer f50129G = new C14521m();

    /* renamed from: H */
    public Observer f50130H = new C14522n();

    /* renamed from: I */
    public UsersTopicRootTabAdapter.InterfaceC14504q f50131I = new C14524p();

    /* renamed from: L */
    public C14108f0.i f50134L = new C14517i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$a */
    public class C14509a implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f50157a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$a$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(UsersTopicTabOverallFragment.this.f50126D, message).m23623s();
            }
        }

        public C14509a(final Attachment val$attachment) {
            this.f50157a = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(UsersTopicTabOverallFragment.this.f50126D).m39680s(UsersTopicTabOverallFragment.this.f50126D, this.f50157a, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$b */
    public class DialogInterfaceOnClickListenerC14510b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f50160a;

        public DialogInterfaceOnClickListenerC14510b(final CustomerDialog val$cd) {
            this.f50160a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f50160a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$c */
    public class DialogInterfaceOnClickListenerC14511c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f50162a;

        public DialogInterfaceOnClickListenerC14511c(final Topic val$topic) {
            this.f50162a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            UsersTopicTabOverallFragment.this.m55977V9(this.f50162a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$d */
    public class C14512d implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ Topic f50164a;

        public C14512d(final Topic val$topic) {
            this.f50164a = val$topic;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                int i11 = 0;
                while (true) {
                    if (i11 >= UsersTopicTabOverallFragment.this.f50147q.size()) {
                        break;
                    }
                    Topic topic = (Topic) UsersTopicTabOverallFragment.this.f50147q.get(i11);
                    if (this.f50164a.getId() == topic.getId()) {
                        UsersTopicTabOverallFragment.this.f50147q.remove(topic);
                        UsersTopicTabOverallFragment.this.f50149s.notifyDataSetChanged();
                        break;
                    }
                    i11++;
                }
                UsersTopicTabOverallFragment.this.m55987ga();
                C6518a.m23606k(UsersTopicTabOverallFragment.this.f50126D, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(UsersTopicTabOverallFragment.this.f50126D, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$e */
    public class DialogInterfaceOnClickListenerC14513e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f50166a;

        public DialogInterfaceOnClickListenerC14513e(final CustomerDialog val$cd) {
            this.f50166a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f50166a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$f */
    public class DialogInterfaceOnClickListenerC14514f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f50168a;

        public DialogInterfaceOnClickListenerC14514f(final String val$resourceId) {
            this.f50168a = val$resourceId;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            UsersTopicTabOverallFragment.this.m55978W9(this.f50168a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$g */
    public class C14515g implements Observer<TData<String>> {
        public C14515g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                UsersTopicTabOverallFragment.this.f50146p = true;
                UsersTopicTabOverallFragment.this.f50126D.finish();
                C6518a.m23606k(UsersTopicTabOverallFragment.this.f50126D, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(UsersTopicTabOverallFragment.this.f50126D, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$h */
    public class RunnableC14516h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14516h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (UsersTopicTabOverallFragment.this.f50155y == 0) {
                EventBus.getDefault().post(new C40753p("all"));
            }
            EventBus.getDefault().post(new C40753p(C40753p.f148410i));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$i */
    public class C14517i implements C14108f0.i {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$i$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                UsersTopicTabOverallFragment.this.f50138h.m107075z(true, "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14517i() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: d */
        public void mo53930d(Topic topic) {
            if (!UsersTopicTabOverallFragment.this.isAdded() || UsersTopicTabOverallFragment.this.f50147q == null || UsersTopicTabOverallFragment.this.f50147q.isEmpty()) {
                return;
            }
            Iterator it = UsersTopicTabOverallFragment.this.f50147q.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((Topic) it.next()).getId() == topic.getId()) {
                    it.remove();
                    break;
                }
            }
            if (UsersTopicTabOverallFragment.this.f50149s != null) {
                UsersTopicTabOverallFragment.this.f50149s.notifyDataSetChanged();
            }
            UsersTopicTabOverallFragment.this.f50142l.postDelayed(new a(), 1000L);
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: b */
        public void mo53928b(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: f */
        public void mo53932f(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: g */
        public void mo53933g(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: h */
        public void mo53934h(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: a */
        public void mo53927a() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: e */
        public void mo53931e() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: c */
        public void mo53929c(String uuid, int status, String meass) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$j */
    public class C14518j implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C14518j() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            UsersTopicTabOverallFragment usersTopicTabOverallFragment = UsersTopicTabOverallFragment.this;
            usersTopicTabOverallFragment.m55983ba(usersTopicTabOverallFragment.f50139i.getBbsid(), UsersTopicTabOverallFragment.this.f50127E);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$k */
    public class C14519k implements AbsListView.OnScrollListener {
        public C14519k() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i22) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$l */
    public class C14520l implements PullToRefreshListView.InterfaceC26152c {
        public C14520l() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            UsersTopicTabOverallFragment usersTopicTabOverallFragment = UsersTopicTabOverallFragment.this;
            usersTopicTabOverallFragment.m55999oa(usersTopicTabOverallFragment.f50139i.getBbsid(), "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$m */
    public class C14521m implements Observer<C32518b<TData<TopicRecycleList>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$m$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                UsersTopicTabOverallFragment.this.f50138h.m107075z(true, "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14521m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<TopicRecycleList>> topicListTData) {
            boolean z11;
            String[] strArrSplit;
            if (!topicListTData.m132375f() && topicListTData.f125855c != null) {
                UsersTopicTabOverallFragment.this.f50140j.setVisibility(8);
                UsersTopicTabOverallFragment.this.f50138h.m107125i();
                if (topicListTData.f125855c.getResult() != 1) {
                    C6518a.m23606k(UsersTopicTabOverallFragment.this.f50126D, topicListTData.f125855c.getErrorMsg() + "").m23623s();
                    return;
                }
                TopicRecycleList data = topicListTData.f125855c.getData();
                if (C26117w.m106867s(UsersTopicTabOverallFragment.this.f50127E)) {
                    if (UsersTopicTabOverallFragment.this.f50150t != null && UsersTopicTabOverallFragment.this.f50150t.size() > 0) {
                        UsersTopicTabOverallFragment.this.f50150t.clear();
                    }
                    if (UsersTopicTabOverallFragment.this.f50147q != null && UsersTopicTabOverallFragment.this.f50147q.size() > 0) {
                        UsersTopicTabOverallFragment.this.f50147q.clear();
                    }
                }
                UsersTopicTabOverallFragment.this.f50150t = data.getList();
                if (UsersTopicTabOverallFragment.this.f50150t != null && UsersTopicTabOverallFragment.this.f50150t.size() > 0) {
                    UsersTopicTabOverallFragment.this.f50145o.setVisibility(8);
                    for (int i11 = 0; i11 < UsersTopicTabOverallFragment.this.f50150t.size(); i11++) {
                        TopicRecycleInfo topicRecycleInfo = (TopicRecycleInfo) UsersTopicTabOverallFragment.this.f50150t.get(i11);
                        TopicFolderAndTopic content = topicRecycleInfo.getContent();
                        String dataType = topicRecycleInfo.getDataType();
                        if (TextUtils.equals(dataType, "topic") || TextUtils.equals(dataType, "invitation")) {
                            Topic topic = new Topic();
                            if (UsersTopicTabOverallFragment.this.f50155y == 3 && TextUtils.equals(topicRecycleInfo.getDataType(), "topic")) {
                                topic.setClickable(true);
                            } else {
                                topic.setClickable(false);
                            }
                            topic.setGroup(UsersTopicTabOverallFragment.this.f50139i);
                            topic.setReason(topicRecycleInfo.getReason());
                            topic.setChoice(content.getChoice());
                            topic.setContent(content.getContent());
                            String content_imgs = content.getContent_imgs();
                            if (!TextUtils.isEmpty(content_imgs) && (strArrSplit = content_imgs.split(";")) != null) {
                                ArrayList arrayList = new ArrayList();
                                for (String str : strArrSplit) {
                                    TopicImage topicImage = new TopicImage();
                                    topicImage.setImgUrl(str);
                                    arrayList.add(topicImage);
                                }
                                topic.setContent_imgs(arrayList);
                            }
                            topic.setCreaterId(content.getCreaterId());
                            topic.setCreaterName(content.getCreaterName());
                            topic.setCreate_time(content.getCreate_time());
                            topic.setId(content.getId());
                            topic.setIsPraise(content.getIsPraise());
                            topic.setLastReply(content.getLastReply());
                            topic.setPhoto(topicRecycleInfo.getPhoto());
                            topic.setPraise_count(content.getPraise_count());
                            topic.setS_praisecount(content.getS_praisecount());
                            topic.setReply_count(content.getReply_count());
                            topic.setS_replycount(content.getS_replycount());
                            topic.setTitle(content.getTitle());
                            topic.setUpdate_time(content.getUpdate_time());
                            topic.setCreaterFacility(content.getCreaterFacility());
                            topic.setFolderId(content.getFolderId());
                            topic.setTop(content.getTop());
                            topic.setIsRepost(content.getIsRepost());
                            topic.setType(content.getType());
                            topic.setAttachment(content.getAttachment());
                            topic.setReadPersonCount(content.getReadPersonCount());
                            topic.setShareUrl(content.getShareUrl());
                            topic.setAlreadlyRead(content.getAlreadlyRead());
                            topic.setUuid(content.getUuid());
                            topic.setBbsid(content.getBbsid());
                            topic.setCreate_puid(topicRecycleInfo.getCreaterPuid());
                            topic.setRemind(content.getRemind());
                            topic.setTags(content.getTags());
                            topic.setdId(topicRecycleInfo.getId().longValue());
                            topic.setLabel(content.getLabel());
                            UsersTopicTabOverallFragment.this.f50147q.add(topic);
                        }
                    }
                    if (UsersTopicTabOverallFragment.this.f50156z) {
                        UsersTopicTabOverallFragment.this.m55995ma();
                    }
                    UsersTopicTabOverallFragment.this.f50141k = data.getLastPage();
                    UsersTopicTabOverallFragment.this.f50127E = data.getLastValue();
                    UsersTopicTabOverallFragment usersTopicTabOverallFragment = UsersTopicTabOverallFragment.this;
                    if (usersTopicTabOverallFragment.f50141k == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    usersTopicTabOverallFragment.f50128F = z11;
                    if (UsersTopicTabOverallFragment.this.f50128F) {
                        UsersTopicTabOverallFragment.this.f50138h.setHasMoreData(false);
                    } else {
                        UsersTopicTabOverallFragment.this.f50138h.setHasMoreData(true);
                    }
                    if (!UsersTopicTabOverallFragment.this.f50147q.isEmpty()) {
                        UsersTopicTabOverallFragment.this.f50142l.postDelayed(new a(), 1000L);
                    } else {
                        UsersTopicTabOverallFragment.this.f50138h.m107074y();
                    }
                    if (UsersTopicTabOverallFragment.this.f50149s != null) {
                        UsersTopicTabOverallFragment.this.f50149s.notifyDataSetChanged();
                    }
                    if (UsersTopicTabOverallFragment.this.f50133K != null) {
                        UsersTopicTabOverallFragment.this.f50133K.mo55955a(false);
                        return;
                    }
                    return;
                }
                if (UsersTopicTabOverallFragment.this.f50149s != null) {
                    UsersTopicTabOverallFragment.this.f50149s.notifyDataSetChanged();
                }
                UsersTopicTabOverallFragment.this.f50138h.m107074y();
                UsersTopicTabOverallFragment.this.f50145o.setVisibility(0);
                if (UsersTopicTabOverallFragment.this.f50133K != null) {
                    UsersTopicTabOverallFragment.this.f50133K.mo55955a(true);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$n */
    public class C14522n implements Observer<TData<TopicParseList<Topic>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$n$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                UsersTopicTabOverallFragment.this.f50138h.m107075z(true, "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14522n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicParseList<Topic>> topicParseListTData) {
            UsersTopicTabOverallFragment.this.f50140j.setVisibility(8);
            UsersTopicTabOverallFragment.this.f50138h.m107125i();
            if (topicParseListTData.getResult() != 1) {
                C6518a.m23606k(UsersTopicTabOverallFragment.this.f50126D, topicParseListTData.getErrorMsg() + "").m23623s();
                return;
            }
            TopicParseList<Topic> data = topicParseListTData.getData();
            if (C26117w.m106867s(UsersTopicTabOverallFragment.this.f50127E)) {
                if (UsersTopicTabOverallFragment.this.f50150t != null && UsersTopicTabOverallFragment.this.f50150t.size() > 0) {
                    UsersTopicTabOverallFragment.this.f50150t.clear();
                }
                if (UsersTopicTabOverallFragment.this.f50147q != null && UsersTopicTabOverallFragment.this.f50147q.size() > 0) {
                    UsersTopicTabOverallFragment.this.f50147q.clear();
                }
            }
            List<Topic> list = data.getList();
            if (list == null || list.isEmpty()) {
                if (UsersTopicTabOverallFragment.this.f50149s != null) {
                    UsersTopicTabOverallFragment.this.f50149s.notifyDataSetChanged();
                }
                UsersTopicTabOverallFragment.this.f50138h.m107074y();
                UsersTopicTabOverallFragment.this.f50145o.setVisibility(0);
                if (UsersTopicTabOverallFragment.this.f50133K != null) {
                    UsersTopicTabOverallFragment.this.f50133K.mo55955a(true);
                    return;
                }
                return;
            }
            UsersTopicTabOverallFragment.this.f50145o.setVisibility(8);
            UsersTopicTabOverallFragment.this.f50147q.addAll(list);
            if (UsersTopicTabOverallFragment.this.f50156z) {
                UsersTopicTabOverallFragment.this.m55995ma();
            }
            UsersTopicTabOverallFragment.this.f50141k = data.getLastPage();
            UsersTopicTabOverallFragment.this.f50127E = data.getLastValue();
            UsersTopicTabOverallFragment usersTopicTabOverallFragment = UsersTopicTabOverallFragment.this;
            usersTopicTabOverallFragment.f50128F = usersTopicTabOverallFragment.f50141k == 1;
            if (UsersTopicTabOverallFragment.this.f50128F) {
                UsersTopicTabOverallFragment.this.f50138h.setHasMoreData(false);
            } else {
                UsersTopicTabOverallFragment.this.f50138h.setHasMoreData(true);
            }
            if (UsersTopicTabOverallFragment.this.f50147q.isEmpty()) {
                UsersTopicTabOverallFragment.this.f50138h.m107074y();
            } else {
                UsersTopicTabOverallFragment.this.f50142l.postDelayed(new a(), 1000L);
            }
            if (UsersTopicTabOverallFragment.this.f50149s != null) {
                UsersTopicTabOverallFragment.this.f50149s.notifyDataSetChanged();
            }
            if (UsersTopicTabOverallFragment.this.f50133K != null) {
                UsersTopicTabOverallFragment.this.f50133K.mo55955a(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$o */
    public class RunnableC14523o implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14523o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UsersTopicTabOverallFragment.this.f50138h.m107075z(true, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$p */
    public class C14524p implements UsersTopicRootTabAdapter.InterfaceC14504q {
        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: a */
        public CourseGroupClassItem mo55923a() {
            return null;
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: f */
        public boolean mo55928f() {
            return false;
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: i */
        public boolean mo55931i(Topic topic) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: p */
        public boolean mo55938p() {
            return false;
        }

        public C14524p() {
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: b */
        public void mo55924b(Topic topic) {
            if (UsersTopicTabOverallFragment.this.f50155y == 3 || CommonUtils.isFastClick(500L)) {
                return;
            }
            UsersTopicTabOverallFragment.this.m56020ka(topic);
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: c */
        public void mo55925c(Topic topic) {
            if (UsersTopicTabOverallFragment.this.f50155y == 3 || CommonUtils.isFastClick(500L)) {
                return;
            }
            if (C33960f.m137136l(UsersTopicTabOverallFragment.this.f50126D)) {
                C14108f0.m54197h().m54223v(UsersTopicTabOverallFragment.this.getActivity(), topic);
            }
            if (topic.getIsPraise() == 0) {
                topic.setIsPraise(1);
                topic.setPraise_count(topic.getPraise_count() + 1);
                topic.addS_praisecount(1);
            } else {
                topic.setIsPraise(0);
                topic.setPraise_count(topic.getPraise_count() - 1);
                topic.addS_praisecount(-1);
            }
            C35164d.m139658h(6);
            UsersTopicTabOverallFragment.this.f50149s.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: d */
        public boolean mo55926d(Topic item) {
            return UsersTopicTabOverallFragment.this.m55976U9(item);
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: e */
        public boolean mo55927e() {
            UsersTopicTabOverallFragment usersTopicTabOverallFragment = UsersTopicTabOverallFragment.this;
            return usersTopicTabOverallFragment.m56018da(usersTopicTabOverallFragment.f50139i);
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: g */
        public void mo55929g(Topic topic, boolean isTopTopic, View pView) {
            if (UsersTopicTabOverallFragment.this.f50155y == 3) {
                return;
            }
            UsersTopicTabOverallFragment.this.m56020ka(topic);
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: k */
        public void mo55933k(View contentCover, View attachmentCover, Topic topic, Attachment attachment) {
            if (UsersTopicTabOverallFragment.this.f50156z) {
                return;
            }
            int unused = UsersTopicTabOverallFragment.this.f50155y;
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: l */
        public void mo55934l(Topic topic) {
            if (UsersTopicTabOverallFragment.this.f50155y == 3 || CommonUtils.isFastClick(500L)) {
                return;
            }
            UsersTopicTabOverallFragment.this.m55991ja(topic);
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: n */
        public boolean mo55936n(View mItemView, View contentCover, View attachmentCover, Topic topic) {
            if (UsersTopicTabOverallFragment.this.f50155y == 2) {
                return false;
            }
            boolean unused = UsersTopicTabOverallFragment.this.f50156z;
            return false;
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: o */
        public void mo55937o(String userId) {
            UsersTopicTabOverallFragment.this.m56019j8(userId);
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: q */
        public void mo55939q(Topic topic, boolean checked) {
            if (checked) {
                if (UsersTopicTabOverallFragment.this.f50148r.size() >= UsersTopicTabOverallFragment.this.f50143m) {
                    Activity activity = UsersTopicTabOverallFragment.this.f50126D;
                    UsersTopicTabOverallFragment usersTopicTabOverallFragment = UsersTopicTabOverallFragment.this;
                    C6518a.m23606k(activity, usersTopicTabOverallFragment.getString(C8207R.string.group_choose_max_count, Integer.valueOf(usersTopicTabOverallFragment.f50143m))).m23623s();
                    return;
                } else if (topic != null) {
                    UsersTopicTabOverallFragment.this.f50148r.add(topic);
                }
            } else if (topic != null) {
                UsersTopicTabOverallFragment.this.m56001pa(topic);
            }
            UsersTopicTabOverallFragment.this.m55995ma();
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: r */
        public void mo55940r(Topic topic) {
            if (topic != null) {
                TopicFolder topicFolder = new TopicFolder();
                if (UsersTopicTabOverallFragment.this.f50139i != null) {
                    topicFolder.setCircleId(Integer.parseInt(UsersTopicTabOverallFragment.this.f50139i.getId()));
                }
                topicFolder.setFolder_uuid(topic.getFolderUUID());
                topicFolder.setName(topic.getFolderName());
                UsersTopicTabOverallFragment.this.m56021la(topicFolder);
            }
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: h */
        public void mo55930h(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: m */
        public void mo55935m(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter.InterfaceC14504q
        /* renamed from: j */
        public void mo55932j(Topic topic, boolean isTopTopic) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$q */
    public class C14525q implements C10889k.b {

        /* renamed from: a */
        public final /* synthetic */ Attachment f50178a;

        /* renamed from: b */
        public final /* synthetic */ Topic f50179b;

        public C14525q(final Attachment val$finalAttachment, final Topic val$topic) {
            this.f50178a = val$finalAttachment;
            this.f50179b = val$topic;
        }

        @Override // com.chaoxing.mobile.common.C10889k.b
        /* renamed from: a */
        public void mo41506a(PopupWindow pw2, String option) {
            pw2.dismiss();
            if (C26117w.m106852d(UsersTopicTabOverallFragment.this.getString(C8207R.string.grouplist_forward), option)) {
                UsersTopicTabOverallFragment.this.m56011va(this.f50178a, this.f50179b);
            }
            if (C26117w.m106852d(UsersTopicTabOverallFragment.this.getString(C8207R.string.save_to_cloud), option)) {
                UsersTopicTabOverallFragment.this.m56003qa(this.f50178a);
            } else {
                C26117w.m106852d(option, UsersTopicTabOverallFragment.this.getString(C8207R.string.grouplist_Delete));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$r */
    public class C14526r implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f50181a;

        public C14526r(final View val$cover) {
            this.f50181a = val$cover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f50181a.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$s */
    public class ViewOnClickListenerC14527s implements View.OnClickListener {
        public ViewOnClickListenerC14527s() {
        }

        public /* synthetic */ ViewOnClickListenerC14527s(UsersTopicTabOverallFragment usersTopicTabOverallFragment, C14518j c14518j) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft2) {
                UsersTopicTabOverallFragment.this.m56022ra();
            } else if (id2 == C8207R.id.btnLeft) {
                UsersTopicTabOverallFragment.this.onBackPressed();
            } else if (id2 == C8207R.id.btn_delete) {
                String strSubstring = "";
                if (!UsersTopicTabOverallFragment.this.f50148r.isEmpty()) {
                    for (int i11 = 0; i11 < UsersTopicTabOverallFragment.this.f50148r.size(); i11++) {
                        strSubstring = strSubstring + ((Topic) UsersTopicTabOverallFragment.this.f50148r.get(i11)).getUuid() + ",";
                    }
                }
                if (!TextUtils.isEmpty(strSubstring)) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                }
                UsersTopicTabOverallFragment.this.m55989ia(strSubstring);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment$t */
    public interface InterfaceC14528t {
        /* renamed from: a */
        void mo55955a(boolean isShow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m56001pa(Topic topic) {
        Topic topic2;
        for (int i11 = 0; i11 < this.f50148r.size() && (topic2 = this.f50148r.get(i11)) != null; i11++) {
            if (C26117w.m106852d(topic2.getUuid(), topic.getUuid())) {
                this.f50148r.remove(i11);
                return;
            }
        }
    }

    /* renamed from: da */
    public boolean m56018da(Group group) {
        return group != null && group.getDeptId() == 10000;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public boolean m55976U9(Topic selectTopic) {
        Iterator<Topic> it = this.f50148r.iterator();
        while (it.hasNext()) {
            Topic next = it.next();
            if (!C26117w.m106867s(selectTopic.getUuid()) && C26117w.m106852d(selectTopic.getUuid(), next.getUuid())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m55977V9(Topic topic) {
        LiveData<TData<String>> liveDataM61696g = this.f50151u.m61696g(this.f50139i.getBbsid(), topic.getdId() + "");
        this.f50154x = liveDataM61696g;
        liveDataM61696g.observe(this, new C14512d(topic));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m55978W9(String resourceId) {
        int i11 = this.f50155y;
        if (i11 == 0) {
            this.f50154x = this.f50151u.m61695f(this.f50139i.getBbsid(), resourceId + "");
        } else if (i11 == 1) {
            this.f50154x = this.f50151u.m61694e(this.f50139i.getBbsid(), resourceId + "");
        } else {
            this.f50154x = this.f50151u.m61693d(this.f50139i.getBbsid(), resourceId + "");
        }
        this.f50154x.observe(this, new C14515g());
    }

    /* renamed from: X9 */
    private void m55979X9() {
        ArrayList<Topic> arrayList = this.f50148r;
        if (arrayList != null) {
            arrayList.clear();
        }
        m55995ma();
    }

    /* renamed from: Z9 */
    private void m55981Z9(String bbsid, String lastValue) {
        LiveData<C32518b<TData<TopicRecycleList>>> liveDataM61697h = this.f50151u.m61697h(bbsid, lastValue);
        this.f50153w = liveDataM61697h;
        liveDataM61697h.observe(this, this.f50129G);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ba */
    public void m55983ba(String bbsid, String lastValue) {
        this.f50140j.setVisibility(0);
        int i11 = this.f50155y;
        if (i11 == 0) {
            LiveData<TData<TopicParseList<Topic>>> liveDataM61703n = this.f50151u.m61703n(bbsid, lastValue);
            this.f50152v = liveDataM61703n;
            liveDataM61703n.observe(this, this.f50130H);
        } else if (i11 == 1) {
            LiveData<TData<TopicParseList<Topic>>> liveDataM61698i = this.f50151u.m61698i(bbsid, lastValue);
            this.f50152v = liveDataM61698i;
            liveDataM61698i.observe(this, this.f50130H);
        } else {
            if (i11 != 2) {
                m55981Z9(bbsid, lastValue);
                return;
            }
            LiveData<TData<TopicParseList<Topic>>> liveDataM61699j = this.f50151u.m61699j(bbsid, lastValue);
            this.f50152v = liveDataM61699j;
            liveDataM61699j.observe(this, this.f50130H);
        }
    }

    /* renamed from: ca */
    private void m55984ca() {
        C14518j c14518j = null;
        this.f50136f.setOnClickListener(new ViewOnClickListenerC14527s(this, c14518j));
        this.f50137g.setOnClickListener(new ViewOnClickListenerC14527s(this, c14518j));
        this.f50124B.setOnClickListener(new ViewOnClickListenerC14527s(this, c14518j));
        this.f50138h.setOnScrollListener(new C14519k());
        this.f50138h.setOnRefreshListener(new C14520l());
    }

    /* renamed from: fa */
    private boolean m55986fa() {
        return this.f50148r.size() == this.f50147q.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m55987ga() {
        this.f50138h.m107074y();
        if (this.f50147q.isEmpty()) {
            this.f50138h.m107074y();
            this.f50145o.setVisibility(0);
        } else {
            this.f50145o.setVisibility(8);
            this.f50142l.postDelayed(new RunnableC14523o(), 1000L);
        }
    }

    /* renamed from: ha */
    private void m55988ha(Topic topic) {
        CustomerDialog customerDialog = new CustomerDialog(this.f50126D);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_delete_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14510b(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC14511c(topic));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public void m55989ia(String resourceId) {
        CustomerDialog customerDialog = new CustomerDialog(this.f50126D);
        customerDialog.m24858C(getResources().getString(C8207R.string.common_delete_message));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14513e(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC14514f(resourceId));
        customerDialog.show();
    }

    private void initView(View view) {
        View viewFindViewById = view.findViewById(C8207R.id.titleBar);
        this.f50135e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f50136f = (Button) view.findViewById(C8207R.id.btnLeft);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft2);
        this.f50137g = button;
        button.setTextColor(Color.parseColor("#0099ff"));
        this.f50123A = (RelativeLayout) view.findViewById(C8207R.id.operation_toolbar);
        this.f50124B = (Button) view.findViewById(C8207R.id.btn_delete);
        SwipeListView swipeListView = (SwipeListView) view.findViewById(C8207R.id.rvTopicFolder);
        this.f50138h = swipeListView;
        swipeListView.setFooterBackground(-657672);
        this.f50138h.setFooterPaddingBottom((int) C6514d.m23592a(this.f50126D, 8.0f));
        this.f50138h.mo107119c();
        View viewFindViewById2 = view.findViewById(C8207R.id.pbWait);
        this.f50140j = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f50144n = (TextView) view.findViewById(C8207R.id.tvTitle);
        if (this.f50156z) {
            this.f50135e.setVisibility(0);
            this.f50137g.setVisibility(0);
            this.f50123A.setVisibility(0);
            this.f50144n.setText(getString(C8207R.string.common_batch_edit));
        } else {
            this.f50137g.setVisibility(8);
            this.f50123A.setVisibility(8);
        }
        this.f50145o = (TextView) view.findViewById(C8207R.id.tv_clear_hint);
        UsersTopicRootTabAdapter usersTopicRootTabAdapter = new UsersTopicRootTabAdapter(this.f50126D, this.f50147q);
        this.f50149s = usersTopicRootTabAdapter;
        usersTopicRootTabAdapter.m55911o(this.f50156z);
        this.f50149s.m55916t(this.f50155y);
        this.f50149s.m55915s(this.f50131I);
        this.f50149s.m55898B(this.f50148r);
        this.f50138h.setAdapter((BaseAdapter) this.f50149s);
        m55995ma();
        this.f50138h.m107073x(true);
        this.f50138h.setLoadNextPageListener(new C14518j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ma */
    public void m55995ma() {
        if (this.f50148r.isEmpty()) {
            this.f50124B.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f50124B.setBackgroundColor(0);
            m56008ta();
        } else {
            this.f50124B.setTextColor(-1);
            this.f50124B.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
            m56006sa();
        }
        if (m55986fa()) {
            this.f50137g.setText(getString(C8207R.string.ocr_clear));
        } else {
            this.f50137g.setText(getString(C8207R.string.ocr_select_all));
        }
    }

    /* renamed from: na */
    private void m55997na(int time) {
        this.f50142l.postDelayed(new RunnableC14516h(), time);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oa */
    public void m55999oa(String bbsid, String lastValue) {
        this.f50127E = "";
        this.f50128F = false;
        List<Topic> list = this.f50147q;
        if (list != null && list.size() > 0) {
            this.f50147q.clear();
        }
        this.f50138h.m107074y();
        UsersTopicRootTabAdapter usersTopicRootTabAdapter = this.f50149s;
        if (usersTopicRootTabAdapter != null) {
            usersTopicRootTabAdapter.notifyDataSetChanged();
        }
        m55983ba(bbsid, lastValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qa */
    public void m56003qa(final Attachment attachment) {
        C10365p.m39541a(this.f50126D, new C14509a(attachment));
    }

    /* renamed from: sa */
    private void m56006sa() {
        this.f50124B.setClickable(true);
    }

    /* renamed from: ta */
    private void m56008ta() {
        this.f50124B.setClickable(false);
    }

    /* renamed from: T9 */
    public void m56017T9() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f50139i);
        bundle.putInt("typeValue", this.f50155y);
        bundle.putBoolean("choiceModel", true);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f50139i);
        C8107h.m31046a(this.f50126D, UsersTopicTabOverallFragment.class, bundle);
    }

    /* renamed from: j8 */
    public void m56019j8(String userPuId) {
        startActivityForResult(C24702w.m101054a(this.f50126D, userPuId), 65027);
    }

    /* renamed from: ka */
    public final void m56020ka(Topic topic) {
        int i11;
        if (C33147g.m134601b(500L)) {
            return;
        }
        int i12 = C10883e.f36892y0;
        int i13 = this.f50155y;
        if (i13 == 0) {
            i11 = 0;
        } else {
            if (i13 == 1) {
                i12 = C10883e.f36894z0;
            }
            i11 = i12;
        }
        C14108f0.m54197h().m54219r(this.f50126D, this.f50139i, topic, null, 0, true, i11, this.f50125C, null);
    }

    /* renamed from: la */
    public final void m56021la(TopicFolder folder) {
        Intent intent = new Intent(getActivity(), (Class<?>) TopicListInFolderActivity.class);
        Bundle bundle = new Bundle();
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getArguments().getParcelable("clazzData");
        if (chatCourseInfo != null) {
            bundle.putInt(C10883e.f36845b, C10883e.f36854f0);
            bundle.putParcelable("clazzData", chatCourseInfo);
        }
        bundle.putBoolean("group_choiceModel", this.f50156z);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f50139i);
        bundle.putParcelable("folder", folder);
        bundle.putParcelable("courseGroupClassInfo", this.f50125C);
        intent.putExtras(bundle);
        startActivityForResult(intent, 4068);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        this.f50126D.finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (this.f50146p) {
            m55997na(15);
        }
        super.onDestroyView();
    }

    /* renamed from: ua */
    public void m56023ua(InterfaceC14528t showMenuListener) {
        this.f50133K = showMenuListener;
    }

    /* renamed from: Y9 */
    private void m55980Y9(List<String> menus, Attachment attachment) {
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType != 29 && attachmentType != 18 && attachmentType != 38 && attachmentType != 26) {
            return;
        }
        menus.add(getString(C8207R.string.save_to_cloud));
    }

    /* renamed from: aa */
    private boolean m55982aa() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f50139i = (Group) arguments.getParcelable("group");
        this.f50125C = (CourseGroupClassItem) arguments.getParcelable("courseGroupClassInfo");
        this.f50155y = arguments.getInt("typeValue", 0);
        this.f50156z = arguments.getBoolean("choiceModel", false);
        if (this.f50139i == null) {
            return false;
        }
        return true;
    }

    /* renamed from: ea */
    private boolean m55985ea(Topic topic) {
        boolean z11;
        boolean z12;
        boolean zM106865q = C26117w.m106865q(topic.getTitle());
        boolean zM106865q2 = C26117w.m106865q(topic.getContent());
        if (topic.getContent_imgs() != null && !topic.getContent_imgs().isEmpty()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (topic.getAttachment() != null && !topic.getAttachment().isEmpty()) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (zM106865q && zM106865q2 && z11 && !z12) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ja */
    public void m55991ja(Topic topic) {
        Group group;
        if (topic.getGroup() == null && (group = this.f50139i) != null) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: va */
    public void m56011va(Attachment attachment, Topic topic) {
        if (topic.getGroup() == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(1);
        sourceData.setTopic(topic);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C13449m.m51820J(this.f50126D, 1, sourceData, arrayList);
    }

    /* renamed from: wa */
    private boolean m56013wa(View mItemView, View contentCover, View attachmentCover, final Topic topic, Attachment attachment) {
        OperationAuth operationAuth;
        if (AccountManager.m97946E().m98012c0()) {
            return false;
        }
        if (topic.getUserAuth() != null) {
            operationAuth = topic.getUserAuth().getOperationAuth();
        } else {
            operationAuth = null;
        }
        if (operationAuth == null) {
            operationAuth = new OperationAuth();
        }
        operationAuth.getTopSet();
        if (operationAuth.getAddTopicToFolder() == 1) {
            topic.isActiveTopic();
        }
        if (operationAuth.getAddTopicToFolder() == 1) {
            topic.isActiveTopic();
        }
        boolean zM55985ea = m55985ea(topic);
        ArrayList arrayList = new ArrayList();
        if (attachment == null) {
            arrayList.add(getString(C8207R.string.grouplist_Delete));
        } else {
            m55980Y9(arrayList, attachment);
            arrayList.add(getString(C8207R.string.grouplist_forward));
            contentCover = attachmentCover;
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        if (attachment == null) {
            if (zM55985ea) {
                attachment = topic.getAttachment().get(0);
            } else if (topic.getGroup() != null) {
                attachment = C13449m.m51853n(topic);
            }
        }
        C10889k c10889k = new C10889k();
        c10889k.m41503c(this.f50126D, arrayList, new C14525q(attachment, topic));
        PopupWindow popupWindowM41502b = c10889k.m41502b();
        this.f50132J = popupWindowM41502b;
        popupWindowM41502b.setOnDismissListener(new C14526r(contentCover));
        contentCover.setVisibility(0);
        c10889k.m41505e(this.f50126D, mItemView);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f50126D = getActivity();
        C14108f0.m54197h().m54201A(this.f50134L);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topic_userstab, container, false);
        EventBus.getDefault().register(this);
        this.f50151u = (TopicRecycleViewModel) new ViewModelProvider(this).get(TopicRecycleViewModel.class);
        if (!m55982aa()) {
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        initView(viewInflate);
        m55984ca();
        Group group = this.f50139i;
        if (group != null) {
            m55983ba(group.getBbsid(), "");
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Subscribe
    public void onRefreshData(C40753p event) {
        if (!event.m165598a().equals(C40753p.f148410i) && !event.m165598a().equals(C40753p.f148411j)) {
            return;
        }
        m55999oa(this.f50139i.getBbsid(), "");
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

    /* renamed from: ra */
    public void m56022ra() {
        if (m55986fa()) {
            this.f50148r.clear();
        } else {
            int size = this.f50147q.size();
            int i11 = this.f50143m;
            if (size >= i11) {
                this.f50148r.clear();
                for (int i12 = 0; i12 < this.f50147q.size(); i12++) {
                    if (i12 < i11) {
                        this.f50148r.add(this.f50147q.get(i12));
                    }
                }
                C6518a.m23606k(this.f50126D, getString(C8207R.string.group_choose_max_count, Integer.valueOf(this.f50143m))).m23623s();
            } else {
                this.f50148r.clear();
                this.f50148r.addAll(this.f50147q);
            }
        }
        m55995ma();
        this.f50149s.notifyDataSetChanged();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
    }
}
