package com.chaoxing.mobile.contentcenter.newspaper.p221ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.contentcenter.p222ui.C11485b;
import com.chaoxing.mobile.resource.C21080a;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.mobile.rss.NPAreaInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26112r;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p1126yl.C41647c;
import p1161zl.C41950c;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11459b extends BaseExpandableListAdapter {

    /* renamed from: a */
    public Context f39161a;

    /* renamed from: b */
    public ArrayList<NPAreaInfo> f39162b;

    /* renamed from: c */
    public Map<Integer, List<RssChannelInfo>> f39163c;

    /* renamed from: e */
    public boolean f39165e;

    /* renamed from: g */
    public C41951d f39167g;

    /* renamed from: h */
    public C11485b.e f39168h;

    /* renamed from: i */
    public LayoutInflater f39169i;

    /* renamed from: d */
    public List<RssChannelInfo> f39164d = new ArrayList();

    /* renamed from: f */
    public C25836a f39166f = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.b$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f39170a;

        /* renamed from: b */
        public final /* synthetic */ ImageButton f39171b;

        /* renamed from: c */
        public final /* synthetic */ RssChannelInfo f39172c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.b$a$a, reason: collision with other inner class name */
        public class C42085a implements DialogC21578r.h {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.b$a$a$a, reason: collision with other inner class name */
            public class C42086a extends C26058b {

                /* renamed from: a */
                public final /* synthetic */ long f39175a;

                public C42086a(final long val$folderId) {
                    this.f39175a = val$folderId;
                }

                @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
                public void onPostExecute(Object obj) {
                    a.this.f39172c.setAddState(2);
                    a.this.f39170a.setText(C8207R.string.added);
                    C41950c.m169864r(C11459b.this.f39161a, System.currentTimeMillis());
                    if (C11459b.this.m44008f() != null) {
                        C11459b.this.m44008f().mo43947B0(a.this.f39172c, this.f39175a);
                    }
                }
            }

            public C42085a() {
            }

            @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
            /* renamed from: a */
            public void mo44002a(final long folderId, Resource folder) {
                a.this.f39170a.setVisibility(0);
                a.this.f39171b.setVisibility(8);
                a.this.f39170a.setText(C8207R.string.adding);
                a.this.f39172c.setAddState(1);
                C41647c c41647c = new C41647c(C11459b.this.f39161a, C11459b.this.m44006d());
                c41647c.mo890t(new C42086a(folderId));
                c41647c.m106456f(a.this.f39172c);
                C26112r.m106749c(C11459b.this.f39161a);
            }
        }

        public a(final TextView val$tvAddedTmp, final ImageButton val$ibtnAddTmp, final RssChannelInfo val$channelInfo) {
            this.f39170a = val$tvAddedTmp;
            this.f39171b = val$ibtnAddTmp;
            this.f39172c = val$channelInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C21080a c21080a = new C21080a(C11459b.this.f39161a);
            c21080a.m83132d(new C42085a());
            c21080a.m83140l();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.b$b */
    public class b {

        /* renamed from: a */
        public LinearLayout f39177a;

        /* renamed from: b */
        public TextView f39178b;

        /* renamed from: c */
        public ImageView f39179c;

        public b() {
        }

        public /* synthetic */ b(C11459b c11459b, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.b$c */
    public class c {

        /* renamed from: a */
        public ImageView f39181a;

        /* renamed from: b */
        public TextView f39182b;

        /* renamed from: c */
        public ImageButton f39183c;

        /* renamed from: d */
        public TextView f39184d;

        /* renamed from: e */
        public LinearLayout f39185e;

        public c() {
        }

        public /* synthetic */ c(C11459b c11459b, a aVar) {
            this();
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return false;
    }

    @SuppressLint({"ResourceAsColor"})
    /* renamed from: b */
    public final void m44004b(View convertView) {
        View imageView = new ImageView(this.f39161a);
        imageView.setBackgroundColor(C8207R.color.divider_line);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, 1);
        layoutParams.addRule(12);
        imageView.setLayoutParams(layoutParams);
        ((RelativeLayout) convertView.findViewById(C8207R.id.channelLayout)).addView(imageView);
    }

    /* renamed from: c */
    public final int m44005c(int groupPosition) {
        return this.f39162b.get(groupPosition).getAreaId();
    }

    /* renamed from: d */
    public C41951d m44006d() {
        return this.f39167g;
    }

    /* renamed from: e */
    public b m44007e() {
        b bVar = new b(this, null);
        LinearLayout linearLayout = (LinearLayout) this.f39169i.inflate(C8207R.layout.np_area_item, (ViewGroup) null);
        bVar.f39177a = linearLayout;
        bVar.f39178b = (TextView) linearLayout.findViewById(C8207R.id.tvNPareaName);
        bVar.f39179c = (ImageView) bVar.f39177a.findViewById(C8207R.id.ivnext);
        bVar.f39177a.setTag(bVar);
        return bVar;
    }

    /* renamed from: f */
    public C11485b.e m44008f() {
        return this.f39168h;
    }

    /* renamed from: g */
    public boolean m44009g() {
        return this.f39165e;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int groupPosition, int childPosition) {
        return this.f39163c.get(Integer.valueOf(m44005c(groupPosition))).get(childPosition);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int groupPosition, int childPosition) {
        return Long.valueOf(this.f39163c.get(Integer.valueOf(m44005c(groupPosition))).get(childPosition).getUuid()).longValue();
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null || m44009g()) {
            cVar = new c(this, null);
            convertView = ((Activity) this.f39161a).getLayoutInflater().inflate(C8207R.layout.rss_channel_list_item, (ViewGroup) null);
            m44004b(convertView);
            cVar.f39181a = (ImageView) convertView.findViewById(C8207R.id.ivRssChannelLogo);
            cVar.f39182b = (TextView) convertView.findViewById(C8207R.id.tvRssChannelName);
            cVar.f39183c = (ImageButton) convertView.findViewById(C8207R.id.ibtnRssChannelAdd);
            cVar.f39184d = (TextView) convertView.findViewById(C8207R.id.tvRssChannelAdded);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        RssChannelInfo rssChannelInfo = this.f39163c.get(Integer.valueOf(m44005c(groupPosition))).get(childPosition);
        Bitmap bitmapM105612q = this.f39166f.m105612q(C3030c.m4697f(rssChannelInfo.getImgUrl()));
        if (bitmapM105612q == null) {
            bitmapM105612q = NBSBitmapFactoryInstrumentation.decodeResource(this.f39161a.getResources(), C8207R.drawable.channel_newspaper);
        }
        cVar.f39181a.setImageBitmap(bitmapM105612q);
        cVar.f39182b.setText(rssChannelInfo.getChannel());
        if (rssChannelInfo.getAddState() == 2) {
            cVar.f39184d.setVisibility(0);
            cVar.f39183c.setVisibility(8);
            cVar.f39184d.setText(C8207R.string.added);
        } else if (rssChannelInfo.getAddState() == 1) {
            cVar.f39184d.setVisibility(0);
            cVar.f39183c.setVisibility(8);
            cVar.f39184d.setText(C8207R.string.adding);
        } else {
            cVar.f39184d.setVisibility(8);
            cVar.f39183c.setVisibility(0);
        }
        TextView textView = cVar.f39184d;
        ImageButton imageButton = cVar.f39183c;
        imageButton.setOnClickListener(new a(textView, imageButton, rssChannelInfo));
        return convertView;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int groupPosition) {
        return this.f39163c.get(Integer.valueOf(m44005c(groupPosition))) != null ? this.f39163c.get(Integer.valueOf(m44005c(groupPosition))) : this.f39164d;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f39162b.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        b bVarM44007e = convertView == null ? m44007e() : (b) convertView.getTag();
        bVarM44007e.f39178b.setText(this.f39162b.get(groupPosition).getAreaName());
        if (isExpanded) {
            this.f39163c.get(Integer.valueOf(m44005c(groupPosition)));
        } else {
            bVarM44007e.f39178b.setBackgroundResource(0);
        }
        return bVarM44007e.f39177a;
    }

    /* renamed from: h */
    public void m44010h(boolean isAdded) {
        this.f39165e = isAdded;
    }

    /* renamed from: i */
    public void m44011i(C41951d collectionsDao) {
        this.f39167g = collectionsDao;
    }

    /* renamed from: j */
    public void m44012j(C11485b.e onAddSubscriptionListener) {
        this.f39168h = onAddSubscriptionListener;
    }

    public C11459b(Context context, ArrayList<NPAreaInfo> areaList, Map<Integer, List<RssChannelInfo>> npChannelList) {
        this.f39161a = context;
        this.f39162b = areaList;
        this.f39163c = npChannelList;
        this.f39169i = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int groupPosition) {
        return ((List) getGroup(groupPosition)).size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int groupPosition) {
        return m44005c(groupPosition);
    }
}
