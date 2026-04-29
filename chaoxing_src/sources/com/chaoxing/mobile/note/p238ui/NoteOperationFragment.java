package com.chaoxing.mobile.note.p238ui;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteOperationFragment extends BaseFragment {

    /* renamed from: e */
    public List<C8623i> f65140e;

    /* renamed from: f */
    public InterfaceC9915k3 f65141f;

    /* renamed from: g */
    public List<View> f65142g;

    /* renamed from: h */
    public ViewPager f65143h;

    /* renamed from: i */
    public CirclePageIndicator f65144i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteOperationFragment$a */
    public class C18112a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C9868c4 f65145a;

        public C18112a(final C9868c4 val$expressionAdapter) {
            this.f65145a = val$expressionAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            C8623i c8623i = (C8623i) this.f65145a.getItem(position);
            if (NoteOperationFragment.this.f65141f != null) {
                NoteOperationFragment.this.f65141f.mo29754F1(c8623i.m32543b());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteOperationFragment$b */
    public class C18113b extends PagerAdapter {
        public C18113b() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) NoteOperationFragment.this.f65142g.get(position));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return NoteOperationFragment.this.f65142g.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            View view = (View) NoteOperationFragment.this.f65142g.get(position);
            container.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }
    }

    /* renamed from: m9 */
    private void m70921m9() throws Resources.NotFoundException {
        this.f65142g = new ArrayList();
        int size = ((this.f65140e.size() - 1) / 8) + 1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        int i11 = 0;
        while (i11 < size) {
            View viewInflate = layoutInflaterFrom.inflate(C25727R.layout.fra_operation_sub, (ViewGroup) null);
            GridView gridView = (GridView) C6783l.m24761k(viewInflate, C8207R.id.gv_operation);
            FragmentActivity activity = getActivity();
            List<C8623i> list = this.f65140e;
            int i12 = i11 * 8;
            i11++;
            C9868c4 c9868c4 = new C9868c4(activity, 1, list.subList(i12, Math.min(list.size(), i11 * 8)));
            gridView.setAdapter((ListAdapter) c9868c4);
            gridView.setOnItemClickListener(new C18112a(c9868c4));
            this.f65142g.add(viewInflate);
        }
        this.f65143h.setAdapter(new C18113b());
        this.f65144i.setViewPager(this.f65143h);
        if (size == 1) {
            this.f65144i.setVisibility(4);
        }
    }

    /* renamed from: l9 */
    public List<C8623i> m70922l9() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8623i(C8207R.string.attach_picture, C25727R.drawable.image_icon));
        arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
        arrayList.add(new C8623i(C8207R.string.attach_voice, C25727R.drawable.item_voice));
        arrayList.add(new C8623i(C8207R.string.attach_video, C25727R.drawable.item_chat_video));
        arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
        arrayList.add(new C8623i(C8207R.string.attach_local_file, C8207R.drawable.item_att_file));
        if (C39327a.f143003I) {
            arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
        }
        arrayList.add(new C8623i(C8207R.string.attach_group, C25727R.drawable.item_chat_group));
        arrayList.add(new C8623i(C8207R.string.attach_qa, C25727R.drawable.item_chat_qa));
        boolean z11 = C39327a.f143035m;
        arrayList.add(new C8623i(C8207R.string.attach_live, C25727R.drawable.item_chat_live));
        arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
        arrayList.add(new C8623i(C8207R.string.attach_linker, C8207R.drawable.item_chat_linkers));
        arrayList.add(new C8623i(C8207R.string.attach_grade, C25727R.drawable.item_chat_grade));
        return arrayList;
    }

    /* renamed from: n9 */
    public void m70923n9(InterfaceC9915k3 itemClickListener) {
        this.f65141f = itemClickListener;
    }

    public void setCurrentItem(int currentItem) {
        CirclePageIndicator circlePageIndicator = this.f65144i;
        if (circlePageIndicator != null) {
            circlePageIndicator.setCurrentItem(currentItem);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        this.f65140e = m70922l9();
        m70921m9();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.fra_operation, (ViewGroup) null);
        this.f65143h = (ViewPager) C6783l.m24761k(viewInflate, C8207R.id.viewPager);
        this.f65144i = (CirclePageIndicator) C6783l.m24761k(viewInflate, C8207R.id.vIndicator);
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
