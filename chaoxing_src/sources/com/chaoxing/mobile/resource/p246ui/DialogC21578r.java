package com.chaoxing.mobile.resource.p246ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.mobile.resource.C21096e0;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.C21581u;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37773j;
import org.json.JSONException;
import org.json.JSONObject;
import p1161zl.C41950c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.resource.ui.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC21578r extends Dialog implements View.OnClickListener {

    /* renamed from: L */
    public static final int f79329L = 1;

    /* renamed from: M */
    public static final int f79330M = 2;

    /* renamed from: N */
    public static final int f79331N = 0;

    /* renamed from: O */
    public static final int f79332O = 2;

    /* renamed from: P */
    public static final int f79333P = 3;

    /* renamed from: Q */
    public static int f79334Q = 120;

    /* renamed from: A */
    public List<Resource> f79335A;

    /* renamed from: B */
    public ListView f79336B;

    /* renamed from: C */
    public List<Resource> f79337C;

    /* renamed from: D */
    public List<GroupFolder> f79338D;

    /* renamed from: E */
    public C21581u f79339E;

    /* renamed from: F */
    public long f79340F;

    /* renamed from: G */
    public long f79341G;

    /* renamed from: H */
    public int f79342H;

    /* renamed from: I */
    public ListFooter f79343I;

    /* renamed from: J */
    public float f79344J;

    /* renamed from: K */
    public float f79345K;

    /* renamed from: a */
    public Context f79346a;

    /* renamed from: b */
    public TextView f79347b;

    /* renamed from: c */
    public Button f79348c;

    /* renamed from: d */
    public Button f79349d;

    /* renamed from: e */
    public Button f79350e;

    /* renamed from: f */
    public RelativeLayout f79351f;

    /* renamed from: g */
    public RelativeLayout f79352g;

    /* renamed from: h */
    public Button f79353h;

    /* renamed from: i */
    public Button f79354i;

    /* renamed from: j */
    public TextView f79355j;

    /* renamed from: k */
    public Button f79356k;

    /* renamed from: l */
    public EditText f79357l;

    /* renamed from: m */
    public RelativeLayout f79358m;

    /* renamed from: n */
    public View f79359n;

    /* renamed from: o */
    public ImageView f79360o;

    /* renamed from: p */
    public List<Resource> f79361p;

    /* renamed from: q */
    public RelativeLayout f79362q;

    /* renamed from: r */
    public RelativeLayout f79363r;

    /* renamed from: s */
    public RelativeLayout f79364s;

    /* renamed from: t */
    public RadioGroup f79365t;

    /* renamed from: u */
    public int f79366u;

    /* renamed from: v */
    public boolean f79367v;

    /* renamed from: w */
    public boolean f79368w;

    /* renamed from: x */
    public int f79369x;

    /* renamed from: y */
    public h f79370y;

    /* renamed from: z */
    public j f79371z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.r$a */
    public class a implements AbsListView.OnScrollListener {
        public a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (DialogC21578r.this.f79343I.getStatus() == 2) {
                if (totalItemCount <= visibleItemCount) {
                    DialogC21578r.this.f79343I.setLoadEnable(false);
                } else {
                    DialogC21578r.this.f79343I.setLoadEnable(true);
                    DialogC21578r.this.f79343I.m107019e();
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.r$b */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            DialogC21578r.this.m85104N();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.r$c */
    public class c implements RadioGroup.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            if (checkedId == C8207R.id.rbPrivate) {
                DialogC21578r.this.f79366u = 2;
            } else if (checkedId == C8207R.id.rbPublic) {
                DialogC21578r.this.f79366u = 0;
            } else if (checkedId == C8207R.id.rbFriend) {
                DialogC21578r.this.f79366u = 3;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.r$d */
    public class d implements C21581u.c {
        public d() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21581u.c
        /* renamed from: a */
        public boolean mo85118a(Resource item) {
            return DialogC21578r.this.m85094D(item);
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21581u.c
        /* renamed from: c */
        public boolean mo85120c(Resource item) {
            return !DialogC21578r.this.m85116y(item);
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21581u.c
        /* renamed from: d */
        public long mo85121d() {
            return DialogC21578r.this.f79340F;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21581u.c
        /* renamed from: b */
        public void mo85119b(Resource item) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            DialogC21578r.this.m85100J(ResourceClassBridge.m82692k(item));
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21581u.c
        /* renamed from: e */
        public void mo85122e(int position, Object o11) {
            if (!CommonUtils.isFastClick()) {
                DialogC21578r.this.m85103M(position);
                if (DialogC21578r.this.f79367v) {
                    DialogC21578r.this.dismiss();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.r$e */
    public class e implements C21586v.u {
        public e() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.u
        /* renamed from: b */
        public void mo85015b(Context context, List<Resource> resourceList, Account user) {
            DialogC21578r.this.f79335A.addAll(resourceList);
            DialogC21578r.this.m85097G();
        }

        @Override // com.chaoxing.mobile.resource.C21586v.u
        /* renamed from: a */
        public void mo85014a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.r$f */
    public class f extends C26058b {
        public f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            DialogC21578r.this.f79359n.setVisibility(8);
            DialogC21578r.this.m85095E(true);
            if (obj != null) {
                SparseArray sparseArray = (SparseArray) obj;
                int iKeyAt = sparseArray.keyAt(0);
                String str = (String) sparseArray.get(iKeyAt);
                if (iKeyAt != 1) {
                    C6518a.m23606k(DialogC21578r.this.f79346a, str).m23623s();
                    return;
                }
                C37773j c37773jM155402w = C37773j.m155402w(DialogC21578r.this.f79346a);
                Resource resourceM83995b = C21267t.m83995b(str);
                if (resourceM83995b != null) {
                    resourceM83995b.setOwner(AccountManager.m97946E().m97969F().getUid());
                    resourceM83995b.setUnitId(AccountManager.m97946E().m97969F().getFid());
                    resourceM83995b.setOrder(c37773jM155402w.m155423x());
                    if (!c37773jM155402w.m155416p(resourceM83995b.getOwner(), resourceM83995b.getCataid(), resourceM83995b.getKey()) && c37773jM155402w.m155407g(resourceM83995b)) {
                        C41950c.m169864r(DialogC21578r.this.f79346a, System.currentTimeMillis());
                    }
                    DialogC21578r.this.m85111U(false);
                    DialogC21578r.this.f79337C.add(1, resourceM83995b);
                    DialogC21578r.this.f79339E.notifyDataSetChanged();
                    C21586v.m85230F().m85267V(DialogC21578r.this.getContext());
                    if (DialogC21578r.this.f79371z != null) {
                        DialogC21578r.this.f79371z.mo84374a();
                    }
                }
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            DialogC21578r.this.f79359n.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.r$g */
    public final class g implements Animation.AnimationListener {

        /* renamed from: a */
        public int f79378a;

        public g(int btnType) {
            this.f79378a = btnType;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            DialogC21578r.this.f79358m.post(DialogC21578r.this.new i(this.f79378a));
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.r$h */
    public interface h {
        /* renamed from: a */
        void mo44002a(long folderId, Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.r$i */
    public final class i implements Runnable {
        private int START_ANIM_MOVE;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public i(int START_ANIM_MOVE) {
            this.START_ANIM_MOVE = START_ANIM_MOVE;
        }

        @Override // java.lang.Runnable
        public void run() {
            RelativeLayout relativeLayout;
            C21583w c21583w;
            NBSRunnableInstrumentation.preRunMethod(this);
            DialogC21578r.this.f79351f.setVisibility(8);
            DialogC21578r.this.f79352g.setVisibility(8);
            if (this.START_ANIM_MOVE == 2) {
                relativeLayout = DialogC21578r.this.f79351f;
                c21583w = new C21583w(90.0f, 0.0f, DialogC21578r.this.f79344J, DialogC21578r.this.f79345K, 0.0f, false);
            } else {
                relativeLayout = DialogC21578r.this.f79352g;
                c21583w = new C21583w(-90.0f, 0.0f, DialogC21578r.this.f79344J, DialogC21578r.this.f79345K, 0.0f, false);
            }
            if (relativeLayout == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            relativeLayout.setVisibility(0);
            relativeLayout.requestFocus();
            c21583w.setDuration(DialogC21578r.f79334Q);
            c21583w.setFillAfter(true);
            c21583w.setInterpolator(new DecelerateInterpolator());
            DialogC21578r.this.f79358m.startAnimation(c21583w);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.r$j */
    public interface j {
        /* renamed from: a */
        void mo84374a();
    }

    public DialogC21578r(Context context, boolean fromGroup) {
        this(context, fromGroup, false);
    }

    /* renamed from: M */
    public final void m85103M(int selectedItemPosition) {
        if (selectedItemPosition != -1) {
            Object item = this.f79339E.getItem(selectedItemPosition);
            if (!(item instanceof Resource)) {
                if (item instanceof GroupFolder) {
                    GroupFolder groupFolder = (GroupFolder) item;
                    h hVar = this.f79370y;
                    if (hVar != null) {
                        hVar.mo44002a(groupFolder.getId(), (Resource) item);
                        return;
                    }
                    return;
                }
                return;
            }
            Resource resource = (Resource) item;
            FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(resource);
            if (!this.f79367v) {
                m85101K(resource);
            } else if (this.f79370y != null) {
                C41950c.m169863q(this.f79346a, System.currentTimeMillis());
                this.f79370y.mo44002a(folderInfoM82692k.getCfid(), resource);
            }
        }
    }

    /* renamed from: W */
    public void m85113W(List<GroupFolder> groupFolders) {
        this.f79367v = true;
        ArrayList arrayList = new ArrayList();
        this.f79338D = arrayList;
        arrayList.addAll(groupFolders);
        m85097G();
    }

    public DialogC21578r(Context context, boolean fromGroup, boolean editMode) {
        this(context, fromGroup, editMode, null);
    }

    /* renamed from: A */
    public final Resource m85091A() {
        long j11 = this.f79340F;
        if (j11 == -1) {
            Resource resource = new Resource();
            resource.setCataid("100000017");
            resource.setCfid(-1L);
            resource.setKey("0");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cfid", -1);
                jSONObject.put("folderName", "根目录");
                resource.setContent(jSONObject.toString());
                return resource;
            } catch (JSONException e11) {
                e11.printStackTrace();
                return resource;
            }
        }
        Resource resourceM85092B = m85092B(j11);
        Resource resource2 = new Resource();
        resource2.setCataid("100000017");
        resource2.setKey(resourceM85092B.getKey());
        resource2.setCfid(resourceM85092B.getCfid());
        try {
            FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(resourceM85092B);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cfid", folderInfoM82692k.getCfid());
            jSONObject2.put("folderName", folderInfoM82692k.getFolderName());
            resource2.setContent(jSONObject2.toString());
            return resource2;
        } catch (JSONException e12) {
            e12.printStackTrace();
            return resource2;
        }
    }

    /* renamed from: B */
    public final Resource m85092B(long cfId) {
        for (Resource resource : this.f79335A) {
            if (ResourceClassBridge.m82692k(resource).getCfid() == this.f79340F) {
                return resource;
            }
        }
        return null;
    }

    /* renamed from: C */
    public final long m85093C(long id2) {
        for (Resource resource : this.f79335A) {
            if (ResourceClassBridge.m82692k(resource).getCfid() == this.f79340F) {
                return resource.getCfid();
            }
        }
        return -1L;
    }

    /* renamed from: E */
    public void m85095E(boolean isHide) {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f79346a.getSystemService("input_method");
        if (isHide) {
            inputMethodManager.hideSoftInputFromWindow(this.f79357l.getWindowToken(), 0);
        } else {
            this.f79357l.requestFocus();
            inputMethodManager.showSoftInput(this.f79357l, 1);
        }
    }

    /* renamed from: F */
    public final void m85096F() {
        super.setContentView(C8207R.layout.move_folder_layout2);
        this.f79347b = (TextView) findViewById(C8207R.id.tvMoveTitle);
        this.f79336B = (ListView) findViewById(C8207R.id.listView);
        ListFooter listFooter = new ListFooter(getContext());
        this.f79343I = listFooter;
        listFooter.setLoadEnable(false);
        this.f79336B.addFooterView(this.f79343I);
        this.f79336B.setOnScrollListener(new a());
        this.f79348c = (Button) findViewById(C8207R.id.btnOk);
        this.f79349d = (Button) findViewById(C8207R.id.btnCancel);
        this.f79350e = (Button) findViewById(C8207R.id.btnLeft);
        this.f79348c.setOnClickListener(this);
        this.f79349d.setOnClickListener(this);
        this.f79350e.setOnClickListener(this);
        if (!this.f79367v) {
            Button button = (Button) findViewById(C8207R.id.btnRight);
            this.f79353h = button;
            button.setVisibility(0);
            this.f79353h.setOnClickListener(this);
            this.f79358m = (RelativeLayout) findViewById(C8207R.id.rlContainer);
            this.f79351f = (RelativeLayout) findViewById(C8207R.id.rlMoveLayout);
            this.f79352g = (RelativeLayout) findViewById(C8207R.id.rlCreateFolderLayout);
            this.f79354i = (Button) findViewById(C8207R.id.btnCreateLeft);
            this.f79355j = (TextView) findViewById(C8207R.id.tvCreateTitle);
            this.f79356k = (Button) findViewById(C8207R.id.btnCreateRight);
            this.f79357l = (EditText) findViewById(C8207R.id.etCreateFolder);
            this.f79362q = (RelativeLayout) findViewById(C8207R.id.rl_private);
            this.f79363r = (RelativeLayout) findViewById(C8207R.id.rl_public);
            this.f79364s = (RelativeLayout) findViewById(C8207R.id.rl_friend);
            this.f79365t = (RadioGroup) findViewById(C8207R.id.rgFolderType);
            this.f79359n = findViewById(C8207R.id.pbWait);
            this.f79360o = (ImageView) findViewById(C8207R.id.iv_delete);
            this.f79356k.setText("保存");
            this.f79354i.setOnClickListener(this);
            this.f79356k.setOnClickListener(this);
            this.f79360o.setOnClickListener(this);
            this.f79362q.setOnClickListener(this);
            this.f79363r.setOnClickListener(this);
            this.f79364s.setOnClickListener(this);
            this.f79357l.addTextChangedListener(new b());
            this.f79365t.setOnCheckedChangeListener(new c());
        }
        m85104N();
    }

    /* renamed from: G */
    public final void m85097G() {
        if (this.f79367v) {
            this.f79338D.add(0, m85117z());
            this.f79337C = new ArrayList();
        } else {
            List<Resource> listM85098H = m85098H();
            this.f79337C.clear();
            this.f79337C.add(m85091A());
            this.f79337C.addAll(listM85098H);
            this.f79338D = new ArrayList();
        }
        C21581u c21581u = new C21581u(this.f79346a, this.f79337C, this.f79338D);
        this.f79339E = c21581u;
        c21581u.m85155c(new d());
        this.f79342H = -1;
        this.f79339E.m85158f(-1);
        this.f79336B.setAdapter((ListAdapter) this.f79339E);
    }

    /* renamed from: H */
    public final List<Resource> m85098H() {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : this.f79335A) {
            if (resource.getCfid() == this.f79340F) {
                arrayList.add(resource);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Resource resource2 = (Resource) it.next();
            if (resource2.getTopsign() == 1) {
                arrayList2.add(resource2);
                it.remove();
            }
        }
        arrayList.addAll(0, arrayList2);
        arrayList2.clear();
        return arrayList;
    }

    /* renamed from: L */
    public final void m85102L(final String name) {
        C21096e0 c21096e0 = new C21096e0();
        c21096e0.m83250w(true);
        c21096e0.mo890t(new f());
        c21096e0.m106456f(C21883s.m87274u3(this.f79340F + "", name, this.f79366u, this.f79346a));
    }

    /* renamed from: N */
    public final void m85104N() {
        if (this.f79357l.getText().length() > 0) {
            this.f79356k.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f79356k.setVisibility(0);
        } else {
            this.f79356k.setTextColor(Color.parseColor("#999999"));
            this.f79356k.setVisibility(0);
        }
    }

    /* renamed from: O */
    public DialogC21578r m85105O(h listener) {
        this.f79370y = listener;
        return this;
    }

    /* renamed from: P */
    public DialogC21578r m85106P(int textId) {
        this.f79347b.setText(textId);
        return this;
    }

    /* renamed from: Q */
    public DialogC21578r m85107Q(String text) {
        this.f79347b.setText(text);
        return this;
    }

    /* renamed from: R */
    public DialogC21578r m85108R(j listener) {
        this.f79371z = listener;
        return this;
    }

    /* renamed from: S */
    public void m85109S(long selectedFolderId) {
        this.f79340F = selectedFolderId;
    }

    /* renamed from: T */
    public void m85110T(long sourceFolderId) {
        this.f79341G = sourceFolderId;
    }

    /* renamed from: U */
    public final void m85111U(boolean isShowCreateFolder) {
        this.f79357l.setText("");
        if (!isShowCreateFolder) {
            this.f79351f.setVisibility(0);
            this.f79352g.setVisibility(8);
            return;
        }
        this.f79351f.setVisibility(8);
        this.f79352g.setVisibility(0);
        if (this.f79369x != 1 || this.f79340F != -1) {
            this.f79365t.setVisibility(8);
        } else {
            this.f79365t.setVisibility(0);
            this.f79365t.check(C8207R.id.rbPublic);
        }
    }

    /* renamed from: V */
    public void m85112V(List<Resource> mDataList) {
        if (mDataList == null) {
            m85099I();
        } else {
            this.f79337C = mDataList;
            m85097G();
        }
    }

    /* renamed from: X */
    public final void m85114X() {
        String strTrim = this.f79357l.getText().toString().trim();
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23606k(this.f79346a, "请输入内容").m23623s();
        } else {
            m85102L(strTrim);
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        if (this.f79367v) {
            dismiss();
            return;
        }
        long j11 = this.f79340F;
        if (j11 == -1) {
            dismiss();
        } else {
            this.f79340F = m85093C(j11);
            m85097G();
        }
    }

    /* renamed from: x */
    public final void m85115x(View animView, float startAngle, float toAngle, int btnType) {
        this.f79344J = this.f79358m.getWidth() / 2;
        this.f79345K = this.f79358m.getHeight() / 2;
        C21583w c21583w = new C21583w(startAngle, toAngle, this.f79344J, this.f79345K, 0.0f, true);
        c21583w.setDuration(f79334Q);
        c21583w.setFillAfter(true);
        c21583w.setInterpolator(new AccelerateInterpolator());
        c21583w.setAnimationListener(new g(btnType));
        animView.startAnimation(c21583w);
    }

    /* renamed from: z */
    public final GroupFolder m85117z() {
        GroupFolder groupFolder = new GroupFolder();
        groupFolder.setId(0L);
        groupFolder.setName(getContext().getString(C8207R.string.note_root));
        return groupFolder;
    }

    public DialogC21578r(Context context, boolean fromGroup, boolean editMode, List<Resource> resourcesList) {
        super(context, C8207R.style.customer_dialog);
        this.f79366u = 0;
        this.f79335A = new ArrayList();
        this.f79337C = new ArrayList();
        this.f79340F = -1L;
        this.f79341G = -1L;
        this.f79346a = context;
        this.f79367v = fromGroup;
        this.f79368w = editMode;
        this.f79361p = resourcesList;
        m85096F();
    }

    /* renamed from: D */
    public final boolean m85094D(Resource item) {
        FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(item);
        if (folderInfoM82692k.getCfid() == this.f79340F) {
            return false;
        }
        List<Resource> list = this.f79361p;
        if (list != null && !list.isEmpty()) {
            for (Resource resource : this.f79361p) {
                if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                    if (item.getCfid() == ResourceClassBridge.m82692k(resource).getCfid()) {
                        return false;
                    }
                }
            }
        }
        Iterator<Resource> it = this.f79335A.iterator();
        while (it.hasNext()) {
            if (it.next().getCfid() == folderInfoM82692k.getCfid()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: I */
    public final void m85099I() {
        C21586v.m85230F().m85262Q(getContext(), "100000017", new e());
    }

    /* renamed from: J */
    public final void m85100J(FolderInfo folder) {
        this.f79340F = folder.getCfid();
        this.f79366u = folder.getShareType();
        m85097G();
    }

    /* renamed from: K */
    public final void m85101K(Resource item) {
        if (!m85116y(item)) {
            C6518a.m23606k(this.f79346a, "不能移动到此目录").m23623s();
        } else if (this.f79370y != null) {
            C41950c.m169863q(this.f79346a, System.currentTimeMillis());
            this.f79370y.mo44002a(ResourceClassBridge.m82692k(item).getCfid(), item);
            dismiss();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f79348c)) {
            m85103M(this.f79339E.m85154b());
            if (this.f79367v) {
                dismiss();
            }
        } else if (!v11.equals(this.f79349d) && !v11.equals(this.f79350e)) {
            if (v11.equals(this.f79353h)) {
                m85111U(true);
                m85095E(false);
            } else if (v11.equals(this.f79354i)) {
                m85111U(false);
                m85095E(true);
            } else if (v11.equals(this.f79356k)) {
                m85114X();
            } else if (v11.equals(this.f79360o)) {
                this.f79357l.setText("");
            } else if (v11.equals(this.f79362q)) {
                this.f79365t.check(C8207R.id.rbPrivate);
            } else if (v11.equals(this.f79363r)) {
                this.f79365t.check(C8207R.id.rbPublic);
            } else if (v11.equals(this.f79364s)) {
                this.f79365t.check(C8207R.id.rbFriend);
            }
        } else {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: y */
    public final boolean m85116y(Resource item) {
        FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(item);
        List<Resource> list = this.f79361p;
        if (list != null && !list.isEmpty()) {
            for (Resource resource : this.f79361p) {
                if (folderInfoM82692k.getCfid() == resource.getCfid()) {
                    return false;
                }
                if (C26117w.m106852d(resource.getCataid(), "100000017") && ResourceClassBridge.m82692k(resource).getCfid() == folderInfoM82692k.getCfid()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public DialogC21578r(Context context, boolean fromGroup, boolean editMode, List<Resource> resourcesList, int from) {
        super(context, C8207R.style.customer_dialog);
        this.f79366u = 0;
        this.f79335A = new ArrayList();
        this.f79337C = new ArrayList();
        this.f79340F = -1L;
        this.f79341G = -1L;
        this.f79346a = context;
        this.f79367v = fromGroup;
        this.f79368w = editMode;
        this.f79361p = resourcesList;
        m85096F();
        this.f79369x = from;
    }

    public DialogC21578r(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f79366u = 0;
        this.f79335A = new ArrayList();
        this.f79337C = new ArrayList();
        this.f79340F = -1L;
        this.f79341G = -1L;
        this.f79346a = context;
        m85096F();
    }
}
