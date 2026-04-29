package com.chaoxing.mobile.meeting;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.meeting.DialogC17135b;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.rongkecloud.multiVoice.RKCloudMeeting;
import com.rongkecloud.multiVoice.RKCloudMeetingInfo;
import com.rongkecloud.multiVoice.RKCloudMeetingUserBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MeetingUserManagerFragment extends BaseFragment {

    /* renamed from: t */
    public static final String f61170t = "ChaoXingMeeting";

    /* renamed from: e */
    public CToolbar f61171e;

    /* renamed from: f */
    public SwitchButton f61172f;

    /* renamed from: g */
    public SwitchButton f61173g;

    /* renamed from: h */
    public ListView f61174h;

    /* renamed from: i */
    public TextView f61175i;

    /* renamed from: j */
    public C17141h f61176j;

    /* renamed from: l */
    public C17145l f61178l;

    /* renamed from: m */
    public DialogC17135b f61179m;

    /* renamed from: n */
    public RKCloudMeetingInfo f61180n;

    /* renamed from: k */
    public ArrayList<RKCloudMeetingUserBean> f61177k = new ArrayList<>();

    /* renamed from: o */
    public AdapterView.OnItemClickListener f61181o = new C17129a();

    /* renamed from: p */
    public CompoundButton.OnCheckedChangeListener f61182p = new C17130b();

    /* renamed from: q */
    public CompoundButton.OnCheckedChangeListener f61183q = new C17131c();

    /* renamed from: r */
    public CToolbar.InterfaceC8173c f61184r = new C17132d();

    /* renamed from: s */
    public DialogInterface.OnDismissListener f61185s = new DialogInterfaceOnDismissListenerC17133e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.meeting.MeetingUserManagerFragment$a */
    public class C17129a implements AdapterView.OnItemClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.meeting.MeetingUserManagerFragment$a$a */
        public class a implements DialogC17135b.a {

            /* renamed from: a */
            public final /* synthetic */ int f61187a;

            public a(final int val$position) {
                this.f61187a = val$position;
            }

            @Override // com.chaoxing.mobile.meeting.DialogC17135b.a
            /* renamed from: a */
            public void mo66399a(RKCloudMeetingUserBean bean, boolean isKickOut) {
                if (!isKickOut) {
                    MeetingUserManagerFragment.this.f61177k.set(this.f61187a, bean);
                    return;
                }
                MeetingUserManagerFragment.this.f61177k.remove(this.f61187a);
                MeetingUserManagerFragment.this.f61176j.notifyDataSetChanged();
                MeetingUserManagerFragment meetingUserManagerFragment = MeetingUserManagerFragment.this;
                if (meetingUserManagerFragment.f61177k != null) {
                    meetingUserManagerFragment.f61175i.setText("参与人： " + MeetingUserManagerFragment.this.f61177k.size());
                }
            }
        }

        public C17129a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            MeetingUserManagerFragment.this.f61179m = new DialogC17135b(MeetingUserManagerFragment.this.getContext(), C17145l.m66451z(), MeetingUserManagerFragment.this.f61177k.get(position));
            MeetingUserManagerFragment.this.f61179m.m66405d(new a(position));
            MeetingUserManagerFragment.this.f61179m.show();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.MeetingUserManagerFragment$b */
    public class C17130b implements CompoundButton.OnCheckedChangeListener {
        public C17130b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            MeetingUserManagerFragment.this.f61178l.m66455E(C17145l.m66451z(), isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.MeetingUserManagerFragment$c */
    public class C17131c implements CompoundButton.OnCheckedChangeListener {
        public C17131c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            MeetingUserManagerFragment.this.f61178l.m66457G(C17145l.m66451z(), isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.MeetingUserManagerFragment$d */
    public class C17132d implements CToolbar.InterfaceC8173c {
        public C17132d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == toolbar.getLeftAction()) {
                MeetingUserManagerFragment.this.getActivity().onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.MeetingUserManagerFragment$e */
    public class DialogInterfaceOnDismissListenerC17133e implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC17133e() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            MeetingUserManagerFragment.this.m66398j9();
        }
    }

    public void initView(View view) {
        this.f61171e = (CToolbar) view.findViewById(C8207R.id.meeting_manager_toolbar);
        this.f61175i = (TextView) view.findViewById(C8207R.id.user_count);
        this.f61172f = (SwitchButton) view.findViewById(C8207R.id.audio_down_switch);
        this.f61173g = (SwitchButton) view.findViewById(C8207R.id.video_down_switch);
        this.f61174h = (ListView) view.findViewById(C8207R.id.rv_meeting_userlist);
        this.f61171e.getTitleView().setText("会议管理");
        this.f61172f.setChecked(this.f61180n.currentMeetingAudioState);
        this.f61173g.setChecked(this.f61180n.currentMeetingVideoState);
        this.f61171e.setOnActionClickListener(this.f61184r);
        this.f61172f.setOnCheckedChangeListener(this.f61182p);
        this.f61173g.setOnCheckedChangeListener(this.f61183q);
        this.f61174h.setOnItemClickListener(this.f61181o);
    }

    /* renamed from: j9 */
    public void m66398j9() {
        Map<String, RKCloudMeetingUserBean> attendeeInfos = RKCloudMeeting.rkCloudMeetingManager.getAttendeeInfos();
        if (attendeeInfos == null) {
            return;
        }
        this.f61177k.clear();
        Iterator<Map.Entry<String, RKCloudMeetingUserBean>> it = attendeeInfos.entrySet().iterator();
        while (it.hasNext()) {
            this.f61177k.add(it.next().getValue());
        }
        this.f61176j.m66412f(this.f61177k);
        this.f61175i.setText("参与人： " + this.f61177k.size());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        super.onCreate(savedInstanceState);
        View viewInflate = inflater.inflate(C8207R.layout.activity_meeting_user_manager, (ViewGroup) null);
        this.f61178l = C17145l.m66450y(getContext());
        this.f61180n = RKCloudMeeting.rkCloudMeetingManager.getMeetingInfo();
        initView(viewInflate);
        C17141h c17141h = new C17141h(getContext(), this, this.f61177k);
        this.f61176j = c17141h;
        this.f61174h.setAdapter((ListAdapter) c17141h);
        m66398j9();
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
