package com.chaoxing.mobile.rss.p248ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssSiteInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26097c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import p1161zl.C41954g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.rss.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C21882a extends BaseAdapter {

    /* renamed from: a */
    public Context f80735a;

    /* renamed from: b */
    public List<RssChannelItemInfo> f80736b;

    /* renamed from: c */
    public int f80737c;

    /* renamed from: d */
    public LayoutInflater f80738d;

    /* renamed from: e */
    public C25836a f80739e;

    /* renamed from: f */
    public C41954g f80740f;

    /* renamed from: g */
    public final String f80741g;

    /* renamed from: h */
    public String f80742h;

    /* renamed from: i */
    public b f80743i;

    /* renamed from: j */
    public boolean f80744j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rss.ui.a$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RssChannelItemInfo f80745a;

        /* renamed from: b */
        public final /* synthetic */ int f80746b;

        public a(final RssChannelItemInfo val$channelItemInfo, final int val$pos) {
            this.f80745a = val$channelItemInfo;
            this.f80746b = val$pos;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View arg0) {
            NBSActionInstrumentation.onClickEventEnter(arg0);
            if (C21882a.this.f80743i != null) {
                C21882a.this.f80743i.mo86528J2(this.f80745a, this.f80746b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.a$b */
    public interface b {
        /* renamed from: J2 */
        void mo86528J2(RssChannelItemInfo channelItemInfo, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.a$c */
    public class c {

        /* renamed from: a */
        public ImageView f80748a;

        /* renamed from: b */
        public ImageView f80749b;

        /* renamed from: c */
        public TextView f80750c;

        /* renamed from: d */
        public TextView f80751d;

        /* renamed from: e */
        public TextView f80752e;

        /* renamed from: f */
        public boolean f80753f = false;

        /* renamed from: g */
        public LinearLayout f80754g;

        /* renamed from: h */
        public TextView f80755h;

        /* renamed from: i */
        public LinearLayout f80756i;

        /* renamed from: j */
        public TextView f80757j;

        public c() {
        }
    }

    public C21882a(Context context, List<RssChannelItemInfo> channelList) {
        this(context, channelList, C8207R.layout.rss_channel_content_item);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        View viewInflate;
        c cVar;
        RssSiteInfo rssSiteInfoM169921i;
        RssChannelItemInfo rssChannelItemInfo = this.f80736b.get(position);
        String alreadyReadedUsers = null;
        if (convertView == null) {
            cVar = new c();
            viewInflate = this.f80738d.inflate(this.f80737c, (ViewGroup) null);
            cVar.f80748a = (ImageView) viewInflate.findViewById(C8207R.id.ivCover);
            cVar.f80749b = (ImageView) viewInflate.findViewById(C8207R.id.ivRssContentImg);
            cVar.f80750c = (TextView) viewInflate.findViewById(C8207R.id.tvRssContentTitle);
            cVar.f80757j = (TextView) viewInflate.findViewById(C8207R.id.tvTag);
            cVar.f80751d = (TextView) viewInflate.findViewById(C8207R.id.tvRssContentAbstract);
            cVar.f80752e = (TextView) viewInflate.findViewById(C8207R.id.tvRssContentTimeAndFrom);
            cVar.f80754g = (LinearLayout) viewInflate.findViewById(C8207R.id.llClassify);
            cVar.f80755h = (TextView) viewInflate.findViewById(C8207R.id.tvClassify);
            cVar.f80756i = (LinearLayout) viewInflate.findViewById(C8207R.id.llcontent);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertView;
            cVar = (c) convertView.getTag();
        }
        cVar.f80750c.setText(rssChannelItemInfo.getTitle());
        if (rssChannelItemInfo.getResourceType() == 11) {
            cVar.f80757j.setText(this.f80735a.getResources().getString(C8207R.string.tag_book));
            cVar.f80757j.getPaint().setFakeBoldText(true);
            cVar.f80749b.setVisibility(8);
            cVar.f80748a.setImageResource(C8207R.drawable.iv_favorite_book);
            cVar.f80748a.setVisibility(8);
            cVar.f80751d.setVisibility(8);
            if (!C6782k.m24737l(rssChannelItemInfo.getAuthor())) {
                cVar.f80752e.setVisibility(0);
                cVar.f80752e.setText(rssChannelItemInfo.getAuthor());
            }
        } else if (rssChannelItemInfo.getResourceType() == 12) {
            cVar.f80757j.setText(this.f80735a.getResources().getString(C8207R.string.tag_jour));
            cVar.f80749b.setVisibility(8);
            cVar.f80748a.setImageResource(C8207R.drawable.iv_favorite_jour);
            cVar.f80748a.setVisibility(8);
            cVar.f80751d.setVisibility(8);
            cVar.f80752e.setText(rssChannelItemInfo.getAuthor());
            cVar.f80752e.setVisibility(0);
        } else if (rssChannelItemInfo.getResourceType() == 13) {
            C6782k.m24737l(rssChannelItemInfo.getSource());
            cVar.f80757j.setText(this.f80735a.getResources().getString(C8207R.string.tag_np));
            cVar.f80749b.setVisibility(8);
            cVar.f80748a.setImageResource(C8207R.drawable.iv_favorite_np);
            cVar.f80748a.setVisibility(8);
            cVar.f80751d.setVisibility(8);
            cVar.f80752e.setText(rssChannelItemInfo.getPubDate());
            cVar.f80752e.setVisibility(0);
        } else if (rssChannelItemInfo.getResourceType() == 101) {
            cVar.f80757j.setText(this.f80735a.getResources().getString(C8207R.string.tag_hdgg));
            cVar.f80749b.setVisibility(8);
            cVar.f80748a.setVisibility(8);
            cVar.f80751d.setVisibility(8);
            cVar.f80752e.setText(rssChannelItemInfo.getAuthor());
            cVar.f80752e.setVisibility(8);
        } else if (rssChannelItemInfo.getResourceType() == 102) {
            cVar.f80757j.setText(this.f80735a.getResources().getString(C8207R.string.tag_xljz));
            cVar.f80749b.setVisibility(8);
            cVar.f80748a.setVisibility(8);
            cVar.f80751d.setVisibility(8);
            cVar.f80752e.setText(rssChannelItemInfo.getAuthor());
            cVar.f80752e.setVisibility(8);
        } else {
            if (this.f80744j) {
                String source = rssChannelItemInfo.getSource();
                if (rssChannelItemInfo.getResourceType() == 2) {
                    if (C6782k.m24737l(source)) {
                        source = "报纸";
                    }
                } else if (C6782k.m24737l(source)) {
                    source = "Rss";
                }
                cVar.f80757j.setText(String.format(this.f80735a.getResources().getString(C8207R.string.tag_rss), source));
            }
            if (C6782k.m24737l(rssChannelItemInfo.getReVersion())) {
                cVar.f80754g.setVisibility(8);
            } else {
                cVar.f80755h.setText(rssChannelItemInfo.getReVersion());
                cVar.f80754g.setVisibility(0);
            }
            cVar.f80748a.setVisibility(8);
            Bitmap bitmapM105612q = this.f80739e.m105612q(C3030c.m4696e(rssChannelItemInfo.getId()));
            if (bitmapM105612q != null) {
                int dimensionPixelSize = this.f80735a.getResources().getDimensionPixelSize(C8207R.dimen.adCover_height);
                int dimensionPixelSize2 = this.f80735a.getResources().getDimensionPixelSize(C8207R.dimen.adCover_width);
                int width = bitmapM105612q.getWidth();
                int height = bitmapM105612q.getHeight();
                if (width > dimensionPixelSize2 || height > dimensionPixelSize) {
                    if (width > dimensionPixelSize2 && height <= dimensionPixelSize) {
                        bitmapM105612q = C26097c.m106594t(bitmapM105612q, dimensionPixelSize2);
                    } else if (height <= dimensionPixelSize || width > dimensionPixelSize2) {
                        double d11 = (width / height) * dimensionPixelSize;
                        double d12 = dimensionPixelSize2;
                        if (d11 > d12) {
                            d11 = d12;
                        }
                        bitmapM105612q = C26097c.m106594t(bitmapM105612q, (int) d11);
                    } else {
                        bitmapM105612q = C26097c.m106592r(bitmapM105612q, dimensionPixelSize);
                    }
                }
                cVar.f80749b.setImageBitmap(bitmapM105612q);
                cVar.f80749b.setVisibility(0);
            } else {
                cVar.f80749b.setVisibility(8);
            }
            String description = rssChannelItemInfo.getDescription();
            if (description != null && !description.equals("")) {
                Html.fromHtml(description);
            }
            String pubDate = rssChannelItemInfo.getPubDate();
            if (pubDate != null && !pubDate.equals("")) {
                cVar.f80752e.setText(pubDate);
                cVar.f80752e.setVisibility(0);
            }
        }
        C41954g c41954g = this.f80740f;
        if (c41954g != null && (rssSiteInfoM169921i = c41954g.m169921i(rssChannelItemInfo.getId())) != null) {
            alreadyReadedUsers = rssSiteInfoM169921i.getAlreadyReadedUsers();
        }
        if (alreadyReadedUsers == null || !alreadyReadedUsers.contains(AccountManager.m97946E().m97969F().getUid())) {
            cVar.f80750c.setTextColor(-16777216);
        } else {
            cVar.f80750c.setTextColor(-7829368);
        }
        cVar.f80756i.setOnClickListener(new a(rssChannelItemInfo, position));
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        return true;
    }

    public C21882a(Context context, List<RssChannelItemInfo> channelList, int layoutId) {
        this.f80739e = C25836a.m105597h();
        this.f80741g = C21882a.class.getSimpleName();
        this.f80735a = context;
        this.f80736b = channelList;
        this.f80737c = layoutId;
        this.f80738d = LayoutInflater.from(context);
    }

    /* renamed from: b */
    public void m86586b(RssChannelItemInfo channelInfo) {
        this.f80736b.add(channelInfo);
        notifyDataSetChanged();
    }

    /* renamed from: c */
    public void m86587c(List<RssChannelItemInfo> channelInfoList) {
        this.f80736b.addAll(channelInfoList);
        notifyDataSetChanged();
    }

    /* renamed from: d */
    public void m86588d() {
        this.f80736b.clear();
        notifyDataSetChanged();
    }

    /* renamed from: f */
    public void m86590f(String channel) {
        this.f80742h = channel;
    }

    /* renamed from: g */
    public void m86591g(boolean isFromFavorite) {
        this.f80744j = isFromFavorite;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f80736b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f80736b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    /* renamed from: h */
    public void m86592h(b onRssItemClickListener) {
        this.f80743i = onRssItemClickListener;
    }

    /* renamed from: i */
    public void m86593i(C41954g siteDao) {
        this.f80740f = siteDao;
    }

    /* renamed from: e */
    public final String m86589e(String dateStr, DateFormat df2) throws ParseException {
        try {
            Date date = df2.parse(dateStr);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            long jCurrentTimeMillis = System.currentTimeMillis() - calendar.getTimeInMillis();
            if (jCurrentTimeMillis > 86400000) {
                return "" + (jCurrentTimeMillis / 86400000) + "天前";
            }
            if (jCurrentTimeMillis > 3600000) {
                return "" + (jCurrentTimeMillis / 3600000) + "小时前";
            }
            if (jCurrentTimeMillis > 60000) {
                return "" + (jCurrentTimeMillis / 60000) + "分钟前";
            }
            return "刚刚";
        } catch (ParseException unused) {
            return null;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }

    /* renamed from: j */
    public final String m86594j(RssChannelItemInfo channelItemInfo) {
        SimpleDateFormat simpleDateFormat;
        if (channelItemInfo.getResourceType() == 2) {
            simpleDateFormat = new SimpleDateFormat("yyy.MM.dd");
        } else {
            simpleDateFormat = new SimpleDateFormat("yyy-MM-dd HH:mm");
        }
        return m86589e(channelItemInfo.getPubDate(), simpleDateFormat);
    }
}
