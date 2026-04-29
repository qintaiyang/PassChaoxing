package com.chaoxing.video.download;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.iflytek.cloud.SpeechConstant;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.download.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24889b extends BaseAdapter {

    /* renamed from: a */
    public Context f94605a;

    /* renamed from: b */
    public List<Map<String, Object>> f94606b;

    /* renamed from: c */
    public LayoutInflater f94607c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.download.b$a */
    public final class a {

        /* renamed from: a */
        public TextView f94608a;

        /* renamed from: b */
        public ProgressBar f94609b;

        /* renamed from: c */
        public TextView f94610c;

        /* renamed from: d */
        public TextView f94611d;

        /* renamed from: e */
        public TextView f94612e;

        /* renamed from: f */
        public TextView f94613f;

        public a() {
        }
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f94606b.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        a aVar;
        double d11;
        if (convertView == null) {
            aVar = new a();
            viewInflate = this.f94607c.inflate(C25727R.layout.file_download_item, (ViewGroup) null);
            aVar.f94608a = (TextView) viewInflate.findViewById(C25727R.id.tv_download_item_video_name);
            aVar.f94609b = (ProgressBar) viewInflate.findViewById(C25727R.id.pb_download_item_progress);
            aVar.f94610c = (TextView) viewInflate.findViewById(C25727R.id.tv_download_item_progress);
            aVar.f94611d = (TextView) viewInflate.findViewById(C25727R.id.tv_download_item_status);
            aVar.f94612e = (TextView) viewInflate.findViewById(C25727R.id.tv_download_item_file_size);
            aVar.f94613f = (TextView) viewInflate.findViewById(C25727R.id.tv_download_item_speed);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        int iIntValue = ((Integer) this.f94606b.get(position).get("progress")).intValue();
        int iIntValue2 = ((Integer) this.f94606b.get(position).get("fileSize")).intValue();
        if (iIntValue2 != 0) {
            d11 = (iIntValue / iIntValue2) * 100.0d;
            aVar.f94610c.setText(String.format("%.2f%%", Double.valueOf(d11)));
        } else {
            aVar.f94610c.setText("0.00%");
            d11 = 0.0d;
        }
        aVar.f94609b.setProgress((int) (d11 * 100.0d));
        aVar.f94608a.setText((String) this.f94606b.get(position).get("videoName"));
        aVar.f94612e.setText(String.format("%.2fMB", Double.valueOf((iIntValue2 / 1024.0d) / 1024.0d)));
        int iIntValue3 = ((Integer) this.f94606b.get(position).get("status")).intValue();
        if (iIntValue3 == 0) {
            aVar.f94611d.setText("完成");
        } else if (iIntValue3 == 1) {
            aVar.f94611d.setText("下载中");
        } else if (iIntValue3 == 2) {
            aVar.f94611d.setText("暂停");
        } else if (iIntValue3 == 3) {
            aVar.f94611d.setText("出错");
        } else if (iIntValue3 == 4) {
            aVar.f94611d.setText("等待");
        }
        aVar.f94613f.setText((String) this.f94606b.get(position).get(SpeechConstant.SPEED));
        return viewInflate;
    }

    public C24889b(Context context, List<Map<String, Object>> listItems) {
        this.f94605a = context;
        this.f94607c = LayoutInflater.from(context);
        this.f94606b = listItems;
    }
}
