package com.chaoxing.mobile.conferencesw;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.common.SelectPersonFragment;
import com.chaoxing.mobile.conferencehx.LessonMember;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter;
import com.chaoxing.mobile.conferencesw.bean.AgoraAudioVolumeInfo;
import com.chaoxing.mobile.conferencesw.bean.LessonGroupData;
import com.chaoxing.mobile.conferencesw.bean.MeetRole;
import com.chaoxing.mobile.conferencesw.bean.TokenInfo;
import com.chaoxing.mobile.course.persistence.C11563d;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.manager.C24192k;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26103i;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView2;
import de.C32518b;
import io.agora.rtc2.IRtcEngineEventHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1084xf.C41385d;
import p1084xf.C41390i;
import p1084xf.C41391j;
import p1084xf.C41393l;
import p1084xf.C41396o;
import p1084xf.C41400s;
import p1119yd.C41628a;
import p693js.C35189c;
import p921rh.C39569b;
import p983ub.C40492a;
import wf.C41201c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LessonMemberSwFragment extends BaseFragment implements View.OnClickListener, LessonOnlineManager.InterfaceC10943b5, TextView.OnEditorActionListener, TextWatcher, OnlineCourseMemberAdapter.InterfaceC11194h, OnlineCourseMemberAdapter.InterfaceC11193g {

    /* renamed from: Y0 */
    public static final String f37045Y0 = "LessonMemberSwFragment";

    /* renamed from: Z0 */
    public static int f37046Z0 = 1000;

    /* renamed from: a1 */
    public static String f37047a1 = "https://k.chaoxing.com/res/app/meet/group/createActivity.html?uuid=%s&classId=%s";

    /* renamed from: b1 */
    public static final int f37048b1 = 100;

    /* renamed from: A */
    public TextView f37049A;

    /* renamed from: B */
    public TextView f37050B;

    /* renamed from: C */
    public RelativeLayout f37051C;

    /* renamed from: C0 */
    public boolean f37052C0;

    /* renamed from: D */
    public RelativeLayout f37053D;

    /* renamed from: E */
    public RelativeLayout f37054E;

    /* renamed from: F */
    public RelativeLayout f37055F;

    /* renamed from: G */
    public View f37056G;

    /* renamed from: H */
    public View f37057H;

    /* renamed from: I */
    public View f37058I;

    /* renamed from: J */
    public View f37059J;

    /* renamed from: K */
    public LinearLayout f37060K;

    /* renamed from: L */
    public TextView f37061L;

    /* renamed from: M */
    public TextView f37062M;

    /* renamed from: N */
    public TextView f37063N;

    /* renamed from: O */
    public TextView f37064O;

    /* renamed from: P */
    public View f37065P;

    /* renamed from: Q */
    public LinearLayout f37067Q;

    /* renamed from: R */
    public View f37068R;

    /* renamed from: S */
    public ImageView f37069S;

    /* renamed from: T */
    public LinearLayout f37070T;

    /* renamed from: U */
    public View f37071U;

    /* renamed from: V */
    public ImageView f37072V;

    /* renamed from: a0 */
    public int f37080a0;

    /* renamed from: e */
    public TextView f37083e;

    /* renamed from: f */
    public TextView f37084f;

    /* renamed from: g */
    public TextView f37085g;

    /* renamed from: h */
    public SwipeRecyclerView2 f37086h;

    /* renamed from: i */
    public View f37087i;

    /* renamed from: j */
    public LessonOnlineManager f37088j;

    /* renamed from: k */
    public TextView f37089k;

    /* renamed from: l */
    public ImageView f37090l;

    /* renamed from: m */
    public OnlineCourseMemberAdapter f37091m;

    /* renamed from: q */
    public SearchBar f37095q;

    /* renamed from: r */
    public RelativeLayout f37096r;

    /* renamed from: s */
    public EditText f37097s;

    /* renamed from: t */
    public TextView f37098t;

    /* renamed from: u */
    public ImageView f37099u;

    /* renamed from: w */
    public TextView f37101w;

    /* renamed from: x */
    public TextView f37102x;

    /* renamed from: y */
    public TextView f37103y;

    /* renamed from: z */
    public TextView f37104z;

    /* renamed from: n */
    public List<ContactPersonInfo> f37092n = new ArrayList();

    /* renamed from: o */
    public MeetRole f37093o = MeetRole.STUDENT;

    /* renamed from: p */
    public Paint f37094p = new Paint();

    /* renamed from: v */
    public boolean f37100v = false;

    /* renamed from: W */
    public boolean f37074W = false;

    /* renamed from: X */
    public List<String> f37076X = new ArrayList();

    /* renamed from: Y */
    public List<AgoraAudioVolumeInfo> f37078Y = Collections.synchronizedList(new ArrayList());

    /* renamed from: Z */
    public boolean f37079Z = false;

    /* renamed from: b0 */
    public Handler f37081b0 = new HandlerC10921e();

    /* renamed from: c0 */
    public InterfaceC8101b f37082c0 = new C10924h();

    /* renamed from: P0 */
    public InterfaceC37626h f37066P0 = new C10927k();

    /* renamed from: V0 */
    public InterfaceC37623e f37073V0 = new C10928l();

    /* renamed from: W0 */
    public int f37075W0 = 0;

    /* renamed from: X0 */
    public long f37077X0 = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$a */
    public class DialogInterfaceOnDismissListenerC10917a implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC10917a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            Context context = LessonMemberSwFragment.this.getContext();
            if (context == null) {
                return;
            }
            LessonMemberSwFragment.this.f37072V.setImageResource(C8207R.drawable.icon_online_course_down);
            LessonMemberSwFragment.this.f37072V.setBackground(context.getDrawable(C8207R.drawable.img_solide_ffffff));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$b */
    public class RunnableC10918b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$count;

        public RunnableC10918b(final int val$count) {
            this.val$count = val$count;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LessonMemberSwFragment.this.m41616ba(this.val$count);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$c */
    public class RunnableC10919c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ IRtcEngineEventHandler.AudioVolumeInfo[] val$audioVolumeInfos;

        public RunnableC10919c(final IRtcEngineEventHandler.AudioVolumeInfo[] val$audioVolumeInfos) {
            this.val$audioVolumeInfos = val$audioVolumeInfos;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            UserStatusData userStatusDataM43568B;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(LessonMemberSwFragment.this.getActivity())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfoArr = this.val$audioVolumeInfos;
            if (audioVolumeInfoArr != null && audioVolumeInfoArr.length > 0) {
                int i12 = 0;
                while (true) {
                    IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfoArr2 = this.val$audioVolumeInfos;
                    if (i12 >= audioVolumeInfoArr2.length) {
                        break;
                    }
                    IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo = audioVolumeInfoArr2[i12];
                    if (!C11350s1.m43560d0(audioVolumeInfo.uid) && (((i11 = audioVolumeInfo.uid) != 0 && i11 != C11350s1.m43545A().f38513i) || (userStatusDataM43568B = C11350s1.m43545A().m43568B()) == null || !userStatusDataM43568B.containStatus(2))) {
                        String str = audioVolumeInfo.uid + "";
                        if (str.length() > 1 && audioVolumeInfo.volume > LessonOnlineManager.m41732W3(LessonMemberSwFragment.this.getActivity()).m41847D3() && !TextUtils.isEmpty(str)) {
                            AgoraAudioVolumeInfo agoraAudioVolumeInfoM41610M9 = LessonMemberSwFragment.this.m41610M9(audioVolumeInfo.uid);
                            if (agoraAudioVolumeInfoM41610M9 != null) {
                                agoraAudioVolumeInfoM41610M9.volume = audioVolumeInfo.volume;
                                agoraAudioVolumeInfoM41610M9.updateTime = System.currentTimeMillis();
                            } else {
                                LessonMemberSwFragment.this.f37078Y.add(new AgoraAudioVolumeInfo(audioVolumeInfo.uid, audioVolumeInfo.volume, System.currentTimeMillis()));
                            }
                            if (!LessonMemberSwFragment.this.f37079Z) {
                                LessonMemberSwFragment.this.f37081b0.sendEmptyMessage(LessonMemberSwFragment.f37046Z0);
                            }
                        }
                    }
                    i12++;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$d */
    public class C10920d implements C24197p.h {
        public C10920d() {
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: b */
        public void mo40634b(ContactPersonInfo personInfo) {
            if (C26119y.m106919e0(LessonMemberSwFragment.this.getActivity()) || personInfo == null) {
                return;
            }
            String string = LessonMemberSwFragment.this.f37083e.getText().toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            if (!string.contains(",")) {
                if (TextUtils.equals(personInfo.getPuid(), string)) {
                    LessonMemberSwFragment.this.f37083e.setText(personInfo.getShowName());
                    return;
                }
                return;
            }
            if (string.contains("," + personInfo.getPuid() + ",")) {
                string = string.replace("," + personInfo.getPuid() + ",", "," + personInfo.getShowName() + ",");
            } else {
                if (string.endsWith("," + personInfo.getPuid())) {
                    string = string.substring(0, string.length() - ("," + personInfo.getPuid()).length()).concat("," + personInfo.getShowName());
                } else {
                    if (string.startsWith(personInfo.getPuid() + ",")) {
                        string = string.replaceFirst(personInfo.getPuid() + ",", personInfo.getShowName() + ",");
                    }
                }
            }
            LessonMemberSwFragment.this.f37083e.setText(string);
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: a */
        public void mo40633a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$e */
    public class HandlerC10921e extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC10921e() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == LessonMemberSwFragment.f37046Z0 && LessonMemberSwFragment.this.isAdded()) {
                LessonMemberSwFragment.this.m41621ka();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$f */
    public class C10922f implements Observer<C32518b<Result<List<ContactPersonInfo>>>> {
        public C10922f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<List<ContactPersonInfo>>> response) {
            if (!response.m132375f()) {
                if (response.m132376g()) {
                    LessonMemberSwFragment.this.m41644R9(response.f125855c.getData());
                    LessonMemberSwFragment.this.m41659la();
                } else if (response.m132373d()) {
                    C6335d.m22919d().m23008u().mo22909i(LessonMemberSwFragment.f37045Y0, "----loadClazzStudents----" + C41628a.m168537a(response.f125856d));
                    LessonMemberSwFragment.this.f37074W = false;
                    C6518a.m23606k(LessonMemberSwFragment.this.getActivity(), C41628a.m168537a(response.f125856d)).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$g */
    public class C10923g implements InterfaceC22118e {
        public C10923g() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            LessonMemberSwFragment.this.m41645S9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$h */
    public class C10924h implements InterfaceC8101b {
        public C10924h() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int what, Bundle message) {
            int iM106650u;
            if (what != 14720 || message == null) {
                return;
            }
            try {
                String string = message.getString("value");
                C6335d.m22919d().mo22935D("--onReceive---" + string);
                if (C26117w.m106867s(string)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("typeflag");
                if (!C26117w.m106852d(C23252g.f85752I, strOptString)) {
                    if (C26117w.m106852d(C23252g.f85751H, strOptString)) {
                        JSONObject jSONObject2 = new JSONObject(jSONObject.optString(C39569b.a.f143600m));
                        int iOptInt = jSONObject2.optInt("agoraRtmSendType", 0);
                        String strOptString2 = jSONObject2.optString("agoraRtmMessage");
                        String strOptString3 = jSONObject2.optString("puid");
                        if (!TextUtils.isEmpty(strOptString2) && strOptString2.contains(C41201c.f149584c)) {
                            LessonOnlineManager.m41732W3(LessonMemberSwFragment.this.getContext()).m42168p4(false);
                        }
                        if (iOptInt == 0) {
                            if (C26117w.m106867s(strOptString2)) {
                                return;
                            }
                            LessonOnlineManager.m41732W3(LessonMemberSwFragment.this.getActivity()).m42065d8(strOptString2);
                            return;
                        } else {
                            if (iOptInt != 1) {
                                if (iOptInt != 2 || C26117w.m106867s(strOptString2)) {
                                    return;
                                }
                                LessonOnlineManager.m41732W3(LessonMemberSwFragment.this.getActivity()).m42092g8(strOptString2, null);
                                return;
                            }
                            if (!C26117w.m106867s(strOptString2) && !C26117w.m106867s(strOptString3) && (iM106650u = C26103i.m106650u(strOptString3, -1)) >= 0) {
                                LessonOnlineManager.m41732W3(LessonMemberSwFragment.this.getActivity()).m42110i8(iM106650u, strOptString2);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(jSONObject.optString(C39569b.a.f143600m));
                String strOptString4 = jSONObject3.optString("meet_uuid");
                String strOptString5 = jSONObject3.optString("meet_classId");
                long jOptLong = jSONObject3.optLong("activityId");
                long jOptLong2 = jSONObject3.optLong("meet_activityId");
                String strOptString6 = jSONObject3.optString("type");
                String strOptString7 = jSONObject3.optString("title");
                Bundle bundle = new Bundle();
                bundle.putString("meet_uuid", strOptString4);
                bundle.putString("meet_classId", strOptString5);
                bundle.putString("activityId", jOptLong + "");
                bundle.putString("meet_activityId", jOptLong2 + "");
                int iM106650u2 = C26103i.m106650u(strOptString6, -1);
                if (iM106650u2 < 0) {
                    return;
                }
                bundle.putInt("type", iM106650u2);
                bundle.putString("theme", strOptString7);
                Intent intent = new Intent();
                intent.putExtras(bundle);
                LessonMemberSwFragment.this.getActivity().setResult(-1, intent);
                LessonMemberSwFragment.this.getActivity().finish();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$i */
    public class C10925i implements Observer<List<UserStatusData>> {
        public C10925i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<UserStatusData> userStatusData) {
            LessonMemberSwFragment.this.m41647V9(userStatusData);
            if (LessonMemberSwFragment.this.f37100v) {
                return;
            }
            LessonMemberSwFragment.this.m41616ba(C11350s1.m43545A().m43573L().size());
            LessonMemberSwFragment.this.m41659la();
            LessonMemberSwFragment.this.m41657ia();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$j */
    public class C10926j implements Observer<List<ContactPersonInfo>> {
        public C10926j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ContactPersonInfo> contactPersonInfos) {
            if (C11330m.f38446r != 1 || !C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid()) || contactPersonInfos == null || contactPersonInfos.isEmpty()) {
                LessonMemberSwFragment.this.f37063N.setVisibility(8);
            } else {
                LessonMemberSwFragment.this.f37063N.setVisibility(0);
                LessonMemberSwFragment.this.m41655fa(contactPersonInfos.size());
            }
            LessonMemberSwFragment.this.m41659la();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$k */
    public class C10927k implements InterfaceC37626h {
        public C10927k() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            UserStatusData userStatusDataM42848K;
            if (LessonMemberSwFragment.this.f37080a0 == C8207R.id.rb_members_not_in || LessonMemberSwFragment.this.f37080a0 == C8207R.id.rb_members_waitingRoom) {
                return;
            }
            MeetRole meetRoleM43547D = C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid());
            if (C11350s1.m43553V(meetRoleM43547D) || (userStatusDataM42848K = LessonMemberSwFragment.this.f37091m.m42848K(position)) == null) {
                return;
            }
            MeetRole meetRoleM43546C = C11350s1.m43546C(userStatusDataM42848K.mUid);
            if (C11350s1.m43553V(meetRoleM43546C)) {
                if (C11350s1.m43563i0(meetRoleM43547D)) {
                    LessonMemberSwFragment lessonMemberSwFragment = LessonMemberSwFragment.this;
                    swipeRightMenu.m154641a(lessonMemberSwFragment.m41613P9(lessonMemberSwFragment.getString(C8207R.string.course_online_set_teacher), LessonMemberSwFragment.this.getResources().getColor(C8207R.color.common_stick)));
                }
                if (C11330m.f38446r == 1) {
                    LessonMemberSwFragment lessonMemberSwFragment2 = LessonMemberSwFragment.this;
                    swipeRightMenu.m154641a(lessonMemberSwFragment2.m41613P9(lessonMemberSwFragment2.getString(C8207R.string.course_online_move_to_waitingroom), LessonMemberSwFragment.this.getResources().getColor(C8207R.color.color_3e9cfa)));
                }
                LessonMemberSwFragment lessonMemberSwFragment3 = LessonMemberSwFragment.this;
                swipeRightMenu.m154641a(lessonMemberSwFragment3.m41613P9(lessonMemberSwFragment3.getString(C8207R.string.course_online_remove_class), LessonMemberSwFragment.this.getResources().getColor(C8207R.color.common_delete)));
                return;
            }
            if ((meetRoleM43546C == MeetRole.ASSISTANT || meetRoleM43546C == MeetRole.ASS_SPECTATOR) && C11350s1.m43563i0(meetRoleM43547D)) {
                LessonMemberSwFragment lessonMemberSwFragment4 = LessonMemberSwFragment.this;
                swipeRightMenu.m154641a(lessonMemberSwFragment4.m41613P9(lessonMemberSwFragment4.getString(C8207R.string.course_online_unset_teacher), LessonMemberSwFragment.this.getResources().getColor(C8207R.color.common_stick)));
                LessonMemberSwFragment lessonMemberSwFragment5 = LessonMemberSwFragment.this;
                swipeRightMenu.m154641a(lessonMemberSwFragment5.m41613P9(lessonMemberSwFragment5.getString(C8207R.string.course_online_remove_class), LessonMemberSwFragment.this.getResources().getColor(C8207R.color.common_delete)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$l */
    public class C10928l implements InterfaceC37623e {
        public C10928l() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            UserStatusData userStatusDataM42848K;
            if (!CommonUtils.isFastClick() && LessonMemberSwFragment.this.f37080a0 != C8207R.id.rb_members_not_in && LessonMemberSwFragment.this.f37080a0 != C8207R.id.rb_members_waitingRoom) {
                MeetRole meetRoleM43547D = C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid());
                if (!C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid()) && (userStatusDataM42848K = LessonMemberSwFragment.this.f37091m.m42848K(position)) != null) {
                    MeetRole meetRoleM43546C = C11350s1.m43546C(userStatusDataM42848K.mUid);
                    C6335d.m22919d().mo22909i(LessonMemberSwFragment.f37045Y0, "myRole = " + meetRoleM43547D + " ; item role = " + meetRoleM43546C);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(userStatusDataM42848K.mUid);
                    sb2.append("");
                    String string = sb2.toString();
                    int iM154651c = menuBridge.m154651c();
                    if (C11350s1.m43553V(meetRoleM43546C)) {
                        if (C11350s1.m43563i0(meetRoleM43547D)) {
                            if (C11330m.f38446r == 1) {
                                if (iM154651c == 0) {
                                    LessonMemberSwFragment.this.f37088j.m42209ta(string, LessonOnlineManager.f37117C2);
                                } else if (iM154651c == 1) {
                                    LessonMemberSwFragment.this.f37088j.m41977T5(userStatusDataM42848K.mUid);
                                } else if (iM154651c == 2) {
                                    LessonMemberSwFragment.this.f37088j.m42251y7(userStatusDataM42848K.mUid);
                                }
                            } else if (iM154651c == 0) {
                                LessonMemberSwFragment.this.f37088j.m42209ta(string, LessonOnlineManager.f37117C2);
                            } else if (iM154651c == 1) {
                                LessonMemberSwFragment.this.f37088j.m42251y7(userStatusDataM42848K.mUid);
                            }
                        } else if (meetRoleM43547D == MeetRole.ASSISTANT || meetRoleM43547D == MeetRole.ASS_SPECTATOR) {
                            if (C11330m.f38446r == 1) {
                                if (iM154651c == 0) {
                                    LessonMemberSwFragment.this.f37088j.m41977T5(userStatusDataM42848K.mUid);
                                } else if (iM154651c == 1) {
                                    LessonMemberSwFragment.this.f37088j.m42251y7(userStatusDataM42848K.mUid);
                                }
                            } else if (iM154651c == 0) {
                                LessonMemberSwFragment.this.f37088j.m42251y7(userStatusDataM42848K.mUid);
                            }
                        }
                    } else if ((meetRoleM43546C == MeetRole.ASSISTANT || meetRoleM43546C == MeetRole.ASS_SPECTATOR) && C11350s1.m43563i0(meetRoleM43547D)) {
                        if (iM154651c == 0) {
                            LessonMemberSwFragment.this.f37088j.m42209ta(string, "del");
                        } else if (iM154651c == 1) {
                            LessonMemberSwFragment.this.f37088j.m42251y7(userStatusDataM42848K.mUid);
                        }
                    }
                    menuBridge.m154649a();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonMemberSwFragment$m */
    public class DialogInterfaceOnDismissListenerC10929m implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC10929m() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            Context context = LessonMemberSwFragment.this.getContext();
            if (context == null) {
                return;
            }
            LessonMemberSwFragment.this.f37069S.setImageResource(C8207R.drawable.icon_online_course_down);
            LessonMemberSwFragment.this.f37069S.setBackground(context.getDrawable(C8207R.drawable.img_solide_ffffff));
        }
    }

    /* renamed from: K9 */
    private void m41609K9() {
        this.f37100v = false;
        m41659la();
        this.f37095q.setVisibility(0);
        this.f37096r.setVisibility(8);
        this.f37097s.setText("");
        this.f37091m.m42861Y(Boolean.valueOf(this.f37100v));
        C8162a.m31301a(this.f37097s);
        this.f37097s.clearFocus();
        m41658ja();
    }

    /* renamed from: S9 */
    public final void m41645S9() {
        this.f37074W = true;
        List<ContactPersonInfo> list = this.f37092n;
        C11563d.m44343l().m44350h(String.format(C40492a.m164745b0(), LessonOnlineManager.m41732W3(getContext()).m42184r3(), Integer.valueOf(list != null ? list.size() : 0), 100), this, new C10923g()).observe(getViewLifecycleOwner(), new C10922f());
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId != 6 && actionId != 2 && actionId != 0 && actionId != 5 && actionId != 3 && actionId != 4) {
            return false;
        }
        String string = this.f37097s.getText().toString();
        OnlineCourseMemberAdapter onlineCourseMemberAdapter = this.f37091m;
        if (onlineCourseMemberAdapter != null) {
            onlineCourseMemberAdapter.m42857U(string);
        }
        C8162a.m31301a(this.f37097s);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public AgoraAudioVolumeInfo m41610M9(int uid) {
        for (AgoraAudioVolumeInfo agoraAudioVolumeInfo : this.f37078Y) {
            if (agoraAudioVolumeInfo.uid == uid) {
                return agoraAudioVolumeInfo;
            }
        }
        return null;
    }

    /* renamed from: N9 */
    private JSONObject m41611N9() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("from", "contrast");
            jSONObject.put("maxPerson", this.f37088j.m42211u3());
            jSONObject.put("title", getString(C8207R.string.course_online_compare_title));
            jSONObject.put("channel", this.f37088j.m42149n3());
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: O9 */
    private String m41612O9() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList(C11350s1.m43545A().m43573L());
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            sb2.append(((UserStatusData) arrayList.get(i11)).mUid);
            if (i11 != size - 1) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public C37627i m41613P9(String menu, int backgroundColor) {
        this.f37094p.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f37094p.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: ga */
    private void m41617ga() {
        SwipeRecyclerView2 swipeRecyclerView2 = this.f37086h;
        if (swipeRecyclerView2 != null) {
            swipeRecyclerView2.m131452u();
        }
    }

    /* renamed from: ha */
    private void m41618ha(String toString) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(LessonOnlineManager.f37156n2, LessonOnlineManager.m41732W3(getActivity()).m41976T4()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m41643Q9(toString));
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    private void initView(View view) {
        this.f37087i = view.findViewById(C8207R.id.rl_bottom);
        this.f37083e = (TextView) view.findViewById(C8207R.id.tv_speeker);
        this.f37084f = (TextView) view.findViewById(C8207R.id.tvQuite);
        this.f37067Q = (LinearLayout) view.findViewById(C8207R.id.ll_quite);
        this.f37068R = view.findViewById(C8207R.id.voiceLine);
        this.f37069S = (ImageView) view.findViewById(C8207R.id.ivVoice);
        this.f37070T = (LinearLayout) view.findViewById(C8207R.id.ll_video);
        this.f37071U = view.findViewById(C8207R.id.videoLine);
        this.f37072V = (ImageView) view.findViewById(C8207R.id.ivVideo);
        this.f37085g = (TextView) view.findViewById(C8207R.id.tvMuteVideo);
        this.f37103y = (TextView) view.findViewById(C8207R.id.tvGroupTalk);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvClassTip);
        this.f37104z = textView;
        textView.setVisibility(8);
        this.f37065P = view.findViewById(C8207R.id.viewLoading);
        if (LessonOnlineManager.m41732W3(getContext()).f37209Q != null) {
            this.f37103y.setVisibility(8);
        } else {
            this.f37103y.setVisibility(8);
        }
        m41653da();
        m41650Z9();
        this.f37060K = (LinearLayout) view.findViewById(C8207R.id.rg_head);
        this.f37051C = (RelativeLayout) view.findViewById(C8207R.id.rl_members_in);
        this.f37080a0 = C8207R.id.rb_members_in;
        this.f37053D = (RelativeLayout) view.findViewById(C8207R.id.rl_members_waitingRoom);
        this.f37054E = (RelativeLayout) view.findViewById(C8207R.id.rl_members_not_in);
        this.f37055F = (RelativeLayout) view.findViewById(C8207R.id.rl_members_audit);
        this.f37056G = view.findViewById(C8207R.id.rb_members_in_line);
        this.f37058I = view.findViewById(C8207R.id.rb_members_not_in_line);
        this.f37057H = view.findViewById(C8207R.id.rb_members_waitingRoom_line);
        this.f37059J = view.findViewById(C8207R.id.rb_members_audit_line);
        this.f37061L = (TextView) view.findViewById(C8207R.id.rb_members_in);
        this.f37062M = (TextView) view.findViewById(C8207R.id.rb_members_not_in);
        this.f37063N = (TextView) view.findViewById(C8207R.id.rb_members_waitingRoom);
        this.f37064O = (TextView) view.findViewById(C8207R.id.rb_members_audit);
        this.f37087i.setVisibility(8);
        this.f37086h = (SwipeRecyclerView2) view.findViewById(C8207R.id.rv_speeker);
        this.f37089k = (TextView) view.findViewById(C8207R.id.rb_members);
        this.f37102x = (TextView) view.findViewById(C8207R.id.tv_compare);
        this.f37049A = (TextView) view.findViewById(C8207R.id.tvMoveAll2Class);
        this.f37050B = (TextView) view.findViewById(C8207R.id.tvRemoveAll2Class);
        this.f37049A.setVisibility(8);
        this.f37050B.setVisibility(8);
        this.f37102x.setVisibility(8);
        SearchBar searchBar = (SearchBar) view.findViewById(C8207R.id.searchBar);
        this.f37095q = searchBar;
        searchBar.setOnClickListener(this);
        this.f37095q.setVisibility(0);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.search_bar);
        this.f37096r = relativeLayout;
        relativeLayout.setVisibility(8);
        this.f37097s = (EditText) view.findViewById(C8207R.id.et_keyword);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.iv_clear);
        this.f37099u = imageView;
        imageView.setVisibility(8);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tv_action);
        this.f37098t = textView2;
        textView2.setOnClickListener(this);
        this.f37097s.setOnEditorActionListener(this);
        this.f37097s.addTextChangedListener(this);
        TextView textView3 = (TextView) view.findViewById(C8207R.id.tvNoSearchData);
        this.f37101w = textView3;
        textView3.setVisibility(8);
        m41616ba(C11350s1.m43545A().m43573L().size());
        this.f37090l = (ImageView) view.findViewById(C8207R.id.iv_back);
        this.f37049A.setOnClickListener(this);
        this.f37050B.setOnClickListener(this);
        this.f37090l.setOnClickListener(this);
        this.f37069S.setOnClickListener(this);
        this.f37084f.setOnClickListener(this);
        this.f37085g.setOnClickListener(this);
        this.f37072V.setOnClickListener(this);
        this.f37103y.setOnClickListener(this);
        this.f37099u.setOnClickListener(this);
        this.f37102x.setOnClickListener(this);
        this.f37051C.setOnClickListener(this);
        this.f37055F.setOnClickListener(this);
        this.f37054E.setOnClickListener(this);
        this.f37053D.setOnClickListener(this);
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m41619j9(List list) {
        UserStatusData userStatusDataM43571J;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
            if (contactPersonInfo != null && (userStatusDataM43571J = C11350s1.m43545A().m43571J(contactPersonInfo.getPuid())) != null) {
                LessonMember lessonMember = userStatusDataM43571J.getLessonMember();
                if (lessonMember == null) {
                    lessonMember = C11350s1.m43545A().m43612u(contactPersonInfo);
                }
                if (lessonMember != null) {
                    lessonMember.setName(contactPersonInfo.getName());
                    lessonMember.setUsername(contactPersonInfo.getName());
                    userStatusDataM43571J.setLessonMember(lessonMember);
                }
            }
        }
        C11350s1.m43545A().m43597l0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m41621ka() {
        List<AgoraAudioVolumeInfo> list = this.f37078Y;
        if (list == null || list.isEmpty()) {
            this.f37083e.setText(getString(C8207R.string.course_online_speeking));
            this.f37076X.clear();
            OnlineCourseMemberAdapter onlineCourseMemberAdapter = this.f37091m;
            if (onlineCourseMemberAdapter != null) {
                onlineCourseMemberAdapter.m42865c0();
            }
            LessonOnlineManager.m41729V3().m41826A8();
            this.f37081b0.removeMessages(f37046Z0);
            this.f37079Z = false;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String strSubstring = "";
        int i11 = 0;
        while (i11 < this.f37078Y.size()) {
            AgoraAudioVolumeInfo agoraAudioVolumeInfo = this.f37078Y.get(i11);
            if (System.currentTimeMillis() - agoraAudioVolumeInfo.updateTime > C23470c.f86893b) {
                LessonOnlineManager.m41729V3().m42243x8(agoraAudioVolumeInfo.uid);
                this.f37078Y.remove(i11);
                i11--;
            } else {
                String str = agoraAudioVolumeInfo.uid + "";
                ContactPersonInfo contactPersonInfoM41646T9 = m41646T9(str);
                if (contactPersonInfoM41646T9 == null) {
                    m41614U9(str);
                    contactPersonInfoM41646T9 = new ContactPersonInfo();
                    contactPersonInfoM41646T9.setUid(str);
                }
                arrayList.add(str);
                strSubstring = strSubstring.concat(contactPersonInfoM41646T9.getShowName()).concat(",");
            }
            i11++;
        }
        if (!TextUtils.isEmpty(strSubstring)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        if (TextUtils.isEmpty(strSubstring)) {
            this.f37083e.setText(getString(C8207R.string.course_online_speeking));
        } else {
            this.f37083e.setText(getString(C8207R.string.course_online_speeking) + strSubstring);
        }
        this.f37076X.clear();
        this.f37076X.addAll(arrayList);
        OnlineCourseMemberAdapter onlineCourseMemberAdapter2 = this.f37091m;
        if (onlineCourseMemberAdapter2 != null) {
            onlineCourseMemberAdapter2.m42865c0();
        }
        List<AgoraAudioVolumeInfo> list2 = this.f37078Y;
        if (list2 == null || list2.isEmpty()) {
            this.f37081b0.sendEmptyMessageDelayed(f37046Z0, 0L);
        } else {
            this.f37081b0.sendEmptyMessageDelayed(f37046Z0, C23470c.f86893b);
        }
        this.f37079Z = true;
    }

    /* renamed from: D8 */
    public void m41637D8(int checkedId) {
        this.f37080a0 = checkedId;
        if (checkedId == C8207R.id.rb_members_in) {
            this.f37091m.m42858V(0);
            this.f37061L.setTextColor(getResources().getColor(C8207R.color.color_333333));
            this.f37063N.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f37062M.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f37064O.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f37056G.setVisibility(0);
            this.f37057H.setVisibility(8);
            this.f37058I.setVisibility(8);
            this.f37059J.setVisibility(8);
            this.f37065P.setVisibility(8);
            this.f37070T.setVisibility(0);
            this.f37067Q.setVisibility(0);
            this.f37103y.setVisibility(8);
            this.f37104z.setVisibility(8);
            this.f37049A.setVisibility(8);
            this.f37050B.setVisibility(8);
        } else if (checkedId == C8207R.id.rb_members_not_in) {
            this.f37091m.m42858V(2);
            if (this.f37074W) {
                this.f37065P.setVisibility(0);
            }
            this.f37061L.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f37063N.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f37064O.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f37062M.setTextColor(getResources().getColor(C8207R.color.color_333333));
            this.f37056G.setVisibility(8);
            this.f37057H.setVisibility(8);
            this.f37058I.setVisibility(0);
            this.f37059J.setVisibility(8);
            this.f37070T.setVisibility(8);
            this.f37067Q.setVisibility(8);
            this.f37103y.setVisibility(8);
            this.f37104z.setVisibility(8);
            this.f37049A.setVisibility(8);
            this.f37050B.setVisibility(8);
        } else if (checkedId == C8207R.id.rb_members_waitingRoom) {
            this.f37091m.m42858V(1);
            if (this.f37074W) {
                this.f37065P.setVisibility(0);
            }
            this.f37061L.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f37062M.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f37064O.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f37063N.setTextColor(getResources().getColor(C8207R.color.color_333333));
            this.f37056G.setVisibility(8);
            this.f37057H.setVisibility(0);
            this.f37058I.setVisibility(8);
            this.f37059J.setVisibility(8);
            this.f37070T.setVisibility(8);
            this.f37067Q.setVisibility(8);
            this.f37103y.setVisibility(8);
            this.f37104z.setVisibility(8);
            this.f37049A.setVisibility(0);
            this.f37050B.setVisibility(0);
        } else if (checkedId == C8207R.id.rb_members_audit) {
            this.f37091m.m42858V(3);
            if (this.f37074W) {
                this.f37065P.setVisibility(0);
            }
            this.f37061L.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f37062M.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f37063N.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f37064O.setTextColor(getResources().getColor(C8207R.color.color_333333));
            this.f37056G.setVisibility(8);
            this.f37057H.setVisibility(8);
            this.f37058I.setVisibility(8);
            this.f37059J.setVisibility(0);
            this.f37065P.setVisibility(8);
            this.f37070T.setVisibility(8);
            this.f37067Q.setVisibility(8);
            this.f37103y.setVisibility(8);
            this.f37104z.setVisibility(8);
            this.f37049A.setVisibility(8);
            this.f37050B.setVisibility(8);
        }
        m41658ja();
    }

    /* renamed from: I9 */
    public boolean m41640I9() {
        if (!this.f37100v) {
            return true;
        }
        m41609K9();
        return false;
    }

    /* renamed from: J9 */
    public final void m41641J9() {
        this.f37091m.m42856T(this.f37092n);
    }

    /* renamed from: Q9 */
    public HashMap<String, String> m41643Q9(String s11) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("compareData", s11);
        return linkedHashMap;
    }

    /* renamed from: R9 */
    public final void m41644R9(List<ContactPersonInfo> list) {
        if (list == null) {
            this.f37074W = false;
            this.f37065P.setVisibility(8);
            return;
        }
        if (list.size() != 0) {
            this.f37092n.addAll(list);
        }
        if (list.size() >= 100) {
            this.f37074W = true;
            m41645S9();
        } else {
            this.f37074W = false;
            this.f37065P.setVisibility(8);
            m41641J9();
        }
    }

    /* renamed from: V9 */
    public final void m41647V9(List<UserStatusData> userStatusData) {
        if (userStatusData == null || userStatusData.size() == 0 || this.f37052C0) {
            return;
        }
        this.f37052C0 = true;
        ArrayList<UserStatusData> arrayList = new ArrayList(userStatusData);
        ArrayList arrayList2 = new ArrayList();
        for (UserStatusData userStatusData2 : arrayList) {
            if (userStatusData2 != null) {
                arrayList2.add(userStatusData2.getPuid());
            }
        }
        C6335d.m22919d().m23008u().mo22909i(f37045Y0, "loadUserInfo..." + arrayList2.size());
        C24192k.m98527i(getContext()).m98532m(arrayList2).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.conferencesw.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LessonMemberSwFragment.m41619j9((List) obj);
            }
        });
    }

    /* renamed from: Y9 */
    public final void m41649Y9(int count) {
        if (count <= 0) {
            this.f37064O.setText(getString(C8207R.string.course_online_bystander));
            return;
        }
        this.f37064O.setText(getString(C8207R.string.course_online_bystander) + " " + m41642L9(count));
    }

    /* renamed from: aa */
    public final void m41651aa(int count) {
        if (count <= 0) {
            this.f37061L.setText(getString(C8207R.string.course_online_has_in));
            return;
        }
        this.f37061L.setText(getString(C8207R.string.course_online_has_in) + " " + m41642L9(count));
    }

    /* renamed from: ca */
    public final void m41652ca(int count) {
        if (count <= 0) {
            this.f37062M.setText(getString(C8207R.string.course_online_not_in));
            return;
        }
        this.f37062M.setText(getString(C8207R.string.course_online_not_in) + " " + m41642L9(count));
    }

    /* renamed from: fa */
    public final void m41655fa(int count) {
        if (count <= 0) {
            this.f37063N.setText(getString(C8207R.string.course_online_waiting_room));
            return;
        }
        this.f37063N.setText(getString(C8207R.string.course_online_waiting_room) + " " + m41642L9(count));
        if (this.f37075W0 != count) {
            OnlineCourseMemberAdapter onlineCourseMemberAdapter = this.f37091m;
            if (onlineCourseMemberAdapter != null) {
                onlineCourseMemberAdapter.m42866e0();
            }
            this.f37075W0 = count;
        }
    }

    /* renamed from: ja */
    public final void m41658ja() {
        if (this.f37080a0 == C8207R.id.rb_members_not_in) {
            this.f37087i.setVisibility(8);
            return;
        }
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B == null) {
            this.f37087i.setVisibility(8);
            return;
        }
        MeetRole role = userStatusDataM43568B.getRole();
        this.f37093o = role;
        if (C11350s1.m43557a0(role)) {
            this.f37087i.setVisibility(0);
        } else {
            this.f37087i.setVisibility(8);
        }
    }

    /* renamed from: la */
    public final void m41659la() {
        boolean z11;
        boolean z12 = !new ArrayList(C11350s1.m43545A().m43576O()).isEmpty() && C11330m.f38446r == 1 && C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid());
        boolean z13 = LessonOnlineManager.m41732W3(getContext()).m42107i5() && LessonOnlineManager.m41732W3(getContext()).f37209Q == null && C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid());
        Iterator it = new ArrayList(C11350s1.m43545A().m43573L()).iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            } else if (((UserStatusData) it.next()).getRole() == MeetRole.SPECTATOR) {
                z11 = true;
                break;
            }
        }
        if (!z12 && !z13 && !z11) {
            int i11 = this.f37080a0;
            int i12 = C8207R.id.rb_members_in;
            if (i11 != i12) {
                m41637D8(i12);
            }
            this.f37060K.setVisibility(8);
            return;
        }
        this.f37060K.setVisibility(0);
        if (z13) {
            this.f37054E.setVisibility(0);
        } else {
            this.f37054E.setVisibility(8);
            if (this.f37080a0 == C8207R.id.rb_members_not_in) {
                m41637D8(C8207R.id.rb_members_in);
            }
        }
        if (z12) {
            this.f37053D.setVisibility(0);
            Bundle arguments = getArguments();
            if (arguments != null && arguments.getInt("currentPage", 1) == 2) {
                m41637D8(C8207R.id.rb_members_waitingRoom);
            }
        } else {
            this.f37053D.setVisibility(8);
            if (this.f37080a0 == C8207R.id.rb_members_waitingRoom) {
                m41637D8(C8207R.id.rb_members_in);
            }
        }
        if (z11) {
            this.f37055F.setVisibility(0);
            return;
        }
        this.f37055F.setVisibility(8);
        if (this.f37080a0 == C8207R.id.rb_audit) {
            m41637D8(C8207R.id.rb_members_in);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onRecvOtherRecordEvent(C41396o event) {
        OnlineCourseMemberAdapter onlineCourseMemberAdapter;
        if (event == null || (onlineCourseMemberAdapter = this.f37091m) == null) {
            return;
        }
        onlineCourseMemberAdapter.notifyDataSetChanged();
    }

    /* renamed from: U9 */
    private void m41614U9(String puid) {
        C24197p.m98584k(getActivity()).m98590o(puid, new C10920d());
    }

    /* renamed from: X9 */
    private void m41615X9(String url, String title) {
        if (!C26117w.m106865q(url) && !C26117w.m106871w(url)) {
            url = "http://" + url;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) MeetingWebViewActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(title);
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.addFlags(131072);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ba */
    public void m41616ba(int count) {
        try {
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                this.f37089k.setText(activity.getString(C8207R.string.course_online_member));
                if (count <= 0) {
                    this.f37061L.setText(activity.getString(C8207R.string.course_online_has_in));
                } else {
                    this.f37089k.setText(activity.getString(C8207R.string.course_online_member) + " (" + m41642L9(count) + ")");
                    m41654ea(count);
                }
                Iterator it = new ArrayList(C11350s1.m43545A().m43573L()).iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    if (((UserStatusData) it.next()).getRole() == MeetRole.SPECTATOR) {
                        i11++;
                    }
                }
                m41651aa(count - i11);
                m41649Y9(i11);
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22955z(f37045Y0, e11);
        }
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m41620k9(LessonMemberSwFragment lessonMemberSwFragment) {
        lessonMemberSwFragment.getClass();
        if (C11330m.m43459i() == 1) {
            lessonMemberSwFragment.f37072V.setVisibility(0);
        } else {
            lessonMemberSwFragment.f37072V.setVisibility(8);
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter.InterfaceC11193g
    /* renamed from: E2 */
    public void mo41638E2(int count) {
        if (!C26119y.m106919e0(getActivity()) && isAdded()) {
            m41655fa(count);
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter.InterfaceC11193g
    /* renamed from: G4 */
    public void mo41639G4(int count) {
        if (!C26119y.m106919e0(getActivity()) && isAdded()) {
            m41652ca(count);
        }
    }

    /* renamed from: L9 */
    public String m41642L9(int count) {
        if (LessonOnlineManager.m41729V3().m41840C4() != null) {
            return String.valueOf(count);
        }
        if (count >= 500) {
            return "500+";
        }
        return String.valueOf(count);
    }

    /* renamed from: T9 */
    public ContactPersonInfo m41646T9(String puid) {
        try {
            return C35189c.m139842N(getContext()).m139873P(puid);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: W9 */
    public final void m41648W9() {
        C11350s1.m43545A().m43577P().observe(getViewLifecycleOwner(), new C10926j());
    }

    /* renamed from: Z9 */
    public final void m41650Z9() {
        C6335d.m22919d().mo22909i(f37045Y0, "setMuteAllVideoButton..");
        if (C26119y.m106919e0(getActivity())) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.o
            @Override // java.lang.Runnable
            public final void run() {
                LessonMemberSwFragment.m41620k9(this.f38476a);
            }
        });
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        m41617ga();
        String string = s11.toString();
        OnlineCourseMemberAdapter onlineCourseMemberAdapter = this.f37091m;
        if (onlineCourseMemberAdapter != null) {
            onlineCourseMemberAdapter.m42857U(string);
        }
        if (TextUtils.isEmpty(string)) {
            this.f37099u.setVisibility(8);
        } else {
            this.f37099u.setVisibility(0);
        }
    }

    /* renamed from: da */
    public final void m41653da() {
        if (C11330m.m43460j() == 1) {
            this.f37069S.setVisibility(0);
        } else {
            this.f37069S.setVisibility(8);
        }
    }

    /* renamed from: ea */
    public final void m41654ea(int count) {
        if (C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid())) {
            this.f37102x.setVisibility(8);
            return;
        }
        if (LessonOnlineManager.m41729V3().f37209Q != null) {
            this.f37102x.setText(C8207R.string.course_manage);
            this.f37102x.setVisibility(0);
        } else if (count <= LessonOnlineManager.m41732W3(getActivity()).m42220v3() && count >= 0) {
            this.f37102x.setVisibility(0);
            this.f37102x.setText(C8207R.string.course_online_compare);
        } else {
            this.f37102x.setVisibility(8);
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter.InterfaceC11193g
    /* renamed from: g6 */
    public void mo41656g6(int count) {
        if (!C26119y.m106919e0(getActivity()) && isAdded()) {
            m41649Y9(count);
        }
    }

    /* renamed from: ia */
    public final void m41657ia() {
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B == null) {
            this.f37087i.setVisibility(8);
            return;
        }
        m41654ea(C11350s1.m43545A().m43573L().size());
        if (this.f37093o != userStatusDataM43568B.getRole()) {
            MeetRole role = userStatusDataM43568B.getRole();
            this.f37093o = role;
            if (C11350s1.m43557a0(role)) {
                this.f37087i.setVisibility(0);
            } else {
                this.f37087i.setVisibility(8);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof InterfaceC8100a) {
            ((InterfaceC8100a) activity).addMessageReceiver(this.f37082c0);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        OnlineCourseMemberAdapter onlineCourseMemberAdapter = new OnlineCourseMemberAdapter(getContext(), this.f37086h);
        this.f37091m = onlineCourseMemberAdapter;
        onlineCourseMemberAdapter.m42860X(this);
        this.f37091m.m42862Z(this.f37076X);
        this.f37086h.setLayoutManager(linearLayoutManager);
        this.f37086h.setSwipeMenuCreator(this.f37066P0);
        this.f37086h.setOnItemMenuClickListener(this.f37073V0);
        this.f37086h.setAdapter(this.f37091m);
        this.f37086h.setFocusableInTouchMode(false);
        this.f37086h.setFocusable(false);
        this.f37086h.setHasFixedSize(true);
        this.f37086h.getItemAnimator().setAddDuration(0L);
        this.f37086h.getItemAnimator().setChangeDuration(0L);
        this.f37086h.getItemAnimator().setMoveDuration(0L);
        this.f37086h.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f37086h.getItemAnimator()).setSupportsChangeAnimations(false);
        LessonOnlineManager lessonOnlineManagerM41732W3 = LessonOnlineManager.m41732W3(getContext());
        this.f37088j = lessonOnlineManagerM41732W3;
        lessonOnlineManagerM41732W3.m42006X1(this);
        this.f37091m.m42859W(this);
        if (LessonOnlineManager.m41732W3(getContext()).m42107i5() && LessonOnlineManager.m41732W3(getContext()).f37209Q == null && C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
            m41645S9();
        }
        m41657ia();
        this.f37088j.m42194s4();
        m41648W9();
        C11350s1.m43545A().m43616w().observe(getViewLifecycleOwner(), new C10925i());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        SelPersonInfo selPersonInfo;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65299 && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra(SelectPersonFragment.f36769E);
            if (!TextUtils.isEmpty(stringExtra) && (selPersonInfo = (SelPersonInfo) DataHolder.m31229e(stringExtra, SelPersonInfo.class).m31236f()) != null) {
                SelPersonInfo.ArrayListObj<ContactPersonInfo> arrayListObj = selPersonInfo.list_person;
                SelPersonInfo.ArrayListObj<ContactsDepartmentInfo> arrayListObj2 = selPersonInfo.list_dept;
                SelPersonInfo.ArrayListObj<Clazz> arrayListObj3 = selPersonInfo.list_clazz;
                SelPersonInfo.ArrayListObj<Group> arrayListObj4 = selPersonInfo.list_group;
                SelPersonInfo.ArrayListObj<AttChatGroup> arrayListObj5 = selPersonInfo.list_chat_group;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (arrayListObj != null && !arrayListObj.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<ContactPersonInfo> it = arrayListObj.iterator();
                        while (it.hasNext()) {
                            ContactPersonInfo next = it.next();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("name", next.getName());
                            jSONObject2.put("pic", next.getPic());
                            jSONObject2.put("puid", next.getPuid());
                            jSONArray.put(jSONObject2);
                        }
                        jSONObject.put("personList", jSONArray);
                    }
                    if (arrayListObj2 != null && !arrayListObj2.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator<ContactsDepartmentInfo> it2 = arrayListObj2.iterator();
                        while (it2.hasNext()) {
                            ContactsDepartmentInfo next2 = it2.next();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("id", next2.getId());
                            jSONObject3.put("name", next2.getName());
                            jSONObject3.put("custom", next2.getCustom());
                            jSONArray2.put(jSONObject3);
                        }
                        jSONObject.put("deptList", jSONArray2);
                    }
                    if (arrayListObj3 != null && !arrayListObj3.isEmpty()) {
                        JSONArray jSONArray3 = new JSONArray();
                        Iterator<Clazz> it3 = arrayListObj3.iterator();
                        while (it3.hasNext()) {
                            Clazz next3 = it3.next();
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("id", next3.f23564id);
                            jSONObject4.put("name", next3.name);
                            jSONArray3.put(jSONObject4);
                        }
                        jSONObject.put("clazzList", jSONArray3);
                    }
                    if (arrayListObj4 != null && !arrayListObj4.isEmpty()) {
                        JSONArray jSONArray4 = new JSONArray();
                        Iterator<Group> it4 = arrayListObj4.iterator();
                        while (it4.hasNext()) {
                            Group next4 = it4.next();
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("id", next4.getId());
                            jSONObject5.put("name", next4.getName());
                            jSONObject5.put("bbsid", next4.getBbsid());
                            if (next4.getLogo_img() != null) {
                                jSONObject5.put("pic", next4.getLogo_img().getImgUrl());
                            }
                            jSONArray4.put(jSONObject5);
                        }
                        jSONObject.put("groupList", jSONArray4);
                    }
                    if (arrayListObj5 != null && !arrayListObj5.isEmpty()) {
                        JSONArray jSONArray5 = new JSONArray();
                        Iterator<AttChatGroup> it5 = arrayListObj5.iterator();
                        while (it5.hasNext()) {
                            AttChatGroup next5 = it5.next();
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("id", next5.getGroupId());
                            jSONObject6.put("name", next5.getGroupName());
                            if (next5.getListPic() != null && !next5.getListPic().isEmpty()) {
                                JSONArray jSONArray6 = new JSONArray();
                                for (int i11 = 0; i11 < next5.getListPic().size(); i11++) {
                                    jSONArray6.put(next5.getListPic().get(i11));
                                }
                                jSONObject6.put("avatar", jSONArray6);
                            }
                            jSONArray5.put(jSONObject6);
                        }
                        jSONObject.put("chatGroupList", jSONArray5);
                    }
                    if (jSONObject.length() > 0) {
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject7.put("meetMembers", m41612O9());
                        jSONObject7.put("contactSelection", jSONObject);
                        m41618ha(jSONObject7.toString());
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        EventBus.getDefault().register(this);
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    public void onAudioVolumeIndication(IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfos, int totalVolume) {
        getActivity().runOnUiThread(new RunnableC10919c(audioVolumeInfos));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (!isAdded()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        m41617ga();
        if (v11 == this.f37069S) {
            C6335d.m22919d().mo22909i(f37045Y0, "onClick..ivVoice");
            this.f37069S.setImageResource(C8207R.drawable.icon_online_course_up);
            Context context = getContext();
            if (context == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else {
                this.f37069S.setBackground(context.getDrawable(C8207R.drawable.img_solide_008ae5));
                this.f37088j.m42199s9(context, this.f37087i, new DialogInterfaceOnDismissListenerC10929m());
            }
        } else {
            boolean z11 = false;
            if (v11 == this.f37084f) {
                C6335d.m22919d().mo22909i(f37045Y0, "onClick..tvQuite");
                LessonOnlineManager lessonOnlineManager = this.f37088j;
                if (C11330m.m43457g() == 1) {
                    z11 = true;
                }
                lessonOnlineManager.m42064d6(z11, true);
            } else if (v11 == this.f37085g) {
                C6335d.m22919d().mo22909i(f37045Y0, "onClick..tvMuteVideo");
                LessonOnlineManager lessonOnlineManager2 = this.f37088j;
                if (C11330m.m43458h() == 1) {
                    z11 = true;
                }
                lessonOnlineManager2.m42037a6(z11, true);
            } else if (v11 == this.f37072V) {
                C6335d.m22919d().mo22909i(f37045Y0, "onClick..ivVideo");
                this.f37072V.setImageResource(C8207R.drawable.icon_online_course_up);
                Context context2 = getContext();
                if (context2 == null) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else {
                    this.f37072V.setBackground(context2.getDrawable(C8207R.drawable.img_solide_008ae5));
                    this.f37088j.m42181q9(context2, this.f37087i, new DialogInterfaceOnDismissListenerC10917a());
                }
            } else if (v11 == this.f37090l) {
                getActivity().finish();
            } else if (v11 == this.f37095q) {
                this.f37100v = true;
                this.f37060K.setVisibility(8);
                this.f37095q.setVisibility(8);
                this.f37096r.setVisibility(0);
                this.f37091m.m42861Y(Boolean.valueOf(this.f37100v));
                this.f37097s.requestFocus();
                C8162a.m31305e(this.f37097s);
                this.f37087i.setVisibility(8);
            } else if (v11 == this.f37098t) {
                m41609K9();
            } else if (v11 == this.f37099u) {
                this.f37097s.requestFocus();
                this.f37097s.setText("");
                this.f37097s.setSelection(0);
                this.f37099u.setVisibility(8);
            } else if (v11 == this.f37102x) {
                if (LessonOnlineManager.m41729V3().f37209Q != null) {
                    LessonOnlineManager.m41729V3().m42027Z4();
                } else {
                    SelectPersonFragment.m41472y9(getActivity(), m41611N9());
                }
            } else if (v11 == this.f37103y) {
                C23366y.m93668b(getActivity(), String.format(f37047a1, LessonOnlineManager.m41732W3(getContext()).m41976T4(), LessonOnlineManager.m41732W3(getContext()).m42184r3()));
            } else if (v11 == this.f37049A) {
                LessonOnlineManager.m41732W3(getContext()).m41969S5(1);
            } else if (v11 == this.f37050B) {
                LessonOnlineManager.m41732W3(getContext()).m41969S5(0);
            } else if (v11 == this.f37051C) {
                m41637D8(C8207R.id.rb_members_in);
            } else if (v11 == this.f37055F) {
                m41637D8(C8207R.id.rb_members_audit);
            } else if (v11 == this.f37054E) {
                m41637D8(C8207R.id.rb_members_not_in);
            } else if (v11 == this.f37053D) {
                m41637D8(C8207R.id.rb_members_waitingRoom);
            }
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
        OnlineCourseMemberAdapter onlineCourseMemberAdapter = this.f37091m;
        if (onlineCourseMemberAdapter != null) {
            onlineCourseMemberAdapter.m42852P();
        }
        this.f37088j.m42242x7(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        C8162a.m31301a(this.f37097s);
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMeetChatRoleChange(C41385d event) {
        if (TextUtils.equals(event.m167647b(), AccountManager.m97946E().m97969F().getPuid())) {
            if (event.m167648c() == MeetRole.ASSISTANT || event.m167648c() == MeetRole.ASS_SPECTATOR) {
                m41645S9();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMeetingEnd(C41393l event) {
        if (C26119y.m106919e0(getActivity())) {
            return;
        }
        getActivity().finish();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMeetingWaitRoom(C41400s event) {
        if (!C26119y.m106919e0(getActivity()) && C11330m.f38446r == 0) {
            m41659la();
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    public void onMemberCountUpdated(int count) {
        if (C26119y.m106919e0(getActivity())) {
            return;
        }
        getActivity().runOnUiThread(new RunnableC10918b(count));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        LessonOnlineManager.m41729V3().m42206t7(true);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void resetMuteAllVideoButton(C41391j event) {
        m41650Z9();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void resetQuiteButton(C41390i event) {
        m41653da();
    }

    @Override // com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter.InterfaceC11194h
    /* renamed from: s1 */
    public void mo41660s1(boolean isTrue) {
        if (!C26119y.m106919e0(getActivity()) && isAdded()) {
            if (isTrue) {
                this.f37101w.setVisibility(0);
            } else {
                this.f37101w.setVisibility(8);
            }
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: Q2 */
    public void mo33188Q2(int uid) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: V4 */
    public void mo33191V4(int action) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: d3 */
    public void mo33198d3(String time) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: q7 */
    public void mo33204q7(String id2) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: z3 */
    public void mo33211z3(String id2) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: B2 */
    public void mo33182B2() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: H7 */
    public void mo33183H7() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: J6 */
    public void mo33184J6() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: M8 */
    public void mo33185M8() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: N4 */
    public void mo33186N4() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: O3 */
    public void mo33187O3() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: S4 */
    public void mo33189S4() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: S5 */
    public void mo33190S5() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: W */
    public void mo33192W() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: W8 */
    public void mo33193W8() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: X8 */
    public void mo33194X8() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: Z4 */
    public void mo33195Z4() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: b7 */
    public void mo33196b7() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: b8 */
    public void mo33197b8() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: d7 */
    public void mo33199d7() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: k5 */
    public void mo33200k5() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: l6 */
    public void mo33201l6() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: n7 */
    public void mo33202n7() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: p5 */
    public void mo33203p5() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: r5 */
    public void mo33206r5() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: u2 */
    public void mo33207u2() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: u4 */
    public void mo33208u4() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: v2 */
    public void mo33209v2() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: z7 */
    public void mo33212z7() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: q8 */
    public void mo33205q8(int state, boolean isSelf) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: w7 */
    public void mo33210w7(int role, TokenInfo tokenInfo, LessonGroupData lessonGroupData) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
