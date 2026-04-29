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
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ImInviteCodeInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.widget.DialogC10223k;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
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
import org.json.JSONArray;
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
public class ConversationNewInfoHeader extends RelativeLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public Context f33976a;

    /* renamed from: b */
    public View f33977b;

    /* renamed from: c */
    public RelativeLayout f33978c;

    /* renamed from: d */
    public InterfaceC10143g f33979d;

    /* renamed from: e */
    public SwitchButton f33980e;

    /* renamed from: f */
    public ViewGroup f33981f;

    /* renamed from: g */
    public TextView f33982g;

    /* renamed from: h */
    public C35189c f33983h;

    /* renamed from: i */
    public EMGroup f33984i;

    /* renamed from: j */
    public String f33985j;

    /* renamed from: k */
    public ImageView f33986k;

    /* renamed from: l */
    public TextView f33987l;

    /* renamed from: m */
    public View f33988m;

    /* renamed from: n */
    public ImInviteCodeInfo f33989n;

    /* renamed from: o */
    public C8768q1 f33990o;

    /* renamed from: p */
    public ViewGroup f33991p;

    /* renamed from: q */
    public ViewGroup f33992q;

    /* renamed from: r */
    public Boolean f33993r;

    /* renamed from: s */
    public TextView f33994s;

    /* renamed from: t */
    public ChatCourseInfo f33995t;

    /* renamed from: u */
    public String f33996u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewInfoHeader$a */
    public class C10137a implements Observer<C32518b<DataModel<CourseQrCode>>> {
        public C10137a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseQrCode>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<CourseQrCode> dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getData() != null) {
                        CourseQrCode data = apiResponse.f125855c.getData();
                        ConversationNewInfoHeader.this.f33986k.setImageDrawable(new ColorDrawable(-1));
                        String cls2dbcurl = data.getCls2dbcurl();
                        int iM23592a = (int) C6514d.m23592a(ConversationNewInfoHeader.this.f33976a, 202.0f);
                        if (!TextUtils.isEmpty(cls2dbcurl)) {
                            cls2dbcurl = ImageUrlBuilder.m98169l(cls2dbcurl).m98180k(iM23592a).m98171b();
                        }
                        ConversationNewInfoHeader.this.f33996u = data.getInvitecode();
                        C26119y.m106940p(ConversationNewInfoHeader.this.getContext(), cls2dbcurl, ConversationNewInfoHeader.this.f33986k);
                        ConversationNewInfoHeader.this.f33987l.setText(data.getInvitecode());
                        ConversationNewInfoHeader.this.f33988m.setVisibility(0);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewInfoHeader$b */
    public class C10138b implements InterfaceC40499d<TData<ImInviteCodeInfo>> {
        public C10138b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ImInviteCodeInfo> imInviteCodeInfoTData) {
            int expire;
            if (imInviteCodeInfoTData == null) {
                ConversationNewInfoHeader.this.setGroupQRCode(false);
                ConversationNewInfoHeader.this.f33988m.setVisibility(8);
                return;
            }
            if (imInviteCodeInfoTData.getResult() == 1) {
                ConversationNewInfoHeader.this.f33989n = imInviteCodeInfoTData.getData();
                if (ConversationNewInfoHeader.this.f33989n != null) {
                    ConversationNewInfoHeader conversationNewInfoHeader = ConversationNewInfoHeader.this;
                    conversationNewInfoHeader.f33996u = conversationNewInfoHeader.f33989n.getInviteCode();
                }
                expire = ConversationNewInfoHeader.this.f33989n.getExpire();
                if (expire == 0) {
                    ConversationNewInfoHeader.this.setGroupQRCode(true);
                    ConversationNewInfoHeader.this.f33988m.setVisibility(0);
                    ConversationNewInfoHeader.this.f33993r = Boolean.valueOf(!r6.f33993r.booleanValue());
                    ConversationNewInfoHeader conversationNewInfoHeader2 = ConversationNewInfoHeader.this;
                    conversationNewInfoHeader2.m38653t(conversationNewInfoHeader2.f33989n);
                    ConversationNewInfoHeader.this.m38647n();
                    return;
                }
            } else {
                expire = 0;
            }
            ConversationNewInfoHeader.this.setGroupQRCode(false);
            ConversationNewInfoHeader.this.f33988m.setVisibility(8);
            if (expire == 1) {
                ConversationNewInfoHeader.this.m38647n();
                return;
            }
            String errorMsg = imInviteCodeInfoTData.getErrorMsg();
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "获取群二维码失败";
            }
            C6518a.m23606k(ConversationNewInfoHeader.this.f33976a, errorMsg).m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationNewInfoHeader.this.setGroupQRCode(false);
            ConversationNewInfoHeader.this.f33988m.setVisibility(8);
            C6518a.m23606k(ConversationNewInfoHeader.this.f33976a, throwable.getMessage()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewInfoHeader$c */
    public class C10139c implements InterfaceC40498c<TData<ImInviteCodeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f33999a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewInfoHeader$c$a */
        public class a extends C2815a<TData<ImInviteCodeInfo>> {
            public a() {
            }
        }

        public C10139c(final String val$url) {
            this.f33999a = val$url;
        }

        /* renamed from: a */
        public TData<ImInviteCodeInfo> m38662a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ImInviteCodeInfo> tData = null;
            try {
                String strM135959g = C33627c.m135959g(this.f33999a);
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
            TData<ImInviteCodeInfo> tDataM38662a = m38662a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM38662a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewInfoHeader$d */
    public class C10140d implements InterfaceC40499d<TData<ImInviteCodeInfo>> {
        public C10140d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ImInviteCodeInfo> imInviteCodeInfoTData) {
            if (imInviteCodeInfoTData == null) {
                ConversationNewInfoHeader.this.setGroupQRCode(true);
                ConversationNewInfoHeader.this.f33988m.setVisibility(0);
                C6518a.m23606k(ConversationNewInfoHeader.this.f33976a, "关闭群二维码失败").m23623s();
            } else {
                if (imInviteCodeInfoTData.getResult() != 1) {
                    ConversationNewInfoHeader.this.setGroupQRCode(true);
                    ConversationNewInfoHeader.this.f33988m.setVisibility(0);
                    String errorMsg = imInviteCodeInfoTData.getErrorMsg();
                    C6518a.m23606k(ConversationNewInfoHeader.this.f33976a, TextUtils.isEmpty(errorMsg) ? "关闭群二维码失败" : errorMsg).m23623s();
                    return;
                }
                ConversationNewInfoHeader.this.setGroupQRCode(false);
                ConversationNewInfoHeader.this.f33988m.setVisibility(8);
                ConversationNewInfoHeader.this.m38647n();
                ConversationNewInfoHeader.this.f33993r = Boolean.valueOf(!r5.f33993r.booleanValue());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationNewInfoHeader.this.setGroupQRCode(true);
            ConversationNewInfoHeader.this.f33988m.setVisibility(0);
            C6518a.m23606k(ConversationNewInfoHeader.this.f33976a, throwable.getMessage()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewInfoHeader$e */
    public class C10141e implements InterfaceC40498c<TData<ImInviteCodeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f34003a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewInfoHeader$e$a */
        public class a extends C2815a<TData<ImInviteCodeInfo>> {
            public a() {
            }
        }

        public C10141e(final String val$url) {
            this.f34003a = val$url;
        }

        /* renamed from: a */
        public TData<ImInviteCodeInfo> m38664a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ImInviteCodeInfo> tData = null;
            try {
                String strM135959g = C33627c.m135959g(this.f34003a);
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
            TData<ImInviteCodeInfo> tDataM38664a = m38664a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM38664a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewInfoHeader$f */
    public class C10142f extends C26058b {
        public C10142f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationNewInfoHeader$g */
    public interface InterfaceC10143g {
        /* renamed from: h */
        void mo36266h();
    }

    public ConversationNewInfoHeader(Context context) {
        super(context);
        this.f33993r = Boolean.FALSE;
        m38651r(context);
    }

    public void setGroupData(final EMGroup groupInfo) {
        m38658y(groupInfo, 0);
        this.f33981f.setVisibility(8);
    }

    /* renamed from: b */
    public static /* synthetic */ void m38635b(ConversationNewInfoHeader conversationNewInfoHeader) {
        C8768q1 c8768q1M33733O0 = C8768q1.m33733O0(conversationNewInfoHeader.f33976a);
        AttChatGroup attChatGroup = new AttChatGroup();
        EMGroup eMGroup = conversationNewInfoHeader.f33984i;
        if (eMGroup != null) {
            attChatGroup.setGroupId(eMGroup.getGroupId());
        }
        attChatGroup.setGroupName(c8768q1M33733O0.m33806G0(conversationNewInfoHeader.f33984i));
        attChatGroup.setInviteCode(conversationNewInfoHeader.f33989n.getInviteCode());
        attChatGroup.setListPic((ArrayList) c8768q1M33733O0.m33821K0(conversationNewInfoHeader.f33984i, new ArrayList()));
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(23);
        sourceData.setAttChatGroup(attChatGroup);
        C13449m.m51823M(conversationNewInfoHeader.f33976a, sourceData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGroupQRCode(boolean checked) {
        this.f33980e.setOnCheckedChangeListener(null);
        this.f33980e.setChecked(checked);
        this.f33980e.setOnCheckedChangeListener(this);
    }

    /* renamed from: n */
    public final void m38647n() {
        JSONObject jSONObject;
        if (C8717g0.m33287j1(this.f33984i) == this.f33980e.isChecked()) {
            return;
        }
        String description = this.f33984i.getDescription();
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
            if (this.f33980e.isChecked()) {
                jSONObject.put("showQRCode", 1);
            } else {
                jSONObject.put("showQRCode", 0);
            }
            m38649p(this.f33984i.getGroupId(), jSONObject);
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: o */
    public final void m38648o() {
        String str = this.f33996u;
        if (C33960f.m137127c(str)) {
            return;
        }
        C32778a.m133243c(getContext()).m133251i(ClipData.newPlainText(null, str));
        C6518a.m23605j(getContext(), C8207R.string.mine_invite_code_copied).m23623s();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        SwitchButton switchButton = this.f33980e;
        if (buttonView == switchButton) {
            if (switchButton.isChecked()) {
                m38656w(this.f33984i, 0);
            } else {
                this.f33988m.setVisibility(8);
                m38650q();
            }
        }
    }

    /* renamed from: p */
    public final void m38649p(final String groupId, final JSONObject detail) {
        this.f33990o.m33891l0(groupId, detail, new C10142f());
    }

    /* renamed from: q */
    public final void m38650q() {
        if (this.f33989n == null) {
            return;
        }
        C40496a.m164887c().mo31222a(new C10141e(C21883s.m87244s3(this.f33984i.getGroupId(), this.f33989n.getInviteCode(), 1000L))).mo31204a((LifecycleOwner) this.f33976a, new C10140d());
    }

    /* renamed from: r */
    public void m38651r(Context context) {
        this.f33976a = context;
        this.f33990o = C8768q1.m33733O0(context);
        this.f33983h = C35189c.m139842N(this.f33976a);
        this.f33977b = LayoutInflater.from(context).inflate(C8207R.layout.view_conversation_new_info_header, (ViewGroup) null);
        addView(this.f33977b, new RelativeLayout.LayoutParams(-1, -2));
        m38654u(this.f33977b);
        this.f33985j = AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: s */
    public final void m38652s(final EMGroup groupInfo, int op2) {
        if (groupInfo == null) {
            return;
        }
        this.f33981f.setVisibility(0);
        this.f33984i = groupInfo;
        boolean zM33757l1 = C8768q1.m33757l1(groupInfo);
        boolean zM33775t1 = C8768q1.m33775t1(groupInfo);
        if (!zM33775t1 && (!zM33757l1 || groupInfo.getOwner().equals(this.f33985j) || C8717g0.m33261Z0(groupInfo, this.f33985j))) {
            this.f33992q.setVisibility(0);
        }
        if (zM33775t1) {
            this.f33978c.setVisibility(8);
            return;
        }
        if (!groupInfo.getOwner().equals(this.f33985j) && !C8717g0.m33261Z0(groupInfo, this.f33985j)) {
            this.f33978c.setOnClickListener(this);
            this.f33980e.setVisibility(8);
            this.f33991p.setVisibility(0);
            if (C8717g0.m33287j1(groupInfo)) {
                this.f33978c.setVisibility(0);
                return;
            } else {
                this.f33978c.setVisibility(8);
                return;
            }
        }
        this.f33980e.setOnCheckedChangeListener(this);
        this.f33980e.setVisibility(0);
        this.f33991p.setVisibility(0);
        if (C8717g0.m33287j1(groupInfo)) {
            if (!zM33757l1) {
                m38656w(groupInfo, op2);
                return;
            }
            this.f33994s.setText("班级邀请码:");
            this.f33978c.setVisibility(8);
            m38655v();
        }
    }

    public void setChatCourseInfo(ChatCourseInfo chatCourseInfo) {
        this.f33995t = chatCourseInfo;
    }

    public void setGroupInfoHeaderListener(InterfaceC10143g groupInfoHeaderListener) {
        this.f33979d = groupInfoHeaderListener;
    }

    /* renamed from: t */
    public void m38653t(ImInviteCodeInfo imInviteCodeInfo) {
        this.f33986k.setImageDrawable(new ColorDrawable(-1));
        String code2Url = imInviteCodeInfo.getCode2Url();
        int iM23592a = (int) C6514d.m23592a(this.f33976a, 202.0f);
        if (!TextUtils.isEmpty(code2Url)) {
            code2Url = ImageUrlBuilder.m98169l(code2Url).m98180k(iM23592a).m98171b();
        }
        C26119y.m106940p(getContext(), code2Url, this.f33986k);
        new SpannableString("使用超星客户端首页右上角的扫一扫").setSpan(new ForegroundColorSpan(-16737793), 2, 7, 33);
        this.f33987l.setText(imInviteCodeInfo.getInviteCode());
    }

    /* renamed from: u */
    public void m38654u(View view) {
        this.f33978c = (RelativeLayout) view.findViewById(C8207R.id.rlGroupQRCode);
        this.f33980e = (SwitchButton) view.findViewById(C8207R.id.cbGroupQRCode);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C8207R.id.llGroupQRCode);
        this.f33991p = viewGroup;
        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConversationNewInfoHeader.m38636c(this.f34458a, view2);
            }
        });
        this.f33992q = (ViewGroup) view.findViewById(C8207R.id.rlAddMember);
        this.f33981f = (ViewGroup) view.findViewById(C8207R.id.rlGroupMember);
        this.f33982g = (TextView) view.findViewById(C8207R.id.tvMemberLable);
        this.f33987l = (TextView) view.findViewById(C8207R.id.tvInviteCode);
        this.f33986k = (ImageView) view.findViewById(C8207R.id.ivGroupQRCode);
        this.f33988m = view.findViewById(C8207R.id.vgGroupQRCodeDetail);
        this.f33992q.setOnClickListener(this);
        this.f33994s = (TextView) view.findViewById(C8207R.id.tvInviteCodeLabel);
        findViewById(C8207R.id.llInviteCode).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConversationNewInfoHeader.m38634a(this.f34462a, view2);
            }
        });
    }

    /* renamed from: v */
    public final void m38655v() {
        if (this.f33995t == null) {
            return;
        }
        ((InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154055A(this.f33995t.getCourseid(), this.f33995t.getClassid(), "").observe((LifecycleOwner) getContext(), new C10137a());
    }

    /* renamed from: w */
    public final void m38656w(final EMGroup groupInfo, int op2) {
        ContactPersonInfo contactPersonInfoM139874Q;
        ArrayList arrayList = new ArrayList(groupInfo.getAdminList());
        arrayList.addAll(groupInfo.getMembers());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                contactPersonInfoM139874Q = this.f33983h.m139874Q((String) it.next());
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
            C40496a.m164887c().mo31222a(new C10139c(C21883s.m87288v2(groupInfo.getGroupId(), this.f33990o.m33806G0(groupInfo), arrayList2, 0))).mo31204a((LifecycleOwner) this.f33976a, new C10138b());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: y */
    public void m38658y(final EMGroup groupInfo, int op2) {
        if (groupInfo == null) {
            return;
        }
        m38652s(groupInfo, op2);
    }

    /* renamed from: z */
    public final void m38659z() {
        if (this.f33989n == null) {
            C6518a.m23606k(this.f33976a, "获取群二维码失败").m23623s();
            return;
        }
        DialogC10223k dialogC10223k = new DialogC10223k(getContext());
        dialogC10223k.mo39058l(this.f33989n, new DialogC10223k.e() { // from class: com.chaoxing.mobile.chat.widget.c0
            @Override // com.chaoxing.mobile.chat.widget.DialogC10223k.e
            /* renamed from: a */
            public final void mo38602a() {
                ConversationNewInfoHeader.m38635b(this.f34468a);
            }
        });
        dialogC10223k.show();
    }

    /* renamed from: a */
    public static /* synthetic */ void m38634a(ConversationNewInfoHeader conversationNewInfoHeader, View view) {
        conversationNewInfoHeader.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        conversationNewInfoHeader.m38648o();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m38636c(ConversationNewInfoHeader conversationNewInfoHeader, View view) {
        conversationNewInfoHeader.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        conversationNewInfoHeader.m38659z();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f33978c) {
            if (this.f33993r.booleanValue()) {
                this.f33993r = Boolean.valueOf(!this.f33993r.booleanValue());
                this.f33988m.setVisibility(8);
            } else {
                m38656w(this.f33984i, 1);
            }
        } else if (v11 == this.f33992q) {
            InterfaceC10143g interfaceC10143g = this.f33979d;
            if (interfaceC10143g != null) {
                interfaceC10143g.mo36266h();
            }
        } else {
            SwitchButton switchButton = this.f33980e;
            if (v11 == switchButton) {
                onCheckedChanged(switchButton, switchButton.isChecked());
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: x */
    public final CourseQrCode m38657x(String rawData) {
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

    public ConversationNewInfoHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f33993r = Boolean.FALSE;
        m38651r(context);
    }

    public ConversationNewInfoHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f33993r = Boolean.FALSE;
        m38651r(context);
    }
}
