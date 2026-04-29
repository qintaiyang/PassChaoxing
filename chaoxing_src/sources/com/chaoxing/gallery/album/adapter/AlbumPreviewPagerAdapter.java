package com.chaoxing.gallery.album.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.chaoxing.gallery.C7443a;
import com.chaoxing.gallery.album.AlbumPreviewImageFragment;
import com.chaoxing.gallery.album.DefaultAlbumPreviewVideoFragment;
import com.chaoxing.gallery.album.bean.Album;
import com.chaoxing.gallery.album.widget.AlbumLazyFragment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumPreviewPagerAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    public List<Album> f23676a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<Album> list = this.f23676a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int i11) {
        Album album = this.f23676a.get(i11);
        if (!album.getMediaMineType().isVideo()) {
            return AlbumPreviewImageFragment.m27689k9(AlbumPreviewImageFragment.Params.create(album));
        }
        AlbumLazyFragment albumLazyFragmentMo41528d = C7443a.m27615a().mo41528d(album.getUri());
        return albumLazyFragmentMo41528d == null ? DefaultAlbumPreviewVideoFragment.m27694q9() : albumLazyFragmentMo41528d;
    }

    public void setData(List<Album> list) {
        this.f23676a.clear();
        if (list != null) {
            this.f23676a.addAll(list);
        }
        notifyDataSetChanged();
    }

    public AlbumPreviewPagerAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f23676a = new ArrayList();
    }
}
