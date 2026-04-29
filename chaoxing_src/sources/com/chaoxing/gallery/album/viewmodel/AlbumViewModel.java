package com.chaoxing.gallery.album.viewmodel;

import ac.C0121a;
import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import ca.C3168a;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.C7443a;
import com.chaoxing.gallery.CropConfig;
import com.chaoxing.gallery.VideoConfig;
import com.chaoxing.gallery.album.bean.Album;
import com.chaoxing.gallery.album.bean.AlbumFolder;
import com.chaoxing.gallery.album.viewmodel.AlbumViewModel;
import com.chaoxing.gallery.data.MediaMineType;
import com.chaoxing.gallery.internal.AlbumOptions;
import com.chaoxing.gallery.internal.C7482a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ec.C32803b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p1117yb.C41622a;
import p1151zb.C41919a;
import p602gc.C33333c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<List<AlbumFolder>> f23687a;

    /* renamed from: b */
    public MediatorLiveData<List<Album>> f23688b;

    /* renamed from: c */
    public MediatorLiveData<List<Album>> f23689c;

    /* renamed from: d */
    public List<AlbumFolder> f23690d;

    /* renamed from: e */
    public List<Album> f23691e;

    /* renamed from: f */
    public AlbumFolder f23692f;

    /* renamed from: g */
    public boolean f23693g;

    /* renamed from: h */
    public AlbumOptions f23694h;

    /* renamed from: i */
    public C7482a f23695i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.viewmodel.AlbumViewModel$a */
    public class C7466a implements InterfaceC40499d<List<Album>> {

        /* renamed from: a */
        public final /* synthetic */ AlbumFolder f23696a;

        public C7466a(AlbumFolder albumFolder) {
            this.f23696a = albumFolder;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Album> list) {
            AlbumViewModel.this.f23688b.postValue(this.f23696a.getAlbumList());
            AlbumViewModel.this.f23691e.clear();
            AlbumViewModel.this.f23691e.addAll(list);
            AlbumViewModel.this.f23689c.postValue(AlbumViewModel.this.f23691e);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.viewmodel.AlbumViewModel$b */
    public class C7467b implements InterfaceC40499d<Album> {
        public C7467b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Album album) {
            AlbumViewModel.this.m27752j(album);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.gallery.album.viewmodel.AlbumViewModel$c */
    public class C7468c implements InterfaceC40498c<Album> {

        /* renamed from: a */
        public final /* synthetic */ Uri f23699a;

        public C7468c(Uri uri) {
            this.f23699a = uri;
        }

        /* renamed from: a */
        public Album m27771a() {
            AlbumSelector.UriMode uriMode;
            NBSRunnableInstrumentation.preRunMethod(this);
            Application application = AlbumViewModel.this.getApplication();
            Uri uri = this.f23699a;
            if (AlbumViewModel.this.f23694h.uriMode == 1) {
                uriMode = AlbumSelector.UriMode.MEDIA;
            } else {
                uriMode = AlbumSelector.UriMode.FILE;
            }
            Album albumM133381m = C32803b.m133381m(application, uri, uriMode);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return albumM133381m;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Album doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Album albumM27771a = m27771a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return albumM27771a;
        }
    }

    /* renamed from: H */
    private void m27731H() {
        C7482a c7482a = this.f23695i;
        if (c7482a == null || c7482a.m27842a() == null || this.f23695i.m27842a().isEmpty()) {
            return;
        }
        List<Uri> listM27842a = this.f23695i.m27842a();
        AlbumFolder albumFolderM27765w = m27765w();
        if (albumFolderM27765w == null || albumFolderM27765w.getAlbumList() == null) {
            return;
        }
        for (Album album : albumFolderM27765w.getAlbumList()) {
            if (listM27842a.contains(album.getUri())) {
                album.setSelected(true);
                this.f23691e.add(album);
            }
            if (listM27842a.size() == this.f23691e.size()) {
                break;
            }
        }
        int i11 = 0;
        while (i11 < this.f23691e.size()) {
            Album album2 = this.f23691e.get(i11);
            i11++;
            album2.setSelectedNum(i11);
        }
        this.f23689c.postValue(this.f23691e);
    }

    /* renamed from: c */
    public static /* synthetic */ void m27734c(AlbumViewModel albumViewModel, LiveData liveData, List list) {
        albumViewModel.f23687a.removeSource(liveData);
        albumViewModel.f23690d.clear();
        if (list != null) {
            albumViewModel.f23690d.addAll(list);
        }
        albumViewModel.m27731H();
        albumViewModel.f23687a.postValue(albumViewModel.f23690d);
    }

    /* renamed from: d */
    public static /* synthetic */ List m27735d(C41622a c41622a, List list) {
        ArrayList arrayList = new ArrayList();
        List<Uri> listM168530b = c41622a.m168530b();
        if (listM168530b != null) {
            for (Uri uri : listM168530b) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Album album = (Album) it.next();
                        if (Objects.equals(uri, album.getUri())) {
                            album.setSelected(true);
                            arrayList.add(album);
                            break;
                        }
                    }
                }
            }
        }
        int i11 = 0;
        while (i11 < arrayList.size()) {
            Album album2 = (Album) arrayList.get(i11);
            i11++;
            album2.setSelectedNum(i11);
        }
        return arrayList;
    }

    /* renamed from: A */
    public C7482a m27741A() {
        return this.f23695i;
    }

    /* renamed from: B */
    public boolean m27742B(Activity activity, MediaMineType mediaMineType) {
        C7482a c7482a = this.f23695i;
        if (c7482a == null || c7482a.f23792b == null) {
            return true;
        }
        Iterator<Album> it = this.f23691e.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getMediaMineType().isImage()) {
                i11++;
            }
        }
        C33333c c33333c = new C33333c(mediaMineType);
        c33333c.m135116d(this.f23691e.size());
        c33333c.m135117e(i11);
        return !this.f23695i.f23792b.mo55420a(activity, this.f23694h, c33333c);
    }

    /* renamed from: C */
    public boolean m27743C() {
        return this.f23693g;
    }

    /* renamed from: D */
    public boolean m27744D() {
        AlbumFolder albumFolder;
        AlbumOptions albumOptions = this.f23694h;
        return albumOptions != null && albumOptions.useCamera && (albumFolder = this.f23692f) != null && Objects.equals(albumFolder.getBucketId(), "-1");
    }

    /* renamed from: E */
    public boolean m27745E() {
        CropConfig cropConfig;
        AlbumOptions albumOptions = this.f23694h;
        return albumOptions != null && albumOptions.selectedMaxCount == 1 && (cropConfig = albumOptions.cropConfig) != null && cropConfig.supportCrop;
    }

    /* renamed from: F */
    public void m27746F(Uri uri) {
        if (uri == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new C7468c(uri)).mo31205b(new C7467b());
    }

    /* renamed from: G */
    public void m27747G(boolean z11) {
        this.f23693g = z11;
    }

    /* renamed from: I */
    public void m27748I(AlbumOptions albumOptions, C7482a c7482a) {
        this.f23694h = albumOptions;
        this.f23695i = c7482a;
    }

    /* renamed from: L */
    public LiveData<Boolean> m27751L(Activity activity) {
        final LiveData<Boolean> liveDataMo41527c;
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (C7443a.m27615a() == null || (liveDataMo41527c = C7443a.m27615a().mo41527c(activity)) == null) {
            mediatorLiveData.postValue(Boolean.TRUE);
            return mediatorLiveData;
        }
        mediatorLiveData.addSource(liveDataMo41527c, new Observer() { // from class: bc.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlbumViewModel.m27732a(mediatorLiveData, liveDataMo41527c, (Boolean) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: j */
    public final void m27752j(Album album) {
        AlbumFolder albumFolderM133370b;
        if (album == null) {
            return;
        }
        Iterator<AlbumFolder> it = this.f23690d.iterator();
        while (true) {
            if (!it.hasNext()) {
                albumFolderM133370b = null;
                break;
            } else {
                albumFolderM133370b = it.next();
                if (Objects.equals(album.getParentId(), albumFolderM133370b.getBucketId())) {
                    break;
                }
            }
        }
        if (albumFolderM133370b == null) {
            albumFolderM133370b = C32803b.m133370b(album.getParentId(), album.getParentName());
        }
        AlbumFolder albumFolderM27765w = m27765w();
        if (albumFolderM27765w != null && albumFolderM27765w.getAlbumList() != null) {
            albumFolderM27765w.getAlbumList().add(0, album);
            if (!Objects.equals(albumFolderM133370b.getBucketId(), albumFolderM27765w.getBucketId())) {
                albumFolderM133370b.getAlbumList().add(0, album);
            }
        }
        AlbumFolder albumFolder = this.f23692f;
        if (albumFolder != null) {
            this.f23688b.postValue(albumFolder.getAlbumList());
        }
        album.setSelected(true);
        album.setSelectedNum(this.f23691e.size() + 1);
        this.f23691e.add(album);
        this.f23689c.postValue(this.f23691e);
    }

    /* renamed from: k */
    public boolean m27753k(Album album) {
        if (album == null || album.getUri() == null) {
            return false;
        }
        return C0121a.m613e(getApplication(), album.getUri());
    }

    /* renamed from: l */
    public LiveData<Boolean> m27754l(final Album album) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        VideoConfig videoConfig = this.f23694h.videoConfig;
        if (videoConfig == null || !videoConfig.supportLimitSize) {
            mutableLiveData.postValue(Boolean.TRUE);
            return mutableLiveData;
        }
        if (album.getCompressSize() == 0) {
            new Thread(new Runnable() { // from class: bc.e
                @Override // java.lang.Runnable
                public final void run() {
                    AlbumViewModel.m27733b(this.f3004a, album, mutableLiveData);
                }
            }).start();
            return mutableLiveData;
        }
        mutableLiveData.postValue(Boolean.valueOf(album.getCompressSize() <= this.f23694h.videoConfig.maxLimitSize));
        return mutableLiveData;
    }

    /* renamed from: m */
    public void m27755m(AlbumFolder albumFolder) {
        if (albumFolder != null) {
            this.f23692f = albumFolder;
            albumFolder.setSelected(true);
            this.f23688b.postValue(albumFolder.getAlbumList());
        }
    }

    /* renamed from: n */
    public void m27756n() {
        if (this.f23694h == null) {
            return;
        }
        C41919a c41919aM169502a = C41919a.m169502a();
        Application application = getApplication();
        AlbumOptions albumOptions = this.f23694h;
        final LiveData<List<AlbumFolder>> liveDataM169503b = c41919aM169502a.m169503b(application, albumOptions.selectMode, albumOptions.uriMode == 1 ? AlbumSelector.UriMode.MEDIA : AlbumSelector.UriMode.FILE, albumOptions.imageTypes);
        this.f23687a.addSource(liveDataM169503b, new Observer() { // from class: bc.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlbumViewModel.m27734c(this.f3000a, liveDataM169503b, (List) obj);
            }
        });
    }

    /* renamed from: o */
    public List<AlbumFolder> m27757o() {
        return this.f23690d;
    }

    /* renamed from: p */
    public LiveData<List<AlbumFolder>> m27758p() {
        return this.f23687a;
    }

    /* renamed from: q */
    public List<Album> m27759q() {
        ArrayList arrayList = new ArrayList();
        AlbumFolder albumFolder = this.f23692f;
        if (albumFolder != null && albumFolder.getAlbumList() != null) {
            arrayList.addAll(this.f23692f.getAlbumList());
        }
        return arrayList;
    }

    /* renamed from: r */
    public LiveData<List<Album>> m27760r() {
        return this.f23688b;
    }

    /* renamed from: s */
    public List<Album> m27761s() {
        return this.f23691e;
    }

    /* renamed from: t */
    public List<Album> m27762t() {
        return new ArrayList(this.f23691e);
    }

    /* renamed from: u */
    public LiveData<List<Album>> m27763u() {
        return this.f23689c;
    }

    /* renamed from: v */
    public long m27764v() {
        Iterator<Album> it = this.f23691e.iterator();
        long size = 0;
        while (it.hasNext()) {
            size += it.next().getSize();
        }
        return size;
    }

    /* renamed from: w */
    public final AlbumFolder m27765w() {
        for (AlbumFolder albumFolder : this.f23690d) {
            if ("-1".equals(albumFolder.getBucketId())) {
                return albumFolder;
            }
        }
        return null;
    }

    /* renamed from: x */
    public AlbumFolder m27766x() {
        return this.f23692f;
    }

    /* renamed from: y */
    public AlbumOptions m27767y() {
        return this.f23694h;
    }

    /* renamed from: z */
    public List<Uri> m27768z() {
        ArrayList arrayList = new ArrayList();
        Iterator<Album> it = this.f23691e.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getUri());
        }
        return arrayList;
    }

    public AlbumViewModel(@NonNull Application application) {
        super(application);
        this.f23687a = new MediatorLiveData<>();
        this.f23688b = new MediatorLiveData<>();
        this.f23689c = new MediatorLiveData<>();
        this.f23690d = new ArrayList();
        this.f23691e = new ArrayList();
    }

    /* renamed from: a */
    public static /* synthetic */ void m27732a(MediatorLiveData mediatorLiveData, LiveData liveData, Boolean bool) {
        mediatorLiveData.removeSource(liveData);
        mediatorLiveData.postValue(bool);
    }

    /* renamed from: b */
    public static /* synthetic */ void m27733b(AlbumViewModel albumViewModel, Album album, MutableLiveData mutableLiveData) {
        boolean z11;
        albumViewModel.getClass();
        try {
            album.setCompressSize(C3168a.m5384c(albumViewModel.getApplication(), album.getUri(), 540));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (album.getCompressSize() <= albumViewModel.f23694h.videoConfig.maxLimitSize) {
            z11 = true;
        } else {
            z11 = false;
        }
        mutableLiveData.postValue(Boolean.valueOf(z11));
    }

    /* renamed from: J */
    public void m27749J(Album album) {
        album.setSelected(!album.isSelected());
        if (album.isSelected()) {
            this.f23691e.add(album);
        } else {
            this.f23691e.remove(album);
        }
        int i11 = 0;
        while (i11 < this.f23691e.size()) {
            Album album2 = this.f23691e.get(i11);
            i11++;
            album2.setSelectedNum(i11);
        }
        this.f23689c.postValue(this.f23691e);
    }

    /* renamed from: K */
    public void m27750K(final C41622a c41622a) {
        AlbumFolder albumFolderM27765w = m27765w();
        AlbumFolder albumFolderM27766x = m27766x();
        if (albumFolderM27765w != null && albumFolderM27765w.getAlbumList() != null && albumFolderM27766x != null && albumFolderM27766x.getAlbumList() != null) {
            final List<Album> albumList = albumFolderM27765w.getAlbumList();
            if (c41622a.m168529a() != null && !c41622a.m168529a().isEmpty()) {
                albumList.addAll(0, c41622a.m168529a());
                if (!Objects.equals(albumFolderM27765w.getBucketId(), albumFolderM27766x.getBucketId())) {
                    albumFolderM27766x.getAlbumList().addAll(0, c41622a.m168529a());
                }
            }
            for (Album album : albumList) {
                album.setSelected(false);
                album.setSelectedNum(0);
            }
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: bc.d
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return AlbumViewModel.m27735d(c41622a, albumList);
                }
            }).mo31205b(new C7466a(albumFolderM27766x));
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.f23695i = null;
    }
}
