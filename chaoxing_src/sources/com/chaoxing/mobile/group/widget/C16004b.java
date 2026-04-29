package com.chaoxing.mobile.group.widget;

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
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.widget.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16004b {

    /* renamed from: a */
    public c f57102a;

    /* renamed from: b */
    public ListView f57103b;

    /* renamed from: c */
    public int f57104c = -1;

    /* renamed from: d */
    public Context f57105d;

    /* renamed from: e */
    public int[] f57106e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.b$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57107a;

        public a(final PopupWindow val$pop) {
            this.f57107a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C16004b.this.f57104c == position) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (C16004b.this.f57102a != null) {
                C16004b.this.f57102a.mo57276a(position, C16004b.this.f57106e[position]);
                this.f57107a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.b$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        public b(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C16004b.this.f57104c == this.val$position) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ((TextView) C16004b.this.f57103b.getChildAt(this.val$position)).setTextColor(C16004b.this.f57105d.getResources().getColor(C8207R.color.blue_0099ff));
            if (C16004b.this.f57104c != -1) {
                ((TextView) C16004b.this.f57103b.getChildAt(C16004b.this.f57104c)).setTextColor(C16004b.this.f57105d.getResources().getColor(C8207R.color.color_333333));
            }
            C16004b.this.f57104c = this.val$position;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.b$c */
    public interface c {
        /* renamed from: a */
        void mo57276a(int selectedPosition, int orderType);
    }

    /* renamed from: g */
    public PopupWindow m61909g(final int position) throws Resources.NotFoundException {
        View viewInflate = LayoutInflater.from(this.f57105d).inflate(C8207R.layout.group_popupwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(this.f57105d, 112.0f), -2);
        this.f57103b = (ListView) viewInflate.findViewById(C8207R.id.listView);
        String[] stringArray = this.f57105d.getResources().getStringArray(C8207R.array.group_order_name);
        this.f57106e = this.f57105d.getResources().getIntArray(C8207R.array.group_order_index);
        this.f57103b.setAdapter((ListAdapter) new ArrayAdapter(this.f57105d, C8207R.layout.group_popupwindow_item, stringArray));
        this.f57103b.setOnItemClickListener(new a(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: h */
    public void m61910h(c listener) {
        this.f57102a = listener;
    }

    /* renamed from: i */
    public void m61911i(final int position) {
        this.f57103b.post(new b(position));
    }

    public C16004b(Context context) {
        this.f57105d = context;
    }
}
