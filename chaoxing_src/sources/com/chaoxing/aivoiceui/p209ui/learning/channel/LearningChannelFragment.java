package com.chaoxing.aivoiceui.p209ui.learning.channel;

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
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.C5992b;
import com.chaoxing.aivoiceui.p209ui.learning.LearningViewModel;
import com.chaoxing.aivoiceui.p209ui.learning.channel.LearningChannelFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p042b6.C2884d;
import p710k8.C35285a;
import p876q7.InterfaceC39238l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningChannelFragment extends AiBaseFragment implements InterfaceC39238l, View.OnClickListener {

    /* renamed from: e */
    public HorizontalScrollView f18575e;

    /* renamed from: f */
    public TextView f18576f;

    /* renamed from: g */
    public TextView f18577g;

    /* renamed from: h */
    public TextView f18578h;

    /* renamed from: i */
    public LearningViewModel f18579i;

    @Override // p876q7.InterfaceC39238l
    public void close() {
        m21719y9(false);
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m21705r9(LearningChannelFragment learningChannelFragment) {
        int measuredWidth = (int) ((learningChannelFragment.f18575e.getMeasuredWidth() * 2.0f) / 3.0f);
        learningChannelFragment.f18576f.setMaxWidth(measuredWidth);
        learningChannelFragment.f18577g.setMaxWidth(measuredWidth);
    }

    /* renamed from: v9 */
    public static LearningChannelFragment m21709v9() {
        return new LearningChannelFragment();
    }

    /* renamed from: w9 */
    private void m21710w9() {
        this.f18579i.m21697j().observe(getViewLifecycleOwner(), new Observer() { // from class: i8.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f129236a.m21711z9((LearningDataModel) obj);
            }
        });
        this.f18579i.m21694g().observe(getViewLifecycleOwner(), new Observer() { // from class: i8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f129237a.m21719y9(((Boolean) obj).booleanValue());
            }
        });
        this.f18579i.m21693f().observe(getViewLifecycleOwner(), new Observer() { // from class: i8.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f129238a.m21718x9(((Boolean) obj).booleanValue());
            }
        });
    }

    /* renamed from: A9 */
    public final void m21712A9() {
        C5992b.m20582d(this, this.f18579i.m21696i().getRobotId());
    }

    /* renamed from: B9 */
    public final void m21713B9() {
        C5992b.m20584f(this, this.f18579i.m21696i().getRobotId());
    }

    /* renamed from: D9 */
    public final void m21715D9(List<LearningClazz> list) {
        String strM21692e = this.f18579i.m21692e(list);
        if (TextUtils.isEmpty(strM21692e)) {
            return;
        }
        this.f18576f.setText(strM21692e);
    }

    /* renamed from: E9 */
    public final void m21716E9(LearningSource learningSource) {
        this.f18577g.setText(learningSource == null ? "分析数据" : learningSource.getDataSourceName());
    }

    @Subscribe
    public void onReceiveLearningAnalysisEvent(C35285a c35285a) {
        int i11 = c35285a.f133268a;
        if (i11 == 1) {
            m21715D9(c35285a.f133269b);
            if (this.f18579i.m21698k(c35285a.f133269b)) {
                m21716E9(null);
                return;
            }
            return;
        }
        if (i11 == 2) {
            m21716E9(c35285a.f133270c);
            this.f18579i.m21700m(c35285a.f133270c);
        } else if (i11 == 3) {
            m21717F9(c35285a.f133271d);
            this.f18579i.m21701n(c35285a.f133271d);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18575e = (HorizontalScrollView) view.findViewById(C5947R.id.scroll_view);
        this.f18576f = (TextView) view.findViewById(C5947R.id.tv_clazz);
        this.f18577g = (TextView) view.findViewById(C5947R.id.tv_source);
        this.f18578h = (TextView) view.findViewById(C5947R.id.tv_common_question);
        this.f18576f.setOnClickListener(this);
        this.f18577g.setOnClickListener(this);
        this.f18578h.setOnClickListener(this);
        EventBus.getDefault().register(this);
        m21710w9();
        m21708u9();
    }

    /* renamed from: x9 */
    public final void m21718x9(boolean z11) {
        if (z11) {
            m21716E9(null);
        }
    }

    /* renamed from: y9 */
    public final void m21719y9(boolean z11) {
        this.f18578h.setSelected(z11);
    }

    /* renamed from: u9 */
    private void m21708u9() {
        m21714C9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z9 */
    public void m21711z9(LearningDataModel<LearningRobot> learningDataModel) {
        if (learningDataModel.getResult() == 1) {
            m21715D9(C2884d.m3983g().m3989h(learningDataModel.getData()));
        }
    }

    /* renamed from: C9 */
    public final void m21714C9() {
        m20547j9().post(new Runnable() { // from class: i8.a
            @Override // java.lang.Runnable
            public final void run() {
                LearningChannelFragment.m21705r9(this.f129235a);
            }
        });
    }

    /* renamed from: F9 */
    public final void m21717F9(LearningSpecial learningSpecial) {
        if (learningSpecial.getSpecialData() != null) {
            this.f18577g.setText(learningSpecial.getSpecialData().getTitle());
        } else if (learningSpecial.getSpecialTopic() != null) {
            this.f18577g.setText(learningSpecial.getSpecialTopic().getTopic());
        } else {
            this.f18577g.setText(C5947R.string.cxai_analyze_data);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18576f) {
            m21712A9();
        } else if (view == this.f18577g) {
            m21713B9();
        } else if (view == this.f18578h) {
            this.f18579i.m21691d(true);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18579i = (LearningViewModel) new ViewModelProvider(requireParentFragment()).get(LearningViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_learning_fragment_channel, viewGroup, false);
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

    @Override // p876q7.InterfaceC39238l
    public void open() {
    }
}
