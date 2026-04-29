package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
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
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import bi.C2979d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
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
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.widget.TopicListFooter;
import com.chaoxing.mobile.group.widget.TopicRootItemView;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout;
import com.chaoxing.mobile.notify.widget.C19725a;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.zhy.view.flowlayout.AbstractC32285a;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p1135yv.C41774a;
import p1135yv.C41778e;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicSubListAdapter extends BaseAdapter {

    /* renamed from: a */
    public Context f54880a;

    /* renamed from: c */
    public C41774a f54882c;

    /* renamed from: e */
    public InterfaceC15631e0 f54884e;

    /* renamed from: g */
    public int f54886g;

    /* renamed from: h */
    public Handler f54887h;

    /* renamed from: i */
    public C24207u f54888i;

    /* renamed from: j */
    public C16694s1 f54889j;

    /* renamed from: k */
    public Group f54890k;

    /* renamed from: l */
    public boolean f54891l;

    /* renamed from: m */
    public List<Topic> f54892m;

    /* renamed from: n */
    public List<Topic> f54893n;

    /* renamed from: o */
    public List<TopicFolder> f54894o;

    /* renamed from: p */
    public List<String> f54895p;

    /* renamed from: q */
    public InterfaceC15627c0 f54896q;

    /* renamed from: r */
    public InterfaceC15625b0 f54897r;

    /* renamed from: s */
    public int f54898s;

    /* renamed from: t */
    public TopicListFooter f54899t;

    /* renamed from: b */
    public C25836a f54881b = C25836a.m105597h();

    /* renamed from: d */
    public List<String> f54883d = Collections.synchronizedList(new LinkedList());

    /* renamed from: f */
    public C41778e f54885f = new C41778e(m60554h().getResources().getInteger(C8207R.integer.avatar_width), m60554h().getResources().getInteger(C8207R.integer.avatar_height));

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        FOLDER,
        TOP_TOPIC,
        TOPIC
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$a */
    public class ViewOnClickListenerC15622a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f54900a;

        public ViewOnClickListenerC15622a(final Topic val$topic) {
            this.f54900a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54884e != null) {
                TopicSubListAdapter.this.f54884e.mo53675c(this.f54900a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$b */
    public class ViewOnClickListenerC15624b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f54913a;

        public ViewOnClickListenerC15624b(final Topic val$topic) {
            this.f54913a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54884e != null) {
                TopicSubListAdapter.this.f54884e.mo53674b(this.f54913a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$b0 */
    public interface InterfaceC15625b0 {
        /* renamed from: a */
        void mo60573a(TopicFolderListItem itemView, TopicFolder folder);

        /* renamed from: b */
        void mo60574b(TopicFolder item, View pView);

        /* renamed from: c */
        GroupAuth mo60575c();

        /* renamed from: d */
        boolean mo60576d(TopicFolder item);

        /* renamed from: e */
        boolean mo60577e();

        /* renamed from: f */
        void mo60578f(TopicFolderListItem itemView, TopicFolder folder);

        /* renamed from: g */
        void mo60579g(TopicFolderListItem itemView, TopicFolder folder);

        /* renamed from: h */
        void mo60580h(TopicFolder folder);

        /* renamed from: i */
        boolean mo60581i(TopicFolder item);

        /* renamed from: j */
        void mo60582j(TopicFolder folder, boolean checked);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$c */
    public class ViewOnClickListenerC15626c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f54915a;

        /* renamed from: b */
        public final /* synthetic */ C15633f0 f54916b;

        public ViewOnClickListenerC15626c(final Topic val$topic, final C15633f0 val$holder) {
            this.f54915a = val$topic;
            this.f54916b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54884e != null) {
                TopicSubListAdapter.this.f54884e.mo53683k(this.f54915a, this.f54916b.f54950a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$c0 */
    public interface InterfaceC15627c0 {
        /* renamed from: a */
        void mo60583a(Topic item);

        /* renamed from: b */
        void mo60584b(View parentView, View viewCover, Topic item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$d */
    public class ViewOnLongClickListenerC15628d implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15633f0 f54918a;

        /* renamed from: b */
        public final /* synthetic */ Topic f54919b;

        public ViewOnLongClickListenerC15628d(final C15633f0 val$holder, final Topic val$topic) {
            this.f54918a = val$holder;
            this.f54919b = val$topic;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (TopicSubListAdapter.this.f54884e != null && !TopicSubListAdapter.this.f54891l) {
                InterfaceC15631e0 interfaceC15631e0 = TopicSubListAdapter.this.f54884e;
                C15633f0 c15633f0 = this.f54918a;
                interfaceC15631e0.mo53678f(c15633f0.f54950a, c15633f0.f54939F, this.f54919b);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$e */
    public class ViewOnLongClickListenerC15630e implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15633f0 f54930a;

        /* renamed from: b */
        public final /* synthetic */ Topic f54931b;

        public ViewOnLongClickListenerC15630e(final C15633f0 val$holder, final Topic val$topic) {
            this.f54930a = val$holder;
            this.f54931b = val$topic;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54884e != null) {
                InterfaceC15631e0 interfaceC15631e0 = TopicSubListAdapter.this.f54884e;
                C15633f0 c15633f0 = this.f54930a;
                interfaceC15631e0.mo53678f(c15633f0.f54950a, c15633f0.f54939F, this.f54931b);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$e0 */
    public interface InterfaceC15631e0 {
        /* renamed from: a */
        CourseGroupClassItem mo53673a();

        /* renamed from: b */
        void mo53674b(Topic topic);

        /* renamed from: c */
        void mo53675c(Topic topic);

        /* renamed from: d */
        boolean mo53676d(Topic item);

        /* renamed from: e */
        void mo53677e(String uId);

        /* renamed from: f */
        void mo53678f(View parentView, View viewCover, Topic item);

        /* renamed from: g */
        UserFlower mo53679g(Topic topic);

        /* renamed from: h */
        void mo53680h(View parentView, Topic item, Attachment attachment);

        /* renamed from: i */
        boolean mo53681i(Topic item);

        /* renamed from: j */
        void mo53682j(Topic topic);

        /* renamed from: k */
        void mo53683k(Topic item, View pView);

        /* renamed from: l */
        void mo53684l(Topic topic);

        /* renamed from: m */
        void mo53685m(Topic topic);

        /* renamed from: q */
        void mo53686q(Topic topic, boolean checked);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$f */
    public class ViewOnLongClickListenerC15632f implements View.OnLongClickListener {
        public ViewOnLongClickListenerC15632f() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$g */
    public class C15634g extends AbstractC32285a {
        public C15634g(List datas) {
            super(datas);
        }

        @Override // com.zhy.view.flowlayout.AbstractC32285a
        /* renamed from: d */
        public View mo53768d(FlowLayout parent, final int position, Object sf1) {
            View viewInflate = LayoutInflater.from(TopicSubListAdapter.this.f54880a).inflate(C8207R.layout.layout_topic_list_tabs, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_tab_name);
            if (sf1 instanceof TopicTagsInfo) {
                textView.setText("" + ((TopicTagsInfo) sf1).getName());
            }
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$h */
    public class ViewOnClickListenerC15635h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f54977a;

        public ViewOnClickListenerC15635h(final Topic val$topic) {
            this.f54977a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (TopicSubListAdapter.this.f54884e != null) {
                TopicSubListAdapter.this.f54884e.mo53685m(this.f54977a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$i */
    public class ViewOnClickListenerC15636i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f54979a;

        /* renamed from: b */
        public final /* synthetic */ C15633f0 f54980b;

        public ViewOnClickListenerC15636i(final Topic val$topic, final C15633f0 val$holder) {
            this.f54979a = val$topic;
            this.f54980b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54884e != null) {
                TopicSubListAdapter.this.f54884e.mo53683k(this.f54979a, this.f54980b.f54958i);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$j */
    public class ViewOnClickListenerC15637j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicLabelArray f54982a;

        /* renamed from: b */
        public final /* synthetic */ String f54983b;

        public ViewOnClickListenerC15637j(final TopicLabelArray val$tagInfo, final String val$finalGroupId) {
            this.f54982a = val$tagInfo;
            this.f54983b = val$finalGroupId;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (this.f54982a != null) {
                C14125v.m54303r(TopicSubListAdapter.this.f54880a, this.f54983b, this.f54982a.getName(), this.f54982a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$k */
    public class ViewOnClickListenerC15638k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f54985a;

        public ViewOnClickListenerC15638k(final Topic val$topTopic) {
            this.f54985a = val$topTopic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54896q != null) {
                TopicSubListAdapter.this.f54896q.mo60583a(this.f54985a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$l */
    public class C15639l extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ PrefixItem.PrefixFolder f54987a;

        public C15639l(final PrefixItem.PrefixFolder val$prefixFolder) {
            this.f54987a = val$prefixFolder;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            TopicSubListAdapter.this.m60565s(this.f54987a);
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
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$m */
    public class C15640m extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ String f54989a;

        /* renamed from: b */
        public final /* synthetic */ TopicLabelArray f54990b;

        public C15640m(final String val$finalGroupId, final TopicLabelArray val$topicLabel) {
            this.f54989a = val$finalGroupId;
            this.f54990b = val$topicLabel;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C14125v.m54303r(TopicSubListAdapter.this.f54880a, this.f54989a, this.f54990b.getName(), this.f54990b);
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
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$n */
    public class C15641n implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ C15633f0 f54992a;

        /* renamed from: b */
        public final /* synthetic */ Topic f54993b;

        public C15641n(final C15633f0 val$holder, final Topic val$topic) {
            this.f54992a = val$holder;
            this.f54993b = val$topic;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            if (TopicSubListAdapter.this.f54884e == null) {
                return false;
            }
            TopicSubListAdapter.this.f54884e.mo53680h(this.f54992a.f54970u, this.f54993b, attachmentView.getAttachment());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$o */
    public class C15642o extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f54995a;

        /* renamed from: b */
        public final /* synthetic */ ImageView f54996b;

        /* renamed from: c */
        public final /* synthetic */ String f54997c;

        public C15642o(final String val$url, final ImageView val$ivAvatar, final String val$savePath) {
            this.f54995a = val$url;
            this.f54996b = val$ivAvatar;
            this.f54997c = val$savePath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                if ((this.f54995a + "").equals(this.f54996b.getTag())) {
                    this.f54996b.setImageBitmap(loadedImage);
                }
                C26119y.m106935m0(loadedImage, this.f54997c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$p */
    public class ViewOnClickListenerC15643p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ LastReply f54999a;

        public ViewOnClickListenerC15643p(final LastReply val$lastReply) {
            this.f54999a = val$lastReply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54884e != null) {
                TopicSubListAdapter.this.f54884e.mo53677e(this.f54999a.getPuid() + "");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$q */
    public class ViewOnClickListenerC15644q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f55001a;

        public ViewOnClickListenerC15644q(final Topic val$item) {
            this.f55001a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (TopicSubListAdapter.this.f54884e != null) {
                TopicSubListAdapter.this.f54884e.mo53682j(this.f55001a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$r */
    public class C15645r implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f55003a;

        /* renamed from: b */
        public final /* synthetic */ Topic f55004b;

        public C15645r(final TopicFolder val$folder, final Topic val$topic) {
            this.f55003a = val$folder;
            this.f55004b = val$topic;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            if (TopicSubListAdapter.this.f54897r != null && this.f55003a != null) {
                TopicSubListAdapter.this.f54897r.mo60582j(this.f55003a, checked);
            }
            if (TopicSubListAdapter.this.f54884e == null || this.f55004b == null) {
                return;
            }
            TopicSubListAdapter.this.f54884e.mo53686q(this.f55004b, checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$s */
    public class ViewOnLongClickListenerC15646s implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15629d0 f55006a;

        /* renamed from: b */
        public final /* synthetic */ Topic f55007b;

        public ViewOnLongClickListenerC15646s(final C15629d0 val$holder, final Topic val$topTopic) {
            this.f55006a = val$holder;
            this.f55007b = val$topTopic;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54896q != null) {
                InterfaceC15627c0 interfaceC15627c0 = TopicSubListAdapter.this.f54896q;
                C15629d0 c15629d0 = this.f55006a;
                interfaceC15627c0.mo60584b(c15629d0.f54921a, c15629d0.f54922b, this.f55007b);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$t */
    public class ViewOnLongClickListenerC15647t implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15623a0 f55009a;

        /* renamed from: b */
        public final /* synthetic */ TopicFolder f55010b;

        public ViewOnLongClickListenerC15647t(final C15623a0 val$holder, final TopicFolder val$folder) {
            this.f55009a = val$holder;
            this.f55010b = val$folder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54897r != null) {
                TopicSubListAdapter.this.f54897r.mo60578f(this.f55009a.f54903b, this.f55010b);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$u */
    public class ViewOnClickListenerC15648u implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15623a0 f55012a;

        /* renamed from: b */
        public final /* synthetic */ TopicFolder f55013b;

        public ViewOnClickListenerC15648u(final C15623a0 val$holder, final TopicFolder val$folder) {
            this.f55012a = val$holder;
            this.f55013b = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54897r != null) {
                TopicSubListAdapter.this.f54897r.mo60579g(this.f55012a.f54903b, this.f55013b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$v */
    public class ViewOnClickListenerC15649v implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15623a0 f55015a;

        /* renamed from: b */
        public final /* synthetic */ TopicFolder f55016b;

        public ViewOnClickListenerC15649v(final C15623a0 val$holder, final TopicFolder val$folder) {
            this.f55015a = val$holder;
            this.f55016b = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54897r != null) {
                TopicSubListAdapter.this.f54897r.mo60573a(this.f55015a.f54903b, this.f55016b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$w */
    public class ViewOnClickListenerC15650w implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f55018a;

        public ViewOnClickListenerC15650w(final TopicFolder val$folder) {
            this.f55018a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54897r != null) {
                TopicSubListAdapter.this.f54897r.mo60580h(this.f55018a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$x */
    public class ViewOnClickListenerC15651x implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f55020a;

        /* renamed from: b */
        public final /* synthetic */ C15623a0 f55021b;

        public ViewOnClickListenerC15651x(final TopicFolder val$folder, final C15623a0 val$holder) {
            this.f55020a = val$folder;
            this.f55021b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54897r != null) {
                TopicSubListAdapter.this.f54897r.mo60574b(this.f55020a, this.f55021b.f54904c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$y */
    public class ViewOnClickListenerC15652y implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f55023a;

        public ViewOnClickListenerC15652y(final Topic val$topic) {
            this.f55023a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54884e != null) {
                TopicSubListAdapter.this.f54884e.mo53677e(this.f55023a.getCreate_puid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$z */
    public class ViewOnClickListenerC15653z implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f55025a;

        public ViewOnClickListenerC15653z(final Topic val$topic) {
            this.f55025a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicSubListAdapter.this.f54884e != null) {
                TopicSubListAdapter.this.f54884e.mo53677e(this.f55025a.getCreate_puid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: i */
    public final int m60555i(List<Attachment> list_attachment) {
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

    /* renamed from: j */
    public final int m60556j(List<Attachment> attachments, Attachment firstAttachment) {
        if (attachments != null && !attachments.isEmpty() && firstAttachment != null) {
            for (int i11 = 0; i11 < attachments.size(); i11++) {
                if (attachments.get(i11).compareTo(firstAttachment)) {
                    return i11;
                }
            }
        }
        return 0;
    }

    /* renamed from: t */
    public final void m60566t(CheckBox pCheckBox, Topic topic, TopicFolder folder) {
        InterfaceC15625b0 interfaceC15625b0;
        InterfaceC15625b0 interfaceC15625b02;
        InterfaceC15631e0 interfaceC15631e0;
        InterfaceC15631e0 interfaceC15631e02;
        pCheckBox.setOnCheckedChangeListener(null);
        boolean zMo60581i = false;
        if (this.f54891l) {
            pCheckBox.setVisibility(0);
        } else {
            pCheckBox.setVisibility(8);
        }
        if ((topic == null || (interfaceC15631e02 = this.f54884e) == null) ? (folder == null || (interfaceC15625b0 = this.f54897r) == null) ? false : interfaceC15625b0.mo60576d(folder) : interfaceC15631e02.mo53681i(topic)) {
            pCheckBox.setChecked(true);
        } else {
            if (topic != null && (interfaceC15631e0 = this.f54884e) != null) {
                zMo60581i = interfaceC15631e0.mo53676d(topic);
            } else if (folder != null && (interfaceC15625b02 = this.f54897r) != null) {
                zMo60581i = interfaceC15625b02.mo60581i(folder);
            }
            pCheckBox.setChecked(zMo60581i);
        }
        if (!pCheckBox.isEnabled()) {
            pCheckBox.setButtonDrawable(C8207R.drawable.checkbox_unnable);
        } else {
            pCheckBox.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            pCheckBox.setOnCheckedChangeListener(new C15645r(folder, topic));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$a0 */
    public static class C15623a0 {

        /* renamed from: a */
        public TextView f54902a;

        /* renamed from: b */
        public TopicFolderListItem f54903b;

        /* renamed from: c */
        public View f54904c;

        /* renamed from: d */
        public ImageView f54905d;

        /* renamed from: e */
        public ImageView f54906e;

        /* renamed from: f */
        public TextView f54907f;

        /* renamed from: g */
        public TextView f54908g;

        /* renamed from: h */
        public TextView f54909h;

        /* renamed from: i */
        public TextView f54910i;

        /* renamed from: j */
        public View f54911j;

        /* renamed from: k */
        public CheckBox f54912k;

        public C15623a0(View convertView) {
            this.f54903b = (TopicFolderListItem) convertView;
            this.f54904c = convertView.findViewById(C8207R.id.content_view);
            this.f54905d = (ImageView) convertView.findViewById(C8207R.id.iv_folder);
            this.f54907f = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f54906e = (ImageView) convertView.findViewById(C8207R.id.iv_red_tag);
            this.f54908g = (TextView) convertView.findViewById(C8207R.id.tv_edit);
            this.f54909h = (TextView) convertView.findViewById(C8207R.id.tv_delete);
            this.f54910i = (TextView) convertView.findViewById(C8207R.id.tv_topicfolder_move);
            this.f54902a = (TextView) convertView.findViewById(C8207R.id.tv_group_count);
            this.f54911j = convertView.findViewById(C8207R.id.view_cover);
            this.f54912k = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$d0 */
    public static class C15629d0 {

        /* renamed from: a */
        public View f54921a;

        /* renamed from: b */
        public View f54922b;

        /* renamed from: c */
        public TextView f54923c;

        /* renamed from: d */
        public TextView f54924d;

        /* renamed from: e */
        public TextView f54925e;

        /* renamed from: f */
        public View f54926f;

        /* renamed from: g */
        public View f54927g;

        /* renamed from: h */
        public View f54928h;

        /* renamed from: i */
        public View f54929i;

        public C15629d0(View convertView) {
            this.f54921a = convertView;
            this.f54922b = convertView.findViewById(C8207R.id.view_cover);
            this.f54923c = (TextView) convertView.findViewById(C8207R.id.tv_tag);
            this.f54924d = (TextView) convertView.findViewById(C8207R.id.tv_title);
            this.f54925e = (TextView) convertView.findViewById(C8207R.id.tv_red_tag);
            this.f54926f = convertView.findViewById(C8207R.id.cover);
            this.f54927g = convertView.findViewById(C8207R.id.viewLine);
            this.f54928h = convertView.findViewById(C8207R.id.viewLine2);
            this.f54929i = convertView.findViewById(C8207R.id.tvDigest);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicSubListAdapter$f0 */
    public static class C15633f0 {

        /* renamed from: A */
        public TextView f54934A;

        /* renamed from: B */
        public ImageView f54935B;

        /* renamed from: C */
        public RelativeLayout f54936C;

        /* renamed from: D */
        public ImageView f54937D;

        /* renamed from: E */
        public DynamicItemImageAndVideoLayout f54938E;

        /* renamed from: F */
        public View f54939F;

        /* renamed from: G */
        public View f54940G;

        /* renamed from: H */
        public View f54941H;

        /* renamed from: I */
        public CheckBox f54942I;

        /* renamed from: J */
        public View f54943J;

        /* renamed from: K */
        public View f54944K;

        /* renamed from: L */
        public View f54945L;

        /* renamed from: M */
        public FlowLayout f54946M;

        /* renamed from: N */
        public TagFlowLayout f54947N;

        /* renamed from: O */
        public ImageView f54948O;

        /* renamed from: P */
        public ImageView f54949P;

        /* renamed from: a */
        public View f54950a;

        /* renamed from: b */
        public CircleImageView f54951b;

        /* renamed from: c */
        public TextView f54952c;

        /* renamed from: d */
        public TextView f54953d;

        /* renamed from: e */
        public TextView f54954e;

        /* renamed from: f */
        public TextView f54955f;

        /* renamed from: g */
        public RelativeLayout f54956g;

        /* renamed from: h */
        public TextView f54957h;

        /* renamed from: i */
        public TextView f54958i;

        /* renamed from: j */
        public RelativeLayout f54959j;

        /* renamed from: k */
        public RelativeLayout f54960k;

        /* renamed from: l */
        public ImageView f54961l;

        /* renamed from: m */
        public TextView f54962m;

        /* renamed from: n */
        public RelativeLayout f54963n;

        /* renamed from: o */
        public TextView f54964o;

        /* renamed from: p */
        public TextView f54965p;

        /* renamed from: q */
        public LinearLayout f54966q;

        /* renamed from: r */
        public TextView f54967r;

        /* renamed from: s */
        public TextView f54968s;

        /* renamed from: t */
        public TextView f54969t;

        /* renamed from: u */
        public FrameLayout f54970u;

        /* renamed from: v */
        public AttachmentViewLayout f54971v;

        /* renamed from: w */
        public View f54972w;

        /* renamed from: x */
        public StatisUserDataView f54973x;

        /* renamed from: y */
        public Button f54974y;

        /* renamed from: z */
        public TextView f54975z;

        public C15633f0(View convertView) {
            this.f54950a = convertView;
            this.f54951b = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            this.f54952c = (TextView) convertView.findViewById(C8207R.id.tvAuthor);
            this.f54953d = (TextView) convertView.findViewById(C8207R.id.tvPublishTime);
            this.f54954e = (TextView) convertView.findViewById(C8207R.id.tvOrganization);
            this.f54955f = (TextView) convertView.findViewById(C8207R.id.tvMemberTag);
            this.f54956g = (RelativeLayout) convertView.findViewById(C8207R.id.rlContentBody);
            this.f54957h = (TextView) convertView.findViewById(C8207R.id.tvTitle);
            this.f54958i = (TextView) convertView.findViewById(C8207R.id.tvContent);
            this.f54959j = (RelativeLayout) convertView.findViewById(C8207R.id.rlImage);
            this.f54960k = (RelativeLayout) convertView.findViewById(C8207R.id.rlPraise);
            this.f54961l = (ImageView) convertView.findViewById(C8207R.id.ivPraise);
            this.f54962m = (TextView) convertView.findViewById(C8207R.id.tvPraise);
            this.f54963n = (RelativeLayout) convertView.findViewById(C8207R.id.rlReply);
            this.f54964o = (TextView) convertView.findViewById(C8207R.id.tvReply);
            this.f54965p = (TextView) convertView.findViewById(C8207R.id.tvReadCount);
            this.f54966q = (LinearLayout) convertView.findViewById(C8207R.id.rlLastReply);
            this.f54969t = (TextView) convertView.findViewById(C8207R.id.tvLastReplyTime);
            this.f54967r = (TextView) convertView.findViewById(C8207R.id.tvLastReplier);
            this.f54968s = (TextView) convertView.findViewById(C8207R.id.tvLastReply);
            this.f54970u = (FrameLayout) convertView.findViewById(C8207R.id.flAttachment);
            this.f54971v = (AttachmentViewLayout) convertView.findViewById(C8207R.id.viewAttachment);
            this.f54972w = convertView.findViewById(C8207R.id.viewCover);
            this.f54973x = (StatisUserDataView) convertView.findViewById(C8207R.id.userFlower);
            this.f54974y = (Button) convertView.findViewById(C8207R.id.btnFriends);
            this.f54934A = (TextView) convertView.findViewById(C8207R.id.tvTitleDigest);
            this.f54975z = (TextView) convertView.findViewById(C8207R.id.tvContentDigest);
            this.f54935B = (ImageView) convertView.findViewById(C8207R.id.ivUnreadTag);
            this.f54936C = (RelativeLayout) convertView.findViewById(C8207R.id.rlShare);
            this.f54937D = (ImageView) convertView.findViewById(C8207R.id.ivReadcount);
            this.f54938E = (DynamicItemImageAndVideoLayout) convertView.findViewById(C8207R.id.vg_images);
            this.f54939F = convertView.findViewById(C8207R.id.view_cover);
            this.f54940G = convertView.findViewById(C8207R.id.top_divler);
            this.f54941H = convertView.findViewById(C8207R.id.bottom_divler);
            this.f54942I = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f54943J = convertView.findViewById(C8207R.id.ll_bottom);
            this.f54944K = this.f54950a.findViewById(C8207R.id.ll_attachment_tags_view);
            this.f54945L = this.f54950a.findViewById(C8207R.id.ll_tabs_view);
            this.f54946M = (FlowLayout) this.f54950a.findViewById(C8207R.id.id_attachment_tags);
            this.f54947N = (TagFlowLayout) this.f54950a.findViewById(C8207R.id.id_flowlayout_tags);
            this.f54948O = (ImageView) this.f54950a.findViewById(C8207R.id.userTitle);
            this.f54949P = (ImageView) this.f54950a.findViewById(C8207R.id.userTitles);
        }
    }

    /* renamed from: A */
    public final void m60531A(C15633f0 holder, final Topic topic) {
        holder.f54974y.setVisibility(8);
    }

    /* renamed from: B */
    public void m60532B(int from) {
        this.f54898s = from;
    }

    /* renamed from: C */
    public void m60533C(Group group) {
        this.f54890k = group;
    }

    /* renamed from: E */
    public final void m60535E(final C15633f0 holder, final List<TopicImage> imgData, final Topic topic) {
        if (imgData == null || imgData.isEmpty()) {
            holder.f54938E.setVisibility(8);
            holder.f54959j.setVisibility(8);
        } else {
            holder.f54938E.m74133n(imgData, null);
            holder.f54959j.setVisibility(0);
            holder.f54938E.setVisibility(0);
        }
    }

    /* renamed from: G */
    public final void m60537G(C15633f0 holder, final Topic topic) {
        int manager;
        if (topic == null) {
            return;
        }
        Group group = topic.getGroup();
        if (group == null) {
            holder.f54955f.setVisibility(8);
            return;
        }
        if (group.getShowManager() != 1) {
            holder.f54955f.setVisibility(8);
            return;
        }
        holder.f54955f.setVisibility(0);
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
            holder.f54955f.setText(this.f54880a.getString(C8207R.string.topiclist_code_Owner));
            holder.f54955f.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff);
            holder.f54955f.setVisibility(0);
        } else {
            if (manager != 1) {
                holder.f54955f.setVisibility(8);
                return;
            }
            holder.f54955f.setText(this.f54880a.getString(C8207R.string.topiclist_code_Admin));
            holder.f54955f.setBackgroundResource(C8207R.drawable.bg_circular_administrators_flag);
            holder.f54955f.setVisibility(0);
        }
    }

    /* renamed from: H */
    public void m60538H(InterfaceC15625b0 onFolderOperationListener) {
        this.f54897r = onFolderOperationListener;
    }

    /* renamed from: I */
    public void m60539I(InterfaceC15627c0 onTopTopicOperationListener) {
        this.f54896q = onTopTopicOperationListener;
    }

    /* renamed from: L */
    public final void m60542L(C15633f0 holder, final Topic topic) {
        holder.f54936C.setOnClickListener(new ViewOnClickListenerC15635h(topic));
    }

    /* renamed from: M */
    public final void m60543M(final C15629d0 holder, final Topic topTopic, int position) {
        holder.f54925e.setVisibility(8);
        holder.f54927g.setVisibility(0);
        holder.f54928h.setVisibility(8);
        if (topTopic.getChoice() == 1) {
            holder.f54929i.setVisibility(0);
        } else {
            holder.f54929i.setVisibility(8);
        }
        m60544N(holder, topTopic);
        holder.f54921a.setOnClickListener(new ViewOnClickListenerC15638k(topTopic));
        holder.f54921a.setOnLongClickListener(new ViewOnLongClickListenerC15646s(holder, topTopic));
        List<Topic> list = this.f54892m;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.f54892m.size() - 1 == position) {
            holder.f54927g.setVisibility(0);
            holder.f54928h.setVisibility(8);
        } else {
            holder.f54927g.setVisibility(8);
            holder.f54928h.setVisibility(0);
        }
    }

    /* renamed from: O */
    public final void m60545O(final C15633f0 holder, final Topic topic) {
        m60566t(holder.f54942I, topic, null);
        holder.f54959j.setVisibility(8);
        holder.f54934A.setVisibility(8);
        holder.f54975z.setVisibility(8);
        C26119y.m106942q(m60554h(), ImageUrlBuilder.m98169l(topic.getPhoto()).m98180k(120).m98171b(), holder.f54951b, C25727R.drawable.icon_user_head_portrait);
        holder.f54951b.setOnClickListener(new ViewOnClickListenerC15652y(topic));
        C24207u c24207u = this.f54888i;
        if (c24207u != null) {
            holder.f54952c.setText(c24207u.m98815b0(topic.getCreaterId() + "", topic.getCreaterName()));
        } else {
            holder.f54952c.setText(topic.getCreaterName());
        }
        holder.f54952c.setOnClickListener(new ViewOnClickListenerC15653z(topic));
        m60548R(holder, topic);
        holder.f54960k.setVisibility(0);
        holder.f54963n.setVisibility(0);
        if (!topic.isShowReplyCount() || m60563q(topic)) {
            holder.f54964o.setText(this.f54880a.getString(C8207R.string.topic_review));
        } else {
            holder.f54964o.setText(topic.getS_replyCount2());
        }
        if (topic.isShowPraiseCount()) {
            holder.f54962m.setText(topic.getS_praiseCount2());
        } else {
            holder.f54962m.setText(this.f54880a.getString(C8207R.string.topic_like));
        }
        if (topic.getIsPraise() == 0) {
            holder.f54961l.setImageResource(C8207R.drawable.dynamic_prise);
        } else {
            holder.f54961l.setImageResource(C8207R.drawable.dynamic_prised);
        }
        holder.f54960k.setOnClickListener(new ViewOnClickListenerC15622a(topic));
        holder.f54963n.setOnClickListener(new ViewOnClickListenerC15624b(topic));
        holder.f54954e.setText(topic.getCreaterFacility());
        holder.f54954e.setVisibility(8);
        m60540J(holder, topic);
        topic.getContent_imgs();
        m60534D(holder, topic);
        m60568v(holder, topic);
        m60550T(holder, topic);
        m60536F(holder, topic);
        m60531A(holder, topic);
        m60549S(holder.f54935B, topic);
        m60542L(holder, topic);
        if (this.f54898s == C10883e.f36862j0) {
            holder.f54943J.setVisibility(8);
        }
        holder.f54950a.setTag(holder);
        holder.f54950a.setOnClickListener(new ViewOnClickListenerC15626c(topic, holder));
        InterfaceC15625b0 interfaceC15625b0 = this.f54897r;
        GroupAuth groupAuthMo60575c = interfaceC15625b0 != null ? interfaceC15625b0.mo60575c() : null;
        if (groupAuthMo60575c == null) {
            groupAuthMo60575c = this.f54890k.getGroupAuth();
        }
        if (groupAuthMo60575c.getModifyTopicFolder() == 1 || groupAuthMo60575c.getDelTopicFolder() == 1) {
            holder.f54950a.setOnLongClickListener(new ViewOnLongClickListenerC15628d(holder, topic));
            holder.f54958i.setOnLongClickListener(new ViewOnLongClickListenerC15630e(holder, topic));
        } else {
            holder.f54950a.setOnLongClickListener(new ViewOnLongClickListenerC15632f());
        }
        m60547Q(holder, topic);
        m60537G(holder, topic);
        m60552V(holder, topic);
    }

    /* renamed from: P */
    public void m60546P(InterfaceC15631e0 topicItemListener) {
        this.f54884e = topicItemListener;
    }

    /* renamed from: Q */
    public final void m60547Q(C15633f0 holder, final Topic topic) {
        if (topic != null) {
            List<TopicTagsInfo> label = topic.getLabel();
            if (label == null || label.isEmpty()) {
                holder.f54945L.setVisibility(8);
                return;
            }
            holder.f54945L.setVisibility(0);
            holder.f54947N.setAdapter(new C15634g(label));
        }
    }

    /* renamed from: R */
    public final void m60548R(C15633f0 holder, Topic topic) {
        PrefixItem.PrefixFolder prefixFolder;
        int measuredHeight;
        PrefixItem prefixItem;
        holder.f54957h.setMaxLines(4);
        holder.f54958i.setMaxLines(4);
        String title = topic.getTitle();
        String content = topic.getContent();
        if (topic.getPrefix() == null || topic.getPrefix().isEmpty() || (prefixItem = topic.getPrefix().get(0)) == null || prefixItem.getPrefixType() != 1 || prefixItem.getPrefixFolder() == null) {
            prefixFolder = null;
        } else {
            prefixFolder = prefixItem.getPrefixFolder();
            content = prefixFolder.folderName + content;
        }
        if (C26117w.m106865q(title) || topic.isActiveTopic()) {
            holder.f54957h.setVisibility(8);
        } else {
            holder.f54957h.setVisibility(0);
        }
        if (C26117w.m106865q(content) || topic.isActiveTopic()) {
            holder.f54958i.setVisibility(8);
        } else {
            holder.f54958i.setVisibility(0);
        }
        if (!C26117w.m106865q(content)) {
            content = content.trim();
        }
        if (topic.getChoice() == 1) {
            if (holder.f54957h.getVisibility() == 0) {
                title = "      " + title;
                holder.f54934A.setVisibility(0);
            } else if (holder.f54958i.getVisibility() == 0) {
                content = "      " + content;
                holder.f54975z.setVisibility(0);
            } else {
                holder.f54934A.setVisibility(0);
            }
        }
        SpannableString spannableString = new SpannableString(title == null ? "" : title);
        SpannableString spannableString2 = new SpannableString(content != null ? content : "");
        m60559m(spannableString, null);
        m60559m(spannableString2, prefixFolder);
        if (this.f54895p != null) {
            if (!C26117w.m106867s(title)) {
                for (int i11 = 0; i11 < this.f54895p.size(); i11++) {
                    String str = this.f54895p.get(i11);
                    if (title.contains(str)) {
                        m60567u(title, str, spannableString);
                    }
                }
            }
            if (!C26117w.m106867s(content)) {
                for (int i12 = 0; i12 < this.f54895p.size(); i12++) {
                    String str2 = this.f54895p.get(i12);
                    if (content.contains(str2)) {
                        m60567u(content, str2, spannableString2);
                    }
                }
            }
        }
        holder.f54957h.setText(spannableString);
        holder.f54958i.setText(spannableString2);
        if (holder.f54957h.getVisibility() == 0) {
            holder.f54957h.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            measuredHeight = (int) (holder.f54957h.getMeasuredHeight() / C6514d.m23595d(m60554h(), 18.0f));
        } else {
            measuredHeight = 0;
        }
        if (measuredHeight < 4) {
            holder.f54958i.setMaxLines(4 - measuredHeight);
        } else {
            holder.f54958i.setVisibility(8);
        }
        List<TopicLabelArray> arrayList = new ArrayList<>();
        if (topic.getTopicLabelArray() != null) {
            List<TopicLabelArray> topicLabelArray = topic.getTopicLabelArray();
            if (topicLabelArray.size() > 0) {
                for (int i13 = 0; i13 < topicLabelArray.size(); i13++) {
                    if (topicLabelArray.get(i13).getLabelType() == 1) {
                        m60560n(holder.f54958i, topicLabelArray.get(i13), topic.getGroup(), spannableString2);
                    } else if (topicLabelArray.get(i13).getLabelType() == 2) {
                        arrayList.add(topicLabelArray.get(i13));
                    }
                }
            }
        }
        m60569w(holder, arrayList, topic);
        holder.f54958i.setTag(holder);
        holder.f54958i.setOnClickListener(new ViewOnClickListenerC15636i(topic, holder));
    }

    /* renamed from: T */
    public final void m60550T(C15633f0 holder, Topic topic) {
        holder.f54973x.setVisibility(8);
    }

    /* renamed from: V */
    public final void m60552V(C15633f0 holder, final Topic mTopic) {
        if (mTopic == null || mTopic.getUserTitles() == null) {
            holder.f54948O.setVisibility(8);
            holder.f54949P.setVisibility(8);
            return;
        }
        List<UserTitle> userTitles = mTopic.getUserTitles();
        if (userTitles.size() == 1) {
            m60551U(holder.f54948O, userTitles.get(0));
        } else if (userTitles.size() > 1) {
            m60551U(holder.f54948O, userTitles.get(0));
            m60551U(holder.f54949P, userTitles.get(1));
        }
    }

    /* renamed from: g */
    public final String m60553g(long time) {
        return time <= 0 ? "" : new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(Long.valueOf(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(Long.valueOf(time)).toString();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f54892m.size() + this.f54893n.size() + this.f54894o.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return position < this.f54892m.size() ? this.f54892m.get(position) : position < this.f54892m.size() + this.f54894o.size() ? this.f54894o.get(position - this.f54892m.size()) : this.f54893n.get((position - this.f54892m.size()) - this.f54894o.size());
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return position < this.f54892m.size() ? ViewType.TOP_TOPIC.ordinal() : position < this.f54892m.size() + this.f54894o.size() ? ViewType.FOLDER.ordinal() : ViewType.TOPIC.ordinal();
    }

    /* renamed from: h */
    public final Context m60554h() {
        return this.f54880a;
    }

    /* renamed from: l */
    public final ArrayList<Attachment> m60558l(List<Attachment> list_attachment) {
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

    /* renamed from: m */
    public final void m60559m(SpannableString spannableString, PrefixItem.PrefixFolder prefixFolder) {
        int iIndexOf;
        if (prefixFolder != null) {
            try {
                if (!C26117w.m106867s(prefixFolder.folderName) && (iIndexOf = String.valueOf(spannableString).indexOf(prefixFolder.folderName)) >= 0) {
                    spannableString.setSpan(new C15639l(prefixFolder), iIndexOf, prefixFolder.folderName.length() + iIndexOf, 33);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: o */
    public final void m60561o(ImageView ivImage) {
        if (ivImage == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = ivImage.getLayoutParams();
        int i11 = this.f54886g;
        layoutParams.width = i11;
        layoutParams.height = i11;
        ivImage.setLayoutParams(layoutParams);
        ivImage.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ivImage.setVisibility(8);
        ivImage.setImageResource(C8207R.drawable.ic_default_image);
        ivImage.setBackgroundResource(R.color.transparent);
        ivImage.setOnClickListener(null);
    }

    /* renamed from: p */
    public boolean m60562p() {
        return this.f54891l;
    }

    /* renamed from: q */
    public final boolean m60563q(Topic mTopic) {
        InterfaceC15631e0 interfaceC15631e0 = this.f54884e;
        CourseGroupClassItem courseGroupClassItemMo53673a = interfaceC15631e0 != null ? interfaceC15631e0.mo53673a() : null;
        Group group = mTopic.getGroup();
        return (group == null || group.getGroupAuth() == null || group.getGroupAuth().getShowReplyByClass() != 1 || courseGroupClassItemMo53673a == null || C26117w.m106852d(courseGroupClassItemMo53673a.getClassId(), "-1")) ? false : true;
    }

    /* renamed from: r */
    public final void m60564r(final ImageView ivAvatar, final String url, final String savePath) {
        this.f54881b.m105606k(url, this.f54885f, this.f54882c, new C15642o(url, ivAvatar, savePath), null);
    }

    /* renamed from: s */
    public final void m60565s(PrefixItem.PrefixFolder prefixFolder) {
        InterfaceC15631e0 interfaceC15631e0 = this.f54884e;
        if (interfaceC15631e0 != null) {
            C14125v.m54301p(this.f54880a, prefixFolder.circleId, (int) prefixFolder.folderId, prefixFolder.folderName, interfaceC15631e0.mo53673a());
        } else {
            C14125v.m54301p(this.f54880a, prefixFolder.circleId, (int) prefixFolder.folderId, prefixFolder.folderName, null);
        }
    }

    /* renamed from: w */
    public final void m60569w(C15633f0 holder, final List<TopicLabelArray> topicLabel, Topic topic) {
        if (topicLabel == null || topicLabel.size() <= 0) {
            holder.f54946M.removeAllViews();
            holder.f54944K.setVisibility(8);
            return;
        }
        topicLabel.add(0, null);
        holder.f54946M.removeAllViews();
        holder.f54944K.setVisibility(0);
        String id2 = (topic == null || topic.getGroup() == null) ? "" : topic.getGroup().getId();
        for (int i11 = 0; i11 < topicLabel.size(); i11++) {
            holder.f54946M.addView(m60557k(topicLabel, i11, id2));
        }
    }

    /* renamed from: x */
    public void m60570x(boolean pChoiceModel) {
        this.f54891l = pChoiceModel;
    }

    /* renamed from: y */
    public final void m60571y(final C15623a0 holder, final TopicFolder folder) {
        GroupAuth groupAuth;
        m60566t(holder.f54912k, null, folder);
        holder.f54908g.setVisibility(8);
        holder.f54909h.setVisibility(8);
        holder.f54906e.setVisibility(8);
        if (folder.getUnReadCount() > 0) {
            holder.f54906e.setVisibility(0);
        }
        holder.f54907f.setText(folder.getName());
        InterfaceC15625b0 interfaceC15625b0 = this.f54897r;
        if (interfaceC15625b0 != null) {
            interfaceC15625b0.mo60577e();
            groupAuth = this.f54897r.mo60575c();
        } else {
            groupAuth = null;
        }
        if (groupAuth == null) {
            groupAuth = this.f54890k.getGroupAuth();
        }
        int count = folder.getCount();
        if (count > 0) {
            holder.f54902a.setText(count + "");
        } else {
            holder.f54902a.setText("0");
        }
        if (groupAuth.getModifyTopicFolder() == 1 || groupAuth.getDelTopicFolder() == 1) {
            if (groupAuth.getModifyTopicFolder() == 1) {
                holder.f54908g.setVisibility(0);
            }
            if (groupAuth.getDelTopicFolder() == 1) {
                holder.f54909h.setVisibility(0);
                holder.f54910i.setVisibility(0);
            }
            holder.f54904c.setOnLongClickListener(new ViewOnLongClickListenerC15647t(holder, folder));
            holder.f54903b.setCanSlide(true);
        } else {
            holder.f54904c.setOnLongClickListener(null);
            holder.f54903b.setCanSlide(false);
        }
        holder.f54909h.setOnClickListener(new ViewOnClickListenerC15648u(holder, folder));
        holder.f54908g.setOnClickListener(new ViewOnClickListenerC15649v(holder, folder));
        holder.f54910i.setOnClickListener(new ViewOnClickListenerC15650w(folder));
        holder.f54904c.setTag(holder);
        holder.f54904c.setOnClickListener(new ViewOnClickListenerC15651x(folder, holder));
    }

    /* renamed from: z */
    public void m60572z(View foot) {
        this.f54899t = (TopicListFooter) foot;
    }

    public TopicSubListAdapter(Context context, List<Topic> topTopicList, List<Topic> topicList, List<TopicFolder> folderList, C24207u personGroupDataManager, C16694s1 liveHelper, List<String> segWords) {
        this.f54880a = context;
        this.f54892m = topTopicList;
        this.f54893n = topicList;
        this.f54894o = folderList;
        this.f54886g = (int) ((C6515e.m23597b(C6515e.m23600e(context)).getWidth() - C6514d.m23592a(context, 89.0f)) / 3.0f);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.f54882c = new C41774a.b().m169018m(true).m169019n(false).m169020o(options).m169017l();
        this.f54887h = new Handler();
        this.f54888i = personGroupDataManager;
        this.f54889j = liveHelper;
        this.f54895p = segWords;
    }

    /* renamed from: D */
    public final void m60534D(final C15633f0 holder, final Topic topic) {
        List<TopicImage> content_imgs = topic.getContent_imgs();
        List<Attachment> attachment = topic.getAttachment();
        ArrayList<Attachment> arrayListM60558l = m60558l(attachment);
        if (content_imgs != null && !content_imgs.isEmpty()) {
            holder.f54959j.setVisibility(0);
            holder.f54938E.setVisibility(0);
            content_imgs.size();
            if (arrayListM60558l != null && !arrayListM60558l.isEmpty()) {
                holder.f54938E.m74133n(content_imgs, arrayListM60558l);
                return;
            } else {
                holder.f54938E.m74133n(content_imgs, null);
                return;
            }
        }
        if (attachment != null && !attachment.isEmpty()) {
            if (arrayListM60558l != null && !arrayListM60558l.isEmpty()) {
                holder.f54938E.m74133n(null, arrayListM60558l);
                holder.f54959j.setVisibility(0);
                holder.f54938E.setVisibility(0);
                return;
            } else {
                holder.f54959j.setVisibility(8);
                holder.f54938E.setVisibility(8);
                return;
            }
        }
        holder.f54959j.setVisibility(8);
        holder.f54938E.setVisibility(8);
    }

    /* renamed from: F */
    public final void m60536F(C15633f0 holder, final Topic item) {
        LastReply lastReply = item.getLastReply();
        if (lastReply != null && lastReply.getUid() != 0) {
            String name = lastReply.getName();
            if (C26117w.m106865q(name)) {
                name = lastReply.getNick();
            }
            String content = "";
            if (name == null) {
                name = "";
            }
            holder.f54967r.setText(name + ": ");
            if (lastReply.getContent() != null) {
                content = lastReply.getContent();
            }
            String str = content + " ";
            Spannable smiledText = SmileUtils.getSmiledText(m60554h(), str);
            if (smiledText != null) {
                holder.f54968s.setText(smiledText);
            } else {
                holder.f54968s.setText(str);
            }
            holder.f54969t.setText(m60553g(lastReply.getTime()));
            holder.f54966q.setVisibility(0);
            holder.f54967r.setOnClickListener(new ViewOnClickListenerC15643p(lastReply));
            holder.f54968s.setOnClickListener(new ViewOnClickListenerC15644q(item));
            return;
        }
        holder.f54966q.setVisibility(8);
        holder.f54967r.setOnClickListener(null);
        holder.f54968s.setOnClickListener(null);
    }

    /* renamed from: J */
    public final void m60540J(C15633f0 holder, Topic topic) {
        if (topic.getCreate_time() > 0) {
            holder.f54953d.setText(m60553g(topic.getCreate_time()));
            holder.f54953d.setVisibility(0);
        } else {
            holder.f54953d.setText("");
            holder.f54953d.setVisibility(8);
        }
    }

    /* renamed from: K */
    public final void m60541K(C15633f0 holder, final Topic item) {
        if (item.getReadPersonCount() <= 0) {
            holder.f54965p.setText("0");
            return;
        }
        holder.f54965p.setText(C2979d.m4410a(item.getReadPersonCount()));
        holder.f54965p.setVisibility(0);
    }

    /* renamed from: N */
    public void m60544N(C15629d0 holder, Topic topTopic) {
        AttChatCourse att_chat_course;
        AttMission att_mission;
        String title = topTopic.getTitle();
        if (topTopic.getAlreadlyRead() == 1 && topTopic.getRemind() == 1) {
            holder.f54925e.setVisibility(0);
        } else {
            holder.f54925e.setVisibility(8);
        }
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
        holder.f54924d.setText(title);
    }

    /* renamed from: S */
    public final void m60549S(ImageView ivUnreadTag, Topic item) {
        if (item.getAlreadlyRead() == 1) {
            ivUnreadTag.setVisibility(0);
        } else {
            ivUnreadTag.setVisibility(8);
        }
    }

    /* renamed from: U */
    public final void m60551U(ImageView view, UserTitle userTitle) {
        if (!C26117w.m106867s(userTitle.getLogo())) {
            view.setVisibility(0);
            if (userTitle.getHeight() > 0 && userTitle.getWidth() > 0) {
                int width = (int) ((userTitle.getWidth() / userTitle.getHeight()) * C6514d.m23592a(this.f54880a, 18.0f));
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = width;
                view.setLayoutParams(layoutParams);
                C26119y.m106942q(this.f54880a, userTitle.getLogo(), view, C25727R.drawable.icon_user_head_portrait);
                return;
            }
            view.setVisibility(8);
            return;
        }
        view.setVisibility(8);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        C15633f0 c15633f0;
        C15623a0 c15623a0;
        C15629d0 c15629d0;
        int itemViewType = getItemViewType(position);
        if (itemViewType == ViewType.TOP_TOPIC.ordinal()) {
            if (convertView == null) {
                convertView = LayoutInflater.from(m60554h()).inflate(C8207R.layout.item_sub_top_topic, (ViewGroup) null);
                c15629d0 = new C15629d0(convertView);
                convertView.setTag(c15629d0);
            } else {
                c15629d0 = (C15629d0) convertView.getTag();
            }
            m60543M(c15629d0, (Topic) getItem(position), position);
            return convertView;
        }
        if (itemViewType == ViewType.FOLDER.ordinal()) {
            if (convertView == null) {
                convertView = LayoutInflater.from(m60554h()).inflate(C8207R.layout.item_sub_topic_folder, (ViewGroup) null);
                c15623a0 = new C15623a0(convertView);
                convertView.setTag(c15623a0);
            } else {
                c15623a0 = (C15623a0) convertView.getTag();
            }
            m60571y(c15623a0, (TopicFolder) getItem(position));
            return convertView;
        }
        if (convertView == null) {
            convertView = LayoutInflater.from(m60554h()).inflate(C8207R.layout.item_sub_topic, (ViewGroup) null);
            TopicRootItemView topicRootItemView = (TopicRootItemView) convertView;
            topicRootItemView.setChoiceModel(this.f54891l);
            c15633f0 = new C15633f0(topicRootItemView);
            convertView.setTag(c15633f0);
        } else {
            c15633f0 = (C15633f0) convertView.getTag();
        }
        if (position == this.f54892m.size() + this.f54894o.size()) {
            c15633f0.f54940G.setVisibility(0);
        } else {
            c15633f0.f54940G.setVisibility(8);
        }
        if (this.f54898s != C10883e.f36862j0 && position == getCount() - 1) {
            c15633f0.f54941H.setVisibility(8);
        } else {
            c15633f0.f54941H.setVisibility(0);
        }
        m60545O(c15633f0, (Topic) getItem(position));
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ViewType.values().length;
    }

    @NonNull
    /* renamed from: k */
    public final TextView m60557k(List<TopicLabelArray> topicLabel, int i11, String finalGroupId) {
        TopicLabelArray topicLabelArray = topicLabel.get(i11);
        TextView textView = (TextView) LayoutInflater.from(this.f54880a).inflate(C8207R.layout.layout_topic_list_attachment_tags, (ViewGroup) null).findViewById(C8207R.id.tv_tab_name);
        if (C0264s.m968a(topicLabelArray)) {
            textView.setText(topicLabelArray.getName());
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ai_tag, 0, 0, 0);
        }
        textView.setOnClickListener(new ViewOnClickListenerC15637j(topicLabelArray, finalGroupId));
        return textView;
    }

    /* renamed from: n */
    public final void m60560n(TextView tvContent, TopicLabelArray topicLabel, Group group, SpannableString spannableString) {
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
                        spannableString.setSpan(new C15640m(id2, topicLabel), iIndexOf, length, 33);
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

    /* renamed from: u */
    public final void m60567u(String content, String segWord, SpannableString span) {
        int iIndexOf = content.indexOf(segWord);
        while (iIndexOf != -1) {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor(WheelView.f45509w));
            int length = segWord.length() + iIndexOf;
            span.setSpan(foregroundColorSpan, iIndexOf, length, 18);
            iIndexOf = content.indexOf(segWord, length);
        }
    }

    /* renamed from: v */
    public final void m60568v(final C15633f0 holder, final Topic topic) {
        if (topic.getAttachment() != null && !topic.getAttachment().isEmpty()) {
            holder.f54971v.setOnItemLongClickListener(new C15641n(holder, topic));
            List<Attachment> attachment = topic.getAttachment();
            if (m60555i(attachment) != -1) {
                holder.f54971v.setVisibility(0);
                holder.f54971v.m31948n(attachment, m60556j(attachment, topic.getFirstAttachment()));
                return;
            }
            holder.f54971v.setVisibility(8);
            return;
        }
        holder.f54971v.setVisibility(8);
    }
}
