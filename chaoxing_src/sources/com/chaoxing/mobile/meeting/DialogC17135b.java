package com.chaoxing.mobile.meeting;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.util.C22775j0;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.rongkecloud.multiVoice.RKCloudMeetingMuteType;
import com.rongkecloud.multiVoice.RKCloudMeetingUserBean;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.meeting.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC17135b extends Dialog implements View.OnClickListener {

    /* renamed from: m */
    public static final String f61194m = "ChaoXingMeeting";

    /* renamed from: a */
    public Context f61195a;

    /* renamed from: b */
    public TextView f61196b;

    /* renamed from: c */
    public TextView f61197c;

    /* renamed from: d */
    public TextView f61198d;

    /* renamed from: e */
    public TextView f61199e;

    /* renamed from: f */
    public TextView f61200f;

    /* renamed from: g */
    public RKCloudMeetingUserBean f61201g;

    /* renamed from: h */
    public String f61202h;

    /* renamed from: i */
    public C17145l f61203i;

    /* renamed from: j */
    public boolean f61204j;

    /* renamed from: k */
    public a f61205k;

    /* renamed from: l */
    public boolean f61206l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.b$a */
    public interface a {
        /* renamed from: a */
        void mo66399a(RKCloudMeetingUserBean bean, boolean isKickOut);
    }

    public DialogC17135b(Context context, String meetingRoomId, RKCloudMeetingUserBean userBean) {
        this(context, C8207R.style.schedule_calendar_happen_time_dialog_style);
        this.f61203i = C17145l.m66450y(context);
        this.f61202h = meetingRoomId;
        this.f61201g = userBean;
        this.f61204j = C26117w.m106852d(C22775j0.m91367f(context, "MEETTING_MAIN_LECTURE_NUM", ""), userBean.account);
    }

    /* renamed from: b */
    public void m66403b() {
        if (this.f61201g == null) {
            dismiss();
            return;
        }
        C6335d.m22919d().mo22909i("ChaoXingMeeting", "audioState: " + this.f61201g.audioState + "  videoState: " + this.f61201g.videoState);
        this.f61196b.setText(this.f61201g.audioState == 2 ? "关闭麦克风" : "打开麦克风");
        this.f61197c.setText(this.f61201g.videoState == 2 ? "关闭摄像头" : "打开摄像头");
        this.f61198d.setText(this.f61204j ? "取消主讲" : "设为主讲");
        this.f61199e.setText("移除会议室");
        this.f61200f.setText(EditorForHtmlFragment.f41743O1);
    }

    /* renamed from: c */
    public void m66404c(View view) {
        this.f61196b = (TextView) view.findViewById(C8207R.id.btn_meeting_manager_audio);
        this.f61197c = (TextView) view.findViewById(C8207R.id.btn_meeting_manager_video);
        this.f61198d = (TextView) view.findViewById(C8207R.id.btn_meeting_manager_main);
        this.f61199e = (TextView) view.findViewById(C8207R.id.btn_meeting_manager_kick_out);
        this.f61200f = (TextView) view.findViewById(C8207R.id.btn_meeting_manager_cancel);
        this.f61196b.setOnClickListener(this);
        this.f61197c.setOnClickListener(this);
        this.f61198d.setOnClickListener(this);
        this.f61199e.setOnClickListener(this);
        this.f61200f.setOnClickListener(this);
    }

    /* renamed from: d */
    public void m66405d(a meettingUserManageListener) {
        this.f61205k = meettingUserManageListener;
    }

    /* renamed from: a */
    public void m66402a() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            setCanceledOnTouchOutside(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        int i11 = 3;
        boolean z11 = false;
        if (id2 == C8207R.id.btn_meeting_manager_audio) {
            C17145l c17145l = this.f61203i;
            String str = this.f61202h;
            RKCloudMeetingUserBean rKCloudMeetingUserBean = this.f61201g;
            if (rKCloudMeetingUserBean.audioState == 2) {
                z11 = true;
            }
            c17145l.m66456F(str, z11, RKCloudMeetingMuteType.MEETING_MUTE_TYPE_AUDIO, rKCloudMeetingUserBean.account);
            RKCloudMeetingUserBean rKCloudMeetingUserBean2 = this.f61201g;
            if (rKCloudMeetingUserBean2.audioState != 2) {
                i11 = 2;
            }
            rKCloudMeetingUserBean2.audioState = i11;
        } else if (id2 == C8207R.id.btn_meeting_manager_video) {
            C17145l c17145l2 = this.f61203i;
            String str2 = this.f61202h;
            RKCloudMeetingUserBean rKCloudMeetingUserBean3 = this.f61201g;
            if (rKCloudMeetingUserBean3.videoState == 2) {
                z11 = true;
            }
            c17145l2.m66456F(str2, z11, RKCloudMeetingMuteType.MEETING_MUTE_TYPE_VIDEO, rKCloudMeetingUserBean3.account);
            RKCloudMeetingUserBean rKCloudMeetingUserBean4 = this.f61201g;
            if (rKCloudMeetingUserBean4.videoState != 2) {
                i11 = 2;
            }
            rKCloudMeetingUserBean4.videoState = i11;
        } else if (id2 == C8207R.id.btn_meeting_manager_main) {
            this.f61203i.m66453C(this.f61202h, this.f61201g.account, !this.f61204j);
        } else if (id2 == C8207R.id.btn_meeting_manager_kick_out) {
            this.f61203i.m66452B(this.f61202h, this.f61201g.account, true);
            this.f61206l = true;
        }
        a aVar = this.f61205k;
        if (aVar != null) {
            aVar.mo66399a(this.f61201g, this.f61206l);
        }
        dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m66402a();
        m66403b();
    }

    public DialogC17135b(Context context, int themeResId) {
        super(context, themeResId);
        this.f61195a = context;
        View viewInflate = getLayoutInflater().inflate(C8207R.layout.layout_meeting_manager_menu, (ViewGroup) null);
        requestWindowFeature(1);
        setContentView(viewInflate);
        m66404c(viewInflate);
    }
}
