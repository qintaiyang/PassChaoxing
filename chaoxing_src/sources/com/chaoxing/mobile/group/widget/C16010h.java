package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.widget.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16010h {

    /* renamed from: b */
    public h f57174b;

    /* renamed from: c */
    public int f57175c;

    /* renamed from: f */
    public g f57178f;

    /* renamed from: a */
    public List<h> f57173a = new ArrayList();

    /* renamed from: d */
    public HashMap<Integer, String> f57176d = new HashMap<>();

    /* renamed from: e */
    public String[] f57177e = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.h$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57179a;

        public a(final PopupWindow val$popupWindow) {
            this.f57179a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f57179a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.h$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57181a;

        public b(final PopupWindow val$popupWindow) {
            this.f57181a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C16010h.this.f57178f != null) {
                C16010h.this.f57178f.mo56736a(C16010h.this.f57176d);
                this.f57181a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.h$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57183a;

        public c(final PopupWindow val$popupWindow) {
            this.f57183a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f57183a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.h$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ h f57185a;

        /* renamed from: b */
        public final /* synthetic */ ImageView f57186b;

        public d(final h val$mItemView, final ImageView val$ivReply) {
            this.f57185a = val$mItemView;
            this.f57186b = val$ivReply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            String strMo61981d = this.f57185a.mo61981d();
            int iM61986e = this.f57185a.m61986e();
            C16010h.this.m61979k(this.f57185a, this.f57186b, 1);
            this.f57185a.mo61982g(strMo61981d, iM61986e);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.h$e */
    public class e implements PopupWindow.OnDismissListener {
        public e() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C16010h.this.f57173a != null) {
                C16010h.this.f57173a.clear();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.h$f */
    public class f extends h {

        /* renamed from: e */
        public final /* synthetic */ int f57189e;

        public f(final int val$finalI) {
            this.f57189e = val$finalI;
        }

        @Override // com.chaoxing.mobile.group.widget.C16010h.h
        /* renamed from: d */
        public String mo61981d() {
            return "" + C16010h.this.f57177e[this.f57189e];
        }

        @Override // com.chaoxing.mobile.group.widget.C16010h.h
        /* renamed from: g */
        public void mo61982g(String id2, int type) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.h$g */
    public interface g {
        /* renamed from: a */
        void mo56736a(HashMap<Integer, String> hashMap);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.h$h */
    public static abstract class h {

        /* renamed from: a */
        public int f57191a;

        /* renamed from: b */
        public boolean f57192b;

        /* renamed from: c */
        public int f57193c;

        /* renamed from: d */
        public int f57194d;

        /* renamed from: d */
        public abstract String mo61981d();

        /* renamed from: g */
        public abstract void mo61982g(String id2, int type);

        /* renamed from: a */
        public h m61983a(int type) {
            this.f57191a = type;
            this.f57192b = true;
            return this;
        }

        /* renamed from: b */
        public int m61984b() {
            return this.f57193c;
        }

        /* renamed from: c */
        public int m61985c() {
            return this.f57194d;
        }

        /* renamed from: e */
        public int m61986e() {
            return this.f57191a;
        }

        /* renamed from: f */
        public boolean m61987f() {
            return this.f57192b;
        }

        /* renamed from: h */
        public h m61988h(int ordinaryColor) {
            this.f57193c = ordinaryColor;
            return this;
        }

        /* renamed from: i */
        public h m61989i(int selectColor) {
            this.f57194d = selectColor;
            return this;
        }
    }

    /* renamed from: g */
    public void m61975g(int type) {
        this.f57175c = type;
    }

    /* renamed from: h */
    public void m61976h(HashMap<Integer, String> hashMap) {
        this.f57176d = hashMap;
    }

    /* renamed from: i */
    public void m61977i(g listener) {
        this.f57178f = listener;
    }

    /* renamed from: j */
    public void m61978j(h itemView) {
        this.f57174b = itemView;
    }

    /* renamed from: l */
    public void m61980l(Context context, View parentView) {
        if (context == null || parentView == null || this.f57173a.isEmpty()) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.layout_menu_pup_repeat, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llContainer);
        viewInflate.findViewById(C8207R.id.tv_cancel).setOnClickListener(new a(popupWindow));
        viewInflate.findViewById(C8207R.id.tv_okbutton).setOnClickListener(new b(popupWindow));
        viewInflate.findViewById(C8207R.id.llRootView).setOnClickListener(new c(popupWindow));
        for (h hVar : this.f57173a) {
            if (hVar != null) {
                View viewInflate2 = layoutInflaterFrom.inflate(C8207R.layout.item_new_menu_repeatpup, (ViewGroup) null);
                TextView textView = (TextView) viewInflate2.findViewById(C8207R.id.tvName);
                ImageView imageView = (ImageView) viewInflate2.findViewById(C8207R.id.iv_reply);
                viewInflate2.findViewById(C8207R.id.rlRootView).setOnClickListener(new d(hVar, imageView));
                m61979k(hVar, imageView, 0);
                textView.setText(hVar.mo61981d());
                linearLayout.addView(viewInflate2);
            }
        }
        popupWindow.setOnDismissListener(new e());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(parentView, 80, 0, 0);
    }

    /* renamed from: f */
    public void m61974f(Context context) throws Resources.NotFoundException {
        String[] stringArray = context.getResources().getStringArray(C8207R.array.remind_value);
        this.f57177e = stringArray;
        if (stringArray != null && stringArray.length > 0) {
            for (int i11 = 0; i11 < this.f57177e.length; i11++) {
                f fVar = new f(i11);
                fVar.m61983a(i11);
                this.f57173a.add(fVar);
            }
        }
    }

    /* renamed from: k */
    public final void m61979k(h mItemView, ImageView ivReply, int state) {
        String strMo61981d = mItemView.mo61981d();
        int iM61986e = mItemView.m61986e();
        if (state == 1) {
            HashMap<Integer, String> map = this.f57176d;
            if (map != null && !map.isEmpty()) {
                if (TextUtils.isEmpty(this.f57176d.get(Integer.valueOf(iM61986e)))) {
                    this.f57176d.put(Integer.valueOf(iM61986e), strMo61981d);
                    ivReply.setVisibility(0);
                    return;
                } else {
                    this.f57176d.remove(Integer.valueOf(iM61986e));
                    ivReply.setVisibility(8);
                    return;
                }
            }
            this.f57176d.put(Integer.valueOf(iM61986e), strMo61981d);
            ivReply.setVisibility(0);
            return;
        }
        HashMap<Integer, String> map2 = this.f57176d;
        if (map2 != null && !map2.isEmpty()) {
            if (TextUtils.equals(strMo61981d, this.f57176d.get(Integer.valueOf(iM61986e)))) {
                ivReply.setVisibility(0);
            } else {
                ivReply.setVisibility(8);
            }
        }
    }
}
