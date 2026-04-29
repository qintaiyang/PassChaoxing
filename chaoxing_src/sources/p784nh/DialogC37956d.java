package p784nh;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.NumberPicker;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.flower.NumberPickerEx;
import com.chaoxing.mobile.fanya.flower.model.MoocStaticDataItem;
import com.chaoxing.mobile.resource.flower.RatioData;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p784nh.C37955c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nh.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC37956d extends Dialog {

    /* renamed from: k */
    public static final String f140223k = "visit";

    /* renamed from: l */
    public static final String f140224l = "subscript";

    /* renamed from: m */
    public static final String f140225m = "topic";

    /* renamed from: n */
    public static final String f140226n = "friend";

    /* renamed from: o */
    public static final String f140227o = "note";

    /* renamed from: p */
    public static final int f140228p = 1;

    /* renamed from: q */
    public static final int f140229q = 0;

    /* renamed from: r */
    public static final int f140230r = -1;

    /* renamed from: a */
    public Context f140231a;

    /* renamed from: b */
    public ListView f140232b;

    /* renamed from: c */
    public h f140233c;

    /* renamed from: d */
    public View f140234d;

    /* renamed from: e */
    public List<HashMap<String, Object>> f140235e;

    /* renamed from: f */
    public C37958f f140236f;

    /* renamed from: g */
    public List<MoocStaticDataItem> f140237g;

    /* renamed from: h */
    public int f140238h;

    /* renamed from: i */
    public boolean f140239i;

    /* renamed from: j */
    public g f140240j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: nh.d$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC37956d.this.m156369r();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.d$b */
    public class b implements NumberPicker.OnValueChangeListener {
        public b() {
        }

        @Override // android.widget.NumberPicker.OnValueChangeListener
        public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
            DialogC37956d.this.f140238h = newVal;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: nh.d$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC37956d.this.findViewById(C8207R.id.rlAddScore).setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: nh.d$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ HashMap f140244a;

        public d(final HashMap val$item) {
            this.f140244a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC37956d dialogC37956d = DialogC37956d.this;
            dialogC37956d.m156363l(this.f140244a, dialogC37956d.f140238h);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.d$e */
    public class e implements DialogInterface.OnDismissListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            DialogC37956d dialogC37956d = DialogC37956d.this;
            if (!dialogC37956d.f140239i || dialogC37956d.f140240j == null) {
                return;
            }
            DialogC37956d.this.f140240j.mo156370a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.d$f */
    public class f implements C37955c.d {

        /* renamed from: a */
        public final /* synthetic */ HashMap f140247a;

        /* renamed from: b */
        public final /* synthetic */ int f140248b;

        public f(final HashMap val$item, final int val$addScoreVal) {
            this.f140247a = val$item;
            this.f140248b = val$addScoreVal;
        }

        @Override // p784nh.C37955c.d
        /* renamed from: a */
        public void mo156345a(String errorMsg) {
            DialogC37956d.this.f140234d.setVisibility(8);
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "分数设置失败了，稍候再试吧";
            }
            C6518a.m23606k(DialogC37956d.this.f140231a, errorMsg).m23623s();
        }

        @Override // p784nh.C37955c.d
        /* renamed from: b */
        public void mo156346b() {
            DialogC37956d.this.f140239i = true;
            int iIntValue = ((Integer) this.f140247a.get("type")).intValue();
            MoocStaticDataItem moocStaticDataItem = null;
            for (int i11 = 0; i11 < DialogC37956d.this.f140237g.size(); i11++) {
                MoocStaticDataItem moocStaticDataItem2 = (MoocStaticDataItem) DialogC37956d.this.f140237g.get(i11);
                if (iIntValue == moocStaticDataItem2.getType()) {
                    if (iIntValue == 3) {
                        moocStaticDataItem2.setScore(moocStaticDataItem2.getScore() + (this.f140248b * 60));
                    } else {
                        moocStaticDataItem2.setScore(moocStaticDataItem2.getScore() + this.f140248b);
                    }
                    moocStaticDataItem = moocStaticDataItem2;
                }
            }
            if (moocStaticDataItem != null) {
                RatioData[] ratioDataArrM156384c = DialogC37956d.this.f140236f.m156384c(DialogC37956d.this.f140237g);
                if (iIntValue == 1) {
                    this.f140247a.put("drawable", Integer.valueOf(DialogC37956d.this.m156364m(ratioDataArrM156384c[0].getStage())));
                    this.f140247a.put("value", "积分：" + moocStaticDataItem.getScore() + "分");
                } else if (iIntValue == 2) {
                    this.f140247a.put("drawable", Integer.valueOf(DialogC37956d.this.m156364m(ratioDataArrM156384c[1].getStage())));
                    this.f140247a.put("value", "次数：" + moocStaticDataItem.getScore() + "次");
                } else if (iIntValue == 3) {
                    this.f140247a.put("drawable", Integer.valueOf(DialogC37956d.this.m156364m(ratioDataArrM156384c[2].getStage())));
                    int score = moocStaticDataItem.getScore() / 60;
                    this.f140247a.put("value", "时长：" + score + "分钟");
                }
            }
            DialogC37956d.this.f140233c.notifyDataSetChanged();
            DialogC37956d.this.findViewById(C8207R.id.rlAddScore).setVisibility(8);
            DialogC37956d.this.f140234d.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.d$g */
    public interface g {
        /* renamed from: a */
        void mo156370a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.d$h */
    public class h extends BaseAdapter {

        /* renamed from: a */
        public boolean f140250a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: nh.d$h$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ HashMap f140252a;

            public a(final HashMap val$item) {
                this.f140252a = val$item;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                DialogC37956d.this.m156367p(this.f140252a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: nh.d$h$b */
        public class b {

            /* renamed from: a */
            public ImageView f140254a;

            /* renamed from: b */
            public TextView f140255b;

            /* renamed from: c */
            public ImageView f140256c;

            public b() {
            }
        }

        public h() {
            this.f140250a = false;
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        /* renamed from: a */
        public void m156371a(boolean isShowAddScoreBtn) {
            this.f140250a = isShowAddScoreBtn;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return DialogC37956d.this.f140235e.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return DialogC37956d.this.f140235e.get(position);
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate;
            b bVar;
            if (convertView == null) {
                bVar = new b();
                viewInflate = LayoutInflater.from(DialogC37956d.this.f140231a).inflate(C8207R.layout.item_detail_mooc_flower, (ViewGroup) null);
                bVar.f140255b = (TextView) viewInflate.findViewById(C8207R.id.itemCount);
                bVar.f140254a = (ImageView) viewInflate.findViewById(C8207R.id.itemPic);
                bVar.f140256c = (ImageView) viewInflate.findViewById(C8207R.id.itemAddScore);
                viewInflate.setTag(bVar);
            } else {
                viewInflate = convertView;
                bVar = (b) convertView.getTag();
            }
            bVar.f140256c.setVisibility(8);
            HashMap map = (HashMap) DialogC37956d.this.f140235e.get(position);
            if (map != null) {
                bVar.f140254a.setImageResource(((Integer) map.get("drawable")).intValue());
                bVar.f140254a.setRotation(((Integer) map.get("rotateDegree")).intValue());
                bVar.f140255b.setText((String) map.get("value"));
            }
            if (this.f140250a) {
                bVar.f140256c.setVisibility(0);
                bVar.f140256c.setOnClickListener(new a(map));
            }
            return viewInflate;
        }

        public /* synthetic */ h(DialogC37956d dialogC37956d, a aVar) {
            this();
        }
    }

    public DialogC37956d(Context context) {
        super(context, C25727R.style.customer_dialog_holo);
        this.f140238h = 1;
        this.f140239i = false;
        this.f140231a = context;
        m156366o();
    }

    /* renamed from: l */
    public void m156363l(final HashMap<String, Object> item, final int addScoreVal) {
        int iIntValue = ((Integer) item.get("id")).intValue();
        int iIntValue2 = ((Integer) item.get("type")).intValue();
        String str = (String) item.get("uid");
        String str2 = (String) item.get("classId");
        ((TextView) this.f140234d.findViewById(C8207R.id.tvLoading)).setText("正在设置分数...");
        this.f140234d.setVisibility(0);
        C37955c.m156340b().m156341a(this.f140231a, iIntValue, addScoreVal, iIntValue2, str, str2, new f(item, addScoreVal));
    }

    /* renamed from: m */
    public final int m156364m(int stage) {
        return stage <= 0 ? C8207R.drawable.mooc_flower_null : (stage >= 6 || stage <= 0) ? stage == 6 ? C8207R.drawable.dialog_mooc_flower_first : stage == 7 ? C8207R.drawable.dialog_mooc_flower_second : stage == 8 ? C8207R.drawable.dialog_mooc_flower_third : stage == 9 ? C8207R.drawable.dialog_mooc_flower_forth : C8207R.drawable.dialog_mooc_flower_first : C8207R.drawable.dialog_mooc_flower_first;
    }

    /* renamed from: n */
    public void m156365n(List<MoocStaticDataItem> flowerdata, boolean isTeacher) {
        List<MoocStaticDataItem> list = flowerdata;
        if (list == null) {
            return;
        }
        this.f140237g = list;
        RatioData[] ratioDataArrM156384c = this.f140236f.m156384c(list);
        if (ratioDataArrM156384c == null) {
            return;
        }
        HashMap<String, Object> map = null;
        HashMap<String, Object> map2 = null;
        HashMap<String, Object> map3 = null;
        int i11 = 0;
        while (i11 < list.size()) {
            MoocStaticDataItem moocStaticDataItem = list.get(i11);
            RatioData[] ratioDataArr = ratioDataArrM156384c;
            if (moocStaticDataItem.getType() == 1) {
                HashMap<String, Object> map4 = new HashMap<>();
                map4.put("drawable", Integer.valueOf(m156364m(ratioDataArr[0].getStage())));
                map4.put("tag", "visit");
                map4.put("value", "积分：" + moocStaticDataItem.getScore() + "分");
                map4.put("rotateDegree", 0);
                map4.put("id", Integer.valueOf(moocStaticDataItem.getId()));
                map4.put("type", Integer.valueOf(moocStaticDataItem.getType()));
                map4.put("uid", moocStaticDataItem.getUid());
                map4.put("classId", moocStaticDataItem.getClassId());
                map = map4;
            } else if (moocStaticDataItem.getType() == 2) {
                HashMap<String, Object> map5 = new HashMap<>();
                map5.put("drawable", Integer.valueOf(m156364m(ratioDataArr[1].getStage())));
                map5.put("tag", "note");
                map5.put("value", "次数：" + moocStaticDataItem.getScore() + "次");
                map5.put("rotateDegree", 120);
                map5.put("id", Integer.valueOf(moocStaticDataItem.getId()));
                map5.put("type", Integer.valueOf(moocStaticDataItem.getType()));
                map5.put("uid", moocStaticDataItem.getUid());
                map5.put("classId", moocStaticDataItem.getClassId());
                map2 = map5;
            } else if (moocStaticDataItem.getType() == 3) {
                HashMap<String, Object> map6 = new HashMap<>();
                map6.put("drawable", Integer.valueOf(m156364m(ratioDataArr[2].getStage())));
                map6.put("tag", "topic");
                map6.put("value", "时长：" + (moocStaticDataItem.getScore() / 60) + "分钟");
                map6.put("rotateDegree", 240);
                map6.put("id", Integer.valueOf(moocStaticDataItem.getId()));
                map6.put("type", Integer.valueOf(moocStaticDataItem.getType()));
                map6.put("uid", moocStaticDataItem.getUid());
                map6.put("classId", moocStaticDataItem.getClassId());
                map3 = map6;
            }
            i11++;
            list = flowerdata;
            ratioDataArrM156384c = ratioDataArr;
        }
        if (map != null) {
            this.f140235e.add(map);
        }
        if (map2 != null) {
            this.f140235e.add(map2);
        }
        if (map3 != null) {
            this.f140235e.add(map3);
        }
        this.f140233c.m156371a(isTeacher);
        this.f140233c.notifyDataSetChanged();
    }

    /* renamed from: o */
    public final void m156366o() {
        super.setContentView(C8207R.layout.dialog_mooc_flower_view);
        this.f140235e = new ArrayList();
        this.f140232b = (ListView) findViewById(C8207R.id.lvDetail);
        this.f140234d = findViewById(C8207R.id.viewLoading);
        ((TextView) findViewById(C8207R.id.ivInfo)).setOnClickListener(new a());
        h hVar = new h(this, null);
        this.f140233c = hVar;
        this.f140232b.setAdapter((ListAdapter) hVar);
        this.f140236f = C37958f.m156382a(this.f140231a);
    }

    /* renamed from: p */
    public void m156367p(final HashMap<String, Object> item) {
        findViewById(C8207R.id.rlAddScore).setVisibility(0);
        NumberPickerEx numberPickerEx = (NumberPickerEx) findViewById(C8207R.id.npScore);
        Button button = (Button) findViewById(C8207R.id.btnCancel);
        Button button2 = (Button) findViewById(C8207R.id.btnOk);
        numberPickerEx.setDescendantFocusability(393216);
        numberPickerEx.setMinValue(0);
        numberPickerEx.setMaxValue(9);
        numberPickerEx.setValue(1);
        numberPickerEx.setOnValueChangedListener(new b());
        button.setOnClickListener(new c());
        button2.setOnClickListener(new d(item));
        setOnDismissListener(new e());
    }

    /* renamed from: q */
    public void m156368q(g callBack) {
        this.f140240j = callBack;
    }

    /* renamed from: r */
    public final void m156369r() {
        Intent intent = new Intent(this.f140231a, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(0);
        webViewerParams.setUrl(C21883s.m86691G5());
        webViewerParams.setTitle("轨迹");
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(this.f140231a)) {
            intent.addFlags(268435456);
        }
        this.f140231a.startActivity(intent);
    }

    @Override // android.app.Dialog
    public void show() {
        List<HashMap<String, Object>> list = this.f140235e;
        if (list == null || list.isEmpty()) {
            return;
        }
        super.show();
    }

    public DialogC37956d(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f140238h = 1;
        this.f140239i = false;
        this.f140231a = context;
        m156366o();
    }
}
