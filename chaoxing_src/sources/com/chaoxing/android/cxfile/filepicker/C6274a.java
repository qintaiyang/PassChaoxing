package com.chaoxing.android.cxfile.filepicker;

import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.cxfile.C6238b;
import com.chaoxing.android.cxfile.C6289h;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.MimeTypes;
import com.chaoxing.router.reader.bean.BookFormat;
import java.io.File;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxfile.filepicker.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6274a {
    /* renamed from: c */
    public static boolean m22716c(ImageView imageView, String str, Uri uri) {
        if (BookFormat.FORMAT_TXT.equalsIgnoreCase(str)) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_txt_75)).m17547m1(imageView);
            return true;
        }
        if (".doc".equalsIgnoreCase(str) || ".docx".equalsIgnoreCase(str)) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_word_75)).m17547m1(imageView);
            return true;
        }
        if (".xls".equalsIgnoreCase(str) || ".xlsx".equalsIgnoreCase(str)) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_excel_75)).m17547m1(imageView);
            return true;
        }
        if (".ppt".equalsIgnoreCase(str) || ".pptx".equalsIgnoreCase(str)) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_ppt_75)).m17547m1(imageView);
            return true;
        }
        if (BookFormat.FORMAT_EPUB.equalsIgnoreCase(str)) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_epub_75)).m17547m1(imageView);
            return true;
        }
        if (BookFormat.FORMAT_PDF.equalsIgnoreCase(str)) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_pdf_75)).m17547m1(imageView);
            return true;
        }
        if (BookFormat.FORMAT_PDZ.equalsIgnoreCase(str)) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_pdz_75)).m17547m1(imageView);
            return true;
        }
        if (!".que".equalsIgnoreCase(str) && !".ti".equalsIgnoreCase(str)) {
            return false;
        }
        ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_que_75)).m17547m1(imageView);
        return true;
    }

    /* renamed from: a */
    public static void m22714a(@NonNull ImageView imageView, @NonNull CxFile cxFile) {
        Uri uri = cxFile.uri();
        if (C6289h.m22765g(uri)) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17509k(uri).mo18336x0(C6273R.mipmap.cxfile_picker_file_image_75).m17547m1(imageView);
            return;
        }
        if (C6289h.m22768j(uri)) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17509k(uri).mo18336x0(C6273R.mipmap.cxfile_picker_file_video_75).m17547m1(imageView);
            return;
        }
        if (C6289h.m22759a(uri)) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_audio_75)).m17547m1(imageView);
            return;
        }
        if (C6289h.m22764f(cxFile.uri())) {
            String path = cxFile.uri().getPath();
            Objects.requireNonNull(path);
            m22715b(imageView, new File(path));
            return;
        }
        boolean zM22716c = m22716c(imageView, C6238b.m22557a(cxFile.name()), cxFile.uri());
        if (!zM22716c) {
            String strMimeType = cxFile.mimeType();
            if (strMimeType == null) {
                strMimeType = MimeTypes.m22555c(cxFile.name());
            }
            zM22716c = m22717d(imageView, strMimeType, cxFile.uri());
        }
        if (!zM22716c) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_75)).m17547m1(imageView);
        }
    }

    /* renamed from: b */
    public static void m22715b(@NonNull ImageView imageView, @NonNull File file) {
        if (file.isDirectory()) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_folder_40)).m17547m1(imageView);
            return;
        }
        boolean zM22716c = m22716c(imageView, C6238b.m22557a(file.getName()), Uri.fromFile(file));
        if (!zM22716c) {
            zM22716c = m22717d(imageView, MimeTypes.m22555c(file.getName()), Uri.fromFile(file));
        }
        if (!zM22716c) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_75)).m17547m1(imageView);
        }
    }

    /* renamed from: d */
    public static boolean m22717d(ImageView imageView, String str, Uri uri) {
        MimeTypes.Category categoryM22553a = MimeTypes.m22553a(str);
        if (categoryM22553a == MimeTypes.Category.IMAGE) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17509k(uri).mo18336x0(C6273R.mipmap.cxfile_picker_file_image_75).m17547m1(imageView);
            return true;
        }
        if (categoryM22553a == MimeTypes.Category.VIDEO) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17509k(uri).mo18336x0(C6273R.mipmap.cxfile_picker_file_video_75).m17547m1(imageView);
            return true;
        }
        if (categoryM22553a == MimeTypes.Category.AUDIO) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_audio_75)).m17547m1(imageView);
            return true;
        }
        if (categoryM22553a == MimeTypes.Category.ZIP) {
            ComponentCallbacks2C5403c.m17355F(imageView).mo17512p(Integer.valueOf(C6273R.mipmap.cxfile_picker_file_zip_75)).m17547m1(imageView);
            return true;
        }
        return false;
    }
}
