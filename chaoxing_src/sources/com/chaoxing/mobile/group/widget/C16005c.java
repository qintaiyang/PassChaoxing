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
/* renamed from: com.chaoxing.mobile.group.widget.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16005c {

    /* renamed from: a */
    public b f57109a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.c$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ ArrayAdapter f57110a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f57111b;

        public a(final ArrayAdapter val$adapter, final PopupWindow val$pop) {
            this.f57110a = val$adapter;
            this.f57111b = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C26117w.m106852d((String) this.f57110a.getItem(position), "创建小组") && C16005c.this.f57109a != null) {
                C16005c.this.f57109a.m61915a();
                this.f57111b.dismiss();
            } else if (C26117w.m106852d((String) this.f57110a.getItem(position), "加入小组") && C16005c.this.f57109a != null) {
                C16005c.this.f57109a.m61919e();
                this.f57111b.dismiss();
            } else if (C26117w.m106852d((String) this.f57110a.getItem(position), "好友动态") && C16005c.this.f57109a != null) {
                C16005c.this.f57109a.m61916b();
                this.f57111b.dismiss();
            } else if (C26117w.m106852d((String) this.f57110a.getItem(position), "新建文件夹") && C16005c.this.f57109a != null) {
                C16005c.this.f57109a.m61918d();
                this.f57111b.dismiss();
            } else if (C26117w.m106852d((String) this.f57110a.getItem(position), "我的话题") && C16005c.this.f57109a != null) {
                C16005c.this.f57109a.m61917c();
                this.f57111b.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.c$b */
    public interface b {
        /* renamed from: a */
        void m61915a();

        /* renamed from: b */
        void m61916b();

        /* renamed from: c */
        void m61917c();

        /* renamed from: d */
        void m61918d();

        /* renamed from: e */
        void m61919e();
    }

    /* renamed from: c */
    public void m61914c(b listener) {
        this.f57109a = listener;
    }

    /* renamed from: b */
    public PopupWindow m61913b(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.group_popupwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, C8207R.layout.group_popupwindow_item, new String[]{"创建小组", "加入小组", "新建文件夹", "我的话题"});
        listView.setAdapter((ListAdapter) arrayAdapter);
        listView.setOnItemClickListener(new a(arrayAdapter, popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }
}
