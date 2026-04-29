package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ImInviteCodeInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.ChatHistoryFileFragment;
import com.chaoxing.mobile.chat.p217ui.ChatRecordSearchActivity;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.push.C20714f;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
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
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.InterfaceC0113c;
import p1063wv.C41243d;
import p514df.C32544d;
import p624he.C33627c;
import p693js.C35189c;
import p740le.C37442g;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRoomDetailHeader extends RelativeLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: A */
    public TextView f33787A;

    /* renamed from: B */
    public Boolean f33788B;

    /* renamed from: C */
    public TextView f33789C;

    /* renamed from: D */
    public TextView f33790D;

    /* renamed from: E */
    public TextView f33791E;

    /* renamed from: F */
    public ViewGroup f33792F;

    /* renamed from: G */
    public ViewGroup f33793G;

    /* renamed from: H */
    public ViewGroup f33794H;

    /* renamed from: I */
    public ViewGroup f33795I;

    /* renamed from: J */
    public TextView f33796J;

    /* renamed from: K */
    public boolean f33797K;

    /* renamed from: L */
    public Handler f33798L;

    /* renamed from: M */
    public ViewGroup f33799M;

    /* renamed from: N */
    public TextView f33800N;

    /* renamed from: a */
    public Context f33801a;

    /* renamed from: b */
    public View f33802b;

    /* renamed from: c */
    public RelativeLayout f33803c;

    /* renamed from: d */
    public TextView f33804d;

    /* renamed from: e */
    public RelativeLayout f33805e;

    /* renamed from: f */
    public InterfaceC10110p f33806f;

    /* renamed from: g */
    public SwitchButton f33807g;

    /* renamed from: h */
    public SwitchButton f33808h;

    /* renamed from: i */
    public TextView f33809i;

    /* renamed from: j */
    public ViewGroup f33810j;

    /* renamed from: k */
    public TextView f33811k;

    /* renamed from: l */
    public TextView f33812l;

    /* renamed from: m */
    public C35189c f33813m;

    /* renamed from: n */
    public EMGroup f33814n;

    /* renamed from: o */
    public RelativeLayout f33815o;

    /* renamed from: p */
    public String f33816p;

    /* renamed from: q */
    public SwitchButton f33817q;

    /* renamed from: r */
    public RelativeLayout f33818r;

    /* renamed from: s */
    public SearchBar f33819s;

    /* renamed from: t */
    public ImageView f33820t;

    /* renamed from: u */
    public TextView f33821u;

    /* renamed from: v */
    public View f33822v;

    /* renamed from: w */
    public ImInviteCodeInfo f33823w;

    /* renamed from: x */
    public C8768q1 f33824x;

    /* renamed from: y */
    public ViewGroup f33825y;

    /* renamed from: z */
    public ViewGroup f33826z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$a */
    public class C10095a implements InterfaceC0113c {

        /* renamed from: a */
        public final /* synthetic */ boolean f33827a;

        public C10095a(final boolean val$silent) {
            this.f33827a = val$silent;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().mo22935D("muteGroutChat onFailed msg = " + msg);
            C6784m.m24769e(ChatRoomDetailHeader.this.f33817q, this.f33827a ^ true);
            C6518a.m23606k(ChatRoomDetailHeader.this.f33801a, msg).m23623s();
        }

        @Override // p010a9.InterfaceC0113c
        public void onSuccess(Object data) {
            C6335d.m22919d().mo22935D("muteGroutChat onSuccess data = " + data);
            if (data instanceof Boolean) {
                if (((Boolean) data).booleanValue()) {
                    EventBus.getDefault().post(new C32544d(ChatRoomDetailHeader.this.f33814n.getGroupId(), this.f33827a));
                } else {
                    C6784m.m24769e(ChatRoomDetailHeader.this.f33817q, true ^ this.f33827a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$b */
    public class DialogInterfaceOnClickListenerC10096b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10096b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C6784m.m24769e(ChatRoomDetailHeader.this.f33817q, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$c */
    public class DialogInterfaceOnClickListenerC10097c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10097c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChatRoomDetailHeader.this.m38529D(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$d */
    public class C10098d extends C26058b {
        public C10098d() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            C6335d.m22919d().m23008u().mo22909i("CHAT_ROOM", "editQRCode...onPostExecute");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$e */
    public class C10099e extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ String f33832a;

        public C10099e(final String val$groupId) {
            this.f33832a = val$groupId;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (((Boolean) obj).booleanValue()) {
                ChatRoomDetailHeader chatRoomDetailHeader = ChatRoomDetailHeader.this;
                chatRoomDetailHeader.m38532G(this.f33832a, chatRoomDetailHeader.f33817q.isChecked() ? 1 : 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$f */
    public class RunnableC10100f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$cmdMsg;

        public RunnableC10100f(final EMMessage val$cmdMsg) {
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
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$g */
    public class ViewOnClickListenerC10101g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f33834a;

        public ViewOnClickListenerC10101g(final EMGroup val$groupInfo) {
            this.f33834a = val$groupInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ChatRoomDetailHeader.this.f33806f != null) {
                ChatRoomDetailHeader.this.f33806f.mo34767S(this.f33834a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$h */
    public class C10102h implements InterfaceC40499d<TData<ImInviteCodeInfo>> {
        public C10102h() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ImInviteCodeInfo> imInviteCodeInfoTData) {
            int expire;
            if (imInviteCodeInfoTData == null) {
                ChatRoomDetailHeader.this.setGroupQRCode(false);
                ChatRoomDetailHeader.this.f33822v.setVisibility(8);
                return;
            }
            if (imInviteCodeInfoTData.getResult() == 1) {
                ChatRoomDetailHeader.this.f33823w = imInviteCodeInfoTData.getData();
                expire = ChatRoomDetailHeader.this.f33823w.getExpire();
                if (expire == 0) {
                    ChatRoomDetailHeader.this.setGroupQRCode(true);
                    ChatRoomDetailHeader.this.f33822v.setVisibility(0);
                    ChatRoomDetailHeader.this.f33787A.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_more_down2, 0);
                    ChatRoomDetailHeader.this.f33788B = Boolean.valueOf(!r6.f33788B.booleanValue());
                    ChatRoomDetailHeader chatRoomDetailHeader = ChatRoomDetailHeader.this;
                    chatRoomDetailHeader.m38546z(chatRoomDetailHeader.f33823w);
                    ChatRoomDetailHeader.this.m38539s();
                    return;
                }
            } else {
                expire = 0;
            }
            ChatRoomDetailHeader.this.setGroupQRCode(false);
            ChatRoomDetailHeader.this.f33822v.setVisibility(8);
            if (expire == 1) {
                ChatRoomDetailHeader.this.m38539s();
                return;
            }
            String errorMsg = imInviteCodeInfoTData.getErrorMsg();
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "获取群二维码失败";
            }
            C6518a.m23606k(ChatRoomDetailHeader.this.f33801a, errorMsg).m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRoomDetailHeader.this.setGroupQRCode(false);
            ChatRoomDetailHeader.this.f33822v.setVisibility(8);
            C6518a.m23606k(ChatRoomDetailHeader.this.f33801a, throwable.getMessage()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$i */
    public class C10103i implements InterfaceC40498c<TData<ImInviteCodeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f33837a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$i$a */
        public class a extends C2815a<TData<ImInviteCodeInfo>> {
            public a() {
            }
        }

        public C10103i(final String val$url) {
            this.f33837a = val$url;
        }

        /* renamed from: a */
        public TData<ImInviteCodeInfo> m38548a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ImInviteCodeInfo> tData = null;
            try {
                String strM135959g = C33627c.m135959g(this.f33837a);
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
            TData<ImInviteCodeInfo> tDataM38548a = m38548a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM38548a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$j */
    public class C10104j implements InterfaceC40499d<TData<ImInviteCodeInfo>> {
        public C10104j() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ImInviteCodeInfo> imInviteCodeInfoTData) {
            if (imInviteCodeInfoTData == null) {
                ChatRoomDetailHeader.this.setGroupQRCode(true);
                ChatRoomDetailHeader.this.f33822v.setVisibility(0);
                C6518a.m23606k(ChatRoomDetailHeader.this.f33801a, "关闭群二维码失败").m23623s();
            } else {
                if (imInviteCodeInfoTData.getResult() != 1) {
                    ChatRoomDetailHeader.this.setGroupQRCode(true);
                    ChatRoomDetailHeader.this.f33822v.setVisibility(0);
                    String errorMsg = imInviteCodeInfoTData.getErrorMsg();
                    C6518a.m23606k(ChatRoomDetailHeader.this.f33801a, TextUtils.isEmpty(errorMsg) ? "关闭群二维码失败" : errorMsg).m23623s();
                    return;
                }
                ChatRoomDetailHeader.this.setGroupQRCode(false);
                ChatRoomDetailHeader.this.f33822v.setVisibility(8);
                ChatRoomDetailHeader.this.m38539s();
                ChatRoomDetailHeader.this.f33787A.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.right_arrow, 0);
                ChatRoomDetailHeader.this.f33788B = Boolean.valueOf(!r5.f33788B.booleanValue());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRoomDetailHeader.this.setGroupQRCode(true);
            ChatRoomDetailHeader.this.f33822v.setVisibility(0);
            C6518a.m23606k(ChatRoomDetailHeader.this.f33801a, throwable.getMessage()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$k */
    public class C10105k implements InterfaceC40498c<TData<ImInviteCodeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f33841a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$k$a */
        public class a extends C2815a<TData<ImInviteCodeInfo>> {
            public a() {
            }
        }

        public C10105k(final String val$url) {
            this.f33841a = val$url;
        }

        /* renamed from: a */
        public TData<ImInviteCodeInfo> m38550a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ImInviteCodeInfo> tData = null;
            try {
                String strM135959g = C33627c.m135959g(this.f33841a);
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
            TData<ImInviteCodeInfo> tDataM38550a = m38550a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM38550a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$l */
    public class DialogInterfaceOnClickListenerC10106l implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10106l() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChatRoomDetailHeader.this.m38540t();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$m */
    public class DialogInterfaceOnDismissListenerC10107m implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC10107m() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            if (ChatRoomDetailHeader.this.f33797K) {
                return;
            }
            ChatRoomDetailHeader.this.f33817q.setChecked(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$n */
    public class DialogInterfaceOnClickListenerC10108n implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10108n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$o */
    public class DialogInterfaceOnClickListenerC10109o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f33847a;

        public DialogInterfaceOnClickListenerC10109o(final JSONObject val$joObject) {
            this.f33847a = val$joObject;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            try {
                this.f33847a.put(NotificationCompat.GROUP_KEY_SILENT, 0);
                ChatRoomDetailHeader chatRoomDetailHeader = ChatRoomDetailHeader.this;
                chatRoomDetailHeader.m38541u(chatRoomDetailHeader.f33814n.getGroupId(), this.f33847a);
                EventBus.getDefault().post(new C32544d(ChatRoomDetailHeader.this.f33814n.getGroupId(), ChatRoomDetailHeader.this.f33817q.isChecked()));
                ChatRoomDetailHeader.this.f33797K = true;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader$p */
    public interface InterfaceC10110p {
        /* renamed from: I */
        void mo34762I();

        /* renamed from: L */
        void mo34763L();

        /* renamed from: S */
        void mo34767S(EMGroup groupInfo);

        /* renamed from: h */
        void mo34768h();

        /* renamed from: s */
        void mo34772s();
    }

    public ChatRoomDetailHeader(Context context) {
        super(context);
        this.f33788B = Boolean.FALSE;
        this.f33797K = false;
        this.f33798L = new Handler();
        m38544x(context);
    }

    /* renamed from: B */
    public boolean m38527B() {
        return false;
    }

    /* renamed from: r */
    public final void m38538r(final JSONObject joObject) {
        this.f33797K = false;
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC10107m());
        customerDialog.m24883z(C8207R.string.message_chat_talk).m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC10109o(joObject)).m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC10108n()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGroupQRCode(boolean checked) {
        this.f33807g.setOnCheckedChangeListener(null);
        this.f33807g.setChecked(checked);
        this.f33807g.setOnCheckedChangeListener(this);
    }

    /* renamed from: A */
    public void m38526A(View view) {
        this.f33819s = (SearchBar) view.findViewById(C8207R.id.searchBar);
        this.f33803c = (RelativeLayout) view.findViewById(C8207R.id.rlGroupName);
        this.f33804d = (TextView) view.findViewById(C8207R.id.tvGroupName);
        this.f33805e = (RelativeLayout) view.findViewById(C8207R.id.rlGroupQRCode);
        this.f33807g = (SwitchButton) view.findViewById(C8207R.id.cbGroupQRCode);
        this.f33825y = (ViewGroup) view.findViewById(C8207R.id.llGroupQRCode);
        this.f33787A = (TextView) view.findViewById(C8207R.id.iv2);
        this.f33826z = (ViewGroup) view.findViewById(C8207R.id.rlAddMember);
        this.f33815o = (RelativeLayout) view.findViewById(C8207R.id.rlNoDisturbing);
        this.f33808h = (SwitchButton) view.findViewById(C8207R.id.cbNoDisturbing);
        this.f33809i = (TextView) view.findViewById(C8207R.id.tvClearChatRecord);
        this.f33789C = (TextView) view.findViewById(C8207R.id.tvActionHistory);
        this.f33810j = (ViewGroup) view.findViewById(C8207R.id.rlGroupMember);
        this.f33794H = (ViewGroup) view.findViewById(C8207R.id.vgActionHistory);
        this.f33793G = (ViewGroup) view.findViewById(C8207R.id.vgClearChatRecord);
        this.f33791E = (TextView) view.findViewById(C8207R.id.tvHistoryFile);
        this.f33792F = (ViewGroup) view.findViewById(C8207R.id.vgSearchChatRecord);
        this.f33811k = (TextView) view.findViewById(C8207R.id.tvMemberLable);
        this.f33812l = (TextView) view.findViewById(C8207R.id.tvGroupMemberCount);
        this.f33821u = (TextView) view.findViewById(C8207R.id.tvInviteCode);
        this.f33820t = (ImageView) view.findViewById(C8207R.id.ivGroupQRCode);
        this.f33822v = view.findViewById(C8207R.id.vgGroupQRCodeDetail);
        this.f33790D = (TextView) view.findViewById(C8207R.id.tvInstructions);
        this.f33795I = (ViewGroup) view.findViewById(C8207R.id.vgGroupManage);
        this.f33796J = (TextView) view.findViewById(C8207R.id.tvGroupManage);
        this.f33790D.setVisibility(8);
        this.f33799M = (ViewGroup) view.findViewById(C8207R.id.vgReport);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvReport);
        this.f33800N = textView;
        textView.setOnClickListener(this);
        this.f33808h.setOnCheckedChangeListener(this);
        this.f33809i.setOnClickListener(this);
        this.f33789C.setOnClickListener(this);
        this.f33789C.setVisibility(8);
        this.f33818r = (RelativeLayout) C6783l.m24761k(this, C8207R.id.rlSilent);
        SwitchButton switchButton = (SwitchButton) C6783l.m24761k(this, C8207R.id.cbSilent);
        this.f33817q = switchButton;
        switchButton.setOnCheckedChangeListener(this);
        this.f33826z.setOnClickListener(this);
        this.f33819s.setVisibility(0);
        this.f33819s.setOnClickListener(this);
        this.f33790D.setOnClickListener(this);
        ViewGroup viewGroup = this.f33792F;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
        TextView textView2 = this.f33791E;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        TextView textView3 = this.f33796J;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
    }

    /* renamed from: C */
    public final void m38528C(final EMGroup groupInfo, int op2) {
        ContactPersonInfo contactPersonInfoM139874Q;
        ArrayList arrayList = new ArrayList(groupInfo.getAdminList());
        arrayList.addAll(groupInfo.getMembers());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                contactPersonInfoM139874Q = this.f33813m.m139874Q((String) it.next());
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
            C40496a.m164887c().mo31222a(new C10103i(C21883s.m87288v2(groupInfo.getGroupId(), this.f33824x.m33806G0(groupInfo), arrayList2, 0))).mo31204a((LifecycleOwner) this.f33801a, new C10102h());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: D */
    public final void m38529D(final boolean silent) {
        if (this.f33814n == null) {
            C6335d.m22919d().mo22935D("mGroupInfo == null)");
            return;
        }
        C6335d.m22919d().mo22935D("muteGroutChat...");
        C8768q1.m33733O0(this.f33801a).m33852U1(this.f33814n.getGroupId(), silent, new C10095a(silent));
    }

    /* renamed from: F */
    public final void m38531F() {
        Intent intent = new Intent(getContext(), (Class<?>) ChatRecordSearchActivity.class);
        EMGroup eMGroup = this.f33814n;
        intent.putExtra("conversationId", eMGroup != null ? eMGroup.getGroupId() : null);
        intent.putExtra("searchByMember", true);
        getContext().startActivity(intent);
    }

    /* renamed from: H */
    public void m38533H(final EMGroup groupInfo, int op2) {
        if (groupInfo == null) {
            return;
        }
        m38545y(groupInfo, op2);
    }

    /* renamed from: I */
    public final void m38534I() {
        CustomerDialog customerDialog = new CustomerDialog(this.f33801a);
        customerDialog.m24883z(C8207R.string.comment_clear_message).m24867L(C8207R.string.common_clear, new DialogInterfaceOnClickListenerC10106l()).m24862G(C8207R.string.cancel, null);
        customerDialog.show();
    }

    /* renamed from: J */
    public final void m38535J() {
        if (CommonUtils.isFastClick(300L)) {
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) ChatHistoryFileFragment.class);
        intent.putExtra("chatId", this.f33814n.getGroupId());
        intent.putExtra("isOwner", this.f33814n.getOwner().equals(this.f33816p));
        C37442g.m153804b(getContext(), intent);
    }

    /* renamed from: K */
    public final void m38536K() {
        CustomerDialog customerDialog = new CustomerDialog(this.f33801a);
        customerDialog.setCancelable(false);
        customerDialog.m24858C(C6759c.m24571b(C8207R.string.message_chat_talk)).m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC10097c()).m24862G(C8207R.string.comment_cancle, new DialogInterfaceOnClickListenerC10096b()).show();
    }

    /* renamed from: L */
    public final void m38537L() {
        JSONObject jSONObject;
        String description = this.f33814n.getDescription();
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
            if (!this.f33817q.isChecked()) {
                m38538r(jSONObject);
                return;
            }
            jSONObject.put(NotificationCompat.GROUP_KEY_SILENT, 1);
            m38541u(this.f33814n.getGroupId(), jSONObject);
            EventBus.getDefault().post(new C32544d(this.f33814n.getGroupId(), this.f33817q.isChecked()));
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        if (buttonView == this.f33808h) {
            EMGroup eMGroup = this.f33814n;
            if (eMGroup != null) {
                C20714f.m81872K(eMGroup.getGroupId(), this.f33808h.isChecked(), true);
                return;
            }
            return;
        }
        if (buttonView == this.f33817q) {
            m38537L();
            return;
        }
        SwitchButton switchButton = this.f33807g;
        if (buttonView == switchButton) {
            if (switchButton.isChecked()) {
                m38528C(this.f33814n, 0);
            } else {
                this.f33822v.setVisibility(8);
                m38543w();
            }
        }
    }

    /* renamed from: s */
    public final void m38539s() {
        JSONObject jSONObject;
        if (C8717g0.m33287j1(this.f33814n) == this.f33807g.isChecked()) {
            return;
        }
        String description = this.f33814n.getDescription();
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
            if (this.f33807g.isChecked()) {
                jSONObject.put("showQRCode", 1);
            } else {
                jSONObject.put("showQRCode", 0);
            }
            m38542v(this.f33814n.getGroupId(), jSONObject);
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    public void setGroupData(final EMGroup groupInfo) {
        if (groupInfo == null) {
            return;
        }
        m38545y(groupInfo, 1);
    }

    public void setGroupInfoHeaderListener(InterfaceC10110p groupInfoHeaderListener) {
        this.f33806f = groupInfoHeaderListener;
    }

    /* renamed from: t */
    public final void m38540t() {
        EMConversation conversation;
        EMGroup eMGroup = this.f33814n;
        String groupId = eMGroup != null ? eMGroup.getGroupId() : null;
        if (!TextUtils.isEmpty(groupId) && (conversation = EMClient.getInstance().chatManager().getConversation(groupId)) != null) {
            if (this.f33814n != null) {
                EMMessage lastMessage = conversation.getLastMessage();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (lastMessage != null) {
                    jCurrentTimeMillis = lastMessage.getMsgTime();
                }
                C6335d.m22919d().m23008u().mo22909i("ChatRoom", "deleteConversation clearChatRecord");
                C8717g0.m33263a0(getContext(), groupId);
                EMMessage eMMessageM38346a = C10041z.m38346a();
                eMMessageM38346a.setMsgTime(jCurrentTimeMillis);
                eMMessageM38346a.setFrom(AccountManager.m97946E().m97969F().getUid());
                eMMessageM38346a.setTo(groupId);
                C8717g0.m33237I0(eMMessageM38346a);
            } else {
                C6335d.m22919d().m23008u().mo22909i("ChatRoom", "deleteConversation clearChatRecord");
                C8717g0.m33263a0(getContext(), groupId);
            }
        }
        C6518a.m23606k(getContext(), "聊天记录已清空").m23623s();
    }

    /* renamed from: u */
    public final void m38541u(final String groupId, final JSONObject detail) {
        this.f33824x.m33891l0(groupId, detail, new C10099e(groupId));
    }

    /* renamed from: w */
    public final void m38543w() {
        if (this.f33823w == null) {
            return;
        }
        C40496a.m164887c().mo31222a(new C10105k(C21883s.m87244s3(this.f33814n.getGroupId(), this.f33823w.getInviteCode(), 1000L))).mo31204a((LifecycleOwner) this.f33801a, new C10104j());
    }

    /* renamed from: x */
    public void m38544x(Context context) {
        this.f33801a = context;
        this.f33824x = C8768q1.m33733O0(context);
        this.f33813m = C35189c.m139842N(this.f33801a);
        this.f33802b = LayoutInflater.from(context).inflate(C8207R.layout.view_chat_room_header, (ViewGroup) null);
        addView(this.f33802b, new RelativeLayout.LayoutParams(-1, -2));
        m38526A(this.f33802b);
        this.f33816p = AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: y */
    public final void m38545y(final EMGroup groupInfo, int op2) {
        if (groupInfo == null) {
            return;
        }
        this.f33819s.setVisibility(0);
        this.f33810j.setVisibility(0);
        this.f33789C.setVisibility(0);
        this.f33808h.setVisibility(0);
        this.f33814n = groupInfo;
        this.f33818r.setVisibility(8);
        ViewGroup viewGroup = this.f33795I;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (this.f33814n.getOwner().equals(this.f33816p)) {
            if (C8717g0.m33290k1(groupInfo)) {
                this.f33817q.setChecked(true);
            }
            if (m38527B()) {
                this.f33818r.setVisibility(0);
            } else {
                ViewGroup viewGroup2 = this.f33795I;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
            }
            this.f33804d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getResources().getDrawable(C8207R.drawable.ic_right_arrow), (Drawable) null);
            this.f33804d.setCompoundDrawablePadding((int) C6514d.m23592a(this.f33801a, 6.0f));
            this.f33803c.setOnClickListener(new ViewOnClickListenerC10101g(groupInfo));
        } else {
            this.f33804d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        try {
            this.f33804d.setText(C8717g0.m33260Y0(groupInfo) ? "未命名" : groupInfo.getGroupName());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f33808h.setChecked(C20714f.m81890t(groupInfo.getGroupId()));
        if (ConversationFolderManager.m32731F(this.f33801a).m32781q(groupInfo.getGroupId(), 1002)) {
            this.f33808h.setClickable(false);
        }
        if (m38527B()) {
            this.f33826z.setVisibility(8);
            this.f33805e.setVisibility(8);
        } else {
            this.f33826z.setVisibility(0);
            if (groupInfo.getOwner().equals(this.f33816p)) {
                this.f33807g.setOnCheckedChangeListener(this);
                this.f33807g.setVisibility(0);
                this.f33825y.setVisibility(8);
                if (C8717g0.m33287j1(groupInfo)) {
                    m38528C(groupInfo, op2);
                }
            } else {
                this.f33805e.setOnClickListener(this);
                this.f33807g.setVisibility(8);
                this.f33825y.setVisibility(0);
                if (C8717g0.m33287j1(groupInfo)) {
                    this.f33805e.setVisibility(0);
                } else {
                    this.f33805e.setVisibility(8);
                }
            }
        }
        this.f33790D.setVisibility(0);
    }

    /* renamed from: z */
    public void m38546z(ImInviteCodeInfo imInviteCodeInfo) {
        this.f33820t.setImageDrawable(new ColorDrawable(-1));
        String code2Url = imInviteCodeInfo.getCode2Url();
        int iM23592a = (int) C6514d.m23592a(this.f33801a, 202.0f);
        if (!TextUtils.isEmpty(code2Url)) {
            code2Url = ImageUrlBuilder.m98169l(code2Url).m98180k(iM23592a).m98171b();
        }
        C26119y.m106940p(getContext(), code2Url, this.f33820t);
        new SpannableString("使用超星客户端首页右上角的扫一扫").setSpan(new ForegroundColorSpan(-16737793), 2, 7, 33);
        this.f33821u.setText(imInviteCodeInfo.getInviteCode());
    }

    /* renamed from: E */
    public final void m38530E(boolean silent) {
        C6335d.m22919d().mo22935D("onMuteSBChange = " + silent);
        if (silent) {
            m38529D(true);
        } else {
            m38536K();
        }
    }

    /* renamed from: G */
    public final void m38532G(final String groupId, int silent) {
        C6335d.m22919d().m23008u().mo22909i("CMD_SILENT_TALK", "sendCmdMessage3=CMD_SILENT_TALK");
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28096d));
        eMMessageCreateSendMessage.setTo(groupId);
        eMMessageCreateSendMessage.setAttribute(NotificationCompat.GROUP_KEY_SILENT, silent);
        this.f33798L.postDelayed(new RunnableC10100f(eMMessageCreateSendMessage), 100L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC10110p interfaceC10110p;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f33809i) {
            m38534I();
        } else if (v11 == this.f33819s) {
            InterfaceC10110p interfaceC10110p2 = this.f33806f;
            if (interfaceC10110p2 != null) {
                interfaceC10110p2.mo34772s();
            }
        } else if (v11 == this.f33805e) {
            if (this.f33788B.booleanValue()) {
                this.f33787A.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.right_arrow, 0);
                this.f33788B = Boolean.valueOf(!this.f33788B.booleanValue());
                this.f33822v.setVisibility(8);
            } else {
                m38528C(this.f33814n, 1);
            }
        } else if (v11 == this.f33826z) {
            InterfaceC10110p interfaceC10110p3 = this.f33806f;
            if (interfaceC10110p3 != null) {
                interfaceC10110p3.mo34768h();
            }
        } else if (v11 == this.f33789C) {
            Intent intent = new Intent(this.f33801a, (Class<?>) WebAppViewerActivity.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m87228r2(this.f33814n.getGroupId(), 3));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setTitle("活动历史");
            intent.putExtra("webViewerParams", webViewerParams);
            getContext().startActivity(intent);
        } else if (v11 == this.f33790D) {
            AttChatGroup attChatGroup = new AttChatGroup();
            attChatGroup.setGroupId(this.f33814n.getGroupId());
            attChatGroup.setGroupName(this.f33824x.m33806G0(this.f33814n));
            attChatGroup.setInviteCode(this.f33823w.getInviteCode());
            attChatGroup.setListPic((ArrayList) this.f33824x.m33821K0(this.f33814n, new ArrayList()));
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(23);
            sourceData.setAttChatGroup(attChatGroup);
            C13449m.m51823M(this.f33801a, sourceData);
        } else {
            SwitchButton switchButton = this.f33807g;
            if (v11 == switchButton) {
                onCheckedChanged(switchButton, switchButton.isChecked());
            } else if (v11 == this.f33792F) {
                m38531F();
            } else if (v11 == this.f33791E) {
                m38535J();
            } else if (v11 == this.f33796J) {
                InterfaceC10110p interfaceC10110p4 = this.f33806f;
                if (interfaceC10110p4 != null) {
                    interfaceC10110p4.mo34762I();
                }
            } else if (v11 == this.f33800N && (interfaceC10110p = this.f33806f) != null) {
                interfaceC10110p.mo34763L();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: v */
    public final void m38542v(final String groupId, final JSONObject detail) {
        C6335d.m22919d().m23008u().mo22909i("CHAT_ROOM", "editQRCode...");
        this.f33824x.m33891l0(groupId, detail, new C10098d());
    }

    public ChatRoomDetailHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f33788B = Boolean.FALSE;
        this.f33797K = false;
        this.f33798L = new Handler();
        m38544x(context);
    }

    public ChatRoomDetailHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f33788B = Boolean.FALSE;
        this.f33797K = false;
        this.f33798L = new Handler();
        m38544x(context);
    }
}
