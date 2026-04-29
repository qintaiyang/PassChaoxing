package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencehx.LessonMember;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.UserStatusData;
import com.chaoxing.mobile.conferencesw.bean.MeetRole;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.agora.rtc2.IRtcEngineEventHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MainMemberItemView extends RelativeLayout {

    /* renamed from: a */
    public ViewGroup f38616a;

    /* renamed from: b */
    public View f38617b;

    /* renamed from: c */
    public RoundedImageView f38618c;

    /* renamed from: d */
    public TextView f38619d;

    /* renamed from: e */
    public TextView f38620e;

    /* renamed from: f */
    public ViewGroup f38621f;

    /* renamed from: g */
    public UserStatusData f38622g;

    /* renamed from: h */
    public LiveData<ContactPersonInfo> f38623h;

    /* renamed from: i */
    public Observer<UserStatusData> f38624i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MainMemberItemView$a */
    public class ViewOnClickListenerC11368a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UserStatusData f38625a;

        public ViewOnClickListenerC11368a(final UserStatusData val$statusData) {
            this.f38625a = val$statusData;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            String str = this.f38625a.mUid + "";
            if (!TextUtils.isEmpty(str)) {
                MainMemberItemView.this.getContext().startActivity(C24702w.m101054a(MainMemberItemView.this.getContext(), str));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MainMemberItemView$b */
    public class C11369b implements Observer<UserStatusData> {
        public C11369b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(UserStatusData statusData) {
            if (MainMemberItemView.this.f38622g == null || statusData == null || MainMemberItemView.this.f38622g.mUid != statusData.mUid) {
                return;
            }
            MainMemberItemView mainMemberItemView = MainMemberItemView.this;
            mainMemberItemView.setRoleText(mainMemberItemView.f38622g);
            if (MainMemberItemView.this.f38622g.containStatus(8)) {
                MainMemberItemView.this.f38617b.setAlpha(0.0f);
                MainMemberItemView.this.f38621f.setAlpha(1.0f);
                return;
            }
            if (MainMemberItemView.this.f38622g.containStatus(2)) {
                MainMemberItemView.this.f38617b.setAlpha(0.0f);
                MainMemberItemView.this.f38621f.setAlpha(0.0f);
                return;
            }
            IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo = MainMemberItemView.this.f38622g.getAudioVolumeInfo();
            MainMemberItemView.this.f38621f.setAlpha(0.0f);
            if (audioVolumeInfo != null) {
                C6335d.m22919d().mo22905d("AudioVolumeInfo", "-----updateAvaterBg----=" + audioVolumeInfo.uid + "--==" + audioVolumeInfo.volume);
            } else {
                C6335d.m22919d().mo22905d("AudioVolumeInfo", "-----updateAvaterBg-----" + statusData.mUid + "audioVolumeInfo=null");
            }
            if (audioVolumeInfo == null || audioVolumeInfo.volume < LessonOnlineManager.m41732W3(MainMemberItemView.this.getContext()).m41847D3()) {
                MainMemberItemView.this.f38617b.setAlpha(0.0f);
            } else {
                MainMemberItemView.this.f38617b.setAlpha(1.0f);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MainMemberItemView$c */
    public class C11370c implements Observer<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ UserStatusData f38628a;

        /* renamed from: b */
        public final /* synthetic */ String f38629b;

        public C11370c(final UserStatusData val$userStatusData, final String val$puid) {
            this.f38628a = val$userStatusData;
            this.f38629b = val$puid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ContactPersonInfo personInfo) {
            UserStatusData userStatusData = this.f38628a;
            if (userStatusData == null) {
                return;
            }
            if (personInfo == null) {
                if (TextUtils.equals(this.f38629b, userStatusData.getPuid())) {
                    C26119y.m106942q(MainMemberItemView.this.getContext(), "", MainMemberItemView.this.f38618c, C25727R.drawable.icon_user_head_portrait);
                    MainMemberItemView mainMemberItemView = MainMemberItemView.this;
                    mainMemberItemView.m43687k(mainMemberItemView.f38619d, this.f38629b);
                    MainMemberItemView.this.f38623h.removeObserver(this);
                    return;
                }
                return;
            }
            if (TextUtils.equals(personInfo.getPuid(), this.f38628a.getPuid())) {
                LessonMember lessonMemberM43612u = C11350s1.m43545A().m43612u(personInfo);
                UserStatusData userStatusData2 = this.f38628a;
                if (userStatusData2 != null) {
                    userStatusData2.setLessonMember(lessonMemberM43612u);
                }
                C26119y.m106942q(MainMemberItemView.this.getContext(), personInfo.getPic(), MainMemberItemView.this.f38618c, C25727R.drawable.icon_user_head_portrait);
                MainMemberItemView mainMemberItemView2 = MainMemberItemView.this;
                mainMemberItemView2.m43687k(mainMemberItemView2.f38619d, personInfo.getShowName());
                MainMemberItemView.this.f38623h.removeObserver(this);
            }
        }
    }

    public MainMemberItemView(Context context) {
        super(context);
        this.f38624i = new C11369b();
        m43684h();
    }

    private void setCallStatus(UserStatusData statusData) {
        if (statusData.containStatus(8)) {
            this.f38621f.setAlpha(1.0f);
        } else {
            this.f38621f.setAlpha(0.0f);
        }
    }

    public UserStatusData getUserStatusData() {
        return this.f38622g;
    }

    /* renamed from: i */
    public final void m43685i(UserStatusData userStatusData) {
        String str = userStatusData.mUid + "";
        if (getContext() instanceof LifecycleOwner) {
            LiveData<ContactPersonInfo> liveData = this.f38623h;
            if (liveData != null) {
                liveData.removeObservers((LifecycleOwner) getContext());
            }
            LiveData<ContactPersonInfo> liveDataM98589n = C24197p.m98584k(getContext()).m98589n(str);
            this.f38623h = liveDataM98589n;
            liveDataM98589n.observe((LifecycleOwner) getContext(), new C11370c(userStatusData, str));
        }
    }

    public void setStatusData(UserStatusData statusData) {
        UserStatusData userStatusData = this.f38622g;
        if (userStatusData != null) {
            userStatusData.getLiveDataStatus().removeObserver(this.f38624i);
        }
        this.f38622g = statusData;
        if (statusData == null) {
            setVisibility(8);
            this.f38616a.setOnClickListener(null);
            return;
        }
        setVisibility(0);
        this.f38616a.setOnClickListener(new ViewOnClickListenerC11368a(statusData));
        setRoleText(this.f38622g);
        if (statusData.containStatus(2) || statusData.containStatus(8)) {
            this.f38617b.setAlpha(0.0f);
        }
        setCallStatus(statusData);
        m43688l();
        m43685i(statusData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRoleText(UserStatusData statusData) {
        boolean z11;
        int i11;
        int i12 = 1;
        if (statusData.getUid() == C11350s1.m43545A().f38513i) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f38620e.setAlpha(0.0f);
        MeetRole role = statusData.getRole();
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            this.f38620e.setAlpha(1.0f);
            sb2.append(getResources().getString(C8207R.string.course_online_course_me));
            if (role != MeetRole.STUDENT) {
                sb2.append(",");
            }
            i11 = 1;
        } else {
            i11 = 2;
        }
        if (C11350s1.m43563i0(role)) {
            sb2.append(getResources().getString(C8207R.string.course_online_teacher));
            this.f38620e.setAlpha(1.0f);
        } else if (role != MeetRole.ASSISTANT && role != MeetRole.ASS_SPECTATOR) {
            if (role == MeetRole.SPECTATOR) {
                sb2.append(getResources().getString(C8207R.string.course_online_bystander));
                this.f38620e.setAlpha(1.0f);
            } else {
                i12 = i11;
            }
        } else {
            sb2.append(getResources().getString(C8207R.string.course_online_assistant));
            this.f38620e.setAlpha(1.0f);
        }
        m43687k(this.f38620e, "(" + sb2.toString() + ")");
        m43686j(this.f38619d, i12);
    }

    /* renamed from: h */
    public final void m43684h() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.course_online_mian_member_item, (ViewGroup) null);
        this.f38616a = (ViewGroup) viewInflate.findViewById(C8207R.id.rl_avatar);
        this.f38618c = (RoundedImageView) viewInflate.findViewById(C8207R.id.iv_avatar);
        this.f38617b = viewInflate.findViewById(C8207R.id.view_avatar_speaker);
        this.f38619d = (TextView) viewInflate.findViewById(C8207R.id.tvName);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvRole);
        this.f38620e = textView;
        textView.setAlpha(0.0f);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(C8207R.id.rl_call);
        this.f38621f = viewGroup;
        viewGroup.setAlpha(0.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        addView(viewInflate, layoutParams);
    }

    /* renamed from: j */
    public final void m43686j(TextView tv2, int maxLine) {
        if (tv2.getMaxLines() != maxLine) {
            tv2.setMaxLines(maxLine);
        }
    }

    /* renamed from: k */
    public final void m43687k(TextView tv2, String currentText) {
        if (!currentText.equals(String.valueOf(tv2.getText()))) {
            tv2.setText(currentText);
        }
    }

    /* renamed from: l */
    public final void m43688l() {
        C6335d.m22919d().mo22905d("AudioVolumeInfo", "-----updateAvaterBg-----");
        if (this.f38622g != null && (getContext() instanceof LifecycleOwner)) {
            this.f38622g.getLiveDataStatus().observe((LifecycleOwner) getContext(), this.f38624i);
        }
    }

    public MainMemberItemView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f38624i = new C11369b();
        m43684h();
    }

    public MainMemberItemView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f38624i = new C11369b();
        m43684h();
    }
}
