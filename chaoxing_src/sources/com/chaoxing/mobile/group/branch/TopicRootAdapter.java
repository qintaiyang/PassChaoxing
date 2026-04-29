package com.chaoxing.mobile.group.branch;

import android.content.Context;
import android.graphics.Color;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.FooterViewHolder;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.ManagersBean;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicLabelArray;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.UserTitle;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.p230ui.TopicFolderListItem;
import com.chaoxing.mobile.group.topic.C14531c;
import com.chaoxing.mobile.group.widget.TopicRootItemView;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout;
import com.chaoxing.mobile.notify.widget.C19725a;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.zhy.view.flowlayout.AbstractC32285a;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicRootAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<View> f47800a = new ArrayList();

    /* renamed from: b */
    public boolean f47801b;

    /* renamed from: c */
    public boolean f47802c;

    /* renamed from: d */
    public boolean f47803d;

    /* renamed from: e */
    public boolean f47804e;

    /* renamed from: f */
    public ArrayList<CourseGroupClassItem> f47805f;

    /* renamed from: g */
    public Context f47806g;

    /* renamed from: h */
    public LayoutInflater f47807h;

    /* renamed from: i */
    public List<Topic> f47808i;

    /* renamed from: j */
    public List<TopicFolder> f47809j;

    /* renamed from: k */
    public List<Topic> f47810k;

    /* renamed from: l */
    public int f47811l;

    /* renamed from: m */
    public C16694s1 f47812m;

    /* renamed from: n */
    public InterfaceC13957c0 f47813n;

    /* renamed from: o */
    public C24207u f47814o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        TOP_SIGN_TOPIC,
        FOLDER,
        TOPIC,
        FOOTER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$a */
    public class C13952a implements DynamicItemImageAndVideoLayout.InterfaceC18775c {

        /* renamed from: a */
        public final /* synthetic */ C13961e0 f47815a;

        /* renamed from: b */
        public final /* synthetic */ Topic f47816b;

        public C13952a(final C13961e0 val$topicHolder, final Topic val$topic) {
            this.f47815a = val$topicHolder;
            this.f47816b = val$topic;
        }

        @Override // com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout.InterfaceC18775c
        /* renamed from: a */
        public boolean mo52798a(Attachment attachment, View view) {
            InterfaceC13957c0 interfaceC13957c0 = TopicRootAdapter.this.f47813n;
            C13961e0 c13961e0 = this.f47815a;
            return interfaceC13957c0.mo53758n(c13961e0.itemView, c13961e0.f47862H, c13961e0.f47896z, this.f47816b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$a0 */
    public class ViewOnLongClickListenerC13953a0 implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ C13961e0 f47818a;

        /* renamed from: b */
        public final /* synthetic */ Topic f47819b;

        public ViewOnLongClickListenerC13953a0(final C13961e0 val$topicHolder, final Topic val$topic) {
            this.f47818a = val$topicHolder;
            this.f47819b = val$topic;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            InterfaceC13957c0 interfaceC13957c0 = TopicRootAdapter.this.f47813n;
            C13961e0 c13961e0 = this.f47818a;
            boolean zMo53758n = interfaceC13957c0.mo53758n(c13961e0.itemView, c13961e0.f47862H, c13961e0.f47896z, this.f47819b);
            NBSActionInstrumentation.onLongClickEventExit();
            return zMo53758n;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$b */
    public class C13954b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47821a;

        /* renamed from: b */
        public final /* synthetic */ TopicFolder f47822b;

        public C13954b(final Topic val$topic, final TopicFolder val$folder) {
            this.f47821a = val$topic;
            this.f47822b = val$folder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            if (TopicRootAdapter.this.f47813n != null) {
                TopicRootAdapter.this.f47813n.mo53761q(this.f47821a, this.f47822b, checked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$c */
    public class ViewOnClickListenerC13956c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47838a;

        public ViewOnClickListenerC13956c(final Topic val$topic) {
            this.f47838a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f47838a.getIsAnonymous() != 1) {
                TopicRootAdapter.this.f47813n.mo53759o(this.f47838a.getCreate_puid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$c0 */
    public interface InterfaceC13957c0 {
        /* renamed from: a */
        CourseGroupClassItem mo53745a();

        /* renamed from: b */
        void mo53746b(Topic topic);

        /* renamed from: c */
        void mo53747c(Topic topic);

        /* renamed from: d */
        boolean mo53748d(Topic item);

        /* renamed from: e */
        boolean mo53749e();

        /* renamed from: f */
        boolean mo53750f();

        /* renamed from: g */
        void mo53751g(Topic topic, boolean isTopTopic, View v11);

        /* renamed from: h */
        void mo53752h(Topic topic);

        /* renamed from: i */
        boolean mo53753i(TopicFolder item);

        /* renamed from: j */
        void mo53754j(Topic topic, boolean isTopTopic);

        /* renamed from: k */
        void mo53755k(View contentCover, View attachmentCover, Topic topic, Attachment attachment);

        /* renamed from: l */
        void mo53756l(Topic topic);

        /* renamed from: m */
        void mo53757m(Topic topic);

        /* renamed from: n */
        boolean mo53758n(View mItemView, View contentCover, View attachmentCover, Topic topic);

        /* renamed from: o */
        void mo53759o(String userId);

        /* renamed from: p */
        boolean mo53760p();

        /* renamed from: q */
        void mo53761q(Topic topic, TopicFolder folder, boolean checked);

        /* renamed from: r */
        boolean mo53762r(View itemView, TopicFolder folder);

        /* renamed from: s */
        boolean mo53763s(Topic topic, TopicFolder folder);

        /* renamed from: t */
        void mo53764t(TopicFolder folder);

        /* renamed from: u */
        void mo53765u(TopicFolder folder, View v11);

        /* renamed from: v */
        void mo53766v(TopicFolder folder);

        /* renamed from: w */
        void mo53767w(TopicFolder folder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$d */
    public class ViewOnClickListenerC13958d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47840a;

        public ViewOnClickListenerC13958d(final Topic val$topic) {
            this.f47840a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f47840a.getIsAnonymous() != 1) {
                TopicRootAdapter.this.f47813n.mo53759o(this.f47840a.getCreate_puid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$e */
    public class ViewOnClickListenerC13960e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f47851a;

        /* renamed from: b */
        public final /* synthetic */ C13961e0 f47852b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$e$a */
        public class a implements PopupWindow.OnDismissListener {
            public a() {
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewOnClickListenerC13960e.this.f47852b.f47868N.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.topic_arrow_down, 0);
            }
        }

        public ViewOnClickListenerC13960e(final String val$clazzName, final C13961e0 val$holder) {
            this.f47851a = val$clazzName;
            this.f47852b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            View viewInflate = LayoutInflater.from(TopicRootAdapter.this.f47806g).inflate(C8207R.layout.topic_clazz_info_popwin, (ViewGroup) null);
            PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2);
            ((TextView) viewInflate.findViewById(C8207R.id.popwin_tv_clazz)).setText(this.f47851a);
            popupWindow.setOutsideTouchable(true);
            popupWindow.setFocusable(true);
            popupWindow.setAnimationStyle(C25727R.style.popup_window);
            this.f47852b.f47868N.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.topic_arrow_up, 0);
            popupWindow.showAsDropDown(v11);
            popupWindow.setOnDismissListener(new a());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$f */
    public class ViewOnClickListenerC13962f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicLabelArray f47897a;

        /* renamed from: b */
        public final /* synthetic */ String f47898b;

        public ViewOnClickListenerC13962f(final TopicLabelArray val$tagInfo, final String val$finalGroupId) {
            this.f47897a = val$tagInfo;
            this.f47898b = val$finalGroupId;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (this.f47897a != null) {
                C14125v.m54303r(TopicRootAdapter.this.f47806g, this.f47898b, this.f47897a.getName(), this.f47897a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$g */
    public class C13963g extends AbstractC32285a {
        public C13963g(List datas) {
            super(datas);
        }

        @Override // com.zhy.view.flowlayout.AbstractC32285a
        /* renamed from: d */
        public View mo53768d(FlowLayout parent, final int position, Object sf1) {
            View viewInflate = LayoutInflater.from(TopicRootAdapter.this.f47806g).inflate(C8207R.layout.layout_topic_list_tabs, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_tab_name);
            if (sf1 instanceof TopicTagsInfo) {
                textView.setText("" + ((TopicTagsInfo) sf1).getName());
            }
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$h */
    public class ViewOnClickListenerC13964h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47901a;

        /* renamed from: b */
        public final /* synthetic */ C13961e0 f47902b;

        public ViewOnClickListenerC13964h(final Topic val$topic, final C13961e0 val$holder) {
            this.f47901a = val$topic;
            this.f47902b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicRootAdapter.this.f47813n != null) {
                TopicRootAdapter.this.f47813n.mo53751g(this.f47901a, false, this.f47902b.f47885o);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$i */
    public class C13965i extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ PrefixItem.PrefixFolder f47904a;

        public C13965i(final PrefixItem.PrefixFolder val$prefixFolder) {
            this.f47904a = val$prefixFolder;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            Context context = TopicRootAdapter.this.f47806g;
            PrefixItem.PrefixFolder prefixFolder = this.f47904a;
            C14125v.m54301p(context, prefixFolder.circleId, (int) prefixFolder.folderId, prefixFolder.folderName, TopicRootAdapter.this.f47813n.mo53745a());
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.setColor(Color.parseColor(WheelView.f45509w));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$j */
    public class C13966j extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ String f47906a;

        /* renamed from: b */
        public final /* synthetic */ TopicLabelArray f47907b;

        public C13966j(final String val$finalGroupId, final TopicLabelArray val$topicLabel) {
            this.f47906a = val$finalGroupId;
            this.f47907b = val$topicLabel;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C14125v.m54303r(TopicRootAdapter.this.f47806g, this.f47906a, this.f47907b.getName(), this.f47907b);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.setColor(Color.parseColor(WheelView.f45509w));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$k */
    public class ViewOnClickListenerC13967k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C13959d0 f47909a;

        /* renamed from: b */
        public final /* synthetic */ Topic f47910b;

        public ViewOnClickListenerC13967k(final C13959d0 val$topSignHolder, final Topic val$topic) {
            this.f47909a = val$topSignHolder;
            this.f47910b = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f47909a.f47843b.setVisibility(8);
            TopicRootAdapter.this.f47813n.mo53754j(this.f47910b, true);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$l */
    public class ViewOnClickListenerC13968l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47912a;

        public ViewOnClickListenerC13968l(final Topic val$topic) {
            this.f47912a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootAdapter.this.f47813n.mo53757m(this.f47912a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$m */
    public class C13969m implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ C13961e0 f47914a;

        /* renamed from: b */
        public final /* synthetic */ Topic f47915b;

        public C13969m(final C13961e0 val$holder, final Topic val$topic) {
            this.f47914a = val$holder;
            this.f47915b = val$topic;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            if (TopicRootAdapter.this.f47813n == null) {
                return false;
            }
            InterfaceC13957c0 interfaceC13957c0 = TopicRootAdapter.this.f47813n;
            C13961e0 c13961e0 = this.f47914a;
            interfaceC13957c0.mo53755k(c13961e0.f47888r, c13961e0.f47896z, this.f47915b, attachmentView.getAttachment());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$n */
    public class ViewOnClickListenerC13970n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47917a;

        /* renamed from: b */
        public final /* synthetic */ LastReply f47918b;

        public ViewOnClickListenerC13970n(final Topic val$topic, final LastReply val$lastReply) {
            this.f47917a = val$topic;
            this.f47918b = val$lastReply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f47917a.getIsAnonymous() != 1) {
                TopicRootAdapter.this.f47813n.mo53759o(this.f47918b.getPuid() + "");
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$o */
    public class ViewOnClickListenerC13971o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47920a;

        public ViewOnClickListenerC13971o(final Topic val$topic) {
            this.f47920a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootAdapter.this.f47813n.mo53754j(this.f47920a, false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$p */
    public class ViewOnClickListenerC13972p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47922a;

        public ViewOnClickListenerC13972p(final Topic val$topic) {
            this.f47922a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            TopicRootAdapter.this.f47813n.mo53752h(this.f47922a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$q */
    public class ViewOnClickListenerC13973q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47924a;

        public ViewOnClickListenerC13973q(final Topic val$topic) {
            this.f47924a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootAdapter.this.f47813n.mo53756l(this.f47924a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$r */
    public class ViewOnClickListenerC13974r implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47926a;

        public ViewOnClickListenerC13974r(final Topic val$topic) {
            this.f47926a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootAdapter.this.f47813n.mo53747c(this.f47926a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$s */
    public class ViewOnClickListenerC13975s implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47928a;

        public ViewOnClickListenerC13975s(final Topic val$topic) {
            this.f47928a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootAdapter.this.f47813n.mo53746b(this.f47928a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$t */
    public class ViewOnLongClickListenerC13976t implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ C13959d0 f47930a;

        /* renamed from: b */
        public final /* synthetic */ Topic f47931b;

        public ViewOnLongClickListenerC13976t(final C13959d0 val$topSignHolder, final Topic val$topic) {
            this.f47930a = val$topSignHolder;
            this.f47931b = val$topic;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            InterfaceC13957c0 interfaceC13957c0 = TopicRootAdapter.this.f47813n;
            C13959d0 c13959d0 = this.f47930a;
            boolean zMo53758n = interfaceC13957c0.mo53758n(c13959d0.f47845d, c13959d0.f47847f, null, this.f47931b);
            NBSActionInstrumentation.onLongClickEventExit();
            return zMo53758n;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$u */
    public class ViewOnClickListenerC13977u implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f47933a;

        public ViewOnClickListenerC13977u(final TopicFolder val$folder) {
            this.f47933a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootAdapter.this.f47813n.mo53765u(this.f47933a, v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$v */
    public class ViewOnClickListenerC13978v implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f47935a;

        public ViewOnClickListenerC13978v(final TopicFolder val$folder) {
            this.f47935a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootAdapter.this.f47813n.mo53766v(this.f47935a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$w */
    public class ViewOnClickListenerC13979w implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f47937a;

        public ViewOnClickListenerC13979w(final TopicFolder val$folder) {
            this.f47937a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootAdapter.this.f47813n.mo53764t(this.f47937a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$x */
    public class ViewOnClickListenerC13980x implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f47939a;

        public ViewOnClickListenerC13980x(final TopicFolder val$folder) {
            this.f47939a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootAdapter.this.f47813n.mo53767w(this.f47939a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$y */
    public class ViewOnLongClickListenerC13981y implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f47941a;

        public ViewOnLongClickListenerC13981y(final TopicFolder val$folder) {
            this.f47941a = val$folder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            boolean zMo53762r = TopicRootAdapter.this.f47813n.mo53762r(v11, this.f47941a);
            NBSActionInstrumentation.onLongClickEventExit();
            return zMo53762r;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$z */
    public class ViewOnClickListenerC13982z implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f47943a;

        public ViewOnClickListenerC13982z(final Topic val$topic) {
            this.f47943a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootAdapter.this.f47813n.mo53751g(this.f47943a, false, v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: r */
    private int m53705r(List<Attachment> list_attachment) {
        if (list_attachment != null && !list_attachment.isEmpty()) {
            for (int i11 = 0; i11 < list_attachment.size(); i11++) {
                if (list_attachment.get(i11).getAttachmentType() != 29) {
                    return i11;
                }
            }
            if (list_attachment.size() > 6) {
                return 6;
            }
        }
        return -1;
    }

    /* renamed from: B */
    public final void m53707B(CheckBox pCheckBox, Topic topic, TopicFolder folder) {
        pCheckBox.setOnCheckedChangeListener(null);
        boolean zMo53753i = false;
        if (this.f47802c) {
            pCheckBox.setVisibility(0);
        } else {
            pCheckBox.setVisibility(8);
        }
        if (topic != null ? this.f47813n.mo53763s(topic, null) : folder != null ? this.f47813n.mo53763s(null, folder) : false) {
            pCheckBox.setChecked(true);
        } else {
            if (topic != null) {
                zMo53753i = this.f47813n.mo53748d(topic);
            } else if (folder != null) {
                zMo53753i = this.f47813n.mo53753i(folder);
            }
            pCheckBox.setChecked(zMo53753i);
        }
        if (!pCheckBox.isEnabled()) {
            pCheckBox.setButtonDrawable(C8207R.drawable.checkbox_unnable);
        } else {
            pCheckBox.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            pCheckBox.setOnCheckedChangeListener(new C13954b(topic, folder));
        }
    }

    /* renamed from: V */
    public final int m53727V(Topic pTopic) {
        if (pTopic != null) {
            List<Attachment> arrayList = pTopic.getAttachment() == null ? new ArrayList<>() : pTopic.getAttachment();
            List<TopicImage> arrayList2 = pTopic.getContent_imgs() == null ? new ArrayList<>() : pTopic.getContent_imgs();
            if (!TextUtils.isEmpty(pTopic.getTitle()) && TextUtils.isEmpty(pTopic.getContent()) && arrayList.isEmpty() && arrayList2.isEmpty()) {
                return 0;
            }
            if (!TextUtils.isEmpty(pTopic.getTitle()) && !TextUtils.isEmpty(pTopic.getContent()) && arrayList.isEmpty() && arrayList2.isEmpty()) {
                return 1;
            }
            if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                return 2;
            }
        }
        return 0;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$b0 */
    public static class C13955b0 extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f47824a;

        /* renamed from: b */
        public TextView f47825b;

        /* renamed from: c */
        public TextView f47826c;

        /* renamed from: d */
        public TextView f47827d;

        /* renamed from: e */
        public View f47828e;

        /* renamed from: f */
        public TextView f47829f;

        /* renamed from: g */
        public View f47830g;

        /* renamed from: h */
        public ImageView f47831h;

        /* renamed from: i */
        public View f47832i;

        /* renamed from: j */
        public View f47833j;

        /* renamed from: k */
        public CheckBox f47834k;

        /* renamed from: l */
        public ImageView f47835l;

        /* renamed from: m */
        public View f47836m;

        /* renamed from: n */
        public View f47837n;

        public C13955b0(View itemView) {
            super(itemView);
            this.f47828e = itemView;
            this.f47829f = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f47830g = itemView.findViewById(C8207R.id.cover);
            this.f47831h = (ImageView) itemView.findViewById(C8207R.id.ivRedTag);
            this.f47832i = itemView.findViewById(C8207R.id.view_deliver);
            this.f47825b = (TextView) itemView.findViewById(C8207R.id.tv_topicfolder_move);
            this.f47826c = (TextView) itemView.findViewById(C8207R.id.tv_topicfolder_delete);
            this.f47827d = (TextView) itemView.findViewById(C8207R.id.tv_topicfolder_updata);
            this.f47833j = (LinearLayout) itemView.findViewById(C8207R.id.mainView);
            this.f47824a = (TextView) itemView.findViewById(C8207R.id.tv_group_count);
            this.f47834k = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
            this.f47835l = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f47836m = itemView.findViewById(C8207R.id.bottom_dliver);
            this.f47837n = itemView.findViewById(C8207R.id.leftButtons);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$d0 */
    public static class C13959d0 extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f47842a;

        /* renamed from: b */
        public TextView f47843b;

        /* renamed from: c */
        public ImageView f47844c;

        /* renamed from: d */
        public View f47845d;

        /* renamed from: e */
        public TextView f47846e;

        /* renamed from: f */
        public View f47847f;

        /* renamed from: g */
        public View f47848g;

        /* renamed from: h */
        public View f47849h;

        /* renamed from: i */
        public View f47850i;

        public C13959d0(View itemView) {
            super(itemView);
            this.f47845d = itemView;
            this.f47846e = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f47847f = itemView.findViewById(C8207R.id.cover);
            this.f47844c = (ImageView) itemView.findViewById(C8207R.id.ivMissionHeader);
            this.f47843b = (TextView) itemView.findViewById(C8207R.id.tvNotReadTag);
            this.f47842a = (TextView) itemView.findViewById(C8207R.id.tv_tag);
            this.f47848g = itemView.findViewById(C8207R.id.viewDiveder);
            this.f47849h = itemView.findViewById(C8207R.id.viewDiveder);
            this.f47850i = itemView.findViewById(C8207R.id.tvDigest);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootAdapter$e0 */
    public static class C13961e0 extends RecyclerView.ViewHolder {

        /* renamed from: A */
        public ImageView f47855A;

        /* renamed from: B */
        public TextView f47856B;

        /* renamed from: C */
        public FrameLayout f47857C;

        /* renamed from: D */
        public FrameLayout f47858D;

        /* renamed from: E */
        public FrameLayout f47859E;

        /* renamed from: F */
        public View f47860F;

        /* renamed from: G */
        public View f47861G;

        /* renamed from: H */
        public View f47862H;

        /* renamed from: I */
        public CheckBox f47863I;

        /* renamed from: J */
        public View f47864J;

        /* renamed from: K */
        public View f47865K;

        /* renamed from: L */
        public TagFlowLayout f47866L;

        /* renamed from: M */
        public FlowLayout f47867M;

        /* renamed from: N */
        public TextView f47868N;

        /* renamed from: O */
        public ImageView f47869O;

        /* renamed from: P */
        public ImageView f47870P;

        /* renamed from: a */
        public TextView f47871a;

        /* renamed from: b */
        public DynamicItemImageAndVideoLayout f47872b;

        /* renamed from: c */
        public View f47873c;

        /* renamed from: d */
        public CircleImageView f47874d;

        /* renamed from: e */
        public TextView f47875e;

        /* renamed from: f */
        public StatisUserDataView f47876f;

        /* renamed from: g */
        public Button f47877g;

        /* renamed from: h */
        public TextView f47878h;

        /* renamed from: i */
        public TextView f47879i;

        /* renamed from: j */
        public ImageView f47880j;

        /* renamed from: k */
        public View f47881k;

        /* renamed from: l */
        public TextView f47882l;

        /* renamed from: m */
        public TextView f47883m;

        /* renamed from: n */
        public View f47884n;

        /* renamed from: o */
        public TextView f47885o;

        /* renamed from: p */
        public TextView f47886p;

        /* renamed from: q */
        public View f47887q;

        /* renamed from: r */
        public AttachmentViewLayout f47888r;

        /* renamed from: s */
        public View f47889s;

        /* renamed from: t */
        public TextView f47890t;

        /* renamed from: u */
        public TextView f47891u;

        /* renamed from: v */
        public TextView f47892v;

        /* renamed from: w */
        public TextView f47893w;

        /* renamed from: x */
        public TextView f47894x;

        /* renamed from: y */
        public View f47895y;

        /* renamed from: z */
        public View f47896z;

        public C13961e0(View itemView) {
            super(itemView);
            this.f47873c = itemView;
            this.f47874d = (CircleImageView) itemView.findViewById(C8207R.id.iv_avatar);
            this.f47875e = (TextView) itemView.findViewById(C8207R.id.tv_author);
            this.f47876f = (StatisUserDataView) itemView.findViewById(C8207R.id.flower);
            this.f47877g = (Button) itemView.findViewById(C8207R.id.btn_attention);
            this.f47878h = (TextView) itemView.findViewById(C8207R.id.tv_unit);
            this.f47879i = (TextView) itemView.findViewById(C8207R.id.tv_role);
            this.f47880j = (ImageView) itemView.findViewById(C8207R.id.tvTeacherTag);
            this.f47881k = itemView.findViewById(C8207R.id.title);
            this.f47882l = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f47883m = (TextView) itemView.findViewById(C8207R.id.tv_title_tag);
            this.f47884n = itemView.findViewById(C8207R.id.text);
            this.f47885o = (TextView) itemView.findViewById(C8207R.id.tv_text);
            this.f47886p = (TextView) itemView.findViewById(C8207R.id.tv_text_tag);
            this.f47887q = itemView.findViewById(C8207R.id.image);
            this.f47872b = (DynamicItemImageAndVideoLayout) itemView.findViewById(C8207R.id.vg_images);
            this.f47888r = (AttachmentViewLayout) itemView.findViewById(C8207R.id.attachment);
            this.f47889s = itemView.findViewById(C8207R.id.reply);
            this.f47890t = (TextView) itemView.findViewById(C8207R.id.tv_replier);
            this.f47891u = (TextView) itemView.findViewById(C8207R.id.tv_reply_text);
            this.f47892v = (TextView) itemView.findViewById(C8207R.id.tv_publish_time);
            this.f47871a = (TextView) itemView.findViewById(C8207R.id.btn_share);
            this.f47893w = (TextView) itemView.findViewById(C8207R.id.btn_praise);
            this.f47894x = (TextView) itemView.findViewById(C8207R.id.btn_reply);
            this.f47895y = itemView.findViewById(C8207R.id.content_cover);
            this.f47896z = itemView.findViewById(C8207R.id.attachment_cover);
            this.f47855A = (ImageView) itemView.findViewById(C8207R.id.ivUnreadTag);
            this.f47856B = (TextView) itemView.findViewById(C8207R.id.tv_reply);
            this.f47857C = (FrameLayout) itemView.findViewById(C8207R.id.flPraise);
            this.f47858D = (FrameLayout) itemView.findViewById(C8207R.id.flShare);
            this.f47859E = (FrameLayout) itemView.findViewById(C8207R.id.flReply);
            this.f47860F = itemView.findViewById(C8207R.id.dliver);
            this.f47861G = itemView.findViewById(C8207R.id.bottom_dliver);
            this.f47862H = itemView.findViewById(C8207R.id.view_cover);
            this.f47863I = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
            this.f47865K = itemView.findViewById(C8207R.id.ll_attachment_tags_view);
            this.f47864J = itemView.findViewById(C8207R.id.ll_tabs_view);
            this.f47867M = (FlowLayout) itemView.findViewById(C8207R.id.id_attachment_tags);
            this.f47866L = (TagFlowLayout) itemView.findViewById(C8207R.id.id_flowlayout_tags);
            this.f47868N = (TextView) itemView.findViewById(C8207R.id.tv_topic_class_info);
            this.f47869O = (ImageView) itemView.findViewById(C8207R.id.userTitle);
            this.f47870P = (ImageView) itemView.findViewById(C8207R.id.userTitles);
        }
    }

    /* renamed from: A */
    private void m53701A(Topic topic) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(1);
        sourceData.setTopic(topic);
        C13449m.m51823M(this.f47806g, sourceData);
    }

    /* renamed from: q */
    private String m53704q(Topic topic) {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<CourseGroupClassItem> arrayList = this.f47805f;
        if (arrayList == null || arrayList.size() == 0) {
            return sb2.toString();
        }
        String tags = topic.getTags();
        if (C26117w.m106867s(tags)) {
            return "";
        }
        if (tags.contains(C14531c.a.f50189c)) {
            return "全部班级";
        }
        String[] strArrSplit = tags.split(",");
        if (strArrSplit.length == 0) {
            return sb2.toString();
        }
        for (String str : strArrSplit) {
            Iterator<CourseGroupClassItem> it = this.f47805f.iterator();
            while (true) {
                if (it.hasNext()) {
                    CourseGroupClassItem next = it.next();
                    if (str.contains(next.getClassId())) {
                        sb2.append(next.getbName());
                        sb2.append("、");
                        break;
                    }
                }
            }
        }
        return sb2.length() + (-1) < 0 ? sb2.toString() : sb2.substring(0, sb2.length() - 1);
    }

    /* renamed from: u */
    private ArrayList<Attachment> m53706u(List<Attachment> list_attachment) {
        if (list_attachment == null || list_attachment.isEmpty()) {
            return null;
        }
        ArrayList<Attachment> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < list_attachment.size(); i11++) {
            Attachment attachment = list_attachment.get(i11);
            if (attachment.getAttachmentType() == 29) {
                arrayList.add(attachment);
            }
        }
        return arrayList;
    }

    /* renamed from: D */
    public final void m53709D(C13961e0 holder, final List<TopicLabelArray> topicLabel, Topic topic) {
        if (topicLabel == null || topicLabel.size() <= 0) {
            holder.f47867M.removeAllViews();
            holder.f47865K.setVisibility(8);
            return;
        }
        topicLabel.add(0, null);
        holder.f47867M.removeAllViews();
        holder.f47865K.setVisibility(0);
        String id2 = (topic == null || topic.getGroup() == null) ? "" : topic.getGroup().getId();
        for (int i11 = 0; i11 < topicLabel.size(); i11++) {
            holder.f47867M.addView(m53739t(topicLabel, i11, id2));
        }
    }

    /* renamed from: F */
    public void m53711F(boolean pChoiceModel) {
        this.f47802c = pChoiceModel;
    }

    /* renamed from: G */
    public final void m53712G(C13961e0 holder, Topic topic) {
        if (this.f47804e) {
            holder.f47868N.setVisibility(8);
            return;
        }
        String strM53704q = m53704q(topic);
        if (C26117w.m106867s(strM53704q)) {
            holder.f47868N.setVisibility(8);
            return;
        }
        if (holder.f47868N.getPaint().measureText(strM53704q) >= ((int) C6514d.m23592a(this.f47806g, 185.0f))) {
            holder.f47868N.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.topic_arrow_down, 0);
            holder.f47868N.setMaxLines(1);
            holder.f47868N.setOnClickListener(new ViewOnClickListenerC13960e(strM53704q, holder));
        } else {
            holder.f47868N.setOnClickListener(null);
            holder.f47868N.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        holder.f47868N.setText(strM53704q);
        holder.f47868N.setVisibility(0);
    }

    /* renamed from: H */
    public void m53713H(ArrayList<CourseGroupClassItem> classItems) {
        this.f47805f = classItems;
    }

    /* renamed from: J */
    public void m53715J(boolean footIsShow) {
        this.f47801b = footIsShow;
    }

    /* renamed from: K */
    public void m53716K(boolean headerLayout) {
        this.f47803d = headerLayout;
    }

    /* renamed from: L */
    public void m53717L(boolean state) {
        this.f47804e = state;
    }

    /* renamed from: P */
    public void m53721P(C16694s1 liveHelper) {
        this.f47812m = liveHelper;
    }

    /* renamed from: Q */
    public final void m53722Q(C13961e0 holder, final Topic topic) {
        int manager;
        if (topic == null) {
            return;
        }
        Group group = topic.getGroup();
        if (group == null) {
            holder.f47879i.setVisibility(8);
            return;
        }
        if (group.getShowManager() != 1) {
            holder.f47879i.setVisibility(8);
            return;
        }
        holder.f47879i.setVisibility(0);
        List<ManagersBean> managers = group.getManagers();
        if (managers == null || managers.isEmpty()) {
            manager = 0;
        } else {
            String create_puid = topic.getCreate_puid();
            for (ManagersBean managersBean : managers) {
                if (TextUtils.equals(create_puid + "", managersBean.getPuid())) {
                    manager = managersBean.getManager();
                    break;
                }
            }
            manager = 0;
        }
        if (manager == 5) {
            holder.f47879i.setText(this.f47806g.getString(C8207R.string.topiclist_code_Owner));
            holder.f47879i.setBackgroundResource(C8207R.drawable.radius_0099ff_bl_br_3dp);
            holder.f47879i.setVisibility(0);
        } else {
            if (manager != 1) {
                holder.f47879i.setVisibility(8);
                return;
            }
            holder.f47879i.setText(this.f47806g.getString(C8207R.string.topiclist_code_Admin));
            holder.f47879i.setBackgroundResource(C8207R.drawable.radius_ff9500_bl_br_3dp);
            holder.f47879i.setVisibility(0);
        }
    }

    /* renamed from: R */
    public void m53723R(InterfaceC13957c0 onOperateCallbacks) {
        this.f47813n = onOperateCallbacks;
    }

    /* renamed from: T */
    public final void m53725T(C13961e0 holder, final Topic topic) {
        int manager;
        if (topic == null) {
            return;
        }
        Group group = topic.getGroup();
        if (group == null || group.getDeptId() != 10000) {
            holder.f47880j.setVisibility(8);
            return;
        }
        List<ManagersBean> managers = group.getManagers();
        if (managers == null || managers.isEmpty()) {
            return;
        }
        String create_puid = topic.getCreate_puid();
        Iterator<ManagersBean> it = managers.iterator();
        while (true) {
            if (!it.hasNext()) {
                manager = 0;
                break;
            }
            ManagersBean next = it.next();
            if (TextUtils.equals(create_puid + "", next.getPuid())) {
                manager = next.getManager();
                break;
            }
        }
        if (manager != 0) {
            holder.f47880j.setVisibility(0);
        } else {
            holder.f47880j.setVisibility(8);
        }
    }

    /* renamed from: W */
    public void m53728W(C13959d0 holder, Topic topTopic) {
        AttChatCourse att_chat_course;
        AttMission att_mission;
        holder.f47843b.setVisibility(8);
        if (topTopic.getAlreadlyRead() == 1 && topTopic.getRemind() == 1) {
            holder.f47843b.setVisibility(0);
        } else {
            holder.f47843b.setVisibility(8);
        }
        if (topTopic.getChoice() == 1) {
            holder.f47850i.setVisibility(0);
        } else {
            holder.f47850i.setVisibility(8);
        }
        String title = topTopic.getTitle();
        List<Attachment> attachment = topTopic.getAttachment();
        if (C26117w.m106865q(title)) {
            title = topTopic.getContent();
        }
        if (C26117w.m106865q(title) && topTopic.getContent_imgs() != null && !topTopic.getContent_imgs().isEmpty()) {
            title = "[图片]";
        }
        if (C26117w.m106865q(title) && attachment != null && !attachment.isEmpty()) {
            title = "[附件]";
        }
        if (attachment != null && !attachment.isEmpty()) {
            if (topTopic.isActiveTopic() && (att_mission = attachment.get(0).getAtt_mission()) != null) {
                int atype = att_mission.getAtype();
                if (atype == 37) {
                    AttChatGroup att_chat_group = attachment.get(0).getAtt_chat_group();
                    if (att_chat_group != null) {
                        title = "[群聊]" + att_chat_group.getGroupName();
                    }
                } else if (atype == 34) {
                    title = "[通知]" + att_mission.getTitle();
                } else if (atype == 2) {
                    title = "[签到]" + att_mission.getTitle();
                }
            }
            if (!attachment.isEmpty()) {
                Iterator<Attachment> it = attachment.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Attachment next = it.next();
                    if (next.getAttachmentType() == 15 && (att_chat_course = next.getAtt_chat_course()) != null && att_chat_course.getType() == 1) {
                        String title2 = topTopic.getTitle();
                        if (C26117w.m106865q(title2)) {
                            title2 = topTopic.getContent();
                        }
                        if (C26117w.m106867s(title2)) {
                            title2 = att_chat_course.getTitle();
                        }
                        title = "[签到]" + title2;
                    }
                }
            }
        }
        holder.f47846e.setText(title);
    }

    /* renamed from: X */
    public final void m53729X(C13961e0 holder, final Topic topic) {
        holder.f47895y.setBackgroundColor(0);
        holder.f47896z.setBackgroundColor(0);
        C26119y.m106942q(this.f47806g, ImageUrlBuilder.m98169l(topic.getPhoto()).m98180k(120).m98171b(), holder.f47874d, C25727R.drawable.icon_user_head_portrait);
        holder.f47874d.setOnClickListener(new ViewOnClickListenerC13956c(topic));
        holder.f47875e.setText(topic.getCreaterName());
        holder.f47875e.setOnClickListener(new ViewOnClickListenerC13958d(topic));
        m53733b0(holder, topic);
        m53710E(holder, topic);
        m53732a0(holder.f47855A, topic);
        m53731Z(holder.f47856B, topic);
        m53712G(holder, topic);
        if (topic.getGroup() == null || topic.getGroup().getIsShowCompanyValue() != 1 || C26117w.m106867s(topic.getCreaterFacility())) {
            holder.f47878h.setVisibility(8);
        } else {
            holder.f47878h.setText(topic.getCreaterFacility());
            holder.f47878h.setVisibility(0);
        }
        m53726U(holder, topic);
        m53719N(holder, topic);
        m53720O(holder, topic);
        m53714I(holder, topic);
        m53707B(holder.f47863I, topic, null);
        m53730Y(holder, topic);
        m53722Q(holder, topic);
        m53725T(holder, topic);
        m53736e0(holder, topic);
    }

    /* renamed from: Y */
    public final void m53730Y(C13961e0 holder, final Topic topic) {
        if (topic == null) {
            holder.f47864J.setVisibility(8);
            return;
        }
        List<TopicTagsInfo> label = topic.getLabel();
        if (label == null || label.isEmpty()) {
            holder.f47864J.setVisibility(8);
            return;
        }
        holder.f47864J.setVisibility(0);
        holder.f47866L.setAdapter(new C13963g(label));
    }

    /* renamed from: b0 */
    public final void m53733b0(C13961e0 holder, Topic topic) {
        holder.f47876f.setVisibility(8);
    }

    /* renamed from: d0 */
    public final void m53735d0(C13961e0 holder, final Topic mTopic) {
        if (mTopic == null || mTopic.getUserTitle() == null) {
            holder.f47869O.setVisibility(8);
            return;
        }
        UserTitle userTitle = mTopic.getUserTitle();
        if (C26117w.m106867s(userTitle.getLogo())) {
            holder.f47869O.setVisibility(8);
            return;
        }
        holder.f47869O.setVisibility(0);
        if (userTitle.getHeight() <= 0 || userTitle.getWidth() <= 0) {
            holder.f47869O.setVisibility(8);
            return;
        }
        int width = (int) ((userTitle.getWidth() / userTitle.getHeight()) * C6514d.m23592a(this.f47806g, 18.0f));
        ViewGroup.LayoutParams layoutParams = holder.f47869O.getLayoutParams();
        layoutParams.width = width;
        holder.f47869O.setLayoutParams(layoutParams);
        C26119y.m106942q(this.f47806g, userTitle.getLogo(), holder.f47869O, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: e0 */
    public final void m53736e0(C13961e0 holder, final Topic mTopic) {
        if (mTopic == null || mTopic.getUserTitles() == null) {
            holder.f47869O.setVisibility(8);
            holder.f47870P.setVisibility(8);
            return;
        }
        List<UserTitle> userTitles = mTopic.getUserTitles();
        if (userTitles.size() == 1) {
            m53734c0(holder.f47869O, userTitles.get(0));
        } else if (userTitles.size() > 1) {
            m53734c0(holder.f47869O, userTitles.get(0));
            m53734c0(holder.f47870P, userTitles.get(1));
        }
    }

    public Object getItem(int position) {
        return position < this.f47809j.size() ? this.f47809j.get(position) : position < this.f47808i.size() + this.f47809j.size() ? this.f47808i.get(position - this.f47809j.size()) : position < (this.f47808i.size() + this.f47809j.size()) + this.f47810k.size() ? this.f47810k.get((position - this.f47808i.size()) - this.f47809j.size()) : this.f47800a.get(((position - this.f47808i.size()) - this.f47809j.size()) - this.f47810k.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f47808i.size() + this.f47809j.size() + this.f47810k.size() + this.f47800a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position < this.f47809j.size() ? ItemType.FOLDER.ordinal() : position < this.f47808i.size() + this.f47809j.size() ? ItemType.TOP_SIGN_TOPIC.ordinal() : position < (this.f47808i.size() + this.f47809j.size()) + this.f47810k.size() ? ItemType.TOPIC.ordinal() : ItemType.FOOTER.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == ItemType.TOP_SIGN_TOPIC.ordinal()) {
            return new C13959d0(this.f47807h.inflate(C8207R.layout.item_top_sign_topic, parent, false));
        }
        if (viewType == ItemType.FOLDER.ordinal()) {
            View viewInflate = this.f47807h.inflate(C8207R.layout.item_topic_folder, parent, false);
            viewInflate.setTag(new C13955b0(viewInflate));
            return new C13955b0(viewInflate);
        }
        if (viewType != ItemType.TOPIC.ordinal()) {
            return new FooterViewHolder(this.f47800a.get(0));
        }
        TopicRootItemView topicRootItemView = (TopicRootItemView) this.f47807h.inflate(C8207R.layout.item_root_topic, parent, false);
        topicRootItemView.setTag(new C13961e0(topicRootItemView));
        topicRootItemView.setChoiceModel(this.f47802c);
        return new C13961e0(topicRootItemView);
    }

    /* renamed from: p */
    public void m53737p(View footer) {
        this.f47800a.add(footer);
    }

    /* renamed from: s */
    public List<View> m53738s() {
        return this.f47800a;
    }

    /* renamed from: v */
    public final void m53740v(SpannableString spannableString, TextView tvContent, PrefixItem.PrefixFolder prefixFolder) {
        if (prefixFolder != null) {
            try {
                if (!C26117w.m106867s(prefixFolder.folderName)) {
                    int iIndexOf = String.valueOf(spannableString).indexOf(prefixFolder.folderName);
                    if (iIndexOf < 0) {
                        return;
                    }
                    spannableString.setSpan(new C13965i(prefixFolder), iIndexOf, prefixFolder.folderName.length() + iIndexOf, 33);
                    tvContent.setMovementMethod(LinkMovementMethod.getInstance());
                    tvContent.setText(spannableString.toString().trim());
                    return;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        tvContent.setText(spannableString.toString().trim());
    }

    /* renamed from: x */
    public boolean m53742x() {
        return this.f47802c;
    }

    /* renamed from: y */
    public boolean m53743y() {
        return this.f47801b;
    }

    /* renamed from: z */
    public final boolean m53744z(Topic mTopic) {
        InterfaceC13957c0 interfaceC13957c0 = this.f47813n;
        CourseGroupClassItem courseGroupClassItemMo53745a = interfaceC13957c0 != null ? interfaceC13957c0.mo53745a() : null;
        Group group = mTopic.getGroup();
        return (group == null || group.getGroupAuth() == null || group.getGroupAuth().getShowReplyByClass() != 1 || courseGroupClassItemMo53745a == null || C26117w.m106852d(courseGroupClassItemMo53745a.getClassId(), "-1")) ? false : true;
    }

    public TopicRootAdapter(Context context, List<Topic> topSignTopicList, List<TopicFolder> folderList, List<Topic> topicList) {
        this.f47806g = context;
        this.f47807h = LayoutInflater.from(context);
        this.f47808i = topSignTopicList;
        this.f47809j = folderList;
        this.f47810k = topicList;
        this.f47811l = (int) ((C6515e.m23597b(C6515e.m23600e(context)).getWidth() - C6514d.m23592a(context, 100.0f)) / 3.0f);
        this.f47814o = C24207u.m98746M(context);
    }

    /* renamed from: C */
    public final void m53708C(final C13961e0 holder, final Topic topic, List<Attachment> list_attachment) {
        if (topic.getAttachment() != null && !topic.getAttachment().isEmpty()) {
            holder.f47888r.setOnItemLongClickListener(new C13969m(holder, topic));
            int iM53705r = m53705r(list_attachment);
            if (iM53705r != -1) {
                holder.f47888r.setVisibility(0);
                holder.f47888r.m31948n(list_attachment, iM53705r);
                return;
            } else {
                holder.f47888r.setVisibility(8);
                return;
            }
        }
        holder.f47888r.setVisibility(8);
    }

    /* renamed from: E */
    public final void m53710E(C13961e0 holder, final Topic topic) {
        if (topic.getIsAnonymous() == 1) {
            holder.f47877g.setVisibility(8);
            return;
        }
        holder.f47877g.setVisibility(8);
        if (this.f47814o != null && !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), topic.getCreate_puid()) && !this.f47814o.m98822j0(topic.getCreate_puid())) {
            holder.f47877g.setVisibility(0);
            holder.f47877g.setOnClickListener(new ViewOnClickListenerC13968l(topic));
        }
    }

    /* renamed from: I */
    public final void m53714I(C13961e0 holder, final Topic topic) {
        int allowViewReply;
        long create_time = topic.getCreate_time();
        if (create_time > 0) {
            holder.f47892v.setText(C22785o0.m91434a(create_time));
            holder.f47892v.setContentDescription(C10025l.m38286s(create_time));
            holder.f47892v.setVisibility(0);
        } else {
            holder.f47892v.setVisibility(8);
        }
        if (C39327a.f143039q) {
            holder.f47858D.setVisibility(8);
        }
        holder.f47858D.setOnClickListener(new ViewOnClickListenerC13973q(topic));
        holder.f47871a.setText(C8207R.string.topic_share);
        if (!topic.isShowPraiseCount()) {
            holder.f47893w.setText(C8207R.string.topic_like);
        } else {
            holder.f47893w.setText(topic.getS_praiseCount2());
        }
        if (topic.getIsPraise() == 0) {
            holder.f47893w.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.dynamic_prise, 0, 0, 0);
        } else {
            holder.f47893w.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.dynamic_prised, 0, 0, 0);
        }
        holder.f47857C.setOnClickListener(new ViewOnClickListenerC13974r(topic));
        if (topic.getQuoteInfo() != null && topic.getQuoteInfo().getReplySetting() != null) {
            allowViewReply = topic.getQuoteInfo().getReplySetting().getAllowViewReply();
        } else {
            allowViewReply = 1;
        }
        if (topic.isShowReplyCount() && !m53744z(topic) && (allowViewReply != 0 || topic.getTopicReplyTime() > 0 || !this.f47804e)) {
            holder.f47894x.setText(topic.getS_replyCount2());
        } else {
            holder.f47894x.setText(this.f47806g.getString(C8207R.string.topic_review));
        }
        holder.f47859E.setOnClickListener(new ViewOnClickListenerC13975s(topic));
    }

    /* renamed from: M */
    public final void m53718M(final C13961e0 holder, final Topic topic) {
        List<TopicImage> content_imgs = topic.getContent_imgs();
        List<Attachment> attachment = topic.getAttachment();
        ArrayList<Attachment> arrayListM53706u = m53706u(attachment);
        if (content_imgs != null && !content_imgs.isEmpty()) {
            holder.f47887q.setVisibility(0);
            holder.f47872b.setVisibility(0);
            content_imgs.size();
            if (arrayListM53706u != null && !arrayListM53706u.isEmpty()) {
                holder.f47872b.m74133n(content_imgs, arrayListM53706u);
                return;
            } else {
                holder.f47872b.m74133n(content_imgs, null);
                return;
            }
        }
        if (attachment != null && !attachment.isEmpty()) {
            if (arrayListM53706u != null && !arrayListM53706u.isEmpty()) {
                holder.f47872b.m74133n(null, arrayListM53706u);
                holder.f47887q.setVisibility(0);
                holder.f47872b.setVisibility(0);
                return;
            } else {
                holder.f47887q.setVisibility(8);
                holder.f47872b.setVisibility(8);
                return;
            }
        }
        holder.f47887q.setVisibility(8);
        holder.f47872b.setVisibility(8);
    }

    /* renamed from: N */
    public final void m53719N(final C13961e0 holder, final Topic topic) {
        List<TopicImage> content_imgs = topic.getContent_imgs();
        List<Attachment> attachment = topic.getAttachment();
        if (attachment != null) {
            attachment = new ArrayList(attachment);
        }
        holder.f47872b.m74133n(content_imgs, attachment);
        m53708C(holder, topic, attachment);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m53720O(C13961e0 holder, final Topic topic) {
        int allowViewReply;
        String content;
        LastReply lastReply = topic.getLastReply();
        if (topic.getQuoteInfo() != null && topic.getQuoteInfo().getReplySetting() != null) {
            allowViewReply = topic.getQuoteInfo().getReplySetting().getAllowViewReply();
        } else {
            allowViewReply = 1;
        }
        if (lastReply != null && lastReply.getUid() != 0 && (allowViewReply != 0 || topic.getTopicReplyTime() > 0 || !this.f47804e)) {
            String name = lastReply.getName();
            if (C26117w.m106865q(name)) {
                name = lastReply.getNick();
            }
            if (name == null) {
                name = "";
            }
            holder.f47890t.setText(name + ": ");
            holder.f47890t.setOnClickListener(new ViewOnClickListenerC13970n(topic, lastReply));
            if (lastReply.getContent() == null) {
                content = "";
            } else {
                content = lastReply.getContent();
            }
            Spannable smiledText = SmileUtils.getSmiledText(this.f47806g, (CharSequence) content, true);
            if (smiledText != null) {
                if (!C26117w.m106867s(((Object) smiledText) + "")) {
                    holder.f47891u.setText(smiledText);
                } else {
                    holder.f47891u.setText(content);
                }
            }
            holder.f47873c.setTag(holder);
            holder.f47891u.setTag(holder);
            holder.f47891u.setOnClickListener(new ViewOnClickListenerC13971o(topic));
            holder.f47889s.setOnClickListener(new ViewOnClickListenerC13972p(topic));
            Group group = topic.getGroup();
            if (group != null && group.getGroupAuth() != null) {
                if (group.getGroupAuth().getShowReplyByClass() == 1) {
                    if (TextUtils.equals(topic.getTags(), C14531c.a.f50189c)) {
                        holder.f47889s.setVisibility(8);
                        return;
                    } else {
                        holder.f47889s.setVisibility(0);
                        return;
                    }
                }
                holder.f47889s.setVisibility(0);
                return;
            }
            holder.f47889s.setVisibility(0);
            return;
        }
        holder.f47889s.setVisibility(8);
    }

    /* renamed from: S */
    public final String m53724S(String title) {
        String str = "";
        if (TextUtils.isEmpty(title)) {
            return "";
        }
        if (title.contains("\n")) {
            String[] strArrSplit = title.split("\n");
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                if (!TextUtils.isEmpty(strArrSplit[i11])) {
                    str = str + "\n" + strArrSplit[i11];
                }
            }
            if (!TextUtils.isEmpty(str)) {
                return str.substring(1, str.length());
            }
            return str;
        }
        return title;
    }

    /* renamed from: U */
    public final void m53726U(C13961e0 holder, Topic topic) {
        PrefixItem.PrefixFolder prefixFolder;
        int measuredHeight;
        PrefixItem prefixItem;
        int iM53727V = m53727V(topic);
        if (iM53727V == 0) {
            holder.f47885o.setMaxLines(3);
            holder.f47882l.setMaxLines(3);
        } else if (iM53727V == 1) {
            holder.f47885o.setMaxLines(5);
            holder.f47882l.setMaxLines(3);
        } else if (iM53727V == 2) {
            holder.f47885o.setMaxLines(3);
            holder.f47882l.setMaxLines(2);
        } else {
            holder.f47885o.setMaxLines(4);
            holder.f47882l.setMaxLines(4);
        }
        String content = topic.getContent();
        String str = "";
        if (C26117w.m106867s(content)) {
            content = "";
        }
        holder.f47885o.setText(content.trim());
        String strM53724S = m53724S(topic.getTitle());
        if (C26117w.m106867s(strM53724S)) {
            strM53724S = "";
        }
        holder.f47882l.setText(strM53724S);
        if (!C26117w.m106865q(strM53724S) && !topic.isActiveTopic()) {
            holder.f47881k.setVisibility(0);
        } else {
            holder.f47881k.setVisibility(8);
        }
        if (topic.getPrefix() != null && !topic.getPrefix().isEmpty() && (prefixItem = topic.getPrefix().get(0)) != null && prefixItem.getPrefixType() == 1 && prefixItem.getPrefixFolder() != null) {
            prefixFolder = prefixItem.getPrefixFolder();
            content = prefixFolder.folderName + content;
        } else {
            prefixFolder = null;
        }
        if (!C26117w.m106865q(content) && !topic.isActiveTopic()) {
            holder.f47884n.setVisibility(0);
        } else {
            holder.f47884n.setVisibility(8);
        }
        if (holder.f47881k.getVisibility() == 0) {
            holder.f47882l.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            measuredHeight = (int) (holder.f47882l.getMeasuredHeight() / C6514d.m23595d(this.f47806g, 18.0f));
        } else {
            measuredHeight = 0;
        }
        if (measuredHeight >= 4) {
            holder.f47884n.setVisibility(8);
        }
        holder.f47883m.setVisibility(8);
        holder.f47886p.setVisibility(8);
        if (!C26117w.m106865q(content)) {
            content = content.trim();
        }
        if (topic.getChoice() == 1) {
            if (holder.f47881k.getVisibility() != 0 && (holder.f47881k.getVisibility() != 8 || holder.f47884n.getVisibility() != 8)) {
                if (holder.f47884n.getVisibility() == 0) {
                    holder.f47886p.setVisibility(0);
                    content = "      " + content;
                }
            } else {
                holder.f47883m.setVisibility(0);
                holder.f47886p.setVisibility(8);
                strM53724S = "      " + strM53724S;
                holder.f47881k.setVisibility(0);
            }
        }
        if (strM53724S == null) {
            strM53724S = "";
        }
        SpannableString spannableString = new SpannableString(strM53724S);
        if (content != null) {
            str = content;
        }
        SpannableString spannableString2 = new SpannableString(str);
        m53740v(spannableString, holder.f47882l, null);
        m53740v(spannableString2, holder.f47885o, prefixFolder);
        ArrayList arrayList = new ArrayList();
        if (topic.getTopicLabelArray() != null) {
            List<TopicLabelArray> topicLabelArray = topic.getTopicLabelArray();
            if (topicLabelArray.size() > 0) {
                for (int i11 = 0; i11 < topicLabelArray.size(); i11++) {
                    if (topicLabelArray.get(i11) != null) {
                        if (topicLabelArray.get(i11).getLabelType() == 1) {
                            m53741w(holder.f47885o, topicLabelArray.get(i11), topic.getGroup(), spannableString2);
                        } else if (topicLabelArray.get(i11).getLabelType() == 2) {
                            arrayList.add(topicLabelArray.get(i11));
                        }
                    }
                }
            }
        }
        m53709D(holder, arrayList, topic);
        holder.f47885o.setTag(holder);
        holder.f47885o.setOnClickListener(new ViewOnClickListenerC13964h(topic, holder));
    }

    /* renamed from: Z */
    public final void m53731Z(TextView tv_reply, Topic topic) {
        if (topic.getTopicReplyTime() > 0 && this.f47804e) {
            tv_reply.setVisibility(0);
        } else {
            tv_reply.setVisibility(8);
        }
    }

    /* renamed from: a0 */
    public final void m53732a0(ImageView ivUnreadTag, Topic item) {
        if (item.getAlreadlyRead() == 1) {
            ivUnreadTag.setVisibility(0);
        } else {
            ivUnreadTag.setVisibility(8);
        }
        if (item.getTopicReadTime() > 0) {
            ivUnreadTag.setVisibility(8);
        }
    }

    /* renamed from: c0 */
    public final void m53734c0(ImageView view, UserTitle userTitle) {
        if (!C26117w.m106867s(userTitle.getLogo())) {
            view.setVisibility(0);
            if (userTitle.getHeight() > 0 && userTitle.getWidth() > 0) {
                int width = (int) ((userTitle.getWidth() / userTitle.getHeight()) * C6514d.m23592a(this.f47806g, 18.0f));
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = width;
                view.setLayoutParams(layoutParams);
                C26119y.m106942q(this.f47806g, userTitle.getLogo(), view, C25727R.drawable.icon_user_head_portrait);
                return;
            }
            view.setVisibility(8);
            return;
        }
        view.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        boolean zMo53749e;
        boolean z11;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        int itemViewType = getItemViewType(position);
        if (itemViewType == ItemType.TOP_SIGN_TOPIC.ordinal()) {
            C13959d0 c13959d0 = (C13959d0) holder;
            Topic topic = (Topic) getItem(position);
            c13959d0.f47842a.setVisibility(0);
            c13959d0.f47844c.setVisibility(8);
            m53728W(c13959d0, topic);
            c13959d0.f47845d.setOnClickListener(new ViewOnClickListenerC13967k(c13959d0, topic));
            c13959d0.f47845d.setOnLongClickListener(new ViewOnLongClickListenerC13976t(c13959d0, topic));
            List<Topic> list = this.f47808i;
            if (list != null && !list.isEmpty()) {
                if (this.f47808i.size() - 1 == position) {
                    c13959d0.f47848g.setVisibility(8);
                    c13959d0.f47849h.setVisibility(8);
                    return;
                } else {
                    c13959d0.f47848g.setVisibility(8);
                    c13959d0.f47849h.setVisibility(8);
                    return;
                }
            }
            return;
        }
        if (itemViewType == ItemType.FOLDER.ordinal()) {
            C13955b0 c13955b0 = (C13955b0) holder;
            TopicFolder topicFolder = (TopicFolder) getItem(position);
            c13955b0.f47829f.setText(topicFolder.getName());
            c13955b0.f47828e.setTag(c13955b0);
            c13955b0.f47833j.setTag(c13955b0);
            c13955b0.f47833j.setOnClickListener(new ViewOnClickListenerC13977u(topicFolder));
            if (topicFolder.getUnReadCount() > 0) {
                c13955b0.f47831h.setVisibility(0);
            } else {
                c13955b0.f47831h.setVisibility(8);
            }
            InterfaceC13957c0 interfaceC13957c0 = this.f47813n;
            if (interfaceC13957c0 != null) {
                zMo53749e = interfaceC13957c0.mo53749e();
            } else {
                zMo53749e = false;
            }
            int count = topicFolder.getCount();
            if (zMo53749e) {
                c13955b0.f47824a.setVisibility(8);
            } else {
                if (count > 0) {
                    c13955b0.f47824a.setText(count + "");
                } else {
                    c13955b0.f47824a.setText("0");
                }
                c13955b0.f47824a.setVisibility(0);
            }
            if (position + 1 == this.f47808i.size() + this.f47809j.size()) {
                c13955b0.f47832i.setVisibility(8);
            } else {
                c13955b0.f47832i.setVisibility(8);
            }
            if (position == this.f47809j.size() - 1 && this.f47808i.size() != 0) {
                c13955b0.f47836m.setVisibility(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c13955b0.f47837n.getLayoutParams();
                layoutParams.bottomMargin = (int) C6514d.m23592a(this.f47806g, 8.0f);
                c13955b0.f47837n.setLayoutParams(layoutParams);
            } else {
                c13955b0.f47836m.setVisibility(8);
            }
            if (this.f47813n.mo53760p()) {
                c13955b0.f47826c.setVisibility(0);
                c13955b0.f47826c.setOnClickListener(new ViewOnClickListenerC13978v(topicFolder));
                z11 = true;
            } else {
                z11 = false;
            }
            if (this.f47813n.mo53750f()) {
                c13955b0.f47827d.setVisibility(0);
                c13955b0.f47827d.setOnClickListener(new ViewOnClickListenerC13979w(topicFolder));
                c13955b0.f47825b.setVisibility(0);
                c13955b0.f47825b.setOnClickListener(new ViewOnClickListenerC13980x(topicFolder));
                z11 = true;
            }
            if (z11) {
                View view = c13955b0.f47828e;
                if (view instanceof TopicFolderListItem) {
                    ((TopicFolderListItem) view).setCanSlide(true);
                }
                c13955b0.f47833j.setOnLongClickListener(new ViewOnLongClickListenerC13981y(topicFolder));
            }
            if (topicFolder.getId() == -1) {
                View view2 = c13955b0.f47828e;
                if (view2 instanceof TopicFolderListItem) {
                    ((TopicFolderListItem) view2).setCanSlide(false);
                }
                c13955b0.f47835l.setImageResource(C8207R.drawable.icon_group_caogaox);
                c13955b0.f47831h.setVisibility(8);
            } else {
                c13955b0.f47835l.setImageResource(C8207R.drawable.icon_topiclist_topicfolder);
            }
            m53707B(c13955b0.f47834k, null, topicFolder);
            return;
        }
        if (itemViewType == ItemType.TOPIC.ordinal()) {
            C13961e0 c13961e0 = (C13961e0) holder;
            Topic topic2 = (Topic) getItem(position);
            int size = this.f47808i.size() + this.f47809j.size();
            if ((this.f47803d || size > 0) && position == size) {
                c13961e0.f47860F.setVisibility(0);
            } else {
                c13961e0.f47860F.setVisibility(8);
            }
            if (this.f47801b && position == ((this.f47808i.size() + this.f47809j.size()) + this.f47810k.size()) - 1) {
                c13961e0.f47861G.setVisibility(8);
            } else {
                c13961e0.f47861G.setVisibility(0);
            }
            m53729X(c13961e0, topic2);
            c13961e0.f47873c.setOnClickListener(new ViewOnClickListenerC13982z(topic2));
            c13961e0.f47873c.setOnLongClickListener(new ViewOnLongClickListenerC13953a0(c13961e0, topic2));
            c13961e0.f47872b.setOnOperateItemCallbacks(new C13952a(c13961e0, topic2));
            return;
        }
        if (itemViewType == ItemType.FOOTER.ordinal()) {
            Object item = getItem(position);
            if (item instanceof ListFooter) {
                ((ListFooter) item).m107024j();
            }
        }
    }

    @NonNull
    /* renamed from: t */
    public final TextView m53739t(List<TopicLabelArray> topicLabel, int i11, String finalGroupId) {
        TopicLabelArray topicLabelArray = topicLabel.get(i11);
        TextView textView = (TextView) LayoutInflater.from(this.f47806g).inflate(C8207R.layout.layout_topic_list_attachment_tags, (ViewGroup) null).findViewById(C8207R.id.tv_tab_name);
        if (C0264s.m968a(topicLabelArray)) {
            textView.setText(topicLabelArray.getName());
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ai_tag, 0, 0, 0);
        }
        textView.setOnClickListener(new ViewOnClickListenerC13962f(topicLabelArray, finalGroupId));
        return textView;
    }

    /* renamed from: w */
    public final void m53741w(TextView tvContent, TopicLabelArray topicLabel, Group group, SpannableString spannableString) {
        String id2;
        String string = spannableString.toString();
        if (group != null) {
            id2 = group.getId();
        } else {
            id2 = "";
        }
        if (topicLabel != null) {
            try {
                if (!C26117w.m106867s(topicLabel.getName())) {
                    String strTrim = topicLabel.getName().trim();
                    int iIndexOf = string.indexOf(strTrim);
                    while (iIndexOf != -1) {
                        int length = strTrim.length() + iIndexOf;
                        spannableString.setSpan(new C13966j(id2, topicLabel), iIndexOf, length, 33);
                        iIndexOf = string.indexOf(strTrim, length);
                    }
                    tvContent.setMovementMethod(C19725a.m77689a());
                    tvContent.setText(spannableString);
                    tvContent.append("\u200b");
                    return;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        tvContent.setText(string.trim());
    }
}
