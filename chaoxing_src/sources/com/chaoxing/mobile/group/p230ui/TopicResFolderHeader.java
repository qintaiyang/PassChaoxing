package com.chaoxing.mobile.group.p230ui;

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
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.Resource;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicResFolderHeader extends LinearLayout {

    /* renamed from: i */
    public static ArrayList<TopicFolderListItem> f54861i = new ArrayList<>();

    /* renamed from: a */
    public Context f54862a;

    /* renamed from: b */
    public LinearLayout f54863b;

    /* renamed from: c */
    public LinearLayout f54864c;

    /* renamed from: d */
    public TopicFolderListItem f54865d;

    /* renamed from: e */
    public View f54866e;

    /* renamed from: f */
    public RelativeLayout f54867f;

    /* renamed from: g */
    public LayoutInflater f54868g;

    /* renamed from: h */
    public InterfaceC15621d f54869h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicResFolderHeader$a */
    public class ViewOnClickListenerC15618a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f54870a;

        public ViewOnClickListenerC15618a(final Resource val$item) {
            this.f54870a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicResFolderHeader.this.f54869h.m60521c(this.f54870a, TopicResFolderHeader.this.f54865d);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicResFolderHeader$b */
    public class ViewOnClickListenerC15619b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f54872a;

        public ViewOnClickListenerC15619b(final Resource val$item) {
            this.f54872a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicResFolderHeader.this.f54869h.m60519a(this.f54872a, TopicResFolderHeader.this.f54865d);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicResFolderHeader$c */
    public class ViewOnClickListenerC15620c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f54874a;

        public ViewOnClickListenerC15620c(final Resource val$item) {
            this.f54874a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicResFolderHeader.this.f54869h.m60520b(this.f54874a, TopicResFolderHeader.this.f54865d);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicResFolderHeader$d */
    public interface InterfaceC15621d {
        /* renamed from: a */
        void m60519a(Resource folder, TopicFolderListItem item);

        /* renamed from: b */
        void m60520b(Resource folder, TopicFolderListItem item);

        /* renamed from: c */
        void m60521c(Resource folder, TopicFolderListItem item);
    }

    public TopicResFolderHeader(Context context) {
        super(context);
        m60517c(context);
    }

    /* renamed from: c */
    public final void m60517c(Context context) {
        this.f54862a = context;
        setOrientation(1);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f54862a);
        this.f54868g = layoutInflaterFrom;
        LinearLayout linearLayout = (LinearLayout) layoutInflaterFrom.inflate(C8207R.layout.header_group_res_folder, (ViewGroup) null);
        this.f54863b = linearLayout;
        this.f54864c = (LinearLayout) linearLayout.findViewById(C8207R.id.ll_items);
        addView(this.f54863b, new LinearLayout.LayoutParams(-1, 0));
    }

    /* renamed from: d */
    public void m60518d(List<Resource> list, GroupAuth mGroupAuth) {
        this.f54864c.removeAllViews();
        if (list == null || list.isEmpty()) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f54863b.getLayoutParams();
            layoutParams.height = 0;
            this.f54863b.setLayoutParams(layoutParams);
            return;
        }
        if (mGroupAuth == null) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            Resource resource = list.get(i11);
            TopicFolderListItem topicFolderListItem = (TopicFolderListItem) this.f54868g.inflate(C8207R.layout.item_topiclist_folder, (ViewGroup) null);
            this.f54865d = topicFolderListItem;
            View viewFindViewById = topicFolderListItem.findViewById(C8207R.id.line);
            if (i11 == 0) {
                viewFindViewById.setVisibility(8);
            } else {
                viewFindViewById.setVisibility(0);
            }
            TextView textView = (TextView) this.f54865d.findViewById(C8207R.id.tv_name);
            ((ImageView) this.f54865d.findViewById(C8207R.id.ivFolder)).setImageResource(C8207R.drawable.group_res_collection);
            TextView textView2 = (TextView) this.f54865d.findViewById(C8207R.id.tv_topicfolder_delete);
            TextView textView3 = (TextView) this.f54865d.findViewById(C8207R.id.tv_topicfolder_updata);
            textView2.setVisibility(8);
            textView3.setVisibility(8);
            ((ImageView) this.f54865d.findViewById(C8207R.id.ivRedTag)).setVisibility(8);
            View viewFindViewById2 = this.f54865d.findViewById(C8207R.id.mainview);
            textView.setText(C21081a0.m83141a(resource).getFolderName());
            if (mGroupAuth.getModifyDataFolder() == 1 || mGroupAuth.getDelDataFolder() == 1) {
                if (mGroupAuth.getModifyDataFolder() == 1) {
                    textView3.setVisibility(0);
                }
                if (mGroupAuth.getDelDataFolder() == 1) {
                    textView2.setVisibility(0);
                }
                this.f54865d.setCanSlide(true);
            } else {
                this.f54865d.setCanSlide(false);
            }
            viewFindViewById2.setOnClickListener(new ViewOnClickListenerC15618a(resource));
            textView2.setOnClickListener(new ViewOnClickListenerC15619b(resource));
            textView3.setOnClickListener(new ViewOnClickListenerC15620c(resource));
            this.f54864c.addView(this.f54865d);
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f54863b.getLayoutParams();
        layoutParams2.height = -2;
        this.f54863b.setLayoutParams(layoutParams2);
    }

    public void setOnTopicResFolderListener(InterfaceC15621d onTopicResFolderListener) {
        this.f54869h = onTopicResFolderListener;
    }

    public TopicResFolderHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        m60517c(context);
    }
}
