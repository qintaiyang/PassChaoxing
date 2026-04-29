package com.chaoxing.mobile.player.attachment;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttNoteVideo;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.note.bean.FileRelation;
import com.chaoxing.mobile.note.dao.C17333e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;
import p047bk.C2987b;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p987uf.C40506e;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.attachment.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20397k {

    /* renamed from: a */
    public Activity f75165a;

    /* renamed from: b */
    public f f75166b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.k$a */
    public class a implements Observer<C32518b<CloudObject>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f75167a;

        /* renamed from: b */
        public final /* synthetic */ Activity f75168b;

        /* renamed from: c */
        public final /* synthetic */ String f75169c;

        /* renamed from: d */
        public final /* synthetic */ String f75170d;

        /* renamed from: e */
        public final /* synthetic */ int f75171e;

        /* renamed from: f */
        public final /* synthetic */ String f75172f;

        /* renamed from: g */
        public final /* synthetic */ String f75173g;

        public a(final boolean val$justDetail, final Activity val$context, final String val$resId, final String val$objectid, final int val$isMirror, final String val$fid, final String val$mirrorConfig) {
            this.f75167a = val$justDetail;
            this.f75168b = val$context;
            this.f75169c = val$resId;
            this.f75170d = val$objectid;
            this.f75171e = val$isMirror;
            this.f75172f = val$fid;
            this.f75173g = val$mirrorConfig;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudObject> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudObject cloudObject = apiResponse.f125855c;
                    if (cloudObject != null) {
                        C20397k.this.m80745q(cloudObject);
                        return;
                    } else {
                        if (!this.f75167a) {
                            C20397k.this.m80744p(this.f75168b, this.f75169c, this.f75170d, this.f75171e, this.f75172f, this.f75173g);
                            return;
                        }
                        return;
                    }
                }
                if (apiResponse.m132373d()) {
                    C6518a.m23606k(C20397k.this.f75165a, "暂时无法播放，请稍后再试!").m23623s();
                    if (C20397k.this.f75166b != null) {
                        C20397k.this.f75166b.onError();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.k$b */
    public class b extends AbstractC33340c<CloudObject> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudObject mo879a(ResponseBody responseBody) throws IOException {
            return C20397k.this.m80747s(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.k$c */
    public class c implements Observer<C32518b<CloudMediaResponse>> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudMediaResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudMediaResponse cloudMediaResponse = apiResponse.f125855c;
                    if (cloudMediaResponse != null) {
                        C20397k.this.m80746r(cloudMediaResponse);
                        return;
                    }
                    C6518a.m23606k(C20397k.this.f75165a, "暂时无法播放，请稍后再试!").m23623s();
                    if (C20397k.this.f75166b != null) {
                        C20397k.this.f75166b.onError();
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    C6518a.m23606k(C20397k.this.f75165a, "暂时无法播放，请稍后再试!").m23623s();
                    if (C20397k.this.f75166b != null) {
                        C20397k.this.f75166b.onError();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.k$d */
    public class d extends AbstractC33340c<CloudMediaResponse> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudMediaResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudMediaResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudMediaResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.k$e */
    public class e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f75178a;

        /* renamed from: b */
        public final /* synthetic */ CloudObject f75179b;

        public e(final String val$path, final CloudObject val$cloudFile) {
            this.f75178a = val$path;
            this.f75179b = val$cloudFile;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (C20397k.this.f75166b != null) {
                C20397k.this.f75166b.mo71855a(this.f75178a, this.f75179b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.k$f */
    public interface f {
        /* renamed from: a */
        void mo71855a(String path, CloudObject cloudFile);

        void onError();
    }

    /* renamed from: l */
    public final Uri m80740l(Context appContext, FileRelation relation) {
        if (relation == null) {
            return null;
        }
        if (C33960f.m137137m(relation.getLocalUri())) {
            Uri uri = Uri.parse(relation.getLocalUri());
            if (C40506e.m164895d(appContext, uri)) {
                return uri;
            }
        }
        if (C33960f.m137137m(relation.getUrl())) {
            String strM4703l = C3030c.m4703l(relation.getUrl());
            if (C33960f.m137137m(strM4703l)) {
                File file = new File(strM4703l);
                if (file.exists()) {
                    return Uri.fromFile(file);
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ Uri m80729a(CallData callData) {
        if (callData != null) {
            return (Uri) callData.getData();
        }
        return null;
    }

    /* renamed from: i */
    public final LiveData<Uri> m80737i(final Context appContext, final AttVideo attVideo, final AttNoteVideo noteVideo) {
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: com.chaoxing.mobile.player.attachment.h
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                C20397k c20397k = this.f75159a;
                return c20397k.m80740l(appContext, c20397k.m80739k(attVideo, noteVideo));
            }
        }).execute(), new InterfaceC39210l() { // from class: com.chaoxing.mobile.player.attachment.i
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C20397k.m80729a((CallData) obj);
            }
        });
    }

    /* renamed from: k */
    public final FileRelation m80739k(AttVideo attVideo, AttNoteVideo noteVideo) {
        FileRelation fileRelationM67163k;
        C17333e c17333eM67158m = C17333e.m67158m(this.f75165a);
        String file_path = "";
        String objectId2 = attVideo != null ? attVideo.getObjectId2() : noteVideo != null ? noteVideo.getObjectId2() : "";
        if (!C26117w.m106867s(objectId2) && (fileRelationM67163k = c17333eM67158m.m67163k(objectId2)) != null) {
            return fileRelationM67163k;
        }
        if (attVideo != null) {
            file_path = attVideo.getFile_path();
        } else if (noteVideo != null) {
            file_path = noteVideo.getFile_path();
        }
        FileRelation fileRelation = new FileRelation();
        if (!C26117w.m106867s(file_path)) {
            fileRelation.setUrl(file_path);
            fileRelation.setLocalUri(file_path);
        }
        fileRelation.setObjectid(objectId2);
        return fileRelation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public final void m80741m(Activity context, String resId, String objectid, int isMirror, String fid, String mirrorConfig, boolean justDetail) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(fid, isMirror, mirrorConfig)).m135176k(new b()).m135168c(C2987b.m4497r(fid, isMirror, mirrorConfig)).m160426g(InterfaceC35306b.class)).m140537V(resId, AccountManager.m97946E().m97969F().getPuid(), objectid).observe((LifecycleOwner) context, new a(justDetail, context, resId, objectid, isMirror, fid, mirrorConfig));
    }

    /* renamed from: q */
    public final void m80745q(CloudObject cloudObject) {
        if (cloudObject != null) {
            m80748t(cloudObject.getHttphd(), cloudObject);
        }
    }

    /* renamed from: r */
    public final void m80746r(CloudMediaResponse data) {
        String hd2;
        if (data != null) {
            CloudVideoObject data2 = data.getData();
            if (data2 != null) {
                hd2 = data2.getHd();
                if (C26117w.m106867s(hd2)) {
                    hd2 = data2.getSd();
                }
            } else {
                hd2 = "";
            }
            if (!C26117w.m106867s(hd2)) {
                CloudObject cloudObject = new CloudObject();
                cloudObject.setHttp(data2.getSd());
                cloudObject.setHttphd(data2.getHd());
                cloudObject.setHttpmd(data2.getMd());
                m80748t(hd2, cloudObject);
                return;
            }
            f fVar = this.f75166b;
            if (fVar != null) {
                fVar.onError();
            }
            if (C26117w.m106867s(data.getMsg())) {
                C6518a.m23606k(this.f75165a, "暂时无法播放，请稍后再试!").m23623s();
            } else {
                C6518a.m23606k(this.f75165a, data.getMsg()).m23623s();
            }
        }
    }

    /* renamed from: t */
    public final void m80748t(String path, CloudObject cloudFile) {
        f fVar = this.f75166b;
        if (fVar != null) {
            fVar.mo71855a(path, cloudFile);
        }
    }

    /* renamed from: u */
    public void m80749u(f videoUrlListener) {
        this.f75166b = videoUrlListener;
    }

    /* renamed from: v */
    public final void m80750v(String path, CloudObject cloudFile) {
        CustomerDialog customerDialog = new CustomerDialog(this.f75165a);
        customerDialog.m24858C("当前为2G/3G/4G网络,\n是否仍要播放视频?");
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new e(path, cloudFile));
        customerDialog.show();
    }

    public C20397k(Activity mContext) {
        this.f75165a = mContext;
    }

    /* renamed from: b */
    public static /* synthetic */ void m80730b(C20397k c20397k, Attachment attachment, Uri uri) {
        f fVar;
        c20397k.getClass();
        if (ClassCastScreenManager.m101093h().m101129m() != 1 && uri != null && (fVar = c20397k.f75166b) != null) {
            fVar.mo71855a(uri.toString(), null);
        } else {
            c20397k.m80738j(c20397k.f75165a, attachment);
        }
    }

    /* renamed from: j */
    public final void m80738j(Activity context, Attachment attachment) {
        String resid;
        String str;
        String str2;
        String str3;
        int i11;
        String fileId;
        String resid2;
        int isMirror;
        String fid;
        String mirrorConfig;
        if (attachment.getAtt_video() != null) {
            AttVideo att_video = attachment.getAtt_video();
            fileId = att_video.getObjectId2();
            resid2 = att_video.getResid();
            isMirror = att_video.getIsMirror();
            fid = att_video.getFid();
            mirrorConfig = att_video.getMirrorConfig();
        } else if (attachment.getAtt_clouddisk() != null) {
            AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
            fileId = att_clouddisk.getFileId();
            resid2 = att_clouddisk.getResid();
            isMirror = att_clouddisk.getIsMirror();
            fid = att_clouddisk.getFid();
            mirrorConfig = att_clouddisk.getMirrorConfig();
        } else {
            if (attachment.getAtt_noteVideo() == null) {
                resid = "";
                str = resid;
                str2 = str;
            } else {
                AttNoteVideo att_noteVideo = attachment.getAtt_noteVideo();
                String objectId2 = att_noteVideo.getObjectId2();
                resid = att_noteVideo.getResid();
                str = objectId2;
                str2 = "";
            }
            str3 = str2;
            i11 = 0;
            if (i11 != 1 && C33960f.m137139o(str2) && !Objects.equals(AccountManager.m97946E().m97969F().getFid(), str2)) {
                f fVar = this.f75166b;
                if (fVar != null) {
                    fVar.onError();
                }
                C6518a.m23606k(context, "暂时无法播放，请稍后再试!").m23623s();
                return;
            }
            if (!C26117w.m106865q(resid) && C26117w.m106865q(str)) {
                return;
            }
            m80741m(context, resid, str, i11, str2, str3, false);
        }
        str3 = mirrorConfig;
        str = fileId;
        resid = resid2;
        i11 = isMirror;
        str2 = fid;
        if (i11 != 1) {
        }
        if (!C26117w.m106865q(resid)) {
        }
        m80741m(context, resid, str, i11, str2, str3, false);
    }

    /* renamed from: n */
    public void m80742n(FragmentActivity context, final Attachment attachment) {
        if (attachment.getAtt_video() == null && attachment.getAtt_noteVideo() == null) {
            if (attachment.getAtt_clouddisk() != null) {
                m80738j(context, attachment);
            }
        } else {
            m80737i(context.getApplicationContext(), attachment.getAtt_video(), attachment.getAtt_noteVideo()).observe(context, new Observer() { // from class: com.chaoxing.mobile.player.attachment.j
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C20397k.m80730b(this.f75163a, attachment, (Uri) obj);
                }
            });
        }
    }

    /* renamed from: o */
    public void m80743o(Activity context, String resId, String objectId) {
        m80744p(context, resId, objectId, 0, AccountManager.m97946E().m97969F().getFid(), "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public void m80744p(Activity context, String resId, String objectId, int isMirror, String fid, String mirrorConfig) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(fid, isMirror, mirrorConfig)).m135176k(new d()).m135168c(C2987b.m4497r(fid, isMirror, mirrorConfig)).m160426g(InterfaceC35306b.class)).m140610x0(AccountManager.m97946E().m97969F().getPuid(), resId, objectId).observe((LifecycleOwner) context, new c());
    }

    /* renamed from: s */
    public final CloudObject m80747s(String rawData) {
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    return (CloudObject) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), CloudObject.class);
                }
                return null;
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return null;
    }
}
