package com.chaoxing.libhtmleditor.p215ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.libhtmleditor.C7662R;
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
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p810od.C38139f;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class OperationFragment extends BaseFragment {

    /* renamed from: e */
    public List<C8623i> f25871e;

    /* renamed from: f */
    public InterfaceC9915k3 f25872f;

    /* renamed from: g */
    public ViewPager f25873g;

    /* renamed from: h */
    public CirclePageIndicator f25874h;

    /* renamed from: i */
    public List<String> f25875i = new ArrayList();

    /* renamed from: j */
    public C7944b f25876j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.OperationFragment$a */
    public class C7943a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C9868c4 f25877a;

        public C7943a(C9868c4 c9868c4) {
            this.f25877a = c9868c4;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            C8623i c8623i = (C8623i) this.f25877a.getItem(i11);
            if (OperationFragment.this.f25872f != null) {
                OperationFragment.this.f25872f.mo29754F1(c8623i.m32543b());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.OperationFragment$b */
    public class C7944b extends PagerAdapter {

        /* renamed from: a */
        public List<View> f25879a;

        public C7944b(List<View> list) {
            this.f25879a = list;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
            viewGroup.removeView(this.f25879a.get(i11));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f25879a.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            View view = this.f25879a.get(i11);
            viewGroup.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    /* renamed from: l9 */
    private void m30134l9() throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        int size = ((this.f25871e.size() - 1) / 8) + 1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        int i11 = 0;
        while (i11 < size) {
            View viewInflate = layoutInflaterFrom.inflate(C25727R.layout.fra_operation_sub, (ViewGroup) null);
            GridView gridView = (GridView) C6783l.m24761k(viewInflate, C25727R.id.gv_operation);
            FragmentActivity activity = getActivity();
            List<C8623i> list = this.f25871e;
            int i12 = i11 * 8;
            i11++;
            C9868c4 c9868c4 = new C9868c4(activity, 1, list.subList(i12, Math.min(list.size(), i11 * 8)));
            gridView.setAdapter((ListAdapter) c9868c4);
            gridView.setOnItemClickListener(new C7943a(c9868c4));
            arrayList.add(viewInflate);
        }
        this.f25873g.setAdapter(new C7944b(arrayList));
        this.f25874h.setViewPager(this.f25873g);
        if (size == 1) {
            this.f25874h.setVisibility(4);
        }
    }

    /* renamed from: k9 */
    public List<C8623i> m30135k9() {
        ArrayList arrayList = new ArrayList();
        List<String> list = this.f25875i;
        if (list == null || list.size() != 0) {
            for (int i11 = 0; i11 < this.f25875i.size(); i11++) {
                if (this.f25875i.get(i11).equals(getResources().getString(C7662R.string.attach_aubum))) {
                    arrayList.add(new C8623i(C7662R.string.attach_aubum, C25727R.drawable.image_icon));
                } else if (this.f25875i.get(i11).equals(getResources().getString(C7662R.string.attach_take_pic))) {
                    arrayList.add(new C8623i(C7662R.string.attach_take_pic, C25727R.drawable.photograph_icon));
                } else if (this.f25875i.get(i11).equals(getResources().getString(C7662R.string.attach_voice))) {
                    arrayList.add(new C8623i(C7662R.string.attach_voice, C25727R.drawable.item_voice));
                } else if (this.f25875i.get(i11).equals(getResources().getString(C25727R.string.attach_yun_pan))) {
                    arrayList.add(new C8623i(C25727R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
                } else if (this.f25875i.get(i11).equals(getResources().getString(C7662R.string.attach_file))) {
                    arrayList.add(new C8623i(C7662R.string.attach_file, C25727R.drawable.item_att_file));
                } else if (this.f25875i.get(i11).equals(getResources().getString(C7662R.string.attach_test))) {
                    arrayList.add(new C8623i(C7662R.string.attach_test, C25727R.drawable.item_cy_tools));
                } else if (this.f25875i.get(i11).equals(getResources().getString(C7662R.string.attach_select_chapter))) {
                    arrayList.add(new C8623i(C7662R.string.attach_select_chapter, C25727R.drawable.item_chat_knowledge));
                } else if (this.f25875i.get(i11).equals(getResources().getString(C7662R.string.attach_note))) {
                    if (C39327a.f143003I) {
                        arrayList.add(new C8623i(C7662R.string.attach_note, C25727R.drawable.item_chat_note));
                    }
                } else if (this.f25875i.get(i11).equals(getResources().getString(C7662R.string.attach_qa))) {
                    arrayList.add(new C8623i(C7662R.string.attach_qa, C25727R.drawable.item_chat_qa));
                } else if (this.f25875i.get(i11).equals(getResources().getString(C7662R.string.attach_topic))) {
                    arrayList.add(new C8623i(C7662R.string.attach_topic, C25727R.drawable.item_chat_topic));
                } else if (this.f25875i.get(i11).equals(getResources().getString(C7662R.string.attach_resoure_ku))) {
                    arrayList.add(new C8623i(C7662R.string.attach_resoure_ku, C25727R.drawable.item_att_reslib));
                } else if (this.f25875i.get(i11).equals(getResources().getString(C7662R.string.attach_linker))) {
                    arrayList.add(new C8623i(C7662R.string.attach_linker, C25727R.drawable.item_chat_linkers));
                } else if (this.f25875i.get(i11).equals(getResources().getString(C7662R.string.attach_experience))) {
                    arrayList.add(new C8623i(C7662R.string.attach_experience, C25727R.drawable.item_experience));
                }
            }
        } else {
            arrayList.add(new C8623i(C7662R.string.attach_aubum, C25727R.drawable.image_icon));
            arrayList.add(new C8623i(C7662R.string.attach_take_pic, C25727R.drawable.photograph_icon));
            arrayList.add(new C8623i(C7662R.string.attach_voice, C25727R.drawable.item_voice));
            arrayList.add(new C8623i(C25727R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
            arrayList.add(new C8623i(C7662R.string.attach_file, C25727R.drawable.item_att_file));
            if (C39327a.f143003I) {
                arrayList.add(new C8623i(C7662R.string.attach_note, C25727R.drawable.item_chat_note));
            }
            arrayList.add(new C8623i(C7662R.string.attach_qa, C25727R.drawable.item_chat_qa));
            arrayList.add(new C8623i(C7662R.string.attach_linker, C25727R.drawable.item_chat_linkers));
            arrayList.add(new C8623i(C7662R.string.attach_topic, C25727R.drawable.item_chat_topic));
            arrayList.add(new C8623i(C7662R.string.attach_select_chapter, C25727R.drawable.item_chat_knowledge));
            arrayList.add(new C8623i(C7662R.string.attach_test, C25727R.drawable.item_cy_tools));
            arrayList.add(new C8623i(C7662R.string.attach_experience, C25727R.drawable.item_experience));
        }
        C6335d.m22919d().mo22907e("TTA", "***********reslist:************" + arrayList.size());
        return arrayList;
    }

    /* renamed from: m9 */
    public void m30136m9(InterfaceC9915k3 interfaceC9915k3) {
        this.f25872f = interfaceC9915k3;
    }

    public void setCurrentItem(int i11) throws Resources.NotFoundException {
        CirclePageIndicator circlePageIndicator = this.f25874h;
        if (circlePageIndicator != null) {
            circlePageIndicator.setCurrentItem(i11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f25875i = arguments.getStringArrayList("list_tools");
        }
        this.f25871e = m30135k9();
        m30134l9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C25727R.layout.fra_operation, (ViewGroup) null);
        this.f25873g = (ViewPager) C6783l.m24761k(viewInflate, C25727R.id.viewPager);
        this.f25874h = (CirclePageIndicator) C6783l.m24761k(viewInflate, C25727R.id.vIndicator);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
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

    @Subscribe
    public void updateOperationRes(C38139f c38139f) throws Resources.NotFoundException {
        if (getActivity() == c38139f.m157012a()) {
            this.f25875i = c38139f.m157013b();
            this.f25871e = m30135k9();
            m30134l9();
            C7944b c7944b = this.f25876j;
            if (c7944b != null) {
                c7944b.notifyDataSetChanged();
            }
        }
    }
}
