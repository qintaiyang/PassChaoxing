package com.chaoxing.mobile.group.participate;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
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
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.TopicRootAdapter;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.TopicDeleteCauseFragment;
import com.chaoxing.mobile.group.topic.TopicFolderListActivity;
import com.chaoxing.mobile.group.viewmodel.TopicReleasedModel;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm.C35164d;
import p1122yh.C41638e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReleasedFragment extends BaseFragment {

    /* renamed from: F */
    public static final int f48996F = 4065;

    /* renamed from: G */
    public static final int f48997G = 4072;

    /* renamed from: D */
    public Topic f49001D;

    /* renamed from: E */
    public Topic f49002E;

    /* renamed from: e */
    public Group f49003e;

    /* renamed from: f */
    public SwipeRecyclerView f49004f;

    /* renamed from: g */
    public TopicRootAdapter f49005g;

    /* renamed from: h */
    public ListFooter f49006h;

    /* renamed from: i */
    public View f49007i;

    /* renamed from: j */
    public View f49008j;

    /* renamed from: k */
    public TextView f49009k;

    /* renamed from: l */
    public Context f49010l;

    /* renamed from: m */
    public TopicReleasedModel f49011m;

    /* renamed from: s */
    public C16694s1 f49017s;

    /* renamed from: w */
    public PopupWindow f49021w;

    /* renamed from: x */
    public TopicTagsInfo f49022x;

    /* renamed from: y */
    public UserAuth f49023y;

    /* renamed from: z */
    public CourseGroupClassItem f49024z;

    /* renamed from: n */
    public long f49012n = 0;

    /* renamed from: o */
    public List<Topic> f49013o = new ArrayList();

    /* renamed from: p */
    public ArrayList<TopicFolder> f49014p = new ArrayList<>();

    /* renamed from: q */
    public ArrayList<Topic> f49015q = new ArrayList<>();

    /* renamed from: r */
    public int f49016r = 0;

    /* renamed from: t */
    public boolean f49018t = false;

    /* renamed from: u */
    public Handler f49019u = new Handler();

    /* renamed from: v */
    public boolean f49020v = false;

    /* renamed from: A */
    public View.OnClickListener f48998A = new ViewOnClickListenerC14206h();

    /* renamed from: B */
    public TopicRootAdapter.InterfaceC13957c0 f48999B = new C14208j();

    /* renamed from: C */
    public C16694s1.c f49000C = new C14209k();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$a */
    public class C14199a implements C14108f0.h {
        public C14199a() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.h
        /* renamed from: a */
        public void mo53936a(Topic topic) {
            ReleasedFragment.this.f49007i.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.h
        /* renamed from: b */
        public void mo53937b(Topic topic, Result result) {
            if (result.getStatus() == 1) {
                if (topic.getTop() == 0) {
                    topic.setTop(1);
                    C14108f0.m54197h().m54205E(topic);
                } else {
                    topic.setTop(0);
                    C14108f0.m54197h().m54209d(topic);
                }
            }
            if (ReleasedFragment.this.getActivity() != null && !ReleasedFragment.this.getActivity().isFinishing() && ReleasedFragment.this.isAdded() && !ReleasedFragment.this.isDetached()) {
                ReleasedFragment.this.f49007i.setVisibility(8);
                if (result.getStatus() == 0) {
                    C6518a.m23606k(ReleasedFragment.this.getActivity(), result.getMessage()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$b */
    public class DialogInterfaceOnClickListenerC14200b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49026a;

        public DialogInterfaceOnClickListenerC14200b(final CustomerDialog val$cd) {
            this.f49026a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49026a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$c */
    public class DialogInterfaceOnClickListenerC14201c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f49028a;

        public DialogInterfaceOnClickListenerC14201c(final Topic val$topic) {
            this.f49028a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            ReleasedFragment.this.m54869R9(this.f49028a, "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$d */
    public class C14202d implements C14108f0.h {
        public C14202d() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.h
        /* renamed from: a */
        public void mo53936a(Topic topic) {
            ReleasedFragment.this.f49007i.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.h
        /* renamed from: b */
        public void mo53937b(Topic topic, Result result) {
            if (result.getStatus() == 1) {
                C14108f0.m54197h().m54212g(topic);
                ReleasedFragment.this.m54867P9();
            }
            if (ReleasedFragment.this.getActivity() != null && !ReleasedFragment.this.getActivity().isFinishing() && ReleasedFragment.this.isAdded() && !ReleasedFragment.this.isDetached()) {
                ReleasedFragment.this.f49007i.setVisibility(8);
                if (result.getStatus() == 0) {
                    C6518a.m23606k(ReleasedFragment.this.getActivity(), result.getMessage()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$e */
    public class C14203e implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f49031a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$e$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(ReleasedFragment.this.getContext(), message).m23623s();
            }
        }

        public C14203e(final Attachment val$attachment) {
            this.f49031a = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(ReleasedFragment.this.getContext()).m39680s(ReleasedFragment.this.getContext(), this.f49031a, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$f */
    public class C14204f extends RecyclerView.OnScrollListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 1) {
                C6414o.m23258P();
            }
            ReleasedFragment.this.m54882ea();
        }

        public C14204f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            if (dy2 != 0 && ReleasedFragment.this.f49021w != null) {
                ReleasedFragment.this.f49021w.dismiss();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$g */
    public class C14205g implements ListFooter.InterfaceC26135b {
        public C14205g() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            ReleasedFragment.this.m54877Z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$h */
    public class ViewOnClickListenerC14206h implements View.OnClickListener {
        public ViewOnClickListenerC14206h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            view.getId();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$i */
    public class C14207i implements Observer<C32518b<TData<TopicListLong>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$i$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ReleasedFragment.this.m54882ea();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14207i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<TopicListLong>> tDataApiResponse) {
            if (!tDataApiResponse.m132375f() && tDataApiResponse.f125855c.getResult() == 1) {
                C6335d.m22919d().mo22905d("ReleasedFragment", tDataApiResponse.f125855c.getData().getList().toString());
                if (ReleasedFragment.this.f49012n == 0) {
                    ReleasedFragment.this.f49015q.clear();
                }
                List<Topic> list = tDataApiResponse.f125855c.getData().getList();
                if (list == null || list.isEmpty()) {
                    ReleasedFragment.this.m54867P9();
                    return;
                }
                ReleasedFragment.this.f49015q.addAll(list);
                ReleasedFragment.this.f49016r = tDataApiResponse.f125855c.getData().getLastPage();
                ReleasedFragment.this.f49012n = tDataApiResponse.f125855c.getData().getLastValue();
                if (ReleasedFragment.this.f49005g != null) {
                    ReleasedFragment.this.f49005g.notifyDataSetChanged();
                }
                if (ReleasedFragment.this.f49016r != 1) {
                    ReleasedFragment.this.f49006h.setLoadEnable(true);
                    ReleasedFragment.this.f49006h.m107021g();
                } else {
                    ReleasedFragment.this.f49006h.setLoadEnable(true);
                    ReleasedFragment.this.f49006h.m107019e();
                    ReleasedFragment.this.f49019u.postDelayed(new a(), 100L);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$j */
    public class C14208j implements TopicRootAdapter.InterfaceC13957c0 {

        /* renamed from: a */
        public CourseGroupClassItem f49038a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$j$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ CustomerDialog f49040a;

            public a(final CustomerDialog val$cd) {
                this.f49040a = val$cd;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                this.f49040a.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$j$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: d */
        public boolean mo53748d(Topic item) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: e */
        public boolean mo53749e() {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: f */
        public boolean mo53750f() {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: i */
        public boolean mo53753i(TopicFolder item) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: p */
        public boolean mo53760p() {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: r */
        public boolean mo53762r(View itemView, TopicFolder folder) {
            return true;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: s */
        public boolean mo53763s(Topic topic, TopicFolder folder) {
            return false;
        }

        public C14208j() {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: a */
        public CourseGroupClassItem mo53745a() {
            return this.f49038a;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: c */
        public void mo53747c(Topic topic) {
            if (C33960f.m137136l(ReleasedFragment.this.f49010l)) {
                C14108f0.m54197h().m54223v(ReleasedFragment.this.getActivity(), topic);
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
            ReleasedFragment.this.f49005g.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: g */
        public void mo53751g(Topic topic, boolean isTopTopic, View pView) {
            Topic topic2;
            if (ReleasedFragment.this.f49018t || C33960f.m137133i()) {
                return;
            }
            if (topic.isActiveTopic() && isTopTopic) {
                C41638e.m168611b().m168614d(ReleasedFragment.this.getActivity(), topic.getAttachment().get(0));
                topic2 = topic;
            } else {
                topic2 = topic;
                C14108f0.m54197h().m54219r(ReleasedFragment.this.getActivity(), ReleasedFragment.this.f49003e, topic2, ReleasedFragment.this.f49014p, 0, true, 0, this.f49038a, (ChatCourseInfo) ReleasedFragment.this.getArguments().getParcelable("clazzData"));
            }
            if (topic2.getAlreadlyRead() == 1) {
                if (isTopTopic) {
                    ReleasedFragment.this.m54868Q9(topic2);
                } else {
                    ReleasedFragment.this.m54885ha(topic2);
                }
            }
            topic2.setAlreadlyRead(0);
            ReleasedFragment.this.f49005g.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: l */
        public void mo53756l(Topic topic) {
            ReleasedFragment.this.m54880ca(topic);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: m */
        public void mo53757m(Topic topic) {
            ReleasedFragment.this.m54865N9(topic.getCreate_puid(), false);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: n */
        public boolean mo53758n(View mItemView, View contentCover, View attachmentCover, Topic topic) {
            if (ReleasedFragment.this.f49018t) {
                return false;
            }
            return ReleasedFragment.this.m54890ka(mItemView, contentCover, attachmentCover, topic, null);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: o */
        public void mo53759o(String userpuId) {
            ReleasedFragment.this.m54906j8(userpuId);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: v */
        public void mo53766v(TopicFolder folder) throws Resources.NotFoundException {
            if (ReleasedFragment.this.f49003e == null || ReleasedFragment.this.f49003e.getGroupAuth() == null || ReleasedFragment.this.f49003e.getGroupAuth().getAddMem() != 1) {
                return;
            }
            String string = ReleasedFragment.this.getResources().getString(C8207R.string.comment__delete_message3);
            CustomerDialog customerDialog = new CustomerDialog(ReleasedFragment.this.getActivity());
            customerDialog.m24858C(string);
            customerDialog.m24864I(ReleasedFragment.this.getString(C8207R.string.topiclist_code_Cancel), new a(customerDialog));
            customerDialog.m24869N(ReleasedFragment.this.getString(C8207R.string.topiclist_code_Delete), new b());
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: b */
        public void mo53746b(Topic topic) {
            C14108f0.m54197h().m54221t(ReleasedFragment.this.getActivity(), ReleasedFragment.this.f49003e, topic, ReleasedFragment.this.f49014p, this.f49038a, 9);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: j */
        public void mo53754j(Topic topic, boolean isTopTopic) {
            if (C33960f.m137133i()) {
                return;
            }
            if (topic.isActiveTopic() && isTopTopic) {
                C41638e.m168611b().m168614d(ReleasedFragment.this.getActivity(), topic.getAttachment().get(0));
            }
            topic.getAlreadlyRead();
            topic.setAlreadlyRead(0);
            ReleasedFragment.this.f49005g.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: h */
        public void mo53752h(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: t */
        public void mo53764t(TopicFolder folder) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: w */
        public void mo53767w(TopicFolder folder) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: u */
        public void mo53765u(TopicFolder folder, View pView) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: q */
        public void mo53761q(Topic topic, TopicFolder folder, boolean checked) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: k */
        public void mo53755k(View contentCover, View attachmentCover, Topic topic, Attachment attachment) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$k */
    public class C14209k implements C16694s1.c {
        public C14209k() {
        }

        @Override // com.chaoxing.mobile.live.C16694s1.c
        public void onUpdate() {
            ReleasedFragment.this.f49005g.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$l */
    public class C14210l implements C10889k.b {

        /* renamed from: a */
        public final /* synthetic */ Attachment f49044a;

        /* renamed from: b */
        public final /* synthetic */ Topic f49045b;

        public C14210l(final Attachment val$finalAttachment, final Topic val$topic) {
            this.f49044a = val$finalAttachment;
            this.f49045b = val$topic;
        }

        @Override // com.chaoxing.mobile.common.C10889k.b
        /* renamed from: a */
        public void mo41506a(PopupWindow pw2, String option) throws Resources.NotFoundException {
            pw2.dismiss();
            if (C26117w.m106852d(ReleasedFragment.this.getString(C8207R.string.forward_copy), option)) {
                if (ReleasedFragment.this.f49020v) {
                    C17351f.m67369e(ReleasedFragment.this.f49010l, this.f49044a);
                    return;
                }
                if (this.f49045b.getGroup() == null && ReleasedFragment.this.f49003e != null) {
                    this.f49045b.setGroup(ReleasedFragment.this.f49003e);
                }
                if (this.f49045b.getGroup() != null) {
                    C17351f.m67369e(ReleasedFragment.this.f49010l, C13449m.m51853n(this.f49045b));
                    return;
                }
                return;
            }
            if (C26117w.m106852d(ReleasedFragment.this.getString(C8207R.string.grouplist_forward), option)) {
                ReleasedFragment.this.m54888ja(this.f49044a, this.f49045b);
                return;
            }
            if (C26117w.m106852d(ReleasedFragment.this.getString(C8207R.string.save_to_cloud), option)) {
                ReleasedFragment.this.m54883fa(this.f49044a);
                return;
            }
            if (C26117w.m106852d(ReleasedFragment.this.getString(C8207R.string.topic_Report), option)) {
                C17351f.m67385u(ReleasedFragment.this.f49010l, this.f49044a);
                return;
            }
            if (C26117w.m106852d(option, ReleasedFragment.this.getString(C8207R.string.grouplist_Delete))) {
                ReleasedFragment.this.m54878aa(this.f49045b);
                return;
            }
            if (C26117w.m106852d(option, ReleasedFragment.this.getString(C8207R.string.grouplist_Top)) || C26117w.m106852d(option, ReleasedFragment.this.getString(C8207R.string.grouplist_Unpin))) {
                ReleasedFragment.this.m54881da(this.f49045b);
                return;
            }
            if (C26117w.m106852d(option, ReleasedFragment.this.getString(C8207R.string.grouplist_Move))) {
                ReleasedFragment.this.m54875X9(this.f49045b);
            } else if (C26117w.m106852d(option, ReleasedFragment.this.getString(C8207R.string.topiclist_code_Highlight)) || C26117w.m106852d(option, ReleasedFragment.this.getString(C8207R.string.topiclist_code_Dimmed))) {
                ReleasedFragment.this.m54879ba(this.f49045b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$m */
    public class C14211m implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f49047a;

        public C14211m(final View val$cover) {
            this.f49047a = val$cover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f49047a.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ReleasedFragment$n */
    public class C14212n implements C14108f0.h {
        public C14212n() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.h
        /* renamed from: a */
        public void mo53936a(Topic topic) {
            ReleasedFragment.this.f49007i.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.h
        /* renamed from: b */
        public void mo53937b(Topic topic, Result result) {
            if (result.getStatus() == 1) {
                if (topic.getChoice() == 0) {
                    topic.setChoice(1);
                    C14108f0.m54197h().m54203C(topic);
                } else {
                    topic.setChoice(0);
                    C14108f0.m54197h().m54203C(topic);
                }
            }
            if (ReleasedFragment.this.getActivity() != null && !ReleasedFragment.this.getActivity().isFinishing() && ReleasedFragment.this.isAdded() && !ReleasedFragment.this.isDetached()) {
                ReleasedFragment.this.f49007i.setVisibility(8);
                if (result.getStatus() == 0) {
                    C6518a.m23606k(ReleasedFragment.this.getActivity(), result.getMessage()).m23623s();
                }
            }
        }
    }

    /* renamed from: V9 */
    private boolean m54873V9(Group group) {
        return group != null && group.getStatus_join() == 1;
    }

    /* renamed from: O9 */
    private boolean m54866O9(Group group) {
        UserAuth userAuth = this.f49023y;
        return (userAuth == null || userAuth.getOperationAuth() == null || this.f49023y.getOperationAuth().getAdd() != 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m54867P9() {
        if (!this.f49014p.isEmpty() || !this.f49015q.isEmpty()) {
            this.f49009k.setVisibility(8);
        } else {
            m54886ia();
            this.f49009k.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m54868Q9(Topic topTopic) {
        Iterator<Topic> it = this.f49015q.iterator();
        while (it.hasNext()) {
            Topic next = it.next();
            if (topTopic.getId() == next.getId()) {
                next.setAlreadlyRead(0);
                return;
            }
        }
    }

    /* renamed from: U9 */
    private boolean m54872U9() {
        TopicTagsInfo topicTagsInfo = this.f49022x;
        return topicTagsInfo != null && C26117w.m106852d("choice-topic", topicTagsInfo.getUuid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m54875X9(Topic topic) {
        this.f49001D = topic;
        Intent intent = new Intent(getActivity(), (Class<?>) TopicFolderListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("topic", topic);
        bundle.putParcelable("courseGroupClassInfo", this.f49024z);
        bundle.putParcelable("group", this.f49003e);
        bundle.putParcelable("mfolder", null);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: Y9 */
    public static ReleasedFragment m54876Y9(Bundle args) {
        ReleasedFragment releasedFragment = new ReleasedFragment();
        releasedFragment.setArguments(args);
        return releasedFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m54877Z9() {
        this.f49011m.m61709c(AccountManager.m97946E().m97969F().getPuid(), this.f49003e.getBbsid()).observe(this, new C14207i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ea */
    public void m54882ea() {
        if (this.f49006h.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f49004f.getLayoutManager();
            if ((this.f49004f.getAdapter().getItemCount() - this.f49005g.m53738s().size()) - this.f49004f.getHeaderCount() > linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                this.f49006h.setLoadEnable(true);
                this.f49006h.m107019e();
                this.f49005g.m53715J(true);
            } else {
                this.f49005g.m53715J(false);
                this.f49006h.setLoadEnable(false);
            }
            this.f49005g.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m54885ha(Topic topic) {
        for (Topic topic2 : this.f49013o) {
            if (topic2.getId() == topic.getId()) {
                topic2.setAlreadlyRead(0);
                return;
            }
        }
    }

    /* renamed from: ia */
    private void m54886ia() {
        if (this.f49003e == null) {
            return;
        }
        if (m54872U9()) {
            C6784m.m24777m(this.f49009k, "暂无加精话题");
        } else {
            if (m54873V9(this.f49003e) && m54866O9(this.f49003e)) {
                return;
            }
            this.f49009k.setText("没有话题");
        }
    }

    private void initView(View view) {
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_topic);
        this.f49004f = swipeRecyclerView;
        swipeRecyclerView.setHasFixedSize(true);
        this.f49004f.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f49004f.addOnScrollListener(new C14204f());
        TopicRootAdapter topicRootAdapter = new TopicRootAdapter(getActivity(), this.f49013o, this.f49014p, this.f49015q);
        this.f49005g = topicRootAdapter;
        topicRootAdapter.m53721P(this.f49017s);
        this.f49005g.m53711F(this.f49018t);
        this.f49005g.m53723R(this.f48999B);
        ListFooter listFooter = new ListFooter(getActivity());
        this.f49006h = listFooter;
        listFooter.setOnLoadMoreListener(new C14205g());
        this.f49006h.setLoadEnable(false);
        this.f49005g.m53737p(this.f49006h);
        this.f49004f.setAdapter(this.f49005g);
        View viewFindViewById = view.findViewById(C8207R.id.loading_transparent);
        this.f49007i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f49008j = view.findViewById(C8207R.id.reload);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_prompt_message);
        this.f49009k = textView;
        textView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m54865N9(String puid, boolean remove) {
        ValidateFriendActivity.m100023s5(getActivity(), 4065, puid, remove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m54869R9(Topic topic, String reason) {
        C14108f0.m54197h().m54211f(getActivity(), this.f49003e, topic, reason, new C14202d());
    }

    /* renamed from: S9 */
    private void m54870S9(List<String> menus, Attachment attachment) {
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType != 29 && attachmentType != 18 && attachmentType != 38 && attachmentType != 26) {
            return;
        }
        menus.add(getString(C8207R.string.save_to_cloud));
    }

    /* renamed from: T9 */
    private void m54871T9() {
        m54877Z9();
    }

    /* renamed from: W9 */
    private boolean m54874W9(Topic topic) {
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
    /* renamed from: aa */
    public void m54878aa(final Topic topic) throws Resources.NotFoundException {
        String string;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (this.f49003e.getGroupAuth().getShowDelReason() == 1) {
            if (!TextUtils.equals(puid, topic.getCreate_puid() + "")) {
                this.f49002E = (Topic) C22765e0.m91329a(topic);
                Bundle bundle = new Bundle();
                bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f49003e);
                bundle.putBoolean("choiceModel", true);
                C8107h.m31050e(this, TopicDeleteCauseFragment.class, bundle, 4072);
                return;
            }
        }
        Group group = this.f49003e;
        if (group != null && group.getGroupAuth() != null && this.f49003e.getGroupAuth().getAddMem() == 1) {
            string = getResources().getString(C8207R.string.comment__delete_message3);
        } else {
            string = getResources().getString(C8207R.string.common_delete_remind);
        }
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(string);
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14200b(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC14201c(topic));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ba */
    public void m54879ba(Topic topic) {
        C14108f0.m54197h().m54202B(getActivity(), topic, new C14212n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ca */
    public void m54880ca(Topic topic) {
        Group group;
        if (topic.getGroup() == null && (group = this.f49003e) != null) {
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
    /* renamed from: da */
    public void m54881da(Topic topic) {
        C14108f0.m54197h().m54204D(getActivity(), topic, new C14199a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public void m54883fa(final Attachment attachment) {
        C10365p.m39541a(getContext(), new C14203e(attachment));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ja */
    public void m54888ja(Attachment attachment, Topic topic) {
        Group group;
        if (topic.getGroup() == null && (group = this.f49003e) != null) {
            topic.setGroup(group);
        }
        if (topic.getGroup() == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(1);
        sourceData.setTopic(topic);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C13449m.m51820J(getActivity(), 1, sourceData, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public boolean m54890ka(View mItemView, View contentCover, View attachmentCover, final Topic topic, Attachment attachment) {
        OperationAuth operationAuth;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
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
        if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), topic.getCreaterId() + "") && operationAuth.getDelete() != 1 && operationAuth.getDelTopicFromFolder() != 1) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (operationAuth.getTopSet() == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (operationAuth.getAddTopicToFolder() == 1 && !topic.isActiveTopic()) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (operationAuth.getAddTopicToFolder() == 1 && !topic.isActiveTopic()) {
            z14 = true;
        } else {
            z14 = false;
        }
        boolean zM54874W9 = m54874W9(topic);
        ArrayList arrayList = new ArrayList();
        if (attachment == null) {
            this.f49020v = false;
            arrayList.add(getString(C8207R.string.forward_copy));
            if (z12) {
                if (topic.getTop() == 1) {
                    arrayList.add(getString(C8207R.string.grouplist_Unpin));
                } else {
                    arrayList.add(getString(C8207R.string.grouplist_Top));
                }
            }
            if (z13) {
                arrayList.add(getString(C8207R.string.grouplist_Move));
            }
            if (z14) {
                if (topic.getChoice() == 1) {
                    arrayList.add(getString(C8207R.string.topiclist_code_Dimmed));
                } else {
                    arrayList.add(getString(C8207R.string.topiclist_code_Highlight));
                }
            }
            if (z11) {
                arrayList.add(getString(C8207R.string.grouplist_Delete));
            }
        } else {
            this.f49020v = true;
            arrayList.add(getString(C8207R.string.forward_copy));
            m54870S9(arrayList, attachment);
            arrayList.add(getString(C8207R.string.grouplist_forward));
            if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), topic.getCreaterId() + "") && C17351f.m67366b(attachment)) {
                arrayList.add(getString(C8207R.string.topic_Report));
            }
            contentCover = attachmentCover;
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        if (attachment == null) {
            if (zM54874W9) {
                attachment = topic.getAttachment().get(0);
            } else if (topic.getGroup() != null) {
                attachment = C13449m.m51853n(topic);
            }
        }
        C10889k c10889k = new C10889k();
        c10889k.m41503c(getActivity(), arrayList, new C14210l(attachment, topic));
        PopupWindow popupWindowM41502b = c10889k.m41502b();
        this.f49021w = popupWindowM41502b;
        popupWindowM41502b.setOnDismissListener(new C14211m(contentCover));
        contentCover.setVisibility(0);
        c10889k.m41505e(getActivity(), mItemView);
        return true;
    }

    /* renamed from: j8 */
    public void m54906j8(String userPuId) {
        Intent intentM101054a = C24702w.m101054a(getContext(), userPuId);
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getArguments().getParcelable("clazzData");
        if (chatCourseInfo != null) {
            intentM101054a.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM101054a.putExtra("clazzData", chatCourseInfo);
        }
        startActivityForResult(intentM101054a, 65027);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 4065) {
            if (resultCode == -1) {
                this.f49005g.notifyDataSetChanged();
            }
        } else if (requestCode == 4072 && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra("reasonName");
            Topic topic = this.f49002E;
            if (topic != null) {
                m54869R9(topic, stringExtra);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f49010l = context;
        this.f49017s = new C16694s1(getActivity(), this.f49000C);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this.f49003e = (Group) getArguments().getParcelable("group");
            this.f49024z = (CourseGroupClassItem) getArguments().getParcelable("courseGroupClassInfo");
        }
        this.f49011m = (TopicReleasedModel) new ViewModelProvider(this).get(TopicReleasedModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_released, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
        m54884ga();
        m54871T9();
    }

    /* renamed from: ga */
    private void m54884ga() {
    }
}
