package com.chaoxing.mobile.settings;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssDownloadCollectionsInfo;
import io.noties.markwon.image.C34306j;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.settings.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C22003p extends BaseAdapter {

    /* renamed from: a */
    public List<RssDownloadCollectionsInfo> f81242a;

    /* renamed from: b */
    public LayoutInflater f81243b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.p$a */
    public static class a {

        /* renamed from: a */
        public TextView f81244a;

        /* renamed from: b */
        public TextView f81245b;

        /* renamed from: c */
        public ImageView f81246c;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<RssDownloadCollectionsInfo> list = this.f81242a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f81242a.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        a aVar;
        RssDownloadCollectionsInfo rssDownloadCollectionsInfo = this.f81242a.get(position);
        if (convertView == null) {
            aVar = new a();
            viewInflate = this.f81243b.inflate(C8207R.layout.download_list_item, (ViewGroup) null);
            aVar.f81244a = (TextView) viewInflate.findViewById(C8207R.id.tv_downloadName);
            aVar.f81245b = (TextView) viewInflate.findViewById(C8207R.id.tv_downloadLable);
            aVar.f81246c = (ImageView) viewInflate.findViewById(C8207R.id.iv_downloadState);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        aVar.f81244a.setText(rssDownloadCollectionsInfo.getSiteName());
        if (rssDownloadCollectionsInfo.getPercent() == -1) {
            aVar.f81246c.setBackgroundResource(C8207R.drawable.rss_offline_downloading_waiting);
            aVar.f81245b.setVisibility(8);
            return viewInflate;
        }
        if (rssDownloadCollectionsInfo.getPercent() == -2) {
            aVar.f81246c.setBackgroundResource(C8207R.drawable.rss_offline_downloading_error);
            aVar.f81245b.setVisibility(8);
            aVar.f81245b.setText("下载失败");
            return viewInflate;
        }
        if (rssDownloadCollectionsInfo.getPercent() == -3) {
            aVar.f81245b.setText("取消下载");
            return viewInflate;
        }
        if (rssDownloadCollectionsInfo.getPercent() < 0 || rssDownloadCollectionsInfo.getPercent() >= 100) {
            if (rssDownloadCollectionsInfo.getPercent() == 100) {
                aVar.f81245b.setVisibility(8);
                aVar.f81246c.setBackgroundResource(C8207R.drawable.channel_btn_unadd);
            }
            return viewInflate;
        }
        aVar.f81246c.setBackgroundResource(C8207R.drawable.rss_offline_downloading);
        aVar.f81245b.setText(rssDownloadCollectionsInfo.getPercent() + C34306j.f129810a);
        aVar.f81245b.setVisibility(0);
        return viewInflate;
    }

    public C22003p(Context context, List<RssDownloadCollectionsInfo> downCollectionsList) {
        this.f81243b = LayoutInflater.from(context);
        this.f81242a = downCollectionsList;
    }
}
