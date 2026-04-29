package com.chaoxing.mobile.chat.p217ui;

import af.C0134a;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.bean.CustomerServiceInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.chat.util.C10009d;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26104j;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.InterfaceC0113c;
import p1063wv.C41243d;
import p514df.C32544d;
import p514df.C32571q0;
import p693js.C35189c;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import ye.C41630b;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseClassManagerActivity extends BaseActivity2 implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {

    /* renamed from: t */
    public static final String f31944t = "CourseClassManagerActivity";

    /* renamed from: u */
    public static final int f31945u = 25;

    /* renamed from: v */
    public static final String f31946v = "key_transfer_group_group_name";

    /* renamed from: w */
    public static final String f31947w = "key_transfer_group_form_course";

    /* renamed from: c */
    public ViewGroup f31948c;

    /* renamed from: d */
    public EMGroup f31949d;

    /* renamed from: e */
    public String f31950e;

    /* renamed from: f */
    public View f31951f;

    /* renamed from: g */
    public SwitchButton f31952g;

    /* renamed from: h */
    public View f31953h;

    /* renamed from: i */
    public SwitchButton f31954i;

    /* renamed from: j */
    public ViewGroup f31955j;

    /* renamed from: k */
    public ImageView f31956k;

    /* renamed from: l */
    public Button f31957l;

    /* renamed from: m */
    public TextView f31958m;

    /* renamed from: n */
    public TextView f31959n;

    /* renamed from: o */
    public TextView f31960o;

    /* renamed from: p */
    public CustomerServiceInfo f31961p;

    /* renamed from: q */
    public ChatCourseInfo f31962q;

    /* renamed from: r */
    public List<CustomerServiceInfo> f31963r;

    /* renamed from: s */
    public Handler f31964s = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseClassManagerActivity$a */
    public class DialogInterfaceOnClickListenerC9565a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9565a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C6784m.m24769e(CourseClassManagerActivity.this.f31954i, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseClassManagerActivity$b */
    public class DialogInterfaceOnClickListenerC9566b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9566b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseClassManagerActivity.this.m36918z5(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseClassManagerActivity$c */
    public class C9567c extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ boolean f31967a;

        public C9567c(final boolean val$isChecked) {
            this.f31967a = val$isChecked;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (((Boolean) obj).booleanValue()) {
                EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
                eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
                eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28066C));
                eMMessageCreateSendMessage.setTo(CourseClassManagerActivity.this.f31949d.getGroupId());
                eMMessageCreateSendMessage.setAttribute(NoticeSettingsActivity.f70937C0, this.f31967a ? 1 : 0);
                EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
                EMMessage eMMessageCreateSendMessage2 = EMMessage.createSendMessage(EMMessage.Type.TXT);
                EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
                ChatMessageTip chatMessageTip = new ChatMessageTip();
                chatMessageTip.setMsg(this.f31967a ? CourseClassManagerActivity.this.getString(C8207R.string.message_enabled_displaying_read_status) : CourseClassManagerActivity.this.getString(C8207R.string.message_disabled_displaying_read_status));
                eMMessageCreateSendMessage2.setAttribute(C8560b.f28090a, C41243d.m166798a().m107913D(chatMessageTip));
                eMMessageCreateSendMessage2.addBody(eMTextMessageBody);
                eMMessageCreateSendMessage2.setFrom(eMMessageCreateSendMessage.getFrom());
                eMMessageCreateSendMessage2.setTo(eMMessageCreateSendMessage.getTo());
                eMMessageCreateSendMessage2.setChatType(eMMessageCreateSendMessage.getChatType());
                eMMessageCreateSendMessage2.setMsgTime(eMMessageCreateSendMessage.getMsgTime());
                ChatRecordManager.m32581O0(CourseClassManagerActivity.this.f31949d.getGroupId(), chatMessageTip);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseClassManagerActivity$d */
    public class C9568d implements InterfaceC40499d<CustomerServiceInfo> {
        public C9568d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(CustomerServiceInfo customerServiceInfo) {
            if (customerServiceInfo != null) {
                C6784m.m24778n(CourseClassManagerActivity.this.f31956k, 0);
                C6784m.m24777m(CourseClassManagerActivity.this.f31959n, customerServiceInfo.getRobotNickname());
                CourseClassManagerActivity.this.f31961p = customerServiceInfo;
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseClassManagerActivity$e */
    public class C9569e implements Observer<C32518b<DataModel>> {
        public C9569e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel dataModel = apiResponse.f125855c;
                    if (dataModel != null) {
                        if (dataModel.getResult() == 1) {
                            C6518a.m23606k(CourseClassManagerActivity.this, apiResponse.f125855c.getMsg()).m23623s();
                            return;
                        } else {
                            C6518a.m23606k(CourseClassManagerActivity.this, apiResponse.f125855c.getErrorMsg()).m23623s();
                            return;
                        }
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseClassManagerActivity$f */
    public class C9570f implements InterfaceC22118e {
        public C9570f() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseClassManagerActivity.this.m36924J5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseClassManagerActivity$g */
    public class C9571g extends AbstractC22114a<DataModel> {
        public C9571g(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public DataModel mo25639c(String json) throws IOException {
            try {
                return (DataModel) C41243d.m166798a().m107935r(json, DataModel.class);
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseClassManagerActivity$h */
    public class DialogInterfaceOnClickListenerC9572h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9572h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseClassManagerActivity.this.f31954i.setChecked(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseClassManagerActivity$i */
    public class DialogInterfaceOnClickListenerC9573i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f31974a;

        public DialogInterfaceOnClickListenerC9573i(final JSONObject val$joObject) {
            this.f31974a = val$joObject;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            try {
                this.f31974a.put(NotificationCompat.GROUP_KEY_SILENT, 0);
                CourseClassManagerActivity courseClassManagerActivity = CourseClassManagerActivity.this;
                courseClassManagerActivity.m36928u5(courseClassManagerActivity.f31949d.getGroupId(), this.f31974a);
                EventBus.getDefault().post(new C32544d(CourseClassManagerActivity.this.f31949d.getGroupId(), CourseClassManagerActivity.this.f31954i.isChecked()));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseClassManagerActivity$j */
    public class C9574j extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ String f31976a;

        public C9574j(final String val$groupId) {
            this.f31976a = val$groupId;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (((Boolean) obj).booleanValue()) {
                CourseClassManagerActivity courseClassManagerActivity = CourseClassManagerActivity.this;
                courseClassManagerActivity.m36920E5(this.f31976a, courseClassManagerActivity.f31954i.isChecked() ? 1 : 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseClassManagerActivity$k */
    public class RunnableC9575k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$cmdMsg;

        public RunnableC9575k(final EMMessage val$cmdMsg) {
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
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseClassManagerActivity$l */
    public class C9576l implements InterfaceC0113c {

        /* renamed from: a */
        public final /* synthetic */ boolean f31978a;

        public C9576l(final boolean val$silent) {
            this.f31978a = val$silent;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().mo22935D("muteGroutChat onFailed msg = " + msg);
            C6784m.m24769e(CourseClassManagerActivity.this.f31954i, this.f31978a ^ true);
            C6518a.m23606k(CourseClassManagerActivity.this, msg).m23623s();
        }

        @Override // p010a9.InterfaceC0113c
        public void onSuccess(Object data) {
            C6335d.m22919d().mo22935D("muteGroutChat onSuccess data = " + data);
            if (data instanceof Boolean) {
                if (((Boolean) data).booleanValue()) {
                    EventBus.getDefault().post(new C32544d(CourseClassManagerActivity.this.f31949d.getGroupId(), this.f31978a));
                } else {
                    C6784m.m24769e(CourseClassManagerActivity.this.f31954i, true ^ this.f31978a);
                }
            }
        }
    }

    /* renamed from: H5 */
    private void m36905H5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.setCancelable(false);
        customerDialog.m24858C(C6759c.m24571b(C8207R.string.message_chat_talk)).m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC9566b()).m24862G(C8207R.string.comment_cancle, new DialogInterfaceOnClickListenerC9565a()).show();
    }

    private void initData() {
        this.f31958m.setText(C8207R.string.course_clazz_manage);
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f31957l = button;
        button.setVisibility(0);
        this.f31957l.setOnClickListener(this);
        this.f31958m = (TextView) findViewById(C8207R.id.tvTitle);
        this.f31951f = findViewById(C8207R.id.receive_message_read_status);
        SwitchButton switchButton = (SwitchButton) findViewById(C8207R.id.sb_receive_message_read_status);
        this.f31952g = switchButton;
        switchButton.setOnCheckedChangeListener(this);
        this.f31953h = findViewById(C8207R.id.rlSilent);
        this.f31954i = (SwitchButton) findViewById(C8207R.id.cbSilent);
        TextView textView = (TextView) findViewById(C8207R.id.tvMemberCheck);
        this.f31960o = textView;
        textView.setOnClickListener(this);
        this.f31955j = (ViewGroup) findViewById(C8207R.id.llCustomerService);
        this.f31948c = (ViewGroup) findViewById(C8207R.id.llTransferGroup);
        this.f31959n = (TextView) findViewById(C8207R.id.tvCustomerService);
        this.f31956k = (ImageView) findViewById(C8207R.id.ivCustomerService);
        this.f31955j.setOnClickListener(this);
        EventBus.getDefault().register(this);
        if (m36932y5()) {
            this.f31953h.setVisibility(0);
            this.f31960o.setVisibility(0);
            if (C8717g0.m33290k1(this.f31949d)) {
                this.f31954i.setChecked(true);
            }
            this.f31954i.setOnCheckedChangeListener(this);
            if (m36927t5()) {
                this.f31951f.setVisibility(8);
            } else {
                this.f31951f.setVisibility(0);
                m36921F5(C8717g0.m33229C0(this.f31949d) == 1);
            }
        } else {
            this.f31953h.setVisibility(8);
            this.f31951f.setVisibility(8);
            this.f31960o.setVisibility(8);
        }
        C6784m.m24779o(this.f31948c, false);
        if (this.f31949d != null) {
            boolean zEquals = TextUtils.equals(this.f31949d.getOwner(), AccountManager.m97946E().m97969F().getUid());
            boolean zM33775t1 = C8768q1.m33775t1(this.f31949d);
            if (!zEquals || zM33775t1 || this.f31949d.getAdminList() == null || this.f31949d.getAdminList().size() <= 0) {
                return;
            }
            C6784m.m24779o(this.f31948c, true);
            this.f31948c.setOnClickListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m36918z5(final boolean silent) {
        if (this.f31949d == null) {
            C6335d.m22919d().mo22935D("mGroupInfo == null)");
            return;
        }
        C6335d.m22919d().mo22935D("muteGroutChat...");
        C8768q1.m33733O0(this).m33852U1(this.f31949d.getGroupId(), silent, new C9576l(silent));
    }

    /* renamed from: F5 */
    public final void m36921F5(boolean checked) {
        this.f31952g.setOnCheckedChangeListener(null);
        this.f31952g.setChecked(checked);
        this.f31952g.setOnCheckedChangeListener(this);
    }

    /* renamed from: G5 */
    public final void m36922G5(boolean z11) {
        JSONObject jSONObject;
        EMGroup eMGroup = this.f31949d;
        if (eMGroup == null) {
            return;
        }
        String description = eMGroup.getDescription();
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
            jSONObject.put(NoticeSettingsActivity.f70937C0, z11 ? 1 : 0);
            C8768q1.m33733O0(this).m33891l0(this.f31949d.getGroupId(), jSONObject, new C9567c(z11));
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0058 -> B:23:0x005b). Please report as a decompilation issue!!! */
    /* renamed from: I5 */
    public final void m36923I5() {
        JSONObject jSONObject;
        EMGroup eMGroup = this.f31949d;
        if (eMGroup == null) {
            return;
        }
        String description = eMGroup.getDescription();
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
            if (this.f31954i.isChecked()) {
                jSONObject.put(NotificationCompat.GROUP_KEY_SILENT, 1);
                m36928u5(this.f31949d.getGroupId(), jSONObject);
                EventBus.getDefault().post(new C32544d(this.f31949d.getGroupId(), this.f31954i.isChecked()));
            } else {
                m36926s5(jSONObject);
            }
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: K5 */
    public final void m36925K5() {
        if (this.f31949d == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f31944t, "transferGroup...");
        Intent intent = new Intent(this, (Class<?>) SelectNewOwnerActivity.class);
        intent.putExtra("imGroupName", this.f31949d.getGroupId());
        intent.putExtra(f31946v, this.f31949d.getGroupName());
        intent.putExtra(f31947w, true);
        startActivityForResult(intent, 25);
    }

    /* renamed from: s5 */
    public final void m36926s5(final JSONObject joObject) {
        if (this.f31949d == null) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.setCancelable(false);
        customerDialog.m24858C(C6759c.m24571b(C8207R.string.message_chat_talk)).m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC9573i(joObject)).m24862G(C8207R.string.comment_cancle, new DialogInterfaceOnClickListenerC9572h()).show();
    }

    /* renamed from: t5 */
    public final boolean m36927t5() {
        C0134a c0134aM38195g;
        if (this.f31949d == null || (c0134aM38195g = C10009d.m38194h().m38195g(this.f31949d.getGroupId())) == null) {
            return false;
        }
        return c0134aM38195g.m653k();
    }

    /* renamed from: w5 */
    public final void m36930w5() {
        EMGroup eMGroup = this.f31949d;
        if (eMGroup == null || !eMGroup.getOwner().equals(AccountManager.m97946E().m97969F().getUid())) {
            C6335d.m22919d().mo22935D("not sup CustomerService");
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ((InterfaceC41629a) C32535s.m132429a().m135168c(C40267b.f146613c).m160426g(InterfaceC41629a.class)).m168595w(puid, C41630b.f151111a, C26104j.m106656b(C41630b.f151112b + puid)).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.s2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseClassManagerActivity.m36908c5(this.f33300a, (C32518b) obj);
            }
        });
    }

    /* renamed from: y5 */
    public final boolean m36932y5() {
        ChatCourseInfo chatCourseInfo = this.f31962q;
        if (chatCourseInfo != null) {
            return chatCourseInfo.isTeacher() || C8717g0.m33261Z0(this.f31949d, AccountManager.m97946E().m97969F().getUid());
        }
        return false;
    }

    /* renamed from: A5 */
    private void m36904A5(boolean silent) {
        C6335d.m22919d().mo22935D("onMuteSBChange = " + silent);
        if (silent) {
            m36918z5(true);
        } else {
            m36905H5();
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m36906a5(CourseClassManagerActivity courseClassManagerActivity, List list) {
        String strM33318y0;
        courseClassManagerActivity.getClass();
        String strM33225A0 = C8717g0.m33225A0(list);
        String str = courseClassManagerActivity.f31950e;
        CustomerServiceInfo customerServiceInfo = courseClassManagerActivity.f31961p;
        String strM33318y02 = "";
        if (customerServiceInfo == null) {
            strM33318y0 = "";
        } else {
            strM33318y0 = C8717g0.m33318y0(customerServiceInfo.getRobotUid());
        }
        CustomerServiceInfo customerServiceInfo2 = courseClassManagerActivity.f31961p;
        if (customerServiceInfo2 != null) {
            strM33318y02 = C8717g0.m33318y0(customerServiceInfo2.getRobotName());
        }
        C8717g0.m33234G1(courseClassManagerActivity, str, strM33318y0, strM33318y02, strM33225A0);
    }

    /* renamed from: b5 */
    public static /* synthetic */ CustomerServiceInfo m36907b5(CourseClassManagerActivity courseClassManagerActivity, List list, List list2) {
        ContactPersonInfo contactPersonInfoM139873P;
        courseClassManagerActivity.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    CustomerServiceInfo customerServiceInfo = (CustomerServiceInfo) it2.next();
                    if (customerServiceInfo != null && (contactPersonInfoM139873P = C35189c.m139842N(courseClassManagerActivity).m139873P(customerServiceInfo.getRobotUid())) != null && !TextUtils.isEmpty(contactPersonInfoM139873P.getUid())) {
                        String uid = contactPersonInfoM139873P.getUid();
                        C6335d.m22919d().mo22935D("contactPerson puid = " + contactPersonInfoM139873P.getPuid() + " ; uid = " + contactPersonInfoM139873P.getUid());
                        if (TextUtils.equals(str, uid)) {
                            C6335d.m22919d().mo22935D("mCustomerServiceUid = " + courseClassManagerActivity.f31961p);
                            return customerServiceInfo;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c5 */
    public static /* synthetic */ void m36908c5(CourseClassManagerActivity courseClassManagerActivity, C32518b c32518b) {
        T t11;
        courseClassManagerActivity.getClass();
        C6335d.m22919d().mo22935D("onChanged");
        if (c32518b != null && (t11 = c32518b.f125855c) != 0 && ((TData) t11).getData() != null) {
            List<CustomerServiceInfo> list = (List) ((TData) c32518b.f125855c).getData();
            courseClassManagerActivity.f31963r = list;
            if (list.size() > 0) {
                C6784m.m24778n(courseClassManagerActivity.f31955j, 0);
                courseClassManagerActivity.m36929v5(courseClassManagerActivity.f31949d, list);
            } else {
                C6784m.m24778n(courseClassManagerActivity.f31955j, 8);
            }
        }
    }

    /* renamed from: C5 */
    public final void m36919C5() {
        C6335d.m22919d().mo22935D("openCustomerService...");
        C8717g0.m33283i0(this.f31949d, this.f31963r).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.u2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseClassManagerActivity.m36906a5(this.f33341a, (List) obj);
            }
        });
    }

    /* renamed from: E5 */
    public final void m36920E5(final String groupId, int silent) {
        C6335d.m22919d().m23008u().mo22909i("CMD_SILENT_TALK", groupId + "sendCmdMessage2=CMD_SILENT_TALK=" + silent);
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28096d));
        eMMessageCreateSendMessage.setTo(groupId);
        eMMessageCreateSendMessage.setAttribute(NotificationCompat.GROUP_KEY_SILENT, silent);
        this.f31964s.postDelayed(new RunnableC9575k(eMMessageCreateSendMessage), 100L);
    }

    /* renamed from: J5 */
    public final void m36924J5() {
        C6335d.m22919d().mo22935D("syncClassMember");
        if (this.f31962q == null) {
            C6335d.m22919d().mo22954v("courseInfo == null");
            return;
        }
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) new C33346i().m135176k(new C9571g(this, new C9570f())).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class);
        ChatCourseInfo chatCourseInfo = this.f31962q;
        interfaceC37478d.m154094N(chatCourseInfo.courseid, chatCourseInfo.getClassid()).observe(this, new C9569e());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        C6335d.m22919d().m23008u().mo22909i(f31944t, "onActivityResult...");
        if (requestCode == 25 && resultCode == -1) {
            setResult(-1);
            finish();
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        C6335d.m22919d().mo22935D("onCheckedChanged = " + isChecked);
        if (buttonView == this.f31952g) {
            if (C8717g0.m33289k0(this.f31949d) > 200) {
                C8717g0.m33238I1(f31944t, this.f31949d);
                C6518a.m23606k(this, "群成员超过200人，无法使用该功能").m23623s();
                m36921F5(false);
                return;
            }
            m36922G5(isChecked);
            return;
        }
        if (buttonView == this.f31954i) {
            m36923I5();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f31955j) {
            m36919C5();
        } else if (v11 == this.f31948c) {
            m36925K5();
        } else if (v11 == this.f31957l) {
            finish();
        } else if (v11 == this.f31960o) {
            m36924J5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_class_manager);
        m36931x5();
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        m36930w5();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUpdateMemberJoinedToGroupEvent(C32571q0 event) {
        EMGroup eMGroup;
        C6335d.m22919d().mo22935D("onUpdateMemberJoinedToGroupEvent..=");
        if (event != null && (eMGroup = this.f31949d) != null && TextUtils.equals(eMGroup.getGroupId(), event.m132471a())) {
            m36930w5();
        }
    }

    /* renamed from: u5 */
    public final void m36928u5(final String groupId, final JSONObject detail) {
        C8768q1.m33733O0(this).m33891l0(groupId, detail, new C9574j(groupId));
    }

    /* renamed from: v5 */
    public final void m36929v5(EMGroup emGroup, final List<CustomerServiceInfo> data) {
        C6335d.m22919d().mo22935D("getCurrentCustomerService");
        if (emGroup != null && data != null) {
            final List<String> members = emGroup.getMembers();
            C6784m.m24778n(this.f31956k, 8);
            C6784m.m24777m(this.f31959n, "");
            this.f31961p = null;
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.ui.t2
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return CourseClassManagerActivity.m36907b5(this.f33333a, members, data);
                }
            }).mo31205b(new C9568d());
        }
    }

    /* renamed from: x5 */
    public final void m36931x5() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f31950e = intent.getStringExtra(ChatTableChatsProperty.CHAT_ID);
            this.f31962q = (ChatCourseInfo) intent.getParcelableExtra("courseInfo");
            if (!TextUtils.isEmpty(this.f31950e)) {
                this.f31949d = C8717g0.m33298n0(this.f31950e);
            }
        }
    }
}
