package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.notify.bean.ExternalReadDetailsInfo;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.ui.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19613i extends BaseAdapter {

    /* renamed from: a */
    public List<ExternalReadDetailsInfo> f71917a;

    /* renamed from: b */
    public Context f71918b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.i$a */
    public static class a {

        /* renamed from: a */
        public TextView f71919a;

        /* renamed from: b */
        public TextView f71920b;

        /* renamed from: c */
        public TextView f71921c;

        public a(View convertView) {
            this.f71919a = (TextView) convertView.findViewById(C8207R.id.tv_coordinate);
            this.f71920b = (TextView) convertView.findViewById(C8207R.id.tv_address);
            this.f71921c = (TextView) convertView.findViewById(C8207R.id.tv_time);
        }
    }

    /* renamed from: a */
    public void m77393a(List<ExternalReadDetailsInfo> pList) {
        this.f71917a = pList;
    }

    /* renamed from: b */
    public String m77394b(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<ExternalReadDetailsInfo> list = this.f71917a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int pI) {
        List<ExternalReadDetailsInfo> list = this.f71917a;
        if (list == null) {
            return null;
        }
        return list.get(pI);
    }

    @Override // android.widget.Adapter
    public long getItemId(int pI) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int pI, View convertView, ViewGroup pViewGroup) {
        a aVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f71918b).inflate(C8207R.layout.item_externalread, (ViewGroup) null);
            aVar = new a(convertView);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        ExternalReadDetailsInfo externalReadDetailsInfo = (ExternalReadDetailsInfo) getItem(pI);
        aVar.f71919a.setText(externalReadDetailsInfo.getIp() + "");
        aVar.f71920b.setText(externalReadDetailsInfo.getIpLocation());
        aVar.f71921c.setText(m77394b(externalReadDetailsInfo.getInsertTime()));
        return convertView;
    }

    public C19613i(Context context) {
        this.f71918b = context;
    }
}
