package com.chaoxing.mobile.group.zhi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import bi.C2979d;
import ci.C3193a;
import ci.C3194b;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.NetworkUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.group.p230ui.TopicVideoReplyEditorFragment;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.group.widget.TopLayoutManager;
import com.chaoxing.mobile.group.zhi.bean.ReplyCountHeader;
import com.chaoxing.mobile.group.zhi.bean.ReplyInfoBean;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import e20.InterfaceC32703g;
import i20.InterfaceC33815h;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import l30.C37317b;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ZhiVideoCommentFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener, BaseReplyEditorFragment.InterfaceC14603t {

    /* renamed from: U */
    public static final int f57333U = 65281;

    /* renamed from: A */
    public LoadMoreFooter f57334A;

    /* renamed from: B */
    public Bundle f57335B;

    /* renamed from: C */
    public TopicDetailViewModel f57336C;

    /* renamed from: D */
    public TopicVideoReplyEditorFragment f57337D;

    /* renamed from: E */
    public VideoItem f57338E;

    /* renamed from: F */
    public ReplyInfoBean f57339F;

    /* renamed from: G */
    public int f57340G;

    /* renamed from: H */
    public int f57341H;

    /* renamed from: J */
    public boolean f57343J;

    /* renamed from: K */
    public long f57344K;

    /* renamed from: M */
    public ReplyInfoBean f57346M;

    /* renamed from: N */
    public ReplyInfoBean f57347N;

    /* renamed from: T */
    public InterfaceC16055q f57353T;

    /* renamed from: g */
    public Activity f57356g;

    /* renamed from: h */
    public Button f57357h;

    /* renamed from: i */
    public TextView f57358i;

    /* renamed from: j */
    public TextView f57359j;

    /* renamed from: k */
    public Button f57360k;

    /* renamed from: l */
    public View f57361l;

    /* renamed from: m */
    public TextView f57362m;

    /* renamed from: n */
    public View f57363n;

    /* renamed from: o */
    public ImageView f57364o;

    /* renamed from: p */
    public TextView f57365p;

    /* renamed from: q */
    public View f57366q;

    /* renamed from: r */
    public SmartRefreshLayout f57367r;

    /* renamed from: s */
    public SwipeRecyclerView f57368s;

    /* renamed from: t */
    public View f57369t;

    /* renamed from: u */
    public TopLayoutManager f57370u;

    /* renamed from: v */
    public ZhiVideoReplyAdapter f57371v;

    /* renamed from: x */
    public boolean f57373x;

    /* renamed from: z */
    public int f57375z;

    /* renamed from: e */
    public String f57354e = "topic_reply";

    /* renamed from: f */
    public Handler f57355f = new Handler();

    /* renamed from: w */
    public List<Parcelable> f57372w = new ArrayList();

    /* renamed from: y */
    public long f57374y = 0;

    /* renamed from: I */
    public List<ReplyInfoBean> f57342I = new ArrayList();

    /* renamed from: L */
    public SwipeRecyclerView.InterfaceC32249g f57345L = new C16053o();

    /* renamed from: O */
    public int f57348O = 0;

    /* renamed from: P */
    public int f57349P = 20;

    /* renamed from: Q */
    public String f57350Q = "";

    /* renamed from: R */
    public List<ReplyInfoBean> f57351R = new ArrayList();

    /* renamed from: S */
    public List<ReplyInfoBean> f57352S = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$a */
    public class C16039a implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57376a;

        public C16039a(final ReplyInfoBean val$reply) {
            this.f57376a = val$reply;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData == null || stringTData.getResult() != 1) {
                return;
            }
            C6518a.m23606k(ZhiVideoCommentFragment.this.f57356g, stringTData.getMsg() + "").m23623s();
            ZhiVideoCommentFragment.this.m62117va(this.f57376a);
            if (ZhiVideoCommentFragment.this.f57339F != null) {
                ZhiVideoCommentFragment.m62048A9(ZhiVideoCommentFragment.this);
                ZhiVideoCommentFragment.this.f57371v.m62153d2(ZhiVideoCommentFragment.this.f57341H);
                ZhiVideoCommentFragment zhiVideoCommentFragment = ZhiVideoCommentFragment.this;
                zhiVideoCommentFragment.f57344K = zhiVideoCommentFragment.f57338E.getCommentCount();
                ZhiVideoCommentFragment.m62052D9(ZhiVideoCommentFragment.this);
                ZhiVideoCommentFragment.this.f57338E.setCommentCount(ZhiVideoCommentFragment.this.f57344K);
            } else {
                int size = this.f57376a.getSecondComment().size();
                ZhiVideoCommentFragment zhiVideoCommentFragment2 = ZhiVideoCommentFragment.this;
                zhiVideoCommentFragment2.f57344K = zhiVideoCommentFragment2.f57338E.getCommentCount() - (size + 1);
                ZhiVideoCommentFragment.this.f57359j.setText("" + ZhiVideoCommentFragment.this.f57344K);
                ZhiVideoCommentFragment.this.f57338E.setCommentCount(ZhiVideoCommentFragment.this.f57344K);
            }
            if (ZhiVideoCommentFragment.this.f57344K <= 0) {
                ZhiVideoCommentFragment.this.f57362m.setVisibility(0);
            } else {
                ZhiVideoCommentFragment.this.f57362m.setVisibility(8);
            }
            ZhiVideoCommentFragment.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$b */
    public class RunnableC16040b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16040b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$c */
    public class C16041c implements Observer<TDataList<ReplyInfoBean>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ZhiVideoCommentFragment.this.notifyDataSetChanged();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C16041c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataList<ReplyInfoBean> tDataList) {
            if (tDataList.getResult() == 1 && tDataList.getData() != null) {
                if (C26117w.m106867s(ZhiVideoCommentFragment.this.f57350Q)) {
                    ZhiVideoCommentFragment.this.f57351R.clear();
                }
                TList<ReplyInfoBean> data = tDataList.getData();
                int lastPage = data.getLastPage();
                if (!C26117w.m106867s(data.getLastValue())) {
                    ZhiVideoCommentFragment.this.f57350Q = data.getLastValue();
                }
                List<ReplyInfoBean> list = data.getList();
                if (lastPage == 1) {
                    ZhiVideoCommentFragment.this.f57368s.m131417o(false, false);
                    ZhiVideoCommentFragment.this.f57334A.mo31685g(false, false);
                } else {
                    ZhiVideoCommentFragment.this.f57368s.m131417o(false, true);
                    ZhiVideoCommentFragment.this.f57334A.mo31685g(false, true);
                }
                ZhiVideoCommentFragment.this.m62051Ca();
                if (list != null && !list.isEmpty()) {
                    ZhiVideoCommentFragment.this.f57362m.setVisibility(8);
                    ZhiVideoCommentFragment.this.f57351R.addAll(list);
                    ZhiVideoCommentFragment.this.m62073fa();
                    ZhiVideoCommentFragment.this.m62074ga();
                    ZhiVideoCommentFragment.this.f57355f.postDelayed(new a(), 100L);
                    return;
                }
                if (C26117w.m106867s(ZhiVideoCommentFragment.this.f57350Q)) {
                    ZhiVideoCommentFragment.this.f57362m.setVisibility(0);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$d */
    public class C16042d implements Observer<TDataList<ReplyInfoBean>> {

        /* renamed from: a */
        public final /* synthetic */ String f57379a;

        public C16042d(final String val$resourceUUid) {
            this.f57379a = val$resourceUUid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataList<ReplyInfoBean> tDataList) {
            if (tDataList.getResult() == 1 && tDataList.getData() != null) {
                List<ReplyInfoBean> list = tDataList.getData().getList();
                ZhiVideoCommentFragment.this.f57352S.clear();
                ZhiVideoCommentFragment.this.f57352S.addAll(list);
                ZhiVideoCommentFragment.this.m62112ha(this.f57379a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$e */
    public class C16043e implements Comparator<ReplyInfoBean> {
        public C16043e() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ReplyInfoBean lhs, ReplyInfoBean rhs) {
            if (lhs.getIsTop() == rhs.getIsTop()) {
                if (lhs.getInsertTime() >= rhs.getInsertTime()) {
                    return -1;
                }
                return 1;
            }
            if (lhs.getIsTop() > rhs.getIsTop()) {
                return -1;
            }
            return 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$f */
    public class C16044f implements Observer<TData<String>> {
        public C16044f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData == null || stringTData.getResult() != 1) {
                return;
            }
            if (ZhiVideoCommentFragment.this.f57338E != null) {
                ZhiVideoCommentFragment zhiVideoCommentFragment = ZhiVideoCommentFragment.this;
                zhiVideoCommentFragment.m62113ia(zhiVideoCommentFragment.f57338E.getUuid());
            }
            C6518a.m23606k(ZhiVideoCommentFragment.this.f57356g, stringTData.getMsg() + "").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$g */
    public class C16045g implements Observer<TData<String>> {
        public C16045g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData == null || stringTData.getResult() != 1) {
                return;
            }
            if (ZhiVideoCommentFragment.this.f57338E != null) {
                ZhiVideoCommentFragment zhiVideoCommentFragment = ZhiVideoCommentFragment.this;
                zhiVideoCommentFragment.m62113ia(zhiVideoCommentFragment.f57338E.getUuid());
            }
            C6518a.m23606k(ZhiVideoCommentFragment.this.f57356g, stringTData.getMsg() + "").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$h */
    public class C16046h implements InterfaceC33815h {
        public C16046h() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            ZhiVideoCommentFragment.this.f57373x = true;
            if (NetworkUtils.isNetworkAvailable(ZhiVideoCommentFragment.this.f57356g)) {
                return;
            }
            ZhiVideoCommentFragment.this.m62074ga();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$i */
    public class C16047i extends RecyclerView.OnScrollListener {
        public C16047i() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 1) {
                C6414o.m23258P();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            ZhiVideoCommentFragment.this.f57374y = System.currentTimeMillis();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$j */
    public class ViewOnClickListenerC16048j implements View.OnClickListener {
        public ViewOnClickListenerC16048j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ZhiVideoCommentFragment zhiVideoCommentFragment = ZhiVideoCommentFragment.this;
            zhiVideoCommentFragment.m62119xa(zhiVideoCommentFragment.f57339F, -1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$k */
    public class ViewOnClickListenerC16049k implements View.OnClickListener {
        public ViewOnClickListenerC16049k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ZhiVideoCommentFragment zhiVideoCommentFragment = ZhiVideoCommentFragment.this;
            zhiVideoCommentFragment.m62119xa(zhiVideoCommentFragment.f57339F, -1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$l */
    public class ViewOnClickListenerC16050l implements View.OnClickListener {
        public ViewOnClickListenerC16050l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ZhiVideoCommentFragment.this.f57339F != null) {
                ZhiVideoCommentFragment.this.m62115sa("", ZhiVideoCommentFragment.this.f57339F.getCreatorPuid() + "");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$m */
    public class ViewOnClickListenerC16051m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f57389a;

        public ViewOnClickListenerC16051m(final TextView val$btnPraise) {
            this.f57389a = val$btnPraise;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ZhiVideoCommentFragment.this.f57339F != null) {
                ZhiVideoCommentFragment zhiVideoCommentFragment = ZhiVideoCommentFragment.this;
                zhiVideoCommentFragment.m62116ta(zhiVideoCommentFragment.f57339F);
                if (ZhiVideoCommentFragment.this.f57339F.getIsPraise() == 0) {
                    ZhiVideoCommentFragment.this.f57339F.setIsPraise(1);
                    ZhiVideoCommentFragment.this.f57339F.setPraiseCount(ZhiVideoCommentFragment.this.f57339F.getPraiseCount() + 1);
                } else {
                    ZhiVideoCommentFragment.this.f57339F.setIsPraise(0);
                    ZhiVideoCommentFragment.this.f57339F.setPraiseCount(ZhiVideoCommentFragment.this.f57339F.getPraiseCount() - 1);
                }
                ZhiVideoCommentFragment zhiVideoCommentFragment2 = ZhiVideoCommentFragment.this;
                zhiVideoCommentFragment2.m62103Ba(zhiVideoCommentFragment2.f57339F, this.f57389a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$n */
    public class C16052n implements InterfaceC16056a {
        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: S */
        public View mo62128S() {
            return null;
        }

        public C16052n() {
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: a */
        public void mo62129a(ReplyInfoBean reply) {
            ZhiVideoCommentFragment.this.m62118wa(reply);
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: b */
        public void mo62130b(ReplyInfoBean reply, int position, boolean isSecond, int replyCount) {
            if (isSecond) {
                ZhiVideoCommentFragment.this.m62120ya(reply, replyCount);
            } else {
                ZhiVideoCommentFragment.this.m62119xa(reply, position);
            }
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: c */
        public void mo62131c(ReplyInfoBean reply) {
            ZhiVideoCommentFragment.this.m62095ua(1);
            ZhiVideoCommentFragment.this.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: e */
        public void mo62133e(ReplyInfoBean editReply, ReplyInfoBean parentReply, int position) {
            ZhiVideoCommentFragment.this.m62110da(editReply, parentReply, position);
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: g */
        public void mo62135g(int position, ReplyInfoBean item, boolean isSelect) {
            ZhiVideoCommentFragment.this.f57371v.m62157h2(item.getId(), isSelect);
            if (isSelect) {
                ClassCastScreenManager.m101093h().m101106K(C21883s.m86739J8(item.getUuid()), 2);
            } else {
                ClassCastScreenManager.m101093h().m101141y(2, C21883s.m86739J8(item.getUuid()));
            }
            ZhiVideoCommentFragment.this.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: h */
        public void mo62136h(ReplyInfoBean reply) {
            ZhiVideoCommentFragment.this.m62108ba(reply);
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: j */
        public void mo62138j(ReplyInfoBean reply) {
            ZhiVideoCommentFragment.this.m62116ta(reply);
            if (reply.getIsPraise() == 0) {
                reply.setIsPraise(1);
                reply.setPraiseCount(reply.getPraiseCount() + 1);
            } else {
                reply.setIsPraise(0);
                reply.setPraiseCount(reply.getPraiseCount() - 1);
            }
            ZhiVideoCommentFragment.this.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: l */
        public void mo62140l(String userId, String puid) {
            ZhiVideoCommentFragment.this.m62115sa(userId, puid);
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: m */
        public void mo62141m(ReplyInfoBean reply, int count) {
            ZhiVideoCommentFragment.this.m62120ya(reply, count);
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: n */
        public void mo62142n(ReplyInfoBean reply) {
            ZhiVideoCommentFragment.this.m62101za("reply", reply.getId());
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: o */
        public void mo62143o(ReplyInfoBean editReply, ReplyInfoBean parentReply) {
            ZhiVideoCommentFragment.this.m62109ca(editReply, parentReply);
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: d */
        public void mo62132d(ReplyInfoBean reply) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            if (reply.getIsTop() == 1) {
                ZhiVideoCommentFragment.this.m62106Y9(reply.getUuid());
            } else {
                ZhiVideoCommentFragment.this.m62107Z9(reply.getUuid());
            }
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: F */
        public void mo62127F(PopupWindow popupWindow) {
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: r */
        public void mo62144r() {
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: f */
        public void mo62134f(ReplyInfoBean editReply, int parentId) {
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: i */
        public void mo62137i(ReplyInfoBean reply, int postion) {
        }

        @Override // com.chaoxing.mobile.group.zhi.InterfaceC16056a
        /* renamed from: k */
        public void mo62139k(ReplyInfoBean editReply, int parentId, int position) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$o */
    public class C16053o implements SwipeRecyclerView.InterfaceC32249g {
        public C16053o() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            ZhiVideoCommentFragment.this.f57334A.mo31684f();
            ZhiVideoCommentFragment zhiVideoCommentFragment = ZhiVideoCommentFragment.this;
            zhiVideoCommentFragment.m62112ha(zhiVideoCommentFragment.f57338E.getUuid());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$p */
    public class C16054p implements Observer<TData<String>> {
        public C16054p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData != null) {
                stringTData.getResult();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment$q */
    public interface InterfaceC16055q {
        /* renamed from: a */
        void mo62146a(ReplyInfoBean replyInfoBean, int count);

        /* renamed from: b */
        void mo62147b();

        /* renamed from: c */
        void mo62148c();

        /* renamed from: d */
        void mo62149d(int show);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ja */
    public void m62076ja(int inputType, boolean replyBody, int position) {
        String id2;
        String bbsid;
        String uuid;
        String str;
        String str2;
        try {
            if (this.f57346M != null) {
                id2 = this.f57346M.getId() + "";
                bbsid = this.f57346M.getBbsid();
                uuid = this.f57346M.getDataUuid();
                str2 = "" + this.f57346M.getUuid();
                str = "回复" + this.f57346M.getCreatorName();
            } else {
                id2 = this.f57338E.getId();
                bbsid = this.f57338E.getBbsid();
                uuid = this.f57338E.getUuid();
                this.f57338E.getType();
                str = "写评论...";
                str2 = "";
            }
            new Random(System.currentTimeMillis());
            Group group = new Group();
            group.setId(id2 + "");
            group.setBbsid(bbsid);
            Bundle bundle = new Bundle();
            bundle.putInt("from", C10883e.f36836T);
            bundle.putInt("commentType", 2);
            bundle.putInt(RemoteMessageConst.INPUT_TYPE, inputType);
            bundle.putParcelable("group", group);
            bundle.putString("dataUuid", uuid);
            bundle.putString("replyUuid", str2);
            bundle.putString("hintText", str);
            bundle.putInt("canChooseOriginalImg", 1);
            ReplyInfoBean replyInfoBean = this.f57347N;
            if (replyInfoBean != null) {
                String content = replyInfoBean.getContent();
                String contentImgs = this.f57347N.getContentImgs();
                String uuid2 = this.f57347N.getUuid();
                String creatorName = this.f57347N.getCreatorName();
                TopicReply topicReply = new TopicReply();
                topicReply.setCreater_name(creatorName);
                if (!TextUtils.isEmpty(content)) {
                    topicReply.setContent(content);
                }
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(contentImgs)) {
                    for (String str3 : contentImgs.split(";")) {
                        TopicImage topicImage = new TopicImage();
                        topicImage.setImgUrl(str3);
                        arrayList.add(topicImage);
                    }
                    topicReply.setImg_data(arrayList);
                }
                List<Attachment> attachment = topicReply.getAttachment();
                if (attachment != null && !attachment.isEmpty()) {
                    topicReply.setAttachment(attachment);
                }
                bundle.putString("updateUUID", uuid2);
                bundle.putParcelable("editReply", topicReply);
            }
            if (this.f57337D == null) {
                this.f57337D = TopicVideoReplyEditorFragment.m60938ib(bundle);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f57366q.setVisibility(0);
        InterfaceC16055q interfaceC16055q = this.f57353T;
        if (interfaceC16055q != null) {
            interfaceC16055q.mo62149d(0);
        }
        this.f57337D.mo56344Ra(this);
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(this.f57354e);
        if (fragmentFindFragmentByTag == null) {
            getChildFragmentManager().beginTransaction().add(C8207R.id.fl_reply, this.f57337D, this.f57354e).commitAllowingStateLoss();
        } else if (fragmentFindFragmentByTag.equals(this.f57337D)) {
            getChildFragmentManager().beginTransaction().show(this.f57337D).commitAllowingStateLoss();
        } else {
            getChildFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
            getChildFragmentManager().beginTransaction().add(C8207R.id.fl_reply, this.f57337D, this.f57354e).commitAllowingStateLoss();
        }
        this.f57363n.setVisibility(8);
        if (position >= 0) {
            this.f57355f.postDelayed(new RunnableC16040b(), 300L);
        }
    }

    /* renamed from: ca */
    public final void m62109ca(ReplyInfoBean reply, ReplyInfoBean parentReply) {
        m62110da(reply, parentReply, -1);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: wa */
    public final void m62118wa(ReplyInfoBean parent) {
        m62119xa(parent, -1);
    }

    /* renamed from: A9 */
    public static /* synthetic */ int m62048A9(ZhiVideoCommentFragment zhiVideoCommentFragment) {
        int i11 = zhiVideoCommentFragment.f57341H;
        zhiVideoCommentFragment.f57341H = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ca */
    public void m62051Ca() {
        if (this.f57351R == null) {
            return;
        }
        C16043e c16043e = new C16043e();
        Collections.sort(this.f57352S, c16043e);
        Collections.sort(this.f57351R, c16043e);
    }

    /* renamed from: D9 */
    public static /* synthetic */ long m62052D9(ZhiVideoCommentFragment zhiVideoCommentFragment) {
        long j11 = zhiVideoCommentFragment.f57344K;
        zhiVideoCommentFragment.f57344K = j11 - 1;
        return j11;
    }

    /* renamed from: W9 */
    private void m62071W9() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this.f57356g);
        this.f57334A = loadMoreFooter;
        this.f57368s.m131409b(loadMoreFooter);
        this.f57368s.setLoadMoreView(this.f57334A);
        this.f57368s.setAutoLoadMore(true);
        this.f57334A.mo31679a(this.f57345L);
        this.f57368s.setLoadMoreListener(this.f57345L);
        this.f57334A.getFootView().setBackgroundColor(Color.parseColor("#fafafa"));
        this.f57334A.m31681c();
    }

    /* renamed from: aa */
    private View m62072aa() {
        View viewInflate = LayoutInflater.from(this.f57356g).inflate(C8207R.layout.item_topic_main_newreply, (ViewGroup) null);
        RoundedImageView roundedImageView = (RoundedImageView) viewInflate.findViewById(C8207R.id.ivAvatar);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvAuthor);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvReplyContent);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.tvReplyTime);
        TextView textView4 = (TextView) viewInflate.findViewById(C8207R.id.btnPraise);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.bottomline);
        viewInflate.findViewById(C8207R.id.bottomline2).setVisibility(0);
        viewFindViewById.setVisibility(8);
        ReplyInfoBean replyInfoBean = this.f57339F;
        if (replyInfoBean != null) {
            C26119y.m106942q(this.f57356g, replyInfoBean.getCreatorPhoto(), roundedImageView, C25727R.drawable.icon_user_head_portrait);
            textView.setText(this.f57339F.getCreatorName());
            textView2.setText(this.f57339F.getContent());
            textView3.setText(new SimpleDateFormat(C37317b.f137893b).format(Long.valueOf(this.f57339F.getInsertTime())) + "");
            if (this.f57339F.getIsPraise() == 0) {
                textView4.setCompoundDrawablesWithIntrinsicBounds(this.f57356g.getResources().getDrawable(C8207R.drawable.ic_do_praise_null_new), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                textView4.setCompoundDrawablesWithIntrinsicBounds(this.f57356g.getResources().getDrawable(C8207R.drawable.ic_group_do_praised_new), (Drawable) null, (Drawable) null, (Drawable) null);
            }
            if (this.f57339F.getPraiseCount() <= 0) {
                textView4.setText("");
            } else {
                textView4.setText(C2979d.m4410a(Integer.parseInt(this.f57339F.getPraiseCount() + "")));
            }
        }
        textView.setOnClickListener(new ViewOnClickListenerC16048j());
        textView2.setOnClickListener(new ViewOnClickListenerC16049k());
        roundedImageView.setOnClickListener(new ViewOnClickListenerC16050l());
        textView4.setOnClickListener(new ViewOnClickListenerC16051m(textView4));
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public void m62073fa() {
        this.f57372w.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList<ReplyInfoBean> arrayList2 = new ArrayList(this.f57352S);
        arrayList2.addAll(this.f57351R);
        for (ReplyInfoBean replyInfoBean : arrayList2) {
            arrayList.clear();
            arrayList.add(replyInfoBean);
            List<ReplyInfoBean> secondComment = replyInfoBean.getSecondComment();
            if (secondComment == null || secondComment.isEmpty()) {
                this.f57372w.addAll(arrayList);
            } else {
                Iterator<ReplyInfoBean> it = secondComment.iterator();
                if (it.hasNext()) {
                    ReplyInfoBean next = it.next();
                    next.setParent_id(replyInfoBean.getId());
                    arrayList.add(next);
                }
                this.f57372w.addAll(arrayList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m62074ga() {
        if (this.f57373x) {
            this.f57373x = false;
            this.f57367r.mo121849V();
        }
    }

    /* renamed from: la */
    private void m62080la() {
        ZhiVideoReplyAdapter zhiVideoReplyAdapter = new ZhiVideoReplyAdapter(this.f57372w);
        this.f57371v = zhiVideoReplyAdapter;
        m62114pa(zhiVideoReplyAdapter);
        this.f57371v.m62152c2(this.f57375z);
        VideoItem videoItem = this.f57338E;
        if (videoItem != null) {
            this.f57371v.m62159j2(videoItem.getUserAuth());
        }
    }

    /* renamed from: ma */
    private void m62082ma() {
        ReplyInfoBean replyInfoBean = this.f57339F;
        if (replyInfoBean == null) {
            this.f57359j.setVisibility(0);
            this.f57344K = this.f57338E.getCommentCount();
            this.f57359j.setText("" + this.f57344K);
            this.f57357h.setVisibility(8);
            this.f57358i.setText("评论");
            m62113ia(this.f57338E.getUuid());
            return;
        }
        this.f57346M = replyInfoBean;
        this.f57357h.setVisibility(0);
        this.f57358i.setText("评论回复");
        this.f57359j.setVisibility(8);
        List<ReplyInfoBean> secondComment = this.f57339F.getSecondComment();
        if (secondComment == null || secondComment.isEmpty()) {
            return;
        }
        this.f57371v.m62153d2(this.f57341H);
        this.f57342I.clear();
        this.f57342I.addAll(secondComment);
        m62111ea(this.f57342I);
    }

    /* renamed from: na */
    private void m62084na() {
        this.f57357h.setOnClickListener(this);
        this.f57360k.setOnClickListener(this);
        this.f57364o.setOnClickListener(this);
        this.f57365p.setOnClickListener(this);
        this.f57366q.setOnClickListener(this);
    }

    /* renamed from: oa */
    private void m62086oa() {
        TopLayoutManager topLayoutManager = new TopLayoutManager(getContext());
        this.f57370u = topLayoutManager;
        this.f57368s.setLayoutManager(topLayoutManager);
        this.f57368s.setFocusableInTouchMode(false);
        this.f57368s.setFocusable(false);
        this.f57368s.setHasFixedSize(true);
        this.f57368s.getItemAnimator().setAddDuration(0L);
        this.f57368s.getItemAnimator().setChangeDuration(0L);
        this.f57368s.getItemAnimator().setMoveDuration(0L);
        this.f57368s.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f57368s.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f57371v.setHasStableIds(true);
        this.f57368s.setAdapter(this.f57371v);
        View view = this.f57361l;
        if (view != null) {
            this.f57371v.m18517B(view);
        }
        m62071W9();
        this.f57367r.mo121848U(new C16046h());
        this.f57368s.addOnScrollListener(new C16047i());
    }

    /* renamed from: qa */
    public static ZhiVideoCommentFragment m62089qa(Bundle args) {
        ZhiVideoCommentFragment zhiVideoCommentFragment = new ZhiVideoCommentFragment();
        zhiVideoCommentFragment.setArguments(args);
        return zhiVideoCommentFragment;
    }

    /* renamed from: ra */
    private void m62091ra() {
        ZhiVideoReplyAdapter zhiVideoReplyAdapter = this.f57371v;
        if (zhiVideoReplyAdapter != null) {
            zhiVideoReplyAdapter.notifyItemRangeChanged(0, zhiVideoReplyAdapter.getItemCount());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: za */
    public void m62101za(String type, long sourceId) {
        Intent intent = new Intent(this.f57356g, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putLong("sourceId", sourceId);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: Aa */
    public void m62102Aa(InterfaceC16055q hideFragmenListener) {
        this.f57353T = hideFragmenListener;
    }

    /* renamed from: Y9 */
    public final void m62106Y9(String resourceUUid) {
        HashMap map = new HashMap();
        map.put("uuid", resourceUUid);
        this.f57336C.m61666l(map).observe(this, new C16045g());
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: Z8 */
    public void mo56371Z8(Bundle bundle) {
        if (this.f57337D != null) {
            getChildFragmentManager().beginTransaction().remove(this.f57337D).commitAllowingStateLoss();
        }
        this.f57337D = null;
        this.f57366q.setVisibility(8);
        InterfaceC16055q interfaceC16055q = this.f57353T;
        if (interfaceC16055q != null) {
            interfaceC16055q.mo62149d(1);
        }
        int i11 = 0;
        this.f57363n.setVisibility(0);
        if (bundle == null) {
            this.f57347N = null;
            if (this.f57339F == null) {
                this.f57346M = null;
                return;
            }
            return;
        }
        String string = bundle.getString("reply", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            ReplyInfoBean replyInfoBean = (ReplyInfoBean) C41243d.m166798a().m107935r(new JSONObject(string).toString(), ReplyInfoBean.class);
            if (replyInfoBean != null) {
                if (this.f57339F != null) {
                    replyInfoBean.setCreatorPhoto(replyInfoBean.getCreatorPhoto());
                    if (this.f57347N == null) {
                        this.f57342I.add(0, replyInfoBean);
                        int i12 = this.f57341H + 1;
                        this.f57341H = i12;
                        this.f57371v.m62153d2(i12);
                        long commentCount = this.f57338E.getCommentCount() + 1;
                        this.f57344K = commentCount;
                        this.f57338E.setCommentCount(commentCount);
                    } else {
                        while (true) {
                            if (i11 >= this.f57342I.size()) {
                                break;
                            }
                            if (this.f57342I.get(i11).getId() == replyInfoBean.getId()) {
                                this.f57342I.remove(i11);
                                this.f57342I.add(i11, replyInfoBean);
                                this.f57347N = null;
                                break;
                            }
                            i11++;
                        }
                    }
                    m62111ea(this.f57342I);
                    this.f57339F.setSecondComment(this.f57342I);
                    return;
                }
                ReplyInfoBean replyInfoBean2 = this.f57347N;
                if (replyInfoBean2 == null) {
                    if (this.f57346M == null) {
                        this.f57351R.add(0, replyInfoBean);
                        this.f57362m.setVisibility(8);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(this.f57352S);
                        arrayList.addAll(this.f57351R);
                        m62105X9(replyInfoBean, arrayList);
                    }
                    long j11 = this.f57344K + 1;
                    this.f57344K = j11;
                    this.f57338E.setCommentCount(j11);
                } else {
                    replyInfoBean2.setContent(replyInfoBean.getContent());
                    this.f57347N.setContentImgs(replyInfoBean.getContentImgs());
                    this.f57347N.setAtTo(replyInfoBean.getAtTo());
                    if (replyInfoBean.getAttachment() != null && replyInfoBean.getAttachment().size() > 0) {
                        this.f57347N.setAttachment(replyInfoBean.getAttachment());
                    }
                    this.f57347N = null;
                }
                if (this.f57339F == null) {
                    this.f57346M = null;
                }
                m62051Ca();
                m62095ua(1);
                if (this.f57344K <= 0) {
                    this.f57362m.setVisibility(0);
                } else {
                    this.f57362m.setVisibility(8);
                    this.f57359j.setText("" + this.f57344K);
                }
                notifyDataSetChanged();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Z9 */
    public final void m62107Z9(String resourceUUid) {
        HashMap map = new HashMap();
        map.put("uuid", resourceUUid);
        this.f57336C.m61667m(map).observe(this, new C16044f());
    }

    /* renamed from: ba */
    public final void m62108ba(ReplyInfoBean reply) {
        if (reply == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("uuid", reply.getUuid());
        this.f57336C.m61672r(map).observe(this, new C16039a(reply));
    }

    /* renamed from: da */
    public final void m62110da(ReplyInfoBean reply, ReplyInfoBean parentReply, int posion) {
        this.f57347N = reply;
        this.f57346M = parentReply;
        m62076ja(0, false, posion);
    }

    /* renamed from: ea */
    public final void m62111ea(List<ReplyInfoBean> replyInfoBeans) {
        if (replyInfoBeans == null && replyInfoBeans.isEmpty()) {
            return;
        }
        this.f57372w.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList<ReplyInfoBean> arrayList2 = new ArrayList();
        arrayList2.addAll(replyInfoBeans);
        this.f57372w.add(new ReplyCountHeader());
        for (ReplyInfoBean replyInfoBean : arrayList2) {
            arrayList.clear();
            replyInfoBean.setParent_id(0);
            arrayList.add(replyInfoBean);
            List<ReplyInfoBean> secondComment = replyInfoBean.getSecondComment();
            if (secondComment == null || secondComment.isEmpty()) {
                this.f57372w.addAll(arrayList);
            } else {
                for (ReplyInfoBean replyInfoBean2 : secondComment) {
                    replyInfoBean2.setParent_id(0);
                    arrayList.add(replyInfoBean2);
                }
                this.f57372w.addAll(arrayList);
            }
        }
        m62074ga();
        notifyDataSetChanged();
    }

    /* renamed from: ha */
    public final void m62112ha(String resourceUUid) {
        HashMap map = new HashMap();
        map.put("uuid", resourceUUid);
        map.put("sort", Integer.valueOf(this.f57348O));
        map.put("pageSize", Integer.valueOf(this.f57349P));
        map.put("lastValue", this.f57350Q);
        this.f57336C.m61679y(map).observe(this, new C16041c());
    }

    /* renamed from: ia */
    public final void m62113ia(String resourceUUid) {
        HashMap map = new HashMap();
        map.put("uuid", resourceUUid);
        map.put("sort", Integer.valueOf(this.f57348O));
        this.f57336C.m61636G(map).observe(getViewLifecycleOwner(), new C16042d(resourceUUid));
    }

    public void notifyDataSetChanged() {
        ZhiVideoReplyAdapter zhiVideoReplyAdapter = this.f57371v;
        if (zhiVideoReplyAdapter != null) {
            zhiVideoReplyAdapter.notifyDataSetChanged();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        TopicVideoReplyEditorFragment topicVideoReplyEditorFragment = this.f57337D;
        if (topicVideoReplyEditorFragment == null || !topicVideoReplyEditorFragment.isAdded()) {
            return true;
        }
        return this.f57337D.onBackPressed();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        if (this.f57343J) {
            new Handler().post(new Runnable() { // from class: com.chaoxing.mobile.group.zhi.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57494a.m62076ja(0, false, -1);
                }
            });
        }
    }

    /* renamed from: pa */
    public final void m62114pa(ZhiVideoReplyAdapter topicReplyAdapterNew) {
        topicReplyAdapterNew.m62155f2(new C16052n());
    }

    /* renamed from: va */
    public final void m62117va(ReplyInfoBean reply) {
        ReplyInfoBean replyInfoBean = this.f57339F;
        if (replyInfoBean != null) {
            this.f57342I = replyInfoBean.getSecondComment();
            for (int i11 = 0; i11 < this.f57342I.size(); i11++) {
                if (this.f57342I.get(i11).getId() == reply.getId()) {
                    this.f57342I.remove(i11);
                    m62111ea(this.f57342I);
                    this.f57339F.setSecondComment(this.f57342I);
                    return;
                }
            }
            return;
        }
        for (int i12 = 0; i12 < this.f57351R.size(); i12++) {
            ReplyInfoBean replyInfoBean2 = this.f57351R.get(i12);
            if (replyInfoBean2.getId() == reply.getId()) {
                this.f57351R.remove(i12);
                m62095ua(1);
                return;
            }
            List<ReplyInfoBean> secondComment = replyInfoBean2.getSecondComment();
            for (int i13 = 0; secondComment != null && i13 < secondComment.size(); i13++) {
                if (replyInfoBean2.getSecondComment().get(i13).getId() == reply.getId()) {
                    secondComment.remove(i13);
                    m62095ua(1);
                    return;
                }
            }
        }
    }

    /* renamed from: xa */
    public final void m62119xa(ReplyInfoBean parent, int position) {
        this.f57346M = parent;
        m62076ja(0, false, position);
    }

    /* renamed from: ya */
    public final void m62120ya(ReplyInfoBean reply, int count) {
        ReplyInfoBean replyInfoBean;
        if (this.f57353T != null) {
            List<Parcelable> list = this.f57372w;
            if (list == null || list.isEmpty()) {
                replyInfoBean = null;
            } else {
                for (int i11 = 0; i11 < this.f57372w.size(); i11++) {
                    Parcelable parcelable = this.f57372w.get(i11);
                    if (parcelable instanceof ReplyInfoBean) {
                        replyInfoBean = (ReplyInfoBean) parcelable;
                        if (replyInfoBean.getId() == reply.getParent_id()) {
                            break;
                        }
                    }
                }
                replyInfoBean = null;
            }
            if (replyInfoBean != null) {
                this.f57353T.mo62146a(replyInfoBean, count);
            }
        }
    }

    /* renamed from: ka */
    private void m62078ka(View view) {
        EventBus.getDefault().register(this);
        Bundle bundle = this.f57335B;
        if (bundle != null) {
            this.f57340G = bundle.getInt("orderType", 0);
            this.f57338E = (VideoItem) this.f57335B.getParcelable("videoItemBean");
            this.f57339F = (ReplyInfoBean) this.f57335B.getParcelable("replyInfoBean");
            this.f57341H = this.f57335B.getInt("subReplyCount", 0);
            this.f57343J = this.f57335B.getBoolean("direct_reply");
        }
        if (this.f57339F != null) {
            this.f57361l = m62072aa();
        }
        Button button = (Button) view.findViewById(C8207R.id.iv_backview);
        this.f57357h = button;
        button.setVisibility(0);
        this.f57358i = (TextView) view.findViewById(C8207R.id.tvComment);
        this.f57359j = (TextView) view.findViewById(C8207R.id.tvCommentCount);
        this.f57360k = (Button) view.findViewById(C8207R.id.btnCancal);
        this.f57362m = (TextView) view.findViewById(C8207R.id.tv_hint);
        View viewFindViewById = view.findViewById(C8207R.id.bottomBar);
        this.f57363n = viewFindViewById;
        this.f57364o = (ImageView) viewFindViewById.findViewById(C8207R.id.btnSelectImage);
        TextView textView = (TextView) this.f57363n.findViewById(C8207R.id.etReplyText);
        this.f57365p = textView;
        textView.setHint("写评论...");
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(C8207R.id.srl_layout);
        this.f57367r = smartRefreshLayout;
        smartRefreshLayout.mo121881n0(false);
        this.f57368s = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_reply_list);
        this.f57369t = view.findViewById(C8207R.id.pbWait);
        View viewFindViewById2 = view.findViewById(C8207R.id.reply_bg);
        this.f57366q = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ua */
    public void m62095ua(int type) {
        m62073fa();
    }

    /* renamed from: Ba */
    public final void m62103Ba(final ReplyInfoBean reply, TextView btnPraise) {
        if (reply.getIsPraise() == 0) {
            btnPraise.setCompoundDrawablesWithIntrinsicBounds(this.f57356g.getResources().getDrawable(C8207R.drawable.ic_do_praise_null_new), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            btnPraise.setCompoundDrawablesWithIntrinsicBounds(this.f57356g.getResources().getDrawable(C8207R.drawable.ic_group_do_praised_new), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if (reply.getPraiseCount() <= 0) {
            btnPraise.setText("");
        } else {
            btnPraise.setText(C2979d.m4410a(reply.getPraiseCount()));
        }
    }

    /* renamed from: Da */
    public final void m62104Da(ReplyInfoBean replyInfoBean) {
        if (!TextUtils.isEmpty(replyInfoBean.getRootUuid())) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f57352S);
            arrayList.addAll(this.f57351R);
            m62105X9(replyInfoBean, arrayList);
        }
        if (this.f57339F == null) {
            this.f57346M = null;
        }
        m62051Ca();
        m62095ua(1);
        notifyDataSetChanged();
    }

    /* renamed from: X9 */
    public final void m62105X9(ReplyInfoBean topicReply, List<ReplyInfoBean> topicReplies) {
        ReplyInfoBean next;
        for (ReplyInfoBean replyInfoBean : topicReplies) {
            List<ReplyInfoBean> secondComment = replyInfoBean.getSecondComment();
            if (replyInfoBean.getId() != this.f57346M.getId() && secondComment != null) {
                Iterator<ReplyInfoBean> it = secondComment.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next.getId() == this.f57346M.getId()) {
                        break;
                    }
                }
                next = replyInfoBean;
            } else {
                next = replyInfoBean;
            }
            if (next.getId() == this.f57346M.getId()) {
                if (!next.equals(replyInfoBean)) {
                    ReplyInfoBean replyInfoBean2 = new ReplyInfoBean();
                    replyInfoBean2.setCreatorPuid(this.f57346M.getCreatorPuid());
                    replyInfoBean2.setReplyToName(this.f57346M.getCreatorName());
                    topicReply.setReplyTo(replyInfoBean2);
                }
                if (replyInfoBean.getSecondComment() == null) {
                    replyInfoBean.setSecondComment(new ArrayList());
                }
                replyInfoBean.getSecondComment().add(topicReply);
                return;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getActivity() != null) {
            this.f57356g = getActivity();
        }
        this.f57335B = getArguments();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        TopicVideoReplyEditorFragment topicVideoReplyEditorFragment;
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.iv_backview) {
            InterfaceC16055q interfaceC16055q = this.f57353T;
            if (interfaceC16055q != null) {
                interfaceC16055q.mo62147b();
                if (this.f57339F != null) {
                    EventBus.getDefault().post(new C3194b(this.f57339F));
                }
                if (this.f57338E.getCommentCount() > 0) {
                    EventBus.getDefault().post(new C3193a((int) this.f57338E.getCommentCount()));
                } else if (this.f57344K >= 0) {
                    EventBus.getDefault().post(new C3193a((int) this.f57344K));
                }
            }
        } else if (id2 == C8207R.id.btnCancal) {
            InterfaceC16055q interfaceC16055q2 = this.f57353T;
            if (interfaceC16055q2 != null) {
                interfaceC16055q2.mo62148c();
                if (this.f57339F != null) {
                    EventBus.getDefault().post(new C3194b(this.f57339F));
                }
                if (this.f57338E.getCommentCount() > 0) {
                    EventBus.getDefault().post(new C3193a((int) this.f57338E.getCommentCount()));
                } else if (this.f57344K >= 0) {
                    EventBus.getDefault().post(new C3193a((int) this.f57344K));
                }
            }
        } else if (id2 == C8207R.id.btnSelectImage) {
            m62076ja(1, false, -1);
        } else if (id2 == C8207R.id.etReplyText) {
            m62076ja(0, false, -1);
        } else if (id2 == C8207R.id.reply_bg && (topicVideoReplyEditorFragment = this.f57337D) != null) {
            topicVideoReplyEditorFragment.onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f57336C = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_zhivideo_comment, container, false);
        m62078ka(viewInflate);
        m62084na();
        m62080la();
        m62086oa();
        m62082ma();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventBus.getDefault().unregister(this);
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

    /* renamed from: sa */
    public void m62115sa(String userId, String puid) {
        Intent intentM101055b = C24702w.m101055b(getContext(), puid, userId);
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getArguments().getParcelable("clazzData");
        if (chatCourseInfo != null) {
            intentM101055b.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM101055b.putExtra("clazzData", chatCourseInfo);
        }
        startActivityForResult(intentM101055b, 65281);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void syncCommentNum(C3193a event) {
        if (event.m5542a() >= 0) {
            this.f57359j.setText("" + event.m5542a());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void syncReplyData(C3194b event) {
        if (event.m5543a() != null) {
            for (int i11 = 0; i11 < this.f57351R.size(); i11++) {
                if (this.f57351R.get(i11).getId() == event.m5543a().getId()) {
                    this.f57351R.remove(i11);
                    this.f57351R.add(i11, event.m5543a());
                    m62073fa();
                    notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    /* renamed from: ta */
    public final void m62116ta(ReplyInfoBean reply) {
        LiveData<TData<String>> liveDataM61663i;
        if (CommonUtils.isFastClick()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("uuid", reply.getUuid());
        if (reply.getIsPraise() == 0) {
            liveDataM61663i = this.f57336C.m61657c(map);
        } else {
            liveDataM61663i = this.f57336C.m61663i(map);
        }
        liveDataM61663i.observe(this, new C16054p());
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: g */
    public void mo56372g(boolean state) {
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: l7 */
    public void mo56373l7(int visible) {
    }
}
