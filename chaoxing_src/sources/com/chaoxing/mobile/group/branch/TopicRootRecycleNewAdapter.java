package com.chaoxing.mobile.group.branch;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.p230ui.TopicFolderListItem;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.group.widget.TopicRootItemView;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.zhy.view.flowlayout.AbstractC32285a;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicRootRecycleNewAdapter extends BaseAdapter {

    /* renamed from: b */
    public int f48086b;

    /* renamed from: c */
    public int f48087c;

    /* renamed from: d */
    public boolean f48088d;

    /* renamed from: e */
    public Context f48089e;

    /* renamed from: f */
    public LayoutInflater f48090f;

    /* renamed from: g */
    public int f48091g;

    /* renamed from: h */
    public C16694s1 f48092h;

    /* renamed from: i */
    public InterfaceC14043t f48093i;

    /* renamed from: j */
    public C24207u f48094j;

    /* renamed from: a */
    public List<View> f48085a = new ArrayList();

    /* renamed from: l */
    public ArrayList<TopicFolder> f48096l = new ArrayList<>();

    /* renamed from: m */
    public ArrayList<Topic> f48097m = new ArrayList<>();

    /* renamed from: k */
    public List<Parcelable> f48095k = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$a */
    public class ViewOnClickListenerC14024a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f48152a;

        public ViewOnClickListenerC14024a(final Topic val$topic) {
            this.f48152a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            TopicRootRecycleNewAdapter.this.f48093i.mo53979h(this.f48152a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$b */
    public class ViewOnClickListenerC14025b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f48154a;

        /* renamed from: b */
        public final /* synthetic */ TopicHolder f48155b;

        public ViewOnClickListenerC14025b(final Topic val$topic, final TopicHolder val$holder) {
            this.f48154a = val$topic;
            this.f48155b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicRootRecycleNewAdapter.this.m53954j()) {
                this.f48155b.f48118G.setChecked(!TopicRootRecycleNewAdapter.this.f48093i.mo53975d(this.f48154a));
            } else {
                TopicRootRecycleNewAdapter.this.f48093i.mo53983l(this.f48154a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$c */
    public class ViewOnClickListenerC14026c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f48157a;

        public ViewOnClickListenerC14026c(final Topic val$topic) {
            this.f48157a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootRecycleNewAdapter.this.f48093i.mo53974c(this.f48157a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$d */
    public class ViewOnClickListenerC14027d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f48159a;

        public ViewOnClickListenerC14027d(final Topic val$topic) {
            this.f48159a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootRecycleNewAdapter.this.f48093i.mo53973b(this.f48159a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$e */
    public class ViewOnClickListenerC14028e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f48161a;

        /* renamed from: b */
        public final /* synthetic */ FolderHolder f48162b;

        public ViewOnClickListenerC14028e(final TopicFolder val$pTopicFolder, final FolderHolder val$finalFolderHolder) {
            this.f48161a = val$pTopicFolder;
            this.f48162b = val$finalFolderHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicRootRecycleNewAdapter.this.m53954j()) {
                this.f48162b.f48110m.setChecked(!TopicRootRecycleNewAdapter.this.f48093i.mo53980i(this.f48161a));
            } else {
                TopicRootRecycleNewAdapter.this.f48093i.mo53992u(this.f48161a, v11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$f */
    public class ViewOnLongClickListenerC14029f implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f48164a;

        public ViewOnLongClickListenerC14029f(final TopicFolder val$pTopicFolder) {
            this.f48164a = val$pTopicFolder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            boolean zMo53989r = TopicRootRecycleNewAdapter.this.f48093i.mo53989r(v11, this.f48164a);
            NBSActionInstrumentation.onLongClickEventExit();
            return zMo53989r;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$g */
    public class ViewOnClickListenerC14030g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f48166a;

        /* renamed from: b */
        public final /* synthetic */ TopicHolder f48167b;

        public ViewOnClickListenerC14030g(final Topic val$pTopic, final TopicHolder val$finalTopicHolder2) {
            this.f48166a = val$pTopic;
            this.f48167b = val$finalTopicHolder2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicRootRecycleNewAdapter.this.m53954j()) {
                this.f48167b.f48118G.setChecked(!TopicRootRecycleNewAdapter.this.f48093i.mo53975d(this.f48166a));
            } else {
                TopicRootRecycleNewAdapter.this.f48093i.mo53978g(this.f48166a, false, v11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$h */
    public class ViewOnLongClickListenerC14031h implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicHolder f48169a;

        /* renamed from: b */
        public final /* synthetic */ Topic f48170b;

        public ViewOnLongClickListenerC14031h(final TopicHolder val$finalTopicHolder, final Topic val$pTopic) {
            this.f48169a = val$finalTopicHolder;
            this.f48170b = val$pTopic;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            InterfaceC14043t interfaceC14043t = TopicRootRecycleNewAdapter.this.f48093i;
            TopicHolder topicHolder = this.f48169a;
            boolean zMo53985n = interfaceC14043t.mo53985n(topicHolder.itemView, topicHolder.f48117F, topicHolder.f48150y, this.f48170b);
            NBSActionInstrumentation.onLongClickEventExit();
            return zMo53985n;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$i */
    public class C14032i implements DynamicItemImageAndVideoLayout.InterfaceC18775c {

        /* renamed from: a */
        public final /* synthetic */ TopicHolder f48172a;

        /* renamed from: b */
        public final /* synthetic */ Topic f48173b;

        public C14032i(final TopicHolder val$finalTopicHolder1, final Topic val$pTopic) {
            this.f48172a = val$finalTopicHolder1;
            this.f48173b = val$pTopic;
        }

        @Override // com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout.InterfaceC18775c
        /* renamed from: a */
        public boolean mo52798a(Attachment attachment, View view) {
            InterfaceC14043t interfaceC14043t = TopicRootRecycleNewAdapter.this.f48093i;
            TopicHolder topicHolder = this.f48172a;
            return interfaceC14043t.mo53985n(topicHolder.itemView, topicHolder.f48117F, topicHolder.f48150y, this.f48173b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$j */
    public class C14033j implements DynamicItemImageAndVideoLayout.InterfaceC18776d {
        public C14033j() {
        }

        @Override // com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout.InterfaceC18776d
        /* renamed from: a */
        public void mo53971a(List<TopicImage> list, int offset) {
            if (list == null || list.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<TopicImage> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getImgUrl());
            }
            TopicImageViewerActivity.m60132C5(TopicRootRecycleNewAdapter.this.f48089e, arrayList, offset);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$k */
    public class C14034k implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f48176a;

        /* renamed from: b */
        public final /* synthetic */ TopicFolder f48177b;

        public C14034k(final Topic val$topic, final TopicFolder val$folder) {
            this.f48176a = val$topic;
            this.f48177b = val$folder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            if (TopicRootRecycleNewAdapter.this.f48093i != null) {
                TopicRootRecycleNewAdapter.this.f48093i.mo53988q(this.f48176a, this.f48177b, checked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$l */
    public class ViewOnClickListenerC14035l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f48179a;

        public ViewOnClickListenerC14035l(final Topic val$topic) {
            this.f48179a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootRecycleNewAdapter.this.f48093i.mo53986o(this.f48179a.getCreate_puid());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$m */
    public class ViewOnClickListenerC14036m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f48181a;

        public ViewOnClickListenerC14036m(final Topic val$topic) {
            this.f48181a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootRecycleNewAdapter.this.f48093i.mo53986o(this.f48181a.getCreate_puid());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$n */
    public class C14037n extends AbstractC32285a {
        public C14037n(List datas) {
            super(datas);
        }

        @Override // com.zhy.view.flowlayout.AbstractC32285a
        /* renamed from: d */
        public View mo53768d(FlowLayout parent, final int position, Object sf1) {
            View viewInflate = LayoutInflater.from(TopicRootRecycleNewAdapter.this.f48089e).inflate(C8207R.layout.layout_topic_list_tabs, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_tab_name);
            if (sf1 instanceof TopicTagsInfo) {
                textView.setText("" + ((TopicTagsInfo) sf1).getName());
            }
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$o */
    public class C14038o extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ PrefixItem.PrefixFolder f48184a;

        public C14038o(final PrefixItem.PrefixFolder val$prefixFolder) {
            this.f48184a = val$prefixFolder;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            Context context = TopicRootRecycleNewAdapter.this.f48089e;
            PrefixItem.PrefixFolder prefixFolder = this.f48184a;
            C14125v.m54301p(context, prefixFolder.circleId, (int) prefixFolder.folderId, prefixFolder.folderName, TopicRootRecycleNewAdapter.this.f48093i.mo53972a());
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
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$p */
    public class C14039p implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ TopicHolder f48186a;

        /* renamed from: b */
        public final /* synthetic */ Topic f48187b;

        public C14039p(final TopicHolder val$holder, final Topic val$topic) {
            this.f48186a = val$holder;
            this.f48187b = val$topic;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            if (TopicRootRecycleNewAdapter.this.f48093i == null) {
                return false;
            }
            InterfaceC14043t interfaceC14043t = TopicRootRecycleNewAdapter.this.f48093i;
            TopicHolder topicHolder = this.f48186a;
            interfaceC14043t.mo53982k(topicHolder.f48141p, topicHolder.f48150y, this.f48187b, attachmentView.getAttachment());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$q */
    public class ViewOnClickListenerC14040q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f48189a;

        public ViewOnClickListenerC14040q(final Topic val$topic) {
            this.f48189a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (TopicRootRecycleNewAdapter.this.f48093i != null) {
                TopicRootRecycleNewAdapter.this.f48093i.mo53996y(this.f48189a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$r */
    public class ViewOnClickListenerC14041r implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ LastReply f48191a;

        public ViewOnClickListenerC14041r(final LastReply val$lastReply) {
            this.f48191a = val$lastReply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootRecycleNewAdapter.this.f48093i.mo53986o(this.f48191a.getPuid() + "");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$s */
    public class ViewOnClickListenerC14042s implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f48193a;

        public ViewOnClickListenerC14042s(final Topic val$topic) {
            this.f48193a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootRecycleNewAdapter.this.f48093i.mo53981j(this.f48193a, false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter$t */
    public interface InterfaceC14043t {
        /* renamed from: a */
        CourseGroupClassItem mo53972a();

        /* renamed from: b */
        void mo53973b(Topic topic);

        /* renamed from: c */
        void mo53974c(Topic topic);

        /* renamed from: d */
        boolean mo53975d(Topic item);

        /* renamed from: e */
        boolean mo53976e();

        /* renamed from: f */
        boolean mo53977f();

        /* renamed from: g */
        void mo53978g(Topic topic, boolean isTopTopic, View v11);

        /* renamed from: h */
        void mo53979h(Topic topic);

        /* renamed from: i */
        boolean mo53980i(TopicFolder item);

        /* renamed from: j */
        void mo53981j(Topic topic, boolean isTopTopic);

        /* renamed from: k */
        void mo53982k(View contentCover, View attachmentCover, Topic topic, Attachment attachment);

        /* renamed from: l */
        void mo53983l(Topic topic);

        /* renamed from: m */
        void mo53984m(Topic topic);

        /* renamed from: n */
        boolean mo53985n(View mItemView, View contentCover, View attachmentCover, Topic topic);

        /* renamed from: o */
        void mo53986o(String userId);

        /* renamed from: p */
        boolean mo53987p();

        /* renamed from: q */
        void mo53988q(Topic topic, TopicFolder folder, boolean checked);

        /* renamed from: r */
        boolean mo53989r(View itemView, TopicFolder folder);

        /* renamed from: s */
        boolean mo53990s(Topic topic, TopicFolder folder);

        /* renamed from: t */
        void mo53991t(TopicFolder folder);

        /* renamed from: u */
        void mo53992u(TopicFolder folder, View v11);

        /* renamed from: v */
        void mo53993v(TopicFolder folder);

        /* renamed from: w */
        void mo53994w(TopicFolder folder);

        /* renamed from: x */
        UserFlower mo53995x(Topic topic);

        /* renamed from: y */
        void mo53996y(Topic topic);
    }

    /* renamed from: d */
    public final int m53948d(List<Attachment> list_attachment) {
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

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: l */
    public final void m53956l(CheckBox pCheckBox, Topic topic, TopicFolder folder) {
        pCheckBox.setOnCheckedChangeListener(null);
        boolean zMo53980i = false;
        if (m53954j()) {
            pCheckBox.setVisibility(0);
        } else {
            pCheckBox.setVisibility(8);
        }
        if (topic != null ? this.f48093i.mo53990s(topic, null) : folder != null ? this.f48093i.mo53990s(null, folder) : false) {
            pCheckBox.setChecked(true);
        } else {
            if (topic != null) {
                zMo53980i = this.f48093i.mo53975d(topic);
            } else if (folder != null) {
                zMo53980i = this.f48093i.mo53980i(folder);
            }
            pCheckBox.setChecked(zMo53980i);
        }
        if (!pCheckBox.isEnabled()) {
            pCheckBox.setButtonDrawable(C8207R.drawable.checkbox_unnable);
        } else {
            pCheckBox.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            pCheckBox.setOnCheckedChangeListener(new C14034k(topic, folder));
        }
    }

    /* renamed from: y */
    public final int m53969y(Topic pTopic) {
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
    public static class FolderHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f48098a;

        /* renamed from: b */
        public TextView f48099b;

        /* renamed from: c */
        public TextView f48100c;

        /* renamed from: d */
        public TextView f48101d;

        /* renamed from: e */
        public View f48102e;

        /* renamed from: f */
        public TextView f48103f;

        /* renamed from: g */
        public View f48104g;

        /* renamed from: h */
        public ImageView f48105h;

        /* renamed from: i */
        public View f48106i;

        /* renamed from: j */
        public View f48107j;

        /* renamed from: k */
        public View f48108k;

        /* renamed from: l */
        public View f48109l;

        /* renamed from: m */
        public CheckBox f48110m;

        /* renamed from: n */
        public ImageView f48111n;

        public FolderHolder(View itemView) {
            super(itemView);
            this.f48102e = itemView;
            this.f48103f = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f48104g = itemView.findViewById(C8207R.id.cover);
            this.f48105h = (ImageView) itemView.findViewById(C8207R.id.ivRedTag);
            this.f48106i = itemView.findViewById(C8207R.id.view_deliver);
            this.f48107j = itemView.findViewById(C8207R.id.view_deliver2);
            this.f48108k = itemView.findViewById(C8207R.id.bottom_dliver);
            this.f48099b = (TextView) itemView.findViewById(C8207R.id.tv_topicfolder_move);
            this.f48100c = (TextView) itemView.findViewById(C8207R.id.tv_topicfolder_delete);
            this.f48101d = (TextView) itemView.findViewById(C8207R.id.tv_topicfolder_updata);
            this.f48109l = (LinearLayout) itemView.findViewById(C8207R.id.mainView);
            this.f48098a = (TextView) itemView.findViewById(C8207R.id.tv_group_count);
            this.f48110m = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
            this.f48111n = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TopicHolder extends RecyclerView.ViewHolder {

        /* renamed from: A */
        public FrameLayout f48112A;

        /* renamed from: B */
        public FrameLayout f48113B;

        /* renamed from: C */
        public FrameLayout f48114C;

        /* renamed from: D */
        public View f48115D;

        /* renamed from: E */
        public View f48116E;

        /* renamed from: F */
        public View f48117F;

        /* renamed from: G */
        public CheckBox f48118G;

        /* renamed from: H */
        public View f48119H;

        /* renamed from: I */
        public View f48120I;

        /* renamed from: J */
        public TagFlowLayout f48121J;

        /* renamed from: K */
        public TextView f48122K;

        /* renamed from: L */
        public View f48123L;

        /* renamed from: M */
        public TextView f48124M;

        /* renamed from: N */
        public View f48125N;

        /* renamed from: a */
        public TextView f48126a;

        /* renamed from: b */
        public DynamicItemImageAndVideoLayout f48127b;

        /* renamed from: c */
        public View f48128c;

        /* renamed from: d */
        public CircleImageView f48129d;

        /* renamed from: e */
        public TextView f48130e;

        /* renamed from: f */
        public StatisUserDataView f48131f;

        /* renamed from: g */
        public Button f48132g;

        /* renamed from: h */
        public TextView f48133h;

        /* renamed from: i */
        public View f48134i;

        /* renamed from: j */
        public TextView f48135j;

        /* renamed from: k */
        public TextView f48136k;

        /* renamed from: l */
        public View f48137l;

        /* renamed from: m */
        public TextView f48138m;

        /* renamed from: n */
        public TextView f48139n;

        /* renamed from: o */
        public View f48140o;

        /* renamed from: p */
        public AttachmentViewLayout f48141p;

        /* renamed from: q */
        public AttachmentViewLayout f48142q;

        /* renamed from: r */
        public View f48143r;

        /* renamed from: s */
        public TextView f48144s;

        /* renamed from: t */
        public TextView f48145t;

        /* renamed from: u */
        public TextView f48146u;

        /* renamed from: v */
        public TextView f48147v;

        /* renamed from: w */
        public TextView f48148w;

        /* renamed from: x */
        public View f48149x;

        /* renamed from: y */
        public View f48150y;

        /* renamed from: z */
        public ImageView f48151z;

        public TopicHolder(View itemView) {
            super(itemView);
            this.f48128c = itemView;
            this.f48129d = (CircleImageView) itemView.findViewById(C8207R.id.iv_avatar);
            this.f48130e = (TextView) itemView.findViewById(C8207R.id.tv_author);
            this.f48131f = (StatisUserDataView) itemView.findViewById(C8207R.id.flower);
            this.f48132g = (Button) itemView.findViewById(C8207R.id.btn_attention);
            this.f48133h = (TextView) itemView.findViewById(C8207R.id.tv_unit);
            this.f48134i = itemView.findViewById(C8207R.id.title);
            this.f48135j = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f48136k = (TextView) itemView.findViewById(C8207R.id.tv_title_tag);
            this.f48137l = itemView.findViewById(C8207R.id.text);
            this.f48138m = (TextView) itemView.findViewById(C8207R.id.tv_text);
            this.f48139n = (TextView) itemView.findViewById(C8207R.id.tv_text_tag);
            this.f48140o = itemView.findViewById(C8207R.id.image);
            this.f48127b = (DynamicItemImageAndVideoLayout) itemView.findViewById(C8207R.id.vg_images);
            this.f48141p = (AttachmentViewLayout) itemView.findViewById(C8207R.id.attachment);
            this.f48142q = (AttachmentViewLayout) itemView.findViewById(C8207R.id.transition_attachment);
            this.f48143r = itemView.findViewById(C8207R.id.reply);
            this.f48144s = (TextView) itemView.findViewById(C8207R.id.tv_replier);
            this.f48145t = (TextView) itemView.findViewById(C8207R.id.tv_reply_text);
            this.f48146u = (TextView) itemView.findViewById(C8207R.id.tv_publish_time);
            this.f48126a = (TextView) itemView.findViewById(C8207R.id.btn_share);
            this.f48147v = (TextView) itemView.findViewById(C8207R.id.btn_praise);
            this.f48148w = (TextView) itemView.findViewById(C8207R.id.btn_reply);
            this.f48149x = itemView.findViewById(C8207R.id.content_cover);
            this.f48150y = itemView.findViewById(C8207R.id.attachment_cover);
            this.f48151z = (ImageView) itemView.findViewById(C8207R.id.ivUnreadTag);
            this.f48112A = (FrameLayout) itemView.findViewById(C8207R.id.flPraise);
            this.f48113B = (FrameLayout) itemView.findViewById(C8207R.id.flShare);
            this.f48114C = (FrameLayout) itemView.findViewById(C8207R.id.flReply);
            this.f48115D = itemView.findViewById(C8207R.id.dliver);
            this.f48116E = itemView.findViewById(C8207R.id.bottom_dliver);
            this.f48119H = itemView.findViewById(C8207R.id.view_deliver);
            this.f48117F = itemView.findViewById(C8207R.id.view_cover);
            this.f48118G = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
            this.f48120I = itemView.findViewById(C8207R.id.ll_tabs_view);
            this.f48121J = (TagFlowLayout) itemView.findViewById(C8207R.id.id_flowlayout_tags);
            this.f48122K = (TextView) itemView.findViewById(C8207R.id.tv_delete_reason);
            this.f48123L = itemView.findViewById(C8207R.id.count);
            this.f48124M = (TextView) itemView.findViewById(C8207R.id.tv_fj_fold);
            this.f48125N = itemView.findViewById(C8207R.id.view_segmentation);
        }
    }

    /* renamed from: A */
    public final void m53940A(TopicHolder holder, final Topic topic) {
        if (topic != null) {
            List<TopicTagsInfo> label = topic.getLabel();
            if (label == null || label.isEmpty()) {
                holder.f48120I.setVisibility(8);
                return;
            }
            holder.f48120I.setVisibility(0);
            holder.f48121J.setAdapter(new C14037n(label));
        }
    }

    /* renamed from: B */
    public void m53941B(int typeValue) {
        this.f48087c = typeValue;
    }

    /* renamed from: D */
    public final void m53943D(TopicHolder holder, Topic topic) {
        holder.f48131f.setVisibility(8);
    }

    /* renamed from: E */
    public void m53944E(ArrayList<TopicFolder> mSelectFolders) {
        this.f48096l = mSelectFolders;
    }

    /* renamed from: F */
    public void m53945F(ArrayList<Topic> mSelectTopics) {
        this.f48097m = mSelectTopics;
    }

    /* renamed from: G */
    public final void m53946G(boolean isShow, final Topic reply, int attachmentsSize, final TopicHolder holder) {
        if (!isShow) {
            holder.f48124M.setVisibility(8);
            return;
        }
        holder.f48124M.setVisibility(0);
        if (reply.getIsAttachmentFold() == 1) {
            holder.f48124M.setCompoundDrawablesWithIntrinsicBounds(this.f48089e.getResources().getDrawable(C8207R.drawable.icon_more_atts), (Drawable) null, this.f48089e.getResources().getDrawable(C8207R.drawable.gray_ic_up_reply), (Drawable) null);
        } else {
            holder.f48124M.setCompoundDrawablesWithIntrinsicBounds(this.f48089e.getResources().getDrawable(C8207R.drawable.icon_more_atts), (Drawable) null, this.f48089e.getResources().getDrawable(C8207R.drawable.gray_ic_down_reply), (Drawable) null);
        }
        holder.f48124M.setText("共" + attachmentsSize + "个附件");
    }

    /* renamed from: c */
    public void m53947c(View footer) {
        this.f48085a.add(footer);
    }

    /* renamed from: e */
    public List<View> m53949e() {
        return this.f48085a;
    }

    /* renamed from: f */
    public final ArrayList<Attachment> m53950f(List<Attachment> list_attachment) {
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

    /* renamed from: g */
    public ArrayList<TopicFolder> m53951g() {
        return this.f48096l;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<Parcelable> list = this.f48095k;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<Parcelable> list = this.f48095k;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    /* renamed from: h */
    public ArrayList<Topic> m53952h() {
        return this.f48097m;
    }

    /* renamed from: j */
    public boolean m53954j() {
        return this.f48088d;
    }

    /* renamed from: k */
    public final void m53955k(Topic topic) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(1);
        sourceData.setTopic(topic);
        C13449m.m51823M(this.f48089e, sourceData);
    }

    /* renamed from: m */
    public final void m53957m(final TopicHolder holder, final Topic topic) throws Resources.NotFoundException {
        holder.f48141p.setOnItemLongClickListener(new C14039p(holder, topic));
        List<Attachment> attachment = topic.getAttachment();
        if (attachment != null && attachment.size() > 0) {
            holder.f48141p.setShowTailView(false);
            if (topic.getIsAttachmentFold() == 1) {
                m53946G(true, topic, attachment.size(), holder);
                holder.f48141p.setAttachmentList(attachment);
            } else if (attachment.size() > 1) {
                m53946G(true, topic, attachment.size(), holder);
                ArrayList arrayList = new ArrayList();
                arrayList.add(attachment.get(0));
                holder.f48141p.setAttachmentList(arrayList);
            } else {
                m53946G(false, topic, 0, holder);
                holder.f48141p.setAttachmentList(attachment);
            }
            holder.f48141p.setVisibility(0);
            if (this.f48087c == 1) {
                holder.f48125N.setVisibility(0);
            } else {
                holder.f48125N.setVisibility(8);
            }
        }
        if (topic.getTransitionAttachment() != null && topic.getTransitionAttachment().size() > 0) {
            List<Attachment> transitionAttachment = topic.getTransitionAttachment();
            holder.f48142q.setShowTailView(false);
            holder.f48142q.setAttachmentList(transitionAttachment);
            holder.f48142q.setVisibility(0);
        }
        holder.f48124M.setOnClickListener(new ViewOnClickListenerC14040q(topic));
        for (int i11 = 0; i11 < holder.f48141p.getAttachmentListSize(); i11++) {
            AttachmentView attachmentViewM31944j = holder.f48141p.m31944j(i11);
            if (attachmentViewM31944j != null && topic.isClickable()) {
                attachmentViewM31944j.setOperationCallback(null);
            }
        }
    }

    /* renamed from: n */
    public final void m53958n(TopicHolder holder, final Topic topic) {
        holder.f48132g.setVisibility(8);
    }

    /* renamed from: o */
    public void m53959o(boolean pChoiceModel) {
        this.f48088d = pChoiceModel;
    }

    /* renamed from: s */
    public void m53963s(C16694s1 liveHelper) {
        this.f48092h = liveHelper;
    }

    /* renamed from: t */
    public void m53964t(List<Parcelable> objList) {
        this.f48095k = objList;
    }

    /* renamed from: u */
    public void m53965u(InterfaceC14043t onOperateCallbacks) {
        this.f48093i = onOperateCallbacks;
    }

    /* renamed from: v */
    public void m53966v(int recycleType) {
        this.f48086b = recycleType;
    }

    /* renamed from: x */
    public final void m53968x(TopicHolder holder, Topic topic) {
        String content;
        PrefixItem.PrefixFolder prefixFolder;
        int measuredHeight;
        PrefixItem prefixItem;
        if (topic == null || holder == null) {
            return;
        }
        int iM53969y = m53969y(topic);
        if (iM53969y == 0) {
            holder.f48138m.setMaxLines(3);
            holder.f48135j.setMaxLines(3);
        } else if (iM53969y == 1) {
            holder.f48138m.setMaxLines(5);
            holder.f48135j.setMaxLines(3);
        } else if (iM53969y == 2) {
            holder.f48138m.setMaxLines(3);
            holder.f48135j.setMaxLines(2);
        } else {
            holder.f48138m.setMaxLines(4);
            holder.f48135j.setMaxLines(4);
        }
        if (TextUtils.isEmpty(topic.getContent())) {
            holder.f48138m.setText("");
            content = "";
        } else {
            content = topic.getContent();
            holder.f48138m.setText(content.trim());
        }
        String strM53967w = m53967w(topic.getTitle());
        String str = C26117w.m106867s(strM53967w) ? "" : strM53967w;
        holder.f48135j.setText(str);
        if (C26117w.m106865q(str) || topic.isActiveTopic()) {
            holder.f48134i.setVisibility(8);
        } else {
            holder.f48134i.setVisibility(0);
        }
        if (topic.getPrefix() == null || topic.getPrefix().isEmpty() || (prefixItem = topic.getPrefix().get(0)) == null || prefixItem.getPrefixType() != 1 || prefixItem.getPrefixFolder() == null) {
            prefixFolder = null;
        } else {
            prefixFolder = prefixItem.getPrefixFolder();
            content = prefixFolder.folderName + content;
        }
        if (C26117w.m106865q(content) || topic.isActiveTopic()) {
            holder.f48137l.setVisibility(8);
        } else {
            holder.f48137l.setVisibility(0);
        }
        if (holder.f48134i.getVisibility() == 0) {
            holder.f48135j.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            measuredHeight = (int) (holder.f48135j.getMeasuredHeight() / C6514d.m23595d(this.f48089e, 18.0f));
        } else {
            measuredHeight = 0;
        }
        if (measuredHeight >= 4) {
            holder.f48137l.setVisibility(8);
        }
        holder.f48136k.setVisibility(8);
        holder.f48139n.setVisibility(8);
        if (topic.getChoice() == 1) {
            if (holder.f48134i.getVisibility() == 0 || (holder.f48134i.getVisibility() == 8 && holder.f48137l.getVisibility() == 8)) {
                holder.f48136k.setVisibility(0);
                holder.f48139n.setVisibility(8);
                str = "      " + str;
                holder.f48134i.setVisibility(0);
            } else if (holder.f48137l.getVisibility() == 0) {
                holder.f48139n.setVisibility(0);
                content = "      " + content;
            }
        }
        m53953i(str, holder.f48135j, null);
        m53953i(content, holder.f48138m, prefixFolder);
    }

    /* renamed from: z */
    public final void m53970z(TopicHolder holder, final Topic topic) throws Resources.NotFoundException {
        holder.f48149x.setBackgroundColor(0);
        holder.f48150y.setBackgroundColor(0);
        C26119y.m106942q(this.f48089e, ImageUrlBuilder.m98169l(topic.getPhoto()).m98180k(120).m98171b(), holder.f48129d, C25727R.drawable.icon_user_head_portrait);
        holder.f48129d.setOnClickListener(new ViewOnClickListenerC14035l(topic));
        holder.f48130e.setText(topic.getCreaterName());
        holder.f48130e.setOnClickListener(new ViewOnClickListenerC14036m(topic));
        m53943D(holder, topic);
        m53958n(holder, topic);
        m53942C(holder.f48151z, topic);
        holder.f48133h.setText(topic.getCreaterFacility());
        holder.f48133h.setVisibility(8);
        m53968x(holder, topic);
        m53961q(holder, topic);
        m53957m(holder, topic);
        m53962r(holder, topic);
        m53960p(holder, topic);
        m53956l(holder.f48118G, topic, null);
        m53940A(holder, topic);
        holder.f48123L.setVisibility(8);
        if (this.f48086b == 2) {
            holder.f48122K.setVisibility(0);
            holder.f48122K.setText("" + topic.getReason());
            return;
        }
        if (TextUtils.isEmpty(topic.getReason())) {
            holder.f48122K.setVisibility(8);
            return;
        }
        holder.f48122K.setVisibility(0);
        holder.f48122K.setText("" + topic.getReason());
    }

    public TopicRootRecycleNewAdapter(Context context) {
        this.f48089e = context;
        this.f48090f = LayoutInflater.from(context);
        this.f48089e = context;
        this.f48091g = (int) ((C6515e.m23597b(C6515e.m23600e(context)).getWidth() - C6514d.m23592a(context, 100.0f)) / 3.0f);
        this.f48094j = C24207u.m98746M(context);
    }

    /* renamed from: C */
    public final void m53942C(ImageView ivUnreadTag, Topic item) {
        if (item.getAlreadlyRead() == 1) {
            ivUnreadTag.setVisibility(0);
        } else {
            ivUnreadTag.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.chaoxing.mobile.group.widget.TopicRootItemView] */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i11, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        View viewInflate;
        Object item = getItem(i11);
        if (item != null && (item instanceof TopicFolder)) {
            if (view != 0) {
                boolean z11 = view instanceof TopicFolderListItem;
                viewInflate = view;
                if (!z11) {
                    viewInflate = this.f48090f.inflate(C8207R.layout.item_topic_folder, (ViewGroup) null);
                }
            }
            TopicFolderListItem topicFolderListItem = (TopicFolderListItem) viewInflate;
            FolderHolder folderHolder = new FolderHolder(topicFolderListItem);
            TopicFolder topicFolder = (TopicFolder) item;
            if (m53954j()) {
                folderHolder.f48108k.setVisibility(8);
                folderHolder.f48106i.setVisibility(8);
                folderHolder.f48107j.setVisibility(0);
            } else {
                folderHolder.f48108k.setVisibility(0);
                folderHolder.f48106i.setVisibility(8);
            }
            folderHolder.f48103f.setText(topicFolder.getName());
            folderHolder.f48102e.setTag(folderHolder);
            folderHolder.f48109l.setTag(folderHolder);
            folderHolder.f48109l.setOnClickListener(new ViewOnClickListenerC14028e(topicFolder, folderHolder));
            folderHolder.f48105h.setVisibility(8);
            InterfaceC14043t interfaceC14043t = this.f48093i;
            if (interfaceC14043t != null) {
                interfaceC14043t.mo53976e();
            }
            folderHolder.f48098a.setVisibility(8);
            m53956l(folderHolder.f48110m, null, topicFolder);
            return topicFolderListItem;
        }
        if (item != null && (item instanceof Topic)) {
            View viewInflate2 = this.f48090f.inflate(C8207R.layout.item_root_topic, (ViewGroup) null);
            TopicHolder topicHolder = new TopicHolder(viewInflate2);
            view = (TopicRootItemView) viewInflate2;
            view.setChoiceModel(this.f48088d);
            Topic topic = (Topic) item;
            if (m53954j()) {
                topicHolder.f48119H.setVisibility(0);
                topicHolder.f48115D.setVisibility(8);
                topicHolder.f48116E.setVisibility(8);
            } else {
                topicHolder.f48115D.setVisibility(8);
                topicHolder.f48119H.setVisibility(8);
                topicHolder.f48116E.setVisibility(0);
            }
            m53970z(topicHolder, topic);
            topicHolder.f48128c.setOnClickListener(new ViewOnClickListenerC14030g(topic, topicHolder));
            topicHolder.f48128c.setOnLongClickListener(new ViewOnLongClickListenerC14031h(topicHolder, topic));
            topicHolder.f48127b.setType(this.f48086b);
            topicHolder.f48127b.setOnOperateItemCallbacks(new C14032i(topicHolder, topic));
            topicHolder.f48127b.setTypeReply(this.f48087c);
            topicHolder.f48127b.setOnOperateItemImageCallbacks(new C14033j());
        }
        return view;
    }

    /* renamed from: i */
    public final void m53953i(String content, TextView tvContent, PrefixItem.PrefixFolder prefixFolder) {
        if (C26117w.m106865q(content)) {
            content = "";
        }
        if (prefixFolder != null) {
            try {
                if (!C26117w.m106867s(prefixFolder.folderName)) {
                    int iIndexOf = content.indexOf(prefixFolder.folderName);
                    if (iIndexOf < 0) {
                        return;
                    }
                    SpannableString spannableString = new SpannableString(content);
                    spannableString.setSpan(new C14038o(prefixFolder), iIndexOf, prefixFolder.folderName.length() + iIndexOf, 33);
                    tvContent.setMovementMethod(LinkMovementMethod.getInstance());
                    tvContent.setText(spannableString.toString().trim());
                    return;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        tvContent.setText(content.trim());
    }

    /* renamed from: p */
    public final void m53960p(TopicHolder holder, final Topic topic) {
        long create_time = topic.getCreate_time();
        if (create_time > 0) {
            holder.f48146u.setText(C22785o0.m91434a(create_time));
            holder.f48146u.setVisibility(0);
        } else {
            holder.f48146u.setVisibility(8);
        }
        holder.f48113B.setOnClickListener(new ViewOnClickListenerC14025b(topic, holder));
        holder.f48126a.setText(C8207R.string.topic_share);
        holder.f48147v.setText(C8207R.string.topic_like);
        holder.f48147v.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.dynamic_prise, 0, 0, 0);
        holder.f48112A.setOnClickListener(new ViewOnClickListenerC14026c(topic));
        holder.f48148w.setText(this.f48089e.getString(C8207R.string.topic_review));
        holder.f48114C.setOnClickListener(new ViewOnClickListenerC14027d(topic));
    }

    /* renamed from: q */
    public final void m53961q(final TopicHolder holder, final Topic topic) {
        List<TopicImage> content_imgs = topic.getContent_imgs();
        List<Attachment> attachment = topic.getAttachment();
        m53948d(attachment);
        ArrayList<Attachment> arrayListM53950f = m53950f(attachment);
        if (content_imgs != null && !content_imgs.isEmpty()) {
            holder.f48140o.setVisibility(0);
            holder.f48127b.setVisibility(0);
            content_imgs.size();
            if (arrayListM53950f != null && !arrayListM53950f.isEmpty()) {
                holder.f48127b.m74133n(content_imgs, arrayListM53950f);
                return;
            } else {
                holder.f48127b.m74133n(content_imgs, null);
                return;
            }
        }
        if (attachment != null && !attachment.isEmpty()) {
            if (arrayListM53950f != null && !arrayListM53950f.isEmpty()) {
                holder.f48127b.m74133n(null, arrayListM53950f);
                holder.f48140o.setVisibility(0);
                holder.f48127b.setVisibility(0);
                return;
            } else {
                holder.f48140o.setVisibility(8);
                holder.f48127b.setVisibility(8);
                return;
            }
        }
        holder.f48140o.setVisibility(8);
        holder.f48127b.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m53962r(TopicHolder holder, final Topic topic) {
        String content;
        LastReply lastReply = topic.getLastReply();
        if (lastReply != null && lastReply.getUid() != 0) {
            String name = lastReply.getName();
            if (C26117w.m106865q(name)) {
                name = lastReply.getNick();
            }
            if (name == null) {
                name = "";
            }
            holder.f48144s.setText(name + ": ");
            holder.f48144s.setOnClickListener(new ViewOnClickListenerC14041r(lastReply));
            if (lastReply.getContent() == null) {
                content = "";
            } else {
                content = lastReply.getContent();
            }
            Spannable smiledText = SmileUtils.getSmiledText(this.f48089e, (CharSequence) content, true);
            if (smiledText != null) {
                if (!C26117w.m106867s(((Object) smiledText) + "")) {
                    holder.f48145t.setText(smiledText);
                } else {
                    holder.f48145t.setText(content);
                }
            }
            holder.f48128c.setTag(holder);
            holder.f48145t.setTag(holder);
            holder.f48145t.setOnClickListener(new ViewOnClickListenerC14042s(topic));
            holder.f48143r.setOnClickListener(new ViewOnClickListenerC14024a(topic));
            holder.f48143r.setVisibility(0);
            return;
        }
        holder.f48143r.setVisibility(8);
    }

    /* renamed from: w */
    public final String m53967w(String title) {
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
}
