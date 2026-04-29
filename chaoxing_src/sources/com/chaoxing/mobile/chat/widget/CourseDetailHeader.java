package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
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
import androidx.lifecycle.Observer;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.view.DialogC7400c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.bean.ChatGroupPublicBean;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.ChatHistoryFileFragment;
import com.chaoxing.mobile.chat.p217ui.ChatRecordSearchActivity;
import com.chaoxing.mobile.chat.p217ui.CourseDetailFragment;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.p229ui.ClassTaskActivity;
import com.chaoxing.mobile.push.C20714f;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p693js.C35189c;
import p740le.C37442g;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseDetailHeader extends RelativeLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: L */
    public static final String f34036L = "CourseDetailHeader";

    /* renamed from: A */
    public Handler f34037A;

    /* renamed from: B */
    public LinearLayout f34038B;

    /* renamed from: C */
    public LinearLayout f34039C;

    /* renamed from: D */
    public TextView f34040D;

    /* renamed from: E */
    public TextView f34041E;

    /* renamed from: F */
    public View f34042F;

    /* renamed from: G */
    public View f34043G;

    /* renamed from: H */
    public CourseQrCode f34044H;

    /* renamed from: I */
    public boolean f34045I;

    /* renamed from: J */
    public ChatGroupPublicBean f34046J;

    /* renamed from: K */
    public boolean f34047K;

    /* renamed from: a */
    public Context f34048a;

    /* renamed from: b */
    public CourseDetailFragment f34049b;

    /* renamed from: c */
    public View f34050c;

    /* renamed from: d */
    public InterfaceC10150c f34051d;

    /* renamed from: e */
    public C35189c f34052e;

    /* renamed from: f */
    public EMGroup f34053f;

    /* renamed from: g */
    public String f34054g;

    /* renamed from: h */
    public C8768q1 f34055h;

    /* renamed from: i */
    public RelativeLayout f34056i;

    /* renamed from: j */
    public SwitchButton f34057j;

    /* renamed from: k */
    public ViewGroup f34058k;

    /* renamed from: l */
    public ViewGroup f34059l;

    /* renamed from: m */
    public TextView f34060m;

    /* renamed from: n */
    public SearchBar f34061n;

    /* renamed from: o */
    public ViewGroup f34062o;

    /* renamed from: p */
    public TextView f34063p;

    /* renamed from: q */
    public TextView f34064q;

    /* renamed from: r */
    public LinearLayout f34065r;

    /* renamed from: s */
    public TextView f34066s;

    /* renamed from: t */
    public TextView f34067t;

    /* renamed from: u */
    public TextView f34068u;

    /* renamed from: v */
    public ViewGroup f34069v;

    /* renamed from: w */
    public ViewGroup f34070w;

    /* renamed from: x */
    public ChatCourseInfo f34071x;

    /* renamed from: y */
    public Clazz f34072y;

    /* renamed from: z */
    public ExecutorService f34073z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.CourseDetailHeader$a */
    public class DialogInterfaceOnClickListenerC10148a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10148a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseDetailHeader.this.m38682f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.CourseDetailHeader$b */
    public class C10149b implements Observer<C32518b<DataModel<CourseQrCode>>> {
        public C10149b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseQrCode>> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseDetailHeader.this.f34047K = false;
                return;
            }
            if (apiResponse.m132376g()) {
                DataModel<CourseQrCode> dataModel = apiResponse.f125855c;
                if (dataModel != null) {
                    CourseDetailHeader.this.f34044H = dataModel.getData();
                    if (CourseDetailHeader.this.f34044H != null && CourseDetailHeader.this.f34041E != null) {
                        CourseDetailHeader.this.f34041E.setText(CourseDetailHeader.this.f34044H.getInvitecode());
                        return;
                    }
                    return;
                }
                return;
            }
            apiResponse.m132373d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.CourseDetailHeader$c */
    public interface InterfaceC10150c {
        /* renamed from: O5 */
        void mo36985O5();

        /* renamed from: T7 */
        void mo36989T7();

        /* renamed from: j5 */
        void mo36996j5();

        /* renamed from: m1 */
        void mo36998m1(ChatGroupPublicBean bean);

        /* renamed from: r3 */
        void mo36999r3();

        /* renamed from: s */
        void mo37000s();

        /* renamed from: v3 */
        void mo37001v3();
    }

    public CourseDetailHeader(Context context, CourseDetailFragment fragment, ExecutorService exec) {
        super(context);
        this.f34037A = new Handler();
        this.f34045I = false;
        this.f34049b = fragment;
        this.f34073z = exec;
        m38683g(context);
    }

    public void setTvGroupPublicContent(ChatGroupPublicBean bean) {
        String content;
        this.f34045I = true;
        this.f34046J = bean;
        if (this.f34066s != null) {
            if (bean != null) {
                content = bean.getContent();
                if (!TextUtils.isEmpty(bean.getTitle())) {
                    content = bean.getTitle();
                }
            } else {
                content = "";
            }
            this.f34066s.setText(TextUtils.isEmpty(content) ? "" : content);
            this.f34066s.setVisibility(TextUtils.isEmpty(content) ? 8 : 0);
        }
    }

    /* renamed from: f */
    public final void m38682f() {
        EMConversation conversation;
        EMGroup eMGroup = this.f34053f;
        String groupId = eMGroup != null ? eMGroup.getGroupId() : null;
        if (!TextUtils.isEmpty(groupId) && (conversation = EMClient.getInstance().chatManager().getConversation(groupId)) != null) {
            C6335d.m22919d().m23008u().mo22909i(f34036L, "deleteConversation clearChatRecord");
            if (this.f34053f != null) {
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

    /* renamed from: g */
    public final void m38683g(Context context) {
        this.f34048a = context;
        this.f34055h = C8768q1.m33733O0(context);
        this.f34052e = C35189c.m139842N(this.f34048a);
        this.f34050c = LayoutInflater.from(context).inflate(C8207R.layout.view_course_detail_header, (ViewGroup) null);
        addView(this.f34050c, new RelativeLayout.LayoutParams(-1, -2));
        m38685i(this.f34050c);
        this.f34054g = AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: i */
    public final void m38685i(View view) {
        SearchBar searchBar = (SearchBar) view.findViewById(C8207R.id.searchBar);
        this.f34061n = searchBar;
        searchBar.setVisibility(8);
        this.f34061n.setOnClickListener(this);
        this.f34062o = (ViewGroup) view.findViewById(C8207R.id.llCourseInfo);
        this.f34063p = (TextView) view.findViewById(C8207R.id.tv_course_name);
        this.f34064q = (TextView) view.findViewById(C8207R.id.tv_teacher_name);
        this.f34056i = (RelativeLayout) view.findViewById(C8207R.id.rlNoDisturbing);
        SwitchButton switchButton = (SwitchButton) view.findViewById(C8207R.id.cbNoDisturbing);
        this.f34057j = switchButton;
        switchButton.setOnCheckedChangeListener(this);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvClearChatRecord);
        this.f34067t = textView;
        textView.setOnClickListener(this);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tvReport);
        this.f34068u = textView2;
        textView2.setOnClickListener(this);
        this.f34058k = (ViewGroup) view.findViewById(C8207R.id.rl_coursehistory);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C8207R.id.course_class_manager);
        this.f34039C = linearLayout;
        linearLayout.setOnClickListener(this);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C8207R.id.rl_exam);
        this.f34059l = viewGroup;
        viewGroup.setOnClickListener(this);
        this.f34060m = (TextView) view.findViewById(C8207R.id.tvName);
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(C8207R.id.vgHistoryFile);
        this.f34069v = viewGroup2;
        viewGroup2.setOnClickListener(this);
        ViewGroup viewGroup3 = (ViewGroup) view.findViewById(C8207R.id.vgSearchChatRecord);
        this.f34070w = viewGroup3;
        viewGroup3.setOnClickListener(this);
        this.f34061n.setSearchText(getResources().getString(C8207R.string.pcenter_wechat_search_member));
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(C8207R.id.classes_info);
        this.f34038B = linearLayout2;
        linearLayout2.setVisibility(8);
        this.f34040D = (TextView) view.findViewById(C8207R.id.tv_classes_name);
        this.f34041E = (TextView) view.findViewById(C8207R.id.tv_classes_qrcode);
        View viewFindViewById = view.findViewById(C8207R.id.rl_qr_code);
        this.f34042F = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        View viewFindViewById2 = view.findViewById(C8207R.id.course_task);
        this.f34043G = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.f34043G.setVisibility(8);
    }

    /* renamed from: j */
    public final boolean m38686j() {
        ChatCourseInfo chatCourseInfo = this.f34071x;
        if (chatCourseInfo != null) {
            return chatCourseInfo.isTeacher() || C8717g0.m33261Z0(this.f34053f, AccountManager.m97946E().m97969F().getUid());
        }
        return false;
    }

    /* renamed from: k */
    public final void m38687k() {
        if (this.f34047K) {
            return;
        }
        this.f34047K = true;
        if (this.f34072y == null) {
            this.f34047K = false;
            return;
        }
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class);
        ChatCourseInfo chatCourseInfo = this.f34071x;
        interfaceC37478d.m154055A(chatCourseInfo != null ? chatCourseInfo.getCourseid() : "", this.f34072y.f23564id, "").observe(this.f34049b, new C10149b());
    }

    /* renamed from: l */
    public final void m38688l() {
        if (this.f34071x == null || this.f34072y == null) {
            return;
        }
        ClassTaskActivity.m48702c8(getContext(), this.f34072y.f23564id, this.f34071x.courseid, 2);
    }

    /* renamed from: n */
    public final void m38690n() {
        String groupId;
        Intent intent = new Intent(getContext(), (Class<?>) ChatRecordSearchActivity.class);
        EMGroup eMGroup = this.f34053f;
        if (eMGroup != null) {
            groupId = eMGroup.getGroupId();
            intent.putExtra("searchByMember", true);
        } else {
            groupId = null;
        }
        intent.putExtra("conversationId", groupId);
        intent.putExtra("chatCourseInfo", this.f34071x);
        intent.putExtra(C10883e.f36843a, C10883e.f36873p);
        getContext().startActivity(intent);
    }

    /* renamed from: o */
    public void m38691o(final EMGroup groupInfo, final ChatCourseInfo courseInfo, final Clazz clazz) {
        if (groupInfo == null) {
            return;
        }
        this.f34071x = courseInfo;
        this.f34072y = clazz;
        this.f34061n.setVisibility(0);
        this.f34053f = groupInfo;
        this.f34057j.setChecked(C20714f.m81890t(groupInfo.getGroupId()));
        if (ConversationFolderManager.m32731F(this.f34048a).m32781q(groupInfo.getGroupId(), 1002)) {
            this.f34057j.setClickable(false);
        }
        if (clazz != null) {
            if (courseInfo == null || TextUtils.isEmpty(courseInfo.getClazzName())) {
                this.f34040D.setText(clazz.name);
            } else {
                this.f34040D.setText(courseInfo.getClazzName());
            }
            CourseQrCode courseQrCode = this.f34044H;
            if (courseQrCode != null) {
                this.f34041E.setText(courseQrCode.getInvitecode());
            } else {
                m38687k();
            }
            this.f34038B.setVisibility(0);
            this.f34043G.setVisibility(0);
        } else {
            this.f34038B.setVisibility(8);
            this.f34043G.setVisibility(8);
        }
        if (courseInfo == null) {
            this.f34062o.setVisibility(8);
            return;
        }
        this.f34062o.setVisibility(0);
        this.f34063p.setText(courseInfo.getCoursename());
        this.f34064q.setText(courseInfo.getTeacherfactor());
        if (m38686j()) {
            this.f34062o.setVisibility(8);
            this.f34038B.setVisibility(0);
            this.f34039C.setVisibility(0);
            this.f34043G.setVisibility(0);
        } else {
            this.f34038B.setVisibility(8);
            this.f34043G.setVisibility(8);
            this.f34039C.setVisibility(8);
        }
        m38684h();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        EMGroup eMGroup;
        if (buttonView != this.f34057j || (eMGroup = this.f34053f) == null) {
            return;
        }
        C20714f.m81872K(eMGroup.getGroupId(), this.f34057j.isChecked(), true);
    }

    /* renamed from: p */
    public final void m38692p() {
        if (this.f34071x == null || this.f34044H == null) {
            return;
        }
        Course course = new Course();
        course.f23564id = this.f34071x.getCourseid();
        course.teacherfactor = this.f34071x.getTeacherfactor();
        course.name = this.f34071x.getCoursename();
        course.imageurl = this.f34071x.getImageUrl();
        course.classscore = this.f34071x.getClassscore();
        DialogC7400c dialogC7400c = new DialogC7400c(getContext());
        dialogC7400c.m27486p(this.f34044H);
        dialogC7400c.m27495y(this.f34072y.f23564id);
        dialogC7400c.m27494x(this.f34072y.name);
        dialogC7400c.m27496z(course);
        dialogC7400c.m27479A(course.name);
        dialogC7400c.m27481C(true);
        dialogC7400c.m27482D(false);
        dialogC7400c.show();
    }

    /* renamed from: q */
    public final void m38693q() {
        CustomerDialog customerDialog = new CustomerDialog(this.f34048a);
        customerDialog.m24858C("确认要清空？").m24867L(C8207R.string.ok_button, new DialogInterfaceOnClickListenerC10148a()).m24862G(C8207R.string.cancel, null);
        customerDialog.show();
    }

    /* renamed from: r */
    public final void m38694r() {
        if (CommonUtils.isFastClick(300L) || this.f34053f == null) {
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) ChatHistoryFileFragment.class);
        intent.putExtra("chatId", this.f34053f.getGroupId());
        intent.putExtra("isOwner", this.f34053f.getOwner().equals(this.f34054g));
        if (this.f34053f.getAdminList() != null) {
            intent.putExtra("isAdmin", this.f34053f.getAdminList().contains(this.f34054g));
        }
        C37442g.m153804b(getContext(), intent);
    }

    /* renamed from: s */
    public void m38695s(boolean hideQrCode) {
        if (hideQrCode) {
            this.f34042F.setOnClickListener(null);
            this.f34042F.setVisibility(8);
        } else {
            this.f34042F.setOnClickListener(this);
            this.f34042F.setVisibility(0);
        }
    }

    public void setCourseDetailHeaderListener(InterfaceC10150c courseDetailHeaderListener) {
        this.f34051d = courseDetailHeaderListener;
    }

    public void setIsNoDisturbing(String conversationId) {
        SwitchButton switchButton = this.f34057j;
        if (switchButton != null) {
            switchButton.setChecked(C20714f.m81890t(conversationId));
        }
    }

    /* renamed from: h */
    public final void m38684h() {
        try {
            View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_group_public_item, (ViewGroup) null);
            View viewInflate2 = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_line_magin_left_12dp, (ViewGroup) null);
            this.f34065r = (LinearLayout) viewInflate.findViewById(C8207R.id.llGroupPublic);
            this.f34066s = (TextView) viewInflate.findViewById(C8207R.id.tvGroupPublicContent);
            this.f34065r.setOnClickListener(this);
            ViewGroup viewGroup = this.f34062o;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                this.f34062o.addView(viewInflate2, 3);
                this.f34062o.addView(this.f34065r, 4);
                return;
            }
            LinearLayout linearLayout = this.f34038B;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                this.f34038B.addView(this.f34065r, 2);
                this.f34038B.addView(viewInflate2, 3);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: m */
    public final CourseQrCode m38689m(String rawData) {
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

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 != this.f34057j) {
            if (v11 == this.f34058k) {
                InterfaceC10150c interfaceC10150c = this.f34051d;
                if (interfaceC10150c != null) {
                    interfaceC10150c.mo36996j5();
                }
            } else if (v11 == this.f34039C) {
                InterfaceC10150c interfaceC10150c2 = this.f34051d;
                if (interfaceC10150c2 != null) {
                    interfaceC10150c2.mo37001v3();
                }
            } else if (v11 == this.f34059l) {
                InterfaceC10150c interfaceC10150c3 = this.f34051d;
                if (interfaceC10150c3 != null) {
                    interfaceC10150c3.mo36985O5();
                }
            } else if (v11 == this.f34061n) {
                InterfaceC10150c interfaceC10150c4 = this.f34051d;
                if (interfaceC10150c4 != null) {
                    interfaceC10150c4.mo37000s();
                }
            } else if (v11 == this.f34067t) {
                m38693q();
            } else if (v11 == this.f34070w) {
                m38690n();
            } else if (v11 == this.f34069v) {
                m38694r();
            } else if (v11 == this.f34068u) {
                InterfaceC10150c interfaceC10150c5 = this.f34051d;
                if (interfaceC10150c5 != null) {
                    interfaceC10150c5.mo36999r3();
                }
            } else if (v11 == this.f34040D) {
                CourseDetailFragment courseDetailFragment = this.f34049b;
                if (courseDetailFragment != null) {
                    courseDetailFragment.m36988S9();
                }
            } else if (v11 == this.f34042F) {
                if (this.f34044H == null) {
                    m38687k();
                } else {
                    m38692p();
                }
            } else if (v11 == this.f34043G) {
                m38688l();
            } else if (v11 == this.f34065r) {
                if (!this.f34045I) {
                    C6518a.m23606k(getContext(), getContext().getString(C8207R.string.pcenter_wechat_group_toast_public_loading)).m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else {
                    InterfaceC10150c interfaceC10150c6 = this.f34051d;
                    if (interfaceC10150c6 != null) {
                        interfaceC10150c6.mo36998m1(this.f34046J);
                    }
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public CourseDetailHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f34037A = new Handler();
        this.f34045I = false;
        m38683g(context);
    }

    public CourseDetailHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f34037A = new Handler();
        this.f34045I = false;
        m38683g(context);
    }
}
