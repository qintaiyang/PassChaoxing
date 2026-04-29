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
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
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
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Objects;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p011aa.C0117a;
import p047bk.C2986a;
import p047bk.C2987b;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p812of.C38142b;
import p987uf.C40506e;
import q50.InterfaceC39210l;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.attachment.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20401o {

    /* renamed from: a */
    public Activity f75186a;

    /* renamed from: b */
    public f f75187b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.o$a */
    public class a implements Observer<DownCloudData> {

        /* renamed from: a */
        public final /* synthetic */ AttCloudDiskFile f75188a;

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f75189b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.attachment.o$a$a, reason: collision with other inner class name */
        public class C42124a implements Observer<C32518b<CloudMediaResponse>> {
            public C42124a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable C32518b<CloudMediaResponse> apiResponse) {
                if (!apiResponse.m132375f()) {
                    if (apiResponse.m132376g()) {
                        a aVar = a.this;
                        C20401o.this.m80770p(aVar.f75189b, aVar.f75188a, apiResponse);
                    } else if (apiResponse.m132373d()) {
                        C6518a.m23606k(a.this.f75189b, "暂时无法播放，请稍后再试!").m23623s();
                    }
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.attachment.o$a$b */
        public class b extends AbstractC33340c<CloudMediaResponse> {
            public b() {
            }

            @Override // ge.AbstractC33340c
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public CloudMediaResponse mo879a(ResponseBody responseBody) throws IOException {
                return (CloudMediaResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudMediaResponse.class);
            }
        }

        public a(final AttCloudDiskFile val$attCloudDiskFile, final FragmentActivity val$context) {
            this.f75188a = val$attCloudDiskFile;
            this.f75189b = val$context;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DownCloudData downCloudData) {
            if (downCloudData != null && !C0117a.m582d(downCloudData.getLocalPath())) {
                if (C20401o.this.f75187b != null) {
                    try {
                        C20401o.this.f75187b.mo63311a(URLDecoder.decode(Uri.fromFile(new File(downCloudData.getLocalPath())).toString(), "UTF-8"), "", "", "", downCloudData.getObjectId());
                        return;
                    } catch (UnsupportedEncodingException e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (this.f75188a.getIsMirror() != 1 || !C33960f.m137139o(this.f75188a.getFid()) || Objects.equals(AccountManager.m97946E().m97969F().getFid(), this.f75188a.getFid())) {
                ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f75188a.getFid(), this.f75188a.getIsMirror(), this.f75188a.getMirrorConfig())).m135176k(new b()).m135168c(C2987b.m4497r(this.f75188a.getFid(), this.f75188a.getIsMirror(), this.f75188a.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140610x0(AccountManager.m97946E().m97969F().getPuid(), this.f75188a.getResid(), this.f75188a.getFileId()).observe(this.f75189b, new C42124a());
            } else if (C20401o.this.f75187b != null) {
                C6518a.m23606k(this.f75189b, "暂时无法播放，请稍后再试!").m23623s();
                C20401o.this.f75187b.onError();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.o$b */
    public class b implements Observer<C32518b<CloudMediaResponse>> {

        /* renamed from: a */
        public final /* synthetic */ FileRelation f75193a;

        /* renamed from: b */
        public final /* synthetic */ String f75194b;

        public b(final FileRelation val$fileRelation, final String val$objectId) {
            this.f75193a = val$fileRelation;
            this.f75194b = val$objectId;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudMediaResponse> apiResponse) throws InterruptedException {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudMediaResponse cloudMediaResponse = apiResponse.f125855c;
                    if (cloudMediaResponse != null) {
                        C20401o.this.m80771q(cloudMediaResponse, this.f75193a, this.f75194b);
                        return;
                    }
                    C6518a.m23606k(C20401o.this.f75186a, "暂时无法播放，请稍后再试!").m23623s();
                    if (C20401o.this.f75187b != null) {
                        C20401o.this.f75187b.onError();
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    C6518a.m23606k(C20401o.this.f75186a, "暂时无法播放，请稍后再试!").m23623s();
                    if (C20401o.this.f75187b != null) {
                        C20401o.this.f75187b.onError();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.o$c */
    public class c extends AbstractC33340c<CloudMediaResponse> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudMediaResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudMediaResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudMediaResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.o$d */
    public class d implements InterfaceC39534f<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ FileRelation f75197a;

        public d(final FileRelation val$fileRelation) {
            this.f75197a = val$fileRelation;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<C32518b<String>> call, Throwable t11) {
            if (C20401o.this.f75187b != null) {
                C20401o.this.f75187b.onError();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<C32518b<String>> call, C39533e0<C32518b<String>> response) {
            if (response.m160417g()) {
                C20401o.this.m80774t(response, this.f75197a);
            } else if (C20401o.this.f75187b != null) {
                C20401o.this.f75187b.onError();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.o$e */
    public class e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttVideo f75199a;

        /* renamed from: b */
        public final /* synthetic */ FileRelation f75200b;

        /* renamed from: c */
        public final /* synthetic */ String f75201c;

        /* renamed from: d */
        public final /* synthetic */ String f75202d;

        /* renamed from: e */
        public final /* synthetic */ String f75203e;

        public e(final AttVideo val$attVideo, final FileRelation val$fileRelation, final String val$hd, final String val$sd, final String val$md) {
            this.f75199a = val$attVideo;
            this.f75200b = val$fileRelation;
            this.f75201c = val$hd;
            this.f75202d = val$sd;
            this.f75203e = val$md;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (C20401o.this.f75187b != null) {
                AttVideo attVideo = this.f75199a;
                C20401o.this.f75187b.mo63311a(this.f75200b.getUrl(), this.f75201c, this.f75202d, this.f75203e, attVideo != null ? attVideo.getObjectId2() : null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.o$f */
    public interface f {
        /* renamed from: a */
        void mo63311a(String path, String hd2, String sd2, String md2, String objectId);

        void onError();
    }

    /* renamed from: m */
    public final Uri m80767m(Context appContext, FileRelation relation) {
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

    /* renamed from: b */
    public static /* synthetic */ FileRelation m80756b(CallData callData) {
        if (callData != null) {
            return (FileRelation) callData.getData();
        }
        return null;
    }

    /* renamed from: i */
    public final LiveData<FileRelation> m80763i(final Context appContext, final AttVideo attVideo) {
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: com.chaoxing.mobile.player.attachment.l
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C20401o.m80755a(this.f75181a, attVideo, appContext);
            }
        }).execute(), new InterfaceC39210l() { // from class: com.chaoxing.mobile.player.attachment.m
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C20401o.m80756b((CallData) obj);
            }
        });
    }

    /* renamed from: l */
    public final FileRelation m80766l(AttVideo attVideo) {
        FileRelation fileRelationM67164l;
        FileRelation fileRelationM67162j;
        FileRelation fileRelationM67163k;
        C17333e c17333eM67158m = C17333e.m67158m(this.f75186a);
        if (!C26117w.m106867s(attVideo.getObjectId2()) && (fileRelationM67163k = c17333eM67158m.m67163k(attVideo.getObjectId2())) != null) {
            return fileRelationM67163k;
        }
        if (!C26117w.m106867s(attVideo.getObjectId()) && (fileRelationM67162j = c17333eM67158m.m67162j(attVideo.getObjectId())) != null) {
            return fileRelationM67162j;
        }
        if (!C26117w.m106867s(attVideo.getUrl()) && (fileRelationM67164l = c17333eM67158m.m67164l(attVideo.getUrl())) != null) {
            return fileRelationM67164l;
        }
        FileRelation fileRelation = new FileRelation();
        fileRelation.setUrl(attVideo.getUrl());
        if (C26117w.m106867s(fileRelation.getUrl())) {
            fileRelation.setUrl(attVideo.getFile_path());
            fileRelation.setLocalUri(attVideo.getFile_path());
        }
        fileRelation.setCrc(attVideo.getObjectId());
        fileRelation.setObjectid(attVideo.getObjectId2());
        return fileRelation;
    }

    /* renamed from: p */
    public final void m80770p(FragmentActivity context, AttCloudDiskFile attCloudDiskFile, C32518b<CloudMediaResponse> data) {
        if (data == null || !data.f125855c.getResult()) {
            if (C26117w.m106867s(data.f125855c.getMsg())) {
                C6518a.m23606k(context, "暂时无法播放，请稍后再试!").m23623s();
                return;
            } else {
                C6518a.m23606k(context, data.f125855c.getMsg()).m23623s();
                return;
            }
        }
        CloudVideoObject data2 = data.f125855c.getData();
        if (C26117w.m106867s(data2.getHd()) && C26117w.m106867s(data2.getSd())) {
            C6518a.m23606k(context, "视频播放地址为空！").m23623s();
        } else if (this.f75187b != null) {
            this.f75187b.mo63311a(data2.getHd(), data2.getHd(), data2.getSd(), data2.getMd(), attCloudDiskFile != null ? attCloudDiskFile.getObjectId() : null);
        }
    }

    /* renamed from: q */
    public final void m80771q(CloudMediaResponse data, FileRelation fileRelation, String objectId) throws InterruptedException {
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
                fileRelation.setUrl(hd2);
                m80772r(fileRelation);
                m80775u(fileRelation, data2.getHd(), data2.getSd(), data2.getMd(), objectId);
                return;
            }
            f fVar = this.f75187b;
            if (fVar != null) {
                fVar.onError();
            }
            if (C26117w.m106867s(data.getMsg())) {
                C6518a.m23606k(this.f75186a, "暂时无法播放，请稍后再试!").m23623s();
            } else {
                C6518a.m23606k(this.f75186a, data.getMsg()).m23623s();
            }
        }
    }

    /* renamed from: r */
    public final void m80772r(FileRelation newFileRelation) throws InterruptedException {
        C17333e c17333eM67158m = C17333e.m67158m(this.f75186a);
        if (!C26117w.m106867s(newFileRelation.getObjectid()) && c17333eM67158m.m67163k(newFileRelation.getObjectid()) != null) {
            c17333eM67158m.m67167p(newFileRelation);
            return;
        }
        if (!C26117w.m106867s(newFileRelation.getCrc()) && c17333eM67158m.m67162j(newFileRelation.getCrc()) != null) {
            c17333eM67158m.m67166o(newFileRelation);
        } else if (C26117w.m106867s(newFileRelation.getUrl()) || c17333eM67158m.m67164l(newFileRelation.getUrl()) == null) {
            c17333eM67158m.m67165n(newFileRelation);
        } else {
            c17333eM67158m.m67168q(newFileRelation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* renamed from: t */
    public final void m80774t(C39533e0<C32518b<String>> response, FileRelation fileRelation) {
        C20401o c20401o;
        JSONObject jSONObject;
        C32518b<String> c32518bM160413a = response.m160413a();
        if (c32518bM160413a == null) {
            return;
        }
        try {
            jSONObject = new JSONObject(c32518bM160413a.f125855c);
            c20401o = 1;
        } catch (Exception e11) {
            e = e11;
            c20401o = this;
        }
        try {
            if (jSONObject.optInt("result") != 1) {
                f fVar = this.f75187b;
                if (fVar != null) {
                    fVar.onError();
                }
                if (C26117w.m106865q(jSONObject.optString("errorMsg"))) {
                    C6518a.m23606k(this.f75186a, "暂时无法播放，请稍后再试!").m23623s();
                    return;
                }
                return;
            }
            String strOptString = jSONObject.optString("msg");
            if (!C26117w.m106865q(strOptString)) {
                fileRelation.setUrl(strOptString);
                m80772r(fileRelation);
                m80775u(fileRelation, "", "", "", fileRelation.getObjectid());
            } else {
                f fVar2 = this.f75187b;
                if (fVar2 != null) {
                    fVar2.onError();
                }
                C6518a.m23606k(this.f75186a, "暂时无法播放，请稍后再试!").m23623s();
            }
        } catch (Exception e12) {
            e = e12;
            e.printStackTrace();
            f fVar3 = c20401o.f75187b;
            if (fVar3 != null) {
                fVar3.onError();
            }
            C6518a.m23606k(c20401o.f75186a, "暂时无法播放，请稍后再试!").m23623s();
        }
    }

    /* renamed from: u */
    public final void m80775u(FileRelation fileRelation, String hd2, String sd2, String md2, String objectId) {
        f fVar = this.f75187b;
        if (fVar != null) {
            fVar.mo63311a(fileRelation.getUrl(), hd2, sd2, md2, objectId);
        }
    }

    /* renamed from: v */
    public void m80776v(f videoUrlListener) {
        this.f75187b = videoUrlListener;
    }

    /* renamed from: w */
    public final void m80777w(final FileRelation fileRelation, final AttVideo attVideo, String hd2, String sd2, String md2) {
        CustomerDialog customerDialog = new CustomerDialog(this.f75186a);
        customerDialog.m24858C("当前为2G/3G/4G网络,\n是否仍要播放视频?");
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new e(attVideo, fileRelation, hd2, sd2, md2));
        customerDialog.show();
    }

    public C20401o(Activity mContext) {
        this.f75186a = mContext;
    }

    /* renamed from: a */
    public static /* synthetic */ FileRelation m80755a(C20401o c20401o, AttVideo attVideo, Context context) {
        FileRelation fileRelationM80766l = c20401o.m80766l(attVideo);
        Uri uriM80767m = c20401o.m80767m(context, fileRelationM80766l);
        if (uriM80767m != null) {
            fileRelationM80766l.setLocalUri(uriM80767m.toString());
        }
        return fileRelationM80766l;
    }

    /* renamed from: c */
    public static /* synthetic */ void m80757c(C20401o c20401o, AttVideo attVideo, FileRelation fileRelation) {
        String objectId2;
        c20401o.getClass();
        if (ClassCastScreenManager.m101093h().m101129m() != 1 && fileRelation != null && fileRelation.getLocalUri() != null && c20401o.f75187b != null) {
            if (attVideo != null) {
                objectId2 = attVideo.getObjectId2();
            } else {
                objectId2 = null;
            }
            c20401o.f75187b.mo63311a(fileRelation.getLocalUri(), fileRelation.getLocalUri(), "", "", objectId2);
            return;
        }
        if (fileRelation == null) {
            fileRelation = new FileRelation();
            fileRelation.setCrc(attVideo.getObjectId());
            fileRelation.setObjectid(attVideo.getObjectId2());
        }
        c20401o.m80764j(c20401o.f75186a, attVideo.getObjectId2(), attVideo.getResid(), attVideo.getIsMirror(), attVideo.getFid(), attVideo.getMirrorConfig(), fileRelation);
    }

    /* renamed from: j */
    public final void m80764j(Activity context, String objectId, String resId, int isMirror, String fid, String mirrorConfig, FileRelation fileRelation) {
        if (!C26117w.m106867s(resId) || !C26117w.m106867s(objectId)) {
            if (isMirror == 1 && C33960f.m137139o(fid) && !Objects.equals(AccountManager.m97946E().m97969F().getFid(), fid)) {
                if (this.f75187b != null) {
                    C6518a.m23606k(context, "暂时无法播放，请稍后再试!").m23623s();
                    this.f75187b.onError();
                    return;
                }
                return;
            }
            m80769o(context, objectId, resId, isMirror, fid, mirrorConfig, fileRelation);
        }
    }

    /* renamed from: k */
    public final void m80765k(FragmentActivity context, Attachment attachment) {
        AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
        C38142b.m157025p(context).m157034m(att_clouddisk.getObjectId()).observe(context, new a(att_clouddisk, context));
    }

    /* renamed from: n */
    public void m80768n(FragmentActivity context, final Attachment attachment) {
        if (attachment.getAtt_video() != null) {
            final AttVideo att_video = attachment.getAtt_video();
            m80763i(context.getApplicationContext(), att_video).observe(context, new Observer() { // from class: com.chaoxing.mobile.player.attachment.n
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C20401o.m80757c(this.f75184a, att_video, (FileRelation) obj);
                }
            });
        } else if (attachment.getAtt_clouddisk() != null) {
            m80765k(context, attachment);
        } else {
            attachment.getAtt_noteVideo();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public final void m80769o(Activity context, String objectId, String resId, int isMirror, String fid, String mirrorConfig, FileRelation fileRelation) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(fid, isMirror, mirrorConfig)).m135176k(new c()).m135168c(C2987b.m4497r(fid, isMirror, mirrorConfig)).m160426g(InterfaceC35306b.class)).m140610x0(AccountManager.m97946E().m97969F().getPuid(), resId, objectId).observe((LifecycleOwner) context, new b(fileRelation, objectId));
    }

    /* renamed from: s */
    public final void m80773s(FileRelation fileRelation) {
        ((InterfaceC35306b) C32535s.m132432d(C2986a.f3179e, true).m160426g(InterfaceC35306b.class)).m140579k1(C21883s.m87231r5(fileRelation.getCrc())).mo160392i(new d(fileRelation));
    }
}
