package com.chaoxing.mobile.player.course;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.aphone.p212ui.video.VideoLineBean;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.player.course.HoriClarityAdapter;
import com.chaoxing.mobile.player.course.HoriSpeedAdapter;
import com.chaoxing.mobile.player.course.VideoCollectionAdapter;
import com.chaoxing.mobile.player.course.VideoLineAdapter;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.SpeedItem;
import com.chaoxing.videoplayer.model.VideoItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.course.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC20560i extends Dialog {

    /* renamed from: a */
    public RelativeLayout f75618a;

    /* renamed from: b */
    public RelativeLayout f75619b;

    /* renamed from: c */
    public ImageView f75620c;

    /* renamed from: d */
    public ImageView f75621d;

    /* renamed from: e */
    public RecyclerView f75622e;

    /* renamed from: f */
    public RecyclerView f75623f;

    /* renamed from: g */
    public RecyclerView f75624g;

    /* renamed from: h */
    public RelativeLayout f75625h;

    /* renamed from: i */
    public ImageView f75626i;

    /* renamed from: j */
    public TextView f75627j;

    /* renamed from: k */
    public RecyclerView f75628k;

    /* renamed from: l */
    public List<ClarityItem> f75629l;

    /* renamed from: m */
    public HoriClarityAdapter f75630m;

    /* renamed from: n */
    public VideoCollectionAdapter f75631n;

    /* renamed from: o */
    public VideoLineAdapter f75632o;

    /* renamed from: p */
    public HoriSpeedAdapter f75633p;

    /* renamed from: q */
    public f f75634q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.i$a */
    public class a implements HoriSpeedAdapter.InterfaceC20519b {
        public a() {
        }

        @Override // com.chaoxing.mobile.player.course.HoriSpeedAdapter.InterfaceC20519b
        /* renamed from: a */
        public void mo81275a(int position, SpeedItem speedItem) {
            if (DialogC20560i.this.f75634q != null) {
                DialogC20560i.this.f75634q.mo81258b(speedItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.i$b */
    public class b implements HoriClarityAdapter.InterfaceC20517c {
        public b() {
        }

        @Override // com.chaoxing.mobile.player.course.HoriClarityAdapter.InterfaceC20517c
        /* renamed from: a */
        public void mo81268a(ClarityItem clarityItem) {
            if (DialogC20560i.this.f75634q != null) {
                DialogC20560i.this.f75634q.mo81259c(clarityItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.i$c */
    public class c implements VideoCollectionAdapter.InterfaceC20527c {
        public c() {
        }

        @Override // com.chaoxing.mobile.player.course.VideoCollectionAdapter.InterfaceC20527c
        /* renamed from: a */
        public void mo81296a(VideoItem videoItem) {
            if (DialogC20560i.this.f75634q != null) {
                DialogC20560i.this.f75634q.mo81261e(videoItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.i$d */
    public class d implements VideoLineAdapter.InterfaceC20530c {
        public d() {
        }

        @Override // com.chaoxing.mobile.player.course.VideoLineAdapter.InterfaceC20530c
        /* renamed from: a */
        public void mo81306a(String videoItem) {
            if (DialogC20560i.this.f75634q != null) {
                DialogC20560i.this.f75634q.mo81260d(videoItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.i$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 != DialogC20560i.this.f75620c && v11 != DialogC20560i.this.f75621d) {
                if (v11 == DialogC20560i.this.f75625h) {
                    DialogC20560i.this.f75618a.setVisibility(8);
                    DialogC20560i.this.f75619b.setVisibility(0);
                } else if (v11 == DialogC20560i.this.f75626i) {
                    DialogC20560i.this.f75618a.setVisibility(0);
                    DialogC20560i.this.f75619b.setVisibility(8);
                }
            } else {
                DialogC20560i.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.i$f */
    public interface f {
        /* renamed from: b */
        void mo81258b(SpeedItem speedItem);

        /* renamed from: c */
        void mo81259c(ClarityItem clarityItem);

        /* renamed from: d */
        void mo81260d(String videoItem);

        /* renamed from: e */
        void mo81261e(VideoItem videoItem);
    }

    public DialogC20560i(@NonNull Context context) {
        super(context);
        this.f75629l = new ArrayList();
        m81391h();
    }

    /* renamed from: j */
    public final void m81393j() {
        setCancelable(true);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.flags = 32;
            attributes.width = -1;
            attributes.height = -2;
            attributes.softInputMode = 16;
            window.setAttributes(attributes);
        }
    }

    /* renamed from: h */
    public final void m81391h() {
        setContentView(C8207R.layout.player_dialog_setting);
        m81393j();
        m81394k();
    }

    /* renamed from: k */
    public final void m81394k() {
        this.f75618a = (RelativeLayout) findViewById(C8207R.id.rlSetting);
        this.f75619b = (RelativeLayout) findViewById(C8207R.id.rlCollection);
        this.f75620c = (ImageView) findViewById(C8207R.id.close);
        this.f75621d = (ImageView) findViewById(C8207R.id.close2);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rv_speed);
        this.f75622e = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView2 = (RecyclerView) findViewById(C8207R.id.rv_clarity);
        this.f75623f = recyclerView2;
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView3 = (RecyclerView) findViewById(C8207R.id.rv_line);
        this.f75624g = recyclerView3;
        recyclerView3.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f75625h = (RelativeLayout) findViewById(C8207R.id.click_Collection);
        this.f75626i = (ImageView) findViewById(C8207R.id.back);
        this.f75627j = (TextView) findViewById(C8207R.id.tvTitle);
        RecyclerView recyclerView4 = (RecyclerView) findViewById(C8207R.id.rv_Collection);
        this.f75628k = recyclerView4;
        recyclerView4.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f75620c.setOnClickListener(new e());
        this.f75621d.setOnClickListener(new e());
        this.f75625h.setOnClickListener(new e());
        this.f75626i.setOnClickListener(new e());
        HoriSpeedAdapter horiSpeedAdapter = new HoriSpeedAdapter(getContext());
        this.f75633p = horiSpeedAdapter;
        horiSpeedAdapter.m81272q(new a());
        this.f75633p.m81274s(m81392i());
        this.f75622e.setAdapter(this.f75633p);
        HoriClarityAdapter horiClarityAdapter = new HoriClarityAdapter(getContext(), this.f75629l);
        this.f75630m = horiClarityAdapter;
        horiClarityAdapter.m81265q(new b());
        this.f75623f.setAdapter(this.f75630m);
        this.f75631n = new VideoCollectionAdapter(getContext());
        this.f75632o = new VideoLineAdapter(getContext());
        this.f75631n.m81291s(new c());
        this.f75632o.m81301r(new d());
        this.f75628k.setAdapter(this.f75631n);
        this.f75624g.setAdapter(this.f75632o);
    }

    /* renamed from: l */
    public void m81395l(List<ClarityItem> items, ClarityItem defaultItem) {
        this.f75629l.clear();
        if (items == null) {
            return;
        }
        this.f75629l.addAll(items);
        this.f75630m.m81267s(defaultItem);
        this.f75630m.notifyDataSetChanged();
    }

    /* renamed from: m */
    public void m81396m(List<VideoItem> items) {
        if (items != null) {
            this.f75631n.m81294v(items);
        }
    }

    /* renamed from: n */
    public void m81397n(int lastSpeedPosition) {
        this.f75633p.m81273r(lastSpeedPosition);
    }

    /* renamed from: o */
    public void m81398o(List<String> items) {
        if (items != null) {
            this.f75632o.m81304u(items);
        }
    }

    /* renamed from: p */
    public void m81399p(ClarityItem selectItem) {
        this.f75630m.m81267s(selectItem);
    }

    /* renamed from: q */
    public void m81400q(VideoLineBean lineBean) {
        if (lineBean != null) {
            this.f75632o.m81303t(lineBean);
        }
    }

    /* renamed from: r */
    public void m81401r(f mCallback) {
        this.f75634q = mCallback;
    }

    /* renamed from: i */
    public final List<SpeedItem> m81392i() throws Resources.NotFoundException, NumberFormatException {
        String[] stringArray = getContext().getResources().getStringArray(C24946R.array.video_speed_float);
        String[] stringArray2 = getContext().getResources().getStringArray(C24946R.array.video_speed_string);
        if (stringArray != null && stringArray2 != null && stringArray.length == stringArray2.length) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < stringArray.length; i11++) {
                arrayList.add(new SpeedItem(stringArray2[i11], Float.parseFloat(stringArray[i11])));
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public DialogC20560i(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        this.f75629l = new ArrayList();
        m81391h();
    }

    public DialogC20560i(@NonNull Context context, boolean cancelable, @Nullable DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f75629l = new ArrayList();
        m81391h();
    }
}
