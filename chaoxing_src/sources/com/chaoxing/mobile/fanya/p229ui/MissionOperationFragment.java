package com.chaoxing.mobile.fanya.p229ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.DragEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8623i;
import com.chaoxing.mobile.chat.p217ui.C9868c4;
import com.chaoxing.mobile.fanya.CourseAuthority;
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
public class MissionOperationFragment extends BaseFragment {

    /* renamed from: e */
    public List<C8623i> f44295e;

    /* renamed from: f */
    public InterfaceC12919g f44296f;

    /* renamed from: g */
    public List<View> f44297g;

    /* renamed from: h */
    public ViewPager f44298h;

    /* renamed from: i */
    public CirclePageIndicator f44299i;

    /* renamed from: j */
    public TextView f44300j;

    /* renamed from: k */
    public int f44301k;

    /* renamed from: l */
    public CourseAuthority f44302l;

    /* renamed from: m */
    public Course f44303m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionOperationFragment$a */
    public class ViewOnClickListenerC12913a implements View.OnClickListener {
        public ViewOnClickListenerC12913a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MissionOperationFragment.this.f44296f != null) {
                MissionOperationFragment.this.f44296f.mo48260a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionOperationFragment$b */
    public class ViewOnClickListenerC12914b implements View.OnClickListener {
        public ViewOnClickListenerC12914b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MissionOperationFragment.this.f44296f != null) {
                MissionOperationFragment.this.f44296f.mo48261b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionOperationFragment$c */
    public class ViewOnClickListenerC12915c implements View.OnClickListener {
        public ViewOnClickListenerC12915c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MissionOperationFragment.this.f44296f != null) {
                MissionOperationFragment.this.f44296f.mo48261b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionOperationFragment$d */
    public class ViewOnDragListenerC12916d implements View.OnDragListener {
        @Override // android.view.View.OnDragListener
        public boolean onDrag(View v11, DragEvent event) {
            return true;
        }

        public ViewOnDragListenerC12916d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionOperationFragment$e */
    public class C12917e implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C9868c4 f44308a;

        public C12917e(final C9868c4 val$expressionAdapter) {
            this.f44308a = val$expressionAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            C8623i c8623i = (C8623i) this.f44308a.getItem(position);
            if (MissionOperationFragment.this.f44296f != null) {
                MissionOperationFragment.this.f44296f.mo48259F1(c8623i.m32543b());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionOperationFragment$f */
    public class C12918f extends PagerAdapter {
        public C12918f() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) MissionOperationFragment.this.f44297g.get(position));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return MissionOperationFragment.this.f44297g.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            View view = (View) MissionOperationFragment.this.f44297g.get(position);
            container.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionOperationFragment$g */
    public interface InterfaceC12919g {
        /* renamed from: F1 */
        void mo48259F1(int operation);

        /* renamed from: a */
        void mo48260a();

        /* renamed from: b */
        void mo48261b();
    }

    /* renamed from: l9 */
    public final List<C8623i> m49901l9(int type) {
        ArrayList arrayList = new ArrayList();
        if (type == 1) {
            arrayList.add(new C8623i(C8207R.string.attach_sign_in, C25727R.drawable.item_chat_sign_in));
            arrayList.add(new C8623i(C8207R.string.attach_vote_question, C25727R.drawable.item_chat_qa));
            arrayList.add(new C8623i(C8207R.string.attach_preemptive_answer, C25727R.drawable.item_chat_preemptive_answer));
            arrayList.add(new C8623i(C8207R.string.attach_live, C25727R.drawable.item_chat_live));
            arrayList.add(new C8623i(C8207R.string.attach_grade, C25727R.drawable.item_chat_grade));
            arrayList.add(new C8623i(C8207R.string.attach_notice, C8207R.drawable.item_notice));
            return arrayList;
        }
        arrayList.add(new C8623i(C8207R.string.attach_sign_in, C25727R.drawable.item_chat_sign_in));
        arrayList.add(new C8623i(C8207R.string.attach_vote, C25727R.drawable.item_chat_vote));
        arrayList.add(new C8623i(C8207R.string.attach_sel_person, C25727R.drawable.item_chat_sel_person));
        arrayList.add(new C8623i(C8207R.string.attach_preemptive_answer, C25727R.drawable.item_chat_preemptive_answer));
        arrayList.add(new C8623i(C8207R.string.attach_discuss_mission, C25727R.drawable.item_chat_topic));
        arrayList.add(new C8623i(C8207R.string.attach_test_mission, C25727R.drawable.item_chat_test_mission));
        arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
        arrayList.add(new C8623i(C8207R.string.attach_vote_question, C25727R.drawable.item_chat_qa));
        arrayList.add(new C8623i(C8207R.string.attach_grade, C25727R.drawable.item_chat_grade));
        arrayList.add(new C8623i(C8207R.string.attach_missions, C25727R.drawable.item_mission_activies));
        arrayList.add(new C8623i(C8207R.string.att_class_task_timer, C25727R.drawable.ic_att_task_timer));
        arrayList.add(new C8623i(C8207R.string.attach_live, C25727R.drawable.item_chat_live));
        arrayList.add(new C8623i(C8207R.string.attach_picture, C25727R.drawable.image_icon));
        arrayList.add(new C8623i(C8207R.string.attach_video, C25727R.drawable.item_chat_video));
        arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C8207R.drawable.item_att_cloud));
        arrayList.add(new C8623i(C8207R.string.attach_local_pc_file, C8207R.drawable.item_att_file));
        arrayList.add(new C8623i(C8207R.string.attach_my, C25727R.drawable.item_chat_my));
        if (C39327a.f143003I) {
            arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
        }
        arrayList.add(new C8623i(C8207R.string.attach_linker, C8207R.drawable.item_chat_linkers));
        arrayList.add(new C8623i(C8207R.string.attach_student_feed_back, C25727R.drawable.item_student_feed_back));
        return arrayList;
    }

    /* renamed from: m9 */
    public final void m49902m9() throws Resources.NotFoundException {
        this.f44297g = new ArrayList();
        int size = ((this.f44295e.size() - 1) / 8) + 1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        int i11 = 0;
        while (i11 < size) {
            View viewInflate = layoutInflaterFrom.inflate(C25727R.layout.fra_operation_sub, (ViewGroup) null);
            GridView gridView = (GridView) C6783l.m24761k(viewInflate, C8207R.id.gv_operation);
            FragmentActivity activity = getActivity();
            List<C8623i> list = this.f44295e;
            int i12 = i11 * 8;
            i11++;
            C9868c4 c9868c4 = new C9868c4(activity, 1, list.subList(i12, Math.min(list.size(), i11 * 8)));
            gridView.setAdapter((ListAdapter) c9868c4);
            this.f44298h.setOnDragListener(new ViewOnDragListenerC12916d());
            gridView.setOnItemClickListener(new C12917e(c9868c4));
            this.f44297g.add(viewInflate);
        }
        this.f44298h.setAdapter(new C12918f());
        this.f44299i.setViewPager(this.f44298h);
        if (size == 1) {
            this.f44299i.setVisibility(4);
        }
    }

    /* renamed from: n9 */
    public final boolean m49903n9() {
        Course course = this.f44303m;
        return (course.mappingcourseid != 0) & (course != null);
    }

    /* renamed from: o9 */
    public void m49904o9(InterfaceC12919g itemClickListener) {
        this.f44296f = itemClickListener;
    }

    public void setCurrentItem(int currentItem) throws Resources.NotFoundException {
        CirclePageIndicator circlePageIndicator = this.f44299i;
        if (circlePageIndicator != null) {
            circlePageIndicator.setCurrentItem(currentItem);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        this.f44295e = m49901l9(this.f44301k);
        m49902m9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f44301k = arguments.getInt("type");
            this.f44302l = (CourseAuthority) arguments.getParcelable("courseAuthority");
            this.f44303m = (Course) arguments.getParcelable("course");
        }
        View viewInflate = inflater.inflate(C8207R.layout.mission_operation, (ViewGroup) null);
        this.f44298h = (ViewPager) viewInflate.findViewById(C8207R.id.viewPager);
        this.f44299i = (CirclePageIndicator) viewInflate.findViewById(C8207R.id.vIndicator);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(C8207R.id.fragment_content);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_personal_mission_library);
        this.f44300j = textView;
        if (this.f44301k == 1) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        this.f44300j.setOnClickListener(new ViewOnClickListenerC12913a());
        relativeLayout.setOnClickListener(new ViewOnClickListenerC12914b());
        ((TextView) viewInflate.findViewById(C8207R.id.tvCloseOpera)).setOnClickListener(new ViewOnClickListenerC12915c());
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
