package com.chaoxing.mobile.chat.p217ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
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
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8623i;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.main.Model.CurrentUserAuth;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.viewpagerindicator.CirclePageIndicator;
import java.util.ArrayList;
import java.util.List;
import p515dg.C32589a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatOperationFragment extends BaseFragment {

    /* renamed from: p */
    public static final String f29814p = "ChatOperationFragment";

    /* renamed from: e */
    public List<C8623i> f29815e;

    /* renamed from: f */
    public InterfaceC9915k3 f29816f;

    /* renamed from: g */
    public List<View> f29817g;

    /* renamed from: h */
    public ViewPager f29818h;

    /* renamed from: i */
    public CirclePageIndicator f29819i;

    /* renamed from: j */
    public PageType f29820j;

    /* renamed from: k */
    public boolean f29821k;

    /* renamed from: l */
    public boolean f29822l;

    /* renamed from: m */
    public ChatCourseInfo f29823m;

    /* renamed from: n */
    public boolean f29824n;

    /* renamed from: o */
    public GridView f29825o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatOperationFragment$a */
    public class C8853a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C9868c4 f29826a;

        public C8853a(final C9868c4 val$expressionAdapter) {
            this.f29826a = val$expressionAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            C8623i c8623i = (C8623i) this.f29826a.getItem(position);
            if (ChatOperationFragment.this.f29816f != null) {
                ChatOperationFragment.this.f29816f.mo29754F1(c8623i.m32543b());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatOperationFragment$b */
    public class C8854b extends PagerAdapter {
        public C8854b() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) ChatOperationFragment.this.f29817g.get(position));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return ChatOperationFragment.this.f29817g.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            View view = (View) ChatOperationFragment.this.f29817g.get(position);
            container.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }
    }

    /* renamed from: m9 */
    public List<C8623i> m34615m9() {
        ArrayList arrayList = new ArrayList();
        PageType pageType = this.f29820j;
        if (pageType == PageType.CHAT_AI) {
            arrayList.add(new C8623i(C8207R.string.album_title, C25727R.drawable.image_icon));
            arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
            arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
            return arrayList;
        }
        if (pageType == PageType.COURSE_CHAT_ACTIVITY || pageType == PageType.COURSE_CHAT_FRAGMENT) {
            if (this.f29822l) {
                ChatCourseInfo chatCourseInfo = this.f29823m;
                if (chatCourseInfo == null || !chatCourseInfo.isTeacher()) {
                    arrayList.add(new C8623i(C8207R.string.album_title, C25727R.drawable.image_icon));
                    arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
                    arrayList.add(new C8623i(C8207R.string.attach_voice_input, C25727R.drawable.icon_voice_input));
                    arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
                    arrayList.add(new C8623i(C8207R.string.attach_local_file, C25727R.drawable.item_att_file));
                    if (C39327a.f143003I) {
                        arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
                    }
                    arrayList.add(new C8623i(C8207R.string.attach_group, C25727R.drawable.item_chat_group));
                    arrayList.add(new C8623i(C8207R.string.attach_live, C25727R.drawable.item_chat_live));
                    arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
                    if (C32589a.f125944b && this.f29821k) {
                        arrayList.add(new C8623i(C8207R.string.chat_operation_group_call, C8207R.drawable.item_chat_group_call));
                    }
                } else {
                    arrayList.add(new C8623i(C8207R.string.course_task_active, C8207R.drawable.ic_class_chat_publish_activtiy2));
                    arrayList.add(new C8623i(C8207R.string.course_homework, C8207R.drawable.ic_class_chat_homework2));
                    arrayList.add(new C8623i(C8207R.string.btn_text_check_in, C8207R.drawable.ic_class_chat_clock_in2));
                    arrayList.add(new C8623i(C8207R.string.album_title, C25727R.drawable.image_icon));
                    arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
                    arrayList.add(new C8623i(C8207R.string.attach_voice_input, C25727R.drawable.icon_voice_input));
                    arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
                    arrayList.add(new C8623i(C8207R.string.attach_local_file, C25727R.drawable.item_att_file));
                    if (C39327a.f143003I) {
                        arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
                    }
                    arrayList.add(new C8623i(C8207R.string.btn_text_write, C25727R.drawable.icon_course_write_btn));
                    arrayList.add(new C8623i(C8207R.string.attach_group, C25727R.drawable.item_chat_group));
                    arrayList.add(new C8623i(C8207R.string.attach_live, C25727R.drawable.item_chat_live));
                    arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
                    if (C32589a.f125944b && this.f29821k) {
                        arrayList.add(new C8623i(C8207R.string.chat_operation_group_call, C8207R.drawable.item_chat_group_call));
                    }
                }
                arrayList.add(new C8623i(C8207R.string.chat_operation_group_solitaire, C8207R.drawable.item_chat_group_solitaire));
                return arrayList;
            }
            if (this.f29824n) {
                ChatCourseInfo chatCourseInfo2 = this.f29823m;
                if (chatCourseInfo2 == null || !chatCourseInfo2.isTeacher()) {
                    arrayList.add(new C8623i(C8207R.string.album_title, C25727R.drawable.image_icon));
                    arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
                    if (C39327a.f143003I) {
                        arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
                    }
                    arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
                    arrayList.add(new C8623i(C8207R.string.attach_local_file, C8207R.drawable.item_att_file));
                    arrayList.add(new C8623i(C8207R.string.attach_group, C25727R.drawable.item_chat_group));
                    arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
                } else {
                    arrayList.add(new C8623i(C8207R.string.album_title, C25727R.drawable.image_icon));
                    arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
                    if (C39327a.f143003I) {
                        arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
                    }
                    arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
                    arrayList.add(new C8623i(C8207R.string.attach_local_file, C8207R.drawable.item_att_file));
                    arrayList.add(new C8623i(C8207R.string.attach_group, C25727R.drawable.item_chat_group));
                    arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
                    arrayList.add(new C8623i(C8207R.string.attach_sign_in, C25727R.drawable.item_chat_sign_in));
                    arrayList.add(new C8623i(C8207R.string.attach_vote, C25727R.drawable.item_chat_vote));
                    arrayList.add(new C8623i(C8207R.string.attach_sel_person, C25727R.drawable.item_chat_sel_person));
                    arrayList.add(new C8623i(C8207R.string.attach_discuss_mission, C25727R.drawable.item_chat_topic));
                    arrayList.add(new C8623i(C8207R.string.attach_test_mission, C25727R.drawable.item_chat_test_mission));
                    arrayList.add(new C8623i(C8207R.string.attach_vote_question, C25727R.drawable.item_chat_qa));
                }
                arrayList.add(new C8623i(C8207R.string.chat_operation_group_solitaire, C8207R.drawable.item_chat_group_solitaire));
                return arrayList;
            }
            ChatCourseInfo chatCourseInfo3 = this.f29823m;
            if (chatCourseInfo3 == null || !chatCourseInfo3.isTeacher()) {
                arrayList.add(new C8623i(C8207R.string.album_title, C25727R.drawable.image_icon));
                arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
                arrayList.add(new C8623i(C8207R.string.attach_voice_input, C25727R.drawable.icon_voice_input));
                arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
                arrayList.add(new C8623i(C8207R.string.attach_local_file, C8207R.drawable.item_att_file));
                if (C39327a.f143003I) {
                    arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
                }
                arrayList.add(new C8623i(C8207R.string.attach_group, C25727R.drawable.item_chat_group));
                arrayList.add(new C8623i(C8207R.string.attach_live, C25727R.drawable.item_chat_live));
                arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
            } else {
                arrayList.add(new C8623i(C8207R.string.album_title, C25727R.drawable.image_icon));
                arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
                arrayList.add(new C8623i(C8207R.string.btn_text_check_in, C8207R.drawable.ic_class_chat_clock_in2));
                arrayList.add(new C8623i(C8207R.string.attach_voice_input, C25727R.drawable.icon_voice_input));
                arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
                arrayList.add(new C8623i(C8207R.string.attach_local_file, C8207R.drawable.item_att_file));
                if (C39327a.f143003I) {
                    arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
                }
                arrayList.add(new C8623i(C8207R.string.attach_group, C25727R.drawable.item_chat_group));
                arrayList.add(new C8623i(C8207R.string.attach_live, C25727R.drawable.item_chat_live));
                arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
            }
            if (C32589a.f125944b && this.f29821k) {
                arrayList.add(new C8623i(C8207R.string.chat_operation_group_call, C8207R.drawable.item_chat_group_call));
            }
            if (this.f29821k) {
                arrayList.add(new C8623i(C8207R.string.chat_operation_group_solitaire, C8207R.drawable.item_chat_group_solitaire));
            }
        } else {
            if (pageType != PageType.CHAT_ACTIVITY && pageType != PageType.CHAT_FRAGMENT) {
                arrayList.add(new C8623i(C8207R.string.album_title, C25727R.drawable.image_icon));
                arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
                arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
                arrayList.add(new C8623i(C8207R.string.attach_local_file, C8207R.drawable.item_att_file));
                if (C39327a.f143003I) {
                    arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
                }
                boolean z11 = C39327a.f143035m;
                arrayList.add(new C8623i(C8207R.string.attach_group, C25727R.drawable.item_chat_group));
                arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
                return arrayList;
            }
            if (this.f29821k) {
                arrayList.add(new C8623i(C8207R.string.album_title, C25727R.drawable.image_icon));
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
                boolean z12 = C39327a.f143035m;
                arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
                arrayList.add(new C8623i(C8207R.string.attach_sign_in, C25727R.drawable.item_chat_sign_in));
                arrayList.add(new C8623i(C8207R.string.attach_preemptive_answer, C25727R.drawable.item_chat_preemptive_answer));
                arrayList.add(new C8623i(C8207R.string.attach_grade, C25727R.drawable.item_chat_grade));
                arrayList.add(new C8623i(C8207R.string.attach_sel_person, C25727R.drawable.item_chat_sel_person));
            } else {
                arrayList.add(new C8623i(C8207R.string.album_title, C25727R.drawable.image_icon));
                arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
                arrayList.add(new C8623i(C8207R.string.attach_voice_input, C25727R.drawable.icon_voice_input));
                arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
                arrayList.add(new C8623i(C8207R.string.attach_local_file, C8207R.drawable.item_att_file));
                if (C39327a.f143003I) {
                    arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
                }
                if (!TextUtils.equals("0", AccountManager.m97946E().m97969F().getFid()) && !C39327a.f143039q) {
                    arrayList.add(new C8623i(C8207R.string.attach_voice_call, C8207R.drawable.item_chat_voice));
                }
                boolean z13 = C39327a.f143035m;
                arrayList.add(new C8623i(C8207R.string.attach_group, C25727R.drawable.item_chat_group));
                arrayList.add(new C8623i(C8207R.string.attach_live, C25727R.drawable.item_chat_live));
                arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
                if (m34616o9()) {
                    arrayList.add(new C8623i(C8207R.string.attach_positive_feedback, C8207R.drawable.icon_attach_positive_feedback));
                }
                arrayList.add(new C8623i(C8207R.string.chat_operation_shake, C8207R.drawable.icon_chat_operation_shake));
            }
            if (C32589a.f125944b && this.f29821k) {
                arrayList.add(new C8623i(C8207R.string.chat_operation_group_call, C8207R.drawable.item_chat_group_call));
            }
            if (this.f29821k) {
                arrayList.add(new C8623i(C8207R.string.chat_operation_group_solitaire, C8207R.drawable.item_chat_group_solitaire));
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m34611j9(ChatOperationFragment chatOperationFragment) {
        GridView gridView = chatOperationFragment.f29825o;
        if (gridView == null || gridView.getChildAt(0) == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f29814p, "gridView requestFocus");
        View childAt = chatOperationFragment.f29825o.getChildAt(0);
        childAt.setFocusable(true);
        childAt.setFocusableInTouchMode(true);
        childAt.requestFocus();
        childAt.setFocusable(false);
        childAt.setFocusableInTouchMode(false);
    }

    /* renamed from: p9 */
    public void m34617p9(InterfaceC9915k3 itemClickListener) {
        this.f29816f = itemClickListener;
    }

    public void setCurrentItem(int currentItem) {
        CirclePageIndicator circlePageIndicator = this.f29819i;
        if (circlePageIndicator != null) {
            circlePageIndicator.setCurrentItem(currentItem);
        }
    }

    /* renamed from: n9 */
    private void m34614n9() throws Resources.NotFoundException {
        C6335d.m22919d().m23008u().mo22909i(f29814p, "initGridChildView");
        this.f29817g = new ArrayList();
        int size = ((this.f29815e.size() - 1) / 8) + 1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        int i11 = 0;
        while (i11 < size) {
            View viewInflate = layoutInflaterFrom.inflate(C25727R.layout.fra_operation_sub, (ViewGroup) null);
            GridView gridView = (GridView) C6783l.m24761k(viewInflate, C8207R.id.gv_operation);
            FragmentActivity activity = getActivity();
            List<C8623i> list = this.f29815e;
            int i12 = i11 + 1;
            C9868c4 c9868c4 = new C9868c4(activity, 1, list.subList(i11 * 8, Math.min(list.size(), i12 * 8)));
            gridView.setAdapter((ListAdapter) c9868c4);
            if (i11 == 0) {
                this.f29825o = gridView;
            }
            gridView.setOnItemClickListener(new C8853a(c9868c4));
            this.f29817g.add(viewInflate);
            i11 = i12;
        }
        this.f29818h.setAdapter(new C8854b());
        this.f29819i.setViewPager(this.f29818h);
        if (size == 1) {
            this.f29819i.setVisibility(4);
        }
    }

    /* renamed from: o9 */
    public boolean m34616o9() {
        CurrentUserAuth currentUserAuthM66321e = C17116d.m66319d().m66321e();
        if (currentUserAuthM66321e == null || currentUserAuthM66321e.getRole() != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        C6335d.m22919d().m23008u().mo22909i(f29814p, "onActivityCreated");
        this.f29815e = m34615m9();
        if (getActivity() instanceof InterfaceC9915k3) {
            this.f29816f = (InterfaceC9915k3) getActivity();
        }
        m34614n9();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.fra_operation, (ViewGroup) null);
        this.f29818h = (ViewPager) C6783l.m24761k(viewInflate, C8207R.id.viewPager);
        this.f29819i = (CirclePageIndicator) C6783l.m24761k(viewInflate, C8207R.id.vIndicator);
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

    /* renamed from: q9 */
    public void m34618q9(PageType type, boolean isGroupChat, boolean isClassGroup, ChatCourseInfo chatCourseInfo, boolean isMeetingChat) {
        C6335d.m22919d().m23008u().mo22909i(f29814p, "setOperaInfo =" + type + " ;isClassGroup = " + isGroupChat + "; chatCourseInfo = " + chatCourseInfo + ";isClassGroup =" + isClassGroup + ";isMeetingChat = " + isMeetingChat);
        this.f29820j = type;
        this.f29821k = isGroupChat;
        this.f29822l = isClassGroup;
        this.f29823m = chatCourseInfo;
        this.f29824n = isMeetingChat;
        m22178i9().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.l
            @Override // java.lang.Runnable
            public final void run() {
                ChatOperationFragment.m34611j9(this.f33148a);
            }
        }, 300L);
    }
}
