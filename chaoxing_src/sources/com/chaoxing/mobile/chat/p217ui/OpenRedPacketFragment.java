package com.chaoxing.mobile.chat.p217ui;

import ae.C0133a;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.RedPacketForOpen;
import com.chaoxing.mobile.chat.manager.C8740k3;
import com.chaoxing.mobile.chat.widget.C10253u0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class OpenRedPacketFragment extends BaseFragment {

    /* renamed from: e */
    public C10253u0 f32768e;

    /* renamed from: f */
    public String f32769f;

    /* renamed from: g */
    public ExecutorService f32770g = Executors.newSingleThreadExecutor();

    /* renamed from: h */
    public Activity f32771h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.OpenRedPacketFragment$a */
    public class C9808a implements InterfaceC40499d<TMsg<RedPacketForOpen>> {
        public C9808a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TMsg<RedPacketForOpen> tMsg) {
            if (OpenRedPacketFragment.this.isAdded() && !OpenRedPacketFragment.this.f32771h.isDestroyed()) {
                OpenRedPacketFragment.this.f32768e.f34793j.setVisibility(8);
                if (tMsg == null) {
                    C6518a.m23606k(OpenRedPacketFragment.this.f32771h, "获取红包信息失败").m23623s();
                    OpenRedPacketFragment.this.f32771h.finish();
                } else {
                    if (tMsg.getResult() == 1) {
                        OpenRedPacketFragment.this.m37805r9(tMsg.getMsg());
                        return;
                    }
                    String errorMsg = tMsg.getErrorMsg();
                    C6518a.m23606k(OpenRedPacketFragment.this.f32771h, TextUtils.isEmpty(errorMsg) ? "获取红包信息失败" : errorMsg).m23623s();
                    OpenRedPacketFragment.this.f32771h.finish();
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(OpenRedPacketFragment.this.f32771h, "获取红包信息失败").m23623s();
            OpenRedPacketFragment.this.f32771h.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.OpenRedPacketFragment$b */
    public class C9809b implements InterfaceC40498c<TMsg<RedPacketForOpen>> {

        /* renamed from: a */
        public final /* synthetic */ String f32773a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.OpenRedPacketFragment$b$a */
        public class a extends C2815a<TMsg<RedPacketForOpen>> {
            public a() {
            }
        }

        public C9809b(final String val$url) {
            this.f32773a = val$url;
        }

        /* renamed from: a */
        public TMsg<RedPacketForOpen> m37808a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TMsg<RedPacketForOpen> tMsg = (TMsg) C0133a.m638c(C33627c.m135959g(this.f32773a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tMsg;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TMsg<RedPacketForOpen> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TMsg<RedPacketForOpen> tMsgM37808a = m37808a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgM37808a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.OpenRedPacketFragment$c */
    public class ViewOnClickListenerC9810c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RedPacketForOpen f32776a;

        public ViewOnClickListenerC9810c(final RedPacketForOpen val$redPacketForOpen) {
            this.f32776a = val$redPacketForOpen;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!CommonUtils.isFastClick(300L)) {
                OpenRedPacketFragment.this.m37806s9(this.f32776a.getId(), true);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.OpenRedPacketFragment$d */
    public class ViewOnClickListenerC9811d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RedPacketForOpen f32778a;

        public ViewOnClickListenerC9811d(final RedPacketForOpen val$redPacketForOpen) {
            this.f32778a = val$redPacketForOpen;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!CommonUtils.isFastClick(300L)) {
                OpenRedPacketFragment.this.m37806s9(this.f32778a.getId(), false);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.OpenRedPacketFragment$e */
    public class ViewOnClickListenerC9812e implements View.OnClickListener {
        public ViewOnClickListenerC9812e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            OpenRedPacketFragment.this.f32771h.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.OpenRedPacketFragment$f */
    public class ViewOnClickListenerC9813f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RedPacketForOpen f32781a;

        public ViewOnClickListenerC9813f(final RedPacketForOpen val$redPacketForOpen) {
            this.f32781a = val$redPacketForOpen;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            OpenRedPacketFragment.this.startActivity(C24702w.m101055b(OpenRedPacketFragment.this.getContext(), null, this.f32781a.getUid()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f32770g.shutdownNow();
        super.onDestroy();
    }

    /* renamed from: p9 */
    public final void m37803p9(String id2) {
        this.f32768e.f34793j.setVisibility(0);
        C40496a.m164887c().m31224b(new C9809b(C21883s.m87162mb(id2)), this.f32770g).mo31205b(new C9808a());
    }

    /* renamed from: q9 */
    public final void m37804q9(final RedPacketForOpen redPacketForOpen) {
        C26119y.m106942q(this.f32771h, redPacketForOpen.getPicture(), this.f32768e.f34786c, C25727R.drawable.icon_user_head_portrait);
        this.f32768e.f34786c.setOnClickListener(new ViewOnClickListenerC9813f(redPacketForOpen));
    }

    /* renamed from: s9 */
    public final void m37806s9(String str, boolean z11) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87132kb(str, z11 ? 1 : 0));
        webViewerParams.setUseClientTool(3);
        webViewerParams.setCanPull(true);
        Intent intent = new Intent(this.f32771h, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f32771h.startActivity(intent);
        this.f32771h.finish();
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m37797j9(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m37798k9(OpenRedPacketFragment openRedPacketFragment, View view) {
        openRedPacketFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        openRedPacketFragment.f32771h.finish();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m37803p9(this.f32769f);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f32771h = getActivity();
        this.f32769f = getArguments().getString("redPacketId");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_open_red_packet, (ViewGroup) null);
        this.f32768e = new C10253u0(viewInflate);
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.a4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OpenRedPacketFragment.m37798k9(this.f32964a, view);
            }
        });
        this.f32768e.f34784a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.b4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OpenRedPacketFragment.m37797j9(view);
            }
        });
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

    /* renamed from: r9 */
    public final void m37805r9(final RedPacketForOpen redPacketForOpen) {
        C8740k3.m33515a(getContext()).m33517c(this.f32769f, redPacketForOpen.getStatustag());
        if (redPacketForOpen.getStatus() == -1) {
            m37806s9(redPacketForOpen.getId(), false);
            return;
        }
        this.f32768e.f34784a.setVisibility(0);
        this.f32768e.f34785b.setVisibility(0);
        m37804q9(redPacketForOpen);
        this.f32768e.f34787d.setText(String.format(getString(C8207R.string.message_someone_red_packet), redPacketForOpen.getName()));
        if (redPacketForOpen.getStatus() == 1) {
            this.f32768e.f34789f.setText(redPacketForOpen.getTitle());
            this.f32768e.f34792i.setOnClickListener(new ViewOnClickListenerC9810c(redPacketForOpen));
        } else {
            this.f32768e.f34792i.setVisibility(8);
            this.f32768e.f34788e.setVisibility(8);
            this.f32768e.f34789f.setVisibility(8);
            this.f32768e.f34790g.setVisibility(0);
            this.f32768e.f34790g.setText(redPacketForOpen.getContent());
        }
        if (redPacketForOpen.getPacketType() == 3) {
            this.f32768e.f34791h.setVisibility(4);
        } else {
            this.f32768e.f34791h.setOnClickListener(new ViewOnClickListenerC9811d(redPacketForOpen));
            if (redPacketForOpen.getPacketType() == 1) {
                this.f32768e.f34788e.setText("发了一个拼手气红包");
            }
        }
        this.f32768e.f34785b.setOnClickListener(new ViewOnClickListenerC9812e());
    }
}
