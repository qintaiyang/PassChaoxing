package com.chaoxing.mobile.group;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.TopicFolderListItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicFolderListView extends RelativeLayout {

    /* renamed from: g */
    public static ArrayList<TopicFolderListItem> f46757g = new ArrayList<>();

    /* renamed from: a */
    public Context f46758a;

    /* renamed from: b */
    public LayoutInflater f46759b;

    /* renamed from: c */
    public LinearLayout f46760c;

    /* renamed from: d */
    public InterfaceC13629d f46761d;

    /* renamed from: e */
    public View f46762e;

    /* renamed from: f */
    public TopicFolderListItem f46763f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.TopicFolderListView$a */
    public class ViewOnClickListenerC13626a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f46764a;

        public ViewOnClickListenerC13626a(final TopicFolder val$item) {
            this.f46764a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicFolderListView.this.f46761d.m52444b(this.f46764a, TopicFolderListView.this.f46763f);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.TopicFolderListView$b */
    public class ViewOnClickListenerC13627b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f46766a;

        public ViewOnClickListenerC13627b(final TopicFolder val$item) {
            this.f46766a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicFolderListView.this.f46761d.m52445c(this.f46766a, TopicFolderListView.this.f46763f);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.TopicFolderListView$c */
    public class ViewOnClickListenerC13628c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f46768a;

        public ViewOnClickListenerC13628c(final TopicFolder val$item) {
            this.f46768a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicFolderListView.this.f46761d.m52443a(this.f46768a, TopicFolderListView.this.f46763f);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicFolderListView$d */
    public interface InterfaceC13629d {
        /* renamed from: a */
        void m52443a(TopicFolder folder, TopicFolderListItem item);

        /* renamed from: b */
        void m52444b(TopicFolder folder, TopicFolderListItem item);

        /* renamed from: c */
        void m52445c(TopicFolder folder, TopicFolderListItem item);
    }

    public TopicFolderListView(Context context) {
        this(context, null);
    }

    public TopicFolderListView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public final void m52440c() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f46758a);
        this.f46759b = layoutInflaterFrom;
        this.f46762e = layoutInflaterFrom.inflate(C8207R.layout.layout_topic_folderlist, (ViewGroup) null);
        addView(this.f46762e, new RelativeLayout.LayoutParams(-1, 0));
        this.f46760c = (LinearLayout) this.f46762e.findViewById(C8207R.id.llTopicList);
        m52441d();
    }

    /* renamed from: e */
    public void m52442e(List<TopicFolder> list, GroupAuth mGroupAuth) {
        this.f46760c.removeAllViews();
        if (list == null || list.isEmpty()) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f46762e.getLayoutParams();
            layoutParams.height = 0;
            this.f46762e.setLayoutParams(layoutParams);
            return;
        }
        if (mGroupAuth == null) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            TopicFolder topicFolder = list.get(i11);
            TopicFolderListItem topicFolderListItem = (TopicFolderListItem) this.f46759b.inflate(C8207R.layout.item_topiclist_folder, (ViewGroup) null);
            this.f46763f = topicFolderListItem;
            View viewFindViewById = topicFolderListItem.findViewById(C8207R.id.line);
            if (i11 == 0) {
                viewFindViewById.setVisibility(8);
            } else {
                viewFindViewById.setVisibility(0);
            }
            TextView textView = (TextView) this.f46763f.findViewById(C8207R.id.tv_name);
            TextView textView2 = (TextView) this.f46763f.findViewById(C8207R.id.tv_topicfolder_delete);
            TextView textView3 = (TextView) this.f46763f.findViewById(C8207R.id.tv_topicfolder_updata);
            textView2.setVisibility(8);
            textView3.setVisibility(8);
            ImageView imageView = (ImageView) this.f46763f.findViewById(C8207R.id.ivRedTag);
            imageView.setVisibility(8);
            if (topicFolder.getUnReadCount() > 0) {
                imageView.setVisibility(0);
            }
            View viewFindViewById2 = this.f46763f.findViewById(C8207R.id.mainview);
            textView.setText(topicFolder.getName());
            if (mGroupAuth.getModifyTopicFolder() == 1 || mGroupAuth.getDelTopicFolder() == 1) {
                if (mGroupAuth.getModifyTopicFolder() == 1) {
                    textView3.setVisibility(0);
                }
                if (mGroupAuth.getDelTopicFolder() == 1) {
                    textView2.setVisibility(0);
                }
                this.f46763f.setCanSlide(true);
            } else {
                this.f46763f.setCanSlide(false);
            }
            viewFindViewById2.setOnClickListener(new ViewOnClickListenerC13626a(topicFolder));
            textView2.setOnClickListener(new ViewOnClickListenerC13627b(topicFolder));
            textView3.setOnClickListener(new ViewOnClickListenerC13628c(topicFolder));
            this.f46760c.addView(this.f46763f);
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f46762e.getLayoutParams();
        layoutParams2.height = -2;
        this.f46762e.setLayoutParams(layoutParams2);
    }

    public void setItemCanSlide(boolean flag) {
        this.f46763f.setCanSlide(flag);
    }

    public void setOnTopicFolderListener(InterfaceC13629d onTopicFolderListener) {
        this.f46761d = onTopicFolderListener;
    }

    public TopicFolderListView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f46758a = context;
        m52440c();
    }

    /* renamed from: d */
    public final void m52441d() {
    }
}
