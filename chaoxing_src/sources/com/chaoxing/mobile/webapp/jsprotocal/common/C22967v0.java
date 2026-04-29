package com.chaoxing.mobile.webapp.jsprotocal.common;

import ae.C0133a;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import ax.C2815a;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.imports.ImportFileInfo;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.Result;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_PREVIEW_IMAGES")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22967v0 extends AbstractC22898a {

    /* renamed from: n */
    public static final int f84812n = 65280;

    /* renamed from: k */
    public int f84813k;

    /* renamed from: l */
    public String f84814l;

    /* renamed from: m */
    public MirrorConfig f84815m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.v0$a */
    public class a extends C2815a<Map<String, String>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.v0$b */
    public class b implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ String f84817a;

        public b(final String val$filePath) {
            this.f84817a = val$filePath;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
            C6518a.m23606k(C22967v0.this.f84530a, "图片正在上传，请稍后").m23623s();
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            CloudDiskFile1 cloudDiskFile1;
            if (result.getStatus() == 1 && (cloudDiskFile1 = (CloudDiskFile1) result.getData()) != null && !C33960f.m137127c(cloudDiskFile1.getObjectId())) {
                C22967v0.this.m92229I(this.f84817a, cloudDiskFile1.getObjectId(), cloudDiskFile1.getResid());
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m92229I(String path, String objectid, String resid) {
        File file = new File(path);
        if (file.exists()) {
            try {
                String name = file.getName();
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1);
                jSONObject.put("name", name);
                jSONObject.put("type", MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring));
                jSONObject.put("objectid", objectid);
                jSONObject.put("resid", resid);
                jSONArray.put(jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("files", jSONArray);
                m91917r("CLIENT_PREVIEW_IMAGES", jSONObject2.toString());
                if (this.f84813k == 1) {
                    file.delete();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: J */
    private void m92230J(final String filePath) {
        CloudUploadConfig cloudUploadConfig;
        ImportFileInfo importFileInfo = new ImportFileInfo(filePath);
        if (C33960f.m137137m(this.f84814l)) {
            cloudUploadConfig = new CloudUploadConfig();
            cloudUploadConfig.setUploadConfigs((Map) C0133a.m638c(this.f84814l, new a().m2969g()));
        } else {
            cloudUploadConfig = null;
        }
        C10807b.m41066p().m41082x(this.f84815m);
        C10807b.m41066p().m41068B(Uri.fromFile(importFileInfo), cloudUploadConfig, new b(filePath));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106867s(value)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("showIndex");
            this.f84814l = jSONObject.optString("uploadConfig");
            this.f84815m = new MirrorConfig(jSONObject.optString("fid"), jSONObject.optInt("isMirror", 0), jSONObject.optString("mirrorConfig", ""));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("imageUrls");
            Pattern patternCompile = Pattern.compile("/[0-9]*[0-9]_[0-9]*[0-9]/");
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                TopicImage topicImage = new TopicImage();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                String strOptString = jSONObjectOptJSONObject.optString("imageUrl");
                int iOptInt2 = jSONObjectOptJSONObject.optInt("edit");
                String strOptString2 = jSONObjectOptJSONObject.optString("originUrl");
                int iOptInt3 = jSONObjectOptJSONObject.optInt(EditImageActivity.f23953X);
                int iOptInt4 = jSONObjectOptJSONObject.optInt("getOriginSize");
                this.f84813k = jSONObjectOptJSONObject.optInt("showReview");
                if (C26117w.m106865q(strOptString2) && strOptString.contains("star3")) {
                    if (!strOptString.contains("/origin/")) {
                        strOptString2 = patternCompile.matcher(strOptString).replaceAll("/origin/");
                    }
                    if (C26117w.m106865q(strOptString2)) {
                        strOptString2 = strOptString;
                    }
                }
                PreviewConfig previewConfig = new PreviewConfig();
                previewConfig.setEdit(iOptInt2);
                previewConfig.setShowOpt(iOptInt3);
                previewConfig.setShowReview(this.f84813k);
                previewConfig.setGetOriginSize(iOptInt4);
                topicImage.setConfig(previewConfig);
                topicImage.setLitimg(strOptString);
                topicImage.setImgUrl(strOptString2);
                arrayList.add(topicImage);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            TopicImageViewerActivity.m60139K5(m91910k(), arrayList, iOptInt, true, false, 65280);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C22967v0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65280 && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra("filePath");
            if (!C26117w.m106867s(stringExtra) && new File(stringExtra).exists()) {
                m92230J(stringExtra);
            }
        }
    }
}
