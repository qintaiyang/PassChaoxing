package com.chaoxing.mobile.group.p230ui;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicOperationFragment extends BaseFragment {

    /* renamed from: e */
    public List<C8623i> f54711e;

    /* renamed from: f */
    public InterfaceC9915k3 f54712f;

    /* renamed from: g */
    public List<View> f54713g;

    /* renamed from: h */
    public ViewPager f54714h;

    /* renamed from: i */
    public CirclePageIndicator f54715i;

    /* renamed from: j */
    public List<C8623i> f54716j;

    /* renamed from: k */
    public boolean f54717k = false;

    /* renamed from: l */
    public boolean f54718l;

    /* renamed from: m */
    public boolean f54719m;

    /* renamed from: n */
    public boolean f54720n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicOperationFragment$a */
    public class ViewOnDragListenerC15595a implements View.OnDragListener {
        @Override // android.view.View.OnDragListener
        public boolean onDrag(View v11, DragEvent event) {
            return true;
        }

        public ViewOnDragListenerC15595a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicOperationFragment$b */
    public class C15596b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C9868c4 f54722a;

        public C15596b(final C9868c4 val$expressionAdapter) {
            this.f54722a = val$expressionAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            C8623i c8623i = (C8623i) this.f54722a.getItem(position);
            if (TopicOperationFragment.this.f54712f != null) {
                TopicOperationFragment.this.f54712f.mo29754F1(c8623i.m32543b());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicOperationFragment$c */
    public class C15597c extends PagerAdapter {
        public C15597c() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) TopicOperationFragment.this.f54713g.get(position));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return TopicOperationFragment.this.f54713g.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            View view = (View) TopicOperationFragment.this.f54713g.get(position);
            container.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }
    }

    /* renamed from: m9 */
    private void m60363m9() throws Resources.NotFoundException {
        this.f54713g = new ArrayList();
        int size = ((this.f54711e.size() - 1) / 8) + 1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        int i11 = 0;
        while (i11 < size) {
            View viewInflate = layoutInflaterFrom.inflate(C25727R.layout.fra_operation_sub, (ViewGroup) null);
            GridView gridView = (GridView) C6783l.m24761k(viewInflate, C8207R.id.gv_operation);
            FragmentActivity activity = getActivity();
            List<C8623i> list = this.f54711e;
            int i12 = i11 * 8;
            i11++;
            C9868c4 c9868c4 = new C9868c4(activity, 1, list.subList(i12, Math.min(list.size(), i11 * 8)));
            gridView.setAdapter((ListAdapter) c9868c4);
            this.f54714h.setOnDragListener(new ViewOnDragListenerC15595a());
            gridView.setOnItemClickListener(new C15596b(c9868c4));
            this.f54713g.add(viewInflate);
        }
        this.f54714h.setAdapter(new C15597c());
        this.f54715i.setViewPager(this.f54714h);
        if (size == 1) {
            this.f54715i.setVisibility(4);
        }
    }

    /* renamed from: l9 */
    public List<C8623i> m60364l9() {
        ArrayList arrayList = new ArrayList();
        if (C39327a.f143039q) {
            arrayList.add(new C8623i(C8207R.string.attach_picture, C25727R.drawable.image_icon));
            arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
            return arrayList;
        }
        if (this.f54720n) {
            arrayList.add(new C8623i(C8207R.string.attach_aubum, C25727R.drawable.image_icon));
        } else {
            arrayList.add(new C8623i(C8207R.string.attach_picture, C25727R.drawable.image_icon));
        }
        arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
        if (this.f54720n) {
            arrayList.add(new C8623i(C8207R.string.attach_voice_input, C25727R.drawable.icon_voice_input));
        } else {
            arrayList.add(new C8623i(C8207R.string.attach_voice, C25727R.drawable.item_voice));
        }
        if (!this.f54720n) {
            arrayList.add(new C8623i(C8207R.string.attach_video, C25727R.drawable.item_chat_video));
        }
        arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
        arrayList.add(new C8623i(C8207R.string.attach_local_file, C25727R.drawable.item_att_file));
        if (C39327a.f143003I) {
            arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
        }
        arrayList.add(new C8623i(C8207R.string.attach_grouplist, C8207R.drawable.item_wechat));
        if (!this.f54719m) {
            arrayList.add(new C8623i(C8207R.string.attach_qa, C25727R.drawable.item_chat_qa));
        }
        arrayList.add(new C8623i(C8207R.string.attach_live, C25727R.drawable.item_chat_live));
        arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
        arrayList.add(new C8623i(C8207R.string.attach_linker, C8207R.drawable.item_chat_linkers));
        boolean z11 = C39327a.f143035m;
        if (!this.f54719m && this.f54717k && this.f54718l) {
            arrayList.add(new C8623i(C8207R.string.attach_examination, C25727R.drawable.item_chat_test_mission));
        }
        if (this.f54718l && !this.f54719m) {
            arrayList.add(new C8623i(C8207R.string.attach_sign_in, C25727R.drawable.item_chat_sign_in));
        }
        return arrayList;
    }

    /* renamed from: n9 */
    public void m60365n9(boolean isCourseGroup) {
        this.f54719m = isCourseGroup;
    }

    /* renamed from: o9 */
    public void m60366o9(boolean isManager) {
        this.f54718l = isManager;
    }

    /* renamed from: p9 */
    public void m60367p9(InterfaceC9915k3 itemClickListener) {
        this.f54712f = itemClickListener;
    }

    /* renamed from: q9 */
    public void m60368q9(boolean reply) {
        this.f54720n = reply;
    }

    /* renamed from: r9 */
    public void m60369r9(List<C8623i> pReslist) {
        this.f54711e = pReslist;
    }

    /* renamed from: s9 */
    public void m60370s9(boolean showExam) {
        this.f54717k = showExam;
    }

    public void setCurrentItem(int currentItem) throws Resources.NotFoundException {
        CirclePageIndicator circlePageIndicator = this.f54715i;
        if (circlePageIndicator != null) {
            circlePageIndicator.setCurrentItem(currentItem);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        this.f54711e = m60364l9();
        m60363m9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.fra_operation, (ViewGroup) null);
        this.f54714h = (ViewPager) viewInflate.findViewById(C8207R.id.viewPager);
        this.f54715i = (CirclePageIndicator) viewInflate.findViewById(C8207R.id.vIndicator);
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
