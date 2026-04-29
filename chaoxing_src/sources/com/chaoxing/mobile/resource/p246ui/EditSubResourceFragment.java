package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.C21080a;
import com.chaoxing.mobile.resource.C21129h;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.C21591w;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.C21579s;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ml.C37773j;
import okhttp3.FormBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1161zl.C41950c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class EditSubResourceFragment extends DefaultFragment implements View.OnClickListener, AdapterView.OnItemClickListener, DataLoader.OnCompleteListener {

    /* renamed from: D */
    public static final String f78564D = "CANCEL_CLASS_LIST";

    /* renamed from: E */
    public static final int f78565E = 65143;

    /* renamed from: F */
    public static final int f78566F = 64245;

    /* renamed from: A */
    public Context f78567A;

    /* renamed from: g */
    public View f78570g;

    /* renamed from: h */
    public View f78571h;

    /* renamed from: i */
    public DragSortListView f78572i;

    /* renamed from: j */
    public Button f78573j;

    /* renamed from: k */
    public Button f78574k;

    /* renamed from: l */
    public Button f78575l;

    /* renamed from: m */
    public TextView f78576m;

    /* renamed from: n */
    public TextView f78577n;

    /* renamed from: o */
    public TextView f78578o;

    /* renamed from: p */
    public View f78579p;

    /* renamed from: r */
    public C21579s f78581r;

    /* renamed from: v */
    public boolean f78585v;

    /* renamed from: w */
    public C21591w f78586w;

    /* renamed from: x */
    public C21129h f78587x;

    /* renamed from: y */
    public int f78588y;

    /* renamed from: q */
    public List<Resource> f78580q = new ArrayList();

    /* renamed from: s */
    public long f78582s = 0;

    /* renamed from: t */
    public long f78583t = -1;

    /* renamed from: u */
    public ArrayList<Resource> f78584u = new ArrayList<>();

    /* renamed from: z */
    public Handler f78589z = new Handler();

    /* renamed from: B */
    public int f78568B = -1;

    /* renamed from: C */
    public int f78569C = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$a */
    public class C21368a implements DragSortListView.InterfaceC29071j {
        public C21368a() {
        }

        @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
        /* renamed from: U */
        public void mo27104U(int from, int to2) {
            if (from == to2) {
                return;
            }
            Resource resourceM85124b = EditSubResourceFragment.this.f78581r.getItem(from);
            Resource resourceM85124b2 = EditSubResourceFragment.this.f78581r.getItem(to2);
            if (resourceM85124b.getTopsign() != 1 || resourceM85124b2.getTopsign() == 1) {
                if (resourceM85124b2.getTopsign() != 1 || resourceM85124b.getTopsign() == 1) {
                    EditSubResourceFragment.this.f78575l.setVisibility(0);
                    if (EditSubResourceFragment.this.f78568B == -1 || EditSubResourceFragment.this.f78569C == -1) {
                        EditSubResourceFragment.this.f78568B = from;
                        EditSubResourceFragment.this.f78569C = to2;
                    }
                    EditSubResourceFragment editSubResourceFragment = EditSubResourceFragment.this;
                    editSubResourceFragment.f78568B = Math.min(editSubResourceFragment.f78568B, from);
                    EditSubResourceFragment editSubResourceFragment2 = EditSubResourceFragment.this;
                    editSubResourceFragment2.f78568B = Math.min(editSubResourceFragment2.f78568B, to2);
                    EditSubResourceFragment editSubResourceFragment3 = EditSubResourceFragment.this;
                    editSubResourceFragment3.f78569C = Math.max(editSubResourceFragment3.f78569C, from);
                    EditSubResourceFragment editSubResourceFragment4 = EditSubResourceFragment.this;
                    editSubResourceFragment4.f78569C = Math.max(editSubResourceFragment4.f78569C, to2);
                    EditSubResourceFragment.this.f78585v = true;
                    EditSubResourceFragment.this.f78580q.add(to2, (Resource) EditSubResourceFragment.this.f78580q.remove(from));
                    EditSubResourceFragment.this.f78581r.notifyDataSetChanged();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$b */
    public class C21369b implements C21579s.c {
        public C21369b() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21579s.c
        /* renamed from: a */
        public boolean mo84369a(Resource resource) {
            Iterator it = EditSubResourceFragment.this.f78584u.iterator();
            while (it.hasNext()) {
                Resource resource2 = (Resource) it.next();
                if (C26117w.m106852d(resource2.getCataid(), resource.getCataid()) && C26117w.m106852d(resource2.getKey(), resource.getKey())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21579s.c
        /* renamed from: b */
        public void mo84370b(Resource resource) {
            Iterator it = EditSubResourceFragment.this.f78584u.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Resource resource2 = (Resource) it.next();
                if (C26117w.m106852d(resource2.getCataid(), resource.getCataid()) && C26117w.m106852d(resource2.getKey(), resource.getKey())) {
                    it.remove();
                    break;
                }
            }
            EditSubResourceFragment.this.m84367U9();
            EditSubResourceFragment.this.m84368V9();
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21579s.c
        /* renamed from: c */
        public void mo84371c(Resource resource) {
            EditSubResourceFragment.this.f78584u.add(resource);
            EditSubResourceFragment.this.m84367U9();
            EditSubResourceFragment.this.m84368V9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$c */
    public class C21370c implements C21586v.x {
        public C21370c() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.x
        /* renamed from: a */
        public void mo84372a() {
            EditSubResourceFragment.this.f78571h.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.resource.C21586v.x
        /* renamed from: b */
        public void mo84373b(long folderId, List<Resource> list, Account user) {
            EditSubResourceFragment.this.f78571h.setVisibility(8);
            ArrayList arrayList = new ArrayList();
            for (Resource resource : list) {
                if (!C26117w.m106852d(resource.getCataid(), "0") && !C26117w.m106852d(resource.getCataid(), "100000004") && !C26117w.m106852d(resource.getCataid(), "100000013")) {
                    if (resource.getTopsign() == 1) {
                        if (EditSubResourceFragment.this.f78588y == 1) {
                            arrayList.add(resource);
                        }
                    } else if (EditSubResourceFragment.this.f78588y != 1) {
                        arrayList.add(resource);
                    }
                }
            }
            EditSubResourceFragment.this.f78580q.clear();
            EditSubResourceFragment.this.f78580q.addAll(arrayList);
            EditSubResourceFragment.this.f78581r.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$d */
    public class DialogInterfaceOnClickListenerC21371d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f78593a;

        public DialogInterfaceOnClickListenerC21371d(final CustomerDialog val$cd) {
            this.f78593a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f78593a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$e */
    public class DialogInterfaceOnClickListenerC21372e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21372e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            EditSubResourceFragment.this.m84366T9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$f */
    public class RunnableC21373f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public RunnableC21373f(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C21586v.m85230F().m85267V(this.val$context);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$g */
    public class C21374g implements DialogC21578r.h {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f78596a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Context val$appContext;
            final /* synthetic */ Resource val$folder;
            final /* synthetic */ long val$folderId;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$g$a$a, reason: collision with other inner class name */
            public class RunnableC42136a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                final /* synthetic */ Result val$result;

                public RunnableC42136a(final Result val$result) {
                    this.val$result = val$result;
                }

                @Override // java.lang.Runnable
                public void run() {
                    int iIndexOf;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (EditSubResourceFragment.this.m24547l9()) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    EditSubResourceFragment.this.f78571h.setVisibility(8);
                    if (this.val$result.getStatus() == 1) {
                        int iM155423x = C37773j.m155402w(a.this.val$appContext).m155423x() - C21374g.this.f78596a.size();
                        for (int i11 = 0; i11 < C21374g.this.f78596a.size(); i11++) {
                            Resource resource = (Resource) C21374g.this.f78596a.get(i11);
                            if (a.this.val$folderId != resource.getCfid()) {
                                if (EditSubResourceFragment.this.f78568B >= 0 && EditSubResourceFragment.this.f78569C >= 0 && (iIndexOf = EditSubResourceFragment.this.f78580q.indexOf(resource)) != -1) {
                                    if (iIndexOf <= EditSubResourceFragment.this.f78568B) {
                                        EditSubResourceFragment.m84343J9(EditSubResourceFragment.this);
                                        EditSubResourceFragment.m84346M9(EditSubResourceFragment.this);
                                    } else if (iIndexOf <= EditSubResourceFragment.this.f78569C) {
                                        EditSubResourceFragment.m84346M9(EditSubResourceFragment.this);
                                    }
                                    if (EditSubResourceFragment.this.f78568B < 0) {
                                        EditSubResourceFragment.this.f78568B = 0;
                                    }
                                    if (EditSubResourceFragment.this.f78569C < 0) {
                                        EditSubResourceFragment.this.f78569C = 0;
                                    }
                                }
                                resource.setCfid(a.this.val$folderId);
                                EditSubResourceFragment.this.f78580q.remove(resource);
                                EditSubResourceFragment.this.f78581r.notifyDataSetChanged();
                                a aVar = a.this;
                                if (aVar.val$folderId != -1) {
                                    C21586v.m85231G(EditSubResourceFragment.this.getContext()).m85287p0(EditSubResourceFragment.this.getContext(), resource, ((FolderInfo) a.this.val$folder.getContents()).getShareType());
                                }
                                resource.setOrder(iM155423x);
                                C37773j.m155402w(a.this.val$appContext).m155403A(resource);
                                iM155423x++;
                            }
                        }
                        C21586v.m85230F().m85267V(EditSubResourceFragment.this.getActivity());
                        C6518a.m23606k(EditSubResourceFragment.this.getActivity(), this.val$result.getMessage()).m23623s();
                        EditSubResourceFragment.this.getActivity().setResult(-1);
                        EditSubResourceFragment.this.getActivity().finish();
                    } else {
                        C6518a.m23606k(EditSubResourceFragment.this.getActivity(), this.val$result.getMessage()).m23623s();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a(final long val$folderId, final Context val$appContext, final Resource val$folder) {
                this.val$folderId = val$folderId;
                this.val$appContext = val$appContext;
                this.val$folder = val$folder;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Result result = new Result();
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = C21374g.this.f78596a.iterator();
                    while (it.hasNext()) {
                        Resource resource = (Resource) it.next();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("cataid", resource.getCataid());
                        jSONObject.put("key", resource.getKey());
                        jSONArray.put(jSONObject);
                    }
                    String strM106679l = C26107m.m106679l(C21883s.m86751K5(), new FormBody.Builder().add("uid", AccountManager.m97946E().m97969F().getUid()).add("cfid", this.val$folderId + "").add("data", jSONArray.toString()).build());
                    if (!C26117w.m106865q(strM106679l)) {
                        if (new JSONObject(strM106679l).optInt("result") == 1) {
                            result.setStatus(1);
                            result.setMessage("操作成功");
                        } else {
                            result.setMessage("操作失败");
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    DataParser.processError(this.val$appContext, result, e11, null);
                }
                EditSubResourceFragment.this.f78589z.post(new RunnableC42136a(result));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C21374g(final ArrayList val$listRes) {
            this.f78596a = val$listRes;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
        /* renamed from: a */
        public void mo44002a(final long folderId, final Resource folder) {
            if (folderId == EditSubResourceFragment.this.f78583t) {
                return;
            }
            EditSubResourceFragment.this.f78575l.setEnabled(false);
            EditSubResourceFragment.this.f78571h.setVisibility(0);
            new Thread(new a(folderId, EditSubResourceFragment.this.getActivity().getApplicationContext(), folder)).start();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$h */
    public class C21375h implements DialogC21578r.j {
        public C21375h() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.j
        /* renamed from: a */
        public void mo84374a() {
            EditSubResourceFragment.this.m84353W9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$i */
    public class C21376i implements C21586v.x {
        public C21376i() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.x
        /* renamed from: b */
        public void mo84373b(long folderId, List<Resource> resourceList, Account user) {
            EditSubResourceFragment.this.f78580q.clear();
            EditSubResourceFragment.this.f78580q.addAll(resourceList);
            EditSubResourceFragment.this.f78581r.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.resource.C21586v.x
        /* renamed from: a */
        public void mo84372a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$j */
    public class C21377j implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f78600a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$j$a */
        public class a implements DataLoader.OnCompleteListener {
            public a() {
            }

            @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
            public void onCompleteInBackground(Context context, int id2, Result data) {
                String rawData = data.getRawData();
                if (!C26117w.m106865q(rawData)) {
                    try {
                        JSONObject jSONObject = new JSONObject(rawData);
                        if (jSONObject.optInt("result") == 1) {
                            data.setStatus(1);
                            data.setMessage(jSONObject.optString("msg"));
                            Iterator it = EditSubResourceFragment.this.f78584u.iterator();
                            while (it.hasNext()) {
                                Resource resource = (Resource) it.next();
                                C37773j.m155402w(context).m155412l(resource.getOwner(), resource.getCataid(), resource.getKey());
                            }
                            return;
                        }
                        data.setMessage(jSONObject.optString("errorMsg"));
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }

        public C21377j(HashMap<String, String> fieldsMap) {
            this.f78600a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int iIndexOf;
            EditSubResourceFragment.this.f78571h.setVisibility(8);
            EditSubResourceFragment.this.getLoaderManager().destroyLoader(EditSubResourceFragment.f78566F);
            if (data.getStatus() != 1) {
                C6518a.m23606k(EditSubResourceFragment.this.f20928d, data.getMessage()).m23623s();
                return;
            }
            Iterator it = EditSubResourceFragment.this.f78584u.iterator();
            while (it.hasNext()) {
                Resource resource = (Resource) it.next();
                Iterator it2 = EditSubResourceFragment.this.f78580q.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Resource resource2 = (Resource) it2.next();
                        if (C26117w.m106852d(resource.getCataid(), resource2.getCataid()) && C26117w.m106852d(resource.getKey(), resource2.getKey())) {
                            if (EditSubResourceFragment.this.f78568B >= 0 && EditSubResourceFragment.this.f78569C >= 0 && (iIndexOf = EditSubResourceFragment.this.f78580q.indexOf(resource2)) != -1) {
                                if (iIndexOf <= EditSubResourceFragment.this.f78568B) {
                                    EditSubResourceFragment.m84343J9(EditSubResourceFragment.this);
                                    EditSubResourceFragment.m84346M9(EditSubResourceFragment.this);
                                } else if (iIndexOf <= EditSubResourceFragment.this.f78569C) {
                                    EditSubResourceFragment.m84346M9(EditSubResourceFragment.this);
                                }
                                if (EditSubResourceFragment.this.f78568B < 0) {
                                    EditSubResourceFragment.this.f78568B = 0;
                                }
                                if (EditSubResourceFragment.this.f78569C < 0) {
                                    EditSubResourceFragment.this.f78569C = 0;
                                }
                            }
                            it2.remove();
                        }
                    }
                }
            }
            EditSubResourceFragment.this.f78584u.clear();
            EditSubResourceFragment.this.f78581r.notifyDataSetChanged();
            C6518a.m23606k(EditSubResourceFragment.this.f20928d, data.getMessage()).m23623s();
            C21586v.m85230F().m85267V(EditSubResourceFragment.this.getActivity());
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 64245) {
                args.putSerializable("fieldsMap", this.f78600a);
                DataLoader dataLoader = new DataLoader(EditSubResourceFragment.this.f20928d, args);
                dataLoader.setOnCompleteListener(new a());
                return dataLoader;
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.EditSubResourceFragment$k */
    public final class C21378k implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f78603a;

        public C21378k(HashMap<String, String> fieldsMap) {
            this.f78603a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            EditSubResourceFragment.this.getLoaderManager().destroyLoader(id2);
            EditSubResourceFragment.this.f78575l.setEnabled(false);
            EditSubResourceFragment.this.f78571h.setVisibility(8);
            if (id2 == 65143) {
                EditSubResourceFragment.this.getActivity().finish();
            } else {
                C6518a.m23606k(EditSubResourceFragment.this.f20928d, data.getMessage()).m23623s();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65143) {
                args.putSerializable("fieldsMap", this.f78603a);
                DataLoader dataLoader = new DataLoader(EditSubResourceFragment.this.f20928d, args);
                dataLoader.setOnCompleteListener(EditSubResourceFragment.this);
                return dataLoader;
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: J9 */
    public static /* synthetic */ int m84343J9(EditSubResourceFragment editSubResourceFragment) {
        int i11 = editSubResourceFragment.f78568B;
        editSubResourceFragment.f78568B = i11 - 1;
        return i11;
    }

    /* renamed from: M9 */
    public static /* synthetic */ int m84346M9(EditSubResourceFragment editSubResourceFragment) {
        int i11 = editSubResourceFragment.f78569C;
        editSubResourceFragment.f78569C = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m84353W9() {
        long jM169852f = C41950c.m169852f(this.f20928d);
        if (jM169852f != this.f78582s) {
            m84357aa();
            this.f78582s = jM169852f;
        }
    }

    /* renamed from: X9 */
    private void m84354X9(View rootView) {
        this.f78572i = (DragSortListView) rootView.findViewById(C8207R.id.listView);
        this.f78576m = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        Button button = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f78573j = button;
        button.setVisibility(0);
        this.f78573j.setOnClickListener(this);
        Button button2 = (Button) rootView.findViewById(C8207R.id.btnLeft2);
        this.f78574k = button2;
        button2.setText(this.f20928d.getString(C8207R.string.bookCollections_SelectAll));
        this.f78574k.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f78574k.setOnClickListener(this);
        this.f78574k.setVisibility(0);
        Button button3 = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f78575l = button3;
        button3.setText(this.f20928d.getString(C8207R.string.bookCollections_OK));
        this.f78575l.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f78575l.setOnClickListener(this);
        this.f78575l.setVisibility(8);
        this.f78571h = rootView.findViewById(C8207R.id.vsWait);
        this.f78577n = (TextView) rootView.findViewById(C8207R.id.tvMove);
        this.f78578o = (TextView) rootView.findViewById(C8207R.id.tvDelete);
        this.f78579p = rootView.findViewById(C8207R.id.edit_container);
        this.f78576m.setText(this.f20928d.getString(C8207R.string.bookCollections_longclick));
        this.f78577n.setOnClickListener(this);
        this.f78578o.setOnClickListener(this);
        this.f78572i.setOnItemClickListener(this);
        this.f78572i.setDropListener(new C21368a());
        m84368V9();
    }

    /* renamed from: Y9 */
    private boolean m84355Y9() {
        if (this.f78584u.size() == this.f78580q.size()) {
            return true;
        }
        for (Resource resource : this.f78580q) {
            if (!C26117w.m106852d(resource.getCataid(), "0") && !this.f78584u.contains(resource)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ba */
    private void m84358ba() {
        if (this.f78584u.isEmpty()) {
            C6518a.m23606k(this.f20928d, "没有选中任何文件").m23623s();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f78584u);
        C21080a c21080a = new C21080a(getActivity());
        c21080a.m83133e(C8207R.string.sub_moveToFolder);
        c21080a.m83132d(new C21374g(arrayList));
        c21080a.m83131c(new C21375h());
        c21080a.m83136h(((Resource) arrayList.get(0)).getCfid(), -1L, false, true, arrayList);
    }

    /* renamed from: da */
    private void m84360da() {
        if (this.f78568B < 0 || this.f78569C < 0 || this.f78580q.size() < 2) {
            getActivity().finish();
            return;
        }
        if (CommonUtils.isFastClick()) {
            return;
        }
        int i11 = this.f78568B;
        Resource resource = i11 + (-1) >= 0 ? this.f78580q.get(i11 - 1) : null;
        Resource resource2 = this.f78569C + 1 < this.f78580q.size() ? this.f78580q.get(this.f78569C + 1) : null;
        ArrayList<Resource> arrayList = new ArrayList();
        arrayList.addAll(this.f78580q.subList(this.f78568B, this.f78569C + 1));
        try {
            HashMap map = new HashMap();
            map.put("cfid", this.f78583t + "");
            if (resource != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cataid", resource.getCataid());
                jSONObject.put("key", resource.getKey());
                map.put("upper", jSONObject.toString());
            }
            if (resource2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("cataid", resource2.getCataid());
                jSONObject2.put("key", resource2.getKey());
                map.put("lower", jSONObject2.toString());
            }
            JSONArray jSONArray = new JSONArray();
            for (Resource resource3 : arrayList) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("cataid", resource3.getCataid());
                jSONObject3.put("key", resource3.getKey());
                jSONArray.put(jSONObject3);
            }
            map.put("channelList", jSONArray.toString());
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", C21883s.m87028dc());
            this.f78575l.setEnabled(false);
            this.f78571h.setVisibility(0);
            getLoaderManager().initLoader(f78565E, bundle, new C21378k(map));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: T9 */
    public final void m84366T9() {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<Resource> it = this.f78584u.iterator();
            while (it.hasNext()) {
                Resource next = it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cataid", next.getCataid());
                jSONObject.put("key", next.getKey());
                jSONArray.put(jSONObject);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (jSONArray.length() == 0) {
            return;
        }
        String strM86886U = C21883s.m86886U(AccountManager.m97946E().m97969F().getUid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86886U);
        HashMap map = new HashMap();
        try {
            map.put("data", jSONArray.toString());
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        getLoaderManager().initLoader(f78566F, bundle, new C21377j(map));
        this.f78571h.setVisibility(0);
    }

    /* renamed from: V9 */
    public final void m84368V9() {
        ArrayList<Resource> arrayList = this.f78584u;
        if (arrayList == null || arrayList.isEmpty()) {
            this.f78577n.setClickable(false);
            this.f78578o.setClickable(false);
            this.f78577n.setTextColor(Color.parseColor("#999999"));
            this.f78578o.setTextColor(Color.parseColor("#999999"));
            this.f78577n.setBackgroundColor(0);
            this.f78578o.setBackgroundColor(0);
            return;
        }
        this.f78577n.setClickable(true);
        this.f78578o.setClickable(true);
        this.f78577n.setTextColor(-1);
        this.f78578o.setTextColor(-1);
        this.f78577n.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_move));
        this.f78578o.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
    }

    /* renamed from: Z9 */
    private void m84356Z9() {
        C21586v.m85230F().m85260O(getActivity(), this.f78583t, new C21370c());
    }

    /* renamed from: aa */
    private void m84357aa() {
        C21586v.m85230F().m85260O(getActivity(), this.f78583t, new C21376i());
    }

    /* renamed from: ca */
    private void m84359ca() {
        if (m84355Y9()) {
            this.f78584u.clear();
        } else {
            this.f78584u.clear();
            for (Resource resource : this.f78580q) {
                if (!C26117w.m106852d(resource.getCataid(), "0")) {
                    this.f78584u.add(resource);
                }
            }
        }
        this.f78581r.notifyDataSetChanged();
        m84367U9();
        m84368V9();
    }

    /* renamed from: U9 */
    public final void m84367U9() {
        if (m84355Y9()) {
            this.f78574k.setText(this.f20928d.getString(C8207R.string.bookCollections_canselSelectAll));
        } else {
            this.f78574k.setText(this.f20928d.getString(C8207R.string.bookCollections_SelectAll));
        }
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        C21579s c21579s = new C21579s(getActivity(), this.f78580q);
        this.f78581r = c21579s;
        c21579s.m85126d(new C21369b());
        this.f78572i.setAdapter((ListAdapter) this.f78581r);
        m84356Z9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            getActivity().finish();
        } else if (id2 == C8207R.id.btnLeft2) {
            m84359ca();
        } else if (id2 == C8207R.id.btnRight) {
            m84360da();
        } else if (id2 == C8207R.id.tvMove) {
            m84358ba();
        } else if (id2 == C8207R.id.tvDelete) {
            if (this.f78584u.isEmpty()) {
                C6518a.m23606k(this.f20928d, "没有选中任何文件").m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else {
                CustomerDialog customerDialog = new CustomerDialog(this.f20928d);
                customerDialog.m24858C(getString(C8207R.string.something_xuexitong_isdelete));
                customerDialog.m24864I(getString(C8207R.string.something_xuexitong_cancle), new DialogInterfaceOnClickListenerC21371d(customerDialog));
                customerDialog.m24869N(getString(C8207R.string.something_xuexitong_ok), new DialogInterfaceOnClickListenerC21372e());
                customerDialog.show();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(final Context context, int loaderId, Result result) {
        if (!AccountManager.m97946E().m98012c0() && loaderId == 65143) {
            DataParser.parseObject(context, result, SortResult.class);
            if (result.getStatus() == 1) {
                SortResult sortResult = (SortResult) result.getData();
                if (sortResult.getSuccessList() == null) {
                    sortResult.setSuccessList(new ArrayList());
                }
                for (SortResource sortResource : sortResult.getSuccessList()) {
                    Resource resource = new Resource();
                    resource.setOwner(AccountManager.m97946E().m97969F().getUid());
                    resource.setUnitId(AccountManager.m97946E().m97969F().getFid());
                    resource.setCataid(sortResource.getCataid());
                    resource.setKey(sortResource.getKey());
                    resource.setOrder(sortResource.getNorder());
                    C37773j.m155402w(this.f78567A).m155405C(resource, resource.getOrder());
                }
                result.setMessage("操作成功");
                this.f78589z.post(new RunnableC21373f(context));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f78567A = getActivity().getApplicationContext();
        this.f78582s = C41950c.m169852f(this.f20928d);
        Bundle arguments = getArguments();
        this.f78583t = arguments.getLong("folderId", -1L);
        this.f78588y = arguments.getInt("editMode", 0);
        this.f78586w = C21591w.m85350n();
        this.f78587x = new C21129h(this.f20928d);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View view = getView();
        this.f78570g = view;
        if (view == null) {
            View viewInflate = inflater.inflate(C8207R.layout.resource_edit_layout, (ViewGroup) null);
            this.f78570g = viewInflate;
            m84354X9(viewInflate);
        }
        ViewGroup viewGroup = (ViewGroup) this.f78570g.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f78570g);
        }
        View view2 = this.f78570g;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Resource resource = (Resource) parent.getItemAtPosition(position);
        if (C26117w.m106852d(resource.getCataid(), "0")) {
            AppInfo appInfo = (AppInfo) ResourceClassBridge.m82675A(resource);
            if (C26117w.m106852d(appInfo.getAppId(), this.f20928d.getResources().getString(C8207R.string.site_id_my_bookshelf))) {
                C6518a.m23606k(this.f20928d, "亲，书架只能参与排序哦！").m23623s();
            } else if (C26117w.m106852d(appInfo.getAppId(), this.f20928d.getResources().getString(C8207R.string.site_id_my_download))) {
                C6518a.m23606k(this.f20928d, "亲，我的下载只能参与排序哦！").m23623s();
            }
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        ((CheckBox) view.findViewById(C8207R.id.cb_check)).setChecked(!r1.isChecked());
        NBSActionInstrumentation.onItemClickExit();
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
