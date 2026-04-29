package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bw.C3029b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.C15957v;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAddMemberActivity;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.dao.C14147i;
import com.chaoxing.mobile.group.p230ui.C15917q0;
import com.chaoxing.mobile.group.p230ui.FooterGroupProfile;
import com.chaoxing.mobile.group.p230ui.HeaderGroupProfile;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SlideListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jm.C35164d;
import org.json.JSONObject;
import p010a9.C0112b;
import p1063wv.C41240a;
import p1135yv.C41774a;
import p1135yv.C41783j;
import p509d9.InterfaceC32467c;
import p790ns.C38006a;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NewGroupInfoFragment extends BaseFragment implements InterfaceC32467c {

    /* renamed from: C0 */
    public static final int f53209C0 = 61414;

    /* renamed from: K */
    public static final int f53210K = 65440;

    /* renamed from: L */
    public static final int f53211L = 65441;

    /* renamed from: M */
    public static final int f53212M = 65442;

    /* renamed from: N */
    public static final int f53213N = 65443;

    /* renamed from: O */
    public static final int f53214O = 65444;

    /* renamed from: P */
    public static final int f53215P = 65445;

    /* renamed from: P0 */
    public static final int f53216P0 = 61415;

    /* renamed from: Q */
    public static final int f53217Q = 65446;

    /* renamed from: R */
    public static final int f53218R = 65447;

    /* renamed from: S */
    public static final int f53219S = 65448;

    /* renamed from: T */
    public static final int f53220T = 65449;

    /* renamed from: U */
    public static final int f53221U = 65456;

    /* renamed from: V */
    public static final int f53222V = 65457;

    /* renamed from: V0 */
    public static final int f53223V0 = 61416;

    /* renamed from: W */
    public static final int f53224W = 65458;

    /* renamed from: W0 */
    public static final int f53225W0 = 61417;

    /* renamed from: X */
    public static final int f53226X = 61424;

    /* renamed from: X0 */
    public static final int f53227X0 = 61424;

    /* renamed from: Y */
    public static final int f53228Y = 61425;

    /* renamed from: Y0 */
    public static final int f53229Y0 = 61434;

    /* renamed from: Z */
    public static final int f53230Z = 61426;

    /* renamed from: Z0 */
    public static final String f53231Z0 = "小组信息";

    /* renamed from: a0 */
    public static final int f53232a0 = 61412;

    /* renamed from: a1 */
    public static final String f53233a1 = "添加成员";

    /* renamed from: b0 */
    public static final int f53234b0 = 61408;

    /* renamed from: b1 */
    public static final String f53235b1 = "解散小组";

    /* renamed from: c0 */
    public static final int f53236c0 = 61413;

    /* renamed from: c1 */
    public static final int f53237c1 = 1024;

    /* renamed from: d1 */
    public static final int f53238d1 = 180;

    /* renamed from: e1 */
    public static final int f53239e1 = 1;

    /* renamed from: f1 */
    public static final int f53240f1 = 1;

    /* renamed from: g1 */
    public static final int f53241g1 = 0;

    /* renamed from: A */
    public int f53242A;

    /* renamed from: B */
    public String f53243B;

    /* renamed from: D */
    public File f53245D;

    /* renamed from: E */
    public File f53246E;

    /* renamed from: F */
    public String f53247F;

    /* renamed from: G */
    public String f53248G;

    /* renamed from: H */
    public int f53249H;

    /* renamed from: J */
    public C21127j f53251J;

    /* renamed from: f */
    public int f53253f;

    /* renamed from: g */
    public int f53254g;

    /* renamed from: h */
    public Activity f53255h;

    /* renamed from: i */
    public Group f53256i;

    /* renamed from: j */
    public GroupAuth f53257j;

    /* renamed from: k */
    public HeaderGroupProfile f53258k;

    /* renamed from: l */
    public FooterGroupProfile f53259l;

    /* renamed from: m */
    public View f53260m;

    /* renamed from: n */
    public Button f53261n;

    /* renamed from: o */
    public TextView f53262o;

    /* renamed from: p */
    public Button f53263p;

    /* renamed from: q */
    public SlideListView f53264q;

    /* renamed from: r */
    public View f53265r;

    /* renamed from: s */
    public View f53266s;

    /* renamed from: t */
    public View f53267t;

    /* renamed from: u */
    public LoaderManager f53268u;

    /* renamed from: v */
    public Button f53269v;

    /* renamed from: y */
    public C15917q0 f53272y;

    /* renamed from: z */
    public boolean f53273z;

    /* renamed from: e */
    public int f53252e = 5;

    /* renamed from: w */
    public List<GroupMember> f53270w = new ArrayList();

    /* renamed from: x */
    public List<GroupMember> f53271x = new ArrayList();

    /* renamed from: C */
    public C25836a f53244C = C25836a.m105597h();

    /* renamed from: I */
    public SelPersonInfo f53250I = new SelPersonInfo();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$a */
    public class DialogInterfaceOnClickListenerC15236a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f53274a;

        public DialogInterfaceOnClickListenerC15236a(final CustomerDialog val$cd) {
            this.f53274a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f53274a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$a0 */
    public class C15237a0 implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public int f53276a;

        /* renamed from: b */
        public HashMap<String, File> f53277b;

        public C15237a0(int loaderId) {
            this.f53276a = loaderId;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            NewGroupInfoFragment.this.f53268u.destroyLoader(this.f53276a);
            if (C26117w.m106865q(data.getRawData())) {
                C6518a.m23606k(NewGroupInfoFragment.this.f53255h, data.getMessage()).m23623s();
                NewGroupInfoFragment.this.f53266s.setVisibility(8);
                NewGroupInfoFragment.this.f53258k.m58650G(NewGroupInfoFragment.this.f53256i, true);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(data.getRawData());
                if (jSONObject.optInt("result") != 1) {
                    C6518a.m23606k(NewGroupInfoFragment.this.f53255h, jSONObject.optString("errorMsg")).m23623s();
                    NewGroupInfoFragment.this.f53266s.setVisibility(8);
                    NewGroupInfoFragment.this.f53258k.m58650G(NewGroupInfoFragment.this.f53256i, true);
                    return;
                }
                C6518a.m23606k(NewGroupInfoFragment.this.f53255h, jSONObject.optString("msg")).m23623s();
                if (this.f53276a != 65456) {
                    NewGroupInfoFragment.this.m58912xa(true);
                } else {
                    NewGroupInfoFragment.this.f53266s.setVisibility(8);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                NewGroupInfoFragment.this.f53266s.setVisibility(8);
                NewGroupInfoFragment.this.f53258k.m58650G(NewGroupInfoFragment.this.f53256i, true);
            }
        }

        public C15237a0(int loaderId, HashMap<String, File> filesMap) {
            this.f53276a = loaderId;
            this.f53277b = filesMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 65447 && id2 != 65448 && id2 != 65449 && id2 != 65457 && id2 != 61424 && id2 != 61425 && id2 != 61426) {
                if (id2 == 65456) {
                    args.putSerializable("filesMap", this.f53277b);
                    return new DataLoader(NewGroupInfoFragment.this.f53255h, args);
                }
                return null;
            }
            return new DataLoader(NewGroupInfoFragment.this.f53255h, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$b */
    public class DialogInterfaceOnClickListenerC15238b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15238b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (NewGroupInfoFragment.this.f53257j == null || NewGroupInfoFragment.this.f53257j.getDismiss() != 1) {
                NewGroupInfoFragment.this.m58830Da();
            } else {
                NewGroupInfoFragment.this.m58901ra();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$c */
    public class C15239c implements C21127j.b {
        public C15239c() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            NewGroupInfoFragment.this.f53272y.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$d */
    public class C15240d extends C41783j {
        public C15240d() {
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
                NewGroupInfoFragment.this.m58895oa(imageUri, i11, 61424);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$e */
    public class C15241e implements GroupManager.InterfaceC13817p {
        public C15241e() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13817p
        /* renamed from: a */
        public boolean mo53089a(Group dull, Group edge) {
            if (dull == null) {
                return false;
            }
            dull.setIntroduce(edge.getIntroduce());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$f */
    public class DialogInterfaceOnClickListenerC15242f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f53283a;

        public DialogInterfaceOnClickListenerC15242f(final CustomerDialog val$cd) {
            this.f53283a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NewGroupInfoFragment.this.f53264q.m107173l();
            this.f53283a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$g */
    public class DialogInterfaceOnClickListenerC15243g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f53285a;

        /* renamed from: b */
        public final /* synthetic */ int f53286b;

        public DialogInterfaceOnClickListenerC15243g(final GroupMember val$member, final int val$operaType) {
            this.f53285a = val$member;
            this.f53286b = val$operaType;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NewGroupInfoFragment.this.m58918Ia(this.f53285a, this.f53286b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$h */
    public class DialogInterfaceOnClickListenerC15244h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f53288a;

        public DialogInterfaceOnClickListenerC15244h(final CustomerDialog val$cd) {
            this.f53288a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f53288a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$i */
    public class DialogInterfaceOnClickListenerC15245i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f53290a;

        public DialogInterfaceOnClickListenerC15245i(final GroupMember val$member) {
            this.f53290a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NewGroupInfoFragment.this.m58897pa(this.f53290a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$j */
    public class C15246j implements AdapterView.OnItemClickListener {
        public C15246j() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            GroupMember groupMember = (GroupMember) parent.getItemAtPosition(position);
            if (groupMember == null) {
                NBSActionInstrumentation.onItemClickExit();
            } else if (groupMember.getMemberType() != 0) {
                NBSActionInstrumentation.onItemClickExit();
            } else {
                NewGroupInfoFragment.this.m58920j8(groupMember.getUid());
                NBSActionInstrumentation.onItemClickExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$k */
    public class C15247k implements HeaderGroupProfile.InterfaceC15179f0 {
        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: i */
        public void mo58267i(boolean isChecked) {
            C35164d.m139655e(1);
            NewGroupInfoFragment.this.m58853Pa();
        }

        public C15247k() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: a */
        public void mo58259a(long millis) {
            NewGroupInfoFragment.this.m58878cb(millis);
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: b */
        public void mo58260b() {
            NewGroupInfoFragment.this.m58827Ba();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: c */
        public void mo58261c() {
            NewGroupInfoFragment.this.m58855Qa();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: e */
        public void mo58263e() {
            NewGroupInfoFragment.this.m58843Ka();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: g */
        public void mo58265g(boolean isChecked) {
            NewGroupInfoFragment.this.m58862Ua();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: h */
        public void mo58266h() {
            NewGroupInfoFragment.this.m58886ja();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: j */
        public void mo58268j(boolean isChecked) {
            NewGroupInfoFragment.this.m58864Va();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: l */
        public void mo58270l() {
            NewGroupInfoFragment.this.startActivity(new Intent(NewGroupInfoFragment.this.f53255h, (Class<?>) GroupScanInstructionsActivity.class));
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: m */
        public void mo58271m() {
            NewGroupInfoFragment.this.m58849Na();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: n */
        public void mo58272n(boolean isChecked) {
            NewGroupInfoFragment.this.m58872Za();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: o */
        public void mo58273o(boolean isChecked) {
            NewGroupInfoFragment.this.m58860Ta();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: p */
        public void mo58274p() {
            NewGroupInfoFragment.this.m58903sa();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: r */
        public void mo58276r(boolean isChecked) {
            NewGroupInfoFragment.this.m58866Wa();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: s */
        public void mo58277s() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("group", NewGroupInfoFragment.this.f53256i);
            Intent intent = new Intent(NewGroupInfoFragment.this.f53255h, (Class<?>) GroupNameEditActivity.class);
            intent.putExtra("args", bundle);
            NewGroupInfoFragment.this.startActivityForResult(intent, 61408);
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: v */
        public void mo58280v(boolean isChecked) {
            NewGroupInfoFragment.this.m58870Ya();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: w */
        public void mo58281w(boolean isChecked) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: y */
        public void mo58283y(boolean isChecked) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: d */
        public void mo58262d() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: f */
        public void mo58264f() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: k */
        public void mo58269k() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: q */
        public void mo58275q() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: t */
        public void mo58278t() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: u */
        public void mo58279u() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: x */
        public void mo58282x() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$l */
    public class ViewOnClickListenerC15248l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f53294a;

        public ViewOnClickListenerC15248l(final PopupWindow val$pw) {
            this.f53294a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f53294a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f53294a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$m */
    public class ViewOnClickListenerC15249m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f53296a;

        public ViewOnClickListenerC15249m(final PopupWindow val$pw) {
            this.f53296a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f53296a.dismiss();
            NewGroupInfoFragment.this.m58874ab();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$n */
    public class ViewOnClickListenerC15250n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f53298a;

        public ViewOnClickListenerC15250n(final PopupWindow val$pw) {
            this.f53298a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f53298a.dismiss();
            NewGroupInfoFragment.this.m58838Ha();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$o */
    public class ViewOnClickListenerC15251o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f53300a;

        public ViewOnClickListenerC15251o(final PopupWindow val$pw) {
            this.f53300a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            PopupWindow popupWindow = this.f53300a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f53300a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$p */
    public class DialogInterfaceOnClickListenerC15252p implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15252p() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            NewGroupInfoFragment.this.m58868Xa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$q */
    public class DialogInterfaceOnClickListenerC15253q implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15253q() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            NewGroupInfoFragment.this.m58834Fa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$r */
    public class C15254r implements FooterGroupProfile.InterfaceC14828d {
        public C15254r() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.FooterGroupProfile.InterfaceC14828d
        /* renamed from: b */
        public void mo57286b() {
            NewGroupInfoFragment.this.m58914ya();
        }

        @Override // com.chaoxing.mobile.group.p230ui.FooterGroupProfile.InterfaceC14828d
        /* renamed from: c */
        public void mo57287c() {
            NewGroupInfoFragment.this.m58851Oa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$s */
    public class ViewOnClickListenerC15255s implements View.OnClickListener {
        public ViewOnClickListenerC15255s() {
        }

        public /* synthetic */ ViewOnClickListenerC15255s(NewGroupInfoFragment newGroupInfoFragment, C15246j c15246j) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft || id2 == C8207R.id.btnRight) {
                NewGroupInfoFragment.this.f53255h.onBackPressed();
            } else if (id2 == C8207R.id.add_new_group_member || id2 == C8207R.id.rlAddMember) {
                C35164d.m139655e(2);
                NewGroupInfoFragment.this.m58921la();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$t */
    public class C15256t implements LoaderManager.LoaderCallbacks<TData<C15957v>> {

        /* renamed from: a */
        public GroupMember f53306a;

        public /* synthetic */ C15256t(NewGroupInfoFragment newGroupInfoFragment, GroupMember groupMember, C15246j c15246j) {
            this(groupMember);
        }

        public C15256t(GroupMember member) {
            this.f53306a = member;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<C15957v>> loader, TData<C15957v> data) {
            NewGroupInfoFragment.this.f53266s.setVisibility(8);
            NewGroupInfoFragment.this.f53268u.destroyLoader(65446);
            if (data.getResult() == 1) {
                NewGroupInfoFragment.this.f53264q.m107173l();
                NewGroupInfoFragment.this.m58899qa(this.f53306a);
            } else {
                C6518a.m23606k(NewGroupInfoFragment.this.f53255h, data.getErrorMsg()).m23623s();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<C15957v>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65446) {
                return new DepDataLoader(NewGroupInfoFragment.this.f53255h, args, C15957v.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<C15957v>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$u */
    public class C15257u implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C15257u() {
        }

        public /* synthetic */ C15257u(NewGroupInfoFragment newGroupInfoFragment, C15246j c15246j) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            NewGroupInfoFragment.this.f53268u.destroyLoader(65444);
            NewGroupInfoFragment.this.f53266s.setVisibility(8);
            NewGroupInfoFragment.this.f53263p.setEnabled(true);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = NewGroupInfoFragment.this.f53255h.getString(C8207R.string.message_dismiss_group_error);
                }
                C6518a.m23606k(NewGroupInfoFragment.this.f53255h, errorMsg).m23623s();
                return;
            }
            NewGroupInfoFragment.this.f53273z = true;
            C14183l.m54785a().m54786b();
            C14147i.m54424l(NewGroupInfoFragment.this.getActivity(), AccountManager.m97946E().m97969F().getUid()).m54436s(NewGroupInfoFragment.this.f53256i.getBbsid());
            NewGroupInfoFragment.this.f53256i.setStatus_join(1);
            NewGroupInfoFragment.this.f53256i.setMem_count(NewGroupInfoFragment.this.f53256i.getMem_count() - 1);
            NewGroupInfoFragment.this.f53256i.addS_memcount(-1);
            C6518a.m23606k(NewGroupInfoFragment.this.f53255h, data.getMsg()).m23623s();
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isQuit", true);
            intent.putExtra("data", bundle);
            NewGroupInfoFragment.this.getActivity().setResult(-1, intent);
            NewGroupInfoFragment.this.getActivity().finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65444) {
                return new DepDataLoader(NewGroupInfoFragment.this.f53255h, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$v */
    public class C15258v implements LoaderManager.LoaderCallbacks<TDataList<GroupMember>> {
        public C15258v() {
        }

        public /* synthetic */ C15258v(NewGroupInfoFragment newGroupInfoFragment, C15246j c15246j) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<GroupMember>> loader, TDataList<GroupMember> data) {
            NewGroupInfoFragment.this.f53268u.destroyLoader(65441);
            if (data.getResult() != 1) {
                C6518a.m23606k(NewGroupInfoFragment.this.f53255h, data.getErrorMsg()).m23623s();
            } else {
                NewGroupInfoFragment.this.f53253f = data.getData().getAllCount();
                NewGroupInfoFragment.this.m58917Ca(data.getData().getList());
                NewGroupInfoFragment.this.f53252e = 20;
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<GroupMember>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65441) {
                return new DataListLoader(NewGroupInfoFragment.this.f53255h, args, GroupMember.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<GroupMember>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$w */
    public class C15259w implements LoaderManager.LoaderCallbacks<TData<Group>> {

        /* renamed from: a */
        public boolean f53310a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$w$a */
        public class a implements GroupManager.InterfaceC13817p {
            public a() {
            }

            @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13817p
            /* renamed from: a */
            public boolean mo53089a(Group dull, Group edge) {
                if (dull == null) {
                    return false;
                }
                dull.setShowActivity(edge.getShowActivity());
                return true;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$w$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                C15259w c15259w = C15259w.this;
                NewGroupInfoFragment.this.m58912xa(c15259w.f53310a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C15259w(boolean refreshSelf) {
            this.f53310a = refreshSelf;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<Group>> loader, TData<Group> data) {
            NewGroupInfoFragment.this.f53265r.setVisibility(8);
            NewGroupInfoFragment.this.f53266s.setVisibility(8);
            NewGroupInfoFragment.this.f53268u.destroyLoader(65440);
            if (data.getResult() != 1) {
                NewGroupInfoFragment.this.f53267t.setVisibility(0);
                NewGroupInfoFragment.this.f53267t.setOnClickListener(new b());
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "小组信息获取失败";
                }
                C6518a.m23606k(NewGroupInfoFragment.this.f53255h, errorMsg).m23623s();
                return;
            }
            NewGroupInfoFragment.this.f53256i = data.getData();
            NewGroupInfoFragment.this.m58841Ja();
            NewGroupInfoFragment newGroupInfoFragment = NewGroupInfoFragment.this;
            newGroupInfoFragment.f53257j = newGroupInfoFragment.f53256i.getGroupAuth();
            if (NewGroupInfoFragment.this.f53257j == null) {
                NewGroupInfoFragment.this.f53257j = new GroupAuth();
                NewGroupInfoFragment.this.f53256i.setGroupAuth(NewGroupInfoFragment.this.f53257j);
            }
            NewGroupInfoFragment.this.f53272y.m61454g(NewGroupInfoFragment.this.f53256i.getGroupAuth());
            NewGroupInfoFragment.this.m58834Fa();
            if (this.f53310a || NewGroupInfoFragment.this.f53248G == null) {
                GroupManager.m53092I(NewGroupInfoFragment.this.f53255h).m53153r0(NewGroupInfoFragment.this.f53255h, NewGroupInfoFragment.this.f53256i, new a());
            } else {
                NewGroupInfoFragment.this.f53259l.m57284g();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<Group>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65440) {
                return new DepDataLoader(NewGroupInfoFragment.this.f53255h, args, Group.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<Group>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$x */
    public class C15260x implements C15917q0.g {
        public C15260x() {
        }

        public /* synthetic */ C15260x(NewGroupInfoFragment newGroupInfoFragment, C15246j c15246j) {
            this();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: c */
        public void mo58289c(GroupMember member) {
            NewGroupInfoFragment.this.m58888ka(member.getUid(), true);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: d */
        public void mo58290d(GroupMember member) {
            NewGroupInfoFragment.this.m58845La(member);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: e */
        public void mo58291e(GroupMember member) {
            NewGroupInfoFragment.this.m58847Ma(member, 0);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: g */
        public void mo58293g(GroupMember member) {
            NewGroupInfoFragment.this.m58888ka(member.getUid(), false);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: h */
        public void mo58294h(GroupMember member) {
            NewGroupInfoFragment.this.m58847Ma(member, 1);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: i */
        public UserFlower mo58295i(GroupMember member) {
            String puid = member.getPuid();
            if (!C26117w.m106865q(puid)) {
                return NewGroupInfoFragment.this.m58910wa(puid);
            }
            return null;
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: f */
        public void mo58292f(GroupMember member) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: b */
        public void mo58288b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$y */
    public class C15261y implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C15261y() {
        }

        public /* synthetic */ C15261y(NewGroupInfoFragment newGroupInfoFragment, C15246j c15246j) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            NewGroupInfoFragment.this.f53268u.destroyLoader(65443);
            NewGroupInfoFragment.this.f53266s.setVisibility(8);
            NewGroupInfoFragment.this.f53263p.setEnabled(true);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = NewGroupInfoFragment.this.f53255h.getString(C8207R.string.message_quit_group_error);
                }
                C6518a.m23606k(NewGroupInfoFragment.this.f53255h, errorMsg).m23623s();
                return;
            }
            NewGroupInfoFragment.this.f53273z = true;
            C14183l.m54785a().m54786b();
            C14147i.m54424l(NewGroupInfoFragment.this.getActivity(), AccountManager.m97946E().m97969F().getUid()).m54436s(NewGroupInfoFragment.this.f53256i.getBbsid());
            NewGroupInfoFragment.this.f53256i.setStatus_join(0);
            NewGroupInfoFragment.this.f53256i.setMem_count(NewGroupInfoFragment.this.f53256i.getMem_count() - 1);
            NewGroupInfoFragment.this.f53256i.addS_memcount(-1);
            C6518a.m23606k(NewGroupInfoFragment.this.f53255h, data.getMsg()).m23623s();
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isQuit", true);
            intent.putExtra("data", bundle);
            NewGroupInfoFragment.this.getActivity().setResult(-1, intent);
            NewGroupInfoFragment.this.getActivity().finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65443) {
                return new DepDataLoader(NewGroupInfoFragment.this.f53255h, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.NewGroupInfoFragment$z */
    public class C15262z implements LoaderManager.LoaderCallbacks<TData<GroupMember>> {

        /* renamed from: a */
        public GroupMember f53316a;

        /* renamed from: b */
        public int f53317b;

        public C15262z(GroupMember member, int type) {
            this.f53316a = member;
            this.f53317b = type;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<GroupMember>> loader, TData<GroupMember> data) {
            NewGroupInfoFragment.this.f53265r.setVisibility(8);
            NewGroupInfoFragment.this.f53268u.destroyLoader(65445);
            if (data.getResult() != 1) {
                C6518a.m23606k(NewGroupInfoFragment.this.f53255h, data.getErrorMsg()).m23623s();
                return;
            }
            NewGroupInfoFragment.this.f53264q.m107173l();
            for (GroupMember groupMember : NewGroupInfoFragment.this.f53270w) {
                if (C26117w.m106852d(groupMember.getUid(), this.f53316a.getUid())) {
                    if (this.f53317b == 1) {
                        this.f53316a.setManager(1);
                        groupMember.setManager(1);
                    } else {
                        this.f53316a.setManager(0);
                        groupMember.setManager(0);
                    }
                    NewGroupInfoFragment.this.m58832Ea();
                    return;
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<GroupMember>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65445) {
                return new DepDataLoader(NewGroupInfoFragment.this.f53255h, args, GroupMember.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<GroupMember>> loader) {
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: Aa */
    public static NewGroupInfoFragment m58825Aa(Bundle args) {
        NewGroupInfoFragment newGroupInfoFragment = new NewGroupInfoFragment();
        newGroupInfoFragment.setArguments(args);
        return newGroupInfoFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ba */
    public void m58827Ba() {
        String rankUrl = this.f53256i.getRankUrl();
        if (C26117w.m106867s(rankUrl)) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(rankUrl);
        webViewerParams.setUseClientTool(0);
        Intent intent = new Intent(this.f53255h, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f53255h.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Da */
    public void m58830Da() {
        this.f53268u.destroyLoader(65443);
        this.f53266s.setVisibility(0);
        this.f53263p.setEnabled(false);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86982ab(AccountManager.m97946E().m97969F().getUid(), this.f53256i.getId(), this.f53256i.getBbsid()));
        this.f53268u.initLoader(65443, bundle, new C15261y(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ea */
    public void m58832Ea() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f53270w);
        m58919Ra(arrayList);
        this.f53271x.clear();
        this.f53271x.addAll(arrayList);
        arrayList.clear();
        this.f53272y.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fa */
    public void m58834Fa() {
        this.f53258k.m58650G(this.f53256i, true);
        this.f53259l.m57283f(this.f53256i, this.f53254g);
        ((RelativeLayout) this.f53258k.findViewById(C8207R.id.rlQRCodeSlide)).setVisibility(8);
        ((RelativeLayout) this.f53258k.findViewById(C8207R.id.rlQRCodeSwitch)).setVisibility(0);
        ((RelativeLayout) this.f53258k.findViewById(C8207R.id.rlValidate)).setVisibility(8);
        ((RelativeLayout) this.f53258k.findViewById(C8207R.id.rlRedHint)).setVisibility(8);
        ((RelativeLayout) this.f53258k.findViewById(C8207R.id.rlQRCodeVisible)).setVisibility(8);
        ((RelativeLayout) this.f53258k.findViewById(C8207R.id.rlAddMember)).setVisibility(8);
        ((RelativeLayout) this.f53258k.findViewById(C8207R.id.rlGroupSetting)).setVisibility(8);
        ((RelativeLayout) this.f53258k.findViewById(C8207R.id.rlGroupSetting_tj)).setVisibility(8);
    }

    /* renamed from: Ga */
    private void m58836Ga() {
        if (this.f53270w.size() < this.f53253f) {
            this.f53259l.m57285h(0);
        } else if (this.f53270w.isEmpty()) {
            this.f53259l.m57285h(2);
        } else {
            this.f53259l.m57285h(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ha */
    public void m58838Ha() {
        startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), 61417);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ja */
    public void m58841Ja() {
        String name = this.f53256i.getName();
        if (C26117w.m106867s(name)) {
            this.f53262o.setText("小组管理");
        } else {
            this.f53262o.setText(name);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: La */
    public void m58845La(final GroupMember member) {
        CustomerDialog customerDialog = new CustomerDialog(this.f53255h);
        String name = member.getName();
        if (C26117w.m106865q(name)) {
            name = member.getNick();
        }
        customerDialog.m24858C("确认要将" + name + "从小组中删除吗(>﹏<)");
        customerDialog.m24864I(EditorForHtmlFragment.f41743O1, new DialogInterfaceOnClickListenerC15244h(customerDialog));
        customerDialog.m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC15245i(member));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ma */
    public void m58847Ma(final GroupMember member, final int operaType) {
        CustomerDialog customerDialog = new CustomerDialog(this.f53255h);
        String name = member.getName();
        if (C26117w.m106865q(name)) {
            name = member.getNick();
        }
        if (operaType == 1) {
            customerDialog.m24858C("确认将" + name + "设置为管理员吗？");
        } else if (operaType == 0) {
            customerDialog.m24858C("确认取消" + name + "的管理员身份吗？");
        }
        customerDialog.m24864I(EditorForHtmlFragment.f41743O1, new DialogInterfaceOnClickListenerC15242f(customerDialog));
        customerDialog.m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC15243g(member, operaType));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m58849Na() {
        if (C26117w.m106865q(this.f53256i.getQrcode_img())) {
            C6518a.m23606k(this.f53255h, "二维码加载失败").m23623s();
            return;
        }
        DialogC15930t1 dialogC15930t1 = new DialogC15930t1(this.f53255h);
        dialogC15930t1.m61518i(this.f53256i);
        if (dialogC15930t1.isShowing()) {
            return;
        }
        dialogC15930t1.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m58851Oa() {
        CustomerDialog customerDialog = new CustomerDialog(this.f53255h);
        GroupAuth groupAuth = this.f53257j;
        if (groupAuth == null || groupAuth.getDismiss() != 1) {
            customerDialog.m24883z(C8207R.string.topiclist_quite);
        } else {
            customerDialog.m24858C("真的要解散小组吗(>﹏<)");
        }
        customerDialog.m24864I(EditorForHtmlFragment.f41743O1, new DialogInterfaceOnClickListenerC15236a(customerDialog));
        customerDialog.m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC15238b());
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pa */
    public void m58853Pa() {
        if (this.f53256i.getShowQrcode() == 0) {
            m58868Xa();
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f53255h);
        customerDialog.m24858C(getString(C8207R.string.topiclist_turnoffcode) + "\n" + getString(C8207R.string.topiclist_code_enable) + "\n" + getString(C8207R.string.topiclist_code_noRepler));
        customerDialog.setCancelable(false);
        customerDialog.m24867L(C8207R.string.comment_closed, new DialogInterfaceOnClickListenerC15252p());
        customerDialog.m24862G(C8207R.string.topiclist_code_Cancel, new DialogInterfaceOnClickListenerC15253q());
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qa */
    public void m58855Qa() {
        View viewInflate = LayoutInflater.from(this.f53255h).inflate(C8207R.layout.pw_group_avatar_options, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(C8207R.color.transparent)));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        viewInflate.findViewById(C8207R.id.viewContainer).setOnClickListener(new ViewOnClickListenerC15248l(popupWindow));
        popupWindow.showAtLocation(this.f53260m, 17, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
        ((TextView) viewInflate.findViewById(C8207R.id.btnTakePhoto)).setOnClickListener(new ViewOnClickListenerC15249m(popupWindow));
        ((TextView) viewInflate.findViewById(C8207R.id.btnSelectImage)).setOnClickListener(new ViewOnClickListenerC15250n(popupWindow));
        ((TextView) viewInflate.findViewById(C8207R.id.btnCancel)).setOnClickListener(new ViewOnClickListenerC15251o(popupWindow));
    }

    /* renamed from: Sa */
    private void m58858Sa() {
        String strM86983ac = C21883s.m86983ac(this.f53256i.getId(), AccountManager.m97946E().m97969F().getUid(), this.f53256i.getShowActivity() == 1 ? 0 : 1);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86983ac);
        this.f53268u.destroyLoader(f53224W);
        this.f53266s.setVisibility(0);
        this.f53268u.initLoader(f53224W, bundle, new C15237a0(f53224W));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ua */
    public void m58862Ua() {
        int i11 = this.f53256i.getLockAdd() == 1 ? 0 : 1;
        Group group = this.f53256i;
        String strM86758Kc = C21883s.m86758Kc((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f53256i.getBbsid(), this.f53256i.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86758Kc);
        this.f53268u.destroyLoader(f53230Z);
        this.f53266s.setVisibility(0);
        this.f53268u.initLoader(f53230Z, bundle, new C15237a0(f53230Z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Va */
    public void m58864Va() {
        int i11 = this.f53256i.getAttention() == 1 ? 0 : 1;
        this.f53268u.destroyLoader(61424);
        String strM86930X1 = C21883s.m86930X1(this.f53256i.getId(), AccountManager.m97946E().m97969F().getUid(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86930X1);
        this.f53268u.destroyLoader(61424);
        this.f53266s.setVisibility(0);
        this.f53268u.initLoader(61424, bundle, new C15237a0(61424));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wa */
    public void m58866Wa() {
        int i11 = this.f53256i.getIsShow() == 0 ? 1 : 0;
        Group group = this.f53256i;
        String strM87119jd = C21883s.m87119jd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f53256i.getBbsid(), this.f53256i.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87119jd);
        this.f53268u.destroyLoader(61425);
        this.f53266s.setVisibility(0);
        this.f53268u.initLoader(61425, bundle, new C15237a0(61425));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xa */
    public void m58868Xa() {
        int i11 = this.f53256i.getShowQrcode() == 1 ? 0 : 1;
        Group group = this.f53256i;
        String strM87134kd = C21883s.m87134kd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f53256i.getBbsid(), this.f53256i.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87134kd);
        this.f53268u.destroyLoader(65447);
        this.f53266s.setVisibility(0);
        this.f53268u.initLoader(65447, bundle, new C15237a0(65447));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ya */
    public void m58870Ya() {
        int i11 = this.f53256i.getMemberVisible() == 1 ? 0 : 1;
        Group group = this.f53256i;
        String strM87149ld = C21883s.m87149ld((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f53256i.getBbsid(), this.f53256i.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87149ld);
        this.f53268u.destroyLoader(65448);
        this.f53266s.setVisibility(0);
        this.f53268u.initLoader(65448, bundle, new C15237a0(65448));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Za */
    public void m58872Za() {
        int i11 = this.f53256i.getIsCheck() == 1 ? 0 : 1;
        Group group = this.f53256i;
        String strM87209pd = C21883s.m87209pd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f53256i.getBbsid(), this.f53256i.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87209pd);
        this.f53268u.destroyLoader(65449);
        this.f53266s.setVisibility(0);
        this.f53268u.initLoader(65449, bundle, new C15237a0(65449));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ab */
    public void m58874ab() {
        if (ContextCompat.checkSelfPermission(this.f53255h, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this.f53255h, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this.f53255h, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
            return;
        }
        String strM58905ta = m58905ta();
        if (strM58905ta == null) {
            C6518a.m23605j(this.f53255h, C8207R.string.msg_no_sdcard).m23623s();
            return;
        }
        File file = new File(strM58905ta, System.currentTimeMillis() + C19747o.f72588d);
        this.f53245D = file;
        if (!file.getParentFile().exists()) {
            this.f53245D.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(getContext(), C0112b.m560a() + ".appFileProvider", this.f53245D);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 61416);
    }

    /* renamed from: bb */
    private void m58876bb() {
        this.f53268u.destroyLoader(65456);
        this.f53266s.setVisibility(0);
        Group group = this.f53256i;
        String strM87014cd = C21883s.m87014cd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f53256i.getBbsid(), this.f53256i.getId());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87014cd);
        HashMap map = new HashMap();
        map.put("file", new File(this.f53247F));
        this.f53268u.initLoader(65456, bundle, new C15237a0(65456, map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cb */
    public void m58878cb(long millis) {
        Group group = this.f53256i;
        String strM87194od = C21883s.m87194od((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f53256i.getBbsid(), this.f53256i.getId(), millis);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87194od);
        this.f53268u.destroyLoader(65457);
        this.f53266s.setVisibility(0);
        this.f53268u.initLoader(65457, bundle, new C15237a0(65457));
    }

    private void initView(View view) {
        this.f53260m = view.findViewById(C8207R.id.viewContainer);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f53261n = button;
        C15246j c15246j = null;
        button.setOnClickListener(new ViewOnClickListenerC15255s(this, c15246j));
        this.f53261n.setVisibility(8);
        this.f53262o = (TextView) view.findViewById(C8207R.id.tvTitle);
        m58841Ja();
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f53263p = button2;
        button2.setOnClickListener(new ViewOnClickListenerC15255s(this, c15246j));
        this.f53263p.setVisibility(0);
        this.f53263p.setText(getString(C8207R.string.comment_ok));
        this.f53263p.setTextColor(getResources().getColor(C8207R.color.normal_blue));
        SlideListView slideListView = (SlideListView) view.findViewById(C8207R.id.lvGroupProfile);
        this.f53264q = slideListView;
        slideListView.m107166e(SwipeListView.f100641V0);
        this.f53265r = view.findViewById(C8207R.id.viewLoading);
        this.f53266s = view.findViewById(C8207R.id.viewLoading2);
        this.f53267t = view.findViewById(C8207R.id.viewReload);
        this.f53258k = m58893na();
        this.f53259l = m58891ma();
        this.f53264q.addHeaderView(this.f53258k);
        if (this.f53248G == null) {
            View viewInflate = LayoutInflater.from(this.f53255h).inflate(C8207R.layout.fragment_new_group_footer, (ViewGroup) null);
            this.f53269v = (Button) viewInflate.findViewById(C8207R.id.add_new_group_member);
            ((RelativeLayout) viewInflate.findViewById(C8207R.id.rlAddMember)).setOnClickListener(new ViewOnClickListenerC15255s(this, c15246j));
            this.f53269v.setOnClickListener(new ViewOnClickListenerC15255s(this, c15246j));
            this.f53264q.addFooterView(viewInflate);
        } else {
            this.f53264q.addFooterView(this.f53259l);
        }
        C15917q0 c15917q0 = new C15917q0(this.f53255h, this.f53271x, this.f53257j);
        this.f53272y = c15917q0;
        c15917q0.m61455h(new C15260x(this, c15246j));
        this.f53264q.setAdapter((ListAdapter) this.f53272y);
        this.f53264q.setOnItemClickListener(new C15246j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ja */
    public void m58886ja() {
        Intent intent = new Intent(this.f53255h, (Class<?>) GroupAddMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 2);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f53256i);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 61415);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m58888ka(String uid, boolean remove) {
        ValidateFriendActivity.m100022q5(this.f53255h, 61413, uid, remove);
    }

    /* renamed from: ma */
    private FooterGroupProfile m58891ma() {
        FooterGroupProfile footerGroupProfile = new FooterGroupProfile(this.f53255h);
        footerGroupProfile.setOptionListener(new C15254r());
        return footerGroupProfile;
    }

    /* renamed from: na */
    private HeaderGroupProfile m58893na() {
        HeaderGroupProfile headerGroupProfile = new HeaderGroupProfile(this.f53255h);
        headerGroupProfile.setShowIntroduce(false);
        headerGroupProfile.setShowGroupName(false);
        headerGroupProfile.setOnChangedListener(new C15247k());
        return headerGroupProfile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m58897pa(GroupMember member) {
        this.f53268u.destroyLoader(65446);
        this.f53266s.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86775M0(this.f53256i.getId(), AccountManager.m97946E().m97969F().getUid(), member.getUid()));
        this.f53268u.initLoader(65446, bundle, new C15256t(this, member, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qa */
    public void m58899qa(GroupMember deleteMember) {
        Iterator<GroupMember> it = this.f53270w.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (C26117w.m106852d(it.next().getUid(), deleteMember.getUid())) {
                it.remove();
                break;
            }
        }
        m58832Ea();
        m58836Ga();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ra */
    public void m58901ra() {
        this.f53268u.destroyLoader(65444);
        this.f53266s.setVisibility(0);
        this.f53263p.setEnabled(false);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87287v1(AccountManager.m97946E().m97969F().getUid(), this.f53256i.getId()));
        this.f53268u.initLoader(65444, bundle, new C15257u(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sa */
    public void m58903sa() {
        Intent intent = new Intent(this.f53255h, (Class<?>) GroupModifyIntroduceActivey.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f53256i);
        intent.putExtras(bundle);
        startActivityForResult(intent, f53229Y0);
    }

    /* renamed from: va */
    private List<String> m58908va() {
        ArrayList arrayList = new ArrayList();
        Iterator<GroupMember> it = this.f53270w.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getPuid());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wa */
    public UserFlower m58910wa(String puid) {
        C21127j c21127j = this.f53251J;
        if (c21127j == null) {
            return null;
        }
        return c21127j.m83497d(puid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xa */
    public void m58912xa(boolean refreshSelf) {
        this.f53268u.destroyLoader(65440);
        this.f53267t.setVisibility(8);
        this.f53267t.setOnClickListener(null);
        if (refreshSelf) {
            this.f53266s.setVisibility(0);
        } else {
            this.f53265r.setVisibility(0);
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86630C4(this.f53256i.getId(), this.f53256i.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), 256));
        this.f53268u.initLoader(65440, bundle, new C15259w(refreshSelf));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public void m58914ya() {
        this.f53268u.destroyLoader(65441);
        int size = (this.f53271x.size() / this.f53252e) + 1;
        String strM86667Eb = this.f53254g == 1 ? C21883s.m86667Eb(this.f53256i.getId(), this.f53256i.getBbsid(), AccountManager.m97946E().m97969F().getUid(), this.f53243B, 1, size, this.f53252e) : C21883s.m86665E9(this.f53256i.getId(), this.f53256i.getBbsid(), AccountManager.m97946E().m97969F().getUid(), 1, size, this.f53252e);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86667Eb);
        this.f53268u.initLoader(65441, bundle, new C15258v(this, null));
    }

    /* renamed from: za */
    private void m58916za() {
        if (this.f53251J == null) {
            C21127j c21127j = new C21127j(this.f53255h, this.f53268u);
            this.f53251J = c21127j;
            c21127j.m83501h(new C15239c());
        }
    }

    /* renamed from: Ca */
    public final void m58917Ca(List<GroupMember> members) {
        if (members == null || members.isEmpty()) {
            return;
        }
        Iterator<GroupMember> it = members.iterator();
        while (it.hasNext()) {
            GroupMember next = it.next();
            Iterator<GroupMember> it2 = this.f53270w.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (C26117w.m106852d(next.getUid(), it2.next().getUid())) {
                        it.remove();
                        break;
                    }
                }
            }
        }
        this.f53270w.addAll(members);
        m58832Ea();
        m58836Ga();
        m58916za();
    }

    /* renamed from: Ia */
    public void m58918Ia(GroupMember member, int setType) {
        this.f53268u.destroyLoader(65445);
        this.f53265r.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86870Sb(this.f53256i.getId(), AccountManager.m97946E().m97969F().getUid(), member.getUid(), setType));
        this.f53268u.initLoader(65445, bundle, new C15262z(member, setType));
    }

    /* renamed from: Ra */
    public final void m58919Ra(List<GroupMember> members) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (GroupMember groupMember : members) {
            if (groupMember.getManager() == 1 || groupMember.getManager() == 5) {
                arrayList.add(groupMember);
            } else {
                arrayList2.add(groupMember);
            }
        }
        int i11 = 0;
        while (true) {
            if (i11 >= arrayList.size()) {
                break;
            }
            if (((GroupMember) arrayList.get(i11)).getManager() != 5) {
                i11++;
            } else if (i11 != 0) {
                Collections.swap(arrayList, 0, i11);
            }
        }
        members.clear();
        GroupMember groupMember2 = new GroupMember();
        groupMember2.setMemberType(1);
        groupMember2.setName("创建者、管理员");
        members.add(groupMember2);
        members.addAll(arrayList);
        arrayList.clear();
        if (arrayList2.isEmpty()) {
            return;
        }
        GroupMember groupMember3 = new GroupMember();
        groupMember3.setMemberType(2);
        groupMember3.setName(this.f53255h.getString(C8207R.string.pcenter_contents_member) + "（" + this.f53253f + "）人");
        members.add(groupMember3);
        members.addAll(arrayList2);
        arrayList2.clear();
    }

    /* renamed from: la */
    public void m58921la() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putBoolean("choiceModel", true);
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(this.f53250I.list_person);
        bundle.putParcelableArrayList("selectedDeptItems", this.f53250I.getDepartmentList(true));
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putInt("fromNotice", 1);
        bundle.putInt("fromType", 0);
        bundle.putInt("fromAddGroupMember", 1);
        bundle.putParcelable("group", this.f53256i);
        C8107h.m31050e(this, AllContactNewFragment2.class, bundle, 61412);
    }

    /* renamed from: ua */
    public Group m58922ua() {
        return this.f53256i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ka */
    public void m58843Ka() {
        if (isAdded()) {
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(7);
            sourceData.setGroup(this.f53256i);
            C13449m.m51823M(this.f53255h, sourceData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ta */
    public void m58860Ta() {
        m58858Sa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oa */
    public void m58895oa(String imageUri, int targetPx, int requestCode) {
        String strM58905ta = m58905ta();
        if (strM58905ta == null) {
            C6518a.m23606k(this.f53255h, getString(C8207R.string.no_sdcard)).m23623s();
            return;
        }
        this.f53246E = new File(strM58905ta, System.currentTimeMillis() + C19747o.f72588d);
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(Uri.parse(imageUri), "image/*");
        intent.putExtra(C41240a.f149741d, C40111a.f146200j);
        intent.putExtra(C41240a.f149743f, 1);
        intent.putExtra(C41240a.f149744g, 1);
        intent.putExtra("outputX", targetPx);
        intent.putExtra("outputY", targetPx);
        intent.putExtra("scale", true);
        intent.putExtra("return-data", false);
        intent.putExtra("output", Uri.fromFile(this.f53246E));
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        startActivityForResult(intent, requestCode);
    }

    /* renamed from: ta */
    private String m58905ta() {
        File fileM4686e = C3029b.m4691j().m4686e("images");
        if (!fileM4686e.exists()) {
            fileM4686e.mkdirs();
        }
        return fileM4686e.toString();
    }

    /* renamed from: j8 */
    public void m58920j8(String uId) {
        startActivity(C24702w.m101055b(getContext(), null, uId));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        Bundle bundleExtra;
        Group group;
        Uri data2;
        Uri uriFromFile;
        Bundle bundleExtra2;
        Bundle bundleExtra3;
        Group group2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61408) {
            if (resultCode == -1 && data != null && (bundleExtra3 = data.getBundleExtra("data")) != null && (group2 = (Group) bundleExtra3.getParcelable("group")) != null) {
                this.f53256i.setName(group2.getName());
                this.f53258k.m58650G(this.f53256i, true);
                return;
            }
            return;
        }
        if (requestCode == 61413) {
            if (resultCode == -1) {
                this.f53272y.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 61414) {
            if (resultCode == -1 && data != null && (bundleExtra2 = data.getBundleExtra("data")) != null) {
                boolean z11 = bundleExtra2.getBoolean("reloadStatus");
                Group group3 = (Group) bundleExtra2.getParcelable("group");
                if (group3 != null) {
                    this.f53256i = group3;
                }
                if (z11) {
                    m58912xa(true);
                    return;
                } else {
                    m58834Fa();
                    return;
                }
            }
            return;
        }
        if (requestCode == 61415) {
            if (resultCode == -1) {
                this.f53270w.clear();
                this.f53271x.clear();
                this.f53272y.notifyDataSetChanged();
                this.f53259l.m57284g();
                return;
            }
            return;
        }
        if (requestCode == 61416) {
            File file = this.f53245D;
            if (file != null && file.exists()) {
                m58895oa(Uri.fromFile(this.f53245D).toString(), 1024, 61424);
                return;
            }
            return;
        }
        if (requestCode == 61424) {
            if (data != null && (uriFromFile = Uri.fromFile(this.f53246E)) != null) {
                String string = uriFromFile.toString();
                if (string.startsWith(CommonUtility.PREFIX_URI)) {
                    String[] strArr = {"_data"};
                    Cursor cursorQuery = this.f53255h.getContentResolver().query(Uri.parse(string), strArr, null, null, null);
                    if (cursorQuery != null) {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                            cursorQuery.moveToFirst();
                            string = cursorQuery.getString(columnIndexOrThrow);
                        }
                        cursorQuery.close();
                    }
                } else if (string.startsWith("file://")) {
                    string = string.substring(7);
                }
                if (string != null && !string.trim().equals("")) {
                    this.f53247F = string;
                    this.f53258k.setAvatar(new File(this.f53247F));
                    m58876bb();
                    return;
                } else {
                    Activity activity = this.f53255h;
                    C6518a.m23606k(activity, activity.getString(C8207R.string.message_upload_group_photo_error)).m23623s();
                    return;
                }
            }
            return;
        }
        if (requestCode == 61417) {
            if (data != null && (data2 = data.getData()) != null) {
                this.f53244C.m105604i(data2.toString(), new C41774a.b().m169018m(false).m169019n(false).m169017l(), new C15240d());
                return;
            }
            return;
        }
        if (requestCode == 61412) {
            if (resultCode == -1) {
                C14125v.m54295j(getActivity(), this.f53256i);
                this.f53255h.finish();
                return;
            }
            return;
        }
        if (resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("data")) != null && (group = (Group) bundleExtra.getParcelable("group")) != null) {
            GroupManager.m53092I(this.f53255h).m53153r0(this.f53255h, group, new C15241e());
            this.f53256i.setIntroduce(group.getIntroduce());
            this.f53258k.m58650G(this.f53256i, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f53255h = getActivity();
        this.f53268u = getLoaderManager();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        C14125v.m54295j(getActivity(), this.f53256i);
        this.f53255h.finish();
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Bundle arguments = getArguments();
        if (arguments == null) {
            C6518a.m23606k(this.f53255h, "获取小组信息失败").m23623s();
            this.f53255h.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        this.f53256i = (Group) arguments.getParcelable(CreateTopicActivityNew.f51311b1);
        this.f53248G = arguments.getString("deptId");
        this.f53249H = arguments.getInt("newGroup_flag", 0);
        if (this.f53256i == null) {
            C6518a.m23606k(this.f53255h, "获取小组信息失败").m23623s();
            this.f53255h.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_group_profile, container, false);
        initView(viewInflate);
        m58912xa(false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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
}
