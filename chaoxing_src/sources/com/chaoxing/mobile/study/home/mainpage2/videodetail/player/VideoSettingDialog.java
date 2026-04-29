package com.chaoxing.mobile.study.home.mainpage2.videodetail.player;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoSettingDialog;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.SpeedItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoSettingDialog extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f83184a;

    /* renamed from: b */
    public LinearLayout f83185b;

    /* renamed from: c */
    public LinearLayout f83186c;

    /* renamed from: d */
    public ClarityAdapter f83187d;

    /* renamed from: e */
    public InterfaceC22543a f83188e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class ClarityAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public Context f83189a;

        /* renamed from: b */
        public List<ClarityItem> f83190b = new ArrayList();

        /* renamed from: c */
        public String f83191c;

        /* renamed from: d */
        public InterfaceC22540b f83192d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoSettingDialog$ClarityAdapter$b */
        public interface InterfaceC22540b {
            /* renamed from: a */
            void mo90062a(ClarityItem clarityItem);
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoSettingDialog$ClarityAdapter$a */
        public static class C22539a extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f83193a;

            public C22539a(@NonNull View itemView) {
                super(itemView);
                this.f83193a = (TextView) itemView.findViewById(C24946R.id.tvItem);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<ClarityItem> list = this.f83190b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* renamed from: o */
        public void m90059o(List<ClarityItem> clarityItemList) {
            this.f83190b.clear();
            if (clarityItemList != null) {
                this.f83190b.addAll(clarityItemList);
            }
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new C22539a(LayoutInflater.from(this.f83189a).inflate(C8207R.layout.item_main_video_setting_clarity, parent, false));
        }

        /* renamed from: p */
        public void m90060p(InterfaceC22540b onItemClickListener) {
            this.f83192d = onItemClickListener;
        }

        public ClarityAdapter(Context context) {
            this.f83191c = "";
            this.f83189a = context;
            this.f83191c = context.getString(C24946R.string.clarity_HD);
        }

        /* renamed from: n */
        public static /* synthetic */ void m90058n(ClarityAdapter clarityAdapter, String str, ClarityItem clarityItem, View view) {
            clarityAdapter.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (TextUtils.equals(clarityAdapter.f83191c, str)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            clarityAdapter.notifyDataSetChanged();
            InterfaceC22540b interfaceC22540b = clarityAdapter.f83192d;
            if (interfaceC22540b != null) {
                interfaceC22540b.mo90062a(clarityItem);
            }
            clarityAdapter.f83191c = str;
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            C22539a c22539a = (C22539a) holder;
            final ClarityItem clarityItem = this.f83190b.get(position);
            final String clarityString = clarityItem.getClarityString();
            c22539a.f83193a.setText(clarityString);
            if (TextUtils.equals(this.f83191c, clarityString)) {
                c22539a.f83193a.setTextColor(Color.parseColor("#0099ff"));
            } else {
                c22539a.f83193a.setTextColor(-1);
            }
            c22539a.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoSettingDialog.ClarityAdapter.m90058n(this.f83239a, clarityString, clarityItem, view);
                }
            });
        }

        /* renamed from: q */
        public void m90061q(ClarityItem clarityItem) {
            this.f83191c = clarityItem.getClarityString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class SpeedAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public Context f83194a;

        /* renamed from: b */
        public List<SpeedItem> f83195b = new ArrayList();

        /* renamed from: c */
        public int f83196c = 1;

        /* renamed from: d */
        public InterfaceC22541a f83197d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoSettingDialog$SpeedAdapter$a */
        public interface InterfaceC22541a {
            /* renamed from: a */
            void mo90067a(int position, SpeedItem speedItem);
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoSettingDialog$SpeedAdapter$b */
        public static class C22542b extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f83198a;

            public C22542b(@NonNull View itemView) {
                super(itemView);
                this.f83198a = (TextView) itemView.findViewById(C8207R.id.tvItem);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<SpeedItem> list = this.f83195b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* renamed from: o */
        public void m90064o(List<SpeedItem> speedList) {
            this.f83195b.clear();
            if (speedList != null) {
                this.f83195b.addAll(speedList);
            }
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int position) {
            return new C22542b(LayoutInflater.from(this.f83194a).inflate(C8207R.layout.item_main_video_setting_speed, parent, false));
        }

        /* renamed from: p */
        public void m90065p(int lastSpeedPosition) {
            this.f83196c = lastSpeedPosition;
            notifyDataSetChanged();
        }

        /* renamed from: q */
        public void m90066q(InterfaceC22541a onItemClickListener) {
            this.f83197d = onItemClickListener;
        }

        public SpeedAdapter(Context context) {
            this.f83194a = context;
        }

        /* renamed from: n */
        public static /* synthetic */ void m90063n(SpeedAdapter speedAdapter, int i11, int i12, SpeedItem speedItem, View view) {
            speedAdapter.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (speedAdapter.f83196c == i11) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            InterfaceC22541a interfaceC22541a = speedAdapter.f83197d;
            if (interfaceC22541a != null) {
                interfaceC22541a.mo90067a(i12, speedItem);
                speedAdapter.notifyDataSetChanged();
            }
            speedAdapter.f83196c = i11;
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, final int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            C22542b c22542b = (C22542b) holder;
            final SpeedItem speedItem = this.f83195b.get(position);
            c22542b.f83198a.setText(speedItem.getName());
            if (this.f83196c == position) {
                c22542b.f83198a.setTextColor(Color.parseColor("#0099ff"));
            } else {
                c22542b.f83198a.setTextColor(-1);
            }
            c22542b.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoSettingDialog.SpeedAdapter.m90063n(this.f83242a, position, position, speedItem, view);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoSettingDialog$a */
    public interface InterfaceC22543a {
        /* renamed from: a */
        void mo90068a();

        /* renamed from: b */
        void mo90069b(SpeedItem speedItem);

        /* renamed from: c */
        void mo90070c(ClarityItem clarityItem);
    }

    public VideoSettingDialog(@NonNull Context context) {
        super(context);
        m90052d();
    }

    /* renamed from: f */
    public final void m90054f() {
        setCancelable(true);
        setCanceledOnTouchOutside(true);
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

    /* renamed from: a */
    public static /* synthetic */ void m90049a(VideoSettingDialog videoSettingDialog, int i11, SpeedItem speedItem) {
        InterfaceC22543a interfaceC22543a = videoSettingDialog.f83188e;
        if (interfaceC22543a != null) {
            interfaceC22543a.mo90069b(speedItem);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m90050b(VideoSettingDialog videoSettingDialog, ClarityItem clarityItem) {
        InterfaceC22543a interfaceC22543a = videoSettingDialog.f83188e;
        if (interfaceC22543a != null) {
            interfaceC22543a.mo90070c(clarityItem);
        }
    }

    /* renamed from: c */
    public final GradientDrawable m90051c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#000000"));
        float fM23592a = (int) C6514d.m23592a(getContext(), 14.0f);
        gradientDrawable.setCornerRadii(new float[]{fM23592a, fM23592a, fM23592a, fM23592a, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    /* renamed from: d */
    public final void m90052d() {
        setContentView(C8207R.layout.dialog_main_video_setting);
        m90054f();
        m90055g();
    }

    /* renamed from: g */
    public final void m90055g() {
        ((RelativeLayout) findViewById(C8207R.id.rl_container)).setBackground(m90051c());
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_close);
        this.f83184a = imageView;
        imageView.setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.ll_report);
        this.f83185b = linearLayout;
        linearLayout.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rv_speed);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        SpeedAdapter speedAdapter = new SpeedAdapter(getContext());
        speedAdapter.m90066q(new SpeedAdapter.InterfaceC22541a() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.b
            @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoSettingDialog.SpeedAdapter.InterfaceC22541a
            /* renamed from: a */
            public final void mo90067a(int i11, SpeedItem speedItem) {
                VideoSettingDialog.m90049a(this.f83237a, i11, speedItem);
            }
        });
        recyclerView.setAdapter(speedAdapter);
        speedAdapter.m90064o(m90053e());
        this.f83186c = (LinearLayout) findViewById(C8207R.id.ll_clarity);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(C24946R.id.rv_clarity);
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ClarityAdapter clarityAdapter = new ClarityAdapter(getContext());
        this.f83187d = clarityAdapter;
        clarityAdapter.m90060p(new ClarityAdapter.InterfaceC22540b() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.c
            @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoSettingDialog.ClarityAdapter.InterfaceC22540b
            /* renamed from: a */
            public final void mo90062a(ClarityItem clarityItem) {
                VideoSettingDialog.m90050b(this.f83238a, clarityItem);
            }
        });
        recyclerView2.setAdapter(this.f83187d);
    }

    /* renamed from: h */
    public void m90056h(List<ClarityItem> clarityItemList, ClarityItem defaultItem) {
        if (clarityItemList == null || clarityItemList.isEmpty()) {
            this.f83186c.setVisibility(8);
            return;
        }
        if (defaultItem != null) {
            this.f83187d.m90061q(defaultItem);
        }
        this.f83187d.m90059o(clarityItemList);
        this.f83186c.setVisibility(0);
    }

    /* renamed from: i */
    public void m90057i(InterfaceC22543a settingCallback) {
        this.f83188e = settingCallback;
    }

    public VideoSettingDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        m90052d();
    }

    /* renamed from: e */
    public final List<SpeedItem> m90053e() throws Resources.NotFoundException, NumberFormatException {
        String[] stringArray = getContext().getResources().getStringArray(C24946R.array.video_speed_float);
        String[] stringArray2 = getContext().getResources().getStringArray(C24946R.array.video_speed_string);
        if (stringArray.length != stringArray2.length) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < stringArray.length; i11++) {
            arrayList.add(new SpeedItem(stringArray2[i11], Float.parseFloat(stringArray[i11])));
        }
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC22543a interfaceC22543a;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f83184a) {
            dismiss();
        } else if (v11 == this.f83185b && (interfaceC22543a = this.f83188e) != null) {
            interfaceC22543a.mo90068a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public VideoSettingDialog(@NonNull Context context, boolean cancelable, @Nullable DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        m90052d();
    }
}
