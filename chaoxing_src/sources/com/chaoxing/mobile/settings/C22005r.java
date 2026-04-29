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
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.settings.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C22005r extends BaseAdapter {

    /* renamed from: a */
    public Context f81255a;

    /* renamed from: b */
    public List<RssCollectionsInfo> f81256b;

    /* renamed from: c */
    public LayoutInflater f81257c;

    /* renamed from: d */
    public b f81258d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.r$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f81259a;

        public a(final int val$selected) {
            this.f81259a = val$selected;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (view instanceof CompoundButton) {
                boolean zIsChecked = ((CompoundButton) view).isChecked();
                RssCollectionsInfo rssCollectionsInfo = (RssCollectionsInfo) C22005r.this.f81256b.get(this.f81259a);
                if (rssCollectionsInfo != null) {
                    rssCollectionsInfo.setReadOffline(zIsChecked ? 1 : 0);
                    if (C22005r.this.f81258d != null) {
                        C22005r.this.f81258d.mo87583a(rssCollectionsInfo, zIsChecked);
                    }
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.r$b */
    public interface b {
        /* renamed from: a */
        void mo87583a(RssCollectionsInfo collectionInfo, boolean checked);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.r$c */
    public class c {

        /* renamed from: a */
        public TextView f81261a;

        /* renamed from: b */
        public CheckBox f81262b;

        public c() {
        }
    }

    public C22005r(Context context) {
        this(context, null);
    }

    public C22005r(Context context, List<RssCollectionsInfo> listNames) {
        this.f81255a = context;
        this.f81256b = listNames;
        this.f81257c = LayoutInflater.from(context);
    }

    /* renamed from: c */
    public b m87801c() {
        return this.f81258d;
    }

    /* renamed from: d */
    public void m87802d(b onItemCheckedChangedListener) {
        this.f81258d = onItemCheckedChangedListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<RssCollectionsInfo> list = this.f81256b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f81256b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        RssCollectionsInfo rssCollectionsInfo = this.f81256b.get(position);
        if (convertView == null) {
            convertView = this.f81257c.inflate(C8207R.layout.download_setting_list_item, (ViewGroup) null);
            cVar = new c();
            cVar.f81261a = (TextView) convertView.findViewById(C8207R.id.tv_downsetting_selectedName);
            cVar.f81262b = (CheckBox) convertView.findViewById(C8207R.id.cb_downSetting_selectedName);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        cVar.f81261a.setText(rssCollectionsInfo.getSiteName());
        if (rssCollectionsInfo.getReadOffline() == 1) {
            cVar.f81262b.setChecked(true);
        } else {
            cVar.f81262b.setChecked(false);
        }
        cVar.f81262b.setOnClickListener(new a(position));
        return convertView;
    }
}
