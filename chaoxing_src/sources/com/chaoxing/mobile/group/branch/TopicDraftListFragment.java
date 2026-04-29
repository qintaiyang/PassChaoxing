package com.chaoxing.mobile.group.branch;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.loader.app.LoaderManager;
import ax.C2815a;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicHistory;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.dao.C14150l;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.TopicSubListAdapter;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import ne.C37914j;
import p1063wv.C41243d;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicDraftListFragment extends BaseSearchFragment implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: K */
    public static final int f47725K = 599;

    /* renamed from: L */
    public static final int f47726L = 679;

    /* renamed from: M */
    public static Executor f47727M = C10881c.m41487g();

    /* renamed from: N */
    public static final int f47728N = 5;

    /* renamed from: O */
    public static final int f47729O = 80;

    /* renamed from: A */
    public C24207u f47730A;

    /* renamed from: B */
    public C16694s1 f47731B;

    /* renamed from: D */
    public LoaderManager f47733D;

    /* renamed from: E */
    public Group f47734E;

    /* renamed from: J */
    public C21127j f47739J;

    /* renamed from: h */
    public Activity f47740h;

    /* renamed from: i */
    public View f47741i;

    /* renamed from: j */
    public SwipeListView f47742j;

    /* renamed from: k */
    public TopicSubListAdapter f47743k;

    /* renamed from: l */
    public int f47744l;

    /* renamed from: m */
    public View f47745m;

    /* renamed from: n */
    public View f47746n;

    /* renamed from: o */
    public TextView f47747o;

    /* renamed from: p */
    public Bundle f47748p;

    /* renamed from: q */
    public int f47749q;

    /* renamed from: r */
    public CToolbar f47750r;

    /* renamed from: s */
    public ActionView f47751s;

    /* renamed from: t */
    public ActionView f47752t;

    /* renamed from: u */
    public ActionView f47753u;

    /* renamed from: v */
    public AppCompatTextView f47754v;

    /* renamed from: w */
    public List<Topic> f47755w;

    /* renamed from: x */
    public String f47756x;

    /* renamed from: y */
    public String f47757y;

    /* renamed from: z */
    public C14150l f47758z;

    /* renamed from: C */
    public C13943r f47732C = new C13943r();

    /* renamed from: F */
    public boolean f47735F = false;

    /* renamed from: G */
    public Handler f47736G = new HandlerC13934i();

    /* renamed from: H */
    public TopicSubListAdapter.InterfaceC15631e0 f47737H = new C13937l();

    /* renamed from: I */
    public CToolbar.InterfaceC8173c f47738I = new C13941p();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$a */
    public class C13926a implements PullToRefreshListView.InterfaceC26152c {
        public C13926a() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            TopicDraftListFragment.this.m53665P9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$b */
    public class C13927b implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (TopicDraftListFragment.this.f27010f == null || scrollState == 0) {
                return;
            }
            C8162a.m31301a(TopicDraftListFragment.this.getActivity().getCurrentFocus());
        }

        public C13927b() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$c */
    public class RunnableC13928c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$c$a */
        public class a extends C2815a<List<TopicTagsInfo>> {
            public a() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$c$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ArrayList val$arrayList;

            public b(final ArrayList val$arrayList) {
                this.val$arrayList = val$arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicDraftListFragment.this.f47742j.m107125i();
                TopicDraftListFragment.this.f47741i.setVisibility(8);
                TopicDraftListFragment.this.f47755w.clear();
                TopicDraftListFragment.this.f47755w.addAll(this.val$arrayList);
                TopicDraftListFragment.this.f47743k.notifyDataSetChanged();
                TopicDraftListFragment.this.m53643Q9();
                TopicDraftListFragment.this.m53671Z9();
                TopicDraftListFragment.this.m53670Y9();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$c$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicDraftListFragment.this.f47742j.m107125i();
                TopicDraftListFragment.this.f47741i.setVisibility(8);
                TopicDraftListFragment.this.f47755w.clear();
                TopicDraftListFragment.this.f47743k.notifyDataSetChanged();
                TopicDraftListFragment.this.m53671Z9();
                TopicDraftListFragment.this.m53670Y9();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC13928c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<Attachment> arrayList;
            NBSRunnableInstrumentation.preRunMethod(this);
            List<TopicHistory> listM54472l = TopicDraftListFragment.this.f47758z.m54472l(AccountManager.m97946E().m97969F().getUid(), TopicDraftListFragment.this.f47756x, TopicDraftListFragment.this.f47757y);
            ArrayList arrayList2 = new ArrayList();
            if (listM54472l != null && !listM54472l.isEmpty()) {
                for (TopicHistory topicHistory : listM54472l) {
                    Topic topic = new Topic();
                    topic.setUuid(topicHistory.getUuid());
                    topic.setBbsid(TopicDraftListFragment.this.f47757y);
                    topic.setTitle(topicHistory.getTitle());
                    Group group = new Group();
                    group.setId(TopicDraftListFragment.this.f47756x);
                    group.setBbsid(TopicDraftListFragment.this.f47757y);
                    topic.setGroup(group);
                    topic.setCreate_puid(AccountManager.m97946E().m97969F().getPuid());
                    if (!TextUtils.isEmpty(AccountManager.m97946E().m97969F().getUid())) {
                        topic.setCreaterId(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
                    }
                    topic.setPhoto(AccountManager.m97946E().m97969F().getPic());
                    topic.setCreate_time(topicHistory.getCreateTime());
                    topic.setUpdate_time(topicHistory.getUpdateTime());
                    topic.setContent(topicHistory.getContent());
                    topic.setCreaterName(AccountManager.m97946E().m97969F().getName());
                    if (topicHistory.getIsRtf() == 1) {
                        EditorData editorData = new EditorData();
                        editorData.setId(topicHistory.getUuid());
                        editorData.setContent(topicHistory.getRtfContent());
                        editorData.setTitle(topicHistory.getTitle());
                        editorData.setNoteContent(topicHistory.getNoteContent());
                        topic.setEditorData(editorData);
                    }
                    String attachments = topicHistory.getAttachments();
                    if (!TextUtils.isEmpty(attachments)) {
                        arrayList = C37914j.m156011c(attachments);
                    } else {
                        arrayList = null;
                    }
                    Attachment attachmentM53667T9 = TopicDraftListFragment.this.m53667T9(arrayList, topicHistory);
                    if (attachmentM53667T9 != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        arrayList.add(attachmentM53667T9);
                    }
                    if (!TextUtils.isEmpty(topicHistory.getNoteContent())) {
                        ContentItems contentItems = new ContentItems(TopicDraftListFragment.this.f47740h);
                        contentItems.setContentText(topicHistory.getNoteContent());
                        ArrayList<NoteImage> allNoteImages = contentItems.getAllNoteImages();
                        if (allNoteImages != null && !allNoteImages.isEmpty()) {
                            ArrayList arrayList3 = new ArrayList();
                            for (NoteImage noteImage : allNoteImages) {
                                TopicImage topicImage = new TopicImage();
                                topicImage.setLocalPath(noteImage.getLocalPath());
                                topicImage.setImgUrl(noteImage.getImgUrl());
                                topicImage.setHeight(noteImage.getHeight());
                                topicImage.setWidth(noteImage.getWidth());
                                topicImage.setCode(noteImage.getCode());
                                topicImage.setPosition(noteImage.getPosition());
                                topicImage.setLitimg(noteImage.getLitimg());
                                topicImage.setLitWidth(noteImage.getLitWidth());
                                topicImage.setLitHeight(noteImage.getLitHeight());
                                topicImage.setUploadOriginal(noteImage.isUploadOriginal());
                                arrayList3.add(topicImage);
                            }
                            topic.setContent_imgs(arrayList3);
                        }
                    }
                    topic.setTags(topicHistory.getTags());
                    topic.setAttachment(arrayList);
                    topic.setAlreadlyRead(0);
                    String label_list = topicHistory.getLabel_list();
                    if (!TextUtils.isEmpty(label_list)) {
                        List list = (List) C41243d.m166798a().m107936s(label_list, new a().m2969g());
                        List<TopicTagsInfo> circleLabel = TopicDraftListFragment.this.f47734E.getCircleLabel();
                        ArrayList arrayList4 = new ArrayList();
                        if (circleLabel != null && !circleLabel.isEmpty()) {
                            for (int i11 = 0; i11 < circleLabel.size(); i11++) {
                                TopicTagsInfo topicTagsInfo = circleLabel.get(i11);
                                if (list != null && !list.isEmpty()) {
                                    for (int i12 = 0; i12 < list.size(); i12++) {
                                        TopicTagsInfo topicTagsInfo2 = (TopicTagsInfo) list.get(i12);
                                        if (TextUtils.equals(topicTagsInfo.getUuid(), topicTagsInfo2.getUuid())) {
                                            arrayList4.add(topicTagsInfo2);
                                        }
                                    }
                                }
                            }
                            topic.setLabel(arrayList4);
                        } else {
                            topic.setLabel(new ArrayList());
                        }
                    }
                    arrayList2.add(topic);
                }
                TopicDraftListFragment.this.f47736G.post(new b(arrayList2));
            } else {
                TopicDraftListFragment.this.f47736G.post(new c());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$d */
    public class RunnableC13929d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13929d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicDraftListFragment.this.f47742j.m107075z(true, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$e */
    public class RunnableC13930e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13930e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicDraftListFragment.this.f47742j.m107074y();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$f */
    public class C13931f implements C21127j.b {
        public C13931f() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            TopicDraftListFragment.this.f47743k.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$g */
    public class DialogInterfaceOnClickListenerC13932g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47763a;

        public DialogInterfaceOnClickListenerC13932g(final Topic val$topic) {
            this.f47763a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException {
            TopicDraftListFragment.this.m53662J9(this.f47763a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$h */
    public class DialogInterfaceOnClickListenerC13933h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13933h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException {
            TopicDraftListFragment.this.m53663K9();
            TopicDraftListFragment.this.m53671Z9();
            TopicDraftListFragment.this.m53670Y9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$i */
    public class HandlerC13934i extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC13934i() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 5 && TopicDraftListFragment.this.f47743k != null) {
                TopicDraftListFragment.this.f47743k.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$j */
    public class ViewOnClickListenerC13935j implements View.OnClickListener {
        public ViewOnClickListenerC13935j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicDraftListFragment.this.m53646X9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$k */
    public class C13936k implements PullToRefreshListView.InterfaceC26152c {
        public C13936k() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            TopicDraftListFragment.this.m53665P9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$l */
    public class C13937l implements TopicSubListAdapter.InterfaceC15631e0 {
        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: a */
        public CourseGroupClassItem mo53673a() {
            return null;
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: d */
        public boolean mo53676d(Topic item) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: i */
        public boolean mo53681i(Topic item) {
            return false;
        }

        public C13937l() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: e */
        public void mo53677e(String puId) {
            TopicDraftListFragment.this.m53672j8(puId);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: f */
        public void mo53678f(View itemView, View viewCover, Topic item) {
            TopicDraftListFragment.this.m53666S9(item, itemView, viewCover);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: g */
        public UserFlower mo53679g(Topic topic) {
            return TopicDraftListFragment.this.m53664N9(topic.getCreate_puid());
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: k */
        public void mo53683k(Topic item, View pView) {
            if (item.getEditorData() != null) {
                Intent intent = new Intent(TopicDraftListFragment.this.getActivity(), (Class<?>) CreateTopicActivityNew.class);
                Bundle bundle = new Bundle();
                bundle.putParcelable(CreateTopicActivityNew.f51311b1, TopicDraftListFragment.this.f47734E);
                C12265d.m47318b().m47322e("topic", item);
                bundle.putInt("from", C10883e.f36862j0);
                intent.putExtra("args", bundle);
                TopicDraftListFragment.this.startActivityForResult(intent, 65298);
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: b */
        public void mo53674b(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: c */
        public void mo53675c(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: j */
        public void mo53682j(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: l */
        public void mo53684l(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: m */
        public void mo53685m(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: q */
        public void mo53686q(Topic topic, boolean checked) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicSubListAdapter.InterfaceC15631e0
        /* renamed from: h */
        public void mo53680h(View parentView, final Topic item, final Attachment attachment) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$m */
    public class C13938m implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f47769a;

        public C13938m(final View val$viewCover) {
            this.f47769a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f47769a.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$n */
    public class ViewOnClickListenerC13939n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f47771a;

        /* renamed from: b */
        public final /* synthetic */ Topic f47772b;

        public ViewOnClickListenerC13939n(final PopupWindow val$pw, final Topic val$topic) {
            this.f47771a = val$pw;
            this.f47772b = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f47771a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f47771a.dismiss();
            }
            TopicDraftListFragment.this.m53669W9(this.f47772b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$o */
    public class ViewOnTouchListenerC13940o implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ int f47774a;

        /* renamed from: b */
        public final /* synthetic */ int f47775b;

        /* renamed from: c */
        public final /* synthetic */ PopupWindow f47776c;

        public ViewOnTouchListenerC13940o(final int val$finalW, final int val$finalH, final PopupWindow val$pw) {
            this.f47774a = val$finalW;
            this.f47775b = val$finalH;
            this.f47776c = val$pw;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int x11 = (int) event.getX();
            int y11 = (int) event.getY();
            int i11 = this.f47774a;
            int i12 = this.f47775b;
            if (event.getAction() == 0 && (x11 < 0 || x11 >= i11 || y11 < 0 || y11 >= i12)) {
                PopupWindow popupWindow = this.f47776c;
                if (popupWindow != null && popupWindow.isShowing()) {
                    this.f47776c.dismiss();
                }
                return true;
            }
            if (event.getAction() == 4) {
                PopupWindow popupWindow2 = this.f47776c;
                if (popupWindow2 != null && popupWindow2.isShowing()) {
                    this.f47776c.dismiss();
                }
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$p */
    public class C13941p implements CToolbar.InterfaceC8173c {
        public C13941p() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == TopicDraftListFragment.this.f47750r.getLeftAction()) {
                if (TopicDraftListFragment.this.f47735F) {
                    TopicDraftListFragment.this.f47740h.setResult(3);
                }
                TopicDraftListFragment.this.f47740h.onBackPressed();
            } else if (actionView == TopicDraftListFragment.this.f47750r.getRightAction2()) {
                TopicDraftListFragment.this.m53668V9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$q */
    public class RunnableC13942q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13942q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicDraftListFragment.this.f47742j.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicDraftListFragment$r */
    public class C13943r implements C16694s1.c {
        public C13943r() {
        }

        @Override // com.chaoxing.mobile.live.C16694s1.c
        public void onUpdate() {
            TopicDraftListFragment.this.f47743k.notifyDataSetChanged();
        }
    }

    /* renamed from: K9 */
    public final void m53663K9() throws InterruptedException {
        this.f47735F = true;
        this.f47758z.m54462C(AccountManager.m97946E().m97969F().getUid(), this.f47756x, this.f47757y);
        this.f47755w.clear();
        this.f47743k.notifyDataSetChanged();
        m53670Y9();
    }

    /* renamed from: L9 */
    private List<String> m53640L9() {
        ArrayList arrayList = new ArrayList();
        List<Topic> list = this.f47755w;
        if (list != null) {
            Iterator<Topic> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getCreate_puid());
            }
        }
        return arrayList;
    }

    /* renamed from: O9 */
    private long m53642O9(File file) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        int duration;
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(file.getPath());
            mediaPlayer.prepare();
            duration = mediaPlayer.getDuration() / 1000;
        } catch (IOException e11) {
            e11.printStackTrace();
            duration = 0;
        }
        return duration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m53643Q9() {
        if (this.f47739J == null) {
            C21127j c21127j = new C21127j(getActivity(), this.f47733D);
            this.f47739J = c21127j;
            c21127j.m83501h(new C13931f());
        }
        this.f47739J.m83500g(this, m53640L9());
    }

    /* renamed from: R9 */
    public static TopicDraftListFragment m53644R9(Bundle args) {
        TopicDraftListFragment topicDraftListFragment = new TopicDraftListFragment();
        topicDraftListFragment.setArguments(args);
        return topicDraftListFragment;
    }

    /* renamed from: U9 */
    private void m53645U9() {
        this.f47742j.setOnRefreshListener(new C13926a());
        this.f47742j.setOnScrollListener(new C13927b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m53646X9() {
        SwipeListView swipeListView = this.f47742j;
        if (swipeListView != null) {
            int firstVisiblePosition = swipeListView.getFirstVisiblePosition();
            int lastVisiblePosition = this.f47742j.getLastVisiblePosition();
            if (firstVisiblePosition == 0) {
                return;
            }
            if (lastVisiblePosition > 10) {
                this.f47742j.setSelection(10);
            }
            this.f47742j.postDelayed(new RunnableC13942q(), 20L);
        }
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f47750r = cToolbar;
        this.f47754v = cToolbar.getTitleView();
        this.f47751s = this.f47750r.getLeftAction();
        ActionView rightAction = this.f47750r.getRightAction();
        this.f47752t = rightAction;
        rightAction.setVisibility(0);
        ActionView rightAction2 = this.f47750r.getRightAction2();
        this.f47753u = rightAction2;
        rightAction2.setVisibility(8);
        this.f47750r.setOnActionClickListener(this.f47738I);
        this.f47750r.setOnClickListener(new ViewOnClickListenerC13935j());
        if (this.f27009e) {
            this.f47750r.setVisibility(8);
        } else {
            this.f47750r.setVisibility(0);
        }
        this.f47741i = view.findViewById(C8207R.id.viewLoading);
        this.f47745m = view.findViewById(C8207R.id.vg_no_list_tip);
        this.f47746n = view.findViewById(C8207R.id.tv_no_data_arrow);
        this.f47752t.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_write_topic_24dp, 0, 0, 0);
        this.f47754v.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f47753u.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f47752t.setVisibility(8);
        this.f47753u.setVisibility(0);
        this.f47753u.setText(C8207R.string.common_clear);
        this.f47754v.setText(getString(C8207R.string.comment_draftbox));
        SwipeListView swipeListView = (SwipeListView) view.findViewById(C8207R.id.lvTopic);
        this.f47742j = swipeListView;
        swipeListView.setFooterBackground(-657672);
        this.f47742j.setFooterPaddingBottom((int) C6514d.m23592a(this.f47740h, 8.0f));
        this.f47742j.mo107119c();
        this.f47742j.setOnRefreshListener(new C13936k());
        m53645U9();
        this.f47735F = false;
        TopicSubListAdapter topicSubListAdapter = new TopicSubListAdapter(this.f47740h, new ArrayList(), this.f47755w, new ArrayList(), this.f47730A, this.f47731B, null);
        this.f47743k = topicSubListAdapter;
        topicSubListAdapter.m60533C(this.f47734E);
        this.f47743k.m60532B(C10883e.f36862j0);
        this.f47743k.m60546P(this.f47737H);
        this.f47742j.setAdapter((BaseAdapter) this.f47743k);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f47747o = textView;
        textView.setText(getString(C8207R.string.comment_draftbox_emptyhint));
        this.f47742j.setOpenLongClickMod(true);
    }

    /* renamed from: J9 */
    public final void m53662J9(Topic topic) throws InterruptedException {
        List<Topic> list = this.f47755w;
        if (list != null && !list.isEmpty()) {
            int size = this.f47755w.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (TextUtils.equals(this.f47755w.get(size).getUuid(), topic.getUuid())) {
                    this.f47755w.remove(size);
                    break;
                }
                size--;
            }
        }
        TopicSubListAdapter topicSubListAdapter = this.f47743k;
        if (topicSubListAdapter != null) {
            topicSubListAdapter.notifyDataSetChanged();
        }
        m53671Z9();
        m53670Y9();
        this.f47735F = true;
        this.f47758z.m54463D(AccountManager.m97946E().m97969F().getUid(), this.f47756x, this.f47757y, topic.getUuid());
    }

    /* renamed from: N9 */
    public final UserFlower m53664N9(String puid) {
        C21127j c21127j = this.f47739J;
        if (c21127j == null) {
            return null;
        }
        return c21127j.m83497d(puid);
    }

    /* renamed from: P9 */
    public final void m53665P9() {
        this.f47741i.setVisibility(0);
        f47727M.execute(new RunnableC13928c());
    }

    /* renamed from: S9 */
    public final void m53666S9(final Topic topic, final View itemView, View viewCover) {
        if (topic == null) {
            return;
        }
        viewCover.setVisibility(0);
        View viewInflate = LayoutInflater.from(this.f47740h).inflate(C8207R.layout.pw_toolbar_3_2, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f47740h.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new C13938m(viewCover));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn0);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.line0);
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.line1);
        View viewFindViewById3 = viewInflate.findViewById(C8207R.id.line2);
        Button button2 = (Button) viewInflate.findViewById(C8207R.id.btn1);
        Button button3 = (Button) viewInflate.findViewById(C8207R.id.btn2);
        button3.setText(getString(C25727R.string.common_delete));
        button3.setOnClickListener(new ViewOnClickListenerC13939n(popupWindow, topic));
        Button button4 = (Button) viewInflate.findViewById(C8207R.id.btn3);
        button.setVisibility(0);
        button2.setVisibility(0);
        button3.setVisibility(0);
        viewFindViewById.setVisibility(0);
        viewFindViewById2.setVisibility(0);
        button4.setVisibility(0);
        viewFindViewById3.setVisibility(0);
        button.setVisibility(8);
        button2.setVisibility(8);
        viewFindViewById.setVisibility(8);
        viewFindViewById2.setVisibility(8);
        button4.setVisibility(8);
        viewFindViewById3.setVisibility(8);
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        popupWindow.setTouchInterceptor(new ViewOnTouchListenerC13940o(measuredWidth, measuredHeight, popupWindow));
        Rect rect = new Rect();
        if (itemView.getVisibility() == 0) {
            itemView.getGlobalVisibleRect(rect);
        }
        int i11 = (-measuredHeight) + rect.top;
        int iM23592a = (int) C6514d.m23592a(getContext(), 30.0f);
        if (i11 < iM23592a) {
            i11 = iM23592a;
        }
        popupWindow.showAtLocation(itemView, 48, 0, i11);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: V9 */
    public final void m53668V9() {
        new CustomerDialog(getActivity()).m24883z(C8207R.string.note_draft_clear_notice).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.comment_clear, new DialogInterfaceOnClickListenerC13933h()).show();
    }

    /* renamed from: W9 */
    public void m53669W9(final Topic topic) {
        new CustomerDialog(getActivity()).m24858C(getString(C8207R.string.note_draft_deletenoteinfo)).m24862G(C8207R.string.comment_cancle, null).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC13932g(topic)).show();
    }

    /* renamed from: Y9 */
    public final void m53670Y9() {
        if (this.f47755w.isEmpty()) {
            this.f47736G.postDelayed(new RunnableC13930e(), 1000L);
        } else {
            this.f47736G.postDelayed(new RunnableC13929d(), 1000L);
        }
    }

    /* renamed from: Z9 */
    public final void m53671Z9() {
        if (this.f47755w.size() > 0) {
            this.f47753u.setTextColor(-16737793);
            this.f47753u.setClickable(true);
            this.f47745m.setVisibility(8);
        } else {
            this.f47746n.setVisibility(8);
            this.f47753u.setTextColor(-10066330);
            this.f47753u.setClickable(false);
            this.f47745m.setVisibility(0);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        if (!this.f47735F) {
            return false;
        }
        this.f47740h.setResult(3);
        return false;
    }

    /* renamed from: M9 */
    private Attachment m53641M9(TopicHistory topicHistory) {
        if (!C26117w.m106867s(topicHistory.getTempAttachment_str())) {
            Attachment attachment = (Attachment) C41243d.m166798a().m107935r(topicHistory.getTempAttachment_str(), Attachment.class);
            if (attachment.getAttachmentType() == 26) {
                String local_Path = attachment.getAtt_voice().getLocal_Path();
                if (!C26117w.m106867s(local_Path)) {
                    File file = new File(local_Path);
                    if (file.exists() && file.length() > 0) {
                        attachment.getAtt_voice().setFileLength(file.length());
                        attachment.getAtt_voice().setVoiceLength(m53642O9(file));
                    }
                }
            }
            return attachment;
        }
        return null;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        m53665P9();
    }

    /* renamed from: T9 */
    public final Attachment m53667T9(ArrayList<Attachment> list_attachment, TopicHistory topicHistory) {
        Attachment attachmentM53641M9 = m53641M9(topicHistory);
        if (topicHistory.getIsRtf() == 1) {
            if (attachmentM53641M9 != null) {
                if (list_attachment == null) {
                    list_attachment = new ArrayList<>();
                }
                list_attachment.add(attachmentM53641M9);
                return attachmentM53641M9;
            }
        } else if (attachmentM53641M9 != null) {
            if (list_attachment == null) {
                list_attachment = new ArrayList<>();
            }
            list_attachment.add(attachmentM53641M9);
            topicHistory.setTempAttachment_str(null);
            topicHistory.setTempAttachment(null);
            topicHistory.setAttachments(C41243d.m166798a().m107913D(list_attachment));
            this.f47758z.m54461B(topicHistory);
        }
        return attachmentM53641M9;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            fragmentManager.getBackStackEntryCount();
        }
        return true;
    }

    /* renamed from: j8 */
    public void m53672j8(String uId) {
        Intent intentM101054a = C24702w.m101054a(getContext(), uId + "");
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getArguments().getParcelable("clazzData");
        if (chatCourseInfo != null) {
            intentM101054a.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM101054a.putExtra("clazzData", chatCourseInfo);
        }
        startActivity(intentM101054a);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment
    /* renamed from: j9 */
    public void mo31676j9(Button btnSubmit, int selCount) {
        super.mo31676j9(btnSubmit, selCount);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m53665P9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65298 && resultCode == 80) {
            m53665P9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f47740h = activity;
        this.f47755w = new ArrayList();
        this.f47748p = getArguments();
        this.f47733D = getLoaderManager();
        this.f47731B = new C16694s1(this.f47740h, this.f47732C);
        this.f47758z = C14150l.m54459n(this.f47740h);
        this.f47730A = C24207u.m98746M(this.f47740h);
        this.f47749q = this.f47748p.getInt(C10883e.f36843a);
        Group group = (Group) this.f47748p.getParcelable(CreateTopicActivityNew.f51311b1);
        this.f47734E = group;
        if (group != null) {
            this.f47756x = group.getId();
            this.f47757y = this.f47734E.getBbsid();
        }
        this.f47744l = (int) ((C6515e.m23596a(activity).getWidth() - C6514d.m23592a(activity, 36.0f)) / 3.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notebook_result_list, container, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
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

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
