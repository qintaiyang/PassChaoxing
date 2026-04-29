package com.chaoxing.mobile.chat.p217ui;

import af.C0134a;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.bean.CustomerServiceInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.chat.util.C10009d;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26119y;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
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
import p723ks.C37259d;
import p963tb.C40267b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import ye.C41630b;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationGroupManageFragment extends BaseFragment implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: E */
    public static final String f31078E = "ConversationGroupManageFragment";

    /* renamed from: F */
    public static final int f31079F = 65459;

    /* renamed from: G */
    public static final int f31080G = 25;

    /* renamed from: A */
    public CustomerServiceInfo f31081A;

    /* renamed from: C */
    public int f31083C;

    /* renamed from: D */
    public List<CustomerServiceInfo> f31084D;

    /* renamed from: e */
    public TitleBarView f31085e;

    /* renamed from: f */
    public SwitchButton f31086f;

    /* renamed from: g */
    public View f31087g;

    /* renamed from: h */
    public View f31088h;

    /* renamed from: i */
    public SwitchButton f31089i;

    /* renamed from: j */
    public ViewGroup f31090j;

    /* renamed from: k */
    public SwitchButton f31091k;

    /* renamed from: l */
    public TextView f31092l;

    /* renamed from: m */
    public ViewGroup f31093m;

    /* renamed from: n */
    public TextView f31094n;

    /* renamed from: o */
    public View f31095o;

    /* renamed from: p */
    public ViewGroup f31096p;

    /* renamed from: q */
    public ViewGroup f31097q;

    /* renamed from: r */
    public SwitchButton f31098r;

    /* renamed from: s */
    public String f31099s;

    /* renamed from: t */
    public EMGroup f31100t;

    /* renamed from: u */
    public LoaderManager f31101u;

    /* renamed from: x */
    public ViewGroup f31104x;

    /* renamed from: y */
    public ImageView f31105y;

    /* renamed from: z */
    public TextView f31106z;

    /* renamed from: v */
    public Handler f31102v = new Handler();

    /* renamed from: w */
    public boolean f31103w = false;

    /* renamed from: B */
    public int f31082B = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$a */
    public class DialogInterfaceOnClickListenerC9257a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f31107a;

        public DialogInterfaceOnClickListenerC9257a(final JSONObject val$joObject) {
            this.f31107a = val$joObject;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            try {
                this.f31107a.put(NotificationCompat.GROUP_KEY_SILENT, 0);
                ConversationGroupManageFragment conversationGroupManageFragment = ConversationGroupManageFragment.this;
                conversationGroupManageFragment.m35952G9(conversationGroupManageFragment.f31100t.getGroupId(), this.f31107a);
                EventBus.getDefault().post(new C32544d(ConversationGroupManageFragment.this.f31100t.getGroupId(), ConversationGroupManageFragment.this.f31089i.isChecked()));
                ConversationGroupManageFragment.this.f31103w = true;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$b */
    public class C9258b extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ String f31109a;

        public C9258b(final String val$groupId) {
            this.f31109a = val$groupId;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (((Boolean) obj).booleanValue()) {
                ConversationGroupManageFragment conversationGroupManageFragment = ConversationGroupManageFragment.this;
                conversationGroupManageFragment.m35928P9(this.f31109a, conversationGroupManageFragment.f31089i.isChecked() ? 1 : 0);
            } else {
                if (C26119y.m106919e0(ConversationGroupManageFragment.this.getContext())) {
                    return;
                }
                ConversationGroupManageFragment.this.f31089i.setChecked(true ^ ConversationGroupManageFragment.this.f31089i.isChecked());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$c */
    public class RunnableC9259c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$cmdMsg;

        public RunnableC9259c(final EMMessage val$cmdMsg) {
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
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$d */
    public class C9260d implements InterfaceC0113c {

        /* renamed from: a */
        public final /* synthetic */ boolean f31111a;

        public C9260d(final boolean val$silent) {
            this.f31111a = val$silent;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().m23008u().mo22909i(ConversationGroupManageFragment.f31078E, "muteGroutChat onFailed msg = " + msg);
            C6784m.m24769e(ConversationGroupManageFragment.this.f31089i, this.f31111a ^ true);
            C6518a.m23606k(ConversationGroupManageFragment.this.getContext(), msg).m23623s();
        }

        @Override // p010a9.InterfaceC0113c
        public void onSuccess(Object data) {
            C6335d.m22919d().m23008u().mo22909i(ConversationGroupManageFragment.f31078E, "muteGroutChat onSuccess data = " + data);
            if (data instanceof Boolean) {
                if (((Boolean) data).booleanValue()) {
                    EventBus.getDefault().post(new C32544d(ConversationGroupManageFragment.this.f31100t.getGroupId(), this.f31111a));
                } else {
                    C6784m.m24769e(ConversationGroupManageFragment.this.f31089i, true ^ this.f31111a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$e */
    public class C9261e extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ boolean f31113a;

        public C9261e(final boolean val$isChecked) {
            this.f31113a = val$isChecked;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (((Boolean) obj).booleanValue()) {
                EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
                eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
                eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28066C));
                eMMessageCreateSendMessage.setTo(ConversationGroupManageFragment.this.f31100t.getGroupId());
                eMMessageCreateSendMessage.setAttribute(NoticeSettingsActivity.f70937C0, this.f31113a ? 1 : 0);
                EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
                EMMessage eMMessageCreateSendMessage2 = EMMessage.createSendMessage(EMMessage.Type.TXT);
                EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
                ChatMessageTip chatMessageTip = new ChatMessageTip();
                chatMessageTip.setMsg(this.f31113a ? ConversationGroupManageFragment.this.getString(C8207R.string.message_enabled_displaying_read_status) : ConversationGroupManageFragment.this.getString(C8207R.string.message_disabled_displaying_read_status));
                eMMessageCreateSendMessage2.setAttribute(C8560b.f28090a, C41243d.m166798a().m107913D(chatMessageTip));
                eMMessageCreateSendMessage2.addBody(eMTextMessageBody);
                eMMessageCreateSendMessage2.setFrom(eMMessageCreateSendMessage.getFrom());
                eMMessageCreateSendMessage2.setTo(eMMessageCreateSendMessage.getTo());
                eMMessageCreateSendMessage2.setChatType(eMMessageCreateSendMessage.getChatType());
                eMMessageCreateSendMessage2.setMsgTime(eMMessageCreateSendMessage.getMsgTime());
                ChatRecordManager.m32581O0(ConversationGroupManageFragment.this.f31100t.getGroupId(), chatMessageTip);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$f */
    public class ViewOnTouchListenerC9262f implements View.OnTouchListener {
        public ViewOnTouchListenerC9262f() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                ConversationGroupManageFragment.this.m35932Y9();
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$g */
    public class C9263g implements Observer<C32518b<String>> {
        public C9263g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (!response.m132375f()) {
                if (response.m132376g()) {
                    ConversationGroupManageFragment.this.f31095o.setVisibility(8);
                    String str = response.f125855c;
                    if (TextUtils.isEmpty(str)) {
                        C6518a.m23606k(ConversationGroupManageFragment.this.getActivity(), "查询失败").m23623s();
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        boolean z11 = true;
                        if (jSONObject.optInt("result") == 1) {
                            int iOptInt = jSONObject.optInt("switch");
                            ConversationGroupManageFragment conversationGroupManageFragment = ConversationGroupManageFragment.this;
                            if (iOptInt != 1) {
                                z11 = false;
                            }
                            conversationGroupManageFragment.m35956Q9(z11);
                            return;
                        }
                        return;
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                if (response.m132373d()) {
                    ConversationGroupManageFragment.this.f31095o.setVisibility(8);
                    C6518a.m23606k(ConversationGroupManageFragment.this.getActivity(), "查询失败").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$h */
    public class C9264h implements InterfaceC40499d<CustomerServiceInfo> {
        public C9264h() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(CustomerServiceInfo customerServiceInfo) {
            if (customerServiceInfo != null) {
                C6784m.m24778n(ConversationGroupManageFragment.this.f31105y, 0);
                C6784m.m24777m(ConversationGroupManageFragment.this.f31106z, customerServiceInfo.getRobotNickname());
                ConversationGroupManageFragment.this.f31081A = customerServiceInfo;
                C6335d.m22919d().m23008u().mo22909i(ConversationGroupManageFragment.f31078E, "mCustomerServiceUid = " + ConversationGroupManageFragment.this.f31081A);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22935D("mCustomerServiceUid = " + ConversationGroupManageFragment.this.f31081A);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$i */
    public class C9265i implements Observer<C32518b<String>> {
        public C9265i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132375f()) {
                ConversationGroupManageFragment.this.f31095o.setVisibility(0);
                return;
            }
            String str = "设置失败";
            if (response.m132376g()) {
                ConversationGroupManageFragment.this.f31095o.setVisibility(8);
                String str2 = response.f125855c;
                if (TextUtils.isEmpty(str2)) {
                    C6518a.m23606k(ConversationGroupManageFragment.this.getActivity(), "设置失败").m23623s();
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (jSONObject.optInt("result") == 1) {
                        String strOptString = jSONObject.optString("msg");
                        if (!TextUtils.isEmpty(strOptString)) {
                            C6518a.m23606k(ConversationGroupManageFragment.this.getActivity(), strOptString).m23623s();
                        }
                    } else {
                        String strOptString2 = jSONObject.optString("errorMsg");
                        if (!TextUtils.isEmpty(strOptString2)) {
                            str = strOptString2;
                        }
                        C6518a.m23606k(ConversationGroupManageFragment.this.getActivity(), str).m23623s();
                    }
                    return;
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            if (response.m132373d()) {
                ConversationGroupManageFragment.this.f31095o.setVisibility(8);
                C6518a.m23606k(ConversationGroupManageFragment.this.getActivity(), "设置失败").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$j */
    public class C9266j extends C26058b {
        public C9266j() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(ConversationGroupManageFragment.this.getContext())) {
                return;
            }
            ConversationGroupManageFragment.this.f31091k.setClickable(true);
            if (((Boolean) obj).booleanValue()) {
                return;
            }
            ConversationGroupManageFragment.this.f31091k.setChecked(!ConversationGroupManageFragment.this.f31091k.isChecked());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$k */
    public class DialogInterfaceOnClickListenerC9267k implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9267k() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationGroupManageFragment.this.m35954L9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$l */
    public class C9268l implements LoaderManager.LoaderCallbacks<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$l$a */
        public class a extends C26058b {

            /* renamed from: a */
            public final /* synthetic */ SimpleData f31122a;

            public a(final SimpleData val$finalSimpleData) {
                this.f31122a = val$finalSimpleData;
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                if (C26119y.m106919e0(ConversationGroupManageFragment.this.getContext())) {
                    return;
                }
                ConversationGroupManageFragment.this.f31095o.setVisibility(8);
                ConversationGroupManageFragment.this.getActivity().setResult(-1);
                if (TextUtils.isEmpty(this.f31122a.getMsg())) {
                    return;
                }
                C6518a.m23606k(ConversationGroupManageFragment.this.getContext(), this.f31122a.getMsg()).m23623s();
            }
        }

        public C9268l() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            SimpleData simpleData;
            if (C26119y.m106919e0(ConversationGroupManageFragment.this.getContext())) {
                return;
            }
            ConversationGroupManageFragment.this.f31095o.setVisibility(8);
            if (TextUtils.isEmpty(data.getRawData())) {
                if (TextUtils.isEmpty(data.getMessage())) {
                    return;
                }
                C6518a.m23606k(ConversationGroupManageFragment.this.getContext(), data.getMessage()).m23623s();
                return;
            }
            try {
                simpleData = (SimpleData) C41243d.m166798a().m107935r(data.getRawData(), SimpleData.class);
            } catch (Exception unused) {
                simpleData = null;
            }
            if (simpleData != null) {
                if (simpleData.getResult() == 1) {
                    ConversationGroupManageFragment.this.f31095o.setVisibility(0);
                    C8717g0.m33301o1(ConversationGroupManageFragment.this.f31099s, true, new a(simpleData));
                } else {
                    if (TextUtils.isEmpty(simpleData.getErrorMsg())) {
                        return;
                    }
                    C6518a.m23606k(ConversationGroupManageFragment.this.getContext(), simpleData.getErrorMsg()).m23623s();
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            return new DataLoader(ConversationGroupManageFragment.this.getContext(), args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$m */
    public class DialogInterfaceOnDismissListenerC9269m implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC9269m() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            if (ConversationGroupManageFragment.this.f31103w) {
                return;
            }
            ConversationGroupManageFragment.this.f31089i.setChecked(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupManageFragment$n */
    public class DialogInterfaceOnClickListenerC9270n implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9270n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* renamed from: D9 */
    private void m35921D9(final JSONObject joObject) {
        this.f31103w = false;
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC9269m());
        customerDialog.m24883z(C8207R.string.message_chat_talk).m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC9257a(joObject)).m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC9270n()).show();
    }

    /* renamed from: I9 */
    private void m35924I9() {
        EMGroup eMGroup = this.f31100t;
        if (eMGroup == null || !eMGroup.getOwner().equals(AccountManager.m97946E().m97969F().getUid()) || this.f31082B == 0) {
            C6335d.m22919d().m23008u().mo22909i(f31078E, "not sup CustomerService");
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ((InterfaceC41629a) C32535s.m132429a().m135168c(C40267b.f146613c).m160426g(InterfaceC41629a.class)).m168595w(puid, C41630b.f151111a, C26104j.m106656b(C41630b.f151112b + puid)).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.s1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ConversationGroupManageFragment.m35935k9(this.f33299a, (C32518b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m35925K9(boolean silent) {
        if (this.f31100t == null) {
            C6335d.m22919d().m23008u().mo22909i(f31078E, "mGroupInfo == null)");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f31078E, "muteGroutChat...");
        C8768q1.m33733O0(getContext()).m33852U1(this.f31100t.getGroupId(), silent, new C9260d(silent));
    }

    /* renamed from: U9 */
    private void m35929U9(boolean checked) {
        this.f31086f.setOnCheckedChangeListener(null);
        this.f31086f.setChecked(checked);
        this.f31086f.setOnCheckedChangeListener(this);
    }

    /* renamed from: X9 */
    private void m35931X9() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.setCancelable(false);
        customerDialog.m24858C(C6759c.m24571b(C8207R.string.message_chat_talk)).m24867L(C8207R.string.comment_done, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.q1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f33277a.m35925K9(false);
            }
        }).m24862G(C8207R.string.comment_cancle, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.r1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C6784m.m24769e(this.f33283a.f31089i, true);
            }
        }).show();
    }

    /* renamed from: aa */
    private void m35933aa() {
        ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168571d0(this.f31099s).observe(getViewLifecycleOwner(), new C9263g());
    }

    /* renamed from: E9 */
    public final void m35951E9() {
        JSONObject jSONObject;
        if (C8717g0.m33272e1(this.f31100t) == this.f31091k.isChecked()) {
            return;
        }
        String description = this.f31100t.getDescription();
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
            if (this.f31091k.isChecked()) {
                jSONObject.put("needVerify", 1);
            } else {
                jSONObject.put("needVerify", 0);
            }
            this.f31091k.setClickable(false);
            C8768q1.m33733O0(getContext()).m33891l0(this.f31100t.getGroupId(), jSONObject, new C9266j());
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: L9 */
    public void m35954L9() {
        this.f31101u.destroyLoader(f31079F);
        this.f31095o.setVisibility(0);
        String strM86817P0 = C21883s.m86817P0(this.f31099s);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86817P0);
        this.f31101u.initLoader(f31079F, bundle, new C9268l());
    }

    /* renamed from: N9 */
    public void m35955N9() {
        Intent intent = new Intent(getContext(), (Class<?>) SelectNewOwnerActivity.class);
        intent.putExtra("imGroupName", this.f31099s);
        startActivityForResult(intent, 25);
    }

    /* renamed from: Q9 */
    public final void m35956Q9(boolean checked) {
        this.f31098r.setOnCheckedChangeListener(null);
        this.f31098r.setChecked(checked);
        this.f31098r.setOnCheckedChangeListener(this);
    }

    /* renamed from: R9 */
    public final void m35957R9(boolean isShow) {
        C6784m.m24779o(this.f31097q, this.f31083C == 1 && this.f31082B != 0 && isShow);
    }

    /* renamed from: S9 */
    public void m35958S9(final EMGroup groupInfo) {
        this.f31100t = groupInfo;
        boolean zM33757l1 = C8768q1.m33757l1(groupInfo);
        if (zM33757l1) {
            this.f31085e.f36798c.setText("班级管理");
            m35957R9(true);
            m35956Q9(true);
            m35933aa();
        }
        boolean zM33775t1 = C8768q1.m33775t1(groupInfo);
        if (zM33775t1 || (zM33757l1 && C8717g0.m33261Z0(this.f31100t, AccountManager.m97946E().m97969F().getUid()))) {
            this.f31096p.setVisibility(8);
        }
        if (C8717g0.m33272e1(groupInfo)) {
            this.f31091k.setChecked(true);
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (groupInfo.getMemberCount() <= 1 || zM33775t1 || C8717g0.m33261Z0(this.f31100t, uid)) {
            this.f31090j.setVisibility(8);
        } else {
            this.f31090j.setVisibility(0);
            if (zM33757l1) {
                this.f31092l.setText("班级转让");
            }
        }
        if (!m35922F9()) {
            this.f31087g.setVisibility(0);
            this.f31088h.setVisibility(0);
            m35929U9(C8717g0.m33229C0(this.f31100t) == 1);
        }
        if (C8717g0.m33290k1(groupInfo)) {
            this.f31089i.setChecked(true);
        }
        this.f31089i.setOnCheckedChangeListener(this);
        if (!m35953J9() || zM33757l1 || zM33775t1) {
            this.f31093m.setVisibility(8);
        } else {
            this.f31093m.setVisibility(0);
        }
        this.f31089i.setOnTouchListener(new ViewOnTouchListenerC9262f());
    }

    /* renamed from: T9 */
    public final void m35959T9() {
        EMGroup eMGroup = this.f31100t;
        if (eMGroup != null) {
            boolean zEquals = TextUtils.equals(eMGroup.getOwner(), AccountManager.m97946E().m97969F().getUid());
            boolean z11 = false;
            C6784m.m24779o(this.f31096p, this.f31083C == 1 && zEquals && this.f31082B != 0);
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("setNeedVerifyViewVisibility = ");
            if (this.f31083C == 1 && zEquals && this.f31082B != 0) {
                z11 = true;
            }
            sb2.append(z11);
            abstractC6346oM23008u.mo22909i(f31078E, sb2.toString());
        }
    }

    /* renamed from: V9 */
    public final void m35960V9() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24883z(C8207R.string.pcenter_groupsetting_deletenotcompanymember_dialog_message).m24867L(C8207R.string.ok_button, new DialogInterfaceOnClickListenerC9267k()).m24862G(C8207R.string.cancel, null);
        customerDialog.show();
        C6778g.m24682d().m24683a(customerDialog);
    }

    /* renamed from: Z9 */
    public final void m35961Z9(boolean isChecked) {
        ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168549L(this.f31099s, isChecked ? "1" : "0").observe(this, new C9265i());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 25 && resultCode == -1) {
            getActivity().setResult(-1);
            getActivity().finish();
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        if (buttonView == this.f31091k) {
            m35951E9();
            return;
        }
        if (buttonView != this.f31086f) {
            if (buttonView != this.f31089i && buttonView == this.f31098r) {
                m35961Z9(isChecked);
                return;
            }
            return;
        }
        if (C8717g0.m33289k0(this.f31100t) <= 200) {
            m35930W9(isChecked);
            return;
        }
        C8717g0.m33238I1(f31078E, this.f31100t);
        C6518a.m23606k(getActivity(), "群成员超过200人，无法使用该功能").m23623s();
        m35929U9(false);
    }

    /* renamed from: F9 */
    private boolean m35922F9() {
        C0134a c0134aM38195g = C10009d.m38194h().m38195g(this.f31100t.getGroupId());
        if (c0134aM38195g == null) {
            return false;
        }
        return c0134aM38195g.m653k();
    }

    /* renamed from: H9 */
    private void m35923H9(EMGroup emGroup, final List<CustomerServiceInfo> data) {
        C6335d.m22919d().m23008u().mo22909i(f31078E, "getCurrentCustomerService");
        final List<String> members = emGroup.getMembers();
        C6784m.m24778n(this.f31105y, 8);
        C6784m.m24777m(this.f31106z, "");
        this.f31081A = null;
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.ui.p1
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return ConversationGroupManageFragment.m35937m9(this.f33229a, members, data);
            }
        }).mo31205b(new C9264h());
    }

    /* renamed from: M9 */
    private void m35926M9(boolean silent) {
        C6335d.m22919d().m23008u().mo22909i(f31078E, "onMuteSBChange = " + silent);
        if (silent) {
            m35925K9(true);
        } else {
            m35931X9();
        }
    }

    /* renamed from: O9 */
    private void m35927O9() {
        C6335d.m22919d().m23008u().mo22909i(f31078E, "openCustomerService...");
        C8717g0.m33283i0(this.f31100t, this.f31084D).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.o1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ConversationGroupManageFragment.m35936l9(this.f33200a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m35928P9(final String groupId, int silent) {
        C6335d.m22919d().m23008u().mo22909i("CMD_SILENT_TALK", groupId + "sendCmdMessage6=" + silent);
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28096d));
        eMMessageCreateSendMessage.setTo(groupId);
        eMMessageCreateSendMessage.setAttribute(NotificationCompat.GROUP_KEY_SILENT, silent);
        this.f31102v.postDelayed(new RunnableC9259c(eMMessageCreateSendMessage), 100L);
    }

    /* renamed from: W9 */
    private void m35930W9(boolean z11) {
        JSONObject jSONObject;
        C6335d.m22919d().m23008u().mo22909i(f31078E, "showRead = " + z11);
        String description = this.f31100t.getDescription();
        if (!TextUtils.isEmpty(description)) {
            try {
                jSONObject = new JSONObject(description);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put(NoticeSettingsActivity.f70937C0, z11 ? 1 : 0);
            C8768q1.m33733O0(getContext()).m33891l0(this.f31100t.getGroupId(), jSONObject, new C9261e(z11));
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m35932Y9() {
        JSONObject jSONObject;
        C6335d.m22919d().m23008u().mo22909i(f31078E, "slientTalk...");
        String description = this.f31100t.getDescription();
        if (!TextUtils.isEmpty(description)) {
            try {
                jSONObject = new JSONObject(description);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.f31089i.isChecked()) {
                jSONObject.put(NotificationCompat.GROUP_KEY_SILENT, 1);
                m35952G9(this.f31100t.getGroupId(), jSONObject);
                EventBus.getDefault().post(new C32544d(this.f31100t.getGroupId(), this.f31089i.isChecked()));
                return;
            }
            m35921D9(jSONObject);
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k9 */
    public static /* synthetic */ void m35935k9(ConversationGroupManageFragment conversationGroupManageFragment, C32518b c32518b) {
        T t11;
        conversationGroupManageFragment.getClass();
        C6335d.m22919d().m23008u().mo22909i(f31078E, "onChanged");
        if (c32518b != null && (t11 = c32518b.f125855c) != 0 && ((TData) t11).getData() != null) {
            List<CustomerServiceInfo> list = (List) ((TData) c32518b.f125855c).getData();
            conversationGroupManageFragment.f31084D = list;
            if (list.size() > 0) {
                C6784m.m24778n(conversationGroupManageFragment.f31104x, 0);
                conversationGroupManageFragment.m35923H9(conversationGroupManageFragment.f31100t, list);
            } else {
                C6784m.m24778n(conversationGroupManageFragment.f31104x, 8);
            }
        }
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m35936l9(ConversationGroupManageFragment conversationGroupManageFragment, List list) {
        String strM33318y0;
        conversationGroupManageFragment.getClass();
        String strM33225A0 = C8717g0.m33225A0(list);
        String str = conversationGroupManageFragment.f31099s;
        CustomerServiceInfo customerServiceInfo = conversationGroupManageFragment.f31081A;
        String strM33318y02 = "";
        if (customerServiceInfo == null) {
            strM33318y0 = "";
        } else {
            strM33318y0 = C8717g0.m33318y0(customerServiceInfo.getRobotUid());
        }
        CustomerServiceInfo customerServiceInfo2 = conversationGroupManageFragment.f31081A;
        if (customerServiceInfo2 != null) {
            strM33318y02 = C8717g0.m33318y0(customerServiceInfo2.getRobotName());
        }
        C8717g0.m33234G1(conversationGroupManageFragment.getContext(), str, strM33318y0, strM33318y02, strM33225A0);
    }

    /* renamed from: m9 */
    public static /* synthetic */ CustomerServiceInfo m35937m9(ConversationGroupManageFragment conversationGroupManageFragment, List list, List list2) {
        ContactPersonInfo contactPersonInfoM139873P;
        conversationGroupManageFragment.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    CustomerServiceInfo customerServiceInfo = (CustomerServiceInfo) it2.next();
                    if (customerServiceInfo != null && (contactPersonInfoM139873P = C35189c.m139842N(conversationGroupManageFragment.getContext()).m139873P(customerServiceInfo.getRobotUid())) != null && !TextUtils.isEmpty(contactPersonInfoM139873P.getUid())) {
                        String uid = contactPersonInfoM139873P.getUid();
                        C6335d.m22919d().m23008u().mo22905d(f31078E, "contactPerson puid = " + contactPersonInfoM139873P.getPuid() + " ; uid = " + contactPersonInfoM139873P.getUid());
                        if (TextUtils.equals(str, uid)) {
                            return customerServiceInfo;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: G9 */
    public final void m35952G9(final String groupId, final JSONObject detail) {
        C8768q1.m33733O0(getContext()).m33891l0(groupId, detail, new C9258b(groupId));
    }

    /* renamed from: J9 */
    public boolean m35953J9() {
        C6335d.m22919d().m23008u().mo22909i(f31078E, "isCXUnit...");
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos == null) {
            C6335d.m22919d().m23008u().mo22909i(f31078E, "myUnitList = null");
            return false;
        }
        Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
        while (it.hasNext()) {
            if (Integer.valueOf(it.next().getFid()).equals(1385)) {
                C6335d.m22919d().m23008u().mo22909i(f31078E, "isCXUnit = true");
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f31101u = getLoaderManager();
        this.f31085e.f36796a.setVisibility(0);
        this.f31085e.f36798c.setText(C8207R.string.group_chat_manage);
        this.f31091k.setOnCheckedChangeListener(this);
        this.f31092l.setOnClickListener(this);
        this.f31094n.setOnClickListener(this);
        this.f31098r.setOnCheckedChangeListener(this);
        this.f31104x.setOnClickListener(this);
        EventBus.getDefault().register(this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f31099s = getArguments().getString("imGroupId");
            this.f31083C = arguments.getInt("eas", 1);
            this.f31082B = arguments.getInt("groupType", 1);
        }
        m35957R9(false);
        EMGroup eMGroupM33298n0 = C8717g0.m33298n0(this.f31099s);
        this.f31100t = eMGroupM33298n0;
        if (eMGroupM33298n0 == null) {
            C6518a.m23606k(getContext(), getString(C8207R.string.fail_to_get_group_chat_info)).m23623s();
            getActivity().finish();
        } else {
            m35958S9(eMGroupM33298n0);
        }
        C6335d.m22919d().m23008u().mo22909i(f31078E, "init eas = " + this.f31083C);
        m35959T9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f31092l) {
            m35955N9();
        } else if (v11 == this.f31094n) {
            m35960V9();
        } else if (v11 == this.f31104x) {
            m35927O9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_conversation_group_manage, (ViewGroup) null);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe
    public void onLoadUser4CUidsFinishEvent(C37259d event) {
        C6335d.m22919d().m23008u().mo22909i(f31078E, "onLoadUser4CUidsFinishEvent..=");
        m35924I9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m35924I9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUpdateMemberJoinedToGroupEvent(C32571q0 event) {
        EMGroup eMGroup;
        C6335d.m22919d().m23008u().mo22909i(f31078E, "onUpdateMemberJoinedToGroupEvent..=");
        if (event != null && (eMGroup = this.f31100t) != null && TextUtils.equals(eMGroup.getGroupId(), event.m132471a())) {
            m35924I9();
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.f31085e = (TitleBarView) view.findViewById(C8207R.id.viewTitleBar);
        this.f31086f = (SwitchButton) view.findViewById(C8207R.id.cbRead);
        this.f31087g = view.findViewById(C8207R.id.rlRead);
        this.f31088h = view.findViewById(C8207R.id.viewRead);
        this.f31089i = (SwitchButton) view.findViewById(C8207R.id.cbSilent);
        this.f31090j = (ViewGroup) view.findViewById(C8207R.id.vgTransferGroup);
        this.f31104x = (ViewGroup) view.findViewById(C8207R.id.llCustomerService);
        this.f31106z = (TextView) view.findViewById(C8207R.id.tvCustomerService);
        this.f31105y = (ImageView) view.findViewById(C8207R.id.ivCustomerService);
        this.f31091k = (SwitchButton) view.findViewById(C8207R.id.cbNeedVerify);
        this.f31092l = (TextView) view.findViewById(C8207R.id.tvTransferGroup);
        this.f31093m = (ViewGroup) view.findViewById(C8207R.id.vgClearNotInMyUnit);
        this.f31094n = (TextView) view.findViewById(C8207R.id.tvClearNotInMyUnit);
        this.f31095o = view.findViewById(C8207R.id.viewLoading);
        this.f31096p = (ViewGroup) view.findViewById(C8207R.id.rlNeedVerify);
        this.f31097q = (ViewGroup) view.findViewById(C8207R.id.llAllowQuit);
        this.f31098r = (SwitchButton) view.findViewById(C8207R.id.cbAllowQuit);
    }
}
