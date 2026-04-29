package com.chaoxing.mobile.group.p230ui;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bw.C3030c;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.mobile.common.C10883e;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import java.io.File;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AlbunGalleryFragment extends TopicImageViewerFragment {

    /* renamed from: J1 */
    public static final String f50467J1 = "imageItem";

    /* renamed from: K1 */
    public static final String f50468K1 = "offset";

    /* renamed from: L1 */
    public static final String f50469L1 = "totalCount";

    /* renamed from: M1 */
    public static final String f50470M1 = "canCheckOriImg";

    /* renamed from: I1 */
    public InterfaceC14576a f50471I1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbunGalleryFragment$a */
    public interface InterfaceC14576a {
        void onDelete();
    }

    /* renamed from: lc */
    public static AlbunGalleryFragment m56256lc(Bundle data) {
        AlbunGalleryFragment albunGalleryFragment = new AlbunGalleryFragment();
        albunGalleryFragment.setArguments(data);
        return albunGalleryFragment;
    }

    @Override // com.chaoxing.mobile.group.p230ui.TopicImageViewerFragment
    /* renamed from: Wa */
    public void mo56258Wa() {
        InterfaceC14576a interfaceC14576a = this.f50471I1;
        if (interfaceC14576a != null) {
            interfaceC14576a.onDelete();
        }
    }

    /* renamed from: mc */
    public void m56259mc(InterfaceC14576a onDeleteListener) {
        this.f50471I1 = onDeleteListener;
    }

    @Override // com.chaoxing.mobile.group.p230ui.TopicImageViewerFragment
    /* renamed from: Gb */
    public void mo56257Gb(String newFilePath, int position) {
        super.mo56257Gb(newFilePath, position);
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && (activity instanceof AlbumGalleryActivity)) {
            ((AlbumGalleryActivity) activity).m56190g5(newFilePath, position);
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.TopicImageViewerFragment
    /* renamed from: pb */
    public void mo56260pb() throws NoSuchAlgorithmException, NumberFormatException {
        AlbumItem albumItem;
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (albumItem = (AlbumItem) arguments.getParcelable("imageItem")) != null) {
            this.f54611Z0 = arguments.getInt(C10883e.f36843a);
            this.f54621f = arguments.getInt("offset");
            this.f54623g = arguments.getInt("totalCount");
            if (albumItem.isFromServer()) {
                string = C3030c.m4697f(albumItem.getMediaUrl());
                if (!C26115u.m106829l(string)) {
                    if (!new File(string).exists()) {
                        string = albumItem.getMediaUrl();
                    } else {
                        string = "file://" + string;
                    }
                }
            } else {
                Uri uri = Uri.parse(albumItem.getMediaPath());
                if (!UriFile.isMediaUri(uri) && !UriFile.isFileUri(uri)) {
                    string = "file://" + albumItem.getMediaPath();
                } else {
                    string = uri.toString();
                }
            }
            if (C26117w.m106867s(string)) {
                return;
            }
            String strM60286Cb = m60286Cb(string);
            this.f54593N = strM60286Cb;
            this.f54619e = strM60286Cb;
            PreviewConfig config = albumItem.getConfig();
            this.f54614b0 = config;
            if (config == null) {
                this.f54614b0 = new PreviewConfig();
            }
            this.f54627i.setVisibility(8);
            m60313Yb();
            m60311Xb();
            m60325gc(8);
            m60320dc();
            m60323fc();
            m60292Ka();
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.TopicImageViewerFragment
    /* renamed from: qb */
    public void mo56261qb(View view) {
        super.mo56261qb(view);
    }
}
