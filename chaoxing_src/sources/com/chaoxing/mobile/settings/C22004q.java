package com.chaoxing.mobile.settings;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.settings.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C22004q extends BaseAdapter {

    /* renamed from: a */
    public Context f81247a;

    /* renamed from: b */
    public List<RssCollectionsInfo> f81248b;

    /* renamed from: c */
    public Map<String, RssCollectionsInfo> f81249c;

    /* renamed from: d */
    public Map<String, RssCollectionsInfo> f81250d;

    /* renamed from: e */
    public LayoutInflater f81251e;

    /* renamed from: f */
    public C41951d f81252f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.q$a */
    public class a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ int f81253a;

        public a(final int val$position) {
            this.f81253a = val$position;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                C22004q.this.m87798e(1, this.f81253a);
            } else {
                C22004q.this.m87798e(0, this.f81253a);
            }
        }
    }

    public C22004q(Context context) {
        this(context, null);
    }

    public C22004q(Context context, List<RssCollectionsInfo> listNames) {
        this.f81247a = context;
        this.f81248b = listNames;
        this.f81251e = LayoutInflater.from(context);
    }

    /* renamed from: b */
    public Map<String, RssCollectionsInfo> m87795b() {
        return this.f81249c;
    }

    /* renamed from: c */
    public Map<String, RssCollectionsInfo> m87796c() {
        return this.f81250d;
    }

    /* renamed from: d */
    public void m87797d(List<RssCollectionsInfo> listNames) {
        this.f81248b = listNames;
        this.f81249c = new HashMap();
        this.f81250d = new HashMap();
        notifyDataSetChanged();
    }

    /* renamed from: e */
    public final void m87798e(int offline, int position) {
        RssCollectionsInfo rssCollectionsInfo = this.f81248b.get(position);
        rssCollectionsInfo.setReadOffline(offline);
        if (offline == 1) {
            this.f81249c.put(rssCollectionsInfo.getSiteId(), rssCollectionsInfo);
            this.f81250d.remove(rssCollectionsInfo.getSiteId());
        } else {
            this.f81249c.remove(rssCollectionsInfo.getSiteId());
            this.f81250d.put(rssCollectionsInfo.getSiteId(), rssCollectionsInfo);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<RssCollectionsInfo> list = this.f81248b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f81248b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        C21992e0 c21992e0;
        RssCollectionsInfo rssCollectionsInfo = this.f81248b.get(position);
        if (convertView == null) {
            convertView = this.f81251e.inflate(C8207R.layout.download_setting_list_item, (ViewGroup) null);
            c21992e0 = new C21992e0();
            c21992e0.f81228a = (TextView) convertView.findViewById(C8207R.id.tv_downsetting_selectedName);
            c21992e0.f81229b = (CheckBox) convertView.findViewById(C8207R.id.cb_downSetting_selectedName);
            convertView.setTag(c21992e0);
        } else {
            c21992e0 = (C21992e0) convertView.getTag();
        }
        c21992e0.f81228a.setText(rssCollectionsInfo.getSiteName());
        c21992e0.f81229b.setOnCheckedChangeListener(new a(position));
        if (rssCollectionsInfo.getReadOffline() == 1) {
            c21992e0.f81229b.setChecked(true);
            return convertView;
        }
        c21992e0.f81229b.setChecked(false);
        return convertView;
    }
}
