package com.chaoxing.mobile.chat.p217ui;

import ae.C0133a;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.GridLayoutManager;
import ax.C2815a;
import com.baidu.location.BDLocation;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.chat.widget.FaceToFaceInputView;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.notify.widget.KeyboardView;
import com.chaoxing.mobile.sign.util.LocationUtils;
import com.chaoxing.mobile.study.util.C22672a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.android.material.snackbar.Snackbar;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p20.C38875b;
import p20.C38876c;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceToFaceCreateGroupActivity extends BaseActivity {

    /* renamed from: r */
    public static final int f32185r = 1;

    /* renamed from: s */
    public static final int f32186s = 2;

    /* renamed from: t */
    public static Executor f32187t = C10881c.m41487g();

    /* renamed from: a */
    public TitleBarView f32188a;

    /* renamed from: b */
    public FaceToFaceInputView f32189b;

    /* renamed from: c */
    public TextView f32190c;

    /* renamed from: d */
    public TextView f32191d;

    /* renamed from: e */
    public SwipeRecyclerView f32192e;

    /* renamed from: f */
    public TextView f32193f;

    /* renamed from: g */
    public TextView f32194g;

    /* renamed from: h */
    public KeyboardView f32195h;

    /* renamed from: i */
    public View f32196i;

    /* renamed from: j */
    public View f32197j;

    /* renamed from: k */
    public FaceToFacePersonAdapter f32198k;

    /* renamed from: m */
    public ContactCode f32200m;

    /* renamed from: n */
    public BDLocation f32201n;

    /* renamed from: l */
    public List<ContactPersonInfo> f32199l = new ArrayList();

    /* renamed from: o */
    public boolean f32202o = false;

    /* renamed from: p */
    public Handler f32203p = new HandlerC9645e();

    /* renamed from: q */
    public boolean f32204q = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ContactCode implements Parcelable {
        public static final Parcelable.Creator<ContactCode> CREATOR = new C9640a();
        private String code;
        private String dataKey;
        private int datatype;

        /* renamed from: id */
        private String f32205id;
        private String imCreatorName;
        private int userCount;
        private ArrayList<ContactPersonInfo> userList;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$ContactCode$a */
        public class C9640a implements Parcelable.Creator<ContactCode> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ContactCode createFromParcel(Parcel source) {
                return new ContactCode(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ContactCode[] newArray(int size) {
                return new ContactCode[size];
            }
        }

        public ContactCode() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ContactCode(Parcel in2) {
            this.f32205id = in2.readString();
            this.code = in2.readString();
            this.dataKey = in2.readString();
            this.datatype = in2.readInt();
            this.imCreatorName = in2.readString();
            this.userCount = in2.readInt();
            this.userList = in2.createTypedArrayList(ContactPersonInfo.CREATOR);
        }

        public String getCode() {
            return this.code;
        }

        public String getDataKey() {
            return this.dataKey;
        }

        public int getDatatype() {
            return this.datatype;
        }

        public String getId() {
            return this.f32205id;
        }

        public String getImCreatorName() {
            return this.imCreatorName;
        }

        public int getUserCount() {
            return this.userCount;
        }

        public ArrayList<ContactPersonInfo> getUserList() {
            return this.userList;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public void setDataKey(String dataKey) {
            this.dataKey = dataKey;
        }

        public void setDatatype(int datatype) {
            this.datatype = datatype;
        }

        public void setId(String id2) {
            this.f32205id = id2;
        }

        public void setImCreatorName(String imCreatorName) {
            this.imCreatorName = imCreatorName;
        }

        public void setUserCount(int userCount) {
            this.userCount = userCount;
        }

        public void setUserList(ArrayList<ContactPersonInfo> userList) {
            this.userList = userList;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.f32205id);
            dest.writeString(this.code);
            dest.writeString(this.dataKey);
            dest.writeInt(this.datatype);
            dest.writeString(this.imCreatorName);
            dest.writeInt(this.userCount);
            dest.writeTypedList(this.userList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$a */
    public class C9641a implements InterfaceC40499d<TData<ContactCode>> {
        public C9641a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ContactCode> tData) {
            if (C26119y.m106919e0(FaceToFaceCreateGroupActivity.this)) {
                return;
            }
            if (tData != null && tData.getResult() == 1) {
                FaceToFaceCreateGroupActivity.this.m37149C5(tData.getData());
                FaceToFaceCreateGroupActivity.this.f32203p.sendEmptyMessageDelayed(1, 3000L);
            } else {
                if (C26117w.m106867s(tData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(FaceToFaceCreateGroupActivity.this, tData.getErrorMsg()).m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$b */
    public class C9642b implements InterfaceC40498c<TData<ContactCode>> {

        /* renamed from: a */
        public final /* synthetic */ String f32207a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$b$a */
        public class a extends C2815a<TData<ContactCode>> {
            public a() {
            }
        }

        public C9642b(final String val$url) {
            this.f32207a = val$url;
        }

        /* renamed from: a */
        public TData<ContactCode> m37161a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<ContactCode> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f32207a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<ContactCode> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ContactCode> tDataM37161a = m37161a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM37161a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$c */
    public class C9643c implements InterfaceC40499d<TData<ContactCode>> {
        public C9643c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ContactCode> tData) {
            if (C26119y.m106919e0(FaceToFaceCreateGroupActivity.this)) {
                return;
            }
            if (tData != null && tData.getResult() == 1) {
                FaceToFaceCreateGroupActivity.this.m37153t5(tData.getData().getDataKey());
            } else {
                if (tData == null || C26117w.m106867s(tData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(FaceToFaceCreateGroupActivity.this, tData.getErrorMsg()).m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$d */
    public class C9644d implements InterfaceC40498c<TData<ContactCode>> {

        /* renamed from: a */
        public final /* synthetic */ String f32211a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$d$a */
        public class a extends C2815a<TData<ContactCode>> {
            public a() {
            }
        }

        public C9644d(final String val$url) {
            this.f32211a = val$url;
        }

        /* renamed from: a */
        public TData<ContactCode> m37163a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<ContactCode> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f32211a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<ContactCode> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ContactCode> tDataM37163a = m37163a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM37163a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$e */
    public class HandlerC9645e extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC9645e() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                FaceToFaceCreateGroupActivity.this.m37148A5();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$f */
    public class C9646f implements KeyboardView.InterfaceC19665b {
        public C9646f() {
        }

        @Override // com.chaoxing.mobile.notify.widget.KeyboardView.InterfaceC19665b
        /* renamed from: a */
        public void mo37164a() {
            FaceToFaceCreateGroupActivity.this.f32189b.m38700c();
        }

        @Override // com.chaoxing.mobile.notify.widget.KeyboardView.InterfaceC19665b
        /* renamed from: b */
        public void mo37165b(String inputWord) {
            if (FaceToFaceCreateGroupActivity.this.f32189b.m38698a(inputWord)) {
                FaceToFaceCreateGroupActivity.this.m37154u5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$g */
    public class C9647g implements LocationUtils.InterfaceC22023a {
        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: c */
        public boolean mo37168c() {
            return true;
        }

        public C9647g() {
        }

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: a */
        public void mo37166a(BDLocation location) {
            FaceToFaceCreateGroupActivity.this.f32197j.setVisibility(0);
            if (location.getLocType() == 167) {
                FaceToFaceCreateGroupActivity.this.m37156w5();
            }
        }

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: b */
        public void mo37167b(BDLocation location) {
            if (C26119y.m106919e0(FaceToFaceCreateGroupActivity.this)) {
                return;
            }
            if (location.getLocType() == 62) {
                FaceToFaceCreateGroupActivity.this.m37156w5();
            } else {
                FaceToFaceCreateGroupActivity.this.f32201n = location;
                FaceToFaceCreateGroupActivity.this.m37152s5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$h */
    public class ViewOnClickListenerC9648h implements View.OnClickListener {
        public ViewOnClickListenerC9648h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            try {
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", C6759c.m24570a().getPackageName(), null));
                FaceToFaceCreateGroupActivity.this.startActivityForResult(intent, 2);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$i */
    public class DialogInterfaceOnClickListenerC9649i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9649i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            C22672a.m90860e(FaceToFaceCreateGroupActivity.this, 10500);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$j */
    public class DialogInterfaceOnClickListenerC9650j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9650j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            FaceToFaceCreateGroupActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$k */
    public class C9651k implements InterfaceC40499d<TData<ContactCode>> {
        public C9651k() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ContactCode> tData) {
            if (C26119y.m106919e0(FaceToFaceCreateGroupActivity.this)) {
                return;
            }
            FaceToFaceCreateGroupActivity.this.f32196i.setVisibility(8);
            if (tData != null && tData.getResult() == 1) {
                FaceToFaceCreateGroupActivity.this.m37157z5(tData.getData());
            } else {
                if (tData == null || C26117w.m106867s(tData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(FaceToFaceCreateGroupActivity.this, tData.getErrorMsg()).m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            FaceToFaceCreateGroupActivity.this.f32196i.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$l */
    public class C9652l implements InterfaceC40498c<TData<ContactCode>> {

        /* renamed from: a */
        public final /* synthetic */ String f32220a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$l$a */
        public class a extends C2815a<TData<ContactCode>> {
            public a() {
            }
        }

        public C9652l(final String val$url) {
            this.f32220a = val$url;
        }

        /* renamed from: a */
        public TData<ContactCode> m37170a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<ContactCode> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f32220a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<ContactCode> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ContactCode> tDataM37170a = m37170a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM37170a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupActivity$m */
    public class ViewOnClickListenerC9653m implements View.OnClickListener {
        public ViewOnClickListenerC9653m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FaceToFaceCreateGroupActivity.this.m37151q5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void initView() {
        this.f32188a = (TitleBarView) findViewById(C8207R.id.viewTitleBar);
        this.f32189b = (FaceToFaceInputView) findViewById(C8207R.id.vInput);
        this.f32190c = (TextView) findViewById(C8207R.id.tvDesc);
        this.f32191d = (TextView) findViewById(C8207R.id.tvLable);
        this.f32192e = (SwipeRecyclerView) findViewById(C8207R.id.rv_main);
        this.f32193f = (TextView) findViewById(C8207R.id.tvJoinLable);
        this.f32194g = (TextView) findViewById(C8207R.id.tvJoinGroup);
        this.f32195h = (KeyboardView) findViewById(C8207R.id.vKeyboard);
        this.f32196i = findViewById(C8207R.id.vLoadding);
        this.f32197j = findViewById(C8207R.id.vNotFoundLocation);
    }

    /* renamed from: x5 */
    public static void m37146x5(Activity activity, int request) {
        activity.startActivityForResult(new Intent(activity, (Class<?>) FaceToFaceCreateGroupActivity.class), request);
    }

    /* renamed from: A5 */
    public final void m37148A5() {
        C40496a.m164887c().m31224b(new C9642b(C21883s.m87019d3(this.f32200m.getId(), 1, 9999)), f32187t).mo31205b(new C9641a());
    }

    /* renamed from: C5 */
    public final void m37149C5(ContactCode contactCode) {
        if (contactCode == null) {
            return;
        }
        this.f32200m.setDataKey(contactCode.getDataKey());
        this.f32200m.setDatatype(contactCode.getDatatype());
        this.f32200m.setImCreatorName(contactCode.getImCreatorName());
        ArrayList<ContactPersonInfo> userList = contactCode.getUserList();
        if (userList == null) {
            return;
        }
        this.f32199l.clear();
        this.f32199l.addAll(userList);
        this.f32198k.notifyDataSetChanged();
    }

    /* renamed from: E5 */
    public final void m37150E5() {
        this.f32198k.notifyDataSetChanged();
    }

    /* renamed from: q5 */
    public final void m37151q5() {
        this.f32203p.removeMessages(1);
        C40496a.m164887c().m31224b(new C9644d(C21883s.m87256t0(this.f32200m.getId(), this.f32200m.getDatatype() + "", this.f32200m.getDataKey())), f32187t).mo31205b(new C9643c());
    }

    /* renamed from: s5 */
    public final void m37152s5() {
        if (!this.f32202o || this.f32201n == null) {
            return;
        }
        C40496a.m164887c().m31224b(new C9652l(C21883s.m87196p0(this, this.f32189b.getInputText(), this.f32201n.getLatitude(), this.f32201n.getLongitude())), f32187t).mo31205b(new C9651k());
    }

    /* renamed from: u5 */
    public final void m37154u5() {
        this.f32195h.setVisibility(8);
        this.f32190c.setVisibility(8);
        this.f32202o = true;
        this.f32196i.setVisibility(0);
        m37152s5();
    }

    /* renamed from: w5 */
    public final void m37156w5() {
        if (this.f32204q) {
            this.f32204q = false;
            Snackbar.make(getWindow().getDecorView(), C8207R.string.location_tips, -2).setAction(C8207R.string.camera_no_pression_open_setting, new ViewOnClickListenerC9648h()).show();
        }
    }

    /* renamed from: z5 */
    public final void m37157z5(ContactCode contactCode) {
        this.f32200m = contactCode;
        this.f32191d.setVisibility(0);
        this.f32193f.setVisibility(0);
        this.f32194g.setVisibility(0);
        this.f32192e.setLayoutManager(new GridLayoutManager(this, 5));
        FaceToFacePersonAdapter faceToFacePersonAdapter = new FaceToFacePersonAdapter(this, this.f32199l);
        this.f32198k = faceToFacePersonAdapter;
        this.f32192e.setAdapter(faceToFacePersonAdapter);
        m37149C5(contactCode);
        this.f32194g.setOnClickListener(new ViewOnClickListenerC9653m());
        this.f32203p.sendEmptyMessageDelayed(1, 3000L);
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m37131T4(FaceToFaceCreateGroupActivity faceToFaceCreateGroupActivity, C38875b c38875b) {
        faceToFaceCreateGroupActivity.getClass();
        if (c38875b.f141759b) {
            LocationUtils.m87849g(faceToFaceCreateGroupActivity.getApplicationContext()).m87856l();
        } else if (c38875b.f141760c) {
            C6518a.m23605j(faceToFaceCreateGroupActivity, C8207R.string.public_permission_get_location_failed).m23623s();
            faceToFaceCreateGroupActivity.finish();
        } else {
            C6518a.m23605j(faceToFaceCreateGroupActivity, C8207R.string.public_permission_get_location_failed).m23623s();
            faceToFaceCreateGroupActivity.finish();
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m37132U4(FaceToFaceCreateGroupActivity faceToFaceCreateGroupActivity, C38875b c38875b) {
        faceToFaceCreateGroupActivity.getClass();
        if (c38875b.f141759b) {
            LocationUtils.m87849g(faceToFaceCreateGroupActivity.getApplicationContext()).m87856l();
        } else if (c38875b.f141760c) {
            C6518a.m23605j(faceToFaceCreateGroupActivity, C8207R.string.public_permission_get_location_failed).m23623s();
            faceToFaceCreateGroupActivity.finish();
        } else {
            C6518a.m23605j(faceToFaceCreateGroupActivity, C8207R.string.public_permission_get_location_failed).m23623s();
            faceToFaceCreateGroupActivity.finish();
        }
    }

    /* renamed from: y5 */
    private void m37147y5() {
        if (C22672a.m90856a(this)) {
            if (C22672a.m90859d(this)) {
                LocationUtils.m87849g(getApplicationContext()).m87856l();
                return;
            } else {
                new C38876c(this).m158744r("android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.z2
                    @Override // r40.InterfaceC39432g
                    public final void accept(Object obj) {
                        FaceToFaceCreateGroupActivity.m37132U4(this.f33420a, (C38875b) obj);
                    }
                });
                return;
            }
        }
        new AlertDialog.Builder(this).setMessage(C8207R.string.public_open_gps_tip).setNegativeButton(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC9650j()).setPositiveButton(getResources().getString(C8207R.string.positive), new DialogInterfaceOnClickListenerC9649i()).setCancelable(false).show();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10500) {
            if (C22672a.m90856a(this)) {
                if (C22672a.m90859d(this)) {
                    LocationUtils.m87849g(getApplicationContext()).m87856l();
                    return;
                } else {
                    new C38876c(this).m158744r("android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.a3
                        @Override // r40.InterfaceC39432g
                        public final void accept(Object obj) {
                            FaceToFaceCreateGroupActivity.m37131T4(this.f32963a, (C38875b) obj);
                        }
                    });
                    return;
                }
            }
            C6518a.m23605j(this, C8207R.string.public_permission_get_location_failed).m23623s();
            finish();
            return;
        }
        if (requestCode == 10501) {
            if (C22672a.m90859d(this)) {
                LocationUtils.m87849g(getApplicationContext()).m87856l();
                return;
            } else {
                finish();
                return;
            }
        }
        if (requestCode == 2) {
            m37147y5();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_face_to_face_create_group);
        initView();
        this.f32188a.f36796a.setVisibility(0);
        this.f32188a.f36798c.setText(getString(C8207R.string.face_to_face_create_group));
        this.f32195h.setOnInputChanged(new C9646f());
        m37155v5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f32203p.removeMessages(1);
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
        LocationUtils.m87849g(getApplicationContext()).m87857m();
    }

    /* renamed from: t5 */
    public final void m37153t5(String chatId) {
        if (C26117w.m106867s(chatId)) {
            chatId = this.f32200m.getDataKey();
        }
        if (C26117w.m106867s(chatId)) {
            return;
        }
        EMMessage eMMessageM38346a = C10041z.m38346a();
        eMMessageM38346a.setFrom(AccountManager.m97946E().m97969F().getUid());
        eMMessageM38346a.setTo(chatId);
        C8717g0.m33237I0(eMMessageM38346a);
        Intent intent = new Intent(this, (Class<?>) ChattingActivity.class);
        intent.putExtra("imGroupName", chatId);
        startActivity(intent);
        setResult(-1);
        finish();
    }

    /* renamed from: v5 */
    public final void m37155v5() {
        LocationUtils.m87849g(getApplicationContext()).m87855k(this, new C9647g());
        m37147y5();
    }
}
