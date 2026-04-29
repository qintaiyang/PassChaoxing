package com.chaoxing.mobile.components.gallery;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import be.C2947a;
import com.chaoxing.gallery.AbsCropHandler;
import com.chaoxing.gallery.AbsEditHandler;
import com.chaoxing.gallery.album.widget.AlbumLazyFragment;
import com.chaoxing.mobile.components.gallery.AlbumPreviewVideoFragment;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.webapp.jsprotocal.course.C22984e;
import java.io.File;
import org.android.agoo.message.MessageService;
import p010a9.C0112b;
import p512dc.InterfaceC32515a;
import p899qv.C39327a;
import p987uf.C40503b;
import p987uf.C40505d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.components.gallery.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10899a implements InterfaceC32515a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.components.gallery.a$a */
    public class a implements C16753a.c {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f36926a;

        public a(final MutableLiveData val$checkLiveData) {
            this.f36926a = val$checkLiveData;
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            this.f36926a.postValue(Boolean.TRUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.components.gallery.a$b */
    public class b implements C16753a.d {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f36928a;

        public b(final MutableLiveData val$checkLiveData) {
            this.f36928a = val$checkLiveData;
        }

        @Override // com.chaoxing.mobile.login.C16753a.d
        public void onCancel() {
            this.f36928a.postValue(Boolean.FALSE);
        }
    }

    @Override // p512dc.InterfaceC32515a
    /* renamed from: a */
    public void mo41525a(boolean granted) {
        if (granted) {
            C2947a.m4223g(C22984e.f84846m).postValue(MessageService.MSG_DB_COMPLETE);
        } else {
            C2947a.m4223g(C22984e.f84846m).postValue("102");
        }
    }

    @Override // p512dc.InterfaceC32515a
    /* renamed from: b */
    public AbsCropHandler mo41526b() {
        return new C40503b();
    }

    @Override // p512dc.InterfaceC32515a
    /* renamed from: c */
    public LiveData<Boolean> mo41527c(Activity activity) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (C39327a.f143011Q) {
            C16753a.m64943d(activity, "当前账号暂未实名认证，根据法律法规规定，使用上传图片/视频到云盘功能时，需要您上传身份信息完成实名认证。", new a(mutableLiveData), new b(mutableLiveData));
            return mutableLiveData;
        }
        mutableLiveData.postValue(Boolean.TRUE);
        return mutableLiveData;
    }

    @Override // p512dc.InterfaceC32515a
    /* renamed from: e */
    public AbsEditHandler mo41529e() {
        return new C40505d();
    }

    @Override // p512dc.InterfaceC32515a
    /* renamed from: d */
    public AlbumLazyFragment mo41528d(Uri uri) {
        return AlbumPreviewVideoFragment.m41521r9(AlbumPreviewVideoFragment.Params.create(uri));
    }

    @Override // p512dc.InterfaceC32515a
    public Uri getUriForFile(Context context, File file) {
        return FileProvider.getUriForFile(context.getApplicationContext(), C0112b.m560a() + ".appFileProvider", file);
    }
}
