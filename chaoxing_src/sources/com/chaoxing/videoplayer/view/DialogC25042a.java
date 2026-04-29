package com.chaoxing.videoplayer.view;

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
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.SpeedItem;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.view.HoriClarityAdapter;
import com.chaoxing.videoplayer.view.HoriSpeedAdapter;
import com.chaoxing.videoplayer.view.VideoCollectionAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.videoplayer.view.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogC25042a extends Dialog {

    /* renamed from: a */
    public RelativeLayout f95490a;

    /* renamed from: b */
    public RelativeLayout f95491b;

    /* renamed from: c */
    public ImageView f95492c;

    /* renamed from: d */
    public ImageView f95493d;

    /* renamed from: e */
    public RecyclerView f95494e;

    /* renamed from: f */
    public RecyclerView f95495f;

    /* renamed from: g */
    public RelativeLayout f95496g;

    /* renamed from: h */
    public ImageView f95497h;

    /* renamed from: i */
    public TextView f95498i;

    /* renamed from: j */
    public RecyclerView f95499j;

    /* renamed from: k */
    public List<ClarityItem> f95500k;

    /* renamed from: l */
    public HoriClarityAdapter f95501l;

    /* renamed from: m */
    public VideoCollectionAdapter f95502m;

    /* renamed from: n */
    public e f95503n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.a$a */
    public class a implements HoriSpeedAdapter.InterfaceC25032b {
        public a() {
        }

        @Override // com.chaoxing.videoplayer.view.HoriSpeedAdapter.InterfaceC25032b
        /* renamed from: a */
        public void mo102648a(int position, SpeedItem speedItem) {
            if (DialogC25042a.this.f95503n != null) {
                DialogC25042a.this.f95503n.mo102478b(speedItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.a$b */
    public class b implements HoriClarityAdapter.InterfaceC25028c {
        public b() {
        }

        @Override // com.chaoxing.videoplayer.view.HoriClarityAdapter.InterfaceC25028c
        /* renamed from: a */
        public void mo102634a(ClarityItem clarityItem) {
            if (DialogC25042a.this.f95503n != null) {
                DialogC25042a.this.f95503n.mo102479c(clarityItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.a$c */
    public class c implements VideoCollectionAdapter.InterfaceC25041c {
        public c() {
        }

        @Override // com.chaoxing.videoplayer.view.VideoCollectionAdapter.InterfaceC25041c
        /* renamed from: a */
        public void mo102619a(VideoItem videoItem) {
            if (DialogC25042a.this.f95503n != null) {
                DialogC25042a.this.f95503n.mo102477a(videoItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.view.a$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 != DialogC25042a.this.f95492c && v11 != DialogC25042a.this.f95493d) {
                if (v11 == DialogC25042a.this.f95496g) {
                    DialogC25042a.this.f95490a.setVisibility(8);
                    DialogC25042a.this.f95491b.setVisibility(0);
                } else if (v11 == DialogC25042a.this.f95497h) {
                    DialogC25042a.this.f95490a.setVisibility(0);
                    DialogC25042a.this.f95491b.setVisibility(8);
                }
            } else {
                DialogC25042a.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.a$e */
    public interface e {
        /* renamed from: a */
        void mo102477a(VideoItem videoItem);

        /* renamed from: b */
        void mo102478b(SpeedItem speedItem);

        /* renamed from: c */
        void mo102479c(ClarityItem clarityItem);
    }

    public DialogC25042a(@NonNull Context context) {
        super(context);
        this.f95500k = new ArrayList();
        m102678h();
    }

    /* renamed from: j */
    public final void m102680j() {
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
    public final void m102678h() {
        setContentView(C24946R.layout.dialog_setting_more);
        m102680j();
        m102681k();
    }

    /* renamed from: k */
    public final void m102681k() {
        this.f95490a = (RelativeLayout) findViewById(C24946R.id.rlSetting);
        this.f95491b = (RelativeLayout) findViewById(C24946R.id.rlCollection);
        this.f95492c = (ImageView) findViewById(C24946R.id.close);
        this.f95493d = (ImageView) findViewById(C24946R.id.close2);
        RecyclerView recyclerView = (RecyclerView) findViewById(C24946R.id.rv_speed);
        this.f95494e = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView2 = (RecyclerView) findViewById(C24946R.id.rv_clarity);
        this.f95495f = recyclerView2;
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f95496g = (RelativeLayout) findViewById(C24946R.id.click_Collection);
        this.f95497h = (ImageView) findViewById(C24946R.id.back);
        this.f95498i = (TextView) findViewById(C24946R.id.tvTitle);
        RecyclerView recyclerView3 = (RecyclerView) findViewById(C24946R.id.rv_Collection);
        this.f95499j = recyclerView3;
        recyclerView3.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f95492c.setOnClickListener(new d());
        this.f95493d.setOnClickListener(new d());
        this.f95496g.setOnClickListener(new d());
        this.f95497h.setOnClickListener(new d());
        HoriSpeedAdapter horiSpeedAdapter = new HoriSpeedAdapter(getContext());
        horiSpeedAdapter.m102645q(new a());
        horiSpeedAdapter.m102647s(m102679i());
        this.f95494e.setAdapter(horiSpeedAdapter);
        HoriClarityAdapter horiClarityAdapter = new HoriClarityAdapter(getContext(), this.f95500k);
        this.f95501l = horiClarityAdapter;
        horiClarityAdapter.m102632q(new b());
        this.f95495f.setAdapter(this.f95501l);
        VideoCollectionAdapter videoCollectionAdapter = new VideoCollectionAdapter(getContext());
        this.f95502m = videoCollectionAdapter;
        videoCollectionAdapter.m102667r(new c());
        this.f95499j.setAdapter(this.f95502m);
    }

    /* renamed from: l */
    public void m102682l(List<ClarityItem> items, ClarityItem defaultItem) {
        this.f95500k.clear();
        if (items == null) {
            return;
        }
        this.f95500k.addAll(items);
        this.f95501l.m102633r(defaultItem);
        this.f95501l.notifyDataSetChanged();
    }

    /* renamed from: m */
    public void m102683m(List<VideoItem> items) {
        if (items != null) {
            this.f95502m.m102669t(items);
        }
    }

    /* renamed from: n */
    public void m102684n(e mCallback) {
        this.f95503n = mCallback;
    }

    /* renamed from: i */
    public final List<SpeedItem> m102679i() throws Resources.NotFoundException, NumberFormatException {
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

    public DialogC25042a(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        this.f95500k = new ArrayList();
        m102678h();
    }

    public DialogC25042a(@NonNull Context context, boolean cancelable, @Nullable DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f95500k = new ArrayList();
        m102678h();
    }
}
