package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.widget.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16011i {

    /* renamed from: a */
    public b f57195a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.i$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ ArrayAdapter f57196a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f57197b;

        public a(final ArrayAdapter val$adapter, final PopupWindow val$pop) {
            this.f57196a = val$adapter;
            this.f57197b = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C26117w.m106852d((String) this.f57196a.getItem(position), "好友动态") && C16011i.this.f57195a != null) {
                C16011i.this.f57195a.m61993b();
                this.f57197b.dismiss();
            } else if (C26117w.m106852d((String) this.f57196a.getItem(position), "我的话题") && C16011i.this.f57195a != null) {
                C16011i.this.f57195a.m61994c();
                this.f57197b.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.i$b */
    public interface b {
        /* renamed from: b */
        void m61993b();

        /* renamed from: c */
        void m61994c();
    }

    /* renamed from: c */
    public void m61992c(b listener) {
        this.f57195a = listener;
    }

    /* renamed from: b */
    public PopupWindow m61991b(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.group_popupwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, C8207R.layout.group_popupwindow_item, new String[]{"我的话题", "好友动态"});
        listView.setAdapter((ListAdapter) arrayAdapter);
        listView.setOnItemClickListener(new a(arrayAdapter, popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }
}
