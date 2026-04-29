package com.chaoxing.libhtmleditor.p215ui;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.mobile.chat.p217ui.C9874d4;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3;
import com.chaoxing.mobile.util.C22758b;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p578fh.C33065c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class OperationBottomFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: s */
    public static final int f25854s = 0;

    /* renamed from: t */
    public static final int f25855t = 2;

    /* renamed from: e */
    public InterfaceC9915k3 f25856e;

    /* renamed from: f */
    public ImageView f25857f;

    /* renamed from: g */
    public View f25858g;

    /* renamed from: h */
    public OperationFragment f25859h;

    /* renamed from: k */
    public C22758b f25862k;

    /* renamed from: l */
    public SharedPreferences f25863l;

    /* renamed from: m */
    public C9874d4 f25864m;

    /* renamed from: q */
    public InterfaceC7941e f25868q;

    /* renamed from: r */
    public InterfaceC7942f f25869r;

    /* renamed from: i */
    public Handler f25860i = new Handler();

    /* renamed from: j */
    public int f25861j = 0;

    /* renamed from: n */
    public List<String> f25865n = new ArrayList();

    /* renamed from: o */
    public boolean f25866o = false;

    /* renamed from: p */
    public boolean f25867p = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.OperationBottomFragment$a */
    public class C7937a implements C9874d4.b {
        public C7937a() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9874d4.b
        /* renamed from: a */
        public void mo29809a(String str) {
            if (OperationBottomFragment.this.f25868q != null) {
                OperationBottomFragment.this.f25868q.mo30131R(str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.OperationBottomFragment$b */
    public class RunnableC7938b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7938b() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            OperationBottomFragment.this.f25859h.setCurrentItem(0);
            OperationBottomFragment.this.f25857f.setImageResource(C7662R.drawable.note_panel_close);
            OperationBottomFragment.this.f25858g.setVisibility(0);
            OperationBottomFragment.this.f25861j = 2;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.OperationBottomFragment$c */
    public class RunnableC7939c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7939c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(OperationBottomFragment.this.getActivity())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int height = (int) (OperationBottomFragment.this.f25858g.getHeight() + C6514d.m23592a(OperationBottomFragment.this.getActivity(), 55.0f));
            OperationBottomFragment operationBottomFragment = OperationBottomFragment.this;
            operationBottomFragment.f25864m.showAtLocation(operationBottomFragment.getView(), 83, (int) C6514d.m23592a(OperationBottomFragment.this.getActivity(), 12.0f), height);
            C6778g.m24682d().m24684b(OperationBottomFragment.this.f25864m);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.OperationBottomFragment$d */
    public class RunnableC7940d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7940d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(OperationBottomFragment.this.getActivity())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                OperationBottomFragment.this.f25864m.dismiss();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.OperationBottomFragment$e */
    public interface InterfaceC7941e {
        /* renamed from: R */
        void mo30131R(String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.OperationBottomFragment$f */
    public interface InterfaceC7942f {
        /* renamed from: a */
        void mo30132a(int i11);
    }

    private void initView(View view) {
        this.f25857f = (ImageView) view.findViewById(C7662R.id.iv_operation);
        this.f25858g = view.findViewById(C7662R.id.fl_footer_panel);
    }

    /* renamed from: n9 */
    public long m30123n9() {
        return this.f25863l.getLong("last_picture_time", 0L);
    }

    /* renamed from: o9 */
    public void m30124o9() {
        this.f25859h.setCurrentItem(0);
        this.f25857f.setImageResource(C7662R.drawable.note_panel_open);
        this.f25858g.setVisibility(8);
        this.f25861j = 0;
        if (!this.f25866o || this.f25867p) {
            return;
        }
        EventBus.getDefault().post(new C33065c(false));
    }

    /* renamed from: p9 */
    public void m30125p9() {
        AlbumItem albumItemM91292e = this.f25862k.m91292e(getActivity());
        if (albumItemM91292e == null) {
            return;
        }
        if (albumItemM91292e.getTokenTime() > m30123n9() && System.currentTimeMillis() - albumItemM91292e.getTokenTime() <= 600000) {
            m30127r9(albumItemM91292e.getTokenTime());
            String mediaPath = albumItemM91292e.getMediaPath();
            if (C26117w.m106867s(mediaPath)) {
                mediaPath = albumItemM91292e.getMediaPath();
            }
            if (C26117w.m106867s(mediaPath)) {
                return;
            }
            ComponentCallbacks2C5403c.m17357H(getActivity()).load(mediaPath).m17547m1(this.f25864m.f33024a);
            this.f25864m.m37962c(mediaPath);
            this.f25860i.postDelayed(new RunnableC7939c(), 300L);
            this.f25860i.postDelayed(new RunnableC7940d(), 5300L);
        }
    }

    /* renamed from: q9 */
    public void m30126q9(InterfaceC9915k3 interfaceC9915k3) {
        this.f25856e = interfaceC9915k3;
        OperationFragment operationFragment = this.f25859h;
        if (operationFragment != null) {
            operationFragment.m30136m9(interfaceC9915k3);
        }
    }

    /* renamed from: r9 */
    public void m30127r9(long j11) {
        SharedPreferences.Editor editorEdit = this.f25863l.edit();
        editorEdit.putLong("last_picture_time", j11);
        editorEdit.commit();
    }

    /* renamed from: s9 */
    public void m30128s9(InterfaceC7941e interfaceC7941e) {
        this.f25868q = interfaceC7941e;
    }

    /* renamed from: t9 */
    public void m30129t9(InterfaceC7942f interfaceC7942f) {
        this.f25869r = interfaceC7942f;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f25863l = getActivity().getSharedPreferences("recent_picture", 0);
        this.f25864m = new C9874d4(getActivity());
        OperationFragment operationFragment = new OperationFragment();
        this.f25859h = operationFragment;
        operationFragment.setArguments(getArguments());
        m30126q9(this.f25856e);
        getChildFragmentManager().beginTransaction().replace(C7662R.id.fl_footer_panel, this.f25859h).commitAllowingStateLoss();
        this.f25857f.setOnClickListener(this);
        this.f25858g.setVisibility(8);
        this.f25864m.m37963d(new C7937a());
        this.f25865n = getArguments().getStringArrayList("list_tools");
        if (this.f25859h != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putStringArrayList("list_tools", (ArrayList) this.f25865n);
            this.f25859h.setArguments(bundle2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f25857f) {
            m30125p9();
            InterfaceC7942f interfaceC7942f = this.f25869r;
            if (interfaceC7942f != null) {
                interfaceC7942f.mo30132a(this.f25861j);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7662R.layout.fra_operation_bottom, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f25862k.m91288a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f25862k = new C22758b(getContext());
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: u9 */
    public void m30130u9() {
        C26119y.m106911a0(getActivity(), this.f25858g);
        this.f25860i.postDelayed(new RunnableC7938b(), 50L);
        if (this.f25866o && !this.f25867p) {
            EventBus.getDefault().post(new C33065c(true));
        }
    }
}
