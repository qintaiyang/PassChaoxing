package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.res.Resources;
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
/* renamed from: com.chaoxing.mobile.note.widget.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18982g {

    /* renamed from: a */
    public b f69482a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.g$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ ArrayAdapter f69483a;

        /* renamed from: b */
        public final /* synthetic */ String f69484b;

        /* renamed from: c */
        public final /* synthetic */ PopupWindow f69485c;

        /* renamed from: d */
        public final /* synthetic */ String f69486d;

        /* renamed from: e */
        public final /* synthetic */ String f69487e;

        /* renamed from: f */
        public final /* synthetic */ String f69488f;

        public a(final ArrayAdapter val$adapter, final String val$createGroup, final PopupWindow val$pop, final String val$joinGroup, final String val$createFodler, final String val$reorder) {
            this.f69483a = val$adapter;
            this.f69484b = val$createGroup;
            this.f69485c = val$pop;
            this.f69486d = val$joinGroup;
            this.f69487e = val$createFodler;
            this.f69488f = val$reorder;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C26117w.m106852d((String) this.f69483a.getItem(position), this.f69484b) && C18982g.this.f69482a != null) {
                C18982g.this.f69482a.m74717a();
                this.f69485c.dismiss();
            } else if (C26117w.m106852d((String) this.f69483a.getItem(position), this.f69486d) && C18982g.this.f69482a != null) {
                C18982g.this.f69482a.m74721e();
                this.f69485c.dismiss();
            } else if (C26117w.m106852d((String) this.f69483a.getItem(position), "好友动态") && C18982g.this.f69482a != null) {
                C18982g.this.f69482a.m74718b();
                this.f69485c.dismiss();
            } else if (C26117w.m106852d((String) this.f69483a.getItem(position), this.f69487e) && C18982g.this.f69482a != null) {
                C18982g.this.f69482a.m74720d();
                this.f69485c.dismiss();
            } else if (C26117w.m106852d((String) this.f69483a.getItem(position), "我的话题") && C18982g.this.f69482a != null) {
                C18982g.this.f69482a.m74719c();
                this.f69485c.dismiss();
            } else if (C26117w.m106852d((String) this.f69483a.getItem(position), this.f69488f) && C18982g.this.f69482a != null) {
                C18982g.this.f69482a.m74722f();
                this.f69485c.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.g$b */
    public interface b {
        /* renamed from: a */
        void m74717a();

        /* renamed from: b */
        void m74718b();

        /* renamed from: c */
        void m74719c();

        /* renamed from: d */
        void m74720d();

        /* renamed from: e */
        void m74721e();

        /* renamed from: f */
        void m74722f();
    }

    /* renamed from: c */
    public void m74716c(b listener) {
        this.f69482a = listener;
    }

    /* renamed from: b */
    public PopupWindow m74715b(Context context) throws Resources.NotFoundException {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.group_popupwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        Resources resources = context.getResources();
        String string = resources.getString(C8207R.string.pcenter_notes_group_createfolder);
        String string2 = resources.getString(C8207R.string.pcenter_notes_group_creategroup);
        String string3 = resources.getString(C8207R.string.pcenter_notes_group_joingroup);
        String string4 = resources.getString(C8207R.string.pcenter_notes_group_reorder);
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, C8207R.layout.group_popupwindow_item, new String[]{string, string2, string3, string4});
        listView.setAdapter((ListAdapter) arrayAdapter);
        listView.setOnItemClickListener(new a(arrayAdapter, string2, popupWindow, string3, string, string4));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }
}
