package com.chaoxing.mobile.note.p238ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.CropConfig;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.dao.C17329a;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.C18504e;
import com.chaoxing.mobile.note.widget.NoteCreateDialog;
import com.chaoxing.mobile.robot.p247ui.widget.RobotExpandCollapseView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fort.andjni.JniLib;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import dk.C32607e;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1156zg.C41939h;
import p548ek.C32823d;
import p548ek.C32825f;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40499d;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateNoteHeJiActivity extends BaseActivity2 implements View.OnClickListener {

    /* renamed from: E */
    public static final int f63476E = 65329;

    /* renamed from: F */
    public static final int f63477F = 65330;

    /* renamed from: G */
    public static final int f63478G = 1024;

    /* renamed from: H */
    public static final int f63479H = 1080;

    /* renamed from: c */
    public CToolbar f63484c;

    /* renamed from: d */
    public EditText f63485d;

    /* renamed from: e */
    public ImageButton f63486e;

    /* renamed from: f */
    public EditText f63487f;

    /* renamed from: g */
    public ImageButton f63488g;

    /* renamed from: h */
    public LinearLayout f63489h;

    /* renamed from: i */
    public RoundedImageView f63490i;

    /* renamed from: j */
    public View f63491j;

    /* renamed from: k */
    public View f63492k;

    /* renamed from: m */
    public String f63494m;

    /* renamed from: n */
    public NoteBook f63495n;

    /* renamed from: o */
    public boolean f63496o;

    /* renamed from: p */
    public ActionView f63497p;

    /* renamed from: q */
    public AppCompatTextView f63498q;

    /* renamed from: r */
    public ActionView f63499r;

    /* renamed from: s */
    public View f63500s;

    /* renamed from: t */
    public InterfaceC40497b f63501t;

    /* renamed from: u */
    public NoteBook f63502u;

    /* renamed from: v */
    public NoteCreateDialog f63503v;

    /* renamed from: x */
    public int f63505x;

    /* renamed from: y */
    public boolean f63506y;

    /* renamed from: z */
    public boolean f63507z;

    /* renamed from: l */
    public boolean f63493l = false;

    /* renamed from: w */
    public boolean f63504w = false;

    /* renamed from: A */
    public NoteBook f63480A = null;

    /* renamed from: B */
    public C40279a f63481B = null;

    /* renamed from: C */
    public ArrayList<Parcelable> f63482C = new ArrayList<>();

    /* renamed from: D */
    public CToolbar.InterfaceC8173c f63483D = new C17686k();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$a */
    public class C17676a implements Observer<C32518b<TData<NoteBook>>> {
        public C17676a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<NoteBook>> tDataApiResponse) {
            String str;
            TData<NoteBook> tData;
            if (tDataApiResponse.m132375f()) {
                return;
            }
            if (!tDataApiResponse.m132376g() || (tData = tDataApiResponse.f125855c) == null || tData.getResult() != 1) {
                CreateNoteHeJiActivity.this.m69039k6(true);
                CreateNoteHeJiActivity.this.f63500s.setVisibility(8);
                CreateNoteHeJiActivity.this.f63506y = false;
                CreateNoteHeJiActivity createNoteHeJiActivity = CreateNoteHeJiActivity.this;
                if (createNoteHeJiActivity.f63507z) {
                    str = "创建专题失败";
                } else {
                    str = "修改专题失败";
                }
                C6518a.m23606k(createNoteHeJiActivity, str).m23623s();
                return;
            }
            CreateNoteHeJiActivity.this.m69031Z5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$b */
    public class C17677b implements Observer<CallData<Void>> {
        public C17677b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CallData<Void> voidCallData) {
            C17373o.m67576n(CreateNoteHeJiActivity.this.getApplication()).m67592x();
            if (CreateNoteHeJiActivity.this.f63482C != null && !CreateNoteHeJiActivity.this.f63482C.isEmpty()) {
                C17373o.m67576n(CreateNoteHeJiActivity.this.getApplication()).m67591w();
                ArrayList arrayList = new ArrayList();
                Iterator it = CreateNoteHeJiActivity.this.f63482C.iterator();
                while (it.hasNext()) {
                    Parcelable parcelable = (Parcelable) it.next();
                    if (parcelable instanceof Note) {
                        NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote((Note) parcelable);
                        noteInfoConvertFromNote.setNotebookCid(CreateNoteHeJiActivity.this.f63480A.getCid());
                        noteInfoConvertFromNote.setNotebookName(CreateNoteHeJiActivity.this.f63480A.getName());
                        noteInfoConvertFromNote.setOpenedState(CreateNoteHeJiActivity.this.f63480A.getOpenedState());
                        noteInfoConvertFromNote.setParent(CreateNoteHeJiActivity.this.f63495n);
                        arrayList.add(noteInfoConvertFromNote);
                    }
                }
                if (!arrayList.isEmpty()) {
                    EventBus.getDefault().post(new C32607e(arrayList, null));
                }
            }
            CreateNoteHeJiActivity.this.m69039k6(true);
            CreateNoteHeJiActivity.this.f63500s.setVisibility(8);
            CreateNoteHeJiActivity.this.f63506y = false;
            Intent intent = new Intent();
            intent.putExtra("hejiNoteBook", CreateNoteHeJiActivity.this.f63495n);
            intent.putExtra("childNoteBook", CreateNoteHeJiActivity.this.f63480A);
            CreateNoteHeJiActivity.this.setResult(-1, intent);
            CreateNoteHeJiActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$c */
    public class C17678c implements InterfaceC40731c<Void> {
        public C17678c() {
        }

        /* renamed from: a */
        public Void m69043a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17334f.m67173u(CreateNoteHeJiActivity.this.getApplication()).m67189R(CreateNoteHeJiActivity.this.f63495n);
            if (CreateNoteHeJiActivity.this.f63480A != null) {
                C17334f.m67173u(CreateNoteHeJiActivity.this.getApplication()).m67189R(CreateNoteHeJiActivity.this.f63480A);
            }
            if (CreateNoteHeJiActivity.this.f63496o) {
                new C17329a().m67111d(CreateNoteHeJiActivity.this.getApplication(), CreateNoteHeJiActivity.this.f63495n);
                new C15932u().m61540h(CreateNoteHeJiActivity.this.getApplication(), CreateNoteHeJiActivity.this.f63495n);
            }
            CreateNoteHeJiActivity createNoteHeJiActivity = CreateNoteHeJiActivity.this;
            createNoteHeJiActivity.m69032a6(createNoteHeJiActivity.f63480A, CreateNoteHeJiActivity.this.f63495n);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ Void doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM69043a = m69043a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM69043a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$d */
    public class C17679d implements Observer<NoteBook> {
        public C17679d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            CreateNoteHeJiActivity.this.f63502u = noteBook;
            if (CreateNoteHeJiActivity.this.f63502u != null) {
                CreateNoteHeJiActivity.this.f63498q.setText(CreateNoteHeJiActivity.this.f63502u.getName());
            } else {
                CreateNoteHeJiActivity.this.f63498q.setText(CreateNoteHeJiActivity.this.getString(C8207R.string.comment_root_folder));
            }
            if (CreateNoteHeJiActivity.this.f63502u == null || CreateNoteHeJiActivity.this.f63502u.getOpenedState() <= 0) {
                CreateNoteHeJiActivity.this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
            } else {
                CreateNoteHeJiActivity.this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$e */
    public class C17680e implements Observer<CallData<ArrayList<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f63512a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$e$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                CreateNoteHeJiActivity.this.m69036e6(v11);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C17680e(final boolean val$isEmptyLoad) {
            this.f63512a = val$isEmptyLoad;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CallData<ArrayList<NoteBook>> callData) {
            if (callData.isSuccess()) {
                ArrayList<NoteBook> data = callData.getData();
                if (data != null && data.size() > 0) {
                    if (CreateNoteHeJiActivity.this.f63502u != null && CreateNoteHeJiActivity.this.f63502u.getOpenedState() > 0) {
                        CreateNoteHeJiActivity.this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
                    } else {
                        CreateNoteHeJiActivity.this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
                    }
                    CreateNoteHeJiActivity.this.f63498q.setCompoundDrawablePadding(12);
                    CreateNoteHeJiActivity.this.f63498q.setOnClickListener(new a());
                    return;
                }
                if (this.f63512a) {
                    CreateNoteHeJiActivity.this.m69038j6();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$f */
    public class C17681f implements InterfaceC40731c<ArrayList<NoteBook>> {
        public C17681f() {
        }

        /* renamed from: a */
        public ArrayList<NoteBook> m69046a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoteBook> listM67183J = C17334f.m67173u(CreateNoteHeJiActivity.this).m67183J();
            if (listM67183J == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            ArrayList<NoteBook> arrayList = new ArrayList<>(listM67183J);
            if (!arrayList.isEmpty()) {
                NoteBook noteBook = new NoteBook();
                noteBook.setCid("");
                noteBook.setOpenedState(-1);
                noteBook.setName(CreateNoteHeJiActivity.this.getString(C8207R.string.comment_root_folder));
                arrayList.add(0, noteBook);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ ArrayList<NoteBook> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<NoteBook> arrayListM69046a = m69046a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM69046a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$g */
    public class C17682g implements InterfaceC40499d {
        public C17682g() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            CreateNoteHeJiActivity.this.m69030X5(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$h */
    public class C17683h implements NoteCreateDialog.InterfaceC18840m {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$h$a */
        public class a implements C18504e.d {
            public a() {
            }

            @Override // com.chaoxing.mobile.note.p238ui.C18504e.d
            /* renamed from: a */
            public void mo57058a(Group group, boolean success) {
                CreateNoteHeJiActivity.this.f63503v.dismiss();
            }

            @Override // com.chaoxing.mobile.note.p238ui.C18504e.d
            /* renamed from: b */
            public void mo57059b(NoteBook mNoteBook, boolean success) {
                if (success) {
                    CreateNoteHeJiActivity.this.m69039k6(true);
                    CreateNoteHeJiActivity createNoteHeJiActivity = CreateNoteHeJiActivity.this;
                    createNoteHeJiActivity.f63505x = createNoteHeJiActivity.f63499r.getCurrentTextColor();
                    if ("-1".equals(mNoteBook.getCid()) || TextUtils.isEmpty(mNoteBook.getCid())) {
                        CreateNoteHeJiActivity.this.f63502u = null;
                    } else {
                        CreateNoteHeJiActivity.this.f63502u = mNoteBook;
                    }
                    if (CreateNoteHeJiActivity.this.f63495n != null) {
                        if (CreateNoteHeJiActivity.this.f63502u != null) {
                            CreateNoteHeJiActivity.this.f63495n.setPcid(CreateNoteHeJiActivity.this.f63502u.getCid());
                        } else {
                            CreateNoteHeJiActivity.this.f63495n.setPcid("");
                        }
                    }
                    if (CreateNoteHeJiActivity.this.f63502u != null) {
                        CreateNoteHeJiActivity.this.f63498q.setText(CreateNoteHeJiActivity.this.f63502u.getName());
                    } else {
                        CreateNoteHeJiActivity.this.f63498q.setText(CreateNoteHeJiActivity.this.getString(C8207R.string.comment_root_folder));
                    }
                    if (CreateNoteHeJiActivity.this.f63502u == null || CreateNoteHeJiActivity.this.f63502u.getOpenedState() <= 0) {
                        CreateNoteHeJiActivity.this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
                    } else {
                        CreateNoteHeJiActivity.this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
                    }
                }
                CreateNoteHeJiActivity.this.f63503v.dismiss();
            }
        }

        public C17683h() {
        }

        @Override // com.chaoxing.mobile.note.widget.NoteCreateDialog.InterfaceC18840m
        /* renamed from: a */
        public void mo68444a(final ForwardHistory forwardHistory) {
            C18504e.m72610d(CreateNoteHeJiActivity.this, null, forwardHistory, new a(), true);
        }

        @Override // com.chaoxing.mobile.note.widget.NoteCreateDialog.InterfaceC18840m
        /* renamed from: b */
        public void mo68445b() {
            CreateNoteHeJiActivity.this.m69003U5();
        }

        @Override // com.chaoxing.mobile.note.widget.NoteCreateDialog.InterfaceC18840m
        /* renamed from: c */
        public void mo68446c() {
        }

        @Override // com.chaoxing.mobile.note.widget.NoteCreateDialog.InterfaceC18840m
        /* renamed from: d */
        public void mo68447d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$i */
    public class DialogInterfaceOnDismissListenerC17684i implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC17684i() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            if (CreateNoteHeJiActivity.this.f63502u == null || CreateNoteHeJiActivity.this.f63502u.getOpenedState() <= 0) {
                CreateNoteHeJiActivity.this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
            } else {
                CreateNoteHeJiActivity.this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
            }
            CreateNoteHeJiActivity.this.f63498q.setCompoundDrawablePadding(12);
            CreateNoteHeJiActivity.this.f63499r.setText(CreateNoteHeJiActivity.this.getString(C8207R.string.create_group_complete));
            CreateNoteHeJiActivity.this.f63499r.setTextColor(CreateNoteHeJiActivity.this.f63505x);
            CreateNoteHeJiActivity.this.f63503v = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$j */
    public class C17685j implements C40279a.h {
        public C17685j() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (Objects.equals(item, CreateNoteHeJiActivity.this.getString(C8207R.string.take_photo))) {
                CreateNoteHeJiActivity.this.m69014i6();
            } else if (Objects.equals(item, CreateNoteHeJiActivity.this.getString(C8207R.string.choose_local_image))) {
                CreateNoteHeJiActivity.this.m69028T5();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$k */
    public class C17686k implements CToolbar.InterfaceC8173c {
        public C17686k() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CreateNoteHeJiActivity.this.f63497p) {
                CreateNoteHeJiActivity.this.m69004V5();
                CreateNoteHeJiActivity.this.onBackPressed();
            } else if (view == CreateNoteHeJiActivity.this.f63499r) {
                if (C26117w.m106867s(CreateNoteHeJiActivity.this.f63485d.getText().toString().trim())) {
                    C6518a.m23606k(CreateNoteHeJiActivity.this, "专题名称不能为空").m23623s();
                } else if (C26117w.m106867s(CreateNoteHeJiActivity.this.f63487f.getText().toString().trim())) {
                    C6518a.m23606k(CreateNoteHeJiActivity.this, "作者不能为空").m23623s();
                } else {
                    CreateNoteHeJiActivity.this.m69040m6();
                    CreateNoteHeJiActivity.this.m69004V5();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$l */
    public class C17687l implements InterfaceC10351d0 {
        public C17687l() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            CloudDiskFile1 cloudDiskFile1;
            if (result.getStatus() != 1 || (cloudDiskFile1 = (CloudDiskFile1) result.getData()) == null || C33960f.m137127c(cloudDiskFile1.getObjectId()) || !C33960f.m137137m(cloudDiskFile1.getPreviewUrl())) {
                C6518a.m23606k(CreateNoteHeJiActivity.this, "上传封面失败").m23623s();
                CreateNoteHeJiActivity.this.m69039k6(true);
                CreateNoteHeJiActivity.this.f63500s.setVisibility(8);
                CreateNoteHeJiActivity.this.f63506y = false;
                return;
            }
            String str = String.format(cloudDiskFile1.getPreviewUrl() + "?rw=%d&rh=%d&_fileSize=%s&_orientation=1", 200, 200, cloudDiskFile1.getSize());
            C6335d.m22919d().mo22909i("SnapShot", str);
            CreateNoteHeJiActivity.this.f63494m = str;
            CreateNoteHeJiActivity.this.m69027R5();
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteHeJiActivity$m */
    public class C17688m implements TextWatcher {

        /* renamed from: c */
        public static final int f63523c = 1;

        /* renamed from: d */
        public static final int f63524d = 2;

        /* renamed from: a */
        public int f63525a;

        public C17688m(int type) {
            this.f63525a = type;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            int length = s11.length();
            if (length > 0) {
                if (this.f63525a == 2) {
                    CreateNoteHeJiActivity.this.f63488g.setVisibility(0);
                    if (CreateNoteHeJiActivity.this.f63486e.isShown()) {
                        CreateNoteHeJiActivity.this.f63486e.setVisibility(8);
                    }
                    if (length > 16) {
                        CreateNoteHeJiActivity.this.f63487f.setText(s11.subSequence(0, 16));
                        CreateNoteHeJiActivity.this.f63487f.setSelection(16);
                        CreateNoteHeJiActivity createNoteHeJiActivity = CreateNoteHeJiActivity.this;
                        C6518a.m23606k(createNoteHeJiActivity, String.format(createNoteHeJiActivity.getString(C8207R.string.group_interduce_message), 16)).m23623s();
                        return;
                    }
                    return;
                }
                CreateNoteHeJiActivity.this.f63486e.setVisibility(0);
                CreateNoteHeJiActivity.this.m69039k6(true);
                if (CreateNoteHeJiActivity.this.f63488g.isShown()) {
                    CreateNoteHeJiActivity.this.f63488g.setVisibility(8);
                }
                if (length > 50) {
                    CreateNoteHeJiActivity.this.f63485d.setText(s11.subSequence(0, 50));
                    CreateNoteHeJiActivity.this.f63485d.setSelection(50);
                    CreateNoteHeJiActivity createNoteHeJiActivity2 = CreateNoteHeJiActivity.this;
                    C6518a.m23606k(createNoteHeJiActivity2, String.format(createNoteHeJiActivity2.getString(C8207R.string.group_interduce_message), 50)).m23623s();
                    return;
                }
                return;
            }
            if (this.f63525a == 2) {
                CreateNoteHeJiActivity.this.f63488g.setVisibility(8);
            } else {
                CreateNoteHeJiActivity.this.f63486e.setVisibility(8);
                CreateNoteHeJiActivity.this.m69039k6(false);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U5 */
    public void m69003U5() {
        C18504e.m72615i(this, null, "", false);
    }

    /* renamed from: c6 */
    public void m69034c6() {
        this.f63504w = false;
        if (this.f63503v == null) {
            return;
        }
        int[] iArr = new int[2];
        this.f63484c.getLocationOnScreen(iArr);
        this.f63503v.m74322v(0, iArr[1] + this.f63484c.getHeight());
        this.f63505x = this.f63499r.getCurrentTextColor();
        this.f63499r.setText(RobotExpandCollapseView.f80426p);
        this.f63499r.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        View viewInflate = getLayoutInflater().inflate(C8207R.layout.activity_creat_new_heji, (ViewGroup) null);
        this.f63492k = viewInflate;
        setContentView(viewInflate);
        initView();
        m69029W5();
        initData();
        m69005Y5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState, @Nullable PersistableBundle persistentState) {
        JniLib.m107279cV(CreateNoteHeJiActivity.class, this, savedInstanceState, persistentState, 62);
    }

    /* renamed from: Y5 */
    private void m69005Y5() {
        NoteBook noteBook;
        NoteBook noteBook2 = this.f63502u;
        if (noteBook2 != null && (C26117w.m106867s(noteBook2.getCid()) || C26117w.m106852d(this.f63502u.getCid(), "-1"))) {
            this.f63502u = null;
        }
        if (this.f63502u == null && (noteBook = this.f63495n) != null && !C26117w.m106867s(noteBook.getPcid())) {
            C32825f.m133578j().m133594m(getApplicationContext(), this.f63495n.getPcid()).observe(this, new C17679d());
        }
        NoteBook noteBook3 = this.f63502u;
        if (noteBook3 != null) {
            this.f63498q.setText(noteBook3.getName());
        } else {
            this.f63498q.setText(getString(C8207R.string.comment_root_folder));
        }
        NoteBook noteBook4 = this.f63502u;
        if (noteBook4 == null || noteBook4.getOpenedState() <= 0) {
            this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
        } else {
            this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
        }
        m69030X5(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i6 */
    public void m69014i6() {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        JCameraConfig.CutImageConfig cutImageConfig = new JCameraConfig.CutImageConfig();
        cutImageConfig.aspectX = 1;
        cutImageConfig.aspectY = 1;
        cutImageConfig.maxPx = 1080;
        c13697b.m52631f(cutImageConfig);
        c13697b.m52629d(1);
        c13697b.m52641p(257);
        JCameraActivity.m58700j6(this, c13697b.m52626a(), 65329);
    }

    private void initData() {
        NoteBook noteBook = this.f63495n;
        if (noteBook != null) {
            this.f63507z = false;
            if (!C26117w.m106867s(noteBook.getName())) {
                this.f63485d.setText(this.f63495n.getName());
                this.f63485d.setSelection(this.f63495n.getName().length());
            }
            if (!C26117w.m106867s(this.f63495n.getAuthorName())) {
                this.f63487f.setText(this.f63495n.getAuthorName());
                this.f63487f.setSelection(this.f63495n.getAuthorName().length());
            } else if (!C26117w.m106867s(AccountManager.m97946E().m97969F().getName())) {
                this.f63487f.setText(AccountManager.m97946E().m97969F().getName());
                this.f63487f.setSelection(AccountManager.m97946E().m97969F().getName().length());
            }
            m69035d6(this.f63495n.getLogo());
        } else {
            this.f63507z = true;
            if (!C26117w.m106867s(AccountManager.m97946E().m97969F().getName())) {
                this.f63487f.setText(AccountManager.m97946E().m97969F().getName());
                this.f63487f.setSelection(AccountManager.m97946E().m97969F().getName().length());
            }
        }
        this.f63485d.setFocusable(true);
        this.f63485d.requestFocus();
        C8162a.m31305e(this.f63485d);
        this.f63485d.addTextChangedListener(new C17688m(1));
        this.f63487f.addTextChangedListener(new C17688m(2));
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f63484c = cToolbar;
        cToolbar.setOnActionClickListener(this.f63483D);
        this.f63498q = this.f63484c.getTitleView();
        this.f63497p = this.f63484c.getLeftAction();
        ActionView rightAction = this.f63484c.getRightAction();
        this.f63499r = rightAction;
        rightAction.setText(getString(C8207R.string.create_group_complete));
        m69039k6(false);
        this.f63499r.setVisibility(0);
        this.f63485d = (EditText) findViewById(C8207R.id.heji_name);
        this.f63486e = (ImageButton) findViewById(C8207R.id.ibtn_clear);
        this.f63487f = (EditText) findViewById(C8207R.id.editAutor);
        this.f63488g = (ImageButton) findViewById(C8207R.id.authorBtn_clear);
        this.f63489h = (LinearLayout) findViewById(C8207R.id.ll_logo);
        this.f63490i = (RoundedImageView) findViewById(C8207R.id.iv_logo);
        this.f63489h.setOnClickListener(this);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f63500s = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f63486e.setOnClickListener(this);
        this.f63488g.setOnClickListener(this);
    }

    /* renamed from: R5 */
    public final void m69027R5() {
        if (AccountManager.m97946E().m98012c0()) {
            this.f63500s.setVisibility(8);
            this.f63506y = false;
            m69039k6(true);
            return;
        }
        if (this.f63495n == null) {
            NoteBook noteBook = new NoteBook();
            this.f63495n = noteBook;
            noteBook.setCid(UUID.randomUUID().toString());
            this.f63495n.setCreateTime(System.currentTimeMillis());
        }
        if (this.f63507z) {
            NoteBook noteBook2 = new NoteBook();
            this.f63480A = noteBook2;
            noteBook2.setCid(UUID.randomUUID().toString());
            this.f63480A.setPcid(this.f63495n.getCid());
            this.f63480A.setCategory(6);
            this.f63480A.setName(this.f63485d.getText().toString());
            this.f63480A.setAuthorName(this.f63487f.getText().toString());
            this.f63480A.setSort(1.0d);
            this.f63480A.setLogo(this.f63494m);
        }
        NoteBook noteBook3 = this.f63495n;
        NoteBook noteBook4 = this.f63502u;
        noteBook3.setPcid(noteBook4 == null ? "" : noteBook4.getCid());
        this.f63495n.setUpdateTime(System.currentTimeMillis());
        this.f63495n.setCategory(5);
        this.f63495n.setName(this.f63485d.getText().toString());
        this.f63495n.setAuthorName(this.f63487f.getText().toString());
        this.f63495n.setLogo(this.f63494m);
        NoteBook noteBook5 = this.f63502u;
        if (noteBook5 != null) {
            this.f63495n.setCircleGroupIds(noteBook5.getCircleGroupIds());
            this.f63495n.setDeptIds(this.f63502u.getDeptIds());
            this.f63495n.setFriendsGroupIds(this.f63502u.getFriendsGroupIds());
            this.f63495n.setUsersGroupId(this.f63502u.getUsersGroupId());
            this.f63495n.setDisplayable(this.f63502u.getDisplayable());
            this.f63495n.setIntroduce(this.f63502u.getIntroduce());
            this.f63495n.setOperable(this.f63502u.getOperable());
            this.f63495n.setOpenedState(this.f63502u.getOpenedState());
            NoteBook noteBook6 = this.f63480A;
            if (noteBook6 != null) {
                noteBook6.setCircleGroupIds(this.f63502u.getCircleGroupIds());
                this.f63480A.setDeptIds(this.f63502u.getDeptIds());
                this.f63480A.setFriendsGroupIds(this.f63502u.getFriendsGroupIds());
                this.f63480A.setUsersGroupId(this.f63502u.getUsersGroupId());
                this.f63480A.setDisplayable(this.f63502u.getDisplayable());
                this.f63480A.setIntroduce(this.f63502u.getIntroduce());
                this.f63480A.setOperable(this.f63502u.getOperable());
                this.f63480A.setOpenedState(this.f63502u.getOpenedState());
            }
        }
        C32823d.m133542k().m133543c(AccountManager.m97946E().m97969F().getPuid(), this.f63495n.getCid(), this.f63495n.getName(), this.f63495n.getPcid(), this.f63495n.getOpenedState(), this.f63495n.getTop(), this.f63495n.getSort(), this.f63495n.getDeleted(), this.f63495n.getFriendsGroupIds(), this.f63495n.getCircleGroupIds(), this.f63495n.getVersion(), this.f63495n.getIntroduce(), this.f63495n.getUsersGroupId(), this.f63495n.getDeptIds(), this.f63495n.getTag(), this.f63495n.getLogo(), this.f63495n.getAuthorName(), this.f63495n.getCategory() + "").observe(this, new C17676a());
    }

    /* renamed from: X5 */
    public final void m69030X5(boolean isEmptyLoad) {
        C40729a.m165576b(new C17681f()).execute().observe(this, new C17680e(isEmptyLoad));
    }

    /* renamed from: Z5 */
    public final void m69031Z5() {
        C40729a.m165576b(new C17678c()).execute().observe(this, new C17677b());
    }

    /* renamed from: a6 */
    public final void m69032a6(NoteBook childNoteBook, NoteBook hejiNoteBook) throws InterruptedException {
        NoteBook noteBookM67176C;
        NoteBook noteBookM67176C2;
        ArrayList<Parcelable> arrayList = this.f63482C;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator<Parcelable> it = this.f63482C.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof Note) {
                Note note = (Note) next;
                arrayList2.add(note);
                String notebookCid = note.getNotebookCid();
                if (!C26117w.m106867s(notebookCid) && !arrayList3.contains(notebookCid)) {
                    arrayList3.add(notebookCid);
                }
            } else if (next instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) next;
                arrayList4.add(noteBook);
                String pcid = noteBook.getPcid();
                if (!C26117w.m106867s(pcid) && !arrayList5.contains(pcid)) {
                    arrayList5.add(pcid);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (!C26117w.m106867s(str) && (noteBookM67176C2 = C17334f.m67173u(getApplication()).m67176C(str)) != null) {
                    noteBookM67176C2.setCanSync(1);
                    C17334f.m67173u(getApplication()).m67208i0(noteBookM67176C2);
                }
            }
            C17337i.m67293t(getApplication()).m67303N(arrayList2, childNoteBook.getCid());
        }
        if (arrayList4.isEmpty()) {
            return;
        }
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            if (!C26117w.m106867s(str2) && (noteBookM67176C = C17334f.m67173u(getApplication()).m67176C(str2)) != null) {
                noteBookM67176C.setCanSync(1);
                C17334f.m67173u(getApplication()).m67208i0(noteBookM67176C);
            }
        }
        double sort = childNoteBook.getSort();
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            NoteBook noteBook2 = (NoteBook) arrayList4.get(i11);
            noteBook2.setPcid(hejiNoteBook.getCid());
            noteBook2.setOpenedState(hejiNoteBook.getOpenedState());
            noteBook2.setFriendsGroupIds(hejiNoteBook.getFriendsGroupIds());
            noteBook2.setCircleGroupIds(hejiNoteBook.getCircleGroupIds());
            noteBook2.setDeptIds(hejiNoteBook.getDeptIds());
            noteBook2.setUsersGroupId(hejiNoteBook.getUsersGroupId());
            noteBook2.setIntroduce(hejiNoteBook.getIntroduce());
            noteBook2.setTag(hejiNoteBook.getTag());
            noteBook2.setOperable(hejiNoteBook.getOperable());
            noteBook2.setDisplayable(hejiNoteBook.getDisplayable());
            noteBook2.setSort(i11 + sort + 1.0d);
            noteBook2.setCategory(6);
            C17334f.m67173u(getApplication()).m67210j0(noteBook2);
        }
    }

    /* renamed from: e6 */
    public final void m69036e6(View v11) {
        NoteBook noteBook = this.f63502u;
        if (noteBook == null || noteBook.getOpenedState() <= 0) {
            this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
        } else {
            this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
        }
        this.f63498q.setCompoundDrawablePadding(12);
        this.f63504w = true;
        C8162a.m31301a(getCurrentFocus());
        if (this.f63503v == null) {
            this.f63503v = new NoteCreateDialog(this, C8207R.style.StudyTheme_Light_Dialog, null, this);
        }
        this.f63503v.m74317q(false);
        this.f63503v.m74320t(new C17683h());
        NoteCreateDialog noteCreateDialog = this.f63503v;
        NoteBook noteBook2 = this.f63502u;
        noteCreateDialog.m74318r(noteBook2 == null ? "" : noteBook2.getCid());
        this.f63503v.setCanceledOnTouchOutside(true);
        this.f63503v.setOnDismissListener(new DialogInterfaceOnDismissListenerC17684i());
        if (this.f26983b) {
            return;
        }
        m69034c6();
    }

    /* renamed from: g6 */
    public final void m69037g6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BottomItem(getString(C8207R.string.take_photo)));
        arrayList.add(new BottomItem(getString(C8207R.string.choose_local_image)));
        C40279a c40279a = new C40279a();
        this.f63481B = c40279a;
        c40279a.m163557B(this, arrayList, "", false);
        this.f63481B.m163570t(true);
        this.f63481B.m163574x(new C17685j());
        this.f63481B.m163556A(this.f63492k, 17, 0, 0);
    }

    /* renamed from: k6 */
    public final void m69039k6(boolean isClickAble) {
        if (isClickAble) {
            this.f63499r.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
            this.f63499r.setClickable(true);
        } else {
            this.f63499r.setTextColor(getResources().getColor(C25727R.color.color_666666));
            this.f63499r.setClickable(false);
        }
    }

    /* renamed from: m6 */
    public void m69040m6() {
        Uri uriFromFile;
        if (this.f63506y) {
            return;
        }
        m69039k6(false);
        this.f63506y = true;
        this.f63500s.setVisibility(0);
        if (C26117w.m106867s(this.f63494m) || this.f63494m.startsWith("http")) {
            m69027R5();
            return;
        }
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        if (this.f63494m.startsWith("content")) {
            uriFromFile = Uri.parse(this.f63494m);
        } else {
            File file = new File(this.f63494m);
            if (!file.exists()) {
                this.f63494m = "";
                m69027R5();
                return;
            }
            uriFromFile = Uri.fromFile(file);
        }
        C10807b.m41066p().m41068B(uriFromFile, cloudUploadConfig, new C17687l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V5 */
    public void m69004V5() {
        C8162a.m31301a(getCurrentFocus());
    }

    /* renamed from: T5 */
    public final void m69028T5() {
        AlbumSelector.m27593c().m27601d(0).m27604g(1).m27598a(CropConfig.create(true).setAspectRatioX(1).setAspectRatioY(1)).m27606i(AlbumSelector.UriMode.MEDIA).m27609l(this, 65330);
        C41939h.m169691c().m169698j();
    }

    /* renamed from: W5 */
    public final void m69029W5() {
        this.f63495n = (NoteBook) getIntent().getParcelableExtra("noteBook");
        this.f63502u = (NoteBook) getIntent().getParcelableExtra("pNoteBook");
        this.f63496o = getIntent().getBooleanExtra("isAddRecent", false);
        m69033b6(getIntent().getStringExtra("_note_data_holder_id"));
    }

    /* renamed from: b6 */
    public void m69033b6(String holderId) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        if (!TextUtils.isEmpty(holderId) && (dataHolderM31229e = DataHolder.m31229e(holderId, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
            this.f63482C.addAll(selectNoteData);
        }
    }

    /* renamed from: d6 */
    public final void m69035d6(String imagePath) {
        if (C26117w.m106867s(imagePath)) {
            this.f63490i.setImageResource(C8207R.drawable.icon_note_heji_default_logo);
            this.f63494m = "";
        } else {
            if (imagePath.startsWith("file://")) {
                imagePath = imagePath.substring(7);
            }
            this.f63494m = imagePath;
            C26119y.m106942q(this, imagePath, this.f63490i, C8207R.drawable.icon_note_heji_default_logo);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j6 */
    public final void m69038j6() {
        C17373o.m67576n(this).m67593y(new C17682g());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        JCameraResult jCameraResult;
        List<Uri> imageUris;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            if (requestCode != 888) {
                switch (requestCode) {
                    case 65329:
                        if (data != null && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null && jCameraResult.getOptMode() == 1 && (imageUris = jCameraResult.getImageUris()) != null && !imageUris.isEmpty()) {
                            m69039k6(true);
                            m69035d6(imageUris.get(0).toString());
                            break;
                        }
                        break;
                    case 65330:
                        if (resultCode == -1 && data != null) {
                            AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
                            if (!albumResultM27595e.getSelectedList().isEmpty()) {
                                Uri uri = albumResultM27595e.getSelectedList().get(0);
                                m69039k6(true);
                                if (uri != null) {
                                    m69035d6(uri.toString());
                                    break;
                                } else {
                                    m69035d6("");
                                    break;
                                }
                            }
                        }
                        break;
                }
                return;
            }
            if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedNotebooks")) != null && !parcelableArrayListExtra.isEmpty()) {
                NoteBook noteBook = (NoteBook) parcelableArrayListExtra.get(0);
                m69039k6(true);
                this.f63505x = this.f63499r.getCurrentTextColor();
                if (!"-1".equals(noteBook.getCid()) && !C26117w.m106867s(noteBook.getCid())) {
                    this.f63502u = noteBook;
                } else {
                    this.f63502u = null;
                }
                NoteBook noteBook2 = this.f63495n;
                if (noteBook2 != null) {
                    NoteBook noteBook3 = this.f63502u;
                    if (noteBook3 != null) {
                        noteBook2.setPcid(noteBook3.getCid());
                    } else {
                        noteBook2.setPcid("");
                    }
                }
                NoteBook noteBook4 = this.f63502u;
                if (noteBook4 != null) {
                    this.f63498q.setText(noteBook4.getName());
                } else {
                    this.f63498q.setText(getString(C8207R.string.comment_root_folder));
                }
                NoteBook noteBook5 = this.f63502u;
                if (noteBook5 != null && noteBook5.getOpenedState() > 0) {
                    this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
                } else {
                    this.f63498q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
                }
            }
            NoteCreateDialog noteCreateDialog = this.f63503v;
            if (noteCreateDialog != null) {
                noteCreateDialog.dismiss();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C8207R.id.ll_logo || id2 == C8207R.id.group_ivater) {
            m69004V5();
            m69037g6();
        } else if (id2 != C8207R.id.choose_canncel && id2 != C8207R.id.rlMain) {
            if (id2 == C8207R.id.authorBtn_clear) {
                this.f63487f.setText("");
            } else if (id2 == C8207R.id.ibtn_clear) {
                this.f63485d.setText("");
            }
        } else {
            C40279a c40279a = this.f63481B;
            if (c40279a != null && c40279a.m163568r()) {
                this.f63481B.m163563m();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C8162a.m31301a(getCurrentFocus());
        super.onDestroy();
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

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
}
