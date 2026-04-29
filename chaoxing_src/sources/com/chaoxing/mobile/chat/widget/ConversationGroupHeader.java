package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttClassQRCodeInfo;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ImInviteCodeInfo;
import com.chaoxing.mobile.chat.bean.ChatGroupPublicBean;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.ChatRecordSearchActivity;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.chat.widget.DialogC10223k;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.push.C20714f;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.InterfaceC0113c;
import p1063wv.C41243d;
import p514df.C32544d;
import p624he.C33627c;
import p693js.C35189c;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationGroupHeader extends RelativeLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: c0 */
    public static final String f33853c0 = "ConversationGroupHeader";

    /* renamed from: A */
    public ImInviteCodeInfo f33854A;

    /* renamed from: B */
    public C8768q1 f33855B;

    /* renamed from: C */
    public ViewGroup f33856C;

    /* renamed from: D */
    public TextView f33857D;

    /* renamed from: E */
    public TextView f33858E;

    /* renamed from: F */
    public ViewGroup f33859F;

    /* renamed from: G */
    public ViewGroup f33860G;

    /* renamed from: H */
    public ViewGroup f33861H;

    /* renamed from: I */
    public ViewGroup f33862I;

    /* renamed from: J */
    public TextView f33863J;

    /* renamed from: K */
    public boolean f33864K;

    /* renamed from: L */
    public Handler f33865L;

    /* renamed from: M */
    public ViewGroup f33866M;

    /* renamed from: N */
    public TextView f33867N;

    /* renamed from: O */
    public TextView f33868O;

    /* renamed from: P */
    public TextView f33869P;

    /* renamed from: Q */
    public boolean f33870Q;

    /* renamed from: R */
    public ChatCourseInfo f33871R;

    /* renamed from: S */
    public TextView f33872S;

    /* renamed from: T */
    public CourseQrCode f33873T;

    /* renamed from: U */
    public View f33874U;

    /* renamed from: V */
    public View f33875V;

    /* renamed from: W */
    public int f33876W;

    /* renamed from: a */
    public Context f33877a;

    /* renamed from: a0 */
    public boolean f33878a0;

    /* renamed from: b */
    public View f33879b;

    /* renamed from: b0 */
    public ChatGroupPublicBean f33880b0;

    /* renamed from: c */
    public RelativeLayout f33881c;

    /* renamed from: d */
    public TextView f33882d;

    /* renamed from: e */
    public LinearLayout f33883e;

    /* renamed from: f */
    public TextView f33884f;

    /* renamed from: g */
    public RelativeLayout f33885g;

    /* renamed from: h */
    public TextView f33886h;

    /* renamed from: i */
    public InterfaceC10126p f33887i;

    /* renamed from: j */
    public SwitchButton f33888j;

    /* renamed from: k */
    public SwitchButton f33889k;

    /* renamed from: l */
    public TextView f33890l;

    /* renamed from: m */
    public ViewGroup f33891m;

    /* renamed from: n */
    public TextView f33892n;

    /* renamed from: o */
    public TextView f33893o;

    /* renamed from: p */
    public C35189c f33894p;

    /* renamed from: q */
    public ViewGroup f33895q;

    /* renamed from: r */
    public TextView f33896r;

    /* renamed from: s */
    public ViewGroup f33897s;

    /* renamed from: t */
    public TextView f33898t;

    /* renamed from: u */
    public EMGroup f33899u;

    /* renamed from: v */
    public RelativeLayout f33900v;

    /* renamed from: w */
    public String f33901w;

    /* renamed from: x */
    public SwitchButton f33902x;

    /* renamed from: y */
    public RelativeLayout f33903y;

    /* renamed from: z */
    public SearchBar f33904z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$a */
    public class DialogInterfaceOnClickListenerC10111a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10111a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$b */
    public class DialogInterfaceOnClickListenerC10112b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f33906a;

        public DialogInterfaceOnClickListenerC10112b(final JSONObject val$joObject) {
            this.f33906a = val$joObject;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            try {
                this.f33906a.put(NotificationCompat.GROUP_KEY_SILENT, 0);
                ConversationGroupHeader conversationGroupHeader = ConversationGroupHeader.this;
                conversationGroupHeader.m38591u(conversationGroupHeader.f33899u.getGroupId(), this.f33906a);
                EventBus.getDefault().post(new C32544d(ConversationGroupHeader.this.f33899u.getGroupId(), ConversationGroupHeader.this.f33902x.isChecked()));
                ConversationGroupHeader.this.f33864K = true;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$c */
    public class C10113c implements InterfaceC0113c {

        /* renamed from: a */
        public final /* synthetic */ boolean f33908a;

        public C10113c(final boolean val$silent) {
            this.f33908a = val$silent;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().mo22935D("muteGroutChat onFailed msg = " + msg);
            C6784m.m24769e(ConversationGroupHeader.this.f33902x, this.f33908a ^ true);
            C6518a.m23606k(ConversationGroupHeader.this.f33877a, msg).m23623s();
        }

        @Override // p010a9.InterfaceC0113c
        public void onSuccess(Object data) {
            C6335d.m22919d().mo22935D("muteGroutChat onSuccess data = " + data);
            if (data instanceof Boolean) {
                if (((Boolean) data).booleanValue()) {
                    EventBus.getDefault().post(new C32544d(ConversationGroupHeader.this.f33899u.getGroupId(), this.f33908a));
                } else {
                    C6784m.m24769e(ConversationGroupHeader.this.f33902x, true ^ this.f33908a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$d */
    public class C10114d extends C26058b {
        public C10114d() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            C6335d.m22919d().m23008u().mo22909i(ConversationGroupHeader.f33853c0, "editQRCode...onPostExecute");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$e */
    public class C10115e extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ String f33911a;

        public C10115e(final String val$groupId) {
            this.f33911a = val$groupId;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (((Boolean) obj).booleanValue()) {
                ConversationGroupHeader conversationGroupHeader = ConversationGroupHeader.this;
                conversationGroupHeader.m38582I(this.f33911a, conversationGroupHeader.f33902x.isChecked() ? 1 : 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$f */
    public class RunnableC10116f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$cmdMsg;

        public RunnableC10116f(final EMMessage val$cmdMsg) {
            this.val$cmdMsg = val$cmdMsg;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMClient.getInstance().chatManager().sendMessage(this.val$cmdMsg);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$g */
    public class ViewOnClickListenerC10117g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f33913a;

        public ViewOnClickListenerC10117g(final EMGroup val$groupInfo) {
            this.f33913a = val$groupInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ConversationGroupHeader.this.f33887i != null) {
                ConversationGroupHeader.this.f33887i.mo35863S(this.f33913a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$h */
    public class C10118h implements Observer<C32518b<DataModel<CourseQrCode>>> {
        public C10118h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseQrCode>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<CourseQrCode> dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getData() != null) {
                        CourseQrCode data = apiResponse.f125855c.getData();
                        ConversationGroupHeader.this.f33854A = new ImInviteCodeInfo();
                        ConversationGroupHeader.this.f33854A.setCode2Url(data.getCls2dbcurl());
                        ConversationGroupHeader.this.f33854A.setInviteCode(data.getInvitecode());
                        ConversationGroupHeader.this.f33886h.setText(ConversationGroupHeader.this.f33854A.getInviteCode());
                        ConversationGroupHeader.this.f33886h.setVisibility(0);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$i */
    public class C10119i implements InterfaceC40499d<TData<ImInviteCodeInfo>> {
        public C10119i() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ImInviteCodeInfo> imInviteCodeInfoTData) {
            int expire;
            if (imInviteCodeInfoTData == null) {
                ConversationGroupHeader.this.setGroupQRCode(false);
                ConversationGroupHeader.this.f33886h.setVisibility(8);
                return;
            }
            if (imInviteCodeInfoTData.getResult() == 1) {
                ConversationGroupHeader.this.f33854A = imInviteCodeInfoTData.getData();
                expire = ConversationGroupHeader.this.f33854A.getExpire();
                if (expire == 0) {
                    ConversationGroupHeader.this.setGroupQRCode(true);
                    ConversationGroupHeader.this.f33886h.setText(ConversationGroupHeader.this.f33854A.getInviteCode());
                    ConversationGroupHeader.this.f33886h.setVisibility(0);
                    ConversationGroupHeader.this.m38589s();
                    return;
                }
            } else {
                expire = 0;
            }
            ConversationGroupHeader.this.setGroupQRCode(false);
            ConversationGroupHeader.this.f33886h.setVisibility(8);
            if (expire == 1) {
                ConversationGroupHeader.this.m38589s();
                return;
            }
            String errorMsg = imInviteCodeInfoTData.getErrorMsg();
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "获取群二维码失败";
            }
            C6518a.m23606k(ConversationGroupHeader.this.f33877a, errorMsg).m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationGroupHeader.this.setGroupQRCode(false);
            ConversationGroupHeader.this.f33886h.setVisibility(8);
            C6518a.m23606k(ConversationGroupHeader.this.f33877a, throwable.getMessage()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$j */
    public class C10120j implements InterfaceC40498c<TData<ImInviteCodeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f33917a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$j$a */
        public class a extends C2815a<TData<ImInviteCodeInfo>> {
            public a() {
            }
        }

        public C10120j(final String val$url) {
            this.f33917a = val$url;
        }

        /* renamed from: a */
        public TData<ImInviteCodeInfo> m38599a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ImInviteCodeInfo> tData = null;
            try {
                String strM135959g = C33627c.m135959g(this.f33917a);
                if (!TextUtils.isEmpty(strM135959g)) {
                    tData = (TData) C41243d.m166798a().m107936s(strM135959g, new a().m2969g());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tData;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<ImInviteCodeInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ImInviteCodeInfo> tDataM38599a = m38599a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM38599a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$k */
    public class C10121k implements InterfaceC40499d<TData<ImInviteCodeInfo>> {
        public C10121k() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ImInviteCodeInfo> imInviteCodeInfoTData) {
            if (imInviteCodeInfoTData == null) {
                ConversationGroupHeader.this.setGroupQRCode(true);
                ConversationGroupHeader.this.f33886h.setVisibility(0);
                C6518a.m23606k(ConversationGroupHeader.this.f33877a, "关闭群二维码失败").m23623s();
            } else if (imInviteCodeInfoTData.getResult() == 1) {
                ConversationGroupHeader.this.setGroupQRCode(false);
                ConversationGroupHeader.this.f33886h.setVisibility(8);
                ConversationGroupHeader.this.m38589s();
            } else {
                ConversationGroupHeader.this.setGroupQRCode(true);
                ConversationGroupHeader.this.f33886h.setVisibility(0);
                String errorMsg = imInviteCodeInfoTData.getErrorMsg();
                C6518a.m23606k(ConversationGroupHeader.this.f33877a, TextUtils.isEmpty(errorMsg) ? "关闭群二维码失败" : errorMsg).m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationGroupHeader.this.setGroupQRCode(true);
            ConversationGroupHeader.this.f33886h.setVisibility(0);
            C6518a.m23606k(ConversationGroupHeader.this.f33877a, throwable.getMessage()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$l */
    public class C10122l implements InterfaceC40498c<TData<ImInviteCodeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f33921a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$l$a */
        public class a extends C2815a<TData<ImInviteCodeInfo>> {
            public a() {
            }
        }

        public C10122l(final String val$url) {
            this.f33921a = val$url;
        }

        /* renamed from: a */
        public TData<ImInviteCodeInfo> m38601a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ImInviteCodeInfo> tData = null;
            try {
                String strM135959g = C33627c.m135959g(this.f33921a);
                if (!TextUtils.isEmpty(strM135959g)) {
                    tData = (TData) C41243d.m166798a().m107936s(strM135959g, new a().m2969g());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tData;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<ImInviteCodeInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ImInviteCodeInfo> tDataM38601a = m38601a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM38601a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$m */
    public class C10123m implements DialogC10223k.e {

        /* renamed from: a */
        public final /* synthetic */ boolean f33924a;

        public C10123m(final boolean val$isClassGroup) {
            this.f33924a = val$isClassGroup;
        }

        @Override // com.chaoxing.mobile.chat.widget.DialogC10223k.e
        /* renamed from: a */
        public void mo38602a() {
            if (!this.f33924a) {
                AttChatGroup attChatGroup = new AttChatGroup();
                attChatGroup.setGroupId(ConversationGroupHeader.this.f33899u.getGroupId());
                ConversationGroupHeader conversationGroupHeader = ConversationGroupHeader.this;
                attChatGroup.setGroupName(conversationGroupHeader.f33855B.m33806G0(conversationGroupHeader.f33899u));
                attChatGroup.setInviteCode(ConversationGroupHeader.this.f33854A.getInviteCode());
                ConversationGroupHeader conversationGroupHeader2 = ConversationGroupHeader.this;
                attChatGroup.setListPic((ArrayList) conversationGroupHeader2.f33855B.m33821K0(conversationGroupHeader2.f33899u, new ArrayList()));
                SourceData sourceData = new SourceData();
                sourceData.setSourceType(23);
                sourceData.setAttChatGroup(attChatGroup);
                C13449m.m51823M(ConversationGroupHeader.this.f33877a, sourceData);
                return;
            }
            SourceData sourceData2 = new SourceData();
            sourceData2.setSourceType(44);
            AttClassQRCodeInfo attClassQRCodeInfo = new AttClassQRCodeInfo();
            if (ConversationGroupHeader.this.f33873T != null) {
                attClassQRCodeInfo.setClazzId(ConversationGroupHeader.this.f33873T.getId());
                attClassQRCodeInfo.setInvitecode(ConversationGroupHeader.this.f33873T.getInvitecode());
                attClassQRCodeInfo.setUrl(C21883s.m86733J2(ConversationGroupHeader.this.f33873T.getInvitecode()));
            }
            if (ConversationGroupHeader.this.f33871R != null) {
                attClassQRCodeInfo.setCourseId(ConversationGroupHeader.this.f33871R.courseid);
                attClassQRCodeInfo.setCourseLogo(ConversationGroupHeader.this.f33871R.getImageUrl());
                attClassQRCodeInfo.setCourseName(ConversationGroupHeader.this.f33871R.coursename);
                attClassQRCodeInfo.setCourseTeacher(ConversationGroupHeader.this.f33871R.teacherfactor);
            }
            sourceData2.setAttClassQRCodeInfo(attClassQRCodeInfo);
            C13449m.m51823M(ConversationGroupHeader.this.f33877a, sourceData2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$n */
    public class DialogInterfaceOnClickListenerC10124n implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10124n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationGroupHeader.this.m38590t();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$o */
    public class DialogInterfaceOnDismissListenerC10125o implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC10125o() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            if (ConversationGroupHeader.this.f33864K) {
                return;
            }
            ConversationGroupHeader.this.f33902x.setChecked(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationGroupHeader$p */
    public interface InterfaceC10126p {
        /* renamed from: A4 */
        void mo35855A4();

        /* renamed from: B4 */
        void mo35856B4();

        /* renamed from: I */
        void mo35858I();

        /* renamed from: L */
        void mo35860L();

        /* renamed from: S */
        void mo35863S(EMGroup groupInfo);

        /* renamed from: h */
        void mo35873h();

        /* renamed from: m1 */
        void mo35878m1(ChatGroupPublicBean bean);

        /* renamed from: n1 */
        void mo35879n1();

        /* renamed from: o1 */
        void mo35881o1();

        /* renamed from: s */
        void mo35886s();
    }

    public ConversationGroupHeader(Context context) {
        super(context);
        this.f33864K = false;
        this.f33865L = new Handler();
        this.f33876W = 1;
        this.f33878a0 = false;
        m38595y(context);
    }

    /* renamed from: r */
    public final void m38588r(final JSONObject joObject) {
        this.f33864K = false;
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC10125o());
        customerDialog.m24883z(C8207R.string.message_chat_talk).m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC10112b(joObject)).m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC10111a()).show();
    }

    public void setTvGroupPublicContent(ChatGroupPublicBean bean) {
        String content;
        this.f33878a0 = true;
        this.f33880b0 = bean;
        if (this.f33884f != null) {
            if (bean != null) {
                content = bean.getContent();
                if (!TextUtils.isEmpty(bean.getTitle())) {
                    content = bean.getTitle();
                }
            } else {
                content = "";
            }
            this.f33884f.setText(TextUtils.isEmpty(content) ? "" : content);
            this.f33884f.setVisibility(TextUtils.isEmpty(content) ? 8 : 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setAddMemberViewVisibility(boolean show) {
        boolean z11;
        ViewGroup viewGroup = this.f33856C;
        if (show) {
            z11 = this.f33876W == 1;
        }
        C6784m.m24779o(viewGroup, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGroupQRCode(boolean checked) {
        this.f33888j.setOnCheckedChangeListener(null);
        this.f33888j.setChecked(checked);
        this.f33888j.setOnCheckedChangeListener(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setQRCodeViewVisibility(boolean show) {
        boolean z11;
        RelativeLayout relativeLayout = this.f33885g;
        if (show) {
            z11 = this.f33876W == 1;
        }
        C6784m.m24779o(relativeLayout, z11);
    }

    /* renamed from: A */
    public void m38574A(View view) {
        this.f33904z = (SearchBar) view.findViewById(C8207R.id.searchBar);
        this.f33881c = (RelativeLayout) view.findViewById(C8207R.id.rlGroupName);
        this.f33882d = (TextView) view.findViewById(C8207R.id.tvGroupName);
        this.f33883e = (LinearLayout) view.findViewById(C8207R.id.llGroupPublic);
        this.f33884f = (TextView) view.findViewById(C8207R.id.tvGroupPublicContent);
        this.f33883e.setOnClickListener(this);
        this.f33885g = (RelativeLayout) view.findViewById(C8207R.id.rlGroupQRCode);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvQRCodeText);
        this.f33886h = textView;
        textView.setOnClickListener(this);
        this.f33888j = (SwitchButton) view.findViewById(C8207R.id.cbGroupQRCode);
        this.f33856C = (ViewGroup) view.findViewById(C8207R.id.rlAddMember);
        this.f33900v = (RelativeLayout) view.findViewById(C8207R.id.rlNoDisturbing);
        this.f33889k = (SwitchButton) view.findViewById(C8207R.id.cbNoDisturbing);
        this.f33890l = (TextView) view.findViewById(C8207R.id.tvClearChatRecord);
        this.f33857D = (TextView) view.findViewById(C8207R.id.tvActionHistory);
        this.f33891m = (ViewGroup) view.findViewById(C8207R.id.rlGroupMember);
        this.f33861H = (ViewGroup) view.findViewById(C8207R.id.vgActionHistory);
        this.f33860G = (ViewGroup) view.findViewById(C8207R.id.vgClearChatRecord);
        this.f33858E = (TextView) view.findViewById(C8207R.id.tvHistoryFile);
        this.f33859F = (ViewGroup) view.findViewById(C8207R.id.vgSearchChatRecord);
        this.f33892n = (TextView) view.findViewById(C8207R.id.tvMemberLable);
        this.f33893o = (TextView) view.findViewById(C8207R.id.tvGroupMemberCount);
        this.f33862I = (ViewGroup) view.findViewById(C8207R.id.vgGroupManage);
        this.f33863J = (TextView) view.findViewById(C8207R.id.tvGroupManage);
        this.f33866M = (ViewGroup) view.findViewById(C8207R.id.vgReport);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tvReport);
        this.f33867N = textView2;
        textView2.setOnClickListener(this);
        this.f33889k.setOnCheckedChangeListener(this);
        this.f33890l.setOnClickListener(this);
        this.f33857D.setOnClickListener(this);
        this.f33857D.setVisibility(8);
        this.f33903y = (RelativeLayout) C6783l.m24761k(this, C8207R.id.rlSilent);
        this.f33902x = (SwitchButton) C6783l.m24761k(this, C8207R.id.cbSilent);
        this.f33874U = view.findViewById(C8207R.id.view1);
        this.f33875V = view.findViewById(C8207R.id.view2);
        this.f33856C.setOnClickListener(this);
        this.f33904z.setVisibility(8);
        this.f33904z.setOnClickListener(this);
        this.f33895q = (ViewGroup) view.findViewById(C8207R.id.vgAssociateCourse);
        this.f33896r = (TextView) view.findViewById(C8207R.id.tvAssociateCourse);
        this.f33897s = (ViewGroup) view.findViewById(C8207R.id.vgOneKeyGroup);
        this.f33898t = (TextView) view.findViewById(C8207R.id.tvOneKeyGroup);
        this.f33868O = (TextView) view.findViewById(C8207R.id.tvLabGroupName);
        this.f33869P = (TextView) view.findViewById(C8207R.id.tvLabGroupQRCode);
        this.f33872S = (TextView) view.findViewById(C8207R.id.tv_qrcode_arrow);
        TextView textView3 = this.f33896r;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
        TextView textView4 = this.f33898t;
        if (textView4 != null) {
            textView4.setOnClickListener(this);
        }
        ViewGroup viewGroup = this.f33859F;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
        TextView textView5 = this.f33858E;
        if (textView5 != null) {
            textView5.setOnClickListener(this);
        }
        TextView textView6 = this.f33863J;
        if (textView6 != null) {
            textView6.setOnClickListener(this);
        }
        this.f33904z.setSearchText(getResources().getString(C8207R.string.pcenter_wechat_search_member));
    }

    /* renamed from: B */
    public final boolean m38575B(EMGroup groupInfo) {
        if (groupInfo == null) {
            return false;
        }
        return C8717g0.m33264a1(groupInfo, AccountManager.m97946E().m97969F().getUid());
    }

    /* renamed from: C */
    public final void m38576C() {
        if (this.f33871R == null) {
            return;
        }
        ((InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154055A(this.f33871R.getCourseid(), this.f33871R.getClassid(), "").observe((LifecycleOwner) getContext(), new C10118h());
    }

    /* renamed from: D */
    public final void m38577D(final EMGroup groupInfo, int op2) {
        ContactPersonInfo contactPersonInfoM139874Q;
        ArrayList arrayList = new ArrayList(groupInfo.getAdminList());
        arrayList.addAll(groupInfo.getMembers());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                contactPersonInfoM139874Q = this.f33894p.m139874Q((String) it.next());
            } catch (Throwable th2) {
                th2.printStackTrace();
                contactPersonInfoM139874Q = null;
            }
            if (contactPersonInfoM139874Q != null) {
                arrayList2.add(contactPersonInfoM139874Q.getPic());
                if (arrayList2.size() != 4) {
                }
            }
        }
        try {
            C40496a.m164887c().mo31222a(new C10120j(C21883s.m87288v2(groupInfo.getGroupId(), this.f33855B.m33806G0(groupInfo), arrayList2, 0))).mo31204a((LifecycleOwner) this.f33877a, new C10119i());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: E */
    public final void m38578E(final boolean silent) {
        if (this.f33899u == null) {
            C6335d.m22919d().mo22935D("mGroupInfo == null)");
            return;
        }
        C6335d.m22919d().mo22935D("muteGroutChat...");
        C8768q1.m33733O0(this.f33877a).m33852U1(this.f33899u.getGroupId(), silent, new C10113c(silent));
    }

    /* renamed from: H */
    public final void m38581H() {
        Intent intent = new Intent(getContext(), (Class<?>) ChatRecordSearchActivity.class);
        EMGroup eMGroup = this.f33899u;
        intent.putExtra("conversationId", eMGroup != null ? eMGroup.getGroupId() : null);
        intent.putExtra("searchByMember", true);
        getContext().startActivity(intent);
    }

    /* renamed from: J */
    public void m38583J(final EMGroup groupInfo, int op2) {
        if (groupInfo == null) {
            return;
        }
        m38596z(groupInfo, op2);
    }

    /* renamed from: K */
    public final void m38584K() {
        CustomerDialog customerDialog = new CustomerDialog(this.f33877a);
        customerDialog.m24883z(C8207R.string.comment_clear_message).m24867L(C8207R.string.common_clear, new DialogInterfaceOnClickListenerC10124n()).m24862G(C8207R.string.cancel, null);
        customerDialog.show();
    }

    /* renamed from: L */
    public final void m38585L() {
        if (this.f33854A == null) {
            C6518a.m23606k(this.f33877a, "获取群二维码失败").m23623s();
            return;
        }
        boolean zM33757l1 = C8768q1.m33757l1(this.f33899u);
        DialogC10223k dialogC10223k = zM33757l1 ? new DialogC10223k(getContext()) : new DialogC10230n0(getContext());
        dialogC10223k.mo39058l(this.f33854A, new C10123m(zM33757l1));
        dialogC10223k.show();
    }

    /* renamed from: M */
    public final void m38586M() {
        CustomerDialog customerDialog = new CustomerDialog(this.f33877a);
        customerDialog.setCancelable(false);
        customerDialog.m24858C(C6759c.m24571b(C8207R.string.message_chat_talk)).m24867L(C8207R.string.comment_done, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.x
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f34850a.m38578E(false);
            }
        }).m24862G(C8207R.string.comment_cancle, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.y
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C6784m.m24769e(this.f34852a.f33902x, true);
            }
        }).show();
    }

    /* renamed from: N */
    public final void m38587N() {
        JSONObject jSONObject;
        String description = this.f33899u.getDescription();
        if (TextUtils.isEmpty(description)) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(description);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.f33902x.isChecked()) {
                m38588r(jSONObject);
                return;
            }
            jSONObject.put(NotificationCompat.GROUP_KEY_SILENT, 1);
            m38591u(this.f33899u.getGroupId(), jSONObject);
            EventBus.getDefault().post(new C32544d(this.f33899u.getGroupId(), this.f33902x.isChecked()));
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        if (buttonView == this.f33889k) {
            EMGroup eMGroup = this.f33899u;
            if (eMGroup != null) {
                C20714f.m81872K(eMGroup.getGroupId(), this.f33889k.isChecked(), true);
                return;
            }
            return;
        }
        if (buttonView == this.f33902x) {
            m38587N();
            return;
        }
        SwitchButton switchButton = this.f33888j;
        if (buttonView == switchButton) {
            if (switchButton.isChecked()) {
                m38577D(this.f33899u, 0);
            } else {
                this.f33886h.setVisibility(8);
                m38593w();
            }
        }
    }

    /* renamed from: s */
    public final void m38589s() {
        JSONObject jSONObject;
        if (C8717g0.m33287j1(this.f33899u) == this.f33888j.isChecked()) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f33853c0, "changeQRCodeStatus...");
        String description = this.f33899u.getDescription();
        if (TextUtils.isEmpty(description)) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(description);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (this.f33888j.isChecked()) {
                jSONObject.put("showQRCode", 1);
            } else {
                jSONObject.put("showQRCode", 0);
            }
            m38592v(this.f33899u.getGroupId(), jSONObject);
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    public void setChatCourseInfo(ChatCourseInfo chatCourseInfo) {
        this.f33871R = chatCourseInfo;
    }

    public void setEas(int eas) {
        this.f33876W = eas;
        setEasViewVisibility(eas == 1);
    }

    public void setGroupData(final EMGroup groupInfo) {
        if (groupInfo == null) {
            return;
        }
        m38596z(groupInfo, 1);
    }

    public void setGroupInfoHeaderListener(InterfaceC10126p groupInfoHeaderListener) {
        this.f33887i = groupInfoHeaderListener;
    }

    public void setIsNoDisturbing(String conversationId) {
        SwitchButton switchButton = this.f33889k;
        if (switchButton != null) {
            switchButton.setChecked(C20714f.m81890t(conversationId));
        }
    }

    public void setRlNoDisturbingVisibility(boolean visible) {
        C6784m.m24778n(this.f33900v, visible ? 0 : 8);
        C6784m.m24778n(this.f33874U, visible ? 0 : 8);
        C6784m.m24778n(this.f33875V, visible ? 0 : 8);
        this.f33881c.setClickable(visible);
    }

    /* renamed from: t */
    public final void m38590t() {
        EMConversation conversation;
        EMGroup eMGroup = this.f33899u;
        String groupId = eMGroup != null ? eMGroup.getGroupId() : null;
        if (!TextUtils.isEmpty(groupId) && (conversation = EMClient.getInstance().chatManager().getConversation(groupId)) != null) {
            C6335d.m22919d().m23008u().mo22909i(f33853c0, "deleteConversation clearChatRecord");
            if (this.f33899u != null) {
                EMMessage lastMessage = conversation.getLastMessage();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (lastMessage != null) {
                    jCurrentTimeMillis = lastMessage.getMsgTime();
                }
                C8717g0.m33263a0(getContext(), groupId);
                EMMessage eMMessageM38346a = C10041z.m38346a();
                eMMessageM38346a.setMsgTime(jCurrentTimeMillis);
                eMMessageM38346a.setFrom(AccountManager.m97946E().m97969F().getUid());
                eMMessageM38346a.setTo(groupId);
                C8717g0.m33237I0(eMMessageM38346a);
            } else {
                C8717g0.m33263a0(getContext(), groupId);
            }
        }
        C6518a.m23606k(getContext(), "聊天记录已清空").m23623s();
    }

    /* renamed from: x */
    public void m38594x() {
        ViewGroup viewGroup = this.f33897s;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: y */
    public void m38595y(Context context) {
        this.f33877a = context;
        this.f33855B = C8768q1.m33733O0(context);
        this.f33894p = C35189c.m139842N(this.f33877a);
        this.f33879b = LayoutInflater.from(context).inflate(C8207R.layout.view_conversation_group_header, (ViewGroup) null);
        addView(this.f33879b, new RelativeLayout.LayoutParams(-1, -2));
        m38574A(this.f33879b);
        this.f33901w = AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: z */
    public final void m38596z(final EMGroup groupInfo, int op2) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (groupInfo == null) {
            return;
        }
        this.f33904z.setVisibility(0);
        this.f33891m.setVisibility(0);
        this.f33857D.setVisibility(0);
        this.f33889k.setVisibility(0);
        this.f33899u = groupInfo;
        this.f33903y.setVisibility(8);
        ViewGroup viewGroup3 = this.f33862I;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        if (this.f33899u.getOwner().equals(this.f33901w) || C8717g0.m33261Z0(this.f33899u, this.f33901w)) {
            ViewGroup viewGroup4 = this.f33862I;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(0);
            }
            if (C8768q1.m33771r1(groupInfo)) {
                this.f33882d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                C6335d.m22919d().m23008u().mo22909i(f33853c0, "小组群聊不可以改名");
            } else {
                this.f33882d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getResources().getDrawable(C8207R.drawable.ic_right_arrow), (Drawable) null);
                this.f33882d.setCompoundDrawablePadding((int) C6514d.m23592a(this.f33877a, 6.0f));
                this.f33881c.setOnClickListener(new ViewOnClickListenerC10117g(groupInfo));
            }
        } else {
            this.f33882d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        boolean zM33757l1 = C8768q1.m33757l1(groupInfo);
        this.f33870Q = zM33757l1;
        if (zM33757l1) {
            this.f33868O.setText(getContext().getString(C8207R.string.clazz_name));
            this.f33869P.setText(getContext().getString(C8207R.string.class_qr_code));
            this.f33858E.setText(getContext().getString(C8207R.string.class_activities));
            this.f33863J.setText(getContext().getString(C8207R.string.course_clazz_manage));
            if (m38575B(groupInfo)) {
                this.f33858E.setVisibility(8);
            }
        }
        try {
            if (!this.f33870Q || this.f33871R == null) {
                this.f33882d.setText(C8717g0.m33260Y0(groupInfo) ? "未命名" : groupInfo.getGroupName());
            } else {
                this.f33882d.setText(C8717g0.m33260Y0(groupInfo) ? this.f33871R.getCoursename() : groupInfo.getGroupName());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f33889k.setChecked(C20714f.m81890t(groupInfo.getGroupId()));
        if (ConversationFolderManager.m32731F(this.f33877a).m32781q(groupInfo.getGroupId(), 1002)) {
            this.f33889k.setClickable(false);
        }
        boolean zM33775t1 = C8768q1.m33775t1(groupInfo);
        if (!zM33775t1 && (!this.f33870Q || groupInfo.getOwner().equals(this.f33901w) || C8717g0.m33261Z0(groupInfo, this.f33901w))) {
            setAddMemberViewVisibility(true);
        }
        if (this.f33870Q && ((groupInfo.getOwner().equals(this.f33901w) || C8717g0.m33261Z0(groupInfo, this.f33901w)) && (viewGroup2 = this.f33895q) != null)) {
            viewGroup2.setVisibility(0);
        }
        if (C8768q1.m33785x1(groupInfo) && groupInfo.getOwner().equals(this.f33901w) && (viewGroup = this.f33897s) != null) {
            viewGroup.setVisibility(0);
        }
        if (zM33775t1) {
            this.f33885g.setVisibility(8);
        } else if (groupInfo.getOwner().equals(this.f33901w) || C8717g0.m33261Z0(groupInfo, this.f33901w)) {
            this.f33888j.setOnCheckedChangeListener(this);
            this.f33888j.setVisibility(0);
            if (C8717g0.m33287j1(groupInfo)) {
                if (this.f33870Q) {
                    this.f33888j.setVisibility(8);
                    this.f33872S.setVisibility(0);
                    m38576C();
                } else {
                    m38577D(groupInfo, op2);
                }
            }
        } else {
            this.f33888j.setVisibility(8);
            if (!C8717g0.m33287j1(groupInfo) || this.f33870Q) {
                this.f33885g.setVisibility(8);
            } else {
                m38577D(groupInfo, op2);
                setQRCodeViewVisibility(true);
            }
        }
        this.f33902x.setOnCheckedChangeListener(this);
    }

    private void setEasViewVisibility(boolean show) {
        setAddMemberViewVisibility(show);
        setQRCodeViewVisibility(show);
    }

    /* renamed from: F */
    public final void m38579F(boolean silent) {
        C6335d.m22919d().mo22935D("onMuteSBChange = " + silent);
        if (silent) {
            m38578E(true);
        } else {
            m38586M();
        }
    }

    /* renamed from: G */
    public final CourseQrCode m38580G(String rawData) {
        if (C26117w.m106865q(rawData)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            return (CourseQrCode) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), CourseQrCode.class);
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: I */
    public final void m38582I(final String groupId, int silent) {
        C6335d.m22919d().m23008u().mo22909i("CMD_SILENT_TALK", "sendCmdMessage..." + groupId + ";slient =" + silent);
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28096d));
        eMMessageCreateSendMessage.setTo(groupId);
        eMMessageCreateSendMessage.setAttribute(NotificationCompat.GROUP_KEY_SILENT, silent);
        this.f33865L.postDelayed(new RunnableC10116f(eMMessageCreateSendMessage), 100L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick(300L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11 == this.f33890l) {
            m38584K();
        } else if (v11 == this.f33904z) {
            InterfaceC10126p interfaceC10126p = this.f33887i;
            if (interfaceC10126p != null) {
                interfaceC10126p.mo35886s();
            }
        } else if (v11 == this.f33886h) {
            m38585L();
        } else if (v11 == this.f33856C) {
            InterfaceC10126p interfaceC10126p2 = this.f33887i;
            if (interfaceC10126p2 != null) {
                interfaceC10126p2.mo35873h();
            }
        } else if (v11 == this.f33857D) {
            Intent intent = new Intent(this.f33877a, (Class<?>) WebAppViewerActivity.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m87228r2(this.f33899u.getGroupId(), 3));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setTitle("活动历史");
            intent.putExtra("webViewerParams", webViewerParams);
            this.f33877a.startActivity(intent);
        } else {
            SwitchButton switchButton = this.f33888j;
            if (v11 == switchButton) {
                onCheckedChanged(switchButton, switchButton.isChecked());
            } else if (v11 == this.f33859F) {
                m38581H();
            } else if (v11 == this.f33858E) {
                InterfaceC10126p interfaceC10126p3 = this.f33887i;
                if (interfaceC10126p3 != null) {
                    interfaceC10126p3.mo35879n1();
                }
            } else if (v11 == this.f33863J) {
                InterfaceC10126p interfaceC10126p4 = this.f33887i;
                if (interfaceC10126p4 != null) {
                    interfaceC10126p4.mo35858I();
                }
            } else if (v11 == this.f33896r) {
                InterfaceC10126p interfaceC10126p5 = this.f33887i;
                if (interfaceC10126p5 != null) {
                    interfaceC10126p5.mo35856B4();
                }
            } else if (v11 == this.f33898t) {
                InterfaceC10126p interfaceC10126p6 = this.f33887i;
                if (interfaceC10126p6 != null) {
                    interfaceC10126p6.mo35855A4();
                }
            } else if (v11 == this.f33867N) {
                InterfaceC10126p interfaceC10126p7 = this.f33887i;
                if (interfaceC10126p7 != null) {
                    interfaceC10126p7.mo35860L();
                }
            } else if (v11 == this.f33883e) {
                if (!this.f33878a0) {
                    C6518a.m23606k(getContext(), getContext().getString(C8207R.string.pcenter_wechat_group_toast_public_loading)).m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else {
                    InterfaceC10126p interfaceC10126p8 = this.f33887i;
                    if (interfaceC10126p8 != null) {
                        interfaceC10126p8.mo35878m1(this.f33880b0);
                    }
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: u */
    public final void m38591u(final String groupId, final JSONObject detail) {
        C6335d.m22919d().m23008u().mo22909i(f33853c0, "editGroupDetail...");
        this.f33855B.m33891l0(groupId, detail, new C10115e(groupId));
    }

    /* renamed from: v */
    public final void m38592v(final String groupId, final JSONObject detail) {
        C6335d.m22919d().m23008u().mo22909i(f33853c0, "editQRCode...");
        this.f33855B.m33891l0(groupId, detail, new C10114d());
    }

    /* renamed from: w */
    public final void m38593w() {
        C6335d.m22919d().m23008u().mo22909i(f33853c0, "expireGroupIncode...");
        if (this.f33854A == null) {
            return;
        }
        C40496a.m164887c().mo31222a(new C10122l(C21883s.m87244s3(this.f33899u.getGroupId(), this.f33854A.getInviteCode(), 1000L))).mo31204a((LifecycleOwner) this.f33877a, new C10121k());
    }

    public ConversationGroupHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f33864K = false;
        this.f33865L = new Handler();
        this.f33876W = 1;
        this.f33878a0 = false;
        m38595y(context);
    }

    public ConversationGroupHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f33864K = false;
        this.f33865L = new Handler();
        this.f33876W = 1;
        this.f33878a0 = false;
        m38595y(context);
    }
}
