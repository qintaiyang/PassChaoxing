package com.chaoxing.mobile.librarys.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import com.chaoxing.imageeditlibrary.EditorParams;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.group.p230ui.AlbumGalleryActivity;
import com.chaoxing.mobile.main.branch.C16960q;
import com.chaoxing.mobile.note.C17351f;
import com.fanzhou.util.C26117w;
import fj.InterfaceC33090c;
import ie.C33964j;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import p681jc.C35133c;
import p878q9.C39258a;
import p990uj.InterfaceC40530m;
import tc.C40272c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16373m implements InterfaceC40530m {
    @Override // p990uj.InterfaceC40530m
    /* renamed from: e */
    public String mo63320e(Intent data) {
        if (data == null) {
            return null;
        }
        String stringExtra = data.getStringExtra(EditImageActivity.f23951V);
        if (data.getBooleanExtra(EditImageActivity.f23952W, false) && !C26117w.m106867s(stringExtra) && new File(stringExtra).exists()) {
            return stringExtra;
        }
        return null;
    }

    @Override // p990uj.InterfaceC40530m
    /* renamed from: a */
    public void mo63316a(Activity activity, Fragment fragment, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) AlbumGalleryActivity.class);
        if (args != null) {
            intent.putExtras(args);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40530m
    /* renamed from: c */
    public void mo63318c(Activity activity, Fragment fragment, String mImagePath, int resultImageType, int position, int requestCode) throws NoSuchAlgorithmException {
        String str;
        if (mImagePath.startsWith("file")) {
            Uri uri = Uri.parse(mImagePath);
            if (uri == null) {
                return;
            } else {
                mImagePath = uri.getPath();
            }
        }
        File file = new File(mImagePath);
        if (file.exists()) {
            String name = file.getName();
            String strM137169c = C33964j.m137169c(C40272c.m163522j());
            if (resultImageType == 1) {
                str = strM137169c + ".png";
            } else {
                str = strM137169c + C19747o.f72588d;
            }
            if (fragment != null) {
                activity = fragment.getActivity();
            }
            String strReplace = mImagePath.replace(name, str);
            EditorParams editorParams = new EditorParams();
            editorParams.setImageUri(Uri.fromFile(file));
            editorParams.setOutputPath(strReplace);
            editorParams.setOutputType(resultImageType);
            editorParams.setInsertGallery(C16960q.m65651a().m65653c(activity));
            if (fragment != null) {
                fragment.startActivityForResult(C35133c.m139305e(fragment.getContext(), editorParams), requestCode);
            } else if (activity != null) {
                activity.startActivityForResult(C35133c.m139305e(activity, editorParams), requestCode);
            }
        }
    }

    @Override // p990uj.InterfaceC40530m
    /* renamed from: b */
    public PopupWindow mo63317b(View rootView, String imageHtml, String path, int y11, boolean isEdit, Context context, InterfaceC33090c listener) {
        return C17351f.m67379o(rootView, imageHtml, path, y11, isEdit, context, listener);
    }

    @Override // p990uj.InterfaceC40530m
    /* renamed from: d */
    public void mo63319d(String path, InterfaceC10351d0 uploadFileToCloudListener) {
        Uri uriFromFile;
        if (C26117w.m106867s(path) && uploadFileToCloudListener != null) {
            uploadFileToCloudListener.mo30154a(null);
        }
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        cloudUploadConfig.putRequestParams("uploadtype", C39258a.f142641e);
        if (path.startsWith(CommonUtility.PREFIX_URI)) {
            uriFromFile = Uri.parse(path);
        } else {
            File file = new File(path);
            if (!file.exists()) {
                if (uploadFileToCloudListener != null) {
                    uploadFileToCloudListener.mo30154a(null);
                    return;
                }
                return;
            }
            uriFromFile = Uri.fromFile(file);
        }
        if (uriFromFile == null) {
            if (uploadFileToCloudListener != null) {
                uploadFileToCloudListener.mo30154a(null);
                return;
            }
            return;
        }
        C10807b.m41066p().m41068B(uriFromFile, cloudUploadConfig, uploadFileToCloudListener);
    }
}
