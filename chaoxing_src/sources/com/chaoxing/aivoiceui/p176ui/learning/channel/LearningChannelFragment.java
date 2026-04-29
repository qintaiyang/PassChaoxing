package com.chaoxing.aivoiceui.p176ui.learning.channel;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.platform.learning.model.LearningSource;
import com.chaoxing.aicore.platform.learning.model.LearningSpecial;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.C5466b;
import com.chaoxing.aivoiceui.p176ui.learning.LearningViewModel;
import com.chaoxing.aivoiceui.p176ui.learning.channel.LearningChannelFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p019b6.C2607d;
import p260k8.C6108a;
import p324q7.InterfaceC6707l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningChannelFragment extends AiBaseFragment implements InterfaceC6707l, View.OnClickListener {

    /* renamed from: e */
    public HorizontalScrollView f16848e;

    /* renamed from: f */
    public TextView f16849f;

    /* renamed from: g */
    public TextView f16850g;

    /* renamed from: h */
    public TextView f16851h;

    /* renamed from: i */
    public LearningViewModel f16852i;

    @Override // p324q7.InterfaceC6707l
    public void close() {
        m18470y9(false);
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m18456r9(LearningChannelFragment learningChannelFragment) {
        int measuredWidth = (int) ((learningChannelFragment.f16848e.getMeasuredWidth() * 2.0f) / 3.0f);
        learningChannelFragment.f16849f.setMaxWidth(measuredWidth);
        learningChannelFragment.f16850g.setMaxWidth(measuredWidth);
    }

    /* renamed from: v9 */
    public static LearningChannelFragment m18460v9() {
        return new LearningChannelFragment();
    }

    /* renamed from: w9 */
    private void m18461w9() {
        this.f16852i.m18448j().observe(getViewLifecycleOwner(), new Observer() { // from class: i8.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f18761a.m18462z9((LearningDataModel) obj);
            }
        });
        this.f16852i.m18445g().observe(getViewLifecycleOwner(), new Observer() { // from class: i8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f18762a.m18470y9(((Boolean) obj).booleanValue());
            }
        });
        this.f16852i.m18444f().observe(getViewLifecycleOwner(), new Observer() { // from class: i8.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f18763a.m18469x9(((Boolean) obj).booleanValue());
            }
        });
    }

    /* renamed from: A9 */
    public final void m18463A9() {
        C5466b.m17323d(this, this.f16852i.m18447i().getRobotId());
    }

    /* renamed from: B9 */
    public final void m18464B9() {
        C5466b.m17325f(this, this.f16852i.m18447i().getRobotId());
    }

    /* renamed from: D9 */
    public final void m18466D9(List<LearningClazz> list) {
        String strM18443e = this.f16852i.m18443e(list);
        if (TextUtils.isEmpty(strM18443e)) {
            return;
        }
        this.f16849f.setText(strM18443e);
    }

    /* renamed from: E9 */
    public final void m18467E9(LearningSource learningSource) {
        this.f16850g.setText(learningSource == null ? "分析数据" : learningSource.getDataSourceName());
    }

    @Subscribe
    public void onReceiveLearningAnalysisEvent(C6108a c6108a) {
        int i9 = c6108a.f18878a;
        if (i9 == 1) {
            m18466D9(c6108a.f18879b);
            if (this.f16852i.m18449k(c6108a.f18879b)) {
                m18467E9(null);
                return;
            }
            return;
        }
        if (i9 == 2) {
            m18467E9(c6108a.f18880c);
            this.f16852i.m18451m(c6108a.f18880c);
        } else if (i9 == 3) {
            m18468F9(c6108a.f18881d);
            this.f16852i.m18452n(c6108a.f18881d);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16848e = (HorizontalScrollView) view.findViewById(C5421R.id.scroll_view);
        this.f16849f = (TextView) view.findViewById(C5421R.id.tv_clazz);
        this.f16850g = (TextView) view.findViewById(C5421R.id.tv_source);
        this.f16851h = (TextView) view.findViewById(C5421R.id.tv_common_question);
        this.f16849f.setOnClickListener(this);
        this.f16850g.setOnClickListener(this);
        this.f16851h.setOnClickListener(this);
        EventBus.getDefault().register(this);
        m18461w9();
        m18459u9();
    }

    /* renamed from: x9 */
    public final void m18469x9(boolean z9) {
        if (z9) {
            m18467E9(null);
        }
    }

    /* renamed from: y9 */
    public final void m18470y9(boolean z9) {
        this.f16851h.setSelected(z9);
    }

    /* renamed from: u9 */
    private void m18459u9() {
        m18465C9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z9 */
    public void m18462z9(LearningDataModel<LearningRobot> learningDataModel) {
        if (learningDataModel.getResult() == 1) {
            m18466D9(C2607d.m1954g().m1960h(learningDataModel.getData()));
        }
    }

    /* renamed from: C9 */
    public final void m18465C9() {
        m17288j9().post(new Runnable() { // from class: i8.a
            @Override // java.lang.Runnable
            public final void run() {
                LearningChannelFragment.m18456r9(this.f18760a);
            }
        });
    }

    /* renamed from: F9 */
    public final void m18468F9(LearningSpecial learningSpecial) {
        if (learningSpecial.getSpecialData() != null) {
            this.f16850g.setText(learningSpecial.getSpecialData().getTitle());
        } else if (learningSpecial.getSpecialTopic() != null) {
            this.f16850g.setText(learningSpecial.getSpecialTopic().getTopic());
        } else {
            this.f16850g.setText(C5421R.string.cxai_analyze_data);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16849f) {
            m18463A9();
        } else if (view == this.f16850g) {
            m18464B9();
        } else if (view == this.f16851h) {
            this.f16852i.m18442d(true);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16852i = (LearningViewModel) new ViewModelProvider(requireParentFragment()).get(LearningViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_learning_fragment_channel, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        super.onDestroyView();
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

    @Override // p324q7.InterfaceC6707l
    public void open() {
    }
}
