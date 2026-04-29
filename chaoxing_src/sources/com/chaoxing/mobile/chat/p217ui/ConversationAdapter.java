package com.chaoxing.mobile.chat.p217ui;

import af.C0138e;
import af.C0139f;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.core.internal.view.SupportMenu;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.chaoxing.mobile.chat.bean.EmMessage;
import com.chaoxing.mobile.chat.bean.MessageSearchResult;
import com.chaoxing.mobile.chat.bean.SearchResultLabel;
import com.chaoxing.mobile.chat.manager.C8689b;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8745l3;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.chat.widget.ConversationAvatar2;
import com.chaoxing.mobile.chat.widget.ViewOnTouchListenerC10240s0;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.notify.C19065e;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import junit.framework.C35212b;
import okhttp3.HttpUrl;
import org.json.JSONException;
import org.json.JSONObject;
import p693js.C35189c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationAdapter extends BaseAdapter {

    /* renamed from: o */
    public static final String f30857o = "ConversationAdapter";

    /* renamed from: a */
    public Context f30858a;

    /* renamed from: b */
    public List<ConversationInfo> f30859b;

    /* renamed from: c */
    public InterfaceC9209c f30860c;

    /* renamed from: d */
    public InterfaceC9213g f30861d;

    /* renamed from: e */
    public InterfaceC9211e f30862e;

    /* renamed from: g */
    public C24207u f30864g;

    /* renamed from: h */
    public C24183b f30865h;

    /* renamed from: i */
    public ViewOnTouchListenerC10240s0 f30866i;

    /* renamed from: j */
    public List<FriendFlowerData> f30867j;

    /* renamed from: l */
    public String f30869l;

    /* renamed from: m */
    public C8768q1 f30870m;

    /* renamed from: n */
    public C8698c2 f30871n;

    /* renamed from: f */
    public boolean f30863f = false;

    /* renamed from: k */
    public List<Parcelable> f30868k = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        CONVERSATION,
        TAG,
        RECORD,
        NOTICE,
        EXPAND
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$a */
    public class C9207a extends ViewOnTouchListenerC10240s0 {
        public C9207a(Context context) {
            super(context);
        }

        @Override // com.chaoxing.mobile.chat.widget.ViewOnTouchListenerC10240s0, com.chaoxing.mobile.chat.widget.MsgCountView.InterfaceC10166d
        /* renamed from: a */
        public void mo35764a(ConversationInfo conversationInfo) {
            super.mo35764a(conversationInfo);
            InterfaceC9209c interfaceC9209c = ConversationAdapter.this.f30860c;
            if (interfaceC9209c != null) {
                interfaceC9209c.mo35774t6(conversationInfo);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$b */
    public class ViewOnClickListenerC9208b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f30873a;

        public ViewOnClickListenerC9208b(final int val$position) {
            this.f30873a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationAdapter conversationAdapter = ConversationAdapter.this;
            InterfaceC9209c interfaceC9209c = conversationAdapter.f30860c;
            if (interfaceC9209c != null) {
                interfaceC9209c.mo35768L3((Parcelable) conversationAdapter.getItem(this.f30873a));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$c */
    public interface InterfaceC9209c {
        /* renamed from: A2 */
        void mo35765A2(ConversationFolder folder);

        /* renamed from: A5 */
        void mo35766A5(ConversationInfo conversationInfo);

        /* renamed from: E7 */
        void mo35767E7(ConversationInfo conversationInfo);

        /* renamed from: L3 */
        void mo35768L3(Parcelable parcelable);

        /* renamed from: Q3 */
        void mo35769Q3(ConversationInfo conversationInfo);

        /* renamed from: d6 */
        void mo35770d6(ConversationInfo conversationInfo);

        /* renamed from: m2 */
        void mo35771m2(ConversationInfo conversationInfo);

        /* renamed from: n6 */
        void mo35772n6(ConversationInfo conversationInfo, boolean isMak);

        /* renamed from: t3 */
        void mo35773t3(ConversationInfo conversationInfo);

        /* renamed from: t6 */
        void mo35774t6(ConversationInfo conversationInfo);

        /* renamed from: z6 */
        void mo35775z6(ConversationInfo conversationInfo, boolean add);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$d */
    public class C9210d {

        /* renamed from: a */
        public View f30875a;

        /* renamed from: b */
        public ConversationAvatar2 f30876b;

        /* renamed from: c */
        public TextView f30877c;

        /* renamed from: d */
        public TextView f30878d;

        /* renamed from: e */
        public TextView f30879e;

        /* renamed from: f */
        public TextView f30880f;

        /* renamed from: g */
        public TextView f30881g;

        /* renamed from: h */
        public TextView f30882h;

        /* renamed from: i */
        public View f30883i;

        /* renamed from: j */
        public TextView f30884j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$d$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ MessageSearchResult f30886a;

            public a(final MessageSearchResult val$messageSearchResult) {
                this.f30886a = val$messageSearchResult;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (ConversationAdapter.this.f30861d != null) {
                    ConversationAdapter.this.f30861d.mo35795c(this.f30886a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$d$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ MessageSearchResult f30888a;

            public b(final MessageSearchResult val$messageSearchResult) {
                this.f30888a = val$messageSearchResult;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (ConversationAdapter.this.f30861d != null) {
                    ConversationAdapter.this.f30861d.mo35793a(this.f30888a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$d$c */
        public class c implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ MessageSearchResult f30890a;

            public c(final MessageSearchResult val$messageSearchResult) {
                this.f30890a = val$messageSearchResult;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (ConversationAdapter.this.f30861d != null) {
                    ConversationAdapter.this.f30861d.mo35794b(this.f30890a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C9210d(View convertView) {
            this.f30875a = C6783l.m24761k(convertView, C8207R.id.itemContainer);
            this.f30876b = (ConversationAvatar2) C6783l.m24761k(convertView, C8207R.id.iv_icon);
            this.f30877c = (TextView) C6783l.m24761k(convertView, C8207R.id.tvName);
            this.f30878d = (TextView) C6783l.m24761k(convertView, C8207R.id.tvSender);
            this.f30879e = (TextView) C6783l.m24761k(convertView, C8207R.id.tvContent);
            this.f30880f = (TextView) C6783l.m24761k(convertView, C8207R.id.tvTop);
            this.f30881g = (TextView) C6783l.m24761k(convertView, C8207R.id.tvEdit);
            this.f30882h = (TextView) C6783l.m24761k(convertView, C8207R.id.tvDelete);
            this.f30883i = C6783l.m24761k(convertView, C8207R.id.llTopTag);
            this.f30884j = (TextView) C6783l.m24761k(convertView, C8207R.id.tvTopTag);
        }

        /* renamed from: b */
        public final void m35777b(final MessageSearchResult messageSearchResult) {
            this.f30880f.setOnClickListener(new a(messageSearchResult));
            this.f30881g.setOnClickListener(new b(messageSearchResult));
            this.f30882h.setOnClickListener(new c(messageSearchResult));
        }

        /* renamed from: d */
        public final void m35779d(String content, int contentMaxWidth) {
            Paint paint = new Paint();
            paint.setTextSize(C6514d.m23595d(ConversationAdapter.this.f30858a, 13.0f));
            Rect rect = new Rect();
            paint.getTextBounds(content, 0, content.length(), rect);
            int iWidth = rect.width();
            int iIndexOf = content.indexOf(ConversationAdapter.this.f30869l);
            this.f30879e.setEllipsize(TextUtils.TruncateAt.END);
            if (contentMaxWidth >= iWidth || iIndexOf <= 2) {
                this.f30879e.setText(C22796u.m91476c(content, ConversationAdapter.this.f30869l));
                return;
            }
            String str = C35212b.f133044f + content.substring(iIndexOf - 2);
            paint.getTextBounds(str, 0, str.length(), rect);
            if (rect.width() >= contentMaxWidth) {
                this.f30879e.setText(C22796u.m91476c(str, ConversationAdapter.this.f30869l));
            } else {
                this.f30879e.setEllipsize(TextUtils.TruncateAt.START);
                this.f30879e.setText(C22796u.m91476c(content, ConversationAdapter.this.f30869l));
            }
        }

        /* renamed from: e */
        public final void m35780e() {
            float f11 = this.f30884j.getVisibility() == 0 ? 37 : 1;
            this.f30877c.setPadding(0, 0, (int) C6514d.m23592a(ConversationAdapter.this.f30858a, f11), 0);
            ((ViewGroup.MarginLayoutParams) this.f30883i.getLayoutParams()).leftMargin = (int) (-C6514d.m23592a(ConversationAdapter.this.f30858a, f11));
        }

        /* renamed from: f */
        public void m35781f(int showTopButtonStatus, boolean showEditButton, boolean showDelButton) {
            int i11;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f30875a.getLayoutParams();
            if (showTopButtonStatus == 1) {
                this.f30880f.getLayoutParams().width = (int) C6514d.m23592a(ConversationAdapter.this.f30858a, 56.0f);
                this.f30880f.setVisibility(0);
                i11 = 56;
            } else if (showTopButtonStatus == 2) {
                this.f30880f.getLayoutParams().width = (int) C6514d.m23592a(ConversationAdapter.this.f30858a, 86.0f);
                this.f30880f.setVisibility(0);
                i11 = 86;
            } else {
                this.f30880f.setVisibility(8);
                i11 = 0;
            }
            if (showEditButton) {
                i11 += 56;
                this.f30881g.setVisibility(0);
            } else {
                this.f30881g.setVisibility(8);
            }
            if (showDelButton) {
                i11 += 56;
                this.f30882h.setVisibility(0);
            } else {
                this.f30882h.setVisibility(8);
            }
            marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(this.f30875a.getContext(), i11)) - 1.0f);
            this.f30875a.setLayoutParams(marginLayoutParams);
        }

        /* renamed from: a */
        public final void m35776a(final MessageSearchResult messageSearchResult) {
            int i11;
            Context context;
            int i12;
            ConversationInfo conversationInfo = messageSearchResult.getConversationInfo();
            this.f30881g.setText(C8207R.string.move_resource);
            this.f30881g.setBackgroundResource(C8207R.color.color_commen_move);
            TextView textView = this.f30884j;
            int i13 = 0;
            if (conversationInfo.getTop() > 0) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView.setVisibility(i11);
            if (conversationInfo.getTop() > -2) {
                TextView textView2 = this.f30880f;
                if (conversationInfo.getTop() >= 0) {
                    context = ConversationAdapter.this.f30858a;
                    i12 = C8207R.string.pcenter_replyme_Unpin;
                } else {
                    context = ConversationAdapter.this.f30858a;
                    i12 = C8207R.string.pcenter_replyme_Top;
                }
                textView2.setText(context.getString(i12));
                if (conversationInfo.getTop() >= 0) {
                    i13 = 2;
                } else {
                    i13 = 1;
                }
            }
            m35781f(i13, true, true);
        }

        /* renamed from: c */
        public void m35778c(MessageSearchResult messageSearchResult) {
            int iconType = messageSearchResult.getIconType();
            if (iconType == 0) {
                String strM98171b = ImageUrlBuilder.m98169l(messageSearchResult.getPic()).m98180k(120).m98171b();
                messageSearchResult.setPic(strM98171b);
                this.f30876b.setImage(strM98171b);
                if (C22002o.m87784a().m87790f(ConversationAdapter.this.f30858a)) {
                    this.f30876b.setCoverResource(C25727R.drawable.bg_conversation_head_round_night);
                } else {
                    this.f30876b.setCoverResource(C8207R.drawable.bg_conversation_head_round_new);
                }
            } else if (iconType == 1) {
                this.f30876b.setImage(messageSearchResult.getListPic());
            } else if (iconType == 2) {
                this.f30876b.setImageResource(messageSearchResult.getImageResource());
            }
            this.f30877c.setText(messageSearchResult.getTitle());
            if (messageSearchResult.getListMsg().size() > 1) {
                this.f30878d.setVisibility(8);
                this.f30879e.setTextColor(ConversationAdapter.this.f30858a.getResources().getColor(C8207R.color.blue_0099ff));
                this.f30879e.setText(ConversationAdapter.this.f30858a.getString(C8207R.string.message_tip_related_to, Integer.valueOf(messageSearchResult.getListMsg().size())));
            } else {
                this.f30879e.setTextColor(ConversationAdapter.this.f30858a.getResources().getColor(C8207R.color.color_333333));
                int conversationType = messageSearchResult.getConversationType();
                EmMessage emMessage = messageSearchResult.getListMsg().get(0);
                String message = ((EMTextMessageBody) emMessage.getEMMessage().getBody()).getMessage();
                ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(ConversationAdapter.this.f30858a).m139874Q(emMessage.getFrom());
                int width = (int) (C6515e.m23597b(C6515e.m23600e(ConversationAdapter.this.f30858a)).getWidth() - C6514d.m23592a(ConversationAdapter.this.f30858a, 80.0f));
                String uid = AccountManager.m97946E().m97969F().getUid();
                if ((conversationType != 0 || TextUtils.equals(uid, emMessage.getFrom())) && contactPersonInfoM139874Q != null && !TextUtils.isEmpty(contactPersonInfoM139874Q.getShowName())) {
                    this.f30878d.setVisibility(0);
                    this.f30878d.setText(contactPersonInfoM139874Q.getShowName() + Constants.COLON_SEPARATOR);
                    this.f30878d.measure(0, 0);
                    m35779d(message, width - this.f30878d.getMeasuredWidth());
                } else {
                    this.f30878d.setVisibility(8);
                    m35779d(message, width);
                }
            }
            m35776a(messageSearchResult);
            m35777b(messageSearchResult);
            m35780e();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$e */
    public interface InterfaceC9211e {
        /* renamed from: A1 */
        void mo35782A1(NoticeInfo noticeInfo);

        /* renamed from: H0 */
        void mo35783H0(NoticeInfo noticeInfo);

        /* renamed from: b1 */
        void mo35784b1(NoticeInfo noticeInfo);

        /* renamed from: i0 */
        void mo35785i0(NoticeInfo noticeInfo);

        /* renamed from: l1 */
        void mo35786l1(NoticeInfo noticeInfo);

        /* renamed from: w0 */
        void mo35787w0(NoticeInfo noticeInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$f */
    public class C9212f {

        /* renamed from: a */
        public LinearLayout f30892a;

        /* renamed from: b */
        public CheckBox f30893b;

        /* renamed from: c */
        public TextView f30894c;

        /* renamed from: d */
        public View f30895d;

        /* renamed from: e */
        public LinearLayout f30896e;

        /* renamed from: f */
        public TextView f30897f;

        /* renamed from: g */
        public TextView f30898g;

        /* renamed from: h */
        public TextView f30899h;

        /* renamed from: i */
        public TextView f30900i;

        /* renamed from: j */
        public TextView f30901j;

        /* renamed from: k */
        public TextView f30902k;

        /* renamed from: l */
        public TextView f30903l;

        /* renamed from: m */
        public TextView f30904m;

        /* renamed from: n */
        public TextView f30905n;

        /* renamed from: o */
        public GroupAvatar f30906o;

        /* renamed from: p */
        public TextView f30907p;

        /* renamed from: q */
        public ImageView f30908q;

        /* renamed from: r */
        public TextView f30909r;

        /* renamed from: s */
        public TextView f30910s;

        /* renamed from: t */
        public TextView f30911t;

        /* renamed from: u */
        public TextView f30912u;

        /* renamed from: v */
        public TextView f30913v;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$f$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeInfo f30915a;

            public a(final NoticeInfo val$noticeInfo) {
                this.f30915a = val$noticeInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (CommonUtils.isFastClick()) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (ConversationAdapter.this.f30862e != null) {
                    if (this.f30915a.getTop() == 1) {
                        ConversationAdapter.this.f30862e.mo35784b1(this.f30915a);
                    } else {
                        ConversationAdapter.this.f30862e.mo35785i0(this.f30915a);
                    }
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$f$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeInfo f30917a;

            public b(final NoticeInfo val$noticeInfo) {
                this.f30917a = val$noticeInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (CommonUtils.isFastClick()) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (ConversationAdapter.this.f30862e != null) {
                    ConversationAdapter.this.f30862e.mo35782A1(this.f30917a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$f$c */
        public class c implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeInfo f30919a;

            public c(final NoticeInfo val$noticeInfo) {
                this.f30919a = val$noticeInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (CommonUtils.isFastClick()) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (ConversationAdapter.this.f30862e != null) {
                    ConversationAdapter.this.f30862e.mo35787w0(this.f30919a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$f$d */
        public class d implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeInfo f30921a;

            public d(final NoticeInfo val$noticeInfo) {
                this.f30921a = val$noticeInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (CommonUtils.isFastClick()) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (ConversationAdapter.this.f30862e != null) {
                    ConversationAdapter.this.f30862e.mo35786l1(this.f30921a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$f$e */
        public class e implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeInfo f30923a;

            public e(final NoticeInfo val$noticeInfo) {
                this.f30923a = val$noticeInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (CommonUtils.isFastClick()) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (ConversationAdapter.this.f30862e != null) {
                    ConversationAdapter.this.f30862e.mo35783H0(this.f30923a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$f$f */
        public class f implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ String f30925a;

            public f(final String val$uid) {
                this.f30925a = val$uid;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ConversationAdapter.this.f30858a.startActivity(C24702w.m101055b(v11.getContext(), null, this.f30925a));
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* renamed from: a */
        public final boolean m35788a(String target) {
            if (target == null || target.length() == 0) {
                return true;
            }
            return !Pattern.compile("\\S").matcher(target).find();
        }

        public C9212f(View convertView) {
            this.f30892a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            this.f30906o = (GroupAvatar) convertView.findViewById(C8207R.id.iv_icon);
            this.f30902k = (TextView) convertView.findViewById(C8207R.id.tvName);
            this.f30907p = (TextView) convertView.findViewById(C8207R.id.tv_top);
            this.f30901j = (TextView) convertView.findViewById(C8207R.id.tvTime);
            this.f30903l = (TextView) convertView.findViewById(C8207R.id.tvContent);
            this.f30904m = (TextView) convertView.findViewById(C8207R.id.search_content);
            this.f30905n = (TextView) convertView.findViewById(C8207R.id.tvUnread);
            this.f30894c = (TextView) convertView.findViewById(C8207R.id.tv_unread_count);
            this.f30895d = convertView.findViewById(C8207R.id.vNoticeBody);
            this.f30908q = (ImageView) convertView.findViewById(C8207R.id.iv_sign);
            this.f30893b = (CheckBox) convertView.findViewById(C8207R.id.cb_selected);
            LinearLayout linearLayout = (LinearLayout) convertView.findViewById(C8207R.id.vReward);
            this.f30896e = linearLayout;
            this.f30897f = (TextView) linearLayout.findViewById(C8207R.id.tvRewardUserName);
            this.f30898g = (TextView) this.f30896e.findViewById(C8207R.id.tvSubjectName);
            this.f30899h = (TextView) this.f30896e.findViewById(C8207R.id.tvRewardMoney);
            this.f30900i = (TextView) this.f30896e.findViewById(C8207R.id.tvRewardTime);
            if (C22002o.m87784a().m87790f(ConversationAdapter.this.f30858a)) {
                this.f30906o.m57356f(1, 2);
            } else {
                this.f30906o.mo38551e(1);
            }
            this.f30909r = (TextView) convertView.findViewById(C8207R.id.tvStick);
            this.f30910s = (TextView) convertView.findViewById(C8207R.id.tvRecall);
            this.f30911t = (TextView) convertView.findViewById(C8207R.id.tvMove);
            this.f30912u = (TextView) convertView.findViewById(C8207R.id.tvRead);
            this.f30913v = (TextView) convertView.findViewById(C8207R.id.tvDelete);
        }

        /* renamed from: b */
        public final void m35789b(final NoticeInfo noticeInfo) {
            this.f30895d.setVisibility(8);
            this.f30896e.setVisibility(0);
            try {
                JSONObject jSONObject = new JSONObject(noticeInfo.getContent());
                this.f30897f.setText(jSONObject.optString("name"));
                this.f30898g.setText(jSONObject.optString("sepcialName"));
                this.f30899h.setText(jSONObject.optString("money"));
                this.f30900i.setText(C10025l.m38270c(noticeInfo.getInsertTime(), ConversationAdapter.this.f30858a));
                this.f30897f.setOnClickListener(new f(jSONObject.optString("uid")));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: c */
        public final void m35790c(NoticeInfo noticeInfo) {
            this.f30909r.setOnClickListener(new a(noticeInfo));
            this.f30910s.setOnClickListener(new b(noticeInfo));
            this.f30911t.setOnClickListener(new c(noticeInfo));
            this.f30912u.setOnClickListener(new d(noticeInfo));
            this.f30913v.setOnClickListener(new e(noticeInfo));
        }

        /* renamed from: d */
        public void m35791d(NoticeInfo noticeInfo) {
            this.f30893b.setVisibility(8);
            if ((noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) && noticeInfo.getRedDot() == 0) {
                this.f30894c.setVisibility(0);
                this.f30894c.setText("1");
                this.f30894c.setContentDescription("1条未读消息");
            } else {
                this.f30894c.setVisibility(8);
            }
            String strTrim = "【附件】";
            if (noticeInfo.getSourceType() == 3) {
                m35789b(noticeInfo);
            } else {
                this.f30896e.setVisibility(8);
                this.f30895d.setVisibility(0);
                this.f30901j.setText(C10025l.m38274g(noticeInfo.getInsertTime(), ConversationAdapter.this.f30858a));
                this.f30902k.setText(C22796u.m91476c(m35788a(noticeInfo.getTitle()) ? !TextUtils.isEmpty(ConversationAdapter.this.f30869l) ? "无标题" : !m35788a(noticeInfo.getContent()) ? noticeInfo.getContent().trim() : ((noticeInfo.getImgs() == null || noticeInfo.getImgs().isEmpty()) && (TextUtils.isEmpty(noticeInfo.getImgStr()) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(noticeInfo.getImgStr()) || "null".equals(noticeInfo.getImgStr()))) ? (TextUtils.isEmpty(noticeInfo.getAttachment()) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(noticeInfo.getAttachment())) ? "【未命名】" : "【附件】" : "【图片】" : noticeInfo.getTitle().trim(), ConversationAdapter.this.f30869l));
                if (noticeInfo.getSendTag() == 0) {
                    String strM74968c = C19065e.m74966a().m74968c(noticeInfo.getCreaterPuid() + "");
                    if (TextUtils.isEmpty(strM74968c)) {
                        C24207u c24207u = ConversationAdapter.this.f30864g;
                        if (c24207u != null) {
                            strM74968c = c24207u.m98813Z(noticeInfo.getCreaterPuid() + "", noticeInfo.getCreaterName());
                        } else {
                            strM74968c = noticeInfo.getCreaterName();
                        }
                    }
                    if (strM74968c != null && strM74968c.length() > 6) {
                        strM74968c = strM74968c.substring(0, 5) + C35212b.f133044f;
                    }
                    SpannableStringBuilder spannableStringBuilderM91476c = C22796u.m91476c(strM74968c, ConversationAdapter.this.f30869l);
                    if (noticeInfo.getStatus() == -1) {
                        if (noticeInfo.getSourceType() == 10000 || noticeInfo.getSourceType() == 20000) {
                            this.f30903l.setVisibility(8);
                            this.f30905n.setVisibility(8);
                        } else if (noticeInfo.getCount_read() == 0) {
                            this.f30903l.setVisibility(0);
                            this.f30905n.setVisibility(8);
                            this.f30903l.setText(spannableStringBuilderM91476c);
                        } else {
                            this.f30903l.setVisibility(0);
                            this.f30905n.setVisibility(8);
                            this.f30905n.setText("");
                            this.f30903l.setText(spannableStringBuilderM91476c);
                        }
                    } else if (noticeInfo.getSourceType() == 10000 || noticeInfo.getSourceType() == 20000) {
                        this.f30903l.setVisibility(8);
                        this.f30905n.setVisibility(8);
                    } else if (noticeInfo.getCount_read() == 0) {
                        this.f30903l.setVisibility(0);
                        this.f30905n.setVisibility(8);
                        this.f30905n.setText("");
                        this.f30903l.setText(spannableStringBuilderM91476c);
                    } else {
                        this.f30903l.setVisibility(0);
                        this.f30905n.setVisibility(8);
                        this.f30905n.setText("");
                        this.f30903l.setText(spannableStringBuilderM91476c);
                    }
                } else {
                    String strM74973h = C19065e.m74966a().m74973h(noticeInfo);
                    if (TextUtils.isEmpty(strM74973h)) {
                        strM74973h = (noticeInfo.getReceiverArray() == null || noticeInfo.getReceiverStr() == null) ? noticeInfo.getNames() : noticeInfo.getReceiverStr();
                    }
                    SpannableStringBuilder spannableStringBuilderM91476c2 = C22796u.m91476c(ConversationAdapter.this.f30858a.getString(C8207R.string.pcenter_message_Tosomeone_d) + strM74973h, ConversationAdapter.this.f30869l);
                    if (noticeInfo.getStatus() == -1) {
                        this.f30903l.setText(spannableStringBuilderM91476c2);
                        this.f30905n.setVisibility(8);
                        this.f30905n.setText("");
                    } else {
                        this.f30903l.setVisibility(0);
                        this.f30905n.setVisibility(8);
                        this.f30905n.setText("");
                        this.f30903l.setText(spannableStringBuilderM91476c2);
                    }
                }
            }
            if (!TextUtils.isEmpty(ConversationAdapter.this.f30869l)) {
                if (!m35788a(noticeInfo.getContent())) {
                    strTrim = noticeInfo.getContent().trim();
                } else if ((noticeInfo.getImgs() != null && !noticeInfo.getImgs().isEmpty()) || (!TextUtils.isEmpty(noticeInfo.getImgStr()) && !HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(noticeInfo.getImgStr()) && !"null".equals(noticeInfo.getImgStr()))) {
                    strTrim = "【图片】";
                } else if (TextUtils.isEmpty(noticeInfo.getAttachment()) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(noticeInfo.getAttachment())) {
                    strTrim = null;
                }
                if (TextUtils.isEmpty(strTrim)) {
                    this.f30904m.setVisibility(8);
                } else {
                    this.f30904m.setVisibility(0);
                    int width = (int) (C6515e.m23597b(C6515e.m23600e(ConversationAdapter.this.f30858a)).getWidth() - C6514d.m23592a(ConversationAdapter.this.f30858a, 80.0f));
                    Paint paint = new Paint();
                    paint.setTextSize(C6514d.m23595d(ConversationAdapter.this.f30858a, 14.0f));
                    Rect rect = new Rect();
                    paint.getTextBounds(strTrim, 0, strTrim.length(), rect);
                    int iWidth = rect.width();
                    int iIndexOf = strTrim.indexOf(ConversationAdapter.this.f30869l);
                    this.f30904m.setEllipsize(TextUtils.TruncateAt.END);
                    if (width >= iWidth || iIndexOf <= 2) {
                        C22796u.m91479f(this.f30904m, strTrim);
                    } else {
                        String str = C35212b.f133044f + strTrim.substring(iIndexOf - 2);
                        paint.getTextBounds(str, 0, str.length(), rect);
                        if (rect.width() < width) {
                            this.f30904m.setEllipsize(TextUtils.TruncateAt.START);
                            C22796u.m91479f(this.f30904m, strTrim);
                        } else {
                            C22796u.m91479f(this.f30904m, str);
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(noticeInfo.getUu_id())) {
                this.f30906o.setImage(noticeInfo.getLogo());
            } else {
                if (noticeInfo.getSourceType() == 1000) {
                    this.f30906o.setImageResource(C8207R.drawable.znxh);
                } else {
                    this.f30906o.setImageResource(C8207R.drawable.f26733tz);
                }
                this.f30905n.setVisibility(8);
                if (TextUtils.isEmpty(noticeInfo.getToNameStr())) {
                    this.f30903l.setVisibility(8);
                } else {
                    this.f30903l.setText(ConversationAdapter.this.f30858a.getString(C8207R.string.pcenter_message_Tosomeone_d) + noticeInfo.getToNameStr());
                }
                this.f30894c.setVisibility(8);
            }
            if (noticeInfo.getExtendParam() != null && noticeInfo.getExtendParam().getShowRead() == 1) {
                this.f30905n.setVisibility(8);
            }
            m35792e(noticeInfo);
            if (noticeInfo.getTop() == 1) {
                this.f30907p.setVisibility(0);
            } else {
                this.f30907p.setVisibility(8);
            }
            if (noticeInfo.getDraft_type() == 1) {
                this.f30908q.setVisibility(0);
                if (noticeInfo.getSend_status() == 1) {
                    this.f30908q.setBackgroundResource(C8207R.drawable.ic_notice_sending);
                } else {
                    this.f30908q.setBackgroundResource(C8207R.drawable.ic_notice_send_failed);
                }
            } else if (noticeInfo.getIsProcess() == 1) {
                this.f30908q.setVisibility(0);
                this.f30908q.measure(0, 0);
            } else {
                this.f30908q.setVisibility(8);
            }
            int width2 = (int) (C6515e.m23597b(C6515e.m23600e(ConversationAdapter.this.f30858a)).getWidth() - C6514d.m23592a(ConversationAdapter.this.f30858a, 110.0f));
            if (this.f30905n.getVisibility() == 0) {
                this.f30905n.measure(0, 0);
                width2 = (int) (width2 - (this.f30905n.getMeasuredWidth() + C6514d.m23592a(ConversationAdapter.this.f30858a, 15.0f)));
            }
            this.f30903l.setMaxWidth(width2);
            m35790c(noticeInfo);
        }

        /* renamed from: e */
        public final void m35792e(NoticeInfo noticeInfo) {
            int i11;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f30892a.getLayoutParams();
            if (TextUtils.isEmpty(noticeInfo.getUu_id())) {
                this.f30909r.setVisibility(0);
                if (noticeInfo.getTop() == 0) {
                    this.f30909r.setText(ConversationAdapter.this.f30858a.getString(C8207R.string.grouplist_Top));
                    this.f30909r.getLayoutParams().width = (int) C6514d.m23592a(ConversationAdapter.this.f30858a, 56.0f);
                    i11 = 56;
                } else {
                    this.f30909r.setText(ConversationAdapter.this.f30858a.getString(C8207R.string.grouplist_Unpin));
                    this.f30909r.getLayoutParams().width = (int) C6514d.m23592a(ConversationAdapter.this.f30858a, 86.0f);
                    i11 = 86;
                }
                if (noticeInfo.getSendTag() != 1 || noticeInfo.getStatus() == 1) {
                    this.f30910s.setVisibility(8);
                } else {
                    this.f30910s.setVisibility(0);
                    i11 += 56;
                }
                if (noticeInfo.getSendTag() != 1) {
                    this.f30911t.setVisibility(0);
                    i11 += 56;
                } else {
                    this.f30911t.setVisibility(8);
                }
                if (noticeInfo.getSendTag() == 0 && noticeInfo.getIsread() == 1 && noticeInfo.getReadStatus() == 0) {
                    this.f30912u.setVisibility(0);
                    i11 += 86;
                    if (noticeInfo.getIsread() == 0) {
                        this.f30912u.setText("标记已读");
                    } else {
                        this.f30912u.setText("标记未读");
                    }
                } else {
                    this.f30912u.setVisibility(8);
                }
            } else {
                this.f30909r.setVisibility(8);
                this.f30910s.setVisibility(8);
                this.f30911t.setVisibility(8);
                i11 = 0;
            }
            this.f30913v.setVisibility(0);
            layoutParams.rightMargin = (int) ((-C6514d.m23592a(ConversationAdapter.this.f30858a, i11 + 56)) - 1.0f);
            this.f30892a.setLayoutParams(layoutParams);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$g */
    public interface InterfaceC9213g {
        /* renamed from: a */
        void mo35793a(MessageSearchResult messageSearchResult);

        /* renamed from: b */
        void mo35794b(MessageSearchResult messageSearchResult);

        /* renamed from: c */
        void mo35795c(MessageSearchResult messageSearchResult);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$h */
    public class C9214h {

        /* renamed from: a */
        public final View f30927a;

        /* renamed from: b */
        public View f30928b;

        /* renamed from: c */
        public CheckBox f30929c;

        /* renamed from: d */
        public ConversationAvatar2 f30930d;

        /* renamed from: e */
        public ImageView f30931e;

        /* renamed from: f */
        public TextView f30932f;

        /* renamed from: g */
        public TextView f30933g;

        /* renamed from: h */
        public TextView f30934h;

        /* renamed from: i */
        public TextView f30935i;

        /* renamed from: j */
        public TextView f30936j;

        /* renamed from: k */
        public TextView f30937k;

        /* renamed from: l */
        public TextView f30938l;

        /* renamed from: m */
        public TextView f30939m;

        /* renamed from: n */
        public View f30940n;

        /* renamed from: o */
        public View f30941o;

        /* renamed from: p */
        public TextView f30942p;

        /* renamed from: q */
        public View f30943q;

        /* renamed from: r */
        public TextView f30944r;

        /* renamed from: s */
        public TextView f30945s;

        /* renamed from: t */
        public TextView f30946t;

        /* renamed from: u */
        public View f30947u;

        /* renamed from: v */
        public ImageView f30948v;

        /* renamed from: w */
        public View f30949w;

        /* renamed from: x */
        public ImageView f30950x;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$h$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ConversationInfo f30952a;

            public a(final ConversationInfo val$conversationInfo) {
                this.f30952a = val$conversationInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ConversationAdapter.this.f30860c.mo35773t3(this.f30952a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$h$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ConversationInfo f30954a;

            public b(final ConversationInfo val$conversationInfo) {
                this.f30954a = val$conversationInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                InterfaceC9209c interfaceC9209c = ConversationAdapter.this.f30860c;
                if (interfaceC9209c != null) {
                    interfaceC9209c.mo35769Q3(this.f30954a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$h$c */
        public class c implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ConversationInfo f30956a;

            public c(final ConversationInfo val$conversationInfo) {
                this.f30956a = val$conversationInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                InterfaceC9209c interfaceC9209c = ConversationAdapter.this.f30860c;
                if (interfaceC9209c != null) {
                    interfaceC9209c.mo35767E7(this.f30956a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$h$d */
        public class d implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ConversationInfo f30958a;

            public d(final ConversationInfo val$conversationInfo) {
                this.f30958a = val$conversationInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                InterfaceC9209c interfaceC9209c = ConversationAdapter.this.f30860c;
                if (interfaceC9209c != null) {
                    interfaceC9209c.mo35772n6(this.f30958a, !r3.m35800e(r1));
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$h$e */
        public class e implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ConversationInfo f30960a;

            public e(final ConversationInfo val$conversationInfo) {
                this.f30960a = val$conversationInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                InterfaceC9209c interfaceC9209c = ConversationAdapter.this.f30860c;
                if (interfaceC9209c != null) {
                    interfaceC9209c.mo35770d6(this.f30960a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationAdapter$h$f */
        public class f implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ConversationFolder f30962a;

            public f(final ConversationFolder val$folder) {
                this.f30962a = val$folder;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                InterfaceC9209c interfaceC9209c = ConversationAdapter.this.f30860c;
                if (interfaceC9209c != null) {
                    interfaceC9209c.mo35765A2(this.f30962a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* renamed from: e */
        public final boolean m35800e(ConversationInfo conversationInfo) {
            if (conversationInfo == null || !conversationInfo.isNoDisturbing() || TextUtils.isEmpty(conversationInfo.getId())) {
                return this.f30939m.getVisibility() == 0;
            }
            return conversationInfo.getUnReadCount() > 0 || C8768q1.m33732N0().m33790B0(conversationInfo.getId());
        }

        public C9214h(View convertView) {
            this.f30928b = C6783l.m24761k(convertView, C8207R.id.itemContainer);
            this.f30929c = (CheckBox) C6783l.m24761k(convertView, C8207R.id.cb_selected);
            View viewM24761k = C6783l.m24761k(convertView, C8207R.id.fl_imageView);
            this.f30941o = viewM24761k;
            viewM24761k.setImportantForAccessibility(2);
            this.f30930d = (ConversationAvatar2) C6783l.m24761k(convertView, C8207R.id.iv_icon);
            this.f30931e = (ImageView) C6783l.m24761k(convertView, C8207R.id.iv_icon2);
            this.f30932f = (TextView) C6783l.m24761k(convertView, C8207R.id.tvName);
            this.f30933g = (TextView) C6783l.m24761k(convertView, C8207R.id.tvTime);
            this.f30934h = (TextView) C6783l.m24761k(convertView, C8207R.id.tvContent);
            this.f30935i = (TextView) C6783l.m24761k(convertView, C8207R.id.tvTop);
            this.f30936j = (TextView) C6783l.m24761k(convertView, C8207R.id.tvEdit);
            this.f30937k = (TextView) C6783l.m24761k(convertView, C8207R.id.tvMark);
            this.f30938l = (TextView) C6783l.m24761k(convertView, C8207R.id.tvDelete);
            this.f30939m = (TextView) C6783l.m24761k(convertView, C8207R.id.tv_unread_count);
            this.f30940n = C6783l.m24761k(convertView, C8207R.id.fl_unread_count);
            this.f30942p = (TextView) C6783l.m24761k(convertView, C8207R.id.tvTopTag);
            this.f30943q = C6783l.m24761k(convertView, C8207R.id.vRight);
            this.f30944r = (TextView) C6783l.m24761k(convertView, C8207R.id.tvFrom);
            this.f30945s = (TextView) C6783l.m24761k(convertView, C8207R.id.tv_searchfrom);
            this.f30946t = (TextView) C6783l.m24761k(convertView, C8207R.id.tv_unread_tag);
            this.f30947u = C6783l.m24761k(convertView, C8207R.id.vCheckArea);
            this.f30927a = C6783l.m24761k(convertView, C8207R.id.viewFront);
            this.f30948v = (ImageView) C6783l.m24761k(convertView, C8207R.id.ivSilence);
            this.f30949w = C6783l.m24761k(convertView, C8207R.id.llTopTag);
            this.f30950x = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            C6783l.m24761k(convertView, C8207R.id.tvSort).setVisibility(8);
        }

        /* renamed from: b */
        public void m35797b() {
            this.f30927a.setBackgroundResource(C16970h.m65785g(ConversationAdapter.this.f30858a, C25727R.drawable.selector_list_item));
            this.f30933g.setTextColor(C16970h.m65782d(ConversationAdapter.this.f30858a, C8207R.color.CommentTextColor2));
            this.f30934h.setTextColor(C16970h.m65782d(ConversationAdapter.this.f30858a, C8207R.color.CommentTextColor2));
        }

        /* renamed from: c */
        public final void m35798c(ConversationInfo conversationInfo) {
            if (conversationInfo == null || conversationInfo.getType() != 3) {
                return;
            }
            this.f30930d.setImageResource(C8207R.drawable.icon_in_box);
            this.f30930d.setVisibility(0);
            this.f30931e.setVisibility(8);
        }

        /* renamed from: f */
        public final SpannableStringBuilder m35801f() {
            return m35802g(ConversationAdapter.this.f30858a.getResources().getString(C8207R.string.message_my_care_user_message) + " ", ConversationAdapter.this.f30858a.getResources().getColor(C8207R.color.red));
        }

        /* renamed from: g */
        public final SpannableStringBuilder m35802g(String tag, @ColorInt int color) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tag);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(color), 0, tag.length(), 33);
            return spannableStringBuilder;
        }

        /* renamed from: h */
        public final SpannableStringBuilder m35803h(String tag, @ColorInt int color, Spannable spannableContent) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tag);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(color), 0, tag.length(), 33);
            spannableStringBuilder.append(C22796u.m91474a(ConversationAdapter.this.f30858a, SmileUtils.getSmiledText(ConversationAdapter.this.f30858a, (CharSequence) spannableContent, true)));
            return spannableStringBuilder;
        }

        /* renamed from: j */
        public final void m35805j(ConversationInfo conversationInfo) {
            String str;
            EMMessage eMMessageM685e;
            if (!ConversationAdapter.this.f30863f || conversationInfo.getType() == 2 || conversationInfo.getType() == 1) {
                this.f30934h.setMaxLines(1);
                this.f30934h.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                this.f30934h.setMaxLines(2);
                this.f30934h.setEllipsize(TextUtils.TruncateAt.END);
            }
            this.f30932f.setText(C22796u.m91476c(conversationInfo.getTitle(), ConversationAdapter.this.f30869l));
            if (conversationInfo.getContent() == null || conversationInfo.getContent().length() <= 0) {
                this.f30934h.setVisibility(8);
                return;
            }
            if (conversationInfo.getType() != 1 && C8768q1.m33733O0(ConversationAdapter.this.f30858a).m33914y1(conversationInfo.getId())) {
                C0138e emConversation = conversationInfo.getEmConversation();
                if (emConversation != null && (eMMessageM685e = emConversation.m685e()) != null && !TextUtils.equals(EMClient.getInstance().getCurrentUser(), eMMessageM685e.getFrom())) {
                    this.f30934h.setText(m35803h(ConversationAdapter.this.f30858a.getResources().getString(C8207R.string.group_public_tag) + " ", ConversationAdapter.this.f30858a.getResources().getColor(C8207R.color.red), conversationInfo.getContent()));
                }
            } else if (conversationInfo.getType() == 1 || !(conversationInfo.isAtMe() || conversationInfo.isReplyMe())) {
                boolean zIsMyCareMessage = conversationInfo.isMyCareMessage();
                CharSequence charSequenceM91474a = C22796u.m91474a(ConversationAdapter.this.f30858a, SmileUtils.getSmiledText(ConversationAdapter.this.f30858a, (CharSequence) conversationInfo.getContent(), true));
                if (conversationInfo.isDraft()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("[草稿]");
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), 0, 4, 33);
                    spannableStringBuilder.append(charSequenceM91474a);
                    charSequenceM91474a = spannableStringBuilder;
                } else if (conversationInfo.isNoDisturbing() && conversationInfo.getUnReadCount() > 0) {
                    String str2 = ConversationAdapter.this.f30858a.getResources().getString(C8207R.string.n_not_read, Integer.valueOf(conversationInfo.getUnReadCount())) + " ";
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str2);
                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(-6710887), 0, str2.length(), 33);
                    if (zIsMyCareMessage) {
                        spannableStringBuilder2.append((CharSequence) m35801f()).append(charSequenceM91474a);
                    } else {
                        spannableStringBuilder2.append(charSequenceM91474a);
                    }
                    charSequenceM91474a = spannableStringBuilder2;
                } else if (zIsMyCareMessage) {
                    charSequenceM91474a = m35801f().append(charSequenceM91474a);
                }
                this.f30934h.setText(charSequenceM91474a);
            } else {
                String strM32919f = C8689b.m32916e(ConversationAdapter.this.f30858a).m32919f(conversationInfo.getId());
                String strM33541c = C8745l3.m33538b(ConversationAdapter.this.f30858a).m33541c(conversationInfo.getId());
                if (TextUtils.isEmpty(strM32919f) || TextUtils.isEmpty(strM33541c)) {
                    if (TextUtils.isEmpty(strM32919f)) {
                        str = ConversationAdapter.this.f30858a.getResources().getString(C8207R.string.reply_me_tag) + " ";
                    } else {
                        str = ConversationAdapter.this.f30858a.getResources().getString(C8207R.string.at_me_tag) + " ";
                    }
                } else if (Long.parseLong(strM32919f) > Long.parseLong(strM33541c)) {
                    str = ConversationAdapter.this.f30858a.getResources().getString(C8207R.string.at_me_tag) + " ";
                } else {
                    str = ConversationAdapter.this.f30858a.getResources().getString(C8207R.string.reply_me_tag) + " ";
                }
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                spannableStringBuilder3.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), 0, str.length(), 33);
                spannableStringBuilder3.append(C22796u.m91474a(ConversationAdapter.this.f30858a, SmileUtils.getSmiledText(ConversationAdapter.this.f30858a, (CharSequence) conversationInfo.getContent(), true)));
                this.f30934h.setText(spannableStringBuilder3);
            }
            if (conversationInfo.getMsgStatus() == EMMessage.Status.INPROGRESS.ordinal()) {
                this.f30934h.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_msg_sending, 0, 0, 0);
            } else if (conversationInfo.getMsgStatus() == EMMessage.Status.FAIL.ordinal()) {
                this.f30934h.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_msg_send_fail, 0, 0, 0);
            } else {
                this.f30934h.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
            this.f30934h.setVisibility(0);
        }

        /* renamed from: m */
        public void m35808m(final ConversationInfo conversationInfo) {
            if (conversationInfo == null) {
                return;
            }
            m35816u(conversationInfo);
            m35799d(conversationInfo);
            if (conversationInfo.getType() == 13) {
                this.f30941o.setVisibility(8);
                this.f30932f.setTextColor(-16750900);
            } else {
                this.f30941o.setVisibility(0);
                if (conversationInfo.getType() == 20) {
                    this.f30932f.setTextColor(ConversationAdapter.this.f30858a.getResources().getColor(C8207R.color.normal_color_46708C));
                } else {
                    this.f30932f.setTextColor(ConversationAdapter.this.f30858a.getResources().getColor(C8207R.color.normal_black));
                }
            }
            m35805j(conversationInfo);
            ConversationAdapter conversationAdapter = ConversationAdapter.this;
            if (conversationAdapter.f30860c == null || !conversationAdapter.mo35755h(conversationInfo)) {
                this.f30941o.setClickable(false);
            } else {
                this.f30941o.setOnClickListener(new a(conversationInfo));
            }
            this.f30946t.setVisibility(8);
            if (conversationInfo.isNoDisturbing()) {
                this.f30948v.setVisibility(0);
            } else {
                this.f30948v.setVisibility(8);
            }
            m35807l(conversationInfo);
            m35804i(conversationInfo);
            m35815t(conversationInfo);
            m35810o(conversationInfo);
            m35797b();
            m35812q();
            m35798c(conversationInfo);
        }

        /* renamed from: n */
        public final void m35809n(int from) {
            View view = this.f30943q;
            if (view != null) {
                view.setVisibility(8);
            }
            TextView textView = this.f30945s;
            if (textView != null) {
                textView.setText(from);
                this.f30945s.setVisibility(0);
            }
        }

        /* renamed from: o */
        public final void m35810o(final ConversationInfo conversationInfo) {
            this.f30935i.setOnClickListener(new b(conversationInfo));
            this.f30936j.setOnClickListener(new c(conversationInfo));
            this.f30937k.setOnClickListener(new d(conversationInfo));
            this.f30938l.setOnClickListener(new e(conversationInfo));
            this.f30939m.setOnTouchListener(null);
            if (conversationInfo.getType() == 1 || conversationInfo.getType() == 2 || conversationInfo.getType() == 20 || conversationInfo.getType() == 11 || conversationInfo.getType() == 21 || conversationInfo.getType() == 3) {
                this.f30939m.setTag(conversationInfo);
                this.f30939m.setOnTouchListener(ConversationAdapter.this.f30866i);
            }
        }

        /* renamed from: p */
        public final void m35811p(ConversationInfo conversationInfo) {
            if (conversationInfo == null || TextUtils.isEmpty(conversationInfo.getId())) {
                return;
            }
            if (!C8768q1.m33732N0().m33849T0(conversationInfo.getId())) {
                if (conversationInfo.isNoDisturbing()) {
                    return;
                }
                this.f30939m.setVisibility(8);
            } else if (!conversationInfo.isNoDisturbing()) {
                this.f30939m.setVisibility(0);
                this.f30939m.setText(new SpannableStringBuilder("1"));
            } else {
                if (TextUtils.isEmpty(conversationInfo.getContent())) {
                    return;
                }
                this.f30939m.setVisibility(8);
                SpannableStringBuilder spannableStringBuilderM35802g = m35802g(ConversationAdapter.this.f30858a.getResources().getString(C8207R.string.n_not_read, 1), -6710887);
                CharSequence text = this.f30934h.getText();
                if (!TextUtils.isEmpty(text)) {
                    spannableStringBuilderM35802g.append(" ").append(text);
                }
                this.f30934h.setText(spannableStringBuilderM35802g);
            }
        }

        /* renamed from: q */
        public final void m35812q() {
            int i11 = this.f30942p.getVisibility() == 0 ? 37 : 1;
            if (this.f30948v.getVisibility() == 0) {
                i11 += 17;
            }
            float f11 = i11;
            this.f30932f.setPadding(0, 0, (int) C6514d.m23592a(ConversationAdapter.this.f30858a, f11), 0);
            ((ViewGroup.MarginLayoutParams) this.f30949w.getLayoutParams()).leftMargin = (int) (-C6514d.m23592a(ConversationAdapter.this.f30858a, f11));
        }

        /* renamed from: r */
        public final void m35813r() {
            View view = this.f30943q;
            if (view != null) {
                view.setVisibility(0);
            }
            TextView textView = this.f30945s;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }

        /* renamed from: s */
        public void m35814s(int showTopButtonStatus, boolean showEditButton, boolean showDelButton, boolean showMarkButton) {
            int i11;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f30928b.getLayoutParams();
            if (showTopButtonStatus == 1) {
                this.f30935i.getLayoutParams().width = (int) C6514d.m23592a(ConversationAdapter.this.f30858a, 56.0f);
                this.f30935i.setVisibility(0);
                i11 = 56;
            } else if (showTopButtonStatus == 2) {
                this.f30935i.getLayoutParams().width = (int) C6514d.m23592a(ConversationAdapter.this.f30858a, 86.0f);
                this.f30935i.setVisibility(0);
                i11 = 86;
            } else {
                this.f30935i.setVisibility(8);
                i11 = 0;
            }
            if (showEditButton) {
                i11 += 56;
                this.f30936j.setVisibility(0);
            } else {
                this.f30936j.setVisibility(8);
            }
            if (showMarkButton) {
                i11 += 88;
                this.f30937k.setVisibility(0);
            } else {
                this.f30937k.setVisibility(8);
            }
            if (showDelButton) {
                i11 += 56;
                this.f30938l.setVisibility(0);
            } else {
                this.f30938l.setVisibility(8);
            }
            marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(this.f30928b.getContext(), i11)) - 1.0f);
            this.f30928b.setLayoutParams(marginLayoutParams);
        }

        /* renamed from: t */
        public final void m35815t(ConversationInfo conversationInfo) {
            if (!ConversationAdapter.this.f30863f) {
                if (conversationInfo.getType() == 17) {
                    this.f30944r.setVisibility(8);
                    return;
                } else if (this.f30934h.getVisibility() == 0) {
                    this.f30944r.setVisibility(4);
                    return;
                } else {
                    this.f30944r.setVisibility(8);
                    return;
                }
            }
            this.f30944r.setVisibility(0);
            m35813r();
            int type = conversationInfo.getType();
            this.f30944r.setTextColor(-5000269);
            this.f30944r.setClickable(false);
            if (type == 2 || type == 1 || type == 18 || type == 12 || type == 33 || type == 20) {
                Parcelable tagObj = conversationInfo.getTagObj();
                if (tagObj == null || !(tagObj instanceof ConversationFolder)) {
                    this.f30944r.setText(C8207R.string.forward_messages);
                    return;
                }
                ConversationFolder conversationFolder = (ConversationFolder) tagObj;
                this.f30944r.setText(conversationFolder.getName());
                this.f30944r.setTextColor(-16737793);
                this.f30944r.setOnClickListener(new f(conversationFolder));
                return;
            }
            if (type == 28) {
                m35809n(C8207R.string.notice_recipient_organization);
                return;
            }
            if (type == 29) {
                m35809n(C8207R.string.pcenter_contents_hint_team);
                return;
            }
            if (type == 8) {
                m35809n(C8207R.string.pcenter_message_Contacts);
                return;
            }
            if (type == 27) {
                m35809n(C8207R.string.pcenter_contents_contants);
                return;
            }
            if (type == 16) {
                m35809n(C8207R.string.common_all_web);
            } else if (type == 21) {
                m35809n(C8207R.string.message_from_folder);
            } else {
                this.f30944r.setText("");
            }
        }

        /* renamed from: d */
        public final void m35799d(ConversationInfo conversationInfo) {
            int i11;
            ConversationInfo conversationInfoFromJsonStr;
            EMConversation conversation;
            C0138e emConversation = conversationInfo.getEmConversation();
            if (!ConversationAdapter.this.f30863f) {
                if (ConversationAdapter.this.f30870m != null) {
                    conversationInfo.setContent(ConversationAdapter.this.f30870m.m33836P0(emConversation, new ArrayList(), conversationInfo));
                }
            } else if ((conversationInfo.getType() == 2 || conversationInfo.getType() == 1) && ConversationAdapter.this.f30870m != null) {
                Spannable content = conversationInfo.getContent();
                if (TextUtils.isEmpty(content)) {
                    content = ConversationAdapter.this.f30870m.m33836P0(emConversation, new ArrayList(), conversationInfo);
                }
                conversationInfo.setContent(content);
            }
            this.f30930d.setVisibility(0);
            this.f30931e.setVisibility(8);
            if (conversationInfo.getType() == 21) {
                this.f30930d.setVisibility(8);
                this.f30931e.setVisibility(0);
                this.f30931e.setImageResource(C25727R.drawable.ic_folder_private);
                return;
            }
            if (conversationInfo.getType() == 3) {
                this.f30930d.setImageResource(C8207R.drawable.icon_in_box);
                return;
            }
            if (conversationInfo.getType() != 12 && conversationInfo.getType() != 20 && conversationInfo.getType() != 33 && conversationInfo.getType() != 18) {
                if (emConversation == null && (conversation = EMClient.getInstance().chatManager().getConversation(conversationInfo.getId())) != null) {
                    emConversation = new C0138e(conversation);
                }
                if (emConversation != null) {
                    if (emConversation.m687g()) {
                        C0139f c0139fM33295m0 = C8717g0.m33295m0(conversationInfo.getId());
                        if (c0139fM33295m0 != null) {
                            if (conversationInfo.isGroupGroup()) {
                                this.f30930d.setImageResource(C8207R.drawable.icon_chat_group_group);
                                conversationInfo.setTitle(ConversationAdapter.this.f30870m.m33799E0(c0139fM33295m0));
                                return;
                            }
                            if (conversationInfo.getType() == 11) {
                                C8768q1 unused = ConversationAdapter.this.f30870m;
                                boolean zM33755k1 = C8768q1.m33755k1(c0139fM33295m0);
                                ChatCourseInfo chatCourseInfoM32999h = ConversationAdapter.this.f30871n.m32999h(c0139fM33295m0.m693e());
                                if (chatCourseInfoM32999h == null && (chatCourseInfoM32999h = ConversationAdapter.this.f30870m.m33913y0(c0139fM33295m0)) == null && (conversationInfoFromJsonStr = ConversationInfo.fromJsonStr(emConversation.m683c())) != null) {
                                    chatCourseInfoM32999h = conversationInfoFromJsonStr.getChatCourseInfo();
                                }
                                if (chatCourseInfoM32999h != null) {
                                    if (zM33755k1 && !C8717g0.m33258X0(c0139fM33295m0)) {
                                        conversationInfo.setTitle(c0139fM33295m0.m694f());
                                    } else {
                                        conversationInfo.setTitle(chatCourseInfoM32999h.coursename);
                                    }
                                    if (!zM33755k1 && chatCourseInfoM32999h.isTeacher() && !TextUtils.isEmpty(chatCourseInfoM32999h.getClazzName())) {
                                        conversationInfo.setContent(new SpannableString(chatCourseInfoM32999h.getClazzName()));
                                    }
                                } else {
                                    conversationInfo.setTitle(ConversationAdapter.this.f30870m.m33799E0(c0139fM33295m0));
                                }
                                if (zM33755k1) {
                                    i11 = C8207R.drawable.icon_class_chat;
                                    this.f30930d.setImageResource(i11);
                                } else {
                                    i11 = C8207R.drawable.resource_course_logo;
                                    String title = conversationInfo.getTitle();
                                    if (!TextUtils.isEmpty(title) && title.length() > 4) {
                                        title = title.substring(0, 4);
                                    }
                                    this.f30930d.setImageDrawable(new C9861b3(ConversationAdapter.this.f30858a, title));
                                }
                                conversationInfo.setImageResourse(i11);
                                return;
                            }
                            if (conversationInfo.getType() == 2) {
                                List<String> listM33813I0 = ConversationAdapter.this.f30870m.m33813I0(c0139fM33295m0, new ArrayList());
                                this.f30930d.setImage(listM33813I0);
                                if (C22002o.m87784a().m87790f(ConversationAdapter.this.f30858a)) {
                                    this.f30930d.setCoverResource(C25727R.drawable.bg_conversation_head_round_night);
                                } else {
                                    this.f30930d.setCoverResource(C8207R.drawable.bg_conversation_head_round_new);
                                }
                                conversationInfo.setTitle(ConversationAdapter.this.f30870m.m33799E0(c0139fM33295m0));
                                conversationInfo.setListPic(listM33813I0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    this.f30930d.setImage(conversationInfo.getPic());
                    conversationInfo.setPic(conversationInfo.getPic());
                    return;
                }
                this.f30930d.setImage(conversationInfo.getPic());
                conversationInfo.setPic(conversationInfo.getPic());
                return;
            }
            this.f30930d.setImage(conversationInfo.getPic());
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00d2  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00e6  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00f2  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x00fb  */
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m35804i(final ConversationInfo conversationInfo) {
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            Context context;
            int i11;
            Context context2;
            int i12;
            int type = conversationInfo.getType();
            int i13 = 2;
            if (((type == 17 || type == 13 || type == 8 || type == 28 || type == 29 || type == 27 || type == 26 || type == 16 || type == 21) && (type != 21 || ConversationFolderManager.f28309k.equals(conversationInfo.getId()))) || type == 3) {
                z13 = false;
                z12 = false;
            } else if (type == 21) {
                this.f30936j.setText(C8207R.string.note_Edit);
                this.f30936j.setBackgroundResource(C8207R.color.color_commen_stick);
                z13 = true;
                z12 = true;
            } else {
                int i14 = C8207R.string.move_resource;
                Parcelable tagObj = conversationInfo.getTagObj();
                if (tagObj != null && (tagObj instanceof ConversationFolder) && ConversationFolderManager.f28309k.equals(((ConversationFolder) tagObj).getId())) {
                    z12 = false;
                    z11 = false;
                } else {
                    z12 = true;
                    z11 = true;
                }
                if (type != 1 && type != 2 && type != 11) {
                    z12 = false;
                    z11 = false;
                }
                this.f30936j.setText(i14);
                this.f30936j.setBackgroundResource(C8207R.color.color_commen_move);
                z13 = true;
                if (conversationInfo.getTop() >= 0) {
                    this.f30942p.setVisibility(8);
                } else {
                    this.f30942p.setText(ConversationAdapter.this.f30858a.getString(C8207R.string.pcenter_replyme_Top));
                    this.f30942p.setVisibility(0);
                }
                if (conversationInfo.getTop() <= -2 && type != 3 && type != 26) {
                    TextView textView = this.f30935i;
                    if (conversationInfo.getTop() >= 0) {
                        context2 = ConversationAdapter.this.f30858a;
                        i12 = C8207R.string.pcenter_replyme_Unpin;
                    } else {
                        context2 = ConversationAdapter.this.f30858a;
                        i12 = C8207R.string.pcenter_replyme_Top;
                    }
                    textView.setText(context2.getString(i12));
                    z14 = true;
                } else {
                    z14 = false;
                }
                TextView textView2 = this.f30937k;
                if (!m35800e(conversationInfo)) {
                    context = ConversationAdapter.this.f30858a;
                    i11 = C8207R.string.message_mark_read;
                } else {
                    context = ConversationAdapter.this.f30858a;
                    i11 = C8207R.string.message_mark_unread;
                }
                textView2.setText(context.getString(i11));
                if (!z14) {
                    if (conversationInfo.getTop() < 0) {
                        i13 = 1;
                    }
                } else {
                    i13 = 0;
                }
                m35814s(i13, z13, z12, z11);
            }
            z11 = false;
            if (conversationInfo.getTop() >= 0) {
            }
            if (conversationInfo.getTop() <= -2) {
                z14 = false;
            }
            TextView textView22 = this.f30937k;
            if (!m35800e(conversationInfo)) {
            }
            textView22.setText(context.getString(i11));
            if (!z14) {
            }
            m35814s(i13, z13, z12, z11);
        }

        /* renamed from: k */
        public final void m35806k(ConversationInfo conversationInfo) {
            if (conversationInfo.getType() == 21) {
                this.f30930d.setVisibility(8);
                this.f30931e.setVisibility(0);
                this.f30931e.setImageResource(conversationInfo.getImageResourse());
                return;
            }
            this.f30930d.setVisibility(0);
            this.f30931e.setVisibility(8);
            if (conversationInfo.getImageResourse() > 0) {
                this.f30930d.setImageResource(conversationInfo.getImageResourse());
                return;
            }
            if (conversationInfo.getListPic() != null) {
                this.f30930d.setImage(conversationInfo.getListPic());
                if (C22002o.m87784a().m87790f(ConversationAdapter.this.f30858a)) {
                    this.f30930d.setCoverResource(C25727R.drawable.bg_conversation_head_round_night);
                    return;
                } else {
                    this.f30930d.setCoverResource(C8207R.drawable.bg_conversation_head_round_new);
                    return;
                }
            }
            if (!TextUtils.isEmpty(conversationInfo.getPic())) {
                conversationInfo.setPic(ImageUrlBuilder.m98169l(conversationInfo.getPic()).m98180k(120).m98171b());
                this.f30930d.setImage(conversationInfo.getPic());
            } else if (conversationInfo.getImageResourse() < 0) {
                this.f30930d.setVisibility(8);
            } else if (conversationInfo.getType() != 1 && conversationInfo.getType() != 2) {
                this.f30930d.setImageResource(C8207R.drawable.ic_default_group_avatar);
            } else {
                this.f30930d.setImageResource(C25727R.drawable.ic_group_head_item);
            }
        }

        /* renamed from: l */
        public final void m35807l(ConversationInfo conversationInfo) {
            int type = conversationInfo.getType();
            int unReadCount = conversationInfo.getUnReadCount();
            this.f30939m.setVisibility(8);
            if (conversationInfo.getShowNum() == -1) {
                m35811p(conversationInfo);
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f30946t.getLayoutParams();
            if (unReadCount > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f30940n.getLayoutParams();
                if (type == 21) {
                    this.f30939m.setVisibility(0);
                    if (unReadCount > 99) {
                        this.f30939m.setText(new SpannableStringBuilder("99+"));
                        this.f30939m.setContentDescription("99+条未读消息");
                    } else {
                        this.f30939m.setText(new SpannableStringBuilder(unReadCount + ""));
                        this.f30939m.setContentDescription(unReadCount + "条未读消息");
                    }
                    marginLayoutParams2.bottomMargin = (int) C6514d.m23592a(ConversationAdapter.this.f30858a, -18.0f);
                    return;
                }
                if (conversationInfo.getShowNum() != 1) {
                    marginLayoutParams.topMargin = (int) C6514d.m23592a(ConversationAdapter.this.f30858a, -3.0f);
                    this.f30946t.setVisibility(0);
                    return;
                }
                if (conversationInfo.isNoDisturbing()) {
                    return;
                }
                this.f30939m.setVisibility(0);
                if (unReadCount > 99) {
                    this.f30939m.setText(new SpannableStringBuilder("99+"));
                    this.f30939m.setContentDescription("99+条未读消息");
                } else {
                    this.f30939m.setText(new SpannableStringBuilder(unReadCount + ""));
                    this.f30939m.setContentDescription(unReadCount + "条未读消息");
                }
                marginLayoutParams2.bottomMargin = (int) C6514d.m23592a(ConversationAdapter.this.f30858a, -12.0f);
                return;
            }
            if (type == 21) {
                ConversationFolderManager.FolderCache folderCache = (ConversationFolderManager.FolderCache) conversationInfo.getTagObj();
                if (folderCache != null && folderCache.redPointStatus > 0) {
                    marginLayoutParams.topMargin = (int) C6514d.m23592a(ConversationAdapter.this.f30858a, 3.0f);
                    this.f30946t.setVisibility(0);
                }
            } else if (type == 2) {
                if (conversationInfo.getShowNum() != 1) {
                    marginLayoutParams.topMargin = (int) C6514d.m23592a(ConversationAdapter.this.f30858a, -3.0f);
                    this.f30946t.setVisibility(0);
                }
            } else if (type == 3 && conversationInfo.getShowNum() != 1) {
                marginLayoutParams.topMargin = (int) C6514d.m23592a(ConversationAdapter.this.f30858a, -3.0f);
                this.f30946t.setVisibility(0);
            }
            m35811p(conversationInfo);
        }

        /* renamed from: u */
        public final void m35816u(ConversationInfo conversationInfo) {
            String strM38270c = C10025l.m38270c(conversationInfo.getLastMsgTime(), ConversationAdapter.this.f30858a);
            if (TextUtils.isEmpty(strM38270c)) {
                this.f30933g.setVisibility(8);
            } else {
                this.f30933g.setText(strM38270c);
                this.f30933g.setVisibility(0);
            }
            this.f30933g.setContentDescription(C10025l.m38286s(conversationInfo.getLastMsgTime()));
        }
    }

    public ConversationAdapter() {
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f30859b.size() + this.f30868k.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        if (position < this.f30859b.size()) {
            if (this.f30859b.size() == 0) {
                return null;
            }
            return this.f30859b.get(position);
        }
        if (this.f30868k.size() == 0) {
            return null;
        }
        return this.f30868k.get(position - this.f30859b.size());
    }

    /* renamed from: i */
    public void m35756i(List<FriendFlowerData> flowerDatas) {
        this.f30867j = flowerDatas;
    }

    /* renamed from: j */
    public void m35757j(C24183b mFollowStatusManager) {
        this.f30865h = mFollowStatusManager;
    }

    /* renamed from: k */
    public void m35758k(InterfaceC9209c deleteItemListener) {
        this.f30860c = deleteItemListener;
    }

    /* renamed from: l */
    public void m35759l(String keyword) {
        this.f30869l = keyword;
    }

    /* renamed from: m */
    public void m35760m(List<Parcelable> messageSearchResults) {
        this.f30868k = messageSearchResults;
    }

    /* renamed from: n */
    public void m35761n(InterfaceC9211e noticeItemListener) {
        this.f30862e = noticeItemListener;
    }

    /* renamed from: o */
    public void m35762o(InterfaceC9213g recordItemListener) {
        this.f30861d = recordItemListener;
    }

    /* renamed from: p */
    public void m35763p(boolean searchMode) {
        this.f30863f = searchMode;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        Object item = getItem(position);
        if (position < this.f30859b.size()) {
            ConversationInfo conversationInfo = (ConversationInfo) item;
            if (conversationInfo.getType() != 30 && conversationInfo.getType() != 301) {
                if (conversationInfo.getType() == 31) {
                    return ItemType.TAG.ordinal();
                }
                return ItemType.CONVERSATION.ordinal();
            }
            return ItemType.EXPAND.ordinal();
        }
        if (item instanceof MessageSearchResult) {
            return ItemType.RECORD.ordinal();
        }
        if (item instanceof NoticeInfo) {
            return ItemType.NOTICE.ordinal();
        }
        if (TextUtils.isEmpty(((SearchResultLabel) item).getLabel())) {
            return ItemType.EXPAND.ordinal();
        }
        return ItemType.TAG.ordinal();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        C9212f c9212f;
        C9210d c9210d;
        C9214h c9214h;
        int i11;
        if (getItem(position) != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            int itemViewType = getItemViewType(position);
            if (itemViewType == ItemType.CONVERSATION.ordinal()) {
                if (convertView == null) {
                    if (this.f30863f) {
                        i11 = C8207R.layout.conversation_list_item;
                    } else {
                        i11 = C8207R.layout.conversation_list_item_new;
                    }
                    convertView = layoutInflaterFrom.inflate(i11, parent, false);
                    c9214h = new C9214h(convertView);
                    convertView.setTag(c9214h);
                } else {
                    c9214h = (C9214h) convertView.getTag();
                }
                c9214h.m35808m((ConversationInfo) getItem(position));
                return convertView;
            }
            if (itemViewType == ItemType.EXPAND.ordinal()) {
                if (convertView == null) {
                    convertView = layoutInflaterFrom.inflate(C8207R.layout.item_message_search_expand, parent, false);
                }
                convertView.findViewById(C8207R.id.tv_expand).setOnClickListener(new ViewOnClickListenerC9208b(position));
                return convertView;
            }
            if (itemViewType == ItemType.TAG.ordinal()) {
                if (convertView == null) {
                    convertView = layoutInflaterFrom.inflate(C8207R.layout.item_notice_history_tag, parent, false);
                }
                if (getItem(position) instanceof ConversationInfo) {
                    ((TextView) convertView.findViewById(C8207R.id.tv_tag)).setText(((ConversationInfo) getItem(position)).getTitle());
                    return convertView;
                }
                if (getItem(position) instanceof SearchResultLabel) {
                    ((TextView) convertView.findViewById(C8207R.id.tv_tag)).setText(((SearchResultLabel) getItem(position)).getLabel());
                    return convertView;
                }
                C6335d.m22919d().m23008u().mo22954v("未处理的类型" + getItem(position));
                return convertView;
            }
            if (itemViewType == ItemType.RECORD.ordinal()) {
                if (convertView == null) {
                    convertView = layoutInflaterFrom.inflate(C8207R.layout.message_record_list_item, parent, false);
                    c9210d = new C9210d(convertView);
                    convertView.setTag(c9210d);
                } else {
                    c9210d = (C9210d) convertView.getTag();
                }
                c9210d.m35778c((MessageSearchResult) getItem(position));
                return convertView;
            }
            if (itemViewType == ItemType.NOTICE.ordinal()) {
                if (convertView == null) {
                    convertView = layoutInflaterFrom.inflate(C8207R.layout.item_notice_message_search, parent, false);
                    c9212f = new C9212f(convertView);
                    convertView.setTag(c9212f);
                } else {
                    c9212f = (C9212f) convertView.getTag();
                }
                c9212f.m35791d((NoticeInfo) getItem(position));
            }
        }
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ItemType.values().length;
    }

    /* renamed from: h */
    public boolean mo35755h(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 1 || conversationInfo.getType() == 17 || conversationInfo.getType() == 28 || conversationInfo.getType() == 29 || conversationInfo.getType() == 27 || conversationInfo.getType() == 16 || conversationInfo.getType() == 8) {
            return true;
        }
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    public ConversationAdapter(Context context, List<ConversationInfo> list_conversation) {
        this.f30859b = list_conversation;
        this.f30858a = context;
        this.f30864g = C24207u.m98746M(context);
        this.f30870m = C8768q1.m33733O0(context);
        this.f30871n = C8698c2.m32992l(context);
        this.f30866i = new C9207a(this.f30858a);
    }
}
