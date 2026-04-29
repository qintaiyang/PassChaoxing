package com.chaoxing.mobile.notify.p239ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.DragEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8623i;
import com.chaoxing.mobile.chat.p217ui.C9868c4;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3;
import com.chaoxing.mobile.common.C10883e;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.viewpagerindicator.CirclePageIndicator;
import java.util.ArrayList;
import java.util.List;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeOperationFragment extends BaseFragment {

    /* renamed from: e */
    public List<C8623i> f70757e;

    /* renamed from: f */
    public InterfaceC9915k3 f70758f;

    /* renamed from: g */
    public List<View> f70759g;

    /* renamed from: h */
    public ViewPager f70760h;

    /* renamed from: i */
    public CirclePageIndicator f70761i;

    /* renamed from: j */
    public List<C8623i> f70762j;

    /* renamed from: k */
    public int f70763k = 0;

    /* renamed from: l */
    public int f70764l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeOperationFragment$a */
    public class ViewOnDragListenerC19350a implements View.OnDragListener {
        @Override // android.view.View.OnDragListener
        public boolean onDrag(View v11, DragEvent event) {
            return true;
        }

        public ViewOnDragListenerC19350a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeOperationFragment$b */
    public class C19351b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C9868c4 f70766a;

        public C19351b(final C9868c4 val$expressionAdapter) {
            this.f70766a = val$expressionAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            C8623i c8623i = (C8623i) this.f70766a.getItem(position);
            if (NoticeOperationFragment.this.f70758f != null) {
                NoticeOperationFragment.this.f70758f.mo29754F1(c8623i.m32543b());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeOperationFragment$c */
    public class C19352c extends PagerAdapter {
        public C19352c() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) NoticeOperationFragment.this.f70759g.get(position));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return NoticeOperationFragment.this.f70759g.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            View view = (View) NoticeOperationFragment.this.f70759g.get(position);
            container.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }
    }

    /* renamed from: m9 */
    private void m76195m9() throws Resources.NotFoundException {
        this.f70759g = new ArrayList();
        int size = ((this.f70757e.size() - 1) / 8) + 1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        int i11 = 0;
        while (i11 < size) {
            View viewInflate = layoutInflaterFrom.inflate(C25727R.layout.fra_operation_sub, (ViewGroup) null);
            GridView gridView = (GridView) C6783l.m24761k(viewInflate, C8207R.id.gv_operation);
            FragmentActivity activity = getActivity();
            List<C8623i> list = this.f70757e;
            int i12 = i11 * 8;
            i11++;
            C9868c4 c9868c4 = new C9868c4(activity, 1, list.subList(i12, Math.min(list.size(), i11 * 8)));
            gridView.setAdapter((ListAdapter) c9868c4);
            this.f70760h.setOnDragListener(new ViewOnDragListenerC19350a());
            gridView.setOnItemClickListener(new C19351b(c9868c4));
            this.f70759g.add(viewInflate);
        }
        this.f70760h.setAdapter(new C19352c());
        this.f70761i.setViewPager(this.f70760h);
        if (size == 1) {
            this.f70761i.setVisibility(4);
        }
    }

    /* renamed from: l9 */
    public List<C8623i> m76196l9() {
        ArrayList arrayList = new ArrayList();
        if (this.f70763k == C10883e.f36830N) {
            arrayList.add(new C8623i(C8207R.string.attach_picture, C25727R.drawable.image_icon));
            arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
            return arrayList;
        }
        if (this.f70764l == 1) {
            arrayList.add(new C8623i(C8207R.string.attach_picture, C25727R.drawable.image_icon));
            arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
            arrayList.add(new C8623i(C8207R.string.attach_voice_input, C25727R.drawable.icon_voice_input));
            arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
            arrayList.add(new C8623i(C8207R.string.attach_local_file, C8207R.drawable.item_att_file));
            if (C39327a.f143003I) {
                arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
            }
            arrayList.add(new C8623i(C8207R.string.attach_group, C25727R.drawable.item_chat_group));
            arrayList.add(new C8623i(C8207R.string.attach_qa, C25727R.drawable.item_chat_qa));
            arrayList.add(new C8623i(C8207R.string.attach_live, C25727R.drawable.item_chat_live));
            arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
            arrayList.add(new C8623i(C8207R.string.attach_linker, C8207R.drawable.item_chat_linkers));
            arrayList.add(new C8623i(C8207R.string.attach_sign_in, C25727R.drawable.item_chat_sign_in));
            arrayList.add(new C8623i(C8207R.string.attach_preemptive_answer, C25727R.drawable.item_chat_preemptive_answer));
            arrayList.add(new C8623i(C8207R.string.attach_grade, C25727R.drawable.item_chat_grade));
            return arrayList;
        }
        arrayList.add(new C8623i(C8207R.string.attach_picture, C25727R.drawable.image_icon));
        arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
        arrayList.add(new C8623i(C8207R.string.attach_voice_input, C25727R.drawable.icon_voice_input));
        arrayList.add(new C8623i(C8207R.string.attach_video, C25727R.drawable.item_chat_video));
        arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
        arrayList.add(new C8623i(C8207R.string.attach_local_file, C8207R.drawable.item_att_file));
        arrayList.add(new C8623i(C8207R.string.attach_qa, C25727R.drawable.item_chat_qa));
        boolean z11 = C39327a.f143035m;
        if (C39327a.f143003I) {
            arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
        }
        arrayList.add(new C8623i(C8207R.string.attach_group, C25727R.drawable.item_chat_group));
        arrayList.add(new C8623i(C8207R.string.attach_live, C25727R.drawable.item_chat_live));
        arrayList.add(new C8623i(C8207R.string.attach_sign_in, C25727R.drawable.item_chat_sign_in));
        arrayList.add(new C8623i(C8207R.string.attach_preemptive_answer, C25727R.drawable.item_chat_preemptive_answer));
        arrayList.add(new C8623i(C8207R.string.attach_grade, C25727R.drawable.item_chat_grade));
        arrayList.add(new C8623i(C8207R.string.attach_linker, C8207R.drawable.item_chat_linkers));
        arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
        arrayList.add(new C8623i(C8207R.string.attach_microcourse, C25727R.drawable.item_chat_weike));
        return arrayList;
    }

    /* renamed from: n9 */
    public void m76197n9(InterfaceC9915k3 itemClickListener) {
        this.f70758f = itemClickListener;
    }

    public void setCurrentItem(int currentItem) throws Resources.NotFoundException {
        CirclePageIndicator circlePageIndicator = this.f70761i;
        if (circlePageIndicator != null) {
            circlePageIndicator.setCurrentItem(currentItem);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        this.f70763k = arguments.getInt("UI_FLAG");
        this.f70764l = arguments.getInt("mFrom");
        this.f70757e = m76196l9();
        m76195m9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.fra_operation, (ViewGroup) null);
        this.f70760h = (ViewPager) viewInflate.findViewById(C8207R.id.viewPager);
        this.f70761i = (CirclePageIndicator) viewInflate.findViewById(C8207R.id.vIndicator);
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
}
