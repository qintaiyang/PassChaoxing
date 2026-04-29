package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bw.C3029b;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.C15957v;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAddMemberActivity;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.Response;
import com.chaoxing.mobile.group.dao.C14147i;
import com.chaoxing.mobile.group.p230ui.C15844a2;
import com.chaoxing.mobile.group.p230ui.ViewGroupInfoFooter;
import com.chaoxing.mobile.group.p230ui.ViewGroupInfoHeader;
import com.chaoxing.mobile.group.widget.C16015m;
import com.chaoxing.mobile.group.widget.GroupHead;
import com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;
import p010a9.C0112b;
import p1063wv.C41240a;
import p1135yv.C41774a;
import p1135yv.C41783j;
import p951t.C40111a;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupInfoFragment extends Fragment implements View.OnClickListener {

    /* renamed from: C0 */
    public static final int f51628C0 = 6;

    /* renamed from: P */
    public static final int f51629P = 65329;

    /* renamed from: P0 */
    public static final int f51630P0 = 40;

    /* renamed from: Q */
    public static final int f51631Q = 65330;

    /* renamed from: R */
    public static final int f51632R = 65332;

    /* renamed from: S */
    public static final int f51633S = 1024;

    /* renamed from: T */
    public static final int f51634T = 180;

    /* renamed from: U */
    public static final int f51635U = 65281;

    /* renamed from: V */
    public static final int f51636V = 65297;

    /* renamed from: V0 */
    public static final int f51637V0 = 7;

    /* renamed from: W */
    public static final int f51638W = 65329;

    /* renamed from: W0 */
    public static final int f51639W0 = 8;

    /* renamed from: X */
    public static final int f51640X = 49148;

    /* renamed from: Y */
    public static final int f51641Y = 1;

    /* renamed from: Z */
    public static final int f51642Z = 2;

    /* renamed from: a0 */
    public static final int f51643a0 = 3;

    /* renamed from: b0 */
    public static final int f51644b0 = 4;

    /* renamed from: c0 */
    public static final int f51645c0 = 5;

    /* renamed from: A */
    public int f51646A;

    /* renamed from: B */
    public int f51647B;

    /* renamed from: D */
    public Animation f51649D;

    /* renamed from: E */
    public Animation f51650E;

    /* renamed from: F */
    public PopupWindow f51651F;

    /* renamed from: G */
    public View f51652G;

    /* renamed from: H */
    public File f51653H;

    /* renamed from: I */
    public View f51654I;

    /* renamed from: J */
    public boolean f51655J;

    /* renamed from: K */
    public File f51656K;

    /* renamed from: L */
    public String f51657L;

    /* renamed from: M */
    public C16015m f51658M;

    /* renamed from: N */
    public boolean f51659N;

    /* renamed from: O */
    public View f51660O;

    /* renamed from: d */
    public Activity f51661d;

    /* renamed from: e */
    public LoaderManager f51662e;

    /* renamed from: f */
    public Bundle f51663f;

    /* renamed from: g */
    public Group f51664g;

    /* renamed from: h */
    public View f51665h;

    /* renamed from: i */
    public Button f51666i;

    /* renamed from: j */
    public TextView f51667j;

    /* renamed from: k */
    public Button f51668k;

    /* renamed from: l */
    public ListView f51669l;

    /* renamed from: m */
    public View f51670m;

    /* renamed from: n */
    public RelativeLayout f51671n;

    /* renamed from: o */
    public RelativeLayout f51672o;

    /* renamed from: p */
    public GroupHead f51673p;

    /* renamed from: q */
    public TextView f51674q;

    /* renamed from: r */
    public ViewGroupInfoHeader f51675r;

    /* renamed from: s */
    public ViewGroupInfoFooter f51676s;

    /* renamed from: t */
    public View f51677t;

    /* renamed from: u */
    public View f51678u;

    /* renamed from: v */
    public List<GroupMember> f51679v;

    /* renamed from: w */
    public List<GroupMember[]> f51680w;

    /* renamed from: x */
    public C15844a2 f51681x;

    /* renamed from: y */
    public boolean f51682y;

    /* renamed from: z */
    public GroupAuth f51683z = null;

    /* renamed from: C */
    public C25836a f51648C = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$a */
    public class C14847a extends AnimationAnimationListenerC23400a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                GroupInfoFragment.this.f51651F.dismiss();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14847a() {
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation arg0) {
            GroupInfoFragment.this.f51654I.post(new a());
            GroupInfoFragment.this.f51655J = false;
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            GroupInfoFragment.this.f51655J = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$b */
    public class ViewOnClickListenerC14848b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f51685a;

        public ViewOnClickListenerC14848b(final PopupWindow val$pw) {
            this.f51685a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f51685a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f51685a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$c */
    public class ViewOnClickListenerC14849c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f51687a;

        public ViewOnClickListenerC14849c(final PopupWindow val$pw) {
            this.f51687a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f51687a.dismiss();
            GroupInfoFragment.this.m57466oa(0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$d */
    public class ViewOnClickListenerC14850d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f51689a;

        public ViewOnClickListenerC14850d(final PopupWindow val$pw) {
            this.f51689a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f51689a.dismiss();
            GroupInfoFragment.this.m57466oa(1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$e */
    public class ViewOnClickListenerC14851e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f51691a;

        public ViewOnClickListenerC14851e(final PopupWindow val$pw) {
            this.f51691a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            PopupWindow popupWindow = this.f51691a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f51691a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$f */
    public class ViewOnClickListenerC14852f implements View.OnClickListener {
        public ViewOnClickListenerC14852f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupInfoFragment.this.f51661d.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$g */
    public class C14853g implements C15844a2.f {
        public C14853g() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15844a2.f
        /* renamed from: N */
        public void mo57473N(String delMemberId, int position, int delCount) {
            GroupInfoFragment.this.m57458ba(delMemberId, position);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15844a2.f
        /* renamed from: q */
        public void mo57474q() {
            GroupInfoFragment.this.m57470va();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$h */
    public class ViewOnClickListenerC14854h implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$h$a */
        public class a implements JoinGroupWithDialogHelper.InterfaceC13542d {
            @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
            /* renamed from: d */
            public void mo52174d(Group group, String msg) {
                group.setCheck(0);
                if (C26117w.m106865q(msg)) {
                    msg = GroupInfoFragment.this.getString(C8207R.string.grouplist_apply_send);
                }
                C6518a.m23606k(GroupInfoFragment.this.f51661d, msg).m23623s();
            }

            public a() {
            }

            @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
            /* renamed from: e */
            public void mo52175e(String failedMessage) {
                if (C26117w.m106865q(failedMessage)) {
                    failedMessage = GroupInfoFragment.this.getString(C8207R.string.grouplist_apply_send_failure);
                }
                C6518a.m23606k(GroupInfoFragment.this.f51661d, failedMessage).m23623s();
            }

            @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
            /* renamed from: a */
            public void mo52172a(TData<String> data) {
            }

            @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
            /* renamed from: c */
            public void mo52173c() {
            }

            @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
            public void onRequestStart() {
            }
        }

        public ViewOnClickListenerC14854h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (GroupInfoFragment.this.f51664g.getIsCheck() != 1) {
                GroupInfoFragment.this.m57464la();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("group", GroupInfoFragment.this.f51664g);
            JoinGroupWithDialogHelper joinGroupWithDialogHelperM52169t9 = JoinGroupWithDialogHelper.m52169t9(bundle);
            joinGroupWithDialogHelperM52169t9.m52171v9(new a());
            joinGroupWithDialogHelperM52169t9.show(GroupInfoFragment.this.getFragmentManager(), "tag");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$i */
    public class ViewOnClickListenerC14855i implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$i$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ CustomerDialog f51698a;

            public a(final CustomerDialog val$cd) {
                this.f51698a = val$cd;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                this.f51698a.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$i$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (GroupInfoFragment.this.f51683z == null || GroupInfoFragment.this.f51683z.getDismiss() != 1) {
                    GroupInfoFragment.this.m57443ra();
                } else {
                    GroupInfoFragment.this.m57427ca();
                }
            }
        }

        public ViewOnClickListenerC14855i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CustomerDialog customerDialog = new CustomerDialog(GroupInfoFragment.this.f51661d);
            if (GroupInfoFragment.this.f51683z != null && GroupInfoFragment.this.f51683z.getDismiss() == 1) {
                customerDialog.m24858C(GroupInfoFragment.this.getString(C8207R.string.grouplist_dissolution_group));
            } else {
                customerDialog.m24883z(C8207R.string.topiclist_quite);
            }
            customerDialog.m24864I(GroupInfoFragment.this.getString(C8207R.string.comment_cancle), new a(customerDialog));
            customerDialog.m24869N(GroupInfoFragment.this.getString(C8207R.string.comment_ok), new b());
            customerDialog.show();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$j */
    public class C14856j implements ViewGroupInfoHeader.InterfaceC15783k {
        public C14856j() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoHeader.InterfaceC15783k
        /* renamed from: a */
        public void mo57475a() {
            GroupInfoFragment.this.m57454za(true);
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoHeader.InterfaceC15783k
        /* renamed from: b */
        public void mo57476b() {
            Intent intent = new Intent(GroupInfoFragment.this.f51661d, (Class<?>) GroupAddMemberActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("from", 1);
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, GroupInfoFragment.this.f51664g);
            intent.putExtra("args", bundle);
            GroupInfoFragment.this.startActivityForResult(intent, 65297);
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoHeader.InterfaceC15783k
        /* renamed from: c */
        public void mo57477c() {
            Intent intent = new Intent(GroupInfoFragment.this.f51661d, (Class<?>) GroupQRCodeActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, GroupInfoFragment.this.f51664g);
            intent.putExtra("args", bundle);
            GroupInfoFragment.this.startActivity(intent);
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoHeader.InterfaceC15783k
        /* renamed from: d */
        public void mo57478d() {
            GroupInfoFragment.this.m57467qa();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoHeader.InterfaceC15783k
        /* renamed from: e */
        public void mo57479e(int permission) {
            GroupInfoFragment.this.m57455W9(permission);
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoHeader.InterfaceC15783k
        /* renamed from: f */
        public void mo57480f(Group groupInfo) {
            if (groupInfo == null) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, groupInfo);
            Intent intent = new Intent(GroupInfoFragment.this.f51661d, (Class<?>) GroupNameEditActivity.class);
            intent.putExtra("args", bundle);
            GroupInfoFragment.this.startActivityForResult(intent, 65281);
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoHeader.InterfaceC15783k
        /* renamed from: g */
        public void mo57481g() {
            Intent intent = new Intent(GroupInfoFragment.this.f51661d, (Class<?>) SetGroupAdminActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, GroupInfoFragment.this.f51664g);
            intent.putExtra("args", bundle);
            GroupInfoFragment.this.startActivityForResult(intent, 65329);
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoHeader.InterfaceC15783k
        /* renamed from: q */
        public void mo57482q() {
            GroupInfoFragment.this.m57470va();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$k */
    public class C14857k implements ViewGroupInfoFooter.InterfaceC15772g {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$k$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ CustomerDialog f51703a;

            public a(final CustomerDialog val$cd) {
                this.f51703a = val$cd;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                this.f51703a.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$k$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (GroupInfoFragment.this.f51683z == null || GroupInfoFragment.this.f51683z.getDismiss() != 1) {
                    GroupInfoFragment.this.m57443ra();
                } else {
                    GroupInfoFragment.this.m57427ca();
                }
            }
        }

        public C14857k() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoFooter.InterfaceC15772g
        /* renamed from: a */
        public void mo57483a() {
            CustomerDialog customerDialog = new CustomerDialog(GroupInfoFragment.this.f51661d);
            if (GroupInfoFragment.this.f51683z == null || GroupInfoFragment.this.f51683z.getDismiss() != 1) {
                customerDialog.m24883z(C8207R.string.topiclist_quite);
            } else {
                customerDialog.m24858C("真的要解散小组吗(>﹏<)");
            }
            customerDialog.m24864I(GroupInfoFragment.this.getString(C8207R.string.comment_cancle), new a(customerDialog));
            customerDialog.m24869N(GroupInfoFragment.this.getString(C8207R.string.comment_ok), new b());
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoFooter.InterfaceC15772g
        /* renamed from: b */
        public void mo57484b() {
            GroupInfoFragment.this.m57465ma();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoFooter.InterfaceC15772g
        /* renamed from: c */
        public void mo57485c() {
            GroupInfoFragment.this.m57429ga();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$l */
    public class C14858l extends C41783j {
        public C14858l() {
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View arg1, Bitmap bitmap) {
            if (bitmap != null) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i11 = 1024;
                if (width < 1024 || height < 1024) {
                    if (width > height) {
                        width = height;
                    }
                    i11 = 180;
                    if (width >= 180) {
                        i11 = width;
                    }
                }
                bitmap.recycle();
                GroupInfoFragment.this.m57426aa(imageUri, i11, 65332);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$m */
    public class C14859m extends C41783j {
        public C14859m() {
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                GroupInfoFragment.this.f51675r.setGroupAvatar(loadedImage);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$n */
    public class C14860n implements InterfaceC40499d<Response<Group>> {
        public C14860n() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Response<Group> obj) {
            GroupInfoFragment.this.f51677t.setVisibility(8);
            if (GroupInfoFragment.this.f51658M.f57206c.isCanceled() || obj == null) {
                return;
            }
            if (!obj.isResult()) {
                GroupInfoFragment.this.f51675r.m60976i();
                String msg = obj.getMsg();
                if (C26117w.m106865q(msg)) {
                    msg = GroupInfoFragment.this.f51661d.getString(C8207R.string.message_upload_group_photo_error);
                }
                C6518a.m23606k(GroupInfoFragment.this.f51661d, msg).m23623s();
                return;
            }
            if (obj.getData() != null) {
                GroupInfoFragment.this.f51664g.setLogo_img(obj.getData().getLogo_img());
                if (GroupInfoFragment.this.f51673p != null && GroupInfoFragment.this.f51664g.getLogo_img() != null) {
                    GroupInfoFragment.this.f51673p.setUrl(GroupInfoFragment.this.f51664g.getLogo_img().getLitimg());
                }
            }
            if (obj.getData() != null && obj.getData().getLogo_img() != null) {
                C26119y.m106931k0(new File(GroupInfoFragment.this.f51657L), new File(C3030c.m4697f(obj.getData().getLogo_img().getLitimg())));
            }
            C14183l.m54785a().m54786b();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$o */
    public class C14861o implements LoaderManager.LoaderCallbacks<TData<C15957v>> {

        /* renamed from: a */
        public int f51709a;

        public /* synthetic */ C14861o(GroupInfoFragment groupInfoFragment, int i11, ViewOnClickListenerC14852f viewOnClickListenerC14852f) {
            this(i11);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<C15957v>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 4) {
                return new DepDataLoader(GroupInfoFragment.this.f51661d, args, C15957v.class);
            }
            return null;
        }

        public C14861o(int position) {
            this.f51709a = position;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<C15957v>> loader, TData<C15957v> data) {
            GroupInfoFragment.this.f51662e.destroyLoader(4);
            GroupInfoFragment.this.f51677t.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "删除失败了";
                }
                C6518a.m23606k(GroupInfoFragment.this.f51661d, errorMsg).m23623s();
                return;
            }
            if (GroupInfoFragment.this.f51679v == null || GroupInfoFragment.this.f51679v.isEmpty() || GroupInfoFragment.this.f51679v.size() < this.f51709a + 1) {
                return;
            }
            GroupInfoFragment.this.f51679v.remove(this.f51709a);
            GroupInfoFragment groupInfoFragment = GroupInfoFragment.this;
            groupInfoFragment.m57472xa(groupInfoFragment.f51679v);
            C6518a.m23606k(GroupInfoFragment.this.f51661d, data.getMsg()).m23623s();
            int mem_count = GroupInfoFragment.this.f51664g.getMem_count() - 1;
            GroupInfoFragment.this.f51664g.addS_memcount(-1);
            GroupInfoFragment.this.f51664g.setMem_count(mem_count);
            GroupInfoFragment.this.f51675r.setData(GroupInfoFragment.this.f51664g);
            GroupInfoFragment.this.f51681x.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<C15957v>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$p */
    public class C14862p implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C14862p() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 5) {
                return new DepDataLoader(GroupInfoFragment.this.f51661d, args, String.class);
            }
            return null;
        }

        public /* synthetic */ C14862p(GroupInfoFragment groupInfoFragment, ViewOnClickListenerC14852f viewOnClickListenerC14852f) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            GroupInfoFragment.this.f51662e.destroyLoader(5);
            GroupInfoFragment.this.f51677t.setVisibility(8);
            GroupInfoFragment.this.f51668k.setEnabled(true);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = GroupInfoFragment.this.f51661d.getString(C8207R.string.message_dismiss_group_error);
                }
                C6518a.m23606k(GroupInfoFragment.this.f51661d, errorMsg).m23623s();
                return;
            }
            GroupInfoFragment.this.f51682y = true;
            C14183l.m54785a().m54786b();
            C14147i.m54424l(GroupInfoFragment.this.getActivity(), AccountManager.m97946E().m97969F().getUid()).m54436s(GroupInfoFragment.this.f51664g.getBbsid());
            GroupInfoFragment.this.f51664g.setStatus_join(1);
            GroupInfoFragment.this.f51664g.setMem_count(GroupInfoFragment.this.f51664g.getMem_count() - 1);
            GroupInfoFragment.this.f51664g.addS_memcount(-1);
            C6518a.m23606k(GroupInfoFragment.this.f51661d, data.getMsg()).m23623s();
            GroupInfoFragment groupInfoFragment = GroupInfoFragment.this;
            groupInfoFragment.m57456X9(groupInfoFragment.f51664g);
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isQuit", true);
            intent.putExtra("data", bundle);
            GroupInfoFragment.this.getActivity().setResult(-1, intent);
            GroupInfoFragment.this.getActivity().finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$q */
    public class C14863q implements LoaderManager.LoaderCallbacks<TDataList<GroupMember>> {
        public C14863q() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<GroupMember>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 1) {
                return new DataListLoader(GroupInfoFragment.this.f51661d, args, GroupMember.class, false);
            }
            return null;
        }

        public /* synthetic */ C14863q(GroupInfoFragment groupInfoFragment, ViewOnClickListenerC14852f viewOnClickListenerC14852f) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<GroupMember>> loader, TDataList<GroupMember> data) {
            GroupInfoFragment.this.f51662e.destroyLoader(1);
            GroupInfoFragment.this.f51676s.m60964j();
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = GroupInfoFragment.this.f51661d.getString(C25727R.string.exception_data_get_error);
                }
                C6518a.m23606k(GroupInfoFragment.this.f51661d, errorMsg).m23623s();
                GroupInfoFragment.this.f51676s.m60958d(true);
                return;
            }
            GroupInfoFragment.this.f51646A = data.getData().getAllCount();
            GroupInfoFragment.this.f51647B = data.getData().getPageCount();
            GroupInfoFragment.this.m57452ya(data.getData().getList());
            if (!GroupInfoFragment.this.f51679v.isEmpty()) {
                GroupInfoFragment groupInfoFragment = GroupInfoFragment.this;
                groupInfoFragment.m57472xa(groupInfoFragment.f51679v);
                GroupInfoFragment.this.f51681x.notifyDataSetChanged();
            }
            if (GroupInfoFragment.this.f51679v.isEmpty()) {
                GroupInfoFragment.this.f51676s.m60958d(false);
                GroupInfoFragment.this.f51676s.m60966l("暂无管理员");
            } else if (GroupInfoFragment.this.f51679v.size() >= GroupInfoFragment.this.f51646A) {
                GroupInfoFragment.this.f51676s.m60958d(false);
            } else if (GroupInfoFragment.this.f51647B > ((GroupInfoFragment.this.f51679v.size() - 39) / 40) + 1) {
                GroupInfoFragment.this.f51676s.m60958d(true);
            } else {
                GroupInfoFragment.this.f51676s.m60958d(false);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<GroupMember>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$r */
    public class C14864r implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C14864r() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int i11, Bundle args) {
            if (i11 == 2) {
                return new DepDataLoader(GroupInfoFragment.this.getActivity(), args, String.class);
            }
            return null;
        }

        public /* synthetic */ C14864r(GroupInfoFragment groupInfoFragment, ViewOnClickListenerC14852f viewOnClickListenerC14852f) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> tDataLoader, TData<String> data) {
            GroupInfoFragment.this.f51662e.destroyLoader(2);
            GroupInfoFragment.this.f51677t.setVisibility(8);
            GroupInfoFragment.this.f51668k.setEnabled(true);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加入失败了";
                }
                C6518a.m23606k(GroupInfoFragment.this.f51661d, errorMsg).m23623s();
                return;
            }
            GroupInfoFragment.this.f51682y = true;
            GroupInfoFragment.this.f51664g.setStatus_join(1);
            GroupInfoFragment.this.f51664g.setMem_count(GroupInfoFragment.this.f51664g.getMem_count() + 1);
            GroupInfoFragment.this.f51664g.addS_memcount(1);
            C6518a.m23606k(GroupInfoFragment.this.f51661d, data.getMsg()).m23623s();
            C14183l.m54785a().m54791g(GroupInfoFragment.this.f51664g);
            C14183l.m54785a().m54790f(GroupInfoFragment.this.f51664g);
            GroupInfoFragment.this.f51661d.onBackPressed();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> tDataLoader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$s */
    public class C14865s implements LoaderManager.LoaderCallbacks<TData<Group>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$s$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                GroupInfoFragment.this.m57437na();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C14865s() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<Group>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 6) {
                return new DepDataLoader(GroupInfoFragment.this.f51661d, args, Group.class);
            }
            return null;
        }

        public /* synthetic */ C14865s(GroupInfoFragment groupInfoFragment, ViewOnClickListenerC14852f viewOnClickListenerC14852f) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<Group>> loader, TData<Group> data) {
            GroupInfoFragment.this.f51678u.setVisibility(8);
            GroupInfoFragment.this.f51662e.destroyLoader(6);
            if (data.getResult() != 1) {
                GroupInfoFragment.this.f51660O.setVisibility(0);
                GroupInfoFragment.this.f51660O.setOnClickListener(new a());
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "小组信息获取失败";
                }
                C6518a.m23606k(GroupInfoFragment.this.f51661d, errorMsg).m23623s();
                return;
            }
            Group data2 = data.getData();
            if (GroupInfoFragment.this.f51664g != null && data2 != null) {
                data2.setGroupAuth(GroupInfoFragment.this.f51664g.getGroupAuth());
            }
            GroupInfoFragment.this.f51664g = data2;
            GroupInfoFragment.this.m57468ta();
            GroupInfoFragment.this.f51675r.setData(GroupInfoFragment.this.f51664g);
            GroupInfoFragment.this.f51676s.setQuitGroupBtnState(GroupInfoFragment.this.f51664g);
            GroupInfoFragment.this.f51676s.m60961g(GroupInfoFragment.this.f51664g);
            GroupInfoFragment.this.f51676s.m60967m();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<Group>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$t */
    public final class C14866t implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public int f51716a;

        public C14866t(int check) {
            this.f51716a = check;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            GroupInfoFragment.this.f51677t.setVisibility(8);
            GroupInfoFragment.this.f51662e.destroyLoader(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "验证方式修改失败";
                }
                C6518a.m23606k(GroupInfoFragment.this.f51661d, errorMsg).m23623s();
                return;
            }
            GroupInfoFragment.this.f51664g.setIsCheck(this.f51716a);
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = "验证方式修改成功";
            }
            C6518a.m23606k(GroupInfoFragment.this.f51661d, msg).m23623s();
            GroupInfoFragment.this.f51675r.setData(GroupInfoFragment.this.f51664g);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 8) {
                return new DepDataLoader(GroupInfoFragment.this.f51661d, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$u */
    public class C14867u implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C14867u() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 7) {
                return new DepDataLoader(GroupInfoFragment.this.f51661d, args, String.class);
            }
            return null;
        }

        public /* synthetic */ C14867u(GroupInfoFragment groupInfoFragment, ViewOnClickListenerC14852f viewOnClickListenerC14852f) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            GroupInfoFragment.this.f51662e.destroyLoader(7);
            if (data.getResult() == 1) {
                GroupInfoFragment.this.f51664g.setIsShow(GroupInfoFragment.this.f51664g.getIsShow() == 1 ? 0 : 1);
                C14183l.m54785a().m54788d(GroupInfoFragment.this.f51664g, NotifyFrom.GROUPINFO);
                C6518a.m23606k(GroupInfoFragment.this.f51661d, data.getMsg()).m23623s();
                GroupInfoFragment.this.f51675r.setData(GroupInfoFragment.this.f51664g);
            } else {
                GroupInfoFragment.this.f51675r.setData(GroupInfoFragment.this.f51664g);
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "修改失败了";
                }
                C6518a.m23606k(GroupInfoFragment.this.f51661d, errorMsg).m23623s();
            }
            GroupInfoFragment.this.f51677t.setVisibility(8);
            ((TextView) GroupInfoFragment.this.f51677t.findViewById(C8207R.id.tvLoading)).setText("努力加载中...");
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInfoFragment$v */
    public class C14868v implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C14868v() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 3) {
                return new DepDataLoader(GroupInfoFragment.this.f51661d, args, String.class);
            }
            return null;
        }

        public /* synthetic */ C14868v(GroupInfoFragment groupInfoFragment, ViewOnClickListenerC14852f viewOnClickListenerC14852f) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            GroupInfoFragment.this.f51662e.destroyLoader(3);
            GroupInfoFragment.this.f51677t.setVisibility(8);
            GroupInfoFragment.this.f51668k.setEnabled(true);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = GroupInfoFragment.this.f51661d.getString(C8207R.string.message_quit_group_error);
                }
                C6518a.m23606k(GroupInfoFragment.this.f51661d, errorMsg).m23623s();
                return;
            }
            GroupInfoFragment.this.f51682y = true;
            C14183l.m54785a().m54786b();
            C14147i.m54424l(GroupInfoFragment.this.getActivity(), AccountManager.m97946E().m97969F().getUid()).m54436s(GroupInfoFragment.this.f51664g.getBbsid());
            GroupInfoFragment.this.f51664g.setStatus_join(0);
            GroupInfoFragment.this.f51664g.setMem_count(GroupInfoFragment.this.f51664g.getMem_count() - 1);
            GroupInfoFragment.this.f51664g.addS_memcount(-1);
            C6518a.m23606k(GroupInfoFragment.this.f51661d, data.getMsg()).m23623s();
            GroupInfoFragment groupInfoFragment = GroupInfoFragment.this;
            groupInfoFragment.m57456X9(groupInfoFragment.f51664g);
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isQuit", true);
            intent.putExtra("data", bundle);
            GroupInfoFragment.this.getActivity().setResult(-1, intent);
            GroupInfoFragment.this.getActivity().finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* renamed from: Aa */
    private void m57402Aa() {
        this.f51677t.setVisibility(0);
        this.f51658M = new C16015m(this.f51661d);
        Group group = this.f51664g;
        this.f51658M.m62009d(this, C21883s.m87014cd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f51664g.getBbsid(), this.f51664g.getId()), this.f51657L, new C14860n());
    }

    /* renamed from: Ba */
    private void m57404Ba() {
        if (ContextCompat.checkSelfPermission(this.f51661d, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this.f51661d, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this.f51661d, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
            return;
        }
        File file = new File(C15916q.m61442h(), System.currentTimeMillis() + C19747o.f72588d);
        this.f51653H = file;
        if (!file.getParentFile().exists()) {
            this.f51653H.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(getContext(), C0112b.m560a() + ".appFileProvider", this.f51653H);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 65329);
    }

    /* renamed from: Y9 */
    private ViewGroupInfoFooter m57425Y9() {
        ViewGroupInfoFooter viewGroupInfoFooter = new ViewGroupInfoFooter(this.f51661d);
        viewGroupInfoFooter.m60963i(true);
        viewGroupInfoFooter.setQuitGroupBtnState(this.f51664g);
        viewGroupInfoFooter.m60961g(this.f51664g);
        viewGroupInfoFooter.setGroupInfoFooterListener(new C14857k());
        return viewGroupInfoFooter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ca */
    public void m57427ca() {
        this.f51662e.destroyLoader(5);
        this.f51677t.setVisibility(0);
        this.f51668k.setEnabled(false);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87287v1(AccountManager.m97946E().m97969F().getUid(), this.f51664g.getId()));
        this.f51662e.initLoader(5, bundle, new C14862p(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m57429ga() {
        Intent intent = new Intent(this.f51661d, (Class<?>) GroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f51664g);
        bundle.putInt("intent_from", GroupMemberFragment.f51902L);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, f51640X);
    }

    /* renamed from: ha */
    private void m57430ha() {
        this.f51651F = new PopupWindow(this.f51661d);
        View viewInflate = LayoutInflater.from(this.f51661d).inflate(C8207R.layout.choosemenuview, (ViewGroup) null);
        this.f51652G = viewInflate;
        this.f51654I = viewInflate.findViewById(C8207R.id.menuBtns);
        this.f51651F.setWidth(-1);
        this.f51651F.setHeight(-2);
        this.f51651F.setBackgroundDrawable(new BitmapDrawable());
        this.f51651F.setFocusable(true);
        this.f51651F.setOutsideTouchable(true);
        this.f51651F.setContentView(this.f51652G);
        Button button = (Button) this.f51652G.findViewById(C8207R.id.choose_camera);
        Button button2 = (Button) this.f51652G.findViewById(C8207R.id.choose_pick);
        Button button3 = (Button) this.f51652G.findViewById(C8207R.id.choose_canncel);
        button.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        this.f51654I.setOnClickListener(this);
        this.f51652G.findViewById(C8207R.id.rlMain).setOnClickListener(this);
    }

    private void initView(View view) {
        this.f51665h = view.findViewById(C8207R.id.viewContainer);
        this.f51649D = AnimationUtils.loadAnimation(this.f51661d, C8207R.anim.slide_in_bottom);
        this.f51650E = AnimationUtils.loadAnimation(this.f51661d, C8207R.anim.slide_out_bottom);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f51666i = button;
        button.setOnClickListener(new ViewOnClickListenerC14852f());
        TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f51667j = textView;
        textView.setText(NewGroupInfoFragment.f53231Z0);
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f51668k = button2;
        button2.setTextSize(14.0f);
        m57468ta();
        this.f51671n = (RelativeLayout) view.findViewById(C8207R.id.rlContainer);
        this.f51669l = (ListView) view.findViewById(C8207R.id.lvGroupUser);
        this.f51677t = view.findViewById(C8207R.id.viewLoading);
        this.f51678u = view.findViewById(C8207R.id.viewLoading2);
        this.f51660O = view.findViewById(C8207R.id.viewReload);
        m57430ha();
        ViewGroupInfoHeader viewGroupInfoHeaderM57457Z9 = m57457Z9();
        this.f51675r = viewGroupInfoHeaderM57457Z9;
        this.f51669l.addHeaderView(viewGroupInfoHeaderM57457Z9);
        ViewGroupInfoFooter viewGroupInfoFooterM57425Y9 = m57425Y9();
        this.f51676s = viewGroupInfoFooterM57425Y9;
        this.f51669l.addFooterView(viewGroupInfoFooterM57425Y9);
        this.f51679v = new ArrayList();
        this.f51680w = new ArrayList();
        C15844a2 c15844a2 = new C15844a2(this.f51661d, this.f51680w);
        this.f51681x = c15844a2;
        c15844a2.m61096k(new C14853g());
        C15844a2 c15844a22 = this.f51681x;
        GroupAuth groupAuth = this.f51683z;
        c15844a22.m61095j(groupAuth == null ? 0 : groupAuth.getQuit() | this.f51683z.getDismiss());
        C15844a2 c15844a23 = this.f51681x;
        GroupAuth groupAuth2 = this.f51683z;
        c15844a23.m61092g(groupAuth2 != null ? groupAuth2.getDelMem() : 0);
        this.f51669l.setAdapter((ListAdapter) this.f51681x);
        m57437na();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: na */
    public void m57437na() {
        this.f51662e.destroyLoader(6);
        this.f51660O.setVisibility(8);
        this.f51660O.setOnClickListener(null);
        this.f51678u.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86630C4(this.f51664g.getId(), this.f51664g.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), 256));
        this.f51662e.initLoader(6, bundle, new C14865s(this, null));
    }

    /* renamed from: pa */
    public static GroupInfoFragment m57440pa(Bundle args) {
        GroupInfoFragment groupInfoFragment = new GroupInfoFragment();
        groupInfoFragment.setArguments(args);
        return groupInfoFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ra */
    public void m57443ra() {
        this.f51662e.destroyLoader(3);
        this.f51677t.setVisibility(0);
        this.f51668k.setEnabled(false);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86982ab(AccountManager.m97946E().m97969F().getUid(), this.f51664g.getId(), this.f51664g.getBbsid()));
        this.f51662e.initLoader(3, bundle, new C14868v(this, null));
    }

    /* renamed from: sa */
    private void m57445sa(File file) {
        if (file == null) {
            return;
        }
        this.f51661d.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public void m57452ya(List<GroupMember> data) {
        Iterator<GroupMember> it = this.f51679v.iterator();
        while (it.hasNext()) {
            String uid = it.next().getUid();
            for (int i11 = 0; i11 < data.size(); i11++) {
                if (C26117w.m106852d(uid, data.get(i11).getUid())) {
                    data.remove(i11);
                }
            }
        }
        if (data.isEmpty()) {
            return;
        }
        this.f51679v.addAll(data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: za */
    public void m57454za(boolean show) {
        if (show && !this.f51651F.isShowing()) {
            this.f51651F.showAtLocation(((ViewGroup) this.f51661d.findViewById(R.id.content)).getChildAt(0), 80, 0, 0);
            C6778g.m24682d().m24684b(this.f51651F);
            this.f51654I.startAnimation(this.f51649D);
        } else {
            if (show || !this.f51651F.isShowing() || this.f51655J) {
                return;
            }
            this.f51650E.setAnimationListener(new C14847a());
            this.f51654I.startAnimation(this.f51650E);
        }
    }

    /* renamed from: W9 */
    public final void m57455W9(int permission) {
        this.f51677t.setVisibility(0);
        ((TextView) this.f51677t.findViewById(C8207R.id.tvLoading)).setText(getString(C8207R.string.loading_update_data_tip));
        this.f51662e.destroyLoader(7);
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        Group group = this.f51664g;
        if (group != null) {
            if (TextUtils.isEmpty(group.getBbsid())) {
                arrayList.add(new BasicNameValuePair("circleId", this.f51664g.getId()));
            } else {
                arrayList.add(new BasicNameValuePair("bbsid", this.f51664g.getBbsid()));
            }
        }
        arrayList.add(new BasicNameValuePair("ispublic", permission + ""));
        arrayList.add(new BasicNameValuePair("puid", AccountManager.m97946E().m97969F().getPuid()));
        bundle.putString("url", C21883s.m87179nd(arrayList));
        this.f51662e.initLoader(7, bundle, new C14867u(this, null));
    }

    /* renamed from: Z9 */
    public final ViewGroupInfoHeader m57457Z9() {
        ViewGroupInfoHeader viewGroupInfoHeader = new ViewGroupInfoHeader(this.f51661d);
        viewGroupInfoHeader.setGroupInfoHeaderListener(new C14856j());
        return viewGroupInfoHeader;
    }

    /* renamed from: ba */
    public final void m57458ba(String delMemberId, int position) {
        this.f51662e.destroyLoader(4);
        this.f51677t.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86775M0(this.f51664g.getId(), AccountManager.m97946E().m97969F().getUid(), delMemberId));
        this.f51662e.initLoader(4, bundle, new C14861o(this, position, null));
    }

    /* renamed from: ea */
    public Group m57459ea() {
        return this.f51664g;
    }

    /* renamed from: fa */
    public final void m57460fa() {
        this.f51662e.destroyLoader(1);
        String strM86665E9 = C21883s.m86665E9(this.f51664g.getId(), this.f51664g.getBbsid(), AccountManager.m97946E().m97969F().getUid(), 1, (this.f51679v.size() / 40) + 1, 40);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86665E9);
        this.f51662e.initLoader(1, bundle, new C14863q(this, null));
    }

    /* renamed from: ia */
    public boolean m57461ia() {
        return this.f51682y;
    }

    /* renamed from: ja */
    public boolean m57462ja() {
        return this.f51659N;
    }

    /* renamed from: ka */
    public boolean m57463ka() {
        View view = this.f51670m;
        return view != null && view.getVisibility() == 0;
    }

    /* renamed from: la */
    public final void m57464la() {
        this.f51662e.destroyLoader(2);
        this.f51677t.setVisibility(0);
        this.f51668k.setEnabled(false);
        Bundle bundle = new Bundle();
        Group group = this.f51664g;
        bundle.putString("url", C21883s.m86896U9(AccountManager.m97946E().m97969F().getPuid(), this.f51664g.getId(), (group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f51664g.getBbsid()));
        this.f51662e.initLoader(2, bundle, new C14864r(this, null));
    }

    /* renamed from: ma */
    public final void m57465ma() {
        this.f51662e.destroyLoader(1);
        String strM87335y4 = C21883s.m87335y4(this.f51664g.getId(), AccountManager.m97946E().m97969F().getUid(), (this.f51679v.size() / 40) + 1, 40);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM87335y4);
        this.f51662e.initLoader(1, bundle, new C14863q(this, null));
    }

    /* renamed from: oa */
    public final void m57466oa(int check) {
        this.f51662e.destroyLoader(8);
        this.f51677t.setVisibility(0);
        Bundle bundle = new Bundle();
        Group group = this.f51664g;
        bundle.putString("url", C21883s.m87041ea((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f51664g.getBbsid(), this.f51664g.getId(), check));
        this.f51662e.initLoader(8, bundle, new C14866t(check));
    }

    /* renamed from: qa */
    public final void m57467qa() {
        View viewInflate = LayoutInflater.from(this.f51661d).inflate(C8207R.layout.pw_authentication_selector, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(C8207R.color.transparent)));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        viewInflate.findViewById(C8207R.id.viewContainer).setOnClickListener(new ViewOnClickListenerC14848b(popupWindow));
        popupWindow.showAtLocation(this.f51665h, 17, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
        Button button = (Button) viewInflate.findViewById(C8207R.id.btnNotValidate);
        if (this.f51664g.getIsCheck() == 0) {
            button.setText("√  允许任何人加入");
        } else {
            button.setText("允许任何人加入");
        }
        button.setOnClickListener(new ViewOnClickListenerC14849c(popupWindow));
        Button button2 = (Button) viewInflate.findViewById(C8207R.id.btnValidate);
        if (this.f51664g.getIsCheck() == 1) {
            button2.setText("√  需要身份验证");
        } else {
            button2.setText("需要身份验证");
        }
        button2.setOnClickListener(new ViewOnClickListenerC14850d(popupWindow));
        ((Button) viewInflate.findViewById(C8207R.id.btnCancel)).setOnClickListener(new ViewOnClickListenerC14851e(popupWindow));
    }

    /* renamed from: ta */
    public final void m57468ta() {
        GroupAuth groupAuth = this.f51664g.getGroupAuth();
        this.f51683z = groupAuth;
        if (groupAuth == null) {
            this.f51668k.setVisibility(8);
            return;
        }
        if (this.f51664g.getStatus_join() != 1 && this.f51683z.getJoin() == 1) {
            this.f51668k.setText(getString(C8207R.string.grouplist_join));
            this.f51668k.setTextColor(Color.parseColor("#FF0099FF"));
            this.f51668k.setVisibility(0);
            this.f51668k.setOnClickListener(new ViewOnClickListenerC14854h());
            return;
        }
        if (this.f51664g.getStatus_join() != 0 || this.f51683z.getQuit() != 1) {
            this.f51668k.setVisibility(8);
            return;
        }
        GroupAuth groupAuth2 = this.f51683z;
        if (groupAuth2 == null || groupAuth2.getDismiss() != 1) {
            this.f51668k.setText(getString(C8207R.string.grouplist_Quit));
        } else {
            this.f51668k.setText(getString(C8207R.string.grouplist_Dismiss));
        }
        this.f51668k.setTextColor(Color.parseColor("#FF999999"));
        this.f51668k.setVisibility(0);
        this.f51668k.setOnClickListener(new ViewOnClickListenerC14855i());
        this.f51668k.setVisibility(8);
    }

    /* renamed from: ua */
    public void m57469ua(boolean dataChanged) {
        this.f51682y = dataChanged;
    }

    /* renamed from: va */
    public void m57470va() {
        boolean z11 = this.f51659N;
        this.f51659N = !z11;
        this.f51675r.setBtnInvitEnableState(z11);
        this.f51681x.m61093h(this.f51659N);
        this.f51681x.notifyDataSetChanged();
    }

    /* renamed from: wa */
    public void m57471wa(boolean isVisible) {
        View view = this.f51670m;
        if (view != null) {
            view.setVisibility(isVisible ? 0 : 8);
        }
    }

    /* renamed from: xa */
    public final void m57472xa(List<GroupMember> sourceList) {
        int i11;
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        while (i12 < this.f51679v.size()) {
            GroupMember[] groupMemberArr = new GroupMember[4];
            int i13 = i12;
            int i14 = 0;
            while (true) {
                i11 = i12 + 4;
                if (i13 >= i11 || i13 >= sourceList.size()) {
                    break;
                }
                groupMemberArr[i14] = this.f51679v.get(i13);
                i13++;
                i14++;
            }
            arrayList.add(groupMemberArr);
            i12 = i11;
        }
        this.f51680w.clear();
        this.f51680w.addAll(arrayList);
        arrayList.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m57426aa(String imageUri, int targetPx, int requestCode) {
        String strM57428da = m57428da();
        if (strM57428da == null) {
            C6518a.m23606k(this.f51661d, getString(C8207R.string.no_sdcard)).m23623s();
            return;
        }
        this.f51656K = new File(strM57428da, System.currentTimeMillis() + C19747o.f72588d);
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(Uri.parse(imageUri), "image/*");
        intent.putExtra(C41240a.f149741d, C40111a.f146200j);
        intent.putExtra(C41240a.f149743f, 1);
        intent.putExtra(C41240a.f149744g, 1);
        intent.putExtra("outputX", targetPx);
        intent.putExtra("outputY", targetPx);
        intent.putExtra("scale", true);
        intent.putExtra("return-data", false);
        intent.putExtra("output", Uri.fromFile(this.f51656K));
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        startActivityForResult(intent, requestCode);
    }

    /* renamed from: da */
    private String m57428da() {
        File fileM4686e = C3029b.m4691j().m4686e("images");
        if (!fileM4686e.exists()) {
            fileM4686e.mkdirs();
        }
        return fileM4686e.toString();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        Uri data2;
        Uri uriFromFile;
        boolean z11;
        Group group;
        Group group2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65281 && data != null) {
            Bundle bundleExtra = data.getBundleExtra("args");
            if (bundleExtra != null && (group2 = (Group) bundleExtra.getParcelable(CreateTopicActivityNew.f51311b1)) != null) {
                this.f51664g = group2;
                this.f51675r.setData(group2);
                TextView textView = this.f51674q;
                if (textView != null) {
                    textView.setText(this.f51664g.getName());
                }
                return;
            }
            return;
        }
        boolean z12 = true;
        if (requestCode == 65297) {
            if (data != null) {
                Bundle bundleExtra2 = data.getBundleExtra("args");
                if (bundleExtra2 != null) {
                    group = (Group) bundleExtra2.getParcelable(CreateTopicActivityNew.f51311b1);
                } else {
                    group = null;
                }
                if (group == null) {
                    C6518a.m23606k(this.f51661d, "邀请失败了").m23623s();
                    return;
                }
                this.f51664g = group;
                this.f51675r.setData(group);
                this.f51681x.notifyDataSetChanged();
                this.f51676s.m60958d(true);
                this.f51676s.m60967m();
                return;
            }
            return;
        }
        if (requestCode == 65329 && resultCode == -1) {
            this.f51679v.clear();
            m57465ma();
        }
        if (requestCode == 49148 && resultCode == -1) {
            if (data != null) {
                Bundle bundleExtra3 = data.getBundleExtra("args");
                int i11 = bundleExtra3.getInt("member_count", this.f51664g.getMem_count());
                String string = bundleExtra3.getString("s_member_count", this.f51664g.getS_memCount());
                List list = (List) bundleExtra3.getSerializable("delMembers");
                List list2 = (List) bundleExtra3.getSerializable("setAdminMembers");
                if (i11 != this.f51664g.getMem_count()) {
                    this.f51664g.setMem_count(i11);
                    this.f51664g.setS_memCount(string);
                    this.f51676s.m60961g(this.f51664g);
                }
                if (list != null && !list.isEmpty()) {
                    z11 = false;
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        int i13 = 0;
                        while (true) {
                            if (i13 >= this.f51679v.size()) {
                                break;
                            }
                            if (((GroupMember) list.get(i12)).getUid().equals(this.f51679v.get(i13).getUid())) {
                                this.f51679v.remove(i13);
                                z11 = true;
                                break;
                            }
                            i13++;
                        }
                    }
                } else {
                    z11 = false;
                }
                if (list2 != null && !list2.isEmpty()) {
                    for (int i14 = 0; i14 < list2.size(); i14++) {
                        if (((GroupMember) list2.get(i14)).getManager() == 1) {
                            int i15 = 0;
                            while (true) {
                                if (i15 < this.f51679v.size()) {
                                    if (((GroupMember) list2.get(i14)).getUid().equals(this.f51679v.get(i15).getUid())) {
                                        break;
                                    } else {
                                        i15++;
                                    }
                                } else {
                                    this.f51679v.add((GroupMember) list2.get(i14));
                                    break;
                                }
                            }
                        } else if (((GroupMember) list2.get(i14)).getManager() == 0) {
                            int i16 = 0;
                            while (true) {
                                if (i16 >= this.f51679v.size()) {
                                    break;
                                }
                                if (((GroupMember) list2.get(i14)).getUid().equals(this.f51679v.get(i16).getUid())) {
                                    this.f51679v.remove(i16);
                                    break;
                                }
                                i16++;
                            }
                        }
                    }
                } else {
                    z12 = z11;
                }
                if (z12) {
                    m57472xa(this.f51679v);
                    this.f51681x.notifyDataSetChanged();
                    return;
                }
                return;
            }
            return;
        }
        switch (requestCode) {
            case 65329:
                File file = this.f51653H;
                if (file != null && file.exists()) {
                    m57426aa(Uri.fromFile(this.f51653H).toString(), 1024, 65332);
                    break;
                }
                break;
            case 65330:
                if (data != null && (data2 = data.getData()) != null) {
                    this.f51648C.m105604i(data2.toString(), new C41774a.b().m169018m(false).m169019n(false).m169017l(), new C14858l());
                    break;
                }
                break;
            case 65332:
                if (data != null && (uriFromFile = Uri.fromFile(this.f51656K)) != null) {
                    String string2 = uriFromFile.toString();
                    if (string2.startsWith(CommonUtility.PREFIX_URI)) {
                        String[] strArr = {"_data"};
                        Cursor cursorQuery = this.f51661d.getContentResolver().query(Uri.parse(string2), strArr, null, null, null);
                        if (cursorQuery != null) {
                            if (cursorQuery.moveToFirst()) {
                                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                                cursorQuery.moveToFirst();
                                string2 = cursorQuery.getString(columnIndexOrThrow);
                            }
                            cursorQuery.close();
                        }
                    } else if (string2.startsWith("file://")) {
                        string2 = string2.substring(7);
                    }
                    if (string2 != null && !string2.trim().equals("")) {
                        this.f51657L = string2;
                        this.f51648C.m105607l(Uri.fromFile(new File(this.f51657L)).toString(), new C14859m());
                        m57402Aa();
                        break;
                    } else {
                        Activity activity = this.f51661d;
                        C6518a.m23606k(activity, activity.getString(C8207R.string.message_upload_group_photo_error)).m23623s();
                        break;
                    }
                }
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f51661d = activity;
        this.f51662e = getLoaderManager();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C8207R.id.choose_camera) {
            m57404Ba();
            m57454za(false);
        } else if (id2 == C8207R.id.choose_pick) {
            startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), 65330);
            m57454za(false);
        } else if (id2 == C8207R.id.choose_canncel || id2 == C8207R.id.rlMain) {
            m57454za(false);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            this.f51661d.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        Bundle arguments = getArguments();
        this.f51663f = arguments;
        if (arguments == null) {
            C6518a.m23606k(this.f51661d, "获取小组信息失败").m23623s();
            this.f51661d.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        Group group = (Group) arguments.getParcelable(CreateTopicActivityNew.f51311b1);
        this.f51664g = group;
        if (group == null) {
            C6518a.m23606k(this.f51661d, "获取小组信息失败").m23623s();
            this.f51661d.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_group_info, container, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    /* renamed from: X9 */
    public final void m57456X9(Group group) {
    }
}
