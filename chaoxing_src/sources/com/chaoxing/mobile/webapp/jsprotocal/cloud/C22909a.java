package com.chaoxing.mobile.webapp.jsprotocal.cloud;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p1063wv.C41243d;
import p716kf.C35305a;
import p899qv.C39327a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C23017d.f84933f)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22909a extends AbstractC22898a {

    /* renamed from: A */
    public static final int f84568A = 18692;

    /* renamed from: y */
    public static final int f84569y = 18689;

    /* renamed from: z */
    public static final int f84570z = 18691;

    /* renamed from: k */
    public View f84571k;

    /* renamed from: l */
    public boolean f84572l;

    /* renamed from: m */
    public boolean f84573m;

    /* renamed from: n */
    public int f84574n;

    /* renamed from: o */
    public List<String> f84575o;

    /* renamed from: p */
    public List<String> f84576p;

    /* renamed from: q */
    public int f84577q;

    /* renamed from: r */
    public String f84578r;

    /* renamed from: s */
    public MirrorConfig f84579s;

    /* renamed from: t */
    public int f84580t;

    /* renamed from: u */
    public String f84581u;

    /* renamed from: v */
    public String f84582v;

    /* renamed from: w */
    public int f84583w;

    /* renamed from: x */
    public Observer<List<Object>> f84584x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.a$a */
    public class a implements C40279a.g {
        public a() {
        }

        @Override // tf.C40279a.g
        /* renamed from: b */
        public void mo65745b(BottomItem item) {
            if (item.getId() == 3) {
                C22909a.this.m91959O();
            } else if (item.getId() == 2) {
                C22909a.this.m91957L();
            } else if (item.getId() == 1) {
                C22909a.this.m91958M();
            }
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.a$b */
    public class b implements Observer<List<Object>> {
        public b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList == null || selectedCloudList.isEmpty()) {
                return;
            }
            C22909a.this.m91962Q(selectedCloudList);
        }
    }

    /* renamed from: K */
    private List<BottomItem> m91956K() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m91960N(this.f84530a.getResources().getString(C8207R.string.mine_header_clond), 1));
        if (!C39327a.f143039q) {
            arrayList.add(m91960N(this.f84530a.getResources().getString(C8207R.string.pc_file), 2));
        }
        arrayList.add(m91960N(this.f84530a.getResources().getString(C8207R.string.pupop_window_local_file), 3));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m91957L() {
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM4497r = C2987b.m4497r(this.f84579s.getFid(), this.f84579s.getIsMirror(), this.f84579s.getMirrorConfig());
        int i11 = this.f84574n;
        int i12 = this.f84583w;
        if (i12 == -1) {
            i12 = 1;
        }
        webViewerParams.setUrl(C35305a.m140485p(strM4497r, null, i11, i12));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this.f84530a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        m91910k().startActivityForResult(intent, f84569y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m91958M() {
        int i11 = !this.f84572l ? 1 : 0;
        int i12 = !this.f84573m ? 1 : 0;
        CloudParams cloudParams = new CloudParams();
        cloudParams.setFolderEnable(i11);
        cloudParams.setTitleClickAble(i12);
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setFolderEnable(i11);
        cloudSelectRules.setTitleClickAble(i12);
        cloudSelectRules.setMaxCount(this.f84574n);
        cloudSelectRules.setSupportExp(this.f84575o);
        cloudSelectRules.setSubscribeSupportExp(this.f84576p);
        cloudSelectRules.setSubscribeCloudSupportExp(this.f84575o);
        cloudSelectRules.setChooseResource(this.f84577q);
        cloudSelectRules.setContainZTChapter(this.f84580t);
        cloudSelectRules.setIsMirror(this.f84579s.getIsMirror());
        cloudSelectRules.setFid(this.f84579s.getFid());
        cloudSelectRules.setMirrorConfig(this.f84579s.getMirrorConfig());
        if (!C33960f.m137137m(this.f84578r)) {
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(m91910k(), cloudSelectRules).observe(m91910k(), this.f84584x);
        } else {
            cloudSelectRules.setFilterType(this.f84578r);
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39766k(m91910k().getContext(), cloudSelectRules).observe(m91910k(), this.f84584x);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m91959O() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(m91910k().requireContext(), (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        m91910k().startActivityForResult(intent, f84570z);
    }

    /* renamed from: N */
    public final BottomItem m91960N(String string, int id2) {
        BottomItem bottomItem = new BottomItem();
        bottomItem.setTitle(string);
        bottomItem.setId(id2);
        return bottomItem;
    }

    /* renamed from: Q */
    public final void m91962Q(List<Object> selectedCloudList) {
        if (selectedCloudList == null) {
            return;
        }
        try {
            String strM107913D = C41243d.m166798a().m107913D(selectedCloudList);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("selectInfo", strM107913D);
            m91917r(this.f84532c, jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: R */
    public final void m91963R(List<BottomItem> list) {
        if (list == null) {
            list = new ArrayList<>();
            list.addAll(m91956K());
        }
        C40279a c40279a = new C40279a();
        c40279a.m163557B(this.f84530a, list, "", false);
        c40279a.m163576z(this.f84536g);
        c40279a.m163574x(new a());
    }

    /* renamed from: S */
    public final void m91964S(JSONArray joOptions) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < joOptions.length(); i11++) {
            try {
                BottomItem bottomItem = new BottomItem();
                bottomItem.setTitle(((JSONObject) joOptions.get(i11)).optString("name"));
                bottomItem.setId(((JSONObject) joOptions.get(i11)).optInt("type"));
                arrayList.add(bottomItem);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        m91963R(arrayList);
    }

    public C22909a(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84572l = false;
        this.f84573m = true;
        this.f84574n = 10;
        this.f84575o = new ArrayList();
        this.f84576p = new ArrayList();
        this.f84583w = -1;
        this.f84584x = new b();
    }

    /* renamed from: P */
    public final void m91961P(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            this.f84575o.clear();
            JSONObject jSONObject = new JSONObject(value);
            this.f84572l = jSONObject.optBoolean("folderEnable", false);
            this.f84573m = jSONObject.optBoolean("titleClick", false);
            this.f84574n = jSONObject.optInt("maxSize", 10);
            int iOptInt = jSONObject.optInt("chooseCloudFile", 0);
            this.f84578r = jSONObject.optString("filterType");
            this.f84579s = new MirrorConfig(jSONObject.optString("fid"), jSONObject.optInt("isMirror", 0), jSONObject.optString("mirrorConfig", ""));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(ResourceSelectorFragment.f79084W);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("optionsData");
            this.f84581u = jSONObject.optString("uploadParams");
            this.f84582v = jSONObject.optString("uploadConfig");
            this.f84583w = jSONObject.optInt("uploadType");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    this.f84575o.add((String) jSONArrayOptJSONArray.get(i11));
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("cataidList");
            if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                for (int i12 = 0; i12 < jSONArrayOptJSONArray3.length(); i12++) {
                    this.f84576p.add((String) jSONArrayOptJSONArray3.get(i12));
                }
            }
            this.f84577q = jSONObject.optInt("containRes", 0);
            this.f84580t = jSONObject.optInt("containZTChapter", 1);
            if (jSONArrayOptJSONArray2 != null) {
                m91964S(jSONArrayOptJSONArray2);
            } else if (iOptInt == 1) {
                m91958M();
            } else {
                m91963R(null);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        Parcelable[] parcelableArrayExtra;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 18689) {
            if (resultCode == -1 && data != null) {
                m91917r("CLIENT_WEB_EXTRAINFO", data.getStringExtra("value"));
                return;
            }
            return;
        }
        if (requestCode == 18691) {
            if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                ArrayList arrayList = new ArrayList();
                for (CxFile cxFile : cxFileArr) {
                    arrayList.add(cxFile.uri());
                }
                UploadParams uploadParams = new UploadParams();
                uploadParams.setDestination("");
                uploadParams.setMode(2);
                uploadParams.setMirrorConfig(this.f84579s);
                String str = this.f84581u;
                if (str != null) {
                    uploadParams.setUploadParams(str);
                }
                String str2 = this.f84582v;
                if (str2 != null) {
                    uploadParams.setUploadConfig(str2);
                }
                m91910k().startActivityForResult(C10363n.m39540a(m91910k().getContext(), arrayList, uploadParams), f84568A);
                return;
            }
            return;
        }
        if (requestCode == 18692 && resultCode == -1 && data != null) {
            ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("data");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(parcelableArrayListExtra);
            m91962Q(arrayList2);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m91961P(value);
    }
}
