package com.chaoxing.mobile.group.topic;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.common.FooterViewHolder;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.TopicRootAdapter;
import com.chaoxing.mobile.group.widget.EditTopicItemView;
import com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.util.C22785o0;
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
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class BatchEditTopicFolderAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<TopicFolder> f49223a;

    /* renamed from: b */
    public List<Topic> f49224b;

    /* renamed from: c */
    public Context f49225c;

    /* renamed from: d */
    public TopicRootAdapter.InterfaceC13957c0 f49226d;

    /* renamed from: e */
    public C24207u f49227e;

    /* renamed from: n */
    public Group f49236n;

    /* renamed from: o */
    public int f49237o;

    /* renamed from: p */
    public InterfaceC14287u f49238p;

    /* renamed from: r */
    public boolean f49240r;

    /* renamed from: s */
    public boolean f49241s;

    /* renamed from: f */
    public int f49228f = 0;

    /* renamed from: g */
    public int f49229g = 1;

    /* renamed from: h */
    public int f49230h = 2;

    /* renamed from: i */
    public int f49231i = 5;

    /* renamed from: j */
    public boolean f49232j = false;

    /* renamed from: k */
    public int f49233k = 100;

    /* renamed from: l */
    public ArrayList<TopicFolder> f49234l = new ArrayList<>();

    /* renamed from: m */
    public ArrayList<Topic> f49235m = new ArrayList<>();

    /* renamed from: q */
    public List<View> f49239q = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$a */
    public class ViewOnClickListenerC14267a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49242a;

        /* renamed from: b */
        public final /* synthetic */ C14285s f49243b;

        public ViewOnClickListenerC14267a(final TopicFolder val$folder, final C14285s val$holder) {
            this.f49242a = val$folder;
            this.f49243b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            boolean zMo55133c = BatchEditTopicFolderAdapter.this.f49238p.mo55133c(this.f49242a);
            if (BatchEditTopicFolderAdapter.this.f49235m.size() + BatchEditTopicFolderAdapter.this.f49234l.size() >= BatchEditTopicFolderAdapter.this.f49233k && !zMo55133c) {
                C6518a.m23606k(BatchEditTopicFolderAdapter.this.f49225c, BatchEditTopicFolderAdapter.this.f49225c.getString(C8207R.string.group_choose_max_count, Integer.valueOf(BatchEditTopicFolderAdapter.this.f49233k))).m23623s();
            } else {
                this.f49243b.f49272c.setChecked(!zMo55133c);
                BatchEditTopicFolderAdapter.this.f49238p.mo55131a(this.f49242a, !zMo55133c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$b */
    public class ViewOnTouchListenerC14268b implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ C14285s f49245a;

        public ViewOnTouchListenerC14268b(final C14285s val$holder) {
            this.f49245a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (BatchEditTopicFolderAdapter.this.f49238p == null) {
                return false;
            }
            BatchEditTopicFolderAdapter.this.f49238p.mo55134d(this.f49245a);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$c */
    public class ViewOnClickListenerC14269c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C14288v f49247a;

        /* renamed from: b */
        public final /* synthetic */ Topic f49248b;

        public ViewOnClickListenerC14269c(final C14288v val$holder, final Topic val$topic) {
            this.f49247a = val$holder;
            this.f49248b = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BatchEditTopicFolderAdapter.this.m55157D(this.f49247a, this.f49248b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$d */
    public class ViewOnLongClickListenerC14270d implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f49250a;

        public ViewOnLongClickListenerC14270d(final Topic val$topic) {
            this.f49250a = val$topic;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View pView) {
            NBSActionInstrumentation.onLongClickEventEnter(pView);
            if (BatchEditTopicFolderAdapter.this.f49238p != null) {
                BatchEditTopicFolderAdapter.this.f49238p.mo55135e(this.f49250a);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$e */
    public class C14271e extends AbstractC32285a {
        public C14271e(List datas) {
            super(datas);
        }

        @Override // com.zhy.view.flowlayout.AbstractC32285a
        /* renamed from: d */
        public View mo53768d(FlowLayout parent, final int position, Object sf1) {
            View viewInflate = LayoutInflater.from(BatchEditTopicFolderAdapter.this.f49225c).inflate(C8207R.layout.layout_topic_list_tabs, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_tab_name);
            if (sf1 instanceof TopicTagsInfo) {
                textView.setText("" + ((TopicTagsInfo) sf1).getName());
            }
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$f */
    public class ViewOnClickListenerC14272f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f49253a;

        public ViewOnClickListenerC14272f(final Topic val$topic) {
            this.f49253a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BatchEditTopicFolderAdapter.this.f49226d.mo53756l(this.f49253a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$g */
    public class ViewOnClickListenerC14273g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f49255a;

        public ViewOnClickListenerC14273g(final Topic val$topic) {
            this.f49255a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BatchEditTopicFolderAdapter.this.f49226d.mo53747c(this.f49255a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$h */
    public class ViewOnClickListenerC14274h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f49257a;

        public ViewOnClickListenerC14274h(final Topic val$topic) {
            this.f49257a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BatchEditTopicFolderAdapter.this.f49226d.mo53746b(this.f49257a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$i */
    public class C14275i extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ PrefixItem.PrefixFolder f49259a;

        public C14275i(final PrefixItem.PrefixFolder val$prefixFolder) {
            this.f49259a = val$prefixFolder;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            Context context = BatchEditTopicFolderAdapter.this.f49225c;
            PrefixItem.PrefixFolder prefixFolder = this.f49259a;
            C14125v.m54301p(context, prefixFolder.circleId, (int) prefixFolder.folderId, prefixFolder.folderName, BatchEditTopicFolderAdapter.this.f49226d.mo53745a());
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
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$j */
    public class ViewOnClickListenerC14276j implements View.OnClickListener {
        public ViewOnClickListenerC14276j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (BatchEditTopicFolderAdapter.this.f49238p != null) {
                BatchEditTopicFolderAdapter.this.f49238p.mo55136f(1, 2);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$k */
    public class ViewOnClickListenerC14277k implements View.OnClickListener {
        public ViewOnClickListenerC14277k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (BatchEditTopicFolderAdapter.this.f49238p != null) {
                BatchEditTopicFolderAdapter.this.f49238p.mo55136f(1, 0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$l */
    public class ViewOnClickListenerC14278l implements View.OnClickListener {
        public ViewOnClickListenerC14278l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (BatchEditTopicFolderAdapter.this.f49238p != null) {
                BatchEditTopicFolderAdapter.this.f49238p.mo55136f(1, 1);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$m */
    public class ViewOnClickListenerC14279m implements View.OnClickListener {
        public ViewOnClickListenerC14279m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (BatchEditTopicFolderAdapter.this.f49238p != null) {
                BatchEditTopicFolderAdapter.this.f49238p.mo55136f(2, 0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$n */
    public class ViewOnLongClickListenerC14280n implements View.OnLongClickListener {
        public ViewOnLongClickListenerC14280n() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View pView) {
            NBSActionInstrumentation.onLongClickEventEnter(pView);
            if (BatchEditTopicFolderAdapter.this.f49238p != null) {
                BatchEditTopicFolderAdapter.this.f49238p.mo55138h();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$o */
    public class ViewOnLongClickListenerC14281o implements View.OnLongClickListener {
        public ViewOnLongClickListenerC14281o() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View pView) {
            NBSActionInstrumentation.onLongClickEventEnter(pView);
            if (BatchEditTopicFolderAdapter.this.f49238p != null) {
                BatchEditTopicFolderAdapter.this.f49238p.mo55138h();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$p */
    public class ViewOnClickListenerC14282p implements View.OnClickListener {
        public ViewOnClickListenerC14282p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (BatchEditTopicFolderAdapter.this.f49238p != null) {
                BatchEditTopicFolderAdapter.this.f49238p.mo55136f(3, 0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$q */
    public class ViewOnLongClickListenerC14283q implements View.OnLongClickListener {
        public ViewOnLongClickListenerC14283q() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View pView) {
            NBSActionInstrumentation.onLongClickEventEnter(pView);
            if (BatchEditTopicFolderAdapter.this.f49238p != null) {
                BatchEditTopicFolderAdapter.this.f49238p.mo55138h();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$r */
    public class ViewOnClickListenerC14284r implements View.OnClickListener {
        public ViewOnClickListenerC14284r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (BatchEditTopicFolderAdapter.this.f49238p != null) {
                BatchEditTopicFolderAdapter.this.f49238p.mo55136f(4, 0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$s */
    public class C14285s extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f49270a;

        /* renamed from: b */
        public final ImageView f49271b;

        /* renamed from: c */
        public final CheckBox f49272c;

        /* renamed from: d */
        public final View f49273d;

        /* renamed from: e */
        public final TextView f49274e;

        public C14285s(View rootView) {
            super(rootView);
            this.f49270a = (TextView) rootView.findViewById(C8207R.id.tvName);
            this.f49271b = (ImageView) rootView.findViewById(C8207R.id.iv_sort);
            this.f49272c = (CheckBox) rootView.findViewById(C8207R.id.cbSelect);
            this.f49273d = rootView.findViewById(C8207R.id.rlContainer);
            this.f49274e = (TextView) rootView.findViewById(C8207R.id.tv_group_count);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$t */
    public class C14286t extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f49276a;

        /* renamed from: b */
        public final View f49277b;

        /* renamed from: c */
        public final TextView f49278c;

        /* renamed from: d */
        public final TextView f49279d;

        /* renamed from: e */
        public final View f49280e;

        /* renamed from: f */
        public final TextView f49281f;

        /* renamed from: g */
        public final View f49282g;

        /* renamed from: h */
        public final TextView f49283h;

        /* renamed from: i */
        public final TextView f49284i;

        /* renamed from: j */
        public final View f49285j;

        public C14286t(View rootView) {
            super(rootView);
            this.f49276a = rootView.findViewById(C8207R.id.ll_all_layout);
            this.f49277b = rootView.findViewById(C8207R.id.ll_view);
            this.f49278c = (TextView) rootView.findViewById(C8207R.id.tv_check_des);
            this.f49279d = (TextView) rootView.findViewById(C8207R.id.tv_label);
            this.f49280e = rootView.findViewById(C8207R.id.ll_view1);
            this.f49281f = (TextView) rootView.findViewById(C8207R.id.tv_label1);
            this.f49282g = rootView.findViewById(C8207R.id.ll_viewLabel);
            this.f49283h = (TextView) rootView.findViewById(C8207R.id.tv_mangeLabel);
            this.f49284i = (TextView) rootView.findViewById(C8207R.id.tv_labelText);
            this.f49285j = rootView.findViewById(C8207R.id.ll_folder_view);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$u */
    public interface InterfaceC14287u {
        /* renamed from: a */
        void mo55131a(TopicFolder topicFolder, boolean select);

        /* renamed from: b */
        void mo55132b(Topic topic, boolean select);

        /* renamed from: c */
        boolean mo55133c(TopicFolder topicFolder);

        /* renamed from: d */
        void mo55134d(C14285s holder);

        /* renamed from: e */
        void mo55135e(Topic topic);

        /* renamed from: f */
        void mo55136f(int type, int routingType);

        /* renamed from: g */
        void mo55137g(TopicFolder topicFolder);

        /* renamed from: h */
        void mo55138h();

        /* renamed from: i */
        boolean mo55139i(Topic topic);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter$v */
    public class C14288v extends RecyclerView.ViewHolder {

        /* renamed from: A */
        public FrameLayout f49287A;

        /* renamed from: B */
        public FrameLayout f49288B;

        /* renamed from: C */
        public FrameLayout f49289C;

        /* renamed from: D */
        public View f49290D;

        /* renamed from: E */
        public View f49291E;

        /* renamed from: F */
        public View f49292F;

        /* renamed from: G */
        public RelativeLayout f49293G;

        /* renamed from: H */
        public LinearLayout f49294H;

        /* renamed from: I */
        public View f49295I;

        /* renamed from: J */
        public TagFlowLayout f49296J;

        /* renamed from: K */
        public View f49297K;

        /* renamed from: a */
        public CheckBox f49299a;

        /* renamed from: b */
        public TextView f49300b;

        /* renamed from: c */
        public DynamicItemImageAndVideoLayout f49301c;

        /* renamed from: d */
        public View f49302d;

        /* renamed from: e */
        public CircleImageView f49303e;

        /* renamed from: f */
        public TextView f49304f;

        /* renamed from: g */
        public StatisUserDataView f49305g;

        /* renamed from: h */
        public Button f49306h;

        /* renamed from: i */
        public TextView f49307i;

        /* renamed from: j */
        public View f49308j;

        /* renamed from: k */
        public TextView f49309k;

        /* renamed from: l */
        public TextView f49310l;

        /* renamed from: m */
        public View f49311m;

        /* renamed from: n */
        public TextView f49312n;

        /* renamed from: o */
        public TextView f49313o;

        /* renamed from: p */
        public View f49314p;

        /* renamed from: q */
        public AttachmentViewLayout f49315q;

        /* renamed from: r */
        public View f49316r;

        /* renamed from: s */
        public TextView f49317s;

        /* renamed from: t */
        public TextView f49318t;

        /* renamed from: u */
        public TextView f49319u;

        /* renamed from: v */
        public TextView f49320v;

        /* renamed from: w */
        public TextView f49321w;

        /* renamed from: x */
        public View f49322x;

        /* renamed from: y */
        public View f49323y;

        /* renamed from: z */
        public ImageView f49324z;

        public C14288v(View itemView) {
            super(itemView);
            this.f49302d = itemView;
            this.f49299a = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
            this.f49303e = (CircleImageView) itemView.findViewById(C8207R.id.iv_avatar);
            this.f49304f = (TextView) itemView.findViewById(C8207R.id.tv_author);
            this.f49305g = (StatisUserDataView) itemView.findViewById(C8207R.id.flower);
            this.f49306h = (Button) itemView.findViewById(C8207R.id.btn_attention);
            this.f49307i = (TextView) itemView.findViewById(C8207R.id.tv_unit);
            this.f49308j = itemView.findViewById(C8207R.id.title);
            this.f49309k = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f49310l = (TextView) itemView.findViewById(C8207R.id.tv_title_tag);
            this.f49311m = itemView.findViewById(C8207R.id.text);
            this.f49312n = (TextView) itemView.findViewById(C8207R.id.tv_text);
            this.f49313o = (TextView) itemView.findViewById(C8207R.id.tv_text_tag);
            this.f49314p = itemView.findViewById(C8207R.id.image);
            this.f49301c = (DynamicItemImageAndVideoLayout) itemView.findViewById(C8207R.id.vg_images);
            this.f49315q = (AttachmentViewLayout) itemView.findViewById(C8207R.id.attachment);
            this.f49316r = itemView.findViewById(C8207R.id.reply);
            this.f49317s = (TextView) itemView.findViewById(C8207R.id.tv_replier);
            this.f49318t = (TextView) itemView.findViewById(C8207R.id.tv_reply_text);
            this.f49319u = (TextView) itemView.findViewById(C8207R.id.tv_publish_time);
            this.f49300b = (TextView) itemView.findViewById(C8207R.id.btn_share);
            this.f49320v = (TextView) itemView.findViewById(C8207R.id.btn_praise);
            this.f49321w = (TextView) itemView.findViewById(C8207R.id.btn_reply);
            this.f49322x = itemView.findViewById(C8207R.id.content_cover);
            this.f49323y = itemView.findViewById(C8207R.id.attachment_cover);
            this.f49324z = (ImageView) itemView.findViewById(C8207R.id.ivUnreadTag);
            this.f49287A = (FrameLayout) itemView.findViewById(C8207R.id.flPraise);
            this.f49288B = (FrameLayout) itemView.findViewById(C8207R.id.flShare);
            this.f49289C = (FrameLayout) itemView.findViewById(C8207R.id.flReply);
            this.f49290D = itemView.findViewById(C8207R.id.dliver);
            this.f49291E = itemView.findViewById(C8207R.id.bottom_dliver);
            this.f49292F = itemView.findViewById(C8207R.id.view_cover);
            this.f49293G = (RelativeLayout) itemView.findViewById(C8207R.id.count);
            this.f49294H = (LinearLayout) itemView.findViewById(C8207R.id.reply);
            this.f49295I = itemView.findViewById(C8207R.id.ll_tabs_view);
            this.f49296J = (TagFlowLayout) itemView.findViewById(C8207R.id.id_flowlayout_tags);
            View viewFindViewById = itemView.findViewById(C8207R.id.view_deliver);
            this.f49297K = viewFindViewById;
            viewFindViewById.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: A */
    public boolean m55154A() {
        return this.f49232j;
    }

    /* renamed from: C */
    public final void m55156C(C14288v holder, final Topic topic) {
        holder.f49306h.setVisibility(8);
    }

    /* renamed from: D */
    public final void m55157D(C14288v holder, Topic topic) {
        boolean zMo55139i = this.f49238p.mo55139i(topic);
        int size = this.f49235m.size() + this.f49234l.size();
        int i11 = this.f49233k;
        if (size < i11 || zMo55139i) {
            holder.f49299a.setChecked(!zMo55139i);
            this.f49238p.mo55132b(topic, !zMo55139i);
        } else {
            Context context = this.f49225c;
            C6518a.m23606k(context, context.getString(C8207R.string.group_choose_max_count, Integer.valueOf(i11))).m23623s();
        }
    }

    /* renamed from: F */
    public void m55159F(boolean footIsShow) {
        this.f49240r = footIsShow;
    }

    /* renamed from: G */
    public final void m55160G(final C14288v holder, final Topic topic) {
        holder.f49314p.setVisibility(8);
        List<TopicImage> content_imgs = topic.getContent_imgs();
        if (content_imgs == null || content_imgs.isEmpty()) {
            return;
        }
        holder.f49301c.m74133n(content_imgs, null);
        holder.f49301c.setVisibility(0);
        holder.f49314p.setVisibility(0);
    }

    /* renamed from: H */
    public void m55161H(InterfaceC14287u onItemDropListener) {
        this.f49238p = onItemDropListener;
    }

    /* renamed from: I */
    public void m55162I(TopicRootAdapter.InterfaceC13957c0 onOperateCallbacks) {
        this.f49226d = onOperateCallbacks;
    }

    /* renamed from: J */
    public void m55163J(boolean selectAll) {
        this.f49241s = selectAll;
    }

    /* renamed from: K */
    public void m55164K(ArrayList<TopicFolder> pSelectFolders) {
        this.f49234l = pSelectFolders;
    }

    /* renamed from: L */
    public void m55165L(ArrayList<Topic> pSelectTopics) {
        this.f49235m = pSelectTopics;
    }

    /* renamed from: M */
    public void m55166M(boolean showSortHintBar) {
        int i11 = this.f49237o;
        if (i11 == 1 || i11 == 3) {
            showSortHintBar = false;
        }
        if (this.f49232j != showSortHintBar) {
            this.f49232j = showSortHintBar;
            notifyDataSetChanged();
        }
    }

    /* renamed from: N */
    public void m55167N(int showViewType) {
        this.f49237o = showViewType;
    }

    /* renamed from: O */
    public final void m55168O(C14288v holder, Topic topic) {
        PrefixItem.PrefixFolder prefixFolder;
        int measuredHeight;
        PrefixItem prefixItem;
        holder.f49312n.setMaxLines(4);
        String content = topic.getContent();
        holder.f49312n.setText(content);
        holder.f49309k.setMaxLines(4);
        String title = topic.getTitle();
        if (C26117w.m106867s(title)) {
            title = "";
        }
        holder.f49309k.setText(title);
        if (C26117w.m106865q(title) || topic.isActiveTopic()) {
            holder.f49308j.setVisibility(8);
        } else {
            holder.f49308j.setVisibility(0);
        }
        if (topic.getPrefix() == null || topic.getPrefix().isEmpty() || (prefixItem = topic.getPrefix().get(0)) == null || prefixItem.getPrefixType() != 1 || prefixItem.getPrefixFolder() == null) {
            prefixFolder = null;
        } else {
            prefixFolder = prefixItem.getPrefixFolder();
            content = prefixFolder.folderName + content;
        }
        if (C26117w.m106865q(content) || topic.isActiveTopic()) {
            holder.f49311m.setVisibility(8);
        } else {
            holder.f49311m.setVisibility(0);
        }
        if (holder.f49308j.getVisibility() == 0) {
            holder.f49309k.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            measuredHeight = (int) (holder.f49309k.getMeasuredHeight() / C6514d.m23595d(this.f49225c, 18.0f));
        } else {
            measuredHeight = 0;
        }
        if (measuredHeight < 4) {
            holder.f49312n.setMaxLines(4 - measuredHeight);
        } else {
            holder.f49311m.setVisibility(8);
        }
        holder.f49310l.setVisibility(8);
        holder.f49313o.setVisibility(8);
        if (topic.getChoice() == 1) {
            if (holder.f49308j.getVisibility() == 0 || (holder.f49308j.getVisibility() == 8 && holder.f49311m.getVisibility() == 8)) {
                holder.f49310l.setVisibility(0);
                holder.f49313o.setVisibility(8);
                holder.f49308j.setVisibility(0);
            } else if (holder.f49311m.getVisibility() == 0) {
                holder.f49313o.setVisibility(0);
            }
        }
        m55153y(title, holder.f49309k, null);
        m55153y(content, holder.f49312n, prefixFolder);
    }

    /* renamed from: P */
    public final void m55169P(C14288v holder, Topic topic) {
        holder.f49299a.setVisibility(0);
        holder.f49299a.setChecked(this.f49238p.mo55139i(topic));
        holder.f49299a.setClickable(false);
        holder.f49302d.setOnClickListener(new ViewOnClickListenerC14269c(holder, topic));
        holder.f49302d.setOnLongClickListener(new ViewOnLongClickListenerC14270d(topic));
        C26119y.m106942q(this.f49225c, ImageUrlBuilder.m98169l(topic.getPhoto()).m98180k(120).m98171b(), holder.f49303e, C25727R.drawable.icon_user_head_portrait);
        holder.f49304f.setText(topic.getCreaterName());
        m55171S(holder, topic);
        m55158E(holder, topic);
        m55156C(holder, topic);
        m55144R(holder.f49324z, topic);
        holder.f49307i.setText(topic.getCreaterFacility());
        holder.f49307i.setVisibility(8);
        m55168O(holder, topic);
        m55160G(holder, topic);
        m55155B(holder, topic);
        m55170Q(holder, topic);
    }

    /* renamed from: Q */
    public final void m55170Q(C14288v holder, final Topic topic) {
        if (topic == null) {
            holder.f49295I.setVisibility(8);
            return;
        }
        List<TopicTagsInfo> label = topic.getLabel();
        if (label == null || label.isEmpty()) {
            holder.f49295I.setVisibility(8);
            return;
        }
        holder.f49295I.setVisibility(0);
        holder.f49296J.setAdapter(new C14271e(label));
    }

    /* renamed from: S */
    public final void m55171S(C14288v holder, Topic topic) {
        holder.f49305g.setVisibility(8);
    }

    /* renamed from: T */
    public void m55172T(Group mGroup) {
        this.f49236n = mGroup;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f49223a.size() + this.f49224b.size() + (m55154A() ? 1 : 0) + this.f49239q.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.f49232j) {
            if (position == 0) {
                return this.f49230h;
            }
            position--;
        }
        return position < this.f49223a.size() ? this.f49228f : position < this.f49223a.size() + this.f49224b.size() ? this.f49229g : this.f49231i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == this.f49230h ? new C14286t(LayoutInflater.from(this.f49225c).inflate(C8207R.layout.header_label_edit_recycle, parent, false)) : viewType == this.f49228f ? new C14285s(LayoutInflater.from(this.f49225c).inflate(C8207R.layout.layout_edit_topicfolder, (ViewGroup) null)) : viewType == this.f49229g ? new C14288v(new EditTopicItemView(this.f49225c)) : viewType == this.f49231i ? new FooterViewHolder(this.f49239q.get(0)) : new C14288v(new EditTopicItemView(this.f49225c));
    }

    /* renamed from: v */
    public void m55173v(View footer) {
        this.f49239q.add(footer);
    }

    /* renamed from: w */
    public List<View> m55174w() {
        return this.f49239q;
    }

    /* renamed from: x */
    public Group m55175x() {
        return this.f49236n;
    }

    /* renamed from: z */
    public boolean m55176z() {
        return this.f49240r;
    }

    public BatchEditTopicFolderAdapter(Context context, List<TopicFolder> mTopicFolders, List<Topic> topicList) {
        this.f49225c = context;
        this.f49223a = mTopicFolders;
        this.f49224b = topicList;
        this.f49227e = C24207u.m98746M(context);
    }

    /* renamed from: R */
    private void m55144R(ImageView ivUnreadTag, Topic item) {
        if (item.getAlreadlyRead() == 1) {
            ivUnreadTag.setVisibility(0);
        } else {
            ivUnreadTag.setVisibility(8);
        }
    }

    /* renamed from: n */
    public static /* synthetic */ void m55145n(BatchEditTopicFolderAdapter batchEditTopicFolderAdapter, TopicFolder topicFolder, View view) {
        batchEditTopicFolderAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC14287u interfaceC14287u = batchEditTopicFolderAdapter.f49238p;
        if (interfaceC14287u != null) {
            interfaceC14287u.mo55137g(topicFolder);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: y */
    private void m55153y(String content, TextView tvContent, PrefixItem.PrefixFolder prefixFolder) {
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
                    spannableString.setSpan(new C14275i(prefixFolder), iIndexOf, prefixFolder.folderName.length() + iIndexOf, 33);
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

    /* renamed from: B */
    public final void m55155B(final C14288v holder, final Topic topic) {
        if (topic.getAttachment() != null && !topic.getAttachment().isEmpty()) {
            holder.f49315q.setOnItemClickListener(null);
            holder.f49315q.m31948n(topic.getAttachment(), 0);
            holder.f49315q.setVisibility(0);
            return;
        }
        holder.f49315q.setVisibility(8);
    }

    /* renamed from: E */
    public final void m55158E(C14288v holder, final Topic topic) {
        long create_time = topic.getCreate_time();
        if (create_time > 0) {
            holder.f49319u.setText(C22785o0.m91434a(create_time));
            holder.f49319u.setVisibility(0);
        } else {
            holder.f49319u.setVisibility(8);
        }
        holder.f49288B.setOnClickListener(new ViewOnClickListenerC14272f(topic));
        holder.f49300b.setText(C8207R.string.topic_share);
        if (!topic.isShowPraiseCount()) {
            holder.f49320v.setText(C8207R.string.topic_like);
        } else {
            holder.f49320v.setText(topic.getS_praiseCount2());
        }
        if (topic.getIsPraise() == 0) {
            holder.f49320v.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.dynamic_prise, 0, 0, 0);
        } else {
            holder.f49320v.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.dynamic_prised, 0, 0, 0);
        }
        holder.f49287A.setOnClickListener(new ViewOnClickListenerC14273g(topic));
        if (!topic.isShowReplyCount()) {
            holder.f49321w.setText(this.f49225c.getString(C8207R.string.topic_review));
        } else {
            holder.f49321w.setText(topic.getS_replyCount2());
        }
        holder.f49289C.setOnClickListener(new ViewOnClickListenerC14274h(topic));
    }

    public Object getItem(int position) {
        if (m55154A()) {
            if (position == 0) {
                return null;
            }
            position--;
        }
        if (position < this.f49223a.size()) {
            return this.f49223a.get(position);
        }
        if (position < this.f49223a.size() + this.f49224b.size()) {
            return this.f49224b.get(position - this.f49223a.size());
        }
        return this.f49239q.get((position - this.f49223a.size()) - this.f49224b.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final RecyclerView.ViewHolder viewholder, int position) {
        boolean z11;
        boolean z12;
        NBSActionInstrumentation.setRowTagForList(viewholder, position);
        int itemViewType = getItemViewType(position);
        if (itemViewType == this.f49230h) {
            C14286t c14286t = (C14286t) viewholder;
            int i11 = this.f49237o;
            if (i11 != 1 && i11 != 3) {
                c14286t.f49276a.setVisibility(0);
            } else {
                c14286t.f49276a.setVisibility(8);
            }
            Group group = this.f49236n;
            if (group != null) {
                GroupAuth groupAuth = group.getGroupAuth();
                if (groupAuth != null) {
                    int topicNeedCheckCount = this.f49236n.getTopicNeedCheckCount();
                    int replyNeedCheckCount = this.f49236n.getReplyNeedCheckCount();
                    if (this.f49236n.getReplyNeedCheck() == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (groupAuth.getShowTopicCheck() == 1 && topicNeedCheckCount > 0 && (groupAuth.getModifyName() == 1 || groupAuth.getAddMem() == 1)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c14286t.f49279d.setText("");
                    if (z11 && z12 && topicNeedCheckCount > 0 && replyNeedCheckCount > 0) {
                        c14286t.f49277b.setVisibility(0);
                        c14286t.f49279d.setText((topicNeedCheckCount + replyNeedCheckCount) + "");
                        c14286t.f49278c.setText(this.f49225c.getString(C8207R.string.topic_comment_review));
                        c14286t.f49277b.setOnClickListener(new ViewOnClickListenerC14276j());
                    } else if (z12 && topicNeedCheckCount > 0) {
                        c14286t.f49277b.setVisibility(0);
                        c14286t.f49278c.setText(this.f49225c.getString(C8207R.string.topic_audit_in));
                        c14286t.f49279d.setText(topicNeedCheckCount + "");
                        c14286t.f49277b.setOnClickListener(new ViewOnClickListenerC14277k());
                    } else if (z11 && replyNeedCheckCount > 0) {
                        c14286t.f49277b.setVisibility(0);
                        c14286t.f49278c.setText(this.f49225c.getString(C8207R.string.comment_review_tab));
                        c14286t.f49279d.setText(replyNeedCheckCount + "");
                        c14286t.f49277b.setOnClickListener(new ViewOnClickListenerC14278l());
                    }
                    if (groupAuth.getShowRecycleBin() == 1) {
                        c14286t.f49280e.setVisibility(0);
                        c14286t.f49281f.setText("" + this.f49236n.getRecycleCount());
                        c14286t.f49280e.setOnClickListener(new ViewOnClickListenerC14279m());
                    } else {
                        c14286t.f49280e.setVisibility(8);
                    }
                    c14286t.f49277b.setOnLongClickListener(new ViewOnLongClickListenerC14280n());
                    c14286t.f49280e.setOnLongClickListener(new ViewOnLongClickListenerC14281o());
                    if (groupAuth.getModifyName() != 1 && groupAuth.getAddMem() != 1) {
                        c14286t.f49282g.setVisibility(8);
                    } else {
                        c14286t.f49282g.setVisibility(0);
                        if (this.f49236n.getCircleLabel() != null && !this.f49236n.getCircleLabel().isEmpty()) {
                            c14286t.f49283h.setText("" + this.f49236n.getCircleLabel().size());
                        } else {
                            c14286t.f49283h.setText("0");
                        }
                        c14286t.f49282g.setOnClickListener(new ViewOnClickListenerC14282p());
                        c14286t.f49282g.setOnLongClickListener(new ViewOnLongClickListenerC14283q());
                        Group group2 = this.f49236n;
                        if (group2 != null && group2.getDeptId() == 10000) {
                            c14286t.f49284i.setText(C8207R.string.pcenter_group_topic_groupsetting_classtag);
                        } else {
                            c14286t.f49284i.setText(C8207R.string.pcenter_group_topic_groupsetting_tag);
                        }
                    }
                } else {
                    c14286t.f49277b.setVisibility(8);
                    c14286t.f49280e.setVisibility(8);
                    c14286t.f49282g.setVisibility(8);
                }
                if (this.f49237o == 0) {
                    c14286t.f49285j.setVisibility(8);
                } else {
                    c14286t.f49285j.setVisibility(0);
                }
                c14286t.f49285j.setOnClickListener(new ViewOnClickListenerC14284r());
                return;
            }
            return;
        }
        if (itemViewType == this.f49228f) {
            C14285s c14285s = (C14285s) viewholder;
            final TopicFolder topicFolder = (TopicFolder) getItem(position);
            c14285s.f49270a.setText(topicFolder.getName());
            if (this.f49238p != null) {
                int i12 = this.f49237o;
                if (i12 == 1) {
                    c14285s.f49272c.setVisibility(8);
                    c14285s.f49271b.setVisibility(8);
                    c14285s.f49274e.setText("" + topicFolder.getCount());
                    c14285s.f49274e.setVisibility(0);
                    C6784m.m24775k(c14285s.f49273d, new View.OnClickListener() { // from class: com.chaoxing.mobile.group.topic.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BatchEditTopicFolderAdapter.m55145n(this.f50185a, topicFolder, view);
                        }
                    });
                    return;
                }
                if (this.f49241s && i12 != 3) {
                    c14285s.f49273d.setOnClickListener(null);
                    c14285s.f49272c.setChecked(false);
                    c14285s.f49272c.setButtonDrawable(C8207R.drawable.checkbox_group_member_gray);
                } else {
                    c14285s.f49272c.setChecked(this.f49238p.mo55133c(topicFolder));
                    c14285s.f49272c.setButtonDrawable(C25727R.drawable.checkbox_group_member);
                    c14285s.f49273d.setOnClickListener(new ViewOnClickListenerC14267a(topicFolder, c14285s));
                }
                c14285s.f49272c.setClickable(false);
                c14285s.f49271b.setVisibility(0);
                c14285s.f49271b.setOnTouchListener(new ViewOnTouchListenerC14268b(c14285s));
                return;
            }
            return;
        }
        if (itemViewType == this.f49229g) {
            C14288v c14288v = (C14288v) viewholder;
            c14288v.f49294H.setVisibility(8);
            c14288v.f49291E.setVisibility(8);
            m55169P(c14288v, (Topic) getItem(position));
            return;
        }
        if (itemViewType == this.f49231i) {
            Object item = getItem(position);
            if (item instanceof ListFooter) {
                ((ListFooter) item).m107024j();
            }
        }
    }
}
