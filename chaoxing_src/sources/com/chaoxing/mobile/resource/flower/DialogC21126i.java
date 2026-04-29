package com.chaoxing.mobile.resource.flower;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.fanzhou.C25727R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.flower.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC21126i extends Dialog {

    /* renamed from: h */
    public static final String f77615h = "https://learn.chaoxing.com/html/intro/flower/summer.html";

    /* renamed from: a */
    public Context f77616a;

    /* renamed from: b */
    public ListView f77617b;

    /* renamed from: c */
    public b f77618c;

    /* renamed from: d */
    public TextView f77619d;

    /* renamed from: e */
    public View f77620e;

    /* renamed from: f */
    public List<HashMap<String, Object>> f77621f;

    /* renamed from: g */
    public C21121d f77622g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.i$b */
    public class b extends BaseAdapter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.flower.i$b$a */
        public class a {

            /* renamed from: a */
            public ImageView f77624a;

            /* renamed from: b */
            public TextView f77625b;

            public a() {
            }
        }

        public b() {
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return DialogC21126i.this.f77621f.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return DialogC21126i.this.f77621f.get(position);
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate;
            a aVar;
            if (convertView == null) {
                aVar = new a();
                viewInflate = LayoutInflater.from(DialogC21126i.this.f77616a).inflate(C25727R.layout.item_detail_sub_flower, (ViewGroup) null);
                aVar.f77625b = (TextView) viewInflate.findViewById(C25727R.id.itemCount);
                aVar.f77624a = (ImageView) viewInflate.findViewById(C25727R.id.itemPic);
                viewInflate.setTag(aVar);
            } else {
                viewInflate = convertView;
                aVar = (a) convertView.getTag();
            }
            HashMap map = (HashMap) DialogC21126i.this.f77621f.get(position);
            if (map != null) {
                aVar.f77624a.setImageResource(((Integer) map.get("drawable")).intValue());
                aVar.f77624a.setRotation(((Float) map.get("rotateDegree")).floatValue());
                aVar.f77625b.setText((String) map.get("value"));
            }
            return viewInflate;
        }
    }

    public DialogC21126i(Context context) {
        super(context, C25727R.style.customer_dialog);
        this.f77616a = context;
        m83493e();
    }

    /* renamed from: c */
    public final int m83491c(int stage) {
        return (stage > 6 || stage <= 0) ? stage == 7 ? C25727R.drawable.dialog_flower_sub : stage == 8 ? C25727R.drawable.dialog_flower_read : stage == 9 ? C25727R.drawable.dialog_flower_review : C25727R.drawable.dialog_flower_praise : C25727R.drawable.dialog_flower_praise;
    }

    /* renamed from: d */
    public void m83492d(String title, SubFlowerData flowerdata) {
        if (flowerdata == null) {
            return;
        }
        this.f77619d.setText(title);
        RatioData[] ratioDataArrM83442g = this.f77622g.m83442g(getContext(), flowerdata);
        HashMap<String, Object> map = new HashMap<>();
        map.put("drawable", Integer.valueOf(m83491c(ratioDataArrM83442g[0].getStage())));
        map.put("value", flowerdata.getSubCount() + "人收藏");
        map.put("rotateDegree", Float.valueOf(0.0f));
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("drawable", Integer.valueOf(m83491c(ratioDataArrM83442g[1].getStage())));
        map2.put("value", flowerdata.getPraiseCount() + "人点赞");
        map2.put("rotateDegree", Float.valueOf(90.0f));
        HashMap<String, Object> map3 = new HashMap<>();
        map3.put("drawable", Integer.valueOf(m83491c(ratioDataArrM83442g[2].getStage())));
        map3.put("value", flowerdata.getTopicCount() + "人评论");
        map3.put("rotateDegree", Float.valueOf(180.0f));
        HashMap<String, Object> map4 = new HashMap<>();
        map4.put("drawable", Integer.valueOf(m83491c(ratioDataArrM83442g[3].getStage())));
        map4.put("value", flowerdata.getReadCount() + "人阅读");
        map4.put("rotateDegree", Float.valueOf(270.0f));
        this.f77621f.add(map);
        this.f77621f.add(map2);
        this.f77621f.add(map3);
        this.f77621f.add(map4);
        this.f77618c.notifyDataSetChanged();
    }

    /* renamed from: e */
    public final void m83493e() {
        super.setContentView(C25727R.layout.dialog_flower_suject_view);
        this.f77621f = new ArrayList();
        this.f77619d = (TextView) findViewById(C25727R.id.tvDialogTitle);
        this.f77617b = (ListView) findViewById(C25727R.id.lvDetail);
        this.f77620e = findViewById(C25727R.id.viewLoading);
        b bVar = new b();
        this.f77618c = bVar;
        this.f77617b.setAdapter((ListAdapter) bVar);
        this.f77622g = C21121d.m83436d();
    }

    @Override // android.app.Dialog
    public void show() {
        List<HashMap<String, Object>> list = this.f77621f;
        if (list == null || list.isEmpty()) {
            return;
        }
        super.show();
    }

    public DialogC21126i(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f77616a = context;
        m83493e();
    }
}
