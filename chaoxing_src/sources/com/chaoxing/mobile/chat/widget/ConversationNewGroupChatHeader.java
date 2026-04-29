package com.chaoxing.mobile.chat.widget;

import android.content.ClipData;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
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
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ImInviteCodeInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.hyphenate.chat.EMGroup;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p540e9.C32778a;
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
public class ConversationNewGroupChatHeader extends RelativeLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public Context f33945a;

    /* renamed from: b */
    public View f33946b;

    /* renamed from: c */
    public RelativeLayout f33947c;

    /* renamed from: d */
    public InterfaceC10136g f33948d;

    /* renamed from: e */
    public SwitchButton f33949e;

    /* renamed from: f */
    public ViewGroup f33950f;

    /* renamed from: g */
    public TextView f33951g;

    /* renamed from: h */
    public C35189c f33952h;

    /* renamed from: i */
    public EMGroup f33953i;

    /* renamed from: j */
    public String f33954j;

    /* renamed from: k */
    public ImageView f33955k;

    /* renamed from: l */
    public TextView f33956l;

    /* renamed from: m */
    public TextView f33957m;

    /* renamed from: n */
    public View f33958n;

    /* renamed from: o */
    public ImInviteCodeInfo f33959o;

    /* renamed from: p */
    public C8768q1 f33960p;

    /* renamed from: q */
    public ViewGroup f33961q;

    /* renamed from: r */
    public Boolean f33962r;

    /* renamed from: s */
    public TextView f33963s;

    /* renamed from: t */
    public ChatCourseInfo f33964t;

    /* renamed from: u */
    public String f33965u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewGroupChatHeader$a */
    public class C10130a implements Observer<C32518b<DataModel<CourseQrCode>>> {
        public C10130a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseQrCode>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<CourseQrCode> dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getData() != null) {
                        CourseQrCode data = apiResponse.f125855c.getData();
                        ConversationNewGroupChatHeader.this.f33955k.setImageDrawable(new ColorDrawable(-1));
                        String cls2dbcurl = data.getCls2dbcurl();
                        int iM23592a = (int) C6514d.m23592a(ConversationNewGroupChatHeader.this.f33945a, 202.0f);
                        if (!TextUtils.isEmpty(cls2dbcurl)) {
                            cls2dbcurl = ImageUrlBuilder.m98169l(cls2dbcurl).m98180k(iM23592a).m98171b();
                        }
                        ConversationNewGroupChatHeader.this.f33965u = data.getInvitecode();
                        C26119y.m106940p(ConversationNewGroupChatHeader.this.getContext(), cls2dbcurl, ConversationNewGroupChatHeader.this.f33955k);
                        ConversationNewGroupChatHeader.this.f33956l.setText(data.getInvitecode());
                        ConversationNewGroupChatHeader.this.f33958n.setVisibility(0);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewGroupChatHeader$b */
    public class C10131b implements InterfaceC40499d<TData<ImInviteCodeInfo>> {
        public C10131b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ImInviteCodeInfo> imInviteCodeInfoTData) {
            int expire;
            if (imInviteCodeInfoTData == null) {
                ConversationNewGroupChatHeader.this.setGroupQRCode(false);
                ConversationNewGroupChatHeader.this.f33958n.setVisibility(8);
                return;
            }
            if (imInviteCodeInfoTData.getResult() == 1) {
                ConversationNewGroupChatHeader.this.f33959o = imInviteCodeInfoTData.getData();
                if (ConversationNewGroupChatHeader.this.f33959o != null) {
                    ConversationNewGroupChatHeader conversationNewGroupChatHeader = ConversationNewGroupChatHeader.this;
                    conversationNewGroupChatHeader.f33965u = conversationNewGroupChatHeader.f33959o.getInviteCode();
                }
                expire = ConversationNewGroupChatHeader.this.f33959o.getExpire();
                if (expire == 0) {
                    ConversationNewGroupChatHeader.this.setGroupQRCode(true);
                    ConversationNewGroupChatHeader.this.f33958n.setVisibility(0);
                    ConversationNewGroupChatHeader.this.f33962r = Boolean.valueOf(!r6.f33962r.booleanValue());
                    ConversationNewGroupChatHeader conversationNewGroupChatHeader2 = ConversationNewGroupChatHeader.this;
                    conversationNewGroupChatHeader2.m38624r(conversationNewGroupChatHeader2.f33959o);
                    ConversationNewGroupChatHeader.this.m38618l();
                    return;
                }
            } else {
                expire = 0;
            }
            ConversationNewGroupChatHeader.this.setGroupQRCode(false);
            ConversationNewGroupChatHeader.this.f33958n.setVisibility(8);
            if (expire == 1) {
                ConversationNewGroupChatHeader.this.m38618l();
                return;
            }
            String errorMsg = imInviteCodeInfoTData.getErrorMsg();
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "获取群二维码失败";
            }
            C6518a.m23606k(ConversationNewGroupChatHeader.this.f33945a, errorMsg).m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationNewGroupChatHeader.this.setGroupQRCode(false);
            ConversationNewGroupChatHeader.this.f33958n.setVisibility(8);
            C6518a.m23606k(ConversationNewGroupChatHeader.this.f33945a, throwable.getMessage()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewGroupChatHeader$c */
    public class C10132c implements InterfaceC40498c<TData<ImInviteCodeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f33968a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewGroupChatHeader$c$a */
        public class a extends C2815a<TData<ImInviteCodeInfo>> {
            public a() {
            }
        }

        public C10132c(final String val$url) {
            this.f33968a = val$url;
        }

        /* renamed from: a */
        public TData<ImInviteCodeInfo> m38631a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ImInviteCodeInfo> tData = null;
            try {
                String strM135959g = C33627c.m135959g(this.f33968a);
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
            TData<ImInviteCodeInfo> tDataM38631a = m38631a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM38631a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewGroupChatHeader$d */
    public class C10133d implements InterfaceC40499d<TData<ImInviteCodeInfo>> {
        public C10133d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ImInviteCodeInfo> imInviteCodeInfoTData) {
            if (imInviteCodeInfoTData == null) {
                ConversationNewGroupChatHeader.this.setGroupQRCode(true);
                ConversationNewGroupChatHeader.this.f33958n.setVisibility(0);
                C6518a.m23606k(ConversationNewGroupChatHeader.this.f33945a, "关闭群二维码失败").m23623s();
            } else {
                if (imInviteCodeInfoTData.getResult() != 1) {
                    ConversationNewGroupChatHeader.this.setGroupQRCode(true);
                    ConversationNewGroupChatHeader.this.f33958n.setVisibility(0);
                    String errorMsg = imInviteCodeInfoTData.getErrorMsg();
                    C6518a.m23606k(ConversationNewGroupChatHeader.this.f33945a, TextUtils.isEmpty(errorMsg) ? "关闭群二维码失败" : errorMsg).m23623s();
                    return;
                }
                ConversationNewGroupChatHeader.this.setGroupQRCode(false);
                ConversationNewGroupChatHeader.this.f33958n.setVisibility(8);
                ConversationNewGroupChatHeader.this.m38618l();
                ConversationNewGroupChatHeader.this.f33962r = Boolean.valueOf(!r5.f33962r.booleanValue());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationNewGroupChatHeader.this.setGroupQRCode(true);
            ConversationNewGroupChatHeader.this.f33958n.setVisibility(0);
            C6518a.m23606k(ConversationNewGroupChatHeader.this.f33945a, throwable.getMessage()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewGroupChatHeader$e */
    public class C10134e implements InterfaceC40498c<TData<ImInviteCodeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f33972a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewGroupChatHeader$e$a */
        public class a extends C2815a<TData<ImInviteCodeInfo>> {
            public a() {
            }
        }

        public C10134e(final String val$url) {
            this.f33972a = val$url;
        }

        /* renamed from: a */
        public TData<ImInviteCodeInfo> m38633a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ImInviteCodeInfo> tData = null;
            try {
                String strM135959g = C33627c.m135959g(this.f33972a);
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
            TData<ImInviteCodeInfo> tDataM38633a = m38633a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM38633a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewGroupChatHeader$f */
    public class C10135f extends C26058b {
        public C10135f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewGroupChatHeader$g */
    public interface InterfaceC10136g {
        /* renamed from: h */
        void mo36217h();
    }

    public ConversationNewGroupChatHeader(Context context) {
        super(context);
        this.f33962r = Boolean.FALSE;
        m38622p(context);
    }

    public void setGroupData(final EMGroup groupInfo) {
        m38628v(groupInfo, 0);
        this.f33950f.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGroupQRCode(boolean checked) {
        this.f33949e.setOnCheckedChangeListener(null);
        this.f33949e.setChecked(checked);
        this.f33949e.setOnCheckedChangeListener(this);
    }

    public String getInviteCode() {
        TextView textView = this.f33956l;
        if (textView == null) {
            return null;
        }
        return textView.getText().toString().trim();
    }

    /* renamed from: l */
    public final void m38618l() {
        JSONObject jSONObject;
        if (C8717g0.m33287j1(this.f33953i) == this.f33949e.isChecked()) {
            return;
        }
        String description = this.f33953i.getDescription();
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
            if (this.f33949e.isChecked()) {
                jSONObject.put("showQRCode", 1);
            } else {
                jSONObject.put("showQRCode", 0);
            }
            m38620n(this.f33953i.getGroupId(), jSONObject);
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: m */
    public final void m38619m() {
        String str = this.f33965u;
        if (C33960f.m137127c(str)) {
            return;
        }
        C32778a.m133243c(getContext()).m133251i(ClipData.newPlainText(null, str));
        C6518a.m23605j(getContext(), C8207R.string.mine_invite_code_copied).m23623s();
    }

    /* renamed from: n */
    public final void m38620n(final String groupId, final JSONObject detail) {
        this.f33960p.m33891l0(groupId, detail, new C10135f());
    }

    /* renamed from: o */
    public final void m38621o() {
        if (this.f33959o == null) {
            return;
        }
        C40496a.m164887c().mo31222a(new C10134e(C21883s.m87244s3(this.f33953i.getGroupId(), this.f33959o.getInviteCode(), 1000L))).mo31204a((LifecycleOwner) this.f33945a, new C10133d());
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        SwitchButton switchButton = this.f33949e;
        if (buttonView == switchButton) {
            if (switchButton.isChecked()) {
                m38627u(this.f33953i, 0);
            } else {
                this.f33958n.setVisibility(8);
                m38621o();
            }
        }
    }

    /* renamed from: p */
    public void m38622p(Context context) {
        this.f33945a = context;
        this.f33960p = C8768q1.m33733O0(context);
        this.f33952h = C35189c.m139842N(this.f33945a);
        this.f33946b = LayoutInflater.from(context).inflate(C8207R.layout.view_conversation_new_grouo_chat_header, (ViewGroup) null);
        addView(this.f33946b, new RelativeLayout.LayoutParams(-1, -2));
        m38625s(this.f33946b);
        this.f33954j = AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: q */
    public final void m38623q(final EMGroup groupInfo, int op2) {
        if (groupInfo == null) {
            return;
        }
        this.f33950f.setVisibility(0);
        this.f33953i = groupInfo;
        boolean zM33757l1 = C8768q1.m33757l1(groupInfo);
        boolean zM33775t1 = C8768q1.m33775t1(groupInfo);
        if (!zM33775t1 && (!zM33757l1 || groupInfo.getOwner().equals(this.f33954j) || C8717g0.m33261Z0(groupInfo, this.f33954j))) {
            this.f33961q.setVisibility(0);
        }
        if (zM33775t1) {
            this.f33947c.setVisibility(8);
            return;
        }
        if (!groupInfo.getOwner().equals(this.f33954j) && !C8717g0.m33261Z0(groupInfo, this.f33954j)) {
            this.f33947c.setOnClickListener(this);
            this.f33949e.setVisibility(8);
            if (C8717g0.m33287j1(groupInfo)) {
                this.f33947c.setVisibility(0);
                return;
            } else {
                this.f33947c.setVisibility(8);
                return;
            }
        }
        this.f33949e.setOnCheckedChangeListener(this);
        this.f33949e.setVisibility(0);
        if (C8717g0.m33287j1(groupInfo)) {
            if (!zM33757l1) {
                m38627u(groupInfo, op2);
                return;
            }
            this.f33963s.setText("班级邀请码:");
            this.f33947c.setVisibility(8);
            m38626t();
        }
    }

    /* renamed from: r */
    public void m38624r(ImInviteCodeInfo imInviteCodeInfo) {
        if (imInviteCodeInfo == null) {
            return;
        }
        this.f33955k.setImageDrawable(new ColorDrawable(-1));
        String code2Url = imInviteCodeInfo.getCode2Url();
        int iM23592a = (int) C6514d.m23592a(this.f33945a, 202.0f);
        if (!TextUtils.isEmpty(code2Url)) {
            code2Url = ImageUrlBuilder.m98169l(code2Url).m98180k(iM23592a).m98171b();
        }
        C26119y.m106940p(getContext(), code2Url, this.f33955k);
        new SpannableString("使用超星客户端首页右上角的扫一扫").setSpan(new ForegroundColorSpan(-16737793), 2, 7, 33);
        this.f33956l.setText(imInviteCodeInfo.getInviteCode());
        this.f33957m.setText(imInviteCodeInfo.getExpireTimeText());
    }

    /* renamed from: s */
    public void m38625s(View view) {
        this.f33947c = (RelativeLayout) view.findViewById(C8207R.id.rlGroupQRCode);
        this.f33949e = (SwitchButton) view.findViewById(C8207R.id.cbGroupQRCode);
        this.f33961q = (ViewGroup) view.findViewById(C8207R.id.rlAddMember);
        this.f33950f = (ViewGroup) view.findViewById(C8207R.id.rlGroupMember);
        this.f33951g = (TextView) view.findViewById(C8207R.id.tvMemberLable);
        this.f33956l = (TextView) view.findViewById(C8207R.id.tvInviteCode);
        this.f33957m = (TextView) view.findViewById(C8207R.id.tvQRCodeInstructions);
        this.f33955k = (ImageView) view.findViewById(C8207R.id.ivGroupQRCode);
        this.f33958n = view.findViewById(C8207R.id.vgGroupQRCodeDetail);
        this.f33961q.setOnClickListener(this);
        this.f33963s = (TextView) view.findViewById(C8207R.id.tvInviteCodeLabel);
        findViewById(C8207R.id.iv_copy).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConversationNewGroupChatHeader.m38607a(this.f34854a, view2);
            }
        });
    }

    public void setChatCourseInfo(ChatCourseInfo chatCourseInfo) {
        this.f33964t = chatCourseInfo;
    }

    public void setGroupInfoHeaderListener(InterfaceC10136g groupInfoHeaderListener) {
        this.f33948d = groupInfoHeaderListener;
    }

    /* renamed from: t */
    public final void m38626t() {
        if (this.f33964t == null) {
            return;
        }
        ((InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154055A(this.f33964t.getCourseid(), this.f33964t.getClassid(), "").observe((LifecycleOwner) getContext(), new C10130a());
    }

    /* renamed from: u */
    public final void m38627u(final EMGroup groupInfo, int op2) {
        ContactPersonInfo contactPersonInfoM139874Q;
        ArrayList arrayList = new ArrayList(groupInfo.getAdminList());
        arrayList.addAll(groupInfo.getMembers());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                contactPersonInfoM139874Q = this.f33952h.m139874Q((String) it.next());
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
            C40496a.m164887c().mo31222a(new C10132c(C21883s.m87288v2(groupInfo.getGroupId(), this.f33960p.m33806G0(groupInfo), arrayList2, 0))).mo31204a((LifecycleOwner) this.f33945a, new C10131b());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: v */
    public void m38628v(final EMGroup groupInfo, int op2) {
        if (groupInfo == null) {
            return;
        }
        m38623q(groupInfo, op2);
    }

    /* renamed from: a */
    public static /* synthetic */ void m38607a(ConversationNewGroupChatHeader conversationNewGroupChatHeader, View view) {
        conversationNewGroupChatHeader.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        conversationNewGroupChatHeader.m38619m();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f33947c) {
            if (this.f33962r.booleanValue()) {
                this.f33962r = Boolean.valueOf(!this.f33962r.booleanValue());
                this.f33958n.setVisibility(8);
            } else {
                m38627u(this.f33953i, 1);
            }
        } else if (v11 == this.f33961q) {
            InterfaceC10136g interfaceC10136g = this.f33948d;
            if (interfaceC10136g != null) {
                interfaceC10136g.mo36217h();
            }
        } else {
            SwitchButton switchButton = this.f33949e;
            if (v11 == switchButton) {
                onCheckedChanged(switchButton, switchButton.isChecked());
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public ConversationNewGroupChatHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f33962r = Boolean.FALSE;
        m38622p(context);
    }

    public ConversationNewGroupChatHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f33962r = Boolean.FALSE;
        m38622p(context);
    }
}
