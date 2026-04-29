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
import ca.C3168a;
import com.chaoxing.gallery.VideoConfig;
import com.chaoxing.gallery.album.bean.Album;
import com.chaoxing.gallery.album.viewmodel.AlbumPreviewViewModel;
import com.chaoxing.gallery.internal.AlbumOptions;
import com.chaoxing.gallery.internal.C7483b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p1045wb.InterfaceC41182j;
import p1117yb.C41622a;
import p602gc.C33333c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumPreviewViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<List<Album>> f23678a;

    /* renamed from: b */
    public MediatorLiveData<List<Album>> f23679b;

    /* renamed from: c */
    public List<Album> f23680c;

    /* renamed from: d */
    public List<Album> f23681d;

    /* renamed from: e */
    public List<Album> f23682e;

    /* renamed from: f */
    public AlbumOptions f23683f;

    /* renamed from: g */
    public C7483b f23684g;

    /* renamed from: h */
    public int f23685h;

    /* renamed from: i */
    public boolean f23686i;

    /* renamed from: o */
    public boolean m27721o(Album album) {
        if (album != null && album.getMediaMineType().isImage()) {
            if (album.isSelected()) {
                return true;
            }
            int size = this.f23681d.size();
            AlbumOptions albumOptions = this.f23683f;
            int i11 = albumOptions.selectedImageMaxCount;
            if (i11 > 0) {
                return size < i11;
            }
            if (size < albumOptions.selectedMaxCount) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m27708b(Uri uri) {
        int iM27716j;
        Album albumM27711e;
        if (uri == null || (albumM27711e = m27711e((iM27716j = m27716j()))) == null) {
            return;
        }
        Album album = new Album("");
        album.setUri(uri);
        album.setDateTaken(System.currentTimeMillis());
        album.setMediaMineType(albumM27711e.getMediaMineType());
        album.setSelected(true);
        this.f23682e.add(0, album);
        this.f23680c.add(iM27716j, album);
        int iM27717k = m27717k(albumM27711e);
        if (iM27717k >= 0) {
            this.f23681d.remove(iM27717k);
            this.f23681d.add(iM27717k, album);
        } else {
            this.f23681d.add(album);
        }
        this.f23678a.postValue(this.f23680c);
        this.f23679b.postValue(this.f23681d);
    }

    /* renamed from: c */
    public boolean m27709c(Album album) {
        if (album == null || album.getUri() == null) {
            return false;
        }
        return C0121a.m613e(getApplication(), album.getUri());
    }

    /* renamed from: d */
    public LiveData<Boolean> m27710d(final Album album) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        VideoConfig videoConfig = this.f23683f.videoConfig;
        if (videoConfig == null || !videoConfig.supportLimitSize) {
            mutableLiveData.postValue(Boolean.TRUE);
            return mutableLiveData;
        }
        if (album.getCompressSize() == 0) {
            new Thread(new Runnable() { // from class: bc.a
                @Override // java.lang.Runnable
                public final void run() {
                    AlbumPreviewViewModel.m27707a(this.f2995a, album, mutableLiveData);
                }
            }).start();
            return mutableLiveData;
        }
        mutableLiveData.postValue(Boolean.valueOf(album.getCompressSize() <= this.f23683f.videoConfig.maxLimitSize));
        return mutableLiveData;
    }

    /* renamed from: e */
    public Album m27711e(int i11) {
        if (i11 < 0 || i11 >= this.f23680c.size()) {
            return null;
        }
        return this.f23680c.get(i11);
    }

    /* renamed from: f */
    public void m27712f() {
        if (this.f23684g == null) {
            return;
        }
        this.f23680c.clear();
        if (this.f23684g.m27845b() != null) {
            this.f23680c.addAll(this.f23684g.m27845b());
        }
        this.f23678a.postValue(this.f23680c);
        m27728v();
    }

    /* renamed from: g */
    public LiveData<List<Album>> m27713g() {
        return this.f23678a;
    }

    /* renamed from: h */
    public int m27714h(Album album) {
        if (album != null) {
            return this.f23680c.indexOf(album);
        }
        return -1;
    }

    /* renamed from: j */
    public int m27716j() {
        return this.f23685h;
    }

    /* renamed from: k */
    public int m27717k(Album album) {
        if (album == null) {
            return -1;
        }
        for (int i11 = 0; i11 < this.f23681d.size(); i11++) {
            if (Objects.equals(this.f23681d.get(i11).getUri(), album.getUri())) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: l */
    public List<Album> m27718l() {
        return this.f23681d;
    }

    /* renamed from: m */
    public LiveData<List<Album>> m27719m() {
        return this.f23679b;
    }

    /* renamed from: n */
    public List<Uri> m27720n() {
        ArrayList arrayList = new ArrayList();
        Iterator<Album> it = this.f23681d.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getUri());
        }
        return arrayList;
    }

    /* renamed from: p */
    public boolean m27722p(Activity activity, Album album) {
        C7483b c7483b = this.f23684g;
        if (c7483b == null || c7483b.f23797e == null) {
            return true;
        }
        Iterator<Album> it = this.f23681d.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getMediaMineType().isImage()) {
                i11++;
            }
        }
        C33333c c33333c = new C33333c(album.getMediaMineType());
        c33333c.m135116d(this.f23681d.size());
        c33333c.m135117e(i11);
        return !this.f23684g.f23797e.mo55420a(activity, this.f23683f, c33333c);
    }

    /* renamed from: q */
    public boolean m27723q() {
        return this.f23686i;
    }

    /* renamed from: r */
    public boolean m27724r() {
        C7483b c7483b = this.f23684g;
        return (c7483b == null || c7483b.m27847d() == null || this.f23684g.m27847d().isEmpty()) ? false : true;
    }

    /* renamed from: t */
    public void m27726t(boolean z11) {
        this.f23686i = z11;
    }

    /* renamed from: u */
    public void m27727u(int i11) {
        this.f23685h = i11;
    }

    /* renamed from: v */
    public final void m27728v() {
        this.f23681d.clear();
        if (this.f23684g.m27847d() != null) {
            this.f23681d.addAll(this.f23684g.m27847d());
        }
        this.f23679b.postValue(this.f23681d);
    }

    /* renamed from: w */
    public void m27729w(AlbumOptions albumOptions, C7483b c7483b) {
        this.f23683f = albumOptions;
        this.f23684g = c7483b;
        this.f23685h = c7483b.m27846c();
        this.f23686i = c7483b.m27848e();
    }

    /* renamed from: x */
    public void m27730x(Album album) {
        if (album != null) {
            album.setSelected(!album.isSelected());
            if (album.isSelected()) {
                this.f23681d.add(album);
            } else {
                this.f23681d.remove(album);
            }
            this.f23679b.postValue(this.f23681d);
        }
    }

    public AlbumPreviewViewModel(@NonNull Application application) {
        super(application);
        this.f23678a = new MediatorLiveData<>();
        this.f23679b = new MediatorLiveData<>();
        this.f23680c = new ArrayList();
        this.f23681d = new ArrayList();
        this.f23682e = new ArrayList();
    }

    /* renamed from: a */
    public static /* synthetic */ void m27707a(AlbumPreviewViewModel albumPreviewViewModel, Album album, MutableLiveData mutableLiveData) {
        boolean z11;
        albumPreviewViewModel.getClass();
        try {
            album.setCompressSize(C3168a.m5384c(albumPreviewViewModel.getApplication(), album.getUri(), 540));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (album.getCompressSize() <= albumPreviewViewModel.f23683f.videoConfig.maxLimitSize) {
            z11 = true;
        } else {
            z11 = false;
        }
        mutableLiveData.postValue(Boolean.valueOf(z11));
    }

    /* renamed from: i */
    public long m27715i() {
        Album albumM27711e = m27711e(m27716j());
        if (albumM27711e != null) {
            return albumM27711e.getSize();
        }
        return 0L;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.f23684g = null;
    }

    /* renamed from: s */
    public void m27725s(int i11) {
        InterfaceC41182j interfaceC41182j;
        Album albumM27711e;
        List<Uri> listM27720n = m27720n();
        if (i11 == 1 && listM27720n.isEmpty() && (albumM27711e = m27711e(this.f23685h)) != null) {
            listM27720n.add(albumM27711e.getUri());
        }
        C41622a c41622a = new C41622a();
        c41622a.m168534f(listM27720n);
        c41622a.m168532d(this.f23686i);
        c41622a.m168533e(new ArrayList(this.f23682e));
        C7483b c7483b = this.f23684g;
        if (c7483b != null && (interfaceC41182j = c7483b.f23798f) != null) {
            interfaceC41182j.mo27660a(c41622a, i11);
        }
    }
}
