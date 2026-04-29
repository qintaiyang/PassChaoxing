package com.chaoxing.mobile.clouddisk;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDetailsResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudListResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.mobile.clouddisk.upload.C10818m;
import com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g;
import com.chaoxing.study.account.AccountManager;
import de.C32535s;
import ie.C33960f;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.MultipartBody;
import p011aa.C0117a;
import p047bk.C2986a;
import p1145z4.C41869a;
import p678j9.C35095f;
import p716kf.C35309e;
import p716kf.InterfaceC35306b;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10361l {
    /* renamed from: b */
    public static /* synthetic */ List m39521b(C10361l c10361l, List list, String str, InterfaceC10351d0 interfaceC10351d0) {
        c10361l.getClass();
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                UriFile uriFile = (UriFile) it.next();
                String strM140625h = C35309e.m140620e().m140625h();
                String strM39531j = c10361l.m39531j(uriFile);
                if (TextUtils.isEmpty(strM39531j)) {
                    arrayList.add(m39527i("文件读取异常"));
                    return arrayList;
                }
                C39533e0<FileCrcResponse> c39533e0Execute = ((InterfaceC35306b) C35095f.m139223e(C2986a.f3175a).m140462o(InterfaceC35306b.class)).m140614z0(str, strM39531j).execute();
                if (c39533e0Execute == null || !c39533e0Execute.m160417g()) {
                    arrayList.add(m39529r(uriFile, strM140625h, str, interfaceC10351d0));
                } else {
                    FileCrcResponse fileCrcResponseM160413a = c39533e0Execute.m160413a();
                    if (fileCrcResponseM160413a == null || !fileCrcResponseM160413a.isExist()) {
                        arrayList.add(m39529r(uriFile, strM140625h, str, interfaceC10351d0));
                    } else {
                        C39533e0<CloudUploadResponse> c39533e0Execute2 = ((InterfaceC35306b) C35095f.m139223e(C2986a.f3175a).m140462o(InterfaceC35306b.class)).m140539W(str, uriFile.length(), uriFile.getName(), System.currentTimeMillis(), strM39531j).execute();
                        if (c39533e0Execute2 == null || !c39533e0Execute2.m160417g()) {
                            arrayList.add(m39527i("上传失败"));
                        } else {
                            arrayList.add(c39533e0Execute2.m160413a());
                        }
                    }
                }
            }
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            arrayList.add(m39527i("上传失败"));
            return arrayList;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ CloudBaseResponse m39520a(String str, String str2) {
        try {
            C39533e0<CloudListResponse> c39533e0Execute = ((InterfaceC35306b) C35095f.m139223e(C2986a.f3175a).m140462o(InterfaceC35306b.class)).m140578k0(str, str2, "RES_TYPE_YUNPAN_FOLDER", 1, C41869a.m169307g(new String[]{C8104e.m30969l().m30979m().getString(C8207R.string.cxai_firefly_my_resource)})).execute();
            if (!c39533e0Execute.m160417g()) {
                return m39527i("获取文件目录失败");
            }
            CloudListResponse cloudListResponseM160413a = c39533e0Execute.m160413a();
            if (cloudListResponseM160413a == null) {
                return m39527i("获取文件目录失败");
            }
            if (!cloudListResponseM160413a.getResult() || cloudListResponseM160413a.getData() == null || cloudListResponseM160413a.getData().isEmpty()) {
                return m39527i("获取文件目录失败");
            }
            CloudDiskFile1 cloudDiskFile1 = cloudListResponseM160413a.getData().get(0);
            CloudDetailsResponse cloudDetailsResponse = new CloudDetailsResponse();
            cloudDetailsResponse.setResult(cloudListResponseM160413a.getResult());
            cloudDetailsResponse.setData(cloudDiskFile1);
            return cloudDetailsResponse;
        } catch (Exception e11) {
            e11.printStackTrace();
            return m39527i("获取文件目录失败");
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m39524e(InterfaceC10351d0 interfaceC10351d0, long j11, long j12, boolean z11) {
        if (interfaceC10351d0 != null) {
            interfaceC10351d0.mo30155b((int) j11, (int) j12);
        }
    }

    @NonNull
    /* renamed from: i */
    public static CloudBaseResponse m39527i(String msg) {
        CloudListResponse cloudListResponse = new CloudListResponse();
        cloudListResponse.setMsg(msg);
        return cloudListResponse;
    }

    @Nullable
    /* renamed from: p */
    public static CloudBaseResponse m39528p(UriFile uriFile, String token, String destPath, String puid, String fileName) throws Exception {
        C10818m c10818m = new C10818m(uriFile, new InterfaceC10812g() { // from class: com.chaoxing.mobile.clouddisk.f
            @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
            /* renamed from: a */
            public final void mo39433a(long j11, long j12, boolean z11) {
                C10361l.m39525f(j11, j12, z11);
            }
        });
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        if (TextUtils.isEmpty(fileName)) {
            fileName = uriFile.getName();
        }
        C39533e0<CloudBaseResponse> c39533e0Execute = ((InterfaceC35306b) C32535s.m132429a().m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140577k(type.addFormDataPart("file", fileName, c10818m).addFormDataPart("destPathArr", destPath).addFormDataPart("_token", token).addFormDataPart("puid", puid).build()).execute();
        return c39533e0Execute.m160417g() ? c39533e0Execute.m160413a() : m39527i("上传失败");
    }

    @Nullable
    /* renamed from: r */
    public static CloudBaseResponse m39529r(UriFile uriFile, String token, String puid, final InterfaceC10351d0 listener) throws Exception {
        C39533e0<CloudUploadResponse> c39533e0Execute = ((InterfaceC35306b) C32535s.m132429a().m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140595q(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", uriFile.getName(), new C10818m(uriFile, new InterfaceC10812g() { // from class: com.chaoxing.mobile.clouddisk.i
            @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
            /* renamed from: a */
            public final void mo39433a(long j11, long j12, boolean z11) {
                C10361l.m39524e(listener, j11, j12, z11);
            }
        })).addFormDataPart("_token", token).addFormDataPart("puid", puid).build()).execute();
        return c39533e0Execute.m160417g() ? c39533e0Execute.m160413a() : m39527i("上传失败");
    }

    /* renamed from: h */
    public LiveData<AiCallData<CloudBaseResponse>> m39530h(final CloudDiskFile1 bookShareFolder, final List<String> resids, final String folderName) {
        return C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.mobile.clouddisk.g
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C10361l.m39526g(this.f35013a, folderName, resids, bookShareFolder);
            }
        }).execute();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m39531j(UriFile file) throws IOException {
        String strM39293b;
        try {
            InputStream inputStreamOpenInputStream = C8104e.m30969l().m30979m().getContentResolver().openInputStream(file.getUri());
            strM39293b = C10295a.m39293b(inputStreamOpenInputStream);
            try {
                inputStreamOpenInputStream.close();
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                if (!TextUtils.isEmpty(strM39293b)) {
                }
            }
        } catch (Exception e12) {
            e = e12;
            strM39293b = "";
        }
        return !TextUtils.isEmpty(strM39293b) ? "" : strM39293b;
    }

    /* renamed from: k */
    public LiveData<AiCallData<CloudBaseResponse>> m39532k(final String puid, final String folderName) {
        return C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.mobile.clouddisk.h
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C10361l.m39520a(puid, folderName);
            }
        }).execute();
    }

    /* renamed from: l */
    public final String m39533l(List<String> resids) {
        return (resids == null || resids.isEmpty()) ? "" : TextUtils.join(",", resids);
    }

    /* renamed from: m */
    public final CloudDetailsResponse m39534m(CloudDetailsResponse response, CloudDiskFile1 cloudDiskFile) {
        if (response != null && response.getResult()) {
            CloudDiskFile1 data = response.getData();
            if (data != null) {
                if (data.getDuration() > 0) {
                    cloudDiskFile.setDuration(data.getDuration());
                }
                if (!TextUtils.isEmpty(data.getSize())) {
                    cloudDiskFile.setSize(data.getSize());
                }
                if (C0117a.m582d(cloudDiskFile.getObjectId())) {
                    cloudDiskFile.setObjectId(data.getObjectId());
                }
                cloudDiskFile.setDownUrl(data.getDownUrl());
                if (C33960f.m137127c(cloudDiskFile.getPreview())) {
                    if (C33960f.m137127c(cloudDiskFile.getResid())) {
                        cloudDiskFile.setPreview(response.getObjectIdPreviewUrl());
                    } else {
                        if (C33960f.m137137m(data.getPreview())) {
                            cloudDiskFile.setPreview(data.getPreview());
                        }
                        if (C33960f.m137129e(cloudDiskFile.getPreview())) {
                            cloudDiskFile.setPreview(cloudDiskFile.getPreviewUrl());
                        }
                    }
                }
            }
            cloudDiskFile.setDownUrl(response.getUrl());
            if (!C0117a.m582d(data.getCrc())) {
                cloudDiskFile.setCrc(data.getCrc());
            }
            response.setData(cloudDiskFile);
        }
        return response;
    }

    /* renamed from: n */
    public LiveData<AiCallData<CloudBaseResponse>> m39535n(final String puid, final Uri uri, final String folderName, final String fileName) {
        return C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.mobile.clouddisk.e
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C10361l.m39523d(this.f34993a, folderName, uri, puid, fileName);
            }
        }).execute();
    }

    /* renamed from: o */
    public LiveData<AiCallData<CloudBaseResponse>> m39536o(final String puid, final CloudDiskFile1 bookFile, final String folderName) {
        return C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.mobile.clouddisk.k
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C10361l.m39522c(folderName, puid, bookFile);
            }
        }).execute();
    }

    /* renamed from: q */
    public LiveData<AiCallData<List<CloudBaseResponse>>> m39537q(final String puid, final List<UriFile> uriFiles, final InterfaceC10351d0 listener) {
        return C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.mobile.clouddisk.j
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C10361l.m39521b(this.f35020a, uriFiles, puid, listener);
            }
        }).execute();
    }

    /* renamed from: c */
    public static /* synthetic */ CloudBaseResponse m39522c(String str, String str2, CloudDiskFile1 cloudDiskFile1) {
        try {
            C39533e0<CloudUploadResponse> c39533e0Execute = ((InterfaceC35306b) C35095f.m139223e(C2986a.f3175a).m140462o(InterfaceC35306b.class)).m140509H(str2, cloudDiskFile1.getSize(), cloudDiskFile1.getName(), cloudDiskFile1.getCrc(), C41869a.m169307g(new String[]{C8104e.m30969l().m30979m().getString(C8207R.string.cxai_firefly_my_resource), str})).execute();
            if (c39533e0Execute.m160417g()) {
                return c39533e0Execute.m160413a();
            }
            return c39533e0Execute.m160413a();
        } catch (Exception e11) {
            e11.printStackTrace();
            return m39527i("保存失败");
        }
    }

    /* renamed from: d */
    public static /* synthetic */ CloudBaseResponse m39523d(C10361l c10361l, String str, Uri uri, String str2, String str3) {
        c10361l.getClass();
        try {
            String strM140625h = C35309e.m140620e().m140625h();
            String strM169307g = C41869a.m169307g(new String[]{C8104e.m30969l().m30979m().getString(C8207R.string.cxai_firefly_my_resource), str});
            UriFile uriFileMo22838a = UriFile.factory().mo22838a(C8104e.m30969l().m30979m(), uri);
            if (uriFileMo22838a == null) {
                return m39527i("文件读取异常");
            }
            String strM39531j = c10361l.m39531j(uriFileMo22838a);
            if (TextUtils.isEmpty(strM39531j)) {
                return m39527i("文件读取异常");
            }
            C39533e0<FileCrcResponse> c39533e0Execute = ((InterfaceC35306b) C35095f.m139223e(C2986a.f3175a).m140462o(InterfaceC35306b.class)).m140614z0(str2, strM39531j).execute();
            if (c39533e0Execute != null && c39533e0Execute.m160417g()) {
                FileCrcResponse fileCrcResponseM160413a = c39533e0Execute.m160413a();
                if (fileCrcResponseM160413a != null && fileCrcResponseM160413a.isExist()) {
                    InterfaceC35306b interfaceC35306b = (InterfaceC35306b) C35095f.m139223e(C2986a.f3175a).m140462o(InterfaceC35306b.class);
                    String strValueOf = String.valueOf(uriFileMo22838a.length());
                    if (TextUtils.isEmpty(str3)) {
                        str3 = uriFileMo22838a.getName();
                    }
                    C39533e0<CloudUploadResponse> c39533e0Execute2 = interfaceC35306b.m140509H(str2, strValueOf, str3, strM39531j, strM169307g).execute();
                    if (c39533e0Execute2 != null && c39533e0Execute2.m160417g()) {
                        return c39533e0Execute2.m160413a();
                    }
                    return m39527i("上传失败");
                }
                return m39528p(uriFileMo22838a, strM140625h, strM169307g, str2, str3);
            }
            return m39528p(uriFileMo22838a, strM140625h, strM169307g, str2, str3);
        } catch (Exception e11) {
            e11.printStackTrace();
            return m39527i("上传失败");
        }
    }

    /* renamed from: g */
    public static /* synthetic */ CloudBaseResponse m39526g(C10361l c10361l, String str, List list, CloudDiskFile1 cloudDiskFile1) {
        c10361l.getClass();
        try {
            C39533e0<CloudListResponse> c39533e0Execute = ((InterfaceC35306b) C35095f.m139223e(C2986a.f3175a).m140462o(InterfaceC35306b.class)).m140578k0(AccountManager.m97946E().m97969F().getPuid(), str, "RES_TYPE_YUNPAN_FOLDER", 1, C41869a.m169307g(new String[]{C8104e.m30969l().m30979m().getString(C8207R.string.cxai_firefly_my_resource)})).execute();
            if (!c39533e0Execute.m160417g()) {
                return m39527i("保存失败");
            }
            CloudListResponse cloudListResponseM160413a = c39533e0Execute.m160413a();
            if (cloudListResponseM160413a == null) {
                return m39527i("保存失败");
            }
            C39533e0<CloudBaseResponse> c39533e0Execute2 = ((InterfaceC35306b) C35095f.m139223e(C2986a.f3175a).m140462o(InterfaceC35306b.class)).m140544Y0(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1.getShareInfo().getShareid(), cloudListResponseM160413a.getData().get(0).getResid(), c10361l.m39533l(list)).execute();
            if (c39533e0Execute2.m160417g()) {
                return c39533e0Execute2.m160413a();
            }
            return c39533e0Execute2.m160413a();
        } catch (Exception e11) {
            e11.printStackTrace();
            return m39527i("保存失败");
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m39525f(long j11, long j12, boolean z11) {
    }
}
