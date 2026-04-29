package com.chaoxing.mobile.conferencehx;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferenceys.C11444d;
import com.chaoxing.mobile.conferenceys.InterfaceC11441a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.rongkecloud.multiVoice.RKCloudMeeting;
import com.rongkecloud.multiVoice.RKCloudMeetingUserBean;
import com.rongkecloud.sdkbase.RKCloud;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p693js.C35189c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LessonMemberFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: e */
    public TextView f36948e;

    /* renamed from: f */
    public TextView f36949f;

    /* renamed from: g */
    public SwipeRecyclerView f36950g;

    /* renamed from: i */
    public LessonMemberAdapter f36952i;

    /* renamed from: j */
    public C11444d f36953j;

    /* renamed from: l */
    public View f36955l;

    /* renamed from: h */
    public List<LessonMember> f36951h = new ArrayList();

    /* renamed from: k */
    public final String f36954k = getClass().getSimpleName();

    /* renamed from: m */
    public InterfaceC11441a f36956m = new C10902a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencehx.LessonMemberFragment$a */
    public class C10902a implements InterfaceC11441a {
        @Override // com.chaoxing.mobile.conferenceys.InterfaceC11441a
        /* renamed from: d */
        public void mo41543d(int state) {
            if (state == 2) {
                C6335d.m22919d().mo22909i(LessonMemberFragment.this.f36954k, "当前会议状态有变更：" + state + "会议状态：会议结束");
                LessonMemberFragment.this.m41537k9();
                return;
            }
            if (state == 3) {
                C6335d.m22919d().mo22909i(LessonMemberFragment.this.f36954k, "当前会议状态有变更：" + state + "会议状态：会场静音");
                LessonMemberFragment.this.m41537k9();
                return;
            }
            if (state == 4) {
                C6335d.m22919d().mo22909i(LessonMemberFragment.this.f36954k, "当前会议状态有变更：" + state + "会议状态：取消会场静音");
                LessonMemberFragment.this.m41537k9();
                return;
            }
            if (state == 5) {
                C6335d.m22919d().mo22909i(LessonMemberFragment.this.f36954k, "当前会议状态有变更：" + state + "会场关闭视频");
                return;
            }
            if (state != 6) {
                return;
            }
            C6335d.m22919d().mo22909i(LessonMemberFragment.this.f36954k, "当前会议状态有变更：" + state + "会场取消关闭视频");
        }

        public C10902a() {
        }

        @Override // com.chaoxing.mobile.conferenceys.InterfaceC11441a
        /* renamed from: e */
        public void mo41544e() {
            LessonMemberFragment.this.m41537k9();
        }

        @Override // com.chaoxing.mobile.conferenceys.InterfaceC11441a
        /* renamed from: a */
        public void mo41540a(String account, int state) {
            C6335d.m22919d().mo22909i(LessonMemberFragment.this.f36954k, "会议成员状态变更： " + account + " : " + state);
            switch (state) {
                case 1:
                    String.format("用户= %s 状态 = 进入会议", account);
                    LessonMemberFragment.this.m41537k9();
                    break;
                case 2:
                    String.format("用户= %s 状态 = 离开会议", account);
                    LessonMemberFragment.this.m41537k9();
                    break;
                case 3:
                    String.format("用户= %s 状态 = 取消静音", account);
                    LessonMemberFragment.this.m41537k9();
                    break;
                case 4:
                    String.format("用户= %s 状态 = 静音", account);
                    LessonMemberFragment.this.m41537k9();
                    break;
                case 5:
                    String.format("用户= %s 状态 = 被静音", account);
                    LessonMemberFragment.this.m41537k9();
                    break;
                case 6:
                    String.format("用户= %s 状态 = 开启视频", account);
                    break;
                case 7:
                    String.format("用户= %s 状态 = 关闭视频", account);
                    break;
                case 8:
                    String.format("用户= %s 状态 = 被关闭视频", account);
                    break;
                case 9:
                    if (!TextUtils.equals(RKCloud.getUserName(), account)) {
                        LessonMemberFragment.this.m41537k9();
                    }
                    String.format("用户= %s 状态 = 被踢出", account);
                    break;
                case 13:
                    String.format("用户= %s 状态 = 成为主持人", account);
                    break;
                case 14:
                    String.format("用户= %s 状态 = 成为非主持人", account);
                    break;
                case 15:
                    String.format("用户= %s 状态 = 开启屏幕共享", account);
                    break;
                case 16:
                    String.format("用户= %s 状态 = 关闭屏幕共享", account);
                    break;
            }
        }

        @Override // com.chaoxing.mobile.conferenceys.InterfaceC11441a
        /* renamed from: b */
        public void mo41541b(int state, int stateReason) {
            C6335d.m22919d().mo22909i(LessonMemberFragment.this.f36954k, "会议呼叫状态：  " + state + "   状态码码：   " + stateReason);
            if (state == 4) {
                if (stateReason == 4001) {
                    C6335d.m22919d().mo22909i(LessonMemberFragment.this.f36954k, "会议不存在");
                } else if (stateReason == 4003) {
                    C6335d.m22919d().mo22909i(LessonMemberFragment.this.f36954k, "进入多人音视频超时");
                }
                if (!C26119y.m106919e0(LessonMemberFragment.this.getActivity())) {
                    LessonMemberFragment.this.getActivity().finish();
                }
            }
        }

        @Override // com.chaoxing.mobile.conferenceys.InterfaceC11441a
        /* renamed from: f */
        public void mo41545f(boolean visible) {
        }

        @Override // com.chaoxing.mobile.conferenceys.InterfaceC11441a
        /* renamed from: c */
        public void mo41542c(int part, int errorCode) {
        }
    }

    private void initView(View view) {
        this.f36955l = view.findViewById(C8207R.id.rl_bottom);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_speeker);
        this.f36948e = textView;
        textView.setVisibility(8);
        this.f36949f = (TextView) view.findViewById(C8207R.id.tvQuite);
        this.f36955l.setVisibility(8);
        this.f36950g = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_speeker);
        this.f36949f.setOnClickListener(this);
    }

    /* renamed from: k9 */
    public void m41537k9() {
        Map<String, RKCloudMeetingUserBean> attendeeInfos = RKCloudMeeting.rkCloudMeetingManager.getAttendeeInfos();
        if (attendeeInfos == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        Iterator<Map.Entry<String, RKCloudMeetingUserBean>> it = attendeeInfos.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        this.f36951h.clear();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            RKCloudMeetingUserBean rKCloudMeetingUserBean = (RKCloudMeetingUserBean) it2.next();
            String str = rKCloudMeetingUserBean.account;
            ContactPersonInfo contactPersonInfoM41538l9 = m41538l9(str);
            LessonMember lessonMember = new LessonMember();
            if (contactPersonInfoM41538l9 != null) {
                lessonMember.setUid(contactPersonInfoM41538l9.getUid());
                lessonMember.setPuid(contactPersonInfoM41538l9.getPuid());
                lessonMember.setName(contactPersonInfoM41538l9.getShowName());
                lessonMember.setPic(contactPersonInfoM41538l9.getPic());
                lessonMember.setUsername(contactPersonInfoM41538l9.getName());
                lessonMember.setAudioOff(rKCloudMeetingUserBean.audioState);
                lessonMember.setVideoOff(rKCloudMeetingUserBean.videoState);
            } else {
                lessonMember.setUid(str);
                lessonMember.setPuid("");
                lessonMember.setName(str);
                lessonMember.setPic(null);
                lessonMember.setUsername(str);
                lessonMember.setAudioOff(rKCloudMeetingUserBean.audioState);
                lessonMember.setVideoOff(rKCloudMeetingUserBean.videoState);
            }
            if (C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), lessonMember.getUid())) {
                this.f36955l.setVisibility(0);
                if (RKCloudMeeting.rkCloudMeetingManager.getMeetingInfo().currentMeetingAudioState) {
                    this.f36949f.setText("全员静音");
                } else {
                    this.f36949f.setText("取消全员静音");
                }
            }
            this.f36951h.add(lessonMember);
        }
        this.f36952i.notifyDataSetChanged();
    }

    /* renamed from: m9 */
    public void m41539m9(List<LessonMember> lessonMembers) {
        this.f36951h = lessonMembers;
        this.f36952i.notifyDataSetChanged();
    }

    /* renamed from: l9 */
    public ContactPersonInfo m41538l9(String uid) {
        try {
            return C35189c.m139842N(getContext()).m139874Q(uid);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        C11444d c11444dM43907j = C11444d.m43907j(getContext().getApplicationContext());
        this.f36953j = c11444dM43907j;
        c11444dM43907j.m43914e(this.f36956m);
        this.f36952i = new LessonMemberAdapter(getContext(), this.f36951h);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f36950g.setLayoutManager(linearLayoutManager);
        this.f36950g.setAdapter(this.f36952i);
        this.f36950g.setHasFixedSize(true);
        this.f36952i.notifyDataSetChanged();
        m41537k9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f36949f) {
            this.f36953j.m43924q(C11444d.m43908k(), !RKCloudMeeting.rkCloudMeetingManager.getMeetingInfo().currentMeetingAudioState);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_lesson_member, container, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f36952i.notifyDataSetChanged();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
