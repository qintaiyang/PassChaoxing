package com.chaoxing.mobile.main.p235ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.chaoxing.bookshelf.imports.C6649g;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.Model.ClearCacheItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.ui.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17115c extends BaseAdapter {

    /* renamed from: a */
    public Context f61067a;

    /* renamed from: b */
    public LayoutInflater f61068b;

    /* renamed from: c */
    public List<ClearCacheItem> f61069c;

    /* renamed from: d */
    public c f61070d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.c$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClearCacheItem f61071a;

        public a(final ClearCacheItem val$item) {
            this.f61071a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C17115c.this.f61070d != null) {
                C17115c.this.f61070d.mo65990c(this.f61071a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.c$b */
    public class b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ ClearCacheItem f61073a;

        public b(final ClearCacheItem val$item) {
            this.f61073a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (C17115c.this.f61070d != null) {
                C17115c.this.f61070d.mo65988a(this.f61073a, isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.c$c */
    public interface c {
        /* renamed from: a */
        void mo65988a(ClearCacheItem item, boolean isChecked);

        /* renamed from: b */
        boolean mo65989b(ClearCacheItem item);

        /* renamed from: c */
        void mo65990c(ClearCacheItem item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.c$d */
    public static class d {

        /* renamed from: a */
        public CheckBox f61075a;

        /* renamed from: b */
        public TextView f61076b;

        /* renamed from: c */
        public TextView f61077c;

        /* renamed from: d */
        public TextView f61078d;

        /* renamed from: e */
        public TextView f61079e;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        d dVar;
        if (convertView == null) {
            convertView = this.f61068b.inflate(C8207R.layout.item_download_cache, (ViewGroup) null);
            dVar = new d();
            dVar.f61075a = (CheckBox) convertView.findViewById(C8207R.id.cbCheck);
            dVar.f61076b = (TextView) convertView.findViewById(C8207R.id.tvItemName);
            dVar.f61077c = (TextView) convertView.findViewById(C8207R.id.tvItemContent);
            dVar.f61078d = (TextView) convertView.findViewById(C8207R.id.tvCleanRight);
            dVar.f61079e = (TextView) convertView.findViewById(C8207R.id.tvTag);
            convertView.setTag(dVar);
        } else {
            dVar = (d) convertView.getTag();
        }
        dVar.f61079e.setVisibility(8);
        ClearCacheItem clearCacheItem = this.f61069c.get(position);
        dVar.f61076b.setText(clearCacheItem.getItemName());
        dVar.f61077c.setText("" + C6649g.m24127i(clearCacheItem.getItemSize()) + "");
        dVar.f61078d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        int itemType = clearCacheItem.getItemType();
        if (itemType == 40960) {
            dVar.f61078d.setText("课程");
            dVar.f61078d.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
            convertView.setOnClickListener(new a(clearCacheItem));
            dVar.f61079e.setVisibility(0);
        } else if (itemType == 40961) {
            dVar.f61078d.setText("专题");
        } else if (itemType == 40964) {
            dVar.f61078d.setText(C6929b.f21820f);
        } else if (itemType == 40962) {
            dVar.f61078d.setText("");
        }
        dVar.f61075a.setOnCheckedChangeListener(null);
        dVar.f61075a.setChecked(this.f61070d.mo65989b(clearCacheItem));
        dVar.f61075a.setOnCheckedChangeListener(new b(clearCacheItem));
        return convertView;
    }

    /* renamed from: b */
    public c m66315b() {
        return this.f61070d;
    }

    /* renamed from: c */
    public void m66316c(c itemOperationListener) {
        this.f61070d = itemOperationListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f61069c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f61069c.get(position);
    }

    public C17115c(Context context, List<ClearCacheItem> cacheItems) {
        this.f61067a = context;
        this.f61068b = LayoutInflater.from(context);
        this.f61069c = cacheItems;
    }
}
