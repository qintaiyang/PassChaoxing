package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.clouddisk.C10382r;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.clouddisk.viewmodel.CloudBatchViewModel;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm.C35162b;
import m30.InterfaceC37621c;
import n30.InterfaceC37865b;
import n30.InterfaceC37867d;
import org.greenrobot.eventbus.EventBus;
import p741lf.C37452a;
import p741lf.C37453b;
import p741lf.InterfaceC37456e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudBatchEditActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: q */
    public static final int f35342q = 33538;

    /* renamed from: r */
    public static final int f35343r = 33539;

    /* renamed from: s */
    public static final String f35344s = "params";

    /* renamed from: a */
    public CToolbar f35345a;

    /* renamed from: b */
    public SwipeRecyclerView f35346b;

    /* renamed from: c */
    public View f35347c;

    /* renamed from: d */
    public View f35348d;

    /* renamed from: e */
    public TextView f35349e;

    /* renamed from: f */
    public TextView f35350f;

    /* renamed from: g */
    public TextView f35351g;

    /* renamed from: h */
    public TextView f35352h;

    /* renamed from: i */
    public View f35353i;

    /* renamed from: j */
    public CloudBatchEditAdapter f35354j;

    /* renamed from: k */
    public CloudBatchViewModel f35355k;

    /* renamed from: l */
    public InterfaceC37865b f35356l = new C10443d();

    /* renamed from: m */
    public InterfaceC37867d f35357m = new C10444e();

    /* renamed from: n */
    public InterfaceC37621c f35358n = new C10445f();

    /* renamed from: o */
    public CloudBatchEditAdapter.InterfaceC10277f f35359o = new C10446g();

    /* renamed from: p */
    public CToolbar.InterfaceC8173c f35360p = new C10447h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C10439a();
        public String fid;
        public CloudDiskFile1 folder;
        public List<CloudDiskFile1> list;
        public MirrorConfig mirrorConfig;
        public boolean sortable;
        public int yunPanType;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$Params$a */
        public class C10439a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
            this.sortable = true;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params setFid(String fid) {
            this.fid = fid;
            return this;
        }

        public Params setFolder(CloudDiskFile1 folder) {
            this.folder = folder;
            return this;
        }

        public Params setList(List<CloudDiskFile1> list) {
            this.list = list;
            return this;
        }

        public Params setMirrorConfig(MirrorConfig mirrorConfig) {
            this.mirrorConfig = mirrorConfig;
            return this;
        }

        public Params setSortable(boolean sortable) {
            this.sortable = sortable;
            return this;
        }

        public Params setYunPanType(int yunPanType) {
            this.yunPanType = yunPanType;
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeTypedList(this.list);
            parcel.writeParcelable(this.folder, i11);
            parcel.writeInt(this.yunPanType);
            parcel.writeByte(this.sortable ? (byte) 1 : (byte) 0);
            parcel.writeString(this.fid);
            parcel.writeParcelable(this.mirrorConfig, i11);
        }

        public Params(Parcel in2) {
            this.sortable = true;
            this.list = in2.createTypedArrayList(CloudDiskFile1.CREATOR);
            this.folder = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
            this.yunPanType = in2.readInt();
            this.sortable = in2.readByte() != 0;
            this.fid = in2.readString();
            this.mirrorConfig = (MirrorConfig) in2.readParcelable(MirrorConfig.class.getClassLoader());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$a */
    public class RunnableC10440a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC10440a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CloudBatchEditActivity.this.f35353i.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$b */
    public class DialogInterfaceOnClickListenerC10441b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10441b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$c */
    public class DialogInterfaceOnClickListenerC10442c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10442c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CloudBatchEditActivity.this.f35355k.m41245m();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$d */
    public class C10443d implements InterfaceC37865b {
        public C10443d() {
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: a */
        public boolean mo27100a(RecyclerView.ViewHolder srcHolder, RecyclerView.ViewHolder targetHolder) {
            int adapterPosition = srcHolder.getAdapterPosition();
            int adapterPosition2 = targetHolder.getAdapterPosition();
            CloudBatchEditActivity.this.f35355k.m41241c0(adapterPosition, adapterPosition2);
            CloudBatchEditActivity.this.f35354j.notifyItemMoved(adapterPosition, adapterPosition2);
            return true;
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: b */
        public void mo27101b(RecyclerView.ViewHolder srcHolder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$e */
    public class C10444e implements InterfaceC37867d {

        /* renamed from: d */
        public int f35364d;

        @Override // n30.InterfaceC37867d
        /* renamed from: a */
        public void mo27102a(RecyclerView.ViewHolder viewHolder, int actionState) {
            if (actionState == 2) {
                this.f35364d = viewHolder.getAdapterPosition();
            } else if (actionState == 0) {
                CloudBatchEditActivity.this.f35355k.m41242d0(this.f35364d, viewHolder.getAdapterPosition());
            }
        }

        public C10444e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$f */
    public class C10445f implements InterfaceC37621c {
        public C10445f() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            ((CheckBox) view.findViewById(C8207R.id.cb_selector)).setChecked(!r1.isChecked());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$g */
    public class C10446g implements CloudBatchEditAdapter.InterfaceC10277f {
        public C10446g() {
        }

        @Override // com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter.InterfaceC10277f
        /* renamed from: a */
        public boolean mo39254a(CloudDiskFile1 cloudDiskFile) {
            return CloudBatchEditActivity.this.f35355k.m41231T(cloudDiskFile);
        }

        @Override // com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter.InterfaceC10277f
        /* renamed from: b */
        public void mo39255b(RecyclerView.ViewHolder holder) {
            CloudBatchEditActivity.this.f35346b.m131427y(holder);
        }

        @Override // com.chaoxing.mobile.clouddisk.CloudBatchEditAdapter.InterfaceC10277f
        /* renamed from: c */
        public void mo39256c(boolean selected, CloudDiskFile1 cloudDiskFile) {
            CloudBatchEditActivity.this.f35355k.m41238a(selected, cloudDiskFile);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$h */
    public class C10447h implements CToolbar.InterfaceC8173c {
        public C10447h() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CloudBatchEditActivity.this.f35345a.getLeftAction()) {
                CloudBatchEditActivity.this.onBackPressed();
                return;
            }
            if (actionView == CloudBatchEditActivity.this.f35345a.getLeftAction2()) {
                CloudBatchEditActivity.this.f35355k.m41244l();
                CloudBatchEditActivity.this.f35354j.notifyDataSetChanged();
            } else if (actionView == CloudBatchEditActivity.this.f35345a.getRightAction()) {
                CloudBatchEditActivity.this.f35355k.m41239a0();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$i */
    public class DialogInterfaceOnClickListenerC10448i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10448i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CloudBatchEditActivity.this.f35355k.m41246n();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$j */
    public class DialogInterfaceOnClickListenerC10449j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10449j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$k */
    public class C10450k implements Observer<List<DownCloudData>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<DownCloudData> list) {
            if (C33960f.m137141q(list)) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                CloudBatchEditActivity.this.m39893H5(arrayList);
            }
        }

        public C10450k() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$l */
    public class C10451l implements InterfaceC37456e {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f35372a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudBatchEditActivity$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CloudBatchEditActivity.this.f35353i.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C10451l(final ArrayList val$list) {
            this.f35372a = val$list;
        }

        @Override // p741lf.InterfaceC37456e
        /* renamed from: a */
        public void mo39860a() {
            C37453b.m153853k().m153861o(CloudBatchEditActivity.this, this.f35372a);
            CloudBatchEditActivity.this.f35353i.setVisibility(0);
            CloudBatchEditActivity.this.getWeakHandler().postDelayed(new a(), C23470c.f86893b);
        }

        @Override // p741lf.InterfaceC37456e
        /* renamed from: b */
        public void mo39861b() {
        }
    }

    /* renamed from: A5 */
    private void m39870A5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24879v(getResources().getString(C8207R.string.cloud_delete));
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC10441b());
        customerDialog.m24869N(getResources().getString(C8207R.string.f26861ok), new DialogInterfaceOnClickListenerC10442c());
        customerDialog.show();
    }

    /* renamed from: I5 */
    private void m39871I5() {
        this.f35355k.m41219F().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f36296a.m39888x5();
            }
        });
        this.f35355k.m41221H().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f36298a.m39891F5();
            }
        });
        this.f35355k.m41222I().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f36300a.m39890E5();
            }
        });
        this.f35355k.m41216C().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f36301a.m39899y5();
            }
        });
        this.f35355k.m41228P().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudBatchEditActivity.m39878c5(this.f36302a, (Boolean) obj);
            }
        });
        this.f35355k.m41226N().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f36303a.m39889C5();
            }
        });
        this.f35355k.m41225M().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f36304a.m39896t5();
            }
        });
        this.f35355k.m41224L().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f36305a.m39900z5();
            }
        });
        this.f35355k.m41215B().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f36306a.m39894q5((List) obj);
            }
        });
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.titleBar);
        this.f35345a = cToolbar;
        cToolbar.setOnActionClickListener(this.f35360p);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f35347c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f35346b = (SwipeRecyclerView) findViewById(C8207R.id.list_view);
        View viewFindViewById2 = findViewById(C8207R.id.edit_toolbar);
        this.f35348d = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        TextView textView = (TextView) findViewById(C8207R.id.btn_move);
        this.f35349e = textView;
        textView.setOnClickListener(this);
        TextView textView2 = (TextView) findViewById(C8207R.id.btn_delete);
        this.f35350f = textView2;
        textView2.setOnClickListener(this);
        TextView textView3 = (TextView) findViewById(C8207R.id.btn_down);
        this.f35351g = textView3;
        textView3.setOnClickListener(this);
        TextView textView4 = (TextView) findViewById(C8207R.id.btn_share);
        this.f35352h = textView4;
        textView4.setOnClickListener(this);
        View viewFindViewById3 = findViewById(C8207R.id.down_tip_view);
        this.f35353i = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        findViewById(C8207R.id.tv_tip2).setOnClickListener(this);
    }

    /* renamed from: u5 */
    private void m39887u5() {
        CloudBatchEditAdapter cloudBatchEditAdapter = new CloudBatchEditAdapter(this);
        this.f35354j = cloudBatchEditAdapter;
        cloudBatchEditAdapter.m39252y(this.f35355k.m41256x());
        this.f35346b.setAdapter(this.f35354j);
        if (this.f35355k.m41227O()) {
            this.f35354j.m39239M(true);
        } else {
            this.f35354j.m39239M(false);
        }
        this.f35354j.m39230D(this.f35359o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m39888x5() {
        this.f35354j.m39252y(this.f35355k.m41219F().getValue());
        this.f35354j.notifyDataSetChanged();
        EventBus.getDefault().post(new C10382r());
        EventBus.getDefault().post(new C10382r());
    }

    /* renamed from: C5 */
    public final void m39889C5() {
        if (this.f35355k.m41226N().getValue().booleanValue()) {
            this.f35347c.setVisibility(0);
        } else {
            this.f35347c.setVisibility(8);
        }
    }

    /* renamed from: E5 */
    public final void m39890E5() {
        if (this.f35355k.m41222I().getValue().booleanValue()) {
            this.f35348d.setVisibility(8);
            return;
        }
        this.f35348d.setVisibility(0);
        this.f35348d.setBackgroundColor(ContextCompat.getColor(this, C8207R.color.chaoxing_blue));
        if (this.f35355k.m41249q()) {
            this.f35349e.setClickable(true);
            this.f35350f.setClickable(true);
            this.f35349e.setTextColor(ContextCompat.getColor(this, C8207R.color.white));
            this.f35349e.setCompoundDrawablesRelativeWithIntrinsicBounds(0, C8207R.drawable.white_course_resource_move, 0, 0);
            this.f35352h.setTextColor(ContextCompat.getColor(this, C8207R.color.white));
            this.f35352h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, C8207R.drawable.white_course_resource_transfer, 0, 0);
        } else {
            this.f35349e.setClickable(false);
            this.f35350f.setClickable(true);
            this.f35349e.setTextColor(ContextCompat.getColor(this, C8207R.color.color_cccccc));
            this.f35349e.setBackgroundColor(ContextCompat.getColor(this, C8207R.color.color_a6dbff));
            this.f35352h.setBackgroundColor(ContextCompat.getColor(this, C8207R.color.color_a6dbff));
            this.f35349e.setCompoundDrawablesRelativeWithIntrinsicBounds(0, C8207R.drawable.gray_course_resource_move, 0, 0);
            this.f35352h.setTextColor(ContextCompat.getColor(this, C8207R.color.color_cccccc));
            this.f35352h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, C8207R.drawable.gray_course_resource_transfer, 0, 0);
        }
        if (this.f35355k.m41248p()) {
            this.f35351g.setTextColor(ContextCompat.getColor(this, C8207R.color.white));
            this.f35351g.setCompoundDrawablesRelativeWithIntrinsicBounds(0, C8207R.drawable.white_cloud_down, 0, 0);
        } else {
            this.f35351g.setTextColor(ContextCompat.getColor(this, C8207R.color.color_cccccc));
            this.f35351g.setCompoundDrawablesRelativeWithIntrinsicBounds(0, C8207R.drawable.gray_cloud_down, 0, 0);
        }
        this.f35350f.setTextColor(ContextCompat.getColor(this, C8207R.color.white));
        this.f35350f.setCompoundDrawablesRelativeWithIntrinsicBounds(0, C8207R.drawable.white_course_resource_delete, 0, 0);
    }

    /* renamed from: F5 */
    public final void m39891F5() {
        if (this.f35355k.m41221H().getValue().booleanValue()) {
            this.f35345a.getLeftAction2().setText(getString(C25727R.string.public_cancel_select_all));
        } else {
            this.f35345a.getLeftAction2().setText(getString(C25727R.string.public_select_all));
        }
        this.f35345a.getLeftAction2().setTextColor(Color.parseColor(WheelView.f45509w));
        this.f35345a.getLeftAction2().setVisibility(0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("list", (ArrayList) this.f35355k.m41256x());
        setResult(0, intent);
        super.onBackPressed();
    }

    /* renamed from: s5 */
    public final void m39895s5() {
        if (this.f35355k.m41223J().isEmpty()) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) CloudChooseFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("moveList", (ArrayList) this.f35355k.m41223J());
        bundle.putParcelable("parentItem", this.f35355k.m41220G().folder);
        intent.putExtras(bundle);
        startActivityForResult(intent, f35342q);
    }

    /* renamed from: t5 */
    public final void m39896t5() {
        this.f35355k.m41251s();
        ArrayList<Attachment> value = this.f35355k.m41225M().getValue();
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        C13449m.m51821K(this, 0, sourceData, value, f35343r);
    }

    /* renamed from: v5 */
    public final void m39897v5() {
        this.f35346b.setLayoutManager(new LinearLayoutManager(this));
        this.f35346b.setOnItemClickListener(this.f35358n);
        this.f35346b.setOnItemMoveListener(this.f35356l);
        this.f35346b.setOnItemStateChangedListener(this.f35357m);
    }

    /* renamed from: w5 */
    public final void m39898w5() {
        this.f35345a.getTitleView().setText(getResources().getString(C8207R.string.common_batch_edit));
        this.f35345a.getLeftAction2().setText(getString(C25727R.string.public_select_all));
        this.f35345a.getLeftAction2().setVisibility(0);
        this.f35345a.getLeftAction2().setTextColor(Color.parseColor(WheelView.f45509w));
    }

    /* renamed from: y5 */
    public final void m39899y5() {
        if (!this.f35355k.m41216C().getValue().booleanValue()) {
            this.f35345a.getRightAction().setVisibility(8);
            return;
        }
        this.f35345a.getRightAction().setText(getResources().getString(C8207R.string.positive));
        this.f35345a.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
        this.f35345a.getRightAction().setVisibility(0);
    }

    /* renamed from: z5 */
    public final void m39900z5() {
        if (!this.f35355k.m41224L().getValue().booleanValue()) {
            this.f35352h.setTextColor(ContextCompat.getColor(this, C8207R.color.white));
            this.f35352h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, C8207R.drawable.white_course_resource_transfer, 0, 0);
        } else {
            this.f35352h.setTextColor(ContextCompat.getColor(this, C8207R.color.color_cccccc));
            this.f35352h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, C8207R.drawable.gray_course_resource_transfer, 0, 0);
            this.f35352h.setBackgroundColor(ContextCompat.getColor(this, C8207R.color.color_a6dbff));
        }
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m39878c5(CloudBatchEditActivity cloudBatchEditActivity, Boolean bool) {
        cloudBatchEditActivity.getClass();
        if (bool.booleanValue()) {
            EventBus.getDefault().post(new C10382r());
            cloudBatchEditActivity.finish();
        }
    }

    private void init() {
        m39898w5();
        m39897v5();
        m39887u5();
    }

    /* renamed from: G5 */
    public final void m39892G5() {
        if (!C33960f.m137142r(this)) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24879v(getString(C8207R.string.hint));
            double d11 = 0.0d;
            try {
                Iterator<CloudDiskFile1> it = this.f35355k.m41223J().iterator();
                while (it.hasNext()) {
                    d11 += Double.parseDouble(it.next().getSize());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (d11 > 5242880.0d) {
                customerDialog.m24858C(String.format(getString(C8207R.string.net_work_no_wifi_cloud_play), C10849w.m41364a(d11)));
                customerDialog.m24869N(getString(C8207R.string.continuation), new DialogInterfaceOnClickListenerC10448i());
                customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC10449j());
                customerDialog.show();
                return;
            }
            this.f35355k.m41246n();
            return;
        }
        this.f35355k.m41246n();
    }

    /* renamed from: H5 */
    public final void m39893H5(ArrayList<DownCloudData> list) {
        C37453b.m153853k().m153859m(this.f35355k.m41220G().mirrorConfig);
        if (!C37453b.m153853k().m153858l()) {
            C37453b.m153853k().m153854g(this, new C10451l(list));
            return;
        }
        C37453b.m153853k().m153861o(this, list);
        this.f35353i.setVisibility(0);
        getWeakHandler().postDelayed(new RunnableC10440a(), C23470c.f86893b);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 33538) {
            if (resultCode == -1) {
                setResult(-1);
                finish();
                return;
            }
            return;
        }
        if (requestCode == 33539 && resultCode == -1) {
            setResult(-1);
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btn_move) {
            C35162b.m139547c();
            m39895s5();
        } else if (id2 == C8207R.id.btn_delete) {
            m39870A5();
        } else if (id2 == C8207R.id.btn_share) {
            if (this.f35355k.m41250r()) {
                this.f35355k.m41247o();
            } else {
                C6518a.m23606k(this, getString(C8207R.string.cloud_batch_share_tips)).m23623s();
            }
        } else if (id2 == C8207R.id.btn_down) {
            if (this.f35355k.m41248p()) {
                m39892G5();
            }
        } else if (id2 == C8207R.id.tv_tip2) {
            CloudDownCenterActivity.m40207g5(this, "", this.f35355k.m41220G().mirrorConfig);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_cloud_batch_edit);
        Params params = (Params) getIntent().getParcelableExtra("params");
        CloudBatchViewModel cloudBatchViewModel = (CloudBatchViewModel) new ViewModelProvider(this).get(CloudBatchViewModel.class);
        this.f35355k = cloudBatchViewModel;
        cloudBatchViewModel.m41234W(params);
        initView();
        init();
        m39871I5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: q5 */
    public final void m39894q5(List<CloudDiskFile1> list) {
        C37452a.m153829d().m153832c(this, list).observe(this, new C10450k());
    }
}
