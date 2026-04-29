package com.chaoxing.mobile.conferencesw;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.conferencehx.LessonMember;
import com.chaoxing.mobile.conferencesw.bean.C11276b;
import com.chaoxing.mobile.conferencesw.bean.MeetRole;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.util.C26103i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rkcloud.conferenceengine.entity.ConfUserEntity;
import com.xiaomi.mipush.sdk.Constants;
import io.agora.rtc2.IRtcEngineEventHandler;
import io.agora.rtm.RtmChannelMember;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p1084xf.C41398q;
import p693js.C35189c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.s1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11350s1 {

    /* renamed from: n */
    public static final String f38498n = "UserStatusManager";

    /* renamed from: o */
    public static C11350s1 f38499o = null;

    /* renamed from: s */
    public static final int f38503s = 9;

    /* renamed from: g */
    public UserStatusData f38511g;

    /* renamed from: i */
    public int f38513i;

    /* renamed from: j */
    public int f38514j;

    /* renamed from: k */
    public UserStatusData f38515k;

    /* renamed from: l */
    public boolean f38516l;

    /* renamed from: m */
    public Handler f38517m;

    /* renamed from: p */
    public static List<C11276b> f38500p = Collections.synchronizedList(new ArrayList());

    /* renamed from: q */
    public static List<String> f38501q = Collections.synchronizedList(new ArrayList());

    /* renamed from: r */
    public static int f38502r = 1000000000;

    /* renamed from: t */
    public static int f38504t = 0;

    /* renamed from: a */
    public List<UserStatusData> f38505a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    public List<ContactPersonInfo> f38506b = Collections.synchronizedList(new ArrayList());

    /* renamed from: c */
    public List<UserSubscribeStatus> f38507c = Collections.synchronizedList(new ArrayList());

    /* renamed from: d */
    public List<UserStatusData> f38508d = new ArrayList();

    /* renamed from: e */
    public MutableLiveData<List<UserStatusData>> f38509e = new MutableLiveData<>();

    /* renamed from: f */
    public MutableLiveData<List<ContactPersonInfo>> f38510f = new MutableLiveData<>();

    /* renamed from: h */
    public LinkedList<String> f38512h = new LinkedList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.s1$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 9) {
                C11350s1.this.m43597l0();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.s1$b */
    public class b implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ String f38518a;

        /* renamed from: b */
        public final /* synthetic */ String f38519b;

        public b(final String val$puid, final String val$str) {
            this.f38518a = val$puid;
            this.f38519b = val$str;
        }

        /* renamed from: a */
        public String m43623a() {
            String strM43548E;
            NBSRunnableInstrumentation.preRunMethod(this);
            String name = this.f38518a;
            ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(C6759c.m24570a()).m139873P(this.f38518a);
            if (contactPersonInfoM139873P != null) {
                name = contactPersonInfoM139873P.getName();
                strM43548E = C11350s1.m43548E(C11350s1.m43547D(this.f38518a));
            } else {
                strM43548E = null;
            }
            String str = "";
            if (TextUtils.isEmpty(strM43548E) && !TextUtils.isEmpty(name)) {
                strM43548E = "";
            }
            if (!TextUtils.isEmpty(strM43548E) && TextUtils.isEmpty(name)) {
                name = "";
            }
            if (TextUtils.isEmpty(strM43548E) && TextUtils.isEmpty(name)) {
                name = "";
            } else {
                str = strM43548E;
            }
            String strTrim = String.format(this.f38519b, str, name).trim();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strTrim;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM43623a = m43623a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM43623a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.s1$c */
    public class c implements InterfaceC40499d<LessonMember> {

        /* renamed from: a */
        public final /* synthetic */ UserStatusData f38520a;

        /* renamed from: b */
        public final /* synthetic */ String f38521b;

        public c(final UserStatusData val$userStatusData, final String val$puid) {
            this.f38520a = val$userStatusData;
            this.f38521b = val$puid;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(LessonMember lessonMember) {
            ViewGroup viewGroup;
            if (lessonMember == null) {
                return;
            }
            UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(this.f38520a.mUid);
            C6335d.m22919d().mo22909i(C11350s1.f38498n, "addUserStatusData4=======userStatusData---" + this.f38520a.mUid);
            if (userStatusDataM43570I == null) {
                this.f38520a.setRole(C11350s1.m43547D(this.f38521b));
                this.f38520a.setLessonMember(lessonMember);
                C11350s1.this.f38505a.add(this.f38520a);
            } else {
                userStatusDataM43570I.setLessonMember(lessonMember);
                userStatusDataM43570I.setRole(C11350s1.m43547D(this.f38521b));
                if (userStatusDataM43570I.mView != null || (viewGroup = this.f38520a.mView) == null) {
                    return;
                }
                userStatusDataM43570I.mView = viewGroup;
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.s1$d */
    public class d implements InterfaceC40498c<LessonMember> {

        /* renamed from: a */
        public final /* synthetic */ String f38523a;

        public d(final String val$puid) {
            this.f38523a = val$puid;
        }

        /* renamed from: a */
        public LessonMember m43625a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LessonMember lessonMemberM43614v = C11350s1.this.m43614v(this.f38523a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lessonMemberM43614v;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ LessonMember doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LessonMember lessonMemberM43625a = m43625a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lessonMemberM43625a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.s1$e */
    public class e implements InterfaceC40499d<LessonMember> {

        /* renamed from: a */
        public final /* synthetic */ UserStatusData f38525a;

        public e(final UserStatusData val$screenShareData) {
            this.f38525a = val$screenShareData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(LessonMember lessonMember) {
            if (lessonMember == null) {
                return;
            }
            this.f38525a.setLessonMember(lessonMember);
            EventBus.getDefault().post(new C41398q());
            C11350s1.this.m43597l0();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.s1$f */
    public class f implements InterfaceC40498c<LessonMember> {

        /* renamed from: a */
        public final /* synthetic */ String f38527a;

        public f(final String val$puid) {
            this.f38527a = val$puid;
        }

        /* renamed from: a */
        public LessonMember m43627a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LessonMember lessonMemberM43614v = C11350s1.this.m43614v(this.f38527a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lessonMemberM43614v;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ LessonMember doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LessonMember lessonMemberM43627a = m43627a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lessonMemberM43627a;
        }
    }

    @Nullable
    /* renamed from: E */
    public static String m43548E(MeetRole role) {
        if (role == null) {
            return null;
        }
        switch (g.f38529a[role.ordinal()]) {
        }
        return null;
    }

    /* renamed from: S */
    public static boolean m43551S(MeetRole role) {
        if (role == null) {
            return false;
        }
        return role == MeetRole.ASSISTANT || role == MeetRole.ASS_SPECTATOR;
    }

    /* renamed from: X */
    public static boolean m43555X(MeetRole role) {
        return role != null && role == MeetRole.CREATOR;
    }

    /* renamed from: a0 */
    public static boolean m43557a0(MeetRole role) {
        if (role == null) {
            return false;
        }
        return role == MeetRole.CREATOR || role == MeetRole.TEACHER || role == MeetRole.ASSISTANT || role == MeetRole.ASS_SPECTATOR;
    }

    /* renamed from: g0 */
    public static boolean m43561g0(MeetRole role) {
        return role != null && role == MeetRole.SPECTATOR;
    }

    /* renamed from: n */
    public static boolean m43566n(MeetRole myRole, MeetRole role) {
        boolean z11 = false;
        if (myRole == null || role == null) {
            return false;
        }
        C6335d.m22919d().mo22905d(f38498n, "canControlThis = " + myRole.ordinal() + " role = " + role.ordinal());
        m43553V(myRole);
        MeetRole meetRole = MeetRole.ASSISTANT;
        boolean z12 = true;
        if ((myRole == meetRole || myRole == MeetRole.ASS_SPECTATOR) && (m43553V(role) || role == meetRole || role == MeetRole.ASS_SPECTATOR)) {
            z11 = true;
        }
        if (!m43563i0(myRole) || (!m43553V(role) && role != meetRole && role != MeetRole.ASS_SPECTATOR)) {
            z12 = z11;
        }
        C6335d.m22919d().mo22909i(f38498n, "canControlThis = " + z12);
        return z12;
    }

    /* renamed from: B */
    public synchronized UserStatusData m43568B() {
        return m43570I(this.f38513i);
    }

    /* renamed from: I */
    public synchronized UserStatusData m43570I(int userId) {
        if (userId == 0) {
            try {
                userId = C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid());
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (int size = this.f38505a.size() - 1; size >= 0; size--) {
            UserStatusData userStatusData = this.f38505a.get(size);
            if (userStatusData.mUid == userId) {
                return userStatusData;
            }
        }
        return null;
    }

    /* renamed from: J */
    public synchronized UserStatusData m43571J(String puid) {
        for (int size = this.f38505a.size() - 1; size >= 0; size--) {
            UserStatusData userStatusData = this.f38505a.get(size);
            if (TextUtils.equals(userStatusData.getPuid(), puid)) {
                return userStatusData;
            }
        }
        return null;
    }

    /* renamed from: K */
    public synchronized UserStatusData m43572K(int userId) {
        for (int size = this.f38508d.size() - 1; size >= 0; size--) {
            UserStatusData userStatusData = this.f38508d.get(size);
            if (userStatusData.mUid == userId) {
                return userStatusData;
            }
        }
        return null;
    }

    /* renamed from: N */
    public synchronized LinkedList<String> m43575N() {
        return this.f38512h;
    }

    /* renamed from: Q */
    public synchronized boolean m43578Q() {
        for (int i11 = 0; i11 < this.f38505a.size(); i11++) {
            UserStatusData userStatusData = this.f38505a.get(i11);
            if (userStatusData.getRole() != null && m43557a0(userStatusData.getRole())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: R */
    public synchronized boolean m43579R() {
        for (int i11 = 0; i11 < this.f38505a.size(); i11++) {
            UserStatusData userStatusData = this.f38505a.get(i11);
            if (userStatusData.getRole() != null && m43563i0(userStatusData.getRole())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public synchronized UserStatusData m43583b(ConfUserEntity item, Context context) {
        boolean z11;
        if (item == null) {
            return null;
        }
        try {
            int iM106650u = C26103i.m106650u(item.getUserId(), -1);
            int i11 = f38502r;
            if (iM106650u > i11) {
                iM106650u -= i11;
                z11 = true;
            } else {
                z11 = false;
            }
            C6335d.m22919d().m23008u().mo22909i(f38498n, this.f38505a.size() + " = add----userId===" + iM106650u);
            if (iM106650u < 0) {
                return null;
            }
            UserStatusData userStatusDataM43570I = m43570I(iM106650u);
            String str = iM106650u + "";
            if (userStatusDataM43570I == null) {
                userStatusDataM43570I = m43572K(iM106650u);
                if (userStatusDataM43570I == null) {
                    userStatusDataM43570I = new UserStatusData();
                    userStatusDataM43570I.setUid(iM106650u);
                    userStatusDataM43570I.setPuid(str);
                    if (z11) {
                        userStatusDataM43570I.setScreenShown(1);
                    }
                }
                LessonMember lessonMemberM43614v = m43614v(str);
                if (!TextUtils.isEmpty(item.getUserName())) {
                    lessonMemberM43614v.setUsername(item.getUserName());
                    lessonMemberM43614v.setName(item.getUserName());
                    userStatusDataM43570I.setLessonMember(lessonMemberM43614v);
                }
                this.f38505a.add(userStatusDataM43570I);
            } else if (userStatusDataM43570I.getLessonMember() != null && !TextUtils.isEmpty(item.getUserName())) {
                userStatusDataM43570I.getLessonMember().setUsername(item.getUserName());
                userStatusDataM43570I.getLessonMember().setName(item.getUserName());
            }
            if (item.isEnablePublishAudio()) {
                userStatusDataM43570I.removeStatus(2);
            } else {
                userStatusDataM43570I.appendStatus(2);
            }
            if (item.isEnablePublishVideo()) {
                if (userStatusDataM43570I.mView == null) {
                    userStatusDataM43570I.mView = new RelativeLayout(context);
                }
                userStatusDataM43570I.removeStatus(1);
            } else {
                userStatusDataM43570I.appendStatus(1);
            }
            if (item.isEnablePublishShare()) {
                userStatusDataM43570I.appendStatus(4);
            } else {
                userStatusDataM43570I.removeStatus(4);
            }
            userStatusDataM43570I.setRole(m43547D(str));
            return userStatusDataM43570I;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    public synchronized void m43585d() {
        try {
            if (m43568B() == null) {
                String puid = AccountManager.m97946E().m97969F().getPuid();
                UserStatusData userStatusDataM43572K = m43572K(C26103i.m106649t(puid));
                if (userStatusDataM43572K == null) {
                    userStatusDataM43572K = new UserStatusData();
                    userStatusDataM43572K.setUid(C26103i.m106649t(puid));
                    userStatusDataM43572K.setPuid(puid);
                    userStatusDataM43572K.setRole(m43547D(puid));
                }
                LessonMember lessonMember = new LessonMember();
                lessonMember.setPuid(puid);
                lessonMember.setRole(m43547D(puid));
                lessonMember.setUsername(AccountManager.m97946E().m97969F().getName());
                lessonMember.setPic(AccountManager.m97946E().m97969F().getPic());
                lessonMember.setAudioOff(0);
                lessonMember.setVideoOff(0);
                userStatusDataM43572K.setLessonMember(lessonMember);
                this.f38505a.add(userStatusDataM43572K);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: e */
    public synchronized UserStatusData m43586e(int userId, boolean isScreenShow) {
        if (userId == 0) {
            return null;
        }
        try {
            UserStatusData userStatusDataM43570I = m43570I(userId);
            C6335d.m22919d().m23008u().mo22909i(f38498n, userId + " = addUserStatusData1====size" + this.f38505a.size());
            if (userStatusDataM43570I == null) {
                String str = userId + "";
                UserStatusData userStatusDataM43572K = m43572K(userId);
                if (userStatusDataM43572K == null) {
                    userStatusDataM43572K = new UserStatusData();
                    userStatusDataM43572K.setUid(userId);
                    userStatusDataM43572K.setPuid(str);
                    if (isScreenShow) {
                        userStatusDataM43572K.setScreenShown(1);
                    }
                }
                userStatusDataM43572K.setRole(m43547D(str));
                userStatusDataM43572K.setLessonMember(m43614v(str));
                this.f38505a.add(userStatusDataM43572K);
                userStatusDataM43570I = userStatusDataM43572K;
            }
            return userStatusDataM43570I;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: f */
    public synchronized void m43588f(LessonMember lessonMember) {
        if (lessonMember == null) {
            return;
        }
        UserStatusData userStatusData = new UserStatusData();
        userStatusData.setLessonMember(lessonMember);
        m43590g(userStatusData);
    }

    /* renamed from: g */
    public synchronized void m43590g(UserStatusData userStatusData) {
        if (userStatusData == null) {
            return;
        }
        C6335d.m22919d().mo22909i(f38498n, "addUserStatusData2=======userStatusData---" + userStatusData.mUid);
        C6335d.m22919d().mo22909i(f38498n, "addUserStatusData3=======size---" + this.f38505a.size());
        if (!this.f38505a.contains(userStatusData)) {
            if (userStatusData.mUid <= 0) {
                return;
            }
            String str = userStatusData.mUid + "";
            if (TextUtils.isEmpty(str)) {
            } else {
                C40496a.m164886b().mo31222a(new d(str)).mo31205b(new c(userStatusData, str));
            }
        }
    }

    /* renamed from: h */
    public synchronized void m43591h(RtmChannelMember channelMember) {
        boolean z11;
        if (channelMember == null) {
            return;
        }
        int iM106650u = C26103i.m106650u(channelMember.getUserId(), -1);
        int i11 = f38502r;
        if (iM106650u > i11) {
            iM106650u -= i11;
            z11 = true;
        } else {
            z11 = false;
        }
        if (iM106650u < 0) {
            return;
        }
        C6335d.m22919d().mo22909i(f38498n, "addUserStatusData3====" + channelMember.getUserId());
        m43586e(iM106650u, z11);
    }

    /* renamed from: i */
    public synchronized void m43592i(int userId) {
        try {
            ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(C6759c.m24570a()).m139873P(userId + "");
            if (contactPersonInfoM139873P == null) {
                contactPersonInfoM139873P = new ContactPersonInfo();
                contactPersonInfoM139873P.setPuid(userId + "");
            }
            if (!this.f38506b.contains(contactPersonInfoM139873P)) {
                if (!m43558b0(userId + "")) {
                    this.f38506b.add(contactPersonInfoM139873P);
                    LessonOnlineManager.f37163u2 = false;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: j */
    public synchronized void m43593j(RtmChannelMember channelMember) {
        if (channelMember == null) {
            return;
        }
        int iM106650u = C26103i.m106650u(channelMember.getUserId(), -1);
        if (iM106650u < 0) {
            return;
        }
        m43592i(iM106650u);
    }

    /* renamed from: j0 */
    public synchronized void m43594j0() {
        for (int size = this.f38505a.size() - 1; size >= 0; size--) {
            UserStatusData userStatusData = this.f38505a.get(size);
            if (!m43557a0(userStatusData.getRole()) && !userStatusData.containStatus(2)) {
                userStatusData.appendStatus(2);
            }
        }
    }

    /* renamed from: k */
    public synchronized UserStatusData m43595k(int userId, int status) {
        UserStatusData userStatusDataM43570I;
        C6335d.m22919d().mo22909i("meetingPageAdapter", "------appendStatus----status==" + status);
        userStatusDataM43570I = m43570I(userId);
        if (userStatusDataM43570I != null) {
            userStatusDataM43570I.setScreenSize(0, 0);
            C6335d.m22919d().mo22909i("meetingPageAdapter", "------appendStatus----1111111");
            if (userStatusDataM43570I.appendStatus(status)) {
                C6335d.m22919d().mo22909i("meetingPageAdapter", "------appendStatus----222222");
                m43597l0();
            }
        }
        return userStatusDataM43570I;
    }

    /* renamed from: k0 */
    public synchronized void m43596k0() {
        for (int size = this.f38505a.size() - 1; size >= 0; size--) {
            UserStatusData userStatusData = this.f38505a.get(size);
            if (!m43557a0(userStatusData.getRole()) && !userStatusData.containStatus(1)) {
                userStatusData.appendStatus(1);
            }
        }
    }

    /* renamed from: n0 */
    public synchronized void m43599n0(int userId) {
        try {
            C6335d.m22919d().m23008u().mo22909i(f38498n, userId + " = removeById====size" + this.f38505a.size());
            if (userId == this.f38513i) {
                C6335d.m22919d().m23008u().mo22907e(f38498n, userId + " = removeById==== error error error");
            }
            int size = this.f38505a.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (this.f38505a.get(size).mUid == userId) {
                    this.f38505a.remove(size);
                    break;
                }
                size--;
            }
            int size2 = this.f38508d.size() - 1;
            while (true) {
                if (size2 < 0) {
                    break;
                }
                if (this.f38508d.get(size2).mUid == userId) {
                    this.f38508d.remove(size2);
                    break;
                }
                size2--;
            }
            UserStatusData userStatusData = this.f38515k;
            if (userStatusData != null && userStatusData.mUid == userId) {
                this.f38515k = null;
                this.f38516l = false;
                EventBus.getDefault().post(new C41398q());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: o */
    public synchronized void m43600o() {
        C6335d.m22919d().mo22909i(f38498n, "clear");
        this.f38508d.clear();
        this.f38508d.addAll(this.f38505a);
        this.f38505a.clear();
        m43585d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        r2.f38508d.remove(r0);
     */
    /* renamed from: o0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m43601o0(String puid) {
        try {
            int size = this.f38505a.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (TextUtils.equals(this.f38505a.get(size).getPuid(), puid)) {
                    this.f38505a.remove(size);
                    break;
                }
                size--;
            }
            int size2 = this.f38508d.size() - 1;
            while (true) {
                if (size2 < 0) {
                    break;
                } else if (TextUtils.equals(this.f38508d.get(size2).getPuid(), puid)) {
                    break;
                } else {
                    size2--;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: p */
    public synchronized void m43602p() {
        C6335d.m22919d().mo22909i("onlineCourse", "clearAll");
        this.f38505a.clear();
        this.f38508d.clear();
        this.f38506b.clear();
        this.f38511g = null;
        f38504t = 0;
        f38501q.clear();
        this.f38515k = null;
        this.f38516l = false;
        f38499o = null;
    }

    /* renamed from: q */
    public synchronized void m43604q() {
        C6335d.m22919d().mo22909i("onlineCourse", "clear");
        UserStatusData userStatusDataM43568B = m43568B();
        this.f38508d.clear();
        this.f38505a.clear();
        if (userStatusDataM43568B != null) {
            this.f38505a.add(userStatusDataM43568B);
        }
    }

    /* renamed from: q0 */
    public synchronized UserStatusData m43605q0(int userId, int status) {
        UserStatusData userStatusDataM43570I;
        C6335d.m22919d().mo22909i("meetingPageAdapter", "------removeStatus----status==" + status);
        userStatusDataM43570I = m43570I(userId);
        if (userStatusDataM43570I != null) {
            C6335d.m22919d().mo22909i("meetingPageAdapter", "------removeStatus----1111111");
            if (userStatusDataM43570I.removeStatus(status)) {
                C6335d.m22919d().mo22909i("meetingPageAdapter", "------removeStatus----222222");
                m43597l0();
            }
        }
        return userStatusDataM43570I;
    }

    /* renamed from: r */
    public synchronized void m43606r() {
        C6335d.m22919d().m23008u().mo22909i(f38498n, "clear");
        this.f38508d.clear();
        this.f38508d.addAll(this.f38505a);
        this.f38505a.clear();
    }

    /* renamed from: r0 */
    public synchronized void m43607r0(RtmChannelMember channelMember) {
        if (channelMember == null) {
            return;
        }
        int iM106650u = C26103i.m106650u(channelMember.getUserId(), -1);
        if (iM106650u < 0) {
            return;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setPuid(iM106650u + "");
        this.f38506b.remove(contactPersonInfo);
    }

    /* renamed from: s */
    public synchronized void m43608s() {
        C6335d.m22919d().mo22909i("onlineCourse", "clear");
        this.f38506b.clear();
    }

    /* renamed from: t */
    public synchronized boolean m43610t(String puid) {
        if (TextUtils.isEmpty(puid)) {
            return false;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setPuid(puid);
        return this.f38506b.contains(contactPersonInfo);
    }

    /* renamed from: v0 */
    public synchronized void m43615v0() {
        try {
            for (int size = this.f38505a.size() - 1; size >= 0; size--) {
                UserStatusData userStatusData = this.f38505a.get(size);
                userStatusData.setRole(m43546C(userStatusData.mUid));
            }
            m43597l0();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: w0 */
    public synchronized void m43617w0(IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfos, boolean isCurrentChannel) {
        int i11;
        try {
            ArrayList arrayList = new ArrayList(Arrays.asList(audioVolumeInfos));
            if (!arrayList.isEmpty()) {
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo = (IRtcEngineEventHandler.AudioVolumeInfo) arrayList.get(i12);
                    C6335d.m22919d().mo22905d("AudioVolumeInfo", "-----updateAudioVolumeInfos----=" + audioVolumeInfo.uid + "---=" + audioVolumeInfo.volume);
                    if (!m43560d0(audioVolumeInfo.uid)) {
                        if (audioVolumeInfo.uid == 0) {
                            audioVolumeInfo.uid = this.f38513i;
                        }
                        if (audioVolumeInfo.uid == this.f38513i && (i11 = audioVolumeInfo.volume) > f38504t) {
                            f38504t = i11;
                        }
                    }
                }
            }
            boolean z11 = false;
            for (int size = this.f38505a.size() - 1; size >= 0; size--) {
                UserStatusData userStatusData = this.f38505a.get(size);
                int i13 = 0;
                while (true) {
                    if (i13 < arrayList.size()) {
                        IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo2 = (IRtcEngineEventHandler.AudioVolumeInfo) arrayList.get(i13);
                        if (audioVolumeInfo2.uid == 0) {
                            audioVolumeInfo2.uid = this.f38513i;
                        }
                        if (userStatusData.mUid == audioVolumeInfo2.uid) {
                            if (userStatusData.containStatus(2)) {
                                if (audioVolumeInfo2.uid == this.f38513i) {
                                    userStatusData.setAudioVolumeInfo(null);
                                } else if (System.currentTimeMillis() - userStatusData.getStatusChangeTime(2, true) > 5000 && userStatusData.removeStatus(2)) {
                                    z11 = true;
                                }
                            }
                            if (audioVolumeInfo2.volume > LessonOnlineManager.m41732W3(C6759c.m24570a()).m41847D3()) {
                                userStatusData.setAudioVolumeInfo(audioVolumeInfo2);
                                C6335d.m22919d().mo22909i("AudioVolumeInfo", "-----AudioVolumeInfo----=" + audioVolumeInfo2.uid + "---=" + audioVolumeInfo2.volume);
                                arrayList.remove(i13);
                                break;
                            }
                        }
                        i13++;
                    }
                }
            }
            if (z11) {
                m43597l0();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: y0 */
    public synchronized void m43620y0(String puid, MeetRole role) {
        C11276b next;
        try {
            C6335d.m22919d().m23008u().mo22909i(f38498n, "updateUserStatusRole .." + role.ordinal());
            int iM106650u = C26103i.m106650u(puid, -1);
            if (iM106650u < 0) {
                return;
            }
            UserStatusData userStatusDataM43570I = m43570I(iM106650u);
            if (userStatusDataM43570I != null) {
                Iterator<C11276b> it = f38500p.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (TextUtils.equals(next.m43072b(), puid)) {
                            break;
                        }
                    }
                }
                if (m43557a0(role)) {
                    if (next == null) {
                        C11276b c11276b = new C11276b();
                        c11276b.m43074d(puid);
                        c11276b.m43073c(role);
                        f38500p.add(c11276b);
                    } else {
                        next.m43073c(role);
                    }
                } else if (next != null) {
                    f38500p.remove(next);
                }
                userStatusDataM43570I.setRole(role);
                m43597l0();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: z */
    public synchronized int m43621z() {
        int i11;
        try {
            List<UserStatusData> list = this.f38505a;
            i11 = 0;
            if (list != null) {
                for (UserStatusData userStatusData : list) {
                    if (userStatusData != null && (!userStatusData.containStatus(2) || !userStatusData.containStatus(1))) {
                        i11++;
                    }
                }
            }
            C6335d.m22919d().mo22909i(f38498n, "getHosterCount..." + i11);
        } catch (Throwable th2) {
            throw th2;
        }
        return i11;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.s1$g */
    public static /* synthetic */ class g {

        /* renamed from: a */
        public static final /* synthetic */ int[] f38529a;

        static {
            int[] iArr = new int[MeetRole.values().length];
            f38529a = iArr;
            try {
                iArr[MeetRole.CREATOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38529a[MeetRole.TEACHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38529a[MeetRole.ASS_SPECTATOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38529a[MeetRole.ASSISTANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f38529a[MeetRole.STUDENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f38529a[MeetRole.SPECTATOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: A */
    public static synchronized C11350s1 m43545A() {
        try {
            if (f38499o == null) {
                f38499o = new C11350s1();
            }
            if (f38499o.f38513i == 0 && !TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPuid())) {
                f38499o.f38513i = Integer.parseInt(AccountManager.m97946E().m97969F().getPuid());
                C11350s1 c11350s1 = f38499o;
                c11350s1.f38514j = f38502r + c11350s1.f38513i;
                C6335d.m22919d().m23008u().mo22909i(f38498n, "instance.myUserId = " + f38499o.f38513i);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38499o;
    }

    /* renamed from: C */
    public static MeetRole m43546C(int uid) {
        return m43547D(uid + "");
    }

    /* renamed from: D */
    public static MeetRole m43547D(String puid) {
        MeetRole meetRoleM43071a = MeetRole.STUDENT;
        List<C11276b> list = f38500p;
        if (list != null && !list.isEmpty()) {
            Iterator<C11276b> it = f38500p.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C11276b next = it.next();
                if (next != null && TextUtils.equals(next.m43072b(), puid)) {
                    meetRoleM43071a = next.m43071a();
                    break;
                }
            }
        }
        List<String> list2 = f38501q;
        return (list2 == null || list2.isEmpty() || !f38501q.contains(puid)) ? meetRoleM43071a : (meetRoleM43071a == null || !m43557a0(meetRoleM43071a)) ? MeetRole.SPECTATOR : MeetRole.ASS_SPECTATOR;
    }

    /* renamed from: F */
    public static int m43549F(int uid) {
        int i11 = f38502r;
        return uid > i11 ? uid - i11 : uid;
    }

    /* renamed from: H */
    public static List<C11276b> m43550H() {
        return f38500p;
    }

    /* renamed from: V */
    public static boolean m43553V(MeetRole role) {
        return (role == MeetRole.CREATOR || role == MeetRole.TEACHER || role == MeetRole.ASSISTANT || role == MeetRole.ASS_SPECTATOR) ? false : true;
    }

    /* renamed from: W */
    public static boolean m43554W(String puid) {
        List<C11276b> list = f38500p;
        if (list == null || list.isEmpty()) {
            return true;
        }
        for (C11276b c11276b : f38500p) {
            if (c11276b != null && TextUtils.equals(c11276b.m43072b(), puid)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c0 */
    public static boolean m43559c0(int uid) {
        if (uid <= f38502r) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(uid - f38502r);
        sb2.append("");
        return TextUtils.equals(sb2.toString(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: d0 */
    public static boolean m43560d0(int uid) {
        return uid > f38502r;
    }

    /* renamed from: i0 */
    public static boolean m43563i0(MeetRole role) {
        return role == MeetRole.CREATOR || role == MeetRole.TEACHER;
    }

    /* renamed from: l */
    public static boolean m43564l(int mainUid, int controlUid) {
        if (mainUid == 0 || controlUid == 0) {
            return false;
        }
        return m43565m(m43545A().m43570I(mainUid), m43545A().m43570I(controlUid));
    }

    /* renamed from: m */
    public static boolean m43565m(UserStatusData myUserStatusData, UserStatusData userStatusData) {
        if (myUserStatusData == null || userStatusData == null) {
            return false;
        }
        return m43566n(myUserStatusData.getRole(), userStatusData.getRole());
    }

    /* renamed from: G */
    public UserStatusData m43569G() {
        return this.f38511g;
    }

    /* renamed from: L */
    public List<UserStatusData> m43573L() {
        return this.f38505a;
    }

    /* renamed from: M */
    public int m43574M() {
        int i11 = 0;
        boolean z11 = C11330m.f38454z == 1;
        List<UserStatusData> list = this.f38505a;
        if (list != null && !list.isEmpty()) {
            if (z11) {
                return this.f38505a.size();
            }
            for (UserStatusData userStatusData : this.f38505a) {
                if (userStatusData != null && (!userStatusData.containStatus(1) || !userStatusData.containStatus(2))) {
                    i11++;
                    if (i11 >= 3) {
                        break;
                    }
                }
            }
        }
        return i11;
    }

    /* renamed from: O */
    public List<ContactPersonInfo> m43576O() {
        return this.f38506b;
    }

    /* renamed from: P */
    public LiveData<List<ContactPersonInfo>> m43577P() {
        if (this.f38510f.getValue() == null) {
            m43597l0();
        }
        return this.f38510f;
    }

    /* renamed from: U */
    public boolean m43580U(ContactPersonInfo contactPersonInfo) {
        if (contactPersonInfo == null) {
            return false;
        }
        return this.f38506b.contains(contactPersonInfo);
    }

    /* renamed from: Y */
    public boolean m43581Y(int uid) {
        UserStatusData userStatusData = this.f38511g;
        return userStatusData != null && uid > f38502r && userStatusData.mUid == uid;
    }

    /* renamed from: Z */
    public boolean m43582Z(int uid) {
        UserStatusData userStatusData = this.f38511g;
        if (userStatusData == null) {
            return false;
        }
        int i11 = userStatusData.mUid;
        return i11 == uid || uid + f38502r == i11;
    }

    /* renamed from: c */
    public void m43584c(String puid) {
        if (f38501q.contains(puid)) {
            return;
        }
        f38501q.add(puid);
    }

    /* renamed from: e0 */
    public boolean m43587e0() {
        return this.f38516l;
    }

    /* renamed from: f0 */
    public boolean m43589f0() {
        UserStatusData userStatusData = this.f38511g;
        return (userStatusData == null || this.f38514j == userStatusData.mUid) ? false : true;
    }

    /* renamed from: l0 */
    public void m43597l0() {
        this.f38509e.postValue(this.f38505a);
    }

    /* renamed from: p0 */
    public void m43603p0(int uid) {
        UserStatusData userStatusData = this.f38511g;
        if (userStatusData == null || userStatusData.mUid != uid) {
            return;
        }
        try {
            this.f38512h.pop();
            String strPeek = this.f38512h.peek();
            if (TextUtils.isEmpty(strPeek)) {
                m43611t0(null);
                return;
            }
            String[] strArrSplit = strPeek.split(Constants.COLON_SEPARATOR);
            if (strArrSplit.length != 2) {
                m43611t0(null);
                return;
            }
            LessonOnlineManager.m41729V3().m42013X8(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]));
        } catch (Exception e11) {
            m43611t0(null);
            C6335d.m22919d().m23008u().mo22953q(f38498n, e11);
        }
    }

    /* renamed from: s0 */
    public void m43609s0(UserStatusData exChangeData) {
        this.f38515k = exChangeData;
    }

    /* renamed from: u */
    public LessonMember m43612u(ContactPersonInfo contactPersonInfo) {
        if (contactPersonInfo == null) {
            return null;
        }
        LessonMember lessonMember = new LessonMember();
        lessonMember.setPuid(contactPersonInfo.getPuid());
        lessonMember.setRole(m43547D(contactPersonInfo.getPuid()));
        lessonMember.setUsername(contactPersonInfo.getShowName());
        lessonMember.setPic(contactPersonInfo.getPic());
        lessonMember.setAudioOff(0);
        lessonMember.setVideoOff(0);
        return lessonMember;
    }

    /* renamed from: u0 */
    public void m43613u0(boolean showChanged) {
        this.f38516l = showChanged;
    }

    /* renamed from: v */
    public LessonMember m43614v(String puid) {
        LessonMember lessonMember = new LessonMember();
        lessonMember.setPuid(puid);
        ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(C6759c.m24570a()).m139873P(puid);
        if (contactPersonInfoM139873P == null) {
            lessonMember.setUsername(puid);
            return lessonMember;
        }
        lessonMember.setRole(m43547D(puid));
        lessonMember.setUsername(contactPersonInfoM139873P.getShowName());
        lessonMember.setPic(contactPersonInfoM139873P.getPic());
        lessonMember.setAudioOff(0);
        lessonMember.setVideoOff(0);
        return lessonMember;
    }

    /* renamed from: w */
    public LiveData<List<UserStatusData>> m43616w() {
        if (this.f38509e.getValue() == null) {
            m43597l0();
        }
        return this.f38509e;
    }

    /* renamed from: y */
    public UserStatusData m43619y() {
        return this.f38515k;
    }

    /* renamed from: z0 */
    public void m43622z0() {
        this.f38510f.postValue(this.f38506b);
    }

    public C11350s1() throws NumberFormatException {
        int i11;
        if (TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPuid())) {
            i11 = 0;
        } else {
            i11 = Integer.parseInt(AccountManager.m97946E().m97969F().getPuid());
        }
        this.f38513i = i11;
        this.f38514j = f38502r + i11;
        this.f38516l = false;
        this.f38517m = new a(Looper.getMainLooper());
    }

    /* renamed from: T */
    public static boolean m43552T(String puid) {
        MeetRole meetRoleM43547D = m43547D(puid);
        if (meetRoleM43547D == null) {
            return false;
        }
        if (meetRoleM43547D != MeetRole.ASSISTANT && meetRoleM43547D != MeetRole.ASS_SPECTATOR) {
            return false;
        }
        return true;
    }

    /* renamed from: b0 */
    public static boolean m43558b0(String puid) {
        MeetRole meetRoleM43547D = m43547D(puid);
        if (meetRoleM43547D == null) {
            return false;
        }
        if (meetRoleM43547D != MeetRole.CREATOR && meetRoleM43547D != MeetRole.TEACHER && meetRoleM43547D != MeetRole.ASSISTANT && meetRoleM43547D != MeetRole.ASS_SPECTATOR) {
            return false;
        }
        return true;
    }

    /* renamed from: h0 */
    public static boolean m43562h0(String puid) {
        return m43561g0(m43547D(puid));
    }

    /* renamed from: x */
    public static void m43567x(String str, String puid, InterfaceC40499d<String> callback) {
        C40496a.m164886b().mo31222a(new b(puid, str)).mo31205b(callback);
    }

    /* renamed from: m0 */
    public void m43598m0(long delayMillis) {
        C6335d.m22919d().m23008u().mo22909i(f38498n, "refreshDelay.." + delayMillis);
        this.f38517m.removeMessages(9);
        this.f38517m.sendEmptyMessageDelayed(9, delayMillis);
    }

    /* renamed from: t0 */
    public void m43611t0(UserStatusData screenShareData) {
        Object objValueOf;
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("-setScreenShareData- = ");
        if (screenShareData == null) {
            objValueOf = "null";
        } else {
            objValueOf = Integer.valueOf(screenShareData.mUid);
        }
        sb2.append(objValueOf);
        abstractC6346oM23008u.mo22909i(f38498n, sb2.toString());
        if (this.f38511g != screenShareData) {
            this.f38511g = screenShareData;
            if (screenShareData != null && screenShareData.mUid > f38502r) {
                String str = (screenShareData.mUid - f38502r) + "";
                if (!TextUtils.isEmpty(str)) {
                    C40496a.m164886b().mo31222a(new f(str)).mo31205b(new e(screenShareData));
                    return;
                }
                return;
            }
            EventBus.getDefault().post(new C41398q());
            m43597l0();
        }
    }

    /* renamed from: x0 */
    public void m43618x0(ContactPersonInfo personInfo) {
        LessonMember lessonMember;
        UserStatusData userStatusDataM43569G = m43545A().m43569G();
        if (userStatusDataM43569G != null) {
            int iM43549F = m43549F(userStatusDataM43569G.mUid);
            if (personInfo.getPuid() != null && iM43549F == C26103i.m106649t(personInfo.getPuid()) && (lessonMember = userStatusDataM43569G.getLessonMember()) != null) {
                lessonMember.setUsername(personInfo.getShowName());
            }
        }
    }
}
